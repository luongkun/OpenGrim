package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/nv
public class nv {

    private static i9 Y; // La/i9;
    private Rx E; // La/Rx;
    private ST h; // La/ST;
    private NL G; // La/NL;
    private Tn Z; // La/Tn;
    private Da v; // La/Da;
    private j2 S; // La/j2;
    private List a; // Ljava/util/List;
    private wX J; // La/wX;
    private static long b; // J
    private static long[] c; // [J
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public nv(Rx arg0, ST arg1, NL arg2, Tn arg3, Da arg4, j2 arg5) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3d538590  (([Ljava/lang/Object;)Z)
    // lift confidence: low
     boolean Z(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x3, CallStaticObjectMethodA x5, ExceptionCheck x248, ExceptionClear x24, ExceptionOccurred x48, GetArrayLength x4, GetObjectArrayElement x4, GetObjectField x6, GetStaticLongField x1, GetStaticObjectField x52, IsInstanceOf x26, NewGlobalRef x21, NewObjectArray x86, NewStringUTF x42, PopLocalFrame x2, SetObjectArrayElement x250, SetObjectField x2, Throw x9, ThrowNew x15
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef3d546ff0  (([Ljava/lang/Object;)V)
    // lift confidence: high
     void I(Object[] arg0) {
        if (self.a != 0) {
            self.a.clear();
            self.J = 0;
        }
    }

    private void a(Object[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef3d5472b0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean f(Object[] arg0) {
            byte v17;
            long v20;
            long v24;
            long v26;
            long v31;
            long v32;
            long v36;
            long v38;
            long v43;
            long v44;
            long v48;
            long v49;
            long v54;
            long v66;
            int v74;
            int v76;
            long v80;
            long v83;
            long v88;
            long v92;
            long v98;
            long v101;
            long v103;
            long v109;
            long v112;
            long v115;
            long v120;
            long v126;
            long v129;
            long v137;
            long v139;
            long v143;
            long v148;
            long v149;
            long v161;
            long v162;
            long v171;
            long v173;
            long v180;
            long v185;
            long v194;
            long v196;
            long v202;
            long v204;
            long v209;
            long v210;
            long v214;
            long v219;
            long v228;
            long v229;
            long v232;
            long v235;
            long v237;
            long v238;
            long v241;
            long v245;
            long v247;
            long v253;
            long v254;
            long v259;
            long v261;
            long v264;
            long v266;
            long v272;
            long v274;
            long v275;
            long v280;
            long v282;
            long v283;
            long v286;
            long v290;
            long v292;
            long v298;
            long v299;
            long v304;
            long v306;
            long v309;
            long v311;
            long v317;
            long v318;
            long v322;
            long v324;
            long v331;
            long v336;
            long v345;
            long v347;
            long v353;
            long v356;
            long v358;
            long v364;
            long v365;
            long v369;
            long v370;
            long v374;
            long v376;
            long v383;
            long v388;
            long v397;
            long v399;
            long v406;
            long v411;
            long v412;
            long v416;
            long v417;
            long v419;
            long v421;
            long v427;
            long v428;
            long v432;
            long v434;
            long v436;
            long v438;
            long v447;
            long v449;
            long v454;
            Object[] v455 = new Object[9];
            long v456;
            long v457;
            long v459;

        if (arg0 == 0) {
            // label LABEL_77:
            // goto LABEL_78;
        }
        if (arg0.length <= 3) {
            // label LABEL_3:
            // goto LABEL_78;
        }
        if ((arg0[3] instanceof wX) == 0) {
            // goto LABEL_81;
        }
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        if ((arg0[1] instanceof tt) == 0) {
            // goto LABEL_81;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof bf) == 0) {
            // label LABEL_81:
            // label LABEL_82:
            // label LABEL_78:
            // goto LABEL_79;
        }
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        v17 = arg0[2] instanceof Long;
        if (v17 == 0) {
            // goto LABEL_82;
        }
        if (arg0[2] == 0) {
            // goto LABEL_77;
        }
        v20 = arg0[2].longValue();
        v24 = nv.b ^ v20;
        if (((int)(NativeSupport.raw(27156, v454))) == 0) {
            v459 = Object.lookup();
            return false;
            v80 = new Class[3];
            v83 = env;
            NativeSupport.raw(a1, v80, 0, MethodHandles.Lookup.class);
            v80[1] = String.class;
            v80[2] = MethodType.class;
            v88 = MethodType.methodType();
            v459 = v459.findStatic();
            return false;
            v92 = new Class[2];
            v98 = GetStaticObjectField(Long.class);
            v92[0] = v98;
            v92[1] = Long.TYPE;
            v101 = MethodType.methodType();
            v103 = new Object[3];
            v103[0] = v459;
            v103[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
            v103[2] = v101;
            v454 = InternalUtil.invokeMethodHandle();
            v454 = InternalUtil.spreadOf();
            v109 = NewGlobalRef(v454);
            v454 = sub_46EF4360ED20(a1, 27156, v109);
        }
        v26 = new Object[2];
        v31 = Long.valueOf();
        v26[0] = v31;
        v32 = Long.valueOf();
        v26[1] = v32;
        v36 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(27157, v454))) == 0) {
            v459 = Object.lookup();
            return false;
            v112 = new Class[3];
            v115 = env;
            NativeSupport.raw(a1, v112, 0, MethodHandles.Lookup.class);
            v112[1] = String.class;
            v112[2] = MethodType.class;
            v120 = MethodType.methodType();
            v457 = v459.findStatic();
            return false;
            v126 = new Class[3];
            v129 = env;
            NativeSupport.raw(a1, v126, 0, Object.class);
            v126[1] = Long.TYPE;
            v126[2] = Long.TYPE;
            v137 = MethodType.methodType();
            v139 = new Object[3];
            v139[0] = v459;
            v139[1] = "\u00c2";
            v139[2] = v137;
            v454 = InternalUtil.invokeMethodHandle();
            v454 = InternalUtil.spreadOf();
            v143 = NewGlobalRef(v454);
            v454 = sub_46EF4360ED20(a1, 27157, v143);
        }
        v38 = new Object[3];
        v38[0] = arg0[3];
        v43 = Long.valueOf();
        v38[1] = v43;
        v44 = Long.valueOf();
        v38[2] = v44;
        v48 = InternalUtil.invokeSpread();
        v49 = v24 ^ 0x22DE67944D03;
        return false;
        v54 = Long.valueOf();
        // [invalid target] v24 ^ 0x22DE67944D03[0] = /*value unresolved*/ null;
        if (arg0[3] == 0) {
            // goto LABEL_77;
        }
        arg0[3][0] = /*value unresolved*/ null;
        if (arg0[1] == 0) {
            // goto LABEL_77;
        }
        arg0[1][0] = /*value unresolved*/ null;
        if (arg0[0] == 0) {
            // goto LABEL_77;
        }
        arg0[0][0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_77;
        }
        v456 = self.c(arg0[0]);
        v66 = Long.valueOf(v49);
        v49[0] = /*value unresolved*/ null;
        if (v48 == 0) {
            // goto LABEL_77;
        }
        v48[0] = /*value unresolved*/ null;
        if (arg0[1] == 0) {
            // goto LABEL_77;
        }
        arg0[1][0] = /*value unresolved*/ null;
        if (arg0[0] == 0) {
            // goto LABEL_77;
        }
        arg0[0][0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_77;
        }
        v457 = v24 ^ 0x685AB6E82050;
        v74 = self.c(arg0[0]);
        if (v36 != 0) {
            // goto LABEL_158;
        }
        if (((int)v456) != 0) {
        } else {
            v76 = self.c(arg0[0]);
            if (v24 > 0) {
                if (((int)(self.c(arg0[0]))) == 0) {
                    return false;
                }
            }
        }
        if (v456 != 0) {
            // goto LABEL_157;
        }
        if (Object.class == 0) {
            // goto LABEL_232;
        }
        // goto LABEL_232;
        if (Long.class == 0) {
            // goto LABEL_232;
        }
        if (Long.class == 0) {
            // goto LABEL_232;
        }
        v148 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_267;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_232;
        }
        v149 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+4);
        v457[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_232;
        }
        if (arg0[3] == 0) {
            // goto LABEL_230;
        }
        arg0[3][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // label LABEL_232:
            v229 = NativeSupport.exceptionOccurred();
            // goto LABEL_233;
        }
        if (arg0[0] == 0) {
            // label LABEL_230:
            v228 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_232;
            v229 = NativeSupport.raw(a1);
            // label LABEL_233:
            v232 = env;
            if (Pl.class == 0) {
                // goto LABEL_356;
            }
            if ((NativeSupport.raw(a1, v229, Pl.class)) == 0) {
                if ((v229 instanceof Pl) == 0) {
                    // goto LABEL_435;
                }
                // label LABEL_426:
                // goto LABEL_312;
            }
            if (((int)(NativeSupport.raw(27162, v454))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_423;
                }
                if (lookup == 0) {
                    // goto LABEL_423;
                }
                v235 = Object.lookup();
                // goto LABEL_423;
                v237 = env;
                if (Class.class == 0) {
                    // goto LABEL_355;
                }
                v238 = NativeSupport.raw(a1, 3, Class.class, 0);
                v237 = env;
                // label LABEL_355:
                v318 = NativeSupport.raw(a1);
                // goto LABEL_424;
                NativeSupport.raw(a1, v238, 2, v241);
                if (methodType == 0) {
                    // goto LABEL_423;
                }
                v245 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_423;
                }
                // goto LABEL_423;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_423;
                }
                v247 = env;
                if (self.findStatic == 0) {
                    v318 = NativeSupport.raw(a1);
                    // label LABEL_424:
                    v436 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_434;
                    }
                    if ((NativeSupport.raw(a1, v318, Pl.class)) == 0) {
                        // goto LABEL_435;
                    }
                    // goto LABEL_426;
                }
                v447 = NativeSupport.raw(a1, aBxes);
                v235.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_423:
                    v318 = NativeSupport.exceptionOccurred();
                    // goto LABEL_424;
                }
                if (Pl.class == 0) {
                    // label LABEL_358:
                    NativeSupport.exceptionOccurred();
                    // goto LABEL_359;
                }
                v253 = env;
                if (Class.class == 0) {
                    // goto LABEL_266;
                }
                v254 = NativeSupport.raw(a1, 3, Class.class, 0, v447, v245, MethodHandles.Lookup.class);
                v253 = env;
                if (Object.class == 0) {
                    // goto LABEL_266;
                }
                NativeSupport.raw(a1, v254, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_263;
                }
                v259 = env;
                if (Long.TYPE == 0) {
                    v272 = NativeSupport.raw(a1);
                    // goto LABEL_310;
                }
                v261 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v254[1] = v261;
                v254[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_263;
                }
                v264 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_263;
                }
                v253 = env;
                if (Object.class == 0) {
                    // label LABEL_266:
                    v272 = NativeSupport.raw(a1);
                    // goto LABEL_310;
                }
                v266 = NativeSupport.raw(a1, 3, Object.class, 0, v254);
                v266[0] = v235;
                v266[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                v266[2] = v264;
                // label LABEL_263:
                v272 = NativeSupport.exceptionOccurred();
                // label LABEL_310:
                if ((v272 instanceof Pl) == 0) {
                    // goto LABEL_427;
                }
                // label LABEL_312:
                if (((int)(NativeSupport.raw(27163, v454))) != 0) {
                    // goto LABEL_393;
                }
                v322 = Object.lookup();
                return false;
                v324 = new Class[3];
                v324[0] = MethodHandles.Lookup.class;
                v324[1] = String.class;
                v324[2] = MethodType.class;
                v331 = MethodType.methodType();
                return false;
                v322.findStatic();
                return false;
                v336 = new Class[3];
                v336[0] = Object.class;
                v336[1] = Long.TYPE;
                v336[2] = Long.TYPE;
                v345 = MethodType.methodType();
                v347 = new Object[3];
                v347[0] = v322;
                v347[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                v347[2] = v345;
                v454 = InternalUtil.invokeMethodHandle();
                v454 = InternalUtil.spreadOf();
                v353 = NewGlobalRef(v454);
                // goto LABEL_392;
                v356 = NewGlobalRef(v454);
                v454 = sub_46EF4360ED20(a1, 27162, v356);
            }
            v237 = env;
            v358 = NativeSupport.raw(a1, 3, Object.class, 0);
            v358[0] = v272;
            v364 = Long.valueOf();
            v358[1] = v364;
            v365 = Long.valueOf();
            v358[2] = v365;
            v369 = InternalUtil.invokeSpread();
            if (v369 != 0) {
                Throw();
            } else {
                v434 = env;
                if (NullPointerException.class == 0) {
                    v318 = NativeSupport.raw(a1);
                    // goto LABEL_424;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_423;
            // goto LABEL_355;
        }
        arg0[0][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_232;
        }
        if (nv.class == 0) {
            // goto LABEL_232;
        }
        if (nv.class == 0) {
            // goto LABEL_232;
        }
        v148 = env;
        if (nv.s == 0) {
            // label LABEL_267:
            v229 = NativeSupport.raw(a1);
            // goto LABEL_233;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_232;
        }
        if (v24 >= 0xDAFB65D80C3E8912) {
            if (((int)(NativeSupport.raw(a1, nv.class, nv.s, stack))) == 0) {
                return false;
            }
            // label LABEL_157:
        }
        // label LABEL_158:
        if ((v24 <= 0) || (v36 != 0)) {
            return false;
        }
        if (((int)v74) != 0) {
            // goto LABEL_178;
        }
        v74 = (long)arg0[0];
        if (v24 == 1) {
            // goto LABEL_224;
        }
        if (Object.class == 0) {
            // goto LABEL_270;
        }
        // goto LABEL_270;
        if (Long.class == 0) {
            // goto LABEL_270;
        }
        if (Long.class == 0) {
            // goto LABEL_270;
        }
        v161 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_305;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_270;
        }
        v162 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+4);
        v457[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_270;
        }
        if (v48 == 0) {
            // goto LABEL_268;
        }
        v48[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // label LABEL_270:
            v275 = NativeSupport.exceptionOccurred();
            // goto LABEL_271;
        }
        if (v74 == 0) {
            // label LABEL_268:
            v274 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_270;
            v275 = NativeSupport.raw(a1);
            // label LABEL_271:
            v232 = env;
            if ((NativeSupport.raw(a1, v275, Pl.class)) == 0) {
                if ((v275 instanceof Pl) != 0) {
                    // label LABEL_433:
                    // goto LABEL_363;
                }
                // label LABEL_435:
                v417 = env;
                // goto LABEL_436;
            }
            if (((int)(NativeSupport.raw(27166, v454))) != 0) {
                // label LABEL_407:
                v282 = env;
                v421 = NativeSupport.raw(a1, 3, Object.class, 0);
                v421[0] = v275;
                v427 = Long.valueOf();
                v421[1] = v427;
                v428 = Long.valueOf();
                v421[2] = v428;
                v432 = InternalUtil.invokeSpread();
                if (v432 != 0) {
                    Throw();
                } else {
                    v438 = env;
                    if (NullPointerException.class == 0) {
                        v370 = NativeSupport.raw(a1);
                        // label LABEL_431:
                        v436 = env;
                        if ((NativeSupport.raw(a1, v370, Pl.class)) != 0) {
                            // goto LABEL_433;
                        }
                        // goto LABEL_435;
                        // label LABEL_434:
                        NativeSupport.raw(a1);
                        // goto LABEL_435;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // label LABEL_430:
                v370 = NativeSupport.exceptionOccurred();
                // goto LABEL_431;
                // goto LABEL_420;
            }
            if (Object.class == 0) {
                // goto LABEL_430;
            }
            if (lookup == 0) {
                // goto LABEL_430;
            }
            v280 = Object.lookup();
            // goto LABEL_430;
            v282 = env;
            if (Class.class == 0) {
                // goto LABEL_420;
            }
            v283 = NativeSupport.raw(a1, 3, Class.class, 0);
            v282 = env;
            // label LABEL_420:
            v370 = NativeSupport.raw(a1);
            // goto LABEL_431;
            NativeSupport.raw(a1, v283, 2, v286);
            if (methodType == 0) {
                // goto LABEL_430;
            }
            v290 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_430;
            }
            // goto LABEL_430;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_430;
            }
            v292 = env;
            if (self.findStatic == 0) {
                v370 = NativeSupport.raw(a1);
                // goto LABEL_431;
            }
            v449 = NativeSupport.raw(a1, aBxes);
            v280.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_430;
            }
            v298 = env;
            v299 = NativeSupport.raw(a1, 3, Class.class, 0, v449, v290, MethodHandles.Lookup.class);
            v298 = env;
            NativeSupport.raw(a1, v299, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_301:
                v317 = NativeSupport.exceptionOccurred();
                // goto LABEL_361;
            }
            v304 = env;
            if (Long.TYPE == 0) {
                v317 = NativeSupport.raw(a1);
                // label LABEL_361:
                if ((v317 instanceof Pl) != 0) {
                    // label LABEL_363:
                    if (((int)(NativeSupport.raw(27167, v454))) == 0) {
                        v374 = Object.lookup();
                        return false;
                        v376 = new Class[3];
                        v376[0] = MethodHandles.Lookup.class;
                        v376[1] = String.class;
                        v376[2] = MethodType.class;
                        v383 = MethodType.methodType();
                        return false;
                        v374.findStatic();
                        return false;
                        v388 = new Class[3];
                        v388[0] = Object.class;
                        v388[1] = Long.TYPE;
                        v388[2] = Long.TYPE;
                        v397 = MethodType.methodType();
                        v399 = new Object[3];
                        v399[0] = v374;
                        v399[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                        v399[2] = v397;
                        v454 = InternalUtil.invokeMethodHandle();
                        v454 = InternalUtil.spreadOf();
                        v353 = NewGlobalRef(v454);
                        // label LABEL_392:
                        v454 = sub_46EF4360ED20(a1, 27167, v353);
                    }
                    // label LABEL_393:
                    v406 = new Object[3];
                    v406[0] = v317;
                    v411 = Long.valueOf();
                    v406[1] = v411;
                    v412 = Long.valueOf();
                    v406[2] = v412;
                    v416 = InternalUtil.invokeSpread();
                    if (v416 == 0) {
                        // goto LABEL_404;
                    }
                    v417 = env;
                    // label LABEL_436:
                    NativeSupport.raw(a1);
                    return false;
                }
                // label LABEL_427:
                v417 = env;
                // goto LABEL_436;
            }
            v306 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v299[1] = v306;
            v299[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_301;
            }
            v309 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            v298 = env;
            v311 = NativeSupport.raw(a1, 3, Object.class, 0, v299);
            v311[0] = v280;
            v311[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
            v311[2] = v309;
            if (InternalUtil.class == 0) {
                // goto LABEL_301;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_301;
            }
            v454 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_301;
            }
            v454 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            v419 = NewGlobalRef(v454);
            v454 = sub_46EF4360ED20(a1, 27166, v419);
            // goto LABEL_407;
            v317 = NativeSupport.raw(a1);
            // goto LABEL_361;
            // goto LABEL_358;
            // label LABEL_356:
            NativeSupport.raw(a1);
            // label LABEL_359:
            // goto LABEL_435;
        }
        v74[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_270;
        }
        if (nv.class == 0) {
            // goto LABEL_270;
        }
        if (nv.class == 0) {
            // goto LABEL_270;
        }
        v161 = env;
        if (nv.s == 0) {
            // label LABEL_305:
            v275 = NativeSupport.raw(a1);
            // goto LABEL_271;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_270;
        }
        if (((int)(NativeSupport.raw(a1, nv.class, nv.s, stack))) == 0) {
            return false;
        }
        // label LABEL_178:
        if (((int)(NativeSupport.raw(27168, v454))) == 0) {
            v171 = Object.lookup();
            return false;
            v173 = new Class[3];
            v173[0] = MethodHandles.Lookup.class;
            v173[1] = String.class;
            v173[2] = MethodType.class;
            v180 = MethodType.methodType();
            return false;
            v171.findStatic();
            return false;
            v185 = new Class[3];
            v185[0] = Object.class;
            v185[1] = Long.TYPE;
            v185[2] = Long.TYPE;
            v194 = MethodType.methodType();
            v196 = new Object[3];
            v196[0] = v171;
            v196[1] = "\u00c2";
            v196[2] = v194;
            v454 = InternalUtil.invokeMethodHandle();
            v454 = InternalUtil.spreadOf();
            v202 = NewGlobalRef(v454);
            v454 = sub_46EF4360ED20(a1, 27168, v202);
        }
        v204 = new Object[3];
        v204[0] = arg0[3];
        v209 = Long.valueOf();
        v204[1] = v209;
        v210 = Long.valueOf();
        v204[2] = v210;
        v214 = InternalUtil.invokeSpread();
        v219 = Long.valueOf(v457);
        v457[0] = /*value unresolved*/ null;
        if (v214 == 0) {
            // goto LABEL_404;
        }
        v214[0] = /*value unresolved*/ null;
        // label LABEL_224:
        if (arg0[0] != 0) {
            arg0[0][0] = /*value unresolved*/ null;
            return false;
        }
        // label LABEL_404:
        // label LABEL_79:
    }

    // native EA: 0x46ef3d54c600  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean I(Object[] arg0) {
            byte v13;
            long v17;
            long v27;
            long v29;
            long v34;
            long v35;
            long v39;
            long v42;
            long v43;
            long v49;
            long v50;
            long v54;
            long v55;
            long v60;
            long v72;
            long v73;
            long v82;
            long v84;
            long v87;
            long v93;
            long v96;
            long v102;
            long v105;
            long v107;
            long v113;
            long v115;
            long v116;
            long v118;
            long v124;
            long v128;
            long v131;
            long v136;
            long v139;
            long v142;
            long v144;
            long v150;
            long v153;
            long v155;
            long v156;
            long v162;
            long v163;
            long v167;
            long v169;
            long v170;
            long v172;
            long v179;
            long v181;
            long v187;
            long v188;
            long v193;
            long v195;
            long v198;
            long v199;
            long v203;
            long v204;
            long v210;
            long v211;
            long v215;
            long v217;
            long v218;
            byte v220;
            long v221;
            long v223;
            long v224;
            long v227;
            long v231;
            long v233;
            long v239;
            long v240;
            long v245;
            long v247;
            long v250;
            long v251;
            long v253;
            long v255;
            long v258;
            long v263;
            long v264;
            long v268;
            long v269;
            long v273;
            long v275;
            long v282;
            long v287;
            long v296;
            long v298;
            long v304;
            long v307;
            long v313;
            long v317;
            long v323;
            long v326;
            long v328;
            long v330;
            long v335;
            long v337;
            long v339;
            long v343;
            Object[] v344 = new Object[7];
            long v345;
            long v346;
            long v347;

        if (arg0 == 0) {
            // goto LABEL_255;
        }
        if (arg0.length <= 3) {
            // label LABEL_3:
            // goto LABEL_256;
        }
        if ((arg0[3] instanceof wX) == 0) {
            // goto LABEL_85;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v13 = arg0[0] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_86;
        }
        if (arg0[0] == 0) {
            // goto LABEL_255;
        }
        v17 = arg0[0].longValue();
        if (arg0 == 0) {
            // goto LABEL_255;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[1] instanceof bf) == 0) {
            // label LABEL_85:
            // label LABEL_86:
            // goto LABEL_256;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[2] instanceof tt) == 0) {
            // goto LABEL_85;
        }
        v27 = nv.b ^ v17;
        if (((int)(NativeSupport.raw(27171, v345))) == 0) {
            v82 = Object.lookup();
            return false;
            v84 = new Class[3];
            v87 = env;
            NativeSupport.raw(a1, v84, 0, MethodHandles.Lookup.class);
            v84[1] = String.class;
            v84[2] = MethodType.class;
            v93 = MethodType.methodType();
            v346 = v82.findStatic();
            return false;
            v96 = new Class[2];
            v102 = GetStaticObjectField(Long.class);
            v96[0] = v102;
            v96[1] = Long.TYPE;
            v105 = MethodType.methodType();
            v107 = new Object[3];
            v107[0] = v82;
            v107[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
            v107[2] = v105;
            v345 = InternalUtil.invokeMethodHandle();
            v345 = InternalUtil.spreadOf();
            v113 = NewGlobalRef(v345);
            v345 = sub_46EF4360ED20(a1, 27171, v113);
        }
        v29 = new Object[2];
        v34 = Long.valueOf();
        v29[0] = v34;
        v35 = Long.valueOf();
        v29[1] = v35;
        v39 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(27172, v345))) != 0) {
            // label LABEL_37:
            v42 = env;
            v43 = NativeSupport.raw(a1, 3, Object.class, 0, v29);
            v43[0] = arg0[3];
            if (Long.class == 0) {
                // goto LABEL_117;
            }
            if (Long.class == 0) {
                // goto LABEL_117;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_117;
            }
            v49 = Long.valueOf();
            v43[1] = v49;
            if (NativeSupport.hasException()) {
                // goto LABEL_117;
            }
            v50 = Long.valueOf();
            v43[2] = v50;
            if (NativeSupport.hasException()) {
                // goto LABEL_117;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_117;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_117;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_117;
            }
            v54 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_117;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_117;
            }
            v55 = v27 ^ 0x3069C3B4A2DE;
            if (Object.class == 0) {
                // goto LABEL_117;
            }
            // goto LABEL_117;
            if (Long.class == 0) {
                // goto LABEL_117;
            }
            if (Long.class == 0) {
                // goto LABEL_117;
            }
            v42 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_117;
            }
            v60 = NativeSupport.raw(a1, Long.class, Long.valueOf);
        // [invalid target] v27 ^ 0x3069C3B4A2DE[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_117;
            }
            if (v54 == 0) {
                // goto LABEL_293;
            }
            v54[0] = /*value unresolved*/ null;
            if (arg0[2] == 0) {
                // goto LABEL_293;
            }
            arg0[2][0] = /*value unresolved*/ null;
            if (arg0[1] != 0) {
                arg0[1][0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_117;
                }
                if (nv.class == 0) {
                    // goto LABEL_117;
                }
                if (self.y == 0) {
                    // goto LABEL_117;
                }
                v343 = self.y(arg0[1]);
                if ((v39 != 0) || (((int)v343) != 0)) {
                    return false;
                }
                v72 = env;
                if (Long.valueOf == 0) {
                    v326 = NativeSupport.raw(a1);
                    // label LABEL_323:
                    v330 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_236;
                    }
                    if ((NativeSupport.raw(a1, v326, Pl.class)) == 0) {
                        v220 = v326 instanceof Pl;
                        // label LABEL_207:
                        if (v220 == 0) {
                            // goto LABEL_260;
                        }
                        // goto LABEL_242;
                    }
                    // goto LABEL_186;
                }
                v73 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+5);
                v55[0] = /*value unresolved*/ null;
                if (arg0[3] == 0) {
                    // goto LABEL_319;
                }
                arg0[3][0] = /*value unresolved*/ null;
                if (arg0[2] == 0) {
                    // goto LABEL_319;
                }
                arg0[2][0] = /*value unresolved*/ null;
                if (arg0[1] == 0) {
                    // goto LABEL_319;
                }
                arg0[1][0] = /*value unresolved*/ null;
                v343 = self.y(arg0[1]);
                return false;
                // goto LABEL_321;
                // label LABEL_319:
                v328 = env;
                if (NullPointerException.class == 0) {
                    v326 = NativeSupport.raw(a1);
                    // goto LABEL_323;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_321:
                v326 = NativeSupport.exceptionOccurred();
                // goto LABEL_323;
                // goto LABEL_117;
            }
            // label LABEL_293:
            v136 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_117;
            // goto LABEL_295;
            // label LABEL_117:
            v116 = NativeSupport.exceptionOccurred();
            // goto LABEL_144;
            // label LABEL_143:
            v116 = NativeSupport.raw(a1);
            // goto LABEL_144;
        }
        if (Object.class == 0) {
            // goto LABEL_117;
        }
        if (lookup == 0) {
            // goto LABEL_117;
        }
        v115 = Object.lookup();
        // goto LABEL_117;
        v42 = env;
        if (Class.class == 0) {
            // goto LABEL_143;
        }
        v118 = NativeSupport.raw(a1, 3, Class.class, 0);
        v42 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_143;
        }
        NativeSupport.raw(a1, v118, 0, MethodHandles.Lookup.class);
        v42 = env;
        if (String.class == 0) {
            // goto LABEL_143;
        }
        NativeSupport.raw(a1, v118, 1, String.class);
        v42 = env;
        if (MethodType.class == 0) {
            // goto LABEL_143;
        }
        NativeSupport.raw(a1, v118, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_117;
        }
        v124 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_117;
        }
        if (nv.class == 0) {
            // goto LABEL_117;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_117;
        }
        v128 = env;
        if (self.findStatic == 0) {
            v116 = NativeSupport.raw(a1);
            // goto LABEL_144;
        }
        v335 = NativeSupport.raw(a1, aBxes);
        v347 = v115.findStatic();
        // goto LABEL_117;
        v42 = env;
        if (Class.class == 0) {
            // goto LABEL_143;
        }
        v131 = NativeSupport.raw(a1, 3, Class.class, 0, v335, v124);
        v42 = env;
        if (Object.class == 0) {
            // goto LABEL_143;
        }
        NativeSupport.raw(a1, v131, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_117;
        }
        v136 = env;
        v139 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v131[1] = v139;
        v131[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_117;
        }
        v142 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_117;
        }
        v42 = env;
        if (Object.class == 0) {
            // goto LABEL_143;
        }
        v144 = NativeSupport.raw(a1, 3, Object.class, 0, v131);
        v144[0] = v115;
        v144[1] = "\u00c2";
        v144[2] = v142;
        if (InternalUtil.class == 0) {
            // goto LABEL_117;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_117;
        }
        v345 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_117;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_117;
        }
        v345 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_117;
        }
        v150 = NewGlobalRef(v345);
        v345 = sub_46EF4360ED20(a1, 27172, v150);
        // goto LABEL_37;
        // label LABEL_295:
        v116 = NativeSupport.raw(a1);
        // label LABEL_144:
        v153 = env;
        if (Pl.class == 0) {
            // goto LABEL_259;
        }
        if ((NativeSupport.raw(a1, v116, Pl.class)) == 0) {
            // goto LABEL_260;
        }
        if (((int)(NativeSupport.raw(27173, v345))) != 0) {
            // label LABEL_147:
            v155 = env;
            v156 = NativeSupport.raw(a1, 3, Object.class, 0);
            v156[0] = v116;
            if (Long.class == 0) {
                // goto LABEL_163;
            }
            if (Long.class == 0) {
                // goto LABEL_163;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_163;
            }
            v162 = Long.valueOf();
            v156[1] = v162;
            if (NativeSupport.hasException()) {
                // goto LABEL_163;
            }
            v163 = Long.valueOf();
            v156[2] = v163;
            if (NativeSupport.hasException()) {
                // goto LABEL_163;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_163;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_163;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_163;
            }
            v167 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_163;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_163;
            }
            if (v167 != 0) {
                Throw();
                // label LABEL_163:
                v170 = NativeSupport.exceptionOccurred();
                // goto LABEL_184;
            }
            v253 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_163;
            v170 = NativeSupport.raw(a1);
            // label LABEL_184:
            v153 = env;
            if ((NativeSupport.raw(a1, v170, Pl.class)) != 0) {
                // label LABEL_186:
                // goto LABEL_187;
            }
            // label LABEL_260:
            v269 = env;
            // goto LABEL_261;
            // label LABEL_259:
            NativeSupport.raw(a1);
            // goto LABEL_260;
            // label LABEL_183:
            v170 = NativeSupport.raw(a1);
            // goto LABEL_184;
        }
        if (Object.class == 0) {
            // goto LABEL_163;
        }
        if (lookup == 0) {
            // goto LABEL_163;
        }
        v169 = Object.lookup();
        // goto LABEL_163;
        v155 = env;
        if (Class.class == 0) {
            // goto LABEL_183;
        }
        v172 = NativeSupport.raw(a1, 3, Class.class, 0);
        v155 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_183;
        }
        NativeSupport.raw(a1, v172, 0, MethodHandles.Lookup.class);
        v155 = env;
        if (String.class == 0) {
            // goto LABEL_183;
        }
        NativeSupport.raw(a1, v172, 1, String.class);
        v155 = env;
        if (MethodType.class == 0) {
            // goto LABEL_183;
        }
        NativeSupport.raw(a1, v172, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_163;
        }
        v179 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_163;
        }
        // goto LABEL_163;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_163;
        }
        v181 = env;
        if (self.findStatic == 0) {
            v170 = NativeSupport.raw(a1);
            // goto LABEL_184;
        }
        v337 = NativeSupport.raw(a1, aBxes);
        v169.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_163;
        }
        if (Pl.class == 0) {
            // label LABEL_235:
            NativeSupport.exceptionOccurred();
            // label LABEL_236:
            // goto LABEL_260;
        }
        v187 = env;
        if (Class.class == 0) {
            // goto LABEL_303;
        }
        v188 = NativeSupport.raw(a1, 3, Class.class, 0, v337, v179);
        v187 = env;
        if (Object.class == 0) {
            // goto LABEL_303;
        }
        NativeSupport.raw(a1, v188, 0, Object.class);
        v193 = env;
        if (Long.TYPE == 0) {
            v199 = NativeSupport.raw(a1);
            // goto LABEL_304;
        }
        v195 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v188[1] = v195;
        v188[2] = Long.TYPE;
        v198 = MethodType.methodType();
        v187 = env;
        v307 = NativeSupport.raw(a1, 3, Object.class, 0, v188);
        v307[0] = v169;
        v307[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
        v307[2] = v198;
        v345 = InternalUtil.invokeMethodHandle();
        v345 = InternalUtil.spreadOf();
        v313 = NewGlobalRef(v345);
        v345 = sub_46EF4360ED20(a1, 27173, v313);
        // goto LABEL_147;
        // goto LABEL_182;
        // label LABEL_303:
        v199 = NativeSupport.raw(a1);
        // goto LABEL_304;
        // label LABEL_182:
        v199 = NativeSupport.exceptionOccurred();
        // label LABEL_304:
        if ((v199 instanceof Pl) == 0) {
            // goto LABEL_317;
        }
        // label LABEL_187:
        if (((int)(NativeSupport.raw(27174, v345))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_204;
            }
            if (lookup == 0) {
                // goto LABEL_204;
            }
            v217 = Object.lookup();
            // goto LABEL_204;
            v223 = env;
            if (Class.class == 0) {
                // goto LABEL_229;
            }
            v224 = NativeSupport.raw(a1, 3, Class.class, 0);
            v223 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_229;
            }
            NativeSupport.raw(a1, v224, 0, MethodHandles.Lookup.class);
            v223 = env;
            NativeSupport.raw(a1, v224, 2, v227);
            if (methodType == 0) {
                // goto LABEL_204;
            }
            v231 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_204;
            }
            // goto LABEL_204;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_204;
            }
            v233 = env;
            v339 = NativeSupport.raw(a1, aBxes);
            v217.findStatic();
            v239 = env;
            v240 = NativeSupport.raw(a1, 3, Class.class, 0, v339, v231);
            v239 = env;
            NativeSupport.raw(a1, v240, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_228:
                v251 = NativeSupport.exceptionOccurred();
                // goto LABEL_315;
            }
            v245 = env;
            if (Long.TYPE == 0) {
                v251 = NativeSupport.raw(a1);
                // goto LABEL_315;
            }
            v247 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v240[1] = v247;
            v240[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_228;
            }
            v250 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_228;
            }
            v239 = env;
            v317 = NativeSupport.raw(a1, 3, Object.class, 0, v240);
            v317[0] = v217;
            v317[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
            v317[2] = v250;
            v345 = InternalUtil.invokeMethodHandle();
            v345 = InternalUtil.spreadOf();
            v323 = NewGlobalRef(v345);
            v345 = sub_46EF4360ED20(a1, 27174, v323);
            // goto LABEL_188;
            // goto LABEL_228;
            v251 = NativeSupport.raw(a1);
            // label LABEL_315:
            if ((v251 instanceof Pl) != 0) {
                // goto LABEL_243;
            }
            // label LABEL_317:
            v269 = env;
            // goto LABEL_261;
            // goto LABEL_235;
            // label LABEL_204:
            v218 = NativeSupport.exceptionOccurred();
            // goto LABEL_205;
            v218 = NativeSupport.raw(a1);
            // label LABEL_205:
            v153 = env;
            v220 = NativeSupport.raw(a1, v218, Pl.class);
            // goto LABEL_207;
            // goto LABEL_259;
        }
        // label LABEL_188:
        v203 = env;
        if (Object.class == 0) {
            v221 = NativeSupport.raw(a1);
            // goto LABEL_240;
        }
        v204 = NativeSupport.raw(a1, 3, Object.class, 0);
        v204[0] = v251;
        if (Long.class == 0) {
            // goto LABEL_239;
        }
        if (Long.class == 0) {
            // goto LABEL_239;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_239;
        }
        v210 = Long.valueOf();
        v204[1] = v210;
        if (NativeSupport.hasException()) {
            // goto LABEL_204;
        }
        v211 = Long.valueOf();
        v204[2] = v211;
        if (NativeSupport.hasException()) {
            // goto LABEL_204;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_239;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_239;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_239;
        }
        v215 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_204;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_239:
            v221 = NativeSupport.exceptionOccurred();
            // goto LABEL_240;
        }
        if (v215 != 0) {
            Throw();
            // goto LABEL_239;
        }
        v255 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_239;
        v221 = NativeSupport.raw(a1);
        // label LABEL_240:
        v153 = env;
        if (Pl.class == 0) {
            // goto LABEL_259;
        }
        if ((NativeSupport.raw(a1, v221, Pl.class)) == 0) {
            // goto LABEL_260;
        }
        // label LABEL_242:
        // label LABEL_243:
        if (((int)(NativeSupport.raw(27175, v345))) == 0) {
            v273 = Object.lookup();
            return false;
            v275 = new Class[3];
            v275[0] = MethodHandles.Lookup.class;
            v275[1] = String.class;
            v275[2] = MethodType.class;
            v282 = MethodType.methodType();
            return false;
            v273.findStatic();
            return false;
            v287 = new Class[3];
            v287[0] = Object.class;
            v287[1] = Long.TYPE;
            v287[2] = Long.TYPE;
            v296 = MethodType.methodType();
            v298 = new Object[3];
            v298[0] = v273;
            v298[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
            v298[2] = v296;
            v345 = InternalUtil.invokeMethodHandle();
            v345 = InternalUtil.spreadOf();
            v304 = NewGlobalRef(v345);
            v345 = sub_46EF4360ED20(a1, 27175, v304);
        }
        v258 = new Object[3];
        v258[0] = v221;
        v263 = Long.valueOf();
        v258[1] = v263;
        v264 = Long.valueOf();
        v258[2] = v264;
        v268 = InternalUtil.invokeSpread();
        if (v268 != 0) {
            v269 = env;
            // label LABEL_261:
            NativeSupport.raw(a1);
            return false;
        }
        // goto LABEL_255;
    }

    // native EA: 0x46ef3d550180  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean y(Object[] arg0) {
            byte v17;
            long v20;
            long v24;
            long v26;
            long v31;
            long v32;
            long v36;
            int v38;
            long v41;
            long v42;
            long v48;
            long v49;
            long v53;
            long v57;
            long v60;
            long v65;
            long v69;
            long v75;
            long v78;
            long v80;
            long v86;
            long v91;
            long v92;
            long v93;
            long v95;
            long v104;
            long v107;
            long v115;
            long v117;
            long v119;
            long v123;
            long v126;
            long v127;
            long v129;
            long v131;
            long v133;
            long v140;
            long v145;
            long v154;
            long v156;
            long v162;
            long v172;
            long v175;
            long v177;
            long v179;
            long v181;
            long v185;
            long v188;
            long v189;
            long v193;
            long v194;
            long v198;
            long v199;
            long v205;
            long v206;
            long v210;
            long v211;
            long v213;
            long v215;
            long v218;
            long v222;
            long v224;
            long v231;
            long v238;
            long v241;
            long v243;
            long v249;
            long v251;
            long v252;
            long v262;
            long v265;
            long v269;
            long v271;
            long v277;
            long v278;
            long v283;
            long v285;
            long v288;
            long v289;
            long v292;
            long v294;
            long v301;
            long v306;
            long v315;
            long v317;
            long v323;
            long v327;
            long v331;
            long v332;
            long v338;
            long v339;
            long v343;
            byte v344;
            long v346;
            long v347;
            long v349;
            long v352;
            long v356;
            long v358;
            long v364;
            long v365;
            long v370;
            long v372;
            long v375;
            long v376;
            long v379;
            long v384;
            long v385;
            long v389;
            long v393;
            long v395;
            long v402;
            long v407;
            long v416;
            long v418;
            long v426;
            long v430;
            long v431;
            long v437;
            long v438;
            long v442;
            long v444;
            long v445;
            byte v446;
            long v448;
            long v451;
            long v455;
            long v457;
            long v463;
            long v464;
            long v469;
            long v471;
            long v474;
            long v475;
            long v478;
            long v483;
            long v484;
            long v485;
            long v488;
            long v490;
            long v497;
            long v502;
            long v511;
            long v513;
            long v522;
            long v524;
            long v527;
            long v530;
            long v533;
            long v535;
            long v540;
            long v542;
            long v546;
            long v550;
            long v552;
            long v557;
            long v559;
            long v561;
            long v563;
            long v569;
            long v573;
            long v579;
            long v582;
            long v588;
            long v591;
            long v593;
            long v594;
            long v600;
            long v602;
            long v609;
            long v611;
            long v618;
            long v621;
            long v623;
            long v629;
            long v633;
            long v636;
            long v639;
            long v647;
            long v648;
            Object[] v649 = new Object[7];
            long v650;
            long v652;
            long v654;
            long v655;
            long v658;

        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_388;
        }
        if ((arg0[1] instanceof tt) == 0) {
            // goto LABEL_58;
        }
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        if ((arg0[2] instanceof wX) == 0) {
            // goto LABEL_58;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof bf) == 0) {
            // label LABEL_58:
            // label LABEL_59:
            // goto LABEL_388;
        }
        if (arg0.length <= 3) {
            // goto LABEL_3;
        }
        v17 = arg0[3] instanceof Long;
        if (v17 == 0) {
            // goto LABEL_59;
        }
        if (arg0[3] == 0) {
            // goto LABEL_387;
        }
        v20 = arg0[3].longValue();
        v24 = nv.b ^ v20;
        if (((int)(NativeSupport.raw(27176, v647))) == 0) {
            v654 = Object.lookup();
            return false;
            v57 = new Class[3];
            v60 = env;
            NativeSupport.raw(a1, v57, 0, MethodHandles.Lookup.class);
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v65 = MethodType.methodType();
            v654 = v654.findStatic();
            return false;
            v69 = new Class[2];
            v75 = GetStaticObjectField(Long.class);
            v69[0] = v75;
            v69[1] = Long.TYPE;
            v78 = MethodType.methodType();
            v80 = new Object[3];
            v80[0] = v654;
            v80[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
            v80[2] = v78;
            v647 = InternalUtil.invokeMethodHandle();
            v647 = InternalUtil.spreadOf();
            v86 = NewGlobalRef(v647);
            v647 = sub_46EF4360ED20(a1, 27176, v86);
        }
        v26 = new Object[2];
        v31 = Long.valueOf();
        v26[0] = v31;
        v32 = Long.valueOf();
        v26[1] = v32;
        v36 = InternalUtil.invokeSpread();
        if (v36 == 0) {
            v91 = env;
            if (Long.valueOf == 0) {
                v211 = NativeSupport.raw(a1);
                // goto LABEL_331;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_94;
            }
            v92 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+5);
        // [invalid target] v24 ^ 0x5E9F82312C8A[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_94;
            }
            if (arg0[2] != 0) {
                arg0[2][0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_94;
                }
                if (arg0[1] != 0) {
                    arg0[1][0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_94;
                    }
                    if (arg0[0] != 0) {
                        arg0[0][0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_94;
                        }
                        if (nv.class == 0) {
                            // goto LABEL_330;
                        }
                        if (self.c == 0) {
                            // goto LABEL_330;
                        }
                        v648 = self.c(arg0[0]);
                        if (((int)v648) == 0) {
                            return false;
                        }
                        // goto LABEL_33;
                        // label LABEL_94:
                        v93 = NativeSupport.exceptionOccurred();
                        v95 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_443;
                        }
                        if ((NativeSupport.raw(a1, v93, Pl.class)) == 0) {
                            if ((v93 instanceof Pl) == 0) {
                                // goto LABEL_482;
                            }
                            // label LABEL_375:
                            // label LABEL_376:
                            if (((int)(NativeSupport.raw(27180, v647))) == 0) {
                                v393 = Object.lookup();
                                return false;
                                v395 = new Class[3];
                                v395[0] = MethodHandles.Lookup.class;
                                v395[1] = String.class;
                                v395[2] = MethodType.class;
                                v402 = MethodType.methodType();
                                return false;
                                v393.findStatic();
                                return false;
                                v407 = new Class[3];
                                v407[0] = Object.class;
                                v407[1] = Long.TYPE;
                                v407[2] = Long.TYPE;
                                v416 = MethodType.methodType();
                                v418 = new Object[3];
                                v418[0] = v393;
                                v418[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                                v418[2] = v416;
                                v647 = InternalUtil.invokeMethodHandle();
                                v647 = InternalUtil.spreadOf();
                                v323 = NewGlobalRef(v647);
                                // label LABEL_419:
                                v647 = sub_46EF4360ED20(a1, 27180, v323);
                            }
                            // label LABEL_377:
                            v379 = new Object[3];
                            v379[0] = v93;
                            v384 = Long.valueOf();
                            v379[1] = v384;
                            v385 = Long.valueOf();
                            v379[2] = v385;
                            v389 = InternalUtil.invokeSpread();
                            if (v389 != 0) {
                                // label LABEL_518:
                                v485 = env;
                                // goto LABEL_483;
                            }
                            // goto LABEL_387;
                        }
                        // goto LABEL_333;
                    }
                }
            }
            v327 = env;
            if (NullPointerException.class == 0) {
                v211 = NativeSupport.raw(a1);
                // label LABEL_331:
                v95 = env;
                if (Pl.class == 0) {
                    // goto LABEL_443;
                }
                if ((NativeSupport.raw(a1, v211, Pl.class)) == 0) {
                    v344 = v211 instanceof Pl;
                    // label LABEL_374:
                    if (v344 == 0) {
                        // goto LABEL_482;
                    }
                    // goto LABEL_375;
                }
                // label LABEL_333:
                if (((int)(NativeSupport.raw(27179, v647))) != 0) {
                    // goto LABEL_334;
                }
                // label LABEL_351:
                v347 = NativeSupport.exceptionOccurred();
                // label LABEL_372:
                v129 = env;
                if (Pl.class == 0) {
                    // goto LABEL_481;
                }
                v344 = NativeSupport.raw(a1, v347, Pl.class);
                // goto LABEL_374;
                v331 = env;
                if (Class.class == 0) {
                    // goto LABEL_371;
                }
                v349 = NativeSupport.raw(a1, 3, Class.class, 0);
                v331 = env;
                // label LABEL_371:
                v347 = NativeSupport.raw(a1);
                // goto LABEL_372;
                NativeSupport.raw(a1, v349, 2, v352);
                if (methodType == 0) {
                    // goto LABEL_351;
                }
                v356 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_351;
                }
                // goto LABEL_351;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_351;
                }
                v358 = env;
                if (self.findStatic == 0) {
                    v347 = NativeSupport.raw(a1);
                    // goto LABEL_372;
                }
                v636 = NativeSupport.raw(a1, aBxes);
                v346.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_351;
                }
                if (Pl.class == 0) {
                    // goto LABEL_526;
                }
                v364 = env;
                v365 = NativeSupport.raw(a1, 3, Class.class, 0, v636, v356, MethodHandles.Lookup.class, v647);
                v364 = env;
                NativeSupport.raw(a1, v365, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_370;
                }
                v370 = env;
                if (Long.TYPE == 0) {
                    v376 = NativeSupport.raw(a1);
                    // goto LABEL_578;
                }
                v372 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v365[1] = v372;
                v365[2] = Long.TYPE;
                // label LABEL_370:
                // label LABEL_578:
                if ((v376 instanceof Pl) == 0) {
                    // goto LABEL_601;
                }
                // goto LABEL_376;
                v364 = env;
                v563 = NativeSupport.raw(a1, 3, Object.class, 0, v365);
                v563[0] = v346;
                v563[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                v563[2] = v375;
                v647 = InternalUtil.invokeMethodHandle();
                v647 = InternalUtil.spreadOf();
                v569 = NewGlobalRef(v647);
                v647 = sub_46EF4360ED20(a1, 27179, v569);
                // label LABEL_334:
                v331 = env;
                v332 = NativeSupport.raw(a1, 3, Object.class, 0);
                v332[0] = v376;
                v338 = Long.valueOf();
                v332[1] = v338;
                v339 = Long.valueOf();
                v332[2] = v339;
                v343 = InternalUtil.invokeSpread();
                if (v343 != 0) {
                    Throw();
                } else {
                    v524 = env;
                    if (NullPointerException.class == 0) {
                        v347 = NativeSupport.raw(a1);
                        // goto LABEL_372;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_351;
                // goto LABEL_371;
                // goto LABEL_370;
                v376 = NativeSupport.raw(a1);
                // goto LABEL_578;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_330:
            v211 = NativeSupport.exceptionOccurred();
            // goto LABEL_331;
        }
        // label LABEL_33:
        if (v24 >= 0) {
            v38 = -(v24 != 0);
        }
        if (v38 < 0) {
            if (v36 != 0) {
                // label LABEL_37:
                // goto LABEL_38;
            }
            if (self == 0) {
                v193 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_556;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_206;
                }
            }
            if (nv.class == 0) {
                // goto LABEL_206;
            }
            if (self.Z == 0) {
                // goto LABEL_206;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_206;
            }
            if (Object.class == 0) {
                // goto LABEL_206;
            }
            // goto LABEL_206;
            if (arg0[2] != 0) {
                arg0[2][0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_206;
                }
                if (Long.class == 0) {
                    // goto LABEL_206;
                }
                if (Long.class == 0) {
                    // goto LABEL_206;
                }
                v172 = env;
                if (Long.valueOf == 0) {
                    // goto LABEL_557;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_206;
                }
                v175 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] v24 ^ 0x60982CEACF9F[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_206;
                }
                if (((int)(NativeSupport.raw(27384, v647))) != 0) {
                    // goto LABEL_183;
                }
                // label LABEL_206:
                v194 = NativeSupport.exceptionOccurred();
                // goto LABEL_207;
                v172 = env;
                if (Class.class == 0) {
                    // goto LABEL_557;
                }
                v527 = NativeSupport.raw(a1, 3, Class.class, 0);
                v172 = env;
                // label LABEL_557:
                v194 = NativeSupport.raw(a1);
                // goto LABEL_207;
                NativeSupport.raw(a1, v655, 2, v530);
                if (methodType == 0) {
                    // goto LABEL_206;
                }
                v533 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_206;
                }
                if (nv.class == 0) {
                    // goto LABEL_206;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_206;
                }
                v535 = env;
                if (self.findStatic == 0) {
                    v194 = NativeSupport.raw(a1);
                    // label LABEL_207:
                    v95 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_443;
                    }
                    if ((NativeSupport.raw(a1, v194, Pl.class)) == 0) {
                        if ((v194 instanceof Pl) == 0) {
                            // goto LABEL_482;
                        }
                        // label LABEL_298:
                        // label LABEL_299:
                        if (((int)(NativeSupport.raw(27388, v647))) != 0) {
                            // goto LABEL_377;
                        }
                        v292 = Object.lookup();
                        return false;
                        v294 = new Class[3];
                        v294[0] = MethodHandles.Lookup.class;
                        v294[1] = String.class;
                        v294[2] = MethodType.class;
                        v301 = MethodType.methodType();
                        return false;
                        v292.findStatic();
                        return false;
                        v306 = new Class[3];
                        v306[0] = Object.class;
                        v306[1] = Long.TYPE;
                        v306[2] = Long.TYPE;
                        v315 = MethodType.methodType();
                        v317 = new Object[3];
                        v317[0] = v292;
                        v317[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                        v317[2] = v315;
                        v647 = InternalUtil.invokeMethodHandle();
                        v647 = InternalUtil.spreadOf();
                        v323 = NewGlobalRef(v647);
                        // goto LABEL_419;
                    }
                    if (((int)(NativeSupport.raw(27386, v647))) != 0) {
                        // label LABEL_210:
                        v198 = env;
                        v199 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v199[0] = v194;
                        v205 = Long.valueOf();
                        v199[1] = v205;
                        v206 = Long.valueOf();
                        v199[2] = v206;
                        v210 = InternalUtil.invokeSpread();
                        if (v210 != 0) {
                            Throw();
                        } else {
                            v561 = env;
                            if (NullPointerException.class == 0) {
                                v252 = NativeSupport.raw(a1);
                                // goto LABEL_296;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_259;
                        // goto LABEL_295;
                    }
                    // label LABEL_259:
                    v252 = NativeSupport.exceptionOccurred();
                    // label LABEL_296:
                    v129 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_481;
                    }
                    if ((NativeSupport.raw(a1, v252, Pl.class)) == 0) {
                        // goto LABEL_482;
                    }
                    // goto LABEL_298;
                    v198 = env;
                    if (Class.class == 0) {
                        // goto LABEL_295;
                    }
                    v262 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v198 = env;
                    // label LABEL_295:
                    v252 = NativeSupport.raw(a1);
                    // goto LABEL_296;
                    NativeSupport.raw(a1, v262, 2, v265);
                    if (methodType == 0) {
                        // goto LABEL_259;
                    }
                    v269 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_259;
                    }
                    // goto LABEL_259;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_259;
                    }
                    v271 = env;
                    if (self.findStatic == 0) {
                        v252 = NativeSupport.raw(a1);
                        // goto LABEL_296;
                    }
                    v633 = NativeSupport.raw(a1, aBxes);
                    v251.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_259;
                    }
                    v277 = env;
                    v278 = NativeSupport.raw(a1, 3, Class.class, 0, v633, v269, MethodHandles.Lookup.class);
                    v277 = env;
                    NativeSupport.raw(a1, v278, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_294;
                    }
                    v283 = env;
                    if (Long.TYPE == 0) {
                        v289 = NativeSupport.raw(a1);
                        // goto LABEL_599;
                    }
                    v285 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v278[1] = v285;
                    v278[2] = Long.TYPE;
                    // label LABEL_294:
                    // label LABEL_599:
                    if ((v289 instanceof Pl) == 0) {
                        // goto LABEL_601;
                    }
                    // goto LABEL_299;
                    v277 = env;
                    v582 = NativeSupport.raw(a1, 3, Object.class, 0, v278);
                    v582[0] = v251;
                    v582[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                    v582[2] = v288;
                    v647 = InternalUtil.invokeMethodHandle();
                    v647 = InternalUtil.spreadOf();
                    v588 = NewGlobalRef(v647);
                    v647 = sub_46EF4360ED20(a1, 27386, v588);
                    // goto LABEL_210;
                    // goto LABEL_294;
                    v289 = NativeSupport.raw(a1);
                    // goto LABEL_599;
                    // label LABEL_526:
                    v93 = NativeSupport.exceptionOccurred();
                    // goto LABEL_444;
                }
                NativeSupport.raw(a1, aBxes);
                v655 = MethodType.methodType.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_206;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_206;
                }
                v193 = env;
                v658 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v172 = env;
                if (Class.class == 0) {
                    // goto LABEL_557;
                }
                v540 = NativeSupport.raw(a1, 4, Class.class, 0);
                v172 = env;
                if (Object.class == 0) {
                    // goto LABEL_557;
                }
                NativeSupport.raw(a1, v540, 0, Object.class);
                v542 = env;
                NativeSupport.raw(a1, v540, 1, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_206;
                }
                v193 = env;
                v546 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v540[2] = v546;
                v540[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_206;
                }
                v550 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_206;
                }
                v172 = env;
                v552 = NativeSupport.raw(a1, 3, Object.class, 0, v540, v533);
                v552[0] = MethodType.methodType;
                v552[1] = "\u00c2";
                v552[2] = v550;
                v647 = InternalUtil.invokeMethodHandle();
                v647 = InternalUtil.spreadOf();
                v557 = NewGlobalRef(v647);
                v647 = sub_46EF4360ED20(a1, 27384, v557);
                // label LABEL_183:
                v172 = env;
                v177 = NativeSupport.raw(a1, 4, Object.class, 0);
                v177[0] = v289;
                v177[1] = 0x9E56C95138DD9DAB;
                v179 = Long.valueOf();
                v177[2] = v179;
                v181 = Long.valueOf();
                v177[3] = v181;
                v185 = InternalUtil.invokeSpread();
                v648 = (int)(v185.booleanValue());
                if (((int)v648) == 0) {
                    return false;
                }
                // goto LABEL_37;
                // goto LABEL_206;
                // goto LABEL_557;
                // goto LABEL_206;
                // goto LABEL_557;
            } else {
                v193 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_206;
            }
            // label LABEL_556:
            v194 = NativeSupport.raw(a1);
            // goto LABEL_207;
        }
        // label LABEL_38:
        if (v36 != 0) {
            if (self == 0) {
                // label LABEL_135:
                v126 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_255;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_137;
                }
            }
            // label LABEL_40:
            if (nv.class == 0) {
                // goto LABEL_137;
            }
            if (self.E == 0) {
                // goto LABEL_137;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_137;
            }
            if (((int)(NativeSupport.raw(27397, v647))) != 0) {
                // goto LABEL_44;
            }
            // label LABEL_137:
            v127 = NativeSupport.exceptionOccurred();
            // goto LABEL_138;
            v41 = env;
            if (Class.class == 0) {
                // goto LABEL_260;
            }
            v215 = NativeSupport.raw(a1, 3, Class.class, 0);
            v41 = env;
            // label LABEL_260:
            v127 = NativeSupport.raw(a1);
            // goto LABEL_138;
            NativeSupport.raw(a1, v215, 2, v218);
            if (methodType == 0) {
                // goto LABEL_137;
            }
            v222 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_137;
            }
            // goto LABEL_137;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_137;
            }
            v224 = env;
            if (self.findStatic == 0) {
                v127 = NativeSupport.raw(a1);
                // label LABEL_138:
                v129 = env;
                if ((NativeSupport.raw(a1, v127, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(27398, v647))) != 0) {
                        // goto LABEL_475;
                    }
                    v131 = Object.lookup();
                    return false;
                    v133 = new Class[3];
                    v133[0] = MethodHandles.Lookup.class;
                    v133[1] = String.class;
                    v133[2] = MethodType.class;
                    v140 = MethodType.methodType();
                    return false;
                    v131.findStatic();
                    return false;
                    v145 = new Class[3];
                    v145[0] = Object.class;
                    v145[1] = Long.TYPE;
                    v145[2] = Long.TYPE;
                    v154 = MethodType.methodType();
                    v156 = new Object[3];
                    v156[0] = v131;
                    v156[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                    v156[2] = v154;
                    v647 = InternalUtil.invokeMethodHandle();
                    v647 = InternalUtil.spreadOf();
                    v162 = NewGlobalRef(v647);
                    // goto LABEL_512;
                }
                // label LABEL_482:
                v485 = env;
                // label LABEL_483:
                NativeSupport.raw(a1, v127);
                return false;
                // label LABEL_481:
                NativeSupport.raw(a1);
                // goto LABEL_482;
            }
            NativeSupport.raw(a1, aBxes);
            v213.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_137;
            }
            if (Boolean.class == 0) {
                // goto LABEL_137;
            }
            v126 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v41 = env;
            if (Class.class == 0) {
                // goto LABEL_260;
            }
            v231 = NativeSupport.raw(a1, 4, Class.class, 0);
            v41 = env;
            if (Object.class == 0) {
                // goto LABEL_260;
            }
            NativeSupport.raw(a1, v231, 0, Object.class);
            v231[1] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_137;
            }
            v126 = env;
            v238 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v231[2] = v238;
            v231[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_137;
            }
            v241 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_137;
            }
            v41 = env;
            v243 = NativeSupport.raw(a1, 3, Object.class, 0, v231, v222);
            v243[0] = v213;
            v243[1] = "\u00c2";
            v243[2] = v241;
            v647 = InternalUtil.invokeMethodHandle();
            v647 = InternalUtil.spreadOf();
            v249 = NewGlobalRef(v647);
            v647 = sub_46EF4360ED20(a1, 27397, v249);
            // label LABEL_44:
            v41 = env;
            v42 = NativeSupport.raw(a1, 4, Object.class, 0);
            v42[0] = v127;
            v42[1] = 0x9E56C95138DD9DAB;
            v48 = Long.valueOf();
            v42[2] = v48;
            v49 = Long.valueOf();
            v42[3] = v49;
            v53 = InternalUtil.invokeSpread();
            v648 = (int)(v53.booleanValue());
            return false;
            // goto LABEL_137;
            // goto LABEL_260;
            // goto LABEL_137;
            // goto LABEL_260;
            // label LABEL_255:
            v127 = NativeSupport.raw(a1);
            // goto LABEL_138;
        }
        if (self == 0) {
            v188 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_426;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_199;
            }
        }
        if (nv.class == 0) {
            // goto LABEL_425;
        }
        if (self.S == 0) {
            // goto LABEL_425;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_199;
        }
        if (self == 0) {
            v188 = env;
            if (NullPointerException.class == 0) {
                // label LABEL_426:
                v426 = NativeSupport.raw(a1);
                // goto LABEL_427;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_199;
            }
        }
        if (self.h == 0) {
            // goto LABEL_425;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_199;
        }
        if (Object.class == 0) {
            // goto LABEL_425;
        }
        // goto LABEL_425;
        v650 = 4;
        if (arg0[2] == 0) {
            // goto LABEL_423;
        }
        *((arg0[2]) + 1)[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_199;
        }
        if (Long.class == 0) {
            // goto LABEL_425;
        }
        if (Long.class == 0) {
            // goto LABEL_425;
        }
        v104 = env;
        if (Long.valueOf == 0) {
            // label LABEL_521:
            v426 = NativeSupport.raw(a1);
            // label LABEL_427:
            v95 = env;
            if ((NativeSupport.raw(a1, v426, Pl.class)) == 0) {
                v446 = v426 instanceof Pl;
                // label LABEL_472:
                if (v446 == 0) {
                    // goto LABEL_482;
                }
                // goto LABEL_473;
            }
            // label LABEL_429:
            if (((int)(NativeSupport.raw(27395, v647))) != 0) {
                // goto LABEL_430;
            }
            // label LABEL_448:
            v445 = NativeSupport.exceptionOccurred();
            // label LABEL_470:
            v129 = env;
            if (Pl.class == 0) {
                // goto LABEL_481;
            }
            v446 = NativeSupport.raw(a1, v445, Pl.class);
            // goto LABEL_472;
            v430 = env;
            if (Class.class == 0) {
                // goto LABEL_469;
            }
            v448 = NativeSupport.raw(a1, 3, Class.class, 0);
            v430 = env;
            // label LABEL_469:
            v445 = NativeSupport.raw(a1);
            // goto LABEL_470;
            NativeSupport.raw(a1, v448, 2, v451);
            if (methodType == 0) {
                // goto LABEL_448;
            }
            v455 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_448;
            }
            // goto LABEL_448;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_448;
            }
            v457 = env;
            if (self.findStatic == 0) {
                v445 = NativeSupport.raw(a1);
                // goto LABEL_470;
            }
            v639 = NativeSupport.raw(a1, aBxes);
            v444.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_448;
            }
            v463 = env;
            v464 = NativeSupport.raw(a1, 3, Class.class, 0, v639, v455, MethodHandles.Lookup.class);
            v463 = env;
            NativeSupport.raw(a1, v464, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_468:
                v475 = NativeSupport.exceptionOccurred();
                // goto LABEL_589;
            }
            v469 = env;
            if (Long.TYPE == 0) {
                v475 = NativeSupport.raw(a1);
                // goto LABEL_589;
            }
            v471 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v464[1] = v471;
            v464[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_468;
            }
            v474 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_468;
            }
            v463 = env;
            v573 = NativeSupport.raw(a1, 3, Object.class, 0, v464);
            v573[0] = v444;
            v573[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
            v573[2] = v474;
            v647 = InternalUtil.invokeMethodHandle();
            v647 = InternalUtil.spreadOf();
            v579 = NewGlobalRef(v647);
            v647 = sub_46EF4360ED20(a1, 27395, v579);
            // label LABEL_430:
            v430 = env;
            v431 = NativeSupport.raw(a1, 3, Object.class, 0);
            v431[0] = v426;
            v437 = Long.valueOf();
            v431[1] = v437;
            v438 = Long.valueOf();
            v431[2] = v438;
            v442 = InternalUtil.invokeSpread();
            if (v442 != 0) {
                Throw();
            } else {
                v559 = env;
                if (NullPointerException.class == 0) {
                    v445 = NativeSupport.raw(a1);
                    // goto LABEL_470;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_448;
            // goto LABEL_469;
            // goto LABEL_468;
            v475 = NativeSupport.raw(a1);
            // label LABEL_589:
            if ((v475 instanceof Pl) != 0) {
                // goto LABEL_474;
            }
            // label LABEL_601:
            v485 = env;
            // goto LABEL_483;
            // goto LABEL_526;
            // label LABEL_443:
            NativeSupport.raw(a1);
            // label LABEL_444:
            // goto LABEL_482;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_199;
        }
        v107 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+5);
        // [invalid target] v24 ^ 0x7E80C0505782[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_199;
        }
        if (self.h == 0) {
            // goto LABEL_423;
        }
        self.h[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_199;
        }
        if (v24 == 0) {
            // goto LABEL_423;
        }
        v24[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_199;
        }
        if (0x9E56C95138DD9DAB == 0) {
            // label LABEL_423:
            v188 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_425;
            // goto LABEL_426;
        }
        0x9E56C95138DD9DAB[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_199;
        }
        if (((int)(NativeSupport.raw(27391, v647))) != 0) {
            // label LABEL_121:
            v104 = env;
            v115 = NativeSupport.raw(a1, 4, Object.class, 0);
            v115[0] = v475;
            v115[1] = 0x9E56C95138DD9DAB;
            v117 = Long.valueOf();
            v115[2] = v117;
            if (NativeSupport.hasException()) {
                // goto LABEL_199;
            }
            v119 = Long.valueOf();
            v115[3] = v119;
            if (NativeSupport.hasException()) {
                // goto LABEL_199;
            }
            v123 = InternalUtil.invokeSpread();
            v648 = (int)(v123.booleanValue());
            if (((int)v648) != 0) {
                return false;
            }
            // goto LABEL_40;
            // goto LABEL_135;
            // goto LABEL_199;
            // goto LABEL_425;
            // label LABEL_199:
            v189 = NativeSupport.exceptionOccurred();
            // goto LABEL_200;
            // label LABEL_425:
            v426 = NativeSupport.exceptionOccurred();
            // goto LABEL_427;
            // goto LABEL_521;
        }
        if (Object.class == 0) {
            // goto LABEL_199;
        }
        if (lookup == 0) {
            // goto LABEL_199;
        }
        v591 = Object.lookup();
        // goto LABEL_199;
        v593 = env;
        if (Class.class == 0) {
            // goto LABEL_634;
        }
        v594 = NativeSupport.raw(a1, 3, Class.class, 0);
        v593 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_634;
        }
        NativeSupport.raw(a1, v594, 0, MethodHandles.Lookup.class);
        v593 = env;
        if (String.class == 0) {
            // goto LABEL_634;
        }
        NativeSupport.raw(a1, v594, 1, String.class);
        v593 = env;
        if (MethodType.class == 0) {
            // goto LABEL_634;
        }
        NativeSupport.raw(a1, v594, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_199;
        }
        v600 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_199;
        }
        // goto LABEL_199;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_199;
        }
        v602 = env;
        if (self.findStatic == 0) {
            v189 = NativeSupport.raw(a1);
            // goto LABEL_200;
        }
        NativeSupport.raw(a1, aBxes);
        v652 = v591.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_199;
        }
        if (Boolean.class == 0) {
            // goto LABEL_199;
        }
        v609 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_633;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v593 = env;
        v611 = NativeSupport.raw(a1, 4, Class.class, 0);
        v593 = env;
        NativeSupport.raw(a1, v611, 0, Object.class);
        v611[1] = Object.class;
        if (Long.class == 0) {
            // goto LABEL_199;
        }
        v609 = env;
        v618 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v611[2] = v618;
        v611[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_199;
        }
        v621 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_199;
        }
        v593 = env;
        v623 = NativeSupport.raw(a1, 3, Object.class, 0, v611, v600);
        v623[0] = v591;
        v623[1] = "\u00c2";
        v623[2] = v621;
        if (InternalUtil.class == 0) {
            // goto LABEL_199;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_199;
        }
        v647 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_199;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_199;
        }
        v647 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_199;
        }
        v629 = NewGlobalRef(v647);
        v647 = sub_46EF4360ED20(a1, 27391, v629);
        // goto LABEL_121;
        // goto LABEL_634;
        // label LABEL_633:
        v189 = NativeSupport.raw(a1);
        // goto LABEL_200;
        // label LABEL_634:
        v189 = NativeSupport.raw(a1);
        // label LABEL_200:
        v95 = env;
        if (Pl.class == 0) {
            // goto LABEL_443;
        }
        if ((NativeSupport.raw(a1, v189, Pl.class)) != 0) {
            // goto LABEL_429;
        }
        if ((v189 instanceof Pl) == 0) {
            // goto LABEL_482;
        }
        // label LABEL_473:
        // label LABEL_474:
        if (((int)(NativeSupport.raw(27396, v647))) == 0) {
            v488 = Object.lookup();
            return false;
            v490 = new Class[3];
            v490[0] = MethodHandles.Lookup.class;
            v490[1] = String.class;
            v490[2] = MethodType.class;
            v497 = MethodType.methodType();
            return false;
            v488.findStatic();
            return false;
            v502 = new Class[3];
            v502[0] = Object.class;
            v502[1] = Long.TYPE;
            v502[2] = Long.TYPE;
            v511 = MethodType.methodType();
            v513 = new Object[3];
            v513[0] = v488;
            v513[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
            v513[2] = v511;
            v647 = InternalUtil.invokeMethodHandle();
            v647 = InternalUtil.spreadOf();
            v162 = NewGlobalRef(v647);
            // label LABEL_512:
            v647 = sub_46EF4360ED20(a1, 27396, v162);
        }
        // label LABEL_475:
        v478 = new Object[3];
        v478[0] = v189;
        v483 = Long.valueOf();
        v478[1] = v483;
        v484 = Long.valueOf();
        v478[2] = v484;
        v522 = InternalUtil.invokeSpread();
        if (v522 != 0) {
            // goto LABEL_518;
        }
        // label LABEL_389:
    }

    // native EA: 0x46ef3d557890  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean c(Object[] arg0) {
        // assembly fallback; JNI calls observed: ExceptionCheck x192, ExceptionClear x30, ExceptionOccurred x80, GetArrayLength x4, GetObjectArrayElement x4, GetObjectField x1, GetStaticLongField x1, GetStaticObjectField x43, IsInstanceOf x25, IsSameObject x1, NewGlobalRef x19, NewObjectArray x75, NewStringUTF x38, SetObjectArrayElement x237, Throw x8, ThrowNew x9
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef3d563020  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean s(Object[] arg0) {
            byte v14;
            long v21;
            long v26;
            long v27;
            long v31;
            long v34;
            long v39;
            long v40;
            long v44;
            long v47;
            long v52;
            long v53;
            long v57;
            long v62;
            long v65;
            long v70;
            long v74;
            long v77;
            long v86;
            long v88;
            long v94;
            long v97;
            long v100;
            long v105;
            long v108;
            long v111;
            long v120;
            long v122;
            long v126;
            long v128;
            long v130;
            long v136;
            long v144;
            long v147;
            long v156;
            long v158;
            long v162;
            long v172;
            long v174;
            long v175;

        if (arg0 == 0) {
            // label LABEL_51:
            // goto LABEL_54;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_54;
        }
        if ((arg0[0] instanceof bf) == 0) {
            // goto LABEL_52;
        }
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        if ((arg0[1] instanceof wX) == 0) {
            // label LABEL_52:
            // label LABEL_53:
            // label LABEL_54:
            return false;
        }
        if (arg0.length <= 2) {
            // goto LABEL_6;
        }
        v14 = arg0[2] instanceof Long;
        if (v14 == 0) {
            // goto LABEL_53;
        }
        if (arg0[2] == 0) {
            // goto LABEL_51;
        }
        arg0[2].longValue();
        if (((int)(NativeSupport.raw(27211, v172))) == 0) {
            v175 = Object.lookup();
            return false;
            v62 = new Class[3];
            v65 = env;
            NativeSupport.raw(a1, v62, 0, MethodHandles.Lookup.class);
            v62[1] = String.class;
            v62[2] = MethodType.class;
            v70 = MethodType.methodType();
            v175 = v175.findStatic();
            return false;
            v74 = new Class[4];
            v74[0] = Object.class;
            v77 = env;
            NativeSupport.raw(a1, v74, 1, Object.class);
            v74[2] = Long.TYPE;
            v74[3] = Long.TYPE;
            v86 = MethodType.methodType();
            v88 = new Object[3];
            v88[0] = v175;
            v88[1] = "\u00c2";
            v88[2] = v86;
            v172 = InternalUtil.invokeMethodHandle();
            v172 = InternalUtil.spreadOf();
            v94 = NewGlobalRef(v172);
            v172 = sub_46EF4360ED20(a1, 27211, v94);
        }
        v21 = new Object[4];
        v21[0] = arg0[0];
        v21[1] = arg0[1];
        v26 = Long.valueOf();
        v21[2] = v26;
        v27 = Long.valueOf();
        v21[3] = v27;
        v31 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(27223, v172))) == 0) {
            v175 = Object.lookup();
            return false;
            v97 = new Class[3];
            v100 = env;
            NativeSupport.raw(a1, v97, 0, MethodHandles.Lookup.class);
            v97[1] = String.class;
            v97[2] = MethodType.class;
            v105 = MethodType.methodType();
            return false;
            v174 = v175.findStatic();
            v108 = new Class[5];
            v108[0] = Object.class;
            v108[1] = Object.class;
            v111 = env;
            NativeSupport.raw(a1, v108, 2, Object.class);
            v108[3] = Long.TYPE;
            v108[4] = Long.TYPE;
            v120 = MethodType.methodType();
            v122 = new Object[3];
            v122[0] = v175;
            v122[1] = "\u00c2";
            v122[2] = v120;
            v172 = InternalUtil.invokeMethodHandle();
            v172 = InternalUtil.spreadOf();
            v126 = NewGlobalRef(v172);
            v172 = sub_46EF4360ED20(a1, 27223, v126);
        }
        v34 = new Object[5];
        v34[0] = v31;
        v34[1] = arg0[0];
        v34[2] = arg0[1];
        v39 = Long.valueOf();
        v34[3] = v39;
        v40 = Long.valueOf();
        v34[4] = v40;
        v44 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(27225, v172))) == 0) {
            v128 = Object.lookup();
            return false;
            v130 = new Class[3];
            v130[0] = MethodHandles.Lookup.class;
            v130[1] = String.class;
            v130[2] = MethodType.class;
            v136 = MethodType.methodType();
            return false;
            v128.findStatic();
            v144 = new Class[3];
            v147 = env;
            NativeSupport.raw(a1, v144, 0, Object.class);
            v144[1] = Long.TYPE;
            v144[2] = Long.TYPE;
            v156 = MethodType.methodType();
            v158 = new Object[3];
            v158[0] = v128;
            v158[1] = "\u00c2";
            v158[2] = v156;
            v172 = InternalUtil.invokeMethodHandle();
            v172 = InternalUtil.spreadOf();
            v162 = NewGlobalRef(v172);
            v172 = sub_46EF4360ED20(a1, 27225, v162);
        }
        v47 = new Object[3];
        v47[0] = v44;
        v52 = Long.valueOf();
        v47[1] = v52;
        v53 = Long.valueOf();
        v47[2] = v53;
        v57 = InternalUtil.invokeSpread();
        v57.booleanValue();
    }

    private static double lambda$gather$0(mz arg0, long arg1, wX arg2) {
        // non-native method; body present in original jar bytecode
        return 0.0;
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

    // native EA: 0x46ef3d564d90  ((JJ)Ljava/lang/Class;)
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

        v53 = nv.a(arg0);
        v54 = v53;
        if (nv.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= nv.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((nv.f[0] == 0) || (v15 = nv.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((nv.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (nv.class == 0) {
            // goto LABEL_41;
        }
        if (nv.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (nv.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, nv.class, nv.g);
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
        if (nv.class == 0) {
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
        if (nv.class == 0) {
            // goto LABEL_41;
        }
        if (nv.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, nv.class, nv.f);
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

    // native EA: 0x46ef3d565570  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (nv.class == 0) {
            // goto LABEL_4;
        }
        if (nv.a == 0) {
            // goto LABEL_4;
        }
        v30 = nv.a(arg0);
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
                if (nv.class == 0) {
                    // goto LABEL_4;
                }
                if (nv.b == 0) {
                    // goto LABEL_4;
                }
                v30 = nv.b(v30);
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

    // native EA: 0x46ef3d565950  ((JJ)Ljava/lang/reflect/Field;)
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

        if (nv.class == 0) {
            // goto LABEL_4;
        }
        if (nv.a == 0) {
            // goto LABEL_4;
        }
        v150 = nv.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (nv.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (nv.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= nv.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (nv.f[0] != 0) {
            v16 = nv.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (nv.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (nv.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < nv.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (nv.g[0] != 0) {
                        v150 = nv.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (nv.g[0] != 0) {
                            v150 = nv.g[0].substring(v151);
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
                            if (nv.class == 0) {
                                // goto LABEL_4;
                            }
                            if (nv.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = nv.b(v150);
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
                            if (nv.g[0] != 0) {
                                v150 = nv.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (nv.g[0] != 0) {
                                    v150 = nv.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (nv.g[0] != 0) {
                                        v150 = nv.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = nv.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (nv.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = nv.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (nv.f == 0) {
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
                                                if (nv.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                nv.f[(int)v151] = v124;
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
                                                        if (nv.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (nv.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = nv.b(v150);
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
                                            if (nv.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = nv.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(27234, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 27234, v94);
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
                                                if (((int)(NativeSupport.raw(27236, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 27236, v148);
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
                                            if (nv.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = nv.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = nv.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (nv.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (nv.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = nv.b(&0x9A9FD850F5CF6);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = nv.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (nv.class == 0) {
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
        v108 = nv.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (nv.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = nv.f[0].getKey();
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

    // native EA: 0x46ef3d567960  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (nv.class == 0) {
            // goto LABEL_4;
        }
        if (nv.a == 0) {
            // goto LABEL_4;
        }
        v37 = nv.a(arg0);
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
                if (nv.class == 0) {
                    // goto LABEL_4;
                }
                if (nv.b == 0) {
                    // goto LABEL_4;
                }
                v37 = nv.b(v37);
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

    // native EA: 0x46ef3d567dc0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (nv.class == 0) {
            // goto LABEL_4;
        }
        if (nv.a == 0) {
            // goto LABEL_4;
        }
        v315 = nv.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (nv.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (nv.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= nv.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((nv.f[0] == 0) || (v16 = nv.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = nv.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (nv.f[0] != 0) {
                v315 = nv.f[0].getKey();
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
        if (nv.class == 0) {
            // goto LABEL_4;
        }
        if (nv.b == 0) {
            // goto LABEL_4;
        }
        v315 = nv.b(v315);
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
                if (nv.class == 0) {
                    // goto LABEL_4;
                }
                if (nv.b == 0) {
                    // goto LABEL_4;
                }
                v315 = nv.b(v315);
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
        if (nv.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (nv.a == 0) {
                // goto LABEL_4;
            }
            v315 = nv.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (((int)(NativeSupport.raw(27238, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 27238, v105);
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
                v315 = nv.b(&0x9A9FD850F5CF6);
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
                            if (nv.class == 0) {
                                // goto LABEL_4;
                            }
                            if (nv.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = nv.b(v315);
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
                        if (nv.f == 0) {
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
                        if (nv.f == 0) {
                            // goto LABEL_289;
                        }
                        nv.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(27239, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 27239, v172);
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
                        if (((int)(NativeSupport.raw(27240, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 27240, v197);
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
                        if (nv.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = nv.f[0].getName();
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
                        if (nv.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = nv.f[0].getName();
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
                                if (((int)(NativeSupport.raw(27241, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 27241, v223);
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
                        if (nv.class == 0) {
                            // goto LABEL_4;
                        }
                        if (nv.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = nv.b(&0x9A9FD850F5CF6);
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
            if (nv.class == 0) {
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

    private static MethodHandle a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, long arg4, long arg5) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    private static Object a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, Object[] arg4) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3d56b2e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (nv.class == 0) {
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
        if (nv.class == 0) {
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
        if (((int)(NativeSupport.raw(27242, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 27242, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(27243, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 27243, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(27244, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 27244, v79);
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
            super.<init>(v86, nv.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3d56c490  (()V)
    // lift confidence: low
    private static void _c629bc719f98fa468b14b4c579db4aaa() {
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
            long v81;
            long v82;
            long v84;
            long v88;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            int v105;
            int v112;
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
            long v162;
            int v167;
            long v168;
            long v170;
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
            long v213;
            long v215;
            long v222;
            long v227;
            long v235;
            long v237;
            long v243;
            long v245;
            long v250;
            long v251;
            long v254;
            long v256;
            long v258;
            long v265;
            long v270;
            long v279;
            long v281;
            long v285;
            long v287;
            long v292;
            long v293;
            long v296;
            long v298;
            long v300;
            long v307;
            long v312;
            long v320;
            long v322;
            long v326;
            long v328;
            long v333;
            long v334;
            long v338;
            long v340;
            long v342;
            long v349;
            long v354;
            long v364;
            long v366;
            long v370;
            long v372;
            long v377;
            long v378;
            long v382;
            long v395;
            long v396;
            long v397;
            long v398;
            long v401;
            long v402;
            long v403;
            long v414;
            long v416;
            long v418;
            long v419;
            long v420;
            long v421;
            long v422;
            long v423;
            int v452;
            Object[] v453 = new Object[2];
            Object[] v455 = new Object[2];
            Object[] v457 = new Object[4];
            Object[] v459 = new Object[4];
            Object[] v460 = new Object[17];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v395 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v395 == 0) {
            // goto LABEL_383;
        }
        v395 = v395.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Hl == 0) {
            // goto LABEL_4;
        }
        v395 = odd.Hl(v395);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (nv.class == 0) {
            // goto LABEL_4;
        }
        if (nv.b == 0) {
            // goto LABEL_4;
        }
        nv.b = v395;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = nv.b ^ 0x655C02E353D2;
        v395 = (int)(((nv.b ^ 0x655C02E353D2) >> 32) >>> 32);
        v395 = 73;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v395 = new Object[(int)v395];
        if (v395 == 0) {
            // goto LABEL_4;
        }
        if (nv.f == 0) {
            // goto LABEL_4;
        }
        nv.f = v395;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v395 = 73;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v395 = new String[(int)v395];
        if (v395 == 0) {
            // goto LABEL_4;
        }
        if (nv.g == 0) {
            // goto LABEL_4;
        }
        nv.g = v395;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (nv.a == 0) {
            // goto LABEL_4;
        }
        nv.a();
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
        v397.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v25 == 0) {
            // goto LABEL_383;
        }
        super.<init>(v397);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (nv.class == 0) {
            // goto LABEL_4;
        }
        if (nv.e == 0) {
            // goto LABEL_4;
        }
        nv.e = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(27247, v423))) != 0) {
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
            v423 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v423);
            v30 = sub_46EF4360ED20(env, 27247, v49);
        }
        v395 = Cipher.getInstance(v30);
        v396 = (int)(((int)(v395 >>> 32)) >>> 32);
        v396 = 2;
        if (((int)(NativeSupport.raw(27248, v422))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v422 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v422);
            v35 = sub_46EF4360ED20(env, 27248, v52);
        }
        v397.m256i_i64[0] = v35;
        v397.m256i_i64[0] = SecretKeyFactory.getInstance(v397);
        v397.m256i_i32[2] = 8;
        v39 = new byte[8];
        v397.m256i_i64[1] = v39;
        if (v39 != 0) {
            v397.m256i_i64[2] = v39;
            v397.m256i_i32[6] = 0;
            v41 = HIBYTE(nv.b);
            v398 = (int)(((int)(v41 >>> 32)) >>> 32);
            v398 = (byte)v41;
            if ((v397.m256i_i32[6] >= v39.length) || (v397.m256i_i32[6] < 0)) {
                // label LABEL_221:
                // goto LABEL_384;
            }
            NativeSupport.setByteArrayRegion(v39, v397.m256i_u32[6], 1, v398);
            while (1) {
                v397.m256i_i64[2] = v397.m256i_i64[1];
                v397.m256i_i32[6] = 1;
                v398 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v397.m256i_i64[1] == 0) {
                    break;
                }
                v57 = v397.m256i_i64[1].length;
                if ((v397.m256i_i32[6] >= v57) || (v397.m256i_i32[6] < 0)) {
                    // goto LABEL_221;
                }
                NativeSupport.setByteArrayRegion(v397.m256i_i64[1], v397.m256i_u32[6], 1, v398);
                if (0 < 0xFF) {
                    v54 = 0 + 1;
                } else {
                    v452 = *v397.m256i_i8;
                    *v397.m256i_i8 = v452;
                }
                v397.m256i_i32[4] = ++v44;
                v397.m256i_i32[6] = 8;
                if (8 == 64) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v397.m256i_i64[2] = new DESKeySpec();
                    if (v397.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v397.m256i_u64[2]) = *(v397.m256i_u64[1]);
                    v397.m256i_i64[1] = v397.m256i_i64[3];
                    v397.m256i_i64[2] = v397.m256i_i64[3];
                    v397.m256i_i64[3] = v397.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v397.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v397.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if (v397.m256i_i64[0] == 0) {
                        break;
                    }
                    v397.m256i_i64[0] = v397.m256i_i64[0].generateSecret(v397.m256i_u64[1]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v64 = new IvParameterSpec();
                    v397.m256i_i64[1] = v64;
                    if (v64 == 0) {
                        // goto LABEL_4;
                    }
                    v397.m256i_i64[2] = v64;
                    v397.m256i_i32[6] = 8;
                    v397.m256i_i64[3] = new byte[8];
                    if (v397.m256i_i64[3] == 0) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v397.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v397.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.init == 0) {
                        // goto LABEL_4;
                    }
                    if (v395 == 0) {
                        break;
                    }
                    v395.init(v396);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v395 = 6;
                    v69 = new long[6];
                    if (v69 == 0) {
                        // goto LABEL_4;
                    }
                    v395 = 0;
                    if (((int)(NativeSupport.raw(27249, v421))) != 0) {
                    } else {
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
                        v421 = v72.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v74 = NewGlobalRef(v421);
                        v71 = sub_46EF4360ED20(env, 27249, v74);
                    }
                    v395 = sub_46EF4360F510(env, v71);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v396 = 0;
                    v397.m256i_i32[0] = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    // label LABEL_95:
                    v402 = v395;
                    v416 = 0;
                    if (self.substring == 0) {
                        // goto LABEL_4;
                    }
                    if (v71 == 0) {
                        break;
                    }
                    v395 = v71.substring(v396);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(27251, v420))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v82 = NativeSupport.newString(stack);
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v420 = v82.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v84 = NewGlobalRef(v420);
                        v81 = sub_46EF4360ED20(env, 27251, v84);
                    }
                    if (self.getBytes == 0) {
                        // goto LABEL_4;
                    }
                    if (v395 != 0) {
                        v395 = v395.getBytes(v81);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v396 = 0;
                        v397.m256i_i64[0] = v395;
                        v397.m256i_i32[2] = 0;
                        if (v395 != 0) {
                            if ((v397.m256i_i32[2] < v395.length) && (v397.m256i_i32[2] >= 0)) {
                                v88 = GetPrimitiveArrayCritical(v395, 0);
                                v397.m256i_i32[0] = *(v88 + v397.m256i_i32[2]);
                                ReleasePrimitiveArrayCritical(v395, v88, 2);
                                v397.m256i_i64[0] = ((long)v397.m256i_u32[0]) << 56;
                                v397.m256i_i64[1] = v395;
                                v397.m256i_i32[4] = 1;
                                if ((v397.m256i_i32[4] < v395.length) && (v397.m256i_i32[4] >= 0)) {
                                    v90 = GetPrimitiveArrayCritical(v395, 0);
                                    v397.m256i_i32[2] = *(v90 + v397.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v395, v90, 2);
                                    v397.m256i_i64[2] = 2;
                                    v397.m256i_i64[0] = ((long)v397.m256i_u8[8]) << 48;
                                    v397.m256i_i64[1] = v395;
                                    if ((v397.m256i_i32[4] < v395.length) && (v397.m256i_i32[4] >= 0)) {
                                        v92 = GetPrimitiveArrayCritical(v395, 0);
                                        v397.m256i_i32[2] = *(v92 + v397.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v395, v92, 2);
                                        v397.m256i_i64[2] = 3;
                                        v397.m256i_i64[0] = ((long)v397.m256i_u8[8]) << 40;
                                        v397.m256i_i64[1] = v395;
                                        if ((v397.m256i_i32[4] < v395.length) && (v397.m256i_i32[4] >= 0)) {
                                            v94 = GetPrimitiveArrayCritical(v395, 0);
                                            v397.m256i_i32[2] = *(v94 + v397.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v395, v94, 2);
                                            v397.m256i_i64[2] = 4;
                                            v397.m256i_i64[0] = ((long)v397.m256i_u8[8]) << 32;
                                            v397.m256i_i64[1] = v395;
                                            if ((v397.m256i_i32[4] < v395.length) && (v397.m256i_i32[4] >= 0)) {
                                                v96 = GetPrimitiveArrayCritical(v395, 0);
                                                v397.m256i_i32[2] = *(v96 + v397.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v395, v96, 2);
                                                v397.m256i_i64[2] = 5;
                                                v397.m256i_i64[0] = (int)(v397.m256i_i32[2] << 24);
                                                v397.m256i_i64[1] = v395;
                                                if ((v397.m256i_i32[4] < v395.length) && (v397.m256i_i32[4] >= 0)) {
                                                    v98 = GetPrimitiveArrayCritical(v395, 0);
                                                    v397.m256i_i32[2] = *(v98 + v397.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v395, v98, 2);
                                                    v397.m256i_i64[2] = 6;
                                                    v397.m256i_i64[0] = v397.m256i_u8[8] << 16;
                                                    v397.m256i_i64[1] = v395;
                                                    if ((v397.m256i_i32[4] < v395.length) && (v397.m256i_i32[4] >= 0)) {
                                                        v100 = GetPrimitiveArrayCritical(v395, 0);
                                                        v397.m256i_i32[2] = *(v100 + v397.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v395, v100, 2);
                                                        v397.m256i_i64[2] = 7;
                                                        v397.m256i_i64[0] = (int)(v397.m256i_i16[4] << 8);
                                                        v397.m256i_i64[1] = v395;
                                                        if ((v397.m256i_i32[4] < v395.length) && (v397.m256i_i32[4] >= 0)) {
                                                            v102 = GetPrimitiveArrayCritical(v395, 0);
                                                            v397.m256i_i32[2] = *(v102 + v397.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v395, v102, 2);
                                                            v397.m256i_i64[0] = v397.m256i_u8[8];
                                                            v397.m256i_i64[1] = 0xFFFFFFFF;
                                                            *(v397.m256i_u64[1]) = *v397.m256i_i8;
                                                            v397.m256i_i64[0] = v397.m256i_i64[2];
                                                            v397.m256i_i32[2] = 8;
                                                            v104 = new byte[8];
                                                            v397.m256i_i64[1] = v104;
                                                            if (v104 == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v105 = 0 + 1;
                                                            while (1) {
                                                                v414 = 8;
                                                                v402 = v402;
                                                                v397.m256i_i64[2] = v104;
                                                                v397.m256i_i32[6] = 0;
                                                                v398 = (int)(SHIBYTE(v397.m256i_u64[1]));
                                                                v117 = jni_558(env);
                                                                if (v397.m256i_i32[6] >= v117) {
                                                                    break;
                                                                }
                                                                if (v397.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v104, v397.m256i_u32[6], 1, v398);
                                                                v397.m256i_i64[2] = v397.m256i_i64[1];
                                                                v397.m256i_i32[6] = 1;
                                                                v398 = (int)(SBYTE6(v397.m256i_u64[1]));
                                                                v119 = v397.m256i_i64[1].length;
                                                                if (v397.m256i_i32[6] >= v119) {
                                                                    break;
                                                                }
                                                                if (v397.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v397.m256i_i64[1], v397.m256i_u32[6], 1, v398);
                                                                v397.m256i_i64[2] = v397.m256i_i64[1];
                                                                v397.m256i_i32[6] = 2;
                                                                v398 = (int)(SBYTE5(v397.m256i_u64[1]));
                                                                v121 = v397.m256i_i64[1].length;
                                                                if (v397.m256i_i32[6] >= v121) {
                                                                    break;
                                                                }
                                                                if (v397.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v397.m256i_i64[1], v397.m256i_u32[6], 1, v398);
                                                                v397.m256i_i64[2] = v397.m256i_i64[1];
                                                                v397.m256i_i32[6] = 3;
                                                                v123 = (int)(v397.m256i_u64[1] >>> 32);
                                                                v123 = SBYTE4(v397.m256i_u64[1]);
                                                                v124 = v397.m256i_i64[1].length;
                                                                if (v397.m256i_i32[6] >= v124) {
                                                                    break;
                                                                }
                                                                if (v397.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v397.m256i_i64[1], v397.m256i_u32[6], 1, v123);
                                                                v397.m256i_i64[2] = v397.m256i_i64[1];
                                                                v397.m256i_i32[6] = 4;
                                                                v126 = v397.m256i_u64[1] >> 24;
                                                                v126 = SBYTE3(v397.m256i_u64[1]);
                                                                v127 = v397.m256i_i64[1].length;
                                                                if (v397.m256i_i32[6] >= v127) {
                                                                    break;
                                                                }
                                                                if (v397.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v397.m256i_i64[1], v397.m256i_u32[6], 1, v126);
                                                                v397.m256i_i64[2] = v397.m256i_i64[1];
                                                                v397.m256i_i32[6] = 5;
                                                                v129 = v397.m256i_u64[1] >> 16;
                                                                v129 = SBYTE2(v397.m256i_u64[1]);
                                                                v130 = v397.m256i_i64[1].length;
                                                                if (v397.m256i_i32[6] >= v130) {
                                                                    break;
                                                                }
                                                                if (v397.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v397.m256i_i64[1], v397.m256i_u32[6], 1, v129);
                                                                v397.m256i_i64[2] = v397.m256i_i64[1];
                                                                v397.m256i_i32[6] = 6;
                                                                v132 = v397.m256i_u64[1] >> 8;
                                                                v132 = SBYTE1(v397.m256i_u64[1]);
                                                                v133 = v397.m256i_i64[1].length;
                                                                if (v397.m256i_i32[6] >= v133) {
                                                                    break;
                                                                }
                                                                if (v397.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v397.m256i_i64[1], v397.m256i_u32[6], 1, v132);
                                                                v397.m256i_i64[2] = v397.m256i_i64[1];
                                                                v397.m256i_i32[6] = 7;
                                                                v398 = (int)(((int)(v397.m256i_u64[1] >>> 32)) >>> 32);
                                                                v398 = (byte)v397.m256i_u64[1];
                                                                v135 = v397.m256i_i64[1].length;
                                                                if ((v397.m256i_i32[6] >= v135) || (v397.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v397.m256i_i64[1], v397.m256i_u32[6], 1, v398);
                                                                v397.m256i_i64[1] = v395;
                                                                v397.m256i_i64[2] = v397.m256i_i64[1];
                                                                if (Cipher.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.doFinal == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v397.m256i_i64[1] == 0) {
                                                                    // goto LABEL_383;
                                                                }
                                                                v397.m256i_i64[1] = v397.m256i_i64[1].doFinal(v397.m256i_u64[2]);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v397.m256i_i32[4] = 0;
                                                                if (v397.m256i_i64[1] == 0) {
                                                                    // goto LABEL_383;
                                                                }
                                                                v139 = v397.m256i_i64[1].length;
                                                                if (v397.m256i_i32[4] >= v139) {
                                                                    break;
                                                                }
                                                                if (v397.m256i_i32[4] < 0) {
                                                                    break;
                                                                }
                                                                v140 = GetPrimitiveArrayCritical(v397.m256i_i64[1], 0);
                                                                v397.m256i_i32[2] = *(v140 + v397.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v397.m256i_i64[1], v140, 2);
                                                                v397.m256i_i64[1] = ((long)v397.m256i_u32[2]) << 56;
                                                                v397.m256i_i64[2] = v397.m256i_i64[1];
                                                                v397.m256i_i32[6] = 1;
                                                                v141 = v397.m256i_i64[1].length;
                                                                if (v397.m256i_i32[6] >= v141) {
                                                                    break;
                                                                }
                                                                if (v397.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v142 = GetPrimitiveArrayCritical(v397.m256i_i64[1], 0);
                                                                v397.m256i_i32[4] = *(v142 + v397.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v397.m256i_i64[1], v142, 2);
                                                                v397.m256i_i64[3] = 2;
                                                                v397.m256i_i64[1] = ((long)v397.m256i_u8[16]) << 48;
                                                                v397.m256i_i64[2] = v397.m256i_i64[1];
                                                                v143 = v397.m256i_i64[1].length;
                                                                if (v397.m256i_i32[6] >= v143) {
                                                                    break;
                                                                }
                                                                if (v397.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v144 = GetPrimitiveArrayCritical(v397.m256i_i64[1], 0);
                                                                v397.m256i_i32[4] = *(v144 + v397.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v397.m256i_i64[1], v144, 2);
                                                                v397.m256i_i64[3] = 3;
                                                                v397.m256i_i64[1] = ((long)v397.m256i_u8[16]) << 40;
                                                                v397.m256i_i64[2] = v397.m256i_i64[1];
                                                                v145 = v397.m256i_i64[1].length;
                                                                if (v397.m256i_i32[6] >= v145) {
                                                                    break;
                                                                }
                                                                if (v397.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v146 = GetPrimitiveArrayCritical(v397.m256i_i64[1], 0);
                                                                v397.m256i_i32[4] = *(v146 + v397.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v397.m256i_i64[1], v146, 2);
                                                                v397.m256i_i64[3] = 4;
                                                                v397.m256i_i64[1] = ((long)v397.m256i_u8[16]) << 32;
                                                                v397.m256i_i64[2] = v397.m256i_i64[1];
                                                                v147 = v397.m256i_i64[1].length;
                                                                if (v397.m256i_i32[6] >= v147) {
                                                                    break;
                                                                }
                                                                if (v397.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v148 = GetPrimitiveArrayCritical(v397.m256i_i64[1], 0);
                                                                v397.m256i_i32[4] = *(v148 + v397.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v397.m256i_i64[1], v148, 2);
                                                                v397.m256i_i64[3] = 5;
                                                                v397.m256i_i64[1] = (int)(v397.m256i_i32[4] << 24);
                                                                v397.m256i_i64[2] = v397.m256i_i64[1];
                                                                v149 = v397.m256i_i64[1].length;
                                                                if (v397.m256i_i32[6] >= v149) {
                                                                    break;
                                                                }
                                                                if (v397.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v150 = GetPrimitiveArrayCritical(v397.m256i_i64[1], 0);
                                                                v397.m256i_i32[4] = *(v150 + v397.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v397.m256i_i64[1], v150, 2);
                                                                v397.m256i_i64[3] = 6;
                                                                v397.m256i_i64[1] = v397.m256i_u8[16] << 16;
                                                                v397.m256i_i64[2] = v397.m256i_i64[1];
                                                                v151 = v397.m256i_i64[1].length;
                                                                if (v397.m256i_i32[6] >= v151) {
                                                                    break;
                                                                }
                                                                if (v397.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v152 = GetPrimitiveArrayCritical(v397.m256i_i64[1], 0);
                                                                v397.m256i_i32[4] = *(v152 + v397.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v397.m256i_i64[1], v152, 2);
                                                                v397.m256i_i64[3] = 7;
                                                                v397.m256i_i64[1] = (int)(v397.m256i_i16[8] << 8);
                                                                v397.m256i_i64[2] = v397.m256i_i64[1];
                                                                v153 = v397.m256i_i64[1].length;
                                                                if ((v397.m256i_i32[6] >= v153) || (v397.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                v154 = GetPrimitiveArrayCritical(v397.m256i_i64[1], 0);
                                                                v397.m256i_i32[4] = *(v154 + v397.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v397.m256i_i64[1], v154, 2);
                                                                v397.m256i_i64[3] = 255;
                                                                v397.m256i_i64[1] = v397.m256i_u8[16];
                                                                *(v397.m256i_u64[1]) = *v397.m256i_i8;
                                                                v397.m256i_i64[0] = v397.m256i_i64[2];
                                                                if (v416 >= 0xFF) {
                                                                } else {
                                                                    v155 = v416 + 1;
                                                                }
                                                                v416 = v155;
                                                                if (v397.m256i_i32[2] != 0) {
                                                                    if (v69 == 0) {
                                                                        // goto LABEL_383;
                                                                    }
                                                                    if ((((int)v396) >= v69.length) || (((int)v396) < 0)) {
                                                                        // goto LABEL_221;
                                                                    }
                                                                    SetLongArrayRegion(v69, (int)v396, 1, v397.m256i_i64[0]);
                                                                    v395 = v414;
                                                                    v396 = v402;
                                                                    if (((int)v414) < ((int)v402)) {
                                                                        if (((int)v416) == 255) {
                                                                        } else {
                                                                            v195 = v416 + 1;
                                                                        }
                                                                        v396 = v414;
                                                                        v198 = v414 + 8;
                                                                        v397.m256i_i32[0] = v414 + 8;
                                                                        // goto LABEL_95;
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)(NativeSupport.raw(27253, v419))) != 0) {
                                                                    } else {
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        v168 = NativeSupport.newString(stack);
                                                                        if (String.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (self.intern == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v419 = v168.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v170 = NewGlobalRef(v419);
                                                                        v162 = sub_46EF4360ED20(env, 27253, v170);
                                                                    }
                                                                    v395 = sub_46EF4360F510(env, v162);
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                } else {
                                                                    if (v395 == 0) {
                                                                        // goto LABEL_383;
                                                                    }
                                                                    if ((((int)v162) >= v395.length) || (((int)v162) < 0)) {
                                                                        // goto LABEL_221;
                                                                    }
                                                                    SetLongArrayRegion(v69, (int)v162, 1, v397.m256i_i64[0]);
                                                                    v395 = v414;
                                                                    v396 = v402;
                                                                    if (((int)v414) >= ((int)v402)) {
                                                                        nv.c = v69;
                                                                        v207 = new ConcurrentHashMap();
                                                                        if (v207 != 0) {
                                                                            if (v207 == 0) {
                                                                                // goto LABEL_383;
                                                                            }
                                                                            super.<init>();
                                                                            nv.d = v207;
                                                                            if (((int)(NativeSupport.raw(27257, v401))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v213 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v215 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v215[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v215[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v215[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v222 = MethodType.methodType();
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
                                                                                v402 = v213.findStatic();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v227 = new Class[2];
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v227[0] = Long.TYPE;
                                                                                v227[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v235 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v237 = new Object[3];
                                                                                v237[0] = v213;
                                                                                v237[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                                                                                v237[2] = v235;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v401 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v401 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v243 = NewGlobalRef(v401);
                                                                                v401 = sub_46EF4360ED20(env, 27257, v243);
                                                                            }
                                                                            v245 = new Object[2];
                                                                            v250 = Long.valueOf();
                                                                            v245[0] = v250;
                                                                            v251 = Long.valueOf();
                                                                            v245[1] = v251;
                                                                            v254 = InternalUtil.invokeSpread();
                                                                            v397.m256i_i64[0] = v14;
                                                                            if (((int)(NativeSupport.raw(27258, v401))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v256 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v258 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v258[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v258[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v258[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v265 = MethodType.methodType();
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
                                                                                v414 = v256.findStatic();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v270 = new Class[3];
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v270[0] = Object.class;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v270[1] = Long.TYPE;
                                                                                v270[2] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v279 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v281 = new Object[3];
                                                                                v281[0] = v256;
                                                                                v281[1] = "\u00c2";
                                                                                v281[2] = v279;
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v401 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v401 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v285 = NewGlobalRef(v401);
                                                                                v401 = sub_46EF4360ED20(env, 27258, v285);
                                                                            }
                                                                            v287 = new Object[3];
                                                                            v287[0] = v254;
                                                                            v292 = Long.valueOf();
                                                                            v287[1] = v292;
                                                                            v293 = Long.valueOf();
                                                                            v287[2] = v293;
                                                                            v296 = InternalUtil.invokeSpread();
                                                                            v397.m256i_i64[0] = v14;
                                                                            if (((int)(NativeSupport.raw(27259, v401))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v298 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v300 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v300[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v300[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v300[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v307 = MethodType.methodType();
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
                                                                                v414 = v298.findStatic();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v312 = new Class[2];
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v312[0] = Long.TYPE;
                                                                                v312[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v320 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v322 = new Object[3];
                                                                                v322[0] = v298;
                                                                                v322[1] = "\u00e6";
                                                                                v322[2] = v320;
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v401 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v401 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v326 = NewGlobalRef(v401);
                                                                                v401 = sub_46EF4360ED20(env, 27259, v326);
                                                                            }
                                                                            v328 = new Object[2];
                                                                            v333 = Long.valueOf();
                                                                            v328[0] = v333;
                                                                            v334 = Long.valueOf();
                                                                            v328[1] = v334;
                                                                            v338 = InternalUtil.invokeSpread();
                                                                            v397.m256i_i64[0] = 0x39647328AC07AC27;
                                                                            v397.m256i_i64[1] = v14;
                                                                            if (((int)(NativeSupport.raw(27260, v401))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v340 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v342 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v342[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v342[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v342[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v349 = MethodType.methodType();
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
                                                                                v402 = v340.findStatic();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v354 = new Class[4];
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v354[0] = Object.class;
                                                                                v354[1] = Object.class;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v354[2] = Long.TYPE;
                                                                                v354[3] = Long.TYPE;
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
                                                                                v366[0] = v340;
                                                                                v366[1] = "\u00c2";
                                                                                v366[2] = v364;
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v401 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v401 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v370 = NewGlobalRef(v401);
                                                                                v401 = sub_46EF4360ED20(env, 27260, v370);
                                                                            }
                                                                            v372 = new Object[4];
                                                                            v372[0] = v296;
                                                                            v372[1] = v338;
                                                                            v377 = Long.valueOf();
                                                                            v372[2] = v377;
                                                                            v378 = Long.valueOf();
                                                                            v372[3] = v378;
                                                                            v382 = InternalUtil.invokeSpread();
                                                                            nv.Y = v382;
                                                                        }
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)v416) == 255) {
                                                                    } else {
                                                                        v167 = v416 + 1;
                                                                    }
                                                                }
                                                                v403 = v167;
                                                                v396 = v414;
                                                                v112 = v414 + 8;
                                                                v397.m256i_i32[0] = v414 + 8;
                                                                if (String.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.substring == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v71 == 0) {
                                                                    // goto LABEL_383;
                                                                }
                                                                v395 = v71.substring(v396);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(27254, v418))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v174 = NativeSupport.newString(stack);
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v418 = v174.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v176 = NewGlobalRef(v418);
                                                                    v173 = sub_46EF4360ED20(env, 27254, v176);
                                                                }
                                                                if (self.getBytes == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v395 == 0) {
                                                                    // goto LABEL_383;
                                                                }
                                                                v395 = v395.getBytes(v173);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v396 = v105;
                                                                v397.m256i_i64[0] = v395;
                                                                v397.m256i_i32[2] = 0;
                                                                if (v395 == 0) {
                                                                    // goto LABEL_383;
                                                                }
                                                                if (v397.m256i_i32[2] >= v395.length) {
                                                                    // goto LABEL_221;
                                                                }
                                                                if (v397.m256i_i32[2] < 0) {
                                                                    // goto LABEL_221;
                                                                }
                                                                v179 = GetPrimitiveArrayCritical(v395, 0);
                                                                v397.m256i_i32[0] = *(v179 + v397.m256i_i32[2]);
                                                                ReleasePrimitiveArrayCritical(v395, v179, 2);
                                                                v397.m256i_i64[0] = ((long)v397.m256i_u32[0]) << 56;
                                                                v397.m256i_i64[1] = v395;
                                                                v397.m256i_i32[4] = 1;
                                                                if (v397.m256i_i32[4] >= v395.length) {
                                                                    // goto LABEL_221;
                                                                }
                                                                if (v397.m256i_i32[4] < 0) {
                                                                    // goto LABEL_221;
                                                                }
                                                                v181 = GetPrimitiveArrayCritical(v395, 0);
                                                                v397.m256i_i32[2] = *(v181 + v397.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v395, v181, 2);
                                                                v397.m256i_i64[2] = 2;
                                                                v397.m256i_i64[0] = ((long)v397.m256i_u8[8]) << 48;
                                                                v397.m256i_i64[1] = v395;
                                                                if (v397.m256i_i32[4] >= v395.length) {
                                                                    // goto LABEL_221;
                                                                }
                                                                if (v397.m256i_i32[4] < 0) {
                                                                    // goto LABEL_221;
                                                                }
                                                                v183 = GetPrimitiveArrayCritical(v395, 0);
                                                                v397.m256i_i32[2] = *(v183 + v397.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v395, v183, 2);
                                                                v397.m256i_i64[2] = 3;
                                                                v397.m256i_i64[0] = ((long)v397.m256i_u8[8]) << 40;
                                                                v397.m256i_i64[1] = v395;
                                                                if (v397.m256i_i32[4] >= v395.length) {
                                                                    // goto LABEL_221;
                                                                }
                                                                if (v397.m256i_i32[4] < 0) {
                                                                    // goto LABEL_221;
                                                                }
                                                                v185 = GetPrimitiveArrayCritical(v395, 0);
                                                                v397.m256i_i32[2] = *(v185 + v397.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v395, v185, 2);
                                                                v397.m256i_i64[2] = 4;
                                                                v397.m256i_i64[0] = ((long)v397.m256i_u8[8]) << 32;
                                                                v397.m256i_i64[1] = v395;
                                                                if (v397.m256i_i32[4] >= v395.length) {
                                                                    // goto LABEL_221;
                                                                }
                                                                if (v397.m256i_i32[4] < 0) {
                                                                    // goto LABEL_221;
                                                                }
                                                                v187 = GetPrimitiveArrayCritical(v395, 0);
                                                                v397.m256i_i32[2] = *(v187 + v397.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v395, v187, 2);
                                                                v397.m256i_i64[2] = 5;
                                                                v397.m256i_i64[0] = (int)(v397.m256i_i32[2] << 24);
                                                                v397.m256i_i64[1] = v395;
                                                                if (v397.m256i_i32[4] >= v395.length) {
                                                                    // goto LABEL_221;
                                                                }
                                                                if (v397.m256i_i32[4] < 0) {
                                                                    // goto LABEL_221;
                                                                }
                                                                v189 = GetPrimitiveArrayCritical(v395, 0);
                                                                v397.m256i_i32[2] = *(v189 + v397.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v395, v189, 2);
                                                                v397.m256i_i64[2] = 6;
                                                                v397.m256i_i64[0] = v397.m256i_u8[8] << 16;
                                                                v397.m256i_i64[1] = v395;
                                                                if (v397.m256i_i32[4] >= v395.length) {
                                                                    // goto LABEL_221;
                                                                }
                                                                if (v397.m256i_i32[4] < 0) {
                                                                    // goto LABEL_221;
                                                                }
                                                                v191 = GetPrimitiveArrayCritical(v395, 0);
                                                                v397.m256i_i32[2] = *(v191 + v397.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v395, v191, 2);
                                                                v397.m256i_i64[2] = 7;
                                                                v397.m256i_i64[0] = (int)(v397.m256i_i16[4] << 8);
                                                                v397.m256i_i64[1] = v395;
                                                                if ((v397.m256i_i32[4] >= v395.length) || (v397.m256i_i32[4] < 0)) {
                                                                    // goto LABEL_221;
                                                                }
                                                                v193 = GetPrimitiveArrayCritical(v395, 0);
                                                                v397.m256i_i32[2] = *(v193 + v397.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v395, v193, 2);
                                                                *v397.m256i_i8 = v397.m256i_u8[8] | ((int)v397.m256i_u64[0]);
                                                                *(v397.m256i_u64[1]) = *v397.m256i_i8;
                                                                v397.m256i_i64[0] = v397.m256i_i64[2];
                                                                v397.m256i_i32[2] = 8;
                                                                v397.m256i_i64[1] = new byte[8];
                                                                v105 = v105 + 1;
                                                                if (v397.m256i_i64[1] == 0) {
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
            // label LABEL_383:
            // label LABEL_384:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
