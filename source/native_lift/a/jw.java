package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/jw
public class jw extends Enum {

    public static jw d; // La/jw;
    public static jw v; // La/jw;
    public static jw M; // La/jw;
    public static jw S; // La/jw;
    public static jw H; // La/jw;
    public static jw y; // La/jw;
    private static int x; // I
    private static int B; // I
    private double V; // D
    private boolean q; // Z
    private String Y; // Ljava/lang/String;
    private static jw[] G; // [La/jw;
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    // native EA: 0x46ef3b84ba40  (()[La/jw;)
    // lift confidence: medium
    public static jw[] values() {
            long v7;

        if (jw.G == 0) {
            // label LABEL_12:
            return null;
        }
        v7 = jw.G.clone();
        // goto LABEL_12;
    }

    // native EA: 0x46ef3b84bc00  ((Ljava/lang/String;)La/jw;)
    // lift confidence: high
    public static jw valueOf(String arg0) {
        if ((jw.class != 0) && ((Enum.valueOf(jw.class, arg0) instanceof jw) == 0)) {
        }
            return null;
    }

    public jw(String arg0, int arg1, double arg2, boolean arg3, String arg4) {
        // non-native constructor; body in original jar
    }

    public double H() {
        // non-native method; body present in original jar bytecode
        return 0.0;
    }

    // native EA: 0x46ef3b84bd50  (()Ljava/lang/String;)
    // lift confidence: high
    public String z() {
            return self.Y;
    }

    public boolean e() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef3b84be50  ((La/i9;)Z)
    // lift confidence: low
    public static boolean h(i9 arg0) {
        // assembly fallback; JNI calls observed: CallStaticBooleanMethodA x1, ExceptionCheck x302, ExceptionClear x42, ExceptionOccurred x132, GetStaticLongField x1, GetStaticObjectField x68, IsInstanceOf x46, NewGlobalRef x30, NewObjectArray x120, NewStringUTF x60, SetObjectArrayElement x358, Throw x15, ThrowNew x15
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef3b85e1d0  ((La/dw;IIILa/i9;)La/NK;)
    // lift confidence: low
    public static NK J(dw arg0, int arg1, int arg2, int arg3, i9 arg4) {
        // assembly fallback; JNI calls observed: AllocObject x4, CallNonvirtualVoidMethodA x4, CallStaticBooleanMethodA x1, CallStaticObjectMethodA x3, ExceptionCheck x368, ExceptionClear x47, ExceptionOccurred x122, GetStaticLongField x1, GetStaticObjectField x89, IsInstanceOf x53, NewGlobalRef x36, NewObjectArray x144, NewStringUTF x72, SetObjectArrayElement x424, Throw x8, ThrowNew x12
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3b874280  ((La/dw;IIILa/i9;)La/NK;)
    // lift confidence: low
    private static NK M(dw arg0, int arg1, int arg2, int arg3, i9 arg4) {
            long v14;
            long v16;
            long v21;
            long v22;
            long v26;
            boolean v28;
            long v30;
            long v31;
            long v37;
            long v38;
            long v42;
            long v44;
            long v50;
            long v51;
            long v55;
            long v59;
            long v60;
            long v64;
            long v72;
            long v74;
            long v81;
            long v89;
            long v95;
            long v98;
            long v100;
            long v106;
            long v108;
            long v109;
            long v115;
            long v116;
            long v118;
            long v120;
            long v122;
            long v123;
            long v129;
            long v130;
            long v134;
            byte v136;
            long v140;
            long v144;
            long v148;
            long v152;
            long v155;
            long v156;
            long v160;
            long v168;
            long v169;
            long v170;
            long v172;
            long v174;
            long v175;
            long v177;
            long v180;
            long v183;
            long v184;
            long v191;
            long v193;
            long v197;
            long v201;
            long v203;
            long v206;
            long v208;
            long v214;
            long v216;
            long v217;
            long v224;
            long v228;
            long v231;
            long v235;
            long v238;
            long v241;
            long v243;
            long v249;
            long v251;
            long v253;
            long v256;
            long v260;
            long v268;
            long v275;
            long v278;
            long v280;
            long v286;
            long v287;
            long v289;
            long v291;
            long v297;
            long v302;
            long v305;
            long v311;
            long v315;
            long v317;
            long v323;
            long v324;
            long v325;
            long v339;
            long v343;
            long v344;
            long v350;
            long v351;
            long v355;
            long v357;
            long v358;
            long v360;
            long v362;
            long v365;
            long v369;
            long v371;
            long v377;
            long v378;
            long v383;
            long v385;
            long v388;
            long v389;
            long v390;
            long v392;
            long v395;
            long v400;
            long v401;
            long v405;
            long v409;
            long v411;
            long v418;
            long v423;
            long v432;
            long v434;
            long v440;
            long v441;
            long v443;
            long v449;
            long v451;
            long v454;
            long v456;
            long v463;
            long v472;
            long v477;
            long v479;
            long v481;
            long v487;
            long v491;
            long v496;
            long v497;
            long v501;
            long v503;
            long v505;
            long v512;
            long v517;
            long v526;
            long v528;
            long v534;
            long v536;
            long v538;
            long v545;
            long v550;
            long v567;
            long v569;
            long v575;
            long v577;
            long v582;
            long v584;
            long v585;
            long v590;
            long v591;
            long v595;
            long v597;
            long v600;
            long v601;
            long v602;
            long v604;
            long v613;
            long v614;
            long v615;
            long v616;
            long v617;
            long v621;
            long v622;

        v14 = jw.a ^ 0x25BF8E5B4E40;
        if (((int)(NativeSupport.raw(32716, v613))) == 0) {
            v72 = Object.lookup();
            return null;
            v74 = new Class[3];
            v74[0] = MethodHandles.Lookup.class;
            v74[1] = String.class;
            v74[2] = MethodType.class;
            v81 = MethodType.methodType();
            v72.findStatic();
            v89 = new Class[2];
            v95 = GetStaticObjectField(Long.class);
            v89[0] = v95;
            v89[1] = Long.TYPE;
            v98 = MethodType.methodType();
            v100 = new Object[3];
            v100[0] = v72;
            v100[1] = "\u00a2";
            v100[2] = v98;
            v613 = InternalUtil.invokeMethodHandle();
            v613 = InternalUtil.spreadOf();
            v106 = NewGlobalRef(v613);
            v613 = sub_46EF4360ED20(a1, 32716, v106);
        }
        v16 = new Object[2];
        v21 = Long.valueOf();
        v16[0] = v21;
        v22 = Long.valueOf();
        v16[1] = v22;
        v26 = InternalUtil.invokeSpread();
        v614 = (int)(v26.booleanValue());
        v28 = ((int)v614) == 0;
        if (!v28) {
            // label LABEL_18:
            if (((int)(NativeSupport.raw(32723, v613))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_155;
                }
                if (lookup == 0) {
                    // goto LABEL_155;
                }
                v168 = Object.lookup();
                // goto LABEL_155;
                v183 = env;
                if (Class.class == 0) {
                    // goto LABEL_252;
                }
                v184 = NativeSupport.raw(a1, 3, Class.class, 0);
                v183 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_252;
                }
                NativeSupport.raw(a1, v184, 0, MethodHandles.Lookup.class);
                v183 = env;
                if (String.class == 0) {
                    // goto LABEL_252;
                }
                NativeSupport.raw(a1, v184, 1, String.class);
                v183 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_252;
                }
                NativeSupport.raw(a1, v184, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_155;
                }
                v191 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_155;
                }
                // goto LABEL_155;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_155;
                }
                v193 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_253;
                }
                v600 = NativeSupport.raw(a1, aBxes);
                v168.findStatic();
                // goto LABEL_155;
                v183 = env;
                if (Class.class == 0) {
                    // goto LABEL_252;
                }
                v197 = NativeSupport.raw(a1, 2, Class.class, 0, v600, v191, MethodHandles.Lookup.class);
                if (Long.class == 0) {
                    // goto LABEL_155;
                }
                v201 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_283;
                }
                v203 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v197[0] = v203;
                v197[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_155;
                }
                v206 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_155;
                }
                v183 = env;
                if (Object.class == 0) {
                    // goto LABEL_252;
                }
                v208 = NativeSupport.raw(a1, 3, Object.class, 0, v197);
                v208[0] = v168;
                v208[1] = "\u00a4";
                v208[2] = v206;
                if (InternalUtil.class == 0) {
                    // goto LABEL_155;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_155;
                }
                v613 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_155;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_155;
                }
                v613 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_155;
                }
                v214 = NewGlobalRef(v613);
                v613 = sub_46EF4360ED20(a1, 32723, v214);
            }
            v30 = env;
            if (Object.class == 0) {
                // goto LABEL_251;
            }
            v31 = NativeSupport.raw(a1, 2, Object.class, 0, v597);
            if (Long.class == 0) {
                // goto LABEL_447;
            }
            if (Long.class == 0) {
                // goto LABEL_447;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_447;
            }
            v37 = Long.valueOf();
            v31[0] = v37;
            if (NativeSupport.hasException()) {
                // goto LABEL_155;
            }
            v38 = Long.valueOf();
            v31[1] = v38;
            if (NativeSupport.hasException()) {
                // goto LABEL_155;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_447;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_447;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_447;
            }
            v42 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_155;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_155;
            }
            if (((int)(NativeSupport.raw(32724, v613))) != 0) {
                // goto LABEL_31;
            }
            if (Object.class == 0) {
                // goto LABEL_447;
            }
            if (lookup == 0) {
                // goto LABEL_447;
            }
            v251 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_155;
            }
            // goto LABEL_447;
            v30 = env;
            if (Class.class == 0) {
                // goto LABEL_251;
            }
            v253 = NativeSupport.raw(a1, 3, Class.class, 0);
            v30 = env;
            // label LABEL_251:
            v287 = NativeSupport.raw(a1);
            // goto LABEL_448;
            NativeSupport.raw(a1, v253, 2, v256);
            if (methodType == 0) {
                // goto LABEL_447;
            }
            v260 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_155;
            }
            // goto LABEL_447;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_155;
            }
            v193 = env;
            NativeSupport.raw(a1, aBxes);
            v251.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_155;
            }
            if (Boolean.class == 0) {
                // goto LABEL_155;
            }
            v201 = env;
            if (Boolean.TYPE == 0) {
                // label LABEL_283:
                v169 = NativeSupport.raw(a1);
                // label LABEL_156:
                v172 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v169, Pl.class)) != 0) {
                        // goto LABEL_450;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                // label LABEL_169:
                Throw(v169);
                return null;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v183 = env;
            v268 = NativeSupport.raw(a1, 4, Class.class, 0);
            v183 = env;
            NativeSupport.raw(a1, v268, 0, Object.class);
            v268[1] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_155;
            }
            v201 = env;
            v275 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v268[2] = v275;
            v268[3] = Long.TYPE;
            v278 = Object.methodType();
            v183 = env;
            v280 = NativeSupport.raw(a1, 3, Object.class, 0, v268, v260);
            v280[0] = v251;
            v280[1] = "A";
            v280[2] = v278;
            v613 = InternalUtil.invokeMethodHandle();
            v613 = InternalUtil.spreadOf();
            v286 = NewGlobalRef(v613);
            v613 = sub_46EF4360ED20(a1, 32724, v286);
            // label LABEL_31:
            v30 = env;
            v44 = NativeSupport.raw(a1, 4, Object.class, 0, v31);
            v44[0] = arg4;
            v44[1] = v42;
            if (Long.class == 0) {
                // goto LABEL_447;
            }
            if (Long.class == 0) {
                // goto LABEL_447;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_447;
            }
            v50 = Long.valueOf();
            v44[2] = v50;
            if (NativeSupport.hasException()) {
                // goto LABEL_447;
            }
            v51 = Long.valueOf();
            v44[3] = v51;
            if (NativeSupport.hasException()) {
                // goto LABEL_447;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_447;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_447;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_447;
            }
            v55 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_447;
            }
            if (Boolean.class == 0) {
                // goto LABEL_447;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_447;
            }
            v614 = (int)(v55.booleanValue());
            if (NativeSupport.hasException()) {
                // goto LABEL_447;
            }
            if (v614 == 0) {
                v325 = new NK();
                if (v325 == 0) {
                    return null;
                }
                if (v325 != 0) {
                    super.<init>(&jw.d);
                    return null;
                }
                // label LABEL_494:
                // goto LABEL_495;
            }
            v59 = env;
            if (NK.class == 0) {
                v287 = NativeSupport.raw(a1, 0);
                // goto LABEL_448;
            }
            v60 = NativeSupport.raw(a1, NK.class);
            if (v60 == 0) {
                // goto LABEL_447;
            }
            if (jw.class == 0) {
                // goto LABEL_447;
            }
            if (jw.class == 0) {
                // goto LABEL_447;
            }
            v64 = env;
            v616 = NativeSupport.raw(a1, jw.class, jw.d);
            if (NativeSupport.hasException()) {
                // goto LABEL_447;
            }
            if (ZJ.class == 0) {
                // goto LABEL_447;
            }
            if (ZJ.class == 0) {
                // goto LABEL_447;
            }
            v64 = env;
            v617 = NativeSupport.raw(a1, ZJ.class, ZJ.U);
            if (NativeSupport.hasException()) {
                // goto LABEL_447;
            }
            if (NK.class == 0) {
                // goto LABEL_447;
            }
            if (NK.class == 0) {
                // goto LABEL_447;
            }
            if (self. >= init>) {
                // goto LABEL_447;
            }
            if (v60 != 0) {
                super.<init>(v616);
                return null;
                // goto LABEL_447;
            }
            v64 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_447:
            v287 = NativeSupport.exceptionOccurred();
            // goto LABEL_448;
            v287 = NativeSupport.raw(a1);
            // label LABEL_448:
            v360 = env;
            if ((NativeSupport.raw(a1, v287, Pl.class)) != 0) {
                // label LABEL_450:
                if (((int)(NativeSupport.raw(32725, v613))) == 0) {
                    v503 = Object.lookup();
                    return null;
                    v505 = new Class[3];
                    v505[0] = MethodHandles.Lookup.class;
                    v505[1] = String.class;
                    v505[2] = MethodType.class;
                    v512 = MethodType.methodType();
                    return null;
                    v503.findStatic();
                    return null;
                    v517 = new Class[3];
                    v517[0] = Object.class;
                    v517[1] = Long.TYPE;
                    v517[2] = Long.TYPE;
                    v526 = MethodType.methodType();
                    v528 = new Object[3];
                    v528[0] = v503;
                    v528[1] = "\u00a2";
                    v528[2] = v526;
                    v613 = InternalUtil.invokeMethodHandle();
                    v613 = InternalUtil.spreadOf();
                    v534 = NewGlobalRef(v613);
                    v613 = sub_46EF4360ED20(a1, 32725, v534);
                }
                v491 = new Object[3];
                v491[0] = v287;
                v496 = Long.valueOf();
                v491[1] = v496;
                v497 = Long.valueOf();
                v491[2] = v497;
                v501 = InternalUtil.invokeSpread();
                if (v501 != 0) {
                    // label LABEL_461:
                    v451 = env;
                    // goto LABEL_464;
                }
                // goto LABEL_494;
            }
            // label LABEL_463:
            v451 = env;
            // goto LABEL_464;
            // label LABEL_462:
            NativeSupport.raw(a1);
            // goto LABEL_463;
            // goto LABEL_251;
            // goto LABEL_155;
            // goto LABEL_252;
            // label LABEL_155:
            v169 = NativeSupport.exceptionOccurred();
            // goto LABEL_156;
            // goto LABEL_283;
            // label LABEL_252:
            v169 = NativeSupport.raw(a1);
            // goto LABEL_156;
            // label LABEL_253:
            v169 = NativeSupport.raw(a1);
            // goto LABEL_156;
        }
        if (((int)(NativeSupport.raw(32717, v613))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_162;
            }
            if (lookup == 0) {
                // goto LABEL_162;
            }
            v174 = Object.lookup();
            // goto LABEL_162;
            v216 = env;
            if (Class.class == 0) {
                // goto LABEL_442;
            }
            v217 = NativeSupport.raw(a1, 3, Class.class, 0);
            v216 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_442;
            }
            NativeSupport.raw(a1, v217, 0, MethodHandles.Lookup.class);
            v216 = env;
            if (String.class == 0) {
                // goto LABEL_442;
            }
            NativeSupport.raw(a1, v217, 1, String.class);
            v216 = env;
            if (MethodType.class == 0) {
                // goto LABEL_442;
            }
            NativeSupport.raw(a1, v217, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_162;
            }
            v224 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            if (jw.class == 0) {
                // goto LABEL_162;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_162;
            }
            v228 = env;
            if (self.findStatic == 0) {
                // goto LABEL_443;
            }
            v601 = NativeSupport.raw(a1, aBxes);
            v621 = v174.findStatic();
            // goto LABEL_162;
            v216 = env;
            if (Class.class == 0) {
                // goto LABEL_442;
            }
            v231 = NativeSupport.raw(a1, 2, Class.class, 0, v601, v224, MethodHandles.Lookup.class, v613);
            if (Long.class == 0) {
                // goto LABEL_162;
            }
            v235 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_444;
            }
            v238 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v231[0] = v238;
            v231[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_162;
            }
            v241 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            v216 = env;
            if (Object.class == 0) {
                // goto LABEL_442;
            }
            v243 = NativeSupport.raw(a1, 3, Object.class, 0, v231);
            v243[0] = v174;
            v243[1] = "\u00a4";
            v243[2] = v241;
            if (InternalUtil.class == 0) {
                // goto LABEL_162;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_162;
            }
            v613 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_162;
            }
            v613 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            v249 = NewGlobalRef(v613);
            v613 = sub_46EF4360ED20(a1, 32717, v249);
        }
        v108 = env;
        if (Object.class == 0) {
            v170 = NativeSupport.raw(a1);
            v180 = env;
            if ((NativeSupport.raw(a1, v170, Pl.class)) == 0) {
                if ((v170 instanceof Pl) == 0) {
                    // goto LABEL_463;
                }
                // label LABEL_354:
                // goto LABEL_355;
            }
            // goto LABEL_302;
            // goto LABEL_323;
        }
        v109 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_299;
        }
        if (Long.class == 0) {
            // goto LABEL_299;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_299;
        }
        v115 = Long.valueOf();
        v109[0] = v115;
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        v116 = Long.valueOf();
        v109[1] = v116;
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        // label LABEL_299:
        v324 = NativeSupport.exceptionOccurred();
        // goto LABEL_300;
        v120 = v118.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        if (((int)(NativeSupport.raw(32718, v613))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_162;
            }
            if (lookup == 0) {
                // goto LABEL_162;
            }
            v289 = Object.lookup();
            // goto LABEL_162;
            v216 = env;
            if (Class.class == 0) {
                // goto LABEL_442;
            }
            v291 = NativeSupport.raw(a1, 3, Class.class, 0);
            v216 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_442;
            }
            NativeSupport.raw(a1, v291, 0, MethodHandles.Lookup.class);
            v216 = env;
            if (String.class == 0) {
                // goto LABEL_442;
            }
            NativeSupport.raw(a1, v291, 1, String.class);
            v216 = env;
            if (MethodType.class == 0) {
                // goto LABEL_442;
            }
            NativeSupport.raw(a1, v291, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_162;
            }
            v297 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            // goto LABEL_162;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_162;
            }
            v228 = env;
            if (self.findStatic == 0) {
                // goto LABEL_443;
            }
            v602 = NativeSupport.raw(a1, aBxes);
            v622 = v289.findStatic();
            // goto LABEL_162;
            v216 = env;
            if (Class.class == 0) {
                // goto LABEL_442;
            }
            v302 = NativeSupport.raw(a1, 4, Class.class, 0, v602, v297, MethodHandles.Lookup.class);
            v216 = env;
            if (Object.class == 0) {
                // goto LABEL_442;
            }
            NativeSupport.raw(a1, v302, 0, Object.class);
            v305 = env;
            NativeSupport.raw(a1, v302, 1, Object.class);
            if (Long.class == 0) {
                // goto LABEL_162;
            }
            v235 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_444;
            }
            v311 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v302[2] = v311;
            v302[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_162;
            }
            v315 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            v216 = env;
            if (Object.class == 0) {
                // goto LABEL_442;
            }
            v317 = NativeSupport.raw(a1, 3, Object.class, 0, v302);
            v317[0] = v289;
            v317[1] = "A";
            v317[2] = v315;
            if (InternalUtil.class == 0) {
                // goto LABEL_162;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_162;
            }
            v613 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_162;
            }
            v613 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            v323 = NewGlobalRef(v613);
            v613 = sub_46EF4360ED20(a1, 32718, v323);
        }
        v122 = env;
        if (Object.class == 0) {
            // goto LABEL_282;
        }
        v123 = NativeSupport.raw(a1, 4, Object.class, 0, v109);
        v123[0] = v170;
        v123[1] = v120;
        if (Long.class == 0) {
            // goto LABEL_299;
        }
        if (Long.class == 0) {
            // goto LABEL_299;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_299;
        }
        v129 = Long.valueOf();
        v123[2] = v129;
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        v130 = Long.valueOf();
        v123[3] = v130;
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_299;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_299;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_299;
        }
        v134 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        if (Integer.class == 0) {
            // goto LABEL_299;
        }
        v136 = v134 instanceof Integer;
        if (v136 != 0) {
            if (Integer.class == 0) {
                // goto LABEL_299;
            }
            if (self.intValue == 0) {
                // goto LABEL_299;
            }
            if (v134 != 0) {
                v614 = v134.intValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_162;
                }
                v615 = 15485;
                v616 = jw.a ^ 0x5F96ADA4E22111B;
                if (((int)(NativeSupport.raw(32719, v613))) != 0) {
                    // label LABEL_119:
                    v122 = env;
                    v140 = NativeSupport.raw(a1, 2, Object.class, 0);
                    v144 = Integer.valueOf();
                    v140[0] = v144;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_162;
                    }
                    v148 = Long.valueOf();
                    v140[1] = v148;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_162;
                    }
                    v152 = InternalUtil.invokeSpread();
                    v615 = v152.intValue();
                    if (((int)v614) <= ((int)v615)) {
                        v615 = arg1;
                        v616 = arg2 + 1;
                        v617 = arg3;
                        if (((int)(NativeSupport.raw(32722, v613))) == 0) {
                            v536 = Object.lookup();
                            return null;
                            v538 = new Class[3];
                            v538[0] = MethodHandles.Lookup.class;
                            v538[1] = String.class;
                            v538[2] = MethodType.class;
                            v545 = MethodType.methodType();
                            return null;
                            v536.findStatic();
                            return null;
                            v550 = new Class[6];
                            v550[0] = Object.class;
                            v550[1] = Integer.TYPE;
                            v550[2] = Integer.TYPE;
                            v550[3] = Integer.TYPE;
                            v550[4] = Long.TYPE;
                            v550[5] = Long.TYPE;
                            v567 = MethodType.methodType();
                            v569 = new Object[3];
                            v569[0] = v536;
                            v569[1] = "A";
                            v569[2] = v567;
                            v613 = InternalUtil.invokeMethodHandle();
                            v613 = InternalUtil.spreadOf();
                            v575 = NewGlobalRef(v613);
                            v613 = sub_46EF4360ED20(a1, 32722, v575);
                        }
                        v577 = new Object[6];
                        v577[0] = arg0;
                        v582 = Integer.valueOf();
                        v577[1] = v582;
                        v584 = Integer.valueOf();
                        v577[2] = v584;
                        v585 = Integer.valueOf();
                        v577[3] = v585;
                        v590 = Long.valueOf();
                        v577[4] = v590;
                        v591 = Long.valueOf();
                        v577[5] = v591;
                        v595 = InternalUtil.invokeSpread();
                        // goto LABEL_18;
                    }
                    v155 = env;
                    if (NK.class == 0) {
                        v358 = NativeSupport.raw(a1);
                        // goto LABEL_320;
                    }
                    v156 = NativeSupport.raw(a1, NK.class);
                    if (v156 != 0) {
                        v160 = env;
                        if (jw.d == 0) {
                            // goto LABEL_546;
                        }
                        v616 = NativeSupport.raw(a1, jw.class, jw.d);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_319;
                        }
                        if (ZJ.class == 0) {
                            // goto LABEL_319;
                        }
                        if (ZJ.class == 0) {
                            // goto LABEL_319;
                        }
                        v160 = env;
                        if (ZJ.f == 0) {
                            // goto LABEL_546;
                        }
                        v617 = NativeSupport.raw(a1, ZJ.class, ZJ.f);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_319;
                        }
                        if (NK.class == 0) {
                            // goto LABEL_319;
                        }
                        if (NK.class == 0) {
                            // goto LABEL_319;
                        }
                        if (self. >= init>) {
                            // goto LABEL_319;
                        }
                        if (v156 != 0) {
                            super.<init>(v616);
                            return null;
                            // goto LABEL_319;
                        }
                        v160 = env;
                        if (NullPointerException.class == 0) {
                            // label LABEL_546:
                            v358 = NativeSupport.raw(a1);
                            // goto LABEL_320;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // label LABEL_319:
                    v358 = NativeSupport.exceptionOccurred();
                    // label LABEL_320:
                    v360 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_462;
                    }
                    if ((NativeSupport.raw(a1, v358, Pl.class)) == 0) {
                        // goto LABEL_463;
                    }
                    // goto LABEL_326;
                    // goto LABEL_162;
                    // goto LABEL_299;
                    // label LABEL_162:
                    v175 = NativeSupport.exceptionOccurred();
                    // goto LABEL_163;
                    // goto LABEL_299;
                    // label LABEL_282:
                    v324 = NativeSupport.raw(a1);
                    // goto LABEL_300;
                }
                if (Object.class == 0) {
                    // goto LABEL_162;
                }
                if (lookup == 0) {
                    // goto LABEL_162;
                }
                v454 = Object.lookup();
                // goto LABEL_162;
                v216 = env;
                if (Class.class == 0) {
                    // goto LABEL_442;
                }
                v456 = NativeSupport.raw(a1, 3, Class.class, 0);
                v216 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_442;
                }
                NativeSupport.raw(a1, v456, 0, MethodHandles.Lookup.class);
                v216 = env;
                if (String.class == 0) {
                    // goto LABEL_442;
                }
                NativeSupport.raw(a1, v456, 1, String.class);
                v216 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_442;
                }
                NativeSupport.raw(a1, v456, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_162;
                }
                v463 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_162;
                }
                // goto LABEL_162;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_162;
                }
                v228 = env;
                NativeSupport.raw(a1, "a");
                v621 = v454.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_162;
                }
                if (Integer.class == 0) {
                    // goto LABEL_162;
                }
                v235 = env;
                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v216 = env;
                v472 = NativeSupport.raw(a1, 2, Class.class, 0);
                v472[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_162;
                }
                v235 = env;
                v477 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v472[1] = v477;
                if (MethodType.class == 0) {
                    // goto LABEL_162;
                }
                v479 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_162;
                }
                v216 = env;
                v481 = NativeSupport.raw(a1, 3, Object.class, 0, v472, v463);
                v481[0] = v454;
                v481[1] = "v";
                v481[2] = v479;
                if (InternalUtil.class == 0) {
                    // goto LABEL_162;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_162;
                }
                v613 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_162;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_162;
                }
                v613 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_162;
                }
                v487 = NewGlobalRef(v613);
                v613 = sub_46EF4360ED20(a1, 32719, v487);
                // goto LABEL_119;
                // goto LABEL_442;
                // goto LABEL_444;
                // label LABEL_442:
                v175 = NativeSupport.raw(a1);
                // goto LABEL_163;
                // label LABEL_444:
                v175 = NativeSupport.raw(a1);
                // label LABEL_163:
                v177 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_169;
                }
                if ((NativeSupport.raw(a1, v175, Pl.class)) == 0) {
                    if ((v175 instanceof Pl) == 0) {
                        // goto LABEL_169;
                    }
                    // goto LABEL_326;
                }
                // label LABEL_302:
                if (((int)(NativeSupport.raw(32720, v613))) != 0) {
                    // goto LABEL_303;
                }
                if (Object.class == 0) {
                    // goto LABEL_351;
                }
                if (lookup == 0) {
                    // goto LABEL_351;
                }
                v357 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_319;
                }
                // goto LABEL_351;
                v343 = env;
                if (Class.class == 0) {
                    // goto LABEL_347;
                }
                v362 = NativeSupport.raw(a1, 3, Class.class, 0);
                v343 = env;
                // label LABEL_347:
                v390 = NativeSupport.raw(a1);
                // label LABEL_352:
                v360 = env;
                if (Pl.class == 0) {
                    // goto LABEL_462;
                }
                if ((NativeSupport.raw(a1, v390, Pl.class)) == 0) {
                    // goto LABEL_463;
                }
                // goto LABEL_354;
                NativeSupport.raw(a1, v362, 2, v365);
                if (methodType == 0) {
                    // goto LABEL_351;
                }
                v369 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_319;
                }
                // label LABEL_351:
                v390 = NativeSupport.exceptionOccurred();
                // goto LABEL_352;
                v371 = env;
                if (self.findStatic == 0) {
                    v390 = NativeSupport.raw(a1);
                    // goto LABEL_352;
                }
                v604 = NativeSupport.raw(a1, aBxes);
                v357.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_319;
                }
                v377 = env;
                v378 = NativeSupport.raw(a1, 3, Class.class, 0, v604, v369, v365);
                v377 = env;
                NativeSupport.raw(a1, v378, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_398;
                }
                v383 = env;
                if (Long.TYPE == 0) {
                    v441 = NativeSupport.raw(a1);
                    // goto LABEL_408;
                }
                v385 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v378[1] = v385;
                v378[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // label LABEL_398:
                    v441 = NativeSupport.exceptionOccurred();
                    // goto LABEL_408;
                }
                v388 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // label LABEL_345:
                    v389 = NativeSupport.exceptionOccurred();
                    if ((v389 instanceof Pl) != 0) {
                        // goto LABEL_355;
                    }
                    // label LABEL_410:
                    v451 = env;
                    // label LABEL_464:
                    NativeSupport.raw(a1, v389);
                    return null;
                }
                v377 = env;
                v443 = NativeSupport.raw(a1, 3, Object.class, 0, v378);
                v443[0] = v357;
                v443[1] = "\u00a2";
                v443[2] = v388;
                v613 = InternalUtil.invokeMethodHandle();
                v613 = InternalUtil.spreadOf();
                v449 = NewGlobalRef(v613);
                v613 = sub_46EF4360ED20(a1, 32720, v449);
                // label LABEL_303:
                v343 = env;
                v344 = NativeSupport.raw(a1, 3, Object.class, 0);
                v344[0] = v389;
                v350 = Long.valueOf();
                v344[1] = v350;
                v351 = Long.valueOf();
                v344[2] = v351;
                v355 = InternalUtil.invokeSpread();
                if (v355 != 0) {
                    Throw();
                } else {
                    v392 = env;
                    if (NullPointerException.class == 0) {
                        v390 = NativeSupport.raw(a1);
                        // goto LABEL_352;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_351;
                // goto LABEL_347;
                // goto LABEL_345;
                v441 = NativeSupport.raw(a1);
                // label LABEL_408:
                if ((v441 instanceof Pl) != 0) {
                    // goto LABEL_355;
                }
                // goto LABEL_410;
                v170 = NativeSupport.exceptionOccurred();
                // label LABEL_324:
                // goto LABEL_463;
                // label LABEL_443:
                v175 = NativeSupport.raw(a1);
                // goto LABEL_163;
            }
        }
        v339 = env;
        if (ClassCastException.class == 0) {
            v324 = NativeSupport.raw(a1);
            // label LABEL_300:
            v180 = env;
            if ((NativeSupport.raw(a1, v324, Pl.class)) == 0) {
                if ((v324 instanceof Pl) == 0) {
                    // goto LABEL_463;
                }
                // label LABEL_326:
                // label LABEL_355:
                if (((int)(NativeSupport.raw(32721, v613))) == 0) {
                    v409 = Object.lookup();
                    return null;
                    v411 = new Class[3];
                    v411[0] = MethodHandles.Lookup.class;
                    v411[1] = String.class;
                    v411[2] = MethodType.class;
                    v418 = MethodType.methodType();
                    return null;
                    v409.findStatic();
                    return null;
                    v423 = new Class[3];
                    v423[0] = Object.class;
                    v423[1] = Long.TYPE;
                    v423[2] = Long.TYPE;
                    v432 = MethodType.methodType();
                    v434 = new Object[3];
                    v434[0] = v409;
                    v434[1] = "\u00a2";
                    v434[2] = v432;
                    v613 = InternalUtil.invokeMethodHandle();
                    v613 = InternalUtil.spreadOf();
                    v440 = NewGlobalRef(v613);
                    v613 = sub_46EF4360ED20(a1, 32721, v440);
                }
                v395 = new Object[3];
                v395[0] = v324;
                v400 = Long.valueOf();
                v395[1] = v400;
                v401 = Long.valueOf();
                v395[2] = v401;
                v405 = InternalUtil.invokeSpread();
                if (v405 != 0) {
                    // goto LABEL_461;
                }
                // label LABEL_495:
                return null;
            }
            // goto LABEL_302;
            // label LABEL_323:
            NativeSupport.raw(a1);
            // goto LABEL_324;
        }
        NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
        // goto LABEL_299;
    }

    // native EA: 0x46ef3b87acd0  ((La/dw;III)La/NK;)
    // lift confidence: low
    private static NK O(dw arg0, int arg1, int arg2, int arg3) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            long v27;
            long v32;
            long v34;
            long v35;
            long v40;
            long v41;
            long v45;
            boolean v47;
            long v49;
            long v50;
            long v56;
            long v57;
            long v61;
            long v63;
            long v69;
            long v70;
            long v74;
            long v76;
            long v78;
            byte v80;
            long v82;
            long v84;
            long v91;
            long v99;
            long v105;
            long v108;
            long v110;
            long v116;
            long v118;
            long v120;
            long v127;
            long v132;
            long v135;
            long v140;
            long v143;
            long v154;
            long v156;
            long v160;
            long v162;
            long v163;
            long v165;
            long v172;
            long v174;
            long v178;
            long v182;
            long v185;
            long v188;
            long v190;
            long v196;
            long v198;
            long v200;
            long v203;
            long v207;
            long v215;
            long v222;
            long v225;
            long v227;
            long v233;
            long v237;
            long v238;
            long v244;
            long v245;
            long v249;
            long v251;
            long v252;
            long v254;
            long v261;
            long v263;
            long v268;
            long v269;
            long v274;
            long v276;
            long v279;
            long v280;
            long v282;
            long v284;
            long v289;
            long v290;
            long v294;
            long v296;
            long v298;
            long v305;
            long v310;
            long v319;
            long v321;
            long v327;
            long v329;
            long v331;
            long v337;
            long v340;
            long v344;
            long v345;
            long v351;
            long v352;
            long v356;
            long v360;
            long v361;
            long v365;
            long v373;
            long v374;
            long v376;
            long v383;
            long v385;
            long v392;
            long v398;
            long v401;
            long v403;
            long v409;
            long v412;
            long v417;
            long v418;
            long v422;
            long v424;
            long v426;
            long v433;
            long v438;
            long v447;
            long v449;
            long v455;
            long v456;
            long v472;
            long v473;
            long v481;
            long v482;
            long v484;
            long v485;
            long v489;

        v12 = jw.a ^ 0x6FBF682724D6;
        if (((int)(NativeSupport.raw(32726, v481))) == 0) {
            v82 = Object.lookup();
            return null;
            v84 = new Class[3];
            v84[0] = MethodHandles.Lookup.class;
            v84[1] = String.class;
            v84[2] = MethodType.class;
            v91 = MethodType.methodType();
            v82.findStatic();
            v99 = new Class[2];
            v105 = GetStaticObjectField(Long.class);
            v99[0] = v105;
            v99[1] = Long.TYPE;
            v108 = MethodType.methodType();
            v110 = new Object[3];
            v110[0] = v82;
            v110[1] = "\u00a2";
            v110[2] = v108;
            v481 = InternalUtil.invokeMethodHandle();
            v481 = InternalUtil.spreadOf();
            v116 = NewGlobalRef(v481);
            v481 = sub_46EF4360ED20(a1, 32726, v116);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v482 = (int)(v24.booleanValue());
        v484 = arg1;
        v485 = arg2 - 1;
        if (((int)(NativeSupport.raw(32727, v481))) == 0) {
            v118 = Object.lookup();
            return null;
            v120 = new Class[3];
            v120[0] = MethodHandles.Lookup.class;
            v120[1] = String.class;
            v120[2] = MethodType.class;
            v127 = MethodType.methodType();
            return null;
            v118.findStatic();
            return null;
            v132 = new Class[6];
            v135 = env;
            NativeSupport.raw(a1, v132, 0, Object.class);
            v140 = env;
            v143 = NativeSupport.raw(a1, Integer.class);
            v132[1] = v143;
            v132[2] = Integer.TYPE;
            v132[3] = Integer.TYPE;
            v132[4] = Long.TYPE;
            v132[5] = Long.TYPE;
            v154 = MethodType.methodType();
            v156 = new Object[3];
            v156[0] = v118;
            v156[1] = "A";
            v156[2] = v154;
            v481 = InternalUtil.invokeMethodHandle();
            v481 = InternalUtil.spreadOf();
            v160 = NewGlobalRef(v481);
            v481 = sub_46EF4360ED20(a1, 32727, v160);
        }
        v27 = new Object[6];
        v27[0] = arg0;
        v32 = Integer.valueOf();
        v27[1] = v32;
        v34 = Integer.valueOf();
        v27[2] = v34;
        v35 = Integer.valueOf();
        v27[3] = v35;
        v40 = Long.valueOf();
        v27[4] = v40;
        v41 = Long.valueOf();
        v27[5] = v41;
        v45 = InternalUtil.invokeSpread();
        v47 = ((int)v482) == 0;
        if (v47) {
            // goto LABEL_284;
        }
        if (((int)(NativeSupport.raw(32728, v481))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_121;
            }
            if (lookup == 0) {
                // goto LABEL_121;
            }
            v162 = Object.lookup();
            // goto LABEL_121;
            v49 = env;
            if (Class.class == 0) {
                // goto LABEL_175;
            }
            v165 = NativeSupport.raw(a1, 3, Class.class, 0);
            v49 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_175;
            }
            NativeSupport.raw(a1, v165, 0, MethodHandles.Lookup.class);
            v49 = env;
            if (String.class == 0) {
                // goto LABEL_175;
            }
            NativeSupport.raw(a1, v165, 1, String.class);
            v49 = env;
            if (MethodType.class == 0) {
                // goto LABEL_175;
            }
            NativeSupport.raw(a1, v165, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_121;
            }
            v172 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_121;
            }
            // goto LABEL_121;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_121;
            }
            v174 = env;
            if (self.findStatic == 0) {
                // goto LABEL_263;
            }
            v472 = NativeSupport.raw(a1, aBxes);
            v489 = v162.findStatic();
            // goto LABEL_121;
            v49 = env;
            if (Class.class == 0) {
                // goto LABEL_175;
            }
            v178 = NativeSupport.raw(a1, 2, Class.class, 0, v472, v172, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_121;
            }
            v182 = env;
            if (Long.TYPE == 0) {
                // label LABEL_269:
                v163 = NativeSupport.raw(a1);
                // label LABEL_176:
                v78 = env;
                if ((NativeSupport.raw(a1, v163, Pl.class)) == 0) {
                    if ((v163 instanceof Pl) != 0) {
                        // label LABEL_223:
                        // label LABEL_224:
                        if (((int)(NativeSupport.raw(32731, v481))) == 0) {
                            v296 = Object.lookup();
                            return null;
                            v298 = new Class[3];
                            v298[0] = MethodHandles.Lookup.class;
                            v298[1] = String.class;
                            v298[2] = MethodType.class;
                            v305 = MethodType.methodType();
                            return null;
                            v296.findStatic();
                            return null;
                            v310 = new Class[3];
                            v310[0] = Object.class;
                            v310[1] = Long.TYPE;
                            v310[2] = Long.TYPE;
                            v319 = MethodType.methodType();
                            v321 = new Object[3];
                            v321[0] = v296;
                            v321[1] = "\u00a2";
                            v321[2] = v319;
                            v481 = InternalUtil.invokeMethodHandle();
                            v481 = InternalUtil.spreadOf();
                            v327 = NewGlobalRef(v481);
                            v481 = sub_46EF4360ED20(a1, 32731, v327);
                        }
                        v284 = new Object[3];
                        v284[0] = v163;
                        v289 = Long.valueOf();
                        v284[1] = v289;
                        v290 = Long.valueOf();
                        v284[2] = v290;
                        v294 = InternalUtil.invokeSpread();
                        // goto LABEL_358;
                    }
                    // label LABEL_361:
                    v340 = env;
                    // goto LABEL_362;
                }
                // label LABEL_178:
                if (((int)(NativeSupport.raw(32730, v481))) != 0) {
                    // goto LABEL_179;
                }
                if (Object.class == 0) {
                    // goto LABEL_199;
                }
                if (lookup == 0) {
                    // goto LABEL_199;
                }
                v251 = Object.lookup();
                // goto LABEL_199;
                v237 = env;
                if (Class.class == 0) {
                    // goto LABEL_219;
                }
                v254 = NativeSupport.raw(a1, 3, Class.class, 0);
                v237 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_219;
                }
                NativeSupport.raw(a1, v254, 0, MethodHandles.Lookup.class);
                v237 = env;
                if (String.class == 0) {
                    // goto LABEL_219;
                }
                NativeSupport.raw(a1, v254, 1, String.class);
                v237 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_219;
                }
                NativeSupport.raw(a1, v254, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_199;
                }
                v261 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_199;
                }
                // goto LABEL_199;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_199;
                }
                v263 = env;
                if (self.findStatic == 0) {
                    v252 = NativeSupport.raw(a1);
                    // goto LABEL_220;
                }
                v473 = NativeSupport.raw(a1, aBxes);
                v251.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_199;
                }
                v268 = env;
                v269 = NativeSupport.raw(a1, 3, Class.class, 0, v473, v261, MethodHandles.Lookup.class);
                v268 = env;
                NativeSupport.raw(a1, v269, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_218;
                }
                v274 = env;
                if (Long.TYPE == 0) {
                    v280 = NativeSupport.raw(a1);
                    // goto LABEL_279;
                }
                v276 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v269[1] = v276;
                v269[2] = Long.TYPE;
                // label LABEL_218:
                // label LABEL_279:
                if ((v280 instanceof Pl) == 0) {
                    v340 = env;
                    // label LABEL_362:
                    NativeSupport.raw(a1, v280);
                    return null;
                }
                // goto LABEL_224;
                v268 = env;
                v331 = NativeSupport.raw(a1, 3, Object.class, 0, v269);
                v331[0] = v251;
                v331[1] = "\u00a2";
                v331[2] = v279;
                v481 = InternalUtil.invokeMethodHandle();
                v481 = InternalUtil.spreadOf();
                v337 = NewGlobalRef(v481);
                v481 = sub_46EF4360ED20(a1, 32730, v337);
                // label LABEL_179:
                v237 = env;
                v238 = NativeSupport.raw(a1, 3, Object.class, 0);
                v238[0] = v280;
                if (Long.class == 0) {
                    // goto LABEL_199;
                }
                if (Long.class == 0) {
                    // goto LABEL_199;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_199;
                }
                v244 = Long.valueOf();
                v238[1] = v244;
                if (NativeSupport.hasException()) {
                    // goto LABEL_199;
                }
                v245 = Long.valueOf();
                v238[2] = v245;
                if (NativeSupport.hasException()) {
                    // goto LABEL_199;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_199;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_199;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_199;
                }
                v249 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_199;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_199;
                }
                if (v249 != 0) {
                    Throw();
                    // label LABEL_199:
                    v252 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v329 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_199;
                v252 = NativeSupport.raw(a1);
                // label LABEL_220:
                v282 = env;
                v80 = NativeSupport.raw(a1, v252, Pl.class);
                // label LABEL_222:
                if (v80 != 0) {
                    // goto LABEL_223;
                }
                // goto LABEL_361;
                // label LABEL_360:
                NativeSupport.raw(a1);
                // goto LABEL_361;
                // label LABEL_219:
                v252 = NativeSupport.raw(a1);
                // goto LABEL_220;
                // goto LABEL_218;
                v280 = NativeSupport.raw(a1);
                // goto LABEL_279;
                v76 = NativeSupport.exceptionOccurred();
                // label LABEL_193:
                // goto LABEL_361;
                // label LABEL_192:
                NativeSupport.raw(a1);
                // goto LABEL_193;
            }
            v185 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v178[0] = v185;
            v178[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_121;
            }
            v188 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_121;
            }
            v49 = env;
            if (Object.class == 0) {
                // goto LABEL_175;
            }
            v190 = NativeSupport.raw(a1, 3, Object.class, 0, v178);
            v190[0] = v162;
            v190[1] = "\u00a4";
            v190[2] = v188;
            if (InternalUtil.class == 0) {
                // goto LABEL_121;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_121;
            }
            v481 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_121;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_121;
            }
            v481 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_121;
            }
            v196 = NewGlobalRef(v481);
            v481 = sub_46EF4360ED20(a1, 32728, v196);
        }
        v49 = env;
        if (Object.class == 0) {
            // goto LABEL_175;
        }
        v50 = NativeSupport.raw(a1, 2, Object.class, 0, v27);
        if (Long.class == 0) {
            // goto LABEL_121;
        }
        if (Long.class == 0) {
            // goto LABEL_121;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_121;
        }
        v56 = Long.valueOf();
        v50[0] = v56;
        if (NativeSupport.hasException()) {
            // goto LABEL_121;
        }
        v57 = Long.valueOf();
        v50[1] = v57;
        if (NativeSupport.hasException()) {
            // goto LABEL_121;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_121;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_121;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_121;
        }
        v61 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_121;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_121;
        }
        if (((int)(NativeSupport.raw(32729, v481))) != 0) {
            // goto LABEL_46;
        }
        // label LABEL_121:
        v163 = NativeSupport.exceptionOccurred();
        // goto LABEL_176;
        v49 = env;
        if (Class.class == 0) {
            // goto LABEL_175;
        }
        v200 = NativeSupport.raw(a1, 3, Class.class, 0);
        v49 = env;
        // label LABEL_175:
        v163 = NativeSupport.raw(a1);
        // goto LABEL_176;
        NativeSupport.raw(a1, v200, 2, v203);
        if (methodType == 0) {
            // goto LABEL_121;
        }
        v207 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_121;
        }
        // goto LABEL_121;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_121;
        }
        v174 = env;
        NativeSupport.raw(a1, aBxes);
        v489 = v198.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_121;
        }
        if (Boolean.class == 0) {
            // goto LABEL_121;
        }
        v182 = env;
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v49 = env;
        if (Class.class == 0) {
            // goto LABEL_175;
        }
        v215 = NativeSupport.raw(a1, 4, Class.class, 0);
        v49 = env;
        if (Object.class == 0) {
            // goto LABEL_175;
        }
        NativeSupport.raw(a1, v215, 0, Object.class);
        v215[1] = Object.class;
        if (Long.class == 0) {
            // goto LABEL_121;
        }
        v182 = env;
        v222 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v215[2] = v222;
        v215[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_121;
        }
        v225 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_121;
        }
        v49 = env;
        v227 = NativeSupport.raw(a1, 3, Object.class, 0, v215, v207);
        v227[0] = v198;
        v227[1] = "A";
        v227[2] = v225;
        v481 = InternalUtil.invokeMethodHandle();
        v481 = InternalUtil.spreadOf();
        v233 = NewGlobalRef(v481);
        v481 = sub_46EF4360ED20(a1, 32729, v233);
        // label LABEL_46:
        v49 = env;
        v63 = NativeSupport.raw(a1, 4, Object.class, 0, v50);
        v63[0] = v249;
        v63[1] = v61;
        v69 = Long.valueOf();
        v63[2] = v69;
        v70 = Long.valueOf();
        v63[3] = v70;
        v74 = InternalUtil.invokeSpread();
        v76 = NativeSupport.exceptionOccurred();
        v78 = env;
        if ((NativeSupport.raw(a1, v76, Pl.class)) == 0) {
            v80 = v76 instanceof Pl;
            // goto LABEL_222;
        }
        // goto LABEL_178;
        // goto LABEL_192;
        if (((int)v249) != 0) {
            return null;
        }
        // label LABEL_284:
        if (((int)(NativeSupport.raw(32732, v481))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_318;
            }
            if (lookup == 0) {
                // goto LABEL_318;
            }
            v373 = Object.lookup();
            // goto LABEL_318;
            v344 = env;
            if (Class.class == 0) {
                // goto LABEL_345;
            }
            v376 = NativeSupport.raw(a1, 3, Class.class, 0);
            v344 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_345;
            }
            NativeSupport.raw(a1, v376, 0, MethodHandles.Lookup.class);
            v344 = env;
            if (String.class == 0) {
                // goto LABEL_345;
            }
            NativeSupport.raw(a1, v376, 1, String.class);
            v344 = env;
            if (MethodType.class == 0) {
                // goto LABEL_345;
            }
            NativeSupport.raw(a1, v376, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_318;
            }
            v383 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_318;
            }
            // goto LABEL_318;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_318;
            }
            v385 = env;
            if (self.findStatic == 0) {
                v374 = NativeSupport.raw(a1);
                // goto LABEL_346;
            }
            NativeSupport.raw(a1, aBxes);
            v373.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_318;
            }
            if (Boolean.class == 0) {
                // goto LABEL_318;
            }
            v365 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_409;
            }
            v489 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v344 = env;
            if (Class.class == 0) {
                // goto LABEL_345;
            }
            v392 = NativeSupport.raw(a1, 3, Class.class, 0);
            v344 = env;
            if (Object.class == 0) {
                // goto LABEL_345;
            }
            NativeSupport.raw(a1, v392, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_318:
                v374 = NativeSupport.exceptionOccurred();
                // goto LABEL_346;
            }
            v365 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_409;
            }
            v398 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v392[1] = v398;
            v392[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_318;
            }
            v401 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_318;
            }
            v344 = env;
            if (Object.class == 0) {
                // label LABEL_345:
                v374 = NativeSupport.raw(a1);
                // goto LABEL_346;
            }
            v403 = NativeSupport.raw(a1, 3, Object.class, 0, v392, v383);
            v403[0] = v373;
            v403[1] = "A";
            v403[2] = v401;
            if (InternalUtil.class == 0) {
                // goto LABEL_318;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_318;
            }
            v481 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_318;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_318;
            }
            v481 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_318;
            }
            v409 = NewGlobalRef(v481);
            v481 = sub_46EF4360ED20(a1, 32732, v409);
        }
        v344 = env;
        v345 = NativeSupport.raw(a1, 3, Object.class, 0);
        v345[0] = v45;
        if (Long.class == 0) {
            // goto LABEL_318;
        }
        if (Long.class == 0) {
            // goto LABEL_318;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_318;
        }
        v351 = Long.valueOf();
        v345[1] = v351;
        if (NativeSupport.hasException()) {
            // goto LABEL_318;
        }
        v352 = Long.valueOf();
        v345[2] = v352;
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
        v356 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_318;
        }
        if (Boolean.class == 0) {
            // goto LABEL_318;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_318;
        }
        v482 = (int)(v356.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_318;
        }
        if (v482 == 0) {
            v456 = new NK();
            if (v456 == 0) {
                return null;
            }
            if (v456 != 0) {
                super.<init>(&jw.S);
                return null;
            }
            // goto LABEL_404;
        }
        v360 = env;
        if (NK.class == 0) {
            v374 = NativeSupport.raw(a1, 0);
            // goto LABEL_346;
        }
        v361 = NativeSupport.raw(a1, NK.class);
        if (v361 == 0) {
            // goto LABEL_318;
        }
        if (jw.class == 0) {
            // goto LABEL_318;
        }
        if (jw.class == 0) {
            // goto LABEL_318;
        }
        v365 = env;
        v484 = NativeSupport.raw(a1, jw.class, jw.S);
        if (NativeSupport.hasException()) {
            // goto LABEL_318;
        }
        if (ZJ.class == 0) {
            // goto LABEL_318;
        }
        if (ZJ.class == 0) {
            // goto LABEL_318;
        }
        v365 = env;
        v485 = NativeSupport.raw(a1, ZJ.class, ZJ.U);
        if (NativeSupport.hasException()) {
            // goto LABEL_318;
        }
        if (NK.class == 0) {
            // goto LABEL_318;
        }
        if (NK.class == 0) {
            // goto LABEL_318;
        }
        if (self. >= init>) {
            // goto LABEL_318;
        }
        if (v361 != 0) {
            super.<init>(v484);
            return null;
            // goto LABEL_318;
        }
        v365 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_318;
        // label LABEL_409:
        v374 = NativeSupport.raw(a1);
        // label LABEL_346:
        v282 = env;
        if ((NativeSupport.raw(a1, v374, Pl.class)) != 0) {
            if (((int)(NativeSupport.raw(32733, v481))) == 0) {
                v424 = Object.lookup();
                return null;
                v426 = new Class[3];
                v426[0] = MethodHandles.Lookup.class;
                v426[1] = String.class;
                v426[2] = MethodType.class;
                v433 = MethodType.methodType();
                return null;
                v424.findStatic();
                return null;
                v438 = new Class[3];
                v438[0] = Object.class;
                v438[1] = Long.TYPE;
                v438[2] = Long.TYPE;
                v447 = MethodType.methodType();
                v449 = new Object[3];
                v449[0] = v424;
                v449[1] = "\u00a2";
                v449[2] = v447;
                v481 = InternalUtil.invokeMethodHandle();
                v481 = InternalUtil.spreadOf();
                v455 = NewGlobalRef(v481);
                v481 = sub_46EF4360ED20(a1, 32733, v455);
            }
            v412 = new Object[3];
            v412[0] = v374;
            v417 = Long.valueOf();
            v412[1] = v417;
            v418 = Long.valueOf();
            v412[2] = v418;
            v422 = InternalUtil.invokeSpread();
            // label LABEL_358:
            if (v422 != 0) {
                v340 = env;
                // goto LABEL_362;
            }
            // label LABEL_404:
            return null;
        }
        // goto LABEL_361;
        // goto LABEL_360;
        // goto LABEL_345;
        // goto LABEL_121;
        // goto LABEL_175;
        // goto LABEL_121;
        // goto LABEL_175;
        // goto LABEL_269;
        // label LABEL_263:
        v163 = NativeSupport.raw(a1);
        // goto LABEL_176;
    }

    // native EA: 0x46ef3b87fef0  ((La/dw;IIILa/i9;)La/NK;)
    // lift confidence: low
    private static NK g(dw arg0, int arg1, int arg2, int arg3, i9 arg4) {
            long v13;
            long v17;
            long v18;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            long v34;
            long v37;
            long v39;
            long v46;
            long v51;
            long v60;
            long v62;
            long v68;
            long v73;
            long v75;
            long v76;
            long v80;
            long v81;
            long v83;
            long v84;
            long v90;
            long v91;
            long v95;
            long v97;
            long v103;
            long v104;
            long v108;
            long v115;
            long v117;
            long v124;
            long v129;
            long v134;
            long v137;
            long v139;
            long v145;
            long v147;
            long v149;
            long v156;
            long v164;
            long v171;
            long v174;
            long v176;
            long v182;
            long v186;
            long v188;
            long v195;
            long v200;
            long v209;
            long v211;
            long v224;
            long v228;
            long v229;
            long v230;
            long v231;
            long v232;
            long v236;

        v13 = jw.a ^ 0x3AFA1ED5EE18;
        v230 = arg1 | 0x3AFA00000000;
        v231 = arg2;
        v232 = arg3;
        if (CJp.class == 0) {
            // goto LABEL_8;
        }
        if (CJp.class == 0) {
            // goto LABEL_8;
        }
        v17 = env;
        if (CJp.b == 0) {
            v18 = NativeSupport.raw(a1);
            // goto LABEL_9;
        }
        v229 = NativeSupport.raw(a1, CJp.class, CJp.b, arg0);
        if (NativeSupport.hasException()) {
            // label LABEL_8:
            v18 = NativeSupport.exceptionOccurred();
            // goto LABEL_9;
        }
        v73 = env;
        if (CJp.v == 0) {
            v18 = NativeSupport.raw(a1);
            // label LABEL_9:
            v21 = env;
            if ((NativeSupport.raw(a1, v18, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(32734, v228))) != 0) {
                    // label LABEL_12:
                    v23 = new Object[3];
                    v23[0] = v18;
                    v28 = Long.valueOf();
                    v23[1] = v28;
                    v29 = Long.valueOf();
                    v23[2] = v29;
                    v33 = InternalUtil.invokeSpread();
                    if (v33 != 0) {
                        v34 = env;
                        // label LABEL_186:
                        NativeSupport.raw(a1);
                        return null;
                    }
                    // goto LABEL_197;
                    return null;
                }
                v37 = Object.lookup();
                return null;
                v39 = new Class[3];
                v39[0] = MethodHandles.Lookup.class;
                v39[1] = String.class;
                v39[2] = MethodType.class;
                v46 = MethodType.methodType();
                return null;
                v37.findStatic();
                return null;
                v51 = new Class[3];
                v51[0] = Object.class;
                v51[1] = Long.TYPE;
                v51[2] = Long.TYPE;
                v60 = MethodType.methodType();
                v62 = new Object[3];
                v62[0] = v37;
                v62[1] = "\u00a2";
                v62[2] = v60;
                v228 = InternalUtil.invokeMethodHandle();
                v228 = InternalUtil.spreadOf();
                v68 = NewGlobalRef(v228);
                // label LABEL_51:
                v228 = sub_46EF4360ED20(a1, 32734, v68);
                // goto LABEL_12;
            }
            // goto LABEL_185;
            // goto LABEL_184;
        }
        v230 = NativeSupport.raw(a1, CJp.class, CJp.v);
        if (NativeSupport.hasException()) {
            // goto LABEL_8;
        }
        if (v33 != v230) {
            return null;
        }
        v75 = env;
        if (NK.class == 0) {
            // goto LABEL_152;
        }
        v76 = NativeSupport.raw(a1, NK.class);
        if (v76 == 0) {
            // goto LABEL_62;
        }
        if (jw.class == 0) {
            // goto LABEL_62;
        }
        if (jw.class == 0) {
            // goto LABEL_62;
        }
        v80 = env;
        if (jw.H == 0) {
            // goto LABEL_188;
        }
        v231 = NativeSupport.raw(a1, jw.class, jw.H);
        if (NativeSupport.hasException()) {
            // label LABEL_62:
            v81 = NativeSupport.exceptionOccurred();
            // goto LABEL_153;
        }
        if (((int)(NativeSupport.raw(32735, v228))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_62;
            }
            if (lookup == 0) {
                // goto LABEL_62;
            }
            v115 = Object.lookup();
            // goto LABEL_62;
            v83 = env;
            if (Class.class == 0) {
                // goto LABEL_189;
            }
            v117 = NativeSupport.raw(a1, 3, Class.class, 0);
            v83 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_189;
            }
            NativeSupport.raw(a1, v117, 0, MethodHandles.Lookup.class);
            v83 = env;
            if (String.class == 0) {
                // goto LABEL_189;
            }
            NativeSupport.raw(a1, v117, 1, String.class);
            v83 = env;
            if (MethodType.class == 0) {
                // goto LABEL_189;
            }
            NativeSupport.raw(a1, v117, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_62;
            }
            v124 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_62;
            }
            // goto LABEL_62;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_62;
            }
            v75 = env;
            if (self.findStatic == 0) {
                // goto LABEL_152;
            }
            v224 = NativeSupport.raw(a1, aBxes);
            v236 = v115.findStatic();
            // goto LABEL_62;
            v83 = env;
            if (Class.class == 0) {
                // goto LABEL_189;
            }
            v129 = NativeSupport.raw(a1, 2, Class.class, 0, v224, v124, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_62;
            }
            v80 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_188;
            }
            v134 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v129[0] = v134;
            v129[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_62;
            }
            v137 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_62;
            }
            v83 = env;
            if (Object.class == 0) {
                // goto LABEL_189;
            }
            v139 = NativeSupport.raw(a1, 3, Object.class, 0, v129);
            v139[0] = v115;
            v139[1] = "\u00a4";
            v139[2] = v137;
            if (InternalUtil.class == 0) {
                // goto LABEL_62;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_62;
            }
            v228 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_62;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_62;
            }
            v228 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_62;
            }
            v145 = NewGlobalRef(v228);
            v228 = sub_46EF4360ED20(a1, 32735, v145);
        }
        v83 = env;
        if (Object.class == 0) {
            // label LABEL_189:
            v81 = NativeSupport.raw(a1);
            // label LABEL_153:
            v21 = env;
            if ((NativeSupport.raw(a1, v81, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(32737, v228))) != 0) {
                    // goto LABEL_12;
                }
                v186 = Object.lookup();
                return null;
                v188 = new Class[3];
                v188[0] = MethodHandles.Lookup.class;
                v188[1] = String.class;
                v188[2] = MethodType.class;
                v195 = MethodType.methodType();
                return null;
                v186.findStatic();
                return null;
                v200 = new Class[3];
                v200[0] = Object.class;
                v200[1] = Long.TYPE;
                v200[2] = Long.TYPE;
                v209 = MethodType.methodType();
                v211 = new Object[3];
                v211[0] = v186;
                v211[1] = "\u00a2";
                v211[2] = v209;
                v228 = InternalUtil.invokeMethodHandle();
                v228 = InternalUtil.spreadOf();
                v68 = NewGlobalRef(v228);
                // goto LABEL_51;
            }
            // label LABEL_185:
            v34 = env;
            // goto LABEL_186;
            // label LABEL_184:
            NativeSupport.raw(a1);
            // goto LABEL_185;
        }
        v84 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_62;
        }
        if (Long.class == 0) {
            // goto LABEL_62;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_62;
        }
        v90 = Long.valueOf();
        v84[0] = v90;
        if (NativeSupport.hasException()) {
            // goto LABEL_62;
        }
        v91 = Long.valueOf();
        v84[1] = v91;
        if (NativeSupport.hasException()) {
            // goto LABEL_62;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_62;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_62;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_62;
        }
        v95 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_62;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_62;
        }
        if (((int)(NativeSupport.raw(32736, v228))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_62;
            }
            if (lookup == 0) {
                // goto LABEL_62;
            }
            v147 = Object.lookup();
            // goto LABEL_62;
            v83 = env;
            if (Class.class == 0) {
                // goto LABEL_189;
            }
            v149 = NativeSupport.raw(a1, 3, Class.class, 0);
            v83 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_189;
            }
            NativeSupport.raw(a1, v149, 0, MethodHandles.Lookup.class);
            v83 = env;
            if (String.class == 0) {
                // goto LABEL_189;
            }
            NativeSupport.raw(a1, v149, 1, String.class);
            v83 = env;
            if (MethodType.class == 0) {
                // goto LABEL_189;
            }
            NativeSupport.raw(a1, v149, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_62;
            }
            v156 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_62;
            }
            // goto LABEL_62;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_62;
            }
            v75 = env;
            NativeSupport.raw(a1, aBxes);
            v147.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_62;
            }
            if (Boolean.class == 0) {
                // goto LABEL_62;
            }
            v80 = env;
            v236 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v83 = env;
            if (Class.class == 0) {
                // goto LABEL_189;
            }
            v164 = NativeSupport.raw(a1, 4, Class.class, 0);
            v83 = env;
            if (Object.class == 0) {
                // goto LABEL_189;
            }
            NativeSupport.raw(a1, v164, 0, Object.class);
            v164[1] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_62;
            }
            v80 = env;
            v171 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v164[2] = v171;
            v164[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_62;
            }
            v174 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_62;
            }
            v83 = env;
            if (Object.class == 0) {
                // goto LABEL_189;
            }
            v176 = NativeSupport.raw(a1, 3, Object.class, 0, v164, v156);
            v176[0] = v147;
            v176[1] = "A";
            v176[2] = v174;
            if (InternalUtil.class == 0) {
                // goto LABEL_62;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_62;
            }
            v228 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_62;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_62;
            }
            v228 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_62;
            }
            v182 = NewGlobalRef(v228);
            v228 = sub_46EF4360ED20(a1, 32736, v182);
            // goto LABEL_77;
            // label LABEL_188:
            v81 = NativeSupport.raw(a1);
            // goto LABEL_153;
            // label LABEL_152:
            v81 = NativeSupport.raw(a1);
            // goto LABEL_153;
        }
        // label LABEL_77:
        v83 = env;
        if (Object.class == 0) {
            // goto LABEL_189;
        }
        v97 = NativeSupport.raw(a1, 4, Object.class, 0, v84);
        v97[0] = arg4;
        v97[1] = v95;
        if (Long.class == 0) {
            // goto LABEL_62;
        }
        if (Long.class == 0) {
            // goto LABEL_62;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_62;
        }
        v103 = Long.valueOf();
        v97[2] = v103;
        if (NativeSupport.hasException()) {
            // goto LABEL_62;
        }
        v104 = Long.valueOf();
        v97[3] = v104;
        if (NativeSupport.hasException()) {
            // goto LABEL_62;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_62;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_62;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_62;
        }
        v108 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_62;
        }
        if (Boolean.class == 0) {
            // goto LABEL_62;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_62;
        }
        v232 = (int)(v108.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_62;
        }
        if (v232 == 0) {
            // goto LABEL_193;
        }
        if (ZJ.class == 0) {
            // goto LABEL_62;
        }
        if (ZJ.class == 0) {
            // goto LABEL_62;
        }
        v80 = env;
        if (ZJ.f == 0) {
            // goto LABEL_188;
        }
        v232 = NativeSupport.raw(a1, ZJ.class, ZJ.f);
        if (NativeSupport.hasException()) {
            // goto LABEL_62;
        }
        // label LABEL_193:
        if (0x16B292EBE53C1E12 != 0) {
            super.<init>(v13);
            return null;
        }
        // label LABEL_197:
    }

    // native EA: 0x46ef3b882690  (()[La/jw;)
    // lift confidence: medium
    private static jw[] C() {
            long v6;
            long v10;
            long v14;
            long v18;
            int v20;
            long v25;
            long v45;
            long v47;
            long v54;
            long v63;
            long v70;
            long v72;
            long v78;
            Object[] v83 = new Object[5];
            long v84;

        if (((int)(NativeSupport.raw(32738, v84))) == 0) {
            v45 = Object.lookup();
            return null;
            v47 = new Class[3];
            v47[0] = MethodHandles.Lookup.class;
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v54 = MethodType.methodType();
            v45.findStatic();
            v63 = new Class[2];
            v63[0] = Integer.TYPE;
            v63[1] = Long.TYPE;
            v70 = MethodType.methodType();
            v72 = new Object[3];
            v72[0] = v45;
            v72[1] = "v";
            v72[2] = v70;
            v84 = InternalUtil.invokeMethodHandle();
            v84 = InternalUtil.spreadOf();
            v78 = NewGlobalRef(v84);
            v84 = sub_46EF4360ED20(env, 32738, v78);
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
            if (v83[3] >= 0x10) {
            }
            NativeSupport.raw(stack);
        } else {
            v25 = new jw[v20];
            if (v25 != 0) {
                v25[0] = jw.d;
                v25[1] = jw.v;
                v25[2] = jw.M;
                v25[3] = jw.S;
                v25[4] = jw.H;
                v25[5] = jw.y;
            }
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3b8835e0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3b8835f0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3b883d80  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x55C9;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (jw.c == 0) {
            // goto LABEL_206;
        }
        v158 = jw.c.get(v9);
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
        if (jw.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= jw.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(jw.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(jw.b, v40, 2);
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
        if (jw.e == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = jw.e.get(v158);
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
            if (((int)(NativeSupport.raw(32739, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 32739, v119);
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
            if (((int)(NativeSupport.raw(32740, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 32740, v125);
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
                        if (((int)(NativeSupport.raw(32741, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x77006A002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 32741, v155);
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
            if (jw.class == 0) {
                // goto LABEL_185;
            }
            if (jw.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (jw.e == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, jw.class, jw.e);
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
        if (jw.c == 0) {
            // goto LABEL_206;
        }
        v158 = jw.c.putIfAbsent(v9);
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

    // native EA: 0x46ef3b886090  ((IJIIJ)I)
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

    // native EA: 0x46ef3b886190  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = jw.a(v73);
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

    // native EA: 0x46ef3b886d90  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (jw.class == 0) {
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
        if (((int)(NativeSupport.raw(32752, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 32752, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(32753, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 32753, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(32755, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 32755, v86);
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

    // native EA: 0x46ef3b888000  ((JJ)I)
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
        if (jw.class == 0) {
            // goto LABEL_138;
        }
        if (jw.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (jw.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= jw.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (jw.g[0] != 0) {
            // goto LABEL_7;
        }
        if (jw.class == 0) {
            // goto LABEL_138;
        }
        if (jw.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (jw.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= jw.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((jw.f[0] != 0) && ((jw.f[0] instanceof String) != 0)) {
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
                    v62 = ((-47) + ((v5 >> 35) & 0x7F)) + ((((-47) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = jw.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (jw.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = jw.f[0].toCharArray();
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
                        if (jw.class == 0) {
                            break;
                        }
                        if (jw.g == 0) {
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
                        if (jw.g == 0) {
                            // goto LABEL_135;
                        }
                        jw.g[(int)v6] = v50;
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

    // native EA: 0x46ef3b888ec0  (()V)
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
            long v158;
            long v159;
            long v160;
            long v161;
            long v162;
            long v163;
            long v164;
            long v165;
            long v166;
            long v167;
            long v168;
            long v169;
            long v170;
            long v171;
            long v172;
            long v173;
            long v174;
            long v175;
            long v176;
            long v177;
            long v178;
            long v179;
            long v180;
            long v181;
            long v182;
            long v183;
            long v184;
            long v185;
            long v186;
            long v187;
            long v188;
            long v189;
            long v190;
            Object[] v237 = new Object[4];
            Object[] v239 = new Object[4];
            Object[] v241 = new Object[5];
            Object[] v244 = new Object[5];
            Object[] v247 = new Object[5];
            Object[] v250 = new Object[5];
            Object[] v253 = new Object[5];
            Object[] v256 = new Object[5];
            Object[] v259 = new Object[5];
            Object[] v262 = new Object[5];
            Object[] v264 = new Object[5];
            Object[] v266 = new Object[8];
            Object[] v269 = new Object[8];
            Object[] v272 = new Object[8];
            Object[] v275 = new Object[4];
            Object[] v276 = new Object[6];
            Object[] v277 = new Object[6];
            Object[] v278 = new Object[6];
            Object[] v279 = new Object[6];
            Object[] v280 = new Object[6];
            Object[] v281 = new Object[6];
            Object[] v282 = new Object[6];
            Object[] v283 = new Object[14];

        if (((int)(NativeSupport.raw(32763, v190))) != 0) {
            if (jw.f != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x5E0046001F0027);
            v190 = v35.intern();
            v37 = NewGlobalRef(v190);
            v190 = sub_46EF4360ED20(env, 32763, v37);
            if (jw.f != 0) {
                // label LABEL_7:
                jw.f[0] = v190;
                if (((int)(NativeSupport.raw(32765, v189))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v39 = NativeSupport.newString(&0x7B0035001E006E);
                    v189 = v39.intern();
                    v41 = NewGlobalRef(v189);
                    v189 = sub_46EF4360ED20(env, 32765, v41);
                }
                jw.f[1] = v189;
                if (((int)(NativeSupport.raw(32766, v188))) != 0) {
                } else {
                    __rdtsc();
                    v42 = NativeSupport.newString(&0xF00190019004E);
                    v188 = v42.intern();
                    v44 = NewGlobalRef(v188);
                    v188 = sub_46EF4360ED20(env, 32766, v44);
                }
                jw.f[2] = v188;
                jw.f[3] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(0x8000, v187))) != 0) {
                    if (jw.g != 0) {
                        // label LABEL_23:
                        jw.g[3] = v187;
                        if (((int)(NativeSupport.raw(32770, v186))) != 0) {
                        } else {
                            __rdtsc();
                            v48 = NativeSupport.newString(&0x61003A00110078);
                            v186 = v48.intern();
                            v50 = NewGlobalRef(v186);
                            v186 = sub_46EF4360ED20(env, 32770, v50);
                        }
                        jw.f[4] = v186;
                        if (((int)(NativeSupport.raw(32771, v185))) != 0) {
                        } else {
                            __rdtsc();
                            v51 = NativeSupport.newString(&0x7D006B007C0067);
                            v185 = v51.intern();
                            v53 = NewGlobalRef(v185);
                            v185 = sub_46EF4360ED20(env, 32771, v53);
                        }
                        jw.f[5] = v185;
                        if (((int)(NativeSupport.raw(32772, v184))) != 0) {
                        } else {
                            __rdtsc();
                            v54 = NativeSupport.newString(&0x5D0039005A000F);
                            v184 = v54.intern();
                            v56 = NewGlobalRef(v184);
                            v184 = sub_46EF4360ED20(env, 32772, v56);
                        }
                        jw.f[6] = v184;
                        if (((int)(NativeSupport.raw(32774, v183))) != 0) {
                        } else {
                            __rdtsc();
                            v57 = NativeSupport.newString(&0x3E001F004A002A);
                            v183 = v57.intern();
                            v59 = NewGlobalRef(v183);
                            v183 = sub_46EF4360ED20(env, 32774, v59);
                        }
                        jw.f[7] = v183;
                        jw.f[8] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(32775, v182))) != 0) {
                            if (jw.g != 0) {
                                // goto LABEL_45;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v60 = NativeSupport.newString(stack);
                            v182 = v60.intern();
                            v62 = NewGlobalRef(v182);
                            v182 = sub_46EF4360ED20(env, 32775, v62);
                            if (jw.g != 0) {
                                // label LABEL_45:
                                jw.g[8] = v182;
                                if (((int)(NativeSupport.raw(32777, v181))) != 0) {
                                } else {
                                    __rdtsc();
                                    v63 = NativeSupport.newString(&0x13003700600056);
                                    v181 = v63.intern();
                                    v65 = NewGlobalRef(v181);
                                    v181 = sub_46EF4360ED20(env, 32777, v65);
                                }
                                jw.f[9] = v181;
                                if (((int)(NativeSupport.raw(32779, v180))) != 0) {
                                } else {
                                    __rdtsc();
                                    v66 = NativeSupport.newString(&0x1800420023006C);
                                    v180 = v66.intern();
                                    v68 = NewGlobalRef(v180);
                                    v180 = sub_46EF4360ED20(env, 32779, v68);
                                }
                                jw.f[10] = v180;
                                if (((int)(NativeSupport.raw(32780, v179))) != 0) {
                                } else {
                                    __rdtsc();
                                    v69 = NativeSupport.newString(&0x2F005B006B0003);
                                    v179 = v69.intern();
                                    v71 = NewGlobalRef(v179);
                                    v179 = sub_46EF4360ED20(env, 32780, v71);
                                }
                                jw.f[11] = v179;
                                if (((int)(NativeSupport.raw(32781, v178))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v72 = NativeSupport.newString(stack);
                                    v178 = v72.intern();
                                    v74 = NewGlobalRef(v178);
                                    v178 = sub_46EF4360ED20(env, 32781, v74);
                                }
                                jw.f[12] = v178;
                                if (((int)(NativeSupport.raw(32782, v177))) != 0) {
                                } else {
                                    __rdtsc();
                                    v75 = NativeSupport.newString(&0x8001300660074);
                                    v177 = v75.intern();
                                    v77 = NewGlobalRef(v177);
                                    v177 = sub_46EF4360ED20(env, 32782, v77);
                                }
                                jw.f[13] = v177;
                                if (((int)(NativeSupport.raw(32783, v176))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v78 = NativeSupport.newString(stack);
                                    v176 = v78.intern();
                                    v80 = NewGlobalRef(v176);
                                    v176 = sub_46EF4360ED20(env, 32783, v80);
                                }
                                jw.f[14] = v176;
                                if (((int)(NativeSupport.raw(32784, v175))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v81 = NativeSupport.newString(stack);
                                    v175 = v81.intern();
                                    v83 = NewGlobalRef(v175);
                                    v175 = sub_46EF4360ED20(env, 32784, v83);
                                }
                                jw.f[15] = v175;
                                if (((int)(NativeSupport.raw(32785, v174))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v85 = NativeSupport.newString(stack);
                                    v174 = v85.intern();
                                    v87 = NewGlobalRef(v174);
                                    v174 = sub_46EF4360ED20(env, 32785, v87);
                                }
                                jw.f[16] = v174;
                                if (((int)(NativeSupport.raw(32786, v173))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v89 = NativeSupport.newString(stack);
                                    v173 = v89.intern();
                                    v91 = NewGlobalRef(v173);
                                    v173 = sub_46EF4360ED20(env, 32786, v91);
                                }
                                jw.f[17] = v173;
                                if (((int)(NativeSupport.raw(32787, v172))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v93 = NativeSupport.newString(stack);
                                    v172 = v93.intern();
                                    v95 = NewGlobalRef(v172);
                                    v172 = sub_46EF4360ED20(env, 32787, v95);
                                }
                                jw.f[18] = v172;
                                if (((int)(NativeSupport.raw(32788, v171))) != 0) {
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
                                    v97 = NativeSupport.newString(stack);
                                    v171 = v97.intern();
                                    v99 = NewGlobalRef(v171);
                                    v171 = sub_46EF4360ED20(env, 32788, v99);
                                }
                                jw.f[19] = v171;
                                if (((int)(NativeSupport.raw(32789, v170))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v101 = NativeSupport.newString(stack);
                                    v170 = v101.intern();
                                    v103 = NewGlobalRef(v170);
                                    v170 = sub_46EF4360ED20(env, 32789, v103);
                                }
                                jw.f[20] = v170;
                                if (((int)(NativeSupport.raw(32790, v169))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v105 = NativeSupport.newString(stack);
                                    v169 = v105.intern();
                                    v107 = NewGlobalRef(v169);
                                    v169 = sub_46EF4360ED20(env, 32790, v107);
                                }
                                jw.f[21] = v169;
                                if (((int)(NativeSupport.raw(32791, v168))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v109 = NativeSupport.newString(stack);
                                    v168 = v109.intern();
                                    v111 = NewGlobalRef(v168);
                                    v168 = sub_46EF4360ED20(env, 32791, v111);
                                }
                                jw.f[22] = v168;
                                if (((int)(NativeSupport.raw(32792, v167))) != 0) {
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
                                    v113 = NativeSupport.newString(stack);
                                    v167 = v113.intern();
                                    v115 = NewGlobalRef(v167);
                                    v167 = sub_46EF4360ED20(env, 32792, v115);
                                }
                                jw.f[23] = v167;
                                if (((int)(NativeSupport.raw(32794, v166))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v117 = NativeSupport.newString(stack);
                                    v166 = v117.intern();
                                    v119 = NewGlobalRef(v166);
                                    v166 = sub_46EF4360ED20(env, 32794, v119);
                                }
                                jw.f[24] = v166;
                                if (((int)(NativeSupport.raw(32796, v165))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v121 = NativeSupport.newString(stack);
                                    v165 = v121.intern();
                                    v123 = NewGlobalRef(v165);
                                    v165 = sub_46EF4360ED20(env, 32796, v123);
                                }
                                jw.f[25] = v165;
                                if (((int)(NativeSupport.raw(32797, v164))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v125 = NativeSupport.newString(stack);
                                    v164 = v125.intern();
                                    v127 = NewGlobalRef(v164);
                                    v164 = sub_46EF4360ED20(env, 32797, v127);
                                }
                                jw.f[26] = v164;
                                if (((int)(NativeSupport.raw(32798, v163))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v129 = NativeSupport.newString(stack);
                                    v163 = v129.intern();
                                    v131 = NewGlobalRef(v163);
                                    v163 = sub_46EF4360ED20(env, 32798, v131);
                                }
                                jw.f[27] = v163;
                                if (((int)(NativeSupport.raw(32799, v162))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v133 = NativeSupport.newString(stack);
                                    v162 = v133.intern();
                                    v135 = NewGlobalRef(v162);
                                    v162 = sub_46EF4360ED20(env, 32799, v135);
                                }
                                jw.f[28] = v162;
                                if (((int)(NativeSupport.raw(32800, v161))) != 0) {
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
                                    v137 = NativeSupport.newString(stack);
                                    v161 = v137.intern();
                                    v139 = NewGlobalRef(v161);
                                    v161 = sub_46EF4360ED20(env, 32800, v139);
                                }
                                jw.f[29] = v161;
                                if (((int)(NativeSupport.raw(32801, v160))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v141 = NativeSupport.newString(stack);
                                    v160 = v141.intern();
                                    v143 = NewGlobalRef(v160);
                                    v160 = sub_46EF4360ED20(env, 32801, v143);
                                }
                                jw.f[30] = v160;
                                if (((int)(NativeSupport.raw(32802, v159))) != 0) {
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
                                    v145 = NativeSupport.newString(stack);
                                    v159 = v145.intern();
                                    v147 = NewGlobalRef(v159);
                                    v159 = sub_46EF4360ED20(env, 32802, v147);
                                }
                                jw.f[31] = v159;
                                if (((int)(NativeSupport.raw(32803, v158))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v149 = NativeSupport.newString(stack);
                                    v158 = v149.intern();
                                    v151 = NewGlobalRef(v158);
                                    v158 = sub_46EF4360ED20(env, 32803, v151);
                                }
                                jw.f[32] = v158;
                                if (((int)(NativeSupport.raw(32805, v157))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v153 = NativeSupport.newString(stack);
                                    v157 = v153.intern();
                                    v155 = NewGlobalRef(v157);
                                    v157 = sub_46EF4360ED20(env, 32805, v155);
                                }
                                jw.f[33] = v157;
                                return;
                            }
                        }
                        // label LABEL_107:
                        return;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v45 = NativeSupport.newString(stack);
                    v187 = v45.intern();
                    v47 = NewGlobalRef(v187);
                    v187 = sub_46EF4360ED20(env, 0x8000, v47);
                    if (jw.g != 0) {
                        // goto LABEL_23;
                    }
                }
                // goto LABEL_107;
            }
        }
        // goto LABEL_107;
    }

    // native EA: 0x46ef3b88c740  ((JJ)Ljava/lang/Class;)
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

        v53 = jw.a(arg0);
        v54 = v53;
        if (jw.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= jw.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((jw.f[0] == 0) || (v15 = jw.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((jw.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (jw.class == 0) {
            // goto LABEL_41;
        }
        if (jw.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (jw.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, jw.class, jw.g);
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
        if (jw.class == 0) {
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
        if (jw.class == 0) {
            // goto LABEL_41;
        }
        if (jw.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, jw.class, jw.f);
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

    // native EA: 0x46ef3b88cf20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3b88d3a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (jw.class == 0) {
            // goto LABEL_4;
        }
        if (jw.a == 0) {
            // goto LABEL_4;
        }
        v30 = jw.a(arg0);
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
                if (jw.class == 0) {
                    // goto LABEL_4;
                }
                if (jw.b == 0) {
                    // goto LABEL_4;
                }
                v30 = jw.b(v30);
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

    // native EA: 0x46ef3b88d780  ((JJ)Ljava/lang/reflect/Field;)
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

        if (jw.class == 0) {
            // goto LABEL_4;
        }
        if (jw.a == 0) {
            // goto LABEL_4;
        }
        v150 = jw.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (jw.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (jw.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= jw.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (jw.f[0] != 0) {
            v16 = jw.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (jw.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (jw.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < jw.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (jw.g[0] != 0) {
                        v150 = jw.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (jw.g[0] != 0) {
                            v150 = jw.g[0].substring(v151);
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
                            if (jw.class == 0) {
                                // goto LABEL_4;
                            }
                            if (jw.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = jw.b(v150);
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
                            if (jw.g[0] != 0) {
                                v150 = jw.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (jw.g[0] != 0) {
                                    v150 = jw.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (jw.g[0] != 0) {
                                        v150 = jw.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = jw.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (jw.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = jw.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (jw.f == 0) {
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
                                                if (jw.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                jw.f[(int)v151] = v124;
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
                                                        if (jw.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (jw.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = jw.b(v150);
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
                                            if (jw.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = jw.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(32793, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 32793, v94);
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
                                                if (((int)(NativeSupport.raw(32795, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 32795, v148);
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
                                            if (jw.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = jw.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = jw.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (jw.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (jw.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = jw.b(&0x3925C27F37D4D);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = jw.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (jw.class == 0) {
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
        v108 = jw.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (jw.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = jw.f[0].getKey();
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

    // native EA: 0x46ef3b88f760  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3b88fee0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (jw.class == 0) {
            // goto LABEL_4;
        }
        if (jw.a == 0) {
            // goto LABEL_4;
        }
        v37 = jw.a(arg0);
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
                if (jw.class == 0) {
                    // goto LABEL_4;
                }
                if (jw.b == 0) {
                    // goto LABEL_4;
                }
                v37 = jw.b(v37);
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

    // native EA: 0x46ef3b890340  ((JJ)Ljava/lang/reflect/Method;)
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

        if (jw.class == 0) {
            // goto LABEL_4;
        }
        if (jw.a == 0) {
            // goto LABEL_4;
        }
        v315 = jw.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (jw.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (jw.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= jw.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((jw.f[0] == 0) || (v16 = jw.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = jw.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (jw.f[0] != 0) {
                v315 = jw.f[0].getKey();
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
        if (jw.class == 0) {
            // goto LABEL_4;
        }
        if (jw.b == 0) {
            // goto LABEL_4;
        }
        v315 = jw.b(v315);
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
                if (jw.class == 0) {
                    // goto LABEL_4;
                }
                if (jw.b == 0) {
                    // goto LABEL_4;
                }
                v315 = jw.b(v315);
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
        if (jw.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (jw.a == 0) {
                // goto LABEL_4;
            }
            v315 = jw.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (((int)(NativeSupport.raw(32804, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 32804, v105);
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
                v315 = jw.b(&0x3925C27F37D4D);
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
                            if (jw.class == 0) {
                                // goto LABEL_4;
                            }
                            if (jw.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = jw.b(v315);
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
                        if (jw.f == 0) {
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
                        if (jw.f == 0) {
                            // goto LABEL_289;
                        }
                        jw.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(32806, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 32806, v172);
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
                        if (((int)(NativeSupport.raw(32807, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 32807, v197);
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
                        if (jw.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = jw.f[0].getName();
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
                        if (jw.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = jw.f[0].getName();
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
                                if (((int)(NativeSupport.raw(32808, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 32808, v223);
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
                        if (jw.class == 0) {
                            // goto LABEL_4;
                        }
                        if (jw.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = jw.b(&0x3925C27F37D4D);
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
            if (jw.class == 0) {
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

    // native EA: 0x46ef3b893860  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 197) {
            if ((((int)v138) != 68) && (((int)v138) != 164)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 244) || (((int)v138) == 198)) {
            // label LABEL_11:
            if (jw.class == 0) {
                // goto LABEL_22;
            }
            if (jw.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (jw.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, jw.class, jw.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (jw.f == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, jw.class, jw.f);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (jw.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, jw.class, jw.a, arg4);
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
                        case 164:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 244:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 198:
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
        if (jw.class == 0) {
            // goto LABEL_22;
        }
        if (jw.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, jw.class, jw.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (jw.f == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, jw.class, jw.f);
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
        if (jw.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, jw.class, jw.a, arg4);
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
                                if (v138 == 162) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 65) {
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
        if (((int)(NativeSupport.raw(32812, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 32812, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(32813, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 32813, v110);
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
        if (((int)(NativeSupport.raw(32814, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 32814, v113);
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

    // native EA: 0x46ef3b895680  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = jw.a(arg0);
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

    // native EA: 0x46ef3b895d00  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (jw.class == 0) {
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
        if (jw.class == 0) {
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
        if (((int)(NativeSupport.raw(32809, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 32809, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(32810, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 32810, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(32811, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 32811, v79);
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
            super.<init>(v86, jw.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3b896eb0  (()V)
    // lift confidence: low
    private static void _81bc8ec9308e1fdb7b02ac216f19550f() {
            long v14;
            long v23;
            long v28;
            long v32;
            int v37;
            long v40;
            long v42;
            long v43;
            long v45;
            int v46;
            int v49;
            long v56;
            long v63;
            long v65;
            int v69;
            int v72;
            int v73;
            long v74;
            int v77;
            long v78;
            long v88;
            long v89;
            long v91;
            long v100;
            int v102;
            int v114;
            long v115;
            long v117;
            int v119;
            long v120;
            int v125;
            long v127;
            long v129;
            long v132;
            long v137;
            long v138;
            long v140;
            long v145;
            long v146;
            long v148;
            long v152;
            long v155;
            int v156;
            long v164;
            int v167;
            int v168;
            long v178;
            long v183;
            long v185;
            long v186;
            long v188;
            long v200;
            long v201;
            long v203;
            long v207;
            long v209;
            long v211;
            long v213;
            long v215;
            long v217;
            long v219;
            long v221;
            long v223;
            int v240;
            int v242;
            long v244;
            int v245;
            long v247;
            int v248;
            long v250;
            int v251;
            long v253;
            int v254;
            int v256;
            int v260;
            long v261;
            int v262;
            long v263;
            int v264;
            long v265;
            int v266;
            long v267;
            int v268;
            long v269;
            int v270;
            long v271;
            int v272;
            long v273;
            int v274;
            long v275;
            int v276;
            long v285;
            long v292;
            long v294;
            long v296;
            long v297;
            long v299;
            long v302;
            long v304;
            long v306;
            long v308;
            long v310;
            long v312;
            long v314;
            long v316;
            int v323;
            int v327;
            long v333;
            long v339;
            long v341;
            long v348;
            long v357;
            long v364;
            long v366;
            long v372;
            long v374;
            long v378;
            long v382;
            long v386;
            long v392;
            long v394;
            long v401;
            long v410;
            long v417;
            long v419;
            long v425;
            long v427;
            long v431;
            long v435;
            long v439;
            long v445;
            long v455;
            int v456;
            long v461;
            int v462;
            long v467;
            int v468;
            long v473;
            int v474;
            long v479;
            int v480;
            long v494;
            long v495;
            long v496;
            long v497;
            long v500;
            long v501;
            long v502;
            long v503;
            int v504;
            long v506;
            long v507;
            long v520;
            long v521;
            long v523;
            long v524;
            long v525;
            long v526;
            long v527;
            long v528;
            long v529;
            long v530;
            long v531;
            long v532;
            long v533;
            long v534;
            int v600;
            int v603;
            Object[] v604 = new Object[2];
            Object[] v606 = new Object[2];
            Object[] v608 = new Object[2];
            Object[] v610 = new Object[4];
            Object[] v612 = new Object[4];
            Object[] v613 = new Object[4];
            Object[] v614 = new Object[6];
            Object[] v615 = new Object[14];
            Object[] v617 = new Object[60];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v494 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v494 == 0) {
            // goto LABEL_503;
        }
        v494 = v494.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Gg == 0) {
            // goto LABEL_4;
        }
        v494 = odd.Gg(v494);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (jw.class == 0) {
            // goto LABEL_4;
        }
        if (jw.a == 0) {
            // goto LABEL_4;
        }
        jw.a = v494;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = jw.a ^ 0x5397B3F3B43B;
        v494 = (int)(((jw.a ^ 0x5397B3F3B43B) >> 32) >>> 32);
        v494 = 34;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v494 = new Object[(int)v494];
        if (v494 == 0) {
            // goto LABEL_4;
        }
        if (jw.f == 0) {
            // goto LABEL_4;
        }
        jw.f = v494;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v494 = 34;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v494 = new String[(int)v494];
        if (v494 == 0) {
            // goto LABEL_4;
        }
        if (jw.g == 0) {
            // goto LABEL_4;
        }
        jw.g = v494;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (jw.a == 0) {
            // goto LABEL_4;
        }
        jw.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(32815, v534))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v40 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v534 = v40.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v42 = NewGlobalRef(v534);
            v23 = sub_46EF4360ED20(env, 32815, v42);
        }
        v494 = Cipher.getInstance(v23);
        v495 = (int)(((int)(v494 >>> 32)) >>> 32);
        v495 = 2;
        if (((int)(NativeSupport.raw(32816, v533))) != 0) {
        } else {
            __rdtsc();
            v43 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v533 = v43.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v45 = NewGlobalRef(v533);
            v28 = sub_46EF4360ED20(env, 32816, v45);
        }
        v496.m256i_i64[0] = v28;
        v496.m256i_i64[0] = SecretKeyFactory.getInstance(v496);
        v496.m256i_i32[2] = 8;
        v32 = new byte[8];
        v496.m256i_i64[1] = v32;
        if (v32 != 0) {
            v496.m256i_i64[2] = v32;
            v496.m256i_i32[6] = 0;
            v500 = HIBYTE(jw.a);
            v507 = SHIBYTE(jw.a);
            v497 = (int)(SHIBYTE(jw.a));
            if ((v496.m256i_i32[6] >= v32.length) || (v496.m256i_i32[6] < 0)) {
                // goto LABEL_506;
            }
            NativeSupport.setByteArrayRegion(v32, v496.m256i_u32[6], 1, v497);
            do {
                v496.m256i_i64[2] = v496.m256i_i64[1];
                v496.m256i_i32[6] = 1;
                v497 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v496.m256i_i64[1] == 0) {
                    // goto LABEL_503;
                }
                v49 = v496.m256i_i64[1].length;
                if ((v496.m256i_i32[6] >= v49) || (v496.m256i_i32[6] < 0)) {
                    // goto LABEL_506;
                }
                NativeSupport.setByteArrayRegion(v496.m256i_i64[1], v496.m256i_u32[6], 1, v497);
                if (0 < 0xFF) {
                    v46 = 0 + 1;
                } else {
                    v603 = *v496.m256i_i8;
                    *v496.m256i_i8 = v603;
                }
                v496.m256i_i32[4] = ++v37;
                v496.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v496.m256i_i64[2] = new DESKeySpec();
            if (v496.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v496.m256i_u64[2]) = *(v496.m256i_u64[1]);
            v496.m256i_i64[1] = v496.m256i_i64[3];
            v496.m256i_i64[2] = v496.m256i_i64[3];
            v496.m256i_i64[3] = v496.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v496.m256i_i64[2] == 0) {
                // goto LABEL_503;
            }
            super.<init>(v496.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v496.m256i_i64[0] == 0) {
                // goto LABEL_503;
            }
            v496.m256i_i64[0] = v496.m256i_i64[0].generateSecret(v496.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v56 = new IvParameterSpec();
            v496.m256i_i64[1] = v56;
            if (v56 == 0) {
                // goto LABEL_4;
            }
            v496.m256i_i64[2] = v56;
            v496.m256i_i32[6] = 8;
            v496.m256i_i64[3] = new byte[8];
            if (v496.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v496.m256i_i64[2] == 0) {
                // goto LABEL_503;
            }
            super.<init>(v496.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v494 == 0) {
                // goto LABEL_503;
            }
            v494.init(v495);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v494 = 12;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v63 = new String[(int)v494];
            if (v63 == 0) {
                // goto LABEL_4;
            }
            v494 = 0;
            if (((int)(NativeSupport.raw(32817, v532))) != 0) {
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
                v127 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v532 = v127.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v129 = NewGlobalRef(v532);
                v65 = sub_46EF4360ED20(env, 32817, v129);
            }
            v494 = sub_46EF4360F510(env, v65);
            // label LABEL_83:
            v501 = 0;
            v77 = (-1) + 1;
            v495 = (-1) + 1;
            v78 = (int)(((int)(v495 >>> 32)) >>> 32);
            v496.m256i_i32[2] = 32;
            v78 = (32 + (-1)) + 1;
            v496.m256i_i64[0] = v78;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.substring == 0) {
                // goto LABEL_4;
            }
            if (v65 == 0) {
                // goto LABEL_503;
            }
            v494 = v65.substring(v495);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            while (1) {
                v520 = 0;
                v502 = v494;
                v523 = 32;
                v495 = -1;
                if (((int)(NativeSupport.raw(32819, v530))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v89 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    v530 = v89.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v91 = NewGlobalRef(v530);
                    v88 = sub_46EF4360ED20(env, 32819, v91);
                }
                v496.m256i_i64[0] = v88;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.getBytes == 0) {
                    // goto LABEL_4;
                }
                if (v494 == 0) {
                    // goto LABEL_503;
                }
                v495 = v494.getBytes(v496);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v496.m256i_i64[0] = v495;
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (self.doFinal == 0) {
                    // goto LABEL_4;
                }
                if (v494 == 0) {
                    // goto LABEL_503;
                }
                v495 = v494.doFinal(v496);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (jw.class == 0) {
                    // goto LABEL_4;
                }
                if (jw.a == 0) {
                    // goto LABEL_4;
                }
                v495 = jw.a(v495);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                if (v495 == 0) {
                    // goto LABEL_503;
                }
                v495 = v495.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (v501 >= 0xFF) {
                    v100 = v495;
                } else {
                    v102 = v501 + 1;
                }
                v496.m256i_i32[0] = v520;
                v496.m256i_i64[0] = v495;
                if (((int)v100) == 0) {
                    break;
                }
                if (v63 == 0) {
                    // goto LABEL_503;
                }
                v63[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v494 = v77 + v523;
                v495 = __PAIR64__((int)(v494 >>> 32), v502);
                if ((v77 + ((int)v523)) < ((int)v502)) {
                    v495 = v77 + v523;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.charAt == 0) {
                        // goto LABEL_4;
                    }
                    if (v65 == 0) {
                        // goto LABEL_503;
                    }
                    v494 = v65.charAt(v495);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v125 = v520 + 1;
                    v69 = v102 + 1;
                    v72 = v520 + 1;
                    if (v102 == 255) {
                    }
                    // goto LABEL_83;
                }
                if (((int)(NativeSupport.raw(32818, v531))) != 0) {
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
                    v115 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    v531 = v115.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v117 = NewGlobalRef(v531);
                    v74 = sub_46EF4360ED20(env, 32818, v117);
                }
                v494 = sub_46EF4360F510(env, v74);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // label LABEL_134:
                v501 = v102;
                v119 = (-1) + 1;
                v495 = (-1) + 1;
                v120 = (int)(((int)(v495 >>> 32)) >>> 32);
                v496.m256i_i32[2] = 40;
                v120 = (40 + (-1)) + 1;
                v496.m256i_i64[0] = v120;
                if (v74 == 0) {
                    // goto LABEL_503;
                }
                v494 = v74.substring(v495);
                v73 = v520 + 1;
                continue;
                // goto LABEL_4;
            }
            if (v501 == 0) {
                // goto LABEL_503;
            }
            v501[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v494 = v77 + v523;
            v495 = __PAIR64__((int)(v494 >>> 32), v494);
            if ((v77 + ((int)v523)) < ((int)v494)) {
                v495 = v77 + v523;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.charAt == 0) {
                    // goto LABEL_4;
                }
                if (v65 == 0) {
                    // goto LABEL_503;
                }
                v494 = v65.charAt(v495);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (v102 == 255) {
                } else {
                    v114 = v102 + 1;
                }
                // goto LABEL_134;
            }
            v132 = new HashMap();
            if (v132 != 0) {
                v496.m256i_i32[0] = 13;
                if (v132 == 0) {
                    // goto LABEL_503;
                }
                super.<init>(v496);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (jw.class == 0) {
                    // goto LABEL_4;
                }
                if (jw.e == 0) {
                    // goto LABEL_4;
                }
                jw.e = v132;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)(NativeSupport.raw(32820, v529))) == 0) {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v138 = NativeSupport.newString(stack);
                    v529 = v138.intern();
                    v140 = NewGlobalRef(v529);
                    v137 = sub_46EF4360ED20(env, 32820, v140);
                    // goto LABEL_162;
                    // goto LABEL_4;
                }
                // label LABEL_162:
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (Cipher.getInstance == 0) {
                    // goto LABEL_4;
                }
                v494 = Cipher.getInstance(v137);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v495 = (int)(((int)(v494 >>> 32)) >>> 32);
                v495 = 2;
                if (((int)(NativeSupport.raw(32821, v528))) == 0) {
                    __rdtsc();
                    v146 = NativeSupport.newString(&4522052);
                    v528 = v146.intern();
                    v148 = NewGlobalRef(v528);
                    v145 = sub_46EF4360ED20(env, 32821, v148);
                    // goto LABEL_171;
                    // goto LABEL_4;
                }
                // label LABEL_171:
                v496.m256i_i64[0] = v145;
                if (SecretKeyFactory.class == 0) {
                    // goto LABEL_4;
                }
                if (SecretKeyFactory.getInstance == 0) {
                    // goto LABEL_4;
                }
                v496.m256i_i64[0] = SecretKeyFactory.getInstance(v496);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v496.m256i_i32[2] = 8;
                v152 = new byte[8];
                v496.m256i_i64[1] = v152;
                if (v152 == 0) {
                    // goto LABEL_4;
                }
                v496.m256i_i64[2] = v152;
                v496.m256i_i32[6] = 0;
                v497 = __PAIR64__((int)(v500 >>> 32), v507);
                if ((v496.m256i_i32[6] < v152.length) && (v496.m256i_i32[6] >= 0)) {
                    NativeSupport.setByteArrayRegion(v152, v496.m256i_u32[6], 1, v497);
                    do {
                        v496.m256i_i64[2] = v496.m256i_i64[1];
                        v502 = 1;
                        v496.m256i_i32[6] = 1;
                        v164 = ((long)(v14 << 8)) >> 56;
                        v497 = (int)(((int)(v164 >>> 32)) >>> 32);
                        v497 = (byte)v164;
                        if (v496.m256i_i64[1] == 0) {
                            // goto LABEL_503;
                        }
                        v167 = v496.m256i_i64[1].length;
                        if ((v496.m256i_i32[6] >= v167) || (v496.m256i_i32[6] < 0)) {
                            // goto LABEL_506;
                        }
                        NativeSupport.setByteArrayRegion(v496.m256i_i64[1], v496.m256i_u32[6], 1, v497);
                        if (v102 >= 0xFF) {
                            v600 = *v496.m256i_i8;
                            *v496.m256i_i8 = v600;
                        } else {
                            v168 = v102 + 1;
                        }
                        v156 = v502 + 1;
                        v496.m256i_i32[4] = v502 + 1;
                        v496.m256i_i32[6] = 8;
                        v155 = 8 + 8;
                        v502 = v168;
                    } while (v155 != 64);
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v496.m256i_i64[2] = new DESKeySpec();
                    if (v496.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v496.m256i_u64[2]) = *(v496.m256i_u64[1]);
                    v496.m256i_i64[1] = v496.m256i_i64[3];
                    v496.m256i_i64[2] = v496.m256i_i64[3];
                    v496.m256i_i64[3] = v496.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v496.m256i_i64[2] != 0) {
                        super.<init>(v496.m256i_u64[3]);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (SecretKeyFactory.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.generateSecret == 0) {
                            // goto LABEL_4;
                        }
                        if (v496.m256i_i64[0] != 0) {
                            v496.m256i_i64[0] = v496.m256i_i64[0].generateSecret(v496.m256i_u64[1]);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (IvParameterSpec.class == 0) {
                                // goto LABEL_4;
                            }
                            v178 = new IvParameterSpec();
                            v496.m256i_i64[1] = v178;
                            if (v178 == 0) {
                                // goto LABEL_4;
                            }
                            v496.m256i_i64[2] = v178;
                            v496.m256i_i32[6] = 8;
                            v496.m256i_i64[3] = new byte[8];
                            if (v496.m256i_i64[3] == 0) {
                                // goto LABEL_4;
                            }
                            if (IvParameterSpec.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self. >= init>) {
                                // goto LABEL_4;
                            }
                            if (v496.m256i_i64[2] != 0) {
                                super.<init>(v496.m256i_u64[3]);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Cipher.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.init == 0) {
                                    // goto LABEL_4;
                                }
                                if (v494 != 0) {
                                    v494.init(v495);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v494 = 4;
                                    v183 = new long[4];
                                    if (v183 == 0) {
                                        // goto LABEL_4;
                                    }
                                    v494 = 0;
                                    if (((int)(NativeSupport.raw(32822, v527))) != 0) {
                                        // goto LABEL_212;
                                    }
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v186 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v527 = v186.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v188 = NewGlobalRef(v527);
                                    v185 = sub_46EF4360ED20(env, 32822, v188);
                                    // label LABEL_212:
                                    v494 = sub_46EF4360F510(env, v185);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v495 = 0;
                                    v496.m256i_i32[0] = 8;
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    // label LABEL_215:
                                    v507 = v494;
                                    v503 = 8;
                                    if (self.substring == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (v185 != 0) {
                                        v494 = v185.substring(v495);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)(NativeSupport.raw(32823, v526))) != 0) {
                                            // goto LABEL_223;
                                        }
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v201 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v526 = v201.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v203 = NewGlobalRef(v526);
                                        v200 = sub_46EF4360ED20(env, 32823, v203);
                                        // label LABEL_223:
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v494 != 0) {
                                            v494 = v494.getBytes(v200);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v495 = 0;
                                            v496.m256i_i64[0] = v494;
                                            v496.m256i_i32[2] = 0;
                                            if (v494 != 0) {
                                                if ((v496.m256i_i32[2] < v494.length) && (v496.m256i_i32[2] >= 0)) {
                                                    v207 = GetPrimitiveArrayCritical(v494, 0);
                                                    v496.m256i_i32[0] = *(v207 + v496.m256i_i32[2]);
                                                    ReleasePrimitiveArrayCritical(v494, v207, 2);
                                                    v496.m256i_i64[0] = ((long)v496.m256i_u32[0]) << 56;
                                                    v496.m256i_i64[1] = v494;
                                                    v496.m256i_i32[4] = 1;
                                                    if ((v496.m256i_i32[4] < v494.length) && (v496.m256i_i32[4] >= 0)) {
                                                        v209 = GetPrimitiveArrayCritical(v494, 0);
                                                        v496.m256i_i32[2] = *(v209 + v496.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v494, v209, 2);
                                                        v496.m256i_i64[2] = 2;
                                                        v496.m256i_i64[0] = ((long)v496.m256i_u8[8]) << 48;
                                                        v496.m256i_i64[1] = v494;
                                                        if ((v496.m256i_i32[4] < v494.length) && (v496.m256i_i32[4] >= 0)) {
                                                            v211 = GetPrimitiveArrayCritical(v494, 0);
                                                            v496.m256i_i32[2] = *(v211 + v496.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v494, v211, 2);
                                                            v496.m256i_i64[2] = 3;
                                                            v496.m256i_i64[0] = ((long)v496.m256i_u8[8]) << 40;
                                                            v496.m256i_i64[1] = v494;
                                                            if ((v496.m256i_i32[4] < v494.length) && (v496.m256i_i32[4] >= 0)) {
                                                                v213 = GetPrimitiveArrayCritical(v494, 0);
                                                                v496.m256i_i32[2] = *(v213 + v496.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v494, v213, 2);
                                                                v496.m256i_i64[2] = 4;
                                                                v496.m256i_i64[0] = ((long)v496.m256i_u8[8]) << 32;
                                                                v496.m256i_i64[1] = v494;
                                                                if ((v496.m256i_i32[4] < v494.length) && (v496.m256i_i32[4] >= 0)) {
                                                                    v215 = GetPrimitiveArrayCritical(v494, 0);
                                                                    v496.m256i_i32[2] = *(v215 + v496.m256i_i32[4]);
                                                                    ReleasePrimitiveArrayCritical(v494, v215, 2);
                                                                    v496.m256i_i64[2] = 5;
                                                                    v496.m256i_i64[0] = (int)(v496.m256i_i32[2] << 24);
                                                                    v496.m256i_i64[1] = v494;
                                                                    if ((v496.m256i_i32[4] < v494.length) && (v496.m256i_i32[4] >= 0)) {
                                                                        v217 = GetPrimitiveArrayCritical(v494, 0);
                                                                        v496.m256i_i32[2] = *(v217 + v496.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v494, v217, 2);
                                                                        v496.m256i_i64[2] = 6;
                                                                        v496.m256i_i64[0] = v496.m256i_u8[8] << 16;
                                                                        v496.m256i_i64[1] = v494;
                                                                        if ((v496.m256i_i32[4] < v494.length) && (v496.m256i_i32[4] >= 0)) {
                                                                            v219 = GetPrimitiveArrayCritical(v494, 0);
                                                                            v496.m256i_i32[2] = *(v219 + v496.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v494, v219, 2);
                                                                            v496.m256i_i64[2] = 7;
                                                                            v496.m256i_i64[0] = (int)(v496.m256i_i16[4] << 8);
                                                                            v496.m256i_i64[1] = v494;
                                                                            if ((v496.m256i_i32[4] < v494.length) && (v496.m256i_i32[4] >= 0)) {
                                                                                v221 = GetPrimitiveArrayCritical(v494, 0);
                                                                                v496.m256i_i32[2] = *(v221 + v496.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v494, v221, 2);
                                                                                v496.m256i_i64[0] = v496.m256i_u8[8];
                                                                                v496.m256i_i64[1] = 0xFFFFFFFF;
                                                                                *(v496.m256i_u64[1]) = *v496.m256i_i8;
                                                                                v496.m256i_i64[0] = v496.m256i_i64[2];
                                                                                v496.m256i_i32[2] = 8;
                                                                                v223 = new byte[8];
                                                                                v496.m256i_i64[1] = v223;
                                                                                if (v223 != 0) {
                                                                                    v504 = 0 + 1;
                                                                                    while (1) {
                                                                                        v501 = v503;
                                                                                        v507 = v507;
                                                                                        v496.m256i_i64[2] = v223;
                                                                                        v496.m256i_i32[6] = 0;
                                                                                        v497 = (int)(SHIBYTE(v496.m256i_i64[1]));
                                                                                        if (v496.m256i_i32[6] >= v223.length) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        if (v496.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v223, v496.m256i_u32[6], 1, v497);
                                                                                        v496.m256i_i64[2] = v496.m256i_i64[1];
                                                                                        v496.m256i_i32[6] = 1;
                                                                                        v497 = (int)(SBYTE6(v496.m256i_i64[1]));
                                                                                        v240 = v496.m256i_i64[1].length;
                                                                                        if (v496.m256i_i32[6] >= v240) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        if (v496.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v496.m256i_i64[1], v496.m256i_u32[6], 1, v497);
                                                                                        v496.m256i_i64[2] = v496.m256i_i64[1];
                                                                                        v496.m256i_i32[6] = 2;
                                                                                        v497 = (int)(SBYTE5(v496.m256i_i64[1]));
                                                                                        v242 = v496.m256i_i64[1].length;
                                                                                        if (v496.m256i_i32[6] >= v242) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        if (v496.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v496.m256i_i64[1], v496.m256i_u32[6], 1, v497);
                                                                                        v496.m256i_i64[2] = v496.m256i_i64[1];
                                                                                        v496.m256i_i32[6] = 3;
                                                                                        v244 = (int)(v496.m256i_i64[1] >>> 32);
                                                                                        v244 = SBYTE4(v496.m256i_i64[1]);
                                                                                        v245 = v496.m256i_i64[1].length;
                                                                                        if (v496.m256i_i32[6] >= v245) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        if (v496.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v496.m256i_i64[1], v496.m256i_u32[6], 1, v244);
                                                                                        v496.m256i_i64[2] = v496.m256i_i64[1];
                                                                                        v496.m256i_i32[6] = 4;
                                                                                        v247 = v496.m256i_i64[1] >> 24;
                                                                                        v247 = SBYTE3(v496.m256i_i64[1]);
                                                                                        v248 = v496.m256i_i64[1].length;
                                                                                        if (v496.m256i_i32[6] >= v248) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        if (v496.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v496.m256i_i64[1], v496.m256i_u32[6], 1, v247);
                                                                                        v496.m256i_i64[2] = v496.m256i_i64[1];
                                                                                        v496.m256i_i32[6] = 5;
                                                                                        v250 = v496.m256i_i64[1] >> 16;
                                                                                        v250 = SBYTE2(v496.m256i_i64[1]);
                                                                                        v251 = v496.m256i_i64[1].length;
                                                                                        if (v496.m256i_i32[6] >= v251) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        if (v496.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v496.m256i_i64[1], v496.m256i_u32[6], 1, v250);
                                                                                        v496.m256i_i64[2] = v496.m256i_i64[1];
                                                                                        v496.m256i_i32[6] = 6;
                                                                                        v253 = v496.m256i_i64[1] >> 8;
                                                                                        v253 = SBYTE1(v496.m256i_i64[1]);
                                                                                        v254 = v496.m256i_i64[1].length;
                                                                                        if (v496.m256i_i32[6] >= v254) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        if (v496.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v496.m256i_i64[1], v496.m256i_u32[6], 1, v253);
                                                                                        v496.m256i_i64[2] = v496.m256i_i64[1];
                                                                                        v496.m256i_i32[6] = 7;
                                                                                        v497 = (int)(((int)(v496.m256i_i64[1] >>> 32)) >>> 32);
                                                                                        v497 = (byte)v496.m256i_i64[1];
                                                                                        v256 = v496.m256i_i64[1].length;
                                                                                        if ((v496.m256i_i32[6] >= v256) || (v496.m256i_i32[6] < 0)) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v496.m256i_i64[1], v496.m256i_u32[6], 1, v497);
                                                                                        v496.m256i_i64[1] = v494;
                                                                                        v496.m256i_i64[2] = v496.m256i_i64[1];
                                                                                        if (Cipher.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (self.doFinal == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v496.m256i_i64[1] == 0) {
                                                                                            // goto LABEL_503;
                                                                                        }
                                                                                        v496.m256i_i64[1] = v496.m256i_i64[1].doFinal(v496.m256i_u64[2]);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v496.m256i_i32[4] = 0;
                                                                                        if (v496.m256i_i64[1] == 0) {
                                                                                            // goto LABEL_503;
                                                                                        }
                                                                                        v260 = v496.m256i_i64[1].length;
                                                                                        if (v496.m256i_i32[4] >= v260) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        if (v496.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        v261 = GetPrimitiveArrayCritical(v496.m256i_i64[1], 0);
                                                                                        v496.m256i_i32[2] = *(v261 + v496.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v496.m256i_i64[1], v261, 2);
                                                                                        v496.m256i_i64[1] = ((long)v496.m256i_u32[2]) << 56;
                                                                                        v496.m256i_i64[2] = v496.m256i_i64[1];
                                                                                        v496.m256i_i32[6] = 1;
                                                                                        v262 = v496.m256i_i64[1].length;
                                                                                        if (v496.m256i_i32[6] >= v262) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        if (v496.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        v263 = GetPrimitiveArrayCritical(v496.m256i_i64[1], 0);
                                                                                        v496.m256i_i32[4] = *(v263 + v496.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v496.m256i_i64[1], v263, 2);
                                                                                        v496.m256i_i64[3] = 2;
                                                                                        v496.m256i_i64[1] = ((long)v496.m256i_u8[16]) << 48;
                                                                                        v496.m256i_i64[2] = v496.m256i_i64[1];
                                                                                        v264 = v496.m256i_i64[1].length;
                                                                                        if (v496.m256i_i32[6] >= v264) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        if (v496.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        v265 = GetPrimitiveArrayCritical(v496.m256i_i64[1], 0);
                                                                                        v496.m256i_i32[4] = *(v265 + v496.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v496.m256i_i64[1], v265, 2);
                                                                                        v496.m256i_i64[3] = 3;
                                                                                        v496.m256i_i64[1] = ((long)v496.m256i_u8[16]) << 40;
                                                                                        v496.m256i_i64[2] = v496.m256i_i64[1];
                                                                                        v266 = v496.m256i_i64[1].length;
                                                                                        if (v496.m256i_i32[6] >= v266) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        if (v496.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        v267 = GetPrimitiveArrayCritical(v496.m256i_i64[1], 0);
                                                                                        v496.m256i_i32[4] = *(v267 + v496.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v496.m256i_i64[1], v267, 2);
                                                                                        v496.m256i_i64[3] = 4;
                                                                                        v496.m256i_i64[1] = ((long)v496.m256i_u8[16]) << 32;
                                                                                        v496.m256i_i64[2] = v496.m256i_i64[1];
                                                                                        v268 = v496.m256i_i64[1].length;
                                                                                        if (v496.m256i_i32[6] >= v268) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        if (v496.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        v269 = GetPrimitiveArrayCritical(v496.m256i_i64[1], 0);
                                                                                        v496.m256i_i32[4] = *(v269 + v496.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v496.m256i_i64[1], v269, 2);
                                                                                        v496.m256i_i64[3] = 5;
                                                                                        v496.m256i_i64[1] = (int)(v496.m256i_i32[4] << 24);
                                                                                        v496.m256i_i64[2] = v496.m256i_i64[1];
                                                                                        v270 = v496.m256i_i64[1].length;
                                                                                        if (v496.m256i_i32[6] >= v270) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        if (v496.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        v271 = GetPrimitiveArrayCritical(v496.m256i_i64[1], 0);
                                                                                        v496.m256i_i32[4] = *(v271 + v496.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v496.m256i_i64[1], v271, 2);
                                                                                        v496.m256i_i64[3] = 6;
                                                                                        v496.m256i_i64[1] = v496.m256i_u8[16] << 16;
                                                                                        v496.m256i_i64[2] = v496.m256i_i64[1];
                                                                                        v272 = v496.m256i_i64[1].length;
                                                                                        if (v496.m256i_i32[6] >= v272) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        if (v496.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        v273 = GetPrimitiveArrayCritical(v496.m256i_i64[1], 0);
                                                                                        v496.m256i_i32[4] = *(v273 + v496.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v496.m256i_i64[1], v273, 2);
                                                                                        v496.m256i_i64[3] = 7;
                                                                                        v496.m256i_i64[1] = (int)(v496.m256i_i16[8] << 8);
                                                                                        v496.m256i_i64[2] = v496.m256i_i64[1];
                                                                                        v274 = v496.m256i_i64[1].length;
                                                                                        if ((v496.m256i_i32[6] >= v274) || (v496.m256i_i32[6] < 0)) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        v275 = GetPrimitiveArrayCritical(v496.m256i_i64[1], 0);
                                                                                        v496.m256i_i32[4] = *(v275 + v496.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v496.m256i_i64[1], v275, 2);
                                                                                        v496.m256i_i64[3] = 255;
                                                                                        v496.m256i_i64[1] = v496.m256i_u8[16];
                                                                                        *(v496.m256i_u64[1]) = *v496.m256i_i8;
                                                                                        v496.m256i_i64[0] = v496.m256i_i64[2];
                                                                                        if (v502 >= 0xFF) {
                                                                                        } else {
                                                                                            v276 = v502 + 1;
                                                                                        }
                                                                                        if (v496.m256i_i32[2] != 0) {
                                                                                            if (v183 == 0) {
                                                                                                // goto LABEL_503;
                                                                                            }
                                                                                            if ((((int)v495) >= v183.length) || (((int)v495) < 0)) {
                                                                                                // goto LABEL_506;
                                                                                            }
                                                                                            SetLongArrayRegion(v183, (int)v495, 1, v496.m256i_i64[0]);
                                                                                            v494 = v501;
                                                                                            v495 = v507;
                                                                                            if (((int)v501) < ((int)v507)) {
                                                                                                if (v276 == 255) {
                                                                                                } else {
                                                                                                    v323 = v276 + 1;
                                                                                                }
                                                                                                v495 = v501;
                                                                                                v327 = v501 + 8;
                                                                                                v496.m256i_i32[0] = v501 + 8;
                                                                                                // goto LABEL_215;
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (((int)(NativeSupport.raw(32824, v525))) != 0) {
                                                                                            } else {
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                v292 = NativeSupport.newString(stack);
                                                                                                if (String.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (self.intern == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v525 = v292.intern();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v294 = NewGlobalRef(v525);
                                                                                                v285 = sub_46EF4360ED20(env, 32824, v294);
                                                                                            }
                                                                                            v494 = sub_46EF4360F510(env, v285);
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                        } else {
                                                                                            if (v494 == 0) {
                                                                                                // goto LABEL_503;
                                                                                            }
                                                                                            if ((((int)v285) >= v494.length) || (((int)v285) < 0)) {
                                                                                                // goto LABEL_506;
                                                                                            }
                                                                                            SetLongArrayRegion(v183, (int)v285, 1, v496.m256i_i64[0]);
                                                                                            v494 = v501;
                                                                                            v495 = v507;
                                                                                            if (((int)v501) >= ((int)v507)) {
                                                                                                if (jw.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (jw.b == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                jw.b = v183;
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (ConcurrentHashMap.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v333 = new ConcurrentHashMap();
                                                                                                if (v333 == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (self. >= init>) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (v333 == 0) {
                                                                                                    // goto LABEL_503;
                                                                                                }
                                                                                                super.<init>();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (jw.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (jw.c == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                jw.c = v333;
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v494 = 24101;
                                                                                                v496.m256i_i64[0] = 0x206BEDDE4EF1477A;
                                                                                                v495 = jw.a ^ 0x206BBE49FD02F341;
                                                                                                if (((int)(NativeSupport.raw(32826, v521))) == 0) {
                                                                                                    if (Object.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (lookup == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v339 = Object.lookup();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    // goto LABEL_4;
                                                                                                    if (Class.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v341 = new Class[3];
                                                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v341[0] = MethodHandles.Lookup.class;
                                                                                                    if (String.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v341[1] = String.class;
                                                                                                    if (MethodType.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v341[2] = MethodType.class;
                                                                                                    if (MethodType.methodType == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v348 = MethodType.methodType();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (self.findStatic == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v339.findStatic();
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
                                                                                                    v357 = new Class[2];
                                                                                                    v357[0] = Integer.TYPE;
                                                                                                    if (Long.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (Long.TYPE == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v357[1] = Long.TYPE;
                                                                                                    if (MethodType.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v364 = MethodType.methodType();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (Object.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v366 = new Object[3];
                                                                                                    v366[0] = v339;
                                                                                                    v366[1] = "v";
                                                                                                    v366[2] = v364;
                                                                                                    if (InternalUtil.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v521 = InternalUtil.invokeMethodHandle();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (InternalUtil.spreadOf == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v521 = InternalUtil.spreadOf();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v372 = NewGlobalRef(v521);
                                                                                                    v521 = sub_46EF4360ED20(env, 32826, v372);
                                                                                                }
                                                                                                if (Object.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v374 = new Object[2];
                                                                                                if (Integer.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (Integer.valueOf == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v378 = Integer.valueOf();
                                                                                                v374[0] = v378;
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (Long.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (Long.valueOf == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v382 = Long.valueOf();
                                                                                                v374[1] = v382;
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (InternalUtil.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (InternalUtil.invokeSpread == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v386 = InternalUtil.invokeSpread();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (Integer.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (self.intValue == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v494 = v386.intValue();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (jw.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (jw.B == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                jw.B = (int)v494;
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v494 = 15172;
                                                                                                v496.m256i_i64[0] = 0x4653EE32B7A1221A;
                                                                                                v495 = jw.a ^ 0x4653BDA504529621;
                                                                                                if (((int)(NativeSupport.raw(32827, v521))) == 0) {
                                                                                                    if (Object.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (lookup == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v392 = Object.lookup();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    // goto LABEL_4;
                                                                                                    if (Class.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v394 = new Class[3];
                                                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v394[0] = MethodHandles.Lookup.class;
                                                                                                    if (String.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v394[1] = String.class;
                                                                                                    if (MethodType.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v394[2] = MethodType.class;
                                                                                                    if (MethodType.methodType == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v401 = MethodType.methodType();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (self.findStatic == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v392.findStatic();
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
                                                                                                    v410 = new Class[2];
                                                                                                    v410[0] = Integer.TYPE;
                                                                                                    if (Long.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (Long.TYPE == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v410[1] = Long.TYPE;
                                                                                                    if (MethodType.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v417 = MethodType.methodType();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (Object.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v419 = new Object[3];
                                                                                                    v419[0] = v392;
                                                                                                    v419[1] = "v";
                                                                                                    v419[2] = v417;
                                                                                                    if (InternalUtil.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v521 = InternalUtil.invokeMethodHandle();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (InternalUtil.spreadOf == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v521 = InternalUtil.spreadOf();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v425 = NewGlobalRef(v521);
                                                                                                    v521 = sub_46EF4360ED20(env, 32827, v425);
                                                                                                }
                                                                                                if (Object.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v427 = new Object[2];
                                                                                                if (Integer.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (Integer.valueOf == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v431 = Integer.valueOf();
                                                                                                v427[0] = v431;
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (Long.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (Long.valueOf == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v435 = Long.valueOf();
                                                                                                v427[1] = v435;
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (InternalUtil.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (InternalUtil.invokeSpread == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v439 = InternalUtil.invokeSpread();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (Integer.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (self.intValue == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v494 = v439.intValue();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (jw.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (jw.x == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                jw.x = (int)v494;
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (jw.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v445 = new jw();
                                                                                                if (v445 == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v496.m256i_i64[0] = v494;
                                                                                                v496.m256i_i32[2] = 5;
                                                                                                if (v494 == 0) {
                                                                                                    // goto LABEL_503;
                                                                                                }
                                                                                                if ((v496.m256i_i32[2] < v494.length) && (v496.m256i_i32[2] >= 0)) {
                                                                                                    v496.m256i_i64[0] = v494[v285];
                                                                                                    v496.m256i_i32[2] = 0;
                                                                                                    v496.m256i_i64[2] = 0x3FF0000000000000;
                                                                                                    v496.m256i_i32[6] = 0;
                                                                                                    if ((10 < v494.length) && (10 >= 0)) {
                                                                                                        if (v445 == 0) {
                                                                                                            // goto LABEL_503;
                                                                                                        }
                                                                                                        super.<init>(v496);
                                                                                                        jw.d = v445;
                                                                                                        v455 = new jw();
                                                                                                        if (v455 != 0) {
                                                                                                            v496.m256i_i64[0] = v494;
                                                                                                            v496.m256i_i32[2] = 6;
                                                                                                            v456 = jni_558(env);
                                                                                                            if (v496.m256i_i32[2] >= v456) {
                                                                                                                // goto LABEL_506;
                                                                                                            }
                                                                                                            if (v496.m256i_i32[2] < 0) {
                                                                                                                // goto LABEL_506;
                                                                                                            }
                                                                                                            v496.m256i_i64[0] = v494[10];
                                                                                                            v496.m256i_i32[2] = 1;
                                                                                                            v496.m256i_i64[2] = 0x4008000000000000;
                                                                                                            v496.m256i_i32[6] = 0;
                                                                                                            if ((4 >= v494.length) || (4 < 0)) {
                                                                                                                // goto LABEL_506;
                                                                                                            }
                                                                                                            if (v455 == 0) {
                                                                                                                // goto LABEL_503;
                                                                                                            }
                                                                                                            super.<init>(v496);
                                                                                                            jw.v = v455;
                                                                                                            v461 = new jw();
                                                                                                            if (v461 != 0) {
                                                                                                                v496.m256i_i64[0] = v494;
                                                                                                                v496.m256i_i32[2] = 8;
                                                                                                                v462 = jni_558(env);
                                                                                                                if (v496.m256i_i32[2] >= v462) {
                                                                                                                    // goto LABEL_506;
                                                                                                                }
                                                                                                                if (v496.m256i_i32[2] < 0) {
                                                                                                                    // goto LABEL_506;
                                                                                                                }
                                                                                                                v496.m256i_i64[0] = v494[4];
                                                                                                                v496.m256i_i32[2] = 2;
                                                                                                                v496.m256i_i64[2] = 0x3FE0000000000000;
                                                                                                                v496.m256i_i32[6] = 1;
                                                                                                                if ((9 >= v494.length) || (9 < 0)) {
                                                                                                                    // goto LABEL_506;
                                                                                                                }
                                                                                                                if (v461 == 0) {
                                                                                                                    // goto LABEL_503;
                                                                                                                }
                                                                                                                super.<init>(v496);
                                                                                                                jw.M = v461;
                                                                                                                v467 = new jw();
                                                                                                                if (v467 != 0) {
                                                                                                                    v496.m256i_i64[0] = v494;
                                                                                                                    v496.m256i_i32[2] = 2;
                                                                                                                    v468 = jni_558(env);
                                                                                                                    if (v496.m256i_i32[2] >= v468) {
                                                                                                                        // goto LABEL_506;
                                                                                                                    }
                                                                                                                    if (v496.m256i_i32[2] < 0) {
                                                                                                                        // goto LABEL_506;
                                                                                                                    }
                                                                                                                    v496.m256i_i64[0] = v494[9];
                                                                                                                    v496.m256i_i32[2] = 3;
                                                                                                                    v496.m256i_i64[2] = 0x3FE0000000000000;
                                                                                                                    v496.m256i_i32[6] = 0;
                                                                                                                    if ((3 >= v494.length) || (3 < 0)) {
                                                                                                                        // goto LABEL_506;
                                                                                                                    }
                                                                                                                    if (v467 == 0) {
                                                                                                                        // goto LABEL_503;
                                                                                                                    }
                                                                                                                    super.<init>(v496);
                                                                                                                    jw.S = v467;
                                                                                                                    v473 = new jw();
                                                                                                                    if (v473 != 0) {
                                                                                                                        v496.m256i_i64[0] = v494;
                                                                                                                        v496.m256i_i32[2] = 7;
                                                                                                                        v474 = jni_558(env);
                                                                                                                        if (v496.m256i_i32[2] >= v474) {
                                                                                                                            // goto LABEL_506;
                                                                                                                        }
                                                                                                                        if (v496.m256i_i32[2] < 0) {
                                                                                                                            // goto LABEL_506;
                                                                                                                        }
                                                                                                                        v496.m256i_i64[0] = v494[3];
                                                                                                                        v496.m256i_i32[2] = 4;
                                                                                                                        v496.m256i_i64[2] = 0x3FE0000000000000;
                                                                                                                        v496.m256i_i32[6] = 1;
                                                                                                                        if ((0 >= v494.length) || (0 < 0)) {
                                                                                                                            // goto LABEL_506;
                                                                                                                        }
                                                                                                                        if (v473 == 0) {
                                                                                                                            // goto LABEL_503;
                                                                                                                        }
                                                                                                                        super.<init>(v496);
                                                                                                                        jw.H = v473;
                                                                                                                        v479 = new jw();
                                                                                                                        if (v479 != 0) {
                                                                                                                            v496.m256i_i64[0] = v494;
                                                                                                                            v496.m256i_i32[2] = 11;
                                                                                                                            v480 = jni_558(env);
                                                                                                                            if (v496.m256i_i32[2] >= v480) {
                                                                                                                                // goto LABEL_506;
                                                                                                                            }
                                                                                                                            if (v496.m256i_i32[2] < 0) {
                                                                                                                                // goto LABEL_506;
                                                                                                                            }
                                                                                                                            v496.m256i_i64[0] = v494[0];
                                                                                                                            v496.m256i_i32[2] = 5;
                                                                                                                            v496.m256i_i64[2] = 0x4008000000000000;
                                                                                                                            v496.m256i_i32[6] = 0;
                                                                                                                            if ((1 >= v494.length) || (1 < 0)) {
                                                                                                                                // goto LABEL_506;
                                                                                                                            }
                                                                                                                            if (v479 == 0) {
                                                                                                                                // goto LABEL_503;
                                                                                                                            }
                                                                                                                            super.<init>(v496);
                                                                                                                            jw.y = v479;
                                                                                                                            v494 = jw.C();
                                                                                                                            jw.G = v494;
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                }
                                                                                                // goto LABEL_506;
                                                                                            }
                                                                                            if (v276 == 255) {
                                                                                                // goto LABEL_306;
                                                                                            }
                                                                                            ++v276;
                                                                                        }
                                                                                        // label LABEL_306:
                                                                                        v503 = 0;
                                                                                        v507 = v507;
                                                                                        v495 = v501;
                                                                                        v506 = v501 + 8;
                                                                                        v496.m256i_i32[0] = v501 + 8;
                                                                                        if (String.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (self.substring == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v185 == 0) {
                                                                                            // goto LABEL_503;
                                                                                        }
                                                                                        v494 = v185.substring(v495);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (((int)(NativeSupport.raw(32825, v524))) != 0) {
                                                                                        } else {
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            v297 = NativeSupport.newString(stack);
                                                                                            if (self.intern == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v524 = v297.intern();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v299 = NewGlobalRef(v524);
                                                                                            v296 = sub_46EF4360ED20(env, 32825, v299);
                                                                                        }
                                                                                        if (self.getBytes == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v494 == 0) {
                                                                                            // goto LABEL_503;
                                                                                        }
                                                                                        v494 = v494.getBytes(v296);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v495 = v504;
                                                                                        v496.m256i_i64[0] = v494;
                                                                                        v496.m256i_i32[2] = 0;
                                                                                        if (v494 == 0) {
                                                                                            // goto LABEL_503;
                                                                                        }
                                                                                        if (v496.m256i_i32[2] >= v494.length) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        if (v496.m256i_i32[2] < 0) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        v302 = GetPrimitiveArrayCritical(v494, 0);
                                                                                        v496.m256i_i32[0] = *(v302 + v496.m256i_i32[2]);
                                                                                        ReleasePrimitiveArrayCritical(v494, v302, 2);
                                                                                        v496.m256i_i64[0] = ((long)v496.m256i_u32[0]) << 56;
                                                                                        v496.m256i_i64[1] = v494;
                                                                                        v496.m256i_i32[4] = 1;
                                                                                        if (v496.m256i_i32[4] >= v494.length) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        if (v496.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        v304 = GetPrimitiveArrayCritical(v494, 0);
                                                                                        v496.m256i_i32[2] = *(v304 + v496.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v494, v304, 2);
                                                                                        v496.m256i_i64[2] = 2;
                                                                                        v496.m256i_i64[0] = ((long)v496.m256i_u8[8]) << 48;
                                                                                        v496.m256i_i64[1] = v494;
                                                                                        if (v496.m256i_i32[4] >= v494.length) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        if (v496.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        v306 = GetPrimitiveArrayCritical(v494, 0);
                                                                                        v496.m256i_i32[2] = *(v306 + v496.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v494, v306, 2);
                                                                                        v496.m256i_i64[2] = 3;
                                                                                        v496.m256i_i64[0] = ((long)v496.m256i_u8[8]) << 40;
                                                                                        v496.m256i_i64[1] = v494;
                                                                                        if (v496.m256i_i32[4] >= v494.length) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        if (v496.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        v308 = GetPrimitiveArrayCritical(v494, 0);
                                                                                        v496.m256i_i32[2] = *(v308 + v496.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v494, v308, 2);
                                                                                        v496.m256i_i64[2] = 4;
                                                                                        v496.m256i_i64[0] = ((long)v496.m256i_u8[8]) << 32;
                                                                                        v496.m256i_i64[1] = v494;
                                                                                        if (v496.m256i_i32[4] >= v494.length) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        if (v496.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        v310 = GetPrimitiveArrayCritical(v494, 0);
                                                                                        v496.m256i_i32[2] = *(v310 + v496.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v494, v310, 2);
                                                                                        v496.m256i_i64[2] = 5;
                                                                                        v496.m256i_i64[0] = (int)(v496.m256i_i32[2] << 24);
                                                                                        v496.m256i_i64[1] = v494;
                                                                                        if (v496.m256i_i32[4] >= v494.length) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        if (v496.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        v312 = GetPrimitiveArrayCritical(v494, 0);
                                                                                        v496.m256i_i32[2] = *(v312 + v496.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v494, v312, 2);
                                                                                        v496.m256i_i64[2] = 6;
                                                                                        v496.m256i_i64[0] = v496.m256i_u8[8] << 16;
                                                                                        v496.m256i_i64[1] = v494;
                                                                                        if (v496.m256i_i32[4] >= v494.length) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        if (v496.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        v314 = GetPrimitiveArrayCritical(v494, 0);
                                                                                        v496.m256i_i32[2] = *(v314 + v496.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v494, v314, 2);
                                                                                        v496.m256i_i64[2] = 7;
                                                                                        v496.m256i_i64[0] = (int)(v496.m256i_i16[4] << 8);
                                                                                        v496.m256i_i64[1] = v494;
                                                                                        if ((v496.m256i_i32[4] >= v494.length) || (v496.m256i_i32[4] < 0)) {
                                                                                            // goto LABEL_506;
                                                                                        }
                                                                                        v316 = GetPrimitiveArrayCritical(v494, 0);
                                                                                        v496.m256i_i32[2] = *(v316 + v496.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v494, v316, 2);
                                                                                        *v496.m256i_i8 = v496.m256i_u8[8] | ((int)v496.m256i_u64[0]);
                                                                                        *(v496.m256i_u64[1]) = *v496.m256i_i8;
                                                                                        v496.m256i_i64[0] = v496.m256i_i64[2];
                                                                                        v496.m256i_i32[2] = 8;
                                                                                        v496.m256i_i64[1] = new byte[8];
                                                                                        ++v504;
                                                                                        if (v496.m256i_i64[1] == 0) {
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
                                                // goto LABEL_506;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    // label LABEL_503:
                    // goto LABEL_504;
                }
                // label LABEL_506:
                // label LABEL_504:
            }
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
