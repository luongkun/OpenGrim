package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/h_  (readable: SpearDoubleTap)
// module: Spear Double Tap
public class h_ extends xC {

    private AQ n; // La/AQ;
    private bZ f; // La/bZ;
    private ri X; // La/ri;
    private ri J; // La/ri;
    private bc V; // La/bc;
    private AC S; // La/AC;
    private boolean o; // Z
    private CEs z; // La/CEs;
    private zD N; // La/zD;
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] g; // [Ljava/lang/Object;
    private static String[] h; // [Ljava/lang/String;

    public h_() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3b146b30  (()V)
    // lift confidence: low
    public void W() {
            long v8;
            long v16;
            long v21;

        v8 = h_.a ^ 0x3EAA62AB507;
        if (self == 0) {
            // goto LABEL_24;
        }
        super.W();
        return;
        v16 = Long.valueOf(v8);
        v8[0] = /*value unresolved*/ null;
        v21 = Boolean.valueOf(1);
        if (1 == 0) {
            // label LABEL_24:
            return;
        }
        1[0] = /*value unresolved*/ null;
        self.I(1);
        return;
        // goto LABEL_24;
    }

    // native EA: 0x46ef3b147130  ((La/Yr;)V)
    // lift confidence: low
    public void c(Yr arg0) {
            long v8;
            long v13;
            long v18;

        v8 = h_.a ^ 0x3EAA62AB507;
        v13 = Long.valueOf(v8);
        v8[0] = /*value unresolved*/ null;
        v18 = Boolean.valueOf(1);
        if (1 == 0) {
            // label LABEL_20:
            return;
        }
        1[0] = /*value unresolved*/ null;
        self.I(1);
        return;
        // goto LABEL_20;
    }

    // native EA: 0x46ef3b147510  ((La/Yo;)V)
    // lift confidence: low
    public void F(Yo arg0) {
        // assembly fallback; JNI calls observed: GetStaticLongField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, GetBooleanField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, IsInstanceOf
        return 0;
    }

    // native EA: 0x46ef3b159bf0  ((La/Y5;)V)
    // lift confidence: low
    public void Y(Y5 arg0) {
        // assembly fallback; JNI calls observed: GetStaticLongField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, GetBooleanField, ExceptionCheck, ExceptionCheck, GetObjectField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck
        return;
    }

    // native EA: 0x46ef3b173a90  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void d(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v30;
            long v35;
            long v36;
            long v40;
            long v42;
            long v47;
            long v48;
            long v53;
            long v55;
            long v62;
            long v69;
            long v77;
            long v79;
            long v85;
            long v87;
            long v89;
            long v95;
            long v106;
            long v109;
            long v111;
            long v115;
            long v116;
            long v118;
            long v121;
            long v124;
            long v125;
            long v131;
            long v132;
            long v136;
            long v138;
            long v139;
            byte v140;
            long v144;
            long v149;
            long v150;
            long v151;
            long v153;
            long v155;
            long v157;
            long v164;
            long v169;
            long v178;
            long v180;
            long v186;
            long v190;
            long v193;
            long v197;
            long v199;
            long v204;
            long v205;
            long v210;
            long v212;
            long v215;
            long v217;
            long v223;
            long v225;
            long v227;
            long v232;
            long v233;
            long v237;
            long v240;
            long v242;
            long v249;
            long v254;
            long v263;
            long v265;
            long v274;
            long v277;
            long v280;
            long v286;
            long v287;
            Object[] v288 = new Object[4];
            long v290;
            long v291;

        if (arg0 == 0) {
            // goto LABEL_47;
        }
        if (arg0.length <= 0) {
            // goto LABEL_47;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_47:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_221;
        }
        v11 = arg0[0].longValue();
        v15 = h_.a ^ v11;
        if (((int)(NativeSupport.raw(41116, v286))) == 0) {
            v53 = Object.lookup();
            return;
            v55 = new Class[3];
            v55[0] = MethodHandles.Lookup.class;
            v55[1] = String.class;
            v55[2] = MethodType.class;
            v62 = MethodType.methodType();
            v53.findStatic();
            v69 = new Class[2];
            v69[0] = Long.TYPE;
            v69[1] = Long.TYPE;
            v77 = MethodType.methodType();
            v79 = new Object[3];
            v79[0] = v53;
            v79[1] = "\u00fa";
            v79[2] = v77;
            v286 = InternalUtil.invokeMethodHandle();
            v286 = InternalUtil.spreadOf();
            v85 = NewGlobalRef(v286);
            v286 = sub_46EF4360ED20(a1, 41116, v85);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v287 = v27.intValue();
        if (((int)(NativeSupport.raw(41119, v286))) == 0) {
            v87 = Object.lookup();
            return;
            v89 = new Class[3];
            v89[0] = MethodHandles.Lookup.class;
            v89[1] = String.class;
            v89[2] = MethodType.class;
            v95 = MethodType.methodType();
            return;
            v290 = v87.findStatic();
            return;
            v291 = new Class[2];
            v106 = GetStaticObjectField(Long.class);
            v291[0] = v106;
            v291[1] = Long.TYPE;
            v109 = MethodType.methodType();
            v111 = new Object[3];
            v111[0] = v87;
            v111[1] = "\u00fa";
            v111[2] = v109;
            v286 = InternalUtil.invokeMethodHandle();
            v286 = InternalUtil.spreadOf();
            v115 = NewGlobalRef(v286);
            v286 = sub_46EF4360ED20(a1, 41119, v115);
        }
        v30 = new Object[2];
        v35 = Long.valueOf();
        v30[0] = v35;
        v36 = Long.valueOf();
        v30[1] = v36;
        v40 = InternalUtil.invokeSpread();
        if (v40 == 0) {
            // label LABEL_221:
            return;
        }
        v42 = v40.y(self);
        v287 = v40.y(self);
        if (v287 != 0) {
            if (IR.class == 0) {
                v116 = NativeSupport.exceptionOccurred();
                v118 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_254;
                }
                if ((NativeSupport.raw(a1, v116, Pl.class)) != 0) {
                    // goto LABEL_109;
                }
                if ((v116 instanceof Pl) != 0) {
                    // label LABEL_208:
                    // label LABEL_209:
                    if (((int)(NativeSupport.raw(41124, v286))) != 0) {
                        // goto LABEL_210;
                    }
                    v240 = Object.lookup();
                    return;
                    v242 = new Class[3];
                    v242[0] = MethodHandles.Lookup.class;
                    v242[1] = String.class;
                    v242[2] = MethodType.class;
                    v249 = MethodType.methodType();
                    return;
                    v240.findStatic();
                    return;
                    v254 = new Class[3];
                    v254[0] = Object.class;
                    v254[1] = Long.TYPE;
                    v254[2] = Long.TYPE;
                    v263 = MethodType.methodType();
                    v265 = new Object[3];
                    v265[0] = v240;
                    v265[1] = "\u00fa";
                    v265[2] = v263;
                    v286 = InternalUtil.invokeMethodHandle();
                    v286 = InternalUtil.spreadOf();
                    v186 = NewGlobalRef(v286);
                    // label LABEL_252:
                    v286 = sub_46EF4360ED20(a1, 41124, v186);
                    // goto LABEL_210;
                }
                // label LABEL_254:
                Throw(v116);
                return;
            }
            if (IR.class == 0) {
                // goto LABEL_43;
            }
            v47 = env;
            if (IR.h == 0) {
                v48 = NativeSupport.raw(a1);
                // goto LABEL_107;
            }
            if (NativeSupport.hasException()) {
                // label LABEL_43:
                v48 = NativeSupport.exceptionOccurred();
                // label LABEL_107:
                v121 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_124;
                }
                if ((NativeSupport.raw(a1, v48, Pl.class)) == 0) {
                    v140 = v48 instanceof Pl;
                    // label LABEL_207:
                    if (v140 != 0) {
                        // goto LABEL_208;
                    }
                    // goto LABEL_254;
                }
                // label LABEL_109:
                if (((int)(NativeSupport.raw(41122, v286))) != 0) {
                    // goto LABEL_110;
                }
                // label LABEL_128:
                v139 = NativeSupport.exceptionOccurred();
                // label LABEL_205:
                v225 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_254;
                }
                v140 = NativeSupport.raw(a1, v139, Pl.class);
                // goto LABEL_207;
                v124 = env;
                if (Class.class == 0) {
                    // goto LABEL_204;
                }
                v190 = NativeSupport.raw(a1, 3, Class.class, 0);
                v124 = env;
                // label LABEL_204:
                v139 = NativeSupport.raw(a1);
                // goto LABEL_205;
                NativeSupport.raw(a1, v190, 2, v193);
                if (methodType == 0) {
                    // goto LABEL_128;
                }
                v197 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_128;
                }
                // goto LABEL_128;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_128;
                }
                v199 = env;
                if (self.findStatic == 0) {
                    v139 = NativeSupport.raw(a1);
                    // goto LABEL_205;
                }
                v280 = NativeSupport.raw(a1, aBxes);
                v138.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_128;
                }
                v204 = env;
                v205 = NativeSupport.raw(a1, 3, Class.class, 0, v280, v197, MethodHandles.Lookup.class);
                v204 = env;
                NativeSupport.raw(a1, v205, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_203;
                }
                v210 = env;
                if (Long.TYPE == 0) {
                    v223 = NativeSupport.raw(a1);
                    // goto LABEL_268;
                }
                v212 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v205[1] = v212;
                v205[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_203;
                }
                v215 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_203;
                }
                v204 = env;
                v217 = NativeSupport.raw(a1, 3, Object.class, 0, v205);
                v217[0] = v138;
                v217[1] = "\u00fa";
                v217[2] = v215;
                v286 = InternalUtil.invokeMethodHandle();
                v286 = InternalUtil.spreadOf();
                v277 = NewGlobalRef(v286);
                v286 = sub_46EF4360ED20(a1, 41122, v277);
                // label LABEL_110:
                v124 = env;
                v125 = NativeSupport.raw(a1, 3, Object.class, 0);
                v125[0] = v48;
                v131 = Long.valueOf();
                v125[1] = v131;
                v132 = Long.valueOf();
                v125[2] = v132;
                v136 = InternalUtil.invokeSpread();
                if (v136 != 0) {
                    Throw();
                } else {
                    v274 = env;
                    if (NullPointerException.class == 0) {
                        v139 = NativeSupport.raw(a1);
                        // goto LABEL_205;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_128;
                // goto LABEL_204;
                // label LABEL_203:
                v223 = NativeSupport.exceptionOccurred();
                // label LABEL_268:
                if ((v223 instanceof Pl) == 0) {
                    Throw(v223);
                    return;
                }
                // goto LABEL_209;
                v223 = NativeSupport.raw(a1);
                // goto LABEL_268;
                v116 = NativeSupport.exceptionOccurred();
                // label LABEL_124:
                // goto LABEL_254;
            }
            if (v223 == 0xE82F4FC19D6E3F84) {
                // goto LABEL_138;
            }
        }
        if (IR.class == 0) {
            // goto LABEL_145;
        }
        if (IR.class == 0) {
            // goto LABEL_145;
        }
        v144 = env;
        if (IR.U == 0) {
            // goto LABEL_263;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_145:
            v151 = NativeSupport.exceptionOccurred();
            // goto LABEL_146;
        }
        if (v42 != NativeSupport.raw(a1, IR.class, IR.U)) {
            return;
        }
        // label LABEL_138:
        if (Object.class == 0) {
            // goto LABEL_145;
        }
        // goto LABEL_145;
        if (Long.class == 0) {
            // goto LABEL_145;
        }
        if (Long.class == 0) {
            // goto LABEL_145;
        }
        v149 = env;
        if (Long.valueOf == 0) {
            v151 = NativeSupport.raw(a1);
            // goto LABEL_146;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_145;
        }
        v150 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] v15 ^ 0x692A535A864A[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_145;
        }
        if (h_.class == 0) {
            // goto LABEL_145;
        }
        if (self.S == 0) {
            // goto LABEL_145;
        }
        self.S(v15 ^ 0x692A535A864A);
        return;
        // goto LABEL_145;
        v144 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_145;
        // label LABEL_263:
        v151 = NativeSupport.raw(a1);
        // label LABEL_146:
        v153 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_254;
        }
        if ((NativeSupport.raw(a1, v151, Pl.class)) == 0) {
            // goto LABEL_254;
        }
        if (((int)(NativeSupport.raw(41125, v286))) == 0) {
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
            v180[1] = "\u00fa";
            v180[2] = v178;
            v286 = InternalUtil.invokeMethodHandle();
            v286 = InternalUtil.spreadOf();
            v186 = NewGlobalRef(v286);
            // goto LABEL_252;
        }
        // label LABEL_210:
        v227 = new Object[3];
        v227[0] = v151;
        v232 = Long.valueOf();
        v227[1] = v232;
        v233 = Long.valueOf();
        v227[2] = v233;
        v237 = InternalUtil.invokeSpread();
        if (v237 != 0) {
            Throw();
            return;
        }
        // goto LABEL_221;
    }

    // native EA: 0x46ef3b176db0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean B(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v36;
            long v38;
            long v45;
            long v53;
            long v59;
            long v62;
            long v64;
            long v70;
            long v72;
            long v73;
            long v76;
            long v79;
            long v80;
            long v86;
            long v87;
            long v91;
            long v93;
            long v94;
            long v97;
            long v99;
            long v101;
            long v108;
            long v113;
            long v122;
            long v124;
            long v130;
            long v134;
            long v135;
            long v137;
            long v143;
            long v144;
            long v148;
            long v150;
            long v156;
            long v157;
            long v161;
            long v165;
            long v166;
            long v173;
            long v180;
            long v182;
            long v187;
            long v188;
            long v193;
            long v195;
            long v198;
            long v199;
            long v201;
            long v203;
            long v210;
            long v215;
            long v221;
            long v224;
            long v226;
            long v232;
            long v235;
            long v237;
            long v244;
            long v252;
            long v256;
            long v258;
            long v264;
            long v267;
            long v272;
            long v273;
            long v277;
            long v278;
            long v282;
            long v284;
            long v291;
            long v296;
            long v305;
            long v307;
            long v314;
            long v320;
            long v326;
            long v328;
            long v329;
            long v333;
            long v334;
            long v335;
            long v336;
            long v338;
            long v339;
            long v342;
            long v343;

        v336 = 0;
        if (arg0 == 0) {
            // goto LABEL_263;
        }
        if (arg0.length <= 0) {
            // goto LABEL_264;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_264;
        }
        if (arg0[0] == 0) {
            // label LABEL_263:
            // label LABEL_264:
            return false;
        }
        v335 = arg0[0].longValue();
        v15 = h_.a ^ v335;
        if (((int)(NativeSupport.raw(41134, v333))) == 0) {
            v36 = Object.lookup();
            return false;
            v38 = new Class[3];
            v38[0] = MethodHandles.Lookup.class;
            v38[1] = String.class;
            v38[2] = MethodType.class;
            v45 = MethodType.methodType();
            v36.findStatic();
            v53 = new Class[2];
            v59 = GetStaticObjectField(Long.class);
            v53[0] = v59;
            v53[1] = Long.TYPE;
            v62 = MethodType.methodType();
            v64 = new Object[3];
            v64[0] = v36;
            v64[1] = "\u00fa";
            v64[2] = v62;
            v333 = InternalUtil.invokeMethodHandle();
            v333 = InternalUtil.spreadOf();
            v70 = NewGlobalRef(v333);
            v333 = sub_46EF4360ED20(a1, 41134, v70);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v334 = v27.intValue();
        v335 = v334;
        if (v334 == 0) {
            // label LABEL_31:
            // goto LABEL_32;
            v93 = env;
            if (NullPointerException.class == 0) {
                v94 = NativeSupport.raw(a1);
                // label LABEL_89:
                v97 = env;
                if ((NativeSupport.raw(a1, v94, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(41144, v333))) == 0) {
                        v99 = Object.lookup();
                        return false;
                        v101 = new Class[3];
                        v101[0] = MethodHandles.Lookup.class;
                        v101[1] = String.class;
                        v101[2] = MethodType.class;
                        v108 = MethodType.methodType();
                        return false;
                        v99.findStatic();
                        return false;
                        v113 = new Class[3];
                        v113[0] = Object.class;
                        v113[1] = Long.TYPE;
                        v113[2] = Long.TYPE;
                        v122 = MethodType.methodType();
                        v124 = new Object[3];
                        v124[0] = v99;
                        v124[1] = "\u00fa";
                        v124[2] = v122;
                        v333 = InternalUtil.invokeMethodHandle();
                        v333 = InternalUtil.spreadOf();
                        v130 = NewGlobalRef(v333);
                        // goto LABEL_298;
                    }
                    // label LABEL_252:
                    v267 = new Object[3];
                    v267[0] = v94;
                    v272 = Long.valueOf();
                    v267[1] = v272;
                    v273 = Long.valueOf();
                    v267[2] = v273;
                    v277 = InternalUtil.invokeSpread();
                    if (v277 != 0) {
                        v278 = env;
                        // label LABEL_269:
                        NativeSupport.raw(a1);
                        return false;
                    }
                    // goto LABEL_263;
                }
                // label LABEL_268:
                v278 = env;
                // goto LABEL_269;
                // label LABEL_267:
                NativeSupport.raw(a1);
                // goto LABEL_268;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_32:
            return false;
            v94 = NativeSupport.exceptionOccurred();
            // goto LABEL_89;
        }
        // goto LABEL_26;
        v72 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // label LABEL_67:
            v73 = NativeSupport.exceptionOccurred();
            // goto LABEL_68;
        }
        // label LABEL_26:
        if (v277.N.N != 0) {
            // label LABEL_30:
            // goto LABEL_31;
        }
        if (((int)(NativeSupport.raw(41141, v333))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_125;
            }
            if (lookup == 0) {
                // goto LABEL_125;
            }
            v201 = Object.lookup();
            // goto LABEL_125;
            v79 = env;
            if (Class.class == 0) {
                // goto LABEL_247;
            }
            v203 = NativeSupport.raw(a1, 3, Class.class, 0);
            v79 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_247;
            }
            NativeSupport.raw(a1, v203, 0, MethodHandles.Lookup.class);
            v79 = env;
            if (String.class == 0) {
                // goto LABEL_247;
            }
            NativeSupport.raw(a1, v203, 1, String.class);
            v79 = env;
            if (MethodType.class == 0) {
                // goto LABEL_247;
            }
            NativeSupport.raw(a1, v203, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_125;
            }
            v210 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            // goto LABEL_125;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_125;
            }
            v182 = env;
            if (self.findStatic == 0) {
                // goto LABEL_299;
            }
            v328 = NativeSupport.raw(a1, aBxes);
            v343 = v201.findStatic();
            // goto LABEL_125;
            v79 = env;
            if (Class.class == 0) {
                // goto LABEL_247;
            }
            v215 = NativeSupport.raw(a1, 2, Class.class, 0, v328, v210, MethodHandles.Lookup.class, v333);
            if (Long.class == 0) {
                // goto LABEL_125;
            }
            v165 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_300;
            }
            v221 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v215[0] = v221;
            v215[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_125;
            }
            v224 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            v79 = env;
            if (Object.class == 0) {
                // goto LABEL_247;
            }
            v226 = NativeSupport.raw(a1, 3, Object.class, 0, v215);
            v226[0] = v201;
            v226[1] = "\u00fa";
            v226[2] = v224;
            if (InternalUtil.class == 0) {
                // goto LABEL_125;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_125;
            }
            v333 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_125;
            }
            v333 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            v232 = NewGlobalRef(v333);
            v333 = sub_46EF4360ED20(a1, 41141, v232);
        }
        v79 = env;
        if (Object.class == 0) {
            // goto LABEL_247;
        }
        v137 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_125;
        }
        if (Long.class == 0) {
            // goto LABEL_125;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_125;
        }
        v143 = Long.valueOf();
        v137[0] = v143;
        if (NativeSupport.hasException()) {
            // goto LABEL_125;
        }
        v144 = Long.valueOf();
        v137[1] = v144;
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
        v148 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_125;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_125;
        }
        if (((int)(NativeSupport.raw(41142, v333))) != 0) {
            // label LABEL_141:
            v79 = env;
            v150 = NativeSupport.raw(a1, 2, Object.class, 0, v137);
            if (Long.class == 0) {
                // goto LABEL_125;
            }
            if (Long.class == 0) {
                // goto LABEL_125;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_125;
            }
            v156 = Long.valueOf();
            v150[0] = v156;
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            v157 = Long.valueOf();
            v150[1] = v157;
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
            v161 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            if (CEb.class == 0) {
                // goto LABEL_125;
            }
            if (CEb.class == 0) {
                // goto LABEL_125;
            }
            v165 = env;
            if (CEb.W == 0) {
                // goto LABEL_300;
            }
            v338 = NativeSupport.raw(a1, CEb.class, CEb.W);
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            v339 = 1;
            v166 = new CEb[1];
            if (v166 == 0) {
                // goto LABEL_125;
            }
            v165 = env;
            if (CEb.y == 0) {
                // goto LABEL_300;
            }
            v342 = NativeSupport.raw(a1, CEb.class, CEb.y);
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            v166[0] = v342;
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            if (dh.class == 0) {
                // goto LABEL_125;
            }
            if (self.M == 0) {
                // goto LABEL_125;
            }
            if (v148 != 0) {
                v335 = v148.M(self);
                if (NativeSupport.hasException()) {
                    // goto LABEL_125;
                }
                // label LABEL_167:
                self.N = v335;
                // goto LABEL_30;
                // goto LABEL_125;
                v165 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_167;
                // label LABEL_125:
                v135 = NativeSupport.exceptionOccurred();
                // label LABEL_248:
                v97 = env;
                if (Pl.class == 0) {
                    // goto LABEL_267;
                }
                if ((NativeSupport.raw(a1, v135, Pl.class)) == 0) {
                    // goto LABEL_268;
                }
                // goto LABEL_250;
                // label LABEL_300:
                v135 = NativeSupport.raw(a1);
                // goto LABEL_248;
            }
            // label LABEL_217:
            v165 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_125;
            // goto LABEL_300;
            // goto LABEL_247;
        }
        if (Object.class == 0) {
            // goto LABEL_125;
        }
        if (lookup == 0) {
            // goto LABEL_125;
        }
        v235 = Object.lookup();
        // goto LABEL_125;
        v79 = env;
        if (Class.class == 0) {
            // goto LABEL_247;
        }
        v237 = NativeSupport.raw(a1, 3, Class.class, 0);
        v79 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_247;
        }
        NativeSupport.raw(a1, v237, 0, MethodHandles.Lookup.class);
        v79 = env;
        if (String.class == 0) {
            // goto LABEL_247;
        }
        NativeSupport.raw(a1, v237, 1, String.class);
        v79 = env;
        if (MethodType.class == 0) {
            // goto LABEL_247;
        }
        NativeSupport.raw(a1, v237, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_125;
        }
        v244 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_125;
        }
        // goto LABEL_125;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_125;
        }
        v182 = env;
        v329 = NativeSupport.raw(a1, aBxes);
        v235.findStatic();
        // goto LABEL_125;
        v79 = env;
        if (Class.class == 0) {
            // goto LABEL_247;
        }
        v343 = NativeSupport.raw(a1, 2, Class.class, 0, v329, v244, MethodHandles.Lookup.class);
        if (Long.class == 0) {
            // goto LABEL_125;
        }
        v165 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_300;
        }
        v252 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v343[0] = v252;
        v343[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_125;
        }
        v256 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_125;
        }
        v79 = env;
        if (Object.class == 0) {
            // goto LABEL_247;
        }
        v258 = NativeSupport.raw(a1, 3, Object.class, 0, v343);
        v258[0] = v235;
        v258[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
        v258[2] = v256;
        if (InternalUtil.class == 0) {
            // goto LABEL_125;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_125;
        }
        v333 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_125;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_125;
        }
        v333 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_125;
        }
        v264 = NewGlobalRef(v333);
        v333 = sub_46EF4360ED20(a1, 41142, v264);
        // goto LABEL_141;
        // label LABEL_299:
        v135 = NativeSupport.raw(a1);
        // goto LABEL_248;
        // goto LABEL_67;
        v73 = NativeSupport.raw(a1);
        // label LABEL_68:
        v76 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_85;
        }
        if ((NativeSupport.raw(a1, v73, Pl.class)) != 0) {
            if (((int)(NativeSupport.raw(41135, v333))) != 0) {
                // goto LABEL_71;
            }
            if (Object.class == 0) {
                // goto LABEL_125;
            }
            if (lookup == 0) {
                // goto LABEL_125;
            }
            v134 = Object.lookup();
            // goto LABEL_125;
            v79 = env;
            if (Class.class == 0) {
                // goto LABEL_247;
            }
            v173 = NativeSupport.raw(a1, 3, Class.class, 0);
            v79 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_247;
            }
            NativeSupport.raw(a1, v173, 0, MethodHandles.Lookup.class);
            v79 = env;
            if (String.class == 0) {
                // goto LABEL_247;
            }
            NativeSupport.raw(a1, v173, 1, String.class);
            v79 = env;
            if (MethodType.class == 0) {
                // goto LABEL_247;
            }
            NativeSupport.raw(a1, v173, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_125;
            }
            v180 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            // goto LABEL_125;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_125;
            }
            v182 = env;
            if (self.findStatic == 0) {
                // goto LABEL_299;
            }
            v326 = NativeSupport.raw(a1, aBxes);
            v134.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            v187 = env;
            v188 = NativeSupport.raw(a1, 3, Class.class, 0, v326, v180, MethodHandles.Lookup.class, v333);
            v187 = env;
            NativeSupport.raw(a1, v188, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_189;
            }
            v193 = env;
            if (Long.TYPE == 0) {
                v199 = NativeSupport.raw(a1);
                // goto LABEL_310;
            }
            v195 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v188[1] = v195;
            v188[2] = Long.TYPE;
            // label LABEL_189:
            // label LABEL_310:
            if ((v199 instanceof Pl) == 0) {
                v278 = env;
                // goto LABEL_269;
            }
            // goto LABEL_251;
            v187 = env;
            v314 = NativeSupport.raw(a1, 3, Object.class, 0, v188);
            v314[0] = v134;
            v314[1] = "\u00fa";
            v314[2] = v198;
            v333 = InternalUtil.invokeMethodHandle();
            v333 = InternalUtil.spreadOf();
            v320 = NewGlobalRef(v333);
            v333 = sub_46EF4360ED20(a1, 41135, v320);
            // label LABEL_71:
            v79 = env;
            v80 = NativeSupport.raw(a1, 3, Object.class, 0);
            v80[0] = v199;
            if (Long.class == 0) {
                // goto LABEL_125;
            }
            if (Long.class == 0) {
                // goto LABEL_125;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_125;
            }
            v86 = Long.valueOf();
            v80[1] = v86;
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            v87 = Long.valueOf();
            v80[2] = v87;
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
            v91 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            if (v91 != 0) {
                Throw();
                // goto LABEL_125;
            }
            // goto LABEL_217;
            // label LABEL_247:
            v135 = NativeSupport.raw(a1);
            // goto LABEL_248;
            // goto LABEL_189;
            v199 = NativeSupport.raw(a1);
            // goto LABEL_310;
            NativeSupport.exceptionOccurred();
            // label LABEL_85:
            // goto LABEL_268;
        }
        if ((v73 instanceof Pl) == 0) {
            // goto LABEL_268;
        }
        // label LABEL_250:
        // label LABEL_251:
        if (((int)(NativeSupport.raw(41143, v333))) != 0) {
            // goto LABEL_252;
        }
        v282 = Object.lookup();
        v284 = new Class[3];
        v284[0] = MethodHandles.Lookup.class;
        v284[1] = String.class;
        v284[2] = MethodType.class;
        v291 = MethodType.methodType();
        v282.findStatic();
        v296 = new Class[3];
        v296[0] = Object.class;
        v296[1] = Long.TYPE;
        v296[2] = Long.TYPE;
        v305 = MethodType.methodType();
        v307 = new Object[3];
        v307[0] = v282;
        v307[1] = "\u00fa";
        v307[2] = v305;
        v333 = InternalUtil.invokeMethodHandle();
        v333 = InternalUtil.spreadOf();
        v130 = NewGlobalRef(v333);
        // label LABEL_298:
        v333 = sub_46EF4360ED20(a1, 41143, v130);
        // goto LABEL_252;
    }

    // native EA: 0x46ef3b17a900  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void l(Object[] arg0) {
            byte v8;
            byte v19;
            long v26;
            long v31;
            long v32;
            long v36;
            int v38;
            long v42;
            long v45;
            long v50;
            long v57;
            long v63;
            long v66;
            long v68;
            long v74;
            long v76;
            long v77;
            long v79;
            long v80;
            long v84;
            long v87;
            long v90;
            long v91;
            long v97;
            long v98;
            long v102;
            long v104;
            long v105;
            long v106;
            byte v110;
            long v112;
            long v114;
            long v121;
            long v123;
            long v128;
            long v129;
            long v134;
            long v136;
            long v140;
            long v141;
            long v145;
            long v147;
            long v153;
            long v154;
            long v158;
            long v161;
            long v163;
            long v170;
            long v175;
            long v178;
            long v186;
            long v188;
            long v194;
            long v196;
            long v202;
            long v205;
            long v211;
            long v212;

        if (arg0 != 0) {
            if (arg0.length <= 0) {
            } else {
                v8 = arg0[0] instanceof Long;
                if (v8 != 0) {
                    if (arg0[0] == 0) {
                        // goto LABEL_156;
                    }
                    arg0[0].longValue();
                    if (arg0.length <= 1) {
                        // goto LABEL_157;
                    }
                    v19 = arg0[1] instanceof Integer;
                    if (v19 == 0) {
                        // goto LABEL_157;
                    }
                    if (arg0[1] == 0) {
                        // label LABEL_156:
                        // label LABEL_157:
                        return;
                    }
                    arg0[1].intValue();
                    if (((int)(NativeSupport.raw(41151, v212))) == 0) {
                        v211 = Object.lookup();
                        return;
                        v42 = new Class[3];
                        v45 = env;
                        NativeSupport.raw(a1, v42, 0, MethodHandles.Lookup.class);
                        v42[1] = String.class;
                        v42[2] = MethodType.class;
                        v50 = MethodType.methodType();
                        v211.findStatic();
                        v57 = new Class[2];
                        v63 = GetStaticObjectField(Long.class);
                        v57[0] = v63;
                        v57[1] = Long.TYPE;
                        v66 = MethodType.methodType();
                        v68 = new Object[3];
                        v68[0] = v211;
                        v68[1] = "\u00fa";
                        v68[2] = v66;
                        v212 = InternalUtil.invokeMethodHandle();
                        v212 = InternalUtil.spreadOf();
                        v74 = NewGlobalRef(v212);
                        v212 = sub_46EF4360ED20(a1, 41151, v74);
                    }
                    v26 = new Object[2];
                    v31 = Long.valueOf();
                    v26[0] = v31;
                    v32 = Long.valueOf();
                    v26[1] = v32;
                    v36 = InternalUtil.invokeSpread();
                    v38 = v36.intValue();
                    if (v38 != 0) {
                        // goto LABEL_38;
                    }
                    // goto LABEL_71;
                    v76 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_90;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_71:
                    v76 = env;
                    v77 = NativeSupport.raw(a1, self, self.N);
                    if (v77 == 0) {
                        return;
                    }
                    // goto LABEL_204;
                    v79 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_140;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_204:
                    v79 = env;
                    if (self.N == 0) {
                        // goto LABEL_140;
                    }
                    v80 = NativeSupport.raw(a1, self, self.N);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_111;
                    }
                    if (zD.class == 0) {
                        // goto LABEL_111;
                    }
                    if (self.G == 0) {
                        // goto LABEL_111;
                    }
                    if (v80 != 0) {
                        v80.G();
                        // label LABEL_38:
                        self.N = 0;
                        return;
                        // goto LABEL_111;
                    }
                    // label LABEL_138:
                    v79 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_111;
                    // label LABEL_140:
                    v105 = NativeSupport.raw(a1);
                    // goto LABEL_141;
                    // goto LABEL_111;
                    // goto LABEL_89;
                    // label LABEL_90:
                    v84 = NativeSupport.raw(a1);
                    // label LABEL_91:
                    v87 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_161;
                    }
                    if ((NativeSupport.raw(a1, v84, Pl.class)) == 0) {
                        v106 = env;
                        // label LABEL_107:
                        v110 = NativeSupport.raw(a1, v84, Pl.class);
                        // label LABEL_143:
                        if (v110 != 0) {
                            if (((int)(NativeSupport.raw(41169, v212))) == 0) {
                                v161 = Object.lookup();
                                return;
                                v163 = new Class[3];
                                v163[0] = MethodHandles.Lookup.class;
                                v163[1] = String.class;
                                v163[2] = MethodType.class;
                                v170 = MethodType.methodType();
                                return;
                                v161.findStatic();
                                return;
                                v175 = new Class[3];
                                v178 = env;
                                NativeSupport.raw(a1, v175, 0, Object.class);
                                v175[1] = Long.TYPE;
                                v175[2] = Long.TYPE;
                                v186 = MethodType.methodType();
                                v188 = new Object[3];
                                v188[0] = v161;
                                v188[1] = "\u00fa";
                                v188[2] = v186;
                                v212 = InternalUtil.invokeMethodHandle();
                                v212 = InternalUtil.spreadOf();
                                v194 = NewGlobalRef(v212);
                                v212 = sub_46EF4360ED20(a1, 41169, v194);
                            }
                            v147 = new Object[3];
                            v147[0] = v84;
                            v153 = Long.valueOf();
                            v147[1] = v153;
                            v154 = Long.valueOf();
                            v147[2] = v154;
                            v158 = InternalUtil.invokeSpread();
                            if (v158 != 0) {
                                // label LABEL_155:
                                Throw(v158);
                                return;
                            }
                            // goto LABEL_156;
                        }
                        // label LABEL_161:
                        Throw(v84);
                        return;
                    }
                    if (((int)(NativeSupport.raw(41152, v212))) != 0) {
                        // goto LABEL_94;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_111;
                    }
                    if (lookup == 0) {
                        // goto LABEL_111;
                    }
                    v112 = Object.lookup();
                    // goto LABEL_111;
                    v90 = env;
                    if (Class.class == 0) {
                        // goto LABEL_131;
                    }
                    v114 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v90 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_131;
                    }
                    NativeSupport.raw(a1, v114, 0, MethodHandles.Lookup.class);
                    v90 = env;
                    if (String.class == 0) {
                        // goto LABEL_131;
                    }
                    NativeSupport.raw(a1, v114, 1, String.class);
                    v90 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_131;
                    }
                    NativeSupport.raw(a1, v114, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_111;
                    }
                    v121 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_111;
                    }
                    // goto LABEL_111;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_111;
                    }
                    v123 = env;
                    if (self.findStatic == 0) {
                        v105 = NativeSupport.raw(a1);
                        // goto LABEL_141;
                    }
                    v205 = NativeSupport.raw(a1, aBxes);
                    v112.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_111;
                    }
                    if (Pl.class == 0) {
                        v158 = NativeSupport.exceptionOccurred();
                        // goto LABEL_155;
                    }
                    v128 = env;
                    v129 = NativeSupport.raw(a1, 3, Class.class, 0, v205, v121, MethodHandles.Lookup.class);
                    v128 = env;
                    NativeSupport.raw(a1, v129, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_130;
                    }
                    v134 = env;
                    if (Long.TYPE == 0) {
                        v141 = NativeSupport.raw(a1);
                        // goto LABEL_201;
                    }
                    v136 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v129[1] = v136;
                    v129[2] = Long.TYPE;
                    // label LABEL_130:
                    // label LABEL_201:
                    v106 = env;
                    // goto LABEL_107;
                    v128 = env;
                    v196 = NativeSupport.raw(a1, 3, Object.class, 0, v129);
                    v196[0] = v112;
                    v196[1] = "\u00fa";
                    v196[2] = v140;
                    v212 = InternalUtil.invokeMethodHandle();
                    v212 = InternalUtil.spreadOf();
                    v202 = NewGlobalRef(v212);
                    v212 = sub_46EF4360ED20(a1, 41152, v202);
                    // label LABEL_94:
                    v90 = env;
                    v91 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v91[0] = v141;
                    v97 = Long.valueOf();
                    v91[1] = v97;
                    v98 = Long.valueOf();
                    v91[2] = v98;
                    v102 = InternalUtil.invokeSpread();
                    v104 = env;
                    if (NativeSupport.hasException()) {
                        v105 = NativeSupport.raw(a1);
                        // label LABEL_141:
                        v145 = env;
                        if (Pl.class == 0) {
                            NativeSupport.raw(a1);
                            // goto LABEL_161;
                        }
                        v110 = NativeSupport.raw(a1, v105, Pl.class);
                        // goto LABEL_143;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v102 == 0) {
                            // goto LABEL_138;
                        }
                        Throw(v102);
                    }
                    // label LABEL_111:
                    v105 = NativeSupport.exceptionOccurred();
                    // goto LABEL_141;
                    // label LABEL_131:
                    v105 = NativeSupport.raw(a1);
                    // goto LABEL_141;
                    // goto LABEL_130;
                    v141 = NativeSupport.raw(a1);
                    // goto LABEL_201;
                    // label LABEL_89:
                    v84 = NativeSupport.exceptionOccurred();
                    // goto LABEL_91;
                }
            }
        }
    }

    // native EA: 0x46ef3b17cc10  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void S(Object[] arg0) {
            byte v8;
            long v11;
            long v16;
            long v21;
            long v26;

        if (arg0 == 0) {
            // goto LABEL_30;
        }
        if (arg0.length <= 0) {
            // goto LABEL_30;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_30:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_32;
        }
        v11 = arg0[0].longValue();
        v16 = v11 ^ h_.a;
        return;
        v21 = Long.valueOf(v16 ^ 0x3C745F25DB6D);
        // [invalid target] v16 ^ 0x3C745F25DB6D[0] = /*value unresolved*/ null;
        v26 = Boolean.valueOf(0);
        if (0 == 0) {
            // label LABEL_32:
            return;
        }
        0[0] = /*value unresolved*/ null;
        self.I(0);
        return;
        // goto LABEL_32;
    }

    // native EA: 0x46ef3b17d280  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void I(Object[] arg0) {
            byte v11;
            byte v18;
            long v25;
            long v26;
            long v28;
            long v33;
            long v34;
            long v38;
            long v42;
            long v43;
            long v49;
            long v50;
            long v54;
            long v60;
            long v62;
            long v65;
            long v70;
            long v77;
            long v83;
            long v86;
            long v88;
            long v94;
            long v97;
            long v98;
            long v104;
            long v105;
            long v109;
            long v123;
            long v127;
            long v131;
            long v135;
            long v142;
            long v143;
            long v144;
            long v146;
            long v148;
            long v153;
            long v154;
            long v158;
            long v161;
            long v163;
            long v170;
            long v175;
            long v184;
            long v186;
            long v192;
            long v194;
            long v195;
            long v197;
            long v200;
            long v201;
            long v207;
            long v208;
            long v212;
            long v214;
            long v216;
            long v219;
            long v223;
            long v225;
            long v231;
            long v232;
            long v237;
            long v239;
            long v242;
            long v243;
            byte v246;
            long v247;
            long v249;
            long v251;
            long v254;
            long v258;
            long v260;
            long v267;
            long v273;
            long v277;
            long v279;
            long v285;
            long v287;
            long v289;
            long v296;
            long v298;
            long v304;
            long v306;
            long v312;
            long v316;
            long v318;
            long v324;
            long v326;
            long v328;
            long v335;
            long v344;
            long v349;
            long v351;
            long v352;
            long v357;
            long v359;
            long v362;
            long v368;
            long v372;
            long v381;
            long v382;
            long v383;
            long v384;
            long v386;
            long v387;

        v383.m256i_i64[0] = arg0;
        v383.m256i_i32[2] = 1;
        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v383.m256i_i64[0] = arg0[1];
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (v383.m256i_i64[0] == 0) {
            // goto LABEL_166;
        }
        v383.m256i_i64[0] = v383.m256i_i64[0].longValue();
        v383.m256i_i64[0] = arg0;
        v383.m256i_i32[2] = 0;
        if (arg0 == 0) {
            // goto LABEL_166;
        }
        if ((v383.m256i_i32[2] >= arg0.length) || (v383.m256i_i32[2] < 0)) {
            // goto LABEL_167;
        }
        v383.m256i_i64[0] = arg0[length];
        v18 = v383.m256i_i64[0] instanceof Boolean;
        if (v18 == 0) {
            // goto LABEL_167;
        }
        if (v383.m256i_i64[0] == 0) {
            // label LABEL_166:
            // label LABEL_167:
            return;
        }
        v383.m256i_i32[0] = (int)(v383.m256i_i64[0].booleanValue());
        v25 = h_.a ^ v383.m256i_i64[0];
        v26 = v25 ^ 0x2DB3E3C917B6;
        v383.m256i_i32[4] = 56;
        v383.m256i_i64[1] = ((int)v25) ^ 0xB6;
        v383.m256i_i64[0] = v25;
        if (((int)(NativeSupport.raw(41182, v381))) == 0) {
            v60 = Object.lookup();
            return;
            v62 = new Class[3];
            v65 = env;
            NativeSupport.raw(a1, v62, 0, MethodHandles.Lookup.class);
            v62[1] = String.class;
            v62[2] = MethodType.class;
            v70 = MethodType.methodType();
            v60.findStatic();
            v77 = new Class[2];
            v83 = GetStaticObjectField(Long.class);
            v77[0] = v83;
            v77[1] = Long.TYPE;
            v86 = MethodType.methodType();
            v88 = new Object[3];
            v88[0] = v60;
            v88[1] = "\u00fa";
            v88[2] = v86;
            v381 = InternalUtil.invokeMethodHandle();
            v381 = InternalUtil.spreadOf();
            v94 = NewGlobalRef(v381);
            v381 = sub_46EF4360ED20(a1, 41182, v94);
        }
        v28 = new Object[2];
        v33 = Long.valueOf();
        v28[0] = v33;
        v34 = Long.valueOf();
        v28[1] = v34;
        v38 = InternalUtil.invokeSpread();
        v382 = v38.intValue();
        v383.m256i_i32[0] = v382;
        if (((int)v382) != 0) {
            if (v383.m256i_i32[0] != 0) {
                // goto LABEL_39;
            }
            if (self == 0) {
                v194 = env;
                if (NullPointerException.class == 0) {
                    v144 = NativeSupport.raw(a1);
                    v197 = env;
                    if ((NativeSupport.raw(a1, v144, Pl.class)) == 0) {
                        v246 = v144 instanceof Pl;
                        // goto LABEL_341;
                    }
                    // goto LABEL_203;
                    // label LABEL_244:
                    NativeSupport.raw(a1);
                    // goto LABEL_245;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_200;
                }
            }
            if (h_.class == 0) {
                // goto LABEL_200;
            }
            if (self.S == 0) {
                // goto LABEL_200;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_200;
            }
            v383.m256i_i64[0] = 0xB50A402999B917C8;
            v383.m256i_i64[1] = v25;
            if (((int)(NativeSupport.raw(41185, v381))) != 0) {
                // label LABEL_93:
                v97 = env;
                v98 = NativeSupport.raw(a1, 3, Object.class, 0);
                v98[0] = self.S;
                v104 = Long.valueOf();
                v98[1] = v104;
                v105 = Long.valueOf();
                v98[2] = v105;
                v109 = InternalUtil.invokeSpread();
                v382 = (int)(v109.booleanValue());
                if (((int)v382) != 0) {
                    // goto LABEL_107;
                }
                // label LABEL_39:
                if (self == 0) {
                    v142 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_276;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_150;
                    }
                }
                if (h_.class == 0) {
                    // goto LABEL_150;
                }
                if (self.S == 0) {
                    // goto LABEL_150;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_150;
                }
                v383.m256i_i64[0] = 0xB5092A8EBC977503;
                v383.m256i_i64[1] = v25;
                if (((int)(NativeSupport.raw(41187, v381))) != 0) {
                    // goto LABEL_44;
                }
                // label LABEL_150:
                v143 = NativeSupport.exceptionOccurred();
                // goto LABEL_151;
                v42 = env;
                if (Class.class == 0) {
                    // goto LABEL_306;
                }
                v251 = NativeSupport.raw(a1, 3, Class.class, 0);
                v42 = env;
                // label LABEL_306:
                v143 = NativeSupport.raw(a1);
                // goto LABEL_151;
                NativeSupport.raw(a1, v251, 2, v254);
                if (methodType == 0) {
                    // goto LABEL_150;
                }
                v258 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_150;
                }
                // goto LABEL_150;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_150;
                }
                v260 = env;
                if (self.findStatic == 0) {
                    v143 = NativeSupport.raw(a1);
                    // label LABEL_151:
                    v146 = env;
                    if ((NativeSupport.raw(a1, v143, Pl.class)) != 0) {
                        // label LABEL_153:
                        // label LABEL_154:
                        v383.m256i_i64[0] = 0xB5081A9F911162A3;
                        v383.m256i_i64[1] = v25;
                        if (((int)(NativeSupport.raw(41188, v381))) == 0) {
                            v161 = Object.lookup();
                            return;
                            v163 = new Class[3];
                            v163[0] = MethodHandles.Lookup.class;
                            v163[1] = String.class;
                            v163[2] = MethodType.class;
                            v170 = MethodType.methodType();
                            return;
                            v161.findStatic();
                            return;
                            v175 = new Class[3];
                            v175[0] = Object.class;
                            v175[1] = Long.TYPE;
                            v175[2] = Long.TYPE;
                            v184 = MethodType.methodType();
                            v186 = new Object[3];
                            v186[0] = v161;
                            v186[1] = "\u00fa";
                            v186[2] = v184;
                            v381 = InternalUtil.invokeMethodHandle();
                            v381 = InternalUtil.spreadOf();
                            v192 = NewGlobalRef(v381);
                            v381 = sub_46EF4360ED20(a1, 41188, v192);
                        }
                        v148 = new Object[3];
                        v148[0] = v143;
                        v153 = Long.valueOf();
                        v148[1] = v153;
                        v154 = Long.valueOf();
                        v148[2] = v154;
                        v158 = InternalUtil.invokeSpread();
                        if (v158 != 0) {
                            Throw();
                            return;
                        }
                        // goto LABEL_166;
                    }
                    // label LABEL_344:
                    Throw(v143);
                    return;
                    // label LABEL_343:
                    NativeSupport.raw(a1);
                    // goto LABEL_344;
                }
                NativeSupport.raw(a1, aBxes);
                v249.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_150;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_150;
                }
                v142 = env;
                v386 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v42 = env;
                if (Class.class == 0) {
                    // goto LABEL_306;
                }
                v267 = NativeSupport.raw(a1, 3, Class.class, 0);
                v42 = env;
                if (Object.class == 0) {
                    // goto LABEL_306;
                }
                NativeSupport.raw(a1, v267, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_150;
                }
                v142 = env;
                v273 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v267[1] = v273;
                v267[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_150;
                }
                v277 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_150;
                }
                v42 = env;
                v279 = NativeSupport.raw(a1, 3, Object.class, 0, v267, v258);
                v279[0] = v249;
                v279[1] = "\u00e2";
                v279[2] = v277;
                v381 = InternalUtil.invokeMethodHandle();
                v381 = InternalUtil.spreadOf();
                v285 = NewGlobalRef(v381);
                v381 = sub_46EF4360ED20(a1, 41187, v285);
                // label LABEL_44:
                v42 = env;
                v43 = NativeSupport.raw(a1, 3, Object.class, 0);
                v43[0] = v158;
                v49 = Long.valueOf();
                v43[1] = v49;
                v50 = Long.valueOf();
                v43[2] = v50;
                v54 = InternalUtil.invokeSpread();
                v382 = (int)(v54.booleanValue());
                // goto LABEL_107;
                // goto LABEL_150;
                // goto LABEL_306;
                // goto LABEL_150;
                // goto LABEL_306;
                // label LABEL_276:
                v143 = NativeSupport.raw(a1);
                // goto LABEL_151;
                // goto LABEL_200;
                // goto LABEL_307;
            }
            // label LABEL_200:
            v195 = NativeSupport.exceptionOccurred();
            // goto LABEL_201;
            v97 = env;
            v289 = NativeSupport.raw(a1, 3, Class.class, 0);
            v97 = env;
            NativeSupport.raw(a1, v289, 0, MethodHandles.Lookup.class);
            v97 = env;
            NativeSupport.raw(a1, v289, 1, String.class);
            v97 = env;
            NativeSupport.raw(a1, v289, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_200;
            }
            v296 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_200;
            }
            // goto LABEL_200;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_200;
            }
            v298 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, aBxes);
                v287.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_200;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_200;
                }
                v304 = env;
                v386 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v97 = env;
                if (Class.class == 0) {
                    // goto LABEL_307;
                }
                v306 = NativeSupport.raw(a1, 3, Class.class, 0);
                v97 = env;
                if (Object.class == 0) {
                    // goto LABEL_307;
                }
                NativeSupport.raw(a1, v306, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_200;
                }
                v304 = env;
                v312 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v306[1] = v312;
                v306[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_200;
                }
                v316 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_200;
                }
                v97 = env;
                v318 = NativeSupport.raw(a1, 3, Object.class, 0, v306, v296);
                v318[0] = v287;
                v318[1] = "\u00e2";
                v318[2] = v316;
                v381 = InternalUtil.invokeMethodHandle();
                v381 = InternalUtil.spreadOf();
                v324 = NewGlobalRef(v381);
                v381 = sub_46EF4360ED20(a1, 41185, v324);
                // goto LABEL_93;
                // goto LABEL_200;
                // goto LABEL_307;
                v195 = NativeSupport.raw(a1);
            } else {
                v195 = NativeSupport.raw(a1);
            }
            // label LABEL_201:
            v197 = env;
            if ((NativeSupport.raw(a1, v195, Pl.class)) == 0) {
                if ((v195 instanceof Pl) != 0) {
                    // goto LABEL_153;
                }
                // goto LABEL_344;
            }
            // label LABEL_203:
            v383.m256i_i64[0] = 0xB5081A9F911162A3;
            v383.m256i_i64[1] = v25;
            if (((int)(NativeSupport.raw(41186, v381))) != 0) {
                // goto LABEL_204;
            }
            if (Object.class == 0) {
                // goto LABEL_338;
            }
            if (lookup == 0) {
                // goto LABEL_338;
            }
            v214 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_150;
            }
            // goto LABEL_338;
            v200 = env;
            if (Class.class == 0) {
                // goto LABEL_246;
            }
            v216 = NativeSupport.raw(a1, 3, Class.class, 0);
            v200 = env;
            // label LABEL_246:
            v247 = NativeSupport.raw(a1);
            // label LABEL_339:
            v146 = env;
            if (Pl.class == 0) {
                // goto LABEL_343;
            }
            v246 = NativeSupport.raw(a1, v247, Pl.class);
            // label LABEL_341:
            if (v246 != 0) {
                // goto LABEL_153;
            }
            // goto LABEL_344;
            NativeSupport.raw(a1, v216, 2, v219);
            if (methodType == 0) {
                // goto LABEL_338;
            }
            v223 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_150;
            }
            // label LABEL_338:
            v247 = NativeSupport.exceptionOccurred();
            // goto LABEL_339;
            v225 = env;
            if (self.findStatic == 0) {
                v247 = NativeSupport.raw(a1);
                // goto LABEL_339;
            }
            v372 = NativeSupport.raw(a1, aBxes);
            v214.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_150;
            }
            v231 = env;
            v232 = NativeSupport.raw(a1, 3, Class.class, 0, v372, v223, v219);
            v231 = env;
            NativeSupport.raw(a1, v232, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_240;
            }
            v237 = env;
            if (Long.TYPE == 0) {
                v243 = NativeSupport.raw(a1);
                // goto LABEL_359;
            }
            v239 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v232[1] = v239;
            v232[2] = Long.TYPE;
            // label LABEL_240:
            // label LABEL_359:
            if ((v243 instanceof Pl) == 0) {
                Throw(v243);
                return;
            }
            // goto LABEL_154;
            v231 = env;
            v362 = NativeSupport.raw(a1, 3, Object.class, 0, v232);
            v362[0] = v214;
            v362[1] = "\u00fa";
            v362[2] = v242;
            v381 = InternalUtil.invokeMethodHandle();
            v381 = InternalUtil.spreadOf();
            v368 = NewGlobalRef(v381);
            v381 = sub_46EF4360ED20(a1, 41186, v368);
            // label LABEL_204:
            v200 = env;
            v201 = NativeSupport.raw(a1, 3, Object.class, 0);
            v201[0] = v243;
            v207 = Long.valueOf();
            v201[1] = v207;
            v208 = Long.valueOf();
            v201[2] = v208;
            v212 = InternalUtil.invokeSpread();
            if (v212 != 0) {
                Throw();
            } else {
                v359 = env;
                if (NullPointerException.class == 0) {
                    v247 = NativeSupport.raw(a1);
                    // goto LABEL_339;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_338;
            // goto LABEL_246;
            // goto LABEL_240;
            v243 = NativeSupport.raw(a1);
            // goto LABEL_359;
            v144 = NativeSupport.exceptionOccurred();
            // label LABEL_245:
            // goto LABEL_344;
            // goto LABEL_244;
            // label LABEL_307:
            v195 = NativeSupport.raw(a1);
            // goto LABEL_201;
        }
        // label LABEL_107:
        v383.m256i_i64[0] = v26 >> 8;
        v383.m256i_i32[2] = (byte)v26;
        v383.m256i_i32[4] = 2;
        v383.m256i_i64[2] = new Object[v383.m256i_u32[4]];
        if (v383.m256i_i64[2] == 0) {
            return;
        }
        *(v383.m256i_u64[2]) = *(v383.m256i_u64[1]);
        v383.m256i_i64[1] = v383.m256i_i64[3];
        v383.m256i_i64[2] = v383.m256i_i64[3];
        v383.m256i_i64[3] = v383.m256i_i64[2];
        v383.m256i_i64[3] = Integer.valueOf(v383.m256i_u64[3]);
        v384 = 1;
        v383.m256i_i64[3] = v384;
        if (v383.m256i_i64[2] == 0) {
            // goto LABEL_166;
        }
        v383.m256i_i64[2][0] = /*value unresolved*/ null;
        *(v383.m256i_u64[1]) = *v383.m256i_i8;
        v383.m256i_i64[0] = v383.m256i_i64[2];
        *(v383.m256i_u64[2]) = *(v383.m256i_u64[1]);
        v383.m256i_i64[1] = v383.m256i_i64[3];
        v383.m256i_i64[2] = Long.valueOf(v383.m256i_u64[2]);
        v383.m256i_i32[6] = 0;
        v383.m256i_i64[2] = v383.m256i_i64[3];
        v383.m256i_i64[3] = v383.m256i_i64[2];
        v383.m256i_i64[1][0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_166;
        }
        self.l(v383);
        v383.m256i_i32[0] = 7428;
        v383.m256i_i64[2] = v25;
        v383.m256i_i64[1] = v25 ^ 0x7312736B339C21AD;
        if (((int)(NativeSupport.raw(41189, v381))) == 0) {
            v326 = Object.lookup();
            return;
            v328 = new Class[3];
            v328[0] = MethodHandles.Lookup.class;
            v328[1] = String.class;
            v328[2] = MethodType.class;
            v335 = MethodType.methodType();
            return;
            v387 = v326.findStatic();
            v344 = new Class[2];
            v344[0] = Integer.TYPE;
            v344[1] = Long.TYPE;
            v349 = MethodType.methodType();
            v351 = new Object[3];
            v351[0] = v326;
            v352 = &aBxes[2];
            v351[1] = v352;
            v351[2] = v349;
            v381 = InternalUtil.invokeMethodHandle();
            v381 = InternalUtil.spreadOf();
            v357 = NewGlobalRef(v381);
            v381 = sub_46EF4360ED20(a1, 41189, v357);
        }
        v123 = new Object[2];
        v127 = Integer.valueOf();
        v123[0] = v127;
        v131 = Long.valueOf();
        v123[1] = v131;
        v135 = InternalUtil.invokeSpread();
        v383.m256i_i32[0] = v135.intValue();
        self.o = v383.m256i_u8[0];
        v383.m256i_i64[0] = 0;
        self.z = v383.m256i_i64[0];
    }

    // native EA: 0x46ef3b17d180  (()La/AQ;)
    // lift confidence: high
    public AQ S() {
            return self.n;
    }

    // native EA: 0x46ef3b181730  (()La/bZ;)
    // lift confidence: high
    public bZ n() {
            return self.f;
    }

    // native EA: 0x46ef3b181830  (()La/ri;)
    // lift confidence: high
    public ri O() {
            return self.X;
    }

    // native EA: 0x46ef3b181930  (()La/ri;)
    // lift confidence: high
    public ri S() {
            return self.J;
    }

    // native EA: 0x46ef3b181a30  (()La/bc;)
    // lift confidence: high
    public bc j() {
            return self.V;
    }

    // native EA: 0x46ef3b181b30  (()La/AC;)
    // lift confidence: high
    public AC n() {
            return self.S;
    }

    // native EA: 0x46ef3b181c30  (()Z)
    // lift confidence: high
    public boolean m() {
            return (self.o != 0);
    }

    // native EA: 0x46ef3b181d30  (()La/CEs;)
    // lift confidence: high
    public CEs S() {
            return self.z;
    }

    // native EA: 0x46ef3b181e30  (()La/zD;)
    // lift confidence: high
    public zD z() {
            return self.N;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3b181f30  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3b181f40  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x98A;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (h_.c == 0) {
            // goto LABEL_206;
        }
        v158 = h_.c.get(v9);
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
        if (h_.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= h_.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(h_.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(h_.b, v40, 2);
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
        if (h_.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = h_.d.get(v158);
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
            if (((int)(NativeSupport.raw(41191, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 41191, v119);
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
            if (((int)(NativeSupport.raw(41221, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 41221, v125);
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
                        if (((int)(NativeSupport.raw(41222, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x5F0068002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 41222, v155);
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
            if (h_.class == 0) {
                // goto LABEL_185;
            }
            if (h_.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (h_.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, h_.class, h_.d);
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
        if (h_.c == 0) {
            // goto LABEL_206;
        }
        v158 = h_.c.putIfAbsent(v9);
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

    // native EA: 0x46ef3b184220  ((IJIIJ)I)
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

    // native EA: 0x46ef3b1842f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = h_.a(v73);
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

    // native EA: 0x46ef3b184ef0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (h_.class == 0) {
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
        if (((int)(NativeSupport.raw(41190, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 41190, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(41192, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 41192, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(41193, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 41193, v86);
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

    // native EA: 0x46ef3b186160  ((JJ)I)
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
        if (h_.class == 0) {
            // goto LABEL_138;
        }
        if (h_.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (h_.h == 0) {
            // goto LABEL_135;
        }
        if (v6 >= h_.h.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (h_.h[0] != 0) {
            // goto LABEL_7;
        }
        if (h_.class == 0) {
            // goto LABEL_138;
        }
        if (h_.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (h_.g == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= h_.g.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((h_.g[0] != 0) && ((h_.g[0] instanceof String) != 0)) {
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
                    v62 = ((-58) + ((v5 >> 35) & 0x7F)) + ((((-58) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = h_.g[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (h_.g[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = h_.g[0].toCharArray();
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
                        if (h_.class == 0) {
                            break;
                        }
                        if (h_.h == 0) {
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
                        if (h_.h == 0) {
                            // goto LABEL_135;
                        }
                        h_.h[(int)v6] = v50;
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

    // native EA: 0x46ef3b187020  (()V)
    // lift confidence: low
    private static void a() {
            long v38;
            long v40;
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
            long v76;
            long v78;
            long v80;
            long v82;
            long v84;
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
            long v200;
            long v202;
            long v204;
            long v206;
            long v208;
            long v210;
            long v212;
            long v214;
            long v216;
            long v218;
            long v220;
            long v222;
            long v224;
            long v226;
            long v228;
            long v230;
            long v232;
            long v234;
            long v236;
            long v238;
            long v240;
            long v242;
            long v244;
            long v246;
            long v248;
            long v250;
            long v252;
            long v254;
            long v256;
            long v258;
            long v260;
            long v262;
            long v264;
            long v266;
            long v268;
            long v270;
            long v272;
            long v274;
            long v276;
            long v278;
            long v280;
            long v282;
            long v284;
            long v286;
            long v288;
            long v290;
            long v292;
            long v294;
            long v296;
            long v298;
            long v300;
            long v302;
            long v304;
            long v306;
            long v308;
            long v310;
            long v312;
            long v314;
            long v316;
            long v318;
            long v320;
            long v322;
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
            long v345;
            long v346;
            long v347;
            long v348;
            long v349;
            long v350;
            long v351;
            long v352;
            long v353;
            long v354;
            long v355;
            long v356;
            long v357;
            long v358;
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
            Object[] v511 = new Object[2];
            Object[] v513 = new Object[3];
            Object[] v515 = new Object[4];
            Object[] v517 = new Object[4];
            Object[] v519 = new Object[5];
            Object[] v522 = new Object[5];
            Object[] v525 = new Object[5];
            Object[] v528 = new Object[5];
            Object[] v531 = new Object[6];
            Object[] v534 = new Object[8];
            Object[] v537 = new Object[8];
            Object[] v540 = new Object[8];
            Object[] v543 = new Object[8];
            Object[] v546 = new Object[8];
            Object[] v559 = new Object[8];
            Object[] v562 = new Object[8];
            Object[] v565 = new Object[4];
            Object[] v566 = new Object[8];
            Object[] v568 = new Object[6];
            Object[] v569 = new Object[6];
            Object[] v570 = new Object[6];
            Object[] v571 = new Object[6];
            Object[] v572 = new Object[6];
            Object[] v573 = new Object[6];
            Object[] v574 = new Object[6];
            Object[] v575 = new Object[6];
            Object[] v576 = new Object[6];
            Object[] v577 = new Object[6];
            Object[] v578 = new Object[6];
            Object[] v579 = new Object[6];
            Object[] v580 = new Object[6];
            Object[] v581 = new Object[6];
            Object[] v582 = new Object[6];
            Object[] v583 = new Object[6];
            Object[] v584 = new Object[6];
            Object[] v585 = new Object[6];
            Object[] v586 = new Object[6];
            Object[] v587 = new Object[6];
            Object[] v588 = new Object[6];
            Object[] v589 = new Object[11];

        if (((int)(NativeSupport.raw(41194, v397))) != 0) {
            if (h_.g != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x6A003F00510045);
            v397 = v38.intern();
            v40 = NewGlobalRef(v397);
            v397 = sub_46EF4360ED20(env, 41194, v40);
            if (h_.g != 0) {
                // label LABEL_7:
                h_.g[0] = v397;
                h_.g[1] = Integer.TYPE;
                if (((int)(NativeSupport.raw(41195, v396))) != 0) {
                    if (h_.h != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v42 = NativeSupport.newString(stack);
                    v396 = v42.intern();
                    v44 = NewGlobalRef(v396);
                    v396 = sub_46EF4360ED20(env, 41195, v44);
                    if (h_.h != 0) {
                        // label LABEL_17:
                        h_.h[1] = v396;
                        h_.g[2] = Void.TYPE;
                        if (((int)(NativeSupport.raw(41196, v395))) != 0) {
                            if (h_.h != 0) {
                                // label LABEL_27:
                                h_.h[2] = v395;
                                if (((int)(NativeSupport.raw(41197, v394))) != 0) {
                                } else {
                                    __rdtsc();
                                    v48 = NativeSupport.newString(&0x6700410056003B);
                                    v394 = v48.intern();
                                    v50 = NewGlobalRef(v394);
                                    v394 = sub_46EF4360ED20(env, 41197, v50);
                                }
                                h_.g[3] = v394;
                                if (((int)(NativeSupport.raw(41198, v393))) != 0) {
                                } else {
                                    __rdtsc();
                                    v51 = NativeSupport.newString(&0x5006A0050007D);
                                    v393 = v51.intern();
                                    v53 = NewGlobalRef(v393);
                                    v393 = sub_46EF4360ED20(env, 41198, v53);
                                }
                                h_.g[4] = v393;
                                if (((int)(NativeSupport.raw(41199, v392))) != 0) {
                                } else {
                                    __rdtsc();
                                    v54 = NativeSupport.newString(&0x33005700380023);
                                    v392 = v54.intern();
                                    v56 = NewGlobalRef(v392);
                                    v392 = sub_46EF4360ED20(env, 41199, v56);
                                }
                                h_.g[5] = v392;
                                if (((int)(NativeSupport.raw(41200, v391))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v57 = NativeSupport.newString(stack);
                                    v391 = v57.intern();
                                    v59 = NewGlobalRef(v391);
                                    v391 = sub_46EF4360ED20(env, 41200, v59);
                                }
                                h_.g[6] = v391;
                                if (((int)(NativeSupport.raw(41201, v390))) != 0) {
                                } else {
                                    __rdtsc();
                                    v60 = NativeSupport.newString(&0x6F001300510062);
                                    v390 = v60.intern();
                                    v62 = NewGlobalRef(v390);
                                    v390 = sub_46EF4360ED20(env, 41201, v62);
                                }
                                h_.g[7] = v390;
                                h_.g[8] = Boolean.TYPE;
                                if (((int)(NativeSupport.raw(41202, v389))) != 0) {
                                    if (h_.h != 0) {
                                        // goto LABEL_52;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v63 = NativeSupport.newString(stack);
                                    v389 = v63.intern();
                                    v65 = NewGlobalRef(v389);
                                    v389 = sub_46EF4360ED20(env, 41202, v65);
                                    if (h_.h != 0) {
                                        // label LABEL_52:
                                        h_.h[8] = v389;
                                        if (((int)(NativeSupport.raw(41203, v388))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v66 = NativeSupport.newString(&0x3B00060034000B);
                                            v388 = v66.intern();
                                            v68 = NewGlobalRef(v388);
                                            v388 = sub_46EF4360ED20(env, 41203, v68);
                                        }
                                        h_.g[9] = v388;
                                        if (((int)(NativeSupport.raw(41204, v387))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v69 = NativeSupport.newString(&5111931);
                                            v387 = v69.intern();
                                            v71 = NewGlobalRef(v387);
                                            v387 = sub_46EF4360ED20(env, 41204, v71);
                                        }
                                        h_.g[10] = v387;
                                        if (((int)(NativeSupport.raw(41205, v386))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v72 = NativeSupport.newString(&0x4D006C000B002C);
                                            v386 = v72.intern();
                                            v74 = NewGlobalRef(v386);
                                            v386 = sub_46EF4360ED20(env, 41205, v74);
                                        }
                                        h_.g[11] = v386;
                                        if (((int)(NativeSupport.raw(41206, v385))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v76 = NativeSupport.newString(&0x66001F0038001E);
                                            v385 = v76.intern();
                                            v78 = NewGlobalRef(v385);
                                            v385 = sub_46EF4360ED20(env, 41206, v78);
                                        }
                                        h_.g[12] = v385;
                                        if (((int)(NativeSupport.raw(41207, v384))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v80 = NativeSupport.newString(&0x7B007400110020);
                                            v384 = v80.intern();
                                            v82 = NewGlobalRef(v384);
                                            v384 = sub_46EF4360ED20(env, 41207, v82);
                                        }
                                        h_.g[13] = v384;
                                        if (((int)(NativeSupport.raw(41208, v383))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v84 = NativeSupport.newString(&0x700022006D0007);
                                            v383 = v84.intern();
                                            v86 = NewGlobalRef(v383);
                                            v383 = sub_46EF4360ED20(env, 41208, v86);
                                        }
                                        h_.g[14] = v383;
                                        if (((int)(NativeSupport.raw(41209, v382))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v88 = NativeSupport.newString(&0x7E0011005B007B);
                                            v382 = v88.intern();
                                            v90 = NewGlobalRef(v382);
                                            v382 = sub_46EF4360ED20(env, 41209, v90);
                                        }
                                        h_.g[15] = v382;
                                        if (((int)(NativeSupport.raw(41210, v381))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v92 = NativeSupport.newString(&0x4A000F0040000C);
                                            v381 = v92.intern();
                                            v94 = NewGlobalRef(v381);
                                            v381 = sub_46EF4360ED20(env, 41210, v94);
                                        }
                                        h_.g[16] = v381;
                                        if (((int)(NativeSupport.raw(41211, v380))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v96 = NativeSupport.newString(&0x20005A00330073);
                                            v380 = v96.intern();
                                            v98 = NewGlobalRef(v380);
                                            v380 = sub_46EF4360ED20(env, 41211, v98);
                                        }
                                        h_.g[17] = v380;
                                        if (((int)(NativeSupport.raw(41212, v379))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v100 = NativeSupport.newString(&0x4700340010000C);
                                            v379 = v100.intern();
                                            v102 = NewGlobalRef(v379);
                                            v379 = sub_46EF4360ED20(env, 41212, v102);
                                        }
                                        h_.g[18] = v379;
                                        if (((int)(NativeSupport.raw(41213, v378))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v104 = NativeSupport.newString(&0x10000);
                                            v378 = v104.intern();
                                            v106 = NewGlobalRef(v378);
                                            v378 = sub_46EF4360ED20(env, 41213, v106);
                                        }
                                        h_.g[19] = v378;
                                        if (((int)(NativeSupport.raw(41214, v377))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v108 = NativeSupport.newString(&0x3D000300100050);
                                            v377 = v108.intern();
                                            v110 = NewGlobalRef(v377);
                                            v377 = sub_46EF4360ED20(env, 41214, v110);
                                        }
                                        h_.g[20] = v377;
                                        if (((int)(NativeSupport.raw(41215, v376))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v112 = NativeSupport.newString(&0x2E00520004005C);
                                            v376 = v112.intern();
                                            v114 = NewGlobalRef(v376);
                                            v376 = sub_46EF4360ED20(env, 41215, v114);
                                        }
                                        h_.g[21] = v376;
                                        if (((int)(NativeSupport.raw(41216, v375))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v116 = NativeSupport.newString(&0x40000F00750063);
                                            v375 = v116.intern();
                                            v118 = NewGlobalRef(v375);
                                            v375 = sub_46EF4360ED20(env, 41216, v118);
                                        }
                                        h_.g[22] = v375;
                                        if (((int)(NativeSupport.raw(41217, v374))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v120 = NativeSupport.newString(&0x32005C0019005E);
                                            v374 = v120.intern();
                                            v122 = NewGlobalRef(v374);
                                            v374 = sub_46EF4360ED20(env, 41217, v122);
                                        }
                                        h_.g[23] = v374;
                                        if (((int)(NativeSupport.raw(41218, v373))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v124 = NativeSupport.newString(&0x5000570004003B);
                                            v373 = v124.intern();
                                            v126 = NewGlobalRef(v373);
                                            v373 = sub_46EF4360ED20(env, 41218, v126);
                                        }
                                        h_.g[24] = v373;
                                        if (((int)(NativeSupport.raw(41219, v372))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v128 = NativeSupport.newString(&0x1000360075007C);
                                            v372 = v128.intern();
                                            v130 = NewGlobalRef(v372);
                                            v372 = sub_46EF4360ED20(env, 41219, v130);
                                        }
                                        h_.g[25] = v372;
                                        if (((int)(NativeSupport.raw(41220, v371))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v132 = NativeSupport.newString(&0x18001200710070);
                                            v371 = v132.intern();
                                            v134 = NewGlobalRef(v371);
                                            v371 = sub_46EF4360ED20(env, 41220, v134);
                                        }
                                        h_.g[26] = v371;
                                        if (((int)(NativeSupport.raw(41225, v370))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v136 = NativeSupport.newString(&0x3C005D005D0048);
                                            v370 = v136.intern();
                                            v138 = NewGlobalRef(v370);
                                            v370 = sub_46EF4360ED20(env, 41225, v138);
                                        }
                                        h_.g[27] = v370;
                                        if (((int)(NativeSupport.raw(41226, v369))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v140 = NativeSupport.newString(&0x1E001000610021);
                                            v369 = v140.intern();
                                            v142 = NewGlobalRef(v369);
                                            v369 = sub_46EF4360ED20(env, 41226, v142);
                                        }
                                        h_.g[28] = v369;
                                        if (((int)(NativeSupport.raw(41227, v368))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v144 = NativeSupport.newString(&0x44004800060074);
                                            v368 = v144.intern();
                                            v146 = NewGlobalRef(v368);
                                            v368 = sub_46EF4360ED20(env, 41227, v146);
                                        }
                                        h_.g[29] = v368;
                                        if (((int)(NativeSupport.raw(41229, v367))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v148 = NativeSupport.newString(&0x780013003B0021);
                                            v367 = v148.intern();
                                            v150 = NewGlobalRef(v367);
                                            v367 = sub_46EF4360ED20(env, 41229, v150);
                                        }
                                        h_.g[30] = v367;
                                        if (((int)(NativeSupport.raw(41230, v366))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v152 = NativeSupport.newString(stack);
                                            v366 = v152.intern();
                                            v154 = NewGlobalRef(v366);
                                            v366 = sub_46EF4360ED20(env, 41230, v154);
                                        }
                                        h_.g[31] = v366;
                                        if (((int)(NativeSupport.raw(41231, v365))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v156 = NativeSupport.newString(&0x1D005700700021);
                                            v365 = v156.intern();
                                            v158 = NewGlobalRef(v365);
                                            v365 = sub_46EF4360ED20(env, 41231, v158);
                                        }
                                        h_.g[32] = v365;
                                        if (((int)(NativeSupport.raw(41232, v364))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v160 = NativeSupport.newString(&0x4000F007E0049);
                                            v364 = v160.intern();
                                            v162 = NewGlobalRef(v364);
                                            v364 = sub_46EF4360ED20(env, 41232, v162);
                                        }
                                        h_.g[33] = v364;
                                        if (((int)(NativeSupport.raw(41234, v363))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v164 = NativeSupport.newString(&0xC004000130060);
                                            v363 = v164.intern();
                                            v166 = NewGlobalRef(v363);
                                            v363 = sub_46EF4360ED20(env, 41234, v166);
                                        }
                                        h_.g[34] = v363;
                                        if (((int)(NativeSupport.raw(41236, v362))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v168 = NativeSupport.newString(&0x1B006A00220008);
                                            v362 = v168.intern();
                                            v170 = NewGlobalRef(v362);
                                            v362 = sub_46EF4360ED20(env, 41236, v170);
                                        }
                                        h_.g[35] = v362;
                                        if (((int)(NativeSupport.raw(41237, v361))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v172 = NativeSupport.newString(&0x72004B000F006D);
                                            v361 = v172.intern();
                                            v174 = NewGlobalRef(v361);
                                            v361 = sub_46EF4360ED20(env, 41237, v174);
                                        }
                                        h_.g[36] = v361;
                                        if (((int)(NativeSupport.raw(41238, v360))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v176 = NativeSupport.newString(&0x380034003D0036);
                                            v360 = v176.intern();
                                            v178 = NewGlobalRef(v360);
                                            v360 = sub_46EF4360ED20(env, 41238, v178);
                                        }
                                        h_.g[37] = v360;
                                        if (((int)(NativeSupport.raw(41239, v359))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v180 = NativeSupport.newString(stack);
                                            v359 = v180.intern();
                                            v182 = NewGlobalRef(v359);
                                            v359 = sub_46EF4360ED20(env, 41239, v182);
                                        }
                                        h_.g[38] = v359;
                                        if (((int)(NativeSupport.raw(41241, v358))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v184 = NativeSupport.newString(stack);
                                            v358 = v184.intern();
                                            v186 = NewGlobalRef(v358);
                                            v358 = sub_46EF4360ED20(env, 41241, v186);
                                        }
                                        h_.g[39] = v358;
                                        if (((int)(NativeSupport.raw(41242, v357))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v188 = NativeSupport.newString(stack);
                                            v357 = v188.intern();
                                            v190 = NewGlobalRef(v357);
                                            v357 = sub_46EF4360ED20(env, 41242, v190);
                                        }
                                        h_.g[40] = v357;
                                        if (((int)(NativeSupport.raw(41243, v356))) != 0) {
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
                                            v192 = NativeSupport.newString(stack);
                                            v356 = v192.intern();
                                            v194 = NewGlobalRef(v356);
                                            v356 = sub_46EF4360ED20(env, 41243, v194);
                                        }
                                        h_.g[41] = v356;
                                        if (((int)(NativeSupport.raw(41244, v355))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v196 = NativeSupport.newString(stack);
                                            v355 = v196.intern();
                                            v198 = NewGlobalRef(v355);
                                            v355 = sub_46EF4360ED20(env, 41244, v198);
                                        }
                                        h_.g[42] = v355;
                                        if (((int)(NativeSupport.raw(41245, v354))) != 0) {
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
                                            v200 = NativeSupport.newString(stack);
                                            v354 = v200.intern();
                                            v202 = NewGlobalRef(v354);
                                            v354 = sub_46EF4360ED20(env, 41245, v202);
                                        }
                                        h_.g[43] = v354;
                                        if (((int)(NativeSupport.raw(41246, v353))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v204 = NativeSupport.newString(stack);
                                            v353 = v204.intern();
                                            v206 = NewGlobalRef(v353);
                                            v353 = sub_46EF4360ED20(env, 41246, v206);
                                        }
                                        h_.g[44] = v353;
                                        if (((int)(NativeSupport.raw(41247, v352))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v208 = NativeSupport.newString(stack);
                                            v352 = v208.intern();
                                            v210 = NewGlobalRef(v352);
                                            v352 = sub_46EF4360ED20(env, 41247, v210);
                                        }
                                        h_.g[45] = v352;
                                        if (((int)(NativeSupport.raw(41248, v351))) != 0) {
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
                                            v212 = NativeSupport.newString(stack);
                                            v351 = v212.intern();
                                            v214 = NewGlobalRef(v351);
                                            v351 = sub_46EF4360ED20(env, 41248, v214);
                                        }
                                        h_.g[46] = v351;
                                        if (((int)(NativeSupport.raw(41249, v350))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v216 = NativeSupport.newString(stack);
                                            v350 = v216.intern();
                                            v218 = NewGlobalRef(v350);
                                            v350 = sub_46EF4360ED20(env, 41249, v218);
                                        }
                                        h_.g[47] = v350;
                                        if (((int)(NativeSupport.raw(41251, v349))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v220 = NativeSupport.newString(stack);
                                            v349 = v220.intern();
                                            v222 = NewGlobalRef(v349);
                                            v349 = sub_46EF4360ED20(env, 41251, v222);
                                        }
                                        h_.g[48] = v349;
                                        if (((int)(NativeSupport.raw(41253, v348))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v224 = NativeSupport.newString(stack);
                                            v348 = v224.intern();
                                            v226 = NewGlobalRef(v348);
                                            v348 = sub_46EF4360ED20(env, 41253, v226);
                                        }
                                        h_.g[49] = v348;
                                        if (((int)(NativeSupport.raw(41255, v347))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v228 = NativeSupport.newString(stack);
                                            v347 = v228.intern();
                                            v230 = NewGlobalRef(v347);
                                            v347 = sub_46EF4360ED20(env, 41255, v230);
                                        }
                                        h_.g[50] = v347;
                                        if (((int)(NativeSupport.raw(41256, v346))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v232 = NativeSupport.newString(stack);
                                            v346 = v232.intern();
                                            v234 = NewGlobalRef(v346);
                                            v346 = sub_46EF4360ED20(env, 41256, v234);
                                        }
                                        h_.g[51] = v346;
                                        if (((int)(NativeSupport.raw(41257, v345))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v236 = NativeSupport.newString(stack);
                                            v345 = v236.intern();
                                            v238 = NewGlobalRef(v345);
                                            v345 = sub_46EF4360ED20(env, 41257, v238);
                                        }
                                        h_.g[52] = v345;
                                        if (((int)(NativeSupport.raw(41258, v344))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v240 = NativeSupport.newString(stack);
                                            v344 = v240.intern();
                                            v242 = NewGlobalRef(v344);
                                            v344 = sub_46EF4360ED20(env, 41258, v242);
                                        }
                                        h_.g[53] = v344;
                                        if (((int)(NativeSupport.raw(41259, v343))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v244 = NativeSupport.newString(stack);
                                            v343 = v244.intern();
                                            v246 = NewGlobalRef(v343);
                                            v343 = sub_46EF4360ED20(env, 41259, v246);
                                        }
                                        h_.g[54] = v343;
                                        if (((int)(NativeSupport.raw(41260, v342))) != 0) {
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
                                            v248 = NativeSupport.newString(&0x6C003300200032);
                                            v342 = v248.intern();
                                            v250 = NewGlobalRef(v342);
                                            v342 = sub_46EF4360ED20(env, 41260, v250);
                                        }
                                        h_.g[55] = v342;
                                        if (((int)(NativeSupport.raw(41261, v341))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v252 = NativeSupport.newString(stack);
                                            v341 = v252.intern();
                                            v254 = NewGlobalRef(v341);
                                            v341 = sub_46EF4360ED20(env, 41261, v254);
                                        }
                                        h_.g[56] = v341;
                                        if (((int)(NativeSupport.raw(41262, v340))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v256 = NativeSupport.newString(stack);
                                            v340 = v256.intern();
                                            v258 = NewGlobalRef(v340);
                                            v340 = sub_46EF4360ED20(env, 41262, v258);
                                        }
                                        h_.g[57] = v340;
                                        if (((int)(NativeSupport.raw(41263, v339))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v260 = NativeSupport.newString(stack);
                                            v339 = v260.intern();
                                            v262 = NewGlobalRef(v339);
                                            v339 = sub_46EF4360ED20(env, 41263, v262);
                                        }
                                        h_.g[58] = v339;
                                        if (((int)(NativeSupport.raw(41265, v338))) != 0) {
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
                                            v264 = NativeSupport.newString(stack);
                                            v338 = v264.intern();
                                            v266 = NewGlobalRef(v338);
                                            v338 = sub_46EF4360ED20(env, 41265, v266);
                                        }
                                        h_.g[59] = v338;
                                        if (((int)(NativeSupport.raw(41268, v337))) != 0) {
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
                                            v268 = NativeSupport.newString(stack);
                                            v337 = v268.intern();
                                            v270 = NewGlobalRef(v337);
                                            v337 = sub_46EF4360ED20(env, 41268, v270);
                                        }
                                        h_.g[60] = v337;
                                        if (((int)(NativeSupport.raw(41269, v336))) != 0) {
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
                                            v272 = NativeSupport.newString(stack);
                                            v336 = v272.intern();
                                            v274 = NewGlobalRef(v336);
                                            v336 = sub_46EF4360ED20(env, 41269, v274);
                                        }
                                        h_.g[61] = v336;
                                        if (((int)(NativeSupport.raw(41270, v335))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v276 = NativeSupport.newString(stack);
                                            v335 = v276.intern();
                                            v278 = NewGlobalRef(v335);
                                            v335 = sub_46EF4360ED20(env, 41270, v278);
                                        }
                                        h_.g[62] = v335;
                                        if (((int)(NativeSupport.raw(41271, v334))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v280 = NativeSupport.newString(stack);
                                            v334 = v280.intern();
                                            v282 = NewGlobalRef(v334);
                                            v334 = sub_46EF4360ED20(env, 41271, v282);
                                        }
                                        h_.g[63] = v334;
                                        if (((int)(NativeSupport.raw(41272, v333))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v284 = NativeSupport.newString(stack);
                                            v333 = v284.intern();
                                            v286 = NewGlobalRef(v333);
                                            v333 = sub_46EF4360ED20(env, 41272, v286);
                                        }
                                        h_.g[64] = v333;
                                        if (((int)(NativeSupport.raw(41273, v332))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v288 = NativeSupport.newString(stack);
                                            v332 = v288.intern();
                                            v290 = NewGlobalRef(v332);
                                            v332 = sub_46EF4360ED20(env, 41273, v290);
                                        }
                                        h_.g[65] = v332;
                                        if (((int)(NativeSupport.raw(41274, v331))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v292 = NativeSupport.newString(stack);
                                            v331 = v292.intern();
                                            v294 = NewGlobalRef(v331);
                                            v331 = sub_46EF4360ED20(env, 41274, v294);
                                        }
                                        h_.g[66] = v331;
                                        if (((int)(NativeSupport.raw(41275, v330))) != 0) {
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
                                            v296 = NativeSupport.newString(stack);
                                            v330 = v296.intern();
                                            v298 = NewGlobalRef(v330);
                                            v330 = sub_46EF4360ED20(env, 41275, v298);
                                        }
                                        h_.g[67] = v330;
                                        if (((int)(NativeSupport.raw(41278, v329))) != 0) {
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
                                            v300 = NativeSupport.newString(stack);
                                            v329 = v300.intern();
                                            v302 = NewGlobalRef(v329);
                                            v329 = sub_46EF4360ED20(env, 41278, v302);
                                        }
                                        h_.g[68] = v329;
                                        if (((int)(NativeSupport.raw(41279, v328))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v304 = NativeSupport.newString(stack);
                                            v328 = v304.intern();
                                            v306 = NewGlobalRef(v328);
                                            v328 = sub_46EF4360ED20(env, 41279, v306);
                                        }
                                        h_.g[69] = v328;
                                        if (((int)(NativeSupport.raw(41281, v327))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v308 = NativeSupport.newString(stack);
                                            v327 = v308.intern();
                                            v310 = NewGlobalRef(v327);
                                            v327 = sub_46EF4360ED20(env, 41281, v310);
                                        }
                                        h_.g[70] = v327;
                                        if (((int)(NativeSupport.raw(41283, v326))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v312 = NativeSupport.newString(stack);
                                            v326 = v312.intern();
                                            v314 = NewGlobalRef(v326);
                                            v326 = sub_46EF4360ED20(env, 41283, v314);
                                        }
                                        h_.g[71] = v326;
                                        if (((int)(NativeSupport.raw(41285, v325))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v316 = NativeSupport.newString(stack);
                                            v325 = v316.intern();
                                            v318 = NewGlobalRef(v325);
                                            v325 = sub_46EF4360ED20(env, 41285, v318);
                                        }
                                        h_.g[72] = v325;
                                        if (((int)(NativeSupport.raw(41287, v324))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v320 = NativeSupport.newString(stack);
                                            v324 = v320.intern();
                                            v322 = NewGlobalRef(v324);
                                            v324 = sub_46EF4360ED20(env, 41287, v322);
                                        }
                                        h_.g[73] = v324;
                                        return;
                                    }
                                }
                                // label LABEL_104:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v45 = NativeSupport.newString(stack);
                            v395 = v45.intern();
                            v47 = NewGlobalRef(v395);
                            v395 = sub_46EF4360ED20(env, 41196, v47);
                            if (h_.h != 0) {
                                // goto LABEL_27;
                            }
                        }
                        // goto LABEL_104;
                    }
                }
                // goto LABEL_104;
            }
        }
        // goto LABEL_104;
    }

    // native EA: 0x46ef3b18e420  ((JJ)Ljava/lang/Class;)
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

        v53 = h_.a(arg0);
        v54 = v53;
        if (h_.g == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= h_.g.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((h_.g[0] == 0) || (v15 = h_.g[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((h_.g[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (h_.class == 0) {
            // goto LABEL_41;
        }
        if (h_.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (h_.h == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, h_.class, h_.h);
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
        if (h_.class == 0) {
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
        if (h_.class == 0) {
            // goto LABEL_41;
        }
        if (h_.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, h_.class, h_.g);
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

    // native EA: 0x46ef3b18ec00  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3b18f080  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (h_.class == 0) {
            // goto LABEL_4;
        }
        if (h_.a == 0) {
            // goto LABEL_4;
        }
        v30 = h_.a(arg0);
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
                if (h_.class == 0) {
                    // goto LABEL_4;
                }
                if (h_.b == 0) {
                    // goto LABEL_4;
                }
                v30 = h_.b(v30);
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

    // native EA: 0x46ef3b18f460  ((JJ)Ljava/lang/reflect/Field;)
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

        if (h_.class == 0) {
            // goto LABEL_4;
        }
        if (h_.a == 0) {
            // goto LABEL_4;
        }
        v150 = h_.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (h_.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (h_.g == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= h_.g.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (h_.g[0] != 0) {
            v16 = h_.g[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (h_.h == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (h_.h == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < h_.h.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (h_.h[0] != 0) {
                        v150 = h_.h[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (h_.h[0] != 0) {
                            v150 = h_.h[0].substring(v151);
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
                            if (h_.class == 0) {
                                // goto LABEL_4;
                            }
                            if (h_.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = h_.b(v150);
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
                            if (h_.h[0] != 0) {
                                v150 = h_.h[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (h_.h[0] != 0) {
                                    v150 = h_.h[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (h_.h[0] != 0) {
                                        v150 = h_.h[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = h_.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (h_.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = h_.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (h_.g == 0) {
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
                                                if (h_.g == 0) {
                                                    // goto LABEL_182;
                                                }
                                                h_.g[(int)v151] = v124;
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
                                                        if (h_.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (h_.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = h_.b(v150);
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
                                            if (h_.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = h_.h[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(41223, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 41223, v94);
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
                                                if (((int)(NativeSupport.raw(41224, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 41224, v148);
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
                                            if (h_.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = h_.h[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = h_.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (h_.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (h_.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = h_.b(&0x7DE5C53505299);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = h_.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (h_.class == 0) {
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
        v108 = h_.g[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (h_.g[0] == 0) {
            // goto LABEL_182;
        }
        v150 = h_.g[0].getKey();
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

    // native EA: 0x46ef3b191440  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3b191bc0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (h_.class == 0) {
            // goto LABEL_4;
        }
        if (h_.a == 0) {
            // goto LABEL_4;
        }
        v37 = h_.a(arg0);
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
                if (h_.class == 0) {
                    // goto LABEL_4;
                }
                if (h_.b == 0) {
                    // goto LABEL_4;
                }
                v37 = h_.b(v37);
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

    // native EA: 0x46ef3b192020  ((JJ)Ljava/lang/reflect/Method;)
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

        if (h_.class == 0) {
            // goto LABEL_4;
        }
        if (h_.a == 0) {
            // goto LABEL_4;
        }
        v315 = h_.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (h_.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (h_.g == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= h_.g.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((h_.g[0] == 0) || (v16 = h_.g[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = h_.g[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (h_.g[0] != 0) {
                v315 = h_.g[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.h.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
        if (h_.class == 0) {
            // goto LABEL_4;
        }
        if (h_.b == 0) {
            // goto LABEL_4;
        }
        v315 = h_.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
                if (h_.class == 0) {
                    // goto LABEL_4;
                }
                if (h_.b == 0) {
                    // goto LABEL_4;
                }
                v315 = h_.b(v315);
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
        if (h_.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (h_.a == 0) {
                // goto LABEL_4;
            }
            v315 = h_.a(&AbstractMap.SimpleImmutableEntry.h[0]);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(41228, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 41228, v105);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = h_.b(&0x7DE5C53505299);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.h[0].getInterfaces();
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
                            if (h_.class == 0) {
                                // goto LABEL_4;
                            }
                            if (h_.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = h_.b(v315);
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
                        if (h_.g == 0) {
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
                        if (h_.g == 0) {
                            // goto LABEL_289;
                        }
                        h_.g[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(41233, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 41233, v172);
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
                        if (((int)(NativeSupport.raw(41235, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 41235, v197);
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
                        if (h_.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = h_.g[0].getName();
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
                        if (h_.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = h_.g[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.h[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.h[0][0];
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
                                if (((int)(NativeSupport.raw(41240, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 41240, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.h[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.h[0].toString();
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
                        if (h_.class == 0) {
                            // goto LABEL_4;
                        }
                        if (h_.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = h_.b(&0x7DE5C53505299);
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
            if (h_.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.g == 0) {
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
        if (Class.g == 0) {
            // goto LABEL_289;
        }
        Class.g[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3b195540  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 164) {
            if ((((int)v138) != 87) && (((int)v138) != 109)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 209) || (((int)v138) == 165)) {
            // label LABEL_11:
            if (h_.class == 0) {
                // goto LABEL_22;
            }
            if (h_.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (h_.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, h_.class, h_.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (h_.g == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, h_.class, h_.g);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (h_.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, h_.class, h_.a, arg4);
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
                        case 87:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 109:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 209:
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
        if (h_.class == 0) {
            // goto LABEL_22;
        }
        if (h_.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, h_.class, h_.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (h_.g == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, h_.class, h_.g);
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
        if (h_.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, h_.class, h_.a, arg4);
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
                                if (v138 == 250) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 226) {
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
        if (((int)(NativeSupport.raw(41264, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 41264, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(41266, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 41266, v110);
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
        if (((int)(NativeSupport.raw(41267, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 41267, v113);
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

    // native EA: 0x46ef3b197360  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = h_.a(arg0);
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

    // native EA: 0x46ef3b1979e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (h_.class == 0) {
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
        if (h_.class == 0) {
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
        if (((int)(NativeSupport.raw(41250, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 41250, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(41252, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 41252, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(41254, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 41254, v79);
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
            super.<init>(v86, h_.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3b198b90  (()V)
    // lift confidence: low
    private static void _6eda3fe45809edf5634796bf820aed57() {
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
            long v85;
            long v86;
            long v88;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            long v106;
            long v108;
            int v109;
            int v116;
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
            long v174;
            long v175;
            long v177;
            long v180;
            long v182;
            long v184;
            long v186;
            long v188;
            long v190;
            long v192;
            long v194;
            int v196;
            int v198;
            long v207;
            long v214;
            long v215;
            long v216;
            long v217;
            long v233;
            long v235;
            long v236;
            long v237;
            long v238;
            long v239;
            long v240;
            int v270;
            Object[] v271 = new Object[2];
            Object[] v273 = new Object[2];
            Object[] v275 = new Object[4];
            Object[] v277 = new Object[4];
            Object[] v278 = new Object[81];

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
        if (odd.hA == 0) {
            // goto LABEL_4;
        }
        v214 = odd.hA(v214);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (h_.class == 0) {
            // goto LABEL_4;
        }
        if (h_.a == 0) {
            // goto LABEL_4;
        }
        h_.a = v214;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v214 = 74;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v214 = new Object[(int)v214];
        if (v214 == 0) {
            // goto LABEL_4;
        }
        if (h_.g == 0) {
            // goto LABEL_4;
        }
        h_.g = v214;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v214 = 74;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v214 = new String[(int)v214];
        if (v214 == 0) {
            // goto LABEL_4;
        }
        if (h_.h == 0) {
            // goto LABEL_4;
        }
        h_.h = v214;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (h_.a == 0) {
            // goto LABEL_4;
        }
        h_.a();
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
        if (h_.class == 0) {
            // goto LABEL_4;
        }
        if (h_.d == 0) {
            // goto LABEL_4;
        }
        h_.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (h_.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = h_.a ^ 0x7C7794F9BE35;
        if (((int)(NativeSupport.raw(41380, v240))) != 0) {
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
            v31 = sub_46EF4360ED20(env, 41380, v51);
        }
        v214 = Cipher.getInstance(v31);
        v215 = (int)(((int)(v214 >>> 32)) >>> 32);
        v215 = 2;
        if (((int)(NativeSupport.raw(41381, v239))) != 0) {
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
            v36 = sub_46EF4360ED20(env, 41381, v54);
        }
        v216.m256i_i64[0] = v36;
        v216.m256i_i64[0] = SecretKeyFactory.getInstance(v216);
        v216.m256i_i32[2] = 8;
        v40 = new byte[8];
        v216.m256i_i64[1] = v40;
        if (v40 != 0) {
            v216.m256i_i64[2] = v40;
            v216.m256i_i32[6] = 0;
            v42 = HIBYTE(h_.a);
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
                    v270 = *v216.m256i_i8;
                    *v216.m256i_i8 = v270;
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
            v214 = 38;
            v71 = new long[38];
            if (v71 == 0) {
                // goto LABEL_4;
            }
            v214 = 0;
            if (((int)(NativeSupport.raw(41382, v238))) != 0) {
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
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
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
                v73 = sub_46EF4360ED20(env, 41382, v76);
            }
            v214 = sub_46EF4360F510(env, v73);
            v215 = 0;
            v216.m256i_i32[0] = 8;
            // label LABEL_96:
            if (v73 == 0) {
                // goto LABEL_235;
            }
            v214 = v73.substring(v215);
            if (((int)(NativeSupport.raw(41386, v237))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v86 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v237 = v86.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v88 = NewGlobalRef(v237);
                v85 = sub_46EF4360ED20(env, 41386, v88);
            }
            if (v214 != 0) {
                v214 = v214.getBytes(v85);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v215 = 0;
                v216.m256i_i64[0] = v214;
                v216.m256i_i32[2] = 0;
                if (v214 != 0) {
                    if ((v216.m256i_i32[2] < v214.length) && (v216.m256i_i32[2] >= 0)) {
                        v92 = GetPrimitiveArrayCritical(v214, 0);
                        v216.m256i_i32[0] = *(v92 + v216.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v214, v92, 2);
                        v216.m256i_i64[0] = ((long)v216.m256i_u32[0]) << 56;
                        v216.m256i_i64[1] = v214;
                        v216.m256i_i32[4] = 1;
                        if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                            v94 = GetPrimitiveArrayCritical(v214, 0);
                            v216.m256i_i32[2] = *(v94 + v216.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v214, v94, 2);
                            v216.m256i_i64[2] = 2;
                            v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 48;
                            v216.m256i_i64[1] = v214;
                            if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                v96 = GetPrimitiveArrayCritical(v214, 0);
                                v216.m256i_i32[2] = *(v96 + v216.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v214, v96, 2);
                                v216.m256i_i64[2] = 3;
                                v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 40;
                                v216.m256i_i64[1] = v214;
                                if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                    v98 = GetPrimitiveArrayCritical(v214, 0);
                                    v216.m256i_i32[2] = *(v98 + v216.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v214, v98, 2);
                                    v216.m256i_i64[2] = 4;
                                    v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 32;
                                    v216.m256i_i64[1] = v214;
                                    if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                        v100 = GetPrimitiveArrayCritical(v214, 0);
                                        v216.m256i_i32[2] = *(v100 + v216.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v214, v100, 2);
                                        v216.m256i_i64[2] = 5;
                                        v216.m256i_i64[0] = (int)(v216.m256i_i32[2] << 24);
                                        v216.m256i_i64[1] = v214;
                                        if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                            v102 = GetPrimitiveArrayCritical(v214, 0);
                                            v216.m256i_i32[2] = *(v102 + v216.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v214, v102, 2);
                                            v216.m256i_i64[2] = 6;
                                            v216.m256i_i64[0] = v216.m256i_u8[8] << 16;
                                            v216.m256i_i64[1] = v214;
                                            if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                                v104 = GetPrimitiveArrayCritical(v214, 0);
                                                v216.m256i_i32[2] = *(v104 + v216.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v214, v104, 2);
                                                v216.m256i_i64[2] = 7;
                                                v216.m256i_i64[0] = (int)(v216.m256i_i16[4] << 8);
                                                v216.m256i_i64[1] = v214;
                                                if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                                    v106 = GetPrimitiveArrayCritical(v214, 0);
                                                    v216.m256i_i32[2] = *(v106 + v216.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v214, v106, 2);
                                                    v216.m256i_i64[0] = v216.m256i_u8[8];
                                                    v216.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v216.m256i_u64[1]) = *v216.m256i_i8;
                                                    v216.m256i_i64[0] = v216.m256i_i64[2];
                                                    v216.m256i_i32[2] = 8;
                                                    v108 = new byte[8];
                                                    v216.m256i_i64[1] = v108;
                                                    if (v108 != 0) {
                                                        v109 = 0 + 1;
                                                        while (1) {
                                                            v233 = v214;
                                                            v216.m256i_i64[2] = v108;
                                                            v216.m256i_i32[6] = 0;
                                                            v217 = (int)(SHIBYTE(v216.m256i_u64[1]));
                                                            v119 = jni_558(env);
                                                            if (v216.m256i_i32[6] >= v119) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v108, v216.m256i_u32[6], 1, v217, String.class);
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
                                                            if (v56 >= 0xFF) {
                                                            } else {
                                                                v157 = v56 + 1;
                                                            }
                                                            if (v216.m256i_i32[2] != 0) {
                                                                if (v71 == 0) {
                                                                    // goto LABEL_235;
                                                                }
                                                                if ((((int)v215) >= v71.length) || (((int)v215) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v71, (int)v215, 1, v216.m256i_i64[0], Cipher.class);
                                                                v214 = 8;
                                                                v215 = v233;
                                                                if (8 < ((int)v233)) {
                                                                    if (v157 == 255) {
                                                                    } else {
                                                                        v196 = v157 + 1;
                                                                    }
                                                                    v215 = 8;
                                                                    v198 = 8 + 8;
                                                                    v216.m256i_i32[0] = 8 + 8;
                                                                    // goto LABEL_96;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(41389, v236))) != 0) {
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
                                                                    v164 = sub_46EF4360ED20(env, 41389, v171);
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
                                                                v214 = 8;
                                                                v215 = v233;
                                                                if (8 >= ((int)v233)) {
                                                                    h_.b = v71;
                                                                    v207 = new ConcurrentHashMap();
                                                                    if (v207 != 0) {
                                                                        if (v207 == 0) {
                                                                            // goto LABEL_235;
                                                                        }
                                                                        super.<init>();
                                                                        h_.c = v207;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v157 == 255) {
                                                                    // goto LABEL_187;
                                                                }
                                                                ++v157;
                                                            }
                                                            // label LABEL_187:
                                                            v215 = 8;
                                                            v116 = 8 + 8;
                                                            v216.m256i_i32[0] = v116;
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
                                                            if (((int)(NativeSupport.raw(41390, v235))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v175 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v235 = v175.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v177 = NewGlobalRef(v235);
                                                                v174 = sub_46EF4360ED20(env, 41390, v177);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v214 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v214 = v214.getBytes(v174);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v215 = v109;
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
                                                            v180 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[0] = *(v180 + v216.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v214, v180, 2);
                                                            v216.m256i_i64[0] = ((long)v216.m256i_u32[0]) << 56;
                                                            v216.m256i_i64[1] = v214;
                                                            v216.m256i_i32[4] = 1;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v182 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v182 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v182, 2);
                                                            v216.m256i_i64[2] = 2;
                                                            v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 48;
                                                            v216.m256i_i64[1] = v214;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v184 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v184 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v184, 2);
                                                            v216.m256i_i64[2] = 3;
                                                            v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 40;
                                                            v216.m256i_i64[1] = v214;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v186 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v186 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v186, 2);
                                                            v216.m256i_i64[2] = 4;
                                                            v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 32;
                                                            v216.m256i_i64[1] = v214;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v188 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v188 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v188, 2);
                                                            v216.m256i_i64[2] = 5;
                                                            v216.m256i_i64[0] = (int)(v216.m256i_i32[2] << 24);
                                                            v216.m256i_i64[1] = v214;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v190 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v190 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v190, 2);
                                                            v216.m256i_i64[2] = 6;
                                                            v216.m256i_i64[0] = v216.m256i_u8[8] << 16;
                                                            v216.m256i_i64[1] = v214;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v192 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v192 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v192, 2);
                                                            v216.m256i_i64[2] = 7;
                                                            v216.m256i_i64[0] = (int)(v216.m256i_i16[4] << 8);
                                                            v216.m256i_i64[1] = v214;
                                                            if ((v216.m256i_i32[4] >= v214.length) || (v216.m256i_i32[4] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v194 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v194 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v194, 2);
                                                            *v216.m256i_i8 = v216.m256i_u8[8] | ((int)v216.m256i_u64[0]);
                                                            *(v216.m256i_u64[1]) = *v216.m256i_i8;
                                                            v216.m256i_i64[0] = v216.m256i_i64[2];
                                                            v216.m256i_i32[2] = 8;
                                                            v216.m256i_i64[1] = new byte[8];
                                                            v109 = v109 + 1;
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
