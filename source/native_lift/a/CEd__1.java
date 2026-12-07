package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CEd
public class CEd {

    private long V; // J
    private long C; // J
    private yn y; // La/yn;
    private boolean U; // Z
    private int u; // I
    private int Y; // I
    private int W; // I
    private int K; // I
    private int g; // I
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long e; // J
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] h; // [Ljava/lang/String;

    public CEd() {
        // non-native constructor; body in original jar
    }

     boolean l(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef36fe0710  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void F(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallObjectMethodA x1, CallStaticLongMethodA x4, CallStaticObjectMethodA x8, CallStaticVoidMethodA x10, CallVoidMethodA x2, ExceptionCheck x424, ExceptionClear x26, ExceptionOccurred x55, GetArrayLength x3, GetIntField x6, GetLongField x7, GetObjectArrayElement x1, GetObjectField x6, GetPrimitiveArrayCritical x2, GetStaticLongField x1, GetStaticObjectField x95, IsInstanceOf x19, IsSameObject x1, Ne
        return;
    }

     boolean n(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    private void Q(Object[] arg0) {
        // non-native method; body present in original jar bytecode
    }

     boolean L(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

     boolean r(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

     void k(Object[] arg0) {
        // non-native method; body present in original jar bytecode
    }

     void o(Object[] arg0) {
        // non-native method; body present in original jar bytecode
    }

     void x(Object[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef36ff8500  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void f(Object[] arg0) {
            byte v11;
            long v21;
            long v43;
            long v47;
            long v51;
            long v55;
            long v60;
            long v62;
            long v69;
            long v78;
            long v85;
            long v87;
            long v93;
            long v95;
            long v99;
            long v103;
            long v107;
            long v112;
            long v114;
            long v121;
            long v130;
            long v137;
            long v139;
            long v145;
            long v147;
            long v151;
            long v155;
            long v159;
            long v164;
            long v166;
            long v173;
            long v182;
            long v189;
            long v191;
            long v197;
            long v199;
            long v203;
            long v207;
            long v211;
            long v216;
            long v218;
            long v225;
            long v234;
            long v241;
            long v243;
            long v249;
            long v251;
            long v255;
            long v259;
            long v263;
            long v268;
            long v270;
            long v277;
            long v286;
            long v293;
            long v295;
            long v301;
            long v303;
            long v307;
            long v311;
            long v315;
            long v329;
            long v331;
            long v338;
            long v347;
            long v354;
            long v356;
            long v362;
            long v370;
            long v371;
            long v372;
            long v373;
            long v375;
            long v376;

        v373 = 2;
        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 2) {
            // goto LABEL_5;
        }
        v11 = arg0[2] instanceof Integer;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[2] == 0) {
            // goto LABEL_316;
        }
        v372 = arg0[2].intValue();
        v373 = 0;
        if (arg0 == 0) {
            // goto LABEL_316;
        }
        if ((((int)v373) >= arg0.length) || (((int)v373) < 0)) {
            // goto LABEL_320;
        }
        v372 = arg0[v373];
        if ((v372 instanceof Integer) == 0) {
            // label LABEL_321:
            // label LABEL_317:
            return;
        }
        if (v372 == 0) {
            // goto LABEL_316;
        }
        v372 = v372.intValue();
        v373 = 1;
        if (arg0 == 0) {
            // goto LABEL_316;
        }
        if ((((int)v373) >= arg0.length) || (((int)v373) < 0)) {
            // label LABEL_320:
            // goto LABEL_317;
        }
        v372 = arg0[v373];
        if ((v372 instanceof Integer) == 0) {
            // goto LABEL_321;
        }
        if (v372 == 0) {
            // label LABEL_316:
            // goto LABEL_317;
        }
        v372 = v372.intValue();
        v21 = (((long)v372) << 56) | (((long)((int)v372)) << 24);
        v373 = 40;
        v372 = v372 & 0xFFFFFF;
        v371 = v372 | v21;
        v375 = v371 ^ CEd.a;
        CJ8.Y(self.C);
        self.C = CEd.e;
        GLFW.glfwDestroyWindow(self.V);
        self.V = CEd.e;
        self.y = 0;
        v372 = 26332;
        v376 = v375 ^ 0x31CE85FA5849EABE;
        v373 = v375 ^ 0x31CE85FA5849EABE;
        if (((int)(NativeSupport.raw(91801, v370))) == 0) {
            v329 = Object.lookup();
            return;
            v331 = new Class[3];
            v331[0] = MethodHandles.Lookup.class;
            v331[1] = String.class;
            v331[2] = MethodType.class;
            v338 = MethodType.methodType();
            return;
            v329.findStatic();
            v347 = new Class[2];
            v347[0] = Integer.TYPE;
            v347[1] = Long.TYPE;
            v354 = MethodType.methodType();
            v356 = new Object[3];
            v356[0] = v329;
            v356[1] = "k";
            v356[2] = v354;
            v370 = InternalUtil.invokeMethodHandle();
            v370 = InternalUtil.spreadOf();
            v362 = NewGlobalRef(v370);
            v370 = sub_46EF4360ED20(env, 91801, v362);
        }
        v43 = new Object[2];
        v47 = Integer.valueOf();
        v43[0] = v47;
        v51 = Long.valueOf();
        v43[1] = v51;
        v55 = InternalUtil.invokeSpread();
        v372 = v55.intValue();
        self.U = (int)v372;
        v372 = 26332;
        if (((int)(NativeSupport.raw(91803, v370))) == 0) {
            v60 = Object.lookup();
            return;
            v62 = new Class[3];
            v62[0] = MethodHandles.Lookup.class;
            v62[1] = String.class;
            v62[2] = MethodType.class;
            v69 = MethodType.methodType();
            return;
            v60.findStatic();
            v78 = new Class[2];
            v78[0] = Integer.TYPE;
            v78[1] = Long.TYPE;
            v85 = MethodType.methodType();
            v87 = new Object[3];
            v87[0] = v60;
            v87[1] = "k";
            v87[2] = v85;
            v370 = InternalUtil.invokeMethodHandle();
            v370 = InternalUtil.spreadOf();
            v93 = NewGlobalRef(v370);
            v370 = sub_46EF4360ED20(env, 91803, v93);
        }
        v95 = new Object[2];
        v99 = Integer.valueOf();
        v95[0] = v99;
        v103 = Long.valueOf();
        v95[1] = v103;
        v107 = InternalUtil.invokeSpread();
        v372 = v107.intValue();
        self.u = (int)v372;
        v372 = 26332;
        if (((int)(NativeSupport.raw(91804, v370))) == 0) {
            v112 = Object.lookup();
            return;
            v114 = new Class[3];
            v114[0] = MethodHandles.Lookup.class;
            v114[1] = String.class;
            v114[2] = MethodType.class;
            v121 = MethodType.methodType();
            return;
            v112.findStatic();
            v130 = new Class[2];
            v130[0] = Integer.TYPE;
            v130[1] = Long.TYPE;
            v137 = MethodType.methodType();
            v139 = new Object[3];
            v139[0] = v112;
            v139[1] = "k";
            v139[2] = v137;
            v370 = InternalUtil.invokeMethodHandle();
            v370 = InternalUtil.spreadOf();
            v145 = NewGlobalRef(v370);
            v370 = sub_46EF4360ED20(env, 91804, v145);
        }
        v147 = new Object[2];
        v151 = Integer.valueOf();
        v147[0] = v151;
        v155 = Long.valueOf();
        v147[1] = v155;
        v159 = InternalUtil.invokeSpread();
        v372 = v159.intValue();
        self.Y = (int)v372;
        v372 = 26332;
        if (((int)(NativeSupport.raw(91805, v370))) == 0) {
            v164 = Object.lookup();
            return;
            v166 = new Class[3];
            v166[0] = MethodHandles.Lookup.class;
            v166[1] = String.class;
            v166[2] = MethodType.class;
            v173 = MethodType.methodType();
            return;
            v164.findStatic();
            v182 = new Class[2];
            v182[0] = Integer.TYPE;
            v182[1] = Long.TYPE;
            v189 = MethodType.methodType();
            v191 = new Object[3];
            v191[0] = v164;
            v191[1] = "k";
            v191[2] = v189;
            v370 = InternalUtil.invokeMethodHandle();
            v370 = InternalUtil.spreadOf();
            v197 = NewGlobalRef(v370);
            v370 = sub_46EF4360ED20(env, 91805, v197);
        }
        v199 = new Object[2];
        v203 = Integer.valueOf();
        v199[0] = v203;
        v207 = Long.valueOf();
        v199[1] = v207;
        v211 = InternalUtil.invokeSpread();
        v372 = v211.intValue();
        self.W = (int)v372;
        v372 = 26332;
        if (((int)(NativeSupport.raw(91806, v370))) == 0) {
            v216 = Object.lookup();
            return;
            v218 = new Class[3];
            v218[0] = MethodHandles.Lookup.class;
            v218[1] = String.class;
            v218[2] = MethodType.class;
            v225 = MethodType.methodType();
            return;
            v216.findStatic();
            v234 = new Class[2];
            v234[0] = Integer.TYPE;
            v234[1] = Long.TYPE;
            v241 = MethodType.methodType();
            v243 = new Object[3];
            v243[0] = v216;
            v243[1] = "k";
            v243[2] = v241;
            v370 = InternalUtil.invokeMethodHandle();
            v370 = InternalUtil.spreadOf();
            v249 = NewGlobalRef(v370);
            v370 = sub_46EF4360ED20(env, 91806, v249);
        }
        v251 = new Object[2];
        v255 = Integer.valueOf();
        v251[0] = v255;
        v259 = Long.valueOf();
        v251[1] = v259;
        v263 = InternalUtil.invokeSpread();
        v372 = v263.intValue();
        self.K = (int)v372;
        v372 = 26332;
        if (((int)(NativeSupport.raw(91807, v370))) == 0) {
            v268 = Object.lookup();
            return;
            v270 = new Class[3];
            v270[0] = MethodHandles.Lookup.class;
            v270[1] = String.class;
            v270[2] = MethodType.class;
            v277 = MethodType.methodType();
            return;
            v268.findStatic();
            v286 = new Class[2];
            v286[0] = Integer.TYPE;
            v286[1] = Long.TYPE;
            v293 = MethodType.methodType();
            v295 = new Object[3];
            v295[0] = v268;
            v295[1] = "k";
            v295[2] = v293;
            v370 = InternalUtil.invokeMethodHandle();
            v370 = InternalUtil.spreadOf();
            v301 = NewGlobalRef(v370);
            v370 = sub_46EF4360ED20(env, 91807, v301);
        }
        v303 = new Object[2];
        v307 = Integer.valueOf();
        v303[0] = v307;
        v311 = Long.valueOf();
        v303[1] = v311;
        v315 = InternalUtil.invokeSpread();
        v372 = v315.intValue();
        self.g = (int)v372;
    }

     void B(Object[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef36ffcc10  (([Ljava/lang/Object;)La/yn;)
    // lift confidence: low
    private yn X(Object[] arg0) {
            byte v7;
            long v14;
            long v15;
            long v21;
            long v22;
            long v26;
            long v28;
            long v30;
            long v35;
            long v37;
            long v44;
            long v46;
            long v50;
            long v54;
            long v56;
            long v59;
            long v61;
            long v67;
            long v70;
            long v76;
            long v77;
            long v81;
            long v85;
            long v91;
            long v92;
            long v96;
            long v99;
            long v105;
            long v106;
            long v110;
            byte v112;
            long v114;
            long v116;
            long v123;
            long v128;
            long v133;
            long v137;
            long v139;
            long v145;
            long v147;
            long v149;
            long v156;
            long v161;
            long v166;
            long v170;
            long v172;
            long v178;
            long v180;
            long v182;
            long v189;
            long v194;
            long v199;
            long v202;
            long v204;
            long v210;
            long v213;
            long v215;
            long v221;
            long v222;
            long v226;
            long v227;
            long v232;
            long v234;
            long v241;
            long v246;
            long v249;
            long v257;
            long v259;
            long v265;
            byte v266;
            long v269;
            long v276;
            long v280;
            long v283;
            long v285;
            long v287;
            long v291;
            long v292;

        if (arg0 == 0) {
            // goto LABEL_190;
        }
        if (arg0.length <= 0) {
            // goto LABEL_191;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_191;
        }
        if (arg0[0] == 0) {
            // label LABEL_190:
            // label LABEL_191:
            return null;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(91687, v291))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_29;
            }
            if (lookup == 0) {
                // goto LABEL_29;
            }
            v35 = Object.lookup();
            // goto LABEL_29;
            v14 = env;
            if (Class.class == 0) {
                // goto LABEL_175;
            }
            v37 = NativeSupport.raw(a1, 3, Class.class, 0);
            v14 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_175;
            }
            NativeSupport.raw(a1, v37, 0, MethodHandles.Lookup.class);
            v14 = env;
            if (String.class == 0) {
                // goto LABEL_175;
            }
            NativeSupport.raw(a1, v37, 1, String.class);
            v14 = env;
            if (MethodType.class == 0) {
                // goto LABEL_175;
            }
            NativeSupport.raw(a1, v37, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_29;
            }
            v44 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_29;
            }
            // goto LABEL_29;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_29;
            }
            v46 = env;
            if (self.findStatic == 0) {
                // goto LABEL_234;
            }
            v280 = NativeSupport.raw(a1, aBxes);
            v292 = v35.findStatic();
            // goto LABEL_29;
            v14 = env;
            if (Class.class == 0) {
                // goto LABEL_175;
            }
            v50 = NativeSupport.raw(a1, 2, Class.class, 0, v280, v44);
            if (Long.class == 0) {
                // goto LABEL_29;
            }
            v54 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_91;
            }
            v56 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v50[0] = v56;
            v50[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_29;
            }
            v59 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_29;
            }
            v14 = env;
            if (Object.class == 0) {
                // goto LABEL_175;
            }
            v61 = NativeSupport.raw(a1, 3, Object.class, 0, v50);
            v61[0] = v35;
            v61[1] = "\u00c1";
            v61[2] = v59;
            if (InternalUtil.class == 0) {
                // goto LABEL_29;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_29;
            }
            v291 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_29;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_29;
            }
            v291 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_29;
            }
            v67 = NewGlobalRef(v291);
            v291 = sub_46EF4360ED20(a1, 91687, v67);
        }
        v14 = env;
        if (Object.class == 0) {
            // goto LABEL_175;
        }
        v15 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_29;
        }
        if (Long.class == 0) {
            // goto LABEL_29;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_29;
        }
        v21 = Long.valueOf();
        v15[0] = v21;
        if (NativeSupport.hasException()) {
            // goto LABEL_29;
        }
        v22 = Long.valueOf();
        v15[1] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_29;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_29;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_29;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_29;
        }
        v26 = InternalUtil.invokeSpread();
        v28 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_23:
            v30 = NativeSupport.raw(a1);
            // goto LABEL_176;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_29;
        }
        if (((int)(NativeSupport.raw(91688, v291))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_29;
            }
            if (lookup == 0) {
                // goto LABEL_29;
            }
            v114 = Object.lookup();
            // goto LABEL_29;
            v14 = env;
            if (Class.class == 0) {
                // goto LABEL_175;
            }
            v116 = NativeSupport.raw(a1, 3, Class.class, 0);
            v14 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_175;
            }
            NativeSupport.raw(a1, v116, 0, MethodHandles.Lookup.class);
            v14 = env;
            if (String.class == 0) {
                // goto LABEL_175;
            }
            NativeSupport.raw(a1, v116, 1, String.class);
            v14 = env;
            if (MethodType.class == 0) {
                // goto LABEL_175;
            }
            NativeSupport.raw(a1, v116, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_29;
            }
            v123 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_29;
            }
            // goto LABEL_29;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_29;
            }
            v46 = env;
            if (self.findStatic == 0) {
                // goto LABEL_234;
            }
            v283 = NativeSupport.raw(a1, aBxes);
            v114.findStatic();
            // goto LABEL_29;
            v14 = env;
            if (Class.class == 0) {
                // goto LABEL_175;
            }
            v128 = NativeSupport.raw(a1, 3, Class.class, 0, v283, v123);
            v14 = env;
            if (Object.class == 0) {
                // goto LABEL_175;
            }
            NativeSupport.raw(a1, v128, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_29;
            }
            v54 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_91;
            }
            v133 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v128[1] = v133;
            v128[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_29;
            }
            v137 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_29;
            }
            v14 = env;
            if (Object.class == 0) {
                // goto LABEL_175;
            }
            v139 = NativeSupport.raw(a1, 3, Object.class, 0, v128);
            v139[0] = v114;
            v139[1] = "\u00e4";
            v139[2] = v137;
            if (InternalUtil.class == 0) {
                // goto LABEL_29;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_29;
            }
            v291 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_29;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_29;
            }
            v291 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_29;
            }
            v145 = NewGlobalRef(v291);
            v291 = sub_46EF4360ED20(a1, 91688, v145);
        }
        v14 = env;
        if (Object.class == 0) {
            // goto LABEL_175;
        }
        v70 = NativeSupport.raw(a1, 3, Object.class, 0, v15);
        v70[0] = v26;
        if (Long.class == 0) {
            // goto LABEL_29;
        }
        if (Long.class == 0) {
            // goto LABEL_29;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_29;
        }
        v76 = Long.valueOf();
        v70[1] = v76;
        if (NativeSupport.hasException()) {
            // goto LABEL_29;
        }
        v77 = Long.valueOf();
        v70[2] = v77;
        if (NativeSupport.hasException()) {
            // goto LABEL_29;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_29;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_29;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_29;
        }
        v81 = InternalUtil.invokeSpread();
        v28 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_29;
        }
        if (((int)(NativeSupport.raw(91693, v291))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_29;
            }
            if (lookup == 0) {
                // goto LABEL_29;
            }
            v147 = Object.lookup();
            // goto LABEL_29;
            v14 = env;
            if (Class.class == 0) {
                // goto LABEL_175;
            }
            v149 = NativeSupport.raw(a1, 3, Class.class, 0);
            v14 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_175;
            }
            NativeSupport.raw(a1, v149, 0, MethodHandles.Lookup.class);
            v14 = env;
            if (String.class == 0) {
                // goto LABEL_175;
            }
            NativeSupport.raw(a1, v149, 1, String.class);
            v14 = env;
            if (MethodType.class == 0) {
                // goto LABEL_175;
            }
            NativeSupport.raw(a1, v149, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_29;
            }
            v156 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_29;
            }
            // goto LABEL_29;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_29;
            }
            v46 = env;
            if (self.findStatic == 0) {
                // goto LABEL_234;
            }
            v285 = NativeSupport.raw(a1, aBxes);
            v147.findStatic();
            // goto LABEL_29;
            v14 = env;
            if (Class.class == 0) {
                // goto LABEL_175;
            }
            v161 = NativeSupport.raw(a1, 3, Class.class, 0, v285, v156);
            v14 = env;
            if (Object.class == 0) {
                // goto LABEL_175;
            }
            NativeSupport.raw(a1, v161, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_29;
            }
            v54 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_91;
            }
            v166 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v161[1] = v166;
            v161[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_29;
            }
            v170 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_29;
            }
            v14 = env;
            if (Object.class == 0) {
                // goto LABEL_175;
            }
            v172 = NativeSupport.raw(a1, 3, Object.class, 0, v161);
            v172[0] = v147;
            v172[1] = "\u00e4";
            v172[2] = v170;
            if (InternalUtil.class == 0) {
                // goto LABEL_29;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_29;
            }
            v291 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_29;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_29;
            }
            v291 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_29;
            }
            v178 = NewGlobalRef(v291);
            v291 = sub_46EF4360ED20(a1, 91693, v178);
        }
        v14 = env;
        if (Object.class == 0) {
            // goto LABEL_175;
        }
        v85 = NativeSupport.raw(a1, 3, Object.class, 0, v70);
        v85[0] = v81;
        if (Long.class == 0) {
            // goto LABEL_29;
        }
        if (Long.class == 0) {
            // goto LABEL_29;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_29;
        }
        v91 = Long.valueOf();
        v85[1] = v91;
        if (NativeSupport.hasException()) {
            // goto LABEL_29;
        }
        v92 = Long.valueOf();
        v85[2] = v92;
        if (NativeSupport.hasException()) {
            // goto LABEL_29;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_29;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_29;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_29;
        }
        v96 = InternalUtil.invokeSpread();
        v28 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_29;
        }
        if (((int)(NativeSupport.raw(91697, v291))) != 0) {
            // goto LABEL_80;
        }
        if (Object.class == 0) {
            // goto LABEL_29;
        }
        if (lookup == 0) {
            // goto LABEL_29;
        }
        v180 = Object.lookup();
        // goto LABEL_29;
        v14 = env;
        if (Class.class == 0) {
            // goto LABEL_175;
        }
        v182 = NativeSupport.raw(a1, 3, Class.class, 0);
        v14 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_175;
        }
        NativeSupport.raw(a1, v182, 0, MethodHandles.Lookup.class);
        v14 = env;
        if (String.class == 0) {
            // goto LABEL_175;
        }
        NativeSupport.raw(a1, v182, 1, String.class);
        v14 = env;
        if (MethodType.class == 0) {
            // goto LABEL_175;
        }
        NativeSupport.raw(a1, v182, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_29;
        }
        v189 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_29;
        }
        // goto LABEL_29;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_29;
        }
        v46 = env;
        v287 = NativeSupport.raw(a1, aBxes);
        v292 = v180.findStatic();
        // goto LABEL_29;
        v14 = env;
        if (Class.class == 0) {
            // goto LABEL_175;
        }
        v194 = NativeSupport.raw(a1, 2, Class.class, 0, v287, v189);
        if (Long.class == 0) {
            // goto LABEL_29;
        }
        v54 = env;
        v199 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v194[0] = v199;
        v194[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_29;
        }
        v202 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_29;
        }
        v14 = env;
        if (Object.class == 0) {
            // goto LABEL_175;
        }
        v204 = NativeSupport.raw(a1, 3, Object.class, 0, v194);
        v204[0] = v180;
        v204[1] = "\u00c1";
        v204[2] = v202;
        if (InternalUtil.class == 0) {
            // goto LABEL_29;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_29;
        }
        v291 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_29;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_29;
        }
        v291 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_29;
        }
        v210 = NewGlobalRef(v291);
        v291 = sub_46EF4360ED20(a1, 91697, v210);
        // label LABEL_80:
        v14 = env;
        v99 = NativeSupport.raw(a1, 2, Object.class, 0, v85);
        v105 = Long.valueOf();
        v99[0] = v105;
        v106 = Long.valueOf();
        v99[1] = v106;
        v110 = InternalUtil.invokeSpread();
        v28 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        v112 = NativeSupport.raw(a1);
        v54 = env;
        if (v112 != 0) {
            // goto LABEL_91;
        }
        v266 = NativeSupport.raw(a1, v96, v110);
        if (v266 == 0) {
            v276 = new y9();
            if (v276 != 0) {
                super.<init>();
            }
            return null;
        }
        v46 = env;
        v269 = NativeSupport.raw(a1, ye.class);
        if (v269 != 0) {
            super.<init>();
            return null;
        }
        // goto LABEL_29;
        // goto LABEL_234;
        // label LABEL_29:
        v30 = NativeSupport.exceptionOccurred();
        // goto LABEL_176;
        // label LABEL_175:
        v30 = NativeSupport.raw(a1);
        // goto LABEL_176;
        // label LABEL_91:
        v30 = NativeSupport.raw(a1);
        // goto LABEL_176;
        // label LABEL_234:
        v30 = NativeSupport.raw(a1);
        // label LABEL_176:
        v213 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_195;
        }
        if ((NativeSupport.raw(a1, v30, Pl.class)) == 0) {
            // label LABEL_195:
            v227 = env;
            // goto LABEL_196;
        }
        if (((int)(NativeSupport.raw(91703, v291))) == 0) {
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
            v249 = env;
            NativeSupport.raw(a1, v246, 0, Object.class);
            v246[1] = Long.TYPE;
            v246[2] = Long.TYPE;
            v257 = MethodType.methodType();
            v259 = new Object[3];
            v259[0] = v232;
            v259[1] = "\u00f2";
            v259[2] = v257;
            v291 = InternalUtil.invokeMethodHandle();
            v291 = InternalUtil.spreadOf();
            v265 = NewGlobalRef(v291);
            v291 = sub_46EF4360ED20(a1, 91703, v265);
        }
        v215 = new Object[3];
        v215[0] = v30;
        v221 = Long.valueOf();
        v215[1] = v221;
        v222 = Long.valueOf();
        v215[2] = v222;
        v226 = InternalUtil.invokeSpread();
        if (v226 != 0) {
            v227 = env;
            // label LABEL_196:
            NativeSupport.raw(a1, v226);
            return null;
        }
        // goto LABEL_190;
    }

    private int x(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    private int Q(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    private boolean E(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    private void b(Object[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    private long S(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return 0L;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef36fffb70  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef36fffb80  ((IJ)I)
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
            Object[] v191 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x5100;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (CEd.c == 0) {
            // goto LABEL_206;
        }
        v158 = CEd.c.get(v9);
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
        if (CEd.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= CEd.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(CEd.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(CEd.b, v40, 2);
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
        if (CEd.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = CEd.d.get(v158);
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
            if (((int)(NativeSupport.raw(91720, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 91720, v119);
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
            if (((int)(NativeSupport.raw(91721, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 91721, v125);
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
                        if (((int)(NativeSupport.raw(91722, v181))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x450043002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 91722, v155);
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
            if (CEd.class == 0) {
                // goto LABEL_185;
            }
            if (CEd.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (CEd.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, CEd.class, CEd.d);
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
        if (CEd.c == 0) {
            // goto LABEL_206;
        }
        v158 = CEd.c.putIfAbsent(v9);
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

    // native EA: 0x46ef37001e70  ((IJIIJ)I)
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

    // native EA: 0x46ef37001f40  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = CEd.a(v73);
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

    // native EA: 0x46ef37002b40  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (CEd.class == 0) {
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
        if (((int)(NativeSupport.raw(91723, v100))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(&0x450043002F0061);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 91723, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(91724, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 91724, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(91725, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 91725, v86);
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

    // native EA: 0x46ef37003db0  ((JJ)I)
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
        if (CEd.class == 0) {
            // goto LABEL_138;
        }
        if (CEd.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CEd.h == 0) {
            // goto LABEL_135;
        }
        if (v6 >= CEd.h.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (CEd.h[0] != 0) {
            // goto LABEL_7;
        }
        if (CEd.class == 0) {
            // goto LABEL_138;
        }
        if (CEd.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CEd.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= CEd.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((CEd.f[0] != 0) && ((CEd.f[0] instanceof String) != 0)) {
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
                    v62 = ((-18) + ((v5 >> 35) & 0x7F)) + ((((-18) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = CEd.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (CEd.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = CEd.f[0].toCharArray();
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
                        if (CEd.class == 0) {
                            break;
                        }
                        if (CEd.h == 0) {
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
                        if (CEd.h == 0) {
                            // goto LABEL_135;
                        }
                        CEd.h[(int)v6] = v50;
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

    // native EA: 0x46ef37004c70  (()V)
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
            Object[] v388 = new Object[4];
            Object[] v391 = new Object[4];
            Object[] v394 = new Object[4];
            Object[] v397 = new Object[4];
            Object[] v400 = new Object[4];
            Object[] v403 = new Object[4];
            Object[] v406 = new Object[4];
            Object[] v409 = new Object[4];
            Object[] v412 = new Object[4];
            Object[] v415 = new Object[3];
            Object[] v417 = new Object[3];
            Object[] v419 = new Object[4];
            Object[] v421 = new Object[4];
            Object[] v423 = new Object[4];
            Object[] v425 = new Object[5];
            Object[] v428 = new Object[5];
            Object[] v431 = new Object[5];
            Object[] v434 = new Object[5];
            Object[] v437 = new Object[5];
            Object[] v440 = new Object[5];
            Object[] v443 = new Object[5];
            Object[] v446 = new Object[5];
            Object[] v449 = new Object[5];
            Object[] v452 = new Object[6];
            Object[] v454 = new Object[5];
            Object[] v456 = new Object[8];
            Object[] v459 = new Object[8];
            Object[] v462 = new Object[8];
            Object[] v465 = new Object[8];
            Object[] v468 = new Object[8];
            Object[] v471 = new Object[8];
            Object[] v474 = new Object[8];
            Object[] v477 = new Object[8];
            Object[] v480 = new Object[8];
            Object[] v483 = new Object[8];
            Object[] v486 = new Object[4];
            Object[] v487 = new Object[4];
            Object[] v488 = new Object[7];
            Object[] v490 = new Object[9];
            Object[] v492 = new Object[8];
            Object[] v494 = new Object[8];
            Object[] v496 = new Object[8];
            Object[] v498 = new Object[6];
            Object[] v499 = new Object[6];
            Object[] v500 = new Object[6];
            Object[] v501 = new Object[11];
            Object[] v503 = new Object[5];
            Object[] v510 = new Object[16];

        if (((int)(NativeSupport.raw(91726, v319))) != 0) {
            if (CEd.f != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x43002B0068006E);
            v319 = v38.intern();
            v40 = NewGlobalRef(v319);
            v319 = sub_46EF4360ED20(env, 91726, v40);
            if (CEd.f != 0) {
                // label LABEL_7:
                CEd.f[0] = v319;
                if (((int)(NativeSupport.raw(91727, v318))) != 0) {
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
                    v42 = NativeSupport.newString(stack);
                    v318 = v42.intern();
                    v44 = NewGlobalRef(v318);
                    v318 = sub_46EF4360ED20(env, 91727, v44);
                }
                CEd.f[1] = v318;
                CEd.f[2] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(91728, v317))) != 0) {
                    if (CEd.h != 0) {
                        // goto LABEL_20;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v45 = NativeSupport.newString(stack);
                    v317 = v45.intern();
                    v47 = NewGlobalRef(v317);
                    v317 = sub_46EF4360ED20(env, 91728, v47);
                    if (CEd.h != 0) {
                        // label LABEL_20:
                        CEd.h[2] = v317;
                        if (((int)(NativeSupport.raw(91729, v316))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v48 = NativeSupport.newString(&0x42000C00680017);
                            v316 = v48.intern();
                            v50 = NewGlobalRef(v316);
                            v316 = sub_46EF4360ED20(env, 91729, v50);
                        }
                        CEd.f[3] = v316;
                        if (((int)(NativeSupport.raw(91730, v315))) != 0) {
                        } else {
                            __rdtsc();
                            v51 = NativeSupport.newString(&0x2100190005004A);
                            v315 = v51.intern();
                            v53 = NewGlobalRef(v315);
                            v315 = sub_46EF4360ED20(env, 91730, v53);
                        }
                        CEd.f[4] = v315;
                        if (((int)(NativeSupport.raw(91731, v314))) != 0) {
                        } else {
                            __rdtsc();
                            v54 = NativeSupport.newString(&0x3A006D005B0075);
                            v314 = v54.intern();
                            v56 = NewGlobalRef(v314);
                            v314 = sub_46EF4360ED20(env, 91731, v56);
                        }
                        CEd.f[5] = v314;
                        if (((int)(NativeSupport.raw(91732, v313))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v57 = NativeSupport.newString(stack);
                            v313 = v57.intern();
                            v59 = NewGlobalRef(v313);
                            v313 = sub_46EF4360ED20(env, 91732, v59);
                        }
                        CEd.f[6] = v313;
                        CEd.f[7] = Void.TYPE;
                        if (((int)(NativeSupport.raw(91733, v312))) != 0) {
                            if (CEd.h != 0) {
                                // goto LABEL_42;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v60 = NativeSupport.newString(stack);
                            v312 = v60.intern();
                            v62 = NewGlobalRef(v312);
                            v312 = sub_46EF4360ED20(env, 91733, v62);
                            if (CEd.h != 0) {
                                // label LABEL_42:
                                CEd.h[7] = v312;
                                if (((int)(NativeSupport.raw(91734, v311))) != 0) {
                                } else {
                                    __rdtsc();
                                    v63 = NativeSupport.newString(&0x51007600390042);
                                    v311 = v63.intern();
                                    v65 = NewGlobalRef(v311);
                                    v311 = sub_46EF4360ED20(env, 91734, v65);
                                }
                                CEd.f[8] = v311;
                                if (((int)(NativeSupport.raw(91735, v310))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v66 = NativeSupport.newString(stack);
                                    v310 = v66.intern();
                                    v68 = NewGlobalRef(v310);
                                    v310 = sub_46EF4360ED20(env, 91735, v68);
                                }
                                CEd.f[9] = v310;
                                CEd.f[10] = Integer.TYPE;
                                if (((int)(NativeSupport.raw(91736, v309))) != 0) {
                                    if (CEd.h != 0) {
                                        // label LABEL_58:
                                        CEd.h[10] = v309;
                                        if (((int)(NativeSupport.raw(91737, v308))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v72 = NativeSupport.newString(&0x71001B00650026);
                                            v308 = v72.intern();
                                            v74 = NewGlobalRef(v308);
                                            v308 = sub_46EF4360ED20(env, 91737, v74);
                                        }
                                        CEd.f[11] = v308;
                                        if (((int)(NativeSupport.raw(91738, v307))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v76 = NativeSupport.newString(stack);
                                            v307 = v76.intern();
                                            v78 = NewGlobalRef(v307);
                                            v307 = sub_46EF4360ED20(env, 91738, v78);
                                        }
                                        CEd.f[12] = v307;
                                        if (((int)(NativeSupport.raw(91739, v306))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v80 = NativeSupport.newString(stack);
                                            v306 = v80.intern();
                                            v82 = NewGlobalRef(v306);
                                            v306 = sub_46EF4360ED20(env, 91739, v82);
                                        }
                                        CEd.f[13] = v306;
                                        if (((int)(NativeSupport.raw(91740, v305))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v84 = NativeSupport.newString(stack);
                                            v305 = v84.intern();
                                            v86 = NewGlobalRef(v305);
                                            v305 = sub_46EF4360ED20(env, 91740, v86);
                                        }
                                        CEd.f[14] = v305;
                                        CEd.f[15] = Long.TYPE;
                                        if (((int)(NativeSupport.raw(91741, v304))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v95 = NativeSupport.newString(stack);
                                            v304 = v95.intern();
                                            v97 = NewGlobalRef(v304);
                                            v304 = sub_46EF4360ED20(env, 91741, v97);
                                        }
                                        if (CEd.h != 0) {
                                            CEd.h[15] = v304;
                                            if (((int)(NativeSupport.raw(91742, v303))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v99 = NativeSupport.newString(stack);
                                                v303 = v99.intern();
                                                v101 = NewGlobalRef(v303);
                                                v303 = sub_46EF4360ED20(env, 91742, v101);
                                            }
                                            CEd.f[16] = v303;
                                            if (((int)(NativeSupport.raw(91743, v302))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v103 = NativeSupport.newString(stack);
                                                v302 = v103.intern();
                                                v105 = NewGlobalRef(v302);
                                                v302 = sub_46EF4360ED20(env, 91743, v105);
                                            }
                                            CEd.f[17] = v302;
                                            if (((int)(NativeSupport.raw(91744, v301))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v107 = NativeSupport.newString(stack);
                                                v301 = v107.intern();
                                                v109 = NewGlobalRef(v301);
                                                v301 = sub_46EF4360ED20(env, 91744, v109);
                                            }
                                            CEd.f[18] = v301;
                                            if (((int)(NativeSupport.raw(91745, v300))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v111 = NativeSupport.newString(stack);
                                                v300 = v111.intern();
                                                v113 = NewGlobalRef(v300);
                                                v300 = sub_46EF4360ED20(env, 91745, v113);
                                            }
                                            CEd.f[19] = v300;
                                            if (((int)(NativeSupport.raw(91746, v299))) != 0) {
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
                                                v115 = NativeSupport.newString(stack);
                                                v299 = v115.intern();
                                                v117 = NewGlobalRef(v299);
                                                v299 = sub_46EF4360ED20(env, 91746, v117);
                                            }
                                            CEd.f[20] = v299;
                                            if (((int)(NativeSupport.raw(91747, v298))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v119 = NativeSupport.newString(stack);
                                                v298 = v119.intern();
                                                v121 = NewGlobalRef(v298);
                                                v298 = sub_46EF4360ED20(env, 91747, v121);
                                            }
                                            CEd.f[21] = v298;
                                            if (((int)(NativeSupport.raw(91748, v297))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v123 = NativeSupport.newString(stack);
                                                v297 = v123.intern();
                                                v125 = NewGlobalRef(v297);
                                                v297 = sub_46EF4360ED20(env, 91748, v125);
                                            }
                                            CEd.f[22] = v297;
                                            if (((int)(NativeSupport.raw(91749, v296))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v127 = NativeSupport.newString(stack);
                                                v296 = v127.intern();
                                                v129 = NewGlobalRef(v296);
                                                v296 = sub_46EF4360ED20(env, 91749, v129);
                                            }
                                            CEd.f[23] = v296;
                                            if (((int)(NativeSupport.raw(91750, v295))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v131 = NativeSupport.newString(stack);
                                                v295 = v131.intern();
                                                v133 = NewGlobalRef(v295);
                                                v295 = sub_46EF4360ED20(env, 91750, v133);
                                            }
                                            CEd.f[24] = v295;
                                            if (((int)(NativeSupport.raw(91751, v294))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v135 = NativeSupport.newString(&0x2C006100050044);
                                                v294 = v135.intern();
                                                v137 = NewGlobalRef(v294);
                                                v294 = sub_46EF4360ED20(env, 91751, v137);
                                            }
                                            CEd.f[25] = v294;
                                            if (((int)(NativeSupport.raw(91752, v293))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v139 = NativeSupport.newString(&0x6500010030005C);
                                                v293 = v139.intern();
                                                v141 = NewGlobalRef(v293);
                                                v293 = sub_46EF4360ED20(env, 91752, v141);
                                            }
                                            CEd.f[26] = v293;
                                            if (((int)(NativeSupport.raw(91753, v292))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v143 = NativeSupport.newString(&0x8005200780060);
                                                v292 = v143.intern();
                                                v145 = NewGlobalRef(v292);
                                                v292 = sub_46EF4360ED20(env, 91753, v145);
                                            }
                                            CEd.f[27] = v292;
                                            if (((int)(NativeSupport.raw(91754, v291))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v147 = NativeSupport.newString(stack);
                                                v291 = v147.intern();
                                                v149 = NewGlobalRef(v291);
                                                v291 = sub_46EF4360ED20(env, 91754, v149);
                                            }
                                            CEd.f[28] = v291;
                                            if (((int)(NativeSupport.raw(91755, v290))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v151 = NativeSupport.newString(stack);
                                                v290 = v151.intern();
                                                v153 = NewGlobalRef(v290);
                                                v290 = sub_46EF4360ED20(env, 91755, v153);
                                            }
                                            CEd.f[29] = v290;
                                            if (((int)(NativeSupport.raw(91756, v289))) != 0) {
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
                                                v155 = NativeSupport.newString(stack);
                                                v289 = v155.intern();
                                                v157 = NewGlobalRef(v289);
                                                v289 = sub_46EF4360ED20(env, 91756, v157);
                                            }
                                            CEd.f[30] = v289;
                                            if (((int)(NativeSupport.raw(91757, v288))) != 0) {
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
                                                v159 = NativeSupport.newString(stack);
                                                v288 = v159.intern();
                                                v161 = NewGlobalRef(v288);
                                                v288 = sub_46EF4360ED20(env, 91757, v161);
                                            }
                                            CEd.f[31] = v288;
                                            if (((int)(NativeSupport.raw(91758, v287))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v163 = NativeSupport.newString(stack);
                                                v287 = v163.intern();
                                                v165 = NewGlobalRef(v287);
                                                v287 = sub_46EF4360ED20(env, 91758, v165);
                                            }
                                            CEd.f[32] = v287;
                                            if (((int)(NativeSupport.raw(91759, v286))) != 0) {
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
                                                v286 = sub_46EF4360ED20(env, 91759, v169);
                                            }
                                            CEd.f[33] = v286;
                                            if (((int)(NativeSupport.raw(91760, v285))) != 0) {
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
                                                v171 = NativeSupport.newString(stack);
                                                v285 = v171.intern();
                                                v173 = NewGlobalRef(v285);
                                                v285 = sub_46EF4360ED20(env, 91760, v173);
                                            }
                                            CEd.f[34] = v285;
                                            if (((int)(NativeSupport.raw(91761, v284))) != 0) {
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
                                                v284 = sub_46EF4360ED20(env, 91761, v177);
                                            }
                                            CEd.f[35] = v284;
                                            if (((int)(NativeSupport.raw(91762, v283))) != 0) {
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
                                                v283 = sub_46EF4360ED20(env, 91762, v181);
                                            }
                                            CEd.f[36] = v283;
                                            if (((int)(NativeSupport.raw(91763, v282))) != 0) {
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
                                                v282 = v183.intern();
                                                v185 = NewGlobalRef(v282);
                                                v282 = sub_46EF4360ED20(env, 91763, v185);
                                            }
                                            CEd.f[37] = v282;
                                            if (((int)(NativeSupport.raw(91764, v281))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v187 = NativeSupport.newString(stack);
                                                v281 = v187.intern();
                                                v189 = NewGlobalRef(v281);
                                                v281 = sub_46EF4360ED20(env, 91764, v189);
                                            }
                                            CEd.f[38] = v281;
                                            if (((int)(NativeSupport.raw(91765, v280))) != 0) {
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
                                                v280 = sub_46EF4360ED20(env, 91765, v193);
                                            }
                                            CEd.f[39] = v280;
                                            if (((int)(NativeSupport.raw(91766, v279))) != 0) {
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
                                                v279 = sub_46EF4360ED20(env, 91766, v197);
                                            }
                                            CEd.f[40] = v279;
                                            if (((int)(NativeSupport.raw(91767, v278))) != 0) {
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
                                                v278 = sub_46EF4360ED20(env, 91767, v201);
                                            }
                                            CEd.f[41] = v278;
                                            if (((int)(NativeSupport.raw(91768, v277))) != 0) {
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
                                                v277 = sub_46EF4360ED20(env, 91768, v205);
                                            }
                                            CEd.f[42] = v277;
                                            if (((int)(NativeSupport.raw(91769, v276))) != 0) {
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
                                                v207 = NativeSupport.newString(stack);
                                                v276 = v207.intern();
                                                v209 = NewGlobalRef(v276);
                                                v276 = sub_46EF4360ED20(env, 91769, v209);
                                            }
                                            CEd.f[43] = v276;
                                            if (((int)(NativeSupport.raw(91770, v275))) != 0) {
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
                                                v275 = v211.intern();
                                                v213 = NewGlobalRef(v275);
                                                v275 = sub_46EF4360ED20(env, 91770, v213);
                                            }
                                            CEd.f[44] = v275;
                                            if (((int)(NativeSupport.raw(91771, v274))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v215 = NativeSupport.newString(stack);
                                                v274 = v215.intern();
                                                v217 = NewGlobalRef(v274);
                                                v274 = sub_46EF4360ED20(env, 91771, v217);
                                            }
                                            CEd.f[45] = v274;
                                            if (((int)(NativeSupport.raw(91772, v273))) != 0) {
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
                                                v273 = sub_46EF4360ED20(env, 91772, v221);
                                            }
                                            CEd.f[46] = v273;
                                            if (((int)(NativeSupport.raw(91773, v272))) != 0) {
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
                                                v223 = NativeSupport.newString(stack);
                                                v272 = v223.intern();
                                                v225 = NewGlobalRef(v272);
                                                v272 = sub_46EF4360ED20(env, 91773, v225);
                                            }
                                            CEd.f[47] = v272;
                                            if (((int)(NativeSupport.raw(91774, v271))) != 0) {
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
                                                v227 = NativeSupport.newString(stack);
                                                v271 = v227.intern();
                                                v229 = NewGlobalRef(v271);
                                                v271 = sub_46EF4360ED20(env, 91774, v229);
                                            }
                                            CEd.f[48] = v271;
                                            if (((int)(NativeSupport.raw(91775, v270))) != 0) {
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
                                                v270 = v231.intern();
                                                v233 = NewGlobalRef(v270);
                                                v270 = sub_46EF4360ED20(env, 91775, v233);
                                            }
                                            CEd.f[49] = v270;
                                            if (((int)(NativeSupport.raw(91776, v269))) != 0) {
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
                                                v235 = NativeSupport.newString(stack);
                                                v269 = v235.intern();
                                                v237 = NewGlobalRef(v269);
                                                v269 = sub_46EF4360ED20(env, 91776, v237);
                                            }
                                            CEd.f[50] = v269;
                                            if (((int)(NativeSupport.raw(91777, v268))) != 0) {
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
                                                v239 = NativeSupport.newString(stack);
                                                v268 = v239.intern();
                                                v241 = NewGlobalRef(v268);
                                                v268 = sub_46EF4360ED20(env, 91777, v241);
                                            }
                                            CEd.f[51] = v268;
                                            if (((int)(NativeSupport.raw(91778, v267))) != 0) {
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
                                                v243 = NativeSupport.newString(stack);
                                                v267 = v243.intern();
                                                v245 = NewGlobalRef(v267);
                                                v267 = sub_46EF4360ED20(env, 91778, v245);
                                            }
                                            CEd.f[52] = v267;
                                            if (((int)(NativeSupport.raw(91780, v266))) != 0) {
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
                                                v247 = NativeSupport.newString(stack);
                                                v266 = v247.intern();
                                                v249 = NewGlobalRef(v266);
                                                v266 = sub_46EF4360ED20(env, 91780, v249);
                                            }
                                            CEd.f[53] = v266;
                                            if (((int)(NativeSupport.raw(91782, v265))) != 0) {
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
                                                v265 = sub_46EF4360ED20(env, 91782, v253);
                                            }
                                            CEd.f[54] = v265;
                                            if (((int)(NativeSupport.raw(91783, v264))) != 0) {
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
                                                v264 = sub_46EF4360ED20(env, 91783, v257);
                                            }
                                            CEd.f[55] = v264;
                                            if (((int)(NativeSupport.raw(91784, v263))) != 0) {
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
                                                v259 = NativeSupport.newString(stack);
                                                v263 = v259.intern();
                                                v261 = NewGlobalRef(v263);
                                                v263 = sub_46EF4360ED20(env, 91784, v261);
                                            }
                                            CEd.f[56] = v263;
                                            return;
                                        }
                                        // label LABEL_156:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v69 = NativeSupport.newString(stack);
                                    v309 = v69.intern();
                                    v71 = NewGlobalRef(v309);
                                    v309 = sub_46EF4360ED20(env, 91736, v71);
                                    if (CEd.h != 0) {
                                        // goto LABEL_58;
                                    }
                                }
                                // goto LABEL_156;
                            }
                        }
                        // goto LABEL_156;
                    }
                }
                // goto LABEL_156;
            }
        }
        // goto LABEL_156;
    }

    private static Class b(long arg0, long arg1) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3700b160  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    private static Field b(Class arg0, String arg1, Class arg2) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3700b5e0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (CEd.class == 0) {
            // goto LABEL_4;
        }
        if (CEd.a == 0) {
            // goto LABEL_4;
        }
        v150 = CEd.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CEd.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (CEd.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= CEd.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (CEd.f[0] != 0) {
            v16 = CEd.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (CEd.h == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (CEd.h == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < CEd.h.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (CEd.h[0] != 0) {
                        v150 = CEd.h[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (CEd.h[0] != 0) {
                            v150 = CEd.h[0].substring(v151);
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
                            if (CEd.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CEd.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = CEd.b(v150);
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
                            if (CEd.h[0] != 0) {
                                v150 = CEd.h[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (CEd.h[0] != 0) {
                                    v150 = CEd.h[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (CEd.h[0] != 0) {
                                        v150 = CEd.h[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = CEd.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (CEd.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = CEd.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (CEd.f == 0) {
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
                                                if (CEd.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                CEd.f[(int)v151] = v124;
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
                                                        if (CEd.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (CEd.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = CEd.b(v150);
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
                                            if (CEd.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CEd.h[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(91779, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 91779, v94);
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
                                                if (((int)(NativeSupport.raw(91781, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 91781, v148);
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
                                            if (CEd.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CEd.h[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = CEd.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (CEd.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (CEd.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = CEd.b(&0x7001E0EDB9E1A);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = CEd.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (CEd.class == 0) {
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
        v108 = CEd.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (CEd.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = CEd.f[0].getKey();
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

    // native EA: 0x46ef3700d5c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3700dd40  ((JJ)Ljava/lang/reflect/Method;)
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

        if (CEd.class == 0) {
            // goto LABEL_4;
        }
        if (CEd.a == 0) {
            // goto LABEL_4;
        }
        v315 = CEd.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CEd.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (CEd.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= CEd.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((CEd.f[0] == 0) || (v16 = CEd.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = CEd.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (CEd.f[0] != 0) {
                v315 = CEd.f[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.h.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
        if (CEd.class == 0) {
            // goto LABEL_4;
        }
        if (CEd.b == 0) {
            // goto LABEL_4;
        }
        v315 = CEd.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
                if (CEd.class == 0) {
                    // goto LABEL_4;
                }
                if (CEd.b == 0) {
                    // goto LABEL_4;
                }
                v315 = CEd.b(v315);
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
        if (CEd.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (CEd.a == 0) {
                // goto LABEL_4;
            }
            v315 = CEd.a(&AbstractMap.SimpleImmutableEntry.h[0]);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(91785, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 91785, v105);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = CEd.b(&0x7001E0EDB9E1A);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.h[0].getInterfaces();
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
                            if (CEd.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CEd.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = CEd.b(v315);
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
                        if (CEd.f == 0) {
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
                        if (CEd.f == 0) {
                            // goto LABEL_289;
                        }
                        CEd.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(91786, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 91786, v172);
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
                        if (((int)(NativeSupport.raw(91787, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 91787, v197);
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
                        if (CEd.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CEd.f[0].getName();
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
                        if (CEd.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CEd.f[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.h[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.h[0][0];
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
                                if (((int)(NativeSupport.raw(91789, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 91789, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.h[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.h[0].toString();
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
                        if (CEd.class == 0) {
                            // goto LABEL_4;
                        }
                        if (CEd.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = CEd.b(&0x7001E0EDB9E1A);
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
            if (CEd.class == 0) {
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

    // native EA: 0x46ef37011260  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 192) {
            if ((((int)v138) != 89) && (((int)v138) != 102)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 250) || (((int)v138) == 193)) {
            // label LABEL_11:
            if (CEd.class == 0) {
                // goto LABEL_22;
            }
            if (CEd.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (CEd.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, CEd.class, CEd.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (CEd.f == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, CEd.class, CEd.f);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (CEd.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, CEd.class, CEd.a, arg4);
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
                        case 89:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 193:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 102:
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
        if (CEd.class == 0) {
            // goto LABEL_22;
        }
        if (CEd.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, CEd.class, CEd.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (CEd.f == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, CEd.class, CEd.f);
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
        if (CEd.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, CEd.class, CEd.a, arg4);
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
                                if (v138 == 242) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 228) {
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
        if (((int)(NativeSupport.raw(91788, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 91788, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(91790, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 91790, v110);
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
        if (((int)(NativeSupport.raw(91791, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 91791, v113);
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

    // native EA: 0x46ef37013080  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = CEd.a(arg0);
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

    private static CallSite b(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef37013700  (()V)
    // lift confidence: low
    private static void _d304edb04d0901e102ead5836403f904() {
            long v22;
            long v30;
            long v31;
            long v35;
            long v36;
            long v40;
            long v42;
            long v49;
            long v51;
            long v52;
            long v54;
            int v56;
            long v66;
            long v71;
            long v73;
            long v74;
            long v76;
            int v77;
            int v82;
            long v86;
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
            long v108;
            long v109;
            int v110;
            long v111;
            int v123;
            long v129;
            long v132;
            long v135;
            long v138;
            long v144;
            int v145;
            long v146;
            long v148;
            long v150;
            long v152;
            long v154;
            long v156;
            long v158;
            long v160;
            int v161;
            long v168;
            int v169;
            int v172;
            int v173;
            long v174;
            long v176;
            int v177;
            long v179;
            long v180;
            long v182;
            long v185;
            long v187;
            long v189;
            long v191;
            long v193;
            long v195;
            long v197;
            long v199;
            long v200;
            int v202;
            long v209;
            long v214;
            long v215;
            long v217;
            long v221;
            long v222;
            long v223;
            long v225;
            long v229;
            long v233;
            int v234;
            int v235;
            long v253;
            long v259;
            long v267;
            long v270;
            long v273;
            long v276;
            long v282;
            int v283;
            long v284;
            long v286;
            long v288;
            long v290;
            long v292;
            long v294;
            long v296;
            long v298;
            long v308;
            long v311;
            long v312;
            byte v320;
            byte v321;
            byte v322;
            long v335;
            long v337;
            long v340;
            long v341;
            long v342;
            long v343;
            long v344;
            long v345;
            long v346;
            long v347;
            long v361;
            long v376;
            int v377;
            long v389;
            int v390;
            Object[] v391 = new Object[2];
            Object[] v393 = new Object[2];
            Object[] v395 = new Object[4];
            Object[] v397 = new Object[4];
            Object[] v399 = new Object[4];
            Object[] v401 = new Object[33];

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
            // goto LABEL_325;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.lv == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CEd.class == 0) {
            // goto LABEL_4;
        }
        if (CEd.a == 0) {
            // goto LABEL_4;
        }
        CEd.a = odd.lv(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (CEd.f == 0) {
            // goto LABEL_4;
        }
        CEd.f = new Object[(int)57];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (CEd.h == 0) {
            // goto LABEL_4;
        }
        CEd.h = new String[(int)57];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CEd.a == 0) {
            // goto LABEL_4;
        }
        CEd.a();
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
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_325;
        }
        super.<init>(13);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CEd.class == 0) {
            // goto LABEL_4;
        }
        if (CEd.d == 0) {
            // goto LABEL_4;
        }
        CEd.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CEd.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = CEd.a ^ 0x6723A6CE191F;
        if (((int)(NativeSupport.raw(91794, v347))) != 0) {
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
            v347 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v347);
            v31 = sub_46EF4360ED20(env, 91794, v51);
        }
        v35 = Cipher.getInstance(v31);
        if (((int)(NativeSupport.raw(91796, v346))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v346 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v346);
            v36 = sub_46EF4360ED20(env, 91796, v54);
        }
        v40 = new byte[8];
        if (v40 != 0) {
            v42 = HIBYTE(CEd.a);
            v308 = (int)(((int)(v42 >>> 32)) >>> 32);
            v337 = (byte)v42;
            v308 = (byte)v42;
            if ((((int)0) >= v40.length) || (((int)0) < 0)) {
                // label LABEL_328:
                // label LABEL_326:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v40, (int)0, 1, v308);
            while (1) {
                v308 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v40 == 0) {
                    break;
                }
                if ((((int)1) >= v40.length) || (((int)1) < 0)) {
                    // goto LABEL_328;
                }
                NativeSupport.setByteArrayRegion(v40, (int)1, 1, v308);
                if (0 >= 0xFF) {
                    v389 = Cipher.getInstance(v31);
                    v390 = SecretKeyFactory.getInstance(v36);
                    SecretKeyFactory.getInstance(v36) = v390;
                } else {
                    v56 = 0 + 1;
                }
                if (8 == 64) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v40 == 0) {
                        break;
                    }
                    super.<init>(v40);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if ((SecretKeyFactory.getInstance(v36)) == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v66 = new IvParameterSpec();
                    if (v66 == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v66 == 0) {
                        break;
                    }
                    super.<init>(new byte[8]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.init == 0) {
                        // goto LABEL_4;
                    }
                    if (v389 == 0) {
                        break;
                    }
                    v389.init(2, SecretKeyFactory.getInstance(v36).generateSecret(v40), v66);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v71 = new long[14];
                    if (v71 == 0) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(91798, v345))) != 0) {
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
                        v74 = NativeSupport.newString(stack);
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v345 = v74.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v76 = NewGlobalRef(v345);
                        v73 = sub_46EF4360ED20(env, 91798, v76);
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v77 = sub_46EF4360F510(env, v73);
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    // label LABEL_96:
                    v311 = v77;
                    v312 = 8;
                    if (self.substring == 0) {
                        // goto LABEL_4;
                    }
                    if (v73 == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(91900, v344))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v87 = NativeSupport.newString(stack);
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v344 = v87.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v89 = NewGlobalRef(v344);
                        v86 = sub_46EF4360ED20(env, 91900, v89);
                    }
                    if (self.getBytes == 0) {
                        // goto LABEL_4;
                    }
                    if ((v73.substring(0, 8)) != 0) {
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v91 = v73.substring(0, 8).getBytes(v86);
                        if (v91 != 0) {
                            if ((((int)0) < v91.length) && (((int)0) >= 0)) {
                                v93 = GetPrimitiveArrayCritical(v91, 0);
                                ReleasePrimitiveArrayCritical(v91, v93, 2);
                                if ((((int)1) < v91.length) && (((int)1) >= 0)) {
                                    v95 = GetPrimitiveArrayCritical(v91, 0);
                                    ReleasePrimitiveArrayCritical(v91, v95, 2);
                                    if ((((int)2) < v91.length) && (((int)2) >= 0)) {
                                        v97 = GetPrimitiveArrayCritical(v91, 0);
                                        ReleasePrimitiveArrayCritical(v91, v97, 2);
                                        if ((((int)3) < v91.length) && (((int)3) >= 0)) {
                                            v99 = GetPrimitiveArrayCritical(v91, 0);
                                            ReleasePrimitiveArrayCritical(v91, v99, 2);
                                            if ((((int)4) < v91.length) && (((int)4) >= 0)) {
                                                v101 = GetPrimitiveArrayCritical(v91, 0);
                                                ReleasePrimitiveArrayCritical(v91, v101, 2);
                                                if ((((int)5) < v91.length) && (((int)5) >= 0)) {
                                                    v103 = GetPrimitiveArrayCritical(v91, 0);
                                                    ReleasePrimitiveArrayCritical(v91, v103, 2);
                                                    if ((((int)6) < v91.length) && (((int)6) >= 0)) {
                                                        v105 = GetPrimitiveArrayCritical(v91, 0);
                                                        ReleasePrimitiveArrayCritical(v91, v105, 2);
                                                        if ((((int)7) < v91.length) && (((int)7) >= 0)) {
                                                            v107 = GetPrimitiveArrayCritical(v91, 0);
                                                            ReleasePrimitiveArrayCritical(v91, v107, 2);
                                                            v108 = LOBYTE(*(v107 + ((int)7)));
                                                            v109 = new byte[8];
                                                            if (v109 == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v110 = 0 + 1;
                                                            while (1) {
                                                                v335 = v311;
                                                                v312 = v56;
                                                                v308 = (int)(SHIBYTE(v108));
                                                                v123 = jni_558(env);
                                                                if (((int)0) >= v123) {
                                                                    break;
                                                                }
                                                                if (((int)0) < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v109, (int)0, 1, v308, String.class);
                                                                v308 = (int)(SBYTE6(v108));
                                                                if (((int)1) >= v109.length) {
                                                                    break;
                                                                }
                                                                if (((int)1) < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v109, (int)1, 1, v308);
                                                                v308 = (int)(SBYTE5(v108));
                                                                if (((int)2) >= v109.length) {
                                                                    break;
                                                                }
                                                                if (((int)2) < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v109, (int)2, 1, v308);
                                                                v129 = (int)(v108 >>> 32);
                                                                v129 = SBYTE4(v108);
                                                                if (((int)3) >= v109.length) {
                                                                    break;
                                                                }
                                                                if (((int)3) < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v109, (int)3, 1, v129);
                                                                v132 = v108 >> 24;
                                                                v132 = SBYTE3(v108);
                                                                if (((int)4) >= v109.length) {
                                                                    break;
                                                                }
                                                                if (((int)4) < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v109, (int)4, 1, v132);
                                                                v135 = v108 >> 16;
                                                                v135 = SBYTE2(v108);
                                                                if (((int)5) >= v109.length) {
                                                                    break;
                                                                }
                                                                if (((int)5) < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v109, (int)5, 1, v135);
                                                                v138 = v108 >> 8;
                                                                v138 = SBYTE1(v108);
                                                                if (((int)6) >= v109.length) {
                                                                    break;
                                                                }
                                                                if (((int)6) < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v109, (int)6, 1, v138);
                                                                v308 = (int)(((int)(v108 >>> 32)) >>> 32);
                                                                v308 = (byte)v108;
                                                                if ((((int)7) >= v109.length) || (((int)7) < 0)) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v109, (int)7, 1, v308);
                                                                if (Cipher.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.doFinal == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v35 == 0) {
                                                                    // goto LABEL_325;
                                                                }
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v144 = v35.doFinal(v109);
                                                                if ((v35.doFinal(v109)) == 0) {
                                                                    // goto LABEL_325;
                                                                }
                                                                v145 = v35.doFinal(v109).length;
                                                                if (((int)0) >= v145) {
                                                                    break;
                                                                }
                                                                if (((int)0) < 0) {
                                                                    break;
                                                                }
                                                                v146 = GetPrimitiveArrayCritical(v144, 0);
                                                                ReleasePrimitiveArrayCritical(v144, v146, 2);
                                                                if (((int)1) >= v144.length) {
                                                                    break;
                                                                }
                                                                if (((int)1) < 0) {
                                                                    break;
                                                                }
                                                                v148 = GetPrimitiveArrayCritical(v144, 0);
                                                                ReleasePrimitiveArrayCritical(v144, v148, 2);
                                                                if (((int)2) >= v144.length) {
                                                                    break;
                                                                }
                                                                if (((int)2) < 0) {
                                                                    break;
                                                                }
                                                                v150 = GetPrimitiveArrayCritical(v144, 0);
                                                                ReleasePrimitiveArrayCritical(v144, v150, 2);
                                                                if (((int)3) >= v144.length) {
                                                                    break;
                                                                }
                                                                if (((int)3) < 0) {
                                                                    break;
                                                                }
                                                                v152 = GetPrimitiveArrayCritical(v144, 0);
                                                                ReleasePrimitiveArrayCritical(v144, v152, 2);
                                                                if (((int)4) >= v144.length) {
                                                                    break;
                                                                }
                                                                if (((int)4) < 0) {
                                                                    break;
                                                                }
                                                                v154 = GetPrimitiveArrayCritical(v144, 0);
                                                                ReleasePrimitiveArrayCritical(v144, v154, 2);
                                                                if (((int)5) >= v144.length) {
                                                                    break;
                                                                }
                                                                if (((int)5) < 0) {
                                                                    break;
                                                                }
                                                                v156 = GetPrimitiveArrayCritical(v144, 0);
                                                                ReleasePrimitiveArrayCritical(v144, v156, 2);
                                                                if (((int)6) >= v144.length) {
                                                                    break;
                                                                }
                                                                if (((int)6) < 0) {
                                                                    break;
                                                                }
                                                                v158 = GetPrimitiveArrayCritical(v144, 0);
                                                                ReleasePrimitiveArrayCritical(v144, v158, 2);
                                                                if ((((int)7) >= v144.length) || (((int)7) < 0)) {
                                                                    break;
                                                                }
                                                                v160 = GetPrimitiveArrayCritical(v144, 0);
                                                                ReleasePrimitiveArrayCritical(v144, v160, 2);
                                                                if (((int)v312) >= 0xFF) {
                                                                } else {
                                                                    v161 = v312 + 1;
                                                                }
                                                                v312 = v161;
                                                                if (((int)(LOBYTE(*(v107 + ((int)7))))) != 0) {
                                                                    if (v71 == 0) {
                                                                        // goto LABEL_325;
                                                                    }
                                                                    if ((((int)0) >= v71.length) || (((int)0) < 0)) {
                                                                        // goto LABEL_328;
                                                                    }
                                                                    v361 = LOBYTE(*(v107 + ((int)7)));
                                                                    SetLongArrayRegion(v71, (int)0, 1, v361, Cipher.class);
                                                                    if (v312 < ((int)v335)) {
                                                                        if (((int)v312) == 255) {
                                                                        } else {
                                                                            v202 = v312 + 1;
                                                                        }
                                                                        v82 = v312 + 8;
                                                                        // goto LABEL_96;
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)(NativeSupport.raw(91901, v343))) != 0) {
                                                                    } else {
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        v174 = NativeSupport.newString(stack);
                                                                        if (String.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (self.intern == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v343 = v174.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v176 = NewGlobalRef(v343);
                                                                        v168 = sub_46EF4360ED20(env, 91901, v176);
                                                                    }
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v172 = sub_46EF4360F510(env, v168);
                                                                } else {
                                                                    if ((sub_46EF4360F510(env, v168)) == 0) {
                                                                        // goto LABEL_325;
                                                                    }
                                                                    v169 = sub_46EF4360F510(env, v168).length;
                                                                    if ((((int)v168) >= v169) || (((int)v168) < 0)) {
                                                                        // goto LABEL_328;
                                                                    }
                                                                    SetLongArrayRegion(v71, (int)v168, 1, v82, String.class);
                                                                    if (0 >= ((int)v335)) {
                                                                        if (CEd.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (CEd.b == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        CEd.b = v71;
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (ConcurrentHashMap.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v209 = new ConcurrentHashMap();
                                                                        if (v209 == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (self. >= init>) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (v209 == 0) {
                                                                            // goto LABEL_325;
                                                                        }
                                                                        super.<init>();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (CEd.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (CEd.c == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        CEd.c = v209;
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (((int)(NativeSupport.raw(91912, v341))) != 0) {
                                                                        } else {
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            v215 = NativeSupport.newString(stack);
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.intern == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v341 = v215.intern();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v217 = NewGlobalRef(v341);
                                                                            v214 = sub_46EF4360ED20(env, 91912, v217);
                                                                        }
                                                                        if (Cipher.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (Cipher.getInstance == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v221 = Cipher.getInstance(v214);
                                                                        if (((int)(NativeSupport.raw(91915, v340))) != 0) {
                                                                        } else {
                                                                            __rdtsc();
                                                                            v223 = NativeSupport.newString(&4522052);
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.intern == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v340 = v223.intern();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v225 = NewGlobalRef(v340);
                                                                            v222 = sub_46EF4360ED20(env, 91915, v225);
                                                                        }
                                                                        if (SecretKeyFactory.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (SecretKeyFactory.getInstance == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v229 = new byte[8];
                                                                        if (v229 == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v308 = __PAIR64__((int)(v42 >>> 32), v337);
                                                                        if ((((int)0) >= v229.length) || (((int)0) < 0)) {
                                                                            // goto LABEL_328;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v229, (int)0, 1, v308);
                                                                        while (1) {
                                                                            v312 = 1;
                                                                            v308 = (int)((byte)(((long)(v30 << 8)) >> 56));
                                                                            if (v229 == 0) {
                                                                                // goto LABEL_325;
                                                                            }
                                                                            if ((((int)1) >= v229.length) || (((int)1) < 0)) {
                                                                                // goto LABEL_328;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v229, (int)1, 1, v308);
                                                                            if (v312 >= 0xFF) {
                                                                                v376 = Cipher.getInstance(v214);
                                                                                v377 = SecretKeyFactory.getInstance(v222);
                                                                                SecretKeyFactory.getInstance(v222) = v377;
                                                                            } else {
                                                                                ++v235;
                                                                            }
                                                                            v234 = v312 + 1;
                                                                            v233 = 8 + 8;
                                                                            v335 = 0;
                                                                            if (v233 == 64) {
                                                                                if (DESKeySpec.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (self. >= init>) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (v229 == 0) {
                                                                                    // goto LABEL_325;
                                                                                }
                                                                                super.<init>(v229);
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (SecretKeyFactory.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.generateSecret == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if ((SecretKeyFactory.getInstance(v222)) == 0) {
                                                                                    // goto LABEL_325;
                                                                                }
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (IvParameterSpec.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v253 = new IvParameterSpec();
                                                                                if (v253 == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (IvParameterSpec.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self. >= init>) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (v253 == 0) {
                                                                                    // goto LABEL_325;
                                                                                }
                                                                                super.<init>(new byte[8]);
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Cipher.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.init == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (v376 == 0) {
                                                                                    // goto LABEL_325;
                                                                                }
                                                                                v376.init(2, SecretKeyFactory.getInstance(v222).generateSecret(v229), v253);
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v259 = new byte[8];
                                                                                if (v259 == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (((int)0) >= v259.length) {
                                                                                    // goto LABEL_328;
                                                                                }
                                                                                if (((int)0) < 0) {
                                                                                    // goto LABEL_328;
                                                                                }
                                                                                v322 = (int)(SHIBYTE(0xA7900F24FC81711));
                                                                                NativeSupport.setByteArrayRegion(v259, (int)0, 1, v322, Cipher.class);
                                                                                if (((int)1) >= v259.length) {
                                                                                    // goto LABEL_328;
                                                                                }
                                                                                if (((int)1) < 0) {
                                                                                    // goto LABEL_328;
                                                                                }
                                                                                v321 = (int)(SBYTE6(0xA7900F24FC81711));
                                                                                NativeSupport.setByteArrayRegion(v259, (int)1, 1, v321);
                                                                                if (((int)2) >= v259.length) {
                                                                                    // goto LABEL_328;
                                                                                }
                                                                                if (((int)2) < 0) {
                                                                                    // goto LABEL_328;
                                                                                }
                                                                                v320 = (int)(SBYTE5(0xA7900F24FC81711));
                                                                                NativeSupport.setByteArrayRegion(v259, (int)2, 1, v320);
                                                                                v267 = (int)(0xA7900F24FC81711 >>> 32);
                                                                                v267 = SBYTE4(0xA7900F24FC81711);
                                                                                if (((int)3) >= v259.length) {
                                                                                    // goto LABEL_328;
                                                                                }
                                                                                if (((int)3) < 0) {
                                                                                    // goto LABEL_328;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v259, (int)3, 1, v267);
                                                                                v270 = 0xA7900F24FC81711 >> 24;
                                                                                v270 = SBYTE3(0xA7900F24FC81711);
                                                                                if (((int)4) >= v259.length) {
                                                                                    // goto LABEL_328;
                                                                                }
                                                                                if (((int)4) < 0) {
                                                                                    // goto LABEL_328;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v259, (int)4, 1, v270);
                                                                                v273 = 0xA7900F24FC81711 >> 16;
                                                                                v273 = SBYTE2(0xA7900F24FC81711);
                                                                                if (((int)5) >= v259.length) {
                                                                                    // goto LABEL_328;
                                                                                }
                                                                                if (((int)5) < 0) {
                                                                                    // goto LABEL_328;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v259, (int)5, 1, v273);
                                                                                v276 = 0xA7900F24FC81711 >> 8;
                                                                                v276 = SBYTE1(0xA7900F24FC81711);
                                                                                if (((int)6) >= v259.length) {
                                                                                    // goto LABEL_328;
                                                                                }
                                                                                if (((int)6) < 0) {
                                                                                    // goto LABEL_328;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v259, (int)6, 1, v276);
                                                                                if ((((int)7) >= v259.length) || (((int)7) < 0)) {
                                                                                    // goto LABEL_328;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v259, (int)7, 1, &0xA7900F24FC81711);
                                                                                if (Cipher.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.doFinal == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (v221 == 0) {
                                                                                    // goto LABEL_325;
                                                                                }
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v282 = v221.doFinal(v259);
                                                                                if ((v221.doFinal(v259)) == 0) {
                                                                                    // goto LABEL_325;
                                                                                }
                                                                                v283 = v221.doFinal(v259).length;
                                                                                if ((((int)0) < v283) && (((int)0) >= 0)) {
                                                                                    v284 = GetPrimitiveArrayCritical(v282, 0);
                                                                                    ReleasePrimitiveArrayCritical(v282, v284, 2);
                                                                                    if ((((int)1) < v282.length) && (((int)1) >= 0)) {
                                                                                        v286 = GetPrimitiveArrayCritical(v282, 0);
                                                                                        ReleasePrimitiveArrayCritical(v282, v286, 2);
                                                                                        if ((((int)2) < v282.length) && (((int)2) >= 0)) {
                                                                                            v288 = GetPrimitiveArrayCritical(v282, 0);
                                                                                            ReleasePrimitiveArrayCritical(v282, v288, 2);
                                                                                            if ((((int)3) < v282.length) && (((int)3) >= 0)) {
                                                                                                v290 = GetPrimitiveArrayCritical(v282, 0);
                                                                                                ReleasePrimitiveArrayCritical(v282, v290, 2);
                                                                                                if ((((int)4) < v282.length) && (((int)4) >= 0)) {
                                                                                                    v292 = GetPrimitiveArrayCritical(v282, 0);
                                                                                                    ReleasePrimitiveArrayCritical(v282, v292, 2);
                                                                                                    if ((((int)5) < v282.length) && (((int)5) >= 0)) {
                                                                                                        v294 = GetPrimitiveArrayCritical(v282, 0);
                                                                                                        ReleasePrimitiveArrayCritical(v282, v294, 2);
                                                                                                        if ((((int)6) < v282.length) && (((int)6) >= 0)) {
                                                                                                            v296 = GetPrimitiveArrayCritical(v282, 0);
                                                                                                            ReleasePrimitiveArrayCritical(v282, v296, 2);
                                                                                                            if ((((int)7) < v282.length) && (((int)7) >= 0)) {
                                                                                                                v298 = GetPrimitiveArrayCritical(v282, 0);
                                                                                                                ReleasePrimitiveArrayCritical(v282, v298, 2);
                                                                                                                if (((int)(v335 - 255)) <= 0xFFFFFEFF) {
                                                                                                                }
                                                                                                                CEd.e = 0xA7900F24FC81711;
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                // goto LABEL_328;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (((int)v35) == 255) {
                                                                    } else {
                                                                        v173 = v35 + 1;
                                                                    }
                                                                }
                                                                v312 = v173;
                                                                v311 = v335;
                                                                v177 = 0 + 8;
                                                                if (String.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.substring == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v73 == 0) {
                                                                    // goto LABEL_325;
                                                                }
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(91904, v342))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v180 = NativeSupport.newString(stack);
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v342 = v180.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v182 = NewGlobalRef(v342);
                                                                    v179 = sub_46EF4360ED20(env, 91904, v182);
                                                                }
                                                                if (self.getBytes == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if ((v73.substring(0, 0 + 8)) == 0) {
                                                                    // goto LABEL_325;
                                                                }
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v91 = v73.substring(0, 0 + 8).getBytes(v179);
                                                                if (v91 == 0) {
                                                                    // goto LABEL_325;
                                                                }
                                                                if (((int)0) >= v91.length) {
                                                                    // goto LABEL_328;
                                                                }
                                                                if (((int)0) < 0) {
                                                                    // goto LABEL_328;
                                                                }
                                                                v185 = GetPrimitiveArrayCritical(v91, 0);
                                                                ReleasePrimitiveArrayCritical(v91, v185, 2);
                                                                if (((int)1) >= v91.length) {
                                                                    // goto LABEL_328;
                                                                }
                                                                if (((int)1) < 0) {
                                                                    // goto LABEL_328;
                                                                }
                                                                v187 = GetPrimitiveArrayCritical(v91, 0);
                                                                ReleasePrimitiveArrayCritical(v91, v187, 2);
                                                                if (((int)2) >= v91.length) {
                                                                    // goto LABEL_328;
                                                                }
                                                                if (((int)2) < 0) {
                                                                    // goto LABEL_328;
                                                                }
                                                                v189 = GetPrimitiveArrayCritical(v91, 0);
                                                                ReleasePrimitiveArrayCritical(v91, v189, 2);
                                                                if (((int)3) >= v91.length) {
                                                                    // goto LABEL_328;
                                                                }
                                                                if (((int)3) < 0) {
                                                                    // goto LABEL_328;
                                                                }
                                                                v191 = GetPrimitiveArrayCritical(v91, 0);
                                                                ReleasePrimitiveArrayCritical(v91, v191, 2);
                                                                if (((int)4) >= v91.length) {
                                                                    // goto LABEL_328;
                                                                }
                                                                if (((int)4) < 0) {
                                                                    // goto LABEL_328;
                                                                }
                                                                v193 = GetPrimitiveArrayCritical(v91, 0);
                                                                ReleasePrimitiveArrayCritical(v91, v193, 2);
                                                                if (((int)5) >= v91.length) {
                                                                    // goto LABEL_328;
                                                                }
                                                                if (((int)5) < 0) {
                                                                    // goto LABEL_328;
                                                                }
                                                                v195 = GetPrimitiveArrayCritical(v91, 0);
                                                                ReleasePrimitiveArrayCritical(v91, v195, 2);
                                                                if (((int)6) >= v91.length) {
                                                                    // goto LABEL_328;
                                                                }
                                                                if (((int)6) < 0) {
                                                                    // goto LABEL_328;
                                                                }
                                                                v197 = GetPrimitiveArrayCritical(v91, 0);
                                                                ReleasePrimitiveArrayCritical(v91, v197, 2);
                                                                if ((((int)7) >= v91.length) || (((int)7) < 0)) {
                                                                    // goto LABEL_328;
                                                                }
                                                                v199 = GetPrimitiveArrayCritical(v91, 0);
                                                                ReleasePrimitiveArrayCritical(v91, v199, 2);
        // [invalid target] (int)((LOWORD(*(v197 + ((int)6)))) << 8) = (LOBYTE(*(v199 + ((int)7)))) | ((int)((int)((LOWORD(*(v197 + ((int)6)))) << 8)));
                                                                v200 = (int)((LOWORD(*(v197 + ((int)6)))) << 8);
                                                                v111 = new byte[8];
                                                                v110 = v110 + 1;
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
                            // goto LABEL_328;
                        }
                    }
                    break;
                }
            }
            // label LABEL_325:
            // goto LABEL_326;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
