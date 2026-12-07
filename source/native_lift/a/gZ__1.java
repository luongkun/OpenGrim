package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/gZ
public class gZ {

    private int q; // I
    private String A; // Ljava/lang/String;
    private CharSequence f; // Ljava/lang/CharSequence;
    private AY R; // La/AY;
    private rK r; // La/rK;
    private int H; // I
    private LM x; // La/LM;
    private LM k; // La/LM;
    private boolean s; // Z
    private int h; // I
    private double V; // D
    private double g; // D
    private String z; // Ljava/lang/String;
    private String b; // Ljava/lang/String;
    private static long a; // J
    private static String[] c; // [Ljava/lang/String;
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static Object[] i; // [Ljava/lang/Object;
    private static String[] j; // [Ljava/lang/String;

    public gZ(int arg0, String arg1, AY arg2, rK arg3, int arg4, LM arg5, LM arg6, long arg7) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef393e34c0  (()I)
    // lift confidence: high
    public int U() {
            return self.q;
    }

    // native EA: 0x46ef393e33c0  (()Ljava/lang/String;)
    // lift confidence: high
    public String i() {
            return self.A;
    }

    // native EA: 0x46ef393e35c0  (()Ljava/lang/CharSequence;)
    // lift confidence: high
    public CharSequence a() {
            return self.f;
    }

    // native EA: 0x46ef393e36c0  (()La/LM;)
    // lift confidence: high
    public LM s() {
            return self.x;
    }

    // native EA: 0x46ef393e37c0  (([Ljava/lang/Object;)La/LM;)
    // lift confidence: high
     LM G(Object[] arg0) {
            return self.k;
    }

    // native EA: 0x46ef393e38c0  (()Z)
    // lift confidence: low
    public boolean d() {
            long v8;
            long v13;
            long v14;
            long v18;
            long v25;
            long v26;
            long v32;
            long v33;
            long v37;
            long v40;
            long v42;
            long v49;
            long v54;
            long v60;
            long v63;
            long v65;
            long v71;
            long v73;
            long v75;
            long v78;
            long v79;
            long v85;
            long v86;
            long v90;
            long v92;
            long v93;
            long v99;
            long v100;
            long v101;
            byte v105;
            long v107;
            long v109;
            long v115;
            long v117;
            long v123;
            long v125;
            long v131;
            long v135;
            long v137;
            long v143;
            long v145;
            long v147;
            long v153;
            long v154;
            long v158;
            long v160;
            long v162;
            long v169;
            long v174;
            long v177;
            long v185;
            long v187;
            long v193;
            long v195;
            long v198;
            long v202;
            long v204;
            long v209;
            long v210;
            long v215;
            long v217;
            long v221;
            long v222;
            long v272;
            long v274;
            long v280;
            long v286;
            long v292;
            long v293;
            long v294;

        if (((int)(NativeSupport.raw(50054, v292))) == 0) {
            v40 = Object.lookup();
            return false;
            v42 = new Class[3];
            v42[0] = MethodHandles.Lookup.class;
            v42[1] = String.class;
            v42[2] = MethodType.class;
            v49 = MethodType.methodType();
            v293 = v40.findStatic();
            return false;
            v54 = new Class[2];
            v60 = GetStaticObjectField(Long.class);
            v54[0] = v60;
            v54[1] = Long.TYPE;
            v63 = MethodType.methodType();
            v65 = new Object[3];
            v65[0] = v40;
            v65[1] = "Z";
            v65[2] = v63;
            v292 = InternalUtil.invokeMethodHandle();
            v292 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v292);
            v292 = sub_46EF4360ED20(a1, 50054, v71);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        if (v18 == 0) {
            // goto LABEL_23;
        }
        if ((self.R == 0) || ((self.R instanceof bu) == 0)) {
            return false;
        }
        // label LABEL_23:
        if ((self.R instanceof bu) == 0) {
            // goto LABEL_84;
        }
        if (((int)(NativeSupport.raw(50059, v292))) != 0) {
            // label LABEL_26:
            v25 = env;
            v26 = NativeSupport.raw(a1, 3, Object.class, 0);
            v26[0] = self.R;
            v32 = Long.valueOf();
            v26[1] = v32;
            v33 = Long.valueOf();
            v26[2] = v33;
            v37 = InternalUtil.invokeSpread();
            v37.booleanValue();
            return false;
            // goto LABEL_89;
            // goto LABEL_123;
        }
        // label LABEL_89:
        v100 = NativeSupport.exceptionOccurred();
        // goto LABEL_124;
        v25 = env;
        v109 = NativeSupport.raw(a1, 3, Class.class, 0);
        v25 = env;
        NativeSupport.raw(a1, v109, 0, MethodHandles.Lookup.class);
        v25 = env;
        NativeSupport.raw(a1, v109, 1, String.class);
        v25 = env;
        NativeSupport.raw(a1, v109, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_89;
        }
        v115 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        // goto LABEL_89;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_89;
        }
        v117 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, aBxes);
            v99.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            if (Boolean.class == 0) {
                // goto LABEL_89;
            }
            v123 = env;
            v294 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v25 = env;
            if (Class.class == 0) {
                // goto LABEL_123;
            }
            v125 = NativeSupport.raw(a1, 3, Class.class, 0);
            v25 = env;
            if (Object.class == 0) {
                // goto LABEL_123;
            }
            NativeSupport.raw(a1, v125, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_89;
            }
            v123 = env;
            v131 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v125[1] = v131;
            v125[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_89;
            }
            v135 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            v25 = env;
            v137 = NativeSupport.raw(a1, 3, Object.class, 0, v125, v115);
            v137[0] = v99;
            v137[1] = "P";
            v137[2] = v135;
            v292 = InternalUtil.invokeMethodHandle();
            v292 = InternalUtil.spreadOf();
            v143 = NewGlobalRef(v292);
            v292 = sub_46EF4360ED20(a1, 50059, v143);
            // goto LABEL_26;
            // goto LABEL_89;
            // goto LABEL_123;
            v100 = NativeSupport.raw(a1);
        } else {
            v100 = NativeSupport.raw(a1);
        }
        // label LABEL_124:
        v145 = env;
        if ((NativeSupport.raw(a1, v100, Pl.class)) != 0) {
            if (((int)(NativeSupport.raw(50060, v292))) == 0) {
                v160 = Object.lookup();
                return false;
                v162 = new Class[3];
                v162[0] = MethodHandles.Lookup.class;
                v162[1] = String.class;
                v162[2] = MethodType.class;
                v169 = MethodType.methodType();
                return false;
                v160.findStatic();
                return false;
                v174 = new Class[3];
                v177 = env;
                NativeSupport.raw(a1, v174, 0, Object.class);
                v174[1] = Long.TYPE;
                v174[2] = Long.TYPE;
                v185 = MethodType.methodType();
                v187 = new Object[3];
                v187[0] = v160;
                v187[1] = "Z";
                v187[2] = v185;
                v292 = InternalUtil.invokeMethodHandle();
                v292 = InternalUtil.spreadOf();
                v193 = NewGlobalRef(v292);
                v292 = sub_46EF4360ED20(a1, 50060, v193);
            }
            v147 = new Object[3];
            v147[0] = v100;
            v153 = Long.valueOf();
            v147[1] = v153;
            v154 = Long.valueOf();
            v147[2] = v154;
            v158 = InternalUtil.invokeSpread();
            if (v158 == 0) {
                // label LABEL_234:
                // label LABEL_84:
                return false;
            }
            // label LABEL_200:
            Throw(v158);
            return false;
        }
        // goto LABEL_202;
        // label LABEL_201:
        NativeSupport.raw(a1);
        // goto LABEL_202;
        // label LABEL_123:
        v100 = NativeSupport.raw(a1);
        // goto LABEL_124;
        v73 = NativeSupport.exceptionOccurred();
        v75 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_202;
        }
        if ((NativeSupport.raw(a1, v73, Pl.class)) == 0) {
            v101 = env;
            // label LABEL_92:
            v105 = NativeSupport.raw(a1, v73, Pl.class);
            // goto LABEL_188;
        }
        if (((int)(NativeSupport.raw(50056, v292))) != 0) {
            // goto LABEL_72;
        }
        if (Object.class == 0) {
            // goto LABEL_96;
        }
        if (lookup == 0) {
            // goto LABEL_96;
        }
        v107 = Object.lookup();
        // goto LABEL_96;
        v78 = env;
        if (Class.class == 0) {
            // goto LABEL_185;
        }
        v195 = NativeSupport.raw(a1, 3, Class.class, 0);
        v78 = env;
        // label LABEL_185:
        v93 = NativeSupport.raw(a1);
        // goto LABEL_186;
        NativeSupport.raw(a1, v195, 2, v198);
        if (methodType == 0) {
            // goto LABEL_96;
        }
        v202 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_96;
        }
        // goto LABEL_96;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_96;
        }
        v204 = env;
        if (self.findStatic == 0) {
            v93 = NativeSupport.raw(a1);
            // goto LABEL_186;
        }
        v286 = NativeSupport.raw(a1, aBxes);
        v107.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_96;
        }
        if (Pl.class == 0) {
            v158 = NativeSupport.exceptionOccurred();
            // goto LABEL_200;
        }
        v209 = env;
        v210 = NativeSupport.raw(a1, 3, Class.class, 0, v286, v202, MethodHandles.Lookup.class, v292);
        v209 = env;
        NativeSupport.raw(a1, v210, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_184;
        }
        v215 = env;
        if (Long.TYPE == 0) {
            v222 = NativeSupport.raw(a1);
            // goto LABEL_251;
        }
        v217 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v210[1] = v217;
        v210[2] = Long.TYPE;
        // label LABEL_184:
        // label LABEL_251:
        v101 = env;
        // goto LABEL_92;
        v209 = env;
        v274 = NativeSupport.raw(a1, 3, Object.class, 0, v210);
        v274[0] = v107;
        v274[1] = "Z";
        v274[2] = v221;
        v292 = InternalUtil.invokeMethodHandle();
        v292 = InternalUtil.spreadOf();
        v280 = NewGlobalRef(v292);
        v292 = sub_46EF4360ED20(a1, 50056, v280);
        // label LABEL_72:
        v78 = env;
        v79 = NativeSupport.raw(a1, 3, Object.class, 0);
        v79[0] = v222;
        v85 = Long.valueOf();
        v79[1] = v85;
        v86 = Long.valueOf();
        v79[2] = v86;
        v90 = InternalUtil.invokeSpread();
        v92 = env;
        if ((NativeSupport.raw(a1)) == 0) {
            if (v90 != 0) {
                Throw(v90);
            } else {
                v272 = env;
                if (NullPointerException.class == 0) {
                    v93 = NativeSupport.raw(a1);
                    // goto LABEL_186;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_96:
        v93 = NativeSupport.exceptionOccurred();
        // goto LABEL_186;
        // goto LABEL_185;
        // goto LABEL_184;
        v222 = NativeSupport.raw(a1);
        // goto LABEL_251;
    }

    // native EA: 0x46ef393e6950  (()I)
    // lift confidence: high
    public int g() {
            return self.H;
    }

    // native EA: 0x46ef393e6a50  (()Z)
    // lift confidence: low
    public boolean a() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v27;
            long v28;
            long v32;
            long v40;
            long v42;
            long v49;
            long v57;
            long v66;
            long v68;
            long v74;
            long v78;
            long v80;
            long v87;
            long v92;
            long v98;
            long v101;
            long v103;
            long v109;
            long v112;
            long v113;
            long v116;
            long v119;
            long v120;
            long v126;
            long v127;
            long v131;
            byte v132;
            long v134;
            long v135;
            long v141;
            long v149;
            long v153;
            long v158;
            long v160;
            long v164;
            long v166;
            long v172;
            long v174;
            long v177;
            long v181;
            long v183;
            long v188;
            long v189;
            long v194;
            long v196;
            long v199;
            long v200;
            long v202;
            long v204;
            long v209;
            long v210;
            long v214;
            long v215;
            long v218;
            long v220;
            long v227;
            long v232;
            long v241;
            long v243;
            long v249;
            long v252;
            long v257;
            long v258;
            long v262;
            byte v264;
            long v268;
            long v270;
            long v277;
            long v284;
            long v292;
            long v293;
            long v299;
            long v305;
            long v310;
            long v311;
            long v315;
            long v319;
            long v321;
            long v323;
            long v330;
            long v338;
            long v347;
            long v349;
            long v356;
            long v362;
            long v367;
            long v376;
            long v377;
            long v378;
            long v380;
            long v383;

        v7 = gZ.a ^ 0x69F76FEAD915;
        if (((int)(NativeSupport.raw(50055, v376))) == 0) {
            v78 = Object.lookup();
            return false;
            v80 = new Class[3];
            v80[0] = MethodHandles.Lookup.class;
            v80[1] = String.class;
            v80[2] = MethodType.class;
            v87 = MethodType.methodType();
            v380 = v78.findStatic();
            return false;
            v92 = new Class[2];
            v98 = GetStaticObjectField(Long.class);
            v92[0] = v98;
            v92[1] = Long.TYPE;
            v101 = MethodType.methodType();
            v103 = new Object[3];
            v103[0] = v78;
            v103[1] = "Z";
            v103[2] = v101;
            v376 = InternalUtil.invokeMethodHandle();
            v376 = InternalUtil.spreadOf();
            v109 = NewGlobalRef(v376);
            v376 = sub_46EF4360ED20(a1, 50055, v109);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (self == 0) {
        }
        if (v19 == 0) {
            // goto LABEL_225;
        }
        v378 = 0;
        if (((int)(NativeSupport.raw(50057, v376))) != 0) {
            // goto LABEL_24;
        }
        if (Object.class == 0) {
            // goto LABEL_103;
        }
        if (lookup == 0) {
            // goto LABEL_103;
        }
        v112 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_103;
        }
        if (AQ.class == 0) {
            // goto LABEL_103;
        }
        if (AU.class == 0) {
            // goto LABEL_103;
        }
        // goto LABEL_103;
        v27 = env;
        if (Class.class == 0) {
            // goto LABEL_156;
        }
        v141 = NativeSupport.raw(a1, 4, Class.class, 0);
        v27 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_156;
        }
        NativeSupport.raw(a1, v141, 0, MethodHandles.Lookup.class);
        v27 = env;
        if (String.class == 0) {
            // goto LABEL_156;
        }
        NativeSupport.raw(a1, v141, 1, String.class);
        v27 = env;
        if (MethodType.class == 0) {
            // goto LABEL_156;
        }
        NativeSupport.raw(a1, v141, 2, MethodType.class);
        v27 = env;
        if (Object[].class == 0) {
            // goto LABEL_156;
        }
        NativeSupport.raw(a1, v141, 3, Object[].class);
        if (MethodType.class == 0) {
            // goto LABEL_103;
        }
        if (MethodType.methodType == 0) {
            // goto LABEL_103;
        }
        v149 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_103;
        }
        if (SwitchBootstraps.class == 0) {
            // goto LABEL_103;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_103;
        }
        v153 = env;
        if (self.findStatic == 0) {
            v113 = NativeSupport.raw(a1);
            // goto LABEL_104;
        }
        NativeSupport.raw(a1, "typeSwitch");
        v112.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_103;
        }
        if (Integer.class == 0) {
            // goto LABEL_103;
        }
        v158 = env;
        if (Integer.TYPE == 0) {
            v113 = NativeSupport.raw(a1);
            // label LABEL_104:
            v116 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v113, Pl.class)) == 0) {
                    v132 = v113 instanceof Pl;
                    // label LABEL_179:
                    if (v132 != 0) {
                        // label LABEL_181:
                        if (((int)(NativeSupport.raw(50064, v376))) == 0) {
                            v218 = Object.lookup();
                            return false;
                            v220 = new Class[3];
                            v220[0] = MethodHandles.Lookup.class;
                            v220[1] = String.class;
                            v220[2] = MethodType.class;
                            v227 = MethodType.methodType();
                            return false;
                            v218.findStatic();
                            return false;
                            v232 = new Class[3];
                            v232[0] = Object.class;
                            v232[1] = Long.TYPE;
                            v232[2] = Long.TYPE;
                            v241 = MethodType.methodType();
                            v243 = new Object[3];
                            v243[0] = v218;
                            v243[1] = "Z";
                            v243[2] = v241;
                            v376 = InternalUtil.invokeMethodHandle();
                            v376 = InternalUtil.spreadOf();
                            v249 = NewGlobalRef(v376);
                            v376 = sub_46EF4360ED20(a1, 50064, v249);
                        }
                        v204 = new Object[3];
                        v204[0] = v113;
                        v209 = Long.valueOf();
                        v204[1] = v209;
                        v210 = Long.valueOf();
                        v204[2] = v210;
                        v214 = InternalUtil.invokeSpread();
                        if (v214 == 0) {
                            // goto LABEL_269;
                        }
                        v215 = env;
                        // label LABEL_223:
                        NativeSupport.raw(a1);
                        return false;
                    }
                    // label LABEL_222:
                    v215 = env;
                    // goto LABEL_223;
                }
                if (((int)(NativeSupport.raw(50063, v376))) != 0) {
                    // label LABEL_107:
                    v119 = env;
                    v120 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v120[0] = v113;
                    v126 = Long.valueOf();
                    v120[1] = v126;
                    v127 = Long.valueOf();
                    v120[2] = v127;
                    v131 = InternalUtil.invokeSpread();
                    if (v131 != 0) {
                        Throw();
                    } else {
                        v319 = env;
                        if (NullPointerException.class == 0) {
                            v135 = NativeSupport.raw(a1);
                            // goto LABEL_177;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_126;
                    // goto LABEL_176;
                }
                // label LABEL_126:
                v135 = NativeSupport.exceptionOccurred();
                // label LABEL_177:
                v202 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_222;
                }
                v132 = NativeSupport.raw(a1, v135, Pl.class);
                // goto LABEL_179;
                v119 = env;
                if (Class.class == 0) {
                    // goto LABEL_176;
                }
                v174 = NativeSupport.raw(a1, 3, Class.class, 0);
                v119 = env;
                // label LABEL_176:
                v135 = NativeSupport.raw(a1);
                // goto LABEL_177;
                NativeSupport.raw(a1, v174, 2, v177);
                if (methodType == 0) {
                    // goto LABEL_126;
                }
                v181 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_126;
                }
                // goto LABEL_126;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_126;
                }
                v183 = env;
                if (self.findStatic == 0) {
                    v135 = NativeSupport.raw(a1);
                    // goto LABEL_177;
                }
                v367 = NativeSupport.raw(a1, aBxes);
                v134.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_126;
                }
                v188 = env;
                v189 = NativeSupport.raw(a1, 3, Class.class, 0, v367, v181, MethodHandles.Lookup.class);
                v188 = env;
                NativeSupport.raw(a1, v189, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_175;
                }
                v194 = env;
                if (Long.TYPE == 0) {
                    v200 = NativeSupport.raw(a1);
                    // goto LABEL_338;
                }
                v196 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v189[1] = v196;
                v189[2] = Long.TYPE;
                // label LABEL_175:
                // label LABEL_338:
                if ((v200 instanceof Pl) == 0) {
                    v215 = env;
                    // goto LABEL_223;
                }
                // goto LABEL_181;
                v188 = env;
                v356 = NativeSupport.raw(a1, 3, Object.class, 0, v189);
                v356[0] = v134;
                v356[1] = "Z";
                v356[2] = v199;
                v376 = InternalUtil.invokeMethodHandle();
                v376 = InternalUtil.spreadOf();
                v362 = NewGlobalRef(v376);
                v376 = sub_46EF4360ED20(a1, 50063, v362);
                // goto LABEL_107;
                // goto LABEL_175;
                v200 = NativeSupport.raw(a1);
                // goto LABEL_338;
                NativeSupport.exceptionOccurred();
            } else {
                NativeSupport.raw(a1);
            }
            // goto LABEL_222;
        }
        v383 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v27 = env;
        if (Class.class == 0) {
            // goto LABEL_156;
        }
        v160 = NativeSupport.raw(a1, 2, Class.class, 0);
        v27 = env;
        if (AY.class == 0) {
            // goto LABEL_156;
        }
        NativeSupport.raw(a1, v160, 0, AY.class);
        v160[1] = Integer.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_103;
        }
        v164 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_103;
        }
        v27 = env;
        if (Object.class == 0) {
            // goto LABEL_156;
        }
        v166 = NativeSupport.raw(a1, 6, Object.class, 0, v160, v149);
        v166[0] = v112;
        v166[1] = "typeSwitch";
        v166[2] = v164;
        v166[3] = AQ.class;
        v166[4] = AU.class;
        v166[5] = Pl.class;
        if (InternalUtil.class == 0) {
            // goto LABEL_103;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_103;
        }
        v376 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_103;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_103;
        }
        v376 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_103;
        }
        v172 = NewGlobalRef(v376);
        v376 = sub_46EF4360ED20(a1, 50057, v172);
        // label LABEL_24:
        v27 = env;
        if (Object.class == 0) {
            // label LABEL_156:
            v113 = NativeSupport.raw(a1);
            // goto LABEL_104;
        }
        v28 = NativeSupport.raw(a1, 2, Object.class, 0);
        v28[0] = v200;
        if (Integer.class == 0) {
            // goto LABEL_103;
        }
        if (Integer.class == 0) {
            // goto LABEL_103;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_103;
        }
        v32 = Integer.valueOf();
        v28[1] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_103;
        }
        // label LABEL_103:
        v113 = NativeSupport.exceptionOccurred();
        // goto LABEL_104;
        if (((int)v200) == 0) {
            // label LABEL_225:
            if ((self.R instanceof AQ) == 0) {
                // label LABEL_284:
                // label LABEL_285:
                // label LABEL_286:
                // goto LABEL_287;
            }
            if (((int)(NativeSupport.raw(50065, v376))) == 0) {
                v268 = Object.lookup();
                return false;
                v270 = new Class[3];
                v270[0] = MethodHandles.Lookup.class;
                v270[1] = String.class;
                v270[2] = MethodType.class;
                v277 = MethodType.methodType();
                return false;
                v268.findStatic();
                v284 = new Class[3];
                v284[0] = Object.class;
                v284[1] = Long.TYPE;
                v284[2] = Long.TYPE;
                v292 = MethodType.methodType();
                v293 = new Object[3];
                v293[0] = v268;
                v293[1] = "P";
                v293[2] = v292;
                v376 = InternalUtil.invokeMethodHandle();
                v376 = InternalUtil.spreadOf();
                v299 = NewGlobalRef(v376);
                v376 = sub_46EF4360ED20(a1, 50065, v299);
            }
            v252 = new Object[3];
            v252[0] = self.R;
            v257 = Long.valueOf();
            v252[1] = v257;
            v258 = Long.valueOf();
            v252[2] = v258;
            v262 = InternalUtil.invokeSpread();
            v264 = v262 instanceof Boolean;
            if (v264 == 0) {
                // goto LABEL_285;
            }
            if (v262 != 0) {
                v377 = (int)(v262.booleanValue());
                return false;
            }
            // label LABEL_269:
            // goto LABEL_286;
        }
        if (((int)v377) == 1) {
            if ((self.R instanceof AU) != 0) {
                if (((int)(NativeSupport.raw(50066, v376))) == 0) {
                    v321 = Object.lookup();
                    return false;
                    v323 = new Class[3];
                    v323[0] = MethodHandles.Lookup.class;
                    v323[1] = String.class;
                    v323[2] = MethodType.class;
                    v330 = MethodType.methodType();
                    return false;
                    v321.findStatic();
                    v338 = new Class[3];
                    v338[0] = Object.class;
                    v338[1] = Long.TYPE;
                    v338[2] = Long.TYPE;
                    v347 = MethodType.methodType();
                    v349 = new Object[3];
                    v349[0] = v321;
                    v349[1] = "P";
                    v349[2] = v347;
                    v376 = InternalUtil.invokeMethodHandle();
                    v376 = InternalUtil.spreadOf();
                    v74 = NewGlobalRef(v376);
                    // goto LABEL_327;
                }
                // label LABEL_273:
                v305 = new Object[3];
                v305[0] = self.R;
                v310 = Long.valueOf();
                v305[1] = v310;
                v311 = Long.valueOf();
                v305[2] = v311;
                v315 = InternalUtil.invokeSpread();
                v377 = (int)(v315.booleanValue());
                return false;
            }
            // goto LABEL_284;
        }
        if (((int)v377) != 2) {
            v377 = 0;
            return false;
        }
        if ((self.R instanceof AO) != 0) {
            if (((int)(NativeSupport.raw(50068, v376))) == 0) {
                v40 = Object.lookup();
                return false;
                v42 = new Class[3];
                v42[0] = MethodHandles.Lookup.class;
                v42[1] = String.class;
                v42[2] = MethodType.class;
                v49 = MethodType.methodType();
                return false;
                v40.findStatic();
                v57 = new Class[3];
                v57[0] = Object.class;
                v57[1] = Long.TYPE;
                v57[2] = Long.TYPE;
                v66 = MethodType.methodType();
                v68 = new Object[3];
                v68[0] = v40;
                v68[1] = "P";
                v68[2] = v66;
                v376 = InternalUtil.invokeMethodHandle();
                v376 = InternalUtil.spreadOf();
                v74 = NewGlobalRef(v376);
                // label LABEL_327:
                v376 = sub_46EF4360ED20(a1, 50068, v74);
                // goto LABEL_273;
            }
            // goto LABEL_273;
        }
        // label LABEL_287:
    }

    // native EA: 0x46ef393eaca0  (()Ljava/lang/CharSequence;)
    // lift confidence: low
    public CharSequence G() {
        // assembly fallback; JNI calls observed: AllocObject x1, CallObjectMethodA x1, CallStaticObjectMethodA x1, ExceptionCheck x167, ExceptionClear x20, ExceptionOccurred x36, GetObjectField x1, GetStaticLongField x1, GetStaticObjectField x33, IsInstanceOf x20, NewGlobalRef x17, NewObjectArray x63, NewString x1, NewStringUTF x32, PopLocalFrame x2, SetObjectArrayElement x186, Throw x9, ThrowNew x8
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef393f4b00  (()Z)
    // lift confidence: high
    public boolean V() {
        if ((self.R != 0) && (AU.class != 0)) {
            self.R instanceof AU;
        }
            return self.R instanceof AU;
    }

    // native EA: 0x46ef393f4c40  (()F)
    // lift confidence: low
    public float Z() {
            long v8;
            long v13;
            long v14;
            long v18;
            long v25;
            long v31;
            long v32;
            long v36;
            long v39;
            long v41;
            long v48;
            long v53;
            long v59;
            long v62;
            long v64;
            long v70;
            long v72;
            long v74;
            long v77;
            long v78;
            long v84;
            long v85;
            long v89;
            long v91;
            long v92;
            long v98;
            long v100;
            long v107;
            long v115;
            long v118;
            long v127;
            long v129;
            long v135;
            long v136;
            byte v140;
            long v142;
            long v144;
            long v147;
            long v151;
            long v153;
            long v158;
            long v159;
            long v164;
            long v166;
            long v170;
            long v171;
            long v173;
            long v175;
            long v181;
            long v182;
            long v186;
            long v187;
            long v191;
            long v193;
            long v200;
            long v205;
            long v208;
            long v216;
            long v218;
            long v224;
            long v226;
            long v228;
            long v234;
            long v238;
            long v244;
            long v245;

        if (((int)(NativeSupport.raw(50070, v244))) == 0) {
            v39 = Object.lookup();
            return 0.0f;
            v41 = new Class[3];
            v41[0] = MethodHandles.Lookup.class;
            v41[1] = String.class;
            v41[2] = MethodType.class;
            v48 = MethodType.methodType();
            v245 = v39.findStatic();
            return 0.0f;
            v53 = new Class[2];
            v59 = GetStaticObjectField(Long.class);
            v53[0] = v59;
            v53[1] = Long.TYPE;
            v62 = MethodType.methodType();
            v64 = new Object[3];
            v64[0] = v39;
            v64[1] = "Z";
            v64[2] = v62;
            v244 = InternalUtil.invokeMethodHandle();
            v244 = InternalUtil.spreadOf();
            v70 = NewGlobalRef(v244);
            v244 = sub_46EF4360ED20(a1, 50070, v70);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        if (v18 == 0) {
            // label LABEL_23:
            if ((self.R instanceof bN) != 0) {
                if (((int)(NativeSupport.raw(50077, v244))) == 0) {
                    v98 = Object.lookup();
                    return 0.0f;
                    v100 = new Class[3];
                    v100[0] = MethodHandles.Lookup.class;
                    v100[1] = String.class;
                    v100[2] = MethodType.class;
                    v107 = MethodType.methodType();
                    return 0.0f;
                    v98.findStatic();
                    v115 = new Class[3];
                    v118 = env;
                    NativeSupport.raw(a1, v115, 0, Object.class);
                    v115[1] = Long.TYPE;
                    v115[2] = Long.TYPE;
                    v127 = MethodType.methodType();
                    v129 = new Object[3];
                    v129[0] = v98;
                    v129[1] = "P";
                    v129[2] = v127;
                    v244 = InternalUtil.invokeMethodHandle();
                    v244 = InternalUtil.spreadOf();
                    v135 = NewGlobalRef(v244);
                    v244 = sub_46EF4360ED20(a1, 50077, v135);
                }
                v25 = new Object[3];
                v25[0] = self.R;
                v31 = Long.valueOf();
                v25[1] = v31;
                v32 = Long.valueOf();
                v25[2] = v32;
                v36 = InternalUtil.invokeSpread();
                v36.floatValue();
                return 0.0f;
            }
            // label LABEL_81:
            return 0.0f;
        }
        if ((self.R == 0) || ((self.R instanceof bN) == 0)) {
            return 0.0f;
        }
        // goto LABEL_23;
        v72 = NativeSupport.exceptionOccurred();
        v74 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_183;
        }
        if ((NativeSupport.raw(a1, v72, Pl.class)) == 0) {
            v136 = env;
            // label LABEL_114:
            v140 = NativeSupport.raw(a1, v72, Pl.class);
            // label LABEL_141:
            if (v140 != 0) {
                if (((int)(NativeSupport.raw(50075, v244))) == 0) {
                    v191 = Object.lookup();
                    return 0.0f;
                    v193 = new Class[3];
                    v193[0] = MethodHandles.Lookup.class;
                    v193[1] = String.class;
                    v193[2] = MethodType.class;
                    v200 = MethodType.methodType();
                    return 0.0f;
                    v191.findStatic();
                    return 0.0f;
                    v205 = new Class[3];
                    v208 = env;
                    NativeSupport.raw(a1, v205, 0, Object.class);
                    v205[1] = Long.TYPE;
                    v205[2] = Long.TYPE;
                    v216 = MethodType.methodType();
                    v218 = new Object[3];
                    v218[0] = v191;
                    v218[1] = "Z";
                    v218[2] = v216;
                    v244 = InternalUtil.invokeMethodHandle();
                    v244 = InternalUtil.spreadOf();
                    v224 = NewGlobalRef(v244);
                    v244 = sub_46EF4360ED20(a1, 50075, v224);
                }
                v175 = new Object[3];
                v175[0] = v72;
                v181 = Long.valueOf();
                v175[1] = v181;
                v182 = Long.valueOf();
                v175[2] = v182;
                v186 = InternalUtil.invokeSpread();
                if (v186 == 0) {
                    // goto LABEL_81;
                }
                // goto LABEL_153;
            }
            // label LABEL_183:
            v187 = env;
            // goto LABEL_184;
        }
        if (((int)(NativeSupport.raw(50072, v244))) != 0) {
            // goto LABEL_69;
        }
        if (Object.class == 0) {
            // goto LABEL_118;
        }
        if (lookup == 0) {
            // goto LABEL_118;
        }
        v142 = Object.lookup();
        // goto LABEL_118;
        v77 = env;
        if (Class.class == 0) {
            // goto LABEL_138;
        }
        v144 = NativeSupport.raw(a1, 3, Class.class, 0);
        v77 = env;
        // label LABEL_138:
        v92 = NativeSupport.raw(a1);
        // goto LABEL_139;
        NativeSupport.raw(a1, v144, 2, v147);
        if (methodType == 0) {
            // goto LABEL_118;
        }
        v151 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        // goto LABEL_118;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_118;
        }
        v153 = env;
        if (self.findStatic == 0) {
            v92 = NativeSupport.raw(a1);
            // goto LABEL_139;
        }
        v238 = NativeSupport.raw(a1, aBxes);
        v142.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        if (Pl.class == 0) {
            v186 = NativeSupport.exceptionOccurred();
            // label LABEL_153:
            v187 = env;
            // label LABEL_184:
            NativeSupport.raw(a1, v186);
            return 0.0f;
        }
        v158 = env;
        v159 = NativeSupport.raw(a1, 3, Class.class, 0, v238, v151, MethodHandles.Lookup.class, v244);
        v158 = env;
        NativeSupport.raw(a1, v159, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_137;
        }
        v164 = env;
        if (Long.TYPE == 0) {
            v171 = NativeSupport.raw(a1);
            // goto LABEL_203;
        }
        v166 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v159[1] = v166;
        v159[2] = Long.TYPE;
        // label LABEL_137:
        // label LABEL_203:
        v136 = env;
        // goto LABEL_114;
        v158 = env;
        v228 = NativeSupport.raw(a1, 3, Object.class, 0, v159);
        v228[0] = v142;
        v228[1] = "Z";
        v228[2] = v170;
        v244 = InternalUtil.invokeMethodHandle();
        v244 = InternalUtil.spreadOf();
        v234 = NewGlobalRef(v244);
        v244 = sub_46EF4360ED20(a1, 50072, v234);
        // label LABEL_69:
        v77 = env;
        v78 = NativeSupport.raw(a1, 3, Object.class, 0);
        v78[0] = v171;
        v84 = Long.valueOf();
        v78[1] = v84;
        v85 = Long.valueOf();
        v78[2] = v85;
        v89 = InternalUtil.invokeSpread();
        v91 = env;
        if (NativeSupport.hasException()) {
            v92 = NativeSupport.raw(a1);
            // label LABEL_139:
            v173 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_183;
            }
            v140 = NativeSupport.raw(a1, v92, Pl.class);
            // goto LABEL_141;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v89 != 0) {
                Throw(v89);
            } else {
                v226 = env;
                if (NullPointerException.class == 0) {
                    v92 = NativeSupport.raw(a1);
                    // goto LABEL_139;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_118:
        v92 = NativeSupport.exceptionOccurred();
        // goto LABEL_139;
        // goto LABEL_138;
        // goto LABEL_137;
        v171 = NativeSupport.raw(a1);
        // goto LABEL_203;
    }

    // native EA: 0x46ef393f7310  (()F)
    // lift confidence: low
    public float u() {
            long v8;
            long v13;
            long v14;
            long v18;
            long v25;
            long v30;
            long v31;
            long v35;
            long v38;
            long v44;
            long v45;
            long v49;
            long v52;
            long v54;
            long v61;
            long v66;
            long v72;
            long v75;
            long v77;
            long v83;
            long v85;
            long v87;
            long v90;
            long v91;
            long v97;
            long v98;
            long v102;
            long v104;
            long v105;
            long v111;
            long v113;
            long v120;
            long v128;
            long v131;
            long v140;
            long v142;
            long v148;
            long v149;
            byte v153;
            long v155;
            long v157;
            long v160;
            long v164;
            long v166;
            long v171;
            long v172;
            long v177;
            long v179;
            long v183;
            long v184;
            long v186;
            long v188;
            long v194;
            long v195;
            long v199;
            long v200;
            long v204;
            long v206;
            long v213;
            long v218;
            long v221;
            long v229;
            long v231;
            long v237;
            long v239;
            long v241;
            long v247;
            long v255;
            long v258;
            long v267;
            long v269;
            long v273;
            long v275;
            long v277;
            long v283;
            long v287;
            long v295;
            long v296;

        if (((int)(NativeSupport.raw(50078, v295))) == 0) {
            v52 = Object.lookup();
            return 0.0f;
            v54 = new Class[3];
            v54[0] = MethodHandles.Lookup.class;
            v54[1] = String.class;
            v54[2] = MethodType.class;
            v61 = MethodType.methodType();
            v296 = v52.findStatic();
            return 0.0f;
            v66 = new Class[2];
            v72 = GetStaticObjectField(Long.class);
            v66[0] = v72;
            v66[1] = Long.TYPE;
            v75 = MethodType.methodType();
            v77 = new Object[3];
            v77[0] = v52;
            v77[1] = "Z";
            v77[2] = v75;
            v295 = InternalUtil.invokeMethodHandle();
            v295 = InternalUtil.spreadOf();
            v83 = NewGlobalRef(v295);
            v295 = sub_46EF4360ED20(a1, 50078, v83);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        if (v18 == 0) {
            // label LABEL_23:
            if ((self.R instanceof bJ) != 0) {
                if (((int)(NativeSupport.raw(50083, v295))) == 0) {
                    v111 = Object.lookup();
                    return 0.0f;
                    v113 = new Class[3];
                    v113[0] = MethodHandles.Lookup.class;
                    v113[1] = String.class;
                    v113[2] = MethodType.class;
                    v120 = MethodType.methodType();
                    return 0.0f;
                    v111.findStatic();
                    v128 = new Class[3];
                    v131 = env;
                    NativeSupport.raw(a1, v128, 0, Object.class);
                    v128[1] = Long.TYPE;
                    v128[2] = Long.TYPE;
                    v140 = MethodType.methodType();
                    v142 = new Object[3];
                    v142[0] = v111;
                    v142[1] = "P";
                    v142[2] = v140;
                    v295 = InternalUtil.invokeMethodHandle();
                    v295 = InternalUtil.spreadOf();
                    v148 = NewGlobalRef(v295);
                    v295 = sub_46EF4360ED20(a1, 50083, v148);
                }
                v25 = new Object[3];
                v25[0] = self.R;
                v30 = Long.valueOf();
                v25[1] = v30;
                v31 = Long.valueOf();
                v25[2] = v31;
                v35 = InternalUtil.invokeSpread();
                v35.doubleValue();
                if (((int)(NativeSupport.raw(50084, v295))) == 0) {
                    v239 = Object.lookup();
                    return 0.0f;
                    v241 = new Class[3];
                    v241[0] = MethodHandles.Lookup.class;
                    v241[1] = String.class;
                    v241[2] = MethodType.class;
                    v247 = MethodType.methodType();
                    return 0.0f;
                    v239.findStatic();
                    v255 = new Class[3];
                    v258 = env;
                    NativeSupport.raw(a1, v255, 0, Object.class);
                    v255[1] = Long.TYPE;
                    v255[2] = Long.TYPE;
                    v267 = MethodType.methodType();
                    v269 = new Object[3];
                    v269[0] = v239;
                    v269[1] = "P";
                    v269[2] = v267;
                    v295 = InternalUtil.invokeMethodHandle();
                    v295 = InternalUtil.spreadOf();
                    v273 = NewGlobalRef(v295);
                    v295 = sub_46EF4360ED20(a1, 50084, v273);
                }
                v38 = new Object[3];
                v38[0] = self.R;
                v44 = Long.valueOf();
                v38[1] = v44;
                v45 = Long.valueOf();
                v38[2] = v45;
                v49 = InternalUtil.invokeSpread();
                v49.doubleValue();
                sub_46EF4360F6C0(a1);
                return 0.0f;
            }
            // label LABEL_94:
            return 0.0f;
        }
        if ((self.R == 0) || ((self.R instanceof bJ) == 0)) {
            return 0.0f;
        }
        // goto LABEL_23;
        v85 = NativeSupport.exceptionOccurred();
        v87 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_196;
        }
        if ((NativeSupport.raw(a1, v85, Pl.class)) == 0) {
            v149 = env;
            // label LABEL_127:
            v153 = NativeSupport.raw(a1, v85, Pl.class);
            // label LABEL_154:
            if (v153 != 0) {
                if (((int)(NativeSupport.raw(50082, v295))) == 0) {
                    v204 = Object.lookup();
                    return 0.0f;
                    v206 = new Class[3];
                    v206[0] = MethodHandles.Lookup.class;
                    v206[1] = String.class;
                    v206[2] = MethodType.class;
                    v213 = MethodType.methodType();
                    return 0.0f;
                    v204.findStatic();
                    return 0.0f;
                    v218 = new Class[3];
                    v221 = env;
                    NativeSupport.raw(a1, v218, 0, Object.class);
                    v218[1] = Long.TYPE;
                    v218[2] = Long.TYPE;
                    v229 = MethodType.methodType();
                    v231 = new Object[3];
                    v231[0] = v204;
                    v231[1] = "Z";
                    v231[2] = v229;
                    v295 = InternalUtil.invokeMethodHandle();
                    v295 = InternalUtil.spreadOf();
                    v237 = NewGlobalRef(v295);
                    v295 = sub_46EF4360ED20(a1, 50082, v237);
                }
                v188 = new Object[3];
                v188[0] = v85;
                v194 = Long.valueOf();
                v188[1] = v194;
                v195 = Long.valueOf();
                v188[2] = v195;
                v199 = InternalUtil.invokeSpread();
                if (v199 == 0) {
                    // goto LABEL_94;
                }
                // goto LABEL_166;
            }
            // label LABEL_196:
            v200 = env;
            // goto LABEL_197;
        }
        if (((int)(NativeSupport.raw(50080, v295))) != 0) {
            // goto LABEL_82;
        }
        if (Object.class == 0) {
            // goto LABEL_131;
        }
        if (lookup == 0) {
            // goto LABEL_131;
        }
        v155 = Object.lookup();
        // goto LABEL_131;
        v90 = env;
        if (Class.class == 0) {
            // goto LABEL_151;
        }
        v157 = NativeSupport.raw(a1, 3, Class.class, 0);
        v90 = env;
        // label LABEL_151:
        v105 = NativeSupport.raw(a1);
        // goto LABEL_152;
        NativeSupport.raw(a1, v157, 2, v160);
        if (methodType == 0) {
            // goto LABEL_131;
        }
        v164 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_131;
        }
        // goto LABEL_131;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_131;
        }
        v166 = env;
        if (self.findStatic == 0) {
            v105 = NativeSupport.raw(a1);
            // goto LABEL_152;
        }
        v287 = NativeSupport.raw(a1, aBxes);
        v155.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_131;
        }
        if (Pl.class == 0) {
            v199 = NativeSupport.exceptionOccurred();
            // label LABEL_166:
            v200 = env;
            // label LABEL_197:
            NativeSupport.raw(a1, v199);
            return 0.0f;
        }
        v171 = env;
        v172 = NativeSupport.raw(a1, 3, Class.class, 0, v287, v164);
        v171 = env;
        NativeSupport.raw(a1, v172, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_150;
        }
        v177 = env;
        if (Long.TYPE == 0) {
            v184 = NativeSupport.raw(a1);
            // goto LABEL_244;
        }
        v179 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v172[1] = v179;
        v172[2] = Long.TYPE;
        // label LABEL_150:
        // label LABEL_244:
        v149 = env;
        // goto LABEL_127;
        v171 = env;
        v277 = NativeSupport.raw(a1, 3, Object.class, 0, v172);
        v277[0] = v155;
        v277[1] = "Z";
        v277[2] = v183;
        v295 = InternalUtil.invokeMethodHandle();
        v295 = InternalUtil.spreadOf();
        v283 = NewGlobalRef(v295);
        v295 = sub_46EF4360ED20(a1, 50080, v283);
        // label LABEL_82:
        v90 = env;
        v91 = NativeSupport.raw(a1, 3, Object.class, 0);
        v91[0] = v184;
        v97 = Long.valueOf();
        v91[1] = v97;
        v98 = Long.valueOf();
        v91[2] = v98;
        v102 = InternalUtil.invokeSpread();
        v104 = env;
        if (NativeSupport.hasException()) {
            v105 = NativeSupport.raw(a1);
            // label LABEL_152:
            v186 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_196;
            }
            v153 = NativeSupport.raw(a1, v105, Pl.class);
            // goto LABEL_154;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v102 != 0) {
                Throw(v102);
            } else {
                v275 = env;
                if (NullPointerException.class == 0) {
                    v105 = NativeSupport.raw(a1);
                    // goto LABEL_152;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_131:
        v105 = NativeSupport.exceptionOccurred();
        // goto LABEL_152;
        // goto LABEL_151;
        // goto LABEL_150;
        v184 = NativeSupport.raw(a1);
        // goto LABEL_244;
    }

    // native EA: 0x46ef393fa320  (()F)
    // lift confidence: low
    public float j() {
            long v8;
            long v13;
            long v14;
            long v18;
            long v25;
            long v30;
            long v31;
            long v35;
            long v38;
            long v44;
            long v45;
            long v49;
            long v52;
            long v54;
            long v61;
            long v66;
            long v72;
            long v75;
            long v77;
            long v83;
            long v85;
            long v87;
            long v90;
            long v91;
            long v97;
            long v98;
            long v102;
            long v104;
            long v105;
            long v111;
            long v113;
            long v120;
            long v128;
            long v131;
            long v140;
            long v142;
            long v148;
            long v149;
            byte v153;
            long v155;
            long v157;
            long v160;
            long v164;
            long v166;
            long v171;
            long v172;
            long v177;
            long v179;
            long v183;
            long v184;
            long v186;
            long v188;
            long v194;
            long v195;
            long v199;
            long v200;
            long v204;
            long v206;
            long v213;
            long v218;
            long v221;
            long v229;
            long v231;
            long v237;
            long v239;
            long v241;
            long v247;
            long v255;
            long v258;
            long v267;
            long v269;
            long v273;
            long v275;
            long v277;
            long v283;
            long v287;
            long v295;
            long v296;

        if (((int)(NativeSupport.raw(50088, v295))) == 0) {
            v52 = Object.lookup();
            return 0.0f;
            v54 = new Class[3];
            v54[0] = MethodHandles.Lookup.class;
            v54[1] = String.class;
            v54[2] = MethodType.class;
            v61 = MethodType.methodType();
            v296 = v52.findStatic();
            return 0.0f;
            v66 = new Class[2];
            v72 = GetStaticObjectField(Long.class);
            v66[0] = v72;
            v66[1] = Long.TYPE;
            v75 = MethodType.methodType();
            v77 = new Object[3];
            v77[0] = v52;
            v77[1] = "Z";
            v77[2] = v75;
            v295 = InternalUtil.invokeMethodHandle();
            v295 = InternalUtil.spreadOf();
            v83 = NewGlobalRef(v295);
            v295 = sub_46EF4360ED20(a1, 50088, v83);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        if (v18 == 0) {
            // label LABEL_23:
            if ((self.R instanceof bJ) != 0) {
                if (((int)(NativeSupport.raw(50094, v295))) == 0) {
                    v111 = Object.lookup();
                    return 0.0f;
                    v113 = new Class[3];
                    v113[0] = MethodHandles.Lookup.class;
                    v113[1] = String.class;
                    v113[2] = MethodType.class;
                    v120 = MethodType.methodType();
                    return 0.0f;
                    v111.findStatic();
                    v128 = new Class[3];
                    v131 = env;
                    NativeSupport.raw(a1, v128, 0, Object.class);
                    v128[1] = Long.TYPE;
                    v128[2] = Long.TYPE;
                    v140 = MethodType.methodType();
                    v142 = new Object[3];
                    v142[0] = v111;
                    v142[1] = "P";
                    v142[2] = v140;
                    v295 = InternalUtil.invokeMethodHandle();
                    v295 = InternalUtil.spreadOf();
                    v148 = NewGlobalRef(v295);
                    v295 = sub_46EF4360ED20(a1, 50094, v148);
                }
                v25 = new Object[3];
                v25[0] = self.R;
                v30 = Long.valueOf();
                v25[1] = v30;
                v31 = Long.valueOf();
                v25[2] = v31;
                v35 = InternalUtil.invokeSpread();
                v35.doubleValue();
                if (((int)(NativeSupport.raw(50095, v295))) == 0) {
                    v239 = Object.lookup();
                    return 0.0f;
                    v241 = new Class[3];
                    v241[0] = MethodHandles.Lookup.class;
                    v241[1] = String.class;
                    v241[2] = MethodType.class;
                    v247 = MethodType.methodType();
                    return 0.0f;
                    v239.findStatic();
                    v255 = new Class[3];
                    v258 = env;
                    NativeSupport.raw(a1, v255, 0, Object.class);
                    v255[1] = Long.TYPE;
                    v255[2] = Long.TYPE;
                    v267 = MethodType.methodType();
                    v269 = new Object[3];
                    v269[0] = v239;
                    v269[1] = "P";
                    v269[2] = v267;
                    v295 = InternalUtil.invokeMethodHandle();
                    v295 = InternalUtil.spreadOf();
                    v273 = NewGlobalRef(v295);
                    v295 = sub_46EF4360ED20(a1, 50095, v273);
                }
                v38 = new Object[3];
                v38[0] = self.R;
                v44 = Long.valueOf();
                v38[1] = v44;
                v45 = Long.valueOf();
                v38[2] = v45;
                v49 = InternalUtil.invokeSpread();
                v49.doubleValue();
                sub_46EF4360F7D0(a1);
                return 0.0f;
            }
            // label LABEL_94:
            return 0.0f;
        }
        if ((self.R == 0) || ((self.R instanceof bJ) == 0)) {
            return 0.0f;
        }
        // goto LABEL_23;
        v85 = NativeSupport.exceptionOccurred();
        v87 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_196;
        }
        if ((NativeSupport.raw(a1, v85, Pl.class)) == 0) {
            v149 = env;
            // label LABEL_127:
            v153 = NativeSupport.raw(a1, v85, Pl.class);
            // label LABEL_154:
            if (v153 != 0) {
                if (((int)(NativeSupport.raw(50092, v295))) == 0) {
                    v204 = Object.lookup();
                    return 0.0f;
                    v206 = new Class[3];
                    v206[0] = MethodHandles.Lookup.class;
                    v206[1] = String.class;
                    v206[2] = MethodType.class;
                    v213 = MethodType.methodType();
                    return 0.0f;
                    v204.findStatic();
                    return 0.0f;
                    v218 = new Class[3];
                    v221 = env;
                    NativeSupport.raw(a1, v218, 0, Object.class);
                    v218[1] = Long.TYPE;
                    v218[2] = Long.TYPE;
                    v229 = MethodType.methodType();
                    v231 = new Object[3];
                    v231[0] = v204;
                    v231[1] = "Z";
                    v231[2] = v229;
                    v295 = InternalUtil.invokeMethodHandle();
                    v295 = InternalUtil.spreadOf();
                    v237 = NewGlobalRef(v295);
                    v295 = sub_46EF4360ED20(a1, 50092, v237);
                }
                v188 = new Object[3];
                v188[0] = v85;
                v194 = Long.valueOf();
                v188[1] = v194;
                v195 = Long.valueOf();
                v188[2] = v195;
                v199 = InternalUtil.invokeSpread();
                if (v199 == 0) {
                    // goto LABEL_94;
                }
                // goto LABEL_166;
            }
            // label LABEL_196:
            v200 = env;
            // goto LABEL_197;
        }
        if (((int)(NativeSupport.raw(50090, v295))) != 0) {
            // goto LABEL_82;
        }
        if (Object.class == 0) {
            // goto LABEL_131;
        }
        if (lookup == 0) {
            // goto LABEL_131;
        }
        v155 = Object.lookup();
        // goto LABEL_131;
        v90 = env;
        if (Class.class == 0) {
            // goto LABEL_151;
        }
        v157 = NativeSupport.raw(a1, 3, Class.class, 0);
        v90 = env;
        // label LABEL_151:
        v105 = NativeSupport.raw(a1);
        // goto LABEL_152;
        NativeSupport.raw(a1, v157, 2, v160);
        if (methodType == 0) {
            // goto LABEL_131;
        }
        v164 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_131;
        }
        // goto LABEL_131;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_131;
        }
        v166 = env;
        if (self.findStatic == 0) {
            v105 = NativeSupport.raw(a1);
            // goto LABEL_152;
        }
        v287 = NativeSupport.raw(a1, aBxes);
        v155.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_131;
        }
        if (Pl.class == 0) {
            v199 = NativeSupport.exceptionOccurred();
            // label LABEL_166:
            v200 = env;
            // label LABEL_197:
            NativeSupport.raw(a1, v199);
            return 0.0f;
        }
        v171 = env;
        v172 = NativeSupport.raw(a1, 3, Class.class, 0, v287, v164);
        v171 = env;
        NativeSupport.raw(a1, v172, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_150;
        }
        v177 = env;
        if (Long.TYPE == 0) {
            v184 = NativeSupport.raw(a1);
            // goto LABEL_244;
        }
        v179 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v172[1] = v179;
        v172[2] = Long.TYPE;
        // label LABEL_150:
        // label LABEL_244:
        v149 = env;
        // goto LABEL_127;
        v171 = env;
        v277 = NativeSupport.raw(a1, 3, Object.class, 0, v172);
        v277[0] = v155;
        v277[1] = "Z";
        v277[2] = v183;
        v295 = InternalUtil.invokeMethodHandle();
        v295 = InternalUtil.spreadOf();
        v283 = NewGlobalRef(v295);
        v295 = sub_46EF4360ED20(a1, 50090, v283);
        // label LABEL_82:
        v90 = env;
        v91 = NativeSupport.raw(a1, 3, Object.class, 0);
        v91[0] = v184;
        v97 = Long.valueOf();
        v91[1] = v97;
        v98 = Long.valueOf();
        v91[2] = v98;
        v102 = InternalUtil.invokeSpread();
        v104 = env;
        if (NativeSupport.hasException()) {
            v105 = NativeSupport.raw(a1);
            // label LABEL_152:
            v186 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_196;
            }
            v153 = NativeSupport.raw(a1, v105, Pl.class);
            // goto LABEL_154;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v102 != 0) {
                Throw(v102);
            } else {
                v275 = env;
                if (NullPointerException.class == 0) {
                    v105 = NativeSupport.raw(a1);
                    // goto LABEL_152;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_131:
        v105 = NativeSupport.exceptionOccurred();
        // goto LABEL_152;
        // goto LABEL_151;
        // goto LABEL_150;
        v184 = NativeSupport.raw(a1);
        // goto LABEL_244;
    }

    // native EA: 0x46ef393fd300  (()F)
    // lift confidence: low
    public float k() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v27;
            long v28;
            long v32;
            long v36;
            long v40;
            long v45;
            long v46;
            long v50;
            long v53;
            long v55;
            long v62;
            long v67;
            long v73;
            long v76;
            long v78;
            long v84;
            long v87;
            long v88;
            long v90;
            long v92;
            long v94;
            long v102;
            long v106;
            long v111;
            long v114;
            long v118;
            long v121;
            long v127;
            long v130;
            long v133;
            long v134;
            long v140;
            long v141;
            long v145;
            byte v146;
            long v148;
            long v149;
            long v151;
            long v154;
            long v158;
            long v160;
            long v165;
            long v166;
            long v171;
            long v173;
            long v176;
            long v177;
            long v179;
            long v181;
            long v186;
            long v187;
            long v191;
            long v192;
            long v195;
            long v197;
            long v204;
            long v209;
            long v218;
            long v220;
            long v226;
            long v229;
            long v234;
            long v235;
            long v241;
            long v243;
            long v250;
            long v258;
            long v267;
            long v269;
            long v278;
            long v280;
            long v282;
            long v289;
            long v297;
            long v306;
            long v308;
            long v314;
            long v316;
            long v322;
            long v326;
            long v329;
            long v336;
            long v337;
            long v338;
            long v340;
            long v341;

        v7 = gZ.a ^ 0x6EE10A2DEB62;
        if (((int)(NativeSupport.raw(50100, v336))) == 0) {
            v53 = Object.lookup();
            return 0.0f;
            v55 = new Class[3];
            v55[0] = MethodHandles.Lookup.class;
            v55[1] = String.class;
            v55[2] = MethodType.class;
            v62 = MethodType.methodType();
            v340 = v53.findStatic();
            return 0.0f;
            v67 = new Class[2];
            v73 = GetStaticObjectField(Long.class);
            v67[0] = v73;
            v67[1] = Long.TYPE;
            v76 = MethodType.methodType();
            v78 = new Object[3];
            v78[0] = v53;
            v78[1] = "Z";
            v78[2] = v76;
            v336 = InternalUtil.invokeMethodHandle();
            v336 = InternalUtil.spreadOf();
            v84 = NewGlobalRef(v336);
            v336 = sub_46EF4360ED20(a1, 50100, v84);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (v19 == 0) {
            // goto LABEL_205;
        }
        v338 = 0;
        if (((int)(NativeSupport.raw(50101, v336))) != 0) {
            // label LABEL_24:
            v27 = env;
            v28 = NativeSupport.raw(a1, 2, Object.class, 0);
            v28[0] = self.R;
            v32 = Integer.valueOf();
            v28[1] = v32;
            v36 = InternalUtil.invokeSpread();
            v337 = v36.intValue();
            if (((int)v337) != 0) {
                if (((int)v337) != 1) {
                    return 0.0f;
                }
                if ((self.R instanceof bJ) != 0) {
                    if (((int)(NativeSupport.raw(50109, v336))) == 0) {
                        v280 = Object.lookup();
                        return 0.0f;
                        v282 = new Class[3];
                        v282[0] = MethodHandles.Lookup.class;
                        v282[1] = String.class;
                        v282[2] = MethodType.class;
                        v289 = MethodType.methodType();
                        return 0.0f;
                        v280.findStatic();
                        v297 = new Class[3];
                        v297[0] = Object.class;
                        v297[1] = Long.TYPE;
                        v297[2] = Long.TYPE;
                        v306 = MethodType.methodType();
                        v308 = new Object[3];
                        v308[0] = v280;
                        v308[1] = "P";
                        v308[2] = v306;
                        v336 = InternalUtil.invokeMethodHandle();
                        v336 = InternalUtil.spreadOf();
                        v314 = NewGlobalRef(v336);
                        v336 = sub_46EF4360ED20(a1, 50109, v314);
                    }
                    v40 = new Object[3];
                    v40[0] = self.R;
                    v45 = Long.valueOf();
                    v40[1] = v45;
                    v46 = Long.valueOf();
                    v40[2] = v46;
                    v50 = InternalUtil.invokeSpread();
                    // goto LABEL_218;
                }
                // goto LABEL_254;
            }
            // label LABEL_205:
            if ((self.R instanceof bN) != 0) {
                if (((int)(NativeSupport.raw(50108, v336))) == 0) {
                    v241 = Object.lookup();
                    return 0.0f;
                    v243 = new Class[3];
                    v243[0] = MethodHandles.Lookup.class;
                    v243[1] = String.class;
                    v243[2] = MethodType.class;
                    v250 = MethodType.methodType();
                    return 0.0f;
                    v241.findStatic();
                    v258 = new Class[3];
                    v258[0] = Object.class;
                    v258[1] = Long.TYPE;
                    v258[2] = Long.TYPE;
                    v267 = MethodType.methodType();
                    v269 = new Object[3];
                    v269[0] = v241;
                    v269[1] = "P";
                    v269[2] = v267;
                    v336 = InternalUtil.invokeMethodHandle();
                    v336 = InternalUtil.spreadOf();
                    v326 = NewGlobalRef(v336);
                    v336 = sub_46EF4360ED20(a1, 50108, v326);
                }
                v229 = new Object[3];
                v229[0] = self.R;
                v234 = Long.valueOf();
                v229[1] = v234;
                v235 = Long.valueOf();
                v229[2] = v235;
                v50 = InternalUtil.invokeSpread();
                // label LABEL_218:
                v337 = v50.doubleValue();
                return 0.0f;
            }
            // label LABEL_220:
            return 0.0f;
            // goto LABEL_84;
            // goto LABEL_113;
        }
        // label LABEL_84:
        v88 = NativeSupport.exceptionOccurred();
        // goto LABEL_114;
        v27 = env;
        v94 = NativeSupport.raw(a1, 4, Class.class, 0);
        v27 = env;
        NativeSupport.raw(a1, v94, 0, MethodHandles.Lookup.class);
        v27 = env;
        NativeSupport.raw(a1, v94, 1, String.class);
        v27 = env;
        NativeSupport.raw(a1, v94, 2, MethodType.class);
        v27 = env;
        NativeSupport.raw(a1, v94, 3, Object[].class);
        if (MethodType.class == 0) {
            // goto LABEL_84;
        }
        if (MethodType.methodType == 0) {
            // goto LABEL_84;
        }
        v102 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        if (SwitchBootstraps.class == 0) {
            // goto LABEL_84;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_84;
        }
        v106 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, "typeSwitch");
            v87.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_84;
            }
            if (Integer.class == 0) {
                // goto LABEL_84;
            }
            v111 = env;
            v341 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v27 = env;
            v114 = NativeSupport.raw(a1, 2, Class.class, 0);
            v27 = env;
            NativeSupport.raw(a1, v114, 0, AY.class);
            v114[1] = Integer.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_84;
            }
            v118 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_84;
            }
            v27 = env;
            v121 = NativeSupport.raw(a1, 5, Object.class, 0, v114, v102);
            v121[0] = v87;
            v121[1] = "typeSwitch";
            v121[2] = v118;
            v121[3] = v90;
            v121[4] = v92;
            v336 = InternalUtil.invokeMethodHandle();
            v336 = InternalUtil.spreadOf();
            v127 = NewGlobalRef(v336);
            v336 = sub_46EF4360ED20(a1, 50101, v127);
            // goto LABEL_24;
            // goto LABEL_84;
            // goto LABEL_113;
            v88 = NativeSupport.raw(a1);
        } else {
            v88 = NativeSupport.raw(a1);
        }
        // label LABEL_114:
        v130 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v88, Pl.class)) == 0) {
                v146 = v88 instanceof Pl;
                // label LABEL_159:
                if (v146 != 0) {
                    // label LABEL_161:
                    if (((int)(NativeSupport.raw(50107, v336))) == 0) {
                        v195 = Object.lookup();
                        return 0.0f;
                        v197 = new Class[3];
                        v197[0] = MethodHandles.Lookup.class;
                        v197[1] = String.class;
                        v197[2] = MethodType.class;
                        v204 = MethodType.methodType();
                        return 0.0f;
                        v195.findStatic();
                        return 0.0f;
                        v209 = new Class[3];
                        v209[0] = Object.class;
                        v209[1] = Long.TYPE;
                        v209[2] = Long.TYPE;
                        v218 = MethodType.methodType();
                        v220 = new Object[3];
                        v220[0] = v195;
                        v220[1] = "Z";
                        v220[2] = v218;
                        v336 = InternalUtil.invokeMethodHandle();
                        v336 = InternalUtil.spreadOf();
                        v226 = NewGlobalRef(v336);
                        v336 = sub_46EF4360ED20(a1, 50107, v226);
                    }
                    v181 = new Object[3];
                    v181[0] = v88;
                    v186 = Long.valueOf();
                    v181[1] = v186;
                    v187 = Long.valueOf();
                    v181[2] = v187;
                    v191 = InternalUtil.invokeSpread();
                    if (v191 == 0) {
                        // label LABEL_254:
                        // goto LABEL_220;
                    }
                    v192 = env;
                    // label LABEL_203:
                    NativeSupport.raw(a1);
                    return 0.0f;
                }
                // label LABEL_202:
                v192 = env;
                // goto LABEL_203;
            }
            if (((int)(NativeSupport.raw(50103, v336))) != 0) {
                // label LABEL_117:
                v133 = env;
                v134 = NativeSupport.raw(a1, 3, Object.class, 0);
                v134[0] = v88;
                v140 = Long.valueOf();
                v134[1] = v140;
                v141 = Long.valueOf();
                v134[2] = v141;
                v145 = InternalUtil.invokeSpread();
                if (v145 != 0) {
                    Throw();
                } else {
                    v278 = env;
                    if (NullPointerException.class == 0) {
                        v149 = NativeSupport.raw(a1);
                        // goto LABEL_157;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_136;
                // goto LABEL_156;
            }
            // label LABEL_136:
            v149 = NativeSupport.exceptionOccurred();
            // label LABEL_157:
            v179 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_202;
            }
            v146 = NativeSupport.raw(a1, v149, Pl.class);
            // goto LABEL_159;
            v133 = env;
            if (Class.class == 0) {
                // goto LABEL_156;
            }
            v151 = NativeSupport.raw(a1, 3, Class.class, 0);
            v133 = env;
            // label LABEL_156:
            v149 = NativeSupport.raw(a1);
            // goto LABEL_157;
            NativeSupport.raw(a1, v151, 2, v154);
            if (methodType == 0) {
                // goto LABEL_136;
            }
            v158 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            // goto LABEL_136;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_136;
            }
            v160 = env;
            if (self.findStatic == 0) {
                v149 = NativeSupport.raw(a1);
                // goto LABEL_157;
            }
            v329 = NativeSupport.raw(a1, aBxes);
            v148.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            v165 = env;
            v166 = NativeSupport.raw(a1, 3, Class.class, 0, v329, v158, MethodHandles.Lookup.class);
            v165 = env;
            NativeSupport.raw(a1, v166, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_155;
            }
            v171 = env;
            if (Long.TYPE == 0) {
                v177 = NativeSupport.raw(a1);
                // goto LABEL_297;
            }
            v173 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v166[1] = v173;
            v166[2] = Long.TYPE;
            // label LABEL_155:
            // label LABEL_297:
            if ((v177 instanceof Pl) == 0) {
                v192 = env;
                // goto LABEL_203;
            }
            // goto LABEL_161;
            v165 = env;
            v316 = NativeSupport.raw(a1, 3, Object.class, 0, v166);
            v316[0] = v148;
            v316[1] = "Z";
            v316[2] = v176;
            v336 = InternalUtil.invokeMethodHandle();
            v336 = InternalUtil.spreadOf();
            v322 = NewGlobalRef(v336);
            v336 = sub_46EF4360ED20(a1, 50103, v322);
            // goto LABEL_117;
            // goto LABEL_155;
            v177 = NativeSupport.raw(a1);
            // goto LABEL_297;
            NativeSupport.exceptionOccurred();
        } else {
            NativeSupport.raw(a1);
        }
        // goto LABEL_202;
        // label LABEL_113:
        v88 = NativeSupport.raw(a1);
        // goto LABEL_114;
    }

    // native EA: 0x46ef39400da0  (()F)
    // lift confidence: low
    public float X() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v27;
            long v28;
            long v32;
            long v36;
            long v40;
            long v45;
            long v46;
            long v50;
            long v53;
            long v55;
            long v62;
            long v67;
            long v73;
            long v76;
            long v78;
            long v84;
            long v87;
            long v88;
            long v90;
            long v92;
            long v94;
            long v102;
            long v106;
            long v111;
            long v114;
            long v118;
            long v121;
            long v127;
            long v130;
            long v133;
            long v134;
            long v140;
            long v141;
            long v145;
            byte v146;
            long v148;
            long v149;
            long v151;
            long v154;
            long v158;
            long v160;
            long v165;
            long v166;
            long v171;
            long v173;
            long v176;
            long v177;
            long v179;
            long v181;
            long v186;
            long v187;
            long v191;
            long v192;
            long v195;
            long v197;
            long v204;
            long v209;
            long v218;
            long v220;
            long v226;
            long v229;
            long v234;
            long v235;
            long v241;
            long v243;
            long v250;
            long v258;
            long v267;
            long v269;
            long v278;
            long v280;
            long v282;
            long v289;
            long v297;
            long v306;
            long v308;
            long v314;
            long v316;
            long v322;
            long v326;
            long v329;
            long v336;
            long v337;
            long v338;
            long v340;
            long v341;

        v7 = gZ.a ^ 0x6B364993A67E;
        if (((int)(NativeSupport.raw(50098, v336))) == 0) {
            v53 = Object.lookup();
            return 0.0f;
            v55 = new Class[3];
            v55[0] = MethodHandles.Lookup.class;
            v55[1] = String.class;
            v55[2] = MethodType.class;
            v62 = MethodType.methodType();
            v340 = v53.findStatic();
            return 0.0f;
            v67 = new Class[2];
            v73 = GetStaticObjectField(Long.class);
            v67[0] = v73;
            v67[1] = Long.TYPE;
            v76 = MethodType.methodType();
            v78 = new Object[3];
            v78[0] = v53;
            v78[1] = "Z";
            v78[2] = v76;
            v336 = InternalUtil.invokeMethodHandle();
            v336 = InternalUtil.spreadOf();
            v84 = NewGlobalRef(v336);
            v336 = sub_46EF4360ED20(a1, 50098, v84);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (v19 == 0) {
            // goto LABEL_205;
        }
        v338 = 0;
        if (((int)(NativeSupport.raw(50099, v336))) != 0) {
            // label LABEL_24:
            v27 = env;
            v28 = NativeSupport.raw(a1, 2, Object.class, 0);
            v28[0] = self.R;
            v32 = Integer.valueOf();
            v28[1] = v32;
            v36 = InternalUtil.invokeSpread();
            v337 = v36.intValue();
            if (((int)v337) != 0) {
                if (((int)v337) != 1) {
                    return 0.0f;
                }
                if ((self.R instanceof bJ) != 0) {
                    if (((int)(NativeSupport.raw(50106, v336))) == 0) {
                        v280 = Object.lookup();
                        return 0.0f;
                        v282 = new Class[3];
                        v282[0] = MethodHandles.Lookup.class;
                        v282[1] = String.class;
                        v282[2] = MethodType.class;
                        v289 = MethodType.methodType();
                        return 0.0f;
                        v280.findStatic();
                        v297 = new Class[3];
                        v297[0] = Object.class;
                        v297[1] = Long.TYPE;
                        v297[2] = Long.TYPE;
                        v306 = MethodType.methodType();
                        v308 = new Object[3];
                        v308[0] = v280;
                        v308[1] = "P";
                        v308[2] = v306;
                        v336 = InternalUtil.invokeMethodHandle();
                        v336 = InternalUtil.spreadOf();
                        v314 = NewGlobalRef(v336);
                        v336 = sub_46EF4360ED20(a1, 50106, v314);
                    }
                    v40 = new Object[3];
                    v40[0] = self.R;
                    v45 = Long.valueOf();
                    v40[1] = v45;
                    v46 = Long.valueOf();
                    v40[2] = v46;
                    v50 = InternalUtil.invokeSpread();
                    // goto LABEL_218;
                }
                // goto LABEL_255;
            }
            // label LABEL_205:
            if ((self.R instanceof bN) != 0) {
                if (((int)(NativeSupport.raw(50105, v336))) == 0) {
                    v241 = Object.lookup();
                    return 0.0f;
                    v243 = new Class[3];
                    v243[0] = MethodHandles.Lookup.class;
                    v243[1] = String.class;
                    v243[2] = MethodType.class;
                    v250 = MethodType.methodType();
                    return 0.0f;
                    v241.findStatic();
                    v258 = new Class[3];
                    v258[0] = Object.class;
                    v258[1] = Long.TYPE;
                    v258[2] = Long.TYPE;
                    v267 = MethodType.methodType();
                    v269 = new Object[3];
                    v269[0] = v241;
                    v269[1] = "P";
                    v269[2] = v267;
                    v336 = InternalUtil.invokeMethodHandle();
                    v336 = InternalUtil.spreadOf();
                    v326 = NewGlobalRef(v336);
                    v336 = sub_46EF4360ED20(a1, 50105, v326);
                }
                v229 = new Object[3];
                v229[0] = self.R;
                v234 = Long.valueOf();
                v229[1] = v234;
                v235 = Long.valueOf();
                v229[2] = v235;
                v50 = InternalUtil.invokeSpread();
                // label LABEL_218:
                v337 = v50.doubleValue();
                return 0.0f;
            }
            // label LABEL_220:
            return 0.0f;
            // goto LABEL_84;
            // goto LABEL_113;
        }
        // label LABEL_84:
        v88 = NativeSupport.exceptionOccurred();
        // goto LABEL_114;
        v27 = env;
        v94 = NativeSupport.raw(a1, 4, Class.class, 0);
        v27 = env;
        NativeSupport.raw(a1, v94, 0, MethodHandles.Lookup.class);
        v27 = env;
        NativeSupport.raw(a1, v94, 1, String.class);
        v27 = env;
        NativeSupport.raw(a1, v94, 2, MethodType.class);
        v27 = env;
        NativeSupport.raw(a1, v94, 3, Object[].class);
        if (MethodType.class == 0) {
            // goto LABEL_84;
        }
        if (MethodType.methodType == 0) {
            // goto LABEL_84;
        }
        v102 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        if (SwitchBootstraps.class == 0) {
            // goto LABEL_84;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_84;
        }
        v106 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, "typeSwitch");
            v87.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_84;
            }
            if (Integer.class == 0) {
                // goto LABEL_84;
            }
            v111 = env;
            v341 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v27 = env;
            v114 = NativeSupport.raw(a1, 2, Class.class, 0);
            v27 = env;
            NativeSupport.raw(a1, v114, 0, AY.class);
            v114[1] = Integer.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_84;
            }
            v118 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_84;
            }
            v27 = env;
            v121 = NativeSupport.raw(a1, 5, Object.class, 0, v114, v102);
            v121[0] = v87;
            v121[1] = "typeSwitch";
            v121[2] = v118;
            v121[3] = v90;
            v121[4] = v92;
            v336 = InternalUtil.invokeMethodHandle();
            v336 = InternalUtil.spreadOf();
            v127 = NewGlobalRef(v336);
            v336 = sub_46EF4360ED20(a1, 50099, v127);
            // goto LABEL_24;
            // goto LABEL_84;
            // goto LABEL_113;
            v88 = NativeSupport.raw(a1);
        } else {
            v88 = NativeSupport.raw(a1);
        }
        // label LABEL_114:
        v130 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v88, Pl.class)) == 0) {
                v146 = v88 instanceof Pl;
                // label LABEL_159:
                if (v146 != 0) {
                    // label LABEL_161:
                    if (((int)(NativeSupport.raw(50104, v336))) == 0) {
                        v195 = Object.lookup();
                        return 0.0f;
                        v197 = new Class[3];
                        v197[0] = MethodHandles.Lookup.class;
                        v197[1] = String.class;
                        v197[2] = MethodType.class;
                        v204 = MethodType.methodType();
                        return 0.0f;
                        v195.findStatic();
                        return 0.0f;
                        v209 = new Class[3];
                        v209[0] = Object.class;
                        v209[1] = Long.TYPE;
                        v209[2] = Long.TYPE;
                        v218 = MethodType.methodType();
                        v220 = new Object[3];
                        v220[0] = v195;
                        v220[1] = "Z";
                        v220[2] = v218;
                        v336 = InternalUtil.invokeMethodHandle();
                        v336 = InternalUtil.spreadOf();
                        v226 = NewGlobalRef(v336);
                        v336 = sub_46EF4360ED20(a1, 50104, v226);
                    }
                    v181 = new Object[3];
                    v181[0] = v88;
                    v186 = Long.valueOf();
                    v181[1] = v186;
                    v187 = Long.valueOf();
                    v181[2] = v187;
                    v191 = InternalUtil.invokeSpread();
                    if (v191 == 0) {
                        // label LABEL_255:
                        // goto LABEL_220;
                    }
                    v192 = env;
                    // label LABEL_203:
                    NativeSupport.raw(a1);
                    return 0.0f;
                }
                // label LABEL_202:
                v192 = env;
                // goto LABEL_203;
            }
            if (((int)(NativeSupport.raw(50102, v336))) != 0) {
                // label LABEL_117:
                v133 = env;
                v134 = NativeSupport.raw(a1, 3, Object.class, 0);
                v134[0] = v88;
                v140 = Long.valueOf();
                v134[1] = v140;
                v141 = Long.valueOf();
                v134[2] = v141;
                v145 = InternalUtil.invokeSpread();
                if (v145 != 0) {
                    Throw();
                } else {
                    v278 = env;
                    if (NullPointerException.class == 0) {
                        v149 = NativeSupport.raw(a1);
                        // goto LABEL_157;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_136;
                // goto LABEL_156;
            }
            // label LABEL_136:
            v149 = NativeSupport.exceptionOccurred();
            // label LABEL_157:
            v179 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_202;
            }
            v146 = NativeSupport.raw(a1, v149, Pl.class);
            // goto LABEL_159;
            v133 = env;
            if (Class.class == 0) {
                // goto LABEL_156;
            }
            v151 = NativeSupport.raw(a1, 3, Class.class, 0);
            v133 = env;
            // label LABEL_156:
            v149 = NativeSupport.raw(a1);
            // goto LABEL_157;
            NativeSupport.raw(a1, v151, 2, v154);
            if (methodType == 0) {
                // goto LABEL_136;
            }
            v158 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            // goto LABEL_136;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_136;
            }
            v160 = env;
            if (self.findStatic == 0) {
                v149 = NativeSupport.raw(a1);
                // goto LABEL_157;
            }
            v329 = NativeSupport.raw(a1, aBxes);
            v148.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            v165 = env;
            v166 = NativeSupport.raw(a1, 3, Class.class, 0, v329, v158, MethodHandles.Lookup.class);
            v165 = env;
            NativeSupport.raw(a1, v166, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_155;
            }
            v171 = env;
            if (Long.TYPE == 0) {
                v177 = NativeSupport.raw(a1);
                // goto LABEL_298;
            }
            v173 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v166[1] = v173;
            v166[2] = Long.TYPE;
            // label LABEL_155:
            // label LABEL_298:
            if ((v177 instanceof Pl) == 0) {
                v192 = env;
                // goto LABEL_203;
            }
            // goto LABEL_161;
            v165 = env;
            v316 = NativeSupport.raw(a1, 3, Object.class, 0, v166);
            v316[0] = v148;
            v316[1] = "Z";
            v316[2] = v176;
            v336 = InternalUtil.invokeMethodHandle();
            v336 = InternalUtil.spreadOf();
            v322 = NewGlobalRef(v336);
            v336 = sub_46EF4360ED20(a1, 50102, v322);
            // goto LABEL_117;
            // goto LABEL_155;
            v177 = NativeSupport.raw(a1);
            // goto LABEL_298;
            NativeSupport.exceptionOccurred();
        } else {
            NativeSupport.raw(a1);
        }
        // goto LABEL_202;
        // label LABEL_113:
        v88 = NativeSupport.raw(a1);
        // goto LABEL_114;
    }

    public float H() {
        // non-native method; body present in original jar bytecode
        return 0.0f;
    }

    // native EA: 0x46ef39404850  (()Ljava/lang/String;)
    // lift confidence: low
    public String g() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v27;
            long v28;
            long v32;
            long v42;
            long v44;
            long v51;
            long v56;
            long v62;
            long v65;
            long v67;
            long v73;
            long v76;
            long v77;
            long v81;
            long v89;
            long v93;
            long v98;
            long v100;
            long v104;
            long v106;
            long v112;
            long v115;
            long v118;
            long v119;
            long v125;
            long v126;
            long v130;
            long v132;
            long v133;
            long v135;
            long v138;
            long v142;
            long v144;
            long v149;
            long v150;
            long v155;
            long v157;
            long v160;
            long v161;
            long v163;
            long v165;
            long v170;
            long v171;
            long v175;
            long v176;
            long v179;
            long v181;
            long v188;
            long v193;
            long v202;
            long v204;
            long v210;
            long v213;
            long v218;
            long v219;
            long v223;
            byte v225;
            long v232;
            long v233;
            long v237;
            long v244;
            long v246;
            long v253;
            long v260;
            long v261;
            long v267;
            long v270;
            long v271;
            long v277;
            long v282;
            long v283;
            long v285;
            long v287;
            long v288;
            long v292;
            long v293;
            long v299;
            long v300;
            long v304;
            long v306;
            long v307;
            byte v310;
            long v312;
            long v315;
            long v319;
            long v321;
            long v326;
            long v327;
            long v332;
            long v334;
            long v337;
            long v338;
            long v341;
            long v342;
            long v348;
            long v349;
            long v353;
            long v355;
            long v356;
            long v358;
            long v365;
            long v367;
            long v372;
            long v373;
            long v378;
            long v380;
            long v383;
            long v384;
            long v391;
            long v392;
            long v396;
            long v398;
            long v400;
            long v407;
            long v412;
            long v421;
            long v423;
            long v429;
            long v432;
            long v438;
            long v442;
            long v444;
            long v451;
            long v456;
            long v465;
            long v467;
            long v473;
            long v475;
            long v476;
            long v481;
            long v485;
            long v490;
            long v491;
            long v495;
            long v496;
            long v498;
            long v500;
            long v502;
            long v509;
            long v514;
            long v526;
            long v528;
            long v534;
            long v537;
            long v540;
            long v546;
            long v550;
            long v556;
            long v561;
            long v566;
            long v568;
            long v575;
            long v576;
            long v577;
            long v579;
            long v582;
            long v584;

        v576 = COERCE_DOUBLE(gZ.a);
        v7 = v576 ^ 0x17608C7D604A;
        v576 = 1.0747194236120704e-252;
        if (((int)(NativeSupport.raw(50112, v575))) == 0) {
            v42 = Object.lookup();
            return null;
            v44 = new Class[3];
            v44[0] = MethodHandles.Lookup.class;
            v44[1] = String.class;
            v44[2] = MethodType.class;
            v51 = MethodType.methodType();
            v579 = v42.findStatic();
            return null;
            v56 = new Class[2];
            v62 = GetStaticObjectField(Long.class);
            v56[0] = v62;
            v56[1] = Long.TYPE;
            v65 = MethodType.methodType();
            v67 = new Object[3];
            v67[0] = v42;
            v67[1] = "Z";
            v67[2] = v65;
            v575 = InternalUtil.invokeMethodHandle();
            v575 = InternalUtil.spreadOf();
            v73 = NewGlobalRef(v575);
            v575 = sub_46EF4360ED20(a1, 50112, v73);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (self == 0) {
        }
        if (v19 == 0) {
            // goto LABEL_193;
        }
        v577 = 0;
        if (((int)(NativeSupport.raw(50113, v575))) != 0) {
            // goto LABEL_24;
        }
        if (Object.class == 0) {
            // goto LABEL_77;
        }
        if (lookup == 0) {
            // goto LABEL_77;
        }
        v76 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_77;
        }
        if (bN.class == 0) {
            // goto LABEL_77;
        }
        // goto LABEL_77;
        v27 = env;
        if (Class.class == 0) {
            // goto LABEL_106;
        }
        v81 = NativeSupport.raw(a1, 4, Class.class, 0);
        v27 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_106;
        }
        NativeSupport.raw(a1, v81, 0, MethodHandles.Lookup.class);
        v27 = env;
        if (String.class == 0) {
            // goto LABEL_106;
        }
        NativeSupport.raw(a1, v81, 1, String.class);
        v27 = env;
        if (MethodType.class == 0) {
            // goto LABEL_106;
        }
        NativeSupport.raw(a1, v81, 2, MethodType.class);
        v27 = env;
        if (Object[].class == 0) {
            // goto LABEL_106;
        }
        NativeSupport.raw(a1, v81, 3, Object[].class);
        if (MethodType.class == 0) {
            // goto LABEL_77;
        }
        if (MethodType.methodType == 0) {
            // goto LABEL_77;
        }
        v89 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_77;
        }
        if (SwitchBootstraps.class == 0) {
            // goto LABEL_77;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_77;
        }
        v93 = env;
        if (self.findStatic == 0) {
            v77 = NativeSupport.raw(a1);
            // goto LABEL_107;
        }
        NativeSupport.raw(a1, "typeSwitch");
        v76.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_77;
        }
        if (Integer.class == 0) {
            // goto LABEL_77;
        }
        v98 = env;
        if (Integer.TYPE == 0) {
            v77 = NativeSupport.raw(a1);
            // label LABEL_107:
            v115 = env;
            if (Pl.class == 0) {
                // goto LABEL_298;
            }
            if ((NativeSupport.raw(a1, v77, Pl.class)) == 0) {
                if ((v77 instanceof Pl) == 0) {
                    // goto LABEL_382;
                }
                // label LABEL_151:
                // label LABEL_152:
                if (((int)(NativeSupport.raw(50116, v575))) == 0) {
                    v179 = Object.lookup();
                    return null;
                    v181 = new Class[3];
                    v181[0] = MethodHandles.Lookup.class;
                    v181[1] = String.class;
                    v181[2] = MethodType.class;
                    v188 = MethodType.methodType();
                    return null;
                    v179.findStatic();
                    return null;
                    v193 = new Class[3];
                    v193[0] = Object.class;
                    v193[1] = Long.TYPE;
                    v193[2] = Long.TYPE;
                    v202 = MethodType.methodType();
                    v204 = new Object[3];
                    v204[0] = v179;
                    v204[1] = "Z";
                    v204[2] = v202;
                    v575 = InternalUtil.invokeMethodHandle();
                    v575 = InternalUtil.spreadOf();
                    v210 = NewGlobalRef(v575);
                    v575 = sub_46EF4360ED20(a1, 50116, v210);
                }
                v165 = new Object[3];
                v165[0] = v77;
                v170 = Long.valueOf();
                v165[1] = v170;
                v171 = Long.valueOf();
                v165[2] = v171;
                v175 = InternalUtil.invokeSpread();
                if (v175 != 0.0) {
                    // label LABEL_163:
                    v176 = env;
                    // label LABEL_383:
                    NativeSupport.raw(a1);
                    return null;
                }
                // goto LABEL_263;
            }
            if (((int)(NativeSupport.raw(50115, v575))) != 0) {
                // label LABEL_110:
                v118 = env;
                v119 = NativeSupport.raw(a1, 3, Object.class, 0);
                v119[0] = v77;
                v125 = Long.valueOf();
                v119[1] = v125;
                v126 = Long.valueOf();
                v119[2] = v126;
                v130 = InternalUtil.invokeSpread();
                if (v130 == 0.0) {
                    v285 = env;
                    if (NullPointerException.class == 0) {
                        v133 = NativeSupport.raw(a1);
                        // goto LABEL_149;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                } else {
                    Throw();
                }
                // goto LABEL_128;
                // goto LABEL_148;
            }
            // label LABEL_128:
            v133 = NativeSupport.exceptionOccurred();
            // label LABEL_149:
            v163 = env;
            if (Pl.class == 0) {
                // goto LABEL_381;
            }
            if ((NativeSupport.raw(a1, v133, Pl.class)) == 0) {
                // goto LABEL_382;
            }
            // goto LABEL_151;
            v118 = env;
            if (Class.class == 0) {
                // goto LABEL_148;
            }
            v135 = NativeSupport.raw(a1, 3, Class.class, 0);
            v118 = env;
            // label LABEL_148:
            v133 = NativeSupport.raw(a1);
            // goto LABEL_149;
            NativeSupport.raw(a1, v135, 2, v138);
            if (methodType == 0) {
                // goto LABEL_128;
            }
            v142 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_128;
            }
            // goto LABEL_128;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_128;
            }
            v144 = env;
            if (self.findStatic == 0) {
                v133 = NativeSupport.raw(a1);
                // goto LABEL_149;
            }
            v561 = NativeSupport.raw(a1, aBxes);
            v132.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_128;
            }
            if (Pl.class == 0) {
                // goto LABEL_363;
            }
            v149 = env;
            v150 = NativeSupport.raw(a1, 3, Class.class, 0, v561, v142, MethodHandles.Lookup.class);
            v149 = env;
            NativeSupport.raw(a1, v150, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_147;
            }
            v155 = env;
            if (Long.TYPE == 0) {
                v161 = NativeSupport.raw(a1);
                // goto LABEL_427;
            }
            v157 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v150[1] = v157;
            v150[2] = Long.TYPE;
            // label LABEL_147:
            // label LABEL_427:
            if ((v161 instanceof Pl) == 0) {
                // goto LABEL_556;
            }
            // goto LABEL_152;
            v149 = env;
            v432 = NativeSupport.raw(a1, 3, Object.class, 0, v150);
            v432[0] = v132;
            v432[1] = "Z";
            v432[2] = v160;
            v575 = InternalUtil.invokeMethodHandle();
            v575 = InternalUtil.spreadOf();
            v438 = NewGlobalRef(v575);
            v575 = sub_46EF4360ED20(a1, 50115, v438);
            // goto LABEL_110;
            // goto LABEL_147;
            v161 = NativeSupport.raw(a1);
            // goto LABEL_427;
        }
        v584 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v27 = env;
        if (Class.class == 0) {
            // goto LABEL_106;
        }
        v100 = NativeSupport.raw(a1, 2, Class.class, 0);
        v27 = env;
        if (AY.class == 0) {
            // goto LABEL_106;
        }
        NativeSupport.raw(a1, v100, 0, AY.class);
        v100[1] = Integer.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_77;
        }
        v104 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_77;
        }
        v27 = env;
        if (Object.class == 0) {
            // goto LABEL_106;
        }
        v106 = NativeSupport.raw(a1, 5, Object.class, 0, v100, v89);
        v106[0] = v76;
        v106[1] = "typeSwitch";
        v106[2] = v104;
        v106[3] = bN.class;
        v106[4] = bJ.class;
        if (InternalUtil.class == 0) {
            // goto LABEL_77;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_77;
        }
        v575 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_77;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_77;
        }
        v575 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_77;
        }
        v112 = NewGlobalRef(v575);
        v575 = sub_46EF4360ED20(a1, 50113, v112);
        // label LABEL_24:
        v27 = env;
        if (Object.class == 0) {
            // label LABEL_106:
            v77 = NativeSupport.raw(a1);
            // goto LABEL_107;
        }
        v28 = NativeSupport.raw(a1, 2, Object.class, 0);
        v28[0] = v161;
        if (Integer.class == 0) {
            // goto LABEL_77;
        }
        if (Integer.class == 0) {
            // goto LABEL_77;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_77;
        }
        v32 = Integer.valueOf();
        v28[1] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_77;
        }
        // label LABEL_77:
        v77 = NativeSupport.exceptionOccurred();
        // goto LABEL_107;
        if (((int)v161) != 0) {
            if (((int)v161) != 1) {
                // label LABEL_254:
                v161 = NAN;
                // goto LABEL_255;
                v287 = env;
                if (NullPointerException.class == 0) {
                    v283 = NativeSupport.raw(a1);
                    // goto LABEL_295;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_255:
                v282 = env;
                v576 = NativeSupport.raw(a1, Double.class, Double.compare, v161);
                if (NativeSupport.hasException()) {
                    v283 = NativeSupport.exceptionOccurred();
                    // goto LABEL_295;
                }
                if (((int)v576) == 0) {
                    // label LABEL_469:
                    self = COERCE_DOUBLE(self.z);
                    return null;
                }
                if (self == 0) {
                    v475 = env;
                    if (NullPointerException.class == 0) {
                        // label LABEL_532:
                        v356 = NativeSupport.raw(a1);
                        // label LABEL_365:
                        v163 = env;
                        if ((NativeSupport.raw(a1, v356, Pl.class)) != 0) {
                            // label LABEL_368:
                            if (((int)(NativeSupport.raw(50162, v575))) == 0) {
                                v398 = Object.lookup();
                                return null;
                                v400 = new Class[3];
                                v400[0] = MethodHandles.Lookup.class;
                                v400[1] = String.class;
                                v400[2] = MethodType.class;
                                v407 = MethodType.methodType();
                                return null;
                                v398.findStatic();
                                return null;
                                v412 = new Class[3];
                                v412[0] = Object.class;
                                v412[1] = Long.TYPE;
                                v412[2] = Long.TYPE;
                                v421 = MethodType.methodType();
                                v423 = new Object[3];
                                v423[0] = v398;
                                v423[1] = "Z";
                                v423[2] = v421;
                                v575 = InternalUtil.invokeMethodHandle();
                                v575 = InternalUtil.spreadOf();
                                v429 = NewGlobalRef(v575);
                                v575 = sub_46EF4360ED20(a1, 50162, v429);
                            }
                            v237 = new Object[3];
                            v237[0] = v356;
                            // goto LABEL_371;
                        }
                        // label LABEL_382:
                        v176 = env;
                        // goto LABEL_383;
                        // goto LABEL_381;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_342;
                    }
                }
                if (gZ.class == 0) {
                    // goto LABEL_342;
                }
                if (self.V == 0) {
                    // goto LABEL_342;
                }
                v356.V = /*value unresolved*/ 0;
                if (NativeSupport.hasException()) {
                    // goto LABEL_342;
                }
                // goto LABEL_212;
                v283 = NativeSupport.raw(a1);
                // label LABEL_295:
                v115 = env;
                if ((NativeSupport.raw(a1, v283, Pl.class)) == 0) {
                    v310 = v283 instanceof Pl;
                    // label LABEL_323:
                    if (v310 == 0) {
                        // goto LABEL_382;
                    }
                    // goto LABEL_324;
                }
                // label LABEL_272:
                if (((int)(NativeSupport.raw(50121, v575))) != 0) {
                    // goto LABEL_273;
                }
                // label LABEL_290:
                v307 = NativeSupport.exceptionOccurred();
                // label LABEL_321:
                v163 = env;
                if (Pl.class == 0) {
                    // goto LABEL_381;
                }
                v310 = NativeSupport.raw(a1, v307, Pl.class);
                // goto LABEL_323;
                v292 = env;
                if (Class.class == 0) {
                    // goto LABEL_320;
                }
                v312 = NativeSupport.raw(a1, 3, Class.class, 0);
                v292 = env;
                // label LABEL_320:
                v307 = NativeSupport.raw(a1);
                // goto LABEL_321;
                NativeSupport.raw(a1, v312, 2, v315);
                if (methodType == 0) {
                    // goto LABEL_290;
                }
                v319 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_290;
                }
                // goto LABEL_290;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_290;
                }
                v321 = env;
                if (self.findStatic == 0) {
                    v307 = NativeSupport.raw(a1);
                    // goto LABEL_321;
                }
                v566 = NativeSupport.raw(a1, aBxes);
                v306.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_290;
                }
                v326 = env;
                v327 = NativeSupport.raw(a1, 3, Class.class, 0, v566, v319, MethodHandles.Lookup.class);
                v326 = env;
                NativeSupport.raw(a1, v327, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_319;
                }
                v332 = env;
                if (Long.TYPE == 0) {
                    v338 = NativeSupport.raw(a1);
                    // goto LABEL_544;
                }
                v334 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v327[1] = v334;
                v327[2] = Long.TYPE;
                // label LABEL_319:
                // label LABEL_544:
                if ((v338 instanceof Pl) == 0) {
                    // goto LABEL_556;
                }
                // label LABEL_325:
                if (((int)(NativeSupport.raw(50122, v575))) != 0) {
                    // goto LABEL_326;
                }
                if (Object.class == 0) {
                    // goto LABEL_342;
                }
                if (lookup == 0) {
                    // goto LABEL_342;
                }
                v355 = Object.lookup();
                // goto LABEL_342;
                v341 = env;
                if (Class.class == 0) {
                    // goto LABEL_364;
                }
                v358 = NativeSupport.raw(a1, 3, Class.class, 0);
                v341 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_364;
                }
                NativeSupport.raw(a1, v358, 0, MethodHandles.Lookup.class);
                v341 = env;
                if (String.class == 0) {
                    // goto LABEL_364;
                }
                NativeSupport.raw(a1, v358, 1, String.class);
                v341 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_364;
                }
                NativeSupport.raw(a1, v358, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_342;
                }
                v365 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_342;
                }
                // goto LABEL_342;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_342;
                }
                v367 = env;
                if (self.findStatic == 0) {
                    v356 = NativeSupport.raw(a1);
                    // goto LABEL_365;
                }
                v568 = NativeSupport.raw(a1, aBxes);
                v355.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_342;
                }
                v372 = env;
                v373 = NativeSupport.raw(a1, 3, Class.class, 0, v568, v365, MethodHandles.Lookup.class);
                v372 = env;
                NativeSupport.raw(a1, v373, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_362:
                    v384 = NativeSupport.exceptionOccurred();
                    // goto LABEL_554;
                }
                v378 = env;
                if (Long.TYPE == 0) {
                    v384 = NativeSupport.raw(a1);
                    // goto LABEL_554;
                }
                v380 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v373[1] = v380;
                v373[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_362;
                }
                v383 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_362;
                }
                v372 = env;
                v550 = NativeSupport.raw(a1, 3, Object.class, 0, v373);
                v550[0] = v355;
                v550[1] = "Z";
                v550[2] = v383;
                v575 = InternalUtil.invokeMethodHandle();
                v575 = InternalUtil.spreadOf();
                v556 = NewGlobalRef(v575);
                v575 = sub_46EF4360ED20(a1, 50122, v556);
                // label LABEL_326:
                v341 = env;
                v342 = NativeSupport.raw(a1, 3, Object.class, 0);
                v342[0] = v338;
                if (Long.class == 0) {
                    // goto LABEL_342;
                }
                if (Long.class == 0) {
                    // goto LABEL_342;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_342;
                }
                v348 = Long.valueOf();
                v342[1] = v348;
                if (NativeSupport.hasException()) {
                    // goto LABEL_342;
                }
                v349 = Long.valueOf();
                v342[2] = v349;
                if (NativeSupport.hasException()) {
                    // goto LABEL_342;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_342;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_342;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_342;
                }
                v353 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_342;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_342;
                }
                if (v353 != 0.0) {
                    Throw();
                    // label LABEL_342:
                    v356 = NativeSupport.exceptionOccurred();
                    // goto LABEL_365;
                }
                v475 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_342;
                // goto LABEL_532;
                // label LABEL_364:
                v356 = NativeSupport.raw(a1);
                // goto LABEL_365;
                // goto LABEL_362;
                v384 = NativeSupport.raw(a1);
                // label LABEL_554:
                if ((v384 instanceof Pl) != 0) {
                    // goto LABEL_368;
                }
                // label LABEL_556:
                v176 = env;
                // goto LABEL_383;
                // goto LABEL_363;
                v326 = env;
                v540 = NativeSupport.raw(a1, 3, Object.class, 0, v327);
                v540[0] = v306;
                v540[1] = "Z";
                v540[2] = v337;
                v575 = InternalUtil.invokeMethodHandle();
                v575 = InternalUtil.spreadOf();
                v546 = NewGlobalRef(v575);
                v575 = sub_46EF4360ED20(a1, 50121, v546);
                // label LABEL_273:
                v292 = env;
                v293 = NativeSupport.raw(a1, 3, Object.class, 0);
                v293[0] = v384;
                v299 = Long.valueOf();
                v293[1] = v299;
                v300 = Long.valueOf();
                v293[2] = v300;
                v304 = InternalUtil.invokeSpread();
                if (v304 == 0.0) {
                    v537 = env;
                    if (NullPointerException.class == 0) {
                        v307 = NativeSupport.raw(a1);
                        // goto LABEL_321;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                } else {
                    Throw();
                }
                // goto LABEL_290;
                // goto LABEL_320;
                // goto LABEL_319;
                v338 = NativeSupport.raw(a1);
                // goto LABEL_544;
                // label LABEL_363:
                NativeSupport.exceptionOccurred();
                // goto LABEL_299;
                // goto LABEL_298;
                v288 = NativeSupport.exceptionOccurred();
                v115 = env;
                if ((NativeSupport.raw(a1, v288, Pl.class)) == 0) {
                    if ((v288 instanceof Pl) == 0) {
                        // goto LABEL_382;
                    }
                    // label LABEL_324:
                    // goto LABEL_325;
                }
                // goto LABEL_272;
                // label LABEL_298:
                NativeSupport.raw(a1);
                // label LABEL_299:
                // goto LABEL_382;
            }
            if ((self.R instanceof bJ) != 0) {
                if (self != 0.0) {
                    v576 = self.u();
                    // goto LABEL_254;
                }
                // goto LABEL_263;
            }
            // goto LABEL_223;
        }
        // label LABEL_193:
        if ((self.R instanceof bN) == 0) {
            // label LABEL_223:
            // label LABEL_224:
            // goto LABEL_225;
        }
        if (((int)(NativeSupport.raw(50117, v575))) == 0) {
            v244 = Object.lookup();
            return null;
            v246 = new Class[3];
            v246[0] = MethodHandles.Lookup.class;
            v246[1] = String.class;
            v246[2] = MethodType.class;
            v253 = MethodType.methodType();
            return null;
            v244.findStatic();
            v260 = new Class[3];
            v261 = env;
            NativeSupport.raw(a1, v260, 0, Object.class);
            v267 = GetStaticObjectField(Long.class);
            v260[1] = v267;
            v260[2] = Long.TYPE;
            v270 = MethodType.methodType();
            v271 = new Object[3];
            v271[0] = v244;
            v271[1] = "P";
            v271[2] = v270;
            v575 = InternalUtil.invokeMethodHandle();
            v575 = InternalUtil.spreadOf();
            v277 = NewGlobalRef(v575);
            v575 = sub_46EF4360ED20(a1, 50117, v277);
        }
        v213 = new Object[3];
        v213[0] = self.R;
        v218 = Long.valueOf();
        v213[1] = v218;
        v219 = Long.valueOf();
        v213[2] = v219;
        v223 = InternalUtil.invokeSpread();
        v225 = v223 instanceof Double;
        if (v225 == 0) {
            // goto LABEL_224;
        }
        if (v223 == 0.0) {
            // label LABEL_263:
            // label LABEL_225:
            // goto LABEL_226;
        }
        v223 = v223.doubleValue();
        // goto LABEL_254;
        // label LABEL_212:
        if (Double.class == 0) {
            // goto LABEL_216;
        }
        if (Double.class == 0) {
            // goto LABEL_216;
        }
        v232 = env;
        if (Double.isNaN == 0) {
            v233 = NativeSupport.raw(a1);
            // label LABEL_217:
            v163 = env;
            if ((NativeSupport.raw(a1, v233, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(50166, v575))) == 0) {
                    v442 = Object.lookup();
                    return null;
                    v444 = new Class[3];
                    v444[0] = MethodHandles.Lookup.class;
                    v444[1] = String.class;
                    v444[2] = MethodType.class;
                    v451 = MethodType.methodType();
                    return null;
                    v442.findStatic();
                    return null;
                    v456 = new Class[3];
                    v456[0] = Object.class;
                    v456[1] = Long.TYPE;
                    v456[2] = Long.TYPE;
                    v465 = MethodType.methodType();
                    v467 = new Object[3];
                    v467[0] = v442;
                    v467[1] = "Z";
                    v467[2] = v465;
                    v575 = InternalUtil.invokeMethodHandle();
                    v575 = InternalUtil.spreadOf();
                    v473 = NewGlobalRef(v575);
                    v575 = sub_46EF4360ED20(a1, 50166, v473);
                }
                v237 = new Object[3];
                v237[0] = v233;
                // label LABEL_371:
                v391 = Long.valueOf();
                v237[1] = v391;
                v392 = Long.valueOf();
                v237[2] = v392;
                v396 = InternalUtil.invokeSpread();
                if (v396 == 0.0) {
                    // label LABEL_226:
                    return null;
                }
                // goto LABEL_163;
            }
            // goto LABEL_382;
            // label LABEL_381:
            NativeSupport.raw(a1);
            // goto LABEL_382;
        }
        v577 = NativeSupport.raw(a1, Double.class, Double.isNaN, &0xB85243CFCAEAA0B);
        if (NativeSupport.hasException()) {
            // label LABEL_216:
            v233 = NativeSupport.exceptionOccurred();
            // goto LABEL_217;
        }
        if (((int)v577) != 0) {
            if (((int)(NativeSupport.raw(50165, v582))) != 0) {
            } else {
                v496 = NativeSupport.newString(0);
                if (String.class == 0) {
                    // goto LABEL_216;
                }
                if (self.intern == 0) {
                    // goto LABEL_216;
                }
                v582 = v496.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_216;
                }
                v498 = NewGlobalRef(v582);
                v476 = sub_46EF4360ED20(a1, 50165, v498);
            }
        } else {
            if (((int)(NativeSupport.raw(50168, v575))) == 0) {
                v500 = Object.lookup();
                return null;
                v502 = new Class[3];
                v502[0] = MethodHandles.Lookup.class;
                v502[1] = String.class;
                v502[2] = MethodType.class;
                v509 = MethodType.methodType();
                return null;
                v579 = v500.findStatic();
                return null;
                v514 = new Class[3];
                v514[0] = Double.TYPE;
                v514[1] = Long.TYPE;
                v514[2] = Long.TYPE;
                v526 = MethodType.methodType();
                v528 = new Object[3];
                v528[0] = v500;
                v528[1] = "Z";
                v528[2] = v526;
                v575 = InternalUtil.invokeMethodHandle();
                v575 = InternalUtil.spreadOf();
                v534 = NewGlobalRef(v575);
                v575 = sub_46EF4360ED20(a1, 50168, v534);
            }
            v481 = new Object[3];
            v485 = Double.valueOf();
            v481[0] = v485;
            v490 = Long.valueOf();
            v481[1] = v490;
            v491 = Long.valueOf();
            v481[2] = v491;
            v495 = InternalUtil.invokeSpread();
        }
        v396.z = v495;
        // goto LABEL_469;
    }

    // native EA: 0x46ef3940afc0  (()Ljava/lang/String;)
    // lift confidence: low
    public String J() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v22;
            double v25;
            long v31;
            long v32;
            long v35;
            long v37;
            long v42;
            long v43;
            long v47;
            long v50;
            long v52;
            long v59;
            long v64;
            long v70;
            long v73;
            long v75;
            long v81;
            long v83;
            long v84;
            long v87;
            long v90;
            long v91;
            long v97;
            long v98;
            long v102;
            long v104;
            long v105;
            long v107;
            long v110;
            long v114;
            long v116;
            long v121;
            long v122;
            long v127;
            long v129;
            long v132;
            long v133;
            long v136;
            long v141;
            long v142;
            long v146;
            long v147;
            long v150;
            long v152;
            long v159;
            long v164;
            long v173;
            long v175;
            long v181;
            long v186;
            long v190;
            long v191;
            long v196;
            long v197;
            long v203;
            long v204;
            long v208;
            long v210;
            long v211;
            long v213;
            long v215;
            long v222;
            long v227;
            long v236;
            long v238;
            long v244;
            long v246;
            long v249;
            long v253;
            long v255;
            long v260;
            long v261;
            long v266;
            long v268;
            long v271;
            long v272;
            long v275;
            long v276;
            long v282;
            long v283;
            long v287;
            long v289;
            long v290;
            long v295;
            long v302;
            long v304;
            long v309;
            long v310;
            long v315;
            long v317;
            long v320;
            long v321;
            long v326;
            long v328;
            long v335;
            long v340;
            long v349;
            long v351;
            long v357;
            long v359;
            long v363;
            long v368;
            long v369;
            long v373;
            long v374;
            long v376;
            long v378;
            long v380;
            long v387;
            long v392;
            long v397;
            long v406;
            long v408;
            long v414;
            long v417;
            long v420;
            long v422;
            long v425;
            long v431;
            long v435;
            long v441;
            long v445;
            long v451;
            long v456;
            long v460;
            long v462;
            long v468;
            long v469;
            long v470;
            double v471;
            long v474;

        v7 = gZ.a ^ 0x32CA3FA9CB4D;
        if (((int)(NativeSupport.raw(50110, v468))) == 0) {
            v50 = Object.lookup();
            return null;
            v52 = new Class[3];
            v52[0] = MethodHandles.Lookup.class;
            v52[1] = String.class;
            v52[2] = MethodType.class;
            v59 = MethodType.methodType();
            v469 = v50.findStatic();
            return null;
            v64 = new Class[2];
            v70 = GetStaticObjectField(Long.class);
            v64[0] = v70;
            v64[1] = Long.TYPE;
            v73 = MethodType.methodType();
            v75 = new Object[3];
            v75[0] = v50;
            v75[1] = "Z";
            v75[2] = v73;
            v468 = InternalUtil.invokeMethodHandle();
            v468 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v468);
            v468 = sub_46EF4360ED20(a1, 50110, v81);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (v19 == 0.0) {
            // goto LABEL_24;
        }
        if (self == 0.0) {
            v83 = env;
            if (NullPointerException.class == 0) {
                v84 = NativeSupport.raw(a1);
                // label LABEL_78:
                v87 = env;
                if (Pl.class == 0) {
                    // goto LABEL_200;
                }
                if ((NativeSupport.raw(a1, v84, Pl.class)) == 0) {
                    if ((v84 instanceof Pl) == 0) {
                        // goto LABEL_319;
                    }
                    // label LABEL_123:
                    // goto LABEL_124;
                }
                v471 = -4.297483949559458e-152;
                if (((int)(NativeSupport.raw(50111, v468))) != 0) {
                    // label LABEL_81:
                    v90 = env;
                    v91 = NativeSupport.raw(a1, 3, Object.class, 0, v9);
                    v91[0] = v84;
                    v97 = Long.valueOf();
                    v91[1] = v97;
                    v98 = Long.valueOf();
                    v91[2] = v98;
                    v102 = InternalUtil.invokeSpread();
                    if (v102 != 0) {
                        Throw();
                    } else {
                        v420 = env;
                        if (NullPointerException.class == 0) {
                            v105 = NativeSupport.raw(a1);
                            // goto LABEL_121;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_99;
                    // goto LABEL_120;
                }
                // label LABEL_99:
                v105 = NativeSupport.exceptionOccurred();
                // label LABEL_121:
                v35 = env;
                if (Pl.class == 0) {
                    // goto LABEL_318;
                }
                if ((NativeSupport.raw(a1, v105, Pl.class)) == 0) {
                    // goto LABEL_319;
                }
                // goto LABEL_123;
                v90 = env;
                if (Class.class == 0) {
                    // goto LABEL_120;
                }
                v107 = NativeSupport.raw(a1, 3, Class.class, 0);
                v90 = env;
                // label LABEL_120:
                v105 = NativeSupport.raw(a1);
                // goto LABEL_121;
                NativeSupport.raw(a1, v107, 2, v110);
                if (methodType == 0) {
                    // goto LABEL_99;
                }
                v114 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_99;
                }
                // goto LABEL_99;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_99;
                }
                v116 = env;
                if (self.findStatic == 0) {
                    v105 = NativeSupport.raw(a1);
                    // goto LABEL_121;
                }
                v456 = NativeSupport.raw(a1, aBxes);
                v104.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_99;
                }
                if (Pl.class == 0) {
                    // goto LABEL_409;
                }
                v121 = env;
                v122 = NativeSupport.raw(a1, 3, Class.class, 0, v456, v114);
                v121 = env;
                NativeSupport.raw(a1, v122, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_119;
                }
                v127 = env;
                if (Long.TYPE == 0) {
                    v133 = NativeSupport.raw(a1);
                    // goto LABEL_428;
                }
                v129 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v122[1] = v129;
                v122[2] = Long.TYPE;
                // label LABEL_119:
                // label LABEL_428:
                if ((v133 instanceof Pl) == 0) {
                    // goto LABEL_452;
                }
                // label LABEL_124:
                v471 = -4.297483949559458e-152;
                if (((int)(NativeSupport.raw(50114, v468))) == 0) {
                    v150 = Object.lookup();
                    return null;
                    v152 = new Class[3];
                    v152[0] = MethodHandles.Lookup.class;
                    v152[1] = String.class;
                    v152[2] = MethodType.class;
                    v159 = MethodType.methodType();
                    return null;
                    v150.findStatic();
                    return null;
                    v164 = new Class[3];
                    v164[0] = Object.class;
                    v164[1] = Long.TYPE;
                    v164[2] = Long.TYPE;
                    v173 = MethodType.methodType();
                    v175 = new Object[3];
                    v175[0] = v150;
                    v175[1] = "Z";
                    v175[2] = v173;
                    v468 = InternalUtil.invokeMethodHandle();
                    v468 = InternalUtil.spreadOf();
                    v181 = NewGlobalRef(v468);
                    v468 = sub_46EF4360ED20(a1, 50114, v181);
                }
                v136 = new Object[3];
                v136[0] = v133;
                // label LABEL_127:
                v141 = Long.valueOf();
                v136[1] = v141;
                v142 = Long.valueOf();
                v136[2] = v142;
                v146 = InternalUtil.invokeSpread();
                if (v146 != 0) {
                    // label LABEL_135:
                    v147 = env;
                    // label LABEL_320:
                    NativeSupport.raw(a1);
                    return null;
                }
                // label LABEL_164:
                // goto LABEL_165;
                v121 = env;
                v425 = NativeSupport.raw(a1, 3, Object.class, 0, v122);
                v425[0] = v104;
                v425[1] = "Z";
                v425[2] = v132;
                v468 = InternalUtil.invokeMethodHandle();
                v468 = InternalUtil.spreadOf();
                v431 = NewGlobalRef(v468);
                v468 = sub_46EF4360ED20(a1, 50111, v431);
                // goto LABEL_81;
                // goto LABEL_119;
                v133 = NativeSupport.raw(a1);
                // goto LABEL_428;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_77;
            }
        }
        // label LABEL_77:
        v84 = NativeSupport.exceptionOccurred();
        // goto LABEL_78;
        if (v146 == 0) {
            // goto LABEL_167;
        }
        if ((v146 instanceof v22) == 0) {
            // goto LABEL_167;
        }
        // label LABEL_24:
        if (self == 0) {
            // goto LABEL_164;
        }
        v25 = self.j();
        v470 = (int)v25;
        if (v19 == 0.0) {
            // goto LABEL_29;
        }
        // label LABEL_167:
        if (self == 0.0) {
            v190 = env;
            if (NullPointerException.class == 0) {
                v191 = NativeSupport.raw(a1);
                // goto LABEL_184;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_183;
            }
        }
        if (gZ.class == 0) {
            // goto LABEL_183;
        }
        if (self.g == 0) {
            // goto LABEL_183;
        }
        v471 = COERCE_DOUBLE(self).g;
        if (NativeSupport.hasException()) {
            // goto LABEL_183;
        }
        if (Double.class == 0) {
            // goto LABEL_183;
        }
        if (Double.class == 0) {
            // goto LABEL_183;
        }
        v186 = env;
        if (Double.compare == 0) {
            v191 = NativeSupport.raw(a1);
            // label LABEL_184:
            v87 = env;
            if ((NativeSupport.raw(a1, v191, Pl.class)) == 0) {
                if ((v191 instanceof Pl) == 0) {
                    // goto LABEL_319;
                }
                // label LABEL_260:
                // goto LABEL_261;
            }
            v471 = -4.297483949559458e-152;
            if (((int)(NativeSupport.raw(50118, v468))) != 0) {
                // label LABEL_187:
                v196 = env;
                v197 = NativeSupport.raw(a1, 3, Object.class, 0);
                v197[0] = v191;
                v203 = Long.valueOf();
                v197[1] = v203;
                v204 = Long.valueOf();
                v197[2] = v204;
                v208 = InternalUtil.invokeSpread();
                if (v208 != 0) {
                    Throw();
                } else {
                    v422 = env;
                    if (NullPointerException.class == 0) {
                        v211 = NativeSupport.raw(a1);
                        // goto LABEL_258;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_207;
                // goto LABEL_257;
            }
            // label LABEL_207:
            v211 = NativeSupport.exceptionOccurred();
            // label LABEL_258:
            v35 = env;
            if (Pl.class == 0) {
                // goto LABEL_318;
            }
            if ((NativeSupport.raw(a1, v211, Pl.class)) == 0) {
                // goto LABEL_319;
            }
            // goto LABEL_260;
            v196 = env;
            if (Class.class == 0) {
                // goto LABEL_257;
            }
            v246 = NativeSupport.raw(a1, 3, Class.class, 0);
            v196 = env;
            // label LABEL_257:
            v211 = NativeSupport.raw(a1);
            // goto LABEL_258;
            NativeSupport.raw(a1, v246, 2, v249);
            if (methodType == 0) {
                // goto LABEL_207;
            }
            v253 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_207;
            }
            // goto LABEL_207;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_207;
            }
            v255 = env;
            if (self.findStatic == 0) {
                v211 = NativeSupport.raw(a1);
                // goto LABEL_258;
            }
            v460 = NativeSupport.raw(a1, aBxes);
            v210.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_207;
            }
            v260 = env;
            v261 = NativeSupport.raw(a1, 3, Class.class, 0, v460, v253);
            v260 = env;
            NativeSupport.raw(a1, v261, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_256;
            }
            v266 = env;
            if (Long.TYPE == 0) {
                v272 = NativeSupport.raw(a1);
                // goto LABEL_440;
            }
            v268 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v261[1] = v268;
            v261[2] = Long.TYPE;
            // label LABEL_256:
            // label LABEL_440:
            if ((v272 instanceof Pl) == 0) {
                // goto LABEL_452;
            }
            // label LABEL_261:
            v471 = -4.297483949559458e-152;
            if (((int)(NativeSupport.raw(50119, v468))) != 0) {
                // goto LABEL_262;
            }
            if (Object.class == 0) {
                // goto LABEL_278;
            }
            if (lookup == 0) {
                // goto LABEL_278;
            }
            v289 = Object.lookup();
            // goto LABEL_278;
            v275 = env;
            if (Class.class == 0) {
                // goto LABEL_310;
            }
            v295 = NativeSupport.raw(a1, 3, Class.class, 0);
            v275 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_310;
            }
            NativeSupport.raw(a1, v295, 0, MethodHandles.Lookup.class);
            v275 = env;
            if (String.class == 0) {
                // goto LABEL_310;
            }
            NativeSupport.raw(a1, v295, 1, String.class);
            v275 = env;
            if (MethodType.class == 0) {
                // goto LABEL_310;
            }
            NativeSupport.raw(a1, v295, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_278;
            }
            v302 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            // goto LABEL_278;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_278;
            }
            v304 = env;
            if (self.findStatic == 0) {
                v290 = NativeSupport.raw(a1);
                // goto LABEL_311;
            }
            v462 = NativeSupport.raw(a1, aBxes);
            v289.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            v309 = env;
            v310 = NativeSupport.raw(a1, 3, Class.class, 0, v462, v302);
            v309 = env;
            NativeSupport.raw(a1, v310, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_309:
                v321 = NativeSupport.exceptionOccurred();
                // goto LABEL_450;
            }
            v315 = env;
            if (Long.TYPE == 0) {
                v321 = NativeSupport.raw(a1);
                // goto LABEL_450;
            }
            v317 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v310[1] = v317;
            v310[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_309;
            }
            v320 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_309;
            }
            v309 = env;
            v445 = NativeSupport.raw(a1, 3, Object.class, 0, v310);
            v445[0] = v289;
            v445[1] = "Z";
            v445[2] = v320;
            v468 = InternalUtil.invokeMethodHandle();
            v468 = InternalUtil.spreadOf();
            v451 = NewGlobalRef(v468);
            v468 = sub_46EF4360ED20(a1, 50119, v451);
            // label LABEL_262:
            v275 = env;
            v276 = NativeSupport.raw(a1, 3, Object.class, 0);
            v276[0] = v272;
            if (Long.class == 0) {
                // goto LABEL_278;
            }
            if (Long.class == 0) {
                // goto LABEL_278;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_278;
            }
            v282 = Long.valueOf();
            v276[1] = v282;
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            v283 = Long.valueOf();
            v276[2] = v283;
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_278;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_278;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_278;
            }
            v287 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            if (v287 != 0) {
                Throw();
                // goto LABEL_278;
            }
            v417 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_278;
            // label LABEL_418:
            v290 = NativeSupport.raw(a1);
            // goto LABEL_311;
            // label LABEL_310:
            v290 = NativeSupport.raw(a1);
            // goto LABEL_311;
            // goto LABEL_309;
            v321 = NativeSupport.raw(a1);
            // label LABEL_450:
            if ((v321 instanceof Pl) != 0) {
                // label LABEL_314:
                v471 = -4.297483949559458e-152;
                if (((int)(NativeSupport.raw(50120, v468))) == 0) {
                    v326 = Object.lookup();
                    return null;
                    v328 = new Class[3];
                    v328[0] = MethodHandles.Lookup.class;
                    v328[1] = String.class;
                    v328[2] = MethodType.class;
                    v335 = MethodType.methodType();
                    return null;
                    v326.findStatic();
                    return null;
                    v340 = new Class[3];
                    v340[0] = Object.class;
                    v340[1] = Long.TYPE;
                    v340[2] = Long.TYPE;
                    v349 = MethodType.methodType();
                    v351 = new Object[3];
                    v351[0] = v326;
                    v351[1] = "Z";
                    v351[2] = v349;
                    v468 = InternalUtil.invokeMethodHandle();
                    v468 = InternalUtil.spreadOf();
                    v357 = NewGlobalRef(v468);
                    v468 = sub_46EF4360ED20(a1, 50120, v357);
                }
                v136 = new Object[3];
                v136[0] = v321;
                // goto LABEL_127;
            }
            // label LABEL_452:
            v147 = env;
            // goto LABEL_320;
            // goto LABEL_409;
            v260 = env;
            v435 = NativeSupport.raw(a1, 3, Object.class, 0, v261);
            v435[0] = v210;
            v435[1] = "Z";
            v435[2] = v271;
            v468 = InternalUtil.invokeMethodHandle();
            v468 = InternalUtil.spreadOf();
            v441 = NewGlobalRef(v468);
            v468 = sub_46EF4360ED20(a1, 50118, v441);
            // goto LABEL_187;
            // goto LABEL_256;
            v272 = NativeSupport.raw(a1);
            // goto LABEL_440;
            // label LABEL_409:
            NativeSupport.exceptionOccurred();
            // goto LABEL_201;
            // label LABEL_200:
            NativeSupport.raw(a1);
            // label LABEL_201:
            // goto LABEL_319;
        }
        v470 = NativeSupport.raw(a1, Double.class, Double.compare, v321);
        if (NativeSupport.hasException()) {
            // label LABEL_183:
            v191 = NativeSupport.exceptionOccurred();
            // goto LABEL_184;
        }
        if (((int)v470) == 0) {
            // label LABEL_287:
            return null;
        }
        if (self == 0.0) {
            v417 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_177;
            // label LABEL_278:
            v290 = NativeSupport.exceptionOccurred();
            // label LABEL_311:
            v35 = env;
            if (Pl.class == 0) {
                // goto LABEL_318;
            }
            if ((NativeSupport.raw(a1, v290, Pl.class)) == 0) {
                // goto LABEL_319;
            }
            // goto LABEL_314;
            // goto LABEL_418;
        }
        // label LABEL_177:
        if (gZ.class == 0) {
            // goto LABEL_278;
        }
        if (self.g == 0) {
            // goto LABEL_278;
        }
        v290.g = /*value unresolved*/ 0;
        if (NativeSupport.hasException()) {
            // goto LABEL_278;
        }
        // label LABEL_29:
        if (Double.class == 0) {
            // goto LABEL_33;
        }
        if (Double.class == 0) {
            // goto LABEL_33;
        }
        v31 = env;
        if (Double.isNaN == 0) {
            v32 = NativeSupport.raw(a1);
            // label LABEL_34:
            v35 = env;
            if ((NativeSupport.raw(a1, v32, Pl.class)) != 0) {
                v471 = -4.297483949559458e-152;
                if (((int)(NativeSupport.raw(50124, v468))) == 0) {
                    v213 = Object.lookup();
                    return null;
                    v215 = new Class[3];
                    v215[0] = MethodHandles.Lookup.class;
                    v215[1] = String.class;
                    v215[2] = MethodType.class;
                    v222 = MethodType.methodType();
                    return null;
                    v213.findStatic();
                    return null;
                    v227 = new Class[3];
                    v227[0] = Object.class;
                    v227[1] = Long.TYPE;
                    v227[2] = Long.TYPE;
                    v236 = MethodType.methodType();
                    v238 = new Object[3];
                    v238[0] = v213;
                    v238[1] = "Z";
                    v238[2] = v236;
                    v468 = InternalUtil.invokeMethodHandle();
                    v468 = InternalUtil.spreadOf();
                    v244 = NewGlobalRef(v468);
                    v468 = sub_46EF4360ED20(a1, 50124, v244);
                }
                v37 = new Object[3];
                v37[0] = v32;
                v42 = Long.valueOf();
                v37[1] = v42;
                v43 = Long.valueOf();
                v37[2] = v43;
                v47 = InternalUtil.invokeSpread();
                if (v47 == 0) {
                    // label LABEL_165:
                    return null;
                }
                // goto LABEL_135;
            }
            // label LABEL_319:
            v147 = env;
            // goto LABEL_320;
            // label LABEL_318:
            NativeSupport.raw(a1);
            // goto LABEL_319;
        }
        v471 = NativeSupport.raw(a1, Double.class, Double.isNaN, v471);
        if (NativeSupport.hasException()) {
            // label LABEL_33:
            v32 = NativeSupport.exceptionOccurred();
            // goto LABEL_34;
        }
        if (((int)v471) != 0) {
            if (((int)(NativeSupport.raw(50123, v474))) != 0) {
            } else {
                v374 = NativeSupport.newString(0);
                if (String.class == 0) {
                    // goto LABEL_33;
                }
                if (self.intern == 0) {
                    // goto LABEL_33;
                }
                v474 = v374.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_33;
                }
                v376 = NewGlobalRef(v474);
                v474 = COERCE_DOUBLE(sub_46EF4360ED20(a1, 50123, v376));
            }
        } else {
            if (((int)(NativeSupport.raw(50125, v468))) == 0) {
                v378 = Object.lookup();
                return null;
                v380 = new Class[3];
                v380[0] = MethodHandles.Lookup.class;
                v380[1] = String.class;
                v380[2] = MethodType.class;
                v387 = MethodType.methodType();
                return null;
                v378.findStatic();
                return null;
                v392 = new Class[3];
                v397 = env;
                NativeSupport.raw(a1, v392, 0, Double.TYPE);
                v392[1] = Long.TYPE;
                v392[2] = Long.TYPE;
                v406 = MethodType.methodType();
                v408 = new Object[3];
                v408[0] = v378;
                v408[1] = "Z";
                v408[2] = v406;
                v468 = InternalUtil.invokeMethodHandle();
                v468 = InternalUtil.spreadOf();
                v414 = NewGlobalRef(v468);
                v468 = sub_46EF4360ED20(a1, 50125, v414);
            }
            v359 = new Object[3];
            v363 = Double.valueOf();
            v359[0] = v363;
            v368 = Long.valueOf();
            v359[1] = v368;
            v369 = Long.valueOf();
            v359[2] = v369;
            v373 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        }
        v47.b = COERCE_DOUBLE(v373);
        // goto LABEL_287;
    }

    // native EA: 0x46ef394102b0  (()Ljava/lang/String;)
    // lift confidence: low
    public String a() {
            long v7;
            long v14;
            long v19;
            long v20;
            long v24;
            long v27;
            long v28;
            long v32;
            long v40;
            long v45;
            long v46;
            long v50;
            long v53;
            long v55;
            long v62;
            long v67;
            long v73;
            long v76;
            long v78;
            long v84;
            long v86;
            long v87;
            long v93;
            long v101;
            long v105;
            long v110;
            long v113;
            long v117;
            long v120;
            long v126;
            long v129;
            long v132;
            long v133;
            long v139;
            long v140;
            long v144;
            byte v145;
            long v147;
            long v148;
            long v150;
            long v153;
            long v157;
            long v159;
            long v164;
            long v165;
            long v170;
            long v172;
            long v175;
            long v176;
            long v178;
            long v180;
            long v185;
            long v186;
            long v190;
            long v191;
            long v194;
            long v196;
            long v203;
            long v208;
            long v217;
            long v219;
            long v225;
            long v228;
            long v233;
            long v234;
            long v243;
            long v245;
            long v252;
            long v257;
            long v266;
            long v268;
            long v274;
            long v275;
            long v276;
            long v279;
            long v281;
            long v283;
            long v290;
            long v295;
            long v304;
            long v306;
            long v312;
            long v313;
            long v315;
            long v321;
            long v327;
            long v334;
            long v336;
            long v338;
            long v339;
            long v340;

        v7 = gZ.a ^ 0x28D7B167005D;
        if (self == 0) {
        }
        v336 = Objects.requireNonNull(self.R);
        if (((int)(NativeSupport.raw(50126, v334))) == 0) {
            v53 = Object.lookup();
            return null;
            v55 = new Class[3];
            v55[0] = MethodHandles.Lookup.class;
            v55[1] = String.class;
            v55[2] = MethodType.class;
            v62 = MethodType.methodType();
            return null;
            v338 = v53.findStatic();
            return null;
            v67 = new Class[2];
            v73 = GetStaticObjectField(Long.class);
            v67[0] = v73;
            v67[1] = Long.TYPE;
            v76 = MethodType.methodType();
            v78 = new Object[3];
            v78[0] = v53;
            v78[1] = "Z";
            v78[2] = v76;
            v334 = InternalUtil.invokeMethodHandle();
            v334 = InternalUtil.spreadOf();
            v84 = NewGlobalRef(v334);
            v334 = sub_46EF4360ED20(a1, 50126, v84);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        if (v24 == 0) {
            // goto LABEL_203;
        }
        v336 = 0;
        if (((int)(NativeSupport.raw(50127, v334))) != 0) {
            // goto LABEL_23;
        }
        if (Object.class == 0) {
            // goto LABEL_82;
        }
        if (lookup == 0) {
            // goto LABEL_82;
        }
        v86 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_82;
        }
        if (bN.class == 0) {
            // goto LABEL_82;
        }
        if (bJ.class == 0) {
            // goto LABEL_82;
        }
        // goto LABEL_82;
        v27 = env;
        if (Class.class == 0) {
            // goto LABEL_111;
        }
        v93 = NativeSupport.raw(a1, 4, Class.class, 0);
        v27 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_111;
        }
        NativeSupport.raw(a1, v93, 0, MethodHandles.Lookup.class);
        v27 = env;
        if (String.class == 0) {
            // goto LABEL_111;
        }
        NativeSupport.raw(a1, v93, 1, String.class);
        v27 = env;
        if (MethodType.class == 0) {
            // goto LABEL_111;
        }
        NativeSupport.raw(a1, v93, 2, MethodType.class);
        v27 = env;
        if (Object[].class == 0) {
            // goto LABEL_111;
        }
        NativeSupport.raw(a1, v93, 3, Object[].class);
        if (MethodType.class == 0) {
            // goto LABEL_82;
        }
        if (MethodType.methodType == 0) {
            // goto LABEL_82;
        }
        v101 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_82;
        }
        if (SwitchBootstraps.class == 0) {
            // goto LABEL_82;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_82;
        }
        v105 = env;
        if (self.findStatic == 0) {
            v87 = NativeSupport.raw(a1);
            // goto LABEL_112;
        }
        NativeSupport.raw(a1, "typeSwitch");
        v86.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_82;
        }
        if (Integer.class == 0) {
            // goto LABEL_82;
        }
        v110 = env;
        if (Integer.TYPE == 0) {
            v87 = NativeSupport.raw(a1);
            // label LABEL_112:
            v129 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v87, Pl.class)) == 0) {
                    v145 = v87 instanceof Pl;
                    // label LABEL_157:
                    if (v145 != 0) {
                        // label LABEL_159:
                        if (((int)(NativeSupport.raw(50129, v334))) == 0) {
                            v194 = Object.lookup();
                            return null;
                            v196 = new Class[3];
                            v196[0] = MethodHandles.Lookup.class;
                            v196[1] = String.class;
                            v196[2] = MethodType.class;
                            v203 = MethodType.methodType();
                            return null;
                            v194.findStatic();
                            return null;
                            v208 = new Class[3];
                            v208[0] = Object.class;
                            v208[1] = Long.TYPE;
                            v208[2] = Long.TYPE;
                            v217 = MethodType.methodType();
                            v219 = new Object[3];
                            v219[0] = v194;
                            v219[1] = "Z";
                            v219[2] = v217;
                            v334 = InternalUtil.invokeMethodHandle();
                            v334 = InternalUtil.spreadOf();
                            v225 = NewGlobalRef(v334);
                            v334 = sub_46EF4360ED20(a1, 50129, v225);
                        }
                        v180 = new Object[3];
                        v180[0] = v87;
                        v185 = Long.valueOf();
                        v180[1] = v185;
                        v186 = Long.valueOf();
                        v180[2] = v186;
                        v190 = InternalUtil.invokeSpread();
                        if (v190 == 0) {
                            // label LABEL_216:
                            return null;
                        }
                        v191 = env;
                        // label LABEL_201:
                        NativeSupport.raw(a1);
                        return null;
                    }
                    // label LABEL_200:
                    v191 = env;
                    // goto LABEL_201;
                }
                if (((int)(NativeSupport.raw(50128, v334))) != 0) {
                    // label LABEL_115:
                    v132 = env;
                    v133 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v133[0] = v87;
                    v139 = Long.valueOf();
                    v133[1] = v139;
                    v140 = Long.valueOf();
                    v133[2] = v140;
                    v144 = InternalUtil.invokeSpread();
                    if (v144 != 0) {
                        Throw();
                    } else {
                        v279 = env;
                        if (NullPointerException.class == 0) {
                            v148 = NativeSupport.raw(a1);
                            // goto LABEL_155;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_134;
                    // goto LABEL_154;
                }
                // label LABEL_134:
                v148 = NativeSupport.exceptionOccurred();
                // label LABEL_155:
                v178 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_200;
                }
                v145 = NativeSupport.raw(a1, v148, Pl.class);
                // goto LABEL_157;
                v132 = env;
                if (Class.class == 0) {
                    // goto LABEL_154;
                }
                v150 = NativeSupport.raw(a1, 3, Class.class, 0);
                v132 = env;
                // label LABEL_154:
                v148 = NativeSupport.raw(a1);
                // goto LABEL_155;
                NativeSupport.raw(a1, v150, 2, v153);
                if (methodType == 0) {
                    // goto LABEL_134;
                }
                v157 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_134;
                }
                // goto LABEL_134;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_134;
                }
                v159 = env;
                if (self.findStatic == 0) {
                    v148 = NativeSupport.raw(a1);
                    // goto LABEL_155;
                }
                v327 = NativeSupport.raw(a1, aBxes);
                v147.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_134;
                }
                v164 = env;
                v165 = NativeSupport.raw(a1, 3, Class.class, 0, v327, v157, MethodHandles.Lookup.class);
                v164 = env;
                NativeSupport.raw(a1, v165, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_153;
                }
                v170 = env;
                if (Long.TYPE == 0) {
                    v176 = NativeSupport.raw(a1);
                    // goto LABEL_299;
                }
                v172 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v165[1] = v172;
                v165[2] = Long.TYPE;
                // label LABEL_153:
                // label LABEL_299:
                if ((v176 instanceof Pl) == 0) {
                    v191 = env;
                    // goto LABEL_201;
                }
                // goto LABEL_159;
                v164 = env;
                v315 = NativeSupport.raw(a1, 3, Object.class, 0, v165);
                v315[0] = v147;
                v315[1] = "Z";
                v315[2] = v175;
                v334 = InternalUtil.invokeMethodHandle();
                v334 = InternalUtil.spreadOf();
                v321 = NewGlobalRef(v334);
                v334 = sub_46EF4360ED20(a1, 50128, v321);
                // goto LABEL_115;
                // goto LABEL_153;
                v176 = NativeSupport.raw(a1);
                // goto LABEL_299;
                NativeSupport.exceptionOccurred();
            } else {
                NativeSupport.raw(a1);
            }
            // goto LABEL_200;
        }
        v339 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v27 = env;
        if (Class.class == 0) {
            // goto LABEL_111;
        }
        v113 = NativeSupport.raw(a1, 2, Class.class, 0);
        v27 = env;
        if (AY.class == 0) {
            // goto LABEL_111;
        }
        NativeSupport.raw(a1, v113, 0, AY.class);
        v113[1] = Integer.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_82;
        }
        v117 = MethodType.class.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_82;
        }
        v27 = env;
        if (Object.class == 0) {
            // goto LABEL_111;
        }
        v120 = NativeSupport.raw(a1, 5, Object.class, 0, v113, v101);
        v120[0] = v86;
        v120[1] = "typeSwitch";
        v120[2] = v117;
        v120[3] = bN.class;
        v120[4] = bJ.class;
        if (InternalUtil.class == 0) {
            // goto LABEL_82;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_82;
        }
        v334 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_82;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_82;
        }
        v334 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_82;
        }
        v126 = NewGlobalRef(v334);
        v334 = sub_46EF4360ED20(a1, 50127, v126);
        // label LABEL_23:
        v27 = env;
        if (Object.class == 0) {
            // label LABEL_111:
            v87 = NativeSupport.raw(a1);
            // goto LABEL_112;
        }
        v28 = NativeSupport.raw(a1, 2, Object.class, 0, v14);
        v28[0] = v176;
        if (Integer.class == 0) {
            // goto LABEL_82;
        }
        if (Integer.class == 0) {
            // goto LABEL_82;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_82;
        }
        v32 = Integer.valueOf();
        v28[1] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_82;
        }
        // label LABEL_82:
        v87 = NativeSupport.exceptionOccurred();
        // goto LABEL_112;
        if (((int)v176) != 0) {
            if (((int)v176) != 1) {
                if (((int)(NativeSupport.raw(50132, v340))) != 0) {
                } else {
                    v276 = NativeSupport.newString(0);
                    v340 = v276.intern();
                    v313 = NewGlobalRef(v340);
                    v275 = sub_46EF4360ED20(a1, 50132, v313);
                }
                return null;
            }
            if ((self.R instanceof bJ) != 0) {
                if (((int)(NativeSupport.raw(50131, v334))) == 0) {
                    v281 = Object.lookup();
                    return null;
                    v283 = new Class[3];
                    v283[0] = MethodHandles.Lookup.class;
                    v283[1] = String.class;
                    v283[2] = MethodType.class;
                    v290 = MethodType.methodType();
                    return null;
                    v281.findStatic();
                    return null;
                    v295 = new Class[3];
                    v295[0] = Object.class;
                    v295[1] = Long.TYPE;
                    v295[2] = Long.TYPE;
                    v304 = MethodType.methodType();
                    v306 = new Object[3];
                    v306[0] = v281;
                    v306[1] = "P";
                    v306[2] = v304;
                    v334 = InternalUtil.invokeMethodHandle();
                    v334 = InternalUtil.spreadOf();
                    v312 = NewGlobalRef(v334);
                    v334 = sub_46EF4360ED20(a1, 50131, v312);
                }
                v40 = new Object[3];
                v40[0] = self.R;
                v45 = Long.valueOf();
                v40[1] = v45;
                v46 = Long.valueOf();
                v40[2] = v46;
                v50 = InternalUtil.invokeSpread();
                // label LABEL_48:
                return null;
                return null;
            }
            // goto LABEL_215;
        }
        // label LABEL_203:
        if ((self.R instanceof bN) == 0) {
            // label LABEL_215:
            // goto LABEL_216;
        }
        if (((int)(NativeSupport.raw(50130, v334))) == 0) {
            v243 = Object.lookup();
            return null;
            v245 = new Class[3];
            v245[0] = MethodHandles.Lookup.class;
            v245[1] = String.class;
            v245[2] = MethodType.class;
            v252 = MethodType.methodType();
            return null;
            v243.findStatic();
            return null;
            v257 = new Class[3];
            v257[0] = Object.class;
            v257[1] = Long.TYPE;
            v257[2] = Long.TYPE;
            v266 = MethodType.methodType();
            v268 = new Object[3];
            v268[0] = v243;
            v268[1] = "P";
            v268[2] = v266;
            v334 = InternalUtil.invokeMethodHandle();
            v334 = InternalUtil.spreadOf();
            v274 = NewGlobalRef(v334);
            v334 = sub_46EF4360ED20(a1, 50130, v274);
        }
        v228 = new Object[3];
        v228[0] = self.R;
        v233 = Long.valueOf();
        v228[1] = v233;
        v234 = Long.valueOf();
        v228[2] = v234;
        v50 = InternalUtil.invokeSpread();
        // goto LABEL_48;
    }

    // native EA: 0x46ef39413d20  (()Z)
    // lift confidence: high
    public boolean E() {
        if ((self.R != 0) && (bu.class != 0)) {
            self.R instanceof bu;
        }
            return self.R instanceof bu;
    }

    // native EA: 0x46ef39413e60  (()I)
    // lift confidence: low
    public int h() {
            long v8;
            long v13;
            long v14;
            long v18;
            long v25;
            long v31;
            long v32;
            long v36;
            byte v38;
            long v42;
            long v44;
            long v51;
            long v56;
            long v62;
            long v65;
            long v67;
            long v73;
            long v75;
            long v77;
            long v80;
            long v81;
            long v87;
            long v88;
            long v92;
            long v94;
            long v95;
            long v101;
            long v103;
            long v110;
            long v117;
            long v118;
            long v124;
            long v127;
            long v128;
            long v134;
            long v135;
            byte v139;
            long v141;
            long v143;
            long v146;
            long v150;
            long v152;
            long v157;
            long v158;
            long v163;
            long v165;
            long v169;
            long v170;
            long v172;
            long v174;
            long v180;
            long v181;
            long v185;
            long v186;
            long v190;
            long v192;
            long v199;
            long v204;
            long v207;
            long v215;
            long v217;
            long v223;
            long v225;
            long v227;
            long v233;
            long v238;
            long v244;
            long v245;

        if (((int)(NativeSupport.raw(50133, v244))) == 0) {
            v42 = Object.lookup();
            return 0;
            v44 = new Class[3];
            v44[0] = MethodHandles.Lookup.class;
            v44[1] = String.class;
            v44[2] = MethodType.class;
            v51 = MethodType.methodType();
            v245 = v42.findStatic();
            return 0;
            v56 = new Class[2];
            v62 = GetStaticObjectField(Long.class);
            v56[0] = v62;
            v56[1] = Long.TYPE;
            v65 = MethodType.methodType();
            v67 = new Object[3];
            v67[0] = v42;
            v67[1] = "Z";
            v67[2] = v65;
            v244 = InternalUtil.invokeMethodHandle();
            v244 = InternalUtil.spreadOf();
            v73 = NewGlobalRef(v244);
            v244 = sub_46EF4360ED20(a1, 50133, v73);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        if (v18 == 0) {
            // goto LABEL_23;
        }
        if ((self.R == 0) || ((self.R instanceof bu) == 0)) {
            return 0;
        }
        // label LABEL_23:
        if ((self.R instanceof bu) != 0) {
            if (((int)(NativeSupport.raw(50136, v244))) == 0) {
                v101 = Object.lookup();
                return 0;
                v103 = new Class[3];
                v103[0] = MethodHandles.Lookup.class;
                v103[1] = String.class;
                v103[2] = MethodType.class;
                v110 = MethodType.methodType();
                return 0;
                v101.findStatic();
                v117 = new Class[3];
                v118 = env;
                NativeSupport.raw(a1, v117, 0, Object.class);
                v124 = GetStaticObjectField(Long.class);
                v117[1] = v124;
                v117[2] = Long.TYPE;
                v127 = MethodType.methodType();
                v128 = new Object[3];
                v128[0] = v101;
                v128[1] = "P";
                v128[2] = v127;
                v244 = InternalUtil.invokeMethodHandle();
                v244 = InternalUtil.spreadOf();
                v134 = NewGlobalRef(v244);
                v244 = sub_46EF4360ED20(a1, 50136, v134);
            }
            v25 = new Object[3];
            v25[0] = self.R;
            v31 = Long.valueOf();
            v25[1] = v31;
            v32 = Long.valueOf();
            v25[2] = v32;
            v36 = InternalUtil.invokeSpread();
            v38 = v36 instanceof List;
            if (v38 != 0) {
                if (v36 != 0) {
                    v36.size();
                    return 0;
                }
                // label LABEL_191:
                // label LABEL_86:
                return 0;
            }
        }
        // goto LABEL_86;
        v75 = NativeSupport.exceptionOccurred();
        v77 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_185;
        }
        if ((NativeSupport.raw(a1, v75, Pl.class)) == 0) {
            v135 = env;
            // label LABEL_116:
            v139 = NativeSupport.raw(a1, v75, Pl.class);
            // label LABEL_143:
            if (v139 != 0) {
                if (((int)(NativeSupport.raw(50135, v244))) == 0) {
                    v190 = Object.lookup();
                    return 0;
                    v192 = new Class[3];
                    v192[0] = MethodHandles.Lookup.class;
                    v192[1] = String.class;
                    v192[2] = MethodType.class;
                    v199 = MethodType.methodType();
                    return 0;
                    v190.findStatic();
                    return 0;
                    v204 = new Class[3];
                    v207 = env;
                    NativeSupport.raw(a1, v204, 0, Object.class);
                    v204[1] = Long.TYPE;
                    v204[2] = Long.TYPE;
                    v215 = MethodType.methodType();
                    v217 = new Object[3];
                    v217[0] = v190;
                    v217[1] = "Z";
                    v217[2] = v215;
                    v244 = InternalUtil.invokeMethodHandle();
                    v244 = InternalUtil.spreadOf();
                    v223 = NewGlobalRef(v244);
                    v244 = sub_46EF4360ED20(a1, 50135, v223);
                }
                v174 = new Object[3];
                v174[0] = v75;
                v180 = Long.valueOf();
                v174[1] = v180;
                v181 = Long.valueOf();
                v174[2] = v181;
                v185 = InternalUtil.invokeSpread();
                if (v185 == 0) {
                    // goto LABEL_191;
                }
                // goto LABEL_155;
            }
            // label LABEL_185:
            v186 = env;
            // goto LABEL_186;
        }
        if (((int)(NativeSupport.raw(50134, v244))) != 0) {
            // goto LABEL_73;
        }
        if (Object.class == 0) {
            // goto LABEL_120;
        }
        if (lookup == 0) {
            // goto LABEL_120;
        }
        v141 = Object.lookup();
        // goto LABEL_120;
        v80 = env;
        if (Class.class == 0) {
            // goto LABEL_140;
        }
        v143 = NativeSupport.raw(a1, 3, Class.class, 0);
        v80 = env;
        // label LABEL_140:
        v95 = NativeSupport.raw(a1);
        // goto LABEL_141;
        NativeSupport.raw(a1, v143, 2, v146);
        if (methodType == 0) {
            // goto LABEL_120;
        }
        v150 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_120;
        }
        // goto LABEL_120;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_120;
        }
        v152 = env;
        if (self.findStatic == 0) {
            v95 = NativeSupport.raw(a1);
            // goto LABEL_141;
        }
        v238 = NativeSupport.raw(a1, aBxes);
        v141.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_120;
        }
        if (Pl.class == 0) {
            v185 = NativeSupport.exceptionOccurred();
            // label LABEL_155:
            v186 = env;
            // label LABEL_186:
            NativeSupport.raw(a1, v185);
            return 0;
        }
        v157 = env;
        v158 = NativeSupport.raw(a1, 3, Class.class, 0, v238, v150);
        v157 = env;
        NativeSupport.raw(a1, v158, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_139;
        }
        v163 = env;
        if (Long.TYPE == 0) {
            v170 = NativeSupport.raw(a1);
            // goto LABEL_206;
        }
        v165 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v158[1] = v165;
        v158[2] = Long.TYPE;
        // label LABEL_139:
        // label LABEL_206:
        v135 = env;
        // goto LABEL_116;
        v157 = env;
        v227 = NativeSupport.raw(a1, 3, Object.class, 0, v158);
        v227[0] = v141;
        v227[1] = "Z";
        v227[2] = v169;
        v244 = InternalUtil.invokeMethodHandle();
        v244 = InternalUtil.spreadOf();
        v233 = NewGlobalRef(v244);
        v244 = sub_46EF4360ED20(a1, 50134, v233);
        // label LABEL_73:
        v80 = env;
        v81 = NativeSupport.raw(a1, 3, Object.class, 0);
        v81[0] = v170;
        v87 = Long.valueOf();
        v81[1] = v87;
        v88 = Long.valueOf();
        v81[2] = v88;
        v92 = InternalUtil.invokeSpread();
        v94 = env;
        if (NativeSupport.hasException()) {
            v95 = NativeSupport.raw(a1);
            // label LABEL_141:
            v172 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_185;
            }
            v139 = NativeSupport.raw(a1, v95, Pl.class);
            // goto LABEL_143;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v92 != 0) {
                Throw(v92);
            } else {
                v225 = env;
                if (NullPointerException.class == 0) {
                    v95 = NativeSupport.raw(a1);
                    // goto LABEL_141;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_120:
        v95 = NativeSupport.exceptionOccurred();
        // goto LABEL_141;
        // goto LABEL_140;
        // goto LABEL_139;
        v170 = NativeSupport.raw(a1);
        // goto LABEL_206;
    }

    // native EA: 0x46ef39416530  (()I)
    // lift confidence: low
    public int j() {
            long v8;
            long v13;
            long v14;
            long v18;
            long v25;
            long v31;
            long v32;
            long v36;
            long v39;
            long v41;
            long v48;
            long v53;
            long v59;
            long v62;
            long v64;
            long v70;
            long v72;
            long v74;
            long v77;
            long v78;
            long v84;
            long v85;
            long v89;
            long v91;
            long v92;
            long v98;
            long v100;
            long v107;
            long v112;
            long v115;
            long v123;
            long v125;
            long v131;
            long v132;
            byte v136;
            long v138;
            long v140;
            long v143;
            long v147;
            long v149;
            long v154;
            long v155;
            long v160;
            long v162;
            long v166;
            long v167;
            long v169;
            long v171;
            long v177;
            long v178;
            long v182;
            long v183;
            long v187;
            long v189;
            long v196;
            long v201;
            long v204;
            long v212;
            long v214;
            long v220;
            long v222;
            long v224;
            long v230;
            long v235;
            long v240;
            long v241;

        if (((int)(NativeSupport.raw(50137, v240))) == 0) {
            v39 = Object.lookup();
            return 0;
            v41 = new Class[3];
            v41[0] = MethodHandles.Lookup.class;
            v41[1] = String.class;
            v41[2] = MethodType.class;
            v48 = MethodType.methodType();
            v241 = v39.findStatic();
            return 0;
            v53 = new Class[2];
            v59 = GetStaticObjectField(Long.class);
            v53[0] = v59;
            v53[1] = Long.TYPE;
            v62 = MethodType.methodType();
            v64 = new Object[3];
            v64[0] = v39;
            v64[1] = "Z";
            v64[2] = v62;
            v240 = InternalUtil.invokeMethodHandle();
            v240 = InternalUtil.spreadOf();
            v70 = NewGlobalRef(v240);
            v240 = sub_46EF4360ED20(a1, 50137, v70);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        if (v18 == 0) {
            // label LABEL_23:
            if ((self.R instanceof bu) == 0) {
                // goto LABEL_83;
            }
            if (((int)(NativeSupport.raw(50140, v240))) == 0) {
                v98 = Object.lookup();
                return 0;
                v100 = new Class[3];
                v100[0] = MethodHandles.Lookup.class;
                v100[1] = String.class;
                v100[2] = MethodType.class;
                v107 = MethodType.methodType();
                return 0;
                v98.findStatic();
                return 0;
                v112 = new Class[3];
                v115 = env;
                NativeSupport.raw(a1, v112, 0, Object.class);
                v112[1] = Long.TYPE;
                v112[2] = Long.TYPE;
                v123 = MethodType.methodType();
                v125 = new Object[3];
                v125[0] = v98;
                v125[1] = "P";
                v125[2] = v123;
                v240 = InternalUtil.invokeMethodHandle();
                v240 = InternalUtil.spreadOf();
                v131 = NewGlobalRef(v240);
                v240 = sub_46EF4360ED20(a1, 50140, v131);
            }
            v25 = new Object[3];
            v25[0] = self.R;
            v31 = Long.valueOf();
            v25[1] = v31;
            v32 = Long.valueOf();
            v25[2] = v32;
            v36 = InternalUtil.invokeSpread();
            if (v36 != 0) {
                v36.size();
                return 0;
            }
            // label LABEL_189:
            // label LABEL_83:
            return 0;
        }
        if ((self.R == 0) || ((self.R instanceof bu) == 0)) {
            return 0;
        }
        // goto LABEL_23;
        v72 = NativeSupport.exceptionOccurred();
        v74 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_184;
        }
        if ((NativeSupport.raw(a1, v72, Pl.class)) == 0) {
            v132 = env;
            // label LABEL_115:
            v136 = NativeSupport.raw(a1, v72, Pl.class);
            // label LABEL_142:
            if (v136 != 0) {
                if (((int)(NativeSupport.raw(50139, v240))) == 0) {
                    v187 = Object.lookup();
                    return 0;
                    v189 = new Class[3];
                    v189[0] = MethodHandles.Lookup.class;
                    v189[1] = String.class;
                    v189[2] = MethodType.class;
                    v196 = MethodType.methodType();
                    return 0;
                    v187.findStatic();
                    return 0;
                    v201 = new Class[3];
                    v204 = env;
                    NativeSupport.raw(a1, v201, 0, Object.class);
                    v201[1] = Long.TYPE;
                    v201[2] = Long.TYPE;
                    v212 = MethodType.methodType();
                    v214 = new Object[3];
                    v214[0] = v187;
                    v214[1] = "Z";
                    v214[2] = v212;
                    v240 = InternalUtil.invokeMethodHandle();
                    v240 = InternalUtil.spreadOf();
                    v220 = NewGlobalRef(v240);
                    v240 = sub_46EF4360ED20(a1, 50139, v220);
                }
                v171 = new Object[3];
                v171[0] = v72;
                v177 = Long.valueOf();
                v171[1] = v177;
                v178 = Long.valueOf();
                v171[2] = v178;
                v182 = InternalUtil.invokeSpread();
                if (v182 == 0) {
                    // goto LABEL_189;
                }
                // goto LABEL_154;
            }
            // label LABEL_184:
            v183 = env;
            // goto LABEL_185;
        }
        if (((int)(NativeSupport.raw(50138, v240))) != 0) {
            // goto LABEL_71;
        }
        if (Object.class == 0) {
            // goto LABEL_119;
        }
        if (lookup == 0) {
            // goto LABEL_119;
        }
        v138 = Object.lookup();
        // goto LABEL_119;
        v77 = env;
        if (Class.class == 0) {
            // goto LABEL_139;
        }
        v140 = NativeSupport.raw(a1, 3, Class.class, 0);
        v77 = env;
        // label LABEL_139:
        v92 = NativeSupport.raw(a1);
        // goto LABEL_140;
        NativeSupport.raw(a1, v140, 2, v143);
        if (methodType == 0) {
            // goto LABEL_119;
        }
        v147 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_119;
        }
        // goto LABEL_119;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_119;
        }
        v149 = env;
        if (self.findStatic == 0) {
            v92 = NativeSupport.raw(a1);
            // goto LABEL_140;
        }
        v235 = NativeSupport.raw(a1, aBxes);
        v138.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_119;
        }
        if (Pl.class == 0) {
            v182 = NativeSupport.exceptionOccurred();
            // label LABEL_154:
            v183 = env;
            // label LABEL_185:
            NativeSupport.raw(a1, v182);
            return 0;
        }
        v154 = env;
        v155 = NativeSupport.raw(a1, 3, Class.class, 0, v235, v147);
        v154 = env;
        NativeSupport.raw(a1, v155, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_138;
        }
        v160 = env;
        if (Long.TYPE == 0) {
            v167 = NativeSupport.raw(a1);
            // goto LABEL_204;
        }
        v162 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v155[1] = v162;
        v155[2] = Long.TYPE;
        // label LABEL_138:
        // label LABEL_204:
        v132 = env;
        // goto LABEL_115;
        v154 = env;
        v224 = NativeSupport.raw(a1, 3, Object.class, 0, v155);
        v224[0] = v138;
        v224[1] = "Z";
        v224[2] = v166;
        v240 = InternalUtil.invokeMethodHandle();
        v240 = InternalUtil.spreadOf();
        v230 = NewGlobalRef(v240);
        v240 = sub_46EF4360ED20(a1, 50138, v230);
        // label LABEL_71:
        v77 = env;
        v78 = NativeSupport.raw(a1, 3, Object.class, 0);
        v78[0] = v167;
        v84 = Long.valueOf();
        v78[1] = v84;
        v85 = Long.valueOf();
        v78[2] = v85;
        v89 = InternalUtil.invokeSpread();
        v91 = env;
        if (NativeSupport.hasException()) {
            v92 = NativeSupport.raw(a1);
            // label LABEL_140:
            v169 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_184;
            }
            v136 = NativeSupport.raw(a1, v92, Pl.class);
            // goto LABEL_142;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v89 != 0) {
                Throw(v89);
            } else {
                v222 = env;
                if (NullPointerException.class == 0) {
                    v92 = NativeSupport.raw(a1);
                    // goto LABEL_140;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_119:
        v92 = NativeSupport.exceptionOccurred();
        // goto LABEL_140;
        // goto LABEL_139;
        // goto LABEL_138;
        v167 = NativeSupport.raw(a1);
        // goto LABEL_204;
    }

    // native EA: 0x46ef39418c00  (()Z)
    // lift confidence: low
    public boolean R() {
            long v8;
            long v13;
            long v14;
            long v18;
            long v20;
            long v21;
            long v23;
            long v24;
            long v26;
            long v28;
            long v34;
            long v35;
            long v39;
            long v42;
            long v44;
            long v51;
            long v56;
            long v62;
            long v65;
            long v67;
            long v73;
            long v75;
            long v78;
            long v81;
            long v82;
            long v88;
            long v89;
            long v93;
            long v95;
            long v96;
            long v98;
            long v99;
            byte v103;
            long v105;
            long v107;
            long v109;
            long v112;
            long v115;
            long v117;
            long v124;
            long v130;
            long v134;
            long v136;
            long v142;
            long v144;
            long v146;
            long v148;
            long v155;
            long v160;
            long v163;
            long v171;
            long v173;
            long v179;
            long v183;
            long v186;
            long v190;
            long v192;
            long v197;
            long v198;
            long v203;
            long v205;
            long v209;
            long v210;
            long v224;
            long v261;
            long v263;
            long v269;
            long v276;
            long v282;
            long v283;
            long v284;

        if (((int)(NativeSupport.raw(50141, v282))) == 0) {
            v42 = Object.lookup();
            return false;
            v44 = new Class[3];
            v44[0] = MethodHandles.Lookup.class;
            v44[1] = String.class;
            v44[2] = MethodType.class;
            v51 = MethodType.methodType();
            v283 = v42.findStatic();
            return false;
            v56 = new Class[2];
            v62 = GetStaticObjectField(Long.class);
            v56[0] = v62;
            v56[1] = Long.TYPE;
            v65 = MethodType.methodType();
            v67 = new Object[3];
            v67[0] = v42;
            v67[1] = "Z";
            v67[2] = v65;
            v282 = InternalUtil.invokeMethodHandle();
            v282 = InternalUtil.spreadOf();
            v73 = NewGlobalRef(v282);
            v282 = sub_46EF4360ED20(a1, 50141, v73);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        if (v18 == 0) {
            // label LABEL_21:
            if (self == 0) {
                v23 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_123;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_87;
                }
            }
            if (gZ.class == 0) {
                // goto LABEL_87;
            }
            v23 = env;
            v24 = NativeSupport.raw(a1, self, self.r);
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            if (((int)(NativeSupport.raw(50144, v282))) != 0) {
                // goto LABEL_26;
            }
            // label LABEL_87:
            v98 = NativeSupport.exceptionOccurred();
            // goto LABEL_124;
            v26 = env;
            if (Class.class == 0) {
                // goto LABEL_221;
            }
            v109 = NativeSupport.raw(a1, 3, Class.class, 0);
            v26 = env;
            // label LABEL_221:
            v98 = NativeSupport.raw(a1);
            // goto LABEL_124;
            NativeSupport.raw(a1, v109, 2, v112);
            if (methodType == 0) {
                // goto LABEL_87;
            }
            v115 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            // goto LABEL_87;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_87;
            }
            v117 = env;
            if (self.findStatic == 0) {
                v98 = NativeSupport.raw(a1);
                // label LABEL_124:
                v144 = env;
                if ((NativeSupport.raw(a1, v98, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(50145, v282))) != 0) {
                        // goto LABEL_179;
                    }
                    v146 = Object.lookup();
                    return false;
                    v148 = new Class[3];
                    v148[0] = MethodHandles.Lookup.class;
                    v148[1] = String.class;
                    v148[2] = MethodType.class;
                    v155 = MethodType.methodType();
                    return false;
                    v146.findStatic();
                    return false;
                    v160 = new Class[3];
                    v163 = env;
                    NativeSupport.raw(a1, v160, 0, Object.class);
                    v160[1] = Long.TYPE;
                    v160[2] = Long.TYPE;
                    v171 = MethodType.methodType();
                    v173 = new Object[3];
                    v173[0] = v146;
                    v173[1] = "Z";
                    v173[2] = v171;
                    v282 = InternalUtil.invokeMethodHandle();
                    v282 = InternalUtil.spreadOf();
                    v179 = NewGlobalRef(v282);
                    // goto LABEL_220;
                }
                // goto LABEL_191;
                // label LABEL_190:
                NativeSupport.raw(a1);
                // goto LABEL_191;
            }
            NativeSupport.raw(a1, aBxes);
            v107.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            if (Boolean.class == 0) {
                // goto LABEL_87;
            }
            v23 = env;
            v284 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v26 = env;
            if (Class.class == 0) {
                // goto LABEL_221;
            }
            v124 = NativeSupport.raw(a1, 3, Class.class, 0);
            v26 = env;
            if (Object.class == 0) {
                // goto LABEL_221;
            }
            NativeSupport.raw(a1, v124, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_87;
            }
            v23 = env;
            v130 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v124[1] = v130;
            v124[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_87;
            }
            v134 = MethodType.class.method();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            v26 = env;
            v136 = NativeSupport.raw(a1, 3, Object.class, 0, v124, v115);
            v136[0] = v107;
            v136[1] = "P";
            v136[2] = v134;
            v282 = InternalUtil.invokeMethodHandle();
            v282 = InternalUtil.spreadOf();
            v142 = NewGlobalRef(v282);
            v282 = sub_46EF4360ED20(a1, 50144, v142);
            // label LABEL_26:
            v26 = env;
            v28 = NativeSupport.raw(a1, 3, Object.class, 0);
            v28[0] = v24;
            v34 = Long.valueOf();
            v28[1] = v34;
            v35 = Long.valueOf();
            v28[2] = v35;
            v39 = InternalUtil.invokeSpread();
            v39.booleanValue();
            return false;
            // goto LABEL_87;
            // goto LABEL_221;
            // goto LABEL_87;
            // goto LABEL_221;
            // label LABEL_123:
            v98 = NativeSupport.raw(a1);
            // goto LABEL_124;
        }
        // goto LABEL_17;
        v20 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_69;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_17:
        v20 = env;
        v21 = NativeSupport.raw(a1, self, self.r);
        if (v21 == 0) {
            return false;
        }
        // goto LABEL_21;
        // goto LABEL_68;
        // label LABEL_69:
        v75 = NativeSupport.raw(a1);
        // label LABEL_70:
        v78 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_191;
        }
        if ((NativeSupport.raw(a1, v75, Pl.class)) == 0) {
            v99 = env;
            // label LABEL_89:
            v103 = NativeSupport.raw(a1, v75, Pl.class);
            // goto LABEL_177;
        }
        if (((int)(NativeSupport.raw(50142, v282))) != 0) {
            // goto LABEL_73;
        }
        if (Object.class == 0) {
            // goto LABEL_93;
        }
        if (lookup == 0) {
            // goto LABEL_93;
        }
        v105 = Object.lookup();
        // goto LABEL_93;
        v81 = env;
        if (Class.class == 0) {
            // goto LABEL_174;
        }
        v183 = NativeSupport.raw(a1, 3, Class.class, 0);
        v81 = env;
        // label LABEL_174:
        v96 = NativeSupport.raw(a1);
        // goto LABEL_175;
        NativeSupport.raw(a1, v183, 2, v186);
        if (methodType == 0) {
            // goto LABEL_93;
        }
        v190 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_93;
        }
        // goto LABEL_93;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_93;
        }
        v192 = env;
        if (self.findStatic == 0) {
            v96 = NativeSupport.raw(a1);
            // goto LABEL_175;
        }
        v276 = NativeSupport.raw(a1, aBxes);
        v105.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_93;
        }
        if (Pl.class == 0) {
            v224 = NativeSupport.exceptionOccurred();
            // goto LABEL_189;
        }
        v197 = env;
        v198 = NativeSupport.raw(a1, 3, Class.class, 0, v276, v190, MethodHandles.Lookup.class, v282);
        v197 = env;
        NativeSupport.raw(a1, v198, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_173;
        }
        v203 = env;
        if (Long.TYPE == 0) {
            v210 = NativeSupport.raw(a1);
            // goto LABEL_242;
        }
        v205 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v198[1] = v205;
        v198[2] = Long.TYPE;
        // label LABEL_173:
        // label LABEL_242:
        v99 = env;
        // goto LABEL_89;
        v197 = env;
        v263 = NativeSupport.raw(a1, 3, Object.class, 0, v198);
        v263[0] = v105;
        v263[1] = "Z";
        v263[2] = v209;
        v282 = InternalUtil.invokeMethodHandle();
        v282 = InternalUtil.spreadOf();
        v269 = NewGlobalRef(v282);
        v282 = sub_46EF4360ED20(a1, 50142, v269);
        // label LABEL_73:
        v81 = env;
        v82 = NativeSupport.raw(a1, 3, Object.class, 0, v8);
        v82[0] = v210;
        v88 = Long.valueOf();
        v82[1] = v88;
        v89 = Long.valueOf();
        v82[2] = v89;
        v93 = InternalUtil.invokeSpread();
        v95 = env;
        if ((NativeSupport.raw(a1)) == 0) {
            if (v93 != 0) {
                Throw(v93);
            } else {
                v261 = env;
                if (NullPointerException.class == 0) {
                    v96 = NativeSupport.raw(a1);
                    // goto LABEL_175;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_93:
        v96 = NativeSupport.exceptionOccurred();
        // goto LABEL_175;
        // goto LABEL_174;
        // goto LABEL_173;
        v210 = NativeSupport.raw(a1);
        // goto LABEL_242;
        // label LABEL_68:
        v75 = NativeSupport.exceptionOccurred();
        // goto LABEL_70;
    }

    // native EA: 0x46ef3941ba50  (()La/od;)
    // lift confidence: low
    public od B() {
            long v8;
            long v13;
            long v14;
            long v18;
            long v25;
            long v31;
            long v32;
            long v36;
            long v39;
            long v43;
            long v48;
            long v49;
            long v50;
            long v55;
            long v57;
            long v64;
            long v69;
            long v75;
            long v78;
            long v80;
            long v86;
            long v89;
            long v94;
            long v98;
            long v100;
            long v103;
            long v104;
            long v110;
            long v111;
            long v115;
            long v117;
            long v118;
            long v124;
            long v126;
            long v128;
            long v135;
            long v140;
            long v143;
            long v151;
            long v153;
            long v159;
            long v160;
            byte v164;
            long v166;
            long v168;
            long v175;
            long v180;
            long v188;
            long v190;
            long v196;
            long v198;
            long v201;
            long v205;
            long v207;
            long v212;
            long v213;
            long v218;
            long v220;
            long v224;
            long v225;
            long v227;
            long v229;
            long v235;
            long v236;
            long v240;
            long v241;
            long v245;
            long v247;
            long v254;
            long v259;
            long v262;
            long v270;
            long v272;
            long v278;
            long v280;
            long v282;
            long v288;
            long v293;
            long v296;
            long v308;
            long v310;
            long v314;
            long v316;
            long v318;
            long v324;
            long v331;
            long v338;
            long v339;

        if (((int)(NativeSupport.raw(50146, v338))) == 0) {
            v55 = Object.lookup();
            return null;
            v57 = new Class[3];
            v57[0] = MethodHandles.Lookup.class;
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v64 = MethodType.methodType();
            v339 = v55.findStatic();
            return null;
            v69 = new Class[2];
            v75 = GetStaticObjectField(Long.class);
            v69[0] = v75;
            v69[1] = Long.TYPE;
            v78 = MethodType.methodType();
            v80 = new Object[3];
            v80[0] = v55;
            v80[1] = "Z";
            v80[2] = v78;
            v338 = InternalUtil.invokeMethodHandle();
            v338 = InternalUtil.spreadOf();
            v86 = NewGlobalRef(v338);
            v338 = sub_46EF4360ED20(a1, 50146, v86);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        if (v18 == 0) {
            // label LABEL_23:
            if ((self.R instanceof AG) != 0) {
                if (((int)(NativeSupport.raw(50149, v338))) == 0) {
                    v126 = Object.lookup();
                    return null;
                    v128 = new Class[3];
                    v128[0] = MethodHandles.Lookup.class;
                    v128[1] = String.class;
                    v128[2] = MethodType.class;
                    v135 = MethodType.methodType();
                    return null;
                    v126.findStatic();
                    return null;
                    v140 = new Class[3];
                    v143 = env;
                    NativeSupport.raw(a1, v140, 0, Object.class);
                    v140[1] = Long.TYPE;
                    v140[2] = Long.TYPE;
                    v151 = MethodType.methodType();
                    v153 = new Object[3];
                    v153[0] = v126;
                    v153[1] = "P";
                    v153[2] = v151;
                    v338 = InternalUtil.invokeMethodHandle();
                    v338 = InternalUtil.spreadOf();
                    v159 = NewGlobalRef(v338);
                    v338 = sub_46EF4360ED20(a1, 50149, v159);
                }
                v25 = new Object[3];
                v25[0] = self.R;
                v31 = Long.valueOf();
                v25[1] = v31;
                v32 = Long.valueOf();
                v25[2] = v32;
                v36 = InternalUtil.invokeSpread();
                if (((int)(NativeSupport.raw(50150, v338))) == 0) {
                    v280 = Object.lookup();
                    return null;
                    v282 = new Class[3];
                    v282[0] = MethodHandles.Lookup.class;
                    v282[1] = String.class;
                    v282[2] = MethodType.class;
                    v288 = MethodType.methodType();
                    return null;
                    v280.findStatic();
                    return null;
                    v293 = new Class[4];
                    v296 = env;
                    NativeSupport.raw(a1, v293, 0, Object.class);
                    v293[1] = Double.TYPE;
                    v293[2] = Long.TYPE;
                    v293[3] = Long.TYPE;
                    v308 = MethodType.methodType();
                    v310 = new Object[3];
                    v310[0] = v280;
                    v310[1] = "P";
                    v310[2] = v308;
                    v338 = InternalUtil.invokeMethodHandle();
                    v338 = InternalUtil.spreadOf();
                    v314 = NewGlobalRef(v338);
                    v338 = sub_46EF4360ED20(a1, 50150, v314);
                }
                v39 = new Object[4];
                v39[0] = v36;
                v43 = Double.valueOf();
                v39[1] = v43;
                v48 = Long.valueOf();
                v39[2] = v48;
                v49 = Long.valueOf();
                v50 = env;
                // label LABEL_79:
                NativeSupport.raw(a1, v39, 3, v49);
                InternalUtil.invokeSpread();
                return null;
            }
            // goto LABEL_99;
        }
        if ((self.R == 0) || ((self.R instanceof AG) == 0)) {
            if (((int)(NativeSupport.raw(50151, v338))) == 0) {
                v124 = Object.lookup();
                return null;
                v168 = new Class[3];
                v168[0] = MethodHandles.Lookup.class;
                v168[1] = String.class;
                v168[2] = MethodType.class;
                v175 = MethodType.methodType();
                return null;
                v339 = v124.findStatic();
                return null;
                v180 = new Class[2];
                v180[0] = Long.TYPE;
                v180[1] = Long.TYPE;
                v188 = MethodType.methodType();
                v190 = new Object[3];
                v190[0] = v124;
                v190[1] = "\u00e3";
                v190[2] = v188;
                v338 = InternalUtil.invokeMethodHandle();
                v338 = InternalUtil.spreadOf();
                v196 = NewGlobalRef(v338);
                v338 = sub_46EF4360ED20(a1, 50151, v196);
            }
            v89 = new Object[2];
            v94 = Long.valueOf();
            v89[0] = v94;
            v49 = Long.valueOf();
            v50 = env;
            // goto LABEL_79;
        }
        // goto LABEL_23;
        v98 = NativeSupport.exceptionOccurred();
        v100 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_228;
        }
        if ((NativeSupport.raw(a1, v98, Pl.class)) == 0) {
            v160 = env;
            // label LABEL_135:
            v164 = NativeSupport.raw(a1, v98, Pl.class);
            // label LABEL_186:
            if (v164 != 0) {
                if (((int)(NativeSupport.raw(50148, v338))) == 0) {
                    v245 = Object.lookup();
                    return null;
                    v247 = new Class[3];
                    v247[0] = MethodHandles.Lookup.class;
                    v247[1] = String.class;
                    v247[2] = MethodType.class;
                    v254 = MethodType.methodType();
                    return null;
                    v245.findStatic();
                    return null;
                    v259 = new Class[3];
                    v262 = env;
                    NativeSupport.raw(a1, v259, 0, Object.class);
                    v259[1] = Long.TYPE;
                    v259[2] = Long.TYPE;
                    v270 = MethodType.methodType();
                    v272 = new Object[3];
                    v272[0] = v245;
                    v272[1] = "Z";
                    v272[2] = v270;
                    v338 = InternalUtil.invokeMethodHandle();
                    v338 = InternalUtil.spreadOf();
                    v278 = NewGlobalRef(v338);
                    v338 = sub_46EF4360ED20(a1, 50148, v278);
                }
                v229 = new Object[3];
                v229[0] = v98;
                v235 = Long.valueOf();
                v229[1] = v235;
                v236 = Long.valueOf();
                v229[2] = v236;
                v240 = InternalUtil.invokeSpread();
                if (v240 == 0) {
                    // label LABEL_99:
                    return null;
                }
                // goto LABEL_198;
            }
            // label LABEL_228:
            v241 = env;
            // goto LABEL_229;
        }
        if (((int)(NativeSupport.raw(50147, v338))) != 0) {
            // goto LABEL_87;
        }
        if (Object.class == 0) {
            // goto LABEL_139;
        }
        if (lookup == 0) {
            // goto LABEL_139;
        }
        v166 = Object.lookup();
        // goto LABEL_139;
        v103 = env;
        if (Class.class == 0) {
            // goto LABEL_183;
        }
        v198 = NativeSupport.raw(a1, 3, Class.class, 0);
        v103 = env;
        // label LABEL_183:
        v118 = NativeSupport.raw(a1);
        // goto LABEL_184;
        NativeSupport.raw(a1, v198, 2, v201);
        if (methodType == 0) {
            // goto LABEL_139;
        }
        v205 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_139;
        }
        // goto LABEL_139;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_139;
        }
        v207 = env;
        if (self.findStatic == 0) {
            v118 = NativeSupport.raw(a1);
            // goto LABEL_184;
        }
        v331 = NativeSupport.raw(a1, aBxes);
        v166.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_139;
        }
        if (Pl.class == 0) {
            v240 = NativeSupport.exceptionOccurred();
            // label LABEL_198:
            v241 = env;
            // label LABEL_229:
            NativeSupport.raw(a1, v240);
            return null;
        }
        v212 = env;
        v213 = NativeSupport.raw(a1, 3, Class.class, 0, v331, v205, MethodHandles.Lookup.class, v338);
        v212 = env;
        NativeSupport.raw(a1, v213, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_182;
        }
        v218 = env;
        if (Long.TYPE == 0) {
            v225 = NativeSupport.raw(a1);
            // goto LABEL_277;
        }
        v220 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v213[1] = v220;
        v213[2] = Long.TYPE;
        // label LABEL_182:
        // label LABEL_277:
        v160 = env;
        // goto LABEL_135;
        v212 = env;
        v318 = NativeSupport.raw(a1, 3, Object.class, 0, v213);
        v318[0] = v166;
        v318[1] = "Z";
        v318[2] = v224;
        v338 = InternalUtil.invokeMethodHandle();
        v338 = InternalUtil.spreadOf();
        v324 = NewGlobalRef(v338);
        v338 = sub_46EF4360ED20(a1, 50147, v324);
        // label LABEL_87:
        v103 = env;
        v104 = NativeSupport.raw(a1, 3, Object.class, 0);
        v104[0] = v225;
        v110 = Long.valueOf();
        v104[1] = v110;
        v111 = Long.valueOf();
        v104[2] = v111;
        v115 = InternalUtil.invokeSpread();
        v117 = env;
        if (NativeSupport.hasException()) {
            v118 = NativeSupport.raw(a1);
            // label LABEL_184:
            v227 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_228;
            }
            v164 = NativeSupport.raw(a1, v118, Pl.class);
            // goto LABEL_186;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v115 != 0) {
                Throw(v115);
            } else {
                v316 = env;
                if (NullPointerException.class == 0) {
                    v118 = NativeSupport.raw(a1);
                    // goto LABEL_184;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_139:
        v118 = NativeSupport.exceptionOccurred();
        // goto LABEL_184;
        // goto LABEL_183;
        // goto LABEL_182;
        v225 = NativeSupport.raw(a1);
        // goto LABEL_277;
    }

    // native EA: 0x46ef3941f150  (()Ljava/lang/String;)
    // lift confidence: low
    public String x() {
            long v8;
            long v13;
            long v14;
            long v18;
            long v20;
            byte v21;
            long v23;
            long v24;
            long v28;
            long v32;
            long v37;
            long v40;
            long v42;
            long v49;
            long v54;
            long v60;
            long v63;
            long v65;
            long v71;
            long v78;
            long v84;
            long v85;
            long v90;
            long v109;
            long v123;
            long v143;
            long v167;
            long v170;
            long v172;
            long v179;
            long v184;
            long v187;
            long v195;
            long v197;
            long v203;
            long v205;
            long v208;
            long v212;
            long v217;
            long v221;
            long v222;
            long v226;
            long v228;
            long v230;
            long v236;
            long v296;
            long v401;
            long v409;
            long v410;
            long v412;

        if (((int)(NativeSupport.raw(50152, v409))) == 0) {
            v40 = Object.lookup();
            return null;
            v42 = new Class[3];
            v42[0] = MethodHandles.Lookup.class;
            v42[1] = String.class;
            v42[2] = MethodType.class;
            v49 = MethodType.methodType();
            v410 = v40.findStatic();
            return null;
            v54 = new Class[2];
            v60 = GetStaticObjectField(Long.class);
            v54[0] = v60;
            v54[1] = Long.TYPE;
            v63 = MethodType.methodType();
            v65 = new Object[3];
            v65[0] = v40;
            v65[1] = "Z";
            v65[2] = v63;
            v409 = InternalUtil.invokeMethodHandle();
            v409 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v409);
            v409 = sub_46EF4360ED20(a1, 50152, v71);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        if (v18 == 0) {
            // goto LABEL_63;
        }
        if (self == 0) {
            v20 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_86;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
        }
        if (gZ.class == 0) {
            // label LABEL_85:
            v90 = NativeSupport.exceptionOccurred();
            // goto LABEL_87;
        }
        v20 = env;
        v21 = NativeSupport.raw(a1, self, self.s);
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
        }
        if (v21 != 0) {
            if (((int)(NativeSupport.raw(50154, v409))) != 0) {
                // goto LABEL_22;
            }
            if (Object.class == 0) {
                // goto LABEL_131;
            }
            if (lookup == 0) {
                // goto LABEL_131;
            }
            v143 = Object.lookup();
            // goto LABEL_131;
            v23 = env;
            if (Class.class == 0) {
                // goto LABEL_210;
            }
            v205 = NativeSupport.raw(a1, 3, Class.class, 0);
            v23 = env;
            // label LABEL_210:
            v109 = NativeSupport.raw(a1);
            // goto LABEL_211;
            NativeSupport.raw(a1, v205, 2, v208);
            if (methodType == 0) {
                // goto LABEL_131;
            }
            v212 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_131;
            }
            // goto LABEL_131;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_131;
            }
            v123 = env;
            v401 = NativeSupport.raw(a1, "a");
            v410 = v143.findStatic();
            // goto LABEL_131;
            v23 = env;
            if (Class.class == 0) {
                // goto LABEL_210;
            }
            v217 = NativeSupport.raw(a1, 2, Class.class, 0, v401, v212);
            if (Integer.class == 0) {
                // goto LABEL_131;
            }
            v221 = env;
            v222 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v217[0] = v222;
            if (Long.class == 0) {
                // goto LABEL_131;
            }
            v221 = env;
            v226 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v217[1] = v226;
            if (MethodType.class == 0) {
                // goto LABEL_131;
            }
            v228 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_131;
            }
            v23 = env;
            v230 = NativeSupport.raw(a1, 3, Object.class, 0, v217);
            v230[0] = v143;
            v230[1] = "o";
            v230[2] = v228;
            if (InternalUtil.class == 0) {
                // goto LABEL_131;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_131;
            }
            v409 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_131;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_131;
            }
            v409 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_131;
            }
            v236 = NewGlobalRef(v409);
            v409 = sub_46EF4360ED20(a1, 50154, v236);
            // label LABEL_22:
            v23 = env;
            v24 = NativeSupport.raw(a1, 2, Object.class, 0);
            v28 = Integer.valueOf();
            v24[0] = v28;
            v32 = Long.valueOf();
            v24[1] = v32;
            InternalUtil.invokeSpread();
            v37 = env;
            if ((NativeSupport.raw(a1)) == 0) {
                return null;
            }
            // goto LABEL_131;
            // label LABEL_100:
            v109 = NativeSupport.raw(a1);
            // goto LABEL_211;
            // goto LABEL_131;
            // goto LABEL_210;
            // goto LABEL_210;
            // goto LABEL_333;
            // label LABEL_329:
            v109 = NativeSupport.raw(a1);
            // goto LABEL_211;
        }
        // label LABEL_63:
        if (self == 0) {
        }
        if (v18 == 0) {
            // goto LABEL_71;
        }
        if ((self.R == 0) || ((self.R instanceof bE) == 0)) {
            if (((int)(NativeSupport.raw(50159, v412))) == 0) {
                v167 = NativeSupport.newString(0);
                v412 = v167.intern();
                v296 = NewGlobalRef(v412);
                sub_46EF4360ED20(a1, 50159, v296);
            }
            return null;
        }
        // label LABEL_71:
        if ((self.R instanceof bE) == 0) {
            // goto LABEL_150;
        }
        if (((int)(NativeSupport.raw(50158, v409))) == 0) {
            v170 = Object.lookup();
            return null;
            v172 = new Class[3];
            v172[0] = MethodHandles.Lookup.class;
            v172[1] = String.class;
            v172[2] = MethodType.class;
            v179 = MethodType.methodType();
            return null;
            v170.findStatic();
            return null;
            v184 = new Class[3];
            v187 = env;
            NativeSupport.raw(a1, v184, 0, Object.class);
            v184[1] = Long.TYPE;
            v184[2] = Long.TYPE;
            v195 = MethodType.methodType();
            v197 = new Object[3];
            v197[0] = v170;
            v197[1] = "P";
            v197[2] = v195;
            v409 = InternalUtil.invokeMethodHandle();
            v409 = InternalUtil.spreadOf();
            v203 = NewGlobalRef(v409);
            v409 = sub_46EF4360ED20(a1, 50158, v203);
        }
        v78 = new Object[3];
        v78[0] = self.R;
        v84 = Long.valueOf();
        v78[1] = v84;
        v85 = Long.valueOf();
        v78[2] = v85;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef39423590  (()Z)
    // lift confidence: high
    public boolean y() {
            return (self.s != 0);
    }

    // native EA: 0x46ef39423690  (()I)
    // lift confidence: high
    public int m() {
            return self.h;
    }

    // native EA: 0x46ef39423790  (()Ljava/lang/String;)
    // lift confidence: medium
    public String R() {
            long v8;
            long v13;
            long v14;
            long v18;
            long v25;
            long v31;
            long v32;
            long v36;
            long v43;
            long v45;
            long v52;
            long v57;
            long v63;
            long v66;
            long v68;
            long v74;
            long v97;
            long v99;
            long v101;
            long v103;
            long v110;
            long v117;
            long v118;
            long v124;
            long v127;
            long v128;
            long v134;
            long v244;
            long v245;
            long v247;

        if (((int)(NativeSupport.raw(50160, v244))) == 0) {
            v43 = Object.lookup();
            return null;
            v45 = new Class[3];
            v45[0] = MethodHandles.Lookup.class;
            v45[1] = String.class;
            v45[2] = MethodType.class;
            v52 = MethodType.methodType();
            v245 = v43.findStatic();
            return null;
            v57 = new Class[2];
            v63 = GetStaticObjectField(Long.class);
            v57[0] = v63;
            v57[1] = Long.TYPE;
            v66 = MethodType.methodType();
            v68 = new Object[3];
            v68[0] = v43;
            v68[1] = "Z";
            v68[2] = v66;
            v244 = InternalUtil.invokeMethodHandle();
            v244 = InternalUtil.spreadOf();
            v74 = NewGlobalRef(v244);
            v244 = sub_46EF4360ED20(a1, 50160, v74);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        if (self == 0) {
        }
        if (v18 == 0) {
            // label LABEL_23:
            if ((self.R instanceof bF) != 0) {
                if (((int)(NativeSupport.raw(50164, v244))) == 0) {
                    v101 = Object.lookup();
                    return null;
                    v103 = new Class[3];
                    v103[0] = MethodHandles.Lookup.class;
                    v103[1] = String.class;
                    v103[2] = MethodType.class;
                    v110 = MethodType.methodType();
                    return null;
                    v101.findStatic();
                    v117 = new Class[3];
                    v118 = env;
                    NativeSupport.raw(a1, v117, 0, Object.class);
                    v124 = GetStaticObjectField(Long.class);
                    v117[1] = v124;
                    v117[2] = Long.TYPE;
                    v127 = MethodType.methodType();
                    v128 = new Object[3];
                    v128[0] = v101;
                    v128[1] = "P";
                    v128[2] = v127;
                    v244 = InternalUtil.invokeMethodHandle();
                    v244 = InternalUtil.spreadOf();
                    v134 = NewGlobalRef(v244);
                    v244 = sub_46EF4360ED20(a1, 50164, v134);
                }
                v25 = new Object[3];
                v25[0] = self.R;
                v31 = Long.valueOf();
                v25[1] = v31;
                v32 = Long.valueOf();
                v25[2] = v32;
                v36 = InternalUtil.invokeSpread();
                if ((String.class == 0) || ((v36 instanceof String) != 0)) {
                    return null;
                }
            }
            // label LABEL_38:
            return null;
        }
        if ((self.R != 0) && ((self.R instanceof bF) != 0)) {
            // goto LABEL_23;
        }
        if (((int)(NativeSupport.raw(50167, v247))) == 0) {
            v97 = NativeSupport.newString(0);
            v247 = v97.intern();
            v99 = NewGlobalRef(v247);
            sub_46EF4360ED20(a1, 50167, v99);
        }
    }

    // native EA: 0x46ef39425e80  (()Ljava/lang/String;)
    // lift confidence: low
    public String q() {
            long v8;
            long v13;
            long v14;
            long v18;
            long v25;
            long v31;
            long v32;
            long v37;
            long v39;
            long v46;
            long v51;
            long v57;
            long v60;
            long v62;
            long v68;
            long v70;
            long v72;
            long v75;
            long v76;
            long v82;
            long v83;
            long v87;
            long v89;
            long v90;
            long v95;
            long v97;
            long v99;
            long v101;
            long v108;
            long v113;
            long v116;
            long v124;
            long v126;
            long v132;
            long v133;
            byte v137;
            long v139;
            long v141;
            long v144;
            long v148;
            long v150;
            long v155;
            long v156;
            long v161;
            long v163;
            long v167;
            long v168;
            long v170;
            long v172;
            long v178;
            long v179;
            long v183;
            long v184;
            long v188;
            long v190;
            long v197;
            long v202;
            long v205;
            long v213;
            long v215;
            long v221;
            long v223;
            long v225;
            long v231;
            long v236;
            long v241;
            long v242;
            long v244;

        if (((int)(NativeSupport.raw(50169, v241))) == 0) {
            v37 = Object.lookup();
            return null;
            v39 = new Class[3];
            v39[0] = MethodHandles.Lookup.class;
            v39[1] = String.class;
            v39[2] = MethodType.class;
            v46 = MethodType.methodType();
            v242 = v37.findStatic();
            return null;
            v51 = new Class[2];
            v57 = GetStaticObjectField(Long.class);
            v51[0] = v57;
            v51[1] = Long.TYPE;
            v60 = MethodType.methodType();
            v62 = new Object[3];
            v62[0] = v37;
            v62[1] = "Z";
            v62[2] = v60;
            v241 = InternalUtil.invokeMethodHandle();
            v241 = InternalUtil.spreadOf();
            v68 = NewGlobalRef(v241);
            v241 = sub_46EF4360ED20(a1, 50169, v68);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        if (v18 == 0) {
            // label LABEL_23:
            if ((self.R instanceof bF) != 0) {
                if (((int)(NativeSupport.raw(50174, v241))) == 0) {
                    v99 = Object.lookup();
                    return null;
                    v101 = new Class[3];
                    v101[0] = MethodHandles.Lookup.class;
                    v101[1] = String.class;
                    v101[2] = MethodType.class;
                    v108 = MethodType.methodType();
                    return null;
                    v99.findStatic();
                    return null;
                    v113 = new Class[3];
                    v116 = env;
                    NativeSupport.raw(a1, v113, 0, Object.class);
                    v113[1] = Long.TYPE;
                    v113[2] = Long.TYPE;
                    v124 = MethodType.methodType();
                    v126 = new Object[3];
                    v126[0] = v99;
                    v126[1] = "P";
                    v126[2] = v124;
                    v241 = InternalUtil.invokeMethodHandle();
                    v241 = InternalUtil.spreadOf();
                    v132 = NewGlobalRef(v241);
                    v241 = sub_46EF4360ED20(a1, 50174, v132);
                }
                v25 = new Object[3];
                v25[0] = self.R;
                v31 = Long.valueOf();
                v25[1] = v31;
                v32 = Long.valueOf();
                v25[2] = v32;
                InternalUtil.invokeSpread();
                return null;
            }
            // label LABEL_81:
            return null;
        }
        if ((self.R == 0) || ((self.R instanceof bF) == 0)) {
            if (((int)(NativeSupport.raw(50176, v244))) == 0) {
                v95 = NativeSupport.newString(0);
                v244 = v95.intern();
                v97 = NewGlobalRef(v244);
                sub_46EF4360ED20(a1, 50176, v97);
            }
            return null;
        }
        // goto LABEL_23;
        v70 = NativeSupport.exceptionOccurred();
        v72 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_186;
        }
        if ((NativeSupport.raw(a1, v70, Pl.class)) == 0) {
            v133 = env;
            // label LABEL_117:
            v137 = NativeSupport.raw(a1, v70, Pl.class);
            // label LABEL_144:
            if (v137 != 0) {
                if (((int)(NativeSupport.raw(50173, v241))) == 0) {
                    v188 = Object.lookup();
                    return null;
                    v190 = new Class[3];
                    v190[0] = MethodHandles.Lookup.class;
                    v190[1] = String.class;
                    v190[2] = MethodType.class;
                    v197 = MethodType.methodType();
                    return null;
                    v188.findStatic();
                    return null;
                    v202 = new Class[3];
                    v205 = env;
                    NativeSupport.raw(a1, v202, 0, Object.class);
                    v202[1] = Long.TYPE;
                    v202[2] = Long.TYPE;
                    v213 = MethodType.methodType();
                    v215 = new Object[3];
                    v215[0] = v188;
                    v215[1] = "Z";
                    v215[2] = v213;
                    v241 = InternalUtil.invokeMethodHandle();
                    v241 = InternalUtil.spreadOf();
                    v221 = NewGlobalRef(v241);
                    v241 = sub_46EF4360ED20(a1, 50173, v221);
                }
                v172 = new Object[3];
                v172[0] = v70;
                v178 = Long.valueOf();
                v172[1] = v178;
                v179 = Long.valueOf();
                v172[2] = v179;
                v183 = InternalUtil.invokeSpread();
                if (v183 == 0) {
                    // goto LABEL_81;
                }
                // goto LABEL_156;
            }
            // label LABEL_186:
            v184 = env;
            // goto LABEL_187;
        }
        if (((int)(NativeSupport.raw(50170, v241))) != 0) {
            // goto LABEL_69;
        }
        if (Object.class == 0) {
            // goto LABEL_121;
        }
        if (lookup == 0) {
            // goto LABEL_121;
        }
        v139 = Object.lookup();
        // goto LABEL_121;
        v75 = env;
        if (Class.class == 0) {
            // goto LABEL_141;
        }
        v141 = NativeSupport.raw(a1, 3, Class.class, 0);
        v75 = env;
        // label LABEL_141:
        v90 = NativeSupport.raw(a1);
        // goto LABEL_142;
        NativeSupport.raw(a1, v141, 2, v144);
        if (methodType == 0) {
            // goto LABEL_121;
        }
        v148 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_121;
        }
        // goto LABEL_121;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_121;
        }
        v150 = env;
        if (self.findStatic == 0) {
            v90 = NativeSupport.raw(a1);
            // goto LABEL_142;
        }
        v236 = NativeSupport.raw(a1, aBxes);
        v139.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_121;
        }
        if (Pl.class == 0) {
            v183 = NativeSupport.exceptionOccurred();
            // label LABEL_156:
            v184 = env;
            // label LABEL_187:
            NativeSupport.raw(a1, v183);
            return null;
        }
        v155 = env;
        v156 = NativeSupport.raw(a1, 3, Class.class, 0, v236, v148);
        v155 = env;
        NativeSupport.raw(a1, v156, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_140;
        }
        v161 = env;
        if (Long.TYPE == 0) {
            v168 = NativeSupport.raw(a1);
            // goto LABEL_206;
        }
        v163 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v156[1] = v163;
        v156[2] = Long.TYPE;
        // label LABEL_140:
        // label LABEL_206:
        v133 = env;
        // goto LABEL_117;
        v155 = env;
        v225 = NativeSupport.raw(a1, 3, Object.class, 0, v156);
        v225[0] = v139;
        v225[1] = "Z";
        v225[2] = v167;
        v241 = InternalUtil.invokeMethodHandle();
        v241 = InternalUtil.spreadOf();
        v231 = NewGlobalRef(v241);
        v241 = sub_46EF4360ED20(a1, 50170, v231);
        // label LABEL_69:
        v75 = env;
        v76 = NativeSupport.raw(a1, 3, Object.class, 0);
        v76[0] = v168;
        v82 = Long.valueOf();
        v76[1] = v82;
        v83 = Long.valueOf();
        v76[2] = v83;
        v87 = InternalUtil.invokeSpread();
        v89 = env;
        if (NativeSupport.hasException()) {
            v90 = NativeSupport.raw(a1);
            // label LABEL_142:
            v170 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_186;
            }
            v137 = NativeSupport.raw(a1, v90, Pl.class);
            // goto LABEL_144;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v87 != 0) {
                Throw(v87);
            } else {
                v223 = env;
                if (NullPointerException.class == 0) {
                    v90 = NativeSupport.raw(a1);
                    // goto LABEL_142;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_121:
        v90 = NativeSupport.exceptionOccurred();
        // goto LABEL_142;
        // goto LABEL_141;
        // goto LABEL_140;
        v168 = NativeSupport.raw(a1);
        // goto LABEL_206;
    }

    // native EA: 0x46ef39428580  (()I)
    // lift confidence: low
    public int D() {
            long v8;
            long v13;
            long v14;
            long v18;
            long v25;
            long v31;
            long v32;
            long v36;
            long v39;
            long v41;
            long v48;
            long v53;
            long v59;
            long v62;
            long v64;
            long v70;
            long v72;
            long v74;
            long v77;
            long v78;
            long v84;
            long v85;
            long v89;
            long v91;
            long v92;
            long v98;
            long v100;
            long v107;
            long v115;
            long v118;
            long v127;
            long v129;
            long v135;
            long v136;
            byte v140;
            long v142;
            long v144;
            long v147;
            long v151;
            long v153;
            long v158;
            long v159;
            long v164;
            long v166;
            long v170;
            long v171;
            long v173;
            long v175;
            long v181;
            long v182;
            long v186;
            long v187;
            long v191;
            long v193;
            long v200;
            long v205;
            long v208;
            long v216;
            long v218;
            long v224;
            long v226;
            long v228;
            long v234;
            long v238;
            long v244;
            long v245;

        if (((int)(NativeSupport.raw(50171, v244))) == 0) {
            v39 = Object.lookup();
            return 0;
            v41 = new Class[3];
            v41[0] = MethodHandles.Lookup.class;
            v41[1] = String.class;
            v41[2] = MethodType.class;
            v48 = MethodType.methodType();
            v245 = v39.findStatic();
            return 0;
            v53 = new Class[2];
            v59 = GetStaticObjectField(Long.class);
            v53[0] = v59;
            v53[1] = Long.TYPE;
            v62 = MethodType.methodType();
            v64 = new Object[3];
            v64[0] = v39;
            v64[1] = "Z";
            v64[2] = v62;
            v244 = InternalUtil.invokeMethodHandle();
            v244 = InternalUtil.spreadOf();
            v70 = NewGlobalRef(v244);
            v244 = sub_46EF4360ED20(a1, 50171, v70);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        if (v18 == 0) {
            // label LABEL_23:
            if ((self.R instanceof bF) != 0) {
                if (((int)(NativeSupport.raw(50177, v244))) == 0) {
                    v98 = Object.lookup();
                    return 0;
                    v100 = new Class[3];
                    v100[0] = MethodHandles.Lookup.class;
                    v100[1] = String.class;
                    v100[2] = MethodType.class;
                    v107 = MethodType.methodType();
                    return 0;
                    v98.findStatic();
                    v115 = new Class[3];
                    v118 = env;
                    NativeSupport.raw(a1, v115, 0, Object.class);
                    v115[1] = Long.TYPE;
                    v115[2] = Long.TYPE;
                    v127 = MethodType.methodType();
                    v129 = new Object[3];
                    v129[0] = v98;
                    v129[1] = "P";
                    v129[2] = v127;
                    v244 = InternalUtil.invokeMethodHandle();
                    v244 = InternalUtil.spreadOf();
                    v135 = NewGlobalRef(v244);
                    v244 = sub_46EF4360ED20(a1, 50177, v135);
                }
                v25 = new Object[3];
                v25[0] = self.R;
                v31 = Long.valueOf();
                v25[1] = v31;
                v32 = Long.valueOf();
                v25[2] = v32;
                v36 = InternalUtil.invokeSpread();
                v36.intValue();
                return 0;
            }
            // label LABEL_81:
            return 0;
        }
        if ((self.R == 0) || ((self.R instanceof bF) == 0)) {
            return 0;
        }
        // goto LABEL_23;
        v72 = NativeSupport.exceptionOccurred();
        v74 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_183;
        }
        if ((NativeSupport.raw(a1, v72, Pl.class)) == 0) {
            v136 = env;
            // label LABEL_114:
            v140 = NativeSupport.raw(a1, v72, Pl.class);
            // label LABEL_141:
            if (v140 != 0) {
                if (((int)(NativeSupport.raw(50175, v244))) == 0) {
                    v191 = Object.lookup();
                    return 0;
                    v193 = new Class[3];
                    v193[0] = MethodHandles.Lookup.class;
                    v193[1] = String.class;
                    v193[2] = MethodType.class;
                    v200 = MethodType.methodType();
                    return 0;
                    v191.findStatic();
                    return 0;
                    v205 = new Class[3];
                    v208 = env;
                    NativeSupport.raw(a1, v205, 0, Object.class);
                    v205[1] = Long.TYPE;
                    v205[2] = Long.TYPE;
                    v216 = MethodType.methodType();
                    v218 = new Object[3];
                    v218[0] = v191;
                    v218[1] = "Z";
                    v218[2] = v216;
                    v244 = InternalUtil.invokeMethodHandle();
                    v244 = InternalUtil.spreadOf();
                    v224 = NewGlobalRef(v244);
                    v244 = sub_46EF4360ED20(a1, 50175, v224);
                }
                v175 = new Object[3];
                v175[0] = v72;
                v181 = Long.valueOf();
                v175[1] = v181;
                v182 = Long.valueOf();
                v175[2] = v182;
                v186 = InternalUtil.invokeSpread();
                if (v186 == 0) {
                    // goto LABEL_81;
                }
                // goto LABEL_153;
            }
            // label LABEL_183:
            v187 = env;
            // goto LABEL_184;
        }
        if (((int)(NativeSupport.raw(50172, v244))) != 0) {
            // goto LABEL_69;
        }
        if (Object.class == 0) {
            // goto LABEL_118;
        }
        if (lookup == 0) {
            // goto LABEL_118;
        }
        v142 = Object.lookup();
        // goto LABEL_118;
        v77 = env;
        if (Class.class == 0) {
            // goto LABEL_138;
        }
        v144 = NativeSupport.raw(a1, 3, Class.class, 0);
        v77 = env;
        // label LABEL_138:
        v92 = NativeSupport.raw(a1);
        // goto LABEL_139;
        NativeSupport.raw(a1, v144, 2, v147);
        if (methodType == 0) {
            // goto LABEL_118;
        }
        v151 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        // goto LABEL_118;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_118;
        }
        v153 = env;
        if (self.findStatic == 0) {
            v92 = NativeSupport.raw(a1);
            // goto LABEL_139;
        }
        v238 = NativeSupport.raw(a1, aBxes);
        v142.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        if (Pl.class == 0) {
            v186 = NativeSupport.exceptionOccurred();
            // label LABEL_153:
            v187 = env;
            // label LABEL_184:
            NativeSupport.raw(a1, v186);
            return 0;
        }
        v158 = env;
        v159 = NativeSupport.raw(a1, 3, Class.class, 0, v238, v151);
        v158 = env;
        NativeSupport.raw(a1, v159, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_137;
        }
        v164 = env;
        if (Long.TYPE == 0) {
            v171 = NativeSupport.raw(a1);
            // goto LABEL_203;
        }
        v166 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v159[1] = v166;
        v159[2] = Long.TYPE;
        // label LABEL_137:
        // label LABEL_203:
        v136 = env;
        // goto LABEL_114;
        v158 = env;
        v228 = NativeSupport.raw(a1, 3, Object.class, 0, v159);
        v228[0] = v142;
        v228[1] = "Z";
        v228[2] = v170;
        v244 = InternalUtil.invokeMethodHandle();
        v244 = InternalUtil.spreadOf();
        v234 = NewGlobalRef(v244);
        v244 = sub_46EF4360ED20(a1, 50172, v234);
        // label LABEL_69:
        v77 = env;
        v78 = NativeSupport.raw(a1, 3, Object.class, 0);
        v78[0] = v171;
        v84 = Long.valueOf();
        v78[1] = v84;
        v85 = Long.valueOf();
        v78[2] = v85;
        v89 = InternalUtil.invokeSpread();
        v91 = env;
        if (NativeSupport.hasException()) {
            v92 = NativeSupport.raw(a1);
            // label LABEL_139:
            v173 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_183;
            }
            v140 = NativeSupport.raw(a1, v92, Pl.class);
            // goto LABEL_141;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v89 != 0) {
                Throw(v89);
            } else {
                v226 = env;
                if (NullPointerException.class == 0) {
                    v92 = NativeSupport.raw(a1);
                    // goto LABEL_139;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_118:
        v92 = NativeSupport.exceptionOccurred();
        // goto LABEL_139;
        // goto LABEL_138;
        // goto LABEL_137;
        v171 = NativeSupport.raw(a1);
        // goto LABEL_203;
    }

    // native EA: 0x46ef3942ac90  (()La/AY;)
    // lift confidence: high
    public AY Y() {
            return self.R;
    }

    // native EA: 0x46ef3942ad90  (()La/rK;)
    // lift confidence: high
    public rK G() {
            return self.r;
    }

    // native EA: 0x46ef3942ae90  (()Z)
    // lift confidence: low
    public boolean n() {
            long v8;
            long v13;
            long v14;
            long v18;
            long v20;
            long v21;
            long v23;
            long v25;
            long v31;
            long v32;
            long v36;
            long v38;
            long v39;
            long v41;
            long v43;
            long v50;
            long v55;
            long v61;
            long v64;
            long v66;
            long v72;
            long v75;
            long v77;
            long v83;
            long v87;
            long v90;
            long v95;
            long v99;
            long v101;
            long v107;
            long v109;
            byte v111;
            byte v114;
            long v116;
            long v117;
            long v119;
            long v120;
            long v122;
            long v124;
            long v130;
            long v131;
            long v135;
            long v138;
            long v140;
            long v142;
            long v145;
            long v148;
            long v150;
            long v157;
            long v163;
            long v167;
            long v169;
            long v175;
            long v178;
            long v191;
            long v232;
            long v235;
            long v236;
            long v242;
            long v243;
            long v247;
            long v249;
            long v250;
            long v252;
            long v254;
            long v261;
            long v263;
            long v268;
            long v269;
            long v274;
            long v276;
            long v280;
            long v281;
            long v284;
            long v290;
            long v291;
            long v295;
            long v299;
            long v301;
            long v308;
            long v313;
            long v316;
            long v324;
            long v326;
            long v332;
            long v335;
            long v337;
            long v343;
            long v346;
            long v350;
            long v351;
            long v357;
            long v358;
            long v362;
            long v364;
            long v365;
            long v366;
            long v371;
            long v373;
            long v376;
            long v380;
            long v382;
            long v387;
            long v388;
            long v393;
            long v395;
            long v399;
            long v401;
            long v407;
            long v458;
            long v460;
            long v462;
            long v467;
            long v471;
            long v477;
            long v478;
            long v479;

        if (((int)(NativeSupport.raw(50178, v477))) == 0) {
            v41 = Object.lookup();
            return false;
            v43 = new Class[3];
            v43[0] = MethodHandles.Lookup.class;
            v43[1] = String.class;
            v43[2] = MethodType.class;
            v50 = MethodType.methodType();
            v478 = v41.findStatic();
            return false;
            v55 = new Class[2];
            v61 = GetStaticObjectField(Long.class);
            v55[0] = v61;
            v55[1] = Long.TYPE;
            v64 = MethodType.methodType();
            v66 = new Object[3];
            v66[0] = v41;
            v66[1] = "Z";
            v66[2] = v64;
            v477 = InternalUtil.invokeMethodHandle();
            v477 = InternalUtil.spreadOf();
            v72 = NewGlobalRef(v477);
            v477 = sub_46EF4360ED20(a1, 50178, v72);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        if (v18 == 0) {
            // label LABEL_107:
            if (self == 0) {
                v119 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_158;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_128;
                }
            }
            if (gZ.class == 0) {
                // goto LABEL_128;
            }
            v119 = env;
            v120 = NativeSupport.raw(a1, self, self.r);
            if (NativeSupport.hasException()) {
                // goto LABEL_128;
            }
            if (((int)(NativeSupport.raw(50189, v477))) != 0) {
                // goto LABEL_112;
            }
            // label LABEL_128:
            v138 = NativeSupport.exceptionOccurred();
            // goto LABEL_159;
            v122 = env;
            if (Class.class == 0) {
                // goto LABEL_200;
            }
            v142 = NativeSupport.raw(a1, 3, Class.class, 0);
            v122 = env;
            // label LABEL_200:
            v138 = NativeSupport.raw(a1);
            // goto LABEL_159;
            NativeSupport.raw(a1, v142, 2, v145);
            if (methodType == 0) {
                // goto LABEL_128;
            }
            v148 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_128;
            }
            // goto LABEL_128;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_128;
            }
            v150 = env;
            NativeSupport.raw(a1, aBxes);
            v140.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_128;
            }
            if (Boolean.class == 0) {
                // goto LABEL_128;
            }
            v119 = env;
            v479 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v122 = env;
            if (Class.class == 0) {
                // goto LABEL_200;
            }
            v157 = NativeSupport.raw(a1, 3, Class.class, 0);
            v122 = env;
            if (Object.class == 0) {
                // goto LABEL_200;
            }
            NativeSupport.raw(a1, v157, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_128;
            }
            v119 = env;
            v163 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v157[1] = v163;
            v157[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_128;
            }
            v167 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_128;
            }
            v122 = env;
            v169 = NativeSupport.raw(a1, 3, Object.class, 0, v157, v148);
            v169[0] = v140;
            v169[1] = "P";
            v169[2] = v167;
            v477 = InternalUtil.invokeMethodHandle();
            v477 = InternalUtil.spreadOf();
            v175 = NewGlobalRef(v477);
            v477 = sub_46EF4360ED20(a1, 50189, v175);
            // label LABEL_112:
            v122 = env;
            v124 = NativeSupport.raw(a1, 3, Object.class, 0);
            v124[0] = v120;
            v130 = Long.valueOf();
            v124[1] = v130;
            v131 = Long.valueOf();
            v124[2] = v131;
            v135 = InternalUtil.invokeSpread();
            v135.booleanValue();
            return false;
            // goto LABEL_128;
            // goto LABEL_200;
            // goto LABEL_128;
            // goto LABEL_200;
            // label LABEL_158:
            v138 = NativeSupport.raw(a1);
            // goto LABEL_159;
        }
        if (self == 0) {
            v20 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_206;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_60;
            }
        }
        if (gZ.class == 0) {
            // goto LABEL_60;
        }
        v20 = env;
        if (self.R == 0) {
            // goto LABEL_206;
        }
        v21 = NativeSupport.raw(a1, self, self.R);
        if (NativeSupport.hasException()) {
            // label LABEL_60:
            v39 = NativeSupport.exceptionOccurred();
            // goto LABEL_207;
        }
        if (((int)(NativeSupport.raw(50179, v477))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_60;
            }
            if (lookup == 0) {
                // goto LABEL_60;
            }
            v75 = Object.lookup();
            // goto LABEL_60;
            v23 = env;
            if (Class.class == 0) {
                // goto LABEL_89;
            }
            v77 = NativeSupport.raw(a1, 3, Class.class, 0);
            v23 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_89;
            }
            NativeSupport.raw(a1, v77, 0, MethodHandles.Lookup.class);
            v23 = env;
            if (String.class == 0) {
                // goto LABEL_89;
            }
            NativeSupport.raw(a1, v77, 1, String.class);
            v23 = env;
            if (MethodType.class == 0) {
                // goto LABEL_89;
            }
            NativeSupport.raw(a1, v77, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_60;
            }
            v83 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_60;
            }
            if (gZ.class == 0) {
                // goto LABEL_60;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_60;
            }
            v87 = env;
            if (self.findStatic == 0) {
                v39 = NativeSupport.raw(a1);
                // goto LABEL_207;
            }
            v462 = NativeSupport.raw(a1, aBxes);
            v75.findStatic();
            // goto LABEL_60;
            v23 = env;
            if (Class.class == 0) {
                // goto LABEL_89;
            }
            v90 = NativeSupport.raw(a1, 3, Class.class, 0, v462, v83);
            v23 = env;
            if (Object.class == 0) {
                // goto LABEL_89;
            }
            NativeSupport.raw(a1, v90, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_60;
            }
            v20 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_206;
            }
            v95 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v90[1] = v95;
            v90[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_60;
            }
            v99 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_60;
            }
            v23 = env;
            if (Object.class == 0) {
                // goto LABEL_89;
            }
            v101 = NativeSupport.raw(a1, 3, Object.class, 0, v90);
            v101[0] = v75;
            v101[1] = "P";
            v101[2] = v99;
            if (InternalUtil.class == 0) {
                // goto LABEL_60;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_60;
            }
            v477 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_60;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_60;
            }
            v477 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_60;
            }
            v107 = NewGlobalRef(v477);
            v477 = sub_46EF4360ED20(a1, 50179, v107);
        }
        v23 = env;
        v25 = NativeSupport.raw(a1, 3, Object.class, 0);
        v25[0] = v21;
        if (Long.class == 0) {
            // goto LABEL_60;
        }
        if (Long.class == 0) {
            // goto LABEL_60;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_60;
        }
        v31 = Long.valueOf();
        v25[1] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        v32 = Long.valueOf();
        v25[2] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_60;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_60;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_60;
        }
        v36 = InternalUtil.invokeSpread();
        v38 = env;
        if (NativeSupport.hasException()) {
            v39 = NativeSupport.raw(a1);
            // goto LABEL_207;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_60;
        }
        if (Supplier.class == 0) {
            // goto LABEL_60;
        }
        if (self.get == 0) {
            // goto LABEL_60;
        }
        if (v36 == 0) {
            // goto LABEL_203;
        }
        v109 = v36.get();
        v20 = env;
        v111 = NativeSupport.raw(a1, v109, Boolean.class);
        if (v111 == 0) {
            // label LABEL_204:
            v20 = env;
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // goto LABEL_60;
            // goto LABEL_206;
        }
        if (Boolean.class == 0) {
            // goto LABEL_60;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_60;
        }
        if (v109 != 0) {
            v114 = v109.booleanValue();
            if (v114 == 0) {
                return false;
            }
            // goto LABEL_103;
            v116 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_313;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_103:
            v116 = env;
            v117 = NativeSupport.raw(a1, self, self.r);
            if (v117 == 0) {
                return false;
            }
            // goto LABEL_107;
            // goto LABEL_312;
            // label LABEL_313:
            v346 = NativeSupport.raw(a1);
            // label LABEL_314:
            v232 = env;
            if (Pl.class == 0) {
                // goto LABEL_328;
            }
            if ((NativeSupport.raw(a1, v346, Pl.class)) == 0) {
                v366 = env;
                // goto LABEL_330;
            }
            if (((int)(NativeSupport.raw(50185, v477))) != 0) {
                // goto LABEL_317;
            }
            if (Object.class == 0) {
                // goto LABEL_335;
            }
            if (lookup == 0) {
                // goto LABEL_335;
            }
            v371 = Object.lookup();
            // goto LABEL_335;
            v350 = env;
            if (Class.class == 0) {
                // goto LABEL_363;
            }
            v373 = NativeSupport.raw(a1, 3, Class.class, 0);
            v350 = env;
            // label LABEL_363:
            v365 = NativeSupport.raw(a1);
            // goto LABEL_364;
            NativeSupport.raw(a1, v373, 2, v376);
            if (methodType == 0) {
                // goto LABEL_335;
            }
            v380 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_335;
            }
            // goto LABEL_335;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_335;
            }
            v382 = env;
            if (self.findStatic == 0) {
                v365 = NativeSupport.raw(a1);
                // goto LABEL_364;
            }
            v471 = NativeSupport.raw(a1, aBxes);
            v371.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_335;
            }
            if (Pl.class == 0) {
                // goto LABEL_362;
            }
            v387 = env;
            v388 = NativeSupport.raw(a1, 3, Class.class, 0, v471, v380);
            v387 = env;
            NativeSupport.raw(a1, v388, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_361;
            }
            v393 = env;
            if (Long.TYPE == 0) {
                v407 = NativeSupport.raw(a1);
                // goto LABEL_419;
            }
            v395 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v388[1] = v395;
            v388[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_361;
            }
            v399 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_361;
            }
            v387 = env;
            v401 = NativeSupport.raw(a1, 3, Object.class, 0, v388);
            v401[0] = v371;
            v401[1] = "Z";
            v401[2] = v399;
            v477 = InternalUtil.invokeMethodHandle();
            v477 = InternalUtil.spreadOf();
            v460 = NewGlobalRef(v477);
            v477 = sub_46EF4360ED20(a1, 50185, v460);
            // label LABEL_317:
            v350 = env;
            v351 = NativeSupport.raw(a1, 3, Object.class, 0);
            v351[0] = v346;
            v357 = Long.valueOf();
            v351[1] = v357;
            v358 = Long.valueOf();
            v351[2] = v358;
            v362 = InternalUtil.invokeSpread();
            v364 = env;
            if ((NativeSupport.raw(a1)) == 0) {
                if (v362 != 0) {
                    Throw(v362);
                } else {
                    v458 = env;
                    if (NullPointerException.class == 0) {
                        v365 = NativeSupport.raw(a1);
                        // goto LABEL_364;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_335:
            v365 = NativeSupport.exceptionOccurred();
            // goto LABEL_364;
            // goto LABEL_363;
            // label LABEL_361:
            v407 = NativeSupport.exceptionOccurred();
            // label LABEL_419:
            v366 = env;
            // label LABEL_330:
            if ((NativeSupport.raw(a1, v407, Pl.class)) == 0) {
                // goto LABEL_380;
            }
            // goto LABEL_366;
            v407 = NativeSupport.raw(a1);
            // goto LABEL_419;
            // label LABEL_312:
            v346 = NativeSupport.exceptionOccurred();
            // goto LABEL_314;
            // goto LABEL_60;
        }
        // label LABEL_203:
        // goto LABEL_204;
        // label LABEL_206:
        v39 = NativeSupport.raw(a1);
        // label LABEL_207:
        v232 = env;
        if ((NativeSupport.raw(a1, v39, Pl.class)) == 0) {
            if ((v39 instanceof Pl) != 0) {
                // label LABEL_249:
                if (((int)(NativeSupport.raw(50183, v477))) == 0) {
                    v299 = Object.lookup();
                    return false;
                    v301 = new Class[3];
                    v301[0] = MethodHandles.Lookup.class;
                    v301[1] = String.class;
                    v301[2] = MethodType.class;
                    v308 = MethodType.methodType();
                    return false;
                    v299.findStatic();
                    return false;
                    v313 = new Class[3];
                    v316 = env;
                    NativeSupport.raw(a1, v313, 0, Object.class);
                    v313[1] = Long.TYPE;
                    v313[2] = Long.TYPE;
                    v324 = MethodType.methodType();
                    v326 = new Object[3];
                    v326[0] = v299;
                    v326[1] = "Z";
                    v326[2] = v324;
                    v477 = InternalUtil.invokeMethodHandle();
                    v477 = InternalUtil.spreadOf();
                    v332 = NewGlobalRef(v477);
                    v477 = sub_46EF4360ED20(a1, 50183, v332);
                }
                v284 = new Object[3];
                v284[0] = v39;
                v290 = Long.valueOf();
                v284[1] = v290;
                v291 = Long.valueOf();
                v284[2] = v291;
                v191 = InternalUtil.invokeSpread();
                // label LABEL_259:
                if (v191 != 0) {
                    // label LABEL_260:
                    v295 = env;
                    // label LABEL_381:
                    NativeSupport.raw(a1, v191);
                    return false;
                }
                // label LABEL_293:
                return false;
            }
            // label LABEL_380:
            v295 = env;
            // goto LABEL_381;
        }
        if (((int)(NativeSupport.raw(50182, v477))) != 0) {
            // label LABEL_210:
            v235 = env;
            v236 = NativeSupport.raw(a1, 3, Object.class, 0);
            v236[0] = v39;
            if (Long.class == 0) {
                // goto LABEL_226;
            }
            if (Long.class == 0) {
                // goto LABEL_226;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_226;
            }
            v242 = Long.valueOf();
            v236[1] = v242;
            if (NativeSupport.hasException()) {
                // goto LABEL_226;
            }
            v243 = Long.valueOf();
            v236[2] = v243;
            if (NativeSupport.hasException()) {
                // goto LABEL_226;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_226;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_226;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_226;
            }
            v247 = InternalUtil.invokeSpread();
            v249 = env;
            if (NativeSupport.hasException()) {
                v250 = NativeSupport.raw(a1);
                // goto LABEL_247;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_226;
            }
            if (v247 != 0) {
                Throw(v247);
                // goto LABEL_226;
            }
            v335 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_226;
            v250 = NativeSupport.raw(a1);
            // label LABEL_247:
            v178 = env;
            if ((NativeSupport.raw(a1, v250, Pl.class)) != 0) {
                // goto LABEL_249;
            }
            // goto LABEL_380;
            // label LABEL_379:
            NativeSupport.raw(a1);
            // goto LABEL_380;
            // label LABEL_246:
            v250 = NativeSupport.raw(a1);
            // goto LABEL_247;
        }
        if (Object.class == 0) {
            // goto LABEL_226;
        }
        if (lookup == 0) {
            // goto LABEL_226;
        }
        v252 = Object.lookup();
        // goto LABEL_226;
        v235 = env;
        if (Class.class == 0) {
            // goto LABEL_246;
        }
        v254 = NativeSupport.raw(a1, 3, Class.class, 0);
        v235 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_246;
        }
        NativeSupport.raw(a1, v254, 0, MethodHandles.Lookup.class);
        v235 = env;
        if (String.class == 0) {
            // goto LABEL_246;
        }
        NativeSupport.raw(a1, v254, 1, String.class);
        v235 = env;
        if (MethodType.class == 0) {
            // goto LABEL_246;
        }
        NativeSupport.raw(a1, v254, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_226;
        }
        v261 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_226;
        }
        // goto LABEL_226;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_226;
        }
        v263 = env;
        if (self.findStatic == 0) {
            v250 = NativeSupport.raw(a1);
            // goto LABEL_247;
        }
        v467 = NativeSupport.raw(a1, aBxes);
        v252.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_226:
            v250 = NativeSupport.exceptionOccurred();
            // goto LABEL_247;
        }
        v268 = env;
        v269 = NativeSupport.raw(a1, 3, Class.class, 0, v467, v261);
        v268 = env;
        NativeSupport.raw(a1, v269, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_245:
            v281 = NativeSupport.exceptionOccurred();
            // goto LABEL_307;
        }
        v274 = env;
        if (Long.TYPE == 0) {
            v281 = NativeSupport.raw(a1);
            // goto LABEL_307;
        }
        v276 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v269[1] = v276;
        v269[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_245;
        }
        v280 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_245;
        }
        v268 = env;
        v337 = NativeSupport.raw(a1, 3, Object.class, 0, v269);
        v337[0] = v252;
        v337[1] = "Z";
        v337[2] = v280;
        v477 = InternalUtil.invokeMethodHandle();
        v477 = InternalUtil.spreadOf();
        v343 = NewGlobalRef(v477);
        v477 = sub_46EF4360ED20(a1, 50182, v343);
        // goto LABEL_210;
        // goto LABEL_245;
        v281 = NativeSupport.raw(a1);
        // label LABEL_307:
        if ((v281 instanceof Pl) != 0) {
            // goto LABEL_249;
        }
        // goto LABEL_380;
        // label LABEL_362:
        v191 = NativeSupport.exceptionOccurred();
        // goto LABEL_260;
        // label LABEL_328:
        NativeSupport.raw(a1);
        // goto LABEL_380;
        // goto LABEL_60;
        // label LABEL_89:
        v39 = NativeSupport.raw(a1);
        // goto LABEL_207;
    }

    // native EA: 0x46ef3942fd50  (([Ljava/lang/Object;)V)
    // lift confidence: high
     void B(Object[] arg0) {
            byte v8;
            int v11;

        if (arg0 != 0) {
            if (arg0.length <= 0) {
            } else {
                v8 = arg0[0] instanceof Boolean;
                if (v8 != 0) {
                    if (arg0[0] != 0) {
                        v11 = arg0[0].booleanValue();
                        self.s = v11;
        }
                    return;
                }
            }
        }
    }

    // native EA: 0x46ef39430000  (([Ljava/lang/Object;)V)
    // lift confidence: high
     void O(Object[] arg0) {
            byte v8;
            int v11;

        if (arg0 != 0) {
            if (arg0.length <= 0) {
            } else {
                v8 = arg0[0] instanceof Integer;
                if (v8 != 0) {
                    if (arg0[0] != 0) {
                        v11 = arg0[0].intValue();
                        self.h = v11;
        }
                    return;
                }
            }
        }
    }

    // native EA: 0x46ef394302b0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void b(Object[] arg0) {
            byte v11;
            int v18;
            long v23;
            long v27;
            long v29;
            long v34;
            long v35;
            long v39;
            long v44;
            long v45;
            long v49;
            long v53;
            long v58;
            long v59;
            long v65;
            long v66;
            long v70;
            long v75;
            long v77;
            long v84;
            long v89;
            long v95;
            long v98;
            long v100;
            long v106;
            long v109;
            long v110;
            long v111;
            long v113;
            long v115;
            long v119;
            long v120;
            long v126;
            long v127;
            long v131;
            long v133;
            long v134;
            byte v135;
            long v141;
            long v146;
            long v147;
            long v151;
            long v156;
            long v158;
            long v165;
            long v173;
            long v186;
            long v188;
            long v194;
            long v196;
            long v200;
            long v205;
            long v206;
            long v215;
            long v216;
            long v218;
            long v219;
            long v227;
            long v231;
            long v236;
            long v239;
            long v243;
            long v246;
            long v252;
            long v254;
            long v257;
            long v261;
            long v263;
            long v269;
            long v270;
            long v275;
            long v277;
            long v280;
            long v281;
            long v283;
            long v285;
            long v290;
            long v291;
            long v295;
            long v298;
            long v300;
            long v307;
            long v312;
            long v321;
            long v323;
            long v329;
            long v334;
            long v341;
            long v343;
            long v347;
            long v352;
            long v353;
            long v357;
            long v359;
            long v365;
            long v367;
            long v369;
            long v374;
            long v375;
            long v379;
            long v381;
            long v383;
            long v390;
            long v395;
            long v404;
            long v406;
            long v412;
            long v416;
            long v417;
            long v423;
            long v424;
            long v428;
            long v430;
            long v432;
            long v439;
            long v446;
            long v455;
            long v457;
            long v463;
            long v465;
            long v466;
            long v468;
            long v470;
            long v477;
            long v479;
            long v487;
            long v488;
            long v493;
            long v495;
            long v498;
            long v500;
            long v506;
            long v509;
            long v511;
            long v518;
            long v523;
            long v532;
            long v534;
            long v541;
            long v547;
            long v551;
            long v553;
            long v555;
            long v558;
            long v562;
            long v568;
            long v569;
            long v570;
            long v571;
            long v573;
            long v576;

        v571 = 1;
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
            // goto LABEL_286;
        }
        v570 = arg0[1].intValue();
        v571 = 2;
        if (arg0 == 0) {
            // goto LABEL_286;
        }
        if ((((int)v571) >= arg0.length) || (((int)v571) < 0)) {
            // goto LABEL_77;
        }
        v570 = arg0[v571];
        if ((v570 instanceof Integer) == 0) {
            // label LABEL_78:
            // goto LABEL_287;
        }
        if (v570 == 0) {
            // goto LABEL_286;
        }
        v570 = v570.intValue();
        v18 = (int)v570;
        v571 = 0;
        if (arg0 == 0) {
            // goto LABEL_286;
        }
        if ((((int)v571) >= arg0.length) || (((int)v571) < 0)) {
            // label LABEL_77:
            // goto LABEL_287;
        }
        v570 = arg0[v571];
        if ((v570 instanceof Integer) == 0) {
            // goto LABEL_78;
        }
        if (v570 == 0) {
            // label LABEL_286:
            // label LABEL_287:
            return;
        }
        v570 = v570.intValue();
        v23 = (((long)((int)v570)) << 48) | (((long)v570) << 16);
        v571 = 48;
        v569 = v18 | v23;
        v27 = v569 ^ gZ.a;
        if (((int)(NativeSupport.raw(50180, v568))) == 0) {
            v75 = Object.lookup();
            return;
            v77 = new Class[3];
            v77[0] = MethodHandles.Lookup.class;
            v77[1] = String.class;
            v77[2] = MethodType.class;
            v84 = MethodType.methodType();
            v573 = v75.findStatic();
            return;
            v89 = new Class[2];
            v95 = GetStaticObjectField(Long.class);
            v89[0] = v95;
            v89[1] = Long.TYPE;
            v98 = MethodType.methodType();
            v100 = new Object[3];
            v100[0] = v75;
            v100[1] = "Z";
            v100[2] = v98;
            v568 = InternalUtil.invokeMethodHandle();
            v568 = InternalUtil.spreadOf();
            v106 = NewGlobalRef(v568);
            v568 = sub_46EF4360ED20(a1, 50180, v106);
        }
        v29 = new Object[2];
        v34 = Long.valueOf();
        v29[0] = v34;
        v35 = Long.valueOf();
        v29[1] = v35;
        v39 = InternalUtil.invokeSpread();
        if (self == 0) {
        }
        if (v39 == 0) {
            // goto LABEL_59;
        }
        v570 = 0;
        if (((int)(NativeSupport.raw(50181, v568))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_111;
            }
            if (lookup == 0) {
                // goto LABEL_111;
            }
            v109 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_111;
            }
            // goto LABEL_111;
            v218 = env;
            v219 = NativeSupport.raw(a1, 4, Class.class, 0);
            v218 = env;
            NativeSupport.raw(a1, v219, 0, MethodHandles.Lookup.class);
            v218 = env;
            NativeSupport.raw(a1, v219, 1, String.class);
            v218 = env;
            NativeSupport.raw(a1, v219, 2, MethodType.class);
            v218 = env;
            NativeSupport.raw(a1, v219, 3, Object[].class);
            if (MethodType.class == 0) {
                // goto LABEL_111;
            }
            if (MethodType.methodType == 0) {
                // goto LABEL_111;
            }
            v227 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_111;
            }
            if (SwitchBootstraps.class == 0) {
                // goto LABEL_111;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_111;
            }
            v231 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, "typeSwitch");
                v576 = v109.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_111;
                }
                if (Integer.class == 0) {
                    // goto LABEL_111;
                }
                v236 = env;
                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v218 = env;
                v239 = NativeSupport.raw(a1, 2, Class.class, 0);
                v218 = env;
                NativeSupport.raw(a1, v239, 0, rK.class);
                v239[1] = Integer.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_111;
                }
                v243 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_111;
                }
                v218 = env;
                v246 = NativeSupport.raw(a1, 4, Object.class, 0, v239, v227);
                v246[0] = v109;
                v246[1] = "typeSwitch";
                v246[2] = v243;
                v246[3] = rR.class;
                if (InternalUtil.class == 0) {
                    // goto LABEL_111;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_111;
                }
                v568 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_111;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_111;
                }
                v568 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_111;
                }
                v252 = NewGlobalRef(v568);
                v568 = sub_46EF4360ED20(a1, 50181, v252);
                // goto LABEL_44;
                // goto LABEL_319;
                v110 = NativeSupport.raw(a1);
            } else {
                v110 = NativeSupport.raw(a1);
            }
            // label LABEL_112:
            v113 = env;
            if (Pl.class == 0) {
                // goto LABEL_407;
            }
            if ((NativeSupport.raw(a1, v110, Pl.class)) == 0) {
                if ((v110 instanceof Pl) == 0) {
                    // goto LABEL_409;
                }
                // label LABEL_273:
                // goto LABEL_274;
            }
            // goto LABEL_121;
            // label LABEL_319:
            v110 = NativeSupport.raw(a1);
            // goto LABEL_112;
        }
        // label LABEL_44:
        v44 = env;
        if (Object.class == 0) {
            v115 = NativeSupport.raw(a1);
            // label LABEL_119:
            v113 = env;
            if (Pl.class == 0) {
                // goto LABEL_407;
            }
            if ((NativeSupport.raw(a1, v115, Pl.class)) == 0) {
                v135 = v115 instanceof Pl;
                // goto LABEL_272;
            }
            // label LABEL_121:
            if (((int)(NativeSupport.raw(50184, v568))) != 0) {
                // goto LABEL_122;
            }
            // label LABEL_138:
            v134 = NativeSupport.exceptionOccurred();
            // label LABEL_270:
            v283 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_409;
            }
            v135 = NativeSupport.raw(a1, v134, Pl.class);
            // label LABEL_272:
            if (v135 == 0) {
                // goto LABEL_409;
            }
            // goto LABEL_273;
            v119 = env;
            if (Class.class == 0) {
                // goto LABEL_269;
            }
            v254 = NativeSupport.raw(a1, 3, Class.class, 0);
            v119 = env;
            // label LABEL_269:
            v134 = NativeSupport.raw(a1);
            // goto LABEL_270;
            NativeSupport.raw(a1, v254, 2, v257);
            if (methodType == 0) {
                // goto LABEL_138;
            }
            v261 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_138;
            }
            // goto LABEL_138;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_138;
            }
            v263 = env;
            if (self.findStatic == 0) {
                v134 = NativeSupport.raw(a1);
                // goto LABEL_270;
            }
            v555 = NativeSupport.raw(a1, aBxes);
            v133.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_138;
            }
            if (Pl.class == 0) {
                // label LABEL_510:
                v111 = NativeSupport.exceptionOccurred();
                // goto LABEL_408;
            }
            v269 = env;
            v270 = NativeSupport.raw(a1, 3, Class.class, 0, v555, v261, MethodHandles.Lookup.class);
            v269 = env;
            NativeSupport.raw(a1, v270, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_268;
            }
            v275 = env;
            if (Long.TYPE == 0) {
                v281 = NativeSupport.raw(a1);
                // goto LABEL_523;
            }
            v277 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v270[1] = v277;
            v270[2] = Long.TYPE;
            // label LABEL_268:
            // label LABEL_523:
            if ((v281 instanceof Pl) == 0) {
                // goto LABEL_534;
            }
            // label LABEL_274:
            if (((int)(NativeSupport.raw(50187, v568))) == 0) {
                v298 = Object.lookup();
                return;
                v300 = new Class[3];
                v300[0] = MethodHandles.Lookup.class;
                v300[1] = String.class;
                v300[2] = MethodType.class;
                v307 = MethodType.methodType();
                return;
                v298.findStatic();
                return;
                v312 = new Class[3];
                v312[0] = Object.class;
                v312[1] = Long.TYPE;
                v312[2] = Long.TYPE;
                v321 = MethodType.methodType();
                v323 = new Object[3];
                v323[0] = v298;
                v323[1] = "Z";
                v323[2] = v321;
                v568 = InternalUtil.invokeMethodHandle();
                v568 = InternalUtil.spreadOf();
                v329 = NewGlobalRef(v568);
                // goto LABEL_507;
            }
            // label LABEL_275:
            v285 = new Object[3];
            v285[0] = v281;
            v290 = Long.valueOf();
            v285[1] = v290;
            v291 = Long.valueOf();
            v285[2] = v291;
            v295 = InternalUtil.invokeSpread();
            if (v295 != 0) {
                // goto LABEL_285;
            }
            // goto LABEL_286;
            v269 = env;
            v541 = NativeSupport.raw(a1, 3, Object.class, 0, v270);
            v541[0] = v133;
            v541[1] = "Z";
            v541[2] = v280;
            v568 = InternalUtil.invokeMethodHandle();
            v568 = InternalUtil.spreadOf();
            v547 = NewGlobalRef(v568);
            v568 = sub_46EF4360ED20(a1, 50184, v547);
            // label LABEL_122:
            v119 = env;
            v120 = NativeSupport.raw(a1, 3, Object.class, 0);
            v120[0] = v295;
            v126 = Long.valueOf();
            v120[1] = v126;
            v127 = Long.valueOf();
            v120[2] = v127;
            v131 = InternalUtil.invokeSpread();
            if (v131 != 0) {
                Throw();
            } else {
                v468 = env;
                if (NullPointerException.class == 0) {
                    v134 = NativeSupport.raw(a1);
                    // goto LABEL_270;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_138;
            // goto LABEL_269;
            // goto LABEL_268;
            v281 = NativeSupport.raw(a1);
            // goto LABEL_523;
        }
        v45 = NativeSupport.raw(a1, 2, Object.class, 0);
        v45[0] = v131;
        if (Integer.class == 0) {
            // goto LABEL_116;
        }
        if (Integer.class == 0) {
            // goto LABEL_116;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_116;
        }
        v49 = Integer.valueOf();
        v45[1] = v49;
        if (NativeSupport.hasException()) {
            // goto LABEL_111;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_116;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_116;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_116;
        }
        v53 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_111:
            v110 = NativeSupport.exceptionOccurred();
            // goto LABEL_112;
        }
        // label LABEL_116:
        v115 = NativeSupport.exceptionOccurred();
        // goto LABEL_119;
        v569 = v53.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_111;
        }
        if (((int)v569) == (-1)) {
            // goto LABEL_140;
        }
        if (((int)v569) != 0) {
            // goto LABEL_141;
        }
        // label LABEL_59:
        if ((self.r instanceof rR) == 0) {
            // label LABEL_216:
            // goto LABEL_217;
        }
        v570 = v570;
        if (v570 >= 0) {
            if (((int)(NativeSupport.raw(50188, v568))) != 0) {
                // goto LABEL_63;
            }
            // label LABEL_222:
            v216 = NativeSupport.exceptionOccurred();
            // goto LABEL_349;
            v58 = env;
            v334 = NativeSupport.raw(a1, 3, Class.class, 0);
            v58 = env;
            NativeSupport.raw(a1, v334, 0, MethodHandles.Lookup.class);
            v58 = env;
            NativeSupport.raw(a1, v334, 1, String.class);
            v58 = env;
            NativeSupport.raw(a1, v334, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_222;
            }
            v341 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_222;
            }
            // goto LABEL_222;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_222;
            }
            v343 = env;
            if (self.findStatic != 0) {
                v558 = NativeSupport.raw(a1, aBxes);
                v215.findStatic();
                // goto LABEL_222;
                v58 = env;
                if (Class.class == 0) {
                    // goto LABEL_348;
                }
                v347 = NativeSupport.raw(a1, 3, Class.class, 0, v558, v341, MethodHandles.Lookup.class, v568);
                v58 = env;
                if (Object.class == 0) {
                    // goto LABEL_348;
                }
                NativeSupport.raw(a1, v347, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_222;
                }
                v352 = env;
                v353 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v347[1] = v353;
                v347[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_222;
                }
                v357 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_222;
                }
                v58 = env;
                v359 = NativeSupport.raw(a1, 3, Object.class, 0, v347);
                v359[0] = v215;
                v359[1] = "P";
                v359[2] = v357;
                v568 = InternalUtil.invokeMethodHandle();
                v568 = InternalUtil.spreadOf();
                v365 = NewGlobalRef(v568);
                v568 = sub_46EF4360ED20(a1, 50188, v365);
                // label LABEL_63:
                v58 = env;
                v59 = NativeSupport.raw(a1, 3, Object.class, 0);
                v59[0] = self.r;
                v65 = Long.valueOf();
                v59[1] = v65;
                v66 = Long.valueOf();
                v59[2] = v66;
                v70 = InternalUtil.invokeSpread();
                if ((v39 | v39) != 0) {
                    return;
                }
                // goto LABEL_141;
                // goto LABEL_222;
                // goto LABEL_348;
                // goto LABEL_222;
                // goto LABEL_348;
                v216 = NativeSupport.raw(a1);
            } else {
                v216 = NativeSupport.raw(a1);
            }
            // label LABEL_349:
            v367 = env;
            if ((NativeSupport.raw(a1, v216, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(50190, v568))) == 0) {
                    v381 = Object.lookup();
                    return;
                    v383 = new Class[3];
                    v383[0] = MethodHandles.Lookup.class;
                    v383[1] = String.class;
                    v383[2] = MethodType.class;
                    v390 = MethodType.methodType();
                    return;
                    v381.findStatic();
                    return;
                    v395 = new Class[3];
                    v395[0] = Object.class;
                    v395[1] = Long.TYPE;
                    v395[2] = Long.TYPE;
                    v404 = MethodType.methodType();
                    v406 = new Object[3];
                    v406[0] = v381;
                    v406[1] = "Z";
                    v406[2] = v404;
                    v568 = InternalUtil.invokeMethodHandle();
                    v568 = InternalUtil.spreadOf();
                    v412 = NewGlobalRef(v568);
                    v568 = sub_46EF4360ED20(a1, 50190, v412);
                }
                v369 = new Object[3];
                v369[0] = v216;
                v374 = Long.valueOf();
                v369[1] = v374;
                v375 = Long.valueOf();
                v369[2] = v375;
                v379 = InternalUtil.invokeSpread();
                if (v379 == 0) {
                    // label LABEL_511:
                    // label LABEL_217:
                    return;
                }
                // label LABEL_285:
                Throw();
                return;
            }
            // goto LABEL_409;
            // goto LABEL_508;
            // label LABEL_348:
            v216 = NativeSupport.raw(a1);
            // goto LABEL_349;
        }
        // label LABEL_140:
        if (v39 != 0) {
            return;
        }
        // label LABEL_141:
        if (self == 0) {
        }
        if (v39 != 0) {
            if ((self.R == 0) || ((self.R instanceof bZ) == 0)) {
                return;
            }
            // goto LABEL_150;
            v111 = NativeSupport.exceptionOccurred();
            v113 = env;
            if ((NativeSupport.raw(a1, v111, Pl.class)) == 0) {
                if ((v111 instanceof Pl) != 0) {
                    // label LABEL_477:
                    // goto LABEL_478;
                }
                // label LABEL_409:
                Throw(v111);
                return;
            }
            if (((int)(NativeSupport.raw(50192, v568))) != 0) {
                // label LABEL_394:
                v416 = env;
                v417 = NativeSupport.raw(a1, 3, Object.class, 0);
                v417[0] = v111;
                if (Long.class == 0) {
                    // goto LABEL_443;
                }
                if (Long.class == 0) {
                    // goto LABEL_443;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_443;
                }
                v423 = Long.valueOf();
                v417[1] = v423;
                if (NativeSupport.hasException()) {
                    // goto LABEL_443;
                }
                v424 = Long.valueOf();
                v417[2] = v424;
                if (NativeSupport.hasException()) {
                    // goto LABEL_443;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_443;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_443;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_443;
                }
                v428 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_443;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_443;
                }
                if (v428 != 0) {
                    Throw();
                    // label LABEL_443:
                    v466 = NativeSupport.exceptionOccurred();
                    // goto LABEL_475;
                }
                v551 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_443;
                v466 = NativeSupport.raw(a1);
                // label LABEL_475:
                v367 = env;
                if ((NativeSupport.raw(a1, v466, Pl.class)) != 0) {
                    // goto LABEL_477;
                }
                // goto LABEL_409;
                // label LABEL_508:
                NativeSupport.raw(a1);
                // goto LABEL_409;
                // label LABEL_474:
                v466 = NativeSupport.raw(a1);
                // goto LABEL_475;
            }
            if (Object.class == 0) {
                // goto LABEL_443;
            }
            if (lookup == 0) {
                // goto LABEL_443;
            }
            v465 = Object.lookup();
            // goto LABEL_443;
            v416 = env;
            if (Class.class == 0) {
                // goto LABEL_474;
            }
            v470 = NativeSupport.raw(a1, 3, Class.class, 0);
            v416 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_474;
            }
            NativeSupport.raw(a1, v470, 0, MethodHandles.Lookup.class);
            v416 = env;
            if (String.class == 0) {
                // goto LABEL_474;
            }
            NativeSupport.raw(a1, v470, 1, String.class);
            v416 = env;
            if (MethodType.class == 0) {
                // goto LABEL_474;
            }
            NativeSupport.raw(a1, v470, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_443;
            }
            v477 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_443;
            }
            // goto LABEL_443;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_443;
            }
            v479 = env;
            if (self.findStatic == 0) {
                v466 = NativeSupport.raw(a1);
                // goto LABEL_475;
            }
            v562 = NativeSupport.raw(a1, aBxes);
            v573 = v465.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_443;
            }
            v487 = env;
            v488 = NativeSupport.raw(a1, 3, Class.class, 0, v562, v477, MethodHandles.Lookup.class);
            v487 = env;
            NativeSupport.raw(a1, v488, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_473;
            }
            v493 = env;
            if (Long.TYPE == 0) {
                v506 = NativeSupport.raw(a1);
                // label LABEL_532:
                if ((v506 instanceof Pl) != 0) {
                    // label LABEL_478:
                    if (((int)(NativeSupport.raw(50193, v568))) == 0) {
                        v509 = Object.lookup();
                        return;
                        v511 = new Class[3];
                        v511[0] = MethodHandles.Lookup.class;
                        v511[1] = String.class;
                        v511[2] = MethodType.class;
                        v518 = MethodType.methodType();
                        return;
                        v509.findStatic();
                        return;
                        v523 = new Class[3];
                        v523[0] = Object.class;
                        v523[1] = Long.TYPE;
                        v523[2] = Long.TYPE;
                        v532 = MethodType.methodType();
                        v534 = new Object[3];
                        v534[0] = v509;
                        v534[1] = "Z";
                        v534[2] = v532;
                        v568 = InternalUtil.invokeMethodHandle();
                        v568 = InternalUtil.spreadOf();
                        v329 = NewGlobalRef(v568);
                        // label LABEL_507:
                        v568 = sub_46EF4360ED20(a1, 50193, v329);
                        // goto LABEL_275;
                    }
                    // goto LABEL_275;
                }
                // label LABEL_534:
                Throw(v506);
                return;
            }
            v495 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v488[1] = v495;
            v488[2] = Long.TYPE;
            // label LABEL_473:
            // goto LABEL_532;
            v487 = env;
            v500 = NativeSupport.raw(a1, 3, Object.class, 0, v488);
            v500[0] = v465;
            v500[1] = "Z";
            v500[2] = v498;
            v568 = InternalUtil.invokeMethodHandle();
            v568 = InternalUtil.spreadOf();
            v553 = NewGlobalRef(v568);
            v568 = sub_46EF4360ED20(a1, 50192, v553);
            // goto LABEL_394;
            // goto LABEL_473;
            v506 = NativeSupport.raw(a1);
            // goto LABEL_532;
            // goto LABEL_510;
            // label LABEL_407:
            NativeSupport.raw(a1);
            // label LABEL_408:
            // goto LABEL_409;
        }
        // label LABEL_150:
        if ((v506 instanceof bZ) == 0) {
            // goto LABEL_216;
        }
        if (((int)(NativeSupport.raw(50194, v568))) == 0) {
            v430 = Object.lookup();
            return;
            v432 = new Class[3];
            v432[0] = MethodHandles.Lookup.class;
            v432[1] = String.class;
            v432[2] = MethodType.class;
            v439 = MethodType.methodType();
            return;
            v573 = v430.findStatic();
            return;
            v446 = new Class[3];
            v446[0] = Object.class;
            v446[1] = Long.TYPE;
            v446[2] = Long.TYPE;
            v455 = MethodType.methodType();
            v457 = new Object[3];
            v457[0] = v430;
            v457[1] = "P";
            v457[2] = v455;
            v568 = InternalUtil.invokeMethodHandle();
            v568 = InternalUtil.spreadOf();
            v463 = NewGlobalRef(v568);
            v568 = sub_46EF4360ED20(a1, 50194, v463);
        }
        v141 = new Object[3];
        v141[0] = v506;
        v146 = Long.valueOf();
        v141[1] = v146;
        v147 = Long.valueOf();
        v141[2] = v147;
        v151 = InternalUtil.invokeSpread();
        if (v151 != 0) {
            v570 = v151.indexOf(self.r);
            if (((int)(NativeSupport.raw(50195, v568))) == 0) {
                v156 = Object.lookup();
                return;
                v158 = new Class[3];
                v158[0] = MethodHandles.Lookup.class;
                v158[1] = String.class;
                v158[2] = MethodType.class;
                v165 = MethodType.methodType();
                return;
                v156.findStatic();
                v173 = new Class[4];
                v173[0] = Object.class;
                v173[1] = Integer.TYPE;
                v173[2] = Long.TYPE;
                v173[3] = Long.TYPE;
                v186 = MethodType.methodType();
                v188 = new Object[3];
                v188[0] = v156;
                v188[1] = "P";
                v188[2] = v186;
                v568 = InternalUtil.invokeMethodHandle();
                v568 = InternalUtil.spreadOf();
                v194 = NewGlobalRef(v568);
                v568 = sub_46EF4360ED20(a1, 50195, v194);
            }
            v196 = new Object[4];
            v196[0] = v506;
            v200 = Integer.valueOf();
            v196[1] = v200;
            v205 = Long.valueOf();
            v196[2] = v205;
            v206 = Long.valueOf();
            v196[3] = v206;
            InternalUtil.invokeSpread();
            return;
        }
        // goto LABEL_511;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef394366b0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef394366c0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef39436fb0  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x6684;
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
        if (gZ.class == 0) {
            // goto LABEL_186;
        }
        if (gZ.d == 0) {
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
        if (gZ.d == 0) {
            // goto LABEL_183;
        }
        v129 = gZ.d.get(v9);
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
        if (gZ.class == 0) {
            // goto LABEL_23;
        }
        if (gZ.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (gZ.e == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, gZ.class, gZ.e);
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
        if (((int)(NativeSupport.raw(50196, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 50196, v84);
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
        if (((int)(NativeSupport.raw(50197, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 50197, v108);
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
                    v129 = NativeSupport.raw(a1, gZ.class, gZ.e);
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
                                    if (gZ.c == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= gZ.c.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(50200, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 50200, v112);
                                    }
                                    if (gZ.c[0] == 0) {
                                        break;
                                    }
                                    v129 = gZ.c[0].getBytes(v106);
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
                                    v129 = gZ.a(v129);
                                    if (gZ.d == 0) {
                                        break;
                                    }
                                    v129 = gZ.d.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(50198, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x5A0067002F0061);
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
                v30 = sub_46EF4360ED20(a1, 50198, v58);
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

    // native EA: 0x46ef39438ce0  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef39438db0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = gZ.a(v67);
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

    // native EA: 0x46ef394398f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (gZ.class == 0) {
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
        if (gZ.class == 0) {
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
        if (((int)(NativeSupport.raw(50199, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 50199, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(50201, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 50201, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(50202, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 50202, v82);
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
            super.<init>(v89, gZ.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3943aaa0  ((JJ)I)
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
        if (gZ.class == 0) {
            // goto LABEL_138;
        }
        if (gZ.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (gZ.j == 0) {
            // goto LABEL_135;
        }
        if (v6 >= gZ.j.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (gZ.j[0] != 0) {
            // goto LABEL_7;
        }
        if (gZ.class == 0) {
            // goto LABEL_138;
        }
        if (gZ.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (gZ.i == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= gZ.i.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((gZ.i[0] != 0) && ((gZ.i[0] instanceof String) != 0)) {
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
                    v62 = ((-12) + ((v5 >> 35) & 0x7F)) + ((((-12) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = gZ.i[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (gZ.i[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = gZ.i[0].toCharArray();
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
                        if (gZ.class == 0) {
                            break;
                        }
                        if (gZ.j == 0) {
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
                        if (gZ.j == 0) {
                            // goto LABEL_135;
                        }
                        gZ.j[(int)v6] = v50;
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

    // native EA: 0x46ef3943b960  (()V)
    // lift confidence: low
    private static void b() {
            long v39;
            long v41;
            long v43;
            long v45;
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
            long v326;
            long v328;
            long v330;
            long v332;
            long v334;
            long v336;
            long v338;
            long v340;
            long v342;
            long v344;
            long v346;
            long v348;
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
            long v398;
            long v399;
            long v400;
            long v401;
            long v402;
            long v403;
            long v404;
            long v405;
            long v406;
            long v407;
            long v408;
            long v409;
            long v410;
            long v411;
            long v412;
            long v413;
            long v414;
            long v415;
            long v416;
            long v417;
            long v418;
            long v419;
            long v420;
            long v421;
            long v422;
            long v423;
            long v424;
            long v425;
            long v426;
            Object[] v531 = new Object[3];
            Object[] v534 = new Object[3];
            Object[] v536 = new Object[3];
            Object[] v538 = new Object[4];
            Object[] v540 = new Object[4];
            Object[] v542 = new Object[5];
            Object[] v545 = new Object[5];
            Object[] v548 = new Object[5];
            Object[] v551 = new Object[6];
            Object[] v560 = new Object[5];
            Object[] v562 = new Object[8];
            Object[] v585 = new Object[8];
            Object[] v588 = new Object[4];
            Object[] v589 = new Object[4];
            Object[] v590 = new Object[4];
            Object[] v591 = new Object[8];
            Object[] v593 = new Object[6];
            Object[] v594 = new Object[6];
            Object[] v595 = new Object[6];
            Object[] v596 = new Object[6];
            Object[] v597 = new Object[6];
            Object[] v598 = new Object[6];
            Object[] v599 = new Object[6];
            Object[] v600 = new Object[6];
            Object[] v601 = new Object[6];
            Object[] v602 = new Object[6];
            Object[] v603 = new Object[6];
            Object[] v604 = new Object[6];
            Object[] v605 = new Object[6];
            Object[] v606 = new Object[6];
            Object[] v607 = new Object[6];
            Object[] v608 = new Object[6];
            Object[] v609 = new Object[6];
            Object[] v610 = new Object[6];
            Object[] v611 = new Object[6];
            Object[] v612 = new Object[6];
            Object[] v613 = new Object[6];
            Object[] v614 = new Object[6];
            Object[] v615 = new Object[6];
            Object[] v616 = new Object[6];
            Object[] v617 = new Object[6];
            Object[] v618 = new Object[6];
            Object[] v619 = new Object[6];
            Object[] v620 = new Object[6];
            Object[] v621 = new Object[6];
            Object[] v622 = new Object[6];
            Object[] v623 = new Object[6];
            Object[] v624 = new Object[6];
            Object[] v625 = new Object[11];

        if (((int)(NativeSupport.raw(50203, v426))) != 0) {
            if (gZ.i != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v43 = NativeSupport.newString(&0xA0066004D0037);
            v426 = v43.intern();
            v45 = NewGlobalRef(v426);
            v426 = sub_46EF4360ED20(env, 50203, v45);
            if (gZ.i != 0) {
                // label LABEL_7:
                gZ.i[0] = v426;
                if (((int)(NativeSupport.raw(50204, v425))) != 0) {
                } else {
                    __rdtsc();
                    v47 = NativeSupport.newString(&0x32005C00720039);
                    v425 = v47.intern();
                    v49 = NewGlobalRef(v425);
                    v425 = sub_46EF4360ED20(env, 50204, v49);
                }
                gZ.i[1] = v425;
                if (((int)(NativeSupport.raw(50205, v424))) != 0) {
                } else {
                    __rdtsc();
                    v50 = NativeSupport.newString(&0xF000A007A005F);
                    v424 = v50.intern();
                    v52 = NewGlobalRef(v424);
                    v424 = sub_46EF4360ED20(env, 50205, v52);
                }
                gZ.i[2] = v424;
                if (((int)(NativeSupport.raw(50206, v423))) != 0) {
                } else {
                    __rdtsc();
                    v53 = NativeSupport.newString(&0x6E003F0074002D);
                    v423 = v53.intern();
                    v55 = NewGlobalRef(v423);
                    v423 = sub_46EF4360ED20(env, 50206, v55);
                }
                gZ.i[3] = v423;
                if (((int)(NativeSupport.raw(50207, v422))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v56 = NativeSupport.newString(&0x7700310061000C);
                    v422 = v56.intern();
                    v58 = NewGlobalRef(v422);
                    v422 = sub_46EF4360ED20(env, 50207, v58);
                }
                gZ.i[4] = v422;
                if (((int)(NativeSupport.raw(50208, v421))) != 0) {
                } else {
                    __rdtsc();
                    v59 = NativeSupport.newString(&0x45006000070064);
                    v421 = v59.intern();
                    v61 = NewGlobalRef(v421);
                    v421 = sub_46EF4360ED20(env, 50208, v61);
                }
                gZ.i[5] = v421;
                gZ.i[6] = Integer.TYPE;
                if (((int)(NativeSupport.raw(50209, v420))) != 0) {
                    if (gZ.j != 0) {
                        // goto LABEL_32;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v62 = NativeSupport.newString(stack);
                    v420 = v62.intern();
                    v64 = NewGlobalRef(v420);
                    v420 = sub_46EF4360ED20(env, 50209, v64);
                    if (gZ.j != 0) {
                        // label LABEL_32:
                        gZ.j[6] = v420;
                        gZ.i[7] = Void.TYPE;
                        if (((int)(NativeSupport.raw(50210, v419))) != 0) {
                            if (gZ.j != 0) {
                                // label LABEL_42:
                                gZ.j[7] = v419;
                                if (((int)(NativeSupport.raw(50211, v418))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v68 = NativeSupport.newString(stack);
                                    v418 = v68.intern();
                                    v70 = NewGlobalRef(v418);
                                    v418 = sub_46EF4360ED20(env, 50211, v70);
                                }
                                gZ.i[8] = v418;
                                if (((int)(NativeSupport.raw(50212, v417))) != 0) {
                                } else {
                                    __rdtsc();
                                    v71 = NativeSupport.newString(&0x4900300047000B);
                                    v417 = v71.intern();
                                    v73 = NewGlobalRef(v417);
                                    v417 = sub_46EF4360ED20(env, 50212, v73);
                                }
                                gZ.i[9] = v417;
                                if (((int)(NativeSupport.raw(50213, v416))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v74 = NativeSupport.newString(stack);
                                    v416 = v74.intern();
                                    v76 = NewGlobalRef(v416);
                                    v416 = sub_46EF4360ED20(env, 50213, v76);
                                }
                                gZ.i[10] = v416;
                                if (((int)(NativeSupport.raw(50214, v415))) != 0) {
                                } else {
                                    __rdtsc();
                                    v77 = NativeSupport.newString(&0x21002B0074001B);
                                    v415 = v77.intern();
                                    v79 = NewGlobalRef(v415);
                                    v415 = sub_46EF4360ED20(env, 50214, v79);
                                }
                                gZ.i[11] = v415;
                                gZ.i[12] = Boolean.TYPE;
                                if (((int)(NativeSupport.raw(50215, v414))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v39 = NativeSupport.newString(stack);
                                    v414 = v39.intern();
                                    v41 = NewGlobalRef(v414);
                                    v414 = sub_46EF4360ED20(env, 50215, v41);
                                }
                                if (gZ.j != 0) {
                                    gZ.j[12] = v414;
                                    if (((int)(NativeSupport.raw(50216, v413))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v80 = NativeSupport.newString(&0x20022007A0028);
                                        v413 = v80.intern();
                                        v82 = NewGlobalRef(v413);
                                        v413 = sub_46EF4360ED20(env, 50216, v82);
                                    }
                                    gZ.i[13] = v413;
                                    gZ.i[14] = Double.TYPE;
                                    if (((int)(NativeSupport.raw(50217, v412))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v91 = NativeSupport.newString(stack);
                                        v412 = v91.intern();
                                        v93 = NewGlobalRef(v412);
                                        v412 = sub_46EF4360ED20(env, 50217, v93);
                                    }
                                    if (gZ.j != 0) {
                                        gZ.j[14] = v412;
                                        if (((int)(NativeSupport.raw(50218, v411))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v95 = NativeSupport.newString(&0x29000900710049);
                                            v411 = v95.intern();
                                            v97 = NewGlobalRef(v411);
                                            v411 = sub_46EF4360ED20(env, 50218, v97);
                                        }
                                        gZ.i[15] = v411;
                                        if (((int)(NativeSupport.raw(50219, v410))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v99 = NativeSupport.newString(&0x1D0004007F002E);
                                            v410 = v99.intern();
                                            v101 = NewGlobalRef(v410);
                                            v410 = sub_46EF4360ED20(env, 50219, v101);
                                        }
                                        gZ.i[16] = v410;
                                        if (((int)(NativeSupport.raw(50220, v409))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v103 = NativeSupport.newString(stack);
                                            v409 = v103.intern();
                                            v105 = NewGlobalRef(v409);
                                            v409 = sub_46EF4360ED20(env, 50220, v105);
                                        }
                                        gZ.i[17] = v409;
                                        if (((int)(NativeSupport.raw(50221, v408))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v107 = NativeSupport.newString(&7274605);
                                            v408 = v107.intern();
                                            v109 = NewGlobalRef(v408);
                                            v408 = sub_46EF4360ED20(env, 50221, v109);
                                        }
                                        gZ.i[18] = v408;
                                        if (((int)(NativeSupport.raw(50222, v407))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v111 = NativeSupport.newString(&3801191);
                                            v407 = v111.intern();
                                            v113 = NewGlobalRef(v407);
                                            v407 = sub_46EF4360ED20(env, 50222, v113);
                                        }
                                        gZ.i[19] = v407;
                                        if (((int)(NativeSupport.raw(50223, v406))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v115 = NativeSupport.newString(&0x31002500070022);
                                            v406 = v115.intern();
                                            v117 = NewGlobalRef(v406);
                                            v406 = sub_46EF4360ED20(env, 50223, v117);
                                        }
                                        gZ.i[20] = v406;
                                        if (((int)(NativeSupport.raw(50224, v405))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v119 = NativeSupport.newString(&2293786);
                                            v405 = v119.intern();
                                            v121 = NewGlobalRef(v405);
                                            v405 = sub_46EF4360ED20(env, 50224, v121);
                                        }
                                        gZ.i[21] = v405;
                                        if (((int)(NativeSupport.raw(50225, v404))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v123 = NativeSupport.newString(&0x24003000260000);
                                            v404 = v123.intern();
                                            v125 = NewGlobalRef(v404);
                                            v404 = sub_46EF4360ED20(env, 50225, v125);
                                        }
                                        gZ.i[22] = v404;
                                        if (((int)(NativeSupport.raw(50226, v403))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v127 = NativeSupport.newString(stack);
                                            v403 = v127.intern();
                                            v129 = NewGlobalRef(v403);
                                            v403 = sub_46EF4360ED20(env, 50226, v129);
                                        }
                                        gZ.i[23] = v403;
                                        if (((int)(NativeSupport.raw(50227, v402))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v131 = NativeSupport.newString(&0x6C003600310002);
                                            v402 = v131.intern();
                                            v133 = NewGlobalRef(v402);
                                            v402 = sub_46EF4360ED20(env, 50227, v133);
                                        }
                                        gZ.i[24] = v402;
                                        gZ.i[25] = Float.TYPE;
                                        if (((int)(NativeSupport.raw(50228, v401))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v142 = NativeSupport.newString(stack);
                                            v401 = v142.intern();
                                            v144 = NewGlobalRef(v401);
                                            v401 = sub_46EF4360ED20(env, 50228, v144);
                                        }
                                        if (gZ.j != 0) {
                                            gZ.j[25] = v401;
                                            if (((int)(NativeSupport.raw(50229, v400))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v146 = NativeSupport.newString(&0x1B005900450043);
                                                v400 = v146.intern();
                                                v148 = NewGlobalRef(v400);
                                                v400 = sub_46EF4360ED20(env, 50229, v148);
                                            }
                                            gZ.i[26] = v400;
                                            if (((int)(NativeSupport.raw(50230, v399))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v150 = NativeSupport.newString(&0x75002900550073);
                                                v399 = v150.intern();
                                                v152 = NewGlobalRef(v399);
                                                v399 = sub_46EF4360ED20(env, 50230, v152);
                                            }
                                            gZ.i[27] = v399;
                                            if (((int)(NativeSupport.raw(50232, v398))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v154 = NativeSupport.newString(&0x5700720028003E);
                                                v398 = v154.intern();
                                                v156 = NewGlobalRef(v398);
                                                v398 = sub_46EF4360ED20(env, 50232, v156);
                                            }
                                            gZ.i[28] = v398;
                                            if (((int)(NativeSupport.raw(50233, v397))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v158 = NativeSupport.newString(&0x33001E002C0063);
                                                v397 = v158.intern();
                                                v160 = NewGlobalRef(v397);
                                                v397 = sub_46EF4360ED20(env, 50233, v160);
                                            }
                                            gZ.i[29] = v397;
                                            if (((int)(NativeSupport.raw(50234, v396))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v162 = NativeSupport.newString(&0x450070000C0047);
                                                v396 = v162.intern();
                                                v164 = NewGlobalRef(v396);
                                                v396 = sub_46EF4360ED20(env, 50234, v164);
                                            }
                                            gZ.i[30] = v396;
                                            if (((int)(NativeSupport.raw(50236, v395))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v166 = NativeSupport.newString(&917566);
                                                v395 = v166.intern();
                                                v168 = NewGlobalRef(v395);
                                                v395 = sub_46EF4360ED20(env, 50236, v168);
                                            }
                                            gZ.i[31] = v395;
                                            if (((int)(NativeSupport.raw(50237, v394))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v170 = NativeSupport.newString(stack);
                                                v394 = v170.intern();
                                                v172 = NewGlobalRef(v394);
                                                v394 = sub_46EF4360ED20(env, 50237, v172);
                                            }
                                            gZ.i[32] = v394;
                                            if (((int)(NativeSupport.raw(50238, v393))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v174 = NativeSupport.newString(stack);
                                                v393 = v174.intern();
                                                v176 = NewGlobalRef(v393);
                                                v393 = sub_46EF4360ED20(env, 50238, v176);
                                            }
                                            gZ.i[33] = v393;
                                            if (((int)(NativeSupport.raw(50239, v392))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v178 = NativeSupport.newString(&7208971);
                                                v392 = v178.intern();
                                                v180 = NewGlobalRef(v392);
                                                v392 = sub_46EF4360ED20(env, 50239, v180);
                                            }
                                            gZ.i[34] = v392;
                                            if (((int)(NativeSupport.raw(50240, v391))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v182 = NativeSupport.newString(&0x5E00280055);
                                                v391 = v182.intern();
                                                v184 = NewGlobalRef(v391);
                                                v391 = sub_46EF4360ED20(env, 50240, v184);
                                            }
                                            gZ.i[35] = v391;
                                            if (((int)(NativeSupport.raw(50241, v390))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v186 = NativeSupport.newString(stack);
                                                v390 = v186.intern();
                                                v188 = NewGlobalRef(v390);
                                                v390 = sub_46EF4360ED20(env, 50241, v188);
                                            }
                                            gZ.i[36] = v390;
                                            if (((int)(NativeSupport.raw(50242, v389))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v190 = NativeSupport.newString(stack);
                                                v389 = v190.intern();
                                                v192 = NewGlobalRef(v389);
                                                v389 = sub_46EF4360ED20(env, 50242, v192);
                                            }
                                            gZ.i[37] = v389;
                                            if (((int)(NativeSupport.raw(50243, v388))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v194 = NativeSupport.newString(stack);
                                                v388 = v194.intern();
                                                v196 = NewGlobalRef(v388);
                                                v388 = sub_46EF4360ED20(env, 50243, v196);
                                            }
                                            gZ.i[38] = v388;
                                            if (((int)(NativeSupport.raw(50244, v387))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v198 = NativeSupport.newString(stack);
                                                v387 = v198.intern();
                                                v200 = NewGlobalRef(v387);
                                                v387 = sub_46EF4360ED20(env, 50244, v200);
                                            }
                                            gZ.i[39] = v387;
                                            if (((int)(NativeSupport.raw(50245, v386))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v202 = NativeSupport.newString(stack);
                                                v386 = v202.intern();
                                                v204 = NewGlobalRef(v386);
                                                v386 = sub_46EF4360ED20(env, 50245, v204);
                                            }
                                            gZ.i[40] = v386;
                                            if (((int)(NativeSupport.raw(50246, v385))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v206 = NativeSupport.newString(stack);
                                                v385 = v206.intern();
                                                v208 = NewGlobalRef(v385);
                                                v385 = sub_46EF4360ED20(env, 50246, v208);
                                            }
                                            gZ.i[41] = v385;
                                            if (((int)(NativeSupport.raw(50247, v384))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v210 = NativeSupport.newString(stack);
                                                v384 = v210.intern();
                                                v212 = NewGlobalRef(v384);
                                                v384 = sub_46EF4360ED20(env, 50247, v212);
                                            }
                                            gZ.i[42] = v384;
                                            if (((int)(NativeSupport.raw(50248, v383))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v214 = NativeSupport.newString(stack);
                                                v383 = v214.intern();
                                                v216 = NewGlobalRef(v383);
                                                v383 = sub_46EF4360ED20(env, 50248, v216);
                                            }
                                            gZ.i[43] = v383;
                                            if (((int)(NativeSupport.raw(50250, v382))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v218 = NativeSupport.newString(stack);
                                                v382 = v218.intern();
                                                v220 = NewGlobalRef(v382);
                                                v382 = sub_46EF4360ED20(env, 50250, v220);
                                            }
                                            gZ.i[44] = v382;
                                            if (((int)(NativeSupport.raw(50251, v381))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v222 = NativeSupport.newString(stack);
                                                v381 = v222.intern();
                                                v224 = NewGlobalRef(v381);
                                                v381 = sub_46EF4360ED20(env, 50251, v224);
                                            }
                                            gZ.i[45] = v381;
                                            if (((int)(NativeSupport.raw(50253, v380))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v226 = NativeSupport.newString(stack);
                                                v380 = v226.intern();
                                                v228 = NewGlobalRef(v380);
                                                v380 = sub_46EF4360ED20(env, 50253, v228);
                                            }
                                            gZ.i[46] = v380;
                                            if (((int)(NativeSupport.raw(50255, v379))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v230 = NativeSupport.newString(stack);
                                                v379 = v230.intern();
                                                v232 = NewGlobalRef(v379);
                                                v379 = sub_46EF4360ED20(env, 50255, v232);
                                            }
                                            gZ.i[47] = v379;
                                            if (((int)(NativeSupport.raw(50256, v378))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v234 = NativeSupport.newString(stack);
                                                v378 = v234.intern();
                                                v236 = NewGlobalRef(v378);
                                                v378 = sub_46EF4360ED20(env, 50256, v236);
                                            }
                                            gZ.i[48] = v378;
                                            if (((int)(NativeSupport.raw(50258, v377))) != 0) {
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
                                                v238 = NativeSupport.newString(stack);
                                                v377 = v238.intern();
                                                v240 = NewGlobalRef(v377);
                                                v377 = sub_46EF4360ED20(env, 50258, v240);
                                            }
                                            gZ.i[49] = v377;
                                            if (((int)(NativeSupport.raw(50259, v376))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v242 = NativeSupport.newString(stack);
                                                v376 = v242.intern();
                                                v244 = NewGlobalRef(v376);
                                                v376 = sub_46EF4360ED20(env, 50259, v244);
                                            }
                                            gZ.i[50] = v376;
                                            if (((int)(NativeSupport.raw(50260, v375))) != 0) {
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
                                                v246 = NativeSupport.newString(&0x1E0062005C0002);
                                                v375 = v246.intern();
                                                v248 = NewGlobalRef(v375);
                                                v375 = sub_46EF4360ED20(env, 50260, v248);
                                            }
                                            gZ.i[51] = v375;
                                            if (((int)(NativeSupport.raw(50261, v374))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v250 = NativeSupport.newString(stack);
                                                v374 = v250.intern();
                                                v252 = NewGlobalRef(v374);
                                                v374 = sub_46EF4360ED20(env, 50261, v252);
                                            }
                                            gZ.i[52] = v374;
                                            if (((int)(NativeSupport.raw(50262, v373))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v254 = NativeSupport.newString(stack);
                                                v373 = v254.intern();
                                                v256 = NewGlobalRef(v373);
                                                v373 = sub_46EF4360ED20(env, 50262, v256);
                                            }
                                            gZ.i[53] = v373;
                                            if (((int)(NativeSupport.raw(50263, v372))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v258 = NativeSupport.newString(stack);
                                                v372 = v258.intern();
                                                v260 = NewGlobalRef(v372);
                                                v372 = sub_46EF4360ED20(env, 50263, v260);
                                            }
                                            gZ.i[54] = v372;
                                            if (((int)(NativeSupport.raw(50264, v371))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v262 = NativeSupport.newString(stack);
                                                v371 = v262.intern();
                                                v264 = NewGlobalRef(v371);
                                                v371 = sub_46EF4360ED20(env, 50264, v264);
                                            }
                                            gZ.i[55] = v371;
                                            if (((int)(NativeSupport.raw(50265, v370))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v266 = NativeSupport.newString(stack);
                                                v370 = v266.intern();
                                                v268 = NewGlobalRef(v370);
                                                v370 = sub_46EF4360ED20(env, 50265, v268);
                                            }
                                            gZ.i[56] = v370;
                                            if (((int)(NativeSupport.raw(50266, v369))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v270 = NativeSupport.newString(stack);
                                                v369 = v270.intern();
                                                v272 = NewGlobalRef(v369);
                                                v369 = sub_46EF4360ED20(env, 50266, v272);
                                            }
                                            gZ.i[57] = v369;
                                            if (((int)(NativeSupport.raw(50267, v368))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v274 = NativeSupport.newString(stack);
                                                v368 = v274.intern();
                                                v276 = NewGlobalRef(v368);
                                                v368 = sub_46EF4360ED20(env, 50267, v276);
                                            }
                                            gZ.i[58] = v368;
                                            if (((int)(NativeSupport.raw(50268, v367))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v278 = NativeSupport.newString(stack);
                                                v367 = v278.intern();
                                                v280 = NewGlobalRef(v367);
                                                v367 = sub_46EF4360ED20(env, 50268, v280);
                                            }
                                            gZ.i[59] = v367;
                                            if (((int)(NativeSupport.raw(50269, v366))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v282 = NativeSupport.newString(stack);
                                                v366 = v282.intern();
                                                v284 = NewGlobalRef(v366);
                                                v366 = sub_46EF4360ED20(env, 50269, v284);
                                            }
                                            gZ.i[60] = v366;
                                            if (((int)(NativeSupport.raw(50270, v365))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v286 = NativeSupport.newString(stack);
                                                v365 = v286.intern();
                                                v288 = NewGlobalRef(v365);
                                                v365 = sub_46EF4360ED20(env, 50270, v288);
                                            }
                                            gZ.i[61] = v365;
                                            if (((int)(NativeSupport.raw(50272, v364))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v290 = NativeSupport.newString(stack);
                                                v364 = v290.intern();
                                                v292 = NewGlobalRef(v364);
                                                v364 = sub_46EF4360ED20(env, 50272, v292);
                                            }
                                            gZ.i[62] = v364;
                                            if (((int)(NativeSupport.raw(50274, v363))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v294 = NativeSupport.newString(stack);
                                                v363 = v294.intern();
                                                v296 = NewGlobalRef(v363);
                                                v363 = sub_46EF4360ED20(env, 50274, v296);
                                            }
                                            gZ.i[63] = v363;
                                            if (((int)(NativeSupport.raw(50276, v362))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v298 = NativeSupport.newString(&0x52006E004E0062);
                                                v362 = v298.intern();
                                                v300 = NewGlobalRef(v362);
                                                v362 = sub_46EF4360ED20(env, 50276, v300);
                                            }
                                            gZ.i[64] = v362;
                                            if (((int)(NativeSupport.raw(50277, v361))) != 0) {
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
                                                v302 = NativeSupport.newString(stack);
                                                v361 = v302.intern();
                                                v304 = NewGlobalRef(v361);
                                                v361 = sub_46EF4360ED20(env, 50277, v304);
                                            }
                                            gZ.i[65] = v361;
                                            if (((int)(NativeSupport.raw(50278, v360))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v306 = NativeSupport.newString(stack);
                                                v360 = v306.intern();
                                                v308 = NewGlobalRef(v360);
                                                v360 = sub_46EF4360ED20(env, 50278, v308);
                                            }
                                            gZ.i[66] = v360;
                                            if (((int)(NativeSupport.raw(50279, v359))) != 0) {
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
                                                v310 = NativeSupport.newString(&0x58001F00280057);
                                                v359 = v310.intern();
                                                v312 = NewGlobalRef(v359);
                                                v359 = sub_46EF4360ED20(env, 50279, v312);
                                            }
                                            gZ.i[67] = v359;
                                            if (((int)(NativeSupport.raw(50280, v358))) != 0) {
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
                                                v314 = NativeSupport.newString(stack);
                                                v358 = v314.intern();
                                                v316 = NewGlobalRef(v358);
                                                v358 = sub_46EF4360ED20(env, 50280, v316);
                                            }
                                            gZ.i[68] = v358;
                                            if (((int)(NativeSupport.raw(50282, v357))) != 0) {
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
                                                v318 = NativeSupport.newString(stack);
                                                v357 = v318.intern();
                                                v320 = NewGlobalRef(v357);
                                                v357 = sub_46EF4360ED20(env, 50282, v320);
                                            }
                                            gZ.i[69] = v357;
                                            if (((int)(NativeSupport.raw(50285, v356))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v322 = NativeSupport.newString(stack);
                                                v356 = v322.intern();
                                                v324 = NewGlobalRef(v356);
                                                v356 = sub_46EF4360ED20(env, 50285, v324);
                                            }
                                            gZ.i[70] = v356;
                                            if (((int)(NativeSupport.raw(50286, v355))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v326 = NativeSupport.newString(stack);
                                                v355 = v326.intern();
                                                v328 = NewGlobalRef(v355);
                                                v355 = sub_46EF4360ED20(env, 50286, v328);
                                            }
                                            gZ.i[71] = v355;
                                            if (((int)(NativeSupport.raw(50287, v354))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v330 = NativeSupport.newString(stack);
                                                v354 = v330.intern();
                                                v332 = NewGlobalRef(v354);
                                                v354 = sub_46EF4360ED20(env, 50287, v332);
                                            }
                                            gZ.i[72] = v354;
                                            if (((int)(NativeSupport.raw(50288, v353))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v334 = NativeSupport.newString(stack);
                                                v353 = v334.intern();
                                                v336 = NewGlobalRef(v353);
                                                v353 = sub_46EF4360ED20(env, 50288, v336);
                                            }
                                            gZ.i[73] = v353;
                                            if (((int)(NativeSupport.raw(50290, v352))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v338 = NativeSupport.newString(stack);
                                                v352 = v338.intern();
                                                v340 = NewGlobalRef(v352);
                                                v352 = sub_46EF4360ED20(env, 50290, v340);
                                            }
                                            gZ.i[74] = v352;
                                            if (((int)(NativeSupport.raw(50292, v351))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v342 = NativeSupport.newString(stack);
                                                v351 = v342.intern();
                                                v344 = NewGlobalRef(v351);
                                                v351 = sub_46EF4360ED20(env, 50292, v344);
                                            }
                                            gZ.i[75] = v351;
                                            if (((int)(NativeSupport.raw(50294, v350))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v346 = NativeSupport.newString(stack);
                                                v350 = v346.intern();
                                                v348 = NewGlobalRef(v350);
                                                v350 = sub_46EF4360ED20(env, 50294, v348);
                                            }
                                            gZ.i[76] = v350;
                                            return;
                                        }
        }
        }
                                // label LABEL_235:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v65 = NativeSupport.newString(stack);
                            v419 = v65.intern();
                            v67 = NewGlobalRef(v419);
                            v419 = sub_46EF4360ED20(env, 50210, v67);
                            if (gZ.j != 0) {
                                // goto LABEL_42;
                            }
                        }
                        // goto LABEL_235;
                    }
                }
                // goto LABEL_235;
            }
        }
        // goto LABEL_235;
    }

    // native EA: 0x46ef39443700  ((JJ)Ljava/lang/Class;)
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

        v53 = gZ.a(arg0);
        v54 = v53;
        if (gZ.i == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= gZ.i.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((gZ.i[0] == 0) || (v15 = gZ.i[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((gZ.i[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (gZ.class == 0) {
            // goto LABEL_41;
        }
        if (gZ.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (gZ.j == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, gZ.class, gZ.j);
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
        if (gZ.class == 0) {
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
        if (gZ.class == 0) {
            // goto LABEL_41;
        }
        if (gZ.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, gZ.class, gZ.i);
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

    // native EA: 0x46ef39443ee0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef39444360  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (gZ.class == 0) {
            // goto LABEL_4;
        }
        if (gZ.a == 0) {
            // goto LABEL_4;
        }
        v30 = gZ.a(arg0);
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
                if (gZ.class == 0) {
                    // goto LABEL_4;
                }
                if (gZ.b == 0) {
                    // goto LABEL_4;
                }
                v30 = gZ.b(v30);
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

    // native EA: 0x46ef39444740  ((JJ)Ljava/lang/reflect/Field;)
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

        if (gZ.class == 0) {
            // goto LABEL_4;
        }
        if (gZ.a == 0) {
            // goto LABEL_4;
        }
        v150 = gZ.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (gZ.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (gZ.i == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= gZ.i.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (gZ.i[0] != 0) {
            v16 = gZ.i[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (gZ.j == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (gZ.j == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < gZ.j.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (gZ.j[0] != 0) {
                        v150 = gZ.j[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (gZ.j[0] != 0) {
                            v150 = gZ.j[0].substring(v151);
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
                            if (gZ.class == 0) {
                                // goto LABEL_4;
                            }
                            if (gZ.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = gZ.b(v150);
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
                            if (gZ.j[0] != 0) {
                                v150 = gZ.j[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (gZ.j[0] != 0) {
                                    v150 = gZ.j[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (gZ.j[0] != 0) {
                                        v150 = gZ.j[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = gZ.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (gZ.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = gZ.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (gZ.i == 0) {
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
                                                if (gZ.i == 0) {
                                                    // goto LABEL_182;
                                                }
                                                gZ.i[(int)v151] = v124;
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
                                                        if (gZ.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (gZ.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = gZ.b(v150);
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
                                            if (gZ.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = gZ.j[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(50231, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 50231, v94);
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
                                                if (((int)(NativeSupport.raw(50235, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 50235, v148);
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
                                            if (gZ.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = gZ.j[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = gZ.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (gZ.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (gZ.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = gZ.b(&0x45F4221CD655A);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = gZ.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (gZ.class == 0) {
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
        v108 = gZ.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (gZ.i[0] == 0) {
            // goto LABEL_182;
        }
        v150 = gZ.i[0].getKey();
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

    // native EA: 0x46ef39446720  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef39446ea0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (gZ.class == 0) {
            // goto LABEL_4;
        }
        if (gZ.a == 0) {
            // goto LABEL_4;
        }
        v37 = gZ.a(arg0);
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
                if (gZ.class == 0) {
                    // goto LABEL_4;
                }
                if (gZ.b == 0) {
                    // goto LABEL_4;
                }
                v37 = gZ.b(v37);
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

    // native EA: 0x46ef39447300  ((JJ)Ljava/lang/reflect/Method;)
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

        if (gZ.class == 0) {
            // goto LABEL_4;
        }
        if (gZ.a == 0) {
            // goto LABEL_4;
        }
        v315 = gZ.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (gZ.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (gZ.i == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= gZ.i.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((gZ.i[0] == 0) || (v16 = gZ.i[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = gZ.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (gZ.i[0] != 0) {
                v315 = gZ.i[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.j == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.j.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
        if (gZ.class == 0) {
            // goto LABEL_4;
        }
        if (gZ.b == 0) {
            // goto LABEL_4;
        }
        v315 = gZ.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
                if (gZ.class == 0) {
                    // goto LABEL_4;
                }
                if (gZ.b == 0) {
                    // goto LABEL_4;
                }
                v315 = gZ.b(v315);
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
        if (gZ.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (gZ.a == 0) {
                // goto LABEL_4;
            }
            v315 = gZ.a(&AbstractMap.SimpleImmutableEntry.j[0]);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(50249, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 50249, v105);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = gZ.b(&0x45F4221CD655A);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.j[0].getInterfaces();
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
                            if (gZ.class == 0) {
                                // goto LABEL_4;
                            }
                            if (gZ.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = gZ.b(v315);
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
                        if (gZ.i == 0) {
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
                        if (gZ.i == 0) {
                            // goto LABEL_289;
                        }
                        gZ.i[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(50252, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 50252, v172);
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
                        if (((int)(NativeSupport.raw(50254, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 50254, v197);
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
                        if (gZ.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = gZ.i[0].getName();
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
                        if (gZ.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = gZ.i[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.j[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.j[0][0];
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
                                if (((int)(NativeSupport.raw(50257, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 50257, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.j[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.j[0].toString();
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
                        if (gZ.class == 0) {
                            // goto LABEL_4;
                        }
                        if (gZ.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = gZ.b(&0x45F4221CD655A);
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
            if (gZ.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.i == 0) {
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
        if (Class.i == 0) {
            // goto LABEL_289;
        }
        Class.i[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3944a820  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 221) {
            if ((((int)v138) != 78) && (((int)v138) != 122)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 227) || (((int)v138) == 222)) {
            // label LABEL_11:
            if (gZ.class == 0) {
                // goto LABEL_22;
            }
            if (gZ.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (gZ.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, gZ.class, gZ.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (gZ.i == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, gZ.class, gZ.i);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (gZ.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, gZ.class, gZ.a, arg4);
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
                        case 227:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 222:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 78:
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
        if (gZ.class == 0) {
            // goto LABEL_22;
        }
        if (gZ.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, gZ.class, gZ.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (gZ.i == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, gZ.class, gZ.i);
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
        if (gZ.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, gZ.class, gZ.a, arg4);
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
                                if (v138 == 90) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 80) {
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
        if (((int)(NativeSupport.raw(50271, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 50271, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(50273, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 50273, v110);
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
        if (((int)(NativeSupport.raw(50275, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 50275, v113);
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

    // native EA: 0x46ef3944c640  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = gZ.a(arg0);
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

    // native EA: 0x46ef3944ccc0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (gZ.class == 0) {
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
        if (gZ.class == 0) {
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
        if (((int)(NativeSupport.raw(50281, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 50281, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(50283, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 50283, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(50284, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 50284, v79);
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
            super.<init>(v86, gZ.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3944de70  (()V)
    // lift confidence: low
    private static void _d6fe11197f529bf6fc8e51eb2b633329() {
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
            int v57;
            long v67;
            long v74;
            long v76;
            long v77;
            long v79;
            int v83;
            int v84;
            long v85;
            long v88;
            long v89;
            long v91;
            int v106;
            int v107;
            int v109;
            long v115;
            long v124;
            long v125;
            long v126;
            long v127;
            long v134;
            long v135;
            long v136;
            long v137;
            int v156;
            Object[] v157 = new Object[2];
            Object[] v159 = new Object[6];
            Object[] v160 = new Object[12];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v124 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v124 == 0) {
            // goto LABEL_146;
        }
        v124 = v124.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.YK == 0) {
            // goto LABEL_4;
        }
        v124 = odd.YK(v124);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (gZ.class == 0) {
            // goto LABEL_4;
        }
        if (gZ.a == 0) {
            // goto LABEL_4;
        }
        gZ.a = v124;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v124 = 77;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v124 = new Object[(int)v124];
        if (v124 == 0) {
            // goto LABEL_4;
        }
        if (gZ.i == 0) {
            // goto LABEL_4;
        }
        gZ.i = v124;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v124 = 77;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v124 = new String[(int)v124];
        if (v124 == 0) {
            // goto LABEL_4;
        }
        if (gZ.j == 0) {
            // goto LABEL_4;
        }
        gZ.j = v124;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (gZ.b == 0) {
            // goto LABEL_4;
        }
        gZ.b();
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
        v126.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_146;
        }
        super.<init>(v126);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (gZ.class == 0) {
            // goto LABEL_4;
        }
        if (gZ.e == 0) {
            // goto LABEL_4;
        }
        gZ.e = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (gZ.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = gZ.a ^ 0x73CEB3232779;
        if (((int)(NativeSupport.raw(50289, v137))) != 0) {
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
            v137 = v48.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v50 = NewGlobalRef(v137);
            v31 = sub_46EF4360ED20(env, 50289, v50);
        }
        v124 = Cipher.getInstance(v31);
        v125 = (int)(((int)(v124 >>> 32)) >>> 32);
        v125 = 2;
        if (((int)(NativeSupport.raw(50291, v136))) != 0) {
        } else {
            __rdtsc();
            v51 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v136 = v51.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v53 = NewGlobalRef(v136);
            v36 = sub_46EF4360ED20(env, 50291, v53);
        }
        v126.m256i_i64[0] = v36;
        v126.m256i_i64[0] = SecretKeyFactory.getInstance(v126);
        v126.m256i_i32[2] = 8;
        v40 = new byte[8];
        v126.m256i_i64[1] = v40;
        if (v40 != 0) {
            v126.m256i_i64[2] = v40;
            v126.m256i_i32[6] = 0;
            v42 = HIBYTE(gZ.a);
            v127 = (int)(((int)(v42 >>> 32)) >>> 32);
            v127 = (byte)v42;
            if ((v126.m256i_i32[6] >= v40.length) || (v126.m256i_i32[6] < 0)) {
                // label LABEL_66:
                // goto LABEL_147;
            }
            NativeSupport.setByteArrayRegion(v40, v126.m256i_u32[6], 1, v127);
            while (1) {
                v126.m256i_i64[2] = v126.m256i_i64[1];
                v126.m256i_i32[6] = 1;
                v127 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v126.m256i_i64[1] == 0) {
                    break;
                }
                v57 = v126.m256i_i64[1].length;
                if ((v126.m256i_i32[6] >= v57) || (v126.m256i_i32[6] < 0)) {
                    // goto LABEL_66;
                }
                NativeSupport.setByteArrayRegion(v126.m256i_i64[1], v126.m256i_u32[6], 1, v127);
                if (0 >= 0xFF) {
                    v156 = *v126.m256i_i8;
                    *v126.m256i_i8 = v156;
                } else {
                    v55 = 0 + 1;
                }
                v126.m256i_i32[4] = ++v45;
                v126.m256i_i32[6] = 8;
                if (8 == 64) {
                    v126.m256i_i64[2] = new DESKeySpec();
                    if (v126.m256i_i64[2] != 0) {
                        *(v126.m256i_u64[2]) = *(v126.m256i_u64[1]);
                        v126.m256i_i64[1] = v126.m256i_i64[3];
                        v126.m256i_i64[2] = v126.m256i_i64[3];
                        v126.m256i_i64[3] = v126.m256i_i64[2];
                        if (v126.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v126.m256i_u64[3]);
                        if (v126.m256i_i64[0] == 0) {
                            break;
                        }
                        v126.m256i_i64[0] = v126.m256i_i64[0].generateSecret(v126.m256i_u64[1]);
                        v67 = new IvParameterSpec();
                        v126.m256i_i64[1] = v67;
                        if (v67 != 0) {
                            v126.m256i_i64[2] = v67;
                            v126.m256i_i32[6] = 8;
                            v126.m256i_i64[3] = new byte[8];
                            if (v126.m256i_i64[3] != 0) {
                                if (v126.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v126.m256i_u64[3]);
                                if (v124 == 0) {
                                    break;
                                }
                                v124.init(v125);
                                v124 = 3;
                                v74 = new String[(int)v124];
                                if (v74 != 0) {
                                    v124 = 0;
                                    if (((int)(NativeSupport.raw(50293, v135))) != 0) {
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
                                        v77 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v135 = v77.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v79 = NewGlobalRef(v135);
                                        v76 = sub_46EF4360ED20(env, 50293, v79);
                                    }
                                    v124 = sub_46EF4360F510(env, v76);
                                    while (1) {
                                        v84 = (-1) + 1;
                                        v125 = v84;
                                        v85 = (int)(((int)(v125 >>> 32)) >>> 32);
                                        v126.m256i_i32[2] = 16;
                                        v85 = 16 + v84;
                                        v126.m256i_i64[0] = v85;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v76 == 0) {
                                            // goto LABEL_146;
                                        }
                                        v124 = v76.substring(v125);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v125 = -1;
                                        if (((int)(NativeSupport.raw(50295, v134))) != 0) {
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
                                            v134 = v89.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v91 = NewGlobalRef(v134);
                                            v88 = sub_46EF4360ED20(env, 50295, v91);
                                        }
                                        v126.m256i_i64[0] = v88;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.getBytes == 0) {
                                            break;
                                        }
                                        if (v124 == 0) {
                                            // goto LABEL_146;
                                        }
                                        v125 = v124.getBytes(v126);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v126.m256i_i64[0] = v125;
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v124 == 0) {
                                            // goto LABEL_146;
                                        }
                                        v125 = v124.doFinal(v126);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (gZ.class == 0) {
                                            break;
                                        }
                                        if (gZ.a == 0) {
                                            break;
                                        }
                                        v125 = gZ.a(v125);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.intern == 0) {
                                            break;
                                        }
                                        if (v125 == 0) {
                                            // goto LABEL_146;
                                        }
                                        v125 = v125.intern();
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (v55 < 0xFF) {
                                            v106 = v55 + 1;
        }
                                        v126.m256i_i32[0] = 0;
                                        v126.m256i_i64[0] = v125;
                                        if (v74 == 0) {
                                            // goto LABEL_146;
                                        }
                                        v74[0] = v125;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v124 = 16 + v84;
                                        v107 = 16 + v84;
                                        v125 = __PAIR64__((int)(v124 >>> 32), v124);
                                        if ((16 + v84) >= v124) {
                                            gZ.c = v74;
                                            v115 = new ConcurrentHashMap();
                                            if (v115 != 0) {
                                                if (v115 == 0) {
                                                    // goto LABEL_146;
                                                }
                                                super.<init>();
                                                gZ.d = v115;
                                            }
                                            // goto LABEL_4;
                                        }
                                        v125 = v107;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.charAt == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v76 == 0) {
                                            // goto LABEL_146;
                                        }
                                        v124 = v76.charAt(v125);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (0 == 255) {
                                        } else {
                                            v109 = 0 + 1;
                                        }
                                        v83 = 0 + 1;
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_146:
            // label LABEL_147:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
