package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/nn
public class nn {

    public static int E; // I
    public static int t; // I
    public static int U; // I
    public static int l; // I
    public static int N; // I
    public static int i; // I
    public static int k; // I
    private static float C; // F
    private static float M; // F
    private static float Z; // F
    private static float X; // F
    private static int q; // I
    private static String f; // Ljava/lang/String;
    private static String p; // Ljava/lang/String;
     HO m; // La/HO;
     Lu z; // La/Lu;
     LA h; // La/LA;
     Lu o; // La/Lu;
     L0 Q; // La/L0;
     LA I; // La/LA;
    public L2 u; // La/L2;
     LA O; // La/LA;
     HO W; // La/HO;
     L2 w; // La/L2;
     LA K; // La/LA;
     HO c; // La/HO;
     nz T; // La/nz;
     Lu s; // La/Lu;
     CEN G; // La/CEN;
    private Lu[] B; // [La/Lu;
    private HO[] R; // [La/HO;
    private Lu[] J; // [La/Lu;
     Lu Y; // La/Lu;
     LM e; // La/LM;
     LM V; // La/LM;
     LM x; // La/LM;
     LM g; // La/LM;
     LM P; // La/LM;
    private Map n; // Ljava/util/Map;
    private Map b; // Ljava/util/Map;
    private Map D; // Ljava/util/Map;
    private Map y; // Ljava/util/Map;
    private Map H; // Ljava/util/Map;
    private List L; // Ljava/util/List;
    private StringBuilder A; // Ljava/lang/StringBuilder;
    private AtomicBoolean j; // Ljava/util/concurrent/atomic/AtomicBoolean;
    private CNf a; // La/CNf;
    private String S; // Ljava/lang/String;
    private int v; // I
    private static mY F; // La/mY;
    private static long d; // J
    private static String[] r; // [Ljava/lang/String;
    private static ConcurrentMap ab; // Ljava/util/concurrent/ConcurrentMap;
    private static Map bb; // Ljava/util/Map;
    private static long[] cb; // [J
    private static ConcurrentMap db; // Ljava/util/concurrent/ConcurrentMap;
    private static Map eb; // Ljava/util/Map;
    private static Object[] fb; // [Ljava/lang/Object;
    private static String[] gb; // [Ljava/lang/String;

    public nn(Uj arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3d2ee080  (()V)
    // lift confidence: low
    public void v() {
            long v7;
            long v9;
            long v11;
            long v15;
            long v20;
            long v21;
            long v27;
            long v31;
            long v36;
            long v37;
            long v45;
            long v49;
            long v54;
            long v55;
            long v62;
            long v64;
            long v70;
            long v78;
            long v91;
            long v93;
            long v99;
            long v101;
            long v105;
            long v110;
            long v111;
            long v119;
            long v125;
            long v129;
            long v131;
            long v137;
            long v145;
            long v156;
            long v159;
            long v161;
            long v167;
            long v170;
            long v172;
            long v178;
            long v186;
            long v197;
            long v200;
            long v202;
            long v208;
            long v213;
            long v215;
            long v221;
            long v229;
            long v242;
            long v244;
            long v250;
            long v256;
            long v259;
            long v260;

        v7 = nn.d ^ 0x1021EEC0ED2B;
        v9 = nn.d ^ 0x6F364014EFE4;
        if (((int)(NativeSupport.raw(27530, v256))) == 0) {
            v129 = Object.lookup();
            return;
            v131 = new Class[3];
            v131[0] = MethodHandles.Lookup.class;
            v131[1] = String.class;
            v131[2] = MethodType.class;
            v137 = MethodType.methodType();
            return;
            v129.findStatic();
            v145 = new Class[4];
            v145[0] = Object.class;
            v145[1] = Boolean.TYPE;
            v156 = GetStaticObjectField(Long.class);
            v145[2] = v156;
            v145[3] = Long.TYPE;
            v159 = MethodType.methodType();
            v161 = new Object[3];
            v161[0] = v129;
            v161[1] = "\u00ec";
            v161[2] = v159;
            v256 = InternalUtil.invokeMethodHandle();
            v256 = InternalUtil.spreadOf();
            v167 = NewGlobalRef(v256);
            v256 = sub_46EF4360ED20(env, 27530, v167);
        }
        v11 = new Object[4];
        v11[0] = self.m;
        v15 = Boolean.valueOf();
        v11[1] = v15;
        v20 = Long.valueOf();
        v11[2] = v20;
        v21 = Long.valueOf();
        v11[3] = v21;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(27532, v256))) == 0) {
            v170 = Object.lookup();
            return;
            v172 = new Class[3];
            v172[0] = MethodHandles.Lookup.class;
            v172[1] = String.class;
            v172[2] = MethodType.class;
            v178 = MethodType.methodType();
            return;
            v170.findStatic();
            v186 = new Class[4];
            v186[0] = Object.class;
            v186[1] = Boolean.TYPE;
            v197 = GetStaticObjectField(Long.class);
            v186[2] = v197;
            v186[3] = Long.TYPE;
            v200 = MethodType.methodType();
            v202 = new Object[3];
            v202[0] = v170;
            v202[1] = "\u00ec";
            v202[2] = v200;
            v256 = InternalUtil.invokeMethodHandle();
            v256 = InternalUtil.spreadOf();
            v208 = NewGlobalRef(v256);
            v256 = sub_46EF4360ED20(env, 27532, v208);
        }
        v27 = new Object[4];
        v27[0] = self.c;
        v31 = Boolean.valueOf();
        v27[1] = v31;
        v36 = Long.valueOf();
        v27[2] = v36;
        v37 = Long.valueOf();
        v27[3] = v37;
        InternalUtil.invokeSpread();
        if (self.T == 0) {
            // goto LABEL_243;
        }
        self.T.I();
        if (((int)(NativeSupport.raw(27534, v256))) == 0) {
            v213 = Object.lookup();
            return;
            v215 = new Class[3];
            v215[0] = MethodHandles.Lookup.class;
            v215[1] = String.class;
            v215[2] = MethodType.class;
            v221 = MethodType.methodType();
            return;
            v259 = v213.findStatic();
            v229 = new Class[4];
            v229[0] = Object.class;
            v229[1] = Integer.TYPE;
            v229[2] = Long.TYPE;
            v229[3] = Long.TYPE;
            v242 = MethodType.methodType();
            v244 = new Object[3];
            v244[0] = v213;
            v244[1] = "\u00ec";
            v244[2] = v242;
            v256 = InternalUtil.invokeMethodHandle();
            v256 = InternalUtil.spreadOf();
            v250 = NewGlobalRef(v256);
            v256 = sub_46EF4360ED20(env, 27534, v250);
        }
        v45 = new Object[4];
        v45[0] = self.s;
        v49 = Integer.valueOf();
        v45[1] = v49;
        v54 = Long.valueOf();
        v45[2] = v54;
        v55 = Long.valueOf();
        v45[3] = v55;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(27537, v256))) == 0) {
            v62 = Object.lookup();
            return;
            v64 = new Class[3];
            v64[0] = MethodHandles.Lookup.class;
            v64[1] = String.class;
            v64[2] = MethodType.class;
            v70 = MethodType.methodType();
            return;
            v260 = v62.findStatic();
            v78 = new Class[4];
            v78[0] = Object.class;
            v78[1] = Float.TYPE;
            v78[2] = Long.TYPE;
            v78[3] = Long.TYPE;
            v91 = MethodType.methodType();
            v93 = new Object[3];
            v93[0] = v62;
            v93[1] = "\u00ec";
            v93[2] = v91;
            v256 = InternalUtil.invokeMethodHandle();
            v256 = InternalUtil.spreadOf();
            v99 = NewGlobalRef(v256);
            v256 = sub_46EF4360ED20(env, 27537, v99);
        }
        v101 = new Object[4];
        v101[0] = self.Q;
        v105 = Float.valueOf();
        v101[1] = v105;
        v110 = Long.valueOf();
        v101[2] = v110;
        v111 = Long.valueOf();
        v101[3] = v111;
        InternalUtil.invokeSpread();
        return;
        v119 = Long.valueOf(nn.d ^ 0x469AF9BC9F9);
        // [invalid target] nn.d ^ 0x469AF9BC9F9[0] = /*value unresolved*/ null;
        self.g(nn.d ^ 0x469AF9BC9F9);
        v125 = Long.valueOf(v7);
        v7[0] = /*value unresolved*/ null;
        self.W(v7);
        return;
        // goto LABEL_243;
        return;
        // label LABEL_243:
    }

    public void P() {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef3d2f1500  (([Ljava/lang/Object;)La/Lu;)
    // lift confidence: high
     Lu A(Object[] arg0) {
        if (self.B != 0) {
            if (self.B.length > 0) {
                return null;
            }
        }
    }

    // native EA: 0x46ef3d2f1670  (([Ljava/lang/Object;)La/Lu;)
    // lift confidence: high
     Lu h(Object[] arg0) {
        if (self.B != 0) {
            if (self.B.length > 1) {
                return null;
            }
        }
    }

    // native EA: 0x46ef3d2f17f0  (([Ljava/lang/Object;)La/Lu;)
    // lift confidence: high
     Lu j(Object[] arg0) {
        if (self.B != 0) {
            if (self.B.length > 2) {
                return null;
            }
        }
    }

    // native EA: 0x46ef3d2f1970  (([Ljava/lang/Object;)La/HO;)
    // lift confidence: high
     HO v(Object[] arg0) {
        if (self.R != 0) {
            if (self.R.length > 0) {
                return null;
            }
        }
    }

    // native EA: 0x46ef3d2f1ae0  (([Ljava/lang/Object;)La/HO;)
    // lift confidence: high
     HO y(Object[] arg0) {
        if (self.R != 0) {
            if (self.R.length > 1) {
                return null;
            }
        }
    }

    // native EA: 0x46ef3d2f1c60  (([Ljava/lang/Object;)La/HO;)
    // lift confidence: high
     HO p(Object[] arg0) {
        if (self.R != 0) {
            if (self.R.length > 2) {
                return null;
            }
        }
    }

    // native EA: 0x46ef3d2f1de0  (([Ljava/lang/Object;)La/HO;)
    // lift confidence: high
     HO L(Object[] arg0) {
        if (self.R != 0) {
            if (self.R.length > 3) {
                return null;
            }
        }
    }

    // native EA: 0x46ef3d2f1f60  (([Ljava/lang/Object;)La/Lu;)
    // lift confidence: high
     Lu a(Object[] arg0) {
        if (self.J != 0) {
            if (self.J.length > 0) {
                return null;
            }
        }
    }

    // native EA: 0x46ef3d2f20d0  (([Ljava/lang/Object;)La/Lu;)
    // lift confidence: high
     Lu J(Object[] arg0) {
        if (self.J != 0) {
            if (self.J.length > 1) {
                return null;
            }
        }
    }

    // native EA: 0x46ef3d2f2250  (([Ljava/lang/Object;)La/Lu;)
    // lift confidence: high
     Lu b(Object[] arg0) {
        if (self.J != 0) {
            if (self.J.length > 2) {
                return null;
            }
        }
    }

    // native EA: 0x46ef3d2f23d0  (([Ljava/lang/Object;)La/Lu;)
    // lift confidence: high
     Lu s(Object[] arg0) {
        if (self.J != 0) {
            if (self.J.length > 3) {
                return null;
            }
        }
    }

    // native EA: 0x46ef3d2f2550  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void C(Object[] arg0) {
            byte v8;
            long v11;
            long v17;
            long v22;
            long v23;
            long v24;
            long v28;
            byte v30;
            long v32;
            long v33;
            long v35;
            long v37;
            long v43;
            long v44;
            long v48;
            int v50;
            long v52;
            long v54;
            long v55;
            long v57;
            long v59;
            long v63;
            long v69;
            long v70;
            long v75;
            long v76;
            long v81;
            long v83;
            long v86;
            long v91;
            long v98;
            long v104;
            long v107;
            long v109;
            long v115;
            long v117;
            long v119;
            long v121;
            long v127;
            long v131;
            long v137;
            long v142;
            long v146;
            long v148;
            long v154;
            long v157;
            long v159;
            long v165;
            long v166;
            long v170;
            long v173;
            long v175;
            long v182;
            long v187;
            long v190;
            long v198;
            long v200;
            long v206;
            long v210;
            long v213;
            long v219;
            long v221;
            long v226;
            long v231;
            long v236;
            long v240;
            long v242;
            long v248;
            long v250;
            long v253;
            long v254;
            long v260;
            long v261;
            long v265;
            long v267;
            long v269;
            long v271;
            long v272;
            byte v274;
            long v276;
            long v279;
            long v280;
            long v284;
            long v286;
            long v291;
            long v292;
            long v297;
            long v299;
            long v303;
            long v305;
            long v311;
            long v314;
            long v319;
            long v325;
            long v326;
            long v331;
            long v332;
            long v335;
            long v339;
            long v345;
            long v346;
            long v353;
            long v358;
            long v360;
            long v366;
            long v368;
            long v375;
            long v380;
            long v385;
            long v388;
            long v390;
            long v396;
            long v399;
            long v403;
            long v409;
            long v410;
            long v416;
            long v418;
            long v425;
            long v433;
            long v436;
            long v445;
            long v447;
            long v453;
            long v457;
            long v459;
            long v466;
            long v471;
            long v474;
            long v483;
            long v485;
            long v492;
            long v494;
            long v500;
            long v508;
            long v513;
            long v518;
            long v521;
            long v523;
            long v529;
            long v532;
            long v538;
            long v549;
            long v550;
            long v551;
            long v552;
            long v554;

        if (arg0 == 0) {
            // goto LABEL_69;
        }
        if (arg0.length <= 0) {
            // goto LABEL_69;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_69:
            return;
        }
        if (arg0[0] == 0) {
            // label LABEL_145:
            return;
        }
        v11 = arg0[0].longValue();
        if (((int)(NativeSupport.raw(27546, v549))) == 0) {
            v81 = Object.lookup();
            return;
            v83 = new Class[3];
            v86 = env;
            NativeSupport.raw(a1, v83, 0, MethodHandles.Lookup.class);
            v83[1] = String.class;
            v83[2] = MethodType.class;
            v91 = MethodType.methodType();
            v81.findStatic();
            v98 = new Class[2];
            v104 = GetStaticObjectField(Long.class);
            v98[0] = v104;
            v98[1] = Long.TYPE;
            v107 = MethodType.methodType();
            v109 = new Object[3];
            v109[0] = v81;
            v109[1] = "X";
            v109[2] = v107;
            v549 = InternalUtil.invokeMethodHandle();
            v549 = InternalUtil.spreadOf();
            v115 = NewGlobalRef(v549);
            v549 = sub_46EF4360ED20(a1, 27546, v115);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = v11 ^ nn.d;
        v24 = Long.valueOf();
        v17[1] = v24;
        v28 = InternalUtil.invokeSpread();
        v30 = v28.booleanValue();
        if (self == 0) {
            v32 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_130;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
        }
        if (nn.class == 0) {
            // goto LABEL_100;
        }
        v32 = env;
        if (self.m == 0) {
            // goto LABEL_130;
        }
        v33 = NativeSupport.raw(a1, self, self.m);
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        if (((int)(NativeSupport.raw(27549, v549))) != 0) {
            // goto LABEL_29;
        }
        if (Object.class == 0) {
            // goto LABEL_100;
        }
        if (lookup == 0) {
            // goto LABEL_100;
        }
        v119 = Object.lookup();
        // goto LABEL_100;
        v35 = env;
        if (Class.class == 0) {
            // goto LABEL_177;
        }
        v121 = NativeSupport.raw(a1, 3, Class.class, 0);
        v35 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_177;
        }
        NativeSupport.raw(a1, v121, 0, MethodHandles.Lookup.class);
        v35 = env;
        if (String.class == 0) {
            // goto LABEL_177;
        }
        NativeSupport.raw(a1, v121, 1, String.class);
        v35 = env;
        if (MethodType.class == 0) {
            // goto LABEL_177;
        }
        NativeSupport.raw(a1, v121, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_100;
        }
        v127 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        if (nn.class == 0) {
            // goto LABEL_100;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_100;
        }
        v131 = env;
        if (self.findStatic == 0) {
            v117 = NativeSupport.raw(a1);
            // label LABEL_131:
            v157 = env;
            if ((NativeSupport.raw(a1, v117, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(27553, v549))) != 0) {
                    // label LABEL_134:
                    v159 = new Object[3];
                    v159[0] = v117;
                    v165 = Long.valueOf();
                    v159[1] = v165;
                    v166 = Long.valueOf();
                    v159[2] = v166;
                    v170 = InternalUtil.invokeSpread();
                    if (v170 != 0) {
                        // label LABEL_144:
                        Throw(v170);
                        return;
                    }
                    // goto LABEL_145;
                    return;
                }
                v173 = Object.lookup();
                return;
                v175 = new Class[3];
                v175[0] = MethodHandles.Lookup.class;
                v175[1] = String.class;
                v175[2] = MethodType.class;
                v182 = MethodType.methodType();
                return;
                v173.findStatic();
                return;
                v187 = new Class[3];
                v190 = env;
                NativeSupport.raw(a1, v187, 0, Object.class);
                v187[1] = Long.TYPE;
                v187[2] = Long.TYPE;
                v198 = MethodType.methodType();
                v200 = new Object[3];
                v200[0] = v173;
                v200[1] = "X";
                v200[2] = v198;
                v549 = InternalUtil.invokeMethodHandle();
                v549 = InternalUtil.spreadOf();
                v206 = NewGlobalRef(v549);
                // label LABEL_176:
                v549 = sub_46EF4360ED20(a1, 27553, v206);
                // goto LABEL_134;
            }
            // goto LABEL_435;
            // goto LABEL_434;
        }
        NativeSupport.raw(a1, "c");
        v119.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        if (Boolean.class == 0) {
            // goto LABEL_100;
        }
        v32 = env;
        if (Boolean.TYPE == 0) {
            // label LABEL_130:
            v117 = NativeSupport.raw(a1);
            // goto LABEL_131;
        }
        v551 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v35 = env;
        if (Class.class == 0) {
            // goto LABEL_177;
        }
        v137 = NativeSupport.raw(a1, 3, Class.class, 0);
        v35 = env;
        if (Object.class == 0) {
            // goto LABEL_177;
        }
        NativeSupport.raw(a1, v137, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_100:
            v117 = NativeSupport.exceptionOccurred();
            // goto LABEL_131;
        }
        v32 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_130;
        }
        v142 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v137[1] = v142;
        v137[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_100;
        }
        v146 = MethodType.class.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        v35 = env;
        if (Object.class == 0) {
            // goto LABEL_177;
        }
        v148 = NativeSupport.raw(a1, 3, Object.class, 0, v137, v127);
        v148[0] = v119;
        v148[1] = "\u00ec";
        v148[2] = v146;
        if (InternalUtil.class == 0) {
            // goto LABEL_100;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_100;
        }
        v549 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_100;
        }
        v549 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        v154 = NewGlobalRef(v549);
        v549 = sub_46EF4360ED20(a1, 27549, v154);
        // label LABEL_29:
        v35 = env;
        if (Object.class == 0) {
            // label LABEL_177:
            v117 = NativeSupport.raw(a1);
            // goto LABEL_131;
        }
        v37 = NativeSupport.raw(a1, 3, Object.class, 0);
        v37[0] = v33;
        if (Long.class == 0) {
            // goto LABEL_100;
        }
        if (Long.class == 0) {
            // goto LABEL_100;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_100;
        }
        v43 = Long.valueOf();
        v37[1] = v43;
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        v44 = Long.valueOf();
        v37[2] = v44;
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_100;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_100;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_100;
        }
        v48 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        if (Boolean.class == 0) {
            // goto LABEL_100;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_100;
        }
        v50 = v48.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        v52 = v50 == 0;
        if (v30 != 0) {
        }
        if (v23 <= 0) {
            // goto LABEL_275;
        }
        if (v30 == 0) {
            return;
        }
        if (self == 0) {
            v54 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_213;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_181;
            }
        }
        if (nn.class == 0) {
            // goto LABEL_181;
        }
        v54 = env;
        if (self.m == 0) {
            // goto LABEL_213;
        }
        v55 = NativeSupport.raw(a1, self, self.m);
        if (NativeSupport.hasException()) {
            // goto LABEL_181;
        }
        if (((int)(NativeSupport.raw(27555, v549))) != 0) {
            // goto LABEL_51;
        }
        if (Object.class == 0) {
            // goto LABEL_181;
        }
        if (lookup == 0) {
            // goto LABEL_181;
        }
        v550 = Object.lookup();
        // goto LABEL_181;
        v57 = env;
        if (Class.class == 0) {
            // goto LABEL_263;
        }
        v213 = NativeSupport.raw(a1, 3, Class.class, 0);
        v57 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_263;
        }
        NativeSupport.raw(a1, v213, 0, MethodHandles.Lookup.class);
        v57 = env;
        if (String.class == 0) {
            // goto LABEL_263;
        }
        NativeSupport.raw(a1, v213, 1, String.class);
        v57 = env;
        if (MethodType.class == 0) {
            // goto LABEL_263;
        }
        NativeSupport.raw(a1, v213, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_181;
        }
        v219 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_181;
        }
        // goto LABEL_181;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_181;
        }
        v221 = env;
        if (self.findStatic == 0) {
            v210 = NativeSupport.raw(a1);
            // label LABEL_214:
            v250 = env;
            if ((NativeSupport.raw(a1, v210, Pl.class)) == 0) {
                if ((v210 instanceof Pl) != 0) {
                    // label LABEL_405:
                    if (((int)(NativeSupport.raw(27567, v549))) != 0) {
                        // goto LABEL_134;
                    }
                    v457 = Object.lookup();
                    return;
                    v459 = new Class[3];
                    v459[0] = MethodHandles.Lookup.class;
                    v459[1] = String.class;
                    v459[2] = MethodType.class;
                    v466 = MethodType.methodType();
                    return;
                    v550 = v457.findStatic();
                    return;
                    v471 = new Class[3];
                    v474 = env;
                    NativeSupport.raw(a1, v471, 0, Object.class);
                    v471[1] = Long.TYPE;
                    v471[2] = Long.TYPE;
                    v483 = MethodType.methodType();
                    v485 = new Object[3];
                    v485[0] = v457;
                    v485[1] = "X";
                    v485[2] = v483;
                    v549 = InternalUtil.invokeMethodHandle();
                    v549 = InternalUtil.spreadOf();
                    v206 = NewGlobalRef(v549);
                    // goto LABEL_176;
                }
                // label LABEL_435:
                Throw(v210);
                return;
            }
            // label LABEL_216:
            if (((int)(NativeSupport.raw(27561, v549))) != 0) {
                // goto LABEL_217;
            }
            if (Object.class == 0) {
                // goto LABEL_402;
            }
            if (lookup == 0) {
                // goto LABEL_402;
            }
            v271 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_233;
            }
            // label LABEL_402:
            v269 = NativeSupport.exceptionOccurred();
            // goto LABEL_403;
            v253 = env;
            if (Class.class == 0) {
                // goto LABEL_467;
            }
            v276 = NativeSupport.raw(a1, 3, Class.class, 0);
            v253 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_467;
            }
            NativeSupport.raw(a1, v276, 0, MethodHandles.Lookup.class);
            v279 = env;
            NativeSupport.raw(a1, v276, 2, v280);
            if (methodType == 0) {
                // goto LABEL_233;
            }
            v284 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_233;
            }
            // goto LABEL_233;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_233;
            }
            v286 = env;
            v538 = NativeSupport.raw(a1, "c");
            v271.findStatic();
            if (Pl.class == 0) {
                v170 = NativeSupport.exceptionOccurred();
                // goto LABEL_144;
            }
            v291 = env;
            v292 = NativeSupport.raw(a1, 3, Class.class, 0, v538, v284, MethodHandles.Lookup.class);
            v291 = env;
            NativeSupport.raw(a1, v292, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_262;
            }
            v297 = env;
            if (Long.TYPE == 0) {
                v311 = NativeSupport.raw(a1);
                // goto LABEL_476;
            }
            v299 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v292[1] = v299;
            v292[2] = Long.TYPE;
            // label LABEL_262:
            // label LABEL_476:
            v314 = env;
            // goto LABEL_274;
            v291 = env;
            v305 = NativeSupport.raw(a1, 3, Object.class, 0, v292);
            v305[0] = v271;
            v305[1] = "X";
            v305[2] = v303;
            v549 = InternalUtil.invokeMethodHandle();
            v549 = InternalUtil.spreadOf();
            v532 = NewGlobalRef(v549);
            v549 = sub_46EF4360ED20(a1, 27561, v532);
            // label LABEL_217:
            v253 = env;
            v254 = NativeSupport.raw(a1, 3, Object.class, 0);
            v254[0] = v311;
            if (Long.class == 0) {
                // goto LABEL_402;
            }
            if (Long.class == 0) {
                // goto LABEL_402;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_402;
            }
            v260 = Long.valueOf();
            v254[1] = v260;
            if (NativeSupport.hasException()) {
                // goto LABEL_402;
            }
            v261 = Long.valueOf();
            v254[2] = v261;
            if (NativeSupport.hasException()) {
                // goto LABEL_402;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_402;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_402;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_402;
            }
            v265 = InternalUtil.invokeSpread();
            v267 = env;
            if (NativeSupport.hasException()) {
                // label LABEL_227:
                v269 = NativeSupport.raw(a1);
                // goto LABEL_403;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_402;
            }
            if (v265 != 0) {
                Throw(v265);
                // goto LABEL_402;
            }
            // label LABEL_468:
            v331 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_402;
            // goto LABEL_470;
            // label LABEL_467:
            v269 = NativeSupport.raw(a1);
            // goto LABEL_403;
            // goto LABEL_262;
            v311 = NativeSupport.raw(a1);
            // goto LABEL_476;
            // label LABEL_233:
            v272 = NativeSupport.exceptionOccurred();
            // goto LABEL_234;
            v272 = NativeSupport.raw(a1);
            // label LABEL_234:
            v157 = env;
            v274 = NativeSupport.raw(a1, v272, Pl.class);
            // goto LABEL_236;
            // goto LABEL_434;
            // label LABEL_286:
            NativeSupport.raw(a1);
            // goto LABEL_435;
        }
        NativeSupport.raw(a1, "c");
        v552 = Pl.class.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_181;
        }
        if (Void.class == 0) {
            // goto LABEL_181;
        }
        v54 = env;
        if (Void.TYPE == 0) {
            // label LABEL_213:
            v210 = NativeSupport.raw(a1);
            // goto LABEL_214;
        }
        v554 = NativeSupport.raw(a1, Void.class, Void.TYPE);
        v57 = env;
        if (Class.class == 0) {
            // goto LABEL_263;
        }
        v226 = NativeSupport.raw(a1, 4, Class.class, 0);
        v57 = env;
        if (Object.class == 0) {
            // goto LABEL_263;
        }
        NativeSupport.raw(a1, v226, 0, Object.class);
        if (Boolean.class == 0) {
            // label LABEL_181:
            v210 = NativeSupport.exceptionOccurred();
            // goto LABEL_214;
        }
        v54 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_213;
        }
        v231 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v226[1] = v231;
        if (Long.class == 0) {
            // goto LABEL_181;
        }
        v54 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_213;
        }
        v236 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v226[2] = v236;
        v226[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_181;
        }
        v240 = MethodType.class.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_181;
        }
        v57 = env;
        if (Object.class == 0) {
            // goto LABEL_263;
        }
        v242 = NativeSupport.raw(a1, 3, Object.class, 0, v226, v219);
        v242[0] = Pl.class;
        v242[1] = "\u00ec";
        v242[2] = v240;
        if (InternalUtil.class == 0) {
            // goto LABEL_181;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_181;
        }
        v549 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_181;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_181;
        }
        v549 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_181;
        }
        v248 = NewGlobalRef(v549);
        v549 = sub_46EF4360ED20(a1, 27555, v248);
        // label LABEL_51:
        v57 = env;
        if (Object.class == 0) {
            // label LABEL_263:
            v210 = NativeSupport.raw(a1);
            // goto LABEL_214;
        }
        v59 = NativeSupport.raw(a1, 4, Object.class, 0);
        v59[0] = v55;
        if (Boolean.class == 0) {
            // goto LABEL_181;
        }
        if (Boolean.class == 0) {
            // goto LABEL_181;
        }
        if (Boolean.valueOf == 0) {
            // goto LABEL_181;
        }
        v63 = Boolean.valueOf();
        v59[1] = v63;
        if (NativeSupport.hasException()) {
            // goto LABEL_181;
        }
        if (Long.class == 0) {
            // goto LABEL_181;
        }
        if (Long.class == 0) {
            // goto LABEL_181;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_270;
        }
        v69 = Long.valueOf();
        v59[2] = v69;
        if (NativeSupport.hasException()) {
            // goto LABEL_270;
        }
        v70 = Long.valueOf();
        v59[3] = v70;
        if (NativeSupport.hasException()) {
            // goto LABEL_270;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_270;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_270;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_270;
        }
        InternalUtil.invokeSpread();
        v75 = env;
        if (NativeSupport.hasException()) {
            v76 = NativeSupport.raw(a1);
            // goto LABEL_271;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // label LABEL_270:
            v76 = NativeSupport.exceptionOccurred();
            // label LABEL_271:
            v250 = env;
            if ((NativeSupport.raw(a1, v76, Pl.class)) == 0) {
                v314 = env;
                // label LABEL_274:
                v274 = NativeSupport.raw(a1, v76, Pl.class);
                // label LABEL_236:
                if (v274 == 0) {
                    // goto LABEL_435;
                }
                // goto LABEL_405;
            }
            // goto LABEL_216;
            // goto LABEL_286;
        }
        // label LABEL_275:
        if (v52 == 0) {
            if (self == 0) {
                v331 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_470;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_402;
                }
            }
            if (nn.class == 0) {
                // goto LABEL_402;
            }
            v331 = env;
            if (self.c == 0) {
                // goto LABEL_470;
            }
            v332 = NativeSupport.raw(a1, self, self.c);
            if (NativeSupport.hasException()) {
                // goto LABEL_402;
            }
            if (((int)(NativeSupport.raw(27564, v549))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_402;
                }
                if (lookup == 0) {
                    // goto LABEL_402;
                }
                v492 = Object.lookup();
                // goto LABEL_402;
                v253 = env;
                if (Class.class == 0) {
                    // goto LABEL_467;
                }
                v494 = NativeSupport.raw(a1, 3, Class.class, 0);
                v253 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_467;
                }
                NativeSupport.raw(a1, v494, 0, MethodHandles.Lookup.class);
                v253 = env;
                if (String.class == 0) {
                    // goto LABEL_467;
                }
                NativeSupport.raw(a1, v494, 1, String.class);
                v253 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_467;
                }
                NativeSupport.raw(a1, v494, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_402;
                }
                v500 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_402;
                }
                // goto LABEL_402;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_402;
                }
                v368 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_471;
                }
                NativeSupport.raw(a1, "c");
                v551 = v492.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_402;
                }
                if (Void.class == 0) {
                    // goto LABEL_402;
                }
                v331 = env;
                if (Void.TYPE == 0) {
                    // goto LABEL_470;
                }
                NativeSupport.raw(a1, Void.class, Void.TYPE);
                v253 = env;
                if (Class.class == 0) {
                    // goto LABEL_467;
                }
                v508 = NativeSupport.raw(a1, 4, Class.class, 0);
                v253 = env;
                if (Object.class == 0) {
                    // goto LABEL_467;
                }
                NativeSupport.raw(a1, v508, 0, Object.class);
                if (Boolean.class == 0) {
                    // goto LABEL_402;
                }
                v331 = env;
                if (Boolean.TYPE == 0) {
                    // goto LABEL_470;
                }
                v513 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v508[1] = v513;
                if (Long.class == 0) {
                    // goto LABEL_402;
                }
                v331 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_470;
                }
                v518 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v508[2] = v518;
                v508[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_402;
                }
                v521 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_402;
                }
                v253 = env;
                if (Object.class == 0) {
                    // goto LABEL_467;
                }
                v523 = NativeSupport.raw(a1, 3, Object.class, 0, v508, v500);
                v523[0] = v492;
                v523[1] = "\u00ec";
                v523[2] = v521;
                if (InternalUtil.class == 0) {
                    // goto LABEL_402;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_402;
                }
                v549 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_402;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_402;
                }
                v549 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_402;
                }
                v529 = NewGlobalRef(v549);
                v549 = sub_46EF4360ED20(a1, 27564, v529);
            }
            v253 = env;
            if (Object.class == 0) {
                // goto LABEL_467;
            }
            v335 = NativeSupport.raw(a1, 4, Object.class, 0);
            v335[0] = v332;
            if (Boolean.class == 0) {
                // goto LABEL_402;
            }
            if (Boolean.class == 0) {
                // goto LABEL_402;
            }
            if (Boolean.valueOf == 0) {
                // goto LABEL_402;
            }
            v339 = Boolean.valueOf();
            v335[1] = v339;
            if (NativeSupport.hasException()) {
                // goto LABEL_402;
            }
            if (Long.class == 0) {
                // goto LABEL_402;
            }
            if (Long.class == 0) {
                // goto LABEL_402;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_402;
            }
            v345 = Long.valueOf();
            v335[2] = v345;
            if (NativeSupport.hasException()) {
                // goto LABEL_402;
            }
            v346 = Long.valueOf();
            v335[3] = v346;
            if (NativeSupport.hasException()) {
                // goto LABEL_402;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_402;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_402;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_402;
            }
            InternalUtil.invokeSpread();
            v267 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_227;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_402;
            }
            if (self == 0) {
                v331 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_470;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_402;
                }
            }
            if (nn.class == 0) {
                // goto LABEL_402;
            }
            v331 = env;
            if (self.T == 0) {
                // goto LABEL_470;
            }
            v353 = NativeSupport.raw(a1, self, self.T);
            if (NativeSupport.hasException()) {
                // goto LABEL_402;
            }
            if (nz.class == 0) {
                // goto LABEL_402;
            }
            if (self.I == 0) {
                // goto LABEL_402;
            }
            if (v353 == 0) {
                // goto LABEL_468;
            }
            v353.I();
            if (NativeSupport.hasException()) {
                // goto LABEL_402;
            }
            if (self == 0) {
                v331 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_470;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_402;
                }
            }
            if (nn.class == 0) {
                // goto LABEL_402;
            }
            v331 = env;
            if (self.s == 0) {
                // goto LABEL_470;
            }
            v550 = NativeSupport.raw(a1, self, self.s);
            if (NativeSupport.hasException()) {
                // goto LABEL_402;
            }
            if (((int)(NativeSupport.raw(27566, v549))) != 0) {
                // label LABEL_355:
                v253 = env;
                if (Object.class == 0) {
                    // goto LABEL_467;
                }
                v399 = NativeSupport.raw(a1, 4, Object.class, 0);
                v399[0] = v550;
                if (Integer.class == 0) {
                    // goto LABEL_402;
                }
                if (Integer.class == 0) {
                    // goto LABEL_402;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_402;
                }
                v403 = Integer.valueOf();
                v399[1] = v403;
                if (NativeSupport.hasException()) {
                    // goto LABEL_402;
                }
                if (Long.class == 0) {
                    // goto LABEL_402;
                }
                if (Long.class == 0) {
                    // goto LABEL_402;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_402;
                }
                v409 = Long.valueOf();
                v399[2] = v409;
                if (NativeSupport.hasException()) {
                    // goto LABEL_402;
                }
                v410 = Long.valueOf();
                v399[3] = v410;
                if (NativeSupport.hasException()) {
                    // goto LABEL_402;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_402;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_402;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_402;
                }
                InternalUtil.invokeSpread();
                v267 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_227;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_402;
                }
                // goto LABEL_276;
            }
            if (Object.class == 0) {
                // goto LABEL_402;
            }
            if (lookup == 0) {
                // goto LABEL_402;
            }
            v358 = Object.lookup();
            // goto LABEL_402;
            v253 = env;
            if (Class.class == 0) {
                // goto LABEL_467;
            }
            v360 = NativeSupport.raw(a1, 3, Class.class, 0);
            v253 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_467;
            }
            NativeSupport.raw(a1, v360, 0, MethodHandles.Lookup.class);
            v253 = env;
            if (String.class == 0) {
                // goto LABEL_467;
            }
            NativeSupport.raw(a1, v360, 1, String.class);
            v253 = env;
            if (MethodType.class == 0) {
                // goto LABEL_467;
            }
            NativeSupport.raw(a1, v360, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_402;
            }
            v366 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_402;
            }
            // goto LABEL_402;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_402;
            }
            v368 = env;
            NativeSupport.raw(a1, "c");
            v551 = v358.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_402;
            }
            if (Void.class == 0) {
                // goto LABEL_402;
            }
            v331 = env;
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v253 = env;
            if (Class.class == 0) {
                // goto LABEL_467;
            }
            v375 = NativeSupport.raw(a1, 4, Class.class, 0);
            v253 = env;
            if (Object.class == 0) {
                // goto LABEL_467;
            }
            NativeSupport.raw(a1, v375, 0, Object.class);
            if (Integer.class == 0) {
                // goto LABEL_402;
            }
            v331 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_470;
            }
            v380 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v375[1] = v380;
            if (Long.class == 0) {
                // goto LABEL_402;
            }
            v331 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_470;
            }
            v385 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v375[2] = v385;
            v375[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_402;
            }
            v388 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_402;
            }
            v253 = env;
            if (Object.class == 0) {
                // goto LABEL_467;
            }
            v390 = NativeSupport.raw(a1, 3, Object.class, 0, v375, v366);
            v390[0] = v358;
            v390[1] = "\u00ec";
            v390[2] = v388;
            if (InternalUtil.class == 0) {
                // goto LABEL_402;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_402;
            }
            v549 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_402;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_402;
            }
            v549 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_402;
            }
            v396 = NewGlobalRef(v549);
            v549 = sub_46EF4360ED20(a1, 27566, v396);
            // goto LABEL_355;
            // label LABEL_470:
            v269 = NativeSupport.raw(a1);
            // goto LABEL_403;
            // label LABEL_471:
            v269 = NativeSupport.raw(a1);
            // label LABEL_403:
            v157 = env;
            if ((NativeSupport.raw(a1, v269, Pl.class)) != 0) {
                // goto LABEL_405;
            }
            // goto LABEL_435;
            // label LABEL_434:
            NativeSupport.raw(a1);
            // goto LABEL_435;
        }
        // label LABEL_276:
        if (((int)(NativeSupport.raw(27568, v549))) == 0) {
            v416 = Object.lookup();
            return;
            v418 = new Class[3];
            v418[0] = MethodHandles.Lookup.class;
            v418[1] = String.class;
            v418[2] = MethodType.class;
            v425 = MethodType.methodType();
            return;
            v416.findStatic();
            v433 = new Class[3];
            v436 = env;
            NativeSupport.raw(a1, v433, 0, Object.class);
            v433[1] = Long.TYPE;
            v433[2] = Long.TYPE;
            v445 = MethodType.methodType();
            v447 = new Object[3];
            v447[0] = v416;
            v447[1] = "\u00ec";
            v447[2] = v445;
            v549 = InternalUtil.invokeMethodHandle();
            v549 = InternalUtil.spreadOf();
            v453 = NewGlobalRef(v549);
            v549 = sub_46EF4360ED20(a1, 27568, v453);
        }
        v319 = new Object[3];
        v319[0] = self;
        v325 = Long.valueOf();
        v319[1] = v325;
        v326 = Long.valueOf();
        v319[2] = v326;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3d2f8290  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void d(Object[] arg0) {
            byte v11;
            long v15;
            byte v18;
            int v21;
            long v25;
            long v27;
            long v32;
            long v33;
            long v37;
            int v40;
            int v41;
            long v45;
            long v49;
            long v54;
            long v55;
            long v63;
            long v66;
            long v68;
            long v75;
            long v83;
            long v90;
            long v92;
            long v98;
            long v100;
            long v105;
            long v106;
            long v114;
            long v116;
            long v123;
            long v131;
            long v137;
            long v140;
            long v142;
            long v148;
            long v151;
            long v152;
            long v158;
            long v159;
            long v163;
            long v166;
            long v167;
            long v168;
            long v170;
            long v172;
            long v177;
            long v178;
            long v182;
            long v184;
            long v185;
            long v188;
            long v190;
            long v197;
            long v202;
            long v211;
            long v213;
            long v219;
            long v221;
            long v223;
            long v226;
            long v229;
            long v233;
            long v239;
            long v244;
            long v248;
            long v250;
            long v256;
            long v258;
            long v259;
            long v263;
            long v269;
            long v270;
            long v275;
            long v276;
            long v278;
            long v280;
            long v287;
            long v295;
            long v306;
            long v309;
            long v311;
            long v317;
            long v319;
            long v320;
            long v322;
            long v325;
            long v332;
            long v334;
            long v340;
            long v342;
            long v347;
            long v351;
            long v354;
            long v357;
            long v359;
            long v360;
            long v366;
            long v368;
            long v370;
            long v371;
            long v375;
            long v379;
            long v383;
            long v385;
            long v387;
            byte v390;
            long v392;
            long v395;
            long v401;
            long v402;
            long v406;
            long v408;
            long v409;
            byte v410;
            long v412;
            long v419;
            long v421;
            long v427;
            long v428;
            long v433;
            long v435;
            long v438;
            long v439;
            long v441;
            long v443;
            long v448;
            long v449;
            long v453;
            long v456;
            long v458;
            long v465;
            long v470;
            long v479;
            long v481;
            long v487;
            long v489;
            long v493;
            long v497;
            long v501;
            long v504;
            long v505;
            long v508;
            long v510;
            long v517;
            long v526;
            long v533;
            long v535;
            long v541;
            long v543;
            long v544;
            long v551;
            long v553;
            long v559;
            long v562;
            long v567;
            long v569;
            long v571;
            long v577;
            long v579;
            long v581;
            long v587;
            long v593;
            long v603;
            long v604;
            long v607;
            long v608;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[1] == 0) {
            // goto LABEL_430;
        }
        v15 = arg0[1].longValue();
        if (arg0 == 0) {
            // goto LABEL_430;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_431;
        }
        v18 = arg0[0] instanceof Integer;
        if (v18 == 0) {
            // goto LABEL_431;
        }
        if (arg0[0] == 0) {
            // label LABEL_430:
            // label LABEL_431:
            return;
        }
        v21 = arg0[0].intValue();
        v25 = nn.d ^ v15;
        if (((int)(NativeSupport.raw(27569, v603))) == 0) {
            v114 = Object.lookup();
            return;
            v116 = new Class[3];
            v116[0] = MethodHandles.Lookup.class;
            v116[1] = String.class;
            v116[2] = MethodType.class;
            v123 = MethodType.methodType();
            v114.findStatic();
            v131 = new Class[2];
            v137 = GetStaticObjectField(Long.class);
            v131[0] = v137;
            v131[1] = Long.TYPE;
            v140 = MethodType.methodType();
            v142 = new Object[3];
            v142[0] = v114;
            v142[1] = "X";
            v142[2] = v140;
            v603 = InternalUtil.invokeMethodHandle();
            v603 = InternalUtil.spreadOf();
            v148 = NewGlobalRef(v603);
            v603 = sub_46EF4360ED20(a1, 27569, v148);
        }
        v27 = new Object[2];
        v32 = Long.valueOf();
        v27[0] = v32;
        v33 = Long.valueOf();
        v27[1] = v33;
        v37 = InternalUtil.invokeSpread();
        v604 = (int)(v37.booleanValue());
        v604 = v21;
        if ((v604 == 0) && (v21 < 0)) {
            return;
        }
        v40 = -(v25 != 0);
        if (v25 >= 0) {
            v41 = -(v25 != 0);
        }
        if (v41 < 0) {
            if (v604 == 0) {
                if (v21 > 2) {
                    return;
                }
                v604 = v21;
            }
            if (self == 0) {
                v166 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_246;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_167;
                }
            }
            if (nn.class == 0) {
                // goto LABEL_167;
            }
            if (self.z == 0) {
                // goto LABEL_167;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_167;
            }
            if (((int)(NativeSupport.raw(27573, v603))) != 0) {
                // goto LABEL_150;
            }
            // label LABEL_167:
            v167 = NativeSupport.exceptionOccurred();
            // goto LABEL_168;
            v151 = env;
            if (Class.class == 0) {
                // goto LABEL_263;
            }
            v223 = NativeSupport.raw(a1, 3, Class.class, 0);
            v151 = env;
            // label LABEL_263:
            v167 = NativeSupport.raw(a1);
            // goto LABEL_168;
            NativeSupport.raw(a1, Boolean.TYPE, 2, v226);
            if (methodType == 0) {
                // goto LABEL_167;
            }
            v229 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_167;
            }
            if (nn.class == 0) {
                // goto LABEL_167;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_167;
            }
            v233 = env;
            if (self.findStatic == 0) {
                v167 = NativeSupport.raw(a1);
                // label LABEL_168:
                v170 = env;
                if ((NativeSupport.raw(a1, v167, Pl.class)) == 0) {
                    // goto LABEL_435;
                }
                if (((int)(NativeSupport.raw(27574, v603))) == 0) {
                    v188 = Object.lookup();
                    return;
                    v190 = new Class[3];
                    v190[0] = MethodHandles.Lookup.class;
                    v190[1] = String.class;
                    v190[2] = MethodType.class;
                    v197 = MethodType.methodType();
                    return;
                    v188.findStatic();
                    return;
                    v202 = new Class[3];
                    v202[0] = Object.class;
                    v202[1] = Long.TYPE;
                    v202[2] = Long.TYPE;
                    v211 = MethodType.methodType();
                    v213 = new Object[3];
                    v213[0] = v188;
                    v213[1] = "X";
                    v213[2] = v211;
                    v603 = InternalUtil.invokeMethodHandle();
                    v603 = InternalUtil.spreadOf();
                    v219 = NewGlobalRef(v603);
                    v603 = sub_46EF4360ED20(a1, 27574, v219);
                }
                v172 = new Object[3];
                v172[0] = v167;
                v177 = Long.valueOf();
                v172[1] = v177;
                v178 = Long.valueOf();
                v172[2] = v178;
                v182 = InternalUtil.invokeSpread();
                if (v182 == 0) {
                    return;
                }
                // label LABEL_181:
                Throw();
                return;
                // goto LABEL_485;
            }
            NativeSupport.raw(a1, "c");
            v221.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_167;
            }
            if (Integer.class == 0) {
                // goto LABEL_167;
            }
            v166 = env;
            v608 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v151 = env;
            if (Class.class == 0) {
                // goto LABEL_263;
            }
            v239 = NativeSupport.raw(a1, 3, Class.class, 0);
            v151 = env;
            if (Object.class == 0) {
                // goto LABEL_263;
            }
            NativeSupport.raw(a1, v239, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_167;
            }
            v166 = env;
            v244 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v239[1] = v244;
            v239[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_167;
            }
            v248 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_167;
            }
            v151 = env;
            v250 = NativeSupport.raw(a1, 3, Object.class, 0, v239, v229);
            v250[0] = v221;
            v250[1] = "\u00ec";
            v250[2] = v248;
            v603 = InternalUtil.invokeMethodHandle();
            v603 = InternalUtil.spreadOf();
            v256 = NewGlobalRef(v603);
            v603 = sub_46EF4360ED20(a1, 27573, v256);
            // label LABEL_150:
            v151 = env;
            v152 = NativeSupport.raw(a1, 3, Object.class, 0);
            v152[0] = 0x1FA73D0EC7103C82;
            v158 = Long.valueOf();
            v152[1] = v158;
            v159 = Long.valueOf();
            v152[2] = v159;
            v163 = InternalUtil.invokeSpread();
            if (((int)v182) == ((int)(v163.intValue()))) {
                return;
            }
            // goto LABEL_43;
            // goto LABEL_167;
            // goto LABEL_263;
            // goto LABEL_167;
            // goto LABEL_263;
            // label LABEL_246:
            v167 = NativeSupport.raw(a1);
            // goto LABEL_168;
        }
        if (v21 == v604) {
            return;
        }
        // label LABEL_43:
        if (v25 <= 0) {
        }
        if (v25 < 0) {
            // goto LABEL_338;
        }
        if (self == 0) {
            v184 = env;
            if (NullPointerException.class == 0) {
                v185 = NativeSupport.raw(a1);
                // goto LABEL_185;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_184;
            }
        }
        // label LABEL_184:
        v185 = NativeSupport.exceptionOccurred();
        // label LABEL_185:
        v170 = env;
        if (Pl.class == 0) {
            // goto LABEL_485;
        }
        if ((NativeSupport.raw(a1, v185, Pl.class)) == 0) {
            // goto LABEL_435;
        }
        // label LABEL_374:
        if (((int)(NativeSupport.raw(27576, v603))) != 0) {
            // goto LABEL_375;
        }
        v408 = Object.lookup();
        v370 = env;
        if (Class.class == 0) {
            // goto LABEL_414;
        }
        v412 = NativeSupport.raw(a1, 3, Class.class, 0);
        v370 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_414;
        }
        NativeSupport.raw(a1, v412, 0, MethodHandles.Lookup.class);
        v370 = env;
        if (String.class == 0) {
            // goto LABEL_414;
        }
        NativeSupport.raw(a1, v412, 1, String.class);
        v370 = env;
        if (MethodType.class == 0) {
            // goto LABEL_414;
        }
        NativeSupport.raw(a1, v412, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_391;
        }
        v419 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_391;
        }
        // goto LABEL_391;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_391;
        }
        v421 = env;
        if (self.findStatic == 0) {
            v409 = NativeSupport.raw(a1);
            // goto LABEL_415;
        }
        v593 = NativeSupport.raw(a1, "c");
        v408.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_391;
        }
        v427 = env;
        v428 = NativeSupport.raw(a1, 3, Class.class, 0, v593, v419, MethodHandles.Lookup.class);
        v427 = env;
        NativeSupport.raw(a1, v428, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_413;
        }
        v433 = env;
        if (Long.TYPE == 0) {
            v439 = NativeSupport.raw(a1);
            // goto LABEL_556;
        }
        v435 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v428[1] = v435;
        v428[2] = Long.TYPE;
        // label LABEL_413:
        // label LABEL_556:
        if ((v439 instanceof Pl) == 0) {
            Throw(v439);
            return;
        }
        // label LABEL_419:
        if (((int)(NativeSupport.raw(27580, v603))) == 0) {
            v456 = Object.lookup();
            return;
            v458 = new Class[3];
            v458[0] = MethodHandles.Lookup.class;
            v458[1] = String.class;
            v458[2] = MethodType.class;
            v465 = MethodType.methodType();
            return;
            v456.findStatic();
            return;
            v470 = new Class[3];
            v470[0] = Object.class;
            v470[1] = Long.TYPE;
            v470[2] = Long.TYPE;
            v479 = MethodType.methodType();
            v481 = new Object[3];
            v481[0] = v456;
            v481[1] = "X";
            v481[2] = v479;
            v603 = InternalUtil.invokeMethodHandle();
            v603 = InternalUtil.spreadOf();
            v487 = NewGlobalRef(v603);
            v603 = sub_46EF4360ED20(a1, 27580, v487);
        }
        v443 = new Object[3];
        v443[0] = v439;
        v448 = Long.valueOf();
        v443[1] = v448;
        v449 = Long.valueOf();
        v443[2] = v449;
        v453 = InternalUtil.invokeSpread();
        if (v453 == 0) {
            // goto LABEL_430;
        }
        // goto LABEL_181;
        v427 = env;
        v581 = NativeSupport.raw(a1, 3, Object.class, 0, v428);
        v581[0] = v408;
        v581[1] = "X";
        v581[2] = v438;
        v603 = InternalUtil.invokeMethodHandle();
        v603 = InternalUtil.spreadOf();
        v587 = NewGlobalRef(v603);
        v603 = sub_46EF4360ED20(a1, 27576, v587);
        // label LABEL_375:
        v370 = env;
        v395 = NativeSupport.raw(a1, 3, Object.class, 0);
        v395[0] = v453;
        v401 = Long.valueOf();
        v395[1] = v401;
        v402 = Long.valueOf();
        v395[2] = v402;
        v406 = InternalUtil.invokeSpread();
        if (v406 != 0) {
            Throw();
        } else {
            v579 = env;
            if (NullPointerException.class == 0) {
                v409 = NativeSupport.raw(a1);
                // goto LABEL_415;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_391;
        // label LABEL_414:
        v409 = NativeSupport.raw(a1);
        // goto LABEL_415;
        // goto LABEL_413;
        v439 = NativeSupport.raw(a1);
        // goto LABEL_556;
        v168 = NativeSupport.exceptionOccurred();
        // label LABEL_393:
        // goto LABEL_435;
        // label LABEL_391:
        v409 = NativeSupport.exceptionOccurred();
        // label LABEL_415:
        v441 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_435;
        }
        v410 = NativeSupport.raw(a1, v409, Pl.class);
        // goto LABEL_417;
        if (v604 != 0) {
            // goto LABEL_51;
        }
        if (((int)(NativeSupport.raw(27575, v603))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_364;
            }
            if (lookup == 0) {
                // goto LABEL_364;
            }
            v319 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            v258 = env;
            if (Class.class == 0) {
                // goto LABEL_331;
            }
            v325 = NativeSupport.raw(a1, 3, Class.class, 0);
            v258 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_331;
            }
            NativeSupport.raw(a1, v325, 0, MethodHandles.Lookup.class);
            v258 = env;
            if (String.class == 0) {
                // goto LABEL_331;
            }
            NativeSupport.raw(a1, v325, 1, String.class);
            v258 = env;
            if (MethodType.class == 0) {
                // goto LABEL_331;
            }
            NativeSupport.raw(a1, v325, 2, MethodType.class);
            v332 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            // goto LABEL_364;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_364;
            }
            v334 = env;
            if (self.findStatic == 0) {
                v276 = NativeSupport.raw(a1);
                // goto LABEL_365;
            }
            NativeSupport.raw(a1, "c");
            v319.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            v340 = env;
            if (Void.TYPE == 0) {
                // goto LABEL_559;
            }
            v607 = NativeSupport.raw(a1, Void.class, Void.TYPE);
            v258 = env;
            if (Class.class == 0) {
                // goto LABEL_331;
            }
            v342 = NativeSupport.raw(a1, 4, Class.class, 0);
            v258 = env;
            if (Object.class == 0) {
                // goto LABEL_331;
            }
            NativeSupport.raw(a1, v342, 0, Object.class);
            if (Integer.class == 0) {
                // goto LABEL_364;
            }
            v340 = env;
            if (Integer.TYPE == 0) {
                // label LABEL_559:
                v276 = NativeSupport.raw(a1);
                // label LABEL_365:
                v322 = env;
                if ((NativeSupport.raw(a1, v276, Pl.class)) == 0) {
                    v390 = v276 instanceof Pl;
                    // goto LABEL_368;
                }
                // goto LABEL_374;
                // label LABEL_370:
                NativeSupport.raw(a1);
                // goto LABEL_435;
            }
            v347 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v342[1] = v347;
            v351 = env;
            if (Long.TYPE == 0) {
                v320 = NativeSupport.raw(a1);
                // goto LABEL_299;
            }
            v354 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v342[2] = v354;
            v342[3] = Long.TYPE;
            v357 = MethodType.methodType();
            v359 = env;
            if (Object.class == 0) {
                v320 = NativeSupport.raw(a1);
                // goto LABEL_299;
            }
            v360 = NativeSupport.raw(a1, 3, Object.class, 0, v342, v332);
            v360[0] = v319;
            v360[1] = "\u00ec";
            v360[2] = v357;
            v603 = InternalUtil.invokeMethodHandle();
            v603 = InternalUtil.spreadOf();
            v366 = NewGlobalRef(v603);
            v603 = sub_46EF4360ED20(a1, 27575, v366);
            // goto LABEL_248;
            // label LABEL_298:
            v320 = NativeSupport.exceptionOccurred();
            // label LABEL_299:
            v322 = env;
            if (Pl.class == 0) {
                // goto LABEL_370;
            }
            if ((NativeSupport.raw(a1, v320, Pl.class)) == 0) {
                if ((v320 instanceof Pl) != 0) {
                    // label LABEL_418:
                    // goto LABEL_419;
                }
                // label LABEL_435:
                Throw(v320);
                return;
            }
            // goto LABEL_374;
            // label LABEL_364:
            v276 = NativeSupport.exceptionOccurred();
            // goto LABEL_365;
        }
        // label LABEL_248:
        v258 = env;
        if (Object.class == 0) {
            // label LABEL_331:
            v276 = NativeSupport.raw(a1);
            // goto LABEL_365;
        }
        v259 = NativeSupport.raw(a1, 4, Object.class, 0);
        v259[0] = v320;
        if (Integer.class == 0) {
            // goto LABEL_364;
        }
        if (Integer.class == 0) {
            // goto LABEL_364;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_364;
        }
        v263 = Integer.valueOf();
        v259[1] = v263;
        if (NativeSupport.hasException()) {
            // goto LABEL_364;
        }
        if (Long.class == 0) {
            // goto LABEL_364;
        }
        if (Long.class == 0) {
            // goto LABEL_364;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_364;
        }
        v269 = Long.valueOf();
        v259[2] = v269;
        if (NativeSupport.hasException()) {
            // goto LABEL_364;
        }
        v270 = Long.valueOf();
        v259[3] = v270;
        if (NativeSupport.hasException()) {
            // goto LABEL_364;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_364;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_364;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_364;
        }
        InternalUtil.invokeSpread();
        v275 = env;
        if (NativeSupport.hasException()) {
            v276 = NativeSupport.raw(a1);
            // goto LABEL_365;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_364;
        }
        // label LABEL_338:
        if (self == 0) {
            v387 = env;
            if (NullPointerException.class == 0) {
                v385 = NativeSupport.raw(a1);
                // goto LABEL_372;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
        }
        v385 = NativeSupport.exceptionOccurred();
        // label LABEL_372:
        v392 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_393;
        }
        if ((NativeSupport.raw(a1, v385, Pl.class)) == 0) {
            v410 = v385 instanceof Pl;
            // label LABEL_417:
            if (v410 != 0) {
                // goto LABEL_418;
            }
            // goto LABEL_435;
        }
        // goto LABEL_374;
        v604 = NativeSupport.getField(self, v368);
        if (NativeSupport.hasException()) {
            // goto LABEL_364;
        }
        if (v21 != 1) {
            if (((int)(NativeSupport.raw(27582, v603))) == 0) {
                v508 = Object.lookup();
                return;
                v510 = new Class[3];
                v510[0] = MethodHandles.Lookup.class;
                v510[1] = String.class;
                v510[2] = MethodType.class;
                v517 = MethodType.methodType();
                return;
                v508.findStatic();
                v526 = new Class[2];
                v526[0] = Integer.TYPE;
                v526[1] = Long.TYPE;
                v533 = MethodType.methodType();
                v535 = new Object[3];
                v535[0] = v508;
                v535[1] = "o";
                v535[2] = v533;
                v603 = InternalUtil.invokeMethodHandle();
                v603 = InternalUtil.spreadOf();
                v541 = NewGlobalRef(v603);
                v603 = sub_46EF4360ED20(a1, 27582, v541);
            }
            v489 = new Object[2];
            v493 = Integer.valueOf();
            v489[0] = v493;
            v497 = Long.valueOf();
            v489[1] = v497;
            v501 = InternalUtil.invokeSpread();
            // goto LABEL_51;
        }
        if (((int)(NativeSupport.raw(27577, v603))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_482;
            }
            if (lookup == 0) {
                // goto LABEL_482;
            }
            v504 = Object.lookup();
            // goto LABEL_482;
            v543 = env;
            v544 = NativeSupport.raw(a1, 3, Class.class, 0);
            v543 = env;
            NativeSupport.raw(a1, v544, 0, MethodHandles.Lookup.class);
            v543 = env;
            NativeSupport.raw(a1, v544, 1, String.class);
            v543 = env;
            NativeSupport.raw(a1, v544, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_482;
            }
            v551 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_482;
            }
            // goto LABEL_482;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_482;
            }
            v553 = env;
            if (self.findStatic == 0) {
                v505 = NativeSupport.raw(a1);
                // goto LABEL_483;
            }
            NativeSupport.raw(a1, aBxes);
            v504.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_482;
            }
            if (Integer.class == 0) {
                // goto LABEL_482;
            }
            v559 = env;
            if (Integer.TYPE == 0) {
                // label LABEL_560:
                v505 = NativeSupport.raw(a1);
                // label LABEL_483:
                v170 = env;
                v390 = NativeSupport.raw(a1, v505, Pl.class);
                // label LABEL_368:
                if (v390 == 0) {
                    // goto LABEL_435;
                }
                // goto LABEL_418;
                // label LABEL_485:
                NativeSupport.raw(a1);
                // goto LABEL_435;
            }
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v543 = env;
            v562 = NativeSupport.raw(a1, 2, Class.class, 0);
            v562[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_482;
            }
            v559 = env;
            v567 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v562[1] = v567;
            if (MethodType.class == 0) {
                // goto LABEL_482;
            }
            v569 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_482;
            }
            v543 = env;
            v571 = NativeSupport.raw(a1, 3, Object.class, 0, v562, v551);
            v571[0] = v504;
            v571[1] = "o";
            v571[2] = v569;
            v603 = InternalUtil.invokeMethodHandle();
            v603 = InternalUtil.spreadOf();
            v577 = NewGlobalRef(v603);
            v603 = sub_46EF4360ED20(a1, 27577, v577);
            // goto LABEL_344;
            // label LABEL_482:
            v505 = NativeSupport.exceptionOccurred();
            // goto LABEL_483;
            // goto LABEL_540;
            // goto LABEL_560;
            // label LABEL_540:
            v505 = NativeSupport.raw(a1);
            // goto LABEL_483;
        }
        // label LABEL_344:
        v370 = env;
        if (Object.class == 0) {
            // goto LABEL_414;
        }
        v371 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_391;
        }
        if (Integer.class == 0) {
            // goto LABEL_391;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_391;
        }
        v375 = Integer.valueOf();
        v371[0] = v375;
        if (NativeSupport.hasException()) {
            // goto LABEL_482;
        }
        if (Long.class == 0) {
            // goto LABEL_391;
        }
        if (Long.class == 0) {
            // goto LABEL_391;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_391;
        }
        v379 = Long.valueOf();
        v371[1] = v379;
        if (NativeSupport.hasException()) {
            // goto LABEL_482;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_391;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_391;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_391;
        }
        v383 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_482;
        }
        if (Integer.class == 0) {
            // goto LABEL_391;
        }
        if (self.intValue == 0) {
            // goto LABEL_391;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_482;
        }
        // label LABEL_51:
        if (((int)(NativeSupport.raw(27584, v603))) == 0) {
            v278 = Object.lookup();
            return;
            v280 = new Class[3];
            v280[0] = MethodHandles.Lookup.class;
            v280[1] = String.class;
            v280[2] = MethodType.class;
            v287 = MethodType.methodType();
            return;
            v278.findStatic();
            v295 = new Class[4];
            v295[0] = Object.class;
            v295[1] = Integer.TYPE;
            v306 = GetStaticObjectField(Long.class);
            v295[2] = v306;
            v295[3] = Long.TYPE;
            v309 = MethodType.methodType();
            v311 = new Object[3];
            v311[0] = v278;
            v311[1] = "\u00ec";
            v311[2] = v309;
            v603 = InternalUtil.invokeMethodHandle();
            v603 = InternalUtil.spreadOf();
            v317 = NewGlobalRef(v603);
            v603 = sub_46EF4360ED20(a1, 27584, v317);
        }
        v45 = new Object[4];
        v45[0] = v604;
        v49 = Integer.valueOf();
        v45[1] = v49;
        v54 = Long.valueOf();
        v45[2] = v54;
        v55 = Long.valueOf();
        v45[3] = v55;
        InternalUtil.invokeSpread();
        return;
        v63 = Long.valueOf(v25 ^ 0x4FF270B205ED);
        // [invalid target] v25 ^ 0x4FF270B205ED[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_430;
        }
        self.x(v25 ^ 0x4FF270B205ED);
        if (((int)(NativeSupport.raw(27586, v603))) == 0) {
            v66 = Object.lookup();
            return;
            v68 = new Class[3];
            v68[0] = MethodHandles.Lookup.class;
            v68[1] = String.class;
            v68[2] = MethodType.class;
            v75 = MethodType.methodType();
            return;
            v66.findStatic();
            v83 = new Class[3];
            v83[0] = Object.class;
            v83[1] = Long.TYPE;
            v83[2] = Long.TYPE;
            v90 = MethodType.methodType();
            v92 = new Object[3];
            v92[0] = v66;
            v92[1] = "\u00ec";
            v92[2] = v90;
            v603 = InternalUtil.invokeMethodHandle();
            v603 = InternalUtil.spreadOf();
            v98 = NewGlobalRef(v603);
            v603 = sub_46EF4360ED20(a1, 27586, v98);
        }
        v100 = new Object[3];
        v100[0] = self;
        v105 = Long.valueOf();
        v100[1] = v105;
        v106 = Long.valueOf();
        v100[2] = v106;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3d2fedd0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void u(Object[] arg0) {
            byte v8;
            int v11;
            byte v20;
            long v23;
            long v29;
            long v34;
            long v35;
            long v36;
            long v40;
            int v42;
            long v45;
            long v48;
            long v53;
            long v60;
            long v66;
            long v69;
            long v71;
            long v77;
            long v79;
            long v81;
            long v83;
            long v85;
            long v87;
            long v89;
            long v95;
            long v96;
            long v100;
            long v104;
            long v106;
            long v108;
            long v110;
            long v116;
            long v117;
            long v122;
            long v123;
            long v125;
            long v126;
            long v128;
            long v133;
            long v136;
            long v138;
            long v144;
            long v145;
            long v149;
            long v151;
            long v153;
            long v160;
            long v165;
            long v168;
            long v176;
            long v178;
            long v184;
            long v188;
            long v191;
            long v192;
            long v195;
            long v198;
            long v200;
            long v205;
            long v210;
            long v214;
            long v216;
            long v221;
            long v224;
            long v226;
            long v227;
            long v234;
            long v239;
            long v241;
            long v242;
            long v246;
            long v250;
            long v254;
            long v256;
            long v261;
            long v263;
            long v265;
            int v267;
            long v269;
            long v271;
            long v277;
            long v285;
            long v294;
            long v296;
            long v302;
            long v305;
            long v306;
            long v311;
            long v312;
            long v315;
            long v318;
            long v320;
            long v326;
            long v334;
            long v347;
            long v349;
            long v353;
            long v355;
            long v359;
            long v364;
            long v365;
            long v369;
            long v371;
            long v377;
            long v385;
            long v394;
            long v396;
            long v400;
            long v402;
            long v408;
            long v409;
            long v416;
            long v417;
            long v423;
            long v424;
            long v428;
            long v430;
            long v431;
            long v433;
            long v435;
            long v436;
            long v439;
            long v442;
            long v444;
            long v450;
            long v451;
            long v456;
            long v458;
            long v461;
            long v463;
            long v469;
            byte v473;
            long v474;
            long v476;
            long v479;
            long v481;
            long v487;
            long v492;
            long v501;
            long v503;
            long v516;
            long v526;
            long v527;
            long v528;
            long v529;
            long v530;
            long v531;
            long v532;

        if (arg0 == 0) {
            // goto LABEL_14;
        }
        if (arg0.length <= 0) {
            // goto LABEL_14;
        }
        v8 = arg0[0] instanceof Integer;
        if (v8 == 0) {
            // label LABEL_14:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_377;
        }
        v11 = arg0[0].intValue();
        if (arg0.length <= 1) {
            // goto LABEL_378;
        }
        v20 = arg0[1] instanceof Long;
        if (v20 == 0) {
            // goto LABEL_378;
        }
        if (arg0[1] == 0) {
            // label LABEL_377:
            // label LABEL_378:
            return;
        }
        v23 = arg0[1].longValue();
        if (((int)(NativeSupport.raw(27590, v526))) == 0) {
            v528 = Object.lookup();
            return;
            v45 = new Class[3];
            v48 = env;
            NativeSupport.raw(a1, v45, 0, MethodHandles.Lookup.class);
            v45[1] = String.class;
            v45[2] = MethodType.class;
            v53 = MethodType.methodType();
            v528.findStatic();
            v60 = new Class[2];
            v66 = GetStaticObjectField(Long.class);
            v60[0] = v66;
            v60[1] = Long.TYPE;
            v69 = MethodType.methodType();
            v71 = new Object[3];
            v71[0] = v528;
            v71[1] = "X";
            v71[2] = v69;
            v526 = InternalUtil.invokeMethodHandle();
            v526 = InternalUtil.spreadOf();
            v77 = NewGlobalRef(v526);
            v526 = sub_46EF4360ED20(a1, 27590, v77);
        }
        v29 = new Object[2];
        v34 = Long.valueOf();
        v29[0] = v34;
        v35 = v23 ^ nn.d;
        v36 = Long.valueOf();
        v29[1] = v36;
        v40 = InternalUtil.invokeSpread();
        v42 = v40.booleanValue();
        v528 = v42;
        if (v42 != 0) {
            if (((int)v11) >= 4) {
                return;
            }
        } else {
            if (v11 > 3) {
                return;
            }
        }
        if (self == 0) {
            v79 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_124;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_112;
            }
        }
        if (nn.class == 0) {
            // label LABEL_120:
            v133 = NativeSupport.exceptionOccurred();
            // label LABEL_125:
            v136 = env;
            if (Pl.class == 0) {
                // goto LABEL_479;
            }
            if ((NativeSupport.raw(a1, v133, Pl.class)) == 0) {
                // goto LABEL_210;
            }
            // goto LABEL_127;
        }
        v79 = env;
        if (self.R == 0) {
            // label LABEL_124:
            v133 = NativeSupport.raw(a1);
            // goto LABEL_125;
        }
        v81 = NativeSupport.raw(a1, self, self.R);
        if (NativeSupport.hasException()) {
            // goto LABEL_112;
        }
        if (v81 == 0) {
            // goto LABEL_116;
        }
        if ((v11 < 0) || (v11 >= v81.length)) {
            // label LABEL_118:
            v79 = env;
            NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
            // goto LABEL_120;
            // goto LABEL_124;
        }
        v83 = v81[(int)v11];
        if (self == 0) {
            v79 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_124;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_112;
            }
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_112;
        }
        if (self.R == 0) {
            // label LABEL_116:
            // goto LABEL_118;
        }
        if (v11 >= self.R.length) {
            v188 = env;
            NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
            // goto LABEL_112;
            // goto LABEL_198;
        }
        v85 = self.R[(int)v11];
        if (((int)(NativeSupport.raw(27594, v526))) != 0) {
            // goto LABEL_81;
        }
        if (Object.class == 0) {
            // goto LABEL_112;
        }
        if (lookup == 0) {
            // goto LABEL_112;
        }
        v527 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_112;
        }
        if (CallSite.class == 0) {
            // goto LABEL_112;
        }
        v191 = env;
        if (Class.class == 0) {
            // goto LABEL_200;
        }
        v192 = NativeSupport.raw(a1, 3, Class.class, 0);
        v191 = env;
        // label LABEL_200:
        v125 = NativeSupport.raw(a1);
        // goto LABEL_113;
        NativeSupport.raw(a1, v530, 2, v195);
        if (methodType == 0) {
            // goto LABEL_112;
        }
        v198 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_112;
        }
        if (nn.class == 0) {
            // goto LABEL_112;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_112;
        }
        v200 = env;
        if (self.findStatic == 0) {
            v125 = NativeSupport.raw(a1);
            // goto LABEL_113;
        }
        NativeSupport.raw(a1, "c");
        v530 = v527.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_112;
        }
        if (Boolean.class == 0) {
            // goto LABEL_112;
        }
        v188 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_198;
        }
        v531 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v191 = env;
        if (Class.class == 0) {
            // goto LABEL_200;
        }
        v205 = NativeSupport.raw(a1, 3, Class.class, 0);
        v191 = env;
        if (Object.class == 0) {
            // goto LABEL_200;
        }
        NativeSupport.raw(a1, v205, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_112;
        }
        v188 = env;
        if (Long.TYPE == 0) {
            // label LABEL_198:
            v125 = NativeSupport.raw(a1);
            // goto LABEL_113;
        }
        v210 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v205[1] = v210;
        v205[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_112;
        }
        v214 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_112;
        }
        v191 = env;
        if (Object.class == 0) {
            // goto LABEL_200;
        }
        v216 = NativeSupport.raw(a1, 3, Object.class, 0, v205, v198);
        v216[0] = v527;
        v216[1] = "\u00ec";
        v216[2] = v214;
        if (InternalUtil.class == 0) {
            // goto LABEL_112;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_112;
        }
        v526 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_112;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_112;
        }
        v526 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_112;
        }
        v221 = NewGlobalRef(v526);
        v526 = sub_46EF4360ED20(a1, 27594, v221);
        // label LABEL_81:
        v87 = env;
        if (Object.class == 0) {
            v133 = NativeSupport.raw(a1);
            // goto LABEL_125;
        }
        v89 = NativeSupport.raw(a1, 3, Object.class, 0);
        v89[0] = v85;
        if (Long.class == 0) {
            // goto LABEL_120;
        }
        if (Long.class == 0) {
            // goto LABEL_120;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_120;
        }
        v95 = Long.valueOf();
        v89[1] = v95;
        if (NativeSupport.hasException()) {
            // goto LABEL_112;
        }
        v96 = Long.valueOf();
        v89[2] = v96;
        if (NativeSupport.hasException()) {
            // goto LABEL_112;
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
        v100 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_112:
            v125 = NativeSupport.exceptionOccurred();
            // label LABEL_113:
            v128 = env;
            if ((NativeSupport.raw(a1, v125, Pl.class)) == 0) {
                // goto LABEL_210;
            }
            // label LABEL_127:
            if (((int)(NativeSupport.raw(27595, v526))) == 0) {
                v151 = Object.lookup();
                return;
                v153 = new Class[3];
                v153[0] = MethodHandles.Lookup.class;
                v153[1] = String.class;
                v153[2] = MethodType.class;
                v160 = MethodType.methodType();
                return;
                v151.findStatic();
                return;
                v165 = new Class[3];
                v168 = env;
                NativeSupport.raw(a1, v165, 0, Object.class);
                v165[1] = Long.TYPE;
                v165[2] = Long.TYPE;
                v176 = MethodType.methodType();
                v178 = new Object[3];
                v178[0] = v151;
                v178[1] = "X";
                v178[2] = v176;
                v526 = InternalUtil.invokeMethodHandle();
                v526 = InternalUtil.spreadOf();
                v184 = NewGlobalRef(v526);
                // goto LABEL_478;
            }
            // label LABEL_128:
            v138 = new Object[3];
            v138[0] = v125;
            v144 = Long.valueOf();
            v138[1] = v144;
            v145 = Long.valueOf();
            v138[2] = v145;
            v149 = InternalUtil.invokeSpread();
            if (v149 != 0) {
                // label LABEL_138:
                Throw(v149);
                return;
            }
            // goto LABEL_377;
            return;
        }
        if (Boolean.class == 0) {
            // goto LABEL_120;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_120;
        }
        v100.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_112;
        }
        if (((int)(NativeSupport.raw(27596, v526))) != 0) {
            // goto LABEL_95;
        }
        if (Object.class == 0) {
            // goto LABEL_205;
        }
        if (lookup == 0) {
            // goto LABEL_205;
        }
        v527 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_205;
        }
        if (CallSite.class == 0) {
            // goto LABEL_205;
        }
        v226 = env;
        if (Class.class == 0) {
            // goto LABEL_429;
        }
        v227 = NativeSupport.raw(a1, 3, Class.class, 0);
        v226 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_429;
        }
        NativeSupport.raw(a1, v227, 0, MethodHandles.Lookup.class);
        v226 = env;
        if (String.class == 0) {
            // goto LABEL_429;
        }
        NativeSupport.raw(a1, v227, 1, String.class);
        v226 = env;
        if (MethodType.class == 0) {
            // goto LABEL_429;
        }
        NativeSupport.raw(a1, v227, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_205;
        }
        v529 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_205;
        }
        if (nn.class == 0) {
            // goto LABEL_205;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_205;
        }
        v234 = env;
        if (self.findStatic == 0) {
            v123 = NativeSupport.raw(a1);
            // goto LABEL_206;
        }
        NativeSupport.raw(a1, "c");
        v529 = v527.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_205;
        }
        if (Void.class == 0) {
            // goto LABEL_205;
        }
        v239 = env;
        if (Void.TYPE == 0) {
            // goto LABEL_428;
        }
        v532 = NativeSupport.raw(a1, Void.class, Void.TYPE);
        v226 = env;
        // label LABEL_429:
        v123 = NativeSupport.raw(a1);
        // label LABEL_206:
        v128 = env;
        if ((NativeSupport.raw(a1, v123, Pl.class)) == 0) {
            // goto LABEL_210;
        }
        // goto LABEL_384;
        // goto LABEL_209;
        NativeSupport.raw(a1, v241, 0, v242);
        if (Boolean.class == 0) {
            // goto LABEL_205;
        }
        v239 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_428;
        }
        v246 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v241[1] = v246;
        if (Long.class == 0) {
            // goto LABEL_205;
        }
        v239 = env;
        if (Long.TYPE == 0) {
            // label LABEL_428:
            v123 = NativeSupport.raw(a1);
            // goto LABEL_206;
        }
        v250 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v241[2] = v250;
        v241[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_205;
        }
        v254 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_205;
        }
        v226 = env;
        if (Object.class == 0) {
            // goto LABEL_429;
        }
        v256 = NativeSupport.raw(a1, 3, Object.class, 0, v241, v529);
        v256[0] = v527;
        v256[1] = "\u00ec";
        v256[2] = v254;
        if (InternalUtil.class == 0) {
            // goto LABEL_205;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_205;
        }
        v526 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_205;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_205;
        }
        v526 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_205;
        }
        v261 = NewGlobalRef(v526);
        v526 = sub_46EF4360ED20(a1, 27596, v261);
        // label LABEL_95:
        v104 = env;
        if (Object.class == 0) {
            v224 = NativeSupport.raw(a1);
            // label LABEL_382:
            v136 = env;
            if (Pl.class == 0) {
                // goto LABEL_479;
            }
            if ((NativeSupport.raw(a1, v224, Pl.class)) == 0) {
                // goto LABEL_210;
            }
            // label LABEL_384:
            if (((int)(NativeSupport.raw(27597, v526))) != 0) {
                // label LABEL_385:
                v416 = env;
                if (Object.class == 0) {
                    v126 = NativeSupport.raw(a1);
                    v136 = env;
                    if ((NativeSupport.raw(a1, v126, Pl.class)) == 0) {
                        // goto LABEL_210;
                    }
                    // label LABEL_449:
                    if (((int)(NativeSupport.raw(27598, v526))) == 0) {
                        v479 = Object.lookup();
                        return;
                        v481 = new Class[3];
                        v481[0] = MethodHandles.Lookup.class;
                        v481[1] = String.class;
                        v481[2] = MethodType.class;
                        v487 = MethodType.methodType();
                        return;
                        v528 = v479.findStatic();
                        return;
                        v492 = new Class[3];
                        v492[0] = Object.class;
                        v492[1] = Long.TYPE;
                        v492[2] = Long.TYPE;
                        v501 = MethodType.methodType();
                        v503 = new Object[3];
                        v503[0] = v479;
                        v503[1] = "X";
                        v503[2] = v501;
                        v526 = InternalUtil.invokeMethodHandle();
                        v526 = InternalUtil.spreadOf();
                        v184 = NewGlobalRef(v526);
                        // label LABEL_478:
                        v526 = sub_46EF4360ED20(a1, 27598, v184);
                        // goto LABEL_128;
                    }
                    // goto LABEL_128;
                    // goto LABEL_479;
                }
                v417 = NativeSupport.raw(a1, 3, Object.class, 0);
                v417[0] = v126;
                v423 = Long.valueOf();
                v417[1] = v423;
                v424 = Long.valueOf();
                v417[2] = v424;
                v428 = InternalUtil.invokeSpread();
                v430 = env;
                if (NativeSupport.hasException()) {
                    v431 = NativeSupport.raw(a1);
                    // goto LABEL_446;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v428 != 0) {
                        Throw(v428);
                    } else {
                        v476 = env;
                        if (NullPointerException.class == 0) {
                            v431 = NativeSupport.raw(a1);
                            // label LABEL_446:
                            v136 = env;
                            v473 = NativeSupport.raw(a1, v431, Pl.class);
                            // label LABEL_448:
                            if (v473 == 0) {
                                // goto LABEL_210;
                            }
                            // goto LABEL_449;
                            // label LABEL_479:
                            NativeSupport.raw(a1);
                            // goto LABEL_210;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                // label LABEL_445:
                v431 = NativeSupport.exceptionOccurred();
                // goto LABEL_446;
            }
            if (Object.class == 0) {
                // goto LABEL_445;
            }
            if (lookup == 0) {
                // goto LABEL_445;
            }
            v433 = Object.lookup();
            // goto LABEL_445;
            v435 = env;
            if (Class.class == 0) {
                // goto LABEL_436;
            }
            v436 = NativeSupport.raw(a1, 3, Class.class, 0);
            v435 = env;
            // label LABEL_436:
            v431 = NativeSupport.raw(a1);
            // goto LABEL_446;
            NativeSupport.raw(a1, v436, 2, v439);
            if (methodType == 0) {
                // goto LABEL_445;
            }
            v442 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_445;
            }
            // goto LABEL_445;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_445;
            }
            v444 = env;
            if (self.findStatic == 0) {
                v431 = NativeSupport.raw(a1);
                // goto LABEL_446;
            }
            v516 = NativeSupport.raw(a1, "c");
            v528 = v433.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_445;
            }
            if (Pl.class == 0) {
                v149 = NativeSupport.exceptionOccurred();
                // goto LABEL_138;
            }
            v450 = env;
            v451 = NativeSupport.raw(a1, 3, Class.class, 0, v516, v442, MethodHandles.Lookup.class);
            v450 = env;
            NativeSupport.raw(a1, v451, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_423;
            }
            v456 = env;
            if (Long.TYPE == 0) {
                v469 = NativeSupport.raw(a1);
                // goto LABEL_441;
            }
            v458 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v451[1] = v458;
            v451[2] = Long.TYPE;
            // label LABEL_423:
            // label LABEL_441:
            v473 = v469 instanceof Pl;
            // goto LABEL_448;
            v450 = env;
            v463 = NativeSupport.raw(a1, 3, Object.class, 0, v451);
            v463[0] = v433;
            v463[1] = "X";
            v463[2] = v461;
            v526 = InternalUtil.invokeMethodHandle();
            v526 = InternalUtil.spreadOf();
            v474 = NewGlobalRef(v526);
            v526 = sub_46EF4360ED20(a1, 27597, v474);
            // goto LABEL_385;
            // goto LABEL_423;
            v469 = NativeSupport.raw(a1);
            // goto LABEL_441;
        }
        v106 = NativeSupport.raw(a1, 4, Object.class, 0);
        v106[0] = v83;
        // label LABEL_381:
        v224 = NativeSupport.exceptionOccurred();
        // goto LABEL_382;
        v110 = v108.method();
        v106[1] = v110;
        if (NativeSupport.hasException()) {
            // goto LABEL_205;
        }
        if (Long.class == 0) {
            // goto LABEL_381;
        }
        if (Long.class == 0) {
            // goto LABEL_381;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_381;
        }
        v116 = Long.valueOf();
        v106[2] = v116;
        if (NativeSupport.hasException()) {
            // goto LABEL_205;
        }
        v117 = Long.valueOf();
        v106[3] = v117;
        if (NativeSupport.hasException()) {
            // goto LABEL_205;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_381;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_381;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_381;
        }
        InternalUtil.invokeSpread();
        v122 = env;
        if (NativeSupport.hasException()) {
            v123 = NativeSupport.raw(a1);
            // goto LABEL_206;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_205;
        }
        if (self == 0) {
            v263 = env;
            if (NullPointerException.class == 0) {
                // label LABEL_430:
                v224 = NativeSupport.raw(a1);
                // goto LABEL_382;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_205:
                v123 = NativeSupport.exceptionOccurred();
                // goto LABEL_206;
            }
        }
        if (nn.class == 0) {
            // goto LABEL_381;
        }
        v263 = env;
        if (self.B == 0) {
            // goto LABEL_430;
        }
        v265 = NativeSupport.raw(a1, self, self.B);
        if (NativeSupport.hasException()) {
            // goto LABEL_205;
        }
        if (v35 <= 0) {
        }
        v267 = 2 * (v11 > v528);
        if (v42 != 0) {
            v11 = 2 * (v11 > v528);
        }
        if (v35 <= 0) {
        }
        if (v265 == 0) {
            // goto LABEL_377;
        }
        if (v267 >= v265.length) {
        } else {
            v528 = v265[(int)v267];
            if (((int)(NativeSupport.raw(27599, v526))) == 0) {
                v269 = Object.lookup();
                return;
                v271 = new Class[3];
                v271[0] = MethodHandles.Lookup.class;
                v271[1] = String.class;
                v271[2] = MethodType.class;
                v277 = MethodType.methodType();
                return;
                v527 = v269.findStatic();
                v285 = new Class[3];
                v285[0] = Object.class;
                v285[1] = Long.TYPE;
                v285[2] = Long.TYPE;
                v294 = MethodType.methodType();
                v296 = new Object[3];
                v296[0] = v269;
                v296[1] = "\u00ec";
                v296[2] = v294;
                v526 = InternalUtil.invokeMethodHandle();
                v526 = InternalUtil.spreadOf();
                v302 = NewGlobalRef(v526);
                v526 = sub_46EF4360ED20(a1, 27599, v302);
            }
            v305 = new Object[3];
            v306 = env;
            NativeSupport.raw(a1, v305, 0, v528);
            v311 = Long.valueOf();
            v305[1] = v311;
            v312 = Long.valueOf();
            v305[2] = v312;
            v315 = InternalUtil.invokeSpread();
            v529 = v315.intValue();
            if (((int)(NativeSupport.raw(27600, v526))) == 0) {
                v318 = Object.lookup();
                return;
                v320 = new Class[3];
                v320[0] = MethodHandles.Lookup.class;
                v320[1] = String.class;
                v320[2] = MethodType.class;
                v326 = MethodType.methodType();
                return;
                v530 = v318.findStatic();
                v334 = new Class[4];
                v334[0] = Object.class;
                v334[1] = Integer.TYPE;
                v334[2] = Long.TYPE;
                v334[3] = Long.TYPE;
                v347 = MethodType.methodType();
                v349 = new Object[3];
                v349[0] = v318;
                v349[1] = "\u00ec";
                v349[2] = v347;
                v526 = InternalUtil.invokeMethodHandle();
                v526 = InternalUtil.spreadOf();
                v353 = NewGlobalRef(v526);
                v526 = sub_46EF4360ED20(a1, 27600, v353);
            }
            v355 = new Object[4];
            v355[0] = v528;
            v359 = Integer.valueOf();
            v355[1] = v359;
            v364 = Long.valueOf();
            v355[2] = v364;
            v365 = Long.valueOf();
            v355[3] = v365;
            InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(27601, v526))) == 0) {
                v369 = Object.lookup();
                return;
                v371 = new Class[3];
                v371[0] = MethodHandles.Lookup.class;
                v371[1] = String.class;
                v371[2] = MethodType.class;
                v377 = MethodType.methodType();
                return;
                v527 = v369.findStatic();
                v385 = new Class[3];
                v385[0] = Object.class;
                v385[1] = Long.TYPE;
                v385[2] = Long.TYPE;
                v394 = MethodType.methodType();
                v396 = new Object[3];
                v396[0] = v369;
                v396[1] = "\u00ec";
                v396[2] = v394;
                v526 = InternalUtil.invokeMethodHandle();
                v526 = InternalUtil.spreadOf();
                v400 = NewGlobalRef(v526);
                v526 = sub_46EF4360ED20(a1, 27601, v400);
            }
            v402 = new Object[3];
            v402[0] = self;
            v408 = Long.valueOf();
            v402[1] = v408;
            v409 = Long.valueOf();
            v402[2] = v409;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef3d304960  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void L(Object[] arg0) {
            byte v8;
            long v11;
            long v17;
            long v22;
            long v23;
            long v24;
            long v28;
            byte v30;
            long v32;
            long v33;
            long v35;
            long v37;
            long v43;
            long v44;
            long v48;
            byte v50;
            long v55;
            long v57;
            long v60;
            long v65;
            long v72;
            long v78;
            long v81;
            long v83;
            long v89;
            long v91;
            long v92;
            long v93;
            long v95;
            long v97;
            long v98;
            long v104;
            long v105;
            long v109;
            long v111;
            long v112;
            long v114;
            long v128;
            long v168;
            long v170;
            long v173;
            long v176;
            long v180;
            long v186;
            long v191;
            long v195;
            long v197;
            long v203;
            long v205;
            long v206;
            long v213;
            long v215;
            long v220;
            long v221;
            long v226;
            long v228;
            long v232;
            long v233;
            long v235;
            long v237;
            long v238;
            long v240;
            long v244;
            long v245;
            long v249;
            long v251;
            long v252;
            long v254;
            long v256;
            long v262;
            long v266;
            long v271;
            long v272;
            long v277;
            long v279;
            long v285;
            long v287;
            long v294;
            long v295;
            long v302;
            long v306;
            long v309;
            long v312;
            long v313;
            long v316;
            long v318;
            long v324;
            long v326;
            long v328;
            long v334;
            long v342;
            long v355;
            long v357;
            long v363;
            long v365;
            long v366;
            long v370;
            long v419;
            long v422;
            long v427;
            long v429;

        if (arg0 == 0) {
            // goto LABEL_49;
        }
        if (arg0.length <= 0) {
            // goto LABEL_49;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_49:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_113;
        }
        v11 = arg0[0].longValue();
        if (((int)(NativeSupport.raw(27602, v427))) == 0) {
            v55 = Object.lookup();
            return;
            v57 = new Class[3];
            v60 = env;
            NativeSupport.raw(a1, v57, 0, MethodHandles.Lookup.class);
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v65 = MethodType.methodType();
            v55.findStatic();
            v72 = new Class[2];
            v78 = GetStaticObjectField(Long.class);
            v72[0] = v78;
            v72[1] = Long.TYPE;
            v81 = MethodType.methodType();
            v83 = new Object[3];
            v83[0] = v55;
            v83[1] = "X";
            v83[2] = v81;
            v427 = InternalUtil.invokeMethodHandle();
            v427 = InternalUtil.spreadOf();
            v89 = NewGlobalRef(v427);
            v427 = sub_46EF4360ED20(a1, 27602, v89);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = v11 ^ nn.d;
        v24 = Long.valueOf();
        v17[1] = v24;
        v28 = InternalUtil.invokeSpread();
        v30 = v28.booleanValue();
        if (self == 0) {
            v91 = env;
            if (NullPointerException.class == 0) {
                v93 = NativeSupport.raw(a1);
                v95 = env;
                if (Pl.class == 0) {
                    // goto LABEL_390;
                }
                if ((NativeSupport.raw(a1, v93, Pl.class)) == 0) {
                    // goto LABEL_391;
                }
                // goto LABEL_83;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
        }
        if (nn.class == 0) {
            // goto LABEL_80;
        }
        v32 = env;
        if (self.c == 0) {
            // goto LABEL_180;
        }
        v33 = NativeSupport.raw(a1, self, self.c);
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        if (((int)(NativeSupport.raw(27603, v427))) != 0) {
            // goto LABEL_29;
        }
        if (Object.class == 0) {
            // goto LABEL_80;
        }
        if (lookup == 0) {
            // goto LABEL_80;
        }
        v168 = Object.lookup();
        // goto LABEL_80;
        v35 = env;
        if (Class.class == 0) {
            // goto LABEL_200;
        }
        v170 = NativeSupport.raw(a1, 3, Class.class, 0);
        v35 = env;
        // label LABEL_200:
        v92 = NativeSupport.raw(a1);
        // goto LABEL_81;
        NativeSupport.raw(a1, MethodType.methodType, 2, v173);
        if (methodType == 0) {
            // goto LABEL_80;
        }
        v176 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        if (nn.class == 0) {
            // goto LABEL_80;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_80;
        }
        v180 = env;
        if (self.findStatic == 0) {
            v92 = NativeSupport.raw(a1);
            // goto LABEL_81;
        }
        NativeSupport.raw(a1, "c");
        v168.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        if (Boolean.class == 0) {
            // goto LABEL_80;
        }
        v32 = env;
        if (Boolean.TYPE == 0) {
            // label LABEL_180:
            v92 = NativeSupport.raw(a1);
            // goto LABEL_81;
        }
        v429 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v35 = env;
        if (Class.class == 0) {
            // goto LABEL_200;
        }
        v186 = NativeSupport.raw(a1, 3, Class.class, 0);
        v35 = env;
        if (Object.class == 0) {
            // goto LABEL_200;
        }
        NativeSupport.raw(a1, v186, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_80:
            v92 = NativeSupport.exceptionOccurred();
            // label LABEL_81:
            v95 = env;
            if (Pl.class == 0) {
                // goto LABEL_390;
            }
            if ((NativeSupport.raw(a1, v92, Pl.class)) == 0) {
                // goto LABEL_391;
            }
            // goto LABEL_83;
        }
        v32 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_180;
        }
        v191 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v186[1] = v191;
        v186[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_80;
        }
        v195 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        v35 = env;
        if (Object.class == 0) {
            // goto LABEL_200;
        }
        v197 = NativeSupport.raw(a1, 3, Object.class, 0, v186, v176);
        v197[0] = v168;
        v197[1] = "\u00ec";
        v197[2] = v195;
        if (InternalUtil.class == 0) {
            // goto LABEL_80;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_80;
        }
        v427 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_80;
        }
        v427 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        v203 = NewGlobalRef(v427);
        v427 = sub_46EF4360ED20(a1, 27603, v203);
        // label LABEL_29:
        v35 = env;
        if (Object.class == 0) {
            // goto LABEL_200;
        }
        v37 = NativeSupport.raw(a1, 3, Object.class, 0);
        v37[0] = v33;
        if (Long.class == 0) {
            // goto LABEL_80;
        }
        if (Long.class == 0) {
            // goto LABEL_80;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_80;
        }
        v43 = Long.valueOf();
        v37[1] = v43;
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        v44 = Long.valueOf();
        v37[2] = v44;
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_80;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_80;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_80;
        }
        v48 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        if (Boolean.class == 0) {
            // goto LABEL_80;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_80;
        }
        v50 = v48.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        if (v50 != 0) {
            // label LABEL_43:
            if ((v23 >= 2) && (v30 != 0)) {
                return;
            }
            // goto LABEL_232;
        }
        if (((int)(NativeSupport.raw(27604, v427))) != 0) {
            // goto LABEL_212;
        }
        if (Object.class == 0) {
            // goto LABEL_227;
        }
        if (lookup == 0) {
            // goto LABEL_227;
        }
        v254 = Object.lookup();
        // goto LABEL_227;
        v294 = env;
        if (Class.class == 0) {
            // goto LABEL_324;
        }
        v295 = NativeSupport.raw(a1, 3, Class.class, 0);
        v294 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_324;
        }
        NativeSupport.raw(a1, v295, 0, MethodHandles.Lookup.class);
        v294 = env;
        if (String.class == 0) {
            // goto LABEL_324;
        }
        NativeSupport.raw(a1, v295, 1, String.class);
        v294 = env;
        if (MethodType.class == 0) {
            // goto LABEL_324;
        }
        NativeSupport.raw(a1, v295, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_227;
        }
        v302 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_227;
        }
        if (nn.class == 0) {
            // goto LABEL_227;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_227;
        }
        v306 = env;
        if (self.findStatic == 0) {
            v252 = NativeSupport.raw(a1);
            // goto LABEL_228;
        }
        v422 = NativeSupport.raw(a1, "c");
        v254.findStatic();
        // goto LABEL_227;
        v294 = env;
        if (Class.class == 0) {
            // label LABEL_324:
            v252 = NativeSupport.raw(a1);
            // goto LABEL_228;
        }
        v309 = NativeSupport.raw(a1, 2, Class.class, 0, v422, v302);
        if (Long.class == 0) {
            // goto LABEL_227;
        }
        v312 = env;
        v313 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v309[0] = v313;
        v309[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_227;
        }
        v316 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_227;
        }
        v294 = env;
        if (Object.class == 0) {
            // goto LABEL_324;
        }
        v318 = NativeSupport.raw(a1, 3, Object.class, 0, v309);
        v318[0] = v254;
        v318[1] = "X";
        v318[2] = v316;
        if (InternalUtil.class == 0) {
            // goto LABEL_227;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_227;
        }
        v427 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_227;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_227;
        }
        v427 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_227;
        }
        v324 = NewGlobalRef(v427);
        v427 = sub_46EF4360ED20(a1, 27604, v324);
        // label LABEL_212:
        v237 = env;
        if (Object.class == 0) {
            v277 = NativeSupport.raw(a1);
            // goto LABEL_265;
        }
        v238 = NativeSupport.raw(a1, 2, Object.class, 0);
        // label LABEL_252:
        v277 = NativeSupport.exceptionOccurred();
        // label LABEL_265:
        v256 = env;
        if (Pl.class == 0) {
            // goto LABEL_268;
        }
        if ((NativeSupport.raw(a1, v277, Pl.class)) == 0) {
            v287 = env;
            // label LABEL_262:
            if ((NativeSupport.raw(a1, v277, Pl.class)) == 0) {
                // goto LABEL_391;
            }
            // goto LABEL_101;
        }
        // label LABEL_83:
        if (((int)(NativeSupport.raw(27605, v427))) != 0) {
            // goto LABEL_84;
        }
        if (Object.class == 0) {
            // goto LABEL_98;
        }
        if (lookup == 0) {
            // goto LABEL_98;
        }
        v114 = Object.lookup();
        // goto LABEL_98;
        v205 = env;
        v206 = NativeSupport.raw(a1, 3, Class.class, 0);
        v205 = env;
        NativeSupport.raw(a1, v206, 0, MethodHandles.Lookup.class);
        v205 = env;
        NativeSupport.raw(a1, v206, 1, String.class);
        v205 = env;
        NativeSupport.raw(a1, v206, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_98;
        }
        v213 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_98;
        }
        // goto LABEL_98;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_98;
        }
        v215 = env;
        if (self.findStatic == 0) {
            v112 = NativeSupport.raw(a1);
            // goto LABEL_99;
        }
        v419 = NativeSupport.raw(a1, "c");
        v114.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_98:
            v112 = NativeSupport.exceptionOccurred();
            // goto LABEL_99;
        }
        if (Pl.class == 0) {
            v128 = NativeSupport.exceptionOccurred();
            // goto LABEL_112;
        }
        v220 = env;
        v221 = NativeSupport.raw(a1, 3, Class.class, 0, v419, v213);
        v220 = env;
        NativeSupport.raw(a1, v221, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_199;
        }
        v226 = env;
        if (Long.TYPE == 0) {
            v233 = NativeSupport.raw(a1);
            // goto LABEL_261;
        }
        v228 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v221[1] = v228;
        v221[2] = Long.TYPE;
        // label LABEL_199:
        // label LABEL_261:
        v287 = env;
        // goto LABEL_262;
        v220 = env;
        v279 = NativeSupport.raw(a1, 3, Object.class, 0, v221);
        v279[0] = v114;
        v279[1] = "X";
        v279[2] = v232;
        v427 = InternalUtil.invokeMethodHandle();
        v427 = InternalUtil.spreadOf();
        v285 = NewGlobalRef(v427);
        v427 = sub_46EF4360ED20(a1, 27605, v285);
        // label LABEL_84:
        v97 = env;
        if (Object.class == 0) {
            v93 = NativeSupport.raw(a1);
            v95 = env;
            if ((NativeSupport.raw(a1, v93, Pl.class)) != 0) {
                // goto LABEL_101;
            }
            // label LABEL_391:
            Throw(v93);
            return;
            // label LABEL_390:
            NativeSupport.raw(a1);
            // goto LABEL_391;
        }
        v98 = NativeSupport.raw(a1, 3, Object.class, 0);
        v98[0] = v93;
        if (Long.class == 0) {
            // goto LABEL_98;
        }
        if (Long.class == 0) {
            // goto LABEL_98;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_98;
        }
        v104 = Long.valueOf();
        v98[1] = v104;
        if (NativeSupport.hasException()) {
            // goto LABEL_98;
        }
        v105 = Long.valueOf();
        v98[2] = v105;
        if (NativeSupport.hasException()) {
            // goto LABEL_98;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_98;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_98;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_98;
        }
        v109 = InternalUtil.invokeSpread();
        v111 = env;
        if (NativeSupport.hasException()) {
            v112 = NativeSupport.raw(a1);
            // goto LABEL_99;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_98;
        }
        if (v109 != 0) {
            Throw(v109);
            // goto LABEL_98;
        }
        v235 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_98;
        v112 = NativeSupport.raw(a1);
        // label LABEL_99:
        v95 = env;
        if ((NativeSupport.raw(a1, v112, Pl.class)) != 0) {
            // goto LABEL_101;
        }
        // goto LABEL_391;
        // goto LABEL_390;
        // goto LABEL_199;
        v233 = NativeSupport.raw(a1);
        // goto LABEL_261;
        v112 = NativeSupport.raw(a1);
        // goto LABEL_99;
        v244 = v240.method();
        v238[0] = v244;
        if ((NativeSupport.hasException()) || (v245 = InternalUtil.class.method(), v238[1] = v245, NativeSupport.hasException())) {
            // label LABEL_227:
            v252 = NativeSupport.exceptionOccurred();
            // goto LABEL_228;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_252;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_252;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_252;
        }
        v249 = InternalUtil.invokeSpread();
        v251 = env;
        if (NativeSupport.hasException()) {
            v252 = NativeSupport.raw(a1);
            // goto LABEL_228;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_227;
        }
        if (v249 == 0) {
            // goto LABEL_43;
        }
        if ((v23 >= 2) && (v30 != 0)) {
            return;
        }
        if (self == 0) {
            v365 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_346;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_345;
            }
        }
        if (nn.class == 0) {
            // label LABEL_345:
            v370 = NativeSupport.exceptionOccurred();
            // goto LABEL_347;
        }
        v365 = env;
        v366 = NativeSupport.raw(a1, self, self.G);
        if (NativeSupport.hasException()) {
            // goto LABEL_345;
        }
        if (CEN.class == 0) {
            // goto LABEL_345;
        }
        if (self.y == 0) {
            // goto LABEL_345;
        }
        if (v366 == 0) {
            v365 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_345;
            // goto LABEL_346;
        }
        v366.y();
        if (NativeSupport.hasException()) {
            // goto LABEL_345;
        }
        // label LABEL_232:
        if (((int)(NativeSupport.raw(27609, v427))) == 0) {
            v326 = Object.lookup();
            return;
            v328 = new Class[3];
            v328[0] = MethodHandles.Lookup.class;
            v328[1] = String.class;
            v328[2] = MethodType.class;
            v334 = MethodType.methodType();
            return;
            v429 = v326.findStatic();
            v342 = new Class[4];
            v342[0] = Object.class;
            v342[1] = Boolean.TYPE;
            v342[2] = Long.TYPE;
            v342[3] = Long.TYPE;
            v355 = MethodType.methodType();
            v357 = new Object[3];
            v357[0] = v326;
            v357[1] = "\u00ec";
            v357[2] = v355;
            v427 = InternalUtil.invokeMethodHandle();
            v427 = InternalUtil.spreadOf();
            v363 = NewGlobalRef(v427);
            v427 = sub_46EF4360ED20(a1, 27609, v363);
        }
        v262 = new Object[4];
        v262[0] = self.c;
        v266 = Boolean.valueOf();
        v262[1] = v266;
        v271 = Long.valueOf();
        v262[2] = v271;
        v272 = Long.valueOf();
        v262[3] = v272;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3d309210  (([Ljava/lang/Object;)V)
    // lift confidence: medium
     void s(Object[] arg0) {
            byte v8;
            long v18;
            long v22;
            long v27;
            long v28;
            long v38;
            long v40;
            long v46;
            long v54;
            long v65;
            long v68;
            long v70;
            long v76;
            Object[] v80 = new Object[2];

        if (arg0 == 0) {
            // goto LABEL_31;
        }
        if (arg0.length <= 0) {
            // goto LABEL_31;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_31:
            return;
        }
        if (arg0[0] != 0) {
            arg0[0].longValue();
            if (((int)(NativeSupport.raw(27610, stack))) == 0) {
                v38 = Object.lookup();
                return;
                v40 = new Class[3];
                v40[0] = MethodHandles.Lookup.class;
                v40[1] = String.class;
                v40[2] = MethodType.class;
                v46 = MethodType.methodType();
                return;
                v38.findStatic();
                v54 = new Class[4];
                v54[0] = Object.class;
                v54[1] = Boolean.TYPE;
                v65 = GetStaticObjectField(Long.class);
                v54[2] = v65;
                v54[3] = Long.TYPE;
                v68 = MethodType.methodType();
                v70 = new Object[3];
                v70[0] = v38;
                v70[1] = "\u00ec";
                v70[2] = v68;
                v76 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v18 = new Object[4];
            v18[0] = self.c;
            v22 = Boolean.valueOf();
            v18[1] = v22;
            v27 = Long.valueOf();
            v18[2] = v27;
            v28 = Long.valueOf();
            v18[3] = v28;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef3d309f10  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void Q(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v33;
            long v34;
            long v40;
            long v41;
            long v45;
            long v52;
            long v54;
            long v61;
            long v69;
            long v75;
            long v78;
            long v80;
            long v86;
            long v88;
            long v89;
            long v90;
            long v92;
            long v94;
            long v95;
            long v101;
            long v102;
            long v106;
            long v108;
            long v109;
            long v112;
            long v119;
            long v121;
            long v126;
            long v127;
            long v132;
            long v134;
            long v138;
            long v139;
            long v142;
            long v147;
            long v148;
            long v152;
            long v155;
            long v157;
            long v164;
            long v169;
            long v178;
            long v180;
            long v186;
            long v188;
            long v190;
            long v193;
            long v197;
            long v199;
            long v206;
            long v212;
            long v216;
            long v218;
            long v224;
            long v226;
            long v228;
            long v234;
            long v238;
            long v245;
            long v246;
            long v247;
            long v248;
            long v250;

        v248 = 0;
        if (arg0 == 0) {
            // goto LABEL_54;
        }
        if (arg0.length <= 0) {
            // goto LABEL_54;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_54:
            return;
        }
        if (arg0[0] == 0) {
            // label LABEL_144:
            return;
        }
        v247 = arg0[0].longValue();
        v15 = nn.d ^ v247;
        if (((int)(NativeSupport.raw(27611, v245))) == 0) {
            v52 = Object.lookup();
            return;
            v54 = new Class[3];
            v54[0] = MethodHandles.Lookup.class;
            v54[1] = String.class;
            v54[2] = MethodType.class;
            v61 = MethodType.methodType();
            v52.findStatic();
            v69 = new Class[2];
            v75 = GetStaticObjectField(Long.class);
            v69[0] = v75;
            v69[1] = Long.TYPE;
            v78 = MethodType.methodType();
            v80 = new Object[3];
            v80[0] = v52;
            v80[1] = "X";
            v80[2] = v78;
            v245 = InternalUtil.invokeMethodHandle();
            v245 = InternalUtil.spreadOf();
            v86 = NewGlobalRef(v245);
            v245 = sub_46EF4360ED20(a1, 27611, v86);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v246 = (int)(v27.booleanValue());
        if (self == 0) {
            v88 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_206;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
        }
        if (nn.class == 0) {
            // goto LABEL_85;
        }
        if (self.T == 0) {
            // goto LABEL_85;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
        }
        if (self == 0) {
            v88 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_206;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
        }
        if (self.z == 0) {
            // goto LABEL_85;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
        }
        if (((int)(NativeSupport.raw(27612, v245))) != 0) {
            // goto LABEL_32;
        }
        // label LABEL_85:
        v89 = NativeSupport.exceptionOccurred();
        // goto LABEL_86;
        v33 = env;
        if (Class.class == 0) {
            // goto LABEL_207;
        }
        v190 = NativeSupport.raw(a1, 3, Class.class, 0);
        v33 = env;
        // label LABEL_207:
        v89 = NativeSupport.raw(a1);
        // goto LABEL_86;
        NativeSupport.raw(a1, v190, 2, v193);
        if (methodType == 0) {
            // goto LABEL_85;
        }
        v197 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
        }
        // goto LABEL_85;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_85;
        }
        v199 = env;
        NativeSupport.raw(a1, "c");
        v188.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
        }
        if (Integer.class == 0) {
            // goto LABEL_85;
        }
        v88 = env;
        v250 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v33 = env;
        if (Class.class == 0) {
            // goto LABEL_207;
        }
        v206 = NativeSupport.raw(a1, 3, Class.class, 0);
        v33 = env;
        if (Object.class == 0) {
            // goto LABEL_207;
        }
        NativeSupport.raw(a1, v206, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_85;
        }
        v88 = env;
        v212 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v206[1] = v212;
        v206[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_85;
        }
        v216 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
        }
        v33 = env;
        v218 = NativeSupport.raw(a1, 3, Object.class, 0, v206, v197);
        v218[0] = v188;
        v218[1] = "\u00ec";
        v218[2] = v216;
        v245 = InternalUtil.invokeMethodHandle();
        v245 = InternalUtil.spreadOf();
        v224 = NewGlobalRef(v245);
        v245 = sub_46EF4360ED20(a1, 27612, v224);
        // label LABEL_32:
        v33 = env;
        v34 = NativeSupport.raw(a1, 3, Object.class, 0);
        v34[0] = self.z;
        v40 = Long.valueOf();
        v34[1] = v40;
        v41 = Long.valueOf();
        v34[2] = v41;
        v45 = InternalUtil.invokeSpread();
        v247 = v45.intValue();
        v248 = v246;
        if (v246 != 0) {
            v248 = 1;
            v247 = v247 == 1;
        }
        if (self.T != 0) {
            self.T.c(v247);
            return;
        }
        // goto LABEL_144;
        return;
        // goto LABEL_85;
        // goto LABEL_207;
        // goto LABEL_85;
        // goto LABEL_207;
        // label LABEL_206:
        v89 = NativeSupport.raw(a1);
        // goto LABEL_86;
        v89 = NativeSupport.raw(a1);
        // label LABEL_86:
        v92 = env;
        if (Pl.class == 0) {
            // label LABEL_147:
            NativeSupport.raw(a1);
            // goto LABEL_148;
        }
        if ((NativeSupport.raw(a1, v89, Pl.class)) == 0) {
            // label LABEL_148:
            Throw(v89);
            return;
        }
        if (((int)(NativeSupport.raw(27613, v245))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_105;
            }
            if (lookup == 0) {
                // goto LABEL_105;
            }
            v108 = Object.lookup();
            // goto LABEL_105;
            v94 = env;
            if (Class.class == 0) {
                // goto LABEL_128;
            }
            v112 = NativeSupport.raw(a1, 3, Class.class, 0);
            v94 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_128;
            }
            NativeSupport.raw(a1, v112, 0, MethodHandles.Lookup.class);
            v94 = env;
            if (String.class == 0) {
                // goto LABEL_128;
            }
            NativeSupport.raw(a1, v112, 1, String.class);
            v94 = env;
            if (MethodType.class == 0) {
                // goto LABEL_128;
            }
            NativeSupport.raw(a1, v112, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_105;
            }
            v119 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
            // goto LABEL_105;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_105;
            }
            v121 = env;
            if (self.findStatic == 0) {
                v109 = NativeSupport.raw(a1);
                // goto LABEL_129;
            }
            v238 = NativeSupport.raw(a1, "c");
            v108.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
            if (Pl.class == 0) {
                v90 = NativeSupport.exceptionOccurred();
                // goto LABEL_148;
            }
            v126 = env;
            v127 = NativeSupport.raw(a1, 3, Class.class, 0, v238, v119, MethodHandles.Lookup.class);
            v126 = env;
            NativeSupport.raw(a1, v127, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_127;
            }
            v132 = env;
            if (Long.TYPE == 0) {
                v139 = NativeSupport.raw(a1);
                // goto LABEL_223;
            }
            v134 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v127[1] = v134;
            v127[2] = Long.TYPE;
            // label LABEL_127:
            // label LABEL_223:
            if ((v139 instanceof Pl) == 0) {
                Throw(v139);
                return;
            }
            // goto LABEL_132;
            v126 = env;
            v228 = NativeSupport.raw(a1, 3, Object.class, 0, v127);
            v228[0] = v108;
            v228[1] = "X";
            v228[2] = v138;
            v245 = InternalUtil.invokeMethodHandle();
            v245 = InternalUtil.spreadOf();
            v234 = NewGlobalRef(v245);
            v245 = sub_46EF4360ED20(a1, 27613, v234);
            // goto LABEL_89;
            // goto LABEL_127;
            v139 = NativeSupport.raw(a1);
            // goto LABEL_223;
        }
        // label LABEL_89:
        v94 = env;
        if (Object.class == 0) {
            // label LABEL_128:
            v109 = NativeSupport.raw(a1);
            // goto LABEL_129;
        }
        v95 = NativeSupport.raw(a1, 3, Object.class, 0);
        v95[0] = v139;
        if (Long.class == 0) {
            // goto LABEL_105;
        }
        if (Long.class == 0) {
            // goto LABEL_105;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_105;
        }
        v101 = Long.valueOf();
        v95[1] = v101;
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        v102 = Long.valueOf();
        v95[2] = v102;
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
        v106 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        if (v106 != 0) {
            Throw();
            // label LABEL_105:
            v109 = NativeSupport.exceptionOccurred();
            // goto LABEL_129;
        }
        v226 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_105;
        v109 = NativeSupport.raw(a1);
        // label LABEL_129:
        v92 = env;
        if (Pl.class == 0) {
            // goto LABEL_147;
        }
        if ((NativeSupport.raw(a1, v109, Pl.class)) == 0) {
            // goto LABEL_148;
        }
        // label LABEL_132:
        if (((int)(NativeSupport.raw(27614, v245))) == 0) {
            v155 = Object.lookup();
            return;
            v157 = new Class[3];
            v157[0] = MethodHandles.Lookup.class;
            v157[1] = String.class;
            v157[2] = MethodType.class;
            v164 = MethodType.methodType();
            return;
            v155.findStatic();
            return;
            v169 = new Class[3];
            v169[0] = Object.class;
            v169[1] = Long.TYPE;
            v169[2] = Long.TYPE;
            v178 = MethodType.methodType();
            v180 = new Object[3];
            v180[0] = v155;
            v180[1] = "X";
            v180[2] = v178;
            v245 = InternalUtil.invokeMethodHandle();
            v245 = InternalUtil.spreadOf();
            v186 = NewGlobalRef(v245);
            v245 = sub_46EF4360ED20(a1, 27614, v186);
        }
        v142 = new Object[3];
        v142[0] = v109;
        v147 = Long.valueOf();
        v142[1] = v147;
        v148 = Long.valueOf();
        v142[2] = v148;
        v152 = InternalUtil.invokeSpread();
        if (v152 != 0) {
            Throw();
            return;
        }
        // goto LABEL_144;
    }

    // native EA: 0x46ef3d30c990  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void e(Object[] arg0) {
            byte v11;
            byte v16;
            long v23;
            long v28;
            long v29;
            long v33;
            long v36;
            long v38;
            long v41;
            long v43;
            long v49;
            long v50;
            long v54;
            long v58;
            long v62;
            long v67;
            long v68;
            long v77;
            long v80;
            long v85;
            long v92;
            long v98;
            long v101;
            long v103;
            long v109;
            long v111;
            long v115;
            long v121;
            long v123;
            long v128;
            long v134;
            long v138;
            long v140;
            long v146;
            long v255;
            long v257;
            long v263;
            long v271;
            long v284;
            long v286;
            long v292;
            long v312;
            long v313;
            long v314;
            long v315;
            long v317;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v11 = arg0[1] instanceof Integer;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[1] == 0) {
            // goto LABEL_196;
        }
        arg0[1].intValue();
        if (arg0.length <= 0) {
            // goto LABEL_197;
        }
        v16 = arg0[0] instanceof Long;
        if (v16 == 0) {
            // goto LABEL_197;
        }
        if (arg0[0] == 0) {
            // label LABEL_196:
            // label LABEL_197:
            return;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(27615, v312))) == 0) {
            v313 = Object.lookup();
            return;
            v77 = new Class[3];
            v80 = env;
            NativeSupport.raw(a1, v77, 0, MethodHandles.Lookup.class);
            v77[1] = String.class;
            v77[2] = MethodType.class;
            v85 = MethodType.methodType();
            v313.findStatic();
            v92 = new Class[2];
            v98 = GetStaticObjectField(Long.class);
            v92[0] = v98;
            v92[1] = Long.TYPE;
            v101 = MethodType.methodType();
            v103 = new Object[3];
            v103[0] = v313;
            v103[1] = "X";
            v103[2] = v101;
            v312 = InternalUtil.invokeMethodHandle();
            v312 = InternalUtil.spreadOf();
            v109 = NewGlobalRef(v312);
            v312 = sub_46EF4360ED20(a1, 27615, v109);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        v33.booleanValue();
        if (self == 0) {
            v36 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_133;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
        }
        if (nn.class == 0) {
            // goto LABEL_100;
        }
        v36 = env;
        if (self.s == 0) {
            // goto LABEL_133;
        }
        v38 = NativeSupport.raw(a1, self, self.s);
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        if (self == 0) {
            v36 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_133;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        if (((int)(NativeSupport.raw(27616, v312))) != 0) {
            // goto LABEL_42;
        }
        if (Object.class == 0) {
            // goto LABEL_100;
        }
        if (lookup == 0) {
            // goto LABEL_100;
        }
        v313 = Object.lookup();
        // goto LABEL_100;
        v41 = env;
        if (Class.class == 0) {
            // goto LABEL_174;
        }
        v115 = NativeSupport.raw(a1, 3, Class.class, 0);
        v41 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_174;
        }
        NativeSupport.raw(a1, v115, 0, MethodHandles.Lookup.class);
        v41 = env;
        if (String.class == 0) {
            // goto LABEL_174;
        }
        NativeSupport.raw(a1, v115, 1, String.class);
        v41 = env;
        if (MethodType.class == 0) {
            // goto LABEL_174;
        }
        NativeSupport.raw(a1, v115, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_100;
        }
        v121 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        // goto LABEL_100;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_100;
        }
        v123 = env;
        NativeSupport.raw(a1, "c");
        v315 = v313.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        if (Integer.class == 0) {
            // goto LABEL_100;
        }
        v36 = env;
        if (Integer.TYPE == 0) {
            // label LABEL_133:
            v111 = NativeSupport.raw(a1);
            // goto LABEL_134;
        }
        v317 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v41 = env;
        if (Class.class == 0) {
            // goto LABEL_174;
        }
        v128 = NativeSupport.raw(a1, 3, Class.class, 0);
        v41 = env;
        if (Object.class == 0) {
            // goto LABEL_174;
        }
        NativeSupport.raw(a1, v128, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_100:
            v111 = NativeSupport.exceptionOccurred();
            // goto LABEL_134;
        }
        v36 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_133;
        }
        v134 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v128[1] = v134;
        v128[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_100;
        }
        v138 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        v41 = env;
        if (Object.class == 0) {
            // goto LABEL_174;
        }
        v140 = NativeSupport.raw(a1, 3, Object.class, 0, v128, v121);
        v140[0] = v313;
        v140[1] = "\u00ec";
        v140[2] = v138;
        if (InternalUtil.class == 0) {
            // goto LABEL_100;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_100;
        }
        v312 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_100;
        }
        v312 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        v146 = NewGlobalRef(v312);
        v312 = sub_46EF4360ED20(a1, 27616, v146);
        // label LABEL_42:
        v41 = env;
        if (Object.class == 0) {
            // label LABEL_174:
            v111 = NativeSupport.raw(a1);
            // goto LABEL_134;
        }
        v43 = NativeSupport.raw(a1, 3, Object.class, 0);
        v43[0] = self.s;
        if (Long.class == 0) {
            // goto LABEL_100;
        }
        if (Long.class == 0) {
            // goto LABEL_100;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_100;
        }
        v49 = Long.valueOf();
        v43[1] = v49;
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        v50 = Long.valueOf();
        v43[2] = v50;
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_100;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_100;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_100;
        }
        v54 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        if (Integer.class == 0) {
            // goto LABEL_100;
        }
        if (self.intValue == 0) {
            // goto LABEL_100;
        }
        v54.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        if (((int)(NativeSupport.raw(27619, v312))) == 0) {
            v255 = Object.lookup();
            return;
            v257 = new Class[3];
            v257[0] = MethodHandles.Lookup.class;
            v257[1] = String.class;
            v257[2] = MethodType.class;
            v263 = MethodType.methodType();
            return;
            v314 = v255.findStatic();
            v271 = new Class[4];
            v271[0] = Object.class;
            v271[1] = Integer.TYPE;
            v271[2] = Long.TYPE;
            v271[3] = Long.TYPE;
            v284 = MethodType.methodType();
            v286 = new Object[3];
            v286[0] = v255;
            v286[1] = "\u00ec";
            v286[2] = v284;
            v312 = InternalUtil.invokeMethodHandle();
            v312 = InternalUtil.spreadOf();
            v292 = NewGlobalRef(v312);
            v312 = sub_46EF4360ED20(a1, 27619, v292);
        }
        v58 = new Object[4];
        v58[0] = v38;
        v62 = Integer.valueOf();
        v58[1] = v62;
        v67 = Long.valueOf();
        v58[2] = v67;
        v68 = Long.valueOf();
        v58[3] = v68;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3d30fe80  (([Ljava/lang/Object;)V)
    // lift confidence: medium
     void T(Object[] arg0) {
            byte v8;
            long v18;
            long v22;
            long v27;
            long v28;
            long v38;
            long v40;
            long v46;
            long v54;
            long v65;
            long v68;
            long v70;
            long v76;
            Object[] v80 = new Object[2];

        if (arg0 == 0) {
            // goto LABEL_31;
        }
        if (arg0.length <= 0) {
            // goto LABEL_31;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_31:
            return;
        }
        if (arg0[0] != 0) {
            arg0[0].longValue();
            if (((int)(NativeSupport.raw(27620, stack))) == 0) {
                v38 = Object.lookup();
                return;
                v40 = new Class[3];
                v40[0] = MethodHandles.Lookup.class;
                v40[1] = String.class;
                v40[2] = MethodType.class;
                v46 = MethodType.methodType();
                return;
                v38.findStatic();
                v54 = new Class[4];
                v54[0] = Object.class;
                v54[1] = Integer.TYPE;
                v65 = GetStaticObjectField(Long.class);
                v54[2] = v65;
                v54[3] = Long.TYPE;
                v68 = MethodType.methodType();
                v70 = new Object[3];
                v70[0] = v38;
                v70[1] = "\u00ec";
                v70[2] = v68;
                v76 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v18 = new Object[4];
            v18[0] = self.s;
            v22 = Integer.valueOf();
            v18[1] = v22;
            v27 = Long.valueOf();
            v18[2] = v27;
            v28 = Long.valueOf();
            v18[3] = v28;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef3d310b80  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void X(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallObjectMethodA x1, CallStaticObjectMethodA x1, CallStaticVoidMethodA x1, ExceptionCheck x402, ExceptionClear x97, ExceptionOccurred x63, GetArrayLength x21, GetObjectArrayElement x2, GetObjectField x3, GetStaticLongField x1, GetStaticObjectField x115, IsInstanceOf x57, NewGlobalRef x39, NewIntArray x1, NewObjectArray x156, NewStringUTF x78, SetIntArrayRegion x19, SetObjectArrayElement x402, Thr
        return;
    }

    // native EA: 0x46ef3d32a420  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void h(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            byte v32;
            long v41;
            long v46;
            long v47;
            long v51;
            long v54;
            long v56;
            long v57;
            long v61;
            long v67;
            long v68;
            long v73;
            long v74;
            long v79;
            long v81;
            long v88;
            long v96;
            long v102;
            long v105;
            long v107;
            long v113;
            long v119;
            long v121;
            long v128;
            long v140;
            long v142;
            long v148;
            long v149;
            long v151;
            long v152;
            long v154;
            long v156;
            long v158;
            long v159;
            long v165;
            long v166;
            long v170;
            long v172;
            long v173;
            long v175;
            long v177;
            long v178;
            long v184;
            long v188;
            long v193;
            long v195;
            long v196;
            long v200;
            long v205;
            long v208;
            long v210;
            long v216;
            long v218;
            long v225;
            long v227;
            long v233;
            long v234;
            long v239;
            long v241;
            long v244;
            long v246;
            long v252;
            long v258;
            long v264;
            long v271;
            long v280;
            long v282;
            long v288;
            long v290;
            long v295;
            long v296;
            long v300;
            long v302;
            long v306;
            long v311;
            long v312;
            long v316;
            long v317;
            long v320;
            long v322;
            long v329;
            long v334;
            long v343;
            long v345;
            long v351;
            long v354;
            long v357;
            byte v359;
            long v361;
            long v364;
            long v366;
            long v367;
            long v374;
            long v376;
            long v382;
            long v383;
            long v388;
            long v390;
            long v393;
            long v395;
            long v401;
            long v404;
            long v406;
            long v407;
            long v414;
            long v416;
            long v420;
            long v426;
            long v428;
            long v431;
            long v433;
            long v439;
            long v441;
            long v442;
            long v448;
            long v449;
            long v453;
            long v460;
            long v471;
            long v474;
            long v479;
            long v483;
            long v489;
            long v491;
            long v493;
            long v499;
            long v501;
            long v507;
            long v513;
            long v515;
            long v519;
            long v525;
            long v527;
            long v531;
            long v535;
            long v536;
            long v538;
            byte v539;
            long v543;
            long v545;
            long v552;
            long v557;
            long v566;
            long v568;
            long v574;
            long v576;
            long v581;
            long v582;
            long v586;
            long v588;
            long v590;
            long v596;
            long v597;
            long v601;
            long v604;
            long v606;
            long v607;
            long v614;
            long v619;
            long v625;
            long v627;
            long v630;
            long v632;
            long v638;
            long v640;
            long v646;
            long v647;
            long v651;
            long v658;
            long v669;
            long v672;
            long v676;
            long v681;
            long v688;
            long v690;
            long v692;
            long v700;
            long v706;
            long v710;
            long v713;
            long v717;
            long v723;
            long v725;
            long v729;
            long v733;
            long v735;
            long v736;
            long v738;
            long v740;
            long v744;
            long v748;
            long v750;
            long v757;
            long v762;
            long v771;
            long v773;
            long v782;
            long v788;
            long v790;
            long v792;
            long v795;
            long v797;
            long v802;
            long v803;
            long v807;
            long v808;
            long v809;
            long v810;
            long v811;
            long v812;
            long v813;
            long v815;
            long v816;

        v810 = 0;
        if (arg0 == 0) {
            // goto LABEL_77;
        }
        if (arg0.length <= 0) {
            // goto LABEL_77;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_77:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_532;
        }
        v809 = arg0[0].longValue();
        v15 = nn.d ^ v809;
        if (((int)(NativeSupport.raw(27660, v807))) == 0) {
            v79 = Object.lookup();
            return;
            v81 = new Class[3];
            v81[0] = MethodHandles.Lookup.class;
            v81[1] = String.class;
            v81[2] = MethodType.class;
            v88 = MethodType.methodType();
            v79.findStatic();
            v96 = new Class[2];
            v102 = GetStaticObjectField(Long.class);
            v96[0] = v102;
            v96[1] = Long.TYPE;
            v105 = MethodType.methodType();
            v107 = new Object[3];
            v107[0] = v79;
            v107[1] = "X";
            v107[2] = v105;
            v807 = InternalUtil.invokeMethodHandle();
            v807 = InternalUtil.spreadOf();
            v113 = NewGlobalRef(v807);
            v807 = sub_46EF4360ED20(a1, 27660, v113);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v808 = (int)(v27.booleanValue());
        v811 = 1;
        if ((((int)v811) >= arg0.length) || (((int)v811) < 0)) {
            // goto LABEL_533;
        }
        v810 = arg0[v811];
        v32 = v810 instanceof Integer;
        if (v32 == 0) {
            // goto LABEL_111;
        }
        if (v810 != 0) {
            v810 = v810.intValue();
            v810 = Integer.valueOf(v810);
            if (self.H != 0) {
                v809 = self.H.get(v810);
                if ((v809 instanceof CNf) != 0) {
                    if (((int)(NativeSupport.raw(27661, v807))) == 0) {
                        v119 = Object.lookup();
                        return;
                        v121 = new Class[3];
                        v121[0] = MethodHandles.Lookup.class;
                        v121[1] = String.class;
                        v121[2] = MethodType.class;
                        v128 = MethodType.methodType();
                        return;
                        v119.findStatic();
                        return;
                        v812 = new Class[2];
                        v812[0] = Long.TYPE;
                        v812[1] = Long.TYPE;
                        v140 = MethodType.methodType();
                        v142 = new Object[3];
                        v142[0] = v119;
                        v142[1] = "X";
                        v142[2] = v140;
                        v807 = InternalUtil.invokeMethodHandle();
                        v807 = InternalUtil.spreadOf();
                        v148 = NewGlobalRef(v807);
                        v807 = sub_46EF4360ED20(a1, 27661, v148);
                    }
                    v41 = new Object[2];
                    v46 = Long.valueOf();
                    v41[0] = v46;
                    v47 = Long.valueOf();
                    v41[1] = v47;
                    v51 = InternalUtil.invokeSpread();
                    if (self == 0) {
                        v151 = env;
                        if (NullPointerException.class == 0) {
                            v149 = NativeSupport.raw(a1);
                            // goto LABEL_148;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // label LABEL_143:
                            v74 = NativeSupport.exceptionOccurred();
                            // goto LABEL_144;
                        }
                    }
                    // label LABEL_140:
                    v149 = NativeSupport.exceptionOccurred();
                    // label LABEL_148:
                    v156 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_728;
                    }
                    if ((NativeSupport.raw(a1, v149, Pl.class)) == 0) {
                        // goto LABEL_729;
                    }
                    // label LABEL_150:
                    if (((int)(NativeSupport.raw(27663, v807))) != 0) {
                        // goto LABEL_151;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_167;
                    }
                    if (lookup == 0) {
                        // goto LABEL_167;
                    }
                    v172 = Object.lookup();
                    // goto LABEL_167;
                    v158 = env;
                    if (Class.class == 0) {
                        // goto LABEL_224;
                    }
                    v218 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v158 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_224;
                    }
                    NativeSupport.raw(a1, v218, 0, MethodHandles.Lookup.class);
                    v158 = env;
                    if (String.class == 0) {
                        // goto LABEL_224;
                    }
                    NativeSupport.raw(a1, v218, 1, String.class);
                    v158 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_224;
                    }
                    NativeSupport.raw(a1, v218, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_167;
                    }
                    v225 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_167;
                    }
                    // goto LABEL_167;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_167;
                    }
                    v227 = env;
                    if (self.findStatic == 0) {
                        v173 = NativeSupport.raw(a1);
                        // goto LABEL_225;
                    }
                    v782 = NativeSupport.raw(a1, "c");
                    v172.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_167;
                    }
                    if (Pl.class == 0) {
                        NativeSupport.exceptionOccurred();
                        // goto LABEL_729;
                    }
                    v233 = env;
                    v234 = NativeSupport.raw(a1, 3, Class.class, 0, v782, v225);
                    v233 = env;
                    NativeSupport.raw(a1, v234, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_223;
                    }
                    v239 = env;
                    if (Long.TYPE == 0) {
                        v252 = NativeSupport.raw(a1);
                        // goto LABEL_285;
                    }
                    v241 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v234[1] = v241;
                    v234[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_223;
                    }
                    v244 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_223;
                    }
                    v233 = env;
                    v246 = NativeSupport.raw(a1, 3, Object.class, 0, v234);
                    v246[0] = v172;
                    v246[1] = "X";
                    v246[2] = v244;
                    v807 = InternalUtil.invokeMethodHandle();
                    v807 = InternalUtil.spreadOf();
                    v354 = NewGlobalRef(v807);
                    v807 = sub_46EF4360ED20(a1, 27663, v354);
                    // label LABEL_151:
                    v158 = env;
                    v159 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v159[0] = v149;
                    if (Long.class == 0) {
                        // goto LABEL_167;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_167;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_167;
                    }
                    v165 = Long.valueOf();
                    v159[1] = v165;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_167;
                    }
                    v166 = Long.valueOf();
                    v159[2] = v166;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_167;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_167;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_167;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_167;
                    }
                    v170 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_167;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_167;
                    }
                    if (v170 != 0) {
                        Throw();
                        // label LABEL_167:
                        v173 = NativeSupport.exceptionOccurred();
                        // goto LABEL_225;
                    }
                    v302 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_167;
                    v173 = NativeSupport.raw(a1);
                    // label LABEL_225:
                    v156 = env;
                    if ((NativeSupport.raw(a1, v173, Pl.class)) != 0) {
                        // label LABEL_287:
                        if (((int)(NativeSupport.raw(27664, v807))) != 0) {
                            // label LABEL_288:
                            v306 = new Object[3];
                            v306[0] = v173;
                            v311 = Long.valueOf();
                            v306[1] = v311;
                            v312 = Long.valueOf();
                            v306[2] = v312;
                            v316 = InternalUtil.invokeSpread();
                            if (v316 != 0) {
                                v317 = env;
                                // label LABEL_730:
                                NativeSupport.raw(a1);
                                return;
                            }
                            // goto LABEL_532;
                            return;
                        }
                        v320 = Object.lookup();
                        return;
                        v322 = new Class[3];
                        v322[0] = MethodHandles.Lookup.class;
                        v322[1] = String.class;
                        v322[2] = MethodType.class;
                        v329 = MethodType.methodType();
                        return;
                        v320.findStatic();
                        return;
                        v334 = new Class[3];
                        v334[0] = Object.class;
                        v334[1] = Long.TYPE;
                        v334[2] = Long.TYPE;
                        v343 = MethodType.methodType();
                        v345 = new Object[3];
                        v345[0] = v320;
                        v345[1] = "X";
                        v345[2] = v343;
                        v807 = InternalUtil.invokeMethodHandle();
                        v807 = InternalUtil.spreadOf();
                        v351 = NewGlobalRef(v807);
                        // label LABEL_727:
                        v807 = sub_46EF4360ED20(a1, 27664, v351);
                        // goto LABEL_288;
                    }
                    // label LABEL_729:
                    v317 = env;
                    // goto LABEL_730;
                    // label LABEL_728:
                    NativeSupport.raw(a1);
                    // goto LABEL_729;
                    // label LABEL_224:
                    v173 = NativeSupport.raw(a1);
                    // goto LABEL_225;
                    // label LABEL_223:
                    v252 = NativeSupport.exceptionOccurred();
                    // label LABEL_285:
                    if ((v252 instanceof Pl) == 0) {
                        v317 = env;
                        // goto LABEL_730;
                    }
                    // goto LABEL_287;
                    v252 = NativeSupport.raw(a1);
                    // goto LABEL_285;
                    v808 = NativeSupport.getField(v252, v54);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_143;
                    }
                    v809 = -1;
                    if (((int)(NativeSupport.raw(27662, v807))) != 0) {
                        // label LABEL_59:
                        v56 = env;
                        if (Object.class == 0) {
                            v149 = NativeSupport.raw(a1);
                            // goto LABEL_148;
                        }
                        v57 = NativeSupport.raw(a1, 4, Object.class, 0);
                        v57[0] = v808;
                        v61 = Integer.valueOf();
                        v57[1] = v61;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_143;
                        }
                        v67 = Long.valueOf();
                        v57[2] = v67;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_143;
                        }
                        v68 = Long.valueOf();
                        v57[3] = v68;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_143;
                        }
                        InternalUtil.invokeSpread();
                        v73 = env;
                        if (NativeSupport.hasException()) {
                            v74 = NativeSupport.raw(a1);
                            // goto LABEL_144;
                        }
                        if ((NativeSupport.raw(a1)) == 0) {
                            if (v809 == 0) {
                                return;
                            }
                            if (v51 == 0) {
                                return;
                            }
                            if (((int)(NativeSupport.raw(27665, v807))) == 0) {
                                v812 = Object.lookup();
                                return;
                                v258 = new Class[3];
                                v258[0] = MethodHandles.Lookup.class;
                                v258[1] = String.class;
                                v258[2] = MethodType.class;
                                v264 = MethodType.methodType();
                                v812 = v812.findStatic();
                                v271 = new Class[3];
                                v271[0] = Object.class;
                                v271[1] = Long.TYPE;
                                v271[2] = Long.TYPE;
                                v280 = MethodType.methodType();
                                v282 = new Object[3];
                                v282[0] = v812;
                                v282[1] = "X";
                                v282[2] = v280;
                                v807 = InternalUtil.invokeMethodHandle();
                                v807 = InternalUtil.spreadOf();
                                v288 = NewGlobalRef(v807);
                                v807 = sub_46EF4360ED20(a1, 27665, v288);
                            }
                            v290 = new Object[3];
                            v290[0] = v809.q;
                            v295 = Long.valueOf();
                            v290[1] = v295;
                            v296 = Long.valueOf();
                            v290[2] = v296;
                            v300 = InternalUtil.invokeSpread();
                            if (v15 < 2) {
                                if (v808 == 0) {
                                    return;
                                }
                                // label LABEL_370:
                                if (CNf.class == 0) {
                                    // goto LABEL_687;
                                }
                                if (self.X == 0) {
                                    // goto LABEL_687;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_476;
                                }
                                if (((int)(NativeSupport.raw(27670, v807))) == 0) {
                                    if (Object.class == 0) {
                                        // goto LABEL_476;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_476;
                                    }
                                    v404 = Object.lookup();
                                    // goto LABEL_476;
                                    v406 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_480;
                                    }
                                    v407 = NativeSupport.raw(a1, 3, Class.class, 0);
                                    v406 = env;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_480;
                                    }
                                    NativeSupport.raw(a1, v407, 0, MethodHandles.Lookup.class);
                                    v406 = env;
                                    if (String.class == 0) {
                                        // goto LABEL_480;
                                    }
                                    NativeSupport.raw(a1, v407, 1, String.class);
                                    v406 = env;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_480;
                                    }
                                    NativeSupport.raw(a1, v407, 2, MethodType.class);
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_476;
                                    }
                                    v414 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_476;
                                    }
                                    // goto LABEL_476;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_476;
                                    }
                                    v416 = env;
                                    if (self.findStatic == 0) {
                                        // goto LABEL_478;
                                    }
                                    v790 = NativeSupport.raw(a1, "c");
                                    v813 = v404.findStatic();
                                    // goto LABEL_476;
                                    v406 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_480;
                                    }
                                    v420 = NativeSupport.raw(a1, 4, Class.class, 0, v790, v414);
                                    v406 = env;
                                    if (Object.class == 0) {
                                        // goto LABEL_480;
                                    }
                                    NativeSupport.raw(a1, v420, 0, Object.class);
                                    v420[1] = Object.class;
                                    if (Long.class == 0) {
                                        // goto LABEL_476;
                                    }
                                    v426 = env;
                                    if (Long.TYPE == 0) {
                                        // goto LABEL_479;
                                    }
                                    v428 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                    v420[2] = v428;
                                    v420[3] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_476;
                                    }
                                    v431 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_476;
                                    }
                                    v406 = env;
                                    if (Object.class == 0) {
                                        // goto LABEL_480;
                                    }
                                    v433 = NativeSupport.raw(a1, 3, Object.class, 0, v420);
                                    v433[0] = v404;
                                    v433[1] = "\u00ec";
                                    v433[2] = v431;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_476;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_476;
                                    }
                                    v807 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_476;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_476;
                                    }
                                    v807 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_476;
                                    }
                                    v439 = NewGlobalRef(v807);
                                    v807 = sub_46EF4360ED20(a1, 27670, v439);
                                }
                                v441 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_663;
                                }
                                v442 = NativeSupport.raw(a1, 4, Object.class, 0);
                                v442[0] = v51;
                                v442[1] = v809.X;
                                if (Long.class == 0) {
                                    // goto LABEL_687;
                                }
                                if (Long.class == 0) {
                                    // goto LABEL_687;
                                }
                                if (Long.valueOf == 0) {
                                    // goto LABEL_687;
                                }
                                v448 = Long.valueOf();
                                v442[2] = v448;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_476;
                                }
                                v449 = Long.valueOf();
                                v442[3] = v449;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_476;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_687;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_687;
                                }
                                if (InternalUtil.invokeSpread == 0) {
                                    // goto LABEL_687;
                                }
                                v453 = InternalUtil.invokeSpread();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_476;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_476;
                                }
                                v811 = v15 ^ 0x50C9D5A65F00;
                                if (((int)(NativeSupport.raw(27671, v807))) != 0) {
                                    // label LABEL_466:
                                    v441 = env;
                                    v527 = NativeSupport.raw(a1, 3, Object.class, 0, v442);
                                    v527[0] = self;
                                    v527[1] = v300;
                                    v531 = Long.valueOf();
                                    v527[2] = v531;
                                    v535 = InternalUtil.invokeSpread();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_476;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_476;
                                    }
                                    if (v453 != 0) {
                                        v808 = v453.thenAccept(v535);
                                        return;
                                    } else {
                                        v744 = env;
                                        if (NullPointerException.class == 0) {
                                            v736 = NativeSupport.raw(a1);
                                            // goto LABEL_696;
                                        }
                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    }
                                    // goto LABEL_687;
                                    // label LABEL_476:
                                    v471 = env;
                                    // goto LABEL_477;
                                    // label LABEL_687:
                                    v736 = NativeSupport.exceptionOccurred();
                                    // goto LABEL_696;
                                    // label LABEL_663:
                                    v736 = NativeSupport.raw(a1);
                                    // label LABEL_696:
                                    v156 = env;
                                    if (Pl.class == 0) {
                                        // goto LABEL_728;
                                    }
                                    if ((NativeSupport.raw(a1, v736, Pl.class)) == 0) {
                                        // goto LABEL_729;
                                    }
                                    // label LABEL_698:
                                    if (((int)(NativeSupport.raw(27672, v807))) != 0) {
                                        // goto LABEL_288;
                                    }
                                    v748 = Object.lookup();
                                    return;
                                    v750 = new Class[3];
                                    v750[0] = MethodHandles.Lookup.class;
                                    v750[1] = String.class;
                                    v750[2] = MethodType.class;
                                    v757 = MethodType.methodType();
                                    return;
                                    v748.findStatic();
                                    return;
                                    v762 = new Class[3];
                                    v762[0] = Object.class;
                                    v762[1] = Long.TYPE;
                                    v762[2] = Long.TYPE;
                                    v771 = MethodType.methodType();
                                    v773 = new Object[3];
                                    v773[0] = v748;
                                    v773[1] = "X";
                                    v773[2] = v771;
                                    v807 = InternalUtil.invokeMethodHandle();
                                    v807 = InternalUtil.spreadOf();
                                    v351 = NewGlobalRef(v807);
                                    // goto LABEL_727;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_476;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_476;
                                }
                                v813 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_476;
                                }
                                if (Void.class == 0) {
                                    // goto LABEL_476;
                                }
                                v426 = env;
                                if (Void.TYPE == 0) {
                                    // goto LABEL_479;
                                }
                                NativeSupport.raw(a1, Void.class, Void.TYPE);
                                v406 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_480;
                                }
                                v460 = NativeSupport.raw(a1, 1, Class.class, 0);
                                v406 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_480;
                                }
                                NativeSupport.raw(a1, v460, 0, Object.class);
                                if (MethodType.class == 0) {
                                    // goto LABEL_476;
                                }
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_476;
                                }
                                v812 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_476;
                                }
                                if (nn.class == 0) {
                                    // goto LABEL_476;
                                }
                                if (MethodHandleNatives.class == 0) {
                                    // goto LABEL_476;
                                }
                                v471 = env;
                                if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                                    // label LABEL_477:
                                    v536 = NativeSupport.raw(a1);
                                    // goto LABEL_481;
                                }
                                NativeSupport.raw(a1, Void.class, Void.TYPE);
                                v406 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_480;
                                }
                                v474 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v406 = env;
                                if (int[].class == 0) {
                                    // goto LABEL_480;
                                }
                                NativeSupport.raw(a1, v474, 0, int[].class);
                                if (Long.class == 0) {
                                    // goto LABEL_476;
                                }
                                v426 = env;
                                if (Long.TYPE == 0) {
                                    // goto LABEL_479;
                                }
                                v479 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v474[1] = v479;
                                v406 = env;
                                if (Boolean.class == 0) {
                                    // goto LABEL_480;
                                }
                                NativeSupport.raw(a1, v474, 2, Boolean.class);
                                if (MethodType.class == 0) {
                                    // goto LABEL_476;
                                }
                                v483 = MethodType.methodType();
                                v416 = env;
                                v802 = NativeSupport.raw(a1, "lambda$remove$1");
                                v815 = MethodHandleNatives.linkMethodHandleConstant();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_476;
                                }
                                if (Void.class == 0) {
                                    // goto LABEL_476;
                                }
                                v426 = env;
                                if (Void.TYPE == 0) {
                                    // goto LABEL_479;
                                }
                                NativeSupport.raw(a1, Void.class, Void.TYPE);
                                v406 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_480;
                                }
                                v489 = NativeSupport.raw(a1, 1, Class.class, 0);
                                v489[0] = Boolean.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_476;
                                }
                                v491 = MethodType.methodType();
                                // goto LABEL_476;
                                v406 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_480;
                                }
                                v493 = NativeSupport.raw(a1, 6, Class.class, 0, v489, nn.class, v802, v483);
                                v406 = env;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_480;
                                }
                                NativeSupport.raw(a1, v493, 0, MethodHandles.Lookup.class);
                                v406 = env;
                                if (String.class == 0) {
                                    // goto LABEL_480;
                                }
                                NativeSupport.raw(a1, v493, 1, String.class);
                                v406 = env;
                                if (MethodType.class == 0) {
                                    // goto LABEL_480;
                                }
                                NativeSupport.raw(a1, v493, 2, MethodType.class);
                                v493[3] = MethodType.class;
                                v406 = env;
                                // label LABEL_480:
                                v536 = NativeSupport.raw(a1);
                                // label LABEL_481:
                                v538 = env;
                                if ((NativeSupport.raw(a1, v536, Pl.class)) == 0) {
                                    // goto LABEL_684;
                                }
                                // goto LABEL_698;
                                // label LABEL_693:
                                NativeSupport.raw(a1);
                                // goto LABEL_684;
                                NativeSupport.raw(a1, v493, 5, v499);
                                v501 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_476;
                                }
                                // goto LABEL_476;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_476;
                                }
                                v416 = env;
                                v792 = NativeSupport.raw(a1, "metafactory");
                                v813.findStatic();
                                // goto LABEL_476;
                                v406 = env;
                                v507 = NativeSupport.raw(a1, 3, Class.class, 0, v792, v501);
                                v507[0] = nn.class;
                                v406 = env;
                                NativeSupport.raw(a1, v507, 1, int[].class);
                                if (Long.class == 0) {
                                    // goto LABEL_476;
                                }
                                v426 = env;
                                v513 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v507[2] = v513;
                                if (MethodType.class == 0) {
                                    // goto LABEL_476;
                                }
                                v515 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_476;
                                }
                                v406 = env;
                                v519 = NativeSupport.raw(a1, 6, Object.class, 0, v507);
                                v519[0] = v813;
                                v519[1] = "accept";
                                v519[2] = v515;
                                v519[3] = v812;
                                v519[4] = v815;
                                v519[5] = v491;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_476;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_476;
                                }
                                v807 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_476;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_476;
                                }
                                v807 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_476;
                                }
                                v525 = NewGlobalRef(v807);
                                v807 = sub_46EF4360ED20(a1, 27671, v525);
                                // goto LABEL_466;
                                // goto LABEL_480;
                                // label LABEL_479:
                                v536 = NativeSupport.raw(a1);
                                // goto LABEL_481;
                                // goto LABEL_480;
                                // label LABEL_478:
                                v536 = NativeSupport.raw(a1);
                                // goto LABEL_481;
                            }
                            if (v808 != 0) {
                                // goto LABEL_370;
                            }
                            if (CNf.class == 0) {
                                v152 = NativeSupport.exceptionOccurred();
                                v361 = env;
                                if (Pl.class == 0) {
                                    NativeSupport.raw(a1);
                                    // label LABEL_684:
                                    Throw(v152);
                                    return;
                                }
                                if ((NativeSupport.raw(a1, v152, Pl.class)) == 0) {
                                    v539 = v152 instanceof Pl;
                                    // label LABEL_691:
                                    if (v539 == 0) {
                                        // goto LABEL_684;
                                    }
                                    // label LABEL_692:
                                    // label LABEL_492:
                                    if (((int)(NativeSupport.raw(27669, v807))) == 0) {
                                        v543 = Object.lookup();
                                        return;
                                        v545 = new Class[3];
                                        v545[0] = MethodHandles.Lookup.class;
                                        v545[1] = String.class;
                                        v545[2] = MethodType.class;
                                        v552 = MethodType.methodType();
                                        return;
                                        v543.findStatic();
                                        return;
                                        v557 = new Class[3];
                                        v557[0] = Object.class;
                                        v557[1] = Long.TYPE;
                                        v557[2] = Long.TYPE;
                                        v566 = MethodType.methodType();
                                        v568 = new Object[3];
                                        v568[0] = v543;
                                        v568[1] = "X";
                                        v568[2] = v566;
                                        v807 = InternalUtil.invokeMethodHandle();
                                        v807 = InternalUtil.spreadOf();
                                        v574 = NewGlobalRef(v807);
                                        v807 = sub_46EF4360ED20(a1, 27669, v574);
                                    }
                                    v576 = new Object[3];
                                    v576[0] = v152;
                                    v581 = Long.valueOf();
                                    v576[1] = v581;
                                    v582 = Long.valueOf();
                                    v576[2] = v582;
                                    v586 = InternalUtil.invokeSpread();
                                    if (v586 != 0) {
                                        Throw();
                                        return;
                                    }
                                    // goto LABEL_532;
                                }
                                // goto LABEL_339;
                            }
                            v357 = env;
                            if (Pl.class == 0) {
                                NativeSupport.raw(a1);
                                // label LABEL_488:
                                // goto LABEL_684;
                            }
                            if ((NativeSupport.raw(a1, v152, Pl.class)) == 0) {
                                v359 = v152 instanceof Pl;
                                // label LABEL_681:
                                if (v359 == 0) {
                                    // goto LABEL_684;
                                }
                                // goto LABEL_692;
                            }
                            // label LABEL_339:
                            if (((int)(NativeSupport.raw(27666, v807))) != 0) {
                                // goto LABEL_537;
                            }
                            v364 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_676;
                            }
                            v366 = env;
                            if (Class.class == 0) {
                                // goto LABEL_670;
                            }
                            v367 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v366 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_670;
                            }
                            NativeSupport.raw(a1, v367, 0, MethodHandles.Lookup.class);
                            v366 = env;
                            if (String.class == 0) {
                                // goto LABEL_670;
                            }
                            NativeSupport.raw(a1, v367, 1, String.class);
                            v366 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_670;
                            }
                            NativeSupport.raw(a1, v367, 2, MethodType.class);
                            v374 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_676;
                            }
                            v376 = env;
                            v788 = NativeSupport.raw(a1, "c");
                            v364.findStatic();
                            v382 = env;
                            v383 = NativeSupport.raw(a1, 3, Class.class, 0, v788, v374);
                            v382 = env;
                            NativeSupport.raw(a1, v383, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_367;
                            }
                            v388 = env;
                            if (Long.TYPE == 0) {
                                v401 = NativeSupport.raw(a1);
                                // goto LABEL_490;
                            }
                            v390 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v383[1] = v390;
                            v383[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_367;
                            }
                            v393 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_367;
                            }
                            v382 = env;
                            v395 = NativeSupport.raw(a1, 3, Object.class, 0, v383);
                            v395[0] = v364;
                            v395[1] = "X";
                            v395[2] = v393;
                            // label LABEL_367:
                            v401 = NativeSupport.exceptionOccurred();
                            // label LABEL_490:
                            if ((v401 instanceof Pl) == 0) {
                                Throw(v401);
                                return;
                            }
                            // goto LABEL_492;
                            v588 = NewGlobalRef(v807);
                            v807 = sub_46EF4360ED20(a1, 27666, v588);
                            // label LABEL_537:
                            v366 = env;
                            v590 = NativeSupport.raw(a1, 3, Object.class, 0, v290);
                            v590[0] = v401;
                            v596 = Long.valueOf();
                            v590[1] = v596;
                            v597 = Long.valueOf();
                            v590[2] = v597;
                            v601 = InternalUtil.invokeSpread();
                            if (v601 != 0) {
                                Throw();
                            } else {
                                v740 = env;
                                if (NullPointerException.class == 0) {
                                    v738 = NativeSupport.raw(a1);
                                    // goto LABEL_689;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                            // goto LABEL_673;
                            // label LABEL_670:
                            v738 = NativeSupport.raw(a1);
                            // label LABEL_689:
                            v538 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_693;
                            }
                            v539 = NativeSupport.raw(a1, v738, Pl.class);
                            // goto LABEL_691;
                            v401 = NativeSupport.raw(a1);
                            // goto LABEL_490;
                            v152 = NativeSupport.exceptionOccurred();
                            // goto LABEL_488;
                            // goto LABEL_676;
                            // goto LABEL_661;
                            // label LABEL_676:
                            v669 = env;
                            // goto LABEL_677;
                            // label LABEL_673:
                            v738 = NativeSupport.exceptionOccurred();
                            // goto LABEL_689;
                            if (v601 != 0) {
                                // goto LABEL_370;
                            }
                            if (CNf.class == 0) {
                                // goto LABEL_676;
                            }
                            if (self.X == 0) {
                                // goto LABEL_676;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_676;
                            }
                            if (((int)(NativeSupport.raw(27667, v807))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_676;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_676;
                                }
                                v604 = Object.lookup();
                                // goto LABEL_676;
                                v606 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_662;
                                }
                                v607 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v606 = env;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_662;
                                }
                                NativeSupport.raw(a1, v607, 0, MethodHandles.Lookup.class);
                                v606 = env;
                                if (String.class == 0) {
                                    // goto LABEL_662;
                                }
                                NativeSupport.raw(a1, v607, 1, String.class);
                                v606 = env;
                                if (MethodType.class == 0) {
                                    // goto LABEL_662;
                                }
                                NativeSupport.raw(a1, v607, 2, MethodType.class);
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_676;
                                }
                                v614 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_676;
                                }
                                // goto LABEL_676;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_676;
                                }
                                v376 = env;
                                if (self.findStatic == 0) {
                                    // goto LABEL_661;
                                }
                                v795 = NativeSupport.raw(a1, "c");
                                v813 = v604.findStatic();
                                // goto LABEL_676;
                                v606 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_662;
                                }
                                v619 = NativeSupport.raw(a1, 4, Class.class, 0, v795, v614);
                                v606 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_662;
                                }
                                NativeSupport.raw(a1, v619, 0, Object.class);
                                v619[1] = Object.class;
                                if (Long.class == 0) {
                                    // goto LABEL_676;
                                }
                                v625 = env;
                                if (Long.TYPE == 0) {
                                    // goto LABEL_678;
                                }
                                v627 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v619[2] = v627;
                                v619[3] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_676;
                                }
                                v630 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_676;
                                }
                                v606 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_662;
                                }
                                v632 = NativeSupport.raw(a1, 3, Object.class, 0, v619);
                                v632[0] = v604;
                                v632[1] = "\u00ec";
                                v632[2] = v630;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_676;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_676;
                                }
                                v807 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_676;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_676;
                                }
                                v807 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_676;
                                }
                                v638 = NewGlobalRef(v807);
                                v807 = sub_46EF4360ED20(a1, 27667, v638);
                            }
                            v606 = env;
                            if (Object.class == 0) {
                                // goto LABEL_662;
                            }
                            v640 = NativeSupport.raw(a1, 4, Object.class, 0);
                            v640[0] = v51;
                            v640[1] = v809.X;
                            if (Long.class == 0) {
                                // goto LABEL_676;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_676;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_676;
                            }
                            v646 = Long.valueOf();
                            v640[2] = v646;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_676;
                            }
                            v647 = Long.valueOf();
                            v640[3] = v647;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_676;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_676;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_676;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_676;
                            }
                            v651 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_676;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_676;
                            }
                            v810 = v15 ^ 0x29E86CB9A943;
                            if (((int)(NativeSupport.raw(27668, v807))) != 0) {
                                // label LABEL_646:
                                v606 = env;
                                v725 = NativeSupport.raw(a1, 3, Object.class, 0, v640);
                                v725[0] = self;
                                if (Long.class == 0) {
                                    // goto LABEL_676;
                                }
                                if (Long.class == 0) {
                                    // goto LABEL_676;
                                }
                                if (Long.valueOf == 0) {
                                    // goto LABEL_676;
                                }
                                v729 = Long.valueOf();
                                v725[1] = v729;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_676;
                                }
                                v725[2] = v812;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_676;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_676;
                                }
                                if (InternalUtil.invokeSpread == 0) {
                                    // goto LABEL_676;
                                }
                                v733 = InternalUtil.invokeSpread();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_676;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_676;
                                }
                                if (CompletableFuture.class == 0) {
                                    // goto LABEL_676;
                                }
                                if (self.thenAccept == 0) {
                                    // goto LABEL_676;
                                }
                                if (v651 != 0) {
                                    v808 = v651.thenAccept(v733);
                                    return;
                                    // goto LABEL_676;
                                }
                                v625 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // goto LABEL_676;
                                // goto LABEL_678;
                                // label LABEL_662:
                                v735 = NativeSupport.raw(a1);
                                // goto LABEL_679;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_676;
                            }
                            if (lookup == 0) {
                                // goto LABEL_676;
                            }
                            v813 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_676;
                            }
                            if (Void.class == 0) {
                                // goto LABEL_676;
                            }
                            v625 = env;
                            if (Void.TYPE == 0) {
                                // goto LABEL_678;
                            }
                            NativeSupport.raw(a1, Void.class, Void.TYPE);
                            v606 = env;
                            if (Class.class == 0) {
                                // goto LABEL_662;
                            }
                            v658 = NativeSupport.raw(a1, 1, Class.class, 0);
                            v606 = env;
                            if (Object.class == 0) {
                                // goto LABEL_662;
                            }
                            NativeSupport.raw(a1, v658, 0, Object.class);
                            if (MethodType.class == 0) {
                                // goto LABEL_676;
                            }
                            if (MethodType.methodType == 0) {
                                // goto LABEL_676;
                            }
                            v812 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_676;
                            }
                            if (nn.class == 0) {
                                // goto LABEL_676;
                            }
                            if (MethodHandleNatives.class == 0) {
                                // goto LABEL_676;
                            }
                            v669 = env;
                            if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                                // label LABEL_677:
                                v735 = NativeSupport.raw(a1);
                                // goto LABEL_679;
                            }
                            NativeSupport.raw(a1, Void.class, Void.TYPE);
                            v606 = env;
                            if (Class.class == 0) {
                                // goto LABEL_662;
                            }
                            v672 = NativeSupport.raw(a1, 3, Class.class, 0);
                            if (Long.class == 0) {
                                // goto LABEL_676;
                            }
                            v625 = env;
                            if (Long.TYPE == 0) {
                                // label LABEL_678:
                                v735 = NativeSupport.raw(a1);
                                // goto LABEL_679;
                            }
                            v676 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v672[0] = v676;
                            v606 = env;
                            if (int[].class == 0) {
                                // goto LABEL_662;
                            }
                            NativeSupport.raw(a1, v672, 1, int[].class);
                            v606 = env;
                            if (Boolean.class == 0) {
                                // goto LABEL_662;
                            }
                            NativeSupport.raw(a1, v672, 2, Boolean.class);
                            if (MethodType.class == 0) {
                                // goto LABEL_676;
                            }
                            v681 = MethodType.methodType();
                            v376 = env;
                            v803 = NativeSupport.raw(a1, "lambda$remove$0");
                            v815 = MethodHandleNatives.linkMethodHandleConstant();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_676;
                            }
                            if (Void.class == 0) {
                                // goto LABEL_676;
                            }
                            v625 = env;
                            if (Void.TYPE == 0) {
                                // goto LABEL_678;
                            }
                            NativeSupport.raw(a1, Void.class, Void.TYPE);
                            v606 = env;
                            if (Class.class == 0) {
                                // goto LABEL_662;
                            }
                            v688 = NativeSupport.raw(a1, 1, Class.class, 0);
                            v688[0] = Boolean.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_676;
                            }
                            v690 = MethodType.methodType();
                            // goto LABEL_676;
                            v606 = env;
                            if (Class.class == 0) {
                                // goto LABEL_662;
                            }
                            v692 = NativeSupport.raw(a1, 6, Class.class, 0, v688, nn.class, v803, v681);
                            v606 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_662;
                            }
                            NativeSupport.raw(a1, v692, 0, MethodHandles.Lookup.class);
                            v606 = env;
                            if (String.class == 0) {
                                // goto LABEL_662;
                            }
                            NativeSupport.raw(a1, v692, 1, String.class);
                            v606 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_662;
                            }
                            NativeSupport.raw(a1, v692, 2, MethodType.class);
                            v692[3] = MethodType.class;
                            v606 = env;
                            if (MethodHandle.class == 0) {
                                // goto LABEL_662;
                            }
                            NativeSupport.raw(a1, v692, 4, MethodHandle.class);
                            v606 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_662;
                            }
                            NativeSupport.raw(a1, v692, 5, MethodType.class);
                            v700 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_676;
                            }
                            // goto LABEL_676;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_676;
                            }
                            v376 = env;
                            v797 = NativeSupport.raw(a1, "metafactory");
                            v813.findStatic();
                            // goto LABEL_676;
                            v606 = env;
                            if (Class.class == 0) {
                                // goto LABEL_662;
                            }
                            v706 = NativeSupport.raw(a1, 3, Class.class, 0, v797, v700);
                            v706[0] = nn.class;
                            if (Long.class == 0) {
                                // goto LABEL_676;
                            }
                            v625 = env;
                            v710 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v706[1] = v710;
                            v606 = env;
                            if (int[].class == 0) {
                                // goto LABEL_662;
                            }
                            NativeSupport.raw(a1, v706, 2, int[].class);
                            if (MethodType.class == 0) {
                                // goto LABEL_676;
                            }
                            v713 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_676;
                            }
                            v606 = env;
                            if (Object.class == 0) {
                                // goto LABEL_662;
                            }
                            v717 = NativeSupport.raw(a1, 6, Object.class, 0, v706);
                            v717[0] = v813;
                            v717[1] = "accept";
                            v717[2] = v713;
                            v717[3] = v812;
                            v717[4] = v815;
                            v717[5] = v690;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_676;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_676;
                            }
                            v807 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_676;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_676;
                            }
                            v807 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_676;
                            }
                            v723 = NewGlobalRef(v807);
                            v807 = sub_46EF4360ED20(a1, 27668, v723);
                            // goto LABEL_646;
                            // goto LABEL_678;
                            // label LABEL_661:
                            v735 = NativeSupport.raw(a1);
                            // label LABEL_679:
                            v154 = env;
                            if (Pl.class == 0) {
                                // label LABEL_683:
                                NativeSupport.raw(a1);
                                // goto LABEL_684;
                            }
                            v359 = NativeSupport.raw(a1, v735, Pl.class);
                            // goto LABEL_681;
                        }
                        // goto LABEL_143;
                        // goto LABEL_140;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_143;
                    }
                    if (lookup == 0) {
                        // goto LABEL_143;
                    }
                    v175 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_143;
                    }
                    if (CallSite.class == 0) {
                        // goto LABEL_143;
                    }
                    v177 = env;
                    if (Class.class == 0) {
                        // goto LABEL_281;
                    }
                    v178 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v177 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_281;
                    }
                    NativeSupport.raw(a1, v178, 0, MethodHandles.Lookup.class);
                    v177 = env;
                    if (String.class == 0) {
                        // goto LABEL_281;
                    }
                    NativeSupport.raw(a1, v178, 1, String.class);
                    v177 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_281;
                    }
                    NativeSupport.raw(a1, v178, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_143;
                    }
                    v184 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_143;
                    }
                    if (nn.class == 0) {
                        // goto LABEL_143;
                    }
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_143;
                    }
                    v188 = env;
                    if (self.findStatic == 0) {
                        v74 = NativeSupport.raw(a1);
                        // goto LABEL_144;
                    }
                    NativeSupport.raw(a1, "c");
                    v812 = v175.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_143;
                    }
                    if (Void.class == 0) {
                        // goto LABEL_143;
                    }
                    v193 = env;
                    v816 = NativeSupport.raw(a1, Void.class, Void.TYPE);
                    v177 = env;
                    // label LABEL_281:
                    v74 = NativeSupport.raw(a1);
                    // label LABEL_144:
                    v154 = env;
                    if ((NativeSupport.raw(a1, v74, Pl.class)) == 0) {
                        // goto LABEL_684;
                    }
                    // goto LABEL_150;
                    // goto LABEL_683;
                    NativeSupport.raw(a1, v195, 0, v196);
                    if (Integer.class == 0) {
                        // goto LABEL_143;
                    }
                    v193 = env;
                    v200 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v195[1] = v200;
                    if (Long.class == 0) {
                        // goto LABEL_143;
                    }
                    v193 = env;
                    v205 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v195[2] = v205;
                    v195[3] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_143;
                    }
                    v208 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_143;
                    }
                    v177 = env;
                    v210 = NativeSupport.raw(a1, 3, Object.class, 0, v195, v184);
                    v210[0] = v175;
                    v210[1] = "\u00ec";
                    v210[2] = v208;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_143;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_143;
                    }
                    v807 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_143;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_143;
                    }
                    v807 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_143;
                    }
                    v216 = NewGlobalRef(v807);
                    v807 = sub_46EF4360ED20(a1, 27662, v216);
                    // goto LABEL_59;
                    // goto LABEL_281;
                    v74 = NativeSupport.raw(a1);
                    // goto LABEL_144;
                }
                // label LABEL_111:
                // goto LABEL_533;
            }
        }
        // label LABEL_532:
        // label LABEL_533:
    }

    // native EA: 0x46ef3d3332b0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void Y(Object[] arg0) {
            byte v8;
            long v15;
            byte v19;
            long v27;
            long v32;
            long v33;
            long v37;
            long v41;
            long v46;
            long v47;
            long v51;
            long v55;
            long v57;
            long v63;
            long v69;
            long v79;
            long v81;
            long v87;
            long v89;
            long v94;
            long v95;
            long v98;
            long v105;
            long v117;
            long v126;
            long v131;
            long v133;
            long v135;
            long v143;
            long v149;
            long v156;
            long v160;
            long v164;
            long v166;
            long v170;
            long v174;
            long v185;
            long v187;
            long v194;
            long v200;
            long v206;
            long v209;
            long v211;
            long v217;
            long v219;
            long v221;
            long v224;
            long v229;
            long v235;
            long v243;
            long v245;
            long v251;
            long v261;
            long v262;
            long v263;
            long v264;
            long v265;
            long v266;
            long v267;
            long v269;
            long v270;

        v267 = 0;
        if (arg0 == 0) {
            // goto LABEL_164;
        }
        if (arg0.length <= 0) {
            // goto LABEL_164;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_164:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_166;
        }
        v266 = arg0[0].longValue();
        v15 = nn.d ^ v266;
        v269 = v15 ^ 0x2B0B4A5D724A;
        v266 = v15 ^ 0x2B0B4A5D724A;
        if (self == 0) {
        }
        v267 = 1;
        if ((((int)v267) >= arg0.length) || (((int)v267) < 0)) {
            // goto LABEL_167;
        }
        v266 = arg0[v267];
        v19 = v266 instanceof Integer;
        if (v19 == 0) {
            // label LABEL_175:
            // label LABEL_167:
            return;
        }
        if (v266 == 0) {
            // goto LABEL_166;
        }
        v266 = v266.intValue();
        v266 = Integer.valueOf(v266);
        if (self.H == 0) {
            // label LABEL_166:
            // goto LABEL_167;
        }
        v265 = self.H.get(v266);
        if ((v265 instanceof CNf) == 0) {
            // goto LABEL_175;
        }
        if (((int)(NativeSupport.raw(27673, v261))) == 0) {
            v185 = Object.lookup();
            return;
            v187 = new Class[3];
            v187[0] = MethodHandles.Lookup.class;
            v187[1] = String.class;
            v187[2] = MethodType.class;
            v194 = MethodType.methodType();
            v263 = v185.findStatic();
            return;
            v200 = new Class[2];
            v206 = GetStaticObjectField(Long.class);
            v200[0] = v206;
            v200[1] = Long.TYPE;
            v209 = MethodType.methodType();
            v211 = new Object[3];
            v211[0] = v185;
            v211[1] = "X";
            v211[2] = v209;
            v261 = InternalUtil.invokeMethodHandle();
            v261 = InternalUtil.spreadOf();
            v217 = NewGlobalRef(v261);
            v261 = sub_46EF4360ED20(a1, 27673, v217);
        }
        v27 = new Object[2];
        v32 = Long.valueOf();
        v27[0] = v32;
        v33 = Long.valueOf();
        v27[1] = v33;
        v37 = InternalUtil.invokeSpread();
        if (v37 != 0) {
            if (((int)(NativeSupport.raw(27675, v261))) == 0) {
                v219 = Object.lookup();
                return;
                v221 = new Class[3];
                v224 = env;
                NativeSupport.raw(a1, v221, 0, MethodHandles.Lookup.class);
                v221[1] = String.class;
                v221[2] = MethodType.class;
                v229 = MethodType.methodType();
                v262 = v219.findStatic();
                return;
                v235 = new Class[3];
                v235[0] = Object.class;
                v235[1] = Long.TYPE;
                v235[2] = Long.TYPE;
                v243 = MethodType.methodType();
                v245 = new Object[3];
                v245[0] = v219;
                v245[1] = "X";
                v245[2] = v243;
                v261 = InternalUtil.invokeMethodHandle();
                v261 = InternalUtil.spreadOf();
                v251 = NewGlobalRef(v261);
                v261 = sub_46EF4360ED20(a1, 27675, v251);
            }
            v41 = new Object[3];
            v41[0] = v265.q;
            v46 = Long.valueOf();
            v41[1] = v46;
            v47 = Long.valueOf();
            v41[2] = v47;
            v51 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(27676, v261))) == 0) {
                v55 = Object.lookup();
                return;
                v57 = new Class[3];
                v57[0] = MethodHandles.Lookup.class;
                v57[1] = String.class;
                v57[2] = MethodType.class;
                v63 = MethodType.methodType();
                return;
                v264 = v55.findStatic();
                return;
                v69 = new Class[4];
                v69[0] = Object.class;
                v69[1] = Object.class;
                v69[2] = Long.TYPE;
                v69[3] = Long.TYPE;
                v79 = MethodType.methodType();
                v81 = new Object[3];
                v81[0] = v55;
                v81[1] = "\u00ec";
                v81[2] = v79;
                v261 = InternalUtil.invokeMethodHandle();
                v261 = InternalUtil.spreadOf();
                v87 = NewGlobalRef(v261);
                v261 = sub_46EF4360ED20(a1, 27676, v87);
            }
            v89 = new Object[4];
            v89[0] = v37;
            v89[1] = v265.X;
            v94 = Long.valueOf();
            v89[2] = v94;
            v95 = Long.valueOf();
            v89[3] = v95;
            v98 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(27677, v261))) == 0) {
                v262 = Object.lookup();
                v105 = new Class[1];
                v105[0] = Object.class;
                v263 = MethodType.methodType();
                v117 = new Class[3];
                v117[0] = int[].class;
                v117[1] = Long.TYPE;
                v117[2] = Boolean.class;
                v126 = MethodType.methodType();
                v270 = MethodHandleNatives.linkMethodHandleConstant();
                v131 = new Class[1];
                v131[0] = Boolean.class;
                v133 = MethodType.methodType();
                return;
                v135 = new Class[6];
                v135[0] = MethodHandles.Lookup.class;
                v135[1] = String.class;
                v135[2] = MethodType.class;
                v135[3] = MethodType.class;
                v135[4] = MethodHandle.class;
                v135[5] = MethodType.class;
                v143 = MethodType.methodType();
                return;
                v262 = v262.findStatic();
                return;
                v149 = new Class[3];
                v149[0] = nn.class;
                v149[1] = int[].class;
                v149[2] = Long.TYPE;
                v156 = MethodType.methodType();
                v160 = new Object[6];
                v160[0] = v262;
                v160[1] = "accept";
                v160[2] = v156;
                v160[3] = v263;
                v160[4] = v270;
                v160[5] = v133;
                v261 = InternalUtil.invokeMethodHandle();
                v261 = InternalUtil.spreadOf();
                v164 = NewGlobalRef(v261);
                v261 = sub_46EF4360ED20(a1, 27677, v164);
            }
            v166 = new Object[3];
            v166[0] = self;
            v166[1] = v51;
            v170 = Long.valueOf();
            v166[2] = v170;
            v174 = InternalUtil.invokeSpread();
            if (v98 != 0) {
                v265 = v98.thenAccept(v174);
                return;
            }
            // goto LABEL_166;
        }
    }

    // native EA: 0x46ef3d336270  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void f(Object[] arg0) {
            byte v8;
            long v15;
            byte v19;
            long v27;
            long v32;
            long v33;
            long v37;
            long v41;
            long v46;
            long v47;
            long v51;
            long v55;
            long v57;
            long v63;
            long v69;
            long v79;
            long v81;
            long v87;
            long v89;
            long v94;
            long v95;
            long v98;
            long v105;
            long v117;
            long v132;
            long v137;
            long v140;
            long v148;
            long v154;
            long v167;
            long v172;
            long v176;
            long v178;
            long v182;
            long v187;
            long v188;
            long v192;
            long v203;
            long v205;
            long v212;
            long v218;
            long v224;
            long v227;
            long v229;
            long v235;
            long v237;
            long v239;
            long v242;
            long v247;
            long v253;
            long v261;
            long v263;
            long v269;
            long v278;
            long v279;
            long v280;
            long v281;
            long v282;
            long v283;
            long v284;
            long v285;
            int v287;
            long v288;
            long v289;
            long v290;

        v284 = 0;
        if (arg0 == 0) {
            // goto LABEL_172;
        }
        if (arg0.length <= 0) {
            // goto LABEL_172;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_172:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_174;
        }
        v283 = arg0[0].longValue();
        v15 = nn.d ^ v283;
        v283 = v15 ^ 0x1E157E68FFF;
        v285 = 48;
        v288 = v15 ^ 0x1E157E68FFF;
        v284 = ((int)v15) ^ 0x8FFF;
        if (self == 0) {
        }
        v284 = 1;
        if ((((int)v284) >= arg0.length) || (((int)v284) < 0)) {
            // goto LABEL_175;
        }
        v283 = arg0[v284];
        v19 = v283 instanceof Integer;
        if (v19 == 0) {
            // label LABEL_183:
            // label LABEL_175:
            return;
        }
        if (v283 == 0) {
            // goto LABEL_174;
        }
        v283 = v283.intValue();
        v283 = Integer.valueOf(v283);
        if (self.H == 0) {
            // label LABEL_174:
            // goto LABEL_175;
        }
        v282 = self.H.get(v283);
        if ((v282 instanceof CNf) == 0) {
            // goto LABEL_183;
        }
        if (((int)(NativeSupport.raw(27678, v278))) == 0) {
            v203 = Object.lookup();
            return;
            v205 = new Class[3];
            v205[0] = MethodHandles.Lookup.class;
            v205[1] = String.class;
            v205[2] = MethodType.class;
            v212 = MethodType.methodType();
            v280 = v203.findStatic();
            return;
            v218 = new Class[2];
            v224 = GetStaticObjectField(Long.class);
            v218[0] = v224;
            v218[1] = Long.TYPE;
            v227 = MethodType.methodType();
            v229 = new Object[3];
            v229[0] = v203;
            v229[1] = "X";
            v229[2] = v227;
            v278 = InternalUtil.invokeMethodHandle();
            v278 = InternalUtil.spreadOf();
            v235 = NewGlobalRef(v278);
            v278 = sub_46EF4360ED20(a1, 27678, v235);
        }
        v27 = new Object[2];
        v32 = Long.valueOf();
        v27[0] = v32;
        v33 = Long.valueOf();
        v27[1] = v33;
        v37 = InternalUtil.invokeSpread();
        if (v37 != 0) {
            if (((int)(NativeSupport.raw(27680, v278))) == 0) {
                v237 = Object.lookup();
                return;
                v239 = new Class[3];
                v242 = env;
                NativeSupport.raw(a1, v239, 0, MethodHandles.Lookup.class);
                v239[1] = String.class;
                v239[2] = MethodType.class;
                v247 = MethodType.methodType();
                v279 = v237.findStatic();
                return;
                v253 = new Class[3];
                v253[0] = Object.class;
                v253[1] = Long.TYPE;
                v253[2] = Long.TYPE;
                v261 = MethodType.methodType();
                v263 = new Object[3];
                v263[0] = v237;
                v263[1] = "X";
                v263[2] = v261;
                v278 = InternalUtil.invokeMethodHandle();
                v278 = InternalUtil.spreadOf();
                v269 = NewGlobalRef(v278);
                v278 = sub_46EF4360ED20(a1, 27680, v269);
            }
            v41 = new Object[3];
            v41[0] = v282.q;
            v46 = Long.valueOf();
            v41[1] = v46;
            v47 = Long.valueOf();
            v41[2] = v47;
            v51 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(27681, v278))) == 0) {
                v55 = Object.lookup();
                return;
                v57 = new Class[3];
                v57[0] = MethodHandles.Lookup.class;
                v57[1] = String.class;
                v57[2] = MethodType.class;
                v63 = MethodType.methodType();
                return;
                v281 = v55.findStatic();
                return;
                v69 = new Class[4];
                v69[0] = Object.class;
                v69[1] = Object.class;
                v69[2] = Long.TYPE;
                v69[3] = Long.TYPE;
                v79 = MethodType.methodType();
                v81 = new Object[3];
                v81[0] = v55;
                v81[1] = "\u00ec";
                v81[2] = v79;
                v278 = InternalUtil.invokeMethodHandle();
                v278 = InternalUtil.spreadOf();
                v87 = NewGlobalRef(v278);
                v278 = sub_46EF4360ED20(a1, 27681, v87);
            }
            v89 = new Object[4];
            v89[0] = v37;
            v89[1] = v282.X;
            v94 = Long.valueOf();
            v89[2] = v94;
            v95 = Long.valueOf();
            v89[3] = v95;
            v98 = InternalUtil.invokeSpread();
            v284 = (int)(v288 >>> 32);
            v285 = WORD1(v288);
            v287 = (int)v288;
            if (((int)(NativeSupport.raw(27682, v278))) == 0) {
                v279 = Object.lookup();
                v105 = new Class[1];
                v105[0] = Object.class;
                v280 = MethodType.methodType();
                v117 = new Class[5];
                v117[0] = Integer.TYPE;
                v117[1] = Character.TYPE;
                v117[2] = int[].class;
                v117[3] = Character.TYPE;
                v117[4] = Boolean.class;
                v132 = MethodType.methodType();
                v289 = MethodHandleNatives.linkMethodHandleConstant();
                v137 = new Class[1];
                v137[0] = Boolean.class;
                v290 = MethodType.methodType();
                return;
                v140 = new Class[6];
                v140[0] = MethodHandles.Lookup.class;
                v140[1] = String.class;
                v140[2] = MethodType.class;
                v140[3] = MethodType.class;
                v140[4] = MethodHandle.class;
                v140[5] = MethodType.class;
                v148 = MethodType.methodType();
                return;
                v279 = v279.findStatic();
                return;
                v154 = new Class[5];
                v154[0] = nn.class;
                v154[1] = Integer.TYPE;
                v154[2] = Character.TYPE;
                v154[3] = int[].class;
                v154[4] = Character.TYPE;
                v167 = MethodType.methodType();
                v172 = new Object[6];
                v172[0] = v279;
                v172[1] = "accept";
                v172[2] = v167;
                v172[3] = v280;
                v172[4] = v289;
                v172[5] = v290;
                v278 = InternalUtil.invokeMethodHandle();
                v278 = InternalUtil.spreadOf();
                v176 = NewGlobalRef(v278);
                v278 = sub_46EF4360ED20(a1, 27682, v176);
            }
            v178 = new Object[5];
            v178[0] = self;
            v182 = Integer.valueOf();
            v178[1] = v182;
            v187 = Character.valueOf();
            v178[2] = v187;
            v178[3] = v51;
            v188 = Character.valueOf();
            v178[4] = v188;
            v192 = InternalUtil.invokeSpread();
            if (v98 != 0) {
                v282 = v98.thenAccept(v192);
                return;
            }
            // goto LABEL_174;
        }
    }

    // native EA: 0x46ef3d3394f0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void m(Object[] arg0) {
            byte v11;
            long v18;
            long v19;
            byte v23;
            long v31;
            long v36;
            long v37;
            long v41;
            long v45;
            long v51;
            long v52;
            long v53;
            long v57;
            long v60;
            long v62;
            long v68;
            long v74;
            long v84;
            long v86;
            long v92;
            long v94;
            long v99;
            long v100;
            long v103;
            long v110;
            long v122;
            long v131;
            long v136;
            long v138;
            long v140;
            long v148;
            long v154;
            long v161;
            long v165;
            long v169;
            long v171;
            long v175;
            long v179;
            long v187;
            long v189;
            long v192;
            long v197;
            long v211;
            long v213;
            long v219;
            long v222;
            long v225;
            long v230;
            long v236;
            long v239;
            long v247;
            long v249;
            long v255;
            long v268;
            long v269;
            long v270;
            long v271;
            long v272;
            long v273;
            long v274;
            long v275;
            long v277;

        v275 = 1;
        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[1] == 0) {
            // goto LABEL_166;
        }
        v274 = arg0[1].longValue();
        v18 = nn.d ^ v274;
        v19 = v18 ^ 0x41BE9EC0C48C;
        v274 = v18 ^ 0x41BE9EC0C48C;
        v275 = 0;
        if ((((int)v275) >= arg0.length) || ((v275 & 0x80000000) != 0)) {
        } else {
            v274 = arg0[v275];
            v23 = v274 instanceof Integer;
            if (v23 != 0) {
                if (v274 == 0) {
                    // goto LABEL_166;
                }
                v274 = v274.intValue();
                v274 = Integer.valueOf(v274);
                if (self.H == 0) {
                    // goto LABEL_166;
                }
                v273 = self.H.get(v274);
                if ((v273 instanceof CNf) != 0) {
                    if (((int)(NativeSupport.raw(27683, v268))) == 0) {
                        v187 = Object.lookup();
                        return;
                        v189 = new Class[3];
                        v192 = env;
                        NativeSupport.raw(a1, v189, 0, MethodHandles.Lookup.class);
                        v189[1] = String.class;
                        v189[2] = MethodType.class;
                        v197 = MethodType.methodType();
                        v271 = v187.findStatic();
                        return;
                        v270 = new Class[2];
                        v270[0] = Long.TYPE;
                        v270[1] = Long.TYPE;
                        v211 = MethodType.methodType();
                        v213 = new Object[3];
                        v213[0] = v187;
                        v213[1] = "X";
                        v213[2] = v211;
                        v268 = InternalUtil.invokeMethodHandle();
                        v268 = InternalUtil.spreadOf();
                        v219 = NewGlobalRef(v268);
                        v268 = sub_46EF4360ED20(a1, 27683, v219);
                    }
                    v31 = new Object[2];
                    v36 = Long.valueOf();
                    v31[0] = v36;
                    v37 = Long.valueOf();
                    v31[1] = v37;
                    v41 = InternalUtil.invokeSpread();
                    if (v273 == 0) {
                        return;
                    }
                    if (v41 == 0) {
                        return;
                    }
                    if (((int)(NativeSupport.raw(27685, v268))) == 0) {
                        v269 = Object.lookup();
                        return;
                        v222 = new Class[3];
                        v225 = env;
                        NativeSupport.raw(a1, v222, 0, MethodHandles.Lookup.class);
                        v222[1] = String.class;
                        v222[2] = MethodType.class;
                        v230 = MethodType.methodType();
                        v270 = v269.findStatic();
                        return;
                        v236 = new Class[3];
                        v239 = env;
                        NativeSupport.raw(a1, v236, 0, Object.class);
                        v236[1] = Long.TYPE;
                        v236[2] = Long.TYPE;
                        v247 = MethodType.methodType();
                        v249 = new Object[3];
                        v249[0] = v269;
                        v249[1] = "X";
                        v249[2] = v247;
                        v268 = InternalUtil.invokeMethodHandle();
                        v268 = InternalUtil.spreadOf();
                        v255 = NewGlobalRef(v268);
                        v268 = sub_46EF4360ED20(a1, 27685, v255);
                    }
                    v45 = new Object[3];
                    v45[0] = v273.q;
                    v51 = Long.valueOf();
                    v52 = env;
                    NativeSupport.raw(a1, v45, 1, v51);
                    v53 = Long.valueOf();
                    v45[2] = v53;
                    v57 = InternalUtil.invokeSpread();
                    if (((int)(NativeSupport.raw(27686, v268))) == 0) {
                        v60 = Object.lookup();
                        return;
                        v62 = new Class[3];
                        v62[0] = MethodHandles.Lookup.class;
                        v62[1] = String.class;
                        v62[2] = MethodType.class;
                        v68 = MethodType.methodType();
                        return;
                        v272 = v60.findStatic();
                        return;
                        v74 = new Class[4];
                        v74[0] = Object.class;
                        v74[1] = Object.class;
                        v74[2] = Long.TYPE;
                        v74[3] = Long.TYPE;
                        v84 = MethodType.methodType();
                        v86 = new Object[3];
                        v86[0] = v60;
                        v86[1] = "\u00ec";
                        v86[2] = v84;
                        v268 = InternalUtil.invokeMethodHandle();
                        v268 = InternalUtil.spreadOf();
                        v92 = NewGlobalRef(v268);
                        v268 = sub_46EF4360ED20(a1, 27686, v92);
                    }
                    v94 = new Object[4];
                    v94[0] = v41;
                    v94[1] = v273.X;
                    v99 = Long.valueOf();
                    v94[2] = v99;
                    v100 = Long.valueOf();
                    v94[3] = v100;
                    v103 = InternalUtil.invokeSpread();
                    if (((int)(NativeSupport.raw(27687, v268))) == 0) {
                        v270 = Object.lookup();
                        v110 = new Class[1];
                        v110[0] = Object.class;
                        v271 = MethodType.methodType();
                        v122 = new Class[3];
                        v122[0] = Long.TYPE;
                        v122[1] = int[].class;
                        v122[2] = Boolean.class;
                        v131 = MethodType.methodType();
                        v277 = MethodHandleNatives.linkMethodHandleConstant();
                        v136 = new Class[1];
                        v136[0] = Boolean.class;
                        v138 = MethodType.methodType();
                        return;
                        v140 = new Class[6];
                        v140[0] = MethodHandles.Lookup.class;
                        v140[1] = String.class;
                        v140[2] = MethodType.class;
                        v140[3] = MethodType.class;
                        v140[4] = MethodHandle.class;
                        v140[5] = MethodType.class;
                        v148 = MethodType.methodType();
                        return;
                        v270 = v270.findStatic();
                        return;
                        v154 = new Class[3];
                        v154[0] = nn.class;
                        v154[1] = Long.TYPE;
                        v154[2] = int[].class;
                        v161 = MethodType.methodType();
                        v165 = new Object[6];
                        v165[0] = v270;
                        v165[1] = "accept";
                        v165[2] = v161;
                        v165[3] = v271;
                        v165[4] = v277;
                        v165[5] = v138;
                        v268 = InternalUtil.invokeMethodHandle();
                        v268 = InternalUtil.spreadOf();
                        v169 = NewGlobalRef(v268);
                        v268 = sub_46EF4360ED20(a1, 27687, v169);
                    }
                    v171 = new Object[3];
                    v171[0] = self;
                    v175 = Long.valueOf();
                    v171[1] = v175;
                    v171[2] = v57;
                    v179 = InternalUtil.invokeSpread();
                    if (v103 != 0) {
                        v273 = v103.thenAccept(v179);
                        return;
                    }
                    // label LABEL_166:
                    // goto LABEL_167;
                }
        }
        }
        // label LABEL_167:
    }

    // native EA: 0x46ef3d33c4e0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void D(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallStaticVoidMethodA x2, CallVoidMethodA x1, ExceptionCheck x154, ExceptionClear x258, ExceptionOccurred x260, GetArrayLength x4, GetObjectArrayElement x3, GetObjectField x1, GetStaticLongField x1, GetStaticObjectField x30, IsInstanceOf x403, NewGlobalRef x14, NewIntArray x1, NewObjectArray x58, NewStringUTF x28, SetIntArrayRegion x1, SetObjectArrayElement x164, Throw x4, ThrowNew x6
        return;
    }

    // native EA: 0x46ef3d34b7c0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void v(Object[] arg0) {
            byte v11;
            byte v22;
            long v37;
            long v39;
            long v45;
            long v46;
            long v47;
            long v51;
            long v54;
            long v56;
            long v61;
            long v62;
            long v66;
            long v67;
            long v69;
            long v71;
            long v78;
            long v87;
            long v94;
            long v96;
            long v102;
            long v104;
            long v108;
            long v112;
            long v116;
            long v121;
            long v123;
            long v129;
            long v134;
            long v143;
            long v145;
            long v151;
            long v153;
            long v158;
            long v159;
            long v163;
            long v165;
            long v167;
            long v168;
            long v175;
            long v177;
            long v181;
            long v186;
            long v188;
            long v191;
            long v193;
            long v199;
            long v201;
            long v207;
            long v208;
            long v212;
            long v224;
            long v227;
            long v232;
            long v245;
            long v247;
            long v249;
            long v254;
            long v255;
            long v257;
            long v259;
            long v264;
            long v265;
            long v269;
            long v272;
            long v274;
            long v280;
            long v285;
            long v292;
            long v294;
            long v300;
            long v302;
            long v304;
            long v311;
            long v316;
            long v325;
            long v327;
            long v333;
            long v337;
            long v339;
            long v340;
            long v347;
            long v349;
            long v353;
            long v358;
            long v360;
            long v363;
            long v365;
            long v371;
            long v373;
            long v379;
            long v380;
            long v384;
            long v388;
            long v389;
            long v393;
            long v395;
            long v402;
            long v407;
            long v416;
            long v418;
            long v426;
            long v428;
            long v435;
            long v440;
            long v449;
            long v451;
            long v460;
            long v464;
            long v470;
            long v471;
            long v472;
            long v473;
            long v474;
            long v476;
            int v477;
            long v478;
            long v480;
            long v482;
            long v484;

        v473 = 1;
        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[1] == 0) {
            // goto LABEL_256;
        }
        v472 = arg0[1].longValue();
        v473 = 0;
        if (arg0 == 0) {
            // goto LABEL_256;
        }
        if ((((int)v473) >= arg0.length) || (((int)v473) < 0)) {
            // goto LABEL_211;
        }
        v472 = arg0[v473];
        if ((v472 instanceof int[]) == 0) {
            // goto LABEL_212;
        }
        v473 = 2;
        if (arg0 == 0) {
            // goto LABEL_256;
        }
        if ((((int)v473) >= arg0.length) || (((int)v473) < 0)) {
            // goto LABEL_211;
        }
        v472 = arg0[v473];
        v22 = v472 instanceof Boolean;
        if (v22 == 0) {
            // goto LABEL_213;
        }
        if (v472 == 0) {
            // goto LABEL_256;
        }
        v472 = (int)(v472.booleanValue());
        v473 = 4;
        if (arg0 == 0) {
            // goto LABEL_256;
        }
        if ((((int)v473) >= arg0.length) || (((int)v473) < 0)) {
            // goto LABEL_211;
        }
        v472 = arg0[v473];
        if ((v472 instanceof String) == 0) {
            // label LABEL_212:
            // label LABEL_213:
            // goto LABEL_257;
        }
        v473 = 3;
        if ((((int)v473) >= arg0.length) || (((int)v473) < 0)) {
            // goto LABEL_211;
        }
        v472 = arg0[v473];
        if ((v472 instanceof String) != 0) {
            v37 = nn.d ^ v472;
            if (((int)(NativeSupport.raw(27703, v470))) == 0) {
                v480 = Object.lookup();
                v224 = new Class[3];
                v227 = env;
                NativeSupport.raw(a1, v224, 0, MethodHandles.Lookup.class);
                v224[1] = String.class;
                v224[2] = MethodType.class;
                v232 = MethodType.methodType();
                v480.findStatic();
                v484 = new Class[2];
                v484[0] = Long.TYPE;
                v484[1] = Long.TYPE;
                v245 = MethodType.methodType();
                v247 = new Object[3];
                v247[0] = v480;
                v247[1] = "X";
                v249 = env;
                NativeSupport.raw(a1, v247, 2, v245);
                v470 = InternalUtil.invokeMethodHandle();
                v470 = InternalUtil.spreadOf();
                v254 = NewGlobalRef(v470);
                v470 = sub_46EF4360ED20(a1, 27703, v254);
            }
            v39 = new Object[2];
            v45 = Long.valueOf();
            v46 = env;
            NativeSupport.raw(a1, v39, 0, v45);
            v47 = Long.valueOf();
            v39[1] = v47;
            v51 = InternalUtil.invokeSpread();
            v471 = (int)(v51.booleanValue());
            v480 = v471;
            v471 = 3;
            if ((int[].class == 0) || (v54 = new int[][(int)v471], , v54 == 0)) {
                v257 = env;
                if ((NativeSupport.raw(a1, v255, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(27704, v470))) != 0) {
                        // goto LABEL_245;
                    }
                    v302 = Object.lookup();
                    return;
                    v304 = new Class[3];
                    v304[0] = MethodHandles.Lookup.class;
                    v304[1] = String.class;
                    v304[2] = MethodType.class;
                    v311 = MethodType.methodType();
                    return;
                    v302.findStatic();
                    return;
                    v316 = new Class[3];
                    v316[0] = Object.class;
                    v316[1] = Long.TYPE;
                    v316[2] = Long.TYPE;
                    v325 = MethodType.methodType();
                    v327 = new Object[3];
                    v327[0] = v302;
                    v327[1] = "X";
                    v327[2] = v325;
                    v470 = InternalUtil.invokeMethodHandle();
                    v470 = InternalUtil.spreadOf();
                    v333 = NewGlobalRef(v470);
                    // goto LABEL_433;
                }
                // label LABEL_435:
                Throw(v255);
                return;
                // label LABEL_434:
                NativeSupport.raw(a1);
                // goto LABEL_435;
            }
            v473 = 0;
            if (v472 == 0) {
            }
            if (((int)(NativeSupport.raw(27705, v470))) == 0) {
                v272 = Object.lookup();
                return;
                v274 = new Class[3];
                v274[0] = MethodHandles.Lookup.class;
                v274[1] = String.class;
                v274[2] = MethodType.class;
                v280 = MethodType.methodType();
                return;
                v272.findStatic();
                return;
                v285 = new Class[3];
                v285[0] = Object.class;
                v285[1] = Long.TYPE;
                v285[2] = Long.TYPE;
                v292 = MethodType.methodType();
                v294 = new Object[3];
                v294[0] = v272;
                v294[1] = "X";
                v294[2] = v292;
                v470 = InternalUtil.invokeMethodHandle();
                v470 = InternalUtil.spreadOf();
                v300 = NewGlobalRef(v470);
                v470 = sub_46EF4360ED20(a1, 27705, v300);
            }
            v56 = new Object[3];
            v56[0] = v472;
            v61 = Long.valueOf();
            v56[1] = v61;
            v62 = Long.valueOf();
            v56[2] = v62;
            v66 = InternalUtil.invokeSpread();
            v54[(int)v473] = v66;
            v473 = 1;
            v255[1] = v472;
            v473 = 2;
            v474 = 1;
            v67 = new int[1];
            if (v67 == 0) {
                return;
            }
            v476 = 0;
            v478 = v37 ^ 0x25683F04B234063D;
            if (((int)(NativeSupport.raw(27706, v470))) == 0) {
                v69 = Object.lookup();
                return;
                v71 = new Class[3];
                v71[0] = MethodHandles.Lookup.class;
                v71[1] = String.class;
                v71[2] = MethodType.class;
                v78 = MethodType.methodType();
                return;
                v482 = v69.findStatic();
                v87 = new Class[2];
                v87[0] = Integer.TYPE;
                v87[1] = Long.TYPE;
                v94 = MethodType.methodType();
                v96 = new Object[3];
                v96[0] = v69;
                v96[1] = "o";
                v96[2] = v94;
                v470 = InternalUtil.invokeMethodHandle();
                v470 = InternalUtil.spreadOf();
                v102 = NewGlobalRef(v470);
                v470 = sub_46EF4360ED20(a1, 27706, v102);
            }
            v104 = new Object[2];
            v108 = Integer.valueOf();
            v104[0] = v108;
            v112 = Long.valueOf();
            v104[1] = v112;
            v116 = InternalUtil.invokeSpread();
            v477 = v116.intValue();
            if ((((int)v476) < v67.length) && (((int)v476) >= 0)) {
                NativeSupport.setIntArrayRegion(v67, (int)v476, 1, v477);
                v255[(int)v473] = v67;
                if (((int)(NativeSupport.raw(27707, v470))) == 0) {
                    v121 = Object.lookup();
                    return;
                    v123 = new Class[3];
                    v123[0] = MethodHandles.Lookup.class;
                    v123[1] = String.class;
                    v123[2] = MethodType.class;
                    v129 = MethodType.methodType();
                    return;
                    v482 = v121.findStatic();
                    return;
                    v134 = new Class[3];
                    v134[0] = Object.class;
                    v134[1] = Long.TYPE;
                    v134[2] = Long.TYPE;
                    v143 = MethodType.methodType();
                    v145 = new Object[3];
                    v145[0] = v121;
                    v145[1] = "X";
                    v145[2] = v143;
                    v470 = InternalUtil.invokeMethodHandle();
                    v470 = InternalUtil.spreadOf();
                    v151 = NewGlobalRef(v470);
                    v470 = sub_46EF4360ED20(a1, 27707, v151);
                }
                v153 = new Object[3];
                v153[0] = v255;
                v158 = Long.valueOf();
                v153[1] = v158;
                v159 = Long.valueOf();
                v153[2] = v159;
                v163 = InternalUtil.invokeSpread();
                if (v37 <= 0) {
                    if (((int)v480) != 0) {
                        return;
                    }
                } else {
                    if ((((int)v480) != 0) && (v472 != 0)) {
                        if (((int)(NativeSupport.raw(27709, v470))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_367;
                            }
                            if (lookup == 0) {
                                // goto LABEL_367;
                            }
                            v165 = Object.lookup();
                            // goto LABEL_367;
                            v167 = env;
                            if (Class.class == 0) {
                                // goto LABEL_364;
                            }
                            v168 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v167 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_364;
                            }
                            NativeSupport.raw(a1, v168, 0, MethodHandles.Lookup.class);
                            v167 = env;
                            if (String.class == 0) {
                                // goto LABEL_364;
                            }
                            NativeSupport.raw(a1, v168, 1, String.class);
                            v167 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_364;
                            }
                            NativeSupport.raw(a1, v168, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_367;
                            }
                            v175 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_367;
                            }
                            // goto LABEL_367;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_367;
                            }
                            v177 = env;
                            if (self.findStatic == 0) {
                                v389 = NativeSupport.raw(a1);
                                // goto LABEL_402;
                            }
                            v460 = NativeSupport.raw(a1, "c");
                            v480 = v165.findStatic();
                            // goto LABEL_367;
                            v167 = env;
                            if (Class.class == 0) {
                                // goto LABEL_364;
                            }
                            v181 = NativeSupport.raw(a1, 3, Class.class, 0, v460, v175, MethodHandles.Lookup.class);
                            v167 = env;
                            if (Object.class == 0) {
                                // goto LABEL_364;
                            }
                            NativeSupport.raw(a1, v181, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_367;
                            }
                            v186 = env;
                            if (Long.TYPE == 0) {
                                // goto LABEL_401;
                            }
                            v188 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v181[1] = v188;
                            v181[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_367;
                            }
                            v191 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_367;
                            }
                            v167 = env;
                            if (Object.class == 0) {
                                // label LABEL_364:
                                v389 = NativeSupport.raw(a1);
                                // goto LABEL_402;
                            }
                            v193 = NativeSupport.raw(a1, 3, Object.class, 0, v181);
                            v193[0] = v165;
                            v193[1] = "X";
                            v193[2] = v191;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_367;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_367;
                            }
                            v470 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_367;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_367;
                            }
                            v470 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_367;
                            }
                            v199 = NewGlobalRef(v470);
                            v470 = sub_46EF4360ED20(a1, 27709, v199);
                        }
                        v167 = env;
                        v201 = NativeSupport.raw(a1, 3, Object.class, 0, v153);
                        v201[0] = v163;
                        if (Long.class == 0) {
                            // goto LABEL_367;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_367;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_367;
                        }
                        v207 = Long.valueOf();
                        v201[1] = v207;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_367;
                        }
                        v208 = Long.valueOf();
                        v201[2] = v208;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_367;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_367;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_367;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_367;
                        }
                        v212 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_367;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_367;
                        }
                        if (sm.class == 0) {
                            // goto LABEL_367;
                        }
                        if (sm.class == 0) {
                            // goto LABEL_367;
                        }
                        v167 = env;
                        NativeSupport.raw(a1, sm.class, sm.V, v212);
                        // goto LABEL_202;
                        v186 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_401;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_202:
                        if (nn.class == 0) {
                            // goto LABEL_367;
                        }
                        if (self.j == 0) {
                            // goto LABEL_367;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_367;
                        }
                        v472 = 1;
                        if (AtomicBoolean.class == 0) {
                            // goto LABEL_367;
                        }
                        if (self.set == 0) {
                            // goto LABEL_367;
                        }
                        if (self.j != 0) {
                            self.j.set(v472);
                            return;
                            // goto LABEL_367;
                        }
                        v186 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_367;
                        // label LABEL_401:
                        v389 = NativeSupport.raw(a1);
                        // label LABEL_402:
                        v257 = env;
                        if ((NativeSupport.raw(a1, v389, Pl.class)) != 0) {
                            if (((int)(NativeSupport.raw(27710, v470))) == 0) {
                                v426 = Object.lookup();
                                return;
                                v428 = new Class[3];
                                v428[0] = MethodHandles.Lookup.class;
                                v428[1] = String.class;
                                v428[2] = MethodType.class;
                                v435 = MethodType.methodType();
                                return;
                                v426.findStatic();
                                return;
                                v440 = new Class[3];
                                v440[0] = Object.class;
                                v440[1] = Long.TYPE;
                                v440[2] = Long.TYPE;
                                v449 = MethodType.methodType();
                                v451 = new Object[3];
                                v451[0] = v426;
                                v451[1] = "X";
                                v451[2] = v449;
                                v470 = InternalUtil.invokeMethodHandle();
                                v470 = InternalUtil.spreadOf();
                                v333 = NewGlobalRef(v470);
                                // label LABEL_433:
                                v470 = sub_46EF4360ED20(a1, 27710, v333);
                            }
                            // label LABEL_245:
                            v259 = new Object[3];
                            v259[0] = v389;
                            v264 = Long.valueOf();
                            v259[1] = v264;
                            v265 = Long.valueOf();
                            v259[2] = v265;
                            v269 = InternalUtil.invokeSpread();
                            if (v269 != 0) {
                                Throw();
                                return;
                            }
                            // goto LABEL_256;
                        }
                        // goto LABEL_435;
                        // goto LABEL_434;
                        // label LABEL_367:
                        v389 = NativeSupport.exceptionOccurred();
                        // goto LABEL_402;
                        // goto LABEL_364;
                    }
                }
                if (((int)(NativeSupport.raw(27711, v470))) != 0) {
                    // goto LABEL_346;
                }
                if (Object.class == 0) {
                    // goto LABEL_361;
                }
                if (lookup == 0) {
                    // goto LABEL_361;
                }
                v337 = Object.lookup();
                // goto LABEL_361;
                v339 = env;
                if (Class.class == 0) {
                    // goto LABEL_362;
                }
                v340 = NativeSupport.raw(a1, 3, Class.class, 0);
                v339 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_362;
                }
                NativeSupport.raw(a1, v340, 0, MethodHandles.Lookup.class);
                v339 = env;
                if (String.class == 0) {
                    // goto LABEL_362;
                }
                NativeSupport.raw(a1, v340, 1, String.class);
                v339 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_362;
                }
                NativeSupport.raw(a1, v340, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_361;
                }
                v347 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_361;
                }
                // goto LABEL_361;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_361;
                }
                v349 = env;
                if (self.findStatic != 0) {
                    v464 = NativeSupport.raw(a1, "c");
                    v337.findStatic();
                    // goto LABEL_361;
                    v339 = env;
                    if (Class.class == 0) {
                        // goto LABEL_362;
                    }
                    v353 = NativeSupport.raw(a1, 3, Class.class, 0, v464, v347, MethodHandles.Lookup.class);
                    v339 = env;
                    if (Object.class == 0) {
                        // goto LABEL_362;
                    }
                    NativeSupport.raw(a1, v353, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_361;
                    }
                    v358 = env;
                    v360 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v353[1] = v360;
                    v353[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_361;
                    }
                    v363 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_361;
                    }
                    v339 = env;
                    if (Object.class == 0) {
                        // goto LABEL_362;
                    }
                    v365 = NativeSupport.raw(a1, 3, Object.class, 0, v353);
                    v365[0] = v337;
                    v365[1] = "X";
                    v365[2] = v363;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_361;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_361;
                    }
                    v470 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_361;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_361;
                    }
                    v470 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_361;
                    }
                    v371 = NewGlobalRef(v470);
                    v470 = sub_46EF4360ED20(a1, 27711, v371);
                    // label LABEL_346:
                    v339 = env;
                    v373 = NativeSupport.raw(a1, 3, Object.class, 0, v153);
                    v373[0] = v269;
                    v379 = Long.valueOf();
                    v373[1] = v379;
                    v380 = Long.valueOf();
                    v373[2] = v380;
                    v384 = InternalUtil.invokeSpread();
                    v339 = env;
                    NativeSupport.raw(a1, sm.class, sm.o, v384);
                    return;
                    // goto LABEL_361;
                    // goto LABEL_362;
                    // label LABEL_361:
                    v388 = NativeSupport.exceptionOccurred();
                    // goto LABEL_370;
                    // label LABEL_362:
                    v388 = NativeSupport.raw(a1);
                    // goto LABEL_370;
                    v388 = NativeSupport.raw(a1);
                } else {
                    v388 = NativeSupport.raw(a1);
                }
                // label LABEL_370:
                v257 = env;
                if ((NativeSupport.raw(a1, v388, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(27712, v470))) != 0) {
                        // goto LABEL_245;
                    }
                    v393 = Object.lookup();
                    return;
                    v395 = new Class[3];
                    v395[0] = MethodHandles.Lookup.class;
                    v395[1] = String.class;
                    v395[2] = MethodType.class;
                    v402 = MethodType.methodType();
                    return;
                    v393.findStatic();
                    return;
                    v407 = new Class[3];
                    v407[0] = Object.class;
                    v407[1] = Long.TYPE;
                    v407[2] = Long.TYPE;
                    v416 = MethodType.methodType();
                    v418 = new Object[3];
                    v418[0] = v393;
                    v418[1] = "X";
                    v418[2] = v416;
                    v470 = InternalUtil.invokeMethodHandle();
                    v470 = InternalUtil.spreadOf();
                    v333 = NewGlobalRef(v470);
                    // goto LABEL_433;
                }
                // goto LABEL_435;
                // goto LABEL_434;
            }
            // label LABEL_211:
            // goto LABEL_257;
        }
        // goto LABEL_212;
        // label LABEL_256:
        // label LABEL_257:
    }

    // native EA: 0x46ef3d350ec0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void x(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            byte v27;
            int v30;
            int v31;
            long v34;
            long v36;
            long v43;
            long v52;
            long v61;
            long v63;
            long v69;
            long v72;
            long v73;
            long v78;
            long v79;
            long v83;
            long v86;
            long v88;
            long v94;
            long v102;
            long v115;
            long v117;
            long v121;
            long v123;
            long v127;
            long v132;
            long v133;
            long v143;
            long v146;
            long v151;
            long v158;
            long v164;
            long v167;
            long v169;
            long v175;
            long v183;
            long v185;
            long v186;
            long v189;
            long v190;
            long v198;

        if (arg0 == 0) {
            // label LABEL_123:
            // goto LABEL_126;
        }
        if (arg0.length <= 0) {
            // label LABEL_124:
            // goto LABEL_126;
        }
        if (Long.class == 0) {
            // goto LABEL_128;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_126:
            // goto LABEL_128;
        }
        if (Long.class == 0) {
            // goto LABEL_128;
        }
        if (self.longValue == 0) {
            // goto LABEL_128;
        }
        if (arg0[0] == 0) {
            // goto LABEL_123;
        }
        arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_128;
        }
        if (nn.class == 0) {
            // goto LABEL_128;
        }
        if (nn.d == 0) {
            // goto LABEL_128;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_128;
        }
        if (((int)(NativeSupport.raw(27713, v183))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_128;
            }
            if (lookup == 0) {
                // goto LABEL_128;
            }
            v185 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_128;
            }
            // goto LABEL_128;
            if (Class.class == 0) {
                // goto LABEL_128;
            }
            v143 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_128;
            }
            v146 = env;
            NativeSupport.raw(a1, v143, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_128;
            }
            v143[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_128;
            }
            v143[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_128;
            }
            v151 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_128;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_128;
            }
            if (self.findStatic == 0) {
                // goto LABEL_128;
            }
            v185.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_128;
            }
            if (Boolean.class == 0) {
                // goto LABEL_128;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_128;
            }
            if (Class.class == 0) {
                // goto LABEL_128;
            }
            v158 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_128;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_128;
            }
            v164 = GetStaticObjectField(Long.class);
            v158[0] = v164;
            v158[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_128;
            }
            v167 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_128;
            }
            if (Object.class == 0) {
                // goto LABEL_128;
            }
            v169 = new Object[3];
            v169[0] = v185;
            v169[1] = "X";
            v169[2] = v167;
            if (InternalUtil.class == 0) {
                // goto LABEL_128;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_128;
            }
            v183 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_128;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_128;
            }
            v183 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_128;
            }
            v175 = NewGlobalRef(v183);
            v183 = sub_46EF4360ED20(a1, 27713, v175);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        v27 = v25.booleanValue();
        if (self.B != 0) {
            if (self.B.length <= 0) {
                // goto LABEL_128;
            }
            while (1) {
                v185 = 0;
                if (self.B == 0) {
                    break;
                }
                if (((int)v185) >= self.B.length) {
                    // goto LABEL_124;
                }
                v186 = self.B[(int)v185];
                if (((int)(NativeSupport.raw(27714, v183))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_128;
                    }
                    if (lookup == 0) {
                        // goto LABEL_128;
                    }
                    v34 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_128;
                    }
                    // goto LABEL_128;
                    if (Class.class == 0) {
                        // goto LABEL_128;
                    }
                    v36 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_128;
                    }
                    v36[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_128;
                    }
                    v36[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_128;
                    }
                    v36[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_128;
                    }
                    v43 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_128;
                    }
                    // goto LABEL_128;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_128;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_128;
                    }
                    v189 = v34.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_128;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_128;
                    }
                    if (Integer.TYPE == 0) {
                        // goto LABEL_128;
                    }
                    if (Class.class == 0) {
                        // goto LABEL_128;
                    }
                    v52 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_128;
                    }
                    v52[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_128;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_128;
                    }
                    v52[1] = Long.TYPE;
                    v52[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_128;
                    }
                    v61 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_128;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_128;
                    }
                    v63 = new Object[3];
                    v63[0] = v34;
                    v63[1] = "\u00ec";
                    v63[2] = v61;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_128;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_128;
                    }
                    v183 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_128;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_128;
                    }
                    v183 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_128;
                    }
                    v69 = NewGlobalRef(v183);
                    v183 = sub_46EF4360ED20(a1, 27714, v69);
                }
                v72 = new Object[3];
                v73 = env;
                NativeSupport.raw(a1, v72, 0, v186);
                v78 = Long.valueOf();
                v72[1] = v78;
                v79 = Long.valueOf();
                v72[2] = v79;
                v83 = InternalUtil.invokeSpread();
                v190 = v83.intValue();
                if (((int)(NativeSupport.raw(27715, v183))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_128;
                    }
                    if (lookup == 0) {
                        // goto LABEL_128;
                    }
                    v86 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_128;
                    }
                    // goto LABEL_128;
                    if (Class.class == 0) {
                        // goto LABEL_128;
                    }
                    v88 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_128;
                    }
                    v88[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_128;
                    }
                    v88[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_128;
                    }
                    v88[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_128;
                    }
                    v94 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_128;
                    }
                    // goto LABEL_128;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_128;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_128;
                    }
                    v198 = v86.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_128;
                    }
                    if (Void.class == 0) {
                        // goto LABEL_128;
                    }
                    if (Void.TYPE == 0) {
                        // goto LABEL_128;
                    }
                    if (Class.class == 0) {
                        // goto LABEL_128;
                    }
                    v102 = new Class[4];
                    if (Object.class == 0) {
                        // goto LABEL_128;
                    }
                    v102[0] = Object.class;
                    if (Integer.class == 0) {
                        // goto LABEL_128;
                    }
                    if (Integer.TYPE == 0) {
                        // goto LABEL_128;
                    }
                    v102[1] = Integer.TYPE;
                    if (Long.class == 0) {
                        // goto LABEL_128;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_128;
                    }
                    v102[2] = Long.TYPE;
                    v102[3] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_128;
                    }
                    v115 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_128;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_128;
                    }
                    v117 = new Object[3];
                    v117[0] = v86;
                    v117[1] = "\u00ec";
                    v117[2] = v115;
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_128;
                    }
                    v183 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_128;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_128;
                    }
                    v183 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_128;
                    }
                    v121 = NewGlobalRef(v183);
                    v183 = sub_46EF4360ED20(a1, 27715, v121);
                }
                v123 = new Object[4];
                v123[0] = v186;
                v127 = Integer.valueOf();
                v123[1] = v127;
                v132 = Long.valueOf();
                v123[2] = v132;
                v133 = Long.valueOf();
                v123[3] = v133;
                InternalUtil.invokeSpread();
                if (0 >= 0xFF) {
                } else {
                    v30 = 0 + 1;
                }
                v31 = v185 + 1;
                if (self.B.length != (((int)v185) + 1)) {
                    continue;
                }
                // goto LABEL_128;
            }
        }
        // goto LABEL_123;
        // label LABEL_128:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3d352f30  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void z(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallObjectMethodA x1, CallStaticObjectMethodA x4, CallVoidMethodA x1, ExceptionCheck x234, ExceptionClear x19, ExceptionOccurred x38, GetArrayLength x1, GetObjectArrayElement x1, GetObjectField x18, GetStaticLongField x1, GetStaticObjectField x48, IsInstanceOf x14, NewGlobalRef x19, NewObjectArray x75, NewString x1, NewStringUTF x36, SetObjectArrayElement x229, SetObjectFiel
        return;
    }

    // native EA: 0x46ef3d35f6a0  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private static String v(Object[] arg0) {
            byte v7;
            long v10;
            long v16;
            long v21;
            long v22;
            long v23;
            long v27;
            byte v29;
            long v33;
            long v38;
            long v40;
            long v47;
            long v55;
            long v61;
            long v64;
            long v66;
            long v72;
            byte v74;
            long v75;
            long v77;
            long v80;
            byte v82;
            long v84;
            long v85;
            long v108;
            long v109;
            long v111;
            long v114;
            long v115;
            long v119;
            long v121;
            long v122;
            long v128;
            long v130;
            long v161;
            long v214;
            long v217;
            long v218;
            long v224;
            long v225;
            long v229;
            long v231;
            long v232;
            long v234;
            long v236;
            long v237;
            long v244;
            long v246;
            long v250;
            long v254;
            long v256;
            long v259;
            long v261;
            long v267;
            long v269;
            long v272;
            long v276;
            long v278;
            long v283;
            long v284;
            long v289;
            long v291;
            long v295;
            long v296;
            long v346;
            long v347;
            long v353;
            long v354;
            long v358;
            long v360;
            long v361;
            long v364;
            long v366;
            long v367;
            long v373;
            long v374;
            long v378;
            long v379;
            long v381;
            long v383;
            long v384;
            long v387;
            long v398;
            long v404;
            long v406;
            long v410;
            long v415;
            long v417;
            long v420;
            long v422;
            long v428;
            byte v431;
            long v433;
            long v434;
            long v441;
            long v443;
            long v449;
            long v451;
            long v457;
            long v460;
            long v462;
            long v468;
            long v470;
            long v476;
            long v479;
            long v481;
            long v487;
            long v492;
            long v500;
            long v502;
            long v508;
            long v510;
            long v515;
            long v516;
            int v521;
            long v523;
            long v525;
            long v532;
            long v534;
            long v538;
            long v542;
            long v543;
            long v547;
            long v549;
            long v551;
            long v557;
            long v559;
            long v563;
            long v567;
            long v572;
            long v621;
            long v623;
            long v624;
            long v631;
            long v633;
            long v637;
            long v641;
            long v642;
            long v646;
            long v648;
            long v650;
            long v656;
            long v658;
            long v662;
            long v666;
            long v671;
            long v672;
            long v675;
            long v677;
            long v684;
            long v688;
            long v698;
            long v700;
            long v706;
            long v708;
            long v712;
            long v716;
            long v726;
            long v727;
            long v732;
            long v734;
            long v736;
            long v741;
            long v742;
            long v743;

        if (arg0 == 0) {
            // goto LABEL_149;
        }
        if (arg0.length <= 0) {
            // goto LABEL_150;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_150;
        }
        if (arg0[0] == 0) {
            // label LABEL_149:
            // label LABEL_150:
            return null;
        }
        v10 = arg0[0].longValue();
        if (((int)(NativeSupport.raw(27737, v741))) == 0) {
            v38 = Object.lookup();
            return null;
            v40 = new Class[3];
            v40[0] = MethodHandles.Lookup.class;
            v40[1] = String.class;
            v40[2] = MethodType.class;
            v47 = MethodType.methodType();
            v38.findStatic();
            v55 = new Class[2];
            v61 = GetStaticObjectField(Long.class);
            v55[0] = v61;
            v55[1] = Long.TYPE;
            v64 = MethodType.methodType();
            v66 = new Object[3];
            v66[0] = v38;
            v66[1] = "X";
            v66[2] = v64;
            v741 = InternalUtil.invokeMethodHandle();
            v741 = InternalUtil.spreadOf();
            v72 = NewGlobalRef(v741);
            v741 = sub_46EF4360ED20(a1, 27737, v72);
        }
        v16 = new Object[2];
        v21 = Long.valueOf();
        v16[0] = v21;
        v22 = v10 ^ nn.d;
        v23 = Long.valueOf();
        v16[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v29 = v27.booleanValue();
        v33 = Qo.h();
        if (String.class == 0) {
            v75 = NativeSupport.exceptionOccurred();
            v80 = env;
            if ((NativeSupport.raw(a1, v75, Pl.class)) == 0) {
                v82 = v75 instanceof Pl;
                // goto LABEL_136;
            }
            // goto LABEL_74;
            // label LABEL_86:
            NativeSupport.raw(a1);
            // goto LABEL_527;
        }
        if (self.isBlank == 0) {
            // goto LABEL_71;
        }
        if (v33 == 0) {
            v84 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_71:
            v85 = NativeSupport.exceptionOccurred();
            // goto LABEL_72;
        }
        v74 = v33.isBlank();
        if (NativeSupport.hasException()) {
            v75 = NativeSupport.exceptionOccurred();
            v77 = env;
            if ((NativeSupport.raw(a1, v75, Pl.class)) == 0) {
                if ((v75 instanceof Pl) == 0) {
                    // goto LABEL_383;
                }
                // goto LABEL_137;
            }
            // goto LABEL_74;
            // goto LABEL_382;
        }
        if (v74 == 0) {
            return null;
        }
        if (((int)(NativeSupport.raw(27740, v741))) != 0) {
            // goto LABEL_93;
        }
        if (Object.class == 0) {
            // goto LABEL_110;
        }
        if (lookup == 0) {
            // goto LABEL_110;
        }
        v128 = Object.lookup();
        // goto LABEL_110;
        v236 = env;
        if (Class.class == 0) {
            // goto LABEL_225;
        }
        v237 = NativeSupport.raw(a1, 3, Class.class, 0);
        v236 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_225;
        }
        NativeSupport.raw(a1, v237, 0, MethodHandles.Lookup.class);
        v236 = env;
        if (String.class == 0) {
            // goto LABEL_225;
        }
        NativeSupport.raw(a1, v237, 1, String.class);
        v236 = env;
        if (MethodType.class == 0) {
            // goto LABEL_225;
        }
        NativeSupport.raw(a1, v237, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_110;
        }
        v244 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        // goto LABEL_110;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_110;
        }
        v246 = env;
        if (self.findStatic == 0) {
            v122 = NativeSupport.raw(a1);
            // goto LABEL_111;
        }
        v726 = NativeSupport.raw(a1, "c");
        v742 = v128.findStatic();
        // goto LABEL_110;
        v236 = env;
        if (Class.class == 0) {
            // label LABEL_225:
            v122 = NativeSupport.raw(a1);
            // goto LABEL_111;
        }
        v250 = NativeSupport.raw(a1, 2, Class.class, 0, v726, v244, MethodHandles.Lookup.class, v741);
        if (Long.class == 0) {
            // goto LABEL_110;
        }
        v254 = env;
        if (Long.TYPE == 0) {
            v122 = NativeSupport.raw(a1);
            // label LABEL_111:
            v130 = env;
            if ((NativeSupport.raw(a1, v122, Pl.class)) == 0) {
                // goto LABEL_383;
            }
            // goto LABEL_185;
            // label LABEL_659:
            NativeSupport.raw(a1);
            // goto LABEL_383;
        }
        v256 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v250[0] = v256;
        v250[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_110;
        }
        v259 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        v236 = env;
        if (Object.class == 0) {
            // goto LABEL_225;
        }
        v261 = NativeSupport.raw(a1, 3, Object.class, 0, v250);
        v261[0] = v128;
        v261[1] = "d";
        v261[2] = v259;
        if (InternalUtil.class == 0) {
            // goto LABEL_110;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_110;
        }
        v741 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_110;
        }
        v741 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        v267 = NewGlobalRef(v741);
        v741 = sub_46EF4360ED20(a1, 27740, v267);
        // label LABEL_93:
        v108 = env;
        if (Object.class == 0) {
            v214 = NativeSupport.raw(a1);
            // goto LABEL_183;
        }
        v109 = NativeSupport.raw(a1, 2, Object.class, 0);
        // label LABEL_181:
        v214 = NativeSupport.exceptionOccurred();
        // label LABEL_183:
        v161 = env;
        if (Pl.class == 0) {
            // goto LABEL_526;
        }
        if ((NativeSupport.raw(a1, v214, Pl.class)) == 0) {
            // goto LABEL_527;
        }
        // goto LABEL_185;
        v114 = v111.method();
        v109[0] = v114;
        if ((NativeSupport.hasException()) || (v115 = InternalUtil.class.method(), v109[1] = v115, NativeSupport.hasException())) {
            // label LABEL_110:
            v122 = NativeSupport.exceptionOccurred();
            // goto LABEL_111;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_181;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_181;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_181;
        }
        v119 = InternalUtil.invokeSpread();
        v121 = env;
        if (NativeSupport.hasException()) {
            v122 = NativeSupport.raw(a1);
            // goto LABEL_111;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_110;
        }
        if (v22 >= 0) {
            if (((int)(NativeSupport.raw(27741, v741))) != 0) {
                // goto LABEL_294;
            }
            // label LABEL_329:
            v361 = NativeSupport.exceptionOccurred();
            // goto LABEL_377;
            v346 = env;
            v398 = NativeSupport.raw(a1, 3, Class.class, 0);
            v346 = env;
            NativeSupport.raw(a1, v398, 0, MethodHandles.Lookup.class);
            v346 = env;
            NativeSupport.raw(a1, v398, 1, String.class);
            v346 = env;
            NativeSupport.raw(a1, v398, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_329;
            }
            v404 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_329;
            }
            // goto LABEL_329;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_329;
            }
            v406 = env;
            if (self.findStatic != 0) {
                v732 = NativeSupport.raw(a1, "c");
                v743 = v381.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_329;
                }
                if (CE2.class == 0) {
                    // goto LABEL_329;
                }
                v346 = env;
                if (Class.class == 0) {
                    // goto LABEL_376;
                }
                v410 = NativeSupport.raw(a1, 3, Class.class, 0, v732, v404, MethodHandles.Lookup.class);
                v346 = env;
                if (Object.class == 0) {
                    // goto LABEL_376;
                }
                NativeSupport.raw(a1, v410, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_329;
                }
                v415 = env;
                v417 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v410[1] = v417;
                v410[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_329;
                }
                v420 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_329;
                }
                v346 = env;
                v422 = NativeSupport.raw(a1, 3, Object.class, 0, v410);
                v422[0] = v381;
                v422[1] = "\u00ec";
                v422[2] = v420;
                v741 = InternalUtil.invokeMethodHandle();
                v741 = InternalUtil.spreadOf();
                v428 = NewGlobalRef(v741);
                v741 = sub_46EF4360ED20(a1, 27741, v428);
                // label LABEL_294:
                v346 = env;
                v347 = NativeSupport.raw(a1, 3, Object.class, 0, v109);
                v347[0] = v119;
                v353 = Long.valueOf();
                v347[1] = v353;
                v354 = Long.valueOf();
                v347[2] = v354;
                v358 = InternalUtil.invokeSpread();
                v360 = env;
                if (NativeSupport.hasException()) {
                    v361 = NativeSupport.raw(a1);
                    // goto LABEL_377;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v358 != 0) {
                        if (((int)(NativeSupport.raw(27745, v741))) == 0) {
                            v479 = Object.lookup();
                            return null;
                            v481 = new Class[3];
                            v481[0] = MethodHandles.Lookup.class;
                            v481[1] = String.class;
                            v481[2] = MethodType.class;
                            v487 = MethodType.methodType();
                            return null;
                            v742 = v479.findStatic();
                            return null;
                            v492 = new Class[2];
                            v492[0] = Long.TYPE;
                            v492[1] = Long.TYPE;
                            v500 = MethodType.methodType();
                            v502 = new Object[3];
                            v502[0] = v479;
                            v502[1] = "d";
                            v502[2] = v500;
                            v741 = InternalUtil.invokeMethodHandle();
                            v741 = InternalUtil.spreadOf();
                            v508 = NewGlobalRef(v741);
                            v741 = sub_46EF4360ED20(a1, 27745, v508);
                        }
                        v510 = new Object[2];
                        v515 = Long.valueOf();
                        v510[0] = v515;
                        v516 = Long.valueOf();
                        v510[1] = v516;
                        v364 = InternalUtil.invokeSpread();
                        // goto LABEL_314;
                    }
                    if (((int)(NativeSupport.raw(27743, v741))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_656;
                        }
                        if (lookup == 0) {
                            // goto LABEL_656;
                        }
                        v621 = Object.lookup();
                        // goto LABEL_656;
                        v623 = env;
                        if (Class.class == 0) {
                            // goto LABEL_605;
                        }
                        v624 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v623 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_605;
                        }
                        NativeSupport.raw(a1, v624, 0, MethodHandles.Lookup.class);
                        v623 = env;
                        if (String.class == 0) {
                            // goto LABEL_605;
                        }
                        NativeSupport.raw(a1, v624, 1, String.class);
                        v623 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_605;
                        }
                        NativeSupport.raw(a1, v624, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_656;
                        }
                        v631 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_656;
                        }
                        // goto LABEL_656;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_656;
                        }
                        v633 = env;
                        if (self.findStatic == 0) {
                            v672 = NativeSupport.raw(a1);
                            // goto LABEL_657;
                        }
                        v736 = NativeSupport.raw(a1, "a");
                        v621.findStatic();
                        // goto LABEL_656;
                        v623 = env;
                        if (Class.class == 0) {
                            // goto LABEL_605;
                        }
                        v637 = NativeSupport.raw(a1, 2, Class.class, 0, v736, v631, MethodHandles.Lookup.class);
                        if (Integer.class == 0) {
                            // goto LABEL_656;
                        }
                        v641 = env;
                        if (Integer.TYPE == 0) {
                            // goto LABEL_654;
                        }
                        v642 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                        v637[0] = v642;
                        if (Long.class == 0) {
                            // goto LABEL_656;
                        }
                        v641 = env;
                        if (Long.TYPE == 0) {
                            // label LABEL_654:
                            v672 = NativeSupport.raw(a1);
                            // goto LABEL_657;
                        }
                        v646 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v637[1] = v646;
                        if (MethodType.class == 0) {
                            // goto LABEL_656;
                        }
                        v648 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_656;
                        }
                        v623 = env;
                        if (Object.class == 0) {
                            // label LABEL_605:
                            v672 = NativeSupport.raw(a1);
                            // goto LABEL_657;
                        }
                        v650 = NativeSupport.raw(a1, 3, Object.class, 0, v637);
                        v650[0] = v621;
                        v650[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                        v650[2] = v648;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_656;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_656;
                        }
                        v741 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_656;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_656;
                        }
                        v741 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_656;
                        }
                        v656 = NewGlobalRef(v741);
                        v741 = sub_46EF4360ED20(a1, 27743, v656);
                    }
                    v623 = env;
                    v658 = NativeSupport.raw(a1, 2, Object.class, 0, v347);
                    v662 = Integer.valueOf();
                    v658[0] = v662;
                    v666 = Long.valueOf();
                    v658[1] = v666;
                    InternalUtil.invokeSpread();
                    v671 = env;
                    if ((NativeSupport.raw(a1)) == 0) {
                        return null;
                    }
                    // label LABEL_656:
                    v672 = NativeSupport.exceptionOccurred();
                    // goto LABEL_657;
                    // goto LABEL_605;
                }
                // goto LABEL_329;
                // goto LABEL_376;
                // goto LABEL_329;
                // goto LABEL_376;
                v361 = NativeSupport.raw(a1);
            } else {
                v361 = NativeSupport.raw(a1);
            }
            // label LABEL_377:
            v77 = env;
            if ((NativeSupport.raw(a1, v361, Pl.class)) == 0) {
                v431 = v361 instanceof Pl;
                // goto LABEL_380;
            }
            // label LABEL_185:
            if (((int)(NativeSupport.raw(27742, v741))) != 0) {
                // goto LABEL_186;
            }
            if (Object.class == 0) {
                // goto LABEL_200;
            }
            if (lookup == 0) {
                // goto LABEL_200;
            }
            v234 = Object.lookup();
            // goto LABEL_200;
            v217 = env;
            if (Class.class == 0) {
                // goto LABEL_245;
            }
            v269 = NativeSupport.raw(a1, 3, Class.class, 0);
            v217 = env;
            // label LABEL_245:
            v232 = NativeSupport.raw(a1);
            // goto LABEL_246;
            NativeSupport.raw(a1, v269, 2, v272);
            if (methodType == 0) {
                // goto LABEL_200;
            }
            v276 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_200;
            }
            // goto LABEL_200;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_200;
            }
            v278 = env;
            if (self.findStatic == 0) {
                v232 = NativeSupport.raw(a1);
                // goto LABEL_246;
            }
            v727 = NativeSupport.raw(a1, "c");
            v234.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_200;
            }
            if (Pl.class == 0) {
                // goto LABEL_310;
            }
            v283 = env;
            v284 = NativeSupport.raw(a1, 3, Class.class, 0, v727, v276, MethodHandles.Lookup.class);
            v283 = env;
            NativeSupport.raw(a1, v284, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_244:
                v296 = NativeSupport.exceptionOccurred();
                // goto LABEL_421;
            }
            v289 = env;
            if (Long.TYPE == 0) {
                v296 = NativeSupport.raw(a1);
                // goto LABEL_421;
            }
            v291 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v284[1] = v291;
            v284[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_244;
            }
            v295 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_244;
            }
            v283 = env;
            v470 = NativeSupport.raw(a1, 3, Object.class, 0, v284);
            v470[0] = v234;
            v470[1] = "X";
            v470[2] = v295;
            v741 = InternalUtil.invokeMethodHandle();
            v741 = InternalUtil.spreadOf();
            v476 = NewGlobalRef(v741);
            v741 = sub_46EF4360ED20(a1, 27742, v476);
            // label LABEL_186:
            v217 = env;
            v218 = NativeSupport.raw(a1, 3, Object.class, 0);
            v218[0] = v361;
            v224 = Long.valueOf();
            v218[1] = v224;
            v225 = Long.valueOf();
            v218[2] = v225;
            v229 = InternalUtil.invokeSpread();
            v231 = env;
            if (NativeSupport.hasException()) {
                v232 = NativeSupport.raw(a1);
                // label LABEL_246:
                v161 = env;
                if (Pl.class == 0) {
                    // goto LABEL_526;
                }
                if ((NativeSupport.raw(a1, v232, Pl.class)) == 0) {
                    // goto LABEL_527;
                }
                // goto LABEL_248;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v229 != 0) {
                    Throw(v229);
                } else {
                    v387 = env;
                    if (NullPointerException.class == 0) {
                        v232 = NativeSupport.raw(a1);
                        // goto LABEL_246;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_200:
            v232 = NativeSupport.exceptionOccurred();
            // goto LABEL_246;
            // goto LABEL_245;
            // goto LABEL_244;
            v296 = NativeSupport.raw(a1);
            // label LABEL_421:
            if ((v296 instanceof Pl) == 0) {
                // goto LABEL_527;
            }
            // goto LABEL_248;
            // label LABEL_376:
            v361 = NativeSupport.raw(a1);
            // goto LABEL_377;
        }
        // label LABEL_314:
        if (((int)(NativeSupport.raw(27746, v741))) != 0) {
            // goto LABEL_315;
        }
        if (Object.class == 0) {
            // goto LABEL_334;
        }
        if (lookup == 0) {
            // goto LABEL_334;
        }
        v383 = Object.lookup();
        // goto LABEL_334;
        v433 = env;
        if (Class.class == 0) {
            // goto LABEL_411;
        }
        v434 = NativeSupport.raw(a1, 3, Class.class, 0);
        v433 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_411;
        }
        NativeSupport.raw(a1, v434, 0, MethodHandles.Lookup.class);
        v433 = env;
        if (String.class == 0) {
            // goto LABEL_411;
        }
        NativeSupport.raw(a1, v434, 1, String.class);
        v433 = env;
        if (MethodType.class == 0) {
            // goto LABEL_411;
        }
        NativeSupport.raw(a1, v434, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_334;
        }
        v441 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_334;
        }
        // goto LABEL_334;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_334;
        }
        v443 = env;
        if (self.findStatic == 0) {
            v384 = NativeSupport.raw(a1);
            // goto LABEL_335;
        }
        NativeSupport.raw(a1, "c");
        v742 = v383.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_334;
        }
        if (Boolean.class == 0) {
            // goto LABEL_334;
        }
        v449 = env;
        if (Boolean.TYPE == 0) {
            // label LABEL_560:
            v384 = NativeSupport.raw(a1);
            // goto LABEL_335;
        }
        v743 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v433 = env;
        if (Class.class == 0) {
            // goto LABEL_411;
        }
        v451 = NativeSupport.raw(a1, 3, Class.class, 0);
        v433 = env;
        if (Object.class == 0) {
            // goto LABEL_411;
        }
        NativeSupport.raw(a1, v451, 0, Object.class);
        v449 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_560;
        }
        v457 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v451[1] = v457;
        v451[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_334;
        }
        v460 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_334;
        }
        v433 = env;
        if (Object.class == 0) {
            // label LABEL_411:
            v384 = NativeSupport.raw(a1);
            // goto LABEL_335;
        }
        v462 = NativeSupport.raw(a1, 3, Object.class, 0, v451, v441);
        v462[0] = v383;
        v462[1] = "\u00ec";
        v462[2] = v460;
        if (InternalUtil.class == 0) {
            // goto LABEL_334;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_334;
        }
        v741 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_334;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_334;
        }
        v741 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_334;
        }
        v468 = NewGlobalRef(v741);
        v741 = sub_46EF4360ED20(a1, 27746, v468);
        // label LABEL_315:
        v366 = env;
        if (Object.class == 0) {
            // goto LABEL_512;
        }
        v367 = NativeSupport.raw(a1, 3, Object.class, 0);
        v367[0] = v119;
        if (Long.class == 0) {
            // goto LABEL_325;
        }
        if (Long.class == 0) {
            // goto LABEL_325;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_325;
        }
        v373 = Long.valueOf();
        v367[1] = v373;
        if (NativeSupport.hasException()) {
            // goto LABEL_334;
        }
        v374 = Long.valueOf();
        v367[2] = v374;
        if (NativeSupport.hasException()) {
            // goto LABEL_334;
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
        v378 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_325;
        }
        if (Boolean.class == 0) {
            // goto LABEL_325;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_325;
        }
        v521 = v378.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_325;
        }
        if (v22 <= 0) {
        } else {
            if (v521 != 0) {
                if (((int)(NativeSupport.raw(27747, v741))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_325;
                    }
                    if (lookup == 0) {
                        // goto LABEL_325;
                    }
                    v523 = Object.lookup();
                    // goto LABEL_325;
                    v366 = env;
                    if (Class.class == 0) {
                        // goto LABEL_512;
                    }
                    v525 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v366 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_512;
                    }
                    NativeSupport.raw(a1, v525, 0, MethodHandles.Lookup.class);
                    v366 = env;
                    if (String.class == 0) {
                        // goto LABEL_512;
                    }
                    NativeSupport.raw(a1, v525, 1, String.class);
                    v366 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_512;
                    }
                    NativeSupport.raw(a1, v525, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_325;
                    }
                    v532 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_325;
                    }
                    // goto LABEL_325;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_325;
                    }
                    v534 = env;
                    if (self.findStatic == 0) {
                        v379 = NativeSupport.raw(a1);
                        // goto LABEL_513;
                    }
                    v734 = NativeSupport.raw(a1, "a");
                    v523.findStatic();
                    // goto LABEL_325;
                    v366 = env;
                    if (Class.class == 0) {
                        // goto LABEL_512;
                    }
                    v538 = NativeSupport.raw(a1, 2, Class.class, 0, v734, v532, MethodHandles.Lookup.class);
                    if (Integer.class == 0) {
                        // goto LABEL_325;
                    }
                    v542 = env;
                    if (Integer.TYPE == 0) {
                        // goto LABEL_650;
                    }
                    v543 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v538[0] = v543;
                    if (Long.class == 0) {
                        // goto LABEL_325;
                    }
                    v542 = env;
                    if (Long.TYPE == 0) {
                        // label LABEL_650:
                        v379 = NativeSupport.raw(a1);
                        // goto LABEL_513;
                    }
                    v547 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v538[1] = v547;
                    if (MethodType.class == 0) {
                        // goto LABEL_325;
                    }
                    v549 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_325;
                    }
                    v366 = env;
                    if (Object.class == 0) {
                        // label LABEL_512:
                        v379 = NativeSupport.raw(a1);
                        // goto LABEL_513;
                    }
                    v551 = NativeSupport.raw(a1, 3, Object.class, 0, v538);
                    v551[0] = v523;
                    v551[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                    v551[2] = v549;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_325;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_325;
                    }
                    v741 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_325;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_325;
                    }
                    v741 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_325;
                    }
                    v557 = NewGlobalRef(v741);
                    v741 = sub_46EF4360ED20(a1, 27747, v557);
                }
                v366 = env;
                v559 = NativeSupport.raw(a1, 2, Object.class, 0);
                v563 = Integer.valueOf();
                v559[0] = v563;
                v567 = Long.valueOf();
                v559[1] = v567;
                InternalUtil.invokeSpread();
                v572 = env;
                if (NativeSupport.hasException()) {
                    v379 = NativeSupport.raw(a1);
                    // goto LABEL_513;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    return null;
                }
                // label LABEL_325:
                v379 = NativeSupport.exceptionOccurred();
                // label LABEL_513:
                v161 = env;
                if (Pl.class == 0) {
                    // goto LABEL_526;
                }
                if ((NativeSupport.raw(a1, v379, Pl.class)) == 0) {
                    // goto LABEL_527;
                }
                // goto LABEL_515;
                // goto LABEL_512;
            }
        }
        v742 = 11864;
        if (((int)(NativeSupport.raw(27749, v741))) == 0) {
            v675 = Object.lookup();
            return null;
            v677 = new Class[3];
            v677[0] = MethodHandles.Lookup.class;
            v677[1] = String.class;
            v677[2] = MethodType.class;
            v684 = MethodType.methodType();
            return null;
            v675.findStatic();
            return null;
            v688 = new Class[2];
            v688[0] = Integer.TYPE;
            v688[1] = Long.TYPE;
            v698 = MethodType.methodType();
            v700 = new Object[3];
            v700[0] = v675;
            v700[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v700[2] = v698;
            v741 = InternalUtil.invokeMethodHandle();
            v741 = InternalUtil.spreadOf();
            v706 = NewGlobalRef(v741);
            v741 = sub_46EF4360ED20(a1, 27749, v706);
        }
        v708 = new Object[2];
        v712 = Integer.valueOf();
        v708[0] = v712;
        v716 = Long.valueOf();
        v708[1] = v716;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3d367300  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void g(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v31;
            long v36;
            long v37;
            long v41;
            long v47;
            long v66;
            long v68;
            long v75;
            long v83;
            long v89;
            long v92;
            long v94;
            long v100;
            long v103;
            long v105;
            long v112;
            long v117;
            long v120;
            long v128;
            long v130;
            long v136;
            long v138;
            long v139;
            long v140;
            long v142;
            long v145;
            long v146;
            long v152;
            long v153;
            long v157;
            byte v158;
            long v161;
            long v162;
            long v164;
            long v171;
            long v173;
            long v178;
            long v179;
            long v184;
            long v186;
            long v189;
            long v191;
            long v197;
            long v199;
            long v201;
            long v206;
            long v207;
            long v211;
            long v214;
            long v216;
            long v223;
            long v228;
            long v237;
            long v239;
            long v245;
            long v247;
            long v252;
            long v257;
            long v262;
            long v263;
            long v264;

        if (arg0 == 0) {
            // goto LABEL_89;
        }
        if (arg0.length <= 0) {
            // goto LABEL_89;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_89:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_221;
        }
        v264 = arg0[0].longValue();
        v15 = nn.d ^ v264;
        if (((int)(NativeSupport.raw(27770, v262))) == 0) {
            v66 = Object.lookup();
            return;
            v68 = new Class[3];
            v68[0] = MethodHandles.Lookup.class;
            v68[1] = String.class;
            v68[2] = MethodType.class;
            v75 = MethodType.methodType();
            v66.findStatic();
            v83 = new Class[2];
            v89 = GetStaticObjectField(Long.class);
            v83[0] = v89;
            v83[1] = Long.TYPE;
            v92 = MethodType.methodType();
            v94 = new Object[3];
            v94[0] = v66;
            v94[1] = "X";
            v94[2] = v92;
            v262 = InternalUtil.invokeMethodHandle();
            v262 = InternalUtil.spreadOf();
            v100 = NewGlobalRef(v262);
            v262 = sub_46EF4360ED20(a1, 27770, v100);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v263 = (int)(v27.booleanValue());
        if (((int)(NativeSupport.raw(27771, v262))) == 0) {
            v103 = Object.lookup();
            return;
            v105 = new Class[3];
            v105[0] = MethodHandles.Lookup.class;
            v105[1] = String.class;
            v105[2] = MethodType.class;
            v112 = MethodType.methodType();
            return;
            v103.findStatic();
            return;
            v117 = new Class[3];
            v120 = env;
            NativeSupport.raw(a1, v117, 0, Object.class);
            v117[1] = Long.TYPE;
            v117[2] = Long.TYPE;
            v128 = MethodType.methodType();
            v130 = new Object[3];
            v130[0] = v103;
            v130[1] = "\u00ec";
            v130[2] = v128;
            v262 = InternalUtil.invokeMethodHandle();
            v262 = InternalUtil.spreadOf();
            v136 = NewGlobalRef(v262);
            v262 = sub_46EF4360ED20(a1, 27771, v136);
        }
        v31 = new Object[3];
        v31[0] = self.h;
        v36 = Long.valueOf();
        v31[1] = v36;
        v37 = Long.valueOf();
        v31[2] = v37;
        v41 = InternalUtil.invokeSpread();
        if (((int)v263) == 0) {
            // label LABEL_61:
            if (self == 0) {
            }
            if (self.A != 0) {
                v264 = self.A.toString();
                if (v264 != 0) {
                    v264 = v264.trim();
                    if (v264 != 0) {
                        v264 = v264.toLowerCase(Locale.ROOT);
                        self.S = v264;
                        return;
                    }
                }
            }
            // goto LABEL_221;
        }
        // goto LABEL_40;
        v138 = env;
        if (NullPointerException.class == 0) {
            v139 = NativeSupport.raw(a1);
            // goto LABEL_152;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_40:
        v47 = env;
        v263 = NativeSupport.raw(a1, CharSequence.class, CharSequence.compare, v264);
        if (((int)v263) == 0) {
            return;
        }
        if (self == 0) {
            v247 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_268;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_177;
            }
        }
        if (nn.class == 0) {
            // goto LABEL_177;
        }
        if (self.A == 0) {
            // goto LABEL_177;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_177;
        }
        v264 = 0;
        if (StringBuilder.class == 0) {
            // goto LABEL_177;
        }
        if (self.setLength == 0) {
            // goto LABEL_177;
        }
        if (self.A != 0) {
            self.A.setLength(v264);
            if (self == 0) {
                v247 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_268;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_177;
                }
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_177;
            }
            if (self.append == 0) {
                // goto LABEL_177;
            }
            if (self.A != 0) {
                v263 = self.A.append(v264);
                // goto LABEL_61;
                // goto LABEL_177;
            }
            // goto LABEL_258;
            // label LABEL_177:
            v162 = NativeSupport.exceptionOccurred();
            // label LABEL_205:
            v199 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_253;
            }
            v158 = NativeSupport.raw(a1, v162, Pl.class);
            // goto LABEL_207;
        }
        // label LABEL_258:
        v247 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_177;
        // label LABEL_268:
        v162 = NativeSupport.raw(a1);
        // goto LABEL_205;
        // goto LABEL_151;
        v139 = NativeSupport.raw(a1);
        // label LABEL_152:
        v142 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v139, Pl.class)) == 0) {
                v158 = v139 instanceof Pl;
                // label LABEL_207:
                if (v158 != 0) {
                    // label LABEL_209:
                    if (((int)(NativeSupport.raw(27773, v262))) == 0) {
                        v214 = Object.lookup();
                        return;
                        v216 = new Class[3];
                        v216[0] = MethodHandles.Lookup.class;
                        v216[1] = String.class;
                        v216[2] = MethodType.class;
                        v223 = MethodType.methodType();
                        return;
                        v214.findStatic();
                        return;
                        v228 = new Class[3];
                        v228[0] = Object.class;
                        v228[1] = Long.TYPE;
                        v228[2] = Long.TYPE;
                        v237 = MethodType.methodType();
                        v239 = new Object[3];
                        v239[0] = v214;
                        v239[1] = "X";
                        v239[2] = v237;
                        v262 = InternalUtil.invokeMethodHandle();
                        v262 = InternalUtil.spreadOf();
                        v245 = NewGlobalRef(v262);
                        v262 = sub_46EF4360ED20(a1, 27773, v245);
                    }
                    v201 = new Object[3];
                    v201[0] = v139;
                    v206 = Long.valueOf();
                    v201[1] = v206;
                    v207 = Long.valueOf();
                    v201[2] = v207;
                    v211 = InternalUtil.invokeSpread();
                    if (v211 != 0) {
                        Throw();
                        return;
                    }
                    // label LABEL_221:
                    return;
                }
                // label LABEL_253:
                Throw(v139);
                return;
            }
            if (((int)(NativeSupport.raw(27772, v262))) != 0) {
                // label LABEL_155:
                v145 = env;
                v146 = NativeSupport.raw(a1, 3, Object.class, 0, v31);
                v146[0] = v139;
                if (Long.class == 0) {
                    // goto LABEL_177;
                }
                if (Long.class == 0) {
                    // goto LABEL_177;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_177;
                }
                v152 = Long.valueOf();
                v146[1] = v152;
                if (NativeSupport.hasException()) {
                    // goto LABEL_177;
                }
                v153 = Long.valueOf();
                v146[2] = v153;
                if (NativeSupport.hasException()) {
                    // goto LABEL_177;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_177;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_177;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_177;
                }
                v157 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_177;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_177;
                }
                if (v157 != 0) {
                    Throw();
                    // goto LABEL_177;
                }
                // goto LABEL_258;
                // label LABEL_204:
                v162 = NativeSupport.raw(a1);
                // goto LABEL_205;
            }
            if (Object.class == 0) {
                // goto LABEL_177;
            }
            if (lookup == 0) {
                // goto LABEL_177;
            }
            v161 = Object.lookup();
            // goto LABEL_177;
            v145 = env;
            if (Class.class == 0) {
                // goto LABEL_204;
            }
            v164 = NativeSupport.raw(a1, 3, Class.class, 0);
            v145 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_204;
            }
            NativeSupport.raw(a1, v164, 0, MethodHandles.Lookup.class);
            v145 = env;
            if (String.class == 0) {
                // goto LABEL_204;
            }
            NativeSupport.raw(a1, v164, 1, String.class);
            v145 = env;
            if (MethodType.class == 0) {
                // goto LABEL_204;
            }
            NativeSupport.raw(a1, v164, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_177;
            }
            v171 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_177;
            }
            // goto LABEL_177;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_177;
            }
            v173 = env;
            if (self.findStatic == 0) {
                v162 = NativeSupport.raw(a1);
                // goto LABEL_205;
            }
            v257 = NativeSupport.raw(a1, "c");
            v161.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_177;
            }
            v178 = env;
            v179 = NativeSupport.raw(a1, 3, Class.class, 0, v257, v171, MethodHandles.Lookup.class);
            v178 = env;
            NativeSupport.raw(a1, v179, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_203;
            }
            v184 = env;
            if (Long.TYPE == 0) {
                v197 = NativeSupport.raw(a1);
                // goto LABEL_262;
            }
            v186 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v179[1] = v186;
            v179[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_203;
            }
            v189 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_203;
            }
            v178 = env;
            v191 = NativeSupport.raw(a1, 3, Object.class, 0, v179);
            v191[0] = v161;
            v191[1] = "X";
            v191[2] = v189;
            v262 = InternalUtil.invokeMethodHandle();
            v262 = InternalUtil.spreadOf();
            v252 = NewGlobalRef(v262);
            v262 = sub_46EF4360ED20(a1, 27772, v252);
            // goto LABEL_155;
            // label LABEL_203:
            v197 = NativeSupport.exceptionOccurred();
            // label LABEL_262:
            if ((v197 instanceof Pl) == 0) {
                Throw(v197);
                return;
            }
            // goto LABEL_209;
            v197 = NativeSupport.raw(a1);
            // goto LABEL_262;
            v140 = NativeSupport.exceptionOccurred();
        } else {
            NativeSupport.raw(a1);
        }
        // goto LABEL_253;
        // label LABEL_151:
        v139 = NativeSupport.exceptionOccurred();
        // goto LABEL_152;
    }

    // native EA: 0x46ef3d36a390  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void W(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallBooleanMethodA x8, CallNonvirtualVoidMethodA x1, CallObjectMethodA x8, CallStaticObjectMethodA x27, CallVoidMethodA x6, ExceptionCheck x410, ExceptionClear x45, ExceptionOccurred x77, GetArrayLength x1, GetIntField x2, GetObjectArrayElement x1, GetObjectField x26, GetStaticLongField x1, GetStaticObjectField x53, IsInstanceOf x35, NewGlobalRef x24, NewObjectArray x113, NewString
        return;
    }

    // native EA: 0x46ef3d37f5d0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void O(Object[] arg0) {
            byte v11;
            int v15;
            int v24;
            int v27;
            long v34;
            long v43;
            long v44;
            long v48;
            byte v52;
            long v54;
            int v58;
            long v72;
            long v79;
            long v85;
            long v86;
            long v91;
            long v97;
            long v98;
            int v101;
            long v108;
            long v111;
            long v116;
            long v129;
            long v131;
            long v136;
            long v141;
            long v146;
            long v148;
            long v152;
            long v157;
            long v161;
            long v163;
            long v165;
            long v172;
            long v174;
            long v180;
            long v181;
            long v186;
            long v188;
            long v191;
            long v193;
            long v199;
            long v200;
            long v204;
            long v206;
            long v213;
            long v218;
            long v227;
            long v229;
            long v235;
            long v237;
            long v242;
            long v243;
            long v247;
            long v248;
            long v251;
            long v253;
            long v259;
            long v260;
            long v264;
            long v269;
            long v274;
            Object[] v275 = new Object[6];
            long v276;
            long v277;
            long v278;
            long v279;
            long v280;
            long v283;
            long v285;
            int v286;
            long v287;
            long v294;
            long v295;

        if (arg0 == 0) {
            // goto LABEL_297;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_298;
        }
        if (Integer.class == 0) {
            // goto LABEL_300;
        }
        v11 = arg0[2] instanceof Integer;
        if (v11 == 0) {
            // goto LABEL_147;
        }
        if (Integer.class == 0) {
            // goto LABEL_300;
        }
        if (self.intValue == 0) {
            // goto LABEL_300;
        }
        if (arg0[2] == 0) {
            // goto LABEL_297;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_300;
        }
        v15 = arg0[2].intValue();
        if (arg0 == 0) {
            // goto LABEL_297;
        }
        if ((((int)4) >= arg0.length) || (((int)4) < 0)) {
            // goto LABEL_3;
        }
        if (LM.class == 0) {
            // goto LABEL_300;
        }
        if ((arg0[4] instanceof LM) == 0) {
            // goto LABEL_149;
        }
        if (arg0 == 0) {
            // goto LABEL_297;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof Integer) == 0) {
            // goto LABEL_149;
        }
        if (arg0[0] == 0) {
            // goto LABEL_297;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_300;
        }
        v286 = arg0[0].intValue();
        if (arg0 == 0) {
            // goto LABEL_297;
        }
        if ((((int)6) >= arg0.length) || (((int)6) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[6] instanceof Integer) == 0) {
            // goto LABEL_149;
        }
        if (arg0[6] == 0) {
            // goto LABEL_297;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_300;
        }
        v24 = LOWORD(arg0[6].intValue());
        if (arg0 == 0) {
            // goto LABEL_297;
        }
        if ((((int)5) >= arg0.length) || (((int)5) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[5] instanceof Integer) == 0) {
            // goto LABEL_149;
        }
        if (arg0[5] == 0) {
            // goto LABEL_297;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_300;
        }
        v27 = arg0[5].intValue();
        if (arg0 == 0) {
            // goto LABEL_297;
        }
        if ((((int)3) >= arg0.length) || (((int)3) < 0)) {
            // goto LABEL_3;
        }
        if (Map.class == 0) {
            // goto LABEL_300;
        }
        if ((arg0[3] instanceof Map) == 0) {
            // label LABEL_149:
            // goto LABEL_148;
        }
        v274 = (v24 | (((long)((int)v286)) << 48)) | (((long)((int)v15)) << 16);
        if (nn.class == 0) {
            // goto LABEL_300;
        }
        if (nn.d == 0) {
            // goto LABEL_300;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_300;
        }
        v287 = v274 ^ nn.d;
        v34 = (v274 ^ nn.d) ^ 0x44D8C1407F43;
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_300;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_300;
            }
        }
        if (self.L == 0) {
            // goto LABEL_300;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_300;
        }
        if (List.class == 0) {
            // goto LABEL_300;
        }
        if (self.clear == 0) {
            // goto LABEL_300;
        }
        if (self.L == 0) {
            // label LABEL_297:
            // label LABEL_298:
            // goto LABEL_300;
        }
        self.L.clear();
        if (NativeSupport.hasException()) {
            // goto LABEL_300;
        }
        if (((int)(NativeSupport.raw(27811, v277))) == 0) {
            v279 = Object.lookup();
            v108 = new Class[3];
            v111 = env;
            NativeSupport.raw(a1, v108, 0, MethodHandles.Lookup.class);
            v108[1] = String.class;
            v108[2] = MethodType.class;
            v116 = MethodType.methodType();
            v280 = v279.findStatic();
            v285 = new Class[2];
            v285[0] = Long.TYPE;
            v285[1] = Long.TYPE;
            v129 = MethodType.methodType();
            v131 = new Object[3];
            v131[0] = v279;
            v131[1] = "X";
            v131[2] = v129;
            v277 = InternalUtil.invokeMethodHandle();
            v277 = InternalUtil.spreadOf();
            v136 = NewGlobalRef(v277);
            v277 = sub_46EF4360ED20(a1, 27811, v136);
            // goto LABEL_49;
            // label LABEL_300:
            if (0 != 0) {
                // label LABEL_301:
                PopLocalFrame(0);
            }
            return;
        }
        // label LABEL_49:
        if (Object.class == 0) {
            // goto LABEL_300;
        }
        v279 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_300;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_300;
        }
        v43 = Long.valueOf();
        v279[0] = v43;
        if (NativeSupport.hasException()) {
            // goto LABEL_300;
        }
        v44 = Long.valueOf();
        v279[1] = v44;
        if (NativeSupport.hasException()) {
            // goto LABEL_300;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_300;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_300;
        }
        v48 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_300;
        }
        if (Boolean.class == 0) {
            // goto LABEL_300;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_300;
        }
        v274 = (int)(v48.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_300;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_3;
        }
        if (List.class == 0) {
            // goto LABEL_300;
        }
        v52 = arg0[1] instanceof List;
        if (v52 == 0) {
            // label LABEL_147:
            // label LABEL_148:
            // goto LABEL_298;
        }
        if (List.class == 0) {
            // goto LABEL_300;
        }
        if (self.iterator == 0) {
            // goto LABEL_300;
        }
        if (arg0[1] == 0) {
            // goto LABEL_297;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_300;
        }
        v54 = arg0[1].iterator();
        v279 = v274;
        v274 = arg0[1].iterator();
        if (Iterator.class == 0) {
            // goto LABEL_300;
        }
        v295 = v287 ^ 0x3757E716F2B9;
        v294 = v287 ^ 0x6FAA10B3686D;
        v283 = v287 ^ 0x5962C6841566;
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_300;
            }
            if (v274 == 0) {
                // goto LABEL_297;
            }
            v274 = (int)(v274.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_300;
            }
            if (((int)v274) == 0) {
                break;
            }
            if (self.next == 0) {
                // goto LABEL_300;
            }
            if (v54 == 0) {
                // goto LABEL_212;
            }
            v274 = v54.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_300;
            }
            // label LABEL_82:
            v285 = 0;
            if (int[].class == 0) {
                // goto LABEL_300;
            }
            if ((v274 instanceof int[]) == 0) {
                // goto LABEL_149;
            }
            v274 = v279;
            if (((int)v279) == 0) {
                // goto LABEL_300;
            }
            if (Object.class == 0) {
                // goto LABEL_300;
            }
            // goto LABEL_300;
            if (Long.class == 0) {
                // goto LABEL_300;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_300;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_300;
            }
            v72 = Long.valueOf(v283);
            v283[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_300;
            }
            if (v274 == 0) {
                // goto LABEL_297;
            }
            v274[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_300;
            }
            if (arg0[3] == 0) {
                // goto LABEL_297;
            }
            arg0[3][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_300;
            }
            if (nn.class == 0) {
                // goto LABEL_300;
            }
            if (self.R == 0) {
                // goto LABEL_300;
            }
            if (self == 0) {
                // goto LABEL_297;
            }
            v274 = self.R(arg0[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_300;
            }
            if ((v15 <= 0) || (, v274 != 0)) {
                if (self == 0) {
                    v79 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_219;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_218;
                    }
                }
                if (nn.class == 0) {
                    // goto LABEL_218;
                }
                if (self.S == 0) {
                    // goto LABEL_218;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_218;
                }
                if (Object.class == 0) {
                    // goto LABEL_218;
                }
                // goto LABEL_218;
                if (Long.class == 0) {
                    // goto LABEL_218;
                }
                if (Long.class == 0) {
                    // goto LABEL_218;
                }
                v85 = env;
                if (Long.valueOf == 0) {
                    v157 = NativeSupport.raw(a1);
                    // goto LABEL_220;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_218;
                }
                v86 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
                v295[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_218;
                }
                if (self.S == 0) {
                    // goto LABEL_216;
                }
                self.S[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_218;
                }
                if (CNf.class == 0) {
                    // goto LABEL_218;
                }
                if (self.m == 0) {
                    // goto LABEL_218;
                }
                if (v274 == 0) {
                    // label LABEL_216:
                    v79 = env;
                    if (NullPointerException.class != 0) {
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_218:
                        v157 = NativeSupport.exceptionOccurred();
                    } else {
                        // label LABEL_219:
                        v157 = NativeSupport.raw(a1);
                    }
                    // label LABEL_220:
                    v161 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_325;
                    }
                    if ((NativeSupport.raw(a1, v157, Pl.class)) == 0) {
                        // goto LABEL_326;
                    }
                    if (((int)(NativeSupport.raw(27814, v277))) != 0) {
                        // goto LABEL_304;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_320;
                    }
                    if (lookup == 0) {
                        // goto LABEL_320;
                    }
                    v163 = Object.lookup();
                    // goto LABEL_320;
                    v97 = env;
                    if (Class.class == 0) {
                        // goto LABEL_317;
                    }
                    v165 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v97 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_317;
                    }
                    NativeSupport.raw(a1, v165, 0, MethodHandles.Lookup.class);
                    v97 = env;
                    if (String.class == 0) {
                        // goto LABEL_317;
                    }
                    NativeSupport.raw(a1, v165, 1, String.class);
                    v97 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_317;
                    }
                    NativeSupport.raw(a1, v165, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_320;
                    }
                    v172 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_320;
                    }
                    // goto LABEL_320;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_320;
                    }
                    v174 = env;
                    if (self.findStatic == 0) {
                        v200 = NativeSupport.raw(a1);
                        // goto LABEL_322;
                    }
                    v269 = NativeSupport.raw(a1, "c");
                    v163.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_320;
                    }
                    if (Pl.class == 0) {
                        NativeSupport.exceptionOccurred();
                        // goto LABEL_326;
                    }
                    v180 = env;
                    if (Class.class == 0) {
                        // goto LABEL_251;
                    }
                    v181 = NativeSupport.raw(a1, 3, Class.class, 0, v269, v172);
                    v180 = env;
                    if (Object.class == 0) {
                        // goto LABEL_251;
                    }
                    NativeSupport.raw(a1, v181, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_250;
                    }
                    v186 = env;
                    if (Long.TYPE != 0) {
                        v188 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v181[1] = v188;
                        v181[2] = Long.TYPE;
                        if ((MethodType.class == 0) || (, v191 = MethodType.methodType(), NativeSupport.hasException())) {
                            // label LABEL_250:
                        } else {
                            v180 = env;
                            v193 = NativeSupport.raw(a1, 3, Object.class, 0, v181);
                            v193[0] = v163;
                            v193[1] = "X";
                            v193[2] = v191;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_250;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_250;
                            }
                            v277 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_250;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_250;
                            }
                            v277 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_250;
                            }
                            v251 = NewGlobalRef(v277);
                            v277 = sub_46EF4360ED20(a1, 27814, v251);
                            // label LABEL_304:
                            v97 = env;
                            v253 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v253[0] = v157;
                            v259 = Long.valueOf();
                            v253[1] = v259;
                            v260 = Long.valueOf();
                            v253[2] = v260;
                            v264 = InternalUtil.invokeSpread();
                            if (v264 != 0) {
                                Throw();
                                // goto LABEL_320;
                            }
                            // label LABEL_318:
                            v91 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_320;
                            // label LABEL_321:
                            v200 = NativeSupport.raw(a1);
                            // label LABEL_322:
                            v161 = env;
                            if ((NativeSupport.raw(a1, v200, Pl.class)) != 0) {
                                // label LABEL_257:
                                if (((int)(NativeSupport.raw(27817, v277))) == 0) {
                                    if (Object.class == 0) {
                                        // goto LABEL_300;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_300;
                                    }
                                    v204 = Object.lookup();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_300;
                                    }
                                    // goto LABEL_300;
                                    if (Class.class == 0) {
                                        // goto LABEL_300;
                                    }
                                    v206 = new Class[3];
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_300;
                                    }
                                    v206[0] = MethodHandles.Lookup.class;
                                    if (String.class == 0) {
                                        // goto LABEL_300;
                                    }
                                    v206[1] = String.class;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_300;
                                    }
                                    v206[2] = MethodType.class;
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_300;
                                    }
                                    v213 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_300;
                                    }
                                    // goto LABEL_300;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_300;
                                    }
                                    if (self.findStatic == 0) {
                                        // goto LABEL_300;
                                    }
                                    v204.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_300;
                                    }
                                    // goto LABEL_300;
                                    if (Class.class == 0) {
                                        // goto LABEL_300;
                                    }
                                    v218 = new Class[3];
                                    if (Object.class == 0) {
                                        // goto LABEL_300;
                                    }
                                    v218[0] = Object.class;
                                    if (Long.class == 0) {
                                        // goto LABEL_300;
                                    }
                                    if (Long.TYPE == 0) {
                                        // goto LABEL_300;
                                    }
                                    v218[1] = Long.TYPE;
                                    v218[2] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_300;
                                    }
                                    v227 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_300;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_300;
                                    }
                                    v229 = new Object[3];
                                    v229[0] = v204;
                                    v229[1] = "X";
                                    v229[2] = v227;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_300;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_300;
                                    }
                                    v277 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_300;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_300;
                                    }
                                    v277 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_300;
                                    }
                                    v235 = NewGlobalRef(v277);
                                    v277 = sub_46EF4360ED20(a1, 27817, v235);
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_300;
                                }
                                v237 = new Object[3];
                                v237[0] = v200;
                                if (Long.class == 0) {
                                    // goto LABEL_300;
                                }
                                if (Long.valueOf == 0) {
                                    // goto LABEL_300;
                                }
                                v242 = Long.valueOf();
                                v237[1] = v242;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_300;
                                }
                                v243 = Long.valueOf();
                                v237[2] = v243;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_300;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_300;
                                }
                                if (InternalUtil.invokeSpread == 0) {
                                    // goto LABEL_300;
                                }
                                v247 = InternalUtil.invokeSpread();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_300;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_300;
                                }
                                if (v247 == 0) {
                                    // goto LABEL_297;
                                }
                                v248 = env;
                                // goto LABEL_328;
                            }
                            // label LABEL_326:
                            v248 = env;
                            // goto LABEL_328;
                            // label LABEL_325:
                            NativeSupport.raw(a1);
                            // goto LABEL_326;
                            // label LABEL_320:
                            v200 = NativeSupport.exceptionOccurred();
                            // goto LABEL_322;
                            // label LABEL_317:
                            v200 = NativeSupport.raw(a1);
                            // goto LABEL_322;
                            // label LABEL_251:
                            v199 = NativeSupport.raw(a1);
                        }
                    } else {
                        v199 = NativeSupport.raw(a1);
                    }
                    if ((v199 instanceof Pl) != 0) {
                        // goto LABEL_257;
                    }
                    v248 = env;
                    // label LABEL_328:
                    NativeSupport.raw(a1);
                    if (0 != 0) {
                        // goto LABEL_301;
                    }
                    return;
                }
                v274 = v199.m(0xCAAF620FF917E98A);
                if (NativeSupport.hasException()) {
                    // goto LABEL_218;
                }
                if (((int)v274) != 0) {
                    if (self == 0) {
                        v91 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_321;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_320;
                        }
                    }
                    if (nn.class == 0) {
                        // goto LABEL_320;
                    }
                    if (self.L == 0) {
                        // goto LABEL_320;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_320;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_320;
                    }
                    // goto LABEL_320;
                    if (Long.class == 0) {
                        // goto LABEL_320;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_320;
                    }
                    v97 = env;
                    if (Long.valueOf == 0) {
                        // goto LABEL_317;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_320;
                    }
                    v98 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
                    v294[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_320;
                    }
                    if (CNf.class == 0) {
                        // goto LABEL_320;
                    }
                    if (self.L == 0) {
                        // goto LABEL_320;
                    }
                    if (v274 == 0) {
                        // goto LABEL_318;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_320;
                    }
                    if (List.class == 0) {
                        // goto LABEL_320;
                    }
                    if (self.add == 0) {
                        // goto LABEL_320;
                    }
                    if (self.L == 0) {
                        // goto LABEL_318;
                    }
                    v274 = self.L.add(v274.L(v294));
                    if (NativeSupport.hasException()) {
                        // goto LABEL_320;
                    }
                }
            }
            v274 = v279;
            v101 = v285 + 1;
            if (((int)(v285 + 1)) >= 0x100) {
        }
            v278 = 0;
            if (Iterator.class == 0) {
                // goto LABEL_300;
            }
        }
        if (v286 < 0) {
            if (v278 < 0xFF) {
                ++v58;
        }
            // goto LABEL_82;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_300;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_300;
            }
        }
        if (nn.class == 0) {
            // goto LABEL_300;
        }
        if (self.L == 0) {
            // goto LABEL_300;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_300;
        }
        if (List.class == 0) {
            // goto LABEL_300;
        }
        if (self.size == 0) {
            // goto LABEL_300;
        }
        if (self.L != 0) {
            if (NativeSupport.hasException()) {
                // goto LABEL_300;
            }
            if (Object.class == 0) {
                // goto LABEL_300;
            }
            // goto LABEL_300;
            v141 = self.L.size();
            if (Integer.class == 0) {
                // goto LABEL_300;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_300;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_300;
            }
            v276 = 3;
            v146 = Integer.valueOf(v141);
            if ((self.L.size()) != 0) {
                self.L.size()[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_300;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_300;
                }
                v148 = Integer.valueOf(v27);
                if (v27 != 0) {
                    v27[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_300;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_300;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_300;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_300;
                    }
                    v152 = Long.valueOf(v34);
                    v34[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_300;
                    }
                    if (arg0[4] != 0) {
                        arg0[4][0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_300;
                        }
                        if (nn.class == 0) {
                            // goto LABEL_300;
                        }
                        if (self.B == 0) {
                            // goto LABEL_300;
                        }
                        self.B(arg0[4]);
                        if (0 != 0) {
                            // goto LABEL_301;
                        }
                        return;
                    }
                }
            }
        }
        // label LABEL_212:
        if (NullPointerException.class == 0) {
            // goto LABEL_300;
        }
        if (0 != 0) {
            // goto LABEL_301;
        }
    }

    // native EA: 0x46ef3d383030  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void B(Object[] arg0) {
            byte v11;
            int v14;
            byte v22;
            long v30;
            long v34;
            long v40;
            long v41;
            long v42;
            long v49;
            byte v52;
            long v56;
            long v61;
            long v66;
            long v67;
            long v77;
            long v79;
            long v82;
            long v94;
            long v97;
            long v100;
            long v110;
            long v112;
            long v117;
            long v120;
            long v123;
            long v133;
            long v135;
            long v143;
            long v145;
            long v149;
            long v152;
            long v154;
            long v160;
            long v168;
            long v181;
            long v183;
            long v189;
            long v191;
            long v193;
            long v201;
            long v202;
            long v203;
            long v204;
            long v205;
            long v207;
            long v208;
            long v209;
            long v210;
            long v211;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 2) {
            // goto LABEL_5;
        }
        v11 = arg0[2] instanceof Integer;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[2] == 0) {
            // goto LABEL_76;
        }
        v14 = arg0[2].intValue();
        if (arg0.length <= 0) {
            // goto LABEL_17;
        }
        if ((arg0[0] instanceof LM) == 0) {
            // label LABEL_20:
            // goto LABEL_77;
        }
        if (arg0.length <= 1) {
            // label LABEL_17:
            // goto LABEL_77;
        }
        v22 = arg0[1] instanceof Long;
        if (v22 == 0) {
            // label LABEL_80:
            // goto LABEL_20;
        }
        if (arg0[1] == 0) {
            // label LABEL_76:
            // label LABEL_77:
            return;
        }
        arg0[1].longValue();
        if (((int)(NativeSupport.raw(27809, v201))) == 0) {
            v203 = Object.lookup();
            v77 = env;
            v208 = NativeSupport.raw(a1, Integer.class);
            v79 = new Class[1];
            v82 = env;
            NativeSupport.raw(a1, v79, 0, Object.class);
            v207 = MethodType.methodType();
            v211 = new Class[0];
            v191 = (int)(((int)(v211 >>> 32)) >>> 32);
            v204 = MethodType.methodType();
            v191 = 5;
            v205 = MethodHandleNatives.linkMethodHandleConstant();
            v94 = new Class[1];
            v94[0] = Cuu.class;
            v209 = MethodType.methodType();
            v97 = new Class[6];
            v100 = env;
            NativeSupport.raw(a1, v97, 0, MethodHandles.Lookup.class);
            v97[1] = String.class;
            v97[2] = MethodType.class;
            v97[3] = MethodType.class;
            v97[4] = MethodHandle.class;
            v97[5] = MethodType.class;
            v202 = MethodType.methodType();
            return;
            v202 = v203.findStatic();
            return;
            v193 = new Class[0];
            v110 = MethodType.methodType();
            v112 = new Object[6];
            v112[0] = v203;
            v112[1] = "applyAsInt";
            v112[2] = v110;
            v112[3] = v207;
            v112[4] = v205;
            v112[5] = v209;
            v201 = InternalUtil.invokeMethodHandle();
            v201 = InternalUtil.spreadOf();
            v117 = NewGlobalRef(v201);
            v201 = sub_46EF4360ED20(a1, 27809, v117);
        }
        v30 = new Object[0];
        v209 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(27810, v201))) == 0) {
            v208 = Object.lookup();
            v120 = new Class[3];
            v123 = env;
            NativeSupport.raw(a1, v120, 0, MethodHandles.Lookup.class);
            v120[1] = String.class;
            v120[2] = MethodType.class;
            v202 = MethodType.methodType();
            return;
            v202 = v208.findStatic();
            v133 = new Class[5];
            v133[0] = Object.class;
            v133[1] = Object.class;
            v135 = env;
            NativeSupport.raw(a1, v133, 2, Object.class);
            v133[3] = Long.TYPE;
            v133[4] = Long.TYPE;
            v143 = MethodType.methodType();
            v145 = new Object[3];
            v145[0] = v208;
            v145[1] = "\u00ec";
            v145[2] = v143;
            v201 = InternalUtil.invokeMethodHandle();
            v201 = InternalUtil.spreadOf();
            v149 = NewGlobalRef(v201);
            v201 = sub_46EF4360ED20(a1, 27810, v149);
        }
        v34 = new Object[5];
        v34[0] = arg0[0];
        v34[1] = self.L;
        v34[2] = v209;
        v40 = Long.valueOf();
        v41 = env;
        NativeSupport.raw(a1, v34, 3, v40);
        v42 = Long.valueOf();
        v34[4] = v42;
        InternalUtil.invokeSpread();
        if (self.J != 0) {
            if (v14 < 0) {
                // goto LABEL_17;
            }
            if (v14 >= self.J.length) {
                // goto LABEL_17;
            }
            v49 = self.J[(int)v14];
            if (arg0.length <= 3) {
                // goto LABEL_17;
            }
            v52 = arg0[3] instanceof Integer;
            if (v52 != 0) {
                if (arg0[3] != 0) {
                    arg0[3].intValue();
                    if (((int)(NativeSupport.raw(27812, v201))) == 0) {
                        v152 = Object.lookup();
                        return;
                        v154 = new Class[3];
                        v154[0] = MethodHandles.Lookup.class;
                        v154[1] = String.class;
                        v154[2] = MethodType.class;
                        v160 = MethodType.methodType();
                        return;
                        v210 = v152.findStatic();
                        v168 = new Class[4];
                        v168[0] = Object.class;
                        v168[1] = Integer.TYPE;
                        v168[2] = Long.TYPE;
                        v168[3] = Long.TYPE;
                        v181 = MethodType.methodType();
                        v183 = new Object[3];
                        v183[0] = v152;
                        v183[1] = "\u00ec";
                        v183[2] = v181;
                        v201 = InternalUtil.invokeMethodHandle();
                        v201 = InternalUtil.spreadOf();
                        v189 = NewGlobalRef(v201);
                        v201 = sub_46EF4360ED20(a1, 27812, v189);
                    }
                    v56 = new Object[4];
                    v56[0] = v49;
                    v61 = Integer.valueOf();
                    v56[1] = v61;
                    v66 = Long.valueOf();
                    v56[2] = v66;
                    v67 = Long.valueOf();
                    v56[3] = v67;
                    InternalUtil.invokeSpread();
                    return;
                }
                // goto LABEL_76;
            }
            // goto LABEL_80;
        }
        // goto LABEL_76;
    }

    // native EA: 0x46ef3d385670  (([Ljava/lang/Object;)La/CNf;)
    // lift confidence: low
    private CNf R(Object[] arg0) {
            byte v13;
            long v24;
            long v26;
            long v31;
            long v32;
            long v36;
            long v42;
            long v43;
            long v46;
            long v49;
            long v50;
            long v56;
            long v57;
            long v61;
            long v63;
            long v65;
            long v72;
            long v80;
            long v86;
            long v89;
            long v91;
            long v97;
            int v99;
            byte v101;
            long v103;
            long v104;
            long v114;
            long v116;
            long v120;
            long v124;
            long v128;
            long v135;
            long v157;
            long v164;
            long v166;
            long v172;
            long v173;
            long v178;
            long v180;
            long v183;
            long v184;
            long v186;
            long v188;
            long v193;
            long v194;
            long v198;
            long v199;
            long v203;
            long v205;
            long v212;
            long v217;
            long v226;
            long v228;
            long v234;
            long v236;
            long v238;
            long v241;
            long v246;
            long v256;
            long v258;
            long v265;
            long v267;
            long v273;
            long v275;
            long v277;
            long v283;
            long v288;
            long v293;
            long v294;
            long v295;
            long v296;

        v295.m256i_i64[0] = arg0;
        v295.m256i_i32[2] = 0;
        if (arg0 == 0) {
            // goto LABEL_221;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_222;
        }
        v295.m256i_i64[0] = arg0[0];
        if ((arg0[0] instanceof Map) == 0) {
            // goto LABEL_93;
        }
        v295.m256i_i64[0] = arg0;
        v295.m256i_i32[2] = 2;
        if (arg0.length <= 2) {
            // goto LABEL_6;
        }
        v295.m256i_i64[0] = arg0[2];
        v13 = arg0[2] instanceof Long;
        if (v13 == 0) {
            // label LABEL_94:
            // goto LABEL_222;
        }
        if (v295.m256i_i64[0] == 0) {
            // goto LABEL_221;
        }
        v295.m256i_i64[0] = v295.m256i_i64[0].longValue();
        v295.m256i_i64[0] = arg0;
        v295.m256i_i32[2] = 1;
        if (arg0 == 0) {
            // goto LABEL_221;
        }
        if ((v295.m256i_i32[2] >= arg0.length) || (v295.m256i_i32[2] < 0)) {
            // goto LABEL_6;
        }
        v295.m256i_i64[0] = arg0[length];
        if ((v295.m256i_i64[0] instanceof int[]) == 0) {
            // label LABEL_93:
            // goto LABEL_94;
        }
        v24 = nn.d ^ v295.m256i_i64[0];
        v295.m256i_i64[1] = 0x1D71C77F4473;
        v295.m256i_i64[0] = v24;
        if (((int)(NativeSupport.raw(27815, v293))) == 0) {
            v63 = Object.lookup();
            return null;
            v65 = new Class[3];
            v65[0] = MethodHandles.Lookup.class;
            v65[1] = String.class;
            v65[2] = MethodType.class;
            v72 = MethodType.methodType();
            v63.findStatic();
            v80 = new Class[2];
            v86 = GetStaticObjectField(Long.class);
            v80[0] = v86;
            v80[1] = Long.TYPE;
            v89 = MethodType.methodType();
            v91 = new Object[3];
            v91[0] = v63;
            v91[1] = "X";
            v91[2] = v89;
            v293 = InternalUtil.invokeMethodHandle();
            v293 = InternalUtil.spreadOf();
            v97 = NewGlobalRef(v293);
            v293 = sub_46EF4360ED20(a1, 27815, v97);
        }
        v26 = new Object[2];
        v31 = Long.valueOf();
        v26[0] = v31;
        v32 = Long.valueOf();
        v26[1] = v32;
        v36 = InternalUtil.invokeSpread();
        v294 = (int)(v36.booleanValue());
        if (v294 == 0) {
            v295.m256i_i32[0] = 0;
            // goto LABEL_85;
        }
        if (v295.m256i_i64[0] == 0) {
            return null;
        }
        v295.m256i_i32[0] = v294;
        if (Pb.class == 0) {
            // goto LABEL_39;
        }
        if (Pb.class == 0) {
            // goto LABEL_39;
        }
        v42 = env;
        v294 = NativeSupport.raw(a1, Pb.class, Pb.S, v295.m256i_i64[0]);
        if (NativeSupport.hasException()) {
            // label LABEL_39:
            v43 = NativeSupport.exceptionOccurred();
            // goto LABEL_40;
        }
        if (((int)v294) != 0) {
            return null;
        }
        v295.m256i_i64[0] = v295.m256i_i64[0];
        if (arg0[0] == 0) {
            // goto LABEL_221;
        }
        v294 = arg0[0].get(v295);
        // label LABEL_85:
        if ((v294 instanceof CNf) != 0) {
            if (v294 == 0) {
                return null;
            }
            v295.m256i_i64[0] = v24;
            v295.m256i_i64[1] = 1;
            if (v24 < 2) {
                v99 = -(v24 != 1);
            }
            v295.m256i_i32[0] = v99;
            if (v24 <= 0) {
                // goto LABEL_109;
            }
            if (v294 != 0) {
                // label LABEL_92:
                // label LABEL_109:
                v295.m256i_i64[0] = v24 ^ 0x1D71C77F4473;
                v295.m256i_i32[2] = 1;
                v295.m256i_i64[1] = new Object[v295.m256i_u32[2]];
                if (v295.m256i_i64[1] == 0) {
                    return null;
                }
                *(v295.m256i_u64[1]) = *v295.m256i_i8;
                v295.m256i_i64[0] = v295.m256i_i64[2];
                *(v295.m256i_u64[2]) = *(v295.m256i_u64[1]);
                v295.m256i_i64[1] = v295.m256i_i64[3];
                v295.m256i_i64[2] = Long.valueOf(v295.m256i_u64[2]);
                v295.m256i_i32[6] = 0;
                v295.m256i_i64[2] = v295.m256i_i64[3];
                v295.m256i_i64[3] = v295.m256i_i64[2];
                v295.m256i_i64[1][0] = /*value unresolved*/ null;
                if (v294 != 0) {
                    v294 = v294.w(v295);
                    if (v294 != 0) {
                        v294.S();
                        return null;
                    }
                }
                // goto LABEL_221;
            }
            v114 = new gJ();
            if (v114 == 0) {
                return null;
            }
            v295.m256i_i64[0] = v114;
            v295.m256i_i64[1] = v295.m256i_i64[0];
            v295.m256i_i32[4] = 12261;
            v295.m256i_i64[3] = v24 ^ 0x28E45D7D7C4339A9;
            if (((int)(NativeSupport.raw(27822, v293))) == 0) {
                v236 = Object.lookup();
                return null;
                v238 = new Class[3];
                v241 = env;
                NativeSupport.raw(a1, v238, 0, MethodHandles.Lookup.class);
                v238[1] = String.class;
                v238[2] = MethodType.class;
                v246 = MethodType.methodType();
                v236.findStatic();
                v256 = new Class[2];
                v258 = env;
                NativeSupport.raw(a1, v256, 0, Integer.TYPE);
                v256[1] = Long.TYPE;
                v265 = MethodType.methodType();
                v267 = new Object[3];
                v267[0] = v236;
                v267[1] = "o";
                v267[2] = v265;
                v293 = InternalUtil.invokeMethodHandle();
                v293 = InternalUtil.spreadOf();
                v273 = NewGlobalRef(v293);
                v293 = sub_46EF4360ED20(a1, 27822, v273);
            }
            v116 = new Object[2];
            v120 = Integer.valueOf();
            v116[0] = v120;
            v124 = Long.valueOf();
            v116[1] = v124;
            v128 = InternalUtil.invokeSpread();
            v295.m256i_i32[4] = v128.intValue();
            if (v295.m256i_i64[0] != 0) {
                super.<init>(v295.m256i_u64[1]);
                v135 = new CNf();
                if (v135 == 0) {
                    return null;
                }
                v295.m256i_i64[0] = v135;
                v295.m256i_i64[1] = self;
                v295.m256i_i64[2] = self;
                if (self == 0) {
                }
                v295.m256i_i32[4] = v295.m256i_i64[2].v;
                *(v295.m256i_u64[2]) = *(v295.m256i_u64[1]);
                v295.m256i_i64[1] = v295.m256i_i64[3];
                v296 = 1;
                ++v295.m256i_i32[6];
                if (v295.m256i_i64[2] == 0) {
                }
                v295.m256i_i64[2].v = v295.m256i_u32[6];
                v295.m256i_i64[2] = v295.m256i_i64[0];
                v295.m256i_i64[3] = v295.m256i_i64[0];
                v295.m256i_i64[3] = Pb.Z(v295.m256i_u64[3]);
                v296 = v24 ^ 0x3F8F9F5D9ECD;
                if (v295.m256i_i64[0] != 0) {
                    super.<init>(v295.m256i_u64[1]);
                    v295.m256i_i64[0] = v295.m256i_i64[0];
                    v295.m256i_i64[1] = v135;
                    if (arg0[0] != 0) {
                        v294 = arg0[0].put(v295);
                        if (self == 0) {
                        }
                        v295.m256i_i64[0] = v135;
                        if (v135 == 0) {
                        }
                        v295.m256i_i32[0] = v295.m256i_i64[0].e;
                        v295.m256i_i64[0] = Integer.valueOf(v295);
                        v295.m256i_i64[1] = v135;
                        if (self.H != 0) {
                            v294 = self.H.put(v295);
                            // goto LABEL_92;
                        }
                    }
                }
            }
            // label LABEL_221:
            // label LABEL_222:
            return null;
        }
        // goto LABEL_93;
        v43 = NativeSupport.raw(a1);
        // label LABEL_40:
        v46 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_96;
        }
        if ((NativeSupport.raw(a1, v43, Pl.class)) == 0) {
            v101 = v43 instanceof Pl;
            // goto LABEL_207;
        }
        v295.m256i_i64[0] = 0x6F4D7F68D0FE4C68;
        v295.m256i_i64[1] = v24;
        if (((int)(NativeSupport.raw(27818, v293))) != 0) {
            // label LABEL_43:
            v49 = env;
            v50 = NativeSupport.raw(a1, 3, Object.class, 0);
            v50[0] = v43;
            v56 = Long.valueOf();
            v50[1] = v56;
            v57 = Long.valueOf();
            v50[2] = v57;
            v61 = InternalUtil.invokeSpread();
            if (v61 != 0) {
                Throw();
            } else {
                v275 = env;
                if (NullPointerException.class == 0) {
                    v104 = NativeSupport.raw(a1);
                    // goto LABEL_205;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_101;
            // label LABEL_204:
            v104 = NativeSupport.raw(a1);
            // goto LABEL_205;
        }
        v103 = Object.lookup();
        v49 = env;
        if (Class.class == 0) {
            // goto LABEL_204;
        }
        v157 = NativeSupport.raw(a1, 3, Class.class, 0);
        v49 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_204;
        }
        NativeSupport.raw(a1, v157, 0, MethodHandles.Lookup.class);
        v49 = env;
        if (String.class == 0) {
            // goto LABEL_204;
        }
        NativeSupport.raw(a1, v157, 1, String.class);
        v49 = env;
        if (MethodType.class == 0) {
            // goto LABEL_204;
        }
        NativeSupport.raw(a1, v157, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_101;
        }
        v164 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
        }
        // goto LABEL_101;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_101;
        }
        v166 = env;
        if (self.findStatic == 0) {
            v104 = NativeSupport.raw(a1);
            // goto LABEL_205;
        }
        v288 = NativeSupport.raw(a1, "c");
        v103.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
        }
        v172 = env;
        v173 = NativeSupport.raw(a1, 3, Class.class, 0, v288, v164, MethodHandles.Lookup.class, v293);
        v172 = env;
        NativeSupport.raw(a1, v173, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_203;
        }
        v178 = env;
        if (Long.TYPE == 0) {
            v184 = NativeSupport.raw(a1);
            // goto LABEL_298;
        }
        v180 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v173[1] = v180;
        v173[2] = Long.TYPE;
        // label LABEL_203:
        // label LABEL_298:
        if ((v184 instanceof Pl) == 0) {
            v199 = env;
            // goto LABEL_255;
        }
        // goto LABEL_209;
        v172 = env;
        v277 = NativeSupport.raw(a1, 3, Object.class, 0, v173);
        v277[0] = v103;
        v277[1] = "X";
        v277[2] = v183;
        v293 = InternalUtil.invokeMethodHandle();
        v293 = InternalUtil.spreadOf();
        v283 = NewGlobalRef(v293);
        v293 = sub_46EF4360ED20(a1, 27818, v283);
        // goto LABEL_43;
        // goto LABEL_203;
        v184 = NativeSupport.raw(a1);
        // goto LABEL_298;
        NativeSupport.exceptionOccurred();
        // label LABEL_96:
        // label LABEL_254:
        v199 = env;
        // goto LABEL_255;
        // label LABEL_101:
        v104 = NativeSupport.exceptionOccurred();
        // label LABEL_205:
        v186 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_254;
        }
        v101 = NativeSupport.raw(a1, v104, Pl.class);
        // label LABEL_207:
        if (v101 == 0) {
            // goto LABEL_254;
        }
        // label LABEL_209:
        v295.m256i_i64[0] = 0x6F4D7F68D0FE4C68;
        v295.m256i_i64[1] = v24;
        if (((int)(NativeSupport.raw(27819, v293))) == 0) {
            v203 = Object.lookup();
            return null;
            v205 = new Class[3];
            v205[0] = MethodHandles.Lookup.class;
            v205[1] = String.class;
            v205[2] = MethodType.class;
            v212 = MethodType.methodType();
            return null;
            v203.findStatic();
            return null;
            v217 = new Class[3];
            v217[0] = Object.class;
            v217[1] = Long.TYPE;
            v217[2] = Long.TYPE;
            v226 = MethodType.methodType();
            v228 = new Object[3];
            v228[0] = v203;
            v228[1] = "X";
            v228[2] = v226;
            v293 = InternalUtil.invokeMethodHandle();
            v293 = InternalUtil.spreadOf();
            v234 = NewGlobalRef(v293);
            v293 = sub_46EF4360ED20(a1, 27819, v234);
        }
        v188 = new Object[3];
        v188[0] = v104;
        v193 = Long.valueOf();
        v188[1] = v193;
        v194 = Long.valueOf();
        v188[2] = v194;
        v198 = InternalUtil.invokeSpread();
        if (v198 != 0) {
            v199 = env;
            // label LABEL_255:
            NativeSupport.raw(a1);
            return null;
        }
        // goto LABEL_221;
    }

    // native EA: 0x46ef3d388cd0  (([Ljava/lang/Object;)F)
    // lift confidence: low
    private float Z(Object[] arg0) {
            byte v8;
            byte v14;
            int v16;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            int v34;
            long v37;
            long v38;
            long v44;
            long v45;
            long v49;
            long v56;
            long v60;
            long v68;
            long v70;
            long v73;
            long v79;
            long v85;
            long v91;
            long v94;
            long v96;
            long v102;
            long v108;
            long v112;
            long v119;
            long v123;
            long v130;
            long v134;
            long v137;
            long v138;
            long v141;
            long v143;
            long v148;
            long v149;
            long v153;
            long v154;
            long v158;
            long v160;
            long v167;
            long v172;
            long v181;
            long v183;
            long v189;
            long v191;
            long v193;
            long v196;
            long v199;
            long v201;
            long v208;
            long v214;
            long v218;
            long v220;
            long v226;
            long v233;
            long v234;
            long v236;

        if (arg0 == 0) {
            // goto LABEL_162;
        }
        if (arg0.length <= 0) {
            // goto LABEL_69;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_70:
            // goto LABEL_163;
        }
        if (arg0[0] == 0) {
            // goto LABEL_162;
        }
        if (arg0 == 0) {
            // goto LABEL_162;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // label LABEL_69:
            // goto LABEL_163;
        }
        v14 = arg0[1] instanceof Integer;
        if (v14 == 0) {
            // goto LABEL_70;
        }
        if (arg0[1] == 0) {
            // goto LABEL_162;
        }
        v16 = arg0[1].intValue();
        v20 = nn.d ^ (*(arg0 + 1));
        if (((int)(NativeSupport.raw(27820, v234))) == 0) {
            v68 = Object.lookup();
            return 0.0f;
            v70 = new Class[3];
            v73 = env;
            NativeSupport.raw(a1, v70, 0, MethodHandles.Lookup.class);
            v70[1] = String.class;
            v70[2] = MethodType.class;
            v79 = MethodType.methodType();
            v68.findStatic();
            v85 = new Class[2];
            v91 = GetStaticObjectField(Long.class);
            v85[0] = v91;
            v85[1] = Long.TYPE;
            v94 = MethodType.methodType();
            v96 = new Object[3];
            v96[0] = v68;
            v96[1] = "X";
            v96[2] = v94;
            v234 = InternalUtil.invokeMethodHandle();
            v234 = InternalUtil.spreadOf();
            v102 = NewGlobalRef(v234);
            v234 = sub_46EF4360ED20(a1, 27820, v102);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v32 = InternalUtil.invokeSpread();
        v34 = (int)(v32.booleanValue());
        if (v34 == 0) {
            // label LABEL_55:
            return 0.0f;
            v56 = Integer.valueOf(v16);
            if (v16 != 0) {
                v16[0] = /*value unresolved*/ null;
                v60 = Long.valueOf(v16);
                v16[0] = /*value unresolved*/ null;
                return 0.0f;
            }
            // goto LABEL_162;
        }
        if (v16 == 2) {
            return 0.0f;
            v108 = Integer.valueOf(2);
            if (2 == 0) {
                // goto LABEL_162;
            }
            2[0] = /*value unresolved*/ null;
            v112 = Long.valueOf(v20 ^ 0x183D2C0A0F59);
        // [invalid target] v20 ^ 0x183D2C0A0F59[0] = /*value unresolved*/ null;
            if (self == 0) {
                // goto LABEL_162;
            }
        // [invalid target] self.k(v20 ^ 0x183D2C0A0F59) = (self.k(v20 ^ 0x183D2C0A0F59)) + 10.0;
            // label LABEL_130:
            return 0.0f;
            v233 = 1;
            v130 = Integer.valueOf(3);
            if (3 != 0) {
                3[0] = /*value unresolved*/ null;
                v134 = Long.valueOf(v20 ^ 0x183D2C0A0F59);
        // [invalid target] v20 ^ 0x183D2C0A0F59[0] = /*value unresolved*/ null;
                return 0.0f;
            }
            // goto LABEL_162;
        }
        if (v16 != 1) {
            return 0.0f;
            v119 = Integer.valueOf(0);
            if (0 == 0) {
                // goto LABEL_162;
            }
            0[0] = /*value unresolved*/ null;
            v123 = Long.valueOf(v20 ^ 0x183D2C0A0F59);
        // [invalid target] v20 ^ 0x183D2C0A0F59[0] = /*value unresolved*/ null;
        // [invalid target] if ((self.k(v20 ^ 0x183D2C0A0F59)) == 0) {
                // goto LABEL_162;
            }
        // [invalid target] self.k(v20 ^ 0x183D2C0A0F59).k(v20 ^ 0x183D2C0A0F59) = (self.k(v20 ^ 0x183D2C0A0F59).k(v20 ^ 0x183D2C0A0F59)) + 10.0;
            // goto LABEL_130;
        }
        if (self == 0) {
            v137 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_226;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_147;
            }
        }
        if (nn.class == 0) {
            // goto LABEL_147;
        }
        if (self.Y == 0) {
            // goto LABEL_147;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_147;
        }
        if (((int)(NativeSupport.raw(27826, v234))) != 0) {
            // goto LABEL_41;
        }
        // label LABEL_147:
        v138 = NativeSupport.exceptionOccurred();
        // goto LABEL_148;
        v37 = env;
        if (Class.class == 0) {
            // goto LABEL_227;
        }
        v193 = NativeSupport.raw(a1, 3, Class.class, 0);
        v37 = env;
        // label LABEL_227:
        v138 = NativeSupport.raw(a1);
        // goto LABEL_148;
        NativeSupport.raw(a1, v193, 2, v196);
        if (methodType == 0) {
            // goto LABEL_147;
        }
        v199 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_147;
        }
        // goto LABEL_147;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_147;
        }
        v201 = env;
        NativeSupport.raw(a1, "c");
        v191.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_147;
        }
        if (Integer.class == 0) {
            // goto LABEL_147;
        }
        v137 = env;
        v236 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v37 = env;
        if (Class.class == 0) {
            // goto LABEL_227;
        }
        v208 = NativeSupport.raw(a1, 3, Class.class, 0);
        v37 = env;
        if (Object.class == 0) {
            // goto LABEL_227;
        }
        NativeSupport.raw(a1, v208, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_147;
        }
        v137 = env;
        v214 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v208[1] = v214;
        v208[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_147;
        }
        v218 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_147;
        }
        v37 = env;
        v220 = NativeSupport.raw(a1, 3, Object.class, 0, v208, v199);
        v220[0] = v191;
        v220[1] = "\u00ec";
        v220[2] = v218;
        v234 = InternalUtil.invokeMethodHandle();
        v234 = InternalUtil.spreadOf();
        v226 = NewGlobalRef(v234);
        v234 = sub_46EF4360ED20(a1, 27826, v226);
        // label LABEL_41:
        v37 = env;
        v38 = NativeSupport.raw(a1, 3, Object.class, 0);
        v38[0] = self.k(v20 ^ 0x183D2C0A0F59).k(v20 ^ 0x183D2C0A0F59).Y;
        v44 = Long.valueOf();
        v38[1] = v44;
        v45 = Long.valueOf();
        v38[2] = v45;
        v49 = InternalUtil.invokeSpread();
        // goto LABEL_55;
        // goto LABEL_147;
        // goto LABEL_227;
        // goto LABEL_147;
        // goto LABEL_227;
        // label LABEL_226:
        v138 = NativeSupport.raw(a1);
        // goto LABEL_148;
        v138 = NativeSupport.raw(a1);
        // label LABEL_148:
        v141 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_167;
        }
        if ((NativeSupport.raw(a1, v138, Pl.class)) == 0) {
            // label LABEL_167:
            v154 = env;
            // goto LABEL_168;
        }
        if (((int)(NativeSupport.raw(27827, v234))) == 0) {
            v158 = Object.lookup();
            return 0.0f;
            v160 = new Class[3];
            v160[0] = MethodHandles.Lookup.class;
            v160[1] = String.class;
            v160[2] = MethodType.class;
            v167 = MethodType.methodType();
            return 0.0f;
            v158.findStatic();
            return 0.0f;
            v172 = new Class[3];
            v172[0] = Object.class;
            v172[1] = Long.TYPE;
            v172[2] = Long.TYPE;
            v181 = MethodType.methodType();
            v183 = new Object[3];
            v183[0] = v158;
            v183[1] = "X";
            v183[2] = v181;
            v234 = InternalUtil.invokeMethodHandle();
            v234 = InternalUtil.spreadOf();
            v189 = NewGlobalRef(v234);
            v234 = sub_46EF4360ED20(a1, 27827, v189);
        }
        v143 = new Object[3];
        v143[0] = v138;
        v148 = Long.valueOf();
        v143[1] = v148;
        v149 = Long.valueOf();
        v143[2] = v149;
        v153 = InternalUtil.invokeSpread();
        if (v153 != 0) {
            v154 = env;
            // label LABEL_168:
            NativeSupport.raw(a1);
            return 0.0f;
        }
        // label LABEL_162:
        // label LABEL_163:
    }

    // native EA: 0x46ef3d38b9f0  (([Ljava/lang/Object;)F)
    // lift confidence: low
    private float k(Object[] arg0) {
            byte v8;
            byte v15;
            long v21;
            long v26;
            long v27;
            long v33;
            long v34;
            long v38;
            int v42;
            long v44;
            long v50;
            long v51;
            long v55;
            int v61;
            long v73;
            long v78;
            long v81;
            long v83;
            long v88;
            long v89;
            long v93;
            long v94;
            long v98;
            long v100;
            long v107;
            long v112;
            long v121;
            long v123;
            long v129;
            long v131;
            long v133;
            long v139;
            long v143;
            long v149;
            long v154;
            long v158;
            long v160;
            long v166;
            long v169;
            long v171;
            long v178;
            long v186;
            long v192;
            long v196;
            long v198;
            long v204;
            long v210;
            long v211;
            long v212;
            long v213;
            long v214;
            long v215;

        v211.m256i_i64[0] = arg0;
        v211.m256i_i32[2] = 0;
        if (arg0 == 0) {
            // goto LABEL_104;
        }
        if (arg0.length <= 0) {
            // goto LABEL_80;
        }
        v211.m256i_i64[0] = arg0[0];
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_81:
            // goto LABEL_105;
        }
        if (v211.m256i_i64[0] == 0) {
            // goto LABEL_104;
        }
        v211.m256i_i64[0] = v211.m256i_i64[0].longValue();
        v211.m256i_i64[0] = arg0;
        v211.m256i_i32[2] = 1;
        if (arg0 == 0) {
            // goto LABEL_104;
        }
        if ((v211.m256i_i32[2] >= arg0.length) || (v211.m256i_i32[2] < 0)) {
            // label LABEL_80:
            // goto LABEL_105;
        }
        v211.m256i_i64[0] = arg0[length];
        v15 = v211.m256i_i64[0] instanceof Integer;
        if (v15 == 0) {
            // goto LABEL_81;
        }
        if (v211.m256i_i64[0] == 0) {
            // label LABEL_104:
            // label LABEL_105:
            return 0.0f;
        }
        v211.m256i_i32[0] = v211.m256i_i64[0].intValue();
        v21 = nn.d ^ v211.m256i_i64[0];
        v211.m256i_i64[1] = 0x7E169A0422B2;
        v211.m256i_i64[0] = v21 ^ 0x7E169A0422B2;
        if (self == 0) {
            v73 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_201;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
        }
        if (nn.class == 0) {
            // goto LABEL_89;
        }
        if (self.R == 0) {
            // goto LABEL_89;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        v211.m256i_i32[0] = v211.m256i_i32[0];
        if (self.R == 0) {
            // goto LABEL_85;
        }
        if ((v211.m256i_i32[0] >= self.R.length) || (v211.m256i_i32[0] < 0)) {
            // goto LABEL_86;
        }
        v211.m256i_i64[0] = 0xED8571B8C93A995D;
        v211.m256i_i64[1] = v21;
        if (((int)(NativeSupport.raw(27823, v213))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_89;
            }
            if (lookup == 0) {
                // goto LABEL_89;
            }
            v131 = Object.lookup();
            // goto LABEL_89;
            v26 = env;
            if (Class.class == 0) {
                // goto LABEL_202;
            }
            v133 = NativeSupport.raw(a1, 3, Class.class, 0);
            v26 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_202;
            }
            NativeSupport.raw(a1, v133, 0, MethodHandles.Lookup.class);
            v26 = env;
            if (String.class == 0) {
                // goto LABEL_202;
            }
            NativeSupport.raw(a1, v133, 1, String.class);
            v26 = env;
            if (MethodType.class == 0) {
                // goto LABEL_202;
            }
            NativeSupport.raw(a1, v133, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_89;
            }
            v139 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            if (nn.class == 0) {
                // goto LABEL_89;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_89;
            }
            v143 = env;
            if (self.findStatic == 0) {
                // goto LABEL_203;
            }
            NativeSupport.raw(a1, "c");
            v131.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            if (Boolean.class == 0) {
                // goto LABEL_89;
            }
            v73 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_201;
            }
            v215 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v26 = env;
            if (Class.class == 0) {
                // goto LABEL_202;
            }
            v149 = NativeSupport.raw(a1, 3, Class.class, 0);
            v26 = env;
            if (Object.class == 0) {
                // goto LABEL_202;
            }
            NativeSupport.raw(a1, v149, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_89;
            }
            v73 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_201;
            }
            v154 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v149[1] = v154;
            v149[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_89;
            }
            v158 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            v26 = env;
            if (Object.class == 0) {
                // goto LABEL_202;
            }
            v160 = NativeSupport.raw(a1, 3, Object.class, 0, v149, v139);
            v160[0] = v131;
            v160[1] = "\u00ec";
            v160[2] = v158;
            if (InternalUtil.class == 0) {
                // goto LABEL_89;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_89;
            }
            v213 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_89;
            }
            v213 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            v166 = NewGlobalRef(v213);
            v213 = sub_46EF4360ED20(a1, 27823, v166);
        }
        v26 = env;
        if (Object.class == 0) {
            // goto LABEL_202;
        }
        v27 = NativeSupport.raw(a1, 3, Object.class, 0);
        v27[0] = self.R[0];
        if (Long.class == 0) {
            // goto LABEL_89;
        }
        if (Long.class == 0) {
            // goto LABEL_89;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_89;
        }
        v33 = Long.valueOf();
        v27[1] = v33;
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        v34 = Long.valueOf();
        v27[2] = v34;
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_89;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_89;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_89;
        }
        v38 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if (Boolean.class == 0) {
            // goto LABEL_89;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_89;
        }
        v210 = (int)(v38.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if (((int)v210) == 0) {
            return 0.0f;
        }
        v210 = 1108344832;
        v211.m256i_i64[0] = self;
        if (self == 0) {
            v73 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_201;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
        }
        if (nn.class == 0) {
            // goto LABEL_89;
        }
        if (self.J == 0) {
            // goto LABEL_89;
        }
        v211.m256i_i64[0] = v211.m256i_i64[0].J;
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        v211.m256i_i32[2] = v211.m256i_i32[0];
        if (v211.m256i_i64[0] == 0) {
            // goto LABEL_85;
        }
        v42 = v211.m256i_i64[0].length;
        if ((v211.m256i_i32[2] >= v42) || (v211.m256i_i32[2] < 0)) {
            // label LABEL_86:
            // label LABEL_87:
            v73 = env;
            NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
            // goto LABEL_89;
            // goto LABEL_201;
        }
        v211.m256i_i64[0] = v211.m256i_i64[0][0];
        v211.m256i_i64[1] = 0xED815A852BD9103C;
        v211.m256i_i64[2] = v21;
        if (((int)(NativeSupport.raw(27825, v213))) != 0) {
            // label LABEL_51:
            v26 = env;
            if (Object.class == 0) {
                // goto LABEL_202;
            }
            v44 = NativeSupport.raw(a1, 3, Object.class, 0);
            v44[0] = v211.m256i_i64[0];
            if (Long.class == 0) {
                // goto LABEL_89;
            }
            if (Long.class == 0) {
                // goto LABEL_89;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_89;
            }
            v50 = Long.valueOf();
            v44[1] = v50;
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            v51 = Long.valueOf();
            v44[2] = v51;
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_89;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_89;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_89;
            }
            v55 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            if (Integer.class == 0) {
                // goto LABEL_89;
            }
            if (self.intValue == 0) {
                // goto LABEL_89;
            }
            v211.m256i_i32[0] = v55.intValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            v211.m256i_i64[1] = v21 ^ 0x7E169A0422B2;
            *(v211.m256i_u64[1]) = *v211.m256i_i8;
            v211.m256i_i64[0] = v211.m256i_i64[2];
            v211.m256i_i32[4] = 2;
            if (Object.class == 0) {
                // goto LABEL_89;
            }
            v211.m256i_i64[2] = new Object[v211.m256i_u32[4]];
            if (v211.m256i_i64[2] == 0) {
                // goto LABEL_89;
            }
            v211.m256i_i64[1] = v211.m256i_i64[2];
            v211.m256i_i64[3] = v211.m256i_i64[1];
            v26 = env;
            if (Integer.valueOf == 0) {
                // goto LABEL_202;
            }
            v211.m256i_i64[3] = NativeSupport.raw(a1, Integer.class, Integer.valueOf, v211.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            v212 = 1;
            v61 = *(v211.m256i_u64[2]);
            v211.m256i_i64[3] = v212;
            v212 = *((v61) + 1);
            if (v211.m256i_i64[2] != 0) {
                v61[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_89;
                }
                *(v211.m256i_u64[1]) = *v211.m256i_i8;
                v211.m256i_i64[0] = v211.m256i_i64[2];
                *(v211.m256i_u64[2]) = *(v211.m256i_u64[1]);
                v211.m256i_i64[1] = v211.m256i_i64[3];
                if (Long.class == 0) {
                    // goto LABEL_89;
                }
                if (Long.class == 0) {
                    // goto LABEL_89;
                }
                v26 = env;
                v211.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v211.m256i_u64[2]);
                v211.m256i_i32[6] = 0;
                v211.m256i_i64[2] = v211.m256i_i64[3];
                v211.m256i_i64[3] = v211.m256i_i64[2];
                v211.m256i_i64[1][0] = /*value unresolved*/ null;
                v26 = env;
                v211.m256i_i32[0] = float(a1, nn.class, nn.n, v211);
                return 0.0f;
                // goto LABEL_89;
                // goto LABEL_202;
                // label LABEL_89:
                v78 = NativeSupport.exceptionOccurred();
                // goto LABEL_90;
                // label LABEL_202:
                v78 = NativeSupport.raw(a1);
                // goto LABEL_90;
            }
            // label LABEL_85:
            // goto LABEL_87;
        }
        if (Object.class == 0) {
            // goto LABEL_89;
        }
        if (lookup == 0) {
            // goto LABEL_89;
        }
        v169 = Object.lookup();
        // goto LABEL_89;
        v26 = env;
        if (Class.class == 0) {
            // goto LABEL_202;
        }
        v171 = NativeSupport.raw(a1, 3, Class.class, 0);
        v26 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_202;
        }
        NativeSupport.raw(a1, v171, 0, MethodHandles.Lookup.class);
        v26 = env;
        if (String.class == 0) {
            // goto LABEL_202;
        }
        NativeSupport.raw(a1, v171, 1, String.class);
        v26 = env;
        if (MethodType.class == 0) {
            // goto LABEL_202;
        }
        NativeSupport.raw(a1, v171, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_89;
        }
        v178 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        // goto LABEL_89;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_89;
        }
        v143 = env;
        NativeSupport.raw(a1, "c");
        v169.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if (Integer.class == 0) {
            // goto LABEL_89;
        }
        v73 = env;
        v214 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v26 = env;
        if (Class.class == 0) {
            // goto LABEL_202;
        }
        v186 = NativeSupport.raw(a1, 3, Class.class, 0);
        v26 = env;
        if (Object.class == 0) {
            // goto LABEL_202;
        }
        NativeSupport.raw(a1, v186, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_89;
        }
        v73 = env;
        v192 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v186[1] = v192;
        v186[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_89;
        }
        v196 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        v26 = env;
        if (Object.class == 0) {
            // goto LABEL_202;
        }
        v198 = NativeSupport.raw(a1, 3, Object.class, 0, v186, v178);
        v198[0] = v169;
        v198[1] = "\u00ec";
        v198[2] = v196;
        if (InternalUtil.class == 0) {
            // goto LABEL_89;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_89;
        }
        v213 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_89;
        }
        v213 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        v204 = NewGlobalRef(v213);
        v213 = sub_46EF4360ED20(a1, 27825, v204);
        // goto LABEL_51;
        // label LABEL_201:
        v78 = NativeSupport.raw(a1);
        // goto LABEL_90;
        // label LABEL_203:
        v78 = NativeSupport.raw(a1);
        // label LABEL_90:
        v81 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_109;
        }
        if ((NativeSupport.raw(a1, v78, Pl.class)) == 0) {
            // label LABEL_109:
            v94 = env;
            // goto LABEL_110;
        }
        v211.m256i_i64[0] = 0xED801D3D5C94CEA5;
        v211.m256i_i64[1] = v21;
        if (((int)(NativeSupport.raw(27828, v213))) == 0) {
            v98 = Object.lookup();
            return 0.0f;
            v100 = new Class[3];
            v100[0] = MethodHandles.Lookup.class;
            v100[1] = String.class;
            v100[2] = MethodType.class;
            v107 = MethodType.methodType();
            return 0.0f;
            v98.findStatic();
            return 0.0f;
            v112 = new Class[3];
            v112[0] = Object.class;
            v112[1] = Long.TYPE;
            v112[2] = Long.TYPE;
            v121 = MethodType.methodType();
            v123 = new Object[3];
            v123[0] = v98;
            v123[1] = "X";
            v123[2] = v121;
            v213 = InternalUtil.invokeMethodHandle();
            v213 = InternalUtil.spreadOf();
            v129 = NewGlobalRef(v213);
            v213 = sub_46EF4360ED20(a1, 27828, v129);
        }
        v83 = new Object[3];
        v83[0] = v78;
        v88 = Long.valueOf();
        v83[1] = v88;
        v89 = Long.valueOf();
        v83[2] = v89;
        v93 = InternalUtil.invokeSpread();
        if (v93 != 0) {
            v94 = env;
            // label LABEL_110:
            NativeSupport.raw(a1);
            return 0.0f;
        }
        // goto LABEL_104;
    }

    // native EA: 0x46ef3d38e090  (([Ljava/lang/Object;)F)
    // lift confidence: low
    private static float n(Object[] arg0) {
            byte v7;
            byte v15;
            long v21;
            long v26;
            long v27;
            long v31;
            long v35;
            long v37;
            long v40;
            long v46;
            long v52;
            long v58;
            long v61;
            long v63;
            long v69;
            long v73;

        if (arg0 == 0) {
            // goto LABEL_32;
        }
        if (arg0.length <= 0) {
            // label LABEL_10:
            // goto LABEL_33;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_36;
        }
        if (arg0[0] == 0) {
            // goto LABEL_32;
        }
        arg0[0].longValue();
        if (arg0.length <= 1) {
            // goto LABEL_10;
        }
        v15 = arg0[1] instanceof Integer;
        if (v15 == 0) {
            // label LABEL_36:
            // label LABEL_33:
            return 0.0f;
        }
        if (arg0[1] == 0) {
            // label LABEL_32:
            // goto LABEL_33;
        }
        arg0[1].intValue();
        if (((int)(NativeSupport.raw(27829, v73))) == 0) {
            v35 = Object.lookup();
            return 0.0f;
            v37 = new Class[3];
            v40 = env;
            NativeSupport.raw(a1, v37, 0, MethodHandles.Lookup.class);
            v37[1] = String.class;
            v37[2] = MethodType.class;
            v46 = MethodType.methodType();
            v35.findStatic();
            v52 = new Class[2];
            v58 = GetStaticObjectField(Long.class);
            v52[0] = v58;
            v52[1] = Long.TYPE;
            v61 = MethodType.methodType();
            v63 = new Object[3];
            v63[0] = v35;
            v63[1] = "X";
            v63[2] = v61;
            v73 = InternalUtil.invokeMethodHandle();
            v73 = InternalUtil.spreadOf();
            v69 = NewGlobalRef(v73);
            v73 = sub_46EF4360ED20(a1, 27829, v69);
        }
        v21 = new Object[2];
        v26 = Long.valueOf();
        v21[0] = v26;
        v27 = Long.valueOf();
        v21[1] = v27;
        v31 = InternalUtil.invokeSpread();
        v31.booleanValue();
    }

    // native EA: 0x46ef3d38ecb0  (([Ljava/lang/Object;)La/mY;)
    // lift confidence: low
    private static mY l(Object[] arg0) {
            byte v7;
            long v14;
            long v19;
            long v20;
            long v24;
            byte v26;
            long v28;
            long v33;
            long v34;
            long v38;
            long v41;
            long v43;
            long v44;
            long v47;
            long v49;
            long v55;
            long v56;
            long v60;
            long v61;
            long v68;
            long v70;
            long v77;
            long v85;
            long v91;
            long v94;
            long v96;
            long v102;
            long v104;
            long v106;
            long v112;
            long v117;
            long v123;
            long v126;
            long v128;
            long v132;
            long v136;
            long v138;
            long v145;
            long v150;
            long v153;
            long v161;
            long v163;
            long v169;
            long v176;
            long v178;

        if (arg0 == 0) {
            // goto LABEL_114;
        }
        if (arg0.length <= 0) {
            // goto LABEL_115;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_115;
        }
        if (arg0[0] == 0) {
            // label LABEL_114:
            // label LABEL_115:
            return null;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(27830, v176))) == 0) {
            v68 = Object.lookup();
            return null;
            v70 = new Class[3];
            v70[0] = MethodHandles.Lookup.class;
            v70[1] = String.class;
            v70[2] = MethodType.class;
            v77 = MethodType.methodType();
            v68.findStatic();
            v85 = new Class[2];
            v91 = GetStaticObjectField(Long.class);
            v85[0] = v91;
            v85[1] = Long.TYPE;
            v94 = MethodType.methodType();
            v96 = new Object[3];
            v96[0] = v68;
            v96[1] = "X";
            v96[2] = v94;
            v176 = InternalUtil.invokeMethodHandle();
            v176 = InternalUtil.spreadOf();
            v102 = NewGlobalRef(v176);
            v176 = sub_46EF4360ED20(a1, 27830, v102);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v26 = v24.booleanValue();
        if (((int)(NativeSupport.raw(27832, v176))) == 0) {
            v104 = Object.lookup();
            return null;
            v106 = new Class[3];
            v106[0] = MethodHandles.Lookup.class;
            v106[1] = String.class;
            v106[2] = MethodType.class;
            v112 = MethodType.methodType();
            return null;
            v178 = v104.findStatic();
            return null;
            v117 = new Class[2];
            v123 = GetStaticObjectField(Long.class);
            v117[0] = v123;
            v117[1] = Long.TYPE;
            v126 = MethodType.methodType();
            v128 = new Object[3];
            v128[0] = v104;
            v128[1] = "X";
            v128[2] = v126;
            v176 = InternalUtil.invokeMethodHandle();
            v176 = InternalUtil.spreadOf();
            v132 = NewGlobalRef(v176);
            v176 = sub_46EF4360ED20(a1, 27832, v132);
        }
        v28 = new Object[2];
        v33 = Long.valueOf();
        v28[0] = v33;
        v34 = Long.valueOf();
        v28[1] = v34;
        v38 = InternalUtil.invokeSpread();
        if ((v26 == 0) || (v38 != 0)) {
            if (v38 != 0) {
                v38.Q();
                return null;
            }
            // goto LABEL_114;
        }
        // label LABEL_40:
        v44 = NativeSupport.exceptionOccurred();
        // goto LABEL_41;
        v43 = env;
        NativeSupport.raw(a1, v41, BH.F);
        return null;
        // goto LABEL_40;
        v44 = NativeSupport.raw(a1);
        // label LABEL_41:
        v47 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_119;
        }
        if ((NativeSupport.raw(a1, v44, Pl.class)) == 0) {
            // label LABEL_119:
            v61 = env;
            // goto LABEL_120;
        }
        if (((int)(NativeSupport.raw(27835, v176))) == 0) {
            v136 = Object.lookup();
            return null;
            v138 = new Class[3];
            v138[0] = MethodHandles.Lookup.class;
            v138[1] = String.class;
            v138[2] = MethodType.class;
            v145 = MethodType.methodType();
            return null;
            v136.findStatic();
            return null;
            v150 = new Class[3];
            v153 = env;
            NativeSupport.raw(a1, v150, 0, Object.class);
            v150[1] = Long.TYPE;
            v150[2] = Long.TYPE;
            v161 = MethodType.methodType();
            v163 = new Object[3];
            v163[0] = v136;
            v163[1] = "X";
            v163[2] = v161;
            v176 = InternalUtil.invokeMethodHandle();
            v176 = InternalUtil.spreadOf();
            v169 = NewGlobalRef(v176);
            v176 = sub_46EF4360ED20(a1, 27835, v169);
        }
        v49 = new Object[3];
        v49[0] = v44;
        v55 = Long.valueOf();
        v49[1] = v55;
        v56 = Long.valueOf();
        v49[2] = v56;
        v60 = InternalUtil.invokeSpread();
        if (v60 != 0) {
            v61 = env;
            // label LABEL_120:
            NativeSupport.raw(a1, v60);
            return null;
        }
        // goto LABEL_114;
    }

    // native EA: 0x46ef3d3909d0  ((J[ILjava/lang/Boolean;)V)
    // lift confidence: low
    private void lambda$cancel$0(long arg0, int[] arg1, Boolean arg2) {
            long v12;
            long v15;
            long v19;
            long v23;
            long v27;
            long v29;
            long v33;
            long v37;
            long v41;
            long v47;
            long v51;
            int v55;
            long v61;
            long v63;
            long v70;
            long v75;
            long v85;
            long v87;
            long v93;
            long v95;
            long v97;
            long v104;
            long v109;
            long v114;
            long v120;
            long v122;
            long v126;
            long v133;
            long v136;
            long v137;

        v12 = nn.d ^ arg0;
        if (arg2 == 0) {
            // goto LABEL_54;
        }
        if (((int)(NativeSupport.raw(27836, v133))) == 0) {
            v61 = Object.lookup();
            return;
            v63 = new Class[3];
            v63[0] = MethodHandles.Lookup.class;
            v63[1] = String.class;
            v63[2] = MethodType.class;
            v70 = MethodType.methodType();
            v137 = v61.findStatic();
            return;
            v75 = new Class[2];
            v75[0] = Integer.TYPE;
            v75[1] = Long.TYPE;
            v85 = MethodType.methodType();
            v87 = new Object[3];
            v87[0] = v61;
            v87[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v87[2] = v85;
            v133 = InternalUtil.invokeMethodHandle();
            v133 = InternalUtil.spreadOf();
            v93 = NewGlobalRef(v133);
            v133 = sub_46EF4360ED20(a1, 27836, v93);
        }
        v15 = new Object[2];
        v19 = Integer.valueOf();
        v15[0] = v19;
        v23 = Long.valueOf();
        v15[1] = v23;
        v27 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(27837, v133))) == 0) {
            v95 = Object.lookup();
            return;
            v97 = new Class[3];
            v97[0] = MethodHandles.Lookup.class;
            v97[1] = String.class;
            v97[2] = MethodType.class;
            v104 = MethodType.methodType();
            return;
            v137 = v95.findStatic();
            return;
            v109 = new Class[2];
            v114 = env;
            NativeSupport.raw(a1, v109, 0, Integer.TYPE);
            v109[1] = Long.TYPE;
            v120 = MethodType.methodType();
            v122 = new Object[3];
            v122[0] = v95;
            v122[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v122[2] = v120;
            v133 = InternalUtil.invokeMethodHandle();
            v133 = InternalUtil.spreadOf();
            v126 = NewGlobalRef(v133);
            v133 = sub_46EF4360ED20(a1, 27837, v126);
        }
        v29 = new Object[2];
        v33 = Integer.valueOf();
        v29[0] = v33;
        v37 = Long.valueOf();
        v29[1] = v37;
        v41 = InternalUtil.invokeSpread();
        v136 = 4;
        if (v41 == 0) {
            // goto LABEL_54;
        }
        v41[0] = /*value unresolved*/ null;
        if (v27 == 0) {
            // goto LABEL_54;
        }
        v27[0] = /*value unresolved*/ null;
        v47 = (int)(arg2.booleanValue());
        v51 = Boolean.valueOf(v47);
        if (((int)(arg2.booleanValue())) != 0) {
        // [invalid target] (int)(arg2.booleanValue())[0] = /*value unresolved*/ null;
            v55 = (int)(arg2.booleanValue());
            v55[0] = /*value unresolved*/ null;
            arg1[0] = /*value unresolved*/ null;
            self.v(arg1);
            return;
            // goto LABEL_54;
            return;
        }
        // label LABEL_54:
    }

    // native EA: 0x46ef3d392130  ((IC[ICLjava/lang/Boolean;)V)
    // lift confidence: low
    private void lambda$decline$0(int arg0, char arg1, int[] arg2, char arg3, Boolean arg4) {
            long v12;
            long v15;
            long v19;
            long v23;
            long v27;
            long v29;
            long v33;
            long v37;
            long v41;
            long v47;
            long v51;
            int v55;
            long v61;
            long v63;
            long v70;
            long v75;
            long v85;
            long v87;
            long v93;
            long v95;
            long v97;
            long v104;
            long v109;
            long v114;
            long v120;
            long v122;
            long v126;
            long v133;
            long v134;
            long v136;
            long v137;

        v134 = (arg3 | (((long)arg0) << 32)) | ((int)(arg1 << 16));
        v12 = v134 ^ nn.d;
        if (arg4 == 0) {
            // goto LABEL_54;
        }
        if (((int)(NativeSupport.raw(27838, v133))) == 0) {
            v61 = Object.lookup();
            return;
            v63 = new Class[3];
            v63[0] = MethodHandles.Lookup.class;
            v63[1] = String.class;
            v63[2] = MethodType.class;
            v70 = MethodType.methodType();
            v137 = v61.findStatic();
            return;
            v75 = new Class[2];
            v75[0] = Integer.TYPE;
            v75[1] = Long.TYPE;
            v85 = MethodType.methodType();
            v87 = new Object[3];
            v87[0] = v61;
            v87[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v87[2] = v85;
            v133 = InternalUtil.invokeMethodHandle();
            v133 = InternalUtil.spreadOf();
            v93 = NewGlobalRef(v133);
            v133 = sub_46EF4360ED20(a1, 27838, v93);
        }
        v15 = new Object[2];
        v19 = Integer.valueOf();
        v15[0] = v19;
        v23 = Long.valueOf();
        v15[1] = v23;
        v27 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(27839, v133))) == 0) {
            v95 = Object.lookup();
            return;
            v97 = new Class[3];
            v97[0] = MethodHandles.Lookup.class;
            v97[1] = String.class;
            v97[2] = MethodType.class;
            v104 = MethodType.methodType();
            return;
            v137 = v95.findStatic();
            return;
            v109 = new Class[2];
            v114 = env;
            NativeSupport.raw(a1, v109, 0, Integer.TYPE);
            v109[1] = Long.TYPE;
            v120 = MethodType.methodType();
            v122 = new Object[3];
            v122[0] = v95;
            v122[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v122[2] = v120;
            v133 = InternalUtil.invokeMethodHandle();
            v133 = InternalUtil.spreadOf();
            v126 = NewGlobalRef(v133);
            v133 = sub_46EF4360ED20(a1, 27839, v126);
        }
        v29 = new Object[2];
        v33 = Integer.valueOf();
        v29[0] = v33;
        v37 = Long.valueOf();
        v29[1] = v37;
        v41 = InternalUtil.invokeSpread();
        v136 = 4;
        if (v41 == 0) {
            // goto LABEL_54;
        }
        v41[0] = /*value unresolved*/ null;
        if (v27 == 0) {
            // goto LABEL_54;
        }
        v27[0] = /*value unresolved*/ null;
        v47 = (int)(arg4.booleanValue());
        v51 = Boolean.valueOf(v47);
        if (((int)(arg4.booleanValue())) != 0) {
        // [invalid target] (int)(arg4.booleanValue())[0] = /*value unresolved*/ null;
            v55 = (int)(arg4.booleanValue());
            v55[0] = /*value unresolved*/ null;
            arg2[0] = /*value unresolved*/ null;
            self.v(arg2);
            return;
            // goto LABEL_54;
            return;
        }
        // label LABEL_54:
    }

    // native EA: 0x46ef3d3938d0  (([IJLjava/lang/Boolean;)V)
    // lift confidence: low
    private void lambda$accept$0(int[] arg0, long arg1, Boolean arg2) {
            long v12;
            long v15;
            long v19;
            long v23;
            long v27;
            long v29;
            long v33;
            long v37;
            long v41;
            long v47;
            long v51;
            int v55;
            long v61;
            long v63;
            long v70;
            long v75;
            long v85;
            long v87;
            long v93;
            long v95;
            long v97;
            long v104;
            long v109;
            long v114;
            long v120;
            long v122;
            long v126;
            long v133;
            long v136;
            long v137;

        v12 = nn.d ^ arg1;
        if (arg2 == 0) {
            // goto LABEL_54;
        }
        if (((int)(NativeSupport.raw(27840, v133))) == 0) {
            v61 = Object.lookup();
            return;
            v63 = new Class[3];
            v63[0] = MethodHandles.Lookup.class;
            v63[1] = String.class;
            v63[2] = MethodType.class;
            v70 = MethodType.methodType();
            v137 = v61.findStatic();
            return;
            v75 = new Class[2];
            v75[0] = Integer.TYPE;
            v75[1] = Long.TYPE;
            v85 = MethodType.methodType();
            v87 = new Object[3];
            v87[0] = v61;
            v87[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v87[2] = v85;
            v133 = InternalUtil.invokeMethodHandle();
            v133 = InternalUtil.spreadOf();
            v93 = NewGlobalRef(v133);
            v133 = sub_46EF4360ED20(a1, 27840, v93);
        }
        v15 = new Object[2];
        v19 = Integer.valueOf();
        v15[0] = v19;
        v23 = Long.valueOf();
        v15[1] = v23;
        v27 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(27931, v133))) == 0) {
            v95 = Object.lookup();
            return;
            v97 = new Class[3];
            v97[0] = MethodHandles.Lookup.class;
            v97[1] = String.class;
            v97[2] = MethodType.class;
            v104 = MethodType.methodType();
            return;
            v137 = v95.findStatic();
            return;
            v109 = new Class[2];
            v114 = env;
            NativeSupport.raw(a1, v109, 0, Integer.TYPE);
            v109[1] = Long.TYPE;
            v120 = MethodType.methodType();
            v122 = new Object[3];
            v122[0] = v95;
            v122[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v122[2] = v120;
            v133 = InternalUtil.invokeMethodHandle();
            v133 = InternalUtil.spreadOf();
            v126 = NewGlobalRef(v133);
            v133 = sub_46EF4360ED20(a1, 27931, v126);
        }
        v29 = new Object[2];
        v33 = Integer.valueOf();
        v29[0] = v33;
        v37 = Long.valueOf();
        v29[1] = v37;
        v41 = InternalUtil.invokeSpread();
        v136 = 4;
        if (v41 == 0) {
            // goto LABEL_54;
        }
        v41[0] = /*value unresolved*/ null;
        if (v27 == 0) {
            // goto LABEL_54;
        }
        v27[0] = /*value unresolved*/ null;
        v47 = (int)(arg2.booleanValue());
        v51 = Boolean.valueOf(v47);
        if (((int)(arg2.booleanValue())) != 0) {
        // [invalid target] (int)(arg2.booleanValue())[0] = /*value unresolved*/ null;
            v55 = (int)(arg2.booleanValue());
            v55[0] = /*value unresolved*/ null;
            arg0[0] = /*value unresolved*/ null;
            self.v(arg0);
            return;
            // goto LABEL_54;
            return;
        }
        // label LABEL_54:
    }

    // native EA: 0x46ef3d395030  (([IJLjava/lang/Boolean;)V)
    // lift confidence: low
    private void lambda$remove$1(int[] arg0, long arg1, Boolean arg2) {
            long v15;
            long v18;
            int v22;
            long v30;

        if (arg2 == 0) {
            // goto LABEL_25;
        }
        return;
        v15 = (int)(arg2.booleanValue());
        v30 = 2;
        v18 = Boolean.valueOf(v15);
        if (((int)(arg2.booleanValue())) == 0) {
            // goto LABEL_25;
        }
        // [invalid target] (int)(arg2.booleanValue())[0] = /*value unresolved*/ null;
        v22 = (int)(arg2.booleanValue());
        v22[0] = /*value unresolved*/ null;
        arg0[0] = /*value unresolved*/ null;
        self.D(arg0);
        return;
        // goto LABEL_25;
    }

    // native EA: 0x46ef3d395500  ((J[ILjava/lang/Boolean;)V)
    // lift confidence: low
    private void lambda$remove$0(long arg0, int[] arg1, Boolean arg2) {
            long v15;
            long v18;
            int v22;
            long v30;

        if (arg2 == 0) {
            // goto LABEL_25;
        }
        return;
        v15 = (int)(arg2.booleanValue());
        v30 = 2;
        v18 = Boolean.valueOf(v15);
        if (((int)(arg2.booleanValue())) == 0) {
            // goto LABEL_25;
        }
        // [invalid target] (int)(arg2.booleanValue())[0] = /*value unresolved*/ null;
        v22 = (int)(arg2.booleanValue());
        v22[0] = /*value unresolved*/ null;
        arg1[0] = /*value unresolved*/ null;
        self.D(arg1);
        return;
        // goto LABEL_25;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3d3959d0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3d3959e0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3d396170  ((IJ)Ljava/lang/String;)
    // lift confidence: low
    private static String a(int arg0, long arg1) {
            int v6;
            long v9;
            long v22;
            long v25;
            long v29;
            long v30;
            long v36;
            long v41;
            long v47;
            int v50;
            long v51;
            long v56;
            long v58;
            int v59;
            long v71;
            long v73;
            long v76;
            long v77;
            long v84;
            long v87;
            byte v98;
            long v106;
            long v108;
            long v110;
            long v112;
            long v129;
            long v130;
            long v131;
            long v132;
            long v133;
            long v136;
            long v139;
            long v140;
            long v141;
            long v142;
            Object[] v156 = new Object[2];
            Object[] v158 = new Object[13];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x7B21;
        v129 = v6;
        if (UUID.class == 0) {
            // goto LABEL_186;
        }
        v9 = new UUID();
        if (v9 == 0) {
            // goto LABEL_186;
        }
        if (self. >= init>) {
            // goto LABEL_186;
        }
        if (v9 == 0) {
            // goto LABEL_183;
        }
        super.<init>(v6);
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (nn.class == 0) {
            // goto LABEL_186;
        }
        if (nn.ab == 0) {
            // goto LABEL_186;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (Map.class == 0) {
            // goto LABEL_186;
        }
        if (self.get == 0) {
            // goto LABEL_186;
        }
        if (nn.ab == 0) {
            // goto LABEL_183;
        }
        v129 = nn.ab.get(v9);
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (v129 != 0) {
            // label LABEL_15:
            if (String.class == 0) {
                // goto LABEL_186;
            }
            if ((v129 instanceof String) != 0) {
                if (0 != 0) {
                    PopLocalFrame(v129);
                }
                return null;
            }
            // label LABEL_189:
            // label LABEL_190:
            // goto LABEL_184;
        }
        if (Thread.class == 0) {
            // goto LABEL_23;
        }
        if (Thread.class == 0) {
            // goto LABEL_23;
        }
        if (Thread.currentThread == 0) {
            // goto LABEL_23;
        }
        v129 = Thread.currentThread();
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (self.threadId == 0) {
            // goto LABEL_23;
        }
        if (v129 == 0) {
            // goto LABEL_106;
        }
        v129 = v129.threadId();
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (Long.class == 0) {
            // goto LABEL_23;
        }
        if (Long.class == 0) {
            // goto LABEL_23;
        }
        v36 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_110;
        }
        v129 = NativeSupport.raw(a1, Long.class, Long.valueOf, v129);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (nn.class == 0) {
            // goto LABEL_23;
        }
        if (nn.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (nn.bb == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, nn.class, nn.bb);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (Map.class == 0) {
            // goto LABEL_23;
        }
        if (self.get == 0) {
            // goto LABEL_23;
        }
        if (v129 == 0) {
            // goto LABEL_106;
        }
        v129 = v129.get(v129);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (Object[].class == 0) {
            // goto LABEL_23;
        }
        if ((v129 instanceof Object[]) == 0) {
            // goto LABEL_107;
        }
        if (v129 != 0) {
            // goto LABEL_55;
        }
        v129 = 3;
        if (Object.class == 0) {
            // goto LABEL_23;
        }
        v129 = new Object[(int)v129];
        if (v129 == 0) {
            // goto LABEL_23;
        }
        v130 = 0;
        if (((int)(NativeSupport.raw(27841, v142))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v136 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_23;
            }
            if (self.intern == 0) {
                // goto LABEL_23;
            }
            v142 = v136.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            v84 = NewGlobalRef(v142);
            v71 = sub_46EF4360ED20(a1, 27841, v84);
        }
        if (Cipher.class == 0) {
            // goto LABEL_23;
        }
        if (Cipher.class == 0) {
            // goto LABEL_23;
        }
        v36 = env;
        if (Cipher.getInstance == 0) {
            // goto LABEL_110;
        }
        v131 = NativeSupport.raw(a1, Cipher.class, Cipher.getInstance, v71);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (v129 == 0) {
            // goto LABEL_106;
        }
        v129[(int)v130] = v131;
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        v130 = 1;
        if (((int)(NativeSupport.raw(27842, v141))) != 0) {
        } else {
            __rdtsc();
            v136 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_23;
            }
            if (self.intern == 0) {
                // goto LABEL_23;
            }
            v141 = v136.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            v108 = NewGlobalRef(v141);
            v73 = sub_46EF4360ED20(a1, 27842, v108);
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_23;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_23;
        }
        v36 = env;
        if (SecretKeyFactory.getInstance != 0) {
            v131 = NativeSupport.raw(a1, SecretKeyFactory.class, SecretKeyFactory.getInstance, v73);
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            if (v129 == 0) {
                // goto LABEL_106;
            }
            v129[(int)v130] = v131;
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            v130 = 2;
            v76 = env;
            v77 = NativeSupport.raw(a1, IvParameterSpec.class);
            if (v77 == 0) {
                // goto LABEL_23;
            }
            v133 = 8;
            v133 = new byte[8];
            if (v133 == 0) {
                // goto LABEL_23;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_23;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_23;
            }
            if (self. >= init>) {
                // goto LABEL_23;
            }
            if (v77 != 0) {
                super.<init>(v133, IvParameterSpec.class);
                if (NativeSupport.hasException()) {
                    // goto LABEL_23;
                }
                if (v129 != 0) {
                    v129[(int)v130] = v77;
                    v41 = env;
                    v129 = NativeSupport.raw(a1, nn.class, nn.bb);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_23;
                    }
                    if (Map.class == 0) {
                        // goto LABEL_23;
                    }
                    if (self.put == 0) {
                        // goto LABEL_23;
                    }
                    if (v129 != 0) {
                        v129 = v129.put(v129);
                        // label LABEL_55:
                        v129 = 8;
                        v47 = new byte[8];
                        if (v47 != 0) {
                            v130 = 0;
                            v132 = 56;
                            v131 = (int)(SHIBYTE(arg1));
                            if ((((int)v130) >= v47.length) || (((int)v130) < 0)) {
                                // label LABEL_191:
                                // label LABEL_184:
                                // goto LABEL_186;
                            }
                            NativeSupport.setByteArrayRegion(v47, (int)v130, 1, v131, Map.class, v47);
                            while (1) {
                                v130 = 1;
                                v133 = 8;
                                v132 = 56;
                                v131 = (int)((byte)(((long)(arg1 << 8)) >> 56));
                                if (v47 == 0) {
                                    break;
                                }
                                if ((((int)v130) >= v47.length) || (((int)v130) < 0)) {
                                    // goto LABEL_191;
                                }
                                NativeSupport.setByteArrayRegion(v47, (int)v130, 1, v131);
                                if (0 < 0xFF) {
                                    v59 = 0 + 1;
        }
                                v50 = 1 + 1;
                                v129 = 1 + 1;
                                v130 = 8;
                                v51 = 8 + 8;
                                if (8 == 56) {
                                    if (DESKeySpec.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    v87 = new DESKeySpec();
                                    if (v87 == 0) {
                                        // goto LABEL_186;
                                    }
                                    if (self. >= init>) {
                                        // goto LABEL_186;
                                    }
                                    if (v87 == 0) {
                                        break;
                                    }
                                    super.<init>(v47);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_186;
                                    }
                                    v130 = 1;
                                    if (v129 == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= v129.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v129 = v129[v130];
                                    if (SecretKeyFactory.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    if ((v129 instanceof SecretKeyFactory) == 0) {
                                        // goto LABEL_189;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129 = v129.generateSecret(v87);
                                    v130 = 0;
                                    if ((((int)v130) >= v129.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v129 = v129[v130];
                                    if (Cipher.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    if ((v129 instanceof Cipher) == 0) {
                                        // goto LABEL_189;
                                    }
                                    v130 = 2;
                                    v133 = 2;
                                    if ((((int)v133) >= v129.length) || (((int)v133) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v132 = v129[v133];
                                    if (IvParameterSpec.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    v98 = v132 instanceof IvParameterSpec;
                                    if (v98 == 0) {
                                        // goto LABEL_190;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129.init(v130);
                                    v130 = v6;
                                    if (nn.r == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= nn.r.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(27844, v139))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v110 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_186;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_186;
                                        }
                                        v139 = v110.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_186;
                                        }
                                        v112 = NewGlobalRef(v139);
                                        v106 = sub_46EF4360ED20(a1, 27844, v112);
                                    }
                                    if (nn.r[0] == 0) {
                                        break;
                                    }
                                    v129 = nn.r[0].getBytes(v106);
                                    v130 = 0;
                                    if ((((int)v130) >= v129.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v129 = v129[v130];
                                    if (Cipher.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    if ((v129 instanceof Cipher) == 0) {
                                        // goto LABEL_189;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129 = v129.doFinal(v129);
                                    v129 = nn.a(v129);
                                    if (nn.ab == 0) {
                                        break;
                                    }
                                    v129 = nn.ab.putIfAbsent(v9);
                                    if (v129 == 0) {
                                    }
                                    // goto LABEL_15;
                                    // goto LABEL_186;
                                }
                            }
                            // label LABEL_183:
                            // goto LABEL_184;
                        }
                        // goto LABEL_186;
                        // goto LABEL_23;
                    }
                    // goto LABEL_106;
                    // label LABEL_109:
                    v22 = NativeSupport.raw(a1);
                    // goto LABEL_24;
                    // label LABEL_23:
                    v22 = NativeSupport.exceptionOccurred();
                    // goto LABEL_24;
                }
            }
            // label LABEL_106:
            // label LABEL_107:
            v41 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_23;
            // goto LABEL_109;
            v22 = NativeSupport.raw(a1);
        } else {
            // label LABEL_110:
            v22 = NativeSupport.raw(a1);
        }
        // label LABEL_24:
        v25 = env;
        if (Exception.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_35;
        }
        if ((NativeSupport.raw(a1, v22, Exception.class)) == 0) {
            // label LABEL_35:
            Throw(v22);
            // goto LABEL_186;
        }
        v29 = new RuntimeException();
        if (v29 != 0) {
            if (((int)(NativeSupport.raw(27843, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x6E006E002F0061);
                if (String.class == 0) {
                    // goto LABEL_186;
                }
                if (self.intern == 0) {
                    // goto LABEL_186;
                }
                v140 = v56.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_186;
                }
                v58 = NewGlobalRef(v140);
                v30 = sub_46EF4360ED20(a1, 27843, v58);
            }
            if (v29 != 0) {
                super.<init>(v30);
                Throw(v29);
                // goto LABEL_186;
            }
            // goto LABEL_183;
        }
        // label LABEL_186:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3d397e70  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
    // lift confidence: low
    private static String a(int arg0, long arg1, String arg2, int arg3, long arg4) {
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

    // native EA: 0x46ef3d397f70  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
            byte v10;
            byte v16;
            long v29;
            long v48;
            long v50;
            long v63;
            long v67;
            long v68;
            long v70;

        v68 = 0;
        if (arg3 == 0) {
            // goto LABEL_53;
        }
        if (arg3.length <= 0) {
            // goto LABEL_54;
        }
        v10 = arg3[0] instanceof Integer;
        if (v10 == 0) {
            // label LABEL_55:
            // label LABEL_56:
            return null;
        }
        if (arg3[0] == 0) {
            // label LABEL_53:
            // goto LABEL_56;
        }
        v67 = arg3[0].intValue();
        v68 = 1;
        if ((((int)v68) >= arg3.length) || (((int)v68) < 0)) {
            // label LABEL_54:
            // goto LABEL_56;
        }
        v67 = arg3[v68];
        v16 = v67 instanceof Long;
        if (v16 == 0) {
            // goto LABEL_55;
        }
        if (v67 == 0) {
            // goto LABEL_53;
        }
        v67 = v67.longValue();
        v67 = v67;
        v67 = nn.a(v67);
        v29 = new Class[5];
        v29[0] = Integer.TYPE;
        v29[1] = Long.TYPE;
        v29[2] = String.class;
        v29[3] = Integer.TYPE;
        v29[4] = Long.TYPE;
        v63 = (int)(((int)(v29 >>> 32)) >>> 32);
        v48 = MethodType.methodType();
        v63 = 6;
        v68 = MethodHandleNatives.linkMethodHandleConstant();
        v70 = 3;
        v50 = new Object[(int)v70];
        if (v50 != 0) {
            v50[0] = Integer.valueOf(v67);
            v50[1] = Long.valueOf(v67);
            v50[0] = /*value unresolved*/ null;
            v68 = Object.insertArguments(v68);
            arg1.setTarget(v68);
            return null;
            // goto LABEL_53;
        }
    }

    // native EA: 0x46ef3d398ab0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite a(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
            long v10;
            long v18;
            long v21;
            long v22;
            long v24;
            long v30;
            long v31;
            long v32;
            long v35;
            long v38;
            long v41;
            long v43;
            long v45;
            long v48;
            long v57;
            long v60;
            long v62;
            long v64;
            long v67;
            long v75;
            long v77;
            long v79;
            long v80;
            long v82;
            long v84;
            long v88;
            long v89;
            long v90;
            long v94;
            long v95;
            long v96;
            Object[] v108 = new Object[9];

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_62:
            return null;
        }
        super.<init>(arg2);
        if (nn.class == 0) {
            // goto LABEL_19;
        }
        if (MethodHandleNatives.class == 0) {
            // goto LABEL_19;
        }
        v21 = env;
        v22 = NativeSupport.raw(a1, 4, Class.class, 0);
        v24 = env;
        NativeSupport.raw(a1, v22, 0, MethodHandles.Lookup.class);
        v24 = env;
        NativeSupport.raw(a1, v22, 1, MutableCallSite.class);
        v24 = env;
        NativeSupport.raw(a1, v22, 2, String.class);
        v24 = env;
        NativeSupport.raw(a1, v22, 3, Object[].class);
        if (MethodType.class == 0) {
            // goto LABEL_18;
        }
        if (MethodType.methodType == 0) {
            // goto LABEL_18;
        }
        v30 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        v64 = env;
        if (nn.class == 0) {
            v31 = NativeSupport.raw(a1);
            // goto LABEL_94;
        }
        v84 = NativeSupport.raw(a1, "a");
        v88 = MethodHandleNatives.class.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        if (self.parameterCount == 0) {
            // goto LABEL_18;
        }
        if (arg2 == 0) {
            // goto LABEL_106;
        }
        v90 = arg2.parameterCount();
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        if (MethodHandle.class == 0) {
            // goto LABEL_18;
        }
        if (self.asCollector == 0) {
            // goto LABEL_18;
        }
        if (v88 == 0) {
            // label LABEL_106:
            v79 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_18;
            v31 = NativeSupport.raw(a1);
            // label LABEL_94:
            v35 = env;
            if ((NativeSupport.raw(a1, v31, Exception.class)) != 0) {
                // goto LABEL_23;
            }
            // label LABEL_98:
            v57 = env;
            // label LABEL_99:
            NativeSupport.raw(a1, v31);
            return null;
            // label LABEL_97:
            NativeSupport.raw(a1);
            // goto LABEL_98;
        }
        v88 = v88.asCollector(Object[].class);
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        v89 = 0;
        v90 = 3;
        v67 = new v18[3];
        if (v67 == 0) {
            // goto LABEL_18;
        }
        v67[0] = arg0;
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        v67[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        v67[2] = arg1;
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        if (Object.class == 0) {
            // goto LABEL_18;
        }
        if (Object.class == 0) {
            // goto LABEL_18;
        }
        v24 = env;
        v88 = NativeSupport.raw(a1, Object.class, insertArguments, v88);
        if (NativeSupport.hasException()) {
            // label LABEL_18:
            v31 = NativeSupport.exceptionOccurred();
            // goto LABEL_94;
        }
        v24 = env;
        v88 = NativeSupport.raw(a1, Object.class, explicitCastArguments, v88);
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        if (MutableCallSite.class == 0) {
            // goto LABEL_18;
        }
        if (self.setTarget == 0) {
            // goto LABEL_18;
        }
        if (v31 != 0) {
            v31.setTarget(v88);
            return null;
            // goto LABEL_18;
        }
        // goto LABEL_106;
        v31 = NativeSupport.raw(a1);
        // goto LABEL_94;
        v32 = NativeSupport.raw(a1);
        v35 = env;
        if (Exception.class == 0) {
            // goto LABEL_97;
        }
        if ((NativeSupport.raw(a1, v32, Exception.class)) == 0) {
            // goto LABEL_98;
        }
        // label LABEL_23:
        v38 = new RuntimeException();
        if (v38 == 0) {
            return null;
        }
        v41 = new StringBuilder();
        if (v41 == 0) {
            return null;
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        super.<init>();
        if (((int)(NativeSupport.raw(27845, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 27845, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(27846, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 27846, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(27847, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 27847, v82);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v48);
        if (arg2 == 0) {
            // goto LABEL_62;
        }
        v90 = arg2.toString();
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v90);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.toString();
        if (v38 != 0) {
            super.<init>(v89, nn.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3d399c60  ((IJ)I)
    // lift confidence: low
    private static int b(int arg0, long arg1) {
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x791B;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (nn.db == 0) {
            // goto LABEL_206;
        }
        v158 = nn.db.get(v9);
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
        if (nn.cb == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= nn.cb.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(nn.cb, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(nn.cb, v40, 2);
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
        if (nn.eb == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = nn.eb.get(v158);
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
            if (((int)(NativeSupport.raw(27848, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 27848, v119);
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
            if (((int)(NativeSupport.raw(27849, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 27849, v125);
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
                        if (((int)(NativeSupport.raw(27850, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x6E006E002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 27850, v155);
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
            if (nn.class == 0) {
                // goto LABEL_185;
            }
            if (nn.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (nn.eb == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, nn.class, nn.eb);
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
        if (nn.db == 0) {
            // goto LABEL_206;
        }
        v158 = nn.db.putIfAbsent(v9);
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

    // native EA: 0x46ef3d39bf40  ((IJIIJ)I)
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

    // native EA: 0x46ef3d39c010  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
    // lift confidence: low
    private static int b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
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
        v73 = nn.b(v73);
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

    // native EA: 0x46ef3d39cc10  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite b(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (nn.class == 0) {
            v34 = NativeSupport.raw(a1);
            // goto LABEL_99;
        }
        v88 = NativeSupport.raw(a1, aBxes);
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
        if (((int)(NativeSupport.raw(27851, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 27851, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(27852, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 27852, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(27853, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 27853, v86);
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

    // native EA: 0x46ef3d39de80  ((JJ)I)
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
        if (nn.class == 0) {
            // goto LABEL_138;
        }
        if (nn.gb == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (nn.gb == 0) {
            // goto LABEL_135;
        }
        if (v6 >= nn.gb.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (nn.gb[0] != 0) {
            // goto LABEL_7;
        }
        if (nn.class == 0) {
            // goto LABEL_138;
        }
        if (nn.fb == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (nn.fb == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= nn.fb.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((nn.fb[0] != 0) && ((nn.fb[0] instanceof String) != 0)) {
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
                    v62 = ((-63) + ((v5 >> 35) & 0x7F)) + ((((-63) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = nn.fb[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (nn.fb[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = nn.fb[0].toCharArray();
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
                        if (nn.class == 0) {
                            break;
                        }
                        if (nn.gb == 0) {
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
                        if (nn.gb == 0) {
                            // goto LABEL_135;
                        }
                        nn.gb[(int)v6] = v50;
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

    // native EA: 0x46ef3d39ed40  (()V)
    // lift confidence: low
    private static void a() {
            long v42;
            long v44;
            long v46;
            long v48;
            long v50;
            long v52;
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
            long v86;
            long v88;
            long v89;
            long v91;
            long v92;
            long v94;
            long v96;
            long v98;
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
            long v360;
            long v361;
            long v362;
            long v363;
            long v364;
            long v365;
            long v366;
            long v367;
            long v368;
            long v369;
            long v370;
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
            Object[] v551 = new Object[3];
            Object[] v554 = new Object[3];
            Object[] v556 = new Object[3];
            Object[] v558 = new Object[4];
            Object[] v560 = new Object[4];
            Object[] v562 = new Object[5];
            Object[] v564 = new Object[5];
            Object[] v566 = new Object[8];
            Object[] v569 = new Object[8];
            Object[] v572 = new Object[8];
            Object[] v575 = new Object[8];
            Object[] v578 = new Object[8];
            Object[] v581 = new Object[8];
            Object[] v584 = new Object[8];
            Object[] v587 = new Object[8];
            Object[] v600 = new Object[8];
            Object[] v603 = new Object[8];
            Object[] v606 = new Object[8];
            Object[] v609 = new Object[8];
            Object[] v612 = new Object[8];
            Object[] v615 = new Object[8];
            Object[] v618 = new Object[8];
            Object[] v621 = new Object[8];
            Object[] v624 = new Object[8];
            Object[] v627 = new Object[8];
            Object[] v630 = new Object[8];
            Object[] v633 = new Object[8];
            Object[] v636 = new Object[8];
            Object[] v639 = new Object[4];
            Object[] v640 = new Object[4];
            Object[] v641 = new Object[6];
            Object[] v642 = new Object[6];
            Object[] v643 = new Object[6];
            Object[] v644 = new Object[6];
            Object[] v645 = new Object[6];
            Object[] v646 = new Object[6];
            Object[] v647 = new Object[6];
            Object[] v648 = new Object[6];
            Object[] v649 = new Object[6];
            Object[] v650 = new Object[6];
            Object[] v651 = new Object[6];
            Object[] v652 = new Object[6];
            Object[] v653 = new Object[6];
            Object[] v654 = new Object[6];
            Object[] v655 = new Object[6];
            Object[] v656 = new Object[6];
            Object[] v657 = new Object[6];
            Object[] v658 = new Object[6];
            Object[] v659 = new Object[6];
            Object[] v660 = new Object[6];
            Object[] v661 = new Object[9];
            Object[] v663 = new Object[11];
            Object[] v665 = new Object[13];

        if (((int)(NativeSupport.raw(27854, v439))) != 0) {
            if (nn.fb != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v46 = NativeSupport.newString(&0xD00030068004B);
            v439 = v46.intern();
            v48 = NewGlobalRef(v439);
            v439 = sub_46EF4360ED20(env, 27854, v48);
            if (nn.fb != 0) {
                // label LABEL_7:
                nn.fb[0] = v439;
                if (((int)(NativeSupport.raw(27855, v438))) != 0) {
                } else {
                    __rdtsc();
                    v50 = NativeSupport.newString(&0x1C006B00520074);
                    v438 = v50.intern();
                    v52 = NewGlobalRef(v438);
                    v438 = sub_46EF4360ED20(env, 27855, v52);
                }
                nn.fb[1] = v438;
                if (((int)(NativeSupport.raw(27856, v437))) != 0) {
                } else {
                    __rdtsc();
                    v53 = NativeSupport.newString(&0x29004B007C0027);
                    v437 = v53.intern();
                    v55 = NewGlobalRef(v437);
                    v437 = sub_46EF4360ED20(env, 27856, v55);
                }
                nn.fb[2] = v437;
                if (((int)(NativeSupport.raw(27857, v436))) != 0) {
                } else {
                    __rdtsc();
                    v56 = NativeSupport.newString(&0x68003D000A0044);
                    v436 = v56.intern();
                    v58 = NewGlobalRef(v436);
                    v436 = sub_46EF4360ED20(env, 27857, v58);
                }
                nn.fb[3] = v436;
                if (((int)(NativeSupport.raw(27858, v435))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v59 = NativeSupport.newString(&0x60053005A0053);
                    v435 = v59.intern();
                    v61 = NewGlobalRef(v435);
                    v435 = sub_46EF4360ED20(env, 27858, v61);
                }
                nn.fb[4] = v435;
                nn.fb[5] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(27859, v434))) != 0) {
                    if (nn.gb != 0) {
                        // goto LABEL_29;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v62 = NativeSupport.newString(stack);
                    v434 = v62.intern();
                    v64 = NewGlobalRef(v434);
                    v434 = sub_46EF4360ED20(env, 27859, v64);
                    if (nn.gb != 0) {
                        // label LABEL_29:
                        nn.gb[5] = v434;
                        if (((int)(NativeSupport.raw(27860, v433))) != 0) {
                        } else {
                            __rdtsc();
                            v65 = NativeSupport.newString(&0x1800690023003D);
                            v433 = v65.intern();
                            v67 = NewGlobalRef(v433);
                            v433 = sub_46EF4360ED20(env, 27860, v67);
                        }
                        nn.fb[6] = v433;
                        if (((int)(NativeSupport.raw(27861, v432))) != 0) {
                        } else {
                            __rdtsc();
                            v68 = NativeSupport.newString(&0x490055006D002B);
                            v432 = v68.intern();
                            v70 = NewGlobalRef(v432);
                            v432 = sub_46EF4360ED20(env, 27861, v70);
                        }
                        nn.fb[7] = v432;
                        nn.fb[8] = Void.TYPE;
                        if (((int)(NativeSupport.raw(27862, v431))) != 0) {
                            if (nn.gb != 0) {
                                // label LABEL_45:
                                nn.gb[8] = v431;
                                if (((int)(NativeSupport.raw(27863, v430))) != 0) {
                                } else {
                                    __rdtsc();
                                    v74 = NativeSupport.newString(&0x190046000B0077);
                                    v430 = v74.intern();
                                    v76 = NewGlobalRef(v430);
                                    v430 = sub_46EF4360ED20(env, 27863, v76);
                                }
                                nn.fb[9] = v430;
                                if (((int)(NativeSupport.raw(27864, v429))) != 0) {
                                } else {
                                    __rdtsc();
                                    v77 = NativeSupport.newString(&0x3D0047004A0048);
                                    v429 = v77.intern();
                                    v79 = NewGlobalRef(v429);
                                    v429 = sub_46EF4360ED20(env, 27864, v79);
                                }
                                nn.fb[10] = v429;
                                if (((int)(NativeSupport.raw(27865, v428))) != 0) {
                                } else {
                                    __rdtsc();
                                    v80 = NativeSupport.newString(&0xD005D0012000F);
                                    v428 = v80.intern();
                                    v82 = NewGlobalRef(v428);
                                    v428 = sub_46EF4360ED20(env, 27865, v82);
                                }
                                nn.fb[11] = v428;
                                if (((int)(NativeSupport.raw(27866, v427))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v83 = NativeSupport.newString(stack);
                                    v427 = v83.intern();
                                    v85 = NewGlobalRef(v427);
                                    v427 = sub_46EF4360ED20(env, 27866, v85);
                                }
                                nn.fb[12] = v427;
                                if (((int)(NativeSupport.raw(27867, v426))) != 0) {
                                } else {
                                    __rdtsc();
                                    v86 = NativeSupport.newString(&0x7B004F003D002B);
                                    v426 = v86.intern();
                                    v88 = NewGlobalRef(v426);
                                    v426 = sub_46EF4360ED20(env, 27867, v88);
                                }
                                nn.fb[13] = v426;
                                if (((int)(NativeSupport.raw(27868, v425))) != 0) {
                                } else {
                                    __rdtsc();
                                    v89 = NativeSupport.newString(&0x7100010031007E);
                                    v425 = v89.intern();
                                    v91 = NewGlobalRef(v425);
                                    v425 = sub_46EF4360ED20(env, 27868, v91);
                                }
                                nn.fb[14] = v425;
                                nn.fb[15] = Integer.TYPE;
                                if (((int)(NativeSupport.raw(27869, v424))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v42 = NativeSupport.newString(stack);
                                    v424 = v42.intern();
                                    v44 = NewGlobalRef(v424);
                                    v424 = sub_46EF4360ED20(env, 27869, v44);
                                }
                                if (nn.gb != 0) {
                                    nn.gb[15] = v424;
                                    if (((int)(NativeSupport.raw(27870, v423))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v92 = NativeSupport.newString(&0x1500080030005C);
                                        v423 = v92.intern();
                                        v94 = NewGlobalRef(v423);
                                        v423 = sub_46EF4360ED20(env, 27870, v94);
                                    }
                                    nn.fb[16] = v423;
                                    if (((int)(NativeSupport.raw(27871, v422))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v96 = NativeSupport.newString(&0x5D0011006F0041);
                                        v422 = v96.intern();
                                        v98 = NewGlobalRef(v422);
                                        v422 = sub_46EF4360ED20(env, 27871, v98);
                                    }
                                    nn.fb[17] = v422;
                                    nn.fb[18] = Float.TYPE;
                                    if (((int)(NativeSupport.raw(27872, v421))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v107 = NativeSupport.newString(stack);
                                        v421 = v107.intern();
                                        v109 = NewGlobalRef(v421);
                                        v421 = sub_46EF4360ED20(env, 27872, v109);
                                    }
                                    if (nn.gb != 0) {
                                        nn.gb[18] = v421;
                                        if (((int)(NativeSupport.raw(27873, v420))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v111 = NativeSupport.newString(&0x3F005600270005);
                                            v420 = v111.intern();
                                            v113 = NewGlobalRef(v420);
                                            v420 = sub_46EF4360ED20(env, 27873, v113);
                                        }
                                        nn.fb[19] = v420;
                                        if (((int)(NativeSupport.raw(27874, v419))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v115 = NativeSupport.newString(&0x78003700370058);
                                            v419 = v115.intern();
                                            v117 = NewGlobalRef(v419);
                                            v419 = sub_46EF4360ED20(env, 27874, v117);
                                        }
                                        nn.fb[20] = v419;
                                        if (((int)(NativeSupport.raw(27875, v418))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v119 = NativeSupport.newString(&0x54004B00220041);
                                            v418 = v119.intern();
                                            v121 = NewGlobalRef(v418);
                                            v418 = sub_46EF4360ED20(env, 27875, v121);
                                        }
                                        nn.fb[21] = v418;
                                        if (((int)(NativeSupport.raw(27876, v417))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v123 = NativeSupport.newString(stack);
                                            v417 = v123.intern();
                                            v125 = NewGlobalRef(v417);
                                            v417 = sub_46EF4360ED20(env, 27876, v125);
                                        }
                                        nn.fb[22] = v417;
                                        if (((int)(NativeSupport.raw(27877, v416))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v127 = NativeSupport.newString(&0x6F005A00560074);
                                            v416 = v127.intern();
                                            v129 = NewGlobalRef(v416);
                                            v416 = sub_46EF4360ED20(env, 27877, v129);
                                        }
                                        nn.fb[23] = v416;
                                        if (((int)(NativeSupport.raw(27878, v415))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v131 = NativeSupport.newString(&4653128);
                                            v415 = v131.intern();
                                            v133 = NewGlobalRef(v415);
                                            v415 = sub_46EF4360ED20(env, 27878, v133);
                                        }
                                        nn.fb[24] = v415;
                                        if (((int)(NativeSupport.raw(27879, v414))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v135 = NativeSupport.newString(&0x29002C00080003);
                                            v414 = v135.intern();
                                            v137 = NewGlobalRef(v414);
                                            v414 = sub_46EF4360ED20(env, 27879, v137);
                                        }
                                        nn.fb[25] = v414;
                                        if (((int)(NativeSupport.raw(27880, v413))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v139 = NativeSupport.newString(&7405578);
                                            v413 = v139.intern();
                                            v141 = NewGlobalRef(v413);
                                            v413 = sub_46EF4360ED20(env, 27880, v141);
                                        }
                                        nn.fb[26] = v413;
                                        if (((int)(NativeSupport.raw(27881, v412))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v143 = NativeSupport.newString(&2818171);
                                            v412 = v143.intern();
                                            v145 = NewGlobalRef(v412);
                                            v412 = sub_46EF4360ED20(env, 27881, v145);
                                        }
                                        nn.fb[27] = v412;
                                        if (((int)(NativeSupport.raw(27882, v411))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v147 = NativeSupport.newString(&5177440);
                                            v411 = v147.intern();
                                            v149 = NewGlobalRef(v411);
                                            v411 = sub_46EF4360ED20(env, 27882, v149);
                                        }
                                        nn.fb[28] = v411;
                                        if (((int)(NativeSupport.raw(27883, v410))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v151 = NativeSupport.newString(stack);
                                            v410 = v151.intern();
                                            v153 = NewGlobalRef(v410);
                                            v410 = sub_46EF4360ED20(env, 27883, v153);
                                        }
                                        nn.fb[29] = v410;
                                        if (((int)(NativeSupport.raw(27884, v409))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v155 = NativeSupport.newString(stack);
                                            v409 = v155.intern();
                                            v157 = NewGlobalRef(v409);
                                            v409 = sub_46EF4360ED20(env, 27884, v157);
                                        }
                                        nn.fb[30] = v409;
                                        if (((int)(NativeSupport.raw(27885, v408))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v159 = NativeSupport.newString(&0x4C005D006F0020);
                                            v408 = v159.intern();
                                            v161 = NewGlobalRef(v408);
                                            v408 = sub_46EF4360ED20(env, 27885, v161);
                                        }
                                        nn.fb[31] = v408;
                                        if (((int)(NativeSupport.raw(27886, v407))) != 0) {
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
                                            v163 = NativeSupport.newString(stack);
                                            v407 = v163.intern();
                                            v165 = NewGlobalRef(v407);
                                            v407 = sub_46EF4360ED20(env, 27886, v165);
                                        }
                                        nn.fb[32] = v407;
                                        if (((int)(NativeSupport.raw(27887, v406))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v167 = NativeSupport.newString(stack);
                                            v406 = v167.intern();
                                            v169 = NewGlobalRef(v406);
                                            v406 = sub_46EF4360ED20(env, 27887, v169);
                                        }
                                        nn.fb[33] = v406;
                                        if (((int)(NativeSupport.raw(27888, v405))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v171 = NativeSupport.newString(&0x68000C005B003C);
                                            v405 = v171.intern();
                                            v173 = NewGlobalRef(v405);
                                            v405 = sub_46EF4360ED20(env, 27888, v173);
                                        }
                                        nn.fb[34] = v405;
                                        if (((int)(NativeSupport.raw(27889, v404))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v175 = NativeSupport.newString(&0x51002D00040053);
                                            v404 = v175.intern();
                                            v177 = NewGlobalRef(v404);
                                            v404 = sub_46EF4360ED20(env, 27889, v177);
                                        }
                                        nn.fb[35] = v404;
                                        if (((int)(NativeSupport.raw(27890, v403))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v179 = NativeSupport.newString(&0x26005A00530069);
                                            v403 = v179.intern();
                                            v181 = NewGlobalRef(v403);
                                            v403 = sub_46EF4360ED20(env, 27890, v181);
                                        }
                                        nn.fb[36] = v403;
                                        if (((int)(NativeSupport.raw(27891, v402))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v183 = NativeSupport.newString(stack);
                                            v402 = v183.intern();
                                            v185 = NewGlobalRef(v402);
                                            v402 = sub_46EF4360ED20(env, 27891, v185);
                                        }
                                        nn.fb[37] = v402;
                                        if (((int)(NativeSupport.raw(27892, v401))) != 0) {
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
                                            v187 = NativeSupport.newString(stack);
                                            v401 = v187.intern();
                                            v189 = NewGlobalRef(v401);
                                            v401 = sub_46EF4360ED20(env, 27892, v189);
                                        }
                                        nn.fb[38] = v401;
                                        if (((int)(NativeSupport.raw(27893, v400))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v191 = NativeSupport.newString(stack);
                                            v400 = v191.intern();
                                            v193 = NewGlobalRef(v400);
                                            v400 = sub_46EF4360ED20(env, 27893, v193);
                                        }
                                        nn.fb[39] = v400;
                                        if (((int)(NativeSupport.raw(27894, v399))) != 0) {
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
                                            v195 = NativeSupport.newString(stack);
                                            v399 = v195.intern();
                                            v197 = NewGlobalRef(v399);
                                            v399 = sub_46EF4360ED20(env, 27894, v197);
                                        }
                                        nn.fb[40] = v399;
                                        if (((int)(NativeSupport.raw(27895, v398))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v199 = NativeSupport.newString(stack);
                                            v398 = v199.intern();
                                            v201 = NewGlobalRef(v398);
                                            v398 = sub_46EF4360ED20(env, 27895, v201);
                                        }
                                        nn.fb[41] = v398;
                                        if (((int)(NativeSupport.raw(27896, v397))) != 0) {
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
                                            v203 = NativeSupport.newString(stack);
                                            v397 = v203.intern();
                                            v205 = NewGlobalRef(v397);
                                            v397 = sub_46EF4360ED20(env, 27896, v205);
                                        }
                                        nn.fb[42] = v397;
                                        if (((int)(NativeSupport.raw(27897, v396))) != 0) {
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
                                            v207 = NativeSupport.newString(stack);
                                            v396 = v207.intern();
                                            v209 = NewGlobalRef(v396);
                                            v396 = sub_46EF4360ED20(env, 27897, v209);
                                        }
                                        nn.fb[43] = v396;
                                        if (((int)(NativeSupport.raw(27898, v395))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v211 = NativeSupport.newString(stack);
                                            v395 = v211.intern();
                                            v213 = NewGlobalRef(v395);
                                            v395 = sub_46EF4360ED20(env, 27898, v213);
                                        }
                                        nn.fb[44] = v395;
                                        if (((int)(NativeSupport.raw(27899, v394))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v215 = NativeSupport.newString(stack);
                                            v394 = v215.intern();
                                            v217 = NewGlobalRef(v394);
                                            v394 = sub_46EF4360ED20(env, 27899, v217);
                                        }
                                        nn.fb[45] = v394;
                                        if (((int)(NativeSupport.raw(27900, v393))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v219 = NativeSupport.newString(stack);
                                            v393 = v219.intern();
                                            v221 = NewGlobalRef(v393);
                                            v393 = sub_46EF4360ED20(env, 27900, v221);
                                        }
                                        nn.fb[46] = v393;
                                        if (((int)(NativeSupport.raw(27901, v392))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v223 = NativeSupport.newString(stack);
                                            v392 = v223.intern();
                                            v225 = NewGlobalRef(v392);
                                            v392 = sub_46EF4360ED20(env, 27901, v225);
                                        }
                                        nn.fb[47] = v392;
                                        if (((int)(NativeSupport.raw(27902, v391))) != 0) {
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
                                            v391 = v227.intern();
                                            v229 = NewGlobalRef(v391);
                                            v391 = sub_46EF4360ED20(env, 27902, v229);
                                        }
                                        nn.fb[48] = v391;
                                        if (((int)(NativeSupport.raw(27903, v390))) != 0) {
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
                                            v231 = NativeSupport.newString(stack);
                                            v390 = v231.intern();
                                            v233 = NewGlobalRef(v390);
                                            v390 = sub_46EF4360ED20(env, 27903, v233);
                                        }
                                        nn.fb[49] = v390;
                                        if (((int)(NativeSupport.raw(27904, v389))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v235 = NativeSupport.newString(stack);
                                            v389 = v235.intern();
                                            v237 = NewGlobalRef(v389);
                                            v389 = sub_46EF4360ED20(env, 27904, v237);
                                        }
                                        nn.fb[50] = v389;
                                        if (((int)(NativeSupport.raw(27905, v388))) != 0) {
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
                                            v239 = NativeSupport.newString(stack);
                                            v388 = v239.intern();
                                            v241 = NewGlobalRef(v388);
                                            v388 = sub_46EF4360ED20(env, 27905, v241);
                                        }
                                        nn.fb[51] = v388;
                                        if (((int)(NativeSupport.raw(27906, v387))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v243 = NativeSupport.newString(stack);
                                            v387 = v243.intern();
                                            v245 = NewGlobalRef(v387);
                                            v387 = sub_46EF4360ED20(env, 27906, v245);
                                        }
                                        nn.fb[52] = v387;
                                        if (((int)(NativeSupport.raw(27907, v386))) != 0) {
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
                                            v247 = NativeSupport.newString(stack);
                                            v386 = v247.intern();
                                            v249 = NewGlobalRef(v386);
                                            v386 = sub_46EF4360ED20(env, 27907, v249);
                                        }
                                        nn.fb[53] = v386;
                                        if (((int)(NativeSupport.raw(27908, v385))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v251 = NativeSupport.newString(stack);
                                            v385 = v251.intern();
                                            v253 = NewGlobalRef(v385);
                                            v385 = sub_46EF4360ED20(env, 27908, v253);
                                        }
                                        nn.fb[54] = v385;
                                        if (((int)(NativeSupport.raw(27909, v384))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v255 = NativeSupport.newString(stack);
                                            v384 = v255.intern();
                                            v257 = NewGlobalRef(v384);
                                            v384 = sub_46EF4360ED20(env, 27909, v257);
                                        }
                                        nn.fb[55] = v384;
                                        if (((int)(NativeSupport.raw(27910, v383))) != 0) {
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
                                            v259 = NativeSupport.newString(stack);
                                            v383 = v259.intern();
                                            v261 = NewGlobalRef(v383);
                                            v383 = sub_46EF4360ED20(env, 27910, v261);
                                        }
                                        nn.fb[56] = v383;
                                        if (((int)(NativeSupport.raw(27911, v382))) != 0) {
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
                                            v263 = NativeSupport.newString(stack);
                                            v382 = v263.intern();
                                            v265 = NewGlobalRef(v382);
                                            v382 = sub_46EF4360ED20(env, 27911, v265);
                                        }
                                        nn.fb[57] = v382;
                                        if (((int)(NativeSupport.raw(27912, v381))) != 0) {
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
                                            v267 = NativeSupport.newString(stack);
                                            v381 = v267.intern();
                                            v269 = NewGlobalRef(v381);
                                            v381 = sub_46EF4360ED20(env, 27912, v269);
                                        }
                                        nn.fb[58] = v381;
                                        if (((int)(NativeSupport.raw(27913, v380))) != 0) {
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
                                            v380 = v271.intern();
                                            v273 = NewGlobalRef(v380);
                                            v380 = sub_46EF4360ED20(env, 27913, v273);
                                        }
                                        nn.fb[59] = v380;
                                        if (((int)(NativeSupport.raw(27914, v379))) != 0) {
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
                                            v275 = NativeSupport.newString(stack);
                                            v379 = v275.intern();
                                            v277 = NewGlobalRef(v379);
                                            v379 = sub_46EF4360ED20(env, 27914, v277);
                                        }
                                        nn.fb[60] = v379;
                                        if (((int)(NativeSupport.raw(27915, v378))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v279 = NativeSupport.newString(stack);
                                            v378 = v279.intern();
                                            v281 = NewGlobalRef(v378);
                                            v378 = sub_46EF4360ED20(env, 27915, v281);
                                        }
                                        nn.fb[61] = v378;
                                        if (((int)(NativeSupport.raw(27916, v377))) != 0) {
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
                                            v283 = NativeSupport.newString(&0x13006E00640025);
                                            v377 = v283.intern();
                                            v285 = NewGlobalRef(v377);
                                            v377 = sub_46EF4360ED20(env, 27916, v285);
                                        }
                                        nn.fb[62] = v377;
                                        if (((int)(NativeSupport.raw(27917, v376))) != 0) {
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
                                            v287 = NativeSupport.newString(stack);
                                            v376 = v287.intern();
                                            v289 = NewGlobalRef(v376);
                                            v376 = sub_46EF4360ED20(env, 27917, v289);
                                        }
                                        nn.fb[63] = v376;
                                        if (((int)(NativeSupport.raw(27918, v375))) != 0) {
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
                                            v291 = NativeSupport.newString(stack);
                                            v375 = v291.intern();
                                            v293 = NewGlobalRef(v375);
                                            v375 = sub_46EF4360ED20(env, 27918, v293);
                                        }
                                        nn.fb[64] = v375;
                                        if (((int)(NativeSupport.raw(27919, v374))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v295 = NativeSupport.newString(stack);
                                            v374 = v295.intern();
                                            v297 = NewGlobalRef(v374);
                                            v374 = sub_46EF4360ED20(env, 27919, v297);
                                        }
                                        nn.fb[65] = v374;
                                        if (((int)(NativeSupport.raw(27920, v373))) != 0) {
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
                                            v299 = NativeSupport.newString(stack);
                                            v373 = v299.intern();
                                            v301 = NewGlobalRef(v373);
                                            v373 = sub_46EF4360ED20(env, 27920, v301);
                                        }
                                        nn.fb[66] = v373;
                                        if (((int)(NativeSupport.raw(27921, v372))) != 0) {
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
                                            v303 = NativeSupport.newString(stack);
                                            v372 = v303.intern();
                                            v305 = NewGlobalRef(v372);
                                            v372 = sub_46EF4360ED20(env, 27921, v305);
                                        }
                                        nn.fb[67] = v372;
                                        if (((int)(NativeSupport.raw(27922, v371))) != 0) {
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
                                            v307 = NativeSupport.newString(stack);
                                            v371 = v307.intern();
                                            v309 = NewGlobalRef(v371);
                                            v371 = sub_46EF4360ED20(env, 27922, v309);
                                        }
                                        nn.fb[68] = v371;
                                        if (((int)(NativeSupport.raw(27923, v370))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v311 = NativeSupport.newString(stack);
                                            v370 = v311.intern();
                                            v313 = NewGlobalRef(v370);
                                            v370 = sub_46EF4360ED20(env, 27923, v313);
                                        }
                                        nn.fb[69] = v370;
                                        if (((int)(NativeSupport.raw(27924, v369))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v315 = NativeSupport.newString(stack);
                                            v369 = v315.intern();
                                            v317 = NewGlobalRef(v369);
                                            v369 = sub_46EF4360ED20(env, 27924, v317);
                                        }
                                        nn.fb[70] = v369;
                                        if (((int)(NativeSupport.raw(27925, v368))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v319 = NativeSupport.newString(stack);
                                            v368 = v319.intern();
                                            v321 = NewGlobalRef(v368);
                                            v368 = sub_46EF4360ED20(env, 27925, v321);
                                        }
                                        nn.fb[71] = v368;
                                        if (((int)(NativeSupport.raw(27926, v367))) != 0) {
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
                                            v323 = NativeSupport.newString(stack);
                                            v367 = v323.intern();
                                            v325 = NewGlobalRef(v367);
                                            v367 = sub_46EF4360ED20(env, 27926, v325);
                                        }
                                        nn.fb[72] = v367;
                                        if (((int)(NativeSupport.raw(27927, v366))) != 0) {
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
                                            v327 = NativeSupport.newString(stack);
                                            v366 = v327.intern();
                                            v329 = NewGlobalRef(v366);
                                            v366 = sub_46EF4360ED20(env, 27927, v329);
                                        }
                                        nn.fb[73] = v366;
                                        if (((int)(NativeSupport.raw(27928, v365))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v331 = NativeSupport.newString(stack);
                                            v365 = v331.intern();
                                            v333 = NewGlobalRef(v365);
                                            v365 = sub_46EF4360ED20(env, 27928, v333);
                                        }
                                        nn.fb[74] = v365;
                                        if (((int)(NativeSupport.raw(27929, v364))) != 0) {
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
                                            v364 = v335.intern();
                                            v337 = NewGlobalRef(v364);
                                            v364 = sub_46EF4360ED20(env, 27929, v337);
                                        }
                                        nn.fb[75] = v364;
                                        if (((int)(NativeSupport.raw(27930, v363))) != 0) {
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
                                            v339 = NativeSupport.newString(stack);
                                            v363 = v339.intern();
                                            v341 = NewGlobalRef(v363);
                                            v363 = sub_46EF4360ED20(env, 27930, v341);
                                        }
                                        nn.fb[76] = v363;
                                        if (((int)(NativeSupport.raw(27932, v362))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v343 = NativeSupport.newString(stack);
                                            v362 = v343.intern();
                                            v345 = NewGlobalRef(v362);
                                            v362 = sub_46EF4360ED20(env, 27932, v345);
                                        }
                                        nn.fb[77] = v362;
                                        if (((int)(NativeSupport.raw(27933, v361))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v347 = NativeSupport.newString(stack);
                                            v361 = v347.intern();
                                            v349 = NewGlobalRef(v361);
                                            v361 = sub_46EF4360ED20(env, 27933, v349);
                                        }
                                        nn.fb[78] = v361;
                                        if (((int)(NativeSupport.raw(27934, v360))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v351 = NativeSupport.newString(stack);
                                            v360 = v351.intern();
                                            v353 = NewGlobalRef(v360);
                                            v360 = sub_46EF4360ED20(env, 27934, v353);
                                        }
                                        nn.fb[79] = v360;
                                        if (((int)(NativeSupport.raw(27935, v359))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v355 = NativeSupport.newString(stack);
                                            v359 = v355.intern();
                                            v357 = NewGlobalRef(v359);
                                            v359 = sub_46EF4360ED20(env, 27935, v357);
                                        }
                                        nn.fb[80] = v359;
                                        return;
                                    }
        }
                                // label LABEL_177:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v71 = NativeSupport.newString(stack);
                            v431 = v71.intern();
                            v73 = NewGlobalRef(v431);
                            v431 = sub_46EF4360ED20(env, 27862, v73);
                            if (nn.gb != 0) {
                                // goto LABEL_45;
                            }
                        }
                        // goto LABEL_177;
                    }
                }
                // goto LABEL_177;
            }
        }
        // goto LABEL_177;
    }

    // native EA: 0x46ef3d3a7420  ((JJ)Ljava/lang/Class;)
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

        v53 = nn.a(arg0);
        v54 = v53;
        if (nn.fb == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= nn.fb.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((nn.fb[0] == 0) || (v15 = nn.fb[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((nn.fb[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (nn.class == 0) {
            // goto LABEL_41;
        }
        if (nn.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (nn.gb == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, nn.class, nn.gb);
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
        if (nn.class == 0) {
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
        if (nn.class == 0) {
            // goto LABEL_41;
        }
        if (nn.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, nn.class, nn.fb);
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

    // native EA: 0x46ef3d3a7c00  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3d3a8080  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (nn.class == 0) {
            // goto LABEL_4;
        }
        if (nn.a == 0) {
            // goto LABEL_4;
        }
        v30 = nn.a(arg0);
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
                if (nn.class == 0) {
                    // goto LABEL_4;
                }
                if (nn.b == 0) {
                    // goto LABEL_4;
                }
                v30 = nn.b(v30);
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

    // native EA: 0x46ef3d3a8460  ((JJ)Ljava/lang/reflect/Field;)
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

        if (nn.class == 0) {
            // goto LABEL_4;
        }
        if (nn.a == 0) {
            // goto LABEL_4;
        }
        v150 = nn.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (nn.fb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (nn.fb == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= nn.fb.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (nn.fb[0] != 0) {
            v16 = nn.fb[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (nn.gb == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (nn.gb == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < nn.gb.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (nn.gb[0] != 0) {
                        v150 = nn.gb[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (nn.gb[0] != 0) {
                            v150 = nn.gb[0].substring(v151);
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
                            if (nn.class == 0) {
                                // goto LABEL_4;
                            }
                            if (nn.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = nn.b(v150);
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
                            if (nn.gb[0] != 0) {
                                v150 = nn.gb[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (nn.gb[0] != 0) {
                                    v150 = nn.gb[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (nn.gb[0] != 0) {
                                        v150 = nn.gb[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = nn.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (nn.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = nn.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (nn.fb == 0) {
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
                                                if (nn.fb == 0) {
                                                    // goto LABEL_182;
                                                }
                                                nn.fb[(int)v151] = v124;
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
                                                        if (nn.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (nn.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = nn.b(v150);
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
                                            if (nn.gb[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = nn.gb[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(27936, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 27936, v94);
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
                                                if (((int)(NativeSupport.raw(27937, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 27937, v148);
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
                                            if (nn.gb[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = nn.gb[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = nn.gb[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (nn.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (nn.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = nn.b(&0x31FB0488C9F16);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = nn.gb[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (nn.class == 0) {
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
        v108 = nn.fb[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (nn.fb[0] == 0) {
            // goto LABEL_182;
        }
        v150 = nn.fb[0].getKey();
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

    // native EA: 0x46ef3d3aa440  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3d3aabc0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (nn.class == 0) {
            // goto LABEL_4;
        }
        if (nn.a == 0) {
            // goto LABEL_4;
        }
        v37 = nn.a(arg0);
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
                if (nn.class == 0) {
                    // goto LABEL_4;
                }
                if (nn.b == 0) {
                    // goto LABEL_4;
                }
                v37 = nn.b(v37);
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

    // native EA: 0x46ef3d3ab020  ((JJ)Ljava/lang/reflect/Method;)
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

        if (nn.class == 0) {
            // goto LABEL_4;
        }
        if (nn.a == 0) {
            // goto LABEL_4;
        }
        v315 = nn.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (nn.fb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (nn.fb == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= nn.fb.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((nn.fb[0] == 0) || (v16 = nn.fb[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = nn.fb[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (nn.fb[0] != 0) {
                v315 = nn.fb[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.gb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.gb == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.gb.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.gb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.gb[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.gb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.gb[0].substring(v316);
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
        if (nn.class == 0) {
            // goto LABEL_4;
        }
        if (nn.b == 0) {
            // goto LABEL_4;
        }
        v315 = nn.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.gb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.gb[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.gb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.gb[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.gb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.gb[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.gb[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.gb[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.gb[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.gb[0].substring(v316);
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
                if (nn.class == 0) {
                    // goto LABEL_4;
                }
                if (nn.b == 0) {
                    // goto LABEL_4;
                }
                v315 = nn.b(v315);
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
        if (nn.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (nn.a == 0) {
                // goto LABEL_4;
            }
            v315 = nn.a(&AbstractMap.SimpleImmutableEntry.gb[0]);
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
            if (AbstractMap.SimpleImmutableEntry.gb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.gb[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(27938, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 27938, v105);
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
            if (AbstractMap.SimpleImmutableEntry.gb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.gb[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = nn.b(&0x31FB0488C9F16);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.gb[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.gb[0].getInterfaces();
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
                            if (nn.class == 0) {
                                // goto LABEL_4;
                            }
                            if (nn.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = nn.b(v315);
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
                        if (nn.fb == 0) {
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
                        if (nn.fb == 0) {
                            // goto LABEL_289;
                        }
                        nn.fb[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(27939, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 27939, v172);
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
                        if (((int)(NativeSupport.raw(27940, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 27940, v197);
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
                        if (nn.fb[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = nn.fb[0].getName();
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
                        if (nn.fb[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = nn.fb[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.gb[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.gb[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.gb[0][0];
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
                                if (((int)(NativeSupport.raw(27941, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 27941, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.gb[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.gb[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.gb[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.gb[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.gb[0].toString();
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
                        if (nn.class == 0) {
                            // goto LABEL_4;
                        }
                        if (nn.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = nn.b(&0x31FB0488C9F16);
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
            if (nn.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.fb == 0) {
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
        if (Class.fb == 0) {
            // goto LABEL_289;
        }
        Class.fb[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3d3ae540  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 67)) > 0x21) || (, !(_bittest64(&0x200000003, (int)(v139 - 67))))) {
            if (((int)v139) != 233) {
                if (nn.class == 0) {
                    // goto LABEL_19;
                }
                if (nn.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (nn.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, nn.class, nn.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (nn.fb == 0) {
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
                v139 = NativeSupport.raw(a1, nn.class, nn.fb);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (nn.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, nn.class, nn.a, arg4);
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
                                    if (v139 == 88) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 236) {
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
        if (nn.class == 0) {
            // goto LABEL_19;
        }
        if (nn.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, nn.class, nn.c, arg4);
        v20 = env;
        if (nn.fb == 0) {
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
        v139 = NativeSupport.raw(a1, nn.class, nn.fb);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (nn.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, nn.class, nn.a, arg4);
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
                            case 233:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 100:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 68:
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
        if (((int)(NativeSupport.raw(27945, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 27945, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(27946, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 27946, v111);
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
        if (((int)(NativeSupport.raw(27947, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 27947, v114);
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

    // native EA: 0x46ef3d3b0350  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = nn.a(arg0);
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

    // native EA: 0x46ef3d3b09d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite c(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (nn.class == 0) {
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
        if (nn.class == 0) {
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
        if (((int)(NativeSupport.raw(27942, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 27942, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(27943, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 27943, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(27944, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 27944, v79);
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
            super.<init>(v86, nn.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3d3b1b80  (()V)
    // lift confidence: low
    private static void _e1a57de11a013d7a886bdb03eacd27d4() {
        // assembly fallback; JNI calls observed: AllocObject x9, CallCharMethodA x2, CallNonvirtualVoidMethodA x6, CallObjectMethodA x11, CallStaticLongMethodA x1, CallStaticObjectMethodA x5, CallVoidMethodA x2, ExceptionCheck x172, GetArrayLength x38, GetPrimitiveArrayCritical x24, GetStaticLongField x1, GetStaticObjectField x28, NewByteArray x6, NewGlobalRef x21, NewLongArray x1, NewObjectArray x43, NewString x11, NewStringUTF x20, PopLocalFra
        return;
    }

}
