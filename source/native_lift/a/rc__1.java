package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/rc
public class rc {

    private static iq[] O; // [La/iq;
    private static iq[] Z; // [La/iq;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public rc() {
        // non-native constructor; body in original jar
    }

    static wX c(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3fab0570  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean K(Object[] arg0) {
            byte v16;
            long v19;
            long v23;
            long v25;
            long v30;
            long v31;
            long v35;
            long v37;
            long v38;
            long v44;
            long v45;
            long v49;
            long v57;
            long v58;
            long v63;
            long v65;
            long v68;
            long v74;
            long v77;
            long v83;
            long v86;
            long v88;
            long v94;
            long v96;
            long v97;
            long v99;
            long v102;
            long v105;
            long v107;
            long v113;
            long v115;
            long v123;
            long v126;
            long v128;
            long v134;
            long v137;
            long v139;
            long v140;
            long v146;
            long v147;
            long v151;
            long v153;
            long v154;
            long v156;
            long v163;
            long v165;
            long v171;
            long v172;
            long v177;
            long v179;
            long v182;
            long v183;
            long v185;
            long v191;
            long v192;
            long v196;
            long v201;
            long v210;
            long v212;
            long v214;
            long v220;
            long v225;
            long v231;
            long v234;
            long v236;
            long v242;
            long v246;
            long v251;
            long v252;
            long v256;
            long v257;
            long v261;
            long v263;
            long v270;
            long v275;
            long v284;
            long v286;
            long v292;
            long v296;
            long v297;
            long v301;
            long v303;
            long v310;
            long v315;
            long v324;
            long v326;
            long v333;
            long v339;
            long v345;
            long v348;
            long v353;
            Object[] v354 = new Object[6];
            long v355;
            long v358;

        if (arg0 == 0) {
            // goto LABEL_242;
        }
        if (arg0.length <= 3) {
            // label LABEL_3:
            // goto LABEL_243;
        }
        if ((arg0[3] instanceof i9) == 0) {
            // goto LABEL_64;
        }
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        if ((arg0[1] instanceof wX) == 0) {
            // goto LABEL_64;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof bf) == 0) {
            // label LABEL_64:
            // label LABEL_65:
            // goto LABEL_243;
        }
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        v16 = arg0[2] instanceof Long;
        if (v16 == 0) {
            // goto LABEL_65;
        }
        if (arg0[2] == 0) {
            // label LABEL_242:
            // label LABEL_243:
            return false;
        }
        v19 = arg0[2].longValue();
        v23 = rc.a ^ v19;
        if (((int)(NativeSupport.raw(21090, v353))) == 0) {
            v63 = Object.lookup();
            return false;
            v65 = new Class[3];
            v68 = env;
            NativeSupport.raw(a1, v65, 0, MethodHandles.Lookup.class);
            v65[1] = String.class;
            v65[2] = MethodType.class;
            v74 = MethodType.methodType();
            v355 = v63.findStatic();
            return false;
            v77 = new Class[2];
            v83 = GetStaticObjectField(Long.class);
            v77[0] = v83;
            v77[1] = Long.TYPE;
            v86 = MethodType.methodType();
            v88 = new Object[3];
            v88[0] = v63;
            v88[1] = "L";
            v88[2] = v86;
            v353 = InternalUtil.invokeMethodHandle();
            v353 = InternalUtil.spreadOf();
            v94 = NewGlobalRef(v353);
            v353 = sub_46EF4360ED20(a1, 21090, v94);
        }
        v25 = new Object[2];
        v30 = Long.valueOf();
        v25[0] = v30;
        v31 = Long.valueOf();
        v25[1] = v31;
        v35 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(21091, v353))) != 0) {
            // label LABEL_33:
            v37 = env;
            v38 = NativeSupport.raw(a1, 5, Object.class, 0, v25);
            v38[0] = arg0[3];
            v38[1] = arg0[0];
            v38[2] = arg0[1];
            v44 = Long.valueOf();
            v38[3] = v44;
            v45 = Long.valueOf();
            v38[4] = v45;
            v49 = InternalUtil.invokeSpread();
            if (v35 != 0) {
                // label LABEL_47:
                if (((v23 <= 0) || (v35 != 0)) || (((int)((int)(v49.booleanValue()))) == 0)) {
                    return false;
                }
                if (Object.class == 0) {
                    // goto LABEL_278;
                }
                // goto LABEL_278;
                if (arg0[3] != 0) {
                    arg0[3][0] = /*value unresolved*/ null;
                    v57 = env;
                    if (Long.valueOf == 0) {
                        // label LABEL_327:
                        v297 = NativeSupport.raw(a1);
                        // label LABEL_279:
                        v137 = env;
                        if ((NativeSupport.raw(a1, v297, Pl.class)) != 0) {
                            if (((int)(NativeSupport.raw(21108, v353))) == 0) {
                                v301 = Object.lookup();
                                return false;
                                v303 = new Class[3];
                                v303[0] = MethodHandles.Lookup.class;
                                v303[1] = String.class;
                                v303[2] = MethodType.class;
                                v310 = MethodType.methodType();
                                return false;
                                v301.findStatic();
                                return false;
                                v315 = new Class[3];
                                v315[0] = Object.class;
                                v315[1] = Long.TYPE;
                                v315[2] = Long.TYPE;
                                v324 = MethodType.methodType();
                                v326 = new Object[3];
                                v326[0] = v301;
                                v326[1] = "L";
                                v326[2] = v324;
                                v353 = InternalUtil.invokeMethodHandle();
                                v353 = InternalUtil.spreadOf();
                                v292 = NewGlobalRef(v353);
                                // label LABEL_310:
                                v353 = sub_46EF4360ED20(a1, 21108, v292);
                                // goto LABEL_231;
                            }
                            // goto LABEL_231;
                        }
                        // label LABEL_312:
                        v257 = env;
                        // goto LABEL_313;
                        // label LABEL_311:
                        NativeSupport.raw(a1);
                        // goto LABEL_312;
                    }
                    v58 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
                    0xBD5C098C4456BC47[0] = /*value unresolved*/ null;
                    v57 = env;
                    return false;
                    // goto LABEL_278;
                    // goto LABEL_327;
                } else {
                    v296 = env;
                    if (NullPointerException.class == 0) {
                        v297 = NativeSupport.raw(a1);
                        // goto LABEL_279;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // label LABEL_278:
                v297 = NativeSupport.exceptionOccurred();
                // goto LABEL_279;
            }
            if (((int)(NativeSupport.raw(a1, rc.class, rc.t, stack))) != 0) {
                return false;
            }
            if (((int)(NativeSupport.raw(21093, v353))) != 0) {
                // label LABEL_169:
                v139 = env;
                if (Object.class == 0) {
                    // goto LABEL_226;
                }
                v185 = NativeSupport.raw(a1, 3, Object.class, 0);
                v185[0] = arg0[1];
                if (Long.class == 0) {
                    // goto LABEL_143;
                }
                if (Long.class == 0) {
                    // goto LABEL_143;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_143;
                }
                v191 = Long.valueOf();
                v185[1] = v191;
                if (NativeSupport.hasException()) {
                    // goto LABEL_143;
                }
                v192 = Long.valueOf();
                v185[2] = v192;
                if (NativeSupport.hasException()) {
                    // goto LABEL_143;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_143;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_143;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_143;
                }
                v196 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_143;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_143;
                }
                if (Object.class == 0) {
                    // goto LABEL_143;
                }
                // goto LABEL_143;
                if (Long.class == 0) {
                    // goto LABEL_143;
                }
                if (Long.class == 0) {
                    // goto LABEL_143;
                }
                v139 = env;
                if (Long.valueOf == 0) {
                    // goto LABEL_226;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_143;
                }
                v201 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+4);
        // [invalid target] v23 ^ 0x5675BF1E991[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_143;
                }
                if (v196 != 0) {
                    v196[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_143;
                    }
                    if (arg0[0] != 0) {
                        arg0[0][0] = /*value unresolved*/ null;
                        v139 = env;
                        // goto LABEL_47;
                        // goto LABEL_143;
                        // label LABEL_226:
                        v154 = NativeSupport.raw(a1);
                        // goto LABEL_227;
                        // goto LABEL_143;
                    }
                }
                // goto LABEL_196;
            }
            if (Object.class == 0) {
                // goto LABEL_143;
            }
            if (lookup == 0) {
                // goto LABEL_143;
            }
            v212 = Object.lookup();
            // goto LABEL_143;
            v139 = env;
            if (Class.class == 0) {
                // goto LABEL_226;
            }
            v214 = NativeSupport.raw(a1, 3, Class.class, 0);
            v139 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_226;
            }
            NativeSupport.raw(a1, v214, 0, MethodHandles.Lookup.class);
            v139 = env;
            if (String.class == 0) {
                // goto LABEL_226;
            }
            NativeSupport.raw(a1, v214, 1, String.class);
            v139 = env;
            if (MethodType.class == 0) {
                // goto LABEL_226;
            }
            NativeSupport.raw(a1, v214, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_143;
            }
            v220 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            // goto LABEL_143;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_143;
            }
            v165 = env;
            v348 = NativeSupport.raw(a1, "a");
            v358 = v212.findStatic();
            // goto LABEL_143;
            v139 = env;
            if (Class.class == 0) {
                // goto LABEL_226;
            }
            v225 = NativeSupport.raw(a1, 3, Class.class, 0, v348, v220, MethodHandles.Lookup.class, v353);
            v139 = env;
            if (Object.class == 0) {
                // goto LABEL_226;
            }
            NativeSupport.raw(a1, v225, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_143;
            }
            v210 = env;
            if (Long.TYPE == 0) {
                // label LABEL_275:
                v154 = NativeSupport.raw(a1);
                // goto LABEL_227;
            }
            v231 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v225[1] = v231;
            v225[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_143;
            }
            v234 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            v139 = env;
            if (Object.class == 0) {
                // goto LABEL_226;
            }
            v236 = NativeSupport.raw(a1, 3, Object.class, 0, v225);
            v236[0] = v212;
            v236[1] = "G";
            v236[2] = v234;
            if (InternalUtil.class == 0) {
                // goto LABEL_143;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_143;
            }
            v353 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_143;
            }
            v353 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            v242 = NewGlobalRef(v353);
            v353 = sub_46EF4360ED20(a1, 21093, v242);
            // goto LABEL_169;
            // label LABEL_274:
            v154 = NativeSupport.raw(a1);
            // goto LABEL_227;
            // goto LABEL_96;
            // goto LABEL_123;
        }
        // label LABEL_96:
        v97 = NativeSupport.exceptionOccurred();
        // goto LABEL_124;
        v37 = env;
        if (Class.class == 0) {
            // goto LABEL_123;
        }
        v99 = NativeSupport.raw(a1, 3, Class.class, 0);
        v37 = env;
        // label LABEL_123:
        v97 = NativeSupport.raw(a1);
        // goto LABEL_124;
        NativeSupport.raw(a1, v99, 2, v102);
        if (methodType == 0) {
            // goto LABEL_96;
        }
        v105 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_96;
        }
        // goto LABEL_96;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_96;
        }
        v107 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, "a");
            v96.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_96;
            }
            if (Boolean.class == 0) {
                // goto LABEL_96;
            }
            v113 = env;
            v358 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v37 = env;
            if (Class.class == 0) {
                // goto LABEL_123;
            }
            v115 = NativeSupport.raw(a1, 5, Class.class, 0);
            v37 = env;
            if (Object.class == 0) {
                // goto LABEL_123;
            }
            NativeSupport.raw(a1, v115, 0, Object.class);
            v115[1] = Object.class;
            v115[2] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_96;
            }
            v113 = env;
            v123 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v115[3] = v123;
            v115[4] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_96;
            }
            v126 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_96;
            }
            v37 = env;
            v128 = NativeSupport.raw(a1, 3, Object.class, 0, v115, v105);
            v128[0] = v96;
            v128[1] = "G";
            v128[2] = v126;
            v353 = InternalUtil.invokeMethodHandle();
            v353 = InternalUtil.spreadOf();
            v134 = NewGlobalRef(v353);
            v353 = sub_46EF4360ED20(a1, 21091, v134);
            // goto LABEL_33;
            // goto LABEL_96;
            // goto LABEL_123;
            v97 = NativeSupport.raw(a1);
        } else {
            v97 = NativeSupport.raw(a1);
        }
        // label LABEL_124:
        v137 = env;
        if (Pl.class == 0) {
            // goto LABEL_311;
        }
        if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
            // goto LABEL_312;
        }
        if (((int)(NativeSupport.raw(21092, v353))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_143;
            }
            if (lookup == 0) {
                // goto LABEL_143;
            }
            v153 = Object.lookup();
            // goto LABEL_143;
            v139 = env;
            if (Class.class == 0) {
                // goto LABEL_226;
            }
            v156 = NativeSupport.raw(a1, 3, Class.class, 0);
            v139 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_226;
            }
            NativeSupport.raw(a1, v156, 0, MethodHandles.Lookup.class);
            v139 = env;
            if (String.class == 0) {
                // goto LABEL_226;
            }
            NativeSupport.raw(a1, v156, 1, String.class);
            v139 = env;
            if (MethodType.class == 0) {
                // goto LABEL_226;
            }
            NativeSupport.raw(a1, v156, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_143;
            }
            v163 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            // goto LABEL_143;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_143;
            }
            v165 = env;
            if (self.findStatic == 0) {
                // goto LABEL_274;
            }
            v345 = NativeSupport.raw(a1, "a");
            v153.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            if (Pl.class == 0) {
                NativeSupport.exceptionOccurred();
                // goto LABEL_312;
            }
            v171 = env;
            v172 = NativeSupport.raw(a1, 3, Class.class, 0, v345, v163, MethodHandles.Lookup.class);
            v171 = env;
            NativeSupport.raw(a1, v172, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_162;
            }
            v177 = env;
            if (Long.TYPE == 0) {
                v183 = NativeSupport.raw(a1);
                // goto LABEL_324;
            }
            v179 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v172[1] = v179;
            v172[2] = Long.TYPE;
            // label LABEL_162:
            // label LABEL_324:
            if ((v183 instanceof Pl) == 0) {
                v257 = env;
                // goto LABEL_313;
            }
            // goto LABEL_230;
            v171 = env;
            v333 = NativeSupport.raw(a1, 3, Object.class, 0, v172);
            v333[0] = v153;
            v333[1] = "L";
            v333[2] = v182;
            v353 = InternalUtil.invokeMethodHandle();
            v353 = InternalUtil.spreadOf();
            v339 = NewGlobalRef(v353);
            v353 = sub_46EF4360ED20(a1, 21092, v339);
            // goto LABEL_127;
            // goto LABEL_162;
            v183 = NativeSupport.raw(a1);
            // goto LABEL_324;
        }
        // label LABEL_127:
        v139 = env;
        if (Object.class == 0) {
            // goto LABEL_226;
        }
        v140 = NativeSupport.raw(a1, 3, Object.class, 0);
        v140[0] = v183;
        v146 = Long.valueOf();
        v140[1] = v146;
        v147 = Long.valueOf();
        v140[2] = v147;
        v151 = InternalUtil.invokeSpread();
        if (v151 != 0) {
            Throw();
            // goto LABEL_143;
        }
        // label LABEL_196:
        v210 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_143;
        // goto LABEL_275;
        // label LABEL_143:
        v154 = NativeSupport.exceptionOccurred();
        // label LABEL_227:
        v137 = env;
        if (Pl.class == 0) {
            // goto LABEL_311;
        }
        if ((NativeSupport.raw(a1, v154, Pl.class)) == 0) {
            // goto LABEL_312;
        }
        // label LABEL_230:
        if (((int)(NativeSupport.raw(21094, v353))) == 0) {
            v261 = Object.lookup();
            return false;
            v263 = new Class[3];
            v263[0] = MethodHandles.Lookup.class;
            v263[1] = String.class;
            v263[2] = MethodType.class;
            v270 = MethodType.methodType();
            return false;
            v261.findStatic();
            return false;
            v275 = new Class[3];
            v275[0] = Object.class;
            v275[1] = Long.TYPE;
            v275[2] = Long.TYPE;
            v284 = MethodType.methodType();
            v286 = new Object[3];
            v286[0] = v261;
            v286[1] = "L";
            v286[2] = v284;
            v353 = InternalUtil.invokeMethodHandle();
            v353 = InternalUtil.spreadOf();
            v292 = NewGlobalRef(v353);
            // goto LABEL_310;
        }
        // label LABEL_231:
        v246 = new Object[3];
        v246[0] = v154;
        v251 = Long.valueOf();
        v246[1] = v251;
        v252 = Long.valueOf();
        v246[2] = v252;
        v256 = InternalUtil.invokeSpread();
        if (v256 != 0) {
            v257 = env;
            // label LABEL_313:
            NativeSupport.raw(a1);
            return false;
        }
        // goto LABEL_242;
    }

    // native EA: 0x46ef3fab4760  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    static boolean t(Object[] arg0) {
        // assembly fallback; JNI calls observed: ExceptionCheck x163, ExceptionClear x29, ExceptionOccurred x56, GetArrayLength x2, GetObjectArrayElement x2, GetStaticLongField x1, GetStaticObjectField x34, IsInstanceOf x23, IsSameObject x1, NewGlobalRef x16, NewObjectArray x64, NewStringUTF x32, SetObjectArrayElement x188, Throw x6, ThrowNew x6
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef3fabdf70  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean j(Object[] arg0) {
            byte v10;
            long v17;
            long v19;
            long v24;
            long v25;
            long v29;
            long v33;
            long v38;
            long v39;
            long v43;
            long v49;
            long v54;
            long v55;
            long v59;
            long v62;
            long v63;
            long v69;
            long v70;
            long v74;
            long v78;
            long v80;
            long v87;
            long v92;
            long v98;
            long v101;
            long v103;
            long v109;
            long v111;
            long v113;
            long v120;
            long v125;
            long v128;
            long v136;
            long v138;
            long v144;
            long v146;
            long v148;
            long v151;
            long v156;
            long v162;
            long v170;
            long v173;
            long v175;
            long v181;
            long v183;
            long v185;
            long v186;
            long v187;
            long v189;
            long v192;
            long v193;
            long v199;
            long v200;
            long v204;
            long v206;
            long v207;
            long v209;
            long v216;
            long v218;
            long v225;
            long v227;
            long v234;
            long v237;
            long v239;
            long v245;
            long v247;
            long v249;
            long v251;
            long v258;
            long v263;
            long v272;
            long v274;
            long v280;
            long v284;
            long v286;
            long v293;
            long v295;
            long v301;
            long v302;
            long v307;
            long v309;
            long v312;
            long v314;
            long v320;
            long v324;
            long v326;
            long v332;
            long v338;
            long v344;
            long v346;
            long v349;
            long v351;
            long v357;
            long v359;
            long v365;
            long v366;
            long v370;
            long v371;
            long v378;
            long v383;
            long v384;
            long v385;
            long v389;
            long v391;
            long v398;
            long v403;
            long v412;
            long v414;
            long v423;
            long v426;
            long v435;
            long v437;
            long v441;
            long v442;
            long v443;
            long v444;
            long v446;
            long v447;

        v444 = 3;
        if (arg0 == 0) {
            // goto LABEL_67;
        }
        if (arg0.length <= 3) {
            // label LABEL_3:
            // goto LABEL_68;
        }
        v10 = arg0[3] instanceof Long;
        if (v10 == 0) {
            // label LABEL_72:
            // label LABEL_68:
            // goto LABEL_69;
        }
        if (arg0[3] == 0) {
            // label LABEL_67:
            // goto LABEL_68;
        }
        v443 = arg0[3].longValue();
        v17 = rc.a ^ v443;
        if (((int)(NativeSupport.raw(21097, v441))) == 0) {
            v78 = Object.lookup();
            return false;
            v80 = new Class[3];
            v80[0] = MethodHandles.Lookup.class;
            v80[1] = String.class;
            v80[2] = MethodType.class;
            v87 = MethodType.methodType();
            v446 = v78.findStatic();
            return false;
            v92 = new Class[2];
            v98 = GetStaticObjectField(Long.class);
            v92[0] = v98;
            v92[1] = Long.TYPE;
            v101 = MethodType.methodType();
            v103 = new Object[3];
            v103[0] = v78;
            v103[1] = "L";
            v103[2] = v101;
            v441 = InternalUtil.invokeMethodHandle();
            v441 = InternalUtil.spreadOf();
            v109 = NewGlobalRef(v441);
            v441 = sub_46EF4360ED20(a1, 21097, v109);
        }
        v19 = new Object[2];
        v24 = Long.valueOf();
        v19[0] = v24;
        v25 = Long.valueOf();
        v19[1] = v25;
        v29 = InternalUtil.invokeSpread();
        v444 = 2;
        if ((((int)v444) >= arg0.length) || ((v444 & 0x80000000) != 0)) {
            // goto LABEL_3;
        }
        v443 = arg0[v444];
        if ((v443 instanceof wX) == 0) {
            // goto LABEL_99;
        }
        if (((int)(NativeSupport.raw(21099, v441))) == 0) {
            v111 = Object.lookup();
            return false;
            v113 = new Class[3];
            v113[0] = MethodHandles.Lookup.class;
            v113[1] = String.class;
            v113[2] = MethodType.class;
            v120 = MethodType.methodType();
            return false;
            v111.findStatic();
            return false;
            v125 = new Class[3];
            v128 = env;
            NativeSupport.raw(a1, v125, 0, Object.class);
            v125[1] = Long.TYPE;
            v125[2] = Long.TYPE;
            v136 = MethodType.methodType();
            v138 = new Object[3];
            v138[0] = v111;
            v138[1] = "G";
            v138[2] = v136;
            v441 = InternalUtil.invokeMethodHandle();
            v441 = InternalUtil.spreadOf();
            v144 = NewGlobalRef(v441);
            v441 = sub_46EF4360ED20(a1, 21099, v144);
        }
        v33 = new Object[3];
        v33[0] = v443;
        v38 = Long.valueOf();
        v33[1] = v38;
        v39 = Long.valueOf();
        v33[2] = v39;
        v43 = InternalUtil.invokeSpread();
        v443 = 1;
        if ((((int)v443) >= arg0.length) || (((int)v443) < 0)) {
            // goto LABEL_3;
        }
        v442 = arg0[v443];
        if ((v442 instanceof tt) == 0) {
            // label LABEL_99:
            // goto LABEL_72;
        }
        if (((int)(NativeSupport.raw(21100, v441))) == 0) {
            v146 = Object.lookup();
            return false;
            v148 = new Class[3];
            v151 = env;
            NativeSupport.raw(a1, v148, 0, MethodHandles.Lookup.class);
            v148[1] = String.class;
            v148[2] = MethodType.class;
            v156 = MethodType.methodType();
            v447 = v146.findStatic();
            return false;
            v162 = new Class[4];
            v162[0] = Object.class;
            v162[1] = Object.class;
            v170 = GetStaticObjectField(Long.class);
            v162[2] = v170;
            v162[3] = Long.TYPE;
            v173 = MethodType.methodType();
            v175 = new Object[3];
            v175[0] = v146;
            v175[1] = "G";
            v175[2] = v173;
            v441 = InternalUtil.invokeMethodHandle();
            v441 = InternalUtil.spreadOf();
            v181 = NewGlobalRef(v441);
            v441 = sub_46EF4360ED20(a1, 21100, v181);
        }
        v49 = new Object[4];
        v49[0] = v442;
        v49[1] = v43;
        v54 = Long.valueOf();
        v49[2] = v54;
        v55 = Long.valueOf();
        v49[3] = v55;
        v59 = InternalUtil.invokeSpread();
        if (v29 != 0) {
            // label LABEL_52:
            if (((int)(NativeSupport.raw(21112, v441))) != 0) {
                // goto LABEL_53;
            }
            // label LABEL_181:
            v207 = NativeSupport.exceptionOccurred();
            // goto LABEL_213;
            v62 = env;
            v209 = NativeSupport.raw(a1, 3, Class.class, 0);
            v62 = env;
            NativeSupport.raw(a1, v209, 0, MethodHandles.Lookup.class);
            v62 = env;
            NativeSupport.raw(a1, v209, 1, String.class);
            v62 = env;
            NativeSupport.raw(a1, v209, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_181;
            }
            v216 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_181;
            }
            // goto LABEL_181;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_181;
            }
            v218 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, "a");
                v446 = v206.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_181;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_181;
                }
                v225 = env;
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v62 = env;
                if (Class.class == 0) {
                    // goto LABEL_212;
                }
                v227 = NativeSupport.raw(a1, 4, Class.class, 0);
                v62 = env;
                if (Object.class == 0) {
                    // goto LABEL_212;
                }
                NativeSupport.raw(a1, v227, 0, Object.class);
                v227[1] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_181;
                }
                v225 = env;
                v234 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v227[2] = v234;
                v227[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_181;
                }
                v237 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_181;
                }
                v62 = env;
                v239 = NativeSupport.raw(a1, 3, Object.class, 0, v227, v216);
                v239[0] = v206;
                v239[1] = "L";
                v239[2] = v237;
                v441 = InternalUtil.invokeMethodHandle();
                v441 = InternalUtil.spreadOf();
                v245 = NewGlobalRef(v441);
                v441 = sub_46EF4360ED20(a1, 21112, v245);
                // label LABEL_53:
                v62 = env;
                v63 = NativeSupport.raw(a1, 4, Object.class, 0, v49);
                v63[0] = v59;
                v63[1] = v59;
                v69 = Long.valueOf();
                v63[2] = v69;
                v70 = Long.valueOf();
                v63[3] = v70;
                v74 = InternalUtil.invokeSpread();
                v442 = (int)(v74.booleanValue());
                return false;
                // goto LABEL_181;
                // goto LABEL_212;
                // goto LABEL_181;
                // goto LABEL_212;
                v207 = NativeSupport.raw(a1);
            } else {
                v207 = NativeSupport.raw(a1);
            }
            // label LABEL_213:
            v247 = env;
            if ((NativeSupport.raw(a1, v207, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(21114, v441))) != 0) {
                    // goto LABEL_328;
                }
                v249 = Object.lookup();
                return false;
                v251 = new Class[3];
                v251[0] = MethodHandles.Lookup.class;
                v251[1] = String.class;
                v251[2] = MethodType.class;
                v258 = MethodType.methodType();
                return false;
                v249.findStatic();
                return false;
                v263 = new Class[3];
                v263[0] = Object.class;
                v263[1] = Long.TYPE;
                v263[2] = Long.TYPE;
                v272 = MethodType.methodType();
                v274 = new Object[3];
                v274[0] = v249;
                v274[1] = "L";
                v274[2] = v272;
                v441 = InternalUtil.invokeMethodHandle();
                v441 = InternalUtil.spreadOf();
                v280 = NewGlobalRef(v441);
                // goto LABEL_365;
            }
            // label LABEL_335:
            v385 = env;
            // label LABEL_336:
            NativeSupport.raw(a1, v207);
            return false;
            // label LABEL_334:
            NativeSupport.raw(a1);
            // goto LABEL_335;
            // label LABEL_212:
            v207 = NativeSupport.raw(a1);
            // goto LABEL_213;
        }
        if (v207 == 0) {
            return false;
        }
        // label LABEL_161:
        v186 = NativeSupport.exceptionOccurred();
        // goto LABEL_162;
        v185 = env;
        v442 = NativeSupport.raw(a1, v183, InternalUtil.q, v207);
        if (((int)v442) == 0) {
            return false;
        }
        v443 = 0;
        if ((((int)v443) >= arg0.length) || (((int)v443) < 0)) {
        } else {
            v442 = arg0[v443];
            if (bf.class == 0) {
                // goto LABEL_323;
            }
            if ((v442 instanceof bf) != 0) {
                if (((int)(NativeSupport.raw(21106, v441))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_323;
                    }
                    if (lookup == 0) {
                        // goto LABEL_323;
                    }
                    v324 = Object.lookup();
                    // goto LABEL_323;
                    v192 = env;
                    if (Class.class == 0) {
                        // goto LABEL_319;
                    }
                    v326 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v192 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_319;
                    }
                    NativeSupport.raw(a1, v326, 0, MethodHandles.Lookup.class);
                    v192 = env;
                    if (String.class == 0) {
                        // goto LABEL_319;
                    }
                    NativeSupport.raw(a1, v326, 1, String.class);
                    v192 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_319;
                    }
                    NativeSupport.raw(a1, v326, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_323;
                    }
                    v332 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_323;
                    }
                    // goto LABEL_323;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_323;
                    }
                    v295 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_374;
                    }
                    v437 = NativeSupport.raw(a1, "a");
                    v446 = v324.findStatic();
                    // goto LABEL_323;
                    v192 = env;
                    if (Class.class == 0) {
                        // goto LABEL_319;
                    }
                    v338 = NativeSupport.raw(a1, 4, Class.class, 0, v437, v332, MethodHandles.Lookup.class);
                    v192 = env;
                    if (Object.class == 0) {
                        // goto LABEL_319;
                    }
                    NativeSupport.raw(a1, v338, 0, Object.class);
                    v338[1] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_323;
                    }
                    v344 = env;
                    if (Long.TYPE == 0) {
                        // label LABEL_366:
                        v371 = NativeSupport.raw(a1);
                        // goto LABEL_324;
                    }
                    v346 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v338[2] = v346;
                    v338[3] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_323;
                    }
                    v349 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_323;
                    }
                    v192 = env;
                    if (Object.class == 0) {
                        // goto LABEL_319;
                    }
                    v351 = NativeSupport.raw(a1, 3, Object.class, 0, v338);
                    v351[0] = v324;
                    v351[1] = "G";
                    v351[2] = v349;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_323;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_323;
                    }
                    v441 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_323;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_323;
                    }
                    v441 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_323;
                    }
                    v357 = NewGlobalRef(v441);
                    v441 = sub_46EF4360ED20(a1, 21106, v357);
                }
                v192 = env;
                v359 = NativeSupport.raw(a1, 4, Object.class, 0);
                v359[0] = v442;
                v359[1] = v43;
                v365 = Long.valueOf();
                v359[2] = v365;
                v366 = Long.valueOf();
                v359[3] = v366;
                v370 = InternalUtil.invokeSpread();
                // goto LABEL_52;
                // goto LABEL_323;
                // goto LABEL_319;
            }
        }
        // label LABEL_321:
        v344 = env;
        NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
        // goto LABEL_323;
        // goto LABEL_366;
        // goto LABEL_161;
        v186 = NativeSupport.raw(a1);
        // label LABEL_162:
        v189 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_183;
        }
        if ((NativeSupport.raw(a1, v186, Pl.class)) != 0) {
            if (((int)(NativeSupport.raw(21104, v441))) != 0) {
                // goto LABEL_165;
            }
            if (Object.class == 0) {
                // goto LABEL_323;
            }
            if (lookup == 0) {
                // goto LABEL_323;
            }
            v284 = Object.lookup();
            // goto LABEL_323;
            v192 = env;
            if (Class.class == 0) {
                // goto LABEL_319;
            }
            v286 = NativeSupport.raw(a1, 3, Class.class, 0);
            v192 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_319;
            }
            NativeSupport.raw(a1, v286, 0, MethodHandles.Lookup.class);
            v192 = env;
            if (String.class == 0) {
                // goto LABEL_319;
            }
            NativeSupport.raw(a1, v286, 1, String.class);
            v192 = env;
            if (MethodType.class == 0) {
                // goto LABEL_319;
            }
            NativeSupport.raw(a1, v286, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_323;
            }
            v293 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_323;
            }
            // goto LABEL_323;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_323;
            }
            v295 = env;
            v435 = NativeSupport.raw(a1, "a");
            v446 = v284.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_323;
            }
            v301 = env;
            v302 = NativeSupport.raw(a1, 3, Class.class, 0, v435, v293, MethodHandles.Lookup.class);
            v301 = env;
            NativeSupport.raw(a1, v302, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_271;
            }
            v307 = env;
            if (Long.TYPE == 0) {
                v320 = NativeSupport.raw(a1);
                // goto LABEL_383;
            }
            v309 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v302[1] = v309;
            v302[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_271;
            }
            v312 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_271;
            }
            v301 = env;
            v314 = NativeSupport.raw(a1, 3, Object.class, 0, v302);
            v314[0] = v284;
            v314[1] = "L";
            v314[2] = v312;
            v441 = InternalUtil.invokeMethodHandle();
            v441 = InternalUtil.spreadOf();
            v426 = NewGlobalRef(v441);
            v441 = sub_46EF4360ED20(a1, 21104, v426);
            // label LABEL_165:
            v192 = env;
            v193 = NativeSupport.raw(a1, 3, Object.class, 0, v359);
            v193[0] = v186;
            if (Long.class == 0) {
                // goto LABEL_323;
            }
            if (Long.class == 0) {
                // goto LABEL_323;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_323;
            }
            v199 = Long.valueOf();
            v193[1] = v199;
            if (NativeSupport.hasException()) {
                // goto LABEL_323;
            }
            v200 = Long.valueOf();
            v193[2] = v200;
            if (NativeSupport.hasException()) {
                // goto LABEL_323;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_323;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_323;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_323;
            }
            v204 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_323;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_323;
            }
            if (v204 != 0) {
                Throw();
                // label LABEL_323:
                v371 = NativeSupport.exceptionOccurred();
                // goto LABEL_324;
            }
            // goto LABEL_321;
            // label LABEL_319:
            v371 = NativeSupport.raw(a1);
            // label LABEL_324:
            v247 = env;
            if (Pl.class == 0) {
                // goto LABEL_334;
            }
            if ((NativeSupport.raw(a1, v371, Pl.class)) == 0) {
                // goto LABEL_335;
            }
            // goto LABEL_326;
            // label LABEL_271:
            v320 = NativeSupport.exceptionOccurred();
            // label LABEL_383:
            if ((v320 instanceof Pl) == 0) {
                v385 = env;
                // goto LABEL_336;
            }
            // goto LABEL_327;
            v320 = NativeSupport.raw(a1);
            // goto LABEL_383;
            v187 = NativeSupport.exceptionOccurred();
            // label LABEL_183:
            // goto LABEL_335;
            // label LABEL_374:
            v371 = NativeSupport.raw(a1);
            // goto LABEL_324;
        }
        if ((v187 instanceof Pl) == 0) {
            // goto LABEL_335;
        }
        // label LABEL_326:
        // label LABEL_327:
        if (((int)(NativeSupport.raw(21111, v441))) == 0) {
            v389 = Object.lookup();
            return false;
            v391 = new Class[3];
            v391[0] = MethodHandles.Lookup.class;
            v391[1] = String.class;
            v391[2] = MethodType.class;
            v398 = MethodType.methodType();
            return false;
            v389.findStatic();
            return false;
            v403 = new Class[3];
            v403[0] = Object.class;
            v403[1] = Long.TYPE;
            v403[2] = Long.TYPE;
            v412 = MethodType.methodType();
            v414 = new Object[3];
            v414[0] = v389;
            v414[1] = "L";
            v414[2] = v412;
            v441 = InternalUtil.invokeMethodHandle();
            v441 = InternalUtil.spreadOf();
            v280 = NewGlobalRef(v441);
            // label LABEL_365:
            v441 = sub_46EF4360ED20(a1, 21111, v280);
        }
        // label LABEL_328:
        v378 = new Object[3];
        v378[0] = v187;
        v383 = Long.valueOf();
        v378[1] = v383;
        v384 = Long.valueOf();
        v378[2] = v384;
        v423 = InternalUtil.invokeSpread();
        if (v423 != 0) {
            v385 = env;
            // goto LABEL_336;
        }
        // label LABEL_69:
    }

    // native EA: 0x46ef3fac2b20  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean o(Object[] arg0) {
            byte v10;
            byte v15;
            long v20;
            long v25;
            long v26;
            long v30;
            long v32;
            long v33;
            long v39;
            long v40;
            long v44;
            long v46;
            long v48;
            long v51;
            long v54;
            long v59;
            long v63;
            long v69;
            long v72;
            long v74;
            long v80;
            long v82;
            long v83;
            long v89;
            long v90;
            long v94;
            long v96;
            long v97;
            long v99;
            long v101;
            long v104;
            long v107;
            long v114;
            long v118;
            long v121;
            long v125;
            long v128;
            long v131;
            long v133;
            long v139;
            long v141;
            long v142;
            long v149;
            long v153;
            long v156;
            long v160;
            long v163;
            long v166;
            long v168;
            long v174;
            long v177;
            long v183;
            long v184;
            long v188;
            byte v190;
            long v193;
            long v199;
            long v200;
            long v204;
            byte v206;
            long v207;
            long v211;
            long v212;
            long v218;
            long v219;
            long v223;
            long v225;
            long v226;
            long v228;
            long v229;
            byte v233;
            long v235;
            long v238;
            long v242;
            long v244;
            long v249;
            long v250;
            long v255;
            long v257;
            long v261;
            long v262;
            long v264;
            long v266;
            long v268;
            long v275;
            long v280;
            long v283;
            long v291;
            long v293;
            long v299;
            long v303;
            long v305;
            long v311;
            long v317;
            long v320;
            long v325;
            long v329;
            long v331;
            long v337;
            long v339;
            long v341;
            long v347;
            long v357;
            long v360;
            long v365;
            long v369;
            long v371;
            long v377;
            long v379;
            long v380;
            long v382;
            long v388;
            long v397;
            long v403;
            long v404;
            long v408;
            byte v410;
            long v412;
            long v414;
            long v420;
            long v425;
            long v431;
            long v434;
            long v436;
            long v442;
            long v445;
            long v451;
            long v452;
            long v456;
            long v461;
            long v463;
            long v470;
            long v475;
            long v478;
            long v486;
            long v488;
            long v498;
            long v499;
            long v501;
            long v505;
            long v508;
            long v513;
            long v514;
            long v515;
            long v516;

        if (arg0 == 0) {
            // goto LABEL_385;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_386;
        }
        v10 = arg0[2] instanceof Long;
        if (v10 == 0) {
            // goto LABEL_39;
        }
        if (arg0[2] == 0) {
            // label LABEL_385:
            // label LABEL_386:
            return false;
        }
        arg0[2].longValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v15 = arg0[0] instanceof i9;
        if (v15 == 0) {
            // label LABEL_39:
            // goto LABEL_386;
        }
        if (((int)(NativeSupport.raw(21110, v513))) == 0) {
            v514 = Object.lookup();
            return false;
            v51 = new Class[3];
            v54 = env;
            NativeSupport.raw(a1, v51, 0, MethodHandles.Lookup.class);
            v51[1] = String.class;
            v51[2] = MethodType.class;
            v59 = MethodType.methodType();
            v514 = v514.findStatic();
            return false;
            v63 = new Class[2];
            v69 = GetStaticObjectField(Long.class);
            v63[0] = v69;
            v63[1] = Long.TYPE;
            v72 = MethodType.methodType();
            v74 = new Object[3];
            v74[0] = v514;
            v74[1] = "L";
            v74[2] = v72;
            v513 = InternalUtil.invokeMethodHandle();
            v513 = InternalUtil.spreadOf();
            v80 = NewGlobalRef(v513);
            v513 = sub_46EF4360ED20(a1, 21110, v80);
        }
        v20 = new Object[2];
        v25 = Long.valueOf();
        v20[0] = v25;
        v26 = Long.valueOf();
        v20[1] = v26;
        v30 = InternalUtil.invokeSpread();
        if (v30 != 0) {
            // label LABEL_27:
            if (((int)(NativeSupport.raw(21122, v513))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_81;
                }
                if (lookup == 0) {
                    // goto LABEL_81;
                }
                v99 = Object.lookup();
                // goto LABEL_81;
                v32 = env;
                if (Class.class == 0) {
                    // goto LABEL_370;
                }
                v107 = NativeSupport.raw(a1, 3, Class.class, 0);
                v32 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_370;
                }
                NativeSupport.raw(a1, v107, 0, MethodHandles.Lookup.class);
                v32 = env;
                if (String.class == 0) {
                    // goto LABEL_370;
                }
                NativeSupport.raw(a1, v107, 1, String.class);
                v32 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_370;
                }
                NativeSupport.raw(a1, v107, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_81;
                }
                v114 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_81;
                }
                if (rc.class == 0) {
                    // goto LABEL_81;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_81;
                }
                v118 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_151;
                }
                v498 = NativeSupport.raw(a1, "a");
                v514 = v99.findStatic();
                // goto LABEL_81;
                v32 = env;
                if (Class.class == 0) {
                    // goto LABEL_370;
                }
                v121 = NativeSupport.raw(a1, 2, Class.class, 0, v498, v114);
                if (Long.class == 0) {
                    // goto LABEL_81;
                }
                v125 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_422;
                }
                v128 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v121[0] = v128;
                v121[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_81;
                }
                v131 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_81;
                }
                v32 = env;
                if (Object.class == 0) {
                    // goto LABEL_370;
                }
                v133 = NativeSupport.raw(a1, 3, Object.class, 0, v121);
                v133[0] = v99;
                v133[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                v133[2] = v131;
                if (InternalUtil.class == 0) {
                    // goto LABEL_81;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_81;
                }
                v513 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_81;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_81;
                }
                v513 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_81;
                }
                v139 = NewGlobalRef(v513);
                v513 = sub_46EF4360ED20(a1, 21122, v139);
            }
            v32 = env;
            if (Object.class == 0) {
                // goto LABEL_370;
            }
            v33 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_81;
            }
            if (Long.class == 0) {
                // goto LABEL_81;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_81;
            }
            v39 = Long.valueOf();
            v33[0] = v39;
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            v40 = Long.valueOf();
            v33[1] = v40;
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_81;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_81;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_81;
            }
            v44 = InternalUtil.invokeSpread();
            v46 = env;
            if (NativeSupport.hasException()) {
                // label LABEL_38:
                v48 = NativeSupport.raw(a1);
                // goto LABEL_371;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_81;
            }
            if (((int)(NativeSupport.raw(21127, v513))) != 0) {
                // label LABEL_140:
                v32 = env;
                if (Object.class == 0) {
                    // goto LABEL_370;
                }
                v177 = NativeSupport.raw(a1, 4, Object.class, 0, v33);
                v177[0] = arg0[0];
                v177[1] = v44;
                if (Long.class == 0) {
                    // goto LABEL_81;
                }
                if (Long.class == 0) {
                    // goto LABEL_81;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_81;
                }
                v183 = Long.valueOf();
                v177[2] = v183;
                if (NativeSupport.hasException()) {
                    // goto LABEL_81;
                }
                v184 = Long.valueOf();
                v177[3] = v184;
                if (NativeSupport.hasException()) {
                    // goto LABEL_81;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_81;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_81;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_81;
                }
                v188 = InternalUtil.invokeSpread();
                v46 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_38;
                }
                v190 = NativeSupport.raw(a1);
                v118 = env;
                if (v190 != 0) {
                    // goto LABEL_151;
                }
                if ((NativeSupport.raw(a1, arg0)) <= 1) {
                    // goto LABEL_324;
                }
                v125 = env;
                if ((NativeSupport.raw(a1, arg0[1], iq.class)) == 0) {
                    // label LABEL_324:
                    v125 = env;
                    NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
                    // goto LABEL_81;
                    // goto LABEL_422;
                }
                if (((int)(NativeSupport.raw(21129, v513))) != 0) {
                    // goto LABEL_329;
                }
                if (Object.class == 0) {
                    // goto LABEL_81;
                }
                if (lookup == 0) {
                    // goto LABEL_81;
                }
                v412 = Object.lookup();
                // goto LABEL_81;
                v32 = env;
                if (Class.class == 0) {
                    // goto LABEL_370;
                }
                v414 = NativeSupport.raw(a1, 3, Class.class, 0);
                v32 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_370;
                }
                NativeSupport.raw(a1, v414, 0, MethodHandles.Lookup.class);
                v32 = env;
                if (String.class == 0) {
                    // goto LABEL_370;
                }
                NativeSupport.raw(a1, v414, 1, String.class);
                v32 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_370;
                }
                NativeSupport.raw(a1, v414, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_81;
                }
                v420 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_81;
                }
                // goto LABEL_81;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_81;
                }
                v118 = env;
                v508 = NativeSupport.raw(a1, "a");
                v514 = v412.findStatic();
                // goto LABEL_81;
                v32 = env;
                if (Class.class == 0) {
                    // goto LABEL_370;
                }
                v425 = NativeSupport.raw(a1, 3, Class.class, 0, v508, v420);
                v32 = env;
                if (Object.class == 0) {
                    // goto LABEL_370;
                }
                NativeSupport.raw(a1, v425, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_81;
                }
                v125 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_422;
                }
                v431 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v425[1] = v431;
                v425[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_81;
                }
                v434 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_81;
                }
                v32 = env;
                if (Object.class == 0) {
                    // goto LABEL_370;
                }
                v436 = NativeSupport.raw(a1, 3, Object.class, 0, v425);
                v436[0] = v412;
                v436[1] = "G";
                v436[2] = v434;
                if (InternalUtil.class == 0) {
                    // goto LABEL_81;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_81;
                }
                v513 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_81;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_81;
                }
                v513 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_81;
                }
                v442 = NewGlobalRef(v513);
                v513 = sub_46EF4360ED20(a1, 21129, v442);
                // label LABEL_329:
                v32 = env;
                v397 = NativeSupport.raw(a1, 3, Object.class, 0, v177);
                v397[0] = arg0[1];
                if (Long.class == 0) {
                    // goto LABEL_81;
                }
                if (Long.class == 0) {
                    // goto LABEL_81;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_81;
                }
                v403 = Long.valueOf();
                v397[1] = v403;
                if (NativeSupport.hasException()) {
                    // goto LABEL_81;
                }
                v404 = Long.valueOf();
                v397[2] = v404;
                if (NativeSupport.hasException()) {
                    // goto LABEL_81;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_81;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_81;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_81;
                }
                v408 = InternalUtil.invokeSpread();
                v46 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_38;
                }
                v410 = NativeSupport.raw(a1);
                v125 = env;
                if (v410 == 0) {
                    NativeSupport.raw(a1, v188, v408);
                    return false;
                }
                // goto LABEL_422;
                // label LABEL_370:
                v48 = NativeSupport.raw(a1);
                // goto LABEL_371;
                // label LABEL_151:
                v48 = NativeSupport.raw(a1);
                // goto LABEL_371;
                // label LABEL_422:
                v48 = NativeSupport.raw(a1);
                // label LABEL_371:
                v264 = env;
                if ((NativeSupport.raw(a1, v48, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(21130, v513))) != 0) {
                        // goto LABEL_374;
                    }
                    v461 = Object.lookup();
                    return false;
                    v463 = new Class[3];
                    v463[0] = MethodHandles.Lookup.class;
                    v463[1] = String.class;
                    v463[2] = MethodType.class;
                    v470 = MethodType.methodType();
                    return false;
                    v461.findStatic();
                    return false;
                    v475 = new Class[3];
                    v478 = env;
                    NativeSupport.raw(a1, v475, 0, Object.class);
                    v475[1] = Long.TYPE;
                    v475[2] = Long.TYPE;
                    v486 = MethodType.methodType();
                    v488 = new Object[3];
                    v488[0] = v461;
                    v488[1] = "L";
                    v488[2] = v486;
                    v513 = InternalUtil.invokeMethodHandle();
                    v513 = InternalUtil.spreadOf();
                    v299 = NewGlobalRef(v513);
                    // label LABEL_420:
                    v513 = sub_46EF4360ED20(a1, 21130, v299);
                    // goto LABEL_374;
                }
                // label LABEL_390:
                v456 = env;
                // goto LABEL_391;
                // label LABEL_389:
                NativeSupport.raw(a1);
                // goto LABEL_390;
            }
            if (Object.class == 0) {
                // goto LABEL_81;
            }
            if (lookup == 0) {
                // goto LABEL_81;
            }
            v303 = Object.lookup();
            // goto LABEL_81;
            v32 = env;
            if (Class.class == 0) {
                // goto LABEL_370;
            }
            v305 = NativeSupport.raw(a1, 3, Class.class, 0);
            v32 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_370;
            }
            NativeSupport.raw(a1, v305, 0, MethodHandles.Lookup.class);
            v32 = env;
            if (String.class == 0) {
                // goto LABEL_370;
            }
            NativeSupport.raw(a1, v305, 1, String.class);
            v32 = env;
            if (MethodType.class == 0) {
                // goto LABEL_370;
            }
            NativeSupport.raw(a1, v305, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_81;
            }
            v311 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            if (rc.class == 0) {
                // goto LABEL_81;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_81;
            }
            v118 = env;
            if (self.findStatic == 0) {
                // goto LABEL_151;
            }
            v505 = NativeSupport.raw(a1, "a");
            v515 = v303.findStatic();
            // goto LABEL_81;
            v32 = env;
            if (Class.class == 0) {
                // goto LABEL_370;
            }
            v317 = NativeSupport.raw(a1, 4, Class.class, 0, v505, v311);
            v32 = env;
            if (Object.class == 0) {
                // goto LABEL_370;
            }
            NativeSupport.raw(a1, v317, 0, Object.class);
            v320 = env;
            NativeSupport.raw(a1, v317, 1, Object.class);
            v125 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_422;
            }
            v325 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v317[2] = v325;
            v317[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_81;
            }
            v329 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            v32 = env;
            if (Object.class == 0) {
                // goto LABEL_370;
            }
            v331 = NativeSupport.raw(a1, 3, Object.class, 0, v317);
            v331[0] = v303;
            v331[1] = "G";
            v331[2] = v329;
            if (InternalUtil.class == 0) {
                // goto LABEL_81;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_81;
            }
            v513 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_81;
            }
            v513 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            v337 = NewGlobalRef(v513);
            v513 = sub_46EF4360ED20(a1, 21127, v337);
            // goto LABEL_140;
            // label LABEL_81:
            v48 = NativeSupport.exceptionOccurred();
            // goto LABEL_371;
        }
        if (((int)(NativeSupport.raw(21113, v513))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_85;
            }
            if (lookup == 0) {
                // goto LABEL_85;
            }
            v101 = Object.lookup();
            // goto LABEL_85;
            v141 = env;
            if (Class.class == 0) {
                // goto LABEL_304;
            }
            v142 = NativeSupport.raw(a1, 3, Class.class, 0);
            v141 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_304;
            }
            NativeSupport.raw(a1, v142, 0, MethodHandles.Lookup.class);
            v141 = env;
            if (String.class == 0) {
                // goto LABEL_304;
            }
            NativeSupport.raw(a1, v142, 1, String.class);
            v141 = env;
            if (MethodType.class == 0) {
                // goto LABEL_304;
            }
            NativeSupport.raw(a1, v142, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_85;
            }
            v149 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
            if (rc.class == 0) {
                // goto LABEL_85;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_85;
            }
            v153 = env;
            if (self.findStatic == 0) {
                // goto LABEL_305;
            }
            v499 = NativeSupport.raw(a1, "a");
            v514 = v101.findStatic();
            // goto LABEL_85;
            v141 = env;
            if (Class.class == 0) {
                // goto LABEL_304;
            }
            v156 = NativeSupport.raw(a1, 2, Class.class, 0, v499, v149);
            if (Long.class == 0) {
                // goto LABEL_85;
            }
            v160 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_311;
            }
            v163 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v156[0] = v163;
            v156[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_85;
            }
            v166 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
            v141 = env;
            if (Object.class == 0) {
                // goto LABEL_304;
            }
            v168 = NativeSupport.raw(a1, 3, Object.class, 0, v156);
            v168[0] = v101;
            v168[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v168[2] = v166;
            if (InternalUtil.class == 0) {
                // goto LABEL_85;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_85;
            }
            v513 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_85;
            }
            v513 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
            v174 = NewGlobalRef(v513);
            v513 = sub_46EF4360ED20(a1, 21113, v174);
        }
        v82 = env;
        if (Object.class == 0) {
            // goto LABEL_170;
        }
        v83 = NativeSupport.raw(a1, 2, Object.class, 0, v20);
        if (Long.class == 0) {
            // goto LABEL_169;
        }
        if (Long.class == 0) {
            // goto LABEL_169;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_169;
        }
        v89 = Long.valueOf();
        v83[0] = v89;
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
        }
        v90 = Long.valueOf();
        v83[1] = v90;
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_169;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_169;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_169;
        }
        v94 = InternalUtil.invokeSpread();
        v96 = env;
        if (NativeSupport.hasException()) {
            v97 = NativeSupport.raw(a1);
            // goto LABEL_86;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_85;
        }
        if (((int)(NativeSupport.raw(21115, v513))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_85;
            }
            if (lookup == 0) {
                // goto LABEL_85;
            }
            v339 = Object.lookup();
            // goto LABEL_85;
            v141 = env;
            if (Class.class == 0) {
                // goto LABEL_304;
            }
            v341 = NativeSupport.raw(a1, 3, Class.class, 0);
            v141 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_304;
            }
            NativeSupport.raw(a1, v341, 0, MethodHandles.Lookup.class);
            v141 = env;
            if (String.class == 0) {
                // goto LABEL_304;
            }
            NativeSupport.raw(a1, v341, 1, String.class);
            v141 = env;
            if (MethodType.class == 0) {
                // goto LABEL_304;
            }
            NativeSupport.raw(a1, v341, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_85;
            }
            v347 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
            if (rc.class == 0) {
                // goto LABEL_85;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_85;
            }
            v153 = env;
            NativeSupport.raw(a1, "a");
            v515 = v339.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
            if (Boolean.class == 0) {
                // goto LABEL_85;
            }
            v160 = env;
            v516 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v141 = env;
            v357 = NativeSupport.raw(a1, 4, Class.class, 0);
            v141 = env;
            NativeSupport.raw(a1, v357, 0, Object.class);
            v360 = env;
            NativeSupport.raw(a1, v357, 1, Object.class);
            if (Long.class == 0) {
                // goto LABEL_85;
            }
            v160 = env;
            v365 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v357[2] = v365;
            v357[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_85;
            }
            v369 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
            v141 = env;
            v371 = NativeSupport.raw(a1, 3, Object.class, 0, v357, v347);
            v371[0] = v339;
            v371[1] = "G";
            v371[2] = v369;
            if (InternalUtil.class == 0) {
                // goto LABEL_85;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_85;
            }
            v513 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_85;
            }
            v513 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
            v377 = NewGlobalRef(v513);
            v513 = sub_46EF4360ED20(a1, 21115, v377);
            // goto LABEL_154;
            // goto LABEL_304;
            // goto LABEL_311;
            // label LABEL_304:
            v97 = NativeSupport.raw(a1);
            // goto LABEL_86;
            // label LABEL_311:
            v97 = NativeSupport.raw(a1);
            // label LABEL_86:
            v104 = env;
            if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                if ((v97 instanceof Pl) == 0) {
                    // goto LABEL_390;
                }
                // goto LABEL_215;
            }
            // label LABEL_173:
            if (((int)(NativeSupport.raw(21120, v513))) != 0) {
                // goto LABEL_174;
            }
            if (Object.class == 0) {
                // goto LABEL_189;
            }
            if (lookup == 0) {
                // goto LABEL_189;
            }
            v228 = Object.lookup();
            // goto LABEL_189;
            v211 = env;
            if (Class.class == 0) {
                // goto LABEL_211;
            }
            v235 = NativeSupport.raw(a1, 3, Class.class, 0);
            v211 = env;
            // label LABEL_211:
            v226 = NativeSupport.raw(a1);
            // goto LABEL_212;
            NativeSupport.raw(a1, v235, 2, v238);
            if (methodType == 0) {
                // goto LABEL_189;
            }
            v242 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_189;
            }
            // goto LABEL_189;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_189;
            }
            v244 = env;
            if (self.findStatic == 0) {
                v226 = NativeSupport.raw(a1);
                // goto LABEL_212;
            }
            v501 = NativeSupport.raw(a1, "a");
            v228.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_189;
            }
            if (Pl.class == 0) {
                v380 = NativeSupport.exceptionOccurred();
                // label LABEL_384:
                v456 = env;
                // label LABEL_391:
                NativeSupport.raw(a1, v380);
                return false;
            }
            v249 = env;
            v250 = NativeSupport.raw(a1, 3, Class.class, 0, v501, v242);
            v249 = env;
            NativeSupport.raw(a1, v250, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_210;
            }
            v255 = env;
            if (Long.TYPE == 0) {
                v262 = NativeSupport.raw(a1);
                // goto LABEL_321;
            }
            v257 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v250[1] = v257;
            v250[2] = Long.TYPE;
            // label LABEL_210:
            // label LABEL_321:
            v229 = env;
            // goto LABEL_191;
            v249 = env;
            v382 = NativeSupport.raw(a1, 3, Object.class, 0, v250);
            v382[0] = v228;
            v382[1] = "L";
            v382[2] = v261;
            v513 = InternalUtil.invokeMethodHandle();
            v513 = InternalUtil.spreadOf();
            v388 = NewGlobalRef(v513);
            v513 = sub_46EF4360ED20(a1, 21120, v388);
            // label LABEL_174:
            v211 = env;
            v212 = NativeSupport.raw(a1, 3, Object.class, 0);
            v212[0] = v262;
            v218 = Long.valueOf();
            v212[1] = v218;
            v219 = Long.valueOf();
            v212[2] = v219;
            v223 = InternalUtil.invokeSpread();
            v225 = env;
            if (NativeSupport.hasException()) {
                v226 = NativeSupport.raw(a1);
                // label LABEL_212:
                v264 = env;
                if (Pl.class == 0) {
                    // goto LABEL_389;
                }
                v233 = NativeSupport.raw(a1, v226, Pl.class);
                // goto LABEL_214;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v223 != 0) {
                    Throw(v223);
                } else {
                    v379 = env;
                    if (NullPointerException.class == 0) {
                        v226 = NativeSupport.raw(a1);
                        // goto LABEL_212;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_189:
            v226 = NativeSupport.exceptionOccurred();
            // goto LABEL_212;
            // goto LABEL_211;
            // goto LABEL_210;
            v262 = NativeSupport.raw(a1);
            // goto LABEL_321;
            // label LABEL_185:
            NativeSupport.raw(a1);
            // goto LABEL_390;
            // label LABEL_305:
            v97 = NativeSupport.raw(a1);
            // goto LABEL_86;
        }
        // label LABEL_154:
        v82 = env;
        v193 = NativeSupport.raw(a1, 4, Object.class, 0, v83);
        v193[0] = arg0[0];
        v193[1] = v94;
        v199 = Long.valueOf();
        v193[2] = v199;
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
        }
        v200 = Long.valueOf();
        v193[3] = v200;
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
        }
        v204 = InternalUtil.invokeSpread();
        v206 = v204.booleanValue();
        if (v206 == 0) {
            return false;
        }
        // goto LABEL_27;
        // goto LABEL_85;
        // goto LABEL_169;
        // label LABEL_85:
        v97 = NativeSupport.exceptionOccurred();
        // goto LABEL_86;
        // label LABEL_169:
        v207 = NativeSupport.exceptionOccurred();
        // goto LABEL_171;
        // label LABEL_170:
        v207 = NativeSupport.raw(a1);
        // label LABEL_171:
        v104 = env;
        if (Pl.class == 0) {
            // goto LABEL_185;
        }
        if ((NativeSupport.raw(a1, v207, Pl.class)) != 0) {
            // goto LABEL_173;
        }
        v229 = env;
        // label LABEL_191:
        v233 = NativeSupport.raw(a1, v207, Pl.class);
        // label LABEL_214:
        if (v233 == 0) {
            // goto LABEL_390;
        }
        // label LABEL_215:
        if (((int)(NativeSupport.raw(21121, v513))) == 0) {
            v266 = Object.lookup();
            return false;
            v268 = new Class[3];
            v268[0] = MethodHandles.Lookup.class;
            v268[1] = String.class;
            v268[2] = MethodType.class;
            v275 = MethodType.methodType();
            return false;
            v266.findStatic();
            return false;
            v280 = new Class[3];
            v283 = env;
            NativeSupport.raw(a1, v280, 0, Object.class);
            v280[1] = Long.TYPE;
            v280[2] = Long.TYPE;
            v291 = MethodType.methodType();
            v293 = new Object[3];
            v293[0] = v266;
            v293[1] = "L";
            v293[2] = v291;
            v513 = InternalUtil.invokeMethodHandle();
            v513 = InternalUtil.spreadOf();
            v299 = NewGlobalRef(v513);
            // goto LABEL_420;
        }
        // label LABEL_374:
        v445 = new Object[3];
        v445[0] = v207;
        v451 = Long.valueOf();
        v445[1] = v451;
        v452 = Long.valueOf();
        v445[2] = v452;
        v380 = InternalUtil.invokeSpread();
        if (v380 != 0) {
            // goto LABEL_384;
        }
        // goto LABEL_385;
    }

    // native EA: 0x46ef3fac7dc0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean A(Object[] arg0) {
            byte v10;
            long v17;
            long v22;
            long v23;
            long v27;
            long v33;
            long v38;
            long v39;
            long v43;
            long v45;
            long v46;
            long v52;
            long v53;
            long v57;
            byte v59;
            long v61;
            long v62;
            long v68;
            long v69;
            long v73;
            long v76;
            long v78;
            long v81;
            long v87;
            long v90;
            long v96;
            long v99;
            long v101;
            long v107;
            long v109;
            long v111;
            long v114;
            long v119;
            long v125;
            long v128;
            long v137;
            long v139;
            long v145;
            long v147;
            long v148;
            long v150;
            long v156;
            long v158;
            long v164;
            long v166;
            long v172;
            long v176;
            long v178;
            long v184;
            long v185;
            long v362;
            long v364;
            long v367;
            long v374;
            long v380;
            long v382;
            long v388;
            long v390;
            long v396;
            long v399;
            long v401;
            long v407;
            long v410;
            long v426;
            long v427;
            long v428;

        if (arg0 == 0) {
            // goto LABEL_284;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_285;
        }
        v10 = arg0[2] instanceof Long;
        if (v10 == 0) {
            // label LABEL_71:
            // goto LABEL_285;
        }
        if (arg0[2] == 0) {
            // label LABEL_284:
            // label LABEL_285:
            return false;
        }
        arg0[2].longValue();
        if (((int)(NativeSupport.raw(21116, v427))) == 0) {
            v76 = Object.lookup();
            return false;
            v78 = new Class[3];
            v81 = env;
            NativeSupport.raw(a1, v78, 0, MethodHandles.Lookup.class);
            v78[1] = String.class;
            v78[2] = MethodType.class;
            v87 = MethodType.methodType();
            v426 = v76.findStatic();
            return false;
            v90 = new Class[2];
            v96 = GetStaticObjectField(Long.class);
            v90[0] = v96;
            v90[1] = Long.TYPE;
            v99 = MethodType.methodType();
            v101 = new Object[3];
            v101[0] = v76;
            v101[1] = "L";
            v101[2] = v99;
            v427 = InternalUtil.invokeMethodHandle();
            v427 = InternalUtil.spreadOf();
            v107 = NewGlobalRef(v427);
            v427 = sub_46EF4360ED20(a1, 21116, v107);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof bf) == 0) {
            // goto LABEL_98;
        }
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        if ((arg0[1] instanceof wX) == 0) {
            // label LABEL_98:
            // goto LABEL_71;
        }
        if (((int)(NativeSupport.raw(21117, v427))) == 0) {
            v109 = Object.lookup();
            return false;
            v111 = new Class[3];
            v114 = env;
            NativeSupport.raw(a1, v111, 0, MethodHandles.Lookup.class);
            v111[1] = String.class;
            v111[2] = MethodType.class;
            v119 = MethodType.methodType();
            v428 = v109.findStatic();
            return false;
            v125 = new Class[4];
            v125[0] = Object.class;
            v128 = env;
            NativeSupport.raw(a1, v125, 1, Object.class);
            v125[2] = Long.TYPE;
            v125[3] = Long.TYPE;
            v137 = MethodType.methodType();
            v139 = new Object[3];
            v139[0] = v109;
            v139[1] = "G";
            v139[2] = v137;
            v427 = InternalUtil.invokeMethodHandle();
            v427 = InternalUtil.spreadOf();
            v145 = NewGlobalRef(v427);
            v427 = sub_46EF4360ED20(a1, 21117, v145);
        }
        v33 = new Object[4];
        v33[0] = arg0[0];
        v33[1] = arg0[1];
        v38 = Long.valueOf();
        v33[2] = v38;
        v39 = Long.valueOf();
        v33[3] = v39;
        v43 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(21118, v427))) != 0) {
            // goto LABEL_40;
        }
        if (Object.class == 0) {
            // goto LABEL_130;
        }
        if (lookup == 0) {
            // goto LABEL_130;
        }
        v147 = Object.lookup();
        // goto LABEL_130;
        v45 = env;
        if (Class.class == 0) {
            // goto LABEL_157;
        }
        v150 = NativeSupport.raw(a1, 3, Class.class, 0);
        v45 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_157;
        }
        NativeSupport.raw(a1, v150, 0, MethodHandles.Lookup.class);
        v45 = env;
        if (String.class == 0) {
            // goto LABEL_157;
        }
        NativeSupport.raw(a1, v150, 1, String.class);
        v45 = env;
        if (MethodType.class == 0) {
            // goto LABEL_157;
        }
        NativeSupport.raw(a1, v150, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_130;
        }
        v156 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_130;
        }
        // goto LABEL_130;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_130;
        }
        v158 = env;
        if (self.findStatic == 0) {
            v148 = NativeSupport.raw(a1);
            // goto LABEL_158;
        }
        NativeSupport.raw(a1, "a");
        v147.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_130;
        }
        if (Boolean.class == 0) {
            // goto LABEL_130;
        }
        v164 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_261;
        }
        v428 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v45 = env;
        if (Class.class == 0) {
            // goto LABEL_157;
        }
        v166 = NativeSupport.raw(a1, 3, Class.class, 0);
        v45 = env;
        if (Object.class == 0) {
            // goto LABEL_157;
        }
        NativeSupport.raw(a1, v166, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_130:
            v148 = NativeSupport.exceptionOccurred();
            // goto LABEL_158;
        }
        v164 = env;
        v172 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v166[1] = v172;
        v166[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_130;
        }
        v176 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_130;
        }
        v45 = env;
        if (Object.class == 0) {
            // goto LABEL_157;
        }
        v178 = NativeSupport.raw(a1, 3, Object.class, 0, v166, v156);
        v178[0] = v147;
        v178[1] = "G";
        v178[2] = v176;
        if (InternalUtil.class == 0) {
            // goto LABEL_130;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_130;
        }
        v427 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_130;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_130;
        }
        v427 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_130;
        }
        v184 = NewGlobalRef(v427);
        v427 = sub_46EF4360ED20(a1, 21118, v184);
        // label LABEL_40:
        v45 = env;
        if (Object.class == 0) {
            // label LABEL_157:
            v148 = NativeSupport.raw(a1);
            // goto LABEL_158;
        }
        v46 = NativeSupport.raw(a1, 3, Object.class, 0, v33);
        v46[0] = v43;
        if (Long.class == 0) {
            // goto LABEL_130;
        }
        if (Long.class == 0) {
            // goto LABEL_130;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_130;
        }
        v52 = Long.valueOf();
        v46[1] = v52;
        if (NativeSupport.hasException()) {
            // goto LABEL_130;
        }
        v53 = Long.valueOf();
        v46[2] = v53;
        if (NativeSupport.hasException()) {
            // goto LABEL_130;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_130;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_130;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_130;
        }
        v57 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_130;
        }
        if (Boolean.class == 0) {
            // goto LABEL_130;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_130;
        }
        v59 = v57.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_130;
        }
        if ((v27 == 0) && (v59 == 0)) {
            if (((int)(NativeSupport.raw(21123, v427))) != 0) {
                // goto LABEL_56;
            }
            v185 = NativeSupport.exceptionOccurred();
            v364 = env;
            if ((NativeSupport.raw(a1, v185, Pl.class)) == 0) {
                if ((v185 instanceof Pl) == 0) {
                    // goto LABEL_289;
                }
                // goto LABEL_272;
            }
            // goto LABEL_204;
            // goto LABEL_365;
            // goto LABEL_360;
            v61 = env;
            if (Class.class == 0) {
                // goto LABEL_361;
            }
            v374 = NativeSupport.raw(a1, 3, Class.class, 0);
            v61 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_361;
            }
            NativeSupport.raw(a1, v374, 0, MethodHandles.Lookup.class);
            v61 = env;
            if (String.class == 0) {
                // goto LABEL_361;
            }
            NativeSupport.raw(a1, v374, 1, String.class);
            v61 = env;
            if (MethodType.class == 0) {
                // goto LABEL_361;
            }
            NativeSupport.raw(a1, v374, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_360;
            }
            v380 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_360;
            }
            // goto LABEL_360;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_360;
            }
            v382 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, "a");
                v426 = v362.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_360;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_360;
                }
                v388 = env;
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v61 = env;
                if (Class.class == 0) {
                    // goto LABEL_361;
                }
                v390 = NativeSupport.raw(a1, 3, Class.class, 0);
                v61 = env;
                if (Object.class == 0) {
                    // goto LABEL_361;
                }
                NativeSupport.raw(a1, v390, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_360;
                }
                v388 = env;
                v396 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v390[1] = v396;
                v390[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_360;
                }
                v399 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_360;
                }
                v61 = env;
                v401 = NativeSupport.raw(a1, 3, Object.class, 0, v390, v380);
                v401[0] = v362;
                v401[1] = "G";
                v401[2] = v399;
                v427 = InternalUtil.invokeMethodHandle();
                v427 = InternalUtil.spreadOf();
                v410 = NewGlobalRef(v427);
                v427 = sub_46EF4360ED20(a1, 21123, v410);
                // label LABEL_56:
                v61 = env;
                v62 = NativeSupport.raw(a1, 3, Object.class, 0);
                v62[0] = v43;
                v68 = Long.valueOf();
                v62[1] = v68;
                v69 = Long.valueOf();
                v62[2] = v69;
                v73 = InternalUtil.invokeSpread();
                v73.booleanValue();
                return false;
                // goto LABEL_360;
                // goto LABEL_361;
                // label LABEL_360:
                v407 = NativeSupport.exceptionOccurred();
                // goto LABEL_362;
                // label LABEL_361:
                v407 = NativeSupport.raw(a1);
                // goto LABEL_362;
                v407 = NativeSupport.raw(a1);
            } else {
                v407 = NativeSupport.raw(a1);
            }
            // label LABEL_362:
            v364 = env;
            if ((NativeSupport.raw(a1, v407, Pl.class)) == 0) {
                v367 = env;
                // goto LABEL_329;
            }
            // goto LABEL_204;
            // label LABEL_365:
            NativeSupport.raw(a1);
            // goto LABEL_289;
        }
    }

    // native EA: 0x46ef3facc2b0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean C(Object[] arg0) {
            byte v10;
            int v14;
            long v21;
            long v26;
            long v27;
            long v31;
            long v33;
            long v38;
            long v39;
            long v43;
            long v50;
            long v52;
            long v58;
            long v64;
            long v74;
            long v76;
            long v82;
            long v85;
            long v86;
            long v91;
            long v92;
            long v96;
            long v98;
            long v100;
            long v101;
            long v108;
            long v110;
            long v115;
            long v117;
            long v118;
            long v124;
            long v127;
            long v129;
            long v135;
            long v137;
            long v139;
            long v144;
            long v145;
            long v149;
            byte v151;
            int v152;
            int v153;
            long v156;
            long v158;
            long v160;
            long v161;
            long v168;
            long v170;
            long v176;
            long v183;
            long v186;
            long v188;
            long v194;
            long v196;
            long v201;
            long v202;
            long v206;
            byte v208;
            long v211;
            long v214;
            long v219;
            long v223;
            long v229;
            long v232;
            long v234;
            long v240;
            long v243;
            long v246;
            long v251;
            long v254;
            long v260;
            long v263;
            long v265;
            long v269;
            long v270;
            long v272;
            long v273;
            long v275;
            long v277;
            byte v280;
            long v281;
            long v285;
            long v286;
            long v292;
            long v293;
            long v297;
            long v299;
            long v300;
            long v302;
            long v304;
            long v307;
            long v311;
            long v313;
            long v319;
            long v320;
            long v325;
            long v327;
            long v330;
            long v332;
            long v338;
            long v340;
            long v342;
            long v343;
            long v349;
            long v350;
            long v354;
            long v356;
            long v357;
            long v359;
            long v361;
            long v368;
            long v370;
            long v377;
            long v378;
            long v383;
            long v385;
            long v388;
            long v390;
            long v396;
            long v405;
            long v406;
            long v412;
            long v413;
            long v417;
            long v419;
            long v420;
            long v422;
            long v423;
            byte v426;
            long v428;
            long v435;
            long v437;
            long v443;
            long v444;
            long v449;
            long v451;
            long v454;
            long v456;
            long v462;
            long v465;
            long v471;
            long v472;
            long v476;
            long v479;
            long v481;
            long v488;
            long v494;
            long v503;
            long v505;
            long v511;
            long v515;
            long v517;
            long v519;
            long v521;
            long v523;
            long v525;
            long v536;
            long v538;
            long v540;
            long v544;
            long v545;
            long v546;
            long v547;
            long v550;
            long v552;
            long v554;

        if (arg0 == 0) {
            // goto LABEL_419;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_420;
        }
        if (Integer.class == 0) {
            // goto LABEL_422;
        }
        v10 = arg0[2] instanceof Integer;
        if (v10 == 0) {
            // label LABEL_192:
            // goto LABEL_420;
        }
        if (Integer.class == 0) {
            // goto LABEL_422;
        }
        if (self.intValue == 0) {
            // goto LABEL_422;
        }
        if (arg0[2] == 0) {
            // goto LABEL_419;
        }
        v14 = arg0[2].intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_422;
        }
        if (arg0.length <= 4) {
            // goto LABEL_3;
        }
        if ((arg0[4] instanceof Integer) == 0) {
            // label LABEL_193:
            // goto LABEL_192;
        }
        if (arg0[4] == 0) {
            // label LABEL_419:
            // label LABEL_420:
            // goto LABEL_422;
        }
        arg0[4].intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_422;
        }
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        if ((arg0[1] instanceof Integer) == 0) {
            // goto LABEL_193;
        }
        if (arg0[1] == 0) {
            // goto LABEL_419;
        }
        arg0[1].intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_422;
        }
        if (rc.class == 0) {
            // goto LABEL_422;
        }
        if (rc.a == 0) {
            // goto LABEL_422;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_422;
        }
        if (((int)(NativeSupport.raw(21131, v544))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_422;
            }
            if (lookup == 0) {
                // goto LABEL_422;
            }
            v545 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_422;
            }
            // goto LABEL_422;
            if (Class.class == 0) {
                // goto LABEL_422;
            }
            v211 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_422;
            }
            v214 = env;
            NativeSupport.raw(a1, v211, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_422;
            }
            v211[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_422;
            }
            v211[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_422;
            }
            v219 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_422;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_422;
            }
            if (self.findStatic == 0) {
                // goto LABEL_422;
            }
            v545 = v545.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_422;
            }
            // goto LABEL_422;
            if (Class.class == 0) {
                // goto LABEL_422;
            }
            v223 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_422;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_422;
            }
            v229 = GetStaticObjectField(Long.class);
            v223[0] = v229;
            v223[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_422;
            }
            v232 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_422;
            }
            if (Object.class == 0) {
                // goto LABEL_422;
            }
            v234 = new Object[3];
            v234[0] = v545;
            v234[1] = "L";
            v234[2] = v232;
            if (InternalUtil.class == 0) {
                // goto LABEL_422;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_422;
            }
            v544 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_422;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_422;
            }
            v544 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_422;
            }
            v240 = NewGlobalRef(v544);
            v544 = sub_46EF4360ED20(a1, 21131, v240);
        }
        if (Object.class == 0) {
            // goto LABEL_422;
        }
        v21 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_422;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_422;
        }
        v26 = Long.valueOf();
        v21[0] = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_422;
        }
        v27 = Long.valueOf();
        v21[1] = v27;
        if (NativeSupport.hasException()) {
            // goto LABEL_422;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_422;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_422;
        }
        v31 = InternalUtil.invokeSpread();
        if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
            // goto LABEL_422;
        }
        if (((int)(NativeSupport.raw(21133, v544))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_422;
            }
            if (lookup == 0) {
                // goto LABEL_422;
            }
            v546 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_422;
            }
            // goto LABEL_422;
            if (Class.class == 0) {
                // goto LABEL_422;
            }
            v243 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_422;
            }
            v246 = env;
            NativeSupport.raw(a1, v243, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_422;
            }
            v243[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_422;
            }
            v243[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_422;
            }
            v251 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_422;
            }
            // goto LABEL_422;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_422;
            }
            if (self.findStatic == 0) {
                // goto LABEL_422;
            }
            v547 = v546.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_422;
            }
            if (iq[].class == 0) {
                // goto LABEL_422;
            }
            if (Class.class == 0) {
                // goto LABEL_422;
            }
            v254 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_422;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_422;
            }
            v260 = GetStaticObjectField(Long.class);
            v254[0] = v260;
            v254[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_422;
            }
            v263 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_422;
            }
            if (Object.class == 0) {
                // goto LABEL_422;
            }
            v265 = new Object[3];
            v265[0] = v546;
            v265[1] = "L";
            v265[2] = v263;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_422;
            }
            v544 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_422;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_422;
            }
            v544 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_422;
            }
            v269 = NewGlobalRef(v544);
            v544 = sub_46EF4360ED20(a1, 21133, v269);
        }
        if (Object.class == 0) {
            // goto LABEL_422;
        }
        v33 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_422;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_422;
        }
        v38 = Long.valueOf();
        v33[0] = v38;
        if (NativeSupport.hasException()) {
            // goto LABEL_422;
        }
        v39 = Long.valueOf();
        v33[1] = v39;
        if (NativeSupport.hasException()) {
            // goto LABEL_422;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_422;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_422;
        }
        v43 = InternalUtil.invokeSpread();
        if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
            // goto LABEL_422;
        }
        if (v43 == 0) {
            // goto LABEL_419;
        }
        if (v43.length <= 0) {
            // goto LABEL_422;
        }
        while (1) {
            v545 = 0;
            if (v43 == 0) {
                // goto LABEL_419;
            }
            if (((int)v545) >= v43.length) {
                // goto LABEL_3;
            }
            v552 = v43[(int)v545];
            if (arg0 == 0) {
                // goto LABEL_419;
            }
            if (arg0.length <= 3) {
                // goto LABEL_3;
            }
            if (wX.class == 0) {
                // goto LABEL_422;
            }
            if ((arg0[3] instanceof wX) == 0) {
                // goto LABEL_193;
            }
            if (((int)(NativeSupport.raw(21134, v544))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_422;
                }
                if (lookup == 0) {
                    // goto LABEL_422;
                }
                v50 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_422;
                }
                // goto LABEL_422;
                if (Class.class == 0) {
                    // goto LABEL_422;
                }
                v52 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_422;
                }
                v52[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_422;
                }
                v52[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_422;
                }
                v52[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_422;
                }
                v58 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_422;
                }
                // goto LABEL_422;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_422;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_422;
                }
                v550 = v50.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_422;
                }
                // goto LABEL_422;
                if (Class.class == 0) {
                    // goto LABEL_422;
                }
                v64 = new Class[4];
                if (Object.class == 0) {
                    // goto LABEL_422;
                }
                v64[0] = Object.class;
                v64[1] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_422;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_422;
                }
                v64[2] = Long.TYPE;
                v64[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_422;
                }
                v74 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_422;
                }
                if (Object.class == 0) {
                    // goto LABEL_422;
                }
                v76 = new Object[3];
                v76[0] = v50;
                v76[1] = "G";
                v76[2] = v74;
                if (InternalUtil.class == 0) {
                    // goto LABEL_422;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_422;
                }
                v544 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_422;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_422;
                }
                v544 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_422;
                }
                v82 = NewGlobalRef(v544);
                v544 = sub_46EF4360ED20(a1, 21134, v82);
            }
            if (Object.class == 0) {
                // goto LABEL_422;
            }
            v85 = new Object[4];
            v85[0] = arg0[3];
            v86 = env;
            NativeSupport.raw(a1, v85, 1, v552);
            if (Long.class == 0) {
                // goto LABEL_422;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_422;
            }
            v91 = Long.valueOf();
            v85[2] = v91;
            if (NativeSupport.hasException()) {
                // goto LABEL_422;
            }
            v92 = Long.valueOf();
            v85[3] = v92;
            if (NativeSupport.hasException()) {
                // goto LABEL_422;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_422;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_422;
            }
            v96 = InternalUtil.invokeSpread();
            if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                // goto LABEL_422;
            }
            if ((v14 < 0) || (v31 != 0)) {
                if (v31 != 0) {
                    // goto LABEL_422;
                }
                // goto LABEL_137;
            }
            if (arg0.length <= 5) {
                v115 = env;
                NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                // label LABEL_250:
                v272 = NativeSupport.exceptionOccurred();
                // label LABEL_251:
                v275 = env;
                if (Pl.class == 0) {
                    // goto LABEL_458;
                }
                if ((NativeSupport.raw(a1, v272, Pl.class)) == 0) {
                    v277 = env;
                    // label LABEL_254:
                    v280 = NativeSupport.raw(a1, v272, Pl.class);
                    // label LABEL_307:
                    if (v280 == 0) {
                        // goto LABEL_459;
                    }
                    // label LABEL_308:
                    if (((int)(NativeSupport.raw(21139, v544))) != 0) {
                        // goto LABEL_309;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_323;
                    }
                    if (lookup == 0) {
                        // goto LABEL_323;
                    }
                    v359 = Object.lookup();
                    // goto LABEL_323;
                    v342 = env;
                    if (Class.class == 0) {
                        // goto LABEL_349;
                    }
                    v361 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v342 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_349;
                    }
                    NativeSupport.raw(a1, v361, 0, MethodHandles.Lookup.class);
                    v342 = env;
                    if (String.class == 0) {
                        // goto LABEL_349;
                    }
                    NativeSupport.raw(a1, v361, 1, String.class);
                    v342 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_349;
                    }
                    NativeSupport.raw(a1, v361, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_323;
                    }
                    v368 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_323;
                    }
                    // goto LABEL_323;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_323;
                    }
                    v370 = env;
                    if (self.findStatic == 0) {
                        v357 = NativeSupport.raw(a1);
                        // goto LABEL_350;
                    }
                    v538 = NativeSupport.raw(a1, "a");
                    v546 = v359.findStatic();
                    if (NativeSupport.hasException()) {
                        // label LABEL_323:
                        v357 = NativeSupport.exceptionOccurred();
                        // goto LABEL_350;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_467;
                    }
                    v377 = env;
                    v378 = NativeSupport.raw(a1, 3, Class.class, 0, v538, v368, MethodHandles.Lookup.class);
                    v377 = env;
                    NativeSupport.raw(a1, v378, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_348;
                    }
                    v383 = env;
                    if (Long.TYPE == 0) {
                        v396 = NativeSupport.raw(a1);
                        // goto LABEL_478;
                    }
                    v385 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v378[1] = v385;
                    v378[2] = Long.TYPE;
                    // label LABEL_348:
                    // goto LABEL_478;
                    v377 = env;
                    v390 = NativeSupport.raw(a1, 3, Object.class, 0, v378);
                    v390[0] = v359;
                    v390[1] = "L";
                    v390[2] = v388;
                    v544 = InternalUtil.invokeMethodHandle();
                    v544 = InternalUtil.spreadOf();
                    v517 = NewGlobalRef(v544);
                    v544 = sub_46EF4360ED20(a1, 21139, v517);
                    // label LABEL_309:
                    v342 = env;
                    v343 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v343[0] = v272;
                    if (Long.class == 0) {
                        // goto LABEL_323;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_323;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_323;
                    }
                    v349 = Long.valueOf();
                    v343[1] = v349;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_323;
                    }
                    v350 = Long.valueOf();
                    v343[2] = v350;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_323;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_323;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_323;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_323;
                    }
                    v354 = InternalUtil.invokeSpread();
                    v356 = env;
                    if (NativeSupport.hasException()) {
                        v357 = NativeSupport.raw(a1);
                        // goto LABEL_350;
                    }
                    if ((NativeSupport.raw(a1)) != 0) {
                        // goto LABEL_323;
                    }
                    if (v354 != 0) {
                        Throw(v354);
                        // goto LABEL_323;
                    }
                    v523 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_323;
                    v357 = NativeSupport.raw(a1);
                    // label LABEL_350:
                    v340 = env;
                    if ((NativeSupport.raw(a1, v357, Pl.class)) != 0) {
                        // goto LABEL_360;
                    }
                    // goto LABEL_459;
                    // label LABEL_425:
                    NativeSupport.raw(a1);
                    // goto LABEL_459;
                    // label LABEL_349:
                    v357 = NativeSupport.raw(a1);
                    // goto LABEL_350;
                    // goto LABEL_348;
                    v396 = NativeSupport.raw(a1);
                    // label LABEL_478:
                    if ((v396 instanceof Pl) == 0) {
                        // goto LABEL_459;
                    }
                    // goto LABEL_360;
                }
                // label LABEL_261:
                if (((int)(NativeSupport.raw(21138, v544))) != 0) {
                    // goto LABEL_262;
                }
                if (Object.class == 0) {
                    // goto LABEL_276;
                }
                if (lookup == 0) {
                    // goto LABEL_276;
                }
                v302 = Object.lookup();
                // goto LABEL_276;
                v285 = env;
                if (Class.class == 0) {
                    // goto LABEL_304;
                }
                v304 = NativeSupport.raw(a1, 3, Class.class, 0);
                v285 = env;
                // label LABEL_304:
                v300 = NativeSupport.raw(a1);
                // goto LABEL_305;
                NativeSupport.raw(a1, v304, 2, v307);
                if (methodType == 0) {
                    // goto LABEL_276;
                }
                v311 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_276;
                }
                // goto LABEL_276;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_276;
                }
                v313 = env;
                if (self.findStatic == 0) {
                    v300 = NativeSupport.raw(a1);
                    // goto LABEL_305;
                }
                v536 = NativeSupport.raw(a1, "a");
                v546 = v302.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_276;
                }
                if (Pl.class == 0) {
                    // goto LABEL_467;
                }
                v319 = env;
                v320 = NativeSupport.raw(a1, 3, Class.class, 0, v536, v311, MethodHandles.Lookup.class);
                v319 = env;
                NativeSupport.raw(a1, v320, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_303;
                }
                v325 = env;
                if (Long.TYPE == 0) {
                    v338 = NativeSupport.raw(a1);
                    // goto LABEL_473;
                }
                v327 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v320[1] = v327;
                v320[2] = Long.TYPE;
                // label LABEL_303:
                // label LABEL_473:
                v277 = env;
                // goto LABEL_254;
                v319 = env;
                v332 = NativeSupport.raw(a1, 3, Object.class, 0, v320);
                v332[0] = v302;
                v332[1] = "L";
                v332[2] = v330;
                v544 = InternalUtil.invokeMethodHandle();
                v544 = InternalUtil.spreadOf();
                v515 = NewGlobalRef(v544);
                v544 = sub_46EF4360ED20(a1, 21138, v515);
                // label LABEL_262:
                v285 = env;
                v286 = NativeSupport.raw(a1, 3, Object.class, 0);
                v286[0] = v338;
                v292 = Long.valueOf();
                v286[1] = v292;
                v293 = Long.valueOf();
                v286[2] = v293;
                v297 = InternalUtil.invokeSpread();
                v299 = env;
                if (NativeSupport.hasException()) {
                    v300 = NativeSupport.raw(a1);
                    // label LABEL_305:
                    v340 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_425;
                    }
                    v280 = NativeSupport.raw(a1, v300, Pl.class);
                    // goto LABEL_307;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v297 != 0) {
                        Throw(v297);
                    } else {
                        v521 = env;
                        if (NullPointerException.class == 0) {
                            v300 = NativeSupport.raw(a1);
                            // goto LABEL_305;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                // label LABEL_276:
                v300 = NativeSupport.exceptionOccurred();
                // goto LABEL_305;
                // goto LABEL_304;
                // goto LABEL_303;
                v338 = NativeSupport.raw(a1);
                // goto LABEL_473;
                // label LABEL_255:
                v270 = NativeSupport.raw(a1);
                // label LABEL_259:
                v275 = env;
                if (Pl.class == 0) {
                    // goto LABEL_458;
                }
                if ((NativeSupport.raw(a1, v270, Pl.class)) == 0) {
                    if ((v270 instanceof Pl) == 0) {
                        // goto LABEL_459;
                    }
                    // goto LABEL_308;
                }
                // goto LABEL_261;
            }
            if (((int)(NativeSupport.raw(21137, v544))) != 0) {
                // goto LABEL_121;
            }
            if (Object.class == 0) {
                // goto LABEL_246;
            }
            if (lookup == 0) {
                // goto LABEL_246;
            }
            v98 = Object.lookup();
            // goto LABEL_246;
            v100 = env;
            if (Class.class == 0) {
                // goto LABEL_247;
            }
            v101 = NativeSupport.raw(a1, 3, Class.class, 0);
            v100 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_247;
            }
            NativeSupport.raw(a1, v101, 0, MethodHandles.Lookup.class);
            v100 = env;
            if (String.class == 0) {
                // goto LABEL_247;
            }
            NativeSupport.raw(a1, v101, 1, String.class);
            v100 = env;
            if (MethodType.class == 0) {
                // goto LABEL_247;
            }
            NativeSupport.raw(a1, v101, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_246;
            }
            v108 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_246;
            }
            // goto LABEL_246;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_246;
            }
            v110 = env;
            if (self.findStatic == 0) {
                v270 = NativeSupport.raw(a1);
                // goto LABEL_259;
            }
            NativeSupport.raw(a1, "a");
            v554 = v98.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_246;
            }
            if (Boolean.class == 0) {
                // goto LABEL_246;
            }
            v115 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_255;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v100 = env;
            // label LABEL_247:
            v270 = NativeSupport.raw(a1);
            // goto LABEL_259;
            NativeSupport.raw(a1, v117, 0, v118);
            v117[1] = v118;
            if (Long.class == 0) {
                // goto LABEL_246;
            }
            v115 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_255;
            }
            v124 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v117[2] = v124;
            v117[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_246;
            }
            v127 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_246;
            }
            v100 = env;
            if (Object.class == 0) {
                // goto LABEL_247;
            }
            v129 = NativeSupport.raw(a1, 3, Object.class, 0, v117, v108);
            v129[0] = v98;
            v129[1] = "G";
            v129[2] = v127;
            // label LABEL_246:
            v270 = NativeSupport.exceptionOccurred();
            // goto LABEL_259;
            v135 = NewGlobalRef(v544);
            v544 = sub_46EF4360ED20(a1, 21137, v135);
            // label LABEL_121:
            v137 = env;
            if (Object.class == 0) {
                v272 = NativeSupport.raw(a1);
                // goto LABEL_251;
            }
            v139 = NativeSupport.raw(a1, 4, Object.class, 0, v85);
            v139[0] = v96;
            v139[1] = v546[5];
            if (Long.class == 0) {
                // goto LABEL_250;
            }
            if (Long.class == 0) {
                // goto LABEL_250;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_250;
            }
            v144 = Long.valueOf();
            v139[2] = v144;
            if (NativeSupport.hasException()) {
                // goto LABEL_246;
            }
            v145 = Long.valueOf();
            v139[3] = v145;
            if (NativeSupport.hasException()) {
                // goto LABEL_246;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_250;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_250;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_250;
            }
            v149 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_246;
            }
            if (Boolean.class == 0) {
                // goto LABEL_250;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_250;
            }
            v151 = v149.booleanValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_246;
            }
            if (v151 == 0) {
                break;
            }
            // label LABEL_135:
            v152 = v302 + 1;
            // label LABEL_137:
            if (0 >= 0xFF) {
            } else {
                v153 = 0 + 1;
            }
            if (v152 >= v43.length) {
                // goto LABEL_422;
            }
        }
        if (v546.length <= 0) {
            // goto LABEL_355;
        }
        v156 = env;
        if (bf.class == 0) {
            // goto LABEL_378;
        }
        if ((NativeSupport.raw(a1, v546[0], bf.class)) == 0) {
            // label LABEL_355:
            v156 = env;
            if (ClassCastException.class != 0) {
                NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
                // label LABEL_357:
                v281 = NativeSupport.exceptionOccurred();
            } else {
                // label LABEL_378:
                v281 = NativeSupport.raw(a1);
            }
            // goto LABEL_358;
        }
        if (((int)(NativeSupport.raw(21140, v544))) != 0) {
            // goto LABEL_175;
        }
        if (Object.class == 0) {
            // goto LABEL_357;
        }
        if (lookup == 0) {
            // goto LABEL_357;
        }
        v158 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_454;
        }
        // goto LABEL_357;
        v160 = env;
        if (Class.class == 0) {
            // goto LABEL_257;
        }
        v161 = NativeSupport.raw(a1, 3, Class.class, 0);
        v160 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_257;
        }
        NativeSupport.raw(a1, v161, 0, MethodHandles.Lookup.class);
        v160 = env;
        if (String.class == 0) {
            // goto LABEL_257;
        }
        NativeSupport.raw(a1, v161, 1, String.class);
        v160 = env;
        if (MethodType.class == 0) {
            // goto LABEL_257;
        }
        NativeSupport.raw(a1, v161, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_357;
        }
        v168 = MethodType.methodType();
        // goto LABEL_357;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_357;
        }
        v170 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, "a");
            v554 = v158.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_357;
            }
            if (Boolean.class == 0) {
                // goto LABEL_357;
            }
            v156 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_378;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v160 = env;
            v176 = NativeSupport.raw(a1, 4, Class.class, 0);
            v160 = env;
            NativeSupport.raw(a1, v176, 0, Object.class);
            v176[1] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_357;
            }
            v156 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_378;
            }
            v183 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v176[2] = v183;
            v176[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_357;
            }
            v186 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_357;
            }
            v160 = env;
            if (Object.class == 0) {
                // goto LABEL_257;
            }
            v188 = NativeSupport.raw(a1, 3, Object.class, 0, v176, v168);
            v188[0] = v158;
            v188[1] = "L";
            v188[2] = v186;
            if (InternalUtil.class == 0) {
                // goto LABEL_357;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_357;
            }
            v544 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_357;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_357;
            }
            v544 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_357;
            }
            v194 = NewGlobalRef(v544);
            v544 = sub_46EF4360ED20(a1, 21140, v194);
            // label LABEL_175:
            v160 = env;
            if (Object.class == 0) {
                // goto LABEL_257;
            }
            v196 = NativeSupport.raw(a1, 4, Object.class, 0);
            v196[0] = v546[0];
            v196[1] = v96;
            if (Long.class == 0) {
                // goto LABEL_357;
            }
            if (Long.class == 0) {
                // goto LABEL_357;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_357;
            }
            v201 = Long.valueOf();
            v196[2] = v201;
            if (NativeSupport.hasException()) {
                // goto LABEL_357;
            }
            v202 = Long.valueOf();
            v196[3] = v202;
            if (NativeSupport.hasException()) {
                // goto LABEL_357;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_357;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_357;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_357;
            }
            v206 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_357;
            }
            if (Boolean.class == 0) {
                // goto LABEL_357;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_357;
            }
            v208 = v206.booleanValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_357;
            }
            if (v208 != 0) {
                if (0 != 0) {
                    // goto LABEL_423;
                }
                return false;
            }
            // goto LABEL_135;
            // label LABEL_257:
            v281 = NativeSupport.raw(a1);
        } else {
            v281 = NativeSupport.raw(a1);
        }
        // label LABEL_358:
        v275 = env;
        if ((NativeSupport.raw(a1, v281, Pl.class)) != 0) {
            // goto LABEL_360;
        }
        v423 = env;
        // label LABEL_377:
        v426 = NativeSupport.raw(a1, v281, Pl.class);
        // label LABEL_407:
        if (v426 != 0) {
            // goto LABEL_408;
        }
        // label LABEL_459:
        Throw(v281);
        // goto LABEL_422;
        // label LABEL_458:
        NativeSupport.raw(a1);
        // goto LABEL_459;
        // label LABEL_454:
        v273 = NativeSupport.exceptionOccurred();
        v275 = env;
        if (Pl.class == 0) {
            // goto LABEL_458;
        }
        if ((NativeSupport.raw(a1, v273, Pl.class)) != 0) {
            // label LABEL_360:
            if (((int)(NativeSupport.raw(21159, v544))) != 0) {
                // goto LABEL_361;
            }
            if (Object.class == 0) {
                // goto LABEL_375;
            }
            if (lookup == 0) {
                // goto LABEL_375;
            }
            v422 = Object.lookup();
            // goto LABEL_375;
            v405 = env;
            if (Class.class == 0) {
                // goto LABEL_404;
            }
            v428 = NativeSupport.raw(a1, 3, Class.class, 0);
            v405 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_404;
            }
            NativeSupport.raw(a1, v428, 0, MethodHandles.Lookup.class);
            v405 = env;
            if (String.class == 0) {
                // goto LABEL_404;
            }
            NativeSupport.raw(a1, v428, 1, String.class);
            v405 = env;
            if (MethodType.class == 0) {
                // goto LABEL_404;
            }
            NativeSupport.raw(a1, v428, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_375;
            }
            v435 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_375;
            }
            // goto LABEL_375;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_375;
            }
            v437 = env;
            if (self.findStatic == 0) {
                v420 = NativeSupport.raw(a1);
                // goto LABEL_405;
            }
            v540 = NativeSupport.raw(a1, "a");
            v546 = v422.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_375:
                v420 = NativeSupport.exceptionOccurred();
                // goto LABEL_405;
            }
            v443 = env;
            v444 = NativeSupport.raw(a1, 3, Class.class, 0, v540, v435, MethodHandles.Lookup.class);
            v443 = env;
            NativeSupport.raw(a1, v444, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_403;
            }
            v449 = env;
            if (Long.TYPE == 0) {
                v462 = NativeSupport.raw(a1);
                // goto LABEL_486;
            }
            v451 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v444[1] = v451;
            v444[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_403;
            }
            v454 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_403;
            }
            v443 = env;
            v456 = NativeSupport.raw(a1, 3, Object.class, 0, v444);
            v456[0] = v422;
            v456[1] = "L";
            v456[2] = v454;
            v544 = InternalUtil.invokeMethodHandle();
            v544 = InternalUtil.spreadOf();
            v519 = NewGlobalRef(v544);
            v544 = sub_46EF4360ED20(a1, 21159, v519);
            // label LABEL_361:
            v405 = env;
            v406 = NativeSupport.raw(a1, 3, Object.class, 0);
            v406[0] = v273;
            if (Long.class == 0) {
                // goto LABEL_375;
            }
            if (Long.class == 0) {
                // goto LABEL_375;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_375;
            }
            v412 = Long.valueOf();
            v406[1] = v412;
            if (NativeSupport.hasException()) {
                // goto LABEL_375;
            }
            v413 = Long.valueOf();
            v406[2] = v413;
            if (NativeSupport.hasException()) {
                // goto LABEL_375;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_375;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_375;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_375;
            }
            v417 = InternalUtil.invokeSpread();
            v419 = env;
            if (NativeSupport.hasException()) {
                v420 = NativeSupport.raw(a1);
                // goto LABEL_405;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_375;
            }
            if (v417 != 0) {
                Throw(v417);
                // goto LABEL_375;
            }
            v525 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_375;
            v420 = NativeSupport.raw(a1);
            // label LABEL_405:
            v340 = env;
            v426 = NativeSupport.raw(a1, v420, Pl.class);
            // goto LABEL_407;
            // goto LABEL_425;
            // label LABEL_404:
            v420 = NativeSupport.raw(a1);
            // goto LABEL_405;
            // label LABEL_403:
            v462 = NativeSupport.exceptionOccurred();
            // label LABEL_486:
            v423 = env;
            // goto LABEL_377;
            v462 = NativeSupport.raw(a1);
            // goto LABEL_486;
            // label LABEL_467:
            v476 = NativeSupport.exceptionOccurred();
            // goto LABEL_468;
        }
        if ((v462 instanceof Pl) == 0) {
            // goto LABEL_459;
        }
        // label LABEL_408:
        if (((int)(NativeSupport.raw(21165, v544))) != 0) {
            // label LABEL_409:
            v465 = new Object[3];
            v465[0] = v462;
            v471 = Long.valueOf();
            v465[1] = v471;
            v472 = Long.valueOf();
            v465[2] = v472;
            v476 = InternalUtil.invokeSpread();
            if (v476 == 0) {
                // goto LABEL_419;
            }
            // label LABEL_468:
            Throw(v476);
        } else {
            v479 = Object.lookup();
            v481 = new Class[3];
            v481[0] = MethodHandles.Lookup.class;
            v481[1] = String.class;
            v481[2] = MethodType.class;
            v488 = MethodType.methodType();
            v546 = v479.findStatic();
            v494 = new Class[3];
            v494[0] = Object.class;
            v494[1] = Long.TYPE;
            v494[2] = Long.TYPE;
            v503 = MethodType.methodType();
            v505 = new Object[3];
            v505[0] = v479;
            v505[1] = "L";
            v505[2] = v503;
            v544 = InternalUtil.invokeMethodHandle();
            v544 = InternalUtil.spreadOf();
            v511 = NewGlobalRef(v544);
            v544 = sub_46EF4360ED20(a1, 21165, v511);
            // goto LABEL_409;
        }
        // label LABEL_422:
        if (0 != 0) {
            // label LABEL_423:
            PopLocalFrame(0);
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3fad1e70  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3fad1e80  ((JJ)I)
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
        if (rc.class == 0) {
            // goto LABEL_138;
        }
        if (rc.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (rc.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= rc.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (rc.c[0] != 0) {
            // goto LABEL_7;
        }
        if (rc.class == 0) {
            // goto LABEL_138;
        }
        if (rc.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (rc.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= rc.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((rc.b[0] != 0) && ((rc.b[0] instanceof String) != 0)) {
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
                    v62 = ((-2) + ((v5 >> 35) & 0x7F)) + ((((-2) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = rc.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (rc.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = rc.b[0].toCharArray();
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
                        if (rc.class == 0) {
                            break;
                        }
                        if (rc.c == 0) {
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
                        if (rc.c == 0) {
                            // goto LABEL_135;
                        }
                        rc.c[(int)v6] = v50;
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

    // native EA: 0x46ef3fad2d40  (()V)
    // lift confidence: low
    private static void a() {
            long v31;
            long v33;
            long v35;
            long v37;
            long v38;
            long v40;
            long v41;
            long v43;
            long v44;
            long v46;
            long v47;
            long v49;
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
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            long v106;
            long v108;
            long v110;
            long v112;
            long v114;
            long v116;
            long v118;
            long v120;
            long v122;
            long v124;
            long v126;
            long v128;
            long v130;
            long v132;
            long v134;
            long v136;
            long v138;
            long v140;
            long v142;
            long v144;
            long v146;
            long v148;
            long v150;
            long v152;
            long v154;
            long v156;
            long v158;
            long v160;
            long v162;
            long v164;
            long v166;
            long v168;
            long v170;
            long v172;
            long v174;
            long v176;
            long v178;
            long v180;
            long v182;
            long v184;
            long v186;
            long v188;
            long v190;
            long v192;
            long v194;
            long v196;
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
            long v224;
            long v225;
            long v226;
            long v227;
            long v228;
            long v229;
            long v230;
            long v231;
            long v232;
            long v233;
            long v234;
            long v235;
            long v236;
            long v237;
            long v238;
            long v239;
            long v240;
            long v241;
            long v242;
            long v243;
            Object[] v310 = new Object[4];
            Object[] v313 = new Object[4];
            Object[] v315 = new Object[5];
            Object[] v318 = new Object[5];
            Object[] v321 = new Object[5];
            Object[] v324 = new Object[5];
            Object[] v327 = new Object[5];
            Object[] v330 = new Object[5];
            Object[] v333 = new Object[5];
            Object[] v336 = new Object[5];
            Object[] v339 = new Object[5];
            Object[] v352 = new Object[8];
            Object[] v355 = new Object[8];
            Object[] v358 = new Object[8];
            Object[] v361 = new Object[8];
            Object[] v364 = new Object[4];
            Object[] v365 = new Object[7];
            Object[] v367 = new Object[6];
            Object[] v368 = new Object[6];
            Object[] v369 = new Object[6];
            Object[] v370 = new Object[6];
            Object[] v371 = new Object[6];
            Object[] v372 = new Object[6];
            Object[] v373 = new Object[6];
            Object[] v374 = new Object[11];
            Object[] v376 = new Object[11];
            Object[] v378 = new Object[11];
            Object[] v380 = new Object[8];
            Object[] v381 = new Object[15];

        if (((int)(NativeSupport.raw(21143, v243))) != 0) {
            if (rc.b != 0) {
                // label LABEL_7:
                rc.b[0] = v243;
                if (((int)(NativeSupport.raw(21144, v242))) != 0) {
                } else {
                    __rdtsc();
                    v35 = NativeSupport.newString(&0x43005D001D0076);
                    v242 = v35.intern();
                    v37 = NewGlobalRef(v242);
                    v242 = sub_46EF4360ED20(env, 21144, v37);
                }
                rc.b[1] = v242;
                if (((int)(NativeSupport.raw(21145, v241))) != 0) {
                } else {
                    __rdtsc();
                    v38 = NativeSupport.newString(&0x5F0052003E0067);
                    v241 = v38.intern();
                    v40 = NewGlobalRef(v241);
                    v241 = sub_46EF4360ED20(env, 21145, v40);
                }
                rc.b[2] = v241;
                if (((int)(NativeSupport.raw(21146, v240))) != 0) {
                } else {
                    __rdtsc();
                    v41 = NativeSupport.newString(&0x76007900430065);
                    v240 = v41.intern();
                    v43 = NewGlobalRef(v240);
                    v240 = sub_46EF4360ED20(env, 21146, v43);
                }
                rc.b[3] = v240;
                if (((int)(NativeSupport.raw(21147, v239))) != 0) {
                } else {
                    __rdtsc();
                    v44 = NativeSupport.newString(&0x1B00150073006B);
                    v239 = v44.intern();
                    v46 = NewGlobalRef(v239);
                    v239 = sub_46EF4360ED20(env, 21147, v46);
                }
                rc.b[4] = v239;
                if (((int)(NativeSupport.raw(21148, v238))) != 0) {
                } else {
                    __rdtsc();
                    v47 = NativeSupport.newString(&0xA00160065003E);
                    v238 = v47.intern();
                    v49 = NewGlobalRef(v238);
                    v238 = sub_46EF4360ED20(env, 21148, v49);
                }
                rc.b[5] = v238;
                rc.b[6] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(21149, v237))) != 0) {
                    if (rc.c != 0) {
                        // goto LABEL_32;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v50 = NativeSupport.newString(stack);
                    v237 = v50.intern();
                    v52 = NewGlobalRef(v237);
                    v237 = sub_46EF4360ED20(env, 21149, v52);
                    if (rc.c != 0) {
                        // label LABEL_32:
                        rc.c[6] = v237;
                        if (((int)(NativeSupport.raw(21150, v236))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v53 = NativeSupport.newString(stack);
                            v236 = v53.intern();
                            v55 = NewGlobalRef(v236);
                            v236 = sub_46EF4360ED20(env, 21150, v55);
                        }
                        rc.b[7] = v236;
                        if (((int)(NativeSupport.raw(21151, v235))) != 0) {
                        } else {
                            __rdtsc();
                            v56 = NativeSupport.newString(&0x2F000E005A0039);
                            v235 = v56.intern();
                            v58 = NewGlobalRef(v235);
                            v235 = sub_46EF4360ED20(env, 21151, v58);
                        }
                        rc.b[8] = v235;
                        if (((int)(NativeSupport.raw(21152, v234))) != 0) {
                        } else {
                            __rdtsc();
                            v59 = NativeSupport.newString(&0x780047005C0001);
                            v234 = v59.intern();
                            v61 = NewGlobalRef(v234);
                            v234 = sub_46EF4360ED20(env, 21152, v61);
                        }
                        rc.b[9] = v234;
                        if (((int)(NativeSupport.raw(21153, v233))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v62 = NativeSupport.newString(&0x1000C001F0078);
                            v233 = v62.intern();
                            v64 = NewGlobalRef(v233);
                            v233 = sub_46EF4360ED20(env, 21153, v64);
                        }
                        rc.b[10] = v233;
                        if (((int)(NativeSupport.raw(21154, v232))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v65 = NativeSupport.newString(stack);
                            v232 = v65.intern();
                            v67 = NewGlobalRef(v232);
                            v232 = sub_46EF4360ED20(env, 21154, v67);
                        }
                        rc.b[11] = v232;
                        if (((int)(NativeSupport.raw(21155, v231))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v68 = NativeSupport.newString(&0x4B0073002D004B);
                            v231 = v68.intern();
                            v70 = NewGlobalRef(v231);
                            v231 = sub_46EF4360ED20(env, 21155, v70);
                        }
                        rc.b[12] = v231;
                        if (((int)(NativeSupport.raw(21156, v230))) != 0) {
                        } else {
                            __rdtsc();
                            v71 = NativeSupport.newString(&0x5F0015004A003E);
                            v230 = v71.intern();
                            v73 = NewGlobalRef(v230);
                            v230 = sub_46EF4360ED20(env, 21156, v73);
                        }
                        rc.b[13] = v230;
                        if (((int)(NativeSupport.raw(21157, v229))) != 0) {
                        } else {
                            __rdtsc();
                            v74 = NativeSupport.newString(&0x4C001500270037);
                            v229 = v74.intern();
                            v76 = NewGlobalRef(v229);
                            v229 = sub_46EF4360ED20(env, 21157, v76);
                        }
                        rc.b[14] = v229;
                        if (((int)(NativeSupport.raw(21158, v228))) != 0) {
                        } else {
                            __rdtsc();
                            v77 = NativeSupport.newString(&0x3E0040001B0005);
                            v228 = v77.intern();
                            v79 = NewGlobalRef(v228);
                            v228 = sub_46EF4360ED20(env, 21158, v79);
                        }
                        rc.b[15] = v228;
                        if (((int)(NativeSupport.raw(21160, v227))) != 0) {
                        } else {
                            __rdtsc();
                            v80 = NativeSupport.newString(&0x6400280033005A);
                            v227 = v80.intern();
                            v82 = NewGlobalRef(v227);
                            v227 = sub_46EF4360ED20(env, 21160, v82);
                        }
                        rc.b[16] = v227;
                        if (((int)(NativeSupport.raw(21161, v226))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v83 = NativeSupport.newString(stack);
                            v226 = v83.intern();
                            v85 = NewGlobalRef(v226);
                            v226 = sub_46EF4360ED20(env, 21161, v85);
                        }
                        rc.b[17] = v226;
                        if (((int)(NativeSupport.raw(21162, v225))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v86 = NativeSupport.newString(&0x52005400160071);
                            v225 = v86.intern();
                            v88 = NewGlobalRef(v225);
                            v225 = sub_46EF4360ED20(env, 21162, v88);
                        }
                        rc.b[18] = v225;
                        if (((int)(NativeSupport.raw(21163, v224))) != 0) {
                        } else {
                            __rdtsc();
                            v90 = NativeSupport.newString(&0x12000600380042);
                            v224 = v90.intern();
                            v92 = NewGlobalRef(v224);
                            v224 = sub_46EF4360ED20(env, 21163, v92);
                        }
                        rc.b[19] = v224;
                        if (((int)(NativeSupport.raw(21164, v223))) != 0) {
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
                            v94 = NativeSupport.newString(stack);
                            v223 = v94.intern();
                            v96 = NewGlobalRef(v223);
                            v223 = sub_46EF4360ED20(env, 21164, v96);
                        }
                        rc.b[20] = v223;
                        if (((int)(NativeSupport.raw(21166, v222))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v98 = NativeSupport.newString(stack);
                            v222 = v98.intern();
                            v100 = NewGlobalRef(v222);
                            v222 = sub_46EF4360ED20(env, 21166, v100);
                        }
                        rc.b[21] = v222;
                        if (((int)(NativeSupport.raw(21167, v221))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v102 = NativeSupport.newString(stack);
                            v221 = v102.intern();
                            v104 = NewGlobalRef(v221);
                            v221 = sub_46EF4360ED20(env, 21167, v104);
                        }
                        rc.b[22] = v221;
                        if (((int)(NativeSupport.raw(21168, v220))) != 0) {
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
                            v106 = NativeSupport.newString(stack);
                            v220 = v106.intern();
                            v108 = NewGlobalRef(v220);
                            v220 = sub_46EF4360ED20(env, 21168, v108);
                        }
                        rc.b[23] = v220;
                        if (((int)(NativeSupport.raw(21169, v219))) != 0) {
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
                            v110 = NativeSupport.newString(stack);
                            v219 = v110.intern();
                            v112 = NewGlobalRef(v219);
                            v219 = sub_46EF4360ED20(env, 21169, v112);
                        }
                        rc.b[24] = v219;
                        if (((int)(NativeSupport.raw(21170, v218))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v114 = NativeSupport.newString(stack);
                            v218 = v114.intern();
                            v116 = NewGlobalRef(v218);
                            v218 = sub_46EF4360ED20(env, 21170, v116);
                        }
                        rc.b[25] = v218;
                        if (((int)(NativeSupport.raw(21171, v217))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v118 = NativeSupport.newString(stack);
                            v217 = v118.intern();
                            v120 = NewGlobalRef(v217);
                            v217 = sub_46EF4360ED20(env, 21171, v120);
                        }
                        rc.b[26] = v217;
                        if (((int)(NativeSupport.raw(21172, v216))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v122 = NativeSupport.newString(stack);
                            v216 = v122.intern();
                            v124 = NewGlobalRef(v216);
                            v216 = sub_46EF4360ED20(env, 21172, v124);
                        }
                        rc.b[27] = v216;
                        if (((int)(NativeSupport.raw(21173, v215))) != 0) {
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
                            v126 = NativeSupport.newString(stack);
                            v215 = v126.intern();
                            v128 = NewGlobalRef(v215);
                            v215 = sub_46EF4360ED20(env, 21173, v128);
                        }
                        rc.b[28] = v215;
                        if (((int)(NativeSupport.raw(21174, v214))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v130 = NativeSupport.newString(stack);
                            v214 = v130.intern();
                            v132 = NewGlobalRef(v214);
                            v214 = sub_46EF4360ED20(env, 21174, v132);
                        }
                        rc.b[29] = v214;
                        if (((int)(NativeSupport.raw(21176, v213))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v134 = NativeSupport.newString(stack);
                            v213 = v134.intern();
                            v136 = NewGlobalRef(v213);
                            v213 = sub_46EF4360ED20(env, 21176, v136);
                        }
                        rc.b[30] = v213;
                        if (((int)(NativeSupport.raw(21177, v212))) != 0) {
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
                            v138 = NativeSupport.newString(stack);
                            v212 = v138.intern();
                            v140 = NewGlobalRef(v212);
                            v212 = sub_46EF4360ED20(env, 21177, v140);
                        }
                        rc.b[31] = v212;
                        if (((int)(NativeSupport.raw(21180, v211))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v142 = NativeSupport.newString(stack);
                            v211 = v142.intern();
                            v144 = NewGlobalRef(v211);
                            v211 = sub_46EF4360ED20(env, 21180, v144);
                        }
                        rc.b[32] = v211;
                        if (((int)(NativeSupport.raw(21184, v210))) != 0) {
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
                            v146 = NativeSupport.newString(stack);
                            v210 = v146.intern();
                            v148 = NewGlobalRef(v210);
                            v210 = sub_46EF4360ED20(env, 21184, v148);
                        }
                        rc.b[33] = v210;
                        if (((int)(NativeSupport.raw(21185, v209))) != 0) {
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
                            v150 = NativeSupport.newString(stack);
                            v209 = v150.intern();
                            v152 = NewGlobalRef(v209);
                            v209 = sub_46EF4360ED20(env, 21185, v152);
                        }
                        rc.b[34] = v209;
                        if (((int)(NativeSupport.raw(21187, v208))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v154 = NativeSupport.newString(stack);
                            v208 = v154.intern();
                            v156 = NewGlobalRef(v208);
                            v208 = sub_46EF4360ED20(env, 21187, v156);
                        }
                        rc.b[35] = v208;
                        if (((int)(NativeSupport.raw(21191, v207))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v158 = NativeSupport.newString(stack);
                            v207 = v158.intern();
                            v160 = NewGlobalRef(v207);
                            v207 = sub_46EF4360ED20(env, 21191, v160);
                        }
                        rc.b[36] = v207;
                        if (((int)(NativeSupport.raw(21193, v206))) != 0) {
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
                            v162 = NativeSupport.newString(stack);
                            v206 = v162.intern();
                            v164 = NewGlobalRef(v206);
                            v206 = sub_46EF4360ED20(env, 21193, v164);
                        }
                        rc.b[37] = v206;
                        if (((int)(NativeSupport.raw(21195, v205))) != 0) {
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
                            v166 = NativeSupport.newString(&0x26001700590026);
                            v205 = v166.intern();
                            v168 = NewGlobalRef(v205);
                            v205 = sub_46EF4360ED20(env, 21195, v168);
                        }
                        rc.b[38] = v205;
                        if (((int)(NativeSupport.raw(21196, v204))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v170 = NativeSupport.newString(stack);
                            v204 = v170.intern();
                            v172 = NewGlobalRef(v204);
                            v204 = sub_46EF4360ED20(env, 21196, v172);
                        }
                        rc.b[39] = v204;
                        if (((int)(NativeSupport.raw(21197, v203))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v174 = NativeSupport.newString(stack);
                            v203 = v174.intern();
                            v176 = NewGlobalRef(v203);
                            v203 = sub_46EF4360ED20(env, 21197, v176);
                        }
                        rc.b[40] = v203;
                        if (((int)(NativeSupport.raw(21198, v202))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v178 = NativeSupport.newString(stack);
                            v202 = v178.intern();
                            v180 = NewGlobalRef(v202);
                            v202 = sub_46EF4360ED20(env, 21198, v180);
                        }
                        rc.b[41] = v202;
                        if (((int)(NativeSupport.raw(21199, v201))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v182 = NativeSupport.newString(stack);
                            v201 = v182.intern();
                            v184 = NewGlobalRef(v201);
                            v201 = sub_46EF4360ED20(env, 21199, v184);
                        }
                        rc.b[42] = v201;
                        if (((int)(NativeSupport.raw(21201, v200))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v186 = NativeSupport.newString(stack);
                            v200 = v186.intern();
                            v188 = NewGlobalRef(v200);
                            v200 = sub_46EF4360ED20(env, 21201, v188);
                        }
                        rc.b[43] = v200;
                        if (((int)(NativeSupport.raw(21202, v199))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v190 = NativeSupport.newString(stack);
                            v199 = v190.intern();
                            v192 = NewGlobalRef(v199);
                            v199 = sub_46EF4360ED20(env, 21202, v192);
                        }
                        rc.b[44] = v199;
                        if (((int)(NativeSupport.raw(21204, v198))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v194 = NativeSupport.newString(stack);
                            v198 = v194.intern();
                            v196 = NewGlobalRef(v198);
                            v198 = sub_46EF4360ED20(env, 21204, v196);
                        }
                        rc.b[45] = v198;
                        return;
                    }
                }
                // label LABEL_73:
                return;
            }
        } else {
            __rdtsc();
            v31 = NativeSupport.newString(&0x67007900050047);
            v243 = v31.intern();
            v33 = NewGlobalRef(v243);
            v243 = sub_46EF4360ED20(env, 21143, v33);
            if (rc.b != 0) {
                // goto LABEL_7;
            }
        }
        // goto LABEL_73;
    }

    // native EA: 0x46ef3fad7800  ((JJ)Ljava/lang/Class;)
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

        v53 = rc.a(arg0);
        v54 = v53;
        if (rc.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= rc.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((rc.b[0] == 0) || (v15 = rc.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((rc.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (rc.class == 0) {
            // goto LABEL_41;
        }
        if (rc.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (rc.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, rc.class, rc.c);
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
        if (rc.class == 0) {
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
        if (rc.class == 0) {
            // goto LABEL_41;
        }
        if (rc.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, rc.class, rc.b);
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

    // native EA: 0x46ef3fad7fe0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3fad8460  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (rc.class == 0) {
            // goto LABEL_4;
        }
        if (rc.a == 0) {
            // goto LABEL_4;
        }
        v30 = rc.a(arg0);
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
                if (rc.class == 0) {
                    // goto LABEL_4;
                }
                if (rc.b == 0) {
                    // goto LABEL_4;
                }
                v30 = rc.b(v30);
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

    private static Field c(long arg0, long arg1) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3fad8840  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3fad8fc0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (rc.class == 0) {
            // goto LABEL_4;
        }
        if (rc.a == 0) {
            // goto LABEL_4;
        }
        v37 = rc.a(arg0);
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
                if (rc.class == 0) {
                    // goto LABEL_4;
                }
                if (rc.b == 0) {
                    // goto LABEL_4;
                }
                v37 = rc.b(v37);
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

    // native EA: 0x46ef3fad9420  ((JJ)Ljava/lang/reflect/Method;)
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

        if (rc.class == 0) {
            // goto LABEL_4;
        }
        if (rc.a == 0) {
            // goto LABEL_4;
        }
        v315 = rc.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (rc.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (rc.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= rc.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((rc.b[0] == 0) || (v16 = rc.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = rc.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (rc.b[0] != 0) {
                v315 = rc.b[0].getKey();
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
        if (rc.class == 0) {
            // goto LABEL_4;
        }
        if (rc.b == 0) {
            // goto LABEL_4;
        }
        v315 = rc.b(v315);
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
                if (rc.class == 0) {
                    // goto LABEL_4;
                }
                if (rc.b == 0) {
                    // goto LABEL_4;
                }
                v315 = rc.b(v315);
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
        if (rc.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (rc.a == 0) {
                // goto LABEL_4;
            }
            v315 = rc.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(21179, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 21179, v105);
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
                v315 = rc.b(&0x2CBEC0BE9488D);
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
                            if (rc.class == 0) {
                                // goto LABEL_4;
                            }
                            if (rc.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = rc.b(v315);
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
                        if (rc.b == 0) {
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
                        if (rc.b == 0) {
                            // goto LABEL_289;
                        }
                        rc.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(21182, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 21182, v172);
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
                        if (((int)(NativeSupport.raw(21183, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 21183, v197);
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
                        if (rc.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = rc.b[0].getName();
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
                        if (rc.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = rc.b[0].getName();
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
                                if (((int)(NativeSupport.raw(21186, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 21186, v223);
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
                        if (rc.class == 0) {
                            // goto LABEL_4;
                        }
                        if (rc.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = rc.b(&0x2CBEC0BE9488D);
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
            if (rc.class == 0) {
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

    // native EA: 0x46ef3fadc970  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 206) {
            if ((((int)v138) != 98) && (((int)v138) != 105)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 226) || (((int)v138) == 207)) {
            // label LABEL_11:
            if (rc.class == 0) {
                // goto LABEL_22;
            }
            if (rc.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (rc.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, rc.class, rc.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (rc.b == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, rc.class, rc.b);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (rc.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, rc.class, rc.a, arg4);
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
                        case 105:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 226:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 207:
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
        if (rc.class == 0) {
            // goto LABEL_22;
        }
        if (rc.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, rc.class, rc.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (rc.b == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, rc.class, rc.b);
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
        if (rc.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, rc.class, rc.a, arg4);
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
                                if (v138 == 76) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 71) {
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
        if (((int)(NativeSupport.raw(21200, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 21200, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(21205, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 21205, v110);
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
        if (((int)(NativeSupport.raw(21211, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 21211, v113);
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

    // native EA: 0x46ef3fade790  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = rc.a(arg0);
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

    // native EA: 0x46ef3fadee10  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (rc.class == 0) {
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
        if (rc.class == 0) {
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
        if (((int)(NativeSupport.raw(21188, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 21188, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(21189, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 21189, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(21190, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 21190, v79);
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
            super.<init>(v86, rc.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3fadffc0  (()V)
    // lift confidence: low
    private static void _b6f547cf69979c3ad1151a77e2115f50() {
            long v22;
            long v26;
            long v27;
            long v31;
            long v33;
            long v41;
            long v43;
            long v44;
            long v46;
            int v48;
            long v59;
            long v65;
            long v73;
            long v76;
            long v79;
            long v82;
            long v88;
            int v89;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            long v109;
            long v110;
            long v112;
            long v114;
            long v121;
            long v126;
            long v134;
            long v136;
            long v142;
            long v144;
            long v149;
            long v150;
            long v153;
            long v155;
            long v157;
            long v164;
            long v169;
            long v177;
            long v179;
            long v183;
            long v185;
            long v190;
            long v191;
            long v194;
            long v196;
            long v198;
            long v205;
            long v210;
            long v218;
            long v220;
            long v224;
            long v226;
            long v231;
            long v232;
            long v235;
            long v237;
            long v239;
            long v246;
            long v251;
            long v259;
            long v261;
            long v265;
            long v267;
            long v272;
            long v273;
            long v276;
            long v278;
            long v280;
            long v287;
            long v292;
            long v300;
            long v302;
            long v306;
            long v308;
            long v313;
            long v314;
            long v317;
            long v319;
            long v321;
            long v328;
            long v333;
            long v341;
            long v343;
            long v347;
            long v349;
            long v354;
            long v355;
            long v359;
            long v365;
            long v366;
            long v368;
            long v370;
            long v377;
            long v382;
            long v390;
            long v392;
            long v398;
            long v400;
            long v405;
            long v406;
            long v409;
            long v411;
            long v413;
            long v420;
            long v425;
            long v433;
            long v435;
            long v439;
            long v441;
            long v446;
            long v447;
            long v450;
            long v452;
            long v454;
            long v461;
            long v466;
            long v474;
            long v476;
            long v480;
            long v482;
            long v487;
            long v488;
            long v491;
            long v493;
            long v495;
            long v502;
            long v507;
            long v515;
            long v517;
            long v521;
            long v523;
            long v528;
            long v529;
            long v532;
            long v534;
            long v536;
            long v543;
            long v548;
            long v556;
            long v558;
            long v562;
            long v564;
            long v569;
            long v570;
            long v573;
            long v575;
            long v577;
            long v584;
            long v589;
            long v597;
            long v599;
            long v603;
            long v605;
            long v610;
            long v611;
            long v615;
            Object[] v646 = new Object[4];
            Object[] v647 = new Object[4];
            long v651;
            int v652;
            long v658;
            long v659;
            long v661;
            long v662;
            byte v665;
            byte v666;
            byte v667;
            long v673;
            long v675;
            long v679;

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if ((Object.lookup()) == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.zl == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (rc.class == 0) {
            // goto LABEL_4;
        }
        if (rc.a == 0) {
            // goto LABEL_4;
        }
        rc.a = odd.zl(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v673 = rc.a ^ 0x32D6CE409985;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (rc.b == 0) {
            // goto LABEL_4;
        }
        rc.b = new Object[(int)46];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (rc.c == 0) {
            // goto LABEL_4;
        }
        rc.c = new String[(int)46];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (rc.a == 0) {
            // goto LABEL_4;
        }
        rc.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(21192, v658))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v41 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v658 = v41.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v43 = NewGlobalRef(v658);
            v22 = sub_46EF4360ED20(a1, 21192, v43);
        }
        v26 = Cipher.getInstance(v22);
        if (((int)(NativeSupport.raw(21194, v659))) != 0) {
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v659 = v44.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v46 = NewGlobalRef(v659);
            v27 = sub_46EF4360ED20(a1, 21194, v46);
        }
        v31 = new byte[8];
        if (v31 != 0) {
            v33 = HIBYTE(rc.a);
            v675 = (int)(((int)(v33 >>> 32)) >>> 32);
            v675 = (byte)v33;
            if ((((int)0) >= v31.length) || (((int)0) < 0)) {
                if (ArrayIndexOutOfBoundsException.class == 0) {
                    // goto LABEL_4;
                }
            } else {
                NativeSupport.setByteArrayRegion(v31, (int)0, 1, v675);
                do {
                    v675 = (int)((byte)(((long)(v673 << 8)) >> 56));
                    if (v31 == 0) {
                        if (NullPointerException.class == 0) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_623;
                    }
                    if ((((int)1) >= v31.length) || (((int)1) < 0)) {
                        if (ArrayIndexOutOfBoundsException.class == 0) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_623;
                    }
                    NativeSupport.setByteArrayRegion(v31, (int)1, 1, v675);
                    if (0 < 0xFF) {
                        v48 = 0 + 1;
                    } else {
                        v651 = Cipher.getInstance(v22);
                        v652 = SecretKeyFactory.getInstance(v27);
                        SecretKeyFactory.getInstance(v27) = v652;
                    }
                } while (8 != 64);
                if (DESKeySpec.class == 0) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (self. >= init>) {
                    // goto LABEL_4;
                }
                if (v31 != 0) {
                    super.<init>(v31);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if ((SecretKeyFactory.getInstance(v27)) != 0) {
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (IvParameterSpec.class == 0) {
                            // goto LABEL_4;
                        }
                        v59 = new IvParameterSpec();
                        if (v59 == 0) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (IvParameterSpec.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self. >= init>) {
                            // goto LABEL_4;
                        }
                        if (v59 != 0) {
                            super.<init>(new byte[8]);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (Cipher.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self.init == 0) {
                                // goto LABEL_4;
                            }
                            if (v651 != 0) {
                                v651.init(2, SecretKeyFactory.getInstance(v27).generateSecret(v31), v59);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v65 = new byte[8];
                                if (v65 == 0) {
                                    // goto LABEL_4;
                                }
                                if ((((int)0) >= v65.length) || (((int)0) < 0)) {
                                    if (ArrayIndexOutOfBoundsException.class == 0) {
                                        // goto LABEL_4;
                                    }
                                } else {
                                    v665 = (int)(SHIBYTE(0x85E6CB24ABA84F48));
                                    NativeSupport.setByteArrayRegion(v65, (int)0, 1, v665);
                                    if ((((int)1) >= v65.length) || (((int)1) < 0)) {
                                        if (ArrayIndexOutOfBoundsException.class == 0) {
                                            // goto LABEL_4;
                                        }
                                    } else {
                                        v666 = (int)(SBYTE6(0x85E6CB24ABA84F48));
                                        NativeSupport.setByteArrayRegion(v65, (int)1, 1, v666);
                                        if ((((int)2) >= v65.length) || (((int)2) < 0)) {
                                            if (ArrayIndexOutOfBoundsException.class == 0) {
                                                // goto LABEL_4;
                                            }
                                        } else {
                                            v667 = (int)(SBYTE5(0x85E6CB24ABA84F48));
                                            NativeSupport.setByteArrayRegion(v65, (int)2, 1, v667);
                                            v73 = (int)(0x85E6CB24ABA84F48 >>> 32);
                                            v73 = SBYTE4(0x85E6CB24ABA84F48);
                                            if ((((int)3) >= v65.length) || (((int)3) < 0)) {
                                                if (ArrayIndexOutOfBoundsException.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                            } else {
                                                NativeSupport.setByteArrayRegion(v65, (int)3, 1, v73);
                                                v76 = 0x85E6CB24ABA84F48 >> 24;
                                                v76 = SBYTE3(0x85E6CB24ABA84F48);
                                                if ((((int)4) >= v65.length) || (((int)4) < 0)) {
                                                    if (ArrayIndexOutOfBoundsException.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                } else {
                                                    NativeSupport.setByteArrayRegion(v65, (int)4, 1, v76);
                                                    v79 = 0x85E6CB24ABA84F48 >> 16;
                                                    v79 = SBYTE2(0x85E6CB24ABA84F48);
                                                    if ((((int)5) >= v65.length) || (((int)5) < 0)) {
                                                        if (ArrayIndexOutOfBoundsException.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                    } else {
                                                        NativeSupport.setByteArrayRegion(v65, (int)5, 1, v79);
                                                        v82 = 0x85E6CB24ABA84F48 >> 8;
                                                        v82 = SBYTE1(0x85E6CB24ABA84F48);
                                                        if ((((int)6) >= v65.length) || (((int)6) < 0)) {
                                                            if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                        } else {
                                                            NativeSupport.setByteArrayRegion(v65, (int)6, 1, v82);
                                                            if ((((int)7) >= v65.length) || (((int)7) < 0)) {
                                                                if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                NativeSupport.setByteArrayRegion(v65, (int)7, 1, &0x85E6CB24ABA84F48);
                                                                if (Cipher.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.doFinal == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v26 != 0) {
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v88 = v26.doFinal(v65);
                                                                    if ((v26.doFinal(v65)) != 0) {
                                                                        v89 = v26.doFinal(v65).length;
                                                                        if ((((int)0) >= v89) || (((int)0) < 0)) {
                                                                            if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                        } else {
                                                                            v90 = GetPrimitiveArrayCritical(v88, 0);
                                                                            ReleasePrimitiveArrayCritical(v88, v90, 2);
                                                                            if ((((int)1) >= v88.length) || (((int)1) < 0)) {
                                                                                if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                            } else {
                                                                                v92 = GetPrimitiveArrayCritical(v88, 0);
                                                                                ReleasePrimitiveArrayCritical(v88, v92, 2);
                                                                                if ((((int)2) >= v88.length) || (((int)2) < 0)) {
                                                                                    if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                } else {
                                                                                    v94 = GetPrimitiveArrayCritical(v88, 0);
                                                                                    ReleasePrimitiveArrayCritical(v88, v94, 2);
                                                                                    if ((((int)3) >= v88.length) || (((int)3) < 0)) {
                                                                                        if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                    } else {
                                                                                        v96 = GetPrimitiveArrayCritical(v88, 0);
                                                                                        ReleasePrimitiveArrayCritical(v88, v96, 2);
                                                                                        if ((((int)4) >= v88.length) || (((int)4) < 0)) {
                                                                                            if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                        } else {
                                                                                            v98 = GetPrimitiveArrayCritical(v88, 0);
                                                                                            ReleasePrimitiveArrayCritical(v88, v98, 2);
                                                                                            if ((((int)5) >= v88.length) || (((int)5) < 0)) {
                                                                                                if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                            } else {
                                                                                                v100 = GetPrimitiveArrayCritical(v88, 0);
                                                                                                ReleasePrimitiveArrayCritical(v88, v100, 2);
                                                                                                if ((((int)6) >= v88.length) || (((int)6) < 0)) {
                                                                                                    if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                } else {
                                                                                                    v102 = GetPrimitiveArrayCritical(v88, 0);
                                                                                                    ReleasePrimitiveArrayCritical(v88, v102, 2);
                                                                                                    if ((((int)7) < v88.length) && (((int)7) >= 0)) {
                                                                                                        v104 = GetPrimitiveArrayCritical(v88, 0);
                                                                                                        ReleasePrimitiveArrayCritical(v88, v104, 2);
                                                                                                        if ((0 - 255) <= 0xFFFFFEFF) {
                                                                                                        }
                                                                                                        if (0x85E6CB24ABA84F48 < 0) {
                                                                                                            sub_46EF43746ED0(stack, (int)0x85E6CB24ABA84F48);
                                                                                                            if (v646[3] >= 0x10) {
                                                                                                            }
                                                                                                            NativeSupport.raw(stack);
                                                                                                        } else {
                                                                                                            v109 = env;
                                                                                                            v110 = NativeSupport.raw(a1, (int)0x85E6CB24ABA84F48, iq.class, 0);
                                                                                                            if (v110 != 0) {
                                                                                                                if (((int)(NativeSupport.raw(21203, v679))) == 0) {
                                                                                                                    if (Object.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (lookup == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v112 = Object.lookup();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    // goto LABEL_4;
                                                                                                                    if (Class.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v114 = new Class[3];
                                                                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v114[0] = MethodHandles.Lookup.class;
                                                                                                                    if (String.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v114[1] = String.class;
                                                                                                                    if (MethodType.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v114[2] = MethodType.class;
                                                                                                                    if (MethodType.methodType == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v121 = MethodType.methodType();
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
                                                                                                                    v112.findStatic();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (Class.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v126 = new Class[2];
                                                                                                                    if (Long.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (Long.TYPE == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v126[0] = Long.TYPE;
                                                                                                                    v126[1] = Long.TYPE;
                                                                                                                    if (MethodType.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v134 = MethodType.methodType();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (Object.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v136 = new Object[3];
                                                                                                                    v136[0] = v112;
                                                                                                                    v136[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                                                                                                                    v136[2] = v134;
                                                                                                                    if (InternalUtil.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v679 = InternalUtil.invokeMethodHandle();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (InternalUtil.spreadOf == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v679 = InternalUtil.spreadOf();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v142 = NewGlobalRef(v679);
                                                                                                                    v679 = sub_46EF4360ED20(a1, 21203, v142);
                                                                                                                }
                                                                                                                v144 = new Object[2];
                                                                                                                v149 = Long.valueOf();
                                                                                                                v144[0] = v149;
                                                                                                                v150 = Long.valueOf();
                                                                                                                v144[1] = v150;
                                                                                                                v153 = InternalUtil.invokeSpread();
                                                                                                                v110[(int)0] = v153;
                                                                                                                if (((int)(NativeSupport.raw(21206, v679))) == 0) {
                                                                                                                    if (Object.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (lookup == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v155 = Object.lookup();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    // goto LABEL_4;
                                                                                                                    if (Class.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v157 = new Class[3];
                                                                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v157[0] = MethodHandles.Lookup.class;
                                                                                                                    if (String.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v157[1] = String.class;
                                                                                                                    if (MethodType.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v157[2] = MethodType.class;
                                                                                                                    if (MethodType.methodType == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v164 = MethodType.methodType();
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
                                                                                                                    v662 = v155.findStatic();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    // goto LABEL_4;
                                                                                                                    if (Class.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v169 = new Class[2];
                                                                                                                    if (Long.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (Long.TYPE == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v169[0] = Long.TYPE;
                                                                                                                    v169[1] = Long.TYPE;
                                                                                                                    if (MethodType.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v177 = MethodType.methodType();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (Object.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v179 = new Object[3];
                                                                                                                    v179[0] = v155;
                                                                                                                    v179[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                                                                                                                    v179[2] = v177;
                                                                                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v679 = InternalUtil.invokeMethodHandle();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (InternalUtil.spreadOf == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v679 = InternalUtil.spreadOf();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v183 = NewGlobalRef(v679);
                                                                                                                    v679 = sub_46EF4360ED20(a1, 21206, v183);
                                                                                                                }
                                                                                                                v185 = new Object[2];
                                                                                                                v190 = Long.valueOf();
                                                                                                                v185[0] = v190;
                                                                                                                v191 = Long.valueOf();
                                                                                                                v185[1] = v191;
                                                                                                                v194 = InternalUtil.invokeSpread();
                                                                                                                v110[(int)1] = v194;
                                                                                                                if (((int)(NativeSupport.raw(21207, v679))) == 0) {
                                                                                                                    if (Object.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (lookup == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v196 = Object.lookup();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    // goto LABEL_4;
                                                                                                                    if (Class.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v198 = new Class[3];
                                                                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v198[0] = MethodHandles.Lookup.class;
                                                                                                                    if (String.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v198[1] = String.class;
                                                                                                                    if (MethodType.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v198[2] = MethodType.class;
                                                                                                                    if (MethodType.methodType == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v205 = MethodType.methodType();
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
                                                                                                                    v662 = v196.findStatic();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    // goto LABEL_4;
                                                                                                                    if (Class.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v210 = new Class[2];
                                                                                                                    if (Long.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (Long.TYPE == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v210[0] = Long.TYPE;
                                                                                                                    v210[1] = Long.TYPE;
                                                                                                                    if (MethodType.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v218 = MethodType.methodType();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (Object.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v220 = new Object[3];
                                                                                                                    v220[0] = v196;
                                                                                                                    v220[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                                                                                                                    v220[2] = v218;
                                                                                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v679 = InternalUtil.invokeMethodHandle();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (InternalUtil.spreadOf == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v679 = InternalUtil.spreadOf();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v224 = NewGlobalRef(v679);
                                                                                                                    v679 = sub_46EF4360ED20(a1, 21207, v224);
                                                                                                                }
                                                                                                                v226 = new Object[2];
                                                                                                                v231 = Long.valueOf();
                                                                                                                v226[0] = v231;
                                                                                                                v232 = Long.valueOf();
                                                                                                                v226[1] = v232;
                                                                                                                v235 = InternalUtil.invokeSpread();
                                                                                                                v110[(int)2] = v235;
                                                                                                                if (((int)(NativeSupport.raw(21208, v679))) == 0) {
                                                                                                                    if (Object.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (lookup == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v237 = Object.lookup();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    // goto LABEL_4;
                                                                                                                    if (Class.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v239 = new Class[3];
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
                                                                                                                    if (MethodType.methodType == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v246 = MethodType.methodType();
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
                                                                                                                    v662 = v237.findStatic();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    // goto LABEL_4;
                                                                                                                    if (Class.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v251 = new Class[2];
                                                                                                                    if (Long.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (Long.TYPE == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v251[0] = Long.TYPE;
                                                                                                                    v251[1] = Long.TYPE;
                                                                                                                    if (MethodType.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v259 = MethodType.methodType();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (Object.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v261 = new Object[3];
                                                                                                                    v261[0] = v237;
                                                                                                                    v261[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                                                                                                                    v261[2] = v259;
                                                                                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v679 = InternalUtil.invokeMethodHandle();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (InternalUtil.spreadOf == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v679 = InternalUtil.spreadOf();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v265 = NewGlobalRef(v679);
                                                                                                                    v679 = sub_46EF4360ED20(a1, 21208, v265);
                                                                                                                }
                                                                                                                v267 = new Object[2];
                                                                                                                v272 = Long.valueOf();
                                                                                                                v267[0] = v272;
                                                                                                                v273 = Long.valueOf();
                                                                                                                v267[1] = v273;
                                                                                                                v276 = InternalUtil.invokeSpread();
                                                                                                                v110[(int)3] = v276;
                                                                                                                if (((int)(NativeSupport.raw(21209, v679))) == 0) {
                                                                                                                    if (Object.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (lookup == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v278 = Object.lookup();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    // goto LABEL_4;
                                                                                                                    if (Class.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v280 = new Class[3];
                                                                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v280[0] = MethodHandles.Lookup.class;
                                                                                                                    if (String.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v280[1] = String.class;
                                                                                                                    if (MethodType.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v280[2] = MethodType.class;
                                                                                                                    if (MethodType.methodType == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v287 = MethodType.methodType();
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
                                                                                                                    v662 = v278.findStatic();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    // goto LABEL_4;
                                                                                                                    if (Class.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v292 = new Class[2];
                                                                                                                    if (Long.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (Long.TYPE == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v292[0] = Long.TYPE;
                                                                                                                    v292[1] = Long.TYPE;
                                                                                                                    if (MethodType.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v300 = MethodType.methodType();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (Object.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v302 = new Object[3];
                                                                                                                    v302[0] = v278;
                                                                                                                    v302[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                                                                                                                    v302[2] = v300;
                                                                                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v679 = InternalUtil.invokeMethodHandle();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (InternalUtil.spreadOf == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v679 = InternalUtil.spreadOf();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v306 = NewGlobalRef(v679);
                                                                                                                    v679 = sub_46EF4360ED20(a1, 21209, v306);
                                                                                                                }
                                                                                                                v308 = new Object[2];
                                                                                                                v313 = Long.valueOf();
                                                                                                                v308[0] = v313;
                                                                                                                v314 = Long.valueOf();
                                                                                                                v308[1] = v314;
                                                                                                                v317 = InternalUtil.invokeSpread();
                                                                                                                v110[(int)4] = v317;
                                                                                                                if (((int)(NativeSupport.raw(21210, v679))) == 0) {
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
                                                                                                                    v662 = v319.findStatic();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    // goto LABEL_4;
                                                                                                                    if (Class.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v333 = new Class[2];
                                                                                                                    if (Long.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (Long.TYPE == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v333[0] = Long.TYPE;
                                                                                                                    v333[1] = Long.TYPE;
                                                                                                                    if (MethodType.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v341 = MethodType.methodType();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (Object.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v343 = new Object[3];
                                                                                                                    v343[0] = v319;
                                                                                                                    v343[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                                                                                                                    v343[2] = v341;
                                                                                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v679 = InternalUtil.invokeMethodHandle();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (InternalUtil.spreadOf == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v679 = InternalUtil.spreadOf();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v347 = NewGlobalRef(v679);
                                                                                                                    v679 = sub_46EF4360ED20(a1, 21210, v347);
                                                                                                                }
                                                                                                                v349 = new Object[2];
                                                                                                                v354 = Long.valueOf();
                                                                                                                v349[0] = v354;
                                                                                                                v355 = Long.valueOf();
                                                                                                                v349[1] = v355;
                                                                                                                v359 = InternalUtil.invokeSpread();
                                                                                                                v110[(int)5] = v359;
                                                                                                                rc.O = v110;
                                                                                                                v365 = env;
                                                                                                                v366 = NativeSupport.raw(a1, (int)0x85E6CB24ABA84F48, iq.class, 0);
                                                                                                                if (v366 != 0) {
                                                                                                                    if (((int)(NativeSupport.raw(21212, v679))) == 0) {
                                                                                                                        if (Object.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (lookup == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v368 = Object.lookup();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        // goto LABEL_4;
                                                                                                                        if (Class.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v370 = new Class[3];
                                                                                                                        if (MethodHandles.Lookup.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v370[0] = MethodHandles.Lookup.class;
                                                                                                                        if (String.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v370[1] = String.class;
                                                                                                                        if (MethodType.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v370[2] = MethodType.class;
                                                                                                                        if (MethodType.methodType == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v377 = MethodType.methodType();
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
                                                                                                                        v368.findStatic();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (Class.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v382 = new Class[2];
                                                                                                                        if (Long.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (Long.TYPE == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v382[0] = Long.TYPE;
                                                                                                                        v382[1] = Long.TYPE;
                                                                                                                        if (MethodType.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v390 = MethodType.methodType();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (Object.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v392 = new Object[3];
                                                                                                                        v392[0] = v368;
                                                                                                                        v392[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                                                                                                                        v392[2] = v390;
                                                                                                                        if (InternalUtil.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v679 = InternalUtil.invokeMethodHandle();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (InternalUtil.spreadOf == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v679 = InternalUtil.spreadOf();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v398 = NewGlobalRef(v679);
                                                                                                                        v679 = sub_46EF4360ED20(a1, 21212, v398);
                                                                                                                    }
                                                                                                                    v400 = new Object[2];
                                                                                                                    v405 = Long.valueOf();
                                                                                                                    v400[0] = v405;
                                                                                                                    v406 = Long.valueOf();
                                                                                                                    v400[1] = v406;
                                                                                                                    v409 = InternalUtil.invokeSpread();
                                                                                                                    v366[(int)0] = v409;
                                                                                                                    if (((int)(NativeSupport.raw(21213, v679))) == 0) {
                                                                                                                        if (Object.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (lookup == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v411 = Object.lookup();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        // goto LABEL_4;
                                                                                                                        if (Class.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v413 = new Class[3];
                                                                                                                        if (MethodHandles.Lookup.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v413[0] = MethodHandles.Lookup.class;
                                                                                                                        if (String.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v413[1] = String.class;
                                                                                                                        if (MethodType.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v413[2] = MethodType.class;
                                                                                                                        if (MethodType.methodType == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v420 = MethodType.methodType();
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
                                                                                                                        v661 = v411.findStatic();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        // goto LABEL_4;
                                                                                                                        if (Class.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v425 = new Class[2];
                                                                                                                        if (Long.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (Long.TYPE == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v425[0] = Long.TYPE;
                                                                                                                        v425[1] = Long.TYPE;
                                                                                                                        if (MethodType.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v433 = MethodType.methodType();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (Object.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v435 = new Object[3];
                                                                                                                        v435[0] = v411;
                                                                                                                        v435[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                                                                                                                        v435[2] = v433;
                                                                                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v679 = InternalUtil.invokeMethodHandle();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (InternalUtil.spreadOf == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v679 = InternalUtil.spreadOf();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v439 = NewGlobalRef(v679);
                                                                                                                        v679 = sub_46EF4360ED20(a1, 21213, v439);
                                                                                                                    }
                                                                                                                    v441 = new Object[2];
                                                                                                                    v446 = Long.valueOf();
                                                                                                                    v441[0] = v446;
                                                                                                                    v447 = Long.valueOf();
                                                                                                                    v441[1] = v447;
                                                                                                                    v450 = InternalUtil.invokeSpread();
                                                                                                                    v366[(int)1] = v450;
                                                                                                                    if (((int)(NativeSupport.raw(21214, v679))) == 0) {
                                                                                                                        if (Object.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (lookup == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v452 = Object.lookup();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        // goto LABEL_4;
                                                                                                                        if (Class.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v454 = new Class[3];
                                                                                                                        if (MethodHandles.Lookup.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v454[0] = MethodHandles.Lookup.class;
                                                                                                                        if (String.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v454[1] = String.class;
                                                                                                                        if (MethodType.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v454[2] = MethodType.class;
                                                                                                                        if (MethodType.methodType == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v461 = MethodType.methodType();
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
                                                                                                                        v661 = v452.findStatic();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        // goto LABEL_4;
                                                                                                                        if (Class.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v466 = new Class[2];
                                                                                                                        if (Long.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (Long.TYPE == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v466[0] = Long.TYPE;
                                                                                                                        v466[1] = Long.TYPE;
                                                                                                                        if (MethodType.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v474 = MethodType.methodType();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (Object.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v476 = new Object[3];
                                                                                                                        v476[0] = v452;
                                                                                                                        v476[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                                                                                                                        v476[2] = v474;
                                                                                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v679 = InternalUtil.invokeMethodHandle();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (InternalUtil.spreadOf == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v679 = InternalUtil.spreadOf();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v480 = NewGlobalRef(v679);
                                                                                                                        v679 = sub_46EF4360ED20(a1, 21214, v480);
                                                                                                                    }
                                                                                                                    v482 = new Object[2];
                                                                                                                    v487 = Long.valueOf();
                                                                                                                    v482[0] = v487;
                                                                                                                    v488 = Long.valueOf();
                                                                                                                    v482[1] = v488;
                                                                                                                    v491 = InternalUtil.invokeSpread();
                                                                                                                    v366[(int)2] = v491;
                                                                                                                    if (((int)(NativeSupport.raw(21215, v679))) == 0) {
                                                                                                                        if (Object.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (lookup == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v493 = Object.lookup();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        // goto LABEL_4;
                                                                                                                        if (Class.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v495 = new Class[3];
                                                                                                                        if (MethodHandles.Lookup.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v495[0] = MethodHandles.Lookup.class;
                                                                                                                        if (String.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v495[1] = String.class;
                                                                                                                        if (MethodType.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v495[2] = MethodType.class;
                                                                                                                        if (MethodType.methodType == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v502 = MethodType.methodType();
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
                                                                                                                        v661 = v493.findStatic();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        // goto LABEL_4;
                                                                                                                        if (Class.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v507 = new Class[2];
                                                                                                                        if (Long.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (Long.TYPE == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v507[0] = Long.TYPE;
                                                                                                                        v507[1] = Long.TYPE;
                                                                                                                        if (MethodType.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v515 = MethodType.methodType();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (Object.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v517 = new Object[3];
                                                                                                                        v517[0] = v493;
                                                                                                                        v517[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                                                                                                                        v517[2] = v515;
                                                                                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v679 = InternalUtil.invokeMethodHandle();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (InternalUtil.spreadOf == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v679 = InternalUtil.spreadOf();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v521 = NewGlobalRef(v679);
                                                                                                                        v679 = sub_46EF4360ED20(a1, 21215, v521);
                                                                                                                    }
                                                                                                                    v523 = new Object[2];
                                                                                                                    v528 = Long.valueOf();
                                                                                                                    v523[0] = v528;
                                                                                                                    v529 = Long.valueOf();
                                                                                                                    v523[1] = v529;
                                                                                                                    v532 = InternalUtil.invokeSpread();
                                                                                                                    v366[(int)3] = v532;
                                                                                                                    if (((int)(NativeSupport.raw(21217, v679))) == 0) {
                                                                                                                        if (Object.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (lookup == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v534 = Object.lookup();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        // goto LABEL_4;
                                                                                                                        if (Class.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v536 = new Class[3];
                                                                                                                        if (MethodHandles.Lookup.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v536[0] = MethodHandles.Lookup.class;
                                                                                                                        if (String.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v536[1] = String.class;
                                                                                                                        if (MethodType.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v536[2] = MethodType.class;
                                                                                                                        if (MethodType.methodType == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v543 = MethodType.methodType();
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
                                                                                                                        v661 = v534.findStatic();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        // goto LABEL_4;
                                                                                                                        if (Class.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v548 = new Class[2];
                                                                                                                        if (Long.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (Long.TYPE == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v548[0] = Long.TYPE;
                                                                                                                        v548[1] = Long.TYPE;
                                                                                                                        if (MethodType.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v556 = MethodType.methodType();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (Object.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v558 = new Object[3];
                                                                                                                        v558[0] = v534;
                                                                                                                        v558[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                                                                                                                        v558[2] = v556;
                                                                                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v679 = InternalUtil.invokeMethodHandle();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (InternalUtil.spreadOf == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v679 = InternalUtil.spreadOf();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v562 = NewGlobalRef(v679);
                                                                                                                        v679 = sub_46EF4360ED20(a1, 21217, v562);
                                                                                                                    }
                                                                                                                    v564 = new Object[2];
                                                                                                                    v569 = Long.valueOf();
                                                                                                                    v564[0] = v569;
                                                                                                                    v570 = Long.valueOf();
                                                                                                                    v564[1] = v570;
                                                                                                                    v573 = InternalUtil.invokeSpread();
                                                                                                                    v366[(int)4] = v573;
                                                                                                                    if (((int)(NativeSupport.raw(21219, v679))) == 0) {
                                                                                                                        if (Object.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (lookup == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v575 = Object.lookup();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        // goto LABEL_4;
                                                                                                                        if (Class.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v577 = new Class[3];
                                                                                                                        if (MethodHandles.Lookup.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v577[0] = MethodHandles.Lookup.class;
                                                                                                                        if (String.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v577[1] = String.class;
                                                                                                                        if (MethodType.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v577[2] = MethodType.class;
                                                                                                                        if (MethodType.methodType == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v584 = MethodType.methodType();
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
                                                                                                                        v673 = v575.findStatic();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        // goto LABEL_4;
                                                                                                                        if (Class.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v589 = new Class[2];
                                                                                                                        if (Long.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (Long.TYPE == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v589[0] = Long.TYPE;
                                                                                                                        v589[1] = Long.TYPE;
                                                                                                                        if (MethodType.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v597 = MethodType.methodType();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (Object.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v599 = new Object[3];
                                                                                                                        v599[0] = v575;
                                                                                                                        v599[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                                                                                                                        v599[2] = v597;
                                                                                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v679 = InternalUtil.invokeMethodHandle();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (InternalUtil.spreadOf == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v679 = InternalUtil.spreadOf();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v603 = NewGlobalRef(v679);
                                                                                                                        v679 = sub_46EF4360ED20(a1, 21219, v603);
                                                                                                                    }
                                                                                                                    v605 = new Object[2];
                                                                                                                    v610 = Long.valueOf();
                                                                                                                    v605[0] = v610;
                                                                                                                    v611 = Long.valueOf();
                                                                                                                    v605[1] = v611;
                                                                                                                    v615 = InternalUtil.invokeSpread();
                                                                                                                    v366[(int)5] = v615;
                                                                                                                    rc.Z = v366;
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        if (NullPointerException.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                    }
                                                                } else {
                                                                    if (NullPointerException.class == 0) {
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
                            } else {
                                if (NullPointerException.class == 0) {
                                    // goto LABEL_4;
                                }
                            }
                        } else {
                            if (NullPointerException.class == 0) {
                                // goto LABEL_4;
                            }
                        }
                    } else {
                        if (NullPointerException.class == 0) {
                            // goto LABEL_4;
                        }
                    }
                } else {
                    if (NullPointerException.class == 0) {
                        // goto LABEL_4;
                    }
                }
            }
            // label LABEL_623:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
