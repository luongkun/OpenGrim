package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/X
public class X {

    public static int o; // I
    public static int H; // I
    public static int B; // I
    public static int k; // I
    public static int K; // I
    public static int d; // I
    public static int W; // I
    private int i; // I
    private long D; // J
    private long N; // J
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    // native EA: 0x46ef42d01380  (()Z)
    // lift confidence: low
    public static boolean B() {
            long v13;
            long v16;
            long v17;
            long v21;
            long v24;
            long v26;
            long v33;
            long v41;
            long v48;
            long v50;
            long v56;
            long v59;
            long v60;

        v60.m256i_i64[0] = X.a;
        v60.m256i_i64[2] = 0x53004DB3A6E;
        v60.m256i_i32[3] = (v60.m256i_i64[0] ^ 0x42132DFB44F) >> 32;
        v60.m256i_i64[0] = 0x42132DFB44F;
        v60.m256i_i32[2] = 1;
        v60.m256i_i64[1] = new Object[v60.m256i_u32[2]];
        if (v60.m256i_i64[1] != 0) {
            *(v60.m256i_u64[1]) = *v60.m256i_i8;
            v60.m256i_i64[0] = v60.m256i_i64[2];
            *(v60.m256i_u64[2]) = *(v60.m256i_u64[1]);
            v60.m256i_i64[1] = v60.m256i_i64[3];
            v60.m256i_i64[2] = Long.valueOf(v60.m256i_u64[2]);
            v60.m256i_i32[6] = 0;
            v60.m256i_i64[2] = v60.m256i_i64[3];
            v60.m256i_i64[3] = v60.m256i_i64[2];
            v60.m256i_i64[1][0] = /*value unresolved*/ null;
            v60.m256i_i64[1] = 0x2C9A8182F917A715;
            v60.m256i_i64[2] = v60.m256i_i64[0] ^ 0x11136048E21;
            if (((int)(NativeSupport.raw(60119, v59))) == 0) {
                v24 = Object.lookup();
                return false;
                v26 = new Class[3];
                v26[0] = MethodHandles.Lookup.class;
                v26[1] = String.class;
                v26[2] = MethodType.class;
                v33 = MethodType.methodType();
                return false;
                v24.findStatic();
                v41 = new Class[3];
                v41[0] = Object.class;
                v41[1] = Long.TYPE;
                v41[2] = Long.TYPE;
                v48 = MethodType.methodType();
                v50 = new Object[3];
                v50[0] = v24;
                v50[1] = "U";
                v50[2] = v48;
                v59 = InternalUtil.invokeMethodHandle();
                v59 = InternalUtil.spreadOf();
                v56 = NewGlobalRef(v59);
                v59 = sub_46EF4360ED20(env, 60119, v56);
            }
            v13 = new Object[3];
            v13[0] = v60.m256i_i64[0];
            v16 = Long.valueOf();
            v13[1] = v16;
            v17 = Long.valueOf();
            v13[2] = v17;
            v21 = InternalUtil.invokeSpread();
            v60.m256i_i32[0] = (int)(v21.booleanValue());
        }
    }

    public X(int arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef42d02070  (([Ljava/lang/Object;)J)
    // lift confidence: low
     long f(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v40;
            long v42;
            long v49;
            long v57;
            long v63;
            long v66;
            long v68;
            long v74;
            int v75;
            long v82;
            int v83;
            long v91;
            long v93;
            long v95;
            long v99;
            long v102;
            long v108;
            long v111;
            long v113;
            long v118;
            long v119;
            long v123;
            long v124;
            long v128;
            long v129;
            long v132;
            long v135;
            long v136;
            long v142;
            long v143;
            long v147;
            long v149;
            long v151;
            long v158;
            long v163;
            long v172;
            long v174;
            long v180;
            long v182;
            long v183;
            long v186;
            long v189;
            long v193;
            long v195;
            long v201;
            long v202;
            long v207;
            long v209;
            long v212;
            long v213;
            long v216;
            long v217;
            long v223;
            long v224;
            long v228;
            long v230;
            long v231;
            long v233;
            long v236;
            long v240;
            long v242;
            long v248;
            long v249;
            long v254;
            long v256;
            long v259;
            long v260;
            long v263;
            long v269;
            long v270;
            long v274;
            long v276;
            long v278;
            long v285;
            long v287;
            long v293;
            long v294;
            long v299;
            long v301;
            long v304;
            long v305;
            long v307;
            long v308;
            long v313;
            long v315;
            long v317;
            long v319;
            long v322;
            long v325;
            long v333;
            long v339;
            long v341;
            long v347;
            long v349;
            long v355;
            long v359;
            long v365;
            long v369;
            long v375;
            long v380;
            long v382;
            long v384;
            long v389;
            long v390;
            long v391;
            long v392;
            long v396;

        v390.m256i_i64[0] = arg0;
        v390.m256i_i32[2] = 0;
        if (arg0.length <= 0) {
            // goto LABEL_140;
        }
        v390.m256i_i64[0] = arg0[0];
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_140;
        }
        if (v390.m256i_i64[0] != 0) {
            v390.m256i_i64[0] = v390.m256i_i64[0].longValue();
            v15 = X.a ^ v390.m256i_i64[0];
            v390.m256i_i64[1] = 0x401420AAB04A;
            v390.m256i_i64[0] = v15;
            if (((int)(NativeSupport.raw(60122, v392))) == 0) {
                v40 = Object.lookup();
                return 0L;
                v42 = new Class[3];
                v42[0] = MethodHandles.Lookup.class;
                v42[1] = String.class;
                v42[2] = MethodType.class;
                v49 = MethodType.methodType();
                v40.findStatic();
                v57 = new Class[2];
                v63 = GetStaticObjectField(Long.class);
                v57[0] = v63;
                v57[1] = Long.TYPE;
                v66 = MethodType.methodType();
                v68 = new Object[3];
                v68[0] = v40;
                v68[1] = "U";
                v68[2] = v66;
                v392 = InternalUtil.invokeMethodHandle();
                v392 = InternalUtil.spreadOf();
                v74 = NewGlobalRef(v392);
                v392 = sub_46EF4360ED20(a1, 60122, v74);
            }
            v17 = new Object[2];
            v22 = Long.valueOf();
            v17[0] = v22;
            v23 = Long.valueOf();
            v17[1] = v23;
            v27 = InternalUtil.invokeSpread();
            v389 = v27.intValue();
            v390.m256i_i64[0] = Bm.e();
            if (((int)v389) != 0) {
                // label LABEL_28:
                v390.m256i_i64[0] = v390.m256i_i64[0];
                if (self == 0) {
                }
                self.N = v390.m256i_i64[0];
                // goto LABEL_32;
            }
            v390.m256i_i64[0] = v15;
            v390.m256i_i64[1] = 1;
            if (v15 < 2) {
                v75 = -(v15 != 1);
            }
            v390.m256i_i32[0] = v75;
            if (v15 < 2) {
                // label LABEL_69:
                v390.m256i_i64[0] = self;
                if (self == 0) {
                    v102 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_350;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_123;
                    }
                }
                if (X.class == 0) {
                    // goto LABEL_123;
                }
                if (self.i == 0) {
                    // goto LABEL_123;
                }
                v390.m256i_i32[0] = v390.m256i_i64[0].i;
                if (NativeSupport.hasException()) {
                    // goto LABEL_123;
                }
                v390.m256i_i64[1] = v15 ^ 0x401420AAB04A;
                *(v390.m256i_u64[1]) = *v390.m256i_i8;
                v390.m256i_i64[0] = v390.m256i_i64[2];
                v390.m256i_i32[4] = 2;
                if (Object.class == 0) {
                    // goto LABEL_123;
                }
                v390.m256i_i64[2] = new Object[v390.m256i_u32[4]];
                if (v390.m256i_i64[2] == 0) {
                    // goto LABEL_123;
                }
                v390.m256i_i64[1] = v390.m256i_i64[2];
                v390.m256i_i64[3] = v390.m256i_i64[1];
                if (Integer.class == 0) {
                    // goto LABEL_123;
                }
                if (Integer.class == 0) {
                    // goto LABEL_123;
                }
                v82 = env;
                if (Integer.valueOf == 0) {
                    // goto LABEL_351;
                }
                v390.m256i_i64[3] = NativeSupport.raw(a1, Integer.class, Integer.valueOf, v390.m256i_u64[3]);
                if (NativeSupport.hasException()) {
                    // goto LABEL_123;
                }
                v391 = 1;
                v83 = *(v390.m256i_u64[2]);
                v390.m256i_i64[3] = v391;
                v391 = *((v83) + 1);
                if (v390.m256i_i64[2] != 0) {
                    v83[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_123;
                    }
                    *(v390.m256i_u64[1]) = *v390.m256i_i8;
                    v390.m256i_i64[0] = v390.m256i_i64[2];
                    *(v390.m256i_u64[2]) = *(v390.m256i_u64[1]);
                    v390.m256i_i64[1] = v390.m256i_i64[3];
                    if (Long.class == 0) {
                        // goto LABEL_123;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_123;
                    }
                    v82 = env;
                    if (Long.valueOf == 0) {
                        // goto LABEL_351;
                    }
                    v390.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v390.m256i_u64[2]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_123;
                    }
                    v390.m256i_i32[6] = 0;
                    v390.m256i_i64[2] = v390.m256i_i64[3];
                    v390.m256i_i64[3] = v390.m256i_i64[2];
                    v390.m256i_i64[1][0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_123;
                    }
                    v390.m256i_i64[1] = 0xA09D12669BBA7B66;
                    v390.m256i_i64[2] = v15;
                    if (((int)(NativeSupport.raw(60128, v392))) != 0) {
                        // goto LABEL_87;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_123;
                    }
                    if (lookup == 0) {
                        // goto LABEL_123;
                    }
                    v317 = Object.lookup();
                    // goto LABEL_123;
                    v82 = env;
                    if (Class.class == 0) {
                        // goto LABEL_351;
                    }
                    v319 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v82 = env;
                    // label LABEL_351:
                    v108 = NativeSupport.raw(a1);
                    // goto LABEL_124;
                    NativeSupport.raw(a1, v319, 2, v322);
                    if (methodType == 0) {
                        // goto LABEL_123;
                    }
                    v325 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_123;
                    }
                    // goto LABEL_123;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_123;
                    }
                    v287 = env;
                    NativeSupport.raw(a1, "a");
                    v396 = v317.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_123;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_123;
                    }
                    v102 = env;
                    NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v82 = env;
                    v333 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v82 = env;
                    NativeSupport.raw(a1, v333, 0, Object.class);
                    v333[1] = Long.TYPE;
                    v333[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_123;
                    }
                    v339 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_123;
                    }
                    v82 = env;
                    v341 = NativeSupport.raw(a1, 3, Object.class, 0, v333, v325);
                    v341[0] = v317;
                    v341[1] = "U";
                    v341[2] = v339;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_123;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_123;
                    }
                    v392 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_123;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_123;
                    }
                    v392 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_123;
                    }
                    v347 = NewGlobalRef(v392);
                    v392 = sub_46EF4360ED20(a1, 60128, v347);
                    // label LABEL_87:
                    v82 = env;
                    v91 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v91[0] = v390.m256i_i64[0];
                    if (Long.class == 0) {
                        // goto LABEL_123;
                    }
                    v93 = Long.valueOf();
                    v91[1] = v93;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_123;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_123;
                    }
                    v95 = Long.valueOf();
                    v91[2] = v95;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_123;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_123;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_123;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_123;
                    }
                    v99 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_123;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_123;
                    }
                    if (self.longValue == 0) {
                        // goto LABEL_123;
                    }
                    v390.m256i_i64[0] = v99.longValue();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_123;
                    }
                    // label LABEL_102:
                    self.D = v390.m256i_i64[0];
                    // goto LABEL_28;
                    // goto LABEL_123;
                    v102 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_102;
                    // label LABEL_123:
                    v108 = NativeSupport.exceptionOccurred();
                    // goto LABEL_124;
                    // goto LABEL_350;
                    // goto LABEL_351;
                    // goto LABEL_351;
                    // label LABEL_350:
                    v108 = NativeSupport.raw(a1);
                    // goto LABEL_124;
                    // label LABEL_352:
                    v108 = NativeSupport.raw(a1);
                    // label LABEL_124:
                    v111 = env;
                    if ((NativeSupport.raw(a1, v108, Pl.class)) != 0) {
                        // label LABEL_126:
                        // goto LABEL_127;
                    }
                    // label LABEL_310:
                    v124 = env;
                    // goto LABEL_311;
                    // label LABEL_278:
                    NativeSupport.raw(a1);
                    // goto LABEL_310;
                }
                // label LABEL_313:
                v102 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_123;
                // goto LABEL_350;
            }
            // goto LABEL_110;
            v128 = env;
            if (NullPointerException.class == 0) {
                v129 = NativeSupport.raw(a1);
                // label LABEL_146:
                v132 = env;
                if (Pl.class == 0) {
                    // goto LABEL_308;
                }
                if ((NativeSupport.raw(a1, v129, Pl.class)) == 0) {
                    if ((v129 instanceof Pl) == 0) {
                        // goto LABEL_310;
                    }
                    // label LABEL_222:
                    // goto LABEL_223;
                }
                v390.m256i_i64[0] = 0xA09C54F0CE9B935D;
                v390.m256i_i64[1] = v15;
                if (((int)(NativeSupport.raw(60124, v392))) != 0) {
                    // label LABEL_149:
                    v135 = env;
                    v136 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v136[0] = v129;
                    v142 = Long.valueOf();
                    v136[1] = v142;
                    v143 = Long.valueOf();
                    v136[2] = v143;
                    v147 = InternalUtil.invokeSpread();
                    if (v147 != 0) {
                        Throw();
                    } else {
                        v313 = env;
                        if (NullPointerException.class == 0) {
                            v183 = NativeSupport.raw(a1);
                            // goto LABEL_220;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_195;
                    // goto LABEL_219;
                }
                // label LABEL_195:
                v183 = NativeSupport.exceptionOccurred();
                // label LABEL_220:
                v111 = env;
                if (Pl.class == 0) {
                    // goto LABEL_278;
                }
                if ((NativeSupport.raw(a1, v183, Pl.class)) == 0) {
                    // goto LABEL_310;
                }
                // goto LABEL_222;
                v135 = env;
                if (Class.class == 0) {
                    // goto LABEL_219;
                }
                v186 = NativeSupport.raw(a1, 3, Class.class, 0);
                v135 = env;
                // label LABEL_219:
                v183 = NativeSupport.raw(a1);
                // goto LABEL_220;
                NativeSupport.raw(a1, v186, 2, v189);
                if (methodType == 0) {
                    // goto LABEL_195;
                }
                v193 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_195;
                }
                // goto LABEL_195;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_195;
                }
                v195 = env;
                if (self.findStatic == 0) {
                    v183 = NativeSupport.raw(a1);
                    // goto LABEL_220;
                }
                v380 = NativeSupport.raw(a1, "a");
                v182.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_195;
                }
                if (Pl.class == 0) {
                    // goto LABEL_319;
                }
                v201 = env;
                v202 = NativeSupport.raw(a1, 3, Class.class, 0, v380, v193);
                v201 = env;
                NativeSupport.raw(a1, v202, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_218;
                }
                v207 = env;
                if (Long.TYPE == 0) {
                    v213 = NativeSupport.raw(a1);
                    // goto LABEL_364;
                }
                v209 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v202[1] = v209;
                v202[2] = Long.TYPE;
                // label LABEL_218:
                // label LABEL_364:
                if ((v213 instanceof Pl) == 0) {
                    // goto LABEL_387;
                }
                // label LABEL_223:
                v390.m256i_i64[0] = 0xA09C54F0CE9B935D;
                v390.m256i_i64[1] = v15;
                if (((int)(NativeSupport.raw(60126, v392))) != 0) {
                    // goto LABEL_224;
                }
                // label LABEL_240:
                v231 = NativeSupport.exceptionOccurred();
                // label LABEL_261:
                v111 = env;
                if (Pl.class == 0) {
                    // goto LABEL_278;
                }
                if ((NativeSupport.raw(a1, v231, Pl.class)) == 0) {
                    // goto LABEL_310;
                }
                // goto LABEL_263;
                v216 = env;
                if (Class.class == 0) {
                    // goto LABEL_260;
                }
                v233 = NativeSupport.raw(a1, 3, Class.class, 0);
                v216 = env;
                // label LABEL_260:
                v231 = NativeSupport.raw(a1);
                // goto LABEL_261;
                NativeSupport.raw(a1, v233, 2, v236);
                if (methodType == 0) {
                    // goto LABEL_240;
                }
                v240 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_240;
                }
                // goto LABEL_240;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_240;
                }
                v242 = env;
                if (self.findStatic == 0) {
                    v231 = NativeSupport.raw(a1);
                    // goto LABEL_261;
                }
                v382 = NativeSupport.raw(a1, "a");
                v230.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_240;
                }
                v248 = env;
                v249 = NativeSupport.raw(a1, 3, Class.class, 0, v382, v240);
                v248 = env;
                NativeSupport.raw(a1, v249, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_259;
                }
                v254 = env;
                if (Long.TYPE == 0) {
                    v260 = NativeSupport.raw(a1);
                    // goto LABEL_375;
                }
                v256 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v249[1] = v256;
                v249[2] = Long.TYPE;
                // label LABEL_259:
                // label LABEL_375:
                if ((v260 instanceof Pl) == 0) {
                    // goto LABEL_387;
                }
                // label LABEL_264:
                v390.m256i_i64[0] = 0xA09C54F0CE9B935D;
                v390.m256i_i64[1] = v15;
                if (((int)(NativeSupport.raw(60127, v392))) != 0) {
                    // label LABEL_265:
                    v82 = env;
                    if (Object.class == 0) {
                        // goto LABEL_351;
                    }
                    v263 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v263[0] = v260;
                    if (Long.class == 0) {
                        // goto LABEL_123;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_123;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_123;
                    }
                    v269 = Long.valueOf();
                    v263[1] = v269;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_123;
                    }
                    v270 = Long.valueOf();
                    v263[2] = v270;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_123;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_123;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_123;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_123;
                    }
                    v274 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_123;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_123;
                    }
                    if (v274 != 0) {
                        Throw();
                        // goto LABEL_123;
                    }
                    // goto LABEL_313;
                }
                if (Object.class == 0) {
                    // goto LABEL_123;
                }
                if (lookup == 0) {
                    // goto LABEL_123;
                }
                v276 = Object.lookup();
                // goto LABEL_123;
                v82 = env;
                if (Class.class == 0) {
                    // goto LABEL_351;
                }
                v278 = NativeSupport.raw(a1, 3, Class.class, 0);
                v82 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_351;
                }
                NativeSupport.raw(a1, v278, 0, MethodHandles.Lookup.class);
                v82 = env;
                if (String.class == 0) {
                    // goto LABEL_351;
                }
                NativeSupport.raw(a1, v278, 1, String.class);
                v82 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_351;
                }
                NativeSupport.raw(a1, v278, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_123;
                }
                v285 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_123;
                }
                // goto LABEL_123;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_123;
                }
                v287 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_352;
                }
                v384 = NativeSupport.raw(a1, "a");
                v276.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_123;
                }
                v293 = env;
                v294 = NativeSupport.raw(a1, 3, Class.class, 0, v384, v285);
                v293 = env;
                NativeSupport.raw(a1, v294, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_300:
                    v305 = NativeSupport.exceptionOccurred();
                    // goto LABEL_385;
                }
                v299 = env;
                if (Long.TYPE == 0) {
                    v305 = NativeSupport.raw(a1);
                    // goto LABEL_385;
                }
                v301 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v294[1] = v301;
                v294[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_300;
                }
                v304 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_300;
                }
                v293 = env;
                v369 = NativeSupport.raw(a1, 3, Object.class, 0, v294);
                v369[0] = v276;
                v369[1] = "U";
                v369[2] = v304;
                v392 = InternalUtil.invokeMethodHandle();
                v392 = InternalUtil.spreadOf();
                v375 = NewGlobalRef(v392);
                v392 = sub_46EF4360ED20(a1, 60127, v375);
                // goto LABEL_265;
                // goto LABEL_300;
                v305 = NativeSupport.raw(a1);
                // label LABEL_385:
                if ((v305 instanceof Pl) != 0) {
                    // label LABEL_127:
                    v390.m256i_i64[0] = 0xA09C54F0CE9B935D;
                    v390.m256i_i64[1] = v15;
                    if (((int)(NativeSupport.raw(60130, v392))) == 0) {
                        v149 = Object.lookup();
                        return 0L;
                        v151 = new Class[3];
                        v151[0] = MethodHandles.Lookup.class;
                        v151[1] = String.class;
                        v151[2] = MethodType.class;
                        v158 = MethodType.methodType();
                        return 0L;
                        v149.findStatic();
                        return 0L;
                        v163 = new Class[3];
                        v163[0] = Object.class;
                        v163[1] = Long.TYPE;
                        v163[2] = Long.TYPE;
                        v172 = MethodType.methodType();
                        v174 = new Object[3];
                        v174[0] = v149;
                        v174[1] = "U";
                        v174[2] = v172;
                        v392 = InternalUtil.invokeMethodHandle();
                        v392 = InternalUtil.spreadOf();
                        v180 = NewGlobalRef(v392);
                        v392 = sub_46EF4360ED20(a1, 60130, v180);
                    }
                    v113 = new Object[3];
                    v113[0] = v305;
                    v118 = Long.valueOf();
                    v113[1] = v118;
                    v119 = Long.valueOf();
                    v113[2] = v119;
                    v123 = InternalUtil.invokeSpread();
                    if (v123 != 0) {
                        v124 = env;
                        // label LABEL_311:
                        NativeSupport.raw(a1);
                        return 0L;
                    }
                    // goto LABEL_139;
                }
                // label LABEL_387:
                v124 = env;
                // goto LABEL_311;
                // goto LABEL_319;
                v248 = env;
                v359 = NativeSupport.raw(a1, 3, Object.class, 0, v249);
                v359[0] = v230;
                v359[1] = "U";
                v359[2] = v259;
                v392 = InternalUtil.invokeMethodHandle();
                v392 = InternalUtil.spreadOf();
                v365 = NewGlobalRef(v392);
                v392 = sub_46EF4360ED20(a1, 60126, v365);
                // label LABEL_224:
                v216 = env;
                v217 = NativeSupport.raw(a1, 3, Object.class, 0);
                v217[0] = v123;
                v223 = Long.valueOf();
                v217[1] = v223;
                v224 = Long.valueOf();
                v217[2] = v224;
                v228 = InternalUtil.invokeSpread();
                if (v228 != 0) {
                    Throw();
                } else {
                    v315 = env;
                    if (NullPointerException.class == 0) {
                        v231 = NativeSupport.raw(a1);
                        // goto LABEL_261;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_240;
                // goto LABEL_260;
                // goto LABEL_259;
                v260 = NativeSupport.raw(a1);
                // goto LABEL_375;
                // label LABEL_319:
                NativeSupport.exceptionOccurred();
                // goto LABEL_309;
                v201 = env;
                v349 = NativeSupport.raw(a1, 3, Object.class, 0, v202);
                v349[0] = v182;
                v349[1] = "U";
                v349[2] = v212;
                v392 = InternalUtil.invokeMethodHandle();
                v392 = InternalUtil.spreadOf();
                v355 = NewGlobalRef(v392);
                v392 = sub_46EF4360ED20(a1, 60124, v355);
                // goto LABEL_149;
                // goto LABEL_218;
                v213 = NativeSupport.raw(a1);
                // goto LABEL_364;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_110:
            v390.m256i_i64[0] = 0;
            if (v228.D == 0) {
                // label LABEL_120:
                // goto LABEL_69;
            }
            v390.m256i_i32[0] = v389;
            if (v389 != 0) {
                // goto LABEL_33;
            }
            // goto LABEL_116;
            v307 = env;
            if (NullPointerException.class == 0) {
                v308 = NativeSupport.raw(a1);
                // label LABEL_304:
                v132 = env;
                if ((NativeSupport.raw(a1, v308, Pl.class)) == 0) {
                    if ((v308 instanceof Pl) != 0) {
                        // goto LABEL_126;
                    }
                    // goto LABEL_310;
                }
                // label LABEL_263:
                // goto LABEL_264;
                // label LABEL_308:
                NativeSupport.raw(a1);
                // label LABEL_309:
                // goto LABEL_310;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_116:
            v390.m256i_i64[0] = v390.m256i_i64[0];
            if (v308.N == v390.m256i_i64[0]) {
                // label LABEL_32:
                // label LABEL_33:
                return 0L;
            }
            // goto LABEL_120;
            v308 = NativeSupport.exceptionOccurred();
            // goto LABEL_304;
            v129 = NativeSupport.exceptionOccurred();
            // goto LABEL_146;
        }
        // label LABEL_139:
        // label LABEL_140:
    }

    // native EA: 0x46ef42d06700  ((La/TU;La/TU;)La/TU;)
    // lift confidence: low
    public TU h(TU arg0, TU arg1) {
            long v12;
            long v13;
            long v18;
            long v21;
            long v27;
            long v28;
            long v29;
            long v32;
            long v35;
            long v40;
            long v41;
            long v44;
            long v47;
            long v52;
            long v58;
            long v61;
            long v68;
            long v70;
            long v76;
            long v79;
            long v85;
            long v92;
            long v95;
            long v104;
            long v106;
            long v110;
            long v114;
            long v117;
            long v122;
            long v123;
            long v127;
            long v130;
            long v135;
            long v136;
            long v140;
            long v146;
            long v154;
            long v159;
            long v160;
            long v165;
            long v166;
            long v167;
            long v168;
            int v169;
            long v170;
            int v171;
            long v175;
            long v176;
            long v178;
            long v180;
            long v187;
            long v195;
            long v202;
            long v204;
            long v210;
            long v212;
            long v215;
            long v216;
            long v220;
            int v222;
            long v224;
            long v227;
            long v229;
            long v231;
            long v232;
            long v239;
            long v241;
            long v245;
            long v249;
            long v251;
            long v257;
            long v260;
            long v262;
            long v268;
            long v270;
            long v276;
            long v277;
            long v283;
            long v284;
            long v288;
            long v291;
            long v294;
            long v299;
            long v305;
            long v308;
            long v317;
            long v319;
            long v323;
            long v325;
            long v327;
            long v330;
            long v335;
            long v344;
            long v353;
            long v355;
            long v359;
            long v362;
            long v365;
            long v367;
            long v369;
            long v376;
            long v381;
            long v390;
            long v392;
            long v398;
            long v400;
            long v405;
            long v406;
            long v410;
            long v411;
            long v415;
            long v425;
            long v426;
            Object[] v428 = new Object[11];
            long v429;

        v12 = X.a ^ 0x4EF7F825C827;
        v13 = new float[2];
        if (v13 != 0) {
            v18 = Long.valueOf(X.a ^ 0x568F202DA09B);
        // [invalid target] X.a ^ 0x568F202DA09B[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(60129, v425))) == 0) {
                v426 = Object.lookup();
                v44 = new Class[3];
                v47 = env;
                NativeSupport.raw(a1, v44, 0, MethodHandles.Lookup.class);
                v44[1] = String.class;
                v44[2] = MethodType.class;
                v52 = MethodType.methodType();
                v429 = v426.findStatic();
                v58 = new Class[3];
                v61 = env;
                NativeSupport.raw(a1, v58, 0, Object.class);
                v58[1] = Long.TYPE;
                v58[2] = Long.TYPE;
                v68 = MethodType.methodType();
                v70 = new Object[3];
                v70[0] = v426;
                v70[1] = "\u00f0";
                v70[2] = v68;
                v425 = InternalUtil.invokeMethodHandle();
                v425 = InternalUtil.spreadOf();
                v76 = NewGlobalRef(v425);
                v425 = sub_46EF4360ED20(a1, 60129, v76);
            }
            v21 = new Object[3];
            v21[0] = arg0;
            v27 = Long.valueOf();
            v28 = env;
            NativeSupport.raw(a1, v21, 1, v27);
            v29 = Long.valueOf();
            v21[2] = v29;
            v32 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(60132, v425))) == 0) {
                v426 = Object.lookup();
                return null;
                v79 = new Class[3];
                v79[0] = MethodHandles.Lookup.class;
                v79[1] = String.class;
                v79[2] = MethodType.class;
                v85 = MethodType.methodType();
                return null;
                v426 = v426.findStatic();
                v92 = new Class[3];
                v95 = env;
                NativeSupport.raw(a1, v92, 0, Object.class);
                v92[1] = Long.TYPE;
                v92[2] = Long.TYPE;
                v104 = MethodType.methodType();
                v106 = new Object[3];
                v106[0] = v426;
                v106[1] = "\u00f0";
                v106[2] = v104;
                v425 = InternalUtil.invokeMethodHandle();
                v425 = InternalUtil.spreadOf();
                v110 = NewGlobalRef(v425);
                v425 = sub_46EF4360ED20(a1, 60132, v110);
            }
            v35 = new Object[3];
            v35[0] = arg0;
            v40 = Long.valueOf();
            v35[1] = v40;
            v41 = Long.valueOf();
            v35[2] = v41;
            v114 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(60134, v425))) == 0) {
                v426 = Object.lookup();
                return null;
                v291 = new Class[3];
                v294 = env;
                NativeSupport.raw(a1, v291, 0, MethodHandles.Lookup.class);
                v291[1] = String.class;
                v291[2] = MethodType.class;
                v299 = MethodType.methodType();
                return null;
                v429 = v426.findStatic();
                v305 = new Class[3];
                v308 = env;
                NativeSupport.raw(a1, v305, 0, Object.class);
                v305[1] = Long.TYPE;
                v305[2] = Long.TYPE;
                v317 = MethodType.methodType();
                v319 = new Object[3];
                v319[0] = v426;
                v319[1] = "\u00f0";
                v319[2] = v317;
                v425 = InternalUtil.invokeMethodHandle();
                v425 = InternalUtil.spreadOf();
                v323 = NewGlobalRef(v425);
                v425 = sub_46EF4360ED20(a1, 60134, v323);
            }
            v117 = new Object[3];
            v117[0] = arg1;
            v122 = Long.valueOf();
            v117[1] = v122;
            v123 = Long.valueOf();
            v117[2] = v123;
            v127 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(60136, v425))) == 0) {
                v325 = Object.lookup();
                return null;
                v327 = new Class[3];
                v330 = env;
                NativeSupport.raw(a1, v327, 0, MethodHandles.Lookup.class);
                v327[1] = String.class;
                v327[2] = MethodType.class;
                v335 = MethodType.methodType();
                v426 = v325.findStatic();
                v344 = new Class[3];
                v344[0] = Object.class;
                v344[1] = Long.TYPE;
                v344[2] = Long.TYPE;
                v353 = MethodType.methodType();
                v355 = new Object[3];
                v355[0] = v325;
                v355[1] = "\u00f0";
                v355[2] = v353;
                v425 = InternalUtil.invokeMethodHandle();
                v425 = InternalUtil.spreadOf();
                v359 = NewGlobalRef(v425);
                v425 = sub_46EF4360ED20(a1, 60136, v359);
            }
            v130 = new Object[3];
            v130[0] = arg1;
            v135 = Long.valueOf();
            v130[1] = v135;
            v136 = Long.valueOf();
            v130[2] = v136;
            v140 = InternalUtil.invokeSpread();
            v146 = Long.valueOf(X.a ^ 0xC974EC360A0);
        // [invalid target] X.a ^ 0xC974EC360A0[0] = /*value unresolved*/ null;
            v154 = Long.valueOf(X.a ^ 0x4C159792F0E6);
        // [invalid target] X.a ^ 0x4C159792F0E6[0] = /*value unresolved*/ null;
            if (v13 == 0) {
                // goto LABEL_307;
            }
            *((v13) + 1)[0] = /*value unresolved*/ null;
            v159 = Double.valueOf(X.d(X.a ^ 0xC974EC360A0));
        // [invalid target] X.d(X.a ^ 0xC974EC360A0)[0] = /*value unresolved*/ null;
            v160 = v140.floatValue();
            v165 = Float.valueOf(v160);
            if ((v140.floatValue()) == 0) {
                // goto LABEL_307;
            }
            v140.floatValue()[0] = /*value unresolved*/ null;
            v166 = v127.floatValue();
            v167 = Float.valueOf(v166);
            if ((v127.floatValue()) == 0) {
                // goto LABEL_307;
            }
            v127.floatValue()[0] = /*value unresolved*/ null;
            v168 = v114.floatValue();
            v169 = v114.floatValue();
            if ((v114.floatValue()) == 0) {
                // goto LABEL_307;
            }
            v169[0] = /*value unresolved*/ null;
            v170 = v32.floatValue();
            v171 = Float.valueOf(v170);
            if ((v32.floatValue()) == 0) {
                // label LABEL_307:
                // label LABEL_359:
                return null;
            }
            v32.floatValue()[0] = /*value unresolved*/ null;
            v175 = env;
            v176 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] self.f(X.a ^ 0x568F202DA09B)[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(60138, v425))) == 0) {
                v178 = Object.lookup();
                return null;
                v180 = new Class[3];
                v180[0] = MethodHandles.Lookup.class;
                v180[1] = String.class;
                v180[2] = MethodType.class;
                v187 = MethodType.methodType();
                return null;
                v178.findStatic();
                v195 = new Class[3];
                v195[0] = Object.class;
                v195[1] = Long.TYPE;
                v195[2] = Long.TYPE;
                v202 = MethodType.methodType();
                v204 = new Object[3];
                v204[0] = v178;
                v204[1] = "U";
                v204[2] = v202;
                v425 = InternalUtil.invokeMethodHandle();
                v425 = InternalUtil.spreadOf();
                v210 = NewGlobalRef(v425);
                v425 = sub_46EF4360ED20(a1, 60138, v210);
            }
            v212 = new Object[3];
            v212[0] = self.f(X.a ^ 0x568F202DA09B);
            v215 = Long.valueOf();
            v212[1] = v215;
            v216 = Long.valueOf();
            v212[2] = v216;
            v220 = InternalUtil.invokeSpread();
            v222 = jni_558(a1);
            if ((((((int)0) >= v222) || (((int)0) < 0)) || (, v224 = GetPrimitiveArrayCritical(v13, 0), , ReleasePrimitiveArrayCritical(v13, v224, 2), , , , ((int)1) >= v13.length)) || (((int)1) < 0)) {
                v249 = env;
                NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                // goto LABEL_312;
            } else {
                v227 = GetPrimitiveArrayCritical(v13, 0);
                ReleasePrimitiveArrayCritical(v13, v227, 2);
                if (((int)(NativeSupport.raw(60139, v425))) != 0) {
                    // goto LABEL_234;
                }
                // label LABEL_312:
                v362 = NativeSupport.exceptionOccurred();
                // goto LABEL_316;
                v231 = env;
                if (Class.class == 0) {
                    // goto LABEL_314;
                }
                v232 = NativeSupport.raw(a1, 3, Class.class, 0);
                v231 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_314;
                }
                NativeSupport.raw(a1, v232, 0, MethodHandles.Lookup.class);
                v231 = env;
                if (String.class == 0) {
                    // goto LABEL_314;
                }
                NativeSupport.raw(a1, v232, 1, String.class);
                v231 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_314;
                }
                NativeSupport.raw(a1, v232, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_312;
                }
                v239 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_312;
                }
                // goto LABEL_312;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_312;
                }
                v241 = env;
                if (self.findStatic == 0) {
                    v362 = NativeSupport.raw(a1);
                    // goto LABEL_316;
                }
                v415 = NativeSupport.raw(a1, "a");
                v229.findStatic();
                // goto LABEL_312;
                v231 = env;
                if (Class.class == 0) {
                    // label LABEL_314:
                    v362 = NativeSupport.raw(a1);
                    // goto LABEL_316;
                }
                v245 = NativeSupport.raw(a1, 4, Class.class, 0, v415, v239, MethodHandles.Lookup.class, v425);
                if (Float.class == 0) {
                    // goto LABEL_312;
                }
                v249 = env;
                v251 = NativeSupport.raw(a1, Float.class, Float.TYPE);
                v245[0] = v251;
                v245[1] = Float.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_312;
                }
                v249 = env;
                v257 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v245[2] = v257;
                v245[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_312;
                }
                v260 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_312;
                }
                v231 = env;
                v262 = NativeSupport.raw(a1, 3, Object.class, 0, v245);
                v262[0] = v229;
                v262[1] = "U";
                v262[2] = v260;
                v425 = InternalUtil.invokeMethodHandle();
                v425 = InternalUtil.spreadOf();
                v268 = NewGlobalRef(v425);
                v425 = sub_46EF4360ED20(a1, 60139, v268);
                // label LABEL_234:
                v231 = env;
                v270 = NativeSupport.raw(a1, 4, Object.class, 0);
                v276 = Float.valueOf();
                v270[0] = v276;
                v277 = Float.valueOf();
                v270[1] = v277;
                v283 = Long.valueOf();
                v270[2] = v283;
                v284 = Long.valueOf();
                v270[3] = v284;
                v288 = InternalUtil.invokeSpread();
                return null;
                // goto LABEL_312;
                // goto LABEL_314;
                // goto LABEL_312;
                // goto LABEL_314;
            }
            v362 = NativeSupport.raw(a1);
            // label LABEL_316:
            v365 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v362, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(60141, v425))) == 0) {
                        v367 = Object.lookup();
                        return null;
                        v369 = new Class[3];
                        v369[0] = MethodHandles.Lookup.class;
                        v369[1] = String.class;
                        v369[2] = MethodType.class;
                        v376 = MethodType.methodType();
                        return null;
                        v367.findStatic();
                        return null;
                        v381 = new Class[3];
                        v381[0] = Object.class;
                        v381[1] = Long.TYPE;
                        v381[2] = Long.TYPE;
                        v390 = MethodType.methodType();
                        v392 = new Object[3];
                        v392[0] = v367;
                        v392[1] = "U";
                        v392[2] = v390;
                        v425 = InternalUtil.invokeMethodHandle();
                        v425 = InternalUtil.spreadOf();
                        v398 = NewGlobalRef(v425);
                        v425 = sub_46EF4360ED20(a1, 60141, v398);
                    }
                    v400 = new Object[3];
                    v400[0] = v362;
                    v405 = Long.valueOf();
                    v400[1] = v405;
                    v406 = Long.valueOf();
                    v400[2] = v406;
                    v410 = InternalUtil.invokeSpread();
                    if (v410 != 0) {
                        v411 = env;
                        // label LABEL_362:
                        NativeSupport.raw(a1);
                        return null;
                    }
                    // goto LABEL_358;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v411 = env;
            // goto LABEL_362;
        }
    }

    // native EA: 0x46ef42d0b790  ((La/TU;La/TU;DDD)I)
    // lift confidence: low
    public int j(TU arg0, TU arg1, double arg2, double arg3, double arg4) {
            long v15;
            long v20;
            long v22;
            long v24;
            long v30;
            long v31;
            long v32;
            long v35;
            double v37;
            long v39;
            long v44;
            long v45;
            long v49;
            double v51;
            long v53;
            long v58;
            long v59;
            long v63;
            double v65;
            long v67;
            long v72;
            long v73;
            long v77;
            double v79;
            long v85;
            long v87;
            long v88;
            long v89;
            long v94;
            long v95;
            long v96;
            long v100;
            long v101;
            int v106;
            long v107;
            int v108;
            long v113;
            long v114;
            long v116;
            long v118;
            long v125;
            long v133;
            long v140;
            long v142;
            long v148;
            long v150;
            long v153;
            long v154;
            long v158;
            long v163;
            long v166;
            long v171;
            long v177;
            long v180;
            long v187;
            long v189;
            long v195;
            long v198;
            long v204;
            long v211;
            long v214;
            long v223;
            long v225;
            long v229;
            long v232;
            long v235;
            long v240;
            long v246;
            long v249;
            long v258;
            long v260;
            long v264;
            long v266;
            long v268;
            long v274;
            long v281;
            long v290;
            long v292;
            long v296;
            long v306;
            long v307;
            long v308;
            Object[] v311 = new Object[12];
            long v313;

        v15 = X.a ^ 0x568F202DA09B;
        v20 = Long.valueOf(v15);
        v15[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_136;
        }
        v22 = X.a ^ 0x33BC44C97859;
        if (((int)(NativeSupport.raw(60131, v306))) == 0) {
            v313 = X.a ^ 0x33BC44C97859;
            v307 = Object.lookup();
            v163 = new Class[3];
            v166 = env;
            NativeSupport.raw(a1, v163, 0, MethodHandles.Lookup.class);
            v163[1] = String.class;
            v163[2] = MethodType.class;
            v171 = MethodType.methodType();
            v308 = v307.findStatic();
            v177 = new Class[3];
            v180 = env;
            NativeSupport.raw(a1, v177, 0, Object.class);
            v177[1] = Long.TYPE;
            v177[2] = Long.TYPE;
            v187 = MethodType.methodType();
            v189 = new Object[3];
            v189[0] = v307;
            v189[1] = "\u00f0";
            v189[2] = v187;
            v306 = InternalUtil.invokeMethodHandle();
            v306 = InternalUtil.spreadOf();
            v195 = NewGlobalRef(v306);
            v306 = sub_46EF4360ED20(a1, 60131, v195);
        }
        v24 = new Object[3];
        v24[0] = arg0;
        v30 = Long.valueOf();
        v31 = env;
        NativeSupport.raw(a1, v24, 1, v30);
        v32 = Long.valueOf();
        v24[2] = v32;
        v35 = InternalUtil.invokeSpread();
        v37 = v35.floatValue();
        if (((int)(NativeSupport.raw(60133, v306))) == 0) {
            v307 = Object.lookup();
            return 0;
            v198 = new Class[3];
            v198[0] = MethodHandles.Lookup.class;
            v198[1] = String.class;
            v198[2] = MethodType.class;
            v204 = MethodType.methodType();
            return 0;
            v307 = v307.findStatic();
            v211 = new Class[3];
            v214 = env;
            NativeSupport.raw(a1, v211, 0, Object.class);
            v211[1] = Long.TYPE;
            v211[2] = Long.TYPE;
            v223 = MethodType.methodType();
            v225 = new Object[3];
            v225[0] = v307;
            v225[1] = "\u00f0";
            v225[2] = v223;
            v306 = InternalUtil.invokeMethodHandle();
            v306 = InternalUtil.spreadOf();
            v229 = NewGlobalRef(v306);
            v306 = sub_46EF4360ED20(a1, 60133, v229);
        }
        v39 = new Object[3];
        v39[0] = arg0;
        v44 = Long.valueOf();
        v39[1] = v44;
        v45 = Long.valueOf();
        v39[2] = v45;
        v49 = InternalUtil.invokeSpread();
        v51 = v49.floatValue();
        if (((int)(NativeSupport.raw(60135, v306))) == 0) {
            v307 = Object.lookup();
            return 0;
            v232 = new Class[3];
            v235 = env;
            NativeSupport.raw(a1, v232, 0, MethodHandles.Lookup.class);
            v232[1] = String.class;
            v232[2] = MethodType.class;
            v240 = MethodType.methodType();
            return 0;
            v308 = v307.findStatic();
            v246 = new Class[3];
            v249 = env;
            NativeSupport.raw(a1, v246, 0, Object.class);
            v246[1] = Long.TYPE;
            v246[2] = Long.TYPE;
            v258 = MethodType.methodType();
            v260 = new Object[3];
            v260[0] = v307;
            v260[1] = "\u00f0";
            v260[2] = v258;
            v306 = InternalUtil.invokeMethodHandle();
            v306 = InternalUtil.spreadOf();
            v264 = NewGlobalRef(v306);
            v306 = sub_46EF4360ED20(a1, 60135, v264);
        }
        v53 = new Object[3];
        v53[0] = arg1;
        v58 = Long.valueOf();
        v53[1] = v58;
        v59 = Long.valueOf();
        v53[2] = v59;
        v63 = InternalUtil.invokeSpread();
        v65 = v63.floatValue();
        if (((int)(NativeSupport.raw(60137, v306))) == 0) {
            v266 = Object.lookup();
            return 0;
            v268 = new Class[3];
            v268[0] = MethodHandles.Lookup.class;
            v268[1] = String.class;
            v268[2] = MethodType.class;
            v274 = MethodType.methodType();
            return 0;
            v307 = v266.findStatic();
            v281 = new Class[3];
            v281[0] = Object.class;
            v281[1] = Long.TYPE;
            v281[2] = Long.TYPE;
            v290 = MethodType.methodType();
            v292 = new Object[3];
            v292[0] = v266;
            v292[1] = "\u00f0";
            v292[2] = v290;
            v306 = InternalUtil.invokeMethodHandle();
            v306 = InternalUtil.spreadOf();
            v296 = NewGlobalRef(v306);
            v306 = sub_46EF4360ED20(a1, 60137, v296);
        }
        v67 = new Object[3];
        v67[0] = arg1;
        v72 = Long.valueOf();
        v67[1] = v72;
        v73 = Long.valueOf();
        v67[2] = v73;
        v77 = InternalUtil.invokeSpread();
        v79 = v77.floatValue();
        return 0;
        v85 = Double.valueOf(arg4);
        arg4[0] = /*value unresolved*/ null;
        v87 = Double.valueOf(arg3);
        arg3[0] = /*value unresolved*/ null;
        v88 = Double.valueOf(arg2);
        arg2[0] = /*value unresolved*/ null;
        v89 = (int)v79;
        v94 = Float.valueOf(v89);
        if (((int)v79) == 0) {
            // goto LABEL_136;
        }
        // [invalid target] (int)v79[0] = /*value unresolved*/ null;
        v95 = (int)v65;
        v96 = Float.valueOf(v95);
        if (((int)v65) == 0) {
            // goto LABEL_136;
        }
        // [invalid target] (int)v65[0] = /*value unresolved*/ null;
        v100 = Long.valueOf((int)v65);
        // [invalid target] (int)v65[0] = /*value unresolved*/ null;
        v101 = (int)v51;
        v106 = (int)v51;
        if (((int)v51) == 0) {
            // goto LABEL_136;
        }
        v106[0] = /*value unresolved*/ null;
        v107 = (int)v37;
        v108 = Float.valueOf(v107);
        if (((int)v37) != 0) {
        // [invalid target] (int)v37[0] = /*value unresolved*/ null;
            v113 = env;
            v114 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
            self.f(v15)[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(60140, v306))) == 0) {
                v116 = Object.lookup();
                return 0;
                v118 = new Class[3];
                v118[0] = MethodHandles.Lookup.class;
                v118[1] = String.class;
                v118[2] = MethodType.class;
                v125 = MethodType.methodType();
                return 0;
                v116.findStatic();
                v133 = new Class[3];
                v133[0] = Object.class;
                v133[1] = Long.TYPE;
                v133[2] = Long.TYPE;
                v140 = MethodType.methodType();
                v142 = new Object[3];
                v142[0] = v116;
                v142[1] = "U";
                v142[2] = v140;
                v306 = InternalUtil.invokeMethodHandle();
                v306 = InternalUtil.spreadOf();
                v148 = NewGlobalRef(v306);
                v306 = sub_46EF4360ED20(a1, 60140, v148);
            }
            v150 = new Object[3];
            v150[0] = self.f(v15);
            v153 = Long.valueOf();
            v150[1] = v153;
            v154 = Long.valueOf();
            v150[2] = v154;
            v158 = InternalUtil.invokeSpread();
        } else {
            // label LABEL_136:
        }
    }

    // native EA: 0x46ef42d0f310  (()V)
    // lift confidence: low
    public void M() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            int v22;
            long v30;
            long v32;
            long v34;
            long v37;
            long v38;
            long v43;
            long v45;
            long v48;
            long v53;
            long v60;
            long v66;
            long v69;
            long v71;
            long v77;
            long v79;
            long v80;
            long v83;
            long v86;
            long v87;
            long v93;
            long v94;
            long v98;
            byte v100;
            long v102;
            long v103;
            long v105;
            long v108;
            long v112;
            long v114;
            long v119;
            long v120;
            long v125;
            long v127;
            long v130;
            long v131;
            long v133;
            long v135;
            long v140;
            long v141;
            long v145;
            long v146;
            long v149;
            long v151;
            long v158;
            long v163;
            long v172;
            long v174;
            long v180;
            long v182;
            long v184;
            long v191;
            long v199;
            long v206;
            long v208;
            long v214;
            long v217;
            long v219;
            long v225;
            long v228;
            long v234;

        v8 = X.a ^ 0x673029B2F0A4;
        if (((int)(NativeSupport.raw(60142, v234))) == 0) {
            v43 = Object.lookup();
            return;
            v45 = new Class[3];
            v48 = env;
            NativeSupport.raw(a1, v45, 0, MethodHandles.Lookup.class);
            v45[1] = String.class;
            v45[2] = MethodType.class;
            v53 = MethodType.methodType();
            v43.findStatic();
            v60 = new Class[2];
            v66 = GetStaticObjectField(Long.class);
            v60[0] = v66;
            v60[1] = Long.TYPE;
            v69 = MethodType.methodType();
            v71 = new Object[3];
            v71[0] = v43;
            v71[1] = "U";
            v71[2] = v69;
            v234 = InternalUtil.invokeMethodHandle();
            v234 = InternalUtil.spreadOf();
            v77 = NewGlobalRef(v234);
            v234 = sub_46EF4360ED20(a1, 60142, v77);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v22 = v20.intValue();
        if (v22 == 0) {
            // goto LABEL_24;
        }
        if (self == 0) {
            v79 = env;
            if (NullPointerException.class == 0) {
                v80 = NativeSupport.raw(a1);
                // label LABEL_75:
                v83 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v80, Pl.class)) == 0) {
                        v100 = v80 instanceof Pl;
                        // label LABEL_124:
                        if (v100 != 0) {
                            // label LABEL_126:
                            if (((int)(NativeSupport.raw(60145, v234))) == 0) {
                                v149 = Object.lookup();
                                return;
                                v151 = new Class[3];
                                v151[0] = MethodHandles.Lookup.class;
                                v151[1] = String.class;
                                v151[2] = MethodType.class;
                                v158 = MethodType.methodType();
                                return;
                                v149.findStatic();
                                return;
                                v163 = new Class[3];
                                v163[0] = Object.class;
                                v163[1] = Long.TYPE;
                                v163[2] = Long.TYPE;
                                v172 = MethodType.methodType();
                                v174 = new Object[3];
                                v174[0] = v149;
                                v174[1] = "U";
                                v174[2] = v172;
                                v234 = InternalUtil.invokeMethodHandle();
                                v234 = InternalUtil.spreadOf();
                                v180 = NewGlobalRef(v234);
                                v234 = sub_46EF4360ED20(a1, 60145, v180);
                            }
                            v135 = new Object[3];
                            v135[0] = v80;
                            v140 = Long.valueOf();
                            v135[1] = v140;
                            v141 = Long.valueOf();
                            v135[2] = v141;
                            v145 = InternalUtil.invokeSpread();
                            if (v145 == 0) {
                                return;
                            }
                            v146 = env;
                            // label LABEL_168:
                            NativeSupport.raw(a1);
                            return;
                        }
                        // label LABEL_167:
                        v146 = env;
                        // goto LABEL_168;
                    }
                    if (((int)(NativeSupport.raw(60144, v234))) != 0) {
                        // label LABEL_78:
                        v86 = env;
                        v87 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v87[0] = v80;
                        v93 = Long.valueOf();
                        v87[1] = v93;
                        v94 = Long.valueOf();
                        v87[2] = v94;
                        v98 = InternalUtil.invokeSpread();
                        if (v98 != 0) {
                            Throw();
                        } else {
                            v217 = env;
                            if (NullPointerException.class == 0) {
                                v103 = NativeSupport.raw(a1);
                                // goto LABEL_122;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_100;
                        // goto LABEL_121;
                    }
                    // label LABEL_100:
                    v103 = NativeSupport.exceptionOccurred();
                    // label LABEL_122:
                    v133 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_167;
                    }
                    v100 = NativeSupport.raw(a1, v103, Pl.class);
                    // goto LABEL_124;
                    v86 = env;
                    if (Class.class == 0) {
                        // goto LABEL_121;
                    }
                    v105 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v86 = env;
                    // label LABEL_121:
                    v103 = NativeSupport.raw(a1);
                    // goto LABEL_122;
                    NativeSupport.raw(a1, v105, 2, v108);
                    if (methodType == 0) {
                        // goto LABEL_100;
                    }
                    v112 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_100;
                    }
                    // goto LABEL_100;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_100;
                    }
                    v114 = env;
                    if (self.findStatic == 0) {
                        v103 = NativeSupport.raw(a1);
                        // goto LABEL_122;
                    }
                    v228 = NativeSupport.raw(a1, "a");
                    v102.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_100;
                    }
                    v119 = env;
                    v120 = NativeSupport.raw(a1, 3, Class.class, 0, v228, v112);
                    v119 = env;
                    NativeSupport.raw(a1, v120, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_120;
                    }
                    v125 = env;
                    if (Long.TYPE == 0) {
                        v131 = NativeSupport.raw(a1);
                        // goto LABEL_213;
                    }
                    v127 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v120[1] = v127;
                    v120[2] = Long.TYPE;
                    // label LABEL_120:
                    // label LABEL_213:
                    if ((v131 instanceof Pl) == 0) {
                        v146 = env;
                        // goto LABEL_168;
                    }
                    // goto LABEL_126;
                    v119 = env;
                    v219 = NativeSupport.raw(a1, 3, Object.class, 0, v120);
                    v219[0] = v102;
                    v219[1] = "U";
                    v219[2] = v130;
                    v234 = InternalUtil.invokeMethodHandle();
                    v234 = InternalUtil.spreadOf();
                    v225 = NewGlobalRef(v234);
                    v234 = sub_46EF4360ED20(a1, 60144, v225);
                    // goto LABEL_78;
                    // goto LABEL_120;
                    v131 = NativeSupport.raw(a1);
                    // goto LABEL_213;
                    NativeSupport.exceptionOccurred();
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_167;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_74;
            }
        }
        // label LABEL_74:
        v80 = NativeSupport.exceptionOccurred();
        // goto LABEL_75;
        if (v131 == 0) {
            return;
        }
        // label LABEL_24:
        v30 = Long.valueOf(X.a ^ 0x518FD97F7A8);
        // [invalid target] X.a ^ 0x518FD97F7A8[0] = /*value unresolved*/ null;
        v32 = Long.valueOf(self.D);
        self.D[0] = /*value unresolved*/ null;
        if (((int)(NativeSupport.raw(60147, v234))) == 0) {
            v182 = Object.lookup();
            return;
            v184 = new Class[3];
            v184[0] = MethodHandles.Lookup.class;
            v184[1] = String.class;
            v184[2] = MethodType.class;
            v191 = MethodType.methodType();
            return;
            v182.findStatic();
            v199 = new Class[3];
            v199[0] = Object.class;
            v199[1] = Long.TYPE;
            v199[2] = Long.TYPE;
            v206 = MethodType.methodType();
            v208 = new Object[3];
            v208[0] = v182;
            v208[1] = "U";
            v208[2] = v206;
            v234 = InternalUtil.invokeMethodHandle();
            v234 = InternalUtil.spreadOf();
            v214 = NewGlobalRef(v234);
            v234 = sub_46EF4360ED20(a1, 60147, v214);
        }
        v34 = new Object[3];
        v34[0] = self.D;
        v37 = Long.valueOf();
        v34[1] = v37;
        v38 = Long.valueOf();
        v34[2] = v38;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef42d11c70  (()D)
    // lift confidence: low
    public static double i() {
            long v10;
            long v18;
            long v23;
            long v25;
            long v28;
            long v29;
            long v33;
            long v36;
            long v38;
            long v45;
            long v53;
            long v60;
            long v62;
            long v68;
            Object[] v72 = new Object[10];

        v10 = Long.valueOf(0xC974EC360A0);
        0xC974EC360A0[0] = /*value unresolved*/ null;
        v18 = Double.valueOf(X.d(0xC974EC360A0));
        X.d(0xC974EC360A0)[0] = /*value unresolved*/ null;
        v23 = Long.valueOf(X.d(0xC974EC360A0));
        X.d(0xC974EC360A0)[0] = /*value unresolved*/ null;
        if (((int)(NativeSupport.raw(60143, stack))) == 0) {
            v36 = Object.lookup();
            return 0.0;
            v38 = new Class[3];
            v38[0] = MethodHandles.Lookup.class;
            v38[1] = String.class;
            v38[2] = MethodType.class;
            v45 = MethodType.methodType();
            return 0.0;
            v36.findStatic();
            v53 = new Class[3];
            v53[0] = Object.class;
            v53[1] = Long.TYPE;
            v53[2] = Long.TYPE;
            v60 = MethodType.methodType();
            v62 = new Object[3];
            v62[0] = v36;
            v62[1] = "U";
            v62[2] = v60;
            v68 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v25 = new Object[3];
        v25[0] = X.d(0xC974EC360A0);
        v28 = Long.valueOf();
        v25[1] = v28;
        v29 = Long.valueOf();
        v25[2] = v29;
        v33 = InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef42d12ac0  (([Ljava/lang/Object;)D)
    // lift confidence: low
    private static double d(Object[] arg0) {
            byte v7;
            long v14;
            long v19;
            long v20;
            long v24;
            long v27;
            long v32;
            long v33;
            long v37;
            long v40;
            long v45;
            long v46;
            long v50;
            long v57;
            long v59;
            long v66;
            long v71;
            long v77;
            long v80;
            long v82;
            long v88;
            long v90;
            long v92;
            long v98;
            long v103;
            long v106;
            long v114;
            long v116;
            long v120;
            long v122;
            long v124;
            long v130;
            long v138;
            long v141;
            long v150;
            long v152;
            long v156;
            long v165;
            long v166;

        if (arg0 == 0) {
            // label LABEL_44:
            // goto LABEL_47;
        }
        if (arg0.length <= 0) {
            // goto LABEL_47;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_47:
            return 0.0;
        }
        if (arg0[0] == 0) {
            // goto LABEL_44;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(60146, v165))) == 0) {
            v57 = Object.lookup();
            return 0.0;
            v59 = new Class[3];
            v59[0] = MethodHandles.Lookup.class;
            v59[1] = String.class;
            v59[2] = MethodType.class;
            v66 = MethodType.methodType();
            v166 = v57.findStatic();
            return 0.0;
            v71 = new Class[2];
            v77 = GetStaticObjectField(Long.class);
            v71[0] = v77;
            v71[1] = Long.TYPE;
            v80 = MethodType.methodType();
            v82 = new Object[3];
            v82[0] = v57;
            v82[1] = "U";
            v82[2] = v80;
            v165 = InternalUtil.invokeMethodHandle();
            v165 = InternalUtil.spreadOf();
            v88 = NewGlobalRef(v165);
            v165 = sub_46EF4360ED20(a1, 60146, v88);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(60148, v165))) == 0) {
            v90 = Object.lookup();
            return 0.0;
            v92 = new Class[3];
            v92[0] = MethodHandles.Lookup.class;
            v92[1] = String.class;
            v92[2] = MethodType.class;
            v98 = MethodType.methodType();
            return 0.0;
            v90.findStatic();
            return 0.0;
            v103 = new Class[3];
            v106 = env;
            NativeSupport.raw(a1, v103, 0, Object.class);
            v103[1] = Long.TYPE;
            v103[2] = Long.TYPE;
            v114 = MethodType.methodType();
            v116 = new Object[3];
            v116[0] = v90;
            v116[1] = "\u00f0";
            v116[2] = v114;
            v165 = InternalUtil.invokeMethodHandle();
            v165 = InternalUtil.spreadOf();
            v120 = NewGlobalRef(v165);
            v165 = sub_46EF4360ED20(a1, 60148, v120);
        }
        v27 = new Object[3];
        v27[0] = v24;
        v32 = Long.valueOf();
        v27[1] = v32;
        v33 = Long.valueOf();
        v27[2] = v33;
        v37 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(60149, v165))) == 0) {
            v122 = Object.lookup();
            return 0.0;
            v124 = new Class[3];
            v124[0] = MethodHandles.Lookup.class;
            v124[1] = String.class;
            v124[2] = MethodType.class;
            v130 = MethodType.methodType();
            return 0.0;
            v122.findStatic();
            v138 = new Class[3];
            v141 = env;
            NativeSupport.raw(a1, v138, 0, Object.class);
            v138[1] = Long.TYPE;
            v138[2] = Long.TYPE;
            v150 = MethodType.methodType();
            v152 = new Object[3];
            v152[0] = v122;
            v152[1] = "\u00f0";
            v152[2] = v150;
            v165 = InternalUtil.invokeMethodHandle();
            v165 = InternalUtil.spreadOf();
            v156 = NewGlobalRef(v165);
            v165 = sub_46EF4360ED20(a1, 60149, v156);
        }
        v40 = new Object[3];
        v40[0] = v37;
        v45 = Long.valueOf();
        v40[1] = v45;
        v46 = Long.valueOf();
        v40[2] = v46;
        v50 = InternalUtil.invokeSpread();
        v50.doubleValue();
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef42d14610  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef42d14620  ((JJ)I)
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
        if (X.class == 0) {
            // goto LABEL_138;
        }
        if (X.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (X.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= X.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (X.c[0] != 0) {
            // goto LABEL_7;
        }
        if (X.class == 0) {
            // goto LABEL_138;
        }
        if (X.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (X.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= X.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((X.b[0] != 0) && ((X.b[0] instanceof String) != 0)) {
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
                    v62 = ((-17) + ((v5 >> 35) & 0x7F)) + ((((-17) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = X.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (X.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = X.b[0].toCharArray();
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
                        if (X.class == 0) {
                            break;
                        }
                        if (X.c == 0) {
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
                        if (X.c == 0) {
                            // goto LABEL_135;
                        }
                        X.c[(int)v6] = v50;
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

    // native EA: 0x46ef42d154e0  (()V)
    // lift confidence: low
    private static void a() {
            long v44;
            long v46;
            long v48;
            long v50;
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
            long v83;
            long v85;
            long v94;
            long v96;
            long v98;
            long v100;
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
            long v190;
            long v191;
            long v192;
            long v193;
            long v194;
            long v195;
            long v196;
            long v197;
            long v198;
            long v199;
            long v200;
            long v201;
            long v202;
            long v203;
            long v204;
            long v205;
            long v206;
            long v207;
            long v208;
            long v209;
            long v210;
            long v211;
            long v212;
            long v213;
            long v214;
            long v215;
            long v216;
            long v217;
            long v218;
            long v219;
            long v220;
            long v221;
            long v222;
            long v223;
            Object[] v267 = new Object[3];
            Object[] v270 = new Object[4];
            Object[] v273 = new Object[4];
            Object[] v276 = new Object[4];
            Object[] v279 = new Object[4];
            Object[] v282 = new Object[4];
            Object[] v285 = new Object[4];
            Object[] v288 = new Object[3];
            Object[] v290 = new Object[3];
            Object[] v292 = new Object[4];
            Object[] v294 = new Object[4];
            Object[] v296 = new Object[8];
            Object[] v299 = new Object[4];
            Object[] v300 = new Object[4];
            Object[] v301 = new Object[8];
            Object[] v303 = new Object[8];
            Object[] v305 = new Object[8];
            Object[] v307 = new Object[8];
            Object[] v309 = new Object[8];
            Object[] v311 = new Object[8];
            Object[] v313 = new Object[6];
            Object[] v314 = new Object[6];
            Object[] v315 = new Object[6];
            Object[] v316 = new Object[6];
            Object[] v317 = new Object[6];
            Object[] v318 = new Object[6];
            Object[] v319 = new Object[6];
            Object[] v320 = new Object[11];

        if (((int)(NativeSupport.raw(60150, v223))) != 0) {
            if (X.b != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&0x51000500340018);
            v223 = v48.intern();
            v50 = NewGlobalRef(v223);
            v223 = sub_46EF4360ED20(env, 60150, v50);
            if (X.b != 0) {
                // label LABEL_7:
                X.b[0] = v223;
                if (((int)(NativeSupport.raw(60151, v222))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v52 = NativeSupport.newString(stack);
                    v222 = v52.intern();
                    v54 = NewGlobalRef(v222);
                    v222 = sub_46EF4360ED20(env, 60151, v54);
                }
                X.b[1] = v222;
                X.b[2] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(60152, v221))) != 0) {
                    if (X.c != 0) {
                        // goto LABEL_20;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v55 = NativeSupport.newString(stack);
                    v221 = v55.intern();
                    v57 = NewGlobalRef(v221);
                    v221 = sub_46EF4360ED20(env, 60152, v57);
                    if (X.c != 0) {
                        // label LABEL_20:
                        X.c[2] = v221;
                        if (((int)(NativeSupport.raw(60153, v220))) != 0) {
                        } else {
                            __rdtsc();
                            v58 = NativeSupport.newString(&0x1F002600150046);
                            v220 = v58.intern();
                            v60 = NewGlobalRef(v220);
                            v220 = sub_46EF4360ED20(env, 60153, v60);
                        }
                        X.b[3] = v220;
                        X.b[4] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(60154, v219))) != 0) {
                            if (X.c != 0) {
                                // goto LABEL_33;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v61 = NativeSupport.newString(stack);
                            v219 = v61.intern();
                            v63 = NewGlobalRef(v219);
                            v219 = sub_46EF4360ED20(env, 60154, v63);
                            if (X.c != 0) {
                                // label LABEL_33:
                                X.c[4] = v219;
                                if (((int)(NativeSupport.raw(60155, v218))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v64 = NativeSupport.newString(stack);
                                    v218 = v64.intern();
                                    v66 = NewGlobalRef(v218);
                                    v218 = sub_46EF4360ED20(env, 60155, v66);
                                }
                                X.b[5] = v218;
                                X.b[6] = Long.TYPE;
                                if (((int)(NativeSupport.raw(60156, v217))) != 0) {
                                    if (X.c != 0) {
                                        // label LABEL_46:
                                        X.c[6] = v217;
                                        if (((int)(NativeSupport.raw(60157, v216))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v70 = NativeSupport.newString(&6357035);
                                            v216 = v70.intern();
                                            v72 = NewGlobalRef(v216);
                                            v216 = sub_46EF4360ED20(env, 60157, v72);
                                        }
                                        X.b[7] = v216;
                                        if (((int)(NativeSupport.raw(60158, v215))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v73 = NativeSupport.newString(&0x53001200410063);
                                            v215 = v73.intern();
                                            v75 = NewGlobalRef(v215);
                                            v215 = sub_46EF4360ED20(env, 60158, v75);
                                        }
                                        X.b[8] = v215;
                                        if (((int)(NativeSupport.raw(60159, v214))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v76 = NativeSupport.newString(stack);
                                            v214 = v76.intern();
                                            v78 = NewGlobalRef(v214);
                                            v214 = sub_46EF4360ED20(env, 60159, v78);
                                        }
                                        X.b[9] = v214;
                                        X.b[10] = Void.TYPE;
                                        if (((int)(NativeSupport.raw(60160, v213))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v44 = NativeSupport.newString(stack);
                                            v213 = v44.intern();
                                            v46 = NewGlobalRef(v213);
                                            v213 = sub_46EF4360ED20(env, 60160, v46);
                                        }
                                        if (X.c != 0) {
                                            X.c[10] = v213;
                                            if (((int)(NativeSupport.raw(60161, v212))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v79 = NativeSupport.newString(stack);
                                                v212 = v79.intern();
                                                v81 = NewGlobalRef(v212);
                                                v212 = sub_46EF4360ED20(env, 60161, v81);
                                            }
                                            X.b[11] = v212;
                                            if (((int)(NativeSupport.raw(60162, v211))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v83 = NativeSupport.newString(&0x42000C0041007E);
                                                v211 = v83.intern();
                                                v85 = NewGlobalRef(v211);
                                                v211 = sub_46EF4360ED20(env, 60162, v85);
                                            }
                                            X.b[12] = v211;
                                            X.b[13] = Float.TYPE;
                                            if (((int)(NativeSupport.raw(60163, v210))) == 0) {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v94 = NativeSupport.newString(stack);
                                                v210 = v94.intern();
                                                v96 = NewGlobalRef(v210);
                                                v210 = sub_46EF4360ED20(env, 60163, v96);
                                            }
                                            if (X.c != 0) {
                                                X.c[13] = v210;
                                                if (((int)(NativeSupport.raw(60164, v209))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v98 = NativeSupport.newString(stack);
                                                    v209 = v98.intern();
                                                    v100 = NewGlobalRef(v209);
                                                    v209 = sub_46EF4360ED20(env, 60164, v100);
                                                }
                                                X.b[14] = v209;
                                                X.b[15] = Double.TYPE;
                                                if (((int)(NativeSupport.raw(60166, v208))) == 0) {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v109 = NativeSupport.newString(stack);
                                                    v208 = v109.intern();
                                                    v111 = NewGlobalRef(v208);
                                                    v208 = sub_46EF4360ED20(env, 60166, v111);
                                                }
                                                if (X.c != 0) {
                                                    X.c[15] = v208;
                                                    if (((int)(NativeSupport.raw(60167, v207))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v113 = NativeSupport.newString(&0x63003B002A004E);
                                                        v207 = v113.intern();
                                                        v115 = NewGlobalRef(v207);
                                                        v207 = sub_46EF4360ED20(env, 60167, v115);
                                                    }
                                                    X.b[16] = v207;
                                                    if (((int)(NativeSupport.raw(60169, v206))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v117 = NativeSupport.newString(&0x310055001E0001);
                                                        v206 = v117.intern();
                                                        v119 = NewGlobalRef(v206);
                                                        v206 = sub_46EF4360ED20(env, 60169, v119);
                                                    }
                                                    X.b[17] = v206;
                                                    if (((int)(NativeSupport.raw(60170, v205))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v121 = NativeSupport.newString(stack);
                                                        v205 = v121.intern();
                                                        v123 = NewGlobalRef(v205);
                                                        v205 = sub_46EF4360ED20(env, 60170, v123);
                                                    }
                                                    X.b[18] = v205;
                                                    if (((int)(NativeSupport.raw(60171, v204))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v125 = NativeSupport.newString(stack);
                                                        v204 = v125.intern();
                                                        v127 = NewGlobalRef(v204);
                                                        v204 = sub_46EF4360ED20(env, 60171, v127);
                                                    }
                                                    X.b[19] = v204;
                                                    if (((int)(NativeSupport.raw(60172, v203))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v129 = NativeSupport.newString(stack);
                                                        v203 = v129.intern();
                                                        v131 = NewGlobalRef(v203);
                                                        v203 = sub_46EF4360ED20(env, 60172, v131);
                                                    }
                                                    X.b[20] = v203;
                                                    if (((int)(NativeSupport.raw(60173, v202))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v133 = NativeSupport.newString(stack);
                                                        v202 = v133.intern();
                                                        v135 = NewGlobalRef(v202);
                                                        v202 = sub_46EF4360ED20(env, 60173, v135);
                                                    }
                                                    X.b[21] = v202;
                                                    if (((int)(NativeSupport.raw(60174, v201))) != 0) {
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
                                                        v137 = NativeSupport.newString(stack);
                                                        v201 = v137.intern();
                                                        v139 = NewGlobalRef(v201);
                                                        v201 = sub_46EF4360ED20(env, 60174, v139);
                                                    }
                                                    X.b[22] = v201;
                                                    if (((int)(NativeSupport.raw(60175, v200))) != 0) {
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
                                                        v141 = NativeSupport.newString(stack);
                                                        v200 = v141.intern();
                                                        v143 = NewGlobalRef(v200);
                                                        v200 = sub_46EF4360ED20(env, 60175, v143);
                                                    }
                                                    X.b[23] = v200;
                                                    if (((int)(NativeSupport.raw(60176, v199))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v145 = NativeSupport.newString(stack);
                                                        v199 = v145.intern();
                                                        v147 = NewGlobalRef(v199);
                                                        v199 = sub_46EF4360ED20(env, 60176, v147);
                                                    }
                                                    X.b[24] = v199;
                                                    if (((int)(NativeSupport.raw(60177, v198))) != 0) {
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
                                                        v149 = NativeSupport.newString(stack);
                                                        v198 = v149.intern();
                                                        v151 = NewGlobalRef(v198);
                                                        v198 = sub_46EF4360ED20(env, 60177, v151);
                                                    }
                                                    X.b[25] = v198;
                                                    if (((int)(NativeSupport.raw(60178, v197))) != 0) {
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
                                                        v197 = v153.intern();
                                                        v155 = NewGlobalRef(v197);
                                                        v197 = sub_46EF4360ED20(env, 60178, v155);
                                                    }
                                                    X.b[26] = v197;
                                                    if (((int)(NativeSupport.raw(60180, v196))) != 0) {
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
                                                        v157 = NativeSupport.newString(stack);
                                                        v196 = v157.intern();
                                                        v159 = NewGlobalRef(v196);
                                                        v196 = sub_46EF4360ED20(env, 60180, v159);
                                                    }
                                                    X.b[27] = v196;
                                                    if (((int)(NativeSupport.raw(60183, v195))) != 0) {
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
                                                        v195 = v161.intern();
                                                        v163 = NewGlobalRef(v195);
                                                        v195 = sub_46EF4360ED20(env, 60183, v163);
                                                    }
                                                    X.b[28] = v195;
                                                    if (((int)(NativeSupport.raw(60184, v194))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v165 = NativeSupport.newString(stack);
                                                        v194 = v165.intern();
                                                        v167 = NewGlobalRef(v194);
                                                        v194 = sub_46EF4360ED20(env, 60184, v167);
                                                    }
                                                    X.b[29] = v194;
                                                    if (((int)(NativeSupport.raw(60186, v193))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v169 = NativeSupport.newString(stack);
                                                        v193 = v169.intern();
                                                        v171 = NewGlobalRef(v193);
                                                        v193 = sub_46EF4360ED20(env, 60186, v171);
                                                    }
                                                    X.b[30] = v193;
                                                    if (((int)(NativeSupport.raw(60187, v192))) != 0) {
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
                                                        v173 = NativeSupport.newString(stack);
                                                        v192 = v173.intern();
                                                        v175 = NewGlobalRef(v192);
                                                        v192 = sub_46EF4360ED20(env, 60187, v175);
                                                    }
                                                    X.b[31] = v192;
                                                    if (((int)(NativeSupport.raw(60188, v191))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v177 = NativeSupport.newString(stack);
                                                        v191 = v177.intern();
                                                        v179 = NewGlobalRef(v191);
                                                        v191 = sub_46EF4360ED20(env, 60188, v179);
                                                    }
                                                    X.b[32] = v191;
                                                    if (((int)(NativeSupport.raw(60189, v190))) != 0) {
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
                                                        v181 = NativeSupport.newString(stack);
                                                        v190 = v181.intern();
                                                        v183 = NewGlobalRef(v190);
                                                        v190 = sub_46EF4360ED20(env, 60189, v183);
                                                    }
                                                    X.b[33] = v190;
                                                    if (((int)(NativeSupport.raw(60190, v189))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v185 = NativeSupport.newString(stack);
                                                        v189 = v185.intern();
                                                        v187 = NewGlobalRef(v189);
                                                        v189 = sub_46EF4360ED20(env, 60190, v187);
                                                    }
                                                    X.b[34] = v189;
                                                    return;
                                                }
        }
        }
                                        // label LABEL_174:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v67 = NativeSupport.newString(stack);
                                    v217 = v67.intern();
                                    v69 = NewGlobalRef(v217);
                                    v217 = sub_46EF4360ED20(env, 60156, v69);
                                    if (X.c != 0) {
                                        // goto LABEL_46;
                                    }
                                }
                                // goto LABEL_174;
                            }
                        }
                        // goto LABEL_174;
                    }
                }
                // goto LABEL_174;
            }
        }
        // goto LABEL_174;
    }

    // native EA: 0x46ef42d19610  ((JJ)Ljava/lang/Class;)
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

        v53 = X.a(arg0);
        v54 = v53;
        if (X.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= X.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((X.b[0] == 0) || (v15 = X.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((X.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (X.class == 0) {
            // goto LABEL_41;
        }
        if (X.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (X.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, X.class, X.c);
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
        if (X.class == 0) {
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
        if (X.class == 0) {
            // goto LABEL_41;
        }
        if (X.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, X.class, X.b);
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

    // native EA: 0x46ef42d19df0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef42d1a270  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (X.class == 0) {
            // goto LABEL_4;
        }
        if (X.a == 0) {
            // goto LABEL_4;
        }
        v30 = X.a(arg0);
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
                if (X.class == 0) {
                    // goto LABEL_4;
                }
                if (X.b == 0) {
                    // goto LABEL_4;
                }
                v30 = X.b(v30);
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

    // native EA: 0x46ef42d1a650  ((JJ)Ljava/lang/reflect/Field;)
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

        if (X.class == 0) {
            // goto LABEL_4;
        }
        if (X.a == 0) {
            // goto LABEL_4;
        }
        v150 = X.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (X.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (X.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= X.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (X.b[0] != 0) {
            v16 = X.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (X.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (X.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < X.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (X.c[0] != 0) {
                        v150 = X.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (X.c[0] != 0) {
                            v150 = X.c[0].substring(v151);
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
                            if (X.class == 0) {
                                // goto LABEL_4;
                            }
                            if (X.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = X.b(v150);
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
                            if (X.c[0] != 0) {
                                v150 = X.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (X.c[0] != 0) {
                                    v150 = X.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (X.c[0] != 0) {
                                        v150 = X.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = X.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (X.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = X.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (X.b == 0) {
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
                                                if (X.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                X.b[(int)v151] = v124;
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
                                                        if (X.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (X.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = X.b(v150);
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
                                            if (X.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = X.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(60165, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 60165, v94);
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
                                                if (((int)(NativeSupport.raw(60168, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 60168, v148);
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
                                            if (X.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = X.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = X.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (X.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (X.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = X.b(&0x4E6F6F9E6B76B);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = X.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (X.class == 0) {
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
        v108 = X.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (X.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = X.b[0].getKey();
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

    // native EA: 0x46ef42d1c660  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef42d1cde0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (X.class == 0) {
            // goto LABEL_4;
        }
        if (X.a == 0) {
            // goto LABEL_4;
        }
        v37 = X.a(arg0);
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
                if (X.class == 0) {
                    // goto LABEL_4;
                }
                if (X.b == 0) {
                    // goto LABEL_4;
                }
                v37 = X.b(v37);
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

    // native EA: 0x46ef42d1d240  ((JJ)Ljava/lang/reflect/Method;)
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

        if (X.class == 0) {
            // goto LABEL_4;
        }
        if (X.a == 0) {
            // goto LABEL_4;
        }
        v315 = X.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (X.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (X.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= X.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((X.b[0] == 0) || (v16 = X.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = X.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (X.b[0] != 0) {
                v315 = X.b[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.c == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.c.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].substring(v316);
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
        if (X.class == 0) {
            // goto LABEL_4;
        }
        if (X.b == 0) {
            // goto LABEL_4;
        }
        v315 = X.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.c[0].substring(v316);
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
                if (X.class == 0) {
                    // goto LABEL_4;
                }
                if (X.b == 0) {
                    // goto LABEL_4;
                }
                v315 = X.b(v315);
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
        if (X.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (X.a == 0) {
                // goto LABEL_4;
            }
            v315 = X.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.c[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(60179, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 60179, v105);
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
            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.c[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = X.b(&0x4E6F6F9E6B76B);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.c[0].getInterfaces();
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
                            if (X.class == 0) {
                                // goto LABEL_4;
                            }
                            if (X.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = X.b(v315);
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
                        if (X.b == 0) {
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
                        if (X.b == 0) {
                            // goto LABEL_289;
                        }
                        X.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(60181, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 60181, v172);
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
                        if (((int)(NativeSupport.raw(60182, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 60182, v197);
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
                        if (X.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = X.b[0].getName();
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
                        if (X.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = X.b[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.c[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.c[0][0];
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
                                if (((int)(NativeSupport.raw(60185, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 60185, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.c[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.c[0].toString();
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
                        if (X.class == 0) {
                            // goto LABEL_4;
                        }
                        if (X.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = X.b(&0x4E6F6F9E6B76B);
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
            if (X.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.b == 0) {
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
        if (Class.b == 0) {
            // goto LABEL_289;
        }
        Class.b[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef42d20760  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 105)) > 0x39) || (, !(_bittest64(&0x200000000000201, (int)(v139 - 105))))) {
            if (((int)v139) != 207) {
                if (X.class == 0) {
                    // goto LABEL_19;
                }
                if (X.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (X.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, X.class, X.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (X.b == 0) {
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
                v139 = NativeSupport.raw(a1, X.class, X.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (X.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, X.class, X.a, arg4);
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
                                    if (v139 == 85) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 240) {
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
        if (X.class == 0) {
            // goto LABEL_19;
        }
        if (X.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, X.class, X.c, arg4);
        v20 = env;
        if (X.b == 0) {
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
        v139 = NativeSupport.raw(a1, X.class, X.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (X.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, X.class, X.a, arg4);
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
                            case 105:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 162:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 114:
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
        if (((int)(NativeSupport.raw(60192, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 60192, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(60194, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 60194, v111);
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
        if (((int)(NativeSupport.raw(60196, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 60196, v114);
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

    // native EA: 0x46ef42d22570  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = X.a(arg0);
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

    // native EA: 0x46ef42d22bf0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_61:
            return null;
        }
        super.<init>(arg2);
        if (X.class == 0) {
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
        if (X.class == 0) {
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
        if (((int)(NativeSupport.raw(60191, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(&3080289);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 60191, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(60193, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 60193, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(60195, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 60195, v79);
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
            super.<init>(v86, X.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef42d23db0  (()V)
    // lift confidence: low
    private static void _dda6d37ad1c27cf39920fc573690cfcb() {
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
            long v66;
            long v75;
            long v76;
            long v78;
            long v82;
            long v84;
            long v86;
            long v88;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            int v99;
            int v110;
            int v112;
            int v114;
            long v116;
            int v117;
            long v119;
            int v120;
            long v122;
            int v123;
            long v125;
            int v126;
            int v128;
            int v132;
            long v133;
            int v134;
            long v135;
            int v136;
            long v137;
            int v138;
            long v139;
            int v140;
            long v141;
            int v142;
            long v143;
            int v144;
            long v145;
            int v146;
            long v147;
            int v148;
            long v154;
            long v159;
            long v161;
            int v165;
            long v167;
            long v168;
            long v170;
            long v173;
            long v175;
            long v177;
            long v179;
            long v181;
            long v183;
            long v185;
            long v187;
            int v190;
            long v191;
            long v193;
            long v195;
            long v201;
            long v206;
            long v211;
            long v216;
            long v221;
            long v226;
            long v234;
            long v235;
            long v236;
            long v237;
            long v252;
            long v254;
            long v255;
            long v256;
            long v257;
            long v258;
            long v259;
            int v289;
            Object[] v290 = new Object[2];
            Object[] v292 = new Object[2];
            Object[] v294 = new Object[4];
            Object[] v296 = new Object[4];
            Object[] v297 = new Object[19];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v234 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v234 == 0) {
            // goto LABEL_251;
        }
        v234 = v234.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Lu == 0) {
            // goto LABEL_4;
        }
        v234 = odd.Lu(v234);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (X.class == 0) {
            // goto LABEL_4;
        }
        if (X.a == 0) {
            // goto LABEL_4;
        }
        X.a = v234;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v234 = 35;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v234 = new Object[(int)v234];
        if (v234 == 0) {
            // goto LABEL_4;
        }
        if (X.b == 0) {
            // goto LABEL_4;
        }
        X.b = v234;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v234 = 35;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v234 = new String[(int)v234];
        if (v234 == 0) {
            // goto LABEL_4;
        }
        if (X.c == 0) {
            // goto LABEL_4;
        }
        X.c = v234;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (X.a == 0) {
            // goto LABEL_4;
        }
        X.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (X.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = X.a ^ 0x21134F43AD73;
        if (((int)(NativeSupport.raw(60197, v259))) != 0) {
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
            v259 = v42.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v44 = NewGlobalRef(v259);
            v24 = sub_46EF4360ED20(env, 60197, v44);
        }
        v234 = Cipher.getInstance(v24);
        v235 = (int)(((int)(v234 >>> 32)) >>> 32);
        v235 = 2;
        if (((int)(NativeSupport.raw(60198, v258))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v258 = v45.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v47 = NewGlobalRef(v258);
            v29 = sub_46EF4360ED20(env, 60198, v47);
        }
        v236.m256i_i64[0] = v29;
        v236.m256i_i64[0] = SecretKeyFactory.getInstance(v236);
        v236.m256i_i32[2] = 8;
        v33 = new byte[8];
        v236.m256i_i64[1] = v33;
        if (v33 != 0) {
            v236.m256i_i64[2] = v33;
            v236.m256i_i32[6] = 0;
            v35 = HIBYTE(X.a);
            v237 = (int)(((int)(v35 >>> 32)) >>> 32);
            v237 = (byte)v35;
            if ((v236.m256i_i32[6] >= v33.length) || (v236.m256i_i32[6] < 0)) {
                // label LABEL_254:
                // label LABEL_252:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v33, v236.m256i_u32[6], 1, v237);
            do {
                v236.m256i_i64[2] = v236.m256i_i64[1];
                v236.m256i_i32[6] = 1;
                v237 = (int)((byte)(((long)(v23 << 8)) >> 56));
                if (v236.m256i_i64[1] == 0) {
                    // goto LABEL_251;
                }
                v52 = v236.m256i_i64[1].length;
                if ((v236.m256i_i32[6] >= v52) || (v236.m256i_i32[6] < 0)) {
                    // goto LABEL_254;
                }
                NativeSupport.setByteArrayRegion(v236.m256i_i64[1], v236.m256i_u32[6], 1, v237);
                if (0 >= 0xFF) {
                    v289 = *v236.m256i_i8;
                    *v236.m256i_i8 = v289;
                } else {
                    v49 = 0 + 1;
                }
                v236.m256i_i32[4] = ++v39;
                v236.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v236.m256i_i64[2] = new DESKeySpec();
            if (v236.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v236.m256i_u64[2]) = *(v236.m256i_u64[1]);
            v236.m256i_i64[1] = v236.m256i_i64[3];
            v236.m256i_i64[2] = v236.m256i_i64[3];
            v236.m256i_i64[3] = v236.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v236.m256i_i64[2] == 0) {
                // goto LABEL_251;
            }
            super.<init>(v236.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v236.m256i_i64[0] == 0) {
                // goto LABEL_251;
            }
            v236.m256i_i64[0] = v236.m256i_i64[0].generateSecret(v236.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v59 = new IvParameterSpec();
            v236.m256i_i64[1] = v59;
            if (v59 == 0) {
                // goto LABEL_4;
            }
            v236.m256i_i64[2] = v59;
            v236.m256i_i32[6] = 8;
            v236.m256i_i64[3] = new byte[8];
            if (v236.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v236.m256i_i64[2] == 0) {
                // goto LABEL_251;
            }
            super.<init>(v236.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v234 == 0) {
                // label LABEL_251:
                // goto LABEL_252;
            }
            v234.init(v235);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v234 = 7;
            v64 = new long[7];
            if (v64 == 0) {
                // goto LABEL_4;
            }
            v234 = 0;
            if (((int)(NativeSupport.raw(60199, v257))) != 0) {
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
                v191 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v257 = v191.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v193 = NewGlobalRef(v257);
                v66 = sub_46EF4360ED20(env, 60199, v193);
            }
            v234 = sub_46EF4360F510(env, v66);
            v235 = 0;
            v236.m256i_i32[0] = 8;
            // label LABEL_84:
            if (v66 == 0) {
                // goto LABEL_251;
            }
            v234 = v66.substring(v235);
            if (((int)(NativeSupport.raw(60200, v256))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v76 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v256 = v76.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v78 = NewGlobalRef(v256);
                v75 = sub_46EF4360ED20(env, 60200, v78);
            }
            if (v234 != 0) {
                v234 = v234.getBytes(v75);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v235 = 0;
                v236.m256i_i64[0] = v234;
                v236.m256i_i32[2] = 0;
                if (v234 != 0) {
                    if ((v236.m256i_i32[2] < v234.length) && (v236.m256i_i32[2] >= 0)) {
                        v82 = GetPrimitiveArrayCritical(v234, 0);
                        v236.m256i_i32[0] = *(v82 + v236.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v234, v82, 2);
                        v236.m256i_i64[0] = ((long)v236.m256i_u32[0]) << 56;
                        v236.m256i_i64[1] = v234;
                        v236.m256i_i32[4] = 1;
                        if ((v236.m256i_i32[4] < v234.length) && (v236.m256i_i32[4] >= 0)) {
                            v84 = GetPrimitiveArrayCritical(v234, 0);
                            v236.m256i_i32[2] = *(v84 + v236.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v234, v84, 2);
                            v236.m256i_i64[2] = 2;
                            v236.m256i_i64[0] = ((long)v236.m256i_u8[8]) << 48;
                            v236.m256i_i64[1] = v234;
                            if ((v236.m256i_i32[4] < v234.length) && (v236.m256i_i32[4] >= 0)) {
                                v86 = GetPrimitiveArrayCritical(v234, 0);
                                v236.m256i_i32[2] = *(v86 + v236.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v234, v86, 2);
                                v236.m256i_i64[2] = 3;
                                v236.m256i_i64[0] = ((long)v236.m256i_u8[8]) << 40;
                                v236.m256i_i64[1] = v234;
                                if ((v236.m256i_i32[4] < v234.length) && (v236.m256i_i32[4] >= 0)) {
                                    v88 = GetPrimitiveArrayCritical(v234, 0);
                                    v236.m256i_i32[2] = *(v88 + v236.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v234, v88, 2);
                                    v236.m256i_i64[2] = 4;
                                    v236.m256i_i64[0] = ((long)v236.m256i_u8[8]) << 32;
                                    v236.m256i_i64[1] = v234;
                                    if ((v236.m256i_i32[4] < v234.length) && (v236.m256i_i32[4] >= 0)) {
                                        v90 = GetPrimitiveArrayCritical(v234, 0);
                                        v236.m256i_i32[2] = *(v90 + v236.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v234, v90, 2);
                                        v236.m256i_i64[2] = 5;
                                        v236.m256i_i64[0] = (int)(v236.m256i_i32[2] << 24);
                                        v236.m256i_i64[1] = v234;
                                        if ((v236.m256i_i32[4] < v234.length) && (v236.m256i_i32[4] >= 0)) {
                                            v92 = GetPrimitiveArrayCritical(v234, 0);
                                            v236.m256i_i32[2] = *(v92 + v236.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v234, v92, 2);
                                            v236.m256i_i64[2] = 6;
                                            v236.m256i_i64[0] = v236.m256i_u8[8] << 16;
                                            v236.m256i_i64[1] = v234;
                                            if ((v236.m256i_i32[4] < v234.length) && (v236.m256i_i32[4] >= 0)) {
                                                v94 = GetPrimitiveArrayCritical(v234, 0);
                                                v236.m256i_i32[2] = *(v94 + v236.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v234, v94, 2);
                                                v236.m256i_i64[2] = 7;
                                                v236.m256i_i64[0] = (int)(v236.m256i_i16[4] << 8);
                                                v236.m256i_i64[1] = v234;
                                                if ((v236.m256i_i32[4] < v234.length) && (v236.m256i_i32[4] >= 0)) {
                                                    v96 = GetPrimitiveArrayCritical(v234, 0);
                                                    v236.m256i_i32[2] = *(v96 + v236.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v234, v96, 2);
                                                    v236.m256i_i64[0] = v236.m256i_u8[8];
                                                    v236.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v236.m256i_u64[1]) = *v236.m256i_i8;
                                                    v236.m256i_i64[0] = v236.m256i_i64[2];
                                                    v236.m256i_i32[2] = 8;
                                                    v98 = new byte[8];
                                                    v236.m256i_i64[1] = v98;
                                                    if (v98 != 0) {
                                                        v99 = 0 + 1;
                                                        while (1) {
                                                            v252 = v234;
                                                            v236.m256i_i64[2] = v98;
                                                            v236.m256i_i32[6] = 0;
                                                            v237 = (int)(SHIBYTE(v236.m256i_u64[1]));
                                                            v110 = jni_558(env);
                                                            if (v236.m256i_i32[6] >= v110) {
                                                                // goto LABEL_254;
                                                            }
                                                            if (v236.m256i_i32[6] < 0) {
                                                                // goto LABEL_254;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v98, v236.m256i_u32[6], 1, v237, String.class);
                                                            v236.m256i_i64[2] = v236.m256i_i64[1];
                                                            v236.m256i_i32[6] = 1;
                                                            v237 = (int)(SBYTE6(v236.m256i_u64[1]));
                                                            v112 = v236.m256i_i64[1].length;
                                                            if (v236.m256i_i32[6] >= v112) {
                                                                // goto LABEL_254;
                                                            }
                                                            if (v236.m256i_i32[6] < 0) {
                                                                // goto LABEL_254;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v236.m256i_i64[1], v236.m256i_u32[6], 1, v237);
                                                            v236.m256i_i64[2] = v236.m256i_i64[1];
                                                            v236.m256i_i32[6] = 2;
                                                            v237 = (int)(SBYTE5(v236.m256i_u64[1]));
                                                            v114 = v236.m256i_i64[1].length;
                                                            if (v236.m256i_i32[6] >= v114) {
                                                                // goto LABEL_254;
                                                            }
                                                            if (v236.m256i_i32[6] < 0) {
                                                                // goto LABEL_254;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v236.m256i_i64[1], v236.m256i_u32[6], 1, v237);
                                                            v236.m256i_i64[2] = v236.m256i_i64[1];
                                                            v236.m256i_i32[6] = 3;
                                                            v116 = (int)(v236.m256i_u64[1] >>> 32);
                                                            v116 = SBYTE4(v236.m256i_u64[1]);
                                                            v117 = v236.m256i_i64[1].length;
                                                            if (v236.m256i_i32[6] >= v117) {
                                                                // goto LABEL_254;
                                                            }
                                                            if (v236.m256i_i32[6] < 0) {
                                                                // goto LABEL_254;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v236.m256i_i64[1], v236.m256i_u32[6], 1, v116);
                                                            v236.m256i_i64[2] = v236.m256i_i64[1];
                                                            v236.m256i_i32[6] = 4;
                                                            v119 = v236.m256i_u64[1] >> 24;
                                                            v119 = SBYTE3(v236.m256i_u64[1]);
                                                            v120 = v236.m256i_i64[1].length;
                                                            if (v236.m256i_i32[6] >= v120) {
                                                                // goto LABEL_254;
                                                            }
                                                            if (v236.m256i_i32[6] < 0) {
                                                                // goto LABEL_254;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v236.m256i_i64[1], v236.m256i_u32[6], 1, v119);
                                                            v236.m256i_i64[2] = v236.m256i_i64[1];
                                                            v236.m256i_i32[6] = 5;
                                                            v122 = v236.m256i_u64[1] >> 16;
                                                            v122 = SBYTE2(v236.m256i_u64[1]);
                                                            v123 = v236.m256i_i64[1].length;
                                                            if (v236.m256i_i32[6] >= v123) {
                                                                // goto LABEL_254;
                                                            }
                                                            if (v236.m256i_i32[6] < 0) {
                                                                // goto LABEL_254;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v236.m256i_i64[1], v236.m256i_u32[6], 1, v122);
                                                            v236.m256i_i64[2] = v236.m256i_i64[1];
                                                            v236.m256i_i32[6] = 6;
                                                            v125 = v236.m256i_u64[1] >> 8;
                                                            v125 = SBYTE1(v236.m256i_u64[1]);
                                                            v126 = v236.m256i_i64[1].length;
                                                            if (v236.m256i_i32[6] >= v126) {
                                                                // goto LABEL_254;
                                                            }
                                                            if (v236.m256i_i32[6] < 0) {
                                                                // goto LABEL_254;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v236.m256i_i64[1], v236.m256i_u32[6], 1, v125);
                                                            v236.m256i_i64[2] = v236.m256i_i64[1];
                                                            v236.m256i_i32[6] = 7;
                                                            v237 = (int)(((int)(v236.m256i_u64[1] >>> 32)) >>> 32);
                                                            v237 = (byte)v236.m256i_u64[1];
                                                            v128 = v236.m256i_i64[1].length;
                                                            if ((v236.m256i_i32[6] >= v128) || (v236.m256i_i32[6] < 0)) {
                                                                // goto LABEL_254;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v236.m256i_i64[1], v236.m256i_u32[6], 1, v237);
                                                            v236.m256i_i64[1] = v234;
                                                            v236.m256i_i64[2] = v236.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v236.m256i_i64[1] == 0) {
                                                                // goto LABEL_251;
                                                            }
                                                            v236.m256i_i64[1] = v236.m256i_i64[1].doFinal(v236.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v236.m256i_i32[4] = 0;
                                                            if (v236.m256i_i64[1] == 0) {
                                                                // goto LABEL_251;
                                                            }
                                                            v132 = v236.m256i_i64[1].length;
                                                            if (v236.m256i_i32[4] >= v132) {
                                                                // goto LABEL_254;
                                                            }
                                                            if (v236.m256i_i32[4] < 0) {
                                                                // goto LABEL_254;
                                                            }
                                                            v133 = GetPrimitiveArrayCritical(v236.m256i_i64[1], 0);
                                                            v236.m256i_i32[2] = *(v133 + v236.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v236.m256i_i64[1], v133, 2);
                                                            v236.m256i_i64[1] = ((long)v236.m256i_u32[2]) << 56;
                                                            v236.m256i_i64[2] = v236.m256i_i64[1];
                                                            v236.m256i_i32[6] = 1;
                                                            v134 = v236.m256i_i64[1].length;
                                                            if (v236.m256i_i32[6] >= v134) {
                                                                // goto LABEL_254;
                                                            }
                                                            if (v236.m256i_i32[6] < 0) {
                                                                // goto LABEL_254;
                                                            }
                                                            v135 = GetPrimitiveArrayCritical(v236.m256i_i64[1], 0);
                                                            v236.m256i_i32[4] = *(v135 + v236.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v236.m256i_i64[1], v135, 2);
                                                            v236.m256i_i64[3] = 2;
                                                            v236.m256i_i64[1] = ((long)v236.m256i_u8[16]) << 48;
                                                            v236.m256i_i64[2] = v236.m256i_i64[1];
                                                            v136 = v236.m256i_i64[1].length;
                                                            if (v236.m256i_i32[6] >= v136) {
                                                                // goto LABEL_254;
                                                            }
                                                            if (v236.m256i_i32[6] < 0) {
                                                                // goto LABEL_254;
                                                            }
                                                            v137 = GetPrimitiveArrayCritical(v236.m256i_i64[1], 0);
                                                            v236.m256i_i32[4] = *(v137 + v236.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v236.m256i_i64[1], v137, 2);
                                                            v236.m256i_i64[3] = 3;
                                                            v236.m256i_i64[1] = ((long)v236.m256i_u8[16]) << 40;
                                                            v236.m256i_i64[2] = v236.m256i_i64[1];
                                                            v138 = v236.m256i_i64[1].length;
                                                            if (v236.m256i_i32[6] >= v138) {
                                                                // goto LABEL_254;
                                                            }
                                                            if (v236.m256i_i32[6] < 0) {
                                                                // goto LABEL_254;
                                                            }
                                                            v139 = GetPrimitiveArrayCritical(v236.m256i_i64[1], 0);
                                                            v236.m256i_i32[4] = *(v139 + v236.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v236.m256i_i64[1], v139, 2);
                                                            v236.m256i_i64[3] = 4;
                                                            v236.m256i_i64[1] = ((long)v236.m256i_u8[16]) << 32;
                                                            v236.m256i_i64[2] = v236.m256i_i64[1];
                                                            v140 = v236.m256i_i64[1].length;
                                                            if (v236.m256i_i32[6] >= v140) {
                                                                // goto LABEL_254;
                                                            }
                                                            if (v236.m256i_i32[6] < 0) {
                                                                // goto LABEL_254;
                                                            }
                                                            v141 = GetPrimitiveArrayCritical(v236.m256i_i64[1], 0);
                                                            v236.m256i_i32[4] = *(v141 + v236.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v236.m256i_i64[1], v141, 2);
                                                            v236.m256i_i64[3] = 5;
                                                            v236.m256i_i64[1] = (int)(v236.m256i_i32[4] << 24);
                                                            v236.m256i_i64[2] = v236.m256i_i64[1];
                                                            v142 = v236.m256i_i64[1].length;
                                                            if (v236.m256i_i32[6] >= v142) {
                                                                // goto LABEL_254;
                                                            }
                                                            if (v236.m256i_i32[6] < 0) {
                                                                // goto LABEL_254;
                                                            }
                                                            v143 = GetPrimitiveArrayCritical(v236.m256i_i64[1], 0);
                                                            v236.m256i_i32[4] = *(v143 + v236.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v236.m256i_i64[1], v143, 2);
                                                            v236.m256i_i64[3] = 6;
                                                            v236.m256i_i64[1] = v236.m256i_u8[16] << 16;
                                                            v236.m256i_i64[2] = v236.m256i_i64[1];
                                                            v144 = v236.m256i_i64[1].length;
                                                            if (v236.m256i_i32[6] >= v144) {
                                                                // goto LABEL_254;
                                                            }
                                                            if (v236.m256i_i32[6] < 0) {
                                                                // goto LABEL_254;
                                                            }
                                                            v145 = GetPrimitiveArrayCritical(v236.m256i_i64[1], 0);
                                                            v236.m256i_i32[4] = *(v145 + v236.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v236.m256i_i64[1], v145, 2);
                                                            v236.m256i_i64[3] = 7;
                                                            v236.m256i_i64[1] = (int)(v236.m256i_i16[8] << 8);
                                                            v236.m256i_i64[2] = v236.m256i_i64[1];
                                                            v146 = v236.m256i_i64[1].length;
                                                            if ((v236.m256i_i32[6] >= v146) || (v236.m256i_i32[6] < 0)) {
                                                                // goto LABEL_254;
                                                            }
                                                            v147 = GetPrimitiveArrayCritical(v236.m256i_i64[1], 0);
                                                            v236.m256i_i32[4] = *(v147 + v236.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v236.m256i_i64[1], v147, 2);
                                                            v236.m256i_i64[3] = 255;
                                                            v236.m256i_i64[1] = v236.m256i_u8[16];
                                                            *(v236.m256i_u64[1]) = *v236.m256i_i8;
                                                            v236.m256i_i64[0] = v236.m256i_i64[2];
                                                            if (v49 >= 0xFF) {
                                                            } else {
                                                                v148 = v49 + 1;
                                                            }
                                                            if (v236.m256i_i32[2] != 0) {
                                                                if (v64 == 0) {
                                                                    // goto LABEL_251;
                                                                }
                                                                if ((((int)v235) >= v64.length) || (((int)v235) < 0)) {
                                                                    // goto LABEL_254;
                                                                }
                                                                SetLongArrayRegion(v64, (int)v235, 1, v236.m256i_i64[0], Cipher.class);
                                                                v234 = 8;
                                                                v235 = v252;
                                                                if (8 < ((int)v252)) {
                                                                    if (v148 == 255) {
                                                                    } else {
                                                                        v49 = v148 + 1;
                                                                    }
                                                                    v235 = 8;
                                                                    v190 = 8 + 8;
                                                                    v236.m256i_i32[0] = 8 + 8;
                                                                    // goto LABEL_84;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(60201, v255))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v159 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v255 = v159.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v161 = NewGlobalRef(v255);
                                                                    v154 = sub_46EF4360ED20(env, 60201, v161);
                                                                }
                                                                v234 = sub_46EF4360F510(env, v154);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v234 == 0) {
                                                                    // goto LABEL_251;
                                                                }
                                                                if ((((int)v154) >= v234.length) || (((int)v154) < 0)) {
                                                                    // goto LABEL_254;
                                                                }
                                                                SetLongArrayRegion(v64, (int)v154, 1, v236.m256i_i64[0], String.class);
                                                                v234 = 8;
                                                                v235 = v252;
                                                                if (8 >= ((int)v252)) {
                                                                    v236.m256i_i32[0] = 6;
                                                                    if (v64 == 0) {
                                                                        // goto LABEL_251;
                                                                    }
                                                                    if ((v236.m256i_i32[0] < v64.length) && (v236.m256i_i32[0] >= 0)) {
                                                                        v195 = GetPrimitiveArrayCritical(v64, 0);
                                                                        v235 = *(v195 + (8 * v236.m256i_i32[0]));
                                                                        ReleasePrimitiveArrayCritical(v64, v195, 2);
                                                                        if (X.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (X.k == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        X.k = (int)v235;
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v236.m256i_i32[0] = 5;
                                                                        if (v64 == 0) {
                                                                            // goto LABEL_251;
                                                                        }
                                                                        if ((v236.m256i_i32[0] < v64.length) && (v236.m256i_i32[0] >= 0)) {
                                                                            v201 = GetPrimitiveArrayCritical(v64, 0);
                                                                            v235 = *(v201 + (8 * v236.m256i_i32[0]));
                                                                            ReleasePrimitiveArrayCritical(v64, v201, 2);
                                                                            if (X.d == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            X.d = (int)v235;
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v236.m256i_i32[0] = 2;
                                                                            if (v64 == 0) {
                                                                                // goto LABEL_251;
                                                                            }
                                                                            if ((v236.m256i_i32[0] < v64.length) && (v236.m256i_i32[0] >= 0)) {
                                                                                v206 = GetPrimitiveArrayCritical(v64, 0);
                                                                                v235 = *(v206 + (8 * v236.m256i_i32[0]));
                                                                                ReleasePrimitiveArrayCritical(v64, v206, 2);
                                                                                if (X.B == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                X.B = (int)v235;
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v236.m256i_i32[0] = 1;
                                                                                if (v64 == 0) {
                                                                                    // goto LABEL_251;
                                                                                }
                                                                                if ((v236.m256i_i32[0] < v64.length) && (v236.m256i_i32[0] >= 0)) {
                                                                                    v211 = GetPrimitiveArrayCritical(v64, 0);
                                                                                    v235 = *(v211 + (8 * v236.m256i_i32[0]));
                                                                                    ReleasePrimitiveArrayCritical(v64, v211, 2);
                                                                                    if (X.K == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    X.K = (int)v235;
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v236.m256i_i32[0] = 0;
                                                                                    if (v64 == 0) {
                                                                                        // goto LABEL_251;
                                                                                    }
                                                                                    if ((v236.m256i_i32[0] < v64.length) && (v236.m256i_i32[0] >= 0)) {
                                                                                        v216 = GetPrimitiveArrayCritical(v64, 0);
                                                                                        v235 = *(v216 + (8 * v236.m256i_i32[0]));
                                                                                        ReleasePrimitiveArrayCritical(v64, v216, 2);
                                                                                        if (X.o == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        X.o = (int)v235;
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v236.m256i_i32[0] = 3;
                                                                                        if (v64 == 0) {
                                                                                            // goto LABEL_251;
                                                                                        }
                                                                                        if ((v236.m256i_i32[0] < v64.length) && (v236.m256i_i32[0] >= 0)) {
                                                                                            v221 = GetPrimitiveArrayCritical(v64, 0);
                                                                                            v235 = *(v221 + (8 * v236.m256i_i32[0]));
                                                                                            ReleasePrimitiveArrayCritical(v64, v221, 2);
                                                                                            if (X.W == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            X.W = (int)v235;
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v236.m256i_i32[0] = 4;
                                                                                            if (v64 == 0) {
                                                                                                // goto LABEL_251;
                                                                                            }
                                                                                            if ((v236.m256i_i32[0] < v64.length) && (v236.m256i_i32[0] >= 0)) {
                                                                                                v226 = GetPrimitiveArrayCritical(v64, 0);
                                                                                                v235 = *(v226 + (8 * v236.m256i_i32[0]));
                                                                                                ReleasePrimitiveArrayCritical(v64, v226, 2);
                                                                                                X.H = (int)v235;
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    // goto LABEL_254;
                                                                }
                                                                if (v148 == 255) {
                                                                    // goto LABEL_175;
                                                                }
                                                                ++v148;
                                                            }
                                                            // label LABEL_175:
                                                            v252 = 0;
                                                            v235 = 8;
                                                            v165 = 8 + 8;
                                                            v236.m256i_i32[0] = 8 + 8;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v66 == 0) {
                                                                // goto LABEL_251;
                                                            }
                                                            v234 = v66.substring(v235);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(60202, v254))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v168 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v254 = v168.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v170 = NewGlobalRef(v254);
                                                                v167 = sub_46EF4360ED20(env, 60202, v170);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v234 == 0) {
                                                                // goto LABEL_251;
                                                            }
                                                            v234 = v234.getBytes(v167);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v235 = v99;
                                                            v236.m256i_i64[0] = v234;
                                                            v236.m256i_i32[2] = 0;
                                                            if (v234 == 0) {
                                                                // goto LABEL_251;
                                                            }
                                                            if (v236.m256i_i32[2] >= v234.length) {
                                                                // goto LABEL_254;
                                                            }
                                                            if (v236.m256i_i32[2] < 0) {
                                                                // goto LABEL_254;
                                                            }
                                                            v173 = GetPrimitiveArrayCritical(v234, 0);
                                                            v236.m256i_i32[0] = *(v173 + v236.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v234, v173, 2);
                                                            v236.m256i_i64[0] = ((long)v236.m256i_u32[0]) << 56;
                                                            v236.m256i_i64[1] = v234;
                                                            v236.m256i_i32[4] = 1;
                                                            if (v236.m256i_i32[4] >= v234.length) {
                                                                // goto LABEL_254;
                                                            }
                                                            if (v236.m256i_i32[4] < 0) {
                                                                // goto LABEL_254;
                                                            }
                                                            v175 = GetPrimitiveArrayCritical(v234, 0);
                                                            v236.m256i_i32[2] = *(v175 + v236.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v234, v175, 2);
                                                            v236.m256i_i64[2] = 2;
                                                            v236.m256i_i64[0] = ((long)v236.m256i_u8[8]) << 48;
                                                            v236.m256i_i64[1] = v234;
                                                            if (v236.m256i_i32[4] >= v234.length) {
                                                                // goto LABEL_254;
                                                            }
                                                            if (v236.m256i_i32[4] < 0) {
                                                                // goto LABEL_254;
                                                            }
                                                            v177 = GetPrimitiveArrayCritical(v234, 0);
                                                            v236.m256i_i32[2] = *(v177 + v236.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v234, v177, 2);
                                                            v236.m256i_i64[2] = 3;
                                                            v236.m256i_i64[0] = ((long)v236.m256i_u8[8]) << 40;
                                                            v236.m256i_i64[1] = v234;
                                                            if (v236.m256i_i32[4] >= v234.length) {
                                                                // goto LABEL_254;
                                                            }
                                                            if (v236.m256i_i32[4] < 0) {
                                                                // goto LABEL_254;
                                                            }
                                                            v179 = GetPrimitiveArrayCritical(v234, 0);
                                                            v236.m256i_i32[2] = *(v179 + v236.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v234, v179, 2);
                                                            v236.m256i_i64[2] = 4;
                                                            v236.m256i_i64[0] = ((long)v236.m256i_u8[8]) << 32;
                                                            v236.m256i_i64[1] = v234;
                                                            if (v236.m256i_i32[4] >= v234.length) {
                                                                // goto LABEL_254;
                                                            }
                                                            if (v236.m256i_i32[4] < 0) {
                                                                // goto LABEL_254;
                                                            }
                                                            v181 = GetPrimitiveArrayCritical(v234, 0);
                                                            v236.m256i_i32[2] = *(v181 + v236.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v234, v181, 2);
                                                            v236.m256i_i64[2] = 5;
                                                            v236.m256i_i64[0] = (int)(v236.m256i_i32[2] << 24);
                                                            v236.m256i_i64[1] = v234;
                                                            if (v236.m256i_i32[4] >= v234.length) {
                                                                // goto LABEL_254;
                                                            }
                                                            if (v236.m256i_i32[4] < 0) {
                                                                // goto LABEL_254;
                                                            }
                                                            v183 = GetPrimitiveArrayCritical(v234, 0);
                                                            v236.m256i_i32[2] = *(v183 + v236.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v234, v183, 2);
                                                            v236.m256i_i64[2] = 6;
                                                            v236.m256i_i64[0] = v236.m256i_u8[8] << 16;
                                                            v236.m256i_i64[1] = v234;
                                                            if (v236.m256i_i32[4] >= v234.length) {
                                                                // goto LABEL_254;
                                                            }
                                                            if (v236.m256i_i32[4] < 0) {
                                                                // goto LABEL_254;
                                                            }
                                                            v185 = GetPrimitiveArrayCritical(v234, 0);
                                                            v236.m256i_i32[2] = *(v185 + v236.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v234, v185, 2);
                                                            v236.m256i_i64[2] = 7;
                                                            v236.m256i_i64[0] = (int)(v236.m256i_i16[4] << 8);
                                                            v236.m256i_i64[1] = v234;
                                                            if ((v236.m256i_i32[4] >= v234.length) || (v236.m256i_i32[4] < 0)) {
                                                                // goto LABEL_254;
                                                            }
                                                            v187 = GetPrimitiveArrayCritical(v234, 0);
                                                            v236.m256i_i32[2] = *(v187 + v236.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v234, v187, 2);
                                                            *v236.m256i_i8 = v236.m256i_u8[8] | ((int)v236.m256i_u64[0]);
                                                            *(v236.m256i_u64[1]) = *v236.m256i_i8;
                                                            v236.m256i_i64[0] = v236.m256i_i64[2];
                                                            v236.m256i_i32[2] = 8;
                                                            v236.m256i_i64[1] = new byte[8];
                                                            v99 = v99 + 1;
                                                            if (v236.m256i_i64[1] == 0) {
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
                    // goto LABEL_254;
                }
            }
            // goto LABEL_251;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
