package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Sm
public class Sm extends Enum {

    public static Sm m; // La/Sm;
    public static Sm a; // La/Sm;
    public static Sm n; // La/Sm;
    public static Sm A; // La/Sm;
    public static Sm U; // La/Sm;
    public static Sm G; // La/Sm;
    public static Sm N; // La/Sm;
    public static Sm o; // La/Sm;
    public static Sm d; // La/Sm;
    public static Sm t; // La/Sm;
    public static Sm z; // La/Sm;
    public static Sm l; // La/Sm;
    public static Sm F; // La/Sm;
    public static Sm c; // La/Sm;
    private static Set W; // Ljava/util/Set;
    private static Set Z; // Ljava/util/Set;
    private static Set P; // Ljava/util/Set;
    private static Set D; // Ljava/util/Set;
    private double j; // D
    private CFr Q; // La/CFr;
    private String M; // Ljava/lang/String;
    private int L; // I
    private Set q; // Ljava/util/Set;
    private static Sm[] f; // [La/Sm;
    private static long b; // J
    private static long[] e; // [J
    private static ConcurrentMap g; // Ljava/util/concurrent/ConcurrentMap;
    private static Map h; // Ljava/util/Map;
    private static Object[] i; // [Ljava/lang/Object;
    private static String[] k; // [Ljava/lang/String;

    // native EA: 0x46ef40111e50  (()[La/Sm;)
    // lift confidence: medium
    public static Sm[] values() {
            long v7;

        if (Sm.f == 0) {
            // label LABEL_12:
            return null;
        }
        v7 = Sm.f.clone();
        // goto LABEL_12;
    }

    // native EA: 0x46ef40112010  ((Ljava/lang/String;)La/Sm;)
    // lift confidence: high
    public static Sm valueOf(String arg0) {
        if ((Sm.class != 0) && ((Enum.valueOf(Sm.class, arg0) instanceof Sm) == 0)) {
        }
            return null;
    }

    public Sm(String arg0, int arg1, double arg2, CFr arg3, String arg4) {
        // non-native constructor; body in original jar
    }

    public Sm(String arg0, int arg1, double arg2, CFr arg3, String arg4, int arg5, Set arg6) {
        // non-native constructor; body in original jar
    }

    public double Z() {
        // non-native method; body present in original jar bytecode
        return 0.0;
    }

    // native EA: 0x46ef40112160  (()La/CFr;)
    // lift confidence: high
    public CFr L() {
            return self.Q;
    }

    public String j() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef40112260  (()I)
    // lift confidence: high
    public int H() {
            return self.;
    }

    // native EA: 0x46ef40112360  ((La/i9;)Z)
    // lift confidence: medium
    public boolean H(i9 arg0) {
            long v13;
            long v19;
            long v20;
            long v24;
            long v28;
            long v31;
            long v37;
            long v43;
            long v46;
            long v54;
            long v56;
            long v62;
            long v67;
            long v72;

        if (((int)(NativeSupport.raw(63217, v67))) == 0) {
            v28 = Object.lookup();
            v31 = new Class[3];
            v31[0] = MethodHandles.Lookup.class;
            v31[1] = String.class;
            v31[2] = MethodType.class;
            v37 = MethodType.methodType();
            v28.findStatic();
            return false;
            v43 = new Class[3];
            v46 = env;
            NativeSupport.raw(a1, v43, 0, Object.class);
            v43[1] = Long.TYPE;
            v43[2] = Long.TYPE;
            v54 = MethodType.methodType();
            v56 = new Object[3];
            v56[0] = v28;
            v56[1] = "r";
            v56[2] = v54;
            v67 = InternalUtil.invokeMethodHandle();
            v67 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v67);
            v67 = sub_46EF4360ED20(a1, 63217, v62);
        }
        v13 = new Object[3];
        v13[0] = arg0;
        v19 = Long.valueOf();
        v13[1] = v19;
        v20 = Long.valueOf();
        v13[2] = v20;
        v24 = InternalUtil.invokeSpread();
        if (self.q != 0) {
            v72 = self.q.contains(v24);
        }
    }

    // native EA: 0x46ef40112e80  ((La/i9;)Z)
    // lift confidence: medium
    public static boolean u(i9 arg0) {
            long v14;
            long v20;
            long v21;
            long v25;
            long v28;
            long v31;
            long v37;
            long v43;
            long v46;
            long v54;
            long v56;
            long v62;
            long v67;
            long v72;

        if (((int)(NativeSupport.raw(63218, v67))) == 0) {
            v28 = Object.lookup();
            v31 = new Class[3];
            v31[0] = MethodHandles.Lookup.class;
            v31[1] = String.class;
            v31[2] = MethodType.class;
            v37 = MethodType.methodType();
            v28.findStatic();
            return false;
            v43 = new Class[3];
            v46 = env;
            NativeSupport.raw(a1, v43, 0, Object.class);
            v43[1] = Long.TYPE;
            v43[2] = Long.TYPE;
            v54 = MethodType.methodType();
            v56 = new Object[3];
            v56[0] = v28;
            v56[1] = "r";
            v56[2] = v54;
            v67 = InternalUtil.invokeMethodHandle();
            v67 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v67);
            v67 = sub_46EF4360ED20(a1, 63218, v62);
        }
        v14 = new Object[3];
        v14[0] = arg0;
        v20 = Long.valueOf();
        v14[1] = v20;
        v21 = Long.valueOf();
        v14[2] = v21;
        v25 = InternalUtil.invokeSpread();
        if (KH.R != 0) {
            v72 = KH.R.contains(v25);
        }
    }

    // native EA: 0x46ef40113940  ((La/i9;)Z)
    // lift confidence: low
    public static boolean R(i9 arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x4, CallStaticBooleanMethodA x3, ExceptionCheck x402, ExceptionClear x62, ExceptionOccurred x202, GetStaticLongField x1, GetStaticObjectField x88, IsInstanceOf x70, NewGlobalRef x39, NewObjectArray x156, NewStringUTF x78, SetObjectArrayElement x466, Throw x23, ThrowNew x27
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef4012bdd0  ((La/dw;IIILa/i9;)La/Sm;)
    // lift confidence: low
    public static Sm R(dw arg0, int arg1, int arg2, int arg3, i9 arg4) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x3, CallStaticBooleanMethodA x4, CallStaticObjectMethodA x1, ExceptionCheck x574, ExceptionClear x84, ExceptionOccurred x178, GetStaticLongField x1, GetStaticObjectField x144, IsInstanceOf x76, IsSameObject x4, NewGlobalRef x55, NewObjectArray x220, NewStringUTF x110, PopLocalFrame x2, SetObjectArrayElement x652, Throw x29, ThrowNew x20
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    private static boolean j(CNM arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef4014e080  ((La/i9;)Z)
    // lift confidence: low
    private static boolean x(i9 arg0) {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v26;
            long v27;
            long v30;
            long v32;
            long v33;
            long v39;
            long v40;
            long v44;
            long v46;
            long v48;
            long v55;
            long v63;
            long v71;
            long v73;
            long v79;
            long v81;
            long v82;
            long v84;
            long v85;
            long v91;
            long v92;
            long v96;
            long v99;
            long v100;
            long v106;
            long v107;
            long v111;
            long v113;
            long v119;
            long v120;
            long v124;
            long v127;
            long v129;
            long v130;
            long v137;
            long v139;
            long v143;
            long v147;
            long v149;
            long v152;
            long v154;
            long v160;
            long v162;
            long v168;
            long v169;
            long v173;
            long v175;
            long v177;
            long v180;
            long v184;
            long v192;
            long v199;
            long v202;
            long v204;
            long v210;
            long v212;
            long v218;
            long v219;
            long v223;
            long v225;
            long v227;
            long v229;
            long v236;
            long v238;
            long v242;
            long v247;
            long v251;
            long v253;
            long v259;
            long v261;
            long v264;
            long v268;
            long v270;
            long v276;
            long v277;
            long v282;
            long v284;
            long v287;
            long v288;
            long v289;
            long v292;
            long v293;
            long v299;
            long v300;
            long v304;
            long v306;
            long v307;
            long v310;
            long v311;
            long v317;
            long v318;
            long v322;
            long v324;
            long v325;
            long v328;
            long v329;
            long v332;
            long v336;
            long v338;
            long v344;
            long v345;
            long v350;
            long v352;
            long v355;
            long v356;
            long v358;
            long v361;
            long v365;
            long v367;
            long v373;
            long v374;
            long v379;
            long v381;
            long v384;
            long v385;
            long v389;
            long v390;
            long v396;
            long v397;
            long v401;
            long v403;
            long v404;
            long v406;
            long v413;
            long v415;
            long v421;
            long v422;
            long v427;
            long v429;
            long v432;
            long v433;
            long v436;
            long v441;
            long v442;
            long v446;
            long v447;
            long v450;
            long v452;
            long v459;
            long v464;
            long v473;
            long v475;
            long v481;
            long v483;
            long v485;
            long v487;
            long v490;
            long v493;
            long v499;
            long v503;
            long v509;
            long v513;
            long v514;
            long v516;
            long v519;
            long v525;
            long v528;
            long v532;
            long v538;
            long v542;
            long v543;
            long v550;
            long v552;
            long v556;
            long v560;
            long v562;
            long v565;
            long v567;
            long v573;
            long v575;
            long v577;
            long v583;
            long v591;
            long v598;
            long v601;
            long v603;
            long v609;
            long v613;
            long v615;
            long v617;
            long v619;
            long v621;
            long v623;
            long v626;
            long v631;
            long v635;
            long v637;

        v8 = Sm.b ^ 0x6F5EA2DCFBA;
        if (((int)(NativeSupport.raw(63316, v635))) == 0) {
            v46 = Object.lookup();
            return false;
            v48 = new Class[3];
            v48[0] = MethodHandles.Lookup.class;
            v48[1] = String.class;
            v48[2] = MethodType.class;
            v55 = MethodType.methodType();
            v46.findStatic();
            v63 = new Class[2];
            v63[0] = Long.TYPE;
            v63[1] = Long.TYPE;
            v71 = MethodType.methodType();
            v73 = new Object[3];
            v73[0] = v46;
            v73[1] = "\u00c6";
            v73[2] = v71;
            v635 = InternalUtil.invokeMethodHandle();
            v635 = InternalUtil.spreadOf();
            v79 = NewGlobalRef(v635);
            v635 = sub_46EF4360ED20(a1, 63316, v79);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v631 = (int)(v20.booleanValue());
        if (Sm.class == 0) {
            // goto LABEL_21;
        }
        if (Sm.class == 0) {
            // goto LABEL_21;
        }
        v26 = env;
        v631 = NativeSupport.raw(a1, Sm.class, Sm.W);
        if (NativeSupport.hasException()) {
            // label LABEL_21:
            v27 = NativeSupport.exceptionOccurred();
            // goto LABEL_22;
        }
        if (((int)(NativeSupport.raw(63317, v635))) != 0) {
            // label LABEL_70:
            v84 = env;
            v85 = NativeSupport.raw(a1, 3, Object.class, 0);
            v85[0] = arg0;
            if (Long.class == 0) {
                // goto LABEL_21;
            }
            if (Long.class == 0) {
                // goto LABEL_21;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_21;
            }
            v91 = Long.valueOf();
            v85[1] = v91;
            if (NativeSupport.hasException()) {
                // goto LABEL_21;
            }
            v92 = Long.valueOf();
            v85[2] = v92;
            if (NativeSupport.hasException()) {
                // goto LABEL_21;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_21;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_21;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_21;
            }
            v96 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_21;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_21;
            }
            if (Set.class == 0) {
                // goto LABEL_21;
            }
            if (self.contains == 0) {
                // goto LABEL_21;
            }
            if (v631 != 0) {
                v631 = v631.contains(v96);
                if (NativeSupport.hasException()) {
                    // goto LABEL_21;
                }
                if ((v631 == 0) || (((int)v631) != 0)) {
                    return false;
                }
                if (((int)(NativeSupport.raw(63321, v635))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_468;
                    }
                    if (lookup == 0) {
                        // goto LABEL_468;
                    }
                    v513 = Object.lookup();
                    // goto LABEL_468;
                    v542 = env;
                    if (Class.class == 0) {
                        // goto LABEL_554;
                    }
                    v543 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v542 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_554;
                    }
                    NativeSupport.raw(a1, v543, 0, MethodHandles.Lookup.class);
                    v542 = env;
                    if (String.class == 0) {
                        // goto LABEL_554;
                    }
                    NativeSupport.raw(a1, v543, 1, String.class);
                    v542 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_554;
                    }
                    NativeSupport.raw(a1, v543, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_468;
                    }
                    v550 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_468;
                    }
                    // goto LABEL_468;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_468;
                    }
                    v552 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_555;
                    }
                    v626 = NativeSupport.raw(a1, aBxes);
                    v637 = v513.findStatic();
                    // goto LABEL_468;
                    v542 = env;
                    if (Class.class == 0) {
                        // goto LABEL_554;
                    }
                    v556 = NativeSupport.raw(a1, 2, Class.class, 0, v626, v550);
                    if (Long.class == 0) {
                        // goto LABEL_468;
                    }
                    v560 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_556;
                    }
                    v562 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v556[0] = v562;
                    v556[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_468;
                    }
                    v565 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_468;
                    }
                    v542 = env;
                    if (Object.class == 0) {
                        // goto LABEL_554;
                    }
                    v567 = NativeSupport.raw(a1, 3, Object.class, 0, v556);
                    v567[0] = v513;
                    v567[1] = "\u00f9";
                    v567[2] = v565;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_468;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_468;
                    }
                    v635 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_468;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_468;
                    }
                    v635 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_468;
                    }
                    v573 = NewGlobalRef(v635);
                    v635 = sub_46EF4360ED20(a1, 63321, v573);
                }
                v99 = env;
                if (Object.class == 0) {
                    // goto LABEL_485;
                }
                v100 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Long.class == 0) {
                    // goto LABEL_484;
                }
                if (Long.class == 0) {
                    // goto LABEL_484;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_484;
                }
                v106 = Long.valueOf();
                v100[0] = v106;
                if (NativeSupport.hasException()) {
                    // goto LABEL_468;
                }
                v107 = Long.valueOf();
                v100[1] = v107;
                if (NativeSupport.hasException()) {
                    // goto LABEL_468;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_484;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_484;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_484;
                }
                v111 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_468;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_468;
                }
                if (((int)(NativeSupport.raw(63324, v635))) != 0) {
                    // label LABEL_100:
                    v99 = env;
                    v113 = NativeSupport.raw(a1, 4, Object.class, 0, v100);
                    v113[0] = arg0;
                    v113[1] = v111;
                    v119 = Long.valueOf();
                    v113[2] = v119;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_468;
                    }
                    v120 = Long.valueOf();
                    v113[3] = v120;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_468;
                    }
                    v124 = InternalUtil.invokeSpread();
                    v631 = (int)(v124.booleanValue());
                    if (((int)v631) != 0) {
                        return false;
                    }
                    if (((int)(NativeSupport.raw(63339, v635))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_196;
                        }
                        if (lookup == 0) {
                            // goto LABEL_196;
                        }
                        v127 = Object.lookup();
                        // goto LABEL_196;
                        v129 = env;
                        if (Class.class == 0) {
                            // goto LABEL_557;
                        }
                        v130 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v129 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_557;
                        }
                        NativeSupport.raw(a1, v130, 0, MethodHandles.Lookup.class);
                        v129 = env;
                        if (String.class == 0) {
                            // goto LABEL_557;
                        }
                        NativeSupport.raw(a1, v130, 1, String.class);
                        v129 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_557;
                        }
                        NativeSupport.raw(a1, v130, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_196;
                        }
                        v137 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_196;
                        }
                        // goto LABEL_196;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_196;
                        }
                        v139 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_558;
                        }
                        v613 = NativeSupport.raw(a1, aBxes);
                        v637 = v127.findStatic();
                        // goto LABEL_196;
                        v129 = env;
                        if (Class.class == 0) {
                            // goto LABEL_557;
                        }
                        v143 = NativeSupport.raw(a1, 2, Class.class, 0, v613, v137);
                        if (Long.class == 0) {
                            // goto LABEL_196;
                        }
                        v147 = env;
                        if (Long.TYPE == 0) {
                            // label LABEL_559:
                            v225 = NativeSupport.raw(a1);
                            // label LABEL_560:
                            v516 = env;
                            if ((NativeSupport.raw(a1, v225, Pl.class)) == 0) {
                                if ((v225 instanceof Pl) != 0) {
                                    // goto LABEL_374;
                                }
                                // goto LABEL_388;
                            }
                            // label LABEL_333:
                            // goto LABEL_334;
                            // goto LABEL_564;
                        }
                        v149 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v143[0] = v149;
                        v143[1] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_196;
                        }
                        v152 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_196;
                        }
                        v129 = env;
                        if (Object.class == 0) {
                            // goto LABEL_557;
                        }
                        v154 = NativeSupport.raw(a1, 3, Object.class, 0, v143);
                        v154[0] = v127;
                        v154[1] = "\u00f9";
                        v154[2] = v152;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_196;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_196;
                        }
                        v635 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_196;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_196;
                        }
                        v635 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_196;
                        }
                        v160 = NewGlobalRef(v635);
                        v635 = sub_46EF4360ED20(a1, 63339, v160);
                    }
                    v129 = env;
                    if (Object.class == 0) {
                        // goto LABEL_557;
                    }
                    v162 = NativeSupport.raw(a1, 2, Object.class, 0);
                    if (Long.class == 0) {
                        // goto LABEL_196;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_196;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_196;
                    }
                    v168 = Long.valueOf();
                    v162[0] = v168;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_196;
                    }
                    v169 = Long.valueOf();
                    v162[1] = v169;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_196;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_196;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_196;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_196;
                    }
                    v173 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_196;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_196;
                    }
                    if (((int)(NativeSupport.raw(63342, v635))) != 0) {
                        // goto LABEL_183;
                    }
                    // label LABEL_196:
                    v225 = NativeSupport.exceptionOccurred();
                    // goto LABEL_560;
                    v129 = env;
                    if (Class.class == 0) {
                        // goto LABEL_557;
                    }
                    v177 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v129 = env;
                    // label LABEL_557:
                    v225 = NativeSupport.raw(a1);
                    // goto LABEL_560;
                    NativeSupport.raw(a1, v177, 2, v180);
                    if (methodType == 0) {
                        // goto LABEL_196;
                    }
                    v184 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_196;
                    }
                    // goto LABEL_196;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_196;
                    }
                    v139 = env;
                    NativeSupport.raw(a1, aBxes);
                    v175.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_196;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_196;
                    }
                    v147 = env;
                    NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                    v129 = env;
                    if (Class.class == 0) {
                        // goto LABEL_557;
                    }
                    v192 = NativeSupport.raw(a1, 4, Class.class, 0);
                    v129 = env;
                    if (Object.class == 0) {
                        // goto LABEL_557;
                    }
                    NativeSupport.raw(a1, v192, 0, Object.class);
                    v192[1] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_196;
                    }
                    v147 = env;
                    v199 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v192[2] = v199;
                    v192[3] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_196;
                    }
                    v202 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_196;
                    }
                    v129 = env;
                    v204 = NativeSupport.raw(a1, 3, Object.class, 0, v192, v184);
                    v204[0] = v175;
                    v204[1] = "r";
                    v204[2] = v202;
                    v635 = InternalUtil.invokeMethodHandle();
                    v635 = InternalUtil.spreadOf();
                    v210 = NewGlobalRef(v635);
                    v635 = sub_46EF4360ED20(a1, 63342, v210);
                    // label LABEL_183:
                    v129 = env;
                    v212 = NativeSupport.raw(a1, 4, Object.class, 0, v162);
                    v212[0] = v225;
                    v212[1] = v173;
                    v218 = Long.valueOf();
                    v212[2] = v218;
                    v219 = Long.valueOf();
                    v212[3] = v219;
                    v223 = InternalUtil.invokeSpread();
                    v631 = (int)(v223.booleanValue());
                    return false;
                    // goto LABEL_196;
                    // goto LABEL_557;
                    // goto LABEL_196;
                    // goto LABEL_557;
                    // goto LABEL_559;
                    // label LABEL_558:
                    v225 = NativeSupport.raw(a1);
                    // goto LABEL_560;
                    // goto LABEL_468;
                    // goto LABEL_484;
                    // label LABEL_468:
                    v514 = NativeSupport.exceptionOccurred();
                    // goto LABEL_469;
                    // label LABEL_484:
                    v528 = NativeSupport.exceptionOccurred();
                    // goto LABEL_486;
                    // label LABEL_485:
                    v528 = NativeSupport.raw(a1);
                    // label LABEL_486:
                    v516 = env;
                    if ((NativeSupport.raw(a1, v528, Pl.class)) == 0) {
                        if ((v528 instanceof Pl) == 0) {
                            // goto LABEL_388;
                        }
                        // goto LABEL_268;
                    }
                    // goto LABEL_247;
                    // goto LABEL_564;
                }
                if (Object.class == 0) {
                    // goto LABEL_468;
                }
                if (lookup == 0) {
                    // goto LABEL_468;
                }
                v575 = Object.lookup();
                // goto LABEL_468;
                v542 = env;
                if (Class.class == 0) {
                    // goto LABEL_554;
                }
                v577 = NativeSupport.raw(a1, 3, Class.class, 0);
                v542 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_554;
                }
                NativeSupport.raw(a1, v577, 0, MethodHandles.Lookup.class);
                v542 = env;
                if (String.class == 0) {
                    // goto LABEL_554;
                }
                NativeSupport.raw(a1, v577, 1, String.class);
                v542 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_554;
                }
                NativeSupport.raw(a1, v577, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_468;
                }
                v583 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_468;
                }
                // goto LABEL_468;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_468;
                }
                v552 = env;
                NativeSupport.raw(a1, aBxes);
                v637 = v575.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_468;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_468;
                }
                v560 = env;
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v542 = env;
                v591 = NativeSupport.raw(a1, 4, Class.class, 0);
                v542 = env;
                NativeSupport.raw(a1, v591, 0, Object.class);
                v591[1] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_468;
                }
                v560 = env;
                v598 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v591[2] = v598;
                v591[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_468;
                }
                v601 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_468;
                }
                v542 = env;
                v603 = NativeSupport.raw(a1, 3, Object.class, 0, v591, v583);
                v603[0] = v575;
                v603[1] = "r";
                v603[2] = v601;
                if (InternalUtil.class == 0) {
                    // goto LABEL_468;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_468;
                }
                v635 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_468;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_468;
                }
                v635 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_468;
                }
                v609 = NewGlobalRef(v635);
                v635 = sub_46EF4360ED20(a1, 63324, v609);
                // goto LABEL_100;
                // goto LABEL_554;
                // goto LABEL_556;
                // label LABEL_554:
                v514 = NativeSupport.raw(a1);
                // goto LABEL_469;
                // label LABEL_556:
                v514 = NativeSupport.raw(a1);
                // label LABEL_469:
                v516 = env;
                if ((NativeSupport.raw(a1, v514, Pl.class)) == 0) {
                    if ((v514 instanceof Pl) == 0) {
                        // goto LABEL_388;
                    }
                    // goto LABEL_268;
                }
                // goto LABEL_247;
                // label LABEL_564:
                NativeSupport.raw(a1);
                // goto LABEL_423;
                // label LABEL_555:
                v514 = NativeSupport.raw(a1);
                // goto LABEL_469;
            }
            v26 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_21;
            // goto LABEL_435;
            // label LABEL_290:
            v27 = NativeSupport.raw(a1);
            // goto LABEL_22;
        }
        if (Object.class == 0) {
            // goto LABEL_21;
        }
        if (lookup == 0) {
            // goto LABEL_21;
        }
        v227 = Object.lookup();
        // goto LABEL_21;
        v84 = env;
        if (Class.class == 0) {
            // goto LABEL_290;
        }
        v229 = NativeSupport.raw(a1, 3, Class.class, 0);
        v84 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_290;
        }
        NativeSupport.raw(a1, v229, 0, MethodHandles.Lookup.class);
        v84 = env;
        if (String.class == 0) {
            // goto LABEL_290;
        }
        NativeSupport.raw(a1, v229, 1, String.class);
        v84 = env;
        if (MethodType.class == 0) {
            // goto LABEL_290;
        }
        NativeSupport.raw(a1, v229, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_21;
        }
        v236 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_21;
        }
        // goto LABEL_21;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_21;
        }
        v238 = env;
        if (self.findStatic == 0) {
            v27 = NativeSupport.raw(a1);
            // goto LABEL_22;
        }
        v615 = NativeSupport.raw(a1, aBxes);
        v227.findStatic();
        // goto LABEL_21;
        v84 = env;
        if (Class.class == 0) {
            // goto LABEL_290;
        }
        v242 = NativeSupport.raw(a1, 3, Class.class, 0, v615, v236);
        v84 = env;
        if (Object.class == 0) {
            // goto LABEL_290;
        }
        NativeSupport.raw(a1, v242, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_21;
        }
        v26 = env;
        v247 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v242[1] = v247;
        v242[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_21;
        }
        v251 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_21;
        }
        v84 = env;
        if (Object.class == 0) {
            // goto LABEL_290;
        }
        v253 = NativeSupport.raw(a1, 3, Object.class, 0, v242);
        v253[0] = v227;
        v253[1] = "r";
        v253[2] = v251;
        if (InternalUtil.class == 0) {
            // goto LABEL_21;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_21;
        }
        v635 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_21;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_21;
        }
        v635 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_21;
        }
        v259 = NewGlobalRef(v635);
        v635 = sub_46EF4360ED20(a1, 63317, v259);
        // goto LABEL_70;
        // label LABEL_435:
        v27 = NativeSupport.raw(a1);
        // label LABEL_22:
        v30 = env;
        if (Pl.class == 0) {
            // goto LABEL_387;
        }
        if ((NativeSupport.raw(a1, v27, Pl.class)) == 0) {
            // goto LABEL_388;
        }
        if (((int)(NativeSupport.raw(63319, v635))) != 0) {
            // label LABEL_25:
            v32 = env;
            v33 = NativeSupport.raw(a1, 3, Object.class, 0);
            v33[0] = v27;
            v39 = Long.valueOf();
            v33[1] = v39;
            v40 = Long.valueOf();
            v33[2] = v40;
            v44 = InternalUtil.invokeSpread();
            if (v44 != 0) {
                Throw();
            } else {
                v483 = env;
                if (NullPointerException.class == 0) {
                    v82 = NativeSupport.raw(a1);
                    // goto LABEL_245;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_68;
            // goto LABEL_244;
        }
        // label LABEL_68:
        v82 = NativeSupport.exceptionOccurred();
        // label LABEL_245:
        v30 = env;
        if (Pl.class == 0) {
            // goto LABEL_387;
        }
        if ((NativeSupport.raw(a1, v82, Pl.class)) == 0) {
            // goto LABEL_388;
        }
        // label LABEL_247:
        // goto LABEL_248;
        v32 = env;
        if (Class.class == 0) {
            // goto LABEL_244;
        }
        v261 = NativeSupport.raw(a1, 3, Class.class, 0);
        v32 = env;
        // label LABEL_244:
        v82 = NativeSupport.raw(a1);
        // goto LABEL_245;
        NativeSupport.raw(a1, v261, 2, v264);
        if (methodType == 0) {
            // goto LABEL_68;
        }
        v268 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        // goto LABEL_68;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_68;
        }
        v270 = env;
        if (self.findStatic == 0) {
            v82 = NativeSupport.raw(a1);
            // goto LABEL_245;
        }
        v617 = NativeSupport.raw(a1, aBxes);
        v81.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        if (Pl.class == 0) {
            // goto LABEL_422;
        }
        v276 = env;
        v277 = NativeSupport.raw(a1, 3, Class.class, 0, v617, v268);
        v276 = env;
        NativeSupport.raw(a1, v277, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_243;
        }
        v282 = env;
        if (Long.TYPE == 0) {
            v288 = NativeSupport.raw(a1);
            // goto LABEL_451;
        }
        v284 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v277[1] = v284;
        v277[2] = Long.TYPE;
        // label LABEL_243:
        // label LABEL_451:
        if ((v288 instanceof Pl) == 0) {
            // goto LABEL_500;
        }
        // label LABEL_248:
        if (((int)(NativeSupport.raw(63332, v635))) != 0) {
            // label LABEL_249:
            v292 = env;
            v293 = NativeSupport.raw(a1, 3, Object.class, 0);
            v293[0] = v288;
            v299 = Long.valueOf();
            v293[1] = v299;
            v300 = Long.valueOf();
            v293[2] = v300;
            v304 = InternalUtil.invokeSpread();
            if (v304 != 0) {
                Throw();
            } else {
                v485 = env;
                if (NullPointerException.class == 0) {
                    v307 = NativeSupport.raw(a1);
                    // goto LABEL_266;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_265;
            v289 = NativeSupport.raw(a1);
            v30 = env;
            if (Pl.class == 0) {
                // goto LABEL_387;
            }
            if ((NativeSupport.raw(a1, v289, Pl.class)) == 0) {
                // goto LABEL_388;
            }
            // label LABEL_268:
            // goto LABEL_269;
        }
        if (Object.class == 0) {
            // goto LABEL_265;
        }
        if (lookup == 0) {
            // goto LABEL_265;
        }
        v306 = Object.lookup();
        // goto LABEL_265;
        v328 = env;
        if (Class.class == 0) {
            // goto LABEL_310;
        }
        v329 = NativeSupport.raw(a1, 3, Class.class, 0);
        v328 = env;
        // label LABEL_310:
        v307 = NativeSupport.raw(a1);
        // goto LABEL_266;
        NativeSupport.raw(a1, v329, 2, v332);
        if (methodType == 0) {
            // goto LABEL_265;
        }
        v336 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_265;
        }
        // goto LABEL_265;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_265;
        }
        v338 = env;
        if (self.findStatic == 0) {
            v307 = NativeSupport.raw(a1);
            // goto LABEL_266;
        }
        v619 = NativeSupport.raw(a1, aBxes);
        v306.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_265:
            v307 = NativeSupport.exceptionOccurred();
            // label LABEL_266:
            v30 = env;
            if (Pl.class == 0) {
                // goto LABEL_387;
            }
            if ((NativeSupport.raw(a1, v307, Pl.class)) == 0) {
                // goto LABEL_388;
            }
            // goto LABEL_268;
        }
        if (Pl.class == 0) {
            // goto LABEL_422;
        }
        v344 = env;
        v345 = NativeSupport.raw(a1, 3, Class.class, 0, v619, v336);
        v344 = env;
        NativeSupport.raw(a1, v345, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_309;
        }
        v350 = env;
        if (Long.TYPE == 0) {
            v356 = NativeSupport.raw(a1);
            // goto LABEL_463;
        }
        v352 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v345[1] = v352;
        v345[2] = Long.TYPE;
        // label LABEL_309:
        // label LABEL_463:
        if ((v356 instanceof Pl) == 0) {
            // goto LABEL_500;
        }
        // label LABEL_269:
        if (((int)(NativeSupport.raw(63336, v635))) != 0) {
            // goto LABEL_270;
        }
        // label LABEL_286:
        v325 = NativeSupport.exceptionOccurred();
        // label LABEL_331:
        v30 = env;
        if (Pl.class == 0) {
            // goto LABEL_387;
        }
        if ((NativeSupport.raw(a1, v325, Pl.class)) == 0) {
            // goto LABEL_388;
        }
        // goto LABEL_333;
        v310 = env;
        if (Class.class == 0) {
            // goto LABEL_330;
        }
        v358 = NativeSupport.raw(a1, 3, Class.class, 0);
        v310 = env;
        // label LABEL_330:
        v325 = NativeSupport.raw(a1);
        // goto LABEL_331;
        NativeSupport.raw(a1, v358, 2, v361);
        if (methodType == 0) {
            // goto LABEL_286;
        }
        v365 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_286;
        }
        // goto LABEL_286;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_286;
        }
        v367 = env;
        if (self.findStatic == 0) {
            v325 = NativeSupport.raw(a1);
            // goto LABEL_331;
        }
        v621 = NativeSupport.raw(a1, aBxes);
        v324.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_286;
        }
        v373 = env;
        v374 = NativeSupport.raw(a1, 3, Class.class, 0, v621, v365);
        v373 = env;
        NativeSupport.raw(a1, v374, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_329;
        }
        v379 = env;
        if (Long.TYPE == 0) {
            v385 = NativeSupport.raw(a1);
            // goto LABEL_481;
        }
        v381 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v374[1] = v381;
        v374[2] = Long.TYPE;
        // label LABEL_329:
        // label LABEL_481:
        if ((v385 instanceof Pl) == 0) {
            // goto LABEL_500;
        }
        // label LABEL_334:
        if (((int)(NativeSupport.raw(63344, v635))) != 0) {
            // goto LABEL_335;
        }
        if (Object.class == 0) {
            // goto LABEL_351;
        }
        if (lookup == 0) {
            // goto LABEL_351;
        }
        v403 = Object.lookup();
        // goto LABEL_351;
        v389 = env;
        if (Class.class == 0) {
            // goto LABEL_371;
        }
        v406 = NativeSupport.raw(a1, 3, Class.class, 0);
        v389 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_371;
        }
        NativeSupport.raw(a1, v406, 0, MethodHandles.Lookup.class);
        v389 = env;
        if (String.class == 0) {
            // goto LABEL_371;
        }
        NativeSupport.raw(a1, v406, 1, String.class);
        v389 = env;
        if (MethodType.class == 0) {
            // goto LABEL_371;
        }
        NativeSupport.raw(a1, v406, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_351;
        }
        v413 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_351;
        }
        // goto LABEL_351;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_351;
        }
        v415 = env;
        if (self.findStatic == 0) {
            v404 = NativeSupport.raw(a1);
            // goto LABEL_372;
        }
        v623 = NativeSupport.raw(a1, aBxes);
        v403.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_351;
        }
        v421 = env;
        v422 = NativeSupport.raw(a1, 3, Class.class, 0, v623, v413);
        v421 = env;
        NativeSupport.raw(a1, v422, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_370:
            v433 = NativeSupport.exceptionOccurred();
            // goto LABEL_498;
        }
        v427 = env;
        if (Long.TYPE == 0) {
            v433 = NativeSupport.raw(a1);
            // goto LABEL_498;
        }
        v429 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v422[1] = v429;
        v422[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_370;
        }
        v432 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_370;
        }
        v421 = env;
        v532 = NativeSupport.raw(a1, 3, Object.class, 0, v422);
        v532[0] = v403;
        v532[1] = "\u00c6";
        v532[2] = v432;
        v635 = InternalUtil.invokeMethodHandle();
        v635 = InternalUtil.spreadOf();
        v538 = NewGlobalRef(v635);
        v635 = sub_46EF4360ED20(a1, 63344, v538);
        // label LABEL_335:
        v389 = env;
        v390 = NativeSupport.raw(a1, 3, Object.class, 0);
        v390[0] = v385;
        if (Long.class == 0) {
            // goto LABEL_351;
        }
        if (Long.class == 0) {
            // goto LABEL_351;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_351;
        }
        v396 = Long.valueOf();
        v390[1] = v396;
        if (NativeSupport.hasException()) {
            // goto LABEL_351;
        }
        v397 = Long.valueOf();
        v390[2] = v397;
        if (NativeSupport.hasException()) {
            // goto LABEL_351;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_351;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_351;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_351;
        }
        v401 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_351;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_351;
        }
        if (v401 != 0) {
            Throw();
            // label LABEL_351:
            v404 = NativeSupport.exceptionOccurred();
            // goto LABEL_372;
        }
        v490 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_351;
        v404 = NativeSupport.raw(a1);
        // label LABEL_372:
        v30 = env;
        if ((NativeSupport.raw(a1, v404, Pl.class)) != 0) {
            // label LABEL_374:
            // label LABEL_375:
            if (((int)(NativeSupport.raw(63346, v635))) == 0) {
                v450 = Object.lookup();
                return false;
                v452 = new Class[3];
                v452[0] = MethodHandles.Lookup.class;
                v452[1] = String.class;
                v452[2] = MethodType.class;
                v459 = MethodType.methodType();
                return false;
                v450.findStatic();
                return false;
                v464 = new Class[3];
                v464[0] = Object.class;
                v464[1] = Long.TYPE;
                v464[2] = Long.TYPE;
                v473 = MethodType.methodType();
                v475 = new Object[3];
                v475[0] = v450;
                v475[1] = "\u00c6";
                v475[2] = v473;
                v635 = InternalUtil.invokeMethodHandle();
                v635 = InternalUtil.spreadOf();
                v481 = NewGlobalRef(v635);
                v635 = sub_46EF4360ED20(a1, 63346, v481);
            }
            v436 = new Object[3];
            v436[0] = v404;
            v441 = Long.valueOf();
            v436[1] = v441;
            v442 = Long.valueOf();
            v436[2] = v442;
            v446 = InternalUtil.invokeSpread();
            if (v446 == 0) {
                return false;
            }
            v447 = env;
            // label LABEL_389:
            NativeSupport.raw(a1);
            return false;
        }
        // label LABEL_388:
        v447 = env;
        // goto LABEL_389;
        // label LABEL_387:
        NativeSupport.raw(a1);
        // goto LABEL_388;
        // label LABEL_371:
        v404 = NativeSupport.raw(a1);
        // goto LABEL_372;
        // goto LABEL_370;
        v433 = NativeSupport.raw(a1);
        // label LABEL_498:
        if ((v433 instanceof Pl) != 0) {
            // goto LABEL_375;
        }
        // label LABEL_500:
        v447 = env;
        // goto LABEL_389;
        // goto LABEL_422;
        v373 = env;
        v519 = NativeSupport.raw(a1, 3, Object.class, 0, v374);
        v519[0] = v324;
        v519[1] = "\u00c6";
        v519[2] = v384;
        v635 = InternalUtil.invokeMethodHandle();
        v635 = InternalUtil.spreadOf();
        v525 = NewGlobalRef(v635);
        v635 = sub_46EF4360ED20(a1, 63336, v525);
        // label LABEL_270:
        v310 = env;
        v311 = NativeSupport.raw(a1, 3, Object.class, 0);
        v311[0] = v433;
        v317 = Long.valueOf();
        v311[1] = v317;
        v318 = Long.valueOf();
        v311[2] = v318;
        v322 = InternalUtil.invokeSpread();
        if (v322 != 0) {
            Throw();
        } else {
            v487 = env;
            if (NullPointerException.class == 0) {
                v325 = NativeSupport.raw(a1);
                // goto LABEL_331;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_286;
        // goto LABEL_330;
        // goto LABEL_329;
        v385 = NativeSupport.raw(a1);
        // goto LABEL_481;
        // label LABEL_422:
        NativeSupport.exceptionOccurred();
        // label LABEL_423:
        // goto LABEL_388;
        v344 = env;
        v503 = NativeSupport.raw(a1, 3, Object.class, 0, v345);
        v503[0] = v306;
        v503[1] = "\u00c6";
        v503[2] = v355;
        v635 = InternalUtil.invokeMethodHandle();
        v635 = InternalUtil.spreadOf();
        v509 = NewGlobalRef(v635);
        v635 = sub_46EF4360ED20(a1, 63332, v509);
        // goto LABEL_249;
        // goto LABEL_309;
        v356 = NativeSupport.raw(a1);
        // goto LABEL_463;
        v276 = env;
        v493 = NativeSupport.raw(a1, 3, Object.class, 0, v277);
        v493[0] = v81;
        v493[1] = "\u00c6";
        v493[2] = v287;
        v635 = InternalUtil.invokeMethodHandle();
        v635 = InternalUtil.spreadOf();
        v499 = NewGlobalRef(v635);
        v635 = sub_46EF4360ED20(a1, 63319, v499);
        // goto LABEL_25;
        // goto LABEL_243;
        v288 = NativeSupport.raw(a1);
        // goto LABEL_451;
    }

    // native EA: 0x46ef40154c90  (()[La/Sm;)
    // lift confidence: low
    private static Sm[] y() {
            long v6;
            long v10;
            long v14;
            long v18;
            int v20;
            long v25;
            long v45;
            long v49;
            long v53;
            long v57;
            int v59;
            long v65;
            long v71;
            long v80;
            long v87;
            long v89;
            long v95;
            long v97;
            long v101;
            long v105;
            long v109;
            int v111;
            long v117;
            long v123;
            long v131;
            long v138;
            long v140;
            long v146;
            long v148;
            long v152;
            long v156;
            long v160;
            int v162;
            long v168;
            long v174;
            long v182;
            long v189;
            long v191;
            long v197;
            long v199;
            long v203;
            long v207;
            long v211;
            int v213;
            long v219;
            long v225;
            long v233;
            long v240;
            long v242;
            long v248;
            long v250;
            long v254;
            long v258;
            long v262;
            int v264;
            long v270;
            long v276;
            long v284;
            long v291;
            long v293;
            long v299;
            long v301;
            long v305;
            long v309;
            long v313;
            int v315;
            long v321;
            long v327;
            long v335;
            long v342;
            long v344;
            long v350;
            long v352;
            long v356;
            long v360;
            long v364;
            int v366;
            long v372;
            long v378;
            long v386;
            long v393;
            long v395;
            long v401;
            long v403;
            long v407;
            long v411;
            long v415;
            int v417;
            long v423;
            long v425;
            long v432;
            long v441;
            long v448;
            long v450;
            long v456;
            long v462;
            long v465;
            long v470;
            long v478;
            long v485;
            long v487;
            long v493;
            Object[] v510 = new Object[4];
            long v512;
            long v513;
            long v514;

        if (((int)(NativeSupport.raw(63318, v514))) == 0) {
            v423 = Object.lookup();
            return null;
            v425 = new Class[3];
            v425[0] = MethodHandles.Lookup.class;
            v425[1] = String.class;
            v425[2] = MethodType.class;
            v432 = MethodType.methodType();
            v423.findStatic();
            v441 = new Class[2];
            v441[0] = Integer.TYPE;
            v441[1] = Long.TYPE;
            v448 = MethodType.methodType();
            v450 = new Object[3];
            v450[0] = v423;
            v450[1] = "y";
            v450[2] = v448;
            v514 = InternalUtil.invokeMethodHandle();
            v514 = InternalUtil.spreadOf();
            v456 = NewGlobalRef(v514);
            v514 = sub_46EF4360ED20(a1, 63318, v456);
        }
        v6 = new Object[2];
        v10 = Integer.valueOf();
        v6[0] = v10;
        v14 = Long.valueOf();
        v6[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v20 = v18.intValue();
        if (v20 < 0) {
            sub_46EF43746ED0(stack, v20);
            if (v510[3] >= 0x10) {
            }
            NativeSupport.raw(stack);
        } else {
            v25 = new Sm[v20];
            if (v25 != 0) {
                v25[0] = Sm.m;
                v25[1] = Sm.a;
                v25[2] = Sm.n;
                v25[3] = Sm.A;
                v25[4] = Sm.U;
                v25[5] = Sm.G;
                if (((int)(NativeSupport.raw(63320, v514))) == 0) {
                    v513 = Object.lookup();
                    return null;
                    v462 = new Class[3];
                    v465 = env;
                    NativeSupport.raw(a1, v462, 0, MethodHandles.Lookup.class);
                    v462[1] = String.class;
                    v462[2] = MethodType.class;
                    v470 = MethodType.methodType();
                    v513 = v513.findStatic();
                    v478 = new Class[2];
                    v478[0] = Integer.TYPE;
                    v478[1] = Long.TYPE;
                    v485 = MethodType.methodType();
                    v487 = new Object[3];
                    v487[0] = v513;
                    v487[1] = "y";
                    v487[2] = v485;
                    v514 = InternalUtil.invokeMethodHandle();
                    v514 = InternalUtil.spreadOf();
                    v493 = NewGlobalRef(v514);
                    v514 = sub_46EF4360ED20(a1, 63320, v493);
                }
                v45 = new Object[2];
                v49 = Integer.valueOf();
                v45[0] = v49;
                v53 = Long.valueOf();
                v45[1] = v53;
                v57 = InternalUtil.invokeSpread();
                v59 = v57.intValue();
                v25[v59] = Sm.N;
                if (((int)(NativeSupport.raw(63322, v514))) == 0) {
                    v512 = Object.lookup();
                    return null;
                    v65 = new Class[3];
                    v65[0] = MethodHandles.Lookup.class;
                    v65[1] = String.class;
                    v65[2] = MethodType.class;
                    v71 = MethodType.methodType();
                    v513 = v512.findStatic();
                    v80 = new Class[2];
                    v80[0] = Integer.TYPE;
                    v80[1] = Long.TYPE;
                    v87 = MethodType.methodType();
                    v89 = new Object[3];
                    v89[0] = v512;
                    v89[1] = "y";
                    v89[2] = v87;
                    v514 = InternalUtil.invokeMethodHandle();
                    v514 = InternalUtil.spreadOf();
                    v95 = NewGlobalRef(v514);
                    v514 = sub_46EF4360ED20(a1, 63322, v95);
                }
                v97 = new Object[2];
                v101 = Integer.valueOf();
                v97[0] = v101;
                v105 = Long.valueOf();
                v97[1] = v105;
                v109 = InternalUtil.invokeSpread();
                v111 = v109.intValue();
                v25[v111] = Sm.o;
                if (((int)(NativeSupport.raw(63323, v514))) == 0) {
                    v512 = Object.lookup();
                    return null;
                    v117 = new Class[3];
                    v117[0] = MethodHandles.Lookup.class;
                    v117[1] = String.class;
                    v117[2] = MethodType.class;
                    v123 = MethodType.methodType();
                    v513 = v512.findStatic();
                    v131 = new Class[2];
                    v131[0] = Integer.TYPE;
                    v131[1] = Long.TYPE;
                    v138 = MethodType.methodType();
                    v140 = new Object[3];
                    v140[0] = v512;
                    v140[1] = "y";
                    v140[2] = v138;
                    v514 = InternalUtil.invokeMethodHandle();
                    v514 = InternalUtil.spreadOf();
                    v146 = NewGlobalRef(v514);
                    v514 = sub_46EF4360ED20(a1, 63323, v146);
                }
                v148 = new Object[2];
                v152 = Integer.valueOf();
                v148[0] = v152;
                v156 = Long.valueOf();
                v148[1] = v156;
                v160 = InternalUtil.invokeSpread();
                v162 = v160.intValue();
                v25[v162] = Sm.d;
                if (((int)(NativeSupport.raw(63325, v514))) == 0) {
                    v512 = Object.lookup();
                    return null;
                    v168 = new Class[3];
                    v168[0] = MethodHandles.Lookup.class;
                    v168[1] = String.class;
                    v168[2] = MethodType.class;
                    v174 = MethodType.methodType();
                    v513 = v512.findStatic();
                    v182 = new Class[2];
                    v182[0] = Integer.TYPE;
                    v182[1] = Long.TYPE;
                    v189 = MethodType.methodType();
                    v191 = new Object[3];
                    v191[0] = v512;
                    v191[1] = "y";
                    v191[2] = v189;
                    v514 = InternalUtil.invokeMethodHandle();
                    v514 = InternalUtil.spreadOf();
                    v197 = NewGlobalRef(v514);
                    v514 = sub_46EF4360ED20(a1, 63325, v197);
                }
                v199 = new Object[2];
                v203 = Integer.valueOf();
                v199[0] = v203;
                v207 = Long.valueOf();
                v199[1] = v207;
                v211 = InternalUtil.invokeSpread();
                v213 = v211.intValue();
                v25[v213] = Sm.t;
                if (((int)(NativeSupport.raw(63328, v514))) == 0) {
                    v512 = Object.lookup();
                    return null;
                    v219 = new Class[3];
                    v219[0] = MethodHandles.Lookup.class;
                    v219[1] = String.class;
                    v219[2] = MethodType.class;
                    v225 = MethodType.methodType();
                    v513 = v512.findStatic();
                    v233 = new Class[2];
                    v233[0] = Integer.TYPE;
                    v233[1] = Long.TYPE;
                    v240 = MethodType.methodType();
                    v242 = new Object[3];
                    v242[0] = v512;
                    v242[1] = "y";
                    v242[2] = v240;
                    v514 = InternalUtil.invokeMethodHandle();
                    v514 = InternalUtil.spreadOf();
                    v248 = NewGlobalRef(v514);
                    v514 = sub_46EF4360ED20(a1, 63328, v248);
                }
                v250 = new Object[2];
                v254 = Integer.valueOf();
                v250[0] = v254;
                v258 = Long.valueOf();
                v250[1] = v258;
                v262 = InternalUtil.invokeSpread();
                v264 = v262.intValue();
                v25[v264] = Sm.z;
                if (((int)(NativeSupport.raw(63330, v514))) == 0) {
                    v512 = Object.lookup();
                    return null;
                    v270 = new Class[3];
                    v270[0] = MethodHandles.Lookup.class;
                    v270[1] = String.class;
                    v270[2] = MethodType.class;
                    v276 = MethodType.methodType();
                    v513 = v512.findStatic();
                    v284 = new Class[2];
                    v284[0] = Integer.TYPE;
                    v284[1] = Long.TYPE;
                    v291 = MethodType.methodType();
                    v293 = new Object[3];
                    v293[0] = v512;
                    v293[1] = "y";
                    v293[2] = v291;
                    v514 = InternalUtil.invokeMethodHandle();
                    v514 = InternalUtil.spreadOf();
                    v299 = NewGlobalRef(v514);
                    v514 = sub_46EF4360ED20(a1, 63330, v299);
                }
                v301 = new Object[2];
                v305 = Integer.valueOf();
                v301[0] = v305;
                v309 = Long.valueOf();
                v301[1] = v309;
                v313 = InternalUtil.invokeSpread();
                v315 = v313.intValue();
                v25[v315] = Sm.l;
                if (((int)(NativeSupport.raw(63333, v514))) == 0) {
                    v512 = Object.lookup();
                    return null;
                    v321 = new Class[3];
                    v321[0] = MethodHandles.Lookup.class;
                    v321[1] = String.class;
                    v321[2] = MethodType.class;
                    v327 = MethodType.methodType();
                    v513 = v512.findStatic();
                    v335 = new Class[2];
                    v335[0] = Integer.TYPE;
                    v335[1] = Long.TYPE;
                    v342 = MethodType.methodType();
                    v344 = new Object[3];
                    v344[0] = v512;
                    v344[1] = "y";
                    v344[2] = v342;
                    v514 = InternalUtil.invokeMethodHandle();
                    v514 = InternalUtil.spreadOf();
                    v350 = NewGlobalRef(v514);
                    v514 = sub_46EF4360ED20(a1, 63333, v350);
                }
                v352 = new Object[2];
                v356 = Integer.valueOf();
                v352[0] = v356;
                v360 = Long.valueOf();
                v352[1] = v360;
                v364 = InternalUtil.invokeSpread();
                v366 = v364.intValue();
                v25[v366] = Sm.F;
                if (((int)(NativeSupport.raw(63335, v514))) == 0) {
                    v512 = Object.lookup();
                    return null;
                    v372 = new Class[3];
                    v372[0] = MethodHandles.Lookup.class;
                    v372[1] = String.class;
                    v372[2] = MethodType.class;
                    v378 = MethodType.methodType();
                    v513 = v512.findStatic();
                    v386 = new Class[2];
                    v386[0] = Integer.TYPE;
                    v386[1] = Long.TYPE;
                    v393 = MethodType.methodType();
                    v395 = new Object[3];
                    v395[0] = v512;
                    v395[1] = "y";
                    v395[2] = v393;
                    v514 = InternalUtil.invokeMethodHandle();
                    v514 = InternalUtil.spreadOf();
                    v401 = NewGlobalRef(v514);
                    v514 = sub_46EF4360ED20(a1, 63335, v401);
                }
                v403 = new Object[2];
                v407 = Integer.valueOf();
                v403[0] = v407;
                v411 = Long.valueOf();
                v403[1] = v411;
                v415 = InternalUtil.invokeSpread();
                v417 = v415.intValue();
                v25[v417] = Sm.c;
            }
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef4015a940  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef4015a950  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef4015b0e0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x25E2;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (Sm.g == 0) {
            // goto LABEL_206;
        }
        v158 = Sm.g.get(v9);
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
        if (Sm.e == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= Sm.e.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(Sm.e, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(Sm.e, v40, 2);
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
        if (Sm.h == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = Sm.h.get(v158);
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
            if (((int)(NativeSupport.raw(63345, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 63345, v119);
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
            if (((int)(NativeSupport.raw(63348, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 63348, v125);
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
                        if (((int)(NativeSupport.raw(63351, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x6D0053002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 63351, v155);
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
            if (Sm.class == 0) {
                // goto LABEL_185;
            }
            if (Sm.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (Sm.h == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, Sm.class, Sm.h);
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
        if (Sm.g == 0) {
            // goto LABEL_206;
        }
        v158 = Sm.g.putIfAbsent(v9);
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

    // native EA: 0x46ef4015d3f0  ((IJIIJ)I)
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

    // native EA: 0x46ef4015d4f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = Sm.a(v73);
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

    // native EA: 0x46ef4015e0f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Sm.class == 0) {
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
        if (((int)(NativeSupport.raw(63353, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 63353, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(63354, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 63354, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(63355, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 63355, v86);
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

    // native EA: 0x46ef40165a80  ((JJ)I)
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
        if (Sm.class == 0) {
            // goto LABEL_138;
        }
        if (Sm.k == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Sm.k == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Sm.k.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Sm.k[0] != 0) {
            // goto LABEL_7;
        }
        if (Sm.class == 0) {
            // goto LABEL_138;
        }
        if (Sm.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Sm.i == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Sm.i.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Sm.i[0] != 0) && ((Sm.i[0] instanceof String) != 0)) {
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
                    v62 = ((-59) + ((v5 >> 35) & 0x7F)) + ((((-59) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Sm.i[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Sm.i[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Sm.i[0].toCharArray();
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
                        if (Sm.class == 0) {
                            break;
                        }
                        if (Sm.k == 0) {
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
                        if (Sm.k == 0) {
                            // goto LABEL_135;
                        }
                        Sm.k[(int)v6] = v50;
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

    // native EA: 0x46ef4015f360  (()V)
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
            long v274;
            long v275;
            long v276;
            long v277;
            long v278;
            long v279;
            long v280;
            long v281;
            long v282;
            long v283;
            long v284;
            long v285;
            long v286;
            long v287;
            long v288;
            long v289;
            long v290;
            long v291;
            long v292;
            long v293;
            long v294;
            long v295;
            long v296;
            long v297;
            long v298;
            long v299;
            long v300;
            long v301;
            long v302;
            long v303;
            long v304;
            long v305;
            long v306;
            long v307;
            long v308;
            long v309;
            long v310;
            long v311;
            long v312;
            long v313;
            long v314;
            long v315;
            long v316;
            long v317;
            long v318;
            long v319;
            long v320;
            long v321;
            long v322;
            long v323;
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
            long v334;
            long v335;
            Object[] v415 = new Object[4];
            Object[] v417 = new Object[4];
            Object[] v419 = new Object[5];
            Object[] v422 = new Object[5];
            Object[] v425 = new Object[5];
            Object[] v428 = new Object[5];
            Object[] v431 = new Object[5];
            Object[] v434 = new Object[5];
            Object[] v437 = new Object[5];
            Object[] v440 = new Object[5];
            Object[] v443 = new Object[5];
            Object[] v446 = new Object[5];
            Object[] v449 = new Object[5];
            Object[] v452 = new Object[5];
            Object[] v454 = new Object[5];
            Object[] v456 = new Object[5];
            Object[] v458 = new Object[5];
            Object[] v460 = new Object[5];
            Object[] v462 = new Object[5];
            Object[] v464 = new Object[5];
            Object[] v466 = new Object[5];
            Object[] v468 = new Object[5];
            Object[] v470 = new Object[5];
            Object[] v472 = new Object[5];
            Object[] v474 = new Object[5];
            Object[] v476 = new Object[5];
            Object[] v478 = new Object[5];
            Object[] v480 = new Object[5];
            Object[] v482 = new Object[5];
            Object[] v484 = new Object[5];
            Object[] v486 = new Object[5];
            Object[] v488 = new Object[5];
            Object[] v490 = new Object[5];
            Object[] v492 = new Object[5];
            Object[] v494 = new Object[5];
            Object[] v496 = new Object[5];
            Object[] v498 = new Object[5];
            Object[] v500 = new Object[5];
            Object[] v502 = new Object[5];
            Object[] v504 = new Object[5];
            Object[] v506 = new Object[5];
            Object[] v508 = new Object[8];
            Object[] v511 = new Object[8];
            Object[] v514 = new Object[8];
            Object[] v517 = new Object[4];
            Object[] v518 = new Object[6];
            Object[] v519 = new Object[8];
            Object[] v521 = new Object[6];
            Object[] v522 = new Object[6];
            Object[] v523 = new Object[14];

        if (((int)(NativeSupport.raw(63359, v335))) != 0) {
            if (Sm.i != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x2900200022007D);
            v335 = v35.intern();
            v37 = NewGlobalRef(v335);
            v335 = sub_46EF4360ED20(env, 63359, v37);
            if (Sm.i != 0) {
                // label LABEL_7:
                Sm.i[0] = v335;
                if (((int)(NativeSupport.raw(63360, v334))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v39 = NativeSupport.newString(&0x4F00790032007A);
                    v334 = v39.intern();
                    v41 = NewGlobalRef(v334);
                    v334 = sub_46EF4360ED20(env, 63360, v41);
                }
                Sm.i[1] = v334;
                if (((int)(NativeSupport.raw(63362, v333))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v42 = NativeSupport.newString(&0x3E007F00590026);
                    v333 = v42.intern();
                    v44 = NewGlobalRef(v333);
                    v333 = sub_46EF4360ED20(env, 63362, v44);
                }
                Sm.i[2] = v333;
                if (((int)(NativeSupport.raw(63363, v332))) != 0) {
                } else {
                    __rdtsc();
                    v45 = NativeSupport.newString(&0x60074007A0052);
                    v332 = v45.intern();
                    v47 = NewGlobalRef(v332);
                    v332 = sub_46EF4360ED20(env, 63363, v47);
                }
                Sm.i[3] = v332;
                if (((int)(NativeSupport.raw(63364, v331))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v48 = NativeSupport.newString(&0x9007100030017);
                    v331 = v48.intern();
                    v50 = NewGlobalRef(v331);
                    v331 = sub_46EF4360ED20(env, 63364, v50);
                }
                Sm.i[4] = v331;
                if (((int)(NativeSupport.raw(63366, v330))) != 0) {
                } else {
                    __rdtsc();
                    v51 = NativeSupport.newString(&0x5C001900130012);
                    v330 = v51.intern();
                    v53 = NewGlobalRef(v330);
                    v330 = sub_46EF4360ED20(env, 63366, v53);
                }
                Sm.i[5] = v330;
                if (((int)(NativeSupport.raw(63367, v329))) != 0) {
                } else {
                    __rdtsc();
                    v54 = NativeSupport.newString(&0x380060006F0049);
                    v329 = v54.intern();
                    v56 = NewGlobalRef(v329);
                    v329 = sub_46EF4360ED20(env, 63367, v56);
                }
                Sm.i[6] = v329;
                if (((int)(NativeSupport.raw(63369, v328))) != 0) {
                } else {
                    __rdtsc();
                    v57 = NativeSupport.newString(&0x40005000370035);
                    v328 = v57.intern();
                    v59 = NewGlobalRef(v328);
                    v328 = sub_46EF4360ED20(env, 63369, v59);
                }
                Sm.i[7] = v328;
                Sm.i[8] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(63370, v327))) != 0) {
                    if (Sm.k != 0) {
                        // label LABEL_38:
                        Sm.k[8] = v327;
                        if (((int)(NativeSupport.raw(63371, v326))) != 0) {
                        } else {
                            __rdtsc();
                            v63 = NativeSupport.newString(&0x140032001D0068);
                            v326 = v63.intern();
                            v65 = NewGlobalRef(v326);
                            v326 = sub_46EF4360ED20(env, 63371, v65);
                        }
                        Sm.i[9] = v326;
                        if (((int)(NativeSupport.raw(63372, v325))) != 0) {
                        } else {
                            __rdtsc();
                            v66 = NativeSupport.newString(&0x3C0057003A0051);
                            v325 = v66.intern();
                            v68 = NewGlobalRef(v325);
                            v325 = sub_46EF4360ED20(env, 63372, v68);
                        }
                        Sm.i[10] = v325;
                        Sm.i[11] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(63373, v324))) != 0) {
                            if (Sm.k != 0) {
                                // goto LABEL_54;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v69 = NativeSupport.newString(stack);
                            v324 = v69.intern();
                            v71 = NewGlobalRef(v324);
                            v324 = sub_46EF4360ED20(env, 63373, v71);
                            if (Sm.k != 0) {
                                // label LABEL_54:
                                Sm.k[11] = v324;
                                if (((int)(NativeSupport.raw(63374, v323))) != 0) {
                                } else {
                                    __rdtsc();
                                    v72 = NativeSupport.newString(&0x11004C00270074);
                                    v323 = v72.intern();
                                    v74 = NewGlobalRef(v323);
                                    v323 = sub_46EF4360ED20(env, 63374, v74);
                                }
                                Sm.i[12] = v323;
                                if (((int)(NativeSupport.raw(63375, v322))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v75 = NativeSupport.newString(stack);
                                    v322 = v75.intern();
                                    v77 = NewGlobalRef(v322);
                                    v322 = sub_46EF4360ED20(env, 63375, v77);
                                }
                                Sm.i[13] = v322;
                                if (((int)(NativeSupport.raw(63376, v321))) != 0) {
                                } else {
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&0x5500040055001D);
                                    v321 = v78.intern();
                                    v80 = NewGlobalRef(v321);
                                    v321 = sub_46EF4360ED20(env, 63376, v80);
                                }
                                Sm.i[14] = v321;
                                if (((int)(NativeSupport.raw(63377, v320))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x2D002D00030075);
                                    v320 = v81.intern();
                                    v83 = NewGlobalRef(v320);
                                    v320 = sub_46EF4360ED20(env, 63377, v83);
                                }
                                Sm.i[15] = v320;
                                if (((int)(NativeSupport.raw(63378, v319))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v85 = NativeSupport.newString(stack);
                                    v319 = v85.intern();
                                    v87 = NewGlobalRef(v319);
                                    v319 = sub_46EF4360ED20(env, 63378, v87);
                                }
                                Sm.i[16] = v319;
                                if (((int)(NativeSupport.raw(63380, v318))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v89 = NativeSupport.newString(stack);
                                    v318 = v89.intern();
                                    v91 = NewGlobalRef(v318);
                                    v318 = sub_46EF4360ED20(env, 63380, v91);
                                }
                                Sm.i[17] = v318;
                                if (((int)(NativeSupport.raw(63381, v317))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v93 = NativeSupport.newString(stack);
                                    v317 = v93.intern();
                                    v95 = NewGlobalRef(v317);
                                    v317 = sub_46EF4360ED20(env, 63381, v95);
                                }
                                Sm.i[18] = v317;
                                if (((int)(NativeSupport.raw(63382, v316))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v97 = NativeSupport.newString(stack);
                                    v316 = v97.intern();
                                    v99 = NewGlobalRef(v316);
                                    v316 = sub_46EF4360ED20(env, 63382, v99);
                                }
                                Sm.i[19] = v316;
                                if (((int)(NativeSupport.raw(63384, v315))) != 0) {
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
                                    v101 = NativeSupport.newString(stack);
                                    v315 = v101.intern();
                                    v103 = NewGlobalRef(v315);
                                    v315 = sub_46EF4360ED20(env, 63384, v103);
                                }
                                Sm.i[20] = v315;
                                if (((int)(NativeSupport.raw(63385, v314))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v105 = NativeSupport.newString(stack);
                                    v314 = v105.intern();
                                    v107 = NewGlobalRef(v314);
                                    v314 = sub_46EF4360ED20(env, 63385, v107);
                                }
                                Sm.i[21] = v314;
                                if (((int)(NativeSupport.raw(63386, v313))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v109 = NativeSupport.newString(stack);
                                    v313 = v109.intern();
                                    v111 = NewGlobalRef(v313);
                                    v313 = sub_46EF4360ED20(env, 63386, v111);
                                }
                                Sm.i[22] = v313;
                                if (((int)(NativeSupport.raw(63387, v312))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v113 = NativeSupport.newString(stack);
                                    v312 = v113.intern();
                                    v115 = NewGlobalRef(v312);
                                    v312 = sub_46EF4360ED20(env, 63387, v115);
                                }
                                Sm.i[23] = v312;
                                if (((int)(NativeSupport.raw(63388, v311))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v117 = NativeSupport.newString(stack);
                                    v311 = v117.intern();
                                    v119 = NewGlobalRef(v311);
                                    v311 = sub_46EF4360ED20(env, 63388, v119);
                                }
                                Sm.i[24] = v311;
                                if (((int)(NativeSupport.raw(63389, v310))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v121 = NativeSupport.newString(stack);
                                    v310 = v121.intern();
                                    v123 = NewGlobalRef(v310);
                                    v310 = sub_46EF4360ED20(env, 63389, v123);
                                }
                                Sm.i[25] = v310;
                                if (((int)(NativeSupport.raw(63390, v309))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v125 = NativeSupport.newString(stack);
                                    v309 = v125.intern();
                                    v127 = NewGlobalRef(v309);
                                    v309 = sub_46EF4360ED20(env, 63390, v127);
                                }
                                Sm.i[26] = v309;
                                if (((int)(NativeSupport.raw(63391, v308))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v129 = NativeSupport.newString(stack);
                                    v308 = v129.intern();
                                    v131 = NewGlobalRef(v308);
                                    v308 = sub_46EF4360ED20(env, 63391, v131);
                                }
                                Sm.i[27] = v308;
                                if (((int)(NativeSupport.raw(63392, v307))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v133 = NativeSupport.newString(stack);
                                    v307 = v133.intern();
                                    v135 = NewGlobalRef(v307);
                                    v307 = sub_46EF4360ED20(env, 63392, v135);
                                }
                                Sm.i[28] = v307;
                                if (((int)(NativeSupport.raw(63393, v306))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v137 = NativeSupport.newString(stack);
                                    v306 = v137.intern();
                                    v139 = NewGlobalRef(v306);
                                    v306 = sub_46EF4360ED20(env, 63393, v139);
                                }
                                Sm.i[29] = v306;
                                if (((int)(NativeSupport.raw(63395, v305))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v141 = NativeSupport.newString(stack);
                                    v305 = v141.intern();
                                    v143 = NewGlobalRef(v305);
                                    v305 = sub_46EF4360ED20(env, 63395, v143);
                                }
                                Sm.i[30] = v305;
                                if (((int)(NativeSupport.raw(63396, v304))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v145 = NativeSupport.newString(stack);
                                    v304 = v145.intern();
                                    v147 = NewGlobalRef(v304);
                                    v304 = sub_46EF4360ED20(env, 63396, v147);
                                }
                                Sm.i[31] = v304;
                                if (((int)(NativeSupport.raw(63398, v303))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v149 = NativeSupport.newString(stack);
                                    v303 = v149.intern();
                                    v151 = NewGlobalRef(v303);
                                    v303 = sub_46EF4360ED20(env, 63398, v151);
                                }
                                Sm.i[32] = v303;
                                if (((int)(NativeSupport.raw(63399, v302))) != 0) {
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
                                    v153 = NativeSupport.newString(stack);
                                    v302 = v153.intern();
                                    v155 = NewGlobalRef(v302);
                                    v302 = sub_46EF4360ED20(env, 63399, v155);
                                }
                                Sm.i[33] = v302;
                                if (((int)(NativeSupport.raw(63401, v301))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v157 = NativeSupport.newString(stack);
                                    v301 = v157.intern();
                                    v159 = NewGlobalRef(v301);
                                    v301 = sub_46EF4360ED20(env, 63401, v159);
                                }
                                Sm.i[34] = v301;
                                if (((int)(NativeSupport.raw(63402, v300))) != 0) {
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
                                    v161 = NativeSupport.newString(stack);
                                    v300 = v161.intern();
                                    v163 = NewGlobalRef(v300);
                                    v300 = sub_46EF4360ED20(env, 63402, v163);
                                }
                                Sm.i[35] = v300;
                                if (((int)(NativeSupport.raw(63404, v299))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v165 = NativeSupport.newString(stack);
                                    v299 = v165.intern();
                                    v167 = NewGlobalRef(v299);
                                    v299 = sub_46EF4360ED20(env, 63404, v167);
                                }
                                Sm.i[36] = v299;
                                if (((int)(NativeSupport.raw(63405, v298))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v169 = NativeSupport.newString(stack);
                                    v298 = v169.intern();
                                    v171 = NewGlobalRef(v298);
                                    v298 = sub_46EF4360ED20(env, 63405, v171);
                                }
                                Sm.i[37] = v298;
                                if (((int)(NativeSupport.raw(63406, v297))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v173 = NativeSupport.newString(stack);
                                    v297 = v173.intern();
                                    v175 = NewGlobalRef(v297);
                                    v297 = sub_46EF4360ED20(env, 63406, v175);
                                }
                                Sm.i[38] = v297;
                                if (((int)(NativeSupport.raw(63407, v296))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v177 = NativeSupport.newString(stack);
                                    v296 = v177.intern();
                                    v179 = NewGlobalRef(v296);
                                    v296 = sub_46EF4360ED20(env, 63407, v179);
                                }
                                Sm.i[39] = v296;
                                if (((int)(NativeSupport.raw(63408, v295))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v181 = NativeSupport.newString(stack);
                                    v295 = v181.intern();
                                    v183 = NewGlobalRef(v295);
                                    v295 = sub_46EF4360ED20(env, 63408, v183);
                                }
                                Sm.i[40] = v295;
                                if (((int)(NativeSupport.raw(63409, v294))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v185 = NativeSupport.newString(stack);
                                    v294 = v185.intern();
                                    v187 = NewGlobalRef(v294);
                                    v294 = sub_46EF4360ED20(env, 63409, v187);
                                }
                                Sm.i[41] = v294;
                                if (((int)(NativeSupport.raw(63410, v293))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v189 = NativeSupport.newString(stack);
                                    v293 = v189.intern();
                                    v191 = NewGlobalRef(v293);
                                    v293 = sub_46EF4360ED20(env, 63410, v191);
                                }
                                Sm.i[42] = v293;
                                if (((int)(NativeSupport.raw(63413, v292))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v193 = NativeSupport.newString(stack);
                                    v292 = v193.intern();
                                    v195 = NewGlobalRef(v292);
                                    v292 = sub_46EF4360ED20(env, 63413, v195);
                                }
                                Sm.i[43] = v292;
                                if (((int)(NativeSupport.raw(63415, v291))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v197 = NativeSupport.newString(stack);
                                    v291 = v197.intern();
                                    v199 = NewGlobalRef(v291);
                                    v291 = sub_46EF4360ED20(env, 63415, v199);
                                }
                                Sm.i[44] = v291;
                                if (((int)(NativeSupport.raw(63416, v290))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v201 = NativeSupport.newString(stack);
                                    v290 = v201.intern();
                                    v203 = NewGlobalRef(v290);
                                    v290 = sub_46EF4360ED20(env, 63416, v203);
                                }
                                Sm.i[45] = v290;
                                if (((int)(NativeSupport.raw(63417, v289))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v205 = NativeSupport.newString(stack);
                                    v289 = v205.intern();
                                    v207 = NewGlobalRef(v289);
                                    v289 = sub_46EF4360ED20(env, 63417, v207);
                                }
                                Sm.i[46] = v289;
                                if (((int)(NativeSupport.raw(63418, v288))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v209 = NativeSupport.newString(stack);
                                    v288 = v209.intern();
                                    v211 = NewGlobalRef(v288);
                                    v288 = sub_46EF4360ED20(env, 63418, v211);
                                }
                                Sm.i[47] = v288;
                                if (((int)(NativeSupport.raw(63419, v287))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v213 = NativeSupport.newString(stack);
                                    v287 = v213.intern();
                                    v215 = NewGlobalRef(v287);
                                    v287 = sub_46EF4360ED20(env, 63419, v215);
                                }
                                Sm.i[48] = v287;
                                if (((int)(NativeSupport.raw(63420, v286))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v217 = NativeSupport.newString(stack);
                                    v286 = v217.intern();
                                    v219 = NewGlobalRef(v286);
                                    v286 = sub_46EF4360ED20(env, 63420, v219);
                                }
                                Sm.i[49] = v286;
                                if (((int)(NativeSupport.raw(63421, v285))) != 0) {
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
                                    v221 = NativeSupport.newString(stack);
                                    v285 = v221.intern();
                                    v223 = NewGlobalRef(v285);
                                    v285 = sub_46EF4360ED20(env, 63421, v223);
                                }
                                Sm.i[50] = v285;
                                if (((int)(NativeSupport.raw(63422, v284))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v225 = NativeSupport.newString(stack);
                                    v284 = v225.intern();
                                    v227 = NewGlobalRef(v284);
                                    v284 = sub_46EF4360ED20(env, 63422, v227);
                                }
                                Sm.i[51] = v284;
                                if (((int)(NativeSupport.raw(63423, v283))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v229 = NativeSupport.newString(stack);
                                    v283 = v229.intern();
                                    v231 = NewGlobalRef(v283);
                                    v283 = sub_46EF4360ED20(env, 63423, v231);
                                }
                                Sm.i[52] = v283;
                                if (((int)(NativeSupport.raw(63424, v282))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v233 = NativeSupport.newString(stack);
                                    v282 = v233.intern();
                                    v235 = NewGlobalRef(v282);
                                    v282 = sub_46EF4360ED20(env, 63424, v235);
                                }
                                Sm.i[53] = v282;
                                if (((int)(NativeSupport.raw(63425, v281))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v237 = NativeSupport.newString(stack);
                                    v281 = v237.intern();
                                    v239 = NewGlobalRef(v281);
                                    v281 = sub_46EF4360ED20(env, 63425, v239);
                                }
                                Sm.i[54] = v281;
                                if (((int)(NativeSupport.raw(63426, v280))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v241 = NativeSupport.newString(stack);
                                    v280 = v241.intern();
                                    v243 = NewGlobalRef(v280);
                                    v280 = sub_46EF4360ED20(env, 63426, v243);
                                }
                                Sm.i[55] = v280;
                                if (((int)(NativeSupport.raw(63427, v279))) != 0) {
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
                                    v245 = NativeSupport.newString(stack);
                                    v279 = v245.intern();
                                    v247 = NewGlobalRef(v279);
                                    v279 = sub_46EF4360ED20(env, 63427, v247);
                                }
                                Sm.i[56] = v279;
                                if (((int)(NativeSupport.raw(63428, v278))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v249 = NativeSupport.newString(stack);
                                    v278 = v249.intern();
                                    v251 = NewGlobalRef(v278);
                                    v278 = sub_46EF4360ED20(env, 63428, v251);
                                }
                                Sm.i[57] = v278;
                                if (((int)(NativeSupport.raw(63429, v277))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v253 = NativeSupport.newString(stack);
                                    v277 = v253.intern();
                                    v255 = NewGlobalRef(v277);
                                    v277 = sub_46EF4360ED20(env, 63429, v255);
                                }
                                Sm.i[58] = v277;
                                if (((int)(NativeSupport.raw(63430, v276))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v257 = NativeSupport.newString(stack);
                                    v276 = v257.intern();
                                    v259 = NewGlobalRef(v276);
                                    v276 = sub_46EF4360ED20(env, 63430, v259);
                                }
                                Sm.i[59] = v276;
                                if (((int)(NativeSupport.raw(63431, v275))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v261 = NativeSupport.newString(stack);
                                    v275 = v261.intern();
                                    v263 = NewGlobalRef(v275);
                                    v275 = sub_46EF4360ED20(env, 63431, v263);
                                }
                                Sm.i[60] = v275;
                                if (((int)(NativeSupport.raw(63432, v274))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v265 = NativeSupport.newString(stack);
                                    v274 = v265.intern();
                                    v267 = NewGlobalRef(v274);
                                    v274 = sub_46EF4360ED20(env, 63432, v267);
                                }
                                Sm.i[61] = v274;
                                if (((int)(NativeSupport.raw(63433, v273))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v269 = NativeSupport.newString(stack);
                                    v273 = v269.intern();
                                    v271 = NewGlobalRef(v273);
                                    v273 = sub_46EF4360ED20(env, 63433, v271);
                                }
                                Sm.i[62] = v273;
                                return;
                            }
                        }
                        // label LABEL_119:
                        return;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v60 = NativeSupport.newString(stack);
                    v327 = v60.intern();
                    v62 = NewGlobalRef(v327);
                    v327 = sub_46EF4360ED20(env, 63370, v62);
                    if (Sm.k != 0) {
                        // goto LABEL_38;
                    }
                }
                // goto LABEL_119;
            }
        }
        // goto LABEL_119;
    }

    // native EA: 0x46ef40166940  ((JJ)Ljava/lang/Class;)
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

        v53 = Sm.a(arg0);
        v54 = v53;
        if (Sm.i == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Sm.i.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Sm.i[0] == 0) || (v15 = Sm.i[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Sm.i[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Sm.class == 0) {
            // goto LABEL_41;
        }
        if (Sm.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Sm.k == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Sm.class, Sm.k);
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
        if (Sm.class == 0) {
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
        if (Sm.class == 0) {
            // goto LABEL_41;
        }
        if (Sm.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Sm.class, Sm.i);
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

    // native EA: 0x46ef40167120  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef401675a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Sm.class == 0) {
            // goto LABEL_4;
        }
        if (Sm.a == 0) {
            // goto LABEL_4;
        }
        v30 = Sm.a(arg0);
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
                if (Sm.class == 0) {
                    // goto LABEL_4;
                }
                if (Sm.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Sm.b(v30);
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

    // native EA: 0x46ef40167980  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Sm.class == 0) {
            // goto LABEL_4;
        }
        if (Sm.a == 0) {
            // goto LABEL_4;
        }
        v150 = Sm.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Sm.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Sm.i == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Sm.i.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Sm.i[0] != 0) {
            v16 = Sm.i[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Sm.k == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Sm.k == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Sm.k.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Sm.k[0] != 0) {
                        v150 = Sm.k[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Sm.k[0] != 0) {
                            v150 = Sm.k[0].substring(v151);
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
                            if (Sm.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Sm.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Sm.b(v150);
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
                            if (Sm.k[0] != 0) {
                                v150 = Sm.k[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Sm.k[0] != 0) {
                                    v150 = Sm.k[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Sm.k[0] != 0) {
                                        v150 = Sm.k[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Sm.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Sm.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Sm.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Sm.i == 0) {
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
                                                if (Sm.i == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Sm.i[(int)v151] = v124;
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
                                                        if (Sm.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Sm.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Sm.b(v150);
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
                                            if (Sm.k[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Sm.k[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(63379, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 63379, v94);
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
                                                if (((int)(NativeSupport.raw(63383, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 63383, v148);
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
                                            if (Sm.k[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Sm.k[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Sm.k[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Sm.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Sm.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Sm.b(&0x42FC53D8FE047);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Sm.k[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Sm.class == 0) {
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
        v108 = Sm.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Sm.i[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Sm.i[0].getKey();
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

    // native EA: 0x46ef40169960  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef4016a0e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Sm.class == 0) {
            // goto LABEL_4;
        }
        if (Sm.a == 0) {
            // goto LABEL_4;
        }
        v37 = Sm.a(arg0);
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
                if (Sm.class == 0) {
                    // goto LABEL_4;
                }
                if (Sm.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Sm.b(v37);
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

    // native EA: 0x46ef4016a540  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Sm.class == 0) {
            // goto LABEL_4;
        }
        if (Sm.a == 0) {
            // goto LABEL_4;
        }
        v315 = Sm.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Sm.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Sm.i == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Sm.i.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Sm.i[0] == 0) || (v16 = Sm.i[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Sm.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Sm.i[0] != 0) {
                v315 = Sm.i[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.k == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.k == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.k.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].substring(v316);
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
        if (Sm.class == 0) {
            // goto LABEL_4;
        }
        if (Sm.b == 0) {
            // goto LABEL_4;
        }
        v315 = Sm.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.k[0].substring(v316);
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
                if (Sm.class == 0) {
                    // goto LABEL_4;
                }
                if (Sm.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Sm.b(v315);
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
        if (Sm.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Sm.a == 0) {
                // goto LABEL_4;
            }
            v315 = Sm.a(&AbstractMap.SimpleImmutableEntry.k[0]);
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
            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.k[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(63394, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 63394, v105);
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
            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.k[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = Sm.b(&0x42FC53D8FE047);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.k[0].getInterfaces();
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
                            if (Sm.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Sm.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Sm.b(v315);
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
                        if (Sm.i == 0) {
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
                        if (Sm.i == 0) {
                            // goto LABEL_289;
                        }
                        Sm.i[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(63397, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 63397, v172);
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
                        if (((int)(NativeSupport.raw(63400, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 63400, v197);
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
                        if (Sm.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Sm.i[0].getName();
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
                        if (Sm.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Sm.i[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.k[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.k[0][0];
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
                                if (((int)(NativeSupport.raw(63403, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 63403, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.k[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.k[0].toString();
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
                        if (Sm.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Sm.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Sm.b(&0x42FC53D8FE047);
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
            if (Sm.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.i == 0) {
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
        if (Class.i == 0) {
            // goto LABEL_289;
        }
        Class.i[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef4016da60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 213)) > 0x27) || (, !(_bittest64(&0x9000000001, (int)(v139 + 43))))) {
            if (((int)v139) != 109) {
                if (Sm.class == 0) {
                    // goto LABEL_19;
                }
                if (Sm.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (Sm.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, Sm.class, Sm.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (Sm.i == 0) {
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
                v139 = NativeSupport.raw(a1, Sm.class, Sm.i);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (Sm.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, Sm.class, Sm.a, arg4);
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
                                    if (v139 == 198) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 114) {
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
        if (Sm.class == 0) {
            // goto LABEL_19;
        }
        if (Sm.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, Sm.class, Sm.c, arg4);
        v20 = env;
        if (Sm.i == 0) {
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
        v139 = NativeSupport.raw(a1, Sm.class, Sm.i);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (Sm.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, Sm.class, Sm.a, arg4);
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
                            case 213:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 249:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 252:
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
        if (((int)(NativeSupport.raw(63434, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 63434, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(63435, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 63435, v111);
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
        if (((int)(NativeSupport.raw(63436, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 63436, v114);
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

    // native EA: 0x46ef4016f880  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Sm.a(arg0);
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

    // native EA: 0x46ef4016ff00  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Sm.class == 0) {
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
        if (Sm.class == 0) {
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
        if (((int)(NativeSupport.raw(63411, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 63411, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(63412, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 63412, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(63414, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 63414, v79);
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
            super.<init>(v86, Sm.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef401710b0  (()V)
    // lift confidence: low
    private static void _c833540b2d37cd93ec30978436f0ba7c() {
        // assembly fallback; JNI calls observed: AllocObject x20, CallCharMethodA x2, CallNonvirtualVoidMethodA x19, CallObjectMethodA x11, CallStaticLongMethodA x1, CallStaticObjectMethodA x9, CallVoidMethodA x2, ExceptionCheck x539, GetArrayLength x66, GetObjectArrayElement x28, GetPrimitiveArrayCritical x24, GetStaticLongField x1, GetStaticObjectField x102, NewByteArray x6, NewGlobalRef x55, NewLongArray x1, NewObjectArray x179, NewString x11
        return;
    }

}
