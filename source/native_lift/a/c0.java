package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/c0
public class c0 {

    private static String O; // Ljava/lang/String;
    private static String u; // Ljava/lang/String;
    private static int[] v; // [I
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public c0() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3687e150  ((Ljava/lang/String;Lcom/mojang/blaze3d/shaders/ShaderType;)Ljava/lang/String;)
    // lift confidence: low
    public static String w(String arg0, ShaderType arg1) {
            long v13;
            long v14;
            long v16;
            long v18;
            long v19;
            long v23;
            long v27;
            long v31;
            long v33;
            long v35;
            long v39;
            long v43;
            long v48;
            long v104;
            long v106;
            long v113;
            long v118;
            long v128;
            long v130;
            long v136;
            long v138;
            long v145;
            long v147;
            long v151;
            long v155;
            long v159;
            long v161;
            long v163;
            long v169;
            long v174;
            long v175;
            long v177;
            long v181;
            long v185;
            long v190;
            long v193;
            long v195;
            long v197;
            long v200;
            long v203;
            long v208;
            long v212;
            long v222;
            long v224;
            long v230;
            long v233;
            long v241;
            long v246;
            long v247;
            long v249;
            long v251;
            long v255;
            long v259;
            long v266;
            long v268;
            long v270;
            long v273;
            long v274;

        if (ShaderType.class == 0) {
            // goto LABEL_42;
        }
        if (ShaderType.class == 0) {
            // goto LABEL_42;
        }
        v13 = env;
        if (ShaderType.VERTEX == 0) {
            // goto LABEL_9;
        }
        v14 = NativeSupport.raw(a1, ShaderType.class, ShaderType.VERTEX);
        v13 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_9;
        }
        if ((NativeSupport.raw(a1, arg1, v14)) == 0) {
            if (((int)(NativeSupport.raw(56748, v266))) == 0) {
                v104 = Object.lookup();
                return null;
                v106 = new Class[3];
                v106[0] = MethodHandles.Lookup.class;
                v106[1] = String.class;
                v106[2] = MethodType.class;
                v113 = MethodType.methodType();
                return null;
                v270 = v104.findStatic();
                return null;
                v118 = new Class[2];
                v118[0] = Integer.TYPE;
                v118[1] = Long.TYPE;
                v128 = MethodType.methodType();
                v130 = new Object[3];
                v130[0] = v104;
                v130[1] = "c";
                v130[2] = v128;
                v266 = InternalUtil.invokeMethodHandle();
                v266 = InternalUtil.spreadOf();
                v136 = NewGlobalRef(v266);
                v266 = sub_46EF4360ED20(a1, 56748, v136);
            }
            v35 = new Object[2];
            v39 = Integer.valueOf();
            v35[0] = v39;
            v43 = Long.valueOf();
            v35[1] = v43;
            v31 = InternalUtil.invokeSpread();
            // goto LABEL_149;
        }
        if (((int)(NativeSupport.raw(56745, v266))) == 0) {
            v48 = Object.lookup();
            v18 = env;
            if (Class.class == 0) {
                // goto LABEL_145;
            }
            v138 = NativeSupport.raw(a1, 3, Class.class, 0);
            v18 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_145;
            }
            NativeSupport.raw(a1, v138, 0, MethodHandles.Lookup.class);
            v18 = env;
            if (String.class == 0) {
                // goto LABEL_145;
            }
            NativeSupport.raw(a1, v138, 1, String.class);
            v18 = env;
            if (MethodType.class == 0) {
                // goto LABEL_145;
            }
            NativeSupport.raw(a1, v138, 2, MethodType.class);
            v145 = MethodType.methodType();
            v147 = env;
            v259 = NativeSupport.raw(a1, "a");
            v270 = v48.findStatic();
            v18 = env;
            if (Class.class == 0) {
                // goto LABEL_145;
            }
            v151 = NativeSupport.raw(a1, 2, Class.class, 0, v259, v145);
            v13 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_9;
            }
            v155 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v151[0] = v155;
            if (Long.class == 0) {
                // goto LABEL_42;
            }
            v13 = env;
            if (Long.TYPE == 0) {
                // label LABEL_9:
                v16 = NativeSupport.raw(a1);
                // goto LABEL_43;
            }
            v159 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v151[1] = v159;
            v161 = MethodType.methodType();
            v18 = env;
            if (Object.class == 0) {
                // goto LABEL_145;
            }
            v163 = NativeSupport.raw(a1, 3, Object.class, 0, v151);
            v163[0] = v48;
            v163[1] = "c";
            v163[2] = v161;
            v266 = InternalUtil.invokeMethodHandle();
            v266 = InternalUtil.spreadOf();
            v169 = NewGlobalRef(v266);
            v266 = sub_46EF4360ED20(a1, 56745, v169);
            // goto LABEL_12;
            // label LABEL_42:
            v16 = NativeSupport.exceptionOccurred();
            // goto LABEL_43;
        }
        // label LABEL_12:
        v18 = env;
        if (Object.class == 0) {
            // label LABEL_145:
            v16 = NativeSupport.raw(a1);
            // goto LABEL_43;
        }
        v19 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_42;
        }
        if (Integer.class == 0) {
            // goto LABEL_42;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_42;
        }
        v23 = Integer.valueOf();
        v19[0] = v23;
        if (NativeSupport.hasException()) {
            // goto LABEL_42;
        }
        if (Long.class == 0) {
            // goto LABEL_42;
        }
        if (Long.class == 0) {
            // goto LABEL_42;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_42;
        }
        v27 = Long.valueOf();
        v19[1] = v27;
        if (NativeSupport.hasException()) {
            // goto LABEL_42;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_42;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_42;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_42;
        }
        v31 = InternalUtil.invokeSpread();
        v33 = env;
        if (NativeSupport.hasException()) {
            v16 = NativeSupport.raw(a1);
            // goto LABEL_43;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_42;
        }
        // label LABEL_149:
        v174 = c0.t();
        if (((int)(NativeSupport.raw(56750, v274))) != 0) {
        } else {
            __rdtsc();
            v195 = NativeSupport.newString(&45);
            v274 = v195.intern();
            v197 = NewGlobalRef(v274);
            v175 = sub_46EF4360ED20(a1, 56750, v197);
        }
        if (((int)(NativeSupport.raw(56751, v266))) == 0) {
            v268 = Object.lookup();
            return null;
            v200 = new Class[3];
            v203 = env;
            NativeSupport.raw(a1, v200, 0, MethodHandles.Lookup.class);
            v200[1] = String.class;
            v200[2] = MethodType.class;
            v208 = MethodType.methodType();
            v268 = v268.findStatic();
            return null;
            v212 = new Class[2];
            v212[0] = Integer.TYPE;
            v212[1] = Long.TYPE;
            v222 = MethodType.methodType();
            v224 = new Object[3];
            v224[0] = v268;
            v224[1] = "c";
            v224[2] = v222;
            v266 = InternalUtil.invokeMethodHandle();
            v266 = InternalUtil.spreadOf();
            v230 = NewGlobalRef(v266);
            v266 = sub_46EF4360ED20(a1, 56751, v230);
        }
        v177 = new Object[2];
        v181 = Integer.valueOf();
        v177[0] = v181;
        v185 = Long.valueOf();
        v177[1] = v185;
        v190 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(56752, v266))) == 0) {
            v268 = Object.lookup();
            v233 = new Class[5];
            v233[0] = MethodHandles.Lookup.class;
            v233[1] = String.class;
            v233[2] = MethodType.class;
            v233[3] = String.class;
            v233[4] = Object[].class;
            v241 = MethodType.methodType();
            v273 = v268.findStatic();
            v246 = new Class[5];
            v246[0] = String.class;
            v246[1] = String.class;
            v246[2] = String.class;
            v246[3] = String.class;
            v247 = env;
            NativeSupport.raw(a1, v246, 4, String.class);
            v249 = MethodType.methodType();
            v251 = new Object[4];
            v251[0] = v268;
            v251[1] = "makeConcatWithConstants";
            v251[2] = v249;
            v251[3] = "\u0001\u0001\u0001\u0001\u0001";
            v266 = InternalUtil.invokeMethodHandle();
            v266 = InternalUtil.spreadOf();
            v255 = NewGlobalRef(v266);
            v266 = sub_46EF4360ED20(a1, 56752, v255);
        }
        v193 = new Object[5];
        v193[0] = v174;
        v193[1] = arg0;
        v193[2] = v175;
        v193[3] = v31;
        v193[4] = v190;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3688dcb0  (()Ljava/lang/String;)
    // lift confidence: low
    public static String t() {
            long v6;
            long v8;
            long v13;
            long v14;
            long v18;
            int v26;
            long v28;
            long v29;
            long v33;
            long v34;
            long v36;
            long v38;
            long v45;
            long v50;
            long v56;
            long v59;
            long v61;
            long v67;
            long v69;
            long v70;
            long v73;
            long v75;
            long v76;
            long v82;
            long v83;
            long v87;
            long v89;
            long v90;
            long v92;
            long v93;
            long v97;
            long v101;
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
            long v137;
            long v138;
            long v144;
            long v145;
            long v149;
            long v151;
            long v152;
            long v154;
            long v155;
            long v159;
            long v163;
            long v167;
            long v170;
            long v174;
            long v178;
            long v182;
            long v187;
            long v190;
            long v193;
            long v197;
            long v199;
            long v204;
            long v205;
            long v210;
            long v212;
            long v215;
            long v216;
            long v219;
            long v224;
            long v225;
            long v229;
            long v232;
            long v234;
            long v241;
            long v246;
            long v255;
            long v257;
            long v263;
            long v265;
            long v266;
            long v269;
            long v272;
            long v273;
            long v275;
            long v276;
            long v278;
            long v280;
            long v287;
            long v292;
            long v302;
            long v304;
            long v310;
            long v314;
            long v315;
            long v321;
            long v322;
            long v326;
            long v328;
            long v329;
            byte v330;
            long v332;
            long v333;
            long v339;
            long v343;
            long v346;
            long v350;
            long v351;
            long v355;
            long v357;
            long v359;
            long v365;
            long v367;
            long v373;
            long v377;
            long v380;
            long v384;
            long v385;
            long v389;
            long v391;
            long v393;
            long v399;
            long v403;
            long v410;
            long v412;
            long v416;
            long v420;
            long v421;
            long v425;
            long v427;
            long v429;
            long v435;
            long v439;
            long v444;
            long v445;
            long v449;
            long v451;
            long v453;
            long v460;
            long v465;
            long v474;
            long v476;
            long v482;
            long v486;
            long v490;
            long v493;
            long v496;
            long v500;
            long v502;
            long v507;
            long v508;
            long v513;
            long v515;
            long v518;
            long v519;
            long v523;
            long v525;
            long v532;
            long v537;
            long v546;
            long v548;
            long v554;
            long v556;
            long v558;
            long v560;
            long v566;
            long v570;
            long v572;
            long v578;
            long v583;
            long v585;
            long v591;
            long v596;
            long v598;
            long v602;
            long v603;
            long v604;
            long v606;
            long v610;
            long v611;
            long v612;
            long v613;
            long v615;
            long v616;

        v6 = c0.a ^ 0x45ABE3D5C890;
        if (((int)(NativeSupport.raw(56768, v610))) == 0) {
            v36 = Object.lookup();
            return null;
            v38 = new Class[3];
            v38[0] = MethodHandles.Lookup.class;
            v38[1] = String.class;
            v38[2] = MethodType.class;
            v45 = MethodType.methodType();
            v615 = v36.findStatic();
            return null;
            v50 = new Class[2];
            v56 = GetStaticObjectField(Long.class);
            v50[0] = v56;
            v50[1] = Long.TYPE;
            v59 = MethodType.methodType();
            v61 = new Object[3];
            v61[0] = v36;
            v61[1] = "k";
            v61[2] = v59;
            v610 = InternalUtil.invokeMethodHandle();
            v610 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v610);
            v610 = sub_46EF4360ED20(a1, 56768, v67);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v612 = 0;
        v612 = new Object[(int)v612];
        if (v612 == 0) {
            return null;
        }
        v612 = c0.y(v612);
        v612 = -1;
        if (String.class == 0) {
            // goto LABEL_62;
        }
        if (self.hashCode == 0) {
            // goto LABEL_62;
        }
        if (v612 == 0) {
            v69 = env;
            if (NullPointerException.class == 0) {
                v70 = NativeSupport.raw(a1);
                // label LABEL_63:
                v73 = env;
                if (UnsupportedOperationException.class == 0) {
                    // goto LABEL_485;
                }
                if ((NativeSupport.raw(a1, v70, UnsupportedOperationException.class)) == 0) {
                    // goto LABEL_486;
                }
                if (((int)(NativeSupport.raw(56769, v610))) != 0) {
                    // label LABEL_66:
                    v75 = env;
                    v76 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v76[0] = v70;
                    v82 = Long.valueOf();
                    v76[1] = v82;
                    v83 = Long.valueOf();
                    v76[2] = v83;
                    v87 = InternalUtil.invokeSpread();
                    if (v87 != 0) {
                        Throw();
                    } else {
                        v556 = env;
                        if (NullPointerException.class == 0) {
                            v90 = NativeSupport.raw(a1);
                            // goto LABEL_123;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_82;
                    // goto LABEL_122;
                }
                // label LABEL_82:
                v90 = NativeSupport.exceptionOccurred();
                // label LABEL_123:
                v73 = env;
                if (UnsupportedOperationException.class == 0) {
                    // goto LABEL_485;
                }
                if ((NativeSupport.raw(a1, v90, UnsupportedOperationException.class)) == 0) {
                    // goto LABEL_486;
                }
                // label LABEL_125:
                // goto LABEL_126;
                v75 = env;
                if (Class.class == 0) {
                    // goto LABEL_122;
                }
                v107 = NativeSupport.raw(a1, 3, Class.class, 0);
                v75 = env;
                // label LABEL_122:
                v90 = NativeSupport.raw(a1);
                // goto LABEL_123;
                NativeSupport.raw(a1, v107, 2, v110);
                if (methodType == 0) {
                    // goto LABEL_82;
                }
                v114 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_82;
                }
                // goto LABEL_82;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_82;
                }
                v116 = env;
                if (self.findStatic == 0) {
                    v90 = NativeSupport.raw(a1);
                    // goto LABEL_123;
                }
                v596 = NativeSupport.raw(a1, aBxes);
                v89.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_82;
                }
                if (UnsupportedOperationException.class == 0) {
                    // goto LABEL_523;
                }
                v121 = env;
                v122 = NativeSupport.raw(a1, 3, Class.class, 0, v596, v114, MethodHandles.Lookup.class, v610);
                v121 = env;
                NativeSupport.raw(a1, v122, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_121;
                }
                v127 = env;
                if (Long.TYPE == 0) {
                    v133 = NativeSupport.raw(a1);
                    // goto LABEL_542;
                }
                v129 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v122[1] = v129;
                v122[2] = Long.TYPE;
                // label LABEL_121:
                // label LABEL_542:
                if ((v133 instanceof UnsupportedOperationException) == 0) {
                    // goto LABEL_576;
                }
                // label LABEL_126:
                if (((int)(NativeSupport.raw(56771, v610))) != 0) {
                    // goto LABEL_127;
                }
                // label LABEL_143:
                v152 = NativeSupport.exceptionOccurred();
                // label LABEL_205:
                v73 = env;
                if (UnsupportedOperationException.class == 0) {
                    // goto LABEL_485;
                }
                if ((NativeSupport.raw(a1, v152, UnsupportedOperationException.class)) == 0) {
                    // goto LABEL_486;
                }
                // goto LABEL_207;
                v137 = env;
                if (Class.class == 0) {
                    // goto LABEL_204;
                }
                v190 = NativeSupport.raw(a1, 3, Class.class, 0);
                v137 = env;
                // label LABEL_204:
                v152 = NativeSupport.raw(a1);
                // goto LABEL_205;
                NativeSupport.raw(a1, v190, 2, v193);
                if (methodType == 0) {
                    // goto LABEL_143;
                }
                v197 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_143;
                }
                // goto LABEL_143;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_143;
                }
                v199 = env;
                if (self.findStatic == 0) {
                    v152 = NativeSupport.raw(a1);
                    // goto LABEL_205;
                }
                v598 = NativeSupport.raw(a1, aBxes);
                v151.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_143;
                }
                v204 = env;
                v205 = NativeSupport.raw(a1, 3, Class.class, 0, v598, v197, MethodHandles.Lookup.class);
                v204 = env;
                NativeSupport.raw(a1, v205, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_203;
                }
                v210 = env;
                if (Long.TYPE == 0) {
                    v216 = NativeSupport.raw(a1);
                    // goto LABEL_554;
                }
                v212 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v205[1] = v212;
                v205[2] = Long.TYPE;
                // label LABEL_203:
                // label LABEL_554:
                if ((v216 instanceof UnsupportedOperationException) == 0) {
                    // goto LABEL_576;
                }
                // label LABEL_208:
                if (((int)(NativeSupport.raw(56773, v610))) == 0) {
                    v232 = Object.lookup();
                    return null;
                    v234 = new Class[3];
                    v234[0] = MethodHandles.Lookup.class;
                    v234[1] = String.class;
                    v234[2] = MethodType.class;
                    v241 = MethodType.methodType();
                    return null;
                    v232.findStatic();
                    return null;
                    v246 = new Class[3];
                    v246[0] = Object.class;
                    v246[1] = Long.TYPE;
                    v246[2] = Long.TYPE;
                    v255 = MethodType.methodType();
                    v257 = new Object[3];
                    v257[0] = v232;
                    v257[1] = "k";
                    v257[2] = v255;
                    v610 = InternalUtil.invokeMethodHandle();
                    v610 = InternalUtil.spreadOf();
                    v263 = NewGlobalRef(v610);
                    v610 = sub_46EF4360ED20(a1, 56773, v263);
                }
                v219 = new Object[3];
                v219[0] = v216;
                // goto LABEL_211;
                v204 = env;
                v572 = NativeSupport.raw(a1, 3, Object.class, 0, v205);
                v572[0] = v151;
                v572[1] = "k";
                v572[2] = v215;
                v610 = InternalUtil.invokeMethodHandle();
                v610 = InternalUtil.spreadOf();
                v578 = NewGlobalRef(v610);
                v610 = sub_46EF4360ED20(a1, 56771, v578);
                // label LABEL_127:
                v137 = env;
                v138 = NativeSupport.raw(a1, 3, Object.class, 0);
                v138[0] = v216;
                v144 = Long.valueOf();
                v138[1] = v144;
                v145 = Long.valueOf();
                v138[2] = v145;
                v149 = InternalUtil.invokeSpread();
                if (v149 != 0) {
                    Throw();
                } else {
                    v558 = env;
                    if (NullPointerException.class == 0) {
                        v152 = NativeSupport.raw(a1);
                        // goto LABEL_205;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_143;
                // goto LABEL_204;
                // goto LABEL_203;
                v216 = NativeSupport.raw(a1);
                // goto LABEL_554;
                // label LABEL_523:
                NativeSupport.exceptionOccurred();
                // goto LABEL_374;
                v121 = env;
                v560 = NativeSupport.raw(a1, 3, Object.class, 0, v122);
                v560[0] = v89;
                v560[1] = "k";
                v560[2] = v132;
                v610 = InternalUtil.invokeMethodHandle();
                v610 = InternalUtil.spreadOf();
                v566 = NewGlobalRef(v610);
                v610 = sub_46EF4360ED20(a1, 56769, v566);
                // goto LABEL_66;
                // goto LABEL_121;
                v133 = NativeSupport.raw(a1);
                // goto LABEL_542;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_62:
            v70 = NativeSupport.exceptionOccurred();
            // goto LABEL_63;
        }
        v611 = v149.hashCode();
        if (NativeSupport.hasException()) {
            // goto LABEL_62;
        }
        if (v18 == 0) {
            // goto LABEL_85;
        }
        if (((int)v611) != (-1926713137)) {
            if (((int)v611) != (-1721484981)) {
                // goto LABEL_85;
            }
            v612 = 390;
            v613 = c0.a ^ 0x1DD88C9F38DFCA91;
            if (((int)(NativeSupport.raw(56775, v610))) != 0) {
                // goto LABEL_28;
            }
            if (Object.class == 0) {
                // goto LABEL_252;
            }
            if (lookup == 0) {
                // goto LABEL_252;
            }
            v265 = Object.lookup();
            // goto LABEL_252;
            v332 = env;
            v333 = NativeSupport.raw(a1, 3, Class.class, 0);
            v332 = env;
            NativeSupport.raw(a1, v333, 0, MethodHandles.Lookup.class);
            v332 = env;
            NativeSupport.raw(a1, v333, 1, String.class);
            v332 = env;
            NativeSupport.raw(a1, v333, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_252;
            }
            v339 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_252;
            }
            if (c0.class == 0) {
                // goto LABEL_252;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_252;
            }
            v343 = env;
            if (self.findStatic == 0) {
                v266 = NativeSupport.raw(a1);
                // goto LABEL_253;
            }
            v602 = NativeSupport.raw(a1, "a");
            v616 = v265.findStatic();
            // goto LABEL_252;
            v332 = env;
            v346 = NativeSupport.raw(a1, 2, Class.class, 0, v602, v339, MethodHandles.Lookup.class, v610);
            if (Integer.class == 0) {
                // goto LABEL_252;
            }
            v350 = env;
            v351 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v346[0] = v351;
            if (Long.class == 0) {
                // goto LABEL_252;
            }
            v350 = env;
            v355 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v346[1] = v355;
            v357 = MethodType.methodType();
            v332 = env;
            v359 = NativeSupport.raw(a1, 3, Object.class, 0, v346);
            v359[0] = v265;
            v359[1] = "c";
            v359[2] = v357;
            v610 = InternalUtil.invokeMethodHandle();
            v610 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // label LABEL_33:
                v34 = NativeSupport.exceptionOccurred();
                // goto LABEL_295;
            }
            v365 = NewGlobalRef(v610);
            v610 = sub_46EF4360ED20(a1, 56775, v365);
            // label LABEL_28:
            v28 = env;
            if (Object.class != 0) {
                v29 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Integer.class == 0) {
                    // goto LABEL_33;
                }
                if (Integer.class == 0) {
                    // goto LABEL_33;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_33;
                }
                v33 = Integer.valueOf();
                v29[0] = v33;
                if (NativeSupport.hasException()) {
                    // goto LABEL_33;
                }
                if (Long.class == 0) {
                    // goto LABEL_33;
                }
                if (Long.class == 0) {
                    // goto LABEL_33;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_33;
                }
                v486 = Long.valueOf();
                v29[1] = v486;
                if (NativeSupport.hasException()) {
                    // goto LABEL_33;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_33;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_33;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_33;
                }
                v490 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_33;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_33;
                }
                if (String.class == 0) {
                    // goto LABEL_33;
                }
                if (self.equals == 0) {
                    // goto LABEL_33;
                }
                if (v612 != 0) {
                    v611 = v612.equals(v490);
                    v26 = ((int)v611) == 0 ? -1 : 1;
                    // goto LABEL_85;
                    // goto LABEL_33;
                }
                v583 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_33;
                v34 = NativeSupport.raw(a1);
            } else {
                v34 = NativeSupport.raw(a1);
            }
            // label LABEL_295:
            v269 = env;
            if ((NativeSupport.raw(a1, v34, UnsupportedOperationException.class)) == 0) {
                v330 = v34 instanceof UnsupportedOperationException;
                // label LABEL_479:
                if (v330 == 0) {
                    // goto LABEL_486;
                }
                // goto LABEL_480;
            }
            // label LABEL_297:
            if (((int)(NativeSupport.raw(56777, v610))) != 0) {
                // goto LABEL_298;
            }
            // label LABEL_314:
            v329 = NativeSupport.exceptionOccurred();
            // label LABEL_477:
            v73 = env;
            if (UnsupportedOperationException.class == 0) {
                // goto LABEL_485;
            }
            v330 = NativeSupport.raw(a1, v329, UnsupportedOperationException.class);
            // goto LABEL_479;
            v314 = env;
            if (Class.class == 0) {
                // goto LABEL_476;
            }
            v493 = NativeSupport.raw(a1, 3, Class.class, 0);
            v314 = env;
            // label LABEL_476:
            v329 = NativeSupport.raw(a1);
            // goto LABEL_477;
            NativeSupport.raw(a1, v493, 2, v496);
            if (methodType == 0) {
                // goto LABEL_314;
            }
            v500 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_314;
            }
            // goto LABEL_314;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_314;
            }
            v502 = env;
            if (self.findStatic == 0) {
                v329 = NativeSupport.raw(a1);
                // goto LABEL_477;
            }
            v606 = NativeSupport.raw(a1, aBxes);
            v328.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_314;
            }
            v507 = env;
            v508 = NativeSupport.raw(a1, 3, Class.class, 0, v606, v500, MethodHandles.Lookup.class);
            v507 = env;
            NativeSupport.raw(a1, v508, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_475:
                v519 = NativeSupport.exceptionOccurred();
                // goto LABEL_574;
            }
            v513 = env;
            if (Long.TYPE == 0) {
                v519 = NativeSupport.raw(a1);
                // goto LABEL_574;
            }
            v515 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v508[1] = v515;
            v508[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_475;
            }
            v518 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_475;
            }
            v507 = env;
            v585 = NativeSupport.raw(a1, 3, Object.class, 0, v508);
            v585[0] = v328;
            v585[1] = "k";
            v585[2] = v518;
            v610 = InternalUtil.invokeMethodHandle();
            v610 = InternalUtil.spreadOf();
            v591 = NewGlobalRef(v610);
            v610 = sub_46EF4360ED20(a1, 56777, v591);
            // label LABEL_298:
            v314 = env;
            v315 = NativeSupport.raw(a1, 3, Object.class, 0);
            v315[0] = v34;
            v321 = Long.valueOf();
            v315[1] = v321;
            v322 = Long.valueOf();
            v315[2] = v322;
            v326 = InternalUtil.invokeSpread();
            if (v326 != 0) {
                Throw();
            } else {
                v570 = env;
                if (NullPointerException.class == 0) {
                    v329 = NativeSupport.raw(a1);
                    // goto LABEL_477;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_314;
            // goto LABEL_476;
            // goto LABEL_475;
            v519 = NativeSupport.raw(a1);
            // label LABEL_574:
            if ((v519 instanceof UnsupportedOperationException) != 0) {
                // goto LABEL_481;
            }
            // label LABEL_576:
            v187 = env;
            // goto LABEL_487;
            // goto LABEL_523;
            // goto LABEL_373;
            // goto LABEL_252;
            // goto LABEL_442;
            // label LABEL_252:
            v266 = NativeSupport.exceptionOccurred();
            // goto LABEL_253;
            v266 = NativeSupport.raw(a1);
            // label LABEL_253:
            v269 = env;
            if ((NativeSupport.raw(a1, v266, UnsupportedOperationException.class)) == 0) {
                if ((v266 instanceof UnsupportedOperationException) == 0) {
                    // goto LABEL_486;
                }
                // label LABEL_480:
                // label LABEL_481:
                if (((int)(NativeSupport.raw(56778, v610))) == 0) {
                    v523 = Object.lookup();
                    return null;
                    v525 = new Class[3];
                    v525[0] = MethodHandles.Lookup.class;
                    v525[1] = String.class;
                    v525[2] = MethodType.class;
                    v532 = MethodType.methodType();
                    return null;
                    v523.findStatic();
                    return null;
                    v537 = new Class[3];
                    v537[0] = Object.class;
                    v537[1] = Long.TYPE;
                    v537[2] = Long.TYPE;
                    v546 = MethodType.methodType();
                    v548 = new Object[3];
                    v548[0] = v523;
                    v548[1] = "k";
                    v548[2] = v546;
                    v610 = InternalUtil.invokeMethodHandle();
                    v610 = InternalUtil.spreadOf();
                    v554 = NewGlobalRef(v610);
                    v610 = sub_46EF4360ED20(a1, 56778, v554);
                }
                v219 = new Object[3];
                v219[0] = v266;
                // label LABEL_211:
                v224 = Long.valueOf();
                v219[1] = v224;
                v225 = Long.valueOf();
                v219[2] = v225;
                v229 = InternalUtil.invokeSpread();
                if (v229 != 0) {
                    // goto LABEL_184;
                }
                // goto LABEL_517;
            }
            // goto LABEL_297;
            // label LABEL_373:
            NativeSupport.raw(a1);
            // label LABEL_374:
            // goto LABEL_486;
            // label LABEL_442:
            v266 = NativeSupport.raw(a1);
            // goto LABEL_253;
        }
        v612 = 10139;
        v613 = c0.a ^ 0x2BA276DAA9A7EC88;
        if (((int)(NativeSupport.raw(56770, v610))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_260;
            }
            if (lookup == 0) {
                // goto LABEL_260;
            }
            v272 = Object.lookup();
            // goto LABEL_260;
            v154 = env;
            if (Class.class == 0) {
                // goto LABEL_368;
            }
            v367 = NativeSupport.raw(a1, 3, Class.class, 0);
            v154 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_368;
            }
            NativeSupport.raw(a1, v367, 0, MethodHandles.Lookup.class);
            v154 = env;
            if (String.class == 0) {
                // goto LABEL_368;
            }
            NativeSupport.raw(a1, v367, 1, String.class);
            v154 = env;
            if (MethodType.class == 0) {
                // goto LABEL_368;
            }
            NativeSupport.raw(a1, v367, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_260;
            }
            v373 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_260;
            }
            if (c0.class == 0) {
                // goto LABEL_260;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_260;
            }
            v377 = env;
            if (self.findStatic == 0) {
                v273 = NativeSupport.raw(a1);
                // goto LABEL_369;
            }
            v603 = NativeSupport.raw(a1, "a");
            v616 = v272.findStatic();
            // goto LABEL_260;
            v154 = env;
            if (Class.class == 0) {
                // goto LABEL_368;
            }
            v380 = NativeSupport.raw(a1, 2, Class.class, 0, v603, v373, MethodHandles.Lookup.class, v610);
            if (Integer.class == 0) {
                // goto LABEL_260;
            }
            v384 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_561;
            }
            v385 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v380[0] = v385;
            if (Long.class == 0) {
                // goto LABEL_260;
            }
            v384 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_561;
            }
            v389 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v380[1] = v389;
            if (MethodType.class == 0) {
                // goto LABEL_260;
            }
            v391 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_260;
            }
            v154 = env;
            if (Object.class == 0) {
                // label LABEL_368:
                v273 = NativeSupport.raw(a1);
                // goto LABEL_369;
            }
            v393 = NativeSupport.raw(a1, 3, Object.class, 0, v380);
            v393[0] = v272;
            v393[1] = "c";
            v393[2] = v391;
            if (InternalUtil.class == 0) {
                // goto LABEL_260;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_260;
            }
            v610 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_260;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_260;
            }
            v610 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_260;
            }
            v399 = NewGlobalRef(v610);
            v610 = sub_46EF4360ED20(a1, 56770, v399);
        }
        v154 = env;
        if (Object.class == 0) {
            // goto LABEL_368;
        }
        v155 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_260;
        }
        if (Integer.class == 0) {
            // goto LABEL_260;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_260;
        }
        v159 = Integer.valueOf();
        v155[0] = v159;
        if (NativeSupport.hasException()) {
            // goto LABEL_260;
        }
        if (Long.class == 0) {
            // goto LABEL_260;
        }
        if (Long.class == 0) {
            // goto LABEL_260;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_260;
        }
        v163 = Long.valueOf();
        v155[1] = v163;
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
        v167 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_260;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_260;
        }
        if (String.class == 0) {
            // goto LABEL_260;
        }
        if (self.equals == 0) {
            // goto LABEL_260;
        }
        if (v612 == 0) {
            v384 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_260;
            // label LABEL_561:
            v273 = NativeSupport.raw(a1);
            // label LABEL_369:
            v269 = env;
            if (UnsupportedOperationException.class == 0) {
                // goto LABEL_373;
            }
            if ((NativeSupport.raw(a1, v273, UnsupportedOperationException.class)) == 0) {
                if ((v273 instanceof UnsupportedOperationException) == 0) {
                    // goto LABEL_486;
                }
                // label LABEL_207:
                // goto LABEL_208;
            }
            // goto LABEL_125;
        }
        v611 = v273.equals(v167);
        if (NativeSupport.hasException()) {
            // label LABEL_260:
            v273 = NativeSupport.exceptionOccurred();
            // goto LABEL_369;
        }
        if (((int)v611) != 0) {
        }
        // label LABEL_85:
        if (0 != 1) {
            if (0 != 0) {
                v611 = 0;
                v611 = new Object[(int)v611];
                if (v611 == 0) {
                    return null;
                }
                v611 = c0.q(v611);
                // goto LABEL_182;
            }
            v611 = 4447;
            v612 = c0.a ^ 0x3BAD7C2ED4955A4E;
            if (((int)(NativeSupport.raw(56779, v610))) != 0) {
                // label LABEL_88:
                v92 = env;
                v93 = NativeSupport.raw(a1, 2, Object.class, 0);
                v97 = Integer.valueOf();
                v93[0] = v97;
                v101 = Long.valueOf();
                v93[1] = v101;
                v105 = InternalUtil.invokeSpread();
                return null;
                // goto LABEL_264;
                // goto LABEL_401;
            }
            // label LABEL_264:
            v276 = NativeSupport.exceptionOccurred();
            // goto LABEL_402;
            v92 = env;
            v403 = NativeSupport.raw(a1, 3, Class.class, 0);
            v92 = env;
            NativeSupport.raw(a1, v403, 0, MethodHandles.Lookup.class);
            v92 = env;
            NativeSupport.raw(a1, v403, 1, String.class);
            v92 = env;
            NativeSupport.raw(a1, v403, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_264;
            }
            v410 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_264;
            }
            // goto LABEL_264;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_264;
            }
            v412 = env;
            if (self.findStatic != 0) {
                v604 = NativeSupport.raw(a1, "a");
                v275.findStatic();
                // goto LABEL_264;
                v92 = env;
                if (Class.class == 0) {
                    // goto LABEL_401;
                }
                v416 = NativeSupport.raw(a1, 2, Class.class, 0, v604, v410, MethodHandles.Lookup.class);
                if (Integer.class == 0) {
                    // goto LABEL_264;
                }
                v420 = env;
                v421 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v416[0] = v421;
                if (Long.class == 0) {
                    // goto LABEL_264;
                }
                v420 = env;
                v425 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v416[1] = v425;
                if (MethodType.class == 0) {
                    // goto LABEL_264;
                }
                v427 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_264;
                }
                v92 = env;
                v429 = NativeSupport.raw(a1, 3, Object.class, 0, v416);
                v429[0] = v275;
                v429[1] = "c";
                v429[2] = v427;
                v610 = InternalUtil.invokeMethodHandle();
                v610 = InternalUtil.spreadOf();
                v435 = NewGlobalRef(v610);
                v610 = sub_46EF4360ED20(a1, 56779, v435);
                // goto LABEL_88;
                // goto LABEL_264;
                // goto LABEL_401;
                v276 = NativeSupport.raw(a1);
            } else {
                v276 = NativeSupport.raw(a1);
            }
            // label LABEL_402:
            v73 = env;
            if ((NativeSupport.raw(a1, v276, UnsupportedOperationException.class)) != 0) {
                if (((int)(NativeSupport.raw(56780, v610))) == 0) {
                    v451 = Object.lookup();
                    return null;
                    v453 = new Class[3];
                    v453[0] = MethodHandles.Lookup.class;
                    v453[1] = String.class;
                    v453[2] = MethodType.class;
                    v460 = MethodType.methodType();
                    return null;
                    v451.findStatic();
                    return null;
                    v465 = new Class[3];
                    v465[0] = Object.class;
                    v465[1] = Long.TYPE;
                    v465[2] = Long.TYPE;
                    v474 = MethodType.methodType();
                    v476 = new Object[3];
                    v476[0] = v451;
                    v476[1] = "k";
                    v476[2] = v474;
                    v610 = InternalUtil.invokeMethodHandle();
                    v610 = InternalUtil.spreadOf();
                    v482 = NewGlobalRef(v610);
                    v610 = sub_46EF4360ED20(a1, 56780, v482);
                }
                v439 = new Object[3];
                v439[0] = v276;
                v444 = Long.valueOf();
                v439[1] = v444;
                v445 = Long.valueOf();
                v439[2] = v445;
                v449 = InternalUtil.invokeSpread();
                // label LABEL_182:
                if (v449 != 0) {
                    // label LABEL_184:
                    v187 = env;
                    // label LABEL_487:
                    NativeSupport.raw(a1);
                    return null;
                }
                // label LABEL_517:
                return null;
            }
            // label LABEL_486:
            v187 = env;
            // goto LABEL_487;
            // label LABEL_485:
            NativeSupport.raw(a1);
            // goto LABEL_486;
            // label LABEL_401:
            v276 = NativeSupport.raw(a1);
            // goto LABEL_402;
        }
        v611 = 28844;
        v612 = c0.a ^ 0x5FA0000D5DCA3BBE;
        if (((int)(NativeSupport.raw(56781, v610))) == 0) {
            v278 = Object.lookup();
            return null;
            v280 = new Class[3];
            v280[0] = MethodHandles.Lookup.class;
            v280[1] = String.class;
            v280[2] = MethodType.class;
            v287 = MethodType.methodType();
            return null;
            v278.findStatic();
            return null;
            v292 = new Class[2];
            v292[0] = Integer.TYPE;
            v292[1] = Long.TYPE;
            v302 = MethodType.methodType();
            v304 = new Object[3];
            v304[0] = v278;
            v304[1] = "c";
            v304[2] = v302;
            v610 = InternalUtil.invokeMethodHandle();
            v610 = InternalUtil.spreadOf();
            v310 = NewGlobalRef(v610);
            v610 = sub_46EF4360ED20(a1, 56781, v310);
        }
        v170 = new Object[2];
        v174 = Integer.valueOf();
        v170[0] = v174;
        v178 = Long.valueOf();
        v170[1] = v178;
        v182 = InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef36881150  (()V)
    // lift confidence: high
    public static void J() {
        CNE.y(c0.t());
    }

    // native EA: 0x46ef36881260  ((Z)V)
    // lift confidence: high
    public static void f(boolean arg0) {
        CNE.A(arg0);
    }

    // native EA: 0x46ef36881300  ((Lnet/minecraft/resources/Identifier;Lcom/mojang/blaze3d/shaders/ShaderType;Ljava/lang/String;Ljava/util/Map;)V)
    // lift confidence: low
    public static void c(Identifier arg0, ShaderType arg1, String arg2, Map arg3) {
            long v13;
            long v17;
            long v19;
            long v24;
            long v25;
            long v29;
            long v32;
            long v35;
            long v37;
            long v38;
            long v45;
            long v47;
            long v51;
            long v54;
            long v57;
            long v62;
            long v66;
            long v72;
            long v75;
            long v77;
            long v83;
            long v85;
            long v87;
            long v89;
            int v90;
            long v92;
            long v93;
            long v98;
            long v103;
            long v107;
            long v115;
            long v118;
            long v122;
            long v124;
            long v130;
            long v131;
            long v136;
            long v139;
            long v142;
            long v144;
            long v148;
            long v149;
            long v156;
            long v158;
            long v162;
            long v164;
            long v166;
            long v168;
            long v169;
            long v174;
            long v179;
            long v183;
            long v186;
            long v193;
            long v195;
            long v201;
            long v202;
            long v207;
            long v210;
            long v213;
            long v215;
            long v218;
            long v223;
            long v224;
            long v228;
            long v229;
            long v231;
            long v233;
            long v240;
            long v245;
            long v254;
            long v256;
            long v262;
            long v264;
            long v266;
            long v267;
            long v269;
            long v272;
            long v273;
            long v280;
            long v282;
            long v286;
            long v288;
            long v290;
            long v291;
            long v295;
            long v297;
            byte v298;
            long v306;
            long v307;
            long v319;
            byte v322;
            long v324;
            long v325;
            long v329;
            long v330;
            long v337;
            long v339;
            long v343;
            long v345;
            long v347;
            byte v348;
            long v354;
            long v355;
            long v365;
            long v366;
            long v369;
            long v371;
            long v372;
            long v378;
            long v380;
            long v384;
            long v388;
            long v389;
            long v393;
            long v395;
            long v398;
            long v404;
            long v406;
            long v412;
            long v414;
            long v418;
            long v422;
            long v423;
            long v427;
            long v429;
            long v432;
            long v438;
            long v442;
            long v445;
            long v449;
            long v451;
            long v457;
            long v458;
            long v463;
            long v466;
            long v469;
            long v471;
            long v474;
            long v479;
            long v480;
            long v484;
            long v486;
            long v488;
            long v495;
            long v500;
            long v509;
            long v511;
            long v517;
            long v519;
            long v522;
            long v526;
            long v528;
            long v534;
            long v535;
            long v540;
            long v543;
            long v546;
            long v548;
            long v551;
            long v558;
            long v560;
            long v564;
            long v566;
            long v569;
            long v572;
            long v576;
            long v578;
            long v584;
            long v585;
            long v590;
            long v593;
            long v596;
            long v598;
            long v600;
            long v602;
            long v605;
            long v610;
            long v611;
            long v615;
            long v619;
            long v621;
            long v628;
            long v633;
            long v642;
            long v644;
            long v650;
            long v652;
            long v655;
            long v658;
            long v664;
            long v668;
            long v670;
            long v673;
            long v679;
            long v686;
            long v692;
            long v697;
            long v703;
            long v708;
            long v714;
            long v718;
            long v720;
            long v723;
            long v724;
            long v725;
            long v728;
            long v730;
            Object[] v735 = new Object[7];
            long v736;
            long v737;
            long v738;
            long v739;
            long v741;

        v739 = c0.a ^ 0x20B21E770384;
        v13 = c0.a ^ 0x447C764932EB;
        return;
        v17 = c0.y(new Object[(int)0]);
        if (((int)(NativeSupport.raw(56753, v737))) == 0) {
            v738 = Object.lookup();
            return;
            v54 = new Class[3];
            v57 = env;
            NativeSupport.raw(a1, v54, 0, MethodHandles.Lookup.class);
            v54[1] = String.class;
            v54[2] = MethodType.class;
            v62 = MethodType.methodType();
            v738 = v738.findStatic();
            return;
            v66 = new Class[2];
            v72 = GetStaticObjectField(Long.class);
            v66[0] = v72;
            v66[1] = Long.TYPE;
            v75 = MethodType.methodType();
            v77 = new Object[3];
            v77[0] = v738;
            v77[1] = "k";
            v77[2] = v75;
            v737 = InternalUtil.invokeMethodHandle();
            v737 = InternalUtil.spreadOf();
            v83 = NewGlobalRef(v737);
            v737 = sub_46EF4360ED20(a1, 56753, v83);
        }
        v19 = new Object[2];
        v24 = Long.valueOf();
        v19[0] = v24;
        v25 = Long.valueOf();
        v19[1] = v25;
        v29 = InternalUtil.invokeSpread();
        if (String.class == 0) {
            // goto LABEL_23;
        }
        if (self.hashCode == 0) {
            // goto LABEL_23;
        }
        if (v17 == 0) {
            v89 = env;
            if (NullPointerException.class == 0) {
                v32 = NativeSupport.raw(a1);
                // label LABEL_25:
                v35 = env;
                if (UnsupportedOperationException.class == 0) {
                    // goto LABEL_550;
                }
                if ((NativeSupport.raw(a1, v32, UnsupportedOperationException.class)) == 0) {
                    // goto LABEL_551;
                }
                if (((int)(NativeSupport.raw(56754, v737))) != 0) {
                    // label LABEL_28:
                    v37 = env;
                    v38 = NativeSupport.raw(a1, 3, Object.class, 0, v19);
                    v38[0] = v32;
                    v45 = Long.valueOf();
                    v38[1] = v45;
                    v47 = Long.valueOf();
                    v38[2] = v47;
                    v51 = InternalUtil.invokeSpread();
                    if (v51 != 0) {
                        Throw();
                    } else {
                        v652 = env;
                        if (NullPointerException.class == 0) {
                            v87 = NativeSupport.raw(a1);
                            // goto LABEL_125;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_70;
                    // goto LABEL_124;
                }
                // label LABEL_70:
                v87 = NativeSupport.exceptionOccurred();
                // label LABEL_125:
                v35 = env;
                if (UnsupportedOperationException.class == 0) {
                    // goto LABEL_550;
                }
                if ((NativeSupport.raw(a1, v87, UnsupportedOperationException.class)) == 0) {
                    // goto LABEL_551;
                }
                // goto LABEL_127;
                v37 = env;
                if (Class.class == 0) {
                    // goto LABEL_124;
                }
                v115 = NativeSupport.raw(a1, 3, Class.class, 0);
                v37 = env;
                // label LABEL_124:
                v87 = NativeSupport.raw(a1);
                // goto LABEL_125;
                NativeSupport.raw(a1, v115, 2, v118);
                if (methodType == 0) {
                    // goto LABEL_70;
                }
                v122 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_70;
                }
                // goto LABEL_70;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_70;
                }
                v124 = env;
                if (self.findStatic == 0) {
                    v87 = NativeSupport.raw(a1);
                    // goto LABEL_125;
                }
                v718 = NativeSupport.raw(a1, aBxes);
                v85.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_70;
                }
                if (UnsupportedOperationException.class == 0) {
                    // goto LABEL_588;
                }
                v130 = env;
                v131 = NativeSupport.raw(a1, 3, Class.class, 0, v718, v122);
                v130 = env;
                NativeSupport.raw(a1, v131, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_123;
                }
                v136 = env;
                if (Long.TYPE == 0) {
                    v144 = NativeSupport.raw(a1);
                    // goto LABEL_612;
                }
                v139 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v131[1] = v139;
                v131[2] = Long.TYPE;
                // label LABEL_123:
                v144 = NativeSupport.exceptionOccurred();
                // label LABEL_612:
                if ((v144 instanceof UnsupportedOperationException) == 0) {
                    // goto LABEL_649;
                }
                // label LABEL_128:
                if (((int)(NativeSupport.raw(56756, v737))) != 0) {
                    // goto LABEL_129;
                }
                if (Object.class == 0) {
                    // goto LABEL_145;
                }
                if (lookup == 0) {
                    // goto LABEL_145;
                }
                v164 = Object.lookup();
                // goto LABEL_145;
                v148 = env;
                if (Class.class == 0) {
                    // goto LABEL_186;
                }
                v186 = NativeSupport.raw(a1, 3, Class.class, 0);
                v148 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_186;
                }
                NativeSupport.raw(a1, v186, 0, MethodHandles.Lookup.class);
                v148 = env;
                if (String.class == 0) {
                    // goto LABEL_186;
                }
                NativeSupport.raw(a1, v186, 1, String.class);
                v148 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_186;
                }
                NativeSupport.raw(a1, v186, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_145;
                }
                v193 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_145;
                }
                // goto LABEL_145;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_145;
                }
                v195 = env;
                if (self.findStatic == 0) {
                    v166 = NativeSupport.raw(a1);
                    // goto LABEL_187;
                }
                v720 = NativeSupport.raw(a1, aBxes);
                v164.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_145;
                }
                v201 = env;
                v202 = NativeSupport.raw(a1, 3, Class.class, 0, v720, v193);
                v201 = env;
                NativeSupport.raw(a1, v202, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_185:
                    v215 = NativeSupport.exceptionOccurred();
                    // goto LABEL_626;
                }
                v207 = env;
                if (Long.TYPE == 0) {
                    v215 = NativeSupport.raw(a1);
                    // goto LABEL_626;
                }
                v210 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v202[1] = v210;
                v202[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_185;
                }
                v213 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_185;
                }
                v201 = env;
                v673 = NativeSupport.raw(a1, 3, Object.class, 0, v202);
                v673[0] = v164;
                v673[1] = "k";
                v673[2] = v213;
                v737 = InternalUtil.invokeMethodHandle();
                v737 = InternalUtil.spreadOf();
                v679 = NewGlobalRef(v737);
                v737 = sub_46EF4360ED20(a1, 56756, v679);
                // label LABEL_129:
                v148 = env;
                v149 = NativeSupport.raw(a1, 3, Object.class, 0);
                v149[0] = v144;
                if (Long.class == 0) {
                    // goto LABEL_145;
                }
                if (Long.class == 0) {
                    // goto LABEL_145;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_145;
                }
                v156 = Long.valueOf();
                v149[1] = v156;
                if (NativeSupport.hasException()) {
                    // goto LABEL_145;
                }
                v158 = Long.valueOf();
                v149[2] = v158;
                if (NativeSupport.hasException()) {
                    // goto LABEL_145;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_145;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_145;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_145;
                }
                v162 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_145;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_145;
                }
                if (v162 != 0) {
                    Throw();
                    // label LABEL_145:
                    v166 = NativeSupport.exceptionOccurred();
                    // goto LABEL_187;
                }
                v655 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_145;
                v166 = NativeSupport.raw(a1);
                // label LABEL_187:
                v35 = env;
                if ((NativeSupport.raw(a1, v166, UnsupportedOperationException.class)) != 0) {
                    // label LABEL_189:
                    // label LABEL_190:
                    if (((int)(NativeSupport.raw(56757, v737))) == 0) {
                        v231 = Object.lookup();
                        return;
                        v233 = new Class[3];
                        v233[0] = MethodHandles.Lookup.class;
                        v233[1] = String.class;
                        v233[2] = MethodType.class;
                        v240 = MethodType.methodType();
                        return;
                        v231.findStatic();
                        return;
                        v245 = new Class[3];
                        v245[0] = Object.class;
                        v245[1] = Long.TYPE;
                        v245[2] = Long.TYPE;
                        v254 = MethodType.methodType();
                        v256 = new Object[3];
                        v256[0] = v231;
                        v256[1] = "k";
                        v256[2] = v254;
                        v737 = InternalUtil.invokeMethodHandle();
                        v737 = InternalUtil.spreadOf();
                        v262 = NewGlobalRef(v737);
                        v737 = sub_46EF4360ED20(a1, 56757, v262);
                    }
                    v218 = new Object[3];
                    v218[0] = v166;
                    v223 = Long.valueOf();
                    v218[1] = v223;
                    v224 = Long.valueOf();
                    v218[2] = v224;
                    v228 = InternalUtil.invokeSpread();
                    if (v228 != 0) {
                        // label LABEL_201:
                        v229 = env;
                        // label LABEL_552:
                        NativeSupport.raw();
                        return;
                    }
                    // goto LABEL_590;
                    return;
                }
                // label LABEL_551:
                v229 = env;
                // goto LABEL_552;
                // label LABEL_550:
                NativeSupport.raw(a1);
                // goto LABEL_551;
                // label LABEL_186:
                v166 = NativeSupport.raw(a1);
                // goto LABEL_187;
                // goto LABEL_185;
                v215 = NativeSupport.raw(a1);
                // label LABEL_626:
                if ((v215 instanceof UnsupportedOperationException) != 0) {
                    // goto LABEL_190;
                }
                // label LABEL_649:
                v229 = env;
                // goto LABEL_552;
                // label LABEL_588:
                NativeSupport.exceptionOccurred();
                v229 = env;
                // goto LABEL_552;
                v130 = env;
                v658 = NativeSupport.raw(a1, 3, Object.class, 0, v131);
                v658[0] = v85;
                v658[1] = "k";
                v658[2] = v142;
                v737 = InternalUtil.invokeMethodHandle();
                v737 = InternalUtil.spreadOf();
                v664 = NewGlobalRef(v737);
                v737 = sub_46EF4360ED20(a1, 56754, v664);
                // goto LABEL_28;
                // goto LABEL_123;
                v144 = NativeSupport.raw(a1);
                // goto LABEL_612;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_24:
            v32 = NativeSupport.exceptionOccurred();
            // goto LABEL_25;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_23:
            // goto LABEL_24;
        }
        if (v29 == 0) {
            v90 = v215.hashCode();
            // goto LABEL_98;
        }
        if (((int)(v215.hashCode())) == (-1926713137)) {
            if (((int)(NativeSupport.raw(56755, v737))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_254;
                }
                if (lookup == 0) {
                    // goto LABEL_254;
                }
                v288 = Object.lookup();
                // goto LABEL_254;
                v168 = env;
                if (Class.class == 0) {
                    // goto LABEL_397;
                }
                v406 = NativeSupport.raw(a1, 3, Class.class, 0);
                v168 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_397;
                }
                NativeSupport.raw(a1, v406, 0, MethodHandles.Lookup.class);
                v168 = env;
                if (String.class == 0) {
                    // goto LABEL_397;
                }
                NativeSupport.raw(a1, v406, 1, String.class);
                v168 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_397;
                }
                NativeSupport.raw(a1, v406, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_254;
                }
                v412 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_254;
                }
                // goto LABEL_254;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_254;
                }
                v414 = env;
                if (self.findStatic == 0) {
                    v290 = NativeSupport.raw(a1);
                    // goto LABEL_398;
                }
                v724 = NativeSupport.raw(a1, "a");
                v741 = v288.findStatic();
                // goto LABEL_254;
                v168 = env;
                if (Class.class == 0) {
                    // goto LABEL_397;
                }
                v418 = NativeSupport.raw(a1, 2, Class.class, 0, v724, v412);
                if (Integer.class == 0) {
                    // goto LABEL_254;
                }
                v422 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_635;
                }
                v423 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v418[0] = v423;
                if (Long.class == 0) {
                    // goto LABEL_254;
                }
                v422 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_635:
                    v290 = NativeSupport.raw(a1);
                    // label LABEL_398:
                    v269 = env;
                    if ((NativeSupport.raw(a1, v290, UnsupportedOperationException.class)) == 0) {
                        if ((v290 instanceof UnsupportedOperationException) != 0) {
                            // goto LABEL_189;
                        }
                        // goto LABEL_551;
                    }
                    // label LABEL_127:
                    // goto LABEL_128;
                    // goto LABEL_402;
                }
                v427 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v418[1] = v427;
                if (MethodType.class == 0) {
                    // goto LABEL_254;
                }
                v429 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_254;
                }
                v168 = env;
                if (Object.class == 0) {
                    // label LABEL_397:
                    v290 = NativeSupport.raw(a1);
                    // goto LABEL_398;
                }
                v432 = NativeSupport.raw(a1, 3, Object.class, 0, v418);
                v432[0] = v288;
                v432[1] = "c";
                v432[2] = v429;
                if (InternalUtil.class == 0) {
                    // goto LABEL_254;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_254;
                }
                v737 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_254;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_254;
                }
                v737 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_254;
                }
                v438 = NewGlobalRef(v737);
                v737 = sub_46EF4360ED20(a1, 56755, v438);
            }
            v168 = env;
            v169 = NativeSupport.raw(a1, 2, Object.class, 0);
            v174 = Integer.valueOf();
            v169[0] = v174;
            v179 = Long.valueOf();
            v169[1] = v179;
            v183 = InternalUtil.invokeSpread();
            if (v290 != 0) {
                if (((int)(v290.equals(v183))) != 0) {
                }
                // label LABEL_98:
                if (0 == 1) {
                    // label LABEL_285:
                    if (Object.class == 0) {
                        // goto LABEL_289;
                    }
                    // goto LABEL_289;
                    arg2[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // label LABEL_289:
                        // label LABEL_290:
                        v319 = NativeSupport.exceptionOccurred();
                        // goto LABEL_291;
                    }
                    arg1[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_289;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_289;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_289;
                    }
                    v354 = env;
                    if (Long.valueOf == 0) {
                        // label LABEL_583:
                        v319 = NativeSupport.raw(a1);
                        // goto LABEL_291;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_289;
                    }
                    v355 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
                    v13[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_289;
                    }
                    arg0[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_289;
                    }
                    if (kz.class == 0) {
                        // goto LABEL_289;
                    }
                    if (kz.class == 0) {
                        // goto LABEL_289;
                    }
                    v354 = env;
                    NativeSupport.raw(a1, kz.class, kz.C, stack);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_289;
                    }
                    if (v29 != 0) {
                        return;
                    }
                    // label LABEL_334:
                    if (Object.class == 0) {
                        // goto LABEL_533;
                    }
                    // goto LABEL_533;
                    if (c0.class == 0) {
                        // goto LABEL_533;
                    }
                    if (c0.class == 0) {
                        // goto LABEL_533;
                    }
                    v365 = env;
                    v366 = env;
                    // goto LABEL_340;
                    // goto LABEL_530;
                    // goto LABEL_583;
                    v369 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_290;
                    v319 = NativeSupport.raw(a1);
                    // label LABEL_291:
                    v269 = env;
                    if ((NativeSupport.raw(a1, v319, UnsupportedOperationException.class)) == 0) {
                        v322 = v319 instanceof UnsupportedOperationException;
                        // label LABEL_294:
                        if (v322 == 0) {
                            // goto LABEL_551;
                        }
                        // label LABEL_536:
                        // goto LABEL_537;
                    }
                    // goto LABEL_493;
                    // goto LABEL_402;
                }
                if (0 != 0) {
                    // goto LABEL_334;
                }
                if (Object.class == 0) {
                    v291 = NativeSupport.exceptionOccurred();
                    v269 = env;
                    if ((NativeSupport.raw(a1, v291, UnsupportedOperationException.class)) == 0) {
                        if ((v291 instanceof UnsupportedOperationException) == 0) {
                            // goto LABEL_551;
                        }
                        // label LABEL_493:
                        // goto LABEL_494;
                    }
                    // goto LABEL_301;
                    // label LABEL_402:
                    NativeSupport.raw(a1);
                    // goto LABEL_551;
                }
                // goto LABEL_104;
                v736 = 4;
                arg3[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // label LABEL_104:
                    // label LABEL_298:
                    v325 = NativeSupport.exceptionOccurred();
                    // goto LABEL_299;
                }
                arg2[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_104;
                }
                if (Long.class == 0) {
                    // goto LABEL_104;
                }
                if (Long.class == 0) {
                    // goto LABEL_104;
                }
                v306 = env;
                if (Long.valueOf == 0) {
                    // label LABEL_584:
                    v325 = NativeSupport.raw(a1);
                    // goto LABEL_299;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_104;
                }
                v307 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+4);
        // [invalid target] c0.a ^ 0x1C74D0335F9[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_104;
                }
                arg1[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_104;
                }
                if (v291 != 0) {
                    v291[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_104;
                    }
                    if (QV.class == 0) {
                        // goto LABEL_104;
                    }
                    if (QV.class == 0) {
                        // goto LABEL_104;
                    }
                    v306 = env;
                    NativeSupport.raw(a1, QV.class, QV.l, stack);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_104;
                    }
                    if (v29 != 0) {
                        return;
                    }
                    // goto LABEL_285;
                    // goto LABEL_584;
                }
                v324 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_298;
                v325 = NativeSupport.raw(a1);
                // label LABEL_299:
                v269 = env;
                if ((NativeSupport.raw(a1, v325, UnsupportedOperationException.class)) == 0) {
                    v348 = v325 instanceof UnsupportedOperationException;
                    // label LABEL_492:
                    if (v348 == 0) {
                        // goto LABEL_551;
                    }
                    // goto LABEL_493;
                }
                // label LABEL_301:
                if (((int)(NativeSupport.raw(56761, v737))) != 0) {
                    // goto LABEL_302;
                }
                // label LABEL_318:
                v347 = NativeSupport.exceptionOccurred();
                // label LABEL_490:
                v35 = env;
                if (UnsupportedOperationException.class == 0) {
                    // goto LABEL_550;
                }
                v348 = NativeSupport.raw(a1, v347, UnsupportedOperationException.class);
                // goto LABEL_492;
                v329 = env;
                if (Class.class == 0) {
                    // goto LABEL_489;
                }
                v519 = NativeSupport.raw(a1, 3, Class.class, 0);
                v329 = env;
                // label LABEL_489:
                v347 = NativeSupport.raw(a1);
                // goto LABEL_490;
                NativeSupport.raw(a1, v519, 2, v522);
                if (methodType == 0) {
                    // goto LABEL_318;
                }
                v526 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_318;
                }
                // goto LABEL_318;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_318;
                }
                v528 = env;
                if (self.findStatic == 0) {
                    v347 = NativeSupport.raw(a1);
                    // goto LABEL_490;
                }
                v728 = NativeSupport.raw(a1, aBxes);
                v345.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_318;
                }
                if (UnsupportedOperationException.class == 0) {
                    // goto LABEL_588;
                }
                v534 = env;
                v535 = NativeSupport.raw(a1, 3, Class.class, 0, v728, v526);
                v534 = env;
                NativeSupport.raw(a1, v535, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_488:
                    v548 = NativeSupport.exceptionOccurred();
                    // goto LABEL_668;
                }
                v540 = env;
                if (Long.TYPE == 0) {
                    v548 = NativeSupport.raw(a1);
                    // goto LABEL_668;
                }
                v543 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v535[1] = v543;
                v535[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_488;
                }
                v546 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_488;
                }
                v534 = env;
                v708 = NativeSupport.raw(a1, 3, Object.class, 0, v535);
                v708[0] = v345;
                v708[1] = "k";
                v708[2] = v546;
                v737 = InternalUtil.invokeMethodHandle();
                v737 = InternalUtil.spreadOf();
                v714 = NewGlobalRef(v737);
                v737 = sub_46EF4360ED20(a1, 56761, v714);
                // label LABEL_302:
                v329 = env;
                v330 = NativeSupport.raw(a1, 3, Object.class, 0);
                v330[0] = v325;
                v337 = Long.valueOf();
                v330[1] = v337;
                v339 = Long.valueOf();
                v330[2] = v339;
                v343 = InternalUtil.invokeSpread();
                if (v343 != 0) {
                    Throw();
                } else {
                    v670 = env;
                    if (NullPointerException.class == 0) {
                        v347 = NativeSupport.raw(a1);
                        // goto LABEL_490;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_318;
                // goto LABEL_489;
                // goto LABEL_488;
                v548 = NativeSupport.raw(a1);
                // label LABEL_668:
                if ((v548 instanceof UnsupportedOperationException) != 0) {
                    // label LABEL_494:
                    if (((int)(NativeSupport.raw(56762, v737))) != 0) {
                        // goto LABEL_495;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_533;
                    }
                    if (lookup == 0) {
                        // goto LABEL_533;
                    }
                    v566 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        v291 = NativeSupport.exceptionOccurred();
                        v35 = env;
                        if (UnsupportedOperationException.class == 0) {
                            // goto LABEL_550;
                        }
                        v322 = NativeSupport.raw(a1, v291, UnsupportedOperationException.class);
                        // goto LABEL_294;
                    }
                    // goto LABEL_533;
                    v365 = env;
                    if (Class.class == 0) {
                        // goto LABEL_530;
                    }
                    v569 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v365 = env;
                    // label LABEL_530:
                    v600 = NativeSupport.raw(a1);
                    // label LABEL_534:
                    v35 = env;
                    if (UnsupportedOperationException.class == 0) {
                        // goto LABEL_550;
                    }
                    if ((NativeSupport.raw(a1, v600, UnsupportedOperationException.class)) == 0) {
                        // goto LABEL_551;
                    }
                    // goto LABEL_536;
                    NativeSupport.raw(a1, v569, 2, v572);
                    if (methodType == 0) {
                        // goto LABEL_533;
                    }
                    v576 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_533;
                    }
                    // goto LABEL_533;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_533;
                    }
                    v578 = env;
                    if (self.findStatic == 0) {
                        v600 = NativeSupport.raw(a1);
                        // goto LABEL_534;
                    }
                    v730 = NativeSupport.raw(a1, aBxes);
                    v566.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_533;
                    }
                    if (UnsupportedOperationException.class == 0) {
                        // goto LABEL_588;
                    }
                    v584 = env;
                    v585 = NativeSupport.raw(a1, 3, Class.class, 0, v730, v576);
                    v584 = env;
                    NativeSupport.raw(a1, v585, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_529;
                    }
                    v590 = env;
                    if (Long.TYPE == 0) {
                        v598 = NativeSupport.raw(a1);
                        // goto LABEL_647;
                    }
                    v593 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v585[1] = v593;
                    v585[2] = Long.TYPE;
                    // label LABEL_529:
                    v598 = NativeSupport.exceptionOccurred();
                    // label LABEL_647:
                    if ((v598 instanceof UnsupportedOperationException) == 0) {
                        // goto LABEL_649;
                    }
                    // label LABEL_537:
                    if (((int)(NativeSupport.raw(56763, v737))) == 0) {
                        v619 = Object.lookup();
                        return;
                        v621 = new Class[3];
                        v621[0] = MethodHandles.Lookup.class;
                        v621[1] = String.class;
                        v621[2] = MethodType.class;
                        v628 = MethodType.methodType();
                        return;
                        v619.findStatic();
                        return;
                        v633 = new Class[3];
                        v633[0] = Object.class;
                        v633[1] = Long.TYPE;
                        v633[2] = Long.TYPE;
                        v642 = MethodType.methodType();
                        v644 = new Object[3];
                        v644[0] = v619;
                        v644[1] = "k";
                        v644[2] = v642;
                        v737 = InternalUtil.invokeMethodHandle();
                        v737 = InternalUtil.spreadOf();
                        v650 = NewGlobalRef(v737);
                        v737 = sub_46EF4360ED20(a1, 56763, v650);
                    }
                    v605 = new Object[3];
                    v605[0] = v598;
                    v610 = Long.valueOf();
                    v605[1] = v610;
                    v611 = Long.valueOf();
                    v605[2] = v611;
                    v615 = InternalUtil.invokeSpread();
                    if (v615 != 0) {
                        // goto LABEL_201;
                    }
                    // label LABEL_590:
                    return;
                    v584 = env;
                    v686 = NativeSupport.raw(a1, 3, Object.class, 0, v585);
                    v686[0] = v566;
                    v686[1] = "k";
                    v686[2] = v596;
                    v737 = InternalUtil.invokeMethodHandle();
                    v737 = InternalUtil.spreadOf();
                    v692 = NewGlobalRef(v737);
                    v737 = sub_46EF4360ED20(a1, 56762, v692);
                    // label LABEL_495:
                    v365 = env;
                    v551 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v551[0] = v615;
                    v558 = Long.valueOf();
                    v551[1] = v558;
                    v560 = Long.valueOf();
                    v551[2] = v560;
                    v564 = InternalUtil.invokeSpread();
                    v366 = env;
                    // label LABEL_340:
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v564 != 0) {
                            Throw();
                        } else {
                            v602 = env;
                            if (NullPointerException.class == 0) {
                                v600 = NativeSupport.raw(a1);
                                // goto LABEL_534;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                    }
                    // label LABEL_533:
                    v600 = NativeSupport.exceptionOccurred();
                    // goto LABEL_534;
                    // goto LABEL_530;
                    // goto LABEL_529;
                    v598 = NativeSupport.raw(a1);
                    // goto LABEL_647;
                }
                // label LABEL_670:
                Throw(v548);
                return;
                // goto LABEL_402;
                // goto LABEL_254;
            }
            v422 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_255;
            // goto LABEL_635;
            // label LABEL_254:
            // label LABEL_255:
            v290 = NativeSupport.exceptionOccurred();
            // goto LABEL_398;
            // goto LABEL_397;
        }
        if (((int)v564) != (-1721484981)) {
            // goto LABEL_98;
        }
        if (((int)(NativeSupport.raw(56758, v737))) != 0) {
            // goto LABEL_77;
        }
        // label LABEL_233:
        // label LABEL_234:
        v266 = NativeSupport.exceptionOccurred();
        // goto LABEL_235;
        v371 = env;
        if (Class.class == 0) {
            // goto LABEL_405;
        }
        v372 = NativeSupport.raw(a1, 3, Class.class, 0);
        v371 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_405;
        }
        NativeSupport.raw(a1, v372, 0, MethodHandles.Lookup.class);
        v371 = env;
        if (String.class == 0) {
            // goto LABEL_405;
        }
        NativeSupport.raw(a1, v372, 1, String.class);
        v371 = env;
        if (MethodType.class == 0) {
            // goto LABEL_405;
        }
        NativeSupport.raw(a1, v372, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_233;
        }
        v378 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_233;
        }
        // goto LABEL_233;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_233;
        }
        v380 = env;
        if (self.findStatic == 0) {
            v266 = NativeSupport.raw(a1);
            // goto LABEL_235;
        }
        v723 = NativeSupport.raw(a1, "a");
        v741 = v264.findStatic();
        // goto LABEL_233;
        v371 = env;
        if (Class.class == 0) {
            // label LABEL_405:
            v266 = NativeSupport.raw(a1);
            // goto LABEL_235;
        }
        v384 = NativeSupport.raw(a1, 2, Class.class, 0, v723, v378);
        if (Integer.class == 0) {
            // goto LABEL_233;
        }
        v388 = env;
        v389 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v384[0] = v389;
        if (Long.class == 0) {
            // goto LABEL_233;
        }
        v388 = env;
        v393 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v384[1] = v393;
        if (MethodType.class == 0) {
            // goto LABEL_233;
        }
        v395 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_233;
        }
        v371 = env;
        v398 = NativeSupport.raw(a1, 3, Object.class, 0, v384);
        v398[0] = v264;
        v398[1] = "c";
        v398[2] = v395;
        v737 = InternalUtil.invokeMethodHandle();
        v737 = InternalUtil.spreadOf();
        v404 = NewGlobalRef(v737);
        v737 = sub_46EF4360ED20(a1, 56758, v404);
        // label LABEL_77:
        v92 = env;
        if (Object.class == 0) {
            v267 = NativeSupport.raw(a1);
            v269 = env;
            if (UnsupportedOperationException.class == 0) {
                // goto LABEL_402;
            }
            if ((NativeSupport.raw(a1, v267, UnsupportedOperationException.class)) == 0) {
                if ((v267 instanceof UnsupportedOperationException) == 0) {
                    // goto LABEL_551;
                }
                // label LABEL_429:
                // goto LABEL_430;
            }
            // goto LABEL_237;
        }
        v93 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_233;
        }
        if (Integer.class == 0) {
            // goto LABEL_233;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_233;
        }
        v98 = Integer.valueOf();
        v93[0] = v98;
        if (NativeSupport.hasException()) {
            // goto LABEL_233;
        }
        if (Long.class == 0) {
            // goto LABEL_233;
        }
        if (Long.class == 0) {
            // goto LABEL_233;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_233;
        }
        v103 = Long.valueOf();
        v93[1] = v103;
        if (NativeSupport.hasException()) {
            // goto LABEL_233;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_233;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_233;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_233;
        }
        v107 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_233;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_233;
        }
        if (String.class == 0) {
            // goto LABEL_233;
        }
        if (self.equals == 0) {
            // goto LABEL_233;
        }
        if (v267 != 0) {
            v90 = ((int)(v267.equals(v107))) == 0 ? -1 : 1;
            // goto LABEL_98;
            // goto LABEL_233;
        }
        v388 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_234;
        // goto LABEL_632;
        // goto LABEL_233;
        // goto LABEL_405;
        // label LABEL_632:
        v266 = NativeSupport.raw(a1);
        // label LABEL_235:
        v269 = env;
        if (UnsupportedOperationException.class == 0) {
            // goto LABEL_402;
        }
        if ((NativeSupport.raw(a1, v266, UnsupportedOperationException.class)) == 0) {
            v298 = v266 instanceof UnsupportedOperationException;
            // label LABEL_428:
            if (v298 == 0) {
                // goto LABEL_551;
            }
            // goto LABEL_429;
        }
        // label LABEL_237:
        if (((int)(NativeSupport.raw(56759, v737))) != 0) {
            // goto LABEL_238;
        }
        // label LABEL_263:
        v297 = NativeSupport.exceptionOccurred();
        // label LABEL_426:
        v35 = env;
        if (UnsupportedOperationException.class == 0) {
            // goto LABEL_550;
        }
        v298 = NativeSupport.raw(a1, v297, UnsupportedOperationException.class);
        // goto LABEL_428;
        v272 = env;
        if (Class.class == 0) {
            // goto LABEL_425;
        }
        v442 = NativeSupport.raw(a1, 3, Class.class, 0);
        v272 = env;
        // label LABEL_425:
        v297 = NativeSupport.raw(a1);
        // goto LABEL_426;
        NativeSupport.raw(a1, v442, 2, v445);
        if (methodType == 0) {
            // goto LABEL_263;
        }
        v449 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_263;
        }
        // goto LABEL_263;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_263;
        }
        v451 = env;
        if (self.findStatic == 0) {
            v297 = NativeSupport.raw(a1);
            // goto LABEL_426;
        }
        v725 = NativeSupport.raw(a1, aBxes);
        v295.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_263;
        }
        if (UnsupportedOperationException.class == 0) {
            // goto LABEL_588;
        }
        v457 = env;
        if (Class.class == 0) {
            // goto LABEL_657;
        }
        v458 = NativeSupport.raw(a1, 3, Class.class, 0, v725, v449);
        v457 = env;
        if (Object.class == 0) {
            // goto LABEL_657;
        }
        NativeSupport.raw(a1, v458, 0, Object.class);
        v463 = env;
        if (Long.TYPE == 0) {
            v471 = NativeSupport.raw(a1);
            // goto LABEL_658;
        }
        v466 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v458[1] = v466;
        v458[2] = Long.TYPE;
        v469 = Object.methodType();
        v457 = env;
        v697 = NativeSupport.raw(a1, 3, Object.class, 0, v458);
        v697[0] = v295;
        v697[1] = "k";
        v697[2] = v469;
        v737 = InternalUtil.invokeMethodHandle();
        v737 = InternalUtil.spreadOf();
        v703 = NewGlobalRef(v737);
        v737 = sub_46EF4360ED20(a1, 56759, v703);
        // label LABEL_238:
        v272 = env;
        v273 = NativeSupport.raw(a1, 3, Object.class, 0);
        v273[0] = v266;
        v280 = Long.valueOf();
        v273[1] = v280;
        v282 = Long.valueOf();
        v273[2] = v282;
        v286 = InternalUtil.invokeSpread();
        if (v286 != 0) {
            Throw();
        } else {
            v668 = env;
            if (NullPointerException.class == 0) {
                v297 = NativeSupport.raw(a1);
                // goto LABEL_426;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_263;
        // goto LABEL_425;
        // goto LABEL_424;
        // label LABEL_657:
        v471 = NativeSupport.raw(a1);
        // goto LABEL_658;
        // label LABEL_424:
        v471 = NativeSupport.exceptionOccurred();
        // label LABEL_658:
        if ((v471 instanceof UnsupportedOperationException) == 0) {
            // goto LABEL_670;
        }
        // label LABEL_430:
        if (((int)(NativeSupport.raw(56760, v737))) == 0) {
            v486 = Object.lookup();
            return;
            v488 = new Class[3];
            v488[0] = MethodHandles.Lookup.class;
            v488[1] = String.class;
            v488[2] = MethodType.class;
            v495 = MethodType.methodType();
            return;
            v486.findStatic();
            return;
            v500 = new Class[3];
            v500[0] = Object.class;
            v500[1] = Long.TYPE;
            v500[2] = Long.TYPE;
            v509 = MethodType.methodType();
            v511 = new Object[3];
            v511[0] = v486;
            v511[1] = "k";
            v511[2] = v509;
            v737 = InternalUtil.invokeMethodHandle();
            v737 = InternalUtil.spreadOf();
            v517 = NewGlobalRef(v737);
            v737 = sub_46EF4360ED20(a1, 56760, v517);
        }
        v474 = new Object[3];
        v474[0] = v471;
        v479 = Long.valueOf();
        v474[1] = v479;
        v480 = Long.valueOf();
        v474[2] = v480;
        v484 = InternalUtil.invokeSpread();
        if (v484 != 0) {
            Throw();
            return;
        }
        // goto LABEL_590;
    }

    // native EA: 0x46ef36889630  ((Lnet/minecraft/resources/Identifier;Lcom/mojang/blaze3d/shaders/ShaderType;Lnet/minecraft/client/renderer/ShaderDefines;)Lcom/mojang/blaze3d/opengl/GlShaderModule;)
    // lift confidence: low
    public static GlShaderModule p(Identifier arg0, ShaderType arg1, ShaderDefines arg2) {
            long v18;
            long v27;

        v27 = 3;
        if (arg2 == 0) {
            // goto LABEL_20;
        }
        arg2[0] = /*value unresolved*/ null;
        if (arg1 == 0) {
            // goto LABEL_20;
        }
        arg1[0] = /*value unresolved*/ null;
        v18 = Long.valueOf(c0.a ^ 0x76D9DDC3043D);
        // [invalid target] c0.a ^ 0x76D9DDC3043D[0] = /*value unresolved*/ null;
        if (arg0 != 0) {
            arg0[0] = /*value unresolved*/ null;
        } else {
            // label LABEL_20:
        }
            return arg0[0] = /*value unresolved*/ null;
    }

    // native EA: 0x46ef36889a40  ((Lcom/mojang/blaze3d/opengl/GlShaderModule;Lcom/mojang/blaze3d/opengl/GlShaderModule;)La/mg;)
    // lift confidence: low
    public static mg v(GlShaderModule arg0, GlShaderModule arg1) {
            long v17;
            long v24;

        v24 = 2;
        if (arg1 == 0) {
            // goto LABEL_18;
        }
        arg1[0] = /*value unresolved*/ null;
        if (arg0 != 0) {
            arg0[0] = /*value unresolved*/ null;
            v17 = Long.valueOf(c0.a ^ 0x48DF920ECF41);
        // [invalid target] c0.a ^ 0x48DF920ECF41[0] = /*value unresolved*/ null;
        } else {
            // label LABEL_18:
        }
        // [invalid target] return c0.a ^ 0x48DF920ECF41[0] = /*value unresolved*/ null;
    }

    // native EA: 0x46ef36889de0  ((Lcom/mojang/blaze3d/opengl/GlProgram;Lcom/mojang/blaze3d/opengl/GlShaderModule;Lcom/mojang/blaze3d/opengl/GlShaderModule;)V)
    // lift confidence: low
    public static void C(GlProgram arg0, GlShaderModule arg1, GlShaderModule arg2) {
            long v16;

        v16 = Long.valueOf(c0.a ^ 0x517EB492B35);
        // [invalid target] c0.a ^ 0x517EB492B35[0] = /*value unresolved*/ null;
        if (arg2 == 0) {
            // goto LABEL_20;
        }
        arg2[0] = /*value unresolved*/ null;
        if (arg1 == 0) {
            // goto LABEL_20;
        }
        arg1[0] = /*value unresolved*/ null;
        if (arg0 != 0) {
            arg0[0] = /*value unresolved*/ null;
            QV.o(arg0);
        } else {
            // label LABEL_20:
        }
    }

    // native EA: 0x46ef3688a1e0  ((Lcom/mojang/blaze3d/opengl/GlProgram;Ljava/util/List;)Z)
    // lift confidence: low
    public static boolean h(GlProgram arg0, List arg1) {
            long v15;

        v15 = Long.valueOf(c0.a ^ 0x1AC1C553924B);
        // [invalid target] c0.a ^ 0x1AC1C553924B[0] = /*value unresolved*/ null;
        if (arg1 == 0) {
            // goto LABEL_18;
        }
        arg1[0] = /*value unresolved*/ null;
        if (arg0 != 0) {
            arg0[0] = /*value unresolved*/ null;
        } else {
            // label LABEL_18:
        }
            return (QV.X(arg0) != 0);
    }

    // native EA: 0x46ef3688a580  ((Lnet/minecraft/resources/Identifier;)Ljava/lang/IllegalArgumentException;)
    // lift confidence: low
    public static IllegalArgumentException S(Identifier arg0) {
            long v7;
            long v8;
            long v15;

        if (arg0 == 0) {
            // goto LABEL_12;
        }
        return null;
        v7 = arg0.toString();
        v8 = arg0.toString();
        v15 = 0;
        if ((arg0.toString()) != 0) {
            v8[0] = /*value unresolved*/ null;
        } else {
            // label LABEL_12:
        }
    }

    // native EA: 0x46ef3688a7b0  ((Lcom/mojang/blaze3d/opengl/GlProgram;)V)
    // lift confidence: low
    public static void d(GlProgram arg0) {
            long v12;

        v12 = 0;
        if (arg0 != 0) {
            arg0[0] = /*value unresolved*/ null;
            QV.W(arg0);
        }
    }

    // native EA: 0x46ef3688a940  ((Lcom/mojang/blaze3d/vulkan/glsl/IntermediaryShaderModule;)Ljava/lang/String;)
    // lift confidence: low
    public static String v(IntermediaryShaderModule arg0) {
            long v12;

        v12 = 0;
        if (arg0 != 0) {
            arg0[0] = /*value unresolved*/ null;
        }
            return arg0[0] = /*value unresolved*/ null;
    }

    // native EA: 0x46ef3688aae0  ((Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Z)
    // lift confidence: high
    public static boolean w(String arg0, List arg1, List arg2) {
            return (CNE.d(arg0, arg1, arg2) != 0);
    }

    // native EA: 0x46ef3688aba0  ((Ljava/lang/String;J)J)
    // lift confidence: high
    public static long a(String arg0, long arg1) {
            return 0L;
    }

    // native EA: 0x46ef3688ac50  ((Lnet/minecraft/resources/Identifier;Lcom/mojang/blaze3d/shaders/ShaderType;Lnet/minecraft/client/renderer/ShaderDefines;)Lcom/mojang/blaze3d/vulkan/glsl/IntermediaryShaderModule;)
    // lift confidence: low
    public static IntermediaryShaderModule G(Identifier arg0, ShaderType arg1, ShaderDefines arg2) {
            long v17;
            long v28;

        v28 = 3;
        if (arg2 == 0) {
            // goto LABEL_20;
        }
        arg2[0] = /*value unresolved*/ null;
        v17 = Long.valueOf(c0.a ^ 0x2DBA87B79EC9);
        // [invalid target] c0.a ^ 0x2DBA87B79EC9[0] = /*value unresolved*/ null;
        if (arg1 == 0) {
            // goto LABEL_20;
        }
        arg1[0] = /*value unresolved*/ null;
        if (arg0 != 0) {
            arg0[0] = /*value unresolved*/ null;
        } else {
            // label LABEL_20:
        }
            return arg0[0] = /*value unresolved*/ null;
    }

    // native EA: 0x46ef3688b060  (()V)
    // lift confidence: low
    public static void D() {
            long v10;

        v10 = Long.valueOf(c0.a ^ 0x335EC8FF84D3);
        // [invalid target] c0.a ^ 0x335EC8FF84D3[0] = /*value unresolved*/ null;
        QV.y(c0.a ^ 0x335EC8FF84D3);
        kz.m(new Object[(int)0]);
    }

    // native EA: 0x46ef3688b3d0  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: medium
    private static String y(Object[] arg0) {
            long v5;
            long v7;

        v5 = RenderSystem.getDevice();
        if (v5 == 0) {
            // label LABEL_13:
            return null;
        }
        v7 = v5.getDeviceInfo();
        if (v7 != 0) {
            v7.backendName();
            return null;
        }
        // goto LABEL_13;
    }

    // native EA: 0x46ef3688b5c0  (([Ljava/lang/Object;)Ljava/lang/UnsupportedOperationException;)
    // lift confidence: low
    private static UnsupportedOperationException q(Object[] arg0) {
            long v3;

        v3 = new UnsupportedOperationException();
        if (v3 != 0) {
            if (v3 != 0) {
                super.<init>(0);
        }
        }
            return v3 = new UnsupportedOperationException();
    }

    public static void r(int[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static int[] T() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3688b7e0  ((Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;)
    // lift confidence: high
    private static UnsupportedOperationException a(UnsupportedOperationException arg0) {
        return arg0;
    }

    // native EA: 0x46ef3688b7f0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3688bf80  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x690B;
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
        if (c0.class == 0) {
            // goto LABEL_186;
        }
        if (c0.c == 0) {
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
        if (c0.c == 0) {
            // goto LABEL_183;
        }
        v129 = c0.c.get(v9);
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
        if (c0.class == 0) {
            // goto LABEL_23;
        }
        if (c0.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (c0.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, c0.class, c0.d);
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
        if (((int)(NativeSupport.raw(56764, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 56764, v84);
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
        if (((int)(NativeSupport.raw(56765, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 56765, v108);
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
                    v129 = NativeSupport.raw(a1, c0.class, c0.d);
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
                                    if (c0.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= c0.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(56767, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 56767, v112);
                                    }
                                    if (c0.b[0] == 0) {
                                        break;
                                    }
                                    v129 = c0.b[0].getBytes(v106);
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
                                    v129 = c0.a(v129);
                                    if (c0.c == 0) {
                                        break;
                                    }
                                    v129 = c0.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(56766, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x300063002F0061);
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
                v30 = sub_46EF4360ED20(a1, 56766, v58);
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

    // native EA: 0x46ef368948f0  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef368949f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = c0.a(v67);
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

    // native EA: 0x46ef36895530  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (c0.class == 0) {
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
        if (c0.class == 0) {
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
        if (((int)(NativeSupport.raw(56772, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 56772, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(56774, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 56774, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(56776, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 56776, v82);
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
            super.<init>(v89, c0.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef368966e0  ((JJ)I)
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
        if (c0.class == 0) {
            // goto LABEL_138;
        }
        if (c0.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (c0.f == 0) {
            // goto LABEL_135;
        }
        if (v6 >= c0.f.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (c0.f[0] != 0) {
            // goto LABEL_7;
        }
        if (c0.class == 0) {
            // goto LABEL_138;
        }
        if (c0.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (c0.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= c0.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((c0.e[0] != 0) && ((c0.e[0] instanceof String) != 0)) {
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
                    v62 = ((-44) + ((v5 >> 35) & 0x7F)) + ((((-44) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = c0.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (c0.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = c0.e[0].toCharArray();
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
                        if (c0.class == 0) {
                            break;
                        }
                        if (c0.f == 0) {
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
                        if (c0.f == 0) {
                            // goto LABEL_135;
                        }
                        c0.f[(int)v6] = v50;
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

    // native EA: 0x46ef368975a0  (()V)
    // lift confidence: low
    private static void a() {
            long v21;
            long v23;
            long v25;
            long v27;
            long v28;
            long v30;
            long v31;
            long v33;
            long v34;
            long v36;
            long v37;
            long v39;
            long v40;
            long v42;
            long v43;
            long v45;
            long v46;
            long v48;
            long v50;
            long v51;
            long v52;
            long v53;
            long v54;
            long v55;
            long v56;
            long v57;
            long v58;
            Object[] v60 = new Object[10];
            Object[] v62 = new Object[3];
            Object[] v64 = new Object[5];
            Object[] v67 = new Object[4];
            Object[] v68 = new Object[9];
            Object[] v71 = new Object[8];
            Object[] v73 = new Object[8];

        if (((int)(NativeSupport.raw(56782, v58))) != 0) {
            if (c0.e == 0) {
                // goto LABEL_43;
            }
        } else {
            __rdtsc();
            v21 = NativeSupport.newString(&0x7A0016002B0064);
            v58 = v21.intern();
            v23 = NewGlobalRef(v58);
            v58 = sub_46EF4360ED20(env, 56782, v23);
            if (c0.e == 0) {
                // goto LABEL_43;
            }
        }
        c0.e[0] = v58;
        if (((int)(NativeSupport.raw(56783, v57))) != 0) {
        } else {
            __rdtsc();
            v25 = NativeSupport.newString(stack);
            v57 = v25.intern();
            v27 = NewGlobalRef(v57);
            v57 = sub_46EF4360ED20(env, 56783, v27);
        }
        c0.e[1] = v57;
        c0.e[2] = Void.TYPE;
        if (((int)(NativeSupport.raw(56784, v56))) != 0) {
            if (c0.f != 0) {
                // goto LABEL_20;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v28 = NativeSupport.newString(stack);
            v56 = v28.intern();
            v30 = NewGlobalRef(v56);
            v56 = sub_46EF4360ED20(env, 56784, v30);
            if (c0.f != 0) {
                // label LABEL_20:
                c0.f[2] = v56;
                if (((int)(NativeSupport.raw(56785, v55))) != 0) {
                } else {
                    __rdtsc();
                    v31 = NativeSupport.newString(&1114130);
                    v55 = v31.intern();
                    v33 = NewGlobalRef(v55);
                    v55 = sub_46EF4360ED20(env, 56785, v33);
                }
                c0.e[3] = v55;
                if (((int)(NativeSupport.raw(56786, v54))) != 0) {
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
                    v34 = NativeSupport.newString(stack);
                    v54 = v34.intern();
                    v36 = NewGlobalRef(v54);
                    v54 = sub_46EF4360ED20(env, 56786, v36);
                }
                c0.e[4] = v54;
                if (((int)(NativeSupport.raw(56787, v53))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v37 = NativeSupport.newString(stack);
                    v53 = v37.intern();
                    v39 = NewGlobalRef(v53);
                    v53 = sub_46EF4360ED20(env, 56787, v39);
                }
                c0.e[5] = v53;
                if (((int)(NativeSupport.raw(56788, v52))) != 0) {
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
                    v40 = NativeSupport.newString(stack);
                    v52 = v40.intern();
                    v42 = NewGlobalRef(v52);
                    v52 = sub_46EF4360ED20(env, 56788, v42);
                }
                c0.e[6] = v52;
                if (((int)(NativeSupport.raw(56789, v51))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v43 = NativeSupport.newString(stack);
                    v51 = v43.intern();
                    v45 = NewGlobalRef(v51);
                    v51 = sub_46EF4360ED20(env, 56789, v45);
                }
                c0.e[7] = v51;
                if (((int)(NativeSupport.raw(56790, v50))) != 0) {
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
                    v46 = NativeSupport.newString(stack);
                    v50 = v46.intern();
                    v48 = NewGlobalRef(v50);
                    v50 = sub_46EF4360ED20(env, 56790, v48);
                }
                c0.e[8] = v50;
                return;
            }
        }
        // label LABEL_43:
    }

    // native EA: 0x46ef36898570  ((JJ)Ljava/lang/Class;)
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

        v53 = c0.a(arg0);
        v54 = v53;
        if (c0.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= c0.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((c0.e[0] == 0) || (v15 = c0.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((c0.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (c0.class == 0) {
            // goto LABEL_41;
        }
        if (c0.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (c0.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, c0.class, c0.f);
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
        if (c0.class == 0) {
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
        if (c0.class == 0) {
            // goto LABEL_41;
        }
        if (c0.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, c0.class, c0.e);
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

    // native EA: 0x46ef36898d50  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef368991d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (c0.class == 0) {
            // goto LABEL_4;
        }
        if (c0.a == 0) {
            // goto LABEL_4;
        }
        v30 = c0.a(arg0);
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
                if (c0.class == 0) {
                    // goto LABEL_4;
                }
                if (c0.b == 0) {
                    // goto LABEL_4;
                }
                v30 = c0.b(v30);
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

    // native EA: 0x46ef368995b0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (c0.class == 0) {
            // goto LABEL_4;
        }
        if (c0.a == 0) {
            // goto LABEL_4;
        }
        v150 = c0.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (c0.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (c0.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= c0.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (c0.e[0] != 0) {
            v16 = c0.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (c0.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (c0.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < c0.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (c0.f[0] != 0) {
                        v150 = c0.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (c0.f[0] != 0) {
                            v150 = c0.f[0].substring(v151);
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
                            if (c0.class == 0) {
                                // goto LABEL_4;
                            }
                            if (c0.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = c0.b(v150);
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
                            if (c0.f[0] != 0) {
                                v150 = c0.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (c0.f[0] != 0) {
                                    v150 = c0.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (c0.f[0] != 0) {
                                        v150 = c0.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = c0.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (c0.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = c0.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (c0.e == 0) {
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
                                                if (c0.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                c0.e[(int)v151] = v124;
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
                                                        if (c0.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (c0.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = c0.b(v150);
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
                                            if (c0.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = c0.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(56791, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 56791, v94);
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
                                                if (((int)(NativeSupport.raw(56792, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 56792, v148);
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
                                            if (c0.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = c0.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = c0.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (c0.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (c0.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = c0.b(&0x17DC77E7EDF7C);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = c0.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (c0.class == 0) {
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
        v108 = c0.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (c0.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = c0.e[0].getKey();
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

    // native EA: 0x46ef3689b590  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3689bd10  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (c0.class == 0) {
            // goto LABEL_4;
        }
        if (c0.a == 0) {
            // goto LABEL_4;
        }
        v37 = c0.a(arg0);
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
                if (c0.class == 0) {
                    // goto LABEL_4;
                }
                if (c0.b == 0) {
                    // goto LABEL_4;
                }
                v37 = c0.b(v37);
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

    // native EA: 0x46ef3689c170  ((JJ)Ljava/lang/reflect/Method;)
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

        if (c0.class == 0) {
            // goto LABEL_4;
        }
        if (c0.a == 0) {
            // goto LABEL_4;
        }
        v315 = c0.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (c0.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (c0.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= c0.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((c0.e[0] == 0) || (v16 = c0.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = c0.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (c0.e[0] != 0) {
                v315 = c0.e[0].getKey();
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
        if (c0.class == 0) {
            // goto LABEL_4;
        }
        if (c0.b == 0) {
            // goto LABEL_4;
        }
        v315 = c0.b(v315);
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
                if (c0.class == 0) {
                    // goto LABEL_4;
                }
                if (c0.b == 0) {
                    // goto LABEL_4;
                }
                v315 = c0.b(v315);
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
        if (c0.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (c0.a == 0) {
                // goto LABEL_4;
            }
            v315 = c0.a(&AbstractMap.SimpleImmutableEntry.f[0]);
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
            if (((int)(NativeSupport.raw(56793, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 56793, v105);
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
                v315 = c0.b(&0x17DC77E7EDF7C);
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
                            if (c0.class == 0) {
                                // goto LABEL_4;
                            }
                            if (c0.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = c0.b(v315);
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
                        if (c0.e == 0) {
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
                        if (c0.e == 0) {
                            // goto LABEL_289;
                        }
                        c0.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(56794, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 56794, v172);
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
                        if (((int)(NativeSupport.raw(56795, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 56795, v197);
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
                        if (c0.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = c0.e[0].getName();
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
                        if (c0.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = c0.e[0].getName();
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
                                if (((int)(NativeSupport.raw(56796, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 56796, v223);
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
                        if (c0.class == 0) {
                            // goto LABEL_4;
                        }
                        if (c0.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = c0.b(&0x17DC77E7EDF7C);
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
            if (c0.class == 0) {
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

    // native EA: 0x46ef3689f690  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 202)) > 0x24) || (, !(_bittest64(&0x1000080001, (int)(v139 + 54))))) {
            if (((int)v139) != 72) {
                if (c0.class == 0) {
                    // goto LABEL_19;
                }
                if (c0.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (c0.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, c0.class, c0.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (c0.e == 0) {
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
                v139 = NativeSupport.raw(a1, c0.class, c0.e);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (c0.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, c0.class, c0.a, arg4);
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
                                    if (v139 == 107) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 212) {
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
        if (c0.class == 0) {
            // goto LABEL_19;
        }
        if (c0.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, c0.class, c0.c, arg4);
        v20 = env;
        if (c0.e == 0) {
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
        v139 = NativeSupport.raw(a1, c0.class, c0.e);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (c0.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, c0.class, c0.a, arg4);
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
                            case 202:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 238:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 221:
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
        if (((int)(NativeSupport.raw(56800, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 56800, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(56802, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 56802, v111);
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
        if (((int)(NativeSupport.raw(56804, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 56804, v114);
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

    // native EA: 0x46ef368a14b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = c0.a(arg0);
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

    // native EA: 0x46ef368a1b30  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (c0.class == 0) {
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
        if (c0.class == 0) {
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
        if (((int)(NativeSupport.raw(56797, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 56797, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(56798, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 56798, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(56799, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 56799, v79);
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
            super.<init>(v86, c0.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef368a2ce0  (()V)
    // lift confidence: low
    private static void _39e35de5cd8ea6e5b24e93f4642cbdd8() {
            long v14;
            long v25;
            long v31;
            long v36;
            long v37;
            long v41;
            long v46;
            long v50;
            long v54;
            int v55;
            long v59;
            long v61;
            long v64;
            long v69;
            long v76;
            long v83;
            long v86;
            long v88;
            long v94;
            long v95;
            long v97;
            long v98;
            long v100;
            int v102;
            long v104;
            int v105;
            long v115;
            long v122;
            long v124;
            long v125;
            long v127;
            int v132;
            int v135;
            int v136;
            int v140;
            long v141;
            long v152;
            long v153;
            long v155;
            long v164;
            int v166;
            int v170;
            long v171;
            int v172;
            int v180;
            long v181;
            long v183;
            int v185;
            long v186;
            int v191;
            long v199;
            long v205;
            long v207;
            long v214;
            long v219;
            long v229;
            long v231;
            long v237;
            long v239;
            long v243;
            long v247;
            long v251;
            long v256;
            long v258;
            long v265;
            long v270;
            long v280;
            long v282;
            long v288;
            long v290;
            long v294;
            long v298;
            long v302;
            long v311;
            long v312;
            long v313;
            long v314;
            long v315;
            long v316;
            long v321;
            long v327;
            long v328;
            long v329;
            long v330;
            long v331;
            int v355;
            Object[] v356 = new Object[2];
            Object[] v358 = new Object[8];
            Object[] v360 = new Object[6];
            Object[] v361 = new Object[43];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v313 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v313 == 0) {
            // goto LABEL_293;
        }
        v313 = v313.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.qt == 0) {
            // goto LABEL_4;
        }
        v313 = odd.qt(v313);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (c0.class == 0) {
            // goto LABEL_4;
        }
        if (c0.a == 0) {
            // goto LABEL_4;
        }
        c0.a = v313;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = c0.a ^ 0x75B5CD7463E;
        v313 = (int)(((c0.a ^ 0x75B5CD7463E) >> 32) >>> 32);
        v313 = 9;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v313 = new Object[(int)v313];
        if (v313 == 0) {
            // goto LABEL_4;
        }
        if (c0.e == 0) {
            // goto LABEL_4;
        }
        c0.e = v313;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v313 = 9;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v313 = new String[(int)v313];
        if (v313 == 0) {
            // goto LABEL_4;
        }
        if (c0.f == 0) {
            // goto LABEL_4;
        }
        c0.f = v313;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (c0.a == 0) {
            // goto LABEL_4;
        }
        c0.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v313 = 3;
        v313 = new int[3];
        if (v313 == 0) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v25 = new HashMap();
        if (v25 == 0) {
            // goto LABEL_4;
        }
        v315.m256i_i64[0] = v25;
        v315.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v315.m256i_i64[0] == 0) {
            // goto LABEL_293;
        }
        super.<init>(v315.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (c0.class == 0) {
            // goto LABEL_4;
        }
        if (c0.d == 0) {
            // goto LABEL_4;
        }
        c0.d = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v315.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(56801, v312))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v59 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v61 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v64 = env;
            NativeSupport.raw(a1, v61, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v61[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v61[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v69 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v59.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Void.class == 0) {
                // goto LABEL_4;
            }
            if (Void.TYPE == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v76 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v76[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v83 = GetStaticObjectField(Long.class);
            v76[1] = v83;
            v76[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v86 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v88 = new Object[3];
            v88[0] = v59;
            v88[1] = "k";
            v88[2] = v86;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v312 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v312 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v94 = NewGlobalRef(v312);
            v312 = sub_46EF4360ED20(a1, 56801, v94);
        }
        v31 = new Object[3];
        v31[0] = v313;
        v36 = Long.valueOf();
        v31[1] = v36;
        v37 = Long.valueOf();
        v31[2] = v37;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(56803, v331))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v95 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v331 = v95.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v97 = NewGlobalRef(v331);
            v41 = sub_46EF4360ED20(a1, 56803, v97);
        }
        v313 = Cipher.getInstance(v41);
        v314 = (int)(((int)(v313 >>> 32)) >>> 32);
        v314 = 2;
        if (((int)(NativeSupport.raw(56805, v330))) != 0) {
        } else {
            __rdtsc();
            v98 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v330 = v98.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v100 = NewGlobalRef(v330);
            v46 = sub_46EF4360ED20(a1, 56805, v100);
        }
        v315.m256i_i64[0] = v46;
        v315.m256i_i64[0] = SecretKeyFactory.getInstance(v315);
        v315.m256i_i32[2] = 8;
        v50 = new byte[8];
        v315.m256i_i64[1] = v50;
        if (v50 != 0) {
            v315.m256i_i64[2] = v50;
            v315.m256i_i32[6] = 0;
            v316 = (int)(SHIBYTE(c0.a));
            if ((v315.m256i_i32[6] >= v50.length) || (v315.m256i_i32[6] < 0)) {
                // label LABEL_104:
                // goto LABEL_294;
            }
            NativeSupport.setByteArrayRegion(v50, v315.m256i_u32[6], 1, v316);
            while (1) {
                v315.m256i_i64[2] = v315.m256i_i64[1];
                v315.m256i_i32[6] = 1;
                v104 = ((long)(v14 << 8)) >> 56;
                v316 = (int)(((int)(v104 >>> 32)) >>> 32);
                v316 = (byte)v104;
                if (v315.m256i_i64[1] == 0) {
                    break;
                }
                v105 = v315.m256i_i64[1].length;
                if ((v315.m256i_i32[6] >= v105) || (v315.m256i_i32[6] < 0)) {
                    // goto LABEL_104;
                }
                NativeSupport.setByteArrayRegion(v315.m256i_i64[1], v315.m256i_u32[6], 1, v316);
                if (0 >= 0xFF) {
                    v355 = *v315.m256i_i8;
                    *v315.m256i_i8 = v355;
                } else {
                    v102 = 0 + 1;
                }
                v315.m256i_i32[4] = ++v55;
                v315.m256i_i32[6] = 8;
                v54 = 8 + 8;
                if (8 == 56) {
                    v315.m256i_i64[2] = new DESKeySpec();
                    if (v315.m256i_i64[2] != 0) {
                        *(v315.m256i_u64[2]) = *(v315.m256i_u64[1]);
                        v315.m256i_i64[1] = v315.m256i_i64[3];
                        v315.m256i_i64[2] = v315.m256i_i64[3];
                        v315.m256i_i64[3] = v315.m256i_i64[2];
                        if (v315.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v315.m256i_u64[3]);
                        if (v315.m256i_i64[0] == 0) {
                            break;
                        }
                        v315.m256i_i64[0] = v315.m256i_i64[0].generateSecret(v315.m256i_u64[1]);
                        v115 = new IvParameterSpec();
                        v315.m256i_i64[1] = v115;
                        if (v115 != 0) {
                            v315.m256i_i64[2] = v115;
                            v315.m256i_i32[6] = 8;
                            v315.m256i_i64[3] = new byte[8];
                            if (v315.m256i_i64[3] != 0) {
                                if (v315.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v315.m256i_u64[3]);
                                if (v313 == 0) {
                                    break;
                                }
                                v313.init(v314);
                                v313 = 9;
                                v122 = new String[(int)v313];
                                if (v122 != 0) {
                                    v313 = 0;
                                    if (((int)(NativeSupport.raw(56806, v329))) != 0) {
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
                                        v125 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v329 = v125.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v127 = NewGlobalRef(v329);
                                        v124 = sub_46EF4360ED20(a1, 56806, v127);
                                    }
                                    v313 = sub_46EF4360F510(a1, v124);
                                    // label LABEL_134:
                                    v311 = v102;
                                    v140 = (-1) + 1;
                                    v314 = (-1) + 1;
                                    v141 = (int)(((int)(v314 >>> 32)) >>> 32);
                                    v315.m256i_i32[2] = 16;
                                    v141 = (16 + (-1)) + 1;
                                    v315.m256i_i64[0] = v141;
                                    if (v124 == 0) {
                                        break;
                                    }
                                    v313 = v124.substring(v314);
                                    while (1) {
                                        v321 = v313;
                                        v314 = -1;
                                        if (((int)(NativeSupport.raw(56812, v327))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v153 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v327 = v153.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v155 = NewGlobalRef(v327);
                                            v152 = sub_46EF4360ED20(a1, 56812, v155);
                                        }
                                        v315.m256i_i64[0] = v152;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.getBytes == 0) {
                                            break;
                                        }
                                        if (v313 == 0) {
                                            // goto LABEL_293;
                                        }
                                        v314 = v313.getBytes(v315);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v315.m256i_i64[0] = v314;
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v313 == 0) {
                                            // goto LABEL_293;
                                        }
                                        v314 = v313.doFinal(v315);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (c0.class == 0) {
                                            break;
                                        }
                                        if (c0.a == 0) {
                                            break;
                                        }
                                        v314 = c0.a(v314);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.intern == 0) {
                                            break;
                                        }
                                        if (v314 == 0) {
                                            // goto LABEL_293;
                                        }
                                        v314 = v314.intern();
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (v311 >= 0xFF) {
                                            v164 = v314;
                                        } else {
                                            v166 = v311 + 1;
                                        }
                                        v315.m256i_i32[0] = 0;
                                        v315.m256i_i64[0] = v314;
                                        if (((int)v164) != 0) {
                                            if (v122 == 0) {
                                                // goto LABEL_293;
                                            }
                                            v122[0] = /*value unresolved*/ null;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v313 = v140 + 16;
                                            v170 = v140 + 16;
                                            v314 = __PAIR64__((int)(v313 >>> 32), v321);
                                            if ((v140 + 16) < ((int)v321)) {
                                                v314 = v170;
                                                if (v124 == 0) {
                                                    // goto LABEL_293;
                                                }
                                                v313 = v124.charAt(v314);
                                                v191 = 0 + 1;
                                                v132 = v166 + 1;
                                                v135 = 0 + 1;
                                                if (v166 == 255) {
                                                }
                                                // goto LABEL_134;
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(56807, v328))) != 0) {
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
                                                v181 = NativeSupport.newString(stack);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v328 = v181.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v183 = NewGlobalRef(v328);
                                                v171 = sub_46EF4360ED20(a1, 56807, v183);
                                            }
                                            v313 = sub_46EF4360F510(a1, v171);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                        } else {
                                            if (v122 == 0) {
                                                // goto LABEL_293;
                                            }
                                            v122[0] = /*value unresolved*/ null;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v313 = v140 + 16;
                                            v172 = v140 + 16;
                                            v314 = __PAIR64__((int)(v313 >>> 32), v321);
                                            if ((v140 + 16) >= ((int)v321)) {
                                                c0.b = v122;
                                                v199 = new ConcurrentHashMap();
                                                if (v199 != 0) {
                                                    if (v199 == 0) {
                                                        // goto LABEL_293;
                                                    }
                                                    super.<init>();
                                                    c0.c = v199;
                                                    v313 = 6812;
                                                    v315.m256i_i64[0] = v14;
                                                    v314 = c0.a ^ 0x33CF72ED3055187;
                                                    if (((int)(NativeSupport.raw(56809, v312))) == 0) {
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (lookup == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v205 = Object.lookup();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        // goto LABEL_4;
                                                        if (Class.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v207 = new Class[3];
                                                        if (MethodHandles.Lookup.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v207[0] = MethodHandles.Lookup.class;
                                                        if (String.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v207[1] = String.class;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v207[2] = MethodType.class;
                                                        if (MethodType.methodType == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v214 = MethodType.methodType();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (MethodHandles.Lookup.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.findStatic == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v311 = v205.findStatic();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        // goto LABEL_4;
                                                        if (Class.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v219 = new Class[2];
                                                        if (Integer.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Integer.TYPE == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v219[0] = Integer.TYPE;
                                                        if (Long.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Long.TYPE == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v219[1] = Long.TYPE;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v229 = MethodType.methodType();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v231 = new Object[3];
                                                        v231[0] = v205;
                                                        v231[1] = "c";
                                                        v231[2] = v229;
                                                        if (InternalUtil.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v312 = InternalUtil.invokeMethodHandle();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.spreadOf == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v312 = InternalUtil.spreadOf();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v237 = NewGlobalRef(v312);
                                                        v312 = sub_46EF4360ED20(a1, 56809, v237);
                                                    }
                                                    v239 = new Object[2];
                                                    v243 = Integer.valueOf();
                                                    v239[0] = v243;
                                                    v247 = Long.valueOf();
                                                    v239[1] = v247;
                                                    v251 = InternalUtil.invokeSpread();
                                                    c0.u = v251;
                                                    v313 = 3429;
                                                    v315.m256i_i64[0] = v14;
                                                    v314 = c0.a ^ 0x23FE9E33BF87C673;
                                                    if (((int)(NativeSupport.raw(56810, v312))) == 0) {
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
                                                        if (MethodHandles.Lookup.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.findStatic == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v256.findStatic();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        // goto LABEL_4;
                                                        if (Class.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v270 = new Class[2];
                                                        if (Integer.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Integer.TYPE == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v270[0] = Integer.TYPE;
                                                        if (Long.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Long.TYPE == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v270[1] = Long.TYPE;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v280 = MethodType.methodType();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v282 = new Object[3];
                                                        v282[0] = v256;
                                                        v282[1] = "c";
                                                        v282[2] = v280;
                                                        if (InternalUtil.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v312 = InternalUtil.invokeMethodHandle();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.spreadOf == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v312 = InternalUtil.spreadOf();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v288 = NewGlobalRef(v312);
                                                        v312 = sub_46EF4360ED20(a1, 56810, v288);
                                                    }
                                                    v290 = new Object[2];
                                                    v294 = Integer.valueOf();
                                                    v290[0] = v294;
                                                    v298 = Long.valueOf();
                                                    v290[1] = v298;
                                                    v302 = InternalUtil.invokeSpread();
                                                    c0.O = v302;
                                                }
                                                // goto LABEL_4;
                                            }
                                            v314 = v172;
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.charAt == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (v124 == 0) {
                                                // goto LABEL_293;
                                            }
                                            v313 = v124.charAt(v314);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v166 == 255) {
                                            } else {
                                                v180 = v166 + 1;
                                            }
                                        }
                                        v311 = v180;
                                        v185 = v302 + 1;
                                        v314 = v302 + 1;
                                        v186 = (int)(((int)(v314 >>> 32)) >>> 32);
                                        v315.m256i_i32[2] = v313;
                                        v186 = (v313 + v302) + 1;
                                        v315.m256i_i64[0] = v186;
                                        if (v124 == 0) {
                                            // goto LABEL_293;
                                        }
                                        v313 = v124.substring(v314);
                                        v136 = 0 + 1;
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
            // label LABEL_293:
            // label LABEL_294:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
