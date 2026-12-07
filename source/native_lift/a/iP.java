package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/iP
public class iP {

    private static double r; // D
    private static Comparator d; // Ljava/util/Comparator;
    private static i9 x; // La/i9;
    private wg O; // La/wg;
    private wg q; // La/wg;
    private C0P[] b; // [La/C0P;
    private int a; // I
    private static long c; // J
    private static long[] e; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static Object[] h; // [Ljava/lang/Object;
    private static String[] i; // [Ljava/lang/String;

    public iP() {
        // non-native constructor; body in original jar
    }

     void B(Object[] arg0) {
        // non-native method; body present in original jar bytecode
    }

     int T(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return 0;
    }

     C0P N(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3b3bb550  (([Ljava/lang/Object;)V)
    // lift confidence: medium
     void G(Object[] arg0) {
            byte v8;
            long v15;
            long v19;
            long v23;
            long v27;
            int v29;
            long v36;
            long v38;
            long v41;
            long v46;
            long v54;
            long v61;
            long v63;
            long v69;
            long v73;
            long v76;

        if (arg0 == 0) {
            // goto LABEL_33;
        }
        if (arg0.length <= 0) {
            // goto LABEL_33;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_33:
            return;
        }
        if (arg0[0] != 0) {
            arg0[0].longValue();
            if (((int)(NativeSupport.raw(34152, v73))) == 0) {
                v36 = Object.lookup();
                return;
                v38 = new Class[3];
                v41 = env;
                NativeSupport.raw(a1, v38, 0, MethodHandles.Lookup.class);
                v38[1] = String.class;
                v38[2] = MethodType.class;
                v46 = MethodType.methodType();
                v76 = v36.findStatic();
                v54 = new Class[2];
                v54[0] = Integer.TYPE;
                v54[1] = Long.TYPE;
                v61 = MethodType.methodType();
                v63 = new Object[3];
                v63[0] = v36;
                v63[1] = "y";
                v63[2] = v61;
                v73 = InternalUtil.invokeMethodHandle();
                v73 = InternalUtil.spreadOf();
                v69 = NewGlobalRef(v73);
                v73 = sub_46EF4360ED20(a1, 34152, v69);
            }
            v15 = new Object[2];
            v19 = Integer.valueOf();
            v15[0] = v19;
            v23 = Long.valueOf();
            v15[1] = v23;
            v27 = InternalUtil.invokeSpread();
            v29 = v27.intValue();
            self.a = v29;
        }
    }

    // native EA: 0x46ef3b3bc270  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean U(Object[] arg0) {
            long v7;
            byte v16;
            long v19;
            long v24;
            long v29;
            long v30;
            long v31;
            long v35;
            long v37;
            long v38;
            long v44;
            long v45;
            long v49;
            long v51;
            long v52;
            long v55;
            long v58;
            long v63;
            long v67;
            long v73;
            long v76;
            long v78;
            long v84;
            long v86;
            long v88;
            long v90;
            long v91;
            long v97;
            long v99;
            long v101;
            long v104;
            long v108;
            long v110;
            long v114;
            long v116;
            long v122;
            long v125;
            long v131;
            long v132;
            long v136;
            byte v138;
            long v140;
            long v145;
            long v146;
            long v150;
            long v156;
            long v158;
            long v160;
            long v162;
            long v163;
            long v170;
            long v172;
            long v176;
            long v183;
            long v186;
            long v188;
            long v194;
            long v197;
            long v203;
            long v204;
            long v209;
            long v211;
            long v213;
            long v220;
            long v228;
            long v229;
            long v235;
            long v238;
            long v240;
            long v246;
            long v249;
            long v255;
            long v256;
            long v260;
            byte v262;
            int v263;
            int v264;
            long v272;
            long v274;
            long v276;
            long v282;
            long v283;
            long v287;
            long v290;
            long v292;
            long v299;
            long v304;
            long v307;
            long v315;
            long v317;
            long v323;
            long v326;
            long v332;
            long v338;
            long v343;
            long v347;
            long v349;
            long v354;
            long v357;
            long v363;
            long v370;
            long v378;
            long v380;
            long v386;
            long v388;
            long v392;
            long v396;
            long v398;
            long v399;
            long v402;
            long v406;
            long v408;
            long v412;
            long v413;
            long v418;
            long v420;
            long v423;
            long v425;
            long v431;
            long v432;
            long v435;
            byte v437;
            long v438;
            long v440;
            long v445;
            long v446;
            long v450;
            long v452;
            long v454;
            long v457;
            long v459;
            long v460;
            long v463;
            long v467;
            long v469;
            long v474;
            long v475;
            long v480;
            long v482;
            long v485;
            long v487;
            long v493;
            long v494;
            byte v496;
            long v497;
            long v499;
            long v500;
            long v502;
            long v505;
            long v506;
            long v510;
            long v512;
            long v513;
            long v516;
            long v519;
            long v521;
            long v528;
            long v532;
            long v541;
            long v543;
            long v549;
            long v551;
            long v556;
            long v557;
            long v562;
            long v564;
            long v571;
            long v573;
            long v581;
            long v582;
            long v583;
            long v584;
            long v585;
            long v591;
            long v592;
            long v594;

        if (arg0 == 0) {
            // label LABEL_250:
            // label LABEL_251:
            if (NullPointerException.class == 0) {
                // goto LABEL_253;
            }
            // goto LABEL_252;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_251;
        }
        if (bf.class == 0) {
            // goto LABEL_253;
        }
        if ((arg0[0] instanceof bf) == 0) {
            // goto LABEL_41;
        }
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        if (wX.class == 0) {
            // goto LABEL_253;
        }
        if ((arg0[1] instanceof wX) == 0) {
            // label LABEL_41:
            // label LABEL_42:
            // goto LABEL_251;
        }
        if (arg0.length <= 2) {
            // goto LABEL_6;
        }
        if (Long.class == 0) {
            // goto LABEL_253;
        }
        v16 = arg0[2] instanceof Long;
        if (v16 == 0) {
            // goto LABEL_42;
        }
        if (Long.class == 0) {
            // goto LABEL_253;
        }
        if (self.longValue == 0) {
            // goto LABEL_253;
        }
        if (arg0[2] == 0) {
            // goto LABEL_250;
        }
        v19 = arg0[2].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_253;
        }
        if (iP.class == 0) {
            // goto LABEL_253;
        }
        if (iP.c == 0) {
            // goto LABEL_253;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_253;
        }
        if (((int)(NativeSupport.raw(34158, v581))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_253;
            }
            if (lookup == 0) {
                // goto LABEL_253;
            }
            v584 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_253;
            }
            // goto LABEL_253;
            if (Class.class == 0) {
                // goto LABEL_253;
            }
            v55 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_253;
            }
            v58 = env;
            NativeSupport.raw(a1, v55, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_253;
            }
            v55[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_253;
            }
            v55[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_253;
            }
            v63 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_253;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_253;
            }
            if (self.findStatic == 0) {
                // goto LABEL_253;
            }
            v584 = v584.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_253;
            }
            // goto LABEL_253;
            if (Class.class == 0) {
                // goto LABEL_253;
            }
            v67 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_253;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_253;
            }
            v73 = GetStaticObjectField(Long.class);
            v67[0] = v73;
            v67[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_253;
            }
            v76 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_253;
            }
            if (Object.class == 0) {
                // goto LABEL_253;
            }
            v78 = new Object[3];
            v78[0] = v584;
            v78[1] = "\u00c6";
            v78[2] = v76;
            if (InternalUtil.class == 0) {
                // goto LABEL_253;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_253;
            }
            v581 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_253;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_253;
            }
            v581 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_253;
            }
            v84 = NewGlobalRef(v581);
            v581 = sub_46EF4360ED20(a1, 34158, v84);
        }
        if (Object.class == 0) {
            // goto LABEL_253;
        }
        v24 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_253;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_253;
        }
        v29 = Long.valueOf();
        v24[0] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_253;
        }
        v30 = v19 ^ iP.c;
        v31 = Long.valueOf();
        v24[1] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_253;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_253;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_253;
        }
        v35 = InternalUtil.invokeSpread();
        if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
            // goto LABEL_253;
        }
        if (((int)(NativeSupport.raw(34160, v581))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_73;
            }
            if (lookup == 0) {
                // goto LABEL_73;
            }
            v582 = Object.lookup();
            // goto LABEL_73;
            v90 = env;
            if (Class.class == 0) {
                // goto LABEL_313;
            }
            v91 = NativeSupport.raw(a1, 3, Class.class, 0);
            v90 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_313;
            }
            NativeSupport.raw(a1, v91, 0, MethodHandles.Lookup.class);
            v90 = env;
            if (String.class == 0) {
                // goto LABEL_313;
            }
            NativeSupport.raw(a1, v91, 1, String.class);
            v90 = env;
            if (MethodType.class == 0) {
                // goto LABEL_313;
            }
            NativeSupport.raw(a1, v91, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_73;
            }
            v97 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            // goto LABEL_73;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_73;
            }
            v99 = env;
            if (self.findStatic == 0) {
                // goto LABEL_314;
            }
            v562 = NativeSupport.raw(a1, aBxes);
            v583 = v582.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            if (i9.class == 0) {
                // goto LABEL_73;
            }
            v90 = env;
            if (Class.class == 0) {
                // goto LABEL_313;
            }
            v101 = NativeSupport.raw(a1, 4, Class.class, 0, v562, v97);
            v90 = env;
            if (Object.class == 0) {
                // goto LABEL_313;
            }
            NativeSupport.raw(a1, v101, 0, Object.class);
            v104 = env;
            NativeSupport.raw(a1, v101, 1, Object.class);
            if (Long.class == 0) {
                // goto LABEL_73;
            }
            v108 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_315;
            }
            v110 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v101[2] = v110;
            v101[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_73;
            }
            v114 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            v90 = env;
            if (Object.class == 0) {
                // goto LABEL_313;
            }
            v116 = NativeSupport.raw(a1, 3, Object.class, 0, v101);
            v116[0] = v582;
            v116[1] = "\u00e1";
            v116[2] = v114;
            if (InternalUtil.class == 0) {
                // goto LABEL_73;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_73;
            }
            v581 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_73;
            }
            v581 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            v122 = NewGlobalRef(v581);
            v581 = sub_46EF4360ED20(a1, 34160, v122);
        }
        v37 = env;
        if (Object.class == 0) {
            // label LABEL_235:
            v272 = NativeSupport.raw(a1);
            // label LABEL_236:
            v274 = env;
            if ((NativeSupport.raw(a1, v272, Pl.class)) != 0) {
                // label LABEL_238:
                if (((int)(NativeSupport.raw(34166, v581))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_253;
                    }
                    if (lookup == 0) {
                        // goto LABEL_253;
                    }
                    v290 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_253;
                    }
                    // goto LABEL_253;
                    if (Class.class == 0) {
                        // goto LABEL_253;
                    }
                    v292 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_253;
                    }
                    v292[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_253;
                    }
                    v292[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_253;
                    }
                    v292[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_253;
                    }
                    v299 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_253;
                    }
                    // goto LABEL_253;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_253;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_253;
                    }
                    v290.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_253;
                    }
                    // goto LABEL_253;
                    if (Class.class == 0) {
                        // goto LABEL_253;
                    }
                    v304 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_253;
                    }
                    v307 = env;
                    NativeSupport.raw(a1, v304, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_253;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_253;
                    }
                    v304[1] = Long.TYPE;
                    v304[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_253;
                    }
                    v315 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_253;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_253;
                    }
                    v317 = new Object[3];
                    v317[0] = v290;
                    v317[1] = "\u00c6";
                    v317[2] = v315;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_253;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_253;
                    }
                    v581 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_253;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_253;
                    }
                    v581 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_253;
                    }
                    v323 = NewGlobalRef(v581);
                    v581 = sub_46EF4360ED20(a1, 34166, v323);
                }
                if (Object.class == 0) {
                    // goto LABEL_253;
                }
                v276 = new Object[3];
                v276[0] = v272;
                if (Long.class == 0) {
                    // goto LABEL_253;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_253;
                }
                v282 = Long.valueOf();
                v276[1] = v282;
                if (NativeSupport.hasException()) {
                    // goto LABEL_253;
                }
                v283 = Long.valueOf();
                v276[2] = v283;
                if (NativeSupport.hasException()) {
                    // goto LABEL_253;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_253;
                }
                // goto LABEL_245;
            }
            // label LABEL_474:
            Throw(v272);
            // goto LABEL_253;
            // label LABEL_473:
            NativeSupport.raw(a1);
            // goto LABEL_474;
        }
        v38 = NativeSupport.raw(a1, 4, Object.class, 0, v24);
        v38[0] = arg0[0];
        v38[1] = arg0[1];
        if (Long.class == 0) {
            // goto LABEL_234;
        }
        if (Long.class == 0) {
            // goto LABEL_234;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_234;
        }
        v44 = Long.valueOf();
        v38[2] = v44;
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        v45 = Long.valueOf();
        v38[3] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_234;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_234;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_234;
        }
        v49 = InternalUtil.invokeSpread();
        v51 = env;
        if (NativeSupport.hasException()) {
            v52 = NativeSupport.raw(a1);
            // goto LABEL_74;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_73;
        }
        if (((int)(NativeSupport.raw(34163, v581))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_73;
            }
            if (lookup == 0) {
                // goto LABEL_73;
            }
            v582 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            if (CallSite.class == 0) {
                // goto LABEL_73;
            }
            v90 = env;
            if (Class.class == 0) {
                // goto LABEL_313;
            }
            v326 = NativeSupport.raw(a1, 3, Class.class, 0);
            v90 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_313;
            }
            NativeSupport.raw(a1, v326, 0, MethodHandles.Lookup.class);
            v90 = env;
            if (String.class == 0) {
                // goto LABEL_313;
            }
            NativeSupport.raw(a1, v326, 1, String.class);
            v90 = env;
            if (MethodType.class == 0) {
                // goto LABEL_313;
            }
            NativeSupport.raw(a1, v326, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_73;
            }
            v332 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            if (iP.class == 0) {
                // goto LABEL_73;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_73;
            }
            v99 = env;
            NativeSupport.raw(a1, aBxes);
            v583 = v582.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            if (Boolean.class == 0) {
                // goto LABEL_73;
            }
            v108 = env;
            v585 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v90 = env;
            v338 = NativeSupport.raw(a1, 3, Class.class, 0);
            v90 = env;
            NativeSupport.raw(a1, v338, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_73;
            }
            v108 = env;
            v343 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v338[1] = v343;
            v338[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_73;
            }
            v347 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            v90 = env;
            v349 = NativeSupport.raw(a1, 3, Object.class, 0, v338, v332);
            v349[0] = v582;
            v349[1] = "\u00e1";
            v349[2] = v347;
            if (InternalUtil.class == 0) {
                // goto LABEL_73;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_73;
            }
            v581 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_73;
            }
            v581 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            v354 = NewGlobalRef(v581);
            v581 = sub_46EF4360ED20(a1, 34163, v354);
            // goto LABEL_104;
            // goto LABEL_313;
            // goto LABEL_315;
            // label LABEL_313:
            v52 = NativeSupport.raw(a1);
            // goto LABEL_74;
            // label LABEL_315:
            v52 = NativeSupport.raw(a1);
            // label LABEL_74:
            v88 = env;
            if ((NativeSupport.raw(a1, v52, Pl.class)) == 0) {
                // goto LABEL_474;
            }
            // goto LABEL_238;
            // label LABEL_521:
            NativeSupport.raw(a1);
            // goto LABEL_474;
            // label LABEL_314:
            v52 = NativeSupport.raw(a1);
            // goto LABEL_74;
        }
        // label LABEL_104:
        v37 = env;
        if (Object.class == 0) {
            // goto LABEL_235;
        }
        v125 = NativeSupport.raw(a1, 3, Object.class, 0, v38);
        v125[0] = v49;
        if (Long.class == 0) {
            // goto LABEL_234;
        }
        if (Long.class == 0) {
            // goto LABEL_234;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_234;
        }
        v131 = Long.valueOf();
        v125[1] = v131;
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        v132 = Long.valueOf();
        v125[2] = v132;
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_234;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_234;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_234;
        }
        v136 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_73:
            v52 = NativeSupport.exceptionOccurred();
            // goto LABEL_74;
        }
        // label LABEL_234:
        v272 = NativeSupport.exceptionOccurred();
        // goto LABEL_236;
        v138 = v136.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        if ((v35 != 0) || (v138 == 0)) {
            if (0 != 0) {
                // goto LABEL_254;
            }
            return false;
        }
        if (((int)(NativeSupport.raw(34167, v581))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_253;
            }
            if (lookup == 0) {
                // goto LABEL_253;
            }
            v582 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_253;
            }
            // goto LABEL_253;
            if (Class.class == 0) {
                // goto LABEL_253;
            }
            v357 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_253;
            }
            v357[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_253;
            }
            v357[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_253;
            }
            v357[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_253;
            }
            v363 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_253;
            }
            if (iP.class == 0) {
                // goto LABEL_253;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_253;
            }
            if (self.findStatic == 0) {
                // goto LABEL_253;
            }
            v582 = v582.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_253;
            }
            if (iq[].class == 0) {
                // goto LABEL_253;
            }
            if (Class.class == 0) {
                // goto LABEL_253;
            }
            v370 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_253;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_253;
            }
            v370[0] = Long.TYPE;
            v370[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_253;
            }
            v378 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_253;
            }
            if (Object.class == 0) {
                // goto LABEL_253;
            }
            v380 = new Object[3];
            v380[0] = v582;
            v380[1] = "\u00c6";
            v380[2] = v378;
            if (InternalUtil.class == 0) {
                // goto LABEL_253;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_253;
            }
            v581 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_253;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_253;
            }
            v581 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_253;
            }
            v386 = NewGlobalRef(v581);
            v581 = sub_46EF4360ED20(a1, 34167, v386);
        }
        if (Object.class == 0) {
            // goto LABEL_253;
        }
        v140 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_253;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_253;
        }
        v145 = Long.valueOf();
        v140[0] = v145;
        if (NativeSupport.hasException()) {
            // goto LABEL_253;
        }
        v146 = Long.valueOf();
        v140[1] = v146;
        if (NativeSupport.hasException()) {
            // goto LABEL_253;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_253;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_253;
        }
        v150 = InternalUtil.invokeSpread();
        if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
            // goto LABEL_253;
        }
        if (v150 == 0) {
            // goto LABEL_250;
        }
        if (v150.length <= 0) {
            // label LABEL_232:
            if (0 != 0) {
                // goto LABEL_254;
            }
            return false;
        }
        v7 = 0;
        while (1) {
            v584 = v7;
            if (v150 == 0) {
                // goto LABEL_250;
            }
            if (((int)v584) >= v150.length) {
                if (ArrayIndexOutOfBoundsException.class == 0) {
                    // goto LABEL_253;
                }
                // label LABEL_252:
                // goto LABEL_253;
            }
            v594 = v150[(int)v584];
            if ((v30 <= 0) || (0 != 0)) {
                if (0 != 0) {
                    // goto LABEL_232;
                }
                // goto LABEL_228;
            }
            if (v304 == 0) {
                v156 = env;
                if (NullPointerException.class == 0) {
                    v86 = NativeSupport.raw(a1);
                    v388 = env;
                    if ((NativeSupport.raw(a1, v86, Pl.class)) != 0) {
                        // goto LABEL_362;
                    }
                    if ((v86 instanceof Pl) == 0) {
                        // goto LABEL_474;
                    }
                    // goto LABEL_421;
                    // goto LABEL_391;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_351;
                }
            }
            if (iP.class == 0) {
                break;
            }
            v158 = env;
            if (self.q == 0) {
                // goto LABEL_357;
            }
            v592 = NativeSupport.raw(a1, v304, self.q);
            if (NativeSupport.hasException()) {
                // goto LABEL_351;
            }
            if (((int)(NativeSupport.raw(34168, v581))) != 0) {
                // goto LABEL_171;
            }
            if (Object.class == 0) {
                break;
            }
            if (lookup == 0) {
                break;
            }
            v160 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_351;
            }
            break;
            v162 = env;
            if (Class.class == 0) {
                // goto LABEL_358;
            }
            v163 = NativeSupport.raw(a1, 3, Class.class, 0);
            v162 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_358;
            }
            NativeSupport.raw(a1, v163, 0, MethodHandles.Lookup.class);
            v162 = env;
            if (String.class == 0) {
                // goto LABEL_358;
            }
            NativeSupport.raw(a1, v163, 1, String.class);
            v162 = env;
            if (MethodType.class == 0) {
                // goto LABEL_358;
            }
            NativeSupport.raw(a1, v163, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                break;
            }
            v170 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_351;
            }
            break;
            if (MethodHandles.Lookup.class == 0) {
                break;
            }
            v172 = env;
            if (self.findStatic == 0) {
                // goto LABEL_356;
            }
            v564 = NativeSupport.raw(a1, aBxes);
            v591 = v160.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_351:
                v86 = NativeSupport.exceptionOccurred();
                v388 = env;
                if ((NativeSupport.raw(a1, v86, Pl.class)) != 0) {
                    // goto LABEL_362;
                }
                if ((v86 instanceof Pl) == 0) {
                    // goto LABEL_474;
                }
                // goto LABEL_421;
                // label LABEL_391:
                NativeSupport.raw(a1);
                // goto LABEL_474;
            }
            break;
            v162 = env;
            if (Class.class == 0) {
                // goto LABEL_358;
            }
            v176 = NativeSupport.raw(a1, 5, Class.class, 0, v564, v170);
            v162 = env;
            if (Object.class == 0) {
                // goto LABEL_358;
            }
            NativeSupport.raw(a1, v176, 0, Object.class);
            v176[1] = Object.class;
            v176[2] = Object.class;
            if (Long.class == 0) {
                break;
            }
            v158 = env;
            if (Long.TYPE == 0) {
                // label LABEL_357:
                v392 = NativeSupport.raw(a1);
                // goto LABEL_360;
            }
            v183 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v176[3] = v183;
            v176[4] = Long.TYPE;
            if (MethodType.class == 0) {
                break;
            }
            v186 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_351;
            }
            v162 = env;
            if (Object.class == 0) {
                // goto LABEL_358;
            }
            v188 = NativeSupport.raw(a1, 3, Object.class, 0, v176);
            v188[0] = v160;
            v188[1] = "\u00e1";
            v188[2] = v186;
            if (InternalUtil.class == 0) {
                break;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                break;
            }
            v581 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_351;
            }
            if (InternalUtil.spreadOf == 0) {
                break;
            }
            v581 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                break;
            }
            v194 = NewGlobalRef(v581);
            v581 = sub_46EF4360ED20(a1, 34168, v194);
            // label LABEL_171:
            v162 = env;
            if (Object.class == 0) {
                // goto LABEL_358;
            }
            v197 = NativeSupport.raw(a1, 5, Object.class, 0);
            v197[0] = v592;
            v197[1] = arg0[1];
            v197[2] = v594;
            if (Long.class == 0) {
                break;
            }
            if (Long.class == 0) {
                break;
            }
            if (Long.valueOf == 0) {
                break;
            }
            v203 = Long.valueOf();
            v197[3] = v203;
            if (NativeSupport.hasException()) {
                break;
            }
            v204 = Long.valueOf();
            v197[4] = v204;
            if (NativeSupport.hasException()) {
                break;
            }
            if (InternalUtil.class == 0) {
                break;
            }
            if (InternalUtil.class == 0) {
                break;
            }
            if (InternalUtil.invokeSpread == 0) {
                break;
            }
            v592 = InternalUtil.invokeSpread();
            v209 = env;
            if (NativeSupport.hasException()) {
                v392 = NativeSupport.raw(a1);
                // goto LABEL_360;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                break;
            }
            if (((int)(NativeSupport.raw(34172, v581))) != 0) {
                // goto LABEL_212;
            }
            if (Object.class == 0) {
                break;
            }
            if (lookup == 0) {
                break;
            }
            v211 = Object.lookup();
            break;
            v162 = env;
            if (Class.class == 0) {
                // goto LABEL_358;
            }
            v213 = NativeSupport.raw(a1, 3, Class.class, 0);
            v162 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_358;
            }
            NativeSupport.raw(a1, v213, 0, MethodHandles.Lookup.class);
            v162 = env;
            if (String.class == 0) {
                // goto LABEL_358;
            }
            NativeSupport.raw(a1, v213, 1, String.class);
            v162 = env;
            if (MethodType.class == 0) {
                // goto LABEL_358;
            }
            NativeSupport.raw(a1, v213, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                break;
            }
            v220 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                break;
            }
            break;
            if (MethodHandles.Lookup.class == 0) {
                break;
            }
            v172 = env;
            if (self.findStatic == 0) {
                // label LABEL_356:
                v392 = NativeSupport.raw(a1);
                // goto LABEL_360;
            }
            NativeSupport.raw(a1, aBxes);
            v591 = v211.findStatic();
            if (NativeSupport.hasException()) {
                break;
            }
            if (Boolean.class == 0) {
                break;
            }
            v158 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_357;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v162 = env;
            // label LABEL_358:
            v392 = NativeSupport.raw(a1);
            // goto LABEL_360;
            NativeSupport.raw(a1, v228, 0, v229);
            v228[1] = v229;
            if (Long.class == 0) {
                break;
            }
            v158 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_357;
            }
            v235 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v228[2] = v235;
            v228[3] = Long.TYPE;
            if (MethodType.class == 0) {
                break;
            }
            v238 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                break;
            }
            v162 = env;
            if (Object.class == 0) {
                // goto LABEL_358;
            }
            v240 = NativeSupport.raw(a1, 3, Object.class, 0, v228, v220);
            v240[0] = v211;
            v240[1] = "\u00c6";
            v240[2] = v238;
            if (InternalUtil.class == 0) {
                break;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                break;
            }
            v581 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                break;
            }
            if (InternalUtil.spreadOf == 0) {
                break;
            }
            v581 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                break;
            }
            v246 = NewGlobalRef(v581);
            v581 = sub_46EF4360ED20(a1, 34172, v246);
            // label LABEL_212:
            v162 = env;
            if (Object.class == 0) {
                // goto LABEL_358;
            }
            v249 = NativeSupport.raw(a1, 4, Object.class, 0, v197);
            v249[0] = arg0[0];
            v249[1] = v592;
            if (Long.class == 0) {
                break;
            }
            if (Long.class == 0) {
                break;
            }
            if (Long.valueOf == 0) {
                break;
            }
            v255 = Long.valueOf();
            v249[2] = v255;
            if (NativeSupport.hasException()) {
                break;
            }
            v256 = Long.valueOf();
            v249[3] = v256;
            if (NativeSupport.hasException()) {
                break;
            }
            if (InternalUtil.class == 0) {
                break;
            }
            if (InternalUtil.class == 0) {
                break;
            }
            if (InternalUtil.invokeSpread == 0) {
                break;
            }
            v260 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                break;
            }
            if (Boolean.class == 0) {
                break;
            }
            if (self.booleanValue == 0) {
                break;
            }
            v262 = v260.booleanValue();
            if (NativeSupport.hasException()) {
                break;
            }
            if (v262 != 0) {
                // goto LABEL_253;
            }
            v263 = v584 + 1;
            // label LABEL_228:
            if (0 >= 0xFF) {
            } else {
                v264 = 0 + 1;
            }
            v7 = (int)v263;
            if (v263 >= v150.length) {
                // goto LABEL_232;
            }
        }
        v392 = NativeSupport.exceptionOccurred();
        // label LABEL_360:
        v388 = env;
        if (Pl.class == 0) {
            // goto LABEL_391;
        }
        if ((NativeSupport.raw(a1, v392, Pl.class)) == 0) {
            v432 = env;
            // label LABEL_397:
            v437 = NativeSupport.raw(a1, v392, Pl.class);
            // goto LABEL_420;
        }
        // label LABEL_362:
        if (((int)(NativeSupport.raw(34176, v581))) != 0) {
            // goto LABEL_399;
        }
        if (Object.class == 0) {
            // goto LABEL_416;
        }
        if (lookup == 0) {
            // goto LABEL_416;
        }
        v396 = Object.lookup();
        // goto LABEL_416;
        v398 = env;
        if (Class.class == 0) {
            // goto LABEL_410;
        }
        v399 = NativeSupport.raw(a1, 3, Class.class, 0);
        v398 = env;
        // label LABEL_410:
        v435 = NativeSupport.raw(a1);
        // goto LABEL_418;
        NativeSupport.raw(a1, v399, 2, v402);
        if (methodType == 0) {
            // goto LABEL_416;
        }
        v406 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_416;
        }
        // goto LABEL_416;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_416;
        }
        v408 = env;
        if (self.findStatic == 0) {
            v435 = NativeSupport.raw(a1);
            // goto LABEL_418;
        }
        v571 = NativeSupport.raw(a1, aBxes);
        v582 = v396.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_416:
            v435 = NativeSupport.exceptionOccurred();
            // goto LABEL_418;
        }
        if (Pl.class == 0) {
            // goto LABEL_452;
        }
        v412 = env;
        if (Class.class == 0) {
            // goto LABEL_395;
        }
        v413 = NativeSupport.raw(a1, 3, Class.class, 0, v571, v406);
        v412 = env;
        if (Object.class == 0) {
            // goto LABEL_395;
        }
        NativeSupport.raw(a1, v413, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_390;
        }
        v418 = env;
        if (Long.TYPE == 0) {
            v431 = NativeSupport.raw(a1);
            // goto LABEL_396;
        }
        v420 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v413[1] = v420;
        v413[2] = Long.TYPE;
        // label LABEL_390:
        // label LABEL_396:
        v432 = env;
        // goto LABEL_397;
        v412 = env;
        if (Object.class == 0) {
            // label LABEL_395:
            v431 = NativeSupport.raw(a1);
            // goto LABEL_396;
        }
        v425 = NativeSupport.raw(a1, 3, Object.class, 0, v413);
        v425[0] = v396;
        v425[1] = "\u00c6";
        v425[2] = v423;
        if (InternalUtil.class == 0) {
            // goto LABEL_390;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_390;
        }
        v581 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_390;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_390;
        }
        v581 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_390;
        }
        v438 = NewGlobalRef(v581);
        v581 = sub_46EF4360ED20(a1, 34176, v438);
        // label LABEL_399:
        v398 = env;
        if (Object.class == 0) {
            // goto LABEL_410;
        }
        v440 = NativeSupport.raw(a1, 3, Object.class, 0);
        v440[0] = v392;
        if (Long.class == 0) {
            // goto LABEL_416;
        }
        if (Long.class == 0) {
            // goto LABEL_416;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_416;
        }
        v445 = Long.valueOf();
        v440[1] = v445;
        if (NativeSupport.hasException()) {
            // goto LABEL_416;
        }
        v446 = Long.valueOf();
        v440[2] = v446;
        if (NativeSupport.hasException()) {
            // goto LABEL_416;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_416;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_416;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_416;
        }
        v450 = InternalUtil.invokeSpread();
        v452 = env;
        if (NativeSupport.hasException()) {
            v435 = NativeSupport.raw(a1);
            // goto LABEL_418;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_416;
        }
        if (v450 != 0) {
            Throw(v450);
            // goto LABEL_416;
        }
        v454 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_416;
        v435 = NativeSupport.raw(a1);
        // label LABEL_418:
        v88 = env;
        if (Pl.class == 0) {
            // goto LABEL_521;
        }
        v437 = NativeSupport.raw(a1, v435, Pl.class);
        // label LABEL_420:
        if (v437 == 0) {
            // goto LABEL_474;
        }
        // label LABEL_421:
        if (((int)(NativeSupport.raw(34179, v581))) != 0) {
            // goto LABEL_457;
        }
        if (Object.class == 0) {
            // goto LABEL_480;
        }
        if (lookup == 0) {
            // goto LABEL_480;
        }
        v457 = Object.lookup();
        // goto LABEL_480;
        v459 = env;
        if (Class.class == 0) {
            // goto LABEL_450;
        }
        v460 = NativeSupport.raw(a1, 3, Class.class, 0);
        v459 = env;
        // label LABEL_450:
        v494 = NativeSupport.raw(a1);
        // goto LABEL_482;
        NativeSupport.raw(a1, v460, 2, v463);
        if (methodType == 0) {
            // goto LABEL_480;
        }
        v467 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_480;
        }
        // goto LABEL_480;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_480;
        }
        v469 = env;
        if (self.findStatic == 0) {
            v494 = NativeSupport.raw(a1);
            // goto LABEL_482;
        }
        v573 = NativeSupport.raw(a1, aBxes);
        v582 = v457.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_480;
        }
        if (Pl.class == 0) {
            // label LABEL_452:
            v287 = NativeSupport.exceptionOccurred();
            // goto LABEL_249;
        }
        v474 = env;
        if (Class.class == 0) {
            // goto LABEL_454;
        }
        v475 = NativeSupport.raw(a1, 3, Class.class, 0, v573, v467);
        v474 = env;
        if (Object.class == 0) {
            // goto LABEL_454;
        }
        NativeSupport.raw(a1, v475, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_449;
        }
        v480 = env;
        if (Long.TYPE == 0) {
            v493 = NativeSupport.raw(a1);
            // goto LABEL_455;
        }
        v482 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v475[1] = v482;
        v475[2] = Long.TYPE;
        // label LABEL_449:
        // label LABEL_455:
        v496 = v493 instanceof Pl;
        // goto LABEL_484;
        v474 = env;
        if (Object.class == 0) {
            // label LABEL_454:
            v493 = NativeSupport.raw(a1);
            // goto LABEL_455;
        }
        v487 = NativeSupport.raw(a1, 3, Object.class, 0, v475);
        v487[0] = v457;
        v487[1] = "\u00c6";
        v487[2] = v485;
        if (InternalUtil.class == 0) {
            // goto LABEL_449;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_449;
        }
        v581 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_449;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_449;
        }
        v581 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_449;
        }
        v497 = NewGlobalRef(v581);
        v581 = sub_46EF4360ED20(a1, 34179, v497);
        // label LABEL_457:
        v499 = env;
        if (Object.class == 0) {
            v513 = NativeSupport.raw(a1);
            // goto LABEL_470;
        }
        v500 = NativeSupport.raw(a1, 3, Object.class, 0);
        v500[0] = v435;
        // label LABEL_469:
        v513 = NativeSupport.exceptionOccurred();
        // label LABEL_470:
        v274 = env;
        if ((NativeSupport.raw(a1, v513, Pl.class)) != 0) {
            // goto LABEL_485;
        }
        // goto LABEL_474;
        // goto LABEL_473;
        v505 = v502.method();
        v500[1] = v505;
        if ((NativeSupport.hasException()) || (v506 = InternalUtil.class.method(), v500[2] = v506, NativeSupport.hasException())) {
            // label LABEL_480:
            v494 = NativeSupport.exceptionOccurred();
            // goto LABEL_482;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_469;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_469;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_480;
        }
        v510 = InternalUtil.invokeSpread();
        v512 = env;
        if (NativeSupport.hasException()) {
            v494 = NativeSupport.raw(a1);
            // goto LABEL_482;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_480;
        }
        if (v510 != 0) {
            Throw(v510);
            // goto LABEL_480;
        }
        v516 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_480;
        v494 = NativeSupport.raw(a1);
        // label LABEL_482:
        v88 = env;
        if (Pl.class == 0) {
            // goto LABEL_521;
        }
        v496 = NativeSupport.raw(a1, v494, Pl.class);
        // label LABEL_484:
        if (v496 == 0) {
            // goto LABEL_474;
        }
        // label LABEL_485:
        if (((int)(NativeSupport.raw(34182, v581))) != 0) {
            // label LABEL_514:
            if (Object.class == 0) {
                // goto LABEL_253;
            }
            v551 = new Object[3];
            v551[0] = v494;
            if (Long.class == 0) {
                // goto LABEL_253;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_253;
            }
            v556 = Long.valueOf();
            v551[1] = v556;
            if (NativeSupport.hasException()) {
                // goto LABEL_253;
            }
            v557 = Long.valueOf();
            v551[2] = v557;
            if (NativeSupport.hasException()) {
                // goto LABEL_253;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_253;
            }
            // label LABEL_245:
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_253;
            }
            v287 = InternalUtil.invokeSpread();
            if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                // goto LABEL_253;
            }
            if (v287 != 0) {
                // label LABEL_249:
                Throw(v287);
                // goto LABEL_253;
            }
            // goto LABEL_250;
        }
        v519 = Object.lookup();
        v521 = new Class[3];
        v521[0] = MethodHandles.Lookup.class;
        v521[1] = String.class;
        v521[2] = MethodType.class;
        v528 = MethodType.methodType();
        v582 = v519.findStatic();
        v532 = new Class[3];
        v532[0] = Object.class;
        v532[1] = Long.TYPE;
        v532[2] = Long.TYPE;
        v541 = MethodType.methodType();
        v543 = new Object[3];
        v543[0] = v519;
        v543[1] = "\u00c6";
        v543[2] = v541;
        v581 = InternalUtil.invokeMethodHandle();
        v581 = InternalUtil.spreadOf();
        v549 = NewGlobalRef(v581);
        v581 = sub_46EF4360ED20(a1, 34182, v549);
        // goto LABEL_514;
        // label LABEL_253:
        if (0 != 0) {
            // label LABEL_254:
            PopLocalFrame(0, v7, 0);
        }
    }

    private boolean C(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef3b3c2650  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean Q(Object[] arg0) {
            byte v10;
            byte v20;
            byte v24;
            long v26;
            long v31;
            long v37;
            long v38;
            long v39;
            long v44;
            long v49;
            long v50;
            long v53;
            long v57;
            long v69;
            long v77;
            long v79;
            long v83;
            long v85;
            long v91;
            long v92;
            long v95;
            long v99;
            long v105;
            long v113;
            long v125;
            long v127;
            long v131;
            long v133;
            long v138;
            long v141;
            long v142;
            long v147;
            long v148;
            long v151;
            long v155;
            long v161;
            long v169;
            long v178;
            long v180;
            long v184;
            long v186;
            long v191;
            long v192;
            long v195;
            long v199;
            long v205;
            long v213;
            long v222;
            long v224;
            long v228;
            long v230;
            long v235;
            long v236;
            long v239;
            long v243;
            long v249;
            long v258;
            long v270;
            long v272;
            long v276;
            long v278;
            long v283;
            long v285;
            long v286;
            long v291;
            long v292;
            long v295;
            long v298;
            long v300;
            long v306;
            long v314;
            long v323;
            long v325;
            long v329;
            long v331;
            long v336;
            long v337;
            long v340;
            long v343;
            long v345;
            long v351;
            long v360;
            long v369;
            long v371;
            long v375;
            long v377;
            long v382;
            long v383;
            long v386;
            long v389;
            long v391;
            long v397;
            long v406;
            long v418;
            long v420;
            long v424;
            long v426;
            long v431;
            long v433;
            long v434;
            long v439;
            long v440;
            long v444;
            long v449;
            long v452;
            long v461;
            long v466;
            long v468;
            long v470;
            long v476;
            long v479;
            long v485;
            long v492;
            long v500;
            long v502;
            long v506;
            long v522;
            long v523;
            long v524;
            long v525;
            long v526;
            long v529;

        if (arg0 == 0) {
            // goto LABEL_393;
        }
        if (arg0.length <= 4) {
            // label LABEL_3:
            // goto LABEL_394;
        }
        v10 = arg0[4] instanceof Integer;
        if (v10 == 0) {
            // label LABEL_397:
            // label LABEL_398:
            // label LABEL_394:
            return false;
        }
        if (arg0[4] == 0) {
            // goto LABEL_393;
        }
        arg0[4].intValue();
        if (arg0.length <= 3) {
            // goto LABEL_3;
        }
        if ((arg0[3] instanceof Integer) == 0) {
            // label LABEL_399:
            // goto LABEL_398;
        }
        if (arg0[3] == 0) {
            // goto LABEL_393;
        }
        arg0[3].intValue();
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        if ((arg0[2] instanceof Integer) == 0) {
            // goto LABEL_399;
        }
        if (arg0[2] == 0) {
            // label LABEL_393:
            // goto LABEL_394;
        }
        arg0[2].intValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof mz) == 0) {
            // goto LABEL_399;
        }
        if (arg0.length <= 5) {
            // goto LABEL_3;
        }
        v20 = arg0[5] instanceof Double;
        if (v20 == 0) {
            // goto LABEL_397;
        }
        if (arg0[5] == 0) {
            // goto LABEL_393;
        }
        arg0[5].doubleValue();
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        v24 = arg0[1] instanceof Long;
        if (v24 == 0) {
            // goto LABEL_397;
        }
        if (arg0[1] == 0) {
            // goto LABEL_393;
        }
        v26 = arg0[1].longValue();
        if (((int)(NativeSupport.raw(34196, v522))) == 0) {
            v529 = Object.lookup();
            v449 = new Class[3];
            v452 = env;
            NativeSupport.raw(a1, v449, 0, MethodHandles.Lookup.class);
            v449[1] = String.class;
            v449[2] = MethodType.class;
            v523 = MethodType.methodType();
            v529 = v529.findStatic();
            return false;
            v461 = new Class[2];
            v461[0] = Long.TYPE;
            v466 = env;
            NativeSupport.raw(a1, v461, 1, Long.TYPE);
            v468 = MethodType.methodType();
            v470 = new Object[3];
            v470[0] = v529;
            v470[1] = "\u00c6";
            v470[2] = v468;
            v522 = InternalUtil.invokeMethodHandle();
            v522 = InternalUtil.spreadOf();
            v476 = NewGlobalRef(v522);
            v522 = sub_46EF4360ED20(a1, 34196, v476);
        }
        v31 = new Object[2];
        v37 = Long.valueOf();
        v38 = env;
        NativeSupport.raw(a1, v31, 0, v37);
        v39 = Long.valueOf();
        v31[1] = v39;
        v529 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(34197, v522))) == 0) {
            v523 = Object.lookup();
            v479 = new Class[3];
            v479[0] = MethodHandles.Lookup.class;
            v479[1] = String.class;
            v479[2] = MethodType.class;
            v485 = MethodType.methodType();
            return false;
            v525 = v523.findStatic();
            v492 = new Class[3];
            v492[0] = Object.class;
            v492[1] = Long.TYPE;
            v492[2] = Long.TYPE;
            v500 = MethodType.methodType();
            v502 = new Object[3];
            v502[0] = v523;
            v502[1] = aBxes;
            v502[2] = v500;
            v522 = InternalUtil.invokeMethodHandle();
            v522 = InternalUtil.spreadOf();
            v506 = NewGlobalRef(v522);
            v522 = sub_46EF4360ED20(a1, 34197, v506);
        }
        v44 = new Object[3];
        v44[0] = arg0[0];
        v49 = Long.valueOf();
        v44[1] = v49;
        v50 = Long.valueOf();
        v44[2] = v50;
        v53 = InternalUtil.invokeSpread();
        v53.doubleValue();
        if (((int)(NativeSupport.raw(34198, v522))) == 0) {
            v524 = Object.lookup();
            v57 = new Class[3];
            v57[0] = MethodHandles.Lookup.class;
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v526 = MethodType.methodType();
            return false;
            v524 = v524.findStatic();
            v69 = new Class[3];
            v69[0] = Object.class;
            v69[1] = Long.TYPE;
            v69[2] = Long.TYPE;
            v77 = MethodType.methodType();
            v79 = new Object[3];
            v79[0] = v524;
            v79[1] = aBxes;
            v79[2] = v77;
            v522 = InternalUtil.invokeMethodHandle();
            v522 = InternalUtil.spreadOf();
            v83 = NewGlobalRef(v522);
            v522 = sub_46EF4360ED20(a1, 34198, v83);
        }
        v85 = new Object[3];
        v85[0] = arg0[0];
        v91 = Long.valueOf();
        v85[1] = v91;
        v92 = Long.valueOf();
        v85[2] = v92;
        v95 = InternalUtil.invokeSpread();
        v95.doubleValue();
        if (((int)(NativeSupport.raw(34199, v522))) == 0) {
            v524 = Object.lookup();
            v99 = new Class[3];
            v99[0] = MethodHandles.Lookup.class;
            v99[1] = String.class;
            v99[2] = MethodType.class;
            v105 = MethodType.methodType();
            return false;
            v524 = v524.findStatic();
            v113 = new Class[5];
            v113[0] = Double.TYPE;
            v113[1] = Double.TYPE;
            v113[2] = Double.TYPE;
            v113[3] = Long.TYPE;
            v113[4] = Long.TYPE;
            v125 = MethodType.methodType();
            v127 = new Object[3];
            v127[0] = v524;
            v127[1] = "\u00c6";
            v127[2] = v125;
            v522 = InternalUtil.invokeMethodHandle();
            v522 = InternalUtil.spreadOf();
            v131 = NewGlobalRef(v522);
            v522 = sub_46EF4360ED20(a1, 34199, v131);
        }
        v133 = new Object[5];
        v138 = Double.valueOf();
        v133[0] = v138;
        v141 = Double.valueOf();
        v133[1] = v141;
        v142 = Double.valueOf();
        v133[2] = v142;
        v147 = Long.valueOf();
        v133[3] = v147;
        v148 = Long.valueOf();
        v133[4] = v148;
        v151 = InternalUtil.invokeSpread();
        v151.doubleValue();
        if (((int)(NativeSupport.raw(34201, v522))) == 0) {
            v524 = Object.lookup();
            return false;
            v155 = new Class[3];
            v155[0] = MethodHandles.Lookup.class;
            v155[1] = String.class;
            v155[2] = MethodType.class;
            v161 = MethodType.methodType();
            return false;
            v524 = v524.findStatic();
            v169 = new Class[3];
            v169[0] = Object.class;
            v169[1] = Long.TYPE;
            v169[2] = Long.TYPE;
            v178 = MethodType.methodType();
            v180 = new Object[3];
            v180[0] = v524;
            v180[1] = aBxes;
            v180[2] = v178;
            v522 = InternalUtil.invokeMethodHandle();
            v522 = InternalUtil.spreadOf();
            v184 = NewGlobalRef(v522);
            v522 = sub_46EF4360ED20(a1, 34201, v184);
        }
        v186 = new Object[3];
        v186[0] = arg0[0];
        v191 = Long.valueOf();
        v186[1] = v191;
        v192 = Long.valueOf();
        v186[2] = v192;
        v195 = InternalUtil.invokeSpread();
        v195.doubleValue();
        if (((int)(NativeSupport.raw(34202, v522))) == 0) {
            v524 = Object.lookup();
            return false;
            v199 = new Class[3];
            v199[0] = MethodHandles.Lookup.class;
            v199[1] = String.class;
            v199[2] = MethodType.class;
            v205 = MethodType.methodType();
            return false;
            v524 = v524.findStatic();
            v213 = new Class[3];
            v213[0] = Object.class;
            v213[1] = Long.TYPE;
            v213[2] = Long.TYPE;
            v222 = MethodType.methodType();
            v224 = new Object[3];
            v224[0] = v524;
            v224[1] = aBxes;
            v224[2] = v222;
            v522 = InternalUtil.invokeMethodHandle();
            v522 = InternalUtil.spreadOf();
            v228 = NewGlobalRef(v522);
            v522 = sub_46EF4360ED20(a1, 34202, v228);
        }
        v230 = new Object[3];
        v230[0] = arg0[0];
        v235 = Long.valueOf();
        v230[1] = v235;
        v236 = Long.valueOf();
        v230[2] = v236;
        v239 = InternalUtil.invokeSpread();
        v239.doubleValue();
        if (((int)(NativeSupport.raw(34204, v522))) == 0) {
            v524 = Object.lookup();
            return false;
            v243 = new Class[3];
            v243[0] = MethodHandles.Lookup.class;
            v243[1] = String.class;
            v243[2] = MethodType.class;
            v249 = MethodType.methodType();
            return false;
            v524 = v524.findStatic();
            v258 = new Class[5];
            v258[0] = Double.TYPE;
            v258[1] = Double.TYPE;
            v258[2] = Double.TYPE;
            v258[3] = Long.TYPE;
            v258[4] = Long.TYPE;
            v270 = MethodType.methodType();
            v272 = new Object[3];
            v272[0] = v524;
            v272[1] = "\u00c6";
            v272[2] = v270;
            v522 = InternalUtil.invokeMethodHandle();
            v522 = InternalUtil.spreadOf();
            v276 = NewGlobalRef(v522);
            v522 = sub_46EF4360ED20(a1, 34204, v276);
        }
        v278 = new Object[5];
        v283 = Double.valueOf();
        v278[0] = v283;
        v285 = Double.valueOf();
        v278[1] = v285;
        v286 = Double.valueOf();
        v278[2] = v286;
        v291 = Long.valueOf();
        v278[3] = v291;
        v292 = Long.valueOf();
        v278[4] = v292;
        v295 = InternalUtil.invokeSpread();
        v295.doubleValue();
        if (((int)(NativeSupport.raw(34205, v522))) == 0) {
            v298 = Object.lookup();
            return false;
            v300 = new Class[3];
            v300[0] = MethodHandles.Lookup.class;
            v300[1] = String.class;
            v300[2] = MethodType.class;
            v306 = MethodType.methodType();
            return false;
            v524 = v298.findStatic();
            v314 = new Class[3];
            v314[0] = Object.class;
            v314[1] = Long.TYPE;
            v314[2] = Long.TYPE;
            v323 = MethodType.methodType();
            v325 = new Object[3];
            v325[0] = v298;
            v325[1] = aBxes;
            v325[2] = v323;
            v522 = InternalUtil.invokeMethodHandle();
            v522 = InternalUtil.spreadOf();
            v329 = NewGlobalRef(v522);
            v522 = sub_46EF4360ED20(a1, 34205, v329);
        }
        v331 = new Object[3];
        v331[0] = arg0[0];
        v336 = Long.valueOf();
        v331[1] = v336;
        v337 = Long.valueOf();
        v331[2] = v337;
        v340 = InternalUtil.invokeSpread();
        v340.doubleValue();
        if (((int)(NativeSupport.raw(34206, v522))) == 0) {
            v343 = Object.lookup();
            return false;
            v345 = new Class[3];
            v345[0] = MethodHandles.Lookup.class;
            v345[1] = String.class;
            v345[2] = MethodType.class;
            v351 = MethodType.methodType();
            return false;
            v524 = v343.findStatic();
            v360 = new Class[3];
            v360[0] = Object.class;
            v360[1] = Long.TYPE;
            v360[2] = Long.TYPE;
            v369 = MethodType.methodType();
            v371 = new Object[3];
            v371[0] = v343;
            v371[1] = aBxes;
            v371[2] = v369;
            v522 = InternalUtil.invokeMethodHandle();
            v522 = InternalUtil.spreadOf();
            v375 = NewGlobalRef(v522);
            v522 = sub_46EF4360ED20(a1, 34206, v375);
        }
        v377 = new Object[3];
        v377[0] = arg0[0];
        v382 = Long.valueOf();
        v377[1] = v382;
        v383 = Long.valueOf();
        v377[2] = v383;
        v386 = InternalUtil.invokeSpread();
        v386.doubleValue();
        if (((int)(NativeSupport.raw(34207, v522))) == 0) {
            v389 = Object.lookup();
            return false;
            v391 = new Class[3];
            v391[0] = MethodHandles.Lookup.class;
            v391[1] = String.class;
            v391[2] = MethodType.class;
            v397 = MethodType.methodType();
            return false;
            v524 = v389.findStatic();
            v406 = new Class[5];
            v406[0] = Double.TYPE;
            v406[1] = Double.TYPE;
            v406[2] = Double.TYPE;
            v406[3] = Long.TYPE;
            v406[4] = Long.TYPE;
            v418 = MethodType.methodType();
            v420 = new Object[3];
            v420[0] = v389;
            v420[1] = "\u00c6";
            v420[2] = v418;
            v522 = InternalUtil.invokeMethodHandle();
            v522 = InternalUtil.spreadOf();
            v424 = NewGlobalRef(v522);
            v522 = sub_46EF4360ED20(a1, 34207, v424);
        }
        v426 = new Object[5];
        v431 = Double.valueOf();
        v426[0] = v431;
        v433 = Double.valueOf();
        v426[1] = v433;
        v434 = Double.valueOf();
        v426[2] = v434;
        v439 = Long.valueOf();
        v426[3] = v439;
        v440 = Long.valueOf();
        v426[4] = v440;
        v444 = InternalUtil.invokeSpread();
        v444.doubleValue();
    }

    // native EA: 0x46ef3b3c8b10  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void d(Object[] arg0) {
            byte v15;
            long v18;
            byte v26;
            long v29;
            long v33;
            long v35;
            long v40;
            long v41;
            long v45;
            long v47;
            long v51;
            long v58;
            long v66;
            long v68;
            long v75;
            long v83;
            long v93;
            long v95;
            long v101;
            long v103;
            long v108;
            long v109;
            long v118;
            long v121;
            long v126;
            long v130;
            long v136;
            long v139;
            long v141;
            long v147;
            long v155;
            long v158;
            long v161;
            long v162;
            long v164;
            long v165;
            long v167;
            long v169;
            byte v171;
            long v174;
            long v175;
            long v181;
            long v182;
            long v186;
            long v188;
            long v189;
            long v195;
            long v202;
            long v204;
            long v210;
            long v211;
            long v216;
            long v218;
            long v221;
            long v223;
            long v229;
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
            long v279;
            long v283;
            long v285;
            long v288;
            long v294;
            long v295;
            long v299;
            long v301;
            long v302;
            byte v303;
            long v305;
            long v312;
            long v314;
            long v320;
            long v321;
            long v326;
            long v328;
            long v331;
            long v333;
            long v339;
            long v342;
            long v347;
            long v348;
            long v352;
            long v355;
            long v357;
            long v364;
            long v369;
            long v378;
            long v380;
            long v386;
            long v392;
            long v404;
            long v405;
            long v411;
            long v412;
            long v423;
            long v425;
            long v426;
            long v430;
            long v433;
            long v438;
            long v439;
            Object[] v440 = new Object[7];
            long v442;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 3) {
            // label LABEL_3:
            // goto LABEL_5;
        }
        if ((arg0[3] instanceof CNH) == 0) {
            // goto LABEL_112;
        }
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        if ((arg0[1] instanceof wX) == 0) {
            // label LABEL_112:
            // label LABEL_113:
            // label LABEL_5:
            return;
        }
        if (arg0.length <= 4) {
            // goto LABEL_3;
        }
        v15 = arg0[4] instanceof Double;
        if (v15 == 0) {
            // goto LABEL_113;
        }
        if (arg0[4] == 0) {
            // goto LABEL_369;
        }
        v18 = arg0[4].doubleValue();
        if (arg0 == 0) {
            // goto LABEL_369;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_115;
        }
        if ((arg0[2] instanceof i9) == 0) {
            // label LABEL_117:
            // goto LABEL_370;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // label LABEL_115:
            // goto LABEL_370;
        }
        v26 = arg0[0] instanceof Long;
        if (v26 == 0) {
            // goto LABEL_117;
        }
        if (arg0[0] == 0) {
            // goto LABEL_369;
        }
        v29 = arg0[0].longValue();
        v33 = iP.c ^ v29;
        if (((int)(NativeSupport.raw(34200, v438))) == 0) {
            v442 = Object.lookup();
            return;
            v118 = new Class[3];
            v121 = env;
            NativeSupport.raw(a1, v118, 0, MethodHandles.Lookup.class);
            v118[1] = String.class;
            v118[2] = MethodType.class;
            v126 = MethodType.methodType();
            v442 = v442.findStatic();
            return;
            v130 = new Class[2];
            v136 = GetStaticObjectField(Long.class);
            v130[0] = v136;
            v130[1] = Long.TYPE;
            v139 = MethodType.methodType();
            v141 = new Object[3];
            v141[0] = v442;
            v141[1] = "\u00c6";
            v141[2] = v139;
            v438 = InternalUtil.invokeMethodHandle();
            v438 = InternalUtil.spreadOf();
            v147 = NewGlobalRef(v438);
            v438 = sub_46EF4360ED20(a1, 34200, v147);
        }
        v35 = new Object[2];
        v40 = Long.valueOf();
        v35[0] = v40;
        v41 = Long.valueOf();
        v35[1] = v41;
        v45 = InternalUtil.invokeSpread();
        if (v45 != 0) {
            // goto LABEL_48;
            // goto LABEL_174;
        }
        if (self == 0) {
            v167 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_305;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
        }
        if (iP.class == 0) {
            // goto LABEL_304;
        }
        if (self.a == 0) {
            // goto LABEL_304;
        }
        v439 = self.a;
        if (NativeSupport.hasException()) {
            // goto LABEL_182;
        }
        if (self == 0) {
            v167 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_305;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
        }
        if (self.b == 0) {
            // label LABEL_304:
            v283 = NativeSupport.exceptionOccurred();
            // goto LABEL_306;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_182:
            v162 = NativeSupport.exceptionOccurred();
            v169 = env;
            if (Pl.class == 0) {
                // goto LABEL_301;
            }
            if ((NativeSupport.raw(a1, v162, Pl.class)) == 0) {
                v171 = v162 instanceof Pl;
                // label LABEL_185:
                if (v171 == 0) {
                    // goto LABEL_417;
                }
                // label LABEL_356:
                // goto LABEL_357;
            }
            // goto LABEL_308;
        }
        if (self.b == 0) {
            v167 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_304;
            // label LABEL_305:
            v283 = NativeSupport.raw(a1);
            // label LABEL_306:
            v285 = env;
            if (Pl.class == 0) {
                // goto LABEL_415;
            }
            if ((NativeSupport.raw(a1, v283, Pl.class)) == 0) {
                v303 = v283 instanceof Pl;
                // label LABEL_355:
                if (v303 == 0) {
                    // goto LABEL_417;
                }
                // goto LABEL_356;
            }
            // label LABEL_308:
            if (((int)(NativeSupport.raw(34203, v438))) != 0) {
                // goto LABEL_309;
            }
            if (Object.class == 0) {
                // goto LABEL_325;
            }
            if (lookup == 0) {
                // goto LABEL_325;
            }
            v301 = Object.lookup();
            // goto LABEL_325;
            v155 = env;
            if (Class.class == 0) {
                // goto LABEL_352;
            }
            v305 = NativeSupport.raw(a1, 3, Class.class, 0);
            v155 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_352;
            }
            NativeSupport.raw(a1, v305, 0, MethodHandles.Lookup.class);
            v155 = env;
            if (String.class == 0) {
                // goto LABEL_352;
            }
            NativeSupport.raw(a1, v305, 1, String.class);
            v155 = env;
            if (MethodType.class == 0) {
                // goto LABEL_352;
            }
            NativeSupport.raw(a1, v305, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_325;
            }
            v312 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_325;
            }
            // goto LABEL_325;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_325;
            }
            v314 = env;
            if (self.findStatic == 0) {
                v302 = NativeSupport.raw(a1);
                // goto LABEL_353;
            }
            v433 = NativeSupport.raw(a1, aBxes);
            v301.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_325;
            }
            if (Pl.class == 0) {
                // label LABEL_461:
                v162 = NativeSupport.exceptionOccurred();
                // goto LABEL_416;
            }
            v320 = env;
            v321 = NativeSupport.raw(a1, 3, Class.class, 0, v433, v312, MethodHandles.Lookup.class, v438);
            v320 = env;
            NativeSupport.raw(a1, v321, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_351;
            }
            v326 = env;
            if (Long.TYPE == 0) {
                v339 = NativeSupport.raw(a1);
                // goto LABEL_473;
            }
            v328 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v321[1] = v328;
            v321[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_351;
            }
            v331 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_351;
            }
            v320 = env;
            v333 = NativeSupport.raw(a1, 3, Object.class, 0, v321);
            v333[0] = v301;
            v333[1] = "\u00c6";
            v333[2] = v331;
            v438 = InternalUtil.invokeMethodHandle();
            v438 = InternalUtil.spreadOf();
            v426 = NewGlobalRef(v438);
            v438 = sub_46EF4360ED20(a1, 34203, v426);
            // label LABEL_309:
            v155 = env;
            v288 = NativeSupport.raw(a1, 3, Object.class, 0, v35);
            v288[0] = v283;
            if (Long.class == 0) {
                // goto LABEL_325;
            }
            if (Long.class == 0) {
                // goto LABEL_325;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_325;
            }
            v294 = Long.valueOf();
            v288[1] = v294;
            if (NativeSupport.hasException()) {
                // goto LABEL_325;
            }
            v295 = Long.valueOf();
            v288[2] = v295;
            if (NativeSupport.hasException()) {
                // goto LABEL_325;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_325;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_325;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_325;
            }
            v299 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_325;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_325;
            }
            if (v299 != 0) {
                Throw();
                // goto LABEL_325;
            }
            // goto LABEL_463;
            // label LABEL_352:
            v302 = NativeSupport.raw(a1);
            // goto LABEL_353;
            // label LABEL_351:
            v339 = NativeSupport.exceptionOccurred();
            // label LABEL_473:
            if ((v339 instanceof Pl) == 0) {
                // goto LABEL_475;
            }
            // label LABEL_357:
            if (((int)(NativeSupport.raw(34209, v438))) == 0) {
                v355 = Object.lookup();
                return;
                v357 = new Class[3];
                v357[0] = MethodHandles.Lookup.class;
                v357[1] = String.class;
                v357[2] = MethodType.class;
                v364 = MethodType.methodType();
                return;
                v355.findStatic();
                return;
                v369 = new Class[3];
                v369[0] = Object.class;
                v369[1] = Long.TYPE;
                v369[2] = Long.TYPE;
                v378 = MethodType.methodType();
                v380 = new Object[3];
                v380[0] = v355;
                v380[1] = "\u00c6";
                v380[2] = v378;
                v438 = InternalUtil.invokeMethodHandle();
                v438 = InternalUtil.spreadOf();
                v386 = NewGlobalRef(v438);
                v438 = sub_46EF4360ED20(a1, 34209, v386);
            }
            v342 = new Object[3];
            v342[0] = v339;
            v347 = Long.valueOf();
            v342[1] = v347;
            v348 = Long.valueOf();
            v342[2] = v348;
            v352 = InternalUtil.invokeSpread();
            // goto LABEL_367;
            v339 = NativeSupport.raw(a1);
            // goto LABEL_473;
        }
        if (((int)v352) != ((int)(jni_558(a1)))) {
            // goto LABEL_173;
        }
        if (self == 0) {
            v158 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_465;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_420;
            }
        }
        if (iP.class == 0) {
            // goto LABEL_325;
        }
        if (self.b == 0) {
            // goto LABEL_325;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_420;
        }
        if (self == 0) {
            v158 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_465;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_420;
            }
        }
        if (self.a == 0) {
            // label LABEL_325:
            v302 = NativeSupport.exceptionOccurred();
            // label LABEL_353:
            v164 = env;
            if (Pl.class == 0) {
                // goto LABEL_373;
            }
            v303 = NativeSupport.raw(a1, v302, Pl.class);
            // goto LABEL_355;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_420;
        }
        if (Arrays.class == 0) {
            // goto LABEL_325;
        }
        if (Arrays.class == 0) {
            // goto LABEL_325;
        }
        v155 = env;
        if (Arrays.copyOf == 0) {
            // goto LABEL_352;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_420;
        }
        if (C0P[].class == 0) {
            // goto LABEL_325;
        }
        if ((NativeSupport.raw(a1, Arrays.class, Arrays.copyOf, stack) instanceof C0P[]) == 0) {
            // label LABEL_463:
            v158 = env;
            if (ClassCastException.class == 0) {
                // goto LABEL_465;
            }
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // goto LABEL_325;
        }
        if (self == 0) {
            v158 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_170;
            // label LABEL_420:
            v162 = NativeSupport.exceptionOccurred();
            v164 = env;
            if (Pl.class == 0) {
                // goto LABEL_373;
            }
            v171 = NativeSupport.raw(a1, v162, Pl.class);
            // goto LABEL_185;
            // label LABEL_465:
            v302 = NativeSupport.raw(a1);
            // goto LABEL_353;
        }
        // label LABEL_170:
        if (iP.class == 0) {
            // goto LABEL_325;
        }
        if (self.b == 0) {
            // goto LABEL_325;
        }
        self.b = NativeSupport.raw(a1, Arrays.class, Arrays.copyOf, stack);
        if (NativeSupport.hasException()) {
            // goto LABEL_420;
        }
        // label LABEL_173:
        if (self == 0) {
            // label LABEL_174:
            v161 = env;
            if (NullPointerException.class == 0) {
                v165 = NativeSupport.raw(a1);
                // goto LABEL_188;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_176;
            }
        }
        // label LABEL_48:
        v165 = NativeSupport.exceptionOccurred();
        // label LABEL_188:
        v164 = env;
        if (Pl.class == 0) {
            // goto LABEL_373;
        }
        if ((NativeSupport.raw(a1, v165, Pl.class)) == 0) {
            // goto LABEL_417;
        }
        // goto LABEL_190;
        v439 = NativeSupport.getField(self, v47);
        if (NativeSupport.hasException()) {
            // label LABEL_176:
            v162 = NativeSupport.exceptionOccurred();
            v164 = env;
            if (Pl.class == 0) {
                // goto LABEL_373;
            }
            if ((NativeSupport.raw(a1, v162, Pl.class)) == 0) {
                // goto LABEL_417;
            }
            // goto LABEL_190;
        }
        if (v45 == 0) {
            // goto LABEL_209;
            v279 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_410;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_209:
            if (iP.class == 0) {
                // goto LABEL_409;
            }
            if (self.a == 0) {
                // goto LABEL_409;
            }
            if (v439 != 0) {
                if ((((int)self.a) < v439.length) && (((int)self.a) >= 0)) {
                    if (v439[a] != 0) {
                        // goto LABEL_216;
                    }
                    // goto LABEL_427;
                    v411 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_448;
                    }
                    // label LABEL_427:
                    if (self.b == 0) {
                        // goto LABEL_448;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_448;
                    }
                    // goto LABEL_431;
                    v423 = env;
                    if (NullPointerException.class == 0) {
                        // label LABEL_484:
                        v412 = NativeSupport.raw(a1);
                        // label LABEL_449:
                        v164 = env;
                        if ((NativeSupport.raw(a1, v412, Pl.class)) == 0) {
                            // goto LABEL_417;
                        }
                        // goto LABEL_249;
                        // goto LABEL_373;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_431:
                    if (self.a == 0) {
                        // goto LABEL_448;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_448;
                    }
                    v404 = env;
                    if (C0P.class == 0) {
                        v412 = NativeSupport.raw(a1);
                        // goto LABEL_449;
                    }
                    v405 = NativeSupport.raw(a1, C0P.class);
                    if (v405 == 0) {
                        // goto LABEL_448;
                    }
                    if (C0P.class == 0) {
                        // goto LABEL_448;
                    }
                    if (C0P.class == 0) {
                        // goto LABEL_448;
                    }
                    if (self. >= init>) {
                        // goto LABEL_448;
                    }
                    if (v405 == 0) {
                        // goto LABEL_482;
                    }
                    super.<init>();
                    if (self.b != 0) {
                        self.b[(int)self.a] = v405;
                        // label LABEL_216:
                        if (self == 0) {
                        }
                        // goto LABEL_52;
                        // goto LABEL_448;
                    }
                    // label LABEL_482:
                    v423 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_448;
                    // goto LABEL_484;
                    // label LABEL_448:
                    v412 = NativeSupport.exceptionOccurred();
                    // goto LABEL_449;
                    // goto LABEL_207;
                    // goto LABEL_460;
                }
        }
            v279 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_409:
            v392 = NativeSupport.exceptionOccurred();
            // goto LABEL_411;
            // label LABEL_410:
            v392 = NativeSupport.raw(a1);
            // label LABEL_411:
            v285 = env;
            if ((NativeSupport.raw(a1, v392, Pl.class)) == 0) {
                if ((v392 instanceof Pl) == 0) {
                    // goto LABEL_417;
                }
                // goto LABEL_249;
            }
            // goto LABEL_190;
            // label LABEL_415:
            NativeSupport.raw(a1);
            // label LABEL_416:
            // goto LABEL_417;
            v162 = NativeSupport.exceptionOccurred();
            v169 = env;
            if ((NativeSupport.raw(a1, v162, Pl.class)) == 0) {
                if ((v162 instanceof Pl) == 0) {
                    // goto LABEL_417;
                }
                // label LABEL_249:
                // label LABEL_250:
                if (((int)(NativeSupport.raw(34211, v438))) == 0) {
                    v244 = Object.lookup();
                    return;
                    v246 = new Class[3];
                    v246[0] = MethodHandles.Lookup.class;
                    v246[1] = String.class;
                    v246[2] = MethodType.class;
                    v253 = MethodType.methodType();
                    return;
                    v244.findStatic();
                    return;
                    v258 = new Class[3];
                    v258[0] = Object.class;
                    v258[1] = Long.TYPE;
                    v258[2] = Long.TYPE;
                    v267 = MethodType.methodType();
                    v269 = new Object[3];
                    v269[0] = v244;
                    v269[1] = "\u00c6";
                    v269[2] = v267;
                    v438 = InternalUtil.invokeMethodHandle();
                    v438 = InternalUtil.spreadOf();
                    v275 = NewGlobalRef(v438);
                    v438 = sub_46EF4360ED20(a1, 34211, v275);
                }
                v232 = new Object[3];
                v232[0] = v162;
                v237 = Long.valueOf();
                v232[1] = v237;
                v238 = Long.valueOf();
                v232[2] = v238;
                v242 = InternalUtil.invokeSpread();
                // label LABEL_367:
                if (v242 != 0) {
                    Throw();
                    return;
                }
                // goto LABEL_369;
            }
            // label LABEL_190:
            if (((int)(NativeSupport.raw(34210, v438))) != 0) {
                // goto LABEL_191;
            }
            if (Object.class == 0) {
                // goto LABEL_207;
            }
            if (lookup == 0) {
                // goto LABEL_207;
            }
            v188 = Object.lookup();
            // goto LABEL_207;
            v174 = env;
            if (Class.class == 0) {
                // goto LABEL_246;
            }
            v195 = NativeSupport.raw(a1, 3, Class.class, 0);
            v174 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_246;
            }
            NativeSupport.raw(a1, v195, 0, MethodHandles.Lookup.class);
            v174 = env;
            if (String.class == 0) {
                // goto LABEL_246;
            }
            NativeSupport.raw(a1, v195, 1, String.class);
            v174 = env;
            if (MethodType.class == 0) {
                // goto LABEL_246;
            }
            NativeSupport.raw(a1, v195, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_207;
            }
            v202 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_207;
            }
            // goto LABEL_207;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_207;
            }
            v204 = env;
            if (self.findStatic == 0) {
                v189 = NativeSupport.raw(a1);
                // goto LABEL_247;
            }
            v430 = NativeSupport.raw(a1, aBxes);
            v188.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_207;
            }
            v210 = env;
            v211 = NativeSupport.raw(a1, 3, Class.class, 0, v430, v202, MethodHandles.Lookup.class, v438);
            v210 = env;
            NativeSupport.raw(a1, v211, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_245;
            }
            v216 = env;
            if (Long.TYPE == 0) {
                v229 = NativeSupport.raw(a1);
                // label LABEL_467:
                if ((v229 instanceof Pl) != 0) {
                    // goto LABEL_250;
                }
                // label LABEL_475:
                Throw(v229);
                return;
            }
            v218 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v211[1] = v218;
            v211[2] = Long.TYPE;
            // label LABEL_245:
            // goto LABEL_467;
            v210 = env;
            v223 = NativeSupport.raw(a1, 3, Object.class, 0, v211);
            v223[0] = v188;
            v223[1] = "\u00c6";
            v223[2] = v221;
            v438 = InternalUtil.invokeMethodHandle();
            v438 = InternalUtil.spreadOf();
            v425 = NewGlobalRef(v438);
            v438 = sub_46EF4360ED20(a1, 34210, v425);
            // label LABEL_191:
            v174 = env;
            v175 = NativeSupport.raw(a1, 3, Object.class, 0, v35);
            v175[0] = v229;
            v181 = Long.valueOf();
            v175[1] = v181;
            v182 = Long.valueOf();
            v175[2] = v182;
            v186 = InternalUtil.invokeSpread();
            if (v186 != 0) {
                Throw();
            } else {
                v411 = env;
                if (NullPointerException.class == 0) {
                    // label LABEL_460:
                    v189 = NativeSupport.raw(a1);
                    // label LABEL_247:
                    v164 = env;
                    if ((NativeSupport.raw(a1, v189, Pl.class)) != 0) {
                        // goto LABEL_249;
                    }
                    // label LABEL_417:
                    Throw(v189);
                    return;
                    // label LABEL_373:
                    NativeSupport.raw(a1);
                    // goto LABEL_417;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // label LABEL_207:
            v189 = NativeSupport.exceptionOccurred();
            // goto LABEL_247;
            // label LABEL_246:
            v189 = NativeSupport.raw(a1);
            // goto LABEL_247;
            // goto LABEL_245;
            v229 = NativeSupport.raw(a1);
            // goto LABEL_467;
            // goto LABEL_461;
            // label LABEL_301:
            NativeSupport.raw(a1);
            // goto LABEL_417;
        }
        // label LABEL_52:
        if (self == 0) {
        }
        ++LODWORD(v440[2]);
        v51 = (int)self;
        if (self == 0) {
            v51 = (int)self;
        }
        self.a = v51;
        if (v186 == 0) {
            // goto LABEL_422;
        }
        if ((((int)self) >= v186.length) || (((int)self) < 0)) {
            // label LABEL_424:
            return;
        }
        v439 = v186[self];
        return;
        v58 = Double.valueOf(v18);
        v18[0] = /*value unresolved*/ null;
        if (arg0[3] == 0) {
            // goto LABEL_422;
        }
        arg0[3][0] = /*value unresolved*/ null;
        if (arg0[2] == 0) {
            // goto LABEL_422;
        }
        arg0[2][0] = /*value unresolved*/ null;
        if (arg0[1] == 0) {
            // label LABEL_422:
            // goto LABEL_424;
        }
        arg0[1][0] = /*value unresolved*/ null;
        if (((int)(NativeSupport.raw(34212, v438))) == 0) {
            v66 = Object.lookup();
            return;
            v68 = new Class[3];
            v68[0] = MethodHandles.Lookup.class;
            v68[1] = String.class;
            v68[2] = MethodType.class;
            v75 = MethodType.methodType();
            return;
            v66.findStatic();
            v83 = new Class[4];
            v83[0] = Object.class;
            v83[1] = Object.class;
            v83[2] = Long.TYPE;
            v83[3] = Long.TYPE;
            v93 = MethodType.methodType();
            v95 = new Object[3];
            v95[0] = v66;
            v95[1] = "\u00e1";
            v95[2] = v93;
            v438 = InternalUtil.invokeMethodHandle();
            v438 = InternalUtil.spreadOf();
            v101 = NewGlobalRef(v438);
            v438 = sub_46EF4360ED20(a1, 34212, v101);
        }
        v103 = new Object[4];
        v103[0] = v439;
        v103[1] = arg0[1];
        v108 = Long.valueOf();
        v103[2] = v108;
        v109 = Long.valueOf();
        v103[3] = v109;
        InternalUtil.invokeSpread();
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    private static Pl a(Pl arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    private static int a(int arg0, long arg1) {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    private static int a(int arg0, long arg1, int arg2, int arg3, long arg4) {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    private static int a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    private static CallSite a(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    private static int a(long arg0, long arg1) {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    private static void a() {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef3b3cddd0  ((JJ)Ljava/lang/Class;)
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

        v53 = iP.a(arg0);
        v54 = v53;
        if (iP.h == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= iP.h.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((iP.h[0] == 0) || (v15 = iP.h[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((iP.h[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (iP.class == 0) {
            // goto LABEL_41;
        }
        if (iP.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (iP.i == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, iP.class, iP.i);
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
        if (iP.class == 0) {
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
        if (iP.class == 0) {
            // goto LABEL_41;
        }
        if (iP.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, iP.class, iP.h);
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

    private static Field a(Class arg0, String arg1, Class arg2) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3b3ce5b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (iP.class == 0) {
            // goto LABEL_4;
        }
        if (iP.a == 0) {
            // goto LABEL_4;
        }
        v30 = iP.a(arg0);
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
                if (iP.class == 0) {
                    // goto LABEL_4;
                }
                if (iP.b == 0) {
                    // goto LABEL_4;
                }
                v30 = iP.b(v30);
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

    // native EA: 0x46ef3b3ce990  ((JJ)Ljava/lang/reflect/Field;)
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

        if (iP.class == 0) {
            // goto LABEL_4;
        }
        if (iP.a == 0) {
            // goto LABEL_4;
        }
        v150 = iP.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (iP.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (iP.h == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= iP.h.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (iP.h[0] != 0) {
            v16 = iP.h[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (iP.i == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (iP.i == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < iP.i.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (iP.i[0] != 0) {
                        v150 = iP.i[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (iP.i[0] != 0) {
                            v150 = iP.i[0].substring(v151);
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
                            if (iP.class == 0) {
                                // goto LABEL_4;
                            }
                            if (iP.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = iP.b(v150);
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
                            if (iP.i[0] != 0) {
                                v150 = iP.i[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (iP.i[0] != 0) {
                                    v150 = iP.i[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (iP.i[0] != 0) {
                                        v150 = iP.i[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = iP.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (iP.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = iP.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (iP.h == 0) {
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
                                                if (iP.h == 0) {
                                                    // goto LABEL_182;
                                                }
                                                iP.h[(int)v151] = v124;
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
                                                        if (iP.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (iP.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = iP.b(v150);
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
                                            if (iP.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = iP.i[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(34213, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 34213, v94);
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
                                                if (((int)(NativeSupport.raw(34214, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 34214, v148);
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
                                            if (iP.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = iP.i[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = iP.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (iP.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (iP.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = iP.b(&0x98DD60B29160E);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = iP.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (iP.class == 0) {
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
        v108 = iP.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (iP.h[0] == 0) {
            // goto LABEL_182;
        }
        v150 = iP.h[0].getKey();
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

    private static Method a(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3b3d0970  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (iP.class == 0) {
            // goto LABEL_4;
        }
        if (iP.a == 0) {
            // goto LABEL_4;
        }
        v37 = iP.a(arg0);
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
                if (iP.class == 0) {
                    // goto LABEL_4;
                }
                if (iP.b == 0) {
                    // goto LABEL_4;
                }
                v37 = iP.b(v37);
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

    // native EA: 0x46ef3b3d0dd0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (iP.class == 0) {
            // goto LABEL_4;
        }
        if (iP.a == 0) {
            // goto LABEL_4;
        }
        v315 = iP.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (iP.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (iP.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= iP.h.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((iP.h[0] == 0) || (v16 = iP.h[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = iP.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (iP.h[0] != 0) {
                v315 = iP.h[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.i == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.i.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].substring(v316);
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
        if (iP.class == 0) {
            // goto LABEL_4;
        }
        if (iP.b == 0) {
            // goto LABEL_4;
        }
        v315 = iP.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.i[0].substring(v316);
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
                if (iP.class == 0) {
                    // goto LABEL_4;
                }
                if (iP.b == 0) {
                    // goto LABEL_4;
                }
                v315 = iP.b(v315);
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
        if (iP.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (iP.a == 0) {
                // goto LABEL_4;
            }
            v315 = iP.a(&AbstractMap.SimpleImmutableEntry.i[0]);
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
            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.i[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(34217, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 34217, v105);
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
            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.i[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = iP.b(&0x98DD60B29160E);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.i[0].getInterfaces();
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
                            if (iP.class == 0) {
                                // goto LABEL_4;
                            }
                            if (iP.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = iP.b(v315);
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
                        if (iP.h == 0) {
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
                        if (iP.h == 0) {
                            // goto LABEL_289;
                        }
                        iP.h[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(34219, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 34219, v172);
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
                        if (((int)(NativeSupport.raw(34222, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 34222, v197);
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
                        if (iP.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = iP.h[0].getName();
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
                        if (iP.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = iP.h[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.i[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.i[0][0];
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
                                if (((int)(NativeSupport.raw(34225, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 34225, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.i[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.i[0].toString();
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
                        if (iP.class == 0) {
                            // goto LABEL_4;
                        }
                        if (iP.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = iP.b(&0x98DD60B29160E);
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
            if (iP.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.h == 0) {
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
        if (Class.h == 0) {
            // goto LABEL_289;
        }
        Class.h[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    private static MethodHandle a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, long arg4, long arg5) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    private static Object a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, Object[] arg4) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3b3d42f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (iP.class == 0) {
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
        if (iP.class == 0) {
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
        if (((int)(NativeSupport.raw(34215, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 34215, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(34216, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 34216, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(34218, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 34218, v79);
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
            super.<init>(v86, iP.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3b3d54a0  (()V)
    // lift confidence: low
    private static void _57aeb72416c265bd99d965156fcc3a1d() {
            long v14;
            long v25;
            long v30;
            long v35;
            long v39;
            long v41;
            int v44;
            long v47;
            long v49;
            long v50;
            long v52;
            int v54;
            int v57;
            long v64;
            long v69;
            long v71;
            long v72;
            long v74;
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
            int v117;
            int v119;
            int v121;
            long v123;
            int v124;
            long v126;
            int v127;
            long v129;
            int v130;
            long v132;
            int v133;
            int v135;
            int v139;
            long v140;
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
            long v163;
            int v168;
            long v169;
            long v171;
            long v173;
            long v174;
            long v176;
            long v179;
            long v181;
            long v183;
            long v185;
            long v187;
            long v189;
            long v191;
            long v193;
            int v195;
            int v198;
            long v207;
            long v217;
            long v219;
            int v231;
            long v233;
            long v235;
            long v237;
            long v239;
            long v247;
            long v253;
            long v257;
            long v263;
            long v268;
            long v276;
            long v278;
            long v285;
            long v290;
            long v298;
            long v300;
            long v306;
            long v308;
            long v313;
            long v314;
            long v317;
            long v319;
            long v321;
            long v328;
            long v333;
            long v342;
            long v344;
            long v348;
            long v350;
            long v355;
            long v356;
            long v359;
            long v361;
            long v363;
            long v370;
            long v375;
            long v383;
            long v385;
            long v389;
            long v391;
            long v396;
            long v397;
            long v401;
            long v403;
            long v405;
            long v412;
            long v417;
            long v427;
            long v429;
            long v433;
            long v435;
            long v440;
            long v441;
            long v445;
            long v450;
            long v453;
            long v461;
            long v463;
            long v464;
            long v465;
            long v466;
            long v469;
            long v470;
            long v471;
            long v472;
            long v484;
            long v485;
            long v486;
            long v487;
            long v488;
            long v489;
            long v490;
            long v491;
            int v521;
            Object[] v522 = new Object[2];
            Object[] v524 = new Object[2];
            Object[] v526 = new Object[4];
            Object[] v528 = new Object[4];
            Object[] v529 = new Object[33];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v463 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v463 == 0) {
            // goto LABEL_437;
        }
        v463 = v463.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Ll == 0) {
            // goto LABEL_4;
        }
        v463 = odd.Ll(v463);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (iP.class == 0) {
            // goto LABEL_4;
        }
        if (iP.c == 0) {
            // goto LABEL_4;
        }
        iP.c = v463;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = iP.c ^ 0x21C15B62608C;
        v463 = (int)(((iP.c ^ 0x21C15B62608C) >> 32) >>> 32);
        v463 = 87;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v463 = new Object[(int)v463];
        if (v463 == 0) {
            // goto LABEL_4;
        }
        if (iP.h == 0) {
            // goto LABEL_4;
        }
        iP.h = v463;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v463 = 87;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v463 = new String[(int)v463];
        if (v463 == 0) {
            // goto LABEL_4;
        }
        if (iP.i == 0) {
            // goto LABEL_4;
        }
        iP.i = v463;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (iP.a == 0) {
            // goto LABEL_4;
        }
        iP.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v25 = new HashMap();
        if (v25 == 0) {
            // goto LABEL_4;
        }
        v465.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v25 == 0) {
            // goto LABEL_437;
        }
        super.<init>(v465);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (iP.class == 0) {
            // goto LABEL_4;
        }
        if (iP.g == 0) {
            // goto LABEL_4;
        }
        iP.g = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(34223, v491))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v47 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v491 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v491);
            v30 = sub_46EF4360ED20(a1, 34223, v49);
        }
        v463 = Cipher.getInstance(v30);
        v464 = (int)(((int)(v463 >>> 32)) >>> 32);
        v464 = 2;
        if (((int)(NativeSupport.raw(34224, v490))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v490 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v490);
            v35 = sub_46EF4360ED20(a1, 34224, v52);
        }
        v465.m256i_i64[0] = v35;
        v465.m256i_i64[0] = SecretKeyFactory.getInstance(v465);
        v465.m256i_i32[2] = 8;
        v39 = new byte[8];
        v465.m256i_i64[1] = v39;
        if (v39 != 0) {
            v465.m256i_i64[2] = v39;
            v465.m256i_i32[6] = 0;
            v41 = HIBYTE(iP.c);
            v466 = (int)(((int)(v41 >>> 32)) >>> 32);
            v466 = (byte)v41;
            if ((v465.m256i_i32[6] >= v39.length) || (v465.m256i_i32[6] < 0)) {
                // label LABEL_221:
                // goto LABEL_438;
            }
            NativeSupport.setByteArrayRegion(v39, v465.m256i_u32[6], 1, v466);
            while (1) {
                v465.m256i_i64[2] = v465.m256i_i64[1];
                v465.m256i_i32[6] = 1;
                v466 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v465.m256i_i64[1] == 0) {
                    break;
                }
                v57 = v465.m256i_i64[1].length;
                if ((v465.m256i_i32[6] >= v57) || (v465.m256i_i32[6] < 0)) {
                    // goto LABEL_221;
                }
                NativeSupport.setByteArrayRegion(v465.m256i_i64[1], v465.m256i_u32[6], 1, v466);
                if (0 < 0xFF) {
                    v54 = 0 + 1;
                } else {
                    v521 = *v465.m256i_i8;
                    *v465.m256i_i8 = v521;
                }
                v465.m256i_i32[4] = ++v44;
                v465.m256i_i32[6] = 8;
                if (8 == 64) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v465.m256i_i64[2] = new DESKeySpec();
                    if (v465.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v465.m256i_u64[2]) = *(v465.m256i_u64[1]);
                    v465.m256i_i64[1] = v465.m256i_i64[3];
                    v465.m256i_i64[2] = v465.m256i_i64[3];
                    v465.m256i_i64[3] = v465.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v465.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v465.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if (v465.m256i_i64[0] == 0) {
                        break;
                    }
                    v465.m256i_i64[0] = v465.m256i_i64[0].generateSecret(v465.m256i_u64[1]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v64 = new IvParameterSpec();
                    v465.m256i_i64[1] = v64;
                    if (v64 == 0) {
                        // goto LABEL_4;
                    }
                    v465.m256i_i64[2] = v64;
                    v465.m256i_i32[6] = 8;
                    v465.m256i_i64[3] = new byte[8];
                    if (v465.m256i_i64[3] == 0) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v465.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v465.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.init == 0) {
                        // goto LABEL_4;
                    }
                    if (v463 == 0) {
                        break;
                    }
                    v463.init(v464);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v463 = 14;
                    v69 = new long[14];
                    if (v69 == 0) {
                        // goto LABEL_4;
                    }
                    v463 = 0;
                    if (((int)(NativeSupport.raw(34227, v489))) != 0) {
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
                        v72 = NativeSupport.newString(stack);
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v489 = v72.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v74 = NewGlobalRef(v489);
                        v71 = sub_46EF4360ED20(a1, 34227, v74);
                    }
                    v463 = sub_46EF4360F510(a1, v71);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v464 = 0;
                    v465.m256i_i32[0] = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    // label LABEL_95:
                    v470 = v463;
                    v472 = 8;
                    if (self.substring == 0) {
                        // goto LABEL_4;
                    }
                    if (v71 == 0) {
                        break;
                    }
                    v463 = v71.substring(v464);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(34231, v488))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v84 = NativeSupport.newString(stack);
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v488 = v84.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v86 = NewGlobalRef(v488);
                        v83 = sub_46EF4360ED20(a1, 34231, v86);
                    }
                    if (self.getBytes == 0) {
                        // goto LABEL_4;
                    }
                    if (v463 != 0) {
                        v463 = v463.getBytes(v83);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v464 = 0;
                        v465.m256i_i64[0] = v463;
                        v465.m256i_i32[2] = 0;
                        if (v463 != 0) {
                            if ((v465.m256i_i32[2] < v463.length) && (v465.m256i_i32[2] >= 0)) {
                                v90 = GetPrimitiveArrayCritical(v463, 0);
                                v465.m256i_i32[0] = *(v90 + v465.m256i_i32[2]);
                                ReleasePrimitiveArrayCritical(v463, v90, 2);
                                v465.m256i_i64[0] = ((long)v465.m256i_u32[0]) << 56;
                                v465.m256i_i64[1] = v463;
                                v465.m256i_i32[4] = 1;
                                if ((v465.m256i_i32[4] < v463.length) && (v465.m256i_i32[4] >= 0)) {
                                    v92 = GetPrimitiveArrayCritical(v463, 0);
                                    v465.m256i_i32[2] = *(v92 + v465.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v463, v92, 2);
                                    v465.m256i_i64[2] = 2;
                                    v465.m256i_i64[0] = ((long)v465.m256i_u8[8]) << 48;
                                    v465.m256i_i64[1] = v463;
                                    if ((v465.m256i_i32[4] < v463.length) && (v465.m256i_i32[4] >= 0)) {
                                        v94 = GetPrimitiveArrayCritical(v463, 0);
                                        v465.m256i_i32[2] = *(v94 + v465.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v463, v94, 2);
                                        v465.m256i_i64[2] = 3;
                                        v465.m256i_i64[0] = ((long)v465.m256i_u8[8]) << 40;
                                        v465.m256i_i64[1] = v463;
                                        if ((v465.m256i_i32[4] < v463.length) && (v465.m256i_i32[4] >= 0)) {
                                            v96 = GetPrimitiveArrayCritical(v463, 0);
                                            v465.m256i_i32[2] = *(v96 + v465.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v463, v96, 2);
                                            v465.m256i_i64[2] = 4;
                                            v465.m256i_i64[0] = ((long)v465.m256i_u8[8]) << 32;
                                            v465.m256i_i64[1] = v463;
                                            if ((v465.m256i_i32[4] < v463.length) && (v465.m256i_i32[4] >= 0)) {
                                                v98 = GetPrimitiveArrayCritical(v463, 0);
                                                v465.m256i_i32[2] = *(v98 + v465.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v463, v98, 2);
                                                v465.m256i_i64[2] = 5;
                                                v465.m256i_i64[0] = (int)(v465.m256i_i32[2] << 24);
                                                v465.m256i_i64[1] = v463;
                                                if ((v465.m256i_i32[4] < v463.length) && (v465.m256i_i32[4] >= 0)) {
                                                    v100 = GetPrimitiveArrayCritical(v463, 0);
                                                    v465.m256i_i32[2] = *(v100 + v465.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v463, v100, 2);
                                                    v465.m256i_i64[2] = 6;
                                                    v465.m256i_i64[0] = v465.m256i_u8[8] << 16;
                                                    v465.m256i_i64[1] = v463;
                                                    if ((v465.m256i_i32[4] < v463.length) && (v465.m256i_i32[4] >= 0)) {
                                                        v102 = GetPrimitiveArrayCritical(v463, 0);
                                                        v465.m256i_i32[2] = *(v102 + v465.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v463, v102, 2);
                                                        v465.m256i_i64[2] = 7;
                                                        v465.m256i_i64[0] = (int)(v465.m256i_i16[4] << 8);
                                                        v465.m256i_i64[1] = v463;
                                                        if ((v465.m256i_i32[4] < v463.length) && (v465.m256i_i32[4] >= 0)) {
                                                            v104 = GetPrimitiveArrayCritical(v463, 0);
                                                            v465.m256i_i32[2] = *(v104 + v465.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v463, v104, 2);
                                                            v465.m256i_i64[0] = v465.m256i_u8[8];
                                                            v465.m256i_i64[1] = 0xFFFFFFFF;
                                                            *(v465.m256i_u64[1]) = *v465.m256i_i8;
                                                            v465.m256i_i64[0] = v465.m256i_i64[2];
                                                            v465.m256i_i32[2] = 8;
                                                            v106 = new byte[8];
                                                            v465.m256i_i64[1] = v106;
                                                            if (v106 == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v107 = 0 + 1;
                                                            while (1) {
                                                                v471 = v472;
                                                                v470 = v470;
                                                                v485 = v107;
                                                                v465.m256i_i64[2] = v106;
                                                                v465.m256i_i32[6] = 0;
                                                                v466 = (int)(SHIBYTE(v465.m256i_u64[1]));
                                                                v117 = jni_558(a1);
                                                                if (v465.m256i_i32[6] >= v117) {
                                                                    break;
                                                                }
                                                                if (v465.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v106, v465.m256i_u32[6], 1, v466);
                                                                v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                v465.m256i_i32[6] = 1;
                                                                v466 = (int)(SBYTE6(v465.m256i_u64[1]));
                                                                v119 = v465.m256i_i64[1].length;
                                                                if (v465.m256i_i32[6] >= v119) {
                                                                    break;
                                                                }
                                                                if (v465.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v465.m256i_i64[1], v465.m256i_u32[6], 1, v466);
                                                                v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                v465.m256i_i32[6] = 2;
                                                                v466 = (int)(SBYTE5(v465.m256i_u64[1]));
                                                                v121 = v465.m256i_i64[1].length;
                                                                if (v465.m256i_i32[6] >= v121) {
                                                                    break;
                                                                }
                                                                if (v465.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v465.m256i_i64[1], v465.m256i_u32[6], 1, v466);
                                                                v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                v465.m256i_i32[6] = 3;
                                                                v123 = (int)(v465.m256i_u64[1] >>> 32);
                                                                v123 = SBYTE4(v465.m256i_u64[1]);
                                                                v124 = v465.m256i_i64[1].length;
                                                                if (v465.m256i_i32[6] >= v124) {
                                                                    break;
                                                                }
                                                                if (v465.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v465.m256i_i64[1], v465.m256i_u32[6], 1, v123);
                                                                v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                v465.m256i_i32[6] = 4;
                                                                v126 = v465.m256i_u64[1] >> 24;
                                                                v126 = SBYTE3(v465.m256i_u64[1]);
                                                                v127 = v465.m256i_i64[1].length;
                                                                if (v465.m256i_i32[6] >= v127) {
                                                                    break;
                                                                }
                                                                if (v465.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v465.m256i_i64[1], v465.m256i_u32[6], 1, v126);
                                                                v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                v465.m256i_i32[6] = 5;
                                                                v129 = v465.m256i_u64[1] >> 16;
                                                                v129 = SBYTE2(v465.m256i_u64[1]);
                                                                v130 = v465.m256i_i64[1].length;
                                                                if (v465.m256i_i32[6] >= v130) {
                                                                    break;
                                                                }
                                                                if (v465.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v465.m256i_i64[1], v465.m256i_u32[6], 1, v129);
                                                                v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                v465.m256i_i32[6] = 6;
                                                                v132 = v465.m256i_u64[1] >> 8;
                                                                v132 = SBYTE1(v465.m256i_u64[1]);
                                                                v133 = v465.m256i_i64[1].length;
                                                                if (v465.m256i_i32[6] >= v133) {
                                                                    break;
                                                                }
                                                                if (v465.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v465.m256i_i64[1], v465.m256i_u32[6], 1, v132);
                                                                v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                v465.m256i_i32[6] = 7;
                                                                v466 = (int)(((int)(v465.m256i_u64[1] >>> 32)) >>> 32);
                                                                v466 = (byte)v465.m256i_u64[1];
                                                                v135 = v465.m256i_i64[1].length;
                                                                if ((v465.m256i_i32[6] >= v135) || (v465.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v465.m256i_i64[1], v465.m256i_u32[6], 1, v466);
                                                                v465.m256i_i64[1] = v463;
                                                                v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                if (Cipher.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.doFinal == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v465.m256i_i64[1] == 0) {
                                                                    // goto LABEL_437;
                                                                }
                                                                v465.m256i_i64[1] = v465.m256i_i64[1].doFinal(v465.m256i_u64[2]);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v465.m256i_i32[4] = 0;
                                                                if (v465.m256i_i64[1] == 0) {
                                                                    // goto LABEL_437;
                                                                }
                                                                v139 = v465.m256i_i64[1].length;
                                                                if (v465.m256i_i32[4] >= v139) {
                                                                    break;
                                                                }
                                                                if (v465.m256i_i32[4] < 0) {
                                                                    break;
                                                                }
                                                                v140 = GetPrimitiveArrayCritical(v465.m256i_i64[1], 0);
                                                                v465.m256i_i32[2] = *(v140 + v465.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v465.m256i_i64[1], v140, 2);
                                                                v465.m256i_i64[1] = ((long)v465.m256i_u32[2]) << 56;
                                                                v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                v465.m256i_i32[6] = 1;
                                                                v141 = v465.m256i_i64[1].length;
                                                                if (v465.m256i_i32[6] >= v141) {
                                                                    break;
                                                                }
                                                                if (v465.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v142 = GetPrimitiveArrayCritical(v465.m256i_i64[1], 0);
                                                                v465.m256i_i32[4] = *(v142 + v465.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v465.m256i_i64[1], v142, 2);
                                                                v465.m256i_i64[3] = 2;
                                                                v465.m256i_i64[1] = ((long)v465.m256i_u8[16]) << 48;
                                                                v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                v143 = v465.m256i_i64[1].length;
                                                                if (v465.m256i_i32[6] >= v143) {
                                                                    break;
                                                                }
                                                                if (v465.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v144 = GetPrimitiveArrayCritical(v465.m256i_i64[1], 0);
                                                                v465.m256i_i32[4] = *(v144 + v465.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v465.m256i_i64[1], v144, 2);
                                                                v465.m256i_i64[3] = 3;
                                                                v465.m256i_i64[1] = ((long)v465.m256i_u8[16]) << 40;
                                                                v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                v145 = v465.m256i_i64[1].length;
                                                                if (v465.m256i_i32[6] >= v145) {
                                                                    break;
                                                                }
                                                                if (v465.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v146 = GetPrimitiveArrayCritical(v465.m256i_i64[1], 0);
                                                                v465.m256i_i32[4] = *(v146 + v465.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v465.m256i_i64[1], v146, 2);
                                                                v465.m256i_i64[3] = 4;
                                                                v465.m256i_i64[1] = ((long)v465.m256i_u8[16]) << 32;
                                                                v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                v147 = v465.m256i_i64[1].length;
                                                                if (v465.m256i_i32[6] >= v147) {
                                                                    break;
                                                                }
                                                                if (v465.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v148 = GetPrimitiveArrayCritical(v465.m256i_i64[1], 0);
                                                                v465.m256i_i32[4] = *(v148 + v465.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v465.m256i_i64[1], v148, 2);
                                                                v465.m256i_i64[3] = 5;
                                                                v465.m256i_i64[1] = (int)(v465.m256i_i32[4] << 24);
                                                                v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                v149 = v465.m256i_i64[1].length;
                                                                if (v465.m256i_i32[6] >= v149) {
                                                                    break;
                                                                }
                                                                if (v465.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v150 = GetPrimitiveArrayCritical(v465.m256i_i64[1], 0);
                                                                v465.m256i_i32[4] = *(v150 + v465.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v465.m256i_i64[1], v150, 2);
                                                                v465.m256i_i64[3] = 6;
                                                                v465.m256i_i64[1] = v465.m256i_u8[16] << 16;
                                                                v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                v151 = v465.m256i_i64[1].length;
                                                                if (v465.m256i_i32[6] >= v151) {
                                                                    break;
                                                                }
                                                                if (v465.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v152 = GetPrimitiveArrayCritical(v465.m256i_i64[1], 0);
                                                                v465.m256i_i32[4] = *(v152 + v465.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v465.m256i_i64[1], v152, 2);
                                                                v465.m256i_i64[3] = 7;
                                                                v465.m256i_i64[1] = (int)(v465.m256i_i16[8] << 8);
                                                                v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                v153 = v465.m256i_i64[1].length;
                                                                if ((v465.m256i_i32[6] >= v153) || (v465.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                v154 = GetPrimitiveArrayCritical(v465.m256i_i64[1], 0);
                                                                v465.m256i_i32[4] = *(v154 + v465.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v465.m256i_i64[1], v154, 2);
                                                                v465.m256i_i64[3] = 255;
                                                                v465.m256i_i64[1] = v465.m256i_u8[16];
                                                                *(v465.m256i_u64[1]) = *v465.m256i_i8;
                                                                v465.m256i_i64[0] = v465.m256i_i64[2];
                                                                if (0 >= 0xFF) {
                                                                } else {
                                                                    v155 = 0 + 1;
                                                                }
                                                                v484 = v155;
                                                                if (v465.m256i_i32[2] != 0) {
                                                                    if (v69 == 0) {
                                                                        // goto LABEL_437;
                                                                    }
                                                                    if ((((int)v464) >= v69.length) || (((int)v464) < 0)) {
                                                                        // goto LABEL_221;
                                                                    }
                                                                    SetLongArrayRegion(v69, (int)v464, 1, v465.m256i_i64[0]);
                                                                    v463 = v471;
                                                                    v464 = v470;
                                                                    if (((int)v471) < ((int)v470)) {
                                                                        if (((int)v484) == 255) {
                                                                        } else {
                                                                            v195 = v484 + 1;
                                                                        }
                                                                        v464 = v471;
                                                                        v198 = v471 + 8;
                                                                        v465.m256i_i32[0] = v471 + 8;
                                                                        // goto LABEL_95;
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)(NativeSupport.raw(34235, v487))) != 0) {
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
                                                                        v487 = v169.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v171 = NewGlobalRef(v487);
                                                                        v163 = sub_46EF4360ED20(a1, 34235, v171);
                                                                    }
                                                                    v463 = sub_46EF4360F510(a1, v163);
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                } else {
                                                                    if (v463 == 0) {
                                                                        // goto LABEL_437;
                                                                    }
                                                                    if ((((int)v163) >= v463.length) || (((int)v163) < 0)) {
                                                                        // goto LABEL_221;
                                                                    }
                                                                    SetLongArrayRegion(v69, (int)v163, 1, v465.m256i_i64[0]);
                                                                    v463 = v471;
                                                                    v464 = v470;
                                                                    if (((int)v471) >= ((int)v470)) {
                                                                        iP.e = v69;
                                                                        v207 = new ConcurrentHashMap();
                                                                        if (v207 != 0) {
                                                                            if (v207 == 0) {
                                                                                // goto LABEL_437;
                                                                            }
                                                                            super.<init>();
                                                                            iP.f = v207;
                                                                            if (((int)(NativeSupport.raw(34248, v469))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v472 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Double.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Double.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v217 = env;
                                                                                NativeSupport.raw(a1, Double.class);
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v219 = new Class[1];
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v219[0] = Object.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v484 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (C0P.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandleNatives.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v231 = ((long)(new Class[0])) >> 32;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v450 = (int)(v231 >>> 32);
                                                                                v233 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                v461 = &aBxes[3];
                                                                                v450 = 5;
                                                                                v485 = MethodHandleNatives.linkMethodHandleConstant();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v235 = new Class[1];
                                                                                v235[0] = C0P.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v237 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v239 = new Class[6];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v239[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v239[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v239[2] = MethodType.class;
                                                                                v239[3] = MethodType.class;
                                                                                if (MethodHandle.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v239[4] = MethodHandle.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v239[5] = MethodType.class;
                                                                                v247 = MethodType.methodType();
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
                                                                                v472.findStatic();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v453 = new Class[0];
                                                                                v253 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v257 = new Object[6];
                                                                                v257[0] = v472;
                                                                                v257[1] = "applyAsDouble";
                                                                                v257[2] = v253;
                                                                                v257[3] = v484;
                                                                                v257[4] = v485;
                                                                                v257[5] = v237;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v469 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v469 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v263 = NewGlobalRef(v469);
                                                                                v469 = sub_46EF4360ED20(a1, 34248, v263);
                                                                            }
                                                                            new Object[0];
                                                                            v268 = InternalUtil.invokeSpread();
                                                                            v463 = Comparator.comparingDouble(v268);
                                                                            iP.d = v463;
                                                                            if (((int)(NativeSupport.raw(34252, v469))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v276 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v278 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v278[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v278[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v278[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v285 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v470 = v276.findStatic();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v290 = new Class[2];
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v290[0] = Long.TYPE;
                                                                                v290[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v298 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v300 = new Object[3];
                                                                                v300[0] = v276;
                                                                                v300[1] = "\u00c6";
                                                                                v300[2] = v298;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v469 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v469 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v306 = NewGlobalRef(v469);
                                                                                v469 = sub_46EF4360ED20(a1, 34252, v306);
                                                                            }
                                                                            v308 = new Object[2];
                                                                            v313 = Long.valueOf();
                                                                            v308[0] = v313;
                                                                            v314 = Long.valueOf();
                                                                            v308[1] = v314;
                                                                            v317 = InternalUtil.invokeSpread();
                                                                            v465.m256i_i64[0] = v14;
                                                                            if (((int)(NativeSupport.raw(34254, v469))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v319 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v321 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v321[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v321[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v321[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v328 = MethodType.methodType();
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
                                                                                v471 = v319.findStatic();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v333 = new Class[3];
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v333[0] = Object.class;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v333[1] = Long.TYPE;
                                                                                v333[2] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v342 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v344 = new Object[3];
                                                                                v344[0] = v319;
                                                                                v344[1] = "\u00e1";
                                                                                v344[2] = v342;
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v469 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v469 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v348 = NewGlobalRef(v469);
                                                                                v469 = sub_46EF4360ED20(a1, 34254, v348);
                                                                            }
                                                                            v350 = new Object[3];
                                                                            v350[0] = v317;
                                                                            v355 = Long.valueOf();
                                                                            v350[1] = v355;
                                                                            v356 = Long.valueOf();
                                                                            v350[2] = v356;
                                                                            v359 = InternalUtil.invokeSpread();
                                                                            v465.m256i_i64[0] = v14;
                                                                            if (((int)(NativeSupport.raw(34257, v469))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v361 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v363 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v363[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v363[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v363[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v370 = MethodType.methodType();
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
                                                                                v471 = v361.findStatic();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v375 = new Class[2];
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v375[0] = Long.TYPE;
                                                                                v375[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v383 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v385 = new Object[3];
                                                                                v385[0] = v361;
                                                                                v385[1] = "\u00c9";
                                                                                v385[2] = v383;
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v469 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v469 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v389 = NewGlobalRef(v469);
                                                                                v469 = sub_46EF4360ED20(a1, 34257, v389);
                                                                            }
                                                                            v391 = new Object[2];
                                                                            v396 = Long.valueOf();
                                                                            v391[0] = v396;
                                                                            v397 = Long.valueOf();
                                                                            v391[1] = v397;
                                                                            v401 = InternalUtil.invokeSpread();
                                                                            v465.m256i_i64[0] = 0x357D4CE417FF31F;
                                                                            v465.m256i_i64[1] = v14;
                                                                            if (((int)(NativeSupport.raw(34258, v469))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v403 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v405 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v405[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v405[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v405[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v412 = MethodType.methodType();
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
                                                                                v470 = v403.findStatic();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v417 = new Class[4];
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v417[0] = Object.class;
                                                                                v417[1] = Object.class;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v417[2] = Long.TYPE;
                                                                                v417[3] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v427 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v429 = new Object[3];
                                                                                v429[0] = v403;
                                                                                v429[1] = "\u00e1";
                                                                                v429[2] = v427;
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v469 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v469 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v433 = NewGlobalRef(v469);
                                                                                v469 = sub_46EF4360ED20(a1, 34258, v433);
                                                                            }
                                                                            v435 = new Object[4];
                                                                            v435[0] = v359;
                                                                            v435[1] = v401;
                                                                            v440 = Long.valueOf();
                                                                            v435[2] = v440;
                                                                            v441 = Long.valueOf();
                                                                            v435[3] = v441;
                                                                            v445 = InternalUtil.invokeSpread();
                                                                            iP.x = v445;
                                                                        }
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)v484) == 255) {
                                                                    } else {
                                                                        v168 = v484 + 1;
                                                                    }
                                                                }
                                                                v472 = v168;
                                                                v470 = v470;
                                                                v464 = v471;
                                                                v114 = v471 + 8;
                                                                v465.m256i_i32[0] = v471 + 8;
                                                                if (String.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.substring == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v71 == 0) {
                                                                    // goto LABEL_437;
                                                                }
                                                                v463 = v71.substring(v464);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(34240, v486))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v174 = NativeSupport.newString(stack);
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v486 = v174.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v176 = NewGlobalRef(v486);
                                                                    v173 = sub_46EF4360ED20(a1, 34240, v176);
                                                                }
                                                                if (self.getBytes == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v463 == 0) {
                                                                    // goto LABEL_437;
                                                                }
                                                                v463 = v463.getBytes(v173);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v464 = v485;
                                                                v465.m256i_i64[0] = v463;
                                                                v465.m256i_i32[2] = 0;
                                                                if (v463 == 0) {
                                                                    // goto LABEL_437;
                                                                }
                                                                if (v465.m256i_i32[2] >= v463.length) {
                                                                    // goto LABEL_221;
                                                                }
                                                                if (v465.m256i_i32[2] < 0) {
                                                                    // goto LABEL_221;
                                                                }
                                                                v179 = GetPrimitiveArrayCritical(v463, 0);
                                                                v465.m256i_i32[0] = *(v179 + v465.m256i_i32[2]);
                                                                ReleasePrimitiveArrayCritical(v463, v179, 2);
                                                                v465.m256i_i64[0] = ((long)v465.m256i_u32[0]) << 56;
                                                                v465.m256i_i64[1] = v463;
                                                                v465.m256i_i32[4] = 1;
                                                                if (v465.m256i_i32[4] >= v463.length) {
                                                                    // goto LABEL_221;
                                                                }
                                                                if (v465.m256i_i32[4] < 0) {
                                                                    // goto LABEL_221;
                                                                }
                                                                v181 = GetPrimitiveArrayCritical(v463, 0);
                                                                v465.m256i_i32[2] = *(v181 + v465.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v463, v181, 2);
                                                                v465.m256i_i64[2] = 2;
                                                                v465.m256i_i64[0] = ((long)v465.m256i_u8[8]) << 48;
                                                                v465.m256i_i64[1] = v463;
                                                                if (v465.m256i_i32[4] >= v463.length) {
                                                                    // goto LABEL_221;
                                                                }
                                                                if (v465.m256i_i32[4] < 0) {
                                                                    // goto LABEL_221;
                                                                }
                                                                v183 = GetPrimitiveArrayCritical(v463, 0);
                                                                v465.m256i_i32[2] = *(v183 + v465.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v463, v183, 2);
                                                                v465.m256i_i64[2] = 3;
                                                                v465.m256i_i64[0] = ((long)v465.m256i_u8[8]) << 40;
                                                                v465.m256i_i64[1] = v463;
                                                                if (v465.m256i_i32[4] >= v463.length) {
                                                                    // goto LABEL_221;
                                                                }
                                                                if (v465.m256i_i32[4] < 0) {
                                                                    // goto LABEL_221;
                                                                }
                                                                v185 = GetPrimitiveArrayCritical(v463, 0);
                                                                v465.m256i_i32[2] = *(v185 + v465.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v463, v185, 2);
                                                                v465.m256i_i64[2] = 4;
                                                                v465.m256i_i64[0] = ((long)v465.m256i_u8[8]) << 32;
                                                                v465.m256i_i64[1] = v463;
                                                                if (v465.m256i_i32[4] >= v463.length) {
                                                                    // goto LABEL_221;
                                                                }
                                                                if (v465.m256i_i32[4] < 0) {
                                                                    // goto LABEL_221;
                                                                }
                                                                v187 = GetPrimitiveArrayCritical(v463, 0);
                                                                v465.m256i_i32[2] = *(v187 + v465.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v463, v187, 2);
                                                                v465.m256i_i64[2] = 5;
                                                                v465.m256i_i64[0] = (int)(v465.m256i_i32[2] << 24);
                                                                v465.m256i_i64[1] = v463;
                                                                if (v465.m256i_i32[4] >= v463.length) {
                                                                    // goto LABEL_221;
                                                                }
                                                                if (v465.m256i_i32[4] < 0) {
                                                                    // goto LABEL_221;
                                                                }
                                                                v189 = GetPrimitiveArrayCritical(v463, 0);
                                                                v465.m256i_i32[2] = *(v189 + v465.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v463, v189, 2);
                                                                v465.m256i_i64[2] = 6;
                                                                v465.m256i_i64[0] = v465.m256i_u8[8] << 16;
                                                                v465.m256i_i64[1] = v463;
                                                                if (v465.m256i_i32[4] >= v463.length) {
                                                                    // goto LABEL_221;
                                                                }
                                                                if (v465.m256i_i32[4] < 0) {
                                                                    // goto LABEL_221;
                                                                }
                                                                v191 = GetPrimitiveArrayCritical(v463, 0);
                                                                v465.m256i_i32[2] = *(v191 + v465.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v463, v191, 2);
                                                                v465.m256i_i64[2] = 7;
                                                                v465.m256i_i64[0] = (int)(v465.m256i_i16[4] << 8);
                                                                v465.m256i_i64[1] = v463;
                                                                if ((v465.m256i_i32[4] >= v463.length) || (v465.m256i_i32[4] < 0)) {
                                                                    // goto LABEL_221;
                                                                }
                                                                v193 = GetPrimitiveArrayCritical(v463, 0);
                                                                v465.m256i_i32[2] = *(v193 + v465.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v463, v193, 2);
                                                                *v465.m256i_i8 = v465.m256i_u8[8] | ((int)v465.m256i_u64[0]);
                                                                *(v465.m256i_u64[1]) = *v465.m256i_i8;
                                                                v465.m256i_i64[0] = v465.m256i_i64[2];
                                                                v465.m256i_i32[2] = 8;
                                                                v465.m256i_i64[1] = new byte[8];
                                                                v107 = v485 + 1;
                                                                if (v465.m256i_i64[1] == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            // goto LABEL_221;
                        }
                    }
                    break;
                }
            }
            // label LABEL_437:
            // label LABEL_438:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
