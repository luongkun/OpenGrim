package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/r
public class r {

    private static AY[] k; // [La/AY;
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] e; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static Object[] h; // [Ljava/lang/Object;
    private static String[] i; // [Ljava/lang/String;

    public r() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3fa381b0  ((La/Pg;)Ljava/util/List;)
    // lift confidence: low
    public static List F(Pg arg0) {
            long v9;
            long v14;
            long v15;
            long v19;
            long v21;
            long v27;
            long v28;
            long v33;
            long v35;
            long v42;
            long v47;
            long v53;
            long v56;
            long v58;
            long v64;
            long v66;
            long v67;
            long v73;
            long v74;
            long v78;
            long v80;
            long v81;
            long v83;
            long v85;
            long v92;
            long v97;
            long v100;
            long v108;
            long v110;
            long v116;
            long v118;
            long v121;
            long v124;
            long v125;
            long v131;
            long v132;
            long v136;
            long v138;
            long v140;
            long v142;
            long v143;
            byte v146;
            long v148;
            long v149;
            long v156;
            long v158;
            long v162;
            long v166;
            long v169;
            long v172;
            long v174;
            long v180;
            long v182;
            long v189;
            long v191;
            long v196;
            long v197;
            long v202;
            long v204;
            long v208;
            long v209;
            long v212;
            long v218;
            long v219;
            long v223;
            byte v225;
            long v227;
            long v229;
            long v235;
            long v243;
            long v251;
            long v254;
            long v256;
            long v262;
            long v264;
            long v265;
            long v267;
            long v273;
            long v276;
            long v282;
            long v283;
            long v289;
            long v291;
            long v298;
            long v303;
            long v309;
            long v313;
            long v315;
            long v321;
            long v323;
            long v325;
            long v331;
            long v332;
            long v336;
            long v340;
            long v342;
            long v349;
            long v354;
            long v357;
            long v365;
            long v367;
            long v373;
            long v380;
            long v381;
            long v384;
            long v390;
            long v391;
            long v392;

        if (((int)(NativeSupport.raw(21558, v390))) == 0) {
            v33 = Object.lookup();
            return null;
            v35 = new Class[3];
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = MethodType.class;
            v42 = MethodType.methodType();
            v391 = v33.findStatic();
            return null;
            v47 = new Class[2];
            v53 = GetStaticObjectField(Long.class);
            v47[0] = v53;
            v47[1] = Long.TYPE;
            v56 = MethodType.methodType();
            v58 = new Object[3];
            v58[0] = v33;
            v58[1] = "l";
            v58[2] = v56;
            v390 = InternalUtil.invokeMethodHandle();
            v390 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v390);
            v390 = sub_46EF4360ED20(a1, 21558, v64);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (v19 != 0) {
            // goto LABEL_16;
        }
        if (((int)(NativeSupport.raw(21559, v390))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_95;
            }
            if (lookup == 0) {
                // goto LABEL_95;
            }
            v118 = Object.lookup();
            // goto LABEL_95;
            v148 = env;
            if (Class.class == 0) {
                // goto LABEL_212;
            }
            v149 = NativeSupport.raw(a1, 3, Class.class, 0);
            v148 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_212;
            }
            NativeSupport.raw(a1, v149, 0, MethodHandles.Lookup.class);
            v148 = env;
            if (String.class == 0) {
                // goto LABEL_212;
            }
            NativeSupport.raw(a1, v149, 1, String.class);
            v148 = env;
            if (MethodType.class == 0) {
                // goto LABEL_212;
            }
            NativeSupport.raw(a1, v149, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_95;
            }
            v156 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_95;
            }
            // goto LABEL_95;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_95;
            }
            v158 = env;
            if (self.findStatic == 0) {
                // label LABEL_213:
                v81 = NativeSupport.raw(a1);
                // goto LABEL_96;
            }
            v380 = NativeSupport.raw(a1, "c");
            v391 = v118.findStatic();
            // goto LABEL_95;
            v148 = env;
            if (Class.class == 0) {
                // goto LABEL_212;
            }
            v162 = NativeSupport.raw(a1, 2, Class.class, 0, v380, v156);
            if (Long.class == 0) {
                // goto LABEL_95;
            }
            v166 = env;
            if (Long.TYPE == 0) {
                // label LABEL_217:
                v81 = NativeSupport.raw(a1);
                // label LABEL_96:
                v121 = env;
                if ((NativeSupport.raw(a1, v81, Pl.class)) == 0) {
                    if ((v81 instanceof Pl) != 0) {
                        // goto LABEL_274;
                    }
                    // goto LABEL_315;
                }
                // goto LABEL_98;
                // goto LABEL_120;
            }
            v169 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v162[0] = v169;
            v162[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_95;
            }
            v172 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_95;
            }
            v148 = env;
            if (Object.class == 0) {
                // goto LABEL_212;
            }
            v174 = NativeSupport.raw(a1, 3, Object.class, 0, v162);
            v174[0] = v118;
            v174[1] = "t";
            v174[2] = v172;
            if (InternalUtil.class == 0) {
                // goto LABEL_95;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_95;
            }
            v390 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_95;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_95;
            }
            v390 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_95;
            }
            v180 = NewGlobalRef(v390);
            v390 = sub_46EF4360ED20(a1, 21559, v180);
        }
        v66 = env;
        if (Object.class == 0) {
            v143 = NativeSupport.raw(a1);
            // goto LABEL_117;
        }
        v67 = NativeSupport.raw(a1, 2, Object.class, 0, v9);
        if (Long.class == 0) {
            // goto LABEL_95;
        }
        if (Long.class == 0) {
            // goto LABEL_95;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_95;
        }
        v73 = Long.valueOf();
        v67[0] = v73;
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        v74 = Long.valueOf();
        v67[1] = v74;
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_95;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_95;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_95;
        }
        v78 = InternalUtil.invokeSpread();
        v80 = env;
        if (NativeSupport.hasException()) {
            v81 = NativeSupport.raw(a1);
            // goto LABEL_96;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_95;
        }
        if (((int)(NativeSupport.raw(21560, v390))) != 0) {
            // goto LABEL_166;
        }
        if (Object.class == 0) {
            // goto LABEL_95;
        }
        if (lookup == 0) {
            // goto LABEL_95;
        }
        v227 = Object.lookup();
        // goto LABEL_95;
        v148 = env;
        if (Class.class == 0) {
            // goto LABEL_212;
        }
        v229 = NativeSupport.raw(a1, 3, Class.class, 0);
        v148 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_212;
        }
        NativeSupport.raw(a1, v229, 0, MethodHandles.Lookup.class);
        v148 = env;
        if (String.class == 0) {
            // goto LABEL_212;
        }
        NativeSupport.raw(a1, v229, 1, String.class);
        v148 = env;
        if (MethodType.class == 0) {
            // goto LABEL_212;
        }
        NativeSupport.raw(a1, v229, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_95;
        }
        v235 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        // goto LABEL_95;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_95;
        }
        v158 = env;
        if (self.findStatic == 0) {
            // goto LABEL_213;
        }
        NativeSupport.raw(a1, "c");
        v227.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        if (Boolean.class == 0) {
            // goto LABEL_95;
        }
        v166 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_217;
        }
        v392 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v148 = env;
        if (Class.class == 0) {
            // goto LABEL_212;
        }
        v243 = NativeSupport.raw(a1, 4, Class.class, 0);
        v148 = env;
        if (Object.class == 0) {
            // goto LABEL_212;
        }
        NativeSupport.raw(a1, v243, 0, Object.class);
        v243[1] = Object.class;
        if (Long.class == 0) {
            // label LABEL_95:
            v81 = NativeSupport.exceptionOccurred();
            // goto LABEL_96;
        }
        v166 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_217;
        }
        v251 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v243[2] = v251;
        v243[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_95;
        }
        v254 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        v148 = env;
        if (Object.class == 0) {
            // goto LABEL_212;
        }
        v256 = NativeSupport.raw(a1, 3, Object.class, 0, v243, v235);
        v256[0] = v227;
        v256[1] = "V";
        v256[2] = v254;
        if (InternalUtil.class == 0) {
            // goto LABEL_95;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_95;
        }
        v390 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_95;
        }
        v390 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        v262 = NewGlobalRef(v390);
        v390 = sub_46EF4360ED20(a1, 21560, v262);
        // label LABEL_166:
        v148 = env;
        if (Object.class == 0) {
            // label LABEL_212:
            v81 = NativeSupport.raw(a1);
            // goto LABEL_96;
        }
        v212 = NativeSupport.raw(a1, 4, Object.class, 0, v67);
        v212[0] = arg0;
        v212[1] = v78;
        if (Long.class == 0) {
            // goto LABEL_95;
        }
        if (Long.class == 0) {
            // goto LABEL_95;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_95;
        }
        v218 = Long.valueOf();
        v212[2] = v218;
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        v219 = Long.valueOf();
        v212[3] = v219;
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_95;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_95;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_95;
        }
        v223 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        if (Boolean.class == 0) {
            // goto LABEL_95;
        }
        v143 = NativeSupport.exceptionOccurred();
        // label LABEL_117:
        v121 = env;
        if ((NativeSupport.raw(a1, v143, Pl.class)) == 0) {
            v146 = v143 instanceof Pl;
            // goto LABEL_273;
        }
        // label LABEL_98:
        if (((int)(NativeSupport.raw(21561, v390))) != 0) {
            // goto LABEL_99;
        }
        if (Object.class == 0) {
            // goto LABEL_113;
        }
        if (lookup == 0) {
            // goto LABEL_113;
        }
        v142 = Object.lookup();
        // goto LABEL_113;
        v124 = env;
        if (Class.class == 0) {
            // goto LABEL_270;
        }
        v182 = NativeSupport.raw(a1, 3, Class.class, 0);
        v124 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_270;
        }
        NativeSupport.raw(a1, v182, 0, MethodHandles.Lookup.class);
        v124 = env;
        if (String.class == 0) {
            // goto LABEL_270;
        }
        NativeSupport.raw(a1, v182, 1, String.class);
        v124 = env;
        if (MethodType.class == 0) {
            // goto LABEL_270;
        }
        NativeSupport.raw(a1, v182, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_113;
        }
        v189 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_113;
        }
        // goto LABEL_113;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_113;
        }
        v191 = env;
        v381 = NativeSupport.raw(a1, "c");
        v142.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_113;
        }
        if (Pl.class == 0) {
            v265 = NativeSupport.exceptionOccurred();
            // label LABEL_285:
            v336 = env;
            // label LABEL_316:
            NativeSupport.raw(a1, v265);
            return null;
        }
        v196 = env;
        v197 = NativeSupport.raw(a1, 3, Class.class, 0, v381, v189);
        v196 = env;
        NativeSupport.raw(a1, v197, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_163;
        }
        v202 = env;
        if (Long.TYPE == 0) {
            v209 = NativeSupport.raw(a1);
            // goto LABEL_227;
        }
        v204 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v197[1] = v204;
        v197[2] = Long.TYPE;
        // label LABEL_163:
        // label LABEL_227:
        v146 = v209 instanceof Pl;
        // label LABEL_273:
        if (v146 != 0) {
            // label LABEL_274:
            if (((int)(NativeSupport.raw(21564, v390))) == 0) {
                v340 = Object.lookup();
                return null;
                v342 = new Class[3];
                v342[0] = MethodHandles.Lookup.class;
                v342[1] = String.class;
                v342[2] = MethodType.class;
                v349 = MethodType.methodType();
                return null;
                v340.findStatic();
                return null;
                v354 = new Class[3];
                v357 = env;
                NativeSupport.raw(a1, v354, 0, Object.class);
                v354[1] = Long.TYPE;
                v354[2] = Long.TYPE;
                v365 = MethodType.methodType();
                v367 = new Object[3];
                v367[0] = v340;
                v367[1] = "l";
                v367[2] = v365;
                v390 = InternalUtil.invokeMethodHandle();
                v390 = InternalUtil.spreadOf();
                v373 = NewGlobalRef(v390);
                v390 = sub_46EF4360ED20(a1, 21564, v373);
            }
            v325 = new Object[3];
            v325[0] = v209;
            v331 = Long.valueOf();
            v325[1] = v331;
            v332 = Long.valueOf();
            v325[2] = v332;
            v265 = InternalUtil.invokeSpread();
            if (v265 == 0) {
                return null;
            }
            // goto LABEL_285;
        }
        // label LABEL_315:
        v336 = env;
        // goto LABEL_316;
        v196 = env;
        v267 = NativeSupport.raw(a1, 3, Object.class, 0, v197);
        v267[0] = v142;
        v267[1] = "l";
        v267[2] = v208;
        v390 = InternalUtil.invokeMethodHandle();
        v390 = InternalUtil.spreadOf();
        v273 = NewGlobalRef(v390);
        v390 = sub_46EF4360ED20(a1, 21561, v273);
        // label LABEL_99:
        v124 = env;
        v125 = NativeSupport.raw(a1, 3, Object.class, 0);
        v125[0] = v209;
        v131 = Long.valueOf();
        v125[1] = v131;
        v132 = Long.valueOf();
        v125[2] = v132;
        v136 = InternalUtil.invokeSpread();
        v138 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_109:
            v140 = NativeSupport.raw(a1);
            // label LABEL_271:
            v323 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_315;
            }
            v146 = NativeSupport.raw(a1, v140, Pl.class);
            // goto LABEL_273;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v136 != 0) {
                Throw(v136);
                // goto LABEL_113;
            }
            v264 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_113;
            // label LABEL_320:
            v140 = NativeSupport.raw(a1);
            // goto LABEL_271;
        }
        // label LABEL_113:
        v140 = NativeSupport.exceptionOccurred();
        // goto LABEL_271;
        // goto LABEL_270;
        // goto LABEL_163;
        v209 = NativeSupport.raw(a1);
        // goto LABEL_227;
        // label LABEL_319:
        v140 = NativeSupport.raw(a1);
        // goto LABEL_271;
        // label LABEL_120:
        NativeSupport.raw(a1);
        // goto LABEL_315;
        if (v225 != 0) {
            if (((int)(NativeSupport.raw(21562, v390))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_113;
                }
                if (lookup == 0) {
                    // goto LABEL_113;
                }
                v289 = Object.lookup();
                // goto LABEL_113;
                v124 = env;
                if (Class.class == 0) {
                    // goto LABEL_270;
                }
                v291 = NativeSupport.raw(a1, 3, Class.class, 0);
                v124 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_270;
                }
                NativeSupport.raw(a1, v291, 0, MethodHandles.Lookup.class);
                v124 = env;
                if (String.class == 0) {
                    // goto LABEL_270;
                }
                NativeSupport.raw(a1, v291, 1, String.class);
                v124 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_270;
                }
                NativeSupport.raw(a1, v291, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_113;
                }
                v298 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_113;
                }
                // goto LABEL_113;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_113;
                }
                v191 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_319;
                }
                v384 = NativeSupport.raw(a1, "c");
                v391 = v289.findStatic();
                // goto LABEL_113;
                v124 = env;
                if (Class.class == 0) {
                    // goto LABEL_270;
                }
                v303 = NativeSupport.raw(a1, 3, Class.class, 0, v384, v298);
                v124 = env;
                if (Object.class == 0) {
                    // goto LABEL_270;
                }
                NativeSupport.raw(a1, v303, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_113;
                }
                v264 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_320;
                }
                v309 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v303[1] = v309;
                v303[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_113;
                }
                v313 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_113;
                }
                v124 = env;
                if (Object.class == 0) {
                    // goto LABEL_270;
                }
                v315 = NativeSupport.raw(a1, 3, Object.class, 0, v303);
                v315[0] = v289;
                v315[1] = "V";
                v315[2] = v313;
                if (InternalUtil.class == 0) {
                    // goto LABEL_113;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_113;
                }
                v390 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_113;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_113;
                }
                v390 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_113;
                }
                v321 = NewGlobalRef(v390);
                v390 = sub_46EF4360ED20(a1, 21562, v321);
            }
            v124 = env;
            v276 = NativeSupport.raw(a1, 3, Object.class, 0);
            v276[0] = arg0;
            v282 = Long.valueOf();
            v276[1] = v282;
            v283 = Long.valueOf();
            v276[2] = v283;
            InternalUtil.invokeSpread();
            v138 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                return null;
            }
            // goto LABEL_113;
            // label LABEL_270:
            v140 = NativeSupport.raw(a1);
            // goto LABEL_271;
        }
        // label LABEL_16:
        if (((int)(NativeSupport.raw(21566, v390))) == 0) {
            v83 = Object.lookup();
            return null;
            v85 = new Class[3];
            v85[0] = MethodHandles.Lookup.class;
            v85[1] = String.class;
            v85[2] = MethodType.class;
            v92 = MethodType.methodType();
            return null;
            v83.findStatic();
            return null;
            v97 = new Class[3];
            v100 = env;
            NativeSupport.raw(a1, v97, 0, Object.class);
            v97[1] = Long.TYPE;
            v97[2] = Long.TYPE;
            v108 = MethodType.methodType();
            v110 = new Object[3];
            v110[0] = v83;
            v110[1] = "V";
            v110[2] = v108;
            v390 = InternalUtil.invokeMethodHandle();
            v390 = InternalUtil.spreadOf();
            v116 = NewGlobalRef(v390);
            v390 = sub_46EF4360ED20(a1, 21566, v116);
        }
        v21 = new Object[3];
        v21[0] = arg0;
        v27 = Long.valueOf();
        v21[1] = v27;
        v28 = Long.valueOf();
        v21[2] = v28;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3fa3c250  (()Ljava/util/List;)
    // lift confidence: medium
    public static List s() {
            long v6;
            long v8;
            long v13;
            long v14;
            long v18;
            long v20;
            long v25;
            long v26;
            long v30;
            long v32;
            long v37;
            long v38;
            long v42;
            long v45;
            long v49;
            long v51;
            long v53;
            long v60;
            long v65;
            long v71;
            long v74;
            long v76;
            long v82;
            long v84;
            long v86;
            long v92;
            long v97;
            long v100;
            long v108;
            long v110;
            long v114;
            long v116;
            long v118;
            long v125;
            long v130;
            long v133;
            long v141;
            long v143;
            long v147;
            long v150;
            long v154;
            long v159;
            long v170;
            long v171;
            long v174;
            long v177;
            long v180;
            long v188;
            long v193;
            long v196;
            long v201;
            long v205;
            long v209;
            long v215;
            long v225;
            long v238;
            long v240;
            long v242;
            long v245;
            long v253;
            long v258;
            long v263;
            long v267;
            long v275;
            long v278;
            long v280;
            long v285;
            long v286;
            long v287;
            long v288;
            long v289;
            long v290;
            long v291;
            long v293;
            long v294;

        v6 = r.a ^ 0x431226B73217;
        if (((int)(NativeSupport.raw(21563, v285))) == 0) {
            v51 = Object.lookup();
            return null;
            v53 = new Class[3];
            v53[0] = MethodHandles.Lookup.class;
            v53[1] = String.class;
            v53[2] = MethodType.class;
            v60 = MethodType.methodType();
            v287 = v51.findStatic();
            return null;
            v65 = new Class[2];
            v71 = GetStaticObjectField(Long.class);
            v65[0] = v71;
            v65[1] = Long.TYPE;
            v74 = MethodType.methodType();
            v76 = new Object[3];
            v76[0] = v51;
            v76[1] = "l";
            v76[2] = v74;
            v285 = InternalUtil.invokeMethodHandle();
            v285 = InternalUtil.spreadOf();
            v82 = NewGlobalRef(v285);
            v285 = sub_46EF4360ED20(a1, 21563, v82);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(21565, v285))) == 0) {
            v84 = Object.lookup();
            return null;
            v86 = new Class[3];
            v86[0] = MethodHandles.Lookup.class;
            v86[1] = String.class;
            v86[2] = MethodType.class;
            v92 = MethodType.methodType();
            return null;
            v84.findStatic();
            return null;
            v97 = new Class[3];
            v100 = env;
            NativeSupport.raw(a1, v97, 0, Object.class);
            v97[1] = Long.TYPE;
            v97[2] = Long.TYPE;
            v108 = MethodType.methodType();
            v110 = new Object[3];
            v110[0] = v84;
            v110[1] = "V";
            v110[2] = v108;
            v285 = InternalUtil.invokeMethodHandle();
            v285 = InternalUtil.spreadOf();
            v114 = NewGlobalRef(v285);
            v285 = sub_46EF4360ED20(a1, 21565, v114);
        }
        v20 = new Object[3];
        v20[0] = v18;
        v25 = Long.valueOf();
        v20[1] = v25;
        v26 = Long.valueOf();
        v20[2] = v26;
        v30 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(21567, v285))) == 0) {
            v116 = Object.lookup();
            return null;
            v118 = new Class[3];
            v118[0] = MethodHandles.Lookup.class;
            v118[1] = String.class;
            v118[2] = MethodType.class;
            v125 = MethodType.methodType();
            return null;
            v116.findStatic();
            return null;
            v130 = new Class[3];
            v133 = env;
            NativeSupport.raw(a1, v130, 0, Object.class);
            v130[1] = Long.TYPE;
            v130[2] = Long.TYPE;
            v141 = MethodType.methodType();
            v143 = new Object[3];
            v143[0] = v116;
            v143[1] = "V";
            v143[2] = v141;
            v285 = InternalUtil.invokeMethodHandle();
            v285 = InternalUtil.spreadOf();
            v147 = NewGlobalRef(v285);
            v285 = sub_46EF4360ED20(a1, 21567, v147);
        }
        v32 = new Object[3];
        v32[0] = v30;
        v37 = Long.valueOf();
        v32[1] = v37;
        v38 = Long.valueOf();
        v32[2] = v38;
        v42 = InternalUtil.invokeSpread();
        if (v42 != 0) {
            v290 = v42.stream();
            v291 = r.a ^ 0x2AE9C6A1892D;
            if (((int)(NativeSupport.raw(21568, v285))) == 0) {
                v150 = Object.lookup();
                v154 = new Class[1];
                v154[0] = Object.class;
                v159 = MethodType.methodType();
                v286 = new Class[2];
                v170 = env;
                v171 = NativeSupport.raw(a1, Long.class);
                v286[0] = v171;
                v174 = env;
                NativeSupport.raw(a1, v286, 1);
                v275 = (int)(((int)(v286 >>> 32)) >>> 32);
                v287 = MethodType.methodType();
                v275 = 6;
                v287 = MethodHandleNatives.linkMethodHandleConstant();
                v177 = new Class[1];
                v177[0] = CNg.class;
                v286 = MethodType.methodType();
                return null;
                v180 = new Class[6];
                v180[0] = MethodHandles.Lookup.class;
                v180[1] = String.class;
                v180[2] = MethodType.class;
                v180[3] = MethodType.class;
                v180[4] = MethodHandle.class;
                v180[5] = MethodType.class;
                v188 = MethodType.methodType();
                return null;
                v289 = v150.findStatic();
                return null;
                v193 = new Class[1];
                v193[0] = Long.TYPE;
                v196 = MethodType.methodType();
                v201 = new Object[6];
                v201[0] = v150;
                v201[1] = "apply";
                v201[2] = v196;
                v201[3] = v159;
                v201[4] = v287;
                v201[5] = v286;
                v285 = InternalUtil.invokeMethodHandle();
                v285 = InternalUtil.spreadOf();
                v205 = NewGlobalRef(v285);
                v285 = sub_46EF4360ED20(a1, 21568, v205);
            }
            v45 = new Object[1];
            v49 = Long.valueOf();
            v45[0] = v49;
            v209 = InternalUtil.invokeSpread();
            if (v290 != 0) {
                v290 = v290.map(v209);
                if (((int)(NativeSupport.raw(21570, v285))) == 0) {
                    v287 = Object.lookup();
                    v225 = new Class[1];
                    v225[0] = Object.class;
                    v288 = MethodType.methodType();
                    v238 = new Class[1];
                    v238[0] = String.class;
                    v278 = (int)(((int)(v238 >>> 32)) >>> 32);
                    v240 = MethodType.methodType();
                    v278 = 6;
                    v294 = MethodHandleNatives.linkMethodHandleConstant();
                    v242 = new Class[1];
                    v242[0] = String.class;
                    v293 = MethodType.methodType();
                    return null;
                    v245 = new Class[6];
                    v245[0] = MethodHandles.Lookup.class;
                    v245[1] = String.class;
                    v245[2] = MethodType.class;
                    v245[3] = MethodType.class;
                    v245[4] = MethodHandle.class;
                    v245[5] = MethodType.class;
                    v253 = MethodType.methodType();
                    return null;
                    v287 = v287.findStatic();
                    return null;
                    v280 = new Class[0];
                    v258 = MethodType.methodType();
                    v263 = new Object[6];
                    v263[0] = v287;
                    v263[1] = "apply";
                    v263[2] = v258;
                    v263[3] = v288;
                    v263[4] = v294;
                    v263[5] = v293;
                    v285 = InternalUtil.invokeMethodHandle();
                    v285 = InternalUtil.spreadOf();
                    v267 = NewGlobalRef(v285);
                    v285 = sub_46EF4360ED20(a1, 21570, v267);
                }
                new Object[0];
                v215 = InternalUtil.invokeSpread();
                v291 = Comparator.comparing(v215);
                if (v290 != 0) {
                    v290 = v290.sorted(v291);
                    if (v290 != 0) {
                        v290 = v290.toList();
                        return null;
                    }
                }
            }
        }
    }

    // native EA: 0x46ef3fa3f5e0  ((Ljava/lang/String;)La/CNg;)
    // lift confidence: low
    public static CNg u(String arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v26;
            boolean v32;
            long v34;
            long v39;
            long v40;
            long v44;
            long v47;
            long v48;
            long v54;
            long v55;
            long v59;
            long v61;
            long v67;
            long v68;
            long v72;
            long v74;
            long v76;
            long v79;
            long v82;
            long v84;
            long v88;
            long v94;
            long v96;
            long v99;
            long v101;
            long v107;
            long v109;
            long v115;
            long v116;
            long v120;
            long v122;
            long v124;
            long v131;
            long v136;
            long v142;
            long v145;
            long v147;
            long v153;
            long v155;
            long v157;
            long v164;
            long v169;
            long v172;
            long v181;
            long v183;
            long v189;
            long v191;
            long v192;
            long v194;
            long v201;
            long v206;
            long v212;
            long v215;
            long v217;
            long v223;
            long v225;
            long v227;
            long v233;
            long v238;
            long v244;
            long v247;
            long v249;
            long v255;
            long v258;
            long v260;
            long v265;
            long v266;
            long v270;
            long v271;
            long v275;
            long v277;
            long v284;
            long v289;
            long v298;
            long v300;
            long v306;
            long v311;
            long v315;
            long v316;
            long v319;
            long v321;
            long v322;

        v9 = r.a ^ 0x7BE3B5DDD891;
        if (((int)(NativeSupport.raw(21569, v319))) == 0) {
            v122 = Object.lookup();
            return null;
            v124 = new Class[3];
            v124[0] = MethodHandles.Lookup.class;
            v124[1] = String.class;
            v124[2] = MethodType.class;
            v131 = MethodType.methodType();
            v322 = v122.findStatic();
            return null;
            v136 = new Class[2];
            v142 = GetStaticObjectField(Long.class);
            v136[0] = v142;
            v136[1] = Long.TYPE;
            v145 = MethodType.methodType();
            v147 = new Object[3];
            v147[0] = v122;
            v147[1] = "l";
            v147[2] = v145;
            v319 = InternalUtil.invokeMethodHandle();
            v319 = InternalUtil.spreadOf();
            v153 = NewGlobalRef(v319);
            v319 = sub_46EF4360ED20(a1, 21569, v153);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        return null;
        v26 = Long.valueOf(r.a ^ 0x54DDDE296F68);
        // [invalid target] r.a ^ 0x54DDDE296F68[0] = /*value unresolved*/ null;
        if (arg0 == 0) {
            // goto LABEL_227;
        }
        arg0[0] = /*value unresolved*/ null;
        v32 = v21 == 0;
        if (v32) {
            return null;
        }
        if (((int)(NativeSupport.raw(21575, v319))) == 0) {
            v155 = Object.lookup();
            return null;
            v157 = new Class[3];
            v157[0] = MethodHandles.Lookup.class;
            v157[1] = String.class;
            v157[2] = MethodType.class;
            v164 = MethodType.methodType();
            return null;
            v155.findStatic();
            return null;
            v169 = new Class[3];
            v172 = env;
            NativeSupport.raw(a1, v169, 0, Object.class);
            v169[1] = Long.TYPE;
            v169[2] = Long.TYPE;
            v181 = MethodType.methodType();
            v183 = new Object[3];
            v183[0] = v155;
            v183[1] = "l";
            v183[2] = v181;
            v319 = InternalUtil.invokeMethodHandle();
            v319 = InternalUtil.spreadOf();
            v189 = NewGlobalRef(v319);
            v319 = sub_46EF4360ED20(a1, 21575, v189);
        }
        v34 = new Object[3];
        v34[0] = r.a(arg0);
        v39 = Long.valueOf();
        v34[1] = v39;
        v40 = Long.valueOf();
        v34[2] = v40;
        v44 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(21577, v319))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_159;
            }
            if (lookup == 0) {
                // goto LABEL_159;
            }
            v191 = Object.lookup();
            // goto LABEL_159;
            v47 = env;
            if (Class.class == 0) {
                // goto LABEL_212;
            }
            v194 = NativeSupport.raw(a1, 3, Class.class, 0);
            v47 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_212;
            }
            NativeSupport.raw(a1, v194, 0, MethodHandles.Lookup.class);
            v47 = env;
            if (String.class == 0) {
                // goto LABEL_212;
            }
            NativeSupport.raw(a1, v194, 1, String.class);
            v47 = env;
            if (MethodType.class == 0) {
                // goto LABEL_212;
            }
            NativeSupport.raw(a1, v194, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_159;
            }
            v201 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_159;
            }
            // goto LABEL_159;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_159;
            }
            v84 = env;
            if (self.findStatic == 0) {
                // goto LABEL_260;
            }
            v315 = NativeSupport.raw(a1, "c");
            v321 = v191.findStatic();
            // goto LABEL_159;
            v47 = env;
            if (Class.class == 0) {
                // goto LABEL_212;
            }
            v206 = NativeSupport.raw(a1, 2, Class.class, 0, v315, v201, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_159;
            }
            v94 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_261;
            }
            v212 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v206[0] = v212;
            v206[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_159;
            }
            v215 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_159;
            }
            v47 = env;
            if (Object.class == 0) {
                // goto LABEL_212;
            }
            v217 = NativeSupport.raw(a1, 3, Object.class, 0, v206);
            v217[0] = v191;
            v217[1] = "l";
            v217[2] = v215;
            if (InternalUtil.class == 0) {
                // goto LABEL_159;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_159;
            }
            v319 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_159;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_159;
            }
            v319 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_159;
            }
            v223 = NewGlobalRef(v319);
            v319 = sub_46EF4360ED20(a1, 21577, v223);
        }
        v47 = env;
        if (Object.class == 0) {
            // goto LABEL_212;
        }
        v48 = NativeSupport.raw(a1, 2, Object.class, 0, v34);
        if (Long.class == 0) {
            // goto LABEL_159;
        }
        if (Long.class == 0) {
            // goto LABEL_159;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_159;
        }
        v54 = Long.valueOf();
        v48[0] = v54;
        if (NativeSupport.hasException()) {
            // goto LABEL_159;
        }
        v55 = Long.valueOf();
        v48[1] = v55;
        if (NativeSupport.hasException()) {
            // goto LABEL_159;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_159;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_159;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_159;
        }
        v59 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_159;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_159;
        }
        if (((int)(NativeSupport.raw(21580, v319))) != 0) {
            // goto LABEL_50;
        }
        if (Object.class == 0) {
            // goto LABEL_159;
        }
        if (lookup == 0) {
            // goto LABEL_159;
        }
        v225 = Object.lookup();
        // goto LABEL_159;
        v47 = env;
        if (Class.class == 0) {
            // goto LABEL_212;
        }
        v227 = NativeSupport.raw(a1, 3, Class.class, 0);
        v47 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_212;
        }
        NativeSupport.raw(a1, v227, 0, MethodHandles.Lookup.class);
        v47 = env;
        if (String.class == 0) {
            // goto LABEL_212;
        }
        NativeSupport.raw(a1, v227, 1, String.class);
        v47 = env;
        if (MethodType.class == 0) {
            // goto LABEL_212;
        }
        NativeSupport.raw(a1, v227, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_159;
        }
        v233 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_159;
        }
        // goto LABEL_159;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_159;
        }
        v84 = env;
        if (self.findStatic == 0) {
            // goto LABEL_260;
        }
        v316 = NativeSupport.raw(a1, "c");
        v321 = v225.findStatic();
        // goto LABEL_159;
        v47 = env;
        if (Class.class == 0) {
            // goto LABEL_212;
        }
        v238 = NativeSupport.raw(a1, 3, Class.class, 0, v316, v233, MethodHandles.Lookup.class);
        v47 = env;
        if (Object.class == 0) {
            // goto LABEL_212;
        }
        NativeSupport.raw(a1, v238, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_159;
        }
        v94 = env;
        v244 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v238[1] = v244;
        v238[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_159;
        }
        v247 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_159;
        }
        v47 = env;
        if (Object.class == 0) {
            // goto LABEL_212;
        }
        v249 = NativeSupport.raw(a1, 3, Object.class, 0, v238);
        v249[0] = v225;
        v249[1] = "V";
        v249[2] = v247;
        if (InternalUtil.class == 0) {
            // goto LABEL_159;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_159;
        }
        v319 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_159;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_159;
        }
        v319 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_159;
        }
        v255 = NewGlobalRef(v319);
        v319 = sub_46EF4360ED20(a1, 21580, v255);
        // label LABEL_50:
        v47 = env;
        if (Object.class == 0) {
            // goto LABEL_212;
        }
        v61 = NativeSupport.raw(a1, 3, Object.class, 0, v48);
        v61[0] = v59;
        if (Long.class == 0) {
            // goto LABEL_159;
        }
        if (Long.class == 0) {
            // goto LABEL_159;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_159;
        }
        v67 = Long.valueOf();
        v61[1] = v67;
        if (NativeSupport.hasException()) {
            // goto LABEL_159;
        }
        v68 = Long.valueOf();
        v61[2] = v68;
        if (NativeSupport.hasException()) {
            // goto LABEL_159;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_159;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_159;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_159;
        }
        v72 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_159;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_159;
        }
        if (((int)(NativeSupport.raw(21583, v319))) != 0) {
            // goto LABEL_90;
        }
        // label LABEL_159:
        v192 = NativeSupport.exceptionOccurred();
        // goto LABEL_213;
        v47 = env;
        if (Class.class == 0) {
            // goto LABEL_212;
        }
        v76 = NativeSupport.raw(a1, 3, Class.class, 0);
        v47 = env;
        // label LABEL_212:
        v192 = NativeSupport.raw(a1);
        // goto LABEL_213;
        NativeSupport.raw(a1, v76, 2, v79);
        if (methodType == 0) {
            // goto LABEL_159;
        }
        v82 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_159;
        }
        // goto LABEL_159;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_159;
        }
        v84 = env;
        v311 = NativeSupport.raw(a1, "c");
        v321 = v74.findStatic();
        // goto LABEL_159;
        v47 = env;
        if (Class.class == 0) {
            // goto LABEL_212;
        }
        v88 = NativeSupport.raw(a1, 4, Class.class, 0, v311, v82, MethodHandles.Lookup.class);
        v47 = env;
        if (Object.class == 0) {
            // goto LABEL_212;
        }
        NativeSupport.raw(a1, v88, 0, Object.class);
        v88[1] = Object.class;
        if (Long.class == 0) {
            // goto LABEL_159;
        }
        v94 = env;
        v96 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v88[2] = v96;
        v88[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_159;
        }
        v99 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_159;
        }
        v47 = env;
        v101 = NativeSupport.raw(a1, 3, Object.class, 0, v88);
        v101[0] = v74;
        v101[1] = "V";
        v101[2] = v99;
        v319 = InternalUtil.invokeMethodHandle();
        v319 = InternalUtil.spreadOf();
        v107 = NewGlobalRef(v319);
        v319 = sub_46EF4360ED20(a1, 21583, v107);
        // label LABEL_90:
        v47 = env;
        v109 = NativeSupport.raw(a1, 4, Object.class, 0, v61);
        v109[0] = v72;
        v109[1] = v44;
        v115 = Long.valueOf();
        v109[2] = v115;
        v116 = Long.valueOf();
        v109[3] = v116;
        v120 = InternalUtil.invokeSpread();
        // goto LABEL_159;
        // goto LABEL_212;
        // goto LABEL_159;
        // goto LABEL_212;
        // goto LABEL_261;
        // label LABEL_260:
        v192 = NativeSupport.raw(a1);
        // goto LABEL_213;
        // label LABEL_261:
        v192 = NativeSupport.raw(a1);
        // label LABEL_213:
        v258 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v192, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(21584, v319))) == 0) {
                    v275 = Object.lookup();
                    return null;
                    v277 = new Class[3];
                    v277[0] = MethodHandles.Lookup.class;
                    v277[1] = String.class;
                    v277[2] = MethodType.class;
                    v284 = MethodType.methodType();
                    return null;
                    v275.findStatic();
                    return null;
                    v289 = new Class[3];
                    v289[0] = Object.class;
                    v289[1] = Long.TYPE;
                    v289[2] = Long.TYPE;
                    v298 = MethodType.methodType();
                    v300 = new Object[3];
                    v300[0] = v275;
                    v300[1] = "l";
                    v300[2] = v298;
                    v319 = InternalUtil.invokeMethodHandle();
                    v319 = InternalUtil.spreadOf();
                    v306 = NewGlobalRef(v319);
                    v319 = sub_46EF4360ED20(a1, 21584, v306);
                }
                v260 = new Object[3];
                v260[0] = v192;
                v265 = Long.valueOf();
                v260[1] = v265;
                v266 = Long.valueOf();
                v260[2] = v266;
                v270 = InternalUtil.invokeSpread();
                if (v270 != 0) {
                    v271 = env;
                    // label LABEL_231:
                    NativeSupport.raw(a1);
                    return null;
                }
                // label LABEL_227:
                return null;
            }
        } else {
            NativeSupport.raw(a1);
        }
        v271 = env;
        // goto LABEL_231;
    }

    // native EA: 0x46ef3fa42ee0  ((Ljava/lang/String;)Ljava/lang/String;)
    // lift confidence: low
    public static String m(String arg0) {
            long v9;
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v27;
            long v34;
            long v39;
            long v40;
            long v44;
            long v46;
            long v51;
            long v52;
            long v56;
            long v58;
            long v63;
            long v64;
            long v67;
            long v69;
            long v71;
            long v77;
            long v82;
            long v92;
            long v94;
            long v98;
            long v100;
            long v105;
            long v106;
            long v110;
            long v112;
            long v114;
            long v115;
            long v121;
            long v123;
            long v128;
            long v133;
            long v135;
            long v138;
            long v140;
            long v146;
            long v148;
            long v154;
            long v155;
            long v159;
            long v161;
            int v167;
            int v169;
            long v171;
            long v178;
            long v180;
            long v187;
            long v192;
            long v198;
            long v201;
            long v203;
            long v209;
            long v211;
            long v212;
            long v216;
            long v220;
            long v224;
            long v226;
            long v228;
            long v234;
            long v239;
            long v245;
            long v248;
            long v250;
            long v256;
            long v258;
            long v259;
            long v261;
            long v268;
            long v270;
            long v274;
            long v278;
            long v279;
            long v283;
            long v285;
            long v287;
            long v293;
            long v296;
            long v298;
            long v303;
            long v304;
            long v308;
            long v309;
            long v313;
            long v315;
            long v322;
            long v327;
            long v336;
            long v338;
            long v344;
            long v346;
            long v348;
            long v351;
            long v356;
            long v362;
            long v365;
            long v373;
            long v375;
            long v379;
            long v381;
            long v383;
            long v386;
            long v391;
            long v397;
            long v406;
            long v408;
            long v412;
            long v413;
            long v415;
            long v417;
            long v423;
            long v429;
            long v438;
            long v440;
            long v446;
            long v448;
            long v453;
            long v454;
            long v458;
            long v463;
            long v465;
            long v472;
            long v477;
            long v486;
            long v488;
            long v494;
            long v496;
            long v501;
            long v502;
            long v506;
            long v509;
            long v511;
            long v512;
            long v518;
            long v520;
            long v525;
            long v530;
            long v532;
            long v535;
            long v537;
            long v543;
            long v545;
            long v551;
            long v552;
            long v556;
            long v558;
            int v564;
            int v566;
            long v568;
            long v575;
            long v576;
            long v579;
            long v582;
            long v584;
            long v591;
            long v598;
            long v599;
            long v604;
            long v606;
            long v609;
            long v611;
            long v617;
            long v618;
            long v622;
            long v624;
            long v631;
            long v636;
            long v645;
            long v647;
            long v653;
            long v655;
            long v660;
            long v661;
            long v665;
            long v666;
            long v668;
            long v674;
            long v675;
            long v679;
            long v689;
            long v694;
            long v703;
            long v706;
            long v710;
            Object[] v711 = new Object[6];
            long v712;
            long v713;
            long v714;
            long v716;
            long v717;

        v9 = r.a ^ 0x7679F65A95D4;
        v10 = r.a ^ 0x37F610337BFB;
        if (((int)(NativeSupport.raw(21579, v710))) == 0) {
            v178 = Object.lookup();
            return null;
            v180 = new Class[3];
            v180[0] = MethodHandles.Lookup.class;
            v180[1] = String.class;
            v180[2] = MethodType.class;
            v187 = MethodType.methodType();
            v717 = v178.findStatic();
            return null;
            v192 = new Class[2];
            v198 = GetStaticObjectField(Long.class);
            v192[0] = v198;
            v192[1] = Long.TYPE;
            v201 = MethodType.methodType();
            v203 = new Object[3];
            v203[0] = v178;
            v203[1] = "l";
            v203[2] = v201;
            v710 = InternalUtil.invokeMethodHandle();
            v710 = InternalUtil.spreadOf();
            v209 = NewGlobalRef(v710);
            v710 = sub_46EF4360ED20(a1, 21579, v209);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        return null;
        v27 = Long.valueOf();
        // [invalid target] r.a ^ 0x54DDDE296F68[0] = /*value unresolved*/ null;
        if (arg0 == 0) {
            // goto LABEL_270;
        }
        arg0[0] = /*value unresolved*/ null;
        v717 = r.a(arg0);
        if ((r.a(arg0)) != 0) {
            if (((int)(NativeSupport.raw(21587, v710))) == 0) {
                v226 = Object.lookup();
                return null;
                v228 = new Class[3];
                v228[0] = MethodHandles.Lookup.class;
                v228[1] = String.class;
                v228[2] = MethodType.class;
                v234 = MethodType.methodType();
                return null;
                v714 = v226.findStatic();
                return null;
                v239 = new Class[2];
                v245 = GetStaticObjectField(Long.class);
                v239[0] = v245;
                v239[1] = Long.TYPE;
                v248 = MethodType.methodType();
                v250 = new Object[3];
                v250[0] = v226;
                v250[1] = "l";
                v250[2] = v248;
                v710 = InternalUtil.invokeMethodHandle();
                v710 = InternalUtil.spreadOf();
                v256 = NewGlobalRef(v710);
                v710 = sub_46EF4360ED20(a1, 21587, v256);
            }
            v34 = new Object[2];
            v39 = Long.valueOf();
            v34[0] = v39;
            v40 = Long.valueOf();
            v34[1] = v40;
            v44 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(21589, v710))) == 0) {
                v346 = Object.lookup();
                return null;
                v348 = new Class[3];
                v351 = env;
                NativeSupport.raw(a1, v348, 0, MethodHandles.Lookup.class);
                v348[1] = String.class;
                v348[2] = MethodType.class;
                v356 = MethodType.methodType();
                v346.findStatic();
                return null;
                v362 = new Class[3];
                v365 = env;
                NativeSupport.raw(a1, v362, 0, Object.class);
                v362[1] = Long.TYPE;
                v362[2] = Long.TYPE;
                v373 = MethodType.methodType();
                v375 = new Object[3];
                v375[0] = v346;
                v375[1] = "V";
                v375[2] = v373;
                v710 = InternalUtil.invokeMethodHandle();
                v710 = InternalUtil.spreadOf();
                v379 = NewGlobalRef(v710);
                v710 = sub_46EF4360ED20(a1, 21589, v379);
            }
            v46 = new Object[3];
            v46[0] = v44;
            v51 = Long.valueOf();
            v46[1] = v51;
            v52 = Long.valueOf();
            v46[2] = v52;
            v56 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(21591, v710))) == 0) {
                v381 = Object.lookup();
                return null;
                v383 = new Class[3];
                v386 = env;
                NativeSupport.raw(a1, v383, 0, MethodHandles.Lookup.class);
                v383[1] = String.class;
                v383[2] = MethodType.class;
                v391 = MethodType.methodType();
                v714 = v381.findStatic();
                v397 = new Class[3];
                v397[0] = Object.class;
                v397[1] = Long.TYPE;
                v397[2] = Long.TYPE;
                v406 = MethodType.methodType();
                v408 = new Object[3];
                v408[0] = v381;
                v408[1] = "l";
                v408[2] = v406;
                v710 = InternalUtil.invokeMethodHandle();
                v710 = InternalUtil.spreadOf();
                v412 = NewGlobalRef(v710);
                v710 = sub_46EF4360ED20(a1, 21591, v412);
            }
            v58 = new Object[3];
            v58[0] = v717;
            v63 = Long.valueOf();
            v58[1] = v63;
            v64 = Long.valueOf();
            v58[2] = v64;
            v67 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(21593, v710))) == 0) {
                v69 = Object.lookup();
                return null;
                v71 = new Class[3];
                v71[0] = MethodHandles.Lookup.class;
                v71[1] = String.class;
                v71[2] = MethodType.class;
                v77 = MethodType.methodType();
                return null;
                v714 = v69.findStatic();
                return null;
                v82 = new Class[4];
                v82[0] = Object.class;
                v82[1] = Object.class;
                v82[2] = Long.TYPE;
                v82[3] = Long.TYPE;
                v92 = MethodType.methodType();
                v94 = new Object[3];
                v94[0] = v69;
                v94[1] = "V";
                v94[2] = v92;
                v710 = InternalUtil.invokeMethodHandle();
                v710 = InternalUtil.spreadOf();
                v98 = NewGlobalRef(v710);
                v710 = sub_46EF4360ED20(a1, 21593, v98);
            }
            v100 = new Object[4];
            v100[0] = v56;
            v100[1] = v67;
            v105 = Long.valueOf();
            v100[2] = v105;
            v106 = Long.valueOf();
            v100[3] = v106;
            v110 = InternalUtil.invokeSpread();
            v713 = (int)(v10 >>> 32);
            v714 = WORD1(v10);
            if ((v22 | v110) == 0) {
                if (((int)(NativeSupport.raw(21599, v710))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_400;
                    }
                    if (lookup == 0) {
                        // goto LABEL_400;
                    }
                    v112 = Object.lookup();
                    // goto LABEL_400;
                    v114 = env;
                    if (Class.class == 0) {
                        // goto LABEL_356;
                    }
                    v115 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v114 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_356;
                    }
                    NativeSupport.raw(a1, v115, 0, MethodHandles.Lookup.class);
                    v114 = env;
                    if (String.class == 0) {
                        // goto LABEL_356;
                    }
                    NativeSupport.raw(a1, v115, 1, String.class);
                    v114 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_356;
                    }
                    NativeSupport.raw(a1, v115, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_400;
                    }
                    v121 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_400;
                    }
                    // goto LABEL_400;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_400;
                    }
                    v123 = env;
                    if (self.findStatic == 0) {
                        v413 = NativeSupport.raw(a1);
                        // goto LABEL_401;
                    }
                    v689 = NativeSupport.raw(a1, "c");
                    v717 = v112.findStatic();
                    // goto LABEL_400;
                    v114 = env;
                    if (Class.class == 0) {
                        // goto LABEL_356;
                    }
                    v128 = NativeSupport.raw(a1, 3, Class.class, 0, v689, v121, MethodHandles.Lookup.class);
                    v114 = env;
                    if (Object.class == 0) {
                        // goto LABEL_356;
                    }
                    NativeSupport.raw(a1, v128, 0, Object.class);
                    if (Long.class == 0) {
                        // label LABEL_400:
                        v413 = NativeSupport.exceptionOccurred();
                        // goto LABEL_401;
                    }
                    v133 = env;
                    if (Long.TYPE == 0) {
                        // label LABEL_444:
                        v413 = NativeSupport.raw(a1);
                        // label LABEL_401:
                        v296 = env;
                        if ((NativeSupport.raw(a1, v413, Pl.class)) != 0) {
                            if (((int)(NativeSupport.raw(21606, v710))) == 0) {
                                v463 = Object.lookup();
                                return null;
                                v465 = new Class[3];
                                v465[0] = MethodHandles.Lookup.class;
                                v465[1] = String.class;
                                v465[2] = MethodType.class;
                                v472 = MethodType.methodType();
                                return null;
                                v463.findStatic();
                                return null;
                                v477 = new Class[3];
                                v477[0] = Object.class;
                                v477[1] = Long.TYPE;
                                v477[2] = Long.TYPE;
                                v486 = MethodType.methodType();
                                v488 = new Object[3];
                                v488[0] = v463;
                                v488[1] = "l";
                                v488[2] = v486;
                                v710 = InternalUtil.invokeMethodHandle();
                                v710 = InternalUtil.spreadOf();
                                v494 = NewGlobalRef(v710);
                                v710 = sub_46EF4360ED20(a1, 21606, v494);
                            }
                            v496 = new Object[3];
                            v496[0] = v413;
                            v501 = Long.valueOf();
                            v496[1] = v501;
                            v502 = Long.valueOf();
                            v496[2] = v502;
                            v506 = InternalUtil.invokeSpread();
                            if (v506 == 0) {
                                // goto LABEL_596;
                            }
                            // goto LABEL_269;
                        }
                        // label LABEL_619:
                        v309 = env;
                        // goto LABEL_620;
                        // label LABEL_618:
                        NativeSupport.raw(a1);
                        // goto LABEL_619;
                    }
                    v135 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v128[1] = v135;
                    v128[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_400;
                    }
                    v138 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_400;
                    }
                    v114 = env;
                    if (Object.class == 0) {
                        // goto LABEL_356;
                    }
                    v140 = NativeSupport.raw(a1, 3, Object.class, 0, v128);
                    v140[0] = v112;
                    v140[1] = "V";
                    v140[2] = v138;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_400;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_400;
                    }
                    v710 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_400;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_400;
                    }
                    v710 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_400;
                    }
                    v146 = NewGlobalRef(v710);
                    v710 = sub_46EF4360ED20(a1, 21599, v146);
                }
                v114 = env;
                if (Object.class == 0) {
                    // goto LABEL_356;
                }
                v148 = NativeSupport.raw(a1, 3, Object.class, 0, v100);
                v148[0] = v506;
                if (Long.class == 0) {
                    // goto LABEL_400;
                }
                if (Long.class == 0) {
                    // goto LABEL_400;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_400;
                }
                v154 = Long.valueOf();
                v148[1] = v154;
                if (NativeSupport.hasException()) {
                    // goto LABEL_400;
                }
                v155 = Long.valueOf();
                v148[2] = v155;
                if (NativeSupport.hasException()) {
                    // goto LABEL_400;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_400;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_400;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_400;
                }
                v159 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_400;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_400;
                }
                if (Object.class == 0) {
                    // goto LABEL_400;
                }
                // goto LABEL_400;
                v161 = (int)v10;
                if (Integer.class == 0) {
                    // goto LABEL_400;
                }
                if (Integer.class == 0) {
                    // goto LABEL_400;
                }
                v114 = env;
                if (Integer.valueOf == 0) {
                    // goto LABEL_356;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_400;
                }
                v712 = 3;
                v167 = (int)v10;
                v712 = *((v167) + 1);
                if (((int)v10) != 0) {
                    v167[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_400;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_400;
                    }
                    v169 = Integer.valueOf(v714);
                    if (v714 != 0) {
                        v714[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_400;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_400;
                        }
                        v171 = Integer.valueOf(v713);
                        if (v713 != 0) {
                            v713[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_400;
                            }
                            if (v159 != 0) {
                                v159[0] = /*value unresolved*/ null;
                                v114 = env;
                                return null;
                                // goto LABEL_400;
                                // label LABEL_356:
                                v413 = NativeSupport.raw(a1);
                                // goto LABEL_401;
                                // goto LABEL_400;
                            }
                        }
                    }
                }
                v133 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_400;
                // goto LABEL_444;
            }
            if (((int)(NativeSupport.raw(21610, v710))) == 0) {
                v415 = Object.lookup();
                return null;
                v417 = new Class[3];
                v417[0] = MethodHandles.Lookup.class;
                v417[1] = String.class;
                v417[2] = MethodType.class;
                v423 = MethodType.methodType();
                return null;
                v716 = v415.findStatic();
                return null;
                v429 = new Class[3];
                v429[0] = Object.class;
                v429[1] = Long.TYPE;
                v429[2] = Long.TYPE;
                v438 = MethodType.methodType();
                v440 = new Object[3];
                v440[0] = v415;
                v440[1] = "V";
                v440[2] = v438;
                v710 = InternalUtil.invokeMethodHandle();
                v710 = InternalUtil.spreadOf();
                v446 = NewGlobalRef(v710);
                v710 = sub_46EF4360ED20(a1, 21610, v446);
            }
            v448 = new Object[3];
            v448[0] = NativeSupport.raw(a1, r.class, r.x, stack);
            v453 = Long.valueOf();
            v448[1] = v453;
            v454 = Long.valueOf();
            v448[2] = v454;
            v458 = InternalUtil.invokeSpread();
            return null;
            if (v458 != 0) {
                if (((int)((int)(v458.isBlank()))) == 0) {
                    return null;
                }
                if (((int)(NativeSupport.raw(21614, v710))) != 0) {
                    // label LABEL_479:
                    v511 = env;
                    v545 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v545[0] = v717;
                    if (Long.class == 0) {
                        // goto LABEL_614;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_614;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_614;
                    }
                    v551 = Long.valueOf();
                    v545[1] = v551;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_614;
                    }
                    v552 = Long.valueOf();
                    v545[2] = v552;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_614;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_614;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_614;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_614;
                    }
                    v556 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_614;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_614;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_614;
                    }
                    // goto LABEL_614;
                    v558 = (int)v10;
                    if (Integer.class == 0) {
                        // goto LABEL_614;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_614;
                    }
                    v511 = env;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_614;
                    }
                    v712 = 3;
                    v564 = (int)v10;
                    v712 = *((v564) + 1);
                    if (((int)v10) != 0) {
                        v564[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_614;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_614;
                        }
                        v566 = Integer.valueOf(v714);
                        if (v714 != 0) {
                            v714[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_614;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_614;
                            }
                            v568 = Integer.valueOf(v713);
                            if (v713 != 0) {
                                v713[0] = /*value unresolved*/ null;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_614;
                                }
                                if (v556 != 0) {
                                    v556[0] = /*value unresolved*/ null;
                                    v511 = env;
                                    return null;
                                    // goto LABEL_614;
                                    // goto LABEL_611;
                                    // label LABEL_614:
                                    v618 = NativeSupport.exceptionOccurred();
                                    // goto LABEL_615;
                                }
                            }
                        }
                    }
                    // goto LABEL_612;
                    // goto LABEL_611;
                }
                if (Object.class == 0) {
                    // goto LABEL_614;
                }
                if (lookup == 0) {
                    // goto LABEL_614;
                }
                v509 = Object.lookup();
                // goto LABEL_614;
                v511 = env;
                if (Class.class == 0) {
                    // goto LABEL_611;
                }
                v512 = NativeSupport.raw(a1, 3, Class.class, 0);
                v511 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_611;
                }
                NativeSupport.raw(a1, v512, 0, MethodHandles.Lookup.class);
                v511 = env;
                if (String.class == 0) {
                    // goto LABEL_611;
                }
                NativeSupport.raw(a1, v512, 1, String.class);
                v511 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_611;
                }
                NativeSupport.raw(a1, v512, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_614;
                }
                v518 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_614;
                }
                // goto LABEL_614;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_614;
                }
                v520 = env;
                v703 = NativeSupport.raw(a1, "c");
                v717 = v509.findStatic();
                // goto LABEL_614;
                v511 = env;
                if (Class.class == 0) {
                    // goto LABEL_611;
                }
                v525 = NativeSupport.raw(a1, 3, Class.class, 0, v703, v518, MethodHandles.Lookup.class);
                v511 = env;
                if (Object.class == 0) {
                    // goto LABEL_611;
                }
                NativeSupport.raw(a1, v525, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_614;
                }
                v530 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_622:
                    v618 = NativeSupport.raw(a1);
                    // goto LABEL_615;
                }
                v532 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v525[1] = v532;
                v525[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_614;
                }
                v535 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_614;
                }
                v511 = env;
                if (Object.class == 0) {
                    // goto LABEL_611;
                }
                v537 = NativeSupport.raw(a1, 3, Object.class, 0, v525);
                v537[0] = v509;
                v537[1] = "V";
                v537[2] = v535;
                if (InternalUtil.class == 0) {
                    // goto LABEL_614;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_614;
                }
                v710 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_614;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_614;
                }
                v710 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_614;
                }
                v543 = NewGlobalRef(v710);
                v710 = sub_46EF4360ED20(a1, 21614, v543);
                // goto LABEL_479;
                // label LABEL_549:
                v618 = NativeSupport.raw(a1);
                // label LABEL_615:
                v296 = env;
                if (Pl.class == 0) {
                    // goto LABEL_618;
                }
                if ((NativeSupport.raw(a1, v618, Pl.class)) == 0) {
                    // goto LABEL_619;
                }
                // goto LABEL_617;
            } else {
                v575 = env;
                if (NullPointerException.class == 0) {
                    v576 = NativeSupport.raw(a1);
                    // label LABEL_515:
                    v579 = env;
                    if (Pl.class != 0) {
                        if ((NativeSupport.raw(a1, v576, Pl.class)) == 0) {
                            if ((v576 instanceof Pl) == 0) {
                                // goto LABEL_619;
                            }
                            // label LABEL_617:
                            // label LABEL_556:
                            if (((int)(NativeSupport.raw(21617, v710))) == 0) {
                                v622 = Object.lookup();
                                return null;
                                v624 = new Class[3];
                                v624[0] = MethodHandles.Lookup.class;
                                v624[1] = String.class;
                                v624[2] = MethodType.class;
                                v631 = MethodType.methodType();
                                return null;
                                v622.findStatic();
                                return null;
                                v636 = new Class[3];
                                v636[0] = Object.class;
                                v636[1] = Long.TYPE;
                                v636[2] = Long.TYPE;
                                v645 = MethodType.methodType();
                                v647 = new Object[3];
                                v647[0] = v622;
                                v647[1] = "l";
                                v647[2] = v645;
                                v710 = InternalUtil.invokeMethodHandle();
                                v710 = InternalUtil.spreadOf();
                                v653 = NewGlobalRef(v710);
                                v710 = sub_46EF4360ED20(a1, 21617, v653);
                            }
                            v655 = new Object[3];
                            v655[0] = v576;
                            v660 = Long.valueOf();
                            v655[1] = v660;
                            v661 = Long.valueOf();
                            v655[2] = v661;
                            v665 = InternalUtil.invokeSpread();
                            if (v665 == 0) {
                                // label LABEL_596:
                                return null;
                            }
                            // goto LABEL_269;
                        }
                        if (((int)(NativeSupport.raw(21612, v710))) != 0) {
                            // goto LABEL_598;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_614;
                        }
                        if (lookup == 0) {
                            // goto LABEL_614;
                        }
                        v582 = Object.lookup();
                        // goto LABEL_614;
                        v511 = env;
                        if (Class.class == 0) {
                            // goto LABEL_611;
                        }
                        v584 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v511 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_611;
                        }
                        NativeSupport.raw(a1, v584, 0, MethodHandles.Lookup.class);
                        v511 = env;
                        if (String.class == 0) {
                            // goto LABEL_611;
                        }
                        NativeSupport.raw(a1, v584, 1, String.class);
                        v511 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_611;
                        }
                        NativeSupport.raw(a1, v584, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_614;
                        }
                        v591 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_614;
                        }
                        // goto LABEL_614;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_614;
                        }
                        v520 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_549;
                        }
                        v706 = NativeSupport.raw(a1, "c");
                        v582.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_614;
                        }
                        v598 = env;
                        v599 = NativeSupport.raw(a1, 3, Class.class, 0, v706, v591, MethodHandles.Lookup.class);
                        v598 = env;
                        NativeSupport.raw(a1, v599, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_545;
                        }
                        v604 = env;
                        if (Long.TYPE == 0) {
                            v617 = NativeSupport.raw(a1);
                            // goto LABEL_554;
                        }
                        v606 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v599[1] = v606;
                        v599[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_545;
                        }
                        v609 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_545;
                        }
                        v598 = env;
                        v611 = NativeSupport.raw(a1, 3, Object.class, 0, v599);
                        v611[0] = v582;
                        v611[1] = "l";
                        v611[2] = v609;
                        // label LABEL_545:
                        v617 = NativeSupport.exceptionOccurred();
                        // label LABEL_554:
                        if ((v617 instanceof Pl) == 0) {
                            v309 = env;
                            // goto LABEL_620;
                        }
                        // goto LABEL_556;
                        v666 = NewGlobalRef(v710);
                        v710 = sub_46EF4360ED20(a1, 21612, v666);
                        // label LABEL_598:
                        v511 = env;
                        v668 = NativeSupport.raw(a1, 3, Object.class, 0, v448);
                        v668[0] = v617;
                        if (Long.class == 0) {
                            // goto LABEL_614;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_614;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_614;
                        }
                        v674 = Long.valueOf();
                        v668[1] = v674;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_614;
                        }
                        v675 = Long.valueOf();
                        v668[2] = v675;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_614;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_614;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_614;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_614;
                        }
                        v679 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_614;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_614;
                        }
                        if (v679 != 0) {
                            Throw();
                            // goto LABEL_614;
                        }
                        // label LABEL_612:
                        v530 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_614;
                        // goto LABEL_622;
                        // label LABEL_611:
                        v618 = NativeSupport.raw(a1);
                        // goto LABEL_615;
                        v617 = NativeSupport.raw(a1);
                        // goto LABEL_554;
                        NativeSupport.exceptionOccurred();
                    } else {
                        NativeSupport.raw(a1);
                    }
                    // goto LABEL_619;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v576 = NativeSupport.exceptionOccurred();
            // goto LABEL_515;
        }
        if (((int)(NativeSupport.raw(21582, v710))) != 0) {
            // label LABEL_183:
            v211 = env;
            v212 = NativeSupport.raw(a1, 2, Object.class, 0);
            v216 = Integer.valueOf();
            v212[0] = v216;
            v220 = Long.valueOf();
            v212[1] = v220;
            v224 = InternalUtil.invokeSpread();
            return null;
            // goto LABEL_228;
            // label LABEL_255:
            v259 = NativeSupport.raw(a1);
            // goto LABEL_256;
        }
        v258 = Object.lookup();
        v211 = env;
        if (Class.class == 0) {
            // goto LABEL_255;
        }
        v261 = NativeSupport.raw(a1, 3, Class.class, 0);
        v211 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_255;
        }
        NativeSupport.raw(a1, v261, 0, MethodHandles.Lookup.class);
        v211 = env;
        if (String.class == 0) {
            // goto LABEL_255;
        }
        NativeSupport.raw(a1, v261, 1, String.class);
        v211 = env;
        if (MethodType.class == 0) {
            // goto LABEL_255;
        }
        NativeSupport.raw(a1, v261, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_228;
        }
        v268 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_228;
        }
        // goto LABEL_228;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_228;
        }
        v270 = env;
        if (self.findStatic == 0) {
            v259 = NativeSupport.raw(a1);
            // goto LABEL_256;
        }
        v694 = NativeSupport.raw(a1, "a");
        v258.findStatic();
        // goto LABEL_228;
        v211 = env;
        if (Class.class == 0) {
            // goto LABEL_255;
        }
        v274 = NativeSupport.raw(a1, 2, Class.class, 0, v694, v268, MethodHandles.Lookup.class, v710);
        v278 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_328;
        }
        v279 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v274[0] = v279;
        if (Long.class == 0) {
            // goto LABEL_228;
        }
        v278 = env;
        if (Long.TYPE == 0) {
            // label LABEL_328:
            v259 = NativeSupport.raw(a1);
            // goto LABEL_256;
        }
        v283 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v274[1] = v283;
        v285 = MethodType.methodType();
        v211 = env;
        if (Object.class == 0) {
            // goto LABEL_255;
        }
        v287 = NativeSupport.raw(a1, 3, Object.class, 0, v274);
        v287[0] = v258;
        v287[1] = "c";
        v287[2] = v285;
        v710 = InternalUtil.invokeMethodHandle();
        v710 = InternalUtil.spreadOf();
        v293 = NewGlobalRef(v710);
        v710 = sub_46EF4360ED20(a1, 21582, v293);
        // goto LABEL_183;
        // label LABEL_228:
        v259 = NativeSupport.exceptionOccurred();
        // label LABEL_256:
        v296 = env;
        if (Pl.class == 0) {
            // goto LABEL_618;
        }
        if ((NativeSupport.raw(a1, v259, Pl.class)) == 0) {
            // goto LABEL_619;
        }
        if (((int)(NativeSupport.raw(21586, v710))) == 0) {
            v313 = Object.lookup();
            return null;
            v315 = new Class[3];
            v315[0] = MethodHandles.Lookup.class;
            v315[1] = String.class;
            v315[2] = MethodType.class;
            v322 = MethodType.methodType();
            return null;
            v313.findStatic();
            return null;
            v327 = new Class[3];
            v327[0] = Object.class;
            v327[1] = Long.TYPE;
            v327[2] = Long.TYPE;
            v336 = MethodType.methodType();
            v338 = new Object[3];
            v338[0] = v313;
            v338[1] = "l";
            v338[2] = v336;
            v710 = InternalUtil.invokeMethodHandle();
            v710 = InternalUtil.spreadOf();
            v344 = NewGlobalRef(v710);
            v710 = sub_46EF4360ED20(a1, 21586, v344);
        }
        v298 = new Object[3];
        v298[0] = v259;
        v303 = Long.valueOf();
        v298[1] = v303;
        v304 = Long.valueOf();
        v298[2] = v304;
        v308 = InternalUtil.invokeSpread();
        if (v308 != 0) {
            // label LABEL_269:
            v309 = env;
            // label LABEL_620:
            NativeSupport.raw(a1);
            return null;
        }
        // label LABEL_270:
        // goto LABEL_596;
    }

    // native EA: 0x46ef3fa4b070  (([Ljava/lang/Object;)La/D7;)
    // lift confidence: low
    private static D7 a(Object[] arg0) {
            byte v10;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            long v42;
            int v43;
            long v46;
            long v51;
            long v52;
            long v56;
            long v58;
            long v60;
            long v67;
            long v72;
            long v78;
            long v81;
            long v83;
            long v89;
            long v91;
            long v94;
            long v98;
            long v102;
            long v106;
            long v109;
            long v113;
            long v117;
            long v121;
            long v124;
            long v126;
            long v128;
            long v130;
            long v135;
            long v136;
            long v140;
            long v143;
            long v144;
            long v147;
            long v150;
            long v151;
            long v157;
            long v158;
            long v162;
            byte v163;
            long v165;
            long v166;
            long v168;
            long v170;
            long v177;
            long v182;
            long v191;
            long v193;
            long v199;
            long v200;
            long v201;
            long v203;
            long v205;
            long v212;
            long v214;
            long v219;
            long v220;
            long v225;
            long v227;
            long v230;
            long v231;
            long v234;
            long v239;
            long v240;
            long v244;
            long v245;
            long v248;
            long v250;
            long v257;
            long v262;
            long v271;
            long v273;
            long v279;
            long v281;
            long v283;
            long v290;
            long v299;
            long v306;
            long v308;
            long v314;
            long v316;
            long v320;
            long v324;
            long v328;
            long v331;
            long v335;
            long v337;
            long v340;
            long v350;
            long v357;
            long v359;
            long v362;
            long v368;
            long v370;
            long v372;
            long v374;
            long v381;
            long v386;
            long v396;
            long v398;
            long v404;
            long v406;
            long v413;
            long v418;
            long v427;
            long v429;
            long v435;
            long v437;
            long v439;
            long v441;
            long v447;
            long v456;
            long v463;
            long v465;
            long v469;
            long v471;
            long v477;
            long v484;
            long v494;
            long v495;
            long v496;
            long v497;
            long v498;
            long v500;
            long v502;
            long v503;
            long v505;

        v497 = 1;
        if (arg0 == 0) {
            // goto LABEL_149;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_150;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // label LABEL_58:
            // goto LABEL_150;
        }
        if (arg0[1] == 0) {
            // goto LABEL_149;
        }
        v496 = arg0[1].longValue();
        v497 = 0;
        if (arg0 == 0) {
            // goto LABEL_149;
        }
        if ((((int)v497) >= arg0.length) || (((int)v497) < 0)) {
            // goto LABEL_3;
        }
        v496 = arg0[v497];
        if ((v496 instanceof String) == 0) {
            // goto LABEL_58;
        }
        v21 = r.a ^ v496;
        if (((int)(NativeSupport.raw(21590, v494))) == 0) {
            v58 = Object.lookup();
            return null;
            v60 = new Class[3];
            v60[0] = MethodHandles.Lookup.class;
            v60[1] = String.class;
            v60[2] = MethodType.class;
            v67 = MethodType.methodType();
            v500 = v58.findStatic();
            return null;
            v72 = new Class[2];
            v78 = GetStaticObjectField(Long.class);
            v72[0] = v78;
            v72[1] = Long.TYPE;
            v81 = MethodType.methodType();
            v83 = new Object[3];
            v83[0] = v58;
            v83[1] = "l";
            v83[2] = v81;
            v494 = InternalUtil.invokeMethodHandle();
            v494 = InternalUtil.spreadOf();
            v89 = NewGlobalRef(v494);
            v494 = sub_46EF4360ED20(a1, 21590, v89);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        if (v33 == 0) {
            if (v496 == 0) {
                if (((int)(NativeSupport.raw(21596, v503))) != 0) {
                } else {
                    v124 = NativeSupport.newString(0);
                    v126 = NativeSupport.exceptionOccurred();
                    v128 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_249;
                    }
                    if ((NativeSupport.raw(a1, v126, Pl.class)) == 0) {
                        // goto LABEL_250;
                    }
                    if (((int)(NativeSupport.raw(21598, v494))) == 0) {
                        v168 = Object.lookup();
                        return null;
                        v170 = new Class[3];
                        v170[0] = MethodHandles.Lookup.class;
                        v170[1] = String.class;
                        v170[2] = MethodType.class;
                        v177 = MethodType.methodType();
                        return null;
                        v168.findStatic();
                        return null;
                        v182 = new Class[3];
                        v182[0] = Object.class;
                        v182[1] = Long.TYPE;
                        v182[2] = Long.TYPE;
                        v191 = MethodType.methodType();
                        v193 = new Object[3];
                        v193[0] = v168;
                        v193[1] = "l";
                        v193[2] = v191;
                        v494 = InternalUtil.invokeMethodHandle();
                        v494 = InternalUtil.spreadOf();
                        v199 = NewGlobalRef(v494);
                        v494 = sub_46EF4360ED20(a1, 21598, v199);
                    }
                    v130 = new Object[3];
                    v130[0] = v126;
                    v135 = Long.valueOf();
                    v130[1] = v135;
                    v136 = Long.valueOf();
                    v130[2] = v136;
                    v140 = InternalUtil.invokeSpread();
                    if (v140 != 0) {
                        // label LABEL_248:
                        v245 = env;
                        // label LABEL_251:
                        NativeSupport.raw(a1);
                        return null;
                    }
                    // goto LABEL_149;
                    v200 = NewGlobalRef(v503);
                    v91 = sub_46EF4360ED20(a1, 21596, v200);
                }
                // goto LABEL_95;
            }
            if (v91 != 0) {
                v495 = v91.trim();
                // goto LABEL_29;
            }
            // label LABEL_149:
            // label LABEL_150:
            // goto LABEL_151;
        }
        // label LABEL_29:
        if (v495 == 0) {
            // goto LABEL_149;
        }
        v495 = v495.toLowerCase(&Locale.ROOT);
        if (v33 != 0) {
            // goto LABEL_37;
        }
        // label LABEL_95:
        if (String.class == 0) {
            // goto LABEL_155;
        }
        if (self.isBlank == 0) {
            // goto LABEL_155;
        }
        if (v495 == 0) {
            v143 = env;
            if (NullPointerException.class == 0) {
                v144 = NativeSupport.raw(a1);
                // label LABEL_156:
                v147 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v144, Pl.class)) == 0) {
                        v163 = v144 instanceof Pl;
                        // goto LABEL_235;
                    }
                    if (((int)(NativeSupport.raw(21600, v494))) != 0) {
                        // label LABEL_159:
                        v150 = env;
                        v151 = NativeSupport.raw(a1, 3, Object.class, 0, v23);
                        v151[0] = v144;
                        if (Long.class == 0) {
                            // goto LABEL_178;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_178;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_178;
                        }
                        v157 = Long.valueOf();
                        v151[1] = v157;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_178;
                        }
                        v158 = Long.valueOf();
                        v151[2] = v158;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_178;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_178;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_178;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_178;
                        }
                        v162 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_178;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_178;
                        }
                        if (v162 != 0) {
                            Throw();
                            // label LABEL_178:
                            v166 = NativeSupport.exceptionOccurred();
                            // goto LABEL_233;
                        }
                        v437 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_178;
                        v166 = NativeSupport.raw(a1);
                        // label LABEL_233:
                        v128 = env;
                        v163 = NativeSupport.raw(a1, v166, Pl.class);
                        // label LABEL_235:
                        if (v163 != 0) {
                            // label LABEL_237:
                            if (((int)(NativeSupport.raw(21603, v494))) == 0) {
                                v248 = Object.lookup();
                                return null;
                                v250 = new Class[3];
                                v250[0] = MethodHandles.Lookup.class;
                                v250[1] = String.class;
                                v250[2] = MethodType.class;
                                v257 = MethodType.methodType();
                                return null;
                                v248.findStatic();
                                return null;
                                v262 = new Class[3];
                                v262[0] = Object.class;
                                v262[1] = Long.TYPE;
                                v262[2] = Long.TYPE;
                                v271 = MethodType.methodType();
                                v273 = new Object[3];
                                v273[0] = v248;
                                v273[1] = "l";
                                v273[2] = v271;
                                v494 = InternalUtil.invokeMethodHandle();
                                v494 = InternalUtil.spreadOf();
                                v279 = NewGlobalRef(v494);
                                v494 = sub_46EF4360ED20(a1, 21603, v279);
                            }
                            v234 = new Object[3];
                            v234[0] = v166;
                            v239 = Long.valueOf();
                            v234[1] = v239;
                            v240 = Long.valueOf();
                            v234[2] = v240;
                            v244 = InternalUtil.invokeSpread();
                            if (v244 == 0) {
                                // goto LABEL_308;
                            }
                            // goto LABEL_248;
                        }
                        // label LABEL_250:
                        v245 = env;
                        // goto LABEL_251;
                        // label LABEL_249:
                        NativeSupport.raw(a1);
                        // goto LABEL_250;
                        // label LABEL_232:
                        v166 = NativeSupport.raw(a1);
                        // goto LABEL_233;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_178;
                    }
                    if (lookup == 0) {
                        // goto LABEL_178;
                    }
                    v165 = Object.lookup();
                    // goto LABEL_178;
                    v150 = env;
                    if (Class.class == 0) {
                        // goto LABEL_232;
                    }
                    v205 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v150 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_232;
                    }
                    NativeSupport.raw(a1, v205, 0, MethodHandles.Lookup.class);
                    v150 = env;
                    if (String.class == 0) {
                        // goto LABEL_232;
                    }
                    NativeSupport.raw(a1, v205, 1, String.class);
                    v150 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_232;
                    }
                    NativeSupport.raw(a1, v205, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_178;
                    }
                    v212 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_178;
                    }
                    // goto LABEL_178;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_178;
                    }
                    v214 = env;
                    if (self.findStatic == 0) {
                        v166 = NativeSupport.raw(a1);
                        // goto LABEL_233;
                    }
                    v484 = NativeSupport.raw(a1, "c");
                    v165.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_178;
                    }
                    v219 = env;
                    v220 = NativeSupport.raw(a1, 3, Class.class, 0, v484, v212, MethodHandles.Lookup.class, v494);
                    v219 = env;
                    NativeSupport.raw(a1, v220, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_231;
                    }
                    v225 = env;
                    if (Long.TYPE == 0) {
                        v231 = NativeSupport.raw(a1);
                        // goto LABEL_458;
                    }
                    v227 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v220[1] = v227;
                    v220[2] = Long.TYPE;
                    // label LABEL_231:
                    // label LABEL_458:
                    if ((v231 instanceof Pl) == 0) {
                        v245 = env;
                        // goto LABEL_251;
                    }
                    // goto LABEL_237;
                    v219 = env;
                    v471 = NativeSupport.raw(a1, 3, Object.class, 0, v220);
                    v471[0] = v165;
                    v471[1] = "l";
                    v471[2] = v230;
                    v494 = InternalUtil.invokeMethodHandle();
                    v494 = InternalUtil.spreadOf();
                    v477 = NewGlobalRef(v494);
                    v494 = sub_46EF4360ED20(a1, 21600, v477);
                    // goto LABEL_159;
                    // goto LABEL_231;
                    v231 = NativeSupport.raw(a1);
                    // goto LABEL_458;
                    NativeSupport.exceptionOccurred();
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_250;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_155:
            v144 = NativeSupport.exceptionOccurred();
            // goto LABEL_156;
        }
        v495 = (int)(v231.isBlank());
        if (NativeSupport.hasException()) {
            // goto LABEL_155;
        }
        if (((int)v495) != 0) {
            return null;
        }
        v496 = 32253;
        v497 = v21 ^ 0xA222C45AD6F9A42;
        if (((int)(NativeSupport.raw(21604, v494))) == 0) {
            v281 = Object.lookup();
            return null;
            v283 = new Class[3];
            v283[0] = MethodHandles.Lookup.class;
            v283[1] = String.class;
            v283[2] = MethodType.class;
            v290 = MethodType.methodType();
            return null;
            v281.findStatic();
            v299 = new Class[2];
            v299[0] = Integer.TYPE;
            v299[1] = Long.TYPE;
            v306 = MethodType.methodType();
            v308 = new Object[3];
            v308[0] = v281;
            v308[1] = "f";
            v308[2] = v306;
            v494 = InternalUtil.invokeMethodHandle();
            v494 = InternalUtil.spreadOf();
            v314 = NewGlobalRef(v494);
            v494 = sub_46EF4360ED20(a1, 21604, v314);
        }
        v94 = new Object[2];
        v98 = Integer.valueOf();
        v94[0] = v98;
        v102 = Long.valueOf();
        v94[1] = v102;
        v106 = InternalUtil.invokeSpread();
        v496 = v106.intValue();
        v497 = 12789;
        v498 = v21 ^ 0x7764DEE8C711564B;
        if (((int)(NativeSupport.raw(21605, v494))) == 0) {
            v439 = Object.lookup();
            return null;
            v441 = new Class[3];
            v441[0] = MethodHandles.Lookup.class;
            v441[1] = String.class;
            v441[2] = MethodType.class;
            v447 = MethodType.methodType();
            return null;
            v505 = v439.findStatic();
            v456 = new Class[2];
            v456[0] = Integer.TYPE;
            v456[1] = Long.TYPE;
            v463 = MethodType.methodType();
            v465 = new Object[3];
            v465[0] = v439;
            v465[1] = "f";
            v465[2] = v463;
            v494 = InternalUtil.invokeMethodHandle();
            v494 = InternalUtil.spreadOf();
            v469 = NewGlobalRef(v494);
            v494 = sub_46EF4360ED20(a1, 21605, v469);
        }
        v109 = new Object[2];
        v113 = Integer.valueOf();
        v109[0] = v113;
        v117 = Long.valueOf();
        v109[1] = v117;
        v121 = InternalUtil.invokeSpread();
        v497 = v121.intValue();
        if (v495 == 0) {
            // goto LABEL_308;
        }
        v495 = v495.replace(v496);
        // label LABEL_37:
        if (((int)(NativeSupport.raw(21607, v502))) != 0) {
        } else {
            __rdtsc();
            v201 = NativeSupport.newString(&58);
            v502 = v201.intern();
            v203 = NewGlobalRef(v502);
            v42 = sub_46EF4360ED20(a1, 21607, v203);
        }
        if (v21 > 0) {
            v43 = -(v21 != 1);
        }
        v497 = v43;
        if (v21 <= 0) {
            // goto LABEL_323;
        }
        if (v495 == 0) {
            // label LABEL_308:
            // label LABEL_151:
            return null;
            return null;
        }
        v495 = v495.contains(v42);
        if (((int)v495) == 0) {
            v496 = 3298;
            v497 = v21 ^ 0x621C2E353B420677;
            if (((int)(NativeSupport.raw(21609, v494))) == 0) {
                v372 = Object.lookup();
                return null;
                v374 = new Class[3];
                v374[0] = MethodHandles.Lookup.class;
                v374[1] = String.class;
                v374[2] = MethodType.class;
                v381 = MethodType.methodType();
                return null;
                v372.findStatic();
                return null;
                v386 = new Class[2];
                v386[0] = Integer.TYPE;
                v386[1] = Long.TYPE;
                v396 = MethodType.methodType();
                v398 = new Object[3];
                v398[0] = v372;
                v398[1] = "c";
                v398[2] = v396;
                v494 = InternalUtil.invokeMethodHandle();
                v494 = InternalUtil.spreadOf();
                v404 = NewGlobalRef(v494);
                v494 = sub_46EF4360ED20(a1, 21609, v404);
            }
            v316 = new Object[2];
            v320 = Integer.valueOf();
            v316[0] = v320;
            v324 = Long.valueOf();
            v316[1] = v324;
            v328 = InternalUtil.invokeSpread();
            // label LABEL_323:
            if (((int)(NativeSupport.raw(21611, v494))) == 0) {
                v337 = Object.lookup();
                return null;
                v340 = new Class[5];
                v340[0] = MethodHandles.Lookup.class;
                v340[1] = String.class;
                v340[2] = MethodType.class;
                v340[3] = String.class;
                v340[4] = Object[].class;
                v350 = MethodType.methodType();
                return null;
                v337.findStatic();
                v357 = new Class[2];
                v357[0] = String.class;
                v357[1] = String.class;
                v359 = MethodType.methodType();
                v362 = new Object[4];
                v362[0] = v337;
                v362[1] = "makeConcatWithConstants";
                v362[2] = v359;
                v362[3] = "\u0001\u0001";
                v494 = InternalUtil.invokeMethodHandle();
                v494 = InternalUtil.spreadOf();
                v368 = NewGlobalRef(v494);
                v494 = sub_46EF4360ED20(a1, 21611, v368);
            }
            v331 = new Object[2];
            v331[0] = v328;
            v331[1] = v495;
            v335 = InternalUtil.invokeSpread();
        }
        if (((int)(NativeSupport.raw(21613, v494))) == 0) {
            v370 = Object.lookup();
            return null;
            v406 = new Class[3];
            v406[0] = MethodHandles.Lookup.class;
            v406[1] = String.class;
            v406[2] = MethodType.class;
            v413 = MethodType.methodType();
            return null;
            v370.findStatic();
            return null;
            v418 = new Class[3];
            v418[0] = Object.class;
            v418[1] = Long.TYPE;
            v418[2] = Long.TYPE;
            v427 = MethodType.methodType();
            v429 = new Object[3];
            v429[0] = v370;
            v429[1] = "l";
            v429[2] = v427;
            v494 = InternalUtil.invokeMethodHandle();
            v494 = InternalUtil.spreadOf();
            v435 = NewGlobalRef(v494);
            v494 = sub_46EF4360ED20(a1, 21613, v435);
        }
        v46 = new Object[3];
        v46[0] = v335;
        v51 = Long.valueOf();
        v46[1] = v51;
        v52 = Long.valueOf();
        v46[2] = v52;
        v56 = InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3fa50a80  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private static String x(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallObjectMethodA x3, ExceptionCheck x160, ExceptionClear x30, ExceptionOccurred x65, GetArrayLength x6, GetObjectArrayElement x5, GetStaticLongField x1, GetStaticObjectField x31, IsInstanceOf x32, NewGlobalRef x16, NewObjectArray x59, NewString x1, NewStringUTF x30, PopLocalFrame x2, SetObjectArrayElement x169, Throw x12, ThrowNew x12
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3fa5a970  ((Ljava/lang/String;)Ljava/lang/String;)
    // lift confidence: high
    private static String lambda$enchantmentIds$1(String arg0) {
            long v13;

        v13 = r.m(arg0);
        if (v13 != 0) {
            v13 = v13.toLowerCase(Locale.ROOT);
        }
            return v13 = v13.toLowerCase(Locale.ROOT);
    }

    // native EA: 0x46ef3fa5ab80  ((JLa/CNg;)Ljava/lang/String;)
    // lift confidence: medium
    private static String lambda$enchantmentIds$0(long arg0, CNg arg1) {
            long v10;
            long v15;
            long v16;
            long v20;
            long v23;
            long v28;
            long v29;
            long v34;
            long v37;
            long v45;
            long v49;
            long v52;
            long v60;
            long v62;
            long v68;
            long v70;
            long v72;
            long v78;
            long v83;
            long v86;
            long v94;
            long v96;
            long v100;
            long v107;

        if (((int)(NativeSupport.raw(21615, v107))) == 0) {
            v34 = Object.lookup();
            v37 = new Class[3];
            v37[0] = MethodHandles.Lookup.class;
            v37[1] = String.class;
            v37[2] = MethodType.class;
            v45 = MethodType.methodType();
            v34.findStatic();
            return null;
            v49 = new Class[3];
            v52 = env;
            NativeSupport.raw(a1, v49, 0, Object.class);
            v49[1] = Long.TYPE;
            v49[2] = Long.TYPE;
            v60 = MethodType.methodType();
            v62 = new Object[3];
            v62[0] = v34;
            v62[1] = "V";
            v62[2] = v60;
            v107 = InternalUtil.invokeMethodHandle();
            v107 = InternalUtil.spreadOf();
            v68 = NewGlobalRef(v107);
            v107 = sub_46EF4360ED20(a1, 21615, v68);
        }
        v10 = new Object[3];
        v10[0] = arg1;
        v15 = Long.valueOf();
        v10[1] = v15;
        v16 = Long.valueOf();
        v10[2] = v16;
        v20 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(21616, v107))) == 0) {
            v70 = Object.lookup();
            return null;
            v72 = new Class[3];
            v72[0] = MethodHandles.Lookup.class;
            v72[1] = String.class;
            v72[2] = MethodType.class;
            v78 = MethodType.methodType();
            return null;
            v70.findStatic();
            return null;
            v83 = new Class[3];
            v86 = env;
            NativeSupport.raw(a1, v83, 0, Object.class);
            v83[1] = Long.TYPE;
            v83[2] = Long.TYPE;
            v94 = MethodType.methodType();
            v96 = new Object[3];
            v96[0] = v70;
            v96[1] = "V";
            v96[2] = v94;
            v107 = InternalUtil.invokeMethodHandle();
            v107 = InternalUtil.spreadOf();
            v100 = NewGlobalRef(v107);
            v107 = sub_46EF4360ED20(a1, 21616, v100);
        }
        v23 = new Object[3];
        v23[0] = v20;
        v28 = Long.valueOf();
        v23[1] = v28;
        v29 = Long.valueOf();
        v23[2] = v29;
        InternalUtil.invokeSpread();
    }

    public static void v(AY[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static AY[] Y() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3fa5bce0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3fa5bcf0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3fa5c480  ((IJ)Ljava/lang/String;)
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
            Object[] v157 = new Object[2];
            Object[] v159 = new Object[13];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x65FD;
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
        if (r.class == 0) {
            // goto LABEL_186;
        }
        if (r.c == 0) {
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
        if (r.c == 0) {
            // goto LABEL_183;
        }
        v129 = r.c.get(v9);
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
        if (r.class == 0) {
            // goto LABEL_23;
        }
        if (r.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (r.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, r.class, r.d);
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
        if (((int)(NativeSupport.raw(21622, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 21622, v84);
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
        if (((int)(NativeSupport.raw(21624, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 21624, v108);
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
                    v129 = NativeSupport.raw(a1, r.class, r.d);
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
                                    if (r.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= r.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(21629, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 21629, v112);
                                    }
                                    if (r.b[0] == 0) {
                                        break;
                                    }
                                    v129 = r.b[0].getBytes(v106);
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
                                    v129 = r.a(v129);
                                    if (r.c == 0) {
                                        break;
                                    }
                                    v129 = r.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(21628, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&3080289);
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
                v30 = sub_46EF4360ED20(a1, 21628, v58);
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

    // native EA: 0x46ef3fa5e180  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef3fa5e250  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = r.a(v67);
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

    // native EA: 0x46ef3fa5ed90  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_62:
            return null;
        }
        super.<init>(arg2);
        if (r.class == 0) {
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
        if (r.class == 0) {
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
        if (((int)(NativeSupport.raw(21625, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(&3080289);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 21625, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(21626, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 21626, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(21627, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 21627, v82);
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
            super.<init>(v89, r.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3fa5ff40  ((IJ)I)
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
            long v162;
            long v180;
            long v181;
            long v182;
            long v183;
            Object[] v191 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x8D7;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (r.f == 0) {
            // goto LABEL_206;
        }
        v158 = r.f.get(v9);
        if (v158 != 0) {
            // goto LABEL_13;
        }
        v158 = 8;
        v20 = new byte[8];
        if (v20 == 0) {
            return 0;
        }
        v160 = 0;
        v162 = 56;
        v161 = (int)(SHIBYTE(arg1));
        if (((int)v160) >= v20.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v161);
        v160 = 1;
        v162 = 48;
        v161 = (int)(SBYTE6(arg1));
        if (((int)v160) >= v20.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v161);
        v160 = 2;
        v162 = 40;
        v161 = (int)(SBYTE5(arg1));
        if (((int)v160) >= v20.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v161);
        v160 = 3;
        v162 = 32;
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
        v162 = 24;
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
        v162 = 16;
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
        v162 = 8;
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
        if (r.e == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= r.e.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(r.e, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(r.e, v40, 2);
        v158 = 8;
        v42 = new byte[8];
        if (v42 == 0) {
            return 0;
        }
        v160 = 0;
        v162 = 56;
        v161 = (int)(SHIBYTE(v158));
        if (((int)v160) >= v42.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v161);
        v160 = 1;
        v162 = 48;
        v161 = (int)(SBYTE6(v158));
        if (((int)v160) >= v42.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v161);
        v160 = 2;
        v162 = 40;
        v161 = (int)(SBYTE5(v158));
        if (((int)v160) >= v42.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v161);
        v160 = 3;
        v162 = 32;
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
        v162 = 24;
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
        v162 = 16;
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
        v162 = 8;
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
        if (r.g == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = r.g.get(v158);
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
            if (((int)(NativeSupport.raw(21633, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 21633, v119);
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
            if (((int)(NativeSupport.raw(21634, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 21634, v125);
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
                        if (((int)(NativeSupport.raw(21635, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&3080289);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 21635, v155);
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
            v162 = 8;
            v162 = new byte[8];
            if (v162 == 0) {
                // goto LABEL_185;
            }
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
            super.<init>(v162);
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
            if (r.class == 0) {
                // goto LABEL_185;
            }
            if (r.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (r.g == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, r.class, r.g);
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
        v162 = 2;
        if ((((int)v162) >= v112.length) || (((int)v162) < 0)) {
            // label LABEL_137:
            // goto LABEL_183;
        }
        v161 = v112[v162];
        if (IvParameterSpec.class == 0) {
            // goto LABEL_185;
        }
        v87 = v161 instanceof IvParameterSpec;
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
        if (r.f == 0) {
            // goto LABEL_206;
        }
        v158 = r.f.putIfAbsent(v9);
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

    // native EA: 0x46ef3fa62210  ((IJIIJ)I)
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

    // native EA: 0x46ef3fa622e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = r.b(v73);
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

    // native EA: 0x46ef3fa62ee0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (r.class == 0) {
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
        if (((int)(NativeSupport.raw(21679, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(&3080289);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 21679, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(21680, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 21680, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(21681, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 21681, v86);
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

    // native EA: 0x46ef3fa64150  ((JJ)I)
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
        if (r.class == 0) {
            // goto LABEL_138;
        }
        if (r.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (r.i == 0) {
            // goto LABEL_135;
        }
        if (v6 >= r.i.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (r.i[0] != 0) {
            // goto LABEL_7;
        }
        if (r.class == 0) {
            // goto LABEL_138;
        }
        if (r.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (r.h == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= r.h.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((r.h[0] != 0) && ((r.h[0] instanceof String) != 0)) {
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
                    v62 = ((-47) + ((v5 >> 35) & 0x7F)) + ((((-47) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = r.h[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (r.h[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = r.h[0].toCharArray();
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
                        if (r.class == 0) {
                            break;
                        }
                        if (r.i == 0) {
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
                        if (r.i == 0) {
                            // goto LABEL_135;
                        }
                        r.i[(int)v6] = v50;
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

    // native EA: 0x46ef3fa65010  (()V)
    // lift confidence: low
    private static void a() {
            long v36;
            long v38;
            long v40;
            long v42;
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
            Object[] v257 = new Object[3];
            Object[] v259 = new Object[3];
            Object[] v261 = new Object[4];
            Object[] v263 = new Object[5];
            Object[] v266 = new Object[7];
            Object[] v269 = new Object[8];
            Object[] v282 = new Object[8];
            Object[] v285 = new Object[8];
            Object[] v298 = new Object[4];
            Object[] v299 = new Object[4];
            Object[] v300 = new Object[8];
            Object[] v302 = new Object[8];
            Object[] v304 = new Object[6];
            Object[] v305 = new Object[6];
            Object[] v306 = new Object[6];
            Object[] v307 = new Object[6];
            Object[] v308 = new Object[6];
            Object[] v309 = new Object[6];
            Object[] v310 = new Object[6];
            Object[] v311 = new Object[6];
            Object[] v312 = new Object[11];

        if (((int)(NativeSupport.raw(21636, v200))) != 0) {
            if (r.h != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v40 = NativeSupport.newString(&4325444);
            v200 = v40.intern();
            v42 = NewGlobalRef(v200);
            v200 = sub_46EF4360ED20(env, 21636, v42);
            if (r.h != 0) {
                // label LABEL_7:
                r.h[0] = v200;
                if (((int)(NativeSupport.raw(21637, v199))) != 0) {
                } else {
                    __rdtsc();
                    v44 = NativeSupport.newString(&0x620047001E001E);
                    v199 = v44.intern();
                    v46 = NewGlobalRef(v199);
                    v199 = sub_46EF4360ED20(env, 21637, v46);
                }
                r.h[1] = v199;
                if (((int)(NativeSupport.raw(21638, v198))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v47 = NativeSupport.newString(&0x1C001B0026000D);
                    v198 = v47.intern();
                    v49 = NewGlobalRef(v198);
                    v198 = sub_46EF4360ED20(env, 21638, v49);
                }
                r.h[2] = v198;
                if (((int)(NativeSupport.raw(21639, v197))) != 0) {
                } else {
                    __rdtsc();
                    v50 = NativeSupport.newString(&0x57007D0039007E);
                    v197 = v50.intern();
                    v52 = NewGlobalRef(v197);
                    v197 = sub_46EF4360ED20(env, 21639, v52);
                }
                r.h[3] = v197;
                if (((int)(NativeSupport.raw(21640, v196))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v53 = NativeSupport.newString(stack);
                    v196 = v53.intern();
                    v55 = NewGlobalRef(v196);
                    v196 = sub_46EF4360ED20(env, 21640, v55);
                }
                r.h[4] = v196;
                if (((int)(NativeSupport.raw(21641, v195))) != 0) {
                } else {
                    __rdtsc();
                    v56 = NativeSupport.newString(&0x6C002E002A0077);
                    v195 = v56.intern();
                    v58 = NewGlobalRef(v195);
                    v195 = sub_46EF4360ED20(env, 21641, v58);
                }
                r.h[5] = v195;
                if (((int)(NativeSupport.raw(21642, v194))) != 0) {
                } else {
                    __rdtsc();
                    v59 = NativeSupport.newString(&0x19003D00330025);
                    v194 = v59.intern();
                    v61 = NewGlobalRef(v194);
                    v194 = sub_46EF4360ED20(env, 21642, v61);
                }
                r.h[6] = v194;
                if (((int)(NativeSupport.raw(21643, v193))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v62 = NativeSupport.newString(&0x43004100570074);
                    v193 = v62.intern();
                    v64 = NewGlobalRef(v193);
                    v193 = sub_46EF4360ED20(env, 21643, v64);
                }
                r.h[7] = v193;
                if (((int)(NativeSupport.raw(21644, v192))) != 0) {
                } else {
                    __rdtsc();
                    v65 = NativeSupport.newString(&0x3A00780051003C);
                    v192 = v65.intern();
                    v67 = NewGlobalRef(v192);
                    v192 = sub_46EF4360ED20(env, 21644, v67);
                }
                r.h[8] = v192;
                if (((int)(NativeSupport.raw(21645, v191))) != 0) {
                } else {
                    __rdtsc();
                    v68 = NativeSupport.newString(&0x7D002B00620042);
                    v191 = v68.intern();
                    v70 = NewGlobalRef(v191);
                    v191 = sub_46EF4360ED20(env, 21645, v70);
                }
                r.h[9] = v191;
                if (((int)(NativeSupport.raw(21646, v190))) != 0) {
                } else {
                    __rdtsc();
                    v71 = NativeSupport.newString(&0x140044006E0068);
                    v190 = v71.intern();
                    v73 = NewGlobalRef(v190);
                    v190 = sub_46EF4360ED20(env, 21646, v73);
                }
                r.h[10] = v190;
                if (((int)(NativeSupport.raw(21647, v189))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v74 = NativeSupport.newString(stack);
                    v189 = v74.intern();
                    v76 = NewGlobalRef(v189);
                    v189 = sub_46EF4360ED20(env, 21647, v76);
                }
                r.h[11] = v189;
                if (((int)(NativeSupport.raw(21648, v188))) != 0) {
                } else {
                    __rdtsc();
                    v77 = NativeSupport.newString(&0x600022007E004D);
                    v188 = v77.intern();
                    v79 = NewGlobalRef(v188);
                    v188 = sub_46EF4360ED20(env, 21648, v79);
                }
                r.h[12] = v188;
                if (((int)(NativeSupport.raw(21652, v187))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v80 = NativeSupport.newString(&0x3F0049000C005F);
                    v187 = v80.intern();
                    v82 = NewGlobalRef(v187);
                    v187 = sub_46EF4360ED20(env, 21652, v82);
                }
                r.h[13] = v187;
                r.h[14] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(21654, v186))) != 0) {
                    if (r.i != 0) {
                        // label LABEL_56:
                        r.i[14] = v186;
                        if (((int)(NativeSupport.raw(21655, v185))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v86 = NativeSupport.newString(&0x5A002900460068);
                            v185 = v86.intern();
                            v88 = NewGlobalRef(v185);
                            v185 = sub_46EF4360ED20(env, 21655, v88);
                        }
                        r.h[15] = v185;
                        r.h[16] = Void.TYPE;
                        if (((int)(NativeSupport.raw(21657, v184))) == 0) {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v36 = NativeSupport.newString(stack);
                            v184 = v36.intern();
                            v38 = NewGlobalRef(v184);
                            v184 = sub_46EF4360ED20(env, 21657, v38);
                        }
                        if (r.i != 0) {
                            r.i[16] = v184;
                            if (((int)(NativeSupport.raw(21659, v183))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v89 = NativeSupport.newString(stack);
                                v183 = v89.intern();
                                v91 = NewGlobalRef(v183);
                                v183 = sub_46EF4360ED20(env, 21659, v91);
                            }
                            r.h[17] = v183;
                            if (((int)(NativeSupport.raw(21661, v182))) != 0) {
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
                                v182 = sub_46EF4360ED20(env, 21661, v95);
                            }
                            r.h[18] = v182;
                            if (((int)(NativeSupport.raw(21663, v181))) != 0) {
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
                                v181 = sub_46EF4360ED20(env, 21663, v99);
                            }
                            r.h[19] = v181;
                            if (((int)(NativeSupport.raw(21664, v180))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v101 = NativeSupport.newString(stack);
                                v180 = v101.intern();
                                v103 = NewGlobalRef(v180);
                                v180 = sub_46EF4360ED20(env, 21664, v103);
                            }
                            r.h[20] = v180;
                            if (((int)(NativeSupport.raw(21665, v179))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v105 = NativeSupport.newString(stack);
                                v179 = v105.intern();
                                v107 = NewGlobalRef(v179);
                                v179 = sub_46EF4360ED20(env, 21665, v107);
                            }
                            r.h[21] = v179;
                            if (((int)(NativeSupport.raw(21666, v178))) != 0) {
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
                                v178 = sub_46EF4360ED20(env, 21666, v111);
                            }
                            r.h[22] = v178;
                            if (((int)(NativeSupport.raw(21669, v177))) != 0) {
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
                                v177 = sub_46EF4360ED20(env, 21669, v115);
                            }
                            r.h[23] = v177;
                            if (((int)(NativeSupport.raw(21670, v176))) != 0) {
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
                                v117 = NativeSupport.newString(stack);
                                v176 = v117.intern();
                                v119 = NewGlobalRef(v176);
                                v176 = sub_46EF4360ED20(env, 21670, v119);
                            }
                            r.h[24] = v176;
                            if (((int)(NativeSupport.raw(21672, v175))) != 0) {
                            } else {
                                __rdtsc();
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
                                v175 = sub_46EF4360ED20(env, 21672, v123);
                            }
                            r.h[25] = v175;
                            if (((int)(NativeSupport.raw(21674, v174))) != 0) {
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
                                v125 = NativeSupport.newString(&0x43007E0038002E);
                                v174 = v125.intern();
                                v127 = NewGlobalRef(v174);
                                v174 = sub_46EF4360ED20(env, 21674, v127);
                            }
                            r.h[26] = v174;
                            if (((int)(NativeSupport.raw(21675, v173))) != 0) {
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
                                v129 = NativeSupport.newString(stack);
                                v173 = v129.intern();
                                v131 = NewGlobalRef(v173);
                                v173 = sub_46EF4360ED20(env, 21675, v131);
                            }
                            r.h[27] = v173;
                            if (((int)(NativeSupport.raw(21676, v172))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v133 = NativeSupport.newString(stack);
                                v172 = v133.intern();
                                v135 = NewGlobalRef(v172);
                                v172 = sub_46EF4360ED20(env, 21676, v135);
                            }
                            r.h[28] = v172;
                            if (((int)(NativeSupport.raw(21677, v171))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v137 = NativeSupport.newString(stack);
                                v171 = v137.intern();
                                v139 = NewGlobalRef(v171);
                                v171 = sub_46EF4360ED20(env, 21677, v139);
                            }
                            r.h[29] = v171;
                            if (((int)(NativeSupport.raw(21678, v170))) != 0) {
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
                                v141 = NativeSupport.newString(stack);
                                v170 = v141.intern();
                                v143 = NewGlobalRef(v170);
                                v170 = sub_46EF4360ED20(env, 21678, v143);
                            }
                            r.h[30] = v170;
                            if (((int)(NativeSupport.raw(21691, v169))) != 0) {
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
                                v169 = sub_46EF4360ED20(env, 21691, v147);
                            }
                            r.h[31] = v169;
                            if (((int)(NativeSupport.raw(21692, v168))) != 0) {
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
                                v168 = sub_46EF4360ED20(env, 21692, v151);
                            }
                            r.h[32] = v168;
                            if (((int)(NativeSupport.raw(21693, v167))) != 0) {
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
                                v153 = NativeSupport.newString(&0x3A001C001B0031);
                                v167 = v153.intern();
                                v155 = NewGlobalRef(v167);
                                v167 = sub_46EF4360ED20(env, 21693, v155);
                            }
                            r.h[33] = v167;
                            if (((int)(NativeSupport.raw(21694, v166))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v157 = NativeSupport.newString(stack);
                                v166 = v157.intern();
                                v159 = NewGlobalRef(v166);
                                v166 = sub_46EF4360ED20(env, 21694, v159);
                            }
                            r.h[34] = v166;
                            if (((int)(NativeSupport.raw(21695, v165))) != 0) {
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
                                v161 = NativeSupport.newString(stack);
                                v165 = v161.intern();
                                v163 = NewGlobalRef(v165);
                                v165 = sub_46EF4360ED20(env, 21695, v163);
                            }
                            r.h[35] = v165;
                            return;
                        }
                        // label LABEL_145:
                        return;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v83 = NativeSupport.newString(stack);
                    v186 = v83.intern();
                    v85 = NewGlobalRef(v186);
                    v186 = sub_46EF4360ED20(env, 21654, v85);
                    if (r.i != 0) {
                        // goto LABEL_56;
                    }
                }
                // goto LABEL_145;
            }
        }
        // goto LABEL_145;
    }

    // native EA: 0x46ef3fa68b30  ((JJ)Ljava/lang/Class;)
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

        v53 = r.a(arg0);
        v54 = v53;
        if (r.h == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= r.h.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((r.h[0] == 0) || (v15 = r.h[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((r.h[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (r.class == 0) {
            // goto LABEL_41;
        }
        if (r.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (r.i == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, r.class, r.i);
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
        if (r.class == 0) {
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
        if (r.class == 0) {
            // goto LABEL_41;
        }
        if (r.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, r.class, r.h);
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

    // native EA: 0x46ef3fa69310  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3fa69790  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (r.class == 0) {
            // goto LABEL_4;
        }
        if (r.a == 0) {
            // goto LABEL_4;
        }
        v30 = r.a(arg0);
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
                if (r.class == 0) {
                    // goto LABEL_4;
                }
                if (r.b == 0) {
                    // goto LABEL_4;
                }
                v30 = r.b(v30);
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

    // native EA: 0x46ef3fa69b70  ((JJ)Ljava/lang/reflect/Field;)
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

        if (r.class == 0) {
            // goto LABEL_4;
        }
        if (r.a == 0) {
            // goto LABEL_4;
        }
        v150 = r.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (r.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (r.h == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= r.h.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (r.h[0] != 0) {
            v16 = r.h[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (r.i == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (r.i == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < r.i.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (r.i[0] != 0) {
                        v150 = r.i[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (r.i[0] != 0) {
                            v150 = r.i[0].substring(v151);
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
                            if (r.class == 0) {
                                // goto LABEL_4;
                            }
                            if (r.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = r.b(v150);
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
                            if (r.i[0] != 0) {
                                v150 = r.i[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (r.i[0] != 0) {
                                    v150 = r.i[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (r.i[0] != 0) {
                                        v150 = r.i[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = r.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (r.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = r.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (r.h == 0) {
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
                                                if (r.h == 0) {
                                                    // goto LABEL_182;
                                                }
                                                r.h[(int)v151] = v124;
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
                                                        if (r.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (r.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = r.b(v150);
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
                                            if (r.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = r.i[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(21682, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 21682, v94);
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
                                                if (((int)(NativeSupport.raw(21683, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 21683, v148);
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
                                            if (r.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = r.i[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = r.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (r.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (r.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = r.b(&0x47EBBBCD83DD3);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = r.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (r.class == 0) {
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
        v108 = r.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (r.h[0] == 0) {
            // goto LABEL_182;
        }
        v150 = r.h[0].getKey();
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

    // native EA: 0x46ef3fa6bb50  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3fa6c2d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (r.class == 0) {
            // goto LABEL_4;
        }
        if (r.a == 0) {
            // goto LABEL_4;
        }
        v37 = r.a(arg0);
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
                if (r.class == 0) {
                    // goto LABEL_4;
                }
                if (r.b == 0) {
                    // goto LABEL_4;
                }
                v37 = r.b(v37);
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

    // native EA: 0x46ef3fa6c730  ((JJ)Ljava/lang/reflect/Method;)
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

        if (r.class == 0) {
            // goto LABEL_4;
        }
        if (r.a == 0) {
            // goto LABEL_4;
        }
        v315 = r.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (r.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (r.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= r.h.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((r.h[0] == 0) || (v16 = r.h[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = r.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (r.h[0] != 0) {
                v315 = r.h[0].getKey();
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
        if (r.class == 0) {
            // goto LABEL_4;
        }
        if (r.b == 0) {
            // goto LABEL_4;
        }
        v315 = r.b(v315);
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
                if (r.class == 0) {
                    // goto LABEL_4;
                }
                if (r.b == 0) {
                    // goto LABEL_4;
                }
                v315 = r.b(v315);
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
        if (r.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (r.a == 0) {
                // goto LABEL_4;
            }
            v315 = r.a(&AbstractMap.SimpleImmutableEntry.i[0]);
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
            if (((int)(NativeSupport.raw(21684, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 21684, v105);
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
                v315 = r.b(&0x47EBBBCD83DD3);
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
                            if (r.class == 0) {
                                // goto LABEL_4;
                            }
                            if (r.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = r.b(v315);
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
                        if (r.h == 0) {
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
                        if (r.h == 0) {
                            // goto LABEL_289;
                        }
                        r.h[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(21685, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 21685, v172);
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
                        if (((int)(NativeSupport.raw(21686, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 21686, v197);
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
                        if (r.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = r.h[0].getName();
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
                        if (r.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = r.h[0].getName();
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
                                if (((int)(NativeSupport.raw(21687, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 21687, v223);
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
                        if (r.class == 0) {
                            // goto LABEL_4;
                        }
                        if (r.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = r.b(&0x47EBBBCD83DD3);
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
            if (r.class == 0) {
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

    // native EA: 0x46ef3fa6fc50  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 197)) > 0x1E) || (, !(_bittest(&1075838977, (int)(v139 + 59))))) {
            if (((int)v139) != 116) {
                if (r.class == 0) {
                    // goto LABEL_19;
                }
                if (r.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (r.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, r.class, r.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (r.h == 0) {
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
                v139 = NativeSupport.raw(a1, r.class, r.h);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (r.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, r.class, r.a, arg4);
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
                                    if (v139 == 108) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 86) {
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
        if (r.class == 0) {
            // goto LABEL_19;
        }
        if (r.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, r.class, r.c, arg4);
        v20 = env;
        if (r.h == 0) {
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
        v139 = NativeSupport.raw(a1, r.class, r.h);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (r.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, r.class, r.a, arg4);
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
                            case 116:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 218:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 197:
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
        if (((int)(NativeSupport.raw(21688, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 21688, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(21689, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 21689, v111);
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
        if (((int)(NativeSupport.raw(21690, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 21690, v114);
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

    // native EA: 0x46ef3fa71a60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = r.a(arg0);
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

    // native EA: 0x46ef3fa720e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_61:
            return null;
        }
        super.<init>(arg2);
        if (r.class == 0) {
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
        if (r.class == 0) {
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
        if (((int)(NativeSupport.raw(21696, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(&3080289);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 21696, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(21697, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 21697, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(21698, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 21698, v79);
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
            super.<init>(v86, r.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3fa732a0  (()V)
    // lift confidence: low
    private static void _55e9d17b9f366d3f3a3d7fca66b77cc2() {
            long v14;
            long v25;
            long v31;
            long v36;
            long v37;
            long v41;
            long v46;
            long v50;
            long v52;
            int v56;
            long v60;
            long v62;
            long v65;
            long v70;
            long v77;
            long v84;
            long v87;
            long v89;
            long v95;
            long v96;
            long v98;
            long v99;
            long v101;
            int v103;
            int v105;
            long v112;
            long v119;
            long v121;
            long v122;
            long v124;
            int v128;
            int v130;
            long v131;
            long v134;
            long v135;
            long v137;
            int v151;
            int v156;
            long v163;
            long v170;
            long v175;
            long v176;
            long v178;
            long v183;
            long v184;
            long v186;
            long v190;
            long v193;
            int v194;
            long v202;
            int v205;
            int v206;
            long v218;
            long v223;
            long v225;
            long v226;
            long v228;
            int v236;
            long v240;
            long v241;
            long v243;
            long v247;
            long v249;
            long v251;
            long v253;
            long v255;
            long v257;
            long v259;
            long v261;
            long v263;
            int v267;
            int v269;
            long v271;
            int v272;
            long v274;
            int v275;
            long v277;
            int v278;
            long v280;
            int v281;
            int v283;
            int v287;
            long v288;
            int v289;
            long v290;
            int v291;
            long v292;
            int v293;
            long v294;
            int v295;
            long v296;
            int v297;
            long v298;
            int v299;
            long v300;
            int v301;
            long v302;
            int v311;
            int v319;
            int v320;
            long v329;
            long v337;
            long v338;
            long v339;
            long v340;
            long v343;
            long v345;
            long v346;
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
            int v420;
            int v423;
            Object[] v424 = new Object[2];
            Object[] v426 = new Object[2];
            Object[] v428 = new Object[4];
            Object[] v430 = new Object[4];
            Object[] v431 = new Object[6];
            Object[] v432 = new Object[12];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v337 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v337 == 0) {
            // goto LABEL_339;
        }
        v337 = v337.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Ji == 0) {
            // goto LABEL_4;
        }
        v337 = odd.Ji(v337);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (r.class == 0) {
            // goto LABEL_4;
        }
        if (r.a == 0) {
            // goto LABEL_4;
        }
        r.a = v337;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = r.a ^ 0x4088D0DAB620;
        v337 = (int)(((r.a ^ 0x4088D0DAB620) >> 32) >>> 32);
        v337 = 36;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v337 = new Object[(int)v337];
        if (v337 == 0) {
            // goto LABEL_4;
        }
        if (r.h == 0) {
            // goto LABEL_4;
        }
        r.h = v337;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v337 = 36;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v337 = new String[(int)v337];
        if (v337 == 0) {
            // goto LABEL_4;
        }
        if (r.i == 0) {
            // goto LABEL_4;
        }
        r.i = v337;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (r.a == 0) {
            // goto LABEL_4;
        }
        r.a();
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
        v339.m256i_i64[0] = v25;
        v339.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v339.m256i_i64[0] == 0) {
            // goto LABEL_339;
        }
        super.<init>(v339.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (r.class == 0) {
            // goto LABEL_4;
        }
        if (r.d == 0) {
            // goto LABEL_4;
        }
        r.d = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v339.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(21699, v363))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v60 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v62 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v65 = env;
            NativeSupport.raw(a1, v62, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v62[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v62[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v70 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v60.findStatic();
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
            v77 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v77[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v84 = GetStaticObjectField(Long.class);
            v77[1] = v84;
            v77[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v87 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v89 = new Object[3];
            v89[0] = v60;
            v89[1] = "l";
            v89[2] = v87;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v363 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v363 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v95 = NewGlobalRef(v363);
            v363 = sub_46EF4360ED20(a1, 21699, v95);
        }
        v31 = new Object[3];
        v31[0] = 0;
        v36 = Long.valueOf();
        v31[1] = v36;
        v37 = Long.valueOf();
        v31[2] = v37;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(21700, v371))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v96 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v371 = v96.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v98 = NewGlobalRef(v371);
            v41 = sub_46EF4360ED20(a1, 21700, v98);
        }
        v337 = Cipher.getInstance(v41);
        v338 = (int)(((int)(v337 >>> 32)) >>> 32);
        v338 = 2;
        if (((int)(NativeSupport.raw(21701, v370))) != 0) {
        } else {
            __rdtsc();
            v99 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v370 = v99.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v101 = NewGlobalRef(v370);
            v46 = sub_46EF4360ED20(a1, 21701, v101);
        }
        v339.m256i_i64[0] = v46;
        v339.m256i_i64[0] = SecretKeyFactory.getInstance(v339);
        v339.m256i_i32[2] = 8;
        v50 = new byte[8];
        v339.m256i_i64[1] = v50;
        if (v50 != 0) {
            v339.m256i_i64[2] = v50;
            v339.m256i_i32[6] = 0;
            v52 = HIBYTE(r.a);
            v340 = (int)(((int)(v52 >>> 32)) >>> 32);
            v360 = (byte)v52;
            v340 = (byte)v52;
            if ((v339.m256i_i32[6] >= v50.length) || (v339.m256i_i32[6] < 0)) {
                // label LABEL_327:
                // goto LABEL_340;
            }
            NativeSupport.setByteArrayRegion(v50, v339.m256i_u32[6], 1, v340);
            while (1) {
                v339.m256i_i64[2] = v339.m256i_i64[1];
                v339.m256i_i32[6] = 1;
                v340 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v339.m256i_i64[1] == 0) {
                    break;
                }
                v105 = v339.m256i_i64[1].length;
                if ((v339.m256i_i32[6] >= v105) || (v339.m256i_i32[6] < 0)) {
                    // goto LABEL_327;
                }
                NativeSupport.setByteArrayRegion(v339.m256i_i64[1], v339.m256i_u32[6], 1, v340);
                if (0 >= 0xFF) {
                    v423 = *v339.m256i_i8;
                    *v339.m256i_i8 = v423;
                } else {
                    v103 = 0 + 1;
                }
                v339.m256i_i32[4] = ++v56;
                v339.m256i_i32[6] = 8;
                if (8 == 64) {
                    v339.m256i_i64[2] = new DESKeySpec();
                    if (v339.m256i_i64[2] != 0) {
                        *(v339.m256i_u64[2]) = *(v339.m256i_u64[1]);
                        v339.m256i_i64[1] = v339.m256i_i64[3];
                        v339.m256i_i64[2] = v339.m256i_i64[3];
                        v339.m256i_i64[3] = v339.m256i_i64[2];
                        if (v339.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v339.m256i_u64[3]);
                        if (v339.m256i_i64[0] == 0) {
                            break;
                        }
                        v339.m256i_i64[0] = v339.m256i_i64[0].generateSecret(v339.m256i_u64[1]);
                        v112 = new IvParameterSpec();
                        v339.m256i_i64[1] = v112;
                        if (v112 != 0) {
                            v339.m256i_i64[2] = v112;
                            v339.m256i_i32[6] = 8;
                            v339.m256i_i64[3] = new byte[8];
                            if (v339.m256i_i64[3] != 0) {
                                if (v339.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v339.m256i_u64[3]);
                                if (v337 == 0) {
                                    break;
                                }
                                v337.init(v338);
                                v337 = 2;
                                v119 = new String[(int)v337];
                                if (v119 != 0) {
                                    v337 = 0;
                                    if (((int)(NativeSupport.raw(21702, v369))) != 0) {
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
                                        v122 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v369 = v122.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v124 = NewGlobalRef(v369);
                                        v121 = sub_46EF4360ED20(a1, 21702, v124);
                                    }
                                    v337 = sub_46EF4360F510(a1, v121);
                                    v362 = v337;
                                    while (1) {
                                        v359 = v103;
                                        v361 = 0;
                                        v130 = (-1) + 1;
                                        v338 = (-1) + 1;
                                        v131 = (int)(((int)(v338 >>> 32)) >>> 32);
                                        v339.m256i_i32[2] = 32;
                                        v131 = (32 + (-1)) + 1;
                                        v339.m256i_i64[0] = v131;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v121 == 0) {
                                            // goto LABEL_339;
                                        }
                                        v337 = v121.substring(v338);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v338 = -1;
                                        if (((int)(NativeSupport.raw(21703, v368))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v135 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v368 = v135.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v137 = NewGlobalRef(v368);
                                            v134 = sub_46EF4360ED20(a1, 21703, v137);
                                        }
                                        v339.m256i_i64[0] = v134;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.getBytes == 0) {
                                            break;
                                        }
                                        if (v337 == 0) {
                                            // goto LABEL_339;
                                        }
                                        v338 = v337.getBytes(v339);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v339.m256i_i64[0] = v338;
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v337 == 0) {
                                            // goto LABEL_339;
                                        }
                                        v338 = v337.doFinal(v339);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (r.class == 0) {
                                            break;
                                        }
                                        if (r.a == 0) {
                                            break;
                                        }
                                        v338 = r.a(v338);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.intern == 0) {
                                            break;
                                        }
                                        if (v338 == 0) {
                                            // goto LABEL_339;
                                        }
                                        v338 = v338.intern();
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)v359) < 0xFF) {
                                            v151 = v359 + 1;
        }
                                        v345 = 0;
                                        v339.m256i_i32[0] = v361;
                                        v339.m256i_i64[0] = v338;
                                        if (v119 == 0) {
                                            // goto LABEL_339;
                                        }
                                        v119[(int)v361] = v338;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v337 = 32 + v130;
                                        v338 = __PAIR64__((int)(v337 >>> 32), v362);
                                        if ((32 + v130) >= ((int)v362)) {
                                            if (r.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (r.b == 0) {
                                                // goto LABEL_4;
                                            }
                                            r.b = v119;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (ConcurrentHashMap.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v163 = new ConcurrentHashMap();
                                            if (v163 == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v163 == 0) {
                                                // goto LABEL_339;
                                            }
                                            super.<init>();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (r.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (r.c == 0) {
                                                // goto LABEL_4;
                                            }
                                            r.c = v163;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (HashMap.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v170 = new HashMap();
                                            if (v170 == 0) {
                                                // goto LABEL_4;
                                            }
                                            v339.m256i_i32[0] = 13;
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v170 == 0) {
                                                // goto LABEL_339;
                                            }
                                            super.<init>(v339);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (r.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (r.g == 0) {
                                                // goto LABEL_4;
                                            }
                                            r.g = v170;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(21705, v367))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v176 = NativeSupport.newString(stack);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v367 = v176.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v178 = NewGlobalRef(v367);
                                                v175 = sub_46EF4360ED20(a1, 21705, v178);
                                            }
                                            if (Cipher.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (Cipher.getInstance == 0) {
                                                // goto LABEL_4;
                                            }
                                            v337 = Cipher.getInstance(v175);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v338 = (int)(((int)(v337 >>> 32)) >>> 32);
                                            v338 = 2;
                                            if (((int)(NativeSupport.raw(21708, v366))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v184 = NativeSupport.newString(&4522052);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v366 = v184.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v186 = NewGlobalRef(v366);
                                                v183 = sub_46EF4360ED20(a1, 21708, v186);
                                            }
                                            v339.m256i_i64[0] = v183;
                                            if (SecretKeyFactory.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (SecretKeyFactory.getInstance == 0) {
                                                // goto LABEL_4;
                                            }
                                            v339.m256i_i64[0] = SecretKeyFactory.getInstance(v339);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v339.m256i_i32[2] = 8;
                                            v190 = new byte[8];
                                            v339.m256i_i64[1] = v190;
                                            if (v190 == 0) {
                                                // goto LABEL_4;
                                            }
                                            v339.m256i_i64[2] = v190;
                                            v339.m256i_i32[6] = 0;
                                            v340 = __PAIR64__((int)(v52 >>> 32), v360);
                                            if ((v339.m256i_i32[6] >= v190.length) || (v339.m256i_i32[6] < 0)) {
                                                // goto LABEL_327;
                                            }
                                            NativeSupport.setByteArrayRegion(v190, v339.m256i_u32[6], 1, v340);
                                            while (1) {
                                                v339.m256i_i64[2] = v339.m256i_i64[1];
                                                v345 = 1;
                                                v339.m256i_i32[6] = 1;
                                                v202 = ((long)(v14 << 8)) >> 56;
                                                v340 = (int)(((int)(v202 >>> 32)) >>> 32);
                                                v340 = (byte)v202;
                                                if (v339.m256i_i64[1] == 0) {
                                                    // goto LABEL_339;
                                                }
                                                v205 = v339.m256i_i64[1].length;
                                                if ((v339.m256i_i32[6] >= v205) || (v339.m256i_i32[6] < 0)) {
                                                    // goto LABEL_327;
                                                }
                                                NativeSupport.setByteArrayRegion(v339.m256i_i64[1], v339.m256i_u32[6], 1, v340);
                                                if (v345 >= 0xFF) {
                                                    v420 = *v339.m256i_i8;
                                                    *v339.m256i_i8 = v420;
                                                } else {
                                                    v206 = v345 + 1;
                                                }
                                                v194 = v345 + 1;
                                                v339.m256i_i32[4] = v345 + 1;
                                                v339.m256i_i32[6] = 8;
                                                v193 = 8 + 8;
                                                v343 = v206;
                                                if (v193 == 64) {
                                                    v339.m256i_i64[2] = new DESKeySpec();
                                                    if (v339.m256i_i64[2] != 0) {
                                                        *(v339.m256i_u64[2]) = *(v339.m256i_u64[1]);
                                                        v339.m256i_i64[1] = v339.m256i_i64[3];
                                                        v339.m256i_i64[2] = v339.m256i_i64[3];
                                                        v339.m256i_i64[3] = v339.m256i_i64[2];
                                                        if (v339.m256i_i64[2] == 0) {
                                                            // goto LABEL_339;
                                                        }
                                                        super.<init>(v339.m256i_u64[3]);
                                                        if (v339.m256i_i64[0] == 0) {
                                                            // goto LABEL_339;
                                                        }
                                                        v339.m256i_i64[0] = v339.m256i_i64[0].generateSecret(v339.m256i_u64[1]);
                                                        v218 = new IvParameterSpec();
                                                        v339.m256i_i64[1] = v218;
                                                        if (v218 != 0) {
                                                            v339.m256i_i64[2] = v218;
                                                            v339.m256i_i32[6] = 8;
                                                            v339.m256i_i64[3] = new byte[8];
                                                            if (v339.m256i_i64[3] != 0) {
                                                                if (v339.m256i_i64[2] == 0) {
                                                                    // goto LABEL_339;
                                                                }
                                                                super.<init>(v339.m256i_u64[3]);
                                                                if (v337 == 0) {
                                                                    // goto LABEL_339;
                                                                }
                                                                v337.init(v338);
                                                                v337 = 2;
                                                                v223 = new long[2];
                                                                if (v223 != 0) {
                                                                    v337 = 0;
                                                                    if (((int)(NativeSupport.raw(21710, v365))) != 0) {
                                                                    } else {
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        v226 = NativeSupport.newString(stack);
                                                                        if (String.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (self.intern == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v365 = v226.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v228 = NewGlobalRef(v365);
                                                                        v225 = sub_46EF4360ED20(a1, 21710, v228);
                                                                    }
                                                                    v337 = sub_46EF4360F510(a1, v225);
                                                                    v338 = 0;
                                                                    v339.m256i_i32[0] = 8;
                                                                    while (1) {
                                                                        v346 = 0;
                                                                        v360 = 8;
                                                                        if (self.substring == 0) {
                                                                            break;
                                                                        }
                                                                        if (v225 == 0) {
                                                                            // goto LABEL_339;
                                                                        }
                                                                        v337 = v225.substring(v338);
                                                                        if (NativeSupport.hasException()) {
                                                                            break;
                                                                        }
                                                                        if (((int)(NativeSupport.raw(21714, v364))) != 0) {
                                                                        } else {
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            v241 = NativeSupport.newString(stack);
                                                                            if (self.intern == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v364 = v241.intern();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v243 = NewGlobalRef(v364);
                                                                            v240 = sub_46EF4360ED20(a1, 21714, v243);
                                                                        }
                                                                        if (self.getBytes == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (v337 == 0) {
                                                                            // goto LABEL_339;
                                                                        }
                                                                        v337 = v337.getBytes(v240);
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v338 = v346;
                                                                        v339.m256i_i64[0] = v337;
                                                                        v339.m256i_i32[2] = 0;
                                                                        if (v337 == 0) {
                                                                            // goto LABEL_339;
                                                                        }
                                                                        if (v339.m256i_i32[2] >= v337.length) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        if (v339.m256i_i32[2] < 0) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        v247 = GetPrimitiveArrayCritical(v337, 0);
                                                                        v339.m256i_i32[0] = *(v247 + v339.m256i_i32[2]);
                                                                        ReleasePrimitiveArrayCritical(v337, v247, 2);
                                                                        v339.m256i_i64[0] = ((long)v339.m256i_u32[0]) << 56;
                                                                        v339.m256i_i64[1] = v337;
                                                                        v339.m256i_i32[4] = 1;
                                                                        if (v339.m256i_i32[4] >= v337.length) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        if (v339.m256i_i32[4] < 0) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        v249 = GetPrimitiveArrayCritical(v337, 0);
                                                                        v339.m256i_i32[2] = *(v249 + v339.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v337, v249, 2);
                                                                        v339.m256i_i64[2] = 2;
                                                                        v339.m256i_i64[0] = ((long)v339.m256i_u8[8]) << 48;
                                                                        v339.m256i_i64[1] = v337;
                                                                        if (v339.m256i_i32[4] >= v337.length) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        if (v339.m256i_i32[4] < 0) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        v251 = GetPrimitiveArrayCritical(v337, 0);
                                                                        v339.m256i_i32[2] = *(v251 + v339.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v337, v251, 2);
                                                                        v339.m256i_i64[2] = 3;
                                                                        v339.m256i_i64[0] = ((long)v339.m256i_u8[8]) << 40;
                                                                        v339.m256i_i64[1] = v337;
                                                                        if (v339.m256i_i32[4] >= v337.length) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        if (v339.m256i_i32[4] < 0) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        v253 = GetPrimitiveArrayCritical(v337, 0);
                                                                        v339.m256i_i32[2] = *(v253 + v339.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v337, v253, 2);
                                                                        v339.m256i_i64[2] = 4;
                                                                        v339.m256i_i64[0] = ((long)v339.m256i_u8[8]) << 32;
                                                                        v339.m256i_i64[1] = v337;
                                                                        if (v339.m256i_i32[4] >= v337.length) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        if (v339.m256i_i32[4] < 0) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        v255 = GetPrimitiveArrayCritical(v337, 0);
                                                                        v339.m256i_i32[2] = *(v255 + v339.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v337, v255, 2);
                                                                        v339.m256i_i64[2] = 5;
                                                                        v339.m256i_i64[0] = (int)(v339.m256i_i32[2] << 24);
                                                                        v339.m256i_i64[1] = v337;
                                                                        if (v339.m256i_i32[4] >= v337.length) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        if (v339.m256i_i32[4] < 0) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        v257 = GetPrimitiveArrayCritical(v337, 0);
                                                                        v339.m256i_i32[2] = *(v257 + v339.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v337, v257, 2);
                                                                        v339.m256i_i64[2] = 6;
                                                                        v339.m256i_i64[0] = v339.m256i_u8[8] << 16;
                                                                        v339.m256i_i64[1] = v337;
                                                                        if (v339.m256i_i32[4] >= v337.length) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        if (v339.m256i_i32[4] < 0) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        v259 = GetPrimitiveArrayCritical(v337, 0);
                                                                        v339.m256i_i32[2] = *(v259 + v339.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v337, v259, 2);
                                                                        v339.m256i_i64[2] = 7;
                                                                        v339.m256i_i64[0] = (int)(v339.m256i_i16[4] << 8);
                                                                        v339.m256i_i64[1] = v337;
                                                                        if ((v339.m256i_i32[4] >= v337.length) || (v339.m256i_i32[4] < 0)) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        v261 = GetPrimitiveArrayCritical(v337, 0);
                                                                        v339.m256i_i32[2] = *(v261 + v339.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v337, v261, 2);
                                                                        v339.m256i_i64[0] = v339.m256i_u8[8];
                                                                        v339.m256i_i64[1] = 0xFFFFFFFF;
                                                                        *(v339.m256i_u64[1]) = *v339.m256i_i8;
                                                                        v339.m256i_i64[0] = v339.m256i_i64[2];
                                                                        v339.m256i_i32[2] = 8;
                                                                        v263 = new byte[8];
                                                                        v339.m256i_i64[1] = v263;
                                                                        if (v263 == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v339.m256i_i64[2] = v263;
                                                                        v339.m256i_i32[6] = 0;
                                                                        v340 = (int)(SHIBYTE(v339.m256i_u64[1]));
                                                                        if (v339.m256i_i32[6] >= v263.length) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        if (v339.m256i_i32[6] < 0) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v263, v339.m256i_u32[6], 1, v340);
                                                                        v339.m256i_i64[2] = v339.m256i_i64[1];
                                                                        v339.m256i_i32[6] = 1;
                                                                        v340 = (int)(SBYTE6(v339.m256i_u64[1]));
                                                                        v267 = v339.m256i_i64[1].length;
                                                                        if (v339.m256i_i32[6] >= v267) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        if (v339.m256i_i32[6] < 0) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v339.m256i_i64[1], v339.m256i_u32[6], 1, v340);
                                                                        v339.m256i_i64[2] = v339.m256i_i64[1];
                                                                        v339.m256i_i32[6] = 2;
                                                                        v340 = (int)(SBYTE5(v339.m256i_u64[1]));
                                                                        v269 = v339.m256i_i64[1].length;
                                                                        if (v339.m256i_i32[6] >= v269) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        if (v339.m256i_i32[6] < 0) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v339.m256i_i64[1], v339.m256i_u32[6], 1, v340);
                                                                        v339.m256i_i64[2] = v339.m256i_i64[1];
                                                                        v339.m256i_i32[6] = 3;
                                                                        v271 = (int)(v339.m256i_u64[1] >>> 32);
                                                                        v271 = SBYTE4(v339.m256i_u64[1]);
                                                                        v272 = v339.m256i_i64[1].length;
                                                                        if (v339.m256i_i32[6] >= v272) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        if (v339.m256i_i32[6] < 0) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v339.m256i_i64[1], v339.m256i_u32[6], 1, v271);
                                                                        v339.m256i_i64[2] = v339.m256i_i64[1];
                                                                        v339.m256i_i32[6] = 4;
                                                                        v274 = v339.m256i_u64[1] >> 24;
                                                                        v274 = SBYTE3(v339.m256i_u64[1]);
                                                                        v275 = v339.m256i_i64[1].length;
                                                                        if (v339.m256i_i32[6] >= v275) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        if (v339.m256i_i32[6] < 0) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v339.m256i_i64[1], v339.m256i_u32[6], 1, v274);
                                                                        v339.m256i_i64[2] = v339.m256i_i64[1];
                                                                        v339.m256i_i32[6] = 5;
                                                                        v277 = v339.m256i_u64[1] >> 16;
                                                                        v277 = SBYTE2(v339.m256i_u64[1]);
                                                                        v278 = v339.m256i_i64[1].length;
                                                                        if (v339.m256i_i32[6] >= v278) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        if (v339.m256i_i32[6] < 0) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v339.m256i_i64[1], v339.m256i_u32[6], 1, v277);
                                                                        v339.m256i_i64[2] = v339.m256i_i64[1];
                                                                        v339.m256i_i32[6] = 6;
                                                                        v280 = v339.m256i_u64[1] >> 8;
                                                                        v280 = SBYTE1(v339.m256i_u64[1]);
                                                                        v281 = v339.m256i_i64[1].length;
                                                                        if (v339.m256i_i32[6] >= v281) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        if (v339.m256i_i32[6] < 0) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v339.m256i_i64[1], v339.m256i_u32[6], 1, v280);
                                                                        v339.m256i_i64[2] = v339.m256i_i64[1];
                                                                        v339.m256i_i32[6] = 7;
                                                                        v340 = (int)(((int)(v339.m256i_u64[1] >>> 32)) >>> 32);
                                                                        v340 = (byte)v339.m256i_u64[1];
                                                                        v283 = v339.m256i_i64[1].length;
                                                                        if ((v339.m256i_i32[6] >= v283) || (v339.m256i_i32[6] < 0)) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v339.m256i_i64[1], v339.m256i_u32[6], 1, v340);
                                                                        v339.m256i_i64[1] = v337;
                                                                        v339.m256i_i64[2] = v339.m256i_i64[1];
                                                                        if (Cipher.class == 0) {
                                                                            break;
                                                                        }
                                                                        if (self.doFinal == 0) {
                                                                            break;
                                                                        }
                                                                        if (v339.m256i_i64[1] == 0) {
                                                                            // goto LABEL_339;
                                                                        }
                                                                        v339.m256i_i64[1] = v339.m256i_i64[1].doFinal(v339.m256i_u64[2]);
                                                                        if (NativeSupport.hasException()) {
                                                                            break;
                                                                        }
                                                                        v339.m256i_i32[4] = 0;
                                                                        if (v339.m256i_i64[1] == 0) {
                                                                            // goto LABEL_339;
                                                                        }
                                                                        v287 = v339.m256i_i64[1].length;
                                                                        if (v339.m256i_i32[4] >= v287) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        if (v339.m256i_i32[4] < 0) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        v288 = GetPrimitiveArrayCritical(v339.m256i_i64[1], 0);
                                                                        v339.m256i_i32[2] = *(v288 + v339.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v339.m256i_i64[1], v288, 2);
                                                                        v339.m256i_i64[1] = ((long)v339.m256i_u32[2]) << 56;
                                                                        v339.m256i_i64[2] = v339.m256i_i64[1];
                                                                        v339.m256i_i32[6] = 1;
                                                                        v289 = v339.m256i_i64[1].length;
                                                                        if (v339.m256i_i32[6] >= v289) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        if (v339.m256i_i32[6] < 0) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        v290 = GetPrimitiveArrayCritical(v339.m256i_i64[1], 0);
                                                                        v339.m256i_i32[4] = *(v290 + v339.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v339.m256i_i64[1], v290, 2);
                                                                        v339.m256i_i64[3] = 2;
                                                                        v339.m256i_i64[1] = ((long)v339.m256i_u8[16]) << 48;
                                                                        v339.m256i_i64[2] = v339.m256i_i64[1];
                                                                        v291 = v339.m256i_i64[1].length;
                                                                        if (v339.m256i_i32[6] >= v291) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        if (v339.m256i_i32[6] < 0) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        v292 = GetPrimitiveArrayCritical(v339.m256i_i64[1], 0);
                                                                        v339.m256i_i32[4] = *(v292 + v339.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v339.m256i_i64[1], v292, 2);
                                                                        v339.m256i_i64[3] = 3;
                                                                        v339.m256i_i64[1] = ((long)v339.m256i_u8[16]) << 40;
                                                                        v339.m256i_i64[2] = v339.m256i_i64[1];
                                                                        v293 = v339.m256i_i64[1].length;
                                                                        if (v339.m256i_i32[6] >= v293) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        if (v339.m256i_i32[6] < 0) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        v294 = GetPrimitiveArrayCritical(v339.m256i_i64[1], 0);
                                                                        v339.m256i_i32[4] = *(v294 + v339.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v339.m256i_i64[1], v294, 2);
                                                                        v339.m256i_i64[3] = 4;
                                                                        v339.m256i_i64[1] = ((long)v339.m256i_u8[16]) << 32;
                                                                        v339.m256i_i64[2] = v339.m256i_i64[1];
                                                                        v295 = v339.m256i_i64[1].length;
                                                                        if (v339.m256i_i32[6] >= v295) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        if (v339.m256i_i32[6] < 0) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        v296 = GetPrimitiveArrayCritical(v339.m256i_i64[1], 0);
                                                                        v339.m256i_i32[4] = *(v296 + v339.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v339.m256i_i64[1], v296, 2);
                                                                        v339.m256i_i64[3] = 5;
                                                                        v339.m256i_i64[1] = (int)(v339.m256i_i32[4] << 24);
                                                                        v339.m256i_i64[2] = v339.m256i_i64[1];
                                                                        v297 = v339.m256i_i64[1].length;
                                                                        if (v339.m256i_i32[6] >= v297) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        if (v339.m256i_i32[6] < 0) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        v298 = GetPrimitiveArrayCritical(v339.m256i_i64[1], 0);
                                                                        v339.m256i_i32[4] = *(v298 + v339.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v339.m256i_i64[1], v298, 2);
                                                                        v339.m256i_i64[3] = 6;
                                                                        v339.m256i_i64[1] = v339.m256i_u8[16] << 16;
                                                                        v339.m256i_i64[2] = v339.m256i_i64[1];
                                                                        v299 = v339.m256i_i64[1].length;
                                                                        if (v339.m256i_i32[6] >= v299) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        if (v339.m256i_i32[6] < 0) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        v300 = GetPrimitiveArrayCritical(v339.m256i_i64[1], 0);
                                                                        v339.m256i_i32[4] = *(v300 + v339.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v339.m256i_i64[1], v300, 2);
                                                                        v339.m256i_i64[3] = 7;
                                                                        v339.m256i_i64[1] = (int)(v339.m256i_i16[8] << 8);
                                                                        v339.m256i_i64[2] = v339.m256i_i64[1];
                                                                        v301 = v339.m256i_i64[1].length;
                                                                        if ((v339.m256i_i32[6] >= v301) || (v339.m256i_i32[6] < 0)) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        v302 = GetPrimitiveArrayCritical(v339.m256i_i64[1], 0);
                                                                        v339.m256i_i32[4] = *(v302 + v339.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v339.m256i_i64[1], v302, 2);
                                                                        v339.m256i_i64[3] = 255;
                                                                        v339.m256i_i64[1] = v339.m256i_u8[16];
                                                                        *(v339.m256i_u64[1]) = *v339.m256i_i8;
                                                                        v339.m256i_i64[0] = v339.m256i_i64[2];
                                                                        if (v343 < 0xFF) {
                                                                            v311 = v343 + 1;
        }
                                                                        if (v223 == 0) {
                                                                            // goto LABEL_339;
                                                                        }
                                                                        if ((((int)v338) >= v223.length) || (((int)v338) < 0)) {
                                                                            // goto LABEL_327;
                                                                        }
                                                                        SetLongArrayRegion(v223, (int)v338, 1, v339.m256i_i64[0]);
                                                                        v337 = v360;
                                                                        v338 = v337;
                                                                        if (((int)v360) >= v337) {
                                                                            r.e = v223;
                                                                            v329 = new ConcurrentHashMap();
                                                                            if (v329 != 0) {
                                                                                if (v329 == 0) {
                                                                                    // goto LABEL_339;
                                                                                }
                                                                                super.<init>();
                                                                                r.f = v329;
                                                                            }
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (0 == 255) {
                                                                        } else {
                                                                            v319 = 0 + 1;
                                                                        }
                                                                        v338 = v360;
                                                                        v320 = v360 + 8;
                                                                        v339.m256i_i32[0] = v360 + 8;
                                                                        v236 = v346 + 1;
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
                                        v338 = 32 + v130;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.charAt == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v121 == 0) {
                                            // goto LABEL_339;
                                        }
                                        v337 = v121.charAt(v338);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)v121) == 255) {
                                        } else {
                                            v156 = v121 + 1;
                                        }
                                        v128 = v337 + 1;
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_339:
            // label LABEL_340:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
