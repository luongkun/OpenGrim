package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/ej
public class ej {

    private static Set I; // Ljava/util/Set;
    private static long a; // J
    private static long b; // J
    private static Object[] c; // [Ljava/lang/Object;
    private static String[] d; // [Ljava/lang/String;

    public ej() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef38549ce0  ((La/dw;La/wX;La/sG;)Z)
    // lift confidence: low
    public static boolean D(dw arg0, wX arg1, sG arg2) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v26;
            long v31;
            long v32;
            long v36;
            long v42;
            long v44;
            long v51;
            long v59;
            long v65;
            long v68;
            long v70;
            long v76;
            long v78;
            long v80;
            long v83;
            long v88;
            long v94;
            long v97;
            long v105;
            long v107;
            long v111;
            long v113;
            long v114;
            long v120;
            long v121;
            long v125;
            long v128;
            long v129;
            long v131;
            long v134;
            long v137;
            long v141;
            long v146;
            long v148;
            long v154;
            long v158;
            long v160;
            long v165;
            long v168;
            long v170;
            long v171;
            long v177;
            long v178;
            long v182;
            long v184;
            long v185;
            long v187;
            long v194;
            long v196;
            long v201;
            long v202;
            long v207;
            long v209;
            long v213;
            long v214;
            long v218;
            long v223;
            long v224;
            long v228;
            long v229;
            long v232;
            long v234;
            long v241;
            long v246;
            long v255;
            long v257;
            long v263;
            long v265;
            long v268;
            long v274;
            long v281;
            long v286;
            long v288;
            long v292;

        v11 = ej.a ^ 0x4604AF605D3B;
        if (((int)(NativeSupport.raw(53911, v286))) == 0) {
            v42 = Object.lookup();
            return false;
            v44 = new Class[3];
            v44[0] = MethodHandles.Lookup.class;
            v44[1] = String.class;
            v44[2] = MethodType.class;
            v51 = MethodType.methodType();
            v42.findStatic();
            v59 = new Class[2];
            v65 = GetStaticObjectField(Long.class);
            v59[0] = v65;
            v59[1] = Long.TYPE;
            v68 = MethodType.methodType();
            v70 = new Object[3];
            v70[0] = v42;
            v70[1] = "E";
            v70[2] = v68;
            v286 = InternalUtil.invokeMethodHandle();
            v286 = InternalUtil.spreadOf();
            v76 = NewGlobalRef(v286);
            v286 = sub_46EF4360ED20(a1, 53911, v76);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v288 = (int)(v23.booleanValue());
        if (((int)(NativeSupport.raw(53912, v286))) == 0) {
            v78 = Object.lookup();
            return false;
            v80 = new Class[3];
            v83 = env;
            NativeSupport.raw(a1, v80, 0, MethodHandles.Lookup.class);
            v80[1] = String.class;
            v80[2] = MethodType.class;
            v88 = MethodType.methodType();
            v78.findStatic();
            return false;
            v94 = new Class[3];
            v97 = env;
            NativeSupport.raw(a1, v94, 0, Object.class);
            v94[1] = Long.TYPE;
            v94[2] = Long.TYPE;
            v105 = MethodType.methodType();
            v107 = new Object[3];
            v107[0] = v78;
            v107[1] = "E";
            v107[2] = v105;
            v286 = InternalUtil.invokeMethodHandle();
            v286 = InternalUtil.spreadOf();
            v111 = NewGlobalRef(v286);
            v286 = sub_46EF4360ED20(a1, 53912, v111);
        }
        v26 = new Object[3];
        v26[0] = arg2;
        v31 = Long.valueOf();
        v26[1] = v31;
        v32 = Long.valueOf();
        v26[2] = v32;
        v36 = InternalUtil.invokeSpread();
        if ((v288 != 0) && (v36 == 0)) {
            // goto LABEL_29;
        }
        if (((int)(NativeSupport.raw(53914, v286))) != 0) {
            // label LABEL_87:
            v113 = env;
            v114 = NativeSupport.raw(a1, 3, Object.class, 0, v26);
            v114[0] = v36;
            v120 = Long.valueOf();
            v114[1] = v120;
            v121 = Long.valueOf();
            v114[2] = v121;
            v125 = InternalUtil.invokeSpread();
            v288 = (int)(v125.booleanValue());
            if ((v288 == 0) || (((int)v288) == 0)) {
                return false;
            }
            // label LABEL_29:
            v288 = ej.y(arg0);
            return false;
            // goto LABEL_106;
            // goto LABEL_133;
        }
        // label LABEL_106:
        v129 = NativeSupport.exceptionOccurred();
        // goto LABEL_134;
        v113 = env;
        if (Class.class == 0) {
            // goto LABEL_133;
        }
        v131 = NativeSupport.raw(a1, 3, Class.class, 0);
        v113 = env;
        // label LABEL_133:
        v129 = NativeSupport.raw(a1);
        // goto LABEL_134;
        NativeSupport.raw(a1, MethodType.methodType, 2, v134);
        if (methodType == 0) {
            // goto LABEL_106;
        }
        v137 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        if (ej.class == 0) {
            // goto LABEL_106;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_106;
        }
        v141 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, "a");
            v128.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_106;
            }
            if (Boolean.class == 0) {
                // goto LABEL_106;
            }
            v146 = env;
            v292 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v113 = env;
            if (Class.class == 0) {
                // goto LABEL_133;
            }
            v148 = NativeSupport.raw(a1, 3, Class.class, 0);
            v113 = env;
            if (Object.class == 0) {
                // goto LABEL_133;
            }
            NativeSupport.raw(a1, v148, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_106;
            }
            v146 = env;
            v154 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v148[1] = v154;
            v148[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_106;
            }
            v158 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_106;
            }
            v113 = env;
            v160 = NativeSupport.raw(a1, 3, Object.class, 0, v148, v137);
            v160[0] = v128;
            v160[1] = "E";
            v160[2] = v158;
            v286 = InternalUtil.invokeMethodHandle();
            v286 = InternalUtil.spreadOf();
            v165 = NewGlobalRef(v286);
            v286 = sub_46EF4360ED20(a1, 53914, v165);
            // goto LABEL_87;
            // goto LABEL_106;
            // goto LABEL_133;
            v129 = NativeSupport.raw(a1);
        } else {
            v129 = NativeSupport.raw(a1);
        }
        // label LABEL_134:
        v168 = env;
        if (Pl.class == 0) {
            // goto LABEL_189;
        }
        if ((NativeSupport.raw(a1, v129, Pl.class)) == 0) {
            // goto LABEL_190;
        }
        if (((int)(NativeSupport.raw(53915, v286))) != 0) {
            // label LABEL_137:
            v170 = env;
            v171 = NativeSupport.raw(a1, 3, Object.class, 0);
            v171[0] = v129;
            if (Long.class == 0) {
                // goto LABEL_153;
            }
            if (Long.class == 0) {
                // goto LABEL_153;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_153;
            }
            v177 = Long.valueOf();
            v171[1] = v177;
            if (NativeSupport.hasException()) {
                // goto LABEL_153;
            }
            v178 = Long.valueOf();
            v171[2] = v178;
            if (NativeSupport.hasException()) {
                // goto LABEL_153;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_153;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_153;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_153;
            }
            v182 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_153;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_153;
            }
            if (v182 != 0) {
                Throw();
                // label LABEL_153:
                v185 = NativeSupport.exceptionOccurred();
                // goto LABEL_174;
            }
            v265 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_153;
            v185 = NativeSupport.raw(a1);
            // label LABEL_174:
            v168 = env;
            if ((NativeSupport.raw(a1, v185, Pl.class)) != 0) {
                // goto LABEL_177;
            }
            // label LABEL_190:
            v229 = env;
            // goto LABEL_191;
            // label LABEL_189:
            NativeSupport.raw(a1);
            // goto LABEL_190;
            // label LABEL_173:
            v185 = NativeSupport.raw(a1);
            // goto LABEL_174;
        }
        if (Object.class == 0) {
            // goto LABEL_153;
        }
        if (lookup == 0) {
            // goto LABEL_153;
        }
        v184 = Object.lookup();
        // goto LABEL_153;
        v170 = env;
        if (Class.class == 0) {
            // goto LABEL_173;
        }
        v187 = NativeSupport.raw(a1, 3, Class.class, 0);
        v170 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_173;
        }
        NativeSupport.raw(a1, v187, 0, MethodHandles.Lookup.class);
        v170 = env;
        if (String.class == 0) {
            // goto LABEL_173;
        }
        NativeSupport.raw(a1, v187, 1, String.class);
        v170 = env;
        if (MethodType.class == 0) {
            // goto LABEL_173;
        }
        NativeSupport.raw(a1, v187, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_153;
        }
        v194 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_153;
        }
        // goto LABEL_153;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_153;
        }
        v196 = env;
        if (self.findStatic == 0) {
            v185 = NativeSupport.raw(a1);
            // goto LABEL_174;
        }
        v281 = NativeSupport.raw(a1, "a");
        v184.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_153;
        }
        if (Pl.class == 0) {
            NativeSupport.exceptionOccurred();
            // goto LABEL_190;
        }
        v201 = env;
        if (Class.class == 0) {
            // goto LABEL_238;
        }
        v202 = NativeSupport.raw(a1, 3, Class.class, 0, v281, v194);
        v201 = env;
        if (Object.class == 0) {
            // goto LABEL_238;
        }
        NativeSupport.raw(a1, v202, 0, Object.class);
        v207 = env;
        if (Long.TYPE == 0) {
            v214 = NativeSupport.raw(a1);
            // goto LABEL_239;
        }
        v209 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v202[1] = v209;
        v202[2] = Long.TYPE;
        v213 = MethodType.methodType();
        v201 = env;
        v268 = NativeSupport.raw(a1, 3, Object.class, 0, v202);
        v268[0] = v184;
        v268[1] = "E";
        v268[2] = v213;
        v286 = InternalUtil.invokeMethodHandle();
        v286 = InternalUtil.spreadOf();
        v274 = NewGlobalRef(v286);
        v286 = sub_46EF4360ED20(a1, 53915, v274);
        // goto LABEL_137;
        // goto LABEL_172;
        // label LABEL_238:
        v214 = NativeSupport.raw(a1);
        // goto LABEL_239;
        // label LABEL_172:
        v214 = NativeSupport.exceptionOccurred();
        // label LABEL_239:
        if ((v214 instanceof Pl) == 0) {
            v229 = env;
            // goto LABEL_191;
        }
        // label LABEL_177:
        if (((int)(NativeSupport.raw(53916, v286))) == 0) {
            v232 = Object.lookup();
            return false;
            v234 = new Class[3];
            v234[0] = MethodHandles.Lookup.class;
            v234[1] = String.class;
            v234[2] = MethodType.class;
            v241 = MethodType.methodType();
            return false;
            v232.findStatic();
            return false;
            v246 = new Class[3];
            v246[0] = Object.class;
            v246[1] = Long.TYPE;
            v246[2] = Long.TYPE;
            v255 = MethodType.methodType();
            v257 = new Object[3];
            v257[0] = v232;
            v257[1] = "E";
            v257[2] = v255;
            v286 = InternalUtil.invokeMethodHandle();
            v286 = InternalUtil.spreadOf();
            v263 = NewGlobalRef(v286);
            v286 = sub_46EF4360ED20(a1, 53916, v263);
        }
        v218 = new Object[3];
        v218[0] = v214;
        v223 = Long.valueOf();
        v218[1] = v223;
        v224 = Long.valueOf();
        v218[2] = v224;
        v228 = InternalUtil.invokeSpread();
        if (v228 != 0) {
            v229 = env;
            // label LABEL_191:
            NativeSupport.raw(a1);
            return false;
        }
    }

    // native EA: 0x46ef3854cdd0  ((La/dw;La/wX;)Z)
    // lift confidence: low
    private static boolean y(dw arg0, wX arg1) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            int v27;
            int v33;
            int v34;
            int v35;
            int v41;
            long v43;
            long v45;
            long v52;
            long v60;
            long v69;
            long v71;
            long v77;
            long v79;
            long v84;
            long v85;
            long v89;
            long v92;
            long v94;
            long v101;
            long v109;
            long v118;
            long v120;
            long v124;
            long v126;
            long v131;
            long v132;
            long v136;
            long v139;
            long v141;
            long v148;
            long v156;
            long v165;
            long v167;
            long v171;
            long v173;
            long v178;
            long v179;
            long v183;
            long v186;
            long v188;
            long v195;
            long v199;
            long v216;
            long v218;
            long v222;
            long v224;
            long v229;
            long v231;
            long v232;
            long v237;
            long v238;
            long v242;
            long v244;
            long v246;
            long v253;
            long v258;
            long v267;
            long v269;
            long v273;
            long v275;
            long v280;
            long v281;
            long v285;
            long v290;
            int v292;
            long v295;
            long v297;
            long v304;
            long v312;
            long v318;
            long v321;
            long v323;
            long v329;
            long v330;
            long v332;
            long v335;
            long v339;
            long v340;
            long v346;
            long v347;
            long v351;
            byte v352;
            long v354;
            long v355;
            long v357;
            long v364;
            long v366;
            long v372;
            long v373;
            long v378;
            long v380;
            long v383;
            long v384;
            long v386;
            long v388;
            long v393;
            long v394;
            long v398;
            long v400;
            long v402;
            long v409;
            long v414;
            long v423;
            long v425;
            long v431;
            long v434;
            long v436;
            long v442;
            long v450;
            long v458;
            long v459;
            long v460;
            long v461;
            long v462;
            long v466;
            long v467;

        if (ej.class == 0) {
            // goto LABEL_4;
        }
        if (ej.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v10 = ej.a ^ 0x2EB7C0F0A7D2;
        if (((int)(NativeSupport.raw(53918, v458))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v295 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v297 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v297[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v297[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v297[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v304 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v295.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Boolean.class == 0) {
                // goto LABEL_4;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v312 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v318 = GetStaticObjectField(Long.class);
            v312[0] = v318;
            v312[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v321 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v323 = new Object[3];
            v323[0] = v295;
            v323[1] = "E";
            v323[2] = v321;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v458 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v458 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v329 = NewGlobalRef(v458);
            v458 = sub_46EF4360ED20(a1, 53918, v329);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v12 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v17 = Long.valueOf();
        v12[0] = v17;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v18 = Long.valueOf();
        v12[1] = v18;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v22 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Boolean.class == 0) {
            // goto LABEL_4;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_4;
        }
        v459 = (int)(v22.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v466 = v459;
        v459 = -1;
        v460 = 4;
        while (1) {
            if (ej.class == 0) {
                // goto LABEL_4;
            }
            if (ej.b == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v460 = v466;
            if (((int)v466) == 0) {
                // goto LABEL_284;
            }
            v460 = 4;
            if (((int)ej.b) <= 4) {
                break;
            }
            // label LABEL_26:
            v459 = v466;
            v33 = 0 + 1;
            if ((0 + 1) >= 0x100) {
            }
            v459 = (-1) + 1;
            v460 = 4;
            v27 = (-1) + 1;
            if ((-1) == 4) {
                v459 = 0;
                // label LABEL_284:
                if (0 != 0) {
                    PopLocalFrame(0);
                }
                return false;
            }
        }
        while (1) {
            v459 = v466;
            if (ej.class == 0) {
                // goto LABEL_4;
            }
            if (ej.b == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v460 = 4;
            if (((int)ej.b) <= 4) {
                break;
            }
            // label LABEL_36:
            v459 = v466;
            v34 = 0 + 1;
            if ((0 + 1) >= 0x100) {
            }
            v459 = v459 + 1;
            v460 = 4;
            v35 = v459 + 1;
            if (v459 == 4) {
                // goto LABEL_26;
            }
        }
        while (1) {
            if (((int)(NativeSupport.raw(53919, v458))) == 0) {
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
                // goto LABEL_4;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_4;
                }
                v43.findStatic();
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
                v60 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v60[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v60[1] = Long.TYPE;
                v60[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v69 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v71 = new Object[3];
                v71[0] = v43;
                v71[1] = "\u00f8";
                v71[2] = v69;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v458 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v458 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v77 = NewGlobalRef(v458);
                v458 = sub_46EF4360ED20(a1, 53919, v77);
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v79 = new Object[3];
            v79[0] = arg1;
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
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (self.intValue == 0) {
                // goto LABEL_4;
            }
            v460 = v89.intValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v460 = v459 + v460;
            if (((int)(NativeSupport.raw(53920, v458))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v92 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v94 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v94[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v94[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v94[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v101 = MethodType.methodType();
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
                v467 = v92.findStatic();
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
                v109 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v109[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v109[1] = Long.TYPE;
                v109[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v118 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v120 = new Object[3];
                v120[0] = v92;
                v120[1] = "\u00f8";
                v120[2] = v118;
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v458 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v458 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v124 = NewGlobalRef(v458);
                v458 = sub_46EF4360ED20(a1, 53920, v124);
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v126 = new Object[3];
            v126[0] = arg1;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v131 = Long.valueOf();
            v126[1] = v131;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v132 = Long.valueOf();
            v126[2] = v132;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v136 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (self.intValue == 0) {
                // goto LABEL_4;
            }
            v461 = v136.intValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v461 = (-1) + v461;
            if (((int)(NativeSupport.raw(53921, v458))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v139 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v141 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v141[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v141[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v141[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v148 = MethodType.methodType();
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
                v467 = v139.findStatic();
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
                v156 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v156[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v156[1] = Long.TYPE;
                v156[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v165 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v167 = new Object[3];
                v167[0] = v139;
                v167[1] = "\u00f8";
                v167[2] = v165;
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v458 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v458 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v171 = NewGlobalRef(v458);
                v458 = sub_46EF4360ED20(a1, 53921, v171);
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v173 = new Object[3];
            v173[0] = arg1;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v178 = Long.valueOf();
            v173[1] = v178;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v179 = Long.valueOf();
            v173[2] = v179;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v183 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (self.intValue == 0) {
                // goto LABEL_4;
            }
            v462 = v183.intValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v462 = v459 + v462;
            if (((int)(NativeSupport.raw(53922, v458))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v186 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v188 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v188[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v188[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v188[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v195 = MethodType.methodType();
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
                v467 = v186.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v199 = new Class[6];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v199[0] = Object.class;
                if (Integer.class == 0) {
                    // goto LABEL_4;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_4;
                }
                v199[1] = Integer.TYPE;
                v199[2] = Integer.TYPE;
                v199[3] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v199[4] = Long.TYPE;
                v199[5] = Long.TYPE;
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
                v218[0] = v186;
                v218[1] = "\u00f8";
                v218[2] = v216;
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v458 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v458 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v222 = NewGlobalRef(v458);
                v458 = sub_46EF4360ED20(a1, 53922, v222);
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v224 = new Object[6];
            v224[0] = arg0;
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_4;
            }
            v229 = Integer.valueOf();
            v224[1] = v229;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v231 = Integer.valueOf();
            v224[2] = v231;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v232 = Integer.valueOf();
            v224[3] = v232;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v237 = Long.valueOf();
            v224[4] = v237;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v238 = Long.valueOf();
            v224[5] = v238;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v242 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(53923, v458))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v244 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v246 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v246[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v246[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v246[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v253 = MethodType.methodType();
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
                v467 = v244.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v258 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v258[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v258[1] = Long.TYPE;
                v258[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v267 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v269 = new Object[3];
                v269[0] = v244;
                v269[1] = "\u00f8";
                v269[2] = v267;
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v458 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v458 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v273 = NewGlobalRef(v458);
                v458 = sub_46EF4360ED20(a1, 53923, v273);
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v275 = new Object[3];
            v275[0] = v242;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v280 = Long.valueOf();
            v275[1] = v280;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v281 = Long.valueOf();
            v275[2] = v281;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v285 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v459 = v466;
            if (ej.class == 0) {
                v330 = NativeSupport.exceptionOccurred();
                v332 = env;
                if ((NativeSupport.raw(a1, v330, Pl.class)) != 0) {
                    // goto LABEL_297;
                }
                if ((v330 instanceof Pl) != 0) {
                    // goto LABEL_344;
                }
                // goto LABEL_386;
                // goto LABEL_311;
            }
            if (ej.class == 0) {
                // goto LABEL_293;
            }
            v290 = env;
            if (ej.I == 0) {
                // goto LABEL_294;
            }
            v459 = NativeSupport.raw(a1, ej.class, ej.I);
            if (NativeSupport.hasException()) {
                // goto LABEL_293;
            }
            if (Set.class == 0) {
                // goto LABEL_293;
            }
            if (self.contains == 0) {
                // goto LABEL_293;
            }
            if (v459 == 0) {
                break;
            }
            v459 = v459.contains(v285);
            if (NativeSupport.hasException()) {
                // goto LABEL_293;
            }
            if (((int)v459) != 0) {
                v459 = 1;
                if (0 != 0) {
                    PopLocalFrame(0);
                }
                return false;
            }
            v459 = v466;
            if (0 >= 0xFF) {
            } else {
                v292 = 0 + 1;
            }
            v459 = v459 + 1;
            v460 = 4;
            v41 = v459 + 1;
            if (v459 == 4) {
                // goto LABEL_36;
            }
        }
        v290 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_293:
            v335 = NativeSupport.exceptionOccurred();
        } else {
            // label LABEL_294:
            v335 = NativeSupport.raw(a1);
        }
        v332 = env;
        if (Pl.class == 0) {
            // label LABEL_311:
            NativeSupport.raw(a1);
            // label LABEL_312:
            // goto LABEL_386;
        }
        if ((NativeSupport.raw(a1, v335, Pl.class)) == 0) {
            v352 = v335 instanceof Pl;
            // goto LABEL_343;
        }
        // label LABEL_297:
        if (((int)(NativeSupport.raw(53925, v458))) != 0) {
            // goto LABEL_298;
        }
        if (Object.class == 0) {
            // goto LABEL_317;
        }
        if (lookup == 0) {
            // goto LABEL_317;
        }
        v354 = Object.lookup();
        // goto LABEL_317;
        v339 = env;
        if (Class.class == 0) {
            // goto LABEL_340;
        }
        v357 = NativeSupport.raw(a1, 3, Class.class, 0);
        v339 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_340;
        }
        NativeSupport.raw(a1, v357, 0, MethodHandles.Lookup.class);
        v339 = env;
        if (String.class == 0) {
            // goto LABEL_340;
        }
        NativeSupport.raw(a1, v357, 1, String.class);
        v339 = env;
        if (MethodType.class == 0) {
            // goto LABEL_340;
        }
        NativeSupport.raw(a1, v357, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_317;
        }
        v364 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_317;
        }
        // goto LABEL_317;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_317;
        }
        v366 = env;
        if (self.findStatic == 0) {
            v355 = NativeSupport.raw(a1);
            // goto LABEL_341;
        }
        v450 = NativeSupport.raw(a1, "a");
        v354.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_317;
        }
        if (Pl.class == 0) {
            v330 = NativeSupport.exceptionOccurred();
            // goto LABEL_312;
        }
        v372 = env;
        if (Class.class == 0) {
            // goto LABEL_402;
        }
        v373 = NativeSupport.raw(a1, 3, Class.class, 0, v450, v364, MethodHandles.Lookup.class);
        v372 = env;
        if (Object.class == 0) {
            // goto LABEL_402;
        }
        NativeSupport.raw(a1, v373, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_339;
        }
        v378 = env;
        if (Long.TYPE != 0) {
            v380 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v373[1] = v380;
            v373[2] = Long.TYPE;
            // label LABEL_339:
            // goto LABEL_403;
            v372 = env;
            v436 = NativeSupport.raw(a1, 3, Object.class, 0, v373);
            v436[0] = v354;
            v436[1] = "E";
            v436[2] = v383;
            if (InternalUtil.class == 0) {
                // goto LABEL_339;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_339;
            }
            v458 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_339;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_339;
            }
            v458 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_339;
            }
            v442 = NewGlobalRef(v458);
            v458 = sub_46EF4360ED20(a1, 53925, v442);
            // label LABEL_298:
            v339 = env;
            v340 = NativeSupport.raw(a1, 3, Object.class, 0, v275);
            v340[0] = v335;
            v346 = Long.valueOf();
            v340[1] = v346;
            v347 = Long.valueOf();
            v340[2] = v347;
            v351 = InternalUtil.invokeSpread();
            if (v351 != 0) {
                Throw();
                // goto LABEL_317;
            }
            v434 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_317;
            v355 = NativeSupport.raw(a1);
            // label LABEL_341:
            v386 = env;
            if (Pl.class != 0) {
                v352 = NativeSupport.raw(a1, v355, Pl.class);
                // label LABEL_343:
                if (v352 != 0) {
                    // label LABEL_344:
                    // goto LABEL_345;
                }
            } else {
                NativeSupport.raw(a1);
            }
            // label LABEL_386:
            Throw(v355);
            // goto LABEL_4;
            // label LABEL_317:
            v355 = NativeSupport.exceptionOccurred();
            // goto LABEL_341;
            // label LABEL_340:
            v355 = NativeSupport.raw(a1);
            // goto LABEL_341;
            // label LABEL_402:
            v384 = NativeSupport.raw(a1);
        } else {
            v384 = NativeSupport.raw(a1);
        }
        // label LABEL_403:
        if ((v384 instanceof Pl) != 0) {
            // label LABEL_345:
            if (((int)(NativeSupport.raw(53926, v458))) != 0) {
                // label LABEL_346:
                v388 = new Object[3];
                v388[0] = v384;
                v393 = Long.valueOf();
                v388[1] = v393;
                v394 = Long.valueOf();
                v388[2] = v394;
                v398 = InternalUtil.invokeSpread();
                if (v398 != 0) {
                    Throw();
        }
            } else {
                v400 = Object.lookup();
                v402 = new Class[3];
                v402[0] = MethodHandles.Lookup.class;
                v402[1] = String.class;
                v402[2] = MethodType.class;
                v409 = MethodType.methodType();
                v400.findStatic();
                v414 = new Class[3];
                v414[0] = Object.class;
                v414[1] = Long.TYPE;
                v414[2] = Long.TYPE;
                v423 = MethodType.methodType();
                v425 = new Object[3];
                v425[0] = v400;
                v425[1] = "E";
                v425[2] = v423;
                v458 = InternalUtil.invokeMethodHandle();
                v458 = InternalUtil.spreadOf();
                v431 = NewGlobalRef(v458);
                v458 = sub_46EF4360ED20(a1, 53926, v431);
                // goto LABEL_346;
            }
        } else {
            Throw(v384);
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef38552080  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef38552090  ((JJ)I)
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
        if (ej.class == 0) {
            // goto LABEL_138;
        }
        if (ej.d == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (ej.d == 0) {
            // goto LABEL_135;
        }
        if (v6 >= ej.d.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (ej.d[0] != 0) {
            // goto LABEL_7;
        }
        if (ej.class == 0) {
            // goto LABEL_138;
        }
        if (ej.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (ej.c == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= ej.c.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((ej.c[0] != 0) && ((ej.c[0] instanceof String) != 0)) {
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
                    v62 = ((-40) + ((v5 >> 35) & 0x7F)) + ((((-40) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = ej.c[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (ej.c[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = ej.c[0].toCharArray();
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
                        if (ej.class == 0) {
                            break;
                        }
                        if (ej.d == 0) {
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
                        if (ej.d == 0) {
                            // goto LABEL_135;
                        }
                        ej.d[(int)v6] = v50;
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

    // native EA: 0x46ef385530b0  (()V)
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
            long v150;
            long v151;
            long v152;
            long v153;
            long v154;
            long v155;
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
            Object[] v224 = new Object[4];
            Object[] v226 = new Object[4];
            Object[] v228 = new Object[5];
            Object[] v231 = new Object[5];
            Object[] v234 = new Object[5];
            Object[] v237 = new Object[8];
            Object[] v240 = new Object[8];
            Object[] v243 = new Object[8];
            Object[] v246 = new Object[4];
            Object[] v247 = new Object[4];
            Object[] v248 = new Object[6];
            Object[] v249 = new Object[6];
            Object[] v250 = new Object[6];
            Object[] v251 = new Object[6];
            Object[] v252 = new Object[6];
            Object[] v253 = new Object[6];
            Object[] v254 = new Object[6];
            Object[] v255 = new Object[6];
            Object[] v256 = new Object[6];
            Object[] v257 = new Object[6];
            Object[] v258 = new Object[6];
            Object[] v259 = new Object[19];

        if (((int)(NativeSupport.raw(53927, v180))) != 0) {
            if (ej.c != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x2700520055001E);
            v180 = v35.intern();
            v37 = NewGlobalRef(v180);
            v180 = sub_46EF4360ED20(env, 53927, v37);
            if (ej.c != 0) {
                // label LABEL_7:
                ej.c[0] = v180;
                if (((int)(NativeSupport.raw(53928, v179))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v39 = NativeSupport.newString(&0x240025003E0004);
                    v179 = v39.intern();
                    v41 = NewGlobalRef(v179);
                    v179 = sub_46EF4360ED20(env, 53928, v41);
                }
                ej.c[1] = v179;
                if (((int)(NativeSupport.raw(53929, v178))) != 0) {
                } else {
                    __rdtsc();
                    v42 = NativeSupport.newString(&0x6100590076005D);
                    v178 = v42.intern();
                    v44 = NewGlobalRef(v178);
                    v178 = sub_46EF4360ED20(env, 53929, v44);
                }
                ej.c[2] = v178;
                if (((int)(NativeSupport.raw(53930, v177))) != 0) {
                } else {
                    __rdtsc();
                    v45 = NativeSupport.newString(&0x51002100220044);
                    v177 = v45.intern();
                    v47 = NewGlobalRef(v177);
                    v177 = sub_46EF4360ED20(env, 53930, v47);
                }
                ej.c[3] = v177;
                if (((int)(NativeSupport.raw(53931, v176))) != 0) {
                } else {
                    __rdtsc();
                    v48 = NativeSupport.newString(&0x1D0046000A002B);
                    v176 = v48.intern();
                    v50 = NewGlobalRef(v176);
                    v176 = sub_46EF4360ED20(env, 53931, v50);
                }
                ej.c[4] = v176;
                ej.c[5] = Integer.TYPE;
                if (((int)(NativeSupport.raw(53932, v175))) != 0) {
                    if (ej.d != 0) {
                        // goto LABEL_29;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v51 = NativeSupport.newString(stack);
                    v175 = v51.intern();
                    v53 = NewGlobalRef(v175);
                    v175 = sub_46EF4360ED20(env, 53932, v53);
                    if (ej.d != 0) {
                        // label LABEL_29:
                        ej.d[5] = v175;
                        if (((int)(NativeSupport.raw(53934, v174))) != 0) {
                        } else {
                            __rdtsc();
                            v54 = NativeSupport.newString(&0x6F00510075003C);
                            v174 = v54.intern();
                            v56 = NewGlobalRef(v174);
                            v174 = sub_46EF4360ED20(env, 53934, v56);
                        }
                        ej.c[6] = v174;
                        ej.c[7] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(53935, v173))) != 0) {
                            if (ej.d != 0) {
                                // goto LABEL_42;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v57 = NativeSupport.newString(stack);
                            v173 = v57.intern();
                            v59 = NewGlobalRef(v173);
                            v173 = sub_46EF4360ED20(env, 53935, v59);
                            if (ej.d != 0) {
                                // label LABEL_42:
                                ej.d[7] = v173;
                                if (((int)(NativeSupport.raw(53937, v172))) != 0) {
                                } else {
                                    __rdtsc();
                                    v60 = NativeSupport.newString(&0x2200500043002D);
                                    v172 = v60.intern();
                                    v62 = NewGlobalRef(v172);
                                    v172 = sub_46EF4360ED20(env, 53937, v62);
                                }
                                ej.c[8] = v172;
                                if (((int)(NativeSupport.raw(53938, v171))) != 0) {
                                } else {
                                    __rdtsc();
                                    v63 = NativeSupport.newString(&0x20006000310009);
                                    v171 = v63.intern();
                                    v65 = NewGlobalRef(v171);
                                    v171 = sub_46EF4360ED20(env, 53938, v65);
                                }
                                ej.c[9] = v171;
                                if (((int)(NativeSupport.raw(53939, v170))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v66 = NativeSupport.newString(stack);
                                    v170 = v66.intern();
                                    v68 = NewGlobalRef(v170);
                                    v170 = sub_46EF4360ED20(env, 53939, v68);
                                }
                                ej.c[10] = v170;
                                if (((int)(NativeSupport.raw(53941, v169))) != 0) {
                                } else {
                                    __rdtsc();
                                    v69 = NativeSupport.newString(&0x5C0054003A0013);
                                    v169 = v69.intern();
                                    v71 = NewGlobalRef(v169);
                                    v169 = sub_46EF4360ED20(env, 53941, v71);
                                }
                                ej.c[11] = v169;
                                if (((int)(NativeSupport.raw(53942, v168))) != 0) {
                                } else {
                                    __rdtsc();
                                    v72 = NativeSupport.newString(&0x64002E003E003E);
                                    v168 = v72.intern();
                                    v74 = NewGlobalRef(v168);
                                    v168 = sub_46EF4360ED20(env, 53942, v74);
                                }
                                ej.c[12] = v168;
                                if (((int)(NativeSupport.raw(53943, v167))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v75 = NativeSupport.newString(stack);
                                    v167 = v75.intern();
                                    v77 = NewGlobalRef(v167);
                                    v167 = sub_46EF4360ED20(env, 53943, v77);
                                }
                                ej.c[13] = v167;
                                if (((int)(NativeSupport.raw(53945, v166))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v78 = NativeSupport.newString(stack);
                                    v166 = v78.intern();
                                    v80 = NewGlobalRef(v166);
                                    v166 = sub_46EF4360ED20(env, 53945, v80);
                                }
                                ej.c[14] = v166;
                                if (((int)(NativeSupport.raw(53946, v165))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v81 = NativeSupport.newString(stack);
                                    v165 = v81.intern();
                                    v83 = NewGlobalRef(v165);
                                    v165 = sub_46EF4360ED20(env, 53946, v83);
                                }
                                ej.c[15] = v165;
                                if (((int)(NativeSupport.raw(53948, v164))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v85 = NativeSupport.newString(stack);
                                    v164 = v85.intern();
                                    v87 = NewGlobalRef(v164);
                                    v164 = sub_46EF4360ED20(env, 53948, v87);
                                }
                                ej.c[16] = v164;
                                if (((int)(NativeSupport.raw(53950, v163))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v89 = NativeSupport.newString(stack);
                                    v163 = v89.intern();
                                    v91 = NewGlobalRef(v163);
                                    v163 = sub_46EF4360ED20(env, 53950, v91);
                                }
                                ej.c[17] = v163;
                                if (((int)(NativeSupport.raw(53951, v162))) != 0) {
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
                                    v93 = NativeSupport.newString(stack);
                                    v162 = v93.intern();
                                    v95 = NewGlobalRef(v162);
                                    v162 = sub_46EF4360ED20(env, 53951, v95);
                                }
                                ej.c[18] = v162;
                                if (((int)(NativeSupport.raw(53954, v161))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v97 = NativeSupport.newString(stack);
                                    v161 = v97.intern();
                                    v99 = NewGlobalRef(v161);
                                    v161 = sub_46EF4360ED20(env, 53954, v99);
                                }
                                ej.c[19] = v161;
                                if (((int)(NativeSupport.raw(53955, v160))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v101 = NativeSupport.newString(stack);
                                    v160 = v101.intern();
                                    v103 = NewGlobalRef(v160);
                                    v160 = sub_46EF4360ED20(env, 53955, v103);
                                }
                                ej.c[20] = v160;
                                if (((int)(NativeSupport.raw(53956, v159))) != 0) {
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
                                    v105 = NativeSupport.newString(stack);
                                    v159 = v105.intern();
                                    v107 = NewGlobalRef(v159);
                                    v159 = sub_46EF4360ED20(env, 53956, v107);
                                }
                                ej.c[21] = v159;
                                if (((int)(NativeSupport.raw(53957, v158))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v109 = NativeSupport.newString(stack);
                                    v158 = v109.intern();
                                    v111 = NewGlobalRef(v158);
                                    v158 = sub_46EF4360ED20(env, 53957, v111);
                                }
                                ej.c[22] = v158;
                                if (((int)(NativeSupport.raw(53958, v157))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v113 = NativeSupport.newString(stack);
                                    v157 = v113.intern();
                                    v115 = NewGlobalRef(v157);
                                    v157 = sub_46EF4360ED20(env, 53958, v115);
                                }
                                ej.c[23] = v157;
                                if (((int)(NativeSupport.raw(53959, v156))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v117 = NativeSupport.newString(stack);
                                    v156 = v117.intern();
                                    v119 = NewGlobalRef(v156);
                                    v156 = sub_46EF4360ED20(env, 53959, v119);
                                }
                                ej.c[24] = v156;
                                if (((int)(NativeSupport.raw(53960, v155))) != 0) {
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
                                    v121 = NativeSupport.newString(stack);
                                    v155 = v121.intern();
                                    v123 = NewGlobalRef(v155);
                                    v155 = sub_46EF4360ED20(env, 53960, v123);
                                }
                                ej.c[25] = v155;
                                if (((int)(NativeSupport.raw(53961, v154))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v125 = NativeSupport.newString(stack);
                                    v154 = v125.intern();
                                    v127 = NewGlobalRef(v154);
                                    v154 = sub_46EF4360ED20(env, 53961, v127);
                                }
                                ej.c[26] = v154;
                                if (((int)(NativeSupport.raw(53962, v153))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v129 = NativeSupport.newString(stack);
                                    v153 = v129.intern();
                                    v131 = NewGlobalRef(v153);
                                    v153 = sub_46EF4360ED20(env, 53962, v131);
                                }
                                ej.c[27] = v153;
                                if (((int)(NativeSupport.raw(53963, v152))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v133 = NativeSupport.newString(stack);
                                    v152 = v133.intern();
                                    v135 = NewGlobalRef(v152);
                                    v152 = sub_46EF4360ED20(env, 53963, v135);
                                }
                                ej.c[28] = v152;
                                if (((int)(NativeSupport.raw(53965, v151))) != 0) {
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
                                    v137 = NativeSupport.newString(stack);
                                    v151 = v137.intern();
                                    v139 = NewGlobalRef(v151);
                                    v151 = sub_46EF4360ED20(env, 53965, v139);
                                }
                                ej.c[29] = v151;
                                if (((int)(NativeSupport.raw(53966, v150))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v141 = NativeSupport.newString(stack);
                                    v150 = v141.intern();
                                    v143 = NewGlobalRef(v150);
                                    v150 = sub_46EF4360ED20(env, 53966, v143);
                                }
                                ej.c[30] = v150;
                                if (((int)(NativeSupport.raw(53967, v149))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v145 = NativeSupport.newString(stack);
                                    v149 = v145.intern();
                                    v147 = NewGlobalRef(v149);
                                    v149 = sub_46EF4360ED20(env, 53967, v147);
                                }
                                ej.c[31] = v149;
                                return;
                            }
                        }
                    }
                }
                // label LABEL_71:
                return;
            }
        }
        // goto LABEL_71;
    }

    // native EA: 0x46ef385565e0  ((JJ)Ljava/lang/Class;)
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

        v53 = ej.a(arg0);
        v54 = v53;
        if (ej.c == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= ej.c.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((ej.c[0] == 0) || (v15 = ej.c[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((ej.c[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (ej.class == 0) {
            // goto LABEL_41;
        }
        if (ej.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (ej.d == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, ej.class, ej.d);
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
        if (ej.class == 0) {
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
        if (ej.class == 0) {
            // goto LABEL_41;
        }
        if (ej.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, ej.class, ej.c);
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

    // native EA: 0x46ef38556dc0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef38557240  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (ej.class == 0) {
            // goto LABEL_4;
        }
        if (ej.a == 0) {
            // goto LABEL_4;
        }
        v30 = ej.a(arg0);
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
                if (ej.class == 0) {
                    // goto LABEL_4;
                }
                if (ej.b == 0) {
                    // goto LABEL_4;
                }
                v30 = ej.b(v30);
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

    // native EA: 0x46ef38557620  ((JJ)Ljava/lang/reflect/Field;)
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

        if (ej.class == 0) {
            // goto LABEL_4;
        }
        if (ej.a == 0) {
            // goto LABEL_4;
        }
        v150 = ej.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ej.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (ej.c == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= ej.c.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (ej.c[0] != 0) {
            v16 = ej.c[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (ej.d == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (ej.d == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < ej.d.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (ej.d[0] != 0) {
                        v150 = ej.d[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (ej.d[0] != 0) {
                            v150 = ej.d[0].substring(v151);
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
                            if (ej.class == 0) {
                                // goto LABEL_4;
                            }
                            if (ej.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = ej.b(v150);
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
                            if (ej.d[0] != 0) {
                                v150 = ej.d[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (ej.d[0] != 0) {
                                    v150 = ej.d[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (ej.d[0] != 0) {
                                        v150 = ej.d[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = ej.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (ej.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = ej.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (ej.c == 0) {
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
                                                if (ej.c == 0) {
                                                    // goto LABEL_182;
                                                }
                                                ej.c[(int)v151] = v124;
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
                                                        if (ej.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (ej.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = ej.b(v150);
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
                                            if (ej.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = ej.d[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(53964, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 53964, v94);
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
                                                if (((int)(NativeSupport.raw(53968, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 53968, v148);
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
                                            if (ej.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = ej.d[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = ej.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (ej.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (ej.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = ej.b(&0x34CE2C10FEF3D);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = ej.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (ej.class == 0) {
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
        v108 = ej.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (ej.c[0] == 0) {
            // goto LABEL_182;
        }
        v150 = ej.c[0].getKey();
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

    // native EA: 0x46ef38559630  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef38559db0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (ej.class == 0) {
            // goto LABEL_4;
        }
        if (ej.a == 0) {
            // goto LABEL_4;
        }
        v37 = ej.a(arg0);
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
                if (ej.class == 0) {
                    // goto LABEL_4;
                }
                if (ej.b == 0) {
                    // goto LABEL_4;
                }
                v37 = ej.b(v37);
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

    // native EA: 0x46ef3855a210  ((JJ)Ljava/lang/reflect/Method;)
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

        if (ej.class == 0) {
            // goto LABEL_4;
        }
        if (ej.a == 0) {
            // goto LABEL_4;
        }
        v315 = ej.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ej.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (ej.c == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= ej.c.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((ej.c[0] == 0) || (v16 = ej.c[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = ej.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (ej.c[0] != 0) {
                v315 = ej.c[0].getKey();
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
        if (ej.class == 0) {
            // goto LABEL_4;
        }
        if (ej.b == 0) {
            // goto LABEL_4;
        }
        v315 = ej.b(v315);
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
                if (ej.class == 0) {
                    // goto LABEL_4;
                }
                if (ej.b == 0) {
                    // goto LABEL_4;
                }
                v315 = ej.b(v315);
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
        if (ej.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (ej.a == 0) {
                // goto LABEL_4;
            }
            v315 = ej.a(&AbstractMap.SimpleImmutableEntry.d[0]);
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
            if (((int)(NativeSupport.raw(53969, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 53969, v105);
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
                v315 = ej.b(&0x34CE2C10FEF3D);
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
                            if (ej.class == 0) {
                                // goto LABEL_4;
                            }
                            if (ej.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = ej.b(v315);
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
                        if (ej.c == 0) {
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
                        if (ej.c == 0) {
                            // goto LABEL_289;
                        }
                        ej.c[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(53970, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 53970, v172);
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
                        if (((int)(NativeSupport.raw(53971, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 53971, v197);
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
                        if (ej.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = ej.c[0].getName();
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
                        if (ej.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = ej.c[0].getName();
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
                                if (((int)(NativeSupport.raw(53972, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 53972, v223);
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
                        if (ej.class == 0) {
                            // goto LABEL_4;
                        }
                        if (ej.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = ej.b(&0x34CE2C10FEF3D);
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
            if (ej.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.c == 0) {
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
        if (Class.c == 0) {
            // goto LABEL_289;
        }
        Class.c[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3855d730  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 86)) > 0x16) || (, !(_bittest(&4718593, (int)(v139 - 86))))) {
            if (((int)v139) != 236) {
                if (ej.class == 0) {
                    // goto LABEL_19;
                }
                if (ej.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (ej.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, ej.class, ej.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (ej.c == 0) {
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
                v139 = NativeSupport.raw(a1, ej.class, ej.c);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (ej.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, ej.class, ej.a, arg4);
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
                                    if (v139 == 69) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 248) {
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
        if (ej.class == 0) {
            // goto LABEL_19;
        }
        if (ej.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, ej.class, ej.c, arg4);
        v20 = env;
        if (ej.c == 0) {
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
        v139 = NativeSupport.raw(a1, ej.class, ej.c);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (ej.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, ej.class, ej.a, arg4);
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
                            case 'V':
                                // [stmt char_literal] 'V'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 'l':
                                // [stmt char_literal] 'l'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 'i':
                                // [stmt char_literal] 'i'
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
        if (((int)(NativeSupport.raw(53976, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 53976, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(53977, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 53977, v111);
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
        if (((int)(NativeSupport.raw(53978, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 53978, v114);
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

    // native EA: 0x46ef3855f540  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = ej.a(arg0);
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

    // native EA: 0x46ef3855fbf0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (ej.class == 0) {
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
        if (ej.class == 0) {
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
        if (((int)(NativeSupport.raw(53973, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 53973, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(53974, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 53974, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(53975, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 53975, v79);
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
            super.<init>(v86, ej.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef38560da0  (()V)
    // lift confidence: low
    private static void _e2f989d0aa7fe29fd16a5ffd4aa1f6d7() {
        Object[] stack = new Object[256];
            long v14;
            long v23;
            long v27;
            long v28;
            long v32;
            long v34;
            long v41;
            long v43;
            long v44;
            long v46;
            int v48;
            long v58;
            long v64;
            long v72;
            long v75;
            long v78;
            long v81;
            long v87;
            int v88;
            long v89;
            long v91;
            long v93;
            long v95;
            long v97;
            long v99;
            long v101;
            long v103;
            long v108;
            long v110;
            long v117;
            long v122;
            long v130;
            long v132;
            long v138;
            long v140;
            long v145;
            long v146;
            long v149;
            long v151;
            long v153;
            long v160;
            long v165;
            long v173;
            long v175;
            long v179;
            long v181;
            long v186;
            long v187;
            long v190;
            long v192;
            long v194;
            long v201;
            long v206;
            long v214;
            long v216;
            long v220;
            long v222;
            long v227;
            long v228;
            long v231;
            long v233;
            long v235;
            long v242;
            long v247;
            long v255;
            long v257;
            long v261;
            long v263;
            long v268;
            long v269;
            long v272;
            long v274;
            long v276;
            long v283;
            long v288;
            long v296;
            long v298;
            long v302;
            long v304;
            long v309;
            long v310;
            long v313;
            long v315;
            long v317;
            long v324;
            long v329;
            long v337;
            long v339;
            long v343;
            long v345;
            long v350;
            long v351;
            long v354;
            long v356;
            long v358;
            long v365;
            long v370;
            long v378;
            long v380;
            long v384;
            long v386;
            long v391;
            long v392;
            long v395;
            long v397;
            long v399;
            long v406;
            long v411;
            long v419;
            long v421;
            long v425;
            long v427;
            long v432;
            long v433;
            long v437;
            long v439;
            long v441;
            long v448;
            long v453;
            long v461;
            long v463;
            long v467;
            long v469;
            long v474;
            long v475;
            long v479;
            long v508;
            long v509;
            long v511;
            long v512;
            long v513;
            byte v520;
            byte v521;
            byte v522;
            long v525;
            long v527;
            long v528;
            long v534;
            int v535;
            Object[] v537 = new Object[4];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if ((Object.lookup()) == 0) {
            // goto LABEL_451;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Ng == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ej.class == 0) {
            // goto LABEL_4;
        }
        if (ej.a == 0) {
            // goto LABEL_4;
        }
        ej.a = odd.Ng(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = ej.a ^ 0x5E97153FEC4D;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (ej.c == 0) {
            // goto LABEL_4;
        }
        ej.c = new Object[(int)32];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (ej.d == 0) {
            // goto LABEL_4;
        }
        ej.d = new String[(int)32];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ej.a == 0) {
            // goto LABEL_4;
        }
        ej.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(54009, v528))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v41 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v528 = v41.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v43 = NewGlobalRef(v528);
            v23 = sub_46EF4360ED20(env, 54009, v43);
        }
        v27 = Cipher.getInstance(v23);
        if (((int)(NativeSupport.raw(54018, v527))) != 0) {
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v527 = v44.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v46 = NewGlobalRef(v527);
            v28 = sub_46EF4360ED20(env, 54018, v46);
        }
        v32 = new byte[8];
        if (v32 != 0) {
            v512 = 56;
            v34 = HIBYTE(ej.a);
            v511 = (int)(((int)(v34 >>> 32)) >>> 32);
            v511 = (byte)v34;
            if ((((int)0) >= v32.length) || (((int)0) < 0)) {
                // label LABEL_454:
                // label LABEL_452:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v32, (int)0, 1, v511);
            while (1) {
                v513 = 8;
                v512 = 56;
                v511 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v32 == 0) {
                    break;
                }
                if ((((int)1) >= v32.length) || (((int)1) < 0)) {
                    // goto LABEL_454;
                }
                NativeSupport.setByteArrayRegion(v32, (int)1, 1, v511);
                if (0 < 0xFF) {
                    v48 = 0 + 1;
                } else {
                    v534 = Cipher.getInstance(v23);
                    v535 = SecretKeyFactory.getInstance(v28);
                    SecretKeyFactory.getInstance(v28) = v535;
                }
                if (8 == 64) {
                    if (v32 == 0) {
                        break;
                    }
                    super.<init>(v32);
                    if ((SecretKeyFactory.getInstance(v28)) == 0) {
                        break;
                    }
                    v58 = new IvParameterSpec();
                    if (v58 != 0) {
                        if (v58 == 0) {
                            break;
                        }
                        super.<init>(new byte[8]);
                        if (v534 == 0) {
                            break;
                        }
                        v534.init(2, SecretKeyFactory.getInstance(v28).generateSecret(v32), v58);
                        v64 = new byte[8];
                        if (v64 != 0) {
                            if (((int)0) >= v64.length) {
                                // goto LABEL_454;
                            }
                            if (((int)0) < 0) {
                                // goto LABEL_454;
                            }
                            v522 = (int)(SHIBYTE(0x6354691F19D309FB));
                            NativeSupport.setByteArrayRegion(v64, (int)0, 1, v522);
                            if (((int)1) >= v64.length) {
                                // goto LABEL_454;
                            }
                            if (((int)1) < 0) {
                                // goto LABEL_454;
                            }
                            v521 = (int)(SBYTE6(0x6354691F19D309FB));
                            NativeSupport.setByteArrayRegion(v64, (int)1, 1, v521);
                            if (((int)2) >= v64.length) {
                                // goto LABEL_454;
                            }
                            if (((int)2) < 0) {
                                // goto LABEL_454;
                            }
                            v520 = (int)(SBYTE5(0x6354691F19D309FB));
                            NativeSupport.setByteArrayRegion(v64, (int)2, 1, v520);
                            v72 = (int)(0x6354691F19D309FB >>> 32);
                            v72 = SBYTE4(0x6354691F19D309FB);
                            if (((int)3) >= v64.length) {
                                // goto LABEL_454;
                            }
                            if (((int)3) < 0) {
                                // goto LABEL_454;
                            }
                            NativeSupport.setByteArrayRegion(v64, (int)3, 1, v72);
                            v75 = 0x6354691F19D309FB >> 24;
                            v75 = SBYTE3(0x6354691F19D309FB);
                            if (((int)4) >= v64.length) {
                                // goto LABEL_454;
                            }
                            if (((int)4) < 0) {
                                // goto LABEL_454;
                            }
                            NativeSupport.setByteArrayRegion(v64, (int)4, 1, v75);
                            v78 = 0x6354691F19D309FB >> 16;
                            v78 = SBYTE2(0x6354691F19D309FB);
                            if (((int)5) >= v64.length) {
                                // goto LABEL_454;
                            }
                            if (((int)5) < 0) {
                                // goto LABEL_454;
                            }
                            NativeSupport.setByteArrayRegion(v64, (int)5, 1, v78);
                            v81 = 0x6354691F19D309FB >> 8;
                            v81 = SBYTE1(0x6354691F19D309FB);
                            if (((int)6) >= v64.length) {
                                // goto LABEL_454;
                            }
                            if (((int)6) < 0) {
                                // goto LABEL_454;
                            }
                            NativeSupport.setByteArrayRegion(v64, (int)6, 1, v81);
                            if ((((int)7) >= v64.length) || (((int)7) < 0)) {
                                // goto LABEL_454;
                            }
                            NativeSupport.setByteArrayRegion(v64, (int)7, 1, &0x6354691F19D309FB);
                            if (v27 == 0) {
                                break;
                            }
                            v87 = v27.doFinal(v64);
                            if ((v27.doFinal(v64)) == 0) {
                                break;
                            }
                            v88 = v27.doFinal(v64).length;
                            if (((int)0) >= v88) {
                                // goto LABEL_454;
                            }
                            if (((int)0) < 0) {
                                // goto LABEL_454;
                            }
                            v89 = GetPrimitiveArrayCritical(v87, 0);
                            ReleasePrimitiveArrayCritical(v87, v89, 2);
                            if (((int)1) >= v87.length) {
                                // goto LABEL_454;
                            }
                            if (((int)1) < 0) {
                                // goto LABEL_454;
                            }
                            v91 = GetPrimitiveArrayCritical(v87, 0);
                            ReleasePrimitiveArrayCritical(v87, v91, 2);
                            if (((int)2) >= v87.length) {
                                // goto LABEL_454;
                            }
                            if (((int)2) < 0) {
                                // goto LABEL_454;
                            }
                            v93 = GetPrimitiveArrayCritical(v87, 0);
                            ReleasePrimitiveArrayCritical(v87, v93, 2);
                            if (((int)3) >= v87.length) {
                                // goto LABEL_454;
                            }
                            if (((int)3) < 0) {
                                // goto LABEL_454;
                            }
                            v95 = GetPrimitiveArrayCritical(v87, 0);
                            ReleasePrimitiveArrayCritical(v87, v95, 2);
                            if (((int)4) >= v87.length) {
                                // goto LABEL_454;
                            }
                            if (((int)4) < 0) {
                                // goto LABEL_454;
                            }
                            v97 = GetPrimitiveArrayCritical(v87, 0);
                            ReleasePrimitiveArrayCritical(v87, v97, 2);
                            if (((int)5) >= v87.length) {
                                // goto LABEL_454;
                            }
                            if (((int)5) < 0) {
                                // goto LABEL_454;
                            }
                            v99 = GetPrimitiveArrayCritical(v87, 0);
                            ReleasePrimitiveArrayCritical(v87, v99, 2);
                            if (((int)6) >= v87.length) {
                                // goto LABEL_454;
                            }
                            if (((int)6) < 0) {
                                // goto LABEL_454;
                            }
                            v101 = GetPrimitiveArrayCritical(v87, 0);
                            ReleasePrimitiveArrayCritical(v87, v101, 2);
                            if ((((int)7) >= v87.length) || (((int)7) < 0)) {
                                // goto LABEL_454;
                            }
                            v103 = GetPrimitiveArrayCritical(v87, 0);
                            ReleasePrimitiveArrayCritical(v87, v103, 2);
                            if ((0 - 255) <= 0xFFFFFEFF) {
                            }
                            ej.b = 0x6354691F19D309FB;
                            if (((int)(NativeSupport.raw(54020, v508))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_4;
                                }
                                v108 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v110 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_4;
                                }
                                v110[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    // goto LABEL_4;
                                }
                                v110[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v110[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_4;
                                }
                                v117 = MethodType.methodType();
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
                                v509 = v108.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v122 = new Class[2];
                                if (Long.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Long.TYPE == 0) {
                                    // goto LABEL_4;
                                }
                                v122[0] = Long.TYPE;
                                v122[1] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v130 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v132 = new Object[3];
                                v132[0] = v108;
                                v132[1] = "V";
                                v132[2] = v130;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_4;
                                }
                                v508 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_4;
                                }
                                v508 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v138 = NewGlobalRef(v508);
                                v508 = sub_46EF4360ED20(env, 54020, v138);
                            }
                            v140 = new Object[2];
                            v145 = Long.valueOf();
                            v140[0] = v145;
                            v146 = Long.valueOf();
                            v140[1] = v146;
                            v149 = InternalUtil.invokeSpread();
                            if (((int)(NativeSupport.raw(54021, v508))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_4;
                                }
                                v151 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v153 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_4;
                                }
                                v153[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    // goto LABEL_4;
                                }
                                v153[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v153[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_4;
                                }
                                v160 = MethodType.methodType();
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
                                v525 = v151.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v165 = new Class[2];
                                if (Long.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Long.TYPE == 0) {
                                    // goto LABEL_4;
                                }
                                v165[0] = Long.TYPE;
                                v165[1] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v173 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v175 = new Object[3];
                                v175[0] = v151;
                                v175[1] = "V";
                                v175[2] = v173;
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_4;
                                }
                                v508 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_4;
                                }
                                v508 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v179 = NewGlobalRef(v508);
                                v508 = sub_46EF4360ED20(env, 54021, v179);
                            }
                            v181 = new Object[2];
                            v186 = Long.valueOf();
                            v181[0] = v186;
                            v187 = Long.valueOf();
                            v181[1] = v187;
                            v190 = InternalUtil.invokeSpread();
                            if (((int)(NativeSupport.raw(54022, v508))) == 0) {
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
                                v201 = MethodType.methodType();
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
                                v525 = v192.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v206 = new Class[2];
                                if (Long.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Long.TYPE == 0) {
                                    // goto LABEL_4;
                                }
                                v206[0] = Long.TYPE;
                                v206[1] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v214 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v216 = new Object[3];
                                v216[0] = v192;
                                v216[1] = "V";
                                v216[2] = v214;
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_4;
                                }
                                v508 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_4;
                                }
                                v508 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v220 = NewGlobalRef(v508);
                                v508 = sub_46EF4360ED20(env, 54022, v220);
                            }
                            v222 = new Object[2];
                            v227 = Long.valueOf();
                            v222[0] = v227;
                            v228 = Long.valueOf();
                            v222[1] = v228;
                            v231 = InternalUtil.invokeSpread();
                            if (((int)(NativeSupport.raw(54023, v508))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_4;
                                }
                                v233 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v235 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_4;
                                }
                                v235[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    // goto LABEL_4;
                                }
                                v235[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v235[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_4;
                                }
                                v242 = MethodType.methodType();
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
                                v525 = v233.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v247 = new Class[2];
                                if (Long.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Long.TYPE == 0) {
                                    // goto LABEL_4;
                                }
                                v247[0] = Long.TYPE;
                                v247[1] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v255 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v257 = new Object[3];
                                v257[0] = v233;
                                v257[1] = "V";
                                v257[2] = v255;
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_4;
                                }
                                v508 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_4;
                                }
                                v508 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v261 = NewGlobalRef(v508);
                                v508 = sub_46EF4360ED20(env, 54023, v261);
                            }
                            v263 = new Object[2];
                            v268 = Long.valueOf();
                            v263[0] = v268;
                            v269 = Long.valueOf();
                            v263[1] = v269;
                            v272 = InternalUtil.invokeSpread();
                            if (((int)(NativeSupport.raw(54024, v508))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_4;
                                }
                                v274 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v276 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_4;
                                }
                                v276[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    // goto LABEL_4;
                                }
                                v276[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v276[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_4;
                                }
                                v283 = MethodType.methodType();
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
                                v525 = v274.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v288 = new Class[2];
                                if (Long.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Long.TYPE == 0) {
                                    // goto LABEL_4;
                                }
                                v288[0] = Long.TYPE;
                                v288[1] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v296 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v298 = new Object[3];
                                v298[0] = v274;
                                v298[1] = "V";
                                v298[2] = v296;
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_4;
                                }
                                v508 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_4;
                                }
                                v508 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v302 = NewGlobalRef(v508);
                                v508 = sub_46EF4360ED20(env, 54024, v302);
                            }
                            v304 = new Object[2];
                            v309 = Long.valueOf();
                            v304[0] = v309;
                            v310 = Long.valueOf();
                            v304[1] = v310;
                            v313 = InternalUtil.invokeSpread();
                            if (((int)(NativeSupport.raw(54025, v508))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_4;
                                }
                                v315 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v317 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_4;
                                }
                                v317[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    // goto LABEL_4;
                                }
                                v317[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v317[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_4;
                                }
                                v324 = MethodType.methodType();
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
                                v525 = v315.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v329 = new Class[2];
                                if (Long.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Long.TYPE == 0) {
                                    // goto LABEL_4;
                                }
                                v329[0] = Long.TYPE;
                                v329[1] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v337 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v339 = new Object[3];
                                v339[0] = v315;
                                v339[1] = "V";
                                v339[2] = v337;
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_4;
                                }
                                v508 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_4;
                                }
                                v508 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v343 = NewGlobalRef(v508);
                                v508 = sub_46EF4360ED20(env, 54025, v343);
                            }
                            v345 = new Object[2];
                            v350 = Long.valueOf();
                            v345[0] = v350;
                            v351 = Long.valueOf();
                            v345[1] = v351;
                            v354 = InternalUtil.invokeSpread();
                            if (((int)(NativeSupport.raw(54026, v508))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_4;
                                }
                                v356 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v358 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_4;
                                }
                                v358[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    // goto LABEL_4;
                                }
                                v358[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v358[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_4;
                                }
                                v365 = MethodType.methodType();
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
                                v525 = v356.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v370 = new Class[2];
                                if (Long.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Long.TYPE == 0) {
                                    // goto LABEL_4;
                                }
                                v370[0] = Long.TYPE;
                                v370[1] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v378 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v380 = new Object[3];
                                v380[0] = v356;
                                v380[1] = "V";
                                v380[2] = v378;
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_4;
                                }
                                v508 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_4;
                                }
                                v508 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v384 = NewGlobalRef(v508);
                                v508 = sub_46EF4360ED20(env, 54026, v384);
                            }
                            v386 = new Object[2];
                            v391 = Long.valueOf();
                            v386[0] = v391;
                            v392 = Long.valueOf();
                            v386[1] = v392;
                            v395 = InternalUtil.invokeSpread();
                            if (((int)(NativeSupport.raw(54027, v508))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_4;
                                }
                                v397 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v399 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_4;
                                }
                                v399[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    // goto LABEL_4;
                                }
                                v399[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v399[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_4;
                                }
                                v406 = MethodType.methodType();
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
                                v525 = v397.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v411 = new Class[2];
                                if (Long.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Long.TYPE == 0) {
                                    // goto LABEL_4;
                                }
                                v411[0] = Long.TYPE;
                                v411[1] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v419 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v421 = new Object[3];
                                v421[0] = v397;
                                v421[1] = "V";
                                v421[2] = v419;
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_4;
                                }
                                v508 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_4;
                                }
                                v508 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v425 = NewGlobalRef(v508);
                                v508 = sub_46EF4360ED20(env, 54027, v425);
                            }
                            v427 = new Object[2];
                            v432 = Long.valueOf();
                            v427[0] = v432;
                            v433 = Long.valueOf();
                            v427[1] = v433;
                            v437 = InternalUtil.invokeSpread();
                            if (((int)(NativeSupport.raw(54029, v508))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_4;
                                }
                                v439 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v441 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_4;
                                }
                                v441[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    // goto LABEL_4;
                                }
                                v441[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v441[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_4;
                                }
                                v448 = MethodType.methodType();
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
                                v509 = v439.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v453 = new Class[2];
                                if (Long.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Long.TYPE == 0) {
                                    // goto LABEL_4;
                                }
                                v453[0] = Long.TYPE;
                                v453[1] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v461 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v463 = new Object[3];
                                v463[0] = v439;
                                v463[1] = "V";
                                v463[2] = v461;
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_4;
                                }
                                v508 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_4;
                                }
                                v508 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v467 = NewGlobalRef(v508);
                                v508 = sub_46EF4360ED20(env, 54029, v467);
                            }
                            v469 = new Object[2];
                            v474 = Long.valueOf();
                            v469[0] = v474;
                            v475 = Long.valueOf();
                            v469[1] = v475;
                            v479 = InternalUtil.invokeSpread();
                            ej.I = Set.of(v149, v190, v231, v272, v313, v354, stack[6], stack[7], stack[8]);
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_451:
            // goto LABEL_452;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
