package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/zi
public class zi extends zx {

    private static Pattern s; // Ljava/util/regex/Pattern;
    private aZ m; // La/aZ;
    private aZ b; // La/aZ;
    private aZ o; // La/aZ;
    private aZ C; // La/aZ;
    private List f; // Ljava/util/List;
    private Hg i; // La/Hg;
    private int U; // I
    private boolean S; // Z
    private static long e; // J
    private static String[] g; // [Ljava/lang/String;
    private static ConcurrentMap h; // Ljava/util/concurrent/ConcurrentMap;
    private static Map j; // Ljava/util/Map;
    private static long[] n; // [J
    private static ConcurrentMap p; // Ljava/util/concurrent/ConcurrentMap;
    private static Map q; // Ljava/util/Map;
    private static long[] r; // [J
    private static ConcurrentMap t; // Ljava/util/concurrent/ConcurrentMap;
    private static Map u; // Ljava/util/Map;
    private static Object[] v; // [Ljava/lang/Object;
    private static String[] A; // [Ljava/lang/String;

    public zi() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef43123000  ((La/Tc;)La/Se;)
    // lift confidence: low
    public Se u(Tc arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x4, CallIntMethodA x2, CallObjectMethodA x4, CallStaticBooleanMethodA x1, CallStaticObjectMethodA x13, CallStaticVoidMethodA x1, CallVoidMethodA x7, ExceptionCheck x938, ExceptionClear x267, ExceptionOccurred x400, GetBooleanField x3, GetObjectField x16, GetStaticLongField x1, GetStaticObjectField x199, IsInstanceOf x265, IsSameObject x2, NewGlobalRef x82, NewObjectArray x337, N
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef4315bfe0  ((La/Tc;La/Ym;)La/Se;)
    // lift confidence: low
    public Se Q(Tc arg0, Ym arg1) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            long v30;
            long v32;
            long v35;
            long v41;
            long v43;
            long v46;
            long v52;
            long v55;
            long v57;
            long v63;
            long v65;
            long v66;
            long v69;
            long v72;
            long v73;
            long v79;
            long v80;
            long v84;
            long v86;
            long v87;
            long v89;
            long v91;
            long v94;
            long v96;
            long v103;
            long v108;
            long v117;
            long v119;
            long v125;
            long v130;
            long v135;
            long v136;
            long v140;
            long v142;
            long v143;
            long v147;
            long v148;
            long v154;
            long v155;
            long v159;
            long v161;
            long v163;
            long v170;
            long v172;
            long v178;
            long v179;
            long v184;
            long v186;
            long v189;
            long v190;
            long v191;
            long v193;
            long v200;
            long v202;
            long v208;
            long v209;
            long v214;
            long v216;
            long v219;
            long v220;
            long v224;
            long v230;
            long v231;
            long v235;
            long v236;
            long v239;
            long v241;
            long v248;
            long v253;
            long v262;
            long v264;
            long v270;
            long v272;
            long v273;
            long v278;
            long v280;
            long v287;
            long v292;
            long v301;
            long v303;
            long v309;
            long v313;
            long v319;
            long v323;
            long v329;
            long v340;
            long v346;
            long v348;
            long v353;
            long v354;
            long v356;
            long v358;

        v12 = zi.e ^ 0x1CD12D3B7C71;
        if (((int)(NativeSupport.raw(424, v353))) == 0) {
            v32 = Object.lookup();
            v35 = new Class[3];
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v41 = env;
            NativeSupport.raw(a1, v35, 2, MethodType.class);
            v43 = MethodType.methodType();
            v358 = v32.findStatic();
            return null;
            v46 = new Class[2];
            v52 = GetStaticObjectField(Long.class);
            v46[0] = v52;
            v46[1] = Long.TYPE;
            v55 = MethodType.methodType();
            v57 = new Object[3];
            v57[0] = v32;
            v57[1] = "i";
            v57[2] = v55;
            v353 = InternalUtil.invokeMethodHandle();
            v353 = InternalUtil.spreadOf();
            v63 = NewGlobalRef(v353);
            v353 = sub_46EF4360ED20(a1, 424, v63);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        if (v24 == 0) {
            // label LABEL_114:
            // goto LABEL_115;
            v142 = env;
            if (NullPointerException.class == 0) {
                v143 = NativeSupport.raw(a1);
                // goto LABEL_142;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_115:
            if (self.i == 0) {
                // goto LABEL_202;
            }
            if (Tc.class == 0) {
                // goto LABEL_254;
            }
            if (self.Q == 0) {
                // goto LABEL_254;
            }
            v354 = arg0.Q();
            if (NativeSupport.hasException()) {
                // goto LABEL_254;
            }
            if (DE.class == 0) {
                // goto LABEL_254;
            }
            if (self.U == 0) {
                // goto LABEL_254;
            }
            if (v354 != 0) {
                v354 = (int)(v354.U());
                if (((int)v354) != 0) {
                    if (((int)(NativeSupport.raw(447, v353))) == 0) {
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
                        v292 = new Class[3];
                        v292[0] = Object.class;
                        v292[1] = Long.TYPE;
                        v292[2] = Long.TYPE;
                        v301 = MethodType.methodType();
                        v303 = new Object[3];
                        v303[0] = v278;
                        v303[1] = "\u00fa";
                        v303[2] = v301;
                        v353 = InternalUtil.invokeMethodHandle();
                        v353 = InternalUtil.spreadOf();
                        v309 = NewGlobalRef(v353);
                        v353 = sub_46EF4360ED20(a1, 447, v309);
                    }
                    v130 = new Object[3];
                    v130[0] = arg1;
                    v135 = Long.valueOf();
                    v130[1] = v135;
                    v136 = Long.valueOf();
                    v130[2] = v136;
                    v140 = InternalUtil.invokeSpread();
                    return null;
                    v356 = 2;
                    if (v140 != 0) {
                        v140[0] = /*value unresolved*/ null;
                        arg0[0] = /*value unresolved*/ null;
                        v340 = Long.valueOf(zi.e ^ 0x233F840E9242);
        // [invalid target] zi.e ^ 0x233F840E9242[0] = /*value unresolved*/ null;
                        v354 = self.z(zi.e ^ 0x233F840E9242);
                        return null;
                    }
                    // goto LABEL_265;
                }
                // label LABEL_202:
                v224 = env;
                v354 = NativeSupport.raw(a1, Se.class, Se.A);
                return null;
                // goto LABEL_206;
                // label LABEL_302:
                v191 = NativeSupport.raw(a1);
                // goto LABEL_207;
                // goto LABEL_206;
                // goto LABEL_254;
            }
            v272 = env;
            if (NullPointerException.class == 0) {
                v273 = NativeSupport.raw(a1);
                // label LABEL_255:
                v69 = env;
                if ((NativeSupport.raw(a1, v273, Pl.class)) == 0) {
                    if ((v273 instanceof Pl) == 0) {
                        // goto LABEL_261;
                    }
                    // label LABEL_209:
                    // label LABEL_210:
                    if (((int)(NativeSupport.raw(445, v353))) == 0) {
                        v239 = Object.lookup();
                        return null;
                        v241 = new Class[3];
                        v241[0] = MethodHandles.Lookup.class;
                        v241[1] = String.class;
                        v241[2] = MethodType.class;
                        v248 = MethodType.methodType();
                        return null;
                        v239.findStatic();
                        return null;
                        v253 = new Class[3];
                        v253[0] = Object.class;
                        v253[1] = Long.TYPE;
                        v253[2] = Long.TYPE;
                        v262 = MethodType.methodType();
                        v264 = new Object[3];
                        v264[0] = v239;
                        v264[1] = "i";
                        v264[2] = v262;
                        v353 = InternalUtil.invokeMethodHandle();
                        v353 = InternalUtil.spreadOf();
                        v270 = NewGlobalRef(v353);
                        v353 = sub_46EF4360ED20(a1, 445, v270);
                    }
                    v91 = new Object[3];
                    v91[0] = v273;
                    // goto LABEL_213;
                }
                // label LABEL_144:
                if (((int)(NativeSupport.raw(429, v353))) != 0) {
                    // goto LABEL_145;
                }
                if (Object.class == 0) {
                    // goto LABEL_206;
                }
                if (lookup == 0) {
                    // goto LABEL_206;
                }
                v161 = Object.lookup();
                // goto LABEL_206;
                v147 = env;
                if (Class.class == 0) {
                    // goto LABEL_181;
                }
                v163 = NativeSupport.raw(a1, 3, Class.class, 0);
                v147 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_181;
                }
                NativeSupport.raw(a1, v163, 0, MethodHandles.Lookup.class);
                v147 = env;
                if (String.class == 0) {
                    // goto LABEL_181;
                }
                NativeSupport.raw(a1, v163, 1, String.class);
                v147 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_181;
                }
                NativeSupport.raw(a1, v163, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_206;
                }
                v170 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_206;
                }
                // goto LABEL_206;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_206;
                }
                v172 = env;
                if (self.findStatic == 0) {
                    v191 = NativeSupport.raw(a1);
                    // goto LABEL_207;
                }
                v346 = NativeSupport.raw(a1, "f");
                v161.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_206;
                }
                v178 = env;
                v179 = NativeSupport.raw(a1, 3, Class.class, 0, v346, v170, MethodHandles.Lookup.class, v353);
                v178 = env;
                NativeSupport.raw(a1, v179, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_179:
                    v190 = NativeSupport.exceptionOccurred();
                    // goto LABEL_323;
                }
                v184 = env;
                if (Long.TYPE == 0) {
                    v190 = NativeSupport.raw(a1);
                    // goto LABEL_323;
                }
                v186 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v179[1] = v186;
                v179[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_179;
                }
                v189 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_179;
                }
                v178 = env;
                v323 = NativeSupport.raw(a1, 3, Object.class, 0, v179);
                v323[0] = v161;
                v323[1] = "i";
                v323[2] = v189;
                v353 = InternalUtil.invokeMethodHandle();
                v353 = InternalUtil.spreadOf();
                v329 = NewGlobalRef(v353);
                v353 = sub_46EF4360ED20(a1, 429, v329);
                // label LABEL_145:
                v147 = env;
                v148 = NativeSupport.raw(a1, 3, Object.class, 0, v14);
                v148[0] = v273;
                v154 = Long.valueOf();
                v148[1] = v154;
                v155 = Long.valueOf();
                v148[2] = v155;
                v159 = InternalUtil.invokeSpread();
                if (v159 != 0) {
                    Throw();
                } else {
                    v224 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_302;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // label LABEL_206:
                v191 = NativeSupport.exceptionOccurred();
                // goto LABEL_207;
                // label LABEL_181:
                v191 = NativeSupport.raw(a1);
                // label LABEL_207:
                v89 = env;
                if (Pl.class == 0) {
                    // goto LABEL_222;
                }
                if ((NativeSupport.raw(a1, v191, Pl.class)) == 0) {
                    // goto LABEL_261;
                }
                // goto LABEL_209;
                // goto LABEL_179;
                v190 = NativeSupport.raw(a1);
                // label LABEL_323:
                if ((v190 instanceof Pl) != 0) {
                    // goto LABEL_210;
                }
                // label LABEL_325:
                v236 = env;
                // goto LABEL_262;
                // goto LABEL_299;
                // label LABEL_259:
                NativeSupport.raw(a1);
                // label LABEL_260:
                // goto LABEL_261;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_254:
            v273 = NativeSupport.exceptionOccurred();
            // goto LABEL_255;
            v143 = NativeSupport.exceptionOccurred();
            // label LABEL_142:
            v89 = env;
            if (Pl.class == 0) {
                // goto LABEL_222;
            }
            if ((NativeSupport.raw(a1, v143, Pl.class)) == 0) {
                // goto LABEL_261;
            }
            // goto LABEL_144;
        }
        // goto LABEL_17;
        v65 = env;
        if (NullPointerException.class == 0) {
            v66 = NativeSupport.raw(a1);
            // label LABEL_55:
            v69 = env;
            if (Pl.class == 0) {
                // goto LABEL_259;
            }
            if ((NativeSupport.raw(a1, v66, Pl.class)) == 0) {
                if ((v66 instanceof Pl) != 0) {
                    // label LABEL_79:
                    // label LABEL_80:
                    if (((int)(NativeSupport.raw(428, v353))) == 0) {
                        v94 = Object.lookup();
                        return null;
                        v96 = new Class[3];
                        v96[0] = MethodHandles.Lookup.class;
                        v96[1] = String.class;
                        v96[2] = MethodType.class;
                        v103 = MethodType.methodType();
                        return null;
                        v94.findStatic();
                        return null;
                        v108 = new Class[3];
                        v108[0] = Object.class;
                        v108[1] = Long.TYPE;
                        v108[2] = Long.TYPE;
                        v117 = MethodType.methodType();
                        v119 = new Object[3];
                        v119[0] = v94;
                        v119[1] = "i";
                        v119[2] = v117;
                        v353 = InternalUtil.invokeMethodHandle();
                        v353 = InternalUtil.spreadOf();
                        v125 = NewGlobalRef(v353);
                        v353 = sub_46EF4360ED20(a1, 428, v125);
                    }
                    v91 = new Object[3];
                    v91[0] = v66;
                    // label LABEL_213:
                    v230 = Long.valueOf();
                    v91[1] = v230;
                    v231 = Long.valueOf();
                    v91[2] = v231;
                    v235 = InternalUtil.invokeSpread();
                    if (v235 != 0) {
                        v236 = env;
                        // label LABEL_262:
                        NativeSupport.raw(a1);
                        return null;
                    }
                    // label LABEL_265:
                    return null;
                }
                // label LABEL_261:
                v236 = env;
                // goto LABEL_262;
            }
            if (((int)(NativeSupport.raw(426, v353))) != 0) {
                // goto LABEL_58;
            }
            if (Object.class == 0) {
                // goto LABEL_76;
            }
            if (lookup == 0) {
                // goto LABEL_76;
            }
            v86 = Object.lookup();
            // goto LABEL_76;
            v72 = env;
            if (Class.class == 0) {
                // goto LABEL_201;
            }
            v193 = NativeSupport.raw(a1, 3, Class.class, 0);
            v72 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_201;
            }
            NativeSupport.raw(a1, v193, 0, MethodHandles.Lookup.class);
            v72 = env;
            if (String.class == 0) {
                // goto LABEL_201;
            }
            NativeSupport.raw(a1, v193, 1, String.class);
            v72 = env;
            if (MethodType.class == 0) {
                // goto LABEL_201;
            }
            NativeSupport.raw(a1, v193, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_76;
            }
            v200 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_76;
            }
            // goto LABEL_76;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_76;
            }
            v202 = env;
            if (self.findStatic == 0) {
                v87 = NativeSupport.raw(a1);
                // goto LABEL_77;
            }
            v348 = NativeSupport.raw(a1, "f");
            v86.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_76;
            }
            if (Pl.class == 0) {
                // label LABEL_299:
                NativeSupport.exceptionOccurred();
                // goto LABEL_260;
            }
            v208 = env;
            v209 = NativeSupport.raw(a1, 3, Class.class, 0, v348, v200, MethodHandles.Lookup.class, v353);
            v208 = env;
            NativeSupport.raw(a1, v209, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_200:
                v220 = NativeSupport.exceptionOccurred();
                // goto LABEL_313;
            }
            v214 = env;
            if (Long.TYPE == 0) {
                v220 = NativeSupport.raw(a1);
                // goto LABEL_313;
            }
            v216 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v209[1] = v216;
            v209[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_200;
            }
            v219 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_200;
            }
            v208 = env;
            v313 = NativeSupport.raw(a1, 3, Object.class, 0, v209);
            v313[0] = v86;
            v313[1] = "i";
            v313[2] = v219;
            v353 = InternalUtil.invokeMethodHandle();
            v353 = InternalUtil.spreadOf();
            v319 = NewGlobalRef(v353);
            v353 = sub_46EF4360ED20(a1, 426, v319);
            // label LABEL_58:
            v72 = env;
            v73 = NativeSupport.raw(a1, 3, Object.class, 0, v14);
            v73[0] = v66;
            v79 = Long.valueOf();
            v73[1] = v79;
            v80 = Long.valueOf();
            v73[2] = v80;
            v84 = InternalUtil.invokeSpread();
            if (v84 != 0) {
                Throw();
            } else {
                v30 = env;
                if (NullPointerException.class == 0) {
                    // label LABEL_298:
                    v87 = NativeSupport.raw(a1);
                    // label LABEL_77:
                    v89 = env;
                    if ((NativeSupport.raw(a1, v87, Pl.class)) != 0) {
                        // goto LABEL_79;
                    }
                    // goto LABEL_261;
                    // label LABEL_222:
                    NativeSupport.raw(a1);
                    // goto LABEL_261;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // label LABEL_76:
            v87 = NativeSupport.exceptionOccurred();
            // goto LABEL_77;
            // label LABEL_201:
            v87 = NativeSupport.raw(a1);
            // goto LABEL_77;
            // goto LABEL_200;
            v220 = NativeSupport.raw(a1);
            // label LABEL_313:
            if ((v220 instanceof Pl) != 0) {
                // goto LABEL_80;
            }
            // goto LABEL_325;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_17:
        v354 = v220.L;
        if (((int)v354) != 0) {
            v30 = env;
            v354 = NativeSupport.raw(a1, Se.class, Se.U);
            return null;
            // goto LABEL_76;
            // goto LABEL_298;
            // goto LABEL_76;
        }
        // goto LABEL_114;
        v66 = NativeSupport.exceptionOccurred();
        // goto LABEL_55;
    }

    // native EA: 0x46ef4315ff40  (([Ljava/lang/Object;)La/Se;)
    // lift confidence: low
    private Se z(Object[] arg0) {
            byte v13;
            long v24;
            long v26;
            long v31;
            long v32;
            long v36;
            long v42;
            long v44;
            long v46;
            long v49;
            long v55;
            long v58;
            long v64;
            long v67;
            long v69;
            long v75;
            long v77;
            long v80;
            long v82;
            long v87;
            long v88;
            long v92;
            long v93;
            long v97;
            long v99;
            long v106;
            long v111;
            long v120;
            long v122;
            long v128;
            long v137;
            long v142;
            long v144;
            long v145;
            long v149;
            long v154;
            long v155;
            long v159;
            long v162;
            long v163;
            long v167;
            long v168;
            long v174;
            long v175;
            long v179;
            long v181;
            long v182;
            long v184;
            long v189;
            long v190;
            long v194;
            long v197;
            long v199;
            long v205;
            long v210;
            long v219;
            long v221;
            long v225;
            long v227;
            long v232;
            long v233;
            long v236;
            long v239;
            long v241;
            long v248;
            long v253;
            long v261;
            long v263;
            long v267;
            long v269;
            long v274;
            long v275;
            long v279;
            long v282;
            long v289;
            long v291;
            long v297;
            long v298;
            long v303;
            long v305;
            long v308;
            long v309;
            long v316;
            long v317;
            long v321;
            long v323;
            long v325;
            long v332;
            long v337;
            long v346;
            long v348;
            long v354;
            long v356;
            long v360;
            long v364;
            long v368;
            long v374;
            long v376;
            long v383;
            long v391;
            long v400;
            long v402;
            long v408;
            long v410;
            long v415;
            long v416;
            long v423;
            long v425;
            long v432;
            long v440;
            long v449;
            long v451;
            long v457;
            long v459;
            long v464;
            long v465;
            long v475;
            long v479;
            long v480;
            long v484;
            long v489;
            long v490;
            long v494;
            long v496;
            long v498;
            long v505;
            long v514;
            long v521;
            long v523;
            long v529;
            long v532;
            long v534;
            long v540;
            long v552;
            long v554;
            long v560;
            long v562;
            long v564;
            long v566;
            long v573;
            long v578;
            long v587;
            long v589;
            long v595;
            long v597;
            long v604;
            long v609;
            long v618;
            long v620;
            long v626;
            long v629;
            long v631;
            long v634;
            long v639;
            long v648;
            long v659;
            long v661;
            long v667;
            long v669;
            long v675;
            long v684;
            long v695;
            long v696;
            long v697;
            long v698;
            long v699;
            long v702;
            long v703;
            long v705;

        v698 = 1;
        if (arg0 == 0) {
            // goto LABEL_87;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_88;
        }
        if ((arg0[1] instanceof Tc) == 0) {
            // goto LABEL_41;
        }
        v698 = 0;
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v13 = arg0[0] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_42;
        }
        if (arg0[0] == 0) {
            // goto LABEL_87;
        }
        v697 = arg0[0].longValue();
        v698 = 2;
        if ((((int)v698) >= arg0.length) || (((int)v698) < 0)) {
            // goto LABEL_3;
        }
        v697 = arg0[v698];
        if ((v697 instanceof km) == 0) {
            // label LABEL_41:
            // label LABEL_42:
            // goto LABEL_88;
        }
        v24 = zi.e ^ v697;
        if (((int)(NativeSupport.raw(449, v695))) == 0) {
            v44 = Object.lookup();
            return null;
            v46 = new Class[3];
            v49 = env;
            NativeSupport.raw(a1, v46, 0, MethodHandles.Lookup.class);
            v46[1] = String.class;
            v46[2] = MethodType.class;
            v55 = MethodType.methodType();
            v703 = v44.findStatic();
            return null;
            v58 = new Class[2];
            v64 = GetStaticObjectField(Long.class);
            v58[0] = v64;
            v58[1] = Long.TYPE;
            v67 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v44;
            v69[1] = "i";
            v69[2] = v67;
            v695 = InternalUtil.invokeMethodHandle();
            v695 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v695);
            v695 = sub_46EF4360ED20(a1, 449, v75);
        }
        v26 = new Object[2];
        v31 = Long.valueOf();
        v26[0] = v31;
        v32 = Long.valueOf();
        v26[1] = v32;
        v36 = InternalUtil.invokeSpread();
        if (self == 0) {
            v42 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_119;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_72;
            }
        }
        // label LABEL_72:
        v77 = NativeSupport.exceptionOccurred();
        // goto LABEL_73;
        if (((int)self) != 0) {
            v42 = env;
            v696 = NativeSupport.raw(a1, Se.class, Se.A);
            return null;
            // goto LABEL_72;
            // label LABEL_119:
            v77 = NativeSupport.raw(a1);
            // label LABEL_73:
            v80 = env;
            if ((NativeSupport.raw(a1, v77, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(450, v695))) == 0) {
                    v97 = Object.lookup();
                    return null;
                    v99 = new Class[3];
                    v99[0] = MethodHandles.Lookup.class;
                    v99[1] = String.class;
                    v99[2] = MethodType.class;
                    v106 = MethodType.methodType();
                    return null;
                    v97.findStatic();
                    return null;
                    v111 = new Class[3];
                    v111[0] = Object.class;
                    v111[1] = Long.TYPE;
                    v111[2] = Long.TYPE;
                    v120 = MethodType.methodType();
                    v122 = new Object[3];
                    v122[0] = v97;
                    v122[1] = "i";
                    v122[2] = v120;
                    v695 = InternalUtil.invokeMethodHandle();
                    v695 = InternalUtil.spreadOf();
                    v128 = NewGlobalRef(v695);
                    v695 = sub_46EF4360ED20(a1, 450, v128);
                }
                v82 = new Object[3];
                v82[0] = v77;
                v87 = Long.valueOf();
                v82[1] = v87;
                v88 = Long.valueOf();
                v82[2] = v88;
                v92 = InternalUtil.invokeSpread();
                if (v92 != 0) {
                    // label LABEL_86:
                    v93 = env;
                    // label LABEL_492:
                    NativeSupport.raw(a1);
                    return null;
                }
                // goto LABEL_87;
                return null;
            }
            // label LABEL_491:
            v93 = env;
            // goto LABEL_492;
            // label LABEL_490:
            NativeSupport.raw(a1);
            // goto LABEL_491;
            // goto LABEL_72;
        }
        v696 = oW.p(arg0[1]);
        if (CEu.class == 0) {
            // goto LABEL_169;
        }
        if (self.D == 0) {
            // goto LABEL_169;
        }
        if (v696 == 0) {
            v162 = env;
            if (NullPointerException.class == 0) {
                v163 = NativeSupport.raw(a1);
                // label LABEL_170:
                v80 = env;
                if (Pl.class == 0) {
                    // goto LABEL_490;
                }
                if ((NativeSupport.raw(a1, v163, Pl.class)) == 0) {
                    // goto LABEL_491;
                }
                if (((int)(NativeSupport.raw(452, v695))) != 0) {
                    // label LABEL_173:
                    v167 = env;
                    v168 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v168[0] = v163;
                    v174 = Long.valueOf();
                    v168[1] = v174;
                    v175 = Long.valueOf();
                    v168[2] = v175;
                    v179 = InternalUtil.invokeSpread();
                    if (v179 != 0) {
                        Throw();
                    } else {
                        v475 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_614;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // label LABEL_189:
                    v182 = NativeSupport.exceptionOccurred();
                    // label LABEL_309:
                    v80 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_490;
                    }
                    if ((NativeSupport.raw(a1, v182, Pl.class)) == 0) {
                        // goto LABEL_491;
                    }
                    // goto LABEL_312;
                    // label LABEL_308:
                    v182 = NativeSupport.raw(a1);
                    // goto LABEL_309;
                }
                if (Object.class == 0) {
                    // goto LABEL_189;
                }
                if (lookup == 0) {
                    // goto LABEL_189;
                }
                v181 = Object.lookup();
                // goto LABEL_189;
                v167 = env;
                if (Class.class == 0) {
                    // goto LABEL_308;
                }
                v282 = NativeSupport.raw(a1, 3, Class.class, 0);
                v167 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_308;
                }
                NativeSupport.raw(a1, v282, 0, MethodHandles.Lookup.class);
                v167 = env;
                if (String.class == 0) {
                    // goto LABEL_308;
                }
                NativeSupport.raw(a1, v282, 1, String.class);
                v167 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_308;
                }
                NativeSupport.raw(a1, v282, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_189;
                }
                v289 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_189;
                }
                // goto LABEL_189;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_189;
                }
                v291 = env;
                if (self.findStatic == 0) {
                    v182 = NativeSupport.raw(a1);
                    // goto LABEL_309;
                }
                v684 = NativeSupport.raw(a1, "f");
                v181.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_189;
                }
                if (Pl.class == 0) {
                    NativeSupport.exceptionOccurred();
                    // goto LABEL_491;
                }
                v297 = env;
                v298 = NativeSupport.raw(a1, 3, Class.class, 0, v684, v289, MethodHandles.Lookup.class, v695);
                v297 = env;
                NativeSupport.raw(a1, v298, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_307;
                }
                v303 = env;
                if (Long.TYPE == 0) {
                    v309 = NativeSupport.raw(a1);
                    // goto LABEL_655;
                }
                v305 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v298[1] = v305;
                v298[2] = Long.TYPE;
                // label LABEL_307:
                // label LABEL_655:
                if ((v309 instanceof Pl) == 0) {
                    v93 = env;
                    // goto LABEL_492;
                }
                // label LABEL_312:
                if (((int)(NativeSupport.raw(453, v695))) == 0) {
                    v323 = Object.lookup();
                    return null;
                    v325 = new Class[3];
                    v325[0] = MethodHandles.Lookup.class;
                    v325[1] = String.class;
                    v325[2] = MethodType.class;
                    v332 = MethodType.methodType();
                    return null;
                    v323.findStatic();
                    return null;
                    v337 = new Class[3];
                    v337[0] = Object.class;
                    v337[1] = Long.TYPE;
                    v337[2] = Long.TYPE;
                    v346 = MethodType.methodType();
                    v348 = new Object[3];
                    v348[0] = v323;
                    v348[1] = "i";
                    v348[2] = v346;
                    v695 = InternalUtil.invokeMethodHandle();
                    v695 = InternalUtil.spreadOf();
                    v354 = NewGlobalRef(v695);
                    v695 = sub_46EF4360ED20(a1, 453, v354);
                }
                v159 = new Object[3];
                v159[0] = v309;
                // label LABEL_315:
                v316 = Long.valueOf();
                v159[1] = v316;
                v317 = Long.valueOf();
                v159[2] = v317;
                v321 = InternalUtil.invokeSpread();
                if (v321 != 0) {
                    // goto LABEL_86;
                }
                // label LABEL_323:
                // goto LABEL_89;
                v297 = env;
                v669 = NativeSupport.raw(a1, 3, Object.class, 0, v298);
                v669[0] = v181;
                v669[1] = "i";
                v669[2] = v308;
                v695 = InternalUtil.invokeMethodHandle();
                v695 = InternalUtil.spreadOf();
                v675 = NewGlobalRef(v695);
                v695 = sub_46EF4360ED20(a1, 452, v675);
                // goto LABEL_173;
                // goto LABEL_307;
                v309 = NativeSupport.raw(a1);
                // goto LABEL_655;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_169:
            v163 = NativeSupport.exceptionOccurred();
            // goto LABEL_170;
        }
        v696 = (int)(v321.D());
        if (NativeSupport.hasException()) {
            // goto LABEL_169;
        }
        if (v24 <= 0) {
            if (v36 == 0) {
                // goto LABEL_354;
            }
            if (((int)v696) == 0) {
                // goto LABEL_156;
            }
            // goto LABEL_193;
        }
        if (v36 == 0) {
            // goto LABEL_354;
        }
        if (((int)v696) == 0) {
            v475 = env;
            v696 = NativeSupport.raw(a1, Se.class, Se.A);
            return null;
            // goto LABEL_189;
            // label LABEL_614:
            v182 = NativeSupport.raw(a1);
            // goto LABEL_309;
            // goto LABEL_189;
        }
        if (self == 0) {
        }
        if (arg0[1] == 0) {
            // goto LABEL_323;
        }
        v697 = arg0[1].Q();
        if (v697 == 0) {
            // goto LABEL_323;
        }
        v697 = v697.m();
        v697 = (int)v697;
        if (((int)(NativeSupport.raw(455, v695))) == 0) {
            v629 = Object.lookup();
            return null;
            v631 = new Class[3];
            v634 = env;
            NativeSupport.raw(a1, v631, 0, MethodHandles.Lookup.class);
            v631[1] = String.class;
            v631[2] = MethodType.class;
            v639 = MethodType.methodType();
            v702 = v629.findStatic();
            v648 = new Class[4];
            v648[0] = Object.class;
            v648[1] = Long.TYPE;
            v648[2] = Long.TYPE;
            v648[3] = Long.TYPE;
            v659 = MethodType.methodType();
            v661 = new Object[3];
            v661[0] = v629;
            v661[1] = "\u00fa";
            v661[2] = v659;
            v695 = InternalUtil.invokeMethodHandle();
            v695 = InternalUtil.spreadOf();
            v667 = NewGlobalRef(v695);
            v695 = sub_46EF4360ED20(a1, 455, v667);
        }
        v137 = new Object[4];
        v137[0] = self.C;
        v142 = Long.valueOf();
        v137[1] = v142;
        v144 = Long.valueOf();
        v137[2] = v144;
        v145 = Long.valueOf();
        v137[3] = v145;
        v149 = InternalUtil.invokeSpread();
        v696 = (int)(v149.booleanValue());
        if (((int)v696) == 0) {
            // label LABEL_156:
            v154 = env;
            if (Se.A == 0) {
                v155 = NativeSupport.raw(a1);
                // goto LABEL_161;
            }
            v696 = NativeSupport.raw(a1, Se.class, Se.A);
            return null;
            v155 = NativeSupport.exceptionOccurred();
            // label LABEL_161:
            v80 = env;
            if (Pl.class == 0) {
                // goto LABEL_490;
            }
            if ((NativeSupport.raw(a1, v155, Pl.class)) == 0) {
                // goto LABEL_491;
            }
            if (((int)(NativeSupport.raw(458, v695))) == 0) {
                v564 = Object.lookup();
                return null;
                v597 = new Class[3];
                v597[0] = MethodHandles.Lookup.class;
                v597[1] = String.class;
                v597[2] = MethodType.class;
                v604 = MethodType.methodType();
                return null;
                v564.findStatic();
                return null;
                v609 = new Class[3];
                v609[0] = Object.class;
                v609[1] = Long.TYPE;
                v609[2] = Long.TYPE;
                v618 = MethodType.methodType();
                v620 = new Object[3];
                v620[0] = v564;
                v620[1] = "i";
                v620[2] = v618;
                v695 = InternalUtil.invokeMethodHandle();
                v695 = InternalUtil.spreadOf();
                v626 = NewGlobalRef(v695);
                v695 = sub_46EF4360ED20(a1, 458, v626);
            }
            v159 = new Object[3];
            v159[0] = v155;
            // goto LABEL_315;
        }
        // label LABEL_193:
        if (((int)(NativeSupport.raw(459, v695))) == 0) {
            v532 = Object.lookup();
            return null;
            v534 = new Class[3];
            v534[0] = MethodHandles.Lookup.class;
            v534[1] = String.class;
            v534[2] = MethodType.class;
            v540 = MethodType.methodType();
            return null;
            v532.findStatic();
            return null;
            v705 = new Class[2];
            v705[0] = Long.TYPE;
            v705[1] = Long.TYPE;
            v552 = MethodType.methodType();
            v554 = new Object[3];
            v554[0] = v532;
            v554[1] = "i";
            v554[2] = v552;
            v695 = InternalUtil.invokeMethodHandle();
            v695 = InternalUtil.spreadOf();
            v560 = NewGlobalRef(v695);
            v695 = sub_46EF4360ED20(a1, 459, v560);
        }
        v184 = new Object[2];
        v189 = Long.valueOf();
        v184[0] = v189;
        v190 = Long.valueOf();
        v184[1] = v190;
        v194 = InternalUtil.invokeSpread();
        if (arg0[1] == 0) {
            // goto LABEL_323;
        }
        v697 = arg0[1].D();
        if (((int)(NativeSupport.raw(461, v695))) == 0) {
            v197 = Object.lookup();
            return null;
            v199 = new Class[3];
            v199[0] = MethodHandles.Lookup.class;
            v199[1] = String.class;
            v199[2] = MethodType.class;
            v205 = MethodType.methodType();
            return null;
            v702 = v197.findStatic();
            return null;
            v210 = new Class[3];
            v210[0] = Object.class;
            v210[1] = Long.TYPE;
            v210[2] = Long.TYPE;
            v219 = MethodType.methodType();
            v221 = new Object[3];
            v221[0] = v197;
            v221[1] = "\u00fa";
            v221[2] = v219;
            v695 = InternalUtil.invokeMethodHandle();
            v695 = InternalUtil.spreadOf();
            v225 = NewGlobalRef(v695);
            v695 = sub_46EF4360ED20(a1, 461, v225);
        }
        v227 = new Object[3];
        v227[0] = v697;
        v232 = Long.valueOf();
        v227[1] = v232;
        v233 = Long.valueOf();
        v227[2] = v233;
        v236 = InternalUtil.invokeSpread();
        if (v696 == 0) {
            // goto LABEL_488;
        }
        v699 = v696._H();
        if (((int)(NativeSupport.raw(462, v695))) == 0) {
            v239 = Object.lookup();
            return null;
            v241 = new Class[3];
            v241[0] = MethodHandles.Lookup.class;
            v241[1] = String.class;
            v241[2] = MethodType.class;
            v248 = MethodType.methodType();
            return null;
            v703 = v239.findStatic();
            return null;
            v253 = new Class[2];
            v253[0] = Long.TYPE;
            v253[1] = Long.TYPE;
            v261 = MethodType.methodType();
            v263 = new Object[3];
            v263[0] = v239;
            v263[1] = "\u00eb";
            v263[2] = v261;
            v695 = InternalUtil.invokeMethodHandle();
            v695 = InternalUtil.spreadOf();
            v267 = NewGlobalRef(v695);
            v695 = sub_46EF4360ED20(a1, 462, v267);
        }
        v269 = new Object[2];
        v274 = Long.valueOf();
        v269[0] = v274;
        v275 = Long.valueOf();
        v269[1] = v275;
        v279 = InternalUtil.invokeSpread();
        if (v194 == 0) {
            // label LABEL_488:
            // label LABEL_89:
            return null;
        }
        v696 = v194.S(v697);
        // label LABEL_354:
        if (((int)v696) == 0) {
            v479 = env;
            if (Se.A == 0) {
                v480 = NativeSupport.raw(a1);
                // goto LABEL_475;
            }
            v696 = NativeSupport.raw(a1, Se.class, Se.A);
            return null;
            v480 = NativeSupport.exceptionOccurred();
            // label LABEL_475:
            v80 = env;
            if (Pl.class == 0) {
                // goto LABEL_490;
            }
            if ((NativeSupport.raw(a1, v480, Pl.class)) == 0) {
                // goto LABEL_491;
            }
            if (((int)(NativeSupport.raw(463, v695))) == 0) {
                v562 = Object.lookup();
                return null;
                v566 = new Class[3];
                v566[0] = MethodHandles.Lookup.class;
                v566[1] = String.class;
                v566[2] = MethodType.class;
                v573 = MethodType.methodType();
                return null;
                v562.findStatic();
                return null;
                v578 = new Class[3];
                v578[0] = Object.class;
                v578[1] = Long.TYPE;
                v578[2] = Long.TYPE;
                v587 = MethodType.methodType();
                v589 = new Object[3];
                v589[0] = v562;
                v589[1] = "i";
                v589[2] = v587;
                v695 = InternalUtil.invokeMethodHandle();
                v695 = InternalUtil.spreadOf();
                v595 = NewGlobalRef(v695);
                v695 = sub_46EF4360ED20(a1, 463, v595);
            }
            v484 = new Object[3];
            v484[0] = v480;
            v489 = Long.valueOf();
            v484[1] = v489;
            v490 = Long.valueOf();
            v484[2] = v490;
            v494 = InternalUtil.invokeSpread();
            if (v494 != 0) {
                // goto LABEL_86;
            }
            // goto LABEL_488;
        }
        v697 = 946;
        v698 = v24 ^ 0x6E52B982199F6E3D;
        if (((int)(NativeSupport.raw(465, v695))) == 0) {
            v496 = Object.lookup();
            return null;
            v498 = new Class[3];
            v498[0] = MethodHandles.Lookup.class;
            v498[1] = String.class;
            v498[2] = MethodType.class;
            v505 = MethodType.methodType();
            return null;
            v496.findStatic();
            v514 = new Class[2];
            v514[0] = Integer.TYPE;
            v514[1] = Long.TYPE;
            v521 = MethodType.methodType();
            v523 = new Object[3];
            v523[0] = v496;
            v523[1] = "k";
            v523[2] = v521;
            v695 = InternalUtil.invokeMethodHandle();
            v695 = InternalUtil.spreadOf();
            v529 = NewGlobalRef(v695);
            v695 = sub_46EF4360ED20(a1, 465, v529);
        }
        v356 = new Object[2];
        v360 = Integer.valueOf();
        v356[0] = v360;
        v364 = Long.valueOf();
        v356[1] = v364;
        v368 = InternalUtil.invokeSpread();
        v697 = v368.intValue();
        self.S = (int)v697;
        if (((int)(NativeSupport.raw(466, v695))) == 0) {
            v374 = Object.lookup();
            return null;
            v376 = new Class[3];
            v376[0] = MethodHandles.Lookup.class;
            v376[1] = String.class;
            v376[2] = MethodType.class;
            v383 = MethodType.methodType();
            return null;
            v703 = v374.findStatic();
            v391 = new Class[3];
            v391[0] = Object.class;
            v391[1] = Long.TYPE;
            v391[2] = Long.TYPE;
            v400 = MethodType.methodType();
            v402 = new Object[3];
            v402[0] = v374;
            v402[1] = "\u00fa";
            v402[2] = v400;
            v695 = InternalUtil.invokeMethodHandle();
            v695 = InternalUtil.spreadOf();
            v408 = NewGlobalRef(v695);
            v695 = sub_46EF4360ED20(a1, 466, v408);
        }
        v410 = new Object[3];
        v410[0] = self.b;
        v415 = Long.valueOf();
        v410[1] = v415;
        v416 = Long.valueOf();
        v410[2] = v416;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(467, v695))) == 0) {
            v423 = Object.lookup();
            return null;
            v425 = new Class[3];
            v425[0] = MethodHandles.Lookup.class;
            v425[1] = String.class;
            v425[2] = MethodType.class;
            v432 = MethodType.methodType();
            return null;
            v423.findStatic();
            v440 = new Class[3];
            v440[0] = Object.class;
            v440[1] = Long.TYPE;
            v440[2] = Long.TYPE;
            v449 = MethodType.methodType();
            v451 = new Object[3];
            v451[0] = v423;
            v451[1] = "\u00fa";
            v451[2] = v449;
            v695 = InternalUtil.invokeMethodHandle();
            v695 = InternalUtil.spreadOf();
            v457 = NewGlobalRef(v695);
            v695 = sub_46EF4360ED20(a1, 467, v457);
        }
        v459 = new Object[3];
        v459[0] = self.o;
        v464 = Long.valueOf();
        v459[1] = v464;
        v465 = Long.valueOf();
        v459[2] = v465;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef431682c0  ((La/Tc;)V)
    // lift confidence: medium
    public void W(Tc arg0) {
            long v11;
            long v16;
            long v17;
            long v23;
            long v25;
            long v32;
            long v40;
            long v43;
            long v52;
            long v54;
            long v60;
            long v64;

        if (((int)(NativeSupport.raw(469, v64))) == 0) {
            v23 = Object.lookup();
            return;
            v25 = new Class[3];
            v25[0] = MethodHandles.Lookup.class;
            v25[1] = String.class;
            v25[2] = MethodType.class;
            v32 = MethodType.methodType();
            return;
            v23.findStatic();
            v40 = new Class[3];
            v43 = env;
            NativeSupport.raw(a1, v40, 0, Object.class);
            v40[1] = Long.TYPE;
            v40[2] = Long.TYPE;
            v52 = MethodType.methodType();
            v54 = new Object[3];
            v54[0] = v23;
            v54[1] = "\u00fa";
            v54[2] = v52;
            v64 = InternalUtil.invokeMethodHandle();
            v64 = InternalUtil.spreadOf();
            v60 = NewGlobalRef(v64);
            v64 = sub_46EF4360ED20(a1, 469, v60);
        }
        v11 = new Object[3];
        v11[0] = self.l;
        v16 = Long.valueOf();
        v11[1] = v16;
        v17 = Long.valueOf();
        v11[2] = v17;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef43168cd0  ((La/Tc;)V)
    // lift confidence: medium
    public void k(Tc arg0) {
            long v11;
            long v16;
            long v17;
            long v23;
            long v25;
            long v32;
            long v40;
            long v43;
            long v52;
            long v54;
            long v60;
            long v64;

        if (((int)(NativeSupport.raw(471, v64))) == 0) {
            v23 = Object.lookup();
            return;
            v25 = new Class[3];
            v25[0] = MethodHandles.Lookup.class;
            v25[1] = String.class;
            v25[2] = MethodType.class;
            v32 = MethodType.methodType();
            return;
            v23.findStatic();
            v40 = new Class[3];
            v43 = env;
            NativeSupport.raw(a1, v40, 0, Object.class);
            v40[1] = Long.TYPE;
            v40[2] = Long.TYPE;
            v52 = MethodType.methodType();
            v54 = new Object[3];
            v54[0] = v23;
            v54[1] = "\u00fa";
            v54[2] = v52;
            v64 = InternalUtil.invokeMethodHandle();
            v64 = InternalUtil.spreadOf();
            v60 = NewGlobalRef(v64);
            v64 = sub_46EF4360ED20(a1, 471, v60);
        }
        v11 = new Object[3];
        v11[0] = self.l;
        v16 = Long.valueOf();
        v11[1] = v16;
        v17 = Long.valueOf();
        v11[2] = v17;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef431696e0  (()V)
    // lift confidence: medium
    public void F() {
            long v10;
            long v15;
            long v16;
            long v24;
            long v29;
            long v30;
            long v35;
            long v39;
            long v43;
            long v47;
            int v49;
            long v52;
            long v56;
            long v60;
            long v64;
            int v66;
            long v76;
            long v78;
            long v85;
            long v94;
            long v101;
            long v103;
            long v109;
            long v111;
            long v115;
            long v119;
            long v123;
            int v125;
            long v130;
            long v132;
            long v138;
            long v146;
            long v149;
            long v158;
            long v160;
            long v166;
            long v170;
            long v173;
            long v178;
            long v184;
            long v187;
            long v196;
            long v198;
            long v204;
            long v206;
            long v208;
            long v214;
            long v223;
            long v231;
            long v233;
            long v237;
            long v240;
            long v242;
            long v249;
            long v258;
            long v265;
            long v267;
            long v273;
            long v285;
            long v286;
            long v288;

        if (((int)(NativeSupport.raw(472, v285))) == 0) {
            v130 = Object.lookup();
            return;
            v132 = new Class[3];
            v132[0] = MethodHandles.Lookup.class;
            v132[1] = String.class;
            v132[2] = MethodType.class;
            v138 = MethodType.methodType();
            return;
            v130.findStatic();
            v146 = new Class[3];
            v149 = env;
            NativeSupport.raw(a1, v146, 0, Object.class);
            v146[1] = Long.TYPE;
            v146[2] = Long.TYPE;
            v158 = MethodType.methodType();
            v160 = new Object[3];
            v160[0] = v130;
            v160[1] = "\u00fa";
            v160[2] = v158;
            v285 = InternalUtil.invokeMethodHandle();
            v285 = InternalUtil.spreadOf();
            v166 = NewGlobalRef(v285);
            v285 = sub_46EF4360ED20(a1, 472, v166);
        }
        v10 = new Object[3];
        v10[0] = self.m;
        v15 = Long.valueOf();
        v10[1] = v15;
        v16 = Long.valueOf();
        v10[2] = v16;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(473, v285))) == 0) {
            v286 = Object.lookup();
            return;
            v170 = new Class[3];
            v173 = env;
            NativeSupport.raw(a1, v170, 0, MethodHandles.Lookup.class);
            v170[1] = String.class;
            v170[2] = MethodType.class;
            v178 = MethodType.methodType();
            return;
            v288 = v286.findStatic();
            v184 = new Class[3];
            v187 = env;
            NativeSupport.raw(a1, v184, 0, Object.class);
            v184[1] = Long.TYPE;
            v184[2] = Long.TYPE;
            v196 = MethodType.methodType();
            v198 = new Object[3];
            v198[0] = v286;
            v198[1] = "\u00fa";
            v198[2] = v196;
            v285 = InternalUtil.invokeMethodHandle();
            v285 = InternalUtil.spreadOf();
            v204 = NewGlobalRef(v285);
            v285 = sub_46EF4360ED20(a1, 473, v204);
        }
        v24 = new Object[3];
        v24[0] = self.b;
        v29 = Long.valueOf();
        v24[1] = v29;
        v30 = Long.valueOf();
        v24[2] = v30;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(475, v285))) == 0) {
            v206 = Object.lookup();
            return;
            v208 = new Class[3];
            v208[0] = MethodHandles.Lookup.class;
            v208[1] = String.class;
            v208[2] = MethodType.class;
            v214 = MethodType.methodType();
            return;
            v206.findStatic();
            v223 = new Class[2];
            v223[0] = Integer.TYPE;
            v223[1] = Long.TYPE;
            v231 = MethodType.methodType();
            v233 = new Object[3];
            v233[0] = v206;
            v233[1] = "k";
            v233[2] = v231;
            v285 = InternalUtil.invokeMethodHandle();
            v285 = InternalUtil.spreadOf();
            v237 = NewGlobalRef(v285);
            v285 = sub_46EF4360ED20(a1, 475, v237);
        }
        v35 = new Object[2];
        v39 = Integer.valueOf();
        v35[0] = v39;
        v43 = Long.valueOf();
        v35[1] = v43;
        v47 = InternalUtil.invokeSpread();
        v49 = v47.intValue();
        self.L = v49;
        if (((int)(NativeSupport.raw(476, v285))) == 0) {
            v240 = Object.lookup();
            return;
            v242 = new Class[3];
            v242[0] = MethodHandles.Lookup.class;
            v242[1] = String.class;
            v242[2] = MethodType.class;
            v249 = MethodType.methodType();
            return;
            v286 = v240.findStatic();
            v258 = new Class[2];
            v258[0] = Integer.TYPE;
            v258[1] = Long.TYPE;
            v265 = MethodType.methodType();
            v267 = new Object[3];
            v267[0] = v240;
            v267[1] = "k";
            v267[2] = v265;
            v285 = InternalUtil.invokeMethodHandle();
            v285 = InternalUtil.spreadOf();
            v273 = NewGlobalRef(v285);
            v285 = sub_46EF4360ED20(a1, 476, v273);
        }
        v52 = new Object[2];
        v56 = Integer.valueOf();
        v52[0] = v56;
        v60 = Long.valueOf();
        v52[1] = v60;
        v64 = InternalUtil.invokeSpread();
        v66 = v64.intValue();
        self.S = v66;
        if (self.f != 0) {
            self.f.clear();
            self.i = 0;
            if (((int)(NativeSupport.raw(478, v285))) == 0) {
                v76 = Object.lookup();
                return;
                v78 = new Class[3];
                v78[0] = MethodHandles.Lookup.class;
                v78[1] = String.class;
                v78[2] = MethodType.class;
                v85 = MethodType.methodType();
                return;
                v286 = v76.findStatic();
                v94 = new Class[2];
                v94[0] = Integer.TYPE;
                v94[1] = Long.TYPE;
                v101 = MethodType.methodType();
                v103 = new Object[3];
                v103[0] = v76;
                v103[1] = "k";
                v103[2] = v101;
                v285 = InternalUtil.invokeMethodHandle();
                v285 = InternalUtil.spreadOf();
                v109 = NewGlobalRef(v285);
                v285 = sub_46EF4360ED20(a1, 478, v109);
            }
            v111 = new Object[2];
            v115 = Integer.valueOf();
            v111[0] = v115;
            v119 = Long.valueOf();
            v111[1] = v119;
            v123 = InternalUtil.invokeSpread();
            v125 = v123.intValue();
            self.U = v125;
        }
    }

    // native EA: 0x46ef4316cae0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void f(Object[] arg0) {
            byte v13;
            long v24;
            long v26;
            long v31;
            long v32;
            long v36;
            int v40;
            long v45;
            long v47;
            long v54;
            long v59;
            long v68;
            long v70;
            long v76;
            long v78;
            long v83;
            long v84;
            long v88;
            long v91;
            long v93;
            long v100;
            long v105;
            long v114;
            long v116;
            long v120;
            long v122;
            long v127;
            long v128;
            long v132;
            long v136;
            long v138;
            long v139;
            long v146;
            long v148;
            long v154;
            long v156;
            long v157;
            long v162;
            long v165;
            long v167;
            long v173;
            long v175;
            long v176;
            long v182;
            long v183;
            long v187;
            int v195;
            int v201;
            long v203;
            long v205;
            long v212;
            long v221;
            long v228;
            long v230;
            long v236;
            long v238;
            long v242;
            long v246;
            long v250;
            byte v255;
            int v274;
            int v282;
            long v288;
            long v291;
            long v305;
            long v308;
            long v317;
            long v319;
            long v325;
            long v327;
            long v333;
            long v334;
            long v338;
            long v349;
            long v351;
            long v354;
            long v360;
            long v363;
            long v369;
            long v372;
            long v374;
            long v380;
            long v382;
            long v383;
            long v384;
            long v386;
            long v388;
            long v390;
            long v395;
            long v396;
            long v400;
            long v403;
            long v405;
            long v412;
            long v417;
            long v426;
            long v428;
            long v434;
            long v439;
            long v440;
            long v442;
            byte v444;
            long v448;
            long v449;
            long v455;
            long v456;
            long v460;
            long v462;
            long v463;
            long v465;
            long v472;
            long v474;
            long v480;
            long v481;
            long v486;
            long v488;
            long v491;
            long v493;
            long v499;
            long v502;
            long v507;
            long v508;
            long v512;
            long v514;
            long v516;
            long v523;
            long v528;
            long v537;
            long v539;
            long v545;
            long v549;
            long v550;
            long v554;
            long v555;
            long v561;
            long v562;
            long v566;
            long v568;
            long v569;
            byte v570;
            long v572;
            long v579;
            long v581;
            long v587;
            long v588;
            long v593;
            long v595;
            long v598;
            long v600;
            long v606;
            long v609;
            long v614;
            long v615;
            long v619;
            long v621;
            long v623;
            long v630;
            long v635;
            long v644;
            long v646;
            long v652;
            long v654;
            long v657;
            long v659;
            long v661;
            long v670;
            long v673;
            long v679;
            long v680;
            long v681;
            long v682;
            long v683;
            long v684;
            long v686;
            long v691;
            long v692;
            long v695;
            long v696;
            long v705;

        v682 = 1;
        if (arg0 == 0) {
            // goto LABEL_391;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_392;
        }
        if (Long.class == 0) {
            // goto LABEL_394;
        }
        v13 = arg0[1] instanceof Long;
        if (v13 == 0) {
            // label LABEL_339:
            // label LABEL_340:
            // goto LABEL_392;
        }
        if (Long.class == 0) {
            // goto LABEL_394;
        }
        if (self.longValue == 0) {
            // goto LABEL_394;
        }
        if (arg0[1] == 0) {
            // goto LABEL_391;
        }
        v681 = arg0[1].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_394;
        }
        v682 = 0;
        if (arg0 == 0) {
            // goto LABEL_391;
        }
        if ((((int)v682) >= arg0.length) || ((v682 & 0x80000000) != 0)) {
            // goto LABEL_3;
        }
        v681 = arg0[v682];
        if (CJT.class == 0) {
            // goto LABEL_394;
        }
        if ((v681 instanceof CJT) == 0) {
            // label LABEL_341:
            // goto LABEL_340;
        }
        if (zi.class == 0) {
            // goto LABEL_394;
        }
        if (zi.e == 0) {
            // goto LABEL_394;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_394;
        }
        v24 = zi.e ^ v681;
        if (((int)(NativeSupport.raw(480, v679))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_394;
            }
            if (lookup == 0) {
                // goto LABEL_394;
            }
            v349 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_394;
            }
            // goto LABEL_394;
            if (Class.class == 0) {
                // goto LABEL_394;
            }
            v351 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_394;
            }
            v354 = env;
            NativeSupport.raw(a1, v351, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_394;
            }
            v351[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_394;
            }
            v351[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_394;
            }
            v360 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_394;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_394;
            }
            if (self.findStatic == 0) {
                // goto LABEL_394;
            }
            v686 = v349.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_394;
            }
            // goto LABEL_394;
            if (Class.class == 0) {
                // goto LABEL_394;
            }
            v363 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_394;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_394;
            }
            v369 = GetStaticObjectField(Long.class);
            v363[0] = v369;
            v363[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_394;
            }
            v372 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_394;
            }
            if (Object.class == 0) {
                // goto LABEL_394;
            }
            v374 = new Object[3];
            v374[0] = v349;
            v374[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v374[2] = v372;
            if (InternalUtil.class == 0) {
                // goto LABEL_394;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_394;
            }
            v679 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_394;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_394;
            }
            v679 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_394;
            }
            v380 = NewGlobalRef(v679);
            v679 = sub_46EF4360ED20(a1, 480, v380);
        }
        if (Object.class == 0) {
            // goto LABEL_394;
        }
        v26 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_394;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_394;
        }
        v31 = Long.valueOf();
        v26[0] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_394;
        }
        v32 = Long.valueOf();
        v26[1] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_394;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_394;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_394;
        }
        v36 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_394;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_394;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_394;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_394;
            }
        }
        if (zi.class == 0) {
            // goto LABEL_394;
        }
        if (self.f == 0) {
            // goto LABEL_394;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_394;
        }
        if (List.class == 0) {
            // goto LABEL_394;
        }
        if (self.clear == 0) {
            // goto LABEL_394;
        }
        if (self.f == 0) {
            // goto LABEL_391;
        }
        self.f.clear();
        if (NativeSupport.hasException()) {
            // goto LABEL_394;
        }
        v705 = v24 ^ 0x5B32A4E3A317336B;
        v40 = -(v24 != 1);
        if (v24 >= 2) {
        }
        // label LABEL_39:
        while (1) {
            v696 = 0;
            v692 = 0;
            v680 = 0;
            if (((int)(NativeSupport.raw(481, v679))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_394;
                }
                if (lookup == 0) {
                    // goto LABEL_394;
                }
                v45 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_394;
                }
                // goto LABEL_394;
                if (Class.class == 0) {
                    // goto LABEL_394;
                }
                v47 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_394;
                }
                v47[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_394;
                }
                v47[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_394;
                }
                v47[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_394;
                }
                v54 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_394;
                }
                // goto LABEL_394;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_394;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_394;
                }
                v45.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_394;
                }
                // goto LABEL_394;
                if (Class.class == 0) {
                    // goto LABEL_394;
                }
                v59 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_394;
                }
                v59[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_394;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_394;
                }
                v59[1] = Long.TYPE;
                v59[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_394;
                }
                v68 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_394;
                }
                if (Object.class == 0) {
                    // goto LABEL_394;
                }
                v70 = new Object[3];
                v70[0] = v45;
                v70[1] = "\u00fa";
                v70[2] = v68;
                if (InternalUtil.class == 0) {
                    // goto LABEL_394;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_394;
                }
                v679 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_394;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_394;
                }
                v679 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_394;
                }
                v76 = NewGlobalRef(v679);
                v679 = sub_46EF4360ED20(a1, 481, v76);
            }
            if (Object.class == 0) {
                // goto LABEL_394;
            }
            v78 = new Object[3];
            v78[0] = v681;
            if (Long.class == 0) {
                // goto LABEL_394;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_394;
            }
            v83 = Long.valueOf();
            v78[1] = v83;
            if (NativeSupport.hasException()) {
                // goto LABEL_394;
            }
            v84 = Long.valueOf();
            v78[2] = v84;
            if (NativeSupport.hasException()) {
                // goto LABEL_394;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_394;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_394;
            }
            v88 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_394;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_394;
            }
            if (List.class == 0) {
                // goto LABEL_394;
            }
            if (self.size == 0) {
                // goto LABEL_394;
            }
            if (v88 == 0) {
                // goto LABEL_391;
            }
            v681 = v88.size();
            if ((NativeSupport.hasException()) || (((int)v680) >= ((int)v681))) {
                // goto LABEL_394;
            }
            if (((int)(NativeSupport.raw(482, v679))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_394;
                }
                if (lookup == 0) {
                    // goto LABEL_394;
                }
                v91 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_394;
                }
                // goto LABEL_394;
                if (Class.class == 0) {
                    // goto LABEL_394;
                }
                v93 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_394;
                }
                v93[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_394;
                }
                v93[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_394;
                }
                v93[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_394;
                }
                v100 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_394;
                }
                // goto LABEL_394;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_394;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_394;
                }
                v695 = v91.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_394;
                }
                // goto LABEL_394;
                if (Class.class == 0) {
                    // goto LABEL_394;
                }
                v105 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_394;
                }
                v105[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_394;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_394;
                }
                v105[1] = Long.TYPE;
                v105[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_394;
                }
                v114 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_394;
                }
                if (Object.class == 0) {
                    // goto LABEL_394;
                }
                v116 = new Object[3];
                v116[0] = v91;
                v116[1] = "\u00fa";
                v116[2] = v114;
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_394;
                }
                v679 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_394;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_394;
                }
                v679 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_394;
                }
                v120 = NewGlobalRef(v679);
                v679 = sub_46EF4360ED20(a1, 482, v120);
            }
            if (Object.class == 0) {
                // goto LABEL_394;
            }
            v122 = new Object[3];
            v122[0] = v681;
            if (Long.class == 0) {
                // goto LABEL_394;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_394;
            }
            v127 = Long.valueOf();
            v122[1] = v127;
            if (NativeSupport.hasException()) {
                // goto LABEL_394;
            }
            v128 = Long.valueOf();
            v122[2] = v128;
            if (NativeSupport.hasException()) {
                // goto LABEL_394;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_394;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_394;
            }
            v132 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_394;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_394;
            }
            v681 = v692;
            if (List.class == 0) {
                // goto LABEL_394;
            }
            if (self.get == 0) {
                // goto LABEL_394;
            }
            if (v132 == 0) {
                // goto LABEL_391;
            }
            v680 = v132.get(v681);
            if (NativeSupport.hasException()) {
                // goto LABEL_394;
            }
            if (Pg.class == 0) {
                // goto LABEL_394;
            }
            if ((v680 instanceof Pg) == 0) {
                // goto LABEL_341;
            }
            if (((int)(NativeSupport.raw(484, v679))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_371;
                }
                if (lookup == 0) {
                    // goto LABEL_371;
                }
                v136 = Object.lookup();
                // goto LABEL_371;
                v138 = env;
                if (Class.class == 0) {
                    // goto LABEL_376;
                }
                v139 = NativeSupport.raw(a1, 3, Class.class, 0);
                v138 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_376;
                }
                NativeSupport.raw(a1, v139, 0, MethodHandles.Lookup.class);
                v138 = env;
                if (String.class == 0) {
                    // goto LABEL_376;
                }
                NativeSupport.raw(a1, v139, 1, String.class);
                v138 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_376;
                }
                NativeSupport.raw(a1, v139, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_371;
                }
                v146 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_371;
                }
                // goto LABEL_371;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_371;
                }
                v148 = env;
                if (self.findStatic == 0) {
                    v382 = NativeSupport.raw(a1);
                    // label LABEL_377:
                    v388 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_606;
                    }
                    if ((NativeSupport.raw(a1, v382, Pl.class)) == 0) {
                        // goto LABEL_426;
                    }
                    // label LABEL_379:
                    if (((int)(NativeSupport.raw(485, v679))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_394;
                        }
                        if (lookup == 0) {
                            // goto LABEL_394;
                        }
                        v403 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_394;
                        }
                        // goto LABEL_394;
                        if (Class.class == 0) {
                            // goto LABEL_394;
                        }
                        v405 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_394;
                        }
                        v405[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_394;
                        }
                        v405[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_394;
                        }
                        v405[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_394;
                        }
                        v412 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_394;
                        }
                        // goto LABEL_394;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_394;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_394;
                        }
                        v403.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_394;
                        }
                        // goto LABEL_394;
                        if (Class.class == 0) {
                            // goto LABEL_394;
                        }
                        v417 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_394;
                        }
                        v417[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_394;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_394;
                        }
                        v417[1] = Long.TYPE;
                        v417[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_394;
                        }
                        v426 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_394;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_394;
                        }
                        v428 = new Object[3];
                        v428[0] = v403;
                        v428[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                        v428[2] = v426;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_394;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_394;
                        }
                        v679 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_394;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_394;
                        }
                        v679 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_394;
                        }
                        v434 = NewGlobalRef(v679);
                        v679 = sub_46EF4360ED20(a1, 485, v434);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_394;
                    }
                    v390 = new Object[3];
                    v390[0] = v382;
                    if (Long.class == 0) {
                        // goto LABEL_394;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_394;
                    }
                    v395 = Long.valueOf();
                    v390[1] = v395;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_394;
                    }
                    v396 = Long.valueOf();
                    v390[2] = v396;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_394;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_394;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_394;
                    }
                    v400 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_394;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_394;
                    }
                    if (v400 != 0) {
                        // goto LABEL_390;
                    }
                    // label LABEL_391:
                    // label LABEL_392:
                    if (NullPointerException.class == 0) {
                        // goto LABEL_394;
                    }
                    // label LABEL_393:
                    // goto LABEL_394;
                }
                NativeSupport.raw(a1, "f");
                v136.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_371;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_371;
                }
                v154 = env;
                if (Boolean.TYPE == 0) {
                    // goto LABEL_428;
                }
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v138 = env;
                // label LABEL_376:
                v382 = NativeSupport.raw(a1);
                // goto LABEL_377;
                NativeSupport.raw(a1, v156, 0, v157);
                if (Long.class == 0) {
                    // goto LABEL_371;
                }
                v154 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_428:
                    v382 = NativeSupport.raw(a1);
                    // goto LABEL_377;
                }
                v162 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v156[1] = v162;
                v156[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_371;
                }
                v165 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_371;
                }
                v138 = env;
                if (Object.class == 0) {
                    // goto LABEL_376;
                }
                v167 = NativeSupport.raw(a1, 3, Object.class, 0, v156, v146);
                v167[0] = v136;
                v167[1] = "\u00fa";
                v167[2] = v165;
                // label LABEL_371:
                v382 = NativeSupport.exceptionOccurred();
                // goto LABEL_377;
                v173 = NewGlobalRef(v679);
                v679 = sub_46EF4360ED20(a1, 484, v173);
            }
            v175 = env;
            if (Object.class == 0) {
                v383 = NativeSupport.raw(a1);
                // goto LABEL_373;
            }
            v176 = NativeSupport.raw(a1, 3, Object.class, 0);
            v176[0] = v400;
            if (Long.class == 0) {
                // goto LABEL_372;
            }
            if (Long.class == 0) {
                // goto LABEL_372;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_372;
            }
            v182 = Long.valueOf();
            v176[1] = v182;
            if (NativeSupport.hasException()) {
                // goto LABEL_371;
            }
            v183 = Long.valueOf();
            v176[2] = v183;
            if (NativeSupport.hasException()) {
                // goto LABEL_371;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_372;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_372;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_372;
            }
            v187 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_371;
            }
            // label LABEL_372:
            v383 = NativeSupport.exceptionOccurred();
            // label LABEL_373:
            v386 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_426;
            }
            if ((NativeSupport.raw(a1, v383, Pl.class)) == 0) {
                // goto LABEL_426;
            }
            // goto LABEL_379;
            v680 = (int)(v187.method());
            if (NativeSupport.hasException()) {
                // goto LABEL_371;
            }
            if ((((int)v680) == 0) || (v36 == 0)) {
                break;
            }
            // label LABEL_172:
            v195 = v692 + 1;
            // label LABEL_173:
            if (v36 == 0) {
                // goto LABEL_394;
            }
            // label LABEL_174:
            v201 = v696 + 1;
            if (v201 >= 0x100) {
                // goto LABEL_39;
            }
        }
        if (((int)(NativeSupport.raw(487, v679))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_394;
            }
            if (lookup == 0) {
                // goto LABEL_394;
            }
            v203 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_394;
            }
            // goto LABEL_394;
            if (Class.class == 0) {
                // goto LABEL_394;
            }
            v205 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_394;
            }
            v205[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_394;
            }
            v205[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_394;
            }
            v205[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_394;
            }
            v212 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_394;
            }
            // goto LABEL_394;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_394;
            }
            if (self.findStatic == 0) {
                // goto LABEL_394;
            }
            v203.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_394;
            }
            if (Integer.class == 0) {
                // goto LABEL_394;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_394;
            }
            if (Class.class == 0) {
                // goto LABEL_394;
            }
            v221 = new Class[2];
            v221[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_394;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_394;
            }
            v221[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_394;
            }
            v228 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_394;
            }
            if (Object.class == 0) {
                // goto LABEL_394;
            }
            v230 = new Object[3];
            v230[0] = v203;
            v230[1] = "k";
            v230[2] = v228;
            if (InternalUtil.class == 0) {
                // goto LABEL_394;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_394;
            }
            v679 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_394;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_394;
            }
            v679 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_394;
            }
            v236 = NewGlobalRef(v679);
            v679 = sub_46EF4360ED20(a1, 487, v236);
        }
        if (Object.class == 0) {
            // goto LABEL_394;
        }
        v238 = new Object[2];
        if (Integer.class == 0) {
            // goto LABEL_394;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_394;
        }
        v242 = Integer.valueOf();
        v238[0] = v242;
        if (NativeSupport.hasException()) {
            // goto LABEL_394;
        }
        if (Long.class == 0) {
            // goto LABEL_394;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_394;
        }
        v246 = Long.valueOf();
        v238[1] = v246;
        if (NativeSupport.hasException()) {
            // goto LABEL_394;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_394;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_394;
        }
        v250 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_394;
        }
        if (Integer.class == 0) {
            // goto LABEL_394;
        }
        if (self.intValue == 0) {
            // goto LABEL_394;
        }
        v680 = v250.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_394;
        }
        v681 = 2;
        if (arg0 == 0) {
            // goto LABEL_391;
        }
        if ((((int)v681) >= arg0.length) || (((int)v681) < 0)) {
            // goto LABEL_3;
        }
        v680 = arg0[v681];
        if (List.class == 0) {
            // goto LABEL_394;
        }
        v255 = v680 instanceof List;
        if (v255 == 0) {
            // goto LABEL_339;
        }
        if (List.class == 0) {
            // goto LABEL_394;
        }
        if (self.iterator == 0) {
            // goto LABEL_394;
        }
        if (v680 == 0) {
            // goto LABEL_391;
        }
        v680 = v680.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_394;
        }
        if (Iterator.class == 0) {
            // goto LABEL_394;
        }
        while (2) {
            while (1) {
                if (self.hasNext == 0) {
                    // goto LABEL_394;
                }
                if (v680 == 0) {
                    // goto LABEL_391;
                }
                v680 = (int)(v680.hasNext());
                if (NativeSupport.hasException()) {
                    // goto LABEL_394;
                }
                if (((int)v680) == 0) {
                    if (v24 < 0) {
                        // label LABEL_337:
                        // goto LABEL_173;
                    }
                    if (0 != 0) {
                        if (Hg.class == 0) {
                            // goto LABEL_394;
                        }
                        v288 = new Hg();
                        if (v288 == 0) {
                            // goto LABEL_394;
                        }
                        if (((int)(NativeSupport.raw(503, v679))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_394;
                            }
                            if (lookup == 0) {
                                // goto LABEL_394;
                            }
                            v691 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_394;
                            }
                            if (CallSite.class == 0) {
                                // goto LABEL_394;
                            }
                            if (Class.class == 0) {
                                // goto LABEL_394;
                            }
                            v291 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_394;
                            }
                            v291[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_394;
                            }
                            v291[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_394;
                            }
                            v291[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_394;
                            }
                            v686 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_394;
                            }
                            if (zi.class == 0) {
                                // goto LABEL_394;
                            }
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_394;
                            }
                            if (self.findStatic == 0) {
                                // goto LABEL_394;
                            }
                            v696 = v691.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_394;
                            }
                            if (Pg.class == 0) {
                                // goto LABEL_394;
                            }
                            if (Class.class == 0) {
                                // goto LABEL_394;
                            }
                            v305 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_394;
                            }
                            v308 = env;
                            NativeSupport.raw(a1, v305, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_394;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_394;
                            }
                            v305[1] = Long.TYPE;
                            v305[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_394;
                            }
                            v317 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_394;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_394;
                            }
                            v319 = new Object[3];
                            v319[0] = v691;
                            v319[1] = "\u00fa";
                            v319[2] = v317;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_394;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_394;
                            }
                            v679 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_394;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_394;
                            }
                            v679 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_394;
                            }
                            v325 = NewGlobalRef(v679);
                            v679 = sub_46EF4360ED20(a1, 503, v325);
                        }
                        if (Object.class == 0) {
                            // goto LABEL_394;
                        }
                        v327 = new Object[3];
                        v327[0] = v680;
                        if (Long.class == 0) {
                            // goto LABEL_394;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_394;
                        }
                        v333 = Long.valueOf();
                        v327[1] = v333;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_394;
                        }
                        v334 = Long.valueOf();
                        v327[2] = v334;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_394;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_394;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_394;
                        }
                        v338 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_394;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_394;
                        }
                        v683 = v692;
                        if (CF0.class == 0) {
                            // goto LABEL_394;
                        }
                        if (self.u == 0) {
                            // goto LABEL_394;
                        }
                        if (0 != 0) {
                            v684 = 0.u();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_394;
                            }
                            if (Hg.class == 0) {
                                // goto LABEL_394;
                            }
                            if (self. >= init>) {
                                // goto LABEL_394;
                            }
                            if (v288 != 0) {
                                super.<init>(v338);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_394;
                                }
                                if (self == 0) {
                                    if (NullPointerException.class == 0) {
                                        // goto LABEL_394;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_394;
                                    }
                                }
                                if (zi.class == 0) {
                                    // goto LABEL_394;
                                }
                                if (self.f == 0) {
                                    // goto LABEL_394;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_394;
                                }
                                if (List.class == 0) {
                                    // goto LABEL_394;
                                }
                                if (self.add == 0) {
                                    // goto LABEL_394;
                                }
                                if (self.f != 0) {
                                    v680 = self.f.add(v288);
                                    // goto LABEL_172;
                                    // goto LABEL_394;
                                }
                            }
                        }
                        // label LABEL_501:
                        // label LABEL_502:
                        if (NullPointerException.class == 0) {
                            // goto LABEL_394;
                        }
                        // goto LABEL_393;
                    }
                    // goto LABEL_172;
                }
                if (self.next == 0) {
                    // goto LABEL_394;
                }
                if (v680 == 0) {
                    // goto LABEL_501;
                }
                v680 = v680.next();
                if (NativeSupport.hasException()) {
                    // goto LABEL_394;
                }
                if (CF0.class == 0) {
                    // goto LABEL_394;
                }
                if ((v680 instanceof CF0) == 0) {
                    // goto LABEL_502;
                }
                v681 = __PAIR64__((int)(v24 >>> 32), 1);
                if (v24 < 2) {
                    if (v36 != 0) {
                        // goto LABEL_174;
                    }
                    // goto LABEL_394;
                }
                if (v36 == 0) {
                    // goto LABEL_337;
                }
                if (v680 != 0) {
                    break;
                }
                if (v696 >= 0xFF) {
                    // goto LABEL_252;
                }
                // label LABEL_250:
                v274 = v696 + 1;
                // label LABEL_253:
                if (Iterator.class == 0) {
                    // goto LABEL_394;
                }
            }
            if (CF0.class == 0) {
                // goto LABEL_433;
            }
            if (self.P == 0) {
                // goto LABEL_433;
            }
            if (v680 == 0) {
                v439 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_433:
                    v440 = NativeSupport.exceptionOccurred();
                } else {
                    v440 = NativeSupport.raw(a1);
                }
                v442 = env;
                if ((NativeSupport.raw(a1, v440, Pl.class)) == 0) {
                    v444 = v440 instanceof Pl;
                    // goto LABEL_488;
                }
                // label LABEL_439:
                if (((int)(NativeSupport.raw(491, v679))) != 0) {
                    // label LABEL_440:
                    v448 = env;
                    v449 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v449[0] = v440;
                    v455 = Long.valueOf();
                    v449[1] = v455;
                    v456 = Long.valueOf();
                    v449[2] = v456;
                    v460 = InternalUtil.invokeSpread();
                    if (v460 != 0) {
                        Throw();
                        // goto LABEL_456;
                    }
                    v654 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_456;
                    v463 = NativeSupport.raw(a1);
                    // label LABEL_486:
                    v388 = env;
                    v444 = NativeSupport.raw(a1, v463, Pl.class);
                    // label LABEL_488:
                    if (v444 != 0) {
                        // goto LABEL_489;
                    }
                    // label LABEL_426:
                    Throw(v463);
                    // goto LABEL_394;
                    // label LABEL_606:
                    NativeSupport.raw(a1);
                    // goto LABEL_426;
                    // label LABEL_456:
                    v463 = NativeSupport.exceptionOccurred();
                    // goto LABEL_486;
                    // label LABEL_485:
                    v463 = NativeSupport.raw(a1);
                    // goto LABEL_486;
                }
                if (Object.class == 0) {
                    // goto LABEL_456;
                }
                if (lookup == 0) {
                    // goto LABEL_456;
                }
                v462 = Object.lookup();
                // goto LABEL_456;
                v448 = env;
                if (Class.class == 0) {
                    // goto LABEL_485;
                }
                v465 = NativeSupport.raw(a1, 3, Class.class, 0);
                v448 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_485;
                }
                NativeSupport.raw(a1, v465, 0, MethodHandles.Lookup.class);
                v448 = env;
                if (String.class == 0) {
                    // goto LABEL_485;
                }
                NativeSupport.raw(a1, v465, 1, String.class);
                v448 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_485;
                }
                NativeSupport.raw(a1, v465, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_456;
                }
                v472 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_456;
                }
                // goto LABEL_456;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_456;
                }
                v474 = env;
                if (self.findStatic == 0) {
                    v463 = NativeSupport.raw(a1);
                    // goto LABEL_486;
                }
                v670 = NativeSupport.raw(a1, "f");
                v462.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_456;
                }
                v480 = env;
                v481 = NativeSupport.raw(a1, 3, Class.class, 0, v670, v472, MethodHandles.Lookup.class);
                v480 = env;
                NativeSupport.raw(a1, v481, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_484;
                }
                v486 = env;
                if (Long.TYPE == 0) {
                    v499 = NativeSupport.raw(a1);
                    // goto LABEL_642;
                }
                v488 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v481[1] = v488;
                v481[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_484;
                }
                v491 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_484;
                }
                v480 = env;
                v493 = NativeSupport.raw(a1, 3, Object.class, 0, v481);
                v493[0] = v462;
                v493[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                v493[2] = v491;
                v679 = InternalUtil.invokeMethodHandle();
                v679 = InternalUtil.spreadOf();
                v657 = NewGlobalRef(v679);
                v679 = sub_46EF4360ED20(a1, 491, v657);
                // goto LABEL_440;
                // label LABEL_484:
                v499 = NativeSupport.exceptionOccurred();
                // label LABEL_642:
                if ((v499 instanceof Pl) != 0) {
                    // goto LABEL_490;
                }
                // label LABEL_652:
                Throw(v499);
                // goto LABEL_394;
                v499 = NativeSupport.raw(a1);
                // goto LABEL_642;
                // label LABEL_640:
                v384 = NativeSupport.exceptionOccurred();
                // label LABEL_556:
                // goto LABEL_426;
                // label LABEL_555:
                NativeSupport.raw(a1);
                // goto LABEL_556;
            }
            v680 = (int)(v499.P());
            if (((int)v680) != 0) {
                if (CF0.class == 0) {
                    v384 = NativeSupport.exceptionOccurred();
                    v442 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_555;
                    }
                    if ((NativeSupport.raw(a1, v384, Pl.class)) != 0) {
                        // goto LABEL_541;
                    }
                    if ((v384 instanceof Pl) == 0) {
                        // goto LABEL_426;
                    }
                    // goto LABEL_594;
                }
                if (self.n == 0) {
                    // goto LABEL_538;
                }
                if (v680 == 0) {
                    v549 = env;
                    if (NullPointerException.class != 0) {
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_538:
                        v550 = NativeSupport.exceptionOccurred();
                    } else {
                        v550 = NativeSupport.raw(a1);
                    }
                    v442 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_555;
                    }
                    if ((NativeSupport.raw(a1, v550, Pl.class)) == 0) {
                        v570 = v550 instanceof Pl;
                        // goto LABEL_593;
                    }
                    // label LABEL_541:
                    if (((int)(NativeSupport.raw(494, v679))) != 0) {
                        // goto LABEL_542;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_560;
                    }
                    if (lookup == 0) {
                        // goto LABEL_560;
                    }
                    v568 = Object.lookup();
                    // goto LABEL_560;
                    v554 = env;
                    if (Class.class == 0) {
                        // goto LABEL_590;
                    }
                    v572 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v554 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_590;
                    }
                    NativeSupport.raw(a1, v572, 0, MethodHandles.Lookup.class);
                    v554 = env;
                    if (String.class == 0) {
                        // goto LABEL_590;
                    }
                    NativeSupport.raw(a1, v572, 1, String.class);
                    v554 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_590;
                    }
                    NativeSupport.raw(a1, v572, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_560;
                    }
                    v579 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_560;
                    }
                    // goto LABEL_560;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_560;
                    }
                    v581 = env;
                    if (self.findStatic == 0) {
                        v569 = NativeSupport.raw(a1);
                        // goto LABEL_591;
                    }
                    v673 = NativeSupport.raw(a1, "f");
                    v568.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_560;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_640;
                    }
                    v587 = env;
                    if (Class.class == 0) {
                        // goto LABEL_649;
                    }
                    v588 = NativeSupport.raw(a1, 3, Class.class, 0, v673, v579, MethodHandles.Lookup.class);
                    v587 = env;
                    if (Object.class == 0) {
                        // goto LABEL_649;
                    }
                    NativeSupport.raw(a1, v588, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_589;
                    }
                    v593 = env;
                    if (Long.TYPE != 0) {
                        v595 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v588[1] = v595;
                        v588[2] = Long.TYPE;
                        if ((MethodType.class == 0) || (, v598 = MethodType.methodType(), NativeSupport.hasException())) {
                            // label LABEL_589:
                        } else {
                            v587 = env;
                            v600 = NativeSupport.raw(a1, 3, Object.class, 0, v588);
                            v600[0] = v568;
                            v600[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                            v600[2] = v598;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_589;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_589;
                            }
                            v679 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_589;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_589;
                            }
                            v679 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_589;
                            }
                            v661 = NewGlobalRef(v679);
                            v679 = sub_46EF4360ED20(a1, 494, v661);
                            // label LABEL_542:
                            v554 = env;
                            v555 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v555[0] = v550;
                            v561 = Long.valueOf();
                            v555[1] = v561;
                            v562 = Long.valueOf();
                            v555[2] = v562;
                            v566 = InternalUtil.invokeSpread();
                            if (v566 != 0) {
                                Throw();
                                // goto LABEL_560;
                            }
                            v659 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_560;
                            v569 = NativeSupport.raw(a1);
                            // label LABEL_591:
                            v388 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_606;
                            }
                            v570 = NativeSupport.raw(a1, v569, Pl.class);
                            // label LABEL_593:
                            if (v570 == 0) {
                                // goto LABEL_426;
                            }
                            // label LABEL_594:
                            // label LABEL_595:
                            if (((int)(NativeSupport.raw(496, v679))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_394;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_394;
                                }
                                v621 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_394;
                                }
                                // goto LABEL_394;
                                if (Class.class == 0) {
                                    // goto LABEL_394;
                                }
                                v623 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_394;
                                }
                                v623[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    // goto LABEL_394;
                                }
                                v623[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_394;
                                }
                                v623[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_394;
                                }
                                v630 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_394;
                                }
                                // goto LABEL_394;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_394;
                                }
                                if (self.findStatic == 0) {
                                    // goto LABEL_394;
                                }
                                v621.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_394;
                                }
                                // goto LABEL_394;
                                if (Class.class == 0) {
                                    // goto LABEL_394;
                                }
                                v635 = new Class[3];
                                if (Object.class == 0) {
                                    // goto LABEL_394;
                                }
                                v635[0] = Object.class;
                                if (Long.class == 0) {
                                    // goto LABEL_394;
                                }
                                if (Long.TYPE == 0) {
                                    // goto LABEL_394;
                                }
                                v635[1] = Long.TYPE;
                                v635[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_394;
                                }
                                v644 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_394;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_394;
                                }
                                v646 = new Object[3];
                                v646[0] = v621;
                                v646[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                                v646[2] = v644;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_394;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_394;
                                }
                                v679 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_394;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_394;
                                }
                                v679 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_394;
                                }
                                v652 = NewGlobalRef(v679);
                                v679 = sub_46EF4360ED20(a1, 496, v652);
                            }
                            v609 = new Object[3];
                            v609[0] = v569;
                            v614 = Long.valueOf();
                            v609[1] = v614;
                            v615 = Long.valueOf();
                            v609[2] = v615;
                            v619 = InternalUtil.invokeSpread();
                            // goto LABEL_500;
                            // goto LABEL_394;
                            // label LABEL_560:
                            v569 = NativeSupport.exceptionOccurred();
                            // goto LABEL_591;
                            // label LABEL_590:
                            v569 = NativeSupport.raw(a1);
                            // goto LABEL_591;
                            // label LABEL_649:
                            v606 = NativeSupport.raw(a1);
                        }
                    } else {
                        v606 = NativeSupport.raw(a1);
                    }
                    if ((v606 instanceof Pl) == 0) {
                        // goto LABEL_652;
                    }
                    // goto LABEL_595;
                }
                v680 = v606.n(&0x5EF2ABA2E19AA56D);
                if (NativeSupport.hasException()) {
                    // goto LABEL_538;
                }
                if (((int)v680) != 0) {
                    if (CF0.class == 0) {
                        // goto LABEL_394;
                    }
                    if (self.G == 0) {
                        // goto LABEL_394;
                    }
                    if (v680 == 0) {
                        if (NullPointerException.class == 0) {
                            // goto LABEL_394;
                        }
                        // goto LABEL_393;
                    }
                    v680 = v680.G();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_394;
                    }
                    v681 = (int)(((int)(v24 >>> 32)) >>> 32);
                    v681 = 1;
                    if ((0 == 0) || (v681 = __PAIR64__((int)(0 >>> 32), v680), , , ((int)v680) > v680)) {
                    }
        }
                if (v274 >= 0xFF) {
                } else {
                    v282 = v274 + 1;
                }
                if (Iterator.class == 0) {
                    // goto LABEL_394;
                }
                continue;
            }
            if (v282 >= 0xFF) {
                // label LABEL_252:
                // goto LABEL_253;
            }
            // goto LABEL_250;
            break;
        }
        v384 = NativeSupport.exceptionOccurred();
        v442 = env;
        if (Pl.class == 0) {
            // goto LABEL_555;
        }
        if ((NativeSupport.raw(a1, v384, Pl.class)) != 0) {
            // goto LABEL_439;
        }
        if ((v384 instanceof Pl) == 0) {
            // goto LABEL_426;
        }
        // label LABEL_489:
        // label LABEL_490:
        if (((int)(NativeSupport.raw(493, v679))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_394;
            }
            if (lookup == 0) {
                // goto LABEL_394;
            }
            v514 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_394;
            }
            // goto LABEL_394;
            if (Class.class == 0) {
                // goto LABEL_394;
            }
            v516 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_394;
            }
            v516[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_394;
            }
            v516[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_394;
            }
            v516[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_394;
            }
            v523 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_394;
            }
            // goto LABEL_394;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_394;
            }
            if (self.findStatic == 0) {
                // goto LABEL_394;
            }
            v514.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_394;
            }
            // goto LABEL_394;
            if (Class.class == 0) {
                // goto LABEL_394;
            }
            v528 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_394;
            }
            v528[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_394;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_394;
            }
            v528[1] = Long.TYPE;
            v528[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_394;
            }
            v537 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_394;
            }
            if (Object.class == 0) {
                // goto LABEL_394;
            }
            v539 = new Object[3];
            v539[0] = v514;
            v539[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v539[2] = v537;
            if (InternalUtil.class == 0) {
                // goto LABEL_394;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_394;
            }
            v679 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_394;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_394;
            }
            v679 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_394;
            }
            v545 = NewGlobalRef(v679);
            v679 = sub_46EF4360ED20(a1, 493, v545);
        }
        v502 = new Object[3];
        v502[0] = v384;
        v507 = Long.valueOf();
        v502[1] = v507;
        v508 = Long.valueOf();
        v502[2] = v508;
        v512 = InternalUtil.invokeSpread();
        // label LABEL_500:
        if (v512 == 0) {
            // goto LABEL_501;
        }
        // label LABEL_390:
        Throw();
        // label LABEL_394:
        if (0 != 0) {
            PopLocalFrame(0, MethodType.methodType, v691);
        }
    }

    // native EA: 0x46ef43174690  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private int m(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x2, CallObjectMethodA x2, CallStaticObjectMethodA x2, ExceptionCheck x239, ExceptionClear x32, ExceptionOccurred x75, GetArrayLength x3, GetObjectArrayElement x3, GetStaticLongField x1, GetStaticObjectField x53, IsInstanceOf x31, NewGlobalRef x23, NewObjectArray x92, NewStringUTF x46, PopLocalFrame x2, SetObjectArrayElement x264, Throw x13, ThrowNew x10
        // no recoverable value in 0-byte assembly body; defaulted
        return 0;
    }

    // native EA: 0x46ef431833f0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void P(Object[] arg0) {
            byte v12;
            long v15;
            long v19;
            long v20;
            long v25;
            long v28;
            long v32;
            long v36;
            long v40;
            long v45;
            long v50;
            long v51;
            long v57;
            long v59;
            long v65;
            long v73;
            long v82;
            long v84;
            long v90;
            long v92;
            long v97;
            long v98;
            long v105;
            long v107;
            long v113;
            long v121;
            long v130;
            long v132;
            long v138;
            long v140;
            long v145;
            long v146;
            long v158;
            long v160;
            long v163;
            long v168;
            long v178;
            long v183;
            long v185;
            long v191;
            long v195;
            long v197;
            long v203;
            long v211;
            long v214;
            long v223;
            long v225;
            long v231;
            long v239;
            long v240;
            long v243;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_5;
        }
        if ((arg0[1] instanceof Tc) == 0) {
            // label LABEL_170:
            // label LABEL_5:
            return;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v12 = arg0[0] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_170;
        }
        if (arg0[0] == 0) {
            // goto LABEL_172;
        }
        v15 = arg0[0].longValue();
        v19 = zi.e ^ v15;
        v20 = (zi.e ^ v15) ^ 0x21C3408FFF93;
        return;
        v25 = Long.valueOf(v20);
        v20[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_172;
        }
        self.a(v20);
        if (((int)(NativeSupport.raw(556, v239))) == 0) {
            v158 = Object.lookup();
            return;
            v160 = new Class[3];
            v163 = env;
            NativeSupport.raw(a1, v160, 0, MethodHandles.Lookup.class);
            v160[1] = String.class;
            v160[2] = MethodType.class;
            v168 = MethodType.methodType();
            v158.findStatic();
            v178 = new Class[2];
            v178[0] = Integer.TYPE;
            v178[1] = Long.TYPE;
            v183 = MethodType.methodType();
            v185 = new Object[3];
            v185[0] = v158;
            v185[1] = "k";
            v185[2] = v183;
            v239 = InternalUtil.invokeMethodHandle();
            v239 = InternalUtil.spreadOf();
            v191 = NewGlobalRef(v239);
            v239 = sub_46EF4360ED20(a1, 556, v191);
        }
        v28 = new Object[2];
        v32 = Integer.valueOf();
        v28[0] = v32;
        v36 = Long.valueOf();
        v28[1] = v36;
        v40 = InternalUtil.invokeSpread();
        self.L = LOBYTE(v40.intValue());
        if (((int)(NativeSupport.raw(557, v239))) == 0) {
            v195 = Object.lookup();
            return;
            v197 = new Class[3];
            v197[0] = MethodHandles.Lookup.class;
            v197[1] = String.class;
            v197[2] = MethodType.class;
            v203 = MethodType.methodType();
            return;
            v195.findStatic();
            v211 = new Class[3];
            v214 = env;
            NativeSupport.raw(a1, v211, 0, Object.class);
            v211[1] = Long.TYPE;
            v211[2] = Long.TYPE;
            v223 = MethodType.methodType();
            v225 = new Object[3];
            v225[0] = v195;
            v225[1] = "\u00fa";
            v225[2] = v223;
            v239 = InternalUtil.invokeMethodHandle();
            v239 = InternalUtil.spreadOf();
            v231 = NewGlobalRef(v239);
            v239 = sub_46EF4360ED20(a1, 557, v231);
        }
        v45 = new Object[3];
        v45[0] = self.l;
        v50 = Long.valueOf();
        v45[1] = v50;
        v51 = Long.valueOf();
        v45[2] = v51;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(558, v239))) == 0) {
            v57 = Object.lookup();
            return;
            v59 = new Class[3];
            v59[0] = MethodHandles.Lookup.class;
            v59[1] = String.class;
            v59[2] = MethodType.class;
            v65 = MethodType.methodType();
            return;
            v243 = v57.findStatic();
            v73 = new Class[3];
            v73[0] = Object.class;
            v73[1] = Long.TYPE;
            v73[2] = Long.TYPE;
            v82 = MethodType.methodType();
            v84 = new Object[3];
            v84[0] = v57;
            v84[1] = "\u00fa";
            v84[2] = v82;
            v239 = InternalUtil.invokeMethodHandle();
            v239 = InternalUtil.spreadOf();
            v90 = NewGlobalRef(v239);
            v239 = sub_46EF4360ED20(a1, 558, v90);
        }
        v92 = new Object[3];
        v92[0] = self.m;
        v97 = Long.valueOf();
        v92[1] = v97;
        v98 = Long.valueOf();
        v92[2] = v98;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(559, v239))) == 0) {
            v105 = Object.lookup();
            return;
            v107 = new Class[3];
            v107[0] = MethodHandles.Lookup.class;
            v107[1] = String.class;
            v107[2] = MethodType.class;
            v113 = MethodType.methodType();
            return;
            v243 = v105.findStatic();
            v121 = new Class[3];
            v121[0] = Object.class;
            v121[1] = Long.TYPE;
            v121[2] = Long.TYPE;
            v130 = MethodType.methodType();
            v132 = new Object[3];
            v132[0] = v105;
            v132[1] = "\u00fa";
            v132[2] = v130;
            v239 = InternalUtil.invokeMethodHandle();
            v239 = InternalUtil.spreadOf();
            v138 = NewGlobalRef(v239);
            v239 = sub_46EF4360ED20(a1, 559, v138);
        }
        v140 = new Object[3];
        v140[0] = self.b;
        v145 = Long.valueOf();
        v140[1] = v145;
        v146 = Long.valueOf();
        v140[2] = v146;
        InternalUtil.invokeSpread();
        if (self.f != 0) {
            self.f.clear();
            if (arg0[1] != 0) {
                v240 = arg0[1].D();
                if (arg0[1] != 0) {
                    if (v240 != 0) {
                        v240.N(arg0[1].Q());
                        return;
                    }
                }
            }
        }
        // label LABEL_172:
    }

    // native EA: 0x46ef43186380  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private String Z(Object[] arg0) {
            byte v17;
            long v20;
            long v24;
            long v33;
            long v36;
            long v41;
            long v42;
            long v46;
            long v62;
            long v70;
            long v73;
            long v75;
            long v77;
            long v80;
            long v88;
            long v94;
            long v98;
            long v104;
            long v108;
            long v111;
            long v113;
            long v119;
            long v124;
            long v134;
            long v136;
            long v140;
            long v142;
            long v146;
            long v150;
            long v154;
            long v157;
            long v159;
            long v166;
            long v171;
            long v181;
            long v183;
            long v187;
            long v189;
            long v193;
            long v197;
            long v201;
            long v206;
            long v209;
            long v214;
            long v224;
            long v227;
            long v234;
            long v236;
            long v242;
            long v243;
            long v245;
            long v252;
            long v253;
            long v254;
            long v256;
            long v257;
            long v258;
            long v259;
            long v260;
            long v261;

        if (arg0 == 0) {
            // goto LABEL_203;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_206;
        }
        if ((arg0[0] instanceof String) == 0) {
            // goto LABEL_204;
        }
        if (arg0.length <= 3) {
            // goto LABEL_6;
        }
        if ((arg0[3] instanceof Pg) == 0) {
            // goto LABEL_204;
        }
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        if ((arg0[1] instanceof Hg) == 0) {
            // label LABEL_204:
            // label LABEL_205:
            // label LABEL_206:
            return null;
        }
        if (arg0.length <= 2) {
            // goto LABEL_6;
        }
        v17 = arg0[2] instanceof Long;
        if (v17 == 0) {
            // goto LABEL_205;
        }
        if (arg0[2] == 0) {
            // goto LABEL_203;
        }
        v20 = arg0[2].longValue();
        v24 = zi.e ^ v20;
        return null;
        v256 = 2;
        if (arg0[3] == 0) {
            // goto LABEL_203;
        }
        arg0[3][0] = /*value unresolved*/ null;
        if (arg0[0] == 0) {
            // goto LABEL_203;
        }
        arg0[0][0] = /*value unresolved*/ null;
        v33 = Long.valueOf(v24 ^ 0x752752B03199);
        // [invalid target] v24 ^ 0x752752B03199[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_203;
        }
        v254 = self.R(v24 ^ 0x752752B03199);
        v261 = (int)v254;
        if (((int)(NativeSupport.raw(603, v252))) == 0) {
            v253 = Object.lookup();
            return null;
            v206 = new Class[3];
            v209 = env;
            NativeSupport.raw(a1, v206, 0, MethodHandles.Lookup.class);
            v206[1] = String.class;
            v206[2] = MethodType.class;
            v214 = MethodType.methodType();
            v253 = v253.findStatic();
            v224 = new Class[3];
            v227 = env;
            NativeSupport.raw(a1, v224, 0, Object.class);
            v224[1] = Long.TYPE;
            v224[2] = Long.TYPE;
            v234 = MethodType.methodType();
            v236 = new Object[3];
            v236[0] = v253;
            v236[1] = "\u00fa";
            v236[2] = v234;
            v252 = InternalUtil.invokeMethodHandle();
            v252 = InternalUtil.spreadOf();
            v242 = NewGlobalRef(v252);
            v252 = sub_46EF4360ED20(a1, 603, v242);
        }
        v36 = new Object[3];
        v36[0] = arg0[3];
        v41 = Long.valueOf();
        v36[1] = v41;
        v42 = Long.valueOf();
        v36[2] = v42;
        v46 = InternalUtil.invokeSpread();
        v254 = v46.intValue();
        v254 = String.valueOf(v254);
        if (arg0[1] == 0) {
            // goto LABEL_203;
        }
        v254 = arg0[1].f();
        v254 = String.valueOf(v261);
        if (zi.s == 0) {
            // goto LABEL_203;
        }
        v254 = zi.s.matcher(arg0[0]);
        if (((int)(NativeSupport.raw(604, v252))) == 0) {
            v257 = Object.lookup();
            v62 = new Class[1];
            v62[0] = Object.class;
            v258 = MethodType.methodType();
            return null;
            v70 = new Class[1];
            v73 = env;
            NativeSupport.raw(a1, v70, 0);
            v243 = (int)(((int)(v70 >>> 32)) >>> 32);
            v75 = MethodType.methodType();
            v243 = 6;
            v259 = MethodHandleNatives.linkMethodHandleConstant();
            v77 = new Class[1];
            v77[0] = MatchResult.class;
            v260 = MethodType.methodType();
            return null;
            v80 = new Class[6];
            v80[0] = MethodHandles.Lookup.class;
            v80[1] = String.class;
            v80[2] = MethodType.class;
            v80[3] = MethodType.class;
            v80[4] = MethodHandle.class;
            v80[5] = MethodType.class;
            v88 = MethodType.methodType();
            return null;
            v257 = v257.findStatic();
            return null;
            v245 = new Class[0];
            v94 = MethodType.methodType();
            v98 = new Object[6];
            v98[0] = v257;
            v98[1] = "apply";
            v98[2] = v94;
            v98[3] = v258;
            v98[4] = v259;
            v98[5] = v260;
            v252 = InternalUtil.invokeMethodHandle();
            v252 = InternalUtil.spreadOf();
            v104 = NewGlobalRef(v252);
            v252 = sub_46EF4360ED20(a1, 604, v104);
        }
        new Object[0];
        v108 = InternalUtil.invokeSpread();
        if (v254 == 0) {
            // goto LABEL_203;
        }
        v254 = v254.replaceAll(v108);
        if (((int)(NativeSupport.raw(605, v252))) == 0) {
            v111 = Object.lookup();
            return null;
            v113 = new Class[3];
            v113[0] = MethodHandles.Lookup.class;
            v113[1] = String.class;
            v113[2] = MethodType.class;
            v119 = MethodType.methodType();
            return null;
            v258 = v111.findStatic();
            return null;
            v124 = new Class[2];
            v124[0] = Integer.TYPE;
            v124[1] = Long.TYPE;
            v134 = MethodType.methodType();
            v136 = new Object[3];
            v136[0] = v111;
            v136[1] = "d";
            v136[2] = v134;
            v252 = InternalUtil.invokeMethodHandle();
            v252 = InternalUtil.spreadOf();
            v140 = NewGlobalRef(v252);
            v252 = sub_46EF4360ED20(a1, 605, v140);
        }
        v142 = new Object[2];
        v146 = Integer.valueOf();
        v142[0] = v146;
        v150 = Long.valueOf();
        v142[1] = v150;
        v154 = InternalUtil.invokeSpread();
        if (v254 == 0) {
            // label LABEL_203:
            // goto LABEL_206;
        }
        v254 = v254.replace(v154, v254);
        if (((int)(NativeSupport.raw(606, v252))) == 0) {
            v157 = Object.lookup();
            return null;
            v159 = new Class[3];
            v159[0] = MethodHandles.Lookup.class;
            v159[1] = String.class;
            v159[2] = MethodType.class;
            v166 = MethodType.methodType();
            return null;
            v253 = v157.findStatic();
            return null;
            v171 = new Class[2];
            v171[0] = Integer.TYPE;
            v171[1] = Long.TYPE;
            v181 = MethodType.methodType();
            v183 = new Object[3];
            v183[0] = v157;
            v183[1] = "d";
            v183[2] = v181;
            v252 = InternalUtil.invokeMethodHandle();
            v252 = InternalUtil.spreadOf();
            v187 = NewGlobalRef(v252);
            v252 = sub_46EF4360ED20(a1, 606, v187);
        }
        v189 = new Object[2];
        v193 = Integer.valueOf();
        v189[0] = v193;
        v197 = Long.valueOf();
        v189[1] = v197;
        v201 = InternalUtil.invokeSpread();
        if (v254 != 0) {
            v254 = v254.replace(v201, v254);
            return null;
        }
        // goto LABEL_203;
    }

    // native EA: 0x46ef43189560  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private int R(Object[] arg0) {
            byte v7;
            long v14;
            long v16;
            long v21;
            long v22;
            long v26;
            byte v32;
            long v41;
            long v46;
            long v48;
            long v55;
            long v60;
            long v66;
            long v69;
            long v71;
            long v77;
            long v79;
            long v80;
            long v83;
            long v85;
            long v91;
            long v92;
            long v96;
            long v98;
            long v99;
            long v101;
            long v108;
            long v110;
            long v115;
            long v116;
            long v121;
            long v123;
            long v126;
            long v127;
            long v131;
            long v136;
            long v137;
            long v141;
            long v142;
            long v145;
            long v147;
            long v154;
            long v159;
            long v168;
            long v170;
            long v176;
            long v180;
            long v185;
            long v186;
            long v190;
            long v194;
            long v196;
            long v198;
            long v205;
            long v213;
            long v222;
            long v224;
            long v230;
            long v232;
            long v238;
            long v242;
            long v247;
            long v248;
            long v249;
            long v250;
            long v252;

        v250 = 0;
        if (arg0 == 0) {
            // goto LABEL_135;
        }
        if (arg0.length <= 0) {
            // goto LABEL_183;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_48;
        }
        if (arg0[0] == 0) {
            // label LABEL_135:
            // goto LABEL_184;
        }
        v249 = arg0[0].longValue();
        v14 = zi.e ^ v249;
        if (((int)(NativeSupport.raw(607, v247))) == 0) {
            v46 = Object.lookup();
            return 0;
            v48 = new Class[3];
            v48[0] = MethodHandles.Lookup.class;
            v48[1] = String.class;
            v48[2] = MethodType.class;
            v55 = MethodType.methodType();
            v252 = v46.findStatic();
            return 0;
            v60 = new Class[2];
            v66 = GetStaticObjectField(Long.class);
            v60[0] = v66;
            v60[1] = Long.TYPE;
            v69 = MethodType.methodType();
            v71 = new Object[3];
            v71[0] = v46;
            v71[1] = "i";
            v71[2] = v69;
            v247 = InternalUtil.invokeMethodHandle();
            v247 = InternalUtil.spreadOf();
            v77 = NewGlobalRef(v247);
            v247 = sub_46EF4360ED20(a1, 607, v77);
        }
        v16 = new Object[2];
        v21 = Long.valueOf();
        v16[0] = v21;
        v22 = Long.valueOf();
        v16[1] = v22;
        v26 = InternalUtil.invokeSpread();
        if ((1 >= arg0.length) || (1 < 0)) {
            // goto LABEL_183;
        }
        v32 = arg0[1] instanceof String;
        if (v32 == 0) {
            // label LABEL_48:
            // label LABEL_49:
            // goto LABEL_184;
        }
        if (zi.s == 0) {
            // goto LABEL_135;
        }
        v249 = zi.s.matcher(arg0[1]);
        if (Matcher.class == 0) {
            // goto LABEL_78;
        }
        if (self.find == 0) {
            // goto LABEL_78;
        }
        if (v249 == 0) {
            v79 = env;
            if (NullPointerException.class == 0) {
                v80 = NativeSupport.raw(a1);
                // label LABEL_79:
                v83 = env;
                if (Pl.class == 0) {
                    // goto LABEL_136;
                }
                if ((NativeSupport.raw(a1, v80, Pl.class)) == 0) {
                    // goto LABEL_137;
                }
                if (((int)(NativeSupport.raw(608, v247))) != 0) {
                    // label LABEL_82:
                    v41 = env;
                    v85 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v85[0] = v80;
                    if (Long.class == 0) {
                        // goto LABEL_98;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_98;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_98;
                    }
                    v91 = Long.valueOf();
                    v85[1] = v91;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_98;
                    }
                    v92 = Long.valueOf();
                    v85[2] = v92;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_98;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_98;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_98;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_98;
                    }
                    v96 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_98;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_98;
                    }
                    if (v96 != 0) {
                        Throw();
                        // goto LABEL_98;
                    }
                    // goto LABEL_187;
                    // label LABEL_119:
                    v99 = NativeSupport.raw(a1);
                    // goto LABEL_120;
                }
                if (Object.class == 0) {
                    // goto LABEL_98;
                }
                if (lookup == 0) {
                    // goto LABEL_98;
                }
                v98 = Object.lookup();
                // goto LABEL_98;
                v41 = env;
                if (Class.class == 0) {
                    // goto LABEL_119;
                }
                v101 = NativeSupport.raw(a1, 3, Class.class, 0);
                v41 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_119;
                }
                NativeSupport.raw(a1, v101, 0, MethodHandles.Lookup.class);
                v41 = env;
                if (String.class == 0) {
                    // goto LABEL_119;
                }
                NativeSupport.raw(a1, v101, 1, String.class);
                v41 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_119;
                }
                NativeSupport.raw(a1, v101, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_98;
                }
                v108 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_98;
                }
                // goto LABEL_98;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_98;
                }
                v110 = env;
                if (self.findStatic == 0) {
                    v99 = NativeSupport.raw(a1);
                    // goto LABEL_120;
                }
                v242 = NativeSupport.raw(a1, "f");
                v98.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_98;
                }
                if (Pl.class == 0) {
                    NativeSupport.exceptionOccurred();
                    // goto LABEL_137;
                }
                v115 = env;
                v116 = NativeSupport.raw(a1, 3, Class.class, 0, v242, v108, MethodHandles.Lookup.class, v247);
                v115 = env;
                NativeSupport.raw(a1, v116, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_118;
                }
                v121 = env;
                if (Long.TYPE == 0) {
                    v127 = NativeSupport.raw(a1);
                    // goto LABEL_231;
                }
                v123 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v116[1] = v123;
                v116[2] = Long.TYPE;
                // label LABEL_118:
                // label LABEL_231:
                if ((v127 instanceof Pl) == 0) {
                    v142 = env;
                    // goto LABEL_138;
                }
                // goto LABEL_123;
                v115 = env;
                v232 = NativeSupport.raw(a1, 3, Object.class, 0, v116);
                v232[0] = v98;
                v232[1] = "i";
                v232[2] = v126;
                v247 = InternalUtil.invokeMethodHandle();
                v247 = InternalUtil.spreadOf();
                v238 = NewGlobalRef(v247);
                v247 = sub_46EF4360ED20(a1, 608, v238);
                // goto LABEL_82;
                // goto LABEL_118;
                v127 = NativeSupport.raw(a1);
                // goto LABEL_231;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_78:
            v80 = NativeSupport.exceptionOccurred();
            // goto LABEL_79;
        }
        v248 = (int)(v127.find());
        if (NativeSupport.hasException()) {
            // goto LABEL_78;
        }
        if (v26 == 0) {
            return 0;
        }
        if (((int)v248) != 0) {
            v249 = 1;
            if (Matcher.class == 0) {
                // goto LABEL_98;
            }
            if (self.group == 0) {
                // goto LABEL_98;
            }
            if (v249 != 0) {
                v248 = v249.group(v249);
                v41 = env;
                v248 = NativeSupport.raw(a1, Integer.class, Integer.parseInt, v248);
                return 0;
                // goto LABEL_98;
                // goto LABEL_119;
                // label LABEL_98:
                v99 = NativeSupport.exceptionOccurred();
                // goto LABEL_120;
            }
            // label LABEL_187:
            v194 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_98;
            v99 = NativeSupport.raw(a1);
            // label LABEL_120:
            v83 = env;
            if ((NativeSupport.raw(a1, v99, Pl.class)) != 0) {
                // label LABEL_123:
                if (((int)(NativeSupport.raw(609, v247))) == 0) {
                    v145 = Object.lookup();
                    return 0;
                    v147 = new Class[3];
                    v147[0] = MethodHandles.Lookup.class;
                    v147[1] = String.class;
                    v147[2] = MethodType.class;
                    v154 = MethodType.methodType();
                    return 0;
                    v145.findStatic();
                    return 0;
                    v159 = new Class[3];
                    v159[0] = Object.class;
                    v159[1] = Long.TYPE;
                    v159[2] = Long.TYPE;
                    v168 = MethodType.methodType();
                    v170 = new Object[3];
                    v170[0] = v145;
                    v170[1] = "i";
                    v170[2] = v168;
                    v247 = InternalUtil.invokeMethodHandle();
                    v247 = InternalUtil.spreadOf();
                    v176 = NewGlobalRef(v247);
                    v247 = sub_46EF4360ED20(a1, 609, v176);
                }
                v131 = new Object[3];
                v131[0] = v99;
                v136 = Long.valueOf();
                v131[1] = v136;
                v137 = Long.valueOf();
                v131[2] = v137;
                v141 = InternalUtil.invokeSpread();
                if (v141 != 0) {
                    v142 = env;
                    // label LABEL_138:
                    NativeSupport.raw(a1);
                    return 0;
                }
                // goto LABEL_135;
                return 0;
            }
            // label LABEL_137:
            v142 = env;
            // goto LABEL_138;
            // label LABEL_136:
            NativeSupport.raw(a1);
            // goto LABEL_137;
        }
        v249 = 2;
        if ((((int)v249) >= arg0.length) || (((int)v249) < 0)) {
            // label LABEL_183:
            // label LABEL_184:
            return 0;
        }
        v248 = arg0[v249];
        if ((v248 instanceof Pg) == 0) {
            // goto LABEL_49;
        }
        if (((int)(NativeSupport.raw(610, v247))) == 0) {
            v196 = Object.lookup();
            return 0;
            v198 = new Class[3];
            v198[0] = MethodHandles.Lookup.class;
            v198[1] = String.class;
            v198[2] = MethodType.class;
            v205 = MethodType.methodType();
            return 0;
            v196.findStatic();
            v213 = new Class[3];
            v213[0] = Object.class;
            v213[1] = Long.TYPE;
            v213[2] = Long.TYPE;
            v222 = MethodType.methodType();
            v224 = new Object[3];
            v224[0] = v196;
            v224[1] = "\u00fa";
            v224[2] = v222;
            v247 = InternalUtil.invokeMethodHandle();
            v247 = InternalUtil.spreadOf();
            v230 = NewGlobalRef(v247);
            v247 = sub_46EF4360ED20(a1, 610, v230);
        }
        v180 = new Object[3];
        v180[0] = v248;
        v185 = Long.valueOf();
        v180[1] = v185;
        v186 = Long.valueOf();
        v180[2] = v186;
        v190 = InternalUtil.invokeSpread();
        v248 = v190.intValue();
    }

    // native EA: 0x46ef4318c100  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void t(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v20;
            long v23;
            long v27;
            long v31;
            long v35;
            long v40;
            long v45;
            long v46;
            long v52;
            long v57;
            long v58;
            long v65;
            long v67;
            long v74;
            long v82;
            long v91;
            long v93;
            long v99;
            long v101;
            long v106;
            long v107;
            long v119;
            long v121;
            long v127;
            long v136;
            long v141;
            long v143;
            long v149;
            long v153;
            long v155;
            long v161;
            long v169;
            long v176;
            long v179;
            long v181;
            long v187;
            long v190;
            long v192;
            long v198;
            long v206;
            long v215;
            long v217;
            long v223;
            long v229;
            long v232;
            long v233;

        if (arg0 == 0) {
            // goto LABEL_125;
        }
        if (arg0.length <= 0) {
            // goto LABEL_125;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_125:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_127;
        }
        v11 = arg0[0].longValue();
        v15 = zi.e ^ v11;
        return;
        v20 = Long.valueOf(v15 ^ 0x237A1CC92F5F);
        // [invalid target] v15 ^ 0x237A1CC92F5F[0] = /*value unresolved*/ null;
        self.a(v15 ^ 0x237A1CC92F5F);
        if (((int)(NativeSupport.raw(611, v229))) == 0) {
            v119 = Object.lookup();
            return;
            v121 = new Class[3];
            v121[0] = MethodHandles.Lookup.class;
            v121[1] = String.class;
            v121[2] = MethodType.class;
            v127 = MethodType.methodType();
            return;
            v233 = v119.findStatic();
            v136 = new Class[2];
            v136[0] = Integer.TYPE;
            v136[1] = Long.TYPE;
            v141 = MethodType.methodType();
            v143 = new Object[3];
            v143[0] = v119;
            v143[1] = "k";
            v143[2] = v141;
            v229 = InternalUtil.invokeMethodHandle();
            v229 = InternalUtil.spreadOf();
            v149 = NewGlobalRef(v229);
            v229 = sub_46EF4360ED20(env, 611, v149);
        }
        v23 = new Object[2];
        v27 = Integer.valueOf();
        v23[0] = v27;
        v31 = Long.valueOf();
        v23[1] = v31;
        v35 = InternalUtil.invokeSpread();
        self.L = LOBYTE(v35.intValue());
        if (((int)(NativeSupport.raw(612, v229))) == 0) {
            v153 = Object.lookup();
            return;
            v155 = new Class[3];
            v155[0] = MethodHandles.Lookup.class;
            v155[1] = String.class;
            v155[2] = MethodType.class;
            v161 = MethodType.methodType();
            return;
            v153.findStatic();
            v169 = new Class[3];
            v169[0] = Object.class;
            v176 = GetStaticObjectField(Long.class);
            v169[1] = v176;
            v169[2] = Long.TYPE;
            v179 = MethodType.methodType();
            v181 = new Object[3];
            v181[0] = v153;
            v181[1] = "\u00fa";
            v181[2] = v179;
            v229 = InternalUtil.invokeMethodHandle();
            v229 = InternalUtil.spreadOf();
            v187 = NewGlobalRef(v229);
            v229 = sub_46EF4360ED20(env, 612, v187);
        }
        v40 = new Object[3];
        v40[0] = self.l;
        v45 = Long.valueOf();
        v40[1] = v45;
        v46 = Long.valueOf();
        v40[2] = v46;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(613, v229))) == 0) {
            v190 = Object.lookup();
            return;
            v192 = new Class[3];
            v192[0] = MethodHandles.Lookup.class;
            v192[1] = String.class;
            v192[2] = MethodType.class;
            v198 = MethodType.methodType();
            return;
            v232 = v190.findStatic();
            v206 = new Class[3];
            v206[0] = Object.class;
            v206[1] = Long.TYPE;
            v206[2] = Long.TYPE;
            v215 = MethodType.methodType();
            v217 = new Object[3];
            v217[0] = v190;
            v217[1] = "\u00fa";
            v217[2] = v215;
            v229 = InternalUtil.invokeMethodHandle();
            v229 = InternalUtil.spreadOf();
            v223 = NewGlobalRef(v229);
            v229 = sub_46EF4360ED20(env, 613, v223);
        }
        v52 = new Object[3];
        v52[0] = self.m;
        v57 = Long.valueOf();
        v52[1] = v57;
        v58 = Long.valueOf();
        v52[2] = v58;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(614, v229))) == 0) {
            v65 = Object.lookup();
            return;
            v67 = new Class[3];
            v67[0] = MethodHandles.Lookup.class;
            v67[1] = String.class;
            v67[2] = MethodType.class;
            v74 = MethodType.methodType();
            return;
            v232 = v65.findStatic();
            v82 = new Class[3];
            v82[0] = Object.class;
            v82[1] = Long.TYPE;
            v82[2] = Long.TYPE;
            v91 = MethodType.methodType();
            v93 = new Object[3];
            v93[0] = v65;
            v93[1] = "\u00fa";
            v93[2] = v91;
            v229 = InternalUtil.invokeMethodHandle();
            v229 = InternalUtil.spreadOf();
            v99 = NewGlobalRef(v229);
            v229 = sub_46EF4360ED20(env, 614, v99);
        }
        v101 = new Object[3];
        v101[0] = self.b;
        v106 = Long.valueOf();
        v101[1] = v106;
        v107 = Long.valueOf();
        v101[2] = v107;
        InternalUtil.invokeSpread();
        if (self.f != 0) {
            self.f.clear();
            return;
        }
        // goto LABEL_127;
    }

    // native EA: 0x46ef4318edc0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void a(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            boolean v28;
            long v33;
            long v34;
            long v35;
            long v36;
            long v38;
            byte v40;
            long v45;
            long v47;
            long v50;
            long v56;
            long v59;
            long v65;
            long v68;
            long v70;
            long v76;
            long v80;
            long v81;
            long v87;
            long v88;
            long v92;
            long v94;
            long v95;
            long v97;
            long v104;
            long v106;
            long v111;
            long v112;
            long v117;
            long v119;
            long v122;
            long v123;
            long v125;
            long v127;
            long v132;
            long v133;
            long v137;
            long v140;
            long v142;
            long v149;
            long v154;
            long v163;
            long v165;
            long v171;
            long v178;
            long v181;
            long v184;
            long v190;
            long v195;
            long v199;
            Object[] v200 = new Object[4];
            long v201;
            long v202;

        if (arg0 == 0) {
            // goto LABEL_37;
        }
        if (arg0.length <= 0) {
            // goto LABEL_37;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_37:
            return;
        }
        if (arg0[0] == 0) {
            // label LABEL_126:
            return;
        }
        v11 = arg0[0].longValue();
        v15 = zi.e ^ v11;
        if (((int)(NativeSupport.raw(615, v202))) == 0) {
            v45 = Object.lookup();
            return;
            v47 = new Class[3];
            v50 = env;
            NativeSupport.raw(a1, v47, 0, MethodHandles.Lookup.class);
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v56 = MethodType.methodType();
            v201 = v45.findStatic();
            return;
            v59 = new Class[2];
            v65 = GetStaticObjectField(Long.class);
            v59[0] = v65;
            v59[1] = Long.TYPE;
            v68 = MethodType.methodType();
            v70 = new Object[3];
            v70[0] = v45;
            v70[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v70[2] = v68;
            v202 = InternalUtil.invokeMethodHandle();
            v202 = InternalUtil.spreadOf();
            v76 = NewGlobalRef(v202);
            v202 = sub_46EF4360ED20(a1, 615, v76);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v28 = v27 == 0;
        if (v28) {
            return;
        }
        // goto LABEL_30;
        if (Long.class == 0) {
            // goto LABEL_30;
        }
        if (Long.class == 0) {
            // goto LABEL_30;
        }
        v33 = env;
        if (Long.valueOf == 0) {
            v35 = NativeSupport.raw(a1);
            // goto LABEL_31;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_30;
        }
        v34 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] v15 ^ 0x6365ABBEEE9A[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_30;
        }
        if (zi.class == 0) {
            // goto LABEL_30;
        }
        if (self.s == 0) {
            // goto LABEL_30;
        }
        self.s(v15 ^ 0x6365ABBEEE9A);
        if (NativeSupport.hasException()) {
            // label LABEL_30:
            v35 = NativeSupport.exceptionOccurred();
            // goto LABEL_31;
        }
        if (self == 0) {
            v178 = env;
            if (NullPointerException.class == 0) {
                // label LABEL_185:
                v35 = NativeSupport.raw(a1);
                // label LABEL_31:
                v38 = env;
                if ((NativeSupport.raw(a1, v35, Pl.class)) == 0) {
                    v40 = v35 instanceof Pl;
                    // label LABEL_112:
                    if (v40 != 0) {
                        // goto LABEL_113;
                    }
                    // label LABEL_158:
                    Throw(v35);
                    return;
                }
                // goto LABEL_67;
                // label LABEL_81:
                NativeSupport.raw(a1);
                // goto LABEL_82;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_30;
            }
        }
        if (self.f == 0) {
            // goto LABEL_30;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_30;
        }
        if (List.class == 0) {
            // goto LABEL_30;
        }
        if (self.isEmpty == 0) {
            // goto LABEL_30;
        }
        if (self.f != 0) {
            v199 = (int)(self.f.isEmpty());
            if (((int)v199) != 0) {
                return;
            }
            if (self == 0) {
                v181 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_194;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_86;
                }
            }
            if (zi.class == 0) {
                // goto LABEL_86;
            }
            if (self.f == 0) {
                // goto LABEL_86;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_86;
            }
            if (List.class == 0) {
                // goto LABEL_86;
            }
            if (self.remove == 0) {
                // goto LABEL_86;
            }
            if (self.f != 0) {
                v199 = self.f.remove(0);
                return;
                // goto LABEL_86;
            }
            // label LABEL_187:
            v181 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_86;
            // label LABEL_194:
            v95 = NativeSupport.raw(a1);
            // goto LABEL_110;
            // goto LABEL_30;
        }
        v178 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_30;
        // goto LABEL_185;
        v36 = NativeSupport.exceptionOccurred();
        v38 = env;
        if (Pl.class == 0) {
            // goto LABEL_81;
        }
        if ((NativeSupport.raw(a1, v36, Pl.class)) != 0) {
            // label LABEL_67:
            if (((int)(NativeSupport.raw(616, v202))) != 0) {
                // goto LABEL_68;
            }
            if (Object.class == 0) {
                // goto LABEL_86;
            }
            if (lookup == 0) {
                // goto LABEL_86;
            }
            v94 = Object.lookup();
            // goto LABEL_86;
            v80 = env;
            if (Class.class == 0) {
                // goto LABEL_109;
            }
            v97 = NativeSupport.raw(a1, 3, Class.class, 0);
            v80 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_109;
            }
            NativeSupport.raw(a1, v97, 0, MethodHandles.Lookup.class);
            v80 = env;
            if (String.class == 0) {
                // goto LABEL_109;
            }
            NativeSupport.raw(a1, v97, 1, String.class);
            v80 = env;
            if (MethodType.class == 0) {
                // goto LABEL_109;
            }
            NativeSupport.raw(a1, v97, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_86;
            }
            v104 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_86;
            }
            // goto LABEL_86;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_86;
            }
            v106 = env;
            if (self.findStatic == 0) {
                v95 = NativeSupport.raw(a1);
                // goto LABEL_110;
            }
            v195 = NativeSupport.raw(a1, "f");
            v94.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_86;
            }
            v111 = env;
            v112 = NativeSupport.raw(a1, 3, Class.class, 0, v195, v104);
            v111 = env;
            NativeSupport.raw(a1, v112, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_108;
            }
            v117 = env;
            if (Long.TYPE == 0) {
                v123 = NativeSupport.raw(a1);
                // goto LABEL_203;
            }
            v119 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v112[1] = v119;
            v112[2] = Long.TYPE;
            // label LABEL_108:
            // label LABEL_203:
            if ((v123 instanceof Pl) == 0) {
                Throw(v123);
                return;
            }
            // goto LABEL_114;
            v111 = env;
            v184 = NativeSupport.raw(a1, 3, Object.class, 0, v112);
            v184[0] = v94;
            v184[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v184[2] = v122;
            v202 = InternalUtil.invokeMethodHandle();
            v202 = InternalUtil.spreadOf();
            v190 = NewGlobalRef(v202);
            v202 = sub_46EF4360ED20(a1, 616, v190);
            // label LABEL_68:
            v80 = env;
            v81 = NativeSupport.raw(a1, 3, Object.class, 0);
            v81[0] = v123;
            if (Long.class == 0) {
                // goto LABEL_86;
            }
            if (Long.class == 0) {
                // goto LABEL_86;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_86;
            }
            v87 = Long.valueOf();
            v81[1] = v87;
            if (NativeSupport.hasException()) {
                // goto LABEL_86;
            }
            v88 = Long.valueOf();
            v81[2] = v88;
            if (NativeSupport.hasException()) {
                // goto LABEL_86;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_86;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_86;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_86;
            }
            v92 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_86;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_86;
            }
            if (v92 != 0) {
                Throw();
                // label LABEL_86:
                v95 = NativeSupport.exceptionOccurred();
                // label LABEL_110:
                v125 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_158;
                }
                v40 = NativeSupport.raw(a1, v95, Pl.class);
                // goto LABEL_112;
            }
            // goto LABEL_187;
            // label LABEL_109:
            v95 = NativeSupport.raw(a1);
            // goto LABEL_110;
            // goto LABEL_108;
            v123 = NativeSupport.raw(a1);
            // goto LABEL_203;
            v36 = NativeSupport.exceptionOccurred();
            // label LABEL_82:
            // goto LABEL_158;
        }
        if ((v36 instanceof Pl) == 0) {
            // goto LABEL_158;
        }
        // label LABEL_113:
        // label LABEL_114:
        if (((int)(NativeSupport.raw(617, v202))) == 0) {
            v140 = Object.lookup();
            return;
            v142 = new Class[3];
            v142[0] = MethodHandles.Lookup.class;
            v142[1] = String.class;
            v142[2] = MethodType.class;
            v149 = MethodType.methodType();
            return;
            v140.findStatic();
            return;
            v154 = new Class[3];
            v154[0] = Object.class;
            v154[1] = Long.TYPE;
            v154[2] = Long.TYPE;
            v163 = MethodType.methodType();
            v165 = new Object[3];
            v165[0] = v140;
            v165[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v165[2] = v163;
            v202 = InternalUtil.invokeMethodHandle();
            v202 = InternalUtil.spreadOf();
            v171 = NewGlobalRef(v202);
            v202 = sub_46EF4360ED20(a1, 617, v171);
        }
        v127 = new Object[3];
        v127[0] = v36;
        v132 = Long.valueOf();
        v127[1] = v132;
        v133 = Long.valueOf();
        v127[2] = v133;
        v137 = InternalUtil.invokeSpread();
        if (v137 != 0) {
            Throw();
            return;
        }
        // goto LABEL_126;
    }

    // native EA: 0x46ef431911a0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void x(Object[] arg0) {
        Object[] stack = new Object[256];
            byte v8;
            long v12;
            long v19;
            long v23;
            long v28;
            long v29;
            long v33;
            long v38;
            long v54;
            long v56;
            long v59;
            long v64;
            long v78;
            long v80;
            long v86;
            long v88;
            long v89;
            long v91;
            long v93;
            long v95;
            long v97;
            long v102;
            long v103;
            long v107;
            long v110;
            long v112;
            long v119;
            long v124;
            long v133;
            long v135;
            long v141;
            long v145;
            long v146;
            long v147;
            long v153;
            long v154;
            long v158;
            long v162;
            long v168;
            long v175;
            long v189;
            long v191;
            long v197;
            long v199;
            long v203;
            long v208;
            long v209;
            long v213;
            int v214;
            long v223;
            long v224;
            long v227;
            long v230;
            long v231;
            long v233;
            long v235;
            long v241;
            long v246;
            long v252;
            long v255;
            long v257;
            long v263;
            long v265;
            long v271;
            long v272;
            long v276;
            long v285;
            long v292;
            long v294;
            long v296;
            long v301;
            long v302;
            long v306;
            long v308;
            long v313;
            long v315;
            long v319;
            long v321;
            long v328;
            long v333;
            long v342;
            long v344;
            long v350;
            long v354;
            long v356;
            long v363;
            long v368;
            long v377;
            long v379;
            long v385;
            long v387;
            long v392;
            long v393;
            long v397;
            long v405;
            long v413;
            long v414;
            Object[] v415 = new Object[5];
            long v416;
            long v417;
            long v418;
            long v419;
            long v420;

        if (arg0 == 0) {
            // goto LABEL_68;
        }
        if (arg0.length <= 0) {
            // goto LABEL_68;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_68:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_128;
        }
        v12 = arg0[0].longValue();
        if (arg0 == 0) {
            // goto LABEL_128;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_129;
        }
        if ((arg0[1] instanceof CJT) == 0) {
            // goto LABEL_129;
        }
        v19 = zi.e ^ v12;
        if (self == 0) {
        }
        if (self == 0) {
        }
        v414 = self.U;
        if (((int)(NativeSupport.raw(618, v413))) == 0) {
            v54 = Object.lookup();
            return;
            v56 = new Class[3];
            v59 = env;
            NativeSupport.raw(a1, v56, 0, MethodHandles.Lookup.class);
            v56[1] = String.class;
            v56[2] = MethodType.class;
            v64 = MethodType.methodType();
            v419 = v54.findStatic();
            return;
            v420 = new Class[2];
            v420[0] = Long.TYPE;
            v420[1] = Long.TYPE;
            v78 = MethodType.methodType();
            v80 = new Object[3];
            v80[0] = v54;
            v80[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v80[2] = v78;
            v413 = InternalUtil.invokeMethodHandle();
            v413 = InternalUtil.spreadOf();
            v86 = NewGlobalRef(v413);
            v413 = sub_46EF4360ED20(a1, 618, v86);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        return;
        v38 = Long.valueOf(v19 ^ 0x6671285F2730);
        // [invalid target] v19 ^ 0x6671285F2730[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_128;
        }
        self.s(v19 ^ 0x6671285F2730);
        if (self == 0) {
            v88 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_113;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_107;
            }
        }
        if (zi.class == 0) {
            // goto LABEL_112;
        }
        if (self.f == 0) {
            // goto LABEL_112;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_107:
            v89 = NativeSupport.exceptionOccurred();
            v91 = env;
            if (Pl.class == 0) {
                // goto LABEL_423;
            }
            if ((NativeSupport.raw(a1, v89, Pl.class)) == 0) {
                // goto LABEL_336;
            }
            // goto LABEL_116;
        }
        if (List.class == 0) {
            // goto LABEL_112;
        }
        if (self.isEmpty == 0) {
            // goto LABEL_112;
        }
        if (self.f == 0) {
            v88 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_112:
            v93 = NativeSupport.exceptionOccurred();
            // label LABEL_114:
            v95 = env;
            if (Pl.class == 0) {
                // goto LABEL_335;
            }
            if ((NativeSupport.raw(a1, v93, Pl.class)) == 0) {
                // goto LABEL_336;
            }
            // label LABEL_116:
            if (((int)(NativeSupport.raw(619, v413))) == 0) {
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
                v124[0] = Object.class;
                v124[1] = Long.TYPE;
                v124[2] = Long.TYPE;
                v133 = MethodType.methodType();
                v135 = new Object[3];
                v135[0] = v110;
                v135[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                v135[2] = v133;
                v413 = InternalUtil.invokeMethodHandle();
                v413 = InternalUtil.spreadOf();
                v141 = NewGlobalRef(v413);
                // goto LABEL_372;
            }
            // label LABEL_117:
            v97 = new Object[3];
            v97[0] = v93;
            v102 = Long.valueOf();
            v97[1] = v102;
            v103 = Long.valueOf();
            v97[2] = v103;
            v107 = InternalUtil.invokeSpread();
            if (v107 != 0) {
                // goto LABEL_127;
            }
            // label LABEL_128:
            // label LABEL_129:
            return;
            // label LABEL_113:
            v93 = NativeSupport.raw(a1);
            // goto LABEL_114;
        }
        v414 = (int)(v107.isEmpty());
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        if (((int)v414) != 0) {
            return;
        }
        if (v33 == 0) {
            return;
        }
        if (self.i == 0) {
            // goto LABEL_56;
        }
        v414 = v414;
        if ((v19 >= 0) && (v414 < 0)) {
            // goto LABEL_56;
        }
        if (((int)(NativeSupport.raw(623, v413))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_340;
            }
            if (lookup == 0) {
                // goto LABEL_340;
            }
            v418 = Object.lookup();
            // goto LABEL_340;
            v285 = env;
            if (Class.class == 0) {
                // goto LABEL_337;
            }
            v419 = NativeSupport.raw(a1, 3, Class.class, 0);
            v285 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_337;
            }
            NativeSupport.raw(a1, v419, 0, MethodHandles.Lookup.class);
            v285 = env;
            if (String.class == 0) {
                // goto LABEL_337;
            }
            NativeSupport.raw(a1, v419, 1, String.class);
            v285 = env;
            if (MethodType.class == 0) {
                // goto LABEL_337;
            }
            NativeSupport.raw(a1, v419, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_340;
            }
            v419 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_340;
            }
            if (zi.class == 0) {
                // goto LABEL_340;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_340;
            }
            v292 = env;
            if (self.findStatic == 0) {
                v315 = NativeSupport.raw(a1);
                // goto LABEL_341;
            }
            v294 = NativeSupport.raw(a1, "f");
            v419 = v418.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_340;
            }
            if (List.class == 0) {
                // goto LABEL_340;
            }
            v285 = env;
            if (Class.class == 0) {
                // goto LABEL_337;
            }
            v296 = NativeSupport.raw(a1, 3, Class.class, 0, v294, v419, MethodHandles.Lookup.class, v413);
            v285 = env;
            if (Object.class == 0) {
                // goto LABEL_337;
            }
            NativeSupport.raw(a1, v296, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_340;
            }
            v301 = env;
            if (Long.TYPE == 0) {
                // label LABEL_373:
                v315 = NativeSupport.raw(a1);
                // goto LABEL_341;
            }
            v302 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v296[1] = v302;
            v296[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_340;
            }
            v306 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_340;
            }
            v285 = env;
            if (Object.class == 0) {
                // label LABEL_337:
                v315 = NativeSupport.raw(a1);
                // label LABEL_341:
                v91 = env;
                if (Pl.class == 0) {
                    // goto LABEL_423;
                }
                if ((NativeSupport.raw(a1, v315, Pl.class)) == 0) {
                    // goto LABEL_336;
                }
                // label LABEL_343:
                if (((int)(NativeSupport.raw(624, v413))) == 0) {
                    v319 = Object.lookup();
                    return;
                    v321 = new Class[3];
                    v321[0] = MethodHandles.Lookup.class;
                    v321[1] = String.class;
                    v321[2] = MethodType.class;
                    v328 = MethodType.methodType();
                    return;
                    v319.findStatic();
                    return;
                    v333 = new Class[3];
                    v333[0] = Object.class;
                    v333[1] = Long.TYPE;
                    v333[2] = Long.TYPE;
                    v342 = MethodType.methodType();
                    v344 = new Object[3];
                    v344[0] = v319;
                    v344[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                    v344[2] = v342;
                    v413 = InternalUtil.invokeMethodHandle();
                    v413 = InternalUtil.spreadOf();
                    v141 = NewGlobalRef(v413);
                    // label LABEL_372:
                    v413 = sub_46EF4360ED20(a1, 624, v141);
                    // goto LABEL_117;
                }
                // goto LABEL_117;
            }
            v308 = NativeSupport.raw(a1, 3, Object.class, 0, v296);
            v308[0] = v418;
            v308[1] = "\u00fa";
            v308[2] = v306;
            if (InternalUtil.class == 0) {
                // goto LABEL_340;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_340;
            }
            v413 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_340;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_340;
            }
            v413 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_340;
            }
            v313 = NewGlobalRef(v413);
            v413 = sub_46EF4360ED20(a1, 623, v313);
        }
        v145 = env;
        if (Object.class == 0) {
            v89 = NativeSupport.raw(a1);
            v95 = env;
            if ((NativeSupport.raw(a1, v89, Pl.class)) == 0) {
                // goto LABEL_336;
            }
            // goto LABEL_343;
            // label LABEL_335:
            NativeSupport.raw(a1);
            // goto LABEL_336;
        }
        v146 = NativeSupport.raw(a1, 3, Object.class, 0);
        v147 = env;
        NativeSupport.raw(a1, v146, 0, 0x4627C3854D1DBDB8);
        if (Long.class == 0) {
            // goto LABEL_340;
        }
        if (Long.class == 0) {
            // goto LABEL_340;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_340;
        }
        v153 = Long.valueOf();
        v146[1] = v153;
        if (NativeSupport.hasException()) {
            // goto LABEL_340;
        }
        v154 = Long.valueOf();
        v146[2] = v154;
        if (NativeSupport.hasException()) {
            // goto LABEL_340;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_340;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_340;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_340;
        }
        v158 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_340;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_340;
        }
        if (List.class == 0) {
            // goto LABEL_340;
        }
        if (self.size == 0) {
            // goto LABEL_340;
        }
        if (v158 == 0) {
            v301 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_340;
            // goto LABEL_373;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_340:
            v315 = NativeSupport.exceptionOccurred();
            // goto LABEL_341;
        }
        if (((int)v315) < ((int)(v158.size()))) {
            if (((int)(NativeSupport.raw(625, v413))) == 0) {
                v419 = Object.lookup();
                return;
                v162 = new Class[3];
                v162[0] = MethodHandles.Lookup.class;
                v162[1] = String.class;
                v162[2] = MethodType.class;
                v168 = MethodType.methodType();
                v420 = v419.findStatic();
                v175 = new Class[4];
                v175[0] = Object.class;
                v175[1] = Integer.TYPE;
                v175[2] = Long.TYPE;
                v175[3] = Long.TYPE;
                v189 = MethodType.methodType();
                v191 = new Object[3];
                v191[0] = v419;
                v191[1] = "\u00fa";
                v191[2] = v189;
                v413 = InternalUtil.invokeMethodHandle();
                v413 = InternalUtil.spreadOf();
                v197 = NewGlobalRef(v413);
                v413 = sub_46EF4360ED20(a1, 625, v197);
            }
            v199 = new Object[4];
            v199[0] = arg0[1];
            v203 = Integer.valueOf();
            v199[1] = v203;
            v208 = Long.valueOf();
            v199[2] = v208;
            v209 = Long.valueOf();
            v199[3] = v209;
            v213 = InternalUtil.invokeSpread();
            if (v19 < 2) {
                v214 = -(v19 != 1);
            }
            if (v19 <= 0) {
                // goto LABEL_57;
            }
            if (Object.class == 0) {
                // goto LABEL_378;
            }
            // goto LABEL_378;
            v416 = 2;
            if (self.i == 0) {
                // goto LABEL_376;
            }
            *((self.i) + 1)[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            if (v213 == 0) {
                // goto LABEL_376;
            }
            v213[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            if (Long.class == 0) {
                // goto LABEL_378;
            }
            if (Long.class == 0) {
                // goto LABEL_378;
            }
            v223 = env;
            if (Long.valueOf == 0) {
                // goto LABEL_375;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            v224 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] v19 ^ 0x5C0A79669AAB[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            if (zi.class == 0) {
                // goto LABEL_378;
            }
            if (self.W == 0) {
                // goto LABEL_378;
            }
            if (self == 0) {
                // goto LABEL_376;
            }
            v414 = self.W(v19 ^ 0x5C0A79669AAB);
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            if (((int)v414) != 0) {
                // goto LABEL_242;
                v227 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_380;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_242:
                if (self.f == 0) {
                    // goto LABEL_378;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_378;
                }
                v230 = env;
                if (Hg.class == 0) {
                    // goto LABEL_374;
                }
                v231 = NativeSupport.raw(a1, Hg.class);
                if (v231 == 0) {
                    // goto LABEL_378;
                }
                if (((int)(NativeSupport.raw(626, v413))) != 0) {
                    // label LABEL_275:
                    v223 = env;
                    v265 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v265[0] = v213;
                    if (Long.class == 0) {
                        // goto LABEL_378;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_378;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_378;
                    }
                    v271 = Long.valueOf();
                    v265[1] = v271;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_378;
                    }
                    v272 = Long.valueOf();
                    v265[2] = v272;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_378;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_378;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_378;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_378;
                    }
                    v276 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_378;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_378;
                    }
                    if (Hg.class == 0) {
                        // goto LABEL_378;
                    }
                    if (self.f == 0) {
                        // goto LABEL_378;
                    }
                    if (self.i != 0) {
                        v416 = self.i.f();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_378;
                        }
                        if (self.N == 0) {
                            // goto LABEL_378;
                        }
                        if (self.i != 0) {
                            v417 = self.i.N();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_378;
                            }
                            if (self. >= init>) {
                                // goto LABEL_378;
                            }
                            if (v231 != 0) {
                                super.<init>(v276, v414, stack[5], stack[6]);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_378;
                                }
                                if (List.class == 0) {
                                    // goto LABEL_378;
                                }
                                if (self.set == 0) {
                                    // goto LABEL_378;
                                }
                                if (self.f != 0) {
                                    v414 = self.f.set(0, v231);
                                    return;
                                    // goto LABEL_378;
                                }
                            }
                        }
                    }
                    // label LABEL_376:
                    v227 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_378;
                    // label LABEL_380:
                    v350 = NativeSupport.raw(a1);
                    // label LABEL_381:
                    v91 = env;
                    if ((NativeSupport.raw(a1, v350, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(627, v413))) == 0) {
                            v354 = Object.lookup();
                            return;
                            v356 = new Class[3];
                            v356[0] = MethodHandles.Lookup.class;
                            v356[1] = String.class;
                            v356[2] = MethodType.class;
                            v363 = MethodType.methodType();
                            return;
                            v354.findStatic();
                            return;
                            v368 = new Class[3];
                            v368[0] = Object.class;
                            v368[1] = Long.TYPE;
                            v368[2] = Long.TYPE;
                            v377 = MethodType.methodType();
                            v379 = new Object[3];
                            v379[0] = v354;
                            v379[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                            v379[2] = v377;
                            v413 = InternalUtil.invokeMethodHandle();
                            v413 = InternalUtil.spreadOf();
                            v385 = NewGlobalRef(v413);
                            v413 = sub_46EF4360ED20(a1, 627, v385);
                        }
                        v387 = new Object[3];
                        v387[0] = v350;
                        v392 = Long.valueOf();
                        v387[1] = v392;
                        v393 = Long.valueOf();
                        v387[2] = v393;
                        v397 = InternalUtil.invokeSpread();
                        if (v397 == 0) {
                            return;
                        }
                        // label LABEL_127:
                        Throw();
                        return;
                    }
                    // label LABEL_336:
                    Throw(v350);
                    return;
                    // label LABEL_423:
                    NativeSupport.raw(a1);
                    // goto LABEL_336;
                    // label LABEL_375:
                    v350 = NativeSupport.raw(a1);
                    // goto LABEL_381;
                }
                if (Object.class == 0) {
                    // goto LABEL_378;
                }
                if (lookup == 0) {
                    // goto LABEL_378;
                }
                v233 = Object.lookup();
                // goto LABEL_378;
                v223 = env;
                if (Class.class == 0) {
                    // goto LABEL_375;
                }
                v235 = NativeSupport.raw(a1, 3, Class.class, 0);
                v223 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_375;
                }
                NativeSupport.raw(a1, v235, 0, MethodHandles.Lookup.class);
                v223 = env;
                if (String.class == 0) {
                    // goto LABEL_375;
                }
                NativeSupport.raw(a1, v235, 1, String.class);
                v223 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_375;
                }
                NativeSupport.raw(a1, v235, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_378;
                }
                v241 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_378;
                }
                // goto LABEL_378;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_378;
                }
                v230 = env;
                if (self.findStatic == 0) {
                    // label LABEL_374:
                    v350 = NativeSupport.raw(a1);
                    // goto LABEL_381;
                }
                v405 = NativeSupport.raw(a1, "f");
                v233.findStatic();
                // goto LABEL_378;
                v223 = env;
                if (Class.class == 0) {
                    // goto LABEL_375;
                }
                v246 = NativeSupport.raw(a1, 3, Class.class, 0, v405, v241, MethodHandles.Lookup.class);
                v223 = env;
                if (Object.class == 0) {
                    // goto LABEL_375;
                }
                NativeSupport.raw(a1, v246, 0, Object.class);
                v227 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_380;
                }
                v252 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v246[1] = v252;
                v246[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_378;
                }
                v255 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_378;
                }
                v223 = env;
                if (Object.class == 0) {
                    // goto LABEL_375;
                }
                v257 = NativeSupport.raw(a1, 3, Object.class, 0, v246);
                v257[0] = v233;
                v257[1] = "\u00fa";
                v257[2] = v255;
                if (InternalUtil.class == 0) {
                    // goto LABEL_378;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_378;
                }
                v413 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_378;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_378;
                }
                v413 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_378;
                }
                v263 = NewGlobalRef(v413);
                v413 = sub_46EF4360ED20(a1, 626, v263);
                // goto LABEL_275;
                // label LABEL_378:
                v350 = NativeSupport.exceptionOccurred();
                // goto LABEL_381;
            }
        }
        // label LABEL_56:
        // label LABEL_57:
        if (self.f != 0) {
            v414 = self.f.remove(0);
            return;
        }
        // goto LABEL_128;
    }

    // native EA: 0x46ef431962e0  (([Ljava/lang/Object;)V)
    // lift confidence: medium
    private void s(Object[] arg0) {
            byte v8;
            long v16;
            long v20;
            long v24;
            long v28;
            int v30;
            long v33;
            long v37;
            long v41;
            long v45;
            int v47;
            long v55;
            long v57;
            long v63;
            long v72;
            long v80;
            long v82;
            long v88;
            long v91;
            long v93;
            long v100;
            long v109;
            long v116;
            long v118;
            long v124;
            long v131;

        if (arg0 == 0) {
            // goto LABEL_54;
        }
        if (arg0.length <= 0) {
            // goto LABEL_54;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_54:
            return;
        }
        if (arg0[0] != 0) {
            arg0[0].longValue();
            self.i = 0;
            if (((int)(NativeSupport.raw(628, v131))) == 0) {
                v55 = Object.lookup();
                return;
                v57 = new Class[3];
                v57[0] = MethodHandles.Lookup.class;
                v57[1] = String.class;
                v57[2] = MethodType.class;
                v63 = MethodType.methodType();
                return;
                v55.findStatic();
                v72 = new Class[2];
                v72[0] = Integer.TYPE;
                v72[1] = Long.TYPE;
                v80 = MethodType.methodType();
                v82 = new Object[3];
                v82[0] = v55;
                v82[1] = "k";
                v82[2] = v80;
                v131 = InternalUtil.invokeMethodHandle();
                v131 = InternalUtil.spreadOf();
                v88 = NewGlobalRef(v131);
                v131 = sub_46EF4360ED20(env, 628, v88);
            }
            v16 = new Object[2];
            v20 = Integer.valueOf();
            v16[0] = v20;
            v24 = Long.valueOf();
            v16[1] = v24;
            v28 = InternalUtil.invokeSpread();
            v30 = v28.intValue();
            self.U = v30;
            if (((int)(NativeSupport.raw(629, v131))) == 0) {
                v91 = Object.lookup();
                return;
                v93 = new Class[3];
                v93[0] = MethodHandles.Lookup.class;
                v93[1] = String.class;
                v93[2] = MethodType.class;
                v100 = MethodType.methodType();
                return;
                v91.findStatic();
                v109 = new Class[2];
                v109[0] = Integer.TYPE;
                v109[1] = Long.TYPE;
                v116 = MethodType.methodType();
                v118 = new Object[3];
                v118[0] = v91;
                v118[1] = "k";
                v118[2] = v116;
                v131 = InternalUtil.invokeMethodHandle();
                v131 = InternalUtil.spreadOf();
                v124 = NewGlobalRef(v131);
                v131 = sub_46EF4360ED20(env, 629, v124);
            }
            v33 = new Object[2];
            v37 = Integer.valueOf();
            v33[0] = v37;
            v41 = Long.valueOf();
            v33[1] = v41;
            v45 = InternalUtil.invokeSpread();
            v47 = v45.intValue();
            self.S = v47;
        }
    }

    // native EA: 0x46ef43197a20  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private int n(Object[] arg0) {
            byte v13;
            long v16;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            long v38;
            long v43;
            long v44;
            long v48;
            long v51;
            long v53;
            long v54;
            long v60;
            long v61;
            long v65;
            long v70;
            long v72;
            long v78;
            long v83;
            long v96;
            long v98;
            long v104;
            long v106;
            long v110;
            long v115;
            long v116;
            long v120;
            long v128;
            long v129;
            long v134;
            long v136;
            long v143;
            long v151;
            long v160;
            long v162;
            long v168;
            long v170;
            long v175;
            long v176;
            long v180;
            long v183;
            long v185;
            long v192;
            long v197;
            long v203;
            long v206;
            long v208;
            long v214;
            long v216;
            long v217;
            long v220;
            long v223;
            long v224;
            long v230;
            long v231;
            long v235;
            long v238;
            long v239;
            long v241;
            long v244;
            long v248;
            long v250;
            long v256;
            long v257;
            long v262;
            long v264;
            long v267;
            long v268;
            long v270;
            long v272;
            long v277;
            long v278;
            long v282;
            long v283;
            long v286;
            long v288;
            long v295;
            long v300;
            long v309;
            long v311;
            long v317;
            long v319;
            long v321;
            long v327;
            long v335;
            long v338;
            long v347;
            long v349;
            long v355;
            long v358;
            long v360;
            long v366;
            long v370;
            long v371;
            long v375;
            long v376;
            long v382;
            long v383;
            long v387;
            long v389;
            long v390;
            long v392;
            long v395;
            long v399;
            long v401;
            long v407;
            long v408;
            long v413;
            long v415;
            long v418;
            long v420;
            long v426;
            long v427;
            long v430;
            long v431;
            long v437;
            long v438;
            long v442;
            long v444;
            long v445;
            long v448;
            long v449;
            long v455;
            long v456;
            long v460;
            long v462;
            long v463;
            byte v465;
            long v467;
            long v469;
            long v473;
            long v474;
            long v477;
            long v481;
            long v483;
            long v489;
            long v490;
            long v495;
            long v497;
            long v500;
            long v502;
            long v508;
            long v512;
            long v519;
            long v521;
            long v527;
            long v528;
            long v533;
            long v535;
            long v538;
            long v540;
            long v546;
            long v547;
            long v549;
            long v550;
            long v553;
            long v555;
            long v556;
            long v562;
            long v564;
            long v568;
            long v569;
            long v573;
            long v575;
            long v578;
            long v580;
            long v586;
            long v588;
            long v589;
            long v591;
            long v597;
            long v599;
            long v600;
            long v603;
            long v607;
            long v609;
            long v615;
            long v616;
            long v621;
            long v623;
            long v626;
            long v628;
            long v634;
            long v636;
            long v639;
            long v641;
            long v643;
            long v646;
            long v651;
            long v652;
            long v656;
            long v658;
            long v660;
            long v667;
            long v672;
            long v681;
            long v683;
            long v689;
            long v692;
            long v695;
            long v696;
            long v699;
            long v701;
            long v707;
            long v708;
            long v712;
            long v714;
            long v718;
            long v720;
            long v727;
            long v732;
            long v741;
            long v743;
            long v749;
            long v754;
            long v758;
            long v760;
            long v762;
            long v764;
            long v765;
            long v772;
            long v773;
            Object[] v774 = new Object[5];
            long v775;
            long v778;
            long v779;
            long v780;

        if (arg0 == 0) {
            // label LABEL_627:
            // label LABEL_628:
            // label LABEL_629:
            return 0;
            return 0;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_628;
        }
        if ((arg0[0] instanceof CJT) == 0) {
            // label LABEL_8:
            // goto LABEL_628;
        }
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v13 = arg0[1] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_8;
        }
        if (arg0[1] == 0) {
            // goto LABEL_627;
        }
        v16 = arg0[1].longValue();
        v20 = zi.e ^ v16;
        if (((int)(NativeSupport.raw(630, v772))) == 0) {
            v183 = Object.lookup();
            return 0;
            v185 = new Class[3];
            v185[0] = MethodHandles.Lookup.class;
            v185[1] = String.class;
            v185[2] = MethodType.class;
            v192 = MethodType.methodType();
            v779 = v183.findStatic();
            return 0;
            v197 = new Class[2];
            v203 = GetStaticObjectField(Long.class);
            v197[0] = v203;
            v197[1] = Long.TYPE;
            v206 = MethodType.methodType();
            v208 = new Object[3];
            v208[0] = v183;
            v208[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v208[2] = v206;
            v772 = InternalUtil.invokeMethodHandle();
            v772 = InternalUtil.spreadOf();
            v214 = NewGlobalRef(v772);
            v772 = sub_46EF4360ED20(a1, 630, v214);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v32 = InternalUtil.invokeSpread();
        if (v32 != 0) {
            // goto LABEL_30;
            v216 = env;
            if (NullPointerException.class == 0) {
                v217 = NativeSupport.raw(a1);
                // label LABEL_219:
                v220 = env;
                if (Pl.class == 0) {
                    // goto LABEL_565;
                }
                if ((NativeSupport.raw(a1, v217, Pl.class)) == 0) {
                    if ((v217 instanceof Pl) == 0) {
                        // goto LABEL_736;
                    }
                    // label LABEL_267:
                    // goto LABEL_268;
                }
                if (((int)(NativeSupport.raw(631, v772))) != 0) {
                    // label LABEL_222:
                    v223 = env;
                    v224 = NativeSupport.raw(a1, 3, Object.class, 0, v22);
                    v224[0] = v217;
                    v230 = Long.valueOf();
                    v224[1] = v230;
                    v231 = Long.valueOf();
                    v224[2] = v231;
                    v235 = InternalUtil.invokeSpread();
                    if (v235 != 0) {
                        Throw();
                    } else {
                        v358 = env;
                        if (NullPointerException.class == 0) {
                            v239 = NativeSupport.raw(a1);
                            // goto LABEL_265;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_243;
                    // goto LABEL_264;
                }
                // label LABEL_243:
                v239 = NativeSupport.exceptionOccurred();
                // label LABEL_265:
                v270 = env;
                if (Pl.class == 0) {
                    // goto LABEL_735;
                }
                if ((NativeSupport.raw(a1, v239, Pl.class)) == 0) {
                    // goto LABEL_736;
                }
                // goto LABEL_267;
                v223 = env;
                if (Class.class == 0) {
                    // goto LABEL_264;
                }
                v241 = NativeSupport.raw(a1, 3, Class.class, 0);
                v223 = env;
                // label LABEL_264:
                v239 = NativeSupport.raw(a1);
                // goto LABEL_265;
                NativeSupport.raw(a1, v241, 2, v244);
                if (methodType == 0) {
                    // goto LABEL_243;
                }
                v248 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_243;
                }
                // goto LABEL_243;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_243;
                }
                v250 = env;
                if (self.findStatic == 0) {
                    v239 = NativeSupport.raw(a1);
                    // goto LABEL_265;
                }
                v754 = NativeSupport.raw(a1, "f");
                v238.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_243;
                }
                if (Pl.class == 0) {
                    // goto LABEL_599;
                }
                v256 = env;
                v257 = NativeSupport.raw(a1, 3, Class.class, 0, v754, v248, MethodHandles.Lookup.class, v772);
                v256 = env;
                NativeSupport.raw(a1, v257, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_263;
                }
                v262 = env;
                if (Long.TYPE == 0) {
                    v268 = NativeSupport.raw(a1);
                    // goto LABEL_352;
                }
                v264 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v257[1] = v264;
                v257[2] = Long.TYPE;
                // label LABEL_263:
                // label LABEL_352:
                if ((v268 instanceof Pl) == 0) {
                    // goto LABEL_678;
                }
                // label LABEL_268:
                if (((int)(NativeSupport.raw(632, v772))) == 0) {
                    v286 = Object.lookup();
                    return 0;
                    v288 = new Class[3];
                    v288[0] = MethodHandles.Lookup.class;
                    v288[1] = String.class;
                    v288[2] = MethodType.class;
                    v295 = MethodType.methodType();
                    return 0;
                    v286.findStatic();
                    return 0;
                    v300 = new Class[3];
                    v300[0] = Object.class;
                    v300[1] = Long.TYPE;
                    v300[2] = Long.TYPE;
                    v309 = MethodType.methodType();
                    v311 = new Object[3];
                    v311[0] = v286;
                    v311[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                    v311[2] = v309;
                    v772 = InternalUtil.invokeMethodHandle();
                    v772 = InternalUtil.spreadOf();
                    v317 = NewGlobalRef(v772);
                    v772 = sub_46EF4360ED20(a1, 632, v317);
                }
                v272 = new Object[3];
                v272[0] = v268;
                v277 = Long.valueOf();
                v272[1] = v277;
                v278 = Long.valueOf();
                v272[2] = v278;
                v282 = InternalUtil.invokeSpread();
                if (v282 == 0) {
                    // goto LABEL_629;
                }
                // label LABEL_279:
                v283 = env;
                // label LABEL_737:
                NativeSupport.raw(a1);
                return 0;
                v256 = env;
                v360 = NativeSupport.raw(a1, 3, Object.class, 0, v257);
                v360[0] = v238;
                v360[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                v360[2] = v267;
                v772 = InternalUtil.invokeMethodHandle();
                v772 = InternalUtil.spreadOf();
                v366 = NewGlobalRef(v772);
                v772 = sub_46EF4360ED20(a1, 631, v366);
                // goto LABEL_222;
                // goto LABEL_263;
                v268 = NativeSupport.raw(a1);
                // goto LABEL_352;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_30:
            if (v282.i == 0) {
                return 0;
            }
            // goto LABEL_35;
            v217 = NativeSupport.exceptionOccurred();
            // goto LABEL_219;
        }
        // label LABEL_35:
        if (self == 0) {
        }
        if (self.i == 0) {
            // goto LABEL_627;
        }
        v773 = self.i.W();
        if (((int)(NativeSupport.raw(633, v772))) == 0) {
            v319 = Object.lookup();
            return 0;
            v321 = new Class[3];
            v321[0] = MethodHandles.Lookup.class;
            v321[1] = String.class;
            v321[2] = MethodType.class;
            v327 = MethodType.methodType();
            return 0;
            v319.findStatic();
            v335 = new Class[3];
            v338 = env;
            NativeSupport.raw(a1, v335, 0, Object.class);
            v335[1] = Long.TYPE;
            v335[2] = Long.TYPE;
            v347 = MethodType.methodType();
            v349 = new Object[3];
            v349[0] = v319;
            v349[1] = "\u00fa";
            v349[2] = v347;
            v772 = InternalUtil.invokeMethodHandle();
            v772 = InternalUtil.spreadOf();
            v355 = NewGlobalRef(v772);
            v772 = sub_46EF4360ED20(a1, 633, v355);
        }
        v38 = new Object[3];
        v38[0] = v773;
        v43 = Long.valueOf();
        v38[1] = v43;
        v44 = Long.valueOf();
        v38[2] = v44;
        v48 = InternalUtil.invokeSpread();
        v773 = v48.intValue();
        v778 = v773;
        if (self == 0) {
            v370 = env;
            if (NullPointerException.class == 0) {
                v371 = NativeSupport.raw(a1);
                // label LABEL_357:
                v270 = env;
                if (Pl.class == 0) {
                    // goto LABEL_735;
                }
                if ((NativeSupport.raw(a1, v371, Pl.class)) == 0) {
                    // goto LABEL_736;
                }
                if (((int)(NativeSupport.raw(634, v772))) != 0) {
                    // label LABEL_360:
                    v375 = env;
                    v376 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v376[0] = v371;
                    v382 = Long.valueOf();
                    v376[1] = v382;
                    v383 = Long.valueOf();
                    v376[2] = v383;
                    v387 = InternalUtil.invokeSpread();
                    if (v387 != 0) {
                        Throw();
                    } else {
                        v636 = env;
                        if (NullPointerException.class == 0) {
                            v390 = NativeSupport.raw(a1);
                            // goto LABEL_404;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_376;
                    // goto LABEL_403;
                }
                // label LABEL_376:
                v390 = NativeSupport.exceptionOccurred();
                // label LABEL_404:
                v270 = env;
                if (Pl.class == 0) {
                    // goto LABEL_735;
                }
                if ((NativeSupport.raw(a1, v390, Pl.class)) == 0) {
                    // goto LABEL_736;
                }
                // label LABEL_406:
                // goto LABEL_407;
                v375 = env;
                if (Class.class == 0) {
                    // goto LABEL_403;
                }
                v392 = NativeSupport.raw(a1, 3, Class.class, 0);
                v375 = env;
                // label LABEL_403:
                v390 = NativeSupport.raw(a1);
                // goto LABEL_404;
                NativeSupport.raw(a1, v392, 2, v395);
                if (methodType == 0) {
                    // goto LABEL_376;
                }
                v399 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_376;
                }
                // goto LABEL_376;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_376;
                }
                v401 = env;
                if (self.findStatic == 0) {
                    v390 = NativeSupport.raw(a1);
                    // goto LABEL_404;
                }
                v758 = NativeSupport.raw(a1, "f");
                v389.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_376;
                }
                if (Pl.class == 0) {
                    // goto LABEL_599;
                }
                v407 = env;
                v408 = NativeSupport.raw(a1, 3, Class.class, 0, v758, v399, MethodHandles.Lookup.class, v772);
                v407 = env;
                NativeSupport.raw(a1, v408, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_402;
                }
                v413 = env;
                if (Long.TYPE == 0) {
                    v426 = NativeSupport.raw(a1);
                    // goto LABEL_605;
                }
                v415 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v408[1] = v415;
                v408[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_402;
                }
                v418 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_402;
                }
                v407 = env;
                v420 = NativeSupport.raw(a1, 3, Object.class, 0, v408);
                v420[0] = v389;
                v420[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                v420[2] = v418;
                v772 = InternalUtil.invokeMethodHandle();
                v772 = InternalUtil.spreadOf();
                v639 = NewGlobalRef(v772);
                v772 = sub_46EF4360ED20(a1, 634, v639);
                // goto LABEL_360;
                // label LABEL_402:
                v426 = NativeSupport.exceptionOccurred();
                // label LABEL_605:
                if ((v426 instanceof Pl) == 0) {
                    // goto LABEL_678;
                }
                // label LABEL_407:
                if (((int)(NativeSupport.raw(635, v772))) != 0) {
                    // goto LABEL_408;
                }
                if (Object.class == 0) {
                    // goto LABEL_424;
                }
                if (lookup == 0) {
                    // goto LABEL_424;
                }
                v444 = Object.lookup();
                // goto LABEL_424;
                v473 = env;
                if (Class.class == 0) {
                    // goto LABEL_486;
                }
                v474 = NativeSupport.raw(a1, 3, Class.class, 0);
                v473 = env;
                // label LABEL_486:
                v445 = NativeSupport.raw(a1);
                // goto LABEL_425;
                NativeSupport.raw(a1, v474, 2, v477);
                if (methodType == 0) {
                    // goto LABEL_424;
                }
                v481 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_424;
                }
                // goto LABEL_424;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_424;
                }
                v483 = env;
                if (self.findStatic == 0) {
                    v445 = NativeSupport.raw(a1);
                    // goto LABEL_425;
                }
                v760 = NativeSupport.raw(a1, "f");
                v444.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_424:
                    v445 = NativeSupport.exceptionOccurred();
                    // label LABEL_425:
                    v270 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_735;
                    }
                    if ((NativeSupport.raw(a1, v445, Pl.class)) == 0) {
                        // goto LABEL_736;
                    }
                    // goto LABEL_427;
                }
                if (Pl.class == 0) {
                    // goto LABEL_599;
                }
                v489 = env;
                v490 = NativeSupport.raw(a1, 3, Class.class, 0, v760, v481, MethodHandles.Lookup.class);
                v489 = env;
                NativeSupport.raw(a1, v490, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_485;
                }
                v495 = env;
                if (Long.TYPE == 0) {
                    v508 = NativeSupport.raw(a1);
                    // goto LABEL_662;
                }
                v497 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v490[1] = v497;
                v490[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_485;
                }
                v500 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_485;
                }
                v489 = env;
                v502 = NativeSupport.raw(a1, 3, Object.class, 0, v490);
                v502[0] = v444;
                v502[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                v502[2] = v500;
                v772 = InternalUtil.invokeMethodHandle();
                v772 = InternalUtil.spreadOf();
                v692 = NewGlobalRef(v772);
                v772 = sub_46EF4360ED20(a1, 635, v692);
                // label LABEL_408:
                v430 = env;
                if (Object.class == 0) {
                    v427 = NativeSupport.raw(a1);
                    v270 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_735;
                    }
                    if ((NativeSupport.raw(a1, v427, Pl.class)) == 0) {
                        // goto LABEL_736;
                    }
                    // goto LABEL_427;
                }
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
                    v641 = env;
                    if (NullPointerException.class == 0) {
                        v445 = NativeSupport.raw(a1);
                        // goto LABEL_425;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_424;
                // label LABEL_485:
                v508 = NativeSupport.exceptionOccurred();
                // label LABEL_662:
                if ((v508 instanceof Pl) == 0) {
                    // goto LABEL_678;
                }
                // goto LABEL_428;
                v508 = NativeSupport.raw(a1);
                // goto LABEL_662;
                v426 = NativeSupport.raw(a1);
                // goto LABEL_605;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_356;
            }
        }
        // label LABEL_356:
        v371 = NativeSupport.exceptionOccurred();
        // goto LABEL_357;
        if ((v32 == 0) || (((int)v508) < 0)) {
            return 0;
        }
        if (self == 0) {
            v469 = env;
            if (NullPointerException.class == 0) {
                v467 = NativeSupport.raw(a1);
                // label LABEL_488:
                v220 = env;
                if (Pl.class == 0) {
                    // goto LABEL_565;
                }
                if ((NativeSupport.raw(a1, v467, Pl.class)) == 0) {
                    if ((v467 instanceof Pl) == 0) {
                        // goto LABEL_736;
                    }
                    // label LABEL_427:
                    // label LABEL_428:
                    if (((int)(NativeSupport.raw(639, v772))) != 0) {
                        // goto LABEL_429;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_612;
                    }
                    if (lookup == 0) {
                        // goto LABEL_612;
                    }
                    v462 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_445;
                    }
                    // goto LABEL_612;
                    v448 = env;
                    if (Class.class == 0) {
                        // goto LABEL_517;
                    }
                    v512 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v448 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_517;
                    }
                    NativeSupport.raw(a1, v512, 0, MethodHandles.Lookup.class);
                    v448 = env;
                    if (String.class == 0) {
                        // goto LABEL_517;
                    }
                    NativeSupport.raw(a1, v512, 1, String.class);
                    v448 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_517;
                    }
                    NativeSupport.raw(a1, v512, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // label LABEL_612:
                        v547 = NativeSupport.exceptionOccurred();
                        // goto LABEL_613;
                    }
                    v519 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_445;
                    }
                    // goto LABEL_445;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_445;
                    }
                    v521 = env;
                    if (self.findStatic == 0) {
                        v463 = NativeSupport.raw(a1);
                        // goto LABEL_446;
                    }
                    v762 = NativeSupport.raw(a1, "f");
                    v462.findStatic();
                    if (NativeSupport.hasException()) {
                        // label LABEL_445:
                        v463 = NativeSupport.exceptionOccurred();
                        // label LABEL_446:
                        v270 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_735;
                        }
                        v465 = NativeSupport.raw(a1, v463, Pl.class);
                        // goto LABEL_448;
                    }
                    v527 = env;
                    v528 = NativeSupport.raw(a1, 3, Class.class, 0, v762, v519, MethodHandles.Lookup.class);
                    v527 = env;
                    NativeSupport.raw(a1, v528, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_516;
                    }
                    v533 = env;
                    if (Long.TYPE == 0) {
                        v546 = NativeSupport.raw(a1);
                        // goto LABEL_668;
                    }
                    v535 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v528[1] = v535;
                    v528[2] = Long.TYPE;
                    // label LABEL_516:
                    // label LABEL_668:
                    if ((v546 instanceof Pl) == 0) {
                        // goto LABEL_678;
                    }
                    // label LABEL_616:
                    if (((int)(NativeSupport.raw(641, v772))) == 0) {
                        v658 = Object.lookup();
                        return 0;
                        v660 = new Class[3];
                        v660[0] = MethodHandles.Lookup.class;
                        v660[1] = String.class;
                        v660[2] = MethodType.class;
                        v667 = MethodType.methodType();
                        return 0;
                        v658.findStatic();
                        return 0;
                        v672 = new Class[3];
                        v672[0] = Object.class;
                        v672[1] = Long.TYPE;
                        v672[2] = Long.TYPE;
                        v681 = MethodType.methodType();
                        v683 = new Object[3];
                        v683[0] = v658;
                        v683[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                        v683[2] = v681;
                        v772 = InternalUtil.invokeMethodHandle();
                        v772 = InternalUtil.spreadOf();
                        v689 = NewGlobalRef(v772);
                        v772 = sub_46EF4360ED20(a1, 641, v689);
                    }
                    // label LABEL_618:
                    v646 = new Object[3];
                    v646[0] = v546;
                    v651 = Long.valueOf();
                    v646[1] = v651;
                    v652 = Long.valueOf();
                    v646[2] = v652;
                    v656 = InternalUtil.invokeSpread();
                    if (v656 == 0) {
                        // goto LABEL_627;
                    }
                    // goto LABEL_279;
                    v527 = env;
                    v540 = NativeSupport.raw(a1, 3, Object.class, 0, v528);
                    v540[0] = v462;
                    v540[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                    v540[2] = v538;
                    v772 = InternalUtil.invokeMethodHandle();
                    v772 = InternalUtil.spreadOf();
                    v695 = NewGlobalRef(v772);
                    v772 = sub_46EF4360ED20(a1, 639, v695);
                    // label LABEL_429:
                    v448 = env;
                    v449 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v449[0] = v656;
                    v455 = Long.valueOf();
                    v449[1] = v455;
                    v456 = Long.valueOf();
                    v449[2] = v456;
                    v460 = InternalUtil.invokeSpread();
                    if (v460 != 0) {
                        Throw();
                    } else {
                        v643 = env;
                        if (NullPointerException.class == 0) {
                            v547 = NativeSupport.raw(a1);
                            // goto LABEL_613;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_612;
                    // label LABEL_517:
                    v547 = NativeSupport.raw(a1);
                    // label LABEL_613:
                    v270 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_735;
                    }
                    if ((NativeSupport.raw(a1, v547, Pl.class)) == 0) {
                        // goto LABEL_736;
                    }
                    // goto LABEL_615;
                    // goto LABEL_516;
                    v546 = NativeSupport.raw(a1);
                    // goto LABEL_668;
                    // label LABEL_599:
                    NativeSupport.exceptionOccurred();
                    // goto LABEL_566;
                }
                // goto LABEL_406;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_457:
                v427 = NativeSupport.exceptionOccurred();
                v220 = env;
                if (Pl.class == 0) {
                    // goto LABEL_565;
                }
                if ((NativeSupport.raw(a1, v427, Pl.class)) == 0) {
                    if ((v427 instanceof Pl) == 0) {
                        // goto LABEL_736;
                    }
                    // goto LABEL_427;
                }
                // goto LABEL_406;
            }
        }
        v467 = NativeSupport.exceptionOccurred();
        // goto LABEL_488;
        v773 = NativeSupport.getField(v460, v51);
        if (NativeSupport.hasException()) {
            // goto LABEL_457;
        }
        if (((int)(NativeSupport.raw(637, v772))) != 0) {
            // goto LABEL_66;
        }
        if (Object.class == 0) {
            // goto LABEL_521;
        }
        if (lookup == 0) {
            // goto LABEL_521;
        }
        v549 = Object.lookup();
        // goto LABEL_521;
        v555 = env;
        if (Class.class == 0) {
            // goto LABEL_554;
        }
        v556 = NativeSupport.raw(a1, 3, Class.class, 0);
        v555 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_554;
        }
        NativeSupport.raw(a1, v556, 0, MethodHandles.Lookup.class);
        v555 = env;
        if (String.class == 0) {
            // goto LABEL_554;
        }
        NativeSupport.raw(a1, v556, 1, String.class);
        v555 = env;
        if (MethodType.class == 0) {
            // goto LABEL_554;
        }
        NativeSupport.raw(a1, v556, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_521;
        }
        v562 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_521;
        }
        // goto LABEL_521;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_521;
        }
        v564 = env;
        if (self.findStatic == 0) {
            v550 = NativeSupport.raw(a1);
            // goto LABEL_522;
        }
        v764 = NativeSupport.raw(a1, "f");
        v780 = v549.findStatic();
        // goto LABEL_521;
        v555 = env;
        // label LABEL_554:
        v550 = NativeSupport.raw(a1);
        // goto LABEL_522;
        NativeSupport.raw(a1, v568, 0, v569);
        if (Long.class == 0) {
            // goto LABEL_521;
        }
        v573 = env;
        if (Long.TYPE == 0) {
            v550 = NativeSupport.raw(a1);
            // label LABEL_522:
            v220 = env;
            if ((NativeSupport.raw(a1, v550, Pl.class)) == 0) {
                if ((v550 instanceof Pl) == 0) {
                    // goto LABEL_736;
                }
                // label LABEL_615:
                // goto LABEL_616;
            }
            // goto LABEL_427;
            // label LABEL_565:
            NativeSupport.raw(a1);
            // label LABEL_566:
            // goto LABEL_736;
        }
        v575 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v568[1] = v575;
        v568[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_521;
        }
        v578 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_521;
        }
        v555 = env;
        if (Object.class == 0) {
            // goto LABEL_554;
        }
        v580 = NativeSupport.raw(a1, 3, Object.class, 0, v568);
        v580[0] = v549;
        v580[1] = "\u00fa";
        v580[2] = v578;
        if (InternalUtil.class == 0) {
            // goto LABEL_521;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_521;
        }
        v772 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_521;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_521;
        }
        v772 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_521;
        }
        v586 = NewGlobalRef(v772);
        v772 = sub_46EF4360ED20(a1, 637, v586);
        // label LABEL_66:
        v53 = env;
        if (Object.class == 0) {
            v553 = NativeSupport.raw(a1);
            // goto LABEL_562;
        }
        v54 = NativeSupport.raw(a1, 3, Object.class, 0);
        v54[0] = arg0[0];
        if (Long.class == 0) {
            // goto LABEL_561;
        }
        if (Long.class == 0) {
            // goto LABEL_561;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_561;
        }
        v60 = Long.valueOf();
        v54[1] = v60;
        if (NativeSupport.hasException()) {
            // goto LABEL_521;
        }
        v61 = Long.valueOf();
        v54[2] = v61;
        if (NativeSupport.hasException()) {
            // goto LABEL_521;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_561;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_561;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_561;
        }
        v65 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_521;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_521;
        }
        if (List.class == 0) {
            // goto LABEL_561;
        }
        if (self.size == 0) {
            // goto LABEL_561;
        }
        if (v65 == 0) {
            v591 = env;
            if (NullPointerException.class == 0) {
                v553 = NativeSupport.raw(a1);
                // label LABEL_562:
                v220 = env;
                if ((NativeSupport.raw(a1, v553, Pl.class)) == 0) {
                    v465 = v553 instanceof Pl;
                    // label LABEL_448:
                    if (v465 == 0) {
                        // goto LABEL_736;
                    }
                    // goto LABEL_615;
                }
                // goto LABEL_427;
                // goto LABEL_565;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_561:
            v553 = NativeSupport.exceptionOccurred();
            // goto LABEL_562;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_521:
            v550 = NativeSupport.exceptionOccurred();
            // goto LABEL_522;
        }
        if (((int)v550) >= ((int)(v65.size()))) {
            return 0;
        }
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(643, v772))) == 0) {
            v70 = Object.lookup();
            return 0;
            v72 = new Class[3];
            v72[0] = MethodHandles.Lookup.class;
            v72[1] = String.class;
            v72[2] = MethodType.class;
            v78 = MethodType.methodType();
            return 0;
            v780 = v70.findStatic();
            return 0;
            v83 = new Class[4];
            v83[0] = Object.class;
            v83[1] = Integer.TYPE;
            v83[2] = Long.TYPE;
            v83[3] = Long.TYPE;
            v96 = MethodType.methodType();
            v98 = new Object[3];
            v98[0] = v70;
            v98[1] = "\u00fa";
            v98[2] = v96;
            v772 = InternalUtil.invokeMethodHandle();
            v772 = InternalUtil.spreadOf();
            v104 = NewGlobalRef(v772);
            v772 = sub_46EF4360ED20(a1, 643, v104);
        }
        v106 = new Object[4];
        v106[0] = arg0[0];
        v110 = Integer.valueOf();
        v106[1] = v110;
        v115 = Long.valueOf();
        v106[2] = v115;
        v116 = Long.valueOf();
        v106[3] = v116;
        v120 = InternalUtil.invokeSpread();
        if (Object.class == 0) {
            // goto LABEL_557;
        }
        // goto LABEL_557;
        v775 = 2;
        if (v773 == 0) {
            // goto LABEL_555;
        }
        v773[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_557;
        }
        if (Long.class == 0) {
            // goto LABEL_557;
        }
        if (Long.class == 0) {
            // goto LABEL_557;
        }
        v128 = env;
        if (Long.valueOf == 0) {
            v589 = NativeSupport.raw(a1);
            // goto LABEL_568;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_557;
        }
        v129 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] v20 ^ 0x3C48E6F1506E[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_557;
        }
        if (v120 == 0) {
            // goto LABEL_555;
        }
        v120[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_557;
        }
        if (zi.class == 0) {
            // goto LABEL_557;
        }
        if (self.Z == 0) {
            // goto LABEL_557;
        }
        if (self == 0) {
            // label LABEL_555:
            v588 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_557;
            v589 = NativeSupport.raw(a1);
            // label LABEL_568:
            v270 = env;
            if (Pl.class == 0) {
                // goto LABEL_735;
            }
            if ((NativeSupport.raw(a1, v589, Pl.class)) == 0) {
                // goto LABEL_736;
            }
            if (((int)(NativeSupport.raw(645, v772))) != 0) {
                // label LABEL_680:
                v599 = env;
                v701 = NativeSupport.raw(a1, 3, Object.class, 0);
                v701[0] = v589;
                v707 = Long.valueOf();
                v701[1] = v707;
                v708 = Long.valueOf();
                v701[2] = v708;
                v712 = InternalUtil.invokeSpread();
                if (v712 != 0) {
                    Throw();
                } else {
                    v714 = env;
                    if (NullPointerException.class == 0) {
                        v696 = NativeSupport.raw(a1);
                        // label LABEL_701:
                        v270 = env;
                        if ((NativeSupport.raw(a1, v696, Pl.class)) != 0) {
                            // goto LABEL_704;
                        }
                        // label LABEL_736:
                        v283 = env;
                        // goto LABEL_737;
                        // label LABEL_735:
                        NativeSupport.raw(a1);
                        // goto LABEL_736;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // label LABEL_699:
                v696 = NativeSupport.exceptionOccurred();
                // goto LABEL_701;
                // goto LABEL_696;
            }
            if (Object.class == 0) {
                // goto LABEL_699;
            }
            if (lookup == 0) {
                // goto LABEL_699;
            }
            v597 = Object.lookup();
            // goto LABEL_699;
            v599 = env;
            if (Class.class == 0) {
                // goto LABEL_696;
            }
            v600 = NativeSupport.raw(a1, 3, Class.class, 0);
            v599 = env;
            // label LABEL_696:
            v696 = NativeSupport.raw(a1);
            // goto LABEL_701;
            NativeSupport.raw(a1, v600, 2, v603);
            if (methodType == 0) {
                // goto LABEL_699;
            }
            v607 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_699;
            }
            // goto LABEL_699;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_699;
            }
            v609 = env;
            if (self.findStatic == 0) {
                v696 = NativeSupport.raw(a1);
                // goto LABEL_701;
            }
            v765 = NativeSupport.raw(a1, "f");
            v779 = v597.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_699;
            }
            v615 = env;
            v616 = NativeSupport.raw(a1, 3, Class.class, 0, v765, v607, MethodHandles.Lookup.class);
            v615 = env;
            NativeSupport.raw(a1, v616, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_598:
                v634 = NativeSupport.exceptionOccurred();
                // goto LABEL_676;
            }
            v621 = env;
            if (Long.TYPE == 0) {
                v634 = NativeSupport.raw(a1);
                // label LABEL_676:
                if ((v634 instanceof Pl) != 0) {
                    // label LABEL_704:
                    if (((int)(NativeSupport.raw(646, v772))) == 0) {
                        v718 = Object.lookup();
                        return 0;
                        v720 = new Class[3];
                        v720[0] = MethodHandles.Lookup.class;
                        v720[1] = String.class;
                        v720[2] = MethodType.class;
                        v727 = MethodType.methodType();
                        return 0;
                        v718.findStatic();
                        return 0;
                        v732 = new Class[3];
                        v732[0] = Object.class;
                        v732[1] = Long.TYPE;
                        v732[2] = Long.TYPE;
                        v741 = MethodType.methodType();
                        v743 = new Object[3];
                        v743[0] = v718;
                        v743[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                        v743[2] = v741;
                        v772 = InternalUtil.invokeMethodHandle();
                        v772 = InternalUtil.spreadOf();
                        v749 = NewGlobalRef(v772);
                        v772 = sub_46EF4360ED20(a1, 646, v749);
                    }
                    // goto LABEL_618;
                }
                // label LABEL_678:
                v283 = env;
                // goto LABEL_737;
            }
            v623 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v616[1] = v623;
            v616[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_598;
            }
            v626 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_598;
            }
            v615 = env;
            v628 = NativeSupport.raw(a1, 3, Object.class, 0, v616);
            v628[0] = v597;
            v628[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v628[2] = v626;
            if (InternalUtil.class == 0) {
                // goto LABEL_598;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_598;
            }
            v772 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_598;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_598;
            }
            v772 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_598;
            }
            v699 = NewGlobalRef(v772);
            v772 = sub_46EF4360ED20(a1, 645, v699);
            // goto LABEL_680;
            v634 = NativeSupport.raw(a1);
            // goto LABEL_676;
            // goto LABEL_599;
        }
        v773 = v634.Z(0x248FB84C7349DF10);
        if (NativeSupport.hasException()) {
            // label LABEL_557:
            v589 = NativeSupport.exceptionOccurred();
            // goto LABEL_568;
        }
        if (((int)v773) == 0) {
            return 0;
        }
        v773 = 0;
        if (((int)(NativeSupport.raw(647, v772))) == 0) {
            v134 = Object.lookup();
            return 0;
            v136 = new Class[3];
            v136[0] = MethodHandles.Lookup.class;
            v136[1] = String.class;
            v136[2] = MethodType.class;
            v143 = MethodType.methodType();
            return 0;
            v134.findStatic();
            v151 = new Class[3];
            v151[0] = Object.class;
            v151[1] = Long.TYPE;
            v151[2] = Long.TYPE;
            v160 = MethodType.methodType();
            v162 = new Object[3];
            v162[0] = v134;
            v162[1] = "\u00fa";
            v162[2] = v160;
            v772 = InternalUtil.invokeMethodHandle();
            v772 = InternalUtil.spreadOf();
            v168 = NewGlobalRef(v772);
            v772 = sub_46EF4360ED20(a1, 647, v168);
        }
        v170 = new Object[3];
        v170[0] = v120;
        v175 = Long.valueOf();
        v170[1] = v175;
        v176 = Long.valueOf();
        v170[2] = v176;
        v180 = InternalUtil.invokeSpread();
        v773 = NativeSupport.raw(a1, (int)v773);
    }

    // native EA: 0x46ef431a0330  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean V(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallStaticObjectMethodA x1, ExceptionCheck x175, ExceptionClear x23, ExceptionOccurred x63, GetArrayLength x2, GetIntField x3, GetObjectArrayElement x2, GetObjectField x2, GetStaticLongField x1, GetStaticObjectField x37, IsInstanceOf x26, NewGlobalRef x16, NewObjectArray x64, NewStringUTF x32, SetObjectArrayElement x190, Throw x7, ThrowNew x13
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef431aa6d0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean Z(Object[] arg0) {
            byte v14;
            long v21;
            long v26;
            long v27;
            long v31;
            long v33;
            long v34;
            long v39;
            long v40;
            long v44;
            byte v46;
            long v48;
            long v49;
            long v55;
            long v56;
            long v60;
            byte v62;
            long v64;
            long v65;
            long v71;
            long v72;
            long v76;
            long v80;
            long v83;
            long v88;
            long v92;
            long v98;
            long v101;
            long v103;
            long v109;
            long v111;
            long v112;
            long v113;
            long v115;
            long v118;
            long v119;
            long v125;
            long v126;
            long v130;
            long v132;
            long v133;
            long v135;
            long v136;
            long v138;
            long v139;
            byte v143;
            long v147;
            long v148;
            long v154;
            long v158;
            long v163;
            long v165;
            long v166;
            long v170;
            long v174;
            long v176;
            long v182;
            long v184;
            long v190;
            long v194;
            long v200;
            long v202;
            long v205;
            long v210;
            long v214;
            long v216;
            long v222;
            long v224;
            long v226;
            long v232;
            long v233;
            long v237;
            long v239;
            long v241;
            long v248;
            long v253;
            long v256;
            long v264;
            long v266;
            long v272;
            long v274;
            long v277;
            long v281;
            long v283;
            long v288;
            long v289;
            long v294;
            long v296;
            long v300;
            long v301;
            long v304;
            long v310;
            long v311;
            long v315;
            long v320;
            long v322;
            long v329;
            long v334;
            long v337;
            long v345;
            long v347;
            long v353;
            long v355;
            long v357;
            long v359;
            long v365;
            long v367;
            long v371;
            long v373;
            long v379;
            long v383;
            long v385;
            long v391;
            long v395;
            long v396;
            long v402;
            long v403;
            long v407;
            long v409;
            long v410;
            long v411;
            long v416;
            long v418;
            long v421;
            long v425;
            long v427;
            long v432;
            long v433;
            long v434;
            long v438;
            long v440;
            long v443;
            long v445;
            long v446;
            long v452;
            long v455;
            long v461;
            long v462;
            long v467;
            long v469;
            long v476;
            long v481;
            long v490;
            long v492;
            long v498;
            long v500;
            long v506;
            long v509;
            long v510;
            long v513;
            long v520;
            long v525;
            long v531;
            long v532;
            long v533;
            long v534;
            long v535;

        if (arg0 == 0) {
            // goto LABEL_265;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_266;
        }
        if ((arg0[2] instanceof Pg) == 0) {
            // goto LABEL_75;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof Pg) == 0) {
            // label LABEL_75:
            // label LABEL_76:
            // goto LABEL_266;
        }
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        v14 = arg0[1] instanceof Long;
        if (v14 == 0) {
            // goto LABEL_76;
        }
        if (arg0[1] == 0) {
            // label LABEL_265:
            // label LABEL_266:
            return false;
        }
        arg0[1].longValue();
        if (((int)(NativeSupport.raw(650, v531))) == 0) {
            v532 = Object.lookup();
            return false;
            v80 = new Class[3];
            v83 = env;
            NativeSupport.raw(a1, v80, 0, MethodHandles.Lookup.class);
            v80[1] = String.class;
            v80[2] = MethodType.class;
            v88 = MethodType.methodType();
            v532 = v532.findStatic();
            return false;
            v92 = new Class[2];
            v98 = GetStaticObjectField(Long.class);
            v92[0] = v98;
            v92[1] = Long.TYPE;
            v101 = MethodType.methodType();
            v103 = new Object[3];
            v103[0] = v532;
            v103[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v103[2] = v101;
            v531 = InternalUtil.invokeMethodHandle();
            v531 = InternalUtil.spreadOf();
            v109 = NewGlobalRef(v531);
            v531 = sub_46EF4360ED20(a1, 650, v109);
        }
        v21 = new Object[2];
        v26 = Long.valueOf();
        v21[0] = v26;
        v27 = Long.valueOf();
        v21[1] = v27;
        v31 = InternalUtil.invokeSpread();
        if (v31 == 0) {
            // goto LABEL_60;
        }
        if (((int)(NativeSupport.raw(651, v531))) != 0) {
            // goto LABEL_31;
        }
        // label LABEL_107:
        v112 = NativeSupport.exceptionOccurred();
        // goto LABEL_108;
        v147 = env;
        if (Class.class == 0) {
            // goto LABEL_229;
        }
        v148 = NativeSupport.raw(a1, 3, Class.class, 0);
        v147 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_229;
        }
        NativeSupport.raw(a1, v148, 0, MethodHandles.Lookup.class);
        v147 = env;
        if (String.class == 0) {
            // goto LABEL_229;
        }
        NativeSupport.raw(a1, v148, 1, String.class);
        v147 = env;
        if (MethodType.class == 0) {
            // goto LABEL_229;
        }
        NativeSupport.raw(a1, v148, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_107;
        }
        v154 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        if (zi.class == 0) {
            // goto LABEL_107;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_107;
        }
        v158 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, "f");
            v111.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_107;
            }
            if (Boolean.class == 0) {
                // goto LABEL_107;
            }
            v163 = env;
            v533 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v147 = env;
            // label LABEL_229:
            v112 = NativeSupport.raw(a1);
            // goto LABEL_108;
            NativeSupport.raw(a1, v165, 0, v166);
            if (Long.class == 0) {
                // goto LABEL_107;
            }
            v163 = env;
            v170 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v165[1] = v170;
            v165[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_107;
            }
            v174 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_107;
            }
            v147 = env;
            v176 = NativeSupport.raw(a1, 3, Object.class, 0, v165, v154);
            v176[0] = v111;
            v176[1] = "\u00fa";
            v176[2] = v174;
            v531 = InternalUtil.invokeMethodHandle();
            v531 = InternalUtil.spreadOf();
            v182 = NewGlobalRef(v531);
            v531 = sub_46EF4360ED20(a1, 651, v182);
            // label LABEL_31:
            v33 = env;
            if (Object.class == 0) {
                v113 = NativeSupport.raw(a1);
                v115 = env;
                if (Pl.class == 0) {
                    // goto LABEL_353;
                }
                if ((NativeSupport.raw(a1, v113, Pl.class)) == 0) {
                    v143 = v113 instanceof Pl;
                    // goto LABEL_252;
                }
                // label LABEL_110:
                if (((int)(NativeSupport.raw(654, v531))) != 0) {
                    // goto LABEL_111;
                }
                if (Object.class == 0) {
                    // goto LABEL_129;
                }
                if (lookup == 0) {
                    // goto LABEL_129;
                }
                v138 = Object.lookup();
                // goto LABEL_129;
                v118 = env;
                if (Class.class == 0) {
                    // goto LABEL_249;
                }
                v274 = NativeSupport.raw(a1, 3, Class.class, 0);
                v118 = env;
                // label LABEL_249:
                v133 = NativeSupport.raw(a1);
                // goto LABEL_250;
                NativeSupport.raw(a1, v274, 2, v277);
                if (methodType == 0) {
                    // goto LABEL_129;
                }
                v281 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_129;
                }
                // goto LABEL_129;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_129;
                }
                v283 = env;
                if (self.findStatic == 0) {
                    v133 = NativeSupport.raw(a1);
                    // goto LABEL_250;
                }
                v520 = NativeSupport.raw(a1, "f");
                v138.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_129;
                }
                if (Pl.class == 0) {
                    // goto LABEL_387;
                }
                v288 = env;
                v289 = NativeSupport.raw(a1, 3, Class.class, 0, v520, v281, MethodHandles.Lookup.class);
                v288 = env;
                NativeSupport.raw(a1, v289, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_248;
                }
                v294 = env;
                if (Long.TYPE == 0) {
                    v301 = NativeSupport.raw(a1);
                    // goto LABEL_441;
                }
                v296 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v289[1] = v296;
                v289[2] = Long.TYPE;
                // label LABEL_248:
                // label LABEL_441:
                v139 = env;
                // goto LABEL_131;
                v288 = env;
                v500 = NativeSupport.raw(a1, 3, Object.class, 0, v289);
                v500[0] = v138;
                v500[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                v500[2] = v300;
                v531 = InternalUtil.invokeMethodHandle();
                v531 = InternalUtil.spreadOf();
                v506 = NewGlobalRef(v531);
                v531 = sub_46EF4360ED20(a1, 654, v506);
                // label LABEL_111:
                v118 = env;
                v119 = NativeSupport.raw(a1, 3, Object.class, 0);
                v119[0] = v301;
                v125 = Long.valueOf();
                v119[1] = v125;
                v126 = Long.valueOf();
                v119[2] = v126;
                v130 = InternalUtil.invokeSpread();
                v132 = env;
                if (NativeSupport.hasException()) {
                    v133 = NativeSupport.raw(a1);
                    // label LABEL_250:
                    v224 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_402;
                    }
                    v143 = NativeSupport.raw(a1, v133, Pl.class);
                    // goto LABEL_252;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v130 != 0) {
                        Throw(v130);
                    } else {
                        v355 = env;
                        if (NullPointerException.class == 0) {
                            v133 = NativeSupport.raw(a1);
                            // goto LABEL_250;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                // label LABEL_129:
                v133 = NativeSupport.exceptionOccurred();
                // goto LABEL_250;
                // goto LABEL_249;
                // goto LABEL_248;
                v301 = NativeSupport.raw(a1);
                // goto LABEL_441;
            }
            v34 = NativeSupport.raw(a1, 3, Object.class, 0, v21);
            v34[0] = arg0[0];
            v39 = Long.valueOf();
            v34[1] = v39;
            v40 = Long.valueOf();
            v34[2] = v40;
            v44 = InternalUtil.invokeSpread();
            v46 = v44.booleanValue();
            if (v46 != 0) {
                return false;
            }
            if (((int)(NativeSupport.raw(657, v531))) != 0) {
                // label LABEL_46:
                v48 = env;
                v49 = NativeSupport.raw(a1, 3, Object.class, 0);
                v49[0] = arg0[2];
                v55 = Long.valueOf();
                v49[1] = v55;
                v56 = Long.valueOf();
                v49[2] = v56;
                v60 = InternalUtil.invokeSpread();
                v62 = v60.booleanValue();
                if (v62 != 0) {
                    return false;
                }
                // label LABEL_60:
                if (((int)(NativeSupport.raw(662, v531))) != 0) {
                    // goto LABEL_61;
                }
                // label LABEL_125:
                v136 = NativeSupport.exceptionOccurred();
                // goto LABEL_188;
                v64 = env;
                v184 = NativeSupport.raw(a1, 3, Class.class, 0);
                v64 = env;
                NativeSupport.raw(a1, v184, 0, MethodHandles.Lookup.class);
                v64 = env;
                NativeSupport.raw(a1, v184, 1, String.class);
                v64 = env;
                NativeSupport.raw(a1, v184, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_125;
                }
                v190 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_125;
                }
                if (zi.class == 0) {
                    // goto LABEL_125;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_125;
                }
                v194 = env;
                if (self.findStatic != 0) {
                    NativeSupport.raw(a1, "f");
                    v533 = v135.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_125;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_125;
                    }
                    v200 = env;
                    v534 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                    v64 = env;
                    if (Class.class == 0) {
                        // goto LABEL_187;
                    }
                    v202 = NativeSupport.raw(a1, 4, Class.class, 0);
                    v64 = env;
                    if (Object.class == 0) {
                        // goto LABEL_187;
                    }
                    NativeSupport.raw(a1, v202, 0, Object.class);
                    v205 = env;
                    NativeSupport.raw(a1, v202, 1, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_125;
                    }
                    v200 = env;
                    v210 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v202[2] = v210;
                    v202[3] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_125;
                    }
                    v214 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_125;
                    }
                    v64 = env;
                    v216 = NativeSupport.raw(a1, 3, Object.class, 0, v202, v190);
                    v216[0] = v135;
                    v216[1] = "\u00fa";
                    v216[2] = v214;
                    v531 = InternalUtil.invokeMethodHandle();
                    v531 = InternalUtil.spreadOf();
                    v222 = NewGlobalRef(v531);
                    v531 = sub_46EF4360ED20(a1, 662, v222);
                    // label LABEL_61:
                    v64 = env;
                    v65 = NativeSupport.raw(a1, 4, Object.class, 0);
                    v65[0] = arg0[0];
                    v65[1] = arg0[2];
                    v71 = Long.valueOf();
                    v65[2] = v71;
                    v72 = Long.valueOf();
                    v65[3] = v72;
                    v76 = InternalUtil.invokeSpread();
                    v76.booleanValue();
                    return false;
                    // goto LABEL_125;
                    // goto LABEL_187;
                    // goto LABEL_125;
                    // goto LABEL_187;
                    v136 = NativeSupport.raw(a1);
                } else {
                    v136 = NativeSupport.raw(a1);
                }
                // label LABEL_188:
                v224 = env;
                if ((NativeSupport.raw(a1, v136, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(664, v531))) == 0) {
                        v239 = Object.lookup();
                        return false;
                        v241 = new Class[3];
                        v241[0] = MethodHandles.Lookup.class;
                        v241[1] = String.class;
                        v241[2] = MethodType.class;
                        v248 = MethodType.methodType();
                        return false;
                        v239.findStatic();
                        return false;
                        v253 = new Class[3];
                        v256 = env;
                        NativeSupport.raw(a1, v253, 0, Object.class);
                        v253[1] = Long.TYPE;
                        v253[2] = Long.TYPE;
                        v264 = MethodType.methodType();
                        v266 = new Object[3];
                        v266[0] = v239;
                        v266[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                        v266[2] = v264;
                        v531 = InternalUtil.invokeMethodHandle();
                        v531 = InternalUtil.spreadOf();
                        v272 = NewGlobalRef(v531);
                        v531 = sub_46EF4360ED20(a1, 664, v272);
                    }
                    v226 = new Object[3];
                    v226[0] = v136;
                    v232 = Long.valueOf();
                    v226[1] = v232;
                    v233 = Long.valueOf();
                    v226[2] = v233;
                    v237 = InternalUtil.invokeSpread();
                    // label LABEL_263:
                    if (v237 != 0) {
                        // label LABEL_264:
                        v315 = env;
                        // label LABEL_404:
                        NativeSupport.raw(a1, v237);
                        return false;
                    }
                    // goto LABEL_265;
                }
                // label LABEL_403:
                v315 = env;
                // goto LABEL_404;
                // label LABEL_402:
                NativeSupport.raw(a1);
                // goto LABEL_403;
                // label LABEL_187:
                v136 = NativeSupport.raw(a1);
                // goto LABEL_188;
                // goto LABEL_309;
                // goto LABEL_338;
            }
            // label LABEL_309:
            v357 = NativeSupport.exceptionOccurred();
            // goto LABEL_339;
            v48 = env;
            v359 = NativeSupport.raw(a1, 3, Class.class, 0);
            v48 = env;
            NativeSupport.raw(a1, v359, 0, MethodHandles.Lookup.class);
            v48 = env;
            NativeSupport.raw(a1, v359, 1, String.class);
            v48 = env;
            NativeSupport.raw(a1, v359, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_309;
            }
            v365 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_309;
            }
            // goto LABEL_309;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_309;
            }
            v367 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, "f");
                v534 = v253.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_309;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_309;
                }
                v371 = env;
                v535 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v48 = env;
                if (Class.class == 0) {
                    // goto LABEL_338;
                }
                v373 = NativeSupport.raw(a1, 3, Class.class, 0);
                v48 = env;
                if (Object.class == 0) {
                    // goto LABEL_338;
                }
                NativeSupport.raw(a1, v373, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_309;
                }
                v371 = env;
                v379 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v373[1] = v379;
                v373[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_309;
                }
                v383 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_309;
                }
                v48 = env;
                v385 = NativeSupport.raw(a1, 3, Object.class, 0, v373, v365);
                v385[0] = v253;
                v385[1] = "\u00fa";
                v385[2] = v383;
                v531 = InternalUtil.invokeMethodHandle();
                v531 = InternalUtil.spreadOf();
                v391 = NewGlobalRef(v531);
                v531 = sub_46EF4360ED20(a1, 657, v391);
                // goto LABEL_46;
                // goto LABEL_309;
                // goto LABEL_338;
                v357 = NativeSupport.raw(a1);
            } else {
                v357 = NativeSupport.raw(a1);
            }
            // label LABEL_339:
            v115 = env;
            if ((NativeSupport.raw(a1, v357, Pl.class)) == 0) {
                v411 = env;
                // goto LABEL_355;
            }
            if (((int)(NativeSupport.raw(659, v531))) != 0) {
                // goto LABEL_342;
            }
            if (Object.class == 0) {
                // goto LABEL_360;
            }
            if (lookup == 0) {
                // goto LABEL_360;
            }
            v416 = Object.lookup();
            // goto LABEL_360;
            v395 = env;
            if (Class.class == 0) {
                // goto LABEL_388;
            }
            v418 = NativeSupport.raw(a1, 3, Class.class, 0);
            v395 = env;
            // label LABEL_388:
            v410 = NativeSupport.raw(a1);
            // goto LABEL_389;
            NativeSupport.raw(a1, v418, 2, v421);
            if (methodType == 0) {
                // goto LABEL_360;
            }
            v425 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_360;
            }
            // goto LABEL_360;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_360;
            }
            v427 = env;
            if (self.findStatic == 0) {
                v410 = NativeSupport.raw(a1);
                // goto LABEL_389;
            }
            v525 = NativeSupport.raw(a1, "f");
            v533 = v416.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_360;
            }
            v432 = env;
            NativeSupport.raw(a1, v433, 0, v434);
            if (Long.class != 0) {
                v438 = env;
                v440 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v433[1] = v440;
                v433[2] = Long.TYPE;
                v443 = Object.methodType();
                v445 = env;
                if (Object.class == 0) {
                    v452 = NativeSupport.raw(a1);
                    // goto LABEL_455;
                }
                v446 = NativeSupport.raw(a1, 3, Object.class, 0, v433);
                v446[0] = v416;
                v446[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                v446[2] = v443;
                v531 = InternalUtil.invokeMethodHandle();
                v531 = InternalUtil.spreadOf();
                v513 = NewGlobalRef(v531);
                v531 = sub_46EF4360ED20(a1, 659, v513);
                // label LABEL_342:
                v395 = env;
                v396 = NativeSupport.raw(a1, 3, Object.class, 0);
                v396[0] = v357;
                v402 = Long.valueOf();
                v396[1] = v402;
                v403 = Long.valueOf();
                v396[2] = v403;
                v407 = InternalUtil.invokeSpread();
                v409 = env;
                if (NativeSupport.hasException()) {
                    v410 = NativeSupport.raw(a1);
                    // label LABEL_389:
                    v224 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_402;
                    }
                    if ((NativeSupport.raw(a1, v410, Pl.class)) == 0) {
                        // goto LABEL_403;
                    }
                    // goto LABEL_391;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v407 != 0) {
                        Throw(v407);
                    } else {
                        v509 = env;
                        if (NullPointerException.class == 0) {
                            v410 = NativeSupport.raw(a1);
                            // goto LABEL_389;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                // label LABEL_360:
                v410 = NativeSupport.exceptionOccurred();
                // goto LABEL_389;
                // goto LABEL_388;
                v452 = NativeSupport.exceptionOccurred();
                // label LABEL_455:
                v411 = env;
                // goto LABEL_456;
                v510 = NativeSupport.raw(a1);
            } else {
                v510 = NativeSupport.exceptionOccurred();
            }
            v411 = env;
            // label LABEL_456:
            // label LABEL_355:
            if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                // goto LABEL_403;
            }
            // label LABEL_391:
            if (((int)(NativeSupport.raw(661, v531))) == 0) {
                v467 = Object.lookup();
                return false;
                v469 = new Class[3];
                v469[0] = MethodHandles.Lookup.class;
                v469[1] = String.class;
                v469[2] = MethodType.class;
                v476 = MethodType.methodType();
                return false;
                v532 = v467.findStatic();
                v481 = new Class[3];
                v481[0] = Object.class;
                v481[1] = Long.TYPE;
                v481[2] = Long.TYPE;
                v490 = MethodType.methodType();
                v492 = new Object[3];
                v492[0] = v467;
                v492[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                v492[2] = v490;
                v531 = InternalUtil.invokeMethodHandle();
                v531 = InternalUtil.spreadOf();
                v498 = NewGlobalRef(v531);
                v531 = sub_46EF4360ED20(a1, 661, v498);
            }
            v455 = new Object[3];
            v455[0] = v510;
            v461 = Long.valueOf();
            v455[1] = v461;
            v462 = Long.valueOf();
            v455[2] = v462;
            v237 = InternalUtil.invokeSpread();
            // goto LABEL_263;
            return false;
            // label LABEL_387:
            v237 = NativeSupport.exceptionOccurred();
            // goto LABEL_264;
            // label LABEL_353:
            NativeSupport.raw(a1);
            // goto LABEL_403;
            // label LABEL_338:
            v357 = NativeSupport.raw(a1);
            // goto LABEL_339;
            // goto LABEL_107;
            // goto LABEL_107;
            // goto LABEL_229;
            v112 = NativeSupport.raw(a1);
        } else {
            v112 = NativeSupport.raw(a1);
        }
        // label LABEL_108:
        v115 = env;
        if (Pl.class == 0) {
            // goto LABEL_353;
        }
        if ((NativeSupport.raw(a1, v112, Pl.class)) != 0) {
            // goto LABEL_110;
        }
        v139 = env;
        // label LABEL_131:
        v143 = NativeSupport.raw(a1, v112, Pl.class);
        // label LABEL_252:
        if (v143 == 0) {
            // goto LABEL_403;
        }
        if (((int)(NativeSupport.raw(656, v531))) == 0) {
            v320 = Object.lookup();
            return false;
            v322 = new Class[3];
            v322[0] = MethodHandles.Lookup.class;
            v322[1] = String.class;
            v322[2] = MethodType.class;
            v329 = MethodType.methodType();
            return false;
            v320.findStatic();
            return false;
            v334 = new Class[3];
            v337 = env;
            NativeSupport.raw(a1, v334, 0, Object.class);
            v334[1] = Long.TYPE;
            v334[2] = Long.TYPE;
            v345 = MethodType.methodType();
            v347 = new Object[3];
            v347[0] = v320;
            v347[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v347[2] = v345;
            v531 = InternalUtil.invokeMethodHandle();
            v531 = InternalUtil.spreadOf();
            v353 = NewGlobalRef(v531);
            v531 = sub_46EF4360ED20(a1, 656, v353);
        }
        v304 = new Object[3];
        v304[0] = v112;
        v310 = Long.valueOf();
        v304[1] = v310;
        v311 = Long.valueOf();
        v304[2] = v311;
        v237 = InternalUtil.invokeSpread();
        // goto LABEL_263;
    }

    // native EA: 0x46ef431afe80  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean W(Object[] arg0) {
            byte v13;
            long v17;
            long v24;
            long v26;
            long v31;
            long v32;
            long v36;
            long v39;
            long v40;
            long v46;
            long v47;
            long v51;
            long v54;
            long v56;
            long v59;
            long v65;
            long v68;
            long v74;
            long v77;
            long v79;
            long v85;
            long v87;
            long v88;
            long v90;
            long v96;
            long v100;
            long v105;
            long v107;
            long v112;
            long v116;
            long v118;
            long v124;
            long v127;
            long v129;
            long v130;
            long v136;
            long v137;
            long v141;
            long v143;
            long v144;
            long v146;
            long v149;
            long v153;
            long v155;
            long v160;
            long v161;
            long v167;
            long v169;
            long v172;
            long v173;
            long v177;
            long v178;
            long v184;
            long v185;
            long v189;
            long v191;
            long v192;
            long v194;
            long v201;
            long v203;
            long v208;
            long v209;
            long v215;
            long v217;
            long v220;
            long v221;
            long v225;
            long v230;
            long v231;
            long v235;
            long v236;
            long v239;
            long v241;
            long v248;
            long v253;
            long v262;
            long v264;
            long v270;
            long v272;
            long v276;
            long v278;
            long v284;
            long v289;
            long v290;
            int v294;
            long v299;
            long v305;
            long v311;
            long v312;
            long v315;
            long v316;
            long v317;
            long v319;
            long v320;

        if (arg0 == 0) {
            // goto LABEL_285;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_286;
        }
        if ((arg0[1] instanceof Pg) == 0) {
            // goto LABEL_48;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v13 = arg0[0] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_49;
        }
        if (arg0[0] == 0) {
            // goto LABEL_285;
        }
        v17 = arg0[0].longValue();
        if (arg0 == 0) {
            // goto LABEL_285;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[2] instanceof Hg) == 0) {
            // label LABEL_48:
            // label LABEL_49:
            // goto LABEL_286;
        }
        v24 = zi.e ^ v17;
        if (((int)(NativeSupport.raw(668, v316))) == 0) {
            v54 = Object.lookup();
            return false;
            v56 = new Class[3];
            v59 = env;
            NativeSupport.raw(a1, v56, 0, MethodHandles.Lookup.class);
            v56[1] = String.class;
            v56[2] = MethodType.class;
            v65 = MethodType.methodType();
            v315 = v54.findStatic();
            return false;
            v68 = new Class[2];
            v74 = GetStaticObjectField(Long.class);
            v68[0] = v74;
            v68[1] = Long.TYPE;
            v77 = MethodType.methodType();
            v79 = new Object[3];
            v79[0] = v54;
            v79[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v79[2] = v77;
            v316 = InternalUtil.invokeMethodHandle();
            v316 = InternalUtil.spreadOf();
            v85 = NewGlobalRef(v316);
            v316 = sub_46EF4360ED20(a1, 668, v85);
        }
        v26 = new Object[2];
        v31 = Long.valueOf();
        v26[0] = v31;
        v32 = Long.valueOf();
        v26[1] = v32;
        v36 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(669, v316))) != 0) {
            // goto LABEL_32;
        }
        if (Object.class == 0) {
            // goto LABEL_80;
        }
        if (lookup == 0) {
            // goto LABEL_80;
        }
        v87 = Object.lookup();
        // goto LABEL_80;
        v39 = env;
        if (Class.class == 0) {
            // goto LABEL_107;
        }
        v90 = NativeSupport.raw(a1, 3, Class.class, 0);
        v39 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_107;
        }
        NativeSupport.raw(a1, v90, 0, MethodHandles.Lookup.class);
        v39 = env;
        if (String.class == 0) {
            // goto LABEL_107;
        }
        NativeSupport.raw(a1, v90, 1, String.class);
        v39 = env;
        if (MethodType.class == 0) {
            // goto LABEL_107;
        }
        NativeSupport.raw(a1, v90, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_80;
        }
        v96 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        if (zi.class == 0) {
            // goto LABEL_80;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_80;
        }
        v100 = env;
        if (self.findStatic == 0) {
            v88 = NativeSupport.raw(a1);
            // goto LABEL_108;
        }
        NativeSupport.raw(a1, "f");
        v87.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        if (Boolean.class == 0) {
            // goto LABEL_80;
        }
        v105 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_239;
        }
        v320 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v39 = env;
        if (Class.class == 0) {
            // goto LABEL_107;
        }
        v107 = NativeSupport.raw(a1, 3, Class.class, 0);
        v39 = env;
        if (Object.class == 0) {
            // goto LABEL_107;
        }
        NativeSupport.raw(a1, v107, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_80:
            v88 = NativeSupport.exceptionOccurred();
            // goto LABEL_108;
        }
        v105 = env;
        if (Long.TYPE == 0) {
            // label LABEL_239:
            v88 = NativeSupport.raw(a1);
            // label LABEL_108:
            v127 = env;
            if (Pl.class == 0) {
                // goto LABEL_204;
            }
            if ((NativeSupport.raw(a1, v88, Pl.class)) == 0) {
                // goto LABEL_205;
            }
            if (((int)(NativeSupport.raw(671, v316))) != 0) {
                // label LABEL_111:
                v129 = env;
                v130 = NativeSupport.raw(a1, 3, Object.class, 0);
                v130[0] = v88;
                v136 = Long.valueOf();
                v130[1] = v136;
                v137 = Long.valueOf();
                v130[2] = v137;
                v141 = InternalUtil.invokeSpread();
                if (v141 != 0) {
                    Throw();
                } else {
                    v272 = env;
                    if (NullPointerException.class == 0) {
                        v144 = NativeSupport.raw(a1);
                        // goto LABEL_148;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_127;
                // goto LABEL_147;
            }
            // label LABEL_127:
            v144 = NativeSupport.exceptionOccurred();
            // label LABEL_148:
            v127 = env;
            if (Pl.class == 0) {
                // goto LABEL_204;
            }
            if ((NativeSupport.raw(a1, v144, Pl.class)) == 0) {
                // goto LABEL_205;
            }
            // goto LABEL_151;
            v129 = env;
            if (Class.class == 0) {
                // goto LABEL_147;
            }
            v146 = NativeSupport.raw(a1, 3, Class.class, 0);
            v129 = env;
            // label LABEL_147:
            v144 = NativeSupport.raw(a1);
            // goto LABEL_148;
            NativeSupport.raw(a1, v146, 2, v149);
            if (methodType == 0) {
                // goto LABEL_127;
            }
            v153 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_127;
            }
            // goto LABEL_127;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_127;
            }
            v155 = env;
            if (self.findStatic == 0) {
                v144 = NativeSupport.raw(a1);
                // goto LABEL_148;
            }
            v311 = NativeSupport.raw(a1, "f");
            v143.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_127;
            }
            if (Pl.class == 0) {
                // goto LABEL_252;
            }
            v160 = env;
            v161 = NativeSupport.raw(a1, 3, Class.class, 0, v311, v153);
            v160 = env;
            NativeSupport.raw(a1, v161, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_146;
            }
            v167 = env;
            if (Long.TYPE == 0) {
                v173 = NativeSupport.raw(a1);
                // goto LABEL_266;
            }
            v169 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v161[1] = v169;
            v161[2] = Long.TYPE;
            // label LABEL_146:
            v173 = NativeSupport.exceptionOccurred();
            // label LABEL_266:
            if ((v173 instanceof Pl) == 0) {
                // goto LABEL_299;
            }
            // label LABEL_151:
            if (((int)(NativeSupport.raw(673, v316))) != 0) {
                // goto LABEL_152;
            }
            if (Object.class == 0) {
                // goto LABEL_168;
            }
            if (lookup == 0) {
                // goto LABEL_168;
            }
            v191 = Object.lookup();
            // goto LABEL_168;
            v177 = env;
            if (Class.class == 0) {
                // goto LABEL_188;
            }
            v194 = NativeSupport.raw(a1, 3, Class.class, 0);
            v177 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_188;
            }
            NativeSupport.raw(a1, v194, 0, MethodHandles.Lookup.class);
            v177 = env;
            if (String.class == 0) {
                // goto LABEL_188;
            }
            NativeSupport.raw(a1, v194, 1, String.class);
            v177 = env;
            if (MethodType.class == 0) {
                // goto LABEL_188;
            }
            NativeSupport.raw(a1, v194, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_168;
            }
            v201 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_168;
            }
            // goto LABEL_168;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_168;
            }
            v203 = env;
            if (self.findStatic == 0) {
                v192 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v312 = NativeSupport.raw(a1, "f");
            v191.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_168;
            }
            v208 = env;
            v209 = NativeSupport.raw(a1, 3, Class.class, 0, v312, v201);
            v208 = env;
            NativeSupport.raw(a1, v209, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_187:
                v221 = NativeSupport.exceptionOccurred();
                // goto LABEL_297;
            }
            v215 = env;
            if (Long.TYPE == 0) {
                v221 = NativeSupport.raw(a1);
                // goto LABEL_297;
            }
            v217 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v209[1] = v217;
            v209[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_187;
            }
            v220 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_187;
            }
            v208 = env;
            v299 = NativeSupport.raw(a1, 3, Object.class, 0, v209);
            v299[0] = v191;
            v299[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v299[2] = v220;
            v316 = InternalUtil.invokeMethodHandle();
            v316 = InternalUtil.spreadOf();
            v305 = NewGlobalRef(v316);
            v316 = sub_46EF4360ED20(a1, 673, v305);
            // label LABEL_152:
            v177 = env;
            v178 = NativeSupport.raw(a1, 3, Object.class, 0);
            v178[0] = v173;
            if (Long.class == 0) {
                // goto LABEL_168;
            }
            if (Long.class == 0) {
                // goto LABEL_168;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_168;
            }
            v184 = Long.valueOf();
            v178[1] = v184;
            if (NativeSupport.hasException()) {
                // goto LABEL_168;
            }
            v185 = Long.valueOf();
            v178[2] = v185;
            if (NativeSupport.hasException()) {
                // goto LABEL_168;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_168;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_168;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_168;
            }
            v189 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_168;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_168;
            }
            if (v189 != 0) {
                Throw();
                // label LABEL_168:
                v192 = NativeSupport.exceptionOccurred();
                // goto LABEL_189;
            }
            v276 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_168;
            v192 = NativeSupport.raw(a1);
            // label LABEL_189:
            v127 = env;
            if ((NativeSupport.raw(a1, v192, Pl.class)) != 0) {
                // label LABEL_192:
                if (((int)(NativeSupport.raw(674, v316))) == 0) {
                    v239 = Object.lookup();
                    return false;
                    v241 = new Class[3];
                    v241[0] = MethodHandles.Lookup.class;
                    v241[1] = String.class;
                    v241[2] = MethodType.class;
                    v248 = MethodType.methodType();
                    return false;
                    v239.findStatic();
                    return false;
                    v253 = new Class[3];
                    v253[0] = Object.class;
                    v253[1] = Long.TYPE;
                    v253[2] = Long.TYPE;
                    v262 = MethodType.methodType();
                    v264 = new Object[3];
                    v264[0] = v239;
                    v264[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                    v264[2] = v262;
                    v316 = InternalUtil.invokeMethodHandle();
                    v316 = InternalUtil.spreadOf();
                    v270 = NewGlobalRef(v316);
                    v316 = sub_46EF4360ED20(a1, 674, v270);
                }
                v225 = new Object[3];
                v225[0] = v192;
                v230 = Long.valueOf();
                v225[1] = v230;
                v231 = Long.valueOf();
                v225[2] = v231;
                v235 = InternalUtil.invokeSpread();
                if (v235 == 0) {
                    // goto LABEL_285;
                }
                v236 = env;
                // label LABEL_206:
                NativeSupport.raw(a1);
                return false;
            }
            // label LABEL_205:
            v236 = env;
            // goto LABEL_206;
            // label LABEL_204:
            NativeSupport.raw(a1);
            // goto LABEL_205;
            // label LABEL_188:
            v192 = NativeSupport.raw(a1);
            // goto LABEL_189;
            // goto LABEL_187;
            v221 = NativeSupport.raw(a1);
            // label LABEL_297:
            if ((v221 instanceof Pl) != 0) {
                // goto LABEL_192;
            }
            // label LABEL_299:
            v236 = env;
            // goto LABEL_206;
            // label LABEL_252:
            NativeSupport.exceptionOccurred();
            // goto LABEL_205;
            v160 = env;
            v278 = NativeSupport.raw(a1, 3, Object.class, 0, v161);
            v278[0] = v143;
            v278[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v278[2] = v172;
            v316 = InternalUtil.invokeMethodHandle();
            v316 = InternalUtil.spreadOf();
            v284 = NewGlobalRef(v316);
            v316 = sub_46EF4360ED20(a1, 671, v284);
            // goto LABEL_111;
            // goto LABEL_146;
            v173 = NativeSupport.raw(a1);
            // goto LABEL_266;
        }
        v112 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v107[1] = v112;
        v107[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_80;
        }
        v116 = MethodType.class.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        v39 = env;
        if (Object.class == 0) {
            // goto LABEL_107;
        }
        v118 = NativeSupport.raw(a1, 3, Object.class, 0, v107, v96);
        v118[0] = v87;
        v118[1] = "\u00fa";
        v118[2] = v116;
        if (InternalUtil.class == 0) {
            // goto LABEL_80;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_80;
        }
        v316 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_80;
        }
        v316 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        v124 = NewGlobalRef(v316);
        v316 = sub_46EF4360ED20(a1, 669, v124);
        // label LABEL_32:
        v39 = env;
        if (Object.class == 0) {
            // label LABEL_107:
            v88 = NativeSupport.raw(a1);
            // goto LABEL_108;
        }
        v40 = NativeSupport.raw(a1, 3, Object.class, 0, v26);
        v40[0] = v221;
        if (Long.class == 0) {
            // goto LABEL_80;
        }
        if (Long.class == 0) {
            // goto LABEL_80;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_80;
        }
        v46 = Long.valueOf();
        v40[1] = v46;
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        v47 = Long.valueOf();
        v40[2] = v47;
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_80;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_80;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_80;
        }
        v51 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        if (Boolean.class == 0) {
            // goto LABEL_80;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_80;
        }
        v317 = (int)(v51.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        if (v36 == 0) {
            return false;
        }
        if (((int)v317) != 0) {
            return false;
        }
        if (arg0[2] == 0) {
            return false;
        }
        if (arg0[2] == 0) {
            // goto LABEL_285;
        }
        v317 = arg0[2].N();
        if (v317 != 0) {
            // goto LABEL_249;
        }
        if (arg0[2] != 0) {
            return false;
            v289 = arg0[2].W();
            v290 = arg0[2].W();
            v319 = 2;
            if ((arg0[2].W()) != 0) {
                v290[0] = /*value unresolved*/ null;
                v294 = arg0[2].W();
                v294[0] = /*value unresolved*/ null;
                if (arg0[1] != 0) {
                    arg0[1][0] = /*value unresolved*/ null;
                    // label LABEL_249:
                    v317 = self.Z(arg0[1]);
                    return false;
                    // goto LABEL_285;
                    return false;
                }
            }
        }
        // label LABEL_285:
        // label LABEL_286:
    }

    // native EA: 0x46ef431b35f0  ((Ljava/util/regex/MatchResult;)Ljava/lang/String;)
    // lift confidence: high
    private static String lambda$resolveSellCommand$0(MatchResult arg0) {
        if (arg0 != 0) {
            arg0.group(&1);
        }
            return arg0.group(&1);
    }

    // native EA: 0x46ef431b36e0  ((JLa/DE;)J)
    // lift confidence: medium
    private static long lambda$new$0(long arg0, DE arg1) {
            long v11;
            long v15;
            long v19;
            long v23;
            long v27;
            long v30;
            long v36;
            long v43;
            long v53;
            long v55;
            long v61;
            long v65;

        if (arg1 != 0) {
            arg1.J();
            if (((int)(NativeSupport.raw(676, v65))) == 0) {
                v27 = Object.lookup();
                v30 = new Class[3];
                v30[0] = MethodHandles.Lookup.class;
                v30[1] = String.class;
                v30[2] = MethodType.class;
                v36 = MethodType.methodType();
                v27.findStatic();
                v43 = new Class[2];
                v43[0] = Integer.TYPE;
                v43[1] = Long.TYPE;
                v53 = MethodType.methodType();
                v55 = new Object[3];
                v55[0] = v27;
                v55[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                v55[2] = v53;
                v65 = InternalUtil.invokeMethodHandle();
                v65 = InternalUtil.spreadOf();
                v61 = NewGlobalRef(v65);
                v65 = sub_46EF4360ED20(env, 676, v61);
            }
            v11 = new Object[2];
            v15 = Integer.valueOf();
            v11[0] = v15;
            v19 = Long.valueOf();
            v11[1] = v19;
            v23 = InternalUtil.invokeSpread();
            v23.longValue();
        }
            return v23.longValue();
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef431b41e0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef431b41f0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef431b4980  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x7A5E;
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
        if (zi.class == 0) {
            // goto LABEL_186;
        }
        if (zi.h == 0) {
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
        if (zi.h == 0) {
            // goto LABEL_183;
        }
        v129 = zi.h.get(v9);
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
        if (zi.class == 0) {
            // goto LABEL_23;
        }
        if (zi.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (zi.j == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, zi.class, zi.j);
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
        if (((int)(NativeSupport.raw(677, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 677, v84);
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
        if (((int)(NativeSupport.raw(678, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 678, v108);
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
                    v129 = NativeSupport.raw(a1, zi.class, zi.j);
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
                                    if (zi.g == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= zi.g.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(680, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 680, v112);
                                    }
                                    if (zi.g[0] == 0) {
                                        break;
                                    }
                                    v129 = zi.g[0].getBytes(v106);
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
                                    v129 = zi.a(v129);
                                    if (zi.h == 0) {
                                        break;
                                    }
                                    v129 = zi.h.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(679, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x69007A002F0061);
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
                v30 = sub_46EF4360ED20(a1, 679, v58);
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

    // native EA: 0x46ef431b6680  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef431b6780  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = zi.a(v67);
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

    // native EA: 0x46ef431b72c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (zi.class == 0) {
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
        if (zi.class == 0) {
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
        if (((int)(NativeSupport.raw(681, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 681, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(682, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 682, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(683, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 683, v82);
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
            super.<init>(v89, zi.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef431b8470  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x7FDD;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (zi.p == 0) {
            // goto LABEL_206;
        }
        v158 = zi.p.get(v9);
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
        if (zi.n == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= zi.n.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(zi.n, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(zi.n, v40, 2);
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
        if (zi.q == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = zi.q.get(v158);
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
            if (((int)(NativeSupport.raw(684, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 684, v119);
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
            if (((int)(NativeSupport.raw(685, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 685, v125);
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
                        if (((int)(NativeSupport.raw(686, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x69007A002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 686, v155);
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
            if (zi.class == 0) {
                // goto LABEL_185;
            }
            if (zi.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (zi.q == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, zi.class, zi.q);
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
        if (zi.p == 0) {
            // goto LABEL_206;
        }
        v158 = zi.p.putIfAbsent(v9);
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

    // native EA: 0x46ef431ba750  ((IJIIJ)I)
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

    // native EA: 0x46ef431ba820  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = zi.b(v73);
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

    // native EA: 0x46ef431bb420  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (zi.class == 0) {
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
        if (((int)(NativeSupport.raw(693, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 693, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(694, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 694, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(695, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 695, v86);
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

    // native EA: 0x46ef431bc690  ((IJ)J)
    // lift confidence: low
    private static long c(int arg0, long arg1) {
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
            long v101;
            long v103;
            long v105;
            long v107;
            long v120;
            long v122;
            long v127;
            long v129;
            long v130;
            long v131;
            long v133;
            long v138;
            long v145;
            long v149;
            long v152;
            long v156;
            long v157;
            long v158;
            long v161;
            long v163;
            long v166;
            long v167;
            long v168;
            long v169;
            long v188;
            long v189;
            long v190;
            long v191;
            Object[] v198 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x4916;
        v166 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0L;
        }
        super.<init>(v6);
        if (zi.t == 0) {
            // goto LABEL_214;
        }
        v166 = zi.t.get(v9);
        if (v166 != 0) {
            // goto LABEL_13;
        }
        v166 = 8;
        v20 = new byte[8];
        if (v20 == 0) {
            return 0L;
        }
        v168 = 0;
        v169 = (int)(SHIBYTE(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 1;
        v169 = (int)(SBYTE6(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 2;
        v169 = (int)(SBYTE5(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 3;
        v25 = (int)(arg1 >>> 32);
        v25 = SBYTE4(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v25);
        v168 = 4;
        v27 = arg1 >> 24;
        v27 = SBYTE3(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v27);
        v168 = 5;
        v29 = arg1 >> 16;
        v29 = SBYTE2(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v29);
        v168 = 6;
        v31 = arg1 >> 8;
        v31 = SBYTE1(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v31);
        v168 = 7;
        v169 = (int)(((int)(arg1 >>> 32)) >>> 32);
        v169 = (byte)arg1;
        if ((((int)v168) >= v20.length) || (((int)v168) < 0)) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v167 = v6;
        if (zi.r == 0) {
            // goto LABEL_214;
        }
        if ((((int)v167) >= zi.r.length) || (((int)v167) < 0)) {
            // goto LABEL_137;
        }
        v40 = GetPrimitiveArrayCritical(zi.r, 0);
        v166 = *(v40 + (8 * ((int)v167)));
        ReleasePrimitiveArrayCritical(zi.r, v40, 2);
        v166 = 8;
        v42 = new byte[8];
        if (v42 == 0) {
            return 0L;
        }
        v168 = 0;
        v169 = (int)(SHIBYTE(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 1;
        v169 = (int)(SBYTE6(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 2;
        v169 = (int)(SBYTE5(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 3;
        v47 = (int)(v166 >>> 32);
        v47 = SBYTE4(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v47);
        v168 = 4;
        v49 = v166 >> 24;
        v49 = SBYTE3(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v49);
        v168 = 5;
        v51 = v166 >> 16;
        v51 = SBYTE2(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v51);
        v168 = 6;
        v53 = v166 >> 8;
        v53 = SBYTE1(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v53);
        v168 = 7;
        v169 = (int)(((int)(v166 >>> 32)) >>> 32);
        v169 = (byte)v166;
        if ((((int)v168) >= v42.length) || (((int)v168) < 0)) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v166 = Thread.currentThread();
        if (v166 == 0) {
            // goto LABEL_214;
        }
        v166 = v166.threadId();
        v166 = Long.valueOf(v166);
        if (zi.u == 0) {
            // label LABEL_214:
            // label LABEL_215:
            return 0L;
        }
        v166 = zi.u.get(v166);
        if ((v166 instanceof Object[]) == 0) {
            // goto LABEL_139;
        }
        if (v166 == 0) {
            v166 = 3;
            if (Object.class == 0) {
                // goto LABEL_193;
            }
            v120 = new Object[(int)v166];
            if (v120 == 0) {
                // goto LABEL_193;
            }
            v167 = 0;
            if (((int)(NativeSupport.raw(690, v191))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v188 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_193;
                }
                if (self.intern == 0) {
                    // goto LABEL_193;
                }
                v191 = v188.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                v127 = NewGlobalRef(v191);
                v122 = sub_46EF4360ED20(a1, 690, v127);
            }
            if (Cipher.class == 0) {
                // goto LABEL_193;
            }
            if (Cipher.class == 0) {
                // goto LABEL_193;
            }
            v129 = env;
            if (Cipher.getInstance == 0) {
                // goto LABEL_196;
            }
            v168 = NativeSupport.raw(a1, Cipher.class, Cipher.getInstance, v122);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v120 == 0) {
                // goto LABEL_190;
            }
            v120[(int)v167] = v168;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            v167 = 1;
            if (((int)(NativeSupport.raw(691, v190))) != 0) {
            } else {
                __rdtsc();
                v131 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_193;
                }
                if (self.intern == 0) {
                    // goto LABEL_193;
                }
                v190 = v131.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                v133 = NewGlobalRef(v190);
                v130 = sub_46EF4360ED20(a1, 691, v133);
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_193;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_193;
            }
            v129 = env;
            if (SecretKeyFactory.getInstance == 0) {
                // label LABEL_196:
                v149 = NativeSupport.raw(a1);
                // label LABEL_197:
                v152 = env;
                if (Exception.class != 0) {
                    if ((NativeSupport.raw(a1, v149, Exception.class)) != 0) {
                        v156 = new RuntimeException();
                        if (v156 == 0) {
                            return 0L;
                        }
                        if (((int)(NativeSupport.raw(696, v189))) != 0) {
                        } else {
                            __rdtsc();
                            v161 = NativeSupport.newString(&0x69007A002F0061);
                            v189 = v161.intern();
                            v163 = NewGlobalRef(v189);
                            v157 = sub_46EF4360ED20(a1, 696, v163);
                        }
                        if (v156 == 0) {
                            // goto LABEL_214;
                        }
                        super.<init>(v157);
                        v158 = env;
                        // label LABEL_205:
                        NativeSupport.raw(a1, v156);
                        return 0L;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v158 = env;
                // goto LABEL_205;
            }
            v168 = NativeSupport.raw(a1, SecretKeyFactory.class, SecretKeyFactory.getInstance, v157);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v156 == 0) {
                // goto LABEL_190;
            }
            v156[(int)v156] = v168;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            v167 = 2;
            v72 = env;
            if (IvParameterSpec.class == 0) {
                // label LABEL_195:
                v149 = NativeSupport.raw(a1);
                // goto LABEL_197;
            }
            v138 = NativeSupport.raw(a1, IvParameterSpec.class);
            if (v138 == 0) {
                // goto LABEL_193;
            }
            // goto LABEL_193;
            if (IvParameterSpec.class == 0) {
                // goto LABEL_193;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_193;
            }
            if (self. >= init>) {
                // goto LABEL_193;
            }
            if (v138 == 0) {
                // goto LABEL_190;
            }
            super.<init>(new byte[8]);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v120 == 0) {
                // goto LABEL_190;
            }
            v120[(int)v167] = v138;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (zi.class == 0) {
                // goto LABEL_193;
            }
            if (zi.class == 0) {
                // goto LABEL_193;
            }
            v145 = env;
            if (zi.u == 0) {
                // label LABEL_194:
                v149 = NativeSupport.raw(a1);
                // goto LABEL_197;
            }
            v166 = NativeSupport.raw(a1, zi.class, zi.u);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (Map.class == 0) {
                // goto LABEL_193;
            }
            if (self.put == 0) {
                // goto LABEL_193;
            }
            if (v166 == 0) {
                // goto LABEL_190;
            }
            v166 = v166.put(v166);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
        }
        v72 = env;
        if (DESKeySpec.class == 0) {
            // goto LABEL_195;
        }
        v73 = NativeSupport.raw(a1, DESKeySpec.class);
        if (v73 == 0) {
            // goto LABEL_193;
        }
        if (DESKeySpec.class == 0) {
            // goto LABEL_193;
        }
        if (DESKeySpec.class == 0) {
            // goto LABEL_193;
        }
        if (self. >= init>) {
            // goto LABEL_193;
        }
        if (v73 == 0) {
            // goto LABEL_190;
        }
        super.<init>(v20);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 1;
        if ((((int)v167) >= v120.length) || (((int)v167) < 0)) {
            // goto LABEL_145;
        }
        v166 = v120[v167];
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_193;
        }
        if ((v166 instanceof SecretKeyFactory) == 0) {
            // label LABEL_146:
            // label LABEL_148:
            // goto LABEL_191;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_193;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // label LABEL_190:
            // label LABEL_191:
            v145 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_193;
            // goto LABEL_194;
        }
        v166 = v166.generateSecret(v73);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 0;
        if ((((int)v167) >= v120.length) || (((int)v167) < 0)) {
            // goto LABEL_145;
        }
        v166 = v120[v167];
        if (Cipher.class == 0) {
            // label LABEL_193:
            v149 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        if ((v166 instanceof Cipher) == 0) {
            // goto LABEL_146;
        }
        v167 = 2;
        if ((((int)2) >= v120.length) || (((int)2) < 0)) {
            // label LABEL_145:
            // goto LABEL_191;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_193;
        }
        v87 = v120[2] instanceof IvParameterSpec;
        if (v87 == 0) {
            // goto LABEL_148;
        }
        if (Cipher.class == 0) {
            // goto LABEL_193;
        }
        if (self.init == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // goto LABEL_190;
        }
        v166.init(v167);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        if (self.doFinal == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // goto LABEL_190;
        }
        v166 = v166.doFinal(v42);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 0;
        if (v166 == 0) {
            // goto LABEL_214;
        }
        if (((int)v167) >= v166.length) {
            // goto LABEL_137;
        }
        if (((int)v167) < 0) {
            // goto LABEL_137;
        }
        v93 = GetPrimitiveArrayCritical(v166, 0);
        v166 = *(v93 + ((int)v167));
        ReleasePrimitiveArrayCritical(v166, v93, 2);
        v166 = ((long)((int)v166)) << 56;
        v168 = 1;
        if (((int)v168) >= v166.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        v95 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v95 + ((int)v168));
        ReleasePrimitiveArrayCritical(v166, v95, 2);
        v166 = ((long)((int)v167)) << 48;
        if (2 >= v166.length) {
            // goto LABEL_137;
        }
        if (2 < 0) {
            // goto LABEL_137;
        }
        v97 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v97 + 2);
        ReleasePrimitiveArrayCritical(v166, v97, 2);
        v166 = ((long)((int)v167)) << 40;
        if (3 >= v166.length) {
            // goto LABEL_137;
        }
        if (3 < 0) {
            // goto LABEL_137;
        }
        v99 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v99 + 3);
        ReleasePrimitiveArrayCritical(v166, v99, 2);
        v166 = ((long)((int)v167)) << 32;
        if (4 >= v166.length) {
            // goto LABEL_137;
        }
        if (4 < 0) {
            // goto LABEL_137;
        }
        v101 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v101 + 4);
        ReleasePrimitiveArrayCritical(v166, v101, 2);
        v166 = (int)(((int)v167) << 24);
        if (5 >= v166.length) {
            // goto LABEL_137;
        }
        if (5 < 0) {
            // goto LABEL_137;
        }
        v103 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v103 + 5);
        ReleasePrimitiveArrayCritical(v166, v103, 2);
        v166 = ((int)v167) << 16;
        if ((((6 >= v166.length) || (6 < 0)) || (v105 = GetPrimitiveArrayCritical(v166, 0), v167 = *(v105 + 6), ReleasePrimitiveArrayCritical(v166, v105, 2), , v166 = (int)(((int)v167) << 8), , , 7 >= v166.length)) || (7 < 0)) {
            // label LABEL_137:
            // goto LABEL_215;
        }
        v107 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v107 + 7);
        ReleasePrimitiveArrayCritical(v166, v107, 2);
        v167 = (int)v167;
        v166 = (int)v167;
        v166 = Long.valueOf(v166);
        if (zi.t == 0) {
            // goto LABEL_214;
        }
        v166 = zi.t.putIfAbsent(v9);
        if (v166 == 0) {
        }
        // label LABEL_13:
        v17 = v166 instanceof Long;
        if (v17 == 0) {
            // label LABEL_139:
            // goto LABEL_215;
        }
        if (v166 != 0) {
            v166 = v166.longValue();
            return 0L;
        }
        // goto LABEL_214;
    }

    // native EA: 0x46ef431beb70  ((IJJIJ)J)
    // lift confidence: low
    private static long a(int arg0, long arg1, long arg2, int arg3, long arg4) {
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

    // native EA: 0x46ef431bec40  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J)
    // lift confidence: low
    private static long c(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
            byte v10;
            byte v16;
            long v31;
            long v36;
            long v54;
            long v56;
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
            return 0L;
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
        v73 = zi.c(v73);
        v31 = new Class[5];
        v36 = env;
        NativeSupport.raw(a1, v31, 0, Integer.TYPE);
        v31[1] = Long.TYPE;
        v31[2] = Long.TYPE;
        v31[3] = Integer.TYPE;
        v31[4] = Long.TYPE;
        v70 = (int)(((int)(v31 >>> 32)) >>> 32);
        v54 = MethodType.methodType();
        v70 = 6;
        v74 = MethodHandleNatives.linkMethodHandleConstant();
        v76 = 3;
        v56 = new Object[(int)v76];
        if (v56 != 0) {
            v56[0] = Integer.valueOf(v73);
            v56[1] = Long.valueOf(v73);
            v56[2] = Long.valueOf(v73);
            v74 = Object.insertArguments(v74);
            arg1.setTarget(v74);
            return 0L;
            // goto LABEL_55;
        }
    }

    // native EA: 0x46ef431bf840  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite c(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (zi.class == 0) {
            v34 = NativeSupport.raw(a1);
            // goto LABEL_99;
        }
        v88 = NativeSupport.raw(a1, "c");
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
        if (((int)(NativeSupport.raw(700, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 700, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(701, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 701, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(703, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 703, v86);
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

    // native EA: 0x46ef431c0ab0  ((JJ)I)
    // lift confidence: low
    private static int i(long arg0, long arg1) {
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
        if (zi.class == 0) {
            // goto LABEL_138;
        }
        if (zi.A == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (zi.A == 0) {
            // goto LABEL_135;
        }
        if (v6 >= zi.A.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (zi.A[0] != 0) {
            // goto LABEL_7;
        }
        if (zi.class == 0) {
            // goto LABEL_138;
        }
        if (zi.v == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (zi.v == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= zi.v.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((zi.v[0] != 0) && ((zi.v[0] instanceof String) != 0)) {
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
                        v26 = zi.v[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (zi.v[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = zi.v[0].toCharArray();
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
                        if (zi.class == 0) {
                            break;
                        }
                        if (zi.A == 0) {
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
                        if (zi.A == 0) {
                            // goto LABEL_135;
                        }
                        zi.A[(int)v6] = v50;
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

    // native EA: 0x46ef431c1970  (()V)
    // lift confidence: low
    private static void c() {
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
            long v183;
            long v185;
            long v187;
            long v189;
            long v191;
            long v193;
            long v195;
            long v197;
            long v199;
            long v201;
            long v203;
            long v205;
            long v207;
            long v209;
            long v211;
            long v213;
            long v215;
            long v217;
            long v219;
            long v221;
            long v223;
            long v225;
            long v227;
            long v229;
            long v231;
            long v233;
            long v235;
            long v237;
            long v239;
            long v241;
            long v243;
            long v245;
            long v247;
            long v249;
            long v251;
            long v253;
            long v255;
            long v257;
            long v259;
            long v261;
            long v263;
            long v264;
            long v265;
            long v266;
            long v267;
            long v268;
            long v269;
            long v270;
            long v271;
            long v272;
            long v273;
            long v274;
            long v275;
            long v276;
            long v277;
            long v278;
            long v279;
            long v280;
            long v281;
            long v282;
            long v283;
            long v284;
            long v285;
            long v286;
            long v287;
            long v288;
            long v289;
            long v290;
            long v291;
            long v292;
            long v293;
            long v294;
            long v295;
            long v296;
            long v297;
            long v298;
            long v299;
            long v300;
            long v301;
            long v302;
            long v303;
            long v304;
            long v305;
            long v306;
            long v307;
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
            Object[] v401 = new Object[2];
            Object[] v403 = new Object[3];
            Object[] v405 = new Object[3];
            Object[] v407 = new Object[3];
            Object[] v409 = new Object[4];
            Object[] v411 = new Object[4];
            Object[] v413 = new Object[5];
            Object[] v416 = new Object[5];
            Object[] v419 = new Object[5];
            Object[] v422 = new Object[5];
            Object[] v425 = new Object[5];
            Object[] v428 = new Object[5];
            Object[] v437 = new Object[8];
            Object[] v440 = new Object[8];
            Object[] v443 = new Object[8];
            Object[] v446 = new Object[4];
            Object[] v447 = new Object[6];
            Object[] v458 = new Object[8];
            Object[] v460 = new Object[6];
            Object[] v461 = new Object[6];
            Object[] v462 = new Object[6];
            Object[] v463 = new Object[6];
            Object[] v464 = new Object[6];
            Object[] v465 = new Object[6];
            Object[] v466 = new Object[6];
            Object[] v467 = new Object[6];
            Object[] v468 = new Object[6];
            Object[] v469 = new Object[6];
            Object[] v470 = new Object[6];
            Object[] v471 = new Object[6];
            Object[] v472 = new Object[6];
            Object[] v473 = new Object[6];
            Object[] v474 = new Object[6];
            Object[] v475 = new Object[11];

        if (((int)(NativeSupport.raw(705, v319))) != 0) {
            if (zi.v != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x5D001100660002);
            v319 = v38.intern();
            v40 = NewGlobalRef(v319);
            v319 = sub_46EF4360ED20(env, 705, v40);
            if (zi.v != 0) {
                // label LABEL_7:
                zi.v[0] = v319;
                zi.v[1] = Integer.TYPE;
                if (((int)(NativeSupport.raw(706, v318))) != 0) {
                    if (zi.A != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v42 = NativeSupport.newString(stack);
                    v318 = v42.intern();
                    v44 = NewGlobalRef(v318);
                    v318 = sub_46EF4360ED20(env, 706, v44);
                    if (zi.A != 0) {
                        // label LABEL_17:
                        zi.A[1] = v318;
                        if (((int)(NativeSupport.raw(707, v317))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v45 = NativeSupport.newString(&0x51002F00300024);
                            v317 = v45.intern();
                            v47 = NewGlobalRef(v317);
                            v317 = sub_46EF4360ED20(env, 707, v47);
                        }
                        zi.v[2] = v317;
                        if (((int)(NativeSupport.raw(708, v316))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v48 = NativeSupport.newString(stack);
                            v316 = v48.intern();
                            v50 = NewGlobalRef(v316);
                            v316 = sub_46EF4360ED20(env, 708, v50);
                        }
                        zi.v[3] = v316;
                        if (((int)(NativeSupport.raw(710, v315))) != 0) {
                        } else {
                            __rdtsc();
                            v51 = NativeSupport.newString(&0x70004200300071);
                            v315 = v51.intern();
                            v53 = NewGlobalRef(v315);
                            v315 = sub_46EF4360ED20(env, 710, v53);
                        }
                        zi.v[4] = v315;
                        if (((int)(NativeSupport.raw(711, v314))) != 0) {
                        } else {
                            __rdtsc();
                            v54 = NativeSupport.newString(&0x23002300790006);
                            v314 = v54.intern();
                            v56 = NewGlobalRef(v314);
                            v314 = sub_46EF4360ED20(env, 711, v56);
                        }
                        zi.v[5] = v314;
                        if (((int)(NativeSupport.raw(712, v313))) != 0) {
                        } else {
                            __rdtsc();
                            v57 = NativeSupport.newString(&0x64002900120052);
                            v313 = v57.intern();
                            v59 = NewGlobalRef(v313);
                            v313 = sub_46EF4360ED20(env, 712, v59);
                        }
                        zi.v[6] = v313;
                        if (((int)(NativeSupport.raw(714, v312))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v60 = NativeSupport.newString(&0x4007A00640038);
                            v312 = v60.intern();
                            v62 = NewGlobalRef(v312);
                            v312 = sub_46EF4360ED20(env, 714, v62);
                        }
                        zi.v[7] = v312;
                        zi.v[8] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(715, v311))) != 0) {
                            if (zi.A != 0) {
                                // goto LABEL_45;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v63 = NativeSupport.newString(stack);
                            v311 = v63.intern();
                            v65 = NewGlobalRef(v311);
                            v311 = sub_46EF4360ED20(env, 715, v65);
                            if (zi.A != 0) {
                                // label LABEL_45:
                                zi.A[8] = v311;
                                if (((int)(NativeSupport.raw(716, v310))) != 0) {
                                } else {
                                    __rdtsc();
                                    v66 = NativeSupport.newString(&0x52001B0004006F);
                                    v310 = v66.intern();
                                    v68 = NewGlobalRef(v310);
                                    v310 = sub_46EF4360ED20(env, 716, v68);
                                }
                                zi.v[9] = v310;
                                zi.v[10] = Void.TYPE;
                                if (((int)(NativeSupport.raw(717, v309))) != 0) {
                                    if (zi.A != 0) {
                                        // label LABEL_58:
                                        zi.A[10] = v309;
                                        if (((int)(NativeSupport.raw(719, v308))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v72 = NativeSupport.newString(&0x200350074005B);
                                            v308 = v72.intern();
                                            v74 = NewGlobalRef(v308);
                                            v308 = sub_46EF4360ED20(env, 719, v74);
                                        }
                                        zi.v[11] = v308;
                                        zi.v[12] = Long.TYPE;
                                        if (((int)(NativeSupport.raw(720, v307))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v83 = NativeSupport.newString(stack);
                                            v307 = v83.intern();
                                            v85 = NewGlobalRef(v307);
                                            v307 = sub_46EF4360ED20(env, 720, v85);
                                        }
                                        if (zi.A != 0) {
                                            zi.A[12] = v307;
                                            if (((int)(NativeSupport.raw(721, v306))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v87 = NativeSupport.newString(stack);
                                                v306 = v87.intern();
                                                v89 = NewGlobalRef(v306);
                                                v306 = sub_46EF4360ED20(env, 721, v89);
                                            }
                                            zi.v[13] = v306;
                                            if (((int)(NativeSupport.raw(722, v305))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v91 = NativeSupport.newString(&0x72005000500040);
                                                v305 = v91.intern();
                                                v93 = NewGlobalRef(v305);
                                                v305 = sub_46EF4360ED20(env, 722, v93);
                                            }
                                            zi.v[14] = v305;
                                            if (((int)(NativeSupport.raw(724, v304))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v95 = NativeSupport.newString(&0x7E003800780022);
                                                v304 = v95.intern();
                                                v97 = NewGlobalRef(v304);
                                                v304 = sub_46EF4360ED20(env, 724, v97);
                                            }
                                            zi.v[15] = v304;
                                            if (((int)(NativeSupport.raw(726, v303))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v99 = NativeSupport.newString(&0x7200710016000A);
                                                v303 = v99.intern();
                                                v101 = NewGlobalRef(v303);
                                                v303 = sub_46EF4360ED20(env, 726, v101);
                                            }
                                            zi.v[16] = v303;
                                            if (((int)(NativeSupport.raw(727, v302))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v103 = NativeSupport.newString(&0x56005B0035007F);
                                                v302 = v103.intern();
                                                v105 = NewGlobalRef(v302);
                                                v302 = sub_46EF4360ED20(env, 727, v105);
                                            }
                                            zi.v[17] = v302;
                                            if (((int)(NativeSupport.raw(730, v301))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v107 = NativeSupport.newString(&0x9003F00200054);
                                                v301 = v107.intern();
                                                v109 = NewGlobalRef(v301);
                                                v301 = sub_46EF4360ED20(env, 730, v109);
                                            }
                                            zi.v[18] = v301;
                                            if (((int)(NativeSupport.raw(733, v300))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v111 = NativeSupport.newString(&0x70005300050027);
                                                v300 = v111.intern();
                                                v113 = NewGlobalRef(v300);
                                                v300 = sub_46EF4360ED20(env, 733, v113);
                                            }
                                            zi.v[19] = v300;
                                            if (((int)(NativeSupport.raw(734, v299))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v115 = NativeSupport.newString(&0x58000C0072002C);
                                                v299 = v115.intern();
                                                v117 = NewGlobalRef(v299);
                                                v299 = sub_46EF4360ED20(env, 734, v117);
                                            }
                                            zi.v[20] = v299;
                                            if (((int)(NativeSupport.raw(735, v298))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v119 = NativeSupport.newString(&0x35000000570076);
                                                v298 = v119.intern();
                                                v121 = NewGlobalRef(v298);
                                                v298 = sub_46EF4360ED20(env, 735, v121);
                                            }
                                            zi.v[21] = v298;
                                            if (((int)(NativeSupport.raw(736, v297))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v123 = NativeSupport.newString(&0x7600310057004C);
                                                v297 = v123.intern();
                                                v125 = NewGlobalRef(v297);
                                                v297 = sub_46EF4360ED20(env, 736, v125);
                                            }
                                            zi.v[22] = v297;
                                            if (((int)(NativeSupport.raw(738, v296))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v127 = NativeSupport.newString(&0x100360061000B);
                                                v296 = v127.intern();
                                                v129 = NewGlobalRef(v296);
                                                v296 = sub_46EF4360ED20(env, 738, v129);
                                            }
                                            zi.v[23] = v296;
                                            if (((int)(NativeSupport.raw(739, v295))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v131 = NativeSupport.newString(&0x90030001D004C);
                                                v295 = v131.intern();
                                                v133 = NewGlobalRef(v295);
                                                v295 = sub_46EF4360ED20(env, 739, v133);
                                            }
                                            zi.v[24] = v295;
                                            if (((int)(NativeSupport.raw(740, v294))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v135 = NativeSupport.newString(&0x5200090057004B);
                                                v294 = v135.intern();
                                                v137 = NewGlobalRef(v294);
                                                v294 = sub_46EF4360ED20(env, 740, v137);
                                            }
                                            zi.v[25] = v294;
                                            if (((int)(NativeSupport.raw(741, v293))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v139 = NativeSupport.newString(&0x510077007F001D);
                                                v293 = v139.intern();
                                                v141 = NewGlobalRef(v293);
                                                v293 = sub_46EF4360ED20(env, 741, v141);
                                            }
                                            zi.v[26] = v293;
                                            if (((int)(NativeSupport.raw(742, v292))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v143 = NativeSupport.newString(stack);
                                                v292 = v143.intern();
                                                v145 = NewGlobalRef(v292);
                                                v292 = sub_46EF4360ED20(env, 742, v145);
                                            }
                                            zi.v[27] = v292;
                                            if (((int)(NativeSupport.raw(744, v291))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v147 = NativeSupport.newString(stack);
                                                v291 = v147.intern();
                                                v149 = NewGlobalRef(v291);
                                                v291 = sub_46EF4360ED20(env, 744, v149);
                                            }
                                            zi.v[28] = v291;
                                            if (((int)(NativeSupport.raw(745, v290))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v151 = NativeSupport.newString(&0x59001300630006);
                                                v290 = v151.intern();
                                                v153 = NewGlobalRef(v290);
                                                v290 = sub_46EF4360ED20(env, 745, v153);
                                            }
                                            zi.v[29] = v290;
                                            if (((int)(NativeSupport.raw(746, v289))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v155 = NativeSupport.newString(stack);
                                                v289 = v155.intern();
                                                v157 = NewGlobalRef(v289);
                                                v289 = sub_46EF4360ED20(env, 746, v157);
                                            }
                                            zi.v[30] = v289;
                                            if (((int)(NativeSupport.raw(748, v288))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v159 = NativeSupport.newString(stack);
                                                v288 = v159.intern();
                                                v161 = NewGlobalRef(v288);
                                                v288 = sub_46EF4360ED20(env, 748, v161);
                                            }
                                            zi.v[31] = v288;
                                            if (((int)(NativeSupport.raw(749, v287))) != 0) {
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
                                                v163 = NativeSupport.newString(stack);
                                                v287 = v163.intern();
                                                v165 = NewGlobalRef(v287);
                                                v287 = sub_46EF4360ED20(env, 749, v165);
                                            }
                                            zi.v[32] = v287;
                                            if (((int)(NativeSupport.raw(752, v286))) != 0) {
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
                                                v167 = NativeSupport.newString(stack);
                                                v286 = v167.intern();
                                                v169 = NewGlobalRef(v286);
                                                v286 = sub_46EF4360ED20(env, 752, v169);
                                            }
                                            zi.v[33] = v286;
                                            if (((int)(NativeSupport.raw(756, v285))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v171 = NativeSupport.newString(stack);
                                                v285 = v171.intern();
                                                v173 = NewGlobalRef(v285);
                                                v285 = sub_46EF4360ED20(env, 756, v173);
                                            }
                                            zi.v[34] = v285;
                                            if (((int)(NativeSupport.raw(758, v284))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v175 = NativeSupport.newString(stack);
                                                v284 = v175.intern();
                                                v177 = NewGlobalRef(v284);
                                                v284 = sub_46EF4360ED20(env, 758, v177);
                                            }
                                            zi.v[35] = v284;
                                            if (((int)(NativeSupport.raw(761, v283))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v179 = NativeSupport.newString(stack);
                                                v283 = v179.intern();
                                                v181 = NewGlobalRef(v283);
                                                v283 = sub_46EF4360ED20(env, 761, v181);
                                            }
                                            zi.v[36] = v283;
                                            if (((int)(NativeSupport.raw(762, v282))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v183 = NativeSupport.newString(stack);
                                                v282 = v183.intern();
                                                v185 = NewGlobalRef(v282);
                                                v282 = sub_46EF4360ED20(env, 762, v185);
                                            }
                                            zi.v[37] = v282;
                                            if (((int)(NativeSupport.raw(764, v281))) != 0) {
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
                                                v187 = NativeSupport.newString(stack);
                                                v281 = v187.intern();
                                                v189 = NewGlobalRef(v281);
                                                v281 = sub_46EF4360ED20(env, 764, v189);
                                            }
                                            zi.v[38] = v281;
                                            if (((int)(NativeSupport.raw(766, v280))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v191 = NativeSupport.newString(stack);
                                                v280 = v191.intern();
                                                v193 = NewGlobalRef(v280);
                                                v280 = sub_46EF4360ED20(env, 766, v193);
                                            }
                                            zi.v[39] = v280;
                                            if (((int)(NativeSupport.raw(768, v279))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v195 = NativeSupport.newString(stack);
                                                v279 = v195.intern();
                                                v197 = NewGlobalRef(v279);
                                                v279 = sub_46EF4360ED20(env, 768, v197);
                                            }
                                            zi.v[40] = v279;
                                            if (((int)(NativeSupport.raw(770, v278))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v199 = NativeSupport.newString(stack);
                                                v278 = v199.intern();
                                                v201 = NewGlobalRef(v278);
                                                v278 = sub_46EF4360ED20(env, 770, v201);
                                            }
                                            zi.v[41] = v278;
                                            if (((int)(NativeSupport.raw(771, v277))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v203 = NativeSupport.newString(stack);
                                                v277 = v203.intern();
                                                v205 = NewGlobalRef(v277);
                                                v277 = sub_46EF4360ED20(env, 771, v205);
                                            }
                                            zi.v[42] = v277;
                                            if (((int)(NativeSupport.raw(772, v276))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v207 = NativeSupport.newString(stack);
                                                v276 = v207.intern();
                                                v209 = NewGlobalRef(v276);
                                                v276 = sub_46EF4360ED20(env, 772, v209);
                                            }
                                            zi.v[43] = v276;
                                            if (((int)(NativeSupport.raw(774, v275))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v211 = NativeSupport.newString(stack);
                                                v275 = v211.intern();
                                                v213 = NewGlobalRef(v275);
                                                v275 = sub_46EF4360ED20(env, 774, v213);
                                            }
                                            zi.v[44] = v275;
                                            if (((int)(NativeSupport.raw(776, v274))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v215 = NativeSupport.newString(stack);
                                                v274 = v215.intern();
                                                v217 = NewGlobalRef(v274);
                                                v274 = sub_46EF4360ED20(env, 776, v217);
                                            }
                                            zi.v[45] = v274;
                                            if (((int)(NativeSupport.raw(777, v273))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v219 = NativeSupport.newString(stack);
                                                v273 = v219.intern();
                                                v221 = NewGlobalRef(v273);
                                                v273 = sub_46EF4360ED20(env, 777, v221);
                                            }
                                            zi.v[46] = v273;
                                            if (((int)(NativeSupport.raw(779, v272))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v223 = NativeSupport.newString(stack);
                                                v272 = v223.intern();
                                                v225 = NewGlobalRef(v272);
                                                v272 = sub_46EF4360ED20(env, 779, v225);
                                            }
                                            zi.v[47] = v272;
                                            if (((int)(NativeSupport.raw(780, v271))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v227 = NativeSupport.newString(stack);
                                                v271 = v227.intern();
                                                v229 = NewGlobalRef(v271);
                                                v271 = sub_46EF4360ED20(env, 780, v229);
                                            }
                                            zi.v[48] = v271;
                                            if (((int)(NativeSupport.raw(781, v270))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v231 = NativeSupport.newString(stack);
                                                v270 = v231.intern();
                                                v233 = NewGlobalRef(v270);
                                                v270 = sub_46EF4360ED20(env, 781, v233);
                                            }
                                            zi.v[49] = v270;
                                            if (((int)(NativeSupport.raw(783, v269))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v235 = NativeSupport.newString(stack);
                                                v269 = v235.intern();
                                                v237 = NewGlobalRef(v269);
                                                v269 = sub_46EF4360ED20(env, 783, v237);
                                            }
                                            zi.v[50] = v269;
                                            if (((int)(NativeSupport.raw(784, v268))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v239 = NativeSupport.newString(stack);
                                                v268 = v239.intern();
                                                v241 = NewGlobalRef(v268);
                                                v268 = sub_46EF4360ED20(env, 784, v241);
                                            }
                                            zi.v[51] = v268;
                                            if (((int)(NativeSupport.raw(787, v267))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v243 = NativeSupport.newString(stack);
                                                v267 = v243.intern();
                                                v245 = NewGlobalRef(v267);
                                                v267 = sub_46EF4360ED20(env, 787, v245);
                                            }
                                            zi.v[52] = v267;
                                            if (((int)(NativeSupport.raw(788, v266))) != 0) {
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
                                                v247 = NativeSupport.newString(&0x35002600340040);
                                                v266 = v247.intern();
                                                v249 = NewGlobalRef(v266);
                                                v266 = sub_46EF4360ED20(env, 788, v249);
                                            }
                                            zi.v[53] = v266;
                                            if (((int)(NativeSupport.raw(791, v265))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v251 = NativeSupport.newString(stack);
                                                v265 = v251.intern();
                                                v253 = NewGlobalRef(v265);
                                                v265 = sub_46EF4360ED20(env, 791, v253);
                                            }
                                            zi.v[54] = v265;
                                            if (((int)(NativeSupport.raw(793, v264))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v255 = NativeSupport.newString(stack);
                                                v264 = v255.intern();
                                                v257 = NewGlobalRef(v264);
                                                v264 = sub_46EF4360ED20(env, 793, v257);
                                            }
                                            zi.v[55] = v264;
                                            if (((int)(NativeSupport.raw(794, v263))) != 0) {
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
                                                v259 = NativeSupport.newString(stack);
                                                v263 = v259.intern();
                                                v261 = NewGlobalRef(v263);
                                                v263 = sub_46EF4360ED20(env, 794, v261);
                                            }
                                            zi.v[56] = v263;
                                            return;
                                        }
                                        // label LABEL_135:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v69 = NativeSupport.newString(stack);
                                    v309 = v69.intern();
                                    v71 = NewGlobalRef(v309);
                                    v309 = sub_46EF4360ED20(env, 717, v71);
                                    if (zi.A != 0) {
                                        // goto LABEL_58;
                                    }
                                }
                                // goto LABEL_135;
                            }
                        }
                        // goto LABEL_135;
                    }
                }
                // goto LABEL_135;
            }
        }
        // goto LABEL_135;
    }

    // native EA: 0x46ef431c75f0  ((JJ)Ljava/lang/Class;)
    // lift confidence: low
    private static Class j(long arg0, long arg1) {
            byte v15;
            long v19;
            long v25;
            long v38;
            long v41;
            long v45;
            long v49;
            long v53;
            long v54;

        v53 = zi.i(arg0);
        v54 = v53;
        if (zi.v == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= zi.v.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((zi.v[0] == 0) || (v15 = zi.v[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((zi.v[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (zi.class == 0) {
            // goto LABEL_41;
        }
        if (zi.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (zi.A == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, zi.class, zi.A);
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
        if (zi.class == 0) {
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
        if (zi.class == 0) {
            // goto LABEL_41;
        }
        if (zi.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, zi.class, zi.v);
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

    // native EA: 0x46ef431c7dd0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field e(Class arg0, String arg1, Class arg2) {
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

    // native EA: 0x46ef431c8250  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field f(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (zi.class == 0) {
            // goto LABEL_4;
        }
        if (zi.e == 0) {
            // goto LABEL_4;
        }
        v30 = zi.e(arg0);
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
                if (zi.class == 0) {
                    // goto LABEL_4;
                }
                if (zi.f == 0) {
                    // goto LABEL_4;
                }
                v30 = zi.f(v30);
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

    // native EA: 0x46ef431c8630  ((JJ)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field k(long arg0, long arg1) {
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

        if (zi.class == 0) {
            // goto LABEL_4;
        }
        if (zi.i == 0) {
            // goto LABEL_4;
        }
        v150 = zi.i(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (zi.v == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (zi.v == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= zi.v.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (zi.v[0] != 0) {
            v16 = zi.v[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (zi.A == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (zi.A == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < zi.A.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (zi.A[0] != 0) {
                        v150 = zi.A[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (zi.A[0] != 0) {
                            v150 = zi.A[0].substring(v151);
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
                            if (zi.class == 0) {
                                // goto LABEL_4;
                            }
                            if (zi.j == 0) {
                                // goto LABEL_4;
                            }
                            v150 = zi.j(v150);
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
                            if (zi.A[0] != 0) {
                                v150 = zi.A[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (zi.A[0] != 0) {
                                    v150 = zi.A[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (zi.A[0] != 0) {
                                        v150 = zi.A[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = zi.j(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (zi.e == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = zi.e(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (zi.v == 0) {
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
                                                if (zi.v == 0) {
                                                    // goto LABEL_182;
                                                }
                                                zi.v[(int)v151] = v124;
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
                                                        if (zi.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (zi.f == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = zi.f(v150);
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
                                            if (zi.A[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = zi.A[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(725, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 725, v94);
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
                                                if (((int)(NativeSupport.raw(729, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 729, v148);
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
                                            if (zi.A[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = zi.A[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = zi.A[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (zi.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (zi.j == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = zi.j(&0x6CD89B851B503);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = zi.A[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (zi.class == 0) {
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
        v108 = zi.v[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (zi.v[0] == 0) {
            // goto LABEL_182;
        }
        v150 = zi.v[0].getKey();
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

    // native EA: 0x46ef431ca610  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method e(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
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

    // native EA: 0x46ef431cad90  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method f(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (zi.class == 0) {
            // goto LABEL_4;
        }
        if (zi.e == 0) {
            // goto LABEL_4;
        }
        v37 = zi.e(arg0);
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
                if (zi.class == 0) {
                    // goto LABEL_4;
                }
                if (zi.f == 0) {
                    // goto LABEL_4;
                }
                v37 = zi.f(v37);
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

    // native EA: 0x46ef431cb1f0  ((JJ)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method l(long arg0, long arg1) {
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

        if (zi.class == 0) {
            // goto LABEL_4;
        }
        if (zi.i == 0) {
            // goto LABEL_4;
        }
        v315 = zi.i(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (zi.v == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (zi.v == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= zi.v.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((zi.v[0] == 0) || (v16 = zi.v[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = zi.v[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (zi.v[0] != 0) {
                v315 = zi.v[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.A == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.A == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.A.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.A[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.A[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.A[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.A[0].substring(v316);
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
        if (zi.class == 0) {
            // goto LABEL_4;
        }
        if (zi.j == 0) {
            // goto LABEL_4;
        }
        v315 = zi.j(v315);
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
        if (AbstractMap.SimpleImmutableEntry.A[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.A[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.A[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.A[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.A[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.A[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.A[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.A[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.A[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.A[0].substring(v316);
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
                if (zi.class == 0) {
                    // goto LABEL_4;
                }
                if (zi.j == 0) {
                    // goto LABEL_4;
                }
                v315 = zi.j(v315);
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
        if (zi.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (zi.e == 0) {
                // goto LABEL_4;
            }
            v315 = zi.e(&AbstractMap.SimpleImmutableEntry.A[0]);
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
            if (AbstractMap.SimpleImmutableEntry.A[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.A[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(750, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 750, v105);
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
            if (AbstractMap.SimpleImmutableEntry.A[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.A[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = zi.j(&0x6CD89B851B503);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.A[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.A[0].getInterfaces();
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
                            if (zi.class == 0) {
                                // goto LABEL_4;
                            }
                            if (zi.f == 0) {
                                // goto LABEL_4;
                            }
                            v315 = zi.f(v315);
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
                        if (zi.v == 0) {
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
                        if (zi.v == 0) {
                            // goto LABEL_289;
                        }
                        zi.v[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(755, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 755, v172);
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
                        if (((int)(NativeSupport.raw(760, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 760, v197);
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
                        if (zi.v[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = zi.v[0].getName();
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
                        if (zi.v[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = zi.v[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.A[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.A[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.A[0][0];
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
                                if (((int)(NativeSupport.raw(790, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 790, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.A[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.A[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.A[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.A[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.A[0].toString();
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
                        if (zi.class == 0) {
                            // goto LABEL_4;
                        }
                        if (zi.j == 0) {
                            // goto LABEL_4;
                        }
                        v315 = zi.j(&0x6CD89B851B503);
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
            if (zi.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.v == 0) {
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
        if (Class.v == 0) {
            // goto LABEL_289;
        }
        Class.v[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef431ce710  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
    // lift confidence: low
    private static MethodHandle c(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, long arg4, long arg5) {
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
            if ((((int)v138) != 69) && (((int)v138) != 80)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 235) || (((int)v138) == 222)) {
            // label LABEL_11:
            if (zi.class == 0) {
                // goto LABEL_22;
            }
            if (zi.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (zi.k == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, zi.class, zi.k, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (zi.v == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, zi.class, zi.v);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (zi.i == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, zi.class, zi.i, arg4);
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
                        case 235:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 222:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 80:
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
        if (zi.class == 0) {
            // goto LABEL_22;
        }
        if (zi.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, zi.class, zi.l, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (zi.v == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, zi.class, zi.v);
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
        if (zi.i == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, zi.class, zi.i, arg4);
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
                                if (v138 == 105) {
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
        if (((int)(NativeSupport.raw(795, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 795, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(797, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 797, v110);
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
        if (((int)(NativeSupport.raw(799, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 799, v113);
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

    // native EA: 0x46ef431d0530  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object c(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, Object[] arg4) {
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
                            v42 = zi.c(arg0);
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

    // native EA: 0x46ef431d0bb0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite f(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (zi.class == 0) {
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
        if (zi.class == 0) {
            v30 = NativeSupport.raw(a1);
            // goto LABEL_20;
        }
        v81 = NativeSupport.raw(a1, "c");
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
        if (((int)(NativeSupport.raw(796, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 796, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(798, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 798, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(800, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 800, v79);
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
            super.<init>(v86, zi.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef431d1d60  (()V)
    // lift confidence: low
    private static void _7ddd5f514a903636fd55abe3cc8727cd() {
            long v14;
            long v25;
            long v30;
            long v35;
            long v39;
            long v43;
            int v44;
            long v47;
            long v49;
            long v50;
            long v52;
            int v53;
            long v56;
            int v57;
            long v64;
            long v71;
            long v72;
            long v74;
            int v78;
            int v80;
            long v81;
            long v84;
            long v85;
            long v87;
            int v100;
            int v106;
            long v114;
            long v121;
            long v126;
            long v127;
            long v129;
            long v134;
            long v135;
            long v137;
            long v141;
            long v144;
            int v145;
            int v146;
            long v153;
            int v154;
            long v164;
            long v169;
            long v171;
            long v172;
            long v174;
            int v183;
            long v186;
            long v187;
            long v189;
            long v193;
            long v195;
            long v197;
            long v199;
            long v201;
            long v203;
            long v205;
            long v207;
            long v209;
            int v223;
            int v225;
            long v227;
            int v228;
            long v230;
            int v231;
            long v233;
            int v234;
            long v236;
            int v237;
            int v239;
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
            int v255;
            long v256;
            int v257;
            long v258;
            int v259;
            long v269;
            int v278;
            long v279;
            long v281;
            long v283;
            long v284;
            long v286;
            long v289;
            long v291;
            long v293;
            long v295;
            long v297;
            long v299;
            long v301;
            long v303;
            int v311;
            long v319;
            long v326;
            long v331;
            long v332;
            long v334;
            long v339;
            long v340;
            long v342;
            long v346;
            long v350;
            int v359;
            int v365;
            int v366;
            long v379;
            long v384;
            long v386;
            long v387;
            long v389;
            int v399;
            long v401;
            long v402;
            long v404;
            long v408;
            long v410;
            long v412;
            long v414;
            long v416;
            long v418;
            long v420;
            long v422;
            long v424;
            int v428;
            int v430;
            long v432;
            int v433;
            long v435;
            int v436;
            long v438;
            int v439;
            long v441;
            int v442;
            int v444;
            int v448;
            long v449;
            int v450;
            long v451;
            int v452;
            long v453;
            int v454;
            long v455;
            int v456;
            long v457;
            int v458;
            long v459;
            int v460;
            long v461;
            int v462;
            long v463;
            int v474;
            int v488;
            int v489;
            long v498;
            long v504;
            long v506;
            long v513;
            long v518;
            long v528;
            long v530;
            long v536;
            long v538;
            long v542;
            long v546;
            long v550;
            long v560;
            long v561;
            long v562;
            long v563;
            long v566;
            long v567;
            long v569;
            long v570;
            long v571;
            long v573;
            long v574;
            long v575;
            long v576;
            long v577;
            long v578;
            long v579;
            long v602;
            long v603;
            long v604;
            long v606;
            long v607;
            long v608;
            long v609;
            long v610;
            long v611;
            long v612;
            long v613;
            long v614;
            long v615;
            long v616;
            long v617;
            long v618;
            long v619;
            int v705;
            int v730;
            int v733;
            Object[] v734 = new Object[2];
            Object[] v736 = new Object[2];
            Object[] v738 = new Object[2];
            Object[] v740 = new Object[2];
            Object[] v742 = new Object[4];
            Object[] v744 = new Object[4];
            Object[] v746 = new Object[4];
            Object[] v747 = new Object[4];
            Object[] v748 = new Object[6];
            Object[] v749 = new Object[24];
            Object[] v751 = new Object[39];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v560 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v560 == 0) {
            // goto LABEL_552;
        }
        v560 = v560.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Me == 0) {
            // goto LABEL_4;
        }
        v560 = odd.Me(v560);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (zi.class == 0) {
            // goto LABEL_4;
        }
        if (zi.e == 0) {
            // goto LABEL_4;
        }
        zi.e = v560;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = zi.e ^ 0xE617C85CBBC;
        v560 = (int)(((zi.e ^ 0xE617C85CBBC) >> 32) >>> 32);
        v560 = 57;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v560 = new Object[(int)v560];
        if (v560 == 0) {
            // goto LABEL_4;
        }
        if (zi.v == 0) {
            // goto LABEL_4;
        }
        zi.v = v560;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v560 = 57;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v560 = new String[(int)v560];
        if (v560 == 0) {
            // goto LABEL_4;
        }
        if (zi.A == 0) {
            // goto LABEL_4;
        }
        zi.A = v560;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (zi.c == 0) {
            // goto LABEL_4;
        }
        zi.c();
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
        v562.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v25 == 0) {
            // goto LABEL_552;
        }
        super.<init>(v562);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (zi.class == 0) {
            // goto LABEL_4;
        }
        if (zi.j == 0) {
            // goto LABEL_4;
        }
        zi.j = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(810, v619))) != 0) {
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
            v619 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v619);
            v30 = sub_46EF4360ED20(env, 810, v49);
        }
        v560 = Cipher.getInstance(v30);
        v561 = (int)(((int)(v560 >>> 32)) >>> 32);
        v561 = 2;
        if (((int)(NativeSupport.raw(813, v618))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v618 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v618);
            v35 = sub_46EF4360ED20(env, 813, v52);
        }
        v562.m256i_i64[0] = v35;
        v562.m256i_i64[0] = SecretKeyFactory.getInstance(v562);
        v562.m256i_i32[2] = 8;
        v39 = new byte[8];
        v562.m256i_i64[1] = v39;
        if (v39 != 0) {
            v562.m256i_i64[2] = v39;
            v562.m256i_i32[6] = 0;
            v578 = HIBYTE(zi.e);
            v603 = SHIBYTE(zi.e);
            v563 = (int)(SHIBYTE(zi.e));
            if ((v562.m256i_i32[6] >= v39.length) || (v562.m256i_i32[6] < 0)) {
                // label LABEL_493:
                // goto LABEL_553;
            }
            NativeSupport.setByteArrayRegion(v39, v562.m256i_u32[6], 1, v563);
            while (1) {
                v562.m256i_i64[2] = v562.m256i_i64[1];
                v562.m256i_i32[6] = 1;
                v56 = ((long)(v14 << 8)) >> 56;
                v563 = (int)(((int)(v56 >>> 32)) >>> 32);
                v563 = (byte)v56;
                if (v562.m256i_i64[1] == 0) {
                    break;
                }
                v57 = v562.m256i_i64[1].length;
                if ((v562.m256i_i32[6] >= v57) || (v562.m256i_i32[6] < 0)) {
                    // goto LABEL_493;
                }
                NativeSupport.setByteArrayRegion(v562.m256i_i64[1], v562.m256i_u32[6], 1, v563);
                if (0 < 0xFF) {
                    v53 = 0 + 1;
                } else {
                    v733 = *v562.m256i_i8;
                    *v562.m256i_i8 = v733;
                }
                v562.m256i_i32[4] = ++v44;
                v562.m256i_i32[6] = 8;
                v43 = 8 + 8;
                if (8 == 56) {
                    v562.m256i_i64[2] = new DESKeySpec();
                    if (v562.m256i_i64[2] != 0) {
                        *(v562.m256i_u64[2]) = *(v562.m256i_u64[1]);
                        v562.m256i_i64[1] = v562.m256i_i64[3];
                        v562.m256i_i64[2] = v562.m256i_i64[3];
                        v562.m256i_i64[3] = v562.m256i_i64[2];
                        if (v562.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v562.m256i_u64[3]);
                        if (v562.m256i_i64[0] == 0) {
                            break;
                        }
                        v562.m256i_i64[0] = v562.m256i_i64[0].generateSecret(v562.m256i_u64[1]);
                        v64 = new IvParameterSpec();
                        v562.m256i_i64[1] = v64;
                        if (v64 != 0) {
                            v562.m256i_i64[2] = v64;
                            v562.m256i_i32[6] = 8;
                            v562.m256i_i64[3] = new byte[8];
                            if (v562.m256i_i64[3] != 0) {
                                if (v562.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v562.m256i_u64[3]);
                                if (v560 == 0) {
                                    break;
                                }
                                v560.init(v561);
                                v560 = 3;
                                v560 = new String[(int)v560];
                                if (v560 != 0) {
                                    v560 = 0;
                                    if (((int)(NativeSupport.raw(817, v617))) != 0) {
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
                                        v72 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v617 = v72.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v74 = NewGlobalRef(v617);
                                        v71 = sub_46EF4360ED20(env, 817, v74);
                                    }
                                    v560 = sub_46EF4360F510(env, v71);
                                    v571 = v560;
                                    while (1) {
                                        v567 = 0;
                                        v570 = 0;
                                        v80 = (-1) + 1;
                                        v561 = (-1) + 1;
                                        v81 = (int)(((int)(v561 >>> 32)) >>> 32);
                                        v562.m256i_i32[2] = 24;
                                        v573 = 24;
                                        v81 = (24 + (-1)) + 1;
                                        v562.m256i_i64[0] = v81;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v71 == 0) {
                                            // goto LABEL_552;
                                        }
                                        v560 = v71.substring(v561);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v561 = -1;
                                        if (((int)(NativeSupport.raw(822, v616))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v85 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v616 = v85.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v87 = NewGlobalRef(v616);
                                            v84 = sub_46EF4360ED20(env, 822, v87);
                                        }
                                        v562.m256i_i64[0] = v84;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.getBytes == 0) {
                                            break;
                                        }
                                        if (v560 == 0) {
                                            // goto LABEL_552;
                                        }
                                        v561 = v560.getBytes(v562);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v562.m256i_i64[0] = v561;
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v560 == 0) {
                                            // goto LABEL_552;
                                        }
                                        v561 = v560.doFinal(v562);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (zi.class == 0) {
                                            break;
                                        }
                                        if (zi.a == 0) {
                                            break;
                                        }
                                        v561 = zi.a(v561);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.intern == 0) {
                                            break;
                                        }
                                        if (v561 == 0) {
                                            // goto LABEL_552;
                                        }
                                        v561 = v561.intern();
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)v567) < 0xFF) {
                                            v100 = v567 + 1;
        }
                                        v567 = 0;
                                        v562.m256i_i32[0] = v570;
                                        v562.m256i_i64[0] = v561;
                                        if (v560 == 0) {
                                            // goto LABEL_552;
                                        }
                                        v560[(int)v570] = v561;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v560 = v573 + v80;
                                        v561 = __PAIR64__((int)(v560 >>> 32), v571);
                                        if ((((int)v573) + v80) >= ((int)v571)) {
                                            if (zi.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (zi.g == 0) {
                                                // goto LABEL_4;
                                            }
                                            zi.g = v560;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (ConcurrentHashMap.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v114 = new ConcurrentHashMap();
                                            if (v114 == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v114 == 0) {
                                                // goto LABEL_552;
                                            }
                                            super.<init>();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (zi.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (zi.h == 0) {
                                                // goto LABEL_4;
                                            }
                                            zi.h = v114;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (HashMap.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v121 = new HashMap();
                                            if (v121 == 0) {
                                                // goto LABEL_4;
                                            }
                                            v562.m256i_i32[0] = 13;
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v121 == 0) {
                                                // goto LABEL_552;
                                            }
                                            super.<init>(v562);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (zi.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (zi.q == 0) {
                                                // goto LABEL_4;
                                            }
                                            zi.q = v121;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(824, v615))) != 0) {
                                            } else {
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
                                                v615 = v127.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v129 = NewGlobalRef(v615);
                                                v126 = sub_46EF4360ED20(env, 824, v129);
                                            }
                                            if (Cipher.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (Cipher.getInstance == 0) {
                                                // goto LABEL_4;
                                            }
                                            v560 = Cipher.getInstance(v126);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v561 = (int)(((int)(v560 >>> 32)) >>> 32);
                                            v561 = 2;
                                            if (((int)(NativeSupport.raw(826, v614))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v135 = NativeSupport.newString(&4522052);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v614 = v135.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v137 = NewGlobalRef(v614);
                                                v134 = sub_46EF4360ED20(env, 826, v137);
                                            }
                                            v562.m256i_i64[0] = v134;
                                            if (SecretKeyFactory.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (SecretKeyFactory.getInstance == 0) {
                                                // goto LABEL_4;
                                            }
                                            v562.m256i_i64[0] = SecretKeyFactory.getInstance(v562);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v562.m256i_i32[2] = 8;
                                            v141 = new byte[8];
                                            v562.m256i_i64[1] = v141;
                                            if (v141 == 0) {
                                                // goto LABEL_4;
                                            }
                                            v562.m256i_i64[2] = v141;
                                            v562.m256i_i32[6] = 0;
                                            v563 = __PAIR64__((int)(v578 >>> 32), v603);
                                            if ((v562.m256i_i32[6] >= v141.length) || (v562.m256i_i32[6] < 0)) {
                                                // goto LABEL_493;
                                            }
                                            NativeSupport.setByteArrayRegion(v141, v562.m256i_u32[6], 1, v563);
                                            while (1) {
                                                v562.m256i_i64[2] = v562.m256i_i64[1];
                                                v570 = 1;
                                                v562.m256i_i32[6] = 1;
                                                v153 = ((long)(v14 << 8)) >> 56;
                                                v563 = (int)(((int)(v153 >>> 32)) >>> 32);
                                                v563 = (byte)v153;
                                                if (v562.m256i_i64[1] == 0) {
                                                    // goto LABEL_552;
                                                }
                                                v154 = v562.m256i_i64[1].length;
                                                if ((v562.m256i_i32[6] >= v154) || (v562.m256i_i32[6] < 0)) {
                                                    // goto LABEL_493;
                                                }
                                                NativeSupport.setByteArrayRegion(v562.m256i_i64[1], v562.m256i_u32[6], 1, v563);
                                                if (v567 >= 0xFF) {
                                                    v730 = *v562.m256i_i8;
                                                    *v562.m256i_i8 = v730;
                                                } else {
                                                    ++v146;
                                                }
                                                v145 = v570 + 1;
                                                v562.m256i_i32[4] = v570 + 1;
                                                v562.m256i_i32[6] = 8;
                                                v144 = 8 + 8;
                                                v566 = 0;
                                                if (v144 == 64) {
                                                    if (DESKeySpec.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v562.m256i_i64[2] = new DESKeySpec();
                                                    if (v562.m256i_i64[2] == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    *(v562.m256i_u64[2]) = *(v562.m256i_u64[1]);
                                                    v562.m256i_i64[1] = v562.m256i_i64[3];
                                                    v562.m256i_i64[2] = v562.m256i_i64[3];
                                                    v562.m256i_i64[3] = v562.m256i_i64[2];
                                                    if (self. >= init>) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (v562.m256i_i64[2] == 0) {
                                                        // goto LABEL_552;
                                                    }
                                                    super.<init>(v562.m256i_u64[3]);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (SecretKeyFactory.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.generateSecret == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (v562.m256i_i64[0] == 0) {
                                                        // goto LABEL_552;
                                                    }
                                                    v562.m256i_i64[0] = v562.m256i_i64[0].generateSecret(v562.m256i_u64[1]);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (IvParameterSpec.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v164 = new IvParameterSpec();
                                                    v562.m256i_i64[1] = v164;
                                                    if (v164 == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v562.m256i_i64[2] = v164;
                                                    v562.m256i_i32[6] = 8;
                                                    v562.m256i_i64[3] = new byte[8];
                                                    if (v562.m256i_i64[3] == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (IvParameterSpec.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self. >= init>) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (v562.m256i_i64[2] == 0) {
                                                        // goto LABEL_552;
                                                    }
                                                    super.<init>(v562.m256i_u64[3]);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Cipher.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.init == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (v560 == 0) {
                                                        // goto LABEL_552;
                                                    }
                                                    v560.init(v561);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v560 = 17;
                                                    v169 = new long[17];
                                                    if (v169 == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v560 = 0;
                                                    if (((int)(NativeSupport.raw(831, v613))) != 0) {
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
                                                        v172 = NativeSupport.newString(stack);
                                                        if (String.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.intern == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v613 = v172.intern();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v174 = NewGlobalRef(v613);
                                                        v171 = sub_46EF4360ED20(env, 831, v174);
                                                    }
                                                    v560 = sub_46EF4360F510(env, v171);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v561 = 0;
                                                    v562.m256i_i32[0] = 8;
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    // label LABEL_211:
                                                    v569 = v560;
                                                    v575 = v566;
                                                    v566 = 8;
                                                    if (self.substring == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (v171 == 0) {
                                                        // goto LABEL_552;
                                                    }
                                                    v560 = v171.substring(v561);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (((int)(NativeSupport.raw(832, v612))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v187 = NativeSupport.newString(stack);
                                                        if (self.intern == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v612 = v187.intern();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v189 = NewGlobalRef(v612);
                                                        v186 = sub_46EF4360ED20(env, 832, v189);
                                                    }
                                                    if (self.getBytes == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (v560 != 0) {
                                                        v560 = v560.getBytes(v186);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v561 = 0;
                                                        v562.m256i_i64[0] = v560;
                                                        v562.m256i_i32[2] = 0;
                                                        if (v560 != 0) {
                                                            if ((v562.m256i_i32[2] < v560.length) && (v562.m256i_i32[2] >= 0)) {
                                                                v193 = GetPrimitiveArrayCritical(v560, 0);
                                                                v562.m256i_i32[0] = *(v193 + v562.m256i_i32[2]);
                                                                ReleasePrimitiveArrayCritical(v560, v193, 2);
                                                                v562.m256i_i64[0] = ((long)v562.m256i_u32[0]) << 56;
                                                                v562.m256i_i64[1] = v560;
                                                                v562.m256i_i32[4] = 1;
                                                                if ((v562.m256i_i32[4] < v560.length) && (v562.m256i_i32[4] >= 0)) {
                                                                    v195 = GetPrimitiveArrayCritical(v560, 0);
                                                                    v562.m256i_i32[2] = *(v195 + v562.m256i_i32[4]);
                                                                    ReleasePrimitiveArrayCritical(v560, v195, 2);
                                                                    v562.m256i_i64[2] = 2;
                                                                    v562.m256i_i64[0] = ((long)v562.m256i_u8[8]) << 48;
                                                                    v562.m256i_i64[1] = v560;
                                                                    if ((v562.m256i_i32[4] < v560.length) && (v562.m256i_i32[4] >= 0)) {
                                                                        v197 = GetPrimitiveArrayCritical(v560, 0);
                                                                        v562.m256i_i32[2] = *(v197 + v562.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v560, v197, 2);
                                                                        v562.m256i_i64[2] = 3;
                                                                        v562.m256i_i64[0] = ((long)v562.m256i_u8[8]) << 40;
                                                                        v562.m256i_i64[1] = v560;
                                                                        if ((v562.m256i_i32[4] < v560.length) && (v562.m256i_i32[4] >= 0)) {
                                                                            v199 = GetPrimitiveArrayCritical(v560, 0);
                                                                            v562.m256i_i32[2] = *(v199 + v562.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v560, v199, 2);
                                                                            v562.m256i_i64[2] = 4;
                                                                            v562.m256i_i64[0] = ((long)v562.m256i_u8[8]) << 32;
                                                                            v562.m256i_i64[1] = v560;
                                                                            if ((v562.m256i_i32[4] < v560.length) && (v562.m256i_i32[4] >= 0)) {
                                                                                v201 = GetPrimitiveArrayCritical(v560, 0);
                                                                                v562.m256i_i32[2] = *(v201 + v562.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v560, v201, 2);
                                                                                v562.m256i_i64[2] = 5;
                                                                                v562.m256i_i64[0] = (int)(v562.m256i_i32[2] << 24);
                                                                                v562.m256i_i64[1] = v560;
                                                                                if ((v562.m256i_i32[4] < v560.length) && (v562.m256i_i32[4] >= 0)) {
                                                                                    v203 = GetPrimitiveArrayCritical(v560, 0);
                                                                                    v562.m256i_i32[2] = *(v203 + v562.m256i_i32[4]);
                                                                                    ReleasePrimitiveArrayCritical(v560, v203, 2);
                                                                                    v562.m256i_i64[2] = 6;
                                                                                    v562.m256i_i64[0] = v562.m256i_u8[8] << 16;
                                                                                    v562.m256i_i64[1] = v560;
                                                                                    if ((v562.m256i_i32[4] < v560.length) && (v562.m256i_i32[4] >= 0)) {
                                                                                        v205 = GetPrimitiveArrayCritical(v560, 0);
                                                                                        v562.m256i_i32[2] = *(v205 + v562.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v560, v205, 2);
                                                                                        v562.m256i_i64[2] = 7;
                                                                                        v562.m256i_i64[0] = (int)(v562.m256i_i16[4] << 8);
                                                                                        v562.m256i_i64[1] = v560;
                                                                                        if ((v562.m256i_i32[4] < v560.length) && (v562.m256i_i32[4] >= 0)) {
                                                                                            v207 = GetPrimitiveArrayCritical(v560, 0);
                                                                                            v562.m256i_i32[2] = *(v207 + v562.m256i_i32[4]);
                                                                                            ReleasePrimitiveArrayCritical(v560, v207, 2);
                                                                                            v562.m256i_i64[0] = v562.m256i_u8[8];
                                                                                            v562.m256i_i64[1] = 0xFFFFFFFF;
                                                                                            *(v562.m256i_u64[1]) = *v562.m256i_i8;
                                                                                            v562.m256i_i64[0] = v562.m256i_i64[2];
                                                                                            v562.m256i_i32[2] = 8;
                                                                                            v209 = new byte[8];
                                                                                            v562.m256i_i64[1] = v209;
                                                                                            if (v209 == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v577 = 0 + 1;
                                                                                            v602 = v575;
                                                                                            while (1) {
                                                                                                v575 = v566;
                                                                                                v574 = v569;
                                                                                                v579 = v577;
                                                                                                v562.m256i_i64[2] = v209;
                                                                                                v562.m256i_i32[6] = 0;
                                                                                                v563 = (int)(SHIBYTE(v562.m256i_i64[1]));
                                                                                                if (v562.m256i_i32[6] >= v209.length) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v562.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v209, v562.m256i_u32[6], 1, v563);
                                                                                                v562.m256i_i64[2] = v562.m256i_i64[1];
                                                                                                v562.m256i_i32[6] = 1;
                                                                                                v563 = (int)(SBYTE6(v562.m256i_i64[1]));
                                                                                                v223 = v562.m256i_i64[1].length;
                                                                                                if (v562.m256i_i32[6] >= v223) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v562.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v562.m256i_i64[1], v562.m256i_u32[6], 1, v563);
                                                                                                v562.m256i_i64[2] = v562.m256i_i64[1];
                                                                                                v562.m256i_i32[6] = 2;
                                                                                                v563 = (int)(SBYTE5(v562.m256i_i64[1]));
                                                                                                v225 = v562.m256i_i64[1].length;
                                                                                                if (v562.m256i_i32[6] >= v225) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v562.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v562.m256i_i64[1], v562.m256i_u32[6], 1, v563);
                                                                                                v562.m256i_i64[2] = v562.m256i_i64[1];
                                                                                                v562.m256i_i32[6] = 3;
                                                                                                v227 = (int)(v562.m256i_i64[1] >>> 32);
                                                                                                v227 = SBYTE4(v562.m256i_i64[1]);
                                                                                                v228 = v562.m256i_i64[1].length;
                                                                                                if (v562.m256i_i32[6] >= v228) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v562.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v562.m256i_i64[1], v562.m256i_u32[6], 1, v227);
                                                                                                v562.m256i_i64[2] = v562.m256i_i64[1];
                                                                                                v562.m256i_i32[6] = 4;
                                                                                                v230 = v562.m256i_i64[1] >> 24;
                                                                                                v230 = SBYTE3(v562.m256i_i64[1]);
                                                                                                v231 = v562.m256i_i64[1].length;
                                                                                                if (v562.m256i_i32[6] >= v231) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v562.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v562.m256i_i64[1], v562.m256i_u32[6], 1, v230);
                                                                                                v562.m256i_i64[2] = v562.m256i_i64[1];
                                                                                                v562.m256i_i32[6] = 5;
                                                                                                v233 = v562.m256i_i64[1] >> 16;
                                                                                                v233 = SBYTE2(v562.m256i_i64[1]);
                                                                                                v234 = v562.m256i_i64[1].length;
                                                                                                if (v562.m256i_i32[6] >= v234) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v562.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v562.m256i_i64[1], v562.m256i_u32[6], 1, v233);
                                                                                                v562.m256i_i64[2] = v562.m256i_i64[1];
                                                                                                v562.m256i_i32[6] = 6;
                                                                                                v236 = v562.m256i_i64[1] >> 8;
                                                                                                v236 = SBYTE1(v562.m256i_i64[1]);
                                                                                                v237 = v562.m256i_i64[1].length;
                                                                                                if (v562.m256i_i32[6] >= v237) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v562.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v562.m256i_i64[1], v562.m256i_u32[6], 1, v236);
                                                                                                v562.m256i_i64[2] = v562.m256i_i64[1];
                                                                                                v562.m256i_i32[6] = 7;
                                                                                                v563 = (int)(((int)(v562.m256i_i64[1] >>> 32)) >>> 32);
                                                                                                v563 = (byte)v562.m256i_i64[1];
                                                                                                v239 = v562.m256i_i64[1].length;
                                                                                                if ((v562.m256i_i32[6] >= v239) || (v562.m256i_i32[6] < 0)) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v562.m256i_i64[1], v562.m256i_u32[6], 1, v563);
                                                                                                v562.m256i_i64[1] = v560;
                                                                                                v562.m256i_i64[2] = v562.m256i_i64[1];
                                                                                                if (Cipher.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (self.doFinal == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (v562.m256i_i64[1] == 0) {
                                                                                                    // goto LABEL_552;
                                                                                                }
                                                                                                v562.m256i_i64[1] = v562.m256i_i64[1].doFinal(v562.m256i_u64[2]);
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v562.m256i_i32[4] = 0;
                                                                                                if (v562.m256i_i64[1] == 0) {
                                                                                                    // goto LABEL_552;
                                                                                                }
                                                                                                v243 = v562.m256i_i64[1].length;
                                                                                                if (v562.m256i_i32[4] >= v243) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v562.m256i_i32[4] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                v244 = GetPrimitiveArrayCritical(v562.m256i_i64[1], 0);
                                                                                                v562.m256i_i32[2] = *(v244 + v562.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v562.m256i_i64[1], v244, 2);
                                                                                                v562.m256i_i64[1] = ((long)v562.m256i_u32[2]) << 56;
                                                                                                v562.m256i_i64[2] = v562.m256i_i64[1];
                                                                                                v562.m256i_i32[6] = 1;
                                                                                                v245 = v562.m256i_i64[1].length;
                                                                                                if (v562.m256i_i32[6] >= v245) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v562.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                v246 = GetPrimitiveArrayCritical(v562.m256i_i64[1], 0);
                                                                                                v562.m256i_i32[4] = *(v246 + v562.m256i_i32[6]);
                                                                                                ReleasePrimitiveArrayCritical(v562.m256i_i64[1], v246, 2);
                                                                                                v562.m256i_i64[3] = 2;
                                                                                                v562.m256i_i64[1] = ((long)v562.m256i_u8[16]) << 48;
                                                                                                v562.m256i_i64[2] = v562.m256i_i64[1];
                                                                                                v247 = v562.m256i_i64[1].length;
                                                                                                if (v562.m256i_i32[6] >= v247) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v562.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                v248 = GetPrimitiveArrayCritical(v562.m256i_i64[1], 0);
                                                                                                v562.m256i_i32[4] = *(v248 + v562.m256i_i32[6]);
                                                                                                ReleasePrimitiveArrayCritical(v562.m256i_i64[1], v248, 2);
                                                                                                v562.m256i_i64[3] = 3;
                                                                                                v562.m256i_i64[1] = ((long)v562.m256i_u8[16]) << 40;
                                                                                                v562.m256i_i64[2] = v562.m256i_i64[1];
                                                                                                v249 = v562.m256i_i64[1].length;
                                                                                                if (v562.m256i_i32[6] >= v249) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v562.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                v250 = GetPrimitiveArrayCritical(v562.m256i_i64[1], 0);
                                                                                                v562.m256i_i32[4] = *(v250 + v562.m256i_i32[6]);
                                                                                                ReleasePrimitiveArrayCritical(v562.m256i_i64[1], v250, 2);
                                                                                                v562.m256i_i64[3] = 4;
                                                                                                v562.m256i_i64[1] = ((long)v562.m256i_u8[16]) << 32;
                                                                                                v562.m256i_i64[2] = v562.m256i_i64[1];
                                                                                                v251 = v562.m256i_i64[1].length;
                                                                                                if (v562.m256i_i32[6] >= v251) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v562.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                v252 = GetPrimitiveArrayCritical(v562.m256i_i64[1], 0);
                                                                                                v562.m256i_i32[4] = *(v252 + v562.m256i_i32[6]);
                                                                                                ReleasePrimitiveArrayCritical(v562.m256i_i64[1], v252, 2);
                                                                                                v562.m256i_i64[3] = 5;
                                                                                                v562.m256i_i64[1] = (int)(v562.m256i_i32[4] << 24);
                                                                                                v562.m256i_i64[2] = v562.m256i_i64[1];
                                                                                                v253 = v562.m256i_i64[1].length;
                                                                                                if (v562.m256i_i32[6] >= v253) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v562.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                v254 = GetPrimitiveArrayCritical(v562.m256i_i64[1], 0);
                                                                                                v562.m256i_i32[4] = *(v254 + v562.m256i_i32[6]);
                                                                                                ReleasePrimitiveArrayCritical(v562.m256i_i64[1], v254, 2);
                                                                                                v562.m256i_i64[3] = 6;
                                                                                                v562.m256i_i64[1] = v562.m256i_u8[16] << 16;
                                                                                                v562.m256i_i64[2] = v562.m256i_i64[1];
                                                                                                v255 = v562.m256i_i64[1].length;
                                                                                                if (v562.m256i_i32[6] >= v255) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v562.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                v256 = GetPrimitiveArrayCritical(v562.m256i_i64[1], 0);
                                                                                                v562.m256i_i32[4] = *(v256 + v562.m256i_i32[6]);
                                                                                                ReleasePrimitiveArrayCritical(v562.m256i_i64[1], v256, 2);
                                                                                                v562.m256i_i64[3] = 7;
                                                                                                v562.m256i_i64[1] = (int)(v562.m256i_i16[8] << 8);
                                                                                                v562.m256i_i64[2] = v562.m256i_i64[1];
                                                                                                v257 = v562.m256i_i64[1].length;
                                                                                                if ((v562.m256i_i32[6] >= v257) || (v562.m256i_i32[6] < 0)) {
                                                                                                    break;
                                                                                                }
                                                                                                v258 = GetPrimitiveArrayCritical(v562.m256i_i64[1], 0);
                                                                                                v562.m256i_i32[4] = *(v258 + v562.m256i_i32[6]);
                                                                                                ReleasePrimitiveArrayCritical(v562.m256i_i64[1], v258, 2);
                                                                                                v562.m256i_i64[3] = 255;
                                                                                                v562.m256i_i64[1] = v562.m256i_u8[16];
                                                                                                *(v562.m256i_u64[1]) = *v562.m256i_i8;
                                                                                                v562.m256i_i64[0] = v562.m256i_i64[2];
                                                                                                if (v602 >= 0xFF) {
                                                                                                } else {
                                                                                                    v259 = v602 + 1;
                                                                                                }
                                                                                                v573 = v259;
                                                                                                if (v562.m256i_i32[2] != 0) {
                                                                                                    if (v169 == 0) {
                                                                                                        // goto LABEL_552;
                                                                                                    }
                                                                                                    if ((((int)v561) >= v169.length) || (((int)v561) < 0)) {
                                                                                                        // goto LABEL_493;
                                                                                                    }
                                                                                                    SetLongArrayRegion(v169, (int)v561, 1, v562.m256i_i64[0]);
                                                                                                    v560 = v575;
                                                                                                    v561 = v574;
                                                                                                    if (((int)v575) < ((int)v574)) {
                                                                                                        if (((int)v573) == 255) {
                                                                                                        } else {
                                                                                                            v311 = v573 + 1;
                                                                                                        }
                                                                                                        v561 = v575;
                                                                                                        v183 = v575 + 8;
                                                                                                        v562.m256i_i32[0] = v575 + 8;
                                                                                                        v566 = v311;
                                                                                                        // goto LABEL_211;
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (((int)(NativeSupport.raw(834, v611))) != 0) {
                                                                                                    } else {
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        v279 = NativeSupport.newString(stack);
                                                                                                        if (String.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (self.intern == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v611 = v279.intern();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v281 = NewGlobalRef(v611);
                                                                                                        v269 = sub_46EF4360ED20(env, 834, v281);
                                                                                                    }
                                                                                                    v560 = sub_46EF4360F510(env, v269);
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                } else {
                                                                                                    if (v560 == 0) {
                                                                                                        // goto LABEL_552;
                                                                                                    }
                                                                                                    if ((((int)v269) >= v560.length) || (((int)v269) < 0)) {
                                                                                                        // goto LABEL_493;
                                                                                                    }
                                                                                                    SetLongArrayRegion(v169, (int)v269, 1, v562.m256i_i64[0]);
                                                                                                    v560 = v575;
                                                                                                    v561 = v574;
                                                                                                    if (((int)v575) >= ((int)v574)) {
                                                                                                        if (zi.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (zi.n == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        zi.n = v566;
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (ConcurrentHashMap.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v319 = new ConcurrentHashMap();
                                                                                                        if (v319 == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (self. >= init>) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (v319 == 0) {
                                                                                                            // goto LABEL_552;
                                                                                                        }
                                                                                                        super.<init>();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (zi.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (zi.p == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        zi.p = v319;
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (HashMap.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v326 = new HashMap();
                                                                                                        if (v326 == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v562.m256i_i32[0] = 13;
                                                                                                        if (self. >= init>) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (v326 == 0) {
                                                                                                            // goto LABEL_552;
                                                                                                        }
                                                                                                        super.<init>(v562);
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (zi.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (zi.u == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        zi.u = v326;
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (((int)(NativeSupport.raw(839, v609))) != 0) {
                                                                                                        } else {
                                                                                                            __rdtsc();
                                                                                                            __rdtsc();
                                                                                                            __rdtsc();
                                                                                                            __rdtsc();
                                                                                                            __rdtsc();
                                                                                                            v332 = NativeSupport.newString(stack);
                                                                                                            if (String.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (self.intern == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v609 = v332.intern();
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v334 = NewGlobalRef(v609);
                                                                                                            v331 = sub_46EF4360ED20(env, 839, v334);
                                                                                                        }
                                                                                                        if (Cipher.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (Cipher.getInstance == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v560 = Cipher.getInstance(v331);
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v561 = (int)(((int)(v560 >>> 32)) >>> 32);
                                                                                                        v561 = 2;
                                                                                                        if (((int)(NativeSupport.raw(840, v608))) != 0) {
                                                                                                        } else {
                                                                                                            __rdtsc();
                                                                                                            v340 = NativeSupport.newString(&4522052);
                                                                                                            if (String.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (self.intern == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v608 = v340.intern();
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v342 = NewGlobalRef(v608);
                                                                                                            v339 = sub_46EF4360ED20(env, 840, v342);
                                                                                                        }
                                                                                                        v562.m256i_i64[0] = v339;
                                                                                                        if (SecretKeyFactory.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (SecretKeyFactory.getInstance == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v562.m256i_i64[0] = SecretKeyFactory.getInstance(v562);
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v562.m256i_i32[2] = 8;
                                                                                                        v346 = new byte[8];
                                                                                                        v562.m256i_i64[1] = v346;
                                                                                                        if (v346 == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v562.m256i_i64[2] = v346;
                                                                                                        v562.m256i_i32[6] = 0;
                                                                                                        v563 = __PAIR64__((int)(v578 >>> 32), v603);
                                                                                                        if ((v562.m256i_i32[6] >= v346.length) || (v562.m256i_i32[6] < 0)) {
                                                                                                            // goto LABEL_493;
                                                                                                        }
                                                                                                        NativeSupport.setByteArrayRegion(v346, v562.m256i_u32[6], 1, v563);
                                                                                                        while (1) {
                                                                                                            v562.m256i_i64[2] = v562.m256i_i64[1];
                                                                                                            v579 = 1;
                                                                                                            v562.m256i_i32[6] = 1;
                                                                                                            v563 = (int)((byte)(((long)(v14 << 8)) >> 56));
                                                                                                            if (v562.m256i_i64[1] == 0) {
                                                                                                                // goto LABEL_552;
                                                                                                            }
                                                                                                            v365 = v562.m256i_i64[1].length;
                                                                                                            if ((v562.m256i_i32[6] >= v365) || (v562.m256i_i32[6] < 0)) {
                                                                                                                // goto LABEL_493;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v562.m256i_i64[1], v562.m256i_u32[6], 1, v563);
                                                                                                            if (v573 >= 0xFF) {
                                                                                                                v705 = *v562.m256i_i8;
                                                                                                                *v562.m256i_i8 = v705;
                                                                                                            } else {
                                                                                                                v366 = v573 + 1;
                                                                                                            }
                                                                                                            v603 = v366;
                                                                                                            v359 = v579 + 1;
                                                                                                            v562.m256i_i32[4] = v579 + 1;
                                                                                                            v562.m256i_i32[6] = 8;
                                                                                                            v350 = 8 + 8;
                                                                                                            v573 = v603;
                                                                                                            if (8 == 56) {
                                                                                                                v562.m256i_i64[2] = new DESKeySpec();
                                                                                                                if (v562.m256i_i64[2] != 0) {
                                                                                                                    *(v562.m256i_u64[2]) = *(v562.m256i_u64[1]);
                                                                                                                    v562.m256i_i64[1] = v562.m256i_i64[3];
                                                                                                                    v562.m256i_i64[2] = v562.m256i_i64[3];
                                                                                                                    v562.m256i_i64[3] = v562.m256i_i64[2];
                                                                                                                    if (v562.m256i_i64[2] == 0) {
                                                                                                                        // goto LABEL_552;
                                                                                                                    }
                                                                                                                    super.<init>(v562.m256i_u64[3]);
                                                                                                                    if (v562.m256i_i64[0] == 0) {
                                                                                                                        // goto LABEL_552;
                                                                                                                    }
                                                                                                                    v562.m256i_i64[0] = v562.m256i_i64[0].generateSecret(v562.m256i_u64[1]);
                                                                                                                    v379 = new IvParameterSpec();
                                                                                                                    v562.m256i_i64[1] = v379;
                                                                                                                    if (v379 != 0) {
                                                                                                                        v562.m256i_i64[2] = v379;
                                                                                                                        v562.m256i_i32[6] = 8;
                                                                                                                        v562.m256i_i64[3] = new byte[8];
                                                                                                                        if (v562.m256i_i64[3] != 0) {
                                                                                                                            if (v562.m256i_i64[2] == 0) {
                                                                                                                                // goto LABEL_552;
                                                                                                                            }
                                                                                                                            super.<init>(v562.m256i_u64[3]);
                                                                                                                            if (v560 == 0) {
                                                                                                                                // goto LABEL_552;
                                                                                                                            }
                                                                                                                            v560.init(v561);
                                                                                                                            v560 = 2;
                                                                                                                            v384 = new long[2];
                                                                                                                            if (v384 != 0) {
                                                                                                                                v560 = 0;
                                                                                                                                if (((int)(NativeSupport.raw(844, v607))) != 0) {
                                                                                                                                } else {
                                                                                                                                    __rdtsc();
                                                                                                                                    __rdtsc();
                                                                                                                                    __rdtsc();
                                                                                                                                    __rdtsc();
                                                                                                                                    v387 = NativeSupport.newString(stack);
                                                                                                                                    if (String.class == 0) {
                                                                                                                                        // goto LABEL_4;
                                                                                                                                    }
                                                                                                                                    if (self.intern == 0) {
                                                                                                                                        // goto LABEL_4;
                                                                                                                                    }
                                                                                                                                    v607 = v387.intern();
                                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                                        // goto LABEL_4;
                                                                                                                                    }
                                                                                                                                    v389 = NewGlobalRef(v607);
                                                                                                                                    v386 = sub_46EF4360ED20(env, 844, v389);
                                                                                                                                }
                                                                                                                                v560 = sub_46EF4360F510(env, v386);
                                                                                                                                v561 = 0;
                                                                                                                                v562.m256i_i32[0] = 8;
                                                                                                                                v569 = v603;
                                                                                                                                while (1) {
                                                                                                                                    v603 = 0;
                                                                                                                                    v576 = v569;
                                                                                                                                    v569 = 8;
                                                                                                                                    if (self.substring == 0) {
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    if (v386 == 0) {
                                                                                                                                        // goto LABEL_552;
                                                                                                                                    }
                                                                                                                                    v560 = v386.substring(v561);
                                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    if (((int)(NativeSupport.raw(845, v606))) != 0) {
                                                                                                                                    } else {
                                                                                                                                        __rdtsc();
                                                                                                                                        __rdtsc();
                                                                                                                                        __rdtsc();
                                                                                                                                        v402 = NativeSupport.newString(stack);
                                                                                                                                        if (self.intern == 0) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        v606 = v402.intern();
                                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        v404 = NewGlobalRef(v606);
                                                                                                                                        v401 = sub_46EF4360ED20(env, 845, v404);
                                                                                                                                    }
                                                                                                                                    if (self.getBytes == 0) {
                                                                                                                                        // goto LABEL_4;
                                                                                                                                    }
                                                                                                                                    if (v560 == 0) {
                                                                                                                                        // goto LABEL_552;
                                                                                                                                    }
                                                                                                                                    v560 = v560.getBytes(v401);
                                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                                        // goto LABEL_4;
                                                                                                                                    }
                                                                                                                                    v561 = v603;
                                                                                                                                    v562.m256i_i64[0] = v560;
                                                                                                                                    v562.m256i_i32[2] = 0;
                                                                                                                                    if (v560 == 0) {
                                                                                                                                        // goto LABEL_552;
                                                                                                                                    }
                                                                                                                                    if (v562.m256i_i32[2] >= v560.length) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    if (v562.m256i_i32[2] < 0) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    v408 = GetPrimitiveArrayCritical(v560, 0);
                                                                                                                                    v562.m256i_i32[0] = *(v408 + v562.m256i_i32[2]);
                                                                                                                                    ReleasePrimitiveArrayCritical(v560, v408, 2);
                                                                                                                                    v562.m256i_i64[0] = ((long)v562.m256i_u32[0]) << 56;
                                                                                                                                    v562.m256i_i64[1] = v560;
                                                                                                                                    v562.m256i_i32[4] = 1;
                                                                                                                                    if (v562.m256i_i32[4] >= v560.length) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    if (v562.m256i_i32[4] < 0) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    v410 = GetPrimitiveArrayCritical(v560, 0);
                                                                                                                                    v562.m256i_i32[2] = *(v410 + v562.m256i_i32[4]);
                                                                                                                                    ReleasePrimitiveArrayCritical(v560, v410, 2);
                                                                                                                                    v562.m256i_i64[2] = 2;
                                                                                                                                    v562.m256i_i64[0] = ((long)v562.m256i_u8[8]) << 48;
                                                                                                                                    v562.m256i_i64[1] = v560;
                                                                                                                                    if (v562.m256i_i32[4] >= v560.length) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    if (v562.m256i_i32[4] < 0) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    v412 = GetPrimitiveArrayCritical(v560, 0);
                                                                                                                                    v562.m256i_i32[2] = *(v412 + v562.m256i_i32[4]);
                                                                                                                                    ReleasePrimitiveArrayCritical(v560, v412, 2);
                                                                                                                                    v562.m256i_i64[2] = 3;
                                                                                                                                    v562.m256i_i64[0] = ((long)v562.m256i_u8[8]) << 40;
                                                                                                                                    v562.m256i_i64[1] = v560;
                                                                                                                                    if (v562.m256i_i32[4] >= v560.length) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    if (v562.m256i_i32[4] < 0) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    v414 = GetPrimitiveArrayCritical(v560, 0);
                                                                                                                                    v562.m256i_i32[2] = *(v414 + v562.m256i_i32[4]);
                                                                                                                                    ReleasePrimitiveArrayCritical(v560, v414, 2);
                                                                                                                                    v562.m256i_i64[2] = 4;
                                                                                                                                    v562.m256i_i64[0] = ((long)v562.m256i_u8[8]) << 32;
                                                                                                                                    v562.m256i_i64[1] = v560;
                                                                                                                                    if (v562.m256i_i32[4] >= v560.length) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    if (v562.m256i_i32[4] < 0) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    v416 = GetPrimitiveArrayCritical(v560, 0);
                                                                                                                                    v562.m256i_i32[2] = *(v416 + v562.m256i_i32[4]);
                                                                                                                                    ReleasePrimitiveArrayCritical(v560, v416, 2);
                                                                                                                                    v562.m256i_i64[2] = 5;
                                                                                                                                    v562.m256i_i64[0] = (int)(v562.m256i_i32[2] << 24);
                                                                                                                                    v562.m256i_i64[1] = v560;
                                                                                                                                    if (v562.m256i_i32[4] >= v560.length) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    if (v562.m256i_i32[4] < 0) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    v418 = GetPrimitiveArrayCritical(v560, 0);
                                                                                                                                    v562.m256i_i32[2] = *(v418 + v562.m256i_i32[4]);
                                                                                                                                    ReleasePrimitiveArrayCritical(v560, v418, 2);
                                                                                                                                    v562.m256i_i64[2] = 6;
                                                                                                                                    v562.m256i_i64[0] = v562.m256i_u8[8] << 16;
                                                                                                                                    v562.m256i_i64[1] = v560;
                                                                                                                                    if (v562.m256i_i32[4] >= v560.length) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    if (v562.m256i_i32[4] < 0) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    v420 = GetPrimitiveArrayCritical(v560, 0);
                                                                                                                                    v562.m256i_i32[2] = *(v420 + v562.m256i_i32[4]);
                                                                                                                                    ReleasePrimitiveArrayCritical(v560, v420, 2);
                                                                                                                                    v562.m256i_i64[2] = 7;
                                                                                                                                    v562.m256i_i64[0] = (int)(v562.m256i_i16[4] << 8);
                                                                                                                                    v562.m256i_i64[1] = v560;
                                                                                                                                    if ((v562.m256i_i32[4] >= v560.length) || (v562.m256i_i32[4] < 0)) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    v422 = GetPrimitiveArrayCritical(v560, 0);
                                                                                                                                    v562.m256i_i32[2] = *(v422 + v562.m256i_i32[4]);
                                                                                                                                    ReleasePrimitiveArrayCritical(v560, v422, 2);
                                                                                                                                    v562.m256i_i64[0] = v562.m256i_u8[8];
                                                                                                                                    v562.m256i_i64[1] = 0xFFFFFFFF;
                                                                                                                                    *(v562.m256i_u64[1]) = *v562.m256i_i8;
                                                                                                                                    v562.m256i_i64[0] = v562.m256i_i64[2];
                                                                                                                                    v562.m256i_i32[2] = 8;
                                                                                                                                    v424 = new byte[8];
                                                                                                                                    v562.m256i_i64[1] = v424;
                                                                                                                                    if (v424 == 0) {
                                                                                                                                        // goto LABEL_4;
                                                                                                                                    }
                                                                                                                                    v562.m256i_i64[2] = v424;
                                                                                                                                    v562.m256i_i32[6] = 0;
                                                                                                                                    v563 = (int)(SHIBYTE(v562.m256i_u64[1]));
                                                                                                                                    if (v562.m256i_i32[6] >= v424.length) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    if (v562.m256i_i32[6] < 0) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    NativeSupport.setByteArrayRegion(v424, v562.m256i_u32[6], 1, v563);
                                                                                                                                    v562.m256i_i64[2] = v562.m256i_i64[1];
                                                                                                                                    v562.m256i_i32[6] = 1;
                                                                                                                                    v563 = (int)(SBYTE6(v562.m256i_u64[1]));
                                                                                                                                    v428 = v562.m256i_i64[1].length;
                                                                                                                                    if (v562.m256i_i32[6] >= v428) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    if (v562.m256i_i32[6] < 0) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    NativeSupport.setByteArrayRegion(v562.m256i_i64[1], v562.m256i_u32[6], 1, v563);
                                                                                                                                    v562.m256i_i64[2] = v562.m256i_i64[1];
                                                                                                                                    v562.m256i_i32[6] = 2;
                                                                                                                                    v563 = (int)(SBYTE5(v562.m256i_u64[1]));
                                                                                                                                    v430 = v562.m256i_i64[1].length;
                                                                                                                                    if (v562.m256i_i32[6] >= v430) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    if (v562.m256i_i32[6] < 0) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    NativeSupport.setByteArrayRegion(v562.m256i_i64[1], v562.m256i_u32[6], 1, v563);
                                                                                                                                    v562.m256i_i64[2] = v562.m256i_i64[1];
                                                                                                                                    v562.m256i_i32[6] = 3;
                                                                                                                                    v432 = (int)(v562.m256i_u64[1] >>> 32);
                                                                                                                                    v432 = SBYTE4(v562.m256i_u64[1]);
                                                                                                                                    v433 = v562.m256i_i64[1].length;
                                                                                                                                    if (v562.m256i_i32[6] >= v433) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    if (v562.m256i_i32[6] < 0) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    NativeSupport.setByteArrayRegion(v562.m256i_i64[1], v562.m256i_u32[6], 1, v432);
                                                                                                                                    v562.m256i_i64[2] = v562.m256i_i64[1];
                                                                                                                                    v562.m256i_i32[6] = 4;
                                                                                                                                    v435 = v562.m256i_u64[1] >> 24;
                                                                                                                                    v435 = SBYTE3(v562.m256i_u64[1]);
                                                                                                                                    v436 = v562.m256i_i64[1].length;
                                                                                                                                    if (v562.m256i_i32[6] >= v436) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    if (v562.m256i_i32[6] < 0) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    NativeSupport.setByteArrayRegion(v562.m256i_i64[1], v562.m256i_u32[6], 1, v435);
                                                                                                                                    v562.m256i_i64[2] = v562.m256i_i64[1];
                                                                                                                                    v562.m256i_i32[6] = 5;
                                                                                                                                    v438 = v562.m256i_u64[1] >> 16;
                                                                                                                                    v438 = SBYTE2(v562.m256i_u64[1]);
                                                                                                                                    v439 = v562.m256i_i64[1].length;
                                                                                                                                    if (v562.m256i_i32[6] >= v439) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    if (v562.m256i_i32[6] < 0) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    NativeSupport.setByteArrayRegion(v562.m256i_i64[1], v562.m256i_u32[6], 1, v438);
                                                                                                                                    v562.m256i_i64[2] = v562.m256i_i64[1];
                                                                                                                                    v562.m256i_i32[6] = 6;
                                                                                                                                    v441 = v562.m256i_u64[1] >> 8;
                                                                                                                                    v441 = SBYTE1(v562.m256i_u64[1]);
                                                                                                                                    v442 = v562.m256i_i64[1].length;
                                                                                                                                    if (v562.m256i_i32[6] >= v442) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    if (v562.m256i_i32[6] < 0) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    NativeSupport.setByteArrayRegion(v562.m256i_i64[1], v562.m256i_u32[6], 1, v441);
                                                                                                                                    v562.m256i_i64[2] = v562.m256i_i64[1];
                                                                                                                                    v562.m256i_i32[6] = 7;
                                                                                                                                    v563 = (int)(((int)(v562.m256i_u64[1] >>> 32)) >>> 32);
                                                                                                                                    v563 = (byte)v562.m256i_u64[1];
                                                                                                                                    v444 = v562.m256i_i64[1].length;
                                                                                                                                    if ((v562.m256i_i32[6] >= v444) || (v562.m256i_i32[6] < 0)) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    NativeSupport.setByteArrayRegion(v562.m256i_i64[1], v562.m256i_u32[6], 1, v563);
                                                                                                                                    v562.m256i_i64[1] = v560;
                                                                                                                                    v562.m256i_i64[2] = v562.m256i_i64[1];
                                                                                                                                    if (Cipher.class == 0) {
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    if (self.doFinal == 0) {
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    if (v562.m256i_i64[1] == 0) {
                                                                                                                                        // goto LABEL_552;
                                                                                                                                    }
                                                                                                                                    v562.m256i_i64[1] = v562.m256i_i64[1].doFinal(v562.m256i_u64[2]);
                                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    v562.m256i_i32[4] = 0;
                                                                                                                                    if (v562.m256i_i64[1] == 0) {
                                                                                                                                        // goto LABEL_552;
                                                                                                                                    }
                                                                                                                                    v448 = v562.m256i_i64[1].length;
                                                                                                                                    if (v562.m256i_i32[4] >= v448) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    if (v562.m256i_i32[4] < 0) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    v449 = GetPrimitiveArrayCritical(v562.m256i_i64[1], 0);
                                                                                                                                    v562.m256i_i32[2] = *(v449 + v562.m256i_i32[4]);
                                                                                                                                    ReleasePrimitiveArrayCritical(v562.m256i_i64[1], v449, 2);
                                                                                                                                    v562.m256i_i64[1] = ((long)v562.m256i_u32[2]) << 56;
                                                                                                                                    v562.m256i_i64[2] = v562.m256i_i64[1];
                                                                                                                                    v562.m256i_i32[6] = 1;
                                                                                                                                    v450 = v562.m256i_i64[1].length;
                                                                                                                                    if (v562.m256i_i32[6] >= v450) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    if (v562.m256i_i32[6] < 0) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    v451 = GetPrimitiveArrayCritical(v562.m256i_i64[1], 0);
                                                                                                                                    v562.m256i_i32[4] = *(v451 + v562.m256i_i32[6]);
                                                                                                                                    ReleasePrimitiveArrayCritical(v562.m256i_i64[1], v451, 2);
                                                                                                                                    v562.m256i_i64[3] = 2;
                                                                                                                                    v562.m256i_i64[1] = ((long)v562.m256i_u8[16]) << 48;
                                                                                                                                    v562.m256i_i64[2] = v562.m256i_i64[1];
                                                                                                                                    v452 = v562.m256i_i64[1].length;
                                                                                                                                    if (v562.m256i_i32[6] >= v452) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    if (v562.m256i_i32[6] < 0) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    v453 = GetPrimitiveArrayCritical(v562.m256i_i64[1], 0);
                                                                                                                                    v562.m256i_i32[4] = *(v453 + v562.m256i_i32[6]);
                                                                                                                                    ReleasePrimitiveArrayCritical(v562.m256i_i64[1], v453, 2);
                                                                                                                                    v562.m256i_i64[3] = 3;
                                                                                                                                    v562.m256i_i64[1] = ((long)v562.m256i_u8[16]) << 40;
                                                                                                                                    v562.m256i_i64[2] = v562.m256i_i64[1];
                                                                                                                                    v454 = v562.m256i_i64[1].length;
                                                                                                                                    if (v562.m256i_i32[6] >= v454) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    if (v562.m256i_i32[6] < 0) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    v455 = GetPrimitiveArrayCritical(v562.m256i_i64[1], 0);
                                                                                                                                    v562.m256i_i32[4] = *(v455 + v562.m256i_i32[6]);
                                                                                                                                    ReleasePrimitiveArrayCritical(v562.m256i_i64[1], v455, 2);
                                                                                                                                    v562.m256i_i64[3] = 4;
                                                                                                                                    v562.m256i_i64[1] = ((long)v562.m256i_u8[16]) << 32;
                                                                                                                                    v562.m256i_i64[2] = v562.m256i_i64[1];
                                                                                                                                    v456 = v562.m256i_i64[1].length;
                                                                                                                                    if (v562.m256i_i32[6] >= v456) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    if (v562.m256i_i32[6] < 0) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    v457 = GetPrimitiveArrayCritical(v562.m256i_i64[1], 0);
                                                                                                                                    v562.m256i_i32[4] = *(v457 + v562.m256i_i32[6]);
                                                                                                                                    ReleasePrimitiveArrayCritical(v562.m256i_i64[1], v457, 2);
                                                                                                                                    v562.m256i_i64[3] = 5;
                                                                                                                                    v562.m256i_i64[1] = (int)(v562.m256i_i32[4] << 24);
                                                                                                                                    v562.m256i_i64[2] = v562.m256i_i64[1];
                                                                                                                                    v458 = v562.m256i_i64[1].length;
                                                                                                                                    if (v562.m256i_i32[6] >= v458) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    if (v562.m256i_i32[6] < 0) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    v459 = GetPrimitiveArrayCritical(v562.m256i_i64[1], 0);
                                                                                                                                    v562.m256i_i32[4] = *(v459 + v562.m256i_i32[6]);
                                                                                                                                    ReleasePrimitiveArrayCritical(v562.m256i_i64[1], v459, 2);
                                                                                                                                    v562.m256i_i64[3] = 6;
                                                                                                                                    v562.m256i_i64[1] = v562.m256i_u8[16] << 16;
                                                                                                                                    v562.m256i_i64[2] = v562.m256i_i64[1];
                                                                                                                                    v460 = v562.m256i_i64[1].length;
                                                                                                                                    if (v562.m256i_i32[6] >= v460) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    if (v562.m256i_i32[6] < 0) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    v461 = GetPrimitiveArrayCritical(v562.m256i_i64[1], 0);
                                                                                                                                    v562.m256i_i32[4] = *(v461 + v562.m256i_i32[6]);
                                                                                                                                    ReleasePrimitiveArrayCritical(v562.m256i_i64[1], v461, 2);
                                                                                                                                    v562.m256i_i64[3] = 7;
                                                                                                                                    v562.m256i_i64[1] = (int)(v562.m256i_i16[8] << 8);
                                                                                                                                    v562.m256i_i64[2] = v562.m256i_i64[1];
                                                                                                                                    v462 = v562.m256i_i64[1].length;
                                                                                                                                    if ((v562.m256i_i32[6] >= v462) || (v562.m256i_i32[6] < 0)) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    v463 = GetPrimitiveArrayCritical(v562.m256i_i64[1], 0);
                                                                                                                                    v562.m256i_i32[4] = *(v463 + v562.m256i_i32[6]);
                                                                                                                                    ReleasePrimitiveArrayCritical(v562.m256i_i64[1], v463, 2);
                                                                                                                                    v562.m256i_i64[3] = 255;
                                                                                                                                    v562.m256i_i64[1] = v562.m256i_u8[16];
                                                                                                                                    *(v562.m256i_u64[1]) = *v562.m256i_i8;
                                                                                                                                    v562.m256i_i64[0] = v562.m256i_i64[2];
                                                                                                                                    if (((int)v576) < 0xFF) {
                                                                                                                                        v474 = v576 + 1;
        }
                                                                                                                                    if (v384 == 0) {
                                                                                                                                        // goto LABEL_552;
                                                                                                                                    }
                                                                                                                                    if ((((int)v561) >= v384.length) || (((int)v561) < 0)) {
                                                                                                                                        // goto LABEL_493;
                                                                                                                                    }
                                                                                                                                    SetLongArrayRegion(v384, (int)v561, 1, v562.m256i_i64[0]);
                                                                                                                                    v560 = v569;
                                                                                                                                    v561 = v560;
                                                                                                                                    if (((int)v569) >= v560) {
                                                                                                                                        zi.r = v384;
                                                                                                                                        v498 = new ConcurrentHashMap();
                                                                                                                                        if (v498 != 0) {
                                                                                                                                            if (v498 == 0) {
                                                                                                                                                // goto LABEL_552;
                                                                                                                                            }
                                                                                                                                            super.<init>();
                                                                                                                                            zi.t = v498;
                                                                                                                                            v560 = 11542;
                                                                                                                                            v562.m256i_i64[0] = v14;
                                                                                                                                            v561 = zi.e ^ 0x48FD5873FA5F9DA1;
                                                                                                                                            if (((int)(NativeSupport.raw(849, v604))) == 0) {
                                                                                                                                                if (Object.class == 0) {
                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                }
                                                                                                                                                if (lookup == 0) {
                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                }
                                                                                                                                                v504 = Object.lookup();
                                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                }
                                                                                                                                                // goto LABEL_4;
                                                                                                                                                if (Class.class == 0) {
                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                }
                                                                                                                                                v506 = new Class[3];
                                                                                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                }
                                                                                                                                                v506[0] = MethodHandles.Lookup.class;
                                                                                                                                                if (String.class == 0) {
                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                }
                                                                                                                                                v506[1] = String.class;
                                                                                                                                                if (MethodType.class == 0) {
                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                }
                                                                                                                                                v506[2] = MethodType.class;
                                                                                                                                                if (MethodType.methodType == 0) {
                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                }
                                                                                                                                                v513 = MethodType.methodType();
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
                                                                                                                                                v504.findStatic();
                                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                }
                                                                                                                                                // goto LABEL_4;
                                                                                                                                                if (Class.class == 0) {
                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                }
                                                                                                                                                v518 = new Class[2];
                                                                                                                                                if (Integer.class == 0) {
                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                }
                                                                                                                                                if (Integer.TYPE == 0) {
                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                }
                                                                                                                                                v518[0] = Integer.TYPE;
                                                                                                                                                if (Long.class == 0) {
                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                }
                                                                                                                                                if (Long.TYPE == 0) {
                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                }
                                                                                                                                                v518[1] = Long.TYPE;
                                                                                                                                                if (MethodType.class == 0) {
                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                }
                                                                                                                                                v528 = MethodType.methodType();
                                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                }
                                                                                                                                                if (Object.class == 0) {
                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                }
                                                                                                                                                v530 = new Object[3];
                                                                                                                                                v530[0] = v504;
                                                                                                                                                v530[1] = "d";
                                                                                                                                                v530[2] = v528;
                                                                                                                                                if (InternalUtil.class == 0) {
                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                }
                                                                                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                }
                                                                                                                                                v604 = InternalUtil.invokeMethodHandle();
                                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                }
                                                                                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                }
                                                                                                                                                v604 = InternalUtil.spreadOf();
                                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                }
                                                                                                                                                v536 = NewGlobalRef(v604);
                                                                                                                                                v604 = sub_46EF4360ED20(env, 849, v536);
                                                                                                                                            }
                                                                                                                                            v538 = new Object[2];
                                                                                                                                            v542 = Integer.valueOf();
                                                                                                                                            v538[0] = v542;
                                                                                                                                            v546 = Long.valueOf();
                                                                                                                                            v538[1] = v546;
                                                                                                                                            v550 = InternalUtil.invokeSpread();
                                                                                                                                            v560 = Pattern.compile(v550);
                                                                                                                                            zi.s = v560;
                                                                                                                                        }
                                                                                                                                        // goto LABEL_4;
                                                                                                                                    }
                                                                                                                                    if (0 == 255) {
                                                                                                                                    } else {
                                                                                                                                        v488 = 0 + 1;
                                                                                                                                    }
                                                                                                                                    v577 = v488;
                                                                                                                                    v561 = v569;
                                                                                                                                    v489 = v569 + 8;
                                                                                                                                    v562.m256i_i32[0] = v569 + 8;
                                                                                                                                    v399 = v603 + 1;
                                                                                                                                    v569 = v577;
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
                                                                                                    if (((int)v561) == 255) {
                                                                                                    } else {
                                                                                                        v278 = v561 + 1;
                                                                                                    }
                                                                                                }
                                                                                                v574 = v278;
                                                                                                v569 = v560;
                                                                                                v561 = v561;
                                                                                                v575 = v561 + 8;
                                                                                                v562.m256i_i32[0] = v561 + 8;
                                                                                                if (String.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (self.substring == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (v560 == 0) {
                                                                                                    // goto LABEL_552;
                                                                                                }
                                                                                                v560 = v560.substring(v561);
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (((int)(NativeSupport.raw(835, v610))) != 0) {
                                                                                                } else {
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    v284 = NativeSupport.newString(stack);
                                                                                                    if (self.intern == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v610 = v284.intern();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v286 = NewGlobalRef(v610);
                                                                                                    v283 = sub_46EF4360ED20(env, 835, v286);
                                                                                                }
                                                                                                if (self.getBytes == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (v560 == 0) {
                                                                                                    // goto LABEL_552;
                                                                                                }
                                                                                                v560 = v560.getBytes(v283);
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v561 = v169;
                                                                                                v562.m256i_i64[0] = v560;
                                                                                                v562.m256i_i32[2] = 0;
                                                                                                if (v560 == 0) {
                                                                                                    // goto LABEL_552;
                                                                                                }
                                                                                                if (v562.m256i_i32[2] >= v560.length) {
                                                                                                    // goto LABEL_493;
                                                                                                }
                                                                                                if (v562.m256i_i32[2] < 0) {
                                                                                                    // goto LABEL_493;
                                                                                                }
                                                                                                v289 = GetPrimitiveArrayCritical(v560, 0);
                                                                                                v562.m256i_i32[0] = *(v289 + v562.m256i_i32[2]);
                                                                                                ReleasePrimitiveArrayCritical(v560, v289, 2);
                                                                                                v562.m256i_i64[0] = ((long)v562.m256i_u32[0]) << 56;
                                                                                                v562.m256i_i64[1] = v560;
                                                                                                v562.m256i_i32[4] = 1;
                                                                                                if (v562.m256i_i32[4] >= v560.length) {
                                                                                                    // goto LABEL_493;
                                                                                                }
                                                                                                if (v562.m256i_i32[4] < 0) {
                                                                                                    // goto LABEL_493;
                                                                                                }
                                                                                                v291 = GetPrimitiveArrayCritical(v560, 0);
                                                                                                v562.m256i_i32[2] = *(v291 + v562.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v560, v291, 2);
                                                                                                v562.m256i_i64[2] = 2;
                                                                                                v562.m256i_i64[0] = ((long)v562.m256i_u8[8]) << 48;
                                                                                                v562.m256i_i64[1] = v560;
                                                                                                if (v562.m256i_i32[4] >= v560.length) {
                                                                                                    // goto LABEL_493;
                                                                                                }
                                                                                                if (v562.m256i_i32[4] < 0) {
                                                                                                    // goto LABEL_493;
                                                                                                }
                                                                                                v293 = GetPrimitiveArrayCritical(v560, 0);
                                                                                                v562.m256i_i32[2] = *(v293 + v562.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v560, v293, 2);
                                                                                                v562.m256i_i64[2] = 3;
                                                                                                v562.m256i_i64[0] = ((long)v562.m256i_u8[8]) << 40;
                                                                                                v562.m256i_i64[1] = v560;
                                                                                                if (v562.m256i_i32[4] >= v560.length) {
                                                                                                    // goto LABEL_493;
                                                                                                }
                                                                                                if (v562.m256i_i32[4] < 0) {
                                                                                                    // goto LABEL_493;
                                                                                                }
                                                                                                v295 = GetPrimitiveArrayCritical(v560, 0);
                                                                                                v562.m256i_i32[2] = *(v295 + v562.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v560, v295, 2);
                                                                                                v562.m256i_i64[2] = 4;
                                                                                                v562.m256i_i64[0] = ((long)v562.m256i_u8[8]) << 32;
                                                                                                v562.m256i_i64[1] = v560;
                                                                                                if (v562.m256i_i32[4] >= v560.length) {
                                                                                                    // goto LABEL_493;
                                                                                                }
                                                                                                if (v562.m256i_i32[4] < 0) {
                                                                                                    // goto LABEL_493;
                                                                                                }
                                                                                                v297 = GetPrimitiveArrayCritical(v560, 0);
                                                                                                v562.m256i_i32[2] = *(v297 + v562.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v560, v297, 2);
                                                                                                v562.m256i_i64[2] = 5;
                                                                                                v562.m256i_i64[0] = (int)(v562.m256i_i32[2] << 24);
                                                                                                v562.m256i_i64[1] = v560;
                                                                                                if (v562.m256i_i32[4] >= v560.length) {
                                                                                                    // goto LABEL_493;
                                                                                                }
                                                                                                if (v562.m256i_i32[4] < 0) {
                                                                                                    // goto LABEL_493;
                                                                                                }
                                                                                                v299 = GetPrimitiveArrayCritical(v560, 0);
                                                                                                v562.m256i_i32[2] = *(v299 + v562.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v560, v299, 2);
                                                                                                v562.m256i_i64[2] = 6;
                                                                                                v562.m256i_i64[0] = v562.m256i_u8[8] << 16;
                                                                                                v562.m256i_i64[1] = v560;
                                                                                                if (v562.m256i_i32[4] >= v560.length) {
                                                                                                    // goto LABEL_493;
                                                                                                }
                                                                                                if (v562.m256i_i32[4] < 0) {
                                                                                                    // goto LABEL_493;
                                                                                                }
                                                                                                v301 = GetPrimitiveArrayCritical(v560, 0);
                                                                                                v562.m256i_i32[2] = *(v301 + v562.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v560, v301, 2);
                                                                                                v562.m256i_i64[2] = 7;
                                                                                                v562.m256i_i64[0] = (int)(v562.m256i_i16[4] << 8);
                                                                                                v562.m256i_i64[1] = v560;
                                                                                                if ((v562.m256i_i32[4] >= v560.length) || (v562.m256i_i32[4] < 0)) {
                                                                                                    // goto LABEL_493;
                                                                                                }
                                                                                                v303 = GetPrimitiveArrayCritical(v560, 0);
                                                                                                v562.m256i_i32[2] = *(v303 + v562.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v560, v303, 2);
                                                                                                *v562.m256i_i8 = v562.m256i_u8[8] | ((int)v562.m256i_u64[0]);
                                                                                                *(v562.m256i_u64[1]) = *v562.m256i_i8;
                                                                                                v562.m256i_i64[0] = v562.m256i_i64[2];
                                                                                                v562.m256i_i32[2] = 8;
                                                                                                v562.m256i_i64[1] = new byte[8];
                                                                                                v577 = v169 + 1;
                                                                                                v602 = v574;
                                                                                                if (v562.m256i_i64[1] == 0) {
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
                                                            // goto LABEL_493;
                                                        }
                                                    }
                                                    // goto LABEL_552;
                                                }
                                            }
                                        }
                                        v561 = v569 + v80;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.charAt == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v384 == 0) {
                                            // goto LABEL_552;
                                        }
                                        v560 = v384.charAt(v561);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)v560) == 255) {
                                        } else {
                                            v106 = v560 + 1;
                                        }
                                        v78 = v566 + 1;
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_552:
            // label LABEL_553:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
