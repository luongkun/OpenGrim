package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/t6
public class t6 {

    private ex c; // La/ex;
    private Map B; // Ljava/util/Map;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] d; // [Ljava/lang/String;

    public t6(ex arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef4050a980  ((Ljava/lang/Object;La/Lf;La/Priority;)Z)
    // lift confidence: low
    public boolean C(Object arg0, Lf arg1, Priority arg2) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            long v30;
            long v31;
            long v37;
            long v38;
            long v42;
            long v44;
            long v48;
            long v54;
            long v55;
            long v60;
            long v61;
            long v63;
            long v66;
            long v74;
            long v78;
            long v84;
            long v87;
            long v89;
            long v95;
            long v97;
            long v102;
            long v103;
            long v107;
            long v109;
            long v110;
            long v112;
            long v115;
            long v117;
            long v123;
            long v128;
            long v134;
            long v137;
            long v139;
            long v145;
            long v147;
            long v151;
            long v152;
            long v158;
            long v159;
            long v163;
            long v165;
            long v166;
            byte v167;
            long v169;
            long v172;
            long v176;
            long v178;
            long v184;
            long v185;
            long v190;
            long v192;
            long v195;
            long v196;
            long v198;
            long v200;
            long v205;
            long v206;
            long v210;
            long v211;
            long v214;
            long v216;
            long v223;
            long v228;
            long v237;
            long v239;
            long v245;
            long v247;
            long v252;
            long v253;
            long v257;
            long v262;
            long v265;
            long v267;
            long v270;
            long v275;
            long v281;
            long v287;
            long v290;
            long v292;
            long v298;
            long v300;
            long v302;
            long v309;
            long v311;
            long v315;
            long v320;
            long v323;
            long v325;
            long v331;
            long v334;
            long v336;
            long v342;
            long v348;
            long v349;
            long v355;
            long v356;
            long v360;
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
            long v410;
            long v412;
            long v414;
            long v421;
            long v429;
            long v444;
            long v446;
            long v450;
            long v452;
            long v456;
            long v461;
            long v462;
            long v467;
            long v469;
            long v472;
            long v476;
            long v484;
            long v490;
            long v496;
            long v499;
            long v501;
            long v507;
            long v509;
            long v511;
            long v517;
            long v519;
            long v521;
            long v524;
            long v526;
            long v529;
            long v531;
            long v537;
            long v541;
            long v542;
            long v548;
            long v549;
            long v553;
            long v555;
            long v556;
            byte v558;
            long v560;
            long v567;
            long v569;
            long v575;
            long v576;
            long v581;
            long v583;
            long v586;
            long v588;
            long v594;
            long v595;
            long v597;
            long v598;
            long v603;
            long v606;
            long v611;
            long v612;
            long v616;
            long v618;
            long v620;
            long v627;
            long v632;
            long v641;
            long v643;
            long v649;
            long v652;
            long v654;
            long v659;
            long v663;
            long v666;
            long v667;
            long v673;
            long v674;
            long v677;
            long v678;
            long v681;
            long v682;
            long v683;
            long v685;

        v12 = t6.a ^ 0xD57D6ECEE17;
        if (((int)(NativeSupport.raw(19533, v673))) == 0) {
            v63 = Object.lookup();
            v66 = new Class[3];
            v66[0] = MethodHandles.Lookup.class;
            v66[1] = String.class;
            v66[2] = MethodType.class;
            v74 = MethodType.methodType();
            v682 = v63.findStatic();
            return false;
            v78 = new Class[2];
            v84 = GetStaticObjectField(Long.class);
            v78[0] = v84;
            v78[1] = Long.TYPE;
            v87 = MethodType.methodType();
            v89 = new Object[3];
            v89[0] = v63;
            v89[1] = "\u00c5";
            v89[2] = v87;
            v673 = InternalUtil.invokeMethodHandle();
            v673 = InternalUtil.spreadOf();
            v95 = NewGlobalRef(v673);
            v673 = sub_46EF4360ED20(a1, 19533, v95);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        if (v24 == 0) {
            return false;
        }
        if (arg2 == 0) {
            if (((int)(NativeSupport.raw(19537, v673))) == 0) {
                v115 = Object.lookup();
                return false;
                v117 = new Class[3];
                v117[0] = MethodHandles.Lookup.class;
                v117[1] = String.class;
                v117[2] = MethodType.class;
                v123 = MethodType.methodType();
                return false;
                v682 = v115.findStatic();
                return false;
                v128 = new Class[2];
                v134 = GetStaticObjectField(Long.class);
                v128[0] = v134;
                v128[1] = Long.TYPE;
                v137 = MethodType.methodType();
                v139 = new Object[3];
                v139[0] = v115;
                v139[1] = "\u00f0";
                v139[2] = v137;
                v673 = InternalUtil.invokeMethodHandle();
                v673 = InternalUtil.spreadOf();
                v145 = NewGlobalRef(v673);
                v673 = sub_46EF4360ED20(a1, 19537, v145);
            }
            v97 = new Object[2];
            v102 = Long.valueOf();
            v97[0] = v102;
            v103 = Long.valueOf();
            v97[1] = v103;
            v107 = InternalUtil.invokeSpread();
        }
        if (self == 0) {
            v109 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_132;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_98:
                v110 = NativeSupport.exceptionOccurred();
                v112 = env;
                if (Pl.class == 0) {
                    // goto LABEL_554;
                }
                if ((NativeSupport.raw(a1, v110, Pl.class)) == 0) {
                    if ((v110 instanceof Pl) == 0) {
                        // goto LABEL_582;
                    }
                    // goto LABEL_177;
                }
                // goto LABEL_135;
            }
        }
        if (t6.class == 0) {
            // goto LABEL_131;
        }
        if (self.B == 0) {
            // goto LABEL_131;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_98;
        }
        if (Map.class == 0) {
            // goto LABEL_131;
        }
        if (self.containsKey == 0) {
            // goto LABEL_131;
        }
        if (self.B == 0) {
            v109 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_131:
            v147 = NativeSupport.exceptionOccurred();
            // goto LABEL_133;
            // label LABEL_132:
            v147 = NativeSupport.raw(a1);
            // label LABEL_133:
            v112 = env;
            if (Pl.class == 0) {
                // goto LABEL_554;
            }
            if ((NativeSupport.raw(a1, v147, Pl.class)) == 0) {
                v167 = v147 instanceof Pl;
                // goto LABEL_176;
            }
            // label LABEL_135:
            if (((int)(NativeSupport.raw(19539, v673))) != 0) {
                // goto LABEL_136;
            }
            // label LABEL_152:
            v166 = NativeSupport.exceptionOccurred();
            // label LABEL_174:
            v198 = env;
            if (Pl.class == 0) {
                // goto LABEL_581;
            }
            v167 = NativeSupport.raw(a1, v166, Pl.class);
            // label LABEL_176:
            if (v167 == 0) {
                // goto LABEL_582;
            }
            // label LABEL_177:
            // label LABEL_178:
            if (((int)(NativeSupport.raw(19546, v673))) == 0) {
                v214 = Object.lookup();
                return false;
                v216 = new Class[3];
                v216[0] = MethodHandles.Lookup.class;
                v216[1] = String.class;
                v216[2] = MethodType.class;
                v223 = MethodType.methodType();
                return false;
                v214.findStatic();
                return false;
                v228 = new Class[3];
                v228[0] = Object.class;
                v228[1] = Long.TYPE;
                v228[2] = Long.TYPE;
                v237 = MethodType.methodType();
                v239 = new Object[3];
                v239[0] = v214;
                v239[1] = "\u00c5";
                v239[2] = v237;
                v673 = InternalUtil.invokeMethodHandle();
                v673 = InternalUtil.spreadOf();
                v245 = NewGlobalRef(v673);
                v673 = sub_46EF4360ED20(a1, 19546, v245);
            }
            v200 = new Object[3];
            v200[0] = v166;
            v205 = Long.valueOf();
            v200[1] = v205;
            v206 = Long.valueOf();
            v200[2] = v206;
            v210 = InternalUtil.invokeSpread();
            if (v210 != 0) {
                // label LABEL_189:
                v211 = env;
                // label LABEL_583:
                NativeSupport.raw(a1);
                return false;
            }
            // label LABEL_293:
            return false;
            v151 = env;
            if (Class.class == 0) {
                // goto LABEL_173;
            }
            v169 = NativeSupport.raw(a1, 3, Class.class, 0);
            v151 = env;
            // label LABEL_173:
            v166 = NativeSupport.raw(a1);
            // goto LABEL_174;
            NativeSupport.raw(a1, v169, 2, v172);
            if (methodType == 0) {
                // goto LABEL_152;
            }
            v176 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_152;
            }
            // goto LABEL_152;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_152;
            }
            v178 = env;
            if (self.findStatic == 0) {
                v166 = NativeSupport.raw(a1);
                // goto LABEL_174;
            }
            v659 = NativeSupport.raw(a1, "a");
            v165.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_152;
            }
            if (Pl.class == 0) {
                // label LABEL_542:
                NativeSupport.exceptionOccurred();
                // label LABEL_555:
                // goto LABEL_582;
            }
            v184 = env;
            v185 = NativeSupport.raw(a1, 3, Class.class, 0, v659, v176, MethodHandles.Lookup.class);
            v184 = env;
            NativeSupport.raw(a1, v185, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_172:
                v196 = NativeSupport.exceptionOccurred();
                // goto LABEL_307;
            }
            v190 = env;
            if (Long.TYPE == 0) {
                v196 = NativeSupport.raw(a1);
                // goto LABEL_307;
            }
            v192 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v185[1] = v192;
            v185[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_172;
            }
            v195 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_172;
            }
            v184 = env;
            v336 = NativeSupport.raw(a1, 3, Object.class, 0, v185);
            v336[0] = v165;
            v336[1] = "\u00c5";
            v336[2] = v195;
            v673 = InternalUtil.invokeMethodHandle();
            v673 = InternalUtil.spreadOf();
            v342 = NewGlobalRef(v673);
            v673 = sub_46EF4360ED20(a1, 19539, v342);
            // label LABEL_136:
            v151 = env;
            v152 = NativeSupport.raw(a1, 3, Object.class, 0);
            v152[0] = v210;
            v158 = Long.valueOf();
            v152[1] = v158;
            v159 = Long.valueOf();
            v152[2] = v159;
            v163 = InternalUtil.invokeSpread();
            if (v163 != 0) {
                Throw();
            } else {
                v334 = env;
                if (NullPointerException.class == 0) {
                    v166 = NativeSupport.raw(a1);
                    // goto LABEL_174;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_152;
            // goto LABEL_173;
            // goto LABEL_172;
            v196 = NativeSupport.raw(a1);
            // label LABEL_307:
            if ((v196 instanceof Pl) != 0) {
                // goto LABEL_178;
            }
            // goto LABEL_616;
        }
        v674 = v196.containsKey(&0x9852D9E6D20E2336);
        if (NativeSupport.hasException()) {
            // goto LABEL_98;
        }
        if (((int)v674) != 0) {
            if (self == 0) {
                v262 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_461;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_234;
                }
            }
            if (t6.class == 0) {
                // goto LABEL_234;
            }
            if (self.c == 0) {
                // goto LABEL_234;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_234;
            }
            if (((int)(NativeSupport.raw(19541, v673))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_234;
                }
                if (lookup == 0) {
                    // goto LABEL_234;
                }
                v300 = Object.lookup();
                // goto LABEL_234;
                v30 = env;
                if (Class.class == 0) {
                    // goto LABEL_462;
                }
                v302 = NativeSupport.raw(a1, 3, Class.class, 0);
                v30 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_462;
                }
                NativeSupport.raw(a1, v302, 0, MethodHandles.Lookup.class);
                v30 = env;
                if (String.class == 0) {
                    // goto LABEL_462;
                }
                NativeSupport.raw(a1, v302, 1, String.class);
                v30 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_462;
                }
                NativeSupport.raw(a1, v302, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_234;
                }
                v309 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_234;
                }
                // goto LABEL_234;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_234;
                }
                v311 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_463;
                }
                v663 = NativeSupport.raw(a1, "a");
                v300.findStatic();
                // goto LABEL_234;
                v30 = env;
                if (Class.class == 0) {
                    // goto LABEL_462;
                }
                v315 = NativeSupport.raw(a1, 2, Class.class, 0, v663, v309, MethodHandles.Lookup.class);
                if (Long.class == 0) {
                    // goto LABEL_234;
                }
                v262 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_461;
                }
                v320 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v315[0] = v320;
                v315[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_234;
                }
                v323 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_234;
                }
                v30 = env;
                if (Object.class == 0) {
                    // goto LABEL_462;
                }
                v325 = NativeSupport.raw(a1, 3, Object.class, 0, v315);
                v325[0] = v300;
                v325[1] = "\u00f0";
                v325[2] = v323;
                if (InternalUtil.class == 0) {
                    // goto LABEL_234;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_234;
                }
                v673 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_234;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_234;
                }
                v673 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_234;
                }
                v331 = NewGlobalRef(v673);
                v673 = sub_46EF4360ED20(a1, 19541, v331);
            }
            v30 = env;
            if (Object.class == 0) {
                // goto LABEL_462;
            }
            v31 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_234;
            }
            if (Long.class == 0) {
                // goto LABEL_234;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_234;
            }
            v37 = Long.valueOf();
            v31[0] = v37;
            if (NativeSupport.hasException()) {
                // goto LABEL_234;
            }
            v38 = Long.valueOf();
            v31[1] = v38;
            if (NativeSupport.hasException()) {
                // goto LABEL_234;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_234;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_234;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_234;
            }
            v42 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_234;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_234;
            }
            v677 = 1;
            if (((int)(NativeSupport.raw(19544, v673))) != 0) {
                // goto LABEL_43;
            }
            // label LABEL_234:
            v61 = NativeSupport.exceptionOccurred();
            // goto LABEL_235;
            v30 = env;
            if (Class.class == 0) {
                // goto LABEL_462;
            }
            v469 = NativeSupport.raw(a1, 3, Class.class, 0);
            v30 = env;
            // label LABEL_462:
            v61 = NativeSupport.raw(a1);
            // goto LABEL_235;
            NativeSupport.raw(a1, v469, 2, v472);
            if (methodType == 0) {
                // goto LABEL_234;
            }
            v476 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_234;
            }
            // goto LABEL_234;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_234;
            }
            v311 = env;
            NativeSupport.raw(a1, "a");
            v467.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_234;
            }
            if (Void.class == 0) {
                // goto LABEL_234;
            }
            v262 = env;
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v30 = env;
            if (Class.class == 0) {
                // goto LABEL_462;
            }
            v484 = NativeSupport.raw(a1, 7, Class.class, 0);
            v30 = env;
            if (Object.class == 0) {
                // goto LABEL_462;
            }
            NativeSupport.raw(a1, v484, 0, Object.class);
            v484[1] = Object.class;
            v484[2] = Object.class;
            if (Boolean.class == 0) {
                // goto LABEL_234;
            }
            v262 = env;
            v490 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v484[3] = v490;
            v30 = env;
            if (Object.class == 0) {
                // goto LABEL_462;
            }
            NativeSupport.raw(a1, v484, 4, Object.class);
            if (Long.class == 0) {
                // goto LABEL_234;
            }
            v262 = env;
            v496 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v484[5] = v496;
            v484[6] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_234;
            }
            v499 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_234;
            }
            v30 = env;
            v501 = NativeSupport.raw(a1, 3, Object.class, 0, v484, v476);
            v501[0] = v467;
            v501[1] = "C";
            v501[2] = v499;
            v673 = InternalUtil.invokeMethodHandle();
            v673 = InternalUtil.spreadOf();
            v507 = NewGlobalRef(v673);
            v673 = sub_46EF4360ED20(a1, 19544, v507);
            // label LABEL_43:
            v30 = env;
            v44 = NativeSupport.raw(a1, 7, Object.class, 0, v31);
            v44[0] = self.c;
            v44[1] = arg0;
            v44[2] = v42;
            v48 = Boolean.valueOf();
            v44[3] = v48;
            v44[4] = v107;
            v54 = Long.valueOf();
            v44[5] = v54;
            v55 = Long.valueOf();
            v44[6] = v55;
            InternalUtil.invokeSpread();
            v60 = env;
            if (NativeSupport.hasException()) {
                v61 = NativeSupport.raw(a1);
                // goto LABEL_235;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                return false;
            }
            // goto LABEL_234;
            // goto LABEL_462;
            // goto LABEL_234;
            // goto LABEL_462;
            // label LABEL_461:
            v61 = NativeSupport.raw(a1);
            // goto LABEL_235;
            // label LABEL_463:
            v61 = NativeSupport.raw(a1);
            // label LABEL_235:
            v198 = env;
            if ((NativeSupport.raw(a1, v61, Pl.class)) == 0) {
                // goto LABEL_582;
            }
            // goto LABEL_177;
            // goto LABEL_581;
        }
        if (((int)(NativeSupport.raw(19548, v673))) == 0) {
            v265 = Object.lookup();
            return false;
            v267 = new Class[3];
            v270 = env;
            NativeSupport.raw(a1, v267, 0, MethodHandles.Lookup.class);
            v267[1] = String.class;
            v267[2] = MethodType.class;
            v275 = MethodType.methodType();
            v683 = v265.findStatic();
            return false;
            v281 = new Class[2];
            v287 = GetStaticObjectField(Long.class);
            v281[0] = v287;
            v281[1] = Long.TYPE;
            v290 = MethodType.methodType();
            v292 = new Object[3];
            v292[0] = v265;
            v292[1] = "\u00c5";
            v292[2] = v290;
            v673 = InternalUtil.invokeMethodHandle();
            v673 = InternalUtil.spreadOf();
            v298 = NewGlobalRef(v673);
            v673 = sub_46EF4360ED20(a1, 19548, v298);
        }
        v247 = new Object[2];
        v252 = Long.valueOf();
        v247[0] = v252;
        v253 = Long.valueOf();
        v247[1] = v253;
        v257 = InternalUtil.invokeSpread();
        v678 = 0;
        v678 = new CEb[0];
        if (v678 == 0) {
            return false;
        }
        if (v257 == 0) {
            // goto LABEL_579;
        }
        v674 = v257.M(arg0);
        if (v674 == 0) {
            return false;
        }
        if (((int)(NativeSupport.raw(19554, v673))) != 0) {
            // goto LABEL_316;
        }
        if (Object.class == 0) {
            // goto LABEL_467;
        }
        if (lookup == 0) {
            // goto LABEL_467;
        }
        v682 = Object.lookup();
        // goto LABEL_467;
        v348 = env;
        if (Class.class == 0) {
            // goto LABEL_492;
        }
        v511 = NativeSupport.raw(a1, 3, Class.class, 0);
        v348 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_492;
        }
        NativeSupport.raw(a1, v511, 0, MethodHandles.Lookup.class);
        v348 = env;
        if (String.class == 0) {
            // goto LABEL_492;
        }
        NativeSupport.raw(a1, v511, 1, String.class);
        v348 = env;
        if (MethodType.class == 0) {
            // goto LABEL_492;
        }
        NativeSupport.raw(a1, v511, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_467;
        }
        v517 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_467;
        }
        // goto LABEL_467;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_467;
        }
        v519 = env;
        if (self.findStatic == 0) {
            v509 = NativeSupport.raw(a1);
            // goto LABEL_493;
        }
        v666 = NativeSupport.raw(a1, "a");
        v685 = v682.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_467;
        }
        if (L1.class == 0) {
            // goto LABEL_467;
        }
        v348 = env;
        if (Class.class == 0) {
            // goto LABEL_492;
        }
        v521 = NativeSupport.raw(a1, 2, Class.class, 0, v666, v517, MethodHandles.Lookup.class);
        if (Long.class == 0) {
            // label LABEL_467:
            v509 = NativeSupport.exceptionOccurred();
            // goto LABEL_493;
        }
        v524 = env;
        if (Long.TYPE == 0) {
            v509 = NativeSupport.raw(a1);
            // label LABEL_493:
            v198 = env;
            if (Pl.class == 0) {
                // goto LABEL_581;
            }
            if ((NativeSupport.raw(a1, v509, Pl.class)) == 0) {
                // label LABEL_582:
                v211 = env;
                // goto LABEL_583;
            }
            // label LABEL_495:
            if (((int)(NativeSupport.raw(19558, v673))) != 0) {
                // goto LABEL_496;
            }
            if (Object.class == 0) {
                // goto LABEL_564;
            }
            if (lookup == 0) {
                // goto LABEL_564;
            }
            v555 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_512;
            }
            // goto LABEL_564;
            v541 = env;
            if (Class.class == 0) {
                // goto LABEL_543;
            }
            v560 = NativeSupport.raw(a1, 3, Class.class, 0);
            v541 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_543;
            }
            NativeSupport.raw(a1, v560, 0, MethodHandles.Lookup.class);
            v541 = env;
            if (String.class == 0) {
                // goto LABEL_543;
            }
            NativeSupport.raw(a1, v560, 1, String.class);
            v541 = env;
            if (MethodType.class == 0) {
                // goto LABEL_543;
            }
            NativeSupport.raw(a1, v560, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_564;
            }
            v567 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_512;
            }
            // label LABEL_564:
            v595 = NativeSupport.exceptionOccurred();
            // goto LABEL_565;
            v569 = env;
            if (self.findStatic == 0) {
                v595 = NativeSupport.raw(a1);
                // goto LABEL_565;
            }
            v667 = NativeSupport.raw(a1, "a");
            v555.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_512;
            }
            v575 = env;
            v576 = NativeSupport.raw(a1, 3, Class.class, 0, v667, v567, MethodType.class);
            v575 = env;
            NativeSupport.raw(a1, v576, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_541;
            }
            v581 = env;
            if (Long.TYPE == 0) {
                v594 = NativeSupport.raw(a1);
                // label LABEL_614:
                if ((v594 instanceof Pl) != 0) {
                    // label LABEL_568:
                    if (((int)(NativeSupport.raw(19560, v673))) == 0) {
                        v618 = Object.lookup();
                        return false;
                        v620 = new Class[3];
                        v620[0] = MethodHandles.Lookup.class;
                        v620[1] = String.class;
                        v620[2] = MethodType.class;
                        v627 = MethodType.methodType();
                        return false;
                        v618.findStatic();
                        return false;
                        v632 = new Class[3];
                        v632[0] = Object.class;
                        v632[1] = Long.TYPE;
                        v632[2] = Long.TYPE;
                        v641 = MethodType.methodType();
                        v643 = new Object[3];
                        v643[0] = v618;
                        v643[1] = "\u00c5";
                        v643[2] = v641;
                        v673 = InternalUtil.invokeMethodHandle();
                        v673 = InternalUtil.spreadOf();
                        v649 = NewGlobalRef(v673);
                        v673 = sub_46EF4360ED20(a1, 19560, v649);
                    }
                    v606 = new Object[3];
                    v606[0] = v594;
                    v611 = Long.valueOf();
                    v606[1] = v611;
                    v612 = Long.valueOf();
                    v606[2] = v612;
                    v616 = InternalUtil.invokeSpread();
                    if (v616 != 0) {
                        // goto LABEL_189;
                    }
                    // goto LABEL_579;
                }
                // label LABEL_616:
                v211 = env;
                // goto LABEL_583;
            }
            v583 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v576[1] = v583;
            v576[2] = Long.TYPE;
            // label LABEL_541:
            // goto LABEL_614;
            v575 = env;
            v588 = NativeSupport.raw(a1, 3, Object.class, 0, v576);
            v588[0] = v555;
            v588[1] = "\u00c5";
            v588[2] = v586;
            v673 = InternalUtil.invokeMethodHandle();
            v673 = InternalUtil.spreadOf();
            v652 = NewGlobalRef(v673);
            v673 = sub_46EF4360ED20(a1, 19558, v652);
            // label LABEL_496:
            v541 = env;
            v542 = NativeSupport.raw(a1, 3, Object.class, 0);
            v542[0] = v616;
            v548 = Long.valueOf();
            v542[1] = v548;
            v549 = Long.valueOf();
            v542[2] = v549;
            v553 = InternalUtil.invokeSpread();
            if (v553 != 0) {
                Throw();
            } else {
                v603 = env;
                if (NullPointerException.class == 0) {
                    v595 = NativeSupport.raw(a1);
                    // goto LABEL_565;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_564;
            // label LABEL_543:
            v595 = NativeSupport.raw(a1);
            // label LABEL_565:
            v198 = env;
            if (Pl.class == 0) {
                // goto LABEL_581;
            }
            if ((NativeSupport.raw(a1, v595, Pl.class)) != 0) {
                // label LABEL_567:
                // goto LABEL_568;
            }
            // goto LABEL_582;
            // goto LABEL_541;
            v594 = NativeSupport.raw(a1);
            // goto LABEL_614;
            // goto LABEL_542;
        }
        v526 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v521[0] = v526;
        v521[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_467;
        }
        v529 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_467;
        }
        v348 = env;
        if (Object.class == 0) {
            // goto LABEL_492;
        }
        v531 = NativeSupport.raw(a1, 3, Object.class, 0, v521);
        v531[0] = v682;
        v531[1] = "\u00c5";
        v531[2] = v529;
        if (InternalUtil.class == 0) {
            // goto LABEL_467;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_467;
        }
        v673 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_467;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_467;
        }
        v673 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_467;
        }
        v537 = NewGlobalRef(v673);
        v673 = sub_46EF4360ED20(a1, 19554, v537);
        // label LABEL_316:
        v348 = env;
        if (Object.class == 0) {
            // label LABEL_492:
            v509 = NativeSupport.raw(a1);
            // goto LABEL_493;
        }
        v349 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_467;
        }
        if (Long.class == 0) {
            // goto LABEL_467;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_467;
        }
        v355 = Long.valueOf();
        v349[0] = v355;
        if (NativeSupport.hasException()) {
            // goto LABEL_467;
        }
        v356 = Long.valueOf();
        v349[1] = v356;
        if (NativeSupport.hasException()) {
            // goto LABEL_467;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_467;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_467;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_467;
        }
        v360 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_467;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_467;
        }
        if (L1.class == 0) {
            // goto LABEL_550;
        }
        if (self.W == 0) {
            // goto LABEL_550;
        }
        if (v360 == 0) {
            v597 = env;
            if (NullPointerException.class == 0) {
                v598 = NativeSupport.raw(a1);
                // label LABEL_551:
                v112 = env;
                if ((NativeSupport.raw(a1, v598, Pl.class)) == 0) {
                    v558 = v598 instanceof Pl;
                    // label LABEL_515:
                    if (v558 == 0) {
                        // goto LABEL_582;
                    }
                    // goto LABEL_567;
                }
                // goto LABEL_495;
                // label LABEL_554:
                NativeSupport.raw(a1);
                // goto LABEL_555;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_550:
            v598 = NativeSupport.exceptionOccurred();
            // goto LABEL_551;
        }
        v674 = v360.W(arg1);
        if (NativeSupport.hasException()) {
            // goto LABEL_550;
        }
        if (((int)v674) == 0) {
            if (v674 != 0) {
                v674.G();
                return false;
            } else {
                v654 = env;
                if (NullPointerException.class == 0) {
                    v556 = NativeSupport.raw(a1);
                    // label LABEL_513:
                    v198 = env;
                    v558 = NativeSupport.raw(a1, v556, Pl.class);
                    // goto LABEL_515;
                    // label LABEL_581:
                    NativeSupport.raw(a1);
                    // goto LABEL_582;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // label LABEL_512:
            v556 = NativeSupport.exceptionOccurred();
            // goto LABEL_513;
        }
        if (self == 0) {
        }
        if (self.B == 0) {
            // label LABEL_579:
            // goto LABEL_293;
        }
        v674 = self.B.put(arg0);
        if (((int)(NativeSupport.raw(19562, v673))) == 0) {
            v368 = Object.lookup();
            return false;
            v370 = new Class[3];
            v370[0] = MethodHandles.Lookup.class;
            v370[1] = String.class;
            v370[2] = MethodType.class;
            v377 = MethodType.methodType();
            return false;
            v368.findStatic();
            return false;
            v382 = new Class[2];
            v382[0] = Long.TYPE;
            v382[1] = Long.TYPE;
            v390 = MethodType.methodType();
            v392 = new Object[3];
            v392[0] = v368;
            v392[1] = "\u00f0";
            v392[2] = v390;
            v673 = InternalUtil.invokeMethodHandle();
            v673 = InternalUtil.spreadOf();
            v398 = NewGlobalRef(v673);
            v673 = sub_46EF4360ED20(a1, 19562, v398);
        }
        v400 = new Object[2];
        v405 = Long.valueOf();
        v400[0] = v405;
        v406 = Long.valueOf();
        v400[1] = v406;
        v410 = InternalUtil.invokeSpread();
        v677 = 1;
        if (((int)(NativeSupport.raw(19563, v673))) == 0) {
            v412 = Object.lookup();
            return false;
            v414 = new Class[3];
            v414[0] = MethodHandles.Lookup.class;
            v414[1] = String.class;
            v414[2] = MethodType.class;
            v421 = MethodType.methodType();
            return false;
            v681 = v412.findStatic();
            v429 = new Class[7];
            v429[0] = Object.class;
            v429[1] = Object.class;
            v429[2] = Object.class;
            v429[3] = Boolean.TYPE;
            v429[4] = Object.class;
            v429[5] = Long.TYPE;
            v429[6] = Long.TYPE;
            v444 = MethodType.methodType();
            v446 = new Object[3];
            v446[0] = v412;
            v446[1] = "C";
            v446[2] = v444;
            v673 = InternalUtil.invokeMethodHandle();
            v673 = InternalUtil.spreadOf();
            v450 = NewGlobalRef(v673);
            v673 = sub_46EF4360ED20(a1, 19563, v450);
        }
        v452 = new Object[7];
        v452[0] = self.c;
        v452[1] = arg0;
        v452[2] = v410;
        v456 = Boolean.valueOf();
        v452[3] = v456;
        v452[4] = v107;
        v461 = Long.valueOf();
        v452[5] = v461;
        v462 = Long.valueOf();
        v452[6] = v462;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef40512550  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean v(Object arg0) {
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
            long v60;
            long v61;
            long v64;
            long v67;
            long v68;
            long v74;
            long v75;
            long v79;
            byte v80;
            long v82;
            long v83;
            long v85;
            long v88;
            long v92;
            long v94;
            long v99;
            long v100;
            long v105;
            long v107;
            long v110;
            long v111;
            long v113;
            long v115;
            long v120;
            long v121;
            long v125;
            long v126;
            long v129;
            long v131;
            long v138;
            long v143;
            long v152;
            long v154;
            long v160;
            long v164;
            long v166;
            long v172;
            long v177;
            long v181;
            long v183;
            long v186;

        v9 = t6.a ^ 0x64BD85796457;
        if (((int)(NativeSupport.raw(19536, v181))) == 0) {
            v25 = Object.lookup();
            v28 = new Class[3];
            v28[0] = MethodHandles.Lookup.class;
            v28[1] = String.class;
            v28[2] = MethodType.class;
            v36 = MethodType.methodType();
            v186 = v25.findStatic();
            return false;
            v41 = new Class[2];
            v47 = GetStaticObjectField(Long.class);
            v41[0] = v47;
            v41[1] = Long.TYPE;
            v50 = MethodType.methodType();
            v52 = new Object[3];
            v52[0] = v25;
            v52[1] = "\u00c5";
            v52[2] = v50;
            v181 = InternalUtil.invokeMethodHandle();
            v181 = InternalUtil.spreadOf();
            v58 = NewGlobalRef(v181);
            v181 = sub_46EF4360ED20(a1, 19536, v58);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        return false;
        if (self == 0) {
            v60 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_146;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_53:
                v61 = NativeSupport.exceptionOccurred();
                // goto LABEL_54;
            }
        }
        if (t6.class == 0) {
            // goto LABEL_53;
        }
        if (self.B == 0) {
            // goto LABEL_53;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_53;
        }
        if (Map.class == 0) {
            // goto LABEL_53;
        }
        if (self.containsKey == 0) {
            // goto LABEL_53;
        }
        if (self.B != 0) {
            v183 = self.B.containsKey(arg0);
            return false;
            // goto LABEL_53;
        }
        v60 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_53;
        // label LABEL_146:
        v61 = NativeSupport.raw(a1);
        // label LABEL_54:
        v64 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v61, Pl.class)) == 0) {
                v80 = v61 instanceof Pl;
                // label LABEL_99:
                if (v80 != 0) {
                    // label LABEL_101:
                    if (((int)(NativeSupport.raw(19540, v181))) == 0) {
                        v129 = Object.lookup();
                        return false;
                        v131 = new Class[3];
                        v131[0] = MethodHandles.Lookup.class;
                        v131[1] = String.class;
                        v131[2] = MethodType.class;
                        v138 = MethodType.methodType();
                        return false;
                        v129.findStatic();
                        return false;
                        v143 = new Class[3];
                        v143[0] = Object.class;
                        v143[1] = Long.TYPE;
                        v143[2] = Long.TYPE;
                        v152 = MethodType.methodType();
                        v154 = new Object[3];
                        v154[0] = v129;
                        v154[1] = "\u00c5";
                        v154[2] = v152;
                        v181 = InternalUtil.invokeMethodHandle();
                        v181 = InternalUtil.spreadOf();
                        v160 = NewGlobalRef(v181);
                        v181 = sub_46EF4360ED20(a1, 19540, v160);
                    }
                    v115 = new Object[3];
                    v115[0] = v61;
                    v120 = Long.valueOf();
                    v115[1] = v120;
                    v121 = Long.valueOf();
                    v115[2] = v121;
                    v125 = InternalUtil.invokeSpread();
                    if (v125 == 0) {
                        return false;
                    }
                    v126 = env;
                    // label LABEL_143:
                    NativeSupport.raw(a1);
                    return false;
                }
                // label LABEL_142:
                v126 = env;
                // goto LABEL_143;
            }
            if (((int)(NativeSupport.raw(19538, v181))) != 0) {
                // label LABEL_57:
                v67 = env;
                v68 = NativeSupport.raw(a1, 3, Object.class, 0, v11);
                v68[0] = v61;
                v74 = Long.valueOf();
                v68[1] = v74;
                v75 = Long.valueOf();
                v68[2] = v75;
                v79 = InternalUtil.invokeSpread();
                if (v79 != 0) {
                    Throw();
                } else {
                    v164 = env;
                    if (NullPointerException.class == 0) {
                        v83 = NativeSupport.raw(a1);
                        // goto LABEL_97;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_76;
                // goto LABEL_96;
            }
            // label LABEL_76:
            v83 = NativeSupport.exceptionOccurred();
            // label LABEL_97:
            v113 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_142;
            }
            v80 = NativeSupport.raw(a1, v83, Pl.class);
            // goto LABEL_99;
            v67 = env;
            if (Class.class == 0) {
                // goto LABEL_96;
            }
            v85 = NativeSupport.raw(a1, 3, Class.class, 0);
            v67 = env;
            // label LABEL_96:
            v83 = NativeSupport.raw(a1);
            // goto LABEL_97;
            NativeSupport.raw(a1, v85, 2, v88);
            if (methodType == 0) {
                // goto LABEL_76;
            }
            v92 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_76;
            }
            // goto LABEL_76;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_76;
            }
            v94 = env;
            if (self.findStatic == 0) {
                v83 = NativeSupport.raw(a1);
                // goto LABEL_97;
            }
            v177 = NativeSupport.raw(a1, "a");
            v82.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_76;
            }
            v99 = env;
            v100 = NativeSupport.raw(a1, 3, Class.class, 0, v177, v92);
            v99 = env;
            NativeSupport.raw(a1, v100, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_95;
            }
            v105 = env;
            if (Long.TYPE == 0) {
                v111 = NativeSupport.raw(a1);
                // goto LABEL_163;
            }
            v107 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v100[1] = v107;
            v100[2] = Long.TYPE;
            // label LABEL_95:
            // label LABEL_163:
            if ((v111 instanceof Pl) == 0) {
                v126 = env;
                // goto LABEL_143;
            }
            // goto LABEL_101;
            v99 = env;
            v166 = NativeSupport.raw(a1, 3, Object.class, 0, v100);
            v166[0] = v82;
            v166[1] = "\u00c5";
            v166[2] = v110;
            v181 = InternalUtil.invokeMethodHandle();
            v181 = InternalUtil.spreadOf();
            v172 = NewGlobalRef(v181);
            v181 = sub_46EF4360ED20(a1, 19538, v172);
            // goto LABEL_57;
            // goto LABEL_95;
            v111 = NativeSupport.raw(a1);
            // goto LABEL_163;
            NativeSupport.exceptionOccurred();
        } else {
            NativeSupport.raw(a1);
        }
        // goto LABEL_142;
    }

    // native EA: 0x46ef40514390  ((Ljava/lang/Object;)V)
    // lift confidence: low
    public void j(Object arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v29;
            long v34;
            long v35;
            long v39;
            long v41;
            long v46;
            long v47;
            long v52;
            long v54;
            long v57;
            long v63;
            long v66;
            long v72;
            long v75;
            long v77;
            long v83;
            long v88;
            long v89;
            long v92;
            long v94;
            long v99;
            long v100;
            long v104;
            long v106;
            long v108;
            long v115;
            long v120;
            long v129;
            long v131;
            long v137;
            long v139;
            long v141;
            long v148;
            long v153;
            long v161;
            long v163;
            long v169;
            long v171;
            long v173;
            long v180;
            long v188;
            long v198;
            long v200;
            long v204;
            long v212;
            long v213;
            long v214;

        v9 = t6.a ^ 0x3E6B4317C0CB;
        if (((int)(NativeSupport.raw(19542, v212))) == 0) {
            v52 = Object.lookup();
            return;
            v54 = new Class[3];
            v57 = env;
            NativeSupport.raw(a1, v54, 0, MethodHandles.Lookup.class);
            v54[1] = String.class;
            v54[2] = MethodType.class;
            v63 = MethodType.methodType();
            v213 = v52.findStatic();
            return;
            v66 = new Class[2];
            v72 = GetStaticObjectField(Long.class);
            v66[0] = v72;
            v66[1] = Long.TYPE;
            v75 = MethodType.methodType();
            v77 = new Object[3];
            v77[0] = v52;
            v77[1] = "\u00c5";
            v77[2] = v75;
            v212 = InternalUtil.invokeMethodHandle();
            v212 = InternalUtil.spreadOf();
            v83 = NewGlobalRef(v212);
            v212 = sub_46EF4360ED20(a1, 19542, v83);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (v21 != 0) {
            if (self == 0) {
            }
            if (self.B == 0) {
                // goto LABEL_138;
            }
            v214 = self.B.remove(arg0);
        }
        if ((v214 instanceof zD) == 0) {
            // goto LABEL_87;
        }
        if (v21 == 0) {
            return;
        }
        if (v214 != 0) {
            if (v214 != 0) {
                v214.G();
                // goto LABEL_33;
            } else {
                v88 = env;
                if (NullPointerException.class == 0) {
                    v89 = NativeSupport.raw(a1);
                    // label LABEL_94:
                    v92 = env;
                    if (Pl.class != 0) {
                        if ((NativeSupport.raw(a1, v89, Pl.class)) != 0) {
                            if (((int)(NativeSupport.raw(19547, v212))) == 0) {
                                v106 = Object.lookup();
                                return;
                                v108 = new Class[3];
                                v108[0] = MethodHandles.Lookup.class;
                                v108[1] = String.class;
                                v108[2] = MethodType.class;
                                v115 = MethodType.methodType();
                                return;
                                v106.findStatic();
                                return;
                                v120 = new Class[3];
                                v120[0] = Object.class;
                                v120[1] = Long.TYPE;
                                v120[2] = Long.TYPE;
                                v129 = MethodType.methodType();
                                v131 = new Object[3];
                                v131[0] = v106;
                                v131[1] = "\u00c5";
                                v131[2] = v129;
                                v212 = InternalUtil.invokeMethodHandle();
                                v212 = InternalUtil.spreadOf();
                                v137 = NewGlobalRef(v212);
                                v212 = sub_46EF4360ED20(a1, 19547, v137);
                            }
                            v94 = new Object[3];
                            v94[0] = v89;
                            v99 = Long.valueOf();
                            v94[1] = v99;
                            v100 = Long.valueOf();
                            v94[2] = v100;
                            v104 = InternalUtil.invokeSpread();
                            if (v104 != 0) {
                                Throw();
                                return;
                            }
                            // label LABEL_138:
                            // label LABEL_87:
                            return;
                        }
                    } else {
                        NativeSupport.raw(a1);
                    }
                    Throw(v89);
                    return;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v89 = NativeSupport.exceptionOccurred();
            // goto LABEL_94;
        }
        // label LABEL_33:
        if (((int)(NativeSupport.raw(19549, v212))) == 0) {
            v139 = Object.lookup();
            return;
            v141 = new Class[3];
            v141[0] = MethodHandles.Lookup.class;
            v141[1] = String.class;
            v141[2] = MethodType.class;
            v148 = MethodType.methodType();
            return;
            v213 = v139.findStatic();
            return;
            v153 = new Class[2];
            v153[0] = Long.TYPE;
            v153[1] = Long.TYPE;
            v161 = MethodType.methodType();
            v163 = new Object[3];
            v163[0] = v139;
            v163[1] = "\u00f0";
            v163[2] = v161;
            v212 = InternalUtil.invokeMethodHandle();
            v212 = InternalUtil.spreadOf();
            v169 = NewGlobalRef(v212);
            v212 = sub_46EF4360ED20(a1, 19549, v169);
        }
        v29 = new Object[2];
        v34 = Long.valueOf();
        v29[0] = v34;
        v35 = Long.valueOf();
        v29[1] = v35;
        v39 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(19551, v212))) == 0) {
            v171 = Object.lookup();
            return;
            v173 = new Class[3];
            v173[0] = MethodHandles.Lookup.class;
            v173[1] = String.class;
            v173[2] = MethodType.class;
            v180 = MethodType.methodType();
            return;
            v171.findStatic();
            v188 = new Class[5];
            v188[0] = Object.class;
            v188[1] = Object.class;
            v188[2] = Object.class;
            v188[3] = Long.TYPE;
            v188[4] = Long.TYPE;
            v198 = MethodType.methodType();
            v200 = new Object[3];
            v200[0] = v171;
            v200[1] = "C";
            v200[2] = v198;
            v212 = InternalUtil.invokeMethodHandle();
            v212 = InternalUtil.spreadOf();
            v204 = NewGlobalRef(v212);
            v212 = sub_46EF4360ED20(a1, 19551, v204);
        }
        v41 = new Object[5];
        v41[0] = self.c;
        v41[1] = arg0;
        v41[2] = v39;
        v46 = Long.valueOf();
        v41[3] = v46;
        v47 = Long.valueOf();
        v41[4] = v47;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef40516aa0  ((La/Y5;)V)
    // lift confidence: low
    public void y(Y5 arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v36;
            long v38;
            long v39;
            long v45;
            long v47;
            long v53;
            long v55;
            long v56;
            long v61;
            long v64;
            long v66;
            long v72;
            long v74;
            long v80;
            long v81;
            long v85;
            int v88;
            long v93;
            long v95;
            long v98;
            long v104;
            long v107;
            long v113;
            long v116;
            long v118;
            long v124;
            long v126;
            long v127;
            long v129;
            long v132;
            long v133;
            long v139;
            long v140;
            long v144;
            byte v148;
            long v150;
            long v151;
            long v154;
            long v156;
            long v161;
            long v162;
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
            long v218;
            long v219;
            long v224;
            long v226;
            long v230;
            long v231;
            long v234;
            long v236;
            long v243;
            long v248;
            long v257;
            long v259;
            long v266;
            long v268;
            long v274;
            long v279;
            long v284;
            long v285;
            long v286;
            long v288;
            long v289;
            long v294;

        if (t6.class == 0) {
            // goto LABEL_4;
        }
        if (t6.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v9 = t6.a ^ 0x5959F7873118;
        if (((int)(NativeSupport.raw(19556, v284))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v93 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v95 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v98 = env;
            NativeSupport.raw(a1, v95, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v95[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v95[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v104 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v288 = v93.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v107 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v113 = GetStaticObjectField(Long.class);
            v107[0] = v113;
            v107[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v116 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v118 = new Object[3];
            v118[0] = v93;
            v118[1] = "\u00c5";
            v118[2] = v116;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v284 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v284 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v124 = NewGlobalRef(v284);
            v284 = sub_46EF4360ED20(a1, 19556, v124);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v11 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v16 = Long.valueOf();
        v11[0] = v16;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v17 = Long.valueOf();
        v11[1] = v17;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v21 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
        }
        if (t6.class == 0) {
            // goto LABEL_4;
        }
        if (self.B == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Map.class == 0) {
            // goto LABEL_4;
        }
        if (self.keySet == 0) {
            // goto LABEL_4;
        }
        if (self.B == 0) {
            // goto LABEL_175;
        }
        v286 = self.B.keySet();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (List.class == 0) {
            // goto LABEL_4;
        }
        if (List.copyOf == 0) {
            // goto LABEL_4;
        }
        v286 = List.copyOf(v286);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if (v286 == 0) {
            // label LABEL_175:
            // label LABEL_176:
            // goto LABEL_4;
        }
        v286 = v286.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Iterator.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            v289 = 0;
            if (self.hasNext == 0) {
                // goto LABEL_4;
            }
            if (v286 == 0) {
                // goto LABEL_175;
            }
            v285 = (int)(v286.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v285) == 0) {
                // goto LABEL_4;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            if (v286 == 0) {
                // goto LABEL_175;
            }
            v285 = v286.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v21 != 0) {
                if (xC.class == 0) {
                    break;
                }
                if ((v285 == 0) || ((v285 instanceof xC) == 0)) {
                    // goto LABEL_98;
                }
            }
            if (xC.class == 0) {
                // goto LABEL_4;
            }
            if ((v285 instanceof xC) == 0) {
                // goto LABEL_176;
            }
            if (((int)(NativeSupport.raw(19561, v284))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_160;
                }
                if (lookup == 0) {
                    // goto LABEL_160;
                }
                v36 = Object.lookup();
                // goto LABEL_160;
                v38 = env;
                if (Class.class == 0) {
                    // goto LABEL_132;
                }
                v39 = NativeSupport.raw(a1, 3, Class.class, 0);
                v38 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_132;
                }
                NativeSupport.raw(a1, v39, 0, MethodHandles.Lookup.class);
                v38 = env;
                if (String.class == 0) {
                    // goto LABEL_132;
                }
                NativeSupport.raw(a1, v39, 1, String.class);
                v38 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_132;
                }
                NativeSupport.raw(a1, v39, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_160;
                }
                v45 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_160;
                }
                // goto LABEL_160;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_160;
                }
                v47 = env;
                if (self.findStatic == 0) {
                    v126 = NativeSupport.raw(a1);
                    // goto LABEL_161;
                }
                NativeSupport.raw(a1, "a");
                v294 = v36.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_160;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_160;
                }
                v53 = env;
                if (Boolean.TYPE == 0) {
                    // goto LABEL_206;
                }
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v38 = env;
                // label LABEL_132:
                v126 = NativeSupport.raw(a1);
                // goto LABEL_161;
                NativeSupport.raw(a1, v55, 0, v56);
                if (Long.class == 0) {
                    // goto LABEL_160;
                }
                v53 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_206;
                }
                v61 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v55[1] = v61;
                v55[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_160;
                }
                v64 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_160;
                }
                v38 = env;
                if (Object.class == 0) {
                    // goto LABEL_132;
                }
                v66 = NativeSupport.raw(a1, 3, Object.class, 0, v55, v45);
                v66[0] = v36;
                v66[1] = "C";
                v66[2] = v64;
                if (InternalUtil.class == 0) {
                    // goto LABEL_160;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_160;
                }
                v284 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_160;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_160;
                }
                v284 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_160;
                }
                v72 = NewGlobalRef(v284);
                v284 = sub_46EF4360ED20(a1, 19561, v72);
            }
            v38 = env;
            if (Object.class == 0) {
                // goto LABEL_132;
            }
            v74 = NativeSupport.raw(a1, 3, Object.class, 0);
            v74[0] = v285;
            if (Long.class == 0) {
                // goto LABEL_160;
            }
            if (Long.class == 0) {
                // goto LABEL_160;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_160;
            }
            v80 = Long.valueOf();
            v74[1] = v80;
            if (NativeSupport.hasException()) {
                // goto LABEL_160;
            }
            v81 = Long.valueOf();
            v74[2] = v81;
            if (NativeSupport.hasException()) {
                // goto LABEL_160;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_160;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_160;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_160;
            }
            v85 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_160;
            }
            if (Boolean.class == 0) {
                // goto LABEL_160;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_160;
            }
            v285 = (int)(v85.booleanValue());
            if (NativeSupport.hasException()) {
                // goto LABEL_160;
            }
            if (((int)v285) == 0) {
                if (t6.class == 0) {
                    // goto LABEL_160;
                }
                if (self.j == 0) {
                    // goto LABEL_160;
                }
                if (self == 0) {
                    v53 = env;
                    if (NullPointerException.class != 0) {
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_160:
                        v126 = NativeSupport.exceptionOccurred();
                    } else {
                        // label LABEL_206:
                        v126 = NativeSupport.raw(a1);
                    }
                    // label LABEL_161:
                    v154 = env;
                    if ((NativeSupport.raw(a1, v126, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(19565, v284))) != 0) {
                            // goto LABEL_164;
                        }
                        v169 = Object.lookup();
                        v171 = new Class[3];
                        v171[0] = MethodHandles.Lookup.class;
                        v171[1] = String.class;
                        v171[2] = MethodType.class;
                        v178 = MethodType.methodType();
                        v169.findStatic();
                        v183 = new Class[3];
                        v183[0] = Object.class;
                        v183[1] = Long.TYPE;
                        v183[2] = Long.TYPE;
                        v192 = MethodType.methodType();
                        v194 = new Object[3];
                        v194[0] = v169;
                        v194[1] = "\u00c5";
                        v194[2] = v192;
                        v284 = InternalUtil.invokeMethodHandle();
                        v284 = InternalUtil.spreadOf();
                        v200 = NewGlobalRef(v284);
                        // goto LABEL_260;
                        // goto LABEL_4;
                    }
                    // label LABEL_262:
                    Throw(v126);
                    // goto LABEL_4;
                    // label LABEL_261:
                    NativeSupport.raw(a1);
                    // goto LABEL_262;
                }
                v126.j(&0x475D8DE8F365FC39);
                if (NativeSupport.hasException()) {
                    // goto LABEL_160;
                }
            }
            if (v21 == 0) {
                // goto LABEL_4;
            }
            // label LABEL_98:
            if (((int)v289) >= 0xFF) {
            } else {
                v88 = v289 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        v127 = NativeSupport.exceptionOccurred();
        v129 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // label LABEL_151:
            // goto LABEL_262;
        }
        if ((NativeSupport.raw(a1, v127, Pl.class)) == 0) {
            v148 = v127 instanceof Pl;
            // goto LABEL_229;
        }
        if (((int)(NativeSupport.raw(19557, v284))) != 0) {
            // goto LABEL_136;
        }
        // label LABEL_157:
        v151 = NativeSupport.exceptionOccurred();
        // goto LABEL_227;
        v132 = env;
        if (Class.class == 0) {
            // goto LABEL_226;
        }
        v204 = NativeSupport.raw(a1, 3, Class.class, 0);
        v132 = env;
        // label LABEL_226:
        v151 = NativeSupport.raw(a1);
        // goto LABEL_227;
        NativeSupport.raw(a1, v204, 2, v207);
        if (methodType == 0) {
            // goto LABEL_157;
        }
        v211 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_157;
        }
        // goto LABEL_157;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_157;
        }
        v213 = env;
        if (self.findStatic == 0) {
            v151 = NativeSupport.raw(a1);
            // goto LABEL_227;
        }
        v279 = NativeSupport.raw(a1, "a");
        v150.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_157;
        }
        if (Pl.class == 0) {
            v127 = NativeSupport.exceptionOccurred();
            // goto LABEL_151;
        }
        v218 = env;
        if (Class.class == 0) {
            // goto LABEL_276;
        }
        v219 = NativeSupport.raw(a1, 3, Class.class, 0, v279, v211, MethodHandles.Lookup.class, v284);
        v218 = env;
        if (Object.class == 0) {
            // goto LABEL_276;
        }
        NativeSupport.raw(a1, v219, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_225;
        }
        v224 = env;
        if (Long.TYPE == 0) {
            v231 = NativeSupport.raw(a1);
            // label LABEL_277:
            if ((v231 instanceof Pl) == 0) {
                Throw(v231);
                // goto LABEL_4;
            }
            // goto LABEL_231;
        }
        v226 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v219[1] = v226;
        v219[2] = Long.TYPE;
        // label LABEL_225:
        // goto LABEL_277;
        v218 = env;
        if (Object.class == 0) {
            // label LABEL_276:
            v231 = NativeSupport.raw(a1);
            // goto LABEL_277;
        }
        v268 = NativeSupport.raw(a1, 3, Object.class, 0, v219);
        v268[0] = v150;
        v268[1] = "\u00c5";
        v268[2] = v230;
        if (InternalUtil.class == 0) {
            // goto LABEL_225;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_225;
        }
        v284 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_225;
        }
        v284 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        v274 = NewGlobalRef(v284);
        v284 = sub_46EF4360ED20(a1, 19557, v274);
        // label LABEL_136:
        v132 = env;
        if (Object.class == 0) {
            // goto LABEL_226;
        }
        v133 = NativeSupport.raw(a1, 3, Object.class, 0);
        v133[0] = v231;
        if (Long.class == 0) {
            // goto LABEL_157;
        }
        if (Long.class == 0) {
            // goto LABEL_157;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_157;
        }
        v139 = Long.valueOf();
        v133[1] = v139;
        if (NativeSupport.hasException()) {
            // goto LABEL_157;
        }
        v140 = Long.valueOf();
        v133[2] = v140;
        if (NativeSupport.hasException()) {
            // goto LABEL_157;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_157;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_157;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_157;
        }
        v144 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_157;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_157;
        }
        if (v144 != 0) {
            Throw();
            // goto LABEL_157;
        }
        v266 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_157;
        v151 = NativeSupport.raw(a1);
        // label LABEL_227:
        v154 = env;
        if (Pl.class == 0) {
            // goto LABEL_261;
        }
        v148 = NativeSupport.raw(a1, v151, Pl.class);
        // label LABEL_229:
        if (v148 == 0) {
            // goto LABEL_262;
        }
        // label LABEL_231:
        if (((int)(NativeSupport.raw(19559, v284))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v234 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v236 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v236[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v236[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v236[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v243 = MethodType.methodType();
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
            v234.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v248 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v248[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v248[1] = Long.TYPE;
            v248[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v257 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v259 = new Object[3];
            v259[0] = v234;
            v259[1] = "\u00c5";
            v259[2] = v257;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v284 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v284 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v200 = NewGlobalRef(v284);
            // label LABEL_260:
            v284 = sub_46EF4360ED20(a1, 19559, v200);
        }
        // label LABEL_164:
        v156 = new Object[3];
        v156[0] = v151;
        v161 = Long.valueOf();
        v156[1] = v161;
        v162 = Long.valueOf();
        v156[2] = v162;
        v166 = InternalUtil.invokeSpread();
        if (v166 == 0) {
            // goto LABEL_175;
        }
        Throw();
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef40519e90  ((La/Yr;)V)
    // lift confidence: low
    public void L(Yr arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            int v41;
            long v43;
            long v45;
            long v52;
            long v57;
            long v63;
            long v66;
            long v68;
            long v74;
            long v79;
            long v80;
            Object[] v83 = new Object[2];

        if (t6.class == 0) {
            // goto LABEL_4;
        }
        if (t6.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v9 = t6.a ^ 0x4C0255B8C0B4;
        if (((int)(NativeSupport.raw(19566, stack))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v43 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v45 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v45[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v45[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v45[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v52 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v57 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v63 = GetStaticObjectField(Long.class);
            v57[0] = v63;
            v57[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v66 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v68 = new Object[3];
            v68[0] = v43;
            v68[1] = "\u00c5";
            v68[2] = v66;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v74 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (self.B == 0) {
            // goto LABEL_79;
        }
        v80 = self.B.keySet();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (List.class == 0) {
            // goto LABEL_4;
        }
        if (List.copyOf == 0) {
            // goto LABEL_4;
        }
        v80 = List.copyOf(v80);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if (v80 != 0) {
            v80 = v80.iterator();
            do {
                if (self.hasNext == 0) {
                    break;
                }
                if (v80 == 0) {
                    // goto LABEL_79;
                }
                v79 = (int)(v80.hasNext());
                if (NativeSupport.hasException()) {
                    break;
                }
                if (((int)v79) == 0) {
                    break;
                }
                if (self.next == 0) {
                    break;
                }
                if (v80 == 0) {
                    // goto LABEL_79;
                }
                v79 = v80.next();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (t6.class == 0) {
                    break;
                }
                if (self.j == 0) {
                    break;
                }
                if (self == 0) {
                    // goto LABEL_79;
                }
                self.j(v79);
                break;
                if (0 >= 0xFF) {
                } else {
                    v41 = 0 + 1;
                }
            } while (Iterator.class != 0);
        } else {
            // label LABEL_79:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef4051acd0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef4051ace0  ((JJ)I)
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
        if (t6.class == 0) {
            // goto LABEL_138;
        }
        if (t6.d == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (t6.d == 0) {
            // goto LABEL_135;
        }
        if (v6 >= t6.d.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (t6.d[0] != 0) {
            // goto LABEL_7;
        }
        if (t6.class == 0) {
            // goto LABEL_138;
        }
        if (t6.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (t6.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= t6.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((t6.b[0] != 0) && ((t6.b[0] instanceof String) != 0)) {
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
                    v62 = ((-53) + ((v5 >> 35) & 0x7F)) + ((((-53) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = t6.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (t6.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = t6.b[0].toCharArray();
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
                        if (t6.class == 0) {
                            break;
                        }
                        if (t6.d == 0) {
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
                        if (t6.d == 0) {
                            // goto LABEL_135;
                        }
                        t6.d[(int)v6] = v50;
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

    // native EA: 0x46ef4051bba0  (()V)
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
            long v118;
            long v119;
            long v120;
            long v121;
            long v122;
            long v123;
            long v124;
            long v125;
            long v126;
            long v127;
            long v128;
            long v129;
            long v130;
            long v131;
            long v132;
            long v133;
            long v134;
            long v135;
            long v136;
            long v137;
            long v138;
            long v139;
            long v140;
            Object[] v141 = new Object[25];
            Object[] v151 = new Object[2];
            Object[] v153 = new Object[3];
            Object[] v155 = new Object[4];
            Object[] v157 = new Object[5];
            Object[] v160 = new Object[6];
            Object[] v162 = new Object[5];
            Object[] v164 = new Object[8];
            Object[] v167 = new Object[8];
            Object[] v170 = new Object[4];
            Object[] v171 = new Object[6];
            Object[] v172 = new Object[6];
            Object[] v173 = new Object[8];
            Object[] v174 = new Object[11];
            Object[] v176 = new Object[21];

        if (((int)(NativeSupport.raw(19568, v140))) != 0) {
            if (t6.b == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x7E0060007A004B);
            v140 = v35.intern();
            v37 = NewGlobalRef(v140);
            v140 = sub_46EF4360ED20(env, 19568, v37);
            if (t6.b == 0) {
                // goto LABEL_70;
            }
        }
        t6.b[0] = v140;
        if (((int)(NativeSupport.raw(19569, v139))) != 0) {
        } else {
            __rdtsc();
            v39 = NativeSupport.newString(stack);
            v139 = v39.intern();
            v41 = NewGlobalRef(v139);
            v139 = sub_46EF4360ED20(env, 19569, v41);
        }
        t6.b[1] = v139;
        if (((int)(NativeSupport.raw(19571, v138))) != 0) {
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&0x2F002100090053);
            v138 = v42.intern();
            v44 = NewGlobalRef(v138);
            v138 = sub_46EF4360ED20(env, 19571, v44);
        }
        t6.b[2] = v138;
        if (((int)(NativeSupport.raw(19572, v137))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&0x420028003B0076);
            v137 = v45.intern();
            v47 = NewGlobalRef(v137);
            v137 = sub_46EF4360ED20(env, 19572, v47);
        }
        t6.b[3] = v137;
        if (((int)(NativeSupport.raw(19574, v136))) != 0) {
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&0x76007D0002000C);
            v136 = v48.intern();
            v50 = NewGlobalRef(v136);
            v136 = sub_46EF4360ED20(env, 19574, v50);
        }
        t6.b[4] = v136;
        t6.b[5] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(19575, v135))) != 0) {
            if (t6.d == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v51 = NativeSupport.newString(stack);
            v135 = v51.intern();
            v53 = NewGlobalRef(v135);
            v135 = sub_46EF4360ED20(env, 19575, v53);
            if (t6.d == 0) {
                // goto LABEL_70;
            }
        }
        t6.d[5] = v135;
        if (((int)(NativeSupport.raw(19577, v134))) != 0) {
        } else {
            __rdtsc();
            v54 = NativeSupport.newString(&0x180020000B001F);
            v134 = v54.intern();
            v56 = NewGlobalRef(v134);
            v134 = sub_46EF4360ED20(env, 19577, v56);
        }
        t6.b[6] = v134;
        if (((int)(NativeSupport.raw(19578, v133))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v57 = NativeSupport.newString(stack);
            v133 = v57.intern();
            v59 = NewGlobalRef(v133);
            v133 = sub_46EF4360ED20(env, 19578, v59);
        }
        t6.b[7] = v133;
        if (((int)(NativeSupport.raw(19579, v132))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(&0x150021007F002C);
            v132 = v60.intern();
            v62 = NewGlobalRef(v132);
            v132 = sub_46EF4360ED20(env, 19579, v62);
        }
        t6.b[8] = v132;
        if (((int)(NativeSupport.raw(19580, v131))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v131 = v63.intern();
            v65 = NewGlobalRef(v131);
            v131 = sub_46EF4360ED20(env, 19580, v65);
        }
        t6.b[9] = v131;
        t6.b[10] = Void.TYPE;
        if (((int)(NativeSupport.raw(19582, v130))) != 0) {
            if (t6.d != 0) {
                // goto LABEL_51;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v66 = NativeSupport.newString(stack);
            v130 = v66.intern();
            v68 = NewGlobalRef(v130);
            v130 = sub_46EF4360ED20(env, 19582, v68);
            if (t6.d != 0) {
                // label LABEL_51:
                t6.d[10] = v130;
                if (((int)(NativeSupport.raw(19583, v129))) != 0) {
                } else {
                    __rdtsc();
                    v69 = NativeSupport.newString(&0x3000400070049);
                    v129 = v69.intern();
                    v71 = NewGlobalRef(v129);
                    v129 = sub_46EF4360ED20(env, 19583, v71);
                }
                t6.b[11] = v129;
                if (((int)(NativeSupport.raw(19584, v128))) != 0) {
                } else {
                    __rdtsc();
                    v72 = NativeSupport.newString(&0x510000004A0067);
                    v128 = v72.intern();
                    v74 = NewGlobalRef(v128);
                    v128 = sub_46EF4360ED20(env, 19584, v74);
                }
                t6.b[12] = v128;
                if (((int)(NativeSupport.raw(19586, v127))) != 0) {
                } else {
                    __rdtsc();
                    v75 = NativeSupport.newString(&0x1900640006005F);
                    v127 = v75.intern();
                    v77 = NewGlobalRef(v127);
                    v127 = sub_46EF4360ED20(env, 19586, v77);
                }
                t6.b[13] = v127;
                if (((int)(NativeSupport.raw(19587, v126))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v78 = NativeSupport.newString(stack);
                    v126 = v78.intern();
                    v80 = NewGlobalRef(v126);
                    v126 = sub_46EF4360ED20(env, 19587, v80);
                }
                t6.b[14] = v126;
                if (((int)(NativeSupport.raw(19589, v125))) != 0) {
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
                    v81 = NativeSupport.newString(stack);
                    v125 = v81.intern();
                    v83 = NewGlobalRef(v125);
                    v125 = sub_46EF4360ED20(env, 19589, v83);
                }
                t6.b[15] = v125;
                if (((int)(NativeSupport.raw(19590, v124))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v85 = NativeSupport.newString(stack);
                    v124 = v85.intern();
                    v87 = NewGlobalRef(v124);
                    v124 = sub_46EF4360ED20(env, 19590, v87);
                }
                t6.b[16] = v124;
                if (((int)(NativeSupport.raw(19591, v123))) != 0) {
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
                    v89 = NativeSupport.newString(stack);
                    v123 = v89.intern();
                    v91 = NewGlobalRef(v123);
                    v123 = sub_46EF4360ED20(env, 19591, v91);
                }
                t6.b[17] = v123;
                if (((int)(NativeSupport.raw(19592, v122))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v93 = NativeSupport.newString(stack);
                    v122 = v93.intern();
                    v95 = NewGlobalRef(v122);
                    v122 = sub_46EF4360ED20(env, 19592, v95);
                }
                t6.b[18] = v122;
                if (((int)(NativeSupport.raw(19594, v121))) != 0) {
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
                    v97 = NativeSupport.newString(stack);
                    v121 = v97.intern();
                    v99 = NewGlobalRef(v121);
                    v121 = sub_46EF4360ED20(env, 19594, v99);
                }
                t6.b[19] = v121;
                if (((int)(NativeSupport.raw(19596, v120))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v101 = NativeSupport.newString(stack);
                    v120 = v101.intern();
                    v103 = NewGlobalRef(v120);
                    v120 = sub_46EF4360ED20(env, 19596, v103);
                }
                t6.b[20] = v120;
                if (((int)(NativeSupport.raw(19597, v119))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v105 = NativeSupport.newString(stack);
                    v119 = v105.intern();
                    v107 = NewGlobalRef(v119);
                    v119 = sub_46EF4360ED20(env, 19597, v107);
                }
                t6.b[21] = v119;
                if (((int)(NativeSupport.raw(19598, v118))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(stack);
                    v118 = v109.intern();
                    v111 = NewGlobalRef(v118);
                    v118 = sub_46EF4360ED20(env, 19598, v111);
                }
                t6.b[22] = v118;
                if (((int)(NativeSupport.raw(19599, v117))) != 0) {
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
                    v113 = NativeSupport.newString(stack);
                    v117 = v113.intern();
                    v115 = NewGlobalRef(v117);
                    v117 = sub_46EF4360ED20(env, 19599, v115);
                }
                t6.b[23] = v117;
                return;
            }
        }
        // label LABEL_70:
    }

    // native EA: 0x46ef4051e3a0  ((JJ)Ljava/lang/Class;)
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

        v53 = t6.a(arg0);
        v54 = v53;
        if (t6.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= t6.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((t6.b[0] == 0) || (v15 = t6.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((t6.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (t6.class == 0) {
            // goto LABEL_41;
        }
        if (t6.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (t6.d == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, t6.class, t6.d);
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
        if (t6.class == 0) {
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
        if (t6.class == 0) {
            // goto LABEL_41;
        }
        if (t6.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, t6.class, t6.b);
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

    // native EA: 0x46ef4051eb80  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef4051f000  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (t6.class == 0) {
            // goto LABEL_4;
        }
        if (t6.a == 0) {
            // goto LABEL_4;
        }
        v30 = t6.a(arg0);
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
                if (t6.class == 0) {
                    // goto LABEL_4;
                }
                if (t6.b == 0) {
                    // goto LABEL_4;
                }
                v30 = t6.b(v30);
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

    // native EA: 0x46ef4051f3e0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (t6.class == 0) {
            // goto LABEL_4;
        }
        if (t6.a == 0) {
            // goto LABEL_4;
        }
        v150 = t6.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (t6.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (t6.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= t6.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (t6.b[0] != 0) {
            v16 = t6.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (t6.d == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (t6.d == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < t6.d.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (t6.d[0] != 0) {
                        v150 = t6.d[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (t6.d[0] != 0) {
                            v150 = t6.d[0].substring(v151);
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
                            if (t6.class == 0) {
                                // goto LABEL_4;
                            }
                            if (t6.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = t6.b(v150);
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
                            if (t6.d[0] != 0) {
                                v150 = t6.d[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (t6.d[0] != 0) {
                                    v150 = t6.d[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (t6.d[0] != 0) {
                                        v150 = t6.d[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = t6.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (t6.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = t6.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (t6.b == 0) {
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
                                                if (t6.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                t6.b[(int)v151] = v124;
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
                                                        if (t6.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (t6.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = t6.b(v150);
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
                                            if (t6.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = t6.d[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(19593, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 19593, v94);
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
                                                if (((int)(NativeSupport.raw(19595, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 19595, v148);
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
                                            if (t6.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = t6.d[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = t6.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (t6.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (t6.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = t6.b(&0x1F558BAB89F73);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = t6.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (t6.class == 0) {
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
        v108 = t6.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (t6.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = t6.b[0].getKey();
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

    // native EA: 0x46ef405213f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef40521b70  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (t6.class == 0) {
            // goto LABEL_4;
        }
        if (t6.a == 0) {
            // goto LABEL_4;
        }
        v37 = t6.a(arg0);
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
                if (t6.class == 0) {
                    // goto LABEL_4;
                }
                if (t6.b == 0) {
                    // goto LABEL_4;
                }
                v37 = t6.b(v37);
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

    // native EA: 0x46ef40521fd0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (t6.class == 0) {
            // goto LABEL_4;
        }
        if (t6.a == 0) {
            // goto LABEL_4;
        }
        v315 = t6.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (t6.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (t6.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= t6.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((t6.b[0] == 0) || (v16 = t6.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = t6.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (t6.b[0] != 0) {
                v315 = t6.b[0].getKey();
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
        if (t6.class == 0) {
            // goto LABEL_4;
        }
        if (t6.b == 0) {
            // goto LABEL_4;
        }
        v315 = t6.b(v315);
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
                if (t6.class == 0) {
                    // goto LABEL_4;
                }
                if (t6.b == 0) {
                    // goto LABEL_4;
                }
                v315 = t6.b(v315);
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
        if (t6.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (t6.a == 0) {
                // goto LABEL_4;
            }
            v315 = t6.a(&AbstractMap.SimpleImmutableEntry.d[0]);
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
            if (((int)(NativeSupport.raw(19600, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 19600, v105);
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
                v315 = t6.b(&0x1F558BAB89F73);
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
                            if (t6.class == 0) {
                                // goto LABEL_4;
                            }
                            if (t6.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = t6.b(v315);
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
                        if (t6.b == 0) {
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
                        if (t6.b == 0) {
                            // goto LABEL_289;
                        }
                        t6.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(19601, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 19601, v172);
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
                        if (((int)(NativeSupport.raw(19602, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 19602, v197);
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
                        if (t6.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = t6.b[0].getName();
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
                        if (t6.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = t6.b[0].getName();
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
                                if (((int)(NativeSupport.raw(19603, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 19603, v223);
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
                        if (t6.class == 0) {
                            // goto LABEL_4;
                        }
                        if (t6.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = t6.b(&0x1F558BAB89F73);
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
            if (t6.class == 0) {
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

    // native EA: 0x46ef405254f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 82)) > 0x27) || (, !(_bittest64(&0x8080000001, (int)(v139 - 82))))) {
            if (((int)v139) != 240) {
                if (t6.class == 0) {
                    // goto LABEL_19;
                }
                if (t6.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (t6.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, t6.class, t6.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (t6.b == 0) {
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
                v139 = NativeSupport.raw(a1, t6.class, t6.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (t6.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, t6.class, t6.a, arg4);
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
                                    if (v139 == 197) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 67) {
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
        if (t6.class == 0) {
            // goto LABEL_19;
        }
        if (t6.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, t6.class, t6.c, arg4);
        v20 = env;
        if (t6.b == 0) {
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
        v139 = NativeSupport.raw(a1, t6.class, t6.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (t6.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, t6.class, t6.a, arg4);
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
                            case 82:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 240:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 121:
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
        if (((int)(NativeSupport.raw(19611, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 19611, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(19612, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 19612, v111);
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
        if (((int)(NativeSupport.raw(19614, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 19614, v114);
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

    // native EA: 0x46ef40527330  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = t6.a(arg0);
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

    // native EA: 0x46ef405279e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (t6.class == 0) {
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
        if (t6.class == 0) {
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
        if (((int)(NativeSupport.raw(19604, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 19604, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(19605, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 19605, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(19606, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 19606, v79);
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
            super.<init>(v86, t6.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef40528b90  (()V)
    // lift confidence: high
    private static void _2dfeda2a4f62ab6b8a43c9df742c7dea() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            t6.a = odd.Xh(v5.lookupClass());
            t6.b = new Object[(int)24];
            t6.d = new String[(int)24];
            t6.a();
        }
    }

}
