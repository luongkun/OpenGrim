package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/C0w
public class C0w {

    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public C0w() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef36d00a20  (()Ljava/lang/String;)
    // lift confidence: high
    public static String r() {
            long v8;

        v8 = C0w.Y();
            return v8 = ns.x(v8);
    }

    // native EA: 0x46ef36d00b80  (()Ljava/lang/String;)
    // lift confidence: low
    public static String V() {
            long v6;
            long v8;
            long v13;
            long v14;
            long v18;
            int v20;
            long v22;
            long v27;
            long v28;
            long v32;
            long v34;
            long v38;
            long v39;
            long v51;
            long v53;
            long v60;
            long v68;
            long v74;
            long v77;
            long v79;
            long v85;
            long v87;
            long v89;
            long v92;
            long v97;
            long v103;
            long v109;
            long v112;
            long v114;
            long v118;
            long v121;
            long v127;
            long v128;
            long v133;
            long v135;
            long v141;
            long v146;
            long v149;
            long v157;
            long v159;
            long v165;
            long v171;
            long v173;
            long v175;

        v6 = C0w.a ^ 0x786D24A630E2;
        if (((int)(NativeSupport.raw(93085, v171))) == 0) {
            v51 = Object.lookup();
            return null;
            v53 = new Class[3];
            v53[0] = MethodHandles.Lookup.class;
            v53[1] = String.class;
            v53[2] = MethodType.class;
            v60 = MethodType.methodType();
            v51.findStatic();
            v68 = new Class[2];
            v74 = GetStaticObjectField(Long.class);
            v68[0] = v74;
            v68[1] = Long.TYPE;
            v77 = MethodType.methodType();
            v79 = new Object[3];
            v79[0] = v51;
            v79[1] = "H";
            v79[2] = v77;
            v171 = InternalUtil.invokeMethodHandle();
            v171 = InternalUtil.spreadOf();
            v85 = NewGlobalRef(v171);
            v171 = sub_46EF4360ED20(a1, 93085, v85);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v20 = v18.booleanValue();
        v175 = v20;
        if (((int)(NativeSupport.raw(93086, v171))) == 0) {
            v87 = Object.lookup();
            return null;
            v89 = new Class[3];
            v92 = env;
            NativeSupport.raw(a1, v89, 0, MethodHandles.Lookup.class);
            v89[1] = String.class;
            v89[2] = MethodType.class;
            v97 = MethodType.methodType();
            v173 = v87.findStatic();
            return null;
            v103 = new Class[2];
            v109 = GetStaticObjectField(Long.class);
            v103[0] = v109;
            v103[1] = Long.TYPE;
            v112 = MethodType.methodType();
            v114 = new Object[3];
            v114[0] = v87;
            v114[1] = "H";
            v114[2] = v112;
            v171 = InternalUtil.invokeMethodHandle();
            v171 = InternalUtil.spreadOf();
            v118 = NewGlobalRef(v171);
            v171 = sub_46EF4360ED20(a1, 93086, v118);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v32 = InternalUtil.invokeSpread();
        if (v32 != 0) {
            v34 = v32.u();
            if ((v20 == 0) || (v34 != 0)) {
                if (((int)(NativeSupport.raw(93088, v171))) == 0) {
                    v133 = Object.lookup();
                    return null;
                    v135 = new Class[3];
                    v135[0] = MethodHandles.Lookup.class;
                    v135[1] = String.class;
                    v135[2] = MethodType.class;
                    v141 = MethodType.methodType();
                    return null;
                    v133.findStatic();
                    return null;
                    v146 = new Class[3];
                    v149 = env;
                    NativeSupport.raw(a1, v146, 0, Object.class);
                    v146[1] = Long.TYPE;
                    v146[2] = Long.TYPE;
                    v157 = MethodType.methodType();
                    v159 = new Object[3];
                    v159[0] = v133;
                    v159[1] = "y";
                    v159[2] = v157;
                    v171 = InternalUtil.invokeMethodHandle();
                    v171 = InternalUtil.spreadOf();
                    v165 = NewGlobalRef(v171);
                    v171 = sub_46EF4360ED20(a1, 93088, v165);
                }
                v121 = new Object[3];
                v121[0] = v34;
                v127 = Long.valueOf();
                v121[1] = v127;
                v128 = Long.valueOf();
                v121[2] = v128;
                v39 = InternalUtil.invokeSpread();
            } else {
                v38 = new C0E();
                if (v38 == 0) {
                    return null;
                }
                super.<init>();
            }
            v175 = C0w.Y();
            v175 = f1.E(v175);
            v175 = ns.x(v175);
        }
    }

    // native EA: 0x46ef36d02970  (()La/C0E;)
    // lift confidence: low
    public static C0E Y() {
        // assembly fallback; JNI calls observed: AllocObject x1, CallStaticObjectMethodA x9, CallStaticVoidMethodA x1, CallVoidMethodA x4, ExceptionCheck x173, ExceptionClear x7, ExceptionOccurred x13, GetStaticLongField x1, GetStaticObjectField x32, IsInstanceOf x7, NewGlobalRef x14, NewObjectArray x59, NewStringUTF x28, PopLocalFrame x2, SetObjectArrayElement x156, Throw x3, ThrowNew x4
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef36d0bcc0  (([Ljava/lang/Object;)La/C0E;)
    // lift confidence: low
    private static C0E d(Object[] arg0) {
            byte v10;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            long v37;
            long v41;
            long v43;
            long v50;
            long v58;
            long v66;
            long v68;
            long v74;
            long v77;
            long v78;
            long v82;
            long v86;
            long v90;
            long v92;
            long v98;
            long v99;
            long v103;
            long v109;
            long v113;
            long v117;
            long v121;
            long v126;
            long v128;
            byte v130;
            long v132;
            long v133;
            long v137;
            long v138;
            long v144;
            long v145;
            long v149;
            long v151;
            long v152;
            long v154;
            long v155;
            long v158;
            long v163;
            long v164;
            long v168;
            long v169;
            long v173;
            long v175;
            long v182;
            long v187;
            long v196;
            long v198;
            long v204;
            long v206;
            long v208;
            long v215;
            long v217;
            long v221;
            long v225;
            long v226;
            long v230;
            long v232;
            long v234;
            long v240;
            long v242;
            long v249;
            long v256;
            long v257;
            long v262;
            long v264;
            long v267;
            long v268;
            long v270;
            long v272;
            long v279;
            long v284;
            long v289;
            long v295;
            long v297;
            long v303;
            long v306;
            long v308;
            long v314;
            long v322;
            long v328;
            long v331;
            long v333;
            long v339;
            long v341;
            long v347;
            long v352;
            long v354;
            long v361;
            long v366;
            long v376;
            long v378;
            long v384;
            long v386;
            long v390;
            long v394;
            long v397;
            long v399;
            long v401;
            long v407;
            long v412;
            long v421;
            long v423;
            long v427;
            long v429;
            long v434;
            long v435;
            long v439;
            long v446;
            long v447;
            long v457;
            long v458;
            long v459;
            long v460;
            long v463;
            long v464;

        v460 = 1;
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_179;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // label LABEL_38:
            // goto LABEL_179;
        }
        if (arg0[1] == 0) {
            // goto LABEL_178;
        }
        v459 = arg0[1].longValue();
        v460 = 0;
        if (arg0 == 0) {
            // goto LABEL_178;
        }
        if ((((int)v460) >= arg0.length) || (((int)v460) < 0)) {
            // goto LABEL_3;
        }
        v459 = arg0[v460];
        if ((v459 instanceof xC) == 0) {
            // goto LABEL_38;
        }
        v21 = C0w.a ^ v459;
        if (((int)(NativeSupport.raw(93091, v457))) == 0) {
            v41 = Object.lookup();
            return null;
            v43 = new Class[3];
            v43[0] = MethodHandles.Lookup.class;
            v43[1] = String.class;
            v43[2] = MethodType.class;
            v50 = MethodType.methodType();
            v41.findStatic();
            v58 = new Class[2];
            v58[0] = Long.TYPE;
            v58[1] = Long.TYPE;
            v66 = MethodType.methodType();
            v68 = new Object[3];
            v68[0] = v41;
            v68[1] = "H";
            v68[2] = v66;
            v457 = InternalUtil.invokeMethodHandle();
            v457 = InternalUtil.spreadOf();
            v74 = NewGlobalRef(v457);
            v457 = sub_46EF4360ED20(a1, 93091, v74);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        v458 = (int)(v33.booleanValue());
        v37 = new C0E();
        if (v37 == 0) {
            return null;
        }
        if (v37 == 0) {
            // goto LABEL_178;
        }
        super.<init>();
        if (((int)v458) != 0) {
            return null;
        }
        if (xC.class == 0) {
            v126 = NativeSupport.exceptionOccurred();
            v128 = env;
            if ((NativeSupport.raw(a1, v126, Pl.class)) == 0) {
                v130 = v126 instanceof Pl;
                // goto LABEL_164;
            }
            // goto LABEL_135;
            // label LABEL_149:
            NativeSupport.raw(a1);
            // goto LABEL_150;
        }
        if (self.h == 0) {
            // goto LABEL_132;
        }
        if (v459 == 0) {
            v132 = env;
            if (NullPointerException.class == 0) {
                v133 = NativeSupport.raw(a1);
                // label LABEL_133:
                v128 = env;
                if ((NativeSupport.raw(a1, v133, Pl.class)) == 0) {
                    if ((v133 instanceof Pl) == 0) {
                        // goto LABEL_183;
                    }
                    // goto LABEL_165;
                }
                // label LABEL_135:
                if (((int)(NativeSupport.raw(93092, v457))) != 0) {
                    // label LABEL_136:
                    v137 = env;
                    if (Object.class != 0) {
                        v138 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v138[0] = v133;
                        v144 = Long.valueOf();
                        v138[1] = v144;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_154;
                        }
                        v145 = Long.valueOf();
                        v138[2] = v145;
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
                        v149 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_154;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_154;
                        }
                        if (v149 != 0) {
                            Throw();
                            // goto LABEL_154;
                        }
                        // goto LABEL_291;
                        v155 = NativeSupport.exceptionOccurred();
                    } else {
                        v155 = NativeSupport.raw(a1);
                    }
                    v154 = env;
                    if (Pl.class == 0) {
                        // label LABEL_182:
                        NativeSupport.raw(a1);
                        // goto LABEL_183;
                    }
                    v130 = NativeSupport.raw(a1, v155, Pl.class);
                    // label LABEL_164:
                    if (v130 != 0) {
                        // label LABEL_165:
                        // label LABEL_166:
                        if (((int)(NativeSupport.raw(93100, v457))) == 0) {
                            v173 = Object.lookup();
                            return null;
                            v175 = new Class[3];
                            v175[0] = MethodHandles.Lookup.class;
                            v175[1] = String.class;
                            v175[2] = MethodType.class;
                            v182 = MethodType.methodType();
                            return null;
                            v173.findStatic();
                            return null;
                            v187 = new Class[3];
                            v187[0] = Object.class;
                            v187[1] = Long.TYPE;
                            v187[2] = Long.TYPE;
                            v196 = MethodType.methodType();
                            v198 = new Object[3];
                            v198[0] = v173;
                            v198[1] = "H";
                            v198[2] = v196;
                            v457 = InternalUtil.invokeMethodHandle();
                            v457 = InternalUtil.spreadOf();
                            v204 = NewGlobalRef(v457);
                            v457 = sub_46EF4360ED20(a1, 93100, v204);
                        }
                        v158 = new Object[3];
                        v158[0] = v155;
                        v163 = Long.valueOf();
                        v158[1] = v163;
                        v164 = Long.valueOf();
                        v158[2] = v164;
                        v168 = InternalUtil.invokeSpread();
                        if (v168 == 0) {
                            // goto LABEL_178;
                        }
                        v169 = env;
                        // label LABEL_184:
                        NativeSupport.raw(a1);
                        return null;
                    }
                    // label LABEL_183:
                    v169 = env;
                    // goto LABEL_184;
                }
                if (Object.class == 0) {
                    // goto LABEL_154;
                }
                if (lookup == 0) {
                    // goto LABEL_154;
                }
                v151 = Object.lookup();
                // goto LABEL_154;
                v77 = env;
                if (Class.class == 0) {
                    // goto LABEL_324;
                }
                v242 = NativeSupport.raw(a1, 3, Class.class, 0);
                v77 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_324;
                }
                NativeSupport.raw(a1, v242, 0, MethodHandles.Lookup.class);
                v77 = env;
                if (String.class == 0) {
                    // goto LABEL_324;
                }
                NativeSupport.raw(a1, v242, 1, String.class);
                v77 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_324;
                }
                NativeSupport.raw(a1, v242, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_154;
                }
                v249 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_154;
                }
                // goto LABEL_154;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_154;
                }
                v217 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_325;
                }
                v447 = NativeSupport.raw(a1, aBxes);
                v151.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_154;
                }
                v256 = env;
                v257 = NativeSupport.raw(a1, 3, Class.class, 0, v447, v249, MethodHandles.Lookup.class, v457);
                v256 = env;
                NativeSupport.raw(a1, v257, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_261;
                }
                v262 = env;
                if (Long.TYPE == 0) {
                    v268 = NativeSupport.raw(a1);
                    // goto LABEL_335;
                }
                v264 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v257[1] = v264;
                v257[2] = Long.TYPE;
                // label LABEL_261:
                // label LABEL_335:
                if ((v268 instanceof Pl) == 0) {
                    v169 = env;
                    // goto LABEL_184;
                }
                // goto LABEL_166;
                v256 = env;
                v341 = NativeSupport.raw(a1, 3, Object.class, 0, v257);
                v341[0] = v151;
                v341[1] = "H";
                v341[2] = v267;
                v457 = InternalUtil.invokeMethodHandle();
                v457 = InternalUtil.spreadOf();
                v347 = NewGlobalRef(v457);
                v457 = sub_46EF4360ED20(a1, 93092, v347);
                // goto LABEL_136;
                // goto LABEL_261;
                v268 = NativeSupport.raw(a1);
                // goto LABEL_335;
                NativeSupport.exceptionOccurred();
                // label LABEL_150:
                // goto LABEL_183;
                // goto LABEL_149;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_132:
            v133 = NativeSupport.exceptionOccurred();
            // goto LABEL_133;
        }
        v458 = (int)(v268.h());
        if (NativeSupport.hasException()) {
            // goto LABEL_132;
        }
        if (((int)v458) == 0) {
            // goto LABEL_107;
        }
        v459 = 31051;
        v460 = v21 ^ 0x6134739EB40128BF;
        if (((int)(NativeSupport.raw(93095, v457))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_154;
            }
            if (lookup == 0) {
                // goto LABEL_154;
            }
            v206 = Object.lookup();
            // goto LABEL_154;
            v77 = env;
            if (Class.class == 0) {
                // goto LABEL_324;
            }
            v208 = NativeSupport.raw(a1, 3, Class.class, 0);
            v77 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_324;
            }
            NativeSupport.raw(a1, v208, 0, MethodHandles.Lookup.class);
            v77 = env;
            if (String.class == 0) {
                // goto LABEL_324;
            }
            NativeSupport.raw(a1, v208, 1, String.class);
            v77 = env;
            if (MethodType.class == 0) {
                // goto LABEL_324;
            }
            NativeSupport.raw(a1, v208, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_154;
            }
            v215 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_154;
            }
            // goto LABEL_154;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_154;
            }
            v217 = env;
            if (self.findStatic == 0) {
                // goto LABEL_325;
            }
            v446 = NativeSupport.raw(a1, "a");
            v463 = v206.findStatic();
            // goto LABEL_154;
            v77 = env;
            if (Class.class == 0) {
                // goto LABEL_324;
            }
            v221 = NativeSupport.raw(a1, 2, Class.class, 0, v446, v215, MethodHandles.Lookup.class, v457);
            if (Integer.class == 0) {
                // goto LABEL_154;
            }
            v225 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_326;
            }
            v226 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v221[0] = v226;
            if (Long.class == 0) {
                // goto LABEL_154;
            }
            v225 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_326;
            }
            v230 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v221[1] = v230;
            if (MethodType.class == 0) {
                // goto LABEL_154;
            }
            v232 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_154;
            }
            v77 = env;
            if (Object.class == 0) {
                // goto LABEL_324;
            }
            v234 = NativeSupport.raw(a1, 3, Object.class, 0, v221);
            v234[0] = v206;
            v234[1] = "c";
            v234[2] = v232;
            if (InternalUtil.class == 0) {
                // goto LABEL_154;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_154;
            }
            v457 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_154;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_154;
            }
            v457 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_154;
            }
            v240 = NewGlobalRef(v457);
            v457 = sub_46EF4360ED20(a1, 93095, v240);
        }
        v77 = env;
        if (Object.class == 0) {
            // goto LABEL_324;
        }
        v78 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_154;
        }
        if (Integer.class == 0) {
            // goto LABEL_154;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_154;
        }
        v82 = Integer.valueOf();
        v78[0] = v82;
        if (NativeSupport.hasException()) {
            // goto LABEL_154;
        }
        if (Long.class == 0) {
            // goto LABEL_154;
        }
        if (Long.class == 0) {
            // goto LABEL_154;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_154;
        }
        v86 = Long.valueOf();
        v78[1] = v86;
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
        v90 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_154;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_154;
        }
        if (((int)(NativeSupport.raw(93099, v457))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_154;
            }
            if (lookup == 0) {
                // goto LABEL_154;
            }
            v306 = Object.lookup();
            // goto LABEL_154;
            v77 = env;
            if (Class.class == 0) {
                // goto LABEL_324;
            }
            v308 = NativeSupport.raw(a1, 3, Class.class, 0);
            v77 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_324;
            }
            NativeSupport.raw(a1, v308, 0, MethodHandles.Lookup.class);
            v77 = env;
            if (String.class == 0) {
                // goto LABEL_324;
            }
            NativeSupport.raw(a1, v308, 1, String.class);
            v77 = env;
            if (MethodType.class == 0) {
                // goto LABEL_324;
            }
            NativeSupport.raw(a1, v308, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_154;
            }
            v314 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_154;
            }
            // goto LABEL_154;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_154;
            }
            v217 = env;
            NativeSupport.raw(a1, aBxes);
            v463 = v306.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_154;
            }
            if (Boolean.class == 0) {
                // goto LABEL_154;
            }
            v225 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_326;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v77 = env;
            if (Class.class == 0) {
                // goto LABEL_324;
            }
            v322 = NativeSupport.raw(a1, 3, Class.class, 0);
            v77 = env;
            if (Object.class == 0) {
                // goto LABEL_324;
            }
            NativeSupport.raw(a1, v322, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_154;
            }
            v225 = env;
            if (Long.TYPE == 0) {
                // label LABEL_326:
                v152 = NativeSupport.raw(a1);
                // label LABEL_155:
                v154 = env;
                if ((NativeSupport.raw(a1, v152, Pl.class)) == 0) {
                    // goto LABEL_183;
                }
                // goto LABEL_165;
                // goto LABEL_182;
            }
            v328 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v322[1] = v328;
            v322[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_154;
            }
            v331 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_154;
            }
            v77 = env;
            v333 = NativeSupport.raw(a1, 3, Object.class, 0, v322, v314);
            v333[0] = v306;
            v333[1] = "y";
            v333[2] = v331;
            if (InternalUtil.class == 0) {
                // goto LABEL_154;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_154;
            }
            v457 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_154;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_154;
            }
            v457 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_154;
            }
            v339 = NewGlobalRef(v457);
            v457 = sub_46EF4360ED20(a1, 93099, v339);
            // goto LABEL_88;
            // label LABEL_324:
            v152 = NativeSupport.raw(a1);
            // goto LABEL_155;
            // label LABEL_325:
            v152 = NativeSupport.raw(a1);
            // goto LABEL_155;
        }
        // label LABEL_88:
        v77 = env;
        if (Object.class == 0) {
            // goto LABEL_324;
        }
        v92 = NativeSupport.raw(a1, 3, Object.class, 0, v78);
        v92[0] = v459;
        if (Long.class == 0) {
            // goto LABEL_154;
        }
        if (Long.class == 0) {
            // goto LABEL_154;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_154;
        }
        v98 = Long.valueOf();
        v92[1] = v98;
        if (NativeSupport.hasException()) {
            // goto LABEL_154;
        }
        v99 = Long.valueOf();
        v92[2] = v99;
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
        v103 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_154;
        }
        if (Boolean.class == 0) {
            // goto LABEL_154;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_154;
        }
        v460 = (int)(v103.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_154;
        }
        v77 = env;
        if (Boolean.valueOf == 0) {
            // goto LABEL_324;
        }
        v460 = NativeSupport.raw(a1, Boolean.class, Boolean.valueOf, v460);
        if (NativeSupport.hasException()) {
            // goto LABEL_154;
        }
        if (C0E.class == 0) {
            // goto LABEL_154;
        }
        if (self.z == 0) {
            // goto LABEL_154;
        }
        if (v37 == 0) {
            // label LABEL_291:
            v225 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_154;
            // goto LABEL_326;
        }
        v37.z(v90);
        if (NativeSupport.hasException()) {
            // label LABEL_154:
            v152 = NativeSupport.exceptionOccurred();
            // goto LABEL_155;
        }
        // label LABEL_107:
        v459 = 12498;
        v460 = v21 ^ 0x4BD6543AF16AE123;
        if (((int)(NativeSupport.raw(93101, v457))) == 0) {
            v270 = Object.lookup();
            return null;
            v272 = new Class[3];
            v272[0] = MethodHandles.Lookup.class;
            v272[1] = String.class;
            v272[2] = MethodType.class;
            v279 = MethodType.methodType();
            return null;
            v463 = v270.findStatic();
            return null;
            v284 = new Class[2];
            v289 = env;
            NativeSupport.raw(a1, v284, 0, Integer.TYPE);
            v284[1] = Long.TYPE;
            v295 = MethodType.methodType();
            v297 = new Object[3];
            v297[0] = v270;
            v297[1] = "c";
            v297[2] = v295;
            v457 = InternalUtil.invokeMethodHandle();
            v457 = InternalUtil.spreadOf();
            v303 = NewGlobalRef(v457);
            v457 = sub_46EF4360ED20(a1, 93101, v303);
        }
        v109 = new Object[2];
        v113 = Integer.valueOf();
        v109[0] = v113;
        v117 = Long.valueOf();
        v109[1] = v117;
        v121 = InternalUtil.invokeSpread();
        if (v459 == 0) {
            // goto LABEL_178;
        }
        v460 = v459.A();
        v460 = Xf.d(v460);
        if (v37 != 0) {
            v37.w(v121);
            v459 = 27782;
            v460 = v21 ^ 0x38C900799C993D71;
            if (((int)(NativeSupport.raw(93102, v457))) == 0) {
                v352 = Object.lookup();
                return null;
                v354 = new Class[3];
                v354[0] = MethodHandles.Lookup.class;
                v354[1] = String.class;
                v354[2] = MethodType.class;
                v361 = MethodType.methodType();
                return null;
                v463 = v352.findStatic();
                return null;
                v366 = new Class[2];
                v366[0] = Integer.TYPE;
                v366[1] = Long.TYPE;
                v376 = MethodType.methodType();
                v378 = new Object[3];
                v378[0] = v352;
                v378[1] = "c";
                v378[2] = v376;
                v457 = InternalUtil.invokeMethodHandle();
                v457 = InternalUtil.spreadOf();
                v384 = NewGlobalRef(v457);
                v457 = sub_46EF4360ED20(a1, 93102, v384);
            }
            v386 = new Object[2];
            v390 = Integer.valueOf();
            v386[0] = v390;
            v394 = Long.valueOf();
            v386[1] = v394;
            v397 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(93103, v457))) == 0) {
                v399 = Object.lookup();
                return null;
                v401 = new Class[3];
                v401[0] = MethodHandles.Lookup.class;
                v401[1] = String.class;
                v401[2] = MethodType.class;
                v407 = MethodType.methodType();
                return null;
                v464 = v399.findStatic();
                return null;
                v412 = new Class[3];
                v412[0] = Object.class;
                v412[1] = Long.TYPE;
                v412[2] = Long.TYPE;
                v421 = MethodType.methodType();
                v423 = new Object[3];
                v423[0] = v399;
                v423[1] = "y";
                v423[2] = v421;
                v457 = InternalUtil.invokeMethodHandle();
                v457 = InternalUtil.spreadOf();
                v427 = NewGlobalRef(v457);
                v457 = sub_46EF4360ED20(a1, 93103, v427);
            }
            v429 = new Object[3];
            v429[0] = v459;
            v434 = Long.valueOf();
            v429[1] = v434;
            v435 = Long.valueOf();
            v429[2] = v435;
            v439 = InternalUtil.invokeSpread();
            v460 = gO.b(v439);
            if (v37 != 0) {
                v37.w(v397);
                return null;
            }
        }
        // label LABEL_180:
    }

    // native EA: 0x46ef36d11070  (([Ljava/lang/Object;)La/C0E;)
    // lift confidence: low
    private static C0E U(Object[] arg0) {
            byte v12;
            long v19;
            long v22;
            long v25;
            long v29;
            long v33;
            long v37;
            long v39;
            long v44;
            long v45;
            long v49;
            long v55;
            long v59;
            long v63;
            long v67;
            long v69;
            long v71;
            long v77;
            long v83;
            long v92;
            long v94;
            long v98;
            long v100;
            long v105;
            long v106;
            long v110;
            long v117;
            long v119;
            long v126;
            long v131;
            long v141;
            long v143;
            long v149;
            long v151;
            long v153;
            long v160;
            long v168;
            long v171;
            long v180;
            long v182;
            long v186;
            long v188;
            long v190;
            long v196;
            long v201;
            long v211;
            long v213;
            long v219;
            long v228;
            long v230;
            long v231;
            long v234;
            long v235;

        v231 = 1;
        if (arg0 == 0) {
            // label LABEL_107:
            // goto LABEL_108;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_108;
        }
        if ((arg0[1] instanceof UI) == 0) {
            // label LABEL_112:
            // label LABEL_108:
            // goto LABEL_109;
        }
        v231 = 0;
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v12 = arg0[0] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_112;
        }
        if (arg0[0] == 0) {
            // goto LABEL_107;
        }
        v230 = arg0[0].longValue();
        v19 = C0w.a ^ v230;
        v22 = new C0E();
        if (v22 == 0) {
            return null;
        }
        if (v22 == 0) {
            // goto LABEL_107;
        }
        super.<init>();
        v230 = 31051;
        v231 = v19 ^ 0x61346CE2A34A441B;
        if (((int)(NativeSupport.raw(93107, v228))) == 0) {
            v117 = Object.lookup();
            return null;
            v119 = new Class[3];
            v119[0] = MethodHandles.Lookup.class;
            v119[1] = String.class;
            v119[2] = MethodType.class;
            v126 = MethodType.methodType();
            return null;
            v117.findStatic();
            return null;
            v131 = new Class[2];
            v131[0] = Integer.TYPE;
            v131[1] = Long.TYPE;
            v141 = MethodType.methodType();
            v143 = new Object[3];
            v143[0] = v117;
            v143[1] = "c";
            v143[2] = v141;
            v228 = InternalUtil.invokeMethodHandle();
            v228 = InternalUtil.spreadOf();
            v149 = NewGlobalRef(v228);
            v228 = sub_46EF4360ED20(a1, 93107, v149);
        }
        v25 = new Object[2];
        v29 = Integer.valueOf();
        v25[0] = v29;
        v33 = Long.valueOf();
        v25[1] = v33;
        v37 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(93108, v228))) == 0) {
            v151 = Object.lookup();
            return null;
            v153 = new Class[3];
            v153[0] = MethodHandles.Lookup.class;
            v153[1] = String.class;
            v153[2] = MethodType.class;
            v160 = MethodType.methodType();
            return null;
            v151.findStatic();
            v168 = new Class[3];
            v171 = env;
            NativeSupport.raw(a1, v168, 0, Object.class);
            v168[1] = Long.TYPE;
            v168[2] = Long.TYPE;
            v180 = MethodType.methodType();
            v182 = new Object[3];
            v182[0] = v151;
            v182[1] = "y";
            v182[2] = v180;
            v228 = InternalUtil.invokeMethodHandle();
            v228 = InternalUtil.spreadOf();
            v186 = NewGlobalRef(v228);
            v228 = sub_46EF4360ED20(a1, 93108, v186);
        }
        v39 = new Object[3];
        v39[0] = arg0[1];
        v44 = Long.valueOf();
        v39[1] = v44;
        v45 = Long.valueOf();
        v39[2] = v45;
        v49 = InternalUtil.invokeSpread();
        v231 = (int)(v49.booleanValue());
        v231 = Boolean.valueOf(v231);
        if (v22 == 0) {
            // goto LABEL_107;
        }
        v22.z(v37);
        v230 = 27782;
        v231 = v19 ^ 0x38C91F058BD251D5;
        if (((int)(NativeSupport.raw(93109, v228))) == 0) {
            v188 = Object.lookup();
            return null;
            v190 = new Class[3];
            v190[0] = MethodHandles.Lookup.class;
            v190[1] = String.class;
            v190[2] = MethodType.class;
            v196 = MethodType.methodType();
            return null;
            v234 = v188.findStatic();
            return null;
            v201 = new Class[2];
            v201[0] = Integer.TYPE;
            v201[1] = Long.TYPE;
            v211 = MethodType.methodType();
            v213 = new Object[3];
            v213[0] = v188;
            v213[1] = "c";
            v213[2] = v211;
            v228 = InternalUtil.invokeMethodHandle();
            v228 = InternalUtil.spreadOf();
            v219 = NewGlobalRef(v228);
            v228 = sub_46EF4360ED20(a1, 93109, v219);
        }
        v55 = new Object[2];
        v59 = Integer.valueOf();
        v55[0] = v59;
        v63 = Long.valueOf();
        v55[1] = v63;
        v67 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(93110, v228))) == 0) {
            v69 = Object.lookup();
            return null;
            v71 = new Class[3];
            v71[0] = MethodHandles.Lookup.class;
            v71[1] = String.class;
            v71[2] = MethodType.class;
            v77 = MethodType.methodType();
            return null;
            v235 = v69.findStatic();
            return null;
            v83 = new Class[3];
            v83[0] = Object.class;
            v83[1] = Long.TYPE;
            v83[2] = Long.TYPE;
            v92 = MethodType.methodType();
            v94 = new Object[3];
            v94[0] = v69;
            v94[1] = "y";
            v94[2] = v92;
            v228 = InternalUtil.invokeMethodHandle();
            v228 = InternalUtil.spreadOf();
            v98 = NewGlobalRef(v228);
            v228 = sub_46EF4360ED20(a1, 93110, v98);
        }
        v100 = new Object[3];
        v100[0] = arg0[1];
        v105 = Long.valueOf();
        v100[1] = v105;
        v106 = Long.valueOf();
        v100[2] = v106;
        v110 = InternalUtil.invokeSpread();
        v231 = gO.b(v110);
        if (v22 != 0) {
            v22.w(v67);
            return null;
        }
        // label LABEL_109:
    }

    // native EA: 0x46ef36d13a40  (([Ljava/lang/Object;)La/C0E;)
    // lift confidence: low
    private static C0E u(Object[] arg0) {
            byte v12;
            long v19;
            long v22;
            long v25;
            long v29;
            long v33;
            long v37;
            long v39;
            long v44;
            long v45;
            long v49;
            long v55;
            long v59;
            long v63;
            long v67;
            long v69;
            long v71;
            long v77;
            long v83;
            long v92;
            long v94;
            long v98;
            long v100;
            long v105;
            long v106;
            long v110;
            long v117;
            long v119;
            long v126;
            long v131;
            long v141;
            long v143;
            long v149;
            long v151;
            long v153;
            long v160;
            long v165;
            long v168;
            long v176;
            long v178;
            long v182;
            long v184;
            long v186;
            long v192;
            long v197;
            long v207;
            long v209;
            long v215;
            long v224;
            long v226;
            long v227;
            long v231;
            long v232;

        v227 = 0;
        if (arg0 == 0) {
            // goto LABEL_108;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_109;
        }
        if ((arg0[0] instanceof Ly) == 0) {
            // label LABEL_8:
            // goto LABEL_109;
        }
        v227 = 1;
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v12 = arg0[1] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_8;
        }
        if (arg0[1] == 0) {
            // goto LABEL_108;
        }
        v226 = arg0[1].longValue();
        v19 = C0w.a ^ v226;
        v22 = new C0E();
        if (v22 == 0) {
            return null;
        }
        if (v22 == 0) {
            // goto LABEL_108;
        }
        super.<init>();
        v226 = 27812;
        v227 = v19 ^ 0x1BF9931D9B3788EE;
        if (((int)(NativeSupport.raw(93111, v224))) == 0) {
            v117 = Object.lookup();
            return null;
            v119 = new Class[3];
            v119[0] = MethodHandles.Lookup.class;
            v119[1] = String.class;
            v119[2] = MethodType.class;
            v126 = MethodType.methodType();
            return null;
            v117.findStatic();
            return null;
            v131 = new Class[2];
            v131[0] = Integer.TYPE;
            v131[1] = Long.TYPE;
            v141 = MethodType.methodType();
            v143 = new Object[3];
            v143[0] = v117;
            v143[1] = "c";
            v143[2] = v141;
            v224 = InternalUtil.invokeMethodHandle();
            v224 = InternalUtil.spreadOf();
            v149 = NewGlobalRef(v224);
            v224 = sub_46EF4360ED20(a1, 93111, v149);
        }
        v25 = new Object[2];
        v29 = Integer.valueOf();
        v25[0] = v29;
        v33 = Long.valueOf();
        v25[1] = v33;
        v37 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(93114, v224))) == 0) {
            v151 = Object.lookup();
            return null;
            v153 = new Class[3];
            v153[0] = MethodHandles.Lookup.class;
            v153[1] = String.class;
            v153[2] = MethodType.class;
            v160 = MethodType.methodType();
            return null;
            v151.findStatic();
            return null;
            v165 = new Class[3];
            v168 = env;
            NativeSupport.raw(a1, v165, 0, Object.class);
            v165[1] = Long.TYPE;
            v165[2] = Long.TYPE;
            v176 = MethodType.methodType();
            v178 = new Object[3];
            v178[0] = v151;
            v178[1] = "y";
            v178[2] = v176;
            v224 = InternalUtil.invokeMethodHandle();
            v224 = InternalUtil.spreadOf();
            v182 = NewGlobalRef(v224);
            v224 = sub_46EF4360ED20(a1, 93114, v182);
        }
        v39 = new Object[3];
        v39[0] = arg0[0];
        v44 = Long.valueOf();
        v39[1] = v44;
        v45 = Long.valueOf();
        v39[2] = v45;
        v49 = InternalUtil.invokeSpread();
        v227 = kd.Q(v49);
        if (v22 == 0) {
            // label LABEL_108:
            // label LABEL_109:
            return null;
        }
        v22.w(v37);
        v226 = 24548;
        v227 = v19 ^ 0x20BA4A09BB8FBBAA;
        if (((int)(NativeSupport.raw(93115, v224))) == 0) {
            v184 = Object.lookup();
            return null;
            v186 = new Class[3];
            v186[0] = MethodHandles.Lookup.class;
            v186[1] = String.class;
            v186[2] = MethodType.class;
            v192 = MethodType.methodType();
            return null;
            v232 = v184.findStatic();
            return null;
            v197 = new Class[2];
            v197[0] = Integer.TYPE;
            v197[1] = Long.TYPE;
            v207 = MethodType.methodType();
            v209 = new Object[3];
            v209[0] = v184;
            v209[1] = "c";
            v209[2] = v207;
            v224 = InternalUtil.invokeMethodHandle();
            v224 = InternalUtil.spreadOf();
            v215 = NewGlobalRef(v224);
            v224 = sub_46EF4360ED20(a1, 93115, v215);
        }
        v55 = new Object[2];
        v59 = Integer.valueOf();
        v55[0] = v59;
        v63 = Long.valueOf();
        v55[1] = v63;
        v67 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(93116, v224))) == 0) {
            v69 = Object.lookup();
            return null;
            v71 = new Class[3];
            v71[0] = MethodHandles.Lookup.class;
            v71[1] = String.class;
            v71[2] = MethodType.class;
            v77 = MethodType.methodType();
            return null;
            v231 = v69.findStatic();
            return null;
            v83 = new Class[3];
            v83[0] = Object.class;
            v83[1] = Long.TYPE;
            v83[2] = Long.TYPE;
            v92 = MethodType.methodType();
            v94 = new Object[3];
            v94[0] = v69;
            v94[1] = "y";
            v94[2] = v92;
            v224 = InternalUtil.invokeMethodHandle();
            v224 = InternalUtil.spreadOf();
            v98 = NewGlobalRef(v224);
            v224 = sub_46EF4360ED20(a1, 93116, v98);
        }
        v100 = new Object[3];
        v100[0] = arg0[0];
        v105 = Long.valueOf();
        v100[1] = v105;
        v106 = Long.valueOf();
        v100[2] = v106;
        v110 = InternalUtil.invokeSpread();
        v227 = kd.Q(v110);
        if (v22 != 0) {
            v22.w(v67);
            return null;
        }
        // goto LABEL_108;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef36d16330  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef36d16340  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef36d16ad0  ((IJ)Ljava/lang/String;)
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
            Object[] v133 = new Object[3];
            long v136;
            long v139;
            long v140;
            long v141;
            long v142;
            Object[] v157 = new Object[2];
            Object[] v159 = new Object[13];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x6B11;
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
        if (C0w.class == 0) {
            // goto LABEL_186;
        }
        if (C0w.c == 0) {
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
        if (C0w.c == 0) {
            // goto LABEL_183;
        }
        v129 = C0w.c.get(v9);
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
        if (C0w.class == 0) {
            // goto LABEL_23;
        }
        if (C0w.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (C0w.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, C0w.class, C0w.d);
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
        if (((int)(NativeSupport.raw(93119, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 93119, v84);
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
        if (((int)(NativeSupport.raw(93120, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 93120, v108);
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
            // goto LABEL_23;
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
                super.<init>(stack, IvParameterSpec.class);
                if (NativeSupport.hasException()) {
                    // goto LABEL_23;
                }
                if (v129 != 0) {
                    v129[(int)v130] = v77;
                    v41 = env;
                    v129 = NativeSupport.raw(a1, C0w.class, C0w.d);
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
                                    if ((((int)2) >= v129.length) || (((int)2) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (IvParameterSpec.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    v98 = v129[2] instanceof IvParameterSpec;
                                    if (v98 == 0) {
                                        // goto LABEL_190;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129.init(v130);
                                    v130 = v6;
                                    if (C0w.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= C0w.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(93125, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 93125, v112);
                                    }
                                    if (C0w.b[0] == 0) {
                                        break;
                                    }
                                    v129 = C0w.b[0].getBytes(v106);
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
                                    v129 = C0w.a(v129);
                                    if (C0w.c == 0) {
                                        break;
                                    }
                                    v129 = C0w.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(93124, v140))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                v56 = NativeSupport.newString(&0x300043002F0061);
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
                v30 = sub_46EF4360ED20(a1, 93124, v58);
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

    // native EA: 0x46ef36d187e0  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef36d188b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = C0w.a(v67);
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

    // native EA: 0x46ef36d19420  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_62:
            return null;
        }
        super.<init>(arg2);
        if (C0w.class == 0) {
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
        if (C0w.class == 0) {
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
        if (((int)(NativeSupport.raw(93121, v96))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v60 = NativeSupport.newString(&0x300043002F0061);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 93121, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(93122, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 93122, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(93123, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 93123, v82);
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
            super.<init>(v89, C0w.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef36d1a5e0  ((JJ)I)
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
        if (C0w.class == 0) {
            // goto LABEL_138;
        }
        if (C0w.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (C0w.f == 0) {
            // goto LABEL_135;
        }
        if (v6 >= C0w.f.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (C0w.f[0] != 0) {
            // goto LABEL_7;
        }
        if (C0w.class == 0) {
            // goto LABEL_138;
        }
        if (C0w.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (C0w.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= C0w.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((C0w.e[0] != 0) && ((C0w.e[0] instanceof String) != 0)) {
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
                    v62 = ((-24) + ((v5 >> 35) & 0x7F)) + ((((-24) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = C0w.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (C0w.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = C0w.e[0].toCharArray();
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
                        if (C0w.class == 0) {
                            break;
                        }
                        if (C0w.f == 0) {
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
                        if (C0w.f == 0) {
                            // goto LABEL_135;
                        }
                        C0w.f[(int)v6] = v50;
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

    // native EA: 0x46ef36d1b4a0  (()V)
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
            long v182;
            long v183;
            long v184;
            long v185;
            long v186;
            long v187;
            long v188;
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
            Object[] v279 = new Object[3];
            Object[] v281 = new Object[3];
            Object[] v283 = new Object[3];
            Object[] v285 = new Object[4];
            Object[] v287 = new Object[5];
            Object[] v290 = new Object[5];
            Object[] v293 = new Object[5];
            Object[] v295 = new Object[8];
            Object[] v298 = new Object[8];
            Object[] v301 = new Object[4];
            Object[] v302 = new Object[6];
            Object[] v303 = new Object[6];
            Object[] v304 = new Object[6];
            Object[] v305 = new Object[6];
            Object[] v306 = new Object[6];
            Object[] v307 = new Object[6];
            Object[] v308 = new Object[6];
            Object[] v309 = new Object[6];
            Object[] v310 = new Object[6];
            Object[] v311 = new Object[6];
            Object[] v312 = new Object[6];
            Object[] v313 = new Object[6];
            Object[] v314 = new Object[6];
            Object[] v315 = new Object[11];

        if (((int)(NativeSupport.raw(93126, v220))) != 0) {
            if (C0w.e != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x4A0025000A0056);
            v220 = v35.intern();
            v37 = NewGlobalRef(v220);
            v220 = sub_46EF4360ED20(env, 93126, v37);
            if (C0w.e != 0) {
                // label LABEL_7:
                C0w.e[0] = v220;
                if (((int)(NativeSupport.raw(93127, v219))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v39 = NativeSupport.newString(stack);
                    v219 = v39.intern();
                    v41 = NewGlobalRef(v219);
                    v219 = sub_46EF4360ED20(env, 93127, v41);
                }
                C0w.e[1] = v219;
                C0w.e[2] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(93128, v218))) != 0) {
                    if (C0w.f != 0) {
                        // label LABEL_20:
                        C0w.f[2] = v218;
                        if (((int)(NativeSupport.raw(93129, v217))) != 0) {
                        } else {
                            __rdtsc();
                            v45 = NativeSupport.newString(&0x2C006200320039);
                            v217 = v45.intern();
                            v47 = NewGlobalRef(v217);
                            v217 = sub_46EF4360ED20(env, 93129, v47);
                        }
                        C0w.e[3] = v217;
                        if (((int)(NativeSupport.raw(93130, v216))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v48 = NativeSupport.newString(stack);
                            v216 = v48.intern();
                            v50 = NewGlobalRef(v216);
                            v216 = sub_46EF4360ED20(env, 93130, v50);
                        }
                        C0w.e[4] = v216;
                        if (((int)(NativeSupport.raw(93131, v215))) != 0) {
                        } else {
                            __rdtsc();
                            v51 = NativeSupport.newString(&0x1D00180035007C);
                            v215 = v51.intern();
                            v53 = NewGlobalRef(v215);
                            v215 = sub_46EF4360ED20(env, 93131, v53);
                        }
                        C0w.e[5] = v215;
                        if (((int)(NativeSupport.raw(93132, v214))) != 0) {
                        } else {
                            __rdtsc();
                            v54 = NativeSupport.newString(&0x370010000D0062);
                            v214 = v54.intern();
                            v56 = NewGlobalRef(v214);
                            v214 = sub_46EF4360ED20(env, 93132, v56);
                        }
                        C0w.e[6] = v214;
                        if (((int)(NativeSupport.raw(93133, v213))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v57 = NativeSupport.newString(&0x2F000C003A0051);
                            v213 = v57.intern();
                            v59 = NewGlobalRef(v213);
                            v213 = sub_46EF4360ED20(env, 93133, v59);
                        }
                        C0w.e[7] = v213;
                        if (((int)(NativeSupport.raw(93134, v212))) != 0) {
                        } else {
                            __rdtsc();
                            v60 = NativeSupport.newString(&0xA006D005A0031);
                            v212 = v60.intern();
                            v62 = NewGlobalRef(v212);
                            v212 = sub_46EF4360ED20(env, 93134, v62);
                        }
                        C0w.e[8] = v212;
                        if (((int)(NativeSupport.raw(93135, v211))) != 0) {
                        } else {
                            __rdtsc();
                            v63 = NativeSupport.newString(&0x1B004E005D0040);
                            v211 = v63.intern();
                            v65 = NewGlobalRef(v211);
                            v211 = sub_46EF4360ED20(env, 93135, v65);
                        }
                        C0w.e[9] = v211;
                        if (((int)(NativeSupport.raw(93136, v210))) != 0) {
                        } else {
                            __rdtsc();
                            v66 = NativeSupport.newString(&0x2300210063002F);
                            v210 = v66.intern();
                            v68 = NewGlobalRef(v210);
                            v210 = sub_46EF4360ED20(env, 93136, v68);
                        }
                        C0w.e[10] = v210;
                        if (((int)(NativeSupport.raw(93137, v209))) != 0) {
                        } else {
                            __rdtsc();
                            v69 = NativeSupport.newString(&0x38005C00710011);
                            v209 = v69.intern();
                            v71 = NewGlobalRef(v209);
                            v209 = sub_46EF4360ED20(env, 93137, v71);
                        }
                        C0w.e[11] = v209;
                        C0w.e[12] = Void.TYPE;
                        if (((int)(NativeSupport.raw(93138, v208))) != 0) {
                            if (C0w.f != 0) {
                                // goto LABEL_57;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v72 = NativeSupport.newString(stack);
                            v208 = v72.intern();
                            v74 = NewGlobalRef(v208);
                            v208 = sub_46EF4360ED20(env, 93138, v74);
                            if (C0w.f != 0) {
                                // label LABEL_57:
                                C0w.f[12] = v208;
                                if (((int)(NativeSupport.raw(93139, v207))) != 0) {
                                } else {
                                    __rdtsc();
                                    v75 = NativeSupport.newString(&0x48003500560010);
                                    v207 = v75.intern();
                                    v77 = NewGlobalRef(v207);
                                    v207 = sub_46EF4360ED20(env, 93139, v77);
                                }
                                C0w.e[13] = v207;
                                if (((int)(NativeSupport.raw(93140, v206))) != 0) {
                                } else {
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&0x5E0036007F0045);
                                    v206 = v78.intern();
                                    v80 = NewGlobalRef(v206);
                                    v206 = sub_46EF4360ED20(env, 93140, v80);
                                }
                                C0w.e[14] = v206;
                                if (((int)(NativeSupport.raw(93141, v205))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0xB00120001000D);
                                    v205 = v81.intern();
                                    v83 = NewGlobalRef(v205);
                                    v205 = sub_46EF4360ED20(env, 93141, v83);
                                }
                                C0w.e[15] = v205;
                                if (((int)(NativeSupport.raw(93142, v204))) != 0) {
                                } else {
                                    __rdtsc();
                                    v85 = NativeSupport.newString(&0x42001D0020000B);
                                    v204 = v85.intern();
                                    v87 = NewGlobalRef(v204);
                                    v204 = sub_46EF4360ED20(env, 93142, v87);
                                }
                                C0w.e[16] = v204;
                                if (((int)(NativeSupport.raw(93143, v203))) != 0) {
                                } else {
                                    __rdtsc();
                                    v89 = NativeSupport.newString(&0x45004A003B0071);
                                    v203 = v89.intern();
                                    v91 = NewGlobalRef(v203);
                                    v203 = sub_46EF4360ED20(env, 93143, v91);
                                }
                                C0w.e[17] = v203;
                                if (((int)(NativeSupport.raw(93144, v202))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v93 = NativeSupport.newString(&0x37006500070079);
                                    v202 = v93.intern();
                                    v95 = NewGlobalRef(v202);
                                    v202 = sub_46EF4360ED20(env, 93144, v95);
                                }
                                C0w.e[18] = v202;
                                if (((int)(NativeSupport.raw(93145, v201))) != 0) {
                                } else {
                                    __rdtsc();
                                    v97 = NativeSupport.newString(&0x45006D004D003A);
                                    v201 = v97.intern();
                                    v99 = NewGlobalRef(v201);
                                    v201 = sub_46EF4360ED20(env, 93145, v99);
                                }
                                C0w.e[19] = v201;
                                if (((int)(NativeSupport.raw(93146, v200))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v101 = NativeSupport.newString(stack);
                                    v200 = v101.intern();
                                    v103 = NewGlobalRef(v200);
                                    v200 = sub_46EF4360ED20(env, 93146, v103);
                                }
                                C0w.e[20] = v200;
                                if (((int)(NativeSupport.raw(93148, v199))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v105 = NativeSupport.newString(stack);
                                    v199 = v105.intern();
                                    v107 = NewGlobalRef(v199);
                                    v199 = sub_46EF4360ED20(env, 93148, v107);
                                }
                                C0w.e[21] = v199;
                                if (((int)(NativeSupport.raw(93150, v198))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v109 = NativeSupport.newString(stack);
                                    v198 = v109.intern();
                                    v111 = NewGlobalRef(v198);
                                    v198 = sub_46EF4360ED20(env, 93150, v111);
                                }
                                C0w.e[22] = v198;
                                if (((int)(NativeSupport.raw(93151, v197))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v113 = NativeSupport.newString(stack);
                                    v197 = v113.intern();
                                    v115 = NewGlobalRef(v197);
                                    v197 = sub_46EF4360ED20(env, 93151, v115);
                                }
                                C0w.e[23] = v197;
                                if (((int)(NativeSupport.raw(93172, v196))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v117 = NativeSupport.newString(stack);
                                    v196 = v117.intern();
                                    v119 = NewGlobalRef(v196);
                                    v196 = sub_46EF4360ED20(env, 93172, v119);
                                }
                                C0w.e[24] = v196;
                                if (((int)(NativeSupport.raw(93173, v195))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v121 = NativeSupport.newString(stack);
                                    v195 = v121.intern();
                                    v123 = NewGlobalRef(v195);
                                    v195 = sub_46EF4360ED20(env, 93173, v123);
                                }
                                C0w.e[25] = v195;
                                if (((int)(NativeSupport.raw(93174, v194))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v125 = NativeSupport.newString(stack);
                                    v194 = v125.intern();
                                    v127 = NewGlobalRef(v194);
                                    v194 = sub_46EF4360ED20(env, 93174, v127);
                                }
                                C0w.e[26] = v194;
                                if (((int)(NativeSupport.raw(93175, v193))) != 0) {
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
                                    v129 = NativeSupport.newString(stack);
                                    v193 = v129.intern();
                                    v131 = NewGlobalRef(v193);
                                    v193 = sub_46EF4360ED20(env, 93175, v131);
                                }
                                C0w.e[27] = v193;
                                if (((int)(NativeSupport.raw(93176, v192))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v133 = NativeSupport.newString(stack);
                                    v192 = v133.intern();
                                    v135 = NewGlobalRef(v192);
                                    v192 = sub_46EF4360ED20(env, 93176, v135);
                                }
                                C0w.e[28] = v192;
                                if (((int)(NativeSupport.raw(93177, v191))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v137 = NativeSupport.newString(stack);
                                    v191 = v137.intern();
                                    v139 = NewGlobalRef(v191);
                                    v191 = sub_46EF4360ED20(env, 93177, v139);
                                }
                                C0w.e[29] = v191;
                                if (((int)(NativeSupport.raw(93178, v190))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v141 = NativeSupport.newString(stack);
                                    v190 = v141.intern();
                                    v143 = NewGlobalRef(v190);
                                    v190 = sub_46EF4360ED20(env, 93178, v143);
                                }
                                C0w.e[30] = v190;
                                if (((int)(NativeSupport.raw(93179, v189))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v145 = NativeSupport.newString(stack);
                                    v189 = v145.intern();
                                    v147 = NewGlobalRef(v189);
                                    v189 = sub_46EF4360ED20(env, 93179, v147);
                                }
                                C0w.e[31] = v189;
                                if (((int)(NativeSupport.raw(93180, v188))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v149 = NativeSupport.newString(stack);
                                    v188 = v149.intern();
                                    v151 = NewGlobalRef(v188);
                                    v188 = sub_46EF4360ED20(env, 93180, v151);
                                }
                                C0w.e[32] = v188;
                                if (((int)(NativeSupport.raw(93181, v187))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v153 = NativeSupport.newString(stack);
                                    v187 = v153.intern();
                                    v155 = NewGlobalRef(v187);
                                    v187 = sub_46EF4360ED20(env, 93181, v155);
                                }
                                C0w.e[33] = v187;
                                if (((int)(NativeSupport.raw(93182, v186))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v157 = NativeSupport.newString(stack);
                                    v186 = v157.intern();
                                    v159 = NewGlobalRef(v186);
                                    v186 = sub_46EF4360ED20(env, 93182, v159);
                                }
                                C0w.e[34] = v186;
                                if (((int)(NativeSupport.raw(93183, v185))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v161 = NativeSupport.newString(stack);
                                    v185 = v161.intern();
                                    v163 = NewGlobalRef(v185);
                                    v185 = sub_46EF4360ED20(env, 93183, v163);
                                }
                                C0w.e[35] = v185;
                                if (((int)(NativeSupport.raw(93184, v184))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v165 = NativeSupport.newString(stack);
                                    v184 = v165.intern();
                                    v167 = NewGlobalRef(v184);
                                    v184 = sub_46EF4360ED20(env, 93184, v167);
                                }
                                C0w.e[36] = v184;
                                if (((int)(NativeSupport.raw(93185, v183))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v169 = NativeSupport.newString(stack);
                                    v183 = v169.intern();
                                    v171 = NewGlobalRef(v183);
                                    v183 = sub_46EF4360ED20(env, 93185, v171);
                                }
                                C0w.e[37] = v183;
                                if (((int)(NativeSupport.raw(93186, v182))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v173 = NativeSupport.newString(stack);
                                    v182 = v173.intern();
                                    v175 = NewGlobalRef(v182);
                                    v182 = sub_46EF4360ED20(env, 93186, v175);
                                }
                                C0w.e[38] = v182;
                                if (((int)(NativeSupport.raw(93187, v181))) != 0) {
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
                                    v177 = NativeSupport.newString(stack);
                                    v181 = v177.intern();
                                    v179 = NewGlobalRef(v181);
                                    v181 = sub_46EF4360ED20(env, 93187, v179);
                                }
                                C0w.e[39] = v181;
                                return;
                            }
                        }
                        // label LABEL_123:
                        return;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v42 = NativeSupport.newString(stack);
                    v218 = v42.intern();
                    v44 = NewGlobalRef(v218);
                    v218 = sub_46EF4360ED20(env, 93128, v44);
                    if (C0w.f != 0) {
                        // goto LABEL_20;
                    }
                }
                // goto LABEL_123;
            }
        }
        // goto LABEL_123;
    }

    // native EA: 0x46ef36d1f3c0  ((JJ)Ljava/lang/Class;)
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

        v53 = C0w.a(arg0);
        v54 = v53;
        if (C0w.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= C0w.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((C0w.e[0] == 0) || (v15 = C0w.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((C0w.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (C0w.class == 0) {
            // goto LABEL_41;
        }
        if (C0w.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (C0w.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, C0w.class, C0w.f);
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
        if (C0w.class == 0) {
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
        if (C0w.class == 0) {
            // goto LABEL_41;
        }
        if (C0w.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, C0w.class, C0w.e);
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

    // native EA: 0x46ef36d1fba0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef36d20020  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (C0w.class == 0) {
            // goto LABEL_4;
        }
        if (C0w.a == 0) {
            // goto LABEL_4;
        }
        v30 = C0w.a(arg0);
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
                if (C0w.class == 0) {
                    // goto LABEL_4;
                }
                if (C0w.b == 0) {
                    // goto LABEL_4;
                }
                v30 = C0w.b(v30);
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

    // native EA: 0x46ef36d20400  ((JJ)Ljava/lang/reflect/Field;)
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

        if (C0w.class == 0) {
            // goto LABEL_4;
        }
        if (C0w.a == 0) {
            // goto LABEL_4;
        }
        v150 = C0w.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C0w.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (C0w.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= C0w.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (C0w.e[0] != 0) {
            v16 = C0w.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (C0w.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (C0w.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < C0w.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (C0w.f[0] != 0) {
                        v150 = C0w.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (C0w.f[0] != 0) {
                            v150 = C0w.f[0].substring(v151);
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
                            if (C0w.class == 0) {
                                // goto LABEL_4;
                            }
                            if (C0w.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = C0w.b(v150);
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
                            if (C0w.f[0] != 0) {
                                v150 = C0w.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (C0w.f[0] != 0) {
                                    v150 = C0w.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (C0w.f[0] != 0) {
                                        v150 = C0w.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = C0w.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (C0w.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = C0w.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (C0w.e == 0) {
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
                                                if (C0w.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                C0w.e[(int)v151] = v124;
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
                                                        if (C0w.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (C0w.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = C0w.b(v150);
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
                                            if (C0w.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = C0w.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(93147, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 93147, v94);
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
                                                if (((int)(NativeSupport.raw(93149, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 93149, v148);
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
                                            if (C0w.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = C0w.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = C0w.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (C0w.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (C0w.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = C0w.b(&0x5352F509D1BD0);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = C0w.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (C0w.class == 0) {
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
        v108 = C0w.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (C0w.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = C0w.e[0].getKey();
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

    // native EA: 0x46ef36d223e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef36d22b60  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (C0w.class == 0) {
            // goto LABEL_4;
        }
        if (C0w.a == 0) {
            // goto LABEL_4;
        }
        v37 = C0w.a(arg0);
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
                if (C0w.class == 0) {
                    // goto LABEL_4;
                }
                if (C0w.b == 0) {
                    // goto LABEL_4;
                }
                v37 = C0w.b(v37);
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

    // native EA: 0x46ef36d22fc0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (C0w.class == 0) {
            // goto LABEL_4;
        }
        if (C0w.a == 0) {
            // goto LABEL_4;
        }
        v315 = C0w.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C0w.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (C0w.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= C0w.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((C0w.e[0] == 0) || (v16 = C0w.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = C0w.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (C0w.e[0] != 0) {
                v315 = C0w.e[0].getKey();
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
        if (C0w.class == 0) {
            // goto LABEL_4;
        }
        if (C0w.b == 0) {
            // goto LABEL_4;
        }
        v315 = C0w.b(v315);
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
                if (C0w.class == 0) {
                    // goto LABEL_4;
                }
                if (C0w.b == 0) {
                    // goto LABEL_4;
                }
                v315 = C0w.b(v315);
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
        if (C0w.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (C0w.a == 0) {
                // goto LABEL_4;
            }
            v315 = C0w.a(&AbstractMap.SimpleImmutableEntry.f[0]);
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
            if (((int)(NativeSupport.raw(93152, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 93152, v105);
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
                v315 = C0w.b(&0x5352F509D1BD0);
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
                            if (C0w.class == 0) {
                                // goto LABEL_4;
                            }
                            if (C0w.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = C0w.b(v315);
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
                        if (C0w.e == 0) {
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
                        if (C0w.e == 0) {
                            // goto LABEL_289;
                        }
                        C0w.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(93153, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 93153, v172);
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
                        if (((int)(NativeSupport.raw(93154, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 93154, v197);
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
                        if (C0w.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = C0w.e[0].getName();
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
                        if (C0w.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = C0w.e[0].getName();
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
                                if (((int)(NativeSupport.raw(93155, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 93155, v223);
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
                        if (C0w.class == 0) {
                            // goto LABEL_4;
                        }
                        if (C0w.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = C0w.b(&0x5352F509D1BD0);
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
            if (C0w.class == 0) {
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

    // native EA: 0x46ef36d264e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 85)) > 0x25) || (, !(_bittest64(&0x2000002001, (int)(v139 - 85))))) {
            if (((int)v139) != 245) {
                if (C0w.class == 0) {
                    // goto LABEL_19;
                }
                if (C0w.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (C0w.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, C0w.class, C0w.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (C0w.e == 0) {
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
                v139 = NativeSupport.raw(a1, C0w.class, C0w.e);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (C0w.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, C0w.class, C0w.a, arg4);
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
                                    if (v139 == 72) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 121) {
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
        if (C0w.class == 0) {
            // goto LABEL_19;
        }
        if (C0w.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, C0w.class, C0w.c, arg4);
        v20 = env;
        if (C0w.e == 0) {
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
        v139 = NativeSupport.raw(a1, C0w.class, C0w.e);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (C0w.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, C0w.class, C0w.a, arg4);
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
                            case 'U':
                                // [stmt char_literal] 'U'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 'z':
                                // [stmt char_literal] 'z'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 'b':
                                // [stmt char_literal] 'b'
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
        if (((int)(NativeSupport.raw(93156, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 93156, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(93157, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 93157, v111);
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
        if (((int)(NativeSupport.raw(93158, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 93158, v114);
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

    // native EA: 0x46ef36d282f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = C0w.a(arg0);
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

    // native EA: 0x46ef36d28970  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_61:
            return null;
        }
        super.<init>(arg2);
        if (C0w.class == 0) {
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
        if (C0w.class == 0) {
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
        if (((int)(NativeSupport.raw(93159, v93))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x300043002F0061);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 93159, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(93160, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 93160, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(93161, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 93161, v79);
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
            super.<init>(v86, C0w.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef36d29b30  (()V)
    // lift confidence: low
    private static void _d2b2655aff02c415ee3236a04a0ac351() {
            long v22;
            long v30;
            long v31;
            long v36;
            long v40;
            long v42;
            int v45;
            long v48;
            long v50;
            long v51;
            long v53;
            int v55;
            int v58;
            long v68;
            long v75;
            long v77;
            long v78;
            long v80;
            int v85;
            int v88;
            int v93;
            long v94;
            long v104;
            long v105;
            long v107;
            long v116;
            int v118;
            long v120;
            int v126;
            long v127;
            long v129;
            int v133;
            long v134;
            int v139;
            long v146;
            long v154;
            long v155;
            long v156;
            long v157;
            long v168;
            long v169;
            long v170;
            long v171;
            long v172;
            int v196;
            Object[] v197 = new Object[2];
            Object[] v199 = new Object[8];
            Object[] v201 = new Object[6];
            Object[] v202 = new Object[33];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v154 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v154 == 0) {
            // goto LABEL_169;
        }
        v154 = v154.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.yv == 0) {
            // goto LABEL_4;
        }
        v154 = odd.yv(v154);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C0w.class == 0) {
            // goto LABEL_4;
        }
        if (C0w.a == 0) {
            // goto LABEL_4;
        }
        C0w.a = v154;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v154 = 40;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v154 = new Object[(int)v154];
        if (v154 == 0) {
            // goto LABEL_4;
        }
        if (C0w.e == 0) {
            // goto LABEL_4;
        }
        C0w.e = v154;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v154 = 40;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v154 = new String[(int)v154];
        if (v154 == 0) {
            // goto LABEL_4;
        }
        if (C0w.f == 0) {
            // goto LABEL_4;
        }
        C0w.f = v154;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C0w.a == 0) {
            // goto LABEL_4;
        }
        C0w.a();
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
        v156.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_169;
        }
        super.<init>(v156);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C0w.class == 0) {
            // goto LABEL_4;
        }
        if (C0w.d == 0) {
            // goto LABEL_4;
        }
        C0w.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C0w.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = C0w.a ^ 0x34654E51792A;
        if (((int)(NativeSupport.raw(93162, v172))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v48 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v172 = v48.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v50 = NewGlobalRef(v172);
            v31 = sub_46EF4360ED20(env, 93162, v50);
        }
        v154 = Cipher.getInstance(v31);
        v155 = (int)(((int)(v154 >>> 32)) >>> 32);
        v155 = 2;
        if (((int)(NativeSupport.raw(93163, v171))) != 0) {
        } else {
            __rdtsc();
            v51 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v171 = v51.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v53 = NewGlobalRef(v171);
            v36 = sub_46EF4360ED20(env, 93163, v53);
        }
        v156.m256i_i64[0] = v36;
        v156.m256i_i64[0] = SecretKeyFactory.getInstance(v156);
        v156.m256i_i32[2] = 8;
        v40 = new byte[8];
        v156.m256i_i64[1] = v40;
        if (v40 != 0) {
            v156.m256i_i64[2] = v40;
            v156.m256i_i32[6] = 0;
            v42 = HIBYTE(C0w.a);
            v157 = (int)(((int)(v42 >>> 32)) >>> 32);
            v157 = (byte)v42;
            if ((v156.m256i_i32[6] >= v40.length) || (v156.m256i_i32[6] < 0)) {
                // label LABEL_66:
                // goto LABEL_170;
            }
            NativeSupport.setByteArrayRegion(v40, v156.m256i_u32[6], 1, v157);
            while (1) {
                v156.m256i_i64[2] = v156.m256i_i64[1];
                v156.m256i_i32[6] = 1;
                v157 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v156.m256i_i64[1] == 0) {
                    break;
                }
                v58 = v156.m256i_i64[1].length;
                if ((v156.m256i_i32[6] >= v58) || (v156.m256i_i32[6] < 0)) {
                    // goto LABEL_66;
                }
                NativeSupport.setByteArrayRegion(v156.m256i_i64[1], v156.m256i_u32[6], 1, v157);
                if (0 >= 0xFF) {
                    v196 = *v156.m256i_i8;
                    *v156.m256i_i8 = v196;
                } else {
                    v55 = 0 + 1;
                }
                v156.m256i_i32[4] = ++v45;
                v156.m256i_i32[6] = 8;
                if (8 == 64) {
                    v156.m256i_i64[2] = new DESKeySpec();
                    if (v156.m256i_i64[2] != 0) {
                        *(v156.m256i_u64[2]) = *(v156.m256i_u64[1]);
                        v156.m256i_i64[1] = v156.m256i_i64[3];
                        v156.m256i_i64[2] = v156.m256i_i64[3];
                        v156.m256i_i64[3] = v156.m256i_i64[2];
                        if (v156.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v156.m256i_u64[3]);
                        if (v156.m256i_i64[0] == 0) {
                            break;
                        }
                        v156.m256i_i64[0] = v156.m256i_i64[0].generateSecret(v156.m256i_u64[1]);
                        v68 = new IvParameterSpec();
                        v156.m256i_i64[1] = v68;
                        if (v68 != 0) {
                            v156.m256i_i64[2] = v68;
                            v156.m256i_i32[6] = 8;
                            v156.m256i_i64[3] = new byte[8];
                            if (v156.m256i_i64[3] != 0) {
                                if (v156.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v156.m256i_u64[3]);
                                if (v154 == 0) {
                                    break;
                                }
                                v154.init(v155);
                                v154 = 7;
                                v75 = new String[(int)v154];
                                if (v75 != 0) {
                                    v154 = 0;
                                    if (((int)(NativeSupport.raw(93164, v170))) != 0) {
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
                                        v78 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v170 = v78.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v80 = NewGlobalRef(v170);
                                        v77 = sub_46EF4360ED20(env, 93164, v80);
                                    }
                                    v154 = sub_46EF4360F510(env, v77);
                                    // label LABEL_96:
                                    v93 = (-1) + 1;
                                    v155 = (-1) + 1;
                                    v94 = (int)(((int)(v155 >>> 32)) >>> 32);
                                    v156.m256i_i32[2] = 16;
                                    v94 = (16 + (-1)) + 1;
                                    v156.m256i_i64[0] = v94;
                                    if (v77 == 0) {
                                        break;
                                    }
                                    v154 = v77.substring(v155);
                                    while (1) {
                                        v155 = -1;
                                        if (((int)(NativeSupport.raw(93166, v168))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v105 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v168 = v105.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v107 = NewGlobalRef(v168);
                                            v104 = sub_46EF4360ED20(env, 93166, v107);
                                        }
                                        v156.m256i_i64[0] = v104;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.getBytes == 0) {
                                            break;
                                        }
                                        if (v154 == 0) {
                                            // goto LABEL_169;
                                        }
                                        v155 = v154.getBytes(v156);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v156.m256i_i64[0] = v155;
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v154 == 0) {
                                            // goto LABEL_169;
                                        }
                                        v155 = v154.doFinal(v156);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (C0w.class == 0) {
                                            break;
                                        }
                                        if (C0w.a == 0) {
                                            break;
                                        }
                                        v155 = C0w.a(v155);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.intern == 0) {
                                            break;
                                        }
                                        if (v155 == 0) {
                                            // goto LABEL_169;
                                        }
                                        v155 = v155.intern();
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (v55 >= 0xFF) {
                                            v116 = v155;
                                        } else {
                                            v118 = v55 + 1;
                                        }
                                        v156.m256i_i32[0] = 0;
                                        v156.m256i_i64[0] = v155;
                                        if (((int)v116) != 0) {
                                            if (v75 == 0) {
                                                // goto LABEL_169;
                                            }
                                            v75[0] = /*value unresolved*/ null;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v154 = v93 + 16;
                                            v155 = __PAIR64__((int)(v154 >>> 32), v154);
                                            if ((v93 + 16) < v154) {
                                                v155 = v93 + 16;
                                                if (v77 == 0) {
                                                    // goto LABEL_169;
                                                }
                                                v154 = v77.charAt(v155);
                                                v139 = 0 + 1;
                                                v85 = v118 + 1;
                                                v88 = 0 + 1;
                                                if (v118 == 255) {
                                                }
                                                // goto LABEL_96;
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(93165, v169))) != 0) {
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
                                                v127 = NativeSupport.newString(stack);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v169 = v127.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v129 = NewGlobalRef(v169);
                                                v120 = sub_46EF4360ED20(env, 93165, v129);
                                            }
                                            v154 = sub_46EF4360F510(env, v120);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                        } else {
                                            if (v75 == 0) {
                                                // goto LABEL_169;
                                            }
                                            v75[0] = /*value unresolved*/ null;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v154 = v93 + 16;
                                            v155 = __PAIR64__((int)(v154 >>> 32), v154);
                                            if ((v93 + 16) >= v154) {
                                                C0w.b = v75;
                                                v146 = new ConcurrentHashMap();
                                                if (v146 != 0) {
                                                    if (v146 == 0) {
                                                        // goto LABEL_169;
                                                    }
                                                    super.<init>();
                                                    C0w.c = v146;
                                                }
                                                // goto LABEL_4;
                                            }
                                            v155 = v93 + 16;
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.charAt == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (v77 == 0) {
                                                // goto LABEL_169;
                                            }
                                            v154 = v77.charAt(v155);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v118 == 255) {
                                            } else {
                                                v126 = v118 + 1;
                                            }
                                        }
                                        v133 = v146 + 1;
                                        v155 = v133;
                                        v134 = (int)(((int)(v155 >>> 32)) >>> 32);
                                        v156.m256i_i32[2] = v154;
                                        v134 = v154 + v133;
                                        v156.m256i_i64[0] = v134;
                                        if (v77 == 0) {
                                            // goto LABEL_169;
                                        }
                                        v154 = v77.substring(v155);
                                        v88 = 0 + 1;
                                        continue;
                                        // goto LABEL_4;
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_169:
            // label LABEL_170:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
