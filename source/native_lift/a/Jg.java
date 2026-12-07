package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Jg
public class Jg {

    private int Q; // I
    private long K; // J
    private double b; // D
    private long k; // J
    private static String q; // Ljava/lang/String;
    private static long a; // J
    private static Object[] c; // [Ljava/lang/Object;
    private static String[] d; // [Ljava/lang/String;

    public Jg(int arg0, Duration arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3b6649d0  ((ILjava/time/Duration;)La/Jg;)
    // lift confidence: low
    public static Jg G(int arg0, Duration arg1) {
            long v9;

        v9 = new Jg();
        if (v9 != 0) {
            super.<init>(arg0);
        }
            return v9 = new Jg();
    }

    // native EA: 0x46ef3b664ab0  (()Z)
    // lift confidence: low
    public synchronized boolean x() {
            long v8;
            long v9;
            int v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v29;
            long v30;
            long v31;
            long v32;
            long v33;
            long v40;
            long v41;
            long v47;
            long v48;
            long v55;
            byte v57;
            long v59;
            long v62;
            long v68;
            long v70;
            long v73;
            long v79;
            long v82;
            long v84;
            long v90;
            long v93;
            long v94;
            long v96;
            long v98;
            long v99;
            long v105;
            long v106;
            long v110;
            long v112;
            long v113;
            long v118;
            long v119;
            long v125;
            long v126;
            long v130;
            long v132;
            long v133;
            long v135;
            long v136;
            long v139;
            long v146;
            long v148;
            long v154;
            long v155;
            long v160;
            long v162;
            long v165;
            long v166;
            long v169;
            long v171;
            long v178;
            long v183;
            long v192;
            long v194;
            long v200;
            long v204;
            long v207;
            long v211;
            long v213;
            long v219;
            long v220;
            long v225;
            long v227;
            long v230;
            long v231;
            long v234;
            long v239;
            long v240;
            long v244;
            long v245;
            long v249;
            long v251;
            long v258;
            long v263;
            long v272;
            long v274;
            long v281;
            long v282;
            long v284;
            long v291;
            long v293;
            long v299;
            long v301;
            long v306;
            long v309;
            long v311;
            long v317;
            long v321;
            long v323;
            long v326;
            long v330;
            long v335;
            long v336;
            long v341;
            long v347;
            long v351;
            long v353;
            long v360;
            long v368;
            long v380;
            long v382;
            long v389;
            long v395;
            long v398;
            long v401;
            long v404;
            long v410;
            double v411;
            double v412;
            long v414;
            long v416;

        v411 = COERCE_DOUBLE(Jg.a);
        v8 = v411 ^ 0x3A07CD9DA565;
        v9 = v411 ^ 0x4CF78D3C0F92;
        v10 = (LOWORD(v411)) ^ 0xF92;
        v411 = 5.742005885008394e-143;
        if (((int)(NativeSupport.raw(79779, v410))) == 0) {
            v59 = Object.lookup();
            v62 = new Class[3];
            v62[0] = MethodHandles.Lookup.class;
            v62[1] = String.class;
            v68 = env;
            NativeSupport.raw(a1, v62, 2, MethodType.class);
            v70 = MethodType.methodType();
            v416 = v59.findStatic();
            return false;
            v73 = new Class[2];
            v79 = GetStaticObjectField(Long.class);
            v73[0] = v79;
            v73[1] = Long.TYPE;
            v82 = MethodType.methodType();
            v84 = new Object[3];
            v84[0] = v59;
            v84[1] = "\u00f5";
            v84[2] = v82;
            v410 = InternalUtil.invokeMethodHandle();
            v410 = InternalUtil.spreadOf();
            v90 = NewGlobalRef(v410);
            v410 = sub_46EF4360ED20(a1, 79779, v90);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        return false;
        v414 = 2;
        v29 = Integer.valueOf(v10);
        if (v10 == 0) {
            // goto LABEL_227;
        }
        v10[0] = /*value unresolved*/ null;
        v30 = v9 >> 16;
        v31 = Integer.valueOf(v30);
        if (v9 <= > 16) {
            // goto LABEL_227;
        }
        v9 >> 16[0] = /*value unresolved*/ null;
        v32 = HIWORD(v411);
        v33 = Integer.valueOf(v32);
        if ((HIWORD(v411)) == 0) {
            // goto LABEL_227;
        }
        HIWORD(v411)[0] = /*value unresolved*/ null;
        if (self == 0.0) {
            // goto LABEL_227;
        }
        COERCE_DOUBLE(self).y(HIWORD(v411));
        if (v22 == 0.0) {
            if (self != 0.0) {
                // goto LABEL_81;
            }
            v112 = env;
            if (NullPointerException.class == 0) {
                v113 = NativeSupport.raw(a1);
                // label LABEL_108:
                v55 = env;
                if (Pl.class == 0) {
                    // goto LABEL_294;
                }
                if ((NativeSupport.raw(a1, COERCE_DOUBLE(v113), Pl.class)) == 0) {
                    if ((COERCE_DOUBLE(v113) instanceof Pl) == 0) {
                        // goto LABEL_296;
                    }
                    // label LABEL_214:
                    // goto LABEL_215;
                }
                v412 = 5.603254124908917e-143;
                if (((int)(NativeSupport.raw(79781, v410))) != 0) {
                    // label LABEL_111:
                    v118 = env;
                    v119 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v119[0] = COERCE_DOUBLE(v113);
                    v125 = Long.valueOf();
                    v119[1] = v125;
                    v126 = Long.valueOf();
                    v119[2] = v126;
                    v130 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                    if (v130 == 0.0) {
                        v323 = env;
                        if (NullPointerException.class == 0) {
                            v136 = NativeSupport.raw(a1);
                            // goto LABEL_212;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    } else {
                        Throw();
                    }
                    // goto LABEL_133;
                    // goto LABEL_211;
                }
                // label LABEL_133:
                v136 = NativeSupport.exceptionOccurred();
                // label LABEL_212:
                v96 = env;
                if (Pl.class == 0) {
                    // goto LABEL_229;
                }
                if ((NativeSupport.raw(a1, COERCE_DOUBLE(v136), Pl.class)) == 0) {
                    // goto LABEL_296;
                }
                // goto LABEL_214;
                v118 = env;
                if (Class.class == 0) {
                    // goto LABEL_211;
                }
                v204 = NativeSupport.raw(a1, 3, Class.class, 0);
                v118 = env;
                // label LABEL_211:
                v136 = NativeSupport.raw(a1);
                // goto LABEL_212;
                NativeSupport.raw(a1, v204, 2, v207);
                if (methodType == 0) {
                    // goto LABEL_133;
                }
                v211 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_133;
                }
                // goto LABEL_133;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_133;
                }
                v213 = env;
                if (self.findStatic == 0) {
                    v136 = NativeSupport.raw(a1);
                    // goto LABEL_212;
                }
                v404 = NativeSupport.raw(a1, "a");
                v135.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_133;
                }
                if (Pl.class == 0) {
                    // label LABEL_302:
                    NativeSupport.exceptionOccurred();
                    // goto LABEL_295;
                }
                v219 = env;
                v220 = NativeSupport.raw(a1, 3, Class.class, 0, v404, v211, MethodHandles.Lookup.class, v410);
                v219 = env;
                NativeSupport.raw(a1, v220, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_210;
                }
                v225 = env;
                if (Long.TYPE == 0) {
                    v231 = NativeSupport.raw(a1);
                    // goto LABEL_375;
                }
                v227 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v220[1] = v227;
                v220[2] = Long.TYPE;
                // label LABEL_210:
                // label LABEL_375:
                if ((v231 instanceof Pl) == 0) {
                    // goto LABEL_377;
                }
                // label LABEL_215:
                v412 = 5.603254124908917e-143;
                if (((int)(NativeSupport.raw(79783, v410))) == 0) {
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
                    v274[1] = "\u00f5";
                    v274[2] = v272;
                    v410 = InternalUtil.invokeMethodHandle();
                    v410 = InternalUtil.spreadOf();
                    v200 = NewGlobalRef(v410);
                    // goto LABEL_258;
                }
                // label LABEL_216:
                v234 = new Object[3];
                v234[0] = COERCE_DOUBLE(v231);
                v239 = Long.valueOf();
                v234[1] = v239;
                v240 = Long.valueOf();
                v234[2] = v240;
                v244 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                if (v244 != 0.0) {
                    v245 = env;
                    // label LABEL_297:
                    NativeSupport.raw(a1);
                    return false;
                }
                // label LABEL_227:
                return false;
                v219 = env;
                v389 = NativeSupport.raw(a1, 3, Object.class, 0, v220);
                v389[0] = v135;
                v389[1] = "\u00f5";
                v389[2] = v230;
                v410 = InternalUtil.invokeMethodHandle();
                v410 = InternalUtil.spreadOf();
                v395 = NewGlobalRef(v410);
                v410 = sub_46EF4360ED20(a1, 79781, v395);
                // goto LABEL_111;
                // goto LABEL_210;
                v231 = NativeSupport.raw(a1);
                // goto LABEL_375;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_81:
            v411 = COERCE_DOUBLE(v244).b;
            if (v411 < 1.0) {
                return false;
            }
            // goto LABEL_33;
            v113 = NativeSupport.exceptionOccurred();
            // goto LABEL_108;
        }
        // label LABEL_33:
        if (self == 0.0) {
            v93 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_138;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_88;
            }
        }
        if (Jg.class == 0) {
            // goto LABEL_88;
        }
        if (self.b == 0) {
            // goto LABEL_88;
        }
        v412 = COERCE_DOUBLE(self).b;
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        v412 = v412 + (-1.0);
        if (self == 0.0) {
            v93 = env;
            if (NullPointerException.class == 0) {
                // label LABEL_138:
                v94 = NativeSupport.raw(a1);
                // goto LABEL_89;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_88;
            }
        }
        COERCE_DOUBLE(self).b = /*value unresolved*/ 0;
        if (NativeSupport.hasException()) {
            // label LABEL_88:
            v94 = NativeSupport.exceptionOccurred();
            // label LABEL_89:
            v96 = env;
            if (Pl.class == 0) {
                // goto LABEL_229;
            }
            if ((NativeSupport.raw(a1, v94, Pl.class)) == 0) {
                // goto LABEL_296;
            }
            // label LABEL_91:
            v412 = 5.603254124908917e-143;
            if (((int)(NativeSupport.raw(79785, v410))) != 0) {
                // goto LABEL_92;
            }
            if (Object.class == 0) {
                // goto LABEL_127;
            }
            if (lookup == 0) {
                // goto LABEL_127;
            }
            v132 = Object.lookup();
            // goto LABEL_127;
            v98 = env;
            if (Class.class == 0) {
                // goto LABEL_158;
            }
            v139 = NativeSupport.raw(a1, 3, Class.class, 0);
            v98 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_158;
            }
            NativeSupport.raw(a1, v139, 0, MethodHandles.Lookup.class);
            v98 = env;
            if (String.class == 0) {
                // goto LABEL_158;
            }
            NativeSupport.raw(a1, v139, 1, String.class);
            v98 = env;
            if (MethodType.class == 0) {
                // goto LABEL_158;
            }
            NativeSupport.raw(a1, v139, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_127;
            }
            v146 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_127;
            }
            // goto LABEL_127;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_127;
            }
            v148 = env;
            if (self.findStatic == 0) {
                v133 = NativeSupport.raw(a1);
                // goto LABEL_159;
            }
            v401 = NativeSupport.raw(a1, "a");
            v132.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_127;
            }
            v154 = env;
            v155 = NativeSupport.raw(a1, 3, Class.class, 0, v401, v146, MethodHandles.Lookup.class);
            v154 = env;
            NativeSupport.raw(a1, v155, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_157:
                v166 = NativeSupport.exceptionOccurred();
                // goto LABEL_334;
            }
            v160 = env;
            if (Long.TYPE == 0) {
                v166 = NativeSupport.raw(a1);
                // goto LABEL_334;
            }
            v162 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v155[1] = v162;
            v155[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_157;
            }
            v165 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_157;
            }
            v154 = env;
            v341 = NativeSupport.raw(a1, 3, Object.class, 0, v155);
            v341[0] = v132;
            v341[1] = "\u00f5";
            v341[2] = v165;
            v410 = InternalUtil.invokeMethodHandle();
            v410 = InternalUtil.spreadOf();
            v347 = NewGlobalRef(v410);
            v410 = sub_46EF4360ED20(a1, 79785, v347);
            // label LABEL_92:
            v98 = env;
            v99 = NativeSupport.raw(a1, 3, Object.class, 0);
            v99[0] = COERCE_DOUBLE(v94);
            if (Long.class == 0) {
                // goto LABEL_127;
            }
            if (Long.class == 0) {
                // goto LABEL_127;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_127;
            }
            v105 = Long.valueOf();
            v99[1] = v105;
            if (NativeSupport.hasException()) {
                // goto LABEL_127;
            }
            v106 = Long.valueOf();
            v99[2] = v106;
            if (NativeSupport.hasException()) {
                // goto LABEL_127;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_127;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_127;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_127;
            }
            v110 = COERCE_DOUBLE(InternalUtil.invokeSpread());
            if (NativeSupport.hasException()) {
                // goto LABEL_127;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_127;
            }
            if (v110 != 0.0) {
                Throw();
                // label LABEL_127:
                v133 = NativeSupport.exceptionOccurred();
                // goto LABEL_159;
            }
            v321 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_127;
            v133 = NativeSupport.raw(a1);
            // label LABEL_159:
            v96 = env;
            v57 = NativeSupport.raw(a1, v133, Pl.class);
            // label LABEL_161:
            if (v57 != 0) {
                // label LABEL_162:
                // goto LABEL_163;
            }
            // label LABEL_296:
            v245 = env;
            // goto LABEL_297;
            // label LABEL_229:
            NativeSupport.raw(a1);
            // goto LABEL_296;
            // label LABEL_158:
            v133 = NativeSupport.raw(a1);
            // goto LABEL_159;
            // goto LABEL_157;
            v166 = NativeSupport.raw(a1);
            // label LABEL_334:
            if ((v166 instanceof Pl) != 0) {
                // label LABEL_163:
                v412 = 5.603254124908917e-143;
                if (((int)(NativeSupport.raw(79786, v410))) == 0) {
                    v169 = Object.lookup();
                    return false;
                    v171 = new Class[3];
                    v171[0] = MethodHandles.Lookup.class;
                    v171[1] = String.class;
                    v171[2] = MethodType.class;
                    v178 = MethodType.methodType();
                    return false;
                    v169.findStatic();
                    return false;
                    v183 = new Class[3];
                    v183[0] = Object.class;
                    v183[1] = Long.TYPE;
                    v183[2] = Long.TYPE;
                    v192 = MethodType.methodType();
                    v194 = new Object[3];
                    v194[0] = v169;
                    v194[1] = "\u00f5";
                    v194[2] = v192;
                    v410 = InternalUtil.invokeMethodHandle();
                    v410 = InternalUtil.spreadOf();
                    v200 = NewGlobalRef(v410);
                    // label LABEL_258:
                    v410 = sub_46EF4360ED20(a1, 79786, v200);
                    // goto LABEL_216;
                }
                // goto LABEL_216;
            }
            // label LABEL_377:
            v245 = env;
            // goto LABEL_297;
            // goto LABEL_302;
        }
        v411 = 1;
        if (v22 == 0.0) {
            return false;
        }
        v412 = 5.833634620025804e-143;
        if (((int)(NativeSupport.raw(79784, v410))) != 0) {
            // goto LABEL_41;
        }
        if (Object.class == 0) {
            // goto LABEL_263;
        }
        if (lookup == 0) {
            // goto LABEL_263;
        }
        v281 = Object.lookup();
        // goto LABEL_263;
        v40 = env;
        if (Class.class == 0) {
            // goto LABEL_289;
        }
        v284 = NativeSupport.raw(a1, 3, Class.class, 0);
        v40 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_289;
        }
        NativeSupport.raw(a1, v284, 0, MethodHandles.Lookup.class);
        v40 = env;
        if (String.class == 0) {
            // goto LABEL_289;
        }
        NativeSupport.raw(a1, v284, 1, String.class);
        v40 = env;
        if (MethodType.class == 0) {
            // goto LABEL_289;
        }
        NativeSupport.raw(a1, v284, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_263;
        }
        v291 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_263;
        }
        // goto LABEL_263;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_263;
        }
        v293 = env;
        if (self.findStatic == 0) {
            v282 = NativeSupport.raw(a1);
            // goto LABEL_290;
        }
        NativeSupport.raw(a1, "a");
        v281.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_263;
        }
        if (Boolean.class == 0) {
            // goto LABEL_263;
        }
        v299 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_366;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v40 = env;
        if (Class.class == 0) {
            // goto LABEL_289;
        }
        v301 = NativeSupport.raw(a1, 2, Class.class, 0);
        if (Long.class == 0) {
            // label LABEL_263:
            v282 = NativeSupport.exceptionOccurred();
            // goto LABEL_290;
        }
        v299 = env;
        if (Long.TYPE == 0) {
            // label LABEL_366:
            v282 = NativeSupport.raw(a1);
            // label LABEL_290:
            v55 = env;
            if ((NativeSupport.raw(a1, v282, Pl.class)) == 0) {
                if ((v282 instanceof Pl) != 0) {
                    // goto LABEL_162;
                }
                // goto LABEL_296;
            }
            // goto LABEL_91;
            // goto LABEL_294;
        }
        v306 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v301[0] = v306;
        v301[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_263;
        }
        v309 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_263;
        }
        v40 = env;
        if (Object.class == 0) {
            // goto LABEL_289;
        }
        v311 = NativeSupport.raw(a1, 3, Object.class, 0, v301, v291);
        v311[0] = v281;
        v311[1] = "\u00f5";
        v311[2] = v309;
        if (InternalUtil.class == 0) {
            // goto LABEL_263;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_263;
        }
        v410 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_263;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_263;
        }
        v410 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_263;
        }
        v317 = NewGlobalRef(v410);
        v410 = sub_46EF4360ED20(a1, 79784, v317);
        // label LABEL_41:
        v40 = env;
        if (Object.class == 0) {
            // label LABEL_289:
            v282 = NativeSupport.raw(a1);
            // goto LABEL_290;
        }
        v41 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_263;
        }
        if (Long.class == 0) {
            // goto LABEL_263;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_263;
        }
        v47 = Long.valueOf();
        v41[0] = v47;
        if (NativeSupport.hasException()) {
            // goto LABEL_263;
        }
        v48 = Long.valueOf();
        v41[1] = v48;
        if (NativeSupport.hasException()) {
            // goto LABEL_263;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_263;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_263;
        }
        v282 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
        v55 = env;
        if ((NativeSupport.raw(a1, v282, Pl.class)) == 0) {
            v57 = v282 instanceof Pl;
            // goto LABEL_161;
        }
        // goto LABEL_91;
        // label LABEL_294:
        NativeSupport.raw(a1);
        // label LABEL_295:
        // goto LABEL_296;
        v412 = ((int)v412) == 0;
        if (((int)(NativeSupport.raw(79787, v410))) == 0) {
            v351 = Object.lookup();
            return false;
            v353 = new Class[3];
            v353[0] = MethodHandles.Lookup.class;
            v353[1] = String.class;
            v353[2] = MethodType.class;
            v360 = MethodType.methodType();
            return false;
            v351.findStatic();
            v368 = new Class[3];
            v368[0] = Boolean.TYPE;
            v368[1] = Long.TYPE;
            v368[2] = Long.TYPE;
            v380 = MethodType.methodType();
            v382 = new Object[3];
            v382[0] = v351;
            v382[1] = "\u00f5";
            v382[2] = v380;
            v410 = InternalUtil.invokeMethodHandle();
            v410 = InternalUtil.spreadOf();
            v398 = NewGlobalRef(v410);
            v410 = sub_46EF4360ED20(a1, 79787, v398);
        }
        v326 = new Object[3];
        v330 = Boolean.valueOf();
        v326[0] = v330;
        v335 = Long.valueOf();
        v326[1] = v335;
        v336 = Long.valueOf();
        v326[2] = v336;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3b669450  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void y(Object[] arg0) {
            byte v11;
            long v24;
            long v29;
            long v30;
            long v34;
            long v38;
            long v41;
            long v45;
            long v48;
            long v53;
            long v57;
            long v63;
            long v66;
            long v68;
            long v74;
            long v77;
            long v84;
            long v91;
            long v93;
            long v99;
            long v100;
            long v104;
            long v105;
            long v110;
            long v112;
            long v119;
            long v124;
            long v127;
            long v135;
            long v137;
            long v143;
            long v149;
            long v150;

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
            // goto LABEL_131;
        }
        arg0[1].intValue();
        if (arg0.length <= 0) {
            // label LABEL_18:
            // goto LABEL_132;
        }
        if ((arg0[0] instanceof Integer) == 0) {
            // goto LABEL_49;
        }
        if (arg0[0] == 0) {
            // label LABEL_131:
            // label LABEL_132:
            return;
        }
        arg0[0].intValue();
        if (arg0.length <= 2) {
            // goto LABEL_18;
        }
        if ((arg0[2] instanceof Integer) == 0) {
            // label LABEL_49:
            // goto LABEL_132;
        }
        if (arg0[2] == 0) {
            // goto LABEL_131;
        }
        arg0[2].intValue();
        if (((int)(NativeSupport.raw(79790, v149))) == 0) {
            v150 = Object.lookup();
            return;
            v45 = new Class[3];
            v48 = env;
            NativeSupport.raw(a1, v45, 0, MethodHandles.Lookup.class);
            v45[1] = String.class;
            v45[2] = MethodType.class;
            v53 = MethodType.methodType();
            v150 = v150.findStatic();
            return;
            v57 = new Class[2];
            v63 = GetStaticObjectField(Long.class);
            v57[0] = v63;
            v57[1] = Long.TYPE;
            v66 = MethodType.methodType();
            v68 = new Object[3];
            v68[0] = v150;
            v68[1] = "\u00f5";
            v68[2] = v66;
            v149 = InternalUtil.invokeMethodHandle();
            v149 = InternalUtil.spreadOf();
            v74 = NewGlobalRef(v149);
            v149 = sub_46EF4360ED20(a1, 79790, v74);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        v38 = System.nanoTime();
        v41 = NativeSupport.raw(a1, 0, v38 - self.k);
        if (v34 != 0) {
            // goto LABEL_45;
        }
        if (v41 <= 0) {
            return;
        }
        // goto LABEL_168;
        v77 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_116;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_168:
        v77 = env;
        if (self.Q == 0) {
            // goto LABEL_116;
        }
        NativeSupport.raw(a1, self, self.Q);
        // goto LABEL_85;
        v77 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_116;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_85:
        v77 = env;
        if (self.b == 0) {
            // goto LABEL_116;
        }
        NativeSupport.raw(a1, self, self.b);
        // goto LABEL_169;
        v77 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_116;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_169:
        v77 = env;
        if (self.Q == 0) {
            // goto LABEL_116;
        }
        NativeSupport.raw(a1, self, self.Q);
        // goto LABEL_170;
        v77 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_116;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_170:
        v77 = env;
        if (self.K == 0) {
            // goto LABEL_116;
        }
        NativeSupport.raw(a1, self, self.K);
        sub_46EF4360F6C0(a1);
        // goto LABEL_95;
        v77 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_116;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_95:
        v77 = env;
        NativeSupport.raw(a1, self, self.b);
        // label LABEL_45:
        self.k = v38;
        return;
        // goto LABEL_103;
        // label LABEL_116:
        v84 = NativeSupport.raw(a1);
        // label LABEL_117:
        v91 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v84, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(79794, v149))) == 0) {
                    v110 = Object.lookup();
                    return;
                    v112 = new Class[3];
                    v112[0] = MethodHandles.Lookup.class;
                    v112[1] = String.class;
                    v112[2] = MethodType.class;
                    v119 = MethodType.methodType();
                    return;
                    v110.findStatic();
                    return;
                    v124 = new Class[3];
                    v127 = env;
                    NativeSupport.raw(a1, v124, 0, Object.class);
                    v124[1] = Long.TYPE;
                    v124[2] = Long.TYPE;
                    v135 = MethodType.methodType();
                    v137 = new Object[3];
                    v137[0] = v110;
                    v137[1] = "\u00f5";
                    v137[2] = v135;
                    v149 = InternalUtil.invokeMethodHandle();
                    v149 = InternalUtil.spreadOf();
                    v143 = NewGlobalRef(v149);
                    v149 = sub_46EF4360ED20(a1, 79794, v143);
                }
                v93 = new Object[3];
                v93[0] = v84;
                v99 = Long.valueOf();
                v93[1] = v99;
                v100 = Long.valueOf();
                v93[2] = v100;
                v104 = InternalUtil.invokeSpread();
                if (v104 != 0) {
                    v105 = env;
                    // label LABEL_137:
                    NativeSupport.raw(a1, v104);
                    return;
                }
                // goto LABEL_131;
            }
        } else {
            NativeSupport.raw(a1);
        }
        v105 = env;
        // goto LABEL_137;
        // label LABEL_103:
        v84 = NativeSupport.exceptionOccurred();
        // goto LABEL_117;
    }

    public static void q(String arg0) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef3b66b000  (()Ljava/lang/String;)
    // lift confidence: high
    public static String d() {
            return Jg.q;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3b66b0a0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3b66b0b0  ((JJ)I)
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
        if (Jg.class == 0) {
            // goto LABEL_138;
        }
        if (Jg.d == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Jg.d == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Jg.d.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Jg.d[0] != 0) {
            // goto LABEL_7;
        }
        if (Jg.class == 0) {
            // goto LABEL_138;
        }
        if (Jg.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Jg.c == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Jg.c.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Jg.c[0] != 0) && ((Jg.c[0] instanceof String) != 0)) {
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
                    v62 = ((-57) + ((v5 >> 35) & 0x7F)) + ((((-57) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Jg.c[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Jg.c[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Jg.c[0].toCharArray();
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
                        if (Jg.class == 0) {
                            break;
                        }
                        if (Jg.d == 0) {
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
                        if (Jg.d == 0) {
                            // goto LABEL_135;
                        }
                        Jg.d[(int)v6] = v50;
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

    // native EA: 0x46ef3b66bf70  (()V)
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
            long v69;
            long v70;
            long v71;
            long v72;
            long v73;
            long v74;
            long v75;
            long v76;
            long v77;
            long v78;
            long v79;
            long v80;
            Object[] v96 = new Object[3];
            Object[] v98 = new Object[4];
            Object[] v100 = new Object[5];
            Object[] v103 = new Object[8];
            Object[] v106 = new Object[4];
            Object[] v107 = new Object[4];
            Object[] v108 = new Object[8];
            Object[] v110 = new Object[8];
            Object[] v112 = new Object[11];

        if (((int)(NativeSupport.raw(79795, v80))) != 0) {
            if (Jg.c == 0) {
                // goto LABEL_59;
            }
        } else {
            __rdtsc();
            v31 = NativeSupport.newString(&0x3F0041007E0066);
            v80 = v31.intern();
            v33 = NewGlobalRef(v80);
            v80 = sub_46EF4360ED20(env, 79795, v33);
            if (Jg.c == 0) {
                // goto LABEL_59;
            }
        }
        Jg.c[0] = v80;
        if (((int)(NativeSupport.raw(79796, v79))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v35 = NativeSupport.newString(stack);
            v79 = v35.intern();
            v37 = NewGlobalRef(v79);
            v79 = sub_46EF4360ED20(env, 79796, v37);
        }
        Jg.c[1] = v79;
        Jg.c[2] = Void.TYPE;
        if (((int)(NativeSupport.raw(79797, v78))) != 0) {
            if (Jg.d == 0) {
                // goto LABEL_59;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v38 = NativeSupport.newString(stack);
            v78 = v38.intern();
            v40 = NewGlobalRef(v78);
            v78 = sub_46EF4360ED20(env, 79797, v40);
            if (Jg.d == 0) {
                // goto LABEL_59;
            }
        }
        Jg.d[2] = v78;
        if (((int)(NativeSupport.raw(79798, v77))) != 0) {
        } else {
            __rdtsc();
            v41 = NativeSupport.newString(&0x31004F00680014);
            v77 = v41.intern();
            v43 = NewGlobalRef(v77);
            v77 = sub_46EF4360ED20(env, 79798, v43);
        }
        Jg.c[3] = v77;
        Jg.c[4] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(79799, v76))) != 0) {
            if (Jg.d != 0) {
                // goto LABEL_33;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v44 = NativeSupport.newString(stack);
            v76 = v44.intern();
            v46 = NewGlobalRef(v76);
            v76 = sub_46EF4360ED20(env, 79799, v46);
            if (Jg.d != 0) {
                // label LABEL_33:
                Jg.d[4] = v76;
                if (((int)(NativeSupport.raw(79800, v75))) != 0) {
                } else {
                    __rdtsc();
                    v47 = NativeSupport.newString(&0x4003200180030);
                    v75 = v47.intern();
                    v49 = NewGlobalRef(v75);
                    v75 = sub_46EF4360ED20(env, 79800, v49);
                }
                Jg.c[5] = v75;
                if (((int)(NativeSupport.raw(79801, v74))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v50 = NativeSupport.newString(stack);
                    v74 = v50.intern();
                    v52 = NewGlobalRef(v74);
                    v74 = sub_46EF4360ED20(env, 79801, v52);
                }
                Jg.c[6] = v74;
                if (((int)(NativeSupport.raw(79802, v73))) != 0) {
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
                    v53 = NativeSupport.newString(stack);
                    v73 = v53.intern();
                    v55 = NewGlobalRef(v73);
                    v73 = sub_46EF4360ED20(env, 79802, v55);
                }
                Jg.c[7] = v73;
                if (((int)(NativeSupport.raw(79803, v72))) != 0) {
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
                    v56 = NativeSupport.newString(stack);
                    v72 = v56.intern();
                    v58 = NewGlobalRef(v72);
                    v72 = sub_46EF4360ED20(env, 79803, v58);
                }
                Jg.c[8] = v72;
                if (((int)(NativeSupport.raw(79804, v71))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v59 = NativeSupport.newString(stack);
                    v71 = v59.intern();
                    v61 = NewGlobalRef(v71);
                    v71 = sub_46EF4360ED20(env, 79804, v61);
                }
                Jg.c[9] = v71;
                if (((int)(NativeSupport.raw(79805, v70))) != 0) {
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
                    v62 = NativeSupport.newString(stack);
                    v70 = v62.intern();
                    v64 = NewGlobalRef(v70);
                    v70 = sub_46EF4360ED20(env, 79805, v64);
                }
                Jg.c[10] = v70;
                if (((int)(NativeSupport.raw(79806, v69))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v65 = NativeSupport.newString(stack);
                    v69 = v65.intern();
                    v67 = NewGlobalRef(v69);
                    v69 = sub_46EF4360ED20(env, 79806, v67);
                }
                Jg.c[11] = v69;
                return;
            }
        }
        // label LABEL_59:
    }

    // native EA: 0x46ef3b66d550  ((JJ)Ljava/lang/Class;)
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

        v53 = Jg.a(arg0);
        v54 = v53;
        if (Jg.c == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Jg.c.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Jg.c[0] == 0) || (v15 = Jg.c[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Jg.c[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Jg.class == 0) {
            // goto LABEL_41;
        }
        if (Jg.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Jg.d == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Jg.class, Jg.d);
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
        if (Jg.class == 0) {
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
        if (Jg.class == 0) {
            // goto LABEL_41;
        }
        if (Jg.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Jg.class, Jg.c);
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

    // native EA: 0x46ef3b66dd30  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3b66e1b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Jg.class == 0) {
            // goto LABEL_4;
        }
        if (Jg.a == 0) {
            // goto LABEL_4;
        }
        v30 = Jg.a(arg0);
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
                if (Jg.class == 0) {
                    // goto LABEL_4;
                }
                if (Jg.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Jg.b(v30);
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

    // native EA: 0x46ef3b66e590  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Jg.class == 0) {
            // goto LABEL_4;
        }
        if (Jg.a == 0) {
            // goto LABEL_4;
        }
        v150 = Jg.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Jg.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Jg.c == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Jg.c.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Jg.c[0] != 0) {
            v16 = Jg.c[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Jg.d == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Jg.d == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Jg.d.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Jg.d[0] != 0) {
                        v150 = Jg.d[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Jg.d[0] != 0) {
                            v150 = Jg.d[0].substring(v151);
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
                            if (Jg.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Jg.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Jg.b(v150);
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
                            if (Jg.d[0] != 0) {
                                v150 = Jg.d[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Jg.d[0] != 0) {
                                    v150 = Jg.d[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Jg.d[0] != 0) {
                                        v150 = Jg.d[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Jg.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Jg.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Jg.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Jg.c == 0) {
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
                                                if (Jg.c == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Jg.c[(int)v151] = v124;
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
                                                        if (Jg.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Jg.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Jg.b(v150);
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
                                            if (Jg.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Jg.d[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(79807, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 79807, v94);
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
                                                if (((int)(NativeSupport.raw(79808, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 79808, v148);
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
                                            if (Jg.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Jg.d[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Jg.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Jg.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Jg.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Jg.b(&0x1814CC24D43D0);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Jg.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Jg.class == 0) {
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
        v108 = Jg.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Jg.c[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Jg.c[0].getKey();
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

    // native EA: 0x46ef3b6705a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3b670d20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Jg.class == 0) {
            // goto LABEL_4;
        }
        if (Jg.a == 0) {
            // goto LABEL_4;
        }
        v37 = Jg.a(arg0);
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
                if (Jg.class == 0) {
                    // goto LABEL_4;
                }
                if (Jg.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Jg.b(v37);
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

    // native EA: 0x46ef3b671180  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Jg.class == 0) {
            // goto LABEL_4;
        }
        if (Jg.a == 0) {
            // goto LABEL_4;
        }
        v315 = Jg.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Jg.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Jg.c == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Jg.c.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Jg.c[0] == 0) || (v16 = Jg.c[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Jg.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Jg.c[0] != 0) {
                v315 = Jg.c[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.d == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.d == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.d.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].substring(v316);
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
        if (Jg.class == 0) {
            // goto LABEL_4;
        }
        if (Jg.b == 0) {
            // goto LABEL_4;
        }
        v315 = Jg.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.d[0].substring(v316);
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
                if (Jg.class == 0) {
                    // goto LABEL_4;
                }
                if (Jg.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Jg.b(v315);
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
        if (Jg.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Jg.a == 0) {
                // goto LABEL_4;
            }
            v315 = Jg.a(&AbstractMap.SimpleImmutableEntry.d[0]);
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
            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.d[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(79809, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 79809, v105);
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
            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.d[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = Jg.b(&0x1814CC24D43D0);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.d[0].getInterfaces();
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
                            if (Jg.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Jg.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Jg.b(v315);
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
                        if (Jg.c == 0) {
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
                        if (Jg.c == 0) {
                            // goto LABEL_289;
                        }
                        Jg.c[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(79810, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 79810, v172);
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
                        if (((int)(NativeSupport.raw(79811, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 79811, v197);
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
                        if (Jg.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Jg.c[0].getName();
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
                        if (Jg.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Jg.c[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.d[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.d[0][0];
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
                                if (((int)(NativeSupport.raw(79812, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 79812, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.d[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.d[0].toString();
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
                        if (Jg.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Jg.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Jg.b(&0x1814CC24D43D0);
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
            if (Jg.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.c == 0) {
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
        if (Class.c == 0) {
            // goto LABEL_289;
        }
        Class.c[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3b6746a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 251) {
            if ((((int)v138) != 76) && (((int)v138) != 119)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 255) || (((int)v138) == 252)) {
            // label LABEL_11:
            if (Jg.class == 0) {
                // goto LABEL_22;
            }
            if (Jg.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (Jg.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, Jg.class, Jg.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (Jg.c == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, Jg.class, Jg.c);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (Jg.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, Jg.class, Jg.a, arg4);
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
                        case 76:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 255:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 119:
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
        if (Jg.class == 0) {
            // goto LABEL_22;
        }
        if (Jg.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, Jg.class, Jg.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (Jg.c == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, Jg.class, Jg.c);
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
        if (Jg.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, Jg.class, Jg.a, arg4);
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
                                if (v138 == 245) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 121) {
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
        if (((int)(NativeSupport.raw(79813, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 79813, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(79814, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 79814, v110);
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
        if (((int)(NativeSupport.raw(79815, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 79815, v113);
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

    // native EA: 0x46ef3b6764c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Jg.a(arg0);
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

    // native EA: 0x46ef3b676b70  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Jg.class == 0) {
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
        if (Jg.class == 0) {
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
        if (((int)(NativeSupport.raw(79817, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 79817, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(79818, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 79818, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(79819, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 79819, v79);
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
            super.<init>(v86, Jg.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3b677d20  (()V)
    // lift confidence: medium
    private static void _868c226ae2a88664c4b91758c1dd970e() {
            long v13;
            long v23;
            long v28;
            long v29;
            long v33;
            long v34;
            long v36;
            long v41;
            long v42;
            long v48;
            long v50;
            long v57;
            long v62;
            long v70;
            long v72;
            long v78;
            long v79;
            long v81;
            long v83;
            long v85;
            long v92;
            long v100;
            long v109;
            long v111;
            long v115;
            long v120;
            long v121;
            long v124;
            long v125;

        v121 = Object.lookup();
        if (v121 != 0) {
            v121 = v121.lookupClass();
            v121 = odd.vp(v121);
            Jg.a = v121;
            v13 = Jg.a ^ 0x6EF4E3617455;
            v121 = (int)(((Jg.a ^ 0x6EF4E3617455) >> 32) >>> 32);
            v121 = 12;
            v121 = new Object[(int)v121];
            if (v121 != 0) {
                Jg.c = v121;
                v121 = 12;
                v121 = new String[(int)v121];
                if (v121 != 0) {
                    Jg.d = v121;
                    Jg.a();
                    if (((int)(NativeSupport.raw(79816, v120))) == 0) {
                        v48 = Object.lookup();
                        return;
                        v50 = new Class[3];
                        v50[0] = MethodHandles.Lookup.class;
                        v50[1] = String.class;
                        v50[2] = MethodType.class;
                        v57 = MethodType.methodType();
                        v125 = v48.findStatic();
                        return;
                        v62 = new Class[2];
                        v62[0] = Long.TYPE;
                        v62[1] = Long.TYPE;
                        v70 = MethodType.methodType();
                        v72 = new Object[3];
                        v72[0] = v48;
                        v72[1] = "\u00f5";
                        v72[2] = v70;
                        v120 = InternalUtil.invokeMethodHandle();
                        v120 = InternalUtil.spreadOf();
                        v78 = NewGlobalRef(v120);
                        v120 = sub_46EF4360ED20(env, 79816, v78);
                    }
                    v23 = new Object[2];
                    v28 = Long.valueOf();
                    v23[0] = v28;
                    v29 = Long.valueOf();
                    v23[1] = v29;
                    v33 = InternalUtil.invokeSpread();
                    if (((int)(NativeSupport.raw(79820, v124))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        v79 = NativeSupport.newString(&0x450045004C004C);
                        v124 = v79.intern();
                        v81 = NewGlobalRef(v124);
                        v34 = sub_46EF4360ED20(env, 79820, v81);
                    }
                    if (((int)(NativeSupport.raw(79821, v120))) == 0) {
                        v83 = Object.lookup();
                        return;
                        v85 = new Class[3];
                        v85[0] = MethodHandles.Lookup.class;
                        v85[1] = String.class;
                        v85[2] = MethodType.class;
                        v92 = MethodType.methodType();
                        return;
                        v83.findStatic();
                        v100 = new Class[3];
                        v100[0] = Object.class;
                        v100[1] = Long.TYPE;
                        v100[2] = Long.TYPE;
                        v109 = MethodType.methodType();
                        v111 = new Object[3];
                        v111[0] = v83;
                        v111[1] = "\u00f5";
                        v111[2] = v109;
                        v120 = InternalUtil.invokeMethodHandle();
                        v120 = InternalUtil.spreadOf();
                        v115 = NewGlobalRef(v120);
                        v120 = sub_46EF4360ED20(env, 79821, v115);
                    }
                    v36 = new Object[3];
                    v36[0] = v34;
                    v41 = Long.valueOf();
                    v36[1] = v41;
                    v42 = Long.valueOf();
                    v36[2] = v42;
                    InternalUtil.invokeSpread();
                }
            }
        }
    }

}
