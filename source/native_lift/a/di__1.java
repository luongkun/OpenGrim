package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/di
public class di {

    public static int V; // I
    public static int F; // I
    private static int t; // I
    private static int i; // I
    private static int y; // I
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public di() {
        // non-native constructor; body in original jar
    }

    public static void I(o_ arg0, int arg1, int arg2, int arg3, int arg4, int arg5, rk arg6) {
        // non-native method; body present in original jar bytecode
    }

    public static void Y(o_ arg0, int arg1, int arg2, int arg3, int arg4, int arg5, rk arg6) {
        // non-native method; body present in original jar bytecode
    }

    public static void g(o_ arg0, int arg1, int arg2, int arg3, int arg4, int arg5, rk arg6) {
        // non-native method; body present in original jar bytecode
    }

    private static int e(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    public static void e(o_ arg0, int arg1, int arg2, int arg3, int arg4, int arg5, rk arg6) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef380867a0  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private static int L(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x2, ExceptionCheck x328, ExceptionClear x54, ExceptionOccurred x162, GetArrayLength x5, GetObjectArrayElement x5, GetStaticLongField x1, GetStaticObjectField x91, IsInstanceOf x67, NewGlobalRef x31, NewObjectArray x121, NewStringUTF x62, SetObjectArrayElement x401, Throw x18, ThrowNew x21
        // no recoverable value in 0-byte assembly body; defaulted
        return 0;
    }

    public static void C(o_ arg0, int arg1, int arg2, int arg3, rk arg4) {
        // non-native method; body present in original jar bytecode
    }

    private static boolean Y(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public static void W(o_ arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, rk arg7) {
        // non-native method; body present in original jar bytecode
    }

    public static void n(o_ arg0, int arg1, int arg2, int arg3, rk arg4) {
        // non-native method; body present in original jar bytecode
    }

    public static void w(o_ arg0, int arg1, int arg2, int arg3, int arg4, rk arg5) {
        // non-native method; body present in original jar bytecode
    }

    public static void l(o_ arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, rk arg7) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef3809af10  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean T(Object[] arg0) {
        // assembly fallback; JNI calls observed: ExceptionCheck x167, ExceptionClear x27, ExceptionOccurred x65, GetArrayLength x5, GetObjectArrayElement x5, GetStaticLongField x1, GetStaticObjectField x47, IsInstanceOf x25, NewGlobalRef x15, NewObjectArray x60, NewStringUTF x30, PopLocalFrame x1, SetObjectArrayElement x202, Throw x9, ThrowNew x7
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef380a4fc0  (([Ljava/lang/Object;)D)
    // lift confidence: low
    private static double f(Object[] arg0) {
            byte v10;
            byte v19;
            int v23;
            long v31;
            long v33;
            long v38;
            long v39;
            long v43;
            long v46;
            long v47;
            long v53;
            long v54;
            long v55;
            long v61;
            long v62;
            long v66;
            long v69;
            long v71;
            long v72;
            long v78;
            long v80;
            long v84;
            long v89;
            long v91;
            long v94;
            long v96;
            long v102;
            long v104;
            long v110;
            long v111;
            long v115;
            long v117;
            long v119;
            long v122;
            long v125;
            long v133;
            long v139;
            long v142;
            long v144;
            long v150;
            long v152;
            long v158;
            long v159;
            long v163;
            long v165;
            long v171;
            long v173;
            long v180;
            long v185;
            long v191;
            long v194;
            long v196;
            long v202;
            long v204;
            long v205;
            long v206;
            long v208;
            long v211;
            long v212;
            long v218;
            long v219;
            long v223;
            long v225;
            long v226;
            long v228;
            byte v231;
            long v233;
            long v234;
            long v241;
            long v243;
            long v249;
            long v251;
            long v252;
            long v257;
            long v266;
            long v270;
            long v272;
            long v278;
            long v280;
            long v282;
            long v284;
            long v288;
            long v290;
            long v296;
            long v297;
            long v302;
            long v304;
            long v307;
            long v309;
            long v315;
            long v316;
            long v318;
            long v321;
            long v322;
            long v328;
            long v329;
            long v333;
            long v335;
            long v336;
            long v338;
            long v341;
            long v345;
            long v347;
            long v353;
            long v354;
            long v359;
            long v361;
            long v364;
            long v366;
            long v372;
            long v376;
            long v377;
            long v383;
            long v384;
            long v388;
            long v390;
            long v391;
            long v393;
            long v400;
            long v402;
            long v408;
            long v409;
            long v414;
            long v416;
            long v419;
            long v421;
            long v427;
            long v430;
            long v435;
            long v436;
            long v440;
            long v441;
            long v444;
            long v446;
            long v453;
            long v458;
            long v467;
            long v469;
            long v475;
            long v477;
            long v481;
            long v486;
            long v487;
            long v488;
            long v492;
            long v497;
            long v498;
            long v499;
            long v509;
            long v511;
            long v513;
            long v517;
            long v518;
            long v519;
            long v525;
            long v528;
            long v530;
            long v533;
            long v535;
            long v539;
            long v541;
            long v543;
            long v550;
            long v551;
            int v554;
            long v555;
            int v556;
            long v557;
            long v558;

        if (arg0 == 0) {
            // label LABEL_155:
            // goto LABEL_156;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_156;
        }
        v10 = arg0[2] instanceof Long;
        if (v10 != 0) {
            if (arg0[2] != 0) {
                if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
                    // goto LABEL_3;
                }
                if ((arg0[0] instanceof o_) != 0) {
                    if (arg0 == 0) {
                        // goto LABEL_492;
                    }
                    if ((((int)4) >= arg0.length) || (((int)4) < 0)) {
                        // goto LABEL_162;
                    }
                    v19 = arg0[4] instanceof Integer;
                    if (v19 == 0) {
                        // goto LABEL_161;
                    }
                    if (arg0[4] == 0) {
                        // goto LABEL_492;
                    }
                    v23 = arg0[4].intValue();
                    if (arg0 == 0) {
                        // goto LABEL_492;
                    }
                    if ((((int)3) >= arg0.length) || (((int)3) < 0)) {
                        // goto LABEL_162;
                    }
                    if ((arg0[3] instanceof Integer) != 0) {
                        if (arg0[3] == 0) {
                            // goto LABEL_492;
                        }
                        v556 = arg0[3].intValue();
                        if (arg0 == 0) {
                            // goto LABEL_492;
                        }
                        if ((((int)1) < arg0.length) && (((int)1) >= 0)) {
                            if ((arg0[1] instanceof Integer) != 0) {
                                if (arg0[1] != 0) {
                                    v554 = arg0[1].intValue();
                                    v31 = di.a ^ (*(arg0 + 1));
                                    if (((int)(NativeSupport.raw(54962, v551))) == 0) {
                                        v171 = Object.lookup();
                                        return 0.0;
                                        v173 = new Class[3];
                                        v173[0] = MethodHandles.Lookup.class;
                                        v173[1] = String.class;
                                        v173[2] = MethodType.class;
                                        v180 = MethodType.methodType();
                                        v557 = v171.findStatic();
                                        return 0.0;
                                        v185 = new Class[2];
                                        v191 = GetStaticObjectField(Long.class);
                                        v185[0] = v191;
                                        v185[1] = Long.TYPE;
                                        v194 = MethodType.methodType();
                                        v196 = new Object[3];
                                        v196[0] = v171;
                                        v196[1] = "\u00c9";
                                        v196[2] = v194;
                                        v551 = InternalUtil.invokeMethodHandle();
                                        v551 = InternalUtil.spreadOf();
                                        v202 = NewGlobalRef(v551);
                                        v551 = sub_46EF4360ED20(a1, 54962, v202);
                                    }
                                    v33 = new Object[2];
                                    v38 = Long.valueOf();
                                    v33[0] = v38;
                                    v39 = Long.valueOf();
                                    v33[1] = v39;
                                    v43 = InternalUtil.invokeSpread();
                                    v557 = v556 + 1;
                                    if (v43 == 0) {
                                        // label LABEL_444:
                                        return 0.0;
                                        v481 = v556 + 1;
                                        v550 = 4;
                                        v486 = Integer.valueOf();
                                        if ((v556 + 1) != 0) {
                                            v556 + 1[0] = /*value unresolved*/ null;
                                            v487 = v556 + 1;
                                            v488 = Integer.valueOf(v487);
                                            if ((v556 + 1) != 0) {
                                                v556 + 1[0] = /*value unresolved*/ null;
                                                v492 = Long.valueOf(v31 ^ 0x5DFAFB71594A);
        // [invalid target] v31 ^ 0x5DFAFB71594A[0] = /*value unresolved*/ null;
                                                v497 = Integer.valueOf(v554);
                                                if (v554 != 0) {
                                                    v554[0] = /*value unresolved*/ null;
                                                    v498 = *(arg0 + 1);
                                                    v499 = *(arg0 + 1);
                                                    if ((*(arg0 + 1)) != 0) {
                                                        v499[0] = /*value unresolved*/ null;
                                                        if (v43 == 0) {
                                                            return 0.0;
                                                        }
                                                        if ((di.x(*(arg0 + 1))) >= 1000000.0) {
                                                            return 0.0;
                                                        }
                                                        return 0.0;
                                                        v550 = 4;
                                                        v509 = Integer.valueOf(v23);
                                                        if (v23 != 0) {
                                                            v23[0] = /*value unresolved*/ null;
                                                            v511 = Integer.valueOf(v557);
                                                            if (v557 != 0) {
                                                                v557[0] = /*value unresolved*/ null;
                                                                v513 = Integer.valueOf(v554);
                                                                if (v554 != 0) {
                                                                    v554[0] = /*value unresolved*/ null;
                                                                    v517 = Long.valueOf(v31 ^ 0x3CB2E24ED7BD);
        // [invalid target] v31 ^ 0x3CB2E24ED7BD[0] = /*value unresolved*/ null;
                                                                    v518 = *(arg0 + 1);
                                                                    v519 = *(arg0 + 1);
                                                                    if ((*(arg0 + 1)) != 0) {
                                                                        v519[0] = /*value unresolved*/ null;
                                                                        return 0.0;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        // goto LABEL_492;
                                    }
                                    if (((int)(NativeSupport.raw(54963, v551))) != 0) {
                                        // goto LABEL_51;
                                    }
                                    // label LABEL_193:
                                    v205 = NativeSupport.exceptionOccurred();
                                    // goto LABEL_194;
                                    v233 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_250;
                                    }
                                    v234 = NativeSupport.raw(a1, 3, Class.class, 0);
                                    v233 = env;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_250;
                                    }
                                    NativeSupport.raw(a1, v234, 0, MethodHandles.Lookup.class);
                                    v233 = env;
                                    if (String.class == 0) {
                                        // goto LABEL_250;
                                    }
                                    NativeSupport.raw(a1, v234, 1, String.class);
                                    v233 = env;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_250;
                                    }
                                    NativeSupport.raw(a1, v234, 2, MethodType.class);
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_193;
                                    }
                                    v241 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_193;
                                    }
                                    // goto LABEL_193;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_193;
                                    }
                                    v243 = env;
                                    if (self.findStatic != 0) {
                                        NativeSupport.raw(a1, aBxes);
                                        v555 = v204.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_193;
                                        }
                                        if (Boolean.class == 0) {
                                            // goto LABEL_193;
                                        }
                                        v249 = env;
                                        v558 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                                        v233 = env;
                                        // label LABEL_250:
                                        v205 = NativeSupport.raw(a1);
                                        // goto LABEL_194;
                                        NativeSupport.raw(a1, v251, 0, v252);
                                        if (Integer.class == 0) {
                                            // goto LABEL_193;
                                        }
                                        v249 = env;
                                        v257 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                                        v251[1] = v257;
                                        v251[2] = Integer.TYPE;
                                        v251[3] = Integer.TYPE;
                                        if (Long.class == 0) {
                                            // goto LABEL_193;
                                        }
                                        v249 = env;
                                        v266 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                        v251[4] = v266;
                                        v251[5] = Long.TYPE;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_193;
                                        }
                                        v270 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_193;
                                        }
                                        v233 = env;
                                        v272 = NativeSupport.raw(a1, 3, Object.class, 0, v251, v241);
                                        v272[0] = v204;
                                        v272[1] = "\u00ef";
                                        v272[2] = v270;
                                        v551 = InternalUtil.invokeMethodHandle();
                                        v551 = InternalUtil.spreadOf();
                                        v278 = NewGlobalRef(v551);
                                        v551 = sub_46EF4360ED20(a1, 54963, v278);
                                        // label LABEL_51:
                                        v46 = env;
                                        if (Object.class == 0) {
                                            v206 = NativeSupport.raw(a1);
                                            v208 = env;
                                            if (IllegalArgumentException.class == 0) {
                                                // goto LABEL_437;
                                            }
                                            if ((NativeSupport.raw(a1, v206, IllegalArgumentException.class)) == 0) {
                                                v231 = v206 instanceof IllegalArgumentException;
                                                // label LABEL_289:
                                                if (v231 == 0) {
                                                    // goto LABEL_439;
                                                }
                                                // goto LABEL_290;
                                            }
                                            // goto LABEL_196;
                                        }
                                        v47 = NativeSupport.raw(a1, 6, Object.class, 0, v33);
                                        v47[0] = di.a(*(arg0 + 1));
                                        v53 = Integer.valueOf();
                                        v47[1] = v53;
                                        v54 = Integer.valueOf();
                                        v47[2] = v54;
                                        v55 = Integer.valueOf();
                                        v47[3] = v55;
                                        v61 = Long.valueOf();
                                        v47[4] = v61;
                                        v62 = Long.valueOf();
                                        v47[5] = v62;
                                        v66 = InternalUtil.invokeSpread();
                                        if (((int)((int)(v66.booleanValue()))) == 0) {
                                            // label LABEL_443:
                                            // goto LABEL_444;
                                        }
                                        if (((int)(NativeSupport.raw(54969, v551))) == 0) {
                                            if (Object.class == 0) {
                                                // goto LABEL_154;
                                            }
                                            if (lookup == 0) {
                                                // goto LABEL_154;
                                            }
                                            v69 = Object.lookup();
                                            // goto LABEL_154;
                                            v71 = env;
                                            if (Class.class == 0) {
                                                // goto LABEL_279;
                                            }
                                            v72 = NativeSupport.raw(a1, 3, Class.class, 0);
                                            v71 = env;
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_279;
                                            }
                                            NativeSupport.raw(a1, v72, 0, MethodHandles.Lookup.class);
                                            v71 = env;
                                            if (String.class == 0) {
                                                // goto LABEL_279;
                                            }
                                            NativeSupport.raw(a1, v72, 1, String.class);
                                            v71 = env;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_279;
                                            }
                                            NativeSupport.raw(a1, v72, 2, MethodType.class);
                                            if (MethodType.methodType == 0) {
                                                // goto LABEL_154;
                                            }
                                            v78 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_154;
                                            }
                                            // goto LABEL_154;
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_154;
                                            }
                                            v80 = env;
                                            if (self.findStatic == 0) {
                                                // goto LABEL_283;
                                            }
                                            v535 = NativeSupport.raw(a1, aBxes);
                                            v555 = v69.findStatic();
                                            // goto LABEL_154;
                                            v71 = env;
                                            if (Class.class == 0) {
                                                // goto LABEL_279;
                                            }
                                            v84 = NativeSupport.raw(a1, 3, Class.class, 0, v535, v78);
                                            v71 = env;
                                            if (Object.class == 0) {
                                                // goto LABEL_279;
                                            }
                                            NativeSupport.raw(a1, v84, 0, Object.class);
                                            if (Long.class == 0) {
                                                // goto LABEL_154;
                                            }
                                            v89 = env;
                                            if (Long.TYPE == 0) {
                                                // label LABEL_432:
                                                v165 = NativeSupport.raw(a1);
                                                // label LABEL_433:
                                                v208 = env;
                                                if ((NativeSupport.raw(a1, v165, IllegalArgumentException.class)) == 0) {
                                                    if ((v165 instanceof IllegalArgumentException) == 0) {
                                                        // goto LABEL_439;
                                                    }
                                                    // goto LABEL_384;
                                                }
                                                // label LABEL_337:
                                                // goto LABEL_338;
                                                // label LABEL_437:
                                                NativeSupport.raw(a1);
                                                // goto LABEL_438;
                                            }
                                            v91 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                            v84[1] = v91;
                                            v84[2] = Long.TYPE;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_154;
                                            }
                                            v94 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_154;
                                            }
                                            v71 = env;
                                            if (Object.class == 0) {
                                                // goto LABEL_279;
                                            }
                                            v96 = NativeSupport.raw(a1, 3, Object.class, 0, v84);
                                            v96[0] = v69;
                                            v96[1] = "\u00ef";
                                            v96[2] = v94;
                                            if (InternalUtil.class == 0) {
                                                // goto LABEL_154;
                                            }
                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                // goto LABEL_154;
                                            }
                                            v551 = InternalUtil.invokeMethodHandle();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_154;
                                            }
                                            if (InternalUtil.spreadOf == 0) {
                                                // goto LABEL_154;
                                            }
                                            v551 = InternalUtil.spreadOf();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_154;
                                            }
                                            v102 = NewGlobalRef(v551);
                                            v551 = sub_46EF4360ED20(a1, 54969, v102);
                                        }
                                        v71 = env;
                                        if (Object.class == 0) {
                                            // goto LABEL_279;
                                        }
                                        v104 = NativeSupport.raw(a1, 3, Object.class, 0);
                                        v104[0] = v165;
                                        if (Long.class == 0) {
                                            // goto LABEL_154;
                                        }
                                        if (Long.class == 0) {
                                            // goto LABEL_154;
                                        }
                                        if (Long.valueOf == 0) {
                                            // goto LABEL_154;
                                        }
                                        v110 = Long.valueOf();
                                        v104[1] = v110;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_154;
                                        }
                                        v111 = Long.valueOf();
                                        v104[2] = v111;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_154;
                                        }
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_154;
                                        }
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_154;
                                        }
                                        if (InternalUtil.invokeSpread == 0) {
                                            // goto LABEL_154;
                                        }
                                        v115 = InternalUtil.invokeSpread();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_154;
                                        }
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_154;
                                        }
                                        if (((int)(NativeSupport.raw(54972, v551))) != 0) {
                                            // goto LABEL_141;
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_154;
                                        }
                                        if (lookup == 0) {
                                            // goto LABEL_154;
                                        }
                                        v117 = Object.lookup();
                                        // goto LABEL_154;
                                        v71 = env;
                                        if (Class.class == 0) {
                                            // goto LABEL_279;
                                        }
                                        v119 = NativeSupport.raw(a1, 3, Class.class, 0);
                                        v71 = env;
                                        // label LABEL_279:
                                        v165 = NativeSupport.raw(a1);
                                        // goto LABEL_433;
                                        NativeSupport.raw(a1, v119, 2, v122);
                                        if (methodType == 0) {
                                            // goto LABEL_154;
                                        }
                                        v125 = Object.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_154;
                                        }
                                        // goto LABEL_154;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_154;
                                        }
                                        v80 = env;
                                        NativeSupport.raw(a1, aBxes);
                                        v555 = v117.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_154;
                                        }
                                        if (Boolean.class == 0) {
                                            // goto LABEL_154;
                                        }
                                        v89 = env;
                                        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                                        v71 = env;
                                        if (Class.class == 0) {
                                            // goto LABEL_279;
                                        }
                                        v133 = NativeSupport.raw(a1, 3, Class.class, 0);
                                        v71 = env;
                                        if (Object.class == 0) {
                                            // goto LABEL_279;
                                        }
                                        NativeSupport.raw(a1, v133, 0, Object.class);
                                        v89 = env;
                                        v139 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                        v133[1] = v139;
                                        v133[2] = Long.TYPE;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_154;
                                        }
                                        v142 = Object.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_154;
                                        }
                                        v71 = env;
                                        v144 = NativeSupport.raw(a1, 3, Object.class, 0, v133, v125);
                                        v144[0] = v117;
                                        v144[1] = "\u00ef";
                                        v144[2] = v142;
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_154;
                                        }
                                        if (InternalUtil.invokeMethodHandle == 0) {
                                            // goto LABEL_154;
                                        }
                                        v551 = InternalUtil.invokeMethodHandle();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_154;
                                        }
                                        if (InternalUtil.spreadOf == 0) {
                                            // goto LABEL_154;
                                        }
                                        v551 = InternalUtil.spreadOf();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_154;
                                        }
                                        v150 = NewGlobalRef(v551);
                                        v551 = sub_46EF4360ED20(a1, 54972, v150);
                                        // label LABEL_141:
                                        v71 = env;
                                        v152 = NativeSupport.raw(a1, 3, Object.class, 0, v104);
                                        v152[0] = v115;
                                        if (Long.class == 0) {
                                            // goto LABEL_154;
                                        }
                                        if (Long.class == 0) {
                                            // goto LABEL_154;
                                        }
                                        if (Long.valueOf == 0) {
                                            // goto LABEL_154;
                                        }
                                        v158 = Long.valueOf();
                                        v152[1] = v158;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_154;
                                        }
                                        v159 = Long.valueOf();
                                        v152[2] = v159;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_154;
                                        }
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_154;
                                        }
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_154;
                                        }
                                        if (InternalUtil.invokeSpread == 0) {
                                            // goto LABEL_154;
                                        }
                                        v163 = InternalUtil.invokeSpread();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_154;
                                        }
                                        if (Boolean.class == 0) {
                                            // goto LABEL_154;
                                        }
                                        if (self.booleanValue == 0) {
                                            // goto LABEL_154;
                                        }
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_154;
                                        }
                                        if (((int)((int)(v163.booleanValue()))) == 0) {
                                            return 0.0;
                                        }
                                        // goto LABEL_443;
                                        // goto LABEL_279;
                                        // goto LABEL_279;
                                        // goto LABEL_432;
                                        // label LABEL_154:
                                        v165 = NativeSupport.exceptionOccurred();
                                        // goto LABEL_433;
                                        // goto LABEL_432;
                                        // label LABEL_283:
                                        v165 = NativeSupport.raw(a1);
                                        // goto LABEL_433;
                                        // goto LABEL_193;
                                        // goto LABEL_193;
                                        // goto LABEL_250;
                                        v205 = NativeSupport.raw(a1);
                                    } else {
                                        v205 = NativeSupport.raw(a1);
                                    }
                                    // label LABEL_194:
                                    v208 = env;
                                    if (IllegalArgumentException.class == 0) {
                                        // goto LABEL_437;
                                    }
                                    if ((NativeSupport.raw(a1, v205, IllegalArgumentException.class)) == 0) {
                                        if ((v205 instanceof IllegalArgumentException) == 0) {
                                            // goto LABEL_439;
                                        }
                                        // label LABEL_290:
                                        // goto LABEL_291;
                                    }
                                    // label LABEL_196:
                                    if (((int)(NativeSupport.raw(54965, v551))) != 0) {
                                        // goto LABEL_197;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_286;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_286;
                                    }
                                    v225 = Object.lookup();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_213;
                                    }
                                    // label LABEL_286:
                                    v316 = NativeSupport.exceptionOccurred();
                                    // goto LABEL_287;
                                    v211 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_276;
                                    }
                                    v280 = NativeSupport.raw(a1, 3, Class.class, 0);
                                    v282 = env;
                                    v226 = NativeSupport.raw(a1);
                                    // goto LABEL_214;
                                    NativeSupport.raw(a1, v280, 2, v284);
                                    if (methodType == 0) {
                                        // goto LABEL_213;
                                    }
                                    v288 = Object.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_213;
                                    }
                                    // goto LABEL_213;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_213;
                                    }
                                    v290 = env;
                                    if (self.findStatic == 0) {
                                        v226 = NativeSupport.raw(a1);
                                        // goto LABEL_214;
                                    }
                                    v539 = NativeSupport.raw(a1, aBxes);
                                    v225.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // label LABEL_213:
                                        v226 = NativeSupport.exceptionOccurred();
                                        // label LABEL_214:
                                        v228 = env;
                                        if (IllegalArgumentException.class == 0) {
                                            // goto LABEL_397;
                                        }
                                        if ((NativeSupport.raw(a1, v226, IllegalArgumentException.class)) == 0) {
                                            // goto LABEL_439;
                                        }
                                        // goto LABEL_290;
                                    }
                                    if (IllegalArgumentException.class == 0) {
                                        // goto LABEL_431;
                                    }
                                    v296 = env;
                                    v297 = NativeSupport.raw(a1, 3, Class.class, 0, v539, v288);
                                    v296 = env;
                                    NativeSupport.raw(a1, v297, 0, Object.class);
                                    if (Long.class == 0) {
                                        // goto LABEL_275;
                                    }
                                    v302 = env;
                                    if (Long.TYPE == 0) {
                                        v315 = NativeSupport.raw(a1);
                                        // goto LABEL_496;
                                    }
                                    v304 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                    v297[1] = v304;
                                    v297[2] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_275;
                                    }
                                    v307 = Object.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_275;
                                    }
                                    v296 = env;
                                    v309 = NativeSupport.raw(a1, 3, Object.class, 0, v297);
                                    v309[0] = v225;
                                    v309[1] = "\u00c9";
                                    v309[2] = v307;
                                    v551 = InternalUtil.invokeMethodHandle();
                                    v551 = InternalUtil.spreadOf();
                                    v525 = NewGlobalRef(v551);
                                    v551 = sub_46EF4360ED20(a1, 54965, v525);
                                    // label LABEL_197:
                                    v211 = env;
                                    v212 = NativeSupport.raw(a1, 3, Object.class, 0);
                                    v212[0] = v205;
                                    v218 = Long.valueOf();
                                    v212[1] = v218;
                                    v219 = Long.valueOf();
                                    v212[2] = v219;
                                    v223 = InternalUtil.invokeSpread();
                                    if (v223 != 0) {
                                        Throw();
                                    } else {
                                        v318 = env;
                                        if (NullPointerException.class == 0) {
                                            v316 = NativeSupport.raw(a1);
                                            // goto LABEL_287;
                                        }
                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    }
                                    // goto LABEL_286;
                                    // label LABEL_276:
                                    v316 = NativeSupport.raw(a1);
                                    // label LABEL_287:
                                    v228 = env;
                                    if (IllegalArgumentException.class == 0) {
                                        // goto LABEL_397;
                                    }
                                    v231 = NativeSupport.raw(a1, v316, IllegalArgumentException.class);
                                    // goto LABEL_289;
                                    // label LABEL_275:
                                    v315 = NativeSupport.exceptionOccurred();
                                    // label LABEL_496:
                                    if ((v315 instanceof IllegalArgumentException) == 0) {
                                        // goto LABEL_510;
                                    }
                                    // label LABEL_291:
                                    if (((int)(NativeSupport.raw(54966, v551))) != 0) {
                                        // goto LABEL_292;
                                    }
                                    // label LABEL_308:
                                    v336 = NativeSupport.exceptionOccurred();
                                    // label LABEL_335:
                                    v228 = env;
                                    if (IllegalArgumentException.class == 0) {
                                        // goto LABEL_397;
                                    }
                                    if ((NativeSupport.raw(a1, v336, IllegalArgumentException.class)) == 0) {
                                        // goto LABEL_439;
                                    }
                                    // goto LABEL_337;
                                    v321 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_334;
                                    }
                                    v338 = NativeSupport.raw(a1, 3, Class.class, 0);
                                    v321 = env;
                                    // label LABEL_334:
                                    v336 = NativeSupport.raw(a1);
                                    // goto LABEL_335;
                                    NativeSupport.raw(a1, v338, 2, v341);
                                    if (methodType == 0) {
                                        // goto LABEL_308;
                                    }
                                    v345 = Object.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_308;
                                    }
                                    // goto LABEL_308;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_308;
                                    }
                                    v347 = env;
                                    if (self.findStatic == 0) {
                                        v336 = NativeSupport.raw(a1);
                                        // goto LABEL_335;
                                    }
                                    v541 = NativeSupport.raw(a1, aBxes);
                                    v335.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_308;
                                    }
                                    v353 = env;
                                    v354 = NativeSupport.raw(a1, 3, Class.class, 0, v541, v345);
                                    v353 = env;
                                    NativeSupport.raw(a1, v354, 0, Object.class);
                                    if (Long.class == 0) {
                                        // goto LABEL_333;
                                    }
                                    v359 = env;
                                    if (Long.TYPE == 0) {
                                        v372 = NativeSupport.raw(a1);
                                        // goto LABEL_501;
                                    }
                                    v361 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                    v354[1] = v361;
                                    v354[2] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_333;
                                    }
                                    v364 = Object.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_333;
                                    }
                                    v353 = env;
                                    v366 = NativeSupport.raw(a1, 3, Object.class, 0, v354);
                                    v366[0] = v335;
                                    v366[1] = "\u00c9";
                                    v366[2] = v364;
                                    v551 = InternalUtil.invokeMethodHandle();
                                    v551 = InternalUtil.spreadOf();
                                    v528 = NewGlobalRef(v551);
                                    v551 = sub_46EF4360ED20(a1, 54966, v528);
                                    // label LABEL_292:
                                    v321 = env;
                                    v322 = NativeSupport.raw(a1, 3, Object.class, 0);
                                    v322[0] = v315;
                                    v328 = Long.valueOf();
                                    v322[1] = v328;
                                    v329 = Long.valueOf();
                                    v322[2] = v329;
                                    v333 = InternalUtil.invokeSpread();
                                    if (v333 != 0) {
                                        Throw();
                                    } else {
                                        v477 = env;
                                        if (NullPointerException.class == 0) {
                                            v336 = NativeSupport.raw(a1);
                                            // goto LABEL_335;
                                        }
                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    }
                                    // goto LABEL_308;
                                    // goto LABEL_334;
                                    // label LABEL_333:
                                    v372 = NativeSupport.exceptionOccurred();
                                    // label LABEL_501:
                                    if ((v372 instanceof IllegalArgumentException) == 0) {
                                        // goto LABEL_510;
                                    }
                                    // label LABEL_338:
                                    if (((int)(NativeSupport.raw(54974, v551))) != 0) {
                                        // goto LABEL_339;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_355;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_355;
                                    }
                                    v390 = Object.lookup();
                                    // goto LABEL_355;
                                    v376 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_381;
                                    }
                                    v393 = NativeSupport.raw(a1, 3, Class.class, 0);
                                    v376 = env;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_381;
                                    }
                                    NativeSupport.raw(a1, v393, 0, MethodHandles.Lookup.class);
                                    v376 = env;
                                    if (String.class == 0) {
                                        // goto LABEL_381;
                                    }
                                    NativeSupport.raw(a1, v393, 1, String.class);
                                    v376 = env;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_381;
                                    }
                                    NativeSupport.raw(a1, v393, 2, MethodType.class);
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_355;
                                    }
                                    v400 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_355;
                                    }
                                    // goto LABEL_355;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_355;
                                    }
                                    v402 = env;
                                    if (self.findStatic == 0) {
                                        v391 = NativeSupport.raw(a1);
                                        // goto LABEL_382;
                                    }
                                    v543 = NativeSupport.raw(a1, aBxes);
                                    v390.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_355;
                                    }
                                    v408 = env;
                                    v409 = NativeSupport.raw(a1, 3, Class.class, 0, v543, v400);
                                    v408 = env;
                                    NativeSupport.raw(a1, v409, 0, Object.class);
                                    if (Long.class == 0) {
                                        // goto LABEL_380;
                                    }
                                    v414 = env;
                                    if (Long.TYPE == 0) {
                                        v427 = NativeSupport.raw(a1);
                                        // label LABEL_508:
                                        if ((v427 instanceof IllegalArgumentException) != 0) {
                                            // label LABEL_385:
                                            if (((int)(NativeSupport.raw(54977, v551))) == 0) {
                                                v444 = Object.lookup();
                                                return 0.0;
                                                v446 = new Class[3];
                                                v446[0] = MethodHandles.Lookup.class;
                                                v446[1] = String.class;
                                                v446[2] = MethodType.class;
                                                v453 = MethodType.methodType();
                                                return 0.0;
                                                v444.findStatic();
                                                return 0.0;
                                                v458 = new Class[3];
                                                v458[0] = Object.class;
                                                v458[1] = Long.TYPE;
                                                v458[2] = Long.TYPE;
                                                v467 = MethodType.methodType();
                                                v469 = new Object[3];
                                                v469[0] = v444;
                                                v469[1] = "\u00c9";
                                                v469[2] = v467;
                                                v551 = InternalUtil.invokeMethodHandle();
                                                v551 = InternalUtil.spreadOf();
                                                v475 = NewGlobalRef(v551);
                                                v551 = sub_46EF4360ED20(a1, 54977, v475);
                                            }
                                            v430 = new Object[3];
                                            v430[0] = v427;
                                            v435 = Long.valueOf();
                                            v430[1] = v435;
                                            v436 = Long.valueOf();
                                            v430[2] = v436;
                                            v440 = InternalUtil.invokeSpread();
                                            if (v440 != 0) {
                                                v441 = env;
                                                // label LABEL_440:
                                                NativeSupport.raw(a1);
                                                return 0.0;
                                            }
                                            // goto LABEL_492;
                                        }
                                        // label LABEL_510:
                                        v441 = env;
                                        // goto LABEL_440;
                                    }
                                    v416 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                    v409[1] = v416;
                                    v409[2] = Long.TYPE;
                                    // label LABEL_380:
                                    // goto LABEL_508;
                                    v408 = env;
                                    v421 = NativeSupport.raw(a1, 3, Object.class, 0, v409);
                                    v421[0] = v390;
                                    v421[1] = "\u00c9";
                                    v421[2] = v419;
                                    v551 = InternalUtil.invokeMethodHandle();
                                    v551 = InternalUtil.spreadOf();
                                    v533 = NewGlobalRef(v551);
                                    v551 = sub_46EF4360ED20(a1, 54974, v533);
                                    // label LABEL_339:
                                    v376 = env;
                                    v377 = NativeSupport.raw(a1, 3, Object.class, 0);
                                    v377[0] = v440;
                                    if (Long.class == 0) {
                                        // goto LABEL_355;
                                    }
                                    if (Long.class == 0) {
                                        // goto LABEL_355;
                                    }
                                    if (Long.valueOf == 0) {
                                        // goto LABEL_355;
                                    }
                                    v383 = Long.valueOf();
                                    v377[1] = v383;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_355;
                                    }
                                    v384 = Long.valueOf();
                                    v377[2] = v384;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_355;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_355;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_355;
                                    }
                                    if (InternalUtil.invokeSpread == 0) {
                                        // goto LABEL_355;
                                    }
                                    v388 = InternalUtil.invokeSpread();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_355;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_355;
                                    }
                                    if (v388 != 0) {
                                        Throw();
                                        // label LABEL_355:
                                        v391 = NativeSupport.exceptionOccurred();
                                        // goto LABEL_382;
                                    }
                                    v530 = env;
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    // goto LABEL_355;
                                    v391 = NativeSupport.raw(a1);
                                    // label LABEL_382:
                                    v228 = env;
                                    if ((NativeSupport.raw(a1, v391, IllegalArgumentException.class)) != 0) {
                                        // label LABEL_384:
                                        // goto LABEL_385;
                                    }
                                    // label LABEL_439:
                                    v441 = env;
                                    // goto LABEL_440;
                                    // label LABEL_397:
                                    NativeSupport.raw(a1);
                                    // goto LABEL_439;
                                    // label LABEL_381:
                                    v391 = NativeSupport.raw(a1);
                                    // goto LABEL_382;
                                    // goto LABEL_380;
                                    v427 = NativeSupport.raw(a1);
                                    // goto LABEL_508;
                                    // goto LABEL_431;
                                    v372 = NativeSupport.raw(a1);
                                    // goto LABEL_501;
                                    // label LABEL_431:
                                    NativeSupport.exceptionOccurred();
                                    // label LABEL_438:
                                    // goto LABEL_439;
                                    v315 = NativeSupport.raw(a1);
                                    // goto LABEL_496;
                                }
                                // label LABEL_492:
                                // label LABEL_493:
                                // goto LABEL_157;
                                return 0.0;
                            }
                            // goto LABEL_160;
                        }
                        // label LABEL_162:
                        // goto LABEL_493;
                    }
                }
                // label LABEL_160:
                // label LABEL_161:
                // goto LABEL_493;
            }
            // goto LABEL_155;
        }
        // label LABEL_156:
        // label LABEL_157:
    }

    // native EA: 0x46ef380ab1f0  (([Ljava/lang/Object;)D)
    // lift confidence: low
    private static double x(Object[] arg0) {
            byte v10;
            byte v25;
            byte v31;
            long v36;
            long v38;
            long v43;
            long v44;
            long v48;
            long v52;
            long v54;
            long v57;
            long v63;
            long v66;
            long v72;
            long v75;
            long v77;
            long v83;
            long v85;
            long v90;
            long v92;
            long v93;
            long v98;
            long v99;
            long v103;
            long v106;
            long v108;
            long v115;
            long v123;
            long v140;
            long v142;
            long v148;
            long v150;
            long v151;
            long v152;
            long v154;
            long v157;
            long v158;
            long v164;
            long v165;
            long v169;
            long v171;
            long v172;
            long v174;
            long v175;
            long v181;
            long v182;
            long v183;
            long v189;
            long v190;
            byte v198;
            long v200;
            long v203;
            long v207;
            long v209;
            long v215;
            long v216;
            long v221;
            long v223;
            long v226;
            long v228;
            long v234;
            long v236;
            long v238;
            long v243;
            long v244;
            long v248;
            long v250;
            long v252;
            long v259;
            long v264;
            long v273;
            long v275;
            long v281;
            long v283;
            long v284;
            long v286;
            long v292;
            long v294;
            long v300;
            long v302;
            long v308;
            long v316;
            long v319;
            long v321;
            long v327;
            long v331;
            long v332;
            long v338;
            long v339;
            long v343;
            long v345;
            long v347;
            long v354;
            long v356;
            long v362;
            long v363;
            long v368;
            long v370;
            long v373;
            long v375;
            long v381;
            long v382;
            long v384;
            long v387;
            long v389;
            long v392;
            long v397;
            long v398;
            long v402;
            long v405;
            long v408;
            long v410;
            long v417;
            long v422;
            long v431;
            long v433;
            long v439;
            long v441;
            long v444;
            long v447;
            long v453;
            long v454;
            long v455;
            long v456;
            long v457;
            long v460;

        v456 = 4;
        if (arg0 == 0) {
            // goto LABEL_367;
        }
        if (arg0.length <= 4) {
            // label LABEL_3:
            // goto LABEL_368;
        }
        v10 = arg0[4] instanceof Integer;
        if (v10 == 0) {
            // goto LABEL_59;
        }
        if (arg0[4] == 0) {
            // goto LABEL_367;
        }
        v455 = arg0[4].intValue();
        v456 = 0;
        if (arg0 == 0) {
            // goto LABEL_367;
        }
        if ((((int)v456) >= arg0.length) || (((int)v456) < 0)) {
            // goto LABEL_3;
        }
        v455 = arg0[v456];
        if ((v455 instanceof o_) == 0) {
            // goto LABEL_61;
        }
        v456 = 1;
        if (arg0 == 0) {
            // goto LABEL_367;
        }
        if ((((int)v456) >= arg0.length) || (((int)v456) < 0)) {
            // goto LABEL_3;
        }
        v455 = arg0[v456];
        if ((v455 instanceof Integer) == 0) {
            // label LABEL_61:
            // goto LABEL_60;
        }
        if (v455 == 0) {
            // goto LABEL_367;
        }
        v455 = v455.intValue();
        v456 = 2;
        if (arg0 == 0) {
            // goto LABEL_367;
        }
        if ((((int)v456) >= arg0.length) || (((int)v456) < 0)) {
            // goto LABEL_3;
        }
        v455 = arg0[v456];
        v25 = v455 instanceof Long;
        if (v25 == 0) {
            // goto LABEL_59;
        }
        if (v455 == 0) {
            // goto LABEL_367;
        }
        v455 = v455.longValue();
        v456 = 3;
        if (arg0 == 0) {
            // goto LABEL_367;
        }
        if ((((int)v456) >= arg0.length) || (((int)v456) < 0)) {
            // goto LABEL_3;
        }
        v455 = arg0[v456];
        v31 = v455 instanceof Integer;
        if (v31 == 0) {
            // label LABEL_59:
            // label LABEL_60:
            // goto LABEL_368;
        }
        if (v455 == 0) {
            // label LABEL_367:
            // label LABEL_368:
            return 0.0;
        }
        v455 = v455.intValue();
        v36 = di.a ^ v455;
        if (((int)(NativeSupport.raw(54967, v453))) == 0) {
            v52 = Object.lookup();
            return 0.0;
            v54 = new Class[3];
            v57 = env;
            NativeSupport.raw(a1, v54, 0, MethodHandles.Lookup.class);
            v54[1] = String.class;
            v54[2] = MethodType.class;
            v63 = MethodType.methodType();
            v460 = v52.findStatic();
            return 0.0;
            v66 = new Class[2];
            v72 = GetStaticObjectField(Long.class);
            v66[0] = v72;
            v66[1] = Long.TYPE;
            v75 = MethodType.methodType();
            v77 = new Object[3];
            v77[0] = v52;
            v77[1] = "\u00c9";
            v77[2] = v75;
            v453 = InternalUtil.invokeMethodHandle();
            v453 = InternalUtil.spreadOf();
            v83 = NewGlobalRef(v453);
            v453 = sub_46EF4360ED20(a1, 54967, v83);
        }
        v38 = new Object[2];
        v43 = Long.valueOf();
        v38[0] = v43;
        v44 = Long.valueOf();
        v38[1] = v44;
        v48 = InternalUtil.invokeSpread();
        v455 = __PAIR64__((int)(v48 >>> 32), v455);
        v456 = v455;
        if (v48 == 0) {
            // label LABEL_89:
            v457 = v455;
            if (((int)(NativeSupport.raw(54976, v453))) == 0) {
                v106 = Object.lookup();
                return 0.0;
                v108 = new Class[3];
                v108[0] = MethodHandles.Lookup.class;
                v108[1] = String.class;
                v108[2] = MethodType.class;
                v115 = MethodType.methodType();
                return 0.0;
                v106.findStatic();
                v123 = new Class[6];
                v123[0] = Object.class;
                v123[1] = Integer.TYPE;
                v123[2] = Integer.TYPE;
                v123[3] = Integer.TYPE;
                v123[4] = Long.TYPE;
                v123[5] = Long.TYPE;
                v140 = MethodType.methodType();
                v142 = new Object[3];
                v142[0] = v106;
                v142[1] = "\u00ef";
                v142[2] = v140;
                v453 = InternalUtil.invokeMethodHandle();
                v453 = InternalUtil.spreadOf();
                v148 = NewGlobalRef(v453);
                v453 = sub_46EF4360ED20(a1, 54976, v148);
            }
            v85 = new Object[6];
            v85[0] = v455;
            v90 = Integer.valueOf();
            v85[1] = v90;
            v92 = Integer.valueOf();
            v85[2] = v92;
            v93 = Integer.valueOf();
            v85[3] = v93;
            v98 = Long.valueOf();
            v85[4] = v98;
            v99 = Long.valueOf();
            v85[5] = v99;
            v103 = InternalUtil.invokeSpread();
            v454 = v103.doubleValue();
            return 0.0;
        }
        v457 = v455;
        if (o_.class == 0) {
            // goto LABEL_139;
        }
        if (self.t == 0) {
            // goto LABEL_139;
        }
        if (v454 != 0) {
            v454 = v454.t(v455);
            if (((int)v454) != 0) {
                return 0.0;
            }
            v455 = v455;
            v456 = v455;
            v457 = __PAIR64__((int)(v48 >>> 32), v455);
            if (((int)(NativeSupport.raw(54971, v453))) != 0) {
                // label LABEL_164:
                v174 = env;
                v175 = NativeSupport.raw(a1, 6, Object.class, 0);
                v175[0] = v455;
                v181 = Integer.valueOf();
                v175[1] = v181;
                v182 = Integer.valueOf();
                v175[2] = v182;
                v183 = Integer.valueOf();
                v175[3] = v183;
                v189 = Long.valueOf();
                v175[4] = v189;
                v190 = Long.valueOf();
                v175[5] = v190;
                v152 = NativeSupport.exceptionOccurred();
                v154 = env;
                if ((NativeSupport.raw(a1, v152, IllegalArgumentException.class)) == 0) {
                    v198 = v152 instanceof IllegalArgumentException;
                    // goto LABEL_354;
                }
                // label LABEL_289:
                if (((int)(NativeSupport.raw(54973, v453))) != 0) {
                    // goto LABEL_290;
                }
                if (Object.class == 0) {
                    // goto LABEL_351;
                }
                if (lookup == 0) {
                    // goto LABEL_351;
                }
                v345 = Object.lookup();
                // goto LABEL_351;
                v331 = env;
                if (Class.class == 0) {
                    // goto LABEL_335;
                }
                v347 = NativeSupport.raw(a1, 3, Class.class, 0);
                v331 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_335;
                }
                NativeSupport.raw(a1, v347, 0, MethodHandles.Lookup.class);
                v331 = env;
                if (String.class == 0) {
                    // goto LABEL_335;
                }
                NativeSupport.raw(a1, v347, 1, String.class);
                v331 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_335;
                }
                NativeSupport.raw(a1, v347, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_351;
                }
                v354 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_351;
                }
                // goto LABEL_351;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_351;
                }
                v356 = env;
                if (self.findStatic == 0) {
                    v382 = NativeSupport.raw(a1);
                    // goto LABEL_352;
                }
                v447 = NativeSupport.raw(a1, aBxes);
                v345.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_351;
                }
                v362 = env;
                v363 = NativeSupport.raw(a1, 3, Class.class, 0, v447, v354, MethodHandles.Lookup.class);
                v362 = env;
                NativeSupport.raw(a1, v363, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_334;
                }
                v368 = env;
                if (Long.TYPE == 0) {
                    v381 = NativeSupport.raw(a1);
                    // label LABEL_406:
                    if ((v381 instanceof IllegalArgumentException) != 0) {
                        // goto LABEL_356;
                    }
                    // label LABEL_411:
                    v405 = env;
                    // goto LABEL_373;
                }
                v370 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v363[1] = v370;
                v363[2] = Long.TYPE;
                // label LABEL_334:
                // goto LABEL_406;
                v362 = env;
                v375 = NativeSupport.raw(a1, 3, Object.class, 0, v363);
                v375[0] = v345;
                v375[1] = "\u00c9";
                v375[2] = v373;
                v453 = InternalUtil.invokeMethodHandle();
                v453 = InternalUtil.spreadOf();
                v441 = NewGlobalRef(v453);
                v453 = sub_46EF4360ED20(a1, 54973, v441);
                // label LABEL_290:
                v331 = env;
                v332 = NativeSupport.raw(a1, 3, Object.class, 0);
                v332[0] = v381;
                if (Long.class == 0) {
                    // goto LABEL_351;
                }
                if (Long.class == 0) {
                    // goto LABEL_351;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_351;
                }
                v338 = Long.valueOf();
                v332[1] = v338;
                if (NativeSupport.hasException()) {
                    // goto LABEL_351;
                }
                v339 = Long.valueOf();
                v332[2] = v339;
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
                v343 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_351;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_351;
                }
                if (v343 != 0) {
                    Throw();
                    // label LABEL_351:
                    v382 = NativeSupport.exceptionOccurred();
                    // goto LABEL_352;
                }
                v389 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_351;
                v382 = NativeSupport.raw(a1);
                // label LABEL_352:
                v236 = env;
                v198 = NativeSupport.raw(a1, v382, IllegalArgumentException.class);
                // label LABEL_354:
                if (v198 != 0) {
                    // goto LABEL_355;
                }
                // goto LABEL_372;
                // label LABEL_371:
                NativeSupport.raw(a1);
                // goto LABEL_372;
                // label LABEL_335:
                v382 = NativeSupport.raw(a1);
                // goto LABEL_352;
                // goto LABEL_334;
                v381 = NativeSupport.raw(a1);
                // goto LABEL_406;
                // goto LABEL_404;
                // goto LABEL_303;
                if (((int)v343) != 0) {
                    return 0.0;
                }
                v455 = v455;
                v456 = v455;
                // goto LABEL_89;
                // goto LABEL_257;
                // goto LABEL_286;
            }
            // label LABEL_257:
            v284 = NativeSupport.exceptionOccurred();
            // goto LABEL_287;
            v174 = env;
            v286 = NativeSupport.raw(a1, 3, Class.class, 0);
            v174 = env;
            NativeSupport.raw(a1, v286, 0, MethodHandles.Lookup.class);
            v174 = env;
            NativeSupport.raw(a1, v286, 1, String.class);
            v174 = env;
            NativeSupport.raw(a1, v286, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_257;
            }
            v292 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_257;
            }
            // goto LABEL_257;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_257;
            }
            v294 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, aBxes);
                v460 = v283.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_257;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_257;
                }
                v300 = env;
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v174 = env;
                if (Class.class == 0) {
                    // goto LABEL_286;
                }
                v302 = NativeSupport.raw(a1, 6, Class.class, 0);
                v174 = env;
                if (Object.class == 0) {
                    // goto LABEL_286;
                }
                NativeSupport.raw(a1, v302, 0, Object.class);
                if (Integer.class == 0) {
                    // goto LABEL_257;
                }
                v300 = env;
                v308 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v302[1] = v308;
                v302[2] = Integer.TYPE;
                v302[3] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_257;
                }
                v300 = env;
                v316 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v302[4] = v316;
                v302[5] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_257;
                }
                v319 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_257;
                }
                v174 = env;
                v321 = NativeSupport.raw(a1, 3, Object.class, 0, v302, v292);
                v321[0] = v283;
                v321[1] = "\u00ef";
                v321[2] = v319;
                v453 = InternalUtil.invokeMethodHandle();
                v453 = InternalUtil.spreadOf();
                v327 = NewGlobalRef(v453);
                v453 = sub_46EF4360ED20(a1, 54971, v327);
                // goto LABEL_164;
                // goto LABEL_257;
                // goto LABEL_286;
                v284 = NativeSupport.raw(a1);
            } else {
                v284 = NativeSupport.raw(a1);
            }
            // label LABEL_287:
            v154 = env;
            if ((NativeSupport.raw(a1, v284, IllegalArgumentException.class)) == 0) {
                if ((v284 instanceof IllegalArgumentException) != 0) {
                    // label LABEL_355:
                    // label LABEL_356:
                    if (((int)(NativeSupport.raw(54975, v453))) == 0) {
                        v408 = Object.lookup();
                        return 0.0;
                        v410 = new Class[3];
                        v410[0] = MethodHandles.Lookup.class;
                        v410[1] = String.class;
                        v410[2] = MethodType.class;
                        v417 = MethodType.methodType();
                        return 0.0;
                        v408.findStatic();
                        return 0.0;
                        v422 = new Class[3];
                        v422[0] = Object.class;
                        v422[1] = Long.TYPE;
                        v422[2] = Long.TYPE;
                        v431 = MethodType.methodType();
                        v433 = new Object[3];
                        v433[0] = v408;
                        v433[1] = "\u00c9";
                        v433[2] = v431;
                        v453 = InternalUtil.invokeMethodHandle();
                        v453 = InternalUtil.spreadOf();
                        v439 = NewGlobalRef(v453);
                        v453 = sub_46EF4360ED20(a1, 54975, v439);
                    }
                    v392 = new Object[3];
                    v392[0] = v284;
                    v397 = Long.valueOf();
                    v392[1] = v397;
                    v398 = Long.valueOf();
                    v392[2] = v398;
                    v402 = InternalUtil.invokeSpread();
                    // label LABEL_366:
                    if (v402 == 0) {
                        // goto LABEL_367;
                    }
                    v405 = env;
                    // label LABEL_373:
                    NativeSupport.raw(a1, v402);
                    return 0.0;
                    return 0.0;
                }
                // label LABEL_372:
                v405 = env;
                // goto LABEL_373;
            }
            // goto LABEL_289;
            // label LABEL_303:
            NativeSupport.raw(a1);
            // label LABEL_304:
            // goto LABEL_372;
            // label LABEL_286:
            v284 = NativeSupport.raw(a1);
            // goto LABEL_287;
            // goto LABEL_139;
        }
        v150 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_139:
        v151 = NativeSupport.exceptionOccurred();
        // goto LABEL_140;
        v151 = NativeSupport.raw(a1);
        // label LABEL_140:
        v154 = env;
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_303;
        }
        if ((NativeSupport.raw(a1, v151, IllegalArgumentException.class)) != 0) {
            if (((int)(NativeSupport.raw(54968, v453))) != 0) {
                // goto LABEL_143;
            }
            // label LABEL_161:
            v172 = NativeSupport.exceptionOccurred();
            // label LABEL_212:
            v236 = env;
            if (IllegalArgumentException.class == 0) {
                // goto LABEL_371;
            }
            if ((NativeSupport.raw(a1, v172, IllegalArgumentException.class)) == 0) {
                // goto LABEL_372;
            }
            // goto LABEL_214;
            v157 = env;
            if (Class.class == 0) {
                // goto LABEL_211;
            }
            v200 = NativeSupport.raw(a1, 3, Class.class, 0);
            v157 = env;
            // label LABEL_211:
            v172 = NativeSupport.raw(a1);
            // goto LABEL_212;
            NativeSupport.raw(a1, v200, 2, v203);
            if (methodType == 0) {
                // goto LABEL_161;
            }
            v207 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_161;
            }
            // goto LABEL_161;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_161;
            }
            v209 = env;
            if (self.findStatic == 0) {
                v172 = NativeSupport.raw(a1);
                // goto LABEL_212;
            }
            v444 = NativeSupport.raw(a1, aBxes);
            v171.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_161;
            }
            if (IllegalArgumentException.class == 0) {
                // label LABEL_404:
                v152 = NativeSupport.exceptionOccurred();
                // goto LABEL_304;
            }
            v215 = env;
            v216 = NativeSupport.raw(a1, 3, Class.class, 0, v444, v207, MethodHandles.Lookup.class, v453);
            v215 = env;
            NativeSupport.raw(a1, v216, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_210;
            }
            v221 = env;
            if (Long.TYPE == 0) {
                v234 = NativeSupport.raw(a1);
                // goto LABEL_345;
            }
            v223 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v216[1] = v223;
            v216[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_210;
            }
            v226 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_210;
            }
            v215 = env;
            v228 = NativeSupport.raw(a1, 3, Object.class, 0, v216);
            v228[0] = v171;
            v228[1] = "\u00c9";
            v228[2] = v226;
            v453 = InternalUtil.invokeMethodHandle();
            v453 = InternalUtil.spreadOf();
            v387 = NewGlobalRef(v453);
            v453 = sub_46EF4360ED20(a1, 54968, v387);
            // label LABEL_143:
            v157 = env;
            v158 = NativeSupport.raw(a1, 3, Object.class, 0, v38);
            v158[0] = v151;
            v164 = Long.valueOf();
            v158[1] = v164;
            v165 = Long.valueOf();
            v158[2] = v165;
            v169 = InternalUtil.invokeSpread();
            if (v169 != 0) {
                Throw();
            } else {
                v384 = env;
                if (NullPointerException.class == 0) {
                    v172 = NativeSupport.raw(a1);
                    // goto LABEL_212;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_161;
            // goto LABEL_211;
            // label LABEL_210:
            v234 = NativeSupport.exceptionOccurred();
            // label LABEL_345:
            if ((v234 instanceof IllegalArgumentException) == 0) {
                // goto LABEL_411;
            }
            // goto LABEL_215;
            v234 = NativeSupport.raw(a1);
            // goto LABEL_345;
        }
        if ((v152 instanceof IllegalArgumentException) == 0) {
            // goto LABEL_372;
        }
        // label LABEL_214:
        // label LABEL_215:
        if (((int)(NativeSupport.raw(54970, v453))) == 0) {
            v250 = Object.lookup();
            return 0.0;
            v252 = new Class[3];
            v252[0] = MethodHandles.Lookup.class;
            v252[1] = String.class;
            v252[2] = MethodType.class;
            v259 = MethodType.methodType();
            return 0.0;
            v250.findStatic();
            return 0.0;
            v264 = new Class[3];
            v264[0] = Object.class;
            v264[1] = Long.TYPE;
            v264[2] = Long.TYPE;
            v273 = MethodType.methodType();
            v275 = new Object[3];
            v275[0] = v250;
            v275[1] = "\u00c9";
            v275[2] = v273;
            v453 = InternalUtil.invokeMethodHandle();
            v453 = InternalUtil.spreadOf();
            v281 = NewGlobalRef(v453);
            v453 = sub_46EF4360ED20(a1, 54970, v281);
        }
        v238 = new Object[3];
        v238[0] = v152;
        v243 = Long.valueOf();
        v238[1] = v243;
        v244 = Long.valueOf();
        v238[2] = v244;
        v248 = InternalUtil.invokeSpread();
        // goto LABEL_366;
    }

    // native EA: 0x46ef380affc0  (([Ljava/lang/Object;)D)
    // lift confidence: low
    private static double a(Object[] arg0) {
            byte v10;
            int v13;
            byte v17;
            byte v22;
            int v25;
            int v28;
            long v35;
            long v37;
            long v42;
            long v43;
            long v47;
            long v50;
            long v51;
            long v57;
            long v58;
            long v59;
            long v65;
            long v66;
            long v70;
            long v73;
            long v75;
            long v76;
            long v79;
            long v82;
            long v84;
            long v90;
            long v92;
            long v98;
            long v106;
            long v109;
            long v111;
            long v117;
            long v119;
            long v125;
            long v126;
            long v127;
            long v133;
            long v134;
            long v138;
            long v140;
            long v142;
            long v144;
            long v147;
            long v153;
            long v156;
            long v162;
            long v165;
            long v167;
            long v173;
            long v175;
            long v176;
            long v178;
            long v184;
            long v188;
            long v193;
            long v195;
            long v201;
            long v209;
            long v212;
            long v214;
            long v220;
            long v223;
            long v226;
            long v227;
            long v233;
            long v234;
            long v238;
            long v240;
            long v241;
            long v243;
            long v246;
            long v250;
            long v252;
            long v258;
            long v259;
            long v264;
            long v266;
            long v269;
            long v271;
            long v277;
            long v279;
            long v281;
            long v282;
            long v288;
            long v289;
            long v293;
            long v295;
            long v296;
            long v298;
            long v305;
            long v307;
            long v313;
            long v314;
            long v319;
            long v321;
            long v324;
            long v326;
            long v332;
            long v336;
            long v337;
            long v343;
            long v344;
            long v348;
            long v350;
            long v351;
            long v353;
            long v360;
            long v362;
            long v368;
            long v369;
            long v374;
            long v376;
            long v379;
            long v381;
            long v387;
            long v390;
            long v395;
            long v396;
            long v400;
            long v401;
            long v404;
            long v406;
            long v413;
            long v418;
            long v427;
            long v429;
            long v435;
            long v444;
            long v446;
            int v450;
            int v455;
            long v463;
            long v466;
            long v468;
            long v471;
            long v473;
            long v476;
            long v479;
            long v481;
            long v483;
            long v490;
            long v491;
            long v492;
            long v493;
            long v497;

        if (arg0 == 0) {
            // goto LABEL_416;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_417;
        }
        v10 = arg0[2] instanceof Integer;
        if (v10 == 0) {
            // goto LABEL_126;
        }
        if (arg0[2] == 0) {
            // goto LABEL_416;
        }
        v13 = arg0[2].intValue();
        if (arg0 == 0) {
            // goto LABEL_416;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_3;
        }
        v17 = arg0[1] instanceof Long;
        if (v17 == 0) {
            // goto LABEL_126;
        }
        if (arg0[1] == 0) {
            // goto LABEL_416;
        }
        if (arg0 == 0) {
            // goto LABEL_416;
        }
        if ((((int)3) >= arg0.length) || (((int)3) < 0)) {
            // goto LABEL_3;
        }
        v22 = arg0[3] instanceof Integer;
        if (v22 == 0) {
            // label LABEL_126:
            // label LABEL_127:
            // goto LABEL_417;
        }
        if (arg0[3] == 0) {
            // goto LABEL_416;
        }
        v25 = arg0[3].intValue();
        if (arg0 == 0) {
            // goto LABEL_416;
        }
        if ((((int)4) >= arg0.length) || (((int)4) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[4] instanceof Integer) == 0) {
            // goto LABEL_128;
        }
        if (arg0[4] == 0) {
            // goto LABEL_416;
        }
        v28 = arg0[4].intValue();
        if (arg0 == 0) {
            // goto LABEL_416;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof o_) == 0) {
            // label LABEL_128:
            // goto LABEL_127;
        }
        v35 = di.a ^ (*(arg0 + 1));
        if (((int)(NativeSupport.raw(54978, v491))) == 0) {
            v142 = Object.lookup();
            return 0.0;
            v144 = new Class[3];
            v147 = env;
            NativeSupport.raw(a1, v144, 0, MethodHandles.Lookup.class);
            v144[1] = String.class;
            v144[2] = MethodType.class;
            v153 = MethodType.methodType();
            v492 = v142.findStatic();
            return 0.0;
            v156 = new Class[2];
            v162 = GetStaticObjectField(Long.class);
            v156[0] = v162;
            v156[1] = Long.TYPE;
            v165 = MethodType.methodType();
            v167 = new Object[3];
            v167[0] = v142;
            v167[1] = "\u00c9";
            v167[2] = v165;
            v491 = InternalUtil.invokeMethodHandle();
            v491 = InternalUtil.spreadOf();
            v173 = NewGlobalRef(v491);
            v491 = sub_46EF4360ED20(a1, 54978, v173);
        }
        v37 = new Object[2];
        v42 = Long.valueOf();
        v37[0] = v42;
        v43 = Long.valueOf();
        v37[1] = v43;
        v47 = InternalUtil.invokeSpread();
        if (v47 == 0) {
            // label LABEL_392:
            return 0.0;
            v490 = 4;
            v444 = Integer.valueOf(v25);
            if (v25 != 0) {
                v25[0] = /*value unresolved*/ null;
                v446 = Integer.valueOf(v25);
                if (v25 != 0) {
                    v25[0] = /*value unresolved*/ null;
                    v450 = v35 ^ 0x6E667086B15E;
                    v450[0] = /*value unresolved*/ null;
                    v455 = Integer.valueOf(v13);
                    if (v13 != 0) {
                        v13[0] = /*value unresolved*/ null;
                        if (arg0[0] != 0) {
                            arg0[0][0] = /*value unresolved*/ null;
                            return 0.0;
                        }
                    }
                }
            }
            // label LABEL_416:
            // label LABEL_417:
            return 0.0;
        }
        if (((int)(NativeSupport.raw(54979, v491))) != 0) {
            // label LABEL_54:
            v50 = env;
            v51 = NativeSupport.raw(a1, 6, Object.class, 0, v37);
            v51[0] = di.x(arg0[0]);
            v57 = Integer.valueOf();
            v51[1] = v57;
            v58 = Integer.valueOf();
            v51[2] = v58;
            v59 = Integer.valueOf();
            v51[3] = v59;
            v65 = Long.valueOf();
            v51[4] = v65;
            v66 = Long.valueOf();
            v51[5] = v66;
            v70 = InternalUtil.invokeSpread();
            if (((int)((int)(v70.booleanValue()))) == 0) {
                // label LABEL_391:
                // goto LABEL_392;
            }
            if (((int)(NativeSupport.raw(54982, v491))) != 0) {
                // goto LABEL_106;
            }
            if (Object.class == 0) {
                // goto LABEL_125;
            }
            if (lookup == 0) {
                // goto LABEL_125;
            }
            v73 = Object.lookup();
            // goto LABEL_125;
            v75 = env;
            if (Class.class == 0) {
                // goto LABEL_381;
            }
            v76 = NativeSupport.raw(a1, 3, Class.class, 0);
            v75 = env;
            // label LABEL_381:
            v140 = NativeSupport.raw(a1);
            // label LABEL_382:
            v223 = env;
            if ((NativeSupport.raw(a1, v140, IllegalArgumentException.class)) == 0) {
                if ((v140 instanceof IllegalArgumentException) == 0) {
                    // goto LABEL_388;
                }
                // goto LABEL_332;
            }
            // goto LABEL_285;
            // label LABEL_386:
            NativeSupport.raw(a1);
            // goto LABEL_387;
            NativeSupport.raw(a1, v76, 2, v79);
            if (methodType == 0) {
                // goto LABEL_125;
            }
            v82 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            // goto LABEL_125;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_125;
            }
            v84 = env;
            if (self.findStatic == 0) {
                v140 = NativeSupport.raw(a1);
                // goto LABEL_382;
            }
            NativeSupport.raw(a1, aBxes);
            v492 = v73.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            if (Boolean.class == 0) {
                // goto LABEL_125;
            }
            v90 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v75 = env;
            if (Class.class == 0) {
                // goto LABEL_381;
            }
            v92 = NativeSupport.raw(a1, 6, Class.class, 0);
            v75 = env;
            if (Object.class == 0) {
                // goto LABEL_381;
            }
            NativeSupport.raw(a1, v92, 0, Object.class);
            if (Integer.class == 0) {
                // goto LABEL_125;
            }
            v90 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_380;
            }
            v98 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v92[1] = v98;
            v92[2] = Integer.TYPE;
            v92[3] = Integer.TYPE;
            if (Long.class == 0) {
                // label LABEL_125:
                v140 = NativeSupport.exceptionOccurred();
                // goto LABEL_382;
            }
            v90 = env;
            v106 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v92[4] = v106;
            v92[5] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_125;
            }
            v109 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            v75 = env;
            v111 = NativeSupport.raw(a1, 3, Object.class, 0, v92, v82);
            v111[0] = v73;
            v111[1] = "\u00ef";
            v111[2] = v109;
            if (InternalUtil.class == 0) {
                // goto LABEL_125;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_125;
            }
            v491 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_125;
            }
            v491 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            v117 = NewGlobalRef(v491);
            v491 = sub_46EF4360ED20(a1, 54982, v117);
            // label LABEL_106:
            v75 = env;
            v119 = NativeSupport.raw(a1, 6, Object.class, 0);
            v119[0] = arg0[0];
            if (Integer.class == 0) {
                // goto LABEL_125;
            }
            if (Integer.class == 0) {
                // goto LABEL_125;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_125;
            }
            v125 = Integer.valueOf();
            v119[1] = v125;
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            v126 = Integer.valueOf();
            v119[2] = v126;
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            v127 = Integer.valueOf();
            v119[3] = v127;
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            if (Long.class == 0) {
                // goto LABEL_125;
            }
            if (Long.class == 0) {
                // goto LABEL_125;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_125;
            }
            v133 = Long.valueOf();
            v119[4] = v133;
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            v134 = Long.valueOf();
            v119[5] = v134;
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_125;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_125;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_125;
            }
            v138 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            if (Boolean.class == 0) {
                // goto LABEL_125;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_125;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            if (((int)((int)(v138.booleanValue()))) == 0) {
                return 0.0;
            }
            // goto LABEL_391;
            // goto LABEL_381;
            // goto LABEL_381;
            // label LABEL_380:
            v140 = NativeSupport.raw(a1);
            // goto LABEL_382;
            // goto LABEL_158;
            // label LABEL_187:
            v176 = NativeSupport.raw(a1);
            // goto LABEL_188;
        }
        v175 = Object.lookup();
        v50 = env;
        if (Class.class == 0) {
            // goto LABEL_187;
        }
        v178 = NativeSupport.raw(a1, 3, Class.class, 0);
        v50 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_187;
        }
        NativeSupport.raw(a1, v178, 0, MethodHandles.Lookup.class);
        v50 = env;
        if (String.class == 0) {
            // goto LABEL_187;
        }
        NativeSupport.raw(a1, v178, 1, String.class);
        v50 = env;
        if (MethodType.class == 0) {
            // goto LABEL_187;
        }
        NativeSupport.raw(a1, v178, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_158;
        }
        v184 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_158;
        }
        if (di.class == 0) {
            // goto LABEL_158;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_158;
        }
        v188 = env;
        if (self.findStatic == 0) {
            v176 = NativeSupport.raw(a1);
            // goto LABEL_188;
        }
        NativeSupport.raw(a1, aBxes);
        v493 = v175.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_158;
        }
        if (Boolean.class == 0) {
            // goto LABEL_158;
        }
        v193 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_374;
        }
        v497 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v50 = env;
        if (Class.class == 0) {
            // goto LABEL_187;
        }
        v195 = NativeSupport.raw(a1, 6, Class.class, 0);
        v50 = env;
        if (Object.class == 0) {
            // goto LABEL_187;
        }
        NativeSupport.raw(a1, v195, 0, Object.class);
        if (Integer.class == 0) {
            // goto LABEL_158;
        }
        v193 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_374;
        }
        v201 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v195[1] = v201;
        v195[2] = Integer.TYPE;
        v195[3] = Integer.TYPE;
        if (Long.class == 0) {
            // goto LABEL_158;
        }
        v193 = env;
        if (Long.TYPE == 0) {
            // label LABEL_374:
            v176 = NativeSupport.raw(a1);
            // goto LABEL_188;
        }
        v209 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v195[4] = v209;
        v195[5] = Long.TYPE;
        v212 = MethodType.methodType();
        v50 = env;
        if (Object.class == 0) {
            // goto LABEL_187;
        }
        v214 = NativeSupport.raw(a1, 3, Object.class, 0, v195, v184);
        v214[0] = v175;
        v214[1] = "\u00ef";
        v214[2] = v212;
        v491 = InternalUtil.invokeMethodHandle();
        v491 = InternalUtil.spreadOf();
        v220 = NewGlobalRef(v491);
        v491 = sub_46EF4360ED20(a1, 54979, v220);
        // goto LABEL_54;
        // label LABEL_158:
        v176 = NativeSupport.exceptionOccurred();
        // label LABEL_188:
        v223 = env;
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_386;
        }
        if ((NativeSupport.raw(a1, v176, IllegalArgumentException.class)) == 0) {
            if ((v176 instanceof IllegalArgumentException) == 0) {
                // goto LABEL_388;
            }
            // label LABEL_238:
            // goto LABEL_239;
        }
        if (((int)(NativeSupport.raw(54980, v491))) != 0) {
            // label LABEL_191:
            v226 = env;
            v227 = NativeSupport.raw(a1, 3, Object.class, 0);
            v227[0] = v176;
            v233 = Long.valueOf();
            v227[1] = v233;
            v234 = Long.valueOf();
            v227[2] = v234;
            v238 = InternalUtil.invokeSpread();
            if (v238 != 0) {
                Throw();
            } else {
                v463 = env;
                if (NullPointerException.class == 0) {
                    v241 = NativeSupport.raw(a1);
                    // goto LABEL_236;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_209;
            // goto LABEL_235;
        }
        // label LABEL_209:
        v241 = NativeSupport.exceptionOccurred();
        // label LABEL_236:
        v279 = env;
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_345;
        }
        if ((NativeSupport.raw(a1, v241, IllegalArgumentException.class)) == 0) {
            // goto LABEL_388;
        }
        // goto LABEL_238;
        v226 = env;
        if (Class.class == 0) {
            // goto LABEL_235;
        }
        v243 = NativeSupport.raw(a1, 3, Class.class, 0);
        v226 = env;
        // label LABEL_235:
        v241 = NativeSupport.raw(a1);
        // goto LABEL_236;
        NativeSupport.raw(a1, v243, 2, v246);
        if (methodType == 0) {
            // goto LABEL_209;
        }
        v250 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_209;
        }
        // goto LABEL_209;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_209;
        }
        v252 = env;
        if (self.findStatic == 0) {
            v241 = NativeSupport.raw(a1);
            // goto LABEL_236;
        }
        v479 = NativeSupport.raw(a1, aBxes);
        v240.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_209;
        }
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_378;
        }
        v258 = env;
        if (Class.class == 0) {
            // goto LABEL_375;
        }
        v259 = NativeSupport.raw(a1, 3, Class.class, 0, v479, v250);
        v258 = env;
        if (Object.class == 0) {
            // goto LABEL_375;
        }
        NativeSupport.raw(a1, v259, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_234;
        }
        v264 = env;
        if (Long.TYPE == 0) {
            v277 = NativeSupport.raw(a1);
            // goto LABEL_424;
        }
        v266 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v259[1] = v266;
        v259[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_234;
        }
        v269 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_234;
        }
        v258 = env;
        if (Object.class == 0) {
            // label LABEL_375:
            v277 = NativeSupport.raw(a1);
            // goto LABEL_424;
        }
        v271 = NativeSupport.raw(a1, 3, Object.class, 0, v259);
        v271[0] = v240;
        v271[1] = "\u00c9";
        v271[2] = v269;
        v491 = InternalUtil.invokeMethodHandle();
        v491 = InternalUtil.spreadOf();
        v466 = NewGlobalRef(v491);
        v491 = sub_46EF4360ED20(a1, 54980, v466);
        // goto LABEL_191;
        // label LABEL_234:
        v277 = NativeSupport.exceptionOccurred();
        // label LABEL_424:
        if ((v277 instanceof IllegalArgumentException) == 0) {
            // goto LABEL_441;
        }
        // label LABEL_239:
        if (((int)(NativeSupport.raw(54981, v491))) != 0) {
            // goto LABEL_240;
        }
        if (Object.class == 0) {
            // goto LABEL_256;
        }
        if (lookup == 0) {
            // goto LABEL_256;
        }
        v295 = Object.lookup();
        // goto LABEL_256;
        v281 = env;
        if (Class.class == 0) {
            // goto LABEL_282;
        }
        v298 = NativeSupport.raw(a1, 3, Class.class, 0);
        v281 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_282;
        }
        NativeSupport.raw(a1, v298, 0, MethodHandles.Lookup.class);
        v281 = env;
        if (String.class == 0) {
            // goto LABEL_282;
        }
        NativeSupport.raw(a1, v298, 1, String.class);
        v281 = env;
        if (MethodType.class == 0) {
            // goto LABEL_282;
        }
        NativeSupport.raw(a1, v298, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_256;
        }
        v305 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_256;
        }
        // goto LABEL_256;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_256;
        }
        v307 = env;
        if (self.findStatic == 0) {
            v296 = NativeSupport.raw(a1);
            // goto LABEL_283;
        }
        v481 = NativeSupport.raw(a1, aBxes);
        v295.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_256;
        }
        if (IllegalArgumentException.class == 0) {
            // label LABEL_378:
            NativeSupport.exceptionOccurred();
            // label LABEL_387:
            // goto LABEL_388;
        }
        v313 = env;
        if (Class.class == 0) {
            // goto LABEL_376;
        }
        v314 = NativeSupport.raw(a1, 3, Class.class, 0, v481, v305);
        v313 = env;
        if (Object.class == 0) {
            // goto LABEL_376;
        }
        NativeSupport.raw(a1, v314, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_281;
        }
        v319 = env;
        if (Long.TYPE == 0) {
            v332 = NativeSupport.raw(a1);
            // goto LABEL_431;
        }
        v321 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v314[1] = v321;
        v314[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_281;
        }
        v324 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_281;
        }
        v313 = env;
        if (Object.class == 0) {
            // label LABEL_376:
            v332 = NativeSupport.raw(a1);
            // goto LABEL_431;
        }
        v326 = NativeSupport.raw(a1, 3, Object.class, 0, v314);
        v326[0] = v295;
        v326[1] = "\u00c9";
        v326[2] = v324;
        v491 = InternalUtil.invokeMethodHandle();
        v491 = InternalUtil.spreadOf();
        v471 = NewGlobalRef(v491);
        v491 = sub_46EF4360ED20(a1, 54981, v471);
        // label LABEL_240:
        v281 = env;
        v282 = NativeSupport.raw(a1, 3, Object.class, 0);
        v282[0] = v277;
        if (Long.class == 0) {
            // goto LABEL_256;
        }
        if (Long.class == 0) {
            // goto LABEL_256;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_256;
        }
        v288 = Long.valueOf();
        v282[1] = v288;
        if (NativeSupport.hasException()) {
            // goto LABEL_256;
        }
        v289 = Long.valueOf();
        v282[2] = v289;
        if (NativeSupport.hasException()) {
            // goto LABEL_256;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_256;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_256;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_256;
        }
        v293 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_256;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_256;
        }
        if (v293 != 0) {
            Throw();
            // label LABEL_256:
            v296 = NativeSupport.exceptionOccurred();
            // goto LABEL_283;
        }
        v468 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_256;
        v296 = NativeSupport.raw(a1);
        // label LABEL_283:
        v279 = env;
        if ((NativeSupport.raw(a1, v296, IllegalArgumentException.class)) != 0) {
            // label LABEL_285:
            // goto LABEL_286;
        }
        // label LABEL_388:
        v401 = env;
        // goto LABEL_389;
        // label LABEL_345:
        NativeSupport.raw(a1);
        // goto LABEL_388;
        // label LABEL_282:
        v296 = NativeSupport.raw(a1);
        // goto LABEL_283;
        // label LABEL_281:
        v332 = NativeSupport.exceptionOccurred();
        // label LABEL_431:
        if ((v332 instanceof IllegalArgumentException) == 0) {
            // goto LABEL_441;
        }
        // label LABEL_286:
        if (((int)(NativeSupport.raw(54985, v491))) != 0) {
            // goto LABEL_287;
        }
        if (Object.class == 0) {
            // goto LABEL_303;
        }
        if (lookup == 0) {
            // goto LABEL_303;
        }
        v350 = Object.lookup();
        // goto LABEL_303;
        v336 = env;
        if (Class.class == 0) {
            // goto LABEL_329;
        }
        v353 = NativeSupport.raw(a1, 3, Class.class, 0);
        v336 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_329;
        }
        NativeSupport.raw(a1, v353, 0, MethodHandles.Lookup.class);
        v336 = env;
        if (String.class == 0) {
            // goto LABEL_329;
        }
        NativeSupport.raw(a1, v353, 1, String.class);
        v336 = env;
        if (MethodType.class == 0) {
            // goto LABEL_329;
        }
        NativeSupport.raw(a1, v353, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_303;
        }
        v360 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_303;
        }
        // goto LABEL_303;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_303;
        }
        v362 = env;
        if (self.findStatic == 0) {
            v351 = NativeSupport.raw(a1);
            // goto LABEL_330;
        }
        v483 = NativeSupport.raw(a1, aBxes);
        v350.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_303;
        }
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_378;
        }
        v368 = env;
        if (Class.class == 0) {
            // goto LABEL_438;
        }
        v369 = NativeSupport.raw(a1, 3, Class.class, 0, v483, v360);
        v368 = env;
        if (Object.class == 0) {
            // goto LABEL_438;
        }
        NativeSupport.raw(a1, v369, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_328:
            v387 = NativeSupport.exceptionOccurred();
            // goto LABEL_439;
        }
        v374 = env;
        if (Long.TYPE == 0) {
            v387 = NativeSupport.raw(a1);
            // goto LABEL_439;
        }
        v376 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v369[1] = v376;
        v369[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_328;
        }
        v379 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_328;
        }
        v368 = env;
        if (Object.class == 0) {
            // label LABEL_438:
            v387 = NativeSupport.raw(a1);
            // label LABEL_439:
            if ((v387 instanceof IllegalArgumentException) != 0) {
                // goto LABEL_333;
            }
            // label LABEL_441:
            v401 = env;
            // goto LABEL_389;
        }
        v381 = NativeSupport.raw(a1, 3, Object.class, 0, v369);
        v381[0] = v350;
        v381[1] = "\u00c9";
        v381[2] = v379;
        if (InternalUtil.class == 0) {
            // goto LABEL_328;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_328;
        }
        v491 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_328;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_328;
        }
        v491 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_328;
        }
        v476 = NewGlobalRef(v491);
        v491 = sub_46EF4360ED20(a1, 54985, v476);
        // label LABEL_287:
        v336 = env;
        if (Object.class == 0) {
            // label LABEL_329:
            v351 = NativeSupport.raw(a1);
            // goto LABEL_330;
        }
        v337 = NativeSupport.raw(a1, 3, Object.class, 0);
        v337[0] = v387;
        if (Long.class == 0) {
            // goto LABEL_303;
        }
        if (Long.class == 0) {
            // goto LABEL_303;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_303;
        }
        v343 = Long.valueOf();
        v337[1] = v343;
        if (NativeSupport.hasException()) {
            // goto LABEL_303;
        }
        v344 = Long.valueOf();
        v337[2] = v344;
        if (NativeSupport.hasException()) {
            // goto LABEL_303;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_303;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_303;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_303;
        }
        v348 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_303;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_303;
        }
        if (v348 != 0) {
            Throw();
            // label LABEL_303:
            v351 = NativeSupport.exceptionOccurred();
            // goto LABEL_330;
        }
        v473 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_303;
        v351 = NativeSupport.raw(a1);
        // label LABEL_330:
        v279 = env;
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_345;
        }
        if ((NativeSupport.raw(a1, v351, IllegalArgumentException.class)) == 0) {
            // goto LABEL_388;
        }
        // label LABEL_332:
        // label LABEL_333:
        if (((int)(NativeSupport.raw(54987, v491))) == 0) {
            v404 = Object.lookup();
            return 0.0;
            v406 = new Class[3];
            v406[0] = MethodHandles.Lookup.class;
            v406[1] = String.class;
            v406[2] = MethodType.class;
            v413 = MethodType.methodType();
            return 0.0;
            v404.findStatic();
            return 0.0;
            v418 = new Class[3];
            v418[0] = Object.class;
            v418[1] = Long.TYPE;
            v418[2] = Long.TYPE;
            v427 = MethodType.methodType();
            v429 = new Object[3];
            v429[0] = v404;
            v429[1] = "\u00c9";
            v429[2] = v427;
            v491 = InternalUtil.invokeMethodHandle();
            v491 = InternalUtil.spreadOf();
            v435 = NewGlobalRef(v491);
            v491 = sub_46EF4360ED20(a1, 54987, v435);
        }
        v390 = new Object[3];
        v390[0] = v351;
        v395 = Long.valueOf();
        v390[1] = v395;
        v396 = Long.valueOf();
        v390[2] = v396;
        v400 = InternalUtil.invokeSpread();
        if (v400 != 0) {
            v401 = env;
            // label LABEL_389:
            NativeSupport.raw(a1);
            return 0.0;
        }
        // goto LABEL_416;
    }

    // native EA: 0x46ef380b5410  (([Ljava/lang/Object;)D)
    // lift confidence: low
    private static double J(Object[] arg0) {
            byte v12;
            long v15;
            byte v18;
            int v20;
            byte v23;
            byte v27;
            int v31;
            long v36;
            long v42;
            long v43;
            long v44;
            long v48;
            long v51;
            long v54;
            long v59;
            long v69;
            long v71;
            long v77;
            long v79;
            long v80;
            long v86;
            long v87;
            long v88;
            long v94;
            long v95;
            long v99;
            byte v101;
            long v104;
            long v105;
            long v107;
            long v108;
            long v114;
            long v115;
            long v116;
            long v122;
            long v123;
            long v127;
            byte v129;
            long v131;
            long v133;
            long v139;
            long v141;
            long v146;
            long v148;
            long v154;
            long v162;
            long v165;
            long v167;
            long v173;
            long v176;
            long v178;
            long v179;
            long v185;
            long v186;
            long v190;
            long v192;
            long v193;
            long v195;
            long v197;
            long v200;
            long v203;
            long v205;
            long v212;
            long v214;
            long v220;
            long v228;
            long v231;
            long v233;
            long v239;
            long v240;
            long v242;
            long v246;
            long v247;
            long v253;
            long v254;
            long v258;
            long v260;
            long v261;
            long v262;
            long v265;
            long v270;
            long v272;
            long v279;
            long v281;
            long v287;
            long v288;
            long v293;
            long v295;
            long v298;
            long v300;
            long v306;
            long v309;
            long v314;
            long v315;
            long v321;
            long v323;
            long v330;
            long v335;
            long v344;
            long v346;
            long v352;
            long v354;
            long v357;
            long v361;
            long v363;
            long v369;
            long v370;
            long v375;
            long v377;
            long v380;
            long v382;
            long v388;
            long v391;
            long v396;
            long v397;
            long v402;
            long v404;
            long v411;
            long v416;
            long v425;
            long v427;
            long v433;
            long v435;
            long v437;
            long v439;
            long v446;
            long v451;
            long v460;
            long v462;
            long v468;
            long v470;
            long v475;
            long v476;
            long v481;
            long v483;
            long v485;
            long v487;
            long v491;
            long v493;
            long v499;
            long v500;
            long v501;
            long v503;
            long v505;
            long v506;
            long v507;

        if (arg0 == 0) {
            // goto LABEL_276;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_277;
        }
        if ((arg0[0] instanceof o_) == 0) {
            // goto LABEL_54;
        }
        if (arg0.length <= 4) {
            // goto LABEL_6;
        }
        v12 = arg0[4] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_56;
        }
        if (arg0[4] == 0) {
            // goto LABEL_276;
        }
        v15 = arg0[4].longValue();
        if (arg0.length <= 3) {
            // goto LABEL_6;
        }
        v18 = arg0[3] instanceof Integer;
        if (v18 == 0) {
            // goto LABEL_56;
        }
        if (arg0[3] == 0) {
            // goto LABEL_276;
        }
        v20 = arg0[3].intValue();
        if (arg0.length <= 5) {
            // goto LABEL_6;
        }
        v23 = arg0[5] instanceof Boolean;
        if (v23 == 0) {
            // goto LABEL_56;
        }
        if (arg0[5] == 0) {
            // goto LABEL_276;
        }
        LOBYTE(v501) = arg0[5].booleanValue();
        if (arg0.length <= 2) {
            // goto LABEL_6;
        }
        v27 = arg0[2] instanceof Integer;
        if (v27 == 0) {
            // label LABEL_56:
            // goto LABEL_55;
        }
        if (arg0[2] == 0) {
            // goto LABEL_276;
        }
        arg0[2].intValue();
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        if ((arg0[1] instanceof Integer) == 0) {
            // label LABEL_54:
            // label LABEL_55:
            // goto LABEL_277;
        }
        if (arg0[1] == 0) {
            // label LABEL_276:
            // label LABEL_277:
            // goto LABEL_278;
        }
        v31 = arg0[1].intValue();
        if (((int)(NativeSupport.raw(54993, v499))) == 0) {
            v503 = Object.lookup();
            v51 = new Class[3];
            v54 = env;
            NativeSupport.raw(a1, v51, 0, MethodHandles.Lookup.class);
            v51[1] = String.class;
            v51[2] = MethodType.class;
            v59 = MethodType.methodType();
            v500 = v503.findStatic();
            return 0.0;
            v505 = new Class[2];
            v505[0] = Long.TYPE;
            v505[1] = Long.TYPE;
            v69 = MethodType.methodType();
            v71 = new Object[3];
            v71[0] = v503;
            v71[1] = "\u00c9";
            v71[2] = v69;
            v499 = InternalUtil.invokeMethodHandle();
            v499 = InternalUtil.spreadOf();
            v77 = NewGlobalRef(v499);
            v499 = sub_46EF4360ED20(a1, 54993, v77);
        }
        v36 = new Object[2];
        v42 = Long.valueOf();
        v43 = env;
        NativeSupport.raw(a1, v36, 0, v42);
        v44 = Long.valueOf();
        v36[1] = v44;
        v48 = InternalUtil.invokeSpread();
        v503 = v20;
        v506 = v31;
        if ((v48 == 0) || (v15 < 0x983745A52B5828A0)) {
            // label LABEL_83:
            if (((int)(NativeSupport.raw(55003, v499))) != 0) {
                // goto LABEL_84;
            }
            // label LABEL_110:
            v105 = NativeSupport.exceptionOccurred();
            // goto LABEL_166;
            v79 = env;
            v133 = NativeSupport.raw(a1, 3, Class.class, 0);
            v79 = env;
            NativeSupport.raw(a1, v133, 0, MethodHandles.Lookup.class);
            v79 = env;
            NativeSupport.raw(a1, v133, 1, String.class);
            v79 = env;
            NativeSupport.raw(a1, v133, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_110;
            }
            v139 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            // goto LABEL_110;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_110;
            }
            v141 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, aBxes);
                v505 = v104.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_110;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_110;
                }
                v146 = env;
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v79 = env;
                if (Class.class == 0) {
                    // goto LABEL_165;
                }
                v148 = NativeSupport.raw(a1, 6, Class.class, 0);
                v79 = env;
                if (Object.class == 0) {
                    // goto LABEL_165;
                }
                NativeSupport.raw(a1, v148, 0, Object.class);
                if (Integer.class == 0) {
                    // goto LABEL_110;
                }
                v146 = env;
                v154 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v148[1] = v154;
                v148[2] = Integer.TYPE;
                v148[3] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_110;
                }
                v146 = env;
                v162 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v148[4] = v162;
                v148[5] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_110;
                }
                v165 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_110;
                }
                v79 = env;
                v167 = NativeSupport.raw(a1, 3, Object.class, 0, v148, v139);
                v167[0] = v104;
                v167[1] = "\u00ef";
                v167[2] = v165;
                v499 = InternalUtil.invokeMethodHandle();
                v499 = InternalUtil.spreadOf();
                v173 = NewGlobalRef(v499);
                v499 = sub_46EF4360ED20(a1, 55003, v173);
                // label LABEL_84:
                v79 = env;
                v80 = NativeSupport.raw(a1, 6, Object.class, 0);
                v80[0] = arg0[0];
                v86 = Integer.valueOf();
                v80[1] = v86;
                v87 = Integer.valueOf();
                v80[2] = v87;
                v88 = Integer.valueOf();
                v80[3] = v88;
                v94 = Long.valueOf();
                v80[4] = v94;
                v95 = Long.valueOf();
                v80[5] = v95;
                v99 = InternalUtil.invokeSpread();
                v101 = v99.booleanValue();
                if ((v15 >= 0x8527A0C1C331E3F8) && (v48 != 0)) {
                    if (v101 != 0) {
                        return 0.0;
                    }
                }
                if (v501 == 0) {
                    return 0.0;
                }
                NativeSupport.raw(a1);
                return 0.0;
                v501 = NativeSupport.exceptionOccurred();
                v435 = env;
                if (IllegalArgumentException.class != 0) {
                    if ((NativeSupport.raw(a1, v501, IllegalArgumentException.class)) != 0) {
                        if (((int)(NativeSupport.raw(55011, v499))) == 0) {
                            v437 = Object.lookup();
                            return 0.0;
                            v439 = new Class[3];
                            v439[0] = MethodHandles.Lookup.class;
                            v439[1] = String.class;
                            v439[2] = MethodType.class;
                            v446 = MethodType.methodType();
                            return 0.0;
                            v437.findStatic();
                            return 0.0;
                            v451 = new Class[3];
                            v451[0] = Object.class;
                            v451[1] = Long.TYPE;
                            v451[2] = Long.TYPE;
                            v460 = MethodType.methodType();
                            v462 = new Object[3];
                            v462[0] = v437;
                            v462[1] = "\u00c9";
                            v462[2] = v460;
                            v499 = InternalUtil.invokeMethodHandle();
                            v499 = InternalUtil.spreadOf();
                            v468 = NewGlobalRef(v499);
                            v499 = sub_46EF4360ED20(a1, 55011, v468);
                        }
                        v470 = new Object[3];
                        v470[0] = v501;
                        v475 = Long.valueOf();
                        v470[1] = v475;
                        v476 = Long.valueOf();
                        v470[2] = v476;
                        v240 = InternalUtil.invokeSpread();
                        // goto LABEL_422;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v262 = env;
                // goto LABEL_349;
                // goto LABEL_110;
                // goto LABEL_165;
                // goto LABEL_110;
                // goto LABEL_165;
                v105 = NativeSupport.raw(a1);
            } else {
                v105 = NativeSupport.raw(a1);
            }
            // label LABEL_166:
            v176 = env;
            if (IllegalArgumentException.class == 0) {
                // goto LABEL_347;
            }
            if ((NativeSupport.raw(a1, v105, IllegalArgumentException.class)) == 0) {
                // goto LABEL_348;
            }
            if (((int)(NativeSupport.raw(55006, v499))) != 0) {
                // label LABEL_169:
                v178 = env;
                v179 = NativeSupport.raw(a1, 3, Object.class, 0);
                v179[0] = v105;
                if (Long.class == 0) {
                    // goto LABEL_183;
                }
                if (Long.class == 0) {
                    // goto LABEL_183;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_183;
                }
                v185 = Long.valueOf();
                v179[1] = v185;
                if (NativeSupport.hasException()) {
                    // goto LABEL_183;
                }
                v186 = Long.valueOf();
                v179[2] = v186;
                if (NativeSupport.hasException()) {
                    // goto LABEL_183;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_183;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_183;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_183;
                }
                v190 = InternalUtil.invokeSpread();
                v192 = env;
                if (NativeSupport.hasException()) {
                    v193 = NativeSupport.raw(a1);
                    // goto LABEL_263;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_183;
                }
                if (v190 != 0) {
                    Throw(v190);
                    // goto LABEL_183;
                }
                v485 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_183;
                v193 = NativeSupport.raw(a1);
                // label LABEL_263:
                v176 = env;
                if ((NativeSupport.raw(a1, v193, IllegalArgumentException.class)) != 0) {
                    // label LABEL_265:
                    if (((int)(NativeSupport.raw(55009, v499))) == 0) {
                        v321 = Object.lookup();
                        return 0.0;
                        v323 = new Class[3];
                        v323[0] = MethodHandles.Lookup.class;
                        v323[1] = String.class;
                        v323[2] = MethodType.class;
                        v330 = MethodType.methodType();
                        return 0.0;
                        v501 = v321.findStatic();
                        return 0.0;
                        v335 = new Class[3];
                        v335[0] = Object.class;
                        v335[1] = Long.TYPE;
                        v335[2] = Long.TYPE;
                        v344 = MethodType.methodType();
                        v346 = new Object[3];
                        v346[0] = v321;
                        v346[1] = "\u00c9";
                        v346[2] = v344;
                        v499 = InternalUtil.invokeMethodHandle();
                        v499 = InternalUtil.spreadOf();
                        v352 = NewGlobalRef(v499);
                        v499 = sub_46EF4360ED20(a1, 55009, v352);
                    }
                    v309 = new Object[3];
                    v309[0] = v193;
                    v314 = Long.valueOf();
                    v309[1] = v314;
                    v315 = Long.valueOf();
                    v309[2] = v315;
                    v240 = InternalUtil.invokeSpread();
                    if (v240 != 0) {
                        // goto LABEL_229;
                    }
                    // goto LABEL_276;
                }
                // label LABEL_348:
                v262 = env;
                // goto LABEL_349;
                // label LABEL_347:
                NativeSupport.raw(a1);
                // goto LABEL_348;
                // label LABEL_262:
                v193 = NativeSupport.raw(a1);
                // goto LABEL_263;
            }
            if (Object.class == 0) {
                // goto LABEL_183;
            }
            if (lookup == 0) {
                // goto LABEL_183;
            }
            v195 = Object.lookup();
            // goto LABEL_183;
            v178 = env;
            if (Class.class == 0) {
                // goto LABEL_262;
            }
            v272 = NativeSupport.raw(a1, 3, Class.class, 0);
            v178 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_262;
            }
            NativeSupport.raw(a1, v272, 0, MethodHandles.Lookup.class);
            v178 = env;
            if (String.class == 0) {
                // goto LABEL_262;
            }
            NativeSupport.raw(a1, v272, 1, String.class);
            v178 = env;
            if (MethodType.class == 0) {
                // goto LABEL_262;
            }
            NativeSupport.raw(a1, v272, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_183;
            }
            v279 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_183;
            }
            // goto LABEL_183;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_183;
            }
            v281 = env;
            if (self.findStatic == 0) {
                v193 = NativeSupport.raw(a1);
                // goto LABEL_263;
            }
            v491 = NativeSupport.raw(a1, aBxes);
            v501 = v195.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_183:
                v193 = NativeSupport.exceptionOccurred();
                // goto LABEL_263;
            }
            v287 = env;
            v288 = NativeSupport.raw(a1, 3, Class.class, 0, v491, v279, MethodHandles.Lookup.class);
            v287 = env;
            NativeSupport.raw(a1, v288, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_261;
            }
            v293 = env;
            if (Long.TYPE == 0) {
                v306 = NativeSupport.raw(a1);
                // goto LABEL_438;
            }
            v295 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v288[1] = v295;
            v288[2] = Long.TYPE;
            // label LABEL_261:
            v306 = NativeSupport.exceptionOccurred();
            // label LABEL_438:
            if ((v306 instanceof IllegalArgumentException) == 0) {
                // goto LABEL_229;
            }
            // goto LABEL_265;
            v287 = env;
            v300 = NativeSupport.raw(a1, 3, Object.class, 0, v288);
            v300[0] = v195;
            v300[1] = "\u00c9";
            v300[2] = v298;
            v499 = InternalUtil.invokeMethodHandle();
            v499 = InternalUtil.spreadOf();
            v481 = NewGlobalRef(v499);
            v499 = sub_46EF4360ED20(a1, 55006, v481);
            // goto LABEL_169;
            // goto LABEL_261;
            v306 = NativeSupport.raw(a1);
            // goto LABEL_438;
            // goto LABEL_378;
            // label LABEL_165:
            v105 = NativeSupport.raw(a1);
            // goto LABEL_166;
        }
        if (((int)(NativeSupport.raw(54996, v499))) != 0) {
            // label LABEL_112:
            v107 = env;
            v108 = NativeSupport.raw(a1, 6, Object.class, 0, v36);
            v108[0] = arg0[0];
            v114 = Integer.valueOf();
            v108[1] = v114;
            v115 = Integer.valueOf();
            v108[2] = v115;
            v116 = Integer.valueOf();
            v108[3] = v116;
            v122 = Long.valueOf();
            v108[4] = v122;
            v123 = Long.valueOf();
            v108[5] = v123;
            v127 = InternalUtil.invokeSpread();
            v129 = v127.booleanValue();
            if (v129 == 0) {
                return 0.0;
            }
            // goto LABEL_83;
            // goto LABEL_136;
            // goto LABEL_212;
        }
        // label LABEL_136:
        v131 = NativeSupport.exceptionOccurred();
        // goto LABEL_213;
        v107 = env;
        if (Class.class == 0) {
            // goto LABEL_212;
        }
        v197 = NativeSupport.raw(a1, 3, Class.class, 0);
        v107 = env;
        // label LABEL_212:
        v131 = NativeSupport.raw(a1);
        // goto LABEL_213;
        NativeSupport.raw(a1, v197, 2, v200);
        if (methodType == 0) {
            // goto LABEL_136;
        }
        v203 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_136;
        }
        if (di.class == 0) {
            // goto LABEL_136;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_136;
        }
        v205 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, aBxes);
            v500 = MethodType.methodType.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            if (Boolean.class == 0) {
                // goto LABEL_136;
            }
            v212 = env;
            v507 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v107 = env;
            if (Class.class == 0) {
                // goto LABEL_212;
            }
            v214 = NativeSupport.raw(a1, 6, Class.class, 0);
            v107 = env;
            if (Object.class == 0) {
                // goto LABEL_212;
            }
            NativeSupport.raw(a1, v214, 0, Object.class);
            if (Integer.class == 0) {
                // goto LABEL_136;
            }
            v212 = env;
            v220 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v214[1] = v220;
            v214[2] = Integer.TYPE;
            v214[3] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_136;
            }
            v212 = env;
            v228 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v214[4] = v228;
            v214[5] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_136;
            }
            v231 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            v107 = env;
            v233 = NativeSupport.raw(a1, 3, Object.class, 0, v214, v203);
            v233[0] = MethodType.methodType;
            v233[1] = "\u00ef";
            v233[2] = v231;
            v499 = InternalUtil.invokeMethodHandle();
            v499 = InternalUtil.spreadOf();
            v239 = NewGlobalRef(v499);
            v499 = sub_46EF4360ED20(a1, 54996, v239);
            // goto LABEL_112;
            // goto LABEL_136;
            // goto LABEL_212;
            v131 = NativeSupport.raw(a1);
        } else {
            v131 = NativeSupport.raw(a1);
        }
        // label LABEL_213:
        v242 = env;
        if ((NativeSupport.raw(a1, v131, IllegalArgumentException.class)) != 0) {
            if (((int)(NativeSupport.raw(54999, v499))) != 0) {
                // goto LABEL_216;
            }
            if (Object.class == 0) {
                // goto LABEL_236;
            }
            if (lookup == 0) {
                // goto LABEL_236;
            }
            v270 = Object.lookup();
            // goto LABEL_236;
            v246 = env;
            if (Class.class == 0) {
                // goto LABEL_333;
            }
            v354 = NativeSupport.raw(a1, 3, Class.class, 0);
            v246 = env;
            // label LABEL_333:
            v261 = NativeSupport.raw(a1);
            // goto LABEL_334;
            NativeSupport.raw(a1, v354, 2, v357);
            if (methodType == 0) {
                // goto LABEL_236;
            }
            v361 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_236;
            }
            // goto LABEL_236;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_236;
            }
            v363 = env;
            if (self.findStatic == 0) {
                v261 = NativeSupport.raw(a1);
                // goto LABEL_334;
            }
            v493 = NativeSupport.raw(a1, aBxes);
            v501 = v270.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_236;
            }
            if (IllegalArgumentException.class == 0) {
                // label LABEL_378:
                v240 = NativeSupport.exceptionOccurred();
                // goto LABEL_228;
            }
            v369 = env;
            v370 = NativeSupport.raw(a1, 3, Class.class, 0, v493, v361, MethodHandles.Lookup.class);
            v369 = env;
            NativeSupport.raw(a1, v370, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_332;
            }
            v375 = env;
            if (Long.TYPE == 0) {
                v388 = NativeSupport.raw(a1);
                // goto LABEL_444;
            }
            v377 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v370[1] = v377;
            v370[2] = Long.TYPE;
            // label LABEL_332:
            v388 = NativeSupport.exceptionOccurred();
            // label LABEL_444:
            v265 = env;
            // goto LABEL_231;
            v369 = env;
            v382 = NativeSupport.raw(a1, 3, Object.class, 0, v370);
            v382[0] = v270;
            v382[1] = "\u00c9";
            v382[2] = v380;
            v499 = InternalUtil.invokeMethodHandle();
            v499 = InternalUtil.spreadOf();
            v483 = NewGlobalRef(v499);
            v499 = sub_46EF4360ED20(a1, 54999, v483);
            // label LABEL_216:
            v246 = env;
            v247 = NativeSupport.raw(a1, 3, Object.class, 0);
            v247[0] = v131;
            v253 = Long.valueOf();
            v247[1] = v253;
            v254 = Long.valueOf();
            v247[2] = v254;
            v258 = InternalUtil.invokeSpread();
            v260 = env;
            if (NativeSupport.hasException()) {
                v261 = NativeSupport.raw(a1);
                // label LABEL_334:
                v176 = env;
                if (IllegalArgumentException.class == 0) {
                    // goto LABEL_347;
                }
                if ((NativeSupport.raw(a1, v261, IllegalArgumentException.class)) == 0) {
                    // goto LABEL_348;
                }
                // goto LABEL_336;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v258 != 0) {
                    Throw(v258);
                } else {
                    v487 = env;
                    if (NullPointerException.class == 0) {
                        v261 = NativeSupport.raw(a1);
                        // goto LABEL_334;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_236:
            v261 = NativeSupport.exceptionOccurred();
            // goto LABEL_334;
            // goto LABEL_333;
            // goto LABEL_332;
            v388 = NativeSupport.raw(a1);
            // goto LABEL_444;
        }
        v265 = env;
        // label LABEL_231:
        if ((NativeSupport.raw(a1, v388, IllegalArgumentException.class)) == 0) {
            // goto LABEL_229;
        }
        // label LABEL_336:
        if (((int)(NativeSupport.raw(55001, v499))) == 0) {
            v402 = Object.lookup();
            return 0.0;
            v404 = new Class[3];
            v404[0] = MethodHandles.Lookup.class;
            v404[1] = String.class;
            v404[2] = MethodType.class;
            v411 = MethodType.methodType();
            return 0.0;
            v501 = v402.findStatic();
            return 0.0;
            v416 = new Class[3];
            v416[0] = Object.class;
            v416[1] = Long.TYPE;
            v416[2] = Long.TYPE;
            v425 = MethodType.methodType();
            v427 = new Object[3];
            v427[0] = v402;
            v427[1] = "\u00c9";
            v427[2] = v425;
            v499 = InternalUtil.invokeMethodHandle();
            v499 = InternalUtil.spreadOf();
            v433 = NewGlobalRef(v499);
            v499 = sub_46EF4360ED20(a1, 55001, v433);
        }
        v391 = new Object[3];
        v391[0] = v388;
        v396 = Long.valueOf();
        v391[1] = v396;
        v397 = Long.valueOf();
        v391[2] = v397;
        v240 = InternalUtil.invokeSpread();
        // label LABEL_422:
        if (v240 != 0) {
            // goto LABEL_229;
        }
        // label LABEL_278:
    }

    // native EA: 0x46ef380ba960  (([Ljava/lang/Object;)D)
    // lift confidence: low
    private static double p(Object[] arg0) {
            byte v10;
            int v13;
            byte v17;
            byte v22;
            int v25;
            long v38;
            long v40;
            long v45;
            long v46;
            long v50;
            long v52;
            long v57;
            long v58;
            long v62;
            byte v66;
            long v70;
            long v72;
            long v73;
            long v76;
            long v80;
            long v82;
            long v87;
            long v89;
            long v95;
            long v103;
            long v106;
            long v108;
            long v114;
            long v116;
            long v122;
            long v123;
            long v124;
            long v130;
            long v131;
            long v135;
            long v138;
            long v140;
            long v141;
            long v148;
            long v150;
            long v155;
            long v157;
            long v163;
            long v171;
            long v174;
            long v176;
            long v182;
            long v184;
            long v190;
            long v191;
            long v192;
            long v198;
            long v199;
            long v203;
            long v205;
            long v207;
            long v209;
            long v212;
            long v218;
            long v221;
            long v227;
            long v229;
            long v235;
            long v238;
            long v244;
            long v251;
            long v260;
            long v262;
            long v266;
            long v267;
            long v274;
            long v277;
            long v279;
            long v280;
            long v283;
            long v287;
            long v289;
            long v295;
            long v296;
            long v301;
            long v303;
            long v306;
            long v308;
            long v314;
            long v323;
            long v325;
            long v329;
            long v334;
            long v340;
            long v344;
            long v346;
            long v347;
            long v350;
            long v354;
            long v356;
            long v362;
            long v363;
            long v368;
            long v370;
            long v373;
            long v375;
            long v381;
            long v382;
            long v384;
            long v390;
            long v391;
            long v395;
            long v397;
            long v399;
            long v406;
            long v413;
            long v422;
            long v424;
            long v430;
            long v432;
            long v437;
            long v438;
            long v442;
            long v446;
            long v450;
            long v452;
            long v453;
            long v456;
            long v460;
            long v462;
            long v468;
            long v469;
            long v470;
            long v474;
            long v476;
            long v479;
            long v481;
            long v487;
            long v488;
            long v490;
            long v496;
            long v497;
            long v501;
            long v503;
            long v505;
            long v507;
            long v511;
            long v513;
            long v520;
            long v525;
            long v534;
            long v536;
            long v542;
            long v544;
            long v549;
            long v550;
            long v554;
            long v555;
            long v557;
            long v559;
            long v565;
            long v566;
            long v570;
            long v572;
            long v574;
            long v582;
            long v584;
            long v586;
            long v593;
            long v595;
            long v596;
            long v597;
            int v599;
            int v600;
            long v602;

        if (arg0 == 0) {
            // goto LABEL_519;
        }
        if (arg0.length <= 7) {
            // label LABEL_3:
            // goto LABEL_520;
        }
        v10 = arg0[7] instanceof Integer;
        if (v10 == 0) {
            // goto LABEL_187;
        }
        if (arg0[7] == 0) {
            // goto LABEL_519;
        }
        v13 = arg0[7].intValue();
        if (arg0 == 0) {
            // goto LABEL_519;
        }
        if ((((int)4) >= arg0.length) || (((int)4) < 0)) {
            // goto LABEL_3;
        }
        v17 = arg0[4] instanceof Long;
        if (v17 == 0) {
            // goto LABEL_187;
        }
        if (arg0[4] == 0) {
            // goto LABEL_519;
        }
        if (arg0 == 0) {
            // goto LABEL_519;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_3;
        }
        v22 = arg0[1] instanceof Integer;
        if (v22 == 0) {
            // label LABEL_187:
            // label LABEL_188:
            // goto LABEL_520;
        }
        if (arg0[1] == 0) {
            // goto LABEL_519;
        }
        v25 = arg0[1].intValue();
        if (arg0 == 0) {
            // goto LABEL_519;
        }
        if ((((int)5) >= arg0.length) || (((int)5) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[5] instanceof Integer) == 0) {
            // goto LABEL_189;
        }
        if (arg0[5] == 0) {
            // goto LABEL_519;
        }
        v600 = arg0[5].intValue();
        if (arg0 == 0) {
            // goto LABEL_519;
        }
        if ((((int)6) >= arg0.length) || (((int)6) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[6] instanceof Integer) == 0) {
            // goto LABEL_189;
        }
        if (arg0[6] == 0) {
            // goto LABEL_519;
        }
        v599 = arg0[6].intValue();
        if (arg0 == 0) {
            // goto LABEL_519;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[2] instanceof Integer) == 0) {
            // goto LABEL_189;
        }
        if (arg0[2] == 0) {
            // goto LABEL_519;
        }
        v602 = arg0[2].intValue();
        if (arg0 == 0) {
            // goto LABEL_519;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof o_) == 0) {
            // label LABEL_189:
            // goto LABEL_188;
        }
        v38 = di.a ^ (*(arg0 + 1));
        if (((int)(NativeSupport.raw(55002, v593))) == 0) {
            v207 = Object.lookup();
            return 0.0;
            v209 = new Class[3];
            v212 = env;
            NativeSupport.raw(a1, v209, 0, MethodHandles.Lookup.class);
            v209[1] = String.class;
            v209[2] = MethodType.class;
            v218 = MethodType.methodType();
            v207.findStatic();
            return 0.0;
            v221 = new Class[2];
            v221[0] = Long.TYPE;
            v221[1] = Long.TYPE;
            v227 = MethodType.methodType();
            v229 = new Object[3];
            v229[0] = v207;
            v229[1] = "\u00c9";
            v229[2] = v227;
            v593 = InternalUtil.invokeMethodHandle();
            v593 = InternalUtil.spreadOf();
            v235 = NewGlobalRef(v593);
            v593 = sub_46EF4360ED20(a1, 55002, v235);
        }
        v40 = new Object[2];
        v45 = Long.valueOf();
        v40[0] = v45;
        v46 = Long.valueOf();
        v40[1] = v46;
        v50 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(55005, v593))) == 0) {
            v596 = Object.lookup();
            return 0.0;
            v238 = new Class[3];
            v238[0] = MethodHandles.Lookup.class;
            v238[1] = String.class;
            v238[2] = MethodType.class;
            v244 = MethodType.methodType();
            v596 = v596.findStatic();
            v251 = new Class[3];
            v251[0] = Object.class;
            v251[1] = Long.TYPE;
            v251[2] = Long.TYPE;
            v260 = MethodType.methodType();
            v262 = new Object[3];
            v262[0] = v596;
            v262[1] = "\u00ef";
            v262[2] = v260;
            v593 = InternalUtil.invokeMethodHandle();
            v593 = InternalUtil.spreadOf();
            v266 = NewGlobalRef(v593);
            v593 = sub_46EF4360ED20(a1, 55005, v266);
        }
        v52 = new Object[3];
        v52[0] = arg0[0];
        v57 = Long.valueOf();
        v52[1] = v57;
        v58 = Long.valueOf();
        v52[2] = v58;
        v62 = InternalUtil.invokeSpread();
        if (v50 == 0) {
            // label LABEL_297:
            return 0.0;
            v595 = 4;
            v323 = Integer.valueOf(v602);
            if (v602 != 0) {
                v602[0] = /*value unresolved*/ null;
                v325 = Integer.valueOf(v602);
                if (v602 != 0) {
                    v602[0] = /*value unresolved*/ null;
                    v329 = Long.valueOf(v38 ^ 0x7048AC325918);
        // [invalid target] v38 ^ 0x7048AC325918[0] = /*value unresolved*/ null;
                    v334 = Integer.valueOf(v25);
                    if (v25 != 0) {
                        v25[0] = /*value unresolved*/ null;
                        if (arg0[0] != 0) {
                            arg0[0][0] = /*value unresolved*/ null;
                            return 0.0;
                        }
                    }
                }
            }
            // label LABEL_519:
            // label LABEL_520:
            // goto LABEL_521;
        }
        if ((((int)3) >= arg0.length) || (((int)3) < 0)) {
            // label LABEL_247:
            v87 = env;
            if (ArrayIndexOutOfBoundsException.class == 0) {
                // goto LABEL_283;
            }
            NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
            // goto LABEL_249;
        }
        if (Integer.class == 0) {
            // goto LABEL_249;
        }
        v66 = arg0[3] instanceof Integer;
        if (v66 == 0) {
            // goto LABEL_247;
        }
        if (Integer.class == 0) {
            // goto LABEL_249;
        }
        if (self.intValue == 0) {
            // goto LABEL_249;
        }
        if (arg0[3] == 0) {
            // goto LABEL_247;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_249;
        }
        if (((int)(NativeSupport.raw(55007, v593))) != 0) {
            // goto LABEL_115;
        }
        if (Object.class == 0) {
            // goto LABEL_249;
        }
        if (lookup == 0) {
            // goto LABEL_249;
        }
        v70 = Object.lookup();
        // goto LABEL_249;
        v72 = env;
        if (Class.class == 0) {
            // goto LABEL_243;
        }
        v73 = NativeSupport.raw(a1, 3, Class.class, 0);
        v72 = env;
        // label LABEL_243:
        v267 = NativeSupport.raw(a1);
        // goto LABEL_250;
        NativeSupport.raw(a1, v73, 2, v76);
        if (methodType == 0) {
            // goto LABEL_249;
        }
        v80 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_249;
        }
        // goto LABEL_249;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_249;
        }
        v82 = env;
        if (self.findStatic == 0) {
            v267 = NativeSupport.raw(a1);
            // label LABEL_250:
            v274 = env;
            if (IllegalArgumentException.class == 0) {
                // label LABEL_293:
                NativeSupport.raw(a1);
                // label LABEL_452:
                // goto LABEL_556;
            }
            if ((NativeSupport.raw(a1, v267, IllegalArgumentException.class)) == 0) {
                if ((v267 instanceof IllegalArgumentException) == 0) {
                    // goto LABEL_556;
                }
                // goto LABEL_472;
            }
            if (((int)(NativeSupport.raw(55012, v593))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_469;
                }
                if (lookup == 0) {
                    // goto LABEL_469;
                }
                v277 = Object.lookup();
                // goto LABEL_469;
                v279 = env;
                if (Class.class == 0) {
                    // goto LABEL_369;
                }
                v280 = NativeSupport.raw(a1, 3, Class.class, 0);
                v279 = env;
                // label LABEL_369:
                v340 = NativeSupport.raw(a1);
                // goto LABEL_470;
                NativeSupport.raw(a1, v280, 2, v283);
                if (methodType == 0) {
                    // goto LABEL_469;
                }
                v287 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_469;
                }
                // goto LABEL_469;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_469;
                }
                v289 = env;
                if (self.findStatic == 0) {
                    v340 = NativeSupport.raw(a1);
                    // label LABEL_470:
                    v505 = env;
                    if (IllegalArgumentException.class == 0) {
                        // goto LABEL_555;
                    }
                    if ((NativeSupport.raw(a1, v340, IllegalArgumentException.class)) == 0) {
                        // goto LABEL_556;
                    }
                    // goto LABEL_472;
                }
                v582 = NativeSupport.raw(a1, aBxes);
                v277.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_469:
                    v340 = NativeSupport.exceptionOccurred();
                    // goto LABEL_470;
                }
                if (IllegalArgumentException.class == 0) {
                    // goto LABEL_451;
                }
                v295 = env;
                if (Class.class == 0) {
                    // goto LABEL_284;
                }
                v296 = NativeSupport.raw(a1, 3, Class.class, 0, v582, v287, MethodHandles.Lookup.class);
                v295 = env;
                if (Object.class == 0) {
                    // goto LABEL_284;
                }
                NativeSupport.raw(a1, v296, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_280;
                }
                v301 = env;
                if (Long.TYPE == 0) {
                    v314 = NativeSupport.raw(a1);
                    // goto LABEL_323;
                }
                v303 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v296[1] = v303;
                v296[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_280;
                }
                v306 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_280;
                }
                v295 = env;
                if (Object.class == 0) {
                    // label LABEL_284:
                    v314 = NativeSupport.raw(a1);
                    // goto LABEL_323;
                }
                v308 = NativeSupport.raw(a1, 3, Object.class, 0, v296);
                v308[0] = v277;
                v308[1] = "\u00c9";
                v308[2] = v306;
                // label LABEL_280:
                v314 = NativeSupport.exceptionOccurred();
                // label LABEL_323:
                if ((v314 instanceof IllegalArgumentException) == 0) {
                    // goto LABEL_523;
                }
                // label LABEL_325:
                if (((int)(NativeSupport.raw(55019, v593))) != 0) {
                    // goto LABEL_454;
                }
                if (Object.class == 0) {
                    // goto LABEL_541;
                }
                if (lookup == 0) {
                    // goto LABEL_541;
                }
                v344 = Object.lookup();
                // goto LABEL_541;
                v346 = env;
                if (Class.class == 0) {
                    // goto LABEL_538;
                }
                v347 = NativeSupport.raw(a1, 3, Class.class, 0);
                v346 = env;
                // label LABEL_538:
                v446 = NativeSupport.raw(a1);
                // goto LABEL_548;
                NativeSupport.raw(a1, v347, 2, v350);
                if (methodType == 0) {
                    // goto LABEL_541;
                }
                v354 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_541;
                }
                // goto LABEL_541;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_541;
                }
                v356 = env;
                if (self.findStatic == 0) {
                    v446 = NativeSupport.raw(a1);
                    // label LABEL_548:
                    v505 = env;
                    if (IllegalArgumentException.class == 0) {
                        // goto LABEL_555;
                    }
                    if ((NativeSupport.raw(a1, v446, IllegalArgumentException.class)) == 0) {
                        // goto LABEL_556;
                    }
                    // goto LABEL_550;
                }
                v584 = NativeSupport.raw(a1, aBxes);
                v344.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_541:
                    v446 = NativeSupport.exceptionOccurred();
                    // goto LABEL_548;
                }
                v362 = env;
                v363 = NativeSupport.raw(a1, 3, Class.class, 0, v584, v354, MethodHandles.Lookup.class);
                v362 = env;
                NativeSupport.raw(a1, v363, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_353:
                    v381 = NativeSupport.exceptionOccurred();
                    // goto LABEL_419;
                }
                v368 = env;
                if (Long.TYPE == 0) {
                    v381 = NativeSupport.raw(a1);
                    // label LABEL_419:
                    if ((v381 instanceof IllegalArgumentException) != 0) {
                        // goto LABEL_421;
                    }
                    // label LABEL_523:
                    v555 = env;
                    // goto LABEL_557;
                }
                v370 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v363[1] = v370;
                v363[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_353;
                }
                v373 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_353;
                }
                v362 = env;
                v375 = NativeSupport.raw(a1, 3, Object.class, 0, v363);
                v375[0] = v344;
                v375[1] = "\u00c9";
                v375[2] = v373;
                if (InternalUtil.class == 0) {
                    // goto LABEL_353;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_353;
                }
                v593 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_353;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_353;
                }
                v593 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_353;
                }
                v488 = NewGlobalRef(v593);
                v593 = sub_46EF4360ED20(a1, 55019, v488);
                // label LABEL_454:
                v346 = env;
                v490 = NativeSupport.raw(a1, 3, Object.class, 0);
                v490[0] = v381;
                v496 = Long.valueOf();
                v490[1] = v496;
                v497 = Long.valueOf();
                v490[2] = v497;
                v501 = InternalUtil.invokeSpread();
                if (v501 != 0) {
                    Throw();
                } else {
                    v572 = env;
                    if (NullPointerException.class == 0) {
                        v446 = NativeSupport.raw(a1);
                        // goto LABEL_548;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_541;
                // goto LABEL_538;
                v381 = NativeSupport.raw(a1);
                // goto LABEL_419;
                // label LABEL_451:
                NativeSupport.exceptionOccurred();
                // goto LABEL_452;
                v382 = NewGlobalRef(v593);
                v593 = sub_46EF4360ED20(a1, 55012, v382);
            }
            v279 = env;
            v384 = NativeSupport.raw(a1, 3, Object.class, 0);
            v384[0] = v501;
            v390 = Long.valueOf();
            v384[1] = v390;
            v391 = Long.valueOf();
            v384[2] = v391;
            v395 = InternalUtil.invokeSpread();
            if (v395 != 0) {
                Throw();
            } else {
                v503 = env;
                if (NullPointerException.class == 0) {
                    v340 = NativeSupport.raw(a1);
                    // goto LABEL_470;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_469;
            // goto LABEL_369;
        }
        NativeSupport.raw(a1, aBxes);
        v597 = v70.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_249;
        }
        if (Boolean.class == 0) {
            // goto LABEL_249;
        }
        v87 = env;
        if (Boolean.TYPE == 0) {
            // label LABEL_283:
            v267 = NativeSupport.raw(a1);
            // goto LABEL_250;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v72 = env;
        if (Class.class == 0) {
            // goto LABEL_243;
        }
        v89 = NativeSupport.raw(a1, 6, Class.class, 0);
        v72 = env;
        if (Object.class == 0) {
            // goto LABEL_243;
        }
        NativeSupport.raw(a1, v89, 0, Object.class);
        if (Integer.class == 0) {
            // label LABEL_249:
            v267 = NativeSupport.exceptionOccurred();
            // goto LABEL_250;
        }
        v87 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_283;
        }
        v95 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v89[1] = v95;
        v89[2] = Integer.TYPE;
        v89[3] = Integer.TYPE;
        if (Long.class == 0) {
            // goto LABEL_249;
        }
        v87 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_283;
        }
        v103 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v89[4] = v103;
        v89[5] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_249;
        }
        v106 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_249;
        }
        v72 = env;
        if (Object.class == 0) {
            // goto LABEL_243;
        }
        v108 = NativeSupport.raw(a1, 3, Object.class, 0, v89, v80);
        v108[0] = v70;
        v108[1] = "\u00ef";
        v108[2] = v106;
        if (InternalUtil.class == 0) {
            // goto LABEL_249;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_249;
        }
        v593 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_249;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_249;
        }
        v593 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_249;
        }
        v114 = NewGlobalRef(v593);
        v593 = sub_46EF4360ED20(a1, 55007, v114);
        // label LABEL_115:
        v72 = env;
        if (Object.class == 0) {
            // goto LABEL_243;
        }
        v116 = NativeSupport.raw(a1, 6, Object.class, 0);
        v116[0] = v395;
        if (Integer.class == 0) {
            // goto LABEL_249;
        }
        if (Integer.class == 0) {
            // goto LABEL_249;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_249;
        }
        v122 = Integer.valueOf();
        v116[1] = v122;
        if (NativeSupport.hasException()) {
            // goto LABEL_249;
        }
        v123 = Integer.valueOf();
        v116[2] = v123;
        if (NativeSupport.hasException()) {
            // goto LABEL_249;
        }
        v124 = Integer.valueOf();
        v116[3] = v124;
        if (NativeSupport.hasException()) {
            // goto LABEL_249;
        }
        if (Long.class == 0) {
            // goto LABEL_249;
        }
        if (Long.class == 0) {
            // goto LABEL_249;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_249;
        }
        v130 = Long.valueOf();
        v116[4] = v130;
        if (NativeSupport.hasException()) {
            // goto LABEL_249;
        }
        v131 = Long.valueOf();
        v116[5] = v131;
        if (NativeSupport.hasException()) {
            // goto LABEL_249;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_249;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_249;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_249;
        }
        v135 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_249;
        }
        if (Boolean.class == 0) {
            // goto LABEL_249;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_249;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_249;
        }
        if (((int)((int)(v135.booleanValue()))) != 0) {
            // label LABEL_296:
            // goto LABEL_297;
        }
        if (((int)(NativeSupport.raw(55014, v593))) != 0) {
            // goto LABEL_167;
        }
        if (Object.class == 0) {
            // goto LABEL_186;
        }
        if (lookup == 0) {
            // goto LABEL_186;
        }
        v138 = Object.lookup();
        // goto LABEL_186;
        v140 = env;
        v141 = NativeSupport.raw(a1, 3, Class.class, 0);
        v140 = env;
        NativeSupport.raw(a1, v141, 0, MethodHandles.Lookup.class);
        v140 = env;
        NativeSupport.raw(a1, v141, 1, String.class);
        v140 = env;
        NativeSupport.raw(a1, v141, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_186;
        }
        v148 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        // goto LABEL_186;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_186;
        }
        v150 = env;
        if (self.findStatic == 0) {
            v205 = NativeSupport.raw(a1);
            // goto LABEL_289;
        }
        NativeSupport.raw(a1, aBxes);
        v597 = v138.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (Boolean.class == 0) {
            // goto LABEL_186;
        }
        v155 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_287;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v140 = env;
        if (Class.class == 0) {
            // goto LABEL_288;
        }
        v157 = NativeSupport.raw(a1, 6, Class.class, 0);
        v140 = env;
        if (Object.class == 0) {
            // goto LABEL_288;
        }
        NativeSupport.raw(a1, v157, 0, Object.class);
        v155 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_287;
        }
        v163 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v157[1] = v163;
        v157[2] = Integer.TYPE;
        v157[3] = Integer.TYPE;
        v155 = env;
        v171 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v157[4] = v171;
        v157[5] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_186;
        }
        v174 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        v140 = env;
        v176 = NativeSupport.raw(a1, 3, Object.class, 0, v157, v148);
        v176[0] = v138;
        v176[1] = "\u00ef";
        v176[2] = v174;
        if (InternalUtil.class == 0) {
            // goto LABEL_186;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_186;
        }
        v593 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_186;
        }
        v593 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        v182 = NewGlobalRef(v593);
        v593 = sub_46EF4360ED20(a1, 55014, v182);
        // label LABEL_167:
        v140 = env;
        v184 = NativeSupport.raw(a1, 6, Object.class, 0);
        v184[0] = arg0[0];
        if (Integer.class == 0) {
            // goto LABEL_186;
        }
        if (Integer.class == 0) {
            // goto LABEL_186;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_186;
        }
        v190 = Integer.valueOf();
        v184[1] = v190;
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        v191 = Integer.valueOf();
        v184[2] = v191;
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        v192 = Integer.valueOf();
        v184[3] = v192;
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (Long.class == 0) {
            // goto LABEL_186;
        }
        if (Long.class == 0) {
            // goto LABEL_186;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_186;
        }
        v198 = Long.valueOf();
        v184[4] = v198;
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        v199 = Long.valueOf();
        v184[5] = v199;
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_186;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_186;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_186;
        }
        v203 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (Boolean.class == 0) {
            // goto LABEL_186;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_186;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (v38 <= 0x325C0BE3A9A63B67) {
            if (((int)((int)(v203.booleanValue()))) != 0) {
                // goto LABEL_296;
            }
            if (((int)(NativeSupport.raw(55029, v593))) == 0) {
                v397 = Object.lookup();
                return 0.0;
                v399 = new Class[3];
                v399[0] = MethodHandles.Lookup.class;
                v399[1] = String.class;
                v399[2] = MethodType.class;
                v406 = MethodType.methodType();
                return 0.0;
                v602 = v397.findStatic();
                v413 = new Class[3];
                v413[0] = Object.class;
                v413[1] = Long.TYPE;
                v413[2] = Long.TYPE;
                v422 = MethodType.methodType();
                v424 = new Object[3];
                v424[0] = v397;
                v424[1] = "\u00ef";
                v424[2] = v422;
                v593 = InternalUtil.invokeMethodHandle();
                v593 = InternalUtil.spreadOf();
                v430 = NewGlobalRef(v593);
                v593 = sub_46EF4360ED20(a1, 55029, v430);
            }
            v432 = new Object[3];
            v432[0] = v62;
            v437 = Long.valueOf();
            v432[1] = v437;
            v438 = Long.valueOf();
            v432[2] = v438;
            v442 = InternalUtil.invokeSpread();
        }
        if (((int)((int)(v442.booleanValue()))) == 0) {
        }
        if (arg0[0] != 0) {
            return 0.0;
        }
        // label LABEL_521:
        return 0.0;
        // goto LABEL_288;
        // goto LABEL_288;
        // label LABEL_287:
        v205 = NativeSupport.raw(a1);
        // goto LABEL_289;
        // label LABEL_186:
        v205 = NativeSupport.exceptionOccurred();
        // goto LABEL_289;
        // label LABEL_288:
        v205 = NativeSupport.raw(a1);
        // label LABEL_289:
        v274 = env;
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_293;
        }
        if ((NativeSupport.raw(a1, v205, IllegalArgumentException.class)) != 0) {
            // label LABEL_472:
            // goto LABEL_325;
        }
        if ((v205 instanceof IllegalArgumentException) == 0) {
            // goto LABEL_556;
        }
        // label LABEL_550:
        // label LABEL_421:
        if (((int)(NativeSupport.raw(55022, v593))) != 0) {
            // goto LABEL_525;
        }
        if (Object.class == 0) {
            // goto LABEL_546;
        }
        if (lookup == 0) {
            // goto LABEL_546;
        }
        v450 = Object.lookup();
        // goto LABEL_546;
        v452 = env;
        if (Class.class == 0) {
            // goto LABEL_543;
        }
        v453 = NativeSupport.raw(a1, 3, Class.class, 0);
        v452 = env;
        // label LABEL_543:
        v507 = NativeSupport.raw(a1);
        // goto LABEL_552;
        NativeSupport.raw(a1, v453, 2, v456);
        if (methodType == 0) {
            // goto LABEL_546;
        }
        v460 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_546;
        }
        // goto LABEL_546;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_546;
        }
        v462 = env;
        if (self.findStatic == 0) {
            v507 = NativeSupport.raw(a1);
            // goto LABEL_552;
        }
        v586 = NativeSupport.raw(a1, aBxes);
        v450.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_546;
        }
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_451;
        }
        v468 = env;
        // label LABEL_450:
        v487 = NativeSupport.raw(a1);
        // goto LABEL_477;
        NativeSupport.raw(a1, v469, 0, v470);
        if (Long.class == 0) {
            // label LABEL_449:
            v487 = NativeSupport.exceptionOccurred();
            // goto LABEL_477;
        }
        v474 = env;
        v476 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v469[1] = v476;
        v469[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_449;
        }
        v479 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_449;
        }
        v468 = env;
        v481 = NativeSupport.raw(a1, 3, Object.class, 0, v469);
        v481[0] = v450;
        v481[1] = "\u00c9";
        v481[2] = v479;
        if (InternalUtil.class == 0) {
            // goto LABEL_449;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_449;
        }
        v593 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_449;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_449;
        }
        v593 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_449;
        }
        v557 = NewGlobalRef(v593);
        v593 = sub_46EF4360ED20(a1, 55022, v557);
        // label LABEL_525:
        v452 = env;
        v559 = NativeSupport.raw(a1, 3, Object.class, 0);
        v559[0] = v205;
        v565 = Long.valueOf();
        v559[1] = v565;
        v566 = Long.valueOf();
        v559[2] = v566;
        v570 = InternalUtil.invokeSpread();
        if (v570 != 0) {
            Throw();
        } else {
            v574 = env;
            if (NullPointerException.class == 0) {
                v507 = NativeSupport.raw(a1);
                // label LABEL_552:
                v505 = env;
                if ((NativeSupport.raw(a1, v507, IllegalArgumentException.class)) != 0) {
                    // goto LABEL_479;
                }
                // label LABEL_556:
                v555 = env;
                // goto LABEL_557;
                // label LABEL_555:
                NativeSupport.raw(a1);
                // goto LABEL_556;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // label LABEL_546:
        v507 = NativeSupport.exceptionOccurred();
        // goto LABEL_552;
        // goto LABEL_543;
        // goto LABEL_450;
        v487 = NativeSupport.raw(a1);
        // label LABEL_477:
        if ((v487 instanceof IllegalArgumentException) == 0) {
            // goto LABEL_523;
        }
        // label LABEL_479:
        if (((int)(NativeSupport.raw(55024, v593))) == 0) {
            v511 = Object.lookup();
            return 0.0;
            v513 = new Class[3];
            v513[0] = MethodHandles.Lookup.class;
            v513[1] = String.class;
            v513[2] = MethodType.class;
            v520 = MethodType.methodType();
            return 0.0;
            v511.findStatic();
            return 0.0;
            v525 = new Class[3];
            v525[0] = Object.class;
            v525[1] = Long.TYPE;
            v525[2] = Long.TYPE;
            v534 = MethodType.methodType();
            v536 = new Object[3];
            v536[0] = v511;
            v536[1] = "\u00c9";
            v536[2] = v534;
            v593 = InternalUtil.invokeMethodHandle();
            v593 = InternalUtil.spreadOf();
            v542 = NewGlobalRef(v593);
            v593 = sub_46EF4360ED20(a1, 55024, v542);
        }
        v544 = new Object[3];
        v544[0] = v487;
        v549 = Long.valueOf();
        v544[1] = v549;
        v550 = Long.valueOf();
        v544[2] = v550;
        v554 = InternalUtil.invokeSpread();
        if (v554 != 0) {
            v555 = env;
            // label LABEL_557:
            NativeSupport.raw(a1);
            return 0.0;
        }
        // goto LABEL_519;
    }

    // native EA: 0x46ef380c1300  (([Ljava/lang/Object;)D)
    // lift confidence: low
    private static double y(Object[] arg0) {
            byte v7;
            byte v13;
            int v16;
            int v19;
            byte v23;
            byte v28;
            long v39;
            long v41;
            long v46;
            long v47;
            long v51;
            long v53;
            long v58;
            long v59;
            long v63;
            byte v67;
            long v73;
            long v75;
            long v76;
            long v79;
            long v83;
            long v85;
            long v90;
            long v92;
            long v98;
            long v106;
            long v109;
            long v111;
            long v117;
            long v119;
            long v125;
            long v126;
            long v127;
            long v133;
            long v134;
            long v138;
            long v141;
            long v143;
            long v144;
            long v151;
            long v153;
            long v158;
            long v160;
            long v166;
            long v174;
            long v177;
            long v179;
            long v185;
            long v187;
            long v193;
            long v194;
            long v195;
            long v201;
            long v202;
            long v206;
            long v208;
            long v209;
            long v211;
            long v217;
            long v219;
            long v222;
            long v228;
            long v231;
            long v239;
            long v241;
            long v247;
            long v248;
            long v251;
            long v257;
            long v264;
            long v273;
            long v275;
            long v279;
            long v289;
            long v291;
            long v292;
            long v295;
            long v299;
            long v301;
            long v307;
            long v308;
            long v313;
            long v315;
            long v318;
            long v320;
            long v326;
            long v327;
            long v334;
            long v336;
            long v340;
            long v345;
            long v353;
            long v355;
            long v356;
            long v362;
            long v363;
            long v367;
            long v368;
            long v370;
            long v372;
            long v379;
            long v386;
            long v395;
            long v397;
            long v403;
            long v405;
            long v410;
            long v411;
            long v415;
            long v417;
            long v419;
            long v421;
            long v423;
            long v430;
            long v435;
            long v444;
            long v446;
            long v452;
            long v457;
            long v460;
            long v462;
            long v463;
            long v466;
            long v470;
            long v472;
            long v478;
            long v479;
            long v484;
            long v486;
            long v489;
            long v491;
            long v497;
            long v502;
            long v506;
            long v508;
            long v509;
            long v512;
            long v516;
            long v518;
            long v524;
            long v525;
            long v530;
            long v532;
            long v535;
            long v537;
            long v543;
            long v544;
            long v546;
            long v552;
            long v553;
            long v557;
            long v558;
            long v562;
            long v564;
            long v571;
            long v576;
            long v585;
            long v587;
            long v594;
            long v599;
            long v600;
            long v604;
            long v605;
            long v608;
            long v610;
            long v616;
            long v617;
            long v621;
            long v623;
            long v625;
            long v633;
            long v636;
            long v638;
            long v645;
            Object[] v646 = new Object[7];
            long v647;
            long v648;
            long v650;
            long v651;
            int v652;
            int v653;
            int v655;

        if (arg0 == 0) {
            // goto LABEL_577;
        }
        if (arg0.length <= 0) {
            // goto LABEL_198;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_199;
        }
        if (arg0[0] == 0) {
            // goto LABEL_577;
        }
        if (arg0 == 0) {
            // goto LABEL_577;
        }
        if ((((int)6) >= arg0.length) || (((int)6) < 0)) {
            // goto LABEL_198;
        }
        v13 = arg0[6] instanceof Integer;
        if (v13 == 0) {
            // goto LABEL_199;
        }
        if (arg0[6] == 0) {
            // goto LABEL_577;
        }
        v16 = arg0[6].intValue();
        if (arg0 == 0) {
            // goto LABEL_577;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_198;
        }
        if ((arg0[2] instanceof Integer) == 0) {
            // label LABEL_201:
            // goto LABEL_200;
        }
        if (arg0[2] == 0) {
            // goto LABEL_577;
        }
        v19 = arg0[2].intValue();
        if (arg0 == 0) {
            // goto LABEL_577;
        }
        if ((((int)8) >= arg0.length) || (((int)8) < 0)) {
            // label LABEL_198:
            // goto LABEL_578;
        }
        v23 = arg0[8] instanceof Boolean;
        if (v23 == 0) {
            // goto LABEL_199;
        }
        if (arg0[8] == 0) {
            // goto LABEL_577;
        }
        v655 = (int)(arg0[8].booleanValue());
        if (arg0 == 0) {
            // goto LABEL_577;
        }
        if ((((int)5) >= arg0.length) || (((int)5) < 0)) {
            // goto LABEL_198;
        }
        v28 = arg0[5] instanceof Integer;
        if (v28 == 0) {
            // label LABEL_199:
            // label LABEL_200:
            // goto LABEL_578;
        }
        if (arg0[5] == 0) {
            // goto LABEL_577;
        }
        v653 = arg0[5].intValue();
        if (arg0 == 0) {
            // goto LABEL_577;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_198;
        }
        if ((arg0[1] instanceof o_) == 0) {
            // goto LABEL_201;
        }
        if (arg0 == 0) {
            // goto LABEL_577;
        }
        if ((((int)7) >= arg0.length) || (((int)7) < 0)) {
            // goto LABEL_198;
        }
        if ((arg0[7] instanceof Integer) == 0) {
            // goto LABEL_201;
        }
        if (arg0[7] == 0) {
            // goto LABEL_577;
        }
        v652 = arg0[7].intValue();
        v39 = di.a ^ (*(arg0 + 1));
        if (((int)(NativeSupport.raw(55016, v645))) == 0) {
            v217 = Object.lookup();
            return 0.0;
            v219 = new Class[3];
            v222 = env;
            NativeSupport.raw(a1, v219, 0, MethodHandles.Lookup.class);
            v219[1] = String.class;
            v219[2] = MethodType.class;
            v228 = MethodType.methodType();
            v648 = v217.findStatic();
            v231 = new Class[2];
            v231[0] = Long.TYPE;
            v231[1] = Long.TYPE;
            v239 = MethodType.methodType();
            v241 = new Object[3];
            v241[0] = v217;
            v241[1] = "\u00c9";
            v241[2] = v239;
            v645 = InternalUtil.invokeMethodHandle();
            v645 = InternalUtil.spreadOf();
            v247 = NewGlobalRef(v645);
            v645 = sub_46EF4360ED20(a1, 55016, v247);
        }
        v41 = new Object[2];
        v46 = Long.valueOf();
        v41[0] = v46;
        v47 = Long.valueOf();
        v41[1] = v47;
        v51 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(55018, v645))) == 0) {
            v648 = Object.lookup();
            return 0.0;
            v251 = new Class[3];
            v251[0] = MethodHandles.Lookup.class;
            v251[1] = String.class;
            v251[2] = MethodType.class;
            v257 = MethodType.methodType();
            v648 = v648.findStatic();
            v264 = new Class[3];
            v264[0] = Object.class;
            v264[1] = Long.TYPE;
            v264[2] = Long.TYPE;
            v273 = MethodType.methodType();
            v275 = new Object[3];
            v275[0] = v648;
            v275[1] = "\u00ef";
            v275[2] = v273;
            v645 = InternalUtil.invokeMethodHandle();
            v645 = InternalUtil.spreadOf();
            v279 = NewGlobalRef(v645);
            v645 = sub_46EF4360ED20(a1, 55018, v279);
        }
        v53 = new Object[3];
        v53[0] = arg0[1];
        v58 = Long.valueOf();
        v53[1] = v58;
        v59 = Long.valueOf();
        v53[2] = v59;
        v63 = InternalUtil.invokeSpread();
        if (v51 == 0) {
            // goto LABEL_313;
        }
        if ((((int)3) >= arg0.length) || (((int)3) < 0)) {
            v90 = env;
            if (ArrayIndexOutOfBoundsException.class == 0) {
                v209 = NativeSupport.raw(a1);
                v211 = env;
                if (IllegalArgumentException.class == 0) {
                    // goto LABEL_306;
                }
                if ((NativeSupport.raw(a1, v209, IllegalArgumentException.class)) == 0) {
                    if ((v209 instanceof IllegalArgumentException) == 0) {
                        // goto LABEL_613;
                    }
                    // goto LABEL_435;
                }
                // label LABEL_273:
                if (((int)(NativeSupport.raw(55026, v645))) != 0) {
                    // label LABEL_343:
                    v355 = env;
                    if (Object.class != 0) {
                        v356 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v356[0] = v209;
                        v362 = Long.valueOf();
                        v356[1] = v362;
                        v363 = Long.valueOf();
                        v356[2] = v363;
                        v367 = InternalUtil.invokeSpread();
                        if (v367 != 0) {
                            Throw();
                        } else {
                            v457 = env;
                            if (NullPointerException.class == 0) {
                                v327 = NativeSupport.raw(a1);
                                // goto LABEL_439;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_438;
                        v368 = NativeSupport.exceptionOccurred();
                    } else {
                        v368 = NativeSupport.raw(a1);
                    }
                    v419 = env;
                    if (IllegalArgumentException.class == 0) {
                        // goto LABEL_612;
                    }
                    if ((NativeSupport.raw(a1, v368, IllegalArgumentException.class)) == 0) {
                        // goto LABEL_613;
                    }
                    // label LABEL_435:
                    // label LABEL_442:
                    if (((int)(NativeSupport.raw(55036, v645))) != 0) {
                        // goto LABEL_519;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_599;
                    }
                    if (lookup == 0) {
                        // goto LABEL_599;
                    }
                    v460 = Object.lookup();
                    // goto LABEL_599;
                    v462 = env;
                    if (Class.class == 0) {
                        // goto LABEL_596;
                    }
                    v463 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v462 = env;
                    // label LABEL_596:
                    v502 = NativeSupport.raw(a1);
                    // goto LABEL_605;
                    NativeSupport.raw(a1, v463, 2, v466);
                    if (methodType == 0) {
                        // goto LABEL_599;
                    }
                    v470 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_599;
                    }
                    // goto LABEL_599;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_599;
                    }
                    v472 = env;
                    if (self.findStatic == 0) {
                        v502 = NativeSupport.raw(a1);
                        // label LABEL_605:
                        v419 = env;
                        if (IllegalArgumentException.class == 0) {
                            // goto LABEL_612;
                        }
                        if ((NativeSupport.raw(a1, v502, IllegalArgumentException.class)) == 0) {
                            // goto LABEL_613;
                        }
                        // goto LABEL_607;
                    }
                    v636 = NativeSupport.raw(a1, aBxes);
                    v460.findStatic();
                    if (NativeSupport.hasException()) {
                        // label LABEL_599:
                        v502 = NativeSupport.exceptionOccurred();
                        // goto LABEL_605;
                    }
                    v478 = env;
                    v479 = NativeSupport.raw(a1, 3, Class.class, 0, v636, v470, MethodHandles.Lookup.class);
                    v478 = env;
                    NativeSupport.raw(a1, v479, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_470;
                    }
                    v484 = env;
                    if (Long.TYPE == 0) {
                        v497 = NativeSupport.raw(a1);
                        // goto LABEL_484;
                    }
                    v486 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v479[1] = v486;
                    v479[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_470;
                    }
                    v489 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_470;
                    }
                    v478 = env;
                    v491 = NativeSupport.raw(a1, 3, Object.class, 0, v479);
                    v491[0] = v460;
                    v491[1] = "\u00c9";
                    v491[2] = v489;
                    // label LABEL_470:
                    v497 = NativeSupport.exceptionOccurred();
                    // label LABEL_484:
                    if ((v497 instanceof IllegalArgumentException) == 0) {
                        // goto LABEL_581;
                    }
                    // label LABEL_486:
                    if (((int)(NativeSupport.raw(55038, v645))) != 0) {
                        // goto LABEL_583;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_603;
                    }
                    if (lookup == 0) {
                        // goto LABEL_603;
                    }
                    v506 = Object.lookup();
                    // goto LABEL_603;
                    v508 = env;
                    if (Class.class == 0) {
                        // goto LABEL_600;
                    }
                    v509 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v508 = env;
                    // label LABEL_600:
                    v558 = NativeSupport.raw(a1);
                    // goto LABEL_609;
                    NativeSupport.raw(a1, v509, 2, v512);
                    if (methodType == 0) {
                        // goto LABEL_603;
                    }
                    v516 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_603;
                    }
                    // goto LABEL_603;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_603;
                    }
                    v518 = env;
                    if (self.findStatic == 0) {
                        v558 = NativeSupport.raw(a1);
                        // goto LABEL_609;
                    }
                    v638 = NativeSupport.raw(a1, aBxes);
                    v506.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_603;
                    }
                    v524 = env;
                    v525 = NativeSupport.raw(a1, 3, Class.class, 0, v638, v516, MethodHandles.Lookup.class);
                    v524 = env;
                    NativeSupport.raw(a1, v525, 0, Object.class);
                    if (Long.class == 0) {
                        // label LABEL_514:
                        v543 = NativeSupport.exceptionOccurred();
                        // goto LABEL_534;
                    }
                    v530 = env;
                    if (Long.TYPE == 0) {
                        v543 = NativeSupport.raw(a1);
                        // label LABEL_534:
                        if ((v543 instanceof IllegalArgumentException) != 0) {
                            // goto LABEL_536;
                        }
                        // label LABEL_581:
                        v605 = env;
                        // goto LABEL_614;
                    }
                    v532 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v525[1] = v532;
                    v525[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_514;
                    }
                    v535 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_514;
                    }
                    v524 = env;
                    v537 = NativeSupport.raw(a1, 3, Object.class, 0, v525);
                    v537[0] = v506;
                    v537[1] = "\u00c9";
                    v537[2] = v535;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_514;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_514;
                    }
                    v645 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_514;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_514;
                    }
                    v645 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_514;
                    }
                    v608 = NewGlobalRef(v645);
                    v645 = sub_46EF4360ED20(a1, 55038, v608);
                    // label LABEL_583:
                    v508 = env;
                    v610 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v610[0] = v543;
                    v616 = Long.valueOf();
                    v610[1] = v616;
                    v617 = Long.valueOf();
                    v610[2] = v617;
                    v621 = InternalUtil.invokeSpread();
                    if (v621 != 0) {
                        Throw();
                    } else {
                        v625 = env;
                        if (NullPointerException.class == 0) {
                            v558 = NativeSupport.raw(a1);
                            // label LABEL_609:
                            v419 = env;
                            if ((NativeSupport.raw(a1, v558, IllegalArgumentException.class)) != 0) {
                                // label LABEL_536:
                                if (((int)(NativeSupport.raw(55042, v645))) == 0) {
                                    v562 = Object.lookup();
                                    return 0.0;
                                    v564 = new Class[3];
                                    v564[0] = MethodHandles.Lookup.class;
                                    v564[1] = String.class;
                                    v564[2] = MethodType.class;
                                    v571 = MethodType.methodType();
                                    return 0.0;
                                    v562.findStatic();
                                    return 0.0;
                                    v576 = new Class[3];
                                    v576[0] = Object.class;
                                    v576[1] = Long.TYPE;
                                    v576[2] = Long.TYPE;
                                    v585 = MethodType.methodType();
                                    v587 = new Object[3];
                                    v587[0] = v562;
                                    v587[1] = "\u00c9";
                                    v587[2] = v585;
                                    v645 = InternalUtil.invokeMethodHandle();
                                    v645 = InternalUtil.spreadOf();
                                    v452 = NewGlobalRef(v645);
                                    // label LABEL_565:
                                    v645 = sub_46EF4360ED20(a1, 55042, v452);
                                    // goto LABEL_566;
                                }
                                // goto LABEL_566;
                            }
                            // label LABEL_613:
                            v605 = env;
                            // goto LABEL_614;
                            // label LABEL_612:
                            NativeSupport.raw(a1);
                            // goto LABEL_613;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // label LABEL_603:
                    v558 = NativeSupport.exceptionOccurred();
                    // goto LABEL_609;
                    // goto LABEL_600;
                    v543 = NativeSupport.raw(a1);
                    // goto LABEL_534;
                    // goto LABEL_516;
                    v544 = NewGlobalRef(v645);
                    v645 = sub_46EF4360ED20(a1, 55036, v544);
                    // label LABEL_519:
                    v462 = env;
                    v546 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v546[0] = v558;
                    v552 = Long.valueOf();
                    v546[1] = v552;
                    v553 = Long.valueOf();
                    v546[2] = v553;
                    v557 = InternalUtil.invokeSpread();
                    if (v557 != 0) {
                        Throw();
                    } else {
                        v623 = env;
                        if (NullPointerException.class == 0) {
                            v502 = NativeSupport.raw(a1);
                            // goto LABEL_605;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_599;
                    // goto LABEL_596;
                    v497 = NativeSupport.raw(a1);
                    // goto LABEL_484;
                    // label LABEL_516:
                    NativeSupport.exceptionOccurred();
                    // goto LABEL_517;
                }
                v289 = Object.lookup();
                v291 = env;
                if (Class.class == 0) {
                    // goto LABEL_305;
                }
                v292 = NativeSupport.raw(a1, 3, Class.class, 0);
                v291 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_305;
                }
                NativeSupport.raw(a1, v292, 0, MethodHandles.Lookup.class);
                v291 = env;
                NativeSupport.raw(a1, v292, 2, v295);
                if (methodType == 0) {
                    // goto LABEL_438;
                }
                v299 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_438;
                }
                // goto LABEL_438;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_438;
                }
                v301 = env;
                v633 = NativeSupport.raw(a1, aBxes);
                v289.findStatic();
                if (IllegalArgumentException.class == 0) {
                    // goto LABEL_516;
                }
                v307 = env;
                v308 = NativeSupport.raw(a1, 3, Class.class, 0, v633, v299, MethodHandles.Lookup.class);
                v307 = env;
                NativeSupport.raw(a1, v308, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_301;
                }
                v313 = env;
                if (Long.TYPE == 0) {
                    v326 = NativeSupport.raw(a1);
                    // goto LABEL_340;
                }
                v315 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v308[1] = v315;
                v308[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_301;
                }
                v318 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_301;
                }
                v307 = env;
                v320 = NativeSupport.raw(a1, 3, Object.class, 0, v308);
                v320[0] = v289;
                v320[1] = "\u00c9";
                v320[2] = v318;
                // label LABEL_301:
                v326 = NativeSupport.exceptionOccurred();
                // label LABEL_340:
                if ((v326 instanceof IllegalArgumentException) == 0) {
                    // goto LABEL_581;
                }
                // goto LABEL_442;
                v353 = NewGlobalRef(v645);
                v645 = sub_46EF4360ED20(a1, 55026, v353);
                // goto LABEL_343;
                v326 = NativeSupport.raw(a1);
                // goto LABEL_340;
                // goto LABEL_438;
                v327 = NativeSupport.raw(a1);
                // label LABEL_439:
                v419 = env;
                if (IllegalArgumentException.class == 0) {
                    // goto LABEL_612;
                }
                if ((NativeSupport.raw(a1, v327, IllegalArgumentException.class)) == 0) {
                    // goto LABEL_613;
                }
                // goto LABEL_441;
                // label LABEL_438:
                v327 = NativeSupport.exceptionOccurred();
                // goto LABEL_439;
            }
            // label LABEL_269:
            NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
            // goto LABEL_270;
        }
        if (Integer.class == 0) {
            // goto LABEL_270;
        }
        v67 = arg0[3] instanceof Integer;
        if (v67 == 0) {
            // label LABEL_267:
            // label LABEL_268:
            v90 = env;
            if (ClassCastException.class == 0) {
                // goto LABEL_304;
            }
            // goto LABEL_269;
        }
        if (Integer.class == 0) {
            // goto LABEL_270;
        }
        if (self.intValue == 0) {
            // goto LABEL_270;
        }
        if (arg0[3] == 0) {
            // goto LABEL_258;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_270;
        }
        if ((((int)4) >= arg0.length) || (((int)4) < 0)) {
            // goto LABEL_268;
        }
        if ((arg0[4] instanceof Integer) == 0) {
            // goto LABEL_267;
        }
        if (arg0[4] == 0) {
            // label LABEL_258:
            // goto LABEL_268;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_270;
        }
        if (((int)(NativeSupport.raw(55021, v645))) != 0) {
            // goto LABEL_122;
        }
        if (Object.class == 0) {
            // goto LABEL_270;
        }
        if (lookup == 0) {
            // goto LABEL_270;
        }
        v73 = Object.lookup();
        // goto LABEL_270;
        v75 = env;
        if (Class.class == 0) {
            // goto LABEL_228;
        }
        v76 = NativeSupport.raw(a1, 3, Class.class, 0);
        v75 = env;
        // label LABEL_228:
        v248 = NativeSupport.raw(a1);
        // goto LABEL_271;
        NativeSupport.raw(a1, v76, 2, v79);
        if (methodType == 0) {
            // goto LABEL_270;
        }
        v83 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_270;
        }
        // goto LABEL_270;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_270;
        }
        v85 = env;
        if (self.findStatic == 0) {
            v248 = NativeSupport.raw(a1);
            // label LABEL_271:
            v211 = env;
            if (IllegalArgumentException.class == 0) {
                // goto LABEL_306;
            }
            if ((NativeSupport.raw(a1, v248, IllegalArgumentException.class)) == 0) {
                if ((v248 instanceof IllegalArgumentException) == 0) {
                    // goto LABEL_613;
                }
                // label LABEL_441:
                // goto LABEL_442;
            }
            // goto LABEL_273;
        }
        NativeSupport.raw(a1, aBxes);
        v651 = v73.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_270;
        }
        if (Boolean.class == 0) {
            // goto LABEL_270;
        }
        v90 = env;
        if (Boolean.TYPE == 0) {
            // label LABEL_304:
            v248 = NativeSupport.raw(a1);
            // goto LABEL_271;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v75 = env;
        if (Class.class == 0) {
            // goto LABEL_228;
        }
        v92 = NativeSupport.raw(a1, 6, Class.class, 0);
        v75 = env;
        if (Object.class == 0) {
            // goto LABEL_228;
        }
        NativeSupport.raw(a1, v92, 0, Object.class);
        if (Integer.class == 0) {
            // label LABEL_270:
            v248 = NativeSupport.exceptionOccurred();
            // goto LABEL_271;
        }
        v90 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_304;
        }
        v98 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v92[1] = v98;
        v92[2] = Integer.TYPE;
        v92[3] = Integer.TYPE;
        if (Long.class == 0) {
            // goto LABEL_270;
        }
        v90 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_304;
        }
        v106 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v92[4] = v106;
        v92[5] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_270;
        }
        v109 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_270;
        }
        v75 = env;
        if (Object.class == 0) {
            // goto LABEL_228;
        }
        v111 = NativeSupport.raw(a1, 3, Object.class, 0, v92, v83);
        v111[0] = v73;
        v111[1] = "\u00ef";
        v111[2] = v109;
        if (InternalUtil.class == 0) {
            // goto LABEL_270;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_270;
        }
        v645 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_270;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_270;
        }
        v645 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_270;
        }
        v117 = NewGlobalRef(v645);
        v645 = sub_46EF4360ED20(a1, 55021, v117);
        // label LABEL_122:
        v75 = env;
        if (Object.class == 0) {
            // goto LABEL_228;
        }
        v119 = NativeSupport.raw(a1, 6, Object.class, 0);
        v119[0] = v248;
        if (Integer.class == 0) {
            // goto LABEL_270;
        }
        if (Integer.class == 0) {
            // goto LABEL_270;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_270;
        }
        v125 = Integer.valueOf();
        v119[1] = v125;
        if (NativeSupport.hasException()) {
            // goto LABEL_270;
        }
        v126 = Integer.valueOf();
        v119[2] = v126;
        if (NativeSupport.hasException()) {
            // goto LABEL_270;
        }
        v127 = Integer.valueOf();
        v119[3] = v127;
        if (NativeSupport.hasException()) {
            // goto LABEL_270;
        }
        if (Long.class == 0) {
            // goto LABEL_270;
        }
        if (Long.class == 0) {
            // goto LABEL_270;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_270;
        }
        v133 = Long.valueOf();
        v119[4] = v133;
        if (NativeSupport.hasException()) {
            // goto LABEL_270;
        }
        v134 = Long.valueOf();
        v119[5] = v134;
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
        v138 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_270;
        }
        if (Boolean.class == 0) {
            // goto LABEL_270;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_270;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_270;
        }
        if (((int)((int)(v138.booleanValue()))) != 0) {
            // label LABEL_312:
            // label LABEL_313:
            return 0.0;
            v647 = 4;
            v334 = Integer.valueOf(v652);
            if (v652 != 0) {
                v652[0] = /*value unresolved*/ null;
                v336 = Integer.valueOf(v16);
                if (v16 != 0) {
                    v16[0] = /*value unresolved*/ null;
                    v340 = Long.valueOf(v39 ^ 0x2CE8D03D3F0B);
        // [invalid target] v39 ^ 0x2CE8D03D3F0B[0] = /*value unresolved*/ null;
                    v345 = Integer.valueOf(v653);
                    if (v653 == 0) {
                        // goto LABEL_577;
                    }
                    v653[0] = /*value unresolved*/ null;
                    if (arg0[1] == 0) {
                        // goto LABEL_577;
                    }
                    arg0[1][0] = /*value unresolved*/ null;
                    return 0.0;
                }
            }
            // label LABEL_577:
            // label LABEL_578:
            return 0.0;
        }
        if (((int)(NativeSupport.raw(55031, v645))) != 0) {
            // goto LABEL_174;
        }
        if (Object.class == 0) {
            // goto LABEL_193;
        }
        if (lookup == 0) {
            // goto LABEL_193;
        }
        v141 = Object.lookup();
        // goto LABEL_193;
        v143 = env;
        if (Class.class == 0) {
            // goto LABEL_229;
        }
        v144 = NativeSupport.raw(a1, 3, Class.class, 0);
        v143 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_229;
        }
        NativeSupport.raw(a1, v144, 0, MethodHandles.Lookup.class);
        v143 = env;
        if (String.class == 0) {
            // goto LABEL_229;
        }
        NativeSupport.raw(a1, v144, 1, String.class);
        v143 = env;
        if (MethodType.class == 0) {
            // goto LABEL_229;
        }
        NativeSupport.raw(a1, v144, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_193;
        }
        v151 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        // goto LABEL_193;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_193;
        }
        v153 = env;
        if (self.findStatic == 0) {
            v208 = NativeSupport.raw(a1);
            // label LABEL_194:
            v211 = env;
            if ((NativeSupport.raw(a1, v208, IllegalArgumentException.class)) == 0) {
                if ((v208 instanceof IllegalArgumentException) == 0) {
                    // goto LABEL_613;
                }
                // label LABEL_607:
                // goto LABEL_486;
            }
            // goto LABEL_441;
            // label LABEL_306:
            NativeSupport.raw(a1);
            // label LABEL_517:
            // goto LABEL_613;
        }
        NativeSupport.raw(a1, aBxes);
        v651 = v141.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        if (Boolean.class == 0) {
            // goto LABEL_193;
        }
        v158 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_257;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v143 = env;
        if (Class.class == 0) {
            // goto LABEL_229;
        }
        v160 = NativeSupport.raw(a1, 6, Class.class, 0);
        v143 = env;
        if (Object.class == 0) {
            // goto LABEL_229;
        }
        NativeSupport.raw(a1, v160, 0, Object.class);
        if (Integer.class == 0) {
            // label LABEL_193:
            v208 = NativeSupport.exceptionOccurred();
            // goto LABEL_194;
        }
        v158 = env;
        if (Integer.TYPE == 0) {
            // label LABEL_257:
            v208 = NativeSupport.raw(a1);
            // goto LABEL_194;
        }
        v166 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v160[1] = v166;
        v160[2] = Integer.TYPE;
        v160[3] = Integer.TYPE;
        if (Long.class == 0) {
            // goto LABEL_193;
        }
        v158 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_257;
        }
        v174 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v160[4] = v174;
        v160[5] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_193;
        }
        v177 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v143 = env;
        if (Object.class == 0) {
            // goto LABEL_229;
        }
        v179 = NativeSupport.raw(a1, 3, Object.class, 0, v160, v151);
        v179[0] = v141;
        v179[1] = "\u00ef";
        v179[2] = v177;
        if (InternalUtil.class == 0) {
            // goto LABEL_193;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_193;
        }
        v645 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_193;
        }
        v645 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v185 = NewGlobalRef(v645);
        v645 = sub_46EF4360ED20(a1, 55031, v185);
        // label LABEL_174:
        v143 = env;
        if (Object.class == 0) {
            // label LABEL_229:
            v208 = NativeSupport.raw(a1);
            // goto LABEL_194;
        }
        v187 = NativeSupport.raw(a1, 6, Object.class, 0);
        v187[0] = v208;
        if (Integer.class == 0) {
            // goto LABEL_193;
        }
        if (Integer.class == 0) {
            // goto LABEL_193;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_193;
        }
        v193 = Integer.valueOf();
        v187[1] = v193;
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v194 = Integer.valueOf();
        v187[2] = v194;
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v195 = Integer.valueOf();
        v187[3] = v195;
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        if (Long.class == 0) {
            // goto LABEL_193;
        }
        if (Long.class == 0) {
            // goto LABEL_193;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_193;
        }
        v201 = Long.valueOf();
        v187[4] = v201;
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v202 = Long.valueOf();
        v187[5] = v202;
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_193;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_193;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_193;
        }
        v206 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        if (Boolean.class == 0) {
            // goto LABEL_193;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_193;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        if (v39 <= 0x477F5B9713CD217F) {
            if (((int)((int)(v206.booleanValue()))) != 0) {
                // goto LABEL_312;
            }
            if (((int)(NativeSupport.raw(55044, v645))) == 0) {
                v370 = Object.lookup();
                return 0.0;
                v372 = new Class[3];
                v372[0] = MethodHandles.Lookup.class;
                v372[1] = String.class;
                v372[2] = MethodType.class;
                v379 = MethodType.methodType();
                return 0.0;
                v650 = v370.findStatic();
                v386 = new Class[3];
                v386[0] = Object.class;
                v386[1] = Long.TYPE;
                v386[2] = Long.TYPE;
                v395 = MethodType.methodType();
                v397 = new Object[3];
                v397[0] = v370;
                v397[1] = "\u00ef";
                v397[2] = v395;
                v645 = InternalUtil.invokeMethodHandle();
                v645 = InternalUtil.spreadOf();
                v403 = NewGlobalRef(v645);
                v645 = sub_46EF4360ED20(a1, 55044, v403);
            }
            v405 = new Object[3];
            v405[0] = v63;
            v410 = Long.valueOf();
            v405[1] = v410;
            v411 = Long.valueOf();
            v405[2] = v411;
            v415 = InternalUtil.invokeSpread();
        }
        if ((((int)((int)(v415.booleanValue()))) == 0) || (, v655 == 0)) {
            // goto LABEL_477;
        }
        0x4006DB6DB6DB6DB7 = 0x4006DB6DB6DB6DB7 * v646;
        // label LABEL_477:
        if (arg0[1] != 0) {
            return 0.0;
        }
        // goto LABEL_577;
        v417 = NativeSupport.exceptionOccurred();
        v419 = env;
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_612;
        }
        if ((NativeSupport.raw(a1, v417, IllegalArgumentException.class)) == 0) {
            // goto LABEL_613;
        }
        if (((int)(NativeSupport.raw(55047, v645))) == 0) {
            v421 = Object.lookup();
            return 0.0;
            v423 = new Class[3];
            v423[0] = MethodHandles.Lookup.class;
            v423[1] = String.class;
            v423[2] = MethodType.class;
            v430 = MethodType.methodType();
            return 0.0;
            v421.findStatic();
            return 0.0;
            v435 = new Class[3];
            v435[0] = Object.class;
            v435[1] = Long.TYPE;
            v435[2] = Long.TYPE;
            v444 = MethodType.methodType();
            v446 = new Object[3];
            v446[0] = v421;
            v446[1] = "\u00c9";
            v446[2] = v444;
            v645 = InternalUtil.invokeMethodHandle();
            v645 = InternalUtil.spreadOf();
            v452 = NewGlobalRef(v645);
            // goto LABEL_565;
        }
        // label LABEL_566:
        v594 = new Object[3];
        v594[0] = v417;
        v599 = Long.valueOf();
        v594[1] = v599;
        v600 = Long.valueOf();
        v594[2] = v600;
        v604 = InternalUtil.invokeSpread();
        if (v604 != 0) {
            v605 = env;
            // label LABEL_614:
            NativeSupport.raw(a1);
            return 0.0;
        }
        // goto LABEL_577;
    }

    // native EA: 0x46ef380c8680  (([Ljava/lang/Object;)D)
    // lift confidence: low
    private static double H(Object[] arg0) {
            byte v10;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            boolean v34;
            long v36;
            long v37;
            long v43;
            long v44;
            long v48;
            long v50;
            long v56;
            long v57;
            long v61;
            long v62;
            long v64;
            byte v66;
            long v68;
            long v70;
            long v77;
            long v82;
            long v88;
            long v91;
            long v93;
            long v99;
            long v101;
            long v102;
            long v104;
            long v111;
            long v113;
            long v117;
            long v122;
            long v123;
            long v127;
            long v129;
            long v135;
            long v137;
            long v139;
            long v146;
            long v154;
            long v161;
            long v164;
            long v166;
            long v172;
            long v176;
            long v177;
            long v183;
            long v184;
            long v188;
            long v190;
            long v191;
            long v193;
            long v196;
            long v200;
            long v202;
            long v208;
            long v209;
            long v214;
            long v216;
            long v219;
            long v220;
            long v222;
            long v224;
            long v226;
            long v233;
            long v238;
            long v247;
            long v249;
            long v255;
            long v259;
            long v261;
            long v267;
            long v270;
            byte v276;
            long v287;
            long v288;
            long v291;
            long v296;
            long v297;
            long v301;
            long v304;
            long v306;
            long v313;
            long v318;
            long v327;
            long v329;
            long v338;
            long v340;
            long v346;
            long v347;
            long v348;
            long v349;
            long v351;
            long v352;

        v348 = 2;
        if (arg0 == 0) {
            // goto LABEL_286;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_287;
        }
        v10 = arg0[2] instanceof Long;
        if (v10 == 0) {
            // label LABEL_56:
            // goto LABEL_287;
        }
        if (arg0[2] == 0) {
            // goto LABEL_286;
        }
        v347 = arg0[2].longValue();
        v348 = 0;
        if ((((int)v348) >= arg0.length) || (((int)v348) < 0)) {
            // goto LABEL_3;
        }
        v347 = arg0[v348];
        if ((v347 instanceof o_) == 0) {
            // goto LABEL_56;
        }
        v21 = di.a ^ v347;
        if (((int)(NativeSupport.raw(55035, v351))) == 0) {
            v68 = Object.lookup();
            return 0.0;
            v70 = new Class[3];
            v70[0] = MethodHandles.Lookup.class;
            v70[1] = String.class;
            v70[2] = MethodType.class;
            v77 = MethodType.methodType();
            v352 = v68.findStatic();
            return 0.0;
            v82 = new Class[2];
            v88 = GetStaticObjectField(Long.class);
            v82[0] = v88;
            v82[1] = Long.TYPE;
            v91 = MethodType.methodType();
            v93 = new Object[3];
            v93[0] = v68;
            v93[1] = "\u00c9";
            v93[2] = v91;
            v351 = InternalUtil.invokeMethodHandle();
            v351 = InternalUtil.spreadOf();
            v99 = NewGlobalRef(v351);
            v351 = sub_46EF4360ED20(a1, 55035, v99);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        v34 = v33 == 0;
        if (v34) {
            // label LABEL_244:
            v348 = 1;
            if ((((int)v348) < arg0.length) && (((int)v348) >= 0)) {
                v347 = arg0[v348];
                if (Integer.class == 0) {
                    // goto LABEL_270;
                }
                v276 = v347 instanceof Integer;
                if (v276 == 0) {
                    // label LABEL_323:
                    // goto LABEL_268;
                }
                if (Integer.class == 0) {
                    // goto LABEL_270;
                }
                if (self.intValue == 0) {
                    // goto LABEL_270;
                }
                if (v347 == 0) {
                    // goto LABEL_324;
                }
                v347 = v347.intValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_270;
                }
                v349 = 3;
                if ((((int)v349) >= arg0.length) || (((int)v349) < 0)) {
                    // goto LABEL_267;
                }
                v348 = arg0[v349];
                if ((v348 instanceof Integer) == 0) {
                    // label LABEL_325:
                    // goto LABEL_323;
                }
                if (v348 == 0) {
                    // label LABEL_324:
                    // goto LABEL_268;
                }
                v348 = v348.intValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_270;
                }
                if ((4 < arg0.length) && (4 >= 0)) {
                    if ((arg0[4] instanceof Integer) != 0) {
                        if (arg0[4] != 0) {
                            v349 = arg0[4].intValue();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_270;
                            }
                            if (o_.class == 0) {
                                // goto LABEL_270;
                            }
                            if (self.F == 0) {
                                // goto LABEL_270;
                            }
                            if (v347 != 0) {
                                v346 = v347.F(v347);
                                return 0.0;
                                // goto LABEL_270;
                            }
                        }
                        // goto LABEL_324;
                    }
                    // goto LABEL_325;
                }
            }
            // label LABEL_267:
            // label LABEL_268:
            v287 = env;
            if (ArrayIndexOutOfBoundsException.class == 0) {
                v288 = NativeSupport.raw(a1);
                // label LABEL_272:
                v222 = env;
                if ((NativeSupport.raw(a1, v288, IllegalArgumentException.class)) != 0) {
                    if (((int)(NativeSupport.raw(55049, v351))) != 0) {
                        // goto LABEL_275;
                    }
                    v304 = Object.lookup();
                    return 0.0;
                    v306 = new Class[3];
                    v306[0] = MethodHandles.Lookup.class;
                    v306[1] = String.class;
                    v306[2] = MethodType.class;
                    v313 = MethodType.methodType();
                    return 0.0;
                    v304.findStatic();
                    return 0.0;
                    v318 = new Class[3];
                    v318[0] = Object.class;
                    v318[1] = Long.TYPE;
                    v318[2] = Long.TYPE;
                    v327 = MethodType.methodType();
                    v329 = new Object[3];
                    v329[0] = v304;
                    v329[1] = "\u00c9";
                    v329[2] = v327;
                    v351 = InternalUtil.invokeMethodHandle();
                    v351 = InternalUtil.spreadOf();
                    v255 = NewGlobalRef(v351);
                    // label LABEL_321:
                    v351 = sub_46EF4360ED20(a1, 55049, v255);
                    // goto LABEL_275;
                }
                // label LABEL_291:
                v270 = env;
                // goto LABEL_292;
                // label LABEL_290:
                NativeSupport.raw(a1);
                // goto LABEL_291;
            }
            NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
            // label LABEL_270:
            v288 = NativeSupport.exceptionOccurred();
            // goto LABEL_272;
        }
        if (((int)(NativeSupport.raw(55037, v351))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_87;
            }
            if (lookup == 0) {
                // goto LABEL_87;
            }
            v101 = Object.lookup();
            // goto LABEL_87;
            v36 = env;
            if (Class.class == 0) {
                // goto LABEL_142;
            }
            v104 = NativeSupport.raw(a1, 3, Class.class, 0);
            v36 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_142;
            }
            NativeSupport.raw(a1, v104, 0, MethodHandles.Lookup.class);
            v36 = env;
            if (String.class == 0) {
                // goto LABEL_142;
            }
            NativeSupport.raw(a1, v104, 1, String.class);
            v36 = env;
            if (MethodType.class == 0) {
                // goto LABEL_142;
            }
            NativeSupport.raw(a1, v104, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_87;
            }
            v111 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            // goto LABEL_87;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_87;
            }
            v113 = env;
            if (self.findStatic == 0) {
                // goto LABEL_220;
            }
            v338 = NativeSupport.raw(a1, aBxes);
            v101.findStatic();
            // goto LABEL_87;
            v36 = env;
            if (Class.class == 0) {
                // goto LABEL_142;
            }
            v117 = NativeSupport.raw(a1, 3, Class.class, 0, v338, v111);
            v36 = env;
            if (Object.class == 0) {
                // goto LABEL_142;
            }
            NativeSupport.raw(a1, v117, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_87;
            }
            v122 = env;
            if (Long.TYPE == 0) {
                // label LABEL_226:
                v102 = NativeSupport.raw(a1);
                // label LABEL_143:
                v64 = env;
                if ((NativeSupport.raw(a1, v102, IllegalArgumentException.class)) == 0) {
                    if ((v102 instanceof IllegalArgumentException) == 0) {
                        // goto LABEL_291;
                    }
                    // label LABEL_190:
                    // goto LABEL_191;
                }
                // goto LABEL_145;
                // label LABEL_159:
                NativeSupport.raw(a1);
                // label LABEL_160:
                // goto LABEL_291;
            }
            v123 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v117[1] = v123;
            v117[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_87;
            }
            v127 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            v36 = env;
            if (Object.class == 0) {
                // goto LABEL_142;
            }
            v129 = NativeSupport.raw(a1, 3, Object.class, 0, v117);
            v129[0] = v101;
            v129[1] = "\u00ef";
            v129[2] = v127;
            if (InternalUtil.class == 0) {
                // goto LABEL_87;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_87;
            }
            v351 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_87;
            }
            v351 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            v135 = NewGlobalRef(v351);
            v351 = sub_46EF4360ED20(a1, 55037, v135);
        }
        v36 = env;
        if (Object.class == 0) {
            // label LABEL_142:
            v102 = NativeSupport.raw(a1);
            // goto LABEL_143;
        }
        v37 = NativeSupport.raw(a1, 3, Object.class, 0, v23);
        v37[0] = v102;
        if (Long.class == 0) {
            // goto LABEL_87;
        }
        if (Long.class == 0) {
            // goto LABEL_87;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_87;
        }
        v43 = Long.valueOf();
        v37[1] = v43;
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        v44 = Long.valueOf();
        v37[2] = v44;
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_87;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_87;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_87;
        }
        v48 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        if (((int)(NativeSupport.raw(55040, v351))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_87;
            }
            if (lookup == 0) {
                // goto LABEL_87;
            }
            v137 = Object.lookup();
            // goto LABEL_87;
            v36 = env;
            if (Class.class == 0) {
                // goto LABEL_142;
            }
            v139 = NativeSupport.raw(a1, 3, Class.class, 0);
            v36 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_142;
            }
            NativeSupport.raw(a1, v139, 0, MethodHandles.Lookup.class);
            v36 = env;
            if (String.class == 0) {
                // goto LABEL_142;
            }
            NativeSupport.raw(a1, v139, 1, String.class);
            v36 = env;
            if (MethodType.class == 0) {
                // goto LABEL_142;
            }
            NativeSupport.raw(a1, v139, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_87;
            }
            v146 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            // goto LABEL_87;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_87;
            }
            v113 = env;
            NativeSupport.raw(a1, aBxes);
            v137.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            if (Boolean.class == 0) {
                // goto LABEL_87;
            }
            v122 = env;
            v352 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v36 = env;
            if (Class.class == 0) {
                // goto LABEL_142;
            }
            v154 = NativeSupport.raw(a1, 3, Class.class, 0);
            v36 = env;
            if (Object.class == 0) {
                // goto LABEL_142;
            }
            NativeSupport.raw(a1, v154, 0, Object.class);
            v122 = env;
            v161 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v154[1] = v161;
            v154[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_87;
            }
            v164 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            v36 = env;
            if (Object.class == 0) {
                // goto LABEL_142;
            }
            v166 = NativeSupport.raw(a1, 3, Object.class, 0, v154, v146);
            v166[0] = v137;
            v166[1] = "\u00ef";
            v166[2] = v164;
            if (InternalUtil.class == 0) {
                // goto LABEL_87;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_87;
            }
            v351 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_87;
            }
            v351 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            v172 = NewGlobalRef(v351);
            v351 = sub_46EF4360ED20(a1, 55040, v172);
            // goto LABEL_42;
            // goto LABEL_226;
            // label LABEL_87:
            v102 = NativeSupport.exceptionOccurred();
            // goto LABEL_143;
            // goto LABEL_226;
            // label LABEL_220:
            v102 = NativeSupport.raw(a1);
            // goto LABEL_143;
        }
        // label LABEL_42:
        v36 = env;
        if (Object.class == 0) {
            // goto LABEL_142;
        }
        v50 = NativeSupport.raw(a1, 3, Object.class, 0, v37);
        v50[0] = v48;
        if (Long.class == 0) {
            // goto LABEL_87;
        }
        if (Long.class == 0) {
            // goto LABEL_87;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_87;
        }
        v56 = Long.valueOf();
        v50[1] = v56;
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        v57 = Long.valueOf();
        v50[2] = v57;
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_87;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_87;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_87;
        }
        v61 = InternalUtil.invokeSpread();
        v346 = (int)(v61.booleanValue());
        if (((int)v346) == 0) {
            return 0.0;
        }
        // goto LABEL_244;
        v62 = NativeSupport.exceptionOccurred();
        v64 = env;
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_159;
        }
        if ((NativeSupport.raw(a1, v62, IllegalArgumentException.class)) == 0) {
            v66 = v62 instanceof IllegalArgumentException;
            // label LABEL_189:
            if (v66 == 0) {
                // goto LABEL_291;
            }
            // goto LABEL_190;
        }
        // label LABEL_145:
        if (((int)(NativeSupport.raw(55045, v351))) != 0) {
            // goto LABEL_146;
        }
        // label LABEL_166:
        v191 = NativeSupport.exceptionOccurred();
        // label LABEL_187:
        v222 = env;
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_290;
        }
        v66 = NativeSupport.raw(a1, v191, IllegalArgumentException.class);
        // goto LABEL_189;
        v176 = env;
        if (Class.class == 0) {
            // goto LABEL_186;
        }
        v193 = NativeSupport.raw(a1, 3, Class.class, 0);
        v176 = env;
        // label LABEL_186:
        v191 = NativeSupport.raw(a1);
        // goto LABEL_187;
        NativeSupport.raw(a1, v193, 2, v196);
        if (methodType == 0) {
            // goto LABEL_166;
        }
        v200 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_166;
        }
        // goto LABEL_166;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_166;
        }
        v202 = env;
        if (self.findStatic == 0) {
            v191 = NativeSupport.raw(a1);
            // goto LABEL_187;
        }
        v340 = NativeSupport.raw(a1, aBxes);
        v190.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_166;
        }
        if (IllegalArgumentException.class == 0) {
            v62 = NativeSupport.exceptionOccurred();
            // goto LABEL_160;
        }
        v208 = env;
        if (Class.class == 0) {
            // goto LABEL_235;
        }
        v209 = NativeSupport.raw(a1, 3, Class.class, 0, v340, v200);
        v208 = env;
        if (Object.class == 0) {
            // goto LABEL_235;
        }
        NativeSupport.raw(a1, v209, 0, Object.class);
        v214 = env;
        if (Long.TYPE == 0) {
            v220 = NativeSupport.raw(a1);
            // goto LABEL_236;
        }
        v216 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v209[1] = v216;
        v209[2] = Long.TYPE;
        v219 = Object.methodType();
        v208 = env;
        v261 = NativeSupport.raw(a1, 3, Object.class, 0, v209);
        v261[0] = v190;
        v261[1] = "\u00c9";
        v261[2] = v219;
        v351 = InternalUtil.invokeMethodHandle();
        v351 = InternalUtil.spreadOf();
        v267 = NewGlobalRef(v351);
        v351 = sub_46EF4360ED20(a1, 55045, v267);
        // label LABEL_146:
        v176 = env;
        v177 = NativeSupport.raw(a1, 3, Object.class, 0);
        v177[0] = v62;
        v183 = Long.valueOf();
        v177[1] = v183;
        v184 = Long.valueOf();
        v177[2] = v184;
        v188 = InternalUtil.invokeSpread();
        if (v188 != 0) {
            Throw();
        } else {
            v259 = env;
            if (NullPointerException.class == 0) {
                v191 = NativeSupport.raw(a1);
                // goto LABEL_187;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_166;
        // goto LABEL_186;
        // goto LABEL_185;
        // label LABEL_235:
        v220 = NativeSupport.raw(a1);
        // goto LABEL_236;
        // label LABEL_185:
        v220 = NativeSupport.exceptionOccurred();
        // label LABEL_236:
        if ((v220 instanceof IllegalArgumentException) == 0) {
            v270 = env;
            // label LABEL_292:
            NativeSupport.raw(a1, v220);
            return 0.0;
        }
        // label LABEL_191:
        if (((int)(NativeSupport.raw(55048, v351))) == 0) {
            v224 = Object.lookup();
            return 0.0;
            v226 = new Class[3];
            v226[0] = MethodHandles.Lookup.class;
            v226[1] = String.class;
            v226[2] = MethodType.class;
            v233 = MethodType.methodType();
            return 0.0;
            v224.findStatic();
            return 0.0;
            v238 = new Class[3];
            v238[0] = Object.class;
            v238[1] = Long.TYPE;
            v238[2] = Long.TYPE;
            v247 = MethodType.methodType();
            v249 = new Object[3];
            v249[0] = v224;
            v249[1] = "\u00c9";
            v249[2] = v247;
            v351 = InternalUtil.invokeMethodHandle();
            v351 = InternalUtil.spreadOf();
            v255 = NewGlobalRef(v351);
            // goto LABEL_321;
        }
        // label LABEL_275:
        v291 = new Object[3];
        v291[0] = v220;
        v296 = Long.valueOf();
        v291[1] = v296;
        v297 = Long.valueOf();
        v291[2] = v297;
        v301 = InternalUtil.invokeSpread();
        if (v301 != 0) {
            v270 = env;
            // goto LABEL_292;
        }
        // goto LABEL_286;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef380cc210  ((Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;)
    // lift confidence: high
    private static IllegalArgumentException a(IllegalArgumentException arg0) {
        return arg0;
    }

    // native EA: 0x46ef380cc220  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x33D3;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (di.c == 0) {
            // goto LABEL_206;
        }
        v158 = di.c.get(v9);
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
        if (di.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= di.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(di.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(di.b, v40, 2);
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
        if (di.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = di.d.get(v158);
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
            if (((int)(NativeSupport.raw(55050, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 55050, v119);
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
            if (((int)(NativeSupport.raw(55053, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 55053, v125);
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
                        if (((int)(NativeSupport.raw(55055, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x690064002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 55055, v155);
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
            if (di.class == 0) {
                // goto LABEL_185;
            }
            if (di.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (di.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, di.class, di.d);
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
        if (di.c == 0) {
            // goto LABEL_206;
        }
        v158 = di.c.putIfAbsent(v9);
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

    // native EA: 0x46ef380ce500  ((IJIIJ)I)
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

    // native EA: 0x46ef380ce600  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = di.a(v73);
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

    // native EA: 0x46ef380cf200  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (di.class == 0) {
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
        if (((int)(NativeSupport.raw(55051, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 55051, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(55052, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 55052, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(55054, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 55054, v86);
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

    // native EA: 0x46ef380d0470  ((JJ)I)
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
        if (di.class == 0) {
            // goto LABEL_138;
        }
        if (di.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (di.f == 0) {
            // goto LABEL_135;
        }
        if (v6 >= di.f.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (di.f[0] != 0) {
            // goto LABEL_7;
        }
        if (di.class == 0) {
            // goto LABEL_138;
        }
        if (di.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (di.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= di.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((di.e[0] != 0) && ((di.e[0] instanceof String) != 0)) {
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
                    v62 = ((-42) + ((v5 >> 35) & 0x7F)) + ((((-42) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = di.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (di.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = di.e[0].toCharArray();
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
                        if (di.class == 0) {
                            break;
                        }
                        if (di.f == 0) {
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
                        if (di.f == 0) {
                            // goto LABEL_135;
                        }
                        di.f[(int)v6] = v50;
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

    // native EA: 0x46ef380d1330  (()V)
    // lift confidence: low
    private static void a() {
            long v43;
            long v45;
            long v47;
            long v49;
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
            long v79;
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
            long v275;
            long v277;
            long v279;
            long v281;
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
            long v336;
            long v337;
            long v338;
            long v339;
            long v340;
            long v341;
            long v342;
            long v343;
            long v344;
            Object[] v345 = new Object[63];
            Object[] v353 = new Object[3];
            Object[] v355 = new Object[4];
            Object[] v357 = new Object[4];
            Object[] v359 = new Object[5];
            Object[] v362 = new Object[5];
            Object[] v365 = new Object[5];
            Object[] v368 = new Object[5];
            Object[] v371 = new Object[5];
            Object[] v374 = new Object[5];
            Object[] v377 = new Object[5];
            Object[] v380 = new Object[5];
            Object[] v383 = new Object[5];
            Object[] v386 = new Object[5];
            Object[] v389 = new Object[5];
            Object[] v392 = new Object[5];
            Object[] v395 = new Object[5];
            Object[] v398 = new Object[5];
            Object[] v401 = new Object[5];
            Object[] v404 = new Object[5];
            Object[] v407 = new Object[5];
            Object[] v410 = new Object[5];
            Object[] v413 = new Object[5];
            Object[] v416 = new Object[5];
            Object[] v418 = new Object[8];
            Object[] v421 = new Object[4];
            Object[] v422 = new Object[4];
            Object[] v423 = new Object[8];
            Object[] v425 = new Object[8];
            Object[] v427 = new Object[6];
            Object[] v428 = new Object[6];
            Object[] v429 = new Object[14];
            Object[] v431 = new Object[13];
            Object[] v433 = new Object[13];
            Object[] v435 = new Object[13];
            Object[] v437 = new Object[13];
            Object[] v439 = new Object[13];
            Object[] v441 = new Object[13];
            Object[] v443 = new Object[13];
            Object[] v445 = new Object[13];
            Object[] v447 = new Object[13];
            Object[] v449 = new Object[13];
            Object[] v451 = new Object[13];
            Object[] v453 = new Object[13];
            Object[] v455 = new Object[13];
            Object[] v457 = new Object[13];
            Object[] v459 = new Object[13];
            Object[] v461 = new Object[13];
            Object[] v463 = new Object[13];
            Object[] v465 = new Object[13];
            Object[] v467 = new Object[16];
            Object[] v469 = new Object[18];
            Object[] v471 = new Object[21];
            Object[] v473 = new Object[22];
            Object[] v474 = new Object[25];

        if (((int)(NativeSupport.raw(55056, v344))) != 0) {
            if (di.e != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v47 = NativeSupport.newString(&0x4B0064002D006E);
            v344 = v47.intern();
            v49 = NewGlobalRef(v344);
            v344 = sub_46EF4360ED20(env, 55056, v49);
            if (di.e != 0) {
                // label LABEL_7:
                di.e[0] = v344;
                di.e[1] = Integer.TYPE;
                if (((int)(NativeSupport.raw(55057, v343))) != 0) {
                    if (di.f != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v51 = NativeSupport.newString(stack);
                    v343 = v51.intern();
                    v53 = NewGlobalRef(v343);
                    v343 = sub_46EF4360ED20(env, 55057, v53);
                    if (di.f != 0) {
                        // label LABEL_17:
                        di.f[1] = v343;
                        if (((int)(NativeSupport.raw(55058, v342))) != 0) {
                        } else {
                            __rdtsc();
                            v54 = NativeSupport.newString(&0x2E004C007E0000);
                            v342 = v54.intern();
                            v56 = NewGlobalRef(v342);
                            v342 = sub_46EF4360ED20(env, 55058, v56);
                        }
                        di.e[2] = v342;
                        if (((int)(NativeSupport.raw(55059, v341))) != 0) {
                        } else {
                            __rdtsc();
                            v57 = NativeSupport.newString(&0x6B007A002C0054);
                            v341 = v57.intern();
                            v59 = NewGlobalRef(v341);
                            v341 = sub_46EF4360ED20(env, 55059, v59);
                        }
                        di.e[3] = v341;
                        if (((int)(NativeSupport.raw(55060, v340))) != 0) {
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
                            v340 = v60.intern();
                            v62 = NewGlobalRef(v340);
                            v340 = sub_46EF4360ED20(env, 55060, v62);
                        }
                        di.e[4] = v340;
                        di.e[5] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(55061, v339))) != 0) {
                            if (di.f != 0) {
                                // goto LABEL_36;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v63 = NativeSupport.newString(stack);
                            v339 = v63.intern();
                            v65 = NewGlobalRef(v339);
                            v339 = sub_46EF4360ED20(env, 55061, v65);
                            if (di.f != 0) {
                                // label LABEL_36:
                                di.f[5] = v339;
                                if (((int)(NativeSupport.raw(55062, v338))) != 0) {
                                } else {
                                    __rdtsc();
                                    v66 = NativeSupport.newString(&0x120049006D000F);
                                    v338 = v66.intern();
                                    v68 = NewGlobalRef(v338);
                                    v338 = sub_46EF4360ED20(env, 55062, v68);
                                }
                                di.e[6] = v338;
                                if (((int)(NativeSupport.raw(55063, v337))) != 0) {
                                } else {
                                    __rdtsc();
                                    v69 = NativeSupport.newString(stack);
                                    v337 = v69.intern();
                                    v71 = NewGlobalRef(v337);
                                    v337 = sub_46EF4360ED20(env, 55063, v71);
                                }
                                di.e[7] = v337;
                                di.e[8] = Void.TYPE;
                                if (((int)(NativeSupport.raw(55064, v336))) != 0) {
                                    if (di.f != 0) {
                                        // label LABEL_52:
                                        di.f[8] = v336;
                                        di.e[9] = Double.TYPE;
                                        if (((int)(NativeSupport.raw(55065, v335))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v43 = NativeSupport.newString(stack);
                                            v335 = v43.intern();
                                            v45 = NewGlobalRef(v335);
                                            v335 = sub_46EF4360ED20(env, 55065, v45);
                                        }
                                        if (di.f != 0) {
                                            di.f[9] = v335;
                                            if (((int)(NativeSupport.raw(55066, v334))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v75 = NativeSupport.newString(&0x780006001C001D);
                                                v334 = v75.intern();
                                                v77 = NewGlobalRef(v334);
                                                v334 = sub_46EF4360ED20(env, 55066, v77);
                                            }
                                            di.e[10] = v334;
                                            if (((int)(NativeSupport.raw(55067, v333))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v79 = NativeSupport.newString(&0x6A0053005E0032);
                                                v333 = v79.intern();
                                                v81 = NewGlobalRef(v333);
                                                v333 = sub_46EF4360ED20(env, 55067, v81);
                                            }
                                            di.e[11] = v333;
                                            if (((int)(NativeSupport.raw(55068, v332))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v83 = NativeSupport.newString(&0x470023003A0012);
                                                v332 = v83.intern();
                                                v85 = NewGlobalRef(v332);
                                                v332 = sub_46EF4360ED20(env, 55068, v85);
                                            }
                                            di.e[12] = v332;
                                            if (((int)(NativeSupport.raw(55069, v331))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v87 = NativeSupport.newString(stack);
                                                v331 = v87.intern();
                                                v89 = NewGlobalRef(v331);
                                                v331 = sub_46EF4360ED20(env, 55069, v89);
                                            }
                                            di.e[13] = v331;
                                            if (((int)(NativeSupport.raw(55070, v330))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v91 = NativeSupport.newString(stack);
                                                v330 = v91.intern();
                                                v93 = NewGlobalRef(v330);
                                                v330 = sub_46EF4360ED20(env, 55070, v93);
                                            }
                                            di.e[14] = v330;
                                            if (((int)(NativeSupport.raw(55071, v329))) != 0) {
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
                                                v329 = v95.intern();
                                                v97 = NewGlobalRef(v329);
                                                v329 = sub_46EF4360ED20(env, 55071, v97);
                                            }
                                            di.e[15] = v329;
                                            if (((int)(NativeSupport.raw(55072, v328))) != 0) {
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
                                                v99 = NativeSupport.newString(stack);
                                                v328 = v99.intern();
                                                v101 = NewGlobalRef(v328);
                                                v328 = sub_46EF4360ED20(env, 55072, v101);
                                            }
                                            di.e[16] = v328;
                                            if (((int)(NativeSupport.raw(55073, v327))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v103 = NativeSupport.newString(stack);
                                                v327 = v103.intern();
                                                v105 = NewGlobalRef(v327);
                                                v327 = sub_46EF4360ED20(env, 55073, v105);
                                            }
                                            di.e[17] = v327;
                                            if (((int)(NativeSupport.raw(55074, v326))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v107 = NativeSupport.newString(stack);
                                                v326 = v107.intern();
                                                v109 = NewGlobalRef(v326);
                                                v326 = sub_46EF4360ED20(env, 55074, v109);
                                            }
                                            di.e[18] = v326;
                                            if (((int)(NativeSupport.raw(55076, v325))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v111 = NativeSupport.newString(stack);
                                                v325 = v111.intern();
                                                v113 = NewGlobalRef(v325);
                                                v325 = sub_46EF4360ED20(env, 55076, v113);
                                            }
                                            di.e[19] = v325;
                                            if (((int)(NativeSupport.raw(55078, v324))) != 0) {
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
                                                v115 = NativeSupport.newString(stack);
                                                v324 = v115.intern();
                                                v117 = NewGlobalRef(v324);
                                                v324 = sub_46EF4360ED20(env, 55078, v117);
                                            }
                                            di.e[20] = v324;
                                            if (((int)(NativeSupport.raw(55079, v323))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v119 = NativeSupport.newString(stack);
                                                v323 = v119.intern();
                                                v121 = NewGlobalRef(v323);
                                                v323 = sub_46EF4360ED20(env, 55079, v121);
                                            }
                                            di.e[21] = v323;
                                            if (((int)(NativeSupport.raw(55080, v322))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v123 = NativeSupport.newString(stack);
                                                v322 = v123.intern();
                                                v125 = NewGlobalRef(v322);
                                                v322 = sub_46EF4360ED20(env, 55080, v125);
                                            }
                                            di.e[22] = v322;
                                            if (((int)(NativeSupport.raw(55081, v321))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v127 = NativeSupport.newString(stack);
                                                v321 = v127.intern();
                                                v129 = NewGlobalRef(v321);
                                                v321 = sub_46EF4360ED20(env, 55081, v129);
                                            }
                                            di.e[23] = v321;
                                            if (((int)(NativeSupport.raw(55082, v320))) != 0) {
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
                                                v131 = NativeSupport.newString(stack);
                                                v320 = v131.intern();
                                                v133 = NewGlobalRef(v320);
                                                v320 = sub_46EF4360ED20(env, 55082, v133);
                                            }
                                            di.e[24] = v320;
                                            if (((int)(NativeSupport.raw(55083, v319))) != 0) {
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
                                                v135 = NativeSupport.newString(stack);
                                                v319 = v135.intern();
                                                v137 = NewGlobalRef(v319);
                                                v319 = sub_46EF4360ED20(env, 55083, v137);
                                            }
                                            di.e[25] = v319;
                                            if (((int)(NativeSupport.raw(55084, v318))) != 0) {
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
                                                v139 = NativeSupport.newString(stack);
                                                v318 = v139.intern();
                                                v141 = NewGlobalRef(v318);
                                                v318 = sub_46EF4360ED20(env, 55084, v141);
                                            }
                                            di.e[26] = v318;
                                            if (((int)(NativeSupport.raw(55085, v317))) != 0) {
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
                                                v143 = NativeSupport.newString(stack);
                                                v317 = v143.intern();
                                                v145 = NewGlobalRef(v317);
                                                v317 = sub_46EF4360ED20(env, 55085, v145);
                                            }
                                            di.e[27] = v317;
                                            if (((int)(NativeSupport.raw(55086, v316))) != 0) {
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
                                                v147 = NativeSupport.newString(stack);
                                                v316 = v147.intern();
                                                v149 = NewGlobalRef(v316);
                                                v316 = sub_46EF4360ED20(env, 55086, v149);
                                            }
                                            di.e[28] = v316;
                                            if (((int)(NativeSupport.raw(55088, v315))) != 0) {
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
                                                v151 = NativeSupport.newString(stack);
                                                v315 = v151.intern();
                                                v153 = NewGlobalRef(v315);
                                                v315 = sub_46EF4360ED20(env, 55088, v153);
                                            }
                                            di.e[29] = v315;
                                            if (((int)(NativeSupport.raw(55091, v314))) != 0) {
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
                                                v155 = NativeSupport.newString(stack);
                                                v314 = v155.intern();
                                                v157 = NewGlobalRef(v314);
                                                v314 = sub_46EF4360ED20(env, 55091, v157);
                                            }
                                            di.e[30] = v314;
                                            if (((int)(NativeSupport.raw(55093, v313))) != 0) {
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
                                                v159 = NativeSupport.newString(stack);
                                                v313 = v159.intern();
                                                v161 = NewGlobalRef(v313);
                                                v313 = sub_46EF4360ED20(env, 55093, v161);
                                            }
                                            di.e[31] = v313;
                                            if (((int)(NativeSupport.raw(55094, v312))) != 0) {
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
                                                v163 = NativeSupport.newString(stack);
                                                v312 = v163.intern();
                                                v165 = NewGlobalRef(v312);
                                                v312 = sub_46EF4360ED20(env, 55094, v165);
                                            }
                                            di.e[32] = v312;
                                            if (((int)(NativeSupport.raw(55095, v311))) != 0) {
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
                                                v167 = NativeSupport.newString(stack);
                                                v311 = v167.intern();
                                                v169 = NewGlobalRef(v311);
                                                v311 = sub_46EF4360ED20(env, 55095, v169);
                                            }
                                            di.e[33] = v311;
                                            if (((int)(NativeSupport.raw(55096, v310))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v171 = NativeSupport.newString(stack);
                                                v310 = v171.intern();
                                                v173 = NewGlobalRef(v310);
                                                v310 = sub_46EF4360ED20(env, 55096, v173);
                                            }
                                            di.e[34] = v310;
                                            if (((int)(NativeSupport.raw(55097, v309))) != 0) {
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
                                                v175 = NativeSupport.newString(stack);
                                                v309 = v175.intern();
                                                v177 = NewGlobalRef(v309);
                                                v309 = sub_46EF4360ED20(env, 55097, v177);
                                            }
                                            di.e[35] = v309;
                                            if (((int)(NativeSupport.raw(55098, v308))) != 0) {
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
                                                v179 = NativeSupport.newString(stack);
                                                v308 = v179.intern();
                                                v181 = NewGlobalRef(v308);
                                                v308 = sub_46EF4360ED20(env, 55098, v181);
                                            }
                                            di.e[36] = v308;
                                            if (((int)(NativeSupport.raw(55099, v307))) != 0) {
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
                                                v183 = NativeSupport.newString(stack);
                                                v307 = v183.intern();
                                                v185 = NewGlobalRef(v307);
                                                v307 = sub_46EF4360ED20(env, 55099, v185);
                                            }
                                            di.e[37] = v307;
                                            if (((int)(NativeSupport.raw(55101, v306))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v187 = NativeSupport.newString(stack);
                                                v306 = v187.intern();
                                                v189 = NewGlobalRef(v306);
                                                v306 = sub_46EF4360ED20(env, 55101, v189);
                                            }
                                            di.e[38] = v306;
                                            if (((int)(NativeSupport.raw(55104, v305))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v191 = NativeSupport.newString(stack);
                                                v305 = v191.intern();
                                                v193 = NewGlobalRef(v305);
                                                v305 = sub_46EF4360ED20(env, 55104, v193);
                                            }
                                            di.e[39] = v305;
                                            if (((int)(NativeSupport.raw(55105, v304))) != 0) {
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
                                                v195 = NativeSupport.newString(stack);
                                                v304 = v195.intern();
                                                v197 = NewGlobalRef(v304);
                                                v304 = sub_46EF4360ED20(env, 55105, v197);
                                            }
                                            di.e[40] = v304;
                                            if (((int)(NativeSupport.raw(55106, v303))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v199 = NativeSupport.newString(stack);
                                                v303 = v199.intern();
                                                v201 = NewGlobalRef(v303);
                                                v303 = sub_46EF4360ED20(env, 55106, v201);
                                            }
                                            di.e[41] = v303;
                                            if (((int)(NativeSupport.raw(55107, v302))) != 0) {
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
                                                v203 = NativeSupport.newString(stack);
                                                v302 = v203.intern();
                                                v205 = NewGlobalRef(v302);
                                                v302 = sub_46EF4360ED20(env, 55107, v205);
                                            }
                                            di.e[42] = v302;
                                            if (((int)(NativeSupport.raw(55109, v301))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v207 = NativeSupport.newString(stack);
                                                v301 = v207.intern();
                                                v209 = NewGlobalRef(v301);
                                                v301 = sub_46EF4360ED20(env, 55109, v209);
                                            }
                                            di.e[43] = v301;
                                            if (((int)(NativeSupport.raw(55112, v300))) != 0) {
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
                                                v211 = NativeSupport.newString(stack);
                                                v300 = v211.intern();
                                                v213 = NewGlobalRef(v300);
                                                v300 = sub_46EF4360ED20(env, 55112, v213);
                                            }
                                            di.e[44] = v300;
                                            if (((int)(NativeSupport.raw(55113, v299))) != 0) {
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
                                                v215 = NativeSupport.newString(stack);
                                                v299 = v215.intern();
                                                v217 = NewGlobalRef(v299);
                                                v299 = sub_46EF4360ED20(env, 55113, v217);
                                            }
                                            di.e[45] = v299;
                                            if (((int)(NativeSupport.raw(55114, v298))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v219 = NativeSupport.newString(stack);
                                                v298 = v219.intern();
                                                v221 = NewGlobalRef(v298);
                                                v298 = sub_46EF4360ED20(env, 55114, v221);
                                            }
                                            di.e[46] = v298;
                                            if (((int)(NativeSupport.raw(55115, v297))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v223 = NativeSupport.newString(stack);
                                                v297 = v223.intern();
                                                v225 = NewGlobalRef(v297);
                                                v297 = sub_46EF4360ED20(env, 55115, v225);
                                            }
                                            di.e[47] = v297;
                                            if (((int)(NativeSupport.raw(55116, v296))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v227 = NativeSupport.newString(stack);
                                                v296 = v227.intern();
                                                v229 = NewGlobalRef(v296);
                                                v296 = sub_46EF4360ED20(env, 55116, v229);
                                            }
                                            di.e[48] = v296;
                                            if (((int)(NativeSupport.raw(55118, v295))) != 0) {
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
                                                v231 = NativeSupport.newString(stack);
                                                v295 = v231.intern();
                                                v233 = NewGlobalRef(v295);
                                                v295 = sub_46EF4360ED20(env, 55118, v233);
                                            }
                                            di.e[49] = v295;
                                            if (((int)(NativeSupport.raw(55120, v294))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v235 = NativeSupport.newString(stack);
                                                v294 = v235.intern();
                                                v237 = NewGlobalRef(v294);
                                                v294 = sub_46EF4360ED20(env, 55120, v237);
                                            }
                                            di.e[50] = v294;
                                            if (((int)(NativeSupport.raw(55122, v293))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v239 = NativeSupport.newString(stack);
                                                v293 = v239.intern();
                                                v241 = NewGlobalRef(v293);
                                                v293 = sub_46EF4360ED20(env, 55122, v241);
                                            }
                                            di.e[51] = v293;
                                            if (((int)(NativeSupport.raw(55123, v292))) != 0) {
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
                                                v243 = NativeSupport.newString(stack);
                                                v292 = v243.intern();
                                                v245 = NewGlobalRef(v292);
                                                v292 = sub_46EF4360ED20(env, 55123, v245);
                                            }
                                            di.e[52] = v292;
                                            if (((int)(NativeSupport.raw(55124, v291))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v247 = NativeSupport.newString(stack);
                                                v291 = v247.intern();
                                                v249 = NewGlobalRef(v291);
                                                v291 = sub_46EF4360ED20(env, 55124, v249);
                                            }
                                            di.e[53] = v291;
                                            if (((int)(NativeSupport.raw(55125, v290))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v251 = NativeSupport.newString(stack);
                                                v290 = v251.intern();
                                                v253 = NewGlobalRef(v290);
                                                v290 = sub_46EF4360ED20(env, 55125, v253);
                                            }
                                            di.e[54] = v290;
                                            if (((int)(NativeSupport.raw(55126, v289))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v255 = NativeSupport.newString(stack);
                                                v289 = v255.intern();
                                                v257 = NewGlobalRef(v289);
                                                v289 = sub_46EF4360ED20(env, 55126, v257);
                                            }
                                            di.e[55] = v289;
                                            if (((int)(NativeSupport.raw(55127, v288))) != 0) {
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
                                                v259 = NativeSupport.newString(stack);
                                                v288 = v259.intern();
                                                v261 = NewGlobalRef(v288);
                                                v288 = sub_46EF4360ED20(env, 55127, v261);
                                            }
                                            di.e[56] = v288;
                                            if (((int)(NativeSupport.raw(55128, v287))) != 0) {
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
                                                v263 = NativeSupport.newString(stack);
                                                v287 = v263.intern();
                                                v265 = NewGlobalRef(v287);
                                                v287 = sub_46EF4360ED20(env, 55128, v265);
                                            }
                                            di.e[57] = v287;
                                            if (((int)(NativeSupport.raw(55130, v286))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v267 = NativeSupport.newString(stack);
                                                v286 = v267.intern();
                                                v269 = NewGlobalRef(v286);
                                                v286 = sub_46EF4360ED20(env, 55130, v269);
                                            }
                                            di.e[58] = v286;
                                            if (((int)(NativeSupport.raw(55131, v285))) != 0) {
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
                                                v271 = NativeSupport.newString(stack);
                                                v285 = v271.intern();
                                                v273 = NewGlobalRef(v285);
                                                v285 = sub_46EF4360ED20(env, 55131, v273);
                                            }
                                            di.e[59] = v285;
                                            if (((int)(NativeSupport.raw(55134, v284))) != 0) {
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
                                                v275 = NativeSupport.newString(stack);
                                                v284 = v275.intern();
                                                v277 = NewGlobalRef(v284);
                                                v284 = sub_46EF4360ED20(env, 55134, v277);
                                            }
                                            di.e[60] = v284;
                                            if (((int)(NativeSupport.raw(55138, v283))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v279 = NativeSupport.newString(stack);
                                                v283 = v279.intern();
                                                v281 = NewGlobalRef(v283);
                                                v283 = sub_46EF4360ED20(env, 55138, v281);
                                            }
                                            di.e[61] = v283;
                                            return;
                                        }
                                        // label LABEL_114:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v72 = NativeSupport.newString(stack);
                                    v336 = v72.intern();
                                    v74 = NewGlobalRef(v336);
                                    v336 = sub_46EF4360ED20(env, 55064, v74);
                                    if (di.f != 0) {
                                        // goto LABEL_52;
                                    }
                                }
                                // goto LABEL_114;
                            }
                        }
                        // goto LABEL_114;
                    }
                }
                // goto LABEL_114;
            }
        }
        // goto LABEL_114;
    }

    // native EA: 0x46ef380d8df0  ((JJ)Ljava/lang/Class;)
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

        v53 = di.a(arg0);
        v54 = v53;
        if (di.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= di.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((di.e[0] == 0) || (v15 = di.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((di.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (di.class == 0) {
            // goto LABEL_41;
        }
        if (di.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (di.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, di.class, di.f);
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
        if (di.class == 0) {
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
        if (di.class == 0) {
            // goto LABEL_41;
        }
        if (di.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, di.class, di.e);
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

    // native EA: 0x46ef380d95d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef380d9a50  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (di.class == 0) {
            // goto LABEL_4;
        }
        if (di.a == 0) {
            // goto LABEL_4;
        }
        v30 = di.a(arg0);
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
                if (di.class == 0) {
                    // goto LABEL_4;
                }
                if (di.b == 0) {
                    // goto LABEL_4;
                }
                v30 = di.b(v30);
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

    // native EA: 0x46ef380d9e30  ((JJ)Ljava/lang/reflect/Field;)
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

        if (di.class == 0) {
            // goto LABEL_4;
        }
        if (di.a == 0) {
            // goto LABEL_4;
        }
        v150 = di.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (di.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (di.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= di.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (di.e[0] != 0) {
            v16 = di.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (di.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (di.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < di.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (di.f[0] != 0) {
                        v150 = di.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (di.f[0] != 0) {
                            v150 = di.f[0].substring(v151);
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
                            if (di.class == 0) {
                                // goto LABEL_4;
                            }
                            if (di.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = di.b(v150);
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
                            if (di.f[0] != 0) {
                                v150 = di.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (di.f[0] != 0) {
                                    v150 = di.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (di.f[0] != 0) {
                                        v150 = di.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = di.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (di.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = di.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (di.e == 0) {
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
                                                if (di.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                di.e[(int)v151] = v124;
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
                                                        if (di.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (di.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = di.b(v150);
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
                                            if (di.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = di.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(55075, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 55075, v94);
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
                                                if (((int)(NativeSupport.raw(55077, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 55077, v148);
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
                                            if (di.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = di.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = di.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (di.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (di.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = di.b(&0x360273CEAE581);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = di.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (di.class == 0) {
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
        v108 = di.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (di.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = di.e[0].getKey();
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

    // native EA: 0x46ef380dbe10  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef380dc590  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (di.class == 0) {
            // goto LABEL_4;
        }
        if (di.a == 0) {
            // goto LABEL_4;
        }
        v37 = di.a(arg0);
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
                if (di.class == 0) {
                    // goto LABEL_4;
                }
                if (di.b == 0) {
                    // goto LABEL_4;
                }
                v37 = di.b(v37);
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

    // native EA: 0x46ef380dc9f0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (di.class == 0) {
            // goto LABEL_4;
        }
        if (di.a == 0) {
            // goto LABEL_4;
        }
        v315 = di.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (di.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (di.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= di.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((di.e[0] == 0) || (v16 = di.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = di.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (di.e[0] != 0) {
                v315 = di.e[0].getKey();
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
        if (di.class == 0) {
            // goto LABEL_4;
        }
        if (di.b == 0) {
            // goto LABEL_4;
        }
        v315 = di.b(v315);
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
                if (di.class == 0) {
                    // goto LABEL_4;
                }
                if (di.b == 0) {
                    // goto LABEL_4;
                }
                v315 = di.b(v315);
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
        if (di.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (di.a == 0) {
                // goto LABEL_4;
            }
            v315 = di.a(&AbstractMap.SimpleImmutableEntry.f[0]);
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
            if (((int)(NativeSupport.raw(55087, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 55087, v105);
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
                v315 = di.b(&0x360273CEAE581);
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
                            if (di.class == 0) {
                                // goto LABEL_4;
                            }
                            if (di.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = di.b(v315);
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
                        if (di.e == 0) {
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
                        if (di.e == 0) {
                            // goto LABEL_289;
                        }
                        di.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(55089, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 55089, v172);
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
                        if (((int)(NativeSupport.raw(55090, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 55090, v197);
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
                        if (di.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = di.e[0].getName();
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
                        if (di.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = di.e[0].getName();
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
                                if (((int)(NativeSupport.raw(55092, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 55092, v223);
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
                        if (di.class == 0) {
                            // goto LABEL_4;
                        }
                        if (di.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = di.b(&0x360273CEAE581);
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
            if (di.class == 0) {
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

    // native EA: 0x46ef380dff10  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 223) {
            if ((((int)v138) != 67) && (((int)v138) != 100)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 248) || (((int)v138) == 224)) {
            // label LABEL_11:
            if (di.class == 0) {
                // goto LABEL_22;
            }
            if (di.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (di.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, di.class, di.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (di.e == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, di.class, di.e);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (di.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, di.class, di.a, arg4);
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
                        case 100:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 224:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 248:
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
        if (di.class == 0) {
            // goto LABEL_22;
        }
        if (di.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, di.class, di.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (di.e == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, di.class, di.e);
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
        if (di.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, di.class, di.a, arg4);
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
                                if (v138 == 201) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 239) {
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
        if (((int)(NativeSupport.raw(55100, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 55100, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(55102, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 55102, v110);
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
        if (((int)(NativeSupport.raw(55103, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 55103, v113);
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

    // native EA: 0x46ef380e1d30  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = di.a(arg0);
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

    // native EA: 0x46ef380e23b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (di.class == 0) {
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
        if (di.class == 0) {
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
        if (((int)(NativeSupport.raw(55108, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 55108, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(55110, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 55110, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(55111, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 55111, v79);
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
            super.<init>(v86, di.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef380e3560  (()V)
    // lift confidence: low
    private static void _947fa67a9a12ed7d70f84b6fce9eea80() {
            long v22;
            long v29;
            long v30;
            long v35;
            long v39;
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
            int v115;
            int v120;
            int v122;
            int v124;
            long v126;
            int v127;
            long v129;
            int v130;
            long v132;
            int v133;
            long v135;
            int v136;
            int v138;
            int v142;
            long v143;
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
            long v165;
            long v170;
            long v172;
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
            int v200;
            long v209;
            long v215;
            long v217;
            long v224;
            long v233;
            long v240;
            long v242;
            long v248;
            long v250;
            long v254;
            long v258;
            long v262;
            long v268;
            long v270;
            long v277;
            long v286;
            long v293;
            long v295;
            long v301;
            long v303;
            long v307;
            long v311;
            long v315;
            long v321;
            long v323;
            long v330;
            long v339;
            long v346;
            long v348;
            long v354;
            long v356;
            long v360;
            long v364;
            long v368;
            long v373;
            long v375;
            long v377;
            long v384;
            long v393;
            long v400;
            long v402;
            long v408;
            long v410;
            long v414;
            long v418;
            long v422;
            long v428;
            long v430;
            long v437;
            long v446;
            long v453;
            long v455;
            long v461;
            long v463;
            long v467;
            long v471;
            long v475;
            long v487;
            long v488;
            long v489;
            long v490;
            long v493;
            long v507;
            long v510;
            long v511;
            long v512;
            long v513;
            long v514;
            long v515;
            int v544;
            Object[] v545 = new Object[2];
            Object[] v547 = new Object[2];
            Object[] v549 = new Object[4];
            Object[] v551 = new Object[4];
            Object[] v552 = new Object[65];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v487 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v487 == 0) {
            // goto LABEL_455;
        }
        v487 = v487.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Cj == 0) {
            // goto LABEL_4;
        }
        v487 = odd.Cj(v487);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (di.class == 0) {
            // goto LABEL_4;
        }
        if (di.a == 0) {
            // goto LABEL_4;
        }
        di.a = v487;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v487 = 62;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v487 = new Object[(int)v487];
        if (v487 == 0) {
            // goto LABEL_4;
        }
        if (di.e == 0) {
            // goto LABEL_4;
        }
        di.e = v487;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v487 = 62;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v487 = new String[(int)v487];
        if (v487 == 0) {
            // goto LABEL_4;
        }
        if (di.f == 0) {
            // goto LABEL_4;
        }
        di.f = v487;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (di.a == 0) {
            // goto LABEL_4;
        }
        di.a();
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
        v489.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_455;
        }
        super.<init>(v489);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (di.class == 0) {
            // goto LABEL_4;
        }
        if (di.d == 0) {
            // goto LABEL_4;
        }
        di.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (di.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = di.a ^ 0x591D892CBD41;
        if (((int)(NativeSupport.raw(55117, v515))) != 0) {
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
            v515 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v515);
            v30 = sub_46EF4360ED20(env, 55117, v49);
        }
        v487 = Cipher.getInstance(v30);
        v488 = (int)(((int)(v487 >>> 32)) >>> 32);
        v488 = 2;
        if (((int)(NativeSupport.raw(55119, v514))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v514 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v514);
            v35 = sub_46EF4360ED20(env, 55119, v52);
        }
        v489.m256i_i64[0] = v35;
        v489.m256i_i64[0] = SecretKeyFactory.getInstance(v489);
        v489.m256i_i32[2] = 8;
        v39 = new byte[8];
        v489.m256i_i64[1] = v39;
        if (v39 != 0) {
            v489.m256i_i64[2] = v39;
            v489.m256i_i32[6] = 0;
            v490 = (int)(SHIBYTE(di.a));
            if ((v489.m256i_i32[6] >= v39.length) || (v489.m256i_i32[6] < 0)) {
                // label LABEL_223:
                // goto LABEL_456;
            }
            NativeSupport.setByteArrayRegion(v39, v489.m256i_u32[6], 1, v490);
            do {
                v489.m256i_i64[2] = v489.m256i_i64[1];
                v489.m256i_i32[6] = 1;
                v490 = (int)((byte)(((long)(v29 << 8)) >> 56));
                if (v489.m256i_i64[1] == 0) {
                    // goto LABEL_455;
                }
                v57 = v489.m256i_i64[1].length;
                if ((v489.m256i_i32[6] >= v57) || (v489.m256i_i32[6] < 0)) {
                    // goto LABEL_223;
                }
                NativeSupport.setByteArrayRegion(v489.m256i_i64[1], v489.m256i_u32[6], 1, v490);
                if (0 >= 0xFF) {
                    v544 = *v489.m256i_i8;
                    *v489.m256i_i8 = v544;
                } else {
                    v54 = 0 + 1;
                }
                v489.m256i_i32[4] = ++v44;
                v489.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v489.m256i_i64[2] = new DESKeySpec();
            if (v489.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v489.m256i_u64[2]) = *(v489.m256i_u64[1]);
            v489.m256i_i64[1] = v489.m256i_i64[3];
            v489.m256i_i64[2] = v489.m256i_i64[3];
            v489.m256i_i64[3] = v489.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v489.m256i_i64[2] == 0) {
                // goto LABEL_455;
            }
            super.<init>(v489.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v489.m256i_i64[0] == 0) {
                // goto LABEL_455;
            }
            v489.m256i_i64[0] = v489.m256i_i64[0].generateSecret(v489.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v64 = new IvParameterSpec();
            v489.m256i_i64[1] = v64;
            if (v64 == 0) {
                // goto LABEL_4;
            }
            v489.m256i_i64[2] = v64;
            v489.m256i_i32[6] = 8;
            v489.m256i_i64[3] = new byte[8];
            if (v489.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v489.m256i_i64[2] == 0) {
                // goto LABEL_455;
            }
            super.<init>(v489.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v487 == 0) {
                // label LABEL_455:
                // label LABEL_456:
                // goto LABEL_4;
            }
            v487.init(v488);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v487 = 30;
            v69 = new long[30];
            if (v69 == 0) {
                // goto LABEL_4;
            }
            v487 = 0;
            if (((int)(NativeSupport.raw(55121, v513))) != 0) {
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
                v72 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v513 = v72.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v74 = NewGlobalRef(v513);
                v71 = sub_46EF4360ED20(env, 55121, v74);
            }
            v487 = sub_46EF4360F510(env, v71);
            v488 = 0;
            v489.m256i_i32[0] = 8;
            // label LABEL_96:
            if (v71 == 0) {
                // goto LABEL_455;
            }
            v487 = v71.substring(v488);
            if (((int)(NativeSupport.raw(55129, v512))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v84 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v512 = v84.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v86 = NewGlobalRef(v512);
                v83 = sub_46EF4360ED20(env, 55129, v86);
            }
            if (v487 != 0) {
                v487 = v487.getBytes(v83);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v488 = 0;
                v489.m256i_i64[0] = v487;
                v489.m256i_i32[2] = 0;
                if (v487 != 0) {
                    if ((v489.m256i_i32[2] < v487.length) && (v489.m256i_i32[2] >= 0)) {
                        v90 = GetPrimitiveArrayCritical(v487, 0);
                        v489.m256i_i32[0] = *(v90 + v489.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v487, v90, 2);
                        v489.m256i_i64[0] = ((long)v489.m256i_u32[0]) << 56;
                        v489.m256i_i64[1] = v487;
                        v489.m256i_i32[4] = 1;
                        if ((v489.m256i_i32[4] < v487.length) && (v489.m256i_i32[4] >= 0)) {
                            v92 = GetPrimitiveArrayCritical(v487, 0);
                            v489.m256i_i32[2] = *(v92 + v489.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v487, v92, 2);
                            v489.m256i_i64[2] = 2;
                            v489.m256i_i64[0] = ((long)v489.m256i_u8[8]) << 48;
                            v489.m256i_i64[1] = v487;
                            if ((v489.m256i_i32[4] < v487.length) && (v489.m256i_i32[4] >= 0)) {
                                v94 = GetPrimitiveArrayCritical(v487, 0);
                                v489.m256i_i32[2] = *(v94 + v489.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v487, v94, 2);
                                v489.m256i_i64[2] = 3;
                                v489.m256i_i64[0] = ((long)v489.m256i_u8[8]) << 40;
                                v489.m256i_i64[1] = v487;
                                if ((v489.m256i_i32[4] < v487.length) && (v489.m256i_i32[4] >= 0)) {
                                    v96 = GetPrimitiveArrayCritical(v487, 0);
                                    v489.m256i_i32[2] = *(v96 + v489.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v487, v96, 2);
                                    v489.m256i_i64[2] = 4;
                                    v489.m256i_i64[0] = ((long)v489.m256i_u8[8]) << 32;
                                    v489.m256i_i64[1] = v487;
                                    if ((v489.m256i_i32[4] < v487.length) && (v489.m256i_i32[4] >= 0)) {
                                        v98 = GetPrimitiveArrayCritical(v487, 0);
                                        v489.m256i_i32[2] = *(v98 + v489.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v487, v98, 2);
                                        v489.m256i_i64[2] = 5;
                                        v489.m256i_i64[0] = (int)(v489.m256i_i32[2] << 24);
                                        v489.m256i_i64[1] = v487;
                                        if ((v489.m256i_i32[4] < v487.length) && (v489.m256i_i32[4] >= 0)) {
                                            v100 = GetPrimitiveArrayCritical(v487, 0);
                                            v489.m256i_i32[2] = *(v100 + v489.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v487, v100, 2);
                                            v489.m256i_i64[2] = 6;
                                            v489.m256i_i64[0] = v489.m256i_u8[8] << 16;
                                            v489.m256i_i64[1] = v487;
                                            if ((v489.m256i_i32[4] < v487.length) && (v489.m256i_i32[4] >= 0)) {
                                                v102 = GetPrimitiveArrayCritical(v487, 0);
                                                v489.m256i_i32[2] = *(v102 + v489.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v487, v102, 2);
                                                v489.m256i_i64[2] = 7;
                                                v489.m256i_i64[0] = (int)(v489.m256i_i16[4] << 8);
                                                v489.m256i_i64[1] = v487;
                                                if ((v489.m256i_i32[4] < v487.length) && (v489.m256i_i32[4] >= 0)) {
                                                    v104 = GetPrimitiveArrayCritical(v487, 0);
                                                    v489.m256i_i32[2] = *(v104 + v489.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v487, v104, 2);
                                                    v489.m256i_i64[0] = v489.m256i_u8[8];
                                                    v489.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v489.m256i_u64[1]) = *v489.m256i_i8;
                                                    v489.m256i_i64[0] = v489.m256i_i64[2];
                                                    v489.m256i_i32[2] = 8;
                                                    v106 = new byte[8];
                                                    v489.m256i_i64[1] = v106;
                                                    if (v106 != 0) {
                                                        v107 = 0 + 1;
                                                        while (1) {
                                                            v507 = v487;
                                                            v489.m256i_i64[2] = v106;
                                                            v489.m256i_i32[6] = 0;
                                                            v490 = (int)(SHIBYTE(v489.m256i_i64[1]));
                                                            v120 = jni_558(env);
                                                            if (v489.m256i_i32[6] >= v120) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v489.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v106, v489.m256i_u32[6], 1, v490);
                                                            v489.m256i_i64[2] = v489.m256i_i64[1];
                                                            v489.m256i_i32[6] = 1;
                                                            v490 = (int)(SBYTE6(v489.m256i_i64[1]));
                                                            v122 = v489.m256i_i64[1].length;
                                                            if (v489.m256i_i32[6] >= v122) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v489.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v489.m256i_i64[1], v489.m256i_u32[6], 1, v490);
                                                            v489.m256i_i64[2] = v489.m256i_i64[1];
                                                            v489.m256i_i32[6] = 2;
                                                            v490 = (int)(SBYTE5(v489.m256i_i64[1]));
                                                            v124 = v489.m256i_i64[1].length;
                                                            if (v489.m256i_i32[6] >= v124) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v489.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v489.m256i_i64[1], v489.m256i_u32[6], 1, v490);
                                                            v489.m256i_i64[2] = v489.m256i_i64[1];
                                                            v489.m256i_i32[6] = 3;
                                                            v126 = (int)(v489.m256i_i64[1] >>> 32);
                                                            v126 = SBYTE4(v489.m256i_i64[1]);
                                                            v127 = v489.m256i_i64[1].length;
                                                            if (v489.m256i_i32[6] >= v127) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v489.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v489.m256i_i64[1], v489.m256i_u32[6], 1, v126);
                                                            v489.m256i_i64[2] = v489.m256i_i64[1];
                                                            v489.m256i_i32[6] = 4;
                                                            v129 = v489.m256i_i64[1] >> 24;
                                                            v129 = SBYTE3(v489.m256i_i64[1]);
                                                            v130 = v489.m256i_i64[1].length;
                                                            if (v489.m256i_i32[6] >= v130) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v489.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v489.m256i_i64[1], v489.m256i_u32[6], 1, v129);
                                                            v489.m256i_i64[2] = v489.m256i_i64[1];
                                                            v489.m256i_i32[6] = 5;
                                                            v132 = v489.m256i_i64[1] >> 16;
                                                            v132 = SBYTE2(v489.m256i_i64[1]);
                                                            v133 = v489.m256i_i64[1].length;
                                                            if (v489.m256i_i32[6] >= v133) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v489.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v489.m256i_i64[1], v489.m256i_u32[6], 1, v132);
                                                            v489.m256i_i64[2] = v489.m256i_i64[1];
                                                            v489.m256i_i32[6] = 6;
                                                            v135 = v489.m256i_i64[1] >> 8;
                                                            v135 = SBYTE1(v489.m256i_i64[1]);
                                                            v136 = v489.m256i_i64[1].length;
                                                            if (v489.m256i_i32[6] >= v136) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v489.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v489.m256i_i64[1], v489.m256i_u32[6], 1, v135);
                                                            v489.m256i_i64[2] = v489.m256i_i64[1];
                                                            v489.m256i_i32[6] = 7;
                                                            v490 = (int)(((int)(v489.m256i_i64[1] >>> 32)) >>> 32);
                                                            v490 = (byte)v489.m256i_i64[1];
                                                            v138 = v489.m256i_i64[1].length;
                                                            if ((v489.m256i_i32[6] >= v138) || (v489.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v489.m256i_i64[1], v489.m256i_u32[6], 1, v490);
                                                            v489.m256i_i64[1] = v487;
                                                            v489.m256i_i64[2] = v489.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v489.m256i_i64[1] == 0) {
                                                                // goto LABEL_455;
                                                            }
                                                            v489.m256i_i64[1] = v489.m256i_i64[1].doFinal(v489.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v489.m256i_i32[4] = 0;
                                                            if (v489.m256i_i64[1] == 0) {
                                                                // goto LABEL_455;
                                                            }
                                                            v142 = v489.m256i_i64[1].length;
                                                            if (v489.m256i_i32[4] >= v142) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v489.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v143 = GetPrimitiveArrayCritical(v489.m256i_i64[1], 0);
                                                            v489.m256i_i32[2] = *(v143 + v489.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v489.m256i_i64[1], v143, 2);
                                                            v489.m256i_i64[1] = ((long)v489.m256i_u32[2]) << 56;
                                                            v489.m256i_i64[2] = v489.m256i_i64[1];
                                                            v489.m256i_i32[6] = 1;
                                                            v144 = v489.m256i_i64[1].length;
                                                            if (v489.m256i_i32[6] >= v144) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v489.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v145 = GetPrimitiveArrayCritical(v489.m256i_i64[1], 0);
                                                            v489.m256i_i32[4] = *(v145 + v489.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v489.m256i_i64[1], v145, 2);
                                                            v489.m256i_i64[3] = 2;
                                                            v489.m256i_i64[1] = ((long)v489.m256i_u8[16]) << 48;
                                                            v489.m256i_i64[2] = v489.m256i_i64[1];
                                                            v146 = v489.m256i_i64[1].length;
                                                            if (v489.m256i_i32[6] >= v146) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v489.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v147 = GetPrimitiveArrayCritical(v489.m256i_i64[1], 0);
                                                            v489.m256i_i32[4] = *(v147 + v489.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v489.m256i_i64[1], v147, 2);
                                                            v489.m256i_i64[3] = 3;
                                                            v489.m256i_i64[1] = ((long)v489.m256i_u8[16]) << 40;
                                                            v489.m256i_i64[2] = v489.m256i_i64[1];
                                                            v148 = v489.m256i_i64[1].length;
                                                            if (v489.m256i_i32[6] >= v148) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v489.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v149 = GetPrimitiveArrayCritical(v489.m256i_i64[1], 0);
                                                            v489.m256i_i32[4] = *(v149 + v489.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v489.m256i_i64[1], v149, 2);
                                                            v489.m256i_i64[3] = 4;
                                                            v489.m256i_i64[1] = ((long)v489.m256i_u8[16]) << 32;
                                                            v489.m256i_i64[2] = v489.m256i_i64[1];
                                                            v150 = v489.m256i_i64[1].length;
                                                            if (v489.m256i_i32[6] >= v150) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v489.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v151 = GetPrimitiveArrayCritical(v489.m256i_i64[1], 0);
                                                            v489.m256i_i32[4] = *(v151 + v489.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v489.m256i_i64[1], v151, 2);
                                                            v489.m256i_i64[3] = 5;
                                                            v489.m256i_i64[1] = (int)(v489.m256i_i32[4] << 24);
                                                            v489.m256i_i64[2] = v489.m256i_i64[1];
                                                            v152 = v489.m256i_i64[1].length;
                                                            if (v489.m256i_i32[6] >= v152) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v489.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v153 = GetPrimitiveArrayCritical(v489.m256i_i64[1], 0);
                                                            v489.m256i_i32[4] = *(v153 + v489.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v489.m256i_i64[1], v153, 2);
                                                            v489.m256i_i64[3] = 6;
                                                            v489.m256i_i64[1] = v489.m256i_u8[16] << 16;
                                                            v489.m256i_i64[2] = v489.m256i_i64[1];
                                                            v154 = v489.m256i_i64[1].length;
                                                            if (v489.m256i_i32[6] >= v154) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v489.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v155 = GetPrimitiveArrayCritical(v489.m256i_i64[1], 0);
                                                            v489.m256i_i32[4] = *(v155 + v489.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v489.m256i_i64[1], v155, 2);
                                                            v489.m256i_i64[3] = 7;
                                                            v489.m256i_i64[1] = (int)(v489.m256i_i16[8] << 8);
                                                            v489.m256i_i64[2] = v489.m256i_i64[1];
                                                            v156 = v489.m256i_i64[1].length;
                                                            if ((v489.m256i_i32[6] >= v156) || (v489.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v157 = GetPrimitiveArrayCritical(v489.m256i_i64[1], 0);
                                                            v489.m256i_i32[4] = *(v157 + v489.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v489.m256i_i64[1], v157, 2);
                                                            v489.m256i_i64[3] = 255;
                                                            v489.m256i_i64[1] = v489.m256i_u8[16];
                                                            *(v489.m256i_u64[1]) = *v489.m256i_i8;
                                                            v489.m256i_i64[0] = v489.m256i_i64[2];
                                                            if (v54 >= 0xFF) {
                                                            } else {
                                                                v158 = v54 + 1;
                                                            }
                                                            if (v489.m256i_i32[2] != 0) {
                                                                if (v69 == 0) {
                                                                    // goto LABEL_455;
                                                                }
                                                                if ((((int)v488) >= v69.length) || (((int)v488) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v69, (int)v488, 1, v489.m256i_i64[0]);
                                                                v487 = 8;
                                                                v488 = v507;
                                                                if (8 < ((int)v507)) {
                                                                    if (v158 == 255) {
                                                                    } else {
                                                                        v198 = v158 + 1;
                                                                    }
                                                                    v488 = 8;
                                                                    v200 = 8 + 8;
                                                                    v489.m256i_i32[0] = 8 + 8;
                                                                    // goto LABEL_96;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(55132, v511))) != 0) {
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
                                                                    v511 = v170.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v172 = NewGlobalRef(v511);
                                                                    v165 = sub_46EF4360ED20(env, 55132, v172);
                                                                }
                                                                v487 = sub_46EF4360F510(env, v165);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v487 == 0) {
                                                                    // goto LABEL_455;
                                                                }
                                                                if ((((int)v165) >= v487.length) || (((int)v165) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v69, (int)v165, 1, v489.m256i_i64[0]);
                                                                v487 = 8;
                                                                v488 = v507;
                                                                if (8 >= ((int)v507)) {
                                                                    di.b = v69;
                                                                    v209 = new ConcurrentHashMap();
                                                                    if (v209 != 0) {
                                                                        if (v209 == 0) {
                                                                            // goto LABEL_455;
                                                                        }
                                                                        super.<init>();
                                                                        di.c = v209;
                                                                        v487 = 30759;
                                                                        v489.m256i_i64[0] = 0x6B2107FC65D8490A;
                                                                        v488 = di.a ^ 0x6B215EE1ECF4F44B;
                                                                        if (((int)(NativeSupport.raw(55135, v493))) == 0) {
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (lookup == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v215 = Object.lookup();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            // goto LABEL_4;
                                                                            if (Class.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v217 = new Class[3];
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v217[0] = MethodHandles.Lookup.class;
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v217[1] = String.class;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v217[2] = MethodType.class;
                                                                            if (MethodType.methodType == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v224 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.findStatic == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v215.findStatic();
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
                                                                            v233 = new Class[2];
                                                                            v233[0] = Integer.TYPE;
                                                                            if (Long.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Long.TYPE == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v233[1] = Long.TYPE;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v240 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v242 = new Object[3];
                                                                            v242[0] = v215;
                                                                            v242[1] = "g";
                                                                            v242[2] = v240;
                                                                            if (InternalUtil.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v493 = InternalUtil.invokeMethodHandle();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v493 = InternalUtil.spreadOf();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v248 = NewGlobalRef(v493);
                                                                            v493 = sub_46EF4360ED20(env, 55135, v248);
                                                                        }
                                                                        v250 = new Object[2];
                                                                        v254 = Integer.valueOf();
                                                                        v250[0] = v254;
                                                                        v258 = Long.valueOf();
                                                                        v250[1] = v258;
                                                                        v262 = InternalUtil.invokeSpread();
                                                                        v487 = v262.intValue();
                                                                        di.V = (int)v487;
                                                                        v487 = 1587;
                                                                        v489.m256i_i64[0] = 0x3768D551D35BB718;
                                                                        v488 = di.a ^ 0x37688C4C5A770A59;
                                                                        if (((int)(NativeSupport.raw(55137, v493))) == 0) {
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (lookup == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v268 = Object.lookup();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            // goto LABEL_4;
                                                                            if (Class.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v270 = new Class[3];
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v270[0] = MethodHandles.Lookup.class;
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v270[1] = String.class;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v270[2] = MethodType.class;
                                                                            if (MethodType.methodType == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v277 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.findStatic == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v268.findStatic();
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
                                                                            v286 = new Class[2];
                                                                            v286[0] = Integer.TYPE;
                                                                            if (Long.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Long.TYPE == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v286[1] = Long.TYPE;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v293 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v295 = new Object[3];
                                                                            v295[0] = v268;
                                                                            v295[1] = "g";
                                                                            v295[2] = v293;
                                                                            if (InternalUtil.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v493 = InternalUtil.invokeMethodHandle();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v493 = InternalUtil.spreadOf();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v301 = NewGlobalRef(v493);
                                                                            v493 = sub_46EF4360ED20(env, 55137, v301);
                                                                        }
                                                                        v303 = new Object[2];
                                                                        v307 = Integer.valueOf();
                                                                        v303[0] = v307;
                                                                        v311 = Long.valueOf();
                                                                        v303[1] = v311;
                                                                        v315 = InternalUtil.invokeSpread();
                                                                        v487 = v315.intValue();
                                                                        di.y = (int)v487;
                                                                        v487 = 24151;
                                                                        v489.m256i_i64[0] = 0x64088D13AFFEF64;
                                                                        v488 = di.a ^ 0x640D1CCB3D35225;
                                                                        if (((int)(NativeSupport.raw(55139, v493))) == 0) {
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (lookup == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v321 = Object.lookup();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            // goto LABEL_4;
                                                                            if (Class.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v323 = new Class[3];
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v323[0] = MethodHandles.Lookup.class;
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v323[1] = String.class;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v323[2] = MethodType.class;
                                                                            if (MethodType.methodType == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v330 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.findStatic == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v321.findStatic();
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
                                                                            v339 = new Class[2];
                                                                            v339[0] = Integer.TYPE;
                                                                            if (Long.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Long.TYPE == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v339[1] = Long.TYPE;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v346 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v348 = new Object[3];
                                                                            v348[0] = v321;
                                                                            v348[1] = "g";
                                                                            v348[2] = v346;
                                                                            if (InternalUtil.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v493 = InternalUtil.invokeMethodHandle();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v493 = InternalUtil.spreadOf();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v354 = NewGlobalRef(v493);
                                                                            v493 = sub_46EF4360ED20(env, 55139, v354);
                                                                        }
                                                                        v356 = new Object[2];
                                                                        v360 = Integer.valueOf();
                                                                        v356[0] = v360;
                                                                        v364 = Long.valueOf();
                                                                        v356[1] = v364;
                                                                        v368 = InternalUtil.invokeSpread();
                                                                        v487 = v368.intValue();
                                                                        di.i = (int)v487;
                                                                        v487 = 10677;
                                                                        v489.m256i_i64[0] = 0x22EFCB17C0979883;
                                                                        v373 = di.a ^ 0x22EF920A49BB25C2;
                                                                        v488 = di.a ^ 0x22EF920A49BB25C2;
                                                                        if (((int)(NativeSupport.raw(55141, v493))) == 0) {
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (lookup == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v375 = Object.lookup();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            // goto LABEL_4;
                                                                            if (Class.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v377 = new Class[3];
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v377[0] = MethodHandles.Lookup.class;
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v377[1] = String.class;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v377[2] = MethodType.class;
                                                                            if (MethodType.methodType == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v384 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.findStatic == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v375.findStatic();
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
                                                                            v393 = new Class[2];
                                                                            v393[0] = Integer.TYPE;
                                                                            if (Long.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Long.TYPE == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v393[1] = Long.TYPE;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v400 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v402 = new Object[3];
                                                                            v402[0] = v375;
                                                                            v402[1] = "g";
                                                                            v402[2] = v400;
                                                                            if (InternalUtil.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v493 = InternalUtil.invokeMethodHandle();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v493 = InternalUtil.spreadOf();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v408 = NewGlobalRef(v493);
                                                                            v493 = sub_46EF4360ED20(env, 55141, v408);
                                                                        }
                                                                        v410 = new Object[2];
                                                                        v414 = Integer.valueOf();
                                                                        v410[0] = v414;
                                                                        v418 = Long.valueOf();
                                                                        v410[1] = v418;
                                                                        v422 = InternalUtil.invokeSpread();
                                                                        v487 = v422.intValue();
                                                                        di.F = (int)v487;
                                                                        v487 = 10677;
                                                                        v489.m256i_i64[0] = 0x22EFCB17C0979883;
                                                                        if (((int)(NativeSupport.raw(55142, v493))) == 0) {
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (lookup == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v428 = Object.lookup();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            // goto LABEL_4;
                                                                            if (Class.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v430 = new Class[3];
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v430[0] = MethodHandles.Lookup.class;
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v430[1] = String.class;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v430[2] = MethodType.class;
                                                                            if (MethodType.methodType == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v437 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.findStatic == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v428.findStatic();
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
                                                                            v446 = new Class[2];
                                                                            v446[0] = Integer.TYPE;
                                                                            if (Long.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Long.TYPE == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v446[1] = Long.TYPE;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v453 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v455 = new Object[3];
                                                                            v455[0] = v428;
                                                                            v455[1] = "g";
                                                                            v455[2] = v453;
                                                                            if (InternalUtil.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v493 = InternalUtil.invokeMethodHandle();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v493 = InternalUtil.spreadOf();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v461 = NewGlobalRef(v493);
                                                                            v493 = sub_46EF4360ED20(env, 55142, v461);
                                                                        }
                                                                        v463 = new Object[2];
                                                                        v467 = Integer.valueOf();
                                                                        v463[0] = v467;
                                                                        v471 = Long.valueOf();
                                                                        v463[1] = v471;
                                                                        v475 = InternalUtil.invokeSpread();
                                                                        v487 = v475.intValue();
                                                                        di.t = (int)v487;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v158 == 255) {
                                                                    // goto LABEL_187;
                                                                }
                                                                ++v158;
                                                            }
                                                            // label LABEL_187:
                                                            v488 = 8;
                                                            v115 = 8 + 8;
                                                            v489.m256i_i32[0] = v115;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v165 == 0) {
                                                                // goto LABEL_455;
                                                            }
                                                            v487 = v165.substring(v488);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(55133, v510))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v176 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v510 = v176.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v178 = NewGlobalRef(v510);
                                                                v175 = sub_46EF4360ED20(env, 55133, v178);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v487 == 0) {
                                                                // goto LABEL_455;
                                                            }
                                                            v487 = v487.getBytes(v175);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v488 = v107;
                                                            v489.m256i_i64[0] = v487;
                                                            v489.m256i_i32[2] = 0;
                                                            if (v487 == 0) {
                                                                // goto LABEL_455;
                                                            }
                                                            if (v489.m256i_i32[2] >= v487.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v489.m256i_i32[2] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v181 = GetPrimitiveArrayCritical(v487, 0);
                                                            v489.m256i_i32[0] = *(v181 + v489.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v487, v181, 2);
                                                            v489.m256i_i64[0] = ((long)v489.m256i_u32[0]) << 56;
                                                            v489.m256i_i64[1] = v487;
                                                            v489.m256i_i32[4] = 1;
                                                            if (v489.m256i_i32[4] >= v487.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v489.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v183 = GetPrimitiveArrayCritical(v487, 0);
                                                            v489.m256i_i32[2] = *(v183 + v489.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v487, v183, 2);
                                                            v489.m256i_i64[2] = 2;
                                                            v489.m256i_i64[0] = ((long)v489.m256i_u8[8]) << 48;
                                                            v489.m256i_i64[1] = v487;
                                                            if (v489.m256i_i32[4] >= v487.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v489.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v185 = GetPrimitiveArrayCritical(v487, 0);
                                                            v489.m256i_i32[2] = *(v185 + v489.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v487, v185, 2);
                                                            v489.m256i_i64[2] = 3;
                                                            v489.m256i_i64[0] = ((long)v489.m256i_u8[8]) << 40;
                                                            v489.m256i_i64[1] = v487;
                                                            if (v489.m256i_i32[4] >= v487.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v489.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v187 = GetPrimitiveArrayCritical(v487, 0);
                                                            v489.m256i_i32[2] = *(v187 + v489.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v487, v187, 2);
                                                            v489.m256i_i64[2] = 4;
                                                            v489.m256i_i64[0] = ((long)v489.m256i_u8[8]) << 32;
                                                            v489.m256i_i64[1] = v487;
                                                            if (v489.m256i_i32[4] >= v487.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v489.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v189 = GetPrimitiveArrayCritical(v487, 0);
                                                            v489.m256i_i32[2] = *(v189 + v489.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v487, v189, 2);
                                                            v489.m256i_i64[2] = 5;
                                                            v489.m256i_i64[0] = (int)(v489.m256i_i32[2] << 24);
                                                            v489.m256i_i64[1] = v487;
                                                            if (v489.m256i_i32[4] >= v487.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v489.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v191 = GetPrimitiveArrayCritical(v487, 0);
                                                            v489.m256i_i32[2] = *(v191 + v489.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v487, v191, 2);
                                                            v489.m256i_i64[2] = 6;
                                                            v489.m256i_i64[0] = v489.m256i_u8[8] << 16;
                                                            v489.m256i_i64[1] = v487;
                                                            if (v489.m256i_i32[4] >= v487.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v489.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v193 = GetPrimitiveArrayCritical(v487, 0);
                                                            v489.m256i_i32[2] = *(v193 + v489.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v487, v193, 2);
                                                            v489.m256i_i64[2] = 7;
                                                            v489.m256i_i64[0] = (int)(v489.m256i_i16[4] << 8);
                                                            v489.m256i_i64[1] = v487;
                                                            if ((v489.m256i_i32[4] >= v487.length) || (v489.m256i_i32[4] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v195 = GetPrimitiveArrayCritical(v487, 0);
                                                            v489.m256i_i32[2] = *(v195 + v489.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v487, v195, 2);
                                                            *v489.m256i_i8 = v489.m256i_u8[8] | ((int)v489.m256i_u64[0]);
                                                            *(v489.m256i_u64[1]) = *v489.m256i_i8;
                                                            v489.m256i_i64[0] = v489.m256i_i64[2];
                                                            v489.m256i_i32[2] = 8;
                                                            v489.m256i_i64[1] = new byte[8];
                                                            v107 = v107 + 1;
                                                            if (v489.m256i_i64[1] == 0) {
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
            // goto LABEL_455;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
