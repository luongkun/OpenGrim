package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Qo
public class Qo {

    public static Pattern q; // Ljava/util/regex/Pattern;
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] e; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static Object[] h; // [Ljava/lang/Object;
    private static String[] i; // [Ljava/lang/String;

    public Qo() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3f8065e0  (()Ljava/lang/String;)
    // lift confidence: low
    public static String K() {
            long v6;
            long v11;
            long v12;
            long v16;
            long v18;
            long v23;
            long v24;
            long v28;
            long v31;
            long v36;
            long v37;
            long v41;
            long v43;
            long v49;
            long v50;
            long v54;
            long v57;
            long v61;
            long v65;
            long v70;
            long v72;
            long v79;
            long v84;
            long v92;
            long v94;
            long v100;
            long v102;
            long v104;
            long v107;
            long v112;
            long v118;
            long v124;
            long v127;
            long v129;
            long v133;
            long v136;
            long v139;
            long v144;
            long v147;
            long v150;
            long v158;
            long v160;
            long v164;
            long v166;
            long v167;
            long v173;
            long v174;
            long v178;
            byte v180;
            long v182;
            long v184;
            long v185;
            long v187;
            long v190;
            long v195;
            long v201;
            long v204;
            long v212;
            long v214;
            long v220;
            long v222;
            long v228;
            long v232;
            long v237;
            long v239;
            long v244;
            long v248;
            long v250;
            long v256;
            long v375;
            long v377;
            long v384;
            long v389;
            long v399;
            long v401;
            long v407;
            long v430;
            long v431;
            long v432;
            long v433;

        if (((int)(NativeSupport.raw(66217, v430))) == 0) {
            v70 = Object.lookup();
            return null;
            v72 = new Class[3];
            v72[0] = MethodHandles.Lookup.class;
            v72[1] = String.class;
            v72[2] = MethodType.class;
            v79 = MethodType.methodType();
            v431 = v70.findStatic();
            return null;
            v84 = new Class[2];
            v84[0] = Long.TYPE;
            v84[1] = Long.TYPE;
            v92 = MethodType.methodType();
            v94 = new Object[3];
            v94[0] = v70;
            v94[1] = "K";
            v94[2] = v92;
            v430 = InternalUtil.invokeMethodHandle();
            v430 = InternalUtil.spreadOf();
            v100 = NewGlobalRef(v430);
            v430 = sub_46EF4360ED20(a1, 66217, v100);
        }
        v6 = new Object[2];
        v11 = Long.valueOf();
        v6[0] = v11;
        v12 = Long.valueOf();
        v6[1] = v12;
        v16 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(66219, v430))) == 0) {
            v102 = Object.lookup();
            return null;
            v104 = new Class[3];
            v107 = env;
            NativeSupport.raw(a1, v104, 0, MethodHandles.Lookup.class);
            v104[1] = String.class;
            v104[2] = MethodType.class;
            v112 = MethodType.methodType();
            v432 = v102.findStatic();
            return null;
            v118 = new Class[2];
            v124 = GetStaticObjectField(Long.class);
            v118[0] = v124;
            v118[1] = Long.TYPE;
            v127 = MethodType.methodType();
            v129 = new Object[3];
            v129[0] = v102;
            v129[1] = "K";
            v129[2] = v127;
            v430 = InternalUtil.invokeMethodHandle();
            v430 = InternalUtil.spreadOf();
            v133 = NewGlobalRef(v430);
            v430 = sub_46EF4360ED20(a1, 66219, v133);
        }
        v18 = new Object[2];
        v23 = Long.valueOf();
        v18[0] = v23;
        v24 = Long.valueOf();
        v18[1] = v24;
        v28 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(66221, v430))) == 0) {
            v431 = Object.lookup();
            return null;
            v136 = new Class[3];
            v139 = env;
            NativeSupport.raw(a1, v136, 0, MethodHandles.Lookup.class);
            v136[1] = String.class;
            v136[2] = MethodType.class;
            v144 = MethodType.methodType();
            return null;
            v433 = v431.findStatic();
            return null;
            v147 = new Class[3];
            v150 = env;
            NativeSupport.raw(a1, v147, 0, Object.class);
            v147[1] = Long.TYPE;
            v147[2] = Long.TYPE;
            v158 = MethodType.methodType();
            v160 = new Object[3];
            v160[0] = v431;
            v160[1] = "F";
            v160[2] = v158;
            v430 = InternalUtil.invokeMethodHandle();
            v430 = InternalUtil.spreadOf();
            v164 = NewGlobalRef(v430);
            v430 = sub_46EF4360ED20(a1, 66221, v164);
        }
        v31 = new Object[3];
        v31[0] = v28;
        v36 = Long.valueOf();
        v31[1] = v36;
        v37 = Long.valueOf();
        v31[2] = v37;
        v41 = InternalUtil.invokeSpread();
        if (v16 != 0) {
            // goto LABEL_36;
        }
        if (((int)(NativeSupport.raw(66222, v430))) != 0) {
            // goto LABEL_140;
        }
        if (Object.class == 0) {
            // goto LABEL_163;
        }
        if (lookup == 0) {
            // goto LABEL_163;
        }
        v184 = Object.lookup();
        // goto LABEL_163;
        v166 = env;
        if (Class.class == 0) {
            // goto LABEL_215;
        }
        v222 = NativeSupport.raw(a1, 3, Class.class, 0);
        v166 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_215;
        }
        NativeSupport.raw(a1, v222, 0, MethodHandles.Lookup.class);
        v166 = env;
        if (String.class == 0) {
            // goto LABEL_215;
        }
        NativeSupport.raw(a1, v222, 1, String.class);
        v166 = env;
        if (MethodType.class == 0) {
            // goto LABEL_215;
        }
        NativeSupport.raw(a1, v222, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_163;
        }
        v228 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_163;
        }
        if (Qo.class == 0) {
            // goto LABEL_163;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_163;
        }
        v232 = env;
        if (self.findStatic == 0) {
            v185 = NativeSupport.raw(a1);
            // goto LABEL_216;
        }
        NativeSupport.raw(a1, "c");
        v184.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_163;
        }
        if (Boolean.class == 0) {
            // goto LABEL_163;
        }
        v237 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_347;
        }
        v432 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v166 = env;
        if (Class.class == 0) {
            // goto LABEL_215;
        }
        v239 = NativeSupport.raw(a1, 3, Class.class, 0);
        v166 = env;
        if (Object.class == 0) {
            // goto LABEL_215;
        }
        NativeSupport.raw(a1, v239, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_163:
            v185 = NativeSupport.exceptionOccurred();
            // goto LABEL_216;
        }
        v237 = env;
        v244 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v239[1] = v244;
        v239[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_163;
        }
        v248 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_163;
        }
        v166 = env;
        if (Object.class == 0) {
            // goto LABEL_215;
        }
        v250 = NativeSupport.raw(a1, 3, Object.class, 0, v239, v228);
        v250[0] = v184;
        v250[1] = "F";
        v250[2] = v248;
        if (InternalUtil.class == 0) {
            // goto LABEL_163;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_163;
        }
        v430 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_163;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_163;
        }
        v430 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_163;
        }
        v256 = NewGlobalRef(v430);
        v430 = sub_46EF4360ED20(a1, 66222, v256);
        // label LABEL_140:
        v166 = env;
        if (Object.class == 0) {
            // label LABEL_215:
            v185 = NativeSupport.raw(a1);
            // goto LABEL_216;
        }
        v167 = NativeSupport.raw(a1, 3, Object.class, 0, v31);
        v167[0] = v41;
        if (Long.class == 0) {
            // goto LABEL_163;
        }
        if (Long.class == 0) {
            // goto LABEL_163;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_163;
        }
        v173 = Long.valueOf();
        v167[1] = v173;
        if (NativeSupport.hasException()) {
            // goto LABEL_163;
        }
        v174 = Long.valueOf();
        v167[2] = v174;
        if (NativeSupport.hasException()) {
            // goto LABEL_163;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_163;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_163;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_163;
        }
        v178 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_163;
        }
        if (Boolean.class == 0) {
            // goto LABEL_163;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_163;
        }
        v180 = v178.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_163;
        }
        if (v180 != 0) {
            // label LABEL_36:
            if (((int)(NativeSupport.raw(66230, v430))) == 0) {
                v182 = Object.lookup();
                return null;
                v187 = new Class[3];
                v190 = env;
                NativeSupport.raw(a1, v187, 0, MethodHandles.Lookup.class);
                v187[1] = String.class;
                v187[2] = MethodType.class;
                v195 = MethodType.methodType();
                v182.findStatic();
                return null;
                v201 = new Class[3];
                v204 = env;
                NativeSupport.raw(a1, v201, 0, Object.class);
                v201[1] = Long.TYPE;
                v201[2] = Long.TYPE;
                v212 = MethodType.methodType();
                v214 = new Object[3];
                v214[0] = v182;
                v214[1] = "F";
                v214[2] = v212;
                v430 = InternalUtil.invokeMethodHandle();
                v430 = InternalUtil.spreadOf();
                v220 = NewGlobalRef(v430);
                v430 = sub_46EF4360ED20(a1, 66230, v220);
            }
            v43 = new Object[3];
            v43[0] = v41;
            v49 = Long.valueOf();
            v43[1] = v49;
            v50 = Long.valueOf();
            v43[2] = v50;
            v54 = InternalUtil.invokeSpread();
            if (v16 != 0) {
                return null;
            }
            // goto LABEL_47;
        }
        // label LABEL_47:
        if (0 != 0) {
            return null;
        }
        if (((int)(NativeSupport.raw(66233, v430))) == 0) {
            v375 = Object.lookup();
            return null;
            v377 = new Class[3];
            v377[0] = MethodHandles.Lookup.class;
            v377[1] = String.class;
            v377[2] = MethodType.class;
            v384 = MethodType.methodType();
            return null;
            v375.findStatic();
            return null;
            v389 = new Class[2];
            v389[0] = Integer.TYPE;
            v389[1] = Long.TYPE;
            v399 = MethodType.methodType();
            v401 = new Object[3];
            v401[0] = v375;
            v401[1] = "k";
            v401[2] = v399;
            v430 = InternalUtil.invokeMethodHandle();
            v430 = InternalUtil.spreadOf();
            v407 = NewGlobalRef(v430);
            v430 = sub_46EF4360ED20(a1, 66233, v407);
        }
        v57 = new Object[2];
        v61 = Integer.valueOf();
        v57[0] = v61;
        v65 = Long.valueOf();
        v57[1] = v65;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3f80ae60  (()Ljava/lang/String;)
    // lift confidence: low
    public static String h() {
            long v6;
            long v8;
            long v13;
            long v14;
            long v18;
            long v23;
            long v29;
            long v31;
            long v38;
            long v43;
            long v49;
            long v52;
            long v54;
            long v60;
            long v63;
            long v68;
            long v69;
            long v73;
            long v75;
            long v80;
            long v81;
            long v82;
            long v84;
            byte v86;
            long v88;
            long v89;
            long v93;
            long v94;
            long v96;
            long v100;
            long v101;
            long v102;
            long v104;
            long v105;
            long v107;
            long v110;
            long v115;
            long v116;
            long v120;
            long v121;
            long v124;
            long v126;
            long v133;
            long v138;
            long v147;
            long v149;
            long v155;
            long v157;
            long v159;
            long v166;
            long v171;
            long v177;
            long v180;
            long v182;
            long v188;
            long v190;
            long v191;
            long v194;
            long v198;
            long v200;
            long v206;
            long v207;
            long v212;
            long v214;
            long v217;
            long v218;
            long v222;
            long v225;
            long v227;
            long v229;
            long v235;
            long v240;
            long v243;
            long v251;
            long v253;
            long v257;
            long v259;
            long v265;
            long v271;
            long v274;
            long v275;
            long v281;
            long v282;
            long v286;
            long v289;
            long v291;
            long v297;
            long v302;
            long v311;
            long v313;
            long v319;
            long v321;
            long v326;
            long v327;
            long v331;
            long v338;
            long v343;
            long v344;
            long v346;
            long v352;
            long v354;
            long v360;
            long v362;
            long v368;
            long v371;
            long v373;
            long v379;
            long v384;
            long v385;
            long v391;
            long v392;
            long v396;
            long v398;
            long v399;
            long v401;
            long v404;
            long v408;
            long v410;
            long v416;
            long v417;
            long v422;
            long v424;
            long v427;
            long v429;
            long v435;
            long v438;
            long v442;
            long v447;
            long v448;
            long v452;
            long v454;
            long v456;
            long v463;
            long v468;
            long v477;
            long v479;
            long v485;
            long v486;
            long v487;
            long v489;
            long v492;
            long v494;
            long v501;
            long v506;
            long v515;
            long v517;
            long v523;
            long v525;
            long v531;
            long v538;
            long v544;
            long v547;
            long v549;
            long v551;

        v6 = Qo.a ^ 0x7D23D6C7C4BD;
        if (((int)(NativeSupport.raw(66218, v544))) == 0) {
            v29 = Object.lookup();
            return null;
            v31 = new Class[3];
            v31[0] = MethodHandles.Lookup.class;
            v31[1] = String.class;
            v31[2] = MethodType.class;
            v38 = MethodType.methodType();
            v549 = v29.findStatic();
            return null;
            v43 = new Class[2];
            v49 = GetStaticObjectField(Long.class);
            v43[0] = v49;
            v43[1] = Long.TYPE;
            v52 = MethodType.methodType();
            v54 = new Object[3];
            v54[0] = v29;
            v54[1] = "K";
            v54[2] = v52;
            v544 = InternalUtil.invokeMethodHandle();
            v544 = InternalUtil.spreadOf();
            v60 = NewGlobalRef(v544);
            v544 = sub_46EF4360ED20(a1, 66218, v60);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        return null;
        v23 = Long.valueOf(Qo.a ^ 0x51F7DA7CB444);
        // [invalid target] Qo.a ^ 0x51F7DA7CB444[0] = /*value unresolved*/ null;
        if (v18 != 0) {
            return null;
        }
        if (String.class == 0) {
            v82 = NativeSupport.exceptionOccurred();
            v84 = env;
            if (RuntimeException.class == 0) {
                // goto LABEL_359;
            }
            if ((NativeSupport.raw(a1, v82, RuntimeException.class)) == 0) {
                v86 = v82 instanceof RuntimeException;
                // label LABEL_102:
                if (v86 == 0) {
                    // goto LABEL_490;
                }
                // goto LABEL_103;
            }
            // label LABEL_82:
            if (((int)(NativeSupport.raw(66220, v544))) != 0) {
                // label LABEL_83:
                v93 = env;
                if (Object.class == 0) {
                    v102 = NativeSupport.raw(a1);
                    // goto LABEL_100;
                }
                v94 = NativeSupport.raw(a1, 3, Object.class, 0);
                v94[0] = v82;
                // label LABEL_89:
                v102 = NativeSupport.exceptionOccurred();
                // label LABEL_100:
                v107 = env;
                if (RuntimeException.class == 0) {
                    // goto LABEL_489;
                }
                v86 = NativeSupport.raw(a1, v102, RuntimeException.class);
                // goto LABEL_102;
                v100 = v96.method();
                v94[1] = v100;
                v101 = String.class.method();
                v94[2] = v101;
                v222 = InternalUtil.invokeSpread();
                if (v222 != 0) {
                    Throw();
                } else {
                    v225 = env;
                    if (NullPointerException.class == 0) {
                        v102 = NativeSupport.raw(a1);
                        // goto LABEL_100;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_89;
                // goto LABEL_93;
            }
            if (Object.class == 0) {
                // goto LABEL_93;
            }
            if (lookup == 0) {
                // goto LABEL_93;
            }
            v104 = Object.lookup();
            // goto LABEL_93;
            v190 = env;
            if (Class.class == 0) {
                // goto LABEL_191;
            }
            v191 = NativeSupport.raw(a1, 3, Class.class, 0);
            v190 = env;
            // label LABEL_191:
            v105 = NativeSupport.raw(a1);
            // goto LABEL_94;
            NativeSupport.raw(a1, v191, 2, v194);
            if (methodType == 0) {
                // goto LABEL_93;
            }
            v198 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_93;
            }
            // goto LABEL_93;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_93;
            }
            v200 = env;
            if (self.findStatic == 0) {
                v105 = NativeSupport.raw(a1);
                // goto LABEL_94;
            }
            v531 = NativeSupport.raw(a1, "c");
            v104.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_93:
                v105 = NativeSupport.exceptionOccurred();
                // label LABEL_94:
                v107 = env;
                if (RuntimeException.class == 0) {
                    // goto LABEL_489;
                }
                if ((NativeSupport.raw(a1, v105, RuntimeException.class)) == 0) {
                    // goto LABEL_490;
                }
                // goto LABEL_103;
            }
            if (RuntimeException.class == 0) {
                // label LABEL_392:
                NativeSupport.exceptionOccurred();
                // goto LABEL_360;
            }
            v206 = env;
            v207 = NativeSupport.raw(a1, 3, Class.class, 0, v531, v198, MethodHandles.Lookup.class, v544);
            v206 = env;
            NativeSupport.raw(a1, v207, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_190;
            }
            v212 = env;
            if (Long.TYPE == 0) {
                v218 = NativeSupport.raw(a1);
                // goto LABEL_241;
            }
            v214 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v207[1] = v214;
            v207[2] = Long.TYPE;
            // label LABEL_190:
            // label LABEL_241:
            if ((v218 instanceof RuntimeException) == 0) {
                // goto LABEL_422;
            }
            // label LABEL_104:
            if (((int)(NativeSupport.raw(66223, v544))) == 0) {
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
                v149[1] = "K";
                v149[2] = v147;
                v544 = InternalUtil.invokeMethodHandle();
                v544 = InternalUtil.spreadOf();
                v155 = NewGlobalRef(v544);
                v544 = sub_46EF4360ED20(a1, 66223, v155);
            }
            v110 = new Object[3];
            v110[0] = v218;
            v115 = Long.valueOf();
            v110[1] = v115;
            v116 = Long.valueOf();
            v110[2] = v116;
            v120 = InternalUtil.invokeSpread();
            if (v120 == 0) {
                // goto LABEL_200;
            }
            // label LABEL_115:
            v121 = env;
            // label LABEL_491:
            NativeSupport.raw(a1);
            return null;
            v206 = env;
            v259 = NativeSupport.raw(a1, 3, Object.class, 0, v207);
            v259[0] = v104;
            v259[1] = "K";
            v259[2] = v217;
            v544 = InternalUtil.invokeMethodHandle();
            v544 = InternalUtil.spreadOf();
            v265 = NewGlobalRef(v544);
            v544 = sub_46EF4360ED20(a1, 66220, v265);
            // goto LABEL_83;
            // goto LABEL_190;
            v218 = NativeSupport.raw(a1);
            // goto LABEL_241;
        }
        if (self.isBlank == 0) {
            // goto LABEL_79;
        }
        if (v120 == 0) {
            v88 = env;
            if (NullPointerException.class == 0) {
                v89 = NativeSupport.raw(a1);
                // label LABEL_80:
                v84 = env;
                if (RuntimeException.class == 0) {
                    // goto LABEL_359;
                }
                if ((NativeSupport.raw(a1, v89, RuntimeException.class)) == 0) {
                    if ((v89 instanceof RuntimeException) == 0) {
                        // goto LABEL_490;
                    }
                    // label LABEL_103:
                    // goto LABEL_104;
                }
                // goto LABEL_82;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_79:
            v89 = NativeSupport.exceptionOccurred();
            // goto LABEL_80;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_79;
        }
        if (((int)((int)(v89.isBlank()))) == 0) {
            return null;
        }
        if (((int)(NativeSupport.raw(66224, v544))) == 0) {
            v157 = Object.lookup();
            return null;
            v159 = new Class[3];
            v159[0] = MethodHandles.Lookup.class;
            v159[1] = String.class;
            v159[2] = MethodType.class;
            v166 = MethodType.methodType();
            return null;
            v547 = v157.findStatic();
            return null;
            v171 = new Class[2];
            v177 = GetStaticObjectField(Long.class);
            v171[0] = v177;
            v171[1] = Long.TYPE;
            v180 = MethodType.methodType();
            v182 = new Object[3];
            v182[0] = v157;
            v182[1] = "K";
            v182[2] = v180;
            v544 = InternalUtil.invokeMethodHandle();
            v544 = InternalUtil.spreadOf();
            v188 = NewGlobalRef(v544);
            v544 = sub_46EF4360ED20(a1, 66224, v188);
        }
        v63 = new Object[2];
        v68 = Long.valueOf();
        v63[0] = v68;
        v69 = Long.valueOf();
        v63[1] = v69;
        v73 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(66226, v544))) == 0) {
            v227 = Object.lookup();
            return null;
            v229 = new Class[3];
            v229[0] = MethodHandles.Lookup.class;
            v229[1] = String.class;
            v229[2] = MethodType.class;
            v235 = MethodType.methodType();
            return null;
            v227.findStatic();
            return null;
            v240 = new Class[3];
            v243 = env;
            NativeSupport.raw(a1, v240, 0, Object.class);
            v240[1] = Long.TYPE;
            v240[2] = Long.TYPE;
            v251 = MethodType.methodType();
            v253 = new Object[3];
            v253[0] = v227;
            v253[1] = "F";
            v253[2] = v251;
            v544 = InternalUtil.invokeMethodHandle();
            v544 = InternalUtil.spreadOf();
            v257 = NewGlobalRef(v544);
            v544 = sub_46EF4360ED20(a1, 66226, v257);
        }
        v75 = new Object[3];
        v75[0] = v73;
        v80 = Long.valueOf();
        v75[1] = v80;
        v81 = Long.valueOf();
        v75[2] = v81;
        v271 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(66227, v544))) != 0) {
            // goto LABEL_248;
        }
        if (Object.class == 0) {
            // goto LABEL_315;
        }
        if (lookup == 0) {
            // goto LABEL_315;
        }
        v343 = Object.lookup();
        // goto LABEL_315;
        v274 = env;
        if (Class.class == 0) {
            // goto LABEL_342;
        }
        v346 = NativeSupport.raw(a1, 3, Class.class, 0);
        v274 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_342;
        }
        NativeSupport.raw(a1, v346, 0, MethodHandles.Lookup.class);
        v274 = env;
        if (String.class == 0) {
            // goto LABEL_342;
        }
        NativeSupport.raw(a1, v346, 1, String.class);
        v274 = env;
        if (MethodType.class == 0) {
            // goto LABEL_342;
        }
        NativeSupport.raw(a1, v346, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_315;
        }
        v352 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        // goto LABEL_315;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_315;
        }
        v354 = env;
        if (self.findStatic == 0) {
            v344 = NativeSupport.raw(a1);
            // label LABEL_343:
            v84 = env;
            if ((NativeSupport.raw(a1, v344, RuntimeException.class)) == 0) {
                if ((v344 instanceof RuntimeException) == 0) {
                    // goto LABEL_490;
                }
                // label LABEL_396:
                // label LABEL_409:
                if (((int)(NativeSupport.raw(66232, v544))) == 0) {
                    v454 = Object.lookup();
                    return null;
                    v456 = new Class[3];
                    v456[0] = MethodHandles.Lookup.class;
                    v456[1] = String.class;
                    v456[2] = MethodType.class;
                    v463 = MethodType.methodType();
                    return null;
                    v454.findStatic();
                    return null;
                    v468 = new Class[3];
                    v468[0] = Object.class;
                    v468[1] = Long.TYPE;
                    v468[2] = Long.TYPE;
                    v477 = MethodType.methodType();
                    v479 = new Object[3];
                    v479[0] = v454;
                    v479[1] = "K";
                    v479[2] = v477;
                    v544 = InternalUtil.invokeMethodHandle();
                    v544 = InternalUtil.spreadOf();
                    v485 = NewGlobalRef(v544);
                    v544 = sub_46EF4360ED20(a1, 66232, v485);
                }
                v442 = new Object[3];
                v442[0] = v344;
                // label LABEL_412:
                v447 = Long.valueOf();
                v442[1] = v447;
                v448 = Long.valueOf();
                v442[2] = v448;
                v452 = InternalUtil.invokeSpread();
                if (v452 == 0) {
                    // goto LABEL_420;
                }
                // goto LABEL_115;
            }
            if (((int)(NativeSupport.raw(66229, v544))) != 0) {
                // label LABEL_346:
                v384 = env;
                v385 = NativeSupport.raw(a1, 3, Object.class, 0);
                v385[0] = v344;
                v391 = Long.valueOf();
                v385[1] = v391;
                v392 = Long.valueOf();
                v385[2] = v392;
                v396 = InternalUtil.invokeSpread();
                if (v396 != 0) {
                    Throw();
                } else {
                    v438 = env;
                    if (NullPointerException.class == 0) {
                        v399 = NativeSupport.raw(a1);
                        // goto LABEL_394;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_366;
                // goto LABEL_393;
            }
            // label LABEL_366:
            v399 = NativeSupport.exceptionOccurred();
            // label LABEL_394:
            v107 = env;
            if (RuntimeException.class == 0) {
                // goto LABEL_489;
            }
            if ((NativeSupport.raw(a1, v399, RuntimeException.class)) == 0) {
                // goto LABEL_490;
            }
            // goto LABEL_396;
            v384 = env;
            if (Class.class == 0) {
                // goto LABEL_393;
            }
            v401 = NativeSupport.raw(a1, 3, Class.class, 0);
            v384 = env;
            // label LABEL_393:
            v399 = NativeSupport.raw(a1);
            // goto LABEL_394;
            NativeSupport.raw(a1, v401, 2, v404);
            if (methodType == 0) {
                // goto LABEL_366;
            }
            v408 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_366;
            }
            // goto LABEL_366;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_366;
            }
            v410 = env;
            if (self.findStatic == 0) {
                v399 = NativeSupport.raw(a1);
                // goto LABEL_394;
            }
            v538 = NativeSupport.raw(a1, "c");
            v398.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_366;
            }
            v416 = env;
            v417 = NativeSupport.raw(a1, 3, Class.class, 0, v538, v408, MethodHandles.Lookup.class);
            v416 = env;
            NativeSupport.raw(a1, v417, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_391;
            }
            v422 = env;
            if (Long.TYPE == 0) {
                v435 = NativeSupport.raw(a1);
                // label LABEL_407:
                if ((v435 instanceof RuntimeException) != 0) {
                    // goto LABEL_409;
                }
                // label LABEL_422:
                v121 = env;
                // goto LABEL_491;
            }
            v424 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v417[1] = v424;
            v417[2] = Long.TYPE;
            // label LABEL_391:
            // goto LABEL_407;
            v416 = env;
            v429 = NativeSupport.raw(a1, 3, Object.class, 0, v417);
            v429[0] = v398;
            v429[1] = "K";
            v429[2] = v427;
            v544 = InternalUtil.invokeMethodHandle();
            v544 = InternalUtil.spreadOf();
            v486 = NewGlobalRef(v544);
            v544 = sub_46EF4360ED20(a1, 66229, v486);
            // goto LABEL_346;
            // goto LABEL_391;
            v435 = NativeSupport.raw(a1);
            // goto LABEL_407;
            // goto LABEL_392;
            // label LABEL_359:
            NativeSupport.raw(a1);
            // label LABEL_360:
            // goto LABEL_490;
        }
        NativeSupport.raw(a1, "c");
        v547 = v343.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        if (Boolean.class == 0) {
            // goto LABEL_315;
        }
        v360 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_398;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v274 = env;
        if (Class.class == 0) {
            // goto LABEL_342;
        }
        v362 = NativeSupport.raw(a1, 3, Class.class, 0);
        v274 = env;
        if (Object.class == 0) {
            // goto LABEL_342;
        }
        NativeSupport.raw(a1, v362, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_315:
            v344 = NativeSupport.exceptionOccurred();
            // goto LABEL_343;
        }
        v360 = env;
        if (Long.TYPE == 0) {
            // label LABEL_398:
            v344 = NativeSupport.raw(a1);
            // goto LABEL_343;
        }
        v368 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v362[1] = v368;
        v362[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_315;
        }
        v371 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        v274 = env;
        if (Object.class == 0) {
            // goto LABEL_342;
        }
        v373 = NativeSupport.raw(a1, 3, Object.class, 0, v362, v352);
        v373[0] = v343;
        v373[1] = "F";
        v373[2] = v371;
        if (InternalUtil.class == 0) {
            // goto LABEL_315;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_315;
        }
        v544 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_315;
        }
        v544 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        v379 = NewGlobalRef(v544);
        v544 = sub_46EF4360ED20(a1, 66227, v379);
        // label LABEL_248:
        v274 = env;
        if (Object.class == 0) {
            // label LABEL_342:
            v344 = NativeSupport.raw(a1);
            // goto LABEL_343;
        }
        v275 = NativeSupport.raw(a1, 3, Object.class, 0, v75);
        v275[0] = v435;
        if (Long.class == 0) {
            // goto LABEL_315;
        }
        if (Long.class == 0) {
            // goto LABEL_315;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_315;
        }
        v281 = Long.valueOf();
        v275[1] = v281;
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        v282 = Long.valueOf();
        v275[2] = v282;
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_315;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_315;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_315;
        }
        v286 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        if (Boolean.class == 0) {
            // goto LABEL_315;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_315;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        if (((int)((int)(v286.booleanValue()))) == 0) {
        // [invalid target] (int)(v286.booleanValue()) = 0;
            // goto LABEL_400;
        }
        if (((int)(NativeSupport.raw(66234, v544))) == 0) {
            v289 = Object.lookup();
            return null;
            v291 = new Class[3];
            v291[0] = MethodHandles.Lookup.class;
            v291[1] = String.class;
            v291[2] = MethodType.class;
            v297 = MethodType.methodType();
            return null;
            v547 = v289.findStatic();
            return null;
            v302 = new Class[3];
            v302[0] = Object.class;
            v302[1] = Long.TYPE;
            v302[2] = Long.TYPE;
            v311 = MethodType.methodType();
            v313 = new Object[3];
            v313[0] = v289;
            v313[1] = "F";
            v313[2] = v311;
            v544 = InternalUtil.invokeMethodHandle();
            v544 = InternalUtil.spreadOf();
            v319 = NewGlobalRef(v544);
            v544 = sub_46EF4360ED20(a1, 66234, v319);
        }
        v321 = new Object[3];
        v321[0] = v271;
        v326 = Long.valueOf();
        v321[1] = v326;
        v327 = Long.valueOf();
        v321[2] = v327;
        v331 = InternalUtil.invokeSpread();
        if (v331 == 0) {
            // label LABEL_400:
            if (((int)(NativeSupport.raw(66236, v551))) != 0) {
                return null;
            }
            v487 = NativeSupport.newString(0);
            v551 = v487.intern();
            v525 = NewGlobalRef(v551);
            sub_46EF4360ED20(a1, 66236, v525);
            return null;
            v489 = NativeSupport.exceptionOccurred();
            v107 = env;
            if ((NativeSupport.raw(a1, v489, RuntimeException.class)) != 0) {
                if (((int)(NativeSupport.raw(66237, v544))) == 0) {
                    v492 = Object.lookup();
                    return null;
                    v494 = new Class[3];
                    v494[0] = MethodHandles.Lookup.class;
                    v494[1] = String.class;
                    v494[2] = MethodType.class;
                    v501 = MethodType.methodType();
                    return null;
                    v492.findStatic();
                    return null;
                    v506 = new Class[3];
                    v506[0] = Object.class;
                    v506[1] = Long.TYPE;
                    v506[2] = Long.TYPE;
                    v515 = MethodType.methodType();
                    v517 = new Object[3];
                    v517[0] = v492;
                    v517[1] = "K";
                    v517[2] = v515;
                    v544 = InternalUtil.invokeMethodHandle();
                    v544 = InternalUtil.spreadOf();
                    v523 = NewGlobalRef(v544);
                    v544 = sub_46EF4360ED20(a1, 66237, v523);
                }
                v442 = new Object[3];
                v442[0] = v489;
                // goto LABEL_412;
            }
            // label LABEL_490:
            v121 = env;
            // goto LABEL_491;
            // label LABEL_489:
            NativeSupport.raw(a1);
            // goto LABEL_490;
        }
        if (v489 == 0) {
            // label LABEL_420:
            // label LABEL_200:
            return null;
        }
        v489[0] = /*value unresolved*/ null;
        v338 = Long.valueOf(v489);
        v489[0] = /*value unresolved*/ null;
    }

    // native EA: 0x46ef3f811140  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private static String S(Object[] arg0) {
            byte v7;
            long v14;
            long v19;
            long v20;
            long v24;
            long v26;
            long v27;
            long v33;
            long v34;
            long v38;
            long v40;
            long v42;
            long v48;
            long v50;
            long v57;
            long v62;
            long v68;
            long v71;
            long v73;
            long v79;
            long v81;
            long v82;
            long v84;
            long v86;
            long v87;
            long v94;
            long v96;
            long v100;
            long v104;
            long v107;
            long v110;
            long v112;
            long v118;
            long v121;
            long v127;
            long v128;
            long v132;
            long v136;
            long v142;
            long v143;
            long v147;
            long v150;
            long v152;
            long v158;
            long v163;
            long v168;
            long v172;
            long v174;
            long v180;
            long v182;
            long v183;
            long v189;
            long v190;
            long v194;
            byte v196;
            long v198;
            long v200;
            long v206;
            long v214;
            long v220;
            long v223;
            long v225;
            long v231;
            long v233;
            long v234;
            long v235;
            long v237;
            long v241;
            long v247;
            long v249;
            long v255;
            long v257;
            long v263;
            long v266;
            long v268;
            long v274;
            long v277;
            long v280;
            long v286;
            long v287;
            long v291;
            long v293;
            long v295;
            long v299;
            long v300;
            long v302;
            long v308;
            long v310;
            long v316;
            long v317;
            long v322;
            long v324;
            long v327;
            long v329;
            long v335;
            long v337;
            long v339;
            long v346;
            long v351;
            long v355;
            long v359;
            long v361;
            long v363;
            long v369;
            long v371;
            long v375;
            long v379;
            long v385;
            long v387;
            long v389;
            long v399;
            long v405;
            long v409;
            long v410;
            long v412;
            long v415;
            long v421;
            long v424;
            long v428;
            long v434;
            long v436;
            long v439;
            long v443;
            long v445;
            long v447;
            long v449;
            long v451;
            long v456;
            long v457;
            long v458;
            long v460;
            long v461;
            long v462;

        if (arg0 == 0) {
            // label LABEL_34:
            // goto LABEL_37;
        }
        if (arg0.length <= 0) {
            // goto LABEL_37;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_37:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_34;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(66238, v456))) == 0) {
            v48 = Object.lookup();
            return null;
            v50 = new Class[3];
            v50[0] = MethodHandles.Lookup.class;
            v50[1] = String.class;
            v50[2] = MethodType.class;
            v57 = MethodType.methodType();
            v457 = v48.findStatic();
            return null;
            v62 = new Class[2];
            v68 = GetStaticObjectField(Long.class);
            v62[0] = v68;
            v62[1] = Long.TYPE;
            v71 = MethodType.methodType();
            v73 = new Object[3];
            v73[0] = v48;
            v73[1] = "K";
            v73[2] = v71;
            v456 = InternalUtil.invokeMethodHandle();
            v456 = InternalUtil.spreadOf();
            v79 = NewGlobalRef(v456);
            v456 = sub_46EF4360ED20(a1, 66238, v79);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(66239, v456))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_69;
            }
            if (lookup == 0) {
                // goto LABEL_69;
            }
            v81 = Object.lookup();
            // goto LABEL_69;
            v86 = env;
            if (Class.class == 0) {
                // goto LABEL_387;
            }
            v87 = NativeSupport.raw(a1, 3, Class.class, 0);
            v86 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_387;
            }
            NativeSupport.raw(a1, v87, 0, MethodHandles.Lookup.class);
            v86 = env;
            if (String.class == 0) {
                // goto LABEL_387;
            }
            NativeSupport.raw(a1, v87, 1, String.class);
            v86 = env;
            if (MethodType.class == 0) {
                // goto LABEL_387;
            }
            NativeSupport.raw(a1, v87, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_69;
            }
            v94 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_69;
            }
            // goto LABEL_69;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_69;
            }
            v96 = env;
            if (self.findStatic == 0) {
                // goto LABEL_388;
            }
            v443 = NativeSupport.raw(a1, "c");
            v457 = v81.findStatic();
            // goto LABEL_69;
            v86 = env;
            if (Class.class == 0) {
                // goto LABEL_387;
            }
            v100 = NativeSupport.raw(a1, 2, Class.class, 0, v443, v94);
            if (Long.class == 0) {
                // goto LABEL_69;
            }
            v104 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_389;
            }
            v107 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v100[0] = v107;
            v100[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_69;
            }
            v110 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_69;
            }
            v86 = env;
            if (Object.class == 0) {
                // goto LABEL_387;
            }
            v112 = NativeSupport.raw(a1, 3, Object.class, 0, v100);
            v112[0] = v81;
            v112[1] = "\u00a5";
            v112[2] = v110;
            if (InternalUtil.class == 0) {
                // goto LABEL_69;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_69;
            }
            v456 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_69;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_69;
            }
            v456 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_69;
            }
            v118 = NewGlobalRef(v456);
            v456 = sub_46EF4360ED20(a1, 66239, v118);
        }
        v26 = env;
        if (Object.class == 0) {
            // goto LABEL_374;
        }
        v27 = NativeSupport.raw(a1, 2, Object.class, 0, v14);
        if (Long.class == 0) {
            // goto LABEL_262;
        }
        if (Long.class == 0) {
            // goto LABEL_262;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_262;
        }
        v33 = Long.valueOf();
        v27[0] = v33;
        if (NativeSupport.hasException()) {
            // goto LABEL_69;
        }
        v34 = Long.valueOf();
        v27[1] = v34;
        if (NativeSupport.hasException()) {
            // goto LABEL_69;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_262;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_262;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_262;
        }
        v38 = InternalUtil.invokeSpread();
        v40 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_33:
            v42 = NativeSupport.raw(a1);
            // goto LABEL_70;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_69;
        }
        if (((int)(NativeSupport.raw(66241, v456))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_69;
            }
            if (lookup == 0) {
                // goto LABEL_69;
            }
            v150 = Object.lookup();
            // goto LABEL_69;
            v86 = env;
            if (Class.class == 0) {
                // goto LABEL_387;
            }
            v152 = NativeSupport.raw(a1, 3, Class.class, 0);
            v86 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_387;
            }
            NativeSupport.raw(a1, v152, 0, MethodHandles.Lookup.class);
            v86 = env;
            if (String.class == 0) {
                // goto LABEL_387;
            }
            NativeSupport.raw(a1, v152, 1, String.class);
            v86 = env;
            if (MethodType.class == 0) {
                // goto LABEL_387;
            }
            NativeSupport.raw(a1, v152, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_69;
            }
            v158 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_69;
            }
            // goto LABEL_69;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_69;
            }
            v96 = env;
            if (self.findStatic == 0) {
                // goto LABEL_388;
            }
            v445 = NativeSupport.raw(a1, "c");
            v150.findStatic();
            // goto LABEL_69;
            v86 = env;
            if (Class.class == 0) {
                // goto LABEL_387;
            }
            v163 = NativeSupport.raw(a1, 3, Class.class, 0, v445, v158);
            v86 = env;
            if (Object.class == 0) {
                // goto LABEL_387;
            }
            NativeSupport.raw(a1, v163, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_69;
            }
            v104 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_389;
            }
            v168 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v163[1] = v168;
            v163[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_69;
            }
            v172 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_69;
            }
            v86 = env;
            if (Object.class == 0) {
                // goto LABEL_387;
            }
            v174 = NativeSupport.raw(a1, 3, Object.class, 0, v163);
            v174[0] = v150;
            v174[1] = "F";
            v174[2] = v172;
            if (InternalUtil.class == 0) {
                // goto LABEL_69;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_69;
            }
            v456 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_69;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_69;
            }
            v456 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_69;
            }
            v180 = NewGlobalRef(v456);
            v456 = sub_46EF4360ED20(a1, 66241, v180);
        }
        v26 = env;
        if (Object.class == 0) {
            // goto LABEL_374;
        }
        v121 = NativeSupport.raw(a1, 3, Object.class, 0, v27);
        v121[0] = v38;
        if (Long.class == 0) {
            // goto LABEL_262;
        }
        if (Long.class == 0) {
            // goto LABEL_262;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_262;
        }
        v127 = Long.valueOf();
        v121[1] = v127;
        if (NativeSupport.hasException()) {
            // goto LABEL_69;
        }
        v128 = Long.valueOf();
        v121[2] = v128;
        if (NativeSupport.hasException()) {
            // goto LABEL_69;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_262;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_262;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_262;
        }
        v132 = InternalUtil.invokeSpread();
        v40 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_33;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_69;
        }
        if (v24 == 0) {
            if (v132 == 0) {
                // goto LABEL_173;
            }
            if (((int)(NativeSupport.raw(66245, v456))) != 0) {
                // label LABEL_159:
                v182 = env;
                v183 = NativeSupport.raw(a1, 3, Object.class, 0, v121);
                v183[0] = v132;
                v189 = Long.valueOf();
                v183[1] = v189;
                v190 = Long.valueOf();
                v183[2] = v190;
                v194 = InternalUtil.invokeSpread();
                v196 = v194.booleanValue();
                if (v196 != 0) {
                    // goto LABEL_111;
                }
                // label LABEL_173:
                if (((int)(NativeSupport.raw(66248, v462))) != 0) {
                    return null;
                }
                v235 = NativeSupport.newString(0);
                v462 = v235.intern();
                v237 = NewGlobalRef(v462);
                // label LABEL_386:
                sub_46EF4360ED20(a1, 66248, v237);
                return null;
                // goto LABEL_262;
                // goto LABEL_207;
                // goto LABEL_238;
            }
            // label LABEL_207:
            v234 = NativeSupport.exceptionOccurred();
            // goto LABEL_239;
            v182 = env;
            v241 = NativeSupport.raw(a1, 3, Class.class, 0);
            v182 = env;
            NativeSupport.raw(a1, v241, 0, MethodHandles.Lookup.class);
            v182 = env;
            NativeSupport.raw(a1, v241, 1, String.class);
            v182 = env;
            NativeSupport.raw(a1, v241, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_207;
            }
            v247 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_207;
            }
            // goto LABEL_207;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_207;
            }
            v249 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, "c");
                v458 = v233.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_207;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_207;
                }
                v255 = env;
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v182 = env;
                if (Class.class == 0) {
                    // goto LABEL_238;
                }
                v257 = NativeSupport.raw(a1, 3, Class.class, 0);
                v182 = env;
                if (Object.class == 0) {
                    // goto LABEL_238;
                }
                NativeSupport.raw(a1, v257, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_207;
                }
                v255 = env;
                v263 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v257[1] = v263;
                v257[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_207;
                }
                v266 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_207;
                }
                v182 = env;
                v268 = NativeSupport.raw(a1, 3, Object.class, 0, v257, v247);
                v268[0] = v233;
                v268[1] = "F";
                v268[2] = v266;
                v456 = InternalUtil.invokeMethodHandle();
                v456 = InternalUtil.spreadOf();
                v274 = NewGlobalRef(v456);
                v456 = sub_46EF4360ED20(a1, 66245, v274);
                // goto LABEL_159;
                // goto LABEL_207;
                // goto LABEL_238;
                v234 = NativeSupport.raw(a1);
            } else {
                v234 = NativeSupport.raw(a1);
            }
            // label LABEL_239:
            v277 = env;
            if (RuntimeException.class != 0) {
                if ((NativeSupport.raw(a1, v234, RuntimeException.class)) != 0) {
                    if (((int)(NativeSupport.raw(66247, v456))) != 0) {
                        // goto LABEL_242;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_262;
                    }
                    if (lookup == 0) {
                        // goto LABEL_262;
                    }
                    v299 = Object.lookup();
                    // goto LABEL_262;
                    v26 = env;
                    if (Class.class == 0) {
                        // goto LABEL_374;
                    }
                    v302 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v26 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_374;
                    }
                    NativeSupport.raw(a1, v302, 0, MethodHandles.Lookup.class);
                    v26 = env;
                    if (String.class == 0) {
                        // goto LABEL_374;
                    }
                    NativeSupport.raw(a1, v302, 1, String.class);
                    v26 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_374;
                    }
                    NativeSupport.raw(a1, v302, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_262;
                    }
                    v308 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_262;
                    }
                    // goto LABEL_262;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_262;
                    }
                    v310 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_403;
                    }
                    v447 = NativeSupport.raw(a1, "c");
                    v457 = v299.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_262;
                    }
                    if (RuntimeException.class == 0) {
                        v82 = NativeSupport.exceptionOccurred();
                        // goto LABEL_380;
                    }
                    v316 = env;
                    v317 = NativeSupport.raw(a1, 3, Class.class, 0, v447, v308);
                    v316 = env;
                    NativeSupport.raw(a1, v317, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_287;
                    }
                    v322 = env;
                    if (Long.TYPE == 0) {
                        v335 = NativeSupport.raw(a1);
                        // goto LABEL_400;
                    }
                    v324 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v317[1] = v324;
                    v317[2] = Long.TYPE;
                    // label LABEL_287:
                    // goto LABEL_400;
                    v316 = env;
                    v329 = NativeSupport.raw(a1, 3, Object.class, 0, v317);
                    v329[0] = v299;
                    v329[1] = "K";
                    v329[2] = v327;
                    v456 = InternalUtil.invokeMethodHandle();
                    v456 = InternalUtil.spreadOf();
                    v439 = NewGlobalRef(v456);
                    v456 = sub_46EF4360ED20(a1, 66247, v439);
                    // label LABEL_242:
                    v26 = env;
                    if (Object.class == 0) {
                        // goto LABEL_374;
                    }
                    v280 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v280[0] = v234;
                    if (Long.class == 0) {
                        // goto LABEL_262;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_262;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_262;
                    }
                    v286 = Long.valueOf();
                    v280[1] = v286;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_262;
                    }
                    v287 = Long.valueOf();
                    v280[2] = v287;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_262;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_262;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_262;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_262;
                    }
                    v291 = InternalUtil.invokeSpread();
                    v293 = env;
                    if ((NativeSupport.raw(a1)) != 0) {
                        // goto LABEL_262;
                    }
                    if (v291 != 0) {
                        Throw(v291);
                        // goto LABEL_262;
                    }
                    v409 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_262;
                    // label LABEL_406:
                    v300 = NativeSupport.raw(a1);
                    // label LABEL_375:
                    v84 = env;
                    if ((NativeSupport.raw(a1, v300, RuntimeException.class)) != 0) {
                        // goto LABEL_377;
                    }
                    // label LABEL_380:
                    v295 = env;
                    // goto LABEL_381;
                    // label LABEL_379:
                    NativeSupport.raw(a1);
                    // goto LABEL_380;
                    // goto LABEL_373;
                    // goto LABEL_287;
                    v335 = NativeSupport.raw(a1);
                    // label LABEL_400:
                    if ((v335 instanceof RuntimeException) == 0) {
                        // goto LABEL_380;
                    }
                    // goto LABEL_377;
                }
                if ((v234 instanceof RuntimeException) != 0) {
                    // goto LABEL_377;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v295 = env;
            // label LABEL_381:
            NativeSupport.raw(a1, v234);
            return null;
            // label LABEL_238:
            v234 = NativeSupport.raw(a1);
            // goto LABEL_239;
        }
        // label LABEL_111:
        if (((int)(NativeSupport.raw(66250, v456))) != 0) {
            // goto LABEL_112;
        }
        if (Object.class == 0) {
            // goto LABEL_69;
        }
        if (lookup == 0) {
            // goto LABEL_69;
        }
        v198 = Object.lookup();
        // goto LABEL_69;
        v86 = env;
        if (Class.class == 0) {
            // goto LABEL_387;
        }
        v200 = NativeSupport.raw(a1, 3, Class.class, 0);
        v86 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_387;
        }
        NativeSupport.raw(a1, v200, 0, MethodHandles.Lookup.class);
        v86 = env;
        if (String.class == 0) {
            // goto LABEL_387;
        }
        NativeSupport.raw(a1, v200, 1, String.class);
        v86 = env;
        if (MethodType.class == 0) {
            // goto LABEL_387;
        }
        NativeSupport.raw(a1, v200, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_69;
        }
        v206 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_69;
        }
        // goto LABEL_69;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_69;
        }
        v96 = env;
        if (self.findStatic == 0) {
            // goto LABEL_388;
        }
        NativeSupport.raw(a1, "c");
        v458 = v198.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_69;
        }
        if (Integer.class == 0) {
            // goto LABEL_69;
        }
        v104 = env;
        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v86 = env;
        if (Class.class == 0) {
            // goto LABEL_387;
        }
        v214 = NativeSupport.raw(a1, 3, Class.class, 0);
        v86 = env;
        if (Object.class == 0) {
            // goto LABEL_387;
        }
        NativeSupport.raw(a1, v214, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_69;
        }
        v104 = env;
        v220 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v214[1] = v220;
        v214[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_69;
        }
        v223 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_69;
        }
        v86 = env;
        if (Object.class == 0) {
            // goto LABEL_387;
        }
        v225 = NativeSupport.raw(a1, 3, Object.class, 0, v214, v206);
        v225[0] = v198;
        v225[1] = "F";
        v225[2] = v223;
        if (InternalUtil.class == 0) {
            // goto LABEL_69;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_69;
        }
        v456 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_69;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_69;
        }
        v456 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_69;
        }
        v231 = NewGlobalRef(v456);
        v456 = sub_46EF4360ED20(a1, 66250, v231);
        // label LABEL_112:
        v26 = env;
        if (Object.class == 0) {
            // goto LABEL_374;
        }
        v136 = NativeSupport.raw(a1, 3, Object.class, 0);
        v136[0] = v132;
        if (Long.class == 0) {
            // goto LABEL_262;
        }
        if (Long.class == 0) {
            // goto LABEL_262;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_262;
        }
        v142 = Long.valueOf();
        v136[1] = v142;
        if (NativeSupport.hasException()) {
            // goto LABEL_69;
        }
        v143 = Long.valueOf();
        v136[2] = v143;
        if (NativeSupport.hasException()) {
            // goto LABEL_69;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_262;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_262;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_262;
        }
        v147 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_69;
        }
        if (Integer.class == 0) {
            // goto LABEL_262;
        }
        if (self.intValue == 0) {
            // goto LABEL_262;
        }
        v457 = v147.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_69;
        }
        if ((v24 == 0) && (((int)v457) <= 0)) {
            if (((int)(NativeSupport.raw(66257, v461))) != 0) {
                return null;
            }
            v436 = NativeSupport.newString(0);
            v461 = v436.intern();
            v237 = NewGlobalRef(v461);
            // goto LABEL_386;
            // goto LABEL_262;
        }
        if (((int)(NativeSupport.raw(66253, v456))) != 0) {
            // label LABEL_319:
            v26 = env;
            if (Object.class == 0) {
                // goto LABEL_374;
            }
            v371 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_262;
            }
            if (Integer.class == 0) {
                // goto LABEL_262;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_262;
            }
            v375 = Integer.valueOf();
            v371[0] = v375;
            if (NativeSupport.hasException()) {
                // goto LABEL_262;
            }
            if (Long.class == 0) {
                // goto LABEL_262;
            }
            if (Long.class == 0) {
                // goto LABEL_262;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_262;
            }
            v379 = Long.valueOf();
            v371[1] = v379;
            if (NativeSupport.hasException()) {
                // goto LABEL_262;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_262;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_262;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_262;
            }
            v458 = InternalUtil.invokeSpread();
            v293 = env;
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_262;
            }
            if (((int)(NativeSupport.raw(66255, v456))) != 0) {
                // label LABEL_364:
                v26 = env;
                v424 = NativeSupport.raw(a1, 2, Object.class, 0, v371);
                v424[0] = v458;
                v428 = Integer.valueOf();
                v424[1] = v428;
                InternalUtil.invokeSpread();
                v293 = env;
                if ((NativeSupport.raw(a1)) == 0) {
                    return null;
                }
                // goto LABEL_262;
                // goto LABEL_373;
                // label LABEL_262:
                v300 = NativeSupport.exceptionOccurred();
                // goto LABEL_375;
                // goto LABEL_374;
            }
            if (Object.class == 0) {
                // goto LABEL_262;
            }
            if (lookup == 0) {
                // goto LABEL_262;
            }
            v385 = Object.lookup();
            v310 = env;
            v387 = NativeSupport.raw(a1, "\u0001\u0001");
            // goto LABEL_262;
            v26 = env;
            if (Class.class == 0) {
                // goto LABEL_374;
            }
            v389 = NativeSupport.raw(a1, 5, Class.class, 0);
            v26 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_374;
            }
            NativeSupport.raw(a1, v389, 0, MethodHandles.Lookup.class);
            v26 = env;
            if (String.class == 0) {
                // goto LABEL_374;
            }
            NativeSupport.raw(a1, v389, 1, String.class);
            v26 = env;
            if (MethodType.class == 0) {
                // goto LABEL_374;
            }
            NativeSupport.raw(a1, v389, 2, MethodType.class);
            v26 = env;
            if (String.class == 0) {
                // goto LABEL_374;
            }
            NativeSupport.raw(a1, v389, 3, String.class);
            v26 = env;
            if (Object[].class == 0) {
                // goto LABEL_374;
            }
            NativeSupport.raw(a1, v389, 4, Object[].class);
            if (MethodType.class == 0) {
                // goto LABEL_262;
            }
            if (MethodType.methodType == 0) {
                // goto LABEL_262;
            }
            v399 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_262;
            }
            // goto LABEL_262;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_262;
            }
            v310 = env;
            v451 = NativeSupport.raw(a1, "makeConcatWithConstants");
            v385.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_262;
            }
            if (String.class == 0) {
                // goto LABEL_262;
            }
            v26 = env;
            if (Class.class == 0) {
                // goto LABEL_374;
            }
            v405 = NativeSupport.raw(a1, 2, Class.class, 0, v451, v399);
            v405[0] = String.class;
            if (Integer.class == 0) {
                // goto LABEL_262;
            }
            v409 = env;
            v410 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v405[1] = v410;
            if (MethodType.class == 0) {
                // goto LABEL_262;
            }
            v412 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_262;
            }
            v26 = env;
            v415 = NativeSupport.raw(a1, 4, Object.class, 0, v405);
            v415[0] = v385;
            v415[1] = "makeConcatWithConstants";
            v415[2] = v412;
            v415[3] = v387;
            if (InternalUtil.class == 0) {
                // goto LABEL_262;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_262;
            }
            v456 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_262;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_262;
            }
            v456 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_262;
            }
            v421 = NewGlobalRef(v456);
            v456 = sub_46EF4360ED20(a1, 66255, v421);
            // goto LABEL_364;
            // label LABEL_374:
            v300 = NativeSupport.raw(a1);
            // goto LABEL_375;
            // goto LABEL_406;
            // label LABEL_403:
            v300 = NativeSupport.raw(a1);
            // goto LABEL_375;
            // label LABEL_373:
            v300 = NativeSupport.raw(a1);
            // goto LABEL_375;
        }
        if (Object.class == 0) {
            // goto LABEL_262;
        }
        if (lookup == 0) {
            // goto LABEL_262;
        }
        v337 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_69;
        }
        // goto LABEL_262;
        v86 = env;
        if (Class.class == 0) {
            // goto LABEL_387;
        }
        v339 = NativeSupport.raw(a1, 3, Class.class, 0);
        v86 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_387;
        }
        NativeSupport.raw(a1, v339, 0, MethodHandles.Lookup.class);
        v86 = env;
        if (String.class == 0) {
            // goto LABEL_387;
        }
        NativeSupport.raw(a1, v339, 1, String.class);
        v86 = env;
        if (MethodType.class == 0) {
            // goto LABEL_387;
        }
        NativeSupport.raw(a1, v339, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_69;
        }
        v346 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_69;
        }
        // goto LABEL_69;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_69;
        }
        v96 = env;
        v449 = NativeSupport.raw(a1, "a");
        v337.findStatic();
        // goto LABEL_69;
        v86 = env;
        v351 = NativeSupport.raw(a1, 2, Class.class, 0, v449, v346);
        if (Integer.class == 0) {
            // goto LABEL_69;
        }
        v104 = env;
        v355 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v351[0] = v355;
        if (Long.class == 0) {
            // goto LABEL_69;
        }
        v104 = env;
        v359 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v351[1] = v359;
        v361 = MethodType.methodType();
        v86 = env;
        v363 = NativeSupport.raw(a1, 3, Object.class, 0, v351);
        v363[0] = v337;
        v363[1] = "k";
        v363[2] = v361;
        v456 = InternalUtil.invokeMethodHandle();
        v456 = InternalUtil.spreadOf();
        v369 = NewGlobalRef(v456);
        v456 = sub_46EF4360ED20(a1, 66253, v369);
        // goto LABEL_319;
        // goto LABEL_69;
        // goto LABEL_387;
        // label LABEL_69:
        v42 = NativeSupport.exceptionOccurred();
        // goto LABEL_70;
        // goto LABEL_389;
        // label LABEL_387:
        v42 = NativeSupport.raw(a1);
        // goto LABEL_70;
        // label LABEL_388:
        v42 = NativeSupport.raw(a1);
        // goto LABEL_70;
        // label LABEL_389:
        v42 = NativeSupport.raw(a1);
        // label LABEL_70:
        v84 = env;
        if (RuntimeException.class == 0) {
            // goto LABEL_379;
        }
        if ((NativeSupport.raw(a1, v42, RuntimeException.class)) == 0) {
            // goto LABEL_380;
        }
        // label LABEL_377:
        if (((int)(NativeSupport.raw(66258, v460))) == 0) {
            v434 = NativeSupport.newString(0);
            v460 = v434.intern();
            v237 = NewGlobalRef(v460);
            // goto LABEL_386;
        }
    }

    // native EA: 0x46ef3f816010  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private static String U(Object[] arg0) {
            byte v12;
            long v15;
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
            long v67;
            long v69;
            long v72;
            long v73;
            long v77;
            long v78;
            long v84;
            long v85;
            long v89;
            long v91;
            long v93;
            long v100;
            long v102;
            long v108;
            long v109;
            long v114;
            long v116;
            long v119;
            long v120;
            byte v121;
            long v122;
            long v124;
            long v126;
            long v128;
            long v133;
            long v134;
            long v138;
            long v140;
            long v142;
            long v149;
            long v154;
            long v163;
            long v165;
            long v171;
            long v174;
            long v179;
            long v185;
            long v191;
            long v192;
            long v193;
            long v198;
            long v200;
            long v201;
            long v204;
            long v205;
            long v211;
            long v212;
            long v216;
            long v218;
            long v219;
            long v221;
            long v227;
            long v231;
            long v234;
            long v238;
            long v240;
            long v246;
            long v247;
            long v252;
            long v254;
            long v257;
            long v259;
            long v265;
            long v268;
            long v269;
            long v275;
            long v276;
            long v280;
            long v282;
            long v283;
            long v285;
            long v288;
            long v292;
            long v294;
            long v300;
            long v301;
            long v306;
            long v308;
            long v311;
            long v313;
            long v319;
            long v322;
            long v323;
            long v329;
            long v330;
            long v334;
            long v336;
            long v337;
            long v339;
            long v346;
            long v348;
            long v354;
            long v355;
            long v360;
            long v362;
            long v365;
            long v367;
            long v373;
            long v374;
            long v375;
            long v383;
            long v385;
            long v392;
            long v397;
            long v401;
            long v402;
            long v406;
            long v408;
            long v410;
            long v416;
            long v418;
            long v422;
            long v426;
            long v432;
            long v433;
            long v435;
            long v437;
            long v439;
            long v449;
            long v456;
            long v458;
            long v461;
            long v467;
            long v469;
            long v471;
            long v474;
            long v476;
            long v483;
            long v488;
            long v497;
            long v499;
            long v506;
            long v508;
            long v511;
            long v513;
            long v515;
            long v517;
            long v519;
            long v520;
            long v522;
            long v523;
            long v530;
            long v533;
            long v535;
            long v537;
            long v539;
            long v541;
            Object[] v545 = new Object[5];
            long v546;
            long v548;
            long v550;

        if (arg0 == 0) {
            // goto LABEL_189;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_190;
        }
        if ((arg0[1] instanceof String) == 0) {
            // label LABEL_29:
            // goto LABEL_190;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v12 = arg0[0] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_29;
        }
        if (arg0[0] == 0) {
            // label LABEL_189:
            // label LABEL_190:
            return null;
        }
        v15 = arg0[0].longValue();
        v19 = Qo.a ^ v15;
        if (((int)(NativeSupport.raw(66240, v546))) != 0) {
            // label LABEL_17:
            v21 = new Object[2];
            v26 = Long.valueOf();
            v21[0] = v26;
            v27 = Long.valueOf();
            v21[1] = v27;
            v31 = InternalUtil.invokeSpread();
            if (v31 != 0) {
                return null;
            }
            if (arg0[1] == 0) {
                // goto LABEL_109;
            }
            if (arg0[1] != 0) {
                if (NativeSupport.hasException()) {
                    v67 = NativeSupport.exceptionOccurred();
                    v69 = env;
                    if ((NativeSupport.raw(a1, v67, RuntimeException.class)) == 0) {
                        if ((v67 instanceof RuntimeException) == 0) {
                            // goto LABEL_534;
                        }
                        // goto LABEL_117;
                    }
                    // goto LABEL_71;
                    // goto LABEL_532;
                }
                if (((int)((int)(arg0[1].isBlank()))) != 0) {
                    // label LABEL_109:
                    if (((int)(NativeSupport.raw(66249, v550))) != 0) {
                        return null;
                    }
                    v122 = NativeSupport.newString(0);
                    v550 = v122.intern();
                    v174 = NewGlobalRef(v550);
                    sub_46EF4360ED20(a1, 66249, v174);
                    return null;
                    // goto LABEL_113;
                }
                return null;
                v179 = Long.valueOf(v19 ^ 0x256694C0010B);
        // [invalid target] v19 ^ 0x256694C0010B[0] = /*value unresolved*/ null;
                if (arg0[1] == 0) {
                    // goto LABEL_189;
                }
                arg0[1][0] = /*value unresolved*/ null;
                v185 = Qo.W(arg0[1]);
                if ((Qo.W(arg0[1])) != 0) {
                    if (Object.class == 0) {
                        // goto LABEL_184;
                    }
                    // goto LABEL_184;
                    if (Long.class == 0) {
                        // goto LABEL_184;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_184;
                    }
                    v191 = env;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_184;
                    }
                    v192 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] v19 ^ 0x7B777E895CA2[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_184;
                    }
                    v374 = Qo.W(arg0[1]).he();
                    v375 = Qo.W(arg0[1]).he();
                    if ((Qo.W(arg0[1]).he()) == 0) {
                        v506 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_184;
                        v193 = NativeSupport.raw(a1);
                        // label LABEL_185:
                        v69 = env;
                        if (RuntimeException.class == 0) {
                            // goto LABEL_532;
                        }
                        if ((NativeSupport.raw(a1, v193, RuntimeException.class)) == 0) {
                            if ((v193 instanceof RuntimeException) == 0) {
                                // goto LABEL_534;
                            }
                            // label LABEL_260:
                            // goto LABEL_261;
                        }
                        // label LABEL_202:
                        if (((int)(NativeSupport.raw(66254, v546))) != 0) {
                            // goto LABEL_203;
                        }
                        // label LABEL_219:
                        v219 = NativeSupport.exceptionOccurred();
                        // label LABEL_258:
                        v126 = env;
                        if (RuntimeException.class == 0) {
                            // goto LABEL_483;
                        }
                        if ((NativeSupport.raw(a1, v219, RuntimeException.class)) == 0) {
                            // goto LABEL_534;
                        }
                        // goto LABEL_260;
                        v204 = env;
                        if (Class.class == 0) {
                            // goto LABEL_257;
                        }
                        v231 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v204 = env;
                        // label LABEL_257:
                        v219 = NativeSupport.raw(a1);
                        // goto LABEL_258;
                        NativeSupport.raw(a1, v231, 2, v234);
                        if (methodType == 0) {
                            // goto LABEL_219;
                        }
                        v238 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_219;
                        }
                        // goto LABEL_219;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_219;
                        }
                        v240 = env;
                        if (self.findStatic == 0) {
                            v219 = NativeSupport.raw(a1);
                            // goto LABEL_258;
                        }
                        v533 = NativeSupport.raw(a1, "c");
                        v218.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_219;
                        }
                        if (RuntimeException.class == 0) {
                            // goto LABEL_351;
                        }
                        v246 = env;
                        v247 = NativeSupport.raw(a1, 3, Class.class, 0, v533, v238);
                        v246 = env;
                        NativeSupport.raw(a1, v247, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_256;
                        }
                        v252 = env;
                        if (Long.TYPE == 0) {
                            v265 = NativeSupport.raw(a1);
                            // goto LABEL_499;
                        }
                        v254 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v247[1] = v254;
                        v247[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_256;
                        }
                        v257 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_256;
                        }
                        v246 = env;
                        v259 = NativeSupport.raw(a1, 3, Object.class, 0, v247);
                        v259[0] = v218;
                        v259[1] = "K";
                        v259[2] = v257;
                        v546 = InternalUtil.invokeMethodHandle();
                        v546 = InternalUtil.spreadOf();
                        v511 = NewGlobalRef(v546);
                        v546 = sub_46EF4360ED20(a1, 66254, v511);
                        // label LABEL_203:
                        v204 = env;
                        v205 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v205[0] = v193;
                        v211 = Long.valueOf();
                        v205[1] = v211;
                        v212 = Long.valueOf();
                        v205[2] = v212;
                        v216 = InternalUtil.invokeSpread();
                        if (v216 != 0) {
                            Throw();
                        } else {
                            v508 = env;
                            if (NullPointerException.class == 0) {
                                v219 = NativeSupport.raw(a1);
                                // goto LABEL_258;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_219;
                        // goto LABEL_257;
                        // label LABEL_256:
                        v265 = NativeSupport.exceptionOccurred();
                        // label LABEL_499:
                        if ((v265 instanceof RuntimeException) == 0) {
                            // goto LABEL_512;
                        }
                        // label LABEL_261:
                        if (((int)(NativeSupport.raw(66256, v546))) != 0) {
                            // goto LABEL_262;
                        }
                        // label LABEL_278:
                        v283 = NativeSupport.exceptionOccurred();
                        // label LABEL_305:
                        v126 = env;
                        if (RuntimeException.class == 0) {
                            // goto LABEL_483;
                        }
                        if ((NativeSupport.raw(a1, v283, RuntimeException.class)) == 0) {
                            // goto LABEL_534;
                        }
                        // goto LABEL_307;
                        v268 = env;
                        if (Class.class == 0) {
                            // goto LABEL_304;
                        }
                        v285 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v268 = env;
                        // label LABEL_304:
                        v283 = NativeSupport.raw(a1);
                        // goto LABEL_305;
                        NativeSupport.raw(a1, v285, 2, v288);
                        if (methodType == 0) {
                            // goto LABEL_278;
                        }
                        v292 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_278;
                        }
                        // goto LABEL_278;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_278;
                        }
                        v294 = env;
                        if (self.findStatic == 0) {
                            v283 = NativeSupport.raw(a1);
                            // goto LABEL_305;
                        }
                        v535 = NativeSupport.raw(a1, "c");
                        v282.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_278;
                        }
                        if (RuntimeException.class == 0) {
                            // goto LABEL_351;
                        }
                        v300 = env;
                        v301 = NativeSupport.raw(a1, 3, Class.class, 0, v535, v292);
                        v300 = env;
                        NativeSupport.raw(a1, v301, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_303;
                        }
                        v306 = env;
                        if (Long.TYPE == 0) {
                            v319 = NativeSupport.raw(a1);
                            // goto LABEL_506;
                        }
                        v308 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v301[1] = v308;
                        v301[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_303;
                        }
                        v311 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_303;
                        }
                        v300 = env;
                        v313 = NativeSupport.raw(a1, 3, Object.class, 0, v301);
                        v313[0] = v282;
                        v313[1] = "K";
                        v313[2] = v311;
                        v546 = InternalUtil.invokeMethodHandle();
                        v546 = InternalUtil.spreadOf();
                        v515 = NewGlobalRef(v546);
                        v546 = sub_46EF4360ED20(a1, 66256, v515);
                        // label LABEL_262:
                        v268 = env;
                        v269 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v269[0] = v265;
                        v275 = Long.valueOf();
                        v269[1] = v275;
                        v276 = Long.valueOf();
                        v269[2] = v276;
                        v280 = InternalUtil.invokeSpread();
                        if (v280 != 0) {
                            Throw();
                        } else {
                            v513 = env;
                            if (NullPointerException.class == 0) {
                                v283 = NativeSupport.raw(a1);
                                // goto LABEL_305;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_278;
                        // goto LABEL_304;
                        // label LABEL_303:
                        v319 = NativeSupport.exceptionOccurred();
                        // label LABEL_506:
                        if ((v319 instanceof RuntimeException) == 0) {
                            // goto LABEL_512;
                        }
                        // label LABEL_308:
                        if (((int)(NativeSupport.raw(66260, v546))) != 0) {
                            // goto LABEL_309;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_325;
                        }
                        if (lookup == 0) {
                            // goto LABEL_325;
                        }
                        v336 = Object.lookup();
                        // goto LABEL_325;
                        v322 = env;
                        if (Class.class == 0) {
                            // goto LABEL_450;
                        }
                        v339 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v322 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_450;
                        }
                        NativeSupport.raw(a1, v339, 0, MethodHandles.Lookup.class);
                        v322 = env;
                        if (String.class == 0) {
                            // goto LABEL_450;
                        }
                        NativeSupport.raw(a1, v339, 1, String.class);
                        v322 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_450;
                        }
                        NativeSupport.raw(a1, v339, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_325;
                        }
                        v346 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_325;
                        }
                        // goto LABEL_325;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_325;
                        }
                        v348 = env;
                        v537 = NativeSupport.raw(a1, "c");
                        v336.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_325;
                        }
                        v354 = env;
                        v355 = NativeSupport.raw(a1, 3, Class.class, 0, v537, v346);
                        v354 = env;
                        NativeSupport.raw(a1, v355, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_350;
                        }
                        v360 = env;
                        if (Long.TYPE == 0) {
                            v373 = NativeSupport.raw(a1);
                            // goto LABEL_510;
                        }
                        v362 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v355[1] = v362;
                        v355[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_350;
                        }
                        v365 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_350;
                        }
                        v354 = env;
                        v367 = NativeSupport.raw(a1, 3, Object.class, 0, v355);
                        v367[0] = v336;
                        v367[1] = "K";
                        v367[2] = v365;
                        v546 = InternalUtil.invokeMethodHandle();
                        v546 = InternalUtil.spreadOf();
                        v517 = NewGlobalRef(v546);
                        v546 = sub_46EF4360ED20(a1, 66260, v517);
                        // label LABEL_309:
                        v322 = env;
                        v323 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v323[0] = v319;
                        if (Long.class == 0) {
                            // goto LABEL_325;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_325;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_325;
                        }
                        v329 = Long.valueOf();
                        v323[1] = v329;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_325;
                        }
                        v330 = Long.valueOf();
                        v323[2] = v330;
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
                        v334 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_325;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_325;
                        }
                        if (v334 != 0) {
                            Throw();
                            // label LABEL_325:
                            v337 = NativeSupport.exceptionOccurred();
                            // label LABEL_451:
                            v126 = env;
                            if (RuntimeException.class == 0) {
                                // goto LABEL_483;
                            }
                            if ((NativeSupport.raw(a1, v337, RuntimeException.class)) == 0) {
                                // goto LABEL_534;
                            }
                            // goto LABEL_453;
                        }
                        // goto LABEL_495;
                        // label LABEL_450:
                        v337 = NativeSupport.raw(a1);
                        // goto LABEL_451;
                        // label LABEL_350:
                        v373 = NativeSupport.exceptionOccurred();
                        // label LABEL_510:
                        if ((v373 instanceof RuntimeException) == 0) {
                            // goto LABEL_512;
                        }
                        // label LABEL_454:
                        if (((int)(NativeSupport.raw(66266, v546))) != 0) {
                            // label LABEL_119:
                            v128 = new Object[3];
                            v128[0] = v373;
                            v133 = Long.valueOf();
                            v128[1] = v133;
                            v134 = Long.valueOf();
                            v128[2] = v134;
                            v138 = InternalUtil.invokeSpread();
                            if (v138 != 0) {
                                Throw();
                                return null;
                            }
                            // goto LABEL_189;
                        }
                        v474 = Object.lookup();
                        return null;
                        v476 = new Class[3];
                        v476[0] = MethodHandles.Lookup.class;
                        v476[1] = String.class;
                        v476[2] = MethodType.class;
                        v483 = MethodType.methodType();
                        return null;
                        v474.findStatic();
                        return null;
                        v488 = new Class[3];
                        v488[0] = Object.class;
                        v488[1] = Long.TYPE;
                        v488[2] = Long.TYPE;
                        v497 = MethodType.methodType();
                        v499 = new Object[3];
                        v499[0] = v474;
                        v499[1] = "K";
                        v499[2] = v497;
                        v546 = InternalUtil.invokeMethodHandle();
                        v546 = InternalUtil.spreadOf();
                        v171 = NewGlobalRef(v546);
                        // label LABEL_158:
                        v546 = sub_46EF4360ED20(a1, 66266, v171);
                        // goto LABEL_119;
                        v373 = NativeSupport.raw(a1);
                        // goto LABEL_510;
                        // label LABEL_351:
                        v67 = NativeSupport.exceptionOccurred();
                        // label LABEL_533:
                        // goto LABEL_534;
                        // label LABEL_492:
                        v337 = NativeSupport.raw(a1);
                        // goto LABEL_451;
                        v319 = NativeSupport.raw(a1);
                        // goto LABEL_506;
                        v265 = NativeSupport.raw(a1);
                        // goto LABEL_499;
                    }
                    v375[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_184;
                    }
                    if (Qo.class == 0) {
                        // goto LABEL_184;
                    }
                    if (Qo.class == 0) {
                        // goto LABEL_184;
                    }
                    v191 = env;
                    if (((int)(NativeSupport.raw(a1, Qo.class, Qo.L, stack))) == 0) {
                        return null;
                    }
                    if (v185 != 0) {
                        if ((v185.hM()) != 0) {
                            if (((int)((int)(v185.hM().isBlank()))) != 0) {
                                return null;
                            }
                            if (eY.class == 0) {
                                // goto LABEL_325;
                            }
                            if (self.hM == 0) {
                                // goto LABEL_325;
                            }
                            if (v185 == 0) {
                                // label LABEL_495:
                                v401 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // goto LABEL_325;
                                // goto LABEL_497;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_325;
                            }
                            if (((int)(NativeSupport.raw(66262, v546))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_325;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_325;
                                }
                                v383 = Object.lookup();
                                // goto LABEL_325;
                                v322 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_450;
                                }
                                v385 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v322 = env;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_450;
                                }
                                NativeSupport.raw(a1, v385, 0, MethodHandles.Lookup.class);
                                v322 = env;
                                if (String.class == 0) {
                                    // goto LABEL_450;
                                }
                                NativeSupport.raw(a1, v385, 1, String.class);
                                v322 = env;
                                if (MethodType.class == 0) {
                                    // goto LABEL_450;
                                }
                                NativeSupport.raw(a1, v385, 2, MethodType.class);
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_325;
                                }
                                v392 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_325;
                                }
                                // goto LABEL_325;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_325;
                                }
                                v348 = env;
                                if (self.findStatic == 0) {
                                    // goto LABEL_492;
                                }
                                v539 = NativeSupport.raw(a1, "a");
                                v383.findStatic();
                                // goto LABEL_325;
                                v322 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_450;
                                }
                                v397 = NativeSupport.raw(a1, 2, Class.class, 0, v539, v392);
                                if (Integer.class == 0) {
                                    // goto LABEL_325;
                                }
                                v401 = env;
                                if (Integer.TYPE == 0) {
                                    // goto LABEL_497;
                                }
                                v402 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                                v397[0] = v402;
                                if (Long.class == 0) {
                                    // goto LABEL_325;
                                }
                                v401 = env;
                                if (Long.TYPE == 0) {
                                    // label LABEL_497:
                                    v337 = NativeSupport.raw(a1);
                                    // goto LABEL_451;
                                }
                                v406 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v397[1] = v406;
                                if (MethodType.class == 0) {
                                    // goto LABEL_325;
                                }
                                v408 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_325;
                                }
                                v322 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_450;
                                }
                                v410 = NativeSupport.raw(a1, 3, Object.class, 0, v397);
                                v410[0] = v383;
                                v410[1] = "k";
                                v410[2] = v408;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_325;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_325;
                                }
                                v546 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_325;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_325;
                                }
                                v546 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_325;
                                }
                                v416 = NewGlobalRef(v546);
                                v546 = sub_46EF4360ED20(a1, 66262, v416);
                            }
                            v322 = env;
                            if (Object.class == 0) {
                                // goto LABEL_450;
                            }
                            v418 = NativeSupport.raw(a1, 2, Object.class, 0);
                            if (Integer.class == 0) {
                                // goto LABEL_325;
                            }
                            if (Integer.class == 0) {
                                // goto LABEL_325;
                            }
                            if (Integer.valueOf == 0) {
                                // goto LABEL_325;
                            }
                            v422 = Integer.valueOf();
                            v418[0] = v422;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_325;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_325;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_325;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_325;
                            }
                            v426 = Long.valueOf();
                            v418[1] = v426;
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
                            v432 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_325;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_325;
                            }
                            v433 = v185.hM();
                            if (((int)(NativeSupport.raw(66264, v546))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_325;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_325;
                                }
                                v435 = Object.lookup();
                                v348 = env;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_492;
                                }
                                v437 = NativeSupport.raw(a1, "\u0001\u0001");
                                // goto LABEL_325;
                                v322 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_450;
                                }
                                v439 = NativeSupport.raw(a1, 5, Class.class, 0);
                                v322 = env;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_450;
                                }
                                NativeSupport.raw(a1, v439, 0, MethodHandles.Lookup.class);
                                v322 = env;
                                if (String.class == 0) {
                                    // goto LABEL_450;
                                }
                                NativeSupport.raw(a1, v439, 1, String.class);
                                v322 = env;
                                if (MethodType.class == 0) {
                                    // goto LABEL_450;
                                }
                                NativeSupport.raw(a1, v439, 2, MethodType.class);
                                v322 = env;
                                if (String.class == 0) {
                                    // goto LABEL_450;
                                }
                                NativeSupport.raw(a1, v439, 3, String.class);
                                v322 = env;
                                if (Object[].class == 0) {
                                    // goto LABEL_450;
                                }
                                NativeSupport.raw(a1, v439, 4, Object[].class);
                                if (MethodType.class == 0) {
                                    // goto LABEL_325;
                                }
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_325;
                                }
                                v449 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_325;
                                }
                                // goto LABEL_325;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_325;
                                }
                                v348 = env;
                                if (self.findStatic == 0) {
                                    // goto LABEL_492;
                                }
                                v541 = NativeSupport.raw(a1, "makeConcatWithConstants");
                                v435.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_325;
                                }
                                if (String.class == 0) {
                                    // goto LABEL_325;
                                }
                                v322 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_450;
                                }
                                v456 = NativeSupport.raw(a1, 2, Class.class, 0, v541, v449);
                                v456[0] = String.class;
                                v456[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_325;
                                }
                                v458 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_325;
                                }
                                v322 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_450;
                                }
                                v461 = NativeSupport.raw(a1, 4, Object.class, 0, v456);
                                v461[0] = v435;
                                v461[1] = "makeConcatWithConstants";
                                v461[2] = v458;
                                v461[3] = v437;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_325;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_325;
                                }
                                v546 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_325;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_325;
                                }
                                v546 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_325;
                                }
                                v467 = NewGlobalRef(v546);
                                v546 = sub_46EF4360ED20(a1, 66264, v467);
                            }
                            v322 = env;
                            v469 = NativeSupport.raw(a1, 2, Object.class, 0, v418);
                            v469[0] = v432;
                            v469[1] = v433;
                            v471 = InternalUtil.invokeSpread();
                            return null;
                            // goto LABEL_325;
                            // goto LABEL_450;
                        } else {
                            v522 = env;
                            if (NullPointerException.class == 0) {
                                v523 = NativeSupport.raw(a1);
                                // label LABEL_528:
                                v69 = env;
                                if (RuntimeException.class == 0) {
                                    // goto LABEL_532;
                                }
                                if ((NativeSupport.raw(a1, v523, RuntimeException.class)) == 0) {
                                    if ((v523 instanceof RuntimeException) == 0) {
                                        // goto LABEL_534;
                                    }
                                    // label LABEL_453:
                                    // goto LABEL_454;
                                }
                                // goto LABEL_307;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        v523 = NativeSupport.exceptionOccurred();
                        // goto LABEL_528;
                    } else {
                        v519 = env;
                        if (NullPointerException.class == 0) {
                            v520 = NativeSupport.raw(a1);
                            // label LABEL_523:
                            v69 = env;
                            if (RuntimeException.class == 0) {
                                // goto LABEL_532;
                            }
                            if ((NativeSupport.raw(a1, v520, RuntimeException.class)) == 0) {
                                if ((v520 instanceof RuntimeException) == 0) {
                                    // goto LABEL_534;
                                }
                                // label LABEL_307:
                                // goto LABEL_308;
                            }
                            // goto LABEL_260;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    v520 = NativeSupport.exceptionOccurred();
                    // goto LABEL_523;
                    // label LABEL_184:
                    v193 = NativeSupport.exceptionOccurred();
                    // goto LABEL_185;
                    v193 = NativeSupport.raw(a1);
                    // goto LABEL_185;
                } else {
                    v200 = env;
                    if (NullPointerException.class == 0) {
                        v201 = NativeSupport.raw(a1);
                        // goto LABEL_200;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                v201 = NativeSupport.exceptionOccurred();
                // label LABEL_200:
                v126 = env;
                if (RuntimeException.class == 0) {
                    // goto LABEL_483;
                }
                if ((NativeSupport.raw(a1, v201, RuntimeException.class)) == 0) {
                    // goto LABEL_534;
                }
                // goto LABEL_202;
            }
            v72 = env;
            if (NullPointerException.class == 0) {
                v73 = NativeSupport.raw(a1);
                // label LABEL_69:
                v69 = env;
                if ((NativeSupport.raw(a1, v73, RuntimeException.class)) == 0) {
                    v121 = v73 instanceof RuntimeException;
                    // goto LABEL_116;
                }
                // label LABEL_71:
                if (((int)(NativeSupport.raw(66246, v546))) != 0) {
                    // goto LABEL_72;
                }
                if (Object.class == 0) {
                    // goto LABEL_113;
                }
                if (lookup == 0) {
                    // goto LABEL_113;
                }
                v91 = Object.lookup();
                // goto LABEL_113;
                v77 = env;
                if (Class.class == 0) {
                    // goto LABEL_159;
                }
                v93 = NativeSupport.raw(a1, 3, Class.class, 0);
                v77 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_159;
                }
                NativeSupport.raw(a1, v93, 0, MethodHandles.Lookup.class);
                v77 = env;
                if (String.class == 0) {
                    // goto LABEL_159;
                }
                NativeSupport.raw(a1, v93, 1, String.class);
                v77 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_159;
                }
                NativeSupport.raw(a1, v93, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_113;
                }
                v100 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_113;
                }
                // goto LABEL_113;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_113;
                }
                v102 = env;
                if (self.findStatic == 0) {
                    v124 = NativeSupport.raw(a1);
                    // goto LABEL_114;
                }
                v530 = NativeSupport.raw(a1, "c");
                v91.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_113;
                }
                v108 = env;
                v109 = NativeSupport.raw(a1, 3, Class.class, 0, v530, v100);
                v108 = env;
                NativeSupport.raw(a1, v109, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_106:
                    v120 = NativeSupport.exceptionOccurred();
                    // goto LABEL_230;
                }
                v114 = env;
                if (Long.TYPE == 0) {
                    v120 = NativeSupport.raw(a1);
                    // goto LABEL_230;
                }
                v116 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v109[1] = v116;
                v109[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_106;
                }
                v119 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_106;
                }
                v108 = env;
                v221 = NativeSupport.raw(a1, 3, Object.class, 0, v109);
                v221[0] = v91;
                v221[1] = "K";
                v221[2] = v119;
                v546 = InternalUtil.invokeMethodHandle();
                v546 = InternalUtil.spreadOf();
                v227 = NewGlobalRef(v546);
                v546 = sub_46EF4360ED20(a1, 66246, v227);
                // label LABEL_72:
                v77 = env;
                v78 = NativeSupport.raw(a1, 3, Object.class, 0, v21);
                v78[0] = v73;
                if (Long.class == 0) {
                    // goto LABEL_113;
                }
                if (Long.class == 0) {
                    // goto LABEL_113;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_113;
                }
                v84 = Long.valueOf();
                v78[1] = v84;
                if (NativeSupport.hasException()) {
                    // goto LABEL_113;
                }
                v85 = Long.valueOf();
                v78[2] = v85;
                if (NativeSupport.hasException()) {
                    // goto LABEL_113;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_113;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_113;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_113;
                }
                v89 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_113;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_113;
                }
                if (v89 != 0) {
                    Throw();
                    // label LABEL_113:
                    v124 = NativeSupport.exceptionOccurred();
                    // goto LABEL_114;
                }
                v198 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_113;
                v124 = NativeSupport.raw(a1);
                // label LABEL_114:
                v126 = env;
                v121 = NativeSupport.raw(a1, v124, RuntimeException.class);
                // label LABEL_116:
                if (v121 != 0) {
                    // label LABEL_117:
                    // label LABEL_118:
                    if (((int)(NativeSupport.raw(66251, v546))) != 0) {
                        // goto LABEL_119;
                    }
                    v140 = Object.lookup();
                    return null;
                    v142 = new Class[3];
                    v142[0] = MethodHandles.Lookup.class;
                    v142[1] = String.class;
                    v142[2] = MethodType.class;
                    v149 = MethodType.methodType();
                    return null;
                    v140.findStatic();
                    return null;
                    v154 = new Class[3];
                    v154[0] = Object.class;
                    v154[1] = Long.TYPE;
                    v154[2] = Long.TYPE;
                    v163 = MethodType.methodType();
                    v165 = new Object[3];
                    v165[0] = v140;
                    v165[1] = "K";
                    v165[2] = v163;
                    v546 = InternalUtil.invokeMethodHandle();
                    v546 = InternalUtil.spreadOf();
                    v171 = NewGlobalRef(v546);
                    // goto LABEL_158;
                }
                // label LABEL_534:
                Throw(v124);
                return null;
                // label LABEL_483:
                NativeSupport.raw(a1);
                // goto LABEL_534;
                // label LABEL_159:
                v124 = NativeSupport.raw(a1);
                // goto LABEL_114;
                // goto LABEL_106;
                v120 = NativeSupport.raw(a1);
                // label LABEL_230:
                if ((v120 instanceof RuntimeException) != 0) {
                    // goto LABEL_118;
                }
                // label LABEL_512:
                Throw(v120);
                return null;
                // goto LABEL_351;
                // label LABEL_532:
                NativeSupport.raw(a1);
                // goto LABEL_533;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            v73 = NativeSupport.exceptionOccurred();
            // goto LABEL_69;
        }
        v34 = Object.lookup();
        v36 = new Class[3];
        v39 = env;
        NativeSupport.raw(a1, v36, 0, MethodHandles.Lookup.class);
        v36[1] = String.class;
        v36[2] = MethodType.class;
        v45 = MethodType.methodType();
        v548 = v34.findStatic();
        v48 = new Class[2];
        v54 = GetStaticObjectField(Long.class);
        v48[0] = v54;
        v48[1] = Long.TYPE;
        v57 = MethodType.methodType();
        v59 = new Object[3];
        v59[0] = v34;
        v59[1] = "K";
        v59[2] = v57;
        v546 = InternalUtil.invokeMethodHandle();
        v546 = InternalUtil.spreadOf();
        v65 = NewGlobalRef(v546);
        v546 = sub_46EF4360ED20(a1, 66240, v65);
        // goto LABEL_17;
    }

    private static eY W(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3f81c0c0  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private static String j(Object[] arg0) {
            byte v10;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            long v37;
            long v39;
            long v46;
            long v50;
            long v58;
            long v60;
            long v66;
            long v68;
            long v69;
            long v71;
            long v73;
            long v74;
            long v75;
            long v77;
            long v80;
            long v81;
            long v87;
            long v88;
            long v92;
            byte v93;
            long v95;
            long v96;
            long v98;
            long v100;
            long v105;
            long v106;
            long v110;
            long v112;
            long v114;
            long v121;
            long v126;
            long v135;
            long v137;
            long v143;
            int v148;
            int v149;
            int v151;
            int v153;
            long v162;
            long v170;
            long v173;
            long v177;
            long v179;
            long v184;
            long v185;
            long v190;
            long v192;
            long v195;
            long v196;
            long v198;
            long v199;
            long v203;
            long v204;
            long v210;
            long v211;
            long v215;
            byte v216;
            long v218;
            long v220;
            long v223;
            long v227;
            long v229;
            long v234;
            long v235;
            long v240;
            long v242;
            long v245;
            long v247;
            long v253;
            long v254;
            long v255;
            long v257;
            long v258;
            long v262;
            long v264;
            long v271;
            long v276;
            long v285;
            long v287;
            long v293;
            long v295;
            long v301;
            long v305;
            long v307;
            long v311;
            long v313;
            long v318;
            long v319;
            long v320;
            long v321;
            long v325;
            long v326;
            long v327;

        v321 = 1;
        if (arg0 == 0) {
            // label LABEL_179:
            // label LABEL_180:
            // goto LABEL_182;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_180;
        }
        if (Long.class == 0) {
            // goto LABEL_182;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // label LABEL_32:
            // goto LABEL_180;
        }
        if (Long.class == 0) {
            // goto LABEL_182;
        }
        if (self.longValue == 0) {
            // goto LABEL_182;
        }
        if (arg0[1] == 0) {
            // goto LABEL_179;
        }
        v320 = arg0[1].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_182;
        }
        v321 = 0;
        if (arg0 == 0) {
            // goto LABEL_179;
        }
        if ((((int)v321) >= arg0.length) || (((int)v321) < 0)) {
            // goto LABEL_3;
        }
        v320 = arg0[v321];
        if (String.class == 0) {
            // goto LABEL_182;
        }
        if ((v320 instanceof String) == 0) {
            // goto LABEL_32;
        }
        if (Qo.class == 0) {
            // goto LABEL_182;
        }
        if (Qo.a == 0) {
            // goto LABEL_182;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_182;
        }
        v21 = Qo.a ^ v320;
        if (((int)(NativeSupport.raw(66259, v318))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_182;
            }
            if (lookup == 0) {
                // goto LABEL_182;
            }
            v37 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
            // goto LABEL_182;
            if (Class.class == 0) {
                // goto LABEL_182;
            }
            v39 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_182;
            }
            v39[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_182;
            }
            v39[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_182;
            }
            v39[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_182;
            }
            v46 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_182;
            }
            if (self.findStatic == 0) {
                // goto LABEL_182;
            }
            v327 = v37.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
            // goto LABEL_182;
            if (Class.class == 0) {
                // goto LABEL_182;
            }
            v50 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_182;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_182;
            }
            v50[0] = Long.TYPE;
            v50[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_182;
            }
            v58 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
            if (Object.class == 0) {
                // goto LABEL_182;
            }
            v60 = new Object[3];
            v60[0] = v37;
            v60[1] = "K";
            v60[2] = v58;
            if (InternalUtil.class == 0) {
                // goto LABEL_182;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_182;
            }
            v318 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_182;
            }
            v318 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
            v66 = NewGlobalRef(v318);
            v318 = sub_46EF4360ED20(a1, 66259, v66);
        }
        if (Object.class == 0) {
            // goto LABEL_182;
        }
        v23 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_182;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_182;
        }
        v28 = Long.valueOf();
        v23[0] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_182;
        }
        v29 = Long.valueOf();
        v23[1] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_182;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_182;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_182;
        }
        v33 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_182;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_182;
        }
        if (v33 != 0) {
            if (0 == 0) {
                return null;
            }
            // goto LABEL_30;
        }
        if (v320 == 0) {
            // goto LABEL_66;
        }
        if (String.class == 0) {
            // goto LABEL_76;
        }
        if (self.isBlank == 0) {
            // goto LABEL_76;
        }
        if (v320 == 0) {
            v73 = env;
            if (NullPointerException.class == 0) {
                v74 = NativeSupport.raw(a1);
                // label LABEL_77:
                v77 = env;
                if (RuntimeException.class != 0) {
                    if ((NativeSupport.raw(a1, v74, RuntimeException.class)) == 0) {
                        v93 = v74 instanceof RuntimeException;
                        // label LABEL_100:
                        if (v93 != 0) {
                            // label LABEL_102:
                            if (((int)(NativeSupport.raw(66268, v318))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_182;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_182;
                                }
                                v112 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_182;
                                }
                                // goto LABEL_182;
                                if (Class.class == 0) {
                                    // goto LABEL_182;
                                }
                                v114 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_182;
                                }
                                v114[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    // goto LABEL_182;
                                }
                                v114[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_182;
                                }
                                v114[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_182;
                                }
                                v121 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_182;
                                }
                                // goto LABEL_182;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_182;
                                }
                                if (self.findStatic == 0) {
                                    // goto LABEL_182;
                                }
                                v112.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_182;
                                }
                                // goto LABEL_182;
                                if (Class.class == 0) {
                                    // goto LABEL_182;
                                }
                                v126 = new Class[3];
                                if (Object.class == 0) {
                                    // goto LABEL_182;
                                }
                                v126[0] = Object.class;
                                if (Long.class == 0) {
                                    // goto LABEL_182;
                                }
                                if (Long.TYPE == 0) {
                                    // goto LABEL_182;
                                }
                                v126[1] = Long.TYPE;
                                v126[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_182;
                                }
                                v135 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_182;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_182;
                                }
                                v137 = new Object[3];
                                v137[0] = v112;
                                v137[1] = "K";
                                v137[2] = v135;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_182;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_182;
                                }
                                v318 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_182;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_182;
                                }
                                v318 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_182;
                                }
                                v143 = NewGlobalRef(v318);
                                // label LABEL_142:
                                v318 = sub_46EF4360ED20(a1, 66268, v143);
                            }
                            // label LABEL_103:
                            if (Object.class == 0) {
                                // goto LABEL_182;
                            }
                            v100 = new Object[3];
                            v100[0] = v74;
                            if (Long.class == 0) {
                                // goto LABEL_182;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_182;
                            }
                            v105 = Long.valueOf();
                            v100[1] = v105;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_182;
                            }
                            v106 = Long.valueOf();
                            v100[2] = v106;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_182;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_182;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_182;
                            }
                            v110 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_182;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_182;
                            }
                            if (v110 != 0) {
                                Throw();
                                // goto LABEL_182;
                            }
                            // goto LABEL_179;
                        }
                        // label LABEL_305:
                        Throw(v74);
                        // goto LABEL_182;
                    }
                    if (((int)(NativeSupport.raw(66265, v318))) != 0) {
                        // label LABEL_80:
                        v80 = env;
                        v81 = NativeSupport.raw(a1, 3, Object.class, 0, v23);
                        v81[0] = v74;
                        v87 = Long.valueOf();
                        v81[1] = v87;
                        v88 = Long.valueOf();
                        v81[2] = v88;
                        v92 = InternalUtil.invokeSpread();
                        if (v92 != 0) {
                            Throw();
                        } else {
                            v257 = env;
                            if (NullPointerException.class == 0) {
                                v96 = NativeSupport.raw(a1);
                                // goto LABEL_98;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_97;
                        // goto LABEL_204;
                    }
                    // label LABEL_97:
                    v96 = NativeSupport.exceptionOccurred();
                    // label LABEL_98:
                    v98 = env;
                    if (RuntimeException.class == 0) {
                        // label LABEL_304:
                        NativeSupport.raw(a1);
                        // goto LABEL_305;
                    }
                    v93 = NativeSupport.raw(a1, v96, RuntimeException.class);
                    // goto LABEL_100;
                    v80 = env;
                    if (Class.class == 0) {
                        // goto LABEL_204;
                    }
                    v170 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v80 = env;
                    // label LABEL_204:
                    v96 = NativeSupport.raw(a1);
                    // goto LABEL_98;
                    NativeSupport.raw(a1, v170, 2, v173);
                    if (methodType == 0) {
                        // goto LABEL_97;
                    }
                    v177 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_97;
                    }
                    // goto LABEL_97;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_97;
                    }
                    v179 = env;
                    if (self.findStatic == 0) {
                        v96 = NativeSupport.raw(a1);
                        // goto LABEL_98;
                    }
                    v311 = NativeSupport.raw(a1, "c");
                    v95.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_97;
                    }
                    v184 = env;
                    v185 = NativeSupport.raw(a1, 3, Class.class, 0, v311, v177);
                    v184 = env;
                    NativeSupport.raw(a1, v185, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_203;
                    }
                    v190 = env;
                    if (Long.TYPE == 0) {
                        v196 = NativeSupport.raw(a1);
                        // goto LABEL_319;
                    }
                    v192 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v185[1] = v192;
                    v185[2] = Long.TYPE;
                    // label LABEL_203:
                    // label LABEL_319:
                    if ((v196 instanceof RuntimeException) == 0) {
                        // label LABEL_327:
                        Throw(v196);
                        // goto LABEL_182;
                    }
                    // goto LABEL_102;
                    v184 = env;
                    v295 = NativeSupport.raw(a1, 3, Object.class, 0, v185);
                    v295[0] = v95;
                    v295[1] = "K";
                    v295[2] = v195;
                    v318 = InternalUtil.invokeMethodHandle();
                    v318 = InternalUtil.spreadOf();
                    v301 = NewGlobalRef(v318);
                    v318 = sub_46EF4360ED20(a1, 66265, v301);
                    // goto LABEL_80;
                    // goto LABEL_203;
                    v196 = NativeSupport.raw(a1);
                    // goto LABEL_319;
                    // label LABEL_307:
                    v75 = NativeSupport.exceptionOccurred();
                } else {
                    // label LABEL_226:
                    NativeSupport.raw(a1);
                }
                // goto LABEL_305;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_76:
            v74 = NativeSupport.exceptionOccurred();
            // goto LABEL_77;
        }
        v319 = (int)(v196.isBlank());
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        if (((int)v319) != 0) {
            // label LABEL_66:
            if (((int)(NativeSupport.raw(66267, v326))) != 0) {
                // goto LABEL_68;
            }
            v69 = NativeSupport.newString(0);
            v326 = v69.intern();
            v71 = NewGlobalRef(v326);
            v68 = sub_46EF4360ED20(a1, 66267, v71);
            // label LABEL_68:
            if (0 == 0) {
                return null;
            }
            // label LABEL_30:
            PopLocalFrame(v68);
            return null;
            // goto LABEL_97;
        }
        if (String.class == 0) {
            // goto LABEL_182;
        }
        if (self.trim == 0) {
            // goto LABEL_182;
        }
        if (v320 == 0) {
            // goto LABEL_179;
        }
        v319 = v320.trim();
        if (NativeSupport.hasException()) {
            // goto LABEL_182;
        }
        v319 = 0;
        v320 = sub_46EF4360F510(a1, v319);
        if (NativeSupport.hasException()) {
            // goto LABEL_182;
        }
        v148 = -(v21 != 0xBC78533752A68728);
        if (v21 < 0xBC78533752A68728) {
        }
        v149 = -(v21 != 1);
        if (v21 <= 0) {
        }
        v327 = 1;
        while (1) {
            if (((int)v319) >= ((int)v320)) {
                v319 = 1 | 0xBC78533700000000;
                if (v21 >= 0xBC78533752A68728) {
                    // goto LABEL_261;
                }
                if ((0 + 1) >= 0x100) {
                } else {
                    ++v151;
                }
            }
            v321 = (int)v327;
            if (((int)v327) < 0) {
                if (0 != 0) {
                    // label LABEL_205:
                    // goto LABEL_261;
                }
            } else {
                if (0 != 0) {
                    // goto LABEL_205;
                }
            }
            v320 = 0;
            if (String.class == 0) {
                // goto LABEL_209;
            }
            if (self.charAt == 0) {
                // goto LABEL_209;
            }
            if (v319 == 0) {
                break;
            }
            v319 = v319.charAt(v320);
            if (NativeSupport.hasException()) {
                // goto LABEL_209;
            }
            if (Character.class == 0) {
                // goto LABEL_209;
            }
            if (Character.class == 0) {
                // goto LABEL_209;
            }
            v162 = env;
            if (Character.isDigit == 0) {
                v199 = NativeSupport.raw(a1);
                // goto LABEL_210;
            }
            v319 = NativeSupport.raw(a1, Character.class, Character.isDigit, v319);
            if (NativeSupport.hasException()) {
                // goto LABEL_209;
            }
            if (((int)v319) == 0) {
                if (((int)(NativeSupport.raw(66274, v325))) != 0) {
                    // goto LABEL_260;
                }
                v258 = NativeSupport.newString(0);
                // label LABEL_270:
                v255 = NativeSupport.exceptionOccurred();
                // goto LABEL_271;
                v293 = NewGlobalRef(v325);
                v254 = sub_46EF4360ED20(a1, 66274, v293);
                // label LABEL_260:
                // label LABEL_261:
                if (0 != 0) {
                    // goto LABEL_30;
                }
                return null;
            }
            ++v153;
            if (((int)(++v151)) >= 0x100) {
        }
            v319 = 0;
            v320 = sub_46EF4360F510(a1, v319);
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
        }
        v198 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_209:
            v199 = NativeSupport.exceptionOccurred();
        } else {
            v199 = NativeSupport.raw(a1);
        }
        // label LABEL_210:
        v77 = env;
        if (RuntimeException.class == 0) {
            // goto LABEL_226;
        }
        if ((NativeSupport.raw(a1, v199, RuntimeException.class)) == 0) {
            v216 = v199 instanceof RuntimeException;
            // goto LABEL_273;
        }
        if (((int)(NativeSupport.raw(66272, v318))) != 0) {
            // goto LABEL_213;
        }
        if (Object.class == 0) {
            // goto LABEL_270;
        }
        if (lookup == 0) {
            // goto LABEL_270;
        }
        v218 = Object.lookup();
        // goto LABEL_270;
        v203 = env;
        if (Class.class == 0) {
            // goto LABEL_264;
        }
        v220 = NativeSupport.raw(a1, 3, Class.class, 0);
        v203 = env;
        // label LABEL_264:
        v255 = NativeSupport.raw(a1);
        // goto LABEL_271;
        NativeSupport.raw(a1, v220, 2, v223);
        if (methodType == 0) {
            // goto LABEL_270;
        }
        v227 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_270;
        }
        // goto LABEL_270;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_270;
        }
        v229 = env;
        if (self.findStatic == 0) {
            v255 = NativeSupport.raw(a1);
            // goto LABEL_271;
        }
        v313 = NativeSupport.raw(a1, "c");
        v218.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_270;
        }
        if (RuntimeException.class == 0) {
            // goto LABEL_307;
        }
        v234 = env;
        if (Class.class == 0) {
            // goto LABEL_324;
        }
        v235 = NativeSupport.raw(a1, 3, Class.class, 0, v313, v227);
        v234 = env;
        if (Object.class == 0) {
            // goto LABEL_324;
        }
        NativeSupport.raw(a1, v235, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_256;
        }
        v240 = env;
        if (Long.TYPE == 0) {
            v253 = NativeSupport.raw(a1);
            // goto LABEL_325;
        }
        v242 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v235[1] = v242;
        v235[2] = Long.TYPE;
        // label LABEL_256:
        // label LABEL_325:
        if ((v253 instanceof RuntimeException) == 0) {
            // goto LABEL_327;
        }
        // goto LABEL_275;
        v234 = env;
        if (Object.class == 0) {
            // label LABEL_324:
            v253 = NativeSupport.raw(a1);
            // goto LABEL_325;
        }
        v247 = NativeSupport.raw(a1, 3, Object.class, 0, v235);
        v247[0] = v218;
        v247[1] = "K";
        v247[2] = v245;
        if (InternalUtil.class == 0) {
            // goto LABEL_256;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_256;
        }
        v318 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_256;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_256;
        }
        v318 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_256;
        }
        v307 = NewGlobalRef(v318);
        v318 = sub_46EF4360ED20(a1, 66272, v307);
        // label LABEL_213:
        v203 = env;
        if (Object.class == 0) {
            // goto LABEL_264;
        }
        v204 = NativeSupport.raw(a1, 3, Object.class, 0);
        v204[0] = v253;
        if (Long.class == 0) {
            // goto LABEL_270;
        }
        if (Long.class == 0) {
            // goto LABEL_270;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_270;
        }
        v210 = Long.valueOf();
        v204[1] = v210;
        if (NativeSupport.hasException()) {
            // goto LABEL_270;
        }
        v211 = Long.valueOf();
        v204[2] = v211;
        if (NativeSupport.hasException()) {
            // goto LABEL_270;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_270;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_270;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_270;
        }
        v215 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_270;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_270;
        }
        if (v215 != 0) {
            Throw();
            // goto LABEL_270;
        }
        v305 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_270;
        v255 = NativeSupport.raw(a1);
        // label LABEL_271:
        v98 = env;
        if (RuntimeException.class == 0) {
            // goto LABEL_304;
        }
        v216 = NativeSupport.raw(a1, v255, RuntimeException.class);
        // label LABEL_273:
        if (v216 == 0) {
            // goto LABEL_305;
        }
        // label LABEL_275:
        if (((int)(NativeSupport.raw(66275, v318))) != 0) {
            // goto LABEL_103;
        }
        v262 = Object.lookup();
        v264 = new Class[3];
        v264[0] = MethodHandles.Lookup.class;
        v264[1] = String.class;
        v264[2] = MethodType.class;
        v271 = MethodType.methodType();
        v262.findStatic();
        v276 = new Class[3];
        v276[0] = Object.class;
        v276[1] = Long.TYPE;
        v276[2] = Long.TYPE;
        v285 = MethodType.methodType();
        v287 = new Object[3];
        v287[0] = v262;
        v287[1] = "K";
        v287[2] = v285;
        v318 = InternalUtil.invokeMethodHandle();
        v318 = InternalUtil.spreadOf();
        v143 = NewGlobalRef(v318);
        // goto LABEL_142;
        // label LABEL_182:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3f81f8a0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean L(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x7, CallObjectMethodA x1, CallStaticBooleanMethodA x1, CallStaticObjectMethodA x1, ExceptionCheck x253, ExceptionClear x48, ExceptionOccurred x139, GetArrayLength x2, GetObjectArrayElement x2, GetStaticLongField x1, GetStaticObjectField x49, IsInstanceOf x53, NewGlobalRef x24, NewObjectArray x96, NewStringUTF x48, SetObjectArrayElement x271, Throw x16, ThrowNew x23
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef3f82f240  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean E(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallObjectMethodA x1, CallStaticIntMethodA x1, ExceptionCheck x364, ExceptionClear x59, ExceptionOccurred x151, GetArrayLength x17, GetObjectArrayElement x3, GetPrimitiveArrayCritical x11, GetStaticLongField x1, GetStaticObjectField x82, IsInstanceOf x73, NewGlobalRef x36, NewIntArray x1, NewObjectArray x144, NewStringUTF x72, PopLocalFrame x2, ReleasePrimitiveArrayCritical x11, SetIntArrayRegion 
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef3f8471f0  (()Ljava/lang/String;)
    // lift confidence: low
    public static String O() {
            long v6;
            long v11;
            long v12;
            long v16;
            long v18;
            long v23;
            long v24;
            long v28;
            long v31;
            long v36;
            long v37;
            long v41;
            long v43;
            long v44;
            long v50;
            long v51;
            long v55;
            byte v57;
            long v59;
            long v65;
            long v66;
            long v70;
            long v73;
            long v75;
            long v82;
            long v87;
            long v97;
            long v99;
            long v105;
            long v107;
            long v111;
            long v115;
            long v120;
            long v122;
            long v129;
            long v134;
            long v142;
            long v144;
            long v150;
            long v152;
            long v154;
            long v157;
            long v162;
            long v168;
            long v174;
            long v177;
            long v179;
            long v183;
            long v186;
            long v189;
            long v194;
            long v197;
            long v200;
            long v208;
            long v210;
            long v214;
            long v216;
            long v217;
            long v220;
            long v221;
            long v223;
            long v225;
            long v226;
            long v232;
            long v233;
            long v237;
            long v239;
            long v240;
            long v242;
            long v244;
            long v245;
            long v251;
            long v255;
            long v260;
            long v262;
            long v267;
            long v271;
            long v273;
            long v279;
            long v281;
            long v284;
            long v288;
            long v290;
            long v295;
            long v296;
            long v301;
            long v303;
            long v307;
            long v309;
            long v315;
            long v318;
            long v364;
            long v365;
            long v370;
            long v371;
            long v377;
            long v378;
            long v383;
            long v384;
            long v386;
            long v389;
            long v391;
            long v394;
            long v399;
            long v405;
            long v414;
            long v416;
            long v422;
            long v424;
            long v426;
            long v432;
            long v436;
            long v439;
            long v443;
            long v445;
            long v448;
            long v450;
            long v456;
            long v457;
            long v460;
            long v466;
            long v476;
            long v482;
            long v485;
            long v487;
            long v493;
            long v496;
            long v502;
            long v503;
            long v507;
            byte v509;
            long v511;
            long v512;
            long v516;
            long v517;
            long v519;
            long v520;
            long v525;
            long v527;
            long v533;
            long v538;
            long v547;
            long v549;
            long v555;
            long v558;
            long v559;
            long v566;
            long v568;
            long v572;
            long v576;
            long v577;
            long v581;
            long v583;
            long v585;
            long v591;
            long v595;
            long v600;
            long v611;
            long v618;
            long v622;
            long v625;
            long v626;
            long v627;
            long v628;
            long v630;

        if (((int)(NativeSupport.raw(66318, v625))) == 0) {
            v120 = Object.lookup();
            return null;
            v122 = new Class[3];
            v122[0] = MethodHandles.Lookup.class;
            v122[1] = String.class;
            v122[2] = MethodType.class;
            v129 = MethodType.methodType();
            v626 = v120.findStatic();
            return null;
            v134 = new Class[2];
            v134[0] = Long.TYPE;
            v134[1] = Long.TYPE;
            v142 = MethodType.methodType();
            v144 = new Object[3];
            v144[0] = v120;
            v144[1] = "K";
            v144[2] = v142;
            v625 = InternalUtil.invokeMethodHandle();
            v625 = InternalUtil.spreadOf();
            v150 = NewGlobalRef(v625);
            v625 = sub_46EF4360ED20(a1, 66318, v150);
        }
        v6 = new Object[2];
        v11 = Long.valueOf();
        v6[0] = v11;
        v12 = Long.valueOf();
        v6[1] = v12;
        v16 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(66319, v625))) == 0) {
            v152 = Object.lookup();
            return null;
            v154 = new Class[3];
            v157 = env;
            NativeSupport.raw(a1, v154, 0, MethodHandles.Lookup.class);
            v154[1] = String.class;
            v154[2] = MethodType.class;
            v162 = MethodType.methodType();
            v627 = v152.findStatic();
            return null;
            v168 = new Class[2];
            v174 = GetStaticObjectField(Long.class);
            v168[0] = v174;
            v168[1] = Long.TYPE;
            v177 = MethodType.methodType();
            v179 = new Object[3];
            v179[0] = v152;
            v179[1] = "K";
            v179[2] = v177;
            v625 = InternalUtil.invokeMethodHandle();
            v625 = InternalUtil.spreadOf();
            v183 = NewGlobalRef(v625);
            v625 = sub_46EF4360ED20(a1, 66319, v183);
        }
        v18 = new Object[2];
        v23 = Long.valueOf();
        v18[0] = v23;
        v24 = Long.valueOf();
        v18[1] = v24;
        v28 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(66320, v625))) == 0) {
            v626 = Object.lookup();
            return null;
            v186 = new Class[3];
            v189 = env;
            NativeSupport.raw(a1, v186, 0, MethodHandles.Lookup.class);
            v186[1] = String.class;
            v186[2] = MethodType.class;
            v194 = MethodType.methodType();
            return null;
            v628 = v626.findStatic();
            return null;
            v197 = new Class[3];
            v200 = env;
            NativeSupport.raw(a1, v197, 0, Object.class);
            v197[1] = Long.TYPE;
            v197[2] = Long.TYPE;
            v208 = MethodType.methodType();
            v210 = new Object[3];
            v210[0] = v626;
            v210[1] = "F";
            v210[2] = v208;
            v625 = InternalUtil.invokeMethodHandle();
            v625 = InternalUtil.spreadOf();
            v214 = NewGlobalRef(v625);
            v625 = sub_46EF4360ED20(a1, 66320, v214);
        }
        v31 = new Object[3];
        v31[0] = v28;
        v36 = Long.valueOf();
        v31[1] = v36;
        v37 = Long.valueOf();
        v31[2] = v37;
        v41 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(66321, v625))) != 0) {
            // goto LABEL_36;
        }
        if (Object.class == 0) {
            // goto LABEL_186;
        }
        if (lookup == 0) {
            // goto LABEL_186;
        }
        v216 = Object.lookup();
        // goto LABEL_186;
        v244 = env;
        if (Class.class == 0) {
            // goto LABEL_236;
        }
        v245 = NativeSupport.raw(a1, 3, Class.class, 0);
        v244 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_236;
        }
        NativeSupport.raw(a1, v245, 0, MethodHandles.Lookup.class);
        v244 = env;
        if (String.class == 0) {
            // goto LABEL_236;
        }
        NativeSupport.raw(a1, v245, 1, String.class);
        v244 = env;
        if (MethodType.class == 0) {
            // goto LABEL_236;
        }
        NativeSupport.raw(a1, v245, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_186;
        }
        v251 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (Qo.class == 0) {
            // goto LABEL_186;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_186;
        }
        v255 = env;
        if (self.findStatic == 0) {
            v217 = NativeSupport.raw(a1);
            // goto LABEL_187;
        }
        NativeSupport.raw(a1, "c");
        v216.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (Boolean.class == 0) {
            // goto LABEL_186;
        }
        v260 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_328;
        }
        v627 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v244 = env;
        if (Class.class == 0) {
            // goto LABEL_236;
        }
        v262 = NativeSupport.raw(a1, 3, Class.class, 0);
        v244 = env;
        if (Object.class == 0) {
            // goto LABEL_236;
        }
        NativeSupport.raw(a1, v262, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_186;
        }
        v260 = env;
        if (Long.TYPE == 0) {
            // label LABEL_328:
            v217 = NativeSupport.raw(a1);
            // goto LABEL_187;
        }
        v267 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v262[1] = v267;
        v262[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_186;
        }
        v271 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        v244 = env;
        if (Object.class == 0) {
            // label LABEL_236:
            v217 = NativeSupport.raw(a1);
            // goto LABEL_187;
        }
        v273 = NativeSupport.raw(a1, 3, Object.class, 0, v262, v251);
        v273[0] = v216;
        v273[1] = "F";
        v273[2] = v271;
        if (InternalUtil.class == 0) {
            // goto LABEL_186;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_186;
        }
        v625 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_186;
        }
        v625 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        v279 = NewGlobalRef(v625);
        v625 = sub_46EF4360ED20(a1, 66321, v279);
        // label LABEL_36:
        v43 = env;
        if (Object.class == 0) {
            v221 = NativeSupport.raw(a1);
            // goto LABEL_192;
        }
        v44 = NativeSupport.raw(a1, 3, Object.class, 0, v31);
        v44[0] = v41;
        if (Long.class == 0) {
            // goto LABEL_190;
        }
        if (Long.class == 0) {
            // goto LABEL_190;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_190;
        }
        v50 = Long.valueOf();
        v44[1] = v50;
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        v51 = Long.valueOf();
        v44[2] = v51;
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_190;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_190;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_190;
        }
        v55 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_186:
            v217 = NativeSupport.exceptionOccurred();
            // label LABEL_187:
            v220 = env;
            if (RuntimeException.class == 0) {
                // goto LABEL_493;
            }
            if ((NativeSupport.raw(a1, v217, RuntimeException.class)) == 0) {
                // goto LABEL_494;
            }
            // label LABEL_194:
            if (((int)(NativeSupport.raw(66323, v625))) != 0) {
                // goto LABEL_195;
            }
            if (Object.class == 0) {
                // goto LABEL_209;
            }
            if (lookup == 0) {
                // goto LABEL_209;
            }
            v242 = Object.lookup();
            // goto LABEL_209;
            v225 = env;
            if (Class.class == 0) {
                // goto LABEL_262;
            }
            v281 = NativeSupport.raw(a1, 3, Class.class, 0);
            v225 = env;
            // label LABEL_262:
            v240 = NativeSupport.raw(a1);
            // goto LABEL_263;
            NativeSupport.raw(a1, v281, 2, v284);
            if (methodType == 0) {
                // goto LABEL_209;
            }
            v288 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_209;
            }
            // goto LABEL_209;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_209;
            }
            v290 = env;
            if (self.findStatic == 0) {
                v240 = NativeSupport.raw(a1);
                // goto LABEL_263;
            }
            v611 = NativeSupport.raw(a1, "c");
            v242.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_209;
            }
            if (RuntimeException.class == 0) {
                v364 = NativeSupport.exceptionOccurred();
                // label LABEL_305:
                v365 = env;
                // label LABEL_460:
                NativeSupport.raw(a1, v364);
                return null;
            }
            v295 = env;
            v296 = NativeSupport.raw(a1, 3, Class.class, 0, v611, v288, MethodHandles.Lookup.class);
            v295 = env;
            NativeSupport.raw(a1, v296, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_261;
            }
            v301 = env;
            if (Long.TYPE == 0) {
                v315 = NativeSupport.raw(a1);
                // label LABEL_330:
                if ((v315 instanceof RuntimeException) == 0) {
                    // goto LABEL_459;
                }
                // goto LABEL_265;
            }
            v303 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v296[1] = v303;
            v296[2] = Long.TYPE;
            // label LABEL_261:
            // goto LABEL_330;
            v295 = env;
            v309 = NativeSupport.raw(a1, 3, Object.class, 0, v296);
            v309[0] = v242;
            v309[1] = "K";
            v309[2] = v307;
            v625 = InternalUtil.invokeMethodHandle();
            v625 = InternalUtil.spreadOf();
            v457 = NewGlobalRef(v625);
            v625 = sub_46EF4360ED20(a1, 66323, v457);
            // label LABEL_195:
            v225 = env;
            v226 = NativeSupport.raw(a1, 3, Object.class, 0);
            v226[0] = v315;
            v232 = Long.valueOf();
            v226[1] = v232;
            v233 = Long.valueOf();
            v226[2] = v233;
            v237 = InternalUtil.invokeSpread();
            v239 = env;
            if (NativeSupport.hasException()) {
                v240 = NativeSupport.raw(a1);
                // label LABEL_263:
                v223 = env;
                if (RuntimeException.class == 0) {
                    // goto LABEL_458;
                }
                if ((NativeSupport.raw(a1, v240, RuntimeException.class)) == 0) {
                    // goto LABEL_459;
                }
                // goto LABEL_265;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v237 != 0) {
                    Throw(v237);
                } else {
                    v386 = env;
                    if (NullPointerException.class == 0) {
                        v240 = NativeSupport.raw(a1);
                        // goto LABEL_263;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_209:
            v240 = NativeSupport.exceptionOccurred();
            // goto LABEL_263;
            // goto LABEL_262;
            // goto LABEL_261;
            v315 = NativeSupport.raw(a1);
            // goto LABEL_330;
        }
        // label LABEL_190:
        v221 = NativeSupport.exceptionOccurred();
        // label LABEL_192:
        v223 = env;
        if (RuntimeException.class == 0) {
            // goto LABEL_458;
        }
        if ((NativeSupport.raw(a1, v221, RuntimeException.class)) == 0) {
            // goto LABEL_459;
        }
        // goto LABEL_194;
        v57 = v55.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (v16 == 0) {
            if (v57 == 0) {
                // goto LABEL_437;
            }
            if (((int)(NativeSupport.raw(66325, v625))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_365;
                }
                if (lookup == 0) {
                    // goto LABEL_365;
                }
                v424 = Object.lookup();
                // goto LABEL_365;
                v370 = env;
                if (Class.class == 0) {
                    // goto LABEL_489;
                }
                v426 = NativeSupport.raw(a1, 3, Class.class, 0);
                v370 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_489;
                }
                NativeSupport.raw(a1, v426, 0, MethodHandles.Lookup.class);
                v370 = env;
                if (String.class == 0) {
                    // goto LABEL_489;
                }
                NativeSupport.raw(a1, v426, 1, String.class);
                v370 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_489;
                }
                NativeSupport.raw(a1, v426, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_365;
                }
                v432 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_365;
                }
                if (Qo.class == 0) {
                    // goto LABEL_365;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_365;
                }
                v436 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_531;
                }
                v618 = NativeSupport.raw(a1, "c");
                v626 = v424.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_365;
                }
                if (mx.class == 0) {
                    // goto LABEL_365;
                }
                v370 = env;
                if (Class.class == 0) {
                    // goto LABEL_489;
                }
                v439 = NativeSupport.raw(a1, 2, Class.class, 0, v618, v432, MethodHandles.Lookup.class);
                if (Long.class == 0) {
                    // goto LABEL_365;
                }
                v443 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_532;
                }
                v445 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v439[0] = v445;
                v439[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_365;
                }
                v448 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_365;
                }
                v370 = env;
                if (Object.class == 0) {
                    // goto LABEL_489;
                }
                v450 = NativeSupport.raw(a1, 3, Object.class, 0, v439);
                v450[0] = v424;
                v450[1] = "\u00a5";
                v450[2] = v448;
                if (InternalUtil.class == 0) {
                    // goto LABEL_365;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_365;
                }
                v625 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_365;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_365;
                }
                v625 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_365;
                }
                v456 = NewGlobalRef(v625);
                v625 = sub_46EF4360ED20(a1, 66325, v456);
            }
            v370 = env;
            if (Object.class == 0) {
                // goto LABEL_489;
            }
            v371 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_365;
            }
            if (Long.class == 0) {
                // goto LABEL_365;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_365;
            }
            v377 = Long.valueOf();
            v371[0] = v377;
            if (NativeSupport.hasException()) {
                // goto LABEL_365;
            }
            v378 = Long.valueOf();
            v371[1] = v378;
            if (NativeSupport.hasException()) {
                // goto LABEL_365;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_365;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_365;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_365;
            }
            v626 = InternalUtil.invokeSpread();
            v383 = env;
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_365;
            }
            if (((int)(NativeSupport.raw(66327, v625))) != 0) {
                // goto LABEL_423;
            }
            if (Object.class == 0) {
                // goto LABEL_365;
            }
            if (lookup == 0) {
                // goto LABEL_365;
            }
            v627 = Object.lookup();
            // goto LABEL_365;
            v370 = env;
            if (Class.class == 0) {
                // goto LABEL_489;
            }
            v460 = NativeSupport.raw(a1, 3, Class.class, 0);
            v370 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_489;
            }
            NativeSupport.raw(a1, v460, 0, MethodHandles.Lookup.class);
            v370 = env;
            if (String.class == 0) {
                // goto LABEL_489;
            }
            NativeSupport.raw(a1, v460, 1, String.class);
            v370 = env;
            if (MethodType.class == 0) {
                // goto LABEL_489;
            }
            NativeSupport.raw(a1, v460, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_365;
            }
            v466 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_365;
            }
            if (Qo.class == 0) {
                // goto LABEL_365;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_365;
            }
            v436 = env;
            NativeSupport.raw(a1, "c");
            v627 = v627.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_365;
            }
            if (Boolean.class == 0) {
                // goto LABEL_365;
            }
            v443 = env;
            v630 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v370 = env;
            if (Class.class == 0) {
                // goto LABEL_489;
            }
            v476 = NativeSupport.raw(a1, 3, Class.class, 0);
            v370 = env;
            if (Object.class == 0) {
                // goto LABEL_489;
            }
            NativeSupport.raw(a1, v476, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_365;
            }
            v443 = env;
            v482 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v476[1] = v482;
            v476[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_365;
            }
            v485 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_365;
            }
            v370 = env;
            if (Object.class == 0) {
                // goto LABEL_489;
            }
            v487 = NativeSupport.raw(a1, 3, Object.class, 0, v476, v466);
            v487[0] = v627;
            v487[1] = "F";
            v487[2] = v485;
            if (InternalUtil.class == 0) {
                // goto LABEL_365;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_365;
            }
            v625 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_365;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_365;
            }
            v625 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_365;
            }
            v493 = NewGlobalRef(v625);
            v625 = sub_46EF4360ED20(a1, 66327, v493);
            // label LABEL_423:
            v370 = env;
            v496 = NativeSupport.raw(a1, 3, Object.class, 0, v371);
            v496[0] = v626;
            v502 = Long.valueOf();
            v496[1] = v502;
            v503 = Long.valueOf();
            v496[2] = v503;
            v507 = InternalUtil.invokeSpread();
            v509 = v507.booleanValue();
            if (v509 == 0) {
                // goto LABEL_51;
            }
            // label LABEL_437:
            if (((int)(NativeSupport.raw(66330, v625))) != 0) {
                // goto LABEL_438;
            }
            if (Object.class == 0) {
                // goto LABEL_447;
            }
            if (lookup == 0) {
                // goto LABEL_447;
            }
            v519 = Object.lookup();
            // goto LABEL_447;
            v558 = env;
            v559 = NativeSupport.raw(a1, 3, Class.class, 0);
            v558 = env;
            NativeSupport.raw(a1, v559, 0, MethodHandles.Lookup.class);
            v558 = env;
            NativeSupport.raw(a1, v559, 1, String.class);
            v558 = env;
            NativeSupport.raw(a1, v559, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_447;
            }
            v566 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_447;
            }
            // goto LABEL_447;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_447;
            }
            v568 = env;
            if (self.findStatic == 0) {
                v520 = NativeSupport.raw(a1);
                // goto LABEL_448;
            }
            v622 = NativeSupport.raw(a1, "a");
            v626 = v519.findStatic();
            // goto LABEL_447;
            v558 = env;
            v572 = NativeSupport.raw(a1, 2, Class.class, 0, v622, v566, MethodHandles.Lookup.class);
            if (Integer.class == 0) {
                // goto LABEL_447;
            }
            v576 = env;
            v577 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v572[0] = v577;
            if (Long.class == 0) {
                // goto LABEL_447;
            }
            v576 = env;
            v581 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v572[1] = v581;
            v583 = MethodType.methodType();
            v558 = env;
            v585 = NativeSupport.raw(a1, 3, Object.class, 0, v572);
            v585[0] = v519;
            v585[1] = "k";
            v585[2] = v583;
            v625 = InternalUtil.invokeMethodHandle();
            v625 = InternalUtil.spreadOf();
            v591 = NewGlobalRef(v625);
            v625 = sub_46EF4360ED20(a1, 66330, v591);
            // label LABEL_438:
            v511 = env;
            v512 = NativeSupport.raw(a1, 2, Object.class, 0);
            v516 = Integer.valueOf();
            v512[0] = v516;
            v595 = Long.valueOf();
            v512[1] = v595;
            InternalUtil.invokeSpread();
            v600 = env;
            if (NativeSupport.hasException()) {
                v517 = NativeSupport.raw(a1);
                // label LABEL_452:
                v223 = env;
                if ((NativeSupport.raw(a1, v517, RuntimeException.class)) != 0) {
                    // goto LABEL_454;
                }
                // label LABEL_459:
                v365 = env;
                // goto LABEL_460;
                // label LABEL_458:
                NativeSupport.raw(a1);
                // goto LABEL_459;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                return null;
            }
            v517 = NativeSupport.exceptionOccurred();
            // goto LABEL_452;
            v517 = NativeSupport.raw(a1);
            // goto LABEL_452;
            // goto LABEL_447;
            // goto LABEL_521;
            // label LABEL_447:
            v520 = NativeSupport.exceptionOccurred();
            // goto LABEL_448;
            v520 = NativeSupport.raw(a1);
            // label LABEL_448:
            v220 = env;
            if ((NativeSupport.raw(a1, v520, RuntimeException.class)) != 0) {
                // label LABEL_454:
                if (((int)(NativeSupport.raw(66332, v625))) == 0) {
                    v525 = Object.lookup();
                    return null;
                    v527 = new Class[3];
                    v527[0] = MethodHandles.Lookup.class;
                    v527[1] = String.class;
                    v527[2] = MethodType.class;
                    v533 = MethodType.methodType();
                    return null;
                    v626 = v525.findStatic();
                    return null;
                    v538 = new Class[3];
                    v538[0] = Object.class;
                    v538[1] = Long.TYPE;
                    v538[2] = Long.TYPE;
                    v547 = MethodType.methodType();
                    v549 = new Object[3];
                    v549[0] = v525;
                    v549[1] = "K";
                    v549[2] = v547;
                    v625 = InternalUtil.invokeMethodHandle();
                    v625 = InternalUtil.spreadOf();
                    v555 = NewGlobalRef(v625);
                    v625 = sub_46EF4360ED20(a1, 66332, v555);
                }
                v318 = new Object[3];
                v318[0] = v520;
                // goto LABEL_268;
            }
            // label LABEL_494:
            Throw(v520);
            return null;
            // label LABEL_493:
            NativeSupport.raw(a1);
            // goto LABEL_494;
            // label LABEL_521:
            v520 = NativeSupport.raw(a1);
            // goto LABEL_448;
            // label LABEL_365:
            v384 = NativeSupport.exceptionOccurred();
            // goto LABEL_490;
            // label LABEL_489:
            v384 = NativeSupport.raw(a1);
            // goto LABEL_490;
            // label LABEL_532:
            v384 = NativeSupport.raw(a1);
            // goto LABEL_490;
            // label LABEL_531:
            v384 = NativeSupport.raw(a1);
            // goto LABEL_490;
        }
        if (v57 != 0) {
            // goto LABEL_437;
        }
        // label LABEL_51:
        if (((int)(NativeSupport.raw(66333, v625))) == 0) {
            v389 = Object.lookup();
            return null;
            v391 = new Class[3];
            v394 = env;
            NativeSupport.raw(a1, v391, 0, MethodHandles.Lookup.class);
            v391[1] = String.class;
            v391[2] = MethodType.class;
            v399 = MethodType.methodType();
            v626 = v389.findStatic();
            v405 = new Class[3];
            v405[0] = Object.class;
            v405[1] = Long.TYPE;
            v405[2] = Long.TYPE;
            v414 = MethodType.methodType();
            v416 = new Object[3];
            v416[0] = v389;
            v416[1] = "F";
            v416[2] = v414;
            v625 = InternalUtil.invokeMethodHandle();
            v625 = InternalUtil.spreadOf();
            v422 = NewGlobalRef(v625);
            v625 = sub_46EF4360ED20(a1, 66333, v422);
        }
        v59 = new Object[3];
        v59[0] = v41;
        v65 = Long.valueOf();
        v59[1] = v65;
        v66 = Long.valueOf();
        v59[2] = v66;
        v70 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(66336, v625))) == 0) {
            v73 = Object.lookup();
            return null;
            v75 = new Class[3];
            v75[0] = MethodHandles.Lookup.class;
            v75[1] = String.class;
            v75[2] = MethodType.class;
            v82 = MethodType.methodType();
            return null;
            v73.findStatic();
            return null;
            v87 = new Class[2];
            v87[0] = Integer.TYPE;
            v87[1] = Long.TYPE;
            v97 = MethodType.methodType();
            v99 = new Object[3];
            v99[0] = v73;
            v99[1] = "k";
            v99[2] = v97;
            v625 = InternalUtil.invokeMethodHandle();
            v625 = InternalUtil.spreadOf();
            v105 = NewGlobalRef(v625);
            v625 = sub_46EF4360ED20(a1, 66336, v105);
        }
        v107 = new Object[2];
        v111 = Integer.valueOf();
        v107[0] = v111;
        v115 = Long.valueOf();
        v107[1] = v115;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3f84ddd0  ((Ljava/lang/String;)Z)
    // lift confidence: low
    public static boolean p(String arg0) {
            long v6;
            long v7;
            long v12;
            long v14;
            long v17;
            long v19;
            Object[] v21 = new Object[3];

        v6 = env;
        if (URL.class == 0) {
            v12 = NativeSupport.raw(a1);
            // goto LABEL_16;
        }
        v7 = NativeSupport.raw(a1, URL.class);
        if (v7 == 0) {
            // goto LABEL_15;
        }
        if (URL.class == 0) {
            // goto LABEL_15;
        }
        if (URL.class == 0) {
            // goto LABEL_15;
        }
        if (self. >= init>) {
            // goto LABEL_15;
        }
        if (v7 != 0) {
            super.<init>(stack, URL.class);
            if (NativeSupport.hasException()) {
                // goto LABEL_15;
            }
            if (self.toURI == 0) {
                // goto LABEL_15;
            }
            if (v7 != 0) {
                v19 = v7.toURI();
                return false;
                // goto LABEL_15;
            }
        }
        v14 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_15:
        v12 = NativeSupport.exceptionOccurred();
        // goto LABEL_16;
        v12 = NativeSupport.raw(a1);
        // label LABEL_16:
        v17 = env;
        if (Exception.class != 0) {
            if ((NativeSupport.raw(a1, v12, Exception.class)) != 0) {
                return false;
            }
        } else {
            NativeSupport.raw(a1);
        }
        Throw(v12);
    }

    // native EA: 0x46ef3f84e020  ((Ljava/lang/String;)Z)
    // lift confidence: low
    public static boolean u(String arg0) {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            int v23;
            long v24;
            long v25;
            long v27;
            long v32;
            long v34;
            long v41;
            long v46;
            long v52;
            long v55;
            long v57;
            long v63;
            long v67;
            long v72;
            long v73;
            long v77;
            long v79;
            long v84;
            long v85;
            long v89;
            long v94;
            long v96;
            long v98;
            long v105;
            long v110;
            long v116;
            long v119;
            long v121;
            long v127;
            long v129;
            long v131;
            long v137;
            long v142;
            long v145;
            long v153;
            long v155;
            long v159;
            long v161;
            long v162;
            long v166;
            long v167;
            long v169;
            long v173;
            long v177;
            long v181;
            int v183;
            long v186;
            long v187;
            long v190;
            long v192;
            long v194;
            long v200;
            long v209;
            long v216;
            long v218;
            long v224;
            long v226;
            long v228;
            long v233;
            long v234;
            long v238;
            long v240;
            long v242;
            long v249;
            long v254;
            long v263;
            long v265;
            long v271;
            long v273;
            long v274;
            long v280;
            long v284;
            long v289;
            long v292;
            long v297;
            long v299;
            long v301;
            long v307;
            long v311;
            long v315;
            long v318;
            long v320;
            long v321;
            long v328;
            long v330;
            long v336;
            long v338;
            long v339;
            long v344;
            long v347;
            long v349;
            long v355;
            long v357;
            long v358;
            long v364;
            long v365;
            long v369;
            long v372;
            long v374;
            long v375;
            long v382;
            long v384;
            long v390;
            long v393;
            long v398;
            long v400;
            long v402;
            long v408;
            long v410;
            long v414;
            long v418;
            long v424;
            long v426;
            long v428;
            long v435;
            long v444;
            long v451;
            long v453;
            long v459;
            long v461;
            long v465;
            long v469;
            long v473;
            long v476;
            long v478;
            long v485;
            long v494;
            long v501;
            long v503;
            long v509;
            long v511;
            long v515;
            long v519;
            long v523;
            int v525;
            long v529;
            long v531;
            long v533;
            long v535;
            long v540;
            long v541;
            long v545;
            long v548;
            long v553;
            long v554;
            long v558;
            long v560;
            long v562;
            long v569;
            long v574;
            long v583;
            long v585;
            long v591;
            long v593;
            long v598;
            long v599;
            long v604;
            long v606;
            long v613;
            long v618;
            long v627;
            long v629;
            long v635;
            long v637;
            long v639;
            long v646;
            long v654;
            long v664;
            long v666;
            long v672;
            long v689;
            long v690;
            long v691;
            long v692;
            long v694;
            long v695;
            long v697;
            long v701;
            long v702;

        if (Qo.class == 0) {
            // goto LABEL_4;
        }
        if (Qo.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v8 = Qo.a ^ 0x8CCE980503D;
        if (((int)(NativeSupport.raw(66343, v689))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v32 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v34 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v34[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v34[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v34[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v41 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v694 = v32.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v46 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v52 = GetStaticObjectField(Long.class);
            v46[0] = v52;
            v46[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v55 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v57 = new Object[3];
            v57[0] = v32;
            v57[1] = "K";
            v57[2] = v55;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v689 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v689 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v63 = NewGlobalRef(v689);
            v689 = sub_46EF4360ED20(a1, 66343, v63);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v10 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v15 = Long.valueOf();
        v10[0] = v15;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v16 = Long.valueOf();
        v10[1] = v16;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v20 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (v20 != 0) {
        } else {
            if (arg0 == 0) {
                // goto LABEL_298;
            }
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.trim == 0) {
                // goto LABEL_4;
            }
            if (arg0 == 0) {
                // goto LABEL_300;
            }
            v690 = arg0.trim();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
        }
        // label LABEL_19:
        while (1) {
            v697 = 0;
            if (((int)(NativeSupport.raw(66348, v701))) != 0) {
            } else {
                __rdtsc();
                v25 = NativeSupport.newString(&47);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v701 = v25.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v27 = NewGlobalRef(v701);
                v24 = sub_46EF4360ED20(a1, 66348, v27);
            }
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.startsWith == 0) {
                // goto LABEL_4;
            }
            if (v690 == 0) {
                // goto LABEL_300;
            }
            v690 = v690.startsWith(v24);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v690) == 0) {
                // goto LABEL_72;
            }
            v691 = 1;
            if (self.substring == 0) {
                // goto LABEL_4;
            }
            if (v690 == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_4;
                }
                // goto LABEL_632;
            }
            v690 = v690.substring(v691);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v20 != 0) {
                break;
            }
            v23 = v697 + 1;
            if (((int)v697) >= 0xFF) {
                v690 = *((&0) + 1);
                // goto LABEL_19;
            }
        }
        // label LABEL_72:
        if (((int)(NativeSupport.raw(66350, v689))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v96 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v98 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v98[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v98[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v98[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v105 = MethodType.methodType();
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
            v695 = v96.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v110 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v116 = GetStaticObjectField(Long.class);
            v110[0] = v116;
            v110[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v119 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v121 = new Object[3];
            v121[0] = v96;
            v121[1] = "K";
            v121[2] = v119;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v689 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v689 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v127 = NewGlobalRef(v689);
            v689 = sub_46EF4360ED20(a1, 66350, v127);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v67 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v72 = Long.valueOf();
        v67[0] = v72;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v73 = Long.valueOf();
        v67[1] = v73;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v77 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(66351, v689))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v129 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v131 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v131[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v131[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v131[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v137 = MethodType.methodType();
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
            v129.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v142 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v145 = env;
            NativeSupport.raw(a1, v142, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v142[1] = Long.TYPE;
            v142[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v153 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v155 = new Object[3];
            v155[0] = v129;
            v155[1] = "F";
            v155[2] = v153;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v689 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v689 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v159 = NewGlobalRef(v689);
            v689 = sub_46EF4360ED20(a1, 66351, v159);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v79 = new Object[3];
        v79[0] = v77;
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v84 = Long.valueOf();
        v79[1] = v84;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v85 = Long.valueOf();
        v79[2] = v85;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v89 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (self.isBlank == 0) {
            // goto LABEL_4;
        }
        if (v690 == 0) {
            // goto LABEL_300;
        }
        v690 = (int)(v690.isBlank());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (v20 == 0) {
            if (((int)v690) == 0) {
                v690 = 0;
                v691 = 10862;
                v692 = Qo.a ^ 0x17AF0F6123EED1DC;
                if (((int)(NativeSupport.raw(66354, v689))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v192 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v194 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v194[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v194[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v194[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v200 = MethodType.methodType();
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
                    v695 = v192.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Integer.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v209 = new Class[2];
                    v209[0] = Integer.TYPE;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v209[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v216 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v218 = new Object[3];
                    v218[0] = v192;
                    v218[1] = "q";
                    v218[2] = v216;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v689 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v689 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v224 = NewGlobalRef(v689);
                    v689 = sub_46EF4360ED20(a1, 66354, v224);
                }
                v169 = new Object[2];
                v173 = Integer.valueOf();
                v169[0] = v173;
                v177 = Long.valueOf();
                v169[1] = v177;
                v181 = InternalUtil.invokeSpread();
                v691 = v181.intValue();
                v183 = v690 ^ v691;
                // goto LABEL_438;
                // goto LABEL_4;
            }
            v691 = 17175;
            v692 = Qo.a ^ 0x2EFFB08D90AE38A9;
            if (((int)(NativeSupport.raw(66355, v689))) != 0) {
                // label LABEL_154:
                v161 = env;
                if (Object.class != 0) {
                    v162 = NativeSupport.raw(a1, 2, Object.class, 0);
                    v166 = Integer.valueOf();
                    v162[0] = v166;
                    v311 = Long.valueOf();
                    v162[1] = v311;
                    v315 = InternalUtil.invokeSpread();
                    v691 = v315.intValue();
                    v183 = 0 ^ v691;
                    // goto LABEL_438;
                    v167 = NativeSupport.exceptionOccurred();
                } else {
                    v167 = NativeSupport.raw(a1);
                }
                v226 = env;
                if (RuntimeException.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_550;
                }
                if ((NativeSupport.raw(a1, v167, RuntimeException.class)) == 0) {
                    // label LABEL_550:
                    Throw(v167);
                    // goto LABEL_4;
                }
                // label LABEL_213:
                if (((int)(NativeSupport.raw(66357, v689))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v240 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v242 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v242[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v242[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v242[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v249 = MethodType.methodType();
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
                    v240.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v254 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v254[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v254[1] = Long.TYPE;
                    v254[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v263 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v265 = new Object[3];
                    v265[0] = v240;
                    v265[1] = "K";
                    v265[2] = v263;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v689 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v689 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v271 = NewGlobalRef(v689);
                    v689 = sub_46EF4360ED20(a1, 66357, v271);
                }
                v228 = new Object[3];
                v228[0] = v167;
                v233 = Long.valueOf();
                v228[1] = v233;
                v234 = Long.valueOf();
                v228[2] = v234;
                v238 = InternalUtil.invokeSpread();
                if (v238 != 0) {
                    // goto LABEL_518;
                }
                // goto LABEL_632;
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_178;
            }
            if (lookup == 0) {
                // goto LABEL_178;
            }
            v186 = Object.lookup();
            // goto LABEL_178;
            v273 = env;
            if (Class.class == 0) {
                // goto LABEL_281;
            }
            v274 = NativeSupport.raw(a1, 3, Class.class, 0);
            v273 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_281;
            }
            NativeSupport.raw(a1, v274, 0, MethodHandles.Lookup.class);
            v273 = env;
            if (String.class == 0) {
                // goto LABEL_281;
            }
            NativeSupport.raw(a1, v274, 1, String.class);
            v273 = env;
            if (MethodType.class == 0) {
                // goto LABEL_281;
            }
            NativeSupport.raw(a1, v274, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_178;
            }
            v280 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_178;
            }
            if (Qo.class == 0) {
                // goto LABEL_178;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_178;
            }
            v284 = env;
            if (self.findStatic == 0) {
                v187 = NativeSupport.raw(a1);
                // goto LABEL_179;
            }
            NativeSupport.raw(a1, aBxes);
            v695 = v186.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_178;
            }
            if (Integer.class == 0) {
                // goto LABEL_178;
            }
            v289 = env;
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v273 = env;
            if (Class.class == 0) {
                // goto LABEL_281;
            }
            v292 = NativeSupport.raw(a1, 2, Class.class, 0);
            v292[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_178;
            }
            v289 = env;
            v297 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v292[1] = v297;
            v299 = MethodType.methodType();
            v273 = env;
            v301 = NativeSupport.raw(a1, 3, Object.class, 0, v292, v280);
            v301[0] = v186;
            v301[1] = "q";
            v301[2] = v299;
            v689 = InternalUtil.invokeMethodHandle();
            v689 = InternalUtil.spreadOf();
            v307 = NewGlobalRef(v689);
            v689 = sub_46EF4360ED20(a1, 66355, v307);
            // goto LABEL_154;
            // goto LABEL_178;
            // label LABEL_281:
            v187 = NativeSupport.raw(a1);
            // goto LABEL_179;
            // label LABEL_178:
            v187 = NativeSupport.exceptionOccurred();
            // label LABEL_179:
            v190 = env;
            if (RuntimeException.class == 0) {
                // label LABEL_549:
                NativeSupport.raw(a1);
                // goto LABEL_550;
            }
            if ((NativeSupport.raw(a1, v187, RuntimeException.class)) == 0) {
                // goto LABEL_550;
            }
            // goto LABEL_213;
            v187 = NativeSupport.raw(a1);
            // goto LABEL_179;
        }
        v94 = v697;
        while (1) {
            v695 = v94;
            if (((int)(NativeSupport.raw(66358, v689))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_393;
                }
                if (lookup == 0) {
                    // goto LABEL_393;
                }
                v318 = Object.lookup();
                // goto LABEL_393;
                v320 = env;
                if (Class.class == 0) {
                    // goto LABEL_504;
                }
                v321 = NativeSupport.raw(a1, 3, Class.class, 0);
                v320 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_504;
                }
                NativeSupport.raw(a1, v321, 0, MethodHandles.Lookup.class);
                v320 = env;
                if (String.class == 0) {
                    // goto LABEL_504;
                }
                NativeSupport.raw(a1, v321, 1, String.class);
                v320 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_504;
                }
                NativeSupport.raw(a1, v321, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_393;
                }
                v328 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_393;
                }
                // goto LABEL_393;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_393;
                }
                v330 = env;
                if (self.findStatic == 0) {
                    v424 = NativeSupport.raw(a1);
                    // label LABEL_505:
                    v533 = env;
                    if ((NativeSupport.raw(a1, v424, RuntimeException.class)) == 0) {
                        // goto LABEL_550;
                    }
                    // label LABEL_507:
                    if (((int)(NativeSupport.raw(66360, v689))) != 0) {
                        // label LABEL_508:
                        v548 = new Object[3];
                        v548[0] = v424;
                        v553 = Long.valueOf();
                        v548[1] = v553;
                        v554 = Long.valueOf();
                        v548[2] = v554;
                        v558 = InternalUtil.invokeSpread();
                        if (v558 == 0) {
                            // goto LABEL_300;
                        }
                        // label LABEL_518:
                        Throw();
                    } else {
                        v560 = Object.lookup();
                        v562 = new Class[3];
                        v562[0] = MethodHandles.Lookup.class;
                        v562[1] = String.class;
                        v562[2] = MethodType.class;
                        v569 = MethodType.methodType();
                        v560.findStatic();
                        v574 = new Class[3];
                        v574[0] = Object.class;
                        v574[1] = Long.TYPE;
                        v574[2] = Long.TYPE;
                        v583 = MethodType.methodType();
                        v585 = new Object[3];
                        v585[0] = v560;
                        v585[1] = "K";
                        v585[2] = v583;
                        v689 = InternalUtil.invokeMethodHandle();
                        v689 = InternalUtil.spreadOf();
                        v591 = NewGlobalRef(v689);
                        v689 = sub_46EF4360ED20(a1, 66360, v591);
                        // goto LABEL_508;
                    }
                    // goto LABEL_4;
                    // label LABEL_519:
                    NativeSupport.raw(a1);
                    // goto LABEL_550;
                }
                NativeSupport.raw(a1, "c");
                v702 = v318.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_393;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_393;
                }
                v336 = env;
                if (Boolean.TYPE == 0) {
                    // goto LABEL_596;
                }
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v320 = env;
                // label LABEL_504:
                v424 = NativeSupport.raw(a1);
                // goto LABEL_505;
                NativeSupport.raw(a1, v338, 0, v339);
                if (Long.class == 0) {
                    // goto LABEL_393;
                }
                v336 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_596:
                    v424 = NativeSupport.raw(a1);
                    // goto LABEL_505;
                }
                v344 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v338[1] = v344;
                v338[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_393;
                }
                v347 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_393;
                }
                v320 = env;
                if (Object.class == 0) {
                    // goto LABEL_504;
                }
                v349 = NativeSupport.raw(a1, 3, Object.class, 0, v338, v328);
                v349[0] = v318;
                v349[1] = "F";
                v349[2] = v347;
                // label LABEL_393:
                v424 = NativeSupport.exceptionOccurred();
                // goto LABEL_505;
                v355 = NewGlobalRef(v689);
                v689 = sub_46EF4360ED20(a1, 66358, v355);
            }
            v357 = env;
            if (Object.class == 0) {
                v529 = NativeSupport.raw(a1);
                // goto LABEL_486;
            }
            v358 = NativeSupport.raw(a1, 3, Object.class, 0);
            v358[0] = v558;
            if (Long.class == 0) {
                // goto LABEL_485;
            }
            if (Long.class == 0) {
                // goto LABEL_485;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_485;
            }
            v364 = Long.valueOf();
            v358[1] = v364;
            if (NativeSupport.hasException()) {
                // goto LABEL_393;
            }
            v365 = Long.valueOf();
            v358[2] = v365;
            if (NativeSupport.hasException()) {
                // goto LABEL_393;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_485;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_485;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_485;
            }
            v369 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_393;
            }
            // label LABEL_485:
            v529 = NativeSupport.exceptionOccurred();
            // label LABEL_486:
            v190 = env;
            if (RuntimeException.class == 0) {
                // goto LABEL_549;
            }
            if ((NativeSupport.raw(a1, v529, RuntimeException.class)) != 0) {
                // goto LABEL_507;
            }
            // goto LABEL_550;
            v690 = (int)(v369.method());
            if (NativeSupport.hasException()) {
                // goto LABEL_393;
            }
            // goto LABEL_298;
            v694 = MethodType.methodType;
            if (MethodType.methodType == 0) {
                v690 = 0;
                v691 = 2656;
                v692 = Qo.a ^ 0x363C31DEF20171D3;
                if (((int)(NativeSupport.raw(66361, v689))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v426 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v428 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v428[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v428[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v428[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v435 = MethodType.methodType();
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
                    v426.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Integer.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v444 = new Class[2];
                    v444[0] = Integer.TYPE;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v444[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v451 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v453 = new Object[3];
                    v453[0] = v426;
                    v453[1] = "q";
                    v453[2] = v451;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v689 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v689 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v459 = NewGlobalRef(v689);
                    v689 = sub_46EF4360ED20(a1, 66361, v459);
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v461 = new Object[2];
                if (Integer.class == 0) {
                    // goto LABEL_4;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_4;
                }
                v465 = Integer.valueOf();
                v461[0] = v465;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_4;
                }
                v469 = Long.valueOf();
                v461[1] = v469;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_4;
                }
                v473 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Integer.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intValue == 0) {
                    // goto LABEL_4;
                }
                v691 = v473.intValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v183 = v690 ^ v691;
                // goto LABEL_437;
            }
            v690 = v694;
            v691 = 21494;
            v692 = Qo.a ^ 0x6F211060E5FAA84D;
            if (((int)(NativeSupport.raw(66363, v689))) == 0) {
                break;
            }
            // label LABEL_376:
            v374 = env;
            if (Object.class == 0) {
                // goto LABEL_594;
            }
            v410 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_489;
            }
            if (Integer.class == 0) {
                // goto LABEL_489;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_489;
            }
            v414 = Integer.valueOf();
            v410[0] = v414;
            if (NativeSupport.hasException()) {
                // goto LABEL_489;
            }
            if (Long.class == 0) {
                // goto LABEL_489;
            }
            if (Long.class == 0) {
                // goto LABEL_489;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_489;
            }
            v418 = Long.valueOf();
            v410[1] = v418;
            if (NativeSupport.hasException()) {
                // goto LABEL_489;
            }
            // label LABEL_489:
            v531 = NativeSupport.exceptionOccurred();
            // goto LABEL_490;
            v183 = v690 ^ v691;
            // label LABEL_437:
            // label LABEL_438:
            v694 = v695;
            v690 = v183 ^ v694;
            v691 = 17175;
            v692 = Qo.a ^ 0x2EFFB08D90AE38A9;
            if (((int)(NativeSupport.raw(66367, v689))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v476 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v478 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v478[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v478[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v478[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v485 = MethodType.methodType();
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
                v476.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Integer.class == 0) {
                    // goto LABEL_4;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_4;
                }
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v494 = new Class[2];
                v494[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v494[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v501 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v503 = new Object[3];
                v503[0] = v476;
                v503[1] = "q";
                v503[2] = v501;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v689 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v689 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v509 = NewGlobalRef(v689);
                v689 = sub_46EF4360ED20(a1, 66367, v509);
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v511 = new Object[2];
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_4;
            }
            v515 = Integer.valueOf();
            v511[0] = v515;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v519 = Long.valueOf();
            v511[1] = v519;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v523 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (self.intValue == 0) {
                // goto LABEL_4;
            }
            v691 = v523.intValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v525 = v690 ^ v691;
            v690 = v690 ^ v691;
            if (((int)(v694 + 1)) < 0x100) {
                v94 = (int)(v694 + 1);
        }
            if (v690 != 1) {
                if ((v690 != 0) && (v690 != 3)) {
                    if (v690 == 2) {
                        if (((int)(NativeSupport.raw(66366, v689, 0, 0))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            if (lookup == 0) {
                                // goto LABEL_4;
                            }
                            v637 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v639 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_4;
                            }
                            v639[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            v639[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v639[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_4;
                            }
                            v646 = MethodType.methodType();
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
                            v637.findStatic();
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
                            v654 = new Class[4];
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v654[0] = Object.class;
                            v654[1] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_4;
                            }
                            v654[2] = Long.TYPE;
                            v654[3] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v664 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v666 = new Object[3];
                            v666[0] = v637;
                            v666[1] = "F";
                            v666[2] = v664;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_4;
                            }
                            v689 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_4;
                            }
                            v689 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v672 = NewGlobalRef(v689);
                            v689 = sub_46EF4360ED20(a1, 66366, v672);
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v593 = new Object[4];
                        v593[0] = v89;
                        v593[1] = v690;
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_4;
                        }
                        v598 = Long.valueOf();
                        v593[2] = v598;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v599 = Long.valueOf();
                        v593[3] = v599;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_4;
                        }
                        InternalUtil.invokeSpread();
                        if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                            // goto LABEL_4;
                        }
                        v690 = 1;
                        if (0 == 0) {
                            return false;
                        }
                        // label LABEL_299:
                        PopLocalFrame(0);
                        return false;
                    }
                    // label LABEL_300:
                    if (NullPointerException.class == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_632;
                }
                // label LABEL_298:
                v690 = 0;
                if (0 == 0) {
                    return false;
                }
                // goto LABEL_299;
            }
        }
        if (Object.class == 0) {
            // goto LABEL_489;
        }
        if (lookup == 0) {
            // goto LABEL_489;
        }
        v372 = Object.lookup();
        // goto LABEL_489;
        v374 = env;
        if (Class.class == 0) {
            // goto LABEL_594;
        }
        v375 = NativeSupport.raw(a1, 3, Class.class, 0);
        v374 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_594;
        }
        NativeSupport.raw(a1, v375, 0, MethodHandles.Lookup.class);
        v374 = env;
        if (String.class == 0) {
            // goto LABEL_594;
        }
        NativeSupport.raw(a1, v375, 1, String.class);
        v374 = env;
        if (MethodType.class == 0) {
            // goto LABEL_594;
        }
        NativeSupport.raw(a1, v375, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_489;
        }
        v382 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_489;
        }
        // goto LABEL_489;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_489;
        }
        v384 = env;
        NativeSupport.raw(a1, aBxes);
        v372.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_489;
        }
        if (Integer.class == 0) {
            // goto LABEL_489;
        }
        v390 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_629;
        }
        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v374 = env;
        if (Class.class == 0) {
            // label LABEL_594:
            v531 = NativeSupport.raw(a1);
            // goto LABEL_490;
        }
        v393 = NativeSupport.raw(a1, 2, Class.class, 0);
        v393[0] = Integer.TYPE;
        if (Long.class == 0) {
            // goto LABEL_489;
        }
        v390 = env;
        if (Long.TYPE == 0) {
            // label LABEL_629:
            v531 = NativeSupport.raw(a1);
            // goto LABEL_490;
        }
        v398 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v393[1] = v398;
        if (MethodType.class == 0) {
            // goto LABEL_489;
        }
        v400 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_489;
        }
        v374 = env;
        if (Object.class == 0) {
            // goto LABEL_594;
        }
        v402 = NativeSupport.raw(a1, 3, Object.class, 0, v393, v382);
        v402[0] = v372;
        v402[1] = "q";
        v402[2] = v400;
        if (InternalUtil.class == 0) {
            // goto LABEL_489;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_489;
        }
        v689 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_489;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_489;
        }
        v689 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_489;
        }
        v408 = NewGlobalRef(v689);
        v689 = sub_46EF4360ED20(a1, 66363, v408);
        // goto LABEL_376;
        v531 = NativeSupport.raw(a1);
        // label LABEL_490:
        v533 = env;
        if (RuntimeException.class == 0) {
            // goto LABEL_519;
        }
        if ((NativeSupport.raw(a1, v531, RuntimeException.class)) == 0) {
            // goto LABEL_550;
        }
        if (((int)(NativeSupport.raw(66365, v689))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v604 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v606 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v606[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v606[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v606[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v613 = MethodType.methodType();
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
            v604.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v618 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v618[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v618[1] = Long.TYPE;
            v618[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v627 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v629 = new Object[3];
            v629[0] = v604;
            v629[1] = "K";
            v629[2] = v627;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v689 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v689 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v635 = NewGlobalRef(v689);
            v689 = sub_46EF4360ED20(a1, 66365, v635);
        }
        v535 = new Object[3];
        v535[0] = v531;
        v540 = Long.valueOf();
        v535[1] = v540;
        v541 = Long.valueOf();
        v535[2] = v541;
        v545 = InternalUtil.invokeSpread();
        if (v545 != 0) {
            // goto LABEL_518;
        }
        // label LABEL_632:
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    public static void W(IntFunction arg0) {
        // non-native method; body present in original jar bytecode
    }

    private static void lambda$sendPredictiveAction$0(aa arg0, long arg1, IntFunction arg2, int arg3, int arg4) {
        // non-native method; body present in original jar bytecode
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3f855f50  ((Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;)
    // lift confidence: high
    private static RuntimeException a(RuntimeException arg0) {
        return arg0;
    }

    // native EA: 0x46ef3f855f60  (([B)Ljava/lang/String;)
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
            sub_46EF43749FB0(&0, stack, (stack) - (stack), stack);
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

    // native EA: 0x46ef3f8566f0  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x1A28;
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
        if (Qo.class == 0) {
            // goto LABEL_186;
        }
        if (Qo.c == 0) {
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
        if (Qo.c == 0) {
            // goto LABEL_183;
        }
        v129 = Qo.c.get(v9);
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
        if (Qo.class == 0) {
            // goto LABEL_23;
        }
        if (Qo.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (Qo.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, Qo.class, Qo.d);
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
        if (((int)(NativeSupport.raw(66356, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 66356, v84);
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
        if (((int)(NativeSupport.raw(66359, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 66359, v108);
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
                    v129 = NativeSupport.raw(a1, Qo.class, Qo.d);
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
                                    if (Qo.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= Qo.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(66364, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 66364, v112);
                                    }
                                    if (Qo.b[0] == 0) {
                                        break;
                                    }
                                    v129 = Qo.b[0].getBytes(v106);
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
                                    v129 = Qo.a(v129);
                                    if (Qo.c == 0) {
                                        break;
                                    }
                                    v129 = Qo.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(66362, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x6F0051002F0061);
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
                v30 = sub_46EF4360ED20(a1, 66362, v58);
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

    // native EA: 0x46ef3f8583f0  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef3f8584f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = Qo.a(v67);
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

    // native EA: 0x46ef3f859030  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Qo.class == 0) {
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
        if (Qo.class == 0) {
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
        if (((int)(NativeSupport.raw(66368, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 66368, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(66369, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 66369, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(66370, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 66370, v82);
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
            super.<init>(v89, Qo.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3f85a1e0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x1D5A;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (Qo.f == 0) {
            // goto LABEL_206;
        }
        v158 = Qo.f.get(v9);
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
        if (Qo.e == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= Qo.e.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(Qo.e, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(Qo.e, v40, 2);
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
        if (Qo.g == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = Qo.g.get(v158);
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
            if (((int)(NativeSupport.raw(66371, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 66371, v119);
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
            if (((int)(NativeSupport.raw(66372, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 66372, v125);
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
                        if (((int)(NativeSupport.raw(66376, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x6F0051002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 66376, v155);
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
            if (Qo.class == 0) {
                // goto LABEL_185;
            }
            if (Qo.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (Qo.g == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, Qo.class, Qo.g);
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
        if (Qo.f == 0) {
            // goto LABEL_206;
        }
        v158 = Qo.f.putIfAbsent(v9);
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

    // native EA: 0x46ef3f85c4c0  ((IJIIJ)I)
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

    // native EA: 0x46ef3f85c590  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = Qo.b(v73);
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

    // native EA: 0x46ef3f85d190  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Qo.class == 0) {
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
        if (((int)(NativeSupport.raw(66373, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 66373, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(66374, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 66374, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(66375, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 66375, v86);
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

    // native EA: 0x46ef3f85e400  ((JJ)I)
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
        if (Qo.class == 0) {
            // goto LABEL_138;
        }
        if (Qo.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Qo.i == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Qo.i.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Qo.i[0] != 0) {
            // goto LABEL_7;
        }
        if (Qo.class == 0) {
            // goto LABEL_138;
        }
        if (Qo.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Qo.h == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Qo.h.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Qo.h[0] != 0) && ((Qo.h[0] instanceof String) != 0)) {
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
                    v62 = ((-41) + ((v5 >> 35) & 0x7F)) + ((((-41) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Qo.h[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Qo.h[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Qo.h[0].toCharArray();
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
                        if (Qo.class == 0) {
                            break;
                        }
                        if (Qo.i == 0) {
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
                        if (Qo.i == 0) {
                            // goto LABEL_135;
                        }
                        Qo.i[(int)v6] = v50;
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

    // native EA: 0x46ef3f85f2c0  (()V)
    // lift confidence: low
    private static void a() {
            long v42;
            long v44;
            long v46;
            long v48;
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
            long v83;
            long v85;
            long v86;
            long v88;
            long v89;
            long v91;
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
            long v157;
            long v158;
            long v159;
            long v160;
            long v161;
            long v162;
            long v163;
            long v164;
            long v165;
            long v166;
            long v167;
            long v168;
            long v169;
            long v170;
            long v171;
            long v172;
            long v173;
            long v174;
            long v175;
            long v176;
            long v177;
            long v178;
            long v179;
            long v180;
            long v181;
            long v182;
            long v183;
            long v184;
            long v185;
            long v186;
            long v187;
            Object[] v232 = new Object[3];
            Object[] v234 = new Object[4];
            Object[] v236 = new Object[4];
            Object[] v238 = new Object[5];
            Object[] v241 = new Object[5];
            Object[] v244 = new Object[5];
            Object[] v247 = new Object[5];
            Object[] v250 = new Object[5];
            Object[] v253 = new Object[5];
            Object[] v255 = new Object[8];
            Object[] v258 = new Object[8];
            Object[] v261 = new Object[4];
            Object[] v262 = new Object[4];
            Object[] v263 = new Object[6];
            Object[] v265 = new Object[7];
            Object[] v267 = new Object[8];
            Object[] v269 = new Object[8];
            Object[] v271 = new Object[6];
            Object[] v272 = new Object[6];
            Object[] v273 = new Object[6];
            Object[] v274 = new Object[6];
            Object[] v275 = new Object[11];

        if (((int)(NativeSupport.raw(66377, v187))) != 0) {
            if (Qo.h != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v46 = NativeSupport.newString(&0x330051007B003E);
            v187 = v46.intern();
            v48 = NewGlobalRef(v187);
            v187 = sub_46EF4360ED20(env, 66377, v48);
            if (Qo.h != 0) {
                // label LABEL_7:
                Qo.h[0] = v187;
                Qo.h[1] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(66378, v186))) != 0) {
                    if (Qo.i != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v50 = NativeSupport.newString(stack);
                    v186 = v50.intern();
                    v52 = NewGlobalRef(v186);
                    v186 = sub_46EF4360ED20(env, 66378, v52);
                    if (Qo.i != 0) {
                        // label LABEL_17:
                        Qo.i[1] = v186;
                        if (((int)(NativeSupport.raw(66379, v185))) != 0) {
                        } else {
                            __rdtsc();
                            v53 = NativeSupport.newString(&0x1E001E0035);
                            v185 = v53.intern();
                            v55 = NewGlobalRef(v185);
                            v185 = sub_46EF4360ED20(env, 66379, v55);
                        }
                        Qo.h[2] = v185;
                        if (((int)(NativeSupport.raw(66380, v184))) != 0) {
                        } else {
                            __rdtsc();
                            v56 = NativeSupport.newString(&0x64004B00140036);
                            v184 = v56.intern();
                            v58 = NewGlobalRef(v184);
                            v184 = sub_46EF4360ED20(env, 66380, v58);
                        }
                        Qo.h[3] = v184;
                        if (((int)(NativeSupport.raw(66381, v183))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v59 = NativeSupport.newString(stack);
                            v183 = v59.intern();
                            v61 = NewGlobalRef(v183);
                            v183 = sub_46EF4360ED20(env, 66381, v61);
                        }
                        Qo.h[4] = v183;
                        if (((int)(NativeSupport.raw(66382, v182))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v62 = NativeSupport.newString(&0x220075002B002F);
                            v182 = v62.intern();
                            v64 = NewGlobalRef(v182);
                            v182 = sub_46EF4360ED20(env, 66382, v64);
                        }
                        Qo.h[5] = v182;
                        if (((int)(NativeSupport.raw(66383, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v65 = NativeSupport.newString(&2162812);
                            v181 = v65.intern();
                            v67 = NewGlobalRef(v181);
                            v181 = sub_46EF4360ED20(env, 66383, v67);
                        }
                        Qo.h[6] = v181;
                        if (((int)(NativeSupport.raw(66384, v180))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v68 = NativeSupport.newString(stack);
                            v180 = v68.intern();
                            v70 = NewGlobalRef(v180);
                            v180 = sub_46EF4360ED20(env, 66384, v70);
                        }
                        Qo.h[7] = v180;
                        Qo.h[8] = Void.TYPE;
                        if (((int)(NativeSupport.raw(66385, v179))) != 0) {
                            if (Qo.i != 0) {
                                // label LABEL_45:
                                Qo.i[8] = v179;
                                if (((int)(NativeSupport.raw(66386, v178))) != 0) {
                                } else {
                                    __rdtsc();
                                    v74 = NativeSupport.newString(&0x260078003A005D);
                                    v178 = v74.intern();
                                    v76 = NewGlobalRef(v178);
                                    v178 = sub_46EF4360ED20(env, 66386, v76);
                                }
                                Qo.h[9] = v178;
                                if (((int)(NativeSupport.raw(66387, v177))) != 0) {
                                } else {
                                    __rdtsc();
                                    v77 = NativeSupport.newString(&0x56004900300027);
                                    v177 = v77.intern();
                                    v79 = NewGlobalRef(v177);
                                    v177 = sub_46EF4360ED20(env, 66387, v79);
                                }
                                Qo.h[10] = v177;
                                if (((int)(NativeSupport.raw(66388, v176))) != 0) {
                                } else {
                                    __rdtsc();
                                    v80 = NativeSupport.newString(&0x7D0015001D002F);
                                    v176 = v80.intern();
                                    v82 = NewGlobalRef(v176);
                                    v176 = sub_46EF4360ED20(env, 66388, v82);
                                }
                                Qo.h[11] = v176;
                                if (((int)(NativeSupport.raw(66389, v175))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v83 = NativeSupport.newString(&0x24000E0049005D);
                                    v175 = v83.intern();
                                    v85 = NewGlobalRef(v175);
                                    v175 = sub_46EF4360ED20(env, 66389, v85);
                                }
                                Qo.h[12] = v175;
                                if (((int)(NativeSupport.raw(66390, v174))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v86 = NativeSupport.newString(stack);
                                    v174 = v86.intern();
                                    v88 = NewGlobalRef(v174);
                                    v174 = sub_46EF4360ED20(env, 66390, v88);
                                }
                                Qo.h[13] = v174;
                                if (((int)(NativeSupport.raw(66391, v173))) != 0) {
                                } else {
                                    __rdtsc();
                                    v89 = NativeSupport.newString(&0xE001E00050001);
                                    v173 = v89.intern();
                                    v91 = NewGlobalRef(v173);
                                    v173 = sub_46EF4360ED20(env, 66391, v91);
                                }
                                Qo.h[14] = v173;
                                Qo.h[15] = Integer.TYPE;
                                if (((int)(NativeSupport.raw(66392, v172))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v42 = NativeSupport.newString(stack);
                                    v172 = v42.intern();
                                    v44 = NewGlobalRef(v172);
                                    v172 = sub_46EF4360ED20(env, 66392, v44);
                                }
                                if (Qo.i != 0) {
                                    Qo.i[15] = v172;
                                    if (((int)(NativeSupport.raw(66393, v171))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v92 = NativeSupport.newString(stack);
                                        v171 = v92.intern();
                                        v94 = NewGlobalRef(v171);
                                        v171 = sub_46EF4360ED20(env, 66393, v94);
                                    }
                                    Qo.h[16] = v171;
                                    if (((int)(NativeSupport.raw(66395, v170))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v96 = NativeSupport.newString(stack);
                                        v170 = v96.intern();
                                        v98 = NewGlobalRef(v170);
                                        v170 = sub_46EF4360ED20(env, 66395, v98);
                                    }
                                    Qo.h[17] = v170;
                                    if (((int)(NativeSupport.raw(66397, v169))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v100 = NativeSupport.newString(stack);
                                        v169 = v100.intern();
                                        v102 = NewGlobalRef(v169);
                                        v169 = sub_46EF4360ED20(env, 66397, v102);
                                    }
                                    Qo.h[18] = v169;
                                    if (((int)(NativeSupport.raw(66398, v168))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v104 = NativeSupport.newString(stack);
                                        v168 = v104.intern();
                                        v106 = NewGlobalRef(v168);
                                        v168 = sub_46EF4360ED20(env, 66398, v106);
                                    }
                                    Qo.h[19] = v168;
                                    if (((int)(NativeSupport.raw(66399, v167))) != 0) {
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
                                        v108 = NativeSupport.newString(stack);
                                        v167 = v108.intern();
                                        v110 = NewGlobalRef(v167);
                                        v167 = sub_46EF4360ED20(env, 66399, v110);
                                    }
                                    Qo.h[20] = v167;
                                    if (((int)(NativeSupport.raw(66400, v166))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v112 = NativeSupport.newString(stack);
                                        v166 = v112.intern();
                                        v114 = NewGlobalRef(v166);
                                        v166 = sub_46EF4360ED20(env, 66400, v114);
                                    }
                                    Qo.h[21] = v166;
                                    if (((int)(NativeSupport.raw(66401, v165))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v116 = NativeSupport.newString(stack);
                                        v165 = v116.intern();
                                        v118 = NewGlobalRef(v165);
                                        v165 = sub_46EF4360ED20(env, 66401, v118);
                                    }
                                    Qo.h[22] = v165;
                                    if (((int)(NativeSupport.raw(66402, v164))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v120 = NativeSupport.newString(stack);
                                        v164 = v120.intern();
                                        v122 = NewGlobalRef(v164);
                                        v164 = sub_46EF4360ED20(env, 66402, v122);
                                    }
                                    Qo.h[23] = v164;
                                    if (((int)(NativeSupport.raw(66403, v163))) != 0) {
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
                                        v124 = NativeSupport.newString(stack);
                                        v163 = v124.intern();
                                        v126 = NewGlobalRef(v163);
                                        v163 = sub_46EF4360ED20(env, 66403, v126);
                                    }
                                    Qo.h[24] = v163;
                                    if (((int)(NativeSupport.raw(66404, v162))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v128 = NativeSupport.newString(stack);
                                        v162 = v128.intern();
                                        v130 = NewGlobalRef(v162);
                                        v162 = sub_46EF4360ED20(env, 66404, v130);
                                    }
                                    Qo.h[25] = v162;
                                    if (((int)(NativeSupport.raw(66405, v161))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v132 = NativeSupport.newString(stack);
                                        v161 = v132.intern();
                                        v134 = NewGlobalRef(v161);
                                        v161 = sub_46EF4360ED20(env, 66405, v134);
                                    }
                                    Qo.h[26] = v161;
                                    if (((int)(NativeSupport.raw(66406, v160))) != 0) {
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
                                        v136 = NativeSupport.newString(stack);
                                        v160 = v136.intern();
                                        v138 = NewGlobalRef(v160);
                                        v160 = sub_46EF4360ED20(env, 66406, v138);
                                    }
                                    Qo.h[27] = v160;
                                    if (((int)(NativeSupport.raw(66407, v159))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v140 = NativeSupport.newString(stack);
                                        v159 = v140.intern();
                                        v142 = NewGlobalRef(v159);
                                        v159 = sub_46EF4360ED20(env, 66407, v142);
                                    }
                                    Qo.h[28] = v159;
                                    if (((int)(NativeSupport.raw(66409, v158))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v144 = NativeSupport.newString(stack);
                                        v158 = v144.intern();
                                        v146 = NewGlobalRef(v158);
                                        v158 = sub_46EF4360ED20(env, 66409, v146);
                                    }
                                    Qo.h[29] = v158;
                                    if (((int)(NativeSupport.raw(66410, v157))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v148 = NativeSupport.newString(stack);
                                        v157 = v148.intern();
                                        v150 = NewGlobalRef(v157);
                                        v157 = sub_46EF4360ED20(env, 66410, v150);
                                    }
                                    Qo.h[30] = v157;
                                    if (((int)(NativeSupport.raw(66412, v156))) != 0) {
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
                                        v152 = NativeSupport.newString(stack);
                                        v156 = v152.intern();
                                        v154 = NewGlobalRef(v156);
                                        v156 = sub_46EF4360ED20(env, 66412, v154);
                                    }
                                    Qo.h[31] = v156;
                                    return;
                                }
                                // label LABEL_147:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v71 = NativeSupport.newString(stack);
                            v179 = v71.intern();
                            v73 = NewGlobalRef(v179);
                            v179 = sub_46EF4360ED20(env, 66385, v73);
                            if (Qo.i != 0) {
                                // goto LABEL_45;
                            }
                        }
                        // goto LABEL_147;
                    }
                }
                // goto LABEL_147;
            }
        }
        // goto LABEL_147;
    }

    // native EA: 0x46ef3f862940  ((JJ)Ljava/lang/Class;)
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

        v53 = Qo.a(arg0);
        v54 = v53;
        if (Qo.h == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Qo.h.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Qo.h[0] == 0) || (v15 = Qo.h[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Qo.h[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Qo.class == 0) {
            // goto LABEL_41;
        }
        if (Qo.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Qo.i == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Qo.class, Qo.i);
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
        if (Qo.class == 0) {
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
        if (Qo.class == 0) {
            // goto LABEL_41;
        }
        if (Qo.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Qo.class, Qo.h);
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

    // native EA: 0x46ef3f863120  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3f8635a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Qo.class == 0) {
            // goto LABEL_4;
        }
        if (Qo.a == 0) {
            // goto LABEL_4;
        }
        v30 = Qo.a(arg0);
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
                if (Qo.class == 0) {
                    // goto LABEL_4;
                }
                if (Qo.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Qo.b(v30);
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

    // native EA: 0x46ef3f863980  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Qo.class == 0) {
            // goto LABEL_4;
        }
        if (Qo.a == 0) {
            // goto LABEL_4;
        }
        v150 = Qo.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Qo.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Qo.h == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Qo.h.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Qo.h[0] != 0) {
            v16 = Qo.h[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Qo.i == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Qo.i == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Qo.i.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Qo.i[0] != 0) {
                        v150 = Qo.i[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Qo.i[0] != 0) {
                            v150 = Qo.i[0].substring(v151);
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
                            if (Qo.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Qo.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Qo.b(v150);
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
                            if (Qo.i[0] != 0) {
                                v150 = Qo.i[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Qo.i[0] != 0) {
                                    v150 = Qo.i[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Qo.i[0] != 0) {
                                        v150 = Qo.i[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Qo.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Qo.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Qo.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Qo.h == 0) {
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
                                                if (Qo.h == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Qo.h[(int)v151] = v124;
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
                                                        if (Qo.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Qo.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Qo.b(v150);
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
                                            if (Qo.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Qo.i[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(66394, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 66394, v94);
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
                                                if (((int)(NativeSupport.raw(66396, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 66396, v148);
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
                                            if (Qo.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Qo.i[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Qo.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Qo.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Qo.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Qo.b(&0x4027191BE3739);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Qo.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Qo.class == 0) {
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
        v108 = Qo.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Qo.h[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Qo.h[0].getKey();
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

    // native EA: 0x46ef3f865960  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3f8660e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Qo.class == 0) {
            // goto LABEL_4;
        }
        if (Qo.a == 0) {
            // goto LABEL_4;
        }
        v37 = Qo.a(arg0);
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
                if (Qo.class == 0) {
                    // goto LABEL_4;
                }
                if (Qo.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Qo.b(v37);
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

    // native EA: 0x46ef3f866540  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Qo.class == 0) {
            // goto LABEL_4;
        }
        if (Qo.a == 0) {
            // goto LABEL_4;
        }
        v315 = Qo.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Qo.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Qo.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Qo.h.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Qo.h[0] == 0) || (v16 = Qo.h[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Qo.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Qo.h[0] != 0) {
                v315 = Qo.h[0].getKey();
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
        if (Qo.class == 0) {
            // goto LABEL_4;
        }
        if (Qo.b == 0) {
            // goto LABEL_4;
        }
        v315 = Qo.b(v315);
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
                if (Qo.class == 0) {
                    // goto LABEL_4;
                }
                if (Qo.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Qo.b(v315);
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
        if (Qo.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Qo.a == 0) {
                // goto LABEL_4;
            }
            v315 = Qo.a(&AbstractMap.SimpleImmutableEntry.i[0]);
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
            if (((int)(NativeSupport.raw(66408, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 66408, v105);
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
                v315 = Qo.b(&0x4027191BE3739);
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
                            if (Qo.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Qo.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Qo.b(v315);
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
                        if (Qo.h == 0) {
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
                        if (Qo.h == 0) {
                            // goto LABEL_289;
                        }
                        Qo.h[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(66411, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 66411, v172);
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
                        if (((int)(NativeSupport.raw(66413, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 66413, v197);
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
                        if (Qo.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Qo.h[0].getName();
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
                        if (Qo.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Qo.h[0].getName();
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
                                if (((int)(NativeSupport.raw(66414, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 66414, v223);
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
                        if (Qo.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Qo.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Qo.b(&0x4027191BE3739);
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
            if (Qo.class == 0) {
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

    // native EA: 0x46ef3f869a60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 165)) > 0x1F) || (, !(_bittest(&(-2147483615), (int)(v139 + 91))))) {
            if (((int)v139) != 73) {
                if (Qo.class == 0) {
                    // goto LABEL_19;
                }
                if (Qo.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (Qo.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, Qo.class, Qo.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (Qo.h == 0) {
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
                v139 = NativeSupport.raw(a1, Qo.class, Qo.h);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (Qo.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, Qo.class, Qo.a, arg4);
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
                                    if (v139 == 75) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 70) {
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
        if (Qo.class == 0) {
            // goto LABEL_19;
        }
        if (Qo.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, Qo.class, Qo.c, arg4);
        v20 = env;
        if (Qo.h == 0) {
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
        v139 = NativeSupport.raw(a1, Qo.class, Qo.h);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (Qo.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, Qo.class, Qo.a, arg4);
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
                            case 73:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 165:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 170:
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
        if (((int)(NativeSupport.raw(66418, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 66418, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(66419, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 66419, v111);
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
        if (((int)(NativeSupport.raw(66420, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 66420, v114);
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

    // native EA: 0x46ef3f86b870  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Qo.a(arg0);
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

    // native EA: 0x46ef3f86bef0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Qo.class == 0) {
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
        if (Qo.class == 0) {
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
        if (((int)(NativeSupport.raw(66415, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 66415, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(66416, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 66416, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(66417, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 66417, v79);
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
            super.<init>(v86, Qo.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3f86d0a0  (()V)
    // lift confidence: low
    private static void _1c714eafc34cc00a55fe017e907ef6dc() {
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
            long v75;
            long v77;
            int v82;
            int v85;
            int v89;
            long v90;
            int v94;
            long v100;
            long v101;
            long v103;
            long v112;
            int v114;
            int v117;
            long v118;
            int v125;
            long v126;
            long v128;
            int v129;
            long v130;
            int v134;
            long v141;
            long v148;
            long v153;
            long v154;
            long v156;
            long v161;
            long v162;
            long v164;
            long v168;
            long v172;
            int v173;
            int v174;
            long v181;
            int v183;
            long v195;
            long v200;
            long v202;
            long v203;
            long v205;
            int v214;
            long v217;
            long v218;
            long v220;
            long v224;
            long v226;
            long v228;
            long v230;
            long v232;
            long v234;
            long v236;
            long v238;
            long v240;
            int v254;
            int v256;
            long v258;
            int v259;
            long v261;
            int v262;
            long v264;
            int v265;
            long v267;
            int v268;
            int v270;
            int v274;
            long v275;
            int v276;
            long v277;
            int v278;
            long v279;
            int v280;
            long v281;
            int v282;
            long v283;
            int v284;
            long v285;
            int v286;
            long v287;
            int v288;
            long v289;
            int v290;
            long v301;
            int v310;
            long v311;
            long v313;
            long v315;
            long v316;
            long v318;
            long v321;
            long v323;
            long v325;
            long v327;
            long v329;
            long v331;
            long v333;
            long v335;
            int v342;
            long v352;
            long v358;
            long v360;
            long v367;
            long v372;
            long v382;
            long v384;
            long v390;
            long v392;
            long v396;
            long v400;
            long v404;
            long v414;
            long v415;
            long v416;
            long v417;
            long v420;
            long v422;
            long v423;
            long v424;
            long v426;
            long v427;
            long v428;
            int v429;
            long v430;
            long v443;
            long v445;
            long v446;
            long v447;
            long v448;
            long v449;
            long v450;
            long v451;
            long v452;
            long v453;
            long v454;
            long v455;
            int v523;
            int v526;
            Object[] v527 = new Object[2];
            Object[] v529 = new Object[2];
            Object[] v531 = new Object[2];
            Object[] v533 = new Object[4];
            Object[] v535 = new Object[4];
            Object[] v536 = new Object[8];
            Object[] v538 = new Object[6];
            Object[] v539 = new Object[30];
            Object[] v540 = new Object[80];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v414 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v414 == 0) {
            // goto LABEL_419;
        }
        v414 = v414.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Ui == 0) {
            // goto LABEL_4;
        }
        v414 = odd.Ui(v414);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Qo.class == 0) {
            // goto LABEL_4;
        }
        if (Qo.a == 0) {
            // goto LABEL_4;
        }
        Qo.a = v414;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = Qo.a ^ 0x709C3E5B05C1;
        v414 = (int)(((Qo.a ^ 0x709C3E5B05C1) >> 32) >>> 32);
        v414 = 32;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v414 = new Object[(int)v414];
        if (v414 == 0) {
            // goto LABEL_4;
        }
        if (Qo.h == 0) {
            // goto LABEL_4;
        }
        Qo.h = v414;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v414 = 32;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v414 = new String[(int)v414];
        if (v414 == 0) {
            // goto LABEL_4;
        }
        if (Qo.i == 0) {
            // goto LABEL_4;
        }
        Qo.i = v414;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Qo.a == 0) {
            // goto LABEL_4;
        }
        Qo.a();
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
        v416.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v25 == 0) {
            // goto LABEL_419;
        }
        super.<init>(v416);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Qo.class == 0) {
            // goto LABEL_4;
        }
        if (Qo.d == 0) {
            // goto LABEL_4;
        }
        Qo.d = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(66421, v455))) != 0) {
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
            v455 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v455);
            v30 = sub_46EF4360ED20(a1, 66421, v49);
        }
        v414 = Cipher.getInstance(v30);
        v415 = (int)(((int)(v414 >>> 32)) >>> 32);
        v415 = 2;
        if (((int)(NativeSupport.raw(66422, v454))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v454 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v454);
            v35 = sub_46EF4360ED20(a1, 66422, v52);
        }
        v416.m256i_i64[0] = v35;
        v416.m256i_i64[0] = SecretKeyFactory.getInstance(v416);
        v416.m256i_i32[2] = 8;
        v39 = new byte[8];
        v416.m256i_i64[1] = v39;
        if (v39 != 0) {
            v416.m256i_i64[2] = v39;
            v416.m256i_i32[6] = 0;
            v428 = HIBYTE(Qo.a);
            v424 = SHIBYTE(Qo.a);
            v417 = (int)(SHIBYTE(Qo.a));
            if ((v416.m256i_i32[6] >= v39.length) || (v416.m256i_i32[6] < 0)) {
                // label LABEL_360:
                // goto LABEL_420;
            }
            NativeSupport.setByteArrayRegion(v39, v416.m256i_u32[6], 1, v417);
            while (1) {
                v416.m256i_i64[2] = v416.m256i_i64[1];
                v416.m256i_i32[6] = 1;
                v56 = ((long)(v14 << 8)) >> 56;
                v417 = (int)(((int)(v56 >>> 32)) >>> 32);
                v417 = (byte)v56;
                if (v416.m256i_i64[1] == 0) {
                    break;
                }
                v57 = v416.m256i_i64[1].length;
                if ((v416.m256i_i32[6] >= v57) || (v416.m256i_i32[6] < 0)) {
                    // goto LABEL_360;
                }
                NativeSupport.setByteArrayRegion(v416.m256i_i64[1], v416.m256i_u32[6], 1, v417);
                if (0 < 0xFF) {
                    v53 = 0 + 1;
                } else {
                    v526 = *v416.m256i_i8;
                    *v416.m256i_i8 = v526;
                }
                v416.m256i_i32[4] = ++v44;
                v416.m256i_i32[6] = 8;
                v43 = 8 + 8;
                if (8 == 56) {
                    v416.m256i_i64[2] = new DESKeySpec();
                    if (v416.m256i_i64[2] != 0) {
                        *(v416.m256i_u64[2]) = *(v416.m256i_u64[1]);
                        v416.m256i_i64[1] = v416.m256i_i64[3];
                        v416.m256i_i64[2] = v416.m256i_i64[3];
                        v416.m256i_i64[3] = v416.m256i_i64[2];
                        if (v416.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v416.m256i_u64[3]);
                        if (v416.m256i_i64[0] == 0) {
                            break;
                        }
                        v416.m256i_i64[0] = v416.m256i_i64[0].generateSecret(v416.m256i_u64[1]);
                        v64 = new IvParameterSpec();
                        v416.m256i_i64[1] = v64;
                        if (v64 != 0) {
                            v416.m256i_i64[2] = v64;
                            v416.m256i_i32[6] = 8;
                            v416.m256i_i64[3] = new byte[8];
                            if (v416.m256i_i64[3] != 0) {
                                if (v416.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v416.m256i_u64[3]);
                                if (v414 == 0) {
                                    break;
                                }
                                v414.init(v415);
                                v414 = 12;
                                v71 = env;
                                v72 = NativeSupport.raw(a1, (int)v414, String.class, 0);
                                if (v72 != 0) {
                                    v414 = 0;
                                    if (((int)(NativeSupport.raw(66423, v453))) != 0) {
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
                                        v453 = v75.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v77 = NewGlobalRef(v453);
                                        v74 = sub_46EF4360ED20(a1, 66423, v77);
                                    }
                                    v414 = sub_46EF4360F510(a1, v74);
                                    // label LABEL_94:
                                    v420 = 0;
                                    v423 = 0;
                                    v89 = (-1) + 1;
                                    v415 = (-1) + 1;
                                    v90 = (int)(((int)(v415 >>> 32)) >>> 32);
                                    v416.m256i_i32[2] = 16;
                                    v90 = (16 + (-1)) + 1;
                                    v416.m256i_i64[0] = v90;
                                    if (v74 == 0) {
                                        break;
                                    }
                                    v414 = v74.substring(v415);
                                    while (1) {
                                        v422 = v420;
                                        v423 = v414;
                                        v430 = 16;
                                        v415 = -1;
                                        if (((int)(NativeSupport.raw(66425, v451))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v101 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v451 = v101.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v103 = NewGlobalRef(v451);
                                            v100 = sub_46EF4360ED20(a1, 66425, v103);
                                        }
                                        v416.m256i_i64[0] = v100;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.getBytes == 0) {
                                            break;
                                        }
                                        if (v414 == 0) {
                                            // goto LABEL_419;
                                        }
                                        v415 = v414.getBytes(v416);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v416.m256i_i64[0] = v415;
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v414 == 0) {
                                            // goto LABEL_419;
                                        }
                                        v415 = v414.doFinal(v416);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (Qo.class == 0) {
                                            break;
                                        }
                                        if (Qo.a == 0) {
                                            break;
                                        }
                                        v415 = Qo.a(v415);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.intern == 0) {
                                            break;
                                        }
                                        if (v415 == 0) {
                                            // goto LABEL_419;
                                        }
                                        v415 = v415.intern();
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)v422) >= 0xFF) {
                                            v112 = v415;
                                        } else {
                                            v114 = v422 + 1;
                                        }
                                        v426 = v114;
                                        v416.m256i_i32[0] = v423;
                                        v416.m256i_i64[0] = v415;
                                        if (((int)v112) != 0) {
                                            if (v72 == 0) {
                                                // goto LABEL_419;
                                            }
                                            v72[0] = /*value unresolved*/ null;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v414 = v89 + v430;
                                            v117 = v89 + v430;
                                            v415 = __PAIR64__((int)(v414 >>> 32), v423);
                                            if ((v89 + ((int)v430)) < ((int)v423)) {
                                                v430 = v89 + v430;
                                                v415 = v117;
                                                if (v74 == 0) {
                                                    // goto LABEL_419;
                                                }
                                                v414 = v74.charAt(v415);
                                                v134 = v423 + 1;
                                                v82 = v426 + 1;
                                                v85 = v423 + 1;
                                                if (((int)v426) == 255) {
                                                }
                                                // goto LABEL_94;
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(66424, v452))) != 0) {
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
                                                v126 = NativeSupport.newString(stack);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v452 = v126.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v128 = NewGlobalRef(v452);
                                                v118 = sub_46EF4360ED20(a1, 66424, v128);
                                            }
                                            v414 = sub_46EF4360F510(a1, v118);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                        } else {
                                            if (v72 == 0) {
                                                // goto LABEL_419;
                                            }
                                            v72[0] = /*value unresolved*/ null;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v414 = v89 + v430;
                                            v415 = __PAIR64__((int)(v414 >>> 32), v423);
                                            if ((v89 + ((int)v430)) >= ((int)v423)) {
                                                if (Qo.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Qo.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                Qo.b = v72;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (ConcurrentHashMap.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v141 = new ConcurrentHashMap();
                                                if (v141 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v141 == 0) {
                                                    // goto LABEL_419;
                                                }
                                                super.<init>();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (Qo.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Qo.c == 0) {
                                                    // goto LABEL_4;
                                                }
                                                Qo.c = v141;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (HashMap.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v148 = new HashMap();
                                                if (v148 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v416.m256i_i32[0] = 13;
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v148 == 0) {
                                                    // goto LABEL_419;
                                                }
                                                super.<init>(v416);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (Qo.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Qo.g == 0) {
                                                    // goto LABEL_4;
                                                }
                                                Qo.g = v148;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (((int)(NativeSupport.raw(66426, v450))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v154 = NativeSupport.newString(stack);
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.intern == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v450 = v154.intern();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v156 = NewGlobalRef(v450);
                                                    v153 = sub_46EF4360ED20(a1, 66426, v156);
                                                }
                                                if (Cipher.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Cipher.getInstance == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v414 = Cipher.getInstance(v153);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v415 = (int)(((int)(v414 >>> 32)) >>> 32);
                                                v415 = 2;
                                                if (((int)(NativeSupport.raw(66427, v449))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v162 = NativeSupport.newString(&4522052);
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.intern == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v449 = v162.intern();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v164 = NewGlobalRef(v449);
                                                    v161 = sub_46EF4360ED20(a1, 66427, v164);
                                                }
                                                v416.m256i_i64[0] = v161;
                                                if (SecretKeyFactory.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (SecretKeyFactory.getInstance == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v416.m256i_i64[0] = SecretKeyFactory.getInstance(v416);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v416.m256i_i32[2] = 8;
                                                v168 = new byte[8];
                                                v416.m256i_i64[1] = v168;
                                                if (v168 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v416.m256i_i64[2] = v168;
                                                v416.m256i_i32[6] = 0;
                                                v417 = __PAIR64__((int)(v428 >>> 32), v424);
                                                if ((v416.m256i_i32[6] >= v168.length) || (v416.m256i_i32[6] < 0)) {
                                                    // goto LABEL_360;
                                                }
                                                NativeSupport.setByteArrayRegion(v168, v416.m256i_u32[6], 1, v417);
                                                while (1) {
                                                    v416.m256i_i64[2] = v416.m256i_i64[1];
                                                    v422 = 1;
                                                    v416.m256i_i32[6] = 1;
                                                    v181 = ((long)(v14 << 8)) >> 56;
                                                    v417 = (int)(((int)(v181 >>> 32)) >>> 32);
                                                    v417 = (byte)v181;
                                                    if (v416.m256i_i64[1] == 0) {
                                                        // goto LABEL_419;
                                                    }
                                                    v183 = v416.m256i_i64[1].length;
                                                    if ((v416.m256i_i32[6] >= v183) || (v416.m256i_i32[6] < 0)) {
                                                        // goto LABEL_360;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v416.m256i_i64[1], v416.m256i_u32[6], 1, v417);
                                                    if (v426 >= 0xFF) {
                                                        v523 = *v416.m256i_i8;
                                                        *v416.m256i_i8 = v523;
                                                    } else {
                                                        ++v174;
                                                    }
                                                    v173 = v422 + 1;
                                                    v416.m256i_i32[4] = v422 + 1;
                                                    v416.m256i_i32[6] = 8;
                                                    v172 = 8 + 8;
                                                    v428 = 0;
                                                    if (v172 == 64) {
                                                        if (DESKeySpec.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v416.m256i_i64[2] = new DESKeySpec();
                                                        if (v416.m256i_i64[2] == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        *(v416.m256i_u64[2]) = *(v416.m256i_u64[1]);
                                                        v416.m256i_i64[1] = v416.m256i_i64[3];
                                                        v416.m256i_i64[2] = v416.m256i_i64[3];
                                                        v416.m256i_i64[3] = v416.m256i_i64[2];
                                                        if (self. >= init>) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (v416.m256i_i64[2] == 0) {
                                                            // goto LABEL_419;
                                                        }
                                                        super.<init>(v416.m256i_u64[3]);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (SecretKeyFactory.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.generateSecret == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (v416.m256i_i64[0] == 0) {
                                                            // goto LABEL_419;
                                                        }
                                                        v416.m256i_i64[0] = v416.m256i_i64[0].generateSecret(v416.m256i_u64[1]);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (IvParameterSpec.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v195 = new IvParameterSpec();
                                                        v416.m256i_i64[1] = v195;
                                                        if (v195 == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v416.m256i_i64[2] = v195;
                                                        v416.m256i_i32[6] = 8;
                                                        v416.m256i_i64[3] = new byte[8];
                                                        if (v416.m256i_i64[3] == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (IvParameterSpec.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self. >= init>) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (v416.m256i_i64[2] == 0) {
                                                            // goto LABEL_419;
                                                        }
                                                        super.<init>(v416.m256i_u64[3]);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Cipher.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.init == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (v414 == 0) {
                                                            // goto LABEL_419;
                                                        }
                                                        v414.init(v415);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v414 = 17;
                                                        v200 = new long[17];
                                                        if (v200 == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v414 = 0;
                                                        if (((int)(NativeSupport.raw(66428, v448))) != 0) {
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
                                                            v203 = NativeSupport.newString(stack);
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.intern == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v448 = v203.intern();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v205 = NewGlobalRef(v448);
                                                            v202 = sub_46EF4360ED20(a1, 66428, v205);
                                                        }
                                                        v414 = sub_46EF4360F510(a1, v202);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v415 = 0;
                                                        v416.m256i_i32[0] = 8;
                                                        if (String.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        // label LABEL_234:
                                                        v420 = v414;
                                                        v430 = v428;
                                                        v428 = 8;
                                                        if (self.substring == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (v202 == 0) {
                                                            // goto LABEL_419;
                                                        }
                                                        v414 = v202.substring(v415);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (((int)(NativeSupport.raw(66429, v447))) != 0) {
                                                        } else {
                                                            __rdtsc();
                                                            __rdtsc();
                                                            __rdtsc();
                                                            v218 = NativeSupport.newString(stack);
                                                            if (self.intern == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v447 = v218.intern();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v220 = NewGlobalRef(v447);
                                                            v217 = sub_46EF4360ED20(a1, 66429, v220);
                                                        }
                                                        if (self.getBytes == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (v414 != 0) {
                                                            v414 = v414.getBytes(v217);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v415 = 0;
                                                            v416.m256i_i64[0] = v414;
                                                            v416.m256i_i32[2] = 0;
                                                            if (v414 != 0) {
                                                                if ((v416.m256i_i32[2] < v414.length) && (v416.m256i_i32[2] >= 0)) {
                                                                    v224 = GetPrimitiveArrayCritical(v414, 0);
                                                                    v416.m256i_i32[0] = *(v224 + v416.m256i_i32[2]);
                                                                    ReleasePrimitiveArrayCritical(v414, v224, 2);
                                                                    v416.m256i_i64[0] = ((long)v416.m256i_u32[0]) << 56;
                                                                    v416.m256i_i64[1] = v414;
                                                                    v416.m256i_i32[4] = 1;
                                                                    if ((v416.m256i_i32[4] < v414.length) && (v416.m256i_i32[4] >= 0)) {
                                                                        v226 = GetPrimitiveArrayCritical(v414, 0);
                                                                        v416.m256i_i32[2] = *(v226 + v416.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v414, v226, 2);
                                                                        v416.m256i_i64[2] = 2;
                                                                        v416.m256i_i64[0] = ((long)v416.m256i_u8[8]) << 48;
                                                                        v416.m256i_i64[1] = v414;
                                                                        if ((v416.m256i_i32[4] < v414.length) && (v416.m256i_i32[4] >= 0)) {
                                                                            v228 = GetPrimitiveArrayCritical(v414, 0);
                                                                            v416.m256i_i32[2] = *(v228 + v416.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v414, v228, 2);
                                                                            v416.m256i_i64[2] = 3;
                                                                            v416.m256i_i64[0] = ((long)v416.m256i_u8[8]) << 40;
                                                                            v416.m256i_i64[1] = v414;
                                                                            if ((v416.m256i_i32[4] < v414.length) && (v416.m256i_i32[4] >= 0)) {
                                                                                v230 = GetPrimitiveArrayCritical(v414, 0);
                                                                                v416.m256i_i32[2] = *(v230 + v416.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v414, v230, 2);
                                                                                v416.m256i_i64[2] = 4;
                                                                                v416.m256i_i64[0] = ((long)v416.m256i_u8[8]) << 32;
                                                                                v416.m256i_i64[1] = v414;
                                                                                if ((v416.m256i_i32[4] < v414.length) && (v416.m256i_i32[4] >= 0)) {
                                                                                    v232 = GetPrimitiveArrayCritical(v414, 0);
                                                                                    v416.m256i_i32[2] = *(v232 + v416.m256i_i32[4]);
                                                                                    ReleasePrimitiveArrayCritical(v414, v232, 2);
                                                                                    v416.m256i_i64[2] = 5;
                                                                                    v416.m256i_i64[0] = (int)(v416.m256i_i32[2] << 24);
                                                                                    v416.m256i_i64[1] = v414;
                                                                                    if ((v416.m256i_i32[4] < v414.length) && (v416.m256i_i32[4] >= 0)) {
                                                                                        v234 = GetPrimitiveArrayCritical(v414, 0);
                                                                                        v416.m256i_i32[2] = *(v234 + v416.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v414, v234, 2);
                                                                                        v416.m256i_i64[2] = 6;
                                                                                        v416.m256i_i64[0] = v416.m256i_u8[8] << 16;
                                                                                        v416.m256i_i64[1] = v414;
                                                                                        if ((v416.m256i_i32[4] < v414.length) && (v416.m256i_i32[4] >= 0)) {
                                                                                            v236 = GetPrimitiveArrayCritical(v414, 0);
                                                                                            v416.m256i_i32[2] = *(v236 + v416.m256i_i32[4]);
                                                                                            ReleasePrimitiveArrayCritical(v414, v236, 2);
                                                                                            v416.m256i_i64[2] = 7;
                                                                                            v416.m256i_i64[0] = (int)(v416.m256i_i16[4] << 8);
                                                                                            v416.m256i_i64[1] = v414;
                                                                                            if ((v416.m256i_i32[4] < v414.length) && (v416.m256i_i32[4] >= 0)) {
                                                                                                v238 = GetPrimitiveArrayCritical(v414, 0);
                                                                                                v416.m256i_i32[2] = *(v238 + v416.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v414, v238, 2);
                                                                                                v416.m256i_i64[0] = v416.m256i_u8[8];
                                                                                                v416.m256i_i64[1] = 0xFFFFFFFF;
                                                                                                *(v416.m256i_u64[1]) = *v416.m256i_i8;
                                                                                                v416.m256i_i64[0] = v416.m256i_i64[2];
                                                                                                v416.m256i_i32[2] = 8;
                                                                                                v240 = new byte[8];
                                                                                                v416.m256i_i64[1] = v240;
                                                                                                if (v240 == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v429 = 0 + 1;
                                                                                                while (1) {
                                                                                                    v428 = v428;
                                                                                                    v420 = v420;
                                                                                                    v416.m256i_i64[2] = v240;
                                                                                                    v416.m256i_i32[6] = 0;
                                                                                                    v417 = (int)(SHIBYTE(v416.m256i_i64[1]));
                                                                                                    if (v416.m256i_i32[6] >= v240.length) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v416.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v240, v416.m256i_u32[6], 1, v417);
                                                                                                    v416.m256i_i64[2] = v416.m256i_i64[1];
                                                                                                    v416.m256i_i32[6] = 1;
                                                                                                    v417 = (int)(SBYTE6(v416.m256i_i64[1]));
                                                                                                    v254 = v416.m256i_i64[1].length;
                                                                                                    if (v416.m256i_i32[6] >= v254) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v416.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v416.m256i_i64[1], v416.m256i_u32[6], 1, v417);
                                                                                                    v416.m256i_i64[2] = v416.m256i_i64[1];
                                                                                                    v416.m256i_i32[6] = 2;
                                                                                                    v417 = (int)(SBYTE5(v416.m256i_i64[1]));
                                                                                                    v256 = v416.m256i_i64[1].length;
                                                                                                    if (v416.m256i_i32[6] >= v256) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v416.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v416.m256i_i64[1], v416.m256i_u32[6], 1, v417);
                                                                                                    v416.m256i_i64[2] = v416.m256i_i64[1];
                                                                                                    v416.m256i_i32[6] = 3;
                                                                                                    v258 = (int)(v416.m256i_i64[1] >>> 32);
                                                                                                    v258 = SBYTE4(v416.m256i_i64[1]);
                                                                                                    v259 = v416.m256i_i64[1].length;
                                                                                                    if (v416.m256i_i32[6] >= v259) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v416.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v416.m256i_i64[1], v416.m256i_u32[6], 1, v258);
                                                                                                    v416.m256i_i64[2] = v416.m256i_i64[1];
                                                                                                    v416.m256i_i32[6] = 4;
                                                                                                    v261 = v416.m256i_i64[1] >> 24;
                                                                                                    v261 = SBYTE3(v416.m256i_i64[1]);
                                                                                                    v262 = v416.m256i_i64[1].length;
                                                                                                    if (v416.m256i_i32[6] >= v262) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v416.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v416.m256i_i64[1], v416.m256i_u32[6], 1, v261);
                                                                                                    v416.m256i_i64[2] = v416.m256i_i64[1];
                                                                                                    v416.m256i_i32[6] = 5;
                                                                                                    v264 = v416.m256i_i64[1] >> 16;
                                                                                                    v264 = SBYTE2(v416.m256i_i64[1]);
                                                                                                    v265 = v416.m256i_i64[1].length;
                                                                                                    if (v416.m256i_i32[6] >= v265) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v416.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v416.m256i_i64[1], v416.m256i_u32[6], 1, v264);
                                                                                                    v416.m256i_i64[2] = v416.m256i_i64[1];
                                                                                                    v416.m256i_i32[6] = 6;
                                                                                                    v267 = v416.m256i_i64[1] >> 8;
                                                                                                    v267 = SBYTE1(v416.m256i_i64[1]);
                                                                                                    v268 = v416.m256i_i64[1].length;
                                                                                                    if (v416.m256i_i32[6] >= v268) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v416.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v416.m256i_i64[1], v416.m256i_u32[6], 1, v267);
                                                                                                    v416.m256i_i64[2] = v416.m256i_i64[1];
                                                                                                    v416.m256i_i32[6] = 7;
                                                                                                    v417 = (int)(((int)(v416.m256i_i64[1] >>> 32)) >>> 32);
                                                                                                    v417 = (byte)v416.m256i_i64[1];
                                                                                                    v270 = v416.m256i_i64[1].length;
                                                                                                    if ((v416.m256i_i32[6] >= v270) || (v416.m256i_i32[6] < 0)) {
                                                                                                        break;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v416.m256i_i64[1], v416.m256i_u32[6], 1, v417);
                                                                                                    v416.m256i_i64[1] = v414;
                                                                                                    v416.m256i_i64[2] = v416.m256i_i64[1];
                                                                                                    if (Cipher.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (self.doFinal == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (v416.m256i_i64[1] == 0) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    v416.m256i_i64[1] = v416.m256i_i64[1].doFinal(v416.m256i_u64[2]);
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v416.m256i_i32[4] = 0;
                                                                                                    if (v416.m256i_i64[1] == 0) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    v274 = v416.m256i_i64[1].length;
                                                                                                    if (v416.m256i_i32[4] >= v274) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v416.m256i_i32[4] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    v275 = GetPrimitiveArrayCritical(v416.m256i_i64[1], 0);
                                                                                                    v416.m256i_i32[2] = *(v275 + v416.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v416.m256i_i64[1], v275, 2);
                                                                                                    v416.m256i_i64[1] = ((long)v416.m256i_u32[2]) << 56;
                                                                                                    v416.m256i_i64[2] = v416.m256i_i64[1];
                                                                                                    v416.m256i_i32[6] = 1;
                                                                                                    v276 = v416.m256i_i64[1].length;
                                                                                                    if (v416.m256i_i32[6] >= v276) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v416.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    v277 = GetPrimitiveArrayCritical(v416.m256i_i64[1], 0);
                                                                                                    v416.m256i_i32[4] = *(v277 + v416.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v416.m256i_i64[1], v277, 2);
                                                                                                    v416.m256i_i64[3] = 2;
                                                                                                    v416.m256i_i64[1] = ((long)v416.m256i_u8[16]) << 48;
                                                                                                    v416.m256i_i64[2] = v416.m256i_i64[1];
                                                                                                    v278 = v416.m256i_i64[1].length;
                                                                                                    if (v416.m256i_i32[6] >= v278) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v416.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    v279 = GetPrimitiveArrayCritical(v416.m256i_i64[1], 0);
                                                                                                    v416.m256i_i32[4] = *(v279 + v416.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v416.m256i_i64[1], v279, 2);
                                                                                                    v416.m256i_i64[3] = 3;
                                                                                                    v416.m256i_i64[1] = ((long)v416.m256i_u8[16]) << 40;
                                                                                                    v416.m256i_i64[2] = v416.m256i_i64[1];
                                                                                                    v280 = v416.m256i_i64[1].length;
                                                                                                    if (v416.m256i_i32[6] >= v280) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v416.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    v281 = GetPrimitiveArrayCritical(v416.m256i_i64[1], 0);
                                                                                                    v416.m256i_i32[4] = *(v281 + v416.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v416.m256i_i64[1], v281, 2);
                                                                                                    v416.m256i_i64[3] = 4;
                                                                                                    v416.m256i_i64[1] = ((long)v416.m256i_u8[16]) << 32;
                                                                                                    v416.m256i_i64[2] = v416.m256i_i64[1];
                                                                                                    v282 = v416.m256i_i64[1].length;
                                                                                                    if (v416.m256i_i32[6] >= v282) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v416.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    v283 = GetPrimitiveArrayCritical(v416.m256i_i64[1], 0);
                                                                                                    v416.m256i_i32[4] = *(v283 + v416.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v416.m256i_i64[1], v283, 2);
                                                                                                    v416.m256i_i64[3] = 5;
                                                                                                    v416.m256i_i64[1] = (int)(v416.m256i_i32[4] << 24);
                                                                                                    v416.m256i_i64[2] = v416.m256i_i64[1];
                                                                                                    v284 = v416.m256i_i64[1].length;
                                                                                                    if (v416.m256i_i32[6] >= v284) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v416.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    v285 = GetPrimitiveArrayCritical(v416.m256i_i64[1], 0);
                                                                                                    v416.m256i_i32[4] = *(v285 + v416.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v416.m256i_i64[1], v285, 2);
                                                                                                    v416.m256i_i64[3] = 6;
                                                                                                    v416.m256i_i64[1] = v416.m256i_u8[16] << 16;
                                                                                                    v416.m256i_i64[2] = v416.m256i_i64[1];
                                                                                                    v286 = v416.m256i_i64[1].length;
                                                                                                    if (v416.m256i_i32[6] >= v286) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v416.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    v287 = GetPrimitiveArrayCritical(v416.m256i_i64[1], 0);
                                                                                                    v416.m256i_i32[4] = *(v287 + v416.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v416.m256i_i64[1], v287, 2);
                                                                                                    v416.m256i_i64[3] = 7;
                                                                                                    v416.m256i_i64[1] = (int)(v416.m256i_i16[8] << 8);
                                                                                                    v416.m256i_i64[2] = v416.m256i_i64[1];
                                                                                                    v288 = v416.m256i_i64[1].length;
                                                                                                    if ((v416.m256i_i32[6] >= v288) || (v416.m256i_i32[6] < 0)) {
                                                                                                        break;
                                                                                                    }
                                                                                                    v289 = GetPrimitiveArrayCritical(v416.m256i_i64[1], 0);
                                                                                                    v416.m256i_i32[4] = *(v289 + v416.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v416.m256i_i64[1], v289, 2);
                                                                                                    v416.m256i_i64[3] = 255;
                                                                                                    v416.m256i_i64[1] = v416.m256i_u8[16];
                                                                                                    *(v416.m256i_u64[1]) = *v416.m256i_i8;
                                                                                                    v416.m256i_i64[0] = v416.m256i_i64[2];
                                                                                                    if (v430 >= 0xFF) {
                                                                                                    } else {
                                                                                                        v290 = v430 + 1;
                                                                                                    }
                                                                                                    v427 = v290;
                                                                                                    if (v416.m256i_i32[2] != 0) {
                                                                                                        if (v200 == 0) {
                                                                                                            // goto LABEL_419;
                                                                                                        }
                                                                                                        if ((((int)v415) >= v200.length) || (((int)v415) < 0)) {
                                                                                                            // goto LABEL_360;
                                                                                                        }
                                                                                                        SetLongArrayRegion(v200, (int)v415, 1, v416.m256i_i64[0]);
                                                                                                        v414 = v428;
                                                                                                        v415 = v420;
                                                                                                        if (((int)v428) < ((int)v420)) {
                                                                                                            if (((int)v427) == 255) {
                                                                                                            } else {
                                                                                                                v342 = v427 + 1;
                                                                                                            }
                                                                                                            v415 = v428;
                                                                                                            v214 = v428 + 8;
                                                                                                            v416.m256i_i32[0] = v428 + 8;
                                                                                                            v428 = v342;
                                                                                                            // goto LABEL_234;
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (((int)(NativeSupport.raw(66430, v446))) != 0) {
                                                                                                        } else {
                                                                                                            __rdtsc();
                                                                                                            __rdtsc();
                                                                                                            __rdtsc();
                                                                                                            __rdtsc();
                                                                                                            v311 = NativeSupport.newString(stack);
                                                                                                            if (String.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (self.intern == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v446 = v311.intern();
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v313 = NewGlobalRef(v446);
                                                                                                            v301 = sub_46EF4360ED20(a1, 66430, v313);
                                                                                                        }
                                                                                                        v414 = sub_46EF4360F510(a1, v301);
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                    } else {
                                                                                                        if (v414 == 0) {
                                                                                                            // goto LABEL_419;
                                                                                                        }
                                                                                                        if ((((int)v301) >= v414.length) || (((int)v301) < 0)) {
                                                                                                            // goto LABEL_360;
                                                                                                        }
                                                                                                        SetLongArrayRegion(v200, (int)v301, 1, v416.m256i_i64[0]);
                                                                                                        v414 = v428;
                                                                                                        v415 = v420;
                                                                                                        if (((int)v428) >= ((int)v420)) {
                                                                                                            Qo.e = v200;
                                                                                                            v352 = new ConcurrentHashMap();
                                                                                                            if (v352 != 0) {
                                                                                                                if (v352 == 0) {
                                                                                                                    // goto LABEL_419;
                                                                                                                }
                                                                                                                super.<init>();
                                                                                                                Qo.f = v352;
                                                                                                                v414 = 25470;
                                                                                                                v416.m256i_i64[0] = v14;
                                                                                                                v415 = Qo.a ^ 0x182152A6691D1FBD;
                                                                                                                if (((int)(NativeSupport.raw(66432, v443))) == 0) {
                                                                                                                    if (Object.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (lookup == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v358 = Object.lookup();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    // goto LABEL_4;
                                                                                                                    if (Class.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v360 = new Class[3];
                                                                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v360[0] = MethodHandles.Lookup.class;
                                                                                                                    if (String.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v360[1] = String.class;
                                                                                                                    if (MethodType.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v360[2] = MethodType.class;
                                                                                                                    if (MethodType.methodType == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v367 = MethodType.methodType();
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
                                                                                                                    v358.findStatic();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    // goto LABEL_4;
                                                                                                                    if (Class.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v372 = new Class[2];
                                                                                                                    if (Integer.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (Integer.TYPE == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v372[0] = Integer.TYPE;
                                                                                                                    if (Long.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (Long.TYPE == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v372[1] = Long.TYPE;
                                                                                                                    if (MethodType.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v382 = MethodType.methodType();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (Object.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v384 = new Object[3];
                                                                                                                    v384[0] = v358;
                                                                                                                    v384[1] = "k";
                                                                                                                    v384[2] = v382;
                                                                                                                    if (InternalUtil.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v443 = InternalUtil.invokeMethodHandle();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (InternalUtil.spreadOf == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v443 = InternalUtil.spreadOf();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v390 = NewGlobalRef(v443);
                                                                                                                    v443 = sub_46EF4360ED20(a1, 66432, v390);
                                                                                                                }
                                                                                                                v392 = new Object[2];
                                                                                                                v396 = Integer.valueOf();
                                                                                                                v392[0] = v396;
                                                                                                                v400 = Long.valueOf();
                                                                                                                v392[1] = v400;
                                                                                                                v404 = InternalUtil.invokeSpread();
                                                                                                                v414 = Pattern.compile(v404);
                                                                                                                Qo.q = v414;
                                                                                                            }
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (((int)v414) == 255) {
                                                                                                        } else {
                                                                                                            v310 = v414 + 1;
                                                                                                        }
                                                                                                    }
                                                                                                    v427 = v310;
                                                                                                    v420 = v420;
                                                                                                    v415 = v428;
                                                                                                    v430 = v428 + 8;
                                                                                                    v416.m256i_i32[0] = v428 + 8;
                                                                                                    if (String.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (self.substring == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (v202 == 0) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    v414 = v202.substring(v415);
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (((int)(NativeSupport.raw(66431, v445))) != 0) {
                                                                                                    } else {
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        v316 = NativeSupport.newString(stack);
                                                                                                        if (self.intern == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v445 = v316.intern();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v318 = NewGlobalRef(v445);
                                                                                                        v315 = sub_46EF4360ED20(a1, 66431, v318);
                                                                                                    }
                                                                                                    if (self.getBytes == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (v414 == 0) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    v414 = v414.getBytes(v315);
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v415 = v429;
                                                                                                    v416.m256i_i64[0] = v414;
                                                                                                    v416.m256i_i32[2] = 0;
                                                                                                    if (v414 == 0) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    if (v416.m256i_i32[2] >= v414.length) {
                                                                                                        // goto LABEL_360;
                                                                                                    }
                                                                                                    if (v416.m256i_i32[2] < 0) {
                                                                                                        // goto LABEL_360;
                                                                                                    }
                                                                                                    v321 = GetPrimitiveArrayCritical(v414, 0);
                                                                                                    v416.m256i_i32[0] = *(v321 + v416.m256i_i32[2]);
                                                                                                    ReleasePrimitiveArrayCritical(v414, v321, 2);
                                                                                                    v416.m256i_i64[0] = ((long)v416.m256i_u32[0]) << 56;
                                                                                                    v416.m256i_i64[1] = v414;
                                                                                                    v416.m256i_i32[4] = 1;
                                                                                                    if (v416.m256i_i32[4] >= v414.length) {
                                                                                                        // goto LABEL_360;
                                                                                                    }
                                                                                                    if (v416.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_360;
                                                                                                    }
                                                                                                    v323 = GetPrimitiveArrayCritical(v414, 0);
                                                                                                    v416.m256i_i32[2] = *(v323 + v416.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v414, v323, 2);
                                                                                                    v416.m256i_i64[2] = 2;
                                                                                                    v416.m256i_i64[0] = ((long)v416.m256i_u8[8]) << 48;
                                                                                                    v416.m256i_i64[1] = v414;
                                                                                                    if (v416.m256i_i32[4] >= v414.length) {
                                                                                                        // goto LABEL_360;
                                                                                                    }
                                                                                                    if (v416.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_360;
                                                                                                    }
                                                                                                    v325 = GetPrimitiveArrayCritical(v414, 0);
                                                                                                    v416.m256i_i32[2] = *(v325 + v416.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v414, v325, 2);
                                                                                                    v416.m256i_i64[2] = 3;
                                                                                                    v416.m256i_i64[0] = ((long)v416.m256i_u8[8]) << 40;
                                                                                                    v416.m256i_i64[1] = v414;
                                                                                                    if (v416.m256i_i32[4] >= v414.length) {
                                                                                                        // goto LABEL_360;
                                                                                                    }
                                                                                                    if (v416.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_360;
                                                                                                    }
                                                                                                    v327 = GetPrimitiveArrayCritical(v414, 0);
                                                                                                    v416.m256i_i32[2] = *(v327 + v416.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v414, v327, 2);
                                                                                                    v416.m256i_i64[2] = 4;
                                                                                                    v416.m256i_i64[0] = ((long)v416.m256i_u8[8]) << 32;
                                                                                                    v416.m256i_i64[1] = v414;
                                                                                                    if (v416.m256i_i32[4] >= v414.length) {
                                                                                                        // goto LABEL_360;
                                                                                                    }
                                                                                                    if (v416.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_360;
                                                                                                    }
                                                                                                    v329 = GetPrimitiveArrayCritical(v414, 0);
                                                                                                    v416.m256i_i32[2] = *(v329 + v416.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v414, v329, 2);
                                                                                                    v416.m256i_i64[2] = 5;
                                                                                                    v416.m256i_i64[0] = (int)(v416.m256i_i32[2] << 24);
                                                                                                    v416.m256i_i64[1] = v414;
                                                                                                    if (v416.m256i_i32[4] >= v414.length) {
                                                                                                        // goto LABEL_360;
                                                                                                    }
                                                                                                    if (v416.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_360;
                                                                                                    }
                                                                                                    v331 = GetPrimitiveArrayCritical(v414, 0);
                                                                                                    v416.m256i_i32[2] = *(v331 + v416.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v414, v331, 2);
                                                                                                    v416.m256i_i64[2] = 6;
                                                                                                    v416.m256i_i64[0] = v416.m256i_u8[8] << 16;
                                                                                                    v416.m256i_i64[1] = v414;
                                                                                                    if (v416.m256i_i32[4] >= v414.length) {
                                                                                                        // goto LABEL_360;
                                                                                                    }
                                                                                                    if (v416.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_360;
                                                                                                    }
                                                                                                    v333 = GetPrimitiveArrayCritical(v414, 0);
                                                                                                    v416.m256i_i32[2] = *(v333 + v416.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v414, v333, 2);
                                                                                                    v416.m256i_i64[2] = 7;
                                                                                                    v416.m256i_i64[0] = (int)(v416.m256i_i16[4] << 8);
                                                                                                    v416.m256i_i64[1] = v414;
                                                                                                    if ((v416.m256i_i32[4] >= v414.length) || (v416.m256i_i32[4] < 0)) {
                                                                                                        // goto LABEL_360;
                                                                                                    }
                                                                                                    v335 = GetPrimitiveArrayCritical(v414, 0);
                                                                                                    v416.m256i_i32[2] = *(v335 + v416.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v414, v335, 2);
                                                                                                    *v416.m256i_i8 = v416.m256i_u8[8] | ((int)v416.m256i_u64[0]);
                                                                                                    *(v416.m256i_u64[1]) = *v416.m256i_i8;
                                                                                                    v416.m256i_i64[0] = v416.m256i_i64[2];
                                                                                                    v416.m256i_i32[2] = 8;
                                                                                                    v416.m256i_i64[1] = new byte[8];
                                                                                                    ++v429;
                                                                                                    if (v416.m256i_i64[1] == 0) {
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
                                                                // goto LABEL_360;
                                                            }
                                                        }
                                                        // goto LABEL_419;
                                                    }
                                                }
                                            }
                                            v415 = v89 + v430;
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.charAt == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (v74 == 0) {
                                                // goto LABEL_419;
                                            }
                                            v414 = v74.charAt(v415);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)v200) == 255) {
                                            } else {
                                                v125 = v200 + 1;
                                            }
                                        }
                                        v420 = v125;
                                        v129 = v200 + 1;
                                        v415 = v129;
                                        v130 = (int)(((int)(v415 >>> 32)) >>> 32);
                                        v416.m256i_i32[2] = v414;
                                        v130 = v414 + v129;
                                        v416.m256i_i64[0] = v130;
                                        if (v74 == 0) {
                                            // goto LABEL_419;
                                        }
                                        v414 = v74.substring(v415);
                                        v94 = v429 + 1;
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
            // label LABEL_419:
            // label LABEL_420:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
