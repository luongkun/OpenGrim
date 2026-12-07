package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/SG
public class SG implements K8 {

    private String V; // Ljava/lang/String;
    private String W; // Ljava/lang/String;
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] e; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static Object[] h; // [Ljava/lang/Object;
    private static String[] i; // [Ljava/lang/String;

    public SG(String arg0, String arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef4006b800  ((La/C0E;)V)
    // lift confidence: medium
    public void f(C0E arg0) {
            long v10;
            long v12;
            long v16;
            long v20;
            long v24;
            long v30;
            long v34;
            long v38;
            long v42;
            long v49;
            long v52;
            long v57;
            long v61;
            long v71;
            long v73;
            long v79;
            long v82;
            long v84;
            long v91;
            long v96;
            long v106;
            long v108;
            long v114;
            long v119;
            long v121;
            long v123;
            long v124;
            long v125;

        v10 = SG.a ^ 0x20EAF336F736;
        v124 = 28073;
        v125 = SG.a ^ 0x24976653FDC2B0A9;
        if (((int)(NativeSupport.raw(64052, v119))) == 0) {
            v121 = Object.lookup();
            return;
            v49 = new Class[3];
            v52 = env;
            NativeSupport.raw(a1, v49, 0, MethodHandles.Lookup.class);
            v49[1] = String.class;
            v49[2] = MethodType.class;
            v57 = MethodType.methodType();
            v121 = v121.findStatic();
            return;
            v61 = new Class[2];
            v61[0] = Integer.TYPE;
            v61[1] = Long.TYPE;
            v71 = MethodType.methodType();
            v73 = new Object[3];
            v73[0] = v121;
            v73[1] = aBxes;
            v73[2] = v71;
            v119 = InternalUtil.invokeMethodHandle();
            v119 = InternalUtil.spreadOf();
            v79 = NewGlobalRef(v119);
            v119 = sub_46EF4360ED20(a1, 64052, v79);
        }
        v12 = new Object[2];
        v16 = Integer.valueOf();
        v12[0] = v16;
        v20 = Long.valueOf();
        v12[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v123 = kd.q(arg0);
        self.V = v123;
        v124 = 16374;
        v125 = SG.a ^ 0x382AB534FB30E2F4;
        if (((int)(NativeSupport.raw(64053, v119))) == 0) {
            v82 = Object.lookup();
            return;
            v84 = new Class[3];
            v84[0] = MethodHandles.Lookup.class;
            v84[1] = String.class;
            v84[2] = MethodType.class;
            v91 = MethodType.methodType();
            return;
            v82.findStatic();
            return;
            v96 = new Class[2];
            v96[0] = Integer.TYPE;
            v96[1] = Long.TYPE;
            v106 = MethodType.methodType();
            v108 = new Object[3];
            v108[0] = v82;
            v108[1] = aBxes;
            v108[2] = v106;
            v119 = InternalUtil.invokeMethodHandle();
            v119 = InternalUtil.spreadOf();
            v114 = NewGlobalRef(v119);
            v119 = sub_46EF4360ED20(a1, 64053, v114);
        }
        v30 = new Object[2];
        v34 = Integer.valueOf();
        v30[0] = v34;
        v38 = Long.valueOf();
        v30[1] = v38;
        v42 = InternalUtil.invokeSpread();
        v123 = kd.q(arg0);
        self.W = v123;
    }

    // native EA: 0x46ef4006ce00  (()La/C0E;)
    // lift confidence: low
    public C0E Z() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v23;
            long v29;
            long v30;
            long v34;
            long v38;
            long v42;
            long v48;
            long v49;
            long v53;
            long v57;
            long v61;
            long v65;
            long v67;
            long v74;
            long v79;
            long v85;
            long v88;
            long v90;
            long v96;
            long v98;
            long v99;
            long v102;
            long v105;
            long v111;
            long v112;
            long v116;
            long v118;
            long v119;
            long v122;
            long v124;
            long v126;
            long v133;
            long v138;
            long v147;
            long v149;
            long v155;
            long v159;
            long v161;
            long v168;
            long v170;
            long v176;
            long v177;
            long v182;
            long v184;
            long v187;
            long v188;
            long v190;
            long v191;
            long v193;
            long v195;
            long v201;
            long v203;
            long v207;
            long v211;
            long v216;
            long v218;
            long v220;
            long v226;
            long v228;
            long v234;
            long v239;
            long v243;
            long v244;
            long v248;
            long v250;
            long v252;
            long v258;
            long v261;
            long v266;
            long v267;
            long v271;
            long v272;
            long v276;
            long v278;
            long v285;
            long v290;
            long v299;
            long v301;
            long v311;
            long v317;
            long v323;
            long v325;
            long v326;
            long v329;
            long v331;
            long v332;
            long v335;
            long v336;

        v8 = SG.a ^ 0x277CBCE9CBEE;
        if (((int)(NativeSupport.raw(64054, v329))) == 0) {
            v65 = Object.lookup();
            return null;
            v67 = new Class[3];
            v67[0] = MethodHandles.Lookup.class;
            v67[1] = String.class;
            v67[2] = MethodType.class;
            v74 = MethodType.methodType();
            v335 = v65.findStatic();
            return null;
            v79 = new Class[2];
            v85 = GetStaticObjectField(Long.class);
            v79[0] = v85;
            v79[1] = Long.TYPE;
            v88 = MethodType.methodType();
            v90 = new Object[3];
            v90[0] = v65;
            v90[1] = "\u00c5";
            v90[2] = v88;
            v329 = InternalUtil.invokeMethodHandle();
            v329 = InternalUtil.spreadOf();
            v96 = NewGlobalRef(v329);
            v329 = sub_46EF4360ED20(a1, 64054, v96);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v23 = new C0E();
        if (v23 == 0) {
            return null;
        }
        if (v23 == 0) {
            // goto LABEL_260;
        }
        super.<init>();
        if (v20 == 0) {
            // label LABEL_50:
            if (self == 0) {
                v118 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_320;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_126;
                }
            }
            if (SG.class == 0) {
                // goto LABEL_126;
            }
            if (self.W == 0) {
                // goto LABEL_126;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            if (self.W == 0) {
                return null;
            }
            v331 = 16374;
            v332 = SG.a ^ 0x382AB534FB30E2F4;
            if (((int)(NativeSupport.raw(64058, v329))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_126;
                }
                if (lookup == 0) {
                    // goto LABEL_126;
                }
                v193 = Object.lookup();
                // goto LABEL_126;
                v48 = env;
                if (Class.class == 0) {
                    // goto LABEL_217;
                }
                v195 = NativeSupport.raw(a1, 3, Class.class, 0);
                v48 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_217;
                }
                NativeSupport.raw(a1, v195, 0, MethodHandles.Lookup.class);
                v48 = env;
                if (String.class == 0) {
                    // goto LABEL_217;
                }
                NativeSupport.raw(a1, v195, 1, String.class);
                v48 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_217;
                }
                NativeSupport.raw(a1, v195, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_126;
                }
                v201 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_126;
                }
                // goto LABEL_126;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_126;
                }
                v203 = env;
                if (self.findStatic == 0) {
                    v119 = NativeSupport.raw(a1);
                    // goto LABEL_127;
                }
                v325 = NativeSupport.raw(a1, "a");
                v336 = v193.findStatic();
                // goto LABEL_126;
                v48 = env;
                if (Class.class == 0) {
                    // goto LABEL_217;
                }
                v207 = NativeSupport.raw(a1, 2, Class.class, 0, v325, v201, MethodHandles.Lookup.class);
                if (Integer.class == 0) {
                    // goto LABEL_126;
                }
                v118 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_320;
                }
                v211 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v207[0] = v211;
                if (Long.class == 0) {
                    // goto LABEL_126;
                }
                v118 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_320;
                }
                v216 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v207[1] = v216;
                if (MethodType.class == 0) {
                    // goto LABEL_126;
                }
                v218 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_126;
                }
                v48 = env;
                if (Object.class == 0) {
                    // label LABEL_217:
                    v119 = NativeSupport.raw(a1);
                    // goto LABEL_127;
                }
                v220 = NativeSupport.raw(a1, 3, Object.class, 0, v207);
                v220[0] = v193;
                v220[1] = aBxes;
                v220[2] = v218;
                if (InternalUtil.class == 0) {
                    // goto LABEL_126;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_126;
                }
                v329 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_126;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_126;
                }
                v329 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_126;
                }
                v226 = NewGlobalRef(v329);
                v329 = sub_46EF4360ED20(a1, 64058, v226);
            }
            v48 = env;
            v49 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_126;
            }
            if (Integer.class == 0) {
                // goto LABEL_126;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_126;
            }
            v53 = Integer.valueOf();
            v49[0] = v53;
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            if (Long.class == 0) {
                // goto LABEL_126;
            }
            if (Long.class == 0) {
                // goto LABEL_126;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_126;
            }
            v57 = Long.valueOf();
            v49[1] = v57;
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_126;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_126;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_126;
            }
            v61 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            // label LABEL_71:
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            if (C0E.class == 0) {
                // goto LABEL_126;
            }
            if (self.R == 0) {
                // goto LABEL_126;
            }
            if (v23 != 0) {
                v23.R(v61);
                return null;
                // goto LABEL_126;
            }
            v118 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_126;
            // goto LABEL_320;
            v118 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_71;
            // label LABEL_126:
            v119 = NativeSupport.exceptionOccurred();
            // goto LABEL_127;
            // label LABEL_320:
            v119 = NativeSupport.raw(a1);
            // label LABEL_127:
            v122 = env;
            if ((NativeSupport.raw(a1, v119, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(64059, v329))) == 0) {
                    v124 = Object.lookup();
                    return null;
                    v126 = new Class[3];
                    v126[0] = MethodHandles.Lookup.class;
                    v126[1] = String.class;
                    v126[2] = MethodType.class;
                    v133 = MethodType.methodType();
                    return null;
                    v124.findStatic();
                    return null;
                    v138 = new Class[3];
                    v138[0] = Object.class;
                    v138[1] = Long.TYPE;
                    v138[2] = Long.TYPE;
                    v147 = MethodType.methodType();
                    v149 = new Object[3];
                    v149[0] = v124;
                    v149[1] = "\u00c5";
                    v149[2] = v147;
                    v329 = InternalUtil.invokeMethodHandle();
                    v329 = InternalUtil.spreadOf();
                    v155 = NewGlobalRef(v329);
                    // label LABEL_293:
                    v329 = sub_46EF4360ED20(a1, 64059, v155);
                    // goto LABEL_249;
                }
                // goto LABEL_249;
            }
            // label LABEL_263:
            v272 = env;
            // goto LABEL_264;
            // label LABEL_262:
            NativeSupport.raw(a1);
            // goto LABEL_263;
            // goto LABEL_217;
        }
        // goto LABEL_22;
        v98 = env;
        if (NullPointerException.class == 0) {
            v99 = NativeSupport.raw(a1);
            // label LABEL_106:
            v102 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v99, Pl.class)) == 0) {
                    if ((v99 instanceof Pl) == 0) {
                        // goto LABEL_263;
                    }
                    // label LABEL_247:
                    // goto LABEL_248;
                }
                if (((int)(NativeSupport.raw(64055, v329))) != 0) {
                    // goto LABEL_109;
                }
                if (Object.class == 0) {
                    // goto LABEL_186;
                }
                if (lookup == 0) {
                    // goto LABEL_186;
                }
                v159 = Object.lookup();
                // goto LABEL_186;
                v29 = env;
                if (Class.class == 0) {
                    // goto LABEL_244;
                }
                v161 = NativeSupport.raw(a1, 3, Class.class, 0);
                v29 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_244;
                }
                NativeSupport.raw(a1, v161, 0, MethodHandles.Lookup.class);
                v29 = env;
                if (String.class == 0) {
                    // goto LABEL_244;
                }
                NativeSupport.raw(a1, v161, 1, String.class);
                v29 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_244;
                }
                NativeSupport.raw(a1, v161, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_186;
                }
                v168 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_186;
                }
                // goto LABEL_186;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_186;
                }
                v170 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_294;
                }
                v323 = NativeSupport.raw(a1, "d");
                v159.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_186;
                }
                v176 = env;
                v177 = NativeSupport.raw(a1, 3, Class.class, 0, v323, v168, MethodHandles.Lookup.class, v329);
                v176 = env;
                NativeSupport.raw(a1, v177, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_181;
                }
                v182 = env;
                if (Long.TYPE == 0) {
                    v188 = NativeSupport.raw(a1);
                    // goto LABEL_315;
                }
                v184 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v177[1] = v184;
                v177[2] = Long.TYPE;
                // label LABEL_181:
                // label LABEL_315:
                if ((v188 instanceof Pl) == 0) {
                    v272 = env;
                    // goto LABEL_264;
                }
                // label LABEL_248:
                if (((int)(NativeSupport.raw(64057, v329))) == 0) {
                    v276 = Object.lookup();
                    return null;
                    v278 = new Class[3];
                    v278[0] = MethodHandles.Lookup.class;
                    v278[1] = String.class;
                    v278[2] = MethodType.class;
                    v285 = MethodType.methodType();
                    return null;
                    v276.findStatic();
                    return null;
                    v290 = new Class[3];
                    v290[0] = Object.class;
                    v290[1] = Long.TYPE;
                    v290[2] = Long.TYPE;
                    v299 = MethodType.methodType();
                    v301 = new Object[3];
                    v301[0] = v276;
                    v301[1] = "\u00c5";
                    v301[2] = v299;
                    v329 = InternalUtil.invokeMethodHandle();
                    v329 = InternalUtil.spreadOf();
                    v155 = NewGlobalRef(v329);
                    // goto LABEL_293;
                }
                // label LABEL_249:
                v261 = new Object[3];
                v261[0] = v188;
                v266 = Long.valueOf();
                v261[1] = v266;
                v267 = Long.valueOf();
                v261[2] = v267;
                v271 = InternalUtil.invokeSpread();
                if (v271 != 0) {
                    v272 = env;
                    // label LABEL_264:
                    NativeSupport.raw(a1);
                    return null;
                }
                // label LABEL_260:
                return null;
                v176 = env;
                v311 = NativeSupport.raw(a1, 3, Object.class, 0, v177);
                v311[0] = v159;
                v311[1] = "\u00c5";
                v311[2] = v187;
                v329 = InternalUtil.invokeMethodHandle();
                v329 = InternalUtil.spreadOf();
                v317 = NewGlobalRef(v329);
                v329 = sub_46EF4360ED20(a1, 64055, v317);
                // label LABEL_109:
                v29 = env;
                if (Object.class == 0) {
                    // goto LABEL_244;
                }
                v105 = NativeSupport.raw(a1, 3, Object.class, 0);
                v105[0] = v271;
                if (Long.class == 0) {
                    // goto LABEL_186;
                }
                if (Long.class == 0) {
                    // goto LABEL_186;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_186;
                }
                v111 = Long.valueOf();
                v105[1] = v111;
                if (NativeSupport.hasException()) {
                    // goto LABEL_186;
                }
                v112 = Long.valueOf();
                v105[2] = v112;
                if (NativeSupport.hasException()) {
                    // goto LABEL_186;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_186;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_186;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_186;
                }
                v116 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_186;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_186;
                }
                if (v116 == 0) {
                    // label LABEL_295:
                    v243 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_186;
                    // label LABEL_303:
                    v191 = NativeSupport.raw(a1);
                    // goto LABEL_245;
                }
                Throw();
                // goto LABEL_186;
                // goto LABEL_181;
                v188 = NativeSupport.raw(a1);
                // goto LABEL_315;
                NativeSupport.exceptionOccurred();
            } else {
                NativeSupport.raw(a1);
            }
            // goto LABEL_263;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_22:
        if (v116.V == 0) {
            // label LABEL_49:
            // goto LABEL_50;
        }
        v331 = 28073;
        v332 = SG.a ^ 0x24976653FDC2B0A9;
        if (((int)(NativeSupport.raw(64056, v329))) != 0) {
            // goto LABEL_27;
        }
        if (Object.class == 0) {
            // goto LABEL_186;
        }
        if (lookup == 0) {
            // goto LABEL_186;
        }
        v190 = Object.lookup();
        // goto LABEL_186;
        v29 = env;
        if (Class.class == 0) {
            // goto LABEL_244;
        }
        v228 = NativeSupport.raw(a1, 3, Class.class, 0);
        v29 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_244;
        }
        NativeSupport.raw(a1, v228, 0, MethodHandles.Lookup.class);
        v29 = env;
        if (String.class == 0) {
            // goto LABEL_244;
        }
        NativeSupport.raw(a1, v228, 1, String.class);
        v29 = env;
        if (MethodType.class == 0) {
            // goto LABEL_244;
        }
        NativeSupport.raw(a1, v228, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_186;
        }
        v234 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        // goto LABEL_186;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_186;
        }
        v170 = env;
        v326 = NativeSupport.raw(a1, "a");
        v336 = v190.findStatic();
        // goto LABEL_186;
        v29 = env;
        if (Class.class == 0) {
            // goto LABEL_244;
        }
        v239 = NativeSupport.raw(a1, 2, Class.class, 0, v326, v234, MethodHandles.Lookup.class, v329);
        v243 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_303;
        }
        v244 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v239[0] = v244;
        v243 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_303;
        }
        v248 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v239[1] = v248;
        if (MethodType.class == 0) {
            // goto LABEL_186;
        }
        v250 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        v29 = env;
        if (Object.class == 0) {
            // goto LABEL_244;
        }
        v252 = NativeSupport.raw(a1, 3, Object.class, 0, v239);
        v252[0] = v190;
        v252[1] = aBxes;
        v252[2] = v250;
        if (InternalUtil.class == 0) {
            // goto LABEL_186;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_186;
        }
        v329 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_186;
        }
        v329 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        v258 = NewGlobalRef(v329);
        v329 = sub_46EF4360ED20(a1, 64056, v258);
        // label LABEL_27:
        v29 = env;
        v30 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_186;
        }
        if (Integer.class == 0) {
            // goto LABEL_186;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_186;
        }
        v34 = Integer.valueOf();
        v30[0] = v34;
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (Long.class == 0) {
            // goto LABEL_186;
        }
        if (Long.class == 0) {
            // goto LABEL_186;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_186;
        }
        v38 = Long.valueOf();
        v30[1] = v38;
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_186;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_186;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_186;
        }
        v42 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (self == 0) {
            v243 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_303;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_186;
            }
        }
        if (SG.class == 0) {
            // goto LABEL_186;
        }
        if (self.V == 0) {
            // goto LABEL_186;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (C0E.class == 0) {
            // goto LABEL_186;
        }
        if (self.R == 0) {
            // goto LABEL_186;
        }
        if (v23 != 0) {
            v23.R(v42);
            // goto LABEL_49;
            // goto LABEL_186;
        }
        // goto LABEL_295;
        // label LABEL_244:
        v191 = NativeSupport.raw(a1);
        // goto LABEL_245;
        // label LABEL_186:
        v191 = NativeSupport.exceptionOccurred();
        // label LABEL_245:
        v122 = env;
        if (Pl.class == 0) {
            // goto LABEL_262;
        }
        if ((NativeSupport.raw(a1, v191, Pl.class)) == 0) {
            // goto LABEL_263;
        }
        // goto LABEL_247;
        // label LABEL_294:
        v191 = NativeSupport.raw(a1);
        // goto LABEL_245;
        v99 = NativeSupport.exceptionOccurred();
        // goto LABEL_106;
    }

    // native EA: 0x46ef40070a40  (()Ljava/lang/String;)
    // lift confidence: high
    public String j() {
            return self.V;
    }

    // native EA: 0x46ef40070b40  (()Ljava/lang/String;)
    // lift confidence: high
    public String t() {
            return self.W;
    }

    // native EA: 0x46ef40070c40  ((Ljava/lang/String;)La/SG;)
    // lift confidence: high
    public SG F(String arg0) {
            return self.V = arg0;
    }

    // native EA: 0x46ef40070d40  ((Ljava/lang/String;)La/SG;)
    // lift confidence: high
    public SG H(String arg0) {
            return self.W = arg0;
    }

    // native EA: 0x46ef40070e40  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean equals(Object arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v25;
            long v27;
            long v34;
            long v39;
            long v45;
            long v48;
            long v50;
            long v56;
            long v69;
            long v71;
            long v74;
            long v75;
            long v81;
            long v82;
            long v86;
            byte v87;
            long v89;
            long v91;
            long v93;
            long v94;
            long v99;
            long v100;
            long v106;
            long v107;
            long v111;
            long v113;
            long v114;
            long v116;
            long v119;
            long v123;
            long v125;
            long v130;
            long v131;
            long v136;
            long v138;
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
            long v183;
            long v187;
            long v188;
            long v191;
            long v196;
            long v197;
            long v201;
            long v202;
            long v205;
            long v207;
            long v214;
            long v219;
            long v228;
            long v230;
            long v241;
            long v242;
            long v247;
            long v248;
            long v254;
            long v255;
            long v259;
            long v261;
            long v262;
            long v264;
            long v269;
            long v270;
            long v275;
            long v277;
            long v281;
            long v282;
            long v285;
            long v288;
            long v292;
            long v294;
            long v299;
            long v300;
            long v305;
            long v307;
            long v310;
            long v311;
            long v314;
            long v319;
            long v320;
            long v324;
            long v326;
            long v328;
            long v335;
            long v340;
            long v349;
            long v351;
            long v357;
            long v361;
            long v363;
            long v365;
            long v366;
            long v370;
            long v371;
            long v377;
            long v378;
            long v382;
            long v384;
            long v385;
            long v387;
            long v394;
            long v396;
            long v401;
            long v402;
            long v407;
            long v409;
            long v413;
            long v414;
            long v418;
            long v420;
            long v427;
            long v432;
            long v441;
            long v443;
            long v450;
            long v456;
            long v460;
            long v466;
            long v470;
            long v472;
            long v474;
            long v480;
            long v484;
            long v490;
            long v495;
            long v499;
            long v501;
            long v504;
            long v508;
            long v510;
            long v513;

        v9 = SG.a ^ 0x4865FC69C4BF;
        if (((int)(NativeSupport.raw(64060, v508))) == 0) {
            v25 = Object.lookup();
            return false;
            v27 = new Class[3];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = MethodType.class;
            v34 = MethodType.methodType();
            v513 = v25.findStatic();
            return false;
            v39 = new Class[2];
            v45 = GetStaticObjectField(Long.class);
            v39[0] = v45;
            v39[1] = Long.TYPE;
            v48 = MethodType.methodType();
            v50 = new Object[3];
            v50[0] = v25;
            v50[1] = "\u00c5";
            v50[2] = v48;
            v508 = InternalUtil.invokeMethodHandle();
            v508 = InternalUtil.spreadOf();
            v56 = NewGlobalRef(v508);
            v508 = sub_46EF4360ED20(a1, 64060, v56);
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
        if ((arg0 instanceof SG) == 0) {
            // goto LABEL_72;
        }
        if (v21 == 0) {
            // goto LABEL_57;
        }
        if (arg0 != 0) {
            v510 = arg0.a(self);
            if (((int)v510) == 0) {
                return false;
            }
            // label LABEL_57:
            v510 = self.j();
            v510 = arg0.j();
            if (v21 == 0) {
                // goto LABEL_231;
            }
            if (v510 == 0) {
                if (v510 != 0) {
                    return false;
                }
                // label LABEL_239:
                if (self == 0) {
                    // goto LABEL_323;
                }
                v510 = self.t();
                // label LABEL_231:
                if (arg0 == 0) {
                    // goto LABEL_323;
                }
                v510 = arg0.t();
                if ((v21 != 0) && (v510 == 0)) {
                    return false;
                }
                if (v510 != 0) {
                    v510 = v510.equals(v510);
                    return false;
                } else {
                    v365 = env;
                    if (NullPointerException.class == 0) {
                        v366 = NativeSupport.raw(a1);
                        // label LABEL_363:
                        v91 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_439;
                        }
                        if ((NativeSupport.raw(a1, v366, Pl.class)) == 0) {
                            // goto LABEL_440;
                        }
                        if (((int)(NativeSupport.raw(64078, v508))) != 0) {
                            // label LABEL_366:
                            v370 = env;
                            v371 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v371[0] = v366;
                            if (Long.class == 0) {
                                // goto LABEL_382;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_382;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_382;
                            }
                            v377 = Long.valueOf();
                            v371[1] = v377;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_382;
                            }
                            v378 = Long.valueOf();
                            v371[2] = v378;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_382;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_382;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_382;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_382;
                            }
                            v382 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_382;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_382;
                            }
                            if (v382 != 0) {
                                Throw();
                                // label LABEL_382:
                                v385 = NativeSupport.exceptionOccurred();
                                // goto LABEL_407;
                            }
                            v472 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_382;
                            v385 = NativeSupport.raw(a1);
                            // label LABEL_407:
                            v91 = env;
                            if ((NativeSupport.raw(a1, v385, Pl.class)) != 0) {
                                // label LABEL_410:
                                if (((int)(NativeSupport.raw(64080, v508))) != 0) {
                                    // goto LABEL_313;
                                }
                                v418 = Object.lookup();
                                return false;
                                v420 = new Class[3];
                                v420[0] = MethodHandles.Lookup.class;
                                v420[1] = String.class;
                                v420[2] = MethodType.class;
                                v427 = MethodType.methodType();
                                return false;
                                v418.findStatic();
                                return false;
                                v432 = new Class[3];
                                v432[0] = Object.class;
                                v432[1] = Long.TYPE;
                                v432[2] = Long.TYPE;
                                v441 = MethodType.methodType();
                                v443 = new Object[3];
                                v443[0] = v418;
                                v443[1] = "\u00c5";
                                v443[2] = v441;
                                v508 = InternalUtil.invokeMethodHandle();
                                v508 = InternalUtil.spreadOf();
                                v357 = NewGlobalRef(v508);
                                // goto LABEL_353;
                            }
                            // label LABEL_440:
                            v202 = env;
                            // goto LABEL_441;
                            // label LABEL_439:
                            NativeSupport.raw(a1);
                            // goto LABEL_440;
                            // label LABEL_406:
                            v385 = NativeSupport.raw(a1);
                            // goto LABEL_407;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_382;
                        }
                        if (lookup == 0) {
                            // goto LABEL_382;
                        }
                        v384 = Object.lookup();
                        // goto LABEL_382;
                        v370 = env;
                        if (Class.class == 0) {
                            // goto LABEL_406;
                        }
                        v387 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v370 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_406;
                        }
                        NativeSupport.raw(a1, v387, 0, MethodHandles.Lookup.class);
                        v370 = env;
                        if (String.class == 0) {
                            // goto LABEL_406;
                        }
                        NativeSupport.raw(a1, v387, 1, String.class);
                        v370 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_406;
                        }
                        NativeSupport.raw(a1, v387, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_382;
                        }
                        v394 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_382;
                        }
                        // goto LABEL_382;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_382;
                        }
                        v396 = env;
                        if (self.findStatic == 0) {
                            v385 = NativeSupport.raw(a1);
                            // goto LABEL_407;
                        }
                        v504 = NativeSupport.raw(a1, "d");
                        v384.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_382;
                        }
                        v401 = env;
                        v402 = NativeSupport.raw(a1, 3, Class.class, 0, v504, v394);
                        v401 = env;
                        NativeSupport.raw(a1, v402, 0, Object.class);
                        if (Long.class == 0) {
                            // label LABEL_404:
                            v414 = NativeSupport.exceptionOccurred();
                            // goto LABEL_492;
                        }
                        v407 = env;
                        if (Long.TYPE == 0) {
                            v414 = NativeSupport.raw(a1);
                            // goto LABEL_492;
                        }
                        v409 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v402[1] = v409;
                        v402[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_404;
                        }
                        v413 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_404;
                        }
                        v401 = env;
                        v484 = NativeSupport.raw(a1, 3, Object.class, 0, v402);
                        v484[0] = v384;
                        v484[1] = "\u00c5";
                        v484[2] = v413;
                        v508 = InternalUtil.invokeMethodHandle();
                        v508 = InternalUtil.spreadOf();
                        v490 = NewGlobalRef(v508);
                        v508 = sub_46EF4360ED20(a1, 64078, v490);
                        // goto LABEL_366;
                        // goto LABEL_404;
                        v414 = NativeSupport.raw(a1);
                        // label LABEL_492:
                        if ((v414 instanceof Pl) != 0) {
                            // goto LABEL_410;
                        }
                        // label LABEL_494:
                        v202 = env;
                        // goto LABEL_441;
                        // goto LABEL_405;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                v366 = NativeSupport.exceptionOccurred();
                // goto LABEL_363;
            }
            if (v510 != 0) {
                v510 = v510.equals(v510);
                if (((int)v510) == 0) {
                    return false;
                }
                // goto LABEL_239;
            } else {
                v241 = env;
                if (NullPointerException.class == 0) {
                    v242 = NativeSupport.raw(a1);
                    // label LABEL_247:
                    v71 = env;
                    if ((NativeSupport.raw(a1, v242, Pl.class)) == 0) {
                        if ((v242 instanceof Pl) == 0) {
                            // goto LABEL_440;
                        }
                        // label LABEL_311:
                        // goto LABEL_312;
                    }
                    if (((int)(NativeSupport.raw(64070, v508))) != 0) {
                        // label LABEL_250:
                        v247 = env;
                        v248 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v248[0] = v242;
                        v254 = Long.valueOf();
                        v248[1] = v254;
                        v255 = Long.valueOf();
                        v248[2] = v255;
                        v259 = InternalUtil.invokeSpread();
                        if (v259 != 0) {
                            Throw();
                        } else {
                            v470 = env;
                            if (NullPointerException.class == 0) {
                                v262 = NativeSupport.raw(a1);
                                // goto LABEL_309;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_270;
                        // goto LABEL_308;
                    }
                    // label LABEL_270:
                    v262 = NativeSupport.exceptionOccurred();
                    // label LABEL_309:
                    v91 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_439;
                    }
                    if ((NativeSupport.raw(a1, v262, Pl.class)) == 0) {
                        // goto LABEL_440;
                    }
                    // goto LABEL_311;
                    v247 = env;
                    if (Class.class == 0) {
                        // goto LABEL_308;
                    }
                    v285 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v247 = env;
                    // label LABEL_308:
                    v262 = NativeSupport.raw(a1);
                    // goto LABEL_309;
                    NativeSupport.raw(a1, v285, 2, v288);
                    if (methodType == 0) {
                        // goto LABEL_270;
                    }
                    v292 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_270;
                    }
                    // goto LABEL_270;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_270;
                    }
                    v294 = env;
                    if (self.findStatic == 0) {
                        v262 = NativeSupport.raw(a1);
                        // goto LABEL_309;
                    }
                    v501 = NativeSupport.raw(a1, "d");
                    v261.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_270;
                    }
                    v299 = env;
                    v300 = NativeSupport.raw(a1, 3, Class.class, 0, v501, v292);
                    v299 = env;
                    NativeSupport.raw(a1, v300, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_307;
                    }
                    v305 = env;
                    if (Long.TYPE == 0) {
                        v311 = NativeSupport.raw(a1);
                        // goto LABEL_480;
                    }
                    v307 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v300[1] = v307;
                    v300[2] = Long.TYPE;
                    // label LABEL_307:
                    // label LABEL_480:
                    if ((v311 instanceof Pl) == 0) {
                        // goto LABEL_494;
                    }
                    // label LABEL_312:
                    if (((int)(NativeSupport.raw(64071, v508))) != 0) {
                        // label LABEL_313:
                        v314 = new Object[3];
                        v314[0] = v311;
                        v319 = Long.valueOf();
                        v314[1] = v319;
                        v320 = Long.valueOf();
                        v314[2] = v320;
                        v324 = InternalUtil.invokeSpread();
                        if (v324 == 0) {
                            // label LABEL_323:
                            // label LABEL_73:
                            return false;
                        }
                        // goto LABEL_199;
                    }
                    v326 = Object.lookup();
                    return false;
                    v328 = new Class[3];
                    v328[0] = MethodHandles.Lookup.class;
                    v328[1] = String.class;
                    v328[2] = MethodType.class;
                    v335 = MethodType.methodType();
                    return false;
                    v326.findStatic();
                    return false;
                    v340 = new Class[3];
                    v340[0] = Object.class;
                    v340[1] = Long.TYPE;
                    v340[2] = Long.TYPE;
                    v349 = MethodType.methodType();
                    v351 = new Object[3];
                    v351[0] = v326;
                    v351[1] = "\u00c5";
                    v351[2] = v349;
                    v508 = InternalUtil.invokeMethodHandle();
                    v508 = InternalUtil.spreadOf();
                    v357 = NewGlobalRef(v508);
                    // label LABEL_353:
                    v508 = sub_46EF4360ED20(a1, 64071, v357);
                    // goto LABEL_313;
                    v299 = env;
                    v474 = NativeSupport.raw(a1, 3, Object.class, 0, v300);
                    v474[0] = v261;
                    v474[1] = "\u00c5";
                    v474[2] = v310;
                    v508 = InternalUtil.invokeMethodHandle();
                    v508 = InternalUtil.spreadOf();
                    v480 = NewGlobalRef(v508);
                    v508 = sub_46EF4360ED20(a1, 64070, v480);
                    // goto LABEL_250;
                    // goto LABEL_307;
                    v311 = NativeSupport.raw(a1);
                    // goto LABEL_480;
                    // label LABEL_405:
                    NativeSupport.exceptionOccurred();
                    // goto LABEL_264;
                    // label LABEL_263:
                    NativeSupport.raw(a1);
                    // label LABEL_264:
                    // goto LABEL_440;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v242 = NativeSupport.exceptionOccurred();
            // goto LABEL_247;
            // goto LABEL_229;
        } else {
            v93 = env;
            if (NullPointerException.class == 0) {
                v94 = NativeSupport.raw(a1);
                // label LABEL_100:
                v71 = env;
                if (Pl.class == 0) {
                    // goto LABEL_263;
                }
                if ((NativeSupport.raw(a1, v94, Pl.class)) == 0) {
                    if ((v94 instanceof Pl) == 0) {
                        // goto LABEL_440;
                    }
                    // label LABEL_145:
                    // goto LABEL_146;
                }
                if (((int)(NativeSupport.raw(64065, v508))) != 0) {
                    // label LABEL_103:
                    v99 = env;
                    v100 = NativeSupport.raw(a1, 3, Object.class, 0, v11);
                    v100[0] = v94;
                    v106 = Long.valueOf();
                    v100[1] = v106;
                    v107 = Long.valueOf();
                    v100[2] = v107;
                    v111 = InternalUtil.invokeSpread();
                    if (v111 != 0) {
                        Throw();
                    } else {
                        v361 = env;
                        if (NullPointerException.class == 0) {
                            v114 = NativeSupport.raw(a1);
                            // goto LABEL_143;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_121;
                    // goto LABEL_142;
                }
                // label LABEL_121:
                v114 = NativeSupport.exceptionOccurred();
                // label LABEL_143:
                v91 = env;
                if (Pl.class == 0) {
                    // goto LABEL_439;
                }
                if ((NativeSupport.raw(a1, v114, Pl.class)) == 0) {
                    // goto LABEL_440;
                }
                // goto LABEL_145;
                v99 = env;
                if (Class.class == 0) {
                    // goto LABEL_142;
                }
                v116 = NativeSupport.raw(a1, 3, Class.class, 0);
                v99 = env;
                // label LABEL_142:
                v114 = NativeSupport.raw(a1);
                // goto LABEL_143;
                NativeSupport.raw(a1, v116, 2, v119);
                if (methodType == 0) {
                    // goto LABEL_121;
                }
                v123 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_121;
                }
                // goto LABEL_121;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_121;
                }
                v125 = env;
                if (self.findStatic == 0) {
                    v114 = NativeSupport.raw(a1);
                    // goto LABEL_143;
                }
                v495 = NativeSupport.raw(a1, "d");
                v113.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_121;
                }
                if (Pl.class == 0) {
                    // goto LABEL_405;
                }
                v130 = env;
                v131 = NativeSupport.raw(a1, 3, Class.class, 0, v495, v123);
                v130 = env;
                NativeSupport.raw(a1, v131, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_141;
                }
                v136 = env;
                if (Long.TYPE == 0) {
                    v142 = NativeSupport.raw(a1);
                    // goto LABEL_452;
                }
                v138 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v131[1] = v138;
                v131[2] = Long.TYPE;
                // label LABEL_141:
                // label LABEL_452:
                if ((v142 instanceof Pl) == 0) {
                    // goto LABEL_494;
                }
                // label LABEL_146:
                if (((int)(NativeSupport.raw(64066, v508))) == 0) {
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
                    v170[1] = "\u00c5";
                    v170[2] = v168;
                    v508 = InternalUtil.invokeMethodHandle();
                    v508 = InternalUtil.spreadOf();
                    v176 = NewGlobalRef(v508);
                    // label LABEL_228:
                    v508 = sub_46EF4360ED20(a1, 64066, v176);
                    // goto LABEL_189;
                }
                // goto LABEL_189;
                v130 = env;
                v450 = NativeSupport.raw(a1, 3, Object.class, 0, v131);
                v450[0] = v113;
                v450[1] = "\u00c5";
                v450[2] = v141;
                v508 = InternalUtil.invokeMethodHandle();
                v508 = InternalUtil.spreadOf();
                v456 = NewGlobalRef(v508);
                v508 = sub_46EF4360ED20(a1, 64065, v456);
                // goto LABEL_103;
                // goto LABEL_141;
                v142 = NativeSupport.raw(a1);
                // goto LABEL_452;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v94 = NativeSupport.exceptionOccurred();
        // goto LABEL_100;
        v69 = NativeSupport.exceptionOccurred();
        v71 = env;
        if (Pl.class == 0) {
            // goto LABEL_263;
        }
        if ((NativeSupport.raw(a1, v69, Pl.class)) == 0) {
            v87 = v69 instanceof Pl;
            // label LABEL_186:
            if (v87 == 0) {
                // goto LABEL_440;
            }
            // label LABEL_187:
            // goto LABEL_188;
        }
        if (((int)(NativeSupport.raw(64063, v508))) != 0) {
            // label LABEL_77:
            v74 = env;
            v75 = NativeSupport.raw(a1, 3, Object.class, 0, v11);
            v75[0] = v69;
            v81 = Long.valueOf();
            v75[1] = v81;
            v82 = Long.valueOf();
            v75[2] = v82;
            v86 = InternalUtil.invokeSpread();
            if (v86 != 0) {
                Throw();
            } else {
                v363 = env;
                if (NullPointerException.class == 0) {
                    v188 = NativeSupport.raw(a1);
                    // goto LABEL_184;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_182;
            // goto LABEL_183;
        }
        if (Object.class == 0) {
            // goto LABEL_182;
        }
        if (lookup == 0) {
            // goto LABEL_182;
        }
        v89 = Object.lookup();
        if (NativeSupport.hasException()) {
            v69 = NativeSupport.exceptionOccurred();
            v91 = env;
            if (Pl.class == 0) {
                // goto LABEL_439;
            }
            if ((NativeSupport.raw(a1, v69, Pl.class)) == 0) {
                // goto LABEL_440;
            }
            // goto LABEL_187;
        }
        // label LABEL_182:
        v188 = NativeSupport.exceptionOccurred();
        // label LABEL_184:
        v91 = env;
        if (Pl.class == 0) {
            // goto LABEL_439;
        }
        v87 = NativeSupport.raw(a1, v188, Pl.class);
        // goto LABEL_186;
        v74 = env;
        if (Class.class == 0) {
            // goto LABEL_183;
        }
        v180 = NativeSupport.raw(a1, 3, Class.class, 0);
        v74 = env;
        // label LABEL_183:
        v188 = NativeSupport.raw(a1);
        // goto LABEL_184;
        NativeSupport.raw(a1, v180, 2, v183);
        if (methodType == 0) {
            // goto LABEL_182;
        }
        v187 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_182;
        }
        // goto LABEL_182;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_182;
        }
        v264 = env;
        if (self.findStatic == 0) {
            v188 = NativeSupport.raw(a1);
            // goto LABEL_184;
        }
        v499 = NativeSupport.raw(a1, "d");
        v89.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_182;
        }
        if (Pl.class == 0) {
            // goto LABEL_405;
        }
        v269 = env;
        v270 = NativeSupport.raw(a1, 3, Class.class, 0, v499, v187);
        v269 = env;
        NativeSupport.raw(a1, v270, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_282;
        }
        v275 = env;
        if (Long.TYPE == 0) {
            v282 = NativeSupport.raw(a1);
            // goto LABEL_462;
        }
        v277 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v270[1] = v277;
        v270[2] = Long.TYPE;
        // label LABEL_282:
        // label LABEL_462:
        if ((v282 instanceof Pl) == 0) {
            // goto LABEL_494;
        }
        // label LABEL_188:
        if (((int)(NativeSupport.raw(64064, v508))) == 0) {
            v205 = Object.lookup();
            return false;
            v207 = new Class[3];
            v207[0] = MethodHandles.Lookup.class;
            v207[1] = String.class;
            v207[2] = MethodType.class;
            v214 = MethodType.methodType();
            return false;
            v205.findStatic();
            return false;
            v219 = new Class[3];
            v219[0] = Object.class;
            v219[1] = Long.TYPE;
            v219[2] = Long.TYPE;
            v228 = MethodType.methodType();
            v230 = new Object[3];
            v230[0] = v205;
            v230[1] = "\u00c5";
            v230[2] = v228;
            v508 = InternalUtil.invokeMethodHandle();
            v508 = InternalUtil.spreadOf();
            v176 = NewGlobalRef(v508);
            // goto LABEL_228;
        }
        // label LABEL_189:
        v191 = new Object[3];
        v191[0] = v282;
        v196 = Long.valueOf();
        v191[1] = v196;
        v197 = Long.valueOf();
        v191[2] = v197;
        v201 = InternalUtil.invokeSpread();
        if (v201 != 0) {
            // label LABEL_199:
            v202 = env;
            // label LABEL_441:
            NativeSupport.raw(a1);
            return false;
        }
        // label LABEL_229:
        // label LABEL_72:
        // goto LABEL_73;
        v269 = env;
        v460 = NativeSupport.raw(a1, 3, Object.class, 0, v270);
        v460[0] = v89;
        v460[1] = "\u00c5";
        v460[2] = v281;
        v508 = InternalUtil.invokeMethodHandle();
        v508 = InternalUtil.spreadOf();
        v466 = NewGlobalRef(v508);
        v508 = sub_46EF4360ED20(a1, 64063, v466);
        // goto LABEL_77;
        // goto LABEL_282;
        v282 = NativeSupport.raw(a1);
        // goto LABEL_462;
    }

    // native EA: 0x46ef40076600  ((Ljava/lang/Object;)Z)
    // lift confidence: high
    protected boolean a(Object arg0) {
        if ((arg0 != 0) && (SG.class != 0)) {
            arg0 instanceof SG;
        }
            return arg0 instanceof SG;
    }

    // native EA: 0x46ef40076660  (()I)
    // lift confidence: low
    public int hashCode() {
            long v8;
            long v13;
            long v14;
            long v18;
            long v20;
            long v24;
            long v28;
            long v32;
            long v36;
            long v37;
            long v41;
            long v45;
            long v49;
            long v52;
            long v53;
            long v57;
            long v62;
            long v66;
            int v68;
            long v70;
            long v72;
            long v79;
            long v84;
            long v90;
            long v93;
            long v95;
            long v101;
            long v104;
            long v107;
            long v112;
            long v119;
            long v121;
            long v128;
            long v130;
            long v134;
            long v136;
            long v139;
            long v140;
            long v142;
            long v144;
            long v150;
            long v151;
            long v155;
            long v157;
            long v158;
            long v160;
            long v162;
            long v163;
            long v169;
            long v171;
            long v175;
            long v178;
            long v183;
            long v185;
            long v187;
            long v193;
            long v195;
            long v202;
            long v204;
            long v209;
            long v210;
            long v215;
            long v217;
            long v221;
            long v222;
            long v236;
            long v237;
            long v269;
            long v274;
            long v275;
            long v281;
            long v285;
            long v291;
            long v294;
            long v299;
            long v301;
            long v303;
            long v309;
            long v311;
            long v312;
            long v316;
            long v320;
            long v322;
            long v324;
            long v326;
            long v328;
            long v331;
            long v337;
            long v340;
            long v341;
            long v347;
            long v349;
            long v354;
            long v357;
            long v363;
            long v365;
            long v367;
            long v373;
            long v382;
            long v386;
            long v388;
            long v389;
            long v392;
            long v396;
            long v398;
            long v403;
            long v404;
            long v409;
            long v411;
            long v414;
            long v416;
            long v422;
            long v423;
            long v425;
            long v427;
            long v428;
            long v435;
            long v437;
            long v443;
            long v446;
            long v451;
            long v453;
            long v455;
            long v461;
            long v463;
            long v464;
            long v468;
            long v472;
            long v476;
            long v478;
            long v480;
            byte v482;
            long v483;
            long v485;
            long v490;
            long v491;
            long v495;
            long v497;
            long v501;
            long v550;
            long v555;
            long v566;
            long v567;
            long v568;
            long v569;
            long v570;
            long v571;
            long v572;

        if (((int)(NativeSupport.raw(64074, v566))) == 0) {
            v70 = Object.lookup();
            return 0;
            v72 = new Class[3];
            v72[0] = MethodHandles.Lookup.class;
            v72[1] = String.class;
            v72[2] = MethodType.class;
            v79 = MethodType.methodType();
            v567 = v70.findStatic();
            return 0;
            v84 = new Class[2];
            v90 = GetStaticObjectField(Long.class);
            v84[0] = v90;
            v84[1] = Long.TYPE;
            v93 = MethodType.methodType();
            v95 = new Object[3];
            v95[0] = v70;
            v95[1] = "\u00c5";
            v95[2] = v93;
            v566 = InternalUtil.invokeMethodHandle();
            v566 = InternalUtil.spreadOf();
            v101 = NewGlobalRef(v566);
            v566 = sub_46EF4360ED20(a1, 64074, v101);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(64075, v566))) == 0) {
            v567 = Object.lookup();
            return 0;
            v104 = new Class[3];
            v107 = env;
            NativeSupport.raw(a1, v104, 0, MethodHandles.Lookup.class);
            v104[1] = String.class;
            v104[2] = MethodType.class;
            v112 = MethodType.methodType();
            return 0;
            v568 = v567.findStatic();
            v570 = GetStaticObjectField(Integer.class);
            v119 = new Class[2];
            v121 = env;
            NativeSupport.raw(a1, v119, 0, Integer.TYPE);
            v119[1] = Long.TYPE;
            v128 = MethodType.methodType();
            v130 = new Object[3];
            v130[0] = v567;
            v130[1] = "q";
            v130[2] = v128;
            v566 = InternalUtil.invokeMethodHandle();
            v566 = InternalUtil.spreadOf();
            v134 = NewGlobalRef(v566);
            v566 = sub_46EF4360ED20(a1, 64075, v134);
        }
        v20 = new Object[2];
        v24 = Integer.valueOf();
        v20[0] = v24;
        v28 = Long.valueOf();
        v20[1] = v28;
        v32 = InternalUtil.invokeSpread();
        v32.intValue();
        if (self == 0) {
            // goto LABEL_210;
        }
        v567 = self.j();
        if (((int)(NativeSupport.raw(64077, v566))) != 0) {
            // goto LABEL_34;
        }
        if (Object.class == 0) {
            // goto LABEL_126;
        }
        if (lookup == 0) {
            // goto LABEL_126;
        }
        v569 = Object.lookup();
        // goto LABEL_126;
        v162 = env;
        v163 = NativeSupport.raw(a1, 3, Class.class, 0);
        v162 = env;
        NativeSupport.raw(a1, v163, 0, MethodHandles.Lookup.class);
        v162 = env;
        NativeSupport.raw(a1, v163, 1, String.class);
        v162 = env;
        NativeSupport.raw(a1, v163, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_126;
        }
        v169 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        // goto LABEL_126;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_126;
        }
        v171 = env;
        if (self.findStatic == 0) {
            v136 = NativeSupport.raw(a1);
            // goto LABEL_127;
        }
        NativeSupport.raw(a1, aBxes);
        v570 = v569.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        if (Integer.class == 0) {
            // goto LABEL_126;
        }
        v175 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_241;
        }
        v571 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v162 = env;
        if (Class.class == 0) {
            // goto LABEL_175;
        }
        v178 = NativeSupport.raw(a1, 2, Class.class, 0);
        v178[0] = Integer.TYPE;
        if (Long.class == 0) {
            // goto LABEL_126;
        }
        v175 = env;
        if (Long.TYPE == 0) {
            // label LABEL_241:
            v136 = NativeSupport.raw(a1);
            // goto LABEL_127;
        }
        v183 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v178[1] = v183;
        if (MethodType.class == 0) {
            // goto LABEL_126;
        }
        v185 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        v162 = env;
        v187 = NativeSupport.raw(a1, 3, Object.class, 0, v178, v169);
        v187[0] = v569;
        v187[1] = "q";
        v187[2] = v185;
        if (InternalUtil.class == 0) {
            // goto LABEL_126;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_126;
        }
        v566 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_126;
        }
        v566 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        v193 = NewGlobalRef(v566);
        v566 = sub_46EF4360ED20(a1, 64077, v193);
        // label LABEL_34:
        v36 = env;
        if (Object.class == 0) {
            v140 = NativeSupport.raw(a1);
            // goto LABEL_132;
        }
        v37 = NativeSupport.raw(a1, 2, Object.class, 0);
        v41 = Integer.valueOf();
        v37[0] = v41;
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        v45 = Long.valueOf();
        v37[1] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        v49 = InternalUtil.invokeSpread();
        v569 = v49.intValue();
        if ((v18 == 0) || (v567 != 0)) {
            if (v567 == 0) {
                // goto LABEL_521;
            }
            v68 = v567.hashCode();
            // label LABEL_247:
            v567 = v68;
            v568 = self.t();
            if (((int)(NativeSupport.raw(64086, v566))) != 0) {
                // goto LABEL_279;
            }
            if (Object.class == 0) {
                // goto LABEL_295;
            }
            if (lookup == 0) {
                // goto LABEL_295;
            }
            v571 = Object.lookup();
            // goto LABEL_295;
            v274 = env;
            if (Class.class == 0) {
                // goto LABEL_347;
            }
            v275 = NativeSupport.raw(a1, 3, Class.class, 0);
            v274 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_347;
            }
            NativeSupport.raw(a1, v275, 0, MethodHandles.Lookup.class);
            v274 = env;
            if (String.class == 0) {
                // goto LABEL_347;
            }
            NativeSupport.raw(a1, v275, 1, String.class);
            v274 = env;
            if (MethodType.class == 0) {
                // goto LABEL_347;
            }
            NativeSupport.raw(a1, v275, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_295;
            }
            v281 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_295;
            }
            if (SG.class == 0) {
                // goto LABEL_295;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_295;
            }
            v285 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, aBxes);
                v571.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_295;
                }
                if (Integer.class == 0) {
                    // goto LABEL_295;
                }
                v291 = env;
                v572 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v274 = env;
                if (Class.class == 0) {
                    // label LABEL_347:
                    v326 = NativeSupport.raw(a1);
                    // goto LABEL_351;
                }
                v294 = NativeSupport.raw(a1, 2, Class.class, 0);
                v294[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_295;
                }
                v291 = env;
                v299 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v294[1] = v299;
                if (MethodType.class == 0) {
                    // goto LABEL_295;
                }
                v301 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_295;
                }
                v274 = env;
                v303 = NativeSupport.raw(a1, 3, Object.class, 0, v294, v281);
                v303[0] = v571;
                v303[1] = "q";
                v303[2] = v301;
                if (InternalUtil.class == 0) {
                    // goto LABEL_295;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_295;
                }
                v566 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_295;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_295;
                }
                v566 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_295;
                }
                v309 = NewGlobalRef(v566);
                v566 = sub_46EF4360ED20(a1, 64086, v309);
                // label LABEL_279:
                v311 = env;
                if (Object.class == 0) {
                    v382 = NativeSupport.raw(a1);
                    // goto LABEL_355;
                }
                v312 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Integer.class == 0) {
                    // goto LABEL_348;
                }
                if (Integer.class == 0) {
                    // goto LABEL_348;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_348;
                }
                v316 = Integer.valueOf();
                v312[0] = v316;
                if (NativeSupport.hasException()) {
                    // goto LABEL_295;
                }
                if (Long.class == 0) {
                    // goto LABEL_348;
                }
                if (Long.class == 0) {
                    // goto LABEL_348;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_348;
                }
                v320 = Long.valueOf();
                v312[1] = v320;
                if (NativeSupport.hasException()) {
                    // goto LABEL_295;
                }
                // label LABEL_348:
                v382 = NativeSupport.exceptionOccurred();
                // label LABEL_355:
                v142 = env;
                if (Pl.class == 0) {
                    // goto LABEL_523;
                }
                if ((NativeSupport.raw(a1, v382, Pl.class)) == 0) {
                    // goto LABEL_524;
                }
                // label LABEL_357:
                if (((int)(NativeSupport.raw(64088, v566))) != 0) {
                    // goto LABEL_447;
                }
                v386 = Object.lookup();
                v388 = env;
                if (Class.class == 0) {
                    // goto LABEL_438;
                }
                v389 = NativeSupport.raw(a1, 3, Class.class, 0);
                v388 = env;
                // label LABEL_438:
                v423 = NativeSupport.raw(a1);
                // label LABEL_439:
                v142 = env;
                if ((NativeSupport.raw(a1, v423, Pl.class)) != 0) {
                    // goto LABEL_482;
                }
                // goto LABEL_524;
                // goto LABEL_523;
                NativeSupport.raw(a1, v389, 2, v392);
                v396 = Object.methodType();
                v398 = env;
                if (self.findStatic == 0) {
                    v480 = NativeSupport.raw(a1);
                    // goto LABEL_479;
                }
                v555 = NativeSupport.raw(a1, "d");
                v569 = v386.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_477;
                }
                v403 = env;
                v404 = NativeSupport.raw(a1, 3, Class.class, 0, v555, v396);
                v403 = env;
                NativeSupport.raw(a1, v404, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_385;
                }
                v409 = env;
                if (Long.TYPE == 0) {
                    v422 = NativeSupport.raw(a1);
                    // goto LABEL_445;
                }
                v411 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v404[1] = v411;
                v404[2] = Long.TYPE;
                // label LABEL_385:
                // label LABEL_445:
                v482 = v422 instanceof Pl;
                // goto LABEL_481;
                v403 = env;
                v416 = NativeSupport.raw(a1, 3, Object.class, 0, v404);
                v416[0] = v386;
                v416[1] = "\u00c5";
                v416[2] = v414;
                if (InternalUtil.class == 0) {
                    // goto LABEL_385;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_385;
                }
                v566 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_385;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_385;
                }
                v566 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_385;
                }
                v483 = NewGlobalRef(v566);
                v566 = sub_46EF4360ED20(a1, 64088, v483);
                // label LABEL_447:
                v463 = env;
                v485 = NativeSupport.raw(a1, 3, Object.class, 0);
                v485[0] = v382;
                v490 = Long.valueOf();
                v485[1] = v490;
                v491 = Long.valueOf();
                v485[2] = v491;
                v495 = InternalUtil.invokeSpread();
                v497 = env;
                if (NativeSupport.hasException()) {
                    v480 = NativeSupport.raw(a1);
                    // goto LABEL_479;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v495 != 0) {
                        Throw(v495);
                    } else {
                        v501 = env;
                        if (NullPointerException.class == 0) {
                            v480 = NativeSupport.raw(a1);
                            // label LABEL_479:
                            v142 = env;
                            v482 = NativeSupport.raw(a1, v480, Pl.class);
                            // label LABEL_481:
                            if (v482 != 0) {
                                // goto LABEL_482;
                            }
                            // label LABEL_524:
                            v237 = env;
                            // goto LABEL_525;
                            // label LABEL_523:
                            NativeSupport.raw(a1);
                            // goto LABEL_524;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                // label LABEL_477:
                v480 = NativeSupport.exceptionOccurred();
                // goto LABEL_479;
                // label LABEL_471:
                v480 = NativeSupport.raw(a1);
                // goto LABEL_479;
                v422 = NativeSupport.raw(a1);
                // goto LABEL_445;
                // goto LABEL_386;
                v423 = NativeSupport.exceptionOccurred();
                // goto LABEL_439;
                v324 = v322.method();
                v570 = v324.intValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_295;
                }
                if ((v18 == 0) || (v568 != 0)) {
                    if (v568 != 0) {
                        v568.hashCode();
                        return 0;
                    }
                    // goto LABEL_521;
                }
                if (((int)(NativeSupport.raw(64089, v566))) != 0) {
                    // goto LABEL_419;
                }
                // label LABEL_435:
                v478 = NativeSupport.exceptionOccurred();
                // goto LABEL_465;
                v427 = env;
                if (Class.class == 0) {
                    // goto LABEL_464;
                }
                v428 = NativeSupport.raw(a1, 3, Class.class, 0);
                v427 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_464;
                }
                NativeSupport.raw(a1, v428, 0, MethodHandles.Lookup.class);
                v427 = env;
                if (String.class == 0) {
                    // goto LABEL_464;
                }
                NativeSupport.raw(a1, v428, 1, String.class);
                v427 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_464;
                }
                NativeSupport.raw(a1, v428, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_435;
                }
                v435 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_435;
                }
                // goto LABEL_435;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_435;
                }
                v437 = env;
                if (self.findStatic == 0) {
                    v478 = NativeSupport.raw(a1);
                    // goto LABEL_465;
                }
                NativeSupport.raw(a1, aBxes);
                v568 = v425.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_435;
                }
                if (Integer.class == 0) {
                    // goto LABEL_435;
                }
                v443 = env;
                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v427 = env;
                v446 = NativeSupport.raw(a1, 2, Class.class, 0);
                v446[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_435;
                }
                v443 = env;
                v451 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v446[1] = v451;
                if (MethodType.class == 0) {
                    // goto LABEL_435;
                }
                v453 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_435;
                }
                v427 = env;
                v455 = NativeSupport.raw(a1, 3, Object.class, 0, v446, v435);
                v455[0] = v425;
                v455[1] = "q";
                v455[2] = v453;
                v566 = InternalUtil.invokeMethodHandle();
                v566 = InternalUtil.spreadOf();
                v461 = NewGlobalRef(v566);
                v566 = sub_46EF4360ED20(a1, 64089, v461);
                // label LABEL_419:
                v463 = env;
                if (Object.class == 0) {
                    // goto LABEL_471;
                }
                v464 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Integer.class == 0) {
                    // goto LABEL_477;
                }
                if (Integer.class == 0) {
                    // goto LABEL_477;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_477;
                }
                v468 = Integer.valueOf();
                v464[0] = v468;
                if (Long.class == 0) {
                    // goto LABEL_477;
                }
                if (Long.class == 0) {
                    // goto LABEL_477;
                }
                v472 = Long.valueOf();
                v464[1] = v472;
                v476 = InternalUtil.invokeSpread();
                v476.intValue();
                return 0;
                // goto LABEL_435;
                // goto LABEL_435;
                // goto LABEL_464;
                v478 = NativeSupport.raw(a1);
                // goto LABEL_465;
                // goto LABEL_348;
                // label LABEL_295:
                v326 = NativeSupport.exceptionOccurred();
                // goto LABEL_351;
                // goto LABEL_347;
                v326 = NativeSupport.raw(a1);
            } else {
                v326 = NativeSupport.raw(a1);
            }
            // label LABEL_351:
            v139 = env;
            if ((NativeSupport.raw(a1, v326, Pl.class)) == 0) {
                // goto LABEL_469;
            }
            // goto LABEL_357;
            // goto LABEL_468;
        }
        if (((int)(NativeSupport.raw(64081, v566))) != 0) {
            // goto LABEL_53;
        }
        if (Object.class == 0) {
            // goto LABEL_299;
        }
        if (lookup == 0) {
            // goto LABEL_299;
        }
        v567 = Object.lookup();
        // goto LABEL_299;
        v340 = env;
        if (Class.class == 0) {
            // goto LABEL_339;
        }
        v341 = NativeSupport.raw(a1, 3, Class.class, 0);
        v340 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_339;
        }
        NativeSupport.raw(a1, v341, 0, MethodHandles.Lookup.class);
        v340 = env;
        if (String.class == 0) {
            // goto LABEL_339;
        }
        NativeSupport.raw(a1, v341, 1, String.class);
        v340 = env;
        if (MethodType.class == 0) {
            // goto LABEL_339;
        }
        NativeSupport.raw(a1, v341, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_299;
        }
        v347 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_299;
        }
        if (SG.class == 0) {
            // goto LABEL_299;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_299;
        }
        v349 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, aBxes);
            v567 = v567.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_299;
            }
            if (Integer.class == 0) {
                // goto LABEL_299;
            }
            v354 = env;
            v571 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v340 = env;
            if (Class.class == 0) {
                // label LABEL_339:
                v328 = NativeSupport.raw(a1);
                // goto LABEL_300;
            }
            v357 = NativeSupport.raw(a1, 2, Class.class, 0);
            v357[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_299;
            }
            v354 = env;
            v363 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v357[1] = v363;
            if (MethodType.class == 0) {
                // goto LABEL_299;
            }
            v365 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_299;
            }
            v340 = env;
            v367 = NativeSupport.raw(a1, 3, Object.class, 0, v357, v347);
            v367[0] = v567;
            v367[1] = "q";
            v367[2] = v365;
            if (InternalUtil.class == 0) {
                // goto LABEL_299;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_299;
            }
            v566 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_299;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_299;
            }
            v566 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_299;
            }
            v373 = NewGlobalRef(v566);
            v566 = sub_46EF4360ED20(a1, 64081, v373);
            // label LABEL_53:
            v52 = env;
            v53 = NativeSupport.raw(a1, 2, Object.class, 0);
            v57 = Integer.valueOf();
            v53[0] = v57;
            if (NativeSupport.hasException()) {
                // goto LABEL_299;
            }
            v62 = Long.valueOf();
            v53[1] = v62;
            if (NativeSupport.hasException()) {
                // goto LABEL_299;
            }
            v66 = InternalUtil.invokeSpread();
            v68 = v66.intValue();
            // goto LABEL_247;
            // goto LABEL_299;
            // goto LABEL_149;
            // label LABEL_299:
            v328 = NativeSupport.exceptionOccurred();
            // goto LABEL_300;
            // label LABEL_149:
            v158 = NativeSupport.exceptionOccurred();
            // goto LABEL_196;
            // goto LABEL_195;
            // goto LABEL_339;
            v328 = NativeSupport.raw(a1);
        } else {
            v328 = NativeSupport.raw(a1);
        }
        // label LABEL_300:
        v139 = env;
        if ((NativeSupport.raw(a1, v328, Pl.class)) == 0) {
            // goto LABEL_469;
        }
        // goto LABEL_198;
        // label LABEL_468:
        NativeSupport.raw(a1);
        // label LABEL_469:
        Throw(v328);
        return 0;
        // goto LABEL_126;
        // goto LABEL_130;
        // label LABEL_126:
        v136 = NativeSupport.exceptionOccurred();
        // label LABEL_127:
        v139 = env;
        if (Pl.class == 0) {
            // goto LABEL_468;
        }
        if ((NativeSupport.raw(a1, v136, Pl.class)) == 0) {
            // goto LABEL_469;
        }
        // label LABEL_134:
        if (((int)(NativeSupport.raw(64079, v566))) != 0) {
            // goto LABEL_135;
        }
        if (Object.class == 0) {
            // goto LABEL_149;
        }
        if (lookup == 0) {
            // goto LABEL_149;
        }
        v160 = Object.lookup();
        // goto LABEL_149;
        v52 = env;
        if (Class.class == 0) {
            // goto LABEL_195;
        }
        v195 = NativeSupport.raw(a1, 3, Class.class, 0);
        v52 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_195;
        }
        NativeSupport.raw(a1, v195, 0, MethodHandles.Lookup.class);
        v52 = env;
        if (String.class == 0) {
            // goto LABEL_195;
        }
        NativeSupport.raw(a1, v195, 1, String.class);
        v52 = env;
        if (MethodType.class == 0) {
            // goto LABEL_195;
        }
        NativeSupport.raw(a1, v195, 2, MethodType.class);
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
            v158 = NativeSupport.raw(a1);
            // goto LABEL_196;
        }
        v550 = NativeSupport.raw(a1, "d");
        v160.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_149;
        }
        if (Pl.class == 0) {
            // label LABEL_386:
            v236 = NativeSupport.exceptionOccurred();
            // label LABEL_209:
            v237 = env;
            // label LABEL_525:
            NativeSupport.raw(a1, v236);
            return 0;
        }
        v209 = env;
        v210 = NativeSupport.raw(a1, 3, Class.class, 0, v550, v202);
        v209 = env;
        NativeSupport.raw(a1, v210, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_194:
            v222 = NativeSupport.exceptionOccurred();
            // goto LABEL_312;
        }
        v215 = env;
        if (Long.TYPE == 0) {
            v222 = NativeSupport.raw(a1);
            // goto LABEL_312;
        }
        v217 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v210[1] = v217;
        v210[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_194;
        }
        v221 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_194;
        }
        v209 = env;
        v331 = NativeSupport.raw(a1, 3, Object.class, 0, v210);
        v331[0] = v160;
        v331[1] = "\u00c5";
        v331[2] = v221;
        v566 = InternalUtil.invokeMethodHandle();
        v566 = InternalUtil.spreadOf();
        v337 = NewGlobalRef(v566);
        v566 = sub_46EF4360ED20(a1, 64079, v337);
        // label LABEL_135:
        v52 = env;
        v144 = NativeSupport.raw(a1, 3, Object.class, 0);
        v144[0] = v136;
        v150 = Long.valueOf();
        v144[1] = v150;
        v151 = Long.valueOf();
        v144[2] = v151;
        v155 = InternalUtil.invokeSpread();
        v157 = env;
        if ((NativeSupport.raw(a1)) == 0) {
            if (v155 != 0) {
                Throw(v155);
            } else {
                v269 = env;
                if (NullPointerException.class == 0) {
                    v158 = NativeSupport.raw(a1);
                    // goto LABEL_196;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // goto LABEL_149;
        // label LABEL_195:
        v158 = NativeSupport.raw(a1);
        // goto LABEL_196;
        // goto LABEL_194;
        v222 = NativeSupport.raw(a1);
        // label LABEL_312:
        if ((v222 instanceof Pl) == 0) {
            // goto LABEL_524;
        }
        // goto LABEL_198;
        // label LABEL_130:
        v140 = NativeSupport.exceptionOccurred();
        // label LABEL_132:
        v142 = env;
        if (Pl.class == 0) {
            // goto LABEL_523;
        }
        if ((NativeSupport.raw(a1, v140, Pl.class)) == 0) {
            // goto LABEL_524;
        }
        // goto LABEL_134;
        // label LABEL_175:
        v136 = NativeSupport.raw(a1);
        // goto LABEL_127;
    }

    // native EA: 0x46ef4007ca80  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v11;
            long v15;
            long v19;
            long v23;
            long v25;
            long v29;
            long v33;
            long v37;
            long v39;
            long v41;
            long v47;
            long v49;
            long v56;
            long v61;
            long v71;
            long v73;
            long v79;
            long v81;
            long v83;
            long v90;
            long v95;
            long v100;
            long v106;
            long v108;
            long v112;
            long v113;
            long v115;
            long v117;
            long v120;
            long v130;
            long v138;
            long v140;
            long v143;
            long v147;
            long v157;
            long v159;
            long v161;
            Object[] v162 = new Object[4];

        if (self != 0) {
            if (((int)(NativeSupport.raw(64082, v157))) == 0) {
                v47 = Object.lookup();
                return null;
                v49 = new Class[3];
                v49[0] = MethodHandles.Lookup.class;
                v49[1] = String.class;
                v49[2] = MethodType.class;
                v56 = MethodType.methodType();
                v159 = v47.findStatic();
                return null;
                v61 = new Class[2];
                v61[0] = Integer.TYPE;
                v61[1] = Long.TYPE;
                v71 = MethodType.methodType();
                v73 = new Object[3];
                v73[0] = v47;
                v73[1] = aBxes;
                v73[2] = v71;
                v157 = InternalUtil.invokeMethodHandle();
                v157 = InternalUtil.spreadOf();
                v79 = NewGlobalRef(v157);
                v157 = sub_46EF4360ED20(a1, 64082, v79);
            }
            v11 = new Object[2];
            v15 = Integer.valueOf();
            v11[0] = v15;
            v19 = Long.valueOf();
            v11[1] = v19;
            v23 = InternalUtil.invokeSpread();
            qmemcpy(stack+1, stack, 24);
            if (((int)(NativeSupport.raw(64083, v157))) == 0) {
                v81 = Object.lookup();
                return null;
                v83 = new Class[3];
                v83[0] = MethodHandles.Lookup.class;
                v83[1] = String.class;
                v83[2] = MethodType.class;
                v90 = MethodType.methodType();
                return null;
                v159 = v81.findStatic();
                return null;
                v95 = new Class[2];
                v100 = env;
                NativeSupport.raw(a1, v95, 0, Integer.TYPE);
                v95[1] = Long.TYPE;
                v106 = MethodType.methodType();
                v108 = new Object[3];
                v108[0] = v81;
                v108[1] = aBxes;
                v108[2] = v106;
                v157 = InternalUtil.invokeMethodHandle();
                v157 = InternalUtil.spreadOf();
                v112 = NewGlobalRef(v157);
                v157 = sub_46EF4360ED20(a1, 64083, v112);
            }
            v25 = new Object[2];
            v29 = Integer.valueOf();
            v25[0] = v29;
            v33 = Long.valueOf();
            v25[1] = v33;
            v37 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(64085, v161))) != 0) {
            } else {
                __rdtsc();
                v113 = NativeSupport.newString(&41);
                v161 = v113.intern();
                v115 = NewGlobalRef(v161);
                v39 = sub_46EF4360ED20(a1, 64085, v115);
            }
            if (((int)(NativeSupport.raw(64087, v157))) == 0) {
                v117 = Object.lookup();
                return null;
                v120 = new Class[5];
                v120[0] = MethodHandles.Lookup.class;
                v120[1] = String.class;
                v120[2] = MethodType.class;
                v120[3] = String.class;
                v120[4] = Object[].class;
                v130 = MethodType.methodType();
                v117.findStatic();
                v138 = new Class[5];
                v138[0] = String.class;
                v138[1] = String.class;
                v138[2] = String.class;
                v138[3] = String.class;
                v138[4] = String.class;
                v140 = MethodType.methodType();
                v143 = new Object[4];
                v143[0] = v117;
                v143[1] = "makeConcatWithConstants";
                v143[2] = v140;
                v143[3] = "\u0001\u0001\u0001\u0001\u0001";
                v157 = InternalUtil.invokeMethodHandle();
                v157 = InternalUtil.spreadOf();
                v147 = NewGlobalRef(v157);
                v157 = sub_46EF4360ED20(a1, 64087, v147);
            }
            v41 = new Object[5];
            v41[0] = SG.a ^ 0x3115E7533A001FC9;
            v41[1] = self.t();
            v41[2] = v37;
            v41[3] = v23;
            v41[4] = v39;
            InternalUtil.invokeSpread();
        }
    }

    public SG() {
        // non-native constructor; body in original jar
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef4007e6f0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef4007e700  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef4007eff0  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x6E84;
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
        if (SG.class == 0) {
            // goto LABEL_186;
        }
        if (SG.c == 0) {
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
        if (SG.c == 0) {
            // goto LABEL_183;
        }
        v129 = SG.c.get(v9);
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
        if (SG.class == 0) {
            // goto LABEL_23;
        }
        if (SG.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (SG.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, SG.class, SG.d);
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
        if (((int)(NativeSupport.raw(64091, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 64091, v84);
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
        if (((int)(NativeSupport.raw(64092, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 64092, v108);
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
                    v129 = NativeSupport.raw(a1, SG.class, SG.d);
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
                                    if (SG.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= SG.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(64097, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 64097, v112);
                                    }
                                    if (SG.b[0] == 0) {
                                        break;
                                    }
                                    v129 = SG.b[0].getBytes(v106);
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
                                    v129 = SG.a(v129);
                                    if (SG.c == 0) {
                                        break;
                                    }
                                    v129 = SG.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(64093, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x470053002F0061);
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
                v30 = sub_46EF4360ED20(a1, 64093, v58);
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

    // native EA: 0x46ef40080d20  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef40080df0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = SG.a(v67);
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

    // native EA: 0x46ef40081930  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (SG.class == 0) {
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
        if (SG.class == 0) {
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
        if (((int)(NativeSupport.raw(64094, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 64094, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(64095, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 64095, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(64096, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 64096, v82);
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
            super.<init>(v89, SG.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef40082ae0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x7A43;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (SG.f == 0) {
            // goto LABEL_206;
        }
        v158 = SG.f.get(v9);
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
        if (SG.e == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= SG.e.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(SG.e, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(SG.e, v40, 2);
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
        if (SG.g == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = SG.g.get(v158);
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
            if (((int)(NativeSupport.raw(64098, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 64098, v119);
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
            if (((int)(NativeSupport.raw(64099, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 64099, v125);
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
                        if (((int)(NativeSupport.raw(64103, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x470053002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 64103, v155);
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
            if (SG.class == 0) {
                // goto LABEL_185;
            }
            if (SG.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (SG.g == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, SG.class, SG.g);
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
        if (SG.f == 0) {
            // goto LABEL_206;
        }
        v158 = SG.f.putIfAbsent(v9);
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

    // native EA: 0x46ef40084dc0  ((IJIIJ)I)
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

    // native EA: 0x46ef40084e90  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = SG.b(v73);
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

    // native EA: 0x46ef40085a90  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (SG.class == 0) {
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
        if (((int)(NativeSupport.raw(64100, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 64100, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(64101, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 64101, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(64102, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 64102, v86);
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

    // native EA: 0x46ef40086d00  ((JJ)I)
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
        if (SG.class == 0) {
            // goto LABEL_138;
        }
        if (SG.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (SG.i == 0) {
            // goto LABEL_135;
        }
        if (v6 >= SG.i.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (SG.i[0] != 0) {
            // goto LABEL_7;
        }
        if (SG.class == 0) {
            // goto LABEL_138;
        }
        if (SG.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (SG.h == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= SG.h.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((SG.h[0] != 0) && ((SG.h[0] instanceof String) != 0)) {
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
                        v26 = SG.h[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (SG.h[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = SG.h[0].toCharArray();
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
                        if (SG.class == 0) {
                            break;
                        }
                        if (SG.i == 0) {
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
                        if (SG.i == 0) {
                            // goto LABEL_135;
                        }
                        SG.i[(int)v6] = v50;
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

    // native EA: 0x46ef40087bc0  (()V)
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
            Object[] v55 = new Object[5];
            Object[] v57 = new Object[8];
            Object[] v60 = new Object[7];

        if (((int)(NativeSupport.raw(64104, v41))) != 0) {
            if (SG.h != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v12 = NativeSupport.newString(&0x4A00330028001E);
            v41 = v12.intern();
            v14 = NewGlobalRef(v41);
            v41 = sub_46EF4360ED20(env, 64104, v14);
            if (SG.h != 0) {
                // label LABEL_7:
                SG.h[0] = v41;
                if (((int)(NativeSupport.raw(64105, v40))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v16 = NativeSupport.newString(stack);
                    v40 = v16.intern();
                    v18 = NewGlobalRef(v40);
                    v40 = sub_46EF4360ED20(env, 64105, v18);
                }
                SG.h[1] = v40;
                if (((int)(NativeSupport.raw(64106, v39))) != 0) {
                } else {
                    __rdtsc();
                    v19 = NativeSupport.newString(&0x3F004D003D0019);
                    v39 = v19.intern();
                    v21 = NewGlobalRef(v39);
                    v39 = sub_46EF4360ED20(env, 64106, v21);
                }
                SG.h[2] = v39;
                if (((int)(NativeSupport.raw(64107, v38))) != 0) {
                } else {
                    __rdtsc();
                    v22 = NativeSupport.newString(&0x540058006D0060);
                    v38 = v22.intern();
                    v24 = NewGlobalRef(v38);
                    v38 = sub_46EF4360ED20(env, 64107, v24);
                }
                SG.h[3] = v38;
                if (((int)(NativeSupport.raw(64108, v37))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v25 = NativeSupport.newString(stack);
                    v37 = v25.intern();
                    v27 = NewGlobalRef(v37);
                    v37 = sub_46EF4360ED20(env, 64108, v27);
                }
                SG.h[4] = v37;
                if (((int)(NativeSupport.raw(64109, v36))) != 0) {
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
                    v36 = sub_46EF4360ED20(env, 64109, v30);
                }
                SG.h[5] = v36;
                if (((int)(NativeSupport.raw(64110, v35))) != 0) {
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
                    v31 = NativeSupport.newString(stack);
                    v35 = v31.intern();
                    v33 = NewGlobalRef(v35);
                    v35 = sub_46EF4360ED20(env, 64110, v33);
                }
                SG.h[6] = v35;
                return;
            }
        }
    }

    // native EA: 0x46ef400886a0  ((JJ)Ljava/lang/Class;)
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

        v53 = SG.e(arg0);
        v54 = v53;
        if (SG.h == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= SG.h.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((SG.h[0] == 0) || (v15 = SG.h[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((SG.h[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (SG.class == 0) {
            // goto LABEL_41;
        }
        if (SG.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (SG.i == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, SG.class, SG.i);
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
        if (SG.class == 0) {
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
        if (SG.class == 0) {
            // goto LABEL_41;
        }
        if (SG.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, SG.class, SG.h);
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

    // native EA: 0x46ef40088e80  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef40089300  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field d(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (SG.class == 0) {
            // goto LABEL_4;
        }
        if (SG.c == 0) {
            // goto LABEL_4;
        }
        v30 = SG.c(arg0);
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
                if (SG.class == 0) {
                    // goto LABEL_4;
                }
                if (SG.d == 0) {
                    // goto LABEL_4;
                }
                v30 = SG.d(v30);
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

    // native EA: 0x46ef400896e0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (SG.class == 0) {
            // goto LABEL_4;
        }
        if (SG.e == 0) {
            // goto LABEL_4;
        }
        v150 = SG.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SG.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (SG.h == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= SG.h.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (SG.h[0] != 0) {
            v16 = SG.h[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (SG.i == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (SG.i == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < SG.i.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (SG.i[0] != 0) {
                        v150 = SG.i[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (SG.i[0] != 0) {
                            v150 = SG.i[0].substring(v151);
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
                            if (SG.class == 0) {
                                // goto LABEL_4;
                            }
                            if (SG.f == 0) {
                                // goto LABEL_4;
                            }
                            v150 = SG.f(v150);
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
                            if (SG.i[0] != 0) {
                                v150 = SG.i[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (SG.i[0] != 0) {
                                    v150 = SG.i[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (SG.i[0] != 0) {
                                        v150 = SG.i[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = SG.f(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (SG.c == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = SG.c(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (SG.h == 0) {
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
                                                if (SG.h == 0) {
                                                    // goto LABEL_182;
                                                }
                                                SG.h[(int)v151] = v124;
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
                                                        if (SG.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (SG.d == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = SG.d(v150);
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
                                            if (SG.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = SG.i[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(64111, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 64111, v94);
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
                                                if (((int)(NativeSupport.raw(64112, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 64112, v148);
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
                                            if (SG.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = SG.i[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = SG.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (SG.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (SG.f == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = SG.f(&0x121BD9844A17B);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = SG.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (SG.class == 0) {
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
        v108 = SG.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (SG.h[0] == 0) {
            // goto LABEL_182;
        }
        v150 = SG.h[0].getKey();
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

    // native EA: 0x46ef4008b6c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef4008be40  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method d(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (SG.class == 0) {
            // goto LABEL_4;
        }
        if (SG.c == 0) {
            // goto LABEL_4;
        }
        v37 = SG.c(arg0);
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
                if (SG.class == 0) {
                    // goto LABEL_4;
                }
                if (SG.d == 0) {
                    // goto LABEL_4;
                }
                v37 = SG.d(v37);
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

    // native EA: 0x46ef4008c2a0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (SG.class == 0) {
            // goto LABEL_4;
        }
        if (SG.e == 0) {
            // goto LABEL_4;
        }
        v315 = SG.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SG.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (SG.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= SG.h.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((SG.h[0] == 0) || (v16 = SG.h[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = SG.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (SG.h[0] != 0) {
                v315 = SG.h[0].getKey();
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
        if (SG.class == 0) {
            // goto LABEL_4;
        }
        if (SG.f == 0) {
            // goto LABEL_4;
        }
        v315 = SG.f(v315);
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
                if (SG.class == 0) {
                    // goto LABEL_4;
                }
                if (SG.f == 0) {
                    // goto LABEL_4;
                }
                v315 = SG.f(v315);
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
        if (SG.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (SG.c == 0) {
                // goto LABEL_4;
            }
            v315 = SG.c(&AbstractMap.SimpleImmutableEntry.i[0]);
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
            if (((int)(NativeSupport.raw(64113, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 64113, v105);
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
                v315 = SG.f(&0x121BD9844A17B);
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
                            if (SG.class == 0) {
                                // goto LABEL_4;
                            }
                            if (SG.d == 0) {
                                // goto LABEL_4;
                            }
                            v315 = SG.d(v315);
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
                        if (SG.h == 0) {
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
                        if (SG.h == 0) {
                            // goto LABEL_289;
                        }
                        SG.h[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(64114, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 64114, v172);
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
                        if (((int)(NativeSupport.raw(64115, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 64115, v197);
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
                        if (SG.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = SG.h[0].getName();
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
                        if (SG.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = SG.h[0].getName();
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
                                if (((int)(NativeSupport.raw(64116, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 64116, v223);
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
                        if (SG.class == 0) {
                            // goto LABEL_4;
                        }
                        if (SG.f == 0) {
                            // goto LABEL_4;
                        }
                        v315 = SG.f(&0x121BD9844A17B);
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
            if (SG.class == 0) {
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

    // native EA: 0x46ef4008f7c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 205) {
            if ((((int)v138) != 65) && (((int)v138) != 90)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 217) || (((int)v138) == 206)) {
            // label LABEL_11:
            if (SG.class == 0) {
                // goto LABEL_22;
            }
            if (SG.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (SG.g == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, SG.class, SG.g, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (SG.h == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, SG.class, SG.h);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (SG.e == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, SG.class, SG.e, arg4);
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
                        case 90:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 217:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 206:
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
        if (SG.class == 0) {
            // goto LABEL_22;
        }
        if (SG.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, SG.class, SG.h, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (SG.h == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, SG.class, SG.h);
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
        if (SG.e == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, SG.class, SG.e, arg4);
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
                                if (v138 == 197) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 230) {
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
        if (((int)(NativeSupport.raw(64119, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 64119, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(64121, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 64121, v110);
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
        if (((int)(NativeSupport.raw(64122, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 64122, v113);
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

    // native EA: 0x46ef400915e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = SG.b(arg0);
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

    // native EA: 0x46ef40091c60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (SG.class == 0) {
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
        if (SG.class == 0) {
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
        if (((int)(NativeSupport.raw(64117, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 64117, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(64118, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 64118, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(64120, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 64120, v79);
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
            super.<init>(v86, SG.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef40092e10  (()V)
    // lift confidence: low
    private static void _2a4c5fe08481aa9693937ed9204e3c8f() {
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
            int v211;
            int v216;
            long v220;
            long v221;
            long v223;
            long v227;
            long v229;
            long v231;
            long v233;
            long v235;
            long v237;
            long v239;
            long v241;
            long v243;
            int v247;
            int v249;
            long v251;
            int v252;
            long v254;
            int v255;
            long v257;
            int v258;
            long v260;
            int v261;
            int v263;
            int v267;
            long v268;
            int v269;
            long v270;
            int v271;
            long v272;
            int v273;
            long v274;
            int v275;
            long v276;
            int v277;
            long v278;
            int v279;
            long v280;
            int v281;
            long v282;
            int v290;
            int v298;
            long v307;
            long v314;
            long v315;
            long v316;
            long v317;
            long v320;
            long v321;
            long v322;
            long v336;
            long v337;
            long v338;
            long v339;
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
            int v403;
            int v406;
            Object[] v407 = new Object[2];
            Object[] v409 = new Object[2];
            Object[] v411 = new Object[4];
            Object[] v413 = new Object[4];
            Object[] v414 = new Object[6];
            Object[] v415 = new Object[10];
            Object[] v417 = new Object[12];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v314 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v314 == 0) {
            // goto LABEL_325;
        }
        v314 = v314.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Cd == 0) {
            // goto LABEL_4;
        }
        v314 = odd.Cd(v314);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SG.class == 0) {
            // goto LABEL_4;
        }
        if (SG.a == 0) {
            // goto LABEL_4;
        }
        SG.a = v314;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v314 = 7;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v314 = new Object[(int)v314];
        if (v314 == 0) {
            // goto LABEL_4;
        }
        if (SG.h == 0) {
            // goto LABEL_4;
        }
        SG.h = v314;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v314 = 7;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v314 = new String[(int)v314];
        if (v314 == 0) {
            // goto LABEL_4;
        }
        if (SG.i == 0) {
            // goto LABEL_4;
        }
        SG.i = v314;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SG.a == 0) {
            // goto LABEL_4;
        }
        SG.a();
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
        v316.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_325;
        }
        super.<init>(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SG.class == 0) {
            // goto LABEL_4;
        }
        if (SG.d == 0) {
            // goto LABEL_4;
        }
        SG.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SG.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = SG.a ^ 0x43416E36EE96;
        if (((int)(NativeSupport.raw(64127, v350))) != 0) {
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
            v350 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v350);
            v31 = sub_46EF4360ED20(env, 64127, v51);
        }
        v314 = Cipher.getInstance(v31);
        v315 = (int)(((int)(v314 >>> 32)) >>> 32);
        v315 = 2;
        if (((int)(NativeSupport.raw(64128, v349))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v349 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v349);
            v36 = sub_46EF4360ED20(env, 64128, v54);
        }
        v316.m256i_i64[0] = v36;
        v316.m256i_i64[0] = SecretKeyFactory.getInstance(v316);
        v316.m256i_i32[2] = 8;
        v40 = new byte[8];
        v316.m256i_i64[1] = v40;
        if (v40 != 0) {
            v316.m256i_i64[2] = v40;
            v316.m256i_i32[6] = 0;
            v42 = HIBYTE(SG.a);
            v317 = (int)(((int)(v42 >>> 32)) >>> 32);
            v338 = (byte)v42;
            v317 = (byte)v42;
            if ((v316.m256i_i32[6] >= v40.length) || (v316.m256i_i32[6] < 0)) {
                // label LABEL_313:
                // goto LABEL_326;
            }
            NativeSupport.setByteArrayRegion(v40, v316.m256i_u32[6], 1, v317);
            while (1) {
                v316.m256i_i64[2] = v316.m256i_i64[1];
                v316.m256i_i32[6] = 1;
                v317 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v316.m256i_i64[1] == 0) {
                    break;
                }
                v58 = v316.m256i_i64[1].length;
                if ((v316.m256i_i32[6] >= v58) || (v316.m256i_i32[6] < 0)) {
                    // goto LABEL_313;
                }
                NativeSupport.setByteArrayRegion(v316.m256i_i64[1], v316.m256i_u32[6], 1, v317);
                if (0 >= 0xFF) {
                    v406 = *v316.m256i_i8;
                    *v316.m256i_i8 = v406;
                } else {
                    v56 = 0 + 1;
                }
                v316.m256i_i32[4] = ++v46;
                v316.m256i_i32[6] = 8;
                if (8 == 64) {
                    v316.m256i_i64[2] = new DESKeySpec();
                    if (v316.m256i_i64[2] != 0) {
                        *(v316.m256i_u64[2]) = *(v316.m256i_u64[1]);
                        v316.m256i_i64[1] = v316.m256i_i64[3];
                        v316.m256i_i64[2] = v316.m256i_i64[3];
                        v316.m256i_i64[3] = v316.m256i_i64[2];
                        if (v316.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v316.m256i_u64[3]);
                        if (v316.m256i_i64[0] == 0) {
                            break;
                        }
                        v316.m256i_i64[0] = v316.m256i_i64[0].generateSecret(v316.m256i_u64[1]);
                        v65 = new IvParameterSpec();
                        v316.m256i_i64[1] = v65;
                        if (v65 != 0) {
                            v316.m256i_i64[2] = v65;
                            v316.m256i_i32[6] = 8;
                            v316.m256i_i64[3] = new byte[8];
                            if (v316.m256i_i64[3] != 0) {
                                if (v316.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v316.m256i_u64[3]);
                                if (v314 == 0) {
                                    break;
                                }
                                v314.init(v315);
                                v314 = 4;
                                v72 = new String[(int)v314];
                                if (v72 != 0) {
                                    v314 = 0;
                                    if (((int)(NativeSupport.raw(64130, v348))) != 0) {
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
                                        v348 = v75.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v77 = NewGlobalRef(v348);
                                        v74 = sub_46EF4360ED20(env, 64130, v77);
                                    }
                                    v314 = sub_46EF4360F510(env, v74);
                                    // label LABEL_95:
                                    v320 = v56;
                                    v90 = (-1) + 1;
                                    v315 = (-1) + 1;
                                    v91 = (int)(((int)(v315 >>> 32)) >>> 32);
                                    v316.m256i_i32[2] = 16;
                                    v91 = (16 + (-1)) + 1;
                                    v316.m256i_i64[0] = v91;
                                    if (v74 == 0) {
                                        break;
                                    }
                                    v314 = v74.substring(v315);
                                    while (1) {
                                        v322 = v320;
                                        v336 = v314;
                                        v315 = -1;
                                        if (((int)(NativeSupport.raw(64133, v346))) != 0) {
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
                                            v346 = v103.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v105 = NewGlobalRef(v346);
                                            v102 = sub_46EF4360ED20(env, 64133, v105);
                                        }
                                        v316.m256i_i64[0] = v102;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.getBytes == 0) {
                                            break;
                                        }
                                        if (v314 == 0) {
                                            // goto LABEL_325;
                                        }
                                        v315 = v314.getBytes(v316);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v316.m256i_i64[0] = v315;
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v314 == 0) {
                                            // goto LABEL_325;
                                        }
                                        v315 = v314.doFinal(v316);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (SG.class == 0) {
                                            break;
                                        }
                                        if (SG.a == 0) {
                                            break;
                                        }
                                        v315 = SG.a(v315);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.intern == 0) {
                                            break;
                                        }
                                        if (v315 == 0) {
                                            // goto LABEL_325;
                                        }
                                        v315 = v315.intern();
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)v322) >= 0xFF) {
                                            v114 = v315;
                                        } else {
                                            v116 = v322 + 1;
                                        }
                                        v337 = v116;
                                        v316.m256i_i32[0] = 0;
                                        v316.m256i_i64[0] = v315;
                                        if (((int)v114) != 0) {
                                            if (v72 == 0) {
                                                // goto LABEL_325;
                                            }
                                            v72[0] = /*value unresolved*/ null;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v314 = v90 + 16;
                                            v315 = __PAIR64__((int)(v314 >>> 32), v336);
                                            if ((v90 + 16) < ((int)v336)) {
                                                v315 = v90 + 16;
                                                if (v74 == 0) {
                                                    // goto LABEL_325;
                                                }
                                                v314 = v74.charAt(v315);
                                                v138 = 0 + 1;
                                                v82 = v337 + 1;
                                                v85 = 0 + 1;
                                                if (((int)v337) == 255) {
                                                }
                                                // goto LABEL_95;
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(64132, v347))) != 0) {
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
                                                v347 = v128.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v130 = NewGlobalRef(v347);
                                                v119 = sub_46EF4360ED20(env, 64132, v130);
                                            }
                                            v314 = sub_46EF4360F510(env, v119);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                        } else {
                                            if (v72 == 0) {
                                                // goto LABEL_325;
                                            }
                                            v72[0] = /*value unresolved*/ null;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v314 = v90 + 16;
                                            v120 = v90 + 16;
                                            v315 = __PAIR64__((int)(v314 >>> 32), v336);
                                            if ((v90 + 16) >= ((int)v336)) {
                                                if (SG.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (SG.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                SG.b = v72;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (ConcurrentHashMap.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v145 = new ConcurrentHashMap();
                                                if (v145 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v145 == 0) {
                                                    // goto LABEL_325;
                                                }
                                                super.<init>();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (SG.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (SG.c == 0) {
                                                    // goto LABEL_4;
                                                }
                                                SG.c = v145;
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
                                                v316.m256i_i32[0] = 13;
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v152 == 0) {
                                                    // goto LABEL_325;
                                                }
                                                super.<init>(v316);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (SG.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (SG.g == 0) {
                                                    // goto LABEL_4;
                                                }
                                                SG.g = v152;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (((int)(NativeSupport.raw(64136, v345))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v158 = NativeSupport.newString(stack);
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.intern == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v345 = v158.intern();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v160 = NewGlobalRef(v345);
                                                    v157 = sub_46EF4360ED20(env, 64136, v160);
                                                }
                                                if (Cipher.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Cipher.getInstance == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v314 = Cipher.getInstance(v157);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v315 = (int)(((int)(v314 >>> 32)) >>> 32);
                                                v315 = 2;
                                                if (((int)(NativeSupport.raw(64137, v344))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v166 = NativeSupport.newString(&4522052);
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.intern == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v344 = v166.intern();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v168 = NewGlobalRef(v344);
                                                    v165 = sub_46EF4360ED20(env, 64137, v168);
                                                }
                                                v316.m256i_i64[0] = v165;
                                                if (SecretKeyFactory.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (SecretKeyFactory.getInstance == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v316.m256i_i64[0] = SecretKeyFactory.getInstance(v316);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v316.m256i_i32[2] = 8;
                                                v172 = new byte[8];
                                                v316.m256i_i64[1] = v172;
                                                if (v172 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v316.m256i_i64[2] = v172;
                                                v316.m256i_i32[6] = 0;
                                                v317 = __PAIR64__((int)(v42 >>> 32), v338);
                                                if ((v316.m256i_i32[6] >= v172.length) || (v316.m256i_i32[6] < 0)) {
                                                    // goto LABEL_313;
                                                }
                                                NativeSupport.setByteArrayRegion(v172, v316.m256i_u32[6], 1, v317);
                                                while (1) {
                                                    v316.m256i_i64[2] = v316.m256i_i64[1];
                                                    v321 = 1;
                                                    v316.m256i_i32[6] = 1;
                                                    v185 = ((long)(v30 << 8)) >> 56;
                                                    v317 = (int)(((int)(v185 >>> 32)) >>> 32);
                                                    v317 = (byte)v185;
                                                    if (v316.m256i_i64[1] == 0) {
                                                        // goto LABEL_325;
                                                    }
                                                    v188 = v316.m256i_i64[1].length;
                                                    if ((v316.m256i_i32[6] >= v188) || (v316.m256i_i32[6] < 0)) {
                                                        // goto LABEL_313;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v316.m256i_i64[1], v316.m256i_u32[6], 1, v317);
                                                    if (v337 >= 0xFF) {
                                                        v403 = *v316.m256i_i8;
                                                        *v316.m256i_i8 = v403;
                                                    } else {
                                                        v189 = v337 + 1;
                                                    }
                                                    v177 = v321 + 1;
                                                    v316.m256i_i32[4] = v321 + 1;
                                                    v316.m256i_i32[6] = 8;
                                                    v176 = 8 + 8;
                                                    v321 = v189;
                                                    if (v176 == 64) {
                                                        v316.m256i_i64[2] = new DESKeySpec();
                                                        if (v316.m256i_i64[2] != 0) {
                                                            *(v316.m256i_u64[2]) = *(v316.m256i_u64[1]);
                                                            v316.m256i_i64[1] = v316.m256i_i64[3];
                                                            v316.m256i_i64[2] = v316.m256i_i64[3];
                                                            v316.m256i_i64[3] = v316.m256i_i64[2];
                                                            if (v316.m256i_i64[2] == 0) {
                                                                // goto LABEL_325;
                                                            }
                                                            super.<init>(v316.m256i_u64[3]);
                                                            if (v316.m256i_i64[0] == 0) {
                                                                // goto LABEL_325;
                                                            }
                                                            v316.m256i_i64[0] = v316.m256i_i64[0].generateSecret(v316.m256i_u64[1]);
                                                            v199 = new IvParameterSpec();
                                                            v316.m256i_i64[1] = v199;
                                                            if (v199 != 0) {
                                                                v316.m256i_i64[2] = v199;
                                                                v316.m256i_i32[6] = 8;
                                                                v316.m256i_i64[3] = new byte[8];
                                                                if (v316.m256i_i64[3] != 0) {
                                                                    if (v316.m256i_i64[2] == 0) {
                                                                        // goto LABEL_325;
                                                                    }
                                                                    super.<init>(v316.m256i_u64[3]);
                                                                    if (v314 == 0) {
                                                                        // goto LABEL_325;
                                                                    }
                                                                    v314.init(v315);
                                                                    v314 = 2;
                                                                    v204 = new long[2];
                                                                    if (v204 != 0) {
                                                                        v314 = 0;
                                                                        if (((int)(NativeSupport.raw(64139, v343))) != 0) {
                                                                        } else {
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
                                                                            v343 = v207.intern();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v209 = NewGlobalRef(v343);
                                                                            v206 = sub_46EF4360ED20(env, 64139, v209);
                                                                        }
                                                                        v314 = sub_46EF4360F510(env, v206);
                                                                        v341 = v314;
                                                                        v315 = 0;
                                                                        v316.m256i_i32[0] = 8;
                                                                        while (1) {
                                                                            v339 = 0;
                                                                            v338 = 8;
                                                                            if (self.substring == 0) {
                                                                                break;
                                                                            }
                                                                            if (v206 == 0) {
                                                                                // goto LABEL_325;
                                                                            }
                                                                            v314 = v206.substring(v315);
                                                                            if (NativeSupport.hasException()) {
                                                                                break;
                                                                            }
                                                                            if (((int)(NativeSupport.raw(64141, v342))) != 0) {
                                                                            } else {
                                                                                __rdtsc();
                                                                                __rdtsc();
                                                                                __rdtsc();
                                                                                v221 = NativeSupport.newString(stack);
                                                                                if (self.intern == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v342 = v221.intern();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v223 = NewGlobalRef(v342);
                                                                                v220 = sub_46EF4360ED20(env, 64141, v223);
                                                                            }
                                                                            if (self.getBytes == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (v314 == 0) {
                                                                                // goto LABEL_325;
                                                                            }
                                                                            v314 = v314.getBytes(v220);
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v315 = v339;
                                                                            v316.m256i_i64[0] = v314;
                                                                            v316.m256i_i32[2] = 0;
                                                                            if (v314 == 0) {
                                                                                // goto LABEL_325;
                                                                            }
                                                                            if (v316.m256i_i32[2] >= v314.length) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[2] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v227 = GetPrimitiveArrayCritical(v314, 0);
                                                                            v316.m256i_i32[0] = *(v227 + v316.m256i_i32[2]);
                                                                            ReleasePrimitiveArrayCritical(v314, v227, 2);
                                                                            v316.m256i_i64[0] = ((long)v316.m256i_u32[0]) << 56;
                                                                            v316.m256i_i64[1] = v314;
                                                                            v316.m256i_i32[4] = 1;
                                                                            if (v316.m256i_i32[4] >= v314.length) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[4] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v229 = GetPrimitiveArrayCritical(v314, 0);
                                                                            v316.m256i_i32[2] = *(v229 + v316.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v314, v229, 2);
                                                                            v316.m256i_i64[2] = 2;
                                                                            v316.m256i_i64[0] = ((long)v316.m256i_u8[8]) << 48;
                                                                            v316.m256i_i64[1] = v314;
                                                                            if (v316.m256i_i32[4] >= v314.length) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[4] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v231 = GetPrimitiveArrayCritical(v314, 0);
                                                                            v316.m256i_i32[2] = *(v231 + v316.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v314, v231, 2);
                                                                            v316.m256i_i64[2] = 3;
                                                                            v316.m256i_i64[0] = ((long)v316.m256i_u8[8]) << 40;
                                                                            v316.m256i_i64[1] = v314;
                                                                            if (v316.m256i_i32[4] >= v314.length) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[4] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v233 = GetPrimitiveArrayCritical(v314, 0);
                                                                            v316.m256i_i32[2] = *(v233 + v316.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v314, v233, 2);
                                                                            v316.m256i_i64[2] = 4;
                                                                            v316.m256i_i64[0] = ((long)v316.m256i_u8[8]) << 32;
                                                                            v316.m256i_i64[1] = v314;
                                                                            if (v316.m256i_i32[4] >= v314.length) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[4] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v235 = GetPrimitiveArrayCritical(v314, 0);
                                                                            v316.m256i_i32[2] = *(v235 + v316.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v314, v235, 2);
                                                                            v316.m256i_i64[2] = 5;
                                                                            v316.m256i_i64[0] = (int)(v316.m256i_i32[2] << 24);
                                                                            v316.m256i_i64[1] = v314;
                                                                            if (v316.m256i_i32[4] >= v314.length) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[4] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v237 = GetPrimitiveArrayCritical(v314, 0);
                                                                            v316.m256i_i32[2] = *(v237 + v316.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v314, v237, 2);
                                                                            v316.m256i_i64[2] = 6;
                                                                            v316.m256i_i64[0] = v316.m256i_u8[8] << 16;
                                                                            v316.m256i_i64[1] = v314;
                                                                            if (v316.m256i_i32[4] >= v314.length) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[4] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v239 = GetPrimitiveArrayCritical(v314, 0);
                                                                            v316.m256i_i32[2] = *(v239 + v316.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v314, v239, 2);
                                                                            v316.m256i_i64[2] = 7;
                                                                            v316.m256i_i64[0] = (int)(v316.m256i_i16[4] << 8);
                                                                            v316.m256i_i64[1] = v314;
                                                                            if ((v316.m256i_i32[4] >= v314.length) || (v316.m256i_i32[4] < 0)) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v241 = GetPrimitiveArrayCritical(v314, 0);
                                                                            v316.m256i_i32[2] = *(v241 + v316.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v314, v241, 2);
                                                                            v316.m256i_i64[0] = v316.m256i_u8[8];
                                                                            v316.m256i_i64[1] = 0xFFFFFFFF;
                                                                            *(v316.m256i_u64[1]) = *v316.m256i_i8;
                                                                            v316.m256i_i64[0] = v316.m256i_i64[2];
                                                                            v316.m256i_i32[2] = 8;
                                                                            v243 = new byte[8];
                                                                            v316.m256i_i64[1] = v243;
                                                                            if (v243 == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v316.m256i_i64[2] = v243;
                                                                            v316.m256i_i32[6] = 0;
                                                                            v317 = (int)(SHIBYTE(v316.m256i_u64[1]));
                                                                            if (v316.m256i_i32[6] >= v243.length) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v243, v316.m256i_u32[6], 1, v317, String.class);
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            v316.m256i_i32[6] = 1;
                                                                            v317 = (int)(SBYTE6(v316.m256i_u64[1]));
                                                                            v247 = v316.m256i_i64[1].length;
                                                                            if (v316.m256i_i32[6] >= v247) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v316.m256i_i64[1], v316.m256i_u32[6], 1, v317);
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            v316.m256i_i32[6] = 2;
                                                                            v317 = (int)(SBYTE5(v316.m256i_u64[1]));
                                                                            v249 = v316.m256i_i64[1].length;
                                                                            if (v316.m256i_i32[6] >= v249) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v316.m256i_i64[1], v316.m256i_u32[6], 1, v317);
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            v316.m256i_i32[6] = 3;
                                                                            v251 = (int)(v316.m256i_u64[1] >>> 32);
                                                                            v251 = SBYTE4(v316.m256i_u64[1]);
                                                                            v252 = v316.m256i_i64[1].length;
                                                                            if (v316.m256i_i32[6] >= v252) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v316.m256i_i64[1], v316.m256i_u32[6], 1, v251);
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            v316.m256i_i32[6] = 4;
                                                                            v254 = v316.m256i_u64[1] >> 24;
                                                                            v254 = SBYTE3(v316.m256i_u64[1]);
                                                                            v255 = v316.m256i_i64[1].length;
                                                                            if (v316.m256i_i32[6] >= v255) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v316.m256i_i64[1], v316.m256i_u32[6], 1, v254);
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            v316.m256i_i32[6] = 5;
                                                                            v257 = v316.m256i_u64[1] >> 16;
                                                                            v257 = SBYTE2(v316.m256i_u64[1]);
                                                                            v258 = v316.m256i_i64[1].length;
                                                                            if (v316.m256i_i32[6] >= v258) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v316.m256i_i64[1], v316.m256i_u32[6], 1, v257);
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            v316.m256i_i32[6] = 6;
                                                                            v260 = v316.m256i_u64[1] >> 8;
                                                                            v260 = SBYTE1(v316.m256i_u64[1]);
                                                                            v261 = v316.m256i_i64[1].length;
                                                                            if (v316.m256i_i32[6] >= v261) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v316.m256i_i64[1], v316.m256i_u32[6], 1, v260);
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            v316.m256i_i32[6] = 7;
                                                                            v317 = (int)(((int)(v316.m256i_u64[1] >>> 32)) >>> 32);
                                                                            v317 = (byte)v316.m256i_u64[1];
                                                                            v263 = v316.m256i_i64[1].length;
                                                                            if ((v316.m256i_i32[6] >= v263) || (v316.m256i_i32[6] < 0)) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v316.m256i_i64[1], v316.m256i_u32[6], 1, v317);
                                                                            v316.m256i_i64[1] = v314;
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            if (Cipher.class == 0) {
                                                                                break;
                                                                            }
                                                                            if (self.doFinal == 0) {
                                                                                break;
                                                                            }
                                                                            if (v316.m256i_i64[1] == 0) {
                                                                                // goto LABEL_325;
                                                                            }
                                                                            v316.m256i_i64[1] = v316.m256i_i64[1].doFinal(v316.m256i_u64[2]);
                                                                            if (NativeSupport.hasException()) {
                                                                                break;
                                                                            }
                                                                            v316.m256i_i32[4] = 0;
                                                                            if (v316.m256i_i64[1] == 0) {
                                                                                // goto LABEL_325;
                                                                            }
                                                                            v267 = v316.m256i_i64[1].length;
                                                                            if (v316.m256i_i32[4] >= v267) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[4] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v268 = GetPrimitiveArrayCritical(v316.m256i_i64[1], 0);
                                                                            v316.m256i_i32[2] = *(v268 + v316.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v316.m256i_i64[1], v268, 2);
                                                                            v316.m256i_i64[1] = ((long)v316.m256i_u32[2]) << 56;
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            v316.m256i_i32[6] = 1;
                                                                            v269 = v316.m256i_i64[1].length;
                                                                            if (v316.m256i_i32[6] >= v269) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v270 = GetPrimitiveArrayCritical(v316.m256i_i64[1], 0);
                                                                            v316.m256i_i32[4] = *(v270 + v316.m256i_i32[6]);
                                                                            ReleasePrimitiveArrayCritical(v316.m256i_i64[1], v270, 2);
                                                                            v316.m256i_i64[3] = 2;
                                                                            v316.m256i_i64[1] = ((long)v316.m256i_u8[16]) << 48;
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            v271 = v316.m256i_i64[1].length;
                                                                            if (v316.m256i_i32[6] >= v271) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v272 = GetPrimitiveArrayCritical(v316.m256i_i64[1], 0);
                                                                            v316.m256i_i32[4] = *(v272 + v316.m256i_i32[6]);
                                                                            ReleasePrimitiveArrayCritical(v316.m256i_i64[1], v272, 2);
                                                                            v316.m256i_i64[3] = 3;
                                                                            v316.m256i_i64[1] = ((long)v316.m256i_u8[16]) << 40;
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            v273 = v316.m256i_i64[1].length;
                                                                            if (v316.m256i_i32[6] >= v273) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v274 = GetPrimitiveArrayCritical(v316.m256i_i64[1], 0);
                                                                            v316.m256i_i32[4] = *(v274 + v316.m256i_i32[6]);
                                                                            ReleasePrimitiveArrayCritical(v316.m256i_i64[1], v274, 2);
                                                                            v316.m256i_i64[3] = 4;
                                                                            v316.m256i_i64[1] = ((long)v316.m256i_u8[16]) << 32;
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            v275 = v316.m256i_i64[1].length;
                                                                            if (v316.m256i_i32[6] >= v275) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v276 = GetPrimitiveArrayCritical(v316.m256i_i64[1], 0);
                                                                            v316.m256i_i32[4] = *(v276 + v316.m256i_i32[6]);
                                                                            ReleasePrimitiveArrayCritical(v316.m256i_i64[1], v276, 2);
                                                                            v316.m256i_i64[3] = 5;
                                                                            v316.m256i_i64[1] = (int)(v316.m256i_i32[4] << 24);
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            v277 = v316.m256i_i64[1].length;
                                                                            if (v316.m256i_i32[6] >= v277) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v278 = GetPrimitiveArrayCritical(v316.m256i_i64[1], 0);
                                                                            v316.m256i_i32[4] = *(v278 + v316.m256i_i32[6]);
                                                                            ReleasePrimitiveArrayCritical(v316.m256i_i64[1], v278, 2);
                                                                            v316.m256i_i64[3] = 6;
                                                                            v316.m256i_i64[1] = v316.m256i_u8[16] << 16;
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            v279 = v316.m256i_i64[1].length;
                                                                            if (v316.m256i_i32[6] >= v279) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v280 = GetPrimitiveArrayCritical(v316.m256i_i64[1], 0);
                                                                            v316.m256i_i32[4] = *(v280 + v316.m256i_i32[6]);
                                                                            ReleasePrimitiveArrayCritical(v316.m256i_i64[1], v280, 2);
                                                                            v316.m256i_i64[3] = 7;
                                                                            v316.m256i_i64[1] = (int)(v316.m256i_i16[8] << 8);
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            v281 = v316.m256i_i64[1].length;
                                                                            if ((v316.m256i_i32[6] >= v281) || (v316.m256i_i32[6] < 0)) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v282 = GetPrimitiveArrayCritical(v316.m256i_i64[1], 0);
                                                                            v316.m256i_i32[4] = *(v282 + v316.m256i_i32[6]);
                                                                            ReleasePrimitiveArrayCritical(v316.m256i_i64[1], v282, 2);
                                                                            v316.m256i_i64[3] = 255;
                                                                            v316.m256i_i64[1] = v316.m256i_u8[16];
                                                                            *(v316.m256i_u64[1]) = *v316.m256i_i8;
                                                                            v316.m256i_i64[0] = v316.m256i_i64[2];
                                                                            if (v321 < 0xFF) {
                                                                                v290 = v321 + 1;
        }
                                                                            if (v204 == 0) {
                                                                                // goto LABEL_325;
                                                                            }
                                                                            if ((((int)v315) >= v204.length) || (((int)v315) < 0)) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            SetLongArrayRegion(v204, (int)v315, 1, v316.m256i_i64[0], Cipher.class);
                                                                            v314 = v338;
                                                                            v315 = v341;
                                                                            if (((int)v338) >= ((int)v341)) {
                                                                                SG.e = v204;
                                                                                v307 = new ConcurrentHashMap();
                                                                                if (v307 != 0) {
                                                                                    if (v307 == 0) {
                                                                                        // goto LABEL_325;
                                                                                    }
                                                                                    super.<init>();
                                                                                    SG.f = v307;
                                                                                }
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (0 == 255) {
                                                                            } else {
                                                                                v211 = 0 + 1;
                                                                            }
                                                                            v315 = v338;
                                                                            v298 = v338 + 8;
                                                                            v316.m256i_i32[0] = v338 + 8;
                                                                            v216 = v339 + 1;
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
                                            v315 = v120;
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.charAt == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (v74 == 0) {
                                                // goto LABEL_325;
                                            }
                                            v314 = v74.charAt(v315);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)v314) == 255) {
                                            } else {
                                                v127 = v314 + 1;
                                            }
                                        }
                                        v320 = v127;
                                        v132 = v206 + 1;
                                        v315 = v132;
                                        v133 = (int)(((int)(v315 >>> 32)) >>> 32);
                                        v316.m256i_i32[2] = v314;
                                        v133 = v314 + v132;
                                        v316.m256i_i64[0] = v133;
                                        if (v74 == 0) {
                                            // goto LABEL_325;
                                        }
                                        v314 = v74.substring(v315);
                                        v95 = 0 + 1;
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
            // label LABEL_325:
            // label LABEL_326:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
