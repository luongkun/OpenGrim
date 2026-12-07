package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/JU
public class JU {

    private static int P; // I
    private j4 X; // La/j4;
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] e; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static Object[] h; // [Ljava/lang/Object;
    private static String[] i; // [Ljava/lang/String;

    public JU() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3b824f60  ((II)V)
    // lift confidence: medium
    public void A(int arg0, int arg1) {
            long v8;
            long v14;
            long v16;

        v16 = arg1;
        if (self == 0) {
            // goto LABEL_12;
        }
        v14 = self.V(arg0);
        if (v14 != 0) {
            if ((0 < v14.length) && (0 >= 0)) {
                v8 = GetPrimitiveArrayCritical(v14, 0);
                v16 = *(v8 + (4 * 0));
                ReleasePrimitiveArrayCritical(v14, v8, 2);
                v16 = v16 + 1;
                if ((0 < v14.length) && (0 >= 0)) {
                    NativeSupport.setIntArrayRegion(v14, 0, 1, v16);
                    return;
                }
            }
        } else {
            // label LABEL_12:
        }
    }

    // native EA: 0x46ef3b826a80  ((II)V)
    // lift confidence: medium
    public void F(int arg0, int arg1) {
            long v8;
            long v14;
            long v16;

        v16 = arg1;
        if (self == 0) {
            // goto LABEL_12;
        }
        v14 = self.V(arg0);
        if (v14 != 0) {
            if ((1 < v14.length) && (1 >= 0)) {
                v8 = GetPrimitiveArrayCritical(v14, 0);
                v16 = *(v8 + (4 * 1));
                ReleasePrimitiveArrayCritical(v14, v8, 2);
                v16 = v16 + 1;
                if ((1 < v14.length) && (1 >= 0)) {
                    NativeSupport.setIntArrayRegion(v14, 1, 1, v16);
                    return;
                }
            }
        } else {
            // label LABEL_12:
        }
    }

    // native EA: 0x46ef3b825150  ((La/Cv;)V)
    // lift confidence: medium
    public void k(Cv arg0) {
            long v12;
            long v16;
            long v19;
            long v24;
            long v25;
            long v31;
            long v36;
            long v53;
            long v56;
            long v63;
            long v68;
            long v78;
            long v81;
            long v88;
            long v94;
            long v97;
            long v101;
            long v107;
            long v109;
            long v111;
            long v114;
            long v119;
            long v129;
            long v132;
            long v141;
            long v143;
            long v147;
            long v158;
            long v159;
            long v161;
            long v162;
            long v163;

        if (((int)(NativeSupport.raw(79827, v159))) == 0) {
            v31 = Object.lookup();
            v36 = new Class[2];
            v36[0] = Long.TYPE;
            v36[1] = Object.class;
            v162 = MethodType.methodType();
            v53 = new Class[3];
            v56 = env;
            NativeSupport.raw(a1, v53, 0, Cv.class);
            v53[1] = Long.TYPE;
            v53[2] = int[].class;
            v63 = MethodType.methodType();
            v161 = MethodHandleNatives.linkMethodHandleConstant();
            v68 = new Class[2];
            v68[0] = Long.TYPE;
            v68[1] = int[].class;
            v163 = MethodType.methodType();
            v78 = new Class[6];
            v81 = env;
            NativeSupport.raw(a1, v78, 0, MethodHandles.Lookup.class);
            v78[1] = String.class;
            v78[2] = MethodType.class;
            v78[3] = MethodType.class;
            v78[4] = MethodHandle.class;
            v78[5] = MethodType.class;
            v88 = MethodType.methodType();
            v158 = v31.findStatic();
            return;
            v94 = new Class[1];
            v94[0] = Cv.class;
            v97 = MethodType.methodType();
            v101 = new Object[6];
            v101[0] = v31;
            v101[1] = "T";
            v101[2] = v97;
            v101[3] = v162;
            v101[4] = v161;
            v101[5] = v163;
            v159 = InternalUtil.invokeMethodHandle();
            v159 = InternalUtil.spreadOf();
            v107 = NewGlobalRef(v159);
            v159 = sub_46EF4360ED20(a1, 79827, v107);
        }
        v12 = new Object[1];
        v12[0] = arg0;
        v16 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(79838, v159))) == 0) {
            v109 = Object.lookup();
            return;
            v111 = new Class[3];
            v114 = env;
            NativeSupport.raw(a1, v111, 0, MethodHandles.Lookup.class);
            v111[1] = String.class;
            v111[2] = MethodType.class;
            v119 = MethodType.methodType();
            v161 = v109.findStatic();
            v129 = new Class[4];
            v129[0] = Object.class;
            v132 = env;
            NativeSupport.raw(a1, v129, 1, Object.class);
            v129[2] = Long.TYPE;
            v129[3] = Long.TYPE;
            v141 = MethodType.methodType();
            v143 = new Object[3];
            v143[0] = v109;
            v143[1] = "\u00dc";
            v143[2] = v141;
            v159 = InternalUtil.invokeMethodHandle();
            v159 = InternalUtil.spreadOf();
            v147 = NewGlobalRef(v159);
            v159 = sub_46EF4360ED20(a1, 79838, v147);
        }
        v19 = new Object[4];
        v19[0] = self.X;
        v19[1] = v16;
        v24 = Long.valueOf();
        v19[2] = v24;
        v25 = Long.valueOf();
        v19[3] = v25;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3b826c70  (()V)
    // lift confidence: medium
    public void N() {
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

        if (((int)(NativeSupport.raw(79828, v64))) == 0) {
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
            v54[1] = "\u00dc";
            v54[2] = v52;
            v64 = InternalUtil.invokeMethodHandle();
            v64 = InternalUtil.spreadOf();
            v60 = NewGlobalRef(v64);
            v64 = sub_46EF4360ED20(a1, 79828, v60);
        }
        v11 = new Object[3];
        v11[0] = self.X;
        v16 = Long.valueOf();
        v11[1] = v16;
        v17 = Long.valueOf();
        v11[2] = v17;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3b827680  ((II)[I)
    // lift confidence: medium
    private int[] V(int arg0, int arg1) {
            long v8;
            long v13;
            long v14;
            long v18;
            byte v19;
            long v21;
            long v26;
            long v27;
            long v32;
            long v33;
            long v37;
            long v43;
            long v48;
            long v50;
            long v51;
            long v55;
            long v57;
            long v63;
            long v68;
            long v70;
            long v71;
            long v76;
            long v79;
            long v85;
            long v87;
            long v90;
            long v96;
            long v99;
            long v101;
            long v107;
            long v110;
            long v113;
            long v118;
            long v124;
            long v130;
            long v132;
            long v141;
            long v143;
            long v147;
            long v150;
            long v152;
            long v155;
            long v160;
            long v168;
            long v169;
            long v179;
            long v180;
            long v186;
            long v190;
            long v192;
            long v198;
            long v206;
            long v207;
            long v217;
            long v218;
            long v224;
            long v234;
            long v235;
            long v236;
            long v238;

        if (((int)(NativeSupport.raw(79829, v234))) == 0) {
            v76 = Object.lookup();
            v79 = new Class[3];
            v79[0] = MethodHandles.Lookup.class;
            v79[1] = String.class;
            v85 = env;
            NativeSupport.raw(a1, v79, 2, MethodType.class);
            v87 = MethodType.methodType();
            v236 = v76.findStatic();
            return null;
            v90 = new Class[2];
            v96 = GetStaticObjectField(Long.class);
            v90[0] = v96;
            v90[1] = Long.TYPE;
            v99 = MethodType.methodType();
            v101 = new Object[3];
            v101[0] = v76;
            v101[1] = "\u00c5";
            v101[2] = v99;
            v234 = InternalUtil.invokeMethodHandle();
            v234 = InternalUtil.spreadOf();
            v107 = NewGlobalRef(v234);
            v234 = sub_46EF4360ED20(a1, 79829, v107);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v19 = NativeSupport.raw(79830, v234);
        if (v19 == 0) {
            v236 = Object.lookup();
            return null;
            v110 = new Class[3];
            v113 = env;
            NativeSupport.raw(a1, v110, 0, MethodHandles.Lookup.class);
            v110[1] = String.class;
            v110[2] = MethodType.class;
            v118 = MethodType.methodType();
            return null;
            v238 = v236.findStatic();
            v124 = new Class[4];
            v130 = GetStaticObjectField(Integer.class);
            v124[0] = v130;
            v132 = env;
            NativeSupport.raw(a1, v124, 1, Integer.TYPE);
            v124[2] = Long.TYPE;
            v124[3] = Long.TYPE;
            v141 = MethodType.methodType();
            v143 = new Object[3];
            v143[0] = v236;
            v143[1] = "\u00c5";
            v143[2] = v141;
            v234 = InternalUtil.invokeMethodHandle();
            v234 = InternalUtil.spreadOf();
            v147 = NewGlobalRef(v234);
            v234 = sub_46EF4360ED20(a1, 79830, v147);
        }
        v21 = new Object[4];
        v26 = Integer.valueOf();
        v21[0] = v26;
        v27 = Integer.valueOf();
        v21[1] = v27;
        v32 = Long.valueOf();
        v21[2] = v32;
        v33 = Long.valueOf();
        v21[3] = v33;
        v37 = InternalUtil.invokeSpread();
        v37.longValue();
        if (((int)(NativeSupport.raw(79831, v234))) == 0) {
            v150 = Object.lookup();
            return null;
            v152 = new Class[3];
            v155 = env;
            NativeSupport.raw(a1, v152, 0, MethodHandles.Lookup.class);
            v152[1] = String.class;
            v152[2] = MethodType.class;
            v160 = MethodType.methodType();
            v235 = v150.findStatic();
            v168 = new Class[4];
            v169 = env;
            NativeSupport.raw(a1, v168, 0, Object.class);
            v168[1] = Long.TYPE;
            v168[2] = Long.TYPE;
            v168[3] = Long.TYPE;
            v179 = MethodType.methodType();
            v180 = new Object[3];
            v180[0] = v150;
            v180[1] = "\u00dc";
            v180[2] = v179;
            v234 = InternalUtil.invokeMethodHandle();
            v234 = InternalUtil.spreadOf();
            v186 = NewGlobalRef(v234);
            v234 = sub_46EF4360ED20(a1, 79831, v186);
        }
        v43 = new Object[4];
        v43[0] = self.X;
        v48 = Long.valueOf();
        v43[1] = v48;
        v50 = Long.valueOf();
        v43[2] = v50;
        v51 = Long.valueOf();
        v43[3] = v51;
        v55 = InternalUtil.invokeSpread();
        if ((v55 instanceof int[]) != 0) {
            if ((v55 | v18) == 0) {
                v57 = new int[2];
                if (v57 != 0) {
                    if (((int)(NativeSupport.raw(79833, v234))) == 0) {
                        v190 = Object.lookup();
                        v192 = new Class[3];
                        v192[0] = MethodHandles.Lookup.class;
                        v192[1] = String.class;
                        v192[2] = MethodType.class;
                        v198 = MethodType.methodType();
                        v236 = v190.findStatic();
                        v206 = new Class[5];
                        v207 = env;
                        NativeSupport.raw(a1, v206, 0, Object.class);
                        v206[1] = Long.TYPE;
                        v206[2] = Object.class;
                        v206[3] = Long.TYPE;
                        v206[4] = Long.TYPE;
                        v217 = MethodType.methodType();
                        v218 = new Object[3];
                        v218[0] = v190;
                        v218[1] = "\u00dc";
                        v218[2] = v217;
                        v234 = InternalUtil.invokeMethodHandle();
                        v234 = InternalUtil.spreadOf();
                        v224 = NewGlobalRef(v234);
                        v234 = sub_46EF4360ED20(a1, 79833, v224);
                    }
                    v63 = new Object[5];
                    v63[0] = self.X;
                    v68 = Long.valueOf();
                    v63[1] = v68;
                    v63[2] = v57;
                    v70 = Long.valueOf();
                    v63[3] = v70;
                    v71 = Long.valueOf();
                    v63[4] = v71;
                    InternalUtil.invokeSpread();
                }
            }
        }
    }

    // native EA: 0x46ef3b829f60  ((La/Cv;J[I)V)
    // lift confidence: low
    private static void lambda$addTo$0(Cv arg0, long arg1, int[] arg2) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v25;
            long v30;
            long v32;
            long v33;
            long v37;
            long v41;
            long v46;
            long v48;
            long v49;
            long v53;
            long v57;
            long v59;
            long v62;
            long v63;
            long v65;
            long v66;
            long v72;
            long v73;
            long v77;
            long v79;
            long v81;
            long v88;
            long v90;
            long v94;
            long v98;
            long v99;
            long v103;
            long v105;
            long v107;
            long v113;
            long v115;
            long v119;
            long v123;
            long v127;
            long v133;
            long v135;
            long v142;
            long v147;
            long v153;
            long v156;
            long v158;
            long v164;
            long v166;
            long v168;
            long v174;
            long v182;
            long v188;
            long v192;
            long v194;
            long v198;
            long v200;
            long v202;
            long v208;
            long v216;
            long v222;
            long v226;
            long v228;
            long v232;
            long v237;
            long v238;
            long v242;
            long v246;
            long v250;
            long v253;
            long v254;
            long v256;
            long v258;
            long v259;
            long v265;
            long v267;
            long v271;
            long v275;
            long v277;
            long v280;
            long v282;
            long v288;
            long v290;
            long v291;
            long v297;
            long v298;
            long v302;
            long v304;
            long v306;
            long v309;
            long v313;
            long v318;
            long v322;
            long v326;
            long v328;
            long v330;
            long v336;
            long v338;
            long v342;
            long v346;
            long v350;
            long v356;
            long v358;
            long v359;
            long v360;
            long v362;
            long v364;
            long v366;
            long v369;
            long v373;
            long v374;
            long v380;
            long v381;
            long v385;
            long v387;
            long v388;
            long v391;
            long v392;
            long v394;
            long v395;
            long v402;
            long v404;
            long v410;
            long v413;
            long v418;
            long v420;
            long v422;
            long v428;
            long v430;
            long v437;
            long v444;
            long v445;
            long v450;
            long v452;
            long v455;
            long v457;
            long v463;
            long v464;
            long v466;
            long v473;
            long v478;
            long v483;
            long v486;
            long v488;
            long v494;
            long v496;
            long v498;
            long v503;
            long v504;
            long v507;
            long v509;
            long v516;
            long v521;
            long v530;
            long v532;
            long v538;
            long v541;
            long v544;
            long v547;
            long v552;
            long v553;
            long v556;
            long v557;
            long v561;
            long v563;
            long v570;
            long v575;
            long v584;
            long v586;
            long v592;
            long v595;
            long v598;
            long v602;
            long v604;
            long v605;
            long v607;
            long v614;
            long v615;
            long v616;
            long v617;
            long v621;
            long v622;
            double v623;
            long v626;
            long v627;
            long v628;
            long v629;

        v11 = JU.a ^ 0x1B000C32A82;
        if (((int)(NativeSupport.raw(79834, v614))) == 0) {
            v133 = Object.lookup();
            return;
            v135 = new Class[3];
            v135[0] = MethodHandles.Lookup.class;
            v135[1] = String.class;
            v135[2] = MethodType.class;
            v142 = MethodType.methodType();
            v629 = v133.findStatic();
            return;
            v147 = new Class[2];
            v153 = GetStaticObjectField(Long.class);
            v147[0] = v153;
            v147[1] = Long.TYPE;
            v156 = MethodType.methodType();
            v158 = new Object[3];
            v158[0] = v133;
            v158[1] = "\u00c5";
            v158[2] = v156;
            v614 = InternalUtil.invokeMethodHandle();
            v614 = InternalUtil.spreadOf();
            v164 = NewGlobalRef(v614);
            v614 = sub_46EF4360ED20(a1, 79834, v164);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(79835, v614))) == 0) {
            v166 = Object.lookup();
            return;
            v168 = new Class[3];
            v168[0] = MethodHandles.Lookup.class;
            v168[1] = String.class;
            v168[2] = MethodType.class;
            v174 = MethodType.methodType();
            return;
            v166.findStatic();
            v182 = new Class[3];
            v188 = GetStaticObjectField(Long.class);
            v182[0] = v188;
            v182[1] = Long.TYPE;
            v182[2] = Long.TYPE;
            v192 = MethodType.methodType();
            v194 = new Object[3];
            v194[0] = v166;
            v194[1] = "\u00c5";
            v194[2] = v192;
            v614 = InternalUtil.invokeMethodHandle();
            v614 = InternalUtil.spreadOf();
            v198 = NewGlobalRef(v614);
            v614 = sub_46EF4360ED20(a1, 79835, v198);
        }
        v25 = new Object[3];
        v30 = Long.valueOf();
        v25[0] = v30;
        v32 = Long.valueOf();
        v25[1] = v32;
        v33 = Long.valueOf();
        v25[2] = v33;
        v37 = InternalUtil.invokeSpread();
        v616 = v37.intValue();
        v629 = v616;
        if (((int)(NativeSupport.raw(79836, v614))) == 0) {
            v200 = Object.lookup();
            return;
            v202 = new Class[3];
            v202[0] = MethodHandles.Lookup.class;
            v202[1] = String.class;
            v202[2] = MethodType.class;
            v208 = MethodType.methodType();
            return;
            v200.findStatic();
            v216 = new Class[3];
            v222 = GetStaticObjectField(Long.class);
            v216[0] = v222;
            v216[1] = Long.TYPE;
            v216[2] = Long.TYPE;
            v226 = MethodType.methodType();
            v228 = new Object[3];
            v228[0] = v200;
            v228[1] = "\u00c5";
            v228[2] = v226;
            v614 = InternalUtil.invokeMethodHandle();
            v614 = InternalUtil.spreadOf();
            v232 = NewGlobalRef(v614);
            v614 = sub_46EF4360ED20(a1, 79836, v232);
        }
        v41 = new Object[3];
        v46 = Long.valueOf();
        v41[0] = v46;
        v48 = Long.valueOf();
        v41[1] = v48;
        v49 = Long.valueOf();
        v41[2] = v49;
        v53 = InternalUtil.invokeSpread();
        v615 = v53.intValue();
        v616 = 0;
        if (arg2 == 0) {
            // label LABEL_511:
            // label LABEL_512:
            return;
        }
        if ((((((int)v616) >= arg2.length) || ((v616 & 0x80000000) != 0)) || (v57 = GetPrimitiveArrayCritical(arg2, 0), v615 = *(v57 + (4 * ((int)v616))), ReleasePrimitiveArrayCritical(arg2, v57, 2), v628 = v615, , v616 = 1, , ((int)v616) >= arg2.length)) || ((v616 & 0x80000000) != 0)) {
            // goto LABEL_512;
        }
        v59 = GetPrimitiveArrayCritical(arg2, 0);
        v615 = *(v59 + (4 * ((int)v616)));
        ReleasePrimitiveArrayCritical(arg2, v59, 2);
        v627 = v615;
        v615 = v628;
        if (v23 != 0) {
            // goto LABEL_48;
        }
        v616 = 17006;
        v617 = JU.a ^ 0x23648D70EBE3115A;
        if (((int)(NativeSupport.raw(79837, v614))) != 0) {
            // goto LABEL_199;
        }
        if (Object.class == 0) {
            // goto LABEL_314;
        }
        if (lookup == 0) {
            // goto LABEL_314;
        }
        v358 = Object.lookup();
        // goto LABEL_314;
        v394 = env;
        if (Class.class == 0) {
            // goto LABEL_385;
        }
        v395 = NativeSupport.raw(a1, 3, Class.class, 0);
        v394 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_385;
        }
        NativeSupport.raw(a1, v395, 0, MethodHandles.Lookup.class);
        v394 = env;
        if (String.class == 0) {
            // goto LABEL_385;
        }
        NativeSupport.raw(a1, v395, 1, String.class);
        v394 = env;
        if (MethodType.class == 0) {
            // goto LABEL_385;
        }
        NativeSupport.raw(a1, v395, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_314;
        }
        v402 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_314;
        }
        // goto LABEL_314;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_314;
        }
        v404 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, aBxes);
            v626 = v358.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_314;
            }
            if (Integer.class == 0) {
                // goto LABEL_314;
            }
            v410 = env;
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v394 = env;
            if (Class.class == 0) {
                // label LABEL_385:
                v359 = NativeSupport.raw(a1);
                // goto LABEL_315;
            }
            v413 = NativeSupport.raw(a1, 2, Class.class, 0);
            v413[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_314;
            }
            v410 = env;
            v418 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v413[1] = v418;
            if (MethodType.class == 0) {
                // goto LABEL_314;
            }
            v420 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_314;
            }
            v394 = env;
            v422 = NativeSupport.raw(a1, 3, Object.class, 0, v413, v402);
            v422[0] = v358;
            v422[1] = "n";
            v422[2] = v420;
            if (InternalUtil.class == 0) {
                // goto LABEL_314;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_314;
            }
            v614 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_314;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_314;
            }
            v614 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_314;
            }
            v428 = NewGlobalRef(v614);
            v614 = sub_46EF4360ED20(a1, 79837, v428);
            // label LABEL_199:
            v237 = env;
            if (Object.class == 0) {
                v360 = NativeSupport.raw(a1);
                v366 = env;
                if ((NativeSupport.raw(a1, v360, Pl.class)) == 0) {
                    if ((v360 instanceof Pl) == 0) {
                        // goto LABEL_515;
                    }
                    // label LABEL_498:
                    // goto LABEL_499;
                }
                // goto LABEL_331;
                // goto LABEL_352;
            }
            v238 = NativeSupport.raw(a1, 2, Object.class, 0);
            v242 = Integer.valueOf();
            v238[0] = v242;
            if (NativeSupport.hasException()) {
                // goto LABEL_314;
            }
            v246 = Long.valueOf();
            v238[1] = v246;
            if (NativeSupport.hasException()) {
                // goto LABEL_314;
            }
            v250 = InternalUtil.invokeSpread();
            v616 = v250.intValue();
            if (((int)v360) <= ((int)v616)) {
                // goto LABEL_48;
            }
            v616 = v629;
            v617 = v615;
            v253 = env;
            v254 = NativeSupport.raw(a1, C0x.class);
            if (v254 == 0) {
                // goto LABEL_348;
            }
            if (((int)(NativeSupport.raw(79840, v614))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_310;
                }
                if (lookup == 0) {
                    // goto LABEL_310;
                }
                v256 = Object.lookup();
                // goto LABEL_310;
                v258 = env;
                if (Class.class == 0) {
                    // goto LABEL_475;
                }
                v259 = NativeSupport.raw(a1, 3, Class.class, 0);
                v258 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_475;
                }
                NativeSupport.raw(a1, v259, 0, MethodHandles.Lookup.class);
                v258 = env;
                if (String.class == 0) {
                    // goto LABEL_475;
                }
                NativeSupport.raw(a1, v259, 1, String.class);
                v258 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_475;
                }
                NativeSupport.raw(a1, v259, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_310;
                }
                v265 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_310;
                }
                // goto LABEL_310;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_310;
                }
                v267 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_478;
                }
                v602 = NativeSupport.raw(a1, "c");
                v626 = v256.findStatic();
                // goto LABEL_310;
                v258 = env;
                if (Class.class == 0) {
                    // goto LABEL_475;
                }
                v271 = NativeSupport.raw(a1, 2, Class.class, 0, v602, v265, MethodHandles.Lookup.class, v614);
                if (Long.class == 0) {
                    // goto LABEL_310;
                }
                v275 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_476;
                }
                v277 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v271[0] = v277;
                v271[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_310;
                }
                v280 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_310;
                }
                v258 = env;
                if (Object.class == 0) {
                    // goto LABEL_475;
                }
                v282 = NativeSupport.raw(a1, 3, Object.class, 0, v271);
                v282[0] = v256;
                v282[1] = "\u00a3";
                v282[2] = v280;
                if (InternalUtil.class == 0) {
                    // goto LABEL_310;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_310;
                }
                v614 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_310;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_310;
                }
                v614 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_310;
                }
                v288 = NewGlobalRef(v614);
                v614 = sub_46EF4360ED20(a1, 79840, v288);
            }
            v290 = env;
            if (Object.class == 0) {
                // goto LABEL_484;
            }
            v291 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_348;
            }
            if (Long.class == 0) {
                // goto LABEL_348;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_348;
            }
            v297 = Long.valueOf();
            v291[0] = v297;
            if (NativeSupport.hasException()) {
                // goto LABEL_310;
            }
            v298 = Long.valueOf();
            v291[1] = v298;
            if (NativeSupport.hasException()) {
                // goto LABEL_310;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_348;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_348;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_348;
            }
            v302 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_310;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_310;
            }
            v621 = 9286;
            v622 = JU.a ^ 0x5DA234077CD1A699;
            if (((int)(NativeSupport.raw(79841, v614))) != 0) {
                // label LABEL_287:
                v290 = env;
                v338 = NativeSupport.raw(a1, 2, Object.class, 0, v291);
                if (Integer.class == 0) {
                    // goto LABEL_348;
                }
                if (Integer.class == 0) {
                    // goto LABEL_348;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_348;
                }
                v342 = Integer.valueOf();
                v338[0] = v342;
                if (Long.class == 0) {
                    // goto LABEL_348;
                }
                if (Long.class == 0) {
                    // goto LABEL_348;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_348;
                }
                v346 = Long.valueOf();
                v338[1] = v346;
                if (InternalUtil.class == 0) {
                    // goto LABEL_348;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_348;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_348;
                }
                v350 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_310;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_310;
                }
                v622 = v628;
                v623 = ((double)(((int)v628) / 5)) * 1.6;
                if (C0x.class == 0) {
                    // goto LABEL_348;
                }
                if (C0x.class == 0) {
                    // goto LABEL_348;
                }
                if (self. >= init>) {
                    // goto LABEL_348;
                }
                if (v254 == 0) {
                    // label LABEL_485:
                    v541 = env;
                    if (NullPointerException.class == 0) {
                        v388 = NativeSupport.raw(a1);
                        // goto LABEL_349;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_348;
                }
                super.<init>(v302);
                arg0.q(v616);
                if (NativeSupport.hasException()) {
                    // goto LABEL_310;
                }
                // label LABEL_48:
                if (v627 < 2) {
                    return;
                }
                v616 = v629;
                v617 = v615;
                v62 = env;
                if (C0x.class != 0) {
                    v63 = NativeSupport.raw(a1, C0x.class);
                    if (v63 != 0) {
                        if (((int)(NativeSupport.raw(79846, v614))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_357;
                            }
                            if (lookup == 0) {
                                // goto LABEL_357;
                            }
                            v391 = Object.lookup();
                            // goto LABEL_357;
                            v65 = env;
                            if (Class.class == 0) {
                                // goto LABEL_436;
                            }
                            v466 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v65 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_436;
                            }
                            NativeSupport.raw(a1, v466, 0, MethodHandles.Lookup.class);
                            v65 = env;
                            if (String.class == 0) {
                                // goto LABEL_436;
                            }
                            NativeSupport.raw(a1, v466, 1, String.class);
                            v65 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_436;
                            }
                            NativeSupport.raw(a1, v466, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_357;
                            }
                            v473 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_357;
                            }
                            // goto LABEL_357;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_357;
                            }
                            v90 = env;
                            if (self.findStatic == 0) {
                                // goto LABEL_489;
                            }
                            v607 = NativeSupport.raw(a1, "c");
                            v391.findStatic();
                            // goto LABEL_357;
                            v65 = env;
                            if (Class.class == 0) {
                                // goto LABEL_436;
                            }
                            v478 = NativeSupport.raw(a1, 2, Class.class, 0, v607, v473, MethodHandles.Lookup.class);
                            if (Long.class == 0) {
                                // goto LABEL_357;
                            }
                            v98 = env;
                            if (Long.TYPE == 0) {
                                // goto LABEL_551;
                            }
                            v483 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v478[0] = v483;
                            v478[1] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_357;
                            }
                            v486 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_357;
                            }
                            v65 = env;
                            if (Object.class == 0) {
                                // goto LABEL_436;
                            }
                            v488 = NativeSupport.raw(a1, 3, Object.class, 0, v478);
                            v488[0] = v391;
                            v488[1] = "\u00a3";
                            v488[2] = v486;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_357;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_357;
                            }
                            v614 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_357;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_357;
                            }
                            v614 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_357;
                            }
                            v494 = NewGlobalRef(v614);
                            v614 = sub_46EF4360ED20(a1, 79846, v494);
                        }
                        v65 = env;
                        if (Object.class == 0) {
                            // goto LABEL_436;
                        }
                        v66 = NativeSupport.raw(a1, 2, Object.class, 0);
                        if (Long.class == 0) {
                            // goto LABEL_357;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_357;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_357;
                        }
                        v72 = Long.valueOf();
                        v66[0] = v72;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_357;
                        }
                        v73 = Long.valueOf();
                        v66[1] = v73;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_357;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_357;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_357;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_357;
                        }
                        v77 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_357;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_357;
                        }
                        v621 = 21069;
                        v622 = JU.a ^ 0x53442BBB305ED093;
                        if (((int)(NativeSupport.raw(79847, v614))) != 0) {
                            // label LABEL_93:
                            v65 = env;
                            v115 = NativeSupport.raw(a1, 2, Object.class, 0, v66);
                            if (Integer.class == 0) {
                                // goto LABEL_357;
                            }
                            if (Integer.class == 0) {
                                // goto LABEL_357;
                            }
                            if (Integer.valueOf == 0) {
                                // goto LABEL_357;
                            }
                            v119 = Integer.valueOf();
                            v115[0] = v119;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_357;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_357;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_357;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_357;
                            }
                            v123 = Long.valueOf();
                            v115[1] = v123;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_357;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_357;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_357;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_357;
                            }
                            v127 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_357;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_357;
                            }
                            v622 = v627;
                            v623 = ((double)((int)v627)) * 3.2;
                            if (C0x.class == 0) {
                                // goto LABEL_357;
                            }
                            if (C0x.class == 0) {
                                // goto LABEL_357;
                            }
                            if (self. >= init>) {
                                // goto LABEL_357;
                            }
                            if (v63 != 0) {
                                super.<init>(v77);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_357;
                                }
                                if (Cv.class == 0) {
                                    // goto LABEL_357;
                                }
                                if (self.q == 0) {
                                    // goto LABEL_357;
                                }
                                arg0.q(v616);
                                return;
                                // goto LABEL_357;
                            }
                            v98 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_357;
                            // goto LABEL_551;
                            // label LABEL_436:
                            v392 = NativeSupport.raw(a1);
                            // goto LABEL_437;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_357;
                        }
                        if (lookup == 0) {
                            // goto LABEL_357;
                        }
                        v79 = Object.lookup();
                        // goto LABEL_357;
                        v65 = env;
                        if (Class.class == 0) {
                            // goto LABEL_436;
                        }
                        v81 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v65 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_436;
                        }
                        NativeSupport.raw(a1, v81, 0, MethodHandles.Lookup.class);
                        v65 = env;
                        if (String.class == 0) {
                            // goto LABEL_436;
                        }
                        NativeSupport.raw(a1, v81, 1, String.class);
                        v65 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_436;
                        }
                        NativeSupport.raw(a1, v81, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_357;
                        }
                        v88 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_357;
                        }
                        // goto LABEL_357;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_357;
                        }
                        v90 = env;
                        v598 = NativeSupport.raw(a1, "a");
                        v79.findStatic();
                        // goto LABEL_357;
                        v65 = env;
                        if (Class.class == 0) {
                            // goto LABEL_436;
                        }
                        v94 = NativeSupport.raw(a1, 2, Class.class, 0, v598, v88, MethodHandles.Lookup.class);
                        v98 = env;
                        if (Integer.TYPE == 0) {
                            // goto LABEL_551;
                        }
                        v99 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                        v94[0] = v99;
                        v98 = env;
                        v103 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v94[1] = v103;
                        if (MethodType.class == 0) {
                            // goto LABEL_357;
                        }
                        v105 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_357;
                        }
                        v65 = env;
                        if (Object.class == 0) {
                            // goto LABEL_436;
                        }
                        v107 = NativeSupport.raw(a1, 3, Object.class, 0, v94);
                        v107[0] = v79;
                        v107[1] = aBxes;
                        v107[2] = v105;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_357;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_357;
                        }
                        v614 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_357;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_357;
                        }
                        v614 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_357;
                        }
                        v113 = NewGlobalRef(v614);
                        v614 = sub_46EF4360ED20(a1, 79847, v113);
                        // goto LABEL_93;
                        // label LABEL_551:
                        v392 = NativeSupport.raw(a1);
                        // label LABEL_437:
                        v496 = env;
                        if ((NativeSupport.raw(a1, v392, Pl.class)) != 0) {
                            // goto LABEL_439;
                        }
                        // label LABEL_483:
                        Throw(v392);
                        return;
                        // label LABEL_482:
                        NativeSupport.raw(a1);
                        // goto LABEL_483;
                        // label LABEL_357:
                        v392 = NativeSupport.exceptionOccurred();
                        // goto LABEL_437;
                        // label LABEL_489:
                        v392 = NativeSupport.raw(a1);
                        // goto LABEL_437;
                    }
                    v364 = NativeSupport.exceptionOccurred();
                } else {
                    v364 = NativeSupport.raw(a1);
                }
                v369 = env;
                if ((NativeSupport.raw(a1, v364, Pl.class)) != 0) {
                    // label LABEL_439:
                    if (((int)(NativeSupport.raw(79849, v614))) == 0) {
                        v507 = Object.lookup();
                        return;
                        v509 = new Class[3];
                        v509[0] = MethodHandles.Lookup.class;
                        v509[1] = String.class;
                        v509[2] = MethodType.class;
                        v516 = MethodType.methodType();
                        return;
                        v507.findStatic();
                        return;
                        v521 = new Class[3];
                        v521[0] = Object.class;
                        v521[1] = Long.TYPE;
                        v521[2] = Long.TYPE;
                        v530 = MethodType.methodType();
                        v532 = new Object[3];
                        v532[0] = v507;
                        v532[1] = "\u00c5";
                        v532[2] = v530;
                        v614 = InternalUtil.invokeMethodHandle();
                        v614 = InternalUtil.spreadOf();
                        v538 = NewGlobalRef(v614);
                        v614 = sub_46EF4360ED20(a1, 79849, v538);
                    }
                    v498 = new Object[3];
                    v498[0] = v364;
                    v503 = Long.valueOf();
                    v498[1] = v503;
                    v504 = Long.valueOf();
                    v498[2] = v504;
                    // goto LABEL_506;
                }
                // label LABEL_515:
                v557 = env;
                // goto LABEL_516;
                // label LABEL_514:
                NativeSupport.raw(a1);
                // goto LABEL_515;
                // goto LABEL_485;
                // label LABEL_348:
                v388 = NativeSupport.exceptionOccurred();
                // label LABEL_349:
                v369 = env;
                if (Pl.class == 0) {
                    // goto LABEL_514;
                }
                if ((NativeSupport.raw(a1, v388, Pl.class)) == 0) {
                    // goto LABEL_515;
                }
                // goto LABEL_481;
                // label LABEL_310:
                v356 = NativeSupport.exceptionOccurred();
                // label LABEL_479:
                v496 = env;
                if (Pl.class == 0) {
                    // goto LABEL_482;
                }
                if ((NativeSupport.raw(a1, v356, Pl.class)) == 0) {
                    // goto LABEL_483;
                }
                // goto LABEL_481;
                // label LABEL_484:
                v388 = NativeSupport.raw(a1);
                // goto LABEL_349;
            }
            if (Object.class == 0) {
                // goto LABEL_310;
            }
            if (lookup == 0) {
                // goto LABEL_310;
            }
            v304 = Object.lookup();
            // goto LABEL_310;
            v258 = env;
            if (Class.class == 0) {
                // goto LABEL_475;
            }
            v306 = NativeSupport.raw(a1, 3, Class.class, 0);
            v258 = env;
            // label LABEL_475:
            v356 = NativeSupport.raw(a1);
            // goto LABEL_479;
            NativeSupport.raw(a1, v306, 2, v309);
            if (methodType == 0) {
                // goto LABEL_310;
            }
            v313 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_310;
            }
            // goto LABEL_310;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_310;
            }
            v267 = env;
            v604 = NativeSupport.raw(a1, "a");
            v626 = v304.findStatic();
            // goto LABEL_310;
            v258 = env;
            if (Class.class == 0) {
                // goto LABEL_475;
            }
            v318 = NativeSupport.raw(a1, 2, Class.class, 0, v604, v313, MethodHandles.Lookup.class);
            if (Integer.class == 0) {
                // goto LABEL_310;
            }
            v275 = env;
            v322 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v318[0] = v322;
            if (Long.class == 0) {
                // goto LABEL_310;
            }
            v275 = env;
            v326 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v318[1] = v326;
            if (MethodType.class == 0) {
                // goto LABEL_310;
            }
            v328 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_310;
            }
            v258 = env;
            v330 = NativeSupport.raw(a1, 3, Object.class, 0, v318);
            v330[0] = v304;
            v330[1] = aBxes;
            v330[2] = v328;
            if (InternalUtil.class == 0) {
                // goto LABEL_310;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_310;
            }
            v614 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_310;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_310;
            }
            v614 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_310;
            }
            v336 = NewGlobalRef(v614);
            v614 = sub_46EF4360ED20(a1, 79841, v336);
            // goto LABEL_287;
            // goto LABEL_475;
            // label LABEL_476:
            v356 = NativeSupport.raw(a1);
            // goto LABEL_479;
            // label LABEL_478:
            v356 = NativeSupport.raw(a1);
            // goto LABEL_479;
            // label LABEL_488:
            v388 = NativeSupport.raw(a1);
            // goto LABEL_349;
            // goto LABEL_314;
            // goto LABEL_320;
            // label LABEL_314:
            v359 = NativeSupport.exceptionOccurred();
            // goto LABEL_315;
            // label LABEL_320:
            v360 = NativeSupport.exceptionOccurred();
            v366 = env;
            if ((NativeSupport.raw(a1, v360, Pl.class)) == 0) {
                if ((v360 instanceof Pl) == 0) {
                    // goto LABEL_515;
                }
                // goto LABEL_481;
            }
            // label LABEL_331:
            if (((int)(NativeSupport.raw(79839, v614))) != 0) {
                // goto LABEL_332;
            }
            if (Object.class == 0) {
                // goto LABEL_495;
            }
            if (lookup == 0) {
                // goto LABEL_495;
            }
            v387 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_348;
            }
            // goto LABEL_495;
            v373 = env;
            if (Class.class == 0) {
                // goto LABEL_411;
            }
            v430 = NativeSupport.raw(a1, 3, Class.class, 0);
            v373 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_411;
            }
            NativeSupport.raw(a1, v430, 0, MethodHandles.Lookup.class);
            v373 = env;
            if (String.class == 0) {
                // goto LABEL_411;
            }
            NativeSupport.raw(a1, v430, 1, String.class);
            v373 = env;
            if (MethodType.class == 0) {
                // goto LABEL_411;
            }
            NativeSupport.raw(a1, v430, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_495;
            }
            v437 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_348;
            }
            // label LABEL_495:
            v464 = NativeSupport.exceptionOccurred();
            // goto LABEL_496;
            v253 = env;
            if (self.findStatic == 0) {
                // goto LABEL_488;
            }
            v605 = NativeSupport.raw(a1, "c");
            v387.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_348;
            }
            v444 = env;
            v445 = NativeSupport.raw(a1, 3, Class.class, 0, v605, v437, MethodType.class);
            v444 = env;
            NativeSupport.raw(a1, v445, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_410;
            }
            v450 = env;
            if (Long.TYPE == 0) {
                v463 = NativeSupport.raw(a1);
                // goto LABEL_548;
            }
            v452 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v445[1] = v452;
            v445[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_410;
            }
            v455 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_410;
            }
            v444 = env;
            v457 = NativeSupport.raw(a1, 3, Object.class, 0, v445);
            v457[0] = v387;
            v457[1] = "\u00c5";
            v457[2] = v455;
            v614 = InternalUtil.invokeMethodHandle();
            v614 = InternalUtil.spreadOf();
            v595 = NewGlobalRef(v614);
            v614 = sub_46EF4360ED20(a1, 79839, v595);
            // label LABEL_332:
            v373 = env;
            v374 = NativeSupport.raw(a1, 3, Object.class, 0);
            v374[0] = v360;
            v380 = Long.valueOf();
            v374[1] = v380;
            v381 = Long.valueOf();
            v374[2] = v381;
            v385 = InternalUtil.invokeSpread();
            if (v385 != 0) {
                Throw();
            } else {
                v544 = env;
                if (NullPointerException.class == 0) {
                    v464 = NativeSupport.raw(a1);
                    // goto LABEL_496;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_495;
            // label LABEL_411:
            v464 = NativeSupport.raw(a1);
            // label LABEL_496:
            v369 = env;
            if (Pl.class == 0) {
                // goto LABEL_514;
            }
            if ((NativeSupport.raw(a1, v464, Pl.class)) == 0) {
                // goto LABEL_515;
            }
            // goto LABEL_498;
            // label LABEL_410:
            v463 = NativeSupport.exceptionOccurred();
            // label LABEL_548:
            if ((v463 instanceof Pl) == 0) {
                v557 = env;
                // goto LABEL_516;
            }
            // goto LABEL_499;
            v463 = NativeSupport.raw(a1);
            // goto LABEL_548;
            NativeSupport.exceptionOccurred();
            // label LABEL_353:
            // goto LABEL_515;
            // label LABEL_352:
            NativeSupport.raw(a1);
            // goto LABEL_353;
            // goto LABEL_385;
            v359 = NativeSupport.raw(a1);
        } else {
            v359 = NativeSupport.raw(a1);
        }
        // label LABEL_315:
        v362 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_483;
        }
        if ((NativeSupport.raw(a1, v359, Pl.class)) == 0) {
            if ((v359 instanceof Pl) == 0) {
                // goto LABEL_483;
            }
            // label LABEL_481:
            // label LABEL_499:
            if (((int)(NativeSupport.raw(79844, v614))) == 0) {
                v561 = Object.lookup();
                return;
                v563 = new Class[3];
                v563[0] = MethodHandles.Lookup.class;
                v563[1] = String.class;
                v563[2] = MethodType.class;
                v570 = MethodType.methodType();
                return;
                v561.findStatic();
                return;
                v575 = new Class[3];
                v575[0] = Object.class;
                v575[1] = Long.TYPE;
                v575[2] = Long.TYPE;
                v584 = MethodType.methodType();
                v586 = new Object[3];
                v586[0] = v561;
                v586[1] = "\u00c5";
                v586[2] = v584;
                v614 = InternalUtil.invokeMethodHandle();
                v614 = InternalUtil.spreadOf();
                v592 = NewGlobalRef(v614);
                v614 = sub_46EF4360ED20(a1, 79844, v592);
            }
            v547 = new Object[3];
            v547[0] = v359;
            v552 = Long.valueOf();
            v547[1] = v552;
            v553 = Long.valueOf();
            v547[2] = v553;
            // label LABEL_506:
            v556 = InternalUtil.invokeSpread();
            if (v556 != 0) {
                v557 = env;
                // label LABEL_516:
                NativeSupport.raw(a1);
                return;
            }
            // goto LABEL_511;
        }
        // goto LABEL_331;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3b830ce0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3b830cf0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3b831480  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x3BAB;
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
        if (JU.class == 0) {
            // goto LABEL_186;
        }
        if (JU.c == 0) {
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
        if (JU.c == 0) {
            // goto LABEL_183;
        }
        v129 = JU.c.get(v9);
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
        if (JU.class == 0) {
            // goto LABEL_23;
        }
        if (JU.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (JU.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, JU.class, JU.d);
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
        if (((int)(NativeSupport.raw(79842, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 79842, v84);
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
        if (((int)(NativeSupport.raw(79843, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 79843, v108);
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
                    v129 = NativeSupport.raw(a1, JU.class, JU.d);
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
                                    if (JU.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= JU.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(79848, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 79848, v112);
                                    }
                                    if (JU.b[0] == 0) {
                                        break;
                                    }
                                    v129 = JU.b[0].getBytes(v106);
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
                                    v129 = JU.a(v129);
                                    if (JU.c == 0) {
                                        break;
                                    }
                                    v129 = JU.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(79845, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x55004A002F0061);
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
                v30 = sub_46EF4360ED20(a1, 79845, v58);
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

    // native EA: 0x46ef3b833180  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef3b833280  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = JU.a(v67);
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

    // native EA: 0x46ef3b833dc0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (JU.class == 0) {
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
        if (JU.class == 0) {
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
        if (((int)(NativeSupport.raw(79850, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 79850, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(79851, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 79851, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(79852, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 79852, v82);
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
            super.<init>(v89, JU.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3b834f70  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x6A41;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (JU.f == 0) {
            // goto LABEL_206;
        }
        v158 = JU.f.get(v9);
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
        if (JU.e == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= JU.e.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(JU.e, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(JU.e, v40, 2);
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
        if (JU.g == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = JU.g.get(v158);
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
            if (((int)(NativeSupport.raw(79853, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 79853, v119);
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
            if (((int)(NativeSupport.raw(79854, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 79854, v125);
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
                        if (((int)(NativeSupport.raw(79855, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x55004A002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 79855, v155);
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
            if (JU.class == 0) {
                // goto LABEL_185;
            }
            if (JU.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (JU.g == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, JU.class, JU.g);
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
        if (JU.f == 0) {
            // goto LABEL_206;
        }
        v158 = JU.f.putIfAbsent(v9);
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

    // native EA: 0x46ef3b837250  ((IJIIJ)I)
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

    // native EA: 0x46ef3b837320  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = JU.b(v73);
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

    // native EA: 0x46ef3b837f20  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (JU.class == 0) {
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
        if (((int)(NativeSupport.raw(79856, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 79856, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(79857, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 79857, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(79858, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 79858, v86);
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

    // native EA: 0x46ef3b839190  ((JJ)I)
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
        if (JU.class == 0) {
            // goto LABEL_138;
        }
        if (JU.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (JU.i == 0) {
            // goto LABEL_135;
        }
        if (v6 >= JU.i.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (JU.i[0] != 0) {
            // goto LABEL_7;
        }
        if (JU.class == 0) {
            // goto LABEL_138;
        }
        if (JU.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (JU.h == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= JU.h.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((JU.h[0] != 0) && ((JU.h[0] instanceof String) != 0)) {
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
                    v62 = ((-57) + ((v5 >> 35) & 0x7F)) + ((((-57) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = JU.h[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (JU.h[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = JU.h[0].toCharArray();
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
                        if (JU.class == 0) {
                            break;
                        }
                        if (JU.i == 0) {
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
                        if (JU.i == 0) {
                            // goto LABEL_135;
                        }
                        JU.i[(int)v6] = v50;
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

    // native EA: 0x46ef3b83a050  (()V)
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
            long v141;
            long v142;
            Object[] v176 = new Object[3];
            Object[] v178 = new Object[3];
            Object[] v180 = new Object[4];
            Object[] v182 = new Object[5];
            Object[] v185 = new Object[5];
            Object[] v188 = new Object[5];
            Object[] v190 = new Object[8];
            Object[] v193 = new Object[8];
            Object[] v196 = new Object[8];
            Object[] v199 = new Object[8];
            Object[] v202 = new Object[8];
            Object[] v205 = new Object[4];
            Object[] v206 = new Object[6];
            Object[] v207 = new Object[11];
            Object[] v209 = new Object[11];

        if (((int)(NativeSupport.raw(79859, v142))) != 0) {
            if (JU.h == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x23007900310076);
            v142 = v38.intern();
            v40 = NewGlobalRef(v142);
            v142 = sub_46EF4360ED20(env, 79859, v40);
            if (JU.h == 0) {
                // goto LABEL_65;
            }
        }
        JU.h[0] = v142;
        if (((int)(NativeSupport.raw(79860, v141))) != 0) {
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&5636125);
            v141 = v42.intern();
            v44 = NewGlobalRef(v141);
            v141 = sub_46EF4360ED20(env, 79860, v44);
        }
        JU.h[1] = v141;
        if (((int)(NativeSupport.raw(79861, v140))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&0x26007F001E0011);
            v140 = v45.intern();
            v47 = NewGlobalRef(v140);
            v140 = sub_46EF4360ED20(env, 79861, v47);
        }
        JU.h[2] = v140;
        if (((int)(NativeSupport.raw(79862, v139))) != 0) {
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&0x5E003D00380050);
            v139 = v48.intern();
            v50 = NewGlobalRef(v139);
            v139 = sub_46EF4360ED20(env, 79862, v50);
        }
        JU.h[3] = v139;
        if (((int)(NativeSupport.raw(79863, v138))) != 0) {
        } else {
            __rdtsc();
            v51 = NativeSupport.newString(&6422591);
            v138 = v51.intern();
            v53 = NewGlobalRef(v138);
            v138 = sub_46EF4360ED20(env, 79863, v53);
        }
        JU.h[4] = v138;
        JU.h[5] = Long.TYPE;
        if (((int)(NativeSupport.raw(79864, v137))) != 0) {
            if (JU.i == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v54 = NativeSupport.newString(stack);
            v137 = v54.intern();
            v56 = NewGlobalRef(v137);
            v137 = sub_46EF4360ED20(env, 79864, v56);
            if (JU.i == 0) {
                // goto LABEL_65;
            }
        }
        JU.i[5] = v137;
        JU.h[6] = Integer.TYPE;
        if (((int)(NativeSupport.raw(79865, v136))) != 0) {
            if (JU.i == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v57 = NativeSupport.newString(stack);
            v136 = v57.intern();
            v59 = NewGlobalRef(v136);
            v136 = sub_46EF4360ED20(env, 79865, v59);
            if (JU.i == 0) {
                // goto LABEL_65;
            }
        }
        JU.i[6] = v136;
        if (((int)(NativeSupport.raw(79866, v135))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v60 = NativeSupport.newString(&0x57001D001E0055);
            v135 = v60.intern();
            v62 = NewGlobalRef(v135);
            v135 = sub_46EF4360ED20(env, 79866, v62);
        }
        JU.h[7] = v135;
        if (((int)(NativeSupport.raw(79867, v134))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(&0x23005E00700029);
            v134 = v63.intern();
            v65 = NewGlobalRef(v134);
            v134 = sub_46EF4360ED20(env, 79867, v65);
        }
        JU.h[8] = v134;
        if (((int)(NativeSupport.raw(79868, v133))) != 0) {
        } else {
            __rdtsc();
            v66 = NativeSupport.newString(&0x41007F002C0010);
            v133 = v66.intern();
            v68 = NewGlobalRef(v133);
            v133 = sub_46EF4360ED20(env, 79868, v68);
        }
        JU.h[9] = v133;
        JU.h[10] = Void.TYPE;
        if (((int)(NativeSupport.raw(79869, v132))) != 0) {
            if (JU.i != 0) {
                // goto LABEL_58;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v69 = NativeSupport.newString(stack);
            v132 = v69.intern();
            v71 = NewGlobalRef(v132);
            v132 = sub_46EF4360ED20(env, 79869, v71);
            if (JU.i != 0) {
                // label LABEL_58:
                JU.i[10] = v132;
                if (((int)(NativeSupport.raw(79870, v131))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v72 = NativeSupport.newString(stack);
                    v131 = v72.intern();
                    v74 = NewGlobalRef(v131);
                    v131 = sub_46EF4360ED20(env, 79870, v74);
                }
                JU.h[11] = v131;
                if (((int)(NativeSupport.raw(79871, v130))) != 0) {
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
                    v76 = NativeSupport.newString(stack);
                    v130 = v76.intern();
                    v78 = NewGlobalRef(v130);
                    v130 = sub_46EF4360ED20(env, 79871, v78);
                }
                JU.h[12] = v130;
                if (((int)(NativeSupport.raw(79872, v129))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v80 = NativeSupport.newString(stack);
                    v129 = v80.intern();
                    v82 = NewGlobalRef(v129);
                    v129 = sub_46EF4360ED20(env, 79872, v82);
                }
                JU.h[13] = v129;
                if (((int)(NativeSupport.raw(79875, v128))) != 0) {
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
                    v84 = NativeSupport.newString(stack);
                    v128 = v84.intern();
                    v86 = NewGlobalRef(v128);
                    v128 = sub_46EF4360ED20(env, 79875, v86);
                }
                JU.h[14] = v128;
                if (((int)(NativeSupport.raw(79876, v127))) != 0) {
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
                    v88 = NativeSupport.newString(stack);
                    v127 = v88.intern();
                    v90 = NewGlobalRef(v127);
                    v127 = sub_46EF4360ED20(env, 79876, v90);
                }
                JU.h[15] = v127;
                if (((int)(NativeSupport.raw(79877, v126))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v92 = NativeSupport.newString(stack);
                    v126 = v92.intern();
                    v94 = NewGlobalRef(v126);
                    v126 = sub_46EF4360ED20(env, 79877, v94);
                }
                JU.h[16] = v126;
                if (((int)(NativeSupport.raw(79878, v125))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v96 = NativeSupport.newString(stack);
                    v125 = v96.intern();
                    v98 = NewGlobalRef(v125);
                    v125 = sub_46EF4360ED20(env, 79878, v98);
                }
                JU.h[17] = v125;
                if (((int)(NativeSupport.raw(79879, v124))) != 0) {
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
                    v100 = NativeSupport.newString(stack);
                    v124 = v100.intern();
                    v102 = NewGlobalRef(v124);
                    v124 = sub_46EF4360ED20(env, 79879, v102);
                }
                JU.h[18] = v124;
                if (((int)(NativeSupport.raw(79880, v123))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v104 = NativeSupport.newString(stack);
                    v123 = v104.intern();
                    v106 = NewGlobalRef(v123);
                    v123 = sub_46EF4360ED20(env, 79880, v106);
                }
                JU.h[19] = v123;
                if (((int)(NativeSupport.raw(79881, v122))) != 0) {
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
                    v122 = v108.intern();
                    v110 = NewGlobalRef(v122);
                    v122 = sub_46EF4360ED20(env, 79881, v110);
                }
                JU.h[20] = v122;
                if (((int)(NativeSupport.raw(79882, v121))) != 0) {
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
                    v112 = NativeSupport.newString(stack);
                    v121 = v112.intern();
                    v114 = NewGlobalRef(v121);
                    v121 = sub_46EF4360ED20(env, 79882, v114);
                }
                JU.h[21] = v121;
                if (((int)(NativeSupport.raw(79883, v120))) != 0) {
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
                    v116 = NativeSupport.newString(stack);
                    v120 = v116.intern();
                    v118 = NewGlobalRef(v120);
                    v120 = sub_46EF4360ED20(env, 79883, v118);
                }
                JU.h[22] = v120;
                return;
            }
        }
        // label LABEL_65:
    }

    // native EA: 0x46ef3b83c910  ((JJ)Ljava/lang/Class;)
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

        v53 = JU.a(arg0);
        v54 = v53;
        if (JU.h == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= JU.h.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((JU.h[0] == 0) || (v15 = JU.h[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((JU.h[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (JU.class == 0) {
            // goto LABEL_41;
        }
        if (JU.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (JU.i == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, JU.class, JU.i);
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
        if (JU.class == 0) {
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
        if (JU.class == 0) {
            // goto LABEL_41;
        }
        if (JU.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, JU.class, JU.h);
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

    // native EA: 0x46ef3b83d0f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3b83d570  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (JU.class == 0) {
            // goto LABEL_4;
        }
        if (JU.a == 0) {
            // goto LABEL_4;
        }
        v30 = JU.a(arg0);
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
                if (JU.class == 0) {
                    // goto LABEL_4;
                }
                if (JU.b == 0) {
                    // goto LABEL_4;
                }
                v30 = JU.b(v30);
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

    // native EA: 0x46ef3b83d950  ((JJ)Ljava/lang/reflect/Field;)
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

        if (JU.class == 0) {
            // goto LABEL_4;
        }
        if (JU.a == 0) {
            // goto LABEL_4;
        }
        v150 = JU.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (JU.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (JU.h == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= JU.h.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (JU.h[0] != 0) {
            v16 = JU.h[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (JU.i == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (JU.i == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < JU.i.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (JU.i[0] != 0) {
                        v150 = JU.i[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (JU.i[0] != 0) {
                            v150 = JU.i[0].substring(v151);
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
                            if (JU.class == 0) {
                                // goto LABEL_4;
                            }
                            if (JU.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = JU.b(v150);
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
                            if (JU.i[0] != 0) {
                                v150 = JU.i[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (JU.i[0] != 0) {
                                    v150 = JU.i[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (JU.i[0] != 0) {
                                        v150 = JU.i[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = JU.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (JU.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = JU.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (JU.h == 0) {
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
                                                if (JU.h == 0) {
                                                    // goto LABEL_182;
                                                }
                                                JU.h[(int)v151] = v124;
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
                                                        if (JU.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (JU.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = JU.b(v150);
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
                                            if (JU.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = JU.i[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(79873, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 79873, v94);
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
                                                if (((int)(NativeSupport.raw(79874, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 79874, v148);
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
                                            if (JU.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = JU.i[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = JU.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (JU.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (JU.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = JU.b(&0x2C8ACDB1E044C);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = JU.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (JU.class == 0) {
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
        v108 = JU.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (JU.h[0] == 0) {
            // goto LABEL_182;
        }
        v150 = JU.h[0].getKey();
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

    // native EA: 0x46ef3b83f930  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3b8400b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (JU.class == 0) {
            // goto LABEL_4;
        }
        if (JU.a == 0) {
            // goto LABEL_4;
        }
        v37 = JU.a(arg0);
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
                if (JU.class == 0) {
                    // goto LABEL_4;
                }
                if (JU.b == 0) {
                    // goto LABEL_4;
                }
                v37 = JU.b(v37);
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

    // native EA: 0x46ef3b840510  ((JJ)Ljava/lang/reflect/Method;)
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

        if (JU.class == 0) {
            // goto LABEL_4;
        }
        if (JU.a == 0) {
            // goto LABEL_4;
        }
        v315 = JU.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (JU.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (JU.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= JU.h.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((JU.h[0] == 0) || (v16 = JU.h[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = JU.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (JU.h[0] != 0) {
                v315 = JU.h[0].getKey();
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
        if (JU.class == 0) {
            // goto LABEL_4;
        }
        if (JU.b == 0) {
            // goto LABEL_4;
        }
        v315 = JU.b(v315);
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
                if (JU.class == 0) {
                    // goto LABEL_4;
                }
                if (JU.b == 0) {
                    // goto LABEL_4;
                }
                v315 = JU.b(v315);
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
        if (JU.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (JU.a == 0) {
                // goto LABEL_4;
            }
            v315 = JU.a(&AbstractMap.SimpleImmutableEntry.i[0]);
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
            if (((int)(NativeSupport.raw(79884, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 79884, v105);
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
                v315 = JU.b(&0x2C8ACDB1E044C);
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
                            if (JU.class == 0) {
                                // goto LABEL_4;
                            }
                            if (JU.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = JU.b(v315);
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
                        if (JU.h == 0) {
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
                        if (JU.h == 0) {
                            // goto LABEL_289;
                        }
                        JU.h[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(79885, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 79885, v172);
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
                        if (((int)(NativeSupport.raw(79886, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 79886, v197);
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
                        if (JU.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = JU.h[0].getName();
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
                        if (JU.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = JU.h[0].getName();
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
                                if (((int)(NativeSupport.raw(79887, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 79887, v223);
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
                        if (JU.class == 0) {
                            // goto LABEL_4;
                        }
                        if (JU.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = JU.b(&0x2C8ACDB1E044C);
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
            if (JU.class == 0) {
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

    // native EA: 0x46ef3b843a30  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 204)) > 0x2F) || (, !(_bittest64(&0x800000000201, (int)(v139 + 52))))) {
            if (((int)v139) != 163) {
                if (JU.class == 0) {
                    // goto LABEL_19;
                }
                if (JU.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (JU.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, JU.class, JU.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (JU.h == 0) {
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
                v139 = NativeSupport.raw(a1, JU.class, JU.h);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (JU.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, JU.class, JU.a, arg4);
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
                                        if (v139 == 220) {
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
        if (JU.class == 0) {
            // goto LABEL_19;
        }
        if (JU.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, JU.class, JU.c, arg4);
        v20 = env;
        if (JU.h == 0) {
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
        v139 = NativeSupport.raw(a1, JU.class, JU.h);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (JU.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, JU.class, JU.a, arg4);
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
                            case 163:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 251:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 213:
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
        if (((int)(NativeSupport.raw(79888, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 79888, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(79889, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 79889, v111);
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
        if (((int)(NativeSupport.raw(79890, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 79890, v114);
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

    // native EA: 0x46ef3b845850  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = JU.a(arg0);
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

    // native EA: 0x46ef3b845ed0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (JU.class == 0) {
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
        if (JU.class == 0) {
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
        if (((int)(NativeSupport.raw(79891, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 79891, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(79892, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 79892, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(79893, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 79893, v79);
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
            super.<init>(v86, JU.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3b847080  (()V)
    // lift confidence: low
    private static void _129913003af010d4d3f56bb1d6c6be7b() {
            long v22;
            long v29;
            long v30;
            long v35;
            long v39;
            int v44;
            long v47;
            long v49;
            long v50;
            long v52;
            int v54;
            int v56;
            long v63;
            long v70;
            long v72;
            long v73;
            long v75;
            int v79;
            int v81;
            long v82;
            long v85;
            long v86;
            long v88;
            int v101;
            long v111;
            long v118;
            long v123;
            long v124;
            long v126;
            long v131;
            long v132;
            long v134;
            long v138;
            long v141;
            int v142;
            long v150;
            int v151;
            int v154;
            long v162;
            long v167;
            long v169;
            long v170;
            long v172;
            int v181;
            long v184;
            long v185;
            long v187;
            long v191;
            long v193;
            long v195;
            long v197;
            long v199;
            long v201;
            long v203;
            long v205;
            long v207;
            int v211;
            int v213;
            long v215;
            int v216;
            long v218;
            int v219;
            long v221;
            int v222;
            long v224;
            int v225;
            int v227;
            int v231;
            long v232;
            int v233;
            long v234;
            int v235;
            long v236;
            int v237;
            long v238;
            int v239;
            long v240;
            int v241;
            long v242;
            int v243;
            long v244;
            int v245;
            long v246;
            int v254;
            int v261;
            int v262;
            long v271;
            long v277;
            long v279;
            long v286;
            long v295;
            long v302;
            long v304;
            long v310;
            long v312;
            long v316;
            long v320;
            long v324;
            long v332;
            long v333;
            long v334;
            long v335;
            long v339;
            long v341;
            long v355;
            long v356;
            long v357;
            long v359;
            long v360;
            long v361;
            long v362;
            long v363;
            long v364;
            long v365;
            long v366;
            long v367;
            int v416;
            int v419;
            Object[] v420 = new Object[2];
            Object[] v422 = new Object[2];
            Object[] v424 = new Object[4];
            Object[] v426 = new Object[4];
            Object[] v427 = new Object[6];
            Object[] v428 = new Object[22];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v332 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v332 == 0) {
            // goto LABEL_346;
        }
        v332 = v332.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.ig == 0) {
            // goto LABEL_4;
        }
        v332 = odd.ig(v332);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (JU.class == 0) {
            // goto LABEL_4;
        }
        if (JU.a == 0) {
            // goto LABEL_4;
        }
        JU.a = v332;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v332 = 23;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v332 = new Object[(int)v332];
        if (v332 == 0) {
            // goto LABEL_4;
        }
        if (JU.h == 0) {
            // goto LABEL_4;
        }
        JU.h = v332;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v332 = 23;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v332 = new String[(int)v332];
        if (v332 == 0) {
            // goto LABEL_4;
        }
        if (JU.i == 0) {
            // goto LABEL_4;
        }
        JU.i = v332;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (JU.a == 0) {
            // goto LABEL_4;
        }
        JU.a();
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
        v334.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_346;
        }
        super.<init>(v334);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (JU.class == 0) {
            // goto LABEL_4;
        }
        if (JU.d == 0) {
            // goto LABEL_4;
        }
        JU.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (JU.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = JU.a ^ 0x665CDFA555CC;
        if (((int)(NativeSupport.raw(79894, v367))) != 0) {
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
            v367 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v367);
            v30 = sub_46EF4360ED20(env, 79894, v49);
        }
        v332 = Cipher.getInstance(v30);
        v333 = (int)(((int)(v332 >>> 32)) >>> 32);
        v333 = 2;
        if (((int)(NativeSupport.raw(79895, v366))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v366 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v366);
            v35 = sub_46EF4360ED20(env, 79895, v52);
        }
        v334.m256i_i64[0] = v35;
        v334.m256i_i64[0] = SecretKeyFactory.getInstance(v334);
        v334.m256i_i32[2] = 8;
        v39 = new byte[8];
        v334.m256i_i64[1] = v39;
        if (v39 != 0) {
            v334.m256i_i64[2] = v39;
            v334.m256i_i32[6] = 0;
            v356 = HIBYTE(JU.a);
            v355 = SHIBYTE(JU.a);
            v335 = (int)(SHIBYTE(JU.a));
            if ((v334.m256i_i32[6] >= v39.length) || (v334.m256i_i32[6] < 0)) {
                // label LABEL_290:
                // goto LABEL_347;
            }
            NativeSupport.setByteArrayRegion(v39, v334.m256i_u32[6], 1, v335);
            while (1) {
                v334.m256i_i64[2] = v334.m256i_i64[1];
                v334.m256i_i32[6] = 1;
                v335 = (int)((byte)(((long)(v29 << 8)) >> 56));
                if (v334.m256i_i64[1] == 0) {
                    break;
                }
                v56 = v334.m256i_i64[1].length;
                if ((v334.m256i_i32[6] >= v56) || (v334.m256i_i32[6] < 0)) {
                    // goto LABEL_290;
                }
                NativeSupport.setByteArrayRegion(v334.m256i_i64[1], v334.m256i_u32[6], 1, v335);
                if (0 >= 0xFF) {
                    v419 = *v334.m256i_i8;
                    *v334.m256i_i8 = v419;
                } else {
                    v54 = 0 + 1;
                }
                v334.m256i_i32[4] = ++v44;
                v334.m256i_i32[6] = 8;
                if (8 == 64) {
                    v334.m256i_i64[2] = new DESKeySpec();
                    if (v334.m256i_i64[2] != 0) {
                        *(v334.m256i_u64[2]) = *(v334.m256i_u64[1]);
                        v334.m256i_i64[1] = v334.m256i_i64[3];
                        v334.m256i_i64[2] = v334.m256i_i64[3];
                        v334.m256i_i64[3] = v334.m256i_i64[2];
                        if (v334.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v334.m256i_u64[3]);
                        if (v334.m256i_i64[0] == 0) {
                            break;
                        }
                        v334.m256i_i64[0] = v334.m256i_i64[0].generateSecret(v334.m256i_u64[1]);
                        v63 = new IvParameterSpec();
                        v334.m256i_i64[1] = v63;
                        if (v63 != 0) {
                            v334.m256i_i64[2] = v63;
                            v334.m256i_i32[6] = 8;
                            v334.m256i_i64[3] = new byte[8];
                            if (v334.m256i_i64[3] != 0) {
                                if (v334.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v334.m256i_u64[3]);
                                if (v332 == 0) {
                                    break;
                                }
                                v332.init(v333);
                                v332 = 2;
                                v70 = new String[(int)v332];
                                if (v70 != 0) {
                                    v332 = 0;
                                    if (((int)(NativeSupport.raw(79896, v365))) != 0) {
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
                                        v73 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v365 = v73.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v75 = NewGlobalRef(v365);
                                        v72 = sub_46EF4360ED20(env, 79896, v75);
                                    }
                                    v332 = sub_46EF4360F510(env, v72);
                                    while (1) {
                                        v341 = v54;
                                        v357 = 0;
                                        v81 = (-1) + 1;
                                        v333 = (-1) + 1;
                                        v82 = (int)(((int)(v333 >>> 32)) >>> 32);
                                        v334.m256i_i32[2] = 32;
                                        v82 = (32 + (-1)) + 1;
                                        v334.m256i_i64[0] = v82;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v72 == 0) {
                                            // goto LABEL_346;
                                        }
                                        v332 = v72.substring(v333);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v333 = -1;
                                        if (((int)(NativeSupport.raw(79897, v364))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v86 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v364 = v86.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v88 = NewGlobalRef(v364);
                                            v85 = sub_46EF4360ED20(env, 79897, v88);
                                        }
                                        v334.m256i_i64[0] = v85;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.getBytes == 0) {
                                            break;
                                        }
                                        if (v332 == 0) {
                                            // goto LABEL_346;
                                        }
                                        v333 = v332.getBytes(v334);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v334.m256i_i64[0] = v333;
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v332 == 0) {
                                            // goto LABEL_346;
                                        }
                                        v333 = v332.doFinal(v334);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (JU.class == 0) {
                                            break;
                                        }
                                        if (JU.a == 0) {
                                            break;
                                        }
                                        v333 = JU.a(v333);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.intern == 0) {
                                            break;
                                        }
                                        if (v333 == 0) {
                                            // goto LABEL_346;
                                        }
                                        v333 = v333.intern();
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)v341) < 0xFF) {
                                            v101 = v341 + 1;
        }
                                        v341 = 0;
                                        v334.m256i_i32[0] = v357;
                                        v334.m256i_i64[0] = v333;
                                        if (v70 == 0) {
                                            // goto LABEL_346;
                                        }
                                        v70[(int)v357] = v333;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v332 = 32 + v81;
                                        v333 = __PAIR64__((int)(v332 >>> 32), v332);
                                        if ((32 + v81) >= v332) {
                                            if (JU.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (JU.b == 0) {
                                                // goto LABEL_4;
                                            }
                                            JU.b = v70;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (ConcurrentHashMap.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v111 = new ConcurrentHashMap();
                                            if (v111 == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v111 == 0) {
                                                // goto LABEL_346;
                                            }
                                            super.<init>();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (JU.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (JU.c == 0) {
                                                // goto LABEL_4;
                                            }
                                            JU.c = v111;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (HashMap.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v118 = new HashMap();
                                            if (v118 == 0) {
                                                // goto LABEL_4;
                                            }
                                            v334.m256i_i32[0] = 13;
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v118 == 0) {
                                                // goto LABEL_346;
                                            }
                                            super.<init>(v334);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (JU.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (JU.g == 0) {
                                                // goto LABEL_4;
                                            }
                                            JU.g = v118;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(79898, v363))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v124 = NativeSupport.newString(stack);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v363 = v124.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v126 = NewGlobalRef(v363);
                                                v123 = sub_46EF4360ED20(env, 79898, v126);
                                            }
                                            if (Cipher.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (Cipher.getInstance == 0) {
                                                // goto LABEL_4;
                                            }
                                            v332 = Cipher.getInstance(v123);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v333 = (int)(((int)(v332 >>> 32)) >>> 32);
                                            v333 = 2;
                                            if (((int)(NativeSupport.raw(79899, v362))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v132 = NativeSupport.newString(&4522052);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v362 = v132.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v134 = NewGlobalRef(v362);
                                                v131 = sub_46EF4360ED20(env, 79899, v134);
                                            }
                                            v334.m256i_i64[0] = v131;
                                            if (SecretKeyFactory.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (SecretKeyFactory.getInstance == 0) {
                                                // goto LABEL_4;
                                            }
                                            v334.m256i_i64[0] = SecretKeyFactory.getInstance(v334);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v334.m256i_i32[2] = 8;
                                            v138 = new byte[8];
                                            v334.m256i_i64[1] = v138;
                                            if (v138 == 0) {
                                                // goto LABEL_4;
                                            }
                                            v334.m256i_i64[2] = v138;
                                            v334.m256i_i32[6] = 0;
                                            v335 = __PAIR64__((int)(v356 >>> 32), v355);
                                            if ((v334.m256i_i32[6] >= v138.length) || (v334.m256i_i32[6] < 0)) {
                                                // goto LABEL_290;
                                            }
                                            NativeSupport.setByteArrayRegion(v138, v334.m256i_u32[6], 1, v335);
                                            while (1) {
                                                v334.m256i_i64[2] = v334.m256i_i64[1];
                                                v339 = 1;
                                                v334.m256i_i32[6] = 1;
                                                v150 = ((long)(v29 << 8)) >> 56;
                                                v335 = (int)(((int)(v150 >>> 32)) >>> 32);
                                                v335 = (byte)v150;
                                                if (v334.m256i_i64[1] == 0) {
                                                    // goto LABEL_346;
                                                }
                                                v151 = v334.m256i_i64[1].length;
                                                if ((v334.m256i_i32[6] >= v151) || (v334.m256i_i32[6] < 0)) {
                                                    // goto LABEL_290;
                                                }
                                                NativeSupport.setByteArrayRegion(v334.m256i_i64[1], v334.m256i_u32[6], 1, v335);
                                                if (v341 >= 0xFF) {
                                                    v416 = *v334.m256i_i8;
                                                    *v334.m256i_i8 = v416;
                                                } else {
                                                    v154 = v341 + 1;
                                                }
                                                v142 = v339 + 1;
                                                v334.m256i_i32[4] = v339 + 1;
                                                v334.m256i_i32[6] = 8;
                                                v141 = 8 + 8;
                                                v341 = v154;
                                                if (v141 == 64) {
                                                    v334.m256i_i64[2] = new DESKeySpec();
                                                    if (v334.m256i_i64[2] != 0) {
                                                        *(v334.m256i_u64[2]) = *(v334.m256i_u64[1]);
                                                        v334.m256i_i64[1] = v334.m256i_i64[3];
                                                        v334.m256i_i64[2] = v334.m256i_i64[3];
                                                        v334.m256i_i64[3] = v334.m256i_i64[2];
                                                        if (v334.m256i_i64[2] == 0) {
                                                            // goto LABEL_346;
                                                        }
                                                        super.<init>(v334.m256i_u64[3]);
                                                        if (v334.m256i_i64[0] == 0) {
                                                            // goto LABEL_346;
                                                        }
                                                        v334.m256i_i64[0] = v334.m256i_i64[0].generateSecret(v334.m256i_u64[1]);
                                                        v162 = new IvParameterSpec();
                                                        v334.m256i_i64[1] = v162;
                                                        if (v162 != 0) {
                                                            v334.m256i_i64[2] = v162;
                                                            v334.m256i_i32[6] = 8;
                                                            v334.m256i_i64[3] = new byte[8];
                                                            if (v334.m256i_i64[3] != 0) {
                                                                if (v334.m256i_i64[2] == 0) {
                                                                    // goto LABEL_346;
                                                                }
                                                                super.<init>(v334.m256i_u64[3]);
                                                                if (v332 == 0) {
                                                                    // goto LABEL_346;
                                                                }
                                                                v332.init(v333);
                                                                v332 = 2;
                                                                v167 = new long[2];
                                                                if (v167 != 0) {
                                                                    v332 = 0;
                                                                    if (((int)(NativeSupport.raw(79900, v361))) != 0) {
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
                                                                        v361 = v170.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v172 = NewGlobalRef(v361);
                                                                        v169 = sub_46EF4360ED20(env, 79900, v172);
                                                                    }
                                                                    v332 = sub_46EF4360F510(env, v169);
                                                                    v333 = 0;
                                                                    v334.m256i_i32[0] = 8;
                                                                    while (1) {
                                                                        v356 = 0;
                                                                        v357 = v341;
                                                                        v355 = 8;
                                                                        if (self.substring == 0) {
                                                                            break;
                                                                        }
                                                                        if (v169 == 0) {
                                                                            // goto LABEL_346;
                                                                        }
                                                                        v332 = v169.substring(v333);
                                                                        if (NativeSupport.hasException()) {
                                                                            break;
                                                                        }
                                                                        if (((int)(NativeSupport.raw(79901, v360))) != 0) {
                                                                        } else {
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            v185 = NativeSupport.newString(stack);
                                                                            if (self.intern == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v360 = v185.intern();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v187 = NewGlobalRef(v360);
                                                                            v184 = sub_46EF4360ED20(env, 79901, v187);
                                                                        }
                                                                        if (self.getBytes == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (v332 == 0) {
                                                                            // goto LABEL_346;
                                                                        }
                                                                        v332 = v332.getBytes(v184);
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v333 = v356;
                                                                        v334.m256i_i64[0] = v332;
                                                                        v334.m256i_i32[2] = 0;
                                                                        if (v332 == 0) {
                                                                            // goto LABEL_346;
                                                                        }
                                                                        if (v334.m256i_i32[2] >= v332.length) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v334.m256i_i32[2] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v191 = GetPrimitiveArrayCritical(v332, 0);
                                                                        v334.m256i_i32[0] = *(v191 + v334.m256i_i32[2]);
                                                                        ReleasePrimitiveArrayCritical(v332, v191, 2);
                                                                        v334.m256i_i64[0] = ((long)v334.m256i_u32[0]) << 56;
                                                                        v334.m256i_i64[1] = v332;
                                                                        v334.m256i_i32[4] = 1;
                                                                        if (v334.m256i_i32[4] >= v332.length) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v334.m256i_i32[4] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v193 = GetPrimitiveArrayCritical(v332, 0);
                                                                        v334.m256i_i32[2] = *(v193 + v334.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v332, v193, 2);
                                                                        v334.m256i_i64[2] = 2;
                                                                        v334.m256i_i64[0] = ((long)v334.m256i_u8[8]) << 48;
                                                                        v334.m256i_i64[1] = v332;
                                                                        if (v334.m256i_i32[4] >= v332.length) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v334.m256i_i32[4] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v195 = GetPrimitiveArrayCritical(v332, 0);
                                                                        v334.m256i_i32[2] = *(v195 + v334.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v332, v195, 2);
                                                                        v334.m256i_i64[2] = 3;
                                                                        v334.m256i_i64[0] = ((long)v334.m256i_u8[8]) << 40;
                                                                        v334.m256i_i64[1] = v332;
                                                                        if (v334.m256i_i32[4] >= v332.length) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v334.m256i_i32[4] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v197 = GetPrimitiveArrayCritical(v332, 0);
                                                                        v334.m256i_i32[2] = *(v197 + v334.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v332, v197, 2);
                                                                        v334.m256i_i64[2] = 4;
                                                                        v334.m256i_i64[0] = ((long)v334.m256i_u8[8]) << 32;
                                                                        v334.m256i_i64[1] = v332;
                                                                        if (v334.m256i_i32[4] >= v332.length) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v334.m256i_i32[4] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v199 = GetPrimitiveArrayCritical(v332, 0);
                                                                        v334.m256i_i32[2] = *(v199 + v334.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v332, v199, 2);
                                                                        v334.m256i_i64[2] = 5;
                                                                        v334.m256i_i64[0] = (int)(v334.m256i_i32[2] << 24);
                                                                        v334.m256i_i64[1] = v332;
                                                                        if (v334.m256i_i32[4] >= v332.length) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v334.m256i_i32[4] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v201 = GetPrimitiveArrayCritical(v332, 0);
                                                                        v334.m256i_i32[2] = *(v201 + v334.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v332, v201, 2);
                                                                        v334.m256i_i64[2] = 6;
                                                                        v334.m256i_i64[0] = v334.m256i_u8[8] << 16;
                                                                        v334.m256i_i64[1] = v332;
                                                                        if (v334.m256i_i32[4] >= v332.length) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v334.m256i_i32[4] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v203 = GetPrimitiveArrayCritical(v332, 0);
                                                                        v334.m256i_i32[2] = *(v203 + v334.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v332, v203, 2);
                                                                        v334.m256i_i64[2] = 7;
                                                                        v334.m256i_i64[0] = (int)(v334.m256i_i16[4] << 8);
                                                                        v334.m256i_i64[1] = v332;
                                                                        if ((v334.m256i_i32[4] >= v332.length) || (v334.m256i_i32[4] < 0)) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v205 = GetPrimitiveArrayCritical(v332, 0);
                                                                        v334.m256i_i32[2] = *(v205 + v334.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v332, v205, 2);
                                                                        v334.m256i_i64[0] = v334.m256i_u8[8];
                                                                        v334.m256i_i64[1] = 0xFFFFFFFF;
                                                                        *(v334.m256i_u64[1]) = *v334.m256i_i8;
                                                                        v334.m256i_i64[0] = v334.m256i_i64[2];
                                                                        v334.m256i_i32[2] = 8;
                                                                        v207 = new byte[8];
                                                                        v334.m256i_i64[1] = v207;
                                                                        if (v207 == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v334.m256i_i64[2] = v207;
                                                                        v334.m256i_i32[6] = 0;
                                                                        v335 = (int)(SHIBYTE(v334.m256i_u64[1]));
                                                                        if (v334.m256i_i32[6] >= v207.length) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v334.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v207, v334.m256i_u32[6], 1, v335);
                                                                        v334.m256i_i64[2] = v334.m256i_i64[1];
                                                                        v334.m256i_i32[6] = 1;
                                                                        v335 = (int)(SBYTE6(v334.m256i_u64[1]));
                                                                        v211 = v334.m256i_i64[1].length;
                                                                        if (v334.m256i_i32[6] >= v211) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v334.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v334.m256i_i64[1], v334.m256i_u32[6], 1, v335);
                                                                        v334.m256i_i64[2] = v334.m256i_i64[1];
                                                                        v334.m256i_i32[6] = 2;
                                                                        v335 = (int)(SBYTE5(v334.m256i_u64[1]));
                                                                        v213 = v334.m256i_i64[1].length;
                                                                        if (v334.m256i_i32[6] >= v213) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v334.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v334.m256i_i64[1], v334.m256i_u32[6], 1, v335);
                                                                        v334.m256i_i64[2] = v334.m256i_i64[1];
                                                                        v334.m256i_i32[6] = 3;
                                                                        v215 = (int)(v334.m256i_u64[1] >>> 32);
                                                                        v215 = SBYTE4(v334.m256i_u64[1]);
                                                                        v216 = v334.m256i_i64[1].length;
                                                                        if (v334.m256i_i32[6] >= v216) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v334.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v334.m256i_i64[1], v334.m256i_u32[6], 1, v215);
                                                                        v334.m256i_i64[2] = v334.m256i_i64[1];
                                                                        v334.m256i_i32[6] = 4;
                                                                        v218 = v334.m256i_u64[1] >> 24;
                                                                        v218 = SBYTE3(v334.m256i_u64[1]);
                                                                        v219 = v334.m256i_i64[1].length;
                                                                        if (v334.m256i_i32[6] >= v219) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v334.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v334.m256i_i64[1], v334.m256i_u32[6], 1, v218);
                                                                        v334.m256i_i64[2] = v334.m256i_i64[1];
                                                                        v334.m256i_i32[6] = 5;
                                                                        v221 = v334.m256i_u64[1] >> 16;
                                                                        v221 = SBYTE2(v334.m256i_u64[1]);
                                                                        v222 = v334.m256i_i64[1].length;
                                                                        if (v334.m256i_i32[6] >= v222) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v334.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v334.m256i_i64[1], v334.m256i_u32[6], 1, v221);
                                                                        v334.m256i_i64[2] = v334.m256i_i64[1];
                                                                        v334.m256i_i32[6] = 6;
                                                                        v224 = v334.m256i_u64[1] >> 8;
                                                                        v224 = SBYTE1(v334.m256i_u64[1]);
                                                                        v225 = v334.m256i_i64[1].length;
                                                                        if (v334.m256i_i32[6] >= v225) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v334.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v334.m256i_i64[1], v334.m256i_u32[6], 1, v224);
                                                                        v334.m256i_i64[2] = v334.m256i_i64[1];
                                                                        v334.m256i_i32[6] = 7;
                                                                        v335 = (int)(((int)(v334.m256i_u64[1] >>> 32)) >>> 32);
                                                                        v335 = (byte)v334.m256i_u64[1];
                                                                        v227 = v334.m256i_i64[1].length;
                                                                        if ((v334.m256i_i32[6] >= v227) || (v334.m256i_i32[6] < 0)) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v334.m256i_i64[1], v334.m256i_u32[6], 1, v335);
                                                                        v334.m256i_i64[1] = v332;
                                                                        v334.m256i_i64[2] = v334.m256i_i64[1];
                                                                        if (Cipher.class == 0) {
                                                                            break;
                                                                        }
                                                                        if (self.doFinal == 0) {
                                                                            break;
                                                                        }
                                                                        if (v334.m256i_i64[1] == 0) {
                                                                            // goto LABEL_346;
                                                                        }
                                                                        v334.m256i_i64[1] = v334.m256i_i64[1].doFinal(v334.m256i_u64[2]);
                                                                        if (NativeSupport.hasException()) {
                                                                            break;
                                                                        }
                                                                        v334.m256i_i32[4] = 0;
                                                                        if (v334.m256i_i64[1] == 0) {
                                                                            // goto LABEL_346;
                                                                        }
                                                                        v231 = v334.m256i_i64[1].length;
                                                                        if (v334.m256i_i32[4] >= v231) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v334.m256i_i32[4] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v232 = GetPrimitiveArrayCritical(v334.m256i_i64[1], 0);
                                                                        v334.m256i_i32[2] = *(v232 + v334.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v334.m256i_i64[1], v232, 2);
                                                                        v334.m256i_i64[1] = ((long)v334.m256i_u32[2]) << 56;
                                                                        v334.m256i_i64[2] = v334.m256i_i64[1];
                                                                        v334.m256i_i32[6] = 1;
                                                                        v233 = v334.m256i_i64[1].length;
                                                                        if (v334.m256i_i32[6] >= v233) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v334.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v234 = GetPrimitiveArrayCritical(v334.m256i_i64[1], 0);
                                                                        v334.m256i_i32[4] = *(v234 + v334.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v334.m256i_i64[1], v234, 2);
                                                                        v334.m256i_i64[3] = 2;
                                                                        v334.m256i_i64[1] = ((long)v334.m256i_u8[16]) << 48;
                                                                        v334.m256i_i64[2] = v334.m256i_i64[1];
                                                                        v235 = v334.m256i_i64[1].length;
                                                                        if (v334.m256i_i32[6] >= v235) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v334.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v236 = GetPrimitiveArrayCritical(v334.m256i_i64[1], 0);
                                                                        v334.m256i_i32[4] = *(v236 + v334.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v334.m256i_i64[1], v236, 2);
                                                                        v334.m256i_i64[3] = 3;
                                                                        v334.m256i_i64[1] = ((long)v334.m256i_u8[16]) << 40;
                                                                        v334.m256i_i64[2] = v334.m256i_i64[1];
                                                                        v237 = v334.m256i_i64[1].length;
                                                                        if (v334.m256i_i32[6] >= v237) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v334.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v238 = GetPrimitiveArrayCritical(v334.m256i_i64[1], 0);
                                                                        v334.m256i_i32[4] = *(v238 + v334.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v334.m256i_i64[1], v238, 2);
                                                                        v334.m256i_i64[3] = 4;
                                                                        v334.m256i_i64[1] = ((long)v334.m256i_u8[16]) << 32;
                                                                        v334.m256i_i64[2] = v334.m256i_i64[1];
                                                                        v239 = v334.m256i_i64[1].length;
                                                                        if (v334.m256i_i32[6] >= v239) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v334.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v240 = GetPrimitiveArrayCritical(v334.m256i_i64[1], 0);
                                                                        v334.m256i_i32[4] = *(v240 + v334.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v334.m256i_i64[1], v240, 2);
                                                                        v334.m256i_i64[3] = 5;
                                                                        v334.m256i_i64[1] = (int)(v334.m256i_i32[4] << 24);
                                                                        v334.m256i_i64[2] = v334.m256i_i64[1];
                                                                        v241 = v334.m256i_i64[1].length;
                                                                        if (v334.m256i_i32[6] >= v241) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v334.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v242 = GetPrimitiveArrayCritical(v334.m256i_i64[1], 0);
                                                                        v334.m256i_i32[4] = *(v242 + v334.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v334.m256i_i64[1], v242, 2);
                                                                        v334.m256i_i64[3] = 6;
                                                                        v334.m256i_i64[1] = v334.m256i_u8[16] << 16;
                                                                        v334.m256i_i64[2] = v334.m256i_i64[1];
                                                                        v243 = v334.m256i_i64[1].length;
                                                                        if (v334.m256i_i32[6] >= v243) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v334.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v244 = GetPrimitiveArrayCritical(v334.m256i_i64[1], 0);
                                                                        v334.m256i_i32[4] = *(v244 + v334.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v334.m256i_i64[1], v244, 2);
                                                                        v334.m256i_i64[3] = 7;
                                                                        v334.m256i_i64[1] = (int)(v334.m256i_i16[8] << 8);
                                                                        v334.m256i_i64[2] = v334.m256i_i64[1];
                                                                        v245 = v334.m256i_i64[1].length;
                                                                        if ((v334.m256i_i32[6] >= v245) || (v334.m256i_i32[6] < 0)) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v246 = GetPrimitiveArrayCritical(v334.m256i_i64[1], 0);
                                                                        v334.m256i_i32[4] = *(v246 + v334.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v334.m256i_i64[1], v246, 2);
                                                                        v334.m256i_i64[3] = 255;
                                                                        v334.m256i_i64[1] = v334.m256i_u8[16];
                                                                        *(v334.m256i_u64[1]) = *v334.m256i_i8;
                                                                        v334.m256i_i64[0] = v334.m256i_i64[2];
                                                                        if (((int)v357) < 0xFF) {
                                                                            v254 = v357 + 1;
        }
                                                                        if (v167 == 0) {
                                                                            // goto LABEL_346;
                                                                        }
                                                                        if ((((int)v333) >= v167.length) || (((int)v333) < 0)) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        SetLongArrayRegion(v167, (int)v333, 1, v334.m256i_i64[0]);
                                                                        v332 = v355;
                                                                        v333 = v332;
                                                                        if (((int)v355) >= v332) {
                                                                            JU.e = v167;
                                                                            v271 = new ConcurrentHashMap();
                                                                            if (v271 != 0) {
                                                                                if (v271 == 0) {
                                                                                    // goto LABEL_346;
                                                                                }
                                                                                super.<init>();
                                                                                JU.f = v271;
                                                                                v332 = 27350;
                                                                                v334.m256i_i64[0] = 0x4600C848320EEC2F;
                                                                                v333 = JU.a ^ 0x4600AE14EDABB9E3;
                                                                                if (((int)(NativeSupport.raw(79902, v359))) == 0) {
                                                                                    if (Object.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (lookup == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v277 = Object.lookup();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    // goto LABEL_4;
                                                                                    if (Class.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v279 = new Class[3];
                                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v279[0] = MethodHandles.Lookup.class;
                                                                                    if (String.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v279[1] = String.class;
                                                                                    if (MethodType.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v279[2] = MethodType.class;
                                                                                    if (MethodType.methodType == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v286 = MethodType.methodType();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (self.findStatic == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v277.findStatic();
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
                                                                                    v295 = new Class[2];
                                                                                    v295[0] = Integer.TYPE;
                                                                                    if (Long.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (Long.TYPE == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v295[1] = Long.TYPE;
                                                                                    if (MethodType.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v302 = MethodType.methodType();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (Object.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v304 = new Object[3];
                                                                                    v304[0] = v277;
                                                                                    v304[1] = "n";
                                                                                    v304[2] = v302;
                                                                                    if (InternalUtil.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v359 = InternalUtil.invokeMethodHandle();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (InternalUtil.spreadOf == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v359 = InternalUtil.spreadOf();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v310 = NewGlobalRef(v359);
                                                                                    v359 = sub_46EF4360ED20(env, 79902, v310);
                                                                                }
                                                                                v312 = new Object[2];
                                                                                v316 = Integer.valueOf();
                                                                                v312[0] = v316;
                                                                                v320 = Long.valueOf();
                                                                                v312[1] = v320;
                                                                                v324 = InternalUtil.invokeSpread();
                                                                                v332 = v324.intValue();
                                                                                JU.P = (int)v332;
                                                                            }
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (0 == 255) {
                                                                        } else {
                                                                            v261 = 0 + 1;
                                                                        }
                                                                        v333 = v355;
                                                                        v262 = v355 + 8;
                                                                        v334.m256i_i32[0] = v355 + 8;
                                                                        v181 = v356 + 1;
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
                                        v333 = 32 + v81;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.charAt == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v167 == 0) {
                                            // goto LABEL_346;
                                        }
                                        v332 = v167.charAt(v333);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)v70) == 255) {
                                        } else {
                                            v54 = v70 + 1;
                                        }
                                        v79 = v332 + 1;
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_346:
            // label LABEL_347:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
