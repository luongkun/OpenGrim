package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CES
public class CES {

    private Uj d; // La/Uj;
     HO k; // La/HO;
     LA w; // La/LA;
     LA R; // La/LA;
     L2 u; // La/L2;
     LM F; // La/LM;
     LM Y; // La/LM;
     LM V; // La/LM;
     Lu M; // La/Lu;
     LA E; // La/LA;
    private List q; // Ljava/util/List;
    private Map N; // Ljava/util/Map;
    private List g; // Ljava/util/List;
    private List l; // Ljava/util/List;
    private C8 S; // La/C8;
    private AY p; // La/AY;
    private Runnable v; // Ljava/lang/Runnable;
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static long[] f; // [J
    private static ConcurrentMap h; // Ljava/util/concurrent/ConcurrentMap;
    private static Map i; // Ljava/util/Map;
    private static Object[] j; // [Ljava/lang/Object;
    private static String[] m; // [Ljava/lang/String;

    public CES(Uj arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef37122260  ((Ljava/lang/Runnable;)V)
    // lift confidence: high
    public void l(Runnable arg0) {
        self.v = arg0;
    }

    // native EA: 0x46ef37122350  ((Ljava/lang/CharSequence;Ljava/lang/CharSequence;La/Bt;)V)
    // lift confidence: medium
    public void c(CharSequence arg0, CharSequence arg1, Bt arg2) {
            long v16;
            long v21;
            long v22;
            long v30;
            long v36;
            long v37;
            long v45;
            long v50;
            long v51;
            long v58;
            long v61;
            long v66;
            long v72;
            long v75;
            long v84;
            long v86;
            long v92;
            long v96;
            long v99;
            long v104;
            long v110;
            long v113;
            long v122;
            long v124;
            long v130;
            long v133;
            long v135;
            long v142;
            long v150;
            long v158;
            long v161;
            long v163;
            long v169;
            long v176;
            long v177;
            long v179;

        if (((int)(NativeSupport.raw(91830, v176))) == 0) {
            v179 = Object.lookup();
            return;
            v58 = new Class[3];
            v61 = env;
            NativeSupport.raw(a1, v58, 0, MethodHandles.Lookup.class);
            v58[1] = String.class;
            v58[2] = MethodType.class;
            v66 = MethodType.methodType();
            return;
            v177 = v179.findStatic();
            v72 = new Class[4];
            v72[0] = Object.class;
            v75 = env;
            NativeSupport.raw(a1, v72, 1, Object.class);
            v72[2] = Long.TYPE;
            v72[3] = Long.TYPE;
            v84 = MethodType.methodType();
            v86 = new Object[3];
            v86[0] = v179;
            v86[1] = "\u00fe";
            v86[2] = v84;
            v176 = InternalUtil.invokeMethodHandle();
            v176 = InternalUtil.spreadOf();
            v92 = NewGlobalRef(v176);
            v176 = sub_46EF4360ED20(a1, 91830, v92);
        }
        v16 = new Object[4];
        v16[0] = self.w;
        v16[1] = arg0;
        v21 = Long.valueOf();
        v16[2] = v21;
        v22 = Long.valueOf();
        v16[3] = v22;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(91831, v176))) == 0) {
            v179 = Object.lookup();
            return;
            v96 = new Class[3];
            v99 = env;
            NativeSupport.raw(a1, v96, 0, MethodHandles.Lookup.class);
            v96[1] = String.class;
            v96[2] = MethodType.class;
            v104 = MethodType.methodType();
            return;
            v177 = v179.findStatic();
            v110 = new Class[4];
            v110[0] = Object.class;
            v113 = env;
            NativeSupport.raw(a1, v110, 1, Object.class);
            v110[2] = Long.TYPE;
            v110[3] = Long.TYPE;
            v122 = MethodType.methodType();
            v124 = new Object[3];
            v124[0] = v179;
            v124[1] = "\u00fe";
            v124[2] = v122;
            v176 = InternalUtil.invokeMethodHandle();
            v176 = InternalUtil.spreadOf();
            v130 = NewGlobalRef(v176);
            v176 = sub_46EF4360ED20(a1, 91831, v130);
        }
        v30 = new Object[4];
        v30[0] = self.R;
        v30[1] = arg1;
        v36 = Long.valueOf();
        v30[2] = v36;
        v37 = Long.valueOf();
        v30[3] = v37;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(91832, v176))) == 0) {
            v133 = Object.lookup();
            return;
            v135 = new Class[3];
            v135[0] = MethodHandles.Lookup.class;
            v135[1] = String.class;
            v135[2] = MethodType.class;
            v142 = MethodType.methodType();
            return;
            v133.findStatic();
            v150 = new Class[4];
            v150[0] = Object.class;
            v150[1] = Object.class;
            v158 = GetStaticObjectField(Long.class);
            v150[2] = v158;
            v150[3] = Long.TYPE;
            v161 = MethodType.methodType();
            v163 = new Object[3];
            v163[0] = v133;
            v163[1] = "\u00fe";
            v163[2] = v161;
            v176 = InternalUtil.invokeMethodHandle();
            v176 = InternalUtil.spreadOf();
            v169 = NewGlobalRef(v176);
            v176 = sub_46EF4360ED20(a1, 91832, v169);
        }
        v45 = new Object[4];
        v45[0] = self.u;
        v45[1] = arg2;
        v50 = Long.valueOf();
        v45[2] = v50;
        v51 = Long.valueOf();
        v45[3] = v51;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef371241d0  (()V)
    // lift confidence: medium
    public void d() {
            long v11;
            long v15;
            long v20;
            long v21;
            long v29;
            long v33;
            long v38;
            long v39;
            long v46;
            long v48;
            long v54;
            long v62;
            long v73;
            long v76;
            long v78;
            long v84;
            long v87;
            long v89;
            long v95;
            long v103;
            long v114;
            long v117;
            long v119;
            long v125;
            long v132;

        if (((int)(NativeSupport.raw(91833, v132))) == 0) {
            v46 = Object.lookup();
            return;
            v48 = new Class[3];
            v48[0] = MethodHandles.Lookup.class;
            v48[1] = String.class;
            v48[2] = MethodType.class;
            v54 = MethodType.methodType();
            return;
            v46.findStatic();
            v62 = new Class[4];
            v62[0] = Object.class;
            v62[1] = Boolean.TYPE;
            v73 = GetStaticObjectField(Long.class);
            v62[2] = v73;
            v62[3] = Long.TYPE;
            v76 = MethodType.methodType();
            v78 = new Object[3];
            v78[0] = v46;
            v78[1] = "\u00fe";
            v78[2] = v76;
            v132 = InternalUtil.invokeMethodHandle();
            v132 = InternalUtil.spreadOf();
            v84 = NewGlobalRef(v132);
            v132 = sub_46EF4360ED20(env, 91833, v84);
        }
        v11 = new Object[4];
        v11[0] = self.k;
        v15 = Boolean.valueOf();
        v11[1] = v15;
        v20 = Long.valueOf();
        v11[2] = v20;
        v21 = Long.valueOf();
        v11[3] = v21;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(91834, v132))) == 0) {
            v87 = Object.lookup();
            return;
            v89 = new Class[3];
            v89[0] = MethodHandles.Lookup.class;
            v89[1] = String.class;
            v89[2] = MethodType.class;
            v95 = MethodType.methodType();
            return;
            v87.findStatic();
            v103 = new Class[4];
            v103[0] = Object.class;
            v103[1] = Integer.TYPE;
            v114 = GetStaticObjectField(Long.class);
            v103[2] = v114;
            v103[3] = Long.TYPE;
            v117 = MethodType.methodType();
            v119 = new Object[3];
            v119[0] = v87;
            v119[1] = "\u00fe";
            v119[2] = v117;
            v132 = InternalUtil.invokeMethodHandle();
            v132 = InternalUtil.spreadOf();
            v125 = NewGlobalRef(v132);
            v132 = sub_46EF4360ED20(env, 91834, v125);
        }
        v29 = new Object[4];
        v29[0] = self.M;
        v33 = Integer.valueOf();
        v29[1] = v33;
        v38 = Long.valueOf();
        v29[2] = v38;
        v39 = Long.valueOf();
        v29[3] = v39;
        InternalUtil.invokeSpread();
        self.p = 0;
    }

    public void p() {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef371258b0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void L(Object[] arg0) {
            byte v8;
            long v11;
            long v17;
            long v22;
            long v23;
            long v24;
            long v28;
            long v30;
            long v36;
            long v37;
            long v45;
            long v47;
            long v50;
            long v56;
            long v59;
            long v65;
            long v68;
            long v70;
            long v76;
            long v78;
            long v79;
            long v81;
            long v86;
            long v91;
            long v92;
            long v97;
            long v99;
            long v106;
            long v114;
            long v117;
            long v126;
            long v128;
            long v134;
            long v136;
            long v139;
            long v141;
            long v145;
            long v146;
            long v152;
            long v153;
            long v157;
            long v159;
            long v160;
            long v162;
            long v163;
            byte v167;
            long v169;
            long v170;
            long v176;
            long v177;
            long v181;
            byte v183;
            long v186;
            long v189;
            long v193;
            long v195;
            long v200;
            long v201;
            long v206;
            long v208;
            long v212;
            long v213;
            long v215;
            long v228;
            long v266;
            long v268;
            long v274;
            long v282;
            long v293;
            long v296;
            long v298;
            long v304;
            long v306;
            long v308;
            long v314;
            long v316;
            long v322;
            long v324;
            long v330;
            long v334;
            long v336;
            long v342;
            long v344;
            long v347;
            long v353;
            long v357;
            long v358;
            long v363;
            long v373;
            long v374;
            long v375;

        if (arg0 == 0) {
            // goto LABEL_36;
        }
        if (arg0.length <= 0) {
            // goto LABEL_36;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_36:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_198;
        }
        v11 = arg0[0].longValue();
        if (((int)(NativeSupport.raw(91836, v373))) == 0) {
            v45 = Object.lookup();
            return;
            v47 = new Class[3];
            v50 = env;
            NativeSupport.raw(a1, v47, 0, MethodHandles.Lookup.class);
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v56 = MethodType.methodType();
            v374 = v45.findStatic();
            return;
            v59 = new Class[2];
            v65 = GetStaticObjectField(Long.class);
            v59[0] = v65;
            v59[1] = Long.TYPE;
            v68 = MethodType.methodType();
            v70 = new Object[3];
            v70[0] = v45;
            v70[1] = "H";
            v70[2] = v68;
            v373 = InternalUtil.invokeMethodHandle();
            v373 = InternalUtil.spreadOf();
            v76 = NewGlobalRef(v373);
            v373 = sub_46EF4360ED20(a1, 91836, v76);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = v11 ^ CES.a;
        v24 = Long.valueOf();
        v17[1] = v24;
        v28 = InternalUtil.invokeSpread();
        if (v28 != 0) {
            // goto LABEL_23;
        }
        if (self == 0) {
            v78 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_119;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_114;
            }
        }
        if (CES.class == 0) {
            v141 = NativeSupport.exceptionOccurred();
            // label LABEL_121:
            v139 = env;
            if ((NativeSupport.raw(a1, v141, Pl.class)) == 0) {
                v163 = env;
                // label LABEL_142:
                v167 = NativeSupport.raw(a1, v141, Pl.class);
                // label LABEL_185:
                if (v167 != 0) {
                    // goto LABEL_186;
                }
                // label LABEL_230:
                Throw(v141);
                return;
            }
            // label LABEL_123:
            if (((int)(NativeSupport.raw(91840, v373))) != 0) {
                // goto LABEL_124;
            }
            if (Object.class == 0) {
                // goto LABEL_139;
            }
            if (lookup == 0) {
                // goto LABEL_139;
            }
            v162 = Object.lookup();
            // goto LABEL_139;
            v145 = env;
            if (Class.class == 0) {
                // goto LABEL_182;
            }
            v186 = NativeSupport.raw(a1, 3, Class.class, 0);
            v145 = env;
            // label LABEL_182:
            v160 = NativeSupport.raw(a1);
            // goto LABEL_183;
            NativeSupport.raw(a1, v186, 2, v189);
            if (methodType == 0) {
                // goto LABEL_139;
            }
            v193 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_139;
            }
            // goto LABEL_139;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_139;
            }
            v195 = env;
            if (self.findStatic == 0) {
                v160 = NativeSupport.raw(a1);
                // goto LABEL_183;
            }
            v363 = NativeSupport.raw(a1, "c");
            v162.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_139;
            }
            if (Pl.class == 0) {
                v228 = NativeSupport.exceptionOccurred();
                // goto LABEL_197;
            }
            v200 = env;
            v201 = NativeSupport.raw(a1, 3, Class.class, 0, v363, v193, MethodHandles.Lookup.class);
            v200 = env;
            NativeSupport.raw(a1, v201, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_181;
            }
            v206 = env;
            if (Long.TYPE == 0) {
                v213 = NativeSupport.raw(a1);
                // goto LABEL_316;
            }
            v208 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v201[1] = v208;
            v201[2] = Long.TYPE;
            // label LABEL_181:
            // label LABEL_316:
            v163 = env;
            // goto LABEL_142;
            v200 = env;
            v347 = NativeSupport.raw(a1, 3, Object.class, 0, v201);
            v347[0] = v162;
            v347[1] = "H";
            v347[2] = v212;
            v373 = InternalUtil.invokeMethodHandle();
            v373 = InternalUtil.spreadOf();
            v353 = NewGlobalRef(v373);
            v373 = sub_46EF4360ED20(a1, 91840, v353);
            // label LABEL_124:
            v145 = env;
            v146 = NativeSupport.raw(a1, 3, Object.class, 0);
            v146[0] = v213;
            v152 = Long.valueOf();
            v146[1] = v152;
            v153 = Long.valueOf();
            v146[2] = v153;
            v157 = InternalUtil.invokeSpread();
            v159 = env;
            if (NativeSupport.hasException()) {
                v160 = NativeSupport.raw(a1);
                // label LABEL_183:
                v215 = env;
                if (Pl.class == 0) {
                    // label LABEL_229:
                    NativeSupport.raw(a1);
                    // goto LABEL_230;
                }
                v167 = NativeSupport.raw(a1, v160, Pl.class);
                // goto LABEL_185;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v157 != 0) {
                    Throw(v157);
                } else {
                    v344 = env;
                    if (NullPointerException.class == 0) {
                        v160 = NativeSupport.raw(a1);
                        // goto LABEL_183;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_139:
            v160 = NativeSupport.exceptionOccurred();
            // goto LABEL_183;
            // goto LABEL_182;
            // goto LABEL_181;
            v213 = NativeSupport.raw(a1);
            // goto LABEL_316;
            // label LABEL_135:
            NativeSupport.raw(a1);
            // goto LABEL_230;
        }
        v78 = env;
        if (self.k == 0) {
            // label LABEL_119:
            v141 = NativeSupport.raw(a1);
            // goto LABEL_121;
        }
        v79 = NativeSupport.raw(a1, self, self.k);
        if (NativeSupport.hasException()) {
            // goto LABEL_114;
        }
        if (v23 <= 0x72BD04FDCF8277D8) {
            if (((int)(NativeSupport.raw(91838, v373))) != 0) {
                // goto LABEL_144;
            }
            // label LABEL_114:
            v136 = NativeSupport.exceptionOccurred();
            // goto LABEL_115;
            v169 = env;
            v308 = NativeSupport.raw(a1, 3, Class.class, 0);
            v169 = env;
            NativeSupport.raw(a1, v308, 0, MethodHandles.Lookup.class);
            v169 = env;
            NativeSupport.raw(a1, v308, 1, String.class);
            v169 = env;
            NativeSupport.raw(a1, v308, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_114;
            }
            v314 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_114;
            }
            // goto LABEL_114;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_114;
            }
            v316 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, "c");
                v306.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_114;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_114;
                }
                v322 = env;
                v375 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v169 = env;
                if (Class.class == 0) {
                    // goto LABEL_291;
                }
                v324 = NativeSupport.raw(a1, 3, Class.class, 0);
                v169 = env;
                if (Object.class == 0) {
                    // goto LABEL_291;
                }
                NativeSupport.raw(a1, v324, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_114;
                }
                v322 = env;
                v330 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v324[1] = v330;
                v324[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_114;
                }
                v334 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_114;
                }
                v169 = env;
                v336 = NativeSupport.raw(a1, 3, Object.class, 0, v324, v314);
                v336[0] = v306;
                v336[1] = "\u00fe";
                v336[2] = v334;
                v373 = InternalUtil.invokeMethodHandle();
                v373 = InternalUtil.spreadOf();
                v342 = NewGlobalRef(v373);
                v373 = sub_46EF4360ED20(a1, 91838, v342);
                // label LABEL_144:
                v169 = env;
                v170 = NativeSupport.raw(a1, 3, Object.class, 0);
                v170[0] = v79;
                v176 = Long.valueOf();
                v170[1] = v176;
                v177 = Long.valueOf();
                v170[2] = v177;
                v181 = InternalUtil.invokeSpread();
                v183 = v181.booleanValue();
                if (v183 == 0) {
                    if (self == 0) {
                    }
                    // goto LABEL_69;
                }
                if (self != 0) {
                    self.d();
                    return;
                } else {
                    v357 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                v358 = NativeSupport.exceptionOccurred();
                // goto LABEL_323;
                // goto LABEL_114;
                // goto LABEL_291;
                // goto LABEL_114;
                // goto LABEL_291;
                v136 = NativeSupport.raw(a1);
            } else {
                v136 = NativeSupport.raw(a1);
            }
            // label LABEL_115:
            v139 = env;
            if ((NativeSupport.raw(a1, v136, Pl.class)) == 0) {
                if ((v136 instanceof Pl) != 0) {
                    // goto LABEL_186;
                }
                // goto LABEL_230;
            }
            // goto LABEL_123;
            // goto LABEL_135;
            // label LABEL_291:
            v136 = NativeSupport.raw(a1);
            // goto LABEL_115;
        }
        // label LABEL_69:
        if (((int)(NativeSupport.raw(91846, v373))) == 0) {
            v266 = Object.lookup();
            return;
            v268 = new Class[3];
            v268[0] = MethodHandles.Lookup.class;
            v268[1] = String.class;
            v268[2] = MethodType.class;
            v274 = MethodType.methodType();
            return;
            v266.findStatic();
            v282 = new Class[4];
            v282[0] = Object.class;
            v282[1] = Boolean.TYPE;
            v293 = GetStaticObjectField(Long.class);
            v282[2] = v293;
            v282[3] = Long.TYPE;
            v296 = MethodType.methodType();
            v298 = new Object[3];
            v298[0] = v266;
            v298[1] = "\u00fe";
            v298[2] = v296;
            v373 = InternalUtil.invokeMethodHandle();
            v373 = InternalUtil.spreadOf();
            v304 = NewGlobalRef(v373);
            v373 = sub_46EF4360ED20(a1, 91846, v304);
        }
        v81 = new Object[4];
        v81[0] = self.k;
        v86 = Boolean.valueOf();
        v81[1] = v86;
        v91 = Long.valueOf();
        v81[2] = v91;
        v92 = Long.valueOf();
        v81[3] = v92;
        InternalUtil.invokeSpread();
        // label LABEL_23:
        if (((int)(NativeSupport.raw(91847, v373))) == 0) {
            v97 = Object.lookup();
            return;
            v99 = new Class[3];
            v99[0] = MethodHandles.Lookup.class;
            v99[1] = String.class;
            v99[2] = MethodType.class;
            v106 = MethodType.methodType();
            return;
            v97.findStatic();
            v114 = new Class[3];
            v117 = env;
            NativeSupport.raw(a1, v114, 0, Object.class);
            v114[1] = Long.TYPE;
            v114[2] = Long.TYPE;
            v126 = MethodType.methodType();
            v128 = new Object[3];
            v128[0] = v97;
            v128[1] = "\u00fe";
            v128[2] = v126;
            v373 = InternalUtil.invokeMethodHandle();
            v373 = InternalUtil.spreadOf();
            v134 = NewGlobalRef(v373);
            v373 = sub_46EF4360ED20(a1, 91847, v134);
        }
        v30 = new Object[3];
        v30[0] = self;
        v36 = Long.valueOf();
        v30[1] = v36;
        v37 = Long.valueOf();
        v30[2] = v37;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef371296b0  (([Ljava/lang/Object;)V)
    // lift confidence: high
     void r(Object[] arg0) {
        if (self != 0) {
            self.d();
        }
    }

    // native EA: 0x46ef37129780  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void q(Object[] arg0) {
            byte v8;
            byte v15;
            long v22;
            long v23;
            long v25;
            long v30;
            long v31;
            long v35;
            long v37;
            long v42;
            long v43;
            long v44;
            long v45;
            long v46;
            long v48;
            int v51;
            long v54;
            long v55;
            long v61;
            long v62;
            long v66;
            byte v68;
            long v75;
            long v77;
            long v84;
            long v89;
            long v99;
            long v101;
            long v107;
            long v109;
            long v114;
            long v115;
            long v119;
            long v127;
            long v129;
            long v132;
            long v138;
            long v141;
            long v147;
            long v150;
            long v152;
            long v158;
            long v160;
            long v161;
            long v163;
            long v165;
            long v169;
            long v173;
            long v175;
            long v176;
            long v183;
            long v185;
            long v191;
            long v193;
            long v194;
            long v199;
            long v202;
            long v204;
            long v210;
            long v212;
            long v213;
            long v219;
            long v220;
            long v222;
            long v224;
            long v226;
            long v228;
            long v229;
            long v232;
            long v233;
            long v235;
            long v237;
            long v238;
            long v245;
            long v247;
            long v253;
            long v257;
            long v259;
            long v262;
            long v265;
            long v271;
            long v273;
            long v275;
            long v280;
            long v281;
            long v285;
            long v290;
            long v292;
            long v299;
            long v304;
            long v313;
            long v315;
            long v321;
            long v322;
            long v326;
            long v327;
            long v335;
            long v337;
            long v343;
            long v346;
            long v350;
            long v354;
            long v360;
            long v367;
            long v372;
            long v373;
            long v377;
            long v380;
            long v382;
            long v389;
            long v394;
            long v403;
            long v405;
            long v411;
            long v413;
            long v416;
            long v418;
            long v425;
            long v430;
            long v439;
            long v441;
            long v447;
            long v449;
            long v454;
            long v455;
            long v459;
            long v461;
            long v463;
            long v470;
            long v475;
            long v488;
            long v490;
            long v496;
            long v498;
            long v502;
            long v507;
            long v508;
            long v512;
            long v514;
            long v516;
            long v523;
            long v531;
            long v540;
            long v542;
            long v548;
            long v550;
            long v555;
            long v556;
            long v564;
            long v576;
            long v577;
            long v578;
            long v580;
            long v581;
            long v583;

        if (arg0 == 0) {
            // goto LABEL_121;
        }
        if (arg0.length <= 0) {
            // goto LABEL_121;
        }
        v8 = arg0[0] instanceof Integer;
        if (v8 == 0) {
            // label LABEL_121:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_338;
        }
        v578 = arg0[0].intValue();
        if (arg0 == 0) {
            // goto LABEL_338;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_339;
        }
        v15 = arg0[1] instanceof Long;
        if (v15 == 0) {
            // goto LABEL_125;
        }
        if (arg0[1] == 0) {
            // goto LABEL_338;
        }
        v578 = arg0[1].longValue();
        v22 = CES.a ^ v578;
        v23 = v22 ^ 0x6C2914BB17BC;
        if (((int)(NativeSupport.raw(91849, v576))) == 0) {
            v127 = Object.lookup();
            return;
            v129 = new Class[3];
            v132 = env;
            NativeSupport.raw(a1, v129, 0, MethodHandles.Lookup.class);
            v129[1] = String.class;
            v129[2] = MethodType.class;
            v138 = MethodType.methodType();
            v581 = v127.findStatic();
            return;
            v141 = new Class[2];
            v147 = GetStaticObjectField(Long.class);
            v141[0] = v147;
            v141[1] = Long.TYPE;
            v150 = MethodType.methodType();
            v152 = new Object[3];
            v152[0] = v127;
            v152[1] = "H";
            v152[2] = v150;
            v576 = InternalUtil.invokeMethodHandle();
            v576 = InternalUtil.spreadOf();
            v158 = NewGlobalRef(v576);
            v576 = sub_46EF4360ED20(a1, 91849, v158);
        }
        v25 = new Object[2];
        v30 = Long.valueOf();
        v25[0] = v30;
        v31 = Long.valueOf();
        v25[1] = v31;
        v35 = InternalUtil.invokeSpread();
        return;
        v37 = (int)v23;
        v580 = 3;
        v42 = Integer.valueOf(v37);
        if (((int)v23) == 0) {
            // goto LABEL_338;
        }
        // [invalid target] (int)v23[0] = /*value unresolved*/ null;
        v43 = WORD1(v23);
        v44 = Integer.valueOf(v43);
        if ((WORD1(v23)) == 0) {
            // goto LABEL_338;
        }
        WORD1(v23)[0] = /*value unresolved*/ null;
        v45 = (int)(v23 >>> 32);
        v46 = Integer.valueOf(v45);
        if ((int)(v23 <= >> 32)) {
            // goto LABEL_338;
        }
        // [invalid target] (int)(v23 >>> 32)[0] = /*value unresolved*/ null;
        v48 = Integer.valueOf(v578);
        if (v578 == 0) {
            // goto LABEL_338;
        }
        v578[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_338;
        }
        v578 = self.E(v578);
        if (v22 < 2) {
            v51 = -(v22 != 1);
        }
        v578 = v51;
        if (v22 < 2) {
            // label LABEL_55:
            if ((v578 instanceof AQ) != 0) {
                if (((int)(NativeSupport.raw(91855, v576))) != 0) {
                    // goto LABEL_58;
                }
                if (Object.class == 0) {
                    // goto LABEL_324;
                }
                if (lookup == 0) {
                    // goto LABEL_324;
                }
                v235 = Object.lookup();
                // goto LABEL_324;
                v237 = env;
                if (Class.class == 0) {
                    // goto LABEL_510;
                }
                v238 = NativeSupport.raw(a1, 3, Class.class, 0);
                v237 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_510;
                }
                NativeSupport.raw(a1, v238, 0, MethodHandles.Lookup.class);
                v237 = env;
                if (String.class == 0) {
                    // goto LABEL_510;
                }
                NativeSupport.raw(a1, v238, 1, String.class);
                v237 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_510;
                }
                NativeSupport.raw(a1, v238, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_324;
                }
                v245 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_324;
                }
                // goto LABEL_324;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_324;
                }
                v247 = env;
                if (self.findStatic == 0) {
                    v322 = NativeSupport.raw(a1);
                    // goto LABEL_325;
                }
                v564 = NativeSupport.raw(a1, "c");
                v581 = v235.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_324;
                }
                if (Object.class == 0) {
                    // goto LABEL_324;
                }
                v237 = env;
                if (Class.class != 0) {
                    v253 = NativeSupport.raw(a1, 3, Class.class, 0, v564, v245, MethodHandles.Lookup.class, v576);
                    v253[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_324;
                    }
                    v257 = env;
                    if (Long.TYPE == 0) {
                        // label LABEL_370:
                        v322 = NativeSupport.raw(a1);
                        // goto LABEL_325;
                    }
                    v259 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v253[1] = v259;
                    v253[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // label LABEL_324:
                        v322 = NativeSupport.exceptionOccurred();
                        // goto LABEL_325;
                    }
                    v262 = MethodType.methodType();
                    v237 = env;
                    v265 = NativeSupport.raw(a1, 3, Object.class, 0, v253);
                    v265[0] = v235;
                    v265[1] = "\u00fe";
                    v265[2] = v262;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_324;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_324;
                    }
                    v576 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_324;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_324;
                    }
                    v576 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_324;
                    }
                    v271 = NewGlobalRef(v576);
                    v576 = sub_46EF4360ED20(a1, 91855, v271);
                    // label LABEL_58:
                    v54 = env;
                    if (Object.class == 0) {
                        v322 = NativeSupport.raw(a1);
                        // goto LABEL_325;
                    }
                    v55 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v55[0] = v578;
                    if (Long.class == 0) {
                        // goto LABEL_324;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_324;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_324;
                    }
                    v61 = Long.valueOf();
                    v55[1] = v61;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_324;
                    }
                    v62 = Long.valueOf();
                    v55[2] = v62;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_324;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_324;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_324;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_324;
                    }
                    v66 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_324;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_324;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_324;
                    }
                    v68 = v66 instanceof Boolean;
                    if (v68 != 0) {
                        if (Boolean.class == 0) {
                            // goto LABEL_324;
                        }
                        if (self.booleanValue == 0) {
                            // goto LABEL_324;
                        }
                        if (v66 != 0) {
                            v578 = (int)(v66.booleanValue());
                            v578 = v578 == 0;
                            v578 = Boolean.valueOf(v578);
                            if (((int)(NativeSupport.raw(91859, v576))) == 0) {
                                v75 = Object.lookup();
                                return;
                                v77 = new Class[3];
                                v77[0] = MethodHandles.Lookup.class;
                                v77[1] = String.class;
                                v77[2] = MethodType.class;
                                v84 = MethodType.methodType();
                                return;
                                v581 = v75.findStatic();
                                return;
                                v89 = new Class[4];
                                v89[0] = Object.class;
                                v89[1] = Object.class;
                                v89[2] = Long.TYPE;
                                v89[3] = Long.TYPE;
                                v99 = MethodType.methodType();
                                v101 = new Object[3];
                                v101[0] = v75;
                                v101[1] = "\u00fe";
                                v101[2] = v99;
                                v576 = InternalUtil.invokeMethodHandle();
                                v576 = InternalUtil.spreadOf();
                                v107 = NewGlobalRef(v576);
                                v576 = sub_46EF4360ED20(a1, 91859, v107);
                            }
                            v109 = new Object[4];
                            v109[0] = v578;
                            v109[1] = v578;
                            v114 = Long.valueOf();
                            v109[2] = v114;
                            v115 = Long.valueOf();
                            v109[3] = v115;
                            v119 = InternalUtil.invokeSpread();
                            // goto LABEL_470;
                            // goto LABEL_324;
                        }
        }
                    v257 = env;
                    NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
                    // goto LABEL_324;
                    // goto LABEL_370;
                } else {
                    // label LABEL_510:
                }
                v322 = NativeSupport.raw(a1);
                // label LABEL_325:
                v273 = env;
                if ((NativeSupport.raw(a1, v322, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(91857, v576))) == 0) {
                        v380 = Object.lookup();
                        return;
                        v382 = new Class[3];
                        v382[0] = MethodHandles.Lookup.class;
                        v382[1] = String.class;
                        v382[2] = MethodType.class;
                        v389 = MethodType.methodType();
                        return;
                        v380.findStatic();
                        return;
                        v394 = new Class[3];
                        v394[0] = Object.class;
                        v394[1] = Long.TYPE;
                        v394[2] = Long.TYPE;
                        v403 = MethodType.methodType();
                        v405 = new Object[3];
                        v405[0] = v380;
                        v405[1] = "H";
                        v405[2] = v403;
                        v576 = InternalUtil.invokeMethodHandle();
                        v576 = InternalUtil.spreadOf();
                        v411 = NewGlobalRef(v576);
                        v576 = sub_46EF4360ED20(a1, 91857, v411);
                    }
                    v367 = new Object[3];
                    v367[0] = v322;
                    v372 = Long.valueOf();
                    v367[1] = v372;
                    v373 = Long.valueOf();
                    v367[2] = v373;
                    v377 = InternalUtil.invokeSpread();
                    if (v377 == 0) {
                        // label LABEL_338:
                        // label LABEL_339:
                        // goto LABEL_340;
                    }
                    // label LABEL_424:
                    Throw();
                    return;
                }
                // label LABEL_380:
                Throw(v322);
                return;
                // label LABEL_425:
                NativeSupport.raw(a1);
                // goto LABEL_380;
            }
            // label LABEL_125:
            // goto LABEL_339;
        }
        v578 = 0;
        if (((int)(NativeSupport.raw(91850, v576))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_216;
            }
            if (lookup == 0) {
                // goto LABEL_216;
            }
            v228 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_216;
            }
            if (AQ.class == 0) {
                // goto LABEL_216;
            }
            // goto LABEL_216;
            v326 = env;
            if (Class.class == 0) {
                // goto LABEL_514;
            }
            v327 = NativeSupport.raw(a1, 4, Class.class, 0);
            v326 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_514;
            }
            NativeSupport.raw(a1, v327, 0, MethodHandles.Lookup.class);
            v326 = env;
            if (String.class == 0) {
                // goto LABEL_514;
            }
            NativeSupport.raw(a1, v327, 1, String.class);
            v326 = env;
            if (MethodType.class == 0) {
                // goto LABEL_514;
            }
            NativeSupport.raw(a1, v327, 2, MethodType.class);
            v326 = env;
            if (Object[].class == 0) {
                // goto LABEL_514;
            }
            NativeSupport.raw(a1, v327, 3, Object[].class);
            if (MethodType.class == 0) {
                // goto LABEL_216;
            }
            if (MethodType.methodType == 0) {
                // goto LABEL_216;
            }
            v335 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_216;
            }
            // goto LABEL_216;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_216;
            }
            v337 = env;
            if (self.findStatic == 0) {
                v229 = NativeSupport.raw(a1);
                // goto LABEL_217;
            }
            NativeSupport.raw(a1, "typeSwitch");
            v583 = v228.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_216;
            }
            if (Integer.class == 0) {
                // goto LABEL_216;
            }
            v343 = env;
            if (Integer.TYPE == 0) {
                v229 = NativeSupport.raw(a1);
                // goto LABEL_217;
            }
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v326 = env;
            if (Class.class == 0) {
                // goto LABEL_514;
            }
            v346 = NativeSupport.raw(a1, 2, Class.class, 0);
            v326 = env;
            if (AY.class == 0) {
                // goto LABEL_514;
            }
            NativeSupport.raw(a1, v346, 0, AY.class);
            v346[1] = Integer.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_216;
            }
            v350 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_216;
            }
            v326 = env;
            if (Object.class == 0) {
                // label LABEL_514:
                v229 = NativeSupport.raw(a1);
                // goto LABEL_217;
            }
            v354 = NativeSupport.raw(a1, 5, Object.class, 0, v346, v335);
            v354[0] = v228;
            v354[1] = "typeSwitch";
            v354[2] = v350;
            v354[3] = AQ.class;
            v354[4] = AU.class;
            if (InternalUtil.class == 0) {
                // goto LABEL_216;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_216;
            }
            v576 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_216;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_216;
            }
            v576 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_216;
            }
            v360 = NewGlobalRef(v576);
            v576 = sub_46EF4360ED20(a1, 91850, v360);
        }
        v160 = env;
        if (Object.class == 0) {
            v233 = NativeSupport.raw(a1);
            // goto LABEL_249;
        }
        v161 = NativeSupport.raw(a1, 2, Object.class, 0);
        v161[0] = v377;
        // label LABEL_220:
        v233 = NativeSupport.exceptionOccurred();
        // label LABEL_249:
        v273 = env;
        if (Pl.class == 0) {
            // goto LABEL_425;
        }
        if ((NativeSupport.raw(a1, v233, Pl.class)) == 0) {
            // goto LABEL_380;
        }
        // goto LABEL_251;
        v165 = v163.method();
        v161[1] = v165;
        if (NativeSupport.hasException()) {
            // goto LABEL_216;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_220;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_220;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_220;
        }
        v169 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_216:
            v229 = NativeSupport.exceptionOccurred();
            // label LABEL_217:
            v232 = env;
            if (Pl.class == 0) {
                // goto LABEL_379;
            }
            if ((NativeSupport.raw(a1, v229, Pl.class)) == 0) {
                // goto LABEL_380;
            }
            // label LABEL_251:
            if (((int)(NativeSupport.raw(91854, v576))) == 0) {
                v290 = Object.lookup();
                return;
                v292 = new Class[3];
                v292[0] = MethodHandles.Lookup.class;
                v292[1] = String.class;
                v292[2] = MethodType.class;
                v299 = MethodType.methodType();
                return;
                v290.findStatic();
                return;
                v304 = new Class[3];
                v304[0] = Object.class;
                v304[1] = Long.TYPE;
                v304[2] = Long.TYPE;
                v313 = MethodType.methodType();
                v315 = new Object[3];
                v315[0] = v290;
                v315[1] = "H";
                v315[2] = v313;
                v576 = InternalUtil.invokeMethodHandle();
                v576 = InternalUtil.spreadOf();
                v321 = NewGlobalRef(v576);
                v576 = sub_46EF4360ED20(a1, 91854, v321);
            }
            v275 = new Object[3];
            v275[0] = v229;
            v280 = Long.valueOf();
            v275[1] = v280;
            v281 = Long.valueOf();
            v275[2] = v281;
            v285 = InternalUtil.invokeSpread();
            if (v285 != 0) {
                // goto LABEL_424;
            }
            // label LABEL_516:
            // label LABEL_340:
            return;
        }
        if (Integer.class == 0) {
            // goto LABEL_220;
        }
        if (self.intValue == 0) {
            // goto LABEL_220;
        }
        v577 = v169.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_216;
        }
        if (((int)v577) == 0) {
            // goto LABEL_55;
        }
        if (((int)v578) == 1) {
            if ((v578 instanceof AU) == 0) {
                // goto LABEL_516;
            }
            if (((int)(NativeSupport.raw(91861, v576))) != 0) {
                // goto LABEL_199;
            }
            if (Object.class == 0) {
                // goto LABEL_212;
            }
            if (lookup == 0) {
                // goto LABEL_212;
            }
            v173 = Object.lookup();
            // goto LABEL_212;
            v175 = env;
            if (Class.class == 0) {
                // goto LABEL_375;
            }
            v176 = NativeSupport.raw(a1, 3, Class.class, 0);
            v175 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_375;
            }
            NativeSupport.raw(a1, v176, 0, MethodHandles.Lookup.class);
            v175 = env;
            if (String.class == 0) {
                // goto LABEL_375;
            }
            NativeSupport.raw(a1, v176, 1, String.class);
            v175 = env;
            if (MethodType.class == 0) {
                // goto LABEL_375;
            }
            NativeSupport.raw(a1, v176, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_212;
            }
            v183 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_212;
            }
            // goto LABEL_212;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_212;
            }
            v185 = env;
            if (self.findStatic == 0) {
                v226 = NativeSupport.raw(a1);
                // goto LABEL_376;
            }
            NativeSupport.raw(a1, "c");
            v581 = v173.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_212;
            }
            if (Boolean.class == 0) {
                // goto LABEL_212;
            }
            v191 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v175 = env;
            // label LABEL_375:
            v226 = NativeSupport.raw(a1);
            // label LABEL_376:
            v232 = env;
            if ((NativeSupport.raw(a1, v226, Pl.class)) == 0) {
                // goto LABEL_380;
            }
            // label LABEL_385:
            if (((int)(NativeSupport.raw(91863, v576))) == 0) {
                v416 = Object.lookup();
                return;
                v418 = new Class[3];
                v418[0] = MethodHandles.Lookup.class;
                v418[1] = String.class;
                v418[2] = MethodType.class;
                v425 = MethodType.methodType();
                return;
                v416.findStatic();
                return;
                v430 = new Class[3];
                v430[0] = Object.class;
                v430[1] = Long.TYPE;
                v430[2] = Long.TYPE;
                v439 = MethodType.methodType();
                v441 = new Object[3];
                v441[0] = v416;
                v441[1] = "H";
                v441[2] = v439;
                v576 = InternalUtil.invokeMethodHandle();
                v576 = InternalUtil.spreadOf();
                v447 = NewGlobalRef(v576);
                v576 = sub_46EF4360ED20(a1, 91863, v447);
            }
            v449 = new Object[3];
            v449[0] = v226;
            v454 = Long.valueOf();
            v449[1] = v454;
            v455 = Long.valueOf();
            v449[2] = v455;
            v459 = InternalUtil.invokeSpread();
            if (v459 != 0) {
                // goto LABEL_424;
            }
            // goto LABEL_516;
            // label LABEL_379:
            NativeSupport.raw(a1);
            // goto LABEL_380;
            NativeSupport.raw(a1, v193, 0, v194);
            if (Long.class == 0) {
                // goto LABEL_212;
            }
            v191 = env;
            v199 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v193[1] = v199;
            v193[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_212;
            }
            v202 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_212;
            }
            v175 = env;
            v204 = NativeSupport.raw(a1, 3, Object.class, 0, v193, v183);
            v204[0] = v173;
            v204[1] = "\u00fe";
            v204[2] = v202;
            if (InternalUtil.class == 0) {
                // goto LABEL_212;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_212;
            }
            v576 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_212;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_212;
            }
            v576 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_212;
            }
            v210 = NewGlobalRef(v576);
            v576 = sub_46EF4360ED20(a1, 91861, v210);
            // label LABEL_199:
            v212 = env;
            if (Object.class == 0) {
                v413 = NativeSupport.raw(a1);
                // label LABEL_383:
                v273 = env;
                if (Pl.class == 0) {
                    // goto LABEL_425;
                }
                if ((NativeSupport.raw(a1, v413, Pl.class)) == 0) {
                    // goto LABEL_380;
                }
                // goto LABEL_385;
            }
            v213 = NativeSupport.raw(a1, 3, Object.class, 0);
            v213[0] = 0x157D58DB44F636A9;
            if (Long.class == 0) {
                // goto LABEL_382;
            }
            if (Long.class == 0) {
                // goto LABEL_382;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_382;
            }
            v219 = Long.valueOf();
            v213[1] = v219;
            if (NativeSupport.hasException()) {
                // goto LABEL_212;
            }
            v220 = Long.valueOf();
            v213[2] = v220;
            if (NativeSupport.hasException()) {
                // goto LABEL_212;
            }
            // label LABEL_382:
            v413 = NativeSupport.exceptionOccurred();
            // goto LABEL_383;
            v224 = v222.method();
            v578 = (int)(v224.booleanValue());
            v578 = v578 == 0;
            if (((int)(NativeSupport.raw(91865, v576))) == 0) {
                v461 = Object.lookup();
                return;
                v463 = new Class[3];
                v463[0] = MethodHandles.Lookup.class;
                v463[1] = String.class;
                v463[2] = MethodType.class;
                v470 = MethodType.methodType();
                return;
                v581 = v461.findStatic();
                return;
                v475 = new Class[4];
                v475[0] = Object.class;
                v475[1] = Boolean.TYPE;
                v475[2] = Long.TYPE;
                v475[3] = Long.TYPE;
                v488 = MethodType.methodType();
                v490 = new Object[3];
                v490[0] = v461;
                v490[1] = "\u00fe";
                v490[2] = v488;
                v576 = InternalUtil.invokeMethodHandle();
                v576 = InternalUtil.spreadOf();
                v496 = NewGlobalRef(v576);
                v576 = sub_46EF4360ED20(a1, 91865, v496);
            }
            v498 = new Object[4];
            v498[0] = v459;
            v502 = Boolean.valueOf();
            v498[1] = v502;
            v507 = Long.valueOf();
            v498[2] = v507;
            v508 = Long.valueOf();
            v498[3] = v508;
            v512 = InternalUtil.invokeSpread();
            // goto LABEL_470;
            // goto LABEL_212;
            // goto LABEL_382;
            // label LABEL_212:
            v226 = NativeSupport.exceptionOccurred();
            // goto LABEL_376;
            // goto LABEL_375;
            v226 = NativeSupport.raw(a1);
            // goto LABEL_376;
        }
        // label LABEL_470:
        if (((int)(NativeSupport.raw(91866, v576))) == 0) {
            v514 = Object.lookup();
            return;
            v516 = new Class[3];
            v516[0] = MethodHandles.Lookup.class;
            v516[1] = String.class;
            v516[2] = MethodType.class;
            v523 = MethodType.methodType();
            return;
            v514.findStatic();
            v531 = new Class[3];
            v531[0] = Object.class;
            v531[1] = Long.TYPE;
            v531[2] = Long.TYPE;
            v540 = MethodType.methodType();
            v542 = new Object[3];
            v542[0] = v514;
            v542[1] = "\u00fe";
            v542[2] = v540;
            v576 = InternalUtil.invokeMethodHandle();
            v576 = InternalUtil.spreadOf();
            v548 = NewGlobalRef(v576);
            v576 = sub_46EF4360ED20(a1, 91866, v548);
        }
        v550 = new Object[3];
        v550[0] = self;
        v555 = Long.valueOf();
        v550[1] = v555;
        v556 = Long.valueOf();
        v550[2] = v556;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3712ff90  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void P(Object[] arg0) {
            byte v8;
            byte v15;
            long v22;
            long v23;
            long v25;
            long v30;
            long v31;
            long v35;
            long v37;
            long v42;
            long v43;
            long v44;
            long v45;
            long v46;
            long v48;
            byte v55;
            long v59;
            long v61;
            long v68;
            long v76;
            long v89;
            long v91;
            long v97;
            long v99;
            long v103;
            long v108;
            long v109;
            long v114;
            long v119;
            long v120;
            long v132;
            long v135;
            long v140;
            long v144;
            long v150;
            long v153;
            long v155;
            long v161;
            long v162;
            long v164;
            long v166;
            long v171;
            long v172;
            long v176;
            long v179;
            long v181;
            long v188;
            long v196;
            long v205;
            long v207;
            long v213;
            long v215;
            long v217;
            long v224;
            long v229;
            long v238;
            long v240;
            long v246;
            long v258;
            long v260;
            long v262;
            long v263;

        if (arg0 == 0) {
            // goto LABEL_122;
        }
        if (arg0.length <= 0) {
            // goto LABEL_122;
        }
        v8 = arg0[0] instanceof Integer;
        if (v8 == 0) {
            // label LABEL_122:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_166;
        }
        v260 = arg0[0].intValue();
        if (arg0 == 0) {
            // goto LABEL_166;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_167;
        }
        v15 = arg0[1] instanceof Long;
        if (v15 == 0) {
            // goto LABEL_167;
        }
        if (arg0[1] == 0) {
            // goto LABEL_166;
        }
        v260 = arg0[1].longValue();
        v22 = CES.a ^ v260;
        v23 = v22 ^ 0x742A6CB242A7;
        if (((int)(NativeSupport.raw(91848, v258))) == 0) {
            v263 = Object.lookup();
            return;
            v132 = new Class[3];
            v135 = env;
            NativeSupport.raw(a1, v132, 0, MethodHandles.Lookup.class);
            v132[1] = String.class;
            v132[2] = MethodType.class;
            v140 = MethodType.methodType();
            v263 = v263.findStatic();
            return;
            v144 = new Class[2];
            v150 = GetStaticObjectField(Long.class);
            v144[0] = v150;
            v144[1] = Long.TYPE;
            v153 = MethodType.methodType();
            v155 = new Object[3];
            v155[0] = v263;
            v155[1] = "H";
            v155[2] = v153;
            v258 = InternalUtil.invokeMethodHandle();
            v258 = InternalUtil.spreadOf();
            v161 = NewGlobalRef(v258);
            v258 = sub_46EF4360ED20(a1, 91848, v161);
        }
        v25 = new Object[2];
        v30 = Long.valueOf();
        v25[0] = v30;
        v31 = Long.valueOf();
        v25[1] = v31;
        v35 = InternalUtil.invokeSpread();
        return;
        v37 = (int)v23;
        v262 = 3;
        v42 = Integer.valueOf(v37);
        if (((int)v23) == 0) {
            // goto LABEL_166;
        }
        // [invalid target] (int)v23[0] = /*value unresolved*/ null;
        v43 = WORD1(v23);
        v44 = Integer.valueOf(v43);
        if ((WORD1(v23)) == 0) {
            // goto LABEL_166;
        }
        WORD1(v23)[0] = /*value unresolved*/ null;
        v45 = (int)(v23 >>> 32);
        v46 = Integer.valueOf(v45);
        if ((int)(v23 <= >> 32)) {
            // goto LABEL_166;
        }
        // [invalid target] (int)(v23 >>> 32)[0] = /*value unresolved*/ null;
        v48 = Integer.valueOf(v260);
        if (v260 == 0) {
            // goto LABEL_166;
        }
        v260[0] = /*value unresolved*/ null;
        v260 = self.E(v260);
        if (bZ.class == 0) {
            v162 = NativeSupport.exceptionOccurred();
            v164 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v162, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(91851, v258))) == 0) {
                        v215 = Object.lookup();
                        return;
                        v217 = new Class[3];
                        v217[0] = MethodHandles.Lookup.class;
                        v217[1] = String.class;
                        v217[2] = MethodType.class;
                        v224 = MethodType.methodType();
                        return;
                        v215.findStatic();
                        return;
                        v229 = new Class[3];
                        v229[0] = Object.class;
                        v229[1] = Long.TYPE;
                        v229[2] = Long.TYPE;
                        v238 = MethodType.methodType();
                        v240 = new Object[3];
                        v240[0] = v215;
                        v240[1] = "H";
                        v240[2] = v238;
                        v258 = InternalUtil.invokeMethodHandle();
                        v258 = InternalUtil.spreadOf();
                        v246 = NewGlobalRef(v258);
                        v258 = sub_46EF4360ED20(a1, 91851, v246);
                    }
                    v166 = new Object[3];
                    v166[0] = v162;
                    v171 = Long.valueOf();
                    v166[1] = v171;
                    v172 = Long.valueOf();
                    v166[2] = v172;
                    v176 = InternalUtil.invokeSpread();
                    if (v176 != 0) {
                        Throw();
                        return;
                    }
                    // goto LABEL_166;
                }
            } else {
                NativeSupport.raw(a1);
            }
            Throw(v162);
            return;
        }
        if ((v176 != 0) && ((v176 instanceof bZ) != 0)) {
            if ((v260 instanceof bZ) != 0) {
                if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
                    // goto LABEL_232;
                }
                v55 = arg0[2] instanceof Integer;
                if (v55 != 0) {
                    if (arg0[2] != 0) {
                        v260 = arg0[2].intValue();
                        if (((int)(NativeSupport.raw(91852, v258))) == 0) {
                            v59 = Object.lookup();
                            return;
                            v61 = new Class[3];
                            v61[0] = MethodHandles.Lookup.class;
                            v61[1] = String.class;
                            v61[2] = MethodType.class;
                            v68 = MethodType.methodType();
                            return;
                            v263 = v59.findStatic();
                            v76 = new Class[4];
                            v76[0] = Object.class;
                            v76[1] = Integer.TYPE;
                            v76[2] = Long.TYPE;
                            v76[3] = Long.TYPE;
                            v89 = MethodType.methodType();
                            v91 = new Object[3];
                            v91[0] = v59;
                            v91[1] = "\u00fe";
                            v91[2] = v89;
                            v258 = InternalUtil.invokeMethodHandle();
                            v258 = InternalUtil.spreadOf();
                            v97 = NewGlobalRef(v258);
                            v258 = sub_46EF4360ED20(a1, 91852, v97);
                        }
                        v99 = new Object[4];
                        v99[0] = v260;
                        v103 = Integer.valueOf();
                        v99[1] = v103;
                        v108 = Long.valueOf();
                        v99[2] = v108;
                        v109 = Long.valueOf();
                        v99[3] = v109;
                        InternalUtil.invokeSpread();
                        // goto LABEL_109;
                    }
                    // label LABEL_232:
                    return;
                }
        }
            // goto LABEL_232;
        }
        // label LABEL_109:
        if (((int)(NativeSupport.raw(91853, v258))) == 0) {
            v179 = Object.lookup();
            return;
            v181 = new Class[3];
            v181[0] = MethodHandles.Lookup.class;
            v181[1] = String.class;
            v181[2] = MethodType.class;
            v188 = MethodType.methodType();
            return;
            v179.findStatic();
            v196 = new Class[3];
            v196[0] = Object.class;
            v196[1] = Long.TYPE;
            v196[2] = Long.TYPE;
            v205 = MethodType.methodType();
            v207 = new Object[3];
            v207[0] = v179;
            v207[1] = "\u00fe";
            v207[2] = v205;
            v258 = InternalUtil.invokeMethodHandle();
            v258 = InternalUtil.spreadOf();
            v213 = NewGlobalRef(v258);
            v258 = sub_46EF4360ED20(a1, 91853, v213);
        }
        v114 = new Object[3];
        v114[0] = self;
        v119 = Long.valueOf();
        v114[1] = v119;
        v120 = Long.valueOf();
        v114[2] = v120;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef37132de0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void J(Object[] arg0) {
            long v9;
            byte v11;
            double v14;
            byte v19;
            byte v26;
            int v28;
            double v32;
            int v33;
            long v35;
            long v40;
            long v41;
            long v45;
            long v47;
            long v52;
            long v53;
            long v54;
            long v55;
            long v56;
            long v58;
            long v64;
            long v66;
            long v72;
            long v77;
            long v90;
            long v92;
            long v98;
            long v100;
            long v104;
            long v109;
            long v110;
            long v114;
            long v116;
            long v118;
            long v125;
            long v133;
            long v142;
            long v144;
            long v150;
            long v152;
            long v157;
            long v158;
            long v167;
            long v170;
            long v175;
            long v179;
            long v185;
            long v188;
            long v190;
            long v196;
            long v197;
            long v199;
            long v201;
            long v203;
            long v210;
            long v215;
            long v224;
            long v226;
            long v232;
            long v234;
            long v239;
            long v240;
            long v244;
            long v254;
            double v256;
            Object[] v257 = new Object[6];
            long v258;
            long v260;

        if (arg0 == 0.0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 2) {
            // goto LABEL_5;
        }
        v9 = COERCE_DOUBLE(arg0[2]);
        v11 = v9 instanceof Float;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (v9 == 0.0) {
            // goto LABEL_223;
        }
        v14 = v9.floatValue();
        v256 = (int)v14;
        if (arg0 == 0.0) {
            // goto LABEL_223;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_153;
        }
        v256 = COERCE_DOUBLE(arg0[0]);
        v19 = COERCE_DOUBLE(v256) instanceof Long;
        if (v19 == 0) {
            // label LABEL_154:
            // goto LABEL_224;
        }
        if (v256 == 0.0) {
            // goto LABEL_223;
        }
        v256 = COERCE_DOUBLE(v256.longValue());
        if (arg0 == 0.0) {
            // goto LABEL_223;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // label LABEL_153:
            // goto LABEL_224;
        }
        v256 = COERCE_DOUBLE(arg0[1]);
        v26 = COERCE_DOUBLE(v256) instanceof Integer;
        if (v26 == 0) {
            // goto LABEL_154;
        }
        if (v256 == 0.0) {
            // goto LABEL_223;
        }
        v256 = v256.intValue();
        v28 = (int)v256;
        arg0 = COERCE_DOUBLE(CES.a);
        v32 = arg0 ^ v256;
        v33 = ((int)v32) ^ 0xF920C7E3;
        arg0 = -3.2093107979259974e25;
        if (((int)(NativeSupport.raw(91856, v254))) == 0) {
            v260 = Object.lookup();
            return;
            v167 = new Class[3];
            v170 = env;
            NativeSupport.raw(a1, v167, 0, MethodHandles.Lookup.class);
            v167[1] = String.class;
            v167[2] = MethodType.class;
            v175 = MethodType.methodType();
            v260 = v260.findStatic();
            return;
            v179 = new Class[2];
            v185 = GetStaticObjectField(Long.class);
            v179[0] = v185;
            v179[1] = Long.TYPE;
            v188 = MethodType.methodType();
            v190 = new Object[3];
            v190[0] = v260;
            v190[1] = "H";
            v190[2] = v188;
            v254 = InternalUtil.invokeMethodHandle();
            v254 = InternalUtil.spreadOf();
            v196 = NewGlobalRef(v254);
            v254 = sub_46EF4360ED20(a1, 91856, v196);
        }
        v35 = new Object[2];
        v40 = Long.valueOf();
        v35[0] = v40;
        v41 = Long.valueOf();
        v35[1] = v41;
        v45 = InternalUtil.invokeSpread();
        return;
        v47 = (int)v33;
        v258 = 3;
        v52 = Integer.valueOf(v47);
        if (((int)v33) == 0) {
            // goto LABEL_223;
        }
        // [invalid target] (int)v33[0] = /*value unresolved*/ null;
        v53 = HIWORD(v33);
        v54 = Integer.valueOf(v53);
        if ((HIWORD(v33)) == 0) {
            // goto LABEL_223;
        }
        HIWORD(v33)[0] = /*value unresolved*/ null;
        v55 = (v32 ^ 0x5EF5F920C7E3) >> 32;
        v56 = Integer.valueOf(v55);
        // [invalid target] if ((v32 ^ 0x5EF5F920C7E3) <= > 32) {
            // goto LABEL_223;
        }
        // [invalid target] (v32 ^ 0x5EF5F920C7E3) >> 32[0] = /*value unresolved*/ null;
        v58 = Integer.valueOf(v28);
        if (v28 == 0) {
            // goto LABEL_223;
        }
        v28[0] = /*value unresolved*/ null;
        if (self == 0.0) {
            // goto LABEL_223;
        }
        v256 = COERCE_DOUBLE(COERCE_DOUBLE(self).E(v28));
        v45 = v256;
        if (bN.class == 0) {
            v197 = NativeSupport.exceptionOccurred();
            v199 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v197, Pl.class)) != 0) {
                    v256 = -1.1130688468062066e25;
                    v28 = v32;
                    if (((int)(NativeSupport.raw(91858, v254))) == 0) {
                        v201 = Object.lookup();
                        return;
                        v203 = new Class[3];
                        v203[0] = MethodHandles.Lookup.class;
                        v203[1] = String.class;
                        v203[2] = MethodType.class;
                        v210 = MethodType.methodType();
                        return;
                        v201.findStatic();
                        return;
                        v215 = new Class[3];
                        v215[0] = Object.class;
                        v215[1] = Long.TYPE;
                        v215[2] = Long.TYPE;
                        v224 = MethodType.methodType();
                        v226 = new Object[3];
                        v226[0] = v201;
                        v226[1] = "H";
                        v226[2] = v224;
                        v254 = InternalUtil.invokeMethodHandle();
                        v254 = InternalUtil.spreadOf();
                        v232 = NewGlobalRef(v254);
                        v254 = sub_46EF4360ED20(a1, 91858, v232);
                    }
                    v234 = new Object[3];
                    v234[0] = v197;
                    v239 = Long.valueOf();
                    v234[1] = v239;
                    v240 = Long.valueOf();
                    v234[2] = v240;
                    v244 = InternalUtil.invokeSpread();
                    if (v244 != 0.0) {
                        Throw();
                        return;
                    }
                    // label LABEL_223:
                    // label LABEL_224:
                    return;
                }
            } else {
                NativeSupport.raw(a1);
            }
            Throw(v197);
            return;
        }
        if ((v244 != 0.0) && ((v244 instanceof bN) != 0)) {
            if ((v256 instanceof bN) == 0) {
                return;
            }
            v257 = v32;
            if (((int)(NativeSupport.raw(91860, v254))) == 0) {
                v64 = Object.lookup();
                return;
                v66 = new Class[3];
                v66[0] = MethodHandles.Lookup.class;
                v66[1] = String.class;
                v66[2] = MethodType.class;
                v72 = MethodType.methodType();
                return;
                v260 = v64.findStatic();
                return;
                v77 = new Class[4];
                v77[0] = Object.class;
                v77[1] = Double.TYPE;
                v77[2] = Long.TYPE;
                v77[3] = Long.TYPE;
                v90 = MethodType.methodType();
                v92 = new Object[3];
                v92[0] = v64;
                v92[1] = "\u00fe";
                v92[2] = v90;
                v254 = InternalUtil.invokeMethodHandle();
                v254 = InternalUtil.spreadOf();
                v98 = NewGlobalRef(v254);
                v254 = sub_46EF4360ED20(a1, 91860, v98);
            }
            v100 = new Object[4];
            v100[0] = v256;
            v104 = Double.valueOf();
            v100[1] = v104;
            v109 = Long.valueOf();
            v100[2] = v109;
            v110 = Long.valueOf();
            v100[3] = v110;
            v114 = InternalUtil.invokeSpread();
        }
        v256 = -1.0490130513050096e25;
        0xC522FECA384C4E44 = v32;
        if (((int)(NativeSupport.raw(91862, v254))) == 0) {
            v116 = Object.lookup();
            return;
            v118 = new Class[3];
            v118[0] = MethodHandles.Lookup.class;
            v118[1] = String.class;
            v118[2] = MethodType.class;
            v125 = MethodType.methodType();
            return;
            v116.findStatic();
            v133 = new Class[3];
            v133[0] = Object.class;
            v133[1] = Long.TYPE;
            v133[2] = Long.TYPE;
            v142 = MethodType.methodType();
            v144 = new Object[3];
            v144[0] = v116;
            v144[1] = "\u00fe";
            v144[2] = v142;
            v254 = InternalUtil.invokeMethodHandle();
            v254 = InternalUtil.spreadOf();
            v150 = NewGlobalRef(v254);
            v254 = sub_46EF4360ED20(a1, 91862, v150);
        }
        v152 = new Object[3];
        v152[0] = self;
        v157 = Long.valueOf();
        v152[1] = v157;
        v158 = Long.valueOf();
        v152[2] = v158;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef37135bf0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void B(Object[] arg0) {
            byte v11;
            byte v18;
            long v25;
            long v27;
            long v32;
            long v33;
            long v34;
            long v35;
            long v36;
            long v38;
            long v42;
            long v47;
            long v48;
            long v58;
            long v60;
            long v67;
            long v75;
            long v84;
            long v86;
            long v92;
            long v96;
            long v98;
            Object[] v99 = new Object[9];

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
            // goto LABEL_59;
        }
        v96 = arg0[1].longValue();
        if (arg0 == 0) {
            // goto LABEL_59;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_60;
        }
        v18 = arg0[0] instanceof Integer;
        if (v18 == 0) {
            // label LABEL_60:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_59;
        }
        v96 = arg0[0].intValue();
        v25 = CES.a ^ v96;
        return;
        v27 = (__int16)(v25 ^ 0xE815);
        v98 = 3;
        v32 = Integer.valueOf(v27);
        // [invalid target] if (((__int16)(v25 ^ 0xE815)) == 0) {
            // goto LABEL_59;
        }
        // [invalid target] (__int16)(v25 ^ 0xE815)[0] = /*value unresolved*/ null;
        v33 = (((int)v25) ^ 0x62E815) >> 16;
        v34 = Integer.valueOf(v33);
        // [invalid target] if ((((int)v25) ^ 0x62E815) <= > 16) {
            // goto LABEL_59;
        }
        // [invalid target] (((int)v25) ^ 0x62E815) >> 16[0] = /*value unresolved*/ null;
        v35 = (v25 ^ 0x16700062E815) >> 32;
        v36 = Integer.valueOf(v35);
        // [invalid target] if ((v25 ^ 0x16700062E815) <= > 32) {
            // goto LABEL_59;
        }
        // [invalid target] (v25 ^ 0x16700062E815) >> 32[0] = /*value unresolved*/ null;
        v38 = Integer.valueOf(v96);
        if (v96 == 0) {
            // goto LABEL_59;
        }
        v96[0] = /*value unresolved*/ null;
        if (self == 0) {
            // label LABEL_59:
            // goto LABEL_60;
        }
        v96 = self.E(v96);
        self.p = v96;
        if (((int)(NativeSupport.raw(91864, stack))) == 0) {
            v58 = Object.lookup();
            return;
            v60 = new Class[3];
            v60[0] = MethodHandles.Lookup.class;
            v60[1] = String.class;
            v60[2] = MethodType.class;
            v67 = MethodType.methodType();
            return;
            v58.findStatic();
            v75 = new Class[3];
            v75[0] = Object.class;
            v75[1] = Long.TYPE;
            v75[2] = Long.TYPE;
            v84 = MethodType.methodType();
            v86 = new Object[3];
            v86[0] = v58;
            v86[1] = "\u00fe";
            v86[2] = v84;
            v92 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v42 = new Object[3];
        v42[0] = self;
        v47 = Long.valueOf();
        v42[1] = v47;
        v48 = Long.valueOf();
        v42[2] = v48;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef37136da0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void G(Object[] arg0) {
            byte v10;
            long v14;
            byte v17;
            long v23;
            long v25;
            long v30;
            long v31;
            long v35;
            byte v38;
            long v41;
            long v45;
            long v50;
            long v51;
            long v55;
            long v59;
            long v64;
            long v65;
            long v66;
            long v67;
            long v68;
            long v70;
            long v76;
            long v78;
            long v79;
            long v85;
            long v87;
            long v90;
            long v94;
            long v96;
            long v99;
            long v101;
            long v107;
            long v109;
            long v110;
            long v116;
            long v117;
            long v119;
            long v121;
            long v122;
            long v127;
            long v129;
            long v136;
            long v141;
            long v147;
            long v150;
            long v152;
            long v158;
            long v160;
            long v162;
            long v169;
            long v174;
            long v179;
            long v188;
            long v190;
            long v196;
            long v197;
            long v199;
            long v201;
            long v203;
            long v210;
            long v215;
            long v224;
            long v226;
            long v232;
            long v236;
            long v243;
            long v245;
            long v246;
            long v249;
            long v253;
            long v255;
            long v261;
            long v262;
            long v267;
            long v269;
            long v272;
            long v274;
            long v280;
            long v282;
            long v284;
            long v285;
            long v291;
            long v293;
            long v296;
            long v297;
            long v301;
            long v303;
            long v306;
            long v308;
            long v314;
            byte v315;
            long v316;
            long v319;
            long v321;
            long v327;
            long v328;
            long v332;
            long v333;
            long v336;
            long v338;
            long v344;
            long v345;
            long v349;
            long v351;
            byte v354;
            long v356;
            long v358;
            long v359;
            long v365;
            long v367;
            long v371;
            long v375;
            long v377;
            long v380;
            long v382;
            long v388;
            long v390;
            long v396;
            long v397;
            long v402;
            long v404;
            long v406;
            long v408;
            long v409;
            long v412;
            long v416;
            long v418;
            long v423;
            long v425;
            long v431;
            long v435;
            long v445;
            long v447;
            long v453;
            long v455;
            long v460;
            long v461;
            long v465;
            long v470;
            long v475;
            long v478;
            long v482;
            long v483;
            long v488;
            long v490;
            long v493;
            long v495;
            long v501;
            long v504;
            long v506;
            long v507;
            long v510;
            long v514;
            long v516;
            long v522;
            long v523;
            long v524;
            long v528;
            long v530;
            long v533;
            long v535;
            long v541;
            long v542;
            long v544;
            long v550;
            long v551;
            long v555;
            long v556;
            long v559;
            long v561;
            long v568;
            long v573;
            long v582;
            long v584;
            long v591;
            long v596;
            long v597;
            long v601;
            long v603;
            long v605;
            long v611;
            long v612;
            long v616;
            long v618;
            long v620;
            long v625;
            long v631;
            long v633;
            long v635;
            long v636;
            long v639;
            long v643;
            long v644;
            long v646;
            long v647;
            long v648;
            int v650;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 2) {
            // goto LABEL_5;
        }
        v10 = arg0[2] instanceof Long;
        if (v10 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[2] == 0) {
            // goto LABEL_572;
        }
        v14 = arg0[2].longValue();
        if (arg0 == 0) {
            // goto LABEL_572;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_123;
        }
        v17 = arg0[0] instanceof Integer;
        if (v17 == 0) {
            // label LABEL_124:
            // label LABEL_125:
            // goto LABEL_573;
        }
        if (arg0[0] == 0) {
            // goto LABEL_572;
        }
        v650 = arg0[0].intValue();
        v23 = CES.a ^ v14;
        if (((int)(NativeSupport.raw(91867, v643))) == 0) {
            v127 = Object.lookup();
            return;
            v129 = new Class[3];
            v129[0] = MethodHandles.Lookup.class;
            v129[1] = String.class;
            v129[2] = MethodType.class;
            v136 = MethodType.methodType();
            v647 = v127.findStatic();
            return;
            v141 = new Class[2];
            v147 = GetStaticObjectField(Long.class);
            v141[0] = v147;
            v141[1] = Long.TYPE;
            v150 = MethodType.methodType();
            v152 = new Object[3];
            v152[0] = v127;
            v152[1] = "H";
            v152[2] = v150;
            v643 = InternalUtil.invokeMethodHandle();
            v643 = InternalUtil.spreadOf();
            v158 = NewGlobalRef(v643);
            v643 = sub_46EF4360ED20(a1, 91867, v158);
        }
        v25 = new Object[2];
        v30 = Long.valueOf();
        v25[0] = v30;
        v31 = Long.valueOf();
        v25[1] = v31;
        v35 = InternalUtil.invokeSpread();
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // label LABEL_123:
            // goto LABEL_573;
        }
        v38 = arg0[1] instanceof Integer;
        if (v38 == 0) {
            // goto LABEL_124;
        }
        if (arg0[1] == 0) {
            // goto LABEL_572;
        }
        if (((int)(NativeSupport.raw(91869, v643))) == 0) {
            v160 = Object.lookup();
            return;
            v162 = new Class[3];
            v162[0] = MethodHandles.Lookup.class;
            v162[1] = String.class;
            v162[2] = MethodType.class;
            v169 = MethodType.methodType();
            return;
            v160.findStatic();
            return;
            v174 = new Class[3];
            v179 = env;
            NativeSupport.raw(a1, v174, 0, Integer.TYPE);
            v174[1] = Long.TYPE;
            v174[2] = Long.TYPE;
            v188 = MethodType.methodType();
            v190 = new Object[3];
            v190[0] = v160;
            v190[1] = "H";
            v190[2] = v188;
            v643 = InternalUtil.invokeMethodHandle();
            v643 = InternalUtil.spreadOf();
            v196 = NewGlobalRef(v643);
            v643 = sub_46EF4360ED20(a1, 91869, v196);
        }
        v41 = new Object[3];
        v45 = Integer.valueOf();
        v41[0] = v45;
        v50 = Long.valueOf();
        v41[1] = v50;
        v51 = Long.valueOf();
        v41[2] = v51;
        v55 = InternalUtil.invokeSpread();
        return;
        v59 = (__int16)(v648 ^ 0x78B0);
        v646 = 3;
        v64 = Integer.valueOf(v59);
        // [invalid target] if (((__int16)(v648 ^ 0x78B0)) == 0) {
            // goto LABEL_572;
        }
        // [invalid target] (__int16)(v648 ^ 0x78B0)[0] = /*value unresolved*/ null;
        v65 = (((int)v23) ^ 0x64D478B0) >> 16;
        v66 = Integer.valueOf(v65);
        // [invalid target] if ((((int)v23) ^ 0x64D478B0) <= > 16) {
            // goto LABEL_572;
        }
        // [invalid target] (((int)v23) ^ 0x64D478B0) >> 16[0] = /*value unresolved*/ null;
        v67 = (v23 ^ 0x21164D478B0) >> 32;
        v68 = Integer.valueOf(v67);
        // [invalid target] if ((v23 ^ 0x21164D478B0) <= > 32) {
            // goto LABEL_572;
        }
        // [invalid target] (v23 ^ 0x21164D478B0) >> 32[0] = /*value unresolved*/ null;
        v70 = Integer.valueOf(v650);
        if (v650 == 0) {
            // goto LABEL_572;
        }
        v650[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_572;
        }
        v644 = self.E(v650);
        if (bE.class == 0) {
            v197 = NativeSupport.exceptionOccurred();
            v199 = env;
            if ((NativeSupport.raw(a1, v197, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(91871, v643))) != 0) {
                    // goto LABEL_561;
                }
                v201 = Object.lookup();
                return;
                v203 = new Class[3];
                v203[0] = MethodHandles.Lookup.class;
                v203[1] = String.class;
                v203[2] = MethodType.class;
                v210 = MethodType.methodType();
                return;
                v201.findStatic();
                return;
                v215 = new Class[3];
                v215[0] = Object.class;
                v215[1] = Long.TYPE;
                v215[2] = Long.TYPE;
                v224 = MethodType.methodType();
                v226 = new Object[3];
                v226[0] = v201;
                v226[1] = "H";
                v226[2] = v224;
                v643 = InternalUtil.invokeMethodHandle();
                v643 = InternalUtil.spreadOf();
                v232 = NewGlobalRef(v643);
                // goto LABEL_560;
            }
            // goto LABEL_608;
            // label LABEL_607:
            NativeSupport.raw(a1);
            // goto LABEL_608;
        }
        if ((v197 == 0) || ((v197 instanceof bE) == 0)) {
            // label LABEL_439:
            return;
            v470 = Long.valueOf(v23 ^ 0x57AEEE2F9CBC);
        // [invalid target] v23 ^ 0x57AEEE2F9CBC[0] = /*value unresolved*/ null;
            v475 = Integer.valueOf(v650);
            if (v650 != 0) {
                v650[0] = /*value unresolved*/ null;
                self.M(v650);
                return;
            }
            // goto LABEL_572;
        }
        if ((v644 instanceof bE) == 0) {
            // goto LABEL_125;
        }
        if (((int)(NativeSupport.raw(91872, v643))) != 0) {
            // goto LABEL_110;
        }
        if (Object.class == 0) {
            // goto LABEL_121;
        }
        if (lookup == 0) {
            // goto LABEL_121;
        }
        v76 = Object.lookup();
        // goto LABEL_121;
        v78 = env;
        if (Class.class == 0) {
            // goto LABEL_215;
        }
        v79 = NativeSupport.raw(a1, 3, Class.class, 0);
        v78 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_215;
        }
        NativeSupport.raw(a1, v79, 0, MethodHandles.Lookup.class);
        v78 = env;
        if (String.class == 0) {
            // goto LABEL_215;
        }
        NativeSupport.raw(a1, v79, 1, String.class);
        v78 = env;
        if (MethodType.class == 0) {
            // goto LABEL_215;
        }
        NativeSupport.raw(a1, v79, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_121;
        }
        v85 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_121;
        }
        // goto LABEL_121;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_121;
        }
        v87 = env;
        if (self.findStatic == 0) {
            v122 = NativeSupport.raw(a1);
            // goto LABEL_216;
        }
        v625 = NativeSupport.raw(a1, "c");
        v647 = v76.findStatic();
        // goto LABEL_121;
        v78 = env;
        if (Class.class == 0) {
            // goto LABEL_215;
        }
        v90 = NativeSupport.raw(a1, 2, Class.class, 0, v625, v85, MethodHandles.Lookup.class);
        if (Long.class == 0) {
            // label LABEL_121:
            v122 = NativeSupport.exceptionOccurred();
            // goto LABEL_216;
        }
        v94 = env;
        if (Long.TYPE == 0) {
            v122 = NativeSupport.raw(a1);
            // goto LABEL_216;
        }
        v96 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v90[0] = v96;
        v90[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_121;
        }
        v99 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_121;
        }
        v78 = env;
        if (Object.class == 0) {
            // label LABEL_215:
            v122 = NativeSupport.raw(a1);
            // label LABEL_216:
            v236 = env;
            if ((NativeSupport.raw(a1, v122, Pl.class)) == 0) {
                if ((v122 instanceof Pl) == 0) {
                    // goto LABEL_608;
                }
                // goto LABEL_381;
            }
            // goto LABEL_226;
            // label LABEL_284:
            NativeSupport.raw(a1);
            // label LABEL_527:
            // goto LABEL_608;
        }
        v101 = NativeSupport.raw(a1, 3, Object.class, 0, v90);
        v101[0] = v76;
        v101[1] = "\u00ba";
        v101[2] = v99;
        if (InternalUtil.class == 0) {
            // goto LABEL_121;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_121;
        }
        v643 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_121;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_121;
        }
        v643 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_121;
        }
        v107 = NewGlobalRef(v643);
        v643 = sub_46EF4360ED20(a1, 91872, v107);
        // label LABEL_110:
        v109 = env;
        if (Object.class == 0) {
            v197 = NativeSupport.raw(a1);
            v236 = env;
            if (Pl.class == 0) {
                // goto LABEL_284;
            }
            if ((NativeSupport.raw(a1, v197, Pl.class)) == 0) {
                if ((v197 instanceof Pl) == 0) {
                    // goto LABEL_608;
                }
                // goto LABEL_381;
            }
            // label LABEL_226:
            if (((int)(NativeSupport.raw(91874, v643))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_329;
                }
                if (lookup == 0) {
                    // goto LABEL_329;
                }
                v243 = Object.lookup();
                // goto LABEL_329;
                v245 = env;
                if (Class.class == 0) {
                    // goto LABEL_326;
                }
                v246 = NativeSupport.raw(a1, 3, Class.class, 0);
                v245 = env;
                // label LABEL_326:
                v316 = NativeSupport.raw(a1);
                // goto LABEL_378;
                NativeSupport.raw(a1, v246, 2, v249);
                if (methodType == 0) {
                    // goto LABEL_329;
                }
                v253 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_329;
                }
                // goto LABEL_329;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_329;
                }
                v255 = env;
                if (self.findStatic == 0) {
                    v316 = NativeSupport.raw(a1);
                    // label LABEL_378:
                    v404 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_460;
                    }
                    v315 = NativeSupport.raw(a1, v316, Pl.class);
                    // goto LABEL_380;
                }
                v631 = NativeSupport.raw(a1, "c");
                v243.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_329:
                    v316 = NativeSupport.exceptionOccurred();
                    // goto LABEL_378;
                }
                if (Pl.class == 0) {
                    // goto LABEL_526;
                }
                v261 = env;
                if (Class.class == 0) {
                    // goto LABEL_289;
                }
                v262 = NativeSupport.raw(a1, 3, Class.class, 0, v631, v253, MethodHandles.Lookup.class);
                v261 = env;
                if (Object.class == 0) {
                    // goto LABEL_289;
                }
                NativeSupport.raw(a1, v262, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_254;
                }
                v267 = env;
                if (Long.TYPE == 0) {
                    v280 = NativeSupport.raw(a1);
                    // goto LABEL_290;
                }
                v269 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v262[1] = v269;
                v262[2] = Long.TYPE;
                // label LABEL_254:
                // label LABEL_290:
                if ((v280 instanceof Pl) == 0) {
                    // goto LABEL_576;
                }
                // label LABEL_382:
                if (((int)(NativeSupport.raw(91875, v643))) != 0) {
                    // goto LABEL_512;
                }
                if (Object.class == 0) {
                    // goto LABEL_594;
                }
                if (lookup == 0) {
                    // goto LABEL_594;
                }
                v406 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_397;
                }
                // goto LABEL_594;
                v408 = env;
                if (Class.class == 0) {
                    // goto LABEL_591;
                }
                v409 = NativeSupport.raw(a1, 3, Class.class, 0);
                v408 = env;
                // label LABEL_591:
                v478 = NativeSupport.raw(a1);
                // goto LABEL_600;
                NativeSupport.raw(a1, v409, 2, v412);
                if (methodType == 0) {
                    // goto LABEL_594;
                }
                v416 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_397;
                }
                // label LABEL_594:
                v478 = NativeSupport.exceptionOccurred();
                // goto LABEL_600;
                v418 = env;
                if (self.findStatic == 0) {
                    v478 = NativeSupport.raw(a1);
                    // label LABEL_600:
                    v199 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_607;
                    }
                    if ((NativeSupport.raw(a1, v478, Pl.class)) == 0) {
                        // goto LABEL_608;
                    }
                    // goto LABEL_602;
                }
                v636 = NativeSupport.raw(a1, "c");
                v406.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_397:
                    v197 = NativeSupport.exceptionOccurred();
                    v404 = env;
                    if ((NativeSupport.raw(a1, v197, Pl.class)) == 0) {
                        // goto LABEL_608;
                    }
                    // goto LABEL_602;
                    // label LABEL_460:
                    NativeSupport.raw(a1);
                    // goto LABEL_608;
                }
                v482 = env;
                v483 = NativeSupport.raw(a1, 3, Class.class, 0, v636, v416, v412);
                v482 = env;
                NativeSupport.raw(a1, v483, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_476:
                    v501 = NativeSupport.exceptionOccurred();
                    // goto LABEL_479;
                }
                v488 = env;
                if (Long.TYPE == 0) {
                    v501 = NativeSupport.raw(a1);
                    // label LABEL_479:
                    if ((v501 instanceof Pl) != 0) {
                        // goto LABEL_481;
                    }
                    // label LABEL_576:
                    Throw(v501);
                    return;
                }
                v490 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v483[1] = v490;
                v483[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_476;
                }
                v493 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_476;
                }
                v482 = env;
                v495 = NativeSupport.raw(a1, 3, Object.class, 0, v483);
                v495[0] = v406;
                v495[1] = "H";
                v495[2] = v493;
                if (InternalUtil.class == 0) {
                    // goto LABEL_476;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_476;
                }
                v643 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_476;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_476;
                }
                v643 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_476;
                }
                v542 = NewGlobalRef(v643);
                v643 = sub_46EF4360ED20(a1, 91875, v542);
                // label LABEL_512:
                v408 = env;
                v544 = NativeSupport.raw(a1, 3, Object.class, 0);
                v544[0] = v501;
                v550 = Long.valueOf();
                v544[1] = v550;
                v551 = Long.valueOf();
                v544[2] = v551;
                v555 = InternalUtil.invokeSpread();
                if (v555 != 0) {
                    Throw();
                } else {
                    v618 = env;
                    if (NullPointerException.class == 0) {
                        v478 = NativeSupport.raw(a1);
                        // goto LABEL_600;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_594;
                // goto LABEL_591;
                v501 = NativeSupport.raw(a1);
                // goto LABEL_479;
                // label LABEL_526:
                v197 = NativeSupport.exceptionOccurred();
                // goto LABEL_527;
                v261 = env;
                if (Object.class == 0) {
                    // label LABEL_289:
                    v280 = NativeSupport.raw(a1);
                    // goto LABEL_290;
                }
                v274 = NativeSupport.raw(a1, 3, Object.class, 0, v262);
                v274[0] = v243;
                v274[1] = "H";
                v274[2] = v272;
                if (InternalUtil.class == 0) {
                    // goto LABEL_254;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_254;
                }
                v643 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_254;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_254;
                }
                v643 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_254;
                }
                v319 = NewGlobalRef(v643);
                v643 = sub_46EF4360ED20(a1, 91874, v319);
            }
            v245 = env;
            v321 = NativeSupport.raw(a1, 3, Object.class, 0);
            v321[0] = v555;
            v327 = Long.valueOf();
            v321[1] = v327;
            v328 = Long.valueOf();
            v321[2] = v328;
            v332 = InternalUtil.invokeSpread();
            if (v332 != 0) {
                Throw();
            } else {
                v351 = env;
                if (NullPointerException.class == 0) {
                    v316 = NativeSupport.raw(a1);
                    // goto LABEL_378;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_329;
            // goto LABEL_326;
        }
        v110 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_224;
        }
        if (Long.class == 0) {
            // goto LABEL_224;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_224;
        }
        v116 = Long.valueOf();
        v110[0] = v116;
        if (NativeSupport.hasException()) {
            // goto LABEL_121;
        }
        v117 = Long.valueOf();
        v110[1] = v117;
        if (NativeSupport.hasException()) {
            // goto LABEL_121;
        }
        // label LABEL_224:
        v197 = NativeSupport.exceptionOccurred();
        v236 = env;
        if (Pl.class == 0) {
            // goto LABEL_284;
        }
        if ((NativeSupport.raw(a1, v197, Pl.class)) == 0) {
            v315 = v197 instanceof Pl;
            // label LABEL_380:
            if (v315 == 0) {
                // goto LABEL_608;
            }
            // label LABEL_381:
            // goto LABEL_382;
        }
        // goto LABEL_226;
        v121 = v119.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_121;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_121;
        }
        if (0x7A7136E3349959A5 == v121) {
            // goto LABEL_336;
        }
        if (((int)(NativeSupport.raw(91877, v643))) != 0) {
            // goto LABEL_314;
        }
        if (Object.class == 0) {
            // goto LABEL_325;
        }
        if (lookup == 0) {
            // goto LABEL_325;
        }
        v282 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_283;
        }
        // goto LABEL_325;
        v284 = env;
        if (Class.class == 0) {
            // goto LABEL_330;
        }
        v285 = NativeSupport.raw(a1, 3, Class.class, 0);
        v284 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_330;
        }
        NativeSupport.raw(a1, v285, 0, MethodHandles.Lookup.class);
        v284 = env;
        if (String.class == 0) {
            // goto LABEL_330;
        }
        NativeSupport.raw(a1, v285, 1, String.class);
        v284 = env;
        if (MethodType.class == 0) {
            // goto LABEL_330;
        }
        NativeSupport.raw(a1, v285, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_325;
        }
        v291 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_283;
        }
        // goto LABEL_325;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_325;
        }
        v293 = env;
        if (self.findStatic == 0) {
            v333 = NativeSupport.raw(a1);
            // goto LABEL_331;
        }
        v633 = NativeSupport.raw(a1, "c");
        v647 = v282.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_283;
        }
        // label LABEL_325:
        v333 = NativeSupport.exceptionOccurred();
        // goto LABEL_331;
        v296 = env;
        if (Class.class == 0) {
            // goto LABEL_308;
        }
        v297 = NativeSupport.raw(a1, 2, Class.class, 0, v633, v291, MethodHandles.Lookup.class);
        if (Long.class == 0) {
            // label LABEL_283:
            v314 = NativeSupport.exceptionOccurred();
            // goto LABEL_309;
        }
        v301 = env;
        if (Long.TYPE == 0) {
            v314 = NativeSupport.raw(a1);
            // goto LABEL_309;
        }
        v303 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v297[0] = v303;
        v297[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_283;
        }
        v306 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_283;
        }
        v296 = env;
        if (Object.class == 0) {
            // label LABEL_308:
            v314 = NativeSupport.raw(a1);
            // label LABEL_309:
            v236 = env;
            if ((NativeSupport.raw(a1, v314, Pl.class)) == 0) {
                if ((v314 instanceof Pl) == 0) {
                    // goto LABEL_608;
                }
                // goto LABEL_606;
            }
            // goto LABEL_602;
            // goto LABEL_284;
        }
        v308 = NativeSupport.raw(a1, 3, Object.class, 0, v297);
        v308[0] = v282;
        v308[1] = "\u00ba";
        v308[2] = v306;
        if (InternalUtil.class == 0) {
            // goto LABEL_283;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_283;
        }
        v643 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_283;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_283;
        }
        v643 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_283;
        }
        v336 = NewGlobalRef(v643);
        v643 = sub_46EF4360ED20(a1, 91877, v336);
        // label LABEL_314:
        v284 = env;
        v338 = NativeSupport.raw(a1, 2, Object.class, 0, v110);
        if (Long.class == 0) {
            // goto LABEL_325;
        }
        if (Long.class == 0) {
            // goto LABEL_325;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_325;
        }
        v344 = Long.valueOf();
        v338[0] = v344;
        if (NativeSupport.hasException()) {
            // goto LABEL_325;
        }
        v345 = Long.valueOf();
        v338[1] = v345;
        if (NativeSupport.hasException()) {
            // goto LABEL_325;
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
        v349 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_325;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_325;
        }
        if (v55 != v349) {
            // label LABEL_401:
            if (((int)(NativeSupport.raw(91884, v643))) == 0) {
                v423 = Object.lookup();
                return;
                v425 = new Class[3];
                v425[0] = MethodHandles.Lookup.class;
                v425[1] = String.class;
                v425[2] = MethodType.class;
                v431 = MethodType.methodType();
                return;
                v647 = v423.findStatic();
                return;
                v435 = new Class[4];
                v435[0] = Object.class;
                v435[1] = Object.class;
                v435[2] = Long.TYPE;
                v435[3] = Long.TYPE;
                v445 = MethodType.methodType();
                v447 = new Object[3];
                v447[0] = v423;
                v447[1] = "\u00fe";
                v447[2] = v445;
                v643 = InternalUtil.invokeMethodHandle();
                v643 = InternalUtil.spreadOf();
                v453 = NewGlobalRef(v643);
                v643 = sub_46EF4360ED20(a1, 91884, v453);
            }
            v455 = new Object[4];
            v455[0] = v197;
            v455[1] = v55;
            v460 = Long.valueOf();
            v455[2] = v460;
            v461 = Long.valueOf();
            v455[3] = v461;
            v465 = InternalUtil.invokeSpread();
            // goto LABEL_439;
        }
        // label LABEL_336:
        if (((int)(NativeSupport.raw(91881, v643))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_375;
            }
            if (lookup == 0) {
                // goto LABEL_375;
            }
            v356 = Object.lookup();
            // goto LABEL_375;
            v358 = env;
            if (Class.class == 0) {
                // goto LABEL_376;
            }
            v359 = NativeSupport.raw(a1, 3, Class.class, 0);
            v358 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_376;
            }
            NativeSupport.raw(a1, v359, 0, MethodHandles.Lookup.class);
            v358 = env;
            if (String.class == 0) {
                // goto LABEL_376;
            }
            NativeSupport.raw(a1, v359, 1, String.class);
            v358 = env;
            if (MethodType.class == 0) {
                // goto LABEL_376;
            }
            NativeSupport.raw(a1, v359, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_375;
            }
            v365 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_375;
            }
            // goto LABEL_375;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_375;
            }
            v367 = env;
            if (self.findStatic == 0) {
                v402 = NativeSupport.raw(a1);
                // goto LABEL_456;
            }
            v635 = NativeSupport.raw(a1, "c");
            v647 = v356.findStatic();
            // goto LABEL_375;
            v358 = env;
            if (Class.class == 0) {
                // goto LABEL_376;
            }
            v371 = NativeSupport.raw(a1, 2, Class.class, 0, v635, v365, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_375;
            }
            v375 = env;
            if (Long.TYPE == 0) {
                v402 = NativeSupport.raw(a1);
                // goto LABEL_456;
            }
            v377 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v371[0] = v377;
            v371[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_375;
            }
            v380 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_375;
            }
            v358 = env;
            if (Object.class == 0) {
                // goto LABEL_376;
            }
            v382 = NativeSupport.raw(a1, 3, Object.class, 0, v371);
            v382[0] = v356;
            v382[1] = "\u00ba";
            v382[2] = v380;
            if (InternalUtil.class == 0) {
                // goto LABEL_375;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_375;
            }
            v643 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_375;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_375;
            }
            v643 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_375;
            }
            v388 = NewGlobalRef(v643);
            v643 = sub_46EF4360ED20(a1, 91881, v388);
        }
        v358 = env;
        v390 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_375;
        }
        if (Long.class == 0) {
            // goto LABEL_375;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_375;
        }
        v396 = Long.valueOf();
        v390[0] = v396;
        if (NativeSupport.hasException()) {
            // goto LABEL_375;
        }
        v397 = Long.valueOf();
        v390[1] = v397;
        // label LABEL_375:
        v402 = NativeSupport.exceptionOccurred();
        // label LABEL_456:
        v404 = env;
        if (Pl.class == 0) {
            // goto LABEL_460;
        }
        v354 = NativeSupport.raw(a1, v402, Pl.class);
        // label LABEL_458:
        if (v354 == 0) {
            // goto LABEL_608;
        }
        // goto LABEL_606;
        // goto LABEL_401;
        // label LABEL_376:
        v402 = NativeSupport.raw(a1);
        // goto LABEL_456;
        // label LABEL_330:
        v333 = NativeSupport.raw(a1);
        // label LABEL_331:
        v236 = env;
        if (Pl.class == 0) {
            // goto LABEL_284;
        }
        if ((NativeSupport.raw(a1, v333, Pl.class)) == 0) {
            v354 = v333 instanceof Pl;
            // goto LABEL_458;
        }
        // label LABEL_602:
        // label LABEL_481:
        if (((int)(NativeSupport.raw(91880, v643))) != 0) {
            // goto LABEL_578;
        }
        if (Object.class == 0) {
            // goto LABEL_598;
        }
        if (lookup == 0) {
            // goto LABEL_598;
        }
        v504 = Object.lookup();
        // goto LABEL_598;
        v506 = env;
        if (Class.class == 0) {
            // goto LABEL_595;
        }
        v507 = NativeSupport.raw(a1, 3, Class.class, 0);
        v506 = env;
        // label LABEL_595:
        v556 = NativeSupport.raw(a1);
        // goto LABEL_604;
        NativeSupport.raw(a1, v507, 2, v510);
        if (methodType == 0) {
            // goto LABEL_598;
        }
        v514 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_598;
        }
        // goto LABEL_598;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_598;
        }
        v516 = env;
        if (self.findStatic == 0) {
            v556 = NativeSupport.raw(a1);
            // goto LABEL_604;
        }
        v639 = NativeSupport.raw(a1, "c");
        v504.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_598;
        }
        if (Pl.class == 0) {
            // goto LABEL_526;
        }
        v522 = env;
        // label LABEL_510:
        v541 = NativeSupport.raw(a1);
        // goto LABEL_529;
        NativeSupport.raw(a1, v523, 0, v524);
        if (Long.class == 0) {
            // label LABEL_509:
            v541 = NativeSupport.exceptionOccurred();
            // goto LABEL_529;
        }
        v528 = env;
        v530 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v523[1] = v530;
        v523[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_509;
        }
        v533 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_509;
        }
        v522 = env;
        v535 = NativeSupport.raw(a1, 3, Object.class, 0, v523);
        v535[0] = v504;
        v535[1] = "H";
        v535[2] = v533;
        if (InternalUtil.class == 0) {
            // goto LABEL_509;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_509;
        }
        v643 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_509;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_509;
        }
        v643 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_509;
        }
        v603 = NewGlobalRef(v643);
        v643 = sub_46EF4360ED20(a1, 91880, v603);
        // label LABEL_578:
        v506 = env;
        v605 = NativeSupport.raw(a1, 3, Object.class, 0);
        v605[0] = v333;
        v611 = Long.valueOf();
        v605[1] = v611;
        v612 = Long.valueOf();
        v605[2] = v612;
        v616 = InternalUtil.invokeSpread();
        if (v616 != 0) {
            Throw();
        } else {
            v620 = env;
            if (NullPointerException.class == 0) {
                v556 = NativeSupport.raw(a1);
                // label LABEL_604:
                v199 = env;
                if ((NativeSupport.raw(a1, v556, Pl.class)) != 0) {
                    // label LABEL_606:
                    // goto LABEL_531;
                }
                // label LABEL_608:
                Throw(v556);
                return;
                // goto LABEL_607;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // label LABEL_598:
        v556 = NativeSupport.exceptionOccurred();
        // goto LABEL_604;
        // goto LABEL_595;
        // goto LABEL_510;
        v541 = NativeSupport.raw(a1);
        // label LABEL_529:
        if ((v541 instanceof Pl) == 0) {
            // goto LABEL_576;
        }
        // label LABEL_531:
        if (((int)(NativeSupport.raw(91883, v643))) == 0) {
            v559 = Object.lookup();
            return;
            v561 = new Class[3];
            v561[0] = MethodHandles.Lookup.class;
            v561[1] = String.class;
            v561[2] = MethodType.class;
            v568 = MethodType.methodType();
            return;
            v559.findStatic();
            return;
            v573 = new Class[3];
            v573[0] = Object.class;
            v573[1] = Long.TYPE;
            v573[2] = Long.TYPE;
            v582 = MethodType.methodType();
            v584 = new Object[3];
            v584[0] = v559;
            v584[1] = "H";
            v584[2] = v582;
            v643 = InternalUtil.invokeMethodHandle();
            v643 = InternalUtil.spreadOf();
            v232 = NewGlobalRef(v643);
            // label LABEL_560:
            v643 = sub_46EF4360ED20(a1, 91883, v232);
        }
        // label LABEL_561:
        v591 = new Object[3];
        v591[0] = v541;
        v596 = Long.valueOf();
        v591[1] = v596;
        v597 = Long.valueOf();
        v591[2] = v597;
        v601 = InternalUtil.invokeSpread();
        if (v601 != 0) {
            Throw();
            return;
        }
        // label LABEL_572:
        // label LABEL_573:
    }

    // native EA: 0x46ef3713dfb0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void M(Object[] arg0) {
            byte v11;
            byte v18;
            long v25;
            long v26;
            long v28;
            long v33;
            long v34;
            long v38;
            long v41;
            long v46;
            long v47;
            long v55;
            long v57;
            long v60;
            long v66;
            long v69;
            long v75;
            long v78;
            long v80;
            long v86;
            long v90;
            long v94;
            long v97;
            long v98;
            long v99;
            long v100;
            long v101;
            long v103;
            long v106;
            long v108;
            long v110;
            long v112;
            long v119;
            long v127;
            long v136;
            long v138;
            long v144;
            long v146;
            long v147;
            long v148;
            long v150;
            long v153;
            long v154;
            long v160;
            long v161;
            long v165;
            byte v166;
            long v168;
            long v169;
            long v171;
            long v174;
            long v178;
            long v180;
            long v186;
            long v187;
            long v192;
            long v194;
            long v197;
            long v198;
            long v200;
            long v202;
            long v203;
            long v209;
            long v210;
            long v214;
            long v216;
            long v217;
            long v219;
            long v220;
            byte v223;
            long v225;
            long v228;
            long v232;
            long v234;
            long v240;
            long v241;
            long v246;
            long v248;
            long v251;
            long v252;
            long v255;
            long v256;
            long v262;
            long v263;
            long v267;
            long v269;
            long v270;
            long v272;
            long v279;
            long v281;
            long v287;
            long v288;
            long v293;
            long v295;
            long v298;
            long v299;
            long v302;
            long v307;
            long v308;
            long v312;
            long v315;
            long v317;
            long v324;
            long v329;
            long v338;
            long v340;
            long v346;
            long v349;
            long v351;
            long v353;
            long v355;
            long v361;
            long v365;
            long v371;
            long v374;
            long v380;
            long v385;
            long v387;
            long v389;
            long v394;
            long v396;
            Object[] v397 = new Object[6];
            long v398;
            long v399;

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
            // goto LABEL_296;
        }
        v396 = arg0[1].longValue();
        if (arg0 == 0) {
            // goto LABEL_296;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_297;
        }
        v18 = arg0[0] instanceof Integer;
        if (v18 == 0) {
            // goto LABEL_297;
        }
        if (arg0[0] == 0) {
            // label LABEL_296:
            // label LABEL_297:
            return;
        }
        v396 = arg0[0].intValue();
        v25 = CES.a ^ v396;
        v26 = v25 ^ 0x7174A7BB452A;
        if (((int)(NativeSupport.raw(91868, v394))) == 0) {
            v55 = Object.lookup();
            return;
            v57 = new Class[3];
            v60 = env;
            NativeSupport.raw(a1, v57, 0, MethodHandles.Lookup.class);
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v66 = MethodType.methodType();
            v399 = v55.findStatic();
            return;
            v69 = new Class[2];
            v75 = GetStaticObjectField(Long.class);
            v69[0] = v75;
            v69[1] = Long.TYPE;
            v78 = MethodType.methodType();
            v80 = new Object[3];
            v80[0] = v55;
            v80[1] = "H";
            v80[2] = v78;
            v394 = InternalUtil.invokeMethodHandle();
            v394 = InternalUtil.spreadOf();
            v86 = NewGlobalRef(v394);
            v394 = sub_46EF4360ED20(a1, 91868, v86);
        }
        v28 = new Object[2];
        v33 = Long.valueOf();
        v28[0] = v33;
        v34 = Long.valueOf();
        v28[1] = v34;
        v38 = InternalUtil.invokeSpread();
        if (v38 != 0) {
            // goto LABEL_36;
        }
        if (self == 0) {
            v146 = env;
            if (NullPointerException.class == 0) {
                v147 = NativeSupport.raw(a1);
                // label LABEL_145:
                v150 = env;
                if (Pl.class == 0) {
                    // goto LABEL_218;
                }
                if ((NativeSupport.raw(a1, v147, Pl.class)) == 0) {
                    v166 = v147 instanceof Pl;
                    // label LABEL_190:
                    if (v166 == 0) {
                        // goto LABEL_383;
                    }
                    // goto LABEL_192;
                }
                if (((int)(NativeSupport.raw(91870, v394))) != 0) {
                    // label LABEL_148:
                    v153 = env;
                    v154 = NativeSupport.raw(a1, 3, Object.class, 0, v28);
                    v154[0] = v147;
                    v160 = Long.valueOf();
                    v154[1] = v160;
                    v161 = Long.valueOf();
                    v154[2] = v161;
                    v165 = InternalUtil.invokeSpread();
                    if (v165 != 0) {
                        Throw();
                    } else {
                        v349 = env;
                        if (NullPointerException.class == 0) {
                            v169 = NativeSupport.raw(a1);
                            // goto LABEL_188;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_165;
                    // goto LABEL_187;
                }
                // label LABEL_165:
                v169 = NativeSupport.exceptionOccurred();
                // label LABEL_188:
                v200 = env;
                if (Pl.class == 0) {
                    // goto LABEL_382;
                }
                v166 = NativeSupport.raw(a1, v169, Pl.class);
                // goto LABEL_190;
                v153 = env;
                if (Class.class == 0) {
                    // goto LABEL_187;
                }
                v171 = NativeSupport.raw(a1, 3, Class.class, 0);
                v153 = env;
                // label LABEL_187:
                v169 = NativeSupport.raw(a1);
                // goto LABEL_188;
                NativeSupport.raw(a1, v171, 2, v174);
                if (methodType == 0) {
                    // goto LABEL_165;
                }
                v178 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_165;
                }
                // goto LABEL_165;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_165;
                }
                v180 = env;
                if (self.findStatic == 0) {
                    v169 = NativeSupport.raw(a1);
                    // goto LABEL_188;
                }
                v385 = NativeSupport.raw(a1, "c");
                v168.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_165;
                }
                if (Pl.class == 0) {
                    // goto LABEL_336;
                }
                v186 = env;
                v187 = NativeSupport.raw(a1, 3, Class.class, 0, v385, v178, MethodHandles.Lookup.class, v394);
                v186 = env;
                NativeSupport.raw(a1, v187, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_186;
                }
                v192 = env;
                if (Long.TYPE == 0) {
                    v198 = NativeSupport.raw(a1);
                    // goto LABEL_355;
                }
                v194 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v187[1] = v194;
                v187[2] = Long.TYPE;
                // label LABEL_186:
                // label LABEL_355:
                if ((v198 instanceof Pl) == 0) {
                    // goto LABEL_378;
                }
                // label LABEL_192:
                if (((int)(NativeSupport.raw(91873, v394))) != 0) {
                    // goto LABEL_193;
                }
                // label LABEL_209:
                v217 = NativeSupport.exceptionOccurred();
                // label LABEL_240:
                v200 = env;
                if (Pl.class == 0) {
                    // goto LABEL_382;
                }
                if ((NativeSupport.raw(a1, v217, Pl.class)) == 0) {
                    // goto LABEL_383;
                }
                // goto LABEL_242;
                v202 = env;
                if (Class.class == 0) {
                    // goto LABEL_239;
                }
                v225 = NativeSupport.raw(a1, 3, Class.class, 0);
                v202 = env;
                // label LABEL_239:
                v217 = NativeSupport.raw(a1);
                // goto LABEL_240;
                NativeSupport.raw(a1, v225, 2, v228);
                if (methodType == 0) {
                    // goto LABEL_209;
                }
                v232 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_209;
                }
                // goto LABEL_209;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_209;
                }
                v234 = env;
                if (self.findStatic == 0) {
                    v217 = NativeSupport.raw(a1);
                    // goto LABEL_240;
                }
                v387 = NativeSupport.raw(a1, "c");
                v216.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_209;
                }
                v240 = env;
                v241 = NativeSupport.raw(a1, 3, Class.class, 0, v387, v232, MethodHandles.Lookup.class);
                v240 = env;
                NativeSupport.raw(a1, v241, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_238;
                }
                v246 = env;
                if (Long.TYPE == 0) {
                    v252 = NativeSupport.raw(a1);
                    // goto LABEL_366;
                }
                v248 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v241[1] = v248;
                v241[2] = Long.TYPE;
                // label LABEL_238:
                // label LABEL_366:
                if ((v252 instanceof Pl) == 0) {
                    // goto LABEL_378;
                }
                // label LABEL_243:
                if (((int)(NativeSupport.raw(91876, v394))) != 0) {
                    // goto LABEL_244;
                }
                if (Object.class == 0) {
                    // goto LABEL_260;
                }
                if (lookup == 0) {
                    // goto LABEL_260;
                }
                v269 = Object.lookup();
                // goto LABEL_260;
                v255 = env;
                if (Class.class == 0) {
                    // goto LABEL_280;
                }
                v272 = NativeSupport.raw(a1, 3, Class.class, 0);
                v255 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_280;
                }
                NativeSupport.raw(a1, v272, 0, MethodHandles.Lookup.class);
                v255 = env;
                if (String.class == 0) {
                    // goto LABEL_280;
                }
                NativeSupport.raw(a1, v272, 1, String.class);
                v255 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_280;
                }
                NativeSupport.raw(a1, v272, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_260;
                }
                v279 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_260;
                }
                // goto LABEL_260;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_260;
                }
                v281 = env;
                if (self.findStatic == 0) {
                    v270 = NativeSupport.raw(a1);
                    // goto LABEL_281;
                }
                v389 = NativeSupport.raw(a1, "c");
                v269.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_260;
                }
                v287 = env;
                v288 = NativeSupport.raw(a1, 3, Class.class, 0, v389, v279, MethodHandles.Lookup.class);
                v287 = env;
                NativeSupport.raw(a1, v288, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_279:
                    v299 = NativeSupport.exceptionOccurred();
                    // goto LABEL_376;
                }
                v293 = env;
                if (Long.TYPE == 0) {
                    v299 = NativeSupport.raw(a1);
                    // goto LABEL_376;
                }
                v295 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v288[1] = v295;
                v288[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_279;
                }
                v298 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_279;
                }
                v287 = env;
                v374 = NativeSupport.raw(a1, 3, Object.class, 0, v288);
                v374[0] = v269;
                v374[1] = "H";
                v374[2] = v298;
                v394 = InternalUtil.invokeMethodHandle();
                v394 = InternalUtil.spreadOf();
                v380 = NewGlobalRef(v394);
                v394 = sub_46EF4360ED20(a1, 91876, v380);
                // label LABEL_244:
                v255 = env;
                v256 = NativeSupport.raw(a1, 3, Object.class, 0);
                v256[0] = v252;
                if (Long.class == 0) {
                    // goto LABEL_260;
                }
                if (Long.class == 0) {
                    // goto LABEL_260;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_260;
                }
                v262 = Long.valueOf();
                v256[1] = v262;
                if (NativeSupport.hasException()) {
                    // goto LABEL_260;
                }
                v263 = Long.valueOf();
                v256[2] = v263;
                if (NativeSupport.hasException()) {
                    // goto LABEL_260;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_260;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_260;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_260;
                }
                v267 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_260;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_260;
                }
                if (v267 != 0) {
                    Throw();
                    // label LABEL_260:
                    v270 = NativeSupport.exceptionOccurred();
                    // goto LABEL_281;
                }
                v353 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_260;
                v270 = NativeSupport.raw(a1);
                // label LABEL_281:
                v200 = env;
                if ((NativeSupport.raw(a1, v270, Pl.class)) != 0) {
                    // label LABEL_283:
                    // label LABEL_284:
                    if (((int)(NativeSupport.raw(91878, v394))) == 0) {
                        v315 = Object.lookup();
                        return;
                        v317 = new Class[3];
                        v317[0] = MethodHandles.Lookup.class;
                        v317[1] = String.class;
                        v317[2] = MethodType.class;
                        v324 = MethodType.methodType();
                        return;
                        v315.findStatic();
                        return;
                        v329 = new Class[3];
                        v329[0] = Object.class;
                        v329[1] = Long.TYPE;
                        v329[2] = Long.TYPE;
                        v338 = MethodType.methodType();
                        v340 = new Object[3];
                        v340[0] = v315;
                        v340[1] = "H";
                        v340[2] = v338;
                        v394 = InternalUtil.invokeMethodHandle();
                        v394 = InternalUtil.spreadOf();
                        v346 = NewGlobalRef(v394);
                        v394 = sub_46EF4360ED20(a1, 91878, v346);
                    }
                    v302 = new Object[3];
                    v302[0] = v270;
                    v307 = Long.valueOf();
                    v302[1] = v307;
                    v308 = Long.valueOf();
                    v302[2] = v308;
                    v312 = InternalUtil.invokeSpread();
                    if (v312 != 0) {
                        Throw();
                        return;
                    }
                    // goto LABEL_296;
                }
                // label LABEL_383:
                Throw(v270);
                return;
                // label LABEL_382:
                NativeSupport.raw(a1);
                // goto LABEL_383;
                // label LABEL_280:
                v270 = NativeSupport.raw(a1);
                // goto LABEL_281;
                // goto LABEL_279;
                v299 = NativeSupport.raw(a1);
                // label LABEL_376:
                if ((v299 instanceof Pl) != 0) {
                    // goto LABEL_284;
                }
                // label LABEL_378:
                Throw(v299);
                return;
                // goto LABEL_336;
                v240 = env;
                v365 = NativeSupport.raw(a1, 3, Object.class, 0, v241);
                v365[0] = v216;
                v365[1] = "H";
                v365[2] = v251;
                v394 = InternalUtil.invokeMethodHandle();
                v394 = InternalUtil.spreadOf();
                v371 = NewGlobalRef(v394);
                v394 = sub_46EF4360ED20(a1, 91873, v371);
                // label LABEL_193:
                v202 = env;
                v203 = NativeSupport.raw(a1, 3, Object.class, 0);
                v203[0] = v299;
                v209 = Long.valueOf();
                v203[1] = v209;
                v210 = Long.valueOf();
                v203[2] = v210;
                v214 = InternalUtil.invokeSpread();
                if (v214 != 0) {
                    Throw();
                } else {
                    v351 = env;
                    if (NullPointerException.class == 0) {
                        v217 = NativeSupport.raw(a1);
                        // goto LABEL_240;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_209;
                // goto LABEL_239;
                // goto LABEL_238;
                v252 = NativeSupport.raw(a1);
                // goto LABEL_366;
                // label LABEL_336:
                v148 = NativeSupport.exceptionOccurred();
                // goto LABEL_219;
                v186 = env;
                v355 = NativeSupport.raw(a1, 3, Object.class, 0, v187);
                v355[0] = v168;
                v355[1] = "H";
                v355[2] = v197;
                v394 = InternalUtil.invokeMethodHandle();
                v394 = InternalUtil.spreadOf();
                v361 = NewGlobalRef(v394);
                v394 = sub_46EF4360ED20(a1, 91870, v361);
                // goto LABEL_148;
                // goto LABEL_186;
                v198 = NativeSupport.raw(a1);
                // goto LABEL_355;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_144;
            }
        }
        // label LABEL_144:
        v147 = NativeSupport.exceptionOccurred();
        // goto LABEL_145;
        if (v214 == 0) {
            // goto LABEL_167;
        }
        if (self == 0) {
            v219 = env;
            if (NullPointerException.class == 0) {
                // label LABEL_331:
                v220 = NativeSupport.raw(a1);
                // label LABEL_213:
                v150 = env;
                if ((NativeSupport.raw(a1, v220, Pl.class)) == 0) {
                    v223 = v220 instanceof Pl;
                    // goto LABEL_216;
                }
                // label LABEL_242:
                // goto LABEL_243;
                // label LABEL_218:
                NativeSupport.raw(a1);
                // label LABEL_219:
                // goto LABEL_383;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_212;
            }
        }
        if (CES.class == 0) {
            // goto LABEL_212;
        }
        if (self.p == 0) {
            // goto LABEL_212;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_212;
        }
        if (Object.class == 0) {
            // goto LABEL_212;
        }
        // goto LABEL_212;
        v90 = (int)v26;
        if (Integer.class == 0) {
            // goto LABEL_212;
        }
        if (Integer.class == 0) {
            // goto LABEL_212;
        }
        v94 = env;
        if (Integer.valueOf == 0) {
            v220 = NativeSupport.raw(a1);
            // goto LABEL_213;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_212:
            v220 = NativeSupport.exceptionOccurred();
            // goto LABEL_213;
        }
        v398 = 3;
        v97 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+5);
        if (((int)v26) == 0) {
            // goto LABEL_329;
        }
        // [invalid target] (int)v26[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_212;
        }
        v98 = WORD1(v26);
        if (NativeSupport.hasException()) {
            // goto LABEL_212;
        }
        v99 = Integer.valueOf(v98);
        if ((WORD1(v26)) == 0) {
            // goto LABEL_329;
        }
        WORD1(v26)[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_212;
        }
        v100 = (int)(v26 >>> 32);
        if (NativeSupport.hasException()) {
            // goto LABEL_212;
        }
        v101 = Integer.valueOf(v100);
        if ((int)(v26 <= >> 32)) {
            // goto LABEL_329;
        }
        // [invalid target] (int)(v26 >>> 32)[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_212;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_212;
        }
        v103 = Integer.valueOf(v396);
        if (v396 == 0) {
            // goto LABEL_329;
        }
        v396[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_212;
        }
        if (CES.class == 0) {
            // goto LABEL_212;
        }
        if (self.E == 0) {
            // goto LABEL_212;
        }
        if (self == 0) {
            // label LABEL_329:
            v219 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_212;
            // goto LABEL_331;
        }
        v396 = self.E(v396);
        if (NativeSupport.hasException()) {
            // goto LABEL_212;
        }
        if (v220.p == v396) {
            if (self == 0) {
                v106 = env;
                if (NullPointerException.class == 0) {
                    v108 = NativeSupport.raw(a1);
                    // label LABEL_380:
                    v200 = env;
                    v223 = NativeSupport.raw(a1, v108, Pl.class);
                    // label LABEL_216:
                    if (v223 == 0) {
                        // goto LABEL_383;
                    }
                    // goto LABEL_283;
                    // goto LABEL_382;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_112;
                }
            }
            // label LABEL_112:
            v108 = NativeSupport.exceptionOccurred();
            // goto LABEL_380;
        }
        // label LABEL_167:
        // label LABEL_36:
        if (((int)(NativeSupport.raw(91879, v394))) == 0) {
            v110 = Object.lookup();
            return;
            v112 = new Class[3];
            v112[0] = MethodHandles.Lookup.class;
            v112[1] = String.class;
            v112[2] = MethodType.class;
            v119 = MethodType.methodType();
            return;
            v110.findStatic();
            v127 = new Class[3];
            v127[0] = Object.class;
            v127[1] = Long.TYPE;
            v127[2] = Long.TYPE;
            v136 = MethodType.methodType();
            v138 = new Object[3];
            v138[0] = v110;
            v138[1] = "\u00fe";
            v138[2] = v136;
            v394 = InternalUtil.invokeMethodHandle();
            v394 = InternalUtil.spreadOf();
            v144 = NewGlobalRef(v394);
            v394 = sub_46EF4360ED20(a1, 91879, v144);
        }
        v41 = new Object[3];
        v41[0] = self;
        v46 = Long.valueOf();
        v41[1] = v46;
        v47 = Long.valueOf();
        v41[2] = v47;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef37142430  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void W(Object[] arg0) {
            byte v8;
            int v11;
            byte v15;
            long v18;
            long v22;
            long v23;
            long v25;
            long v30;
            long v31;
            long v35;
            long v38;
            long v43;
            long v44;
            long v55;
            long v57;
            long v60;
            long v66;
            long v69;
            long v75;
            long v78;
            long v80;
            long v86;
            long v89;
            long v90;
            long v96;
            long v97;
            long v99;
            long v101;
            boolean v103;
            long v106;
            long v107;
            long v109;
            long v111;
            long v117;
            long v118;
            long v123;
            long v124;
            long v126;
            long v128;
            long v135;
            long v143;
            long v152;
            long v154;
            long v160;
            long v161;
            long v162;
            long v164;
            byte v166;
            long v168;
            long v169;
            long v171;
            long v176;
            long v177;
            long v183;
            long v184;
            long v188;
            long v190;
            long v191;
            long v193;
            long v195;
            long v196;
            long v202;
            long v204;
            long v210;
            long v212;
            long v213;
            long v218;
            long v222;
            long v224;
            long v230;
            long v232;
            long v235;
            long v239;
            long v241;
            long v247;
            long v248;
            long v253;
            long v255;
            long v258;
            long v259;
            long v261;
            long v263;
            long v264;
            long v270;
            long v271;
            long v275;
            long v277;
            long v278;
            long v281;
            long v286;
            long v287;
            long v291;
            long v294;
            long v296;
            long v303;
            long v308;
            long v317;
            long v319;
            long v325;
            long v328;
            long v329;
            long v336;
            long v338;
            long v344;
            long v345;
            long v350;
            long v352;
            long v355;
            long v356;
            long v358;
            long v360;
            long v362;
            long v367;
            long v368;
            long v369;
            long v370;
            long v371;
            long v373;
            int v376;
            long v383;
            long v385;
            long v391;
            long v396;
            long v405;
            long v407;
            long v413;
            long v415;
            long v420;
            long v421;
            long v424;
            long v426;
            long v428;
            long v434;
            long v439;
            long v448;
            long v450;
            long v454;
            long v456;
            long v461;
            long v462;
            long v465;
            long v467;
            long v469;
            long v475;
            long v483;
            long v493;
            long v495;
            long v499;
            long v501;
            long v506;
            long v507;
            long v514;
            long v516;
            long v523;
            long v531;
            long v544;
            long v546;
            long v552;
            long v554;
            long v558;
            long v563;
            long v564;
            long v569;
            long v570;
            long v574;
            long v580;
            long v584;
            long v590;
            long v593;
            long v595;
            long v596;
            long v603;
            long v605;
            long v611;
            long v613;
            long v614;
            long v618;
            long v623;
            long v626;
            long v628;
            long v634;
            long v644;
            long v647;
            long v659;
            long v660;
            long v662;
            long v663;
            long v664;

        if (arg0 == 0) {
            // goto LABEL_45;
        }
        if (arg0.length <= 0) {
            // goto LABEL_45;
        }
        v8 = arg0[0] instanceof Integer;
        if (v8 == 0) {
            // label LABEL_45:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_265;
        }
        v11 = arg0[0].intValue();
        if (arg0 == 0) {
            // goto LABEL_265;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_266;
        }
        v15 = arg0[1] instanceof Long;
        if (v15 == 0) {
            // goto LABEL_266;
        }
        if (arg0[1] == 0) {
            // label LABEL_265:
            // label LABEL_266:
            return;
        }
        v18 = arg0[1].longValue();
        v22 = CES.a ^ v18;
        v23 = v22 ^ 0x77F81E7522DB;
        if (((int)(NativeSupport.raw(91882, v659))) == 0) {
            v55 = Object.lookup();
            return;
            v57 = new Class[3];
            v60 = env;
            NativeSupport.raw(a1, v57, 0, MethodHandles.Lookup.class);
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v66 = MethodType.methodType();
            v663 = v55.findStatic();
            return;
            v69 = new Class[2];
            v75 = GetStaticObjectField(Long.class);
            v69[0] = v75;
            v69[1] = Long.TYPE;
            v78 = MethodType.methodType();
            v80 = new Object[3];
            v80[0] = v55;
            v80[1] = "H";
            v80[2] = v78;
            v659 = InternalUtil.invokeMethodHandle();
            v659 = InternalUtil.spreadOf();
            v86 = NewGlobalRef(v659);
            v659 = sub_46EF4360ED20(a1, 91882, v86);
        }
        v25 = new Object[2];
        v30 = Long.valueOf();
        v25[0] = v30;
        v31 = Long.valueOf();
        v25[1] = v31;
        v35 = InternalUtil.invokeSpread();
        if (v35 != 0) {
            // goto LABEL_32;
        }
        if (self == 0) {
            v168 = env;
            if (NullPointerException.class == 0) {
                v162 = NativeSupport.raw(a1);
                v171 = env;
                if (Pl.class == 0) {
                    // goto LABEL_154;
                }
                if ((NativeSupport.raw(a1, v162, Pl.class)) == 0) {
                    if ((v162 instanceof Pl) == 0) {
                        // goto LABEL_155;
                    }
                    // goto LABEL_231;
                }
                // label LABEL_158:
                if (((int)(NativeSupport.raw(91887, v659))) != 0) {
                    // goto LABEL_159;
                }
                // label LABEL_175:
                v191 = NativeSupport.exceptionOccurred();
                // label LABEL_228:
                v261 = env;
                if (Pl.class == 0) {
                    // goto LABEL_320;
                }
                v166 = NativeSupport.raw(a1, v191, Pl.class);
                // goto LABEL_230;
                v176 = env;
                if (Class.class == 0) {
                    // goto LABEL_227;
                }
                v232 = NativeSupport.raw(a1, 3, Class.class, 0);
                v176 = env;
                // label LABEL_227:
                v191 = NativeSupport.raw(a1);
                // goto LABEL_228;
                NativeSupport.raw(a1, v232, 2, v235);
                if (methodType == 0) {
                    // goto LABEL_175;
                }
                v239 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_175;
                }
                // goto LABEL_175;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_175;
                }
                v241 = env;
                if (self.findStatic == 0) {
                    v191 = NativeSupport.raw(a1);
                    // goto LABEL_228;
                }
                v644 = NativeSupport.raw(a1, "c");
                v190.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_175;
                }
                if (Pl.class == 0) {
                    // label LABEL_330:
                    v162 = NativeSupport.exceptionOccurred();
                    // label LABEL_608:
                    // goto LABEL_155;
                }
                v247 = env;
                v248 = NativeSupport.raw(a1, 3, Class.class, 0, v644, v239, MethodHandles.Lookup.class);
                v247 = env;
                NativeSupport.raw(a1, v248, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_226;
                }
                v253 = env;
                if (Long.TYPE == 0) {
                    v259 = NativeSupport.raw(a1);
                    // goto LABEL_551;
                }
                v255 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v248[1] = v255;
                v248[2] = Long.TYPE;
                // label LABEL_226:
                // label LABEL_551:
                if ((v259 instanceof Pl) == 0) {
                    // goto LABEL_564;
                }
                // label LABEL_232:
                if (((int)(NativeSupport.raw(91891, v659))) != 0) {
                    // goto LABEL_233;
                }
                if (Object.class == 0) {
                    // goto LABEL_249;
                }
                if (lookup == 0) {
                    // goto LABEL_249;
                }
                v277 = Object.lookup();
                // goto LABEL_249;
                v328 = env;
                v329 = NativeSupport.raw(a1, 3, Class.class, 0);
                v328 = env;
                NativeSupport.raw(a1, v329, 0, MethodHandles.Lookup.class);
                v328 = env;
                NativeSupport.raw(a1, v329, 1, String.class);
                v328 = env;
                NativeSupport.raw(a1, v329, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_249;
                }
                v336 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_249;
                }
                // goto LABEL_249;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_249;
                }
                v338 = env;
                if (self.findStatic == 0) {
                    v278 = NativeSupport.raw(a1);
                    // goto LABEL_250;
                }
                v647 = NativeSupport.raw(a1, "c");
                v277.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_249;
                }
                v344 = env;
                v345 = NativeSupport.raw(a1, 3, Class.class, 0, v647, v336, MethodHandles.Lookup.class);
                v344 = env;
                NativeSupport.raw(a1, v345, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_319:
                    v356 = NativeSupport.exceptionOccurred();
                    // goto LABEL_562;
                }
                v350 = env;
                if (Long.TYPE == 0) {
                    v356 = NativeSupport.raw(a1);
                    // goto LABEL_562;
                }
                v352 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v345[1] = v352;
                v345[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_319;
                }
                v355 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_319;
                }
                v344 = env;
                v584 = NativeSupport.raw(a1, 3, Object.class, 0, v345);
                v584[0] = v277;
                v584[1] = "H";
                v584[2] = v355;
                v659 = InternalUtil.invokeMethodHandle();
                v659 = InternalUtil.spreadOf();
                v590 = NewGlobalRef(v659);
                v659 = sub_46EF4360ED20(a1, 91891, v590);
                // label LABEL_233:
                v263 = env;
                v264 = NativeSupport.raw(a1, 3, Object.class, 0);
                v264[0] = v259;
                if (Long.class == 0) {
                    // goto LABEL_249;
                }
                if (Long.class == 0) {
                    // goto LABEL_249;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_249;
                }
                v270 = Long.valueOf();
                v264[1] = v270;
                if (NativeSupport.hasException()) {
                    // goto LABEL_249;
                }
                v271 = Long.valueOf();
                v264[2] = v271;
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
                v275 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_249;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_249;
                }
                if (v275 != 0) {
                    Throw();
                    // label LABEL_249:
                    v278 = NativeSupport.exceptionOccurred();
                    // goto LABEL_250;
                }
                v360 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_249;
                v278 = NativeSupport.raw(a1);
                // label LABEL_250:
                v261 = env;
                if ((NativeSupport.raw(a1, v278, Pl.class)) == 0) {
                    // goto LABEL_155;
                }
                // goto LABEL_252;
                // goto LABEL_320;
                v162 = NativeSupport.raw(a1);
                v261 = env;
                if ((NativeSupport.raw(a1, v162, Pl.class)) == 0) {
                    // goto LABEL_155;
                }
                // label LABEL_252:
                // label LABEL_253:
                if (((int)(NativeSupport.raw(91892, v659))) == 0) {
                    v294 = Object.lookup();
                    return;
                    v296 = new Class[3];
                    v296[0] = MethodHandles.Lookup.class;
                    v296[1] = String.class;
                    v296[2] = MethodType.class;
                    v303 = MethodType.methodType();
                    return;
                    v294.findStatic();
                    return;
                    v308 = new Class[3];
                    v308[0] = Object.class;
                    v308[1] = Long.TYPE;
                    v308[2] = Long.TYPE;
                    v317 = MethodType.methodType();
                    v319 = new Object[3];
                    v319[0] = v294;
                    v319[1] = "H";
                    v319[2] = v317;
                    v659 = InternalUtil.invokeMethodHandle();
                    v659 = InternalUtil.spreadOf();
                    v325 = NewGlobalRef(v659);
                    v659 = sub_46EF4360ED20(a1, 91892, v325);
                }
                v281 = new Object[3];
                v281[0] = v162;
                v286 = Long.valueOf();
                v281[1] = v286;
                v287 = Long.valueOf();
                v281[2] = v287;
                v291 = InternalUtil.invokeSpread();
                if (v291 != 0) {
                    Throw();
                    return;
                }
                // goto LABEL_265;
                // label LABEL_320:
                NativeSupport.raw(a1);
                // goto LABEL_155;
                // goto LABEL_319;
                v356 = NativeSupport.raw(a1);
                // label LABEL_562:
                if ((v356 instanceof Pl) != 0) {
                    // goto LABEL_253;
                }
                // label LABEL_564:
                Throw(v356);
                return;
                // goto LABEL_330;
                v278 = NativeSupport.raw(a1);
                // goto LABEL_250;
                v247 = env;
                v574 = NativeSupport.raw(a1, 3, Object.class, 0, v248);
                v574[0] = v190;
                v574[1] = "H";
                v574[2] = v258;
                v659 = InternalUtil.invokeMethodHandle();
                v659 = InternalUtil.spreadOf();
                v580 = NewGlobalRef(v659);
                v659 = sub_46EF4360ED20(a1, 91887, v580);
                // label LABEL_159:
                v176 = env;
                v177 = NativeSupport.raw(a1, 3, Object.class, 0);
                v177[0] = v356;
                v183 = Long.valueOf();
                v177[1] = v183;
                v184 = Long.valueOf();
                v177[2] = v184;
                v188 = InternalUtil.invokeSpread();
                if (v188 != 0) {
                    Throw();
                } else {
                    v358 = env;
                    if (NullPointerException.class == 0) {
                        v191 = NativeSupport.raw(a1);
                        // goto LABEL_228;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_175;
                // goto LABEL_227;
                // goto LABEL_226;
                v259 = NativeSupport.raw(a1);
                // goto LABEL_551;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_149;
            }
        }
        if (CES.class == 0) {
            // goto LABEL_143;
        }
        if (self.M == 0) {
            // goto LABEL_143;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_149;
        }
        if (((int)(NativeSupport.raw(91885, v659))) != 0) {
            // goto LABEL_80;
        }
        if (Object.class == 0) {
            // goto LABEL_149;
        }
        if (lookup == 0) {
            // goto LABEL_149;
        }
        v193 = Object.lookup();
        // goto LABEL_149;
        v195 = env;
        if (Class.class == 0) {
            // goto LABEL_323;
        }
        v196 = NativeSupport.raw(a1, 3, Class.class, 0);
        v195 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_323;
        }
        NativeSupport.raw(a1, v196, 0, MethodHandles.Lookup.class);
        v195 = env;
        if (String.class == 0) {
            // goto LABEL_323;
        }
        NativeSupport.raw(a1, v196, 1, String.class);
        v195 = env;
        if (MethodType.class == 0) {
            // goto LABEL_323;
        }
        NativeSupport.raw(a1, v196, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_149;
        }
        v202 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_149;
        }
        // goto LABEL_149;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_149;
        }
        v204 = env;
        if (self.findStatic == 0) {
            v169 = NativeSupport.raw(a1);
            // goto LABEL_150;
        }
        NativeSupport.raw(a1, "c");
        v193.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_149;
        }
        if (Integer.class == 0) {
            // goto LABEL_149;
        }
        v210 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_533;
        }
        v664 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v195 = env;
        // label LABEL_323:
        v169 = NativeSupport.raw(a1);
        // goto LABEL_150;
        NativeSupport.raw(a1, v212, 0, v213);
        if (Long.class == 0) {
            // goto LABEL_149;
        }
        v210 = env;
        if (Long.TYPE == 0) {
            // label LABEL_533:
            v169 = NativeSupport.raw(a1);
            // label LABEL_150:
            v171 = env;
            if ((NativeSupport.raw(a1, v169, Pl.class)) == 0) {
                if ((v169 instanceof Pl) == 0) {
                    // goto LABEL_155;
                }
                // goto LABEL_231;
            }
            // goto LABEL_158;
            // label LABEL_154:
            NativeSupport.raw(a1);
            // label LABEL_155:
            Throw(v169);
            return;
        }
        v218 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v212[1] = v218;
        v212[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_149;
        }
        v222 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_149;
        }
        v195 = env;
        if (Object.class == 0) {
            // goto LABEL_323;
        }
        v224 = NativeSupport.raw(a1, 3, Object.class, 0, v212, v202);
        v224[0] = v193;
        v224[1] = "\u00fe";
        v224[2] = v222;
        if (InternalUtil.class == 0) {
            // goto LABEL_149;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_149;
        }
        v659 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_149;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_149;
        }
        v659 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_149;
        }
        v230 = NewGlobalRef(v659);
        v659 = sub_46EF4360ED20(a1, 91885, v230);
        // label LABEL_80:
        v89 = env;
        if (Object.class == 0) {
            v161 = NativeSupport.raw(a1);
            // label LABEL_144:
            v164 = env;
            if (Pl.class == 0) {
                // goto LABEL_607;
            }
            if ((NativeSupport.raw(a1, v161, Pl.class)) == 0) {
                v166 = v161 instanceof Pl;
                // label LABEL_230:
                if (v166 == 0) {
                    // goto LABEL_155;
                }
                // label LABEL_231:
                // goto LABEL_232;
            }
            // goto LABEL_158;
        }
        v90 = NativeSupport.raw(a1, 3, Object.class, 0);
        v90[0] = v161;
        if (Long.class == 0) {
            // goto LABEL_143;
        }
        if (Long.class == 0) {
            // goto LABEL_143;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_143;
        }
        v96 = Long.valueOf();
        v90[1] = v96;
        if (NativeSupport.hasException()) {
            // goto LABEL_149;
        }
        v97 = Long.valueOf();
        v90[2] = v97;
        if (NativeSupport.hasException()) {
            // goto LABEL_149;
        }
        // label LABEL_143:
        v161 = NativeSupport.exceptionOccurred();
        // goto LABEL_144;
        v101 = v99.method();
        if (NativeSupport.hasException()) {
            // label LABEL_149:
            v169 = NativeSupport.exceptionOccurred();
            // goto LABEL_150;
        }
        if (Integer.class == 0) {
            // goto LABEL_143;
        }
        if (self.intValue == 0) {
            // goto LABEL_143;
        }
        v660 = v101.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_149;
        }
        v103 = ((int)v660) == v11;
        if (v103) {
            if (self == 0) {
                v569 = env;
                if (NullPointerException.class == 0) {
                    v124 = NativeSupport.raw(a1);
                    // goto LABEL_603;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_537;
                }
            }
            if (CES.class == 0) {
                // goto LABEL_602;
            }
            if (self.M == 0) {
                // goto LABEL_602;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_537;
            }
            if (((int)(NativeSupport.raw(91890, v659))) != 0) {
                // label LABEL_99:
                v106 = env;
                if (Object.class == 0) {
                    v124 = NativeSupport.raw(a1);
                    // goto LABEL_603;
                }
                v107 = NativeSupport.raw(a1, 4, Object.class, 0);
                v107[0] = self.M;
                // label LABEL_602:
                v124 = NativeSupport.exceptionOccurred();
                // label LABEL_603:
                v164 = env;
                if ((NativeSupport.raw(a1, v124, Pl.class)) == 0) {
                    if ((v124 instanceof Pl) == 0) {
                        // goto LABEL_155;
                    }
                    // goto LABEL_252;
                }
                // goto LABEL_231;
                // label LABEL_607:
                NativeSupport.raw(a1);
                // goto LABEL_608;
                v111 = v109.method();
                v107[1] = v111;
                if (Long.class == 0) {
                    // goto LABEL_602;
                }
                if (Long.class == 0) {
                    // goto LABEL_602;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_602;
                }
                v117 = Long.valueOf();
                v107[2] = v117;
                if (NativeSupport.hasException()) {
                    // goto LABEL_602;
                }
                v118 = Long.valueOf();
                v107[3] = v118;
                if (NativeSupport.hasException()) {
                    // goto LABEL_602;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_602;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_602;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_602;
                }
                InternalUtil.invokeSpread();
                v123 = env;
                if (NativeSupport.hasException()) {
                    v124 = NativeSupport.raw(a1);
                    // goto LABEL_603;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_602;
                }
                // label LABEL_613:
                // label LABEL_32:
                if (((int)(NativeSupport.raw(91898, v659))) == 0) {
                    v126 = Object.lookup();
                    return;
                    v128 = new Class[3];
                    v128[0] = MethodHandles.Lookup.class;
                    v128[1] = String.class;
                    v128[2] = MethodType.class;
                    v135 = MethodType.methodType();
                    return;
                    v126.findStatic();
                    v143 = new Class[3];
                    v143[0] = Object.class;
                    v143[1] = Long.TYPE;
                    v143[2] = Long.TYPE;
                    v152 = MethodType.methodType();
                    v154 = new Object[3];
                    v154[0] = v126;
                    v154[1] = "\u00fe";
                    v154[2] = v152;
                    v659 = InternalUtil.invokeMethodHandle();
                    v659 = InternalUtil.spreadOf();
                    v160 = NewGlobalRef(v659);
                    v659 = sub_46EF4360ED20(a1, 91898, v160);
                }
                v38 = new Object[3];
                v38[0] = self;
                v43 = Long.valueOf();
                v38[1] = v43;
                v44 = Long.valueOf();
                v38[2] = v44;
                InternalUtil.invokeSpread();
                return;
                // label LABEL_537:
                v570 = NativeSupport.exceptionOccurred();
                // goto LABEL_538;
            }
            if (Object.class == 0) {
                // goto LABEL_537;
            }
            if (lookup == 0) {
                // goto LABEL_537;
            }
            v593 = Object.lookup();
            // goto LABEL_537;
            v595 = env;
            if (Class.class == 0) {
                // goto LABEL_600;
            }
            v596 = NativeSupport.raw(a1, 3, Class.class, 0);
            v595 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_600;
            }
            NativeSupport.raw(a1, v596, 0, MethodHandles.Lookup.class);
            v595 = env;
            if (String.class == 0) {
                // goto LABEL_600;
            }
            NativeSupport.raw(a1, v596, 1, String.class);
            v595 = env;
            if (MethodType.class == 0) {
                // goto LABEL_600;
            }
            NativeSupport.raw(a1, v596, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_537;
            }
            v603 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_537;
            }
            // goto LABEL_537;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_537;
            }
            v605 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, "c");
                v663 = v593.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_537;
                }
                if (Void.class == 0) {
                    // goto LABEL_537;
                }
                v611 = env;
                NativeSupport.raw(a1, Void.class, Void.TYPE);
                v595 = env;
                // label LABEL_600:
                v570 = NativeSupport.raw(a1);
                // goto LABEL_538;
                NativeSupport.raw(a1, v613, 0, v614);
                if (Integer.class == 0) {
                    // goto LABEL_537;
                }
                v611 = env;
                v618 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v613[1] = v618;
                if (Long.class == 0) {
                    // goto LABEL_537;
                }
                v611 = env;
                v623 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v613[2] = v623;
                v613[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_537;
                }
                v626 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_537;
                }
                v595 = env;
                v628 = NativeSupport.raw(a1, 3, Object.class, 0, v613, v603);
                v628[0] = v593;
                v628[1] = "\u00fe";
                v628[2] = v626;
                if (InternalUtil.class == 0) {
                    // goto LABEL_537;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_537;
                }
                v659 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_537;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_537;
                }
                v659 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_537;
                }
                v634 = NewGlobalRef(v659);
                v659 = sub_46EF4360ED20(a1, 91890, v634);
                // goto LABEL_99;
                // goto LABEL_600;
                v570 = NativeSupport.raw(a1);
            } else {
                v570 = NativeSupport.raw(a1);
            }
            // label LABEL_538:
            v164 = env;
            if ((NativeSupport.raw(a1, v570, Pl.class)) == 0) {
                if ((v570 instanceof Pl) == 0) {
                    // goto LABEL_155;
                }
                // goto LABEL_252;
            }
            // goto LABEL_231;
            // goto LABEL_607;
        }
        return;
        v362 = (int)v23;
        v662 = 3;
        v367 = Integer.valueOf(v362);
        if (((int)v23) == 0) {
            // goto LABEL_596;
        }
        // [invalid target] (int)v23[0] = /*value unresolved*/ null;
        v368 = WORD1(v23);
        v369 = Integer.valueOf(v368);
        if ((WORD1(v23)) == 0) {
            // goto LABEL_596;
        }
        WORD1(v23)[0] = /*value unresolved*/ null;
        v370 = (int)(v23 >>> 32);
        v371 = Integer.valueOf(v370);
        if ((int)(v23 <= >> 32)) {
            // goto LABEL_596;
        }
        // [invalid target] (int)(v23 >>> 32)[0] = /*value unresolved*/ null;
        v373 = Integer.valueOf(v11);
        if (v11 == 0) {
            // goto LABEL_596;
        }
        v11[0] = /*value unresolved*/ null;
        if (self == 0) {
            // label LABEL_596:
            // goto LABEL_597;
        }
        v660 = self.E(v11);
        if (v22 < 2) {
            v376 = -(v22 != 1);
        }
        if (v22 > 0) {
            if ((v660 == 0) || ((v660 instanceof AU) == 0)) {
                // goto LABEL_613;
            }
        }
        if ((v660 instanceof AU) == 0) {
            // label LABEL_597:
            return;
        }
        if (((int)(NativeSupport.raw(91893, v659))) == 0) {
            v383 = Object.lookup();
            return;
            v385 = new Class[3];
            v385[0] = MethodHandles.Lookup.class;
            v385[1] = String.class;
            v385[2] = MethodType.class;
            v391 = MethodType.methodType();
            return;
            v663 = v383.findStatic();
            return;
            v396 = new Class[3];
            v396[0] = Object.class;
            v396[1] = Long.TYPE;
            v396[2] = Long.TYPE;
            v405 = MethodType.methodType();
            v407 = new Object[3];
            v407[0] = v383;
            v407[1] = "\u00fe";
            v407[2] = v405;
            v659 = InternalUtil.invokeMethodHandle();
            v659 = InternalUtil.spreadOf();
            v413 = NewGlobalRef(v659);
            v659 = sub_46EF4360ED20(a1, 91893, v413);
        }
        v415 = new Object[3];
        v415[0] = v660;
        v420 = Long.valueOf();
        v415[1] = v420;
        v421 = Long.valueOf();
        v415[2] = v421;
        v424 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(91894, v659))) == 0) {
            v426 = Object.lookup();
            return;
            v428 = new Class[3];
            v428[0] = MethodHandles.Lookup.class;
            v428[1] = String.class;
            v428[2] = MethodType.class;
            v434 = MethodType.methodType();
            return;
            v664 = v426.findStatic();
            return;
            v439 = new Class[3];
            v439[0] = Object.class;
            v439[1] = Long.TYPE;
            v439[2] = Long.TYPE;
            v448 = MethodType.methodType();
            v450 = new Object[3];
            v450[0] = v426;
            v450[1] = "H";
            v450[2] = v448;
            v659 = InternalUtil.invokeMethodHandle();
            v659 = InternalUtil.spreadOf();
            v454 = NewGlobalRef(v659);
            v659 = sub_46EF4360ED20(a1, 91894, v454);
        }
        v456 = new Object[3];
        v456[0] = v424;
        v461 = Long.valueOf();
        v456[1] = v461;
        v462 = Long.valueOf();
        v456[2] = v462;
        v465 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(91895, v659))) == 0) {
            v467 = Object.lookup();
            return;
            v469 = new Class[3];
            v469[0] = MethodHandles.Lookup.class;
            v469[1] = String.class;
            v469[2] = MethodType.class;
            v475 = MethodType.methodType();
            return;
            v664 = v467.findStatic();
            v483 = new Class[4];
            v483[0] = Object.class;
            v483[1] = Object.class;
            v483[2] = Long.TYPE;
            v483[3] = Long.TYPE;
            v493 = MethodType.methodType();
            v495 = new Object[3];
            v495[0] = v467;
            v495[1] = "\u00fe";
            v495[2] = v493;
            v659 = InternalUtil.invokeMethodHandle();
            v659 = InternalUtil.spreadOf();
            v499 = NewGlobalRef(v659);
            v659 = sub_46EF4360ED20(a1, 91895, v499);
        }
        v501 = new Object[4];
        v501[0] = self.E;
        v501[1] = v465;
        v506 = Long.valueOf();
        v501[2] = v506;
        v507 = Long.valueOf();
        v501[3] = v507;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(91896, v659))) == 0) {
            v514 = Object.lookup();
            return;
            v516 = new Class[3];
            v516[0] = MethodHandles.Lookup.class;
            v516[1] = String.class;
            v516[2] = MethodType.class;
            v523 = MethodType.methodType();
            return;
            v663 = v514.findStatic();
            v531 = new Class[4];
            v531[0] = Object.class;
            v531[1] = Integer.TYPE;
            v531[2] = Long.TYPE;
            v531[3] = Long.TYPE;
            v544 = MethodType.methodType();
            v546 = new Object[3];
            v546[0] = v514;
            v546[1] = "\u00fe";
            v546[2] = v544;
            v659 = InternalUtil.invokeMethodHandle();
            v659 = InternalUtil.spreadOf();
            v552 = NewGlobalRef(v659);
            v659 = sub_46EF4360ED20(a1, 91896, v552);
        }
        v554 = new Object[4];
        v554[0] = self.M;
        v558 = Integer.valueOf();
        v554[1] = v558;
        v563 = Long.valueOf();
        v554[2] = v563;
        v564 = Long.valueOf();
        v554[3] = v564;
        InternalUtil.invokeSpread();
        // goto LABEL_613;
    }

    // native EA: 0x46ef37149a60  (([Ljava/lang/Object;)V)
    // lift confidence: medium
     void u(Object[] arg0) {
            byte v8;
            long v18;
            long v22;
            long v27;
            long v28;
            long v33;
            long v39;
            long v40;
            long v50;
            long v52;
            long v55;
            long v60;
            long v69;
            long v72;
            long v84;
            long v86;
            long v92;
            long v94;
            long v96;
            long v102;
            long v110;
            long v113;
            long v122;
            long v124;
            long v128;
            long v134;

        if (arg0 == 0) {
            // goto LABEL_41;
        }
        if (arg0.length <= 0) {
            // goto LABEL_41;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_41:
            return;
        }
        if (arg0[0] != 0) {
            arg0[0].longValue();
            if (((int)(NativeSupport.raw(91886, v134))) == 0) {
                v50 = Object.lookup();
                return;
                v52 = new Class[3];
                v55 = env;
                NativeSupport.raw(a1, v52, 0, MethodHandles.Lookup.class);
                v52[1] = String.class;
                v52[2] = MethodType.class;
                v60 = MethodType.methodType();
                v50.findStatic();
                v69 = new Class[4];
                v72 = env;
                NativeSupport.raw(a1, v69, 0, Object.class);
                v69[1] = Integer.TYPE;
                v69[2] = Long.TYPE;
                v69[3] = Long.TYPE;
                v84 = MethodType.methodType();
                v86 = new Object[3];
                v86[0] = v50;
                v86[1] = "\u00fe";
                v86[2] = v84;
                v134 = InternalUtil.invokeMethodHandle();
                v134 = InternalUtil.spreadOf();
                v92 = NewGlobalRef(v134);
                v134 = sub_46EF4360ED20(a1, 91886, v92);
            }
            v18 = new Object[4];
            v18[0] = self.M;
            v22 = Integer.valueOf();
            v18[1] = v22;
            v27 = Long.valueOf();
            v18[2] = v27;
            v28 = Long.valueOf();
            v18[3] = v28;
            InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(91888, v134))) == 0) {
                v94 = Object.lookup();
                return;
                v96 = new Class[3];
                v96[0] = MethodHandles.Lookup.class;
                v96[1] = String.class;
                v96[2] = MethodType.class;
                v102 = MethodType.methodType();
                return;
                v94.findStatic();
                v110 = new Class[3];
                v113 = env;
                NativeSupport.raw(a1, v110, 0, Object.class);
                v110[1] = Long.TYPE;
                v110[2] = Long.TYPE;
                v122 = MethodType.methodType();
                v124 = new Object[3];
                v124[0] = v94;
                v124[1] = "\u00fe";
                v124[2] = v122;
                v134 = InternalUtil.invokeMethodHandle();
                v134 = InternalUtil.spreadOf();
                v128 = NewGlobalRef(v134);
                v134 = sub_46EF4360ED20(a1, 91888, v128);
            }
            v33 = new Object[3];
            v33[0] = self;
            v39 = Long.valueOf();
            v33[1] = v39;
            v40 = Long.valueOf();
            v33[2] = v40;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef3714b020  (([Ljava/lang/Object;)V)
    // lift confidence: medium
     void w(Object[] arg0) {
            byte v8;
            long v16;
            long v21;
            long v22;
            long v26;
            long v33;
            long v35;
            long v42;
            long v47;
            long v53;
            long v56;
            long v58;
            long v64;
            Object[] v67 = new Object[10];

        if (arg0 == 0) {
            // goto LABEL_32;
        }
        if (arg0.length <= 0) {
            // goto LABEL_32;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_32:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_34;
        }
        arg0[0].longValue();
        self.d();
        if (((int)(NativeSupport.raw(91889, stack))) == 0) {
            v33 = Object.lookup();
            return;
            v35 = new Class[3];
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = MethodType.class;
            v42 = MethodType.methodType();
            return;
            v47 = new Class[2];
            v53 = GetStaticObjectField(Long.class);
            v47[0] = v53;
            v47[1] = Long.TYPE;
            v56 = MethodType.methodType();
            v58 = new Object[3];
            v58[0] = v33;
            v58[1] = "H";
            v58[2] = v56;
            v64 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v16 = new Object[2];
        v21 = Long.valueOf();
        v16[0] = v21;
        v22 = Long.valueOf();
        v16[1] = v22;
        v26 = InternalUtil.invokeSpread();
        if (v26 != 0) {
            v26.R();
            return;
        }
        // goto LABEL_34;
    }

    // native EA: 0x46ef3714bb50  (([Ljava/lang/Object;)V)
    // lift confidence: high
     void t(Object[] arg0) {
        if (self.v != 0) {
            self.v.run();
        }
    }

    // native EA: 0x46ef3714bd00  (([Ljava/lang/Object;)La/AY;)
    // lift confidence: low
    private AY E(Object[] arg0) {
            byte v7;
            int v17;
            long v20;
            long v24;
            long v26;
            long v31;
            long v32;
            long v37;
            long v39;
            long v46;
            long v51;
            long v59;
            long v61;
            long v67;
            long v71;
            long v79;
            long v81;
            long v82;
            long v86;
            long v90;
            long v94;
            long v97;
            long v98;
            long v101;
            long v103;
            long v108;
            long v109;
            long v113;
            long v116;
            long v117;
            long v119;
            long v121;
            long v128;
            long v133;
            long v142;
            long v144;
            long v150;
            long v152;
            long v159;
            long v161;
            long v167;
            long v170;
            long v175;
            long v177;
            long v179;
            long v185;
            long v189;
            long v194;
            long v195;
            long v199;
            long v200;
            long v203;
            long v205;
            long v212;
            long v217;
            long v226;
            long v228;
            long v234;
            long v241;
            long v245;
            long v249;
            long v252;
            long v255;
            long v257;
            long v264;
            long v273;
            long v280;
            long v282;
            long v286;
            long v288;
            long v292;
            long v296;
            long v300;
            int v304;
            long v306;
            long v308;
            long v315;
            long v324;
            long v331;
            long v333;
            long v339;
            long v341;
            long v343;
            long v350;
            long v359;
            long v366;
            long v368;
            long v374;
            long v376;
            long v380;
            long v384;
            long v388;
            long v391;
            long v393;
            long v400;
            long v409;
            long v416;
            long v418;
            long v422;
            long v424;
            long v428;
            long v432;
            long v436;
            int v440;
            long v453;
            long v455;
            long v456;
            long v463;
            long v465;
            long v469;
            long v474;
            long v476;
            long v479;
            long v481;
            long v487;
            long v489;
            long v495;
            long v496;
            long v500;
            long v503;
            long v505;
            long v512;
            long v517;
            long v523;
            long v526;
            long v528;
            long v534;
            long v536;
            long v542;
            long v543;
            long v547;
            long v553;
            long v558;
            long v560;
            long v567;
            long v572;
            long v581;
            long v583;
            long v589;
            long v591;
            long v596;
            long v597;
            long v601;
            long v603;
            long v605;
            long v608;
            long v610;
            long v611;
            long v614;
            long v618;
            byte v620;
            long v622;
            long v628;
            long v629;
            long v634;
            long v636;
            long v639;
            long v641;
            long v647;
            long v648;
            long v652;
            long v654;
            long v661;
            long v666;
            long v675;
            long v677;
            long v683;
            long v685;
            long v690;
            long v691;
            long v695;
            long v696;
            long v698;
            long v704;
            long v705;
            long v709;
            long v711;
            long v718;
            long v719;
            long v721;
            long v728;
            long v729;
            long v730;
            long v731;
            long v733;
            long v735;
            long v736;
            long v737;

        v731 = 0;
        if (arg0 == 0) {
            // goto LABEL_125;
        }
        if (arg0.length <= 0) {
            // goto LABEL_37;
        }
        v7 = arg0[0] instanceof Integer;
        if (v7 == 0) {
            // label LABEL_39:
            // goto LABEL_126;
        }
        if (arg0[0] == 0) {
            // goto LABEL_125;
        }
        v730 = arg0[0].intValue();
        v731 = 2;
        if (arg0 == 0) {
            // goto LABEL_125;
        }
        if ((((int)v731) >= arg0.length) || (((int)v731) < 0)) {
            // goto LABEL_37;
        }
        v730 = arg0[v731];
        if ((v730 instanceof Integer) == 0) {
            // label LABEL_40:
            // goto LABEL_39;
        }
        if (v730 == 0) {
            // goto LABEL_125;
        }
        v730 = v730.intValue();
        v731 = 3;
        if (arg0 == 0) {
            // goto LABEL_125;
        }
        if ((((int)v731) >= arg0.length) || (((int)v731) < 0)) {
            // label LABEL_37:
            // goto LABEL_126;
        }
        v730 = arg0[v731];
        if ((v730 instanceof Integer) == 0) {
            // goto LABEL_40;
        }
        if (v730 == 0) {
            // goto LABEL_125;
        }
        v730 = v730.intValue();
        v17 = (int)v730;
        v731 = 1;
        if (arg0 == 0) {
            // goto LABEL_125;
        }
        if ((((int)v731) >= arg0.length) || (((int)v731) < 0)) {
            // goto LABEL_37;
        }
        v730 = arg0[v731];
        if ((v730 instanceof Integer) == 0) {
            // goto LABEL_40;
        }
        if (v730 == 0) {
            // label LABEL_125:
            // label LABEL_126:
            // goto LABEL_127;
        }
        v730 = v730.intValue();
        v20 = (((long)((int)v730)) << 32) | ((int)(v730 << 16));
        v731 = 48;
        v729 = v17 | v20;
        v24 = v729 ^ CES.a;
        if (((int)(NativeSupport.raw(91897, v728))) == 0) {
            v37 = Object.lookup();
            return null;
            v39 = new Class[3];
            v39[0] = MethodHandles.Lookup.class;
            v39[1] = String.class;
            v39[2] = MethodType.class;
            v46 = MethodType.methodType();
            v733 = v37.findStatic();
            return null;
            v51 = new Class[2];
            v51[0] = Long.TYPE;
            v51[1] = Long.TYPE;
            v59 = MethodType.methodType();
            v61 = new Object[3];
            v61[0] = v37;
            v61[1] = "H";
            v61[2] = v59;
            v728 = InternalUtil.invokeMethodHandle();
            v728 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v728);
            v728 = sub_46EF4360ED20(a1, 91897, v67);
        }
        v26 = new Object[2];
        v31 = Long.valueOf();
        v26[0] = v31;
        v32 = Long.valueOf();
        v26[1] = v32;
        v71 = InternalUtil.invokeSpread();
        v729 = v730;
        if (v71 != 0) {
            // goto LABEL_72;
        }
        v730 = 4775;
        v79 = v24 ^ 0x2A9FA444095C7ECD;
        v731 = v24 ^ 0x2A9FA444095C7ECD;
        if (((int)(NativeSupport.raw(91899, v728))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_132;
            }
            if (lookup == 0) {
                // goto LABEL_132;
            }
            v116 = Object.lookup();
            // goto LABEL_132;
            v81 = env;
            if (Class.class == 0) {
                // goto LABEL_186;
            }
            v152 = NativeSupport.raw(a1, 3, Class.class, 0);
            v81 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_186;
            }
            NativeSupport.raw(a1, v152, 0, MethodHandles.Lookup.class);
            v81 = env;
            if (String.class == 0) {
                // goto LABEL_186;
            }
            NativeSupport.raw(a1, v152, 1, String.class);
            v81 = env;
            if (MethodType.class == 0) {
                // goto LABEL_186;
            }
            NativeSupport.raw(a1, v152, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_132;
            }
            v159 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_132;
            }
            // goto LABEL_132;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_132;
            }
            v161 = env;
            if (self.findStatic == 0) {
                v117 = NativeSupport.raw(a1);
                // goto LABEL_187;
            }
            NativeSupport.raw(a1, aBxes);
            v116.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_132;
            }
            if (Integer.class == 0) {
                // goto LABEL_132;
            }
            v167 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_240;
            }
            v733 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v81 = env;
            if (Class.class == 0) {
                // goto LABEL_186;
            }
            v170 = NativeSupport.raw(a1, 2, Class.class, 0);
            v170[0] = Integer.TYPE;
            if (Long.class == 0) {
                // label LABEL_132:
                v117 = NativeSupport.exceptionOccurred();
                // label LABEL_187:
                v101 = env;
                if (Pl.class == 0) {
                    // goto LABEL_697;
                }
                if ((NativeSupport.raw(a1, v117, Pl.class)) == 0) {
                    // goto LABEL_698;
                }
                if (((int)(NativeSupport.raw(91902, v728))) == 0) {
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
                    v228[1] = "H";
                    v228[2] = v226;
                    v728 = InternalUtil.invokeMethodHandle();
                    v728 = InternalUtil.spreadOf();
                    v234 = NewGlobalRef(v728);
                    v728 = sub_46EF4360ED20(a1, 91902, v234);
                }
                v189 = new Object[3];
                v189[0] = v117;
                v194 = Long.valueOf();
                v189[1] = v194;
                v195 = Long.valueOf();
                v189[2] = v195;
                v199 = InternalUtil.invokeSpread();
                if (v199 != 0) {
                    // goto LABEL_200;
                }
                // label LABEL_127:
                return null;
            }
            v167 = env;
            if (Long.TYPE == 0) {
                // label LABEL_240:
                v117 = NativeSupport.raw(a1);
                // goto LABEL_187;
            }
            v175 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v170[1] = v175;
            if (MethodType.class == 0) {
                // goto LABEL_132;
            }
            v177 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_132;
            }
            v81 = env;
            if (Object.class == 0) {
                // label LABEL_186:
                v117 = NativeSupport.raw(a1);
                // goto LABEL_187;
            }
            v179 = NativeSupport.raw(a1, 3, Object.class, 0, v170, v159);
            v179[0] = v116;
            v179[1] = "q";
            v179[2] = v177;
            if (InternalUtil.class == 0) {
                // goto LABEL_132;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_132;
            }
            v728 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_132;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_132;
            }
            v728 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_132;
            }
            v185 = NewGlobalRef(v728);
            v728 = sub_46EF4360ED20(a1, 91899, v185);
        }
        v81 = env;
        if (Object.class == 0) {
            // goto LABEL_186;
        }
        v82 = NativeSupport.raw(a1, 2, Object.class, 0, v26);
        if (Integer.class == 0) {
            // goto LABEL_132;
        }
        if (Integer.class == 0) {
            // goto LABEL_132;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_132;
        }
        v86 = Integer.valueOf();
        v82[0] = v86;
        if (NativeSupport.hasException()) {
            // goto LABEL_132;
        }
        if (Long.class == 0) {
            // goto LABEL_132;
        }
        if (Long.class == 0) {
            // goto LABEL_132;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_132;
        }
        v90 = Long.valueOf();
        v82[1] = v90;
        if (NativeSupport.hasException()) {
            // goto LABEL_132;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_132;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_132;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_132;
        }
        v94 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_132;
        }
        if (Integer.class == 0) {
            // goto LABEL_132;
        }
        if (self.intValue == 0) {
            // goto LABEL_132;
        }
        v730 = v94.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_132;
        }
        if (((int)v199) < ((int)v730)) {
            if (v730 < 0) {
                return null;
            }
            v729 = v730;
            // label LABEL_72:
            if (self == 0) {
                v97 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_235;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_111:
                    v98 = NativeSupport.exceptionOccurred();
                    // goto LABEL_112;
                }
            }
            if (CES.class == 0) {
                // goto LABEL_111;
            }
            if (self.q == 0) {
                // goto LABEL_111;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_111;
            }
            if (List.class == 0) {
                // goto LABEL_111;
            }
            if (self.size == 0) {
                // goto LABEL_111;
            }
            if (self.q == 0) {
                // goto LABEL_229;
            }
            v730 = self.q.size();
            if (NativeSupport.hasException()) {
                // goto LABEL_111;
            }
            if (((int)v729) >= ((int)v730)) {
                return null;
            }
            if (self == 0) {
                v97 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_235;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_111;
                }
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_111;
            }
            v730 = v730;
            if (self.get == 0) {
                // goto LABEL_111;
            }
            if (self.q != 0) {
                v729 = self.q.get(v730);
                if (NativeSupport.hasException()) {
                    // goto LABEL_111;
                }
                if (AY.class == 0) {
                    // goto LABEL_111;
                }
                if ((v729 instanceof AY) != 0) {
                    return null;
                }
            } else {
                // label LABEL_229:
            }
            v97 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_111;
            // label LABEL_235:
            v98 = NativeSupport.raw(a1);
            // label LABEL_112:
            v101 = env;
            if ((NativeSupport.raw(a1, v98, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(91922, v728))) == 0) {
                    v119 = Object.lookup();
                    return null;
                    v121 = new Class[3];
                    v121[0] = MethodHandles.Lookup.class;
                    v121[1] = String.class;
                    v121[2] = MethodType.class;
                    v128 = MethodType.methodType();
                    return null;
                    v119.findStatic();
                    return null;
                    v133 = new Class[3];
                    v133[0] = Object.class;
                    v133[1] = Long.TYPE;
                    v133[2] = Long.TYPE;
                    v142 = MethodType.methodType();
                    v144 = new Object[3];
                    v144[0] = v119;
                    v144[1] = "H";
                    v144[2] = v142;
                    v728 = InternalUtil.invokeMethodHandle();
                    v728 = InternalUtil.spreadOf();
                    v150 = NewGlobalRef(v728);
                    v728 = sub_46EF4360ED20(a1, 91922, v150);
                }
                v103 = new Object[3];
                v103[0] = v98;
                v108 = Long.valueOf();
                v103[1] = v108;
                v109 = Long.valueOf();
                v103[2] = v109;
                v113 = InternalUtil.invokeSpread();
                if (v113 == 0) {
                    // goto LABEL_125;
                }
                // goto LABEL_200;
                return null;
            }
            // label LABEL_698:
            v200 = env;
            // goto LABEL_699;
            // label LABEL_697:
            NativeSupport.raw(a1);
            // goto LABEL_698;
        }
        v729 = v730;
        v730 = 4775;
        if (((int)(NativeSupport.raw(91903, v728))) == 0) {
            v306 = Object.lookup();
            return null;
            v308 = new Class[3];
            v308[0] = MethodHandles.Lookup.class;
            v308[1] = String.class;
            v308[2] = MethodType.class;
            v315 = MethodType.methodType();
            return null;
            v733 = v306.findStatic();
            v324 = new Class[2];
            v324[0] = Integer.TYPE;
            v324[1] = Long.TYPE;
            v331 = MethodType.methodType();
            v333 = new Object[3];
            v333[0] = v306;
            v333[1] = "q";
            v333[2] = v331;
            v728 = InternalUtil.invokeMethodHandle();
            v728 = InternalUtil.spreadOf();
            v339 = NewGlobalRef(v728);
            v728 = sub_46EF4360ED20(a1, 91903, v339);
        }
        v241 = new Object[2];
        v245 = Integer.valueOf();
        v241[0] = v245;
        v249 = Long.valueOf();
        v241[1] = v249;
        v252 = InternalUtil.invokeSpread();
        v730 = v252.intValue();
        v729 = v729 - v730;
        v730 = 23219;
        v737 = v24 ^ 0x7A250ACD28A336DD;
        v731 = v24 ^ 0x7A250ACD28A336DD;
        if (((int)(NativeSupport.raw(91905, v728))) == 0) {
            v255 = Object.lookup();
            return null;
            v257 = new Class[3];
            v257[0] = MethodHandles.Lookup.class;
            v257[1] = String.class;
            v257[2] = MethodType.class;
            v264 = MethodType.methodType();
            return null;
            v736 = v255.findStatic();
            v273 = new Class[2];
            v273[0] = Integer.TYPE;
            v273[1] = Long.TYPE;
            v280 = MethodType.methodType();
            v282 = new Object[3];
            v282[0] = v255;
            v282[1] = "q";
            v282[2] = v280;
            v728 = InternalUtil.invokeMethodHandle();
            v728 = InternalUtil.spreadOf();
            v286 = NewGlobalRef(v728);
            v728 = sub_46EF4360ED20(a1, 91905, v286);
        }
        v288 = new Object[2];
        v292 = Integer.valueOf();
        v288[0] = v292;
        v296 = Long.valueOf();
        v288[1] = v296;
        v300 = InternalUtil.invokeSpread();
        v730 = v300.intValue();
        if (((int)v730) == 0) {
        }
        if (v730 == (-1)) {
            v304 = -((int)v729);
        } else {
            v304 = ((int)v729) / v730;
        }
        v736 = v304;
        v729 = v730;
        v730 = 4775;
        if (((int)(NativeSupport.raw(91906, v728))) == 0) {
            v341 = Object.lookup();
            return null;
            v343 = new Class[3];
            v343[0] = MethodHandles.Lookup.class;
            v343[1] = String.class;
            v343[2] = MethodType.class;
            v350 = MethodType.methodType();
            return null;
            v341.findStatic();
            v359 = new Class[2];
            v359[0] = Integer.TYPE;
            v359[1] = Long.TYPE;
            v366 = MethodType.methodType();
            v368 = new Object[3];
            v368[0] = v341;
            v368[1] = "q";
            v368[2] = v366;
            v728 = InternalUtil.invokeMethodHandle();
            v728 = InternalUtil.spreadOf();
            v374 = NewGlobalRef(v728);
            v728 = sub_46EF4360ED20(a1, 91906, v374);
        }
        v376 = new Object[2];
        v380 = Integer.valueOf();
        v376[0] = v380;
        v384 = Long.valueOf();
        v376[1] = v384;
        v388 = InternalUtil.invokeSpread();
        v730 = v388.intValue();
        v729 = v729 - v730;
        v730 = 23219;
        if (((int)(NativeSupport.raw(91907, v728))) == 0) {
            v391 = Object.lookup();
            return null;
            v393 = new Class[3];
            v393[0] = MethodHandles.Lookup.class;
            v393[1] = String.class;
            v393[2] = MethodType.class;
            v400 = MethodType.methodType();
            return null;
            v391.findStatic();
            v409 = new Class[2];
            v409[0] = Integer.TYPE;
            v409[1] = Long.TYPE;
            v416 = MethodType.methodType();
            v418 = new Object[3];
            v418[0] = v391;
            v418[1] = "q";
            v418[2] = v416;
            v728 = InternalUtil.invokeMethodHandle();
            v728 = InternalUtil.spreadOf();
            v422 = NewGlobalRef(v728);
            v728 = sub_46EF4360ED20(a1, 91907, v422);
        }
        v424 = new Object[2];
        v428 = Integer.valueOf();
        v424[0] = v428;
        v432 = Long.valueOf();
        v424[1] = v432;
        v436 = InternalUtil.invokeSpread();
        v730 = v436.intValue();
        if (((int)v730) == 0) {
        }
        v440 = v730 == (-1) ? 0 : ((int)v729) % v730;
        v733 = v440;
        v729 = v736;
        if (self.q == 0) {
            // goto LABEL_671;
        }
        v730 = self.q.size();
        if (self == 0) {
        }
        v730 = v736;
        if (self.q == 0) {
            // label LABEL_671:
            // goto LABEL_127;
        }
        v729 = self.q.get(v730);
        if (v729 == 0) {
            return null;
        }
        if ((v729 instanceof AU) == 0) {
            return null;
        }
        if ((v729 instanceof AU) == 0) {
            // label LABEL_604:
            return null;
        }
        v729 = v733;
        if (((int)(NativeSupport.raw(91913, v728))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_542;
            }
            if (lookup == 0) {
                // goto LABEL_542;
            }
            v453 = Object.lookup();
            // goto LABEL_542;
            v455 = env;
            if (Class.class == 0) {
                // goto LABEL_537;
            }
            v456 = NativeSupport.raw(a1, 3, Class.class, 0);
            v455 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_537;
            }
            NativeSupport.raw(a1, v456, 0, MethodHandles.Lookup.class);
            v455 = env;
            if (String.class == 0) {
                // goto LABEL_537;
            }
            NativeSupport.raw(a1, v456, 1, String.class);
            v455 = env;
            if (MethodType.class == 0) {
                // goto LABEL_537;
            }
            NativeSupport.raw(a1, v456, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_542;
            }
            v463 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            // goto LABEL_542;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_542;
            }
            v465 = env;
            if (self.findStatic == 0) {
                // goto LABEL_538;
            }
            v718 = NativeSupport.raw(a1, "c");
            v735 = v453.findStatic();
            // goto LABEL_542;
            v455 = env;
            if (Class.class == 0) {
                // goto LABEL_537;
            }
            v469 = NativeSupport.raw(a1, 3, Class.class, 0, v718, v463, MethodHandles.Lookup.class, v728);
            v455 = env;
            if (Object.class == 0) {
                // goto LABEL_537;
            }
            NativeSupport.raw(a1, v469, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_542;
            }
            v474 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_586;
            }
            v476 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v469[1] = v476;
            v469[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_542;
            }
            v479 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            v455 = env;
            if (Object.class == 0) {
                // goto LABEL_537;
            }
            v481 = NativeSupport.raw(a1, 3, Object.class, 0, v469);
            v481[0] = v453;
            v481[1] = "\u00fe";
            v481[2] = v479;
            if (InternalUtil.class == 0) {
                // goto LABEL_542;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_542;
            }
            v728 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_542;
            }
            v728 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            v487 = NewGlobalRef(v728);
            v728 = sub_46EF4360ED20(a1, 91913, v487);
        }
        v455 = env;
        if (Object.class == 0) {
            // goto LABEL_537;
        }
        v489 = NativeSupport.raw(a1, 3, Object.class, 0);
        v489[0] = v729;
        if (Long.class == 0) {
            // goto LABEL_542;
        }
        if (Long.class == 0) {
            // goto LABEL_542;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_542;
        }
        v495 = Long.valueOf();
        v489[1] = v495;
        if (NativeSupport.hasException()) {
            // goto LABEL_542;
        }
        v496 = Long.valueOf();
        v489[2] = v496;
        if (NativeSupport.hasException()) {
            // goto LABEL_542;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_542;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_542;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_542;
        }
        v500 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_542;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_542;
        }
        if (List.class == 0) {
            // goto LABEL_542;
        }
        if (self.size == 0) {
            // goto LABEL_542;
        }
        if (v500 == 0) {
            // goto LABEL_539;
        }
        v730 = v500.size();
        if (NativeSupport.hasException()) {
            // goto LABEL_542;
        }
        if (((int)v729) >= ((int)v730)) {
            return null;
        }
        if (((int)(NativeSupport.raw(91916, v728))) != 0) {
            // label LABEL_519:
            v455 = env;
            v536 = NativeSupport.raw(a1, 3, Object.class, 0);
            v536[0] = v729;
            if (Long.class == 0) {
                // goto LABEL_542;
            }
            if (Long.class == 0) {
                // goto LABEL_542;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_542;
            }
            v542 = Long.valueOf();
            v536[1] = v542;
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            v543 = Long.valueOf();
            v536[2] = v543;
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_542;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_542;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_542;
            }
            v547 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            v730 = v733;
            if (List.class == 0) {
                // goto LABEL_542;
            }
            if (self.get == 0) {
                // goto LABEL_542;
            }
            if (v547 != 0) {
                v729 = v547.get(v730);
                if (NativeSupport.hasException()) {
                    // goto LABEL_542;
                }
                if (AY.class == 0) {
                    // goto LABEL_542;
                }
                if ((v729 instanceof AY) != 0) {
                    return null;
                }
                // label LABEL_540:
                v474 = env;
                NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
                // goto LABEL_542;
                // label LABEL_586:
                v553 = NativeSupport.raw(a1);
                // label LABEL_543:
                v101 = env;
                if (Pl.class == 0) {
                    // goto LABEL_697;
                }
                if ((NativeSupport.raw(a1, v553, Pl.class)) == 0) {
                    // goto LABEL_698;
                }
                if (((int)(NativeSupport.raw(91919, v728))) == 0) {
                    v558 = Object.lookup();
                    return null;
                    v560 = new Class[3];
                    v560[0] = MethodHandles.Lookup.class;
                    v560[1] = String.class;
                    v560[2] = MethodType.class;
                    v567 = MethodType.methodType();
                    return null;
                    v558.findStatic();
                    return null;
                    v572 = new Class[3];
                    v572[0] = Object.class;
                    v572[1] = Long.TYPE;
                    v572[2] = Long.TYPE;
                    v581 = MethodType.methodType();
                    v583 = new Object[3];
                    v583[0] = v558;
                    v583[1] = "H";
                    v583[2] = v581;
                    v728 = InternalUtil.invokeMethodHandle();
                    v728 = InternalUtil.spreadOf();
                    v589 = NewGlobalRef(v728);
                    v728 = sub_46EF4360ED20(a1, 91919, v589);
                }
                v591 = new Object[3];
                v591[0] = v553;
                v596 = Long.valueOf();
                v591[1] = v596;
                v597 = Long.valueOf();
                v591[2] = v597;
                v601 = InternalUtil.invokeSpread();
                if (v601 == 0) {
                    // goto LABEL_604;
                }
                // label LABEL_200:
                v200 = env;
                // label LABEL_699:
                NativeSupport.raw(a1);
                return null;
            }
            // label LABEL_539:
            // goto LABEL_540;
            // label LABEL_537:
            v553 = NativeSupport.raw(a1);
            // goto LABEL_543;
        }
        if (Object.class == 0) {
            // goto LABEL_542;
        }
        if (lookup == 0) {
            // goto LABEL_542;
        }
        v503 = Object.lookup();
        // goto LABEL_542;
        v455 = env;
        if (Class.class == 0) {
            // goto LABEL_537;
        }
        v505 = NativeSupport.raw(a1, 3, Class.class, 0);
        v455 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_537;
        }
        NativeSupport.raw(a1, v505, 0, MethodHandles.Lookup.class);
        v455 = env;
        if (String.class == 0) {
            // goto LABEL_537;
        }
        NativeSupport.raw(a1, v505, 1, String.class);
        v455 = env;
        if (MethodType.class == 0) {
            // goto LABEL_537;
        }
        NativeSupport.raw(a1, v505, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_542;
        }
        v512 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_542;
        }
        // goto LABEL_542;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_542;
        }
        v465 = env;
        v719 = NativeSupport.raw(a1, "c");
        v503.findStatic();
        // goto LABEL_542;
        v455 = env;
        if (Class.class == 0) {
            // goto LABEL_537;
        }
        v517 = NativeSupport.raw(a1, 3, Class.class, 0, v719, v512, MethodHandles.Lookup.class);
        v455 = env;
        if (Object.class == 0) {
            // goto LABEL_537;
        }
        NativeSupport.raw(a1, v517, 0, Object.class);
        v474 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_586;
        }
        v523 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v517[1] = v523;
        v517[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_542;
        }
        v526 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_542;
        }
        v455 = env;
        if (Object.class == 0) {
            // goto LABEL_537;
        }
        v528 = NativeSupport.raw(a1, 3, Object.class, 0, v517);
        v528[0] = v503;
        v528[1] = "\u00fe";
        v528[2] = v526;
        if (InternalUtil.class == 0) {
            // goto LABEL_542;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_542;
        }
        v728 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_542;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_542;
        }
        v728 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_542;
        }
        v534 = NewGlobalRef(v728);
        v728 = sub_46EF4360ED20(a1, 91916, v534);
        // goto LABEL_519;
        // label LABEL_542:
        v553 = NativeSupport.exceptionOccurred();
        // goto LABEL_543;
        // label LABEL_538:
        v553 = NativeSupport.raw(a1);
        // goto LABEL_543;
        v603 = NativeSupport.exceptionOccurred();
        v605 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v603, Pl.class)) == 0) {
                v620 = v603 instanceof Pl;
                // label LABEL_695:
                if (v620 == 0) {
                    // goto LABEL_698;
                }
                // label LABEL_696:
                // goto LABEL_632;
            }
            if (((int)(NativeSupport.raw(91908, v728))) != 0) {
                // label LABEL_674:
                v610 = env;
                v698 = NativeSupport.raw(a1, 3, Object.class, 0);
                v698[0] = v603;
                v704 = Long.valueOf();
                v698[1] = v704;
                v705 = Long.valueOf();
                v698[2] = v705;
                v709 = InternalUtil.invokeSpread();
                if (v709 != 0) {
                    Throw();
                } else {
                    v711 = env;
                    if (NullPointerException.class == 0) {
                        v648 = NativeSupport.raw(a1);
                        // goto LABEL_693;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_691;
                // goto LABEL_688;
            }
            if (Object.class == 0) {
                // goto LABEL_691;
            }
            if (lookup == 0) {
                // goto LABEL_691;
            }
            v608 = Object.lookup();
            if (NativeSupport.hasException()) {
                // label LABEL_600:
                v603 = NativeSupport.exceptionOccurred();
                v101 = env;
                if (Pl.class == 0) {
                    // goto LABEL_697;
                }
                if ((NativeSupport.raw(a1, v603, Pl.class)) == 0) {
                    // goto LABEL_698;
                }
                // goto LABEL_696;
            }
            // goto LABEL_691;
            v610 = env;
            if (Class.class == 0) {
                // goto LABEL_688;
            }
            v611 = NativeSupport.raw(a1, 3, Class.class, 0);
            v610 = env;
            // label LABEL_688:
            v648 = NativeSupport.raw(a1);
            // goto LABEL_693;
            NativeSupport.raw(a1, v611, 2, v614);
            if (methodType == 0) {
                // goto LABEL_691;
            }
            v618 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_600;
            }
            // goto LABEL_691;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_691;
            }
            v622 = env;
            if (self.findStatic == 0) {
                v648 = NativeSupport.raw(a1);
                // label LABEL_693:
                v101 = env;
                if (Pl.class == 0) {
                    // goto LABEL_697;
                }
                v620 = NativeSupport.raw(a1, v648, Pl.class);
                // goto LABEL_695;
            }
            v721 = NativeSupport.raw(a1, "c");
            v608.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_691:
                v648 = NativeSupport.exceptionOccurred();
                // goto LABEL_693;
            }
            v628 = env;
            v629 = NativeSupport.raw(a1, 3, Class.class, 0, v721, v618, MethodHandles.Lookup.class, v728);
            v628 = env;
            NativeSupport.raw(a1, v629, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_624;
            }
            v634 = env;
            if (Long.TYPE == 0) {
                v647 = NativeSupport.raw(a1);
                // goto LABEL_630;
            }
            v636 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v629[1] = v636;
            v629[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_624;
            }
            v639 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_624;
            }
            v628 = env;
            v641 = NativeSupport.raw(a1, 3, Object.class, 0, v629);
            v641[0] = v608;
            v641[1] = "H";
            v641[2] = v639;
            // label LABEL_624:
            v647 = NativeSupport.exceptionOccurred();
            // label LABEL_630:
            if ((v647 instanceof Pl) == 0) {
                v200 = env;
                // goto LABEL_699;
            }
            // label LABEL_632:
            if (((int)(NativeSupport.raw(91911, v728))) == 0) {
                v652 = Object.lookup();
                return null;
                v654 = new Class[3];
                v654[0] = MethodHandles.Lookup.class;
                v654[1] = String.class;
                v654[2] = MethodType.class;
                v661 = MethodType.methodType();
                return null;
                v652.findStatic();
                return null;
                v666 = new Class[3];
                v666[0] = Object.class;
                v666[1] = Long.TYPE;
                v666[2] = Long.TYPE;
                v675 = MethodType.methodType();
                v677 = new Object[3];
                v677[0] = v652;
                v677[1] = "H";
                v677[2] = v675;
                v728 = InternalUtil.invokeMethodHandle();
                v728 = InternalUtil.spreadOf();
                v683 = NewGlobalRef(v728);
                v728 = sub_46EF4360ED20(a1, 91911, v683);
            }
            v685 = new Object[3];
            v685[0] = v647;
            v690 = Long.valueOf();
            v685[1] = v690;
            v691 = Long.valueOf();
            v685[2] = v691;
            v695 = InternalUtil.invokeSpread();
            if (v695 != 0) {
                // goto LABEL_200;
            }
            // goto LABEL_671;
            v696 = NewGlobalRef(v728);
            v728 = sub_46EF4360ED20(a1, 91908, v696);
            // goto LABEL_674;
            v647 = NativeSupport.raw(a1);
            // goto LABEL_630;
            NativeSupport.exceptionOccurred();
        } else {
            NativeSupport.raw(a1);
        }
        // goto LABEL_698;
    }

    // native EA: 0x46ef371542a0  (([Ljava/lang/Object;)La/I3;)
    // lift confidence: low
    private I3 C(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x6, CallNonvirtualVoidMethodA x5, CallObjectMethodA x7, CallStaticObjectMethodA x10, ExceptionCheck x325, ExceptionClear x13, ExceptionOccurred x22, GetArrayLength x3, GetObjectArrayElement x3, GetObjectField x2, GetStaticLongField x1, GetStaticObjectField x57, IsInstanceOf x19, IsSameObject x2, NewGlobalRef x36, NewObjectArray x116, NewString x9, NewStringUTF x55, SetObjectArrayElemen
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef37166770  (([Ljava/lang/Object;)Ljava/lang/CharSequence;)
    // lift confidence: low
    private CharSequence w(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallBooleanMethodA x1, CallNonvirtualVoidMethodA x1, CallObjectMethodA x2, CallStaticObjectMethodA x1, ExceptionCheck x186, ExceptionClear x7, ExceptionOccurred x15, GetArrayLength x2, GetObjectArrayElement x2, GetObjectField x6, GetStaticLongField x1, GetStaticObjectField x38, IsInstanceOf x8, NewGlobalRef x16, NewObjectArray x68, NewStringUTF x33, PopLocalFrame x2, SetObjectArray
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef37171060  (([Ljava/lang/Object;)La/LM;)
    // lift confidence: low
    private LM k(Object[] arg0) {
            byte v13;
            long v16;
            long v21;
            long v25;
            long v30;
            long v35;
            long v36;
            long v40;
            long v49;
            long v50;
            long v70;
            long v72;
            long v75;
            long v80;
            long v83;
            long v90;
            long v93;
            long v98;
            long v107;
            long v109;
            long v115;
            long v116;
            long v121;
            long v125;
            long v126;
            long v127;
            long v128;
            long v129;
            long v130;
            long v131;
            long v132;
            int v133;
            int v134;
            int v135;

        v132 = 1;
        if (arg0 == 0) {
            // goto LABEL_39;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_40;
        }
        if ((arg0[1] instanceof AY) == 0) {
            // label LABEL_43:
            // label LABEL_44:
            // label LABEL_40:
            return null;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v13 = arg0[0] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_44;
        }
        if (arg0[0] == 0) {
            // goto LABEL_39;
        }
        v16 = arg0[0].longValue();
        v21 = v16 ^ CES.a;
        v131 = v21 ^ 0xF3C0679EC4F;
        v132 = (((int)v21) ^ 0x679EC4F) >> 16;
        v133 = (v21 ^ 0xF3C0679EC4F) >> 32;
        v134 = (((int)v21) ^ 0x679EC4F) >> 16;
        v135 = ((int)v21) ^ 0xEC4F;
        if (((int)(NativeSupport.raw(91925, v125))) == 0) {
            v129 = Object.lookup();
            v49 = new Class[1];
            v50 = env;
            NativeSupport.raw(a1, v49, 0, Object.class);
            v127 = MethodType.methodType();
            v121 = new Class[4];
            v121[0] = Integer.TYPE;
            v121[1] = Character.TYPE;
            v121[2] = Character.TYPE;
            v70 = env;
            NativeSupport.raw(a1, v121, 3);
            v116 = (int)(((int)(v121 >>> 32)) >>> 32);
            v72 = MethodType.methodType();
            v116 = 5;
            v128 = MethodHandleNatives.linkMethodHandleConstant();
            v75 = new Class[1];
            v75[0] = AY.class;
            v126 = MethodType.methodType();
            v80 = new Class[6];
            v83 = env;
            NativeSupport.raw(a1, v80, 0, MethodHandles.Lookup.class);
            v80[1] = String.class;
            v80[2] = MethodType.class;
            v80[3] = MethodType.class;
            v80[4] = MethodHandle.class;
            v80[5] = MethodType.class;
            v90 = MethodType.methodType();
            return null;
            v121 = v129.findStatic();
            v93 = new Class[4];
            v93[0] = CES.class;
            v98 = env;
            NativeSupport.raw(a1, v93, 1, Integer.TYPE);
            v93[2] = Character.TYPE;
            v93[3] = Character.TYPE;
            v107 = MethodType.methodType();
            v109 = new Object[6];
            v109[0] = v129;
            v109[1] = "apply";
            v109[2] = v107;
            v109[3] = v127;
            v109[4] = v128;
            v109[5] = v126;
            v125 = InternalUtil.invokeMethodHandle();
            v125 = InternalUtil.spreadOf();
            v115 = NewGlobalRef(v125);
            v125 = sub_46EF4360ED20(a1, 91925, v115);
        }
        v25 = new Object[4];
        v25[0] = self;
        v30 = Integer.valueOf();
        v25[1] = v30;
        v35 = Character.valueOf();
        v25[2] = v35;
        v36 = Character.valueOf();
        v25[3] = v36;
        v40 = InternalUtil.invokeSpread();
        if (self.N != 0) {
            v130 = self.N.computeIfAbsent(arg0[1]);
            if ((LM.class == 0) || ((v130 instanceof LM) != 0)) {
                return null;
            }
            // goto LABEL_43;
        }
        // label LABEL_39:
        // goto LABEL_40;
    }

    // native EA: 0x46ef37172500  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private static String A(Object[] arg0) {
            byte v12;
            long v19;
            long v21;
            long v26;
            long v27;
            long v31;
            long v34;
            long v36;
            long v39;
            long v45;
            long v48;
            long v54;
            long v57;
            long v59;
            long v65;
            long v72;
            long v76;
            long v80;
            long v84;
            long v87;
            long v91;
            long v92;
            long v94;
            long v96;
            long v98;
            long v103;
            long v104;
            long v108;
            long v109;
            long v113;
            long v115;
            long v122;
            long v127;
            long v136;
            long v138;
            long v144;
            long v145;
            long v147;
            long v149;
            long v156;
            long v165;
            long v172;
            long v174;
            long v180;
            long v182;
            long v184;
            long v191;
            long v200;
            long v207;
            long v209;
            long v213;
            long v217;
            long v221;
            long v231;
            long v232;
            long v233;
            long v234;
            long v235;
            long v236;
            long v239;

        v235 = 1;
        if (arg0 == 0) {
            // goto LABEL_106;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_107;
        }
        if ((arg0[1] instanceof De) == 0) {
            // label LABEL_30:
            // goto LABEL_107;
        }
        v235 = 0;
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v12 = arg0[0] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_30;
        }
        if (arg0[0] == 0) {
            // goto LABEL_106;
        }
        v234 = arg0[0].longValue();
        v19 = CES.a ^ v234;
        if (((int)(NativeSupport.raw(91932, v231))) == 0) {
            v34 = Object.lookup();
            return null;
            v36 = new Class[3];
            v39 = env;
            NativeSupport.raw(a1, v36, 0, MethodHandles.Lookup.class);
            v36[1] = String.class;
            v36[2] = MethodType.class;
            v45 = MethodType.methodType();
            v232 = v34.findStatic();
            return null;
            v48 = new Class[2];
            v54 = GetStaticObjectField(Long.class);
            v48[0] = v54;
            v48[1] = Long.TYPE;
            v57 = MethodType.methodType();
            v59 = new Object[3];
            v59[0] = v34;
            v59[1] = "H";
            v59[2] = v57;
            v231 = InternalUtil.invokeMethodHandle();
            v231 = InternalUtil.spreadOf();
            v65 = NewGlobalRef(v231);
            v231 = sub_46EF4360ED20(a1, 91932, v65);
        }
        v21 = new Object[2];
        v26 = Long.valueOf();
        v21[0] = v26;
        v27 = Long.valueOf();
        v21[1] = v27;
        v31 = InternalUtil.invokeSpread();
        if ((v31 | arg0[1]) == 0) {
            if (((int)(NativeSupport.raw(91937, v239))) != 0) {
                return null;
            }
            v92 = NativeSupport.newString(0);
            v239 = v92.intern();
            v145 = NewGlobalRef(v239);
            sub_46EF4360ED20(a1, 91937, v145);
            return null;
            v94 = NativeSupport.exceptionOccurred();
            v96 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v94, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(91938, v231))) == 0) {
                        v113 = Object.lookup();
                        return null;
                        v115 = new Class[3];
                        v115[0] = MethodHandles.Lookup.class;
                        v115[1] = String.class;
                        v115[2] = MethodType.class;
                        v122 = MethodType.methodType();
                        return null;
                        v113.findStatic();
                        return null;
                        v127 = new Class[3];
                        v127[0] = Object.class;
                        v127[1] = Long.TYPE;
                        v127[2] = Long.TYPE;
                        v136 = MethodType.methodType();
                        v138 = new Object[3];
                        v138[0] = v113;
                        v138[1] = "H";
                        v138[2] = v136;
                        v231 = InternalUtil.invokeMethodHandle();
                        v231 = InternalUtil.spreadOf();
                        v144 = NewGlobalRef(v231);
                        v231 = sub_46EF4360ED20(a1, 91938, v144);
                    }
                    v98 = new Object[3];
                    v98[0] = v94;
                    v103 = Long.valueOf();
                    v98[1] = v103;
                    v104 = Long.valueOf();
                    v98[2] = v104;
                    v108 = InternalUtil.invokeSpread();
                    if (v108 != 0) {
                        v109 = env;
                        // label LABEL_112:
                        NativeSupport.raw(a1);
                        return null;
                    }
                    // goto LABEL_106;
                    return null;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v109 = env;
            // goto LABEL_112;
        }
        if (v108 == 0) {
            // goto LABEL_106;
        }
        v233 = v108.name();
        if (v233 == 0) {
            // label LABEL_106:
            // label LABEL_107:
            // goto LABEL_108;
        }
        v233 = v233.toLowerCase(&Locale.ROOT);
        v234 = 20039;
        v235 = v19 ^ 0x6061E6FD6A1435DB;
        if (((int)(NativeSupport.raw(91947, v231))) == 0) {
            v147 = Object.lookup();
            return null;
            v149 = new Class[3];
            v149[0] = MethodHandles.Lookup.class;
            v149[1] = String.class;
            v149[2] = MethodType.class;
            v156 = MethodType.methodType();
            return null;
            v147.findStatic();
            v165 = new Class[2];
            v165[0] = Integer.TYPE;
            v165[1] = Long.TYPE;
            v172 = MethodType.methodType();
            v174 = new Object[3];
            v174[0] = v147;
            v174[1] = "q";
            v174[2] = v172;
            v231 = InternalUtil.invokeMethodHandle();
            v231 = InternalUtil.spreadOf();
            v180 = NewGlobalRef(v231);
            v231 = sub_46EF4360ED20(a1, 91947, v180);
        }
        v72 = new Object[2];
        v76 = Integer.valueOf();
        v72[0] = v76;
        v80 = Long.valueOf();
        v72[1] = v80;
        v84 = InternalUtil.invokeSpread();
        v234 = v84.intValue();
        v235 = 14238;
        v236 = v19 ^ 0x58AEC6CC42A0CC07;
        if (((int)(NativeSupport.raw(91948, v231))) == 0) {
            v182 = Object.lookup();
            return null;
            v184 = new Class[3];
            v184[0] = MethodHandles.Lookup.class;
            v184[1] = String.class;
            v184[2] = MethodType.class;
            v191 = MethodType.methodType();
            return null;
            v232 = v182.findStatic();
            v200 = new Class[2];
            v200[0] = Integer.TYPE;
            v200[1] = Long.TYPE;
            v207 = MethodType.methodType();
            v209 = new Object[3];
            v209[0] = v182;
            v209[1] = "q";
            v209[2] = v207;
            v231 = InternalUtil.invokeMethodHandle();
            v231 = InternalUtil.spreadOf();
            v213 = NewGlobalRef(v231);
            v231 = sub_46EF4360ED20(a1, 91948, v213);
        }
        v87 = new Object[2];
        v91 = Integer.valueOf();
        v87[0] = v91;
        v217 = Long.valueOf();
        v87[1] = v217;
        v221 = InternalUtil.invokeSpread();
        v235 = v221.intValue();
        if (v233 != 0) {
            v233 = v233.replace(v234);
            return null;
        }
        // label LABEL_108:
    }

    // native EA: 0x46ef37174f10  ((ICCLa/AY;)La/LM;)
    // lift confidence: medium
    private LM lambda$picks$0(int arg0, char arg1, char arg2, AY arg3) {
            long v11;
            long v15;
            long v20;
            long v21;
            long v27;
            long v30;
            long v36;
            long v42;
            long v45;
            long v57;
            long v59;
            long v65;
            long v69;

        if (((int)(NativeSupport.raw(91952, v69))) == 0) {
            v27 = Object.lookup();
            v30 = new Class[3];
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = MethodType.class;
            v36 = MethodType.methodType();
            v27.findStatic();
            return null;
            v42 = new Class[4];
            v45 = env;
            NativeSupport.raw(a1, v42, 0, Object.class);
            v42[1] = Integer.TYPE;
            v42[2] = Long.TYPE;
            v42[3] = Long.TYPE;
            v57 = MethodType.methodType();
            v59 = new Object[3];
            v59[0] = v27;
            v59[1] = "\u00fe";
            v59[2] = v57;
            v69 = InternalUtil.invokeMethodHandle();
            v69 = InternalUtil.spreadOf();
            v65 = NewGlobalRef(v69);
            v69 = sub_46EF4360ED20(a1, 91952, v65);
        }
        v11 = new Object[4];
        v11[0] = self.d;
        v15 = Integer.valueOf();
        v11[1] = v15;
        v20 = Long.valueOf();
        v11[2] = v20;
        v21 = Long.valueOf();
        v11[3] = v21;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef37175a60  (()V)
    // lift confidence: medium
    private static void lambda$new$0() {
        return;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef37175a70  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef37175a80  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef37176210  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x43DC;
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
        if (CES.class == 0) {
            // goto LABEL_186;
        }
        if (CES.c == 0) {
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
        if (CES.c == 0) {
            // goto LABEL_183;
        }
        v129 = CES.c.get(v9);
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
        if (CES.class == 0) {
            // goto LABEL_23;
        }
        if (CES.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (CES.e == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, CES.class, CES.e);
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
        if (((int)(NativeSupport.raw(91966, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 91966, v84);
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
        if (((int)(NativeSupport.raw(91969, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 91969, v108);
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
                    v129 = NativeSupport.raw(a1, CES.class, CES.e);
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
                                    if (CES.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= CES.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(91978, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 91978, v112);
                                    }
                                    if (CES.b[0] == 0) {
                                        break;
                                    }
                                    v129 = CES.b[0].getBytes(v106);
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
                                    v129 = CES.a(v129);
                                    if (CES.c == 0) {
                                        break;
                                    }
                                    v129 = CES.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(91973, v140))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                v56 = NativeSupport.newString(&0x450043002F0061);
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
                v30 = sub_46EF4360ED20(a1, 91973, v58);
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

    // native EA: 0x46ef37177f20  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef37178020  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = CES.a(v67);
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

    // native EA: 0x46ef37178b60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (CES.class == 0) {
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
        if (CES.class == 0) {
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
        if (((int)(NativeSupport.raw(91972, v96))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v60 = NativeSupport.newString(&0x450043002F0061);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 91972, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(91975, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 91975, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(91976, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 91976, v82);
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
            super.<init>(v89, CES.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef37179d20  ((IJ)I)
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
            Object[] v191 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x4F9F;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (CES.h == 0) {
            // goto LABEL_206;
        }
        v158 = CES.h.get(v9);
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
        if (CES.f == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= CES.f.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(CES.f, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(CES.f, v40, 2);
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
        if (CES.i == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = CES.i.get(v158);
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
            if (((int)(NativeSupport.raw(91984, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 91984, v119);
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
            if (((int)(NativeSupport.raw(91987, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 91987, v125);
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
                        if (((int)(NativeSupport.raw(91990, v181))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x450043002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 91990, v155);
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
            if (CES.class == 0) {
                // goto LABEL_185;
            }
            if (CES.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (CES.i == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, CES.class, CES.i);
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
        if (CES.h == 0) {
            // goto LABEL_206;
        }
        v158 = CES.h.putIfAbsent(v9);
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

    // native EA: 0x46ef3717c010  ((IJIIJ)I)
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

    // native EA: 0x46ef3717c0e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = CES.b(v73);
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

    // native EA: 0x46ef3717cce0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (CES.class == 0) {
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
        if (((int)(NativeSupport.raw(91985, v100))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(&0x450043002F0061);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 91985, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(91986, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 91986, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(91988, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 91988, v86);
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

    // native EA: 0x46ef3717df50  ((JJ)I)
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
        if (CES.class == 0) {
            // goto LABEL_138;
        }
        if (CES.m == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CES.m == 0) {
            // goto LABEL_135;
        }
        if (v6 >= CES.m.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (CES.m[0] != 0) {
            // goto LABEL_7;
        }
        if (CES.class == 0) {
            // goto LABEL_138;
        }
        if (CES.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CES.j == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= CES.j.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((CES.j[0] != 0) && ((CES.j[0] instanceof String) != 0)) {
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
                    v62 = ((-27) + ((v5 >> 35) & 0x7F)) + ((((-27) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = CES.j[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (CES.j[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = CES.j[0].toCharArray();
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
                        if (CES.class == 0) {
                            break;
                        }
                        if (CES.m == 0) {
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
                        if (CES.m == 0) {
                            // goto LABEL_135;
                        }
                        CES.m[(int)v6] = v50;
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

    // native EA: 0x46ef3717ee10  (()V)
    // lift confidence: low
    private static void a() {
        // assembly fallback; JNI calls observed: ExceptionCheck x196, GetStaticObjectField x11, NewGlobalRef x90, NewString x90, SetObjectArrayElement x95, ThrowNew x6
        return;
    }

    // native EA: 0x46ef37188380  ((JJ)Ljava/lang/Class;)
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

        v53 = CES.a(arg0);
        v54 = v53;
        if (CES.j == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= CES.j.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((CES.j[0] == 0) || (v15 = CES.j[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((CES.j[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (CES.class == 0) {
            // goto LABEL_41;
        }
        if (CES.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (CES.m == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, CES.class, CES.m);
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
        if (CES.class == 0) {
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
        if (CES.class == 0) {
            // goto LABEL_41;
        }
        if (CES.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, CES.class, CES.j);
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

    // native EA: 0x46ef37188b60  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef37188fe0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (CES.class == 0) {
            // goto LABEL_4;
        }
        if (CES.a == 0) {
            // goto LABEL_4;
        }
        v30 = CES.a(arg0);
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
                if (CES.class == 0) {
                    // goto LABEL_4;
                }
                if (CES.b == 0) {
                    // goto LABEL_4;
                }
                v30 = CES.b(v30);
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

    // native EA: 0x46ef371893c0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (CES.class == 0) {
            // goto LABEL_4;
        }
        if (CES.a == 0) {
            // goto LABEL_4;
        }
        v150 = CES.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CES.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (CES.j == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= CES.j.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (CES.j[0] != 0) {
            v16 = CES.j[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (CES.m == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (CES.m == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < CES.m.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (CES.m[0] != 0) {
                        v150 = CES.m[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (CES.m[0] != 0) {
                            v150 = CES.m[0].substring(v151);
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
                            if (CES.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CES.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = CES.b(v150);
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
                            if (CES.m[0] != 0) {
                                v150 = CES.m[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (CES.m[0] != 0) {
                                    v150 = CES.m[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (CES.m[0] != 0) {
                                        v150 = CES.m[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = CES.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (CES.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = CES.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (CES.j == 0) {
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
                                                if (CES.j == 0) {
                                                    // goto LABEL_182;
                                                }
                                                CES.j[(int)v151] = v124;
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
                                                        if (CES.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (CES.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = CES.b(v150);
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
                                            if (CES.m[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CES.m[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(92001, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 92001, v94);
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
                                                if (((int)(NativeSupport.raw(92004, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 92004, v148);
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
                                            if (CES.m[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CES.m[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = CES.m[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (CES.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (CES.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = CES.b(&0x656C2E2B45534);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = CES.m[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (CES.class == 0) {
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
        v108 = CES.j[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (CES.j[0] == 0) {
            // goto LABEL_182;
        }
        v150 = CES.j[0].getKey();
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

    // native EA: 0x46ef3718b3a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3718bb20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (CES.class == 0) {
            // goto LABEL_4;
        }
        if (CES.a == 0) {
            // goto LABEL_4;
        }
        v37 = CES.a(arg0);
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
                if (CES.class == 0) {
                    // goto LABEL_4;
                }
                if (CES.b == 0) {
                    // goto LABEL_4;
                }
                v37 = CES.b(v37);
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

    // native EA: 0x46ef3718bf80  ((JJ)Ljava/lang/reflect/Method;)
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

        if (CES.class == 0) {
            // goto LABEL_4;
        }
        if (CES.a == 0) {
            // goto LABEL_4;
        }
        v315 = CES.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CES.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (CES.j == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= CES.j.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((CES.j[0] == 0) || (v16 = CES.j[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = CES.j[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (CES.j[0] != 0) {
                v315 = CES.j[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.m == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.m == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.m.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.m[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.m[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.m[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.m[0].substring(v316);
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
        if (CES.class == 0) {
            // goto LABEL_4;
        }
        if (CES.b == 0) {
            // goto LABEL_4;
        }
        v315 = CES.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.m[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.m[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.m[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.m[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.m[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.m[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.m[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.m[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.m[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.m[0].substring(v316);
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
                if (CES.class == 0) {
                    // goto LABEL_4;
                }
                if (CES.b == 0) {
                    // goto LABEL_4;
                }
                v315 = CES.b(v315);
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
        if (CES.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (CES.a == 0) {
                // goto LABEL_4;
            }
            v315 = CES.a(&AbstractMap.SimpleImmutableEntry.m[0]);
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
            if (AbstractMap.SimpleImmutableEntry.m[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.m[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(92018, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 92018, v105);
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
            if (AbstractMap.SimpleImmutableEntry.m[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.m[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = CES.b(&0x656C2E2B45534);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.m[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.m[0].getInterfaces();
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
                            if (CES.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CES.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = CES.b(v315);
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
                        if (CES.j == 0) {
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
                        if (CES.j == 0) {
                            // goto LABEL_289;
                        }
                        CES.j[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(92021, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 92021, v172);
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
                        if (((int)(NativeSupport.raw(92026, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 92026, v197);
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
                        if (CES.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CES.j[0].getName();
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
                        if (CES.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CES.j[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.m[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.m[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.m[0][0];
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
                                if (((int)(NativeSupport.raw(92032, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 92032, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.m[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.m[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.m[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.m[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.m[0].toString();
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
                        if (CES.class == 0) {
                            // goto LABEL_4;
                        }
                        if (CES.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = CES.b(&0x656C2E2B45534);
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
            if (CES.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.j == 0) {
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
        if (Class.j == 0) {
            // goto LABEL_289;
        }
        Class.j[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3718f4a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 185) {
            if ((((int)v138) != 106) && (((int)v138) != 111)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 192) || (((int)v138) == 186)) {
            // label LABEL_11:
            if (CES.class == 0) {
                // goto LABEL_22;
            }
            if (CES.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (CES.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, CES.class, CES.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (CES.j == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, CES.class, CES.j);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (CES.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, CES.class, CES.a, arg4);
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
                        case 186:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 111:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 106:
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
        if (CES.class == 0) {
            // goto LABEL_22;
        }
        if (CES.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, CES.class, CES.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (CES.j == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, CES.class, CES.j);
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
        if (CES.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, CES.class, CES.a, arg4);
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
                                if (v138 == 72) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 254) {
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
        if (((int)(NativeSupport.raw(92039, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 92039, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(92041, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 92041, v110);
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
        if (((int)(NativeSupport.raw(92043, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 92043, v113);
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

    // native EA: 0x46ef371912c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = CES.a(arg0);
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

    // native EA: 0x46ef37191940  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_61:
            return null;
        }
        super.<init>(arg2);
        if (CES.class == 0) {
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
        if (CES.class == 0) {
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
        if (((int)(NativeSupport.raw(92042, v93))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x450043002F0061);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 92042, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(92044, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 92044, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(92046, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 92046, v79);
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
            super.<init>(v86, CES.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef37192b00  (()V)
    // lift confidence: low
    private static void _09604e751775a420bb59db599b9f58cb() {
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
            int v58;
            long v65;
            long v72;
            long v74;
            long v75;
            long v77;
            int v82;
            int v85;
            int v90;
            long v91;
            int v95;
            long v102;
            long v103;
            long v105;
            long v114;
            int v116;
            long v119;
            int v120;
            int v127;
            long v128;
            long v130;
            int v132;
            long v133;
            int v138;
            long v145;
            long v152;
            long v157;
            long v158;
            long v160;
            long v165;
            long v166;
            long v168;
            long v172;
            long v176;
            int v177;
            long v185;
            int v188;
            int v189;
            long v199;
            long v204;
            long v206;
            long v207;
            long v209;
            long v223;
            long v224;
            long v226;
            long v230;
            long v232;
            long v234;
            long v236;
            long v238;
            long v240;
            long v242;
            long v244;
            long v246;
            int v262;
            int v264;
            long v266;
            int v267;
            long v269;
            int v270;
            long v272;
            int v273;
            long v275;
            int v276;
            int v278;
            int v282;
            long v283;
            int v284;
            long v285;
            int v286;
            long v287;
            int v288;
            long v289;
            int v290;
            long v291;
            int v292;
            long v293;
            int v294;
            long v295;
            int v296;
            long v297;
            int v298;
            long v310;
            long v317;
            long v319;
            long v321;
            long v322;
            long v324;
            long v327;
            long v329;
            long v331;
            long v333;
            long v335;
            long v337;
            long v339;
            long v341;
            int v348;
            int v352;
            long v361;
            long v368;
            long v369;
            long v370;
            long v371;
            long v374;
            long v375;
            long v376;
            long v378;
            long v379;
            long v380;
            long v381;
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
            int v472;
            int v475;
            Object[] v476 = new Object[2];
            Object[] v478 = new Object[2];
            Object[] v480 = new Object[2];
            Object[] v482 = new Object[4];
            Object[] v484 = new Object[4];
            Object[] v485 = new Object[6];
            Object[] v486 = new Object[12];
            Object[] v488 = new Object[16];
            Object[] v491 = new Object[25];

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
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v368 == 0) {
            // goto LABEL_374;
        }
        v368 = v368.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.XI == 0) {
            // goto LABEL_4;
        }
        v368 = odd.XI(v368);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CES.class == 0) {
            // goto LABEL_4;
        }
        if (CES.a == 0) {
            // goto LABEL_4;
        }
        CES.a = v368;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v368 = 90;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v368 = new Object[(int)v368];
        if (v368 == 0) {
            // goto LABEL_4;
        }
        if (CES.j == 0) {
            // goto LABEL_4;
        }
        CES.j = v368;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v368 = 90;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v368 = new String[(int)v368];
        if (v368 == 0) {
            // goto LABEL_4;
        }
        if (CES.m == 0) {
            // goto LABEL_4;
        }
        CES.m = v368;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CES.a == 0) {
            // goto LABEL_4;
        }
        CES.a();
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
        v370.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_374;
        }
        super.<init>(v370);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CES.class == 0) {
            // goto LABEL_4;
        }
        if (CES.e == 0) {
            // goto LABEL_4;
        }
        CES.e = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CES.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = CES.a ^ 0x2C91A8FD68C5;
        if (((int)(NativeSupport.raw(92061, v406))) != 0) {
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
            v406 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v406);
            v31 = sub_46EF4360ED20(env, 92061, v51);
        }
        v368 = Cipher.getInstance(v31);
        v369 = (int)(((int)(v368 >>> 32)) >>> 32);
        v369 = 2;
        if (((int)(NativeSupport.raw(92063, v405))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v405 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v405);
            v36 = sub_46EF4360ED20(env, 92063, v54);
        }
        v370.m256i_i64[0] = v36;
        v370.m256i_i64[0] = SecretKeyFactory.getInstance(v370);
        v370.m256i_i32[2] = 8;
        v40 = new byte[8];
        v370.m256i_i64[1] = v40;
        if (v40 != 0) {
            v370.m256i_i64[2] = v40;
            v370.m256i_i32[6] = 0;
            v42 = HIBYTE(CES.a);
            v371 = (int)(((int)(v42 >>> 32)) >>> 32);
            v380 = (byte)v42;
            v371 = (byte)v42;
            if ((v370.m256i_i32[6] >= v40.length) || (v370.m256i_i32[6] < 0)) {
                // goto LABEL_362;
            }
            NativeSupport.setByteArrayRegion(v40, v370.m256i_u32[6], 1, v371);
            do {
                v370.m256i_i64[2] = v370.m256i_i64[1];
                v370.m256i_i32[6] = 1;
                v371 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v370.m256i_i64[1] == 0) {
                    // goto LABEL_374;
                }
                v58 = v370.m256i_i64[1].length;
                if ((v370.m256i_i32[6] >= v58) || (v370.m256i_i32[6] < 0)) {
                    // goto LABEL_362;
                }
                NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v371);
                if (0 >= 0xFF) {
                    v475 = *v370.m256i_i8;
                    *v370.m256i_i8 = v475;
                } else {
                    v56 = 0 + 1;
                }
                v370.m256i_i32[4] = ++v46;
                v370.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v370.m256i_i64[2] = new DESKeySpec();
            if (v370.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v370.m256i_u64[2]) = *(v370.m256i_u64[1]);
            v370.m256i_i64[1] = v370.m256i_i64[3];
            v370.m256i_i64[2] = v370.m256i_i64[3];
            v370.m256i_i64[3] = v370.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v370.m256i_i64[2] == 0) {
                // goto LABEL_374;
            }
            super.<init>(v370.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v370.m256i_i64[0] == 0) {
                // goto LABEL_374;
            }
            v370.m256i_i64[0] = v370.m256i_i64[0].generateSecret(v370.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v65 = new IvParameterSpec();
            v370.m256i_i64[1] = v65;
            if (v65 == 0) {
                // goto LABEL_4;
            }
            v370.m256i_i64[2] = v65;
            v370.m256i_i32[6] = 8;
            v370.m256i_i64[3] = new byte[8];
            if (v370.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v370.m256i_i64[2] == 0) {
                // goto LABEL_374;
            }
            super.<init>(v370.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v368 == 0) {
                // goto LABEL_374;
            }
            v368.init(v369);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v368 = 6;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v72 = new String[(int)v368];
            if (v72 == 0) {
                // goto LABEL_4;
            }
            v368 = 0;
            if (((int)(NativeSupport.raw(92066, v404))) != 0) {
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
                v75 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v404 = v75.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v77 = NewGlobalRef(v404);
                v74 = sub_46EF4360ED20(env, 92066, v77);
            }
            v368 = sub_46EF4360F510(env, v74);
            // label LABEL_95:
            v374 = v56;
            v90 = (-1) + 1;
            v369 = (-1) + 1;
            v91 = (int)(((int)(v369 >>> 32)) >>> 32);
            v370.m256i_i32[2] = 16;
            v91 = (16 + (-1)) + 1;
            v370.m256i_i64[0] = v91;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.substring == 0) {
                // goto LABEL_4;
            }
            if (v74 == 0) {
                // goto LABEL_374;
            }
            v368 = v74.substring(v369);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            while (1) {
                v376 = v374;
                v395 = 0;
                v378 = v368;
                v369 = -1;
                if (((int)(NativeSupport.raw(92070, v402))) != 0) {
                } else {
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
                    v402 = v103.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v105 = NewGlobalRef(v402);
                    v102 = sub_46EF4360ED20(env, 92070, v105);
                }
                v370.m256i_i64[0] = v102;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.getBytes == 0) {
                    // goto LABEL_4;
                }
                if (v368 == 0) {
                    // goto LABEL_374;
                }
                v369 = v368.getBytes(v370);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v370.m256i_i64[0] = v369;
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (self.doFinal == 0) {
                    // goto LABEL_4;
                }
                if (v368 == 0) {
                    // goto LABEL_374;
                }
                v369 = v368.doFinal(v370);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (CES.class == 0) {
                    // goto LABEL_4;
                }
                if (CES.a == 0) {
                    // goto LABEL_4;
                }
                v369 = CES.a(v369);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                if (v369 == 0) {
                    // goto LABEL_374;
                }
                v369 = v369.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v376) >= 0xFF) {
                    v114 = v369;
                } else {
                    v116 = v376 + 1;
                }
                v379 = v116;
                v370.m256i_i32[0] = v395;
                v370.m256i_i64[0] = v369;
                if (((int)v114) == 0) {
                    break;
                }
                if (v72 == 0) {
                    // goto LABEL_374;
                }
                v72[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v368 = v90 + 16;
                v369 = __PAIR64__((int)(v368 >>> 32), v378);
                if ((v90 + 16) < ((int)v378)) {
                    v369 = v90 + 16;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.charAt == 0) {
                        // goto LABEL_4;
                    }
                    if (v74 == 0) {
                        // goto LABEL_374;
                    }
                    v368 = v74.charAt(v369);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v138 = v395 + 1;
                    v82 = v379 + 1;
                    v85 = v395 + 1;
                    if (((int)v379) == 255) {
                    }
                    // goto LABEL_95;
                }
                if (((int)(NativeSupport.raw(92068, v403))) != 0) {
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
                    v128 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    v403 = v128.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v130 = NewGlobalRef(v403);
                    v119 = sub_46EF4360ED20(env, 92068, v130);
                }
                v368 = sub_46EF4360F510(env, v119);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // label LABEL_146:
                v374 = v379;
                v132 = (-1) + 1;
                v369 = v132;
                v133 = (int)(((int)(v369 >>> 32)) >>> 32);
                v370.m256i_i32[2] = 32;
                v133 = 32 + v132;
                v370.m256i_i64[0] = v133;
                if (v119 == 0) {
                    // goto LABEL_374;
                }
                v368 = v119.substring(v369);
                v95 = v395 + 1;
                continue;
                // goto LABEL_4;
            }
            if (v374 == 0) {
                // goto LABEL_374;
            }
            v374[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v368 = v90 + 16;
            v120 = v90 + 16;
            v369 = __PAIR64__((int)(v368 >>> 32), v378);
            if ((v90 + 16) < ((int)v378)) {
                v369 = v120;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.charAt == 0) {
                    // goto LABEL_4;
                }
                if (v368 == 0) {
                    // goto LABEL_374;
                }
                v368 = v368.charAt(v369);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v379) == 255) {
                } else {
                    v127 = v379 + 1;
                }
                // goto LABEL_146;
            }
            CES.b = v374;
            v145 = new ConcurrentHashMap();
            if (v145 != 0) {
                if (v145 == 0) {
                    // goto LABEL_374;
                }
                super.<init>();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (CES.class == 0) {
                    // goto LABEL_4;
                }
                if (CES.c == 0) {
                    // goto LABEL_4;
                }
                CES.c = v145;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (HashMap.class == 0) {
                    // goto LABEL_4;
                }
                v152 = new HashMap();
                if (v152 == 0) {
                    // goto LABEL_4;
                }
                v370.m256i_i32[0] = 13;
                if (self. >= init>) {
                    // goto LABEL_4;
                }
                if (v152 == 0) {
                    // goto LABEL_374;
                }
                super.<init>(v370);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (CES.class == 0) {
                    // goto LABEL_4;
                }
                if (CES.i == 0) {
                    // goto LABEL_4;
                }
                CES.i = v152;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)(NativeSupport.raw(92072, v401))) == 0) {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v158 = NativeSupport.newString(stack);
                    v401 = v158.intern();
                    v160 = NewGlobalRef(v401);
                    v157 = sub_46EF4360ED20(env, 92072, v160);
                    // goto LABEL_182;
                    // goto LABEL_4;
                }
                // label LABEL_182:
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (Cipher.getInstance == 0) {
                    // goto LABEL_4;
                }
                v368 = Cipher.getInstance(v157);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v369 = (int)(((int)(v368 >>> 32)) >>> 32);
                v369 = 2;
                if (((int)(NativeSupport.raw(92073, v400))) == 0) {
                    __rdtsc();
                    v166 = NativeSupport.newString(&4522052);
                    v400 = v166.intern();
                    v168 = NewGlobalRef(v400);
                    v165 = sub_46EF4360ED20(env, 92073, v168);
                    // goto LABEL_191;
                    // goto LABEL_4;
                }
                // label LABEL_191:
                v370.m256i_i64[0] = v165;
                if (SecretKeyFactory.class == 0) {
                    // goto LABEL_4;
                }
                if (SecretKeyFactory.getInstance == 0) {
                    // goto LABEL_4;
                }
                v370.m256i_i64[0] = SecretKeyFactory.getInstance(v370);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v370.m256i_i32[2] = 8;
                v172 = new byte[8];
                v370.m256i_i64[1] = v172;
                if (v172 == 0) {
                    // goto LABEL_4;
                }
                v370.m256i_i64[2] = v172;
                v370.m256i_i32[6] = 0;
                v371 = __PAIR64__((int)(v42 >>> 32), v380);
                if ((v370.m256i_i32[6] < v172.length) && (v370.m256i_i32[6] >= 0)) {
                    NativeSupport.setByteArrayRegion(v172, v370.m256i_u32[6], 1, v371);
                    do {
                        v370.m256i_i64[2] = v370.m256i_i64[1];
                        v375 = 1;
                        v370.m256i_i32[6] = 1;
                        v185 = ((long)(v30 << 8)) >> 56;
                        v371 = (int)(((int)(v185 >>> 32)) >>> 32);
                        v371 = (byte)v185;
                        if (v370.m256i_i64[1] == 0) {
                            // goto LABEL_374;
                        }
                        v188 = v370.m256i_i64[1].length;
                        if ((v370.m256i_i32[6] >= v188) || (v370.m256i_i32[6] < 0)) {
                            // goto LABEL_362;
                        }
                        NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v371);
                        if (v379 >= 0xFF) {
                            v472 = *v370.m256i_i8;
                            *v370.m256i_i8 = v472;
                        } else {
                            v189 = v379 + 1;
                        }
                        v177 = v375 + 1;
                        v370.m256i_i32[4] = v375 + 1;
                        v370.m256i_i32[6] = 8;
                        v176 = 8 + 8;
                        v375 = v189;
                    } while (v176 != 64);
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v370.m256i_i64[2] = new DESKeySpec();
                    if (v370.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v370.m256i_u64[2]) = *(v370.m256i_u64[1]);
                    v370.m256i_i64[1] = v370.m256i_i64[3];
                    v370.m256i_i64[2] = v370.m256i_i64[3];
                    v370.m256i_i64[3] = v370.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v370.m256i_i64[2] != 0) {
                        super.<init>(v370.m256i_u64[3]);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (SecretKeyFactory.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.generateSecret == 0) {
                            // goto LABEL_4;
                        }
                        if (v370.m256i_i64[0] != 0) {
                            v370.m256i_i64[0] = v370.m256i_i64[0].generateSecret(v370.m256i_u64[1]);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (IvParameterSpec.class == 0) {
                                // goto LABEL_4;
                            }
                            v199 = new IvParameterSpec();
                            v370.m256i_i64[1] = v199;
                            if (v199 == 0) {
                                // goto LABEL_4;
                            }
                            v370.m256i_i64[2] = v199;
                            v370.m256i_i32[6] = 8;
                            v370.m256i_i64[3] = new byte[8];
                            if (v370.m256i_i64[3] == 0) {
                                // goto LABEL_4;
                            }
                            if (IvParameterSpec.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self. >= init>) {
                                // goto LABEL_4;
                            }
                            if (v370.m256i_i64[2] != 0) {
                                super.<init>(v370.m256i_u64[3]);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Cipher.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.init == 0) {
                                    // goto LABEL_4;
                                }
                                if (v368 != 0) {
                                    v368.init(v369);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v368 = 10;
                                    v204 = new long[10];
                                    if (v204 == 0) {
                                        // goto LABEL_4;
                                    }
                                    v368 = 0;
                                    if (((int)(NativeSupport.raw(92074, v399))) != 0) {
                                        // goto LABEL_232;
                                    }
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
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
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v399 = v207.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v209 = NewGlobalRef(v399);
                                    v206 = sub_46EF4360ED20(env, 92074, v209);
                                    // label LABEL_232:
                                    v368 = sub_46EF4360F510(env, v206);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v369 = 0;
                                    v370.m256i_i32[0] = 8;
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    // label LABEL_235:
                                    v381 = v368;
                                    v375 = 8;
                                    if (self.substring == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (v206 != 0) {
                                        v368 = v206.substring(v369);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)(NativeSupport.raw(92077, v398))) != 0) {
                                            // goto LABEL_243;
                                        }
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v224 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v398 = v224.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v226 = NewGlobalRef(v398);
                                        v223 = sub_46EF4360ED20(env, 92077, v226);
                                        // label LABEL_243:
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v368 != 0) {
                                            v368 = v368.getBytes(v223);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v369 = 0;
                                            v370.m256i_i64[0] = v368;
                                            v370.m256i_i32[2] = 0;
                                            if (v368 != 0) {
                                                if ((v370.m256i_i32[2] < v368.length) && (v370.m256i_i32[2] >= 0)) {
                                                    v230 = GetPrimitiveArrayCritical(v368, 0);
                                                    v370.m256i_i32[0] = *(v230 + v370.m256i_i32[2]);
                                                    ReleasePrimitiveArrayCritical(v368, v230, 2);
                                                    v370.m256i_i64[0] = ((long)v370.m256i_u32[0]) << 56;
                                                    v370.m256i_i64[1] = v368;
                                                    v370.m256i_i32[4] = 1;
                                                    if ((v370.m256i_i32[4] < v368.length) && (v370.m256i_i32[4] >= 0)) {
                                                        v232 = GetPrimitiveArrayCritical(v368, 0);
                                                        v370.m256i_i32[2] = *(v232 + v370.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v368, v232, 2);
                                                        v370.m256i_i64[2] = 2;
                                                        v370.m256i_i64[0] = ((long)v370.m256i_u8[8]) << 48;
                                                        v370.m256i_i64[1] = v368;
                                                        if ((v370.m256i_i32[4] < v368.length) && (v370.m256i_i32[4] >= 0)) {
                                                            v234 = GetPrimitiveArrayCritical(v368, 0);
                                                            v370.m256i_i32[2] = *(v234 + v370.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v368, v234, 2);
                                                            v370.m256i_i64[2] = 3;
                                                            v370.m256i_i64[0] = ((long)v370.m256i_u8[8]) << 40;
                                                            v370.m256i_i64[1] = v368;
                                                            if ((v370.m256i_i32[4] < v368.length) && (v370.m256i_i32[4] >= 0)) {
                                                                v236 = GetPrimitiveArrayCritical(v368, 0);
                                                                v370.m256i_i32[2] = *(v236 + v370.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v368, v236, 2);
                                                                v370.m256i_i64[2] = 4;
                                                                v370.m256i_i64[0] = ((long)v370.m256i_u8[8]) << 32;
                                                                v370.m256i_i64[1] = v368;
                                                                if ((v370.m256i_i32[4] < v368.length) && (v370.m256i_i32[4] >= 0)) {
                                                                    v238 = GetPrimitiveArrayCritical(v368, 0);
                                                                    v370.m256i_i32[2] = *(v238 + v370.m256i_i32[4]);
                                                                    ReleasePrimitiveArrayCritical(v368, v238, 2);
                                                                    v370.m256i_i64[2] = 5;
                                                                    v370.m256i_i64[0] = (int)(v370.m256i_i32[2] << 24);
                                                                    v370.m256i_i64[1] = v368;
                                                                    if ((v370.m256i_i32[4] < v368.length) && (v370.m256i_i32[4] >= 0)) {
                                                                        v240 = GetPrimitiveArrayCritical(v368, 0);
                                                                        v370.m256i_i32[2] = *(v240 + v370.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v368, v240, 2);
                                                                        v370.m256i_i64[2] = 6;
                                                                        v370.m256i_i64[0] = v370.m256i_u8[8] << 16;
                                                                        v370.m256i_i64[1] = v368;
                                                                        if ((v370.m256i_i32[4] < v368.length) && (v370.m256i_i32[4] >= 0)) {
                                                                            v242 = GetPrimitiveArrayCritical(v368, 0);
                                                                            v370.m256i_i32[2] = *(v242 + v370.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v368, v242, 2);
                                                                            v370.m256i_i64[2] = 7;
                                                                            v370.m256i_i64[0] = (int)(v370.m256i_i16[4] << 8);
                                                                            v370.m256i_i64[1] = v368;
                                                                            if ((v370.m256i_i32[4] < v368.length) && (v370.m256i_i32[4] >= 0)) {
                                                                                v244 = GetPrimitiveArrayCritical(v368, 0);
                                                                                v370.m256i_i32[2] = *(v244 + v370.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v368, v244, 2);
                                                                                v370.m256i_i64[0] = v370.m256i_u8[8];
                                                                                v370.m256i_i64[1] = 0xFFFFFFFF;
                                                                                *(v370.m256i_u64[1]) = *v370.m256i_i8;
                                                                                v370.m256i_i64[0] = v370.m256i_i64[2];
                                                                                v370.m256i_i32[2] = 8;
                                                                                v246 = new byte[8];
                                                                                v370.m256i_i64[1] = v246;
                                                                                if (v246 != 0) {
                                                                                    v394 = 0 + 1;
                                                                                    while (1) {
                                                                                        v380 = v375;
                                                                                        v381 = v381;
                                                                                        v370.m256i_i64[2] = v246;
                                                                                        v370.m256i_i32[6] = 0;
                                                                                        v371 = (int)(SHIBYTE(v370.m256i_i64[1]));
                                                                                        if (v370.m256i_i32[6] >= v246.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v246, v370.m256i_u32[6], 1, v371, String.class);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v370.m256i_i32[6] = 1;
                                                                                        v371 = (int)(SBYTE6(v370.m256i_i64[1]));
                                                                                        v262 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v262) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v371);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v370.m256i_i32[6] = 2;
                                                                                        v371 = (int)(SBYTE5(v370.m256i_i64[1]));
                                                                                        v264 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v264) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v371);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v370.m256i_i32[6] = 3;
                                                                                        v266 = (int)(v370.m256i_i64[1] >>> 32);
                                                                                        v266 = SBYTE4(v370.m256i_i64[1]);
                                                                                        v267 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v267) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v266);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v370.m256i_i32[6] = 4;
                                                                                        v269 = v370.m256i_i64[1] >> 24;
                                                                                        v269 = SBYTE3(v370.m256i_i64[1]);
                                                                                        v270 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v270) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v269);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v370.m256i_i32[6] = 5;
                                                                                        v272 = v370.m256i_i64[1] >> 16;
                                                                                        v272 = SBYTE2(v370.m256i_i64[1]);
                                                                                        v273 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v273) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v272);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v370.m256i_i32[6] = 6;
                                                                                        v275 = v370.m256i_i64[1] >> 8;
                                                                                        v275 = SBYTE1(v370.m256i_i64[1]);
                                                                                        v276 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v276) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v275);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v370.m256i_i32[6] = 7;
                                                                                        v371 = (int)(((int)(v370.m256i_i64[1] >>> 32)) >>> 32);
                                                                                        v371 = (byte)v370.m256i_i64[1];
                                                                                        v278 = v370.m256i_i64[1].length;
                                                                                        if ((v370.m256i_i32[6] >= v278) || (v370.m256i_i32[6] < 0)) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v371);
                                                                                        v370.m256i_i64[1] = v368;
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        if (Cipher.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (self.doFinal == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v370.m256i_i64[1] == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        v370.m256i_i64[1] = v370.m256i_i64[1].doFinal(v370.m256i_u64[2]);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v370.m256i_i32[4] = 0;
                                                                                        if (v370.m256i_i64[1] == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        v282 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[4] >= v282) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v283 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                                        v370.m256i_i32[2] = *(v283 + v370.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v283, 2);
                                                                                        v370.m256i_i64[1] = ((long)v370.m256i_u32[2]) << 56;
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v370.m256i_i32[6] = 1;
                                                                                        v284 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v284) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v285 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                                        v370.m256i_i32[4] = *(v285 + v370.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v285, 2);
                                                                                        v370.m256i_i64[3] = 2;
                                                                                        v370.m256i_i64[1] = ((long)v370.m256i_u8[16]) << 48;
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v286 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v286) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v287 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                                        v370.m256i_i32[4] = *(v287 + v370.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v287, 2);
                                                                                        v370.m256i_i64[3] = 3;
                                                                                        v370.m256i_i64[1] = ((long)v370.m256i_u8[16]) << 40;
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v288 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v288) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v289 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                                        v370.m256i_i32[4] = *(v289 + v370.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v289, 2);
                                                                                        v370.m256i_i64[3] = 4;
                                                                                        v370.m256i_i64[1] = ((long)v370.m256i_u8[16]) << 32;
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v290 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v290) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v291 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                                        v370.m256i_i32[4] = *(v291 + v370.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v291, 2);
                                                                                        v370.m256i_i64[3] = 5;
                                                                                        v370.m256i_i64[1] = (int)(v370.m256i_i32[4] << 24);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v292 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v292) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v293 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                                        v370.m256i_i32[4] = *(v293 + v370.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v293, 2);
                                                                                        v370.m256i_i64[3] = 6;
                                                                                        v370.m256i_i64[1] = v370.m256i_u8[16] << 16;
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v294 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v294) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v295 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                                        v370.m256i_i32[4] = *(v295 + v370.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v295, 2);
                                                                                        v370.m256i_i64[3] = 7;
                                                                                        v370.m256i_i64[1] = (int)(v370.m256i_i16[8] << 8);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v296 = v370.m256i_i64[1].length;
                                                                                        if ((v370.m256i_i32[6] >= v296) || (v370.m256i_i32[6] < 0)) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v297 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                                        v370.m256i_i32[4] = *(v297 + v370.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v297, 2);
                                                                                        v370.m256i_i64[3] = 255;
                                                                                        v370.m256i_i64[1] = v370.m256i_u8[16];
                                                                                        *(v370.m256i_u64[1]) = *v370.m256i_i8;
                                                                                        v370.m256i_i64[0] = v370.m256i_i64[2];
                                                                                        if (v375 >= 0xFF) {
                                                                                        } else {
                                                                                            v298 = v375 + 1;
                                                                                        }
                                                                                        if (v370.m256i_i32[2] != 0) {
                                                                                            if (v204 == 0) {
                                                                                                // goto LABEL_374;
                                                                                            }
                                                                                            if ((((int)v369) >= v204.length) || (((int)v369) < 0)) {
                                                                                                // goto LABEL_362;
                                                                                            }
                                                                                            SetLongArrayRegion(v204, (int)v369, 1, v370.m256i_i64[0], Cipher.class);
                                                                                            v368 = v380;
                                                                                            v369 = v381;
                                                                                            if (((int)v380) < ((int)v381)) {
                                                                                                if (v298 == 255) {
                                                                                                } else {
                                                                                                    v348 = v298 + 1;
                                                                                                }
                                                                                                v369 = v380;
                                                                                                v352 = v380 + 8;
                                                                                                v370.m256i_i32[0] = v380 + 8;
                                                                                                // goto LABEL_235;
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (((int)(NativeSupport.raw(92080, v397))) != 0) {
                                                                                            } else {
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                v317 = NativeSupport.newString(stack);
                                                                                                if (String.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (self.intern == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v397 = v317.intern();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v319 = NewGlobalRef(v397);
                                                                                                v310 = sub_46EF4360ED20(env, 92080, v319);
                                                                                            }
                                                                                            v368 = sub_46EF4360F510(env, v310);
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                        } else {
                                                                                            if (v368 == 0) {
                                                                                                // goto LABEL_374;
                                                                                            }
                                                                                            if ((((int)v310) >= v368.length) || (((int)v310) < 0)) {
                                                                                                // goto LABEL_362;
                                                                                            }
                                                                                            SetLongArrayRegion(v204, (int)v310, 1, v370.m256i_i64[0], String.class);
                                                                                            v368 = v380;
                                                                                            v369 = v381;
                                                                                            if (((int)v380) >= ((int)v381)) {
                                                                                                CES.f = v204;
                                                                                                v361 = new ConcurrentHashMap();
                                                                                                if (v361 != 0) {
                                                                                                    if (v361 == 0) {
                                                                                                        // goto LABEL_374;
                                                                                                    }
                                                                                                    super.<init>();
                                                                                                    CES.h = v361;
                                                                                                }
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (v298 == 255) {
                                                                                                // goto LABEL_326;
                                                                                            }
                                                                                            ++v298;
                                                                                        }
                                                                                        // label LABEL_326:
                                                                                        v376 = 0;
                                                                                        v381 = v381;
                                                                                        v369 = v380;
                                                                                        v378 = v380 + 8;
                                                                                        v370.m256i_i32[0] = v380 + 8;
                                                                                        if (String.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (self.substring == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v206 == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        v368 = v206.substring(v369);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (((int)(NativeSupport.raw(92082, v396))) != 0) {
                                                                                        } else {
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            v322 = NativeSupport.newString(stack);
                                                                                            if (self.intern == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v396 = v322.intern();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v324 = NewGlobalRef(v396);
                                                                                            v321 = sub_46EF4360ED20(env, 92082, v324);
                                                                                        }
                                                                                        if (self.getBytes == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v368 == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        v368 = v368.getBytes(v321);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v369 = v394;
                                                                                        v370.m256i_i64[0] = v368;
                                                                                        v370.m256i_i32[2] = 0;
                                                                                        if (v368 == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        if (v370.m256i_i32[2] >= v368.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[2] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v327 = GetPrimitiveArrayCritical(v368, 0);
                                                                                        v370.m256i_i32[0] = *(v327 + v370.m256i_i32[2]);
                                                                                        ReleasePrimitiveArrayCritical(v368, v327, 2);
                                                                                        v370.m256i_i64[0] = ((long)v370.m256i_u32[0]) << 56;
                                                                                        v370.m256i_i64[1] = v368;
                                                                                        v370.m256i_i32[4] = 1;
                                                                                        if (v370.m256i_i32[4] >= v368.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v329 = GetPrimitiveArrayCritical(v368, 0);
                                                                                        v370.m256i_i32[2] = *(v329 + v370.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v368, v329, 2);
                                                                                        v370.m256i_i64[2] = 2;
                                                                                        v370.m256i_i64[0] = ((long)v370.m256i_u8[8]) << 48;
                                                                                        v370.m256i_i64[1] = v368;
                                                                                        if (v370.m256i_i32[4] >= v368.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v331 = GetPrimitiveArrayCritical(v368, 0);
                                                                                        v370.m256i_i32[2] = *(v331 + v370.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v368, v331, 2);
                                                                                        v370.m256i_i64[2] = 3;
                                                                                        v370.m256i_i64[0] = ((long)v370.m256i_u8[8]) << 40;
                                                                                        v370.m256i_i64[1] = v368;
                                                                                        if (v370.m256i_i32[4] >= v368.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v333 = GetPrimitiveArrayCritical(v368, 0);
                                                                                        v370.m256i_i32[2] = *(v333 + v370.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v368, v333, 2);
                                                                                        v370.m256i_i64[2] = 4;
                                                                                        v370.m256i_i64[0] = ((long)v370.m256i_u8[8]) << 32;
                                                                                        v370.m256i_i64[1] = v368;
                                                                                        if (v370.m256i_i32[4] >= v368.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v335 = GetPrimitiveArrayCritical(v368, 0);
                                                                                        v370.m256i_i32[2] = *(v335 + v370.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v368, v335, 2);
                                                                                        v370.m256i_i64[2] = 5;
                                                                                        v370.m256i_i64[0] = (int)(v370.m256i_i32[2] << 24);
                                                                                        v370.m256i_i64[1] = v368;
                                                                                        if (v370.m256i_i32[4] >= v368.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v337 = GetPrimitiveArrayCritical(v368, 0);
                                                                                        v370.m256i_i32[2] = *(v337 + v370.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v368, v337, 2);
                                                                                        v370.m256i_i64[2] = 6;
                                                                                        v370.m256i_i64[0] = v370.m256i_u8[8] << 16;
                                                                                        v370.m256i_i64[1] = v368;
                                                                                        if (v370.m256i_i32[4] >= v368.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v339 = GetPrimitiveArrayCritical(v368, 0);
                                                                                        v370.m256i_i32[2] = *(v339 + v370.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v368, v339, 2);
                                                                                        v370.m256i_i64[2] = 7;
                                                                                        v370.m256i_i64[0] = (int)(v370.m256i_i16[4] << 8);
                                                                                        v370.m256i_i64[1] = v368;
                                                                                        if ((v370.m256i_i32[4] >= v368.length) || (v370.m256i_i32[4] < 0)) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v341 = GetPrimitiveArrayCritical(v368, 0);
                                                                                        v370.m256i_i32[2] = *(v341 + v370.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v368, v341, 2);
                                                                                        *v370.m256i_i8 = v370.m256i_u8[8] | ((int)v370.m256i_u64[0]);
                                                                                        *(v370.m256i_u64[1]) = *v370.m256i_i8;
                                                                                        v370.m256i_i64[0] = v370.m256i_i64[2];
                                                                                        v370.m256i_i32[2] = 8;
                                                                                        v370.m256i_i64[1] = new byte[8];
                                                                                        v394 = v394 + 1;
                                                                                        if (v370.m256i_i64[1] == 0) {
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
                                                // goto LABEL_362;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    // label LABEL_374:
                    // label LABEL_375:
                    // goto LABEL_4;
                }
                // label LABEL_362:
                // goto LABEL_375;
            }
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
