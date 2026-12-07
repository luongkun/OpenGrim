package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/HV
public class HV {

    private i5 C; // La/i5;
    private fp K; // La/fp;
    private double G; // D
    private int u; // I
    private int j; // I
    private boolean z; // Z
    private boolean J; // Z
    private boolean b; // Z
    private static long a; // J
    private static long[] c; // [J
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public HV() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3ad33250  (([Ljava/lang/Object;)La/i5;)
    // lift confidence: high
     i5 Y(Object[] arg0) {
            return self.C;
    }

    // native EA: 0x46ef3ad33350  (([Ljava/lang/Object;)Z)
    // lift confidence: high
     boolean W(Object[] arg0) {
            return (self.b != 0);
    }

    // native EA: 0x46ef3ad346d0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void O(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x2, CallStaticObjectMethodA x6, CallVoidMethodA x4, ExceptionCheck x165, ExceptionClear x39, ExceptionOccurred x72, GetArrayLength x3, GetBooleanField x2, GetIntField x1, GetObjectArrayElement x3, GetObjectField x1, GetStaticLongField x1, GetStaticObjectField x29, IsInstanceOf x39, NewGlobalRef x12, NewObjectArray x53, NewStringUTF x24, SetBooleanField x2, SetDoubleField x1, Set
        return;
    }

    // native EA: 0x46ef3ad33450  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void k(Object[] arg0) {
            byte v8;
            byte v11;
            byte v20;
            long v23;
            long v28;
            long v32;
            long v33;
            long v36;
            long v38;
            long v44;
            long v45;
            long v49;
            int v52;
            long v60;
            long v62;
            long v69;
            long v74;
            long v77;
            long v85;
            long v87;
            long v93;
            long v97;
            long v99;
            long v100;

        if (arg0 == 0) {
            // goto LABEL_14;
        }
        if (arg0.length <= 0) {
            // goto LABEL_14;
        }
        v8 = arg0[0] instanceof Boolean;
        if (v8 == 0) {
            // label LABEL_14:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_61;
        }
        v11 = arg0[0].booleanValue();
        v99.m256i_i64[0] = arg0;
        v99.m256i_i32[2] = 1;
        if (arg0.length <= 1) {
            // goto LABEL_62;
        }
        v20 = arg0[1] instanceof Long;
        if (v20 == 0) {
            // goto LABEL_62;
        }
        if (arg0[1] == 0) {
            // goto LABEL_61;
        }
        v23 = arg0[1].longValue();
        v99.m256i_i64[0] = v23;
        v28 = v23 ^ HV.a;
        if (v11 == 0) {
            v99.m256i_i64[0] = i5.Y;
            // label LABEL_49:
            v99.m256i_i64[1] = v28 ^ 0x5C5721CADB97;
            *(v99.m256i_u64[1]) = *v99.m256i_i8;
            v99.m256i_i64[0] = v99.m256i_i64[2];
            v99.m256i_i64[2] = new Object[2];
            if (v99.m256i_i64[2] == 0) {
                return;
            }
            v52 = *(v99.m256i_u64[1]);
            v99.m256i_i64[2] = v99.m256i_i64[1];
            v99.m256i_i64[1] = *((v52) + 1);
            v100 = 1;
            v99.m256i_i64[3] = v100;
            if ((*((v52) + 1)) != 0) {
                *((v52) + 1)[0] = /*value unresolved*/ null;
                *(v99.m256i_u64[1]) = *v99.m256i_i8;
                v99.m256i_i64[0] = v99.m256i_i64[2];
                *(v99.m256i_u64[2]) = *(v99.m256i_u64[1]);
                v99.m256i_i64[1] = v99.m256i_i64[3];
                v99.m256i_i64[2] = Long.valueOf(v99.m256i_u64[2]);
                v99.m256i_i32[6] = 0;
                v99.m256i_i64[2] = v99.m256i_i64[3];
                v99.m256i_i64[3] = v99.m256i_i64[2];
                v99.m256i_i64[1][0] = /*value unresolved*/ null;
                self.w(v99);
                return;
                // goto LABEL_61;
                return;
            }
            // label LABEL_61:
            // label LABEL_62:
            return;
        }
        if (i5.class == 0) {
            // goto LABEL_30;
        }
        if (i5.class == 0) {
            // goto LABEL_30;
        }
        v32 = env;
        v99.m256i_i64[0] = NativeSupport.raw(a1, i5.class, i5.q);
        if (NativeSupport.hasException()) {
            // label LABEL_30:
            v33 = NativeSupport.exceptionOccurred();
            // goto LABEL_31;
        }
        // goto LABEL_49;
        v33 = NativeSupport.raw(a1);
        // label LABEL_31:
        v36 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_66;
        }
        if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
            // label LABEL_66:
            Throw(v33);
            return;
        }
        v99.m256i_i64[0] = 0x194B27E306C4F3E8;
        v99.m256i_i64[1] = v28;
        if (((int)(NativeSupport.raw(81063, v97))) == 0) {
            v60 = Object.lookup();
            return;
            v62 = new Class[3];
            v62[0] = MethodHandles.Lookup.class;
            v62[1] = String.class;
            v62[2] = MethodType.class;
            v69 = MethodType.methodType();
            return;
            v60.findStatic();
            return;
            v74 = new Class[3];
            v77 = env;
            NativeSupport.raw(a1, v74, 0, Object.class);
            v74[1] = Long.TYPE;
            v74[2] = Long.TYPE;
            v85 = MethodType.methodType();
            v87 = new Object[3];
            v87[0] = v60;
            v87[1] = "d";
            v87[2] = v85;
            v97 = InternalUtil.invokeMethodHandle();
            v97 = InternalUtil.spreadOf();
            v93 = NewGlobalRef(v97);
            v97 = sub_46EF4360ED20(a1, 81063, v93);
        }
        v38 = new Object[3];
        v38[0] = v33;
        v44 = Long.valueOf();
        v38[1] = v44;
        v45 = Long.valueOf();
        v38[2] = v45;
        v49 = InternalUtil.invokeSpread();
        if (v49 != 0) {
            Throw(v49);
            return;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3ad3ded0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
     boolean r(Object[] arg0) {
            byte v8;
            long v11;
            long v17;
            long v22;
            long v23;
            long v24;
            long v28;
            byte v30;
            long v32;
            long v34;
            long v35;
            long v39;
            long v40;
            long v45;
            long v47;
            long v50;
            long v56;
            long v62;
            long v68;
            long v71;
            long v73;
            long v79;
            long v81;
            long v82;
            long v84;
            long v86;
            long v88;
            long v89;
            long v91;
            long v92;
            long v94;
            long v96;
            long v97;
            long v103;
            long v104;
            long v108;
            long v110;
            long v111;
            long v113;
            long v115;
            long v117;
            long v119;
            long v122;
            byte v126;
            long v130;
            long v131;
            long v137;
            long v138;
            long v142;
            long v144;
            long v145;
            long v147;
            long v149;
            long v156;
            long v158;
            long v163;
            long v164;
            long v169;
            long v171;
            long v175;
            long v176;
            byte v178;
            long v180;
            long v186;
            long v187;
            long v191;
            long v193;
            long v195;
            long v202;
            long v207;
            long v210;
            long v218;
            long v220;
            long v226;
            long v228;
            long v231;
            long v235;
            long v237;
            long v242;
            long v243;
            long v248;
            long v250;
            long v254;
            long v255;
            long v258;
            long v264;
            long v265;
            long v269;
            long v274;
            long v276;
            long v283;
            long v288;
            long v291;
            long v299;
            long v301;
            long v307;
            long v309;
            long v310;
            long v314;
            byte v315;
            long v317;
            long v318;
            long v320;
            long v322;
            long v324;
            long v330;
            long v331;
            long v335;
            long v338;
            long v339;
            long v342;
            long v346;
            long v348;
            long v354;
            long v357;
            long v362;
            long v364;
            long v366;
            long v372;
            long v376;
            long v377;
            long v381;
            long v385;
            long v390;
            long v391;
            long v397;
            long v398;
            long v402;
            long v404;
            long v405;
            long v407;
            long v410;
            byte v414;
            long v416;
            long v419;
            long v423;
            long v425;
            long v430;
            long v431;
            long v436;
            long v438;
            long v442;
            long v443;
            long v446;
            long v447;
            long v453;
            long v456;
            long v458;
            long v460;
            long v461;
            long v463;
            long v465;
            long v467;
            long v470;
            long v474;
            long v476;
            long v481;
            long v482;
            long v487;
            long v489;
            long v493;
            long v494;
            long v497;
            long v498;
            long v504;
            long v505;
            long v509;
            long v511;
            long v512;
            long v514;
            long v516;
            long v518;
            long v521;
            long v525;
            long v527;
            long v532;
            long v533;
            long v538;
            long v540;
            long v544;
            long v545;
            long v548;
            long v554;
            long v555;
            long v560;
            long v562;
            long v569;
            long v574;
            long v577;
            long v585;
            long v587;
            long v593;
            long v595;
            long v598;
            long v604;
            long v607;
            long v609;
            long v612;
            long v616;
            long v618;
            long v625;
            long v631;
            long v634;
            long v636;
            long v642;
            long v646;
            long v652;
            long v655;
            long v657;
            long v659;
            long v661;
            long v667;
            long v670;
            long v676;
            long v679;
            long v685;
            long v687;
            long v691;
            long v695;
            long v697;
            long v699;
            long v707;
            long v708;
            long v709;

        if (arg0 == 0) {
            // goto LABEL_227;
        }
        if (arg0.length <= 0) {
            // goto LABEL_228;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_228;
        }
        if (arg0[0] == 0) {
            // label LABEL_227:
            // label LABEL_228:
            return false;
        }
        v11 = arg0[0].longValue();
        if (((int)(NativeSupport.raw(81064, v708))) == 0) {
            v45 = Object.lookup();
            return false;
            v47 = new Class[3];
            v50 = env;
            NativeSupport.raw(a1, v47, 0, MethodHandles.Lookup.class);
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v56 = MethodType.methodType();
            v45.findStatic();
            v62 = new Class[2];
            v68 = GetStaticObjectField(Long.class);
            v62[0] = v68;
            v62[1] = Long.TYPE;
            v71 = MethodType.methodType();
            v73 = new Object[3];
            v73[0] = v45;
            v73[1] = "d";
            v73[2] = v71;
            v708 = InternalUtil.invokeMethodHandle();
            v708 = InternalUtil.spreadOf();
            v79 = NewGlobalRef(v708);
            v708 = sub_46EF4360ED20(a1, 81064, v79);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = v11 ^ HV.a;
        v24 = Long.valueOf();
        v17[1] = v24;
        v28 = InternalUtil.invokeSpread();
        v30 = v28.booleanValue();
        if (v30 != 0) {
            // goto LABEL_25;
        }
        if (self == 0) {
            v113 = env;
            if (NullPointerException.class == 0) {
                v92 = NativeSupport.raw(a1);
                v115 = env;
                if (Pl.class == 0) {
                    // goto LABEL_574;
                }
                if ((NativeSupport.raw(a1, v92, Pl.class)) == 0) {
                    v126 = v92 instanceof Pl;
                    // label LABEL_214:
                    if (v126 == 0) {
                        // goto LABEL_575;
                    }
                    // goto LABEL_215;
                }
                // goto LABEL_113;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_96:
                v89 = NativeSupport.exceptionOccurred();
                // label LABEL_97:
                v115 = env;
                if (Pl.class == 0) {
                    // goto LABEL_574;
                }
                if ((NativeSupport.raw(a1, v89, Pl.class)) == 0) {
                    if ((v89 instanceof Pl) == 0) {
                        // goto LABEL_575;
                    }
                    // label LABEL_215:
                    if (((int)(NativeSupport.raw(81066, v708))) == 0) {
                        v274 = Object.lookup();
                        return false;
                        v276 = new Class[3];
                        v276[0] = MethodHandles.Lookup.class;
                        v276[1] = String.class;
                        v276[2] = MethodType.class;
                        v283 = MethodType.methodType();
                        return false;
                        v274.findStatic();
                        return false;
                        v288 = new Class[3];
                        v291 = env;
                        NativeSupport.raw(a1, v288, 0, Object.class);
                        v288[1] = Long.TYPE;
                        v288[2] = Long.TYPE;
                        v299 = MethodType.methodType();
                        v301 = new Object[3];
                        v301[0] = v274;
                        v301[1] = "d";
                        v301[2] = v299;
                        v708 = InternalUtil.invokeMethodHandle();
                        v708 = InternalUtil.spreadOf();
                        v307 = NewGlobalRef(v708);
                        v708 = sub_46EF4360ED20(a1, 81066, v307);
                    }
                    v258 = new Object[3];
                    v258[0] = v89;
                    v264 = Long.valueOf();
                    v258[1] = v264;
                    v265 = Long.valueOf();
                    v258[2] = v265;
                    v191 = InternalUtil.invokeSpread();
                    // goto LABEL_225;
                    return false;
                }
                // goto LABEL_113;
            }
        }
        if (HV.class == 0) {
            // goto LABEL_101;
        }
        v81 = env;
        if (self.C == 0) {
            // label LABEL_106:
            v117 = NativeSupport.raw(a1);
            // label LABEL_107:
            v115 = env;
            if (Pl.class == 0) {
                // goto LABEL_574;
            }
            if ((NativeSupport.raw(a1, v117, Pl.class)) == 0) {
                v122 = env;
                // label LABEL_110:
                v126 = NativeSupport.raw(a1, v117, Pl.class);
                // goto LABEL_214;
            }
            // label LABEL_113:
            if (((int)(NativeSupport.raw(81065, v708))) != 0) {
                // goto LABEL_114;
            }
            if (Object.class == 0) {
                // goto LABEL_128;
            }
            if (lookup == 0) {
                // goto LABEL_128;
            }
            v147 = Object.lookup();
            // goto LABEL_128;
            v130 = env;
            if (Class.class == 0) {
                // goto LABEL_211;
            }
            v228 = NativeSupport.raw(a1, 3, Class.class, 0);
            v130 = env;
            // label LABEL_211:
            v145 = NativeSupport.raw(a1);
            // goto LABEL_212;
            NativeSupport.raw(a1, v228, 2, v231);
            if (methodType == 0) {
                // goto LABEL_128;
            }
            v235 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_128;
            }
            // goto LABEL_128;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_128;
            }
            v237 = env;
            if (self.findStatic == 0) {
                v145 = NativeSupport.raw(a1);
                // goto LABEL_212;
            }
            v691 = NativeSupport.raw(a1, aBxes);
            v147.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_128;
            }
            if (Pl.class == 0) {
                // goto LABEL_518;
            }
            v242 = env;
            v243 = NativeSupport.raw(a1, 3, Class.class, 0, v691, v235, MethodHandles.Lookup.class);
            v242 = env;
            NativeSupport.raw(a1, v243, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_210;
            }
            v248 = env;
            if (Long.TYPE == 0) {
                v255 = NativeSupport.raw(a1);
                // goto LABEL_589;
            }
            v250 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v243[1] = v250;
            v243[2] = Long.TYPE;
            // label LABEL_210:
            // label LABEL_589:
            v122 = env;
            // goto LABEL_110;
            v242 = env;
            v646 = NativeSupport.raw(a1, 3, Object.class, 0, v243);
            v646[0] = v147;
            v646[1] = "d";
            v646[2] = v254;
            v708 = InternalUtil.invokeMethodHandle();
            v708 = InternalUtil.spreadOf();
            v652 = NewGlobalRef(v708);
            v708 = sub_46EF4360ED20(a1, 81065, v652);
            // label LABEL_114:
            v130 = env;
            v131 = NativeSupport.raw(a1, 3, Object.class, 0);
            v131[0] = v255;
            v137 = Long.valueOf();
            v131[1] = v137;
            v138 = Long.valueOf();
            v131[2] = v138;
            v142 = InternalUtil.invokeSpread();
            v144 = env;
            if (NativeSupport.hasException()) {
                v145 = NativeSupport.raw(a1);
                // label LABEL_212:
                v94 = env;
                if (Pl.class == 0) {
                    // goto LABEL_489;
                }
                v126 = NativeSupport.raw(a1, v145, Pl.class);
                // goto LABEL_214;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v142 != 0) {
                    Throw(v142);
                } else {
                    v595 = env;
                    if (NullPointerException.class == 0) {
                        v145 = NativeSupport.raw(a1);
                        // goto LABEL_212;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_128:
            v145 = NativeSupport.exceptionOccurred();
            // goto LABEL_212;
            // goto LABEL_211;
            // goto LABEL_210;
            v255 = NativeSupport.raw(a1);
            // goto LABEL_589;
        }
        v82 = NativeSupport.raw(a1, self, self.C);
        if (NativeSupport.hasException()) {
            // goto LABEL_96;
        }
        // label LABEL_101:
        v117 = NativeSupport.exceptionOccurred();
        // goto LABEL_107;
        v81 = env;
        if (InternalUtil.q == 0) {
            // goto LABEL_106;
        }
        v86 = NativeSupport.raw(a1, v84, InternalUtil.q);
        v88 = env;
        if (NativeSupport.hasException()) {
            v89 = NativeSupport.raw(a1);
            // goto LABEL_97;
        }
        if ((NativeSupport.raw(a1, v82, v86)) == 0) {
            return false;
        }
        if (self == 0) {
            v376 = env;
            if (NullPointerException.class == 0) {
                v92 = NativeSupport.raw(a1);
                v115 = env;
                if (Pl.class == 0) {
                    // goto LABEL_574;
                }
                if ((NativeSupport.raw(a1, v92, Pl.class)) == 0) {
                    v410 = env;
                    // label LABEL_365:
                    v414 = NativeSupport.raw(a1, v92, Pl.class);
                    // label LABEL_394:
                    if (v414 == 0) {
                        // goto LABEL_575;
                    }
                    // goto LABEL_395;
                }
                // label LABEL_344:
                if (((int)(NativeSupport.raw(81067, v708))) != 0) {
                    // goto LABEL_345;
                }
                if (Object.class == 0) {
                    // goto LABEL_361;
                }
                if (lookup == 0) {
                    // goto LABEL_361;
                }
                v407 = Object.lookup();
                // goto LABEL_361;
                v390 = env;
                if (Class.class == 0) {
                    // goto LABEL_391;
                }
                v416 = NativeSupport.raw(a1, 3, Class.class, 0);
                v390 = env;
                // label LABEL_391:
                v405 = NativeSupport.raw(a1);
                // goto LABEL_392;
                NativeSupport.raw(a1, v416, 2, v419);
                if (methodType == 0) {
                    // goto LABEL_361;
                }
                v423 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_361;
                }
                // goto LABEL_361;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_361;
                }
                v425 = env;
                if (self.findStatic == 0) {
                    v405 = NativeSupport.raw(a1);
                    // goto LABEL_392;
                }
                v695 = NativeSupport.raw(a1, aBxes);
                v407.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_361;
                }
                if (Pl.class == 0) {
                    // goto LABEL_518;
                }
                v430 = env;
                v431 = NativeSupport.raw(a1, 3, Class.class, 0, v695, v423, MethodHandles.Lookup.class);
                v430 = env;
                NativeSupport.raw(a1, v431, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_390;
                }
                v436 = env;
                if (Long.TYPE == 0) {
                    v443 = NativeSupport.raw(a1);
                    // goto LABEL_616;
                }
                v438 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v431[1] = v438;
                v431[2] = Long.TYPE;
                // label LABEL_390:
                // label LABEL_616:
                v410 = env;
                // goto LABEL_365;
                v430 = env;
                v661 = NativeSupport.raw(a1, 3, Object.class, 0, v431);
                v661[0] = v407;
                v661[1] = "d";
                v661[2] = v442;
                v708 = InternalUtil.invokeMethodHandle();
                v708 = InternalUtil.spreadOf();
                v667 = NewGlobalRef(v708);
                v708 = sub_46EF4360ED20(a1, 81067, v667);
                // label LABEL_345:
                v390 = env;
                v391 = NativeSupport.raw(a1, 3, Object.class, 0);
                v391[0] = v443;
                v397 = Long.valueOf();
                v391[1] = v397;
                v398 = Long.valueOf();
                v391[2] = v398;
                v402 = InternalUtil.invokeSpread();
                v404 = env;
                if (NativeSupport.hasException()) {
                    v405 = NativeSupport.raw(a1);
                    // label LABEL_392:
                    v94 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_489;
                    }
                    v414 = NativeSupport.raw(a1, v405, Pl.class);
                    // goto LABEL_394;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v402 != 0) {
                        Throw(v402);
                    } else {
                        v655 = env;
                        if (NullPointerException.class == 0) {
                            v405 = NativeSupport.raw(a1);
                            // goto LABEL_392;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                // label LABEL_361:
                v405 = NativeSupport.exceptionOccurred();
                // goto LABEL_392;
                // goto LABEL_391;
                // goto LABEL_390;
                v443 = NativeSupport.raw(a1);
                // goto LABEL_616;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_327;
            }
        }
        if (HV.class == 0) {
            // goto LABEL_327;
        }
        v314 = env;
        v315 = NativeSupport.raw(a1, self, self.J);
        if (v315 == 0) {
            // label LABEL_25:
            // goto LABEL_26;
            v32 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_79;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_26:
            v32 = env;
            NativeSupport.raw(a1, self, self.u);
            if ((v23 > 0) && (v30 == 0)) {
                if (((int)(NativeSupport.raw(81133, v708))) != 0) {
                    // goto LABEL_32;
                }
                v309 = Object.lookup();
                v338 = env;
                if (Class.class == 0) {
                    // goto LABEL_328;
                }
                v339 = NativeSupport.raw(a1, 3, Class.class, 0);
                v338 = env;
                // label LABEL_328:
                v310 = NativeSupport.raw(a1);
                // label LABEL_263:
                v115 = env;
                if ((NativeSupport.raw(a1, v310, Pl.class)) == 0) {
                    if ((v310 instanceof Pl) != 0) {
                        // goto LABEL_152;
                    }
                    // goto LABEL_575;
                }
                // goto LABEL_82;
                // goto LABEL_574;
                NativeSupport.raw(a1, v339, 2, v342);
                v346 = Object.methodType();
                v348 = env;
                if (self.findStatic != 0) {
                    NativeSupport.raw(a1, "a");
                    v309.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_37;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_37;
                    }
                    v354 = env;
                    v707 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v34 = env;
                    if (Class.class == 0) {
                        // goto LABEL_321;
                    }
                    v357 = NativeSupport.raw(a1, 2, Class.class, 0);
                    v357[0] = Integer.TYPE;
                    if (Long.class == 0) {
                        // goto LABEL_37;
                    }
                    v354 = env;
                    v362 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v357[1] = v362;
                    if (MethodType.class == 0) {
                        // goto LABEL_37;
                    }
                    v364 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_37;
                    }
                    v34 = env;
                    v366 = NativeSupport.raw(a1, 3, Object.class, 0, v357, v346);
                    v366[0] = v309;
                    v366[1] = "y";
                    v366[2] = v364;
                    v708 = InternalUtil.invokeMethodHandle();
                    v708 = InternalUtil.spreadOf();
                    v372 = NewGlobalRef(v708);
                    v708 = sub_46EF4360ED20(a1, 81133, v372);
                    // label LABEL_32:
                    v34 = env;
                    v35 = NativeSupport.raw(a1, 2, Object.class, 0);
                    v39 = Integer.valueOf();
                    v35[0] = v39;
                    v381 = Long.valueOf();
                    v35[1] = v381;
                    v385 = InternalUtil.invokeSpread();
                    v385.intValue();
                    return false;
                    // goto LABEL_37;
                    // goto LABEL_321;
                    // label LABEL_37:
                    v40 = NativeSupport.exceptionOccurred();
                    // goto LABEL_322;
                    // label LABEL_321:
                    v40 = NativeSupport.raw(a1);
                    // goto LABEL_322;
                    v40 = NativeSupport.raw(a1);
                } else {
                    v40 = NativeSupport.raw(a1);
                }
                // label LABEL_322:
                v115 = env;
                if ((NativeSupport.raw(a1, v40, Pl.class)) == 0) {
                    v178 = v40 instanceof Pl;
                    // goto LABEL_151;
                }
                // goto LABEL_82;
                // label LABEL_574:
                NativeSupport.raw(a1);
                // goto LABEL_575;
                v310 = NativeSupport.exceptionOccurred();
                // goto LABEL_263;
            }
            return false;
            // goto LABEL_78;
            // label LABEL_79:
            v91 = NativeSupport.raw(a1);
            // goto LABEL_80;
            // label LABEL_78:
            v91 = NativeSupport.exceptionOccurred();
            // label LABEL_80:
            v94 = env;
            if (Pl.class == 0) {
                // goto LABEL_489;
            }
            if ((NativeSupport.raw(a1, v91, Pl.class)) == 0) {
                // goto LABEL_575;
            }
            // label LABEL_82:
            if (((int)(NativeSupport.raw(81135, v708))) != 0) {
                // goto LABEL_83;
            }
            if (Object.class == 0) {
                // goto LABEL_105;
            }
            if (lookup == 0) {
                // goto LABEL_105;
            }
            v119 = Object.lookup();
            // goto LABEL_105;
            v96 = env;
            if (Class.class == 0) {
                // goto LABEL_148;
            }
            v149 = NativeSupport.raw(a1, 3, Class.class, 0);
            v96 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_148;
            }
            NativeSupport.raw(a1, v149, 0, MethodHandles.Lookup.class);
            v96 = env;
            if (String.class == 0) {
                // goto LABEL_148;
            }
            NativeSupport.raw(a1, v149, 1, String.class);
            v96 = env;
            if (MethodType.class == 0) {
                // goto LABEL_148;
            }
            NativeSupport.raw(a1, v149, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_105;
            }
            v156 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
            // goto LABEL_105;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_105;
            }
            v158 = env;
            if (self.findStatic == 0) {
                v111 = NativeSupport.raw(a1);
                // goto LABEL_149;
            }
            v687 = NativeSupport.raw(a1, aBxes);
            v119.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_105:
                v111 = NativeSupport.exceptionOccurred();
                // goto LABEL_149;
            }
            v163 = env;
            v164 = NativeSupport.raw(a1, 3, Class.class, 0, v687, v156, MethodHandles.Lookup.class);
            v163 = env;
            NativeSupport.raw(a1, v164, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_147;
            }
            v169 = env;
            if (Long.TYPE == 0) {
                v176 = NativeSupport.raw(a1);
                // goto LABEL_539;
            }
            v171 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v164[1] = v171;
            v164[2] = Long.TYPE;
            // label LABEL_147:
            // label LABEL_539:
            v178 = v176 instanceof Pl;
            // label LABEL_151:
            if (v178 != 0) {
                // label LABEL_152:
                if (((int)(NativeSupport.raw(81137, v708))) == 0) {
                    v193 = Object.lookup();
                    return false;
                    v195 = new Class[3];
                    v195[0] = MethodHandles.Lookup.class;
                    v195[1] = String.class;
                    v195[2] = MethodType.class;
                    v202 = MethodType.methodType();
                    return false;
                    v193.findStatic();
                    return false;
                    v207 = new Class[3];
                    v210 = env;
                    NativeSupport.raw(a1, v207, 0, Object.class);
                    v207[1] = Long.TYPE;
                    v207[2] = Long.TYPE;
                    v218 = MethodType.methodType();
                    v220 = new Object[3];
                    v220[0] = v193;
                    v220[1] = "d";
                    v220[2] = v218;
                    v708 = InternalUtil.invokeMethodHandle();
                    v708 = InternalUtil.spreadOf();
                    v226 = NewGlobalRef(v708);
                    v708 = sub_46EF4360ED20(a1, 81137, v226);
                }
                v180 = new Object[3];
                v180[0] = v176;
                v186 = Long.valueOf();
                v180[1] = v186;
                v187 = Long.valueOf();
                v180[2] = v187;
                v191 = InternalUtil.invokeSpread();
                // label LABEL_225:
                if (v191 != 0) {
                    // label LABEL_226:
                    v269 = env;
                    // label LABEL_576:
                    NativeSupport.raw(a1, v191);
                    return false;
                }
                // goto LABEL_227;
            }
            // label LABEL_575:
            v269 = env;
            // goto LABEL_576;
            v163 = env;
            v598 = NativeSupport.raw(a1, 3, Object.class, 0, v164);
            v598[0] = v119;
            v598[1] = "d";
            v598[2] = v175;
            v708 = InternalUtil.invokeMethodHandle();
            v708 = InternalUtil.spreadOf();
            v604 = NewGlobalRef(v708);
            v708 = sub_46EF4360ED20(a1, 81135, v604);
            // label LABEL_83:
            v96 = env;
            v97 = NativeSupport.raw(a1, 3, Object.class, 0);
            v97[0] = v176;
            if (Long.class == 0) {
                // goto LABEL_105;
            }
            if (Long.class == 0) {
                // goto LABEL_105;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_105;
            }
            v103 = Long.valueOf();
            v97[1] = v103;
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
            v104 = Long.valueOf();
            v97[2] = v104;
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_105;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_105;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_105;
            }
            v108 = InternalUtil.invokeSpread();
            v110 = env;
            if (NativeSupport.hasException()) {
                v111 = NativeSupport.raw(a1);
                // goto LABEL_149;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_105;
            }
            if (v108 != 0) {
                Throw(v108);
                // goto LABEL_105;
            }
            v516 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_105;
            v111 = NativeSupport.raw(a1);
            // label LABEL_149:
            v94 = env;
            v178 = NativeSupport.raw(a1, v111, Pl.class);
            // goto LABEL_151;
            // label LABEL_489:
            NativeSupport.raw(a1);
            // goto LABEL_575;
            // label LABEL_148:
            v111 = NativeSupport.raw(a1);
            // goto LABEL_149;
            // goto LABEL_147;
            v176 = NativeSupport.raw(a1);
            // goto LABEL_539;
            // label LABEL_518:
            v191 = NativeSupport.exceptionOccurred();
            // goto LABEL_226;
        }
        if (self == 0) {
            v317 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_569;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_413;
            }
        }
        if (HV.class == 0) {
            // goto LABEL_413;
        }
        v317 = env;
        v318 = NativeSupport.raw(a1, self, self.K);
        if (NativeSupport.hasException()) {
            // goto LABEL_413;
        }
        if (fp.class == 0) {
            // goto LABEL_413;
        }
        if (self.zo == 0) {
            // goto LABEL_413;
        }
        if (v318 != 0) {
            v320 = v318.zo();
            if (NativeSupport.hasException()) {
                // goto LABEL_413;
            }
            if (((int)(NativeSupport.raw(81129, v708))) != 0) {
                // goto LABEL_282;
            }
            // label LABEL_413:
            v465 = NativeSupport.exceptionOccurred();
            // goto LABEL_570;
            v322 = env;
            if (Class.class == 0) {
                // goto LABEL_590;
            }
            v609 = NativeSupport.raw(a1, 3, Class.class, 0);
            v322 = env;
            // label LABEL_590:
            v465 = NativeSupport.raw(a1);
            // goto LABEL_570;
            NativeSupport.raw(a1, v609, 2, v612);
            if (methodType == 0) {
                // goto LABEL_413;
            }
            v616 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_413;
            }
            // goto LABEL_413;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_413;
            }
            v618 = env;
            if (self.findStatic == 0) {
                v465 = NativeSupport.raw(a1);
                // label LABEL_570:
                v115 = env;
                if (Pl.class == 0) {
                    // goto LABEL_574;
                }
                if ((NativeSupport.raw(a1, v465, Pl.class)) == 0) {
                    if ((v465 instanceof Pl) == 0) {
                        // goto LABEL_575;
                    }
                    // goto LABEL_437;
                }
                // goto LABEL_395;
            }
            NativeSupport.raw(a1, aBxes);
            v707 = v607.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_413;
            }
            if (Double.class == 0) {
                // goto LABEL_413;
            }
            v317 = env;
            v709 = NativeSupport.raw(a1, Double.class, Double.TYPE);
            v322 = env;
            if (Class.class == 0) {
                // goto LABEL_590;
            }
            v625 = NativeSupport.raw(a1, 3, Class.class, 0);
            v322 = env;
            if (Object.class == 0) {
                // goto LABEL_590;
            }
            NativeSupport.raw(a1, v625, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_413;
            }
            v317 = env;
            v631 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v625[1] = v631;
            v625[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_413;
            }
            v634 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_413;
            }
            v322 = env;
            v636 = NativeSupport.raw(a1, 3, Object.class, 0, v625, v616);
            v636[0] = v607;
            v636[1] = "u";
            v636[2] = v634;
            v708 = InternalUtil.invokeMethodHandle();
            v708 = InternalUtil.spreadOf();
            v642 = NewGlobalRef(v708);
            v708 = sub_46EF4360ED20(a1, 81129, v642);
            // label LABEL_282:
            v322 = env;
            v324 = NativeSupport.raw(a1, 3, Object.class, 0);
            v324[0] = v320;
            v330 = Long.valueOf();
            v324[1] = v330;
            v331 = Long.valueOf();
            v324[2] = v331;
            v335 = InternalUtil.invokeSpread();
            v335.doubleValue();
            return false;
            // goto LABEL_413;
            // goto LABEL_590;
            // goto LABEL_413;
            // goto LABEL_590;
        } else {
            v317 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_413;
        }
        // label LABEL_569:
        v465 = NativeSupport.raw(a1);
        // goto LABEL_570;
        // label LABEL_327:
        v377 = NativeSupport.exceptionOccurred();
        // goto LABEL_342;
        v377 = NativeSupport.raw(a1);
        // label LABEL_342:
        v115 = env;
        if (Pl.class == 0) {
            // goto LABEL_574;
        }
        if ((NativeSupport.raw(a1, v377, Pl.class)) != 0) {
            // goto LABEL_344;
        }
        if ((v377 instanceof Pl) == 0) {
            // goto LABEL_575;
        }
        // label LABEL_395:
        if (((int)(NativeSupport.raw(81130, v708))) != 0) {
            // goto LABEL_396;
        }
        if (Object.class == 0) {
            // goto LABEL_410;
        }
        if (lookup == 0) {
            // goto LABEL_410;
        }
        v463 = Object.lookup();
        // goto LABEL_410;
        v446 = env;
        if (Class.class == 0) {
            // goto LABEL_434;
        }
        v467 = NativeSupport.raw(a1, 3, Class.class, 0);
        v446 = env;
        // label LABEL_434:
        v461 = NativeSupport.raw(a1);
        // goto LABEL_435;
        NativeSupport.raw(a1, v467, 2, v470);
        if (methodType == 0) {
            // goto LABEL_410;
        }
        v474 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_410;
        }
        // goto LABEL_410;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_410;
        }
        v476 = env;
        if (self.findStatic == 0) {
            v461 = NativeSupport.raw(a1);
            // goto LABEL_435;
        }
        v697 = NativeSupport.raw(a1, aBxes);
        v463.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_410;
        }
        if (Pl.class == 0) {
            // goto LABEL_518;
        }
        v481 = env;
        if (Class.class == 0) {
            // goto LABEL_625;
        }
        v482 = NativeSupport.raw(a1, 3, Class.class, 0, v697, v474, MethodHandles.Lookup.class);
        v481 = env;
        if (Object.class == 0) {
            // goto LABEL_625;
        }
        NativeSupport.raw(a1, v482, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_433:
            v494 = NativeSupport.exceptionOccurred();
            // goto LABEL_626;
        }
        v487 = env;
        if (Long.TYPE == 0) {
            v494 = NativeSupport.raw(a1);
            // goto LABEL_626;
        }
        v489 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v482[1] = v489;
        v482[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_433;
        }
        v493 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_433;
        }
        v481 = env;
        if (Object.class == 0) {
            // label LABEL_625:
            v494 = NativeSupport.raw(a1);
            // label LABEL_626:
            if ((v494 instanceof Pl) == 0) {
                // goto LABEL_575;
            }
            // goto LABEL_437;
        }
        v670 = NativeSupport.raw(a1, 3, Object.class, 0, v482);
        v670[0] = v463;
        v670[1] = "d";
        v670[2] = v493;
        if (InternalUtil.class == 0) {
            // goto LABEL_433;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_433;
        }
        v708 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_433;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_433;
        }
        v708 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_433;
        }
        v676 = NewGlobalRef(v708);
        v708 = sub_46EF4360ED20(a1, 81130, v676);
        // label LABEL_396:
        v446 = env;
        if (Object.class == 0) {
            // goto LABEL_434;
        }
        v447 = NativeSupport.raw(a1, 3, Object.class, 0);
        v447[0] = v494;
        if (Long.class == 0) {
            // goto LABEL_410;
        }
        if (Long.class == 0) {
            // goto LABEL_410;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_410;
        }
        v453 = Long.valueOf();
        v447[1] = v453;
        // label LABEL_410:
        v461 = NativeSupport.exceptionOccurred();
        // goto LABEL_435;
        v458 = v456.method();
        v460 = env;
        if ((NativeSupport.raw(a1)) == 0) {
            if (v458 != 0) {
                Throw(v458);
            } else {
                v657 = env;
                if (NullPointerException.class == 0) {
                    v461 = NativeSupport.raw(a1);
                    // goto LABEL_435;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // goto LABEL_410;
        v461 = NativeSupport.raw(a1);
        // label LABEL_435:
        v94 = env;
        if (Pl.class == 0) {
            // goto LABEL_489;
        }
        if ((NativeSupport.raw(a1, v461, Pl.class)) == 0) {
            // goto LABEL_575;
        }
        // label LABEL_437:
        if (((int)(NativeSupport.raw(81131, v708))) != 0) {
            // goto LABEL_438;
        }
        if (Object.class == 0) {
            // goto LABEL_452;
        }
        if (lookup == 0) {
            // goto LABEL_452;
        }
        v514 = Object.lookup();
        // goto LABEL_452;
        v497 = env;
        if (Class.class == 0) {
            // goto LABEL_475;
        }
        v518 = NativeSupport.raw(a1, 3, Class.class, 0);
        v497 = env;
        // label LABEL_475:
        v512 = NativeSupport.raw(a1);
        // goto LABEL_476;
        NativeSupport.raw(a1, v518, 2, v521);
        if (methodType == 0) {
            // goto LABEL_452;
        }
        v525 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_452;
        }
        // goto LABEL_452;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_452;
        }
        v527 = env;
        if (self.findStatic == 0) {
            v512 = NativeSupport.raw(a1);
            // goto LABEL_476;
        }
        v699 = NativeSupport.raw(a1, aBxes);
        v514.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_452;
        }
        if (Pl.class == 0) {
            // goto LABEL_518;
        }
        v532 = env;
        v533 = NativeSupport.raw(a1, 3, Class.class, 0, v699, v525, MethodHandles.Lookup.class);
        v532 = env;
        NativeSupport.raw(a1, v533, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_474:
            v545 = NativeSupport.exceptionOccurred();
            // goto LABEL_636;
        }
        v538 = env;
        if (Long.TYPE == 0) {
            v545 = NativeSupport.raw(a1);
            // goto LABEL_636;
        }
        v540 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v533[1] = v540;
        v533[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_474;
        }
        v544 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_474;
        }
        v532 = env;
        v679 = NativeSupport.raw(a1, 3, Object.class, 0, v533);
        v679[0] = v514;
        v679[1] = "d";
        v679[2] = v544;
        v708 = InternalUtil.invokeMethodHandle();
        v708 = InternalUtil.spreadOf();
        v685 = NewGlobalRef(v708);
        v708 = sub_46EF4360ED20(a1, 81131, v685);
        // label LABEL_438:
        v497 = env;
        v498 = NativeSupport.raw(a1, 3, Object.class, 0);
        v498[0] = v461;
        v504 = Long.valueOf();
        v498[1] = v504;
        v505 = Long.valueOf();
        v498[2] = v505;
        v509 = InternalUtil.invokeSpread();
        v511 = env;
        if (NativeSupport.hasException()) {
            v512 = NativeSupport.raw(a1);
            // label LABEL_476:
            v94 = env;
            if (Pl.class == 0) {
                // goto LABEL_489;
            }
            if ((NativeSupport.raw(a1, v512, Pl.class)) == 0) {
                // goto LABEL_575;
            }
            // goto LABEL_478;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v509 != 0) {
                Throw(v509);
            } else {
                v659 = env;
                if (NullPointerException.class == 0) {
                    v512 = NativeSupport.raw(a1);
                    // goto LABEL_476;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_452:
        v512 = NativeSupport.exceptionOccurred();
        // goto LABEL_476;
        // goto LABEL_475;
        // goto LABEL_474;
        v545 = NativeSupport.raw(a1);
        // label LABEL_636:
        if ((v545 instanceof Pl) == 0) {
            // goto LABEL_575;
        }
        // label LABEL_478:
        if (((int)(NativeSupport.raw(81132, v708))) == 0) {
            v560 = Object.lookup();
            return false;
            v562 = new Class[3];
            v562[0] = MethodHandles.Lookup.class;
            v562[1] = String.class;
            v562[2] = MethodType.class;
            v569 = MethodType.methodType();
            return false;
            v560.findStatic();
            return false;
            v574 = new Class[3];
            v577 = env;
            NativeSupport.raw(a1, v574, 0, Object.class);
            v574[1] = Long.TYPE;
            v574[2] = Long.TYPE;
            v585 = MethodType.methodType();
            v587 = new Object[3];
            v587[0] = v560;
            v587[1] = "d";
            v587[2] = v585;
            v708 = InternalUtil.invokeMethodHandle();
            v708 = InternalUtil.spreadOf();
            v593 = NewGlobalRef(v708);
            v708 = sub_46EF4360ED20(a1, 81132, v593);
        }
        v548 = new Object[3];
        v548[0] = v545;
        v554 = Long.valueOf();
        v548[1] = v554;
        v555 = Long.valueOf();
        v548[2] = v555;
        v191 = InternalUtil.invokeSpread();
        // goto LABEL_225;
    }

    // native EA: 0x46ef3ad45190  (([Ljava/lang/Object;)La/mz;)
    // lift confidence: low
     mz z(Object[] arg0) {
            byte v8;
            long v17;
            long v21;
            long v26;
            long v28;
            long v29;
            long v34;
            long v35;
            long v46;
            long v48;
            long v54;
            long v59;
            long v62;
            long v67;
            long v70;
            long v81;
            long v83;
            long v89;
            long v93;

        if (arg0 == 0) {
            // label LABEL_38:
            // goto LABEL_41;
        }
        if (arg0.length <= 0) {
            // goto LABEL_41;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_41:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_38;
        }
        arg0[0].longValue();
        if (self == 0) {
        }
        if (self.K == 0) {
            // goto LABEL_38;
        }
        v17 = self.K.zn();
        if (((int)(NativeSupport.raw(81152, v93))) == 0) {
            v46 = Object.lookup();
            return null;
            v48 = new Class[3];
            v48[0] = MethodHandles.Lookup.class;
            v48[1] = String.class;
            v48[2] = MethodType.class;
            v54 = MethodType.methodType();
            return null;
            v46.findStatic();
            return null;
            v59 = new Class[6];
            v62 = env;
            NativeSupport.raw(a1, v59, 0, Object.class);
            v67 = env;
            v70 = NativeSupport.raw(a1, Double.class);
            v59[1] = v70;
            v59[2] = Double.TYPE;
            v59[3] = Double.TYPE;
            v59[4] = Long.TYPE;
            v59[5] = Long.TYPE;
            v81 = MethodType.methodType();
            v83 = new Object[3];
            v83[0] = v46;
            v83[1] = "\u00f3";
            v83[2] = v81;
            v93 = InternalUtil.invokeMethodHandle();
            v93 = InternalUtil.spreadOf();
            v89 = NewGlobalRef(v93);
            v93 = sub_46EF4360ED20(a1, 81152, v89);
        }
        v21 = new Object[6];
        v21[0] = v17;
        v26 = Double.valueOf();
        v21[1] = v26;
        v28 = Double.valueOf();
        v21[2] = v28;
        v29 = Double.valueOf();
        v21[3] = v29;
        v34 = Long.valueOf();
        v21[4] = v34;
        v35 = Long.valueOf();
        v21[5] = v35;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3ad460c0  (([Ljava/lang/Object;)La/mz;)
    // lift confidence: low
     mz U(Object[] arg0) {
            long v9;
            byte v11;
            int v16;
            long v26;
            long v31;
            long v32;
            long v36;
            long v42;
            long v47;
            long v48;
            long v52;
            long v59;
            long v61;
            long v68;
            long v73;
            long v86;
            long v88;
            long v94;
            long v96;
            long v100;
            long v105;
            long v106;
            long v109;
            long v111;
            long v113;
            long v120;
            long v125;
            long v135;
            long v137;
            long v141;
            long v143;
            long v148;
            long v149;
            long v153;
            double v162;
            long v165;
            long v167;
            long v174;
            long v179;
            long v187;
            long v189;
            long v195;
            long v197;
            long v202;
            long v203;
            long v207;
            long v211;
            long v213;
            long v219;
            long v227;
            long v235;
            long v238;
            long v240;
            long v246;
            long v249;
            long v251;
            long v257;
            long v265;
            long v272;
            long v275;
            long v277;
            long v283;
            long v293;
            double v294;
            double v295;
            Object[] v296 = new Object[5];
            long v297;
            double v298;
            long v299;

        if (arg0 == 0.0) {
            // goto LABEL_195;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_196;
        }
        v9 = COERCE_DOUBLE(arg0[1]);
        v11 = v9 instanceof Long;
        if (v11 == 0) {
            // label LABEL_200:
            // label LABEL_196:
            // goto LABEL_197;
        }
        if (v9 == 0.0) {
            // goto LABEL_195;
        }
        v295 = COERCE_DOUBLE(v9.longValue());
        if (arg0 == 0.0) {
            // label LABEL_195:
            // goto LABEL_196;
        }
        v16 = COERCE_DOUBLE(arg0).length;
        if ((((int)0) >= v16) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        v295 = COERCE_DOUBLE(COERCE_DOUBLE(arg0)[0]);
        if ((COERCE_DOUBLE(v295) instanceof mz) == 0) {
            // goto LABEL_200;
        }
        v294 = COERCE_DOUBLE(HV.a);
        v298 = v294 ^ v295;
        v296 = 0x78776BFAFCF4;
        if (self == 0.0) {
        }
        v295 = COERCE_DOUBLE(COERCE_DOUBLE(self).K);
        if (v295 == 0.0) {
            // goto LABEL_195;
        }
        v295 = COERCE_DOUBLE(v295.z0());
        if (((int)(NativeSupport.raw(81080, v293))) == 0) {
            v211 = Object.lookup();
            return null;
            v213 = new Class[3];
            v213[0] = MethodHandles.Lookup.class;
            v213[1] = String.class;
            v213[2] = MethodType.class;
            v219 = MethodType.methodType();
            return null;
            v211.findStatic();
            v227 = new Class[4];
            v227[0] = Object.class;
            v227[1] = Object.class;
            v235 = GetStaticObjectField(Long.class);
            v227[2] = v235;
            v227[3] = Long.TYPE;
            v238 = MethodType.methodType();
            v240 = new Object[3];
            v240[0] = v211;
            v240[1] = "\u00f3";
            v240[2] = v238;
            v293 = InternalUtil.invokeMethodHandle();
            v293 = InternalUtil.spreadOf();
            v246 = NewGlobalRef(v293);
            v293 = sub_46EF4360ED20(env, 81080, v246);
        }
        v26 = new Object[4];
        v26[0] = COERCE_DOUBLE(v295);
        v26[1] = COERCE_DOUBLE(v295);
        v31 = Long.valueOf();
        v26[2] = v31;
        v32 = Long.valueOf();
        v26[3] = v32;
        v36 = InternalUtil.invokeSpread();
        v294 = v36.doubleValue();
        if (self == 0.0) {
        }
        v294 = COERCE_DOUBLE(COERCE_DOUBLE(self).K);
        if (v294 == 0.0) {
            // goto LABEL_195;
        }
        v294 = COERCE_DOUBLE(v294.zo());
        v295 = 8.242719890247097e-304;
        if (((int)(NativeSupport.raw(81081, v293))) == 0) {
            v249 = Object.lookup();
            return null;
            v251 = new Class[3];
            v251[0] = MethodHandles.Lookup.class;
            v251[1] = String.class;
            v251[2] = MethodType.class;
            v257 = MethodType.methodType();
            return null;
            v249.findStatic();
            v265 = new Class[3];
            v265[0] = Object.class;
            v272 = GetStaticObjectField(Long.class);
            v265[1] = v272;
            v265[2] = Long.TYPE;
            v275 = MethodType.methodType();
            v277 = new Object[3];
            v277[0] = v249;
            v277[1] = "\u00f3";
            v277[2] = v275;
            v293 = InternalUtil.invokeMethodHandle();
            v293 = InternalUtil.spreadOf();
            v283 = NewGlobalRef(v293);
            v293 = sub_46EF4360ED20(env, 81081, v283);
        }
        v42 = new Object[3];
        v42[0] = COERCE_DOUBLE(v294);
        v47 = Long.valueOf();
        v42[1] = v47;
        v48 = Long.valueOf();
        v42[2] = v48;
        v52 = InternalUtil.invokeSpread();
        v294 = v52.doubleValue();
        v295 = 1.0;
        v294 = sub_46EF4360F7D0(env);
        v294 = 10.0;
        v295 = 0.0;
        v295 = sub_46EF4360F7D0(env);
        v295 = v295 / v294;
        v294 = sub_46EF4360F6C0(env);
        if (self == 0.0) {
        }
        v295 = COERCE_DOUBLE(COERCE_DOUBLE(self).K);
        if (v295 == 0.0) {
            // goto LABEL_195;
        }
        v295 = COERCE_DOUBLE(v295.zM());
        if (((int)(NativeSupport.raw(81082, v293))) == 0) {
            v59 = Object.lookup();
            return null;
            v61 = new Class[3];
            v61[0] = MethodHandles.Lookup.class;
            v61[1] = String.class;
            v61[2] = MethodType.class;
            v68 = MethodType.methodType();
            return null;
            v297 = v59.findStatic();
            return null;
            v73 = new Class[4];
            v73[0] = Object.class;
            v73[1] = Double.TYPE;
            v73[2] = Long.TYPE;
            v73[3] = Long.TYPE;
            v86 = MethodType.methodType();
            v88 = new Object[3];
            v88[0] = v59;
            v88[1] = "\u00f3";
            v88[2] = v86;
            v293 = InternalUtil.invokeMethodHandle();
            v293 = InternalUtil.spreadOf();
            v94 = NewGlobalRef(v293);
            v293 = sub_46EF4360ED20(env, 81082, v94);
        }
        v96 = new Object[4];
        v96[0] = COERCE_DOUBLE(v295);
        v100 = Double.valueOf();
        v96[1] = v100;
        v105 = Long.valueOf();
        v96[2] = v105;
        v106 = Long.valueOf();
        v96[3] = v106;
        v109 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        if (((int)(NativeSupport.raw(81083, v293))) == 0) {
            v111 = Object.lookup();
            return null;
            v113 = new Class[3];
            v113[0] = MethodHandles.Lookup.class;
            v113[1] = String.class;
            v113[2] = MethodType.class;
            v120 = MethodType.methodType();
            return null;
            v299 = v111.findStatic();
            return null;
            v125 = new Class[4];
            v125[0] = Object.class;
            v125[1] = Object.class;
            v125[2] = Long.TYPE;
            v125[3] = Long.TYPE;
            v135 = MethodType.methodType();
            v137 = new Object[3];
            v137[0] = v111;
            v137[1] = "\u00f3";
            v137[2] = v135;
            v293 = InternalUtil.invokeMethodHandle();
            v293 = InternalUtil.spreadOf();
            v141 = NewGlobalRef(v293);
            v293 = sub_46EF4360ED20(env, 81083, v141);
        }
        v143 = new Object[4];
        v143[0] = COERCE_DOUBLE(v295);
        v143[1] = COERCE_DOUBLE(v109);
        v148 = Long.valueOf();
        v143[2] = v148;
        v149 = Long.valueOf();
        v143[3] = v149;
        v153 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        v296 = v298 ^ 0x78776BFAFCF4;
        v296 = new Object[(int)2];
        if (v296 != 0) {
            v296 = Double.valueOf(v294);
            v296[0] = /*value unresolved*/ null;
            v296 = Long.valueOf(9.014204990588001e-304);
            v162 = 9.014204990588001e-304;
            v296[0] = /*value unresolved*/ null;
            if (self == 0.0) {
                // label LABEL_197:
                return null;
            }
            v295 = COERCE_DOUBLE(COERCE_DOUBLE(self).t(9.014204990588001e-304));
            if (((int)(NativeSupport.raw(81084, v293))) == 0) {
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
                v179 = new Class[4];
                v179[0] = Object.class;
                v179[1] = Object.class;
                v179[2] = Long.TYPE;
                v179[3] = Long.TYPE;
                v187 = MethodType.methodType();
                v189 = new Object[3];
                v189[0] = v165;
                v189[1] = "\u00f3";
                v189[2] = v187;
                v293 = InternalUtil.invokeMethodHandle();
                v293 = InternalUtil.spreadOf();
                v195 = NewGlobalRef(v293);
                v293 = sub_46EF4360ED20(env, 81084, v195);
            }
            v197 = new Object[4];
            v197[0] = COERCE_DOUBLE(v153);
            v197[1] = COERCE_DOUBLE(v295);
            v202 = Long.valueOf();
            v197[2] = v202;
            v203 = Long.valueOf();
            v197[3] = v203;
            v207 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        }
    }

    // native EA: 0x46ef3ad499d0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
     boolean M(Object[] arg0) {
            byte v11;
            long v14;
            byte v17;
            double v19;
            long v25;
            long v30;
            long v31;
            long v32;
            long v36;
            byte v38;
            long v44;
            long v47;
            long v52;
            long v59;
            long v65;
            long v68;
            long v70;
            long v76;
            long v79;
            long v82;
            long v85;
            long v90;
            long v91;
            long v95;
            long v97;
            long v98;
            long v99;
            long v104;
            long v105;
            long v107;
            long v109;
            double v111;
            long v112;
            double v113;
            long v117;
            long v120;
            long v125;
            long v128;
            long v130;
            long v138;
            long v140;
            long v145;
            long v147;
            long v150;
            long v151;
            long v153;
            long v155;
            long v156;
            long v162;
            long v163;
            long v167;
            long v169;
            long v170;
            long v172;
            long v174;
            long v180;
            long v182;
            long v188;
            long v189;
            long v194;
            long v196;
            long v199;
            long v201;
            long v207;
            long v209;
            long v210;
            long v216;
            long v218;
            long v223;
            long v225;
            long v231;
            long v235;
            long v237;
            long v243;
            long v245;
            long v247;
            long v251;
            long v252;
            long v258;
            long v262;
            long v268;
            long v270;
            long v271;
            long v276;
            long v279;
            long v281;
            long v287;
            long v289;
            long v291;
            long v296;
            long v297;
            long v301;
            double v303;
            long v304;
            long v305;
            long v307;
            long v310;
            long v312;
            long v314;
            int v316;
            long v317;
            long v318;
            int v319;
            long v321;
            long v324;
            long v330;
            long v331;
            long v336;
            long v338;
            long v344;
            long v349;
            long v358;
            long v360;
            long v366;
            long v368;
            byte v374;
            long v379;
            long v385;
            long v392;
            long v409;
            long v411;
            long v417;
            long v419;
            long v424;
            long v426;
            long v427;
            long v432;
            long v433;
            long v439;
            long v442;
            long v445;
            long v447;
            long v448;
            long v454;
            long v456;
            long v460;
            long v466;
            long v468;
            long v471;
            long v473;
            long v479;
            long v481;
            long v483;
            long v489;
            long v490;
            long v495;
            long v496;
            long v502;
            long v504;
            long v506;
            long v509;
            long v512;
            long v520;
            long v527;
            long v530;
            long v532;
            long v538;
            long v542;
            long v548;
            long v549;
            long v553;
            long v556;
            long v561;
            long v563;
            long v570;
            long v574;
            long v583;
            long v585;
            long v591;
            long v593;
            long v598;
            long v599;
            long v607;
            long v613;
            long v622;
            long v624;
            long v625;
            long v626;
            long v627;
            long v628;
            long v630;

        if (arg0 == 0) {
            // goto LABEL_562;
        }
        if (arg0.length <= 3) {
            // label LABEL_3:
            // goto LABEL_563;
        }
        v11 = arg0[3] instanceof Long;
        if (v11 == 0) {
            // goto LABEL_37;
        }
        if (arg0[3] == 0) {
            // label LABEL_562:
            // label LABEL_563:
            // goto LABEL_564;
        }
        v14 = arg0[3].longValue();
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        v17 = arg0[2] instanceof Double;
        if (v17 == 0) {
            // label LABEL_37:
            // goto LABEL_563;
        }
        if (arg0[2] == 0) {
            // goto LABEL_562;
        }
        v19 = arg0[2].doubleValue();
        if (((int)(NativeSupport.raw(81085, v622))) == 0) {
            v624 = Object.lookup();
            return false;
            v44 = new Class[3];
            v47 = env;
            NativeSupport.raw(a1, v44, 0, MethodHandles.Lookup.class);
            v44[1] = String.class;
            v44[2] = MethodType.class;
            v52 = MethodType.methodType();
            v624.findStatic();
            v59 = new Class[2];
            v65 = GetStaticObjectField(Long.class);
            v59[0] = v65;
            v59[1] = Long.TYPE;
            v68 = MethodType.methodType();
            v70 = new Object[3];
            v70[0] = v624;
            v70[1] = "d";
            v70[2] = v68;
            v622 = InternalUtil.invokeMethodHandle();
            v622 = InternalUtil.spreadOf();
            v76 = NewGlobalRef(v622);
            v622 = sub_46EF4360ED20(a1, 81085, v76);
        }
        v25 = new Object[2];
        v30 = Long.valueOf();
        v25[0] = v30;
        v31 = v14 ^ HV.a;
        v32 = Long.valueOf();
        v25[1] = v32;
        v36 = InternalUtil.invokeSpread();
        v38 = v36.booleanValue();
        if (self.K == 0) {
            // goto LABEL_454;
        }
        v79 = self.K.z0();
        if (self == 0) {
        }
        if (self.K == 0) {
            // goto LABEL_454;
        }
        v82 = self.K.zo();
        if (((int)(NativeSupport.raw(81086, v622))) == 0) {
            v624 = Object.lookup();
            MethodType.methodType = COERCE_DOUBLE(CallSite.class);
            if (MethodType.methodType == 0.0) {
                return false;
            }
            v117 = new Class[3];
            v120 = env;
            NativeSupport.raw(a1, v117, 0, MethodHandles.Lookup.class);
            v117[1] = String.class;
            v117[2] = MethodType.class;
            v125 = MethodType.methodType();
            v626 = v624.findStatic();
            v128 = new Class[4];
            v128[0] = Object.class;
            v130 = env;
            NativeSupport.raw(a1, v128, 1, Object.class);
            v128[2] = Long.TYPE;
            v128[3] = Long.TYPE;
            v138 = MethodType.methodType();
            v140 = new Object[3];
            v140[0] = v624;
            v140[1] = "\u00f3";
            v140[2] = v138;
            v622 = InternalUtil.invokeMethodHandle();
            v622 = InternalUtil.spreadOf();
            v145 = NewGlobalRef(v622);
            v622 = sub_46EF4360ED20(a1, 81086, v145);
        }
        v85 = new Object[4];
        v85[0] = v79;
        v85[1] = v82;
        v90 = Long.valueOf();
        v85[2] = v90;
        v91 = Long.valueOf();
        v85[3] = v91;
        v95 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(81087, v622))) != 0) {
            // goto LABEL_88;
        }
        if (Object.class == 0) {
            // goto LABEL_137;
        }
        if (lookup == 0) {
            // goto LABEL_137;
        }
        v624 = Object.lookup();
        // goto LABEL_137;
        v209 = env;
        v210 = NativeSupport.raw(a1, 3, Class.class, 0);
        v209 = env;
        NativeSupport.raw(a1, v210, 0, MethodHandles.Lookup.class);
        v209 = env;
        NativeSupport.raw(a1, v210, 1, String.class);
        v209 = env;
        NativeSupport.raw(a1, v210, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_137;
        }
        v216 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        v210 = COERCE_DOUBLE(HV.class);
        if (v210 == 0.0) {
            // goto LABEL_137;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_137;
        }
        v218 = env;
        if (self.findStatic == 0) {
            v147 = NativeSupport.raw(a1);
            // goto LABEL_138;
        }
        NativeSupport.raw(a1, aBxes);
        self.findStatic = COERCE_DOUBLE(v624.findStatic());
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        if (Double.class == 0) {
            // goto LABEL_137;
        }
        v223 = env;
        if (Double.TYPE == 0) {
            // goto LABEL_277;
        }
        v627 = NativeSupport.raw(a1, Double.class, Double.TYPE);
        v209 = env;
        if (Class.class == 0) {
            // goto LABEL_212;
        }
        v225 = NativeSupport.raw(a1, 3, Class.class, 0);
        v209 = env;
        if (Object.class == 0) {
            // goto LABEL_212;
        }
        NativeSupport.raw(a1, v225, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_137;
        }
        v223 = env;
        if (Long.TYPE == 0) {
            // label LABEL_277:
            v147 = NativeSupport.raw(a1);
            // goto LABEL_138;
        }
        v231 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v225[1] = v231;
        v225[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_137;
        }
        v235 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        v209 = env;
        v237 = NativeSupport.raw(a1, 3, Object.class, 0, v225, v216);
        v237[0] = v624;
        v237[1] = "u";
        v237[2] = v235;
        if (InternalUtil.class == 0) {
            // goto LABEL_137;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_137;
        }
        v622 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_137;
        }
        v622 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        v243 = NewGlobalRef(v622);
        v622 = sub_46EF4360ED20(a1, 81087, v243);
        // label LABEL_88:
        v97 = env;
        if (Object.class == 0) {
            v151 = NativeSupport.raw(a1);
            // goto LABEL_143;
        }
        v98 = NativeSupport.raw(a1, 3, Object.class, 0, v85);
        v99 = env;
        NativeSupport.raw(a1, v98, 0, v95);
        if (Long.class == 0) {
            // goto LABEL_141;
        }
        if (Long.class == 0) {
            // goto LABEL_141;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_141;
        }
        v104 = Long.valueOf();
        v98[1] = v104;
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        v105 = Long.valueOf();
        v98[2] = v105;
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        // label LABEL_141:
        v151 = NativeSupport.exceptionOccurred();
        // label LABEL_143:
        v153 = env;
        if (Pl.class == 0) {
            // goto LABEL_515;
        }
        if ((NativeSupport.raw(a1, v151, Pl.class)) == 0) {
            // goto LABEL_516;
        }
        // goto LABEL_145;
        v109 = v107.method();
        v111 = v109.doubleValue();
        self.findStatic = v111;
        v626 = (int)(v111 >>> 32);
        if (v38 != 0) {
            // label LABEL_346:
            self.findStatic = self.findStatic;
            if (arg0.length <= 1) {
                // goto LABEL_455;
            }
            v374 = arg0[1] instanceof Double;
            if (v374 == 0) {
                // label LABEL_455:
                // label LABEL_564:
                return false;
            }
            if (arg0[1] != 0) {
                arg0[1].doubleValue();
                if (((int)(NativeSupport.raw(81091, v622))) == 0) {
                    v625 = Object.lookup();
                    return false;
                    v379 = new Class[3];
                    v379[0] = MethodHandles.Lookup.class;
                    v379[1] = String.class;
                    v379[2] = MethodType.class;
                    v385 = MethodType.methodType();
                    v625 = v625.findStatic();
                    v392 = new Class[6];
                    v392[0] = Object.class;
                    v392[1] = Double.TYPE;
                    v392[2] = Double.TYPE;
                    v392[3] = Double.TYPE;
                    v392[4] = Long.TYPE;
                    v392[5] = Long.TYPE;
                    v409 = MethodType.methodType();
                    v411 = new Object[3];
                    v411[0] = v625;
                    v411[1] = "\u00f3";
                    v411[2] = v409;
                    v622 = InternalUtil.invokeMethodHandle();
                    v622 = InternalUtil.spreadOf();
                    v417 = NewGlobalRef(v622);
                    v622 = sub_46EF4360ED20(a1, 81091, v417);
                }
                v419 = new Object[6];
                v419[0] = v95;
                v424 = Double.valueOf();
                v419[1] = v424;
                v426 = Double.valueOf();
                v419[2] = v426;
                v427 = Double.valueOf();
                v419[3] = v427;
                v432 = Long.valueOf();
                v419[4] = v432;
                v433 = Long.valueOf();
                v419[5] = v433;
                v624 = InternalUtil.invokeSpread();
                if (arg0.length <= 0) {
                } else {
                    v439 = env;
                    if (W5.class == 0) {
                        // goto LABEL_511;
                    }
                    if ((NativeSupport.raw(a1, arg0[0], W5.class)) != 0) {
                        if (self == 0) {
                            v439 = env;
                            if (NullPointerException.class == 0) {
                                // goto LABEL_511;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_509;
                            }
                        }
                        if (HV.class == 0) {
                            // label LABEL_463:
                            v502 = NativeSupport.exceptionOccurred();
                            // goto LABEL_512;
                        }
                        v439 = env;
                        if (self.K == 0) {
                            // label LABEL_511:
                            v502 = NativeSupport.raw(a1);
                            // goto LABEL_512;
                        }
                        v442 = NativeSupport.raw(a1, self, self.K);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_509;
                        }
                        if (fp.class == 0) {
                            // goto LABEL_463;
                        }
                        if (self.zM == 0) {
                            // goto LABEL_463;
                        }
                        if (v442 != 0) {
                            v627 = v442.zM();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_509;
                            }
                            if (((int)(NativeSupport.raw(81092, v622))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_509;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_509;
                                }
                                v445 = Object.lookup();
                                // goto LABEL_509;
                                v447 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_510;
                                }
                                v448 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v447 = env;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_510;
                                }
                                NativeSupport.raw(a1, v448, 0, MethodHandles.Lookup.class);
                                v447 = env;
                                if (String.class == 0) {
                                    // goto LABEL_510;
                                }
                                NativeSupport.raw(a1, v448, 1, String.class);
                                v447 = env;
                                if (MethodType.class == 0) {
                                    // goto LABEL_510;
                                }
                                NativeSupport.raw(a1, v448, 2, MethodType.class);
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_509;
                                }
                                v454 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_509;
                                }
                                // goto LABEL_509;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_509;
                                }
                                v456 = env;
                                if (self.findStatic == 0) {
                                    // goto LABEL_518;
                                }
                                v613 = NativeSupport.raw(a1, aBxes);
                                v628 = v445.findStatic();
                                // goto LABEL_509;
                                v447 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_510;
                                }
                                v460 = NativeSupport.raw(a1, 4, Class.class, 0, v613, v454, MethodHandles.Lookup.class);
                                v447 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_510;
                                }
                                NativeSupport.raw(a1, v460, 0, Object.class);
                                v460[1] = Object.class;
                                if (Long.class == 0) {
                                    // goto LABEL_509;
                                }
                                v466 = env;
                                if (Long.TYPE == 0) {
                                    // label LABEL_519:
                                    v496 = NativeSupport.raw(a1);
                                    // label LABEL_520:
                                    v150 = env;
                                    if ((NativeSupport.raw(a1, v496, Pl.class)) != 0) {
                                        // goto LABEL_522;
                                    }
                                    // label LABEL_567:
                                    Throw(v496);
                                    return false;
                                    // label LABEL_566:
                                    NativeSupport.raw(a1);
                                    // goto LABEL_567;
                                }
                                v468 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v460[2] = v468;
                                v460[3] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_509;
                                }
                                v471 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_509;
                                }
                                v447 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_510;
                                }
                                v473 = NativeSupport.raw(a1, 3, Object.class, 0, v460);
                                v473[0] = v445;
                                v473[1] = "\u00f3";
                                v473[2] = v471;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_509;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_509;
                                }
                                v622 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_509;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_509;
                                }
                                v622 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_509;
                                }
                                v479 = NewGlobalRef(v622);
                                v622 = sub_46EF4360ED20(a1, 81092, v479);
                            }
                            v481 = env;
                            v483 = NativeSupport.raw(a1, 4, Object.class, 0);
                            v483[0] = arg0[0];
                            v483[1] = v627;
                            if (Long.class == 0) {
                                // goto LABEL_509;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_509;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_509;
                            }
                            v489 = Long.valueOf();
                            v483[2] = v489;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_509;
                            }
                            v490 = Long.valueOf();
                            v483[3] = v490;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_509;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_509;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_509;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_509;
                            }
                            v625 = InternalUtil.invokeSpread();
                            v495 = env;
                            if (NativeSupport.hasException()) {
                                v496 = NativeSupport.raw(a1);
                                // goto LABEL_520;
                            }
                            if ((NativeSupport.raw(a1)) != 0) {
                                // goto LABEL_509;
                            }
                            if (((int)(NativeSupport.raw(81093, v622))) != 0) {
                                // label LABEL_496:
                                v447 = env;
                                v542 = NativeSupport.raw(a1, 4, Object.class, 0, v483);
                                v542[0] = v625;
                                v542[1] = v624;
                                v548 = Long.valueOf();
                                v542[2] = v548;
                                v549 = Long.valueOf();
                                v542[3] = v549;
                                v553 = InternalUtil.invokeSpread();
                                v553.doubleValue();
                                return false;
                                // goto LABEL_509;
                                // goto LABEL_510;
                            }
                            // label LABEL_509:
                            v496 = NativeSupport.exceptionOccurred();
                            // goto LABEL_520;
                            v447 = env;
                            if (Class.class == 0) {
                                // goto LABEL_510;
                            }
                            v506 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v447 = env;
                            // label LABEL_510:
                            v496 = NativeSupport.raw(a1);
                            // goto LABEL_520;
                            NativeSupport.raw(a1, v506, 2, v509);
                            if (methodType == 0) {
                                // goto LABEL_509;
                            }
                            v512 = Object.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_509;
                            }
                            // goto LABEL_509;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_509;
                            }
                            v456 = env;
                            NativeSupport.raw(a1, aBxes);
                            v627 = v504.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_509;
                            }
                            if (Double.class == 0) {
                                // goto LABEL_509;
                            }
                            v466 = env;
                            NativeSupport.raw(a1, Double.class, Double.TYPE);
                            v447 = env;
                            if (Class.class == 0) {
                                // goto LABEL_510;
                            }
                            v520 = NativeSupport.raw(a1, 4, Class.class, 0);
                            v447 = env;
                            if (Object.class == 0) {
                                // goto LABEL_510;
                            }
                            NativeSupport.raw(a1, v520, 0, Object.class);
                            v520[1] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_509;
                            }
                            v466 = env;
                            v527 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v520[2] = v527;
                            v520[3] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_509;
                            }
                            v530 = Object.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_509;
                            }
                            v447 = env;
                            v532 = NativeSupport.raw(a1, 3, Object.class, 0, v520, v512);
                            v532[0] = v504;
                            v532[1] = "\u00f3";
                            v532[2] = v530;
                            v622 = InternalUtil.invokeMethodHandle();
                            v622 = InternalUtil.spreadOf();
                            v538 = NewGlobalRef(v622);
                            v622 = sub_46EF4360ED20(a1, 81093, v538);
                            // goto LABEL_496;
                            // goto LABEL_509;
                            // goto LABEL_510;
                            // goto LABEL_519;
                            // label LABEL_518:
                            v496 = NativeSupport.raw(a1);
                            // goto LABEL_520;
                            v502 = NativeSupport.raw(a1);
                            // label LABEL_512:
                            v153 = env;
                            if ((NativeSupport.raw(a1, v502, Pl.class)) != 0) {
                                // label LABEL_522:
                                if (((int)(NativeSupport.raw(81094, v622))) == 0) {
                                    v561 = Object.lookup();
                                    return false;
                                    v563 = new Class[3];
                                    v563[0] = MethodHandles.Lookup.class;
                                    v563[1] = String.class;
                                    v563[2] = MethodType.class;
                                    v570 = MethodType.methodType();
                                    return false;
                                    self.findStatic = COERCE_DOUBLE(v561.findStatic());
                                    return false;
                                    v574 = new Class[3];
                                    v574[0] = Object.class;
                                    v574[1] = Long.TYPE;
                                    v574[2] = Long.TYPE;
                                    v583 = MethodType.methodType();
                                    v585 = new Object[3];
                                    v585[0] = v561;
                                    v585[1] = "d";
                                    v585[2] = v583;
                                    v622 = InternalUtil.invokeMethodHandle();
                                    v622 = InternalUtil.spreadOf();
                                    v591 = NewGlobalRef(v622);
                                    v622 = sub_46EF4360ED20(a1, 81094, v591);
                                }
                                v593 = new Object[3];
                                v593[0] = v502;
                                v598 = Long.valueOf();
                                v593[1] = v598;
                                v599 = Long.valueOf();
                                v593[2] = v599;
                                v305 = InternalUtil.invokeSpread();
                                if (v305 != 0) {
                                    // goto LABEL_561;
                                }
                                // goto LABEL_562;
                                return false;
                            }
                            // label LABEL_516:
                            v556 = env;
                            // label LABEL_517:
                            NativeSupport.raw(a1, v502);
                            return false;
                            // label LABEL_515:
                            NativeSupport.raw(a1);
                            // goto LABEL_516;
                        }
        }
                }
                v439 = env;
                NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
                // goto LABEL_463;
                // goto LABEL_511;
            }
            // label LABEL_454:
            // goto LABEL_455;
        }
        if (self == 0) {
            v245 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_336;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_266;
            }
        }
        if (HV.class == 0) {
            // goto LABEL_280;
        }
        v245 = env;
        v247 = NativeSupport.raw(a1, self, self.K);
        if (NativeSupport.hasException()) {
            // goto LABEL_266;
        }
        if (fp.class == 0) {
            // goto LABEL_280;
        }
        if (self.zn == 0) {
            // goto LABEL_280;
        }
        if (v247 != 0) {
            v625 = v247.zn();
            if (NativeSupport.hasException()) {
                // goto LABEL_266;
            }
            if (((int)(NativeSupport.raw(81088, v622))) != 0) {
                // goto LABEL_253;
            }
            if (Object.class == 0) {
                // goto LABEL_266;
            }
            if (lookup == 0) {
                // goto LABEL_266;
            }
            v627 = Object.lookup();
            // goto LABEL_266;
            v251 = env;
            if (Class.class == 0) {
                // goto LABEL_283;
            }
            v252 = NativeSupport.raw(a1, 3, Class.class, 0);
            v251 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_283;
            }
            NativeSupport.raw(a1, v252, 0, MethodHandles.Lookup.class);
            v251 = env;
            if (String.class == 0) {
                // goto LABEL_283;
            }
            NativeSupport.raw(a1, v252, 1, String.class);
            v251 = env;
            if (MethodType.class == 0) {
                // goto LABEL_283;
            }
            NativeSupport.raw(a1, v252, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_266;
            }
            v258 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_266;
            }
            if (HV.class == 0) {
                // goto LABEL_266;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_266;
            }
            v262 = env;
            if (self.findStatic == 0) {
                v304 = NativeSupport.raw(a1);
                // goto LABEL_284;
            }
            NativeSupport.raw(a1, aBxes);
            v627 = v627.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_266;
            }
            if (Double.class == 0) {
                // goto LABEL_266;
            }
            v268 = env;
            v630 = NativeSupport.raw(a1, Double.class, Double.TYPE);
            v251 = env;
            // label LABEL_283:
            v304 = NativeSupport.raw(a1);
            // label LABEL_284:
            v314 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_567;
            }
            if ((NativeSupport.raw(a1, v304, Pl.class)) == 0) {
                if ((v304 instanceof Pl) == 0) {
                    // goto LABEL_567;
                }
                // goto LABEL_296;
            }
            // goto LABEL_145;
            NativeSupport.raw(a1, v270, 0, v271);
            if (Long.class == 0) {
                // goto LABEL_266;
            }
            v268 = env;
            v276 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v270[1] = v276;
            v270[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_266;
            }
            v279 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_266;
            }
            v251 = env;
            v281 = NativeSupport.raw(a1, 3, Object.class, 0, v270, v258);
            v281[0] = v627;
            v281[1] = "u";
            v281[2] = v279;
            if (InternalUtil.class == 0) {
                // goto LABEL_266;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_266;
            }
            v622 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_266;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_266;
            }
            v622 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_266;
            }
            v287 = NewGlobalRef(v622);
            v622 = sub_46EF4360ED20(a1, 81088, v287);
            // label LABEL_253:
            v289 = env;
            v291 = NativeSupport.raw(a1, 3, Object.class, 0);
            v291[0] = v625;
            v296 = Long.valueOf();
            v291[1] = v296;
            if (NativeSupport.hasException()) {
                // goto LABEL_266;
            }
            v297 = Long.valueOf();
            v291[2] = v297;
            if (NativeSupport.hasException()) {
                // goto LABEL_266;
            }
            v301 = InternalUtil.invokeSpread();
            v303 = v301.doubleValue();
            if (v31 >= 0xEAB0B90C71676368) {
                if ((v111 - v303) < 0.3) {
                    return false;
                }
                v319 = (int)v19;
                v318 = (int)(v19 >>> 32);
            } else {
                v316 = (int)v303;
                v317 = v303 & 0xFFFFFFFF00000000;
            }
            v113 = (COERCE_DOUBLE((v626 << 32) | self.findStatic)) - (COERCE_DOUBLE(v317 | v316));
            v112 = (int)(v113 >>> 32);
            // goto LABEL_346;
            // goto LABEL_266;
            // goto LABEL_280;
            // label LABEL_266:
            v304 = NativeSupport.exceptionOccurred();
            // goto LABEL_284;
            // label LABEL_280:
            v312 = NativeSupport.exceptionOccurred();
            // goto LABEL_337;
            v312 = NativeSupport.raw(a1);
            // label LABEL_337:
            v368 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_516;
            }
            if ((NativeSupport.raw(a1, v312, Pl.class)) == 0) {
                v307 = env;
                // label LABEL_340:
                if ((NativeSupport.raw(a1, v312, Pl.class)) == 0) {
                    // goto LABEL_516;
                }
                // goto LABEL_296;
            }
            // label LABEL_145:
            if (((int)(NativeSupport.raw(81089, v622))) != 0) {
                // goto LABEL_146;
            }
            if (Object.class == 0) {
                // goto LABEL_293;
            }
            if (lookup == 0) {
                // goto LABEL_293;
            }
            v172 = Object.lookup();
            // goto LABEL_293;
            v155 = env;
            if (Class.class == 0) {
                // goto LABEL_185;
            }
            v174 = NativeSupport.raw(a1, 3, Class.class, 0);
            v155 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_185;
            }
            NativeSupport.raw(a1, v174, 0, MethodHandles.Lookup.class);
            v155 = env;
            if (String.class == 0) {
                // goto LABEL_185;
            }
            NativeSupport.raw(a1, v174, 1, String.class);
            v155 = env;
            if (MethodType.class == 0) {
                // goto LABEL_185;
            }
            NativeSupport.raw(a1, v174, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_293;
            }
            v180 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_293;
            }
            // goto LABEL_293;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_293;
            }
            v182 = env;
            if (self.findStatic == 0) {
                v170 = NativeSupport.raw(a1);
                // goto LABEL_294;
            }
            v607 = NativeSupport.raw(a1, aBxes);
            v624 = v172.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_293;
            }
            if (Pl.class == 0) {
                v305 = NativeSupport.exceptionOccurred();
                // goto LABEL_561;
            }
            v188 = env;
            v189 = NativeSupport.raw(a1, 3, Class.class, 0, v607, v180, MethodHandles.Lookup.class);
            v188 = env;
            NativeSupport.raw(a1, v189, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_184;
            }
            v194 = env;
            if (Long.TYPE == 0) {
                v207 = NativeSupport.raw(a1);
                // goto LABEL_274;
            }
            v196 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v189[1] = v196;
            v189[2] = Long.TYPE;
            // label LABEL_184:
            // label LABEL_274:
            v307 = env;
            // goto LABEL_340;
            v188 = env;
            v201 = NativeSupport.raw(a1, 3, Object.class, 0, v189);
            v201[0] = v172;
            v201[1] = "d";
            v201[2] = v199;
            v622 = InternalUtil.invokeMethodHandle();
            v622 = InternalUtil.spreadOf();
            v310 = NewGlobalRef(v622);
            v622 = sub_46EF4360ED20(a1, 81089, v310);
            // label LABEL_146:
            v155 = env;
            v156 = NativeSupport.raw(a1, 3, Object.class, 0);
            v156[0] = v207;
            v162 = Long.valueOf();
            v156[1] = v162;
            v163 = Long.valueOf();
            v156[2] = v163;
            v167 = InternalUtil.invokeSpread();
            v169 = env;
            if (NativeSupport.hasException()) {
                v170 = NativeSupport.raw(a1);
                // label LABEL_294:
                v153 = env;
                if (Pl.class == 0) {
                    // goto LABEL_515;
                }
                if ((NativeSupport.raw(a1, v170, Pl.class)) == 0) {
                    // goto LABEL_516;
                }
                // label LABEL_296:
                if (((int)(NativeSupport.raw(81090, v622))) == 0) {
                    v336 = Object.lookup();
                    return false;
                    v338 = new Class[3];
                    v338[0] = MethodHandles.Lookup.class;
                    v338[1] = String.class;
                    v338[2] = MethodType.class;
                    v344 = MethodType.methodType();
                    return false;
                    v624 = v336.findStatic();
                    return false;
                    v349 = new Class[3];
                    v349[0] = Object.class;
                    v349[1] = Long.TYPE;
                    v349[2] = Long.TYPE;
                    v358 = MethodType.methodType();
                    v360 = new Object[3];
                    v360[0] = v336;
                    v360[1] = "d";
                    v360[2] = v358;
                    v622 = InternalUtil.invokeMethodHandle();
                    v622 = InternalUtil.spreadOf();
                    v366 = NewGlobalRef(v622);
                    v622 = sub_46EF4360ED20(a1, 81090, v366);
                }
                v324 = new Object[3];
                v324[0] = v170;
                v330 = Long.valueOf();
                v324[1] = v330;
                v331 = Long.valueOf();
                v324[2] = v331;
                v305 = InternalUtil.invokeSpread();
                if (v305 == 0) {
                    // goto LABEL_454;
                }
                // label LABEL_561:
                v556 = env;
                // goto LABEL_517;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v167 != 0) {
                    Throw(v167);
                } else {
                    v321 = env;
                    if (NullPointerException.class == 0) {
                        v170 = NativeSupport.raw(a1);
                        // goto LABEL_294;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_293:
            v170 = NativeSupport.exceptionOccurred();
            // goto LABEL_294;
            // label LABEL_185:
            v170 = NativeSupport.raw(a1);
            // goto LABEL_294;
            // goto LABEL_184;
            v207 = NativeSupport.raw(a1);
            // goto LABEL_274;
            // goto LABEL_283;
            v304 = NativeSupport.raw(a1);
            // goto LABEL_284;
        }
        v245 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_280;
        // label LABEL_336:
        v312 = NativeSupport.raw(a1);
        // goto LABEL_337;
        // goto LABEL_137;
        // goto LABEL_141;
        // label LABEL_137:
        v147 = NativeSupport.exceptionOccurred();
        // label LABEL_138:
        v150 = env;
        if (Pl.class == 0) {
            // goto LABEL_566;
        }
        if ((NativeSupport.raw(a1, v147, Pl.class)) == 0) {
            // goto LABEL_567;
        }
        // goto LABEL_145;
        // label LABEL_212:
        v147 = NativeSupport.raw(a1);
        // goto LABEL_138;
    }

    // native EA: 0x46ef3ad50620  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void g(Object[] arg0) {
            byte v8;
            long v15;
            int v20;
            long v28;
            long v32;
            long v36;
            long v40;
            long v49;
            long v51;
            long v58;
            long v67;
            long v74;
            long v76;
            long v82;
            long v87;
            long v88;
            Object[] v89 = new Object[8];

        v87.m256i_i64[0] = arg0;
        v87.m256i_i32[2] = 0;
        if (arg0 == 0) {
            // goto LABEL_51;
        }
        if (arg0.length <= 0) {
            // goto LABEL_51;
        }
        v87.m256i_i64[0] = arg0[0];
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_51:
            return;
        }
        if (v87.m256i_i64[0] == 0) {
            // goto LABEL_53;
        }
        v87.m256i_i64[0] = v87.m256i_i64[0].longValue();
        v15 = HV.a ^ v87.m256i_i64[0];
        v87.m256i_i64[1] = 0xFC18BAB0A61;
        v87.m256i_i64[0] = v15 ^ 0xFC18BAB0A61;
        v87.m256i_i64[1] = i5.Y;
        v87.m256i_i32[4] = 2;
        v87.m256i_i64[2] = new Object[v87.m256i_u32[4]];
        if (v87.m256i_i64[2] == 0) {
            return;
        }
        *(v87.m256i_u64[2]) = *(v87.m256i_u64[1]);
        v20 = *(v87.m256i_u64[2]);
        v87.m256i_i64[1] = v87.m256i_i64[3];
        v87.m256i_i64[2] = v87.m256i_i64[3];
        v88 = 1;
        v87.m256i_i64[3] = v88;
        if (v87.m256i_i64[1] == 0) {
            // goto LABEL_53;
        }
        *((v20) + 1)[0] = /*value unresolved*/ null;
        *(v87.m256i_u64[1]) = *v87.m256i_i8;
        v87.m256i_i64[0] = v87.m256i_i64[2];
        *(v87.m256i_u64[2]) = *(v87.m256i_u64[1]);
        v87.m256i_i64[1] = v87.m256i_i64[3];
        v87.m256i_i64[2] = Long.valueOf(v87.m256i_u64[2]);
        v87.m256i_i32[6] = 0;
        v87.m256i_i64[2] = v87.m256i_i64[3];
        v87.m256i_i64[3] = v87.m256i_i64[2];
        v87.m256i_i64[1][0] = /*value unresolved*/ null;
        if (self != 0) {
            self.w(v87);
            v87.m256i_i64[0] = 0;
            self.K = v87.m256i_i64[0];
            v87.m256i_i32[0] = 16147;
            v87.m256i_i64[2] = v15;
            v87.m256i_i64[1] = v15 ^ 0x19A46E351B7350D7;
            if (((int)(NativeSupport.raw(81095, stack))) == 0) {
                v49 = Object.lookup();
                return;
                v51 = new Class[3];
                v51[0] = MethodHandles.Lookup.class;
                v51[1] = String.class;
                v51[2] = MethodType.class;
                v58 = MethodType.methodType();
                return;
                v49.findStatic();
                v67 = new Class[2];
                v67[0] = Integer.TYPE;
                v67[1] = Long.TYPE;
                v74 = MethodType.methodType();
                v76 = new Object[3];
                v76[0] = v49;
                v76[1] = "y";
                v76[2] = v74;
                v82 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v28 = new Object[2];
            v32 = Integer.valueOf();
            v28[0] = v32;
            v36 = Long.valueOf();
            v28[1] = v36;
            v40 = InternalUtil.invokeSpread();
            v87.m256i_i32[0] = v40.intValue();
            self.b = v87.m256i_u8[0];
        } else {
            // label LABEL_53:
        }
    }

    // native EA: 0x46ef3ad516a0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean k(Object[] arg0) {
            byte v8;
            long v11;
            long v17;
            long v22;
            long v23;
            long v24;
            long v28;
            byte v30;
            double v34;
            long v36;
            long v37;
            byte v39;
            long v41;
            double v42;
            long v44;
            long v45;
            long v51;
            long v53;
            long v56;
            long v62;
            long v68;
            long v74;
            long v77;
            long v79;
            long v85;
            long v88;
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
            long v120;
            long v122;
            long v127;
            long v128;
            long v133;
            long v135;
            long v139;
            long v140;
            long v143;
            long v144;
            long v150;
            long v151;
            long v155;
            long v157;
            long v158;
            long v160;
            long v162;
            long v169;
            long v171;
            long v176;
            long v177;
            long v182;
            long v184;
            long v188;
            long v189;
            long v192;
            long v198;
            long v199;
            long v203;
            long v206;
            long v208;
            long v215;
            long v220;
            long v223;
            long v231;
            long v233;
            long v239;
            long v243;
            long v245;
            long v248;
            long v251;
            long v253;
            long v260;
            long v265;
            long v268;
            long v276;
            long v278;
            long v287;
            long v289;
            long v296;
            long v301;
            long v304;
            long v312;
            long v314;
            long v320;
            long v324;
            long v327;
            long v333;
            long v336;
            long v342;
            long v344;
            long v346;
            long v357;

        if (arg0 == 0) {
            // goto LABEL_184;
        }
        if (arg0.length <= 0) {
            // goto LABEL_185;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_185;
        }
        if (arg0[0] == 0) {
            // goto LABEL_184;
        }
        v11 = arg0[0].longValue();
        if (((int)(NativeSupport.raw(81096, v357))) == 0) {
            v51 = Object.lookup();
            return false;
            v53 = new Class[3];
            v56 = env;
            NativeSupport.raw(a1, v53, 0, MethodHandles.Lookup.class);
            v53[1] = String.class;
            v53[2] = MethodType.class;
            v62 = MethodType.methodType();
            v51.findStatic();
            v68 = new Class[2];
            v74 = GetStaticObjectField(Long.class);
            v68[0] = v74;
            v68[1] = Long.TYPE;
            v77 = MethodType.methodType();
            v79 = new Object[3];
            v79[0] = v51;
            v79[1] = "d";
            v79[2] = v77;
            v357 = InternalUtil.invokeMethodHandle();
            v357 = InternalUtil.spreadOf();
            v85 = NewGlobalRef(v357);
            v357 = sub_46EF4360ED20(a1, 81096, v85);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = v11 ^ HV.a;
        v24 = Long.valueOf();
        v17[1] = v24;
        v28 = InternalUtil.invokeSpread();
        v30 = v28.booleanValue();
        if (self.K != 0) {
            v34 = self.K.c();
            // goto LABEL_33;
            v36 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_94;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_33:
            v36 = env;
            v37 = NativeSupport.raw(a1, self, self.K);
            if (NativeSupport.hasException()) {
                // goto LABEL_91;
            }
            if (fp.class == 0) {
                // goto LABEL_91;
            }
            if (self.YS == 0) {
                // goto LABEL_91;
            }
            if (v37 != 0) {
                v39 = v37.YS();
                if (v30 == 0) {
                    // label LABEL_48:
                    // goto LABEL_49;
                    v44 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_271;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_49:
                    v44 = env;
                    v45 = NativeSupport.raw(a1, self, self.K);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_223;
                    }
                    if (fp.class == 0) {
                        // goto LABEL_223;
                    }
                    if (self.J == 0) {
                        // goto LABEL_223;
                    }
                    if (v45 != 0) {
                        v45.J();
                        // label LABEL_216:
                        // goto LABEL_217;
                        v243 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_230;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_217:
                        v243 = env;
                        NativeSupport.raw(a1, self, self.G);
                        return false;
                        // goto LABEL_229;
                        // label LABEL_230:
                        v248 = NativeSupport.raw(a1);
                        // label LABEL_231:
                        v92 = env;
                        if ((NativeSupport.raw(a1, v248, Pl.class)) != 0) {
                            if (((int)(NativeSupport.raw(81101, v357))) == 0) {
                                v251 = Object.lookup();
                                return false;
                                v253 = new Class[3];
                                v253[0] = MethodHandles.Lookup.class;
                                v253[1] = String.class;
                                v253[2] = MethodType.class;
                                v260 = MethodType.methodType();
                                return false;
                                v251.findStatic();
                                return false;
                                v265 = new Class[3];
                                v268 = env;
                                NativeSupport.raw(a1, v265, 0, Object.class);
                                v265[1] = Long.TYPE;
                                v265[2] = Long.TYPE;
                                v276 = MethodType.methodType();
                                v278 = new Object[3];
                                v278[0] = v251;
                                v278[1] = "d";
                                v278[2] = v276;
                                v357 = InternalUtil.invokeMethodHandle();
                                v357 = InternalUtil.spreadOf();
                                v239 = NewGlobalRef(v357);
                                // label LABEL_303:
                                v357 = sub_46EF4360ED20(a1, 81101, v239);
                                // goto LABEL_174;
                            }
                            // goto LABEL_174;
                        }
                        // goto LABEL_305;
                        // goto LABEL_304;
                        // label LABEL_229:
                        v248 = NativeSupport.exceptionOccurred();
                        // goto LABEL_231;
                        // goto LABEL_223;
                    }
                    v44 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_223;
                    // label LABEL_271:
                    v245 = NativeSupport.raw(a1);
                    // label LABEL_272:
                    v92 = env;
                    if ((NativeSupport.raw(a1, v245, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(81100, v357))) == 0) {
                            v287 = Object.lookup();
                            return false;
                            v289 = new Class[3];
                            v289[0] = MethodHandles.Lookup.class;
                            v289[1] = String.class;
                            v289[2] = MethodType.class;
                            v296 = MethodType.methodType();
                            return false;
                            v287.findStatic();
                            return false;
                            v301 = new Class[3];
                            v304 = env;
                            NativeSupport.raw(a1, v301, 0, Object.class);
                            v301[1] = Long.TYPE;
                            v301[2] = Long.TYPE;
                            v312 = MethodType.methodType();
                            v314 = new Object[3];
                            v314[0] = v287;
                            v314[1] = "d";
                            v314[2] = v312;
                            v357 = InternalUtil.invokeMethodHandle();
                            v357 = InternalUtil.spreadOf();
                            v239 = NewGlobalRef(v357);
                            // goto LABEL_303;
                        }
                        // label LABEL_174:
                        v192 = new Object[3];
                        v192[0] = v245;
                        v198 = Long.valueOf();
                        v192[1] = v198;
                        v199 = Long.valueOf();
                        v192[2] = v199;
                        v203 = InternalUtil.invokeSpread();
                        if (v203 == 0) {
                            // goto LABEL_184;
                        }
                        // goto LABEL_311;
                        return false;
                    }
                    // label LABEL_305:
                    v320 = env;
                    // label LABEL_306:
                    NativeSupport.raw(a1, v245);
                    return false;
                    // label LABEL_304:
                    NativeSupport.raw(a1);
                    // goto LABEL_305;
                    // label LABEL_223:
                    v245 = NativeSupport.exceptionOccurred();
                    // goto LABEL_272;
                }
                if (v39 == 0) {
                    return false;
                }
                if (v23 <= 0) {
                    // goto LABEL_216;
                }
                // goto LABEL_44;
                v41 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_314;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_44:
                v41 = env;
                v42 = double(a1, self, self.G);
                if (v34 < v42) {
                    return false;
                }
                // goto LABEL_48;
                // goto LABEL_150;
                // label LABEL_314:
                v158 = NativeSupport.raw(a1);
                // goto LABEL_171;
                // label LABEL_150:
                v158 = NativeSupport.exceptionOccurred();
                // goto LABEL_171;
                // goto LABEL_91;
            }
            v36 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_91;
            // label LABEL_94:
            v88 = NativeSupport.raw(a1);
            // label LABEL_95:
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_304;
            }
            if ((NativeSupport.raw(a1, v88, Pl.class)) == 0) {
                // goto LABEL_305;
            }
            if (((int)(NativeSupport.raw(81097, v357))) != 0) {
                // label LABEL_98:
                v94 = env;
                v95 = NativeSupport.raw(a1, 3, Object.class, 0);
                v95[0] = v88;
                v101 = Long.valueOf();
                v95[1] = v101;
                v102 = Long.valueOf();
                v95[2] = v102;
                v106 = InternalUtil.invokeSpread();
                v108 = env;
                if (NativeSupport.hasException()) {
                    v109 = NativeSupport.raw(a1);
                    // label LABEL_133:
                    v92 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_304;
                    }
                    if ((NativeSupport.raw(a1, v109, Pl.class)) == 0) {
                        // goto LABEL_305;
                    }
                    // label LABEL_135:
                    if (((int)(NativeSupport.raw(81098, v357))) != 0) {
                        // goto LABEL_136;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_150;
                    }
                    if (lookup == 0) {
                        // goto LABEL_150;
                    }
                    v160 = Object.lookup();
                    // goto LABEL_150;
                    v143 = env;
                    if (Class.class == 0) {
                        // goto LABEL_170;
                    }
                    v162 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v143 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_170;
                    }
                    NativeSupport.raw(a1, v162, 0, MethodHandles.Lookup.class);
                    v143 = env;
                    if (String.class == 0) {
                        // goto LABEL_170;
                    }
                    NativeSupport.raw(a1, v162, 1, String.class);
                    v143 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_170;
                    }
                    NativeSupport.raw(a1, v162, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_150;
                    }
                    v169 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_150;
                    }
                    // goto LABEL_150;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_150;
                    }
                    v171 = env;
                    if (self.findStatic == 0) {
                        v158 = NativeSupport.raw(a1);
                        // goto LABEL_171;
                    }
                    v346 = NativeSupport.raw(a1, aBxes);
                    v160.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_150;
                    }
                    v176 = env;
                    v177 = NativeSupport.raw(a1, 3, Class.class, 0, v346, v169, MethodHandles.Lookup.class);
                    v176 = env;
                    NativeSupport.raw(a1, v177, 0, Object.class);
                    if (Long.class == 0) {
                        // label LABEL_169:
                        v189 = NativeSupport.exceptionOccurred();
                        // goto LABEL_336;
                    }
                    v182 = env;
                    if (Long.TYPE == 0) {
                        v189 = NativeSupport.raw(a1);
                        // goto LABEL_336;
                    }
                    v184 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v177[1] = v184;
                    v177[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_169;
                    }
                    v188 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_169;
                    }
                    v176 = env;
                    v336 = NativeSupport.raw(a1, 3, Object.class, 0, v177);
                    v336[0] = v160;
                    v336[1] = "d";
                    v336[2] = v188;
                    v357 = InternalUtil.invokeMethodHandle();
                    v357 = InternalUtil.spreadOf();
                    v342 = NewGlobalRef(v357);
                    v357 = sub_46EF4360ED20(a1, 81098, v342);
                    // label LABEL_136:
                    v143 = env;
                    v144 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v144[0] = v109;
                    v150 = Long.valueOf();
                    v144[1] = v150;
                    v151 = Long.valueOf();
                    v144[2] = v151;
                    v155 = InternalUtil.invokeSpread();
                    v157 = env;
                    if (NativeSupport.hasException()) {
                        v158 = NativeSupport.raw(a1);
                        // label LABEL_171:
                        v92 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_304;
                        }
                        if ((NativeSupport.raw(a1, v158, Pl.class)) == 0) {
                            // goto LABEL_305;
                        }
                        // label LABEL_173:
                        if (((int)(NativeSupport.raw(81099, v357))) == 0) {
                            v206 = Object.lookup();
                            return false;
                            v208 = new Class[3];
                            v208[0] = MethodHandles.Lookup.class;
                            v208[1] = String.class;
                            v208[2] = MethodType.class;
                            v215 = MethodType.methodType();
                            return false;
                            v206.findStatic();
                            return false;
                            v220 = new Class[3];
                            v223 = env;
                            NativeSupport.raw(a1, v220, 0, Object.class);
                            v220[1] = Long.TYPE;
                            v220[2] = Long.TYPE;
                            v231 = MethodType.methodType();
                            v233 = new Object[3];
                            v233[0] = v206;
                            v233[1] = "d";
                            v233[2] = v231;
                            v357 = InternalUtil.invokeMethodHandle();
                            v357 = InternalUtil.spreadOf();
                            v239 = NewGlobalRef(v357);
                            // goto LABEL_303;
                        }
                        // goto LABEL_174;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v155 != 0) {
                            Throw(v155);
                        } else {
                            v41 = env;
                            if (NullPointerException.class == 0) {
                                // goto LABEL_314;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                    }
                    // goto LABEL_150;
                    // label LABEL_170:
                    v158 = NativeSupport.raw(a1);
                    // goto LABEL_171;
                    // goto LABEL_169;
                    v189 = NativeSupport.raw(a1);
                    // label LABEL_336:
                    if ((v189 instanceof v220) == 0) {
                        // goto LABEL_305;
                    }
                    // goto LABEL_173;
                    // label LABEL_310:
                    v203 = NativeSupport.exceptionOccurred();
                    // label LABEL_311:
                    v320 = env;
                    // goto LABEL_306;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v106 != 0) {
                        Throw(v106);
                    } else {
                        v324 = env;
                        if (NullPointerException.class == 0) {
                            v109 = NativeSupport.raw(a1);
                            // goto LABEL_133;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                // label LABEL_112:
                v109 = NativeSupport.exceptionOccurred();
                // goto LABEL_133;
                // goto LABEL_132;
            }
            if (Object.class == 0) {
                // goto LABEL_112;
            }
            if (lookup == 0) {
                // goto LABEL_112;
            }
            v111 = Object.lookup();
            // goto LABEL_112;
            v94 = env;
            if (Class.class == 0) {
                // goto LABEL_132;
            }
            v113 = NativeSupport.raw(a1, 3, Class.class, 0);
            v94 = env;
            // label LABEL_132:
            v109 = NativeSupport.raw(a1);
            // goto LABEL_133;
            NativeSupport.raw(a1, v113, 2, v116);
            if (methodType == 0) {
                // goto LABEL_112;
            }
            v120 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_112;
            }
            // goto LABEL_112;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_112;
            }
            v122 = env;
            if (self.findStatic == 0) {
                v109 = NativeSupport.raw(a1);
                // goto LABEL_133;
            }
            v344 = NativeSupport.raw(a1, aBxes);
            v111.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_112;
            }
            if (Pl.class == 0) {
                // goto LABEL_310;
            }
            v127 = env;
            v128 = NativeSupport.raw(a1, 3, Class.class, 0, v344, v120, MethodHandles.Lookup.class);
            v127 = env;
            NativeSupport.raw(a1, v128, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_131:
                v140 = NativeSupport.exceptionOccurred();
                // goto LABEL_325;
            }
            v133 = env;
            if (Long.TYPE == 0) {
                v140 = NativeSupport.raw(a1);
                // goto LABEL_325;
            }
            v135 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v128[1] = v135;
            v128[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_131;
            }
            v139 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_131;
            }
            v127 = env;
            v327 = NativeSupport.raw(a1, 3, Object.class, 0, v128);
            v327[0] = v111;
            v327[1] = "d";
            v327[2] = v139;
            v357 = InternalUtil.invokeMethodHandle();
            v357 = InternalUtil.spreadOf();
            v333 = NewGlobalRef(v357);
            v357 = sub_46EF4360ED20(a1, 81097, v333);
            // goto LABEL_98;
            // goto LABEL_131;
            v140 = NativeSupport.raw(a1);
            // label LABEL_325:
            if ((v140 instanceof Pl) == 0) {
                // goto LABEL_305;
            }
            // goto LABEL_135;
            // label LABEL_91:
            v88 = NativeSupport.exceptionOccurred();
            // goto LABEL_95;
        }
        // label LABEL_184:
        // label LABEL_185:
    }

    // native EA: 0x46ef3ad55360  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void X(Object[] arg0) {
            byte v8;
            long v11;
            long v17;
            long v22;
            long v23;
            long v24;
            long v28;
            int v30;
            int v31;
            long v38;
            long v40;
            long v43;
            long v48;
            long v55;
            long v61;
            long v64;
            long v66;
            long v72;
            long v74;
            long v75;
            long v77;
            long v79;
            long v81;
            long v87;
            long v88;
            long v92;
            double v94;
            long v96;
            long v97;
            long v101;
            long v105;
            long v109;
            int v111;
            long v113;
            long v116;
            long v118;
            long v125;
            long v127;
            long v135;
            long v140;
            long v142;
            long v144;
            long v150;
            long v152;
            long v156;
            long v160;
            long v164;
            int v166;
            long v168;
            long v170;
            long v171;
            long v173;
            long v174;
            long v175;
            long v177;
            long v181;
            long v184;
            long v188;
            long v189;
            long v195;
            long v196;
            long v200;
            long v202;
            long v203;
            long v205;
            long v206;
            long v211;
            long v214;
            long v218;
            long v220;
            long v225;
            long v226;
            long v231;
            long v233;
            long v237;
            long v238;
            long v240;
            long v276;
            long v344;
            long v346;
            long v347;
            long v353;
            long v355;
            long v361;
            long v363;
            long v364;
            long v369;
            long v373;
            long v375;
            long v381;
            long v383;
            long v387;
            long v393;
            long v404;
            long v409;
            byte v410;
            long v412;
            long v413;
            byte v415;
            long v420;
            long v421;
            long v424;
            long v426;
            long v427;
            long v430;
            long v459;
            long v460;
            long v467;
            long v469;
            long v475;
            long v478;
            long v483;
            long v485;
            long v487;
            long v493;
            long v581;
            long v582;
            long v588;
            long v589;
            long v593;
            long v595;
            long v596;
            long v597;
            long v601;
            long v603;
            long v606;
            long v610;
            long v612;
            long v618;
            long v619;
            long v624;
            long v626;
            long v629;
            long v631;
            long v637;
            long v640;
            long v646;
            long v647;
            long v652;
            long v654;
            long v660;
            long v665;
            long v674;
            long v676;
            long v682;
            long v683;
            long v690;
            long v694;
            long v695;
            long v705;
            long v713;
            long v714;
            long v715;

        if (arg0 != 0) {
            if (arg0.length <= 0) {
            } else {
                v8 = arg0[0] instanceof Long;
                if (v8 != 0) {
                    if (arg0[0] == 0) {
                        // label LABEL_258:
                        // goto LABEL_259;
                    }
                    v11 = arg0[0].longValue();
                    if (((int)(NativeSupport.raw(81102, v713))) == 0) {
                        v38 = Object.lookup();
                        return;
                        v40 = new Class[3];
                        v43 = env;
                        NativeSupport.raw(a1, v40, 0, MethodHandles.Lookup.class);
                        v40[1] = String.class;
                        v40[2] = MethodType.class;
                        v48 = MethodType.methodType();
                        v38.findStatic();
                        v55 = new Class[2];
                        v61 = GetStaticObjectField(Long.class);
                        v55[0] = v61;
                        v55[1] = Long.TYPE;
                        v64 = MethodType.methodType();
                        v66 = new Object[3];
                        v66[0] = v38;
                        v66[1] = "d";
                        v66[2] = v64;
                        v713 = InternalUtil.invokeMethodHandle();
                        v713 = InternalUtil.spreadOf();
                        v72 = NewGlobalRef(v713);
                        v713 = sub_46EF4360ED20(a1, 81102, v72);
                    }
                    v17 = new Object[2];
                    v22 = Long.valueOf();
                    v17[0] = v22;
                    v23 = v11 ^ HV.a;
                    v24 = Long.valueOf();
                    v17[1] = v24;
                    v28 = InternalUtil.invokeSpread();
                    v30 = v28.booleanValue();
                    if (v30 != 0) {
                        if (v23 > 0x834499F7254CDD2) {
                            // label LABEL_26:
                            self.j = v30;
                            return;
                        }
                        // label LABEL_394:
                        if (self == 0) {
                        }
                        v31 = self.j + 1;
                        // goto LABEL_26;
                    }
                    if (self == 0) {
                        v173 = env;
                        if (NullPointerException.class == 0) {
                            v175 = NativeSupport.raw(a1);
                            v181 = env;
                            if (Pl.class == 0) {
                                NativeSupport.raw(a1);
                                // goto LABEL_290;
                            }
                            if ((NativeSupport.raw(a1, v175, Pl.class)) == 0) {
                                if ((v175 instanceof Pl) == 0) {
                                    // goto LABEL_290;
                                }
                                // goto LABEL_222;
                            }
                            // goto LABEL_181;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_162;
                        }
                    }
                    if (HV.class == 0) {
                        // goto LABEL_177;
                    }
                    v74 = env;
                    v75 = NativeSupport.raw(a1, self, self.K);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_162;
                    }
                    // label LABEL_177:
                    v184 = NativeSupport.exceptionOccurred();
                    // goto LABEL_179;
                    if (v75 != 0) {
                        v77 = v75.method();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_162;
                        }
                        if (((int)(NativeSupport.raw(81103, v713))) != 0) {
                            // goto LABEL_71;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_162;
                        }
                        if (lookup == 0) {
                            // goto LABEL_162;
                        }
                        v344 = Object.lookup();
                        // goto LABEL_162;
                        v346 = env;
                        if (Class.class == 0) {
                            // goto LABEL_344;
                        }
                        v347 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v346 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_344;
                        }
                        NativeSupport.raw(a1, v347, 0, MethodHandles.Lookup.class);
                        v346 = env;
                        if (String.class == 0) {
                            // goto LABEL_344;
                        }
                        NativeSupport.raw(a1, v347, 1, String.class);
                        v346 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_344;
                        }
                        NativeSupport.raw(a1, v347, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_162;
                        }
                        v353 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_162;
                        }
                        // goto LABEL_162;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_162;
                        }
                        v355 = env;
                        if (self.findStatic != 0) {
                            NativeSupport.raw(a1, aBxes);
                            v344.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_162;
                            }
                            if (Double.class == 0) {
                                // goto LABEL_162;
                            }
                            v361 = env;
                            v715 = NativeSupport.raw(a1, Double.class, Double.TYPE);
                            v346 = env;
                            // label LABEL_344:
                            v174 = NativeSupport.raw(a1);
                            // goto LABEL_163;
                            NativeSupport.raw(a1, v363, 0, v364);
                            if (Long.class == 0) {
                                // goto LABEL_162;
                            }
                            v361 = env;
                            v369 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v363[1] = v369;
                            v363[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_162;
                            }
                            v373 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_162;
                            }
                            v346 = env;
                            v375 = NativeSupport.raw(a1, 3, Object.class, 0, v363, v353);
                            v375[0] = v344;
                            v375[1] = "u";
                            v375[2] = v373;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_162;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_162;
                            }
                            v713 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_162;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_162;
                            }
                            v713 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_162;
                            }
                            v381 = NewGlobalRef(v713);
                            v713 = sub_46EF4360ED20(a1, 81103, v381);
                            // label LABEL_71:
                            v79 = env;
                            v81 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v81[0] = v77;
                            v87 = Long.valueOf();
                            v81[1] = v87;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_162;
                            }
                            v88 = Long.valueOf();
                            v81[2] = v88;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_162;
                            }
                            v92 = InternalUtil.invokeSpread();
                            v94 = v92.doubleValue();
                            if (v94 < (-0.5)) {
                                if (((int)(NativeSupport.raw(81105, v713))) != 0) {
                                    // label LABEL_86:
                                    v96 = env;
                                    if (Object.class == 0) {
                                        // goto LABEL_414;
                                    }
                                    v97 = NativeSupport.raw(a1, 2, Object.class, 0);
                                    if (Integer.class == 0) {
                                        // goto LABEL_410;
                                    }
                                    if (Integer.class == 0) {
                                        // goto LABEL_410;
                                    }
                                    if (Integer.valueOf == 0) {
                                        // goto LABEL_410;
                                    }
                                    v101 = Integer.valueOf();
                                    v97[0] = v101;
                                    if (Long.class == 0) {
                                        // goto LABEL_410;
                                    }
                                    if (Long.class == 0) {
                                        // goto LABEL_410;
                                    }
                                    if (Long.valueOf == 0) {
                                        // goto LABEL_410;
                                    }
                                    v105 = Long.valueOf();
                                    v97[1] = v105;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_410;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_410;
                                    }
                                    if (InternalUtil.invokeSpread == 0) {
                                        // goto LABEL_410;
                                    }
                                    v109 = InternalUtil.invokeSpread();
                                    if (Integer.class == 0) {
                                        // goto LABEL_410;
                                    }
                                    if (self.intValue == 0) {
                                        // goto LABEL_410;
                                    }
                                    v111 = v109.intValue();
                                    // goto LABEL_105;
                                    v113 = env;
                                    if (NullPointerException.class == 0) {
                                        // goto LABEL_637;
                                    }
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    // label LABEL_105:
                                    if (HV.class == 0) {
                                        // goto LABEL_410;
                                    }
                                    if (self.z == 0) {
                                        // goto LABEL_410;
                                    }
                                    self.z = v111;
                                    if (((int)(NativeSupport.raw(81106, v713))) != 0) {
                                        // goto LABEL_137;
                                    }
                                    // label LABEL_410:
                                    v424 = NativeSupport.exceptionOccurred();
                                    // label LABEL_415:
                                    v177 = env;
                                    if (Pl.class == 0) {
                                        // goto LABEL_649;
                                    }
                                    if ((NativeSupport.raw(a1, v424, Pl.class)) != 0) {
                                        // goto LABEL_222;
                                    }
                                    // goto LABEL_417;
                                    v116 = Object.class.method();
                                    // goto LABEL_410;
                                    v96 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_414;
                                    }
                                    v118 = NativeSupport.raw(a1, 3, Class.class, 0);
                                    v96 = env;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_414;
                                    }
                                    NativeSupport.raw(a1, v118, 0, MethodHandles.Lookup.class);
                                    v96 = env;
                                    if (String.class == 0) {
                                        // goto LABEL_414;
                                    }
                                    NativeSupport.raw(a1, v118, 1, String.class);
                                    v96 = env;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_414;
                                    }
                                    NativeSupport.raw(a1, v118, 2, MethodType.class);
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_410;
                                    }
                                    v125 = MethodType.methodType();
                                    // goto LABEL_410;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_410;
                                    }
                                    v127 = env;
                                    if (self.findStatic == 0) {
                                        v424 = NativeSupport.raw(a1);
                                        // goto LABEL_415;
                                    }
                                    NativeSupport.raw(a1, "a");
                                    v714 = v116.findStatic();
                                    if (Integer.class == 0) {
                                        // goto LABEL_410;
                                    }
                                    v113 = env;
                                    NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                                    v96 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_414;
                                    }
                                    v135 = NativeSupport.raw(a1, 2, Class.class, 0);
                                    v135[0] = Integer.TYPE;
                                    if (Long.class == 0) {
                                        // goto LABEL_410;
                                    }
                                    v113 = env;
                                    v140 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                    v135[1] = v140;
                                    v142 = MethodType.methodType();
                                    v96 = env;
                                    if (Object.class == 0) {
                                        // goto LABEL_414;
                                    }
                                    v144 = NativeSupport.raw(a1, 3, Object.class, 0, v135, v125);
                                    v144[0] = v116;
                                    v144[1] = "y";
                                    v144[2] = v142;
                                    v713 = InternalUtil.invokeMethodHandle();
                                    v713 = InternalUtil.spreadOf();
                                    v150 = NewGlobalRef(v713);
                                    v713 = sub_46EF4360ED20(a1, 81106, v150);
                                    // label LABEL_137:
                                    v96 = env;
                                    v152 = NativeSupport.raw(a1, 2, Object.class, 0);
                                    v156 = Integer.valueOf();
                                    v152[0] = v156;
                                    v160 = Long.valueOf();
                                    v152[1] = v160;
                                    v164 = InternalUtil.invokeSpread();
                                    v166 = v164.intValue();
                                    // goto LABEL_156;
                                    v168 = env;
                                    if (NullPointerException.class == 0) {
                                        v683 = NativeSupport.raw(a1);
                                        // label LABEL_642:
                                        v177 = env;
                                        if ((NativeSupport.raw(a1, v683, Pl.class)) == 0) {
                                            // goto LABEL_648;
                                        }
                                        // goto LABEL_222;
                                        // goto LABEL_649;
                                    }
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    // label LABEL_156:
                                    v170 = env;
                                    if (self.j != 0) {
                                        NativeSupport.raw(a1, self, self.j, v166);
                                        return;
                                        v171 = NativeSupport.exceptionOccurred();
                                    } else {
                                        v171 = NativeSupport.raw(a1);
                                    }
                                    v177 = env;
                                    if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                                        // label LABEL_648:
                                        v404 = env;
                                        // goto LABEL_377;
                                    }
                                    // goto LABEL_222;
                                    // label LABEL_649:
                                    NativeSupport.raw(a1);
                                    // goto LABEL_290;
                                    v683 = NativeSupport.exceptionOccurred();
                                    // goto LABEL_642;
                                    // goto LABEL_410;
                                    // label LABEL_414:
                                    v424 = NativeSupport.raw(a1);
                                    // goto LABEL_415;
                                    // goto LABEL_410;
                                    // label LABEL_637:
                                    v424 = NativeSupport.raw(a1);
                                    // goto LABEL_415;
                                    // goto LABEL_406;
                                }
                                // label LABEL_406:
                                v421 = NativeSupport.exceptionOccurred();
                                // label LABEL_407:
                                v177 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_649;
                                }
                                if ((NativeSupport.raw(a1, v421, Pl.class)) != 0) {
                                    // goto LABEL_222;
                                }
                                // label LABEL_417:
                                if ((v421 instanceof Pl) == 0) {
                                    // goto LABEL_290;
                                }
                                // goto LABEL_246;
                                v459 = env;
                                v460 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v459 = env;
                                NativeSupport.raw(a1, v460, 0, MethodHandles.Lookup.class);
                                v459 = env;
                                NativeSupport.raw(a1, v460, 1, String.class);
                                v459 = env;
                                NativeSupport.raw(a1, v460, 2, MethodType.class);
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_406;
                                }
                                v467 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_406;
                                }
                                // goto LABEL_406;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_406;
                                }
                                v469 = env;
                                if (self.findStatic == 0) {
                                    v421 = NativeSupport.raw(a1);
                                    // goto LABEL_407;
                                }
                                NativeSupport.raw(a1, "a");
                                v714 = v420.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_406;
                                }
                                if (Integer.class == 0) {
                                    // goto LABEL_406;
                                }
                                v475 = env;
                                if (Integer.TYPE == 0) {
                                    // goto LABEL_639;
                                }
                                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                                v459 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_472;
                                }
                                v478 = NativeSupport.raw(a1, 2, Class.class, 0);
                                v478[0] = Integer.TYPE;
                                if (Long.class == 0) {
                                    // goto LABEL_406;
                                }
                                v475 = env;
                                if (Long.TYPE == 0) {
                                    // label LABEL_639:
                                    v421 = NativeSupport.raw(a1);
                                    // goto LABEL_407;
                                }
                                v483 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v478[1] = v483;
                                if (MethodType.class == 0) {
                                    // goto LABEL_406;
                                }
                                v485 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_406;
                                }
                                v459 = env;
                                v487 = NativeSupport.raw(a1, 3, Object.class, 0, v478, v467);
                                v487[0] = v420;
                                v487[1] = "y";
                                v487[2] = v485;
                                v713 = InternalUtil.invokeMethodHandle();
                                v713 = InternalUtil.spreadOf();
                                v493 = NewGlobalRef(v713);
                                v713 = sub_46EF4360ED20(a1, 81105, v493);
                                // goto LABEL_86;
                                // goto LABEL_406;
                                // label LABEL_472:
                                v421 = NativeSupport.raw(a1);
                                // goto LABEL_407;
                            }
                            if (v23 <= 0) {
                                // goto LABEL_385;
                            }
                            // goto LABEL_677;
                            v426 = env;
                            if (NullPointerException.class == 0) {
                                v175 = NativeSupport.raw(a1);
                                v177 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_649;
                                }
                                if ((NativeSupport.raw(a1, v175, Pl.class)) == 0) {
                                    if ((v175 instanceof Pl) == 0) {
                                        // goto LABEL_290;
                                    }
                                    // goto LABEL_504;
                                }
                                // goto LABEL_425;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // label LABEL_677:
                            v409 = env;
                            v410 = NativeSupport.raw(a1, self, self.z);
                            if (v410 == 0) {
                                return;
                            }
                            if (((long)v23) > 0x834499F7254CDD2) {
                                // goto LABEL_26;
                            }
                            // label LABEL_385:
                            // goto LABEL_386;
                            v412 = env;
                            if (NullPointerException.class == 0) {
                                // goto LABEL_545;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // label LABEL_386:
                            v412 = env;
                            v413 = NativeSupport.raw(a1, self, self.K);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_421;
                            }
                            if (fp.class == 0) {
                                // goto LABEL_421;
                            }
                            if (self.YS == 0) {
                                // goto LABEL_421;
                            }
                            if (v413 != 0) {
                                v415 = v413.YS();
                                if (v415 == 0) {
                                    return;
                                }
                                // goto LABEL_394;
                                // goto LABEL_421;
                            }
                            v412 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_421;
                            // label LABEL_545:
                            v430 = NativeSupport.raw(a1);
                            // label LABEL_546:
                            v177 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_649;
                            }
                            if ((NativeSupport.raw(a1, v430, Pl.class)) == 0) {
                                v597 = env;
                                // goto LABEL_561;
                            }
                            if (((int)(NativeSupport.raw(81111, v713))) != 0) {
                                // goto LABEL_549;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_566;
                            }
                            if (lookup == 0) {
                                // goto LABEL_566;
                            }
                            v601 = Object.lookup();
                            // goto LABEL_566;
                            v581 = env;
                            if (Class.class == 0) {
                                // goto LABEL_592;
                            }
                            v603 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v581 = env;
                            // label LABEL_592:
                            v596 = NativeSupport.raw(a1);
                            // goto LABEL_593;
                            NativeSupport.raw(a1, v603, 2, v606);
                            if (methodType == 0) {
                                // goto LABEL_566;
                            }
                            v610 = Object.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_566;
                            }
                            // goto LABEL_566;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_566;
                            }
                            v612 = env;
                            if (self.findStatic == 0) {
                                v596 = NativeSupport.raw(a1);
                                // goto LABEL_593;
                            }
                            v705 = NativeSupport.raw(a1, aBxes);
                            v714 = v601.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_566;
                            }
                            if (Pl.class == 0) {
                                // goto LABEL_498;
                            }
                            v618 = env;
                            v619 = NativeSupport.raw(a1, 3, Class.class, 0, v705, v610);
                            v618 = env;
                            NativeSupport.raw(a1, v619, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_591;
                            }
                            v624 = env;
                            if (Long.TYPE == 0) {
                                v637 = NativeSupport.raw(a1);
                                // goto LABEL_667;
                            }
                            v626 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v619[1] = v626;
                            v619[2] = Long.TYPE;
                            // label LABEL_591:
                            // label LABEL_667:
                            v597 = env;
                            // label LABEL_561:
                            if ((NativeSupport.raw(a1, v637, Pl.class)) == 0) {
                                // goto LABEL_290;
                            }
                            // label LABEL_595:
                            if (((int)(NativeSupport.raw(81112, v713))) == 0) {
                                v652 = Object.lookup();
                                return;
                                v654 = new Class[3];
                                v654[0] = MethodHandles.Lookup.class;
                                v654[1] = String.class;
                                v654[2] = MethodType.class;
                                v660 = MethodType.methodType();
                                return;
                                v714 = v652.findStatic();
                                return;
                                v665 = new Class[3];
                                v665[0] = Object.class;
                                v665[1] = Long.TYPE;
                                v665[2] = Long.TYPE;
                                v674 = MethodType.methodType();
                                v676 = new Object[3];
                                v676[0] = v652;
                                v676[1] = "d";
                                v676[2] = v674;
                                v713 = InternalUtil.invokeMethodHandle();
                                v713 = InternalUtil.spreadOf();
                                v682 = NewGlobalRef(v713);
                                v713 = sub_46EF4360ED20(a1, 81112, v682);
                            }
                            v640 = new Object[3];
                            v640[0] = v637;
                            v646 = Long.valueOf();
                            v640[1] = v646;
                            v647 = Long.valueOf();
                            v640[2] = v647;
                            v276 = InternalUtil.invokeSpread();
                            // label LABEL_605:
                            if (v276 != 0) {
                                // goto LABEL_257;
                            }
                            // label LABEL_259:
                            return;
                            v618 = env;
                            v631 = NativeSupport.raw(a1, 3, Object.class, 0, v619);
                            v631[0] = MethodType.methodType;
                            v631[1] = "d";
                            v631[2] = v629;
                            v713 = InternalUtil.invokeMethodHandle();
                            v713 = InternalUtil.spreadOf();
                            v690 = NewGlobalRef(v713);
                            v713 = sub_46EF4360ED20(a1, 81111, v690);
                            // label LABEL_549:
                            v581 = env;
                            v582 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v582[0] = v637;
                            v588 = Long.valueOf();
                            v582[1] = v588;
                            v589 = Long.valueOf();
                            v582[2] = v589;
                            v593 = InternalUtil.invokeSpread();
                            v595 = env;
                            if (NativeSupport.hasException()) {
                                v596 = NativeSupport.raw(a1);
                                // label LABEL_593:
                                v240 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_289;
                                }
                                if ((NativeSupport.raw(a1, v596, Pl.class)) == 0) {
                                    // goto LABEL_290;
                                }
                                // goto LABEL_595;
                            }
                            if ((NativeSupport.raw(a1)) == 0) {
                                if (v593 != 0) {
                                    Throw(v593);
                                } else {
                                    v694 = env;
                                    if (NullPointerException.class == 0) {
                                        v596 = NativeSupport.raw(a1);
                                        // goto LABEL_593;
                                    }
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                }
                            }
                            // label LABEL_566:
                            v596 = NativeSupport.exceptionOccurred();
                            // goto LABEL_593;
                            // goto LABEL_592;
                            // goto LABEL_591;
                            v637 = NativeSupport.raw(a1);
                            // goto LABEL_667;
                            // label LABEL_421:
                            v430 = NativeSupport.exceptionOccurred();
                            // goto LABEL_546;
                            v427 = NativeSupport.exceptionOccurred();
                            // goto LABEL_423;
                            // goto LABEL_162;
                            // goto LABEL_177;
                            // label LABEL_162:
                            v174 = NativeSupport.exceptionOccurred();
                            // goto LABEL_163;
                            // goto LABEL_177;
                            v184 = NativeSupport.raw(a1);
                            // label LABEL_179:
                            v177 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_649;
                            }
                            if ((NativeSupport.raw(a1, v184, Pl.class)) == 0) {
                                v206 = env;
                                // goto LABEL_198;
                            }
                            // label LABEL_181:
                            if (((int)(NativeSupport.raw(81104, v713))) != 0) {
                                // goto LABEL_182;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_196;
                            }
                            if (lookup == 0) {
                                // goto LABEL_196;
                            }
                            v205 = Object.lookup();
                            // goto LABEL_196;
                            v188 = env;
                            if (Class.class == 0) {
                                // goto LABEL_219;
                            }
                            v211 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v188 = env;
                            // label LABEL_219:
                            v203 = NativeSupport.raw(a1);
                            // goto LABEL_220;
                            NativeSupport.raw(a1, v211, 2, v214);
                            if (methodType == 0) {
                                // goto LABEL_196;
                            }
                            v218 = Object.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_196;
                            }
                            // goto LABEL_196;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_196;
                            }
                            v220 = env;
                            if (self.findStatic == 0) {
                                v203 = NativeSupport.raw(a1);
                                // goto LABEL_220;
                            }
                            v695 = NativeSupport.raw(a1, aBxes);
                            v205.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_196;
                            }
                            if (Pl.class == 0) {
                                // goto LABEL_498;
                            }
                            v225 = env;
                            v226 = NativeSupport.raw(a1, 3, Class.class, 0, v695, v218);
                            v225 = env;
                            NativeSupport.raw(a1, v226, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_218;
                            }
                            v231 = env;
                            if (Long.TYPE == 0) {
                                v238 = NativeSupport.raw(a1);
                                // goto LABEL_367;
                            }
                            v233 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v226[1] = v233;
                            v226[2] = Long.TYPE;
                            // label LABEL_218:
                            // label LABEL_367:
                            v206 = env;
                            // label LABEL_198:
                            if ((NativeSupport.raw(a1, v238, Pl.class)) == 0) {
                                // goto LABEL_290;
                            }
                            // goto LABEL_222;
                            v225 = env;
                            v387 = NativeSupport.raw(a1, 3, Object.class, 0, v226);
                            v387[0] = v205;
                            v387[1] = "d";
                            v387[2] = v237;
                            v713 = InternalUtil.invokeMethodHandle();
                            v713 = InternalUtil.spreadOf();
                            v393 = NewGlobalRef(v713);
                            v713 = sub_46EF4360ED20(a1, 81104, v393);
                            // label LABEL_182:
                            v188 = env;
                            v189 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v189[0] = v238;
                            v195 = Long.valueOf();
                            v189[1] = v195;
                            v196 = Long.valueOf();
                            v189[2] = v196;
                            v200 = InternalUtil.invokeSpread();
                            v202 = env;
                            if ((NativeSupport.raw(a1)) == 0) {
                                if (v200 != 0) {
                                    Throw(v200);
                                } else {
                                    v383 = env;
                                    if (NullPointerException.class == 0) {
                                        v203 = NativeSupport.raw(a1);
                                        // goto LABEL_220;
                                    }
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                }
                            }
                            // label LABEL_196:
                            v203 = NativeSupport.exceptionOccurred();
                            // goto LABEL_220;
                            // goto LABEL_219;
                            // goto LABEL_218;
                            v238 = NativeSupport.raw(a1);
                            // goto LABEL_367;
                            // goto LABEL_344;
                            v174 = NativeSupport.raw(a1);
                        } else {
                            v174 = NativeSupport.raw(a1);
                        }
                        // label LABEL_163:
                        v177 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_649;
                        }
                        if ((NativeSupport.raw(a1, v174, Pl.class)) == 0) {
                            if ((v174 instanceof Pl) == 0) {
                                // goto LABEL_290;
                            }
                            // goto LABEL_222;
                        }
                        // goto LABEL_181;
                    }
                    v74 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_177;
                    v184 = NativeSupport.raw(a1);
                    // goto LABEL_179;
                }
            }
        }
    }

    // native EA: 0x46ef3ad5ca40  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean K(Object[] arg0) {
        // assembly fallback; JNI calls observed: ExceptionCheck x183, ExceptionClear x40, ExceptionOccurred x113, GetArrayLength x1, GetBooleanField x1, GetIntField x2, GetObjectArrayElement x1, GetObjectField x5, GetStaticLongField x1, GetStaticObjectField x34, IsInstanceOf x40, NewGlobalRef x16, NewObjectArray x64, NewStringUTF x32, SetObjectArrayElement x188, Throw x12, ThrowNew x24
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef3ad67670  (([Ljava/lang/Object;)La/mz;)
    // lift confidence: low
    private mz t(Object[] arg0) {
            byte v8;
            long v11;
            int v12;
            byte v14;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            long v37;
            long v42;
            long v43;
            long v47;
            long v49;
            long v50;
            long v59;
            long v61;
            long v67;
            long v72;
            long v85;
            long v87;
            long v93;
            long v95;
            long v99;
            long v104;
            long v105;
            long v108;
            long v110;
            long v112;
            long v118;
            long v123;
            long v133;
            long v135;
            long v139;
            long v141;
            long v146;
            long v147;
            long v151;
            long v159;
            long v161;
            long v168;
            long v173;
            long v186;
            long v188;
            long v194;
            long v196;
            long v200;
            long v205;
            long v206;
            long v210;
            long v212;
            long v214;
            long v221;
            long v226;
            long v236;
            long v238;
            long v242;
            long v244;
            long v249;
            long v250;
            long v254;
            double v255;
            long v257;
            long v259;
            long v266;
            long v274;
            long v283;
            long v285;
            long v289;
            long v291;
            long v296;
            long v297;
            long v301;
            long v304;
            long v306;
            long v313;
            long v321;
            long v330;
            long v332;
            long v336;
            long v338;
            long v343;
            long v344;
            long v348;
            double v350;
            long v352;
            long v354;
            long v361;
            long v369;
            long v378;
            long v380;
            long v384;
            long v386;
            long v391;
            long v392;
            long v396;
            long v399;
            long v401;
            long v408;
            long v416;
            long v425;
            long v427;
            long v431;
            long v433;
            long v438;
            long v439;
            long v443;
            double v445;
            double v446;
            double v450;
            long v455;
            long v457;
            long v464;
            long v472;
            long v480;
            long v482;
            long v488;
            long v491;
            long v493;
            long v500;
            long v508;
            long v517;
            long v519;
            long v525;
            int v526;
            long v529;
            long v530;
            long v536;
            long v537;
            long v541;
            long v545;
            long v547;
            long v554;
            long v556;
            long v560;
            long v564;
            long v566;
            long v569;
            long v571;
            long v577;
            long v581;
            long v583;
            long v588;
            long v589;
            long v593;
            long v594;
            long v597;
            long v599;
            long v606;
            long v611;
            long v620;
            long v622;
            long v628;
            long v633;
            long v635;
            long v643;
            long v652;
            long v653;
            double v654;
            double v656;
            long v659;
            long v660;
            long v661;
            long v662;

        v653.m128i_i64[0] = arg0;
        v653.m128i_i64[1] = arg0;
        v654 = 0;
        if (arg0 == 0) {
            // goto LABEL_593;
        }
        if (arg0.length <= 0) {
            // goto LABEL_415;
        }
        v653.m128i_i64[1] = arg0[0];
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_416:
            // goto LABEL_594;
        }
        if (v653.m128i_i64[1] == 0) {
            // goto LABEL_593;
        }
        v653.m128i_i64[1] = v653.m128i_i64[1].longValue();
        v653.m128i_i64[1] = v653.m128i_i64[0];
        v654 = 1;
        if (v653.m128i_i64[0] == 0) {
            // goto LABEL_593;
        }
        v12 = v11.m128i_i64[0].length;
        if ((((int)v654) >= v12) || (((int)v654) < 0)) {
            // label LABEL_415:
            // goto LABEL_594;
        }
        v653.m128i_i64[1] = v11.m128i_i64[0][0];
        v14 = v653.m128i_i64[1] instanceof Double;
        if (v14 == 0) {
            // goto LABEL_416;
        }
        if (v653.m128i_i64[1] == 0) {
            // goto LABEL_593;
        }
        v653.m128i_i64[1] = v653.m128i_i64[1].doubleValue();
        v653.m128i_i64[0] = HV.a;
        v20 = v653.m128i_i64[0] ^ v11.m128i_i64[1];
        v653.m128i_i64[0] = 0xAEAF0257290D4486;
        v653.m128i_i64[1] = v20;
        if (((int)(NativeSupport.raw(81140, v652))) == 0) {
            v455 = Object.lookup();
            return null;
            v457 = new Class[3];
            v457[0] = MethodHandles.Lookup.class;
            v457[1] = String.class;
            v457[2] = MethodType.class;
            v464 = MethodType.methodType();
            v455.findStatic();
            v472 = new Class[2];
            v472[0] = Long.TYPE;
            v472[1] = Long.TYPE;
            v480 = MethodType.methodType();
            v482 = new Object[3];
            v482[0] = v455;
            v482[1] = "d";
            v482[2] = v480;
            v652 = InternalUtil.invokeMethodHandle();
            v652 = InternalUtil.spreadOf();
            v488 = NewGlobalRef(v652);
            v652 = sub_46EF4360ED20(a1, 81140, v488);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v32 = InternalUtil.invokeSpread();
        v653.m128i_i32[0] = (int)(v32.booleanValue());
        v653.m128i_i64[1] = self;
        v653.m128i_i64[1] = v653.m128i_i64[1].K;
        if (v653.m128i_i64[1] != 0) {
            v653.m128i_i64[1] = v653.m128i_i64[1].zo();
            v654 = -6.292144285177619e-84;
            if (((int)(NativeSupport.raw(81141, v652))) == 0) {
                v491 = Object.lookup();
                return null;
                v493 = new Class[3];
                v493[0] = MethodHandles.Lookup.class;
                v493[1] = String.class;
                v493[2] = MethodType.class;
                v500 = MethodType.methodType();
                return null;
                v491.findStatic();
                v508 = new Class[3];
                v508[0] = Object.class;
                v508[1] = Long.TYPE;
                v508[2] = Long.TYPE;
                v517 = MethodType.methodType();
                v519 = new Object[3];
                v519[0] = v491;
                v519[1] = "u";
                v519[2] = v517;
                v652 = InternalUtil.invokeMethodHandle();
                v652 = InternalUtil.spreadOf();
                v525 = NewGlobalRef(v652);
                v652 = sub_46EF4360ED20(a1, 81141, v525);
            }
            v37 = new Object[3];
            v37[0] = v653.m128i_i64[1];
            v42 = Long.valueOf();
            v37[1] = v42;
            v43 = Long.valueOf();
            v37[2] = v43;
            v47 = InternalUtil.invokeSpread();
            v653.m128i_i64[1] = v47.doubleValue();
            v49 = _mm_loadl_epi64(v653.m128i_u64[1]);
            v50 = _mm_xor_si128((long)xmmword_46EF43B85A50, v49);
            v653 = _mm_shuffle_epi32(v50, 68);
            v653.m128i_i32[2] = v653.m128i_i32[0];
            v662 = v653.m128i_i32[0];
            if (v653.m128i_i32[0] != 0) {
                // label LABEL_54:
                v653.m128i_i64[0] = self;
                if (self == 0.0) {
                }
                v653.m128i_i64[0] = v653.m128i_i64[0].K;
                if (v653.m128i_i64[0] != 0) {
                    v653.m128i_i64[0] = v653.m128i_i64[0].z0();
                    v653.m128i_i64[1] = self;
                    if (self == 0.0) {
                    }
                    v653.m128i_i64[1] = v653.m128i_i64[1].K;
                    if (v653.m128i_i64[1] != 0) {
                        v653.m128i_i64[1] = v653.m128i_i64[1].zo();
                        v654 = *v50.m128i_i64;
                        if (((int)(NativeSupport.raw(81147, v652))) == 0) {
                            v59 = Object.lookup();
                            return null;
                            v61 = new Class[3];
                            v61[0] = MethodHandles.Lookup.class;
                            v61[1] = String.class;
                            v61[2] = MethodType.class;
                            v67 = MethodType.methodType();
                            return null;
                            v660 = v59.findStatic();
                            return null;
                            v72 = new Class[4];
                            v72[0] = Object.class;
                            v72[1] = Double.TYPE;
                            v72[2] = Long.TYPE;
                            v72[3] = Long.TYPE;
                            v85 = MethodType.methodType();
                            v87 = new Object[3];
                            v87[0] = v59;
                            v87[1] = "\u00f3";
                            v87[2] = v85;
                            v652 = InternalUtil.invokeMethodHandle();
                            v652 = InternalUtil.spreadOf();
                            v93 = NewGlobalRef(v652);
                            v652 = sub_46EF4360ED20(a1, 81147, v93);
                        }
                        v95 = new Object[4];
                        v95[0] = v653.m128i_i64[1];
                        v99 = Double.valueOf();
                        v95[1] = v99;
                        v104 = Long.valueOf();
                        v95[2] = v104;
                        v105 = Long.valueOf();
                        v95[3] = v105;
                        v108 = InternalUtil.invokeSpread();
                        v653.m128i_i64[1] = v108;
                        v654 = -8.226668558915874e-84;
                        if (((int)(NativeSupport.raw(81148, v652))) == 0) {
                            v110 = Object.lookup();
                            return null;
                            v112 = new Class[3];
                            v112[0] = MethodHandles.Lookup.class;
                            v112[1] = String.class;
                            v112[2] = MethodType.class;
                            v118 = MethodType.methodType();
                            return null;
                            v659 = v110.findStatic();
                            return null;
                            v123 = new Class[4];
                            v123[0] = Object.class;
                            v123[1] = Object.class;
                            v123[2] = Long.TYPE;
                            v123[3] = Long.TYPE;
                            v133 = MethodType.methodType();
                            v135 = new Object[3];
                            v135[0] = v110;
                            v135[1] = "\u00f3";
                            v135[2] = v133;
                            v652 = InternalUtil.invokeMethodHandle();
                            v652 = InternalUtil.spreadOf();
                            v139 = NewGlobalRef(v652);
                            v652 = sub_46EF4360ED20(a1, 81148, v139);
                        }
                        v141 = new Object[4];
                        v141[0] = v653.m128i_i64[0];
                        v141[1] = v653.m128i_i64[1];
                        v146 = Long.valueOf();
                        v141[2] = v146;
                        v147 = Long.valueOf();
                        v141[3] = v147;
                        v151 = InternalUtil.invokeSpread();
                        v653.m128i_i64[0] = v151;
                        v653.m128i_i64[0] = self;
                        if (self == 0.0) {
                        }
                        v653.m128i_i64[0] = v653.m128i_i64[0].K;
                        if (v653.m128i_i64[0] != 0) {
                            v653.m128i_i64[0] = v653.m128i_i64[0].zn();
                            v653.m128i_i64[1] = self;
                            if (self == 0.0) {
                            }
                            v653.m128i_i64[1] = v653.m128i_i64[1].K;
                            if (v653.m128i_i64[1] != 0) {
                                v653.m128i_i64[1] = v653.m128i_i64[1].zM();
                                v654 = *v50.m128i_i64;
                                if (((int)(NativeSupport.raw(81150, v652))) == 0) {
                                    v159 = Object.lookup();
                                    return null;
                                    v161 = new Class[3];
                                    v161[0] = MethodHandles.Lookup.class;
                                    v161[1] = String.class;
                                    v161[2] = MethodType.class;
                                    v168 = MethodType.methodType();
                                    return null;
                                    v159.findStatic();
                                    return null;
                                    v173 = new Class[4];
                                    v173[0] = Object.class;
                                    v173[1] = Double.TYPE;
                                    v173[2] = Long.TYPE;
                                    v173[3] = Long.TYPE;
                                    v186 = MethodType.methodType();
                                    v188 = new Object[3];
                                    v188[0] = v159;
                                    v188[1] = "\u00f3";
                                    v188[2] = v186;
                                    v652 = InternalUtil.invokeMethodHandle();
                                    v652 = InternalUtil.spreadOf();
                                    v194 = NewGlobalRef(v652);
                                    v652 = sub_46EF4360ED20(a1, 81150, v194);
                                }
                                v196 = new Object[4];
                                v196[0] = v653.m128i_i64[1];
                                v200 = Double.valueOf();
                                v196[1] = v200;
                                v205 = Long.valueOf();
                                v196[2] = v205;
                                v206 = Long.valueOf();
                                v196[3] = v206;
                                v210 = InternalUtil.invokeSpread();
                                v653.m128i_i64[1] = v210;
                                v654 = -8.226668558915874e-84;
                                if (((int)(NativeSupport.raw(81151, v652))) == 0) {
                                    v212 = Object.lookup();
                                    return null;
                                    v214 = new Class[3];
                                    v214[0] = MethodHandles.Lookup.class;
                                    v214[1] = String.class;
                                    v214[2] = MethodType.class;
                                    v221 = MethodType.methodType();
                                    return null;
                                    v659 = v212.findStatic();
                                    return null;
                                    v226 = new Class[4];
                                    v226[0] = Object.class;
                                    v226[1] = Object.class;
                                    v226[2] = Long.TYPE;
                                    v226[3] = Long.TYPE;
                                    v236 = MethodType.methodType();
                                    v238 = new Object[3];
                                    v238[0] = v212;
                                    v238[1] = "\u00f3";
                                    v238[2] = v236;
                                    v652 = InternalUtil.invokeMethodHandle();
                                    v652 = InternalUtil.spreadOf();
                                    v242 = NewGlobalRef(v652);
                                    v652 = sub_46EF4360ED20(a1, 81151, v242);
                                }
                                v244 = new Object[4];
                                v244[0] = v653.m128i_i64[0];
                                v244[1] = v653.m128i_i64[1];
                                v249 = Long.valueOf();
                                v244[2] = v249;
                                v250 = Long.valueOf();
                                v244[3] = v250;
                                v254 = InternalUtil.invokeSpread();
                                v653.m128i_i64[0] = v254;
                                v654 = (v653 + (-4.0)) * 0.25;
                                v653.m128i_i64[1] = sub_46EF4360F7D0(a1);
                                v653.m128i_i64[0] = sub_46EF4360F6C0(a1);
                                v255 = *v653.m128i_i64;
                                v653.m128i_i64[0] = v653.m128i_i64[0];
                                v653.m128i_i64[1] = 0xAEA96F483F2F9FAF;
                                if (((int)(NativeSupport.raw(81154, v652))) == 0) {
                                    v257 = Object.lookup();
                                    return null;
                                    v259 = new Class[3];
                                    v259[0] = MethodHandles.Lookup.class;
                                    v259[1] = String.class;
                                    v259[2] = MethodType.class;
                                    v266 = MethodType.methodType();
                                    return null;
                                    v661 = v257.findStatic();
                                    v274 = new Class[3];
                                    v274[0] = Object.class;
                                    v274[1] = Long.TYPE;
                                    v274[2] = Long.TYPE;
                                    v283 = MethodType.methodType();
                                    v285 = new Object[3];
                                    v285[0] = v257;
                                    v285[1] = "u";
                                    v285[2] = v283;
                                    v652 = InternalUtil.invokeMethodHandle();
                                    v652 = InternalUtil.spreadOf();
                                    v289 = NewGlobalRef(v652);
                                    v652 = sub_46EF4360ED20(a1, 81154, v289);
                                }
                                v291 = new Object[3];
                                v291[0] = v653.m128i_i64[0];
                                v296 = Long.valueOf();
                                v291[1] = v296;
                                v297 = Long.valueOf();
                                v291[2] = v297;
                                v301 = InternalUtil.invokeSpread();
                                v653.m128i_i64[0] = v301.doubleValue();
                                v653.m128i_i64[1] = v653.m128i_i64[0];
                                v654 = -6.546328159878209e-84;
                                if (((int)(NativeSupport.raw(81155, v652))) == 0) {
                                    v304 = Object.lookup();
                                    return null;
                                    v306 = new Class[3];
                                    v306[0] = MethodHandles.Lookup.class;
                                    v306[1] = String.class;
                                    v306[2] = MethodType.class;
                                    v313 = MethodType.methodType();
                                    return null;
                                    v661 = v304.findStatic();
                                    v321 = new Class[3];
                                    v321[0] = Object.class;
                                    v321[1] = Long.TYPE;
                                    v321[2] = Long.TYPE;
                                    v330 = MethodType.methodType();
                                    v332 = new Object[3];
                                    v332[0] = v304;
                                    v332[1] = "u";
                                    v332[2] = v330;
                                    v652 = InternalUtil.invokeMethodHandle();
                                    v652 = InternalUtil.spreadOf();
                                    v336 = NewGlobalRef(v652);
                                    v652 = sub_46EF4360ED20(a1, 81155, v336);
                                }
                                v338 = new Object[3];
                                v338[0] = v653.m128i_i64[1];
                                v343 = Long.valueOf();
                                v338[1] = v343;
                                v344 = Long.valueOf();
                                v338[2] = v344;
                                v348 = InternalUtil.invokeSpread();
                                v653.m128i_i64[1] = v348.doubleValue();
                                v350 = (*v653.m128i_i64) - 0x3FF0000000000000;
                                v653.m128i_i64[0] = v653.m128i_i64[0];
                                v653.m128i_i64[1] = 0xAEAEAA0580ECB41F;
                                if (((int)(NativeSupport.raw(81156, v652))) == 0) {
                                    v352 = Object.lookup();
                                    return null;
                                    v354 = new Class[3];
                                    v354[0] = MethodHandles.Lookup.class;
                                    v354[1] = String.class;
                                    v354[2] = MethodType.class;
                                    v361 = MethodType.methodType();
                                    return null;
                                    v659 = v352.findStatic();
                                    v369 = new Class[3];
                                    v369[0] = Object.class;
                                    v369[1] = Long.TYPE;
                                    v369[2] = Long.TYPE;
                                    v378 = MethodType.methodType();
                                    v380 = new Object[3];
                                    v380[0] = v352;
                                    v380[1] = "u";
                                    v380[2] = v378;
                                    v652 = InternalUtil.invokeMethodHandle();
                                    v652 = InternalUtil.spreadOf();
                                    v384 = NewGlobalRef(v652);
                                    v652 = sub_46EF4360ED20(a1, 81156, v384);
                                }
                                v386 = new Object[3];
                                v386[0] = v653.m128i_i64[0];
                                v391 = Long.valueOf();
                                v386[1] = v391;
                                v392 = Long.valueOf();
                                v386[2] = v392;
                                v396 = InternalUtil.invokeSpread();
                                v653.m128i_i64[0] = v396.doubleValue();
                                v653.m128i_i64[1] = v653.m128i_i64[0];
                                v654 = -7.892272996485668e-84;
                                if (((int)(NativeSupport.raw(81198, v652))) == 0) {
                                    v399 = Object.lookup();
                                    return null;
                                    v401 = new Class[3];
                                    v401[0] = MethodHandles.Lookup.class;
                                    v401[1] = String.class;
                                    v401[2] = MethodType.class;
                                    v408 = MethodType.methodType();
                                    return null;
                                    v20 = COERCE_DOUBLE(v399.findStatic());
                                    v416 = new Class[3];
                                    v416[0] = Object.class;
                                    v416[1] = Long.TYPE;
                                    v416[2] = Long.TYPE;
                                    v425 = MethodType.methodType();
                                    v427 = new Object[3];
                                    v427[0] = v399;
                                    v427[1] = "u";
                                    v427[2] = v425;
                                    v652 = InternalUtil.invokeMethodHandle();
                                    v652 = InternalUtil.spreadOf();
                                    v431 = NewGlobalRef(v652);
                                    v652 = sub_46EF4360ED20(a1, 81198, v431);
                                }
                                v433 = new Object[3];
                                v433[0] = v653.m128i_i64[1];
                                v438 = Long.valueOf();
                                v433[1] = v438;
                                v439 = Long.valueOf();
                                v433[2] = v439;
                                v443 = InternalUtil.invokeSpread();
                                v653.m128i_i64[1] = v443.doubleValue();
                                v445 = v350 * v255;
                                v446 = ((*v653.m128i_i64) - 0x3FF0000000000000) * v255;
                                *v653.m128i_i64 = v445;
                                0x3FF0000000000000 = v446;
                                v653.m128i_i64[0] = Math.hypot(&0x3FF0000000000000);
                                v450 = *v653.m128i_i64;
                                v653.m128i_i32[2] = v662;
                                if (((int)v662) == 0) {
                                    v653.m128i_i64[1] = 0x4000000000000000;
                                    if ((*v653.m128i_i64) <= 2.0) {
                                        v653.m128i_i64[0] = 0x3FF0000000000000;
                                        v450 = 1.0;
                                    } else {
                                        v653.m128i_i64[1] = v653.m128i_i64[0];
                                        *v653.m128i_i64 = 2.0 / (*v653.m128i_i64);
                                        v450 = 2.0 / v450;
                                    }
                                }
                                v633 = new mz();
                                v653.m128i_i64[0] = v633;
                                if (v633 != 0) {
                                    v653.m128i_i64[1] = v633;
                                    v654 = v445 * v450;
                                    v656 = v446 * v450;
                                    if (v653.m128i_i64[1] != 0) {
                                        super.<init>(v654);
                                        return null;
                                    }
                                    // goto LABEL_593;
                                }
                                return null;
                            }
                        }
                    }
                }
                // label LABEL_585:
                // label LABEL_595:
                return null;
            }
            v653.m128i_i64[1] = 0x3FD3333333333333;
            v654 = -3.2140266462459515e161;
            if (v20 >= 0xE176DC5E9D8CBC00) {
                v526 = -(v20 != 0xE176DC5E9D8CBC00);
            }
            v654 = v526;
            if (v526 >= 0) {
                // label LABEL_479:
                v653.m128i_i64[0] = sub_46EF4360F6C0(a1);
                v50.m128i_i64[0] = v653.m128i_i64[0];
                // goto LABEL_54;
            }
            if ((*v49.m128i_i64) <= (-0.3)) {
                if (self == 0.0) {
                }
                v654 = COERCE_DOUBLE(COERCE_DOUBLE(self).K);
                if (v654 == 0.0) {
                    // goto LABEL_585;
                }
                v654 = v654.c();
                v653.m128i_i64[1] = sub_46EF4360F7D0(a1);
                v654 = COERCE_DOUBLE(v50.m128i_i64[0]);
                0x403E000000000000 = 0x403E000000000000 / (*v50.m128i_i64);
                // goto LABEL_479;
            }
            v653.m128i_i64[0] = 0xAEAF73E5226C888B;
            v653.m128i_i64[1] = v20;
            if (((int)(NativeSupport.raw(81144, v652))) != 0) {
                // label LABEL_487:
                v529 = env;
                v530 = NativeSupport.raw(a1, 2, Object.class, 0);
                v536 = Long.valueOf();
                v530[0] = v536;
                v537 = Long.valueOf();
                v530[1] = v537;
                v541 = InternalUtil.invokeSpread();
                v653.m128i_i64[0] = v541;
                return null;
                // goto LABEL_535;
                // goto LABEL_539;
            }
            // label LABEL_535:
            v577 = NativeSupport.exceptionOccurred();
            // goto LABEL_540;
            v529 = env;
            v547 = NativeSupport.raw(a1, 3, Class.class, 0);
            v529 = env;
            NativeSupport.raw(a1, v547, 0, MethodHandles.Lookup.class);
            v529 = env;
            NativeSupport.raw(a1, v547, 1, String.class);
            v529 = env;
            NativeSupport.raw(a1, v547, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_535;
            }
            v554 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_535;
            }
            // goto LABEL_535;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_535;
            }
            v556 = env;
            if (self.findStatic != 0) {
                v643 = NativeSupport.raw(a1, aBxes);
                v545.findStatic();
                // goto LABEL_535;
                v529 = env;
                if (Class.class == 0) {
                    // goto LABEL_539;
                }
                v560 = NativeSupport.raw(a1, 2, Class.class, 0, v643, v554, MethodHandles.Lookup.class, v652);
                if (Long.class == 0) {
                    // goto LABEL_535;
                }
                v564 = env;
                v566 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v560[0] = v566;
                v560[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_535;
                }
                v569 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_535;
                }
                v529 = env;
                v571 = NativeSupport.raw(a1, 3, Object.class, 0, v560);
                v571[0] = v545;
                v571[1] = "\u00f8";
                v571[2] = v569;
                v652 = InternalUtil.invokeMethodHandle();
                v652 = InternalUtil.spreadOf();
                v635 = NewGlobalRef(v652);
                v652 = sub_46EF4360ED20(a1, 81144, v635);
                // goto LABEL_487;
                // goto LABEL_535;
                // goto LABEL_539;
                v577 = NativeSupport.raw(a1);
            } else {
                v577 = NativeSupport.raw(a1);
            }
            // label LABEL_540:
            v581 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v577, Pl.class)) != 0) {
                    v653.m128i_i64[0] = v577;
                    v653.m128i_i64[1] = 0xAEAE59108260440D;
                    if (((int)(NativeSupport.raw(81146, v652))) == 0) {
                        v597 = Object.lookup();
                        return null;
                        v599 = new Class[3];
                        v599[0] = MethodHandles.Lookup.class;
                        v599[1] = String.class;
                        v599[2] = MethodType.class;
                        v606 = MethodType.methodType();
                        return null;
                        v597.findStatic();
                        return null;
                        v611 = new Class[3];
                        v611[0] = Object.class;
                        v611[1] = Long.TYPE;
                        v611[2] = Long.TYPE;
                        v620 = MethodType.methodType();
                        v622 = new Object[3];
                        v622[0] = v597;
                        v622[1] = "d";
                        v622[2] = v620;
                        v652 = InternalUtil.invokeMethodHandle();
                        v652 = InternalUtil.spreadOf();
                        v628 = NewGlobalRef(v652);
                        v652 = sub_46EF4360ED20(a1, 81146, v628);
                    }
                    v583 = new Object[3];
                    v583[0] = v653.m128i_i64[0];
                    v588 = Long.valueOf();
                    v583[1] = v588;
                    v589 = Long.valueOf();
                    v583[2] = v589;
                    v593 = InternalUtil.invokeSpread();
                    v653.m128i_i64[0] = v593;
                    if (v653.m128i_i64[0] == 0) {
                        // goto LABEL_585;
                    }
                    v594 = env;
                    // label LABEL_556:
                    NativeSupport.raw(a1);
                    return null;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v594 = env;
            // goto LABEL_556;
            // label LABEL_539:
            v577 = NativeSupport.raw(a1);
            // goto LABEL_540;
        }
        // label LABEL_593:
        // label LABEL_594:
        // goto LABEL_595;
    }

    // native EA: 0x46ef3ad6f330  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void w(Object[] arg0) {
            byte v8;
            long v25;
            long v29;
            long v33;
            long v37;
            int v39;
            long v42;
            long v46;
            long v50;
            long v54;
            int v56;
            long v59;
            long v63;
            long v67;
            long v71;
            int v73;
            long v77;
            long v79;
            long v86;
            long v95;
            long v102;
            long v104;
            long v110;
            long v112;
            long v116;
            long v120;
            long v124;
            int v126;
            long v131;
            long v133;
            long v139;
            long v148;
            long v156;
            long v158;
            long v164;
            long v167;
            long v169;
            long v176;
            long v185;
            long v192;
            long v194;
            long v200;
            long v203;
            long v205;
            long v212;
            long v221;
            long v228;
            long v230;
            long v236;
            long v243;
            long v244;

        if (arg0 == 0) {
            // goto LABEL_17;
        }
        if (arg0.length <= 0) {
            // goto LABEL_17;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_17:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_20;
        }
        arg0[0].longValue();
        if (arg0.length <= 1) {
            // goto LABEL_20;
        }
        if ((arg0[1] instanceof i5) == 0) {
            // label LABEL_20:
            return;
        }
        self.C = arg0[1];
        if (((int)(NativeSupport.raw(81145, v243))) == 0) {
            v131 = Object.lookup();
            return;
            v133 = new Class[3];
            v133[0] = MethodHandles.Lookup.class;
            v133[1] = String.class;
            v133[2] = MethodType.class;
            v139 = MethodType.methodType();
            return;
            v131.findStatic();
            v148 = new Class[2];
            v148[0] = Integer.TYPE;
            v148[1] = Long.TYPE;
            v156 = MethodType.methodType();
            v158 = new Object[3];
            v158[0] = v131;
            v158[1] = "y";
            v158[2] = v156;
            v243 = InternalUtil.invokeMethodHandle();
            v243 = InternalUtil.spreadOf();
            v164 = NewGlobalRef(v243);
            v243 = sub_46EF4360ED20(env, 81145, v164);
        }
        v25 = new Object[2];
        v29 = Integer.valueOf();
        v25[0] = v29;
        v33 = Long.valueOf();
        v25[1] = v33;
        v37 = InternalUtil.invokeSpread();
        v39 = v37.intValue();
        self.u = v39;
        if (((int)(NativeSupport.raw(81149, v243))) == 0) {
            v167 = Object.lookup();
            return;
            v169 = new Class[3];
            v169[0] = MethodHandles.Lookup.class;
            v169[1] = String.class;
            v169[2] = MethodType.class;
            v176 = MethodType.methodType();
            return;
            v167.findStatic();
            v185 = new Class[2];
            v185[0] = Integer.TYPE;
            v185[1] = Long.TYPE;
            v192 = MethodType.methodType();
            v194 = new Object[3];
            v194[0] = v167;
            v194[1] = "y";
            v194[2] = v192;
            v243 = InternalUtil.invokeMethodHandle();
            v243 = InternalUtil.spreadOf();
            v200 = NewGlobalRef(v243);
            v243 = sub_46EF4360ED20(env, 81149, v200);
        }
        v42 = new Object[2];
        v46 = Integer.valueOf();
        v42[0] = v46;
        v50 = Long.valueOf();
        v42[1] = v50;
        v54 = InternalUtil.invokeSpread();
        v56 = v54.intValue();
        self.j = v56;
        if (((int)(NativeSupport.raw(81153, v243))) == 0) {
            v203 = Object.lookup();
            return;
            v205 = new Class[3];
            v205[0] = MethodHandles.Lookup.class;
            v205[1] = String.class;
            v205[2] = MethodType.class;
            v212 = MethodType.methodType();
            return;
            v244 = v203.findStatic();
            v221 = new Class[2];
            v221[0] = Integer.TYPE;
            v221[1] = Long.TYPE;
            v228 = MethodType.methodType();
            v230 = new Object[3];
            v230[0] = v203;
            v230[1] = "y";
            v230[2] = v228;
            v243 = InternalUtil.invokeMethodHandle();
            v243 = InternalUtil.spreadOf();
            v236 = NewGlobalRef(v243);
            v243 = sub_46EF4360ED20(env, 81153, v236);
        }
        v59 = new Object[2];
        v63 = Integer.valueOf();
        v59[0] = v63;
        v67 = Long.valueOf();
        v59[1] = v67;
        v71 = InternalUtil.invokeSpread();
        v73 = v71.intValue();
        self.z = v73;
        if (((int)(NativeSupport.raw(81157, v243))) == 0) {
            v77 = Object.lookup();
            return;
            v79 = new Class[3];
            v79[0] = MethodHandles.Lookup.class;
            v79[1] = String.class;
            v79[2] = MethodType.class;
            v86 = MethodType.methodType();
            return;
            v244 = v77.findStatic();
            v95 = new Class[2];
            v95[0] = Integer.TYPE;
            v95[1] = Long.TYPE;
            v102 = MethodType.methodType();
            v104 = new Object[3];
            v104[0] = v77;
            v104[1] = "y";
            v104[2] = v102;
            v243 = InternalUtil.invokeMethodHandle();
            v243 = InternalUtil.spreadOf();
            v110 = NewGlobalRef(v243);
            v243 = sub_46EF4360ED20(env, 81157, v110);
        }
        v112 = new Object[2];
        v116 = Integer.valueOf();
        v112[0] = v116;
        v120 = Long.valueOf();
        v112[1] = v120;
        v124 = InternalUtil.invokeSpread();
        v126 = v124.intValue();
        self.J = v126;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3ad71ef0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3ad71f00  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x277A;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (HV.d == 0) {
            // goto LABEL_206;
        }
        v158 = HV.d.get(v9);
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
        if (HV.c == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= HV.c.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(HV.c, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(HV.c, v40, 2);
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
        if (HV.e == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = HV.e.get(v158);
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
            if (((int)(NativeSupport.raw(81158, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 81158, v119);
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
            if (((int)(NativeSupport.raw(81159, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 81159, v125);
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
                        if (((int)(NativeSupport.raw(81160, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x560048002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 81160, v155);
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
            if (HV.class == 0) {
                // goto LABEL_185;
            }
            if (HV.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (HV.e == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, HV.class, HV.e);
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
        if (HV.d == 0) {
            // goto LABEL_206;
        }
        v158 = HV.d.putIfAbsent(v9);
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

    // native EA: 0x46ef3ad741e0  ((IJIIJ)I)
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

    // native EA: 0x46ef3ad742e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = HV.a(v73);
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

    // native EA: 0x46ef3ad74ee0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (HV.class == 0) {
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
        if (((int)(NativeSupport.raw(81161, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 81161, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(81162, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 81162, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(81163, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 81163, v86);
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

    // native EA: 0x46ef3ad76150  ((JJ)I)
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
        if (HV.class == 0) {
            // goto LABEL_138;
        }
        if (HV.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (HV.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= HV.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (HV.g[0] != 0) {
            // goto LABEL_7;
        }
        if (HV.class == 0) {
            // goto LABEL_138;
        }
        if (HV.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (HV.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= HV.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((HV.f[0] != 0) && ((HV.f[0] instanceof String) != 0)) {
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
                    v62 = ((-15) + ((v5 >> 35) & 0x7F)) + ((((-15) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = HV.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (HV.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = HV.f[0].toCharArray();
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
                        if (HV.class == 0) {
                            break;
                        }
                        if (HV.g == 0) {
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
                        if (HV.g == 0) {
                            // goto LABEL_135;
                        }
                        HV.g[(int)v6] = v50;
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

    // native EA: 0x46ef3ad77010  (()V)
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
            long v110;
            long v111;
            long v112;
            long v113;
            long v114;
            long v115;
            long v116;
            long v117;
            long v118;
            long v119;
            long v120;
            long v121;
            long v122;
            long v123;
            long v124;
            long v125;
            long v126;
            long v127;
            long v128;
            long v129;
            long v130;
            Object[] v158 = new Object[4];
            Object[] v160 = new Object[5];
            Object[] v162 = new Object[5];
            Object[] v170 = new Object[5];
            Object[] v172 = new Object[5];
            Object[] v174 = new Object[8];
            Object[] v177 = new Object[4];
            Object[] v178 = new Object[4];
            Object[] v179 = new Object[8];
            Object[] v181 = new Object[8];
            Object[] v183 = new Object[6];
            Object[] v184 = new Object[6];
            Object[] v185 = new Object[8];
            Object[] v202 = new Object[17];

        if (((int)(NativeSupport.raw(81164, v130))) != 0) {
            if (HV.f == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x6F006A0054002C);
            v130 = v35.intern();
            v37 = NewGlobalRef(v130);
            v130 = sub_46EF4360ED20(env, 81164, v37);
            if (HV.f == 0) {
                // goto LABEL_70;
            }
        }
        HV.f[0] = v130;
        HV.f[1] = Double.TYPE;
        if (((int)(NativeSupport.raw(81165, v129))) != 0) {
            if (HV.g == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v39 = NativeSupport.newString(stack);
            v129 = v39.intern();
            v41 = NewGlobalRef(v129);
            v129 = sub_46EF4360ED20(env, 81165, v41);
            if (HV.g == 0) {
                // goto LABEL_70;
            }
        }
        HV.g[1] = v129;
        if (((int)(NativeSupport.raw(81166, v128))) != 0) {
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&0x28000B00360062);
            v128 = v42.intern();
            v44 = NewGlobalRef(v128);
            v128 = sub_46EF4360ED20(env, 81166, v44);
        }
        HV.f[2] = v128;
        if (((int)(NativeSupport.raw(81167, v127))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&0x39004D001F007F);
            v127 = v45.intern();
            v47 = NewGlobalRef(v127);
            v127 = sub_46EF4360ED20(env, 81167, v47);
        }
        HV.f[3] = v127;
        if (((int)(NativeSupport.raw(81168, v126))) != 0) {
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&0x50050000C0027);
            v126 = v48.intern();
            v50 = NewGlobalRef(v126);
            v126 = sub_46EF4360ED20(env, 81168, v50);
        }
        HV.f[4] = v126;
        HV.f[5] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(81169, v125))) != 0) {
            if (HV.g != 0) {
                // goto LABEL_36;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v51 = NativeSupport.newString(stack);
            v125 = v51.intern();
            v53 = NewGlobalRef(v125);
            v125 = sub_46EF4360ED20(env, 81169, v53);
            if (HV.g != 0) {
                // label LABEL_36:
                HV.g[5] = v125;
                if (((int)(NativeSupport.raw(81170, v124))) != 0) {
                } else {
                    __rdtsc();
                    v54 = NativeSupport.newString(&0x73005E0029000D);
                    v124 = v54.intern();
                    v56 = NewGlobalRef(v124);
                    v124 = sub_46EF4360ED20(env, 81170, v56);
                }
                HV.f[6] = v124;
                if (((int)(NativeSupport.raw(81171, v123))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v57 = NativeSupport.newString(stack);
                    v123 = v57.intern();
                    v59 = NewGlobalRef(v123);
                    v123 = sub_46EF4360ED20(env, 81171, v59);
                }
                HV.f[7] = v123;
                if (((int)(NativeSupport.raw(81172, v122))) != 0) {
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
                    v60 = NativeSupport.newString(stack);
                    v122 = v60.intern();
                    v62 = NewGlobalRef(v122);
                    v122 = sub_46EF4360ED20(env, 81172, v62);
                }
                HV.f[8] = v122;
                if (((int)(NativeSupport.raw(81173, v121))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v63 = NativeSupport.newString(stack);
                    v121 = v63.intern();
                    v65 = NewGlobalRef(v121);
                    v121 = sub_46EF4360ED20(env, 81173, v65);
                }
                HV.f[9] = v121;
                if (((int)(NativeSupport.raw(81174, v120))) != 0) {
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
                    v120 = v66.intern();
                    v68 = NewGlobalRef(v120);
                    v120 = sub_46EF4360ED20(env, 81174, v68);
                }
                HV.f[10] = v120;
                if (((int)(NativeSupport.raw(81175, v119))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v69 = NativeSupport.newString(stack);
                    v119 = v69.intern();
                    v71 = NewGlobalRef(v119);
                    v119 = sub_46EF4360ED20(env, 81175, v71);
                }
                HV.f[11] = v119;
                if (((int)(NativeSupport.raw(81176, v118))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v72 = NativeSupport.newString(&0x2C000C0047000F);
                    v118 = v72.intern();
                    v74 = NewGlobalRef(v118);
                    v118 = sub_46EF4360ED20(env, 81176, v74);
                }
                HV.f[12] = v118;
                if (((int)(NativeSupport.raw(81177, v117))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v75 = NativeSupport.newString(stack);
                    v117 = v75.intern();
                    v77 = NewGlobalRef(v117);
                    v117 = sub_46EF4360ED20(env, 81177, v77);
                }
                HV.f[13] = v117;
                if (((int)(NativeSupport.raw(81178, v116))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v78 = NativeSupport.newString(&0xF0069003D0006);
                    v116 = v78.intern();
                    v80 = NewGlobalRef(v116);
                    v116 = sub_46EF4360ED20(env, 81178, v80);
                }
                HV.f[14] = v116;
                if (((int)(NativeSupport.raw(81180, v115))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v81 = NativeSupport.newString(&0x270073003E004B);
                    v115 = v81.intern();
                    v83 = NewGlobalRef(v115);
                    v115 = sub_46EF4360ED20(env, 81180, v83);
                }
                HV.f[15] = v115;
                if (((int)(NativeSupport.raw(81181, v114))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v85 = NativeSupport.newString(stack);
                    v114 = v85.intern();
                    v87 = NewGlobalRef(v114);
                    v114 = sub_46EF4360ED20(env, 81181, v87);
                }
                HV.f[16] = v114;
                if (((int)(NativeSupport.raw(81183, v113))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v89 = NativeSupport.newString(stack);
                    v113 = v89.intern();
                    v91 = NewGlobalRef(v113);
                    v113 = sub_46EF4360ED20(env, 81183, v91);
                }
                HV.f[17] = v113;
                if (((int)(NativeSupport.raw(81184, v112))) != 0) {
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
                    v112 = v93.intern();
                    v95 = NewGlobalRef(v112);
                    v112 = sub_46EF4360ED20(env, 81184, v95);
                }
                HV.f[18] = v112;
                if (((int)(NativeSupport.raw(81185, v111))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v97 = NativeSupport.newString(stack);
                    v111 = v97.intern();
                    v99 = NewGlobalRef(v111);
                    v111 = sub_46EF4360ED20(env, 81185, v99);
                }
                HV.f[19] = v111;
                if (((int)(NativeSupport.raw(81186, v110))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v101 = NativeSupport.newString(stack);
                    v110 = v101.intern();
                    v103 = NewGlobalRef(v110);
                    v110 = sub_46EF4360ED20(env, 81186, v103);
                }
                HV.f[20] = v110;
                if (((int)(NativeSupport.raw(81187, v109))) != 0) {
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
                    v105 = NativeSupport.newString(stack);
                    v109 = v105.intern();
                    v107 = NewGlobalRef(v109);
                    v109 = sub_46EF4360ED20(env, 81187, v107);
                }
                HV.f[21] = v109;
                return;
            }
        }
        // label LABEL_70:
    }

    // native EA: 0x46ef3ad79670  ((JJ)Ljava/lang/Class;)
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

        v53 = HV.a(arg0);
        v54 = v53;
        if (HV.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= HV.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((HV.f[0] == 0) || (v15 = HV.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((HV.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (HV.class == 0) {
            // goto LABEL_41;
        }
        if (HV.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (HV.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, HV.class, HV.g);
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
        if (HV.class == 0) {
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
        if (HV.class == 0) {
            // goto LABEL_41;
        }
        if (HV.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, HV.class, HV.f);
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

    // native EA: 0x46ef3ad79e50  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3ad7a2d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (HV.class == 0) {
            // goto LABEL_4;
        }
        if (HV.a == 0) {
            // goto LABEL_4;
        }
        v30 = HV.a(arg0);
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
                if (HV.class == 0) {
                    // goto LABEL_4;
                }
                if (HV.b == 0) {
                    // goto LABEL_4;
                }
                v30 = HV.b(v30);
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

    // native EA: 0x46ef3ad7a6b0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (HV.class == 0) {
            // goto LABEL_4;
        }
        if (HV.a == 0) {
            // goto LABEL_4;
        }
        v150 = HV.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HV.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (HV.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= HV.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (HV.f[0] != 0) {
            v16 = HV.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (HV.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (HV.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < HV.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (HV.g[0] != 0) {
                        v150 = HV.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (HV.g[0] != 0) {
                            v150 = HV.g[0].substring(v151);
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
                            if (HV.class == 0) {
                                // goto LABEL_4;
                            }
                            if (HV.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = HV.b(v150);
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
                            if (HV.g[0] != 0) {
                                v150 = HV.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (HV.g[0] != 0) {
                                    v150 = HV.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (HV.g[0] != 0) {
                                        v150 = HV.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = HV.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (HV.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = HV.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (HV.f == 0) {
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
                                                if (HV.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                HV.f[(int)v151] = v124;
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
                                                        if (HV.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (HV.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = HV.b(v150);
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
                                            if (HV.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = HV.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(81179, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 81179, v94);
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
                                                if (((int)(NativeSupport.raw(81182, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 81182, v148);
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
                                            if (HV.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = HV.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = HV.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (HV.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (HV.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = HV.b(&0x1CCA00AD86043);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = HV.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (HV.class == 0) {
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
        v108 = HV.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (HV.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = HV.f[0].getKey();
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

    // native EA: 0x46ef3ad7c690  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3ad7ce10  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (HV.class == 0) {
            // goto LABEL_4;
        }
        if (HV.a == 0) {
            // goto LABEL_4;
        }
        v37 = HV.a(arg0);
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
                if (HV.class == 0) {
                    // goto LABEL_4;
                }
                if (HV.b == 0) {
                    // goto LABEL_4;
                }
                v37 = HV.b(v37);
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

    // native EA: 0x46ef3ad7d270  ((JJ)Ljava/lang/reflect/Method;)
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

        if (HV.class == 0) {
            // goto LABEL_4;
        }
        if (HV.a == 0) {
            // goto LABEL_4;
        }
        v315 = HV.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HV.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (HV.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= HV.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((HV.f[0] == 0) || (v16 = HV.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = HV.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (HV.f[0] != 0) {
                v315 = HV.f[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.g == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.g.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].substring(v316);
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
        if (HV.class == 0) {
            // goto LABEL_4;
        }
        if (HV.b == 0) {
            // goto LABEL_4;
        }
        v315 = HV.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.g[0].substring(v316);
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
                if (HV.class == 0) {
                    // goto LABEL_4;
                }
                if (HV.b == 0) {
                    // goto LABEL_4;
                }
                v315 = HV.b(v315);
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
        if (HV.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (HV.a == 0) {
                // goto LABEL_4;
            }
            v315 = HV.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.g[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(81188, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 81188, v105);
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
            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.g[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = HV.b(&0x1CCA00AD86043);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.g[0].getInterfaces();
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
                            if (HV.class == 0) {
                                // goto LABEL_4;
                            }
                            if (HV.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = HV.b(v315);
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
                        if (HV.f == 0) {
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
                        if (HV.f == 0) {
                            // goto LABEL_289;
                        }
                        HV.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(81189, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 81189, v172);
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
                        if (((int)(NativeSupport.raw(81190, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 81190, v197);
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
                        if (HV.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = HV.f[0].getName();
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
                        if (HV.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = HV.f[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.g[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.g[0][0];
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
                                if (((int)(NativeSupport.raw(81191, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 81191, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.g[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.g[0].toString();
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
                        if (HV.class == 0) {
                            // goto LABEL_4;
                        }
                        if (HV.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = HV.b(&0x1CCA00AD86043);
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
            if (HV.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.f == 0) {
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
        if (Class.f == 0) {
            // goto LABEL_289;
        }
        Class.f[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3ad80790  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 205) {
            if ((((int)v138) != 88) && (((int)v138) != 117)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 248) || (((int)v138) == 206)) {
            // label LABEL_11:
            if (HV.class == 0) {
                // goto LABEL_22;
            }
            if (HV.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (HV.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, HV.class, HV.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (HV.f == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, HV.class, HV.f);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (HV.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, HV.class, HV.a, arg4);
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
                        case 206:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 117:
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
        if (HV.class == 0) {
            // goto LABEL_22;
        }
        if (HV.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, HV.class, HV.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (HV.f == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, HV.class, HV.f);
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
        if (HV.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, HV.class, HV.a, arg4);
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
                                if (v138 == 100) {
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
        if (((int)(NativeSupport.raw(81192, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 81192, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(81193, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 81193, v110);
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
        if (((int)(NativeSupport.raw(81194, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 81194, v113);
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

    // native EA: 0x46ef3ad825b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = HV.a(arg0);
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

    // native EA: 0x46ef3ad82c30  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (HV.class == 0) {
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
        if (HV.class == 0) {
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
        if (((int)(NativeSupport.raw(81195, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 81195, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(81196, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 81196, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(81197, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 81197, v79);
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
            super.<init>(v86, HV.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3ad83de0  (()V)
    // lift confidence: low
    private static void _afa0a231a8538c7a963af57863f3ddee() {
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
        if (odd.Gz == 0) {
            // goto LABEL_4;
        }
        v214 = odd.Gz(v214);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HV.class == 0) {
            // goto LABEL_4;
        }
        if (HV.a == 0) {
            // goto LABEL_4;
        }
        HV.a = v214;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v214 = 22;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v214 = new Object[(int)v214];
        if (v214 == 0) {
            // goto LABEL_4;
        }
        if (HV.f == 0) {
            // goto LABEL_4;
        }
        HV.f = v214;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v214 = 22;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v214 = new String[(int)v214];
        if (v214 == 0) {
            // goto LABEL_4;
        }
        if (HV.g == 0) {
            // goto LABEL_4;
        }
        HV.g = v214;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HV.a == 0) {
            // goto LABEL_4;
        }
        HV.a();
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
        if (HV.class == 0) {
            // goto LABEL_4;
        }
        if (HV.e == 0) {
            // goto LABEL_4;
        }
        HV.e = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HV.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = HV.a ^ 0x5ECC69E597E2;
        if (((int)(NativeSupport.raw(81201, v240))) != 0) {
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
            v31 = sub_46EF4360ED20(env, 81201, v51);
        }
        v214 = Cipher.getInstance(v31);
        v215 = (int)(((int)(v214 >>> 32)) >>> 32);
        v215 = 2;
        if (((int)(NativeSupport.raw(81202, v239))) != 0) {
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
            v36 = sub_46EF4360ED20(env, 81202, v54);
        }
        v216.m256i_i64[0] = v36;
        v216.m256i_i64[0] = SecretKeyFactory.getInstance(v216);
        v216.m256i_i32[2] = 8;
        v40 = new byte[8];
        v216.m256i_i64[1] = v40;
        if (v40 != 0) {
            v216.m256i_i64[2] = v40;
            v216.m256i_i32[6] = 0;
            v42 = HIBYTE(HV.a);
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
            if (((int)(NativeSupport.raw(81203, v238))) != 0) {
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
                v73 = sub_46EF4360ED20(env, 81203, v76);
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
            if (((int)(NativeSupport.raw(81204, v237))) != 0) {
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
                v83 = sub_46EF4360ED20(env, 81204, v86);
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
                                                                if (((int)(NativeSupport.raw(81205, v236))) != 0) {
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
                                                                    v164 = sub_46EF4360ED20(env, 81205, v171);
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
                                                                    HV.c = v71;
                                                                    v207 = new ConcurrentHashMap();
                                                                    if (v207 != 0) {
                                                                        if (v207 == 0) {
                                                                            // goto LABEL_235;
                                                                        }
                                                                        super.<init>();
                                                                        HV.d = v207;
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
                                                            if (((int)(NativeSupport.raw(81206, v235))) != 0) {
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
                                                                v175 = sub_46EF4360ED20(env, 81206, v178);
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
