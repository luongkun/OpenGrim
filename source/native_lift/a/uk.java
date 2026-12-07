package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/uk  (readable: BlockPiercer)
// module: Block Piercer
public class uk extends xC {

    private bv J; // La/bv;
    private bA h; // La/bA;
    private la z; // La/la;
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public uk() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef41221e70  (()V)
    // lift confidence: low
    public void W() {
            long v15;

        super.W();
        v15 = Long.valueOf(uk.a ^ 0x717656A9755);
        // [invalid target] uk.a ^ 0x717656A9755[0] = /*value unresolved*/ null;
        self.c(uk.a ^ 0x717656A9755);
        return;
        // goto LABEL_19;
    }

    // native EA: 0x46ef41222350  ((La/Yy;)V)
    // lift confidence: low
    public void q(Yy arg0) {
        // assembly fallback; JNI calls observed: GetStaticLongField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, NewObjectArray, SetObjectArrayElement, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck
        return;
    }

    // native EA: 0x46ef41235350  ((La/Y1;)V)
    // lift confidence: low
    public void W(Y1 arg0) {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            boolean v22;
            long v24;
            long v25;
            long v31;
            long v32;
            long v36;
            long v42;
            long v45;
            long v47;
            long v50;
            long v55;
            long v62;
            long v68;
            long v71;
            long v73;
            long v79;
            long v81;
            long v82;
            long v83;
            long v85;
            long v88;
            long v89;
            long v95;
            long v96;
            long v100;
            long v102;
            long v103;
            byte v104;
            long v108;
            long v109;
            long v115;
            long v117;
            long v123;
            long v125;
            long v126;
            long v131;
            long v135;
            long v137;
            long v143;
            long v145;
            long v148;
            long v152;
            long v154;
            long v159;
            long v160;
            long v165;
            long v167;
            long v170;
            long v171;
            long v173;
            long v175;
            long v180;
            long v181;
            long v185;
            long v186;
            long v189;
            long v191;
            long v198;
            long v203;
            long v212;
            long v214;
            long v220;
            long v223;
            long v225;
            long v231;
            long v235;
            long v241;
            long v243;
            long v245;

        v8 = uk.a ^ 0x78DB1DBF6CBB;
        if (((int)(NativeSupport.raw(11780, v243))) == 0) {
            v45 = Object.lookup();
            return;
            v47 = new Class[3];
            v50 = env;
            NativeSupport.raw(a1, v47, 0, MethodHandles.Lookup.class);
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v55 = MethodType.methodType();
            v45.findStatic();
            v62 = new Class[2];
            v68 = GetStaticObjectField(Long.class);
            v62[0] = v68;
            v62[1] = Long.TYPE;
            v71 = MethodType.methodType();
            v73 = new Object[3];
            v73[0] = v45;
            v73[1] = "\u00d3";
            v73[2] = v71;
            v243 = InternalUtil.invokeMethodHandle();
            v243 = InternalUtil.spreadOf();
            v79 = NewGlobalRef(v243);
            v243 = sub_46EF4360ED20(a1, 11780, v79);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v241 = (int)(v20.booleanValue());
        v22 = ((int)v241) == 0;
        if (v22) {
            // goto LABEL_34;
        }
        if (((int)(NativeSupport.raw(11782, v243))) != 0) {
            // goto LABEL_19;
        }
        // label LABEL_74:
        v82 = NativeSupport.exceptionOccurred();
        // goto LABEL_75;
        v108 = env;
        if (Class.class == 0) {
            // goto LABEL_128;
        }
        v109 = NativeSupport.raw(a1, 3, Class.class, 0);
        v108 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_128;
        }
        NativeSupport.raw(a1, v109, 0, MethodHandles.Lookup.class);
        v108 = env;
        if (String.class == 0) {
            // goto LABEL_128;
        }
        NativeSupport.raw(a1, v109, 1, String.class);
        v108 = env;
        if (MethodType.class == 0) {
            // goto LABEL_128;
        }
        NativeSupport.raw(a1, v109, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_74;
        }
        v115 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_74;
        }
        // goto LABEL_74;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_74;
        }
        v117 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, aBxes);
            v81.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_74;
            }
            if (Boolean.class == 0) {
                // goto LABEL_74;
            }
            v123 = env;
            v245 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v108 = env;
            // label LABEL_128:
            v82 = NativeSupport.raw(a1);
            // goto LABEL_75;
            NativeSupport.raw(a1, v125, 0, v126);
            if (Long.class == 0) {
                // goto LABEL_74;
            }
            v123 = env;
            v131 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v125[1] = v131;
            v125[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_74;
            }
            v135 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_74;
            }
            v108 = env;
            v137 = NativeSupport.raw(a1, 3, Object.class, 0, v125, v115);
            v137[0] = v81;
            v137[1] = "\u00fe";
            v137[2] = v135;
            v243 = InternalUtil.invokeMethodHandle();
            v243 = InternalUtil.spreadOf();
            v143 = NewGlobalRef(v243);
            v243 = sub_46EF4360ED20(a1, 11782, v143);
            // label LABEL_19:
            v24 = env;
            if (Object.class == 0) {
                v83 = NativeSupport.raw(a1);
                v85 = env;
                if ((NativeSupport.raw(a1, v83, Pl.class)) == 0) {
                    if ((v83 instanceof Pl) != 0) {
                        // label LABEL_152:
                        // label LABEL_153:
                        if (((int)(NativeSupport.raw(11784, v243))) == 0) {
                            v189 = Object.lookup();
                            return;
                            v191 = new Class[3];
                            v191[0] = MethodHandles.Lookup.class;
                            v191[1] = String.class;
                            v191[2] = MethodType.class;
                            v198 = MethodType.methodType();
                            return;
                            v189.findStatic();
                            return;
                            v203 = new Class[3];
                            v203[0] = Object.class;
                            v203[1] = Long.TYPE;
                            v203[2] = Long.TYPE;
                            v212 = MethodType.methodType();
                            v214 = new Object[3];
                            v214[0] = v189;
                            v214[1] = "\u00d3";
                            v214[2] = v212;
                            v243 = InternalUtil.invokeMethodHandle();
                            v243 = InternalUtil.spreadOf();
                            v220 = NewGlobalRef(v243);
                            v243 = sub_46EF4360ED20(a1, 11784, v220);
                        }
                        v175 = new Object[3];
                        v175[0] = v83;
                        v180 = Long.valueOf();
                        v175[1] = v180;
                        v181 = Long.valueOf();
                        v175[2] = v181;
                        v185 = InternalUtil.invokeSpread();
                        if (v185 == 0) {
                            // label LABEL_196:
                            return;
                        }
                        v186 = env;
                        // label LABEL_195:
                        NativeSupport.raw(a1);
                        return;
                    }
                    // label LABEL_194:
                    v186 = env;
                    // goto LABEL_195;
                }
                // label LABEL_77:
                if (((int)(NativeSupport.raw(11783, v243))) != 0) {
                    // goto LABEL_78;
                }
                // label LABEL_94:
                v103 = NativeSupport.exceptionOccurred();
                // label LABEL_149:
                v173 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_194;
                }
                v104 = NativeSupport.raw(a1, v103, Pl.class);
                // goto LABEL_151;
                v88 = env;
                if (Class.class == 0) {
                    // goto LABEL_148;
                }
                v145 = NativeSupport.raw(a1, 3, Class.class, 0);
                v88 = env;
                // label LABEL_148:
                v103 = NativeSupport.raw(a1);
                // goto LABEL_149;
                NativeSupport.raw(a1, v145, 2, v148);
                if (methodType == 0) {
                    // goto LABEL_94;
                }
                v152 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_94;
                }
                // goto LABEL_94;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_94;
                }
                v154 = env;
                if (self.findStatic == 0) {
                    v103 = NativeSupport.raw(a1);
                    // goto LABEL_149;
                }
                v235 = NativeSupport.raw(a1, aBxes);
                v102.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_94;
                }
                v159 = env;
                v160 = NativeSupport.raw(a1, 3, Class.class, 0, v235, v152);
                v159 = env;
                NativeSupport.raw(a1, v160, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_147;
                }
                v165 = env;
                if (Long.TYPE == 0) {
                    v171 = NativeSupport.raw(a1);
                    // goto LABEL_214;
                }
                v167 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v160[1] = v167;
                v160[2] = Long.TYPE;
                // label LABEL_147:
                // label LABEL_214:
                if ((v171 instanceof Pl) == 0) {
                    v186 = env;
                    // goto LABEL_195;
                }
                // goto LABEL_153;
                v159 = env;
                v225 = NativeSupport.raw(a1, 3, Object.class, 0, v160);
                v225[0] = v102;
                v225[1] = "\u00d3";
                v225[2] = v170;
                v243 = InternalUtil.invokeMethodHandle();
                v243 = InternalUtil.spreadOf();
                v231 = NewGlobalRef(v243);
                v243 = sub_46EF4360ED20(a1, 11783, v231);
                // label LABEL_78:
                v88 = env;
                v89 = NativeSupport.raw(a1, 3, Object.class, 0);
                v89[0] = v171;
                v95 = Long.valueOf();
                v89[1] = v95;
                v96 = Long.valueOf();
                v89[2] = v96;
                v100 = InternalUtil.invokeSpread();
                if (v100 != 0) {
                    Throw();
                } else {
                    v223 = env;
                    if (NullPointerException.class == 0) {
                        v103 = NativeSupport.raw(a1);
                        // goto LABEL_149;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_94;
                // goto LABEL_148;
                // goto LABEL_147;
                v171 = NativeSupport.raw(a1);
                // goto LABEL_214;
                NativeSupport.exceptionOccurred();
                // label LABEL_101:
                // goto LABEL_194;
                // label LABEL_100:
                NativeSupport.raw(a1);
                // goto LABEL_101;
            }
            v25 = NativeSupport.raw(a1, 3, Object.class, 0);
            v25[0] = v100;
            v31 = Long.valueOf();
            v25[1] = v31;
            v32 = Long.valueOf();
            v25[2] = v32;
            v36 = InternalUtil.invokeSpread();
            v241 = (int)(v36.booleanValue());
            if (((int)v241) == 0) {
                return;
            }
            // label LABEL_34:
            return;
            v42 = Long.valueOf(uk.a ^ 0x717656A9755);
        // [invalid target] uk.a ^ 0x717656A9755[0] = /*value unresolved*/ null;
            self.c(uk.a ^ 0x717656A9755);
            return;
            // goto LABEL_196;
            // goto LABEL_74;
            // goto LABEL_74;
            // goto LABEL_128;
            v82 = NativeSupport.raw(a1);
        } else {
            v82 = NativeSupport.raw(a1);
        }
        // label LABEL_75:
        v85 = env;
        if ((NativeSupport.raw(a1, v82, Pl.class)) == 0) {
            v104 = v82 instanceof Pl;
            // label LABEL_151:
            if (v104 != 0) {
                // goto LABEL_152;
            }
            // goto LABEL_194;
        }
        // goto LABEL_77;
        // goto LABEL_100;
    }

    // native EA: 0x46ef41237cd0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void c(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            byte v27;
            long v29;
            long v30;
            long v32;
            long v37;
            long v38;
            long v42;
            long v47;
            long v52;
            long v53;
            long v62;
            long v64;
            long v67;
            long v72;
            long v79;
            long v85;
            long v88;
            long v90;
            long v96;
            long v98;
            long v99;
            long v101;
            long v103;
            byte v131;
            long v133;
            long v135;
            long v142;
            long v147;
            long v153;
            long v156;
            long v158;
            long v164;
            long v252;
            long v254;
            long v257;
            long v262;
            long v272;
            long v275;
            long v284;
            long v286;
            long v292;
            long v311;
            long v312;
            long v313;

        if (arg0 == 0) {
            // goto LABEL_61;
        }
        if (arg0.length <= 0) {
            // goto LABEL_61;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_61:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_197;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(11785, v311))) == 0) {
            v62 = Object.lookup();
            return;
            v64 = new Class[3];
            v67 = env;
            NativeSupport.raw(a1, v64, 0, MethodHandles.Lookup.class);
            v64[1] = String.class;
            v64[2] = MethodType.class;
            v72 = MethodType.methodType();
            v62.findStatic();
            v79 = new Class[2];
            v85 = GetStaticObjectField(Long.class);
            v79[0] = v85;
            v79[1] = Long.TYPE;
            v88 = MethodType.methodType();
            v90 = new Object[3];
            v90[0] = v62;
            v90[1] = "\u00d3";
            v90[2] = v88;
            v311 = InternalUtil.invokeMethodHandle();
            v311 = InternalUtil.spreadOf();
            v96 = NewGlobalRef(v311);
            v311 = sub_46EF4360ED20(a1, 11785, v96);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        v27 = v25.booleanValue();
        if (v27 == 0) {
            // goto LABEL_54;
        }
        if (self == 0) {
            v98 = env;
            if (NullPointerException.class == 0) {
                v101 = NativeSupport.raw(a1);
                v103 = env;
                if ((NativeSupport.raw(a1, v101, Pl.class)) == 0) {
                    v131 = v101 instanceof Pl;
                    // goto LABEL_184;
                }
                // goto LABEL_99;
                // label LABEL_123:
                NativeSupport.raw(a1);
                // goto LABEL_229;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_92;
            }
        }
        if (uk.class == 0) {
            // goto LABEL_92;
        }
        v29 = env;
        v30 = NativeSupport.raw(a1, self, self.z);
        if (NativeSupport.hasException()) {
            // label LABEL_92:
            v99 = NativeSupport.exceptionOccurred();
            // goto LABEL_97;
        }
        if (v30 == 0) {
            return;
        }
        if (((int)(NativeSupport.raw(11794, v311))) == 0) {
            v133 = Object.lookup();
            return;
            v135 = new Class[3];
            v135[0] = MethodHandles.Lookup.class;
            v135[1] = String.class;
            v135[2] = MethodType.class;
            v142 = MethodType.methodType();
            return;
            v312 = v133.findStatic();
            return;
            v147 = new Class[2];
            v153 = GetStaticObjectField(Long.class);
            v147[0] = v153;
            v147[1] = Long.TYPE;
            v156 = MethodType.methodType();
            v158 = new Object[3];
            v158[0] = v133;
            v158[1] = "J";
            v158[2] = v156;
            v311 = InternalUtil.invokeMethodHandle();
            v311 = InternalUtil.spreadOf();
            v164 = NewGlobalRef(v311);
            v311 = sub_46EF4360ED20(a1, 11794, v164);
        }
        v32 = new Object[2];
        v37 = Long.valueOf();
        v32[0] = v37;
        v38 = Long.valueOf();
        v32[1] = v38;
        v42 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(11796, v311))) == 0) {
            v252 = Object.lookup();
            return;
            v254 = new Class[3];
            v257 = env;
            NativeSupport.raw(a1, v254, 0, MethodHandles.Lookup.class);
            v254[1] = String.class;
            v254[2] = MethodType.class;
            v262 = MethodType.methodType();
            v313 = v252.findStatic();
            v272 = new Class[4];
            v272[0] = Object.class;
            v275 = env;
            NativeSupport.raw(a1, v272, 1, Object.class);
            v272[2] = Long.TYPE;
            v272[3] = Long.TYPE;
            v284 = MethodType.methodType();
            v286 = new Object[3];
            v286[0] = v252;
            v286[1] = "\u00fe";
            v286[2] = v284;
            v311 = InternalUtil.invokeMethodHandle();
            v311 = InternalUtil.spreadOf();
            v292 = NewGlobalRef(v311);
            v311 = sub_46EF4360ED20(a1, 11796, v292);
        }
        v47 = new Object[4];
        v47[0] = v42;
        v47[1] = self.z;
        v52 = Long.valueOf();
        v47[2] = v52;
        v53 = Long.valueOf();
        v47[3] = v53;
        InternalUtil.invokeSpread();
        // label LABEL_54:
        self.z = 0;
    }

    // native EA: 0x46ef4123b010  (([Ljava/lang/Object;)La/M3;)
    // lift confidence: low
    private M3 D(Object[] arg0) {
            byte v8;
            long v11;
            long v17;
            long v22;
            long v23;
            long v24;
            long v28;
            long v31;
            long v36;
            long v37;
            long v41;
            int v42;
            int v43;
            long v46;
            long v48;
            long v55;
            long v60;
            long v68;
            long v70;
            long v76;
            long v78;
            long v83;
            long v84;
            long v89;
            long v91;
            long v98;
            long v102;
            long v111;
            long v113;
            long v117;
            long v120;
            long v125;
            long v126;
            long v131;
            long v133;
            long v140;
            long v144;
            long v154;
            long v156;
            long v160;
            long v164;
            long v165;
            long v170;
            long v171;
            long v176;
            long v178;
            long v179;
            long v186;
            long v188;
            long v192;
            long v196;
            long v198;
            long v201;
            long v203;
            long v209;
            long v211;
            long v216;
            long v217;
            long v222;
            long v225;
            long v227;
            long v234;
            long v238;
            long v244;
            long v247;
            long v249;
            long v255;
            long v258;
            long v263;
            long v264;
            long v270;
            long v272;
            long v279;
            long v286;
            long v287;
            long v293;
            long v296;
            long v298;
            long v304;
            long v308;
            long v309;
            long v314;
            long v315;
            long v319;
            byte v321;
            long v325;
            long v327;
            long v334;
            long v339;
            long v347;
            long v349;
            long v355;
            long v357;
            long v362;
            long v363;
            long v368;
            long v370;
            long v377;
            long v381;
            long v390;
            long v392;
            long v396;
            long v399;
            long v404;
            long v405;
            long v410;
            long v412;
            long v419;
            long v423;
            long v433;
            long v435;
            long v439;
            long v442;
            long v447;
            long v448;
            long v453;
            long v455;
            long v462;
            long v469;
            long v479;
            long v481;
            long v485;
            long v489;
            long v494;
            long v495;
            long v499;
            byte v501;
            long v502;
            long v510;
            long v513;
            long v518;
            long v525;
            long v531;
            long v534;
            long v536;
            long v542;
            long v544;
            long v546;
            long v549;
            long v554;
            long v560;
            long v566;
            long v569;
            long v571;
            long v575;
            long v576;
            long v577;
            long v579;
            long v581;
            long v582;
            long v588;
            long v589;
            long v593;
            long v595;
            long v596;
            long v598;
            long v601;
            long v608;
            long v610;
            long v615;
            long v616;
            long v621;
            long v624;
            long v627;
            long v629;
            long v635;
            long v637;
            long v640;
            long v646;
            long v647;
            long v651;
            long v654;
            long v656;
            long v663;
            long v668;
            long v671;
            long v679;
            long v681;
            long v687;
            long v689;
            long v697;
            long v699;
            long v711;
            long v717;
            long v718;
            long v719;
            long v720;
            boolean v721;
            long v722;
            long v723;
            long v725;
            long v726;
            long v727;
            long v731;

        if (arg0 == 0) {
            // goto LABEL_571;
        }
        if (arg0.length <= 0) {
            // label LABEL_442:
            // goto LABEL_572;
        }
        if (Long.class == 0) {
            // goto LABEL_574;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_572;
        }
        if (Long.class == 0) {
            // goto LABEL_574;
        }
        if (self.longValue == 0) {
            // goto LABEL_574;
        }
        if (arg0[0] == 0) {
            // goto LABEL_571;
        }
        v11 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_574;
        }
        if (uk.class == 0) {
            // goto LABEL_574;
        }
        if (uk.a == 0) {
            // goto LABEL_574;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_574;
        }
        if (((int)(NativeSupport.raw(11798, v717))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_574;
            }
            if (lookup == 0) {
                // goto LABEL_574;
            }
            v718 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_574;
            }
            // goto LABEL_574;
            if (Class.class == 0) {
                // goto LABEL_574;
            }
            v510 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_574;
            }
            v513 = env;
            NativeSupport.raw(a1, v510, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_574;
            }
            v510[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_574;
            }
            v510[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_574;
            }
            v518 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_574;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_574;
            }
            if (self.findStatic == 0) {
                // goto LABEL_574;
            }
            v718.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_574;
            }
            if (Boolean.class == 0) {
                // goto LABEL_574;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_574;
            }
            if (Class.class == 0) {
                // goto LABEL_574;
            }
            v525 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_574;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_574;
            }
            v531 = GetStaticObjectField(Long.class);
            v525[0] = v531;
            v525[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_574;
            }
            v534 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_574;
            }
            if (Object.class == 0) {
                // goto LABEL_574;
            }
            v536 = new Object[3];
            v536[0] = v718;
            v536[1] = "\u00d3";
            v536[2] = v534;
            if (InternalUtil.class == 0) {
                // goto LABEL_574;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_574;
            }
            v717 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_574;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_574;
            }
            v717 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_574;
            }
            v542 = NewGlobalRef(v717);
            v717 = sub_46EF4360ED20(a1, 11798, v542);
        }
        if (Object.class == 0) {
            // goto LABEL_574;
        }
        v17 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_574;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_574;
        }
        v22 = Long.valueOf();
        v17[0] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_574;
        }
        v23 = v11 ^ uk.a;
        v24 = Long.valueOf();
        v17[1] = v24;
        if (NativeSupport.hasException()) {
            // goto LABEL_574;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_574;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_574;
        }
        v28 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_574;
        }
        if (Boolean.class == 0) {
            // goto LABEL_574;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_574;
        }
        LOBYTE(Boolean.TYPE) = v28.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_574;
        }
        if (((int)(NativeSupport.raw(11799, v717))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_574;
            }
            if (lookup == 0) {
                // goto LABEL_574;
            }
            v544 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_574;
            }
            // goto LABEL_574;
            if (Class.class == 0) {
                // goto LABEL_574;
            }
            v546 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_574;
            }
            v549 = env;
            NativeSupport.raw(a1, v546, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_574;
            }
            v546[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_574;
            }
            v546[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_574;
            }
            v554 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_574;
            }
            if (uk.class == 0) {
                // goto LABEL_574;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_574;
            }
            if (self.findStatic == 0) {
                // goto LABEL_574;
            }
            v722 = v544.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_574;
            }
            // goto LABEL_574;
            if (Class.class == 0) {
                // goto LABEL_574;
            }
            v560 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_574;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_574;
            }
            v566 = GetStaticObjectField(Long.class);
            v560[0] = v566;
            v560[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_574;
            }
            v569 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_574;
            }
            if (Object.class == 0) {
                // goto LABEL_574;
            }
            v571 = new Object[3];
            v571[0] = v544;
            v571[1] = "\u00d3";
            v571[2] = v569;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_574;
            }
            v717 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_574;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_574;
            }
            v717 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_574;
            }
            v575 = NewGlobalRef(v717);
            v717 = sub_46EF4360ED20(a1, 11799, v575);
        }
        if (Object.class == 0) {
            // goto LABEL_574;
        }
        v31 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_574;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_574;
        }
        v36 = Long.valueOf();
        v31[0] = v36;
        if (NativeSupport.hasException()) {
            // goto LABEL_574;
        }
        v37 = Long.valueOf();
        v31[1] = v37;
        // label LABEL_574:
        if (0 != 0) {
            PopLocalFrame(0);
        }
        return null;
        if (v41 == 0) {
            // label LABEL_571:
            // label LABEL_572:
            // goto LABEL_574;
        }
        v731 = v41.length;
        if (((int)v731) > 0) {
            v721 = (v23 <= 0) || (((int)Boolean.TYPE) == 0);
            while (1) {
                v719 = 0;
                if (v41 == 0) {
                    // goto LABEL_571;
                }
                if (((int)v719) >= v41.length) {
                    // goto LABEL_442;
                }
                v726 = v41[(int)v719];
                if (((int)(NativeSupport.raw(11801, v717))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_574;
                    }
                    if (lookup == 0) {
                        // goto LABEL_574;
                    }
                    v46 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_574;
                    }
                    // goto LABEL_574;
                    if (Class.class == 0) {
                        // goto LABEL_574;
                    }
                    v48 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_574;
                    }
                    v48[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_574;
                    }
                    v48[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_574;
                    }
                    v48[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_574;
                    }
                    v55 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_574;
                    }
                    // goto LABEL_574;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_574;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_574;
                    }
                    v725 = v46.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_574;
                    }
                    // goto LABEL_574;
                    if (Class.class == 0) {
                        // goto LABEL_574;
                    }
                    v60 = new Class[2];
                    if (Long.class == 0) {
                        // goto LABEL_574;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_574;
                    }
                    v60[0] = Long.TYPE;
                    v60[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_574;
                    }
                    v68 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_574;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_574;
                    }
                    v70 = new Object[3];
                    v70[0] = v46;
                    v70[1] = "J";
                    v70[2] = v68;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_574;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_574;
                    }
                    v717 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_574;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_574;
                    }
                    v717 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_574;
                    }
                    v76 = NewGlobalRef(v717);
                    v717 = sub_46EF4360ED20(a1, 11801, v76);
                }
                if (Object.class == 0) {
                    // goto LABEL_574;
                }
                v78 = new Object[2];
                if (Long.class == 0) {
                    // goto LABEL_574;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_574;
                }
                v83 = Long.valueOf();
                v78[0] = v83;
                if (NativeSupport.hasException()) {
                    // goto LABEL_574;
                }
                v84 = Long.valueOf();
                v78[1] = v84;
                if (NativeSupport.hasException()) {
                    // goto LABEL_574;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_574;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_574;
                }
                v725 = InternalUtil.invokeSpread();
                if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                    // goto LABEL_574;
                }
                if (((int)(NativeSupport.raw(11803, v717))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_574;
                    }
                    if (lookup == 0) {
                        // goto LABEL_574;
                    }
                    v89 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_574;
                    }
                    // goto LABEL_574;
                    if (Class.class == 0) {
                        // goto LABEL_574;
                    }
                    v91 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_574;
                    }
                    v91[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_574;
                    }
                    v91[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_574;
                    }
                    v91[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_574;
                    }
                    v98 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_574;
                    }
                    // goto LABEL_574;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_574;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_574;
                    }
                    v720 = v89.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_574;
                    }
                    // goto LABEL_574;
                    if (Class.class == 0) {
                        // goto LABEL_574;
                    }
                    v102 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_574;
                    }
                    v102[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_574;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_574;
                    }
                    v102[1] = Long.TYPE;
                    v102[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_574;
                    }
                    v111 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_574;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_574;
                    }
                    v113 = new Object[3];
                    v113[0] = v89;
                    v113[1] = "\u00fe";
                    v113[2] = v111;
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_574;
                    }
                    v717 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_574;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_574;
                    }
                    v717 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_574;
                    }
                    v117 = NewGlobalRef(v717);
                    v717 = sub_46EF4360ED20(a1, 11803, v117);
                }
                if (Object.class == 0) {
                    // goto LABEL_574;
                }
                v120 = new Object[3];
                v120[0] = v725;
                if (Long.class == 0) {
                    // goto LABEL_574;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_574;
                }
                v125 = Long.valueOf();
                v120[1] = v125;
                if (NativeSupport.hasException()) {
                    // goto LABEL_574;
                }
                v126 = Long.valueOf();
                v120[2] = v126;
                if (NativeSupport.hasException()) {
                    // goto LABEL_574;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_574;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_574;
                }
                v725 = InternalUtil.invokeSpread();
                if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                    // goto LABEL_574;
                }
                if (((int)(NativeSupport.raw(11806, v717))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_574;
                    }
                    if (lookup == 0) {
                        // goto LABEL_574;
                    }
                    v131 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_574;
                    }
                    // goto LABEL_574;
                    if (Class.class == 0) {
                        // goto LABEL_574;
                    }
                    v133 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_574;
                    }
                    v133[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_574;
                    }
                    v133[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_574;
                    }
                    v133[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_574;
                    }
                    v140 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_574;
                    }
                    // goto LABEL_574;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_574;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_574;
                    }
                    v720 = v131.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_574;
                    }
                    // goto LABEL_574;
                    if (Class.class == 0) {
                        // goto LABEL_574;
                    }
                    v144 = new Class[4];
                    if (Object.class == 0) {
                        // goto LABEL_574;
                    }
                    v144[0] = Object.class;
                    v144[1] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_574;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_574;
                    }
                    v144[2] = Long.TYPE;
                    v144[3] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_574;
                    }
                    v154 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_574;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_574;
                    }
                    v156 = new Object[3];
                    v156[0] = v131;
                    v156[1] = "\u00fe";
                    v156[2] = v154;
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_574;
                    }
                    v717 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_574;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_574;
                    }
                    v717 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_574;
                    }
                    v160 = NewGlobalRef(v717);
                    v717 = sub_46EF4360ED20(a1, 11806, v160);
                }
                if (Object.class == 0) {
                    // goto LABEL_574;
                }
                v164 = new Object[4];
                v164[0] = v725;
                v165 = env;
                NativeSupport.raw(a1, v164, 1, v726);
                if (Long.class == 0) {
                    // goto LABEL_574;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_574;
                }
                v170 = Long.valueOf();
                v164[2] = v170;
                if (NativeSupport.hasException()) {
                    // goto LABEL_574;
                }
                v171 = Long.valueOf();
                v164[3] = v171;
                if (NativeSupport.hasException()) {
                    // goto LABEL_574;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_574;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_574;
                }
                v725 = InternalUtil.invokeSpread();
                if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                    // goto LABEL_574;
                }
                if (((int)(NativeSupport.raw(11808, v717))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_497;
                    }
                    if (lookup == 0) {
                        // goto LABEL_497;
                    }
                    v176 = Object.lookup();
                    // goto LABEL_497;
                    v178 = env;
                    if (Class.class == 0) {
                        // goto LABEL_498;
                    }
                    v179 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v178 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_498;
                    }
                    NativeSupport.raw(a1, v179, 0, MethodHandles.Lookup.class);
                    v178 = env;
                    if (String.class == 0) {
                        // goto LABEL_498;
                    }
                    NativeSupport.raw(a1, v179, 1, String.class);
                    v178 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_498;
                    }
                    NativeSupport.raw(a1, v179, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_497;
                    }
                    v186 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_497;
                    }
                    // goto LABEL_497;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_497;
                    }
                    v188 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_546;
                    }
                    v697 = NativeSupport.raw(a1, aBxes);
                    v723 = v176.findStatic();
                    // goto LABEL_497;
                    v178 = env;
                    if (Class.class == 0) {
                        // goto LABEL_498;
                    }
                    v192 = NativeSupport.raw(a1, 2, Class.class, 0, v697, v186);
                    if (Long.class == 0) {
                        // goto LABEL_497;
                    }
                    v196 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_547;
                    }
                    v198 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v192[0] = v198;
                    v192[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_497;
                    }
                    v201 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_497;
                    }
                    v178 = env;
                    if (Object.class == 0) {
                        // goto LABEL_498;
                    }
                    v203 = NativeSupport.raw(a1, 3, Object.class, 0, v192);
                    v203[0] = v176;
                    v203[1] = "\u00d3";
                    v203[2] = v201;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_497;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_497;
                    }
                    v717 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_497;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_497;
                    }
                    v717 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_497;
                    }
                    v209 = NewGlobalRef(v717);
                    v717 = sub_46EF4360ED20(a1, 11808, v209);
                }
                v178 = env;
                if (Object.class == 0) {
                    // goto LABEL_498;
                }
                v211 = NativeSupport.raw(a1, 2, Object.class, 0, v164);
                if (Long.class == 0) {
                    // goto LABEL_497;
                }
                if (Long.class == 0) {
                    // goto LABEL_497;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_497;
                }
                v216 = Long.valueOf();
                v211[0] = v216;
                if (NativeSupport.hasException()) {
                    // goto LABEL_497;
                }
                v217 = Long.valueOf();
                v211[1] = v217;
                if (NativeSupport.hasException()) {
                    // goto LABEL_497;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_497;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_497;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_497;
                }
                v723 = InternalUtil.invokeSpread();
                v222 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_519;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_497;
                }
                if (((int)(NativeSupport.raw(11813, v717))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_497;
                    }
                    if (lookup == 0) {
                        // goto LABEL_497;
                    }
                    v225 = Object.lookup();
                    // goto LABEL_497;
                    v178 = env;
                    if (Class.class == 0) {
                        // goto LABEL_498;
                    }
                    v227 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v178 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_498;
                    }
                    NativeSupport.raw(a1, v227, 0, MethodHandles.Lookup.class);
                    v178 = env;
                    if (String.class == 0) {
                        // goto LABEL_498;
                    }
                    NativeSupport.raw(a1, v227, 1, String.class);
                    v178 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_498;
                    }
                    NativeSupport.raw(a1, v227, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_497;
                    }
                    v234 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_497;
                    }
                    // goto LABEL_497;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_497;
                    }
                    v188 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_546;
                    }
                    v699 = NativeSupport.raw(a1, aBxes);
                    v720 = v225.findStatic();
                    // goto LABEL_497;
                    v178 = env;
                    if (Class.class == 0) {
                        // goto LABEL_498;
                    }
                    v238 = NativeSupport.raw(a1, 3, Class.class, 0, v699, v234);
                    v178 = env;
                    if (Object.class == 0) {
                        // goto LABEL_498;
                    }
                    NativeSupport.raw(a1, v238, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_497;
                    }
                    v196 = env;
                    if (Long.TYPE == 0) {
                        // label LABEL_547:
                        v576 = NativeSupport.raw(a1);
                        // label LABEL_499:
                        v579 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_577;
                        }
                        if ((NativeSupport.raw(a1, v576, Pl.class)) == 0) {
                            // goto LABEL_578;
                        }
                        if (((int)(NativeSupport.raw(11821, v717))) != 0) {
                            // goto LABEL_502;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_557;
                        }
                        if (lookup == 0) {
                            // goto LABEL_557;
                        }
                        v598 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_516;
                        }
                        // goto LABEL_557;
                        v581 = env;
                        if (Class.class == 0) {
                            // goto LABEL_545;
                        }
                        v601 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v581 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_545;
                        }
                        NativeSupport.raw(a1, v601, 0, MethodHandles.Lookup.class);
                        v581 = env;
                        if (String.class == 0) {
                            // goto LABEL_545;
                        }
                        NativeSupport.raw(a1, v601, 1, String.class);
                        v581 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_545;
                        }
                        NativeSupport.raw(a1, v601, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_557;
                        }
                        v608 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // label LABEL_516:
                            v577 = NativeSupport.exceptionOccurred();
                            v579 = env;
                            if ((NativeSupport.raw(a1, v577, Pl.class)) != 0) {
                                // goto LABEL_560;
                            }
                            // goto LABEL_578;
                            // label LABEL_577:
                            NativeSupport.raw(a1);
                            // goto LABEL_578;
                        }
                        // label LABEL_557:
                        v596 = NativeSupport.exceptionOccurred();
                        // goto LABEL_558;
                        v610 = env;
                        if (self.findStatic == 0) {
                            v596 = NativeSupport.raw(a1);
                            // goto LABEL_558;
                        }
                        v711 = NativeSupport.raw(a1, aBxes);
                        v598.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_557;
                        }
                        if (Pl.class == 0) {
                            v651 = NativeSupport.exceptionOccurred();
                            // label LABEL_608:
                            Throw(v651);
                            // goto LABEL_574;
                        }
                        v615 = env;
                        if (Class.class == 0) {
                            // goto LABEL_609;
                        }
                        v616 = NativeSupport.raw(a1, 3, Class.class, 0, v711, v608);
                        v615 = env;
                        if (Object.class == 0) {
                            // goto LABEL_609;
                        }
                        NativeSupport.raw(a1, v616, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_544;
                        }
                        v621 = env;
                        if (Long.TYPE != 0) {
                            v624 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v616[1] = v624;
                            v616[2] = Long.TYPE;
                            if ((MethodType.class == 0) || (, v627 = MethodType.methodType(), NativeSupport.hasException())) {
                                // label LABEL_544:
                            } else {
                                v615 = env;
                                v629 = NativeSupport.raw(a1, 3, Object.class, 0, v616);
                                v629[0] = v598;
                                v629[1] = "\u00d3";
                                v629[2] = v627;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_544;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_544;
                                }
                                v717 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_544;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_544;
                                }
                                v717 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_544;
                                }
                                v689 = NewGlobalRef(v717);
                                v717 = sub_46EF4360ED20(a1, 11821, v689);
                                // label LABEL_502:
                                v581 = env;
                                v582 = NativeSupport.raw(a1, 3, Object.class, 0);
                                v582[0] = v577;
                                v588 = Long.valueOf();
                                v582[1] = v588;
                                v589 = Long.valueOf();
                                v582[2] = v589;
                                v593 = InternalUtil.invokeSpread();
                                v595 = env;
                                if (NativeSupport.hasException()) {
                                    v596 = NativeSupport.raw(a1);
                                    // goto LABEL_558;
                                }
                                if ((NativeSupport.raw(a1)) == 0) {
                                    if (v593 != 0) {
                                        Throw(v593);
                                        // goto LABEL_557;
                                    }
                                    v637 = env;
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    // goto LABEL_557;
                                    v596 = NativeSupport.raw(a1);
                                    // label LABEL_558:
                                    v579 = env;
                                    if ((NativeSupport.raw(a1, v596, Pl.class)) != 0) {
                                        // goto LABEL_560;
                                    }
                                    // label LABEL_578:
                                    Throw(v596);
                                    // goto LABEL_574;
                                    // goto LABEL_577;
                                }
                                // goto LABEL_557;
                                // label LABEL_545:
                                v596 = NativeSupport.raw(a1);
                                // goto LABEL_558;
                                // label LABEL_609:
                                v635 = NativeSupport.raw(a1);
                            }
                        } else {
                            v635 = NativeSupport.raw(a1);
                        }
                        if ((v635 instanceof Pl) == 0) {
                            // goto LABEL_578;
                        }
                        // label LABEL_560:
                        if (((int)(NativeSupport.raw(11824, v717))) != 0) {
                            // label LABEL_561:
                            v640 = new Object[3];
                            v640[0] = v635;
                            v646 = Long.valueOf();
                            v640[1] = v646;
                            v647 = Long.valueOf();
                            v640[2] = v647;
                            v651 = InternalUtil.invokeSpread();
                            if (v651 == 0) {
                                // goto LABEL_571;
                            }
                            // goto LABEL_608;
                        } else {
                            v654 = Object.lookup();
                            v656 = new Class[3];
                            v656[0] = MethodHandles.Lookup.class;
                            v656[1] = String.class;
                            v656[2] = MethodType.class;
                            v663 = MethodType.methodType();
                            v654.findStatic();
                            v668 = new Class[3];
                            v671 = env;
                            NativeSupport.raw(a1, v668, 0, Object.class);
                            v668[1] = Long.TYPE;
                            v668[2] = Long.TYPE;
                            v679 = MethodType.methodType();
                            v681 = new Object[3];
                            v681[0] = v654;
                            v681[1] = "\u00d3";
                            v681[2] = v679;
                            v717 = InternalUtil.invokeMethodHandle();
                            v717 = InternalUtil.spreadOf();
                            v687 = NewGlobalRef(v717);
                            v717 = sub_46EF4360ED20(a1, 11824, v687);
                            // goto LABEL_561;
                        }
                        // goto LABEL_574;
                    }
                    v244 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v238[1] = v244;
                    v238[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_497;
                    }
                    v247 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_497;
                    }
                    v178 = env;
                    if (Object.class == 0) {
                        // goto LABEL_498;
                    }
                    v249 = NativeSupport.raw(a1, 3, Object.class, 0, v238);
                    v249[0] = v225;
                    v249[1] = "\u00fe";
                    v249[2] = v247;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_497;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_497;
                    }
                    v717 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_497;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_497;
                    }
                    v717 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_497;
                    }
                    v255 = NewGlobalRef(v717);
                    v717 = sub_46EF4360ED20(a1, 11813, v255);
                }
                v178 = env;
                if (Object.class == 0) {
                    // goto LABEL_498;
                }
                v258 = NativeSupport.raw(a1, 3, Object.class, 0, v211);
                v258[0] = v723;
                if (Long.class == 0) {
                    // goto LABEL_497;
                }
                if (Long.class == 0) {
                    // goto LABEL_497;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_497;
                }
                v263 = Long.valueOf();
                v258[1] = v263;
                if (NativeSupport.hasException()) {
                    // goto LABEL_497;
                }
                v264 = Long.valueOf();
                v258[2] = v264;
                if (NativeSupport.hasException()) {
                    // goto LABEL_497;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_497;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_497;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_497;
                }
                v723 = InternalUtil.invokeSpread();
                v222 = env;
                if (NativeSupport.hasException()) {
                    // label LABEL_519:
                    v576 = NativeSupport.raw(a1);
                    // goto LABEL_499;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_497;
                }
                if (((int)(NativeSupport.raw(11817, v717))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_497;
                    }
                    if (lookup == 0) {
                        // goto LABEL_497;
                    }
                    v270 = Object.lookup();
                    // goto LABEL_497;
                    v178 = env;
                    if (Class.class == 0) {
                        // goto LABEL_498;
                    }
                    v272 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v178 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_498;
                    }
                    NativeSupport.raw(a1, v272, 0, MethodHandles.Lookup.class);
                    v178 = env;
                    if (String.class == 0) {
                        // goto LABEL_498;
                    }
                    NativeSupport.raw(a1, v272, 1, String.class);
                    v178 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_498;
                    }
                    NativeSupport.raw(a1, v272, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_497;
                    }
                    v279 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_497;
                    }
                    // goto LABEL_497;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_497;
                    }
                    v188 = env;
                    if (self.findStatic == 0) {
                        // label LABEL_546:
                        v576 = NativeSupport.raw(a1);
                        // goto LABEL_499;
                    }
                    NativeSupport.raw(a1, aBxes);
                    v720 = v270.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_497;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_497;
                    }
                    v196 = env;
                    if (Boolean.TYPE == 0) {
                        // goto LABEL_547;
                    }
                    NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                    v178 = env;
                    // label LABEL_498:
                    v576 = NativeSupport.raw(a1);
                    // goto LABEL_499;
                    NativeSupport.raw(a1, v286, 0, v287);
                    v286[1] = v287;
                    if (Long.class == 0) {
                        // goto LABEL_497;
                    }
                    v196 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_547;
                    }
                    v293 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v286[2] = v293;
                    v286[3] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_497;
                    }
                    v296 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_497;
                    }
                    v178 = env;
                    if (Object.class == 0) {
                        // goto LABEL_498;
                    }
                    v298 = NativeSupport.raw(a1, 3, Object.class, 0, v286, v279);
                    v298[0] = v270;
                    v298[1] = "\u00fe";
                    v298[2] = v296;
                    // label LABEL_497:
                    v576 = NativeSupport.exceptionOccurred();
                    // goto LABEL_499;
                    v304 = NewGlobalRef(v717);
                    v717 = sub_46EF4360ED20(a1, 11817, v304);
                }
                v178 = env;
                if (Object.class == 0) {
                    // goto LABEL_498;
                }
                v308 = NativeSupport.raw(a1, 4, Object.class, 0, v258);
                v308[0] = v723;
                v309 = env;
                NativeSupport.raw(a1, v308, 1, v725);
                if (Long.class == 0) {
                    // goto LABEL_497;
                }
                if (Long.class == 0) {
                    // goto LABEL_497;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_497;
                }
                v314 = Long.valueOf();
                v308[2] = v314;
                if (NativeSupport.hasException()) {
                    // goto LABEL_497;
                }
                v315 = Long.valueOf();
                v308[3] = v315;
                if (NativeSupport.hasException()) {
                    // goto LABEL_497;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_497;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_497;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_497;
                }
                v319 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_497;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_497;
                }
                if (self.booleanValue == 0) {
                    // goto LABEL_497;
                }
                v321 = v319.booleanValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_497;
                }
                if (v721) {
                    if (v321 != 0) {
                        // goto LABEL_548;
                    }
                } else {
                    if (v321 == 0) {
                        break;
                    }
                    if (self == 0) {
                        if (NullPointerException.class == 0) {
                            // goto LABEL_574;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_574;
                        }
                    }
                    if (uk.class == 0) {
                        // goto LABEL_574;
                    }
                    if (self.h == 0) {
                        // goto LABEL_574;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_574;
                    }
                    if (((int)(NativeSupport.raw(11826, v717))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_574;
                        }
                        if (lookup == 0) {
                            // goto LABEL_574;
                        }
                        v325 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_574;
                        }
                        // goto LABEL_574;
                        if (Class.class == 0) {
                            // goto LABEL_574;
                        }
                        v327 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_574;
                        }
                        v327[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_574;
                        }
                        v327[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_574;
                        }
                        v327[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_574;
                        }
                        v334 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_574;
                        }
                        // goto LABEL_574;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_574;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_574;
                        }
                        v720 = v325.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_574;
                        }
                        // goto LABEL_574;
                        if (Class.class == 0) {
                            // goto LABEL_574;
                        }
                        v339 = new Class[2];
                        if (Long.class == 0) {
                            // goto LABEL_574;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_574;
                        }
                        v339[0] = Long.TYPE;
                        v339[1] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_574;
                        }
                        v347 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_574;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_574;
                        }
                        v349 = new Object[3];
                        v349[0] = v325;
                        v349[1] = "J";
                        v349[2] = v347;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_574;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_574;
                        }
                        v717 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_574;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_574;
                        }
                        v717 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_574;
                        }
                        v355 = NewGlobalRef(v717);
                        v717 = sub_46EF4360ED20(a1, 11826, v355);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_574;
                    }
                    v357 = new Object[2];
                    if (Long.class == 0) {
                        // goto LABEL_574;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_574;
                    }
                    v362 = Long.valueOf();
                    v357[0] = v362;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_574;
                    }
                    v363 = Long.valueOf();
                    v357[1] = v363;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_574;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_574;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_574;
                    }
                    v720 = InternalUtil.invokeSpread();
                    if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                        // goto LABEL_574;
                    }
                    if (((int)(NativeSupport.raw(11827, v717))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_574;
                        }
                        if (lookup == 0) {
                            // goto LABEL_574;
                        }
                        v368 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_574;
                        }
                        // goto LABEL_574;
                        if (Class.class == 0) {
                            // goto LABEL_574;
                        }
                        v370 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_574;
                        }
                        v370[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_574;
                        }
                        v370[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_574;
                        }
                        v370[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_574;
                        }
                        v377 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_574;
                        }
                        // goto LABEL_574;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_574;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_574;
                        }
                        v727 = v368.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_574;
                        }
                        // goto LABEL_574;
                        if (Class.class == 0) {
                            // goto LABEL_574;
                        }
                        v381 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_574;
                        }
                        v381[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_574;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_574;
                        }
                        v381[1] = Long.TYPE;
                        v381[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_574;
                        }
                        v390 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_574;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_574;
                        }
                        v392 = new Object[3];
                        v392[0] = v368;
                        v392[1] = "\u00fe";
                        v392[2] = v390;
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_574;
                        }
                        v717 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_574;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_574;
                        }
                        v717 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_574;
                        }
                        v396 = NewGlobalRef(v717);
                        v717 = sub_46EF4360ED20(a1, 11827, v396);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_574;
                    }
                    v399 = new Object[3];
                    v399[0] = v720;
                    if (Long.class == 0) {
                        // goto LABEL_574;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_574;
                    }
                    v404 = Long.valueOf();
                    v399[1] = v404;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_574;
                    }
                    v405 = Long.valueOf();
                    v399[2] = v405;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_574;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_574;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_574;
                    }
                    v720 = InternalUtil.invokeSpread();
                    if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                        // goto LABEL_574;
                    }
                    if (((int)(NativeSupport.raw(11829, v717))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_574;
                        }
                        if (lookup == 0) {
                            // goto LABEL_574;
                        }
                        v410 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_574;
                        }
                        // goto LABEL_574;
                        if (Class.class == 0) {
                            // goto LABEL_574;
                        }
                        v412 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_574;
                        }
                        v412[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_574;
                        }
                        v412[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_574;
                        }
                        v412[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_574;
                        }
                        v419 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_574;
                        }
                        // goto LABEL_574;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_574;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_574;
                        }
                        v727 = v410.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_574;
                        }
                        // goto LABEL_574;
                        if (Class.class == 0) {
                            // goto LABEL_574;
                        }
                        v423 = new Class[4];
                        if (Object.class == 0) {
                            // goto LABEL_574;
                        }
                        v423[0] = Object.class;
                        v423[1] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_574;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_574;
                        }
                        v423[2] = Long.TYPE;
                        v423[3] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_574;
                        }
                        v433 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_574;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_574;
                        }
                        v435 = new Object[3];
                        v435[0] = v410;
                        v435[1] = "\u00fe";
                        v435[2] = v433;
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_574;
                        }
                        v717 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_574;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_574;
                        }
                        v717 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_574;
                        }
                        v439 = NewGlobalRef(v717);
                        v717 = sub_46EF4360ED20(a1, 11829, v439);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_574;
                    }
                    v442 = new Object[4];
                    v442[0] = v720;
                    v442[1] = v726;
                    if (Long.class == 0) {
                        // goto LABEL_574;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_574;
                    }
                    v447 = Long.valueOf();
                    v442[2] = v447;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_574;
                    }
                    v448 = Long.valueOf();
                    v442[3] = v448;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_574;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_574;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_574;
                    }
                    v720 = InternalUtil.invokeSpread();
                    if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                        // goto LABEL_574;
                    }
                    if (((int)(NativeSupport.raw(11830, v717))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_574;
                        }
                        if (lookup == 0) {
                            // goto LABEL_574;
                        }
                        v453 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_574;
                        }
                        // goto LABEL_574;
                        if (Class.class == 0) {
                            // goto LABEL_574;
                        }
                        v455 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_574;
                        }
                        v455[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_574;
                        }
                        v455[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_574;
                        }
                        v455[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_574;
                        }
                        v462 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_574;
                        }
                        // goto LABEL_574;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_574;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_574;
                        }
                        v727 = v453.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_574;
                        }
                        if (Boolean.class == 0) {
                            // goto LABEL_574;
                        }
                        if (Boolean.TYPE == 0) {
                            // goto LABEL_574;
                        }
                        if (Class.class == 0) {
                            // goto LABEL_574;
                        }
                        v469 = new Class[4];
                        if (Object.class == 0) {
                            // goto LABEL_574;
                        }
                        v469[0] = Object.class;
                        v469[1] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_574;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_574;
                        }
                        v469[2] = Long.TYPE;
                        v469[3] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_574;
                        }
                        v479 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_574;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_574;
                        }
                        v481 = new Object[3];
                        v481[0] = v453;
                        v481[1] = "\u00fe";
                        v481[2] = v479;
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_574;
                        }
                        v717 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_574;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_574;
                        }
                        v717 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_574;
                        }
                        v485 = NewGlobalRef(v717);
                        v717 = sub_46EF4360ED20(a1, 11830, v485);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_574;
                    }
                    v489 = new Object[4];
                    v489[0] = self.h;
                    v489[1] = v720;
                    if (Long.class == 0) {
                        // goto LABEL_574;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_574;
                    }
                    v494 = Long.valueOf();
                    v489[2] = v494;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_574;
                    }
                    v495 = Long.valueOf();
                    v489[3] = v495;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_574;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_574;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_574;
                    }
                    v499 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_574;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_574;
                    }
                    if (self.booleanValue == 0) {
                        // goto LABEL_574;
                    }
                    v501 = v499.booleanValue();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_574;
                    }
                    if (v501 != 0) {
                        // label LABEL_548:
                        if (0 == 0) {
                            return null;
                        }
                        v502 = env;
                        // goto LABEL_441;
                    }
                }
                if (((int)v668) != 0) {
                    if (0 >= 0xFF) {
                    } else {
                        v42 = 0 + 1;
                    }
                    v43 = Long.TYPE + 1;
                    if (((int)v731) != (Long.TYPE + 1)) {
                        continue;
                    }
                }
                break;
            }
        }
        if (0 != 0) {
            v502 = env;
            // label LABEL_441:
            NativeSupport.raw(a1, 0);
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef41243050  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef41243060  ((IJ)I)
    // lift confidence: low
    private static int a(int arg0, long arg1) {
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x426C;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (uk.c == 0) {
            // goto LABEL_206;
        }
        v158 = uk.c.get(v9);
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
        if (uk.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= uk.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(uk.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(uk.b, v40, 2);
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
        if (uk.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = uk.d.get(v158);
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
            if (((int)(NativeSupport.raw(11838, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 11838, v119);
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
            if (((int)(NativeSupport.raw(11839, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 11839, v125);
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
                        if (((int)(NativeSupport.raw(11843, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x6B0075002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 11843, v155);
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
            if (uk.class == 0) {
                // goto LABEL_185;
            }
            if (uk.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (uk.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, uk.class, uk.d);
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
        if (uk.c == 0) {
            // goto LABEL_206;
        }
        v158 = uk.c.putIfAbsent(v9);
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

    // native EA: 0x46ef41245370  ((IJIIJ)I)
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

    // native EA: 0x46ef41245440  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
    // lift confidence: low
    private static int a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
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
        v73 = uk.a(v73);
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

    // native EA: 0x46ef41246040  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite a(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (uk.class == 0) {
            v34 = NativeSupport.raw(a1);
            // goto LABEL_99;
        }
        v88 = NativeSupport.raw(a1, "a");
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
        if (((int)(NativeSupport.raw(11840, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 11840, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(11841, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 11841, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(11842, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 11842, v86);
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

    // native EA: 0x46ef412472b0  ((JJ)I)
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
        if (uk.class == 0) {
            // goto LABEL_138;
        }
        if (uk.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (uk.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= uk.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (uk.g[0] != 0) {
            // goto LABEL_7;
        }
        if (uk.class == 0) {
            // goto LABEL_138;
        }
        if (uk.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (uk.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= uk.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((uk.f[0] != 0) && ((uk.f[0] instanceof String) != 0)) {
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
                    v62 = ((-43) + ((v5 >> 35) & 0x7F)) + ((((-43) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = uk.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (uk.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = uk.f[0].toCharArray();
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
                        if (uk.class == 0) {
                            break;
                        }
                        if (uk.g == 0) {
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
                        if (uk.g == 0) {
                            // goto LABEL_135;
                        }
                        uk.g[(int)v6] = v50;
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

    // native EA: 0x46ef41248170  (()V)
    // lift confidence: low
    private static void a() {
            long v31;
            long v33;
            long v35;
            long v37;
            long v38;
            long v40;
            long v41;
            long v43;
            long v44;
            long v46;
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
            long v83;
            long v85;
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
            long v129;
            long v131;
            long v140;
            long v142;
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
            long v265;
            long v267;
            long v269;
            long v271;
            long v273;
            long v275;
            long v277;
            long v279;
            long v281;
            long v283;
            long v285;
            long v287;
            long v289;
            long v291;
            long v293;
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
            long v320;
            long v321;
            long v322;
            long v323;
            long v324;
            long v325;
            long v326;
            long v327;
            long v328;
            long v329;
            long v330;
            long v331;
            long v332;
            long v333;
            long v334;
            long v335;
            long v336;
            long v337;
            long v338;
            long v339;
            long v340;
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
            long v351;
            long v352;
            long v353;
            long v354;
            long v355;
            long v356;
            long v357;
            long v358;
            long v359;
            Object[] v459 = new Object[3];
            Object[] v462 = new Object[3];
            Object[] v464 = new Object[3];
            Object[] v466 = new Object[4];
            Object[] v468 = new Object[5];
            Object[] v471 = new Object[5];
            Object[] v474 = new Object[5];
            Object[] v477 = new Object[5];
            Object[] v480 = new Object[5];
            Object[] v483 = new Object[5];
            Object[] v486 = new Object[5];
            Object[] v489 = new Object[5];
            Object[] v491 = new Object[8];
            Object[] v504 = new Object[8];
            Object[] v517 = new Object[8];
            Object[] v530 = new Object[8];
            Object[] v533 = new Object[8];
            Object[] v546 = new Object[8];
            Object[] v549 = new Object[4];
            Object[] v550 = new Object[4];
            Object[] v551 = new Object[7];
            Object[] v553 = new Object[8];
            Object[] v555 = new Object[6];
            Object[] v556 = new Object[6];
            Object[] v557 = new Object[6];
            Object[] v558 = new Object[6];
            Object[] v559 = new Object[6];
            Object[] v560 = new Object[6];
            Object[] v561 = new Object[6];
            Object[] v562 = new Object[6];
            Object[] v563 = new Object[6];
            Object[] v564 = new Object[6];
            Object[] v565 = new Object[11];
            Object[] v567 = new Object[21];

        if (((int)(NativeSupport.raw(11844, v359))) != 0) {
            if (uk.f != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v31 = NativeSupport.newString(&0x2003400700025);
            v359 = v31.intern();
            v33 = NewGlobalRef(v359);
            v359 = sub_46EF4360ED20(env, 11844, v33);
            if (uk.f != 0) {
                // label LABEL_7:
                uk.f[0] = v359;
                if (((int)(NativeSupport.raw(11846, v358))) != 0) {
                } else {
                    __rdtsc();
                    v35 = NativeSupport.newString(&0x75007900390048);
                    v358 = v35.intern();
                    v37 = NewGlobalRef(v358);
                    v358 = sub_46EF4360ED20(env, 11846, v37);
                }
                uk.f[1] = v358;
                if (((int)(NativeSupport.raw(11847, v357))) != 0) {
                } else {
                    __rdtsc();
                    v38 = NativeSupport.newString(&0x3B0033001F0004);
                    v357 = v38.intern();
                    v40 = NewGlobalRef(v357);
                    v357 = sub_46EF4360ED20(env, 11847, v40);
                }
                uk.f[2] = v357;
                if (((int)(NativeSupport.raw(11849, v356))) != 0) {
                } else {
                    __rdtsc();
                    v41 = NativeSupport.newString(&0xF005F004E0056);
                    v356 = v41.intern();
                    v43 = NewGlobalRef(v356);
                    v356 = sub_46EF4360ED20(env, 11849, v43);
                }
                uk.f[3] = v356;
                uk.f[4] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(11854, v355))) != 0) {
                    if (uk.g != 0) {
                        // label LABEL_26:
                        uk.g[4] = v355;
                        if (((int)(NativeSupport.raw(11857, v354))) != 0) {
                        } else {
                            __rdtsc();
                            v47 = NativeSupport.newString(&0x5A006F006A001C);
                            v354 = v47.intern();
                            v49 = NewGlobalRef(v354);
                            v354 = sub_46EF4360ED20(env, 11857, v49);
                        }
                        uk.f[5] = v354;
                        if (((int)(NativeSupport.raw(11861, v353))) != 0) {
                        } else {
                            __rdtsc();
                            v50 = NativeSupport.newString(&0x17000A00390037);
                            v353 = v50.intern();
                            v52 = NewGlobalRef(v353);
                            v353 = sub_46EF4360ED20(env, 11861, v52);
                        }
                        uk.f[6] = v353;
                        if (((int)(NativeSupport.raw(11862, v352))) != 0) {
                        } else {
                            __rdtsc();
                            v53 = NativeSupport.newString(&0x7A0030003A0035);
                            v352 = v53.intern();
                            v55 = NewGlobalRef(v352);
                            v352 = sub_46EF4360ED20(env, 11862, v55);
                        }
                        uk.f[7] = v352;
                        if (((int)(NativeSupport.raw(11863, v351))) != 0) {
                        } else {
                            __rdtsc();
                            v56 = NativeSupport.newString(&0x37005900500070);
                            v351 = v56.intern();
                            v58 = NewGlobalRef(v351);
                            v351 = sub_46EF4360ED20(env, 11863, v58);
                        }
                        uk.f[8] = v351;
                        if (((int)(NativeSupport.raw(11864, v350))) != 0) {
                        } else {
                            __rdtsc();
                            v59 = NativeSupport.newString(&0x340071006A0025);
                            v350 = v59.intern();
                            v61 = NewGlobalRef(v350);
                            v350 = sub_46EF4360ED20(env, 11864, v61);
                        }
                        uk.f[9] = v350;
                        if (((int)(NativeSupport.raw(11865, v349))) != 0) {
                        } else {
                            __rdtsc();
                            v62 = NativeSupport.newString(&0x79007B0034006B);
                            v349 = v62.intern();
                            v64 = NewGlobalRef(v349);
                            v349 = sub_46EF4360ED20(env, 11865, v64);
                        }
                        uk.f[10] = v349;
                        if (((int)(NativeSupport.raw(11869, v348))) != 0) {
                        } else {
                            __rdtsc();
                            v65 = NativeSupport.newString(&0x6E001F000C0024);
                            v348 = v65.intern();
                            v67 = NewGlobalRef(v348);
                            v348 = sub_46EF4360ED20(env, 11869, v67);
                        }
                        uk.f[11] = v348;
                        if (((int)(NativeSupport.raw(11870, v347))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v68 = NativeSupport.newString(&0x2100570008000F);
                            v347 = v68.intern();
                            v70 = NewGlobalRef(v347);
                            v347 = sub_46EF4360ED20(env, 11870, v70);
                        }
                        uk.f[12] = v347;
                        if (((int)(NativeSupport.raw(11871, v346))) != 0) {
                        } else {
                            __rdtsc();
                            v71 = NativeSupport.newString(&0x260055001F007C);
                            v346 = v71.intern();
                            v73 = NewGlobalRef(v346);
                            v346 = sub_46EF4360ED20(env, 11871, v73);
                        }
                        uk.f[13] = v346;
                        if (((int)(NativeSupport.raw(11872, v345))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v74 = NativeSupport.newString(&0x1B007900470031);
                            v345 = v74.intern();
                            v76 = NewGlobalRef(v345);
                            v345 = sub_46EF4360ED20(env, 11872, v76);
                        }
                        uk.f[14] = v345;
                        if (((int)(NativeSupport.raw(11873, v344))) != 0) {
                        } else {
                            __rdtsc();
                            v77 = NativeSupport.newString(&0xB004A00200046);
                            v344 = v77.intern();
                            v79 = NewGlobalRef(v344);
                            v344 = sub_46EF4360ED20(env, 11873, v79);
                        }
                        uk.f[15] = v344;
                        if (((int)(NativeSupport.raw(11874, v343))) != 0) {
                        } else {
                            __rdtsc();
                            v80 = NativeSupport.newString(&0x7A001000670019);
                            v343 = v80.intern();
                            v82 = NewGlobalRef(v343);
                            v343 = sub_46EF4360ED20(env, 11874, v82);
                        }
                        uk.f[16] = v343;
                        if (((int)(NativeSupport.raw(11875, v342))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v83 = NativeSupport.newString(&0x2F006E0022004D);
                            v342 = v83.intern();
                            v85 = NewGlobalRef(v342);
                            v342 = sub_46EF4360ED20(env, 11875, v85);
                        }
                        uk.f[17] = v342;
                        if (((int)(NativeSupport.raw(11879, v341))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v86 = NativeSupport.newString(stack);
                            v341 = v86.intern();
                            v88 = NewGlobalRef(v341);
                            v341 = sub_46EF4360ED20(env, 11879, v88);
                        }
                        uk.f[18] = v341;
                        if (((int)(NativeSupport.raw(11883, v340))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v90 = NativeSupport.newString(&0x43003E0057003E);
                            v340 = v90.intern();
                            v92 = NewGlobalRef(v340);
                            v340 = sub_46EF4360ED20(env, 11883, v92);
                        }
                        uk.f[19] = v340;
                        if (((int)(NativeSupport.raw(11884, v339))) != 0) {
                        } else {
                            __rdtsc();
                            v94 = NativeSupport.newString(&0x12005F006F0015);
                            v339 = v94.intern();
                            v96 = NewGlobalRef(v339);
                            v339 = sub_46EF4360ED20(env, 11884, v96);
                        }
                        uk.f[20] = v339;
                        if (((int)(NativeSupport.raw(11885, v338))) != 0) {
                        } else {
                            __rdtsc();
                            v98 = NativeSupport.newString(&0x28005C00530079);
                            v338 = v98.intern();
                            v100 = NewGlobalRef(v338);
                            v338 = sub_46EF4360ED20(env, 11885, v100);
                        }
                        uk.f[21] = v338;
                        if (((int)(NativeSupport.raw(11895, v337))) != 0) {
                        } else {
                            __rdtsc();
                            v102 = NativeSupport.newString(&4587618);
                            v337 = v102.intern();
                            v104 = NewGlobalRef(v337);
                            v337 = sub_46EF4360ED20(env, 11895, v104);
                        }
                        uk.f[22] = v337;
                        if (((int)(NativeSupport.raw(11904, v336))) != 0) {
                        } else {
                            __rdtsc();
                            v106 = NativeSupport.newString(&0x7E001B007B0030);
                            v336 = v106.intern();
                            v108 = NewGlobalRef(v336);
                            v336 = sub_46EF4360ED20(env, 11904, v108);
                        }
                        uk.f[23] = v336;
                        if (((int)(NativeSupport.raw(11906, v335))) != 0) {
                        } else {
                            __rdtsc();
                            v110 = NativeSupport.newString(&0x4A0066007B006D);
                            v335 = v110.intern();
                            v112 = NewGlobalRef(v335);
                            v335 = sub_46EF4360ED20(env, 11906, v112);
                        }
                        uk.f[24] = v335;
                        if (((int)(NativeSupport.raw(11907, v334))) != 0) {
                        } else {
                            __rdtsc();
                            v114 = NativeSupport.newString(&0x7002D0036003D);
                            v334 = v114.intern();
                            v116 = NewGlobalRef(v334);
                            v334 = sub_46EF4360ED20(env, 11907, v116);
                        }
                        uk.f[25] = v334;
                        if (((int)(NativeSupport.raw(11908, v333))) != 0) {
                        } else {
                            __rdtsc();
                            v118 = NativeSupport.newString(&0x5003800670029);
                            v333 = v118.intern();
                            v120 = NewGlobalRef(v333);
                            v333 = sub_46EF4360ED20(env, 11908, v120);
                        }
                        uk.f[26] = v333;
                        uk.f[27] = Double.TYPE;
                        if (((int)(NativeSupport.raw(11909, v332))) == 0) {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v129 = NativeSupport.newString(stack);
                            v332 = v129.intern();
                            v131 = NewGlobalRef(v332);
                            v332 = sub_46EF4360ED20(env, 11909, v131);
                        }
                        if (uk.g != 0) {
                            uk.g[27] = v332;
                            uk.f[28] = Float.TYPE;
                            if (((int)(NativeSupport.raw(11913, v331))) == 0) {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v140 = NativeSupport.newString(stack);
                                v331 = v140.intern();
                                v142 = NewGlobalRef(v331);
                                v331 = sub_46EF4360ED20(env, 11913, v142);
                            }
                            if (uk.g != 0) {
                                uk.g[28] = v331;
                                uk.f[29] = Void.TYPE;
                                if (((int)(NativeSupport.raw(11918, v330))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v151 = NativeSupport.newString(stack);
                                    v330 = v151.intern();
                                    v153 = NewGlobalRef(v330);
                                    v330 = sub_46EF4360ED20(env, 11918, v153);
                                }
                                if (uk.g != 0) {
                                    uk.g[29] = v330;
                                    if (((int)(NativeSupport.raw(11919, v329))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v155 = NativeSupport.newString(&0x79004A0057003A);
                                        v329 = v155.intern();
                                        v157 = NewGlobalRef(v329);
                                        v329 = sub_46EF4360ED20(env, 11919, v157);
                                    }
                                    uk.f[30] = v329;
                                    if (((int)(NativeSupport.raw(11920, v328))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v159 = NativeSupport.newString(&0x450029004D0038);
                                        v328 = v159.intern();
                                        v161 = NewGlobalRef(v328);
                                        v328 = sub_46EF4360ED20(env, 11920, v161);
                                    }
                                    uk.f[31] = v328;
                                    if (((int)(NativeSupport.raw(11921, v327))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v163 = NativeSupport.newString(stack);
                                        v327 = v163.intern();
                                        v165 = NewGlobalRef(v327);
                                        v327 = sub_46EF4360ED20(env, 11921, v165);
                                    }
                                    uk.f[32] = v327;
                                    if (((int)(NativeSupport.raw(11923, v326))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v167 = NativeSupport.newString(stack);
                                        v326 = v167.intern();
                                        v169 = NewGlobalRef(v326);
                                        v326 = sub_46EF4360ED20(env, 11923, v169);
                                    }
                                    uk.f[33] = v326;
                                    if (((int)(NativeSupport.raw(11925, v325))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v171 = NativeSupport.newString(stack);
                                        v325 = v171.intern();
                                        v173 = NewGlobalRef(v325);
                                        v325 = sub_46EF4360ED20(env, 11925, v173);
                                    }
                                    uk.f[34] = v325;
                                    if (((int)(NativeSupport.raw(11926, v324))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v175 = NativeSupport.newString(stack);
                                        v324 = v175.intern();
                                        v177 = NewGlobalRef(v324);
                                        v324 = sub_46EF4360ED20(env, 11926, v177);
                                    }
                                    uk.f[35] = v324;
                                    if (((int)(NativeSupport.raw(11927, v323))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v179 = NativeSupport.newString(stack);
                                        v323 = v179.intern();
                                        v181 = NewGlobalRef(v323);
                                        v323 = sub_46EF4360ED20(env, 11927, v181);
                                    }
                                    uk.f[36] = v323;
                                    if (((int)(NativeSupport.raw(11929, v322))) != 0) {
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
                                        v183 = NativeSupport.newString(stack);
                                        v322 = v183.intern();
                                        v185 = NewGlobalRef(v322);
                                        v322 = sub_46EF4360ED20(env, 11929, v185);
                                    }
                                    uk.f[37] = v322;
                                    if (((int)(NativeSupport.raw(11931, v321))) != 0) {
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
                                        v187 = NativeSupport.newString(&0x3F00360047006C);
                                        v321 = v187.intern();
                                        v189 = NewGlobalRef(v321);
                                        v321 = sub_46EF4360ED20(env, 11931, v189);
                                    }
                                    uk.f[38] = v321;
                                    if (((int)(NativeSupport.raw(11932, v320))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v191 = NativeSupport.newString(stack);
                                        v320 = v191.intern();
                                        v193 = NewGlobalRef(v320);
                                        v320 = sub_46EF4360ED20(env, 11932, v193);
                                    }
                                    uk.f[39] = v320;
                                    if (((int)(NativeSupport.raw(11934, v319))) != 0) {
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
                                        v195 = NativeSupport.newString(stack);
                                        v319 = v195.intern();
                                        v197 = NewGlobalRef(v319);
                                        v319 = sub_46EF4360ED20(env, 11934, v197);
                                    }
                                    uk.f[40] = v319;
                                    if (((int)(NativeSupport.raw(11935, v318))) != 0) {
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
                                        v199 = NativeSupport.newString(stack);
                                        v318 = v199.intern();
                                        v201 = NewGlobalRef(v318);
                                        v318 = sub_46EF4360ED20(env, 11935, v201);
                                    }
                                    uk.f[41] = v318;
                                    if (((int)(NativeSupport.raw(11937, v317))) != 0) {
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
                                        v203 = NativeSupport.newString(&0x7C003C00010069);
                                        v317 = v203.intern();
                                        v205 = NewGlobalRef(v317);
                                        v317 = sub_46EF4360ED20(env, 11937, v205);
                                    }
                                    uk.f[42] = v317;
                                    if (((int)(NativeSupport.raw(11938, v316))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v207 = NativeSupport.newString(stack);
                                        v316 = v207.intern();
                                        v209 = NewGlobalRef(v316);
                                        v316 = sub_46EF4360ED20(env, 11938, v209);
                                    }
                                    uk.f[43] = v316;
                                    if (((int)(NativeSupport.raw(11940, v315))) != 0) {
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
                                        v211 = NativeSupport.newString(stack);
                                        v315 = v211.intern();
                                        v213 = NewGlobalRef(v315);
                                        v315 = sub_46EF4360ED20(env, 11940, v213);
                                    }
                                    uk.f[44] = v315;
                                    if (((int)(NativeSupport.raw(11943, v314))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v215 = NativeSupport.newString(stack);
                                        v314 = v215.intern();
                                        v217 = NewGlobalRef(v314);
                                        v314 = sub_46EF4360ED20(env, 11943, v217);
                                    }
                                    uk.f[45] = v314;
                                    if (((int)(NativeSupport.raw(11944, v313))) != 0) {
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
                                        v219 = NativeSupport.newString(stack);
                                        v313 = v219.intern();
                                        v221 = NewGlobalRef(v313);
                                        v313 = sub_46EF4360ED20(env, 11944, v221);
                                    }
                                    uk.f[46] = v313;
                                    if (((int)(NativeSupport.raw(11947, v312))) != 0) {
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
                                        v223 = NativeSupport.newString(stack);
                                        v312 = v223.intern();
                                        v225 = NewGlobalRef(v312);
                                        v312 = sub_46EF4360ED20(env, 11947, v225);
                                    }
                                    uk.f[47] = v312;
                                    if (((int)(NativeSupport.raw(11948, v311))) != 0) {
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
                                        v227 = NativeSupport.newString(&0x31002400400002);
                                        v311 = v227.intern();
                                        v229 = NewGlobalRef(v311);
                                        v311 = sub_46EF4360ED20(env, 11948, v229);
                                    }
                                    uk.f[48] = v311;
                                    if (((int)(NativeSupport.raw(11949, v310))) != 0) {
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
                                        v231 = NativeSupport.newString(stack);
                                        v310 = v231.intern();
                                        v233 = NewGlobalRef(v310);
                                        v310 = sub_46EF4360ED20(env, 11949, v233);
                                    }
                                    uk.f[49] = v310;
                                    if (((int)(NativeSupport.raw(11950, v309))) != 0) {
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
                                        v235 = NativeSupport.newString(&0x31004400070069);
                                        v309 = v235.intern();
                                        v237 = NewGlobalRef(v309);
                                        v309 = sub_46EF4360ED20(env, 11950, v237);
                                    }
                                    uk.f[50] = v309;
                                    if (((int)(NativeSupport.raw(11955, v308))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v239 = NativeSupport.newString(stack);
                                        v308 = v239.intern();
                                        v241 = NewGlobalRef(v308);
                                        v308 = sub_46EF4360ED20(env, 11955, v241);
                                    }
                                    uk.f[51] = v308;
                                    if (((int)(NativeSupport.raw(11957, v307))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v243 = NativeSupport.newString(stack);
                                        v307 = v243.intern();
                                        v245 = NewGlobalRef(v307);
                                        v307 = sub_46EF4360ED20(env, 11957, v245);
                                    }
                                    uk.f[52] = v307;
                                    if (((int)(NativeSupport.raw(11960, v306))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v247 = NativeSupport.newString(stack);
                                        v306 = v247.intern();
                                        v249 = NewGlobalRef(v306);
                                        v306 = sub_46EF4360ED20(env, 11960, v249);
                                    }
                                    uk.f[53] = v306;
                                    if (((int)(NativeSupport.raw(11961, v305))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v251 = NativeSupport.newString(stack);
                                        v305 = v251.intern();
                                        v253 = NewGlobalRef(v305);
                                        v305 = sub_46EF4360ED20(env, 11961, v253);
                                    }
                                    uk.f[54] = v305;
                                    if (((int)(NativeSupport.raw(11963, v304))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v255 = NativeSupport.newString(stack);
                                        v304 = v255.intern();
                                        v257 = NewGlobalRef(v304);
                                        v304 = sub_46EF4360ED20(env, 11963, v257);
                                    }
                                    uk.f[55] = v304;
                                    if (((int)(NativeSupport.raw(11964, v303))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v259 = NativeSupport.newString(stack);
                                        v303 = v259.intern();
                                        v261 = NewGlobalRef(v303);
                                        v303 = sub_46EF4360ED20(env, 11964, v261);
                                    }
                                    uk.f[56] = v303;
                                    if (((int)(NativeSupport.raw(11966, v302))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v263 = NativeSupport.newString(stack);
                                        v302 = v263.intern();
                                        v265 = NewGlobalRef(v302);
                                        v302 = sub_46EF4360ED20(env, 11966, v265);
                                    }
                                    uk.f[57] = v302;
                                    if (((int)(NativeSupport.raw(11968, v301))) != 0) {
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
                                        v267 = NativeSupport.newString(stack);
                                        v301 = v267.intern();
                                        v269 = NewGlobalRef(v301);
                                        v301 = sub_46EF4360ED20(env, 11968, v269);
                                    }
                                    uk.f[58] = v301;
                                    if (((int)(NativeSupport.raw(11969, v300))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v271 = NativeSupport.newString(stack);
                                        v300 = v271.intern();
                                        v273 = NewGlobalRef(v300);
                                        v300 = sub_46EF4360ED20(env, 11969, v273);
                                    }
                                    uk.f[59] = v300;
                                    if (((int)(NativeSupport.raw(11971, v299))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v275 = NativeSupport.newString(stack);
                                        v299 = v275.intern();
                                        v277 = NewGlobalRef(v299);
                                        v299 = sub_46EF4360ED20(env, 11971, v277);
                                    }
                                    uk.f[60] = v299;
                                    if (((int)(NativeSupport.raw(11972, v298))) != 0) {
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
                                        v279 = NativeSupport.newString(stack);
                                        v298 = v279.intern();
                                        v281 = NewGlobalRef(v298);
                                        v298 = sub_46EF4360ED20(env, 11972, v281);
                                    }
                                    uk.f[61] = v298;
                                    if (((int)(NativeSupport.raw(11975, v297))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v283 = NativeSupport.newString(stack);
                                        v297 = v283.intern();
                                        v285 = NewGlobalRef(v297);
                                        v297 = sub_46EF4360ED20(env, 11975, v285);
                                    }
                                    uk.f[62] = v297;
                                    if (((int)(NativeSupport.raw(11977, v296))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v287 = NativeSupport.newString(stack);
                                        v296 = v287.intern();
                                        v289 = NewGlobalRef(v296);
                                        v296 = sub_46EF4360ED20(env, 11977, v289);
                                    }
                                    uk.f[63] = v296;
                                    if (((int)(NativeSupport.raw(11979, v295))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v291 = NativeSupport.newString(stack);
                                        v295 = v291.intern();
                                        v293 = NewGlobalRef(v295);
                                        v295 = sub_46EF4360ED20(env, 11979, v293);
                                    }
                                    uk.f[64] = v295;
                                    return;
                                }
        }
        }
                        // label LABEL_254:
                        return;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v44 = NativeSupport.newString(stack);
                    v355 = v44.intern();
                    v46 = NewGlobalRef(v355);
                    v355 = sub_46EF4360ED20(env, 11854, v46);
                    if (uk.g != 0) {
                        // goto LABEL_26;
                    }
                }
                // goto LABEL_254;
            }
        }
        // goto LABEL_254;
    }

    // native EA: 0x46ef4124ec10  ((JJ)Ljava/lang/Class;)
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

        v53 = uk.a(arg0);
        v54 = v53;
        if (uk.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= uk.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((uk.f[0] == 0) || (v15 = uk.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((uk.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (uk.class == 0) {
            // goto LABEL_41;
        }
        if (uk.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (uk.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, uk.class, uk.g);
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
        if (uk.class == 0) {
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
        if (uk.class == 0) {
            // goto LABEL_41;
        }
        if (uk.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, uk.class, uk.f);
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

    // native EA: 0x46ef4124f3f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef4124f870  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (uk.class == 0) {
            // goto LABEL_4;
        }
        if (uk.a == 0) {
            // goto LABEL_4;
        }
        v30 = uk.a(arg0);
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
                if (uk.class == 0) {
                    // goto LABEL_4;
                }
                if (uk.b == 0) {
                    // goto LABEL_4;
                }
                v30 = uk.b(v30);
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

    // native EA: 0x46ef4124fc50  ((JJ)Ljava/lang/reflect/Field;)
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

        if (uk.class == 0) {
            // goto LABEL_4;
        }
        if (uk.a == 0) {
            // goto LABEL_4;
        }
        v150 = uk.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uk.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (uk.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= uk.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (uk.f[0] != 0) {
            v16 = uk.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (uk.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (uk.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < uk.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (uk.g[0] != 0) {
                        v150 = uk.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (uk.g[0] != 0) {
                            v150 = uk.g[0].substring(v151);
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
                            if (uk.class == 0) {
                                // goto LABEL_4;
                            }
                            if (uk.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = uk.b(v150);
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
                            if (uk.g[0] != 0) {
                                v150 = uk.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (uk.g[0] != 0) {
                                    v150 = uk.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (uk.g[0] != 0) {
                                        v150 = uk.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = uk.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (uk.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = uk.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (uk.f == 0) {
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
                                                if (uk.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                uk.f[(int)v151] = v124;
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
                                                        if (uk.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (uk.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = uk.b(v150);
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
                                            if (uk.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = uk.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(11889, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 11889, v94);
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
                                                if (((int)(NativeSupport.raw(11891, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 11891, v148);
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
                                            if (uk.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = uk.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = uk.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (uk.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (uk.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = uk.b(&0x802EFD78AA604);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = uk.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (uk.class == 0) {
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
        v108 = uk.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (uk.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = uk.f[0].getKey();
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

    // native EA: 0x46ef41251c30  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef412523b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (uk.class == 0) {
            // goto LABEL_4;
        }
        if (uk.a == 0) {
            // goto LABEL_4;
        }
        v37 = uk.a(arg0);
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
                if (uk.class == 0) {
                    // goto LABEL_4;
                }
                if (uk.b == 0) {
                    // goto LABEL_4;
                }
                v37 = uk.b(v37);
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

    // native EA: 0x46ef41252810  ((JJ)Ljava/lang/reflect/Method;)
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

        if (uk.class == 0) {
            // goto LABEL_4;
        }
        if (uk.a == 0) {
            // goto LABEL_4;
        }
        v315 = uk.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uk.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (uk.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= uk.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((uk.f[0] == 0) || (v16 = uk.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = uk.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (uk.f[0] != 0) {
                v315 = uk.f[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.g == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.g.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].substring(v316);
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
        if (uk.class == 0) {
            // goto LABEL_4;
        }
        if (uk.b == 0) {
            // goto LABEL_4;
        }
        v315 = uk.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.g[0].substring(v316);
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
                if (uk.class == 0) {
                    // goto LABEL_4;
                }
                if (uk.b == 0) {
                    // goto LABEL_4;
                }
                v315 = uk.b(v315);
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
        if (uk.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (uk.a == 0) {
                // goto LABEL_4;
            }
            v315 = uk.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.g[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(11914, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 11914, v105);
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
            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.g[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = uk.b(&0x802EFD78AA604);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.g[0].getInterfaces();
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
                            if (uk.class == 0) {
                                // goto LABEL_4;
                            }
                            if (uk.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = uk.b(v315);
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
                        if (uk.f == 0) {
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
                        if (uk.f == 0) {
                            // goto LABEL_289;
                        }
                        uk.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(11915, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 11915, v172);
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
                        if (((int)(NativeSupport.raw(11916, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 11916, v197);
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
                        if (uk.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = uk.f[0].getName();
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
                        if (uk.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = uk.f[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.g[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.g[0][0];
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
                                if (((int)(NativeSupport.raw(11922, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 11922, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.g[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.g[0].toString();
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
                        if (uk.class == 0) {
                            // goto LABEL_4;
                        }
                        if (uk.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = uk.b(&0x802EFD78AA604);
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
            if (uk.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.f == 0) {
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
        if (Class.f == 0) {
            // goto LABEL_289;
        }
        Class.f[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef41255d30  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 216) {
            if ((((int)v138) != 74) && (((int)v138) != 83)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 223) || (((int)v138) == 217)) {
            // label LABEL_11:
            if (uk.class == 0) {
                // goto LABEL_22;
            }
            if (uk.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (uk.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, uk.class, uk.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (uk.f == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, uk.class, uk.f);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (uk.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, uk.class, uk.a, arg4);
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
                        case 74:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 217:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 223:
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
        if (uk.class == 0) {
            // goto LABEL_22;
        }
        if (uk.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, uk.class, uk.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (uk.f == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, uk.class, uk.f);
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
        if (uk.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, uk.class, uk.a, arg4);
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
                                if (v138 == 211) {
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
        if (((int)(NativeSupport.raw(11942, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 11942, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(11945, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 11945, v110);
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
        if (((int)(NativeSupport.raw(11946, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 11946, v113);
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

    // native EA: 0x46ef41257b50  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = uk.a(arg0);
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

    // native EA: 0x46ef412581d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (uk.class == 0) {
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
        if (uk.class == 0) {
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
        if (((int)(NativeSupport.raw(11951, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 11951, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(11953, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 11953, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(11954, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 11954, v79);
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
            super.<init>(v86, uk.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef41259380  (()V)
    // lift confidence: low
    private static void _eb6f94efe1ce6ba6e775d948939ebc76() {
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
            int v59;
            long v66;
            long v71;
            long v73;
            long v74;
            long v76;
            long v85;
            long v86;
            long v88;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            long v106;
            long v108;
            int v109;
            int v117;
            int v122;
            int v124;
            int v126;
            long v128;
            int v129;
            long v131;
            int v132;
            long v134;
            int v135;
            long v137;
            int v138;
            int v140;
            int v144;
            long v145;
            int v146;
            long v147;
            int v148;
            long v149;
            int v150;
            long v151;
            int v152;
            long v153;
            int v154;
            long v155;
            int v156;
            long v157;
            int v158;
            long v159;
            int v160;
            long v167;
            long v172;
            long v174;
            long v177;
            long v178;
            long v180;
            long v183;
            long v185;
            long v187;
            long v189;
            long v191;
            long v193;
            long v195;
            long v197;
            int v200;
            int v202;
            long v211;
            long v218;
            long v219;
            long v220;
            long v221;
            long v237;
            long v239;
            long v240;
            long v241;
            long v242;
            long v243;
            long v244;
            int v273;
            Object[] v274 = new Object[2];
            Object[] v276 = new Object[2];
            Object[] v278 = new Object[4];
            Object[] v280 = new Object[4];
            Object[] v281 = new Object[55];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v218 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v218 == 0) {
            // goto LABEL_235;
        }
        v218 = v218.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.SA == 0) {
            // goto LABEL_4;
        }
        v218 = odd.SA(v218);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uk.class == 0) {
            // goto LABEL_4;
        }
        if (uk.a == 0) {
            // goto LABEL_4;
        }
        uk.a = v218;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v218 = 65;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v218 = new Object[(int)v218];
        if (v218 == 0) {
            // goto LABEL_4;
        }
        if (uk.f == 0) {
            // goto LABEL_4;
        }
        uk.f = v218;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v218 = 65;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v218 = new String[(int)v218];
        if (v218 == 0) {
            // goto LABEL_4;
        }
        if (uk.g == 0) {
            // goto LABEL_4;
        }
        uk.g = v218;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uk.a == 0) {
            // goto LABEL_4;
        }
        uk.a();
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
        v220.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_235;
        }
        super.<init>(v220);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uk.class == 0) {
            // goto LABEL_4;
        }
        if (uk.d == 0) {
            // goto LABEL_4;
        }
        uk.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uk.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = uk.a ^ 0x3B526157C653;
        if (((int)(NativeSupport.raw(11952, v244))) != 0) {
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
            v244 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v244);
            v31 = sub_46EF4360ED20(env, 11952, v51);
        }
        v218 = Cipher.getInstance(v31);
        v219 = (int)(((int)(v218 >>> 32)) >>> 32);
        v219 = 2;
        if (((int)(NativeSupport.raw(11956, v243))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v243 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v243);
            v36 = sub_46EF4360ED20(env, 11956, v54);
        }
        v220.m256i_i64[0] = v36;
        v220.m256i_i64[0] = SecretKeyFactory.getInstance(v220);
        v220.m256i_i32[2] = 8;
        v40 = new byte[8];
        v220.m256i_i64[1] = v40;
        if (v40 != 0) {
            v220.m256i_i64[2] = v40;
            v220.m256i_i32[6] = 0;
            v42 = HIBYTE(uk.a);
            v221 = (int)(((int)(v42 >>> 32)) >>> 32);
            v221 = (byte)v42;
            if ((v220.m256i_i32[6] >= v40.length) || (v220.m256i_i32[6] < 0)) {
                // label LABEL_223:
                // goto LABEL_236;
            }
            NativeSupport.setByteArrayRegion(v40, v220.m256i_u32[6], 1, v221);
            do {
                v220.m256i_i64[2] = v220.m256i_i64[1];
                v220.m256i_i32[6] = 1;
                v221 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v220.m256i_i64[1] == 0) {
                    // goto LABEL_235;
                }
                v59 = v220.m256i_i64[1].length;
                if ((v220.m256i_i32[6] >= v59) || (v220.m256i_i32[6] < 0)) {
                    // goto LABEL_223;
                }
                NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v221);
                if (0 >= 0xFF) {
                    v273 = *v220.m256i_i8;
                    *v220.m256i_i8 = v273;
                } else {
                    v56 = 0 + 1;
                }
                v220.m256i_i32[4] = ++v46;
                v220.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v220.m256i_i64[2] = new DESKeySpec();
            if (v220.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v220.m256i_u64[2]) = *(v220.m256i_u64[1]);
            v220.m256i_i64[1] = v220.m256i_i64[3];
            v220.m256i_i64[2] = v220.m256i_i64[3];
            v220.m256i_i64[3] = v220.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v220.m256i_i64[2] == 0) {
                // goto LABEL_235;
            }
            super.<init>(v220.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v220.m256i_i64[0] == 0) {
                // goto LABEL_235;
            }
            v220.m256i_i64[0] = v220.m256i_i64[0].generateSecret(v220.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v66 = new IvParameterSpec();
            v220.m256i_i64[1] = v66;
            if (v66 == 0) {
                // goto LABEL_4;
            }
            v220.m256i_i64[2] = v66;
            v220.m256i_i32[6] = 8;
            v220.m256i_i64[3] = new byte[8];
            if (v220.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v220.m256i_i64[2] == 0) {
                // goto LABEL_235;
            }
            super.<init>(v220.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v218 == 0) {
                // label LABEL_235:
                // label LABEL_236:
                // goto LABEL_4;
            }
            v218.init(v219);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v218 = 25;
            v71 = new long[25];
            if (v71 == 0) {
                // goto LABEL_4;
            }
            v218 = 0;
            if (((int)(NativeSupport.raw(11959, v242))) != 0) {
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
                v74 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v242 = v74.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v76 = NewGlobalRef(v242);
                v73 = sub_46EF4360ED20(env, 11959, v76);
            }
            v218 = sub_46EF4360F510(env, v73);
            v219 = 0;
            v220.m256i_i32[0] = 8;
            // label LABEL_96:
            if (v73 == 0) {
                // goto LABEL_235;
            }
            v218 = v73.substring(v219);
            if (((int)(NativeSupport.raw(11974, v241))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v86 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v241 = v86.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v88 = NewGlobalRef(v241);
                v85 = sub_46EF4360ED20(env, 11974, v88);
            }
            if (v218 != 0) {
                v218 = v218.getBytes(v85);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v219 = 0;
                v220.m256i_i64[0] = v218;
                v220.m256i_i32[2] = 0;
                if (v218 != 0) {
                    if ((v220.m256i_i32[2] < v218.length) && (v220.m256i_i32[2] >= 0)) {
                        v92 = GetPrimitiveArrayCritical(v218, 0);
                        v220.m256i_i32[0] = *(v92 + v220.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v218, v92, 2);
                        v220.m256i_i64[0] = ((long)v220.m256i_u32[0]) << 56;
                        v220.m256i_i64[1] = v218;
                        v220.m256i_i32[4] = 1;
                        if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                            v94 = GetPrimitiveArrayCritical(v218, 0);
                            v220.m256i_i32[2] = *(v94 + v220.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v218, v94, 2);
                            v220.m256i_i64[2] = 2;
                            v220.m256i_i64[0] = ((long)v220.m256i_u8[8]) << 48;
                            v220.m256i_i64[1] = v218;
                            if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                                v96 = GetPrimitiveArrayCritical(v218, 0);
                                v220.m256i_i32[2] = *(v96 + v220.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v218, v96, 2);
                                v220.m256i_i64[2] = 3;
                                v220.m256i_i64[0] = ((long)v220.m256i_u8[8]) << 40;
                                v220.m256i_i64[1] = v218;
                                if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                                    v98 = GetPrimitiveArrayCritical(v218, 0);
                                    v220.m256i_i32[2] = *(v98 + v220.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v218, v98, 2);
                                    v220.m256i_i64[2] = 4;
                                    v220.m256i_i64[0] = ((long)v220.m256i_u8[8]) << 32;
                                    v220.m256i_i64[1] = v218;
                                    if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                                        v100 = GetPrimitiveArrayCritical(v218, 0);
                                        v220.m256i_i32[2] = *(v100 + v220.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v218, v100, 2);
                                        v220.m256i_i64[2] = 5;
                                        v220.m256i_i64[0] = (int)(v220.m256i_i32[2] << 24);
                                        v220.m256i_i64[1] = v218;
                                        if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                                            v102 = GetPrimitiveArrayCritical(v218, 0);
                                            v220.m256i_i32[2] = *(v102 + v220.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v218, v102, 2);
                                            v220.m256i_i64[2] = 6;
                                            v220.m256i_i64[0] = v220.m256i_u8[8] << 16;
                                            v220.m256i_i64[1] = v218;
                                            if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                                                v104 = GetPrimitiveArrayCritical(v218, 0);
                                                v220.m256i_i32[2] = *(v104 + v220.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v218, v104, 2);
                                                v220.m256i_i64[2] = 7;
                                                v220.m256i_i64[0] = (int)(v220.m256i_i16[4] << 8);
                                                v220.m256i_i64[1] = v218;
                                                if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                                                    v106 = GetPrimitiveArrayCritical(v218, 0);
                                                    v220.m256i_i32[2] = *(v106 + v220.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v218, v106, 2);
                                                    v220.m256i_i64[0] = v220.m256i_u8[8];
                                                    v220.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v220.m256i_u64[1]) = *v220.m256i_i8;
                                                    v220.m256i_i64[0] = v220.m256i_i64[2];
                                                    v220.m256i_i32[2] = 8;
                                                    v108 = new byte[8];
                                                    v220.m256i_i64[1] = v108;
                                                    if (v108 != 0) {
                                                        v109 = 0 + 1;
                                                        while (1) {
                                                            v237 = v218;
                                                            v220.m256i_i64[2] = v108;
                                                            v220.m256i_i32[6] = 0;
                                                            v221 = (int)(SHIBYTE(v220.m256i_i64[1]));
                                                            v122 = jni_558(env);
                                                            if (v220.m256i_i32[6] >= v122) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v108, v220.m256i_u32[6], 1, v221, String.class);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 1;
                                                            v221 = (int)(SBYTE6(v220.m256i_i64[1]));
                                                            v124 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v124) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v221);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 2;
                                                            v221 = (int)(SBYTE5(v220.m256i_i64[1]));
                                                            v126 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v126) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v221);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 3;
                                                            v128 = (int)(v220.m256i_i64[1] >>> 32);
                                                            v128 = SBYTE4(v220.m256i_i64[1]);
                                                            v129 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v129) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v128);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 4;
                                                            v131 = v220.m256i_i64[1] >> 24;
                                                            v131 = SBYTE3(v220.m256i_i64[1]);
                                                            v132 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v132) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v131);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 5;
                                                            v134 = v220.m256i_i64[1] >> 16;
                                                            v134 = SBYTE2(v220.m256i_i64[1]);
                                                            v135 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v135) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v134);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 6;
                                                            v137 = v220.m256i_i64[1] >> 8;
                                                            v137 = SBYTE1(v220.m256i_i64[1]);
                                                            v138 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v138) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v137);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 7;
                                                            v221 = (int)(((int)(v220.m256i_i64[1] >>> 32)) >>> 32);
                                                            v221 = (byte)v220.m256i_i64[1];
                                                            v140 = v220.m256i_i64[1].length;
                                                            if ((v220.m256i_i32[6] >= v140) || (v220.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v221);
                                                            v220.m256i_i64[1] = v218;
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v220.m256i_i64[1] == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v220.m256i_i64[1] = v220.m256i_i64[1].doFinal(v220.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v220.m256i_i32[4] = 0;
                                                            if (v220.m256i_i64[1] == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v144 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[4] >= v144) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v145 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[2] = *(v145 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v145, 2);
                                                            v220.m256i_i64[1] = ((long)v220.m256i_u32[2]) << 56;
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 1;
                                                            v146 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v146) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v147 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v147 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v147, 2);
                                                            v220.m256i_i64[3] = 2;
                                                            v220.m256i_i64[1] = ((long)v220.m256i_u8[16]) << 48;
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v148 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v148) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v149 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v149 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v149, 2);
                                                            v220.m256i_i64[3] = 3;
                                                            v220.m256i_i64[1] = ((long)v220.m256i_u8[16]) << 40;
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v150 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v150) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v151 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v151 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v151, 2);
                                                            v220.m256i_i64[3] = 4;
                                                            v220.m256i_i64[1] = ((long)v220.m256i_u8[16]) << 32;
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v152 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v152) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v153 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v153 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v153, 2);
                                                            v220.m256i_i64[3] = 5;
                                                            v220.m256i_i64[1] = (int)(v220.m256i_i32[4] << 24);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v154 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v154) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v155 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v155 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v155, 2);
                                                            v220.m256i_i64[3] = 6;
                                                            v220.m256i_i64[1] = v220.m256i_u8[16] << 16;
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v156 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v156) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v157 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v157 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v157, 2);
                                                            v220.m256i_i64[3] = 7;
                                                            v220.m256i_i64[1] = (int)(v220.m256i_i16[8] << 8);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v158 = v220.m256i_i64[1].length;
                                                            if ((v220.m256i_i32[6] >= v158) || (v220.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v159 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v159 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v159, 2);
                                                            v220.m256i_i64[3] = 255;
                                                            v220.m256i_i64[1] = v220.m256i_u8[16];
                                                            *(v220.m256i_u64[1]) = *v220.m256i_i8;
                                                            v220.m256i_i64[0] = v220.m256i_i64[2];
                                                            if (v56 >= 0xFF) {
                                                            } else {
                                                                v160 = v56 + 1;
                                                            }
                                                            if (v220.m256i_i32[2] != 0) {
                                                                if (v71 == 0) {
                                                                    // goto LABEL_235;
                                                                }
                                                                if ((((int)v219) >= v71.length) || (((int)v219) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v71, (int)v219, 1, v220.m256i_i64[0], Cipher.class);
                                                                v218 = 8;
                                                                v219 = v237;
                                                                if (8 < ((int)v237)) {
                                                                    if (v160 == 255) {
                                                                    } else {
                                                                        v200 = v160 + 1;
                                                                    }
                                                                    v219 = 8;
                                                                    v202 = 8 + 8;
                                                                    v220.m256i_i32[0] = 8 + 8;
                                                                    // goto LABEL_96;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(11978, v240))) != 0) {
                                                                } else {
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
                                                                    v240 = v172.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v174 = NewGlobalRef(v240);
                                                                    v167 = sub_46EF4360ED20(env, 11978, v174);
                                                                }
                                                                v218 = sub_46EF4360F510(env, v167);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v218 == 0) {
                                                                    // goto LABEL_235;
                                                                }
                                                                if ((((int)v167) >= v218.length) || (((int)v167) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v71, (int)v167, 1, v220.m256i_i64[0], String.class);
                                                                v218 = 8;
                                                                v219 = v237;
                                                                if (8 >= ((int)v237)) {
                                                                    uk.b = v71;
                                                                    v211 = new ConcurrentHashMap();
                                                                    if (v211 != 0) {
                                                                        if (v211 == 0) {
                                                                            // goto LABEL_235;
                                                                        }
                                                                        super.<init>();
                                                                        uk.c = v211;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v160 == 255) {
                                                                    // goto LABEL_187;
                                                                }
                                                                ++v160;
                                                            }
                                                            // label LABEL_187:
                                                            v219 = 8;
                                                            v117 = 8 + 8;
                                                            v220.m256i_i32[0] = v117;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v167 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v218 = v167.substring(v219);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(11980, v239))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v178 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v239 = v178.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v180 = NewGlobalRef(v239);
                                                                v177 = sub_46EF4360ED20(env, 11980, v180);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v218 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v218 = v218.getBytes(v177);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v219 = v109;
                                                            v220.m256i_i64[0] = v218;
                                                            v220.m256i_i32[2] = 0;
                                                            if (v218 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            if (v220.m256i_i32[2] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[2] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v183 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[0] = *(v183 + v220.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v218, v183, 2);
                                                            v220.m256i_i64[0] = ((long)v220.m256i_u32[0]) << 56;
                                                            v220.m256i_i64[1] = v218;
                                                            v220.m256i_i32[4] = 1;
                                                            if (v220.m256i_i32[4] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v185 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v185 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v185, 2);
                                                            v220.m256i_i64[2] = 2;
                                                            v220.m256i_i64[0] = ((long)v220.m256i_u8[8]) << 48;
                                                            v220.m256i_i64[1] = v218;
                                                            if (v220.m256i_i32[4] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v187 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v187 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v187, 2);
                                                            v220.m256i_i64[2] = 3;
                                                            v220.m256i_i64[0] = ((long)v220.m256i_u8[8]) << 40;
                                                            v220.m256i_i64[1] = v218;
                                                            if (v220.m256i_i32[4] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v189 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v189 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v189, 2);
                                                            v220.m256i_i64[2] = 4;
                                                            v220.m256i_i64[0] = ((long)v220.m256i_u8[8]) << 32;
                                                            v220.m256i_i64[1] = v218;
                                                            if (v220.m256i_i32[4] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v191 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v191 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v191, 2);
                                                            v220.m256i_i64[2] = 5;
                                                            v220.m256i_i64[0] = (int)(v220.m256i_i32[2] << 24);
                                                            v220.m256i_i64[1] = v218;
                                                            if (v220.m256i_i32[4] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v193 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v193 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v193, 2);
                                                            v220.m256i_i64[2] = 6;
                                                            v220.m256i_i64[0] = v220.m256i_u8[8] << 16;
                                                            v220.m256i_i64[1] = v218;
                                                            if (v220.m256i_i32[4] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v195 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v195 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v195, 2);
                                                            v220.m256i_i64[2] = 7;
                                                            v220.m256i_i64[0] = (int)(v220.m256i_i16[4] << 8);
                                                            v220.m256i_i64[1] = v218;
                                                            if ((v220.m256i_i32[4] >= v218.length) || (v220.m256i_i32[4] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v197 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v197 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v197, 2);
                                                            *v220.m256i_i8 = v220.m256i_u8[8] | ((int)v220.m256i_u64[0]);
                                                            *(v220.m256i_u64[1]) = *v220.m256i_i8;
                                                            v220.m256i_i64[0] = v220.m256i_i64[2];
                                                            v220.m256i_i32[2] = 8;
                                                            v220.m256i_i64[1] = new byte[8];
                                                            v109 = v109 + 1;
                                                            if (v220.m256i_i64[1] == 0) {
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
                    // goto LABEL_223;
                }
            }
            // goto LABEL_235;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
