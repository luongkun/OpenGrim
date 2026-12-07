package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/SL
public class SL implements K8 {

    private String Q; // Ljava/lang/String;
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] e; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static Object[] h; // [Ljava/lang/Object;
    private static String[] i; // [Ljava/lang/String;

    public SL(String arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef400ecf30  ((La/C0E;)V)
    // lift confidence: medium
    public void f(C0E arg0) {
            long v11;
            long v15;
            long v19;
            long v23;
            long v29;
            long v31;
            long v38;
            long v43;
            long v53;
            long v55;
            long v61;
            long v65;
            long v67;
            long v68;
            long v69;
            long v70;

        v68 = 29785;
        v70 = SL.a ^ 0x1541226E645D;
        v69 = SL.a ^ 0x90DB16DA9EDE960;
        if (((int)(NativeSupport.raw(63940, v65))) == 0) {
            v29 = Object.lookup();
            return;
            v31 = new Class[3];
            v31[0] = MethodHandles.Lookup.class;
            v31[1] = String.class;
            v31[2] = MethodType.class;
            v38 = MethodType.methodType();
            v29.findStatic();
            return;
            v43 = new Class[2];
            v43[0] = Integer.TYPE;
            v43[1] = Long.TYPE;
            v53 = MethodType.methodType();
            v55 = new Object[3];
            v55[0] = v29;
            v55[1] = "n";
            v55[2] = v53;
            v65 = InternalUtil.invokeMethodHandle();
            v65 = InternalUtil.spreadOf();
            v61 = NewGlobalRef(v65);
            v65 = sub_46EF4360ED20(env, 63940, v61);
        }
        v11 = new Object[2];
        v15 = Integer.valueOf();
        v11[0] = v15;
        v19 = Long.valueOf();
        v11[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v67 = kd.q(arg0);
        self.Q = v67;
    }

    // native EA: 0x46ef400eda80  (()La/C0E;)
    // lift confidence: low
    public C0E Z() {
            long v8;
            long v11;
            long v17;
            long v18;
            long v22;
            long v26;
            long v30;
            long v34;
            long v35;
            long v38;
            long v40;
            long v45;
            long v46;
            long v50;
            long v51;
            long v55;
            long v57;
            long v64;
            long v69;
            long v78;
            long v80;
            long v86;
            long v88;
            long v90;
            long v96;
            long v100;
            long v103;
            long v107;
            long v111;
            long v113;
            long v115;
            long v121;
            long v125;
            long v128;
            long v129;
            long v131;
            long v132;

        v8 = SL.a ^ 0x12D76DB15885;
        v11 = new C0E();
        if (v11 == 0) {
            return null;
        }
        if (v11 == 0) {
            // label LABEL_54:
            return null;
        }
        super.<init>();
        if (self == 0) {
            v34 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_124;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_39;
            }
        }
        if (SL.class == 0) {
            // goto LABEL_39;
        }
        if (self.Q == 0) {
            // goto LABEL_39;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_39;
        }
        if (self.Q == 0) {
            return null;
        }
        v128 = 29785;
        v129 = SL.a ^ 0x90DB16DA9EDE960;
        if (((int)(NativeSupport.raw(63945, v131))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_39;
            }
            if (lookup == 0) {
                // goto LABEL_39;
            }
            v88 = Object.lookup();
            // goto LABEL_39;
            v17 = env;
            if (Class.class == 0) {
                // goto LABEL_117;
            }
            v90 = NativeSupport.raw(a1, 3, Class.class, 0);
            v17 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_117;
            }
            NativeSupport.raw(a1, v90, 0, MethodHandles.Lookup.class);
            v17 = env;
            if (String.class == 0) {
                // goto LABEL_117;
            }
            NativeSupport.raw(a1, v90, 1, String.class);
            v17 = env;
            if (MethodType.class == 0) {
                // goto LABEL_117;
            }
            NativeSupport.raw(a1, v90, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_39;
            }
            v96 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_39;
            }
            if (SL.class == 0) {
                // goto LABEL_39;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_39;
            }
            v100 = env;
            if (self.findStatic == 0) {
                v35 = NativeSupport.raw(a1);
                // goto LABEL_40;
            }
            v125 = NativeSupport.raw(a1, "a");
            v132 = v88.findStatic();
            // goto LABEL_39;
            v17 = env;
            if (Class.class == 0) {
                // goto LABEL_117;
            }
            v103 = NativeSupport.raw(a1, 2, Class.class, 0, v125, v96);
            if (Integer.class == 0) {
                // goto LABEL_39;
            }
            v34 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_124;
            }
            v107 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v103[0] = v107;
            if (Long.class == 0) {
                // goto LABEL_39;
            }
            v34 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_124;
            }
            v111 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v103[1] = v111;
            if (MethodType.class == 0) {
                // goto LABEL_39;
            }
            v113 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_39;
            }
            v17 = env;
            if (Object.class == 0) {
                // label LABEL_117:
                v35 = NativeSupport.raw(a1);
                // goto LABEL_40;
            }
            v115 = NativeSupport.raw(a1, 3, Object.class, 0, v103);
            v115[0] = v88;
            v115[1] = "n";
            v115[2] = v113;
            if (InternalUtil.class == 0) {
                // goto LABEL_39;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_39;
            }
            v131 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_39;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_39;
            }
            v131 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_39;
            }
            v121 = NewGlobalRef(v131);
            v131 = sub_46EF4360ED20(a1, 63945, v121);
        }
        v17 = env;
        if (Object.class == 0) {
            // goto LABEL_117;
        }
        v18 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_39;
        }
        if (Integer.class == 0) {
            // goto LABEL_39;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_39;
        }
        v22 = Integer.valueOf();
        v18[0] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_39;
        }
        if (Long.class == 0) {
            // goto LABEL_39;
        }
        if (Long.class == 0) {
            // goto LABEL_39;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_39;
        }
        v26 = Long.valueOf();
        v18[1] = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_39;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_39;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_39;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_39;
        }
        v30 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_39;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_39;
        }
        // label LABEL_31:
        if (NativeSupport.hasException()) {
            // goto LABEL_39;
        }
        if (C0E.class == 0) {
            // goto LABEL_39;
        }
        if (self.R == 0) {
            // goto LABEL_39;
        }
        if (v11 != 0) {
            v11.R(v30);
            return null;
            // goto LABEL_39;
        }
        v34 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_39;
        // goto LABEL_124;
        v34 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_31;
        // label LABEL_39:
        v35 = NativeSupport.exceptionOccurred();
        // goto LABEL_40;
        // label LABEL_124:
        v35 = NativeSupport.raw(a1);
        // label LABEL_40:
        v38 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_57;
        }
        if ((NativeSupport.raw(a1, v35, Pl.class)) == 0) {
            // label LABEL_57:
            v51 = env;
            // goto LABEL_58;
        }
        if (((int)(NativeSupport.raw(63949, v131))) == 0) {
            v55 = Object.lookup();
            return null;
            v57 = new Class[3];
            v57[0] = MethodHandles.Lookup.class;
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v64 = MethodType.methodType();
            return null;
            v55.findStatic();
            return null;
            v69 = new Class[3];
            v69[0] = Object.class;
            v69[1] = Long.TYPE;
            v69[2] = Long.TYPE;
            v78 = MethodType.methodType();
            v80 = new Object[3];
            v80[0] = v55;
            v80[1] = "\u00d6";
            v80[2] = v78;
            v131 = InternalUtil.invokeMethodHandle();
            v131 = InternalUtil.spreadOf();
            v86 = NewGlobalRef(v131);
            v131 = sub_46EF4360ED20(a1, 63949, v86);
        }
        v40 = new Object[3];
        v40[0] = v35;
        v45 = Long.valueOf();
        v40[1] = v45;
        v46 = Long.valueOf();
        v40[2] = v46;
        v50 = InternalUtil.invokeSpread();
        if (v50 != 0) {
            v51 = env;
            // label LABEL_58:
            NativeSupport.raw(a1);
            return null;
        }
        // goto LABEL_54;
    }

    // native EA: 0x46ef400ef1b0  (()Ljava/lang/String;)
    // lift confidence: high
    public String A() {
            return self.Q;
    }

    // native EA: 0x46ef400ef2b0  ((Ljava/lang/String;)La/SL;)
    // lift confidence: high
    public SL s(String arg0) {
            return self.Q = arg0;
    }

    // native EA: 0x46ef400ef3b0  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean equals(Object arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v25;
            long v28;
            long v36;
            long v41;
            long v47;
            long v50;
            long v52;
            long v58;
            long v70;
            long v72;
            long v75;
            long v76;
            long v82;
            long v83;
            long v87;
            long v89;
            long v90;
            long v92;
            long v93;
            long v98;
            long v99;
            long v105;
            long v106;
            long v110;
            long v112;
            long v113;
            long v115;
            long v118;
            long v122;
            long v124;
            long v129;
            long v130;
            long v135;
            long v137;
            long v140;
            long v141;
            long v143;
            long v145;
            long v147;
            long v154;
            long v159;
            long v168;
            long v170;
            long v176;
            long v180;
            long v183;
            long v187;
            long v189;
            long v194;
            long v195;
            long v200;
            long v202;
            long v206;
            long v207;
            long v210;
            long v215;
            long v216;
            long v220;
            long v221;
            long v224;
            long v226;
            long v233;
            long v238;
            long v247;
            long v249;
            long v257;
            long v258;
            long v262;
            long v263;
            long v269;
            long v270;
            long v274;
            long v276;
            long v277;
            long v279;
            long v286;
            long v288;
            long v293;
            long v294;
            long v299;
            long v301;
            long v305;
            long v306;
            long v310;
            long v315;
            long v316;
            long v318;
            long v320;
            long v327;
            long v332;
            long v341;
            long v343;
            long v349;
            long v351;
            long v353;
            long v357;
            long v359;
            long v365;
            long v369;
            long v375;
            long v379;
            long v381;
            long v387;
            long v392;
            long v395;
            long v398;
            long v402;
            long v404;
            long v407;

        v9 = SL.a ^ 0x79574E05612A;
        if (((int)(NativeSupport.raw(63952, v402))) == 0) {
            v25 = Object.lookup();
            v28 = new Class[3];
            v28[0] = MethodHandles.Lookup.class;
            v28[1] = String.class;
            v28[2] = MethodType.class;
            v36 = MethodType.methodType();
            v407 = v25.findStatic();
            return false;
            v41 = new Class[2];
            v47 = GetStaticObjectField(Long.class);
            v41[0] = v47;
            v41[1] = Long.TYPE;
            v50 = MethodType.methodType();
            v52 = new Object[3];
            v52[0] = v25;
            v52[1] = "\u00d6";
            v52[2] = v50;
            v402 = InternalUtil.invokeMethodHandle();
            v402 = InternalUtil.spreadOf();
            v58 = NewGlobalRef(v402);
            v402 = sub_46EF4360ED20(a1, 63952, v58);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (v21 == 0) {
            // goto LABEL_48;
        }
        if (arg0 == self) {
            return false;
        }
        // label LABEL_48:
        if ((arg0 instanceof SL) == 0) {
            // goto LABEL_67;
        }
        if (v21 == 0) {
            // goto LABEL_57;
        }
        if (arg0 != 0) {
            v404 = arg0.d(self);
            if (((int)v404) == 0) {
                return false;
            }
            // label LABEL_57:
            v404 = self.A();
            v404 = arg0.A();
            if ((v21 != 0) && (v404 == 0)) {
                return false;
            }
            if (v404 != 0) {
                v404 = v404.equals(v404);
                return false;
            } else {
                v257 = env;
                if (NullPointerException.class == 0) {
                    v258 = NativeSupport.raw(a1);
                    // label LABEL_244:
                    v143 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_295;
                    }
                    if ((NativeSupport.raw(a1, v258, Pl.class)) == 0) {
                        // goto LABEL_296;
                    }
                    if (((int)(NativeSupport.raw(63977, v402))) != 0) {
                        // label LABEL_247:
                        v262 = env;
                        v263 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v263[0] = v258;
                        if (Long.class == 0) {
                            // goto LABEL_263;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_263;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_263;
                        }
                        v269 = Long.valueOf();
                        v263[1] = v269;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_263;
                        }
                        v270 = Long.valueOf();
                        v263[2] = v270;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_263;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_263;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_263;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_263;
                        }
                        v274 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_263;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_263;
                        }
                        if (v274 != 0) {
                            Throw();
                            // label LABEL_263:
                            v277 = NativeSupport.exceptionOccurred();
                            // goto LABEL_285;
                        }
                        v379 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_263;
                        v277 = NativeSupport.raw(a1);
                        // label LABEL_285:
                        v143 = env;
                        if ((NativeSupport.raw(a1, v277, Pl.class)) != 0) {
                            // goto LABEL_288;
                        }
                        // label LABEL_296:
                        v221 = env;
                        // goto LABEL_297;
                        // label LABEL_295:
                        NativeSupport.raw(a1);
                        // goto LABEL_296;
                        // label LABEL_284:
                        v277 = NativeSupport.raw(a1);
                        // goto LABEL_285;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_263;
                    }
                    if (lookup == 0) {
                        // goto LABEL_263;
                    }
                    v276 = Object.lookup();
                    // goto LABEL_263;
                    v262 = env;
                    if (Class.class == 0) {
                        // goto LABEL_284;
                    }
                    v279 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v262 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_284;
                    }
                    NativeSupport.raw(a1, v279, 0, MethodHandles.Lookup.class);
                    v262 = env;
                    if (String.class == 0) {
                        // goto LABEL_284;
                    }
                    NativeSupport.raw(a1, v279, 1, String.class);
                    v262 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_284;
                    }
                    NativeSupport.raw(a1, v279, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_263;
                    }
                    v286 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_263;
                    }
                    // goto LABEL_263;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_263;
                    }
                    v288 = env;
                    if (self.findStatic == 0) {
                        v277 = NativeSupport.raw(a1);
                        // goto LABEL_285;
                    }
                    v398 = NativeSupport.raw(a1, "d");
                    v276.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_263;
                    }
                    v293 = env;
                    v294 = NativeSupport.raw(a1, 3, Class.class, 0, v398, v286);
                    v293 = env;
                    NativeSupport.raw(a1, v294, 0, Object.class);
                    if (Long.class == 0) {
                        // label LABEL_283:
                        v306 = NativeSupport.exceptionOccurred();
                        // goto LABEL_377;
                    }
                    v299 = env;
                    if (Long.TYPE == 0) {
                        v306 = NativeSupport.raw(a1);
                        // goto LABEL_377;
                    }
                    v301 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v294[1] = v301;
                    v294[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_283;
                    }
                    v305 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_283;
                    }
                    v293 = env;
                    v381 = NativeSupport.raw(a1, 3, Object.class, 0, v294);
                    v381[0] = v276;
                    v381[1] = "\u00d6";
                    v381[2] = v305;
                    v402 = InternalUtil.invokeMethodHandle();
                    v402 = InternalUtil.spreadOf();
                    v387 = NewGlobalRef(v402);
                    v402 = sub_46EF4360ED20(a1, 63977, v387);
                    // goto LABEL_247;
                    // goto LABEL_283;
                    v306 = NativeSupport.raw(a1);
                    // label LABEL_377:
                    if ((v306 instanceof Pl) != 0) {
                        // label LABEL_288:
                        if (((int)(NativeSupport.raw(63979, v402))) == 0) {
                            v318 = Object.lookup();
                            return false;
                            v320 = new Class[3];
                            v320[0] = MethodHandles.Lookup.class;
                            v320[1] = String.class;
                            v320[2] = MethodType.class;
                            v327 = MethodType.methodType();
                            return false;
                            v318.findStatic();
                            return false;
                            v332 = new Class[3];
                            v332[0] = Object.class;
                            v332[1] = Long.TYPE;
                            v332[2] = Long.TYPE;
                            v341 = MethodType.methodType();
                            v343 = new Object[3];
                            v343[0] = v318;
                            v343[1] = "\u00d6";
                            v343[2] = v341;
                            v402 = InternalUtil.invokeMethodHandle();
                            v402 = InternalUtil.spreadOf();
                            v349 = NewGlobalRef(v402);
                            v402 = sub_46EF4360ED20(a1, 63979, v349);
                        }
                        v310 = new Object[3];
                        v310[0] = v306;
                        v315 = Long.valueOf();
                        v310[1] = v315;
                        v316 = Long.valueOf();
                        v310[2] = v316;
                        v357 = InternalUtil.invokeSpread();
                        if (v357 == 0) {
                            // label LABEL_68:
                            return false;
                        }
                        // goto LABEL_205;
                    }
                    // label LABEL_379:
                    v221 = env;
                    // goto LABEL_297;
                    // goto LABEL_332;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v258 = NativeSupport.exceptionOccurred();
            // goto LABEL_244;
            // goto LABEL_235;
        } else {
            v92 = env;
            if (NullPointerException.class == 0) {
                v93 = NativeSupport.raw(a1);
                // label LABEL_94:
                v72 = env;
                if ((NativeSupport.raw(a1, v93, Pl.class)) == 0) {
                    if ((v93 instanceof Pl) == 0) {
                        // goto LABEL_296;
                    }
                    // label LABEL_141:
                    // goto LABEL_142;
                }
                if (((int)(NativeSupport.raw(63963, v402))) != 0) {
                    // label LABEL_97:
                    v98 = env;
                    v99 = NativeSupport.raw(a1, 3, Object.class, 0, v11);
                    v99[0] = v93;
                    v105 = Long.valueOf();
                    v99[1] = v105;
                    v106 = Long.valueOf();
                    v99[2] = v106;
                    v110 = InternalUtil.invokeSpread();
                    if (v110 != 0) {
                        Throw();
                    } else {
                        v351 = env;
                        if (NullPointerException.class == 0) {
                            v113 = NativeSupport.raw(a1);
                            // goto LABEL_139;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_117;
                    // goto LABEL_138;
                }
                // label LABEL_117:
                v113 = NativeSupport.exceptionOccurred();
                // label LABEL_139:
                v143 = env;
                if (Pl.class == 0) {
                    // goto LABEL_295;
                }
                if ((NativeSupport.raw(a1, v113, Pl.class)) == 0) {
                    // goto LABEL_296;
                }
                // goto LABEL_141;
                v98 = env;
                if (Class.class == 0) {
                    // goto LABEL_138;
                }
                v115 = NativeSupport.raw(a1, 3, Class.class, 0);
                v98 = env;
                // label LABEL_138:
                v113 = NativeSupport.raw(a1);
                // goto LABEL_139;
                NativeSupport.raw(a1, v115, 2, v118);
                if (methodType == 0) {
                    // goto LABEL_117;
                }
                v122 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_117;
                }
                // goto LABEL_117;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_117;
                }
                v124 = env;
                if (self.findStatic == 0) {
                    v113 = NativeSupport.raw(a1);
                    // goto LABEL_139;
                }
                v392 = NativeSupport.raw(a1, "d");
                v112.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_117;
                }
                v129 = env;
                v130 = NativeSupport.raw(a1, 3, Class.class, 0, v392, v122);
                v129 = env;
                NativeSupport.raw(a1, v130, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_137;
                }
                v135 = env;
                if (Long.TYPE == 0) {
                    v141 = NativeSupport.raw(a1);
                    // goto LABEL_352;
                }
                v137 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v130[1] = v137;
                v130[2] = Long.TYPE;
                // label LABEL_137:
                // label LABEL_352:
                if ((v141 instanceof Pl) == 0) {
                    // goto LABEL_379;
                }
                // label LABEL_142:
                if (((int)(NativeSupport.raw(63965, v402))) == 0) {
                    v145 = Object.lookup();
                    return false;
                    v147 = new Class[3];
                    v147[0] = MethodHandles.Lookup.class;
                    v147[1] = String.class;
                    v147[2] = MethodType.class;
                    v154 = MethodType.methodType();
                    return false;
                    v145.findStatic();
                    return false;
                    v159 = new Class[3];
                    v159[0] = Object.class;
                    v159[1] = Long.TYPE;
                    v159[2] = Long.TYPE;
                    v168 = MethodType.methodType();
                    v170 = new Object[3];
                    v170[0] = v145;
                    v170[1] = "\u00d6";
                    v170[2] = v168;
                    v402 = InternalUtil.invokeMethodHandle();
                    v402 = InternalUtil.spreadOf();
                    v176 = NewGlobalRef(v402);
                    // label LABEL_234:
                    v402 = sub_46EF4360ED20(a1, 63965, v176);
                    // goto LABEL_195;
                }
                // goto LABEL_195;
                v129 = env;
                v359 = NativeSupport.raw(a1, 3, Object.class, 0, v130);
                v359[0] = v112;
                v359[1] = "\u00d6";
                v359[2] = v140;
                v402 = InternalUtil.invokeMethodHandle();
                v402 = InternalUtil.spreadOf();
                v365 = NewGlobalRef(v402);
                v402 = sub_46EF4360ED20(a1, 63963, v365);
                // goto LABEL_97;
                // goto LABEL_137;
                v141 = NativeSupport.raw(a1);
                // goto LABEL_352;
                // label LABEL_332:
                NativeSupport.exceptionOccurred();
                // goto LABEL_111;
                // label LABEL_110:
                NativeSupport.raw(a1);
                // label LABEL_111:
                // goto LABEL_296;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v93 = NativeSupport.exceptionOccurred();
        // goto LABEL_94;
        v70 = NativeSupport.exceptionOccurred();
        v72 = env;
        if (Pl.class == 0) {
            // goto LABEL_110;
        }
        if ((NativeSupport.raw(a1, v70, Pl.class)) == 0) {
            if ((v70 instanceof Pl) == 0) {
                // goto LABEL_296;
            }
            // label LABEL_193:
            // goto LABEL_194;
        }
        if (((int)(NativeSupport.raw(63957, v402))) != 0) {
            // label LABEL_72:
            v75 = env;
            v76 = NativeSupport.raw(a1, 3, Object.class, 0, v11);
            v76[0] = v70;
            v82 = Long.valueOf();
            v76[1] = v82;
            v83 = Long.valueOf();
            v76[2] = v83;
            v87 = InternalUtil.invokeSpread();
            if (v87 != 0) {
                Throw();
            } else {
                v353 = env;
                if (NullPointerException.class == 0) {
                    v90 = NativeSupport.raw(a1);
                    // goto LABEL_191;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_90;
            // goto LABEL_190;
        }
        // label LABEL_90:
        v90 = NativeSupport.exceptionOccurred();
        // label LABEL_191:
        v143 = env;
        if (Pl.class == 0) {
            // goto LABEL_295;
        }
        if ((NativeSupport.raw(a1, v90, Pl.class)) == 0) {
            // goto LABEL_296;
        }
        // goto LABEL_193;
        v75 = env;
        if (Class.class == 0) {
            // goto LABEL_190;
        }
        v180 = NativeSupport.raw(a1, 3, Class.class, 0);
        v75 = env;
        // label LABEL_190:
        v90 = NativeSupport.raw(a1);
        // goto LABEL_191;
        NativeSupport.raw(a1, v180, 2, v183);
        if (methodType == 0) {
            // goto LABEL_90;
        }
        v187 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_90;
        }
        // goto LABEL_90;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_90;
        }
        v189 = env;
        if (self.findStatic == 0) {
            v90 = NativeSupport.raw(a1);
            // goto LABEL_191;
        }
        v395 = NativeSupport.raw(a1, "d");
        v89.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_90;
        }
        if (Pl.class == 0) {
            // goto LABEL_332;
        }
        v194 = env;
        v195 = NativeSupport.raw(a1, 3, Class.class, 0, v395, v187);
        v194 = env;
        NativeSupport.raw(a1, v195, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_189;
        }
        v200 = env;
        if (Long.TYPE == 0) {
            v207 = NativeSupport.raw(a1);
            // goto LABEL_362;
        }
        v202 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v195[1] = v202;
        v195[2] = Long.TYPE;
        // label LABEL_189:
        // label LABEL_362:
        if ((v207 instanceof Pl) == 0) {
            // goto LABEL_379;
        }
        // label LABEL_194:
        if (((int)(NativeSupport.raw(63959, v402))) == 0) {
            v224 = Object.lookup();
            return false;
            v226 = new Class[3];
            v226[0] = MethodHandles.Lookup.class;
            v226[1] = String.class;
            v226[2] = MethodType.class;
            v233 = MethodType.methodType();
            return false;
            v224.findStatic();
            return false;
            v238 = new Class[3];
            v238[0] = Object.class;
            v238[1] = Long.TYPE;
            v238[2] = Long.TYPE;
            v247 = MethodType.methodType();
            v249 = new Object[3];
            v249[0] = v224;
            v249[1] = "\u00d6";
            v249[2] = v247;
            v402 = InternalUtil.invokeMethodHandle();
            v402 = InternalUtil.spreadOf();
            v176 = NewGlobalRef(v402);
            // goto LABEL_234;
        }
        // label LABEL_195:
        v210 = new Object[3];
        v210[0] = v207;
        v215 = Long.valueOf();
        v210[1] = v215;
        v216 = Long.valueOf();
        v210[2] = v216;
        v220 = InternalUtil.invokeSpread();
        if (v220 != 0) {
            // label LABEL_205:
            v221 = env;
            // label LABEL_297:
            NativeSupport.raw(a1);
            return false;
        }
        // label LABEL_235:
        // label LABEL_67:
        // goto LABEL_68;
        v194 = env;
        v369 = NativeSupport.raw(a1, 3, Object.class, 0, v195);
        v369[0] = v89;
        v369[1] = "\u00d6";
        v369[2] = v206;
        v402 = InternalUtil.invokeMethodHandle();
        v402 = InternalUtil.spreadOf();
        v375 = NewGlobalRef(v402);
        v402 = sub_46EF4360ED20(a1, 63957, v375);
        // goto LABEL_72;
        // goto LABEL_189;
        v207 = NativeSupport.raw(a1);
        // goto LABEL_362;
    }

    // native EA: 0x46ef400f37d0  ((Ljava/lang/Object;)Z)
    // lift confidence: high
    protected boolean d(Object arg0) {
        if ((arg0 != 0) && (SL.class != 0)) {
            arg0 instanceof SL;
        }
            return arg0 instanceof SL;
    }

    // native EA: 0x46ef400f3830  (()I)
    // lift confidence: low
    public int hashCode() {
            long v8;
            long v12;
            long v16;
            long v20;
            long v23;
            long v28;
            long v29;
            long v33;
            long v35;
            long v37;
            long v38;
            long v42;
            long v46;
            long v50;
            long v53;
            long v54;
            long v58;
            long v62;
            long v66;
            long v69;
            long v71;
            long v78;
            long v87;
            long v94;
            long v96;
            long v102;
            long v104;
            long v106;
            long v109;
            long v114;
            long v120;
            long v126;
            long v129;
            long v131;
            long v135;
            long v137;
            long v139;
            long v145;
            long v147;
            long v151;
            long v154;
            long v160;
            long v162;
            long v164;
            long v170;
            long v171;
            long v173;
            long v175;
            long v176;
            long v182;
            long v183;
            long v187;
            long v189;
            long v190;
            long v192;
            long v195;
            long v201;
            long v202;
            long v206;
            long v207;
            long v211;
            long v213;
            long v220;
            long v225;
            long v228;
            long v236;
            long v238;
            long v244;
            long v247;
            long v254;
            long v256;
            long v261;
            long v262;
            long v267;
            long v269;
            long v273;
            long v274;
            long v276;
            long v280;
            long v282;
            long v285;
            long v288;
            long v297;
            long v302;
            long v304;
            long v306;
            long v312;
            long v314;
            long v320;
            long v326;
            long v333;
            long v335;
            long v336;
            long v337;

        if (((int)(NativeSupport.raw(63978, v333))) == 0) {
            v69 = Object.lookup();
            return 0;
            v71 = new Class[3];
            v71[0] = MethodHandles.Lookup.class;
            v71[1] = String.class;
            v71[2] = MethodType.class;
            v78 = MethodType.methodType();
            v69.findStatic();
            v87 = new Class[2];
            v87[0] = Integer.TYPE;
            v87[1] = Long.TYPE;
            v94 = MethodType.methodType();
            v96 = new Object[3];
            v96[0] = v69;
            v96[1] = "g";
            v96[2] = v94;
            v333 = InternalUtil.invokeMethodHandle();
            v333 = InternalUtil.spreadOf();
            v102 = NewGlobalRef(v333);
            v333 = sub_46EF4360ED20(a1, 63978, v102);
        }
        v8 = new Object[2];
        v12 = Integer.valueOf();
        v8[0] = v12;
        v16 = Long.valueOf();
        v8[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v20.intValue();
        if (((int)(NativeSupport.raw(63980, v333))) == 0) {
            v104 = Object.lookup();
            return 0;
            v106 = new Class[3];
            v109 = env;
            NativeSupport.raw(a1, v106, 0, MethodHandles.Lookup.class);
            v106[1] = String.class;
            v106[2] = MethodType.class;
            v114 = MethodType.methodType();
            v335 = v104.findStatic();
            return 0;
            v120 = new Class[2];
            v126 = GetStaticObjectField(Long.class);
            v120[0] = v126;
            v120[1] = Long.TYPE;
            v129 = MethodType.methodType();
            v131 = new Object[3];
            v131[0] = v104;
            v131[1] = "\u00d6";
            v131[2] = v129;
            v333 = InternalUtil.invokeMethodHandle();
            v333 = InternalUtil.spreadOf();
            v135 = NewGlobalRef(v333);
            v333 = sub_46EF4360ED20(a1, 63980, v135);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        if (self == 0) {
            // goto LABEL_250;
        }
        v35 = self.A();
        if (((int)(NativeSupport.raw(63985, v333))) != 0) {
            // label LABEL_34:
            v37 = env;
            v38 = NativeSupport.raw(a1, 2, Object.class, 0);
            v42 = Integer.valueOf();
            v38[0] = v42;
            v46 = Long.valueOf();
            v38[1] = v46;
            v50 = InternalUtil.invokeSpread();
            v50.intValue();
            if ((v33 == 0) || (v35 != 0)) {
                if (v35 != 0) {
                    v35.hashCode();
                    return 0;
                }
                // goto LABEL_250;
            }
            if (((int)(NativeSupport.raw(63990, v333))) != 0) {
                // label LABEL_53:
                v53 = env;
                v54 = NativeSupport.raw(a1, 2, Object.class, 0);
                v58 = Integer.valueOf();
                v54[0] = v58;
                v62 = Long.valueOf();
                v54[1] = v62;
                v66 = InternalUtil.invokeSpread();
                v66.intValue();
                return 0;
                // goto LABEL_170;
                // goto LABEL_280;
            }
            // label LABEL_170:
            v190 = NativeSupport.exceptionOccurred();
            // goto LABEL_171;
            v53 = env;
            if (Class.class == 0) {
                // goto LABEL_280;
            }
            v282 = NativeSupport.raw(a1, 3, Class.class, 0);
            v53 = env;
            // label LABEL_280:
            v190 = NativeSupport.raw(a1);
            // goto LABEL_171;
            NativeSupport.raw(a1, v282, 2, v285);
            if (methodType == 0) {
                // goto LABEL_170;
            }
            v288 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_170;
            }
            // goto LABEL_170;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_170;
            }
            v256 = env;
            NativeSupport.raw(a1, aBxes);
            v335 = v280.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_170;
            }
            if (Integer.class == 0) {
                // goto LABEL_170;
            }
            v276 = env;
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v53 = env;
            if (Class.class == 0) {
                // goto LABEL_280;
            }
            v297 = NativeSupport.raw(a1, 2, Class.class, 0);
            v297[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_170;
            }
            v276 = env;
            v302 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v297[1] = v302;
            if (MethodType.class == 0) {
                // goto LABEL_170;
            }
            v304 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_170;
            }
            v53 = env;
            v306 = NativeSupport.raw(a1, 3, Object.class, 0, v297, v288);
            v306[0] = v280;
            v306[1] = "g";
            v306[2] = v304;
            v333 = InternalUtil.invokeMethodHandle();
            v333 = InternalUtil.spreadOf();
            v312 = NewGlobalRef(v333);
            v333 = sub_46EF4360ED20(a1, 63990, v312);
            // goto LABEL_53;
            // goto LABEL_170;
            // goto LABEL_280;
            // goto LABEL_282;
            // label LABEL_281:
            v190 = NativeSupport.raw(a1);
            // goto LABEL_171;
            // goto LABEL_126;
            // goto LABEL_152;
        }
        // label LABEL_126:
        v137 = NativeSupport.exceptionOccurred();
        // goto LABEL_153;
        v37 = env;
        v139 = NativeSupport.raw(a1, 3, Class.class, 0);
        v37 = env;
        NativeSupport.raw(a1, v139, 0, MethodHandles.Lookup.class);
        v37 = env;
        NativeSupport.raw(a1, v139, 1, String.class);
        v37 = env;
        NativeSupport.raw(a1, v139, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_126;
        }
        v145 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        // goto LABEL_126;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_126;
        }
        v147 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, aBxes);
            v336 = methodType.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            if (Integer.class == 0) {
                // goto LABEL_126;
            }
            v151 = env;
            v337 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v37 = env;
            if (Class.class == 0) {
                // goto LABEL_152;
            }
            v154 = NativeSupport.raw(a1, 2, Class.class, 0);
            v154[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_126;
            }
            v151 = env;
            v160 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v154[1] = v160;
            if (MethodType.class == 0) {
                // goto LABEL_126;
            }
            v162 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            v37 = env;
            v164 = NativeSupport.raw(a1, 3, Object.class, 0, v154, v145);
            v164[0] = methodType;
            v164[1] = "g";
            v164[2] = v162;
            v333 = InternalUtil.invokeMethodHandle();
            v333 = InternalUtil.spreadOf();
            v170 = NewGlobalRef(v333);
            v333 = sub_46EF4360ED20(a1, 63985, v170);
            // goto LABEL_34;
            // goto LABEL_126;
            // goto LABEL_152;
            v137 = NativeSupport.raw(a1);
        } else {
            v137 = NativeSupport.raw(a1);
        }
        // label LABEL_153:
        v173 = env;
        if (Pl.class == 0) {
            // goto LABEL_216;
        }
        if ((NativeSupport.raw(a1, v137, Pl.class)) == 0) {
            // goto LABEL_217;
        }
        if (((int)(NativeSupport.raw(63987, v333))) != 0) {
            // goto LABEL_156;
        }
        if (Object.class == 0) {
            // goto LABEL_170;
        }
        if (lookup == 0) {
            // goto LABEL_170;
        }
        v192 = Object.lookup();
        // goto LABEL_170;
        v53 = env;
        if (Class.class == 0) {
            // goto LABEL_280;
        }
        v247 = NativeSupport.raw(a1, 3, Class.class, 0);
        v53 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_280;
        }
        NativeSupport.raw(a1, v247, 0, MethodHandles.Lookup.class);
        v53 = env;
        if (String.class == 0) {
            // goto LABEL_280;
        }
        NativeSupport.raw(a1, v247, 1, String.class);
        v53 = env;
        if (MethodType.class == 0) {
            // goto LABEL_280;
        }
        NativeSupport.raw(a1, v247, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_170;
        }
        v254 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        // goto LABEL_170;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_170;
        }
        v256 = env;
        if (self.findStatic == 0) {
            // goto LABEL_281;
        }
        v326 = NativeSupport.raw(a1, "d");
        v192.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        if (Pl.class == 0) {
            v206 = NativeSupport.exceptionOccurred();
            // label LABEL_184:
            v207 = env;
            // label LABEL_218:
            NativeSupport.raw(a1, v206);
            return 0;
        }
        v261 = env;
        v262 = NativeSupport.raw(a1, 3, Class.class, 0, v326, v254);
        v261 = env;
        NativeSupport.raw(a1, v262, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_237:
            v274 = NativeSupport.exceptionOccurred();
            // goto LABEL_292;
        }
        v267 = env;
        if (Long.TYPE == 0) {
            v274 = NativeSupport.raw(a1);
            // goto LABEL_292;
        }
        v269 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v262[1] = v269;
        v262[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_237;
        }
        v273 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_237;
        }
        v261 = env;
        v314 = NativeSupport.raw(a1, 3, Object.class, 0, v262);
        v314[0] = v192;
        v314[1] = "\u00d6";
        v314[2] = v273;
        v333 = InternalUtil.invokeMethodHandle();
        v333 = InternalUtil.spreadOf();
        v320 = NewGlobalRef(v333);
        v333 = sub_46EF4360ED20(a1, 63987, v320);
        // label LABEL_156:
        v175 = env;
        v176 = NativeSupport.raw(a1, 3, Object.class, 0);
        v176[0] = v137;
        if (Long.class == 0) {
            // goto LABEL_170;
        }
        if (Long.class == 0) {
            // goto LABEL_170;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_170;
        }
        v182 = Long.valueOf();
        v176[1] = v182;
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        v183 = Long.valueOf();
        v176[2] = v183;
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_170;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_170;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_170;
        }
        v187 = InternalUtil.invokeSpread();
        v189 = env;
        if (NativeSupport.hasException()) {
            v190 = NativeSupport.raw(a1);
            // goto LABEL_171;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_170;
        }
        if (v187 != 0) {
            Throw(v187);
            // goto LABEL_170;
        }
        v276 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_170;
        // label LABEL_282:
        v190 = NativeSupport.raw(a1);
        // label LABEL_171:
        v173 = env;
        if ((NativeSupport.raw(a1, v190, Pl.class)) != 0) {
            // goto LABEL_173;
        }
        // label LABEL_217:
        v207 = env;
        // goto LABEL_218;
        // label LABEL_216:
        NativeSupport.raw(a1);
        // goto LABEL_217;
        v171 = NativeSupport.raw(a1);
        v173 = env;
        if (Pl.class == 0) {
            // goto LABEL_216;
        }
        if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
            // goto LABEL_217;
        }
        // label LABEL_173:
        if (((int)(NativeSupport.raw(63992, v333))) == 0) {
            v211 = Object.lookup();
            return 0;
            v213 = new Class[3];
            v213[0] = MethodHandles.Lookup.class;
            v213[1] = String.class;
            v213[2] = MethodType.class;
            v220 = MethodType.methodType();
            return 0;
            v211.findStatic();
            return 0;
            v225 = new Class[3];
            v228 = env;
            NativeSupport.raw(a1, v225, 0, Object.class);
            v225[1] = Long.TYPE;
            v225[2] = Long.TYPE;
            v236 = MethodType.methodType();
            v238 = new Object[3];
            v238[0] = v211;
            v238[1] = "\u00d6";
            v238[2] = v236;
            v333 = InternalUtil.invokeMethodHandle();
            v333 = InternalUtil.spreadOf();
            v244 = NewGlobalRef(v333);
            v333 = sub_46EF4360ED20(a1, 63992, v244);
        }
        v195 = new Object[3];
        v195[0] = v171;
        v201 = Long.valueOf();
        v195[1] = v201;
        v202 = Long.valueOf();
        v195[2] = v202;
        v206 = InternalUtil.invokeSpread();
        if (v206 != 0) {
            // goto LABEL_184;
        }
        // label LABEL_250:
        return 0;
        // goto LABEL_237;
        v274 = NativeSupport.raw(a1);
        // label LABEL_292:
        if ((v274 instanceof v225) == 0) {
            // goto LABEL_217;
        }
        // goto LABEL_173;
        // label LABEL_152:
        v137 = NativeSupport.raw(a1);
        // goto LABEL_153;
    }

    // native EA: 0x46ef400f72d0  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v8;
            long v10;
            long v14;
            long v18;
            long v22;
            long v23;
            long v26;
            long v32;
            long v34;
            long v41;
            long v46;
            long v56;
            long v58;
            long v64;
            long v65;
            long v67;
            long v69;
            long v71;
            long v80;
            long v88;
            long v90;
            long v92;
            long v96;
            long v101;
            long v103;
            long v105;

        if (self != 0) {
            v8 = self.A();
            if (((int)(NativeSupport.raw(63981, v101))) == 0) {
                v32 = Object.lookup();
                return null;
                v34 = new Class[3];
                v34[0] = MethodHandles.Lookup.class;
                v34[1] = String.class;
                v34[2] = MethodType.class;
                v41 = MethodType.methodType();
                v105 = v32.findStatic();
                return null;
                v46 = new Class[2];
                v46[0] = Integer.TYPE;
                v46[1] = Long.TYPE;
                v56 = MethodType.methodType();
                v58 = new Object[3];
                v58[0] = v32;
                v58[1] = "n";
                v58[2] = v56;
                v101 = InternalUtil.invokeMethodHandle();
                v101 = InternalUtil.spreadOf();
                v64 = NewGlobalRef(v101);
                v101 = sub_46EF4360ED20(env, 63981, v64);
            }
            v10 = new Object[2];
            v14 = Integer.valueOf();
            v10[0] = v14;
            v18 = Long.valueOf();
            v10[1] = v18;
            v22 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(63983, v103))) != 0) {
            } else {
                __rdtsc();
                v65 = NativeSupport.newString(&41);
                v103 = v65.intern();
                v67 = NewGlobalRef(v103);
                v23 = sub_46EF4360ED20(env, 63983, v67);
            }
            if (((int)(NativeSupport.raw(63984, v101))) == 0) {
                v69 = Object.lookup();
                return null;
                v71 = new Class[5];
                v71[0] = MethodHandles.Lookup.class;
                v71[1] = String.class;
                v71[2] = MethodType.class;
                v71[3] = String.class;
                v71[4] = Object[].class;
                v80 = MethodType.methodType();
                v69.findStatic();
                v88 = new Class[3];
                v88[0] = String.class;
                v88[1] = String.class;
                v88[2] = String.class;
                v90 = MethodType.methodType();
                v92 = new Object[4];
                v92[0] = v69;
                v92[1] = "makeConcatWithConstants";
                v92[2] = v90;
                v92[3] = "\u0001\u0001\u0001";
                v101 = InternalUtil.invokeMethodHandle();
                v101 = InternalUtil.spreadOf();
                v96 = NewGlobalRef(v101);
                v101 = sub_46EF4360ED20(env, 63984, v96);
            }
            v26 = new Object[3];
            v26[0] = v22;
            v26[1] = v8;
            v26[2] = v23;
            InternalUtil.invokeSpread();
        }
    }

    public SL() {
        // non-native constructor; body in original jar
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef400f8580  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef400f8590  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef400f8e80  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x3DD6;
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
        if (SL.class == 0) {
            // goto LABEL_186;
        }
        if (SL.c == 0) {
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
        if (SL.c == 0) {
            // goto LABEL_183;
        }
        v129 = SL.c.get(v9);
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
        if (SL.class == 0) {
            // goto LABEL_23;
        }
        if (SL.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (SL.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, SL.class, SL.d);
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
        if (((int)(NativeSupport.raw(63993, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 63993, v84);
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
        if (((int)(NativeSupport.raw(63994, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 63994, v108);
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
                    v129 = NativeSupport.raw(a1, SL.class, SL.d);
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
                                    if (SL.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= SL.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(63996, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 63996, v112);
                                    }
                                    if (SL.b[0] == 0) {
                                        break;
                                    }
                                    v129 = SL.b[0].getBytes(v106);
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
                                    v129 = SL.a(v129);
                                    if (SL.c == 0) {
                                        break;
                                    }
                                    v129 = SL.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(63995, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x4C0053002F0061);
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
                v30 = sub_46EF4360ED20(a1, 63995, v58);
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

    // native EA: 0x46ef400fabb0  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef400fac80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = SL.a(v67);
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

    // native EA: 0x46ef400fb7c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (SL.class == 0) {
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
        if (SL.class == 0) {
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
        if (((int)(NativeSupport.raw(63997, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 63997, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(63998, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 63998, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(63999, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 63999, v82);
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
            super.<init>(v89, SL.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef400fc970  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x14B5;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (SL.f == 0) {
            // goto LABEL_206;
        }
        v158 = SL.f.get(v9);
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
        if (SL.e == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= SL.e.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(SL.e, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(SL.e, v40, 2);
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
        if (SL.g == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = SL.g.get(v158);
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
            if (((int)(NativeSupport.raw(64002, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 64002, v119);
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
            if (((int)(NativeSupport.raw(64004, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 64004, v125);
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
                        if (((int)(NativeSupport.raw(64008, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x4C0053002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 64008, v155);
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
            if (SL.class == 0) {
                // goto LABEL_185;
            }
            if (SL.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (SL.g == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, SL.class, SL.g);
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
        if (SL.f == 0) {
            // goto LABEL_206;
        }
        v158 = SL.f.putIfAbsent(v9);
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

    // native EA: 0x46ef400fec50  ((IJIIJ)I)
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

    // native EA: 0x46ef400fed20  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = SL.b(v73);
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

    // native EA: 0x46ef400ff920  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (SL.class == 0) {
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
        if (((int)(NativeSupport.raw(64009, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 64009, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(64010, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 64010, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(64011, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 64011, v86);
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

    // native EA: 0x46ef40100b90  ((JJ)I)
    // lift confidence: low
    private static int e(long arg0, long arg1) {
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
        if (SL.class == 0) {
            // goto LABEL_138;
        }
        if (SL.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (SL.i == 0) {
            // goto LABEL_135;
        }
        if (v6 >= SL.i.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (SL.i[0] != 0) {
            // goto LABEL_7;
        }
        if (SL.class == 0) {
            // goto LABEL_138;
        }
        if (SL.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (SL.h == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= SL.h.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((SL.h[0] != 0) && ((SL.h[0] instanceof String) != 0)) {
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
                    v62 = ((-29) + ((v5 >> 35) & 0x7F)) + ((((-29) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = SL.h[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (SL.h[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = SL.h[0].toCharArray();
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
                        if (SL.class == 0) {
                            break;
                        }
                        if (SL.i == 0) {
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
                        if (SL.i == 0) {
                            // goto LABEL_135;
                        }
                        SL.i[(int)v6] = v50;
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

    // native EA: 0x46ef40101a50  (()V)
    // lift confidence: low
    private static void a() {
            long v12;
            long v14;
            long v16;
            long v18;
            long v19;
            long v21;
            long v22;
            long v24;
            long v25;
            long v27;
            long v28;
            long v30;
            long v31;
            long v33;
            long v35;
            long v36;
            long v37;
            long v38;
            long v39;
            long v40;
            long v41;
            Object[] v52 = new Object[4];
            Object[] v55 = new Object[4];
            Object[] v56 = new Object[6];
            Object[] v57 = new Object[11];

        if (((int)(NativeSupport.raw(64014, v41))) != 0) {
            if (SL.h != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v12 = NativeSupport.newString(&0xF00640066006D);
            v41 = v12.intern();
            v14 = NewGlobalRef(v41);
            v41 = sub_46EF4360ED20(env, 64014, v14);
            if (SL.h != 0) {
                // label LABEL_7:
                SL.h[0] = v41;
                if (((int)(NativeSupport.raw(64015, v40))) != 0) {
                } else {
                    __rdtsc();
                    v16 = NativeSupport.newString(&0x67006700000050);
                    v40 = v16.intern();
                    v18 = NewGlobalRef(v40);
                    v40 = sub_46EF4360ED20(env, 64015, v18);
                }
                SL.h[1] = v40;
                if (((int)(NativeSupport.raw(64017, v39))) != 0) {
                } else {
                    __rdtsc();
                    v19 = NativeSupport.newString(&0x4E004D00350048);
                    v39 = v19.intern();
                    v21 = NewGlobalRef(v39);
                    v39 = sub_46EF4360ED20(env, 64017, v21);
                }
                SL.h[2] = v39;
                if (((int)(NativeSupport.raw(64018, v38))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v22 = NativeSupport.newString(stack);
                    v38 = v22.intern();
                    v24 = NewGlobalRef(v38);
                    v38 = sub_46EF4360ED20(env, 64018, v24);
                }
                SL.h[3] = v38;
                if (((int)(NativeSupport.raw(64019, v37))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v25 = NativeSupport.newString(stack);
                    v37 = v25.intern();
                    v27 = NewGlobalRef(v37);
                    v37 = sub_46EF4360ED20(env, 64019, v27);
                }
                SL.h[4] = v37;
                if (((int)(NativeSupport.raw(64020, v36))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v28 = NativeSupport.newString(stack);
                    v36 = v28.intern();
                    v30 = NewGlobalRef(v36);
                    v36 = sub_46EF4360ED20(env, 64020, v30);
                }
                SL.h[5] = v36;
                if (((int)(NativeSupport.raw(64022, v35))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v31 = NativeSupport.newString(stack);
                    v35 = v31.intern();
                    v33 = NewGlobalRef(v35);
                    v35 = sub_46EF4360ED20(env, 64022, v33);
                }
                SL.h[6] = v35;
                return;
            }
        }
    }

    // native EA: 0x46ef40102520  ((JJ)Ljava/lang/Class;)
    // lift confidence: low
    private static Class f(long arg0, long arg1) {
            byte v15;
            long v19;
            long v25;
            long v38;
            long v41;
            long v45;
            long v49;
            long v53;
            long v54;

        v53 = SL.e(arg0);
        v54 = v53;
        if (SL.h == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= SL.h.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((SL.h[0] == 0) || (v15 = SL.h[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((SL.h[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (SL.class == 0) {
            // goto LABEL_41;
        }
        if (SL.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (SL.i == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, SL.class, SL.i);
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
        if (SL.class == 0) {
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
        if (SL.class == 0) {
            // goto LABEL_41;
        }
        if (SL.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, SL.class, SL.h);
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

    // native EA: 0x46ef40102d00  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field c(Class arg0, String arg1, Class arg2) {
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

    // native EA: 0x46ef40103180  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field d(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (SL.class == 0) {
            // goto LABEL_4;
        }
        if (SL.c == 0) {
            // goto LABEL_4;
        }
        v30 = SL.c(arg0);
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
                if (SL.class == 0) {
                    // goto LABEL_4;
                }
                if (SL.d == 0) {
                    // goto LABEL_4;
                }
                v30 = SL.d(v30);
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

    // native EA: 0x46ef40103560  ((JJ)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field g(long arg0, long arg1) {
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

        if (SL.class == 0) {
            // goto LABEL_4;
        }
        if (SL.e == 0) {
            // goto LABEL_4;
        }
        v150 = SL.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SL.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (SL.h == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= SL.h.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (SL.h[0] != 0) {
            v16 = SL.h[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (SL.i == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (SL.i == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < SL.i.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (SL.i[0] != 0) {
                        v150 = SL.i[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (SL.i[0] != 0) {
                            v150 = SL.i[0].substring(v151);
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
                            if (SL.class == 0) {
                                // goto LABEL_4;
                            }
                            if (SL.f == 0) {
                                // goto LABEL_4;
                            }
                            v150 = SL.f(v150);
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
                            if (SL.i[0] != 0) {
                                v150 = SL.i[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (SL.i[0] != 0) {
                                    v150 = SL.i[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (SL.i[0] != 0) {
                                        v150 = SL.i[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = SL.f(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (SL.c == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = SL.c(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (SL.h == 0) {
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
                                                if (SL.h == 0) {
                                                    // goto LABEL_182;
                                                }
                                                SL.h[(int)v151] = v124;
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
                                                        if (SL.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (SL.d == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = SL.d(v150);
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
                                            if (SL.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = SL.i[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(64028, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 64028, v94);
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
                                                if (((int)(NativeSupport.raw(64030, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 64030, v148);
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
                                            if (SL.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = SL.i[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = SL.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (SL.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (SL.f == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = SL.f(&0x10B29EE88A8BD);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = SL.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (SL.class == 0) {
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
        v108 = SL.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (SL.h[0] == 0) {
            // goto LABEL_182;
        }
        v150 = SL.h[0].getKey();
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

    // native EA: 0x46ef40105540  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method c(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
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

    // native EA: 0x46ef40105cc0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method d(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (SL.class == 0) {
            // goto LABEL_4;
        }
        if (SL.c == 0) {
            // goto LABEL_4;
        }
        v37 = SL.c(arg0);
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
                if (SL.class == 0) {
                    // goto LABEL_4;
                }
                if (SL.d == 0) {
                    // goto LABEL_4;
                }
                v37 = SL.d(v37);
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

    // native EA: 0x46ef40106120  ((JJ)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method h(long arg0, long arg1) {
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

        if (SL.class == 0) {
            // goto LABEL_4;
        }
        if (SL.e == 0) {
            // goto LABEL_4;
        }
        v315 = SL.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SL.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (SL.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= SL.h.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((SL.h[0] == 0) || (v16 = SL.h[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = SL.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (SL.h[0] != 0) {
                v315 = SL.h[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.i == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.i.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].substring(v316);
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
        if (SL.class == 0) {
            // goto LABEL_4;
        }
        if (SL.f == 0) {
            // goto LABEL_4;
        }
        v315 = SL.f(v315);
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
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.i[0].substring(v316);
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
                if (SL.class == 0) {
                    // goto LABEL_4;
                }
                if (SL.f == 0) {
                    // goto LABEL_4;
                }
                v315 = SL.f(v315);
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
        if (SL.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (SL.c == 0) {
                // goto LABEL_4;
            }
            v315 = SL.c(&AbstractMap.SimpleImmutableEntry.i[0]);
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
            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.i[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(64031, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 64031, v105);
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
            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.i[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = SL.f(&0x10B29EE88A8BD);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.i[0].getInterfaces();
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
                            if (SL.class == 0) {
                                // goto LABEL_4;
                            }
                            if (SL.d == 0) {
                                // goto LABEL_4;
                            }
                            v315 = SL.d(v315);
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
                        if (SL.h == 0) {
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
                        if (SL.h == 0) {
                            // goto LABEL_289;
                        }
                        SL.h[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(64033, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 64033, v172);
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
                        if (((int)(NativeSupport.raw(64036, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 64036, v197);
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
                        if (SL.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = SL.h[0].getName();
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
                        if (SL.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = SL.h[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.i[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.i[0][0];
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
                                if (((int)(NativeSupport.raw(64037, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 64037, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.i[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.i[0].toString();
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
                        if (SL.class == 0) {
                            // goto LABEL_4;
                        }
                        if (SL.f == 0) {
                            // goto LABEL_4;
                        }
                        v315 = SL.f(&0x10B29EE88A8BD);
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
            if (SL.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.h == 0) {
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
        if (Class.h == 0) {
            // goto LABEL_289;
        }
        Class.h[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef40109640  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
    // lift confidence: low
    private static MethodHandle b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, long arg4, long arg5) {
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
        if (((int)v138) <= 199) {
            if ((((int)v138) != 72) && (((int)v138) != 107)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 235) || (((int)v138) == 200)) {
            // label LABEL_11:
            if (SL.class == 0) {
                // goto LABEL_22;
            }
            if (SL.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (SL.g == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, SL.class, SL.g, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (SL.h == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, SL.class, SL.h);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (SL.e == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, SL.class, SL.e, arg4);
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
                        case 72:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 200:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 235:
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
        if (SL.class == 0) {
            // goto LABEL_22;
        }
        if (SL.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, SL.class, SL.h, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (SL.h == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, SL.class, SL.h);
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
        if (SL.e == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, SL.class, SL.e, arg4);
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
                                if (v138 == 214) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 250) {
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
        if (((int)(NativeSupport.raw(64039, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 64039, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(64041, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 64041, v110);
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
        if (((int)(NativeSupport.raw(64042, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 64042, v113);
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

    // native EA: 0x46ef4010b460  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, Object[] arg4) {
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
                            v42 = SL.b(arg0);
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

    // native EA: 0x46ef4010bae0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite d(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (SL.class == 0) {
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
        if (SL.class == 0) {
            v30 = NativeSupport.raw(a1);
            // goto LABEL_20;
        }
        v81 = NativeSupport.raw(a1, aBxes);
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
        if (((int)(NativeSupport.raw(64032, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 64032, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(64034, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 64034, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(64035, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 64035, v79);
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
            super.<init>(v86, SL.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef4010cc90  (()V)
    // lift confidence: low
    private static void _3d635218dba351c27da58775ae74c796() {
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
            int v81;
            int v83;
            long v84;
            long v87;
            long v88;
            long v90;
            int v104;
            int v109;
            long v116;
            long v123;
            long v128;
            long v129;
            long v131;
            long v136;
            long v137;
            long v139;
            long v143;
            long v146;
            int v147;
            long v155;
            int v158;
            int v159;
            long v170;
            long v175;
            long v177;
            long v178;
            long v180;
            int v188;
            long v192;
            long v193;
            long v195;
            long v199;
            long v201;
            long v203;
            long v205;
            long v207;
            long v209;
            long v211;
            long v213;
            long v215;
            int v219;
            int v221;
            long v223;
            int v224;
            long v226;
            int v227;
            long v229;
            int v230;
            long v232;
            int v233;
            int v235;
            int v239;
            long v240;
            int v241;
            long v242;
            int v243;
            long v244;
            int v245;
            long v246;
            int v247;
            long v248;
            int v249;
            long v250;
            int v251;
            long v252;
            int v253;
            long v254;
            int v262;
            int v269;
            int v271;
            long v280;
            long v287;
            long v288;
            long v289;
            long v290;
            long v293;
            long v295;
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
            int v369;
            int v372;
            Object[] v373 = new Object[2];
            Object[] v375 = new Object[2];
            Object[] v377 = new Object[4];
            Object[] v379 = new Object[4];
            Object[] v380 = new Object[6];
            Object[] v381 = new Object[10];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v287 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v287 == 0) {
            // goto LABEL_302;
        }
        v287 = v287.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Dd == 0) {
            // goto LABEL_4;
        }
        v287 = odd.Dd(v287);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SL.class == 0) {
            // goto LABEL_4;
        }
        if (SL.a == 0) {
            // goto LABEL_4;
        }
        SL.a = v287;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v287 = 7;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v287 = new Object[(int)v287];
        if (v287 == 0) {
            // goto LABEL_4;
        }
        if (SL.h == 0) {
            // goto LABEL_4;
        }
        SL.h = v287;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v287 = 7;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v287 = new String[(int)v287];
        if (v287 == 0) {
            // goto LABEL_4;
        }
        if (SL.i == 0) {
            // goto LABEL_4;
        }
        SL.i = v287;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SL.a == 0) {
            // goto LABEL_4;
        }
        SL.a();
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
        v289.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_302;
        }
        super.<init>(v289);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SL.class == 0) {
            // goto LABEL_4;
        }
        if (SL.d == 0) {
            // goto LABEL_4;
        }
        SL.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SL.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = SL.a ^ 0x2D9EDDD3A667;
        if (((int)(NativeSupport.raw(64044, v320))) != 0) {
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
            v320 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v320);
            v31 = sub_46EF4360ED20(env, 64044, v51);
        }
        v287 = Cipher.getInstance(v31);
        v288 = (int)(((int)(v287 >>> 32)) >>> 32);
        v288 = 2;
        if (((int)(NativeSupport.raw(64045, v319))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v319 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v319);
            v36 = sub_46EF4360ED20(env, 64045, v54);
        }
        v289.m256i_i64[0] = v36;
        v289.m256i_i64[0] = SecretKeyFactory.getInstance(v289);
        v289.m256i_i32[2] = 8;
        v40 = new byte[8];
        v289.m256i_i64[1] = v40;
        if (v40 != 0) {
            v289.m256i_i64[2] = v40;
            v289.m256i_i32[6] = 0;
            v42 = HIBYTE(SL.a);
            v290 = (int)(((int)(v42 >>> 32)) >>> 32);
            v309 = (byte)v42;
            v290 = (byte)v42;
            if ((v289.m256i_i32[6] >= v40.length) || (v289.m256i_i32[6] < 0)) {
                // label LABEL_290:
                // goto LABEL_303;
            }
            NativeSupport.setByteArrayRegion(v40, v289.m256i_u32[6], 1, v290);
            while (1) {
                v289.m256i_i64[2] = v289.m256i_i64[1];
                v289.m256i_i32[6] = 1;
                v290 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v289.m256i_i64[1] == 0) {
                    break;
                }
                v58 = v289.m256i_i64[1].length;
                if ((v289.m256i_i32[6] >= v58) || (v289.m256i_i32[6] < 0)) {
                    // goto LABEL_290;
                }
                NativeSupport.setByteArrayRegion(v289.m256i_i64[1], v289.m256i_u32[6], 1, v290);
                if (0 >= 0xFF) {
                    v372 = *v289.m256i_i8;
                    *v289.m256i_i8 = v372;
                } else {
                    v56 = 0 + 1;
                }
                v289.m256i_i32[4] = ++v46;
                v289.m256i_i32[6] = 8;
                if (8 == 64) {
                    v289.m256i_i64[2] = new DESKeySpec();
                    if (v289.m256i_i64[2] != 0) {
                        *(v289.m256i_u64[2]) = *(v289.m256i_u64[1]);
                        v289.m256i_i64[1] = v289.m256i_i64[3];
                        v289.m256i_i64[2] = v289.m256i_i64[3];
                        v289.m256i_i64[3] = v289.m256i_i64[2];
                        if (v289.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v289.m256i_u64[3]);
                        if (v289.m256i_i64[0] == 0) {
                            break;
                        }
                        v289.m256i_i64[0] = v289.m256i_i64[0].generateSecret(v289.m256i_u64[1]);
                        v65 = new IvParameterSpec();
                        v289.m256i_i64[1] = v65;
                        if (v65 != 0) {
                            v289.m256i_i64[2] = v65;
                            v289.m256i_i32[6] = 8;
                            v289.m256i_i64[3] = new byte[8];
                            if (v289.m256i_i64[3] != 0) {
                                if (v289.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v289.m256i_u64[3]);
                                if (v287 == 0) {
                                    break;
                                }
                                v287.init(v288);
                                v287 = 2;
                                v72 = new String[(int)v287];
                                if (v72 != 0) {
                                    v287 = 0;
                                    if (((int)(NativeSupport.raw(64046, v318))) != 0) {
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
                                        v75 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v318 = v75.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v77 = NewGlobalRef(v318);
                                        v74 = sub_46EF4360ED20(env, 64046, v77);
                                    }
                                    v287 = sub_46EF4360F510(env, v74);
                                    v312 = v287;
                                    while (1) {
                                        v308 = v56;
                                        v311 = 0;
                                        v83 = (-1) + 1;
                                        v288 = (-1) + 1;
                                        v84 = (int)(((int)(v288 >>> 32)) >>> 32);
                                        v289.m256i_i32[2] = 16;
                                        v84 = (16 + (-1)) + 1;
                                        v289.m256i_i64[0] = v84;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v74 == 0) {
                                            // goto LABEL_302;
                                        }
                                        v287 = v74.substring(v288);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v288 = -1;
                                        if (((int)(NativeSupport.raw(64047, v317))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v88 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v317 = v88.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v90 = NewGlobalRef(v317);
                                            v87 = sub_46EF4360ED20(env, 64047, v90);
                                        }
                                        v289.m256i_i64[0] = v87;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.getBytes == 0) {
                                            break;
                                        }
                                        if (v287 == 0) {
                                            // goto LABEL_302;
                                        }
                                        v288 = v287.getBytes(v289);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v289.m256i_i64[0] = v288;
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v287 == 0) {
                                            // goto LABEL_302;
                                        }
                                        v288 = v287.doFinal(v289);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (SL.class == 0) {
                                            break;
                                        }
                                        if (SL.a == 0) {
                                            break;
                                        }
                                        v288 = SL.a(v288);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.intern == 0) {
                                            break;
                                        }
                                        if (v288 == 0) {
                                            // goto LABEL_302;
                                        }
                                        v288 = v288.intern();
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)v308) < 0xFF) {
                                            v104 = v308 + 1;
        }
                                        v295 = 0;
                                        v289.m256i_i32[0] = v311;
                                        v289.m256i_i64[0] = v288;
                                        if (v72 == 0) {
                                            // goto LABEL_302;
                                        }
                                        v72[(int)v311] = v288;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v287 = 16 + v83;
                                        v288 = __PAIR64__((int)(v287 >>> 32), v312);
                                        if ((16 + v83) >= ((int)v312)) {
                                            if (SL.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (SL.b == 0) {
                                                // goto LABEL_4;
                                            }
                                            SL.b = v72;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (ConcurrentHashMap.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v116 = new ConcurrentHashMap();
                                            if (v116 == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v116 == 0) {
                                                // goto LABEL_302;
                                            }
                                            super.<init>();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (SL.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (SL.c == 0) {
                                                // goto LABEL_4;
                                            }
                                            SL.c = v116;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (HashMap.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v123 = new HashMap();
                                            if (v123 == 0) {
                                                // goto LABEL_4;
                                            }
                                            v289.m256i_i32[0] = 13;
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v123 == 0) {
                                                // goto LABEL_302;
                                            }
                                            super.<init>(v289);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (SL.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (SL.g == 0) {
                                                // goto LABEL_4;
                                            }
                                            SL.g = v123;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(64048, v316))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v129 = NativeSupport.newString(stack);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v316 = v129.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v131 = NewGlobalRef(v316);
                                                v128 = sub_46EF4360ED20(env, 64048, v131);
                                            }
                                            if (Cipher.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (Cipher.getInstance == 0) {
                                                // goto LABEL_4;
                                            }
                                            v287 = Cipher.getInstance(v128);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v288 = (int)(((int)(v287 >>> 32)) >>> 32);
                                            v288 = 2;
                                            if (((int)(NativeSupport.raw(64049, v315))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v137 = NativeSupport.newString(&4522052);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v315 = v137.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v139 = NewGlobalRef(v315);
                                                v136 = sub_46EF4360ED20(env, 64049, v139);
                                            }
                                            v289.m256i_i64[0] = v136;
                                            if (SecretKeyFactory.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (SecretKeyFactory.getInstance == 0) {
                                                // goto LABEL_4;
                                            }
                                            v289.m256i_i64[0] = SecretKeyFactory.getInstance(v289);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v289.m256i_i32[2] = 8;
                                            v143 = new byte[8];
                                            v289.m256i_i64[1] = v143;
                                            if (v143 == 0) {
                                                // goto LABEL_4;
                                            }
                                            v289.m256i_i64[2] = v143;
                                            v289.m256i_i32[6] = 0;
                                            v290 = __PAIR64__((int)(v42 >>> 32), v309);
                                            if ((v289.m256i_i32[6] >= v143.length) || (v289.m256i_i32[6] < 0)) {
                                                // goto LABEL_290;
                                            }
                                            NativeSupport.setByteArrayRegion(v143, v289.m256i_u32[6], 1, v290);
                                            while (1) {
                                                v289.m256i_i64[2] = v289.m256i_i64[1];
                                                v295 = 1;
                                                v289.m256i_i32[6] = 1;
                                                v155 = ((long)(v30 << 8)) >> 56;
                                                v290 = (int)(((int)(v155 >>> 32)) >>> 32);
                                                v290 = (byte)v155;
                                                if (v289.m256i_i64[1] == 0) {
                                                    // goto LABEL_302;
                                                }
                                                v158 = v289.m256i_i64[1].length;
                                                if ((v289.m256i_i32[6] >= v158) || (v289.m256i_i32[6] < 0)) {
                                                    // goto LABEL_290;
                                                }
                                                NativeSupport.setByteArrayRegion(v289.m256i_i64[1], v289.m256i_u32[6], 1, v290);
                                                if (v295 >= 0xFF) {
                                                    v369 = *v289.m256i_i8;
                                                    *v289.m256i_i8 = v369;
                                                } else {
                                                    v159 = v295 + 1;
                                                }
                                                v147 = v295 + 1;
                                                v289.m256i_i32[4] = v295 + 1;
                                                v289.m256i_i32[6] = 8;
                                                v146 = 8 + 8;
                                                v293 = v159;
                                                if (v146 == 64) {
                                                    v289.m256i_i64[2] = new DESKeySpec();
                                                    if (v289.m256i_i64[2] != 0) {
                                                        *(v289.m256i_u64[2]) = *(v289.m256i_u64[1]);
                                                        v289.m256i_i64[1] = v289.m256i_i64[3];
                                                        v289.m256i_i64[2] = v289.m256i_i64[3];
                                                        v289.m256i_i64[3] = v289.m256i_i64[2];
                                                        if (v289.m256i_i64[2] == 0) {
                                                            // goto LABEL_302;
                                                        }
                                                        super.<init>(v289.m256i_u64[3]);
                                                        if (v289.m256i_i64[0] == 0) {
                                                            // goto LABEL_302;
                                                        }
                                                        v289.m256i_i64[0] = v289.m256i_i64[0].generateSecret(v289.m256i_u64[1]);
                                                        v170 = new IvParameterSpec();
                                                        v289.m256i_i64[1] = v170;
                                                        if (v170 != 0) {
                                                            v289.m256i_i64[2] = v170;
                                                            v289.m256i_i32[6] = 8;
                                                            v289.m256i_i64[3] = new byte[8];
                                                            if (v289.m256i_i64[3] != 0) {
                                                                if (v289.m256i_i64[2] == 0) {
                                                                    // goto LABEL_302;
                                                                }
                                                                super.<init>(v289.m256i_u64[3]);
                                                                if (v287 == 0) {
                                                                    // goto LABEL_302;
                                                                }
                                                                v287.init(v288);
                                                                v287 = 2;
                                                                v175 = new long[2];
                                                                if (v175 != 0) {
                                                                    v287 = 0;
                                                                    if (((int)(NativeSupport.raw(64050, v314))) != 0) {
                                                                    } else {
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        v178 = NativeSupport.newString(stack);
                                                                        if (String.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (self.intern == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v314 = v178.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v180 = NewGlobalRef(v314);
                                                                        v177 = sub_46EF4360ED20(env, 64050, v180);
                                                                    }
                                                                    v287 = sub_46EF4360F510(env, v177);
                                                                    v288 = 0;
                                                                    v289.m256i_i32[0] = 8;
                                                                    while (1) {
                                                                        v310 = 0;
                                                                        v309 = 8;
                                                                        if (self.substring == 0) {
                                                                            break;
                                                                        }
                                                                        if (v177 == 0) {
                                                                            // goto LABEL_302;
                                                                        }
                                                                        v287 = v177.substring(v288);
                                                                        if (NativeSupport.hasException()) {
                                                                            break;
                                                                        }
                                                                        if (((int)(NativeSupport.raw(64051, v313))) != 0) {
                                                                        } else {
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            v193 = NativeSupport.newString(stack);
                                                                            if (self.intern == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v313 = v193.intern();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v195 = NewGlobalRef(v313);
                                                                            v192 = sub_46EF4360ED20(env, 64051, v195);
                                                                        }
                                                                        if (self.getBytes == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (v287 == 0) {
                                                                            // goto LABEL_302;
                                                                        }
                                                                        v287 = v287.getBytes(v192);
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v288 = v310;
                                                                        v289.m256i_i64[0] = v287;
                                                                        v289.m256i_i32[2] = 0;
                                                                        if (v287 == 0) {
                                                                            // goto LABEL_302;
                                                                        }
                                                                        if (v289.m256i_i32[2] >= v287.length) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[2] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v199 = GetPrimitiveArrayCritical(v287, 0);
                                                                        v289.m256i_i32[0] = *(v199 + v289.m256i_i32[2]);
                                                                        ReleasePrimitiveArrayCritical(v287, v199, 2);
                                                                        v289.m256i_i64[0] = ((long)v289.m256i_u32[0]) << 56;
                                                                        v289.m256i_i64[1] = v287;
                                                                        v289.m256i_i32[4] = 1;
                                                                        if (v289.m256i_i32[4] >= v287.length) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[4] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v201 = GetPrimitiveArrayCritical(v287, 0);
                                                                        v289.m256i_i32[2] = *(v201 + v289.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v287, v201, 2);
                                                                        v289.m256i_i64[2] = 2;
                                                                        v289.m256i_i64[0] = ((long)v289.m256i_u8[8]) << 48;
                                                                        v289.m256i_i64[1] = v287;
                                                                        if (v289.m256i_i32[4] >= v287.length) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[4] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v203 = GetPrimitiveArrayCritical(v287, 0);
                                                                        v289.m256i_i32[2] = *(v203 + v289.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v287, v203, 2);
                                                                        v289.m256i_i64[2] = 3;
                                                                        v289.m256i_i64[0] = ((long)v289.m256i_u8[8]) << 40;
                                                                        v289.m256i_i64[1] = v287;
                                                                        if (v289.m256i_i32[4] >= v287.length) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[4] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v205 = GetPrimitiveArrayCritical(v287, 0);
                                                                        v289.m256i_i32[2] = *(v205 + v289.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v287, v205, 2);
                                                                        v289.m256i_i64[2] = 4;
                                                                        v289.m256i_i64[0] = ((long)v289.m256i_u8[8]) << 32;
                                                                        v289.m256i_i64[1] = v287;
                                                                        if (v289.m256i_i32[4] >= v287.length) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[4] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v207 = GetPrimitiveArrayCritical(v287, 0);
                                                                        v289.m256i_i32[2] = *(v207 + v289.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v287, v207, 2);
                                                                        v289.m256i_i64[2] = 5;
                                                                        v289.m256i_i64[0] = (int)(v289.m256i_i32[2] << 24);
                                                                        v289.m256i_i64[1] = v287;
                                                                        if (v289.m256i_i32[4] >= v287.length) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[4] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v209 = GetPrimitiveArrayCritical(v287, 0);
                                                                        v289.m256i_i32[2] = *(v209 + v289.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v287, v209, 2);
                                                                        v289.m256i_i64[2] = 6;
                                                                        v289.m256i_i64[0] = v289.m256i_u8[8] << 16;
                                                                        v289.m256i_i64[1] = v287;
                                                                        if (v289.m256i_i32[4] >= v287.length) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[4] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v211 = GetPrimitiveArrayCritical(v287, 0);
                                                                        v289.m256i_i32[2] = *(v211 + v289.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v287, v211, 2);
                                                                        v289.m256i_i64[2] = 7;
                                                                        v289.m256i_i64[0] = (int)(v289.m256i_i16[4] << 8);
                                                                        v289.m256i_i64[1] = v287;
                                                                        if ((v289.m256i_i32[4] >= v287.length) || (v289.m256i_i32[4] < 0)) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v213 = GetPrimitiveArrayCritical(v287, 0);
                                                                        v289.m256i_i32[2] = *(v213 + v289.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v287, v213, 2);
                                                                        v289.m256i_i64[0] = v289.m256i_u8[8];
                                                                        v289.m256i_i64[1] = 0xFFFFFFFF;
                                                                        *(v289.m256i_u64[1]) = *v289.m256i_i8;
                                                                        v289.m256i_i64[0] = v289.m256i_i64[2];
                                                                        v289.m256i_i32[2] = 8;
                                                                        v215 = new byte[8];
                                                                        v289.m256i_i64[1] = v215;
                                                                        if (v215 == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v289.m256i_i64[2] = v215;
                                                                        v289.m256i_i32[6] = 0;
                                                                        v290 = (int)(SHIBYTE(v289.m256i_u64[1]));
                                                                        if (v289.m256i_i32[6] >= v215.length) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v215, v289.m256i_u32[6], 1, v290, String.class);
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        v289.m256i_i32[6] = 1;
                                                                        v290 = (int)(SBYTE6(v289.m256i_u64[1]));
                                                                        v219 = v289.m256i_i64[1].length;
                                                                        if (v289.m256i_i32[6] >= v219) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v289.m256i_i64[1], v289.m256i_u32[6], 1, v290);
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        v289.m256i_i32[6] = 2;
                                                                        v290 = (int)(SBYTE5(v289.m256i_u64[1]));
                                                                        v221 = v289.m256i_i64[1].length;
                                                                        if (v289.m256i_i32[6] >= v221) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v289.m256i_i64[1], v289.m256i_u32[6], 1, v290);
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        v289.m256i_i32[6] = 3;
                                                                        v223 = (int)(v289.m256i_u64[1] >>> 32);
                                                                        v223 = SBYTE4(v289.m256i_u64[1]);
                                                                        v224 = v289.m256i_i64[1].length;
                                                                        if (v289.m256i_i32[6] >= v224) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v289.m256i_i64[1], v289.m256i_u32[6], 1, v223);
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        v289.m256i_i32[6] = 4;
                                                                        v226 = v289.m256i_u64[1] >> 24;
                                                                        v226 = SBYTE3(v289.m256i_u64[1]);
                                                                        v227 = v289.m256i_i64[1].length;
                                                                        if (v289.m256i_i32[6] >= v227) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v289.m256i_i64[1], v289.m256i_u32[6], 1, v226);
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        v289.m256i_i32[6] = 5;
                                                                        v229 = v289.m256i_u64[1] >> 16;
                                                                        v229 = SBYTE2(v289.m256i_u64[1]);
                                                                        v230 = v289.m256i_i64[1].length;
                                                                        if (v289.m256i_i32[6] >= v230) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v289.m256i_i64[1], v289.m256i_u32[6], 1, v229);
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        v289.m256i_i32[6] = 6;
                                                                        v232 = v289.m256i_u64[1] >> 8;
                                                                        v232 = SBYTE1(v289.m256i_u64[1]);
                                                                        v233 = v289.m256i_i64[1].length;
                                                                        if (v289.m256i_i32[6] >= v233) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v289.m256i_i64[1], v289.m256i_u32[6], 1, v232);
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        v289.m256i_i32[6] = 7;
                                                                        v290 = (int)(((int)(v289.m256i_u64[1] >>> 32)) >>> 32);
                                                                        v290 = (byte)v289.m256i_u64[1];
                                                                        v235 = v289.m256i_i64[1].length;
                                                                        if ((v289.m256i_i32[6] >= v235) || (v289.m256i_i32[6] < 0)) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v289.m256i_i64[1], v289.m256i_u32[6], 1, v290);
                                                                        v289.m256i_i64[1] = v287;
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        if (Cipher.class == 0) {
                                                                            break;
                                                                        }
                                                                        if (self.doFinal == 0) {
                                                                            break;
                                                                        }
                                                                        if (v289.m256i_i64[1] == 0) {
                                                                            // goto LABEL_302;
                                                                        }
                                                                        v289.m256i_i64[1] = v289.m256i_i64[1].doFinal(v289.m256i_u64[2]);
                                                                        if (NativeSupport.hasException()) {
                                                                            break;
                                                                        }
                                                                        v289.m256i_i32[4] = 0;
                                                                        if (v289.m256i_i64[1] == 0) {
                                                                            // goto LABEL_302;
                                                                        }
                                                                        v239 = v289.m256i_i64[1].length;
                                                                        if (v289.m256i_i32[4] >= v239) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[4] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v240 = GetPrimitiveArrayCritical(v289.m256i_i64[1], 0);
                                                                        v289.m256i_i32[2] = *(v240 + v289.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v289.m256i_i64[1], v240, 2);
                                                                        v289.m256i_i64[1] = ((long)v289.m256i_u32[2]) << 56;
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        v289.m256i_i32[6] = 1;
                                                                        v241 = v289.m256i_i64[1].length;
                                                                        if (v289.m256i_i32[6] >= v241) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v242 = GetPrimitiveArrayCritical(v289.m256i_i64[1], 0);
                                                                        v289.m256i_i32[4] = *(v242 + v289.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v289.m256i_i64[1], v242, 2);
                                                                        v289.m256i_i64[3] = 2;
                                                                        v289.m256i_i64[1] = ((long)v289.m256i_u8[16]) << 48;
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        v243 = v289.m256i_i64[1].length;
                                                                        if (v289.m256i_i32[6] >= v243) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v244 = GetPrimitiveArrayCritical(v289.m256i_i64[1], 0);
                                                                        v289.m256i_i32[4] = *(v244 + v289.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v289.m256i_i64[1], v244, 2);
                                                                        v289.m256i_i64[3] = 3;
                                                                        v289.m256i_i64[1] = ((long)v289.m256i_u8[16]) << 40;
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        v245 = v289.m256i_i64[1].length;
                                                                        if (v289.m256i_i32[6] >= v245) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v246 = GetPrimitiveArrayCritical(v289.m256i_i64[1], 0);
                                                                        v289.m256i_i32[4] = *(v246 + v289.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v289.m256i_i64[1], v246, 2);
                                                                        v289.m256i_i64[3] = 4;
                                                                        v289.m256i_i64[1] = ((long)v289.m256i_u8[16]) << 32;
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        v247 = v289.m256i_i64[1].length;
                                                                        if (v289.m256i_i32[6] >= v247) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v248 = GetPrimitiveArrayCritical(v289.m256i_i64[1], 0);
                                                                        v289.m256i_i32[4] = *(v248 + v289.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v289.m256i_i64[1], v248, 2);
                                                                        v289.m256i_i64[3] = 5;
                                                                        v289.m256i_i64[1] = (int)(v289.m256i_i32[4] << 24);
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        v249 = v289.m256i_i64[1].length;
                                                                        if (v289.m256i_i32[6] >= v249) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v250 = GetPrimitiveArrayCritical(v289.m256i_i64[1], 0);
                                                                        v289.m256i_i32[4] = *(v250 + v289.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v289.m256i_i64[1], v250, 2);
                                                                        v289.m256i_i64[3] = 6;
                                                                        v289.m256i_i64[1] = v289.m256i_u8[16] << 16;
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        v251 = v289.m256i_i64[1].length;
                                                                        if (v289.m256i_i32[6] >= v251) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v252 = GetPrimitiveArrayCritical(v289.m256i_i64[1], 0);
                                                                        v289.m256i_i32[4] = *(v252 + v289.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v289.m256i_i64[1], v252, 2);
                                                                        v289.m256i_i64[3] = 7;
                                                                        v289.m256i_i64[1] = (int)(v289.m256i_i16[8] << 8);
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        v253 = v289.m256i_i64[1].length;
                                                                        if ((v289.m256i_i32[6] >= v253) || (v289.m256i_i32[6] < 0)) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v254 = GetPrimitiveArrayCritical(v289.m256i_i64[1], 0);
                                                                        v289.m256i_i32[4] = *(v254 + v289.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v289.m256i_i64[1], v254, 2);
                                                                        v289.m256i_i64[3] = 255;
                                                                        v289.m256i_i64[1] = v289.m256i_u8[16];
                                                                        *(v289.m256i_u64[1]) = *v289.m256i_i8;
                                                                        v289.m256i_i64[0] = v289.m256i_i64[2];
                                                                        if (v293 < 0xFF) {
                                                                            v262 = v293 + 1;
        }
                                                                        if (v175 == 0) {
                                                                            // goto LABEL_302;
                                                                        }
                                                                        if ((((int)v288) >= v175.length) || (((int)v288) < 0)) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        SetLongArrayRegion(v175, (int)v288, 1, v289.m256i_i64[0], Cipher.class);
                                                                        v287 = v309;
                                                                        v288 = v287;
                                                                        if (((int)v309) >= v287) {
                                                                            SL.e = v175;
                                                                            v280 = new ConcurrentHashMap();
                                                                            if (v280 != 0) {
                                                                                if (v280 == 0) {
                                                                                    // goto LABEL_302;
                                                                                }
                                                                                super.<init>();
                                                                                SL.f = v280;
                                                                            }
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (0 == 255) {
                                                                        } else {
                                                                            v269 = 0 + 1;
                                                                        }
                                                                        v288 = v309;
                                                                        v271 = v309 + 8;
                                                                        v289.m256i_i32[0] = v309 + 8;
                                                                        v188 = v310 + 1;
                                                                        if (String.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    // goto LABEL_4;
                                                }
                                            }
                                        }
                                        v288 = 16 + v83;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.charAt == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v74 == 0) {
                                            // goto LABEL_302;
                                        }
                                        v287 = v74.charAt(v288);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)v74) == 255) {
                                        } else {
                                            v109 = v74 + 1;
                                        }
                                        v81 = v289.m256i_i64[1] + 1;
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_302:
            // label LABEL_303:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
