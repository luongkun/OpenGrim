package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Wh
public class Wh {

    private static int[] c; // [I
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] d; // [Ljava/lang/String;

    public Wh() {
        // non-native constructor; body in original jar
    }

    public static boolean U(fS arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef420ee3e0  ((La/fS;)Z)
    // lift confidence: low
    public static boolean k(fS arg0) {
            long v9;
            long v14;
            long v15;
            long v19;
            long v21;
            long v22;
            long v28;
            long v29;
            long v33;
            long v35;
            long v36;
            long v38;
            long v40;
            long v47;
            long v52;
            long v58;
            long v61;
            long v63;
            long v69;
            long v71;
            long v73;
            long v76;
            long v80;
            long v82;
            long v86;
            long v90;
            long v93;
            long v96;
            long v98;
            long v99;
            long v104;
            long v107;
            long v110;
            long v111;
            long v117;
            long v118;
            long v122;
            long v124;
            long v125;
            long v126;
            byte v130;
            long v132;
            long v134;
            long v141;
            long v143;
            long v148;
            long v149;
            long v154;
            long v156;
            long v160;
            long v161;
            long v163;
            long v165;
            long v167;
            long v174;
            long v179;
            long v182;
            long v190;
            long v192;
            long v198;
            byte v201;
            long v203;
            long v204;
            long v210;
            long v211;
            long v215;
            long v217;
            long v218;
            long v220;
            long v222;
            long v225;
            long v229;
            long v231;
            long v235;
            long v239;
            long v242;
            long v245;
            long v247;
            long v248;
            long v253;
            long v267;
            long v268;
            byte v305;
            long v307;
            long v312;
            long v313;
            long v317;
            long v320;
            long v325;
            long v326;
            long v330;
            long v333;
            long v339;
            long v340;
            long v344;
            long v348;
            long v350;
            long v352;
            long v359;
            long v364;
            long v370;
            long v373;
            long v375;
            long v381;
            long v383;
            long v389;
            long v392;
            long v394;
            long v397;
            long v402;
            long v408;
            long v411;
            long v419;
            long v421;
            long v425;
            long v427;
            long v429;
            long v432;
            long v437;
            long v446;
            long v456;
            long v458;
            long v462;
            long v465;
            long v466;
            long v471;
            long v482;
            long v483;

        if (((int)(NativeSupport.raw(60350, v482))) == 0) {
            v38 = Object.lookup();
            return false;
            v40 = new Class[3];
            v40[0] = MethodHandles.Lookup.class;
            v40[1] = String.class;
            v40[2] = MethodType.class;
            v47 = MethodType.methodType();
            v483 = v38.findStatic();
            return false;
            v52 = new Class[2];
            v58 = GetStaticObjectField(Long.class);
            v52[0] = v58;
            v52[1] = Long.TYPE;
            v61 = MethodType.methodType();
            v63 = new Object[3];
            v63[0] = v38;
            v63[1] = "E";
            v63[2] = v61;
            v482 = InternalUtil.invokeMethodHandle();
            v482 = InternalUtil.spreadOf();
            v69 = NewGlobalRef(v482);
            v482 = sub_46EF4360ED20(a1, 60350, v69);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (v19 == 0) {
            // goto LABEL_162;
        }
        if (((int)(NativeSupport.raw(60351, v482))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_57;
            }
            if (lookup == 0) {
                // goto LABEL_57;
            }
            v71 = Object.lookup();
            // goto LABEL_57;
            v21 = env;
            if (Class.class == 0) {
                // goto LABEL_82;
            }
            v73 = NativeSupport.raw(a1, 3, Class.class, 0);
            v21 = env;
            // label LABEL_82:
            v36 = NativeSupport.raw(a1);
            // goto LABEL_83;
            NativeSupport.raw(a1, v73, 2, v76);
            if (methodType == 0) {
                // goto LABEL_57;
            }
            v80 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_57;
            }
            // goto LABEL_57;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_57;
            }
            v82 = env;
            if (self.findStatic == 0) {
                v36 = NativeSupport.raw(a1);
                // label LABEL_83:
                v107 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_218;
                }
                if ((NativeSupport.raw(a1, v36, Pl.class)) == 0) {
                    v126 = env;
                    // label LABEL_99:
                    v130 = NativeSupport.raw(a1, v36, Pl.class);
                    // goto LABEL_126;
                }
                if (((int)(NativeSupport.raw(60357, v482))) != 0) {
                    // goto LABEL_86;
                }
                if (Object.class == 0) {
                    // goto LABEL_103;
                }
                if (lookup == 0) {
                    // goto LABEL_103;
                }
                v132 = Object.lookup();
                // goto LABEL_103;
                v110 = env;
                if (Class.class == 0) {
                    // goto LABEL_123;
                }
                v134 = NativeSupport.raw(a1, 3, Class.class, 0);
                v110 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_123;
                }
                NativeSupport.raw(a1, v134, 0, MethodHandles.Lookup.class);
                v110 = env;
                if (String.class == 0) {
                    // goto LABEL_123;
                }
                NativeSupport.raw(a1, v134, 1, String.class);
                v110 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_123;
                }
                NativeSupport.raw(a1, v134, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_103;
                }
                v141 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_103;
                }
                // goto LABEL_103;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_103;
                }
                v143 = env;
                if (self.findStatic == 0) {
                    v125 = NativeSupport.raw(a1);
                    // goto LABEL_124;
                }
                v466 = NativeSupport.raw(a1, "a");
                v132.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_103:
                    v125 = NativeSupport.exceptionOccurred();
                    // goto LABEL_124;
                }
                if (Pl.class == 0) {
                    v267 = NativeSupport.exceptionOccurred();
                    // label LABEL_216:
                    v268 = env;
                    // label LABEL_219:
                    NativeSupport.raw(a1, v267);
                    return false;
                }
                v148 = env;
                v149 = NativeSupport.raw(a1, 3, Class.class, 0, v466, v141);
                v148 = env;
                NativeSupport.raw(a1, v149, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_122;
                }
                v154 = env;
                if (Long.TYPE == 0) {
                    v161 = NativeSupport.raw(a1);
                    // goto LABEL_331;
                }
                v156 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v149[1] = v156;
                v149[2] = Long.TYPE;
                // label LABEL_122:
                // label LABEL_331:
                v126 = env;
                // goto LABEL_99;
                v148 = env;
                v383 = NativeSupport.raw(a1, 3, Object.class, 0, v149);
                v383[0] = v132;
                v383[1] = "E";
                v383[2] = v160;
                v482 = InternalUtil.invokeMethodHandle();
                v482 = InternalUtil.spreadOf();
                v389 = NewGlobalRef(v482);
                v482 = sub_46EF4360ED20(a1, 60357, v389);
                // label LABEL_86:
                v110 = env;
                v111 = NativeSupport.raw(a1, 3, Object.class, 0);
                v111[0] = v161;
                if (Long.class == 0) {
                    // goto LABEL_103;
                }
                if (Long.class == 0) {
                    // goto LABEL_103;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_103;
                }
                v117 = Long.valueOf();
                v111[1] = v117;
                if (NativeSupport.hasException()) {
                    // goto LABEL_103;
                }
                v118 = Long.valueOf();
                v111[2] = v118;
                if (NativeSupport.hasException()) {
                    // goto LABEL_103;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_103;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_103;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_103;
                }
                v122 = InternalUtil.invokeSpread();
                v124 = env;
                if (NativeSupport.hasException()) {
                    v125 = NativeSupport.raw(a1);
                    // goto LABEL_124;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_103;
                }
                if (v122 != 0) {
                    Throw(v122);
                    // goto LABEL_103;
                }
                v348 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_103;
                v125 = NativeSupport.raw(a1);
                // label LABEL_124:
                v163 = env;
                v130 = NativeSupport.raw(a1, v125, Pl.class);
                // label LABEL_126:
                if (v130 != 0) {
                    if (((int)(NativeSupport.raw(60362, v482))) != 0) {
                        // goto LABEL_206;
                    }
                    v165 = Object.lookup();
                    return false;
                    v167 = new Class[3];
                    v167[0] = MethodHandles.Lookup.class;
                    v167[1] = String.class;
                    v167[2] = MethodType.class;
                    v174 = MethodType.methodType();
                    return false;
                    v165.findStatic();
                    return false;
                    v179 = new Class[3];
                    v182 = env;
                    NativeSupport.raw(a1, v179, 0, Object.class);
                    v179[1] = Long.TYPE;
                    v179[2] = Long.TYPE;
                    v190 = MethodType.methodType();
                    v192 = new Object[3];
                    v192[0] = v165;
                    v192[1] = "E";
                    v192[2] = v190;
                    v482 = InternalUtil.invokeMethodHandle();
                    v482 = InternalUtil.spreadOf();
                    v198 = NewGlobalRef(v482);
                    // goto LABEL_248;
                }
                // goto LABEL_218;
                // label LABEL_217:
                NativeSupport.raw(a1);
                // goto LABEL_218;
                // label LABEL_123:
                v125 = NativeSupport.raw(a1);
                // goto LABEL_124;
                // goto LABEL_122;
                v161 = NativeSupport.raw(a1);
                // goto LABEL_331;
            }
            v465 = NativeSupport.raw(a1, "a");
            v483 = v71.findStatic();
            // goto LABEL_57;
            v21 = env;
            if (Class.class == 0) {
                // goto LABEL_82;
            }
            v86 = NativeSupport.raw(a1, 2, Class.class, 0, v465, v80);
            if (Long.class == 0) {
                // goto LABEL_57;
            }
            v90 = env;
            if (Long.TYPE == 0) {
                // label LABEL_157:
                v36 = NativeSupport.raw(a1);
                // goto LABEL_83;
            }
            v93 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v86[0] = v93;
            v86[1] = Long.TYPE;
            // label LABEL_57:
            v36 = NativeSupport.exceptionOccurred();
            // goto LABEL_83;
            v21 = env;
            if (Object.class == 0) {
                // goto LABEL_82;
            }
            v98 = NativeSupport.raw(a1, 3, Object.class, 0, v86);
            v98[0] = v71;
            v99 = &aWd[1];
            v98[1] = v99;
            v98[2] = v96;
            if (InternalUtil.class == 0) {
                // goto LABEL_57;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_57;
            }
            v482 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_57;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_57;
            }
            v482 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_57;
            }
            v104 = NewGlobalRef(v482);
            v482 = sub_46EF4360ED20(a1, 60351, v104);
        }
        v21 = env;
        if (Object.class == 0) {
            // goto LABEL_82;
        }
        v22 = NativeSupport.raw(a1, 2, Object.class, 0, v9);
        if (Long.class == 0) {
            // goto LABEL_57;
        }
        if (Long.class == 0) {
            // goto LABEL_57;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_57;
        }
        v28 = Long.valueOf();
        v22[0] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_57;
        }
        v29 = Long.valueOf();
        v22[1] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_57;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_57;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_57;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_57;
        }
        v33 = InternalUtil.invokeSpread();
        v35 = env;
        if (NativeSupport.hasException()) {
            v36 = NativeSupport.raw(a1);
            // goto LABEL_83;
        }
        v201 = NativeSupport.raw(a1);
        v90 = env;
        if (v201 != 0) {
            // goto LABEL_157;
        }
        if ((NativeSupport.raw(a1, arg0, v33)) != 0) {
            return false;
        }
        // label LABEL_162:
        if (((int)(NativeSupport.raw(60364, v482))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_177;
            }
            if (lookup == 0) {
                // goto LABEL_177;
            }
            v220 = Object.lookup();
            // goto LABEL_177;
            v203 = env;
            if (Class.class == 0) {
                // goto LABEL_202;
            }
            v222 = NativeSupport.raw(a1, 3, Class.class, 0);
            v203 = env;
            // label LABEL_202:
            v218 = NativeSupport.raw(a1);
            // goto LABEL_203;
            NativeSupport.raw(a1, v222, 2, v225);
            if (methodType == 0) {
                // goto LABEL_177;
            }
            v229 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_177;
            }
            // goto LABEL_177;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_177;
            }
            v231 = env;
            v471 = NativeSupport.raw(a1, "a");
            v483 = v220.findStatic();
            // goto LABEL_177;
            v203 = env;
            if (Class.class == 0) {
                // goto LABEL_202;
            }
            v235 = NativeSupport.raw(a1, 2, Class.class, 0, v471, v229);
            if (Long.class == 0) {
                // goto LABEL_177;
            }
            v239 = env;
            if (Long.TYPE == 0) {
                // label LABEL_250:
                v218 = NativeSupport.raw(a1);
                // goto LABEL_203;
            }
            v242 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v235[0] = v242;
            v235[1] = Long.TYPE;
            // label LABEL_177:
            v218 = NativeSupport.exceptionOccurred();
            // goto LABEL_203;
            v203 = env;
            if (Object.class == 0) {
                // goto LABEL_202;
            }
            v247 = NativeSupport.raw(a1, 3, Object.class, 0, v235);
            v247[0] = v220;
            v248 = &aWd[1];
            v247[1] = v248;
            v247[2] = v245;
            if (InternalUtil.class == 0) {
                // goto LABEL_177;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_177;
            }
            v482 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_177;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_177;
            }
            v482 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_177;
            }
            v253 = NewGlobalRef(v482);
            v482 = sub_46EF4360ED20(a1, 60364, v253);
        }
        v203 = env;
        if (Object.class == 0) {
            // goto LABEL_202;
        }
        v204 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_177;
        }
        if (Long.class == 0) {
            // goto LABEL_177;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_177;
        }
        v210 = Long.valueOf();
        v204[0] = v210;
        if (NativeSupport.hasException()) {
            // goto LABEL_177;
        }
        v211 = Long.valueOf();
        v204[1] = v211;
        if (NativeSupport.hasException()) {
            // goto LABEL_177;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_177;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_177;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_177;
        }
        v215 = InternalUtil.invokeSpread();
        v217 = env;
        if (NativeSupport.hasException()) {
            v218 = NativeSupport.raw(a1);
            // goto LABEL_203;
        }
        v305 = NativeSupport.raw(a1);
        v239 = env;
        if (v305 != 0) {
            // goto LABEL_250;
        }
        if ((NativeSupport.raw(a1, arg0, v215)) != 0) {
            return false;
        }
        if (((int)(NativeSupport.raw(60371, v482))) == 0) {
            v350 = Object.lookup();
            return false;
            v352 = new Class[3];
            v352[0] = MethodHandles.Lookup.class;
            v352[1] = String.class;
            v352[2] = MethodType.class;
            v359 = MethodType.methodType();
            return false;
            v483 = v350.findStatic();
            return false;
            v364 = new Class[2];
            v370 = GetStaticObjectField(Long.class);
            v364[0] = v370;
            v364[1] = Long.TYPE;
            v373 = MethodType.methodType();
            v375 = new Object[3];
            v375[0] = v350;
            v375[1] = "E";
            v375[2] = v373;
            v482 = InternalUtil.invokeMethodHandle();
            v482 = InternalUtil.spreadOf();
            v381 = NewGlobalRef(v482);
            v482 = sub_46EF4360ED20(a1, 60371, v381);
        }
        v307 = new Object[2];
        v312 = Long.valueOf();
        v307[0] = v312;
        v313 = Long.valueOf();
        v307[1] = v313;
        v317 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(60373, v482))) == 0) {
            v392 = Object.lookup();
            return false;
            v394 = new Class[3];
            v397 = env;
            NativeSupport.raw(a1, v394, 0, MethodHandles.Lookup.class);
            v394[1] = String.class;
            v394[2] = MethodType.class;
            v402 = MethodType.methodType();
            v392.findStatic();
            return false;
            v408 = new Class[3];
            v411 = env;
            NativeSupport.raw(a1, v408, 0, Object.class);
            v408[1] = Long.TYPE;
            v408[2] = Long.TYPE;
            v419 = MethodType.methodType();
            v421 = new Object[3];
            v421[0] = v392;
            v421[1] = "\u00a4";
            v421[2] = v419;
            v482 = InternalUtil.invokeMethodHandle();
            v482 = InternalUtil.spreadOf();
            v425 = NewGlobalRef(v482);
            v482 = sub_46EF4360ED20(a1, 60373, v425);
        }
        v320 = new Object[3];
        v320[0] = v317;
        v325 = Long.valueOf();
        v320[1] = v325;
        v326 = Long.valueOf();
        v320[2] = v326;
        v330 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(60375, v482))) == 0) {
            v427 = Object.lookup();
            return false;
            v429 = new Class[3];
            v432 = env;
            NativeSupport.raw(a1, v429, 0, MethodHandles.Lookup.class);
            v429[1] = String.class;
            v429[2] = MethodType.class;
            v437 = MethodType.methodType();
            v483 = v427.findStatic();
            v446 = new Class[4];
            v446[0] = Object.class;
            v446[1] = Object.class;
            v446[2] = Long.TYPE;
            v446[3] = Long.TYPE;
            v456 = MethodType.methodType();
            v458 = new Object[3];
            v458[0] = v427;
            v458[1] = "\u00a4";
            v458[2] = v456;
            v482 = InternalUtil.invokeMethodHandle();
            v482 = InternalUtil.spreadOf();
            v462 = NewGlobalRef(v482);
            v482 = sub_46EF4360ED20(a1, 60375, v462);
        }
        v333 = new Object[4];
        v333[0] = v330;
        v333[1] = arg0;
        v339 = Long.valueOf();
        v333[2] = v339;
        v340 = Long.valueOf();
        v333[3] = v340;
        v344 = InternalUtil.invokeSpread();
        v344.booleanValue();
    }

    // native EA: 0x46ef420daeb0  (()Z)
    // lift confidence: medium
    public static boolean t() {
            long v6;
            long v11;
            long v12;
            long v16;
            long v19;
            long v24;
            long v25;
            long v29;
            long v32;
            long v37;
            long v38;
            long v42;
            long v45;
            long v47;
            long v54;
            long v59;
            long v65;
            long v68;
            long v70;
            long v76;
            long v78;
            long v80;
            long v86;
            long v91;
            long v94;
            long v102;
            long v104;
            long v108;
            long v110;
            long v112;
            long v118;
            long v126;
            long v129;
            long v138;
            long v140;
            long v144;
            long v153;

        if (((int)(NativeSupport.raw(60317, v153))) == 0) {
            v45 = Object.lookup();
            return false;
            v47 = new Class[3];
            v47[0] = MethodHandles.Lookup.class;
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v54 = MethodType.methodType();
            v45.findStatic();
            return false;
            v59 = new Class[2];
            v65 = GetStaticObjectField(Long.class);
            v59[0] = v65;
            v59[1] = Long.TYPE;
            v68 = MethodType.methodType();
            v70 = new Object[3];
            v70[0] = v45;
            v70[1] = "E";
            v70[2] = v68;
            v153 = InternalUtil.invokeMethodHandle();
            v153 = InternalUtil.spreadOf();
            v76 = NewGlobalRef(v153);
            v153 = sub_46EF4360ED20(a1, 60317, v76);
        }
        v6 = new Object[2];
        v11 = Long.valueOf();
        v6[0] = v11;
        v12 = Long.valueOf();
        v6[1] = v12;
        v16 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(60318, v153))) == 0) {
            v78 = Object.lookup();
            return false;
            v80 = new Class[3];
            v80[0] = MethodHandles.Lookup.class;
            v80[1] = String.class;
            v80[2] = MethodType.class;
            v86 = MethodType.methodType();
            return false;
            v78.findStatic();
            return false;
            v91 = new Class[3];
            v94 = env;
            NativeSupport.raw(a1, v91, 0, Object.class);
            v91[1] = Long.TYPE;
            v91[2] = Long.TYPE;
            v102 = MethodType.methodType();
            v104 = new Object[3];
            v104[0] = v78;
            v104[1] = "\u00a4";
            v104[2] = v102;
            v153 = InternalUtil.invokeMethodHandle();
            v153 = InternalUtil.spreadOf();
            v108 = NewGlobalRef(v153);
            v153 = sub_46EF4360ED20(a1, 60318, v108);
        }
        v19 = new Object[3];
        v19[0] = v16;
        v24 = Long.valueOf();
        v19[1] = v24;
        v25 = Long.valueOf();
        v19[2] = v25;
        v29 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(60319, v153))) == 0) {
            v110 = Object.lookup();
            return false;
            v112 = new Class[3];
            v112[0] = MethodHandles.Lookup.class;
            v112[1] = String.class;
            v112[2] = MethodType.class;
            v118 = MethodType.methodType();
            return false;
            v110.findStatic();
            v126 = new Class[3];
            v129 = env;
            NativeSupport.raw(a1, v126, 0, Object.class);
            v126[1] = Long.TYPE;
            v126[2] = Long.TYPE;
            v138 = MethodType.methodType();
            v140 = new Object[3];
            v140[0] = v110;
            v140[1] = "\u00a4";
            v140[2] = v138;
            v153 = InternalUtil.invokeMethodHandle();
            v153 = InternalUtil.spreadOf();
            v144 = NewGlobalRef(v153);
            v153 = sub_46EF4360ED20(a1, 60319, v144);
        }
        v32 = new Object[3];
        v32[0] = v29;
        v37 = Long.valueOf();
        v32[1] = v37;
        v38 = Long.valueOf();
        v32[2] = v38;
        v42 = InternalUtil.invokeSpread();
        v42.booleanValue();
    }

    // native EA: 0x46ef420dc910  (()Z)
    // lift confidence: medium
    public static boolean R() {
            long v6;
            long v11;
            long v12;
            long v16;
            long v19;
            long v24;
            long v25;
            long v29;
            long v32;
            long v37;
            long v38;
            long v42;
            long v45;
            long v47;
            long v54;
            long v59;
            long v65;
            long v68;
            long v70;
            long v76;
            long v78;
            long v80;
            long v86;
            long v91;
            long v94;
            long v102;
            long v104;
            long v108;
            long v110;
            long v112;
            long v118;
            long v126;
            long v129;
            long v138;
            long v140;
            long v144;
            long v153;

        if (((int)(NativeSupport.raw(60320, v153))) == 0) {
            v45 = Object.lookup();
            return false;
            v47 = new Class[3];
            v47[0] = MethodHandles.Lookup.class;
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v54 = MethodType.methodType();
            v45.findStatic();
            return false;
            v59 = new Class[2];
            v65 = GetStaticObjectField(Long.class);
            v59[0] = v65;
            v59[1] = Long.TYPE;
            v68 = MethodType.methodType();
            v70 = new Object[3];
            v70[0] = v45;
            v70[1] = "E";
            v70[2] = v68;
            v153 = InternalUtil.invokeMethodHandle();
            v153 = InternalUtil.spreadOf();
            v76 = NewGlobalRef(v153);
            v153 = sub_46EF4360ED20(a1, 60320, v76);
        }
        v6 = new Object[2];
        v11 = Long.valueOf();
        v6[0] = v11;
        v12 = Long.valueOf();
        v6[1] = v12;
        v16 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(60321, v153))) == 0) {
            v78 = Object.lookup();
            return false;
            v80 = new Class[3];
            v80[0] = MethodHandles.Lookup.class;
            v80[1] = String.class;
            v80[2] = MethodType.class;
            v86 = MethodType.methodType();
            return false;
            v78.findStatic();
            return false;
            v91 = new Class[3];
            v94 = env;
            NativeSupport.raw(a1, v91, 0, Object.class);
            v91[1] = Long.TYPE;
            v91[2] = Long.TYPE;
            v102 = MethodType.methodType();
            v104 = new Object[3];
            v104[0] = v78;
            v104[1] = "\u00a4";
            v104[2] = v102;
            v153 = InternalUtil.invokeMethodHandle();
            v153 = InternalUtil.spreadOf();
            v108 = NewGlobalRef(v153);
            v153 = sub_46EF4360ED20(a1, 60321, v108);
        }
        v19 = new Object[3];
        v19[0] = v16;
        v24 = Long.valueOf();
        v19[1] = v24;
        v25 = Long.valueOf();
        v19[2] = v25;
        v29 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(60322, v153))) == 0) {
            v110 = Object.lookup();
            return false;
            v112 = new Class[3];
            v112[0] = MethodHandles.Lookup.class;
            v112[1] = String.class;
            v112[2] = MethodType.class;
            v118 = MethodType.methodType();
            return false;
            v110.findStatic();
            v126 = new Class[3];
            v129 = env;
            NativeSupport.raw(a1, v126, 0, Object.class);
            v126[1] = Long.TYPE;
            v126[2] = Long.TYPE;
            v138 = MethodType.methodType();
            v140 = new Object[3];
            v140[0] = v110;
            v140[1] = "\u00a4";
            v140[2] = v138;
            v153 = InternalUtil.invokeMethodHandle();
            v153 = InternalUtil.spreadOf();
            v144 = NewGlobalRef(v153);
            v153 = sub_46EF4360ED20(a1, 60322, v144);
        }
        v32 = new Object[3];
        v32[0] = v29;
        v37 = Long.valueOf();
        v32[1] = v37;
        v38 = Long.valueOf();
        v32[2] = v38;
        v42 = InternalUtil.invokeSpread();
        v42.booleanValue();
    }

    // native EA: 0x46ef420de2e0  (()Z)
    // lift confidence: medium
    public static boolean X() {
            long v6;
            long v11;
            long v12;
            long v16;
            long v19;
            long v24;
            long v25;
            long v29;
            long v32;
            long v37;
            long v38;
            long v42;
            long v45;
            long v47;
            long v54;
            long v59;
            long v65;
            long v68;
            long v70;
            long v76;
            long v78;
            long v80;
            long v86;
            long v91;
            long v94;
            long v102;
            long v104;
            long v108;
            long v110;
            long v112;
            long v118;
            long v126;
            long v129;
            long v138;
            long v140;
            long v144;
            long v153;

        if (((int)(NativeSupport.raw(60323, v153))) == 0) {
            v45 = Object.lookup();
            return false;
            v47 = new Class[3];
            v47[0] = MethodHandles.Lookup.class;
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v54 = MethodType.methodType();
            v45.findStatic();
            return false;
            v59 = new Class[2];
            v65 = GetStaticObjectField(Long.class);
            v59[0] = v65;
            v59[1] = Long.TYPE;
            v68 = MethodType.methodType();
            v70 = new Object[3];
            v70[0] = v45;
            v70[1] = "E";
            v70[2] = v68;
            v153 = InternalUtil.invokeMethodHandle();
            v153 = InternalUtil.spreadOf();
            v76 = NewGlobalRef(v153);
            v153 = sub_46EF4360ED20(a1, 60323, v76);
        }
        v6 = new Object[2];
        v11 = Long.valueOf();
        v6[0] = v11;
        v12 = Long.valueOf();
        v6[1] = v12;
        v16 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(60324, v153))) == 0) {
            v78 = Object.lookup();
            return false;
            v80 = new Class[3];
            v80[0] = MethodHandles.Lookup.class;
            v80[1] = String.class;
            v80[2] = MethodType.class;
            v86 = MethodType.methodType();
            return false;
            v78.findStatic();
            return false;
            v91 = new Class[3];
            v94 = env;
            NativeSupport.raw(a1, v91, 0, Object.class);
            v91[1] = Long.TYPE;
            v91[2] = Long.TYPE;
            v102 = MethodType.methodType();
            v104 = new Object[3];
            v104[0] = v78;
            v104[1] = "\u00a4";
            v104[2] = v102;
            v153 = InternalUtil.invokeMethodHandle();
            v153 = InternalUtil.spreadOf();
            v108 = NewGlobalRef(v153);
            v153 = sub_46EF4360ED20(a1, 60324, v108);
        }
        v19 = new Object[3];
        v19[0] = v16;
        v24 = Long.valueOf();
        v19[1] = v24;
        v25 = Long.valueOf();
        v19[2] = v25;
        v29 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(60325, v153))) == 0) {
            v110 = Object.lookup();
            return false;
            v112 = new Class[3];
            v112[0] = MethodHandles.Lookup.class;
            v112[1] = String.class;
            v112[2] = MethodType.class;
            v118 = MethodType.methodType();
            return false;
            v110.findStatic();
            v126 = new Class[3];
            v129 = env;
            NativeSupport.raw(a1, v126, 0, Object.class);
            v126[1] = Long.TYPE;
            v126[2] = Long.TYPE;
            v138 = MethodType.methodType();
            v140 = new Object[3];
            v140[0] = v110;
            v140[1] = "\u00a4";
            v140[2] = v138;
            v153 = InternalUtil.invokeMethodHandle();
            v153 = InternalUtil.spreadOf();
            v144 = NewGlobalRef(v153);
            v153 = sub_46EF4360ED20(a1, 60325, v144);
        }
        v32 = new Object[3];
        v32[0] = v29;
        v37 = Long.valueOf();
        v32[1] = v37;
        v38 = Long.valueOf();
        v32[2] = v38;
        v42 = InternalUtil.invokeSpread();
        v42.booleanValue();
    }

    // native EA: 0x46ef420dfcb0  ((La/fS;)Z)
    // lift confidence: low
    public static boolean P(fS arg0) {
            long v9;
            long v14;
            long v15;
            long v19;
            long v21;
            long v22;
            long v28;
            long v29;
            long v33;
            long v35;
            long v36;
            long v38;
            long v40;
            long v47;
            long v52;
            long v58;
            long v61;
            long v63;
            long v69;
            long v71;
            long v73;
            long v80;
            long v84;
            long v87;
            long v91;
            long v94;
            long v97;
            long v99;
            long v100;
            long v105;
            long v106;
            long v108;
            long v110;
            long v111;
            long v117;
            long v118;
            long v122;
            long v124;
            long v125;
            long v127;
            long v129;
            long v136;
            long v138;
            long v143;
            long v144;
            long v149;
            long v151;
            long v155;
            long v156;
            long v159;
            long v165;
            long v166;
            long v170;
            long v172;
            long v174;
            long v181;
            long v186;
            long v189;
            long v197;
            long v199;
            long v205;
            byte v206;
            byte v210;
            long v212;
            long v214;
            long v220;
            byte v224;
            long v229;
            long v235;
            long v239;
            long v240;
            long v245;
            long v246;

        if (((int)(NativeSupport.raw(60326, v245))) == 0) {
            v38 = Object.lookup();
            return false;
            v40 = new Class[3];
            v40[0] = MethodHandles.Lookup.class;
            v40[1] = String.class;
            v40[2] = MethodType.class;
            v47 = MethodType.methodType();
            v246 = v38.findStatic();
            return false;
            v52 = new Class[2];
            v58 = GetStaticObjectField(Long.class);
            v52[0] = v58;
            v52[1] = Long.TYPE;
            v61 = MethodType.methodType();
            v63 = new Object[3];
            v63[0] = v38;
            v63[1] = "E";
            v63[2] = v61;
            v245 = InternalUtil.invokeMethodHandle();
            v245 = InternalUtil.spreadOf();
            v69 = NewGlobalRef(v245);
            v245 = sub_46EF4360ED20(a1, 60326, v69);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(60327, v245))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_56;
            }
            if (lookup == 0) {
                // goto LABEL_56;
            }
            v71 = Object.lookup();
            // goto LABEL_56;
            v21 = env;
            if (Class.class == 0) {
                // goto LABEL_81;
            }
            v73 = NativeSupport.raw(a1, 3, Class.class, 0);
            v21 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_81;
            }
            NativeSupport.raw(a1, v73, 0, MethodHandles.Lookup.class);
            v21 = env;
            if (String.class == 0) {
                // goto LABEL_81;
            }
            NativeSupport.raw(a1, v73, 1, String.class);
            v21 = env;
            if (MethodType.class == 0) {
                // goto LABEL_81;
            }
            NativeSupport.raw(a1, v73, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_56;
            }
            v80 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            if (Wh.class == 0) {
                // goto LABEL_56;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_56;
            }
            v84 = env;
            if (self.findStatic == 0) {
                v36 = NativeSupport.raw(a1);
                // goto LABEL_82;
            }
            v239 = NativeSupport.raw(a1, "a");
            v246 = v71.findStatic();
            // goto LABEL_56;
            v21 = env;
            if (Class.class == 0) {
                // goto LABEL_81;
            }
            v87 = NativeSupport.raw(a1, 2, Class.class, 0, v239, v80);
            if (Long.class == 0) {
                // goto LABEL_56;
            }
            v91 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_165;
            }
            v94 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v87[0] = v94;
            v87[1] = Long.TYPE;
            // label LABEL_56:
            v36 = NativeSupport.exceptionOccurred();
            // goto LABEL_82;
            v21 = env;
            if (Object.class == 0) {
                // label LABEL_81:
                v36 = NativeSupport.raw(a1);
                // goto LABEL_82;
            }
            v99 = NativeSupport.raw(a1, 3, Object.class, 0, v87);
            v99[0] = v71;
            v100 = &aWd[1];
            v99[1] = v100;
            v99[2] = v97;
            if (InternalUtil.class == 0) {
                // goto LABEL_56;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_56;
            }
            v245 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_56;
            }
            v245 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            v105 = NewGlobalRef(v245);
            v245 = sub_46EF4360ED20(a1, 60327, v105);
        }
        v21 = env;
        if (Object.class == 0) {
            // goto LABEL_81;
        }
        v22 = NativeSupport.raw(a1, 2, Object.class, 0, v9);
        if (Long.class == 0) {
            // goto LABEL_56;
        }
        if (Long.class == 0) {
            // goto LABEL_56;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_56;
        }
        v28 = Long.valueOf();
        v22[0] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        v29 = Long.valueOf();
        v22[1] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_56;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_56;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_56;
        }
        v33 = InternalUtil.invokeSpread();
        v35 = env;
        if (NativeSupport.hasException()) {
            v36 = NativeSupport.raw(a1);
            // label LABEL_82:
            v108 = env;
            if (Pl.class == 0) {
                // goto LABEL_134;
            }
            if ((NativeSupport.raw(a1, v36, Pl.class)) == 0) {
                // goto LABEL_135;
            }
            // goto LABEL_84;
        }
        v206 = NativeSupport.raw(a1);
        v91 = env;
        if (v206 != 0) {
            // label LABEL_165:
            v36 = NativeSupport.raw(a1);
            // goto LABEL_82;
        }
        if ((NativeSupport.raw(a1, arg0, v33)) == 0) {
            return false;
        }
        v106 = NativeSupport.exceptionOccurred();
        v212 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_135;
        }
        if ((NativeSupport.raw(a1, v106, Pl.class)) == 0) {
            v214 = env;
            // goto LABEL_207;
        }
        // label LABEL_84:
        if (((int)(NativeSupport.raw(60328, v245))) != 0) {
            // goto LABEL_85;
        }
        if (Object.class == 0) {
            // goto LABEL_99;
        }
        if (lookup == 0) {
            // goto LABEL_99;
        }
        v127 = Object.lookup();
        // goto LABEL_99;
        v110 = env;
        if (Class.class == 0) {
            // goto LABEL_119;
        }
        v129 = NativeSupport.raw(a1, 3, Class.class, 0);
        v110 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_119;
        }
        NativeSupport.raw(a1, v129, 0, MethodHandles.Lookup.class);
        v110 = env;
        if (String.class == 0) {
            // goto LABEL_119;
        }
        NativeSupport.raw(a1, v129, 1, String.class);
        v110 = env;
        if (MethodType.class == 0) {
            // goto LABEL_119;
        }
        NativeSupport.raw(a1, v129, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_99;
        }
        v136 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_99;
        }
        // goto LABEL_99;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_99;
        }
        v138 = env;
        if (self.findStatic == 0) {
            v125 = NativeSupport.raw(a1);
            // goto LABEL_120;
        }
        v240 = NativeSupport.raw(a1, "a");
        v127.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_99:
            v125 = NativeSupport.exceptionOccurred();
            // goto LABEL_120;
        }
        if (Pl.class == 0) {
            v170 = NativeSupport.exceptionOccurred();
            // goto LABEL_133;
        }
        v143 = env;
        v144 = NativeSupport.raw(a1, 3, Class.class, 0, v240, v136);
        v143 = env;
        NativeSupport.raw(a1, v144, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_118;
        }
        v149 = env;
        if (Long.TYPE == 0) {
            v156 = NativeSupport.raw(a1);
            // goto LABEL_206;
        }
        v151 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v144[1] = v151;
        v144[2] = Long.TYPE;
        // label LABEL_118:
        // label LABEL_206:
        v214 = env;
        // label LABEL_207:
        if ((NativeSupport.raw(a1, v156, Pl.class)) != 0) {
            // goto LABEL_122;
        }
        // goto LABEL_135;
        v143 = env;
        v229 = NativeSupport.raw(a1, 3, Object.class, 0, v144);
        v229[0] = v127;
        v229[1] = "E";
        v229[2] = v155;
        v245 = InternalUtil.invokeMethodHandle();
        v245 = InternalUtil.spreadOf();
        v235 = NewGlobalRef(v245);
        v245 = sub_46EF4360ED20(a1, 60328, v235);
        // label LABEL_85:
        v110 = env;
        v111 = NativeSupport.raw(a1, 3, Object.class, 0);
        v111[0] = v156;
        if (Long.class == 0) {
            // goto LABEL_99;
        }
        if (Long.class == 0) {
            // goto LABEL_99;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_99;
        }
        v117 = Long.valueOf();
        v111[1] = v117;
        if (NativeSupport.hasException()) {
            // goto LABEL_99;
        }
        v118 = Long.valueOf();
        v111[2] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_99;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_99;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_99;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_99;
        }
        v122 = InternalUtil.invokeSpread();
        v124 = env;
        if (NativeSupport.hasException()) {
            v125 = NativeSupport.raw(a1);
            // goto LABEL_120;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_99;
        }
        if (v122 != 0) {
            Throw(v122);
            // goto LABEL_99;
        }
        v220 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_99;
        v125 = NativeSupport.raw(a1);
        // label LABEL_120:
        v108 = env;
        if ((NativeSupport.raw(a1, v125, Pl.class)) != 0) {
            // label LABEL_122:
            if (((int)(NativeSupport.raw(60329, v245))) == 0) {
                v172 = Object.lookup();
                return false;
                v174 = new Class[3];
                v174[0] = MethodHandles.Lookup.class;
                v174[1] = String.class;
                v174[2] = MethodType.class;
                v181 = MethodType.methodType();
                return false;
                v172.findStatic();
                return false;
                v186 = new Class[3];
                v189 = env;
                NativeSupport.raw(a1, v186, 0, Object.class);
                v186[1] = Long.TYPE;
                v186[2] = Long.TYPE;
                v197 = MethodType.methodType();
                v199 = new Object[3];
                v199[0] = v172;
                v199[1] = "E";
                v199[2] = v197;
                v245 = InternalUtil.invokeMethodHandle();
                v245 = InternalUtil.spreadOf();
                v205 = NewGlobalRef(v245);
                v245 = sub_46EF4360ED20(a1, 60329, v205);
            }
            v159 = new Object[3];
            v159[0] = v125;
            v165 = Long.valueOf();
            v159[1] = v165;
            v166 = Long.valueOf();
            v159[2] = v166;
            v170 = InternalUtil.invokeSpread();
            if (v170 == 0) {
                return false;
            }
            // label LABEL_133:
            Throw(v170);
            return false;
        }
        // label LABEL_135:
        Throw(v125);
        return false;
        // label LABEL_134:
        NativeSupport.raw(a1);
        // goto LABEL_135;
        // label LABEL_119:
        v125 = NativeSupport.raw(a1);
        // goto LABEL_120;
        // goto LABEL_118;
        v156 = NativeSupport.raw(a1);
        // goto LABEL_206;
        if ((v19 != 0) && (v210 != 0)) {
            v224 = Wh.R();
            Wh.X();
        }
    }

    // native EA: 0x46ef420e23b0  ((La/fS;)Z)
    // lift confidence: low
    public static boolean r(fS arg0) {
            long v9;
            long v14;
            long v15;
            long v19;
            long v21;
            long v22;
            long v28;
            long v29;
            long v33;
            long v35;
            long v36;
            long v38;
            long v40;
            long v47;
            long v52;
            long v58;
            long v61;
            long v63;
            long v69;
            long v71;
            long v73;
            long v80;
            long v84;
            long v87;
            long v91;
            long v94;
            long v97;
            long v99;
            long v100;
            long v105;
            long v106;
            long v108;
            long v110;
            long v111;
            long v117;
            long v118;
            long v122;
            long v124;
            long v125;
            long v127;
            long v129;
            long v136;
            long v138;
            long v143;
            long v144;
            long v149;
            long v151;
            long v155;
            long v156;
            long v159;
            long v165;
            long v166;
            long v170;
            long v172;
            long v174;
            long v181;
            long v186;
            long v189;
            long v197;
            long v199;
            long v205;
            byte v206;
            byte v210;
            long v212;
            long v214;
            long v220;
            byte v224;
            long v229;
            long v235;
            long v239;
            long v240;
            long v245;
            long v246;

        if (((int)(NativeSupport.raw(60332, v245))) == 0) {
            v38 = Object.lookup();
            return false;
            v40 = new Class[3];
            v40[0] = MethodHandles.Lookup.class;
            v40[1] = String.class;
            v40[2] = MethodType.class;
            v47 = MethodType.methodType();
            v246 = v38.findStatic();
            return false;
            v52 = new Class[2];
            v58 = GetStaticObjectField(Long.class);
            v52[0] = v58;
            v52[1] = Long.TYPE;
            v61 = MethodType.methodType();
            v63 = new Object[3];
            v63[0] = v38;
            v63[1] = "E";
            v63[2] = v61;
            v245 = InternalUtil.invokeMethodHandle();
            v245 = InternalUtil.spreadOf();
            v69 = NewGlobalRef(v245);
            v245 = sub_46EF4360ED20(a1, 60332, v69);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(60333, v245))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_56;
            }
            if (lookup == 0) {
                // goto LABEL_56;
            }
            v71 = Object.lookup();
            // goto LABEL_56;
            v21 = env;
            if (Class.class == 0) {
                // goto LABEL_81;
            }
            v73 = NativeSupport.raw(a1, 3, Class.class, 0);
            v21 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_81;
            }
            NativeSupport.raw(a1, v73, 0, MethodHandles.Lookup.class);
            v21 = env;
            if (String.class == 0) {
                // goto LABEL_81;
            }
            NativeSupport.raw(a1, v73, 1, String.class);
            v21 = env;
            if (MethodType.class == 0) {
                // goto LABEL_81;
            }
            NativeSupport.raw(a1, v73, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_56;
            }
            v80 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            if (Wh.class == 0) {
                // goto LABEL_56;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_56;
            }
            v84 = env;
            if (self.findStatic == 0) {
                v36 = NativeSupport.raw(a1);
                // goto LABEL_82;
            }
            v239 = NativeSupport.raw(a1, "a");
            v246 = v71.findStatic();
            // goto LABEL_56;
            v21 = env;
            if (Class.class == 0) {
                // goto LABEL_81;
            }
            v87 = NativeSupport.raw(a1, 2, Class.class, 0, v239, v80);
            if (Long.class == 0) {
                // goto LABEL_56;
            }
            v91 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_165;
            }
            v94 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v87[0] = v94;
            v87[1] = Long.TYPE;
            // label LABEL_56:
            v36 = NativeSupport.exceptionOccurred();
            // goto LABEL_82;
            v21 = env;
            if (Object.class == 0) {
                // label LABEL_81:
                v36 = NativeSupport.raw(a1);
                // goto LABEL_82;
            }
            v99 = NativeSupport.raw(a1, 3, Object.class, 0, v87);
            v99[0] = v71;
            v100 = &aWd[1];
            v99[1] = v100;
            v99[2] = v97;
            if (InternalUtil.class == 0) {
                // goto LABEL_56;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_56;
            }
            v245 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_56;
            }
            v245 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            v105 = NewGlobalRef(v245);
            v245 = sub_46EF4360ED20(a1, 60333, v105);
        }
        v21 = env;
        if (Object.class == 0) {
            // goto LABEL_81;
        }
        v22 = NativeSupport.raw(a1, 2, Object.class, 0, v9);
        if (Long.class == 0) {
            // goto LABEL_56;
        }
        if (Long.class == 0) {
            // goto LABEL_56;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_56;
        }
        v28 = Long.valueOf();
        v22[0] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        v29 = Long.valueOf();
        v22[1] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_56;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_56;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_56;
        }
        v33 = InternalUtil.invokeSpread();
        v35 = env;
        if (NativeSupport.hasException()) {
            v36 = NativeSupport.raw(a1);
            // label LABEL_82:
            v108 = env;
            if (Pl.class == 0) {
                // goto LABEL_134;
            }
            if ((NativeSupport.raw(a1, v36, Pl.class)) == 0) {
                // goto LABEL_135;
            }
            // goto LABEL_84;
        }
        v206 = NativeSupport.raw(a1);
        v91 = env;
        if (v206 != 0) {
            // label LABEL_165:
            v36 = NativeSupport.raw(a1);
            // goto LABEL_82;
        }
        if ((NativeSupport.raw(a1, arg0, v33)) == 0) {
            return false;
        }
        v106 = NativeSupport.exceptionOccurred();
        v212 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_135;
        }
        if ((NativeSupport.raw(a1, v106, Pl.class)) == 0) {
            v214 = env;
            // goto LABEL_207;
        }
        // label LABEL_84:
        if (((int)(NativeSupport.raw(60334, v245))) != 0) {
            // goto LABEL_85;
        }
        if (Object.class == 0) {
            // goto LABEL_99;
        }
        if (lookup == 0) {
            // goto LABEL_99;
        }
        v127 = Object.lookup();
        // goto LABEL_99;
        v110 = env;
        if (Class.class == 0) {
            // goto LABEL_119;
        }
        v129 = NativeSupport.raw(a1, 3, Class.class, 0);
        v110 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_119;
        }
        NativeSupport.raw(a1, v129, 0, MethodHandles.Lookup.class);
        v110 = env;
        if (String.class == 0) {
            // goto LABEL_119;
        }
        NativeSupport.raw(a1, v129, 1, String.class);
        v110 = env;
        if (MethodType.class == 0) {
            // goto LABEL_119;
        }
        NativeSupport.raw(a1, v129, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_99;
        }
        v136 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_99;
        }
        // goto LABEL_99;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_99;
        }
        v138 = env;
        if (self.findStatic == 0) {
            v125 = NativeSupport.raw(a1);
            // goto LABEL_120;
        }
        v240 = NativeSupport.raw(a1, "a");
        v127.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_99:
            v125 = NativeSupport.exceptionOccurred();
            // goto LABEL_120;
        }
        if (Pl.class == 0) {
            v170 = NativeSupport.exceptionOccurred();
            // goto LABEL_133;
        }
        v143 = env;
        v144 = NativeSupport.raw(a1, 3, Class.class, 0, v240, v136);
        v143 = env;
        NativeSupport.raw(a1, v144, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_118;
        }
        v149 = env;
        if (Long.TYPE == 0) {
            v156 = NativeSupport.raw(a1);
            // goto LABEL_206;
        }
        v151 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v144[1] = v151;
        v144[2] = Long.TYPE;
        // label LABEL_118:
        // label LABEL_206:
        v214 = env;
        // label LABEL_207:
        if ((NativeSupport.raw(a1, v156, Pl.class)) != 0) {
            // goto LABEL_122;
        }
        // goto LABEL_135;
        v143 = env;
        v229 = NativeSupport.raw(a1, 3, Object.class, 0, v144);
        v229[0] = v127;
        v229[1] = "E";
        v229[2] = v155;
        v245 = InternalUtil.invokeMethodHandle();
        v245 = InternalUtil.spreadOf();
        v235 = NewGlobalRef(v245);
        v245 = sub_46EF4360ED20(a1, 60334, v235);
        // label LABEL_85:
        v110 = env;
        v111 = NativeSupport.raw(a1, 3, Object.class, 0);
        v111[0] = v156;
        if (Long.class == 0) {
            // goto LABEL_99;
        }
        if (Long.class == 0) {
            // goto LABEL_99;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_99;
        }
        v117 = Long.valueOf();
        v111[1] = v117;
        if (NativeSupport.hasException()) {
            // goto LABEL_99;
        }
        v118 = Long.valueOf();
        v111[2] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_99;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_99;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_99;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_99;
        }
        v122 = InternalUtil.invokeSpread();
        v124 = env;
        if (NativeSupport.hasException()) {
            v125 = NativeSupport.raw(a1);
            // goto LABEL_120;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_99;
        }
        if (v122 != 0) {
            Throw(v122);
            // goto LABEL_99;
        }
        v220 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_99;
        v125 = NativeSupport.raw(a1);
        // label LABEL_120:
        v108 = env;
        if ((NativeSupport.raw(a1, v125, Pl.class)) != 0) {
            // label LABEL_122:
            if (((int)(NativeSupport.raw(60335, v245))) == 0) {
                v172 = Object.lookup();
                return false;
                v174 = new Class[3];
                v174[0] = MethodHandles.Lookup.class;
                v174[1] = String.class;
                v174[2] = MethodType.class;
                v181 = MethodType.methodType();
                return false;
                v172.findStatic();
                return false;
                v186 = new Class[3];
                v189 = env;
                NativeSupport.raw(a1, v186, 0, Object.class);
                v186[1] = Long.TYPE;
                v186[2] = Long.TYPE;
                v197 = MethodType.methodType();
                v199 = new Object[3];
                v199[0] = v172;
                v199[1] = "E";
                v199[2] = v197;
                v245 = InternalUtil.invokeMethodHandle();
                v245 = InternalUtil.spreadOf();
                v205 = NewGlobalRef(v245);
                v245 = sub_46EF4360ED20(a1, 60335, v205);
            }
            v159 = new Object[3];
            v159[0] = v125;
            v165 = Long.valueOf();
            v159[1] = v165;
            v166 = Long.valueOf();
            v159[2] = v166;
            v170 = InternalUtil.invokeSpread();
            if (v170 == 0) {
                return false;
            }
            // label LABEL_133:
            Throw(v170);
            return false;
        }
        // label LABEL_135:
        Throw(v125);
        return false;
        // label LABEL_134:
        NativeSupport.raw(a1);
        // goto LABEL_135;
        // label LABEL_119:
        v125 = NativeSupport.raw(a1);
        // goto LABEL_120;
        // goto LABEL_118;
        v156 = NativeSupport.raw(a1);
        // goto LABEL_206;
        if ((v19 != 0) && (v210 != 0)) {
            v224 = Wh.R();
            Wh.X();
        }
    }

    // native EA: 0x46ef420e4a80  ((La/fS;)Z)
    // lift confidence: low
    public static boolean g(fS arg0) {
            long v9;
            long v14;
            long v15;
            long v19;
            long v21;
            long v22;
            long v28;
            long v29;
            long v33;
            long v35;
            long v36;
            long v38;
            long v40;
            long v47;
            long v52;
            long v58;
            long v61;
            long v63;
            long v69;
            long v71;
            long v73;
            long v80;
            long v84;
            long v87;
            long v91;
            long v94;
            long v97;
            long v99;
            long v100;
            long v105;
            long v106;
            long v108;
            long v110;
            long v111;
            long v117;
            long v118;
            long v122;
            long v124;
            long v125;
            long v127;
            long v129;
            long v136;
            long v138;
            long v143;
            long v144;
            long v149;
            long v151;
            long v155;
            long v156;
            long v159;
            long v165;
            long v166;
            long v170;
            long v172;
            long v174;
            long v181;
            long v186;
            long v189;
            long v197;
            long v199;
            long v205;
            byte v206;
            byte v210;
            long v212;
            long v214;
            long v220;
            byte v224;
            long v229;
            long v235;
            long v239;
            long v240;
            long v245;
            long v246;

        if (((int)(NativeSupport.raw(60338, v245))) == 0) {
            v38 = Object.lookup();
            return false;
            v40 = new Class[3];
            v40[0] = MethodHandles.Lookup.class;
            v40[1] = String.class;
            v40[2] = MethodType.class;
            v47 = MethodType.methodType();
            v246 = v38.findStatic();
            return false;
            v52 = new Class[2];
            v58 = GetStaticObjectField(Long.class);
            v52[0] = v58;
            v52[1] = Long.TYPE;
            v61 = MethodType.methodType();
            v63 = new Object[3];
            v63[0] = v38;
            v63[1] = "E";
            v63[2] = v61;
            v245 = InternalUtil.invokeMethodHandle();
            v245 = InternalUtil.spreadOf();
            v69 = NewGlobalRef(v245);
            v245 = sub_46EF4360ED20(a1, 60338, v69);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(60339, v245))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_56;
            }
            if (lookup == 0) {
                // goto LABEL_56;
            }
            v71 = Object.lookup();
            // goto LABEL_56;
            v21 = env;
            if (Class.class == 0) {
                // goto LABEL_81;
            }
            v73 = NativeSupport.raw(a1, 3, Class.class, 0);
            v21 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_81;
            }
            NativeSupport.raw(a1, v73, 0, MethodHandles.Lookup.class);
            v21 = env;
            if (String.class == 0) {
                // goto LABEL_81;
            }
            NativeSupport.raw(a1, v73, 1, String.class);
            v21 = env;
            if (MethodType.class == 0) {
                // goto LABEL_81;
            }
            NativeSupport.raw(a1, v73, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_56;
            }
            v80 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            if (Wh.class == 0) {
                // goto LABEL_56;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_56;
            }
            v84 = env;
            if (self.findStatic == 0) {
                v36 = NativeSupport.raw(a1);
                // goto LABEL_82;
            }
            v239 = NativeSupport.raw(a1, "a");
            v246 = v71.findStatic();
            // goto LABEL_56;
            v21 = env;
            if (Class.class == 0) {
                // goto LABEL_81;
            }
            v87 = NativeSupport.raw(a1, 2, Class.class, 0, v239, v80);
            if (Long.class == 0) {
                // goto LABEL_56;
            }
            v91 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_165;
            }
            v94 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v87[0] = v94;
            v87[1] = Long.TYPE;
            // label LABEL_56:
            v36 = NativeSupport.exceptionOccurred();
            // goto LABEL_82;
            v21 = env;
            if (Object.class == 0) {
                // label LABEL_81:
                v36 = NativeSupport.raw(a1);
                // goto LABEL_82;
            }
            v99 = NativeSupport.raw(a1, 3, Object.class, 0, v87);
            v99[0] = v71;
            v100 = &aWd[1];
            v99[1] = v100;
            v99[2] = v97;
            if (InternalUtil.class == 0) {
                // goto LABEL_56;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_56;
            }
            v245 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_56;
            }
            v245 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            v105 = NewGlobalRef(v245);
            v245 = sub_46EF4360ED20(a1, 60339, v105);
        }
        v21 = env;
        if (Object.class == 0) {
            // goto LABEL_81;
        }
        v22 = NativeSupport.raw(a1, 2, Object.class, 0, v9);
        if (Long.class == 0) {
            // goto LABEL_56;
        }
        if (Long.class == 0) {
            // goto LABEL_56;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_56;
        }
        v28 = Long.valueOf();
        v22[0] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        v29 = Long.valueOf();
        v22[1] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_56;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_56;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_56;
        }
        v33 = InternalUtil.invokeSpread();
        v35 = env;
        if (NativeSupport.hasException()) {
            v36 = NativeSupport.raw(a1);
            // label LABEL_82:
            v108 = env;
            if (Pl.class == 0) {
                // goto LABEL_134;
            }
            if ((NativeSupport.raw(a1, v36, Pl.class)) == 0) {
                // goto LABEL_135;
            }
            // goto LABEL_84;
        }
        v206 = NativeSupport.raw(a1);
        v91 = env;
        if (v206 != 0) {
            // label LABEL_165:
            v36 = NativeSupport.raw(a1);
            // goto LABEL_82;
        }
        if ((NativeSupport.raw(a1, arg0, v33)) == 0) {
            return false;
        }
        v106 = NativeSupport.exceptionOccurred();
        v212 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_135;
        }
        if ((NativeSupport.raw(a1, v106, Pl.class)) == 0) {
            v214 = env;
            // goto LABEL_207;
        }
        // label LABEL_84:
        if (((int)(NativeSupport.raw(60340, v245))) != 0) {
            // goto LABEL_85;
        }
        if (Object.class == 0) {
            // goto LABEL_99;
        }
        if (lookup == 0) {
            // goto LABEL_99;
        }
        v127 = Object.lookup();
        // goto LABEL_99;
        v110 = env;
        if (Class.class == 0) {
            // goto LABEL_119;
        }
        v129 = NativeSupport.raw(a1, 3, Class.class, 0);
        v110 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_119;
        }
        NativeSupport.raw(a1, v129, 0, MethodHandles.Lookup.class);
        v110 = env;
        if (String.class == 0) {
            // goto LABEL_119;
        }
        NativeSupport.raw(a1, v129, 1, String.class);
        v110 = env;
        if (MethodType.class == 0) {
            // goto LABEL_119;
        }
        NativeSupport.raw(a1, v129, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_99;
        }
        v136 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_99;
        }
        // goto LABEL_99;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_99;
        }
        v138 = env;
        if (self.findStatic == 0) {
            v125 = NativeSupport.raw(a1);
            // goto LABEL_120;
        }
        v240 = NativeSupport.raw(a1, "a");
        v127.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_99:
            v125 = NativeSupport.exceptionOccurred();
            // goto LABEL_120;
        }
        if (Pl.class == 0) {
            v170 = NativeSupport.exceptionOccurred();
            // goto LABEL_133;
        }
        v143 = env;
        v144 = NativeSupport.raw(a1, 3, Class.class, 0, v240, v136);
        v143 = env;
        NativeSupport.raw(a1, v144, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_118;
        }
        v149 = env;
        if (Long.TYPE == 0) {
            v156 = NativeSupport.raw(a1);
            // goto LABEL_206;
        }
        v151 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v144[1] = v151;
        v144[2] = Long.TYPE;
        // label LABEL_118:
        // label LABEL_206:
        v214 = env;
        // label LABEL_207:
        if ((NativeSupport.raw(a1, v156, Pl.class)) != 0) {
            // goto LABEL_122;
        }
        // goto LABEL_135;
        v143 = env;
        v229 = NativeSupport.raw(a1, 3, Object.class, 0, v144);
        v229[0] = v127;
        v229[1] = "E";
        v229[2] = v155;
        v245 = InternalUtil.invokeMethodHandle();
        v245 = InternalUtil.spreadOf();
        v235 = NewGlobalRef(v245);
        v245 = sub_46EF4360ED20(a1, 60340, v235);
        // label LABEL_85:
        v110 = env;
        v111 = NativeSupport.raw(a1, 3, Object.class, 0);
        v111[0] = v156;
        if (Long.class == 0) {
            // goto LABEL_99;
        }
        if (Long.class == 0) {
            // goto LABEL_99;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_99;
        }
        v117 = Long.valueOf();
        v111[1] = v117;
        if (NativeSupport.hasException()) {
            // goto LABEL_99;
        }
        v118 = Long.valueOf();
        v111[2] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_99;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_99;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_99;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_99;
        }
        v122 = InternalUtil.invokeSpread();
        v124 = env;
        if (NativeSupport.hasException()) {
            v125 = NativeSupport.raw(a1);
            // goto LABEL_120;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_99;
        }
        if (v122 != 0) {
            Throw(v122);
            // goto LABEL_99;
        }
        v220 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_99;
        v125 = NativeSupport.raw(a1);
        // label LABEL_120:
        v108 = env;
        if ((NativeSupport.raw(a1, v125, Pl.class)) != 0) {
            // label LABEL_122:
            if (((int)(NativeSupport.raw(60341, v245))) == 0) {
                v172 = Object.lookup();
                return false;
                v174 = new Class[3];
                v174[0] = MethodHandles.Lookup.class;
                v174[1] = String.class;
                v174[2] = MethodType.class;
                v181 = MethodType.methodType();
                return false;
                v172.findStatic();
                return false;
                v186 = new Class[3];
                v189 = env;
                NativeSupport.raw(a1, v186, 0, Object.class);
                v186[1] = Long.TYPE;
                v186[2] = Long.TYPE;
                v197 = MethodType.methodType();
                v199 = new Object[3];
                v199[0] = v172;
                v199[1] = "E";
                v199[2] = v197;
                v245 = InternalUtil.invokeMethodHandle();
                v245 = InternalUtil.spreadOf();
                v205 = NewGlobalRef(v245);
                v245 = sub_46EF4360ED20(a1, 60341, v205);
            }
            v159 = new Object[3];
            v159[0] = v125;
            v165 = Long.valueOf();
            v159[1] = v165;
            v166 = Long.valueOf();
            v159[2] = v166;
            v170 = InternalUtil.invokeSpread();
            if (v170 == 0) {
                return false;
            }
            // label LABEL_133:
            Throw(v170);
            return false;
        }
        // label LABEL_135:
        Throw(v125);
        return false;
        // label LABEL_134:
        NativeSupport.raw(a1);
        // goto LABEL_135;
        // label LABEL_119:
        v125 = NativeSupport.raw(a1);
        // goto LABEL_120;
        // goto LABEL_118;
        v156 = NativeSupport.raw(a1);
        // goto LABEL_206;
        if ((v19 != 0) && (v210 != 0)) {
            v224 = Wh.R();
            Wh.X();
        }
    }

    // native EA: 0x46ef420e7150  ((La/fS;)Z)
    // lift confidence: low
    public static boolean I(fS arg0) {
            long v9;
            long v14;
            long v15;
            long v19;
            long v21;
            long v22;
            long v28;
            long v29;
            long v33;
            long v35;
            long v36;
            long v38;
            long v40;
            long v47;
            long v52;
            long v58;
            long v61;
            long v63;
            long v69;
            long v71;
            long v73;
            long v80;
            long v84;
            long v87;
            long v91;
            long v94;
            long v97;
            long v99;
            long v100;
            long v105;
            long v106;
            long v108;
            long v110;
            long v111;
            long v117;
            long v118;
            long v122;
            long v124;
            long v125;
            long v127;
            long v129;
            long v136;
            long v138;
            long v143;
            long v144;
            long v149;
            long v151;
            long v155;
            long v156;
            long v159;
            long v165;
            long v166;
            long v170;
            long v172;
            long v174;
            long v181;
            long v186;
            long v189;
            long v197;
            long v199;
            long v205;
            byte v206;
            byte v210;
            long v212;
            long v214;
            long v220;
            byte v224;
            long v229;
            long v235;
            long v239;
            long v240;
            long v245;
            long v246;

        if (((int)(NativeSupport.raw(60344, v245))) == 0) {
            v38 = Object.lookup();
            return false;
            v40 = new Class[3];
            v40[0] = MethodHandles.Lookup.class;
            v40[1] = String.class;
            v40[2] = MethodType.class;
            v47 = MethodType.methodType();
            v246 = v38.findStatic();
            return false;
            v52 = new Class[2];
            v58 = GetStaticObjectField(Long.class);
            v52[0] = v58;
            v52[1] = Long.TYPE;
            v61 = MethodType.methodType();
            v63 = new Object[3];
            v63[0] = v38;
            v63[1] = "E";
            v63[2] = v61;
            v245 = InternalUtil.invokeMethodHandle();
            v245 = InternalUtil.spreadOf();
            v69 = NewGlobalRef(v245);
            v245 = sub_46EF4360ED20(a1, 60344, v69);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(60345, v245))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_56;
            }
            if (lookup == 0) {
                // goto LABEL_56;
            }
            v71 = Object.lookup();
            // goto LABEL_56;
            v21 = env;
            if (Class.class == 0) {
                // goto LABEL_81;
            }
            v73 = NativeSupport.raw(a1, 3, Class.class, 0);
            v21 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_81;
            }
            NativeSupport.raw(a1, v73, 0, MethodHandles.Lookup.class);
            v21 = env;
            if (String.class == 0) {
                // goto LABEL_81;
            }
            NativeSupport.raw(a1, v73, 1, String.class);
            v21 = env;
            if (MethodType.class == 0) {
                // goto LABEL_81;
            }
            NativeSupport.raw(a1, v73, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_56;
            }
            v80 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            if (Wh.class == 0) {
                // goto LABEL_56;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_56;
            }
            v84 = env;
            if (self.findStatic == 0) {
                v36 = NativeSupport.raw(a1);
                // goto LABEL_82;
            }
            v239 = NativeSupport.raw(a1, "a");
            v246 = v71.findStatic();
            // goto LABEL_56;
            v21 = env;
            if (Class.class == 0) {
                // goto LABEL_81;
            }
            v87 = NativeSupport.raw(a1, 2, Class.class, 0, v239, v80);
            if (Long.class == 0) {
                // goto LABEL_56;
            }
            v91 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_165;
            }
            v94 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v87[0] = v94;
            v87[1] = Long.TYPE;
            // label LABEL_56:
            v36 = NativeSupport.exceptionOccurred();
            // goto LABEL_82;
            v21 = env;
            if (Object.class == 0) {
                // label LABEL_81:
                v36 = NativeSupport.raw(a1);
                // goto LABEL_82;
            }
            v99 = NativeSupport.raw(a1, 3, Object.class, 0, v87);
            v99[0] = v71;
            v100 = &aWd[1];
            v99[1] = v100;
            v99[2] = v97;
            if (InternalUtil.class == 0) {
                // goto LABEL_56;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_56;
            }
            v245 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_56;
            }
            v245 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            v105 = NewGlobalRef(v245);
            v245 = sub_46EF4360ED20(a1, 60345, v105);
        }
        v21 = env;
        if (Object.class == 0) {
            // goto LABEL_81;
        }
        v22 = NativeSupport.raw(a1, 2, Object.class, 0, v9);
        if (Long.class == 0) {
            // goto LABEL_56;
        }
        if (Long.class == 0) {
            // goto LABEL_56;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_56;
        }
        v28 = Long.valueOf();
        v22[0] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        v29 = Long.valueOf();
        v22[1] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_56;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_56;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_56;
        }
        v33 = InternalUtil.invokeSpread();
        v35 = env;
        if (NativeSupport.hasException()) {
            v36 = NativeSupport.raw(a1);
            // label LABEL_82:
            v108 = env;
            if (Pl.class == 0) {
                // goto LABEL_134;
            }
            if ((NativeSupport.raw(a1, v36, Pl.class)) == 0) {
                // goto LABEL_135;
            }
            // goto LABEL_84;
        }
        v206 = NativeSupport.raw(a1);
        v91 = env;
        if (v206 != 0) {
            // label LABEL_165:
            v36 = NativeSupport.raw(a1);
            // goto LABEL_82;
        }
        if ((NativeSupport.raw(a1, arg0, v33)) == 0) {
            return false;
        }
        v106 = NativeSupport.exceptionOccurred();
        v212 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_135;
        }
        if ((NativeSupport.raw(a1, v106, Pl.class)) == 0) {
            v214 = env;
            // goto LABEL_207;
        }
        // label LABEL_84:
        if (((int)(NativeSupport.raw(60346, v245))) != 0) {
            // goto LABEL_85;
        }
        if (Object.class == 0) {
            // goto LABEL_99;
        }
        if (lookup == 0) {
            // goto LABEL_99;
        }
        v127 = Object.lookup();
        // goto LABEL_99;
        v110 = env;
        if (Class.class == 0) {
            // goto LABEL_119;
        }
        v129 = NativeSupport.raw(a1, 3, Class.class, 0);
        v110 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_119;
        }
        NativeSupport.raw(a1, v129, 0, MethodHandles.Lookup.class);
        v110 = env;
        if (String.class == 0) {
            // goto LABEL_119;
        }
        NativeSupport.raw(a1, v129, 1, String.class);
        v110 = env;
        if (MethodType.class == 0) {
            // goto LABEL_119;
        }
        NativeSupport.raw(a1, v129, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_99;
        }
        v136 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_99;
        }
        // goto LABEL_99;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_99;
        }
        v138 = env;
        if (self.findStatic == 0) {
            v125 = NativeSupport.raw(a1);
            // goto LABEL_120;
        }
        v240 = NativeSupport.raw(a1, "a");
        v127.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_99:
            v125 = NativeSupport.exceptionOccurred();
            // goto LABEL_120;
        }
        if (Pl.class == 0) {
            v170 = NativeSupport.exceptionOccurred();
            // goto LABEL_133;
        }
        v143 = env;
        v144 = NativeSupport.raw(a1, 3, Class.class, 0, v240, v136);
        v143 = env;
        NativeSupport.raw(a1, v144, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_118;
        }
        v149 = env;
        if (Long.TYPE == 0) {
            v156 = NativeSupport.raw(a1);
            // goto LABEL_206;
        }
        v151 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v144[1] = v151;
        v144[2] = Long.TYPE;
        // label LABEL_118:
        // label LABEL_206:
        v214 = env;
        // label LABEL_207:
        if ((NativeSupport.raw(a1, v156, Pl.class)) != 0) {
            // goto LABEL_122;
        }
        // goto LABEL_135;
        v143 = env;
        v229 = NativeSupport.raw(a1, 3, Object.class, 0, v144);
        v229[0] = v127;
        v229[1] = "E";
        v229[2] = v155;
        v245 = InternalUtil.invokeMethodHandle();
        v245 = InternalUtil.spreadOf();
        v235 = NewGlobalRef(v245);
        v245 = sub_46EF4360ED20(a1, 60346, v235);
        // label LABEL_85:
        v110 = env;
        v111 = NativeSupport.raw(a1, 3, Object.class, 0);
        v111[0] = v156;
        if (Long.class == 0) {
            // goto LABEL_99;
        }
        if (Long.class == 0) {
            // goto LABEL_99;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_99;
        }
        v117 = Long.valueOf();
        v111[1] = v117;
        if (NativeSupport.hasException()) {
            // goto LABEL_99;
        }
        v118 = Long.valueOf();
        v111[2] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_99;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_99;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_99;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_99;
        }
        v122 = InternalUtil.invokeSpread();
        v124 = env;
        if (NativeSupport.hasException()) {
            v125 = NativeSupport.raw(a1);
            // goto LABEL_120;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_99;
        }
        if (v122 != 0) {
            Throw(v122);
            // goto LABEL_99;
        }
        v220 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_99;
        v125 = NativeSupport.raw(a1);
        // label LABEL_120:
        v108 = env;
        if ((NativeSupport.raw(a1, v125, Pl.class)) != 0) {
            // label LABEL_122:
            if (((int)(NativeSupport.raw(60347, v245))) == 0) {
                v172 = Object.lookup();
                return false;
                v174 = new Class[3];
                v174[0] = MethodHandles.Lookup.class;
                v174[1] = String.class;
                v174[2] = MethodType.class;
                v181 = MethodType.methodType();
                return false;
                v172.findStatic();
                return false;
                v186 = new Class[3];
                v189 = env;
                NativeSupport.raw(a1, v186, 0, Object.class);
                v186[1] = Long.TYPE;
                v186[2] = Long.TYPE;
                v197 = MethodType.methodType();
                v199 = new Object[3];
                v199[0] = v172;
                v199[1] = "E";
                v199[2] = v197;
                v245 = InternalUtil.invokeMethodHandle();
                v245 = InternalUtil.spreadOf();
                v205 = NewGlobalRef(v245);
                v245 = sub_46EF4360ED20(a1, 60347, v205);
            }
            v159 = new Object[3];
            v159[0] = v125;
            v165 = Long.valueOf();
            v159[1] = v165;
            v166 = Long.valueOf();
            v159[2] = v166;
            v170 = InternalUtil.invokeSpread();
            if (v170 == 0) {
                return false;
            }
            // label LABEL_133:
            Throw(v170);
            return false;
        }
        // label LABEL_135:
        Throw(v125);
        return false;
        // label LABEL_134:
        NativeSupport.raw(a1);
        // goto LABEL_135;
        // label LABEL_119:
        v125 = NativeSupport.raw(a1);
        // goto LABEL_120;
        // goto LABEL_118;
        v156 = NativeSupport.raw(a1);
        // goto LABEL_206;
        if ((v19 != 0) && (v210 != 0)) {
            v224 = Wh.R();
            Wh.X();
        }
    }

    public static void O(int[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static int[] p() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef420e9820  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef420e9830  ((JJ)I)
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
        if (Wh.class == 0) {
            // goto LABEL_138;
        }
        if (Wh.d == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Wh.d == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Wh.d.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Wh.d[0] != 0) {
            // goto LABEL_7;
        }
        if (Wh.class == 0) {
            // goto LABEL_138;
        }
        if (Wh.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Wh.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Wh.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Wh.b[0] != 0) && ((Wh.b[0] instanceof String) != 0)) {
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
                    v62 = ((-5) + ((v5 >> 35) & 0x7F)) + ((((-5) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Wh.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Wh.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Wh.b[0].toCharArray();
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
                        if (Wh.class == 0) {
                            break;
                        }
                        if (Wh.d == 0) {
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
                        if (Wh.d == 0) {
                            // goto LABEL_135;
                        }
                        Wh.d[(int)v6] = v50;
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

    // native EA: 0x46ef420ea850  (()V)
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
            long v151;
            long v153;
            long v155;
            long v157;
            long v159;
            long v161;
            long v163;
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
            long v188;
            long v189;
            long v190;
            long v191;
            long v192;
            long v193;
            long v194;
            long v195;
            long v196;
            long v197;
            long v198;
            long v199;
            long v200;
            Object[] v202 = new Object[37];
            Object[] v212 = new Object[4];
            Object[] v215 = new Object[3];
            Object[] v217 = new Object[4];
            Object[] v219 = new Object[5];
            Object[] v222 = new Object[6];
            Object[] v225 = new Object[6];
            Object[] v228 = new Object[6];
            Object[] v231 = new Object[6];
            Object[] v234 = new Object[8];
            Object[] v237 = new Object[8];
            Object[] v240 = new Object[4];
            Object[] v241 = new Object[7];
            Object[] v243 = new Object[6];
            Object[] v245 = new Object[8];
            Object[] v247 = new Object[8];
            Object[] v249 = new Object[6];
            Object[] v250 = new Object[6];
            Object[] v251 = new Object[6];
            Object[] v252 = new Object[6];
            Object[] v253 = new Object[6];
            Object[] v254 = new Object[6];
            Object[] v255 = new Object[6];
            Object[] v256 = new Object[6];
            Object[] v257 = new Object[6];
            Object[] v258 = new Object[11];

        if (((int)(NativeSupport.raw(60352, v200))) != 0) {
            if (Wh.b != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x26001E003D0039);
            v200 = v35.intern();
            v37 = NewGlobalRef(v200);
            v200 = sub_46EF4360ED20(env, 60352, v37);
            if (Wh.b != 0) {
                // label LABEL_7:
                Wh.b[0] = v200;
                if (((int)(NativeSupport.raw(60353, v199))) != 0) {
                } else {
                    __rdtsc();
                    v39 = NativeSupport.newString(&0x40007D004D0036);
                    v199 = v39.intern();
                    v41 = NewGlobalRef(v199);
                    v199 = sub_46EF4360ED20(env, 60353, v41);
                }
                Wh.b[1] = v199;
                if (((int)(NativeSupport.raw(60354, v198))) != 0) {
                } else {
                    __rdtsc();
                    v42 = NativeSupport.newString(&0x41000400230008);
                    v198 = v42.intern();
                    v44 = NewGlobalRef(v198);
                    v198 = sub_46EF4360ED20(env, 60354, v44);
                }
                Wh.b[2] = v198;
                if (((int)(NativeSupport.raw(60355, v197))) != 0) {
                } else {
                    __rdtsc();
                    v45 = NativeSupport.newString(&0x5D006C00050025);
                    v197 = v45.intern();
                    v47 = NewGlobalRef(v197);
                    v197 = sub_46EF4360ED20(env, 60355, v47);
                }
                Wh.b[3] = v197;
                if (((int)(NativeSupport.raw(60356, v196))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v48 = NativeSupport.newString(stack);
                    v196 = v48.intern();
                    v50 = NewGlobalRef(v196);
                    v196 = sub_46EF4360ED20(env, 60356, v50);
                }
                Wh.b[4] = v196;
                if (((int)(NativeSupport.raw(60358, v195))) != 0) {
                } else {
                    __rdtsc();
                    v51 = NativeSupport.newString(&0x100024004E0032);
                    v195 = v51.intern();
                    v53 = NewGlobalRef(v195);
                    v195 = sub_46EF4360ED20(env, 60358, v53);
                }
                Wh.b[5] = v195;
                if (((int)(NativeSupport.raw(60359, v194))) != 0) {
                } else {
                    __rdtsc();
                    v54 = NativeSupport.newString(&0x6A0039005A0006);
                    v194 = v54.intern();
                    v56 = NewGlobalRef(v194);
                    v194 = sub_46EF4360ED20(env, 60359, v56);
                }
                Wh.b[6] = v194;
                Wh.b[7] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(60360, v193))) != 0) {
                    if (Wh.d != 0) {
                        // label LABEL_35:
                        Wh.d[7] = v193;
                        if (((int)(NativeSupport.raw(60361, v192))) != 0) {
                        } else {
                            __rdtsc();
                            v60 = NativeSupport.newString(&0x6A0032005C0025);
                            v192 = v60.intern();
                            v62 = NewGlobalRef(v192);
                            v192 = sub_46EF4360ED20(env, 60361, v62);
                        }
                        Wh.b[8] = v192;
                        if (((int)(NativeSupport.raw(60363, v191))) != 0) {
                        } else {
                            __rdtsc();
                            v63 = NativeSupport.newString(&0x560048005E007F);
                            v191 = v63.intern();
                            v65 = NewGlobalRef(v191);
                            v191 = sub_46EF4360ED20(env, 60363, v65);
                        }
                        Wh.b[9] = v191;
                        Wh.b[10] = Void.TYPE;
                        if (((int)(NativeSupport.raw(60365, v190))) != 0) {
                            if (Wh.d != 0) {
                                // goto LABEL_51;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v66 = NativeSupport.newString(stack);
                            v190 = v66.intern();
                            v68 = NewGlobalRef(v190);
                            v190 = sub_46EF4360ED20(env, 60365, v68);
                            if (Wh.d != 0) {
                                // label LABEL_51:
                                Wh.d[10] = v190;
                                if (((int)(NativeSupport.raw(60366, v189))) != 0) {
                                } else {
                                    __rdtsc();
                                    v69 = NativeSupport.newString(&0x3D003A00600023);
                                    v189 = v69.intern();
                                    v71 = NewGlobalRef(v189);
                                    v189 = sub_46EF4360ED20(env, 60366, v71);
                                }
                                Wh.b[11] = v189;
                                if (((int)(NativeSupport.raw(60367, v188))) != 0) {
                                } else {
                                    __rdtsc();
                                    v72 = NativeSupport.newString(stack);
                                    v188 = v72.intern();
                                    v74 = NewGlobalRef(v188);
                                    v188 = sub_46EF4360ED20(env, 60367, v74);
                                }
                                Wh.b[12] = v188;
                                if (((int)(NativeSupport.raw(60368, v187))) != 0) {
                                } else {
                                    __rdtsc();
                                    v75 = NativeSupport.newString(&2555934);
                                    v187 = v75.intern();
                                    v77 = NewGlobalRef(v187);
                                    v187 = sub_46EF4360ED20(env, 60368, v77);
                                }
                                Wh.b[13] = v187;
                                if (((int)(NativeSupport.raw(60370, v186))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v78 = NativeSupport.newString(stack);
                                    v186 = v78.intern();
                                    v80 = NewGlobalRef(v186);
                                    v186 = sub_46EF4360ED20(env, 60370, v80);
                                }
                                Wh.b[14] = v186;
                                if (((int)(NativeSupport.raw(60372, v185))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v81 = NativeSupport.newString(stack);
                                    v185 = v81.intern();
                                    v83 = NewGlobalRef(v185);
                                    v185 = sub_46EF4360ED20(env, 60372, v83);
                                }
                                Wh.b[15] = v185;
                                if (((int)(NativeSupport.raw(60374, v184))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v85 = NativeSupport.newString(stack);
                                    v184 = v85.intern();
                                    v87 = NewGlobalRef(v184);
                                    v184 = sub_46EF4360ED20(env, 60374, v87);
                                }
                                Wh.b[16] = v184;
                                if (((int)(NativeSupport.raw(60376, v183))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v89 = NativeSupport.newString(stack);
                                    v183 = v89.intern();
                                    v91 = NewGlobalRef(v183);
                                    v183 = sub_46EF4360ED20(env, 60376, v91);
                                }
                                Wh.b[17] = v183;
                                if (((int)(NativeSupport.raw(60377, v182))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v93 = NativeSupport.newString(stack);
                                    v182 = v93.intern();
                                    v95 = NewGlobalRef(v182);
                                    v182 = sub_46EF4360ED20(env, 60377, v95);
                                }
                                Wh.b[18] = v182;
                                if (((int)(NativeSupport.raw(60378, v181))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v97 = NativeSupport.newString(stack);
                                    v181 = v97.intern();
                                    v99 = NewGlobalRef(v181);
                                    v181 = sub_46EF4360ED20(env, 60378, v99);
                                }
                                Wh.b[19] = v181;
                                if (((int)(NativeSupport.raw(60379, v180))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v101 = NativeSupport.newString(stack);
                                    v180 = v101.intern();
                                    v103 = NewGlobalRef(v180);
                                    v180 = sub_46EF4360ED20(env, 60379, v103);
                                }
                                Wh.b[20] = v180;
                                if (((int)(NativeSupport.raw(60380, v179))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v105 = NativeSupport.newString(stack);
                                    v179 = v105.intern();
                                    v107 = NewGlobalRef(v179);
                                    v179 = sub_46EF4360ED20(env, 60380, v107);
                                }
                                Wh.b[21] = v179;
                                if (((int)(NativeSupport.raw(60381, v178))) != 0) {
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
                                    v109 = NativeSupport.newString(stack);
                                    v178 = v109.intern();
                                    v111 = NewGlobalRef(v178);
                                    v178 = sub_46EF4360ED20(env, 60381, v111);
                                }
                                Wh.b[22] = v178;
                                if (((int)(NativeSupport.raw(60382, v177))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v113 = NativeSupport.newString(stack);
                                    v177 = v113.intern();
                                    v115 = NewGlobalRef(v177);
                                    v177 = sub_46EF4360ED20(env, 60382, v115);
                                }
                                Wh.b[23] = v177;
                                if (((int)(NativeSupport.raw(60383, v176))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v117 = NativeSupport.newString(stack);
                                    v176 = v117.intern();
                                    v119 = NewGlobalRef(v176);
                                    v176 = sub_46EF4360ED20(env, 60383, v119);
                                }
                                Wh.b[24] = v176;
                                if (((int)(NativeSupport.raw(60384, v175))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v121 = NativeSupport.newString(stack);
                                    v175 = v121.intern();
                                    v123 = NewGlobalRef(v175);
                                    v175 = sub_46EF4360ED20(env, 60384, v123);
                                }
                                Wh.b[25] = v175;
                                if (((int)(NativeSupport.raw(60385, v174))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v125 = NativeSupport.newString(stack);
                                    v174 = v125.intern();
                                    v127 = NewGlobalRef(v174);
                                    v174 = sub_46EF4360ED20(env, 60385, v127);
                                }
                                Wh.b[26] = v174;
                                if (((int)(NativeSupport.raw(60386, v173))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v129 = NativeSupport.newString(stack);
                                    v173 = v129.intern();
                                    v131 = NewGlobalRef(v173);
                                    v173 = sub_46EF4360ED20(env, 60386, v131);
                                }
                                Wh.b[27] = v173;
                                if (((int)(NativeSupport.raw(60387, v172))) != 0) {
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
                                    v133 = NativeSupport.newString(stack);
                                    v172 = v133.intern();
                                    v135 = NewGlobalRef(v172);
                                    v172 = sub_46EF4360ED20(env, 60387, v135);
                                }
                                Wh.b[28] = v172;
                                if (((int)(NativeSupport.raw(60388, v171))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v137 = NativeSupport.newString(stack);
                                    v171 = v137.intern();
                                    v139 = NewGlobalRef(v171);
                                    v171 = sub_46EF4360ED20(env, 60388, v139);
                                }
                                Wh.b[29] = v171;
                                if (((int)(NativeSupport.raw(60389, v170))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v141 = NativeSupport.newString(stack);
                                    v170 = v141.intern();
                                    v143 = NewGlobalRef(v170);
                                    v170 = sub_46EF4360ED20(env, 60389, v143);
                                }
                                Wh.b[30] = v170;
                                if (((int)(NativeSupport.raw(60390, v169))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v145 = NativeSupport.newString(stack);
                                    v169 = v145.intern();
                                    v147 = NewGlobalRef(v169);
                                    v169 = sub_46EF4360ED20(env, 60390, v147);
                                }
                                Wh.b[31] = v169;
                                if (((int)(NativeSupport.raw(60391, v168))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v149 = NativeSupport.newString(stack);
                                    v168 = v149.intern();
                                    v151 = NewGlobalRef(v168);
                                    v168 = sub_46EF4360ED20(env, 60391, v151);
                                }
                                Wh.b[32] = v168;
                                if (((int)(NativeSupport.raw(60392, v167))) != 0) {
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
                                    v153 = NativeSupport.newString(stack);
                                    v167 = v153.intern();
                                    v155 = NewGlobalRef(v167);
                                    v167 = sub_46EF4360ED20(env, 60392, v155);
                                }
                                Wh.b[33] = v167;
                                if (((int)(NativeSupport.raw(60394, v166))) != 0) {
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
                                    v157 = NativeSupport.newString(stack);
                                    v166 = v157.intern();
                                    v159 = NewGlobalRef(v166);
                                    v166 = sub_46EF4360ED20(env, 60394, v159);
                                }
                                Wh.b[34] = v166;
                                if (((int)(NativeSupport.raw(60396, v165))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v161 = NativeSupport.newString(stack);
                                    v165 = v161.intern();
                                    v163 = NewGlobalRef(v165);
                                    v165 = sub_46EF4360ED20(env, 60396, v163);
                                }
                                Wh.b[35] = v165;
                                return;
                            }
                        }
                        // label LABEL_115:
                        return;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v57 = NativeSupport.newString(stack);
                    v193 = v57.intern();
                    v59 = NewGlobalRef(v193);
                    v193 = sub_46EF4360ED20(env, 60360, v59);
                    if (Wh.d != 0) {
                        // goto LABEL_35;
                    }
                }
                // goto LABEL_115;
            }
        }
        // goto LABEL_115;
    }

    // native EA: 0x46ef420f3160  ((JJ)Ljava/lang/Class;)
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

        v53 = Wh.a(arg0);
        v54 = v53;
        if (Wh.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Wh.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Wh.b[0] == 0) || (v15 = Wh.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Wh.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Wh.class == 0) {
            // goto LABEL_41;
        }
        if (Wh.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Wh.d == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Wh.class, Wh.d);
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
        if (Wh.class == 0) {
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
        if (Wh.class == 0) {
            // goto LABEL_41;
        }
        if (Wh.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Wh.class, Wh.b);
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

    // native EA: 0x46ef420f3940  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef420f3dc0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Wh.class == 0) {
            // goto LABEL_4;
        }
        if (Wh.a == 0) {
            // goto LABEL_4;
        }
        v30 = Wh.a(arg0);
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
                if (Wh.class == 0) {
                    // goto LABEL_4;
                }
                if (Wh.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Wh.b(v30);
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

    // native EA: 0x46ef420f41a0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Wh.class == 0) {
            // goto LABEL_4;
        }
        if (Wh.a == 0) {
            // goto LABEL_4;
        }
        v150 = Wh.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Wh.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Wh.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Wh.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Wh.b[0] != 0) {
            v16 = Wh.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Wh.d == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Wh.d == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Wh.d.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Wh.d[0] != 0) {
                        v150 = Wh.d[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Wh.d[0] != 0) {
                            v150 = Wh.d[0].substring(v151);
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
                            if (Wh.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Wh.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Wh.b(v150);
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
                            if (Wh.d[0] != 0) {
                                v150 = Wh.d[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Wh.d[0] != 0) {
                                    v150 = Wh.d[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Wh.d[0] != 0) {
                                        v150 = Wh.d[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Wh.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Wh.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Wh.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Wh.b == 0) {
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
                                                if (Wh.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Wh.b[(int)v151] = v124;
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
                                                        if (Wh.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Wh.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Wh.b(v150);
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
                                            if (Wh.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Wh.d[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(60393, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 60393, v94);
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
                                                if (((int)(NativeSupport.raw(60395, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 60395, v148);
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
                                            if (Wh.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Wh.d[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Wh.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Wh.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Wh.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Wh.b(&0x38481FF893525);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Wh.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Wh.class == 0) {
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
        v108 = Wh.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Wh.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Wh.b[0].getKey();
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

    // native EA: 0x46ef420f61b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef420f6930  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Wh.class == 0) {
            // goto LABEL_4;
        }
        if (Wh.a == 0) {
            // goto LABEL_4;
        }
        v37 = Wh.a(arg0);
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
                if (Wh.class == 0) {
                    // goto LABEL_4;
                }
                if (Wh.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Wh.b(v37);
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

    // native EA: 0x46ef420f6d90  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Wh.class == 0) {
            // goto LABEL_4;
        }
        if (Wh.a == 0) {
            // goto LABEL_4;
        }
        v315 = Wh.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Wh.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Wh.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Wh.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Wh.b[0] == 0) || (v16 = Wh.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Wh.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Wh.b[0] != 0) {
                v315 = Wh.b[0].getKey();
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
        if (Wh.class == 0) {
            // goto LABEL_4;
        }
        if (Wh.b == 0) {
            // goto LABEL_4;
        }
        v315 = Wh.b(v315);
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
                if (Wh.class == 0) {
                    // goto LABEL_4;
                }
                if (Wh.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Wh.b(v315);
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
        if (Wh.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Wh.a == 0) {
                // goto LABEL_4;
            }
            v315 = Wh.a(&AbstractMap.SimpleImmutableEntry.d[0]);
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
            if (((int)(NativeSupport.raw(60397, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 60397, v105);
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
                v315 = Wh.b(&0x38481FF893525);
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
                            if (Wh.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Wh.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Wh.b(v315);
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
                        if (Wh.b == 0) {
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
                        if (Wh.b == 0) {
                            // goto LABEL_289;
                        }
                        Wh.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(60398, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 60398, v172);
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
                        if (((int)(NativeSupport.raw(60399, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 60399, v197);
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
                        if (Wh.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Wh.b[0].getName();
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
                        if (Wh.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Wh.b[0].getName();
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
                                if (((int)(NativeSupport.raw(60400, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 60400, v223);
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
                        if (Wh.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Wh.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Wh.b(&0x38481FF893525);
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
            if (Wh.class == 0) {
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

    // native EA: 0x46ef420fa2b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 205) {
            if ((((int)v138) != 68) && (((int)v138) != 99)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 235) || (((int)v138) == 206)) {
            // label LABEL_11:
            if (Wh.class == 0) {
                // goto LABEL_22;
            }
            if (Wh.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (Wh.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, Wh.class, Wh.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (Wh.b == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, Wh.class, Wh.b);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (Wh.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, Wh.class, Wh.a, arg4);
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
                        case 68:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 206:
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
        if (Wh.class == 0) {
            // goto LABEL_22;
        }
        if (Wh.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, Wh.class, Wh.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (Wh.b == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, Wh.class, Wh.b);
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
        if (Wh.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, Wh.class, Wh.a, arg4);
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
                                if (v138 == 69) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 164) {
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
        if (((int)(NativeSupport.raw(60406, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 60406, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(60407, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 60407, v110);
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
        if (((int)(NativeSupport.raw(60408, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 60408, v113);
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

    // native EA: 0x46ef420fc100  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Wh.a(arg0);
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

    // native EA: 0x46ef420fc7b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Wh.class == 0) {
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
        if (Wh.class == 0) {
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
        if (((int)(NativeSupport.raw(60401, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 60401, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(60402, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 60402, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(60403, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 60403, v79);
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
            super.<init>(v86, Wh.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef420fd960  (()V)
    // lift confidence: medium
    private static void _8eaf9e99a526c9d2951ccfcb70acb1a5() {
            long v13;
            long v23;
            long v28;
            long v29;
            long v33;
            long v35;
            long v40;
            long v41;
            long v47;
            long v49;
            long v56;
            long v61;
            long v69;
            long v71;
            long v77;
            long v79;
            long v81;
            long v88;
            long v96;
            long v105;
            long v107;
            long v113;
            long v118;
            long v119;
            long v122;

        v119 = Object.lookup();
        if (v119 != 0) {
            v119 = v119.lookupClass();
            v119 = odd.Oh(v119);
            Wh.a = v119;
            v13 = Wh.a ^ 0x6FFF97A86BFE;
            v119 = (int)(((Wh.a ^ 0x6FFF97A86BFE) >> 32) >>> 32);
            v119 = 36;
            v119 = new Object[(int)v119];
            if (v119 != 0) {
                Wh.b = v119;
                v119 = 36;
                v119 = new String[(int)v119];
                if (v119 != 0) {
                    Wh.d = v119;
                    Wh.a();
                    if (((int)(NativeSupport.raw(60404, v118))) == 0) {
                        v47 = Object.lookup();
                        return;
                        v49 = new Class[3];
                        v49[0] = MethodHandles.Lookup.class;
                        v49[1] = String.class;
                        v49[2] = MethodType.class;
                        v56 = MethodType.methodType();
                        v122 = v47.findStatic();
                        return;
                        v61 = new Class[2];
                        v61[0] = Long.TYPE;
                        v61[1] = Long.TYPE;
                        v69 = MethodType.methodType();
                        v71 = new Object[3];
                        v71[0] = v47;
                        v71[1] = "E";
                        v71[2] = v69;
                        v118 = InternalUtil.invokeMethodHandle();
                        v118 = InternalUtil.spreadOf();
                        v77 = NewGlobalRef(v118);
                        v118 = sub_46EF4360ED20(env, 60404, v77);
                    }
                    v23 = new Object[2];
                    v28 = Long.valueOf();
                    v23[0] = v28;
                    v29 = Long.valueOf();
                    v23[1] = v29;
                    v33 = InternalUtil.invokeSpread();
                    v119 = 3;
                    v119 = new int[3];
                    if (v119 != 0) {
                        if (((int)(NativeSupport.raw(60405, v118))) == 0) {
                            v79 = Object.lookup();
                            return;
                            v81 = new Class[3];
                            v81[0] = MethodHandles.Lookup.class;
                            v81[1] = String.class;
                            v81[2] = MethodType.class;
                            v88 = MethodType.methodType();
                            return;
                            v79.findStatic();
                            v96 = new Class[3];
                            v96[0] = Object.class;
                            v96[1] = Long.TYPE;
                            v96[2] = Long.TYPE;
                            v105 = MethodType.methodType();
                            v107 = new Object[3];
                            v107[0] = v79;
                            v107[1] = "E";
                            v107[2] = v105;
                            v118 = InternalUtil.invokeMethodHandle();
                            v118 = InternalUtil.spreadOf();
                            v113 = NewGlobalRef(v118);
                            v118 = sub_46EF4360ED20(env, 60405, v113);
                        }
                        v35 = new Object[3];
                        v35[0] = v119;
                        v40 = Long.valueOf();
                        v35[1] = v40;
                        v41 = Long.valueOf();
                        v35[2] = v41;
                        InternalUtil.invokeSpread();
                    }
                }
            }
        }
    }

}
