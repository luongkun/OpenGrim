package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Rh
public class Rh {

    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public Rh() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3fdc51c0  (([Ljava/lang/Object;)La/fg;)
    // lift confidence: low
    static fg D(Object[] arg0) {
        Object[] stack = new Object[256];
            byte v12;
            long v22;
            long v24;
            long v29;
            long v30;
            long v34;
            long v38;
            long v42;
            long v46;
            long v55;
            long v67;
            long v77;
            long v84;
            int v87;
            long v98;
            long v99;
            long v110;
            int v111;
            int v117;
            long v128;
            long v130;
            long v133;
            long v138;
            long v145;
            long v151;
            long v154;
            long v156;
            long v162;
            long v163;
            long v165;
            long v166;
            long v168;
            long v172;
            long v174;
            long v175;
            long v182;
            long v184;
            long v190;
            long v192;
            long v197;
            long v200;
            long v202;
            long v208;
            long v210;
            long v211;
            long v213;
            long v217;
            long v218;
            long v222;
            long v224;
            long v227;
            long v229;
            long v236;
            long v241;
            long v250;
            long v252;
            long v258;
            long v262;
            long v265;
            long v267;
            long v274;
            long v279;
            long v288;
            long v290;
            long v297;
            long v302;
            long v303;
            long v307;
            long v309;
            long v311;
            long v318;
            long v326;
            long v338;
            long v340;
            long v346;
            long v348;
            long v352;
            long v357;
            long v358;
            long v375;
            long v381;
            Object[] v390 = new Object[6];
            long v392;
            long v393;
            long v394;
            long v395;
            long v396;
            long v397;
            long v398;
            long v403;
            long v404;
            int v406;
            long v424;

        if (arg0 == 0) {
            // goto LABEL_363;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_364;
        }
        if (Long.class == 0) {
            // goto LABEL_366;
        }
        v12 = arg0[1] instanceof Long;
        if (v12 == 0) {
            // label LABEL_131:
            // goto LABEL_364;
        }
        if (Long.class == 0) {
            // goto LABEL_366;
        }
        if (self.longValue == 0) {
            // goto LABEL_366;
        }
        if (arg0[1] == 0) {
            // goto LABEL_363;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_366;
        }
        if (arg0 == 0) {
            // goto LABEL_363;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if (O5.class == 0) {
            // goto LABEL_366;
        }
        if ((arg0[0] instanceof O5) == 0) {
            // goto LABEL_131;
        }
        if (Rh.class == 0) {
            // goto LABEL_366;
        }
        if (Rh.a == 0) {
            // goto LABEL_366;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_366;
        }
        v22 = Rh.a ^ (*(arg0 + 1));
        if (((int)(NativeSupport.raw(64890, v392))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_366;
            }
            if (lookup == 0) {
                // goto LABEL_366;
            }
            v128 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_366;
            }
            // goto LABEL_366;
            if (Class.class == 0) {
                // goto LABEL_366;
            }
            v130 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_366;
            }
            v133 = env;
            NativeSupport.raw(a1, v130, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_366;
            }
            v130[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_366;
            }
            v130[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_366;
            }
            v138 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_366;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_366;
            }
            if (self.findStatic == 0) {
                // goto LABEL_366;
            }
            v128.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_366;
            }
            if (Integer.class == 0) {
                // goto LABEL_366;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_366;
            }
            if (Class.class == 0) {
                // goto LABEL_366;
            }
            v145 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_366;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_366;
            }
            v151 = GetStaticObjectField(Long.class);
            v145[0] = v151;
            v145[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_366;
            }
            v154 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_366;
            }
            if (Object.class == 0) {
                // goto LABEL_366;
            }
            v156 = new Object[3];
            v156[0] = v128;
            v156[1] = "\u00b5";
            v156[2] = v154;
            if (InternalUtil.class == 0) {
                // goto LABEL_366;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_366;
            }
            v392 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_366;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_366;
            }
            v392 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_366;
            }
            v162 = NewGlobalRef(v392);
            v392 = sub_46EF4360ED20(a1, 64890, v162);
        }
        if (Object.class == 0) {
            // goto LABEL_366;
        }
        v24 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_366;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_366;
        }
        v29 = Long.valueOf();
        v24[0] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_366;
        }
        v30 = Long.valueOf();
        v24[1] = v30;
        if (NativeSupport.hasException()) {
            // goto LABEL_366;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_366;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_366;
        }
        v34 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_366;
        }
        if (Integer.class == 0) {
            // goto LABEL_366;
        }
        if (self.intValue == 0) {
            // goto LABEL_366;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_366;
        }
        if (O5.class == 0) {
            // goto LABEL_366;
        }
        if (self.f == 0) {
            // goto LABEL_366;
        }
        if (arg0[0] == 0) {
            // goto LABEL_363;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_366;
        }
        if (Object.class == 0) {
            // goto LABEL_366;
        }
        // goto LABEL_366;
        v38 = arg0[0].f();
        if (Integer.class == 0) {
            // goto LABEL_366;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_366;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_366;
        }
        v42 = Integer.valueOf(v38);
        if ((arg0[0].f()) == 0) {
            // goto LABEL_363;
        }
        arg0[0].f()[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_366;
        }
        if (Long.class == 0) {
            // goto LABEL_366;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_366;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_366;
        }
        v46 = Long.valueOf(arg0[0].f());
        arg0[0].f()[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_366;
        }
        if (Rh.class == 0) {
            // goto LABEL_366;
        }
        if (Rh.P == 0) {
            // goto LABEL_366;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_366;
        }
        v393 = Rh.P(arg0[0].f());
        if (O5.class == 0) {
            // goto LABEL_366;
        }
        if (self.Q == 0) {
            // goto LABEL_366;
        }
        if (arg0[0] == 0) {
            // goto LABEL_363;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_366;
        }
        v394 = arg0[0].Q();
        if (Object.class == 0) {
            // goto LABEL_366;
        }
        // goto LABEL_366;
        if (Long.class == 0) {
            // goto LABEL_366;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_366;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_366;
        }
        v55 = Long.valueOf(v22 ^ 0x3993D039176C);
        // [invalid target] v22 ^ 0x3993D039176C[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_366;
        }
        if (arg0[0] == 0) {
            // goto LABEL_363;
        }
        arg0[0][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_366;
        }
        if (Rh.class == 0) {
            // goto LABEL_366;
        }
        if (Rh.x == 0) {
            // goto LABEL_366;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_366;
        }
        v396 = Rh.x(arg0[0]);
        v406 = v34.intValue();
        if (Object.class == 0) {
            // goto LABEL_366;
        }
        // goto LABEL_366;
        if (arg0[0] == 0) {
            // goto LABEL_363;
        }
        arg0[0][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_366;
        }
        if (Long.class == 0) {
            // goto LABEL_366;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_366;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_366;
        }
        v67 = Long.valueOf(v22 ^ 0x1CE2AAE7BDC1);
        // [invalid target] v22 ^ 0x1CE2AAE7BDC1[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_366;
        }
        if (Rh.class == 0) {
            // goto LABEL_366;
        }
        if (Rh.r == 0) {
            // goto LABEL_366;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_366;
        }
        v398 = Rh.r(v22 ^ 0x1CE2AAE7BDC1);
        if (Object.class == 0) {
            // goto LABEL_366;
        }
        // goto LABEL_366;
        if (arg0[0] == 0) {
            // goto LABEL_363;
        }
        arg0[0][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_366;
        }
        if (Long.class == 0) {
            // goto LABEL_366;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_366;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_366;
        }
        v77 = Long.valueOf(v22 ^ 0x34D0C65D8230);
        // [invalid target] v22 ^ 0x34D0C65D8230[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_366;
        }
        if (Rh.class == 0) {
            // goto LABEL_366;
        }
        if (Rh.B == 0) {
            // goto LABEL_366;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_366;
        }
        v397 = Rh.B(v22 ^ 0x34D0C65D8230);
        if (O5.class == 0) {
            // goto LABEL_366;
        }
        if (self.K == 0) {
            // goto LABEL_366;
        }
        if (arg0[0] == 0) {
            // goto LABEL_363;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_366;
        }
        v404 = arg0[0].K();
        if (ArrayList.class == 0) {
            // goto LABEL_366;
        }
        v84 = new ArrayList();
        if (v84 == 0) {
            // goto LABEL_366;
        }
        if (self. >= init>) {
            // goto LABEL_366;
        }
        if (v84 == 0) {
            // label LABEL_363:
            // label LABEL_364:
            // goto LABEL_366;
        }
        super.<init>(v404);
        if (NativeSupport.hasException()) {
            // goto LABEL_366;
        }
        if (((int)v404) <= 0) {
            // goto LABEL_343;
        }
        v424 = v22 ^ 0x1B63DF301517;
        if (v22 >= 0) {
            v87 = -(v22 != 0);
        }
        v393 = 0;
        // label LABEL_98:
        if (Object.class == 0) {
            // goto LABEL_164;
        }
        // goto LABEL_164;
        if (Long.class == 0) {
            // goto LABEL_164;
        }
        if (Long.class == 0) {
            // goto LABEL_164;
        }
        v98 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_161;
        }
        if ((NativeSupport.hasException()) || (, v99 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+4), , , v424[0] = /*value unresolved*/ null, NativeSupport.hasException())) {
            // label LABEL_165:
            v168 = env;
            if ((NativeSupport.raw(a1, v166, IllegalStateException.class)) == 0) {
                // goto LABEL_296;
            }
            // label LABEL_215:
            if (((int)(NativeSupport.raw(64893, v392))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_366;
                }
                if (lookup == 0) {
                    // goto LABEL_366;
                }
                v227 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_366;
                }
                // goto LABEL_366;
                if (Class.class == 0) {
                    // goto LABEL_366;
                }
                v229 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_366;
                }
                v229[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_366;
                }
                v229[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_366;
                }
                v229[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_366;
                }
                v236 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_366;
                }
                // goto LABEL_366;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_366;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_366;
                }
                v227.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_366;
                }
                // goto LABEL_366;
                if (Class.class == 0) {
                    // goto LABEL_366;
                }
                v241 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_366;
                }
                v241[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_366;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_366;
                }
                v241[1] = Long.TYPE;
                v241[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_366;
                }
                v250 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_366;
                }
                if (Object.class == 0) {
                    // goto LABEL_366;
                }
                v252 = new Object[3];
                v252[0] = v227;
                v252[1] = "\u00b5";
                v252[2] = v250;
                if (InternalUtil.class == 0) {
                    // goto LABEL_366;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_366;
                }
                v392 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_366;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_366;
                }
                v392 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_366;
                }
                v258 = NewGlobalRef(v392);
                // label LABEL_283:
                v392 = sub_46EF4360ED20(a1, 64893, v258);
            }
            // label LABEL_284:
            v297 = new Object[3];
            v297[0] = v166;
            v302 = Long.valueOf();
            v297[1] = v302;
            v303 = Long.valueOf();
            v297[2] = v303;
            v307 = InternalUtil.invokeSpread();
            if (v307 != 0) {
                Throw();
                // goto LABEL_366;
            }
            // goto LABEL_363;
            // label LABEL_366:
            if (0 != 0) {
                PopLocalFrame(0, arg0[0], v398);
            }
            return null;
            // goto LABEL_295;
        }
        if (0xA8AAEAA2FC64C7B9 == 0) {
            // label LABEL_162:
            v165 = env;
            if (NullPointerException.class == 0) {
                v163 = NativeSupport.raw(a1);
                // label LABEL_213:
                v168 = env;
                if ((NativeSupport.raw(a1, v163, IllegalStateException.class)) != 0) {
                    // goto LABEL_215;
                }
                // label LABEL_296:
                Throw(v163);
                // goto LABEL_366;
                // label LABEL_295:
                NativeSupport.raw(a1);
                // goto LABEL_296;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_164:
            v163 = NativeSupport.exceptionOccurred();
            // goto LABEL_213;
        }
        0xA8AAEAA2FC64C7B9[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_165;
        }
        if (Rh.class == 0) {
            // goto LABEL_164;
        }
        if (Rh.class == 0) {
            // goto LABEL_164;
        }
        v98 = env;
        if (Rh.Y == 0) {
            // label LABEL_161:
            v163 = NativeSupport.raw(a1);
            // goto LABEL_213;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_165;
        }
        if (List.class == 0) {
            // goto LABEL_164;
        }
        if (self.add == 0) {
            // goto LABEL_164;
        }
        if (v307 == 0) {
            // goto LABEL_162;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_165;
        }
        if (v87 >= 0) {
            v403 = v307.add(NativeSupport.raw(a1, Rh.class, Rh.Y, stack+1));
            // goto LABEL_120;
        }
        while (1) {
            if (v406 != 0) {
                // goto LABEL_347;
            }
            v110 = (0 + 1) | (0 & 0xFFFFFFFF00000000);
            v403 = 0;
            // label LABEL_120:
            if (((int)v403) == 0) {
                v117 = v393 + 1;
                if (((int)(v393 + 1)) >= 0x100) {
        }
                v393 = 0;
                if (((int)v404) > ((int)v110)) {
                    // goto LABEL_98;
                }
                // goto LABEL_343;
            }
            if (v87 < 0) {
                break;
            }
            if (((int)(v393 + 1)) >= 0x100) {
            } else {
                ++v111;
            }
        }
        if (((int)(NativeSupport.raw(64894, v392))) != 0) {
            // goto LABEL_198;
        }
        if (Object.class == 0) {
            // goto LABEL_211;
        }
        if (lookup == 0) {
            // goto LABEL_211;
        }
        v172 = Object.lookup();
        // goto LABEL_211;
        v174 = env;
        if (Class.class == 0) {
            // goto LABEL_246;
        }
        v175 = NativeSupport.raw(a1, 3, Class.class, 0);
        v174 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_246;
        }
        NativeSupport.raw(a1, v175, 0, MethodHandles.Lookup.class);
        v174 = env;
        if (String.class == 0) {
            // goto LABEL_246;
        }
        NativeSupport.raw(a1, v175, 1, String.class);
        v174 = env;
        if (MethodType.class == 0) {
            // goto LABEL_246;
        }
        NativeSupport.raw(a1, v175, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_211;
        }
        v182 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_211;
        }
        // goto LABEL_211;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_211;
        }
        v184 = env;
        if (self.findStatic == 0) {
            v224 = NativeSupport.raw(a1);
            // goto LABEL_247;
        }
        NativeSupport.raw(a1, "a");
        v404 = v172.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_211;
        }
        if (Boolean.class == 0) {
            // goto LABEL_211;
        }
        v190 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_245;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v174 = env;
        if (Class.class == 0) {
            // label LABEL_246:
            v224 = NativeSupport.raw(a1);
            // label LABEL_247:
            v168 = env;
            if (IllegalStateException.class == 0) {
                // goto LABEL_295;
            }
            if ((NativeSupport.raw(a1, v224, IllegalStateException.class)) == 0) {
                // goto LABEL_296;
            }
            // label LABEL_254:
            if (((int)(NativeSupport.raw(64895, v392))) != 0) {
                // goto LABEL_284;
            }
            v265 = Object.lookup();
            v267 = new Class[3];
            v267[0] = MethodHandles.Lookup.class;
            v267[1] = String.class;
            v267[2] = MethodType.class;
            v274 = MethodType.methodType();
            v265.findStatic();
            v279 = new Class[3];
            v279[0] = Object.class;
            v279[1] = Long.TYPE;
            v279[2] = Long.TYPE;
            v288 = MethodType.methodType();
            v290 = new Object[3];
            v290[0] = v265;
            v290[1] = "\u00b5";
            v290[2] = v288;
            v392 = InternalUtil.invokeMethodHandle();
            v392 = InternalUtil.spreadOf();
            v258 = NewGlobalRef(v392);
            // goto LABEL_283;
            // goto LABEL_366;
        }
        v192 = NativeSupport.raw(a1, 2, Class.class, 0);
        if (Long.class == 0) {
            // goto LABEL_211;
        }
        v190 = env;
        if (Long.TYPE == 0) {
            // label LABEL_245:
            v224 = NativeSupport.raw(a1);
            // goto LABEL_247;
        }
        v197 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v192[0] = v197;
        v192[1] = Long.TYPE;
        // label LABEL_211:
        v224 = NativeSupport.exceptionOccurred();
        // goto LABEL_247;
        v174 = env;
        if (Object.class == 0) {
            // goto LABEL_246;
        }
        v202 = NativeSupport.raw(a1, 3, Object.class, 0, v192, v182);
        v202[0] = v172;
        v202[1] = "\u00b5";
        v202[2] = v200;
        if (InternalUtil.class == 0) {
            // goto LABEL_211;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_211;
        }
        v392 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_211;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_211;
        }
        v392 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_211;
        }
        v208 = NewGlobalRef(v392);
        v392 = sub_46EF4360ED20(a1, 64894, v208);
        // label LABEL_198:
        v210 = env;
        if (Object.class == 0) {
            v262 = NativeSupport.raw(a1);
            // goto LABEL_252;
        }
        v211 = NativeSupport.raw(a1, 2, Object.class, 0);
        // label LABEL_251:
        v262 = NativeSupport.exceptionOccurred();
        // label LABEL_252:
        v168 = env;
        if (IllegalStateException.class == 0) {
            // goto LABEL_295;
        }
        if ((NativeSupport.raw(a1, v262, IllegalStateException.class)) == 0) {
            // goto LABEL_296;
        }
        // goto LABEL_254;
        v217 = v213.method();
        v211[0] = v217;
        if (NativeSupport.hasException()) {
            // goto LABEL_211;
        }
        v218 = InternalUtil.class.method();
        v211[1] = v218;
        if (NativeSupport.hasException()) {
            // goto LABEL_211;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_251;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_251;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_251;
        }
        v222 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_211;
        }
        if (Boolean.class == 0) {
            // goto LABEL_251;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_251;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_211;
        }
        if (v22 > 0) {
        }
        if (((int)(NativeSupport.raw(64896, v392))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_366;
            }
            if (lookup == 0) {
                // goto LABEL_366;
            }
            v309 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_366;
            }
            // goto LABEL_366;
            if (Class.class == 0) {
                // goto LABEL_366;
            }
            v311 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_366;
            }
            v311[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_366;
            }
            v311[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_366;
            }
            v311[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_366;
            }
            v318 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_366;
            }
            // goto LABEL_366;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_366;
            }
            if (self.findStatic == 0) {
                // goto LABEL_366;
            }
            v395 = v309.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_366;
            }
            if (Void.class == 0) {
                // goto LABEL_366;
            }
            if (Void.TYPE == 0) {
                // goto LABEL_366;
            }
            if (Class.class == 0) {
                // goto LABEL_366;
            }
            v326 = new Class[3];
            if (Boolean.class == 0) {
                // goto LABEL_366;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_366;
            }
            v326[0] = Boolean.TYPE;
            if (Long.class == 0) {
                // goto LABEL_366;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_366;
            }
            v326[1] = Long.TYPE;
            v326[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_366;
            }
            v338 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_366;
            }
            if (Object.class == 0) {
                // goto LABEL_366;
            }
            v340 = new Object[3];
            v340[0] = v309;
            v340[1] = "\u00b5";
            v340[2] = v338;
            if (InternalUtil.class == 0) {
                // goto LABEL_366;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_366;
            }
            v392 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_366;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_366;
            }
            v392 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_366;
            }
            v346 = NewGlobalRef(v392);
            v392 = sub_46EF4360ED20(a1, 64896, v346);
        }
        if (Object.class == 0) {
            // goto LABEL_366;
        }
        v348 = new Object[3];
        if (Boolean.class == 0) {
            // goto LABEL_366;
        }
        if (Boolean.valueOf == 0) {
            // goto LABEL_366;
        }
        v352 = Boolean.valueOf();
        v348[0] = v352;
        if (NativeSupport.hasException()) {
            // goto LABEL_366;
        }
        if (Long.class == 0) {
            // goto LABEL_366;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_366;
        }
        v357 = Long.valueOf();
        v348[1] = v357;
        if (NativeSupport.hasException()) {
            // goto LABEL_366;
        }
        v358 = Long.valueOf();
        v348[2] = v358;
        if (NativeSupport.hasException()) {
            // goto LABEL_366;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_366;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_366;
        }
        InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_366;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_366;
        }
        // label LABEL_343:
        if (O5.class == 0) {
            // goto LABEL_366;
        }
        if (self.y == 0) {
            // goto LABEL_366;
        }
        if (arg0 == 0) {
            // goto LABEL_363;
        }
        arg0.y();
        if (NativeSupport.hasException()) {
            // goto LABEL_366;
        }
        // label LABEL_347:
        if (v.class == 0) {
            // goto LABEL_366;
        }
        v375 = new v();
        if (v375 == 0) {
            // goto LABEL_366;
        }
        if (c.class == 0) {
            // goto LABEL_366;
        }
        if (self.c == 0) {
            // goto LABEL_366;
        }
        if (v396 == 0) {
            // goto LABEL_363;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_366;
        }
        if (self. >= init>) {
            // goto LABEL_366;
        }
        if (v375 == 0) {
            // goto LABEL_363;
        }
        super.<init>(v397, 0, v396.c(), v398);
        if (NativeSupport.hasException()) {
            // goto LABEL_366;
        }
        if (fg.class == 0) {
            // goto LABEL_366;
        }
        v381 = new fg();
        if (v381 == 0) {
            // goto LABEL_366;
        }
        if (self. >= init>) {
            // goto LABEL_366;
        }
        if (v381 == 0) {
            // goto LABEL_363;
        }
        super.<init>(v393, v375, v396, v84, stack[6]);
        if (NativeSupport.hasException()) {
            // goto LABEL_366;
        }
        if (0 != 0) {
            PopLocalFrame(v381);
        }
    }

    // native EA: 0x46ef3fdc9de0  (([Ljava/lang/Object;)La/W8;)
    // lift confidence: low
    static W8 f(Object[] arg0) {
            byte v12;
            long v19;
            long v20;
            long v25;
            long v28;
            long v34;
            long v35;
            long v36;
            long v40;
            int v42;
            long v51;
            int v53;
            long v60;
            long v63;
            long v68;
            long v85;
            long v87;
            long v93;
            long v103;
            long v104;
            long v105;
            long v107;
            long v109;
            long v114;
            long v115;
            long v119;
            long v121;
            long v123;
            long v130;
            long v135;
            long v144;
            long v146;
            long v152;
            int v156;
            int v158;
            int v161;
            long v180;
            long v185;
            long v197;
            int v200;
            long v204;
            long v209;
            long v210;
            long v215;
            long v216;
            long v222;
            long v223;
            long v227;
            long v230;
            long v232;
            long v235;
            long v239;
            long v241;
            long v247;
            long v249;
            long v253;
            long v258;
            long v261;
            long v263;
            long v269;
            long v271;
            long v275;
            long v281;
            long v282;
            long v287;
            long v288;
            long v291;
            long v295;
            long v300;
            long v301;
            long v305;
            long v307;
            long v309;
            long v316;
            long v321;
            long v330;
            long v332;
            long v338;
            long v340;
            long v342;
            long v349;
            long v357;
            long v362;
            long v365;
            long v367;
            long v373;
            long v381;
            long v382;
            long v383;
            long v384;
            long v388;
            long v389;
            long v390;
            long v392;
            long v393;
            long v394;
            long v395;

        v384 = 0;
        if (arg0 == 0) {
            // label LABEL_311:
            // label LABEL_312:
            // goto LABEL_313;
            // goto LABEL_314;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_312;
        }
        if (O5.class == 0) {
            // goto LABEL_314;
        }
        if ((arg0[0] instanceof O5) == 0) {
            // label LABEL_8:
            // goto LABEL_312;
        }
        v384 = 1;
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        if (Long.class == 0) {
            // goto LABEL_314;
        }
        v12 = arg0[1] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_8;
        }
        if (Long.class == 0) {
            // goto LABEL_314;
        }
        if (self.longValue == 0) {
            // goto LABEL_314;
        }
        if (arg0[1] == 0) {
            // goto LABEL_311;
        }
        v383 = arg0[1].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_314;
        }
        if (Rh.class == 0) {
            // goto LABEL_314;
        }
        if (Rh.a == 0) {
            // goto LABEL_314;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_314;
        }
        v19 = Rh.a ^ v383;
        v20 = (Rh.a ^ v383) ^ 0x40A8E4353F71;
        if (O5.class == 0) {
            // goto LABEL_314;
        }
        if (self.K == 0) {
            // goto LABEL_314;
        }
        if (arg0[0] == 0) {
            // goto LABEL_311;
        }
        v382 = arg0[0].K();
        if (NativeSupport.hasException()) {
            // goto LABEL_314;
        }
        if (ArrayList.class == 0) {
            // goto LABEL_314;
        }
        v25 = new ArrayList();
        if (v25 == 0) {
            // goto LABEL_314;
        }
        v384 = v382;
        if (self. >= init>) {
            // goto LABEL_314;
        }
        if (v25 == 0) {
            // goto LABEL_311;
        }
        super.<init>(v384);
        if (NativeSupport.hasException()) {
            // goto LABEL_314;
        }
        if (((int)(NativeSupport.raw(64891, v381))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_314;
            }
            if (lookup == 0) {
                // goto LABEL_314;
            }
            v388 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_314;
            }
            // goto LABEL_314;
            if (Class.class == 0) {
                // goto LABEL_314;
            }
            v60 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_314;
            }
            v63 = env;
            NativeSupport.raw(a1, v60, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_314;
            }
            v60[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_314;
            }
            v60[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_314;
            }
            v68 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_314;
            }
            if (Rh.class == 0) {
                // goto LABEL_314;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_314;
            }
            if (self.findStatic == 0) {
                // goto LABEL_314;
            }
            v388 = v388.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_314;
            }
            if (Integer.class == 0) {
                // goto LABEL_314;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_314;
            }
            if (Class.class == 0) {
                // goto LABEL_314;
            }
            v392 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_314;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_314;
            }
            v392[0] = Long.TYPE;
            v392[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_314;
            }
            v85 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_314;
            }
            if (Object.class == 0) {
                // goto LABEL_314;
            }
            v87 = new Object[3];
            v87[0] = v388;
            v87[1] = "\u00b5";
            v87[2] = v85;
            if (InternalUtil.class == 0) {
                // goto LABEL_314;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_314;
            }
            v381 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_314;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_314;
            }
            v381 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_314;
            }
            v93 = NewGlobalRef(v381);
            v381 = sub_46EF4360ED20(a1, 64891, v93);
        }
        if (Object.class == 0) {
            // goto LABEL_314;
        }
        v28 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_314;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_314;
        }
        v34 = Long.valueOf();
        v35 = env;
        NativeSupport.raw(a1, v28, 0, v34);
        if (NativeSupport.hasException()) {
            // goto LABEL_314;
        }
        v36 = Long.valueOf();
        v28[1] = v36;
        if (NativeSupport.hasException()) {
            // goto LABEL_314;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_314;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_314;
        }
        v40 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_314;
        }
        if (Integer.class == 0) {
            // goto LABEL_314;
        }
        if (self.intValue == 0) {
            // goto LABEL_314;
        }
        v382 = v40.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_314;
        }
        v392 = v382;
        v383 = v382;
        if (v382 <= 0) {
            // label LABEL_90:
            if (O5.class == 0) {
                // goto LABEL_314;
            }
            if (self.K == 0) {
                // goto LABEL_314;
            }
            if (arg0[0] == 0) {
                // goto LABEL_210;
            }
            v382 = arg0[0].K();
            if (NativeSupport.hasException()) {
                // goto LABEL_314;
            }
            // goto LABEL_204;
        }
        v395 = (int)(-v382);
        while (1) {
            v390 = 0;
            v394 = 1;
            if (v19 <= 0) {
                // goto LABEL_141;
            }
            if (O5.class == 0) {
                // goto LABEL_97;
            }
            if (self.i == 0) {
                // goto LABEL_97;
            }
            if (arg0[0] == 0) {
                break;
            }
            v383 = arg0[0].i();
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
            if (UUID.class == 0) {
                // goto LABEL_97;
            }
            if (UUID.class == 0) {
                // goto LABEL_97;
            }
            v51 = env;
            if (UUID.fromString == 0) {
                v104 = NativeSupport.raw(a1);
                // goto LABEL_98;
            }
            v383 = NativeSupport.raw(a1, UUID.class, UUID.fromString, v383);
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
            if (List.class == 0) {
                // goto LABEL_97;
            }
            if (self.add == 0) {
                // goto LABEL_97;
            }
            if (v25 == 0) {
                break;
            }
            v382 = v25.add(v383);
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
            v382 = v392;
            if (((int)v392) != 0) {
                // label LABEL_204:
                if (ArrayList.class == 0) {
                    // goto LABEL_314;
                }
                v204 = new ArrayList();
                if (v204 == 0) {
                    // goto LABEL_314;
                }
                v384 = 0;
                if (self. >= init>) {
                    // goto LABEL_314;
                }
                if (v204 == 0) {
                    // goto LABEL_210;
                }
                super.<init>(v384);
                if (NativeSupport.hasException()) {
                    // goto LABEL_314;
                }
                // label LABEL_141:
                v394 = 0;
                v158 = -(v19 != 0);
                if (v19 < 0) {
                }
                v393 = 1;
                if (v19 > 0) {
                }
                // label LABEL_146:
                v383 = v394;
                if (0 < ((int)v394)) {
                    // goto LABEL_153;
                }
                while (1) {
                    v383 = __PAIR64__((int)(v19 >>> 32), 1);
                    if (v19 > 0) {
                        break;
                    }
                    if ((0 + 1) >= 0x100) {
                    } else {
                        v161 = 0 + 1;
                    }
                    // label LABEL_153:
                    if (O5.class == 0) {
                        // goto LABEL_314;
                    }
                    if (self.i == 0) {
                        // goto LABEL_314;
                    }
                    if (arg0[0] == 0) {
                        // goto LABEL_311;
                    }
                    v382 = arg0[0].i();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_314;
                    }
                    if (UUID.class == 0) {
                        // goto LABEL_314;
                    }
                    if (UUID.fromString == 0) {
                        // goto LABEL_314;
                    }
                    v382 = UUID.fromString(v382);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_314;
                    }
                    v382 = (int)v393;
                    if (v19 < 0) {
                        // label LABEL_213:
                        // goto LABEL_214;
                    }
                    v382 = v392;
                    if (O5.class == 0) {
                        // goto LABEL_314;
                    }
                    if (self.Q == 0) {
                        // goto LABEL_314;
                    }
                    if (arg0[0] == 0) {
                        // goto LABEL_288;
                    }
                    v383 = arg0[0].Q();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_314;
                    }
                    if (arg0[0] == 0) {
                        // goto LABEL_288;
                    }
                    v383 = arg0[0].Q();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_314;
                    }
                    if (self.b == 0) {
                        // goto LABEL_314;
                    }
                    if (arg0[0] == 0) {
                        // goto LABEL_288;
                    }
                    v383 = arg0[0].b();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_314;
                    }
                    v383 = arg0[0].b();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_314;
                    }
                    if (((int)v382) != 0) {
                        // goto LABEL_213;
                    }
                    if (v.class == 0) {
                        // goto LABEL_314;
                    }
                    v180 = new v();
                    if (v180 == 0) {
                        // goto LABEL_314;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_314;
                    }
                    // goto LABEL_314;
                    if (Long.class == 0) {
                        // goto LABEL_314;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_314;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_314;
                    }
                    v185 = Long.valueOf(v20);
                    v20[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_314;
                    }
                    if (arg0[0] == 0) {
                        // goto LABEL_288;
                    }
                    arg0[0][0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_314;
                    }
                    if (Rh.class == 0) {
                        // goto LABEL_314;
                    }
                    if (Rh.x == 0) {
                        // goto LABEL_314;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_314;
                    }
                    if (v.class == 0) {
                        // goto LABEL_314;
                    }
                    if (self. >= init>) {
                        // goto LABEL_314;
                    }
                    if (v180 == 0) {
                        // goto LABEL_288;
                    }
                    super.<init>(v383);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_314;
                    }
                    v382 = v392;
                    if (ad.class == 0) {
                        // goto LABEL_314;
                    }
                    v197 = new ad();
                    if (v197 == 0) {
                        // goto LABEL_314;
                    }
                    if (self. >= init>) {
                        // goto LABEL_314;
                    }
                    if (v197 == 0) {
                        // goto LABEL_288;
                    }
                    super.<init>(v382);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_314;
                    }
                    if (List.class == 0) {
                        // goto LABEL_314;
                    }
                    if (self.add == 0) {
                        // goto LABEL_314;
                    }
                    if (v204 == 0) {
                        // goto LABEL_288;
                    }
                    v383 = v204.add(v197);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_314;
                    }
                    v200 = 0 + 1;
                    if (((int)v382) == 0) {
                        v156 = v161 + 1;
                        if (((int)(v161 + 1)) >= 0x100) {
                        }
                        // goto LABEL_146;
                    }
                }
                if (O5.class == 0) {
                    // goto LABEL_314;
                }
                if (self.y == 0) {
                    // goto LABEL_314;
                }
                if (v382 == 0) {
                    // label LABEL_288:
                    // goto LABEL_313;
                    // goto LABEL_314;
                }
                v382.y();
                if (NativeSupport.hasException()) {
                    // goto LABEL_314;
                }
                // label LABEL_214:
                v209 = env;
                if (W8.class == 0) {
                    v105 = NativeSupport.raw(a1);
                    v291 = env;
                    if (IllegalStateException.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_294;
                    }
                    if ((NativeSupport.raw(a1, v105, IllegalStateException.class)) == 0) {
                        // goto LABEL_294;
                    }
                    // label LABEL_300:
                    if (((int)(NativeSupport.raw(64904, v381))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_314;
                        }
                        if (lookup == 0) {
                            // goto LABEL_314;
                        }
                        v307 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_314;
                        }
                        // goto LABEL_314;
                        if (Class.class == 0) {
                            // goto LABEL_314;
                        }
                        v309 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_314;
                        }
                        v309[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_314;
                        }
                        v309[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_314;
                        }
                        v309[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_314;
                        }
                        v316 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_314;
                        }
                        // goto LABEL_314;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_314;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_314;
                        }
                        v307.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_314;
                        }
                        // goto LABEL_314;
                        if (Class.class == 0) {
                            // goto LABEL_314;
                        }
                        v321 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_314;
                        }
                        v321[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_314;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_314;
                        }
                        v321[1] = Long.TYPE;
                        v321[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_314;
                        }
                        v330 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_314;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_314;
                        }
                        v332 = new Object[3];
                        v332[0] = v307;
                        v332[1] = "\u00b5";
                        v332[2] = v330;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_314;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_314;
                        }
                        v381 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_314;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_314;
                        }
                        v381 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_314;
                        }
                        v338 = NewGlobalRef(v381);
                        v381 = sub_46EF4360ED20(a1, 64904, v338);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_314;
                    }
                    v295 = new Object[3];
                    v295[0] = v105;
                    if (Long.class == 0) {
                        // goto LABEL_314;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_314;
                    }
                    v300 = Long.valueOf();
                    v295[1] = v300;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_314;
                    }
                    v301 = Long.valueOf();
                    v295[2] = v301;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_314;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_314;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_314;
                    }
                    v305 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_314;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_314;
                    }
                    if (v305 != 0) {
                        // goto LABEL_111;
                    }
                    // goto LABEL_311;
                }
                v210 = NativeSupport.raw(a1, W8.class);
                if (v210 == 0) {
                    // goto LABEL_297;
                }
                if (W8.class == 0) {
                    // goto LABEL_297;
                }
                if (W8.class == 0) {
                    // goto LABEL_297;
                }
                if (self. >= init>) {
                    // goto LABEL_297;
                }
                if (v210 == 0) {
                    v247 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_297;
                    // goto LABEL_375;
                }
                super.<init>(v204);
                if (NativeSupport.hasException()) {
                    // goto LABEL_297;
                }
                v383 = (int)v393;
                if (v19 < 0) {
                    // goto LABEL_378;
                }
                if (((int)(NativeSupport.raw(64899, v381))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_297;
                    }
                    if (lookup == 0) {
                        // goto LABEL_297;
                    }
                    v340 = Object.lookup();
                    // goto LABEL_297;
                    v215 = env;
                    if (Class.class == 0) {
                        // goto LABEL_376;
                    }
                    v342 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v215 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_376;
                    }
                    NativeSupport.raw(a1, v342, 0, MethodHandles.Lookup.class);
                    v215 = env;
                    if (String.class == 0) {
                        // goto LABEL_376;
                    }
                    NativeSupport.raw(a1, v342, 1, String.class);
                    v215 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_376;
                    }
                    NativeSupport.raw(a1, v342, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_297;
                    }
                    v349 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_297;
                    }
                    // goto LABEL_297;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_297;
                    }
                    v241 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_381;
                    }
                    NativeSupport.raw(a1, "a");
                    v389 = v340.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_297;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_297;
                    }
                    v247 = env;
                    if (Boolean.TYPE == 0) {
                        // goto LABEL_375;
                    }
                    NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                    v215 = env;
                    if (Class.class == 0) {
                        // goto LABEL_376;
                    }
                    v357 = NativeSupport.raw(a1, 2, Class.class, 0);
                    if (Long.class == 0) {
                        // goto LABEL_297;
                    }
                    v247 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_375;
                    }
                    v362 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v357[0] = v362;
                    v357[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_297;
                    }
                    v365 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_297;
                    }
                    v215 = env;
                    if (Object.class == 0) {
                        // goto LABEL_376;
                    }
                    v367 = NativeSupport.raw(a1, 3, Object.class, 0, v357, v349);
                    v367[0] = v340;
                    v367[1] = "\u00b5";
                    v367[2] = v365;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_297;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_297;
                    }
                    v381 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_297;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_297;
                    }
                    v381 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_297;
                    }
                    v373 = NewGlobalRef(v381);
                    v381 = sub_46EF4360ED20(a1, 64899, v373);
                }
                v215 = env;
                if (Object.class == 0) {
                    // goto LABEL_376;
                }
                v216 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Long.class == 0) {
                    // goto LABEL_297;
                }
                if (Long.class == 0) {
                    // goto LABEL_297;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_297;
                }
                v222 = Long.valueOf();
                v216[0] = v222;
                if (NativeSupport.hasException()) {
                    // goto LABEL_297;
                }
                v223 = Long.valueOf();
                v216[1] = v223;
                if (NativeSupport.hasException()) {
                    // goto LABEL_297;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_297;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_297;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_297;
                }
                v227 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_297;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_297;
                }
                if (self.booleanValue == 0) {
                    // goto LABEL_297;
                }
                v383 = (int)(v227.booleanValue());
                if (NativeSupport.hasException()) {
                    // goto LABEL_297;
                }
                if (((int)v383) == 0) {
                    // goto LABEL_378;
                }
                v383 = v392 + 1;
                if (((int)(NativeSupport.raw(64901, v381))) != 0) {
                    // label LABEL_268:
                    v215 = env;
                    v271 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v275 = Integer.valueOf();
                    v271[0] = v275;
                    v281 = Long.valueOf();
                    v271[1] = v281;
                    v282 = Long.valueOf();
                    v271[2] = v282;
                    InternalUtil.invokeSpread();
                    v287 = env;
                    if (NativeSupport.hasException()) {
                        v288 = NativeSupport.raw(a1);
                        // goto LABEL_298;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        // label LABEL_378:
                        if (0 != 0) {
                            PopLocalFrame(v210);
                        }
                        return null;
                    }
                    // goto LABEL_297;
                    // goto LABEL_376;
                }
                // label LABEL_297:
                v288 = NativeSupport.exceptionOccurred();
                // goto LABEL_298;
                v215 = env;
                if (Class.class == 0) {
                    // goto LABEL_376;
                }
                v232 = NativeSupport.raw(a1, 3, Class.class, 0);
                v215 = env;
                // label LABEL_376:
                v288 = NativeSupport.raw(a1);
                // goto LABEL_298;
                NativeSupport.raw(a1, v232, 2, v235);
                if (methodType == 0) {
                    // goto LABEL_297;
                }
                v239 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_297;
                }
                // goto LABEL_297;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_297;
                }
                v241 = env;
                NativeSupport.raw(a1, "a");
                v389 = v230.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_297;
                }
                if (Void.class == 0) {
                    // goto LABEL_297;
                }
                v247 = env;
                NativeSupport.raw(a1, Void.class, Void.TYPE);
                v215 = env;
                if (Class.class == 0) {
                    // goto LABEL_376;
                }
                v249 = NativeSupport.raw(a1, 3, Class.class, 0);
                if (Integer.class == 0) {
                    // goto LABEL_297;
                }
                v247 = env;
                v253 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v249[0] = v253;
                if (Long.class == 0) {
                    // goto LABEL_297;
                }
                v247 = env;
                v258 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v249[1] = v258;
                v249[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_297;
                }
                v261 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_297;
                }
                v215 = env;
                v263 = NativeSupport.raw(a1, 3, Object.class, 0, v249, v239);
                v263[0] = v230;
                v263[1] = "\u00b5";
                v263[2] = v261;
                v381 = InternalUtil.invokeMethodHandle();
                v381 = InternalUtil.spreadOf();
                v269 = NewGlobalRef(v381);
                v381 = sub_46EF4360ED20(a1, 64901, v269);
                // goto LABEL_268;
                // goto LABEL_297;
                // goto LABEL_376;
                // label LABEL_375:
                v288 = NativeSupport.raw(a1);
                // goto LABEL_298;
                // label LABEL_381:
                v288 = NativeSupport.raw(a1);
                // label LABEL_298:
                v107 = env;
                if (IllegalStateException.class == 0) {
                    // goto LABEL_317;
                }
                if ((NativeSupport.raw(a1, v288, IllegalStateException.class)) != 0) {
                    // goto LABEL_300;
                }
                // goto LABEL_294;
            }
            v382 = 0;
            if (((int)arg0) >= 0xFF) {
            } else {
                v53 = arg0 + 1;
            }
            v382 = v394;
            v383 = v382;
            v388 = (v383 + v394) + 1;
            v42 = v394 + 1;
            if ((((int)v383) + ((int)v394)) == 0) {
                // goto LABEL_90;
            }
        }
        v103 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_97:
            v104 = NativeSupport.exceptionOccurred();
        } else {
            v104 = NativeSupport.raw(a1);
        }
        // label LABEL_98:
        v107 = env;
        if (IllegalStateException.class == 0) {
            // label LABEL_317:
            NativeSupport.raw(a1);
            // goto LABEL_294;
        }
        if ((NativeSupport.raw(a1, v104, IllegalStateException.class)) == 0) {
            // label LABEL_294:
            Throw(v104);
            // goto LABEL_314;
        }
        if (((int)(NativeSupport.raw(64892, v381))) != 0) {
            // label LABEL_101:
            if (Object.class == 0) {
                // goto LABEL_314;
            }
            v109 = new Object[3];
            v109[0] = v104;
            if (Long.class == 0) {
                // goto LABEL_314;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_314;
            }
            v114 = Long.valueOf();
            v109[1] = v114;
            if (NativeSupport.hasException()) {
                // goto LABEL_314;
            }
            v115 = Long.valueOf();
            v109[2] = v115;
            if (NativeSupport.hasException()) {
                // goto LABEL_314;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_314;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_314;
            }
            v119 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_314;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_314;
            }
            if (v119 != 0) {
                // label LABEL_111:
                Throw();
                // goto LABEL_314;
            }
            // label LABEL_210:
            // label LABEL_313:
        } else {
            v121 = Object.lookup();
            v123 = new Class[3];
            v123[0] = MethodHandles.Lookup.class;
            v123[1] = String.class;
            v123[2] = MethodType.class;
            v130 = MethodType.methodType();
            v121.findStatic();
            v135 = new Class[3];
            v135[0] = Object.class;
            v135[1] = Long.TYPE;
            v135[2] = Long.TYPE;
            v144 = MethodType.methodType();
            v146 = new Object[3];
            v146[0] = v121;
            v146[1] = "\u00b5";
            v146[2] = v144;
            v381 = InternalUtil.invokeMethodHandle();
            v381 = InternalUtil.spreadOf();
            v152 = NewGlobalRef(v381);
            v381 = sub_46EF4360ED20(a1, 64892, v152);
            // goto LABEL_101;
        }
        // label LABEL_314:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3fdce4b0  ((JLa/O5;)La/c;)
    // lift confidence: low
    static c I(long arg0, O5 arg1) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            int v26;
            long v35;
            long v38;
            long v46;
            long v54;
            long v60;
            long v63;
            long v65;
            long v71;
            long v74;
            long v75;
            long v78;
            long v81;
            long v82;
            long v88;
            long v89;
            long v93;
            byte v94;
            long v96;
            long v97;
            long v100;
            long v103;
            long v107;
            long v109;
            long v114;
            long v115;
            long v120;
            long v122;
            long v125;
            long v126;
            long v128;
            long v130;
            long v135;
            long v136;
            long v140;
            long v141;
            long v145;
            long v147;
            long v154;
            long v159;
            long v168;
            long v170;
            long v176;
            long v178;
            long v180;
            long v186;
            long v190;
            long v195;
            long v196;
            long v197;

        v196.m256i_i64[0] = Rh.a;
        v10 = v196.m256i_i64[0] ^ arg0;
        v196.m256i_i64[2] = 0x5652EF91E230;
        v196.m256i_i64[0] = 0xF75A568A2BC445CE;
        v196.m256i_i64[1] = v10;
        if (((int)(NativeSupport.raw(64897, v195))) == 0) {
            v35 = Object.lookup();
            v38 = new Class[3];
            v38[0] = MethodHandles.Lookup.class;
            v38[1] = String.class;
            v38[2] = MethodType.class;
            v46 = MethodType.methodType();
            v35.findStatic();
            v54 = new Class[2];
            v60 = GetStaticObjectField(Long.class);
            v54[0] = v60;
            v54[1] = Long.TYPE;
            v63 = MethodType.methodType();
            v65 = new Object[3];
            v65[0] = v35;
            v65[1] = "\u00b5";
            v65[2] = v63;
            v195 = InternalUtil.invokeMethodHandle();
            v195 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v195);
            v195 = sub_46EF4360ED20(a1, 64897, v71);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v196.m256i_i32[0] = v22.intValue();
        v196.m256i_i64[0] = arg1;
        v196.m256i_i32[2] = v196.m256i_i32[0];
        if (v196.m256i_i32[0] != 0) {
            // label LABEL_18:
            v196.m256i_i64[1] = v10 ^ 0x5652EF91E230;
            *(v196.m256i_u64[1]) = *v196.m256i_i8;
            v196.m256i_i64[0] = v196.m256i_i64[2];
            v196.m256i_i32[4] = 2;
            v196.m256i_i64[2] = new Object[v196.m256i_u32[4]];
            if (v196.m256i_i64[2] == 0) {
                return null;
            }
            *(v196.m256i_u64[2]) = *(v196.m256i_u64[1]);
            v26 = *(v196.m256i_u64[2]);
            v196.m256i_i64[1] = v196.m256i_i64[3];
            v196.m256i_i64[2] = v196.m256i_i64[3];
            v197 = 1;
            v196.m256i_i64[3] = v197;
            if (v196.m256i_i64[1] != 0) {
                *((v26) + 1)[0] = /*value unresolved*/ null;
                *(v196.m256i_u64[1]) = *v196.m256i_i8;
                v196.m256i_i64[0] = v196.m256i_i64[2];
                *(v196.m256i_u64[2]) = *(v196.m256i_u64[1]);
                v196.m256i_i64[1] = v196.m256i_i64[3];
                v196.m256i_i64[2] = Long.valueOf(v196.m256i_u64[2]);
                v196.m256i_i32[6] = 0;
                v196.m256i_i64[2] = v196.m256i_i64[3];
                v196.m256i_i64[3] = v196.m256i_i64[2];
                v196.m256i_i64[1][0] = /*value unresolved*/ null;
                v196.m256i_i64[0] = Rh.r(v196);
                // goto LABEL_90;
            }
            // label LABEL_130:
            return null;
        }
        if (v196.m256i_i64[0] != 0) {
            v196.m256i_i32[0] = (int)(v196.m256i_i64[0].a());
            if (v196.m256i_i32[0] == 0) {
                // label LABEL_90:
                v196.m256i_i64[0] = arg1;
                if (v196.m256i_i64[0] != 0) {
                    v196.m256i_i64[0].y();
                    return null;
                }
                // goto LABEL_130;
            }
            v196.m256i_i64[0] = arg1;
            // goto LABEL_18;
        } else {
            v74 = env;
            if (NullPointerException.class == 0) {
                v75 = NativeSupport.raw(a1);
                // label LABEL_66:
                v78 = env;
                if (IllegalStateException.class != 0) {
                    if ((NativeSupport.raw(a1, v75, IllegalStateException.class)) == 0) {
                        v94 = v75 instanceof IllegalStateException;
                        // label LABEL_116:
                        if (v94 != 0) {
                            v196.m256i_i64[0] = v75;
                            // label LABEL_118:
                            v196.m256i_i64[1] = 0xF75BA012B9129848;
                            v196.m256i_i64[2] = v10;
                            if (((int)(NativeSupport.raw(64900, v195))) == 0) {
                                v145 = Object.lookup();
                                return null;
                                v147 = new Class[3];
                                v147[0] = MethodHandles.Lookup.class;
                                v147[1] = String.class;
                                v147[2] = MethodType.class;
                                v154 = MethodType.methodType();
                                return null;
                                v145.findStatic();
                                return null;
                                v159 = new Class[3];
                                v159[0] = Object.class;
                                v159[1] = Long.TYPE;
                                v159[2] = Long.TYPE;
                                v168 = MethodType.methodType();
                                v170 = new Object[3];
                                v170[0] = v145;
                                v170[1] = "\u00b5";
                                v170[2] = v168;
                                v195 = InternalUtil.invokeMethodHandle();
                                v195 = InternalUtil.spreadOf();
                                v176 = NewGlobalRef(v195);
                                v195 = sub_46EF4360ED20(a1, 64900, v176);
                            }
                            v130 = new Object[3];
                            v130[0] = v196.m256i_i64[0];
                            v135 = Long.valueOf();
                            v130[1] = v135;
                            v136 = Long.valueOf();
                            v130[2] = v136;
                            v140 = InternalUtil.invokeSpread();
                            v196.m256i_i64[0] = v140;
                            if (v196.m256i_i64[0] == 0) {
                                // goto LABEL_130;
                            }
                            v141 = env;
                            // label LABEL_162:
                            NativeSupport.raw(a1);
                            return null;
                        }
                        // label LABEL_161:
                        v141 = env;
                        // goto LABEL_162;
                    }
                    v196.m256i_i64[0] = v75;
                    v196.m256i_i64[1] = 0xF75BA012B9129848;
                    v196.m256i_i64[2] = v10;
                    if (((int)(NativeSupport.raw(64898, v195))) != 0) {
                        // label LABEL_69:
                        v81 = env;
                        v82 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v82[0] = v196.m256i_i64[0];
                        v88 = Long.valueOf();
                        v82[1] = v88;
                        v89 = Long.valueOf();
                        v82[2] = v89;
                        v93 = InternalUtil.invokeSpread();
                        v196.m256i_i64[0] = v93;
                        if (v196.m256i_i64[0] != 0) {
                            Throw();
                        } else {
                            v178 = env;
                            if (NullPointerException.class == 0) {
                                v97 = NativeSupport.raw(a1);
                                // goto LABEL_114;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_88;
                        // goto LABEL_113;
                    }
                    // label LABEL_88:
                    v97 = NativeSupport.exceptionOccurred();
                    // label LABEL_114:
                    v128 = env;
                    if (IllegalStateException.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_161;
                    }
                    v94 = NativeSupport.raw(a1, v97, IllegalStateException.class);
                    // goto LABEL_116;
                    v81 = env;
                    if (Class.class == 0) {
                        // goto LABEL_113;
                    }
                    v100 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v81 = env;
                    // label LABEL_113:
                    v97 = NativeSupport.raw(a1);
                    // goto LABEL_114;
                    NativeSupport.raw(a1, v100, 2, v103);
                    if (methodType == 0) {
                        // goto LABEL_88;
                    }
                    v107 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_88;
                    }
                    // goto LABEL_88;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_88;
                    }
                    v109 = env;
                    if (self.findStatic == 0) {
                        v97 = NativeSupport.raw(a1);
                        // goto LABEL_114;
                    }
                    v190 = NativeSupport.raw(a1, "a");
                    v96.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_88;
                    }
                    v114 = env;
                    v115 = NativeSupport.raw(a1, 3, Class.class, 0, v190, v107, MethodHandles.Lookup.class, v195);
                    v114 = env;
                    NativeSupport.raw(a1, v115, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_112;
                    }
                    v120 = env;
                    if (Long.TYPE == 0) {
                        v126 = NativeSupport.raw(a1);
                        // goto LABEL_177;
                    }
                    v122 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v115[1] = v122;
                    v115[2] = Long.TYPE;
                    // label LABEL_112:
                    // label LABEL_177:
                    if ((v126 instanceof IllegalStateException) == 0) {
                        v141 = env;
                        // goto LABEL_162;
                    }
                    v196.m256i_i64[0] = v126;
                    // goto LABEL_118;
                    v114 = env;
                    v180 = NativeSupport.raw(a1, 3, Object.class, 0, v115);
                    v180[0] = v96;
                    v180[1] = "\u00b5";
                    v180[2] = v125;
                    v195 = InternalUtil.invokeMethodHandle();
                    v195 = InternalUtil.spreadOf();
                    v186 = NewGlobalRef(v195);
                    v195 = sub_46EF4360ED20(a1, 64898, v186);
                    // goto LABEL_69;
                    // goto LABEL_112;
                    v126 = NativeSupport.raw(a1);
                    // goto LABEL_177;
                    NativeSupport.exceptionOccurred();
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_161;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v75 = NativeSupport.exceptionOccurred();
        // goto LABEL_66;
    }

    // native EA: 0x46ef3fdd05e0  ((JLa/O5;)La/Mt;)
    // lift confidence: low
    static Mt s(long arg0, O5 arg1) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            int v27;
            long v36;
            long v39;
            long v47;
            long v55;
            long v61;
            long v64;
            long v66;
            long v72;
            long v74;
            long v75;
            long v78;
            long v81;
            long v82;
            long v88;
            long v89;
            long v93;
            byte v94;
            long v96;
            long v97;
            long v100;
            long v103;
            long v107;
            long v109;
            long v114;
            long v115;
            long v120;
            long v122;
            long v125;
            long v126;
            long v128;
            long v130;
            long v135;
            long v136;
            long v140;
            long v141;
            long v144;
            long v146;
            long v153;
            long v158;
            long v167;
            long v169;
            long v175;
            long v178;
            long v180;
            long v186;
            long v190;
            long v195;
            long v196;
            long v197;

        v196.m256i_i64[0] = Rh.a;
        v10 = v196.m256i_i64[0] ^ arg0;
        v196.m256i_i64[2] = 0x48C592815424;
        v196.m256i_i64[0] = 0x7EBEF797F56C557C;
        v196.m256i_i64[1] = v10;
        if (((int)(NativeSupport.raw(64902, v195))) == 0) {
            v36 = Object.lookup();
            v39 = new Class[3];
            v39[0] = MethodHandles.Lookup.class;
            v39[1] = String.class;
            v39[2] = MethodType.class;
            v47 = MethodType.methodType();
            v36.findStatic();
            v55 = new Class[2];
            v61 = GetStaticObjectField(Long.class);
            v55[0] = v61;
            v55[1] = Long.TYPE;
            v64 = MethodType.methodType();
            v66 = new Object[3];
            v66[0] = v36;
            v66[1] = "\u00b5";
            v66[2] = v64;
            v195 = InternalUtil.invokeMethodHandle();
            v195 = InternalUtil.spreadOf();
            v72 = NewGlobalRef(v195);
            v195 = sub_46EF4360ED20(a1, 64902, v72);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v196.m256i_i32[0] = v22.intValue();
        v196.m256i_i64[0] = arg1;
        v196.m256i_i32[2] = v196.m256i_i32[0];
        if (v196.m256i_i32[0] == 0) {
            // label LABEL_24:
            v196.m256i_i64[1] = v10 ^ 0x48C592815424;
            *(v196.m256i_u64[1]) = *v196.m256i_i8;
            v196.m256i_i64[0] = v196.m256i_i64[2];
            v196.m256i_i32[4] = 2;
            v196.m256i_i64[2] = new Object[v196.m256i_u32[4]];
            if (v196.m256i_i64[2] == 0) {
                return null;
            }
            *(v196.m256i_u64[2]) = *(v196.m256i_u64[1]);
            v27 = *(v196.m256i_u64[2]);
            v196.m256i_i64[1] = v196.m256i_i64[3];
            v196.m256i_i64[2] = v196.m256i_i64[3];
            v197 = 1;
            v196.m256i_i64[3] = v197;
            if (v196.m256i_i64[1] != 0) {
                *((v27) + 1)[0] = /*value unresolved*/ null;
                *(v196.m256i_u64[1]) = *v196.m256i_i8;
                v196.m256i_i64[0] = v196.m256i_i64[2];
                *(v196.m256i_u64[2]) = *(v196.m256i_u64[1]);
                v196.m256i_i64[1] = v196.m256i_i64[3];
                v196.m256i_i64[2] = Long.valueOf(v196.m256i_u64[2]);
                v196.m256i_i32[6] = 0;
                v196.m256i_i64[2] = v196.m256i_i64[3];
                v196.m256i_i64[3] = v196.m256i_i64[2];
                v196.m256i_i64[1][0] = /*value unresolved*/ null;
                v196.m256i_i64[0] = Rh.B(v196);
                // goto LABEL_90;
            }
            // label LABEL_161:
            return null;
        }
        if (v196.m256i_i64[0] != 0) {
            v196.m256i_i32[0] = (int)(v196.m256i_i64[0].a());
            if (v196.m256i_i32[0] == 0) {
                // label LABEL_90:
                v196.m256i_i64[0] = arg1;
                if (v196.m256i_i64[0] != 0) {
                    v196.m256i_i64[0].y();
                    return null;
                }
                // goto LABEL_161;
            }
            v196.m256i_i64[0] = arg1;
            // goto LABEL_24;
        } else {
            v74 = env;
            if (NullPointerException.class == 0) {
                v75 = NativeSupport.raw(a1);
                // label LABEL_66:
                v78 = env;
                if (IllegalStateException.class != 0) {
                    if ((NativeSupport.raw(a1, v75, IllegalStateException.class)) == 0) {
                        v94 = v75 instanceof IllegalStateException;
                        // label LABEL_116:
                        if (v94 != 0) {
                            v196.m256i_i64[0] = v75;
                            // label LABEL_118:
                            v196.m256i_i64[1] = 0x7EBE96B7A8B811AD;
                            v196.m256i_i64[2] = v10;
                            if (((int)(NativeSupport.raw(64905, v195))) == 0) {
                                v144 = Object.lookup();
                                return null;
                                v146 = new Class[3];
                                v146[0] = MethodHandles.Lookup.class;
                                v146[1] = String.class;
                                v146[2] = MethodType.class;
                                v153 = MethodType.methodType();
                                return null;
                                v144.findStatic();
                                return null;
                                v158 = new Class[3];
                                v158[0] = Object.class;
                                v158[1] = Long.TYPE;
                                v158[2] = Long.TYPE;
                                v167 = MethodType.methodType();
                                v169 = new Object[3];
                                v169[0] = v144;
                                v169[1] = "\u00b5";
                                v169[2] = v167;
                                v195 = InternalUtil.invokeMethodHandle();
                                v195 = InternalUtil.spreadOf();
                                v175 = NewGlobalRef(v195);
                                v195 = sub_46EF4360ED20(a1, 64905, v175);
                            }
                            v130 = new Object[3];
                            v130[0] = v196.m256i_i64[0];
                            v135 = Long.valueOf();
                            v130[1] = v135;
                            v136 = Long.valueOf();
                            v130[2] = v136;
                            v140 = InternalUtil.invokeSpread();
                            v196.m256i_i64[0] = v140;
                            if (v196.m256i_i64[0] == 0) {
                                // goto LABEL_161;
                            }
                            v141 = env;
                            // label LABEL_160:
                            NativeSupport.raw(a1);
                            return null;
                        }
                        // label LABEL_159:
                        v141 = env;
                        // goto LABEL_160;
                    }
                    v196.m256i_i64[0] = v75;
                    v196.m256i_i64[1] = 0x7EBE96B7A8B811AD;
                    v196.m256i_i64[2] = v10;
                    if (((int)(NativeSupport.raw(64903, v195))) != 0) {
                        // label LABEL_69:
                        v81 = env;
                        v82 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v82[0] = v196.m256i_i64[0];
                        v88 = Long.valueOf();
                        v82[1] = v88;
                        v89 = Long.valueOf();
                        v82[2] = v89;
                        v93 = InternalUtil.invokeSpread();
                        v196.m256i_i64[0] = v93;
                        if (v196.m256i_i64[0] != 0) {
                            Throw();
                        } else {
                            v178 = env;
                            if (NullPointerException.class == 0) {
                                v97 = NativeSupport.raw(a1);
                                // goto LABEL_114;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_88;
                        // goto LABEL_113;
                    }
                    // label LABEL_88:
                    v97 = NativeSupport.exceptionOccurred();
                    // label LABEL_114:
                    v128 = env;
                    if (IllegalStateException.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_159;
                    }
                    v94 = NativeSupport.raw(a1, v97, IllegalStateException.class);
                    // goto LABEL_116;
                    v81 = env;
                    if (Class.class == 0) {
                        // goto LABEL_113;
                    }
                    v100 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v81 = env;
                    // label LABEL_113:
                    v97 = NativeSupport.raw(a1);
                    // goto LABEL_114;
                    NativeSupport.raw(a1, v100, 2, v103);
                    if (methodType == 0) {
                        // goto LABEL_88;
                    }
                    v107 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_88;
                    }
                    // goto LABEL_88;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_88;
                    }
                    v109 = env;
                    if (self.findStatic == 0) {
                        v97 = NativeSupport.raw(a1);
                        // goto LABEL_114;
                    }
                    v190 = NativeSupport.raw(a1, "a");
                    v96.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_88;
                    }
                    v114 = env;
                    v115 = NativeSupport.raw(a1, 3, Class.class, 0, v190, v107, MethodHandles.Lookup.class, v195);
                    v114 = env;
                    NativeSupport.raw(a1, v115, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_112;
                    }
                    v120 = env;
                    if (Long.TYPE == 0) {
                        v126 = NativeSupport.raw(a1);
                        // goto LABEL_177;
                    }
                    v122 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v115[1] = v122;
                    v115[2] = Long.TYPE;
                    // label LABEL_112:
                    // label LABEL_177:
                    if ((v126 instanceof IllegalStateException) == 0) {
                        v141 = env;
                        // goto LABEL_160;
                    }
                    v196.m256i_i64[0] = v126;
                    // goto LABEL_118;
                    v114 = env;
                    v180 = NativeSupport.raw(a1, 3, Object.class, 0, v115);
                    v180[0] = v96;
                    v180[1] = "\u00b5";
                    v180[2] = v125;
                    v195 = InternalUtil.invokeMethodHandle();
                    v195 = InternalUtil.spreadOf();
                    v186 = NewGlobalRef(v195);
                    v195 = sub_46EF4360ED20(a1, 64903, v186);
                    // goto LABEL_69;
                    // goto LABEL_112;
                    v126 = NativeSupport.raw(a1);
                    // goto LABEL_177;
                    NativeSupport.exceptionOccurred();
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_159;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v75 = NativeSupport.exceptionOccurred();
        // goto LABEL_66;
    }

    // native EA: 0x46ef3fdd2710  (([Ljava/lang/Object;)La/yH;)
    // lift confidence: low
    static yH X(Object[] arg0) {
            long v7;
            byte v12;
            long v28;

        v7 = new yH();
        if (v7 == 0) {
            return null;
        }
        super.<init>();
        if (arg0 == 0) {
            // goto LABEL_29;
        }
        if (arg0.length <= 0) {
            // goto LABEL_30;
        }
        v12 = arg0[0] instanceof _v;
        if (v12 == 0) {
            // goto LABEL_32;
        }
        if (arg0[0] != 0) {
            v28 = arg0[0].E();
            v7.V(v28);
            if ((1 >= arg0.length) || (1 < 0)) {
                // goto LABEL_30;
            }
            if ((arg0[1] instanceof int[]) != 0) {
                if (v7 == 0) {
                    // goto LABEL_29;
                }
                v7.p(arg0[1]);
                if ((2 < arg0.length) && (2 >= 0)) {
                    if ((arg0[2] instanceof int[]) != 0) {
                        if (v7 != 0) {
                            v7.p(arg0[2]);
                            return null;
                        }
                        // goto LABEL_29;
                    }
                    // goto LABEL_33;
                }
                // label LABEL_30:
                // goto LABEL_34;
            }
            // label LABEL_32:
            // label LABEL_33:
            // label LABEL_34:
            return null;
            return null;
        }
        // label LABEL_29:
        // goto LABEL_34;
    }

    // native EA: 0x46ef3fdd2bf0  (([Ljava/lang/Object;)La/yH;)
    // lift confidence: low
    static yH d(Object[] arg0) {
            long v7;
            byte v12;
            long v21;

        v7 = new yH();
        if (v7 == 0) {
            return null;
        }
        super.<init>();
        if (arg0 == 0) {
            // label LABEL_16:
            // goto LABEL_19;
        }
        if (arg0.length <= 0) {
        } else {
            v12 = arg0[0] instanceof _v;
            if (v12 != 0) {
                if (arg0[0] != 0) {
                    v21 = arg0[0].E();
                    v7.V(v21);
                    return null;
                }
                // goto LABEL_16;
            }
        }
        // label LABEL_19:
    }

    // native EA: 0x46ef3fdd2ec0  (([Ljava/lang/Object;)La/yH;)
    // lift confidence: low
    static yH P(Object[] arg0) {
            byte v14;
            long v21;
            long v23;
            long v29;
            long v30;
            long v31;
            long v35;
            long v39;
            long v43;
            long v45;
            long v49;
            long v52;
            long v57;
            long v70;
            long v72;
            long v77;
            long v78;
            long v80;
            byte v83;
            long v91;
            long v92;
            long v95;
            long v97;
            long v98;
            long v104;
            long v105;
            long v109;
            long v111;
            long v112;
            long v114;
            long v121;
            long v123;
            long v129;
            long v130;
            long v135;
            long v137;
            long v140;
            long v141;
            long v144;
            long v149;
            long v150;
            long v154;
            long v155;
            long v159;
            long v161;
            long v168;
            long v173;
            long v182;
            long v184;
            long v190;
            long v191;
            long v193;
            long v195;
            long v196;
            long v198;
            long v201;
            long v203;
            long v209;
            long v213;
            long v218;
            long v219;
            long v220;
            long v221;
            long v222;
            long v224;
            long v226;
            long v227;

        v220 = 3;
        if (arg0 == 0) {
            // goto LABEL_162;
        }
        if (arg0.length <= 3) {
            // label LABEL_3:
            // goto LABEL_163;
        }
        if ((arg0[3] instanceof String) == 0) {
            // goto LABEL_54;
        }
        v220 = 0;
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof String) == 0) {
            // label LABEL_54:
            // label LABEL_55:
            // goto LABEL_163;
        }
        v220 = 2;
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        v14 = arg0[2] instanceof Long;
        if (v14 == 0) {
            // goto LABEL_55;
        }
        if (arg0[2] == 0) {
            // goto LABEL_162;
        }
        v219 = arg0[2].longValue();
        v21 = Rh.a ^ v219;
        if (((int)(NativeSupport.raw(64906, v221))) == 0) {
            v222 = Object.lookup();
            v49 = new Class[3];
            v52 = env;
            NativeSupport.raw(a1, v49, 0, MethodHandles.Lookup.class);
            v49[1] = String.class;
            v49[2] = MethodType.class;
            v57 = MethodType.methodType();
            v222.findStatic();
            v224 = new Class[2];
            v224[0] = Long.TYPE;
            v224[1] = Long.TYPE;
            v70 = MethodType.methodType();
            v72 = new Object[3];
            v72[0] = v222;
            v72[1] = "\u00b5";
            v72[2] = v70;
            v221 = InternalUtil.invokeMethodHandle();
            v221 = InternalUtil.spreadOf();
            v77 = NewGlobalRef(v221);
            v221 = sub_46EF4360ED20(a1, 64906, v77);
        }
        v23 = new Object[2];
        v29 = Long.valueOf();
        v30 = env;
        NativeSupport.raw(a1, v23, 0, v29);
        v31 = Long.valueOf();
        v23[1] = v31;
        v35 = InternalUtil.invokeSpread();
        v218 = v35.intValue();
        v39 = new yH();
        if (v39 == 0) {
            return null;
        }
        if (v39 == 0) {
            // goto LABEL_162;
        }
        super.<init>();
        v220 = v218;
        if ((v218 != 0) && (arg0[0] == 0)) {
            if (((int)(NativeSupport.raw(64909, v227))) != 0) {
            } else {
                v78 = NativeSupport.newString(0);
                v227 = v78.intern();
                v80 = NewGlobalRef(v227);
                v43 = sub_46EF4360ED20(a1, 64909, v80);
            }
        }
        if (yH.class == 0) {
            // goto LABEL_105;
        }
        if (self.V == 0) {
            // goto LABEL_105;
        }
        if (v39 == 0) {
            // goto LABEL_102;
        }
        v39.V(v43);
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        if (v21 < 2) {
            // goto LABEL_46;
        }
        v220 = 1;
        if ((((int)v220) >= arg0.length) || (((int)v220) < 0)) {
            // goto LABEL_103;
        }
        v219 = arg0[v220];
        if (UUID.class == 0) {
            // goto LABEL_105;
        }
        v83 = v219 instanceof UUID;
        if (v83 == 0) {
            // goto LABEL_103;
        }
        if (UUID.class == 0) {
            // goto LABEL_105;
        }
        if (self.toString == 0) {
            // goto LABEL_105;
        }
        if (v219 == 0) {
            // label LABEL_102:
            // label LABEL_103:
            v91 = env;
            if (NullPointerException.class == 0) {
                v92 = NativeSupport.raw(a1);
                // goto LABEL_106;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_105:
            v92 = NativeSupport.exceptionOccurred();
            // label LABEL_106:
            v95 = env;
            if (IllegalStateException.class == 0) {
                // goto LABEL_166;
            }
            if ((NativeSupport.raw(a1, v92, IllegalStateException.class)) == 0) {
                // goto LABEL_167;
            }
            // goto LABEL_108;
        }
        v219 = v219.toString();
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        v220 = v218;
        if (v218 == 0) {
            // goto LABEL_50;
        }
        if (yH.class == 0) {
            // goto LABEL_206;
        }
        if (self.V == 0) {
            // goto LABEL_206;
        }
        if (v39 == 0) {
            v195 = env;
            if (NullPointerException.class == 0) {
                v196 = NativeSupport.raw(a1);
                // goto LABEL_207;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_206:
            v196 = NativeSupport.exceptionOccurred();
            // label LABEL_207:
            v198 = env;
            if (IllegalStateException.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_212;
            }
            if ((NativeSupport.raw(a1, v196, IllegalStateException.class)) == 0) {
                if ((v196 instanceof IllegalStateException) != 0) {
                    // goto LABEL_149;
                }
                // goto LABEL_167;
            }
            // label LABEL_108:
            if (((int)(NativeSupport.raw(64915, v221))) != 0) {
                // goto LABEL_109;
            }
            if (Object.class == 0) {
                // goto LABEL_125;
            }
            if (lookup == 0) {
                // goto LABEL_125;
            }
            v111 = Object.lookup();
            // goto LABEL_125;
            v97 = env;
            if (Class.class == 0) {
                // goto LABEL_146;
            }
            v114 = NativeSupport.raw(a1, 3, Class.class, 0);
            v97 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_146;
            }
            NativeSupport.raw(a1, v114, 0, MethodHandles.Lookup.class);
            v97 = env;
            if (String.class == 0) {
                // goto LABEL_146;
            }
            NativeSupport.raw(a1, v114, 1, String.class);
            v97 = env;
            if (MethodType.class == 0) {
                // goto LABEL_146;
            }
            NativeSupport.raw(a1, v114, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_125;
            }
            v121 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            // goto LABEL_125;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_125;
            }
            v123 = env;
            if (self.findStatic == 0) {
                v112 = NativeSupport.raw(a1);
                // goto LABEL_147;
            }
            v213 = NativeSupport.raw(a1, "a");
            v111.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            v129 = env;
            v130 = NativeSupport.raw(a1, 3, Class.class, 0, v213, v121);
            v129 = env;
            NativeSupport.raw(a1, v130, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_145;
            }
            v135 = env;
            if (Long.TYPE == 0) {
                v141 = NativeSupport.raw(a1);
                // goto LABEL_227;
            }
            v137 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v130[1] = v137;
            v130[2] = Long.TYPE;
            // label LABEL_145:
            // label LABEL_227:
            if ((v141 instanceof IllegalStateException) == 0) {
                v155 = env;
                // goto LABEL_168;
            }
            // label LABEL_150:
            if (((int)(NativeSupport.raw(64917, v221))) == 0) {
                v159 = Object.lookup();
                return null;
                v161 = new Class[3];
                v161[0] = MethodHandles.Lookup.class;
                v161[1] = String.class;
                v161[2] = MethodType.class;
                v168 = MethodType.methodType();
                return null;
                v159.findStatic();
                return null;
                v173 = new Class[3];
                v173[0] = Object.class;
                v173[1] = Long.TYPE;
                v173[2] = Long.TYPE;
                v182 = MethodType.methodType();
                v184 = new Object[3];
                v184[0] = v159;
                v184[1] = "\u00b5";
                v184[2] = v182;
                v221 = InternalUtil.invokeMethodHandle();
                v221 = InternalUtil.spreadOf();
                v190 = NewGlobalRef(v221);
                v221 = sub_46EF4360ED20(a1, 64917, v190);
            }
            v144 = new Object[3];
            v144[0] = v141;
            v149 = Long.valueOf();
            v144[1] = v149;
            v150 = Long.valueOf();
            v144[2] = v150;
            v154 = InternalUtil.invokeSpread();
            if (v154 != 0) {
                v155 = env;
                // label LABEL_168:
                NativeSupport.raw(a1);
                return null;
            }
            // label LABEL_162:
            // label LABEL_163:
            return null;
            v129 = env;
            v203 = NativeSupport.raw(a1, 3, Object.class, 0, v130);
            v203[0] = v111;
            v203[1] = "\u00b5";
            v203[2] = v140;
            v221 = InternalUtil.invokeMethodHandle();
            v221 = InternalUtil.spreadOf();
            v209 = NewGlobalRef(v221);
            v221 = sub_46EF4360ED20(a1, 64915, v209);
            // label LABEL_109:
            v97 = env;
            v98 = NativeSupport.raw(a1, 3, Object.class, 0);
            v98[0] = v154;
            if (Long.class == 0) {
                // goto LABEL_125;
            }
            if (Long.class == 0) {
                // goto LABEL_125;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_125;
            }
            v104 = Long.valueOf();
            v98[1] = v104;
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            v105 = Long.valueOf();
            v98[2] = v105;
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_125;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_125;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_125;
            }
            v109 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            if (v109 != 0) {
                Throw();
                // label LABEL_125:
                v112 = NativeSupport.exceptionOccurred();
                // goto LABEL_147;
            }
            v201 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_125;
            v112 = NativeSupport.raw(a1);
            // label LABEL_147:
            v95 = env;
            if ((NativeSupport.raw(a1, v112, IllegalStateException.class)) != 0) {
                // label LABEL_149:
                // goto LABEL_150;
            }
            // label LABEL_167:
            v155 = env;
            // goto LABEL_168;
            // label LABEL_166:
            NativeSupport.raw(a1);
            // goto LABEL_167;
            // label LABEL_146:
            v112 = NativeSupport.raw(a1);
            // goto LABEL_147;
            // goto LABEL_145;
            v141 = NativeSupport.raw(a1);
            // goto LABEL_227;
            NativeSupport.exceptionOccurred();
            // label LABEL_212:
            // goto LABEL_167;
        }
        v112.V(&0xE163E9DDA5AF8E70);
        if (NativeSupport.hasException()) {
            // goto LABEL_206;
        }
        // label LABEL_46:
        if (arg0[3] == 0) {
            if (((int)(NativeSupport.raw(64916, v226))) != 0) {
                // label LABEL_49:
                // goto LABEL_50;
            }
            v191 = NativeSupport.newString(0);
            v226 = v191.intern();
            v193 = NewGlobalRef(v226);
            v45 = sub_46EF4360ED20(a1, 64916, v193);
            // goto LABEL_49;
            // goto LABEL_125;
        }
        // label LABEL_50:
        if (v39 != 0) {
            v39.V(v226);
            return null;
        }
        // goto LABEL_162;
    }

    // native EA: 0x46ef3fdd55c0  (([Ljava/lang/Object;)La/yH;)
    // lift confidence: low
    static yH I(Object[] arg0) {
            byte v10;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            long v37;
            int v48;
            int v76;
            int v81;
            long v84;
            long v86;
            long v89;
            long v94;
            long v101;
            long v107;
            long v110;
            long v112;
            long v118;
            long v120;
            long v121;
            long v124;
            long v126;
            long v131;
            long v132;
            long v136;
            long v139;
            long v141;
            long v148;
            long v153;
            long v162;
            long v164;
            long v170;
            long v175;
            long v176;
            long v179;
            long v180;

        if (arg0 == 0) {
            // goto LABEL_141;
        }
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        if (Long.class == 0) {
            // goto LABEL_144;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // label LABEL_95:
            // goto LABEL_142;
        }
        if (Long.class == 0) {
            // goto LABEL_144;
        }
        if (self.longValue == 0) {
            // goto LABEL_144;
        }
        if (arg0[1] == 0) {
            // goto LABEL_141;
        }
        v176 = arg0[1].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_144;
        }
        if (arg0 == 0) {
            // goto LABEL_141;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // label LABEL_3:
            // goto LABEL_142;
        }
        if (List.class == 0) {
            // goto LABEL_144;
        }
        if ((arg0[0] instanceof List) == 0) {
            // label LABEL_96:
            // goto LABEL_95;
        }
        if (Rh.class == 0) {
            // goto LABEL_144;
        }
        if (Rh.a == 0) {
            // goto LABEL_144;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_144;
        }
        v21 = Rh.a ^ v176;
        if (((int)(NativeSupport.raw(64908, v180))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_144;
            }
            if (lookup == 0) {
                // goto LABEL_144;
            }
            v84 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_144;
            }
            // goto LABEL_144;
            if (Class.class == 0) {
                // goto LABEL_144;
            }
            v86 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_144;
            }
            v89 = env;
            NativeSupport.raw(a1, v86, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_144;
            }
            v86[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_144;
            }
            v86[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_144;
            }
            v94 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_144;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_144;
            }
            if (self.findStatic == 0) {
                // goto LABEL_144;
            }
            v84.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_144;
            }
            if (Integer.class == 0) {
                // goto LABEL_144;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_144;
            }
            if (Class.class == 0) {
                // goto LABEL_144;
            }
            v101 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_144;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_144;
            }
            v107 = GetStaticObjectField(Long.class);
            v101[0] = v107;
            v101[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_144;
            }
            v110 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_144;
            }
            if (Object.class == 0) {
                // goto LABEL_144;
            }
            v112 = new Object[3];
            v112[0] = v84;
            v112[1] = "\u00b5";
            v112[2] = v110;
            if (InternalUtil.class == 0) {
                // goto LABEL_144;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_144;
            }
            v180 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_144;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_144;
            }
            v180 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_144;
            }
            v118 = NewGlobalRef(v180);
            v180 = sub_46EF4360ED20(a1, 64908, v118);
        }
        if (Object.class == 0) {
            // goto LABEL_144;
        }
        v23 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_144;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_144;
        }
        v28 = Long.valueOf();
        v23[0] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_144;
        }
        v29 = Long.valueOf();
        v23[1] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_144;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_144;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_144;
        }
        v33 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_144;
        }
        if (Integer.class == 0) {
            // goto LABEL_144;
        }
        if (self.intValue == 0) {
            // goto LABEL_144;
        }
        v175 = v33.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_144;
        }
        if (yH.class == 0) {
            // goto LABEL_144;
        }
        v37 = new yH();
        if (v37 == 0) {
            // goto LABEL_144;
        }
        if (self. >= init>) {
            // goto LABEL_144;
        }
        if (v37 == 0) {
            // goto LABEL_141;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_144;
        }
        v176 = v175;
        if (v175 != 0) {
            if (arg0[0] == 0) {
                if (List.class == 0) {
                    // goto LABEL_144;
                }
                if (List.of == 0) {
                    // goto LABEL_144;
                }
                v175 = List.of();
                if (NativeSupport.hasException()) {
                    // goto LABEL_144;
                }
            }
        }
        if (List.class == 0) {
            // goto LABEL_144;
        }
        if (self.size == 0) {
            // goto LABEL_144;
        }
        if (v175 == 0) {
            // goto LABEL_141;
        }
        v176 = v175.size();
        if (NativeSupport.hasException()) {
            // goto LABEL_144;
        }
        if (yH.class == 0) {
            // goto LABEL_144;
        }
        if (self.r == 0) {
            // goto LABEL_144;
        }
        if (v37 == 0) {
            // goto LABEL_141;
        }
        v37.r(v176);
        if (NativeSupport.hasException()) {
            // goto LABEL_144;
        }
        if (List.class == 0) {
            // goto LABEL_144;
        }
        if (self.iterator == 0) {
            // goto LABEL_144;
        }
        if (v175 == 0) {
            // goto LABEL_141;
        }
        v175 = v175.iterator();
        // label LABEL_144:
        if (0 != 0) {
            PopLocalFrame(0);
        }
        return null;
        if (v21 <= 0) {
            v48 = -(v21 != 0);
        }
        while (1) {
            v179 = 0;
            if (self.hasNext == 0) {
                // goto LABEL_144;
            }
            if (v175 == 0) {
                // goto LABEL_141;
            }
            v175 = (int)(v175.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_144;
            }
            if (((int)v175) == 0) {
                break;
            }
            if (self.next == 0) {
                // goto LABEL_144;
            }
            if (MethodType.methodType == 0) {
                // goto LABEL_141;
            }
            v175 = MethodType.methodType.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_144;
            }
            if (nk.class == 0) {
                // goto LABEL_144;
            }
            if ((v175 instanceof nk) == 0) {
                // goto LABEL_96;
            }
            if (v21 > 0x68A3A993FAC9C5A5) {
                // goto LABEL_76;
            }
            while (1) {
                v179 = v179;
                v176 = v175;
                if (v175 == 0) {
                    // goto LABEL_181;
                }
                if (nk.class == 0) {
                    // goto LABEL_126;
                }
                if (self.p == 0) {
                    // goto LABEL_126;
                }
                if (v175 == 0) {
                    // goto LABEL_124;
                }
                v176 = v175.p();
                if (NativeSupport.hasException()) {
                    // goto LABEL_126;
                }
                if (yH.class == 0) {
                    // goto LABEL_126;
                }
                if (self.u == 0) {
                    // goto LABEL_126;
                }
                if (v37 == 0) {
                    // goto LABEL_124;
                }
                v37.u(v176);
                if (NativeSupport.hasException()) {
                    // goto LABEL_126;
                }
                // label LABEL_76:
                v175 = v175;
                if (nk.class == 0) {
                    // goto LABEL_126;
                }
                if (self.d == 0) {
                    // goto LABEL_126;
                }
                if (v175 == 0) {
                    // goto LABEL_124;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_126;
                }
                if (yH.class == 0) {
                    // goto LABEL_126;
                }
                if (self.p == 0) {
                    // goto LABEL_126;
                }
                if (v37 == 0) {
                    // label LABEL_124:
                    v120 = env;
                    if (NullPointerException.class != 0) {
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_126:
                        v121 = NativeSupport.exceptionOccurred();
                    } else {
                        v121 = NativeSupport.raw(a1);
                    }
                    v124 = env;
                    if (IllegalStateException.class != 0) {
                        if ((NativeSupport.raw(a1, v121, IllegalStateException.class)) != 0) {
                            if (((int)(NativeSupport.raw(64923, v180))) != 0) {
                                // label LABEL_130:
                                v126 = new Object[3];
                                v126[0] = v121;
                                v131 = Long.valueOf();
                                v126[1] = v131;
                                v132 = Long.valueOf();
                                v126[2] = v132;
                                v136 = InternalUtil.invokeSpread();
                                if (v136 != 0) {
                                    Throw();
                                    // goto LABEL_144;
                                }
                                // label LABEL_141:
                                // label LABEL_142:
                            } else {
                                v139 = Object.lookup();
                                v141 = new Class[3];
                                v141[0] = MethodHandles.Lookup.class;
                                v141[1] = String.class;
                                v141[2] = MethodType.class;
                                v148 = MethodType.methodType();
                                v139.findStatic();
                                v153 = new Class[3];
                                v153[0] = Object.class;
                                v153[1] = Long.TYPE;
                                v153[2] = Long.TYPE;
                                v162 = MethodType.methodType();
                                v164 = new Object[3];
                                v164[0] = v139;
                                v164[1] = "\u00b5";
                                v164[2] = v162;
                                v180 = InternalUtil.invokeMethodHandle();
                                v180 = InternalUtil.spreadOf();
                                v170 = NewGlobalRef(v180);
                                v180 = sub_46EF4360ED20(a1, 64923, v170);
                                // goto LABEL_130;
                            }
                            // goto LABEL_144;
                        }
                    } else {
                        NativeSupport.raw(a1);
                    }
                    Throw(v121);
                    // goto LABEL_144;
                }
                0xBB36EC3A684ED425.p(v21);
                if (NativeSupport.hasException()) {
                    // goto LABEL_126;
                }
                if (((int)v136) != 0) {
                    break;
                }
                v175 = __PAIR64__((int)(v21 >>> 32), v48);
                if (v21 > 0) {
                    // goto LABEL_179;
                }
                v81 = v179 + 1;
                if (v81 >= 0x100) {
        }
            }
            v76 = v179 + 1;
            if (((int)(v179 + 1)) >= 0x100) {
        }
            if (Iterator.class == 0) {
                // goto LABEL_144;
            }
        }
        // label LABEL_179:
        // label LABEL_181:
        if (0 != 0) {
            PopLocalFrame(v37);
        }
    }

    // native EA: 0x46ef3fdd7560  (([Ljava/lang/Object;)La/nu;)
    // lift confidence: low
    private static nu P(Object[] arg0) {
            byte v10;
            int v13;
            byte v16;
            long v18;
            long v27;
            long v28;
            long v31;
            long v33;
            long v39;
            long v40;
            long v44;
            long v45;
            long v55;
            long v59;
            long v61;
            long v67;
            long v72;
            long v75;
            long v83;
            long v85;
            long v91;
            long v95;

        if (arg0 == 0) {
            // goto LABEL_42;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_43;
        }
        v10 = arg0[1] instanceof Integer;
        if (v10 == 0) {
            // goto LABEL_46;
        }
        if (arg0[1] == 0) {
            // label LABEL_42:
            // goto LABEL_43;
        }
        v13 = arg0[1].intValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v16 = arg0[0] instanceof Long;
        if (v16 == 0) {
            // label LABEL_46:
            // label LABEL_43:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_42;
        }
        v18 = arg0[0].longValue();
        if (v13 == 2) {
            // goto LABEL_51;
        }
        if (v13 == 1) {
            // label LABEL_51:
            return null;
        }
        if (v13 != 0) {
            v55 = new IllegalStateException();
            if (v55 != 0) {
                super.<init>(0);
                v45 = env;
                // goto LABEL_60;
            }
            return null;
        }
        if (nu.class == 0) {
            // goto LABEL_27;
        }
        if (nu.class == 0) {
            // goto LABEL_27;
        }
        v27 = env;
        NativeSupport.raw(a1, nu.class, nu.q);
        return null;
        // label LABEL_27:
        v28 = NativeSupport.exceptionOccurred();
        // goto LABEL_28;
        v28 = NativeSupport.raw(a1);
        // label LABEL_28:
        v31 = env;
        if (IllegalStateException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_59;
        }
        if ((NativeSupport.raw(a1, v28, IllegalStateException.class)) == 0) {
            // label LABEL_59:
            v45 = env;
            // goto LABEL_60;
        }
        if (((int)(NativeSupport.raw(64910, v95))) == 0) {
            v59 = Object.lookup();
            return null;
            v61 = new Class[3];
            v61[0] = MethodHandles.Lookup.class;
            v61[1] = String.class;
            v61[2] = MethodType.class;
            v67 = MethodType.methodType();
            return null;
            v59.findStatic();
            return null;
            v72 = new Class[3];
            v75 = env;
            NativeSupport.raw(a1, v72, 0, Object.class);
            v72[1] = Long.TYPE;
            v72[2] = Long.TYPE;
            v83 = MethodType.methodType();
            v85 = new Object[3];
            v85[0] = v59;
            v85[1] = "\u00b5";
            v85[2] = v83;
            v95 = InternalUtil.invokeMethodHandle();
            v95 = InternalUtil.spreadOf();
            v91 = NewGlobalRef(v95);
            v95 = sub_46EF4360ED20(a1, 64910, v91);
        }
        v33 = new Object[3];
        v33[0] = v28;
        v39 = Long.valueOf();
        v33[1] = v39;
        v40 = Long.valueOf();
        v33[2] = v40;
        v44 = InternalUtil.invokeSpread();
        if (v44 != 0) {
            v45 = env;
            // label LABEL_60:
            NativeSupport.raw(a1, v44);
            return null;
        }
        // goto LABEL_42;
    }

    // native EA: 0x46ef3fdd8440  (([Ljava/lang/Object;)Ljava/util/List;)
    // lift confidence: low
    private static List x(Object[] arg0) {
            byte v10;
            long v14;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            int v37;
            long v40;
            int v43;
            int v45;
            long v51;
            long v52;
            long v61;
            long v63;
            long v66;
            long v71;
            long v78;
            long v84;
            long v87;
            long v89;
            long v95;
            long v96;
            long v98;
            long v101;
            long v103;
            long v108;
            long v109;
            long v113;
            long v116;
            long v118;
            long v125;
            long v130;
            long v139;
            long v141;
            long v147;
            long v151;
            Object[] v152 = new Object[5];
            long v153;
            long v154;
            long v160;
            long v161;

        if (arg0 == 0) {
            // label LABEL_115:
            // label LABEL_116:
            // goto LABEL_118;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_116;
        }
        if (Long.class == 0) {
            // goto LABEL_118;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // label LABEL_65:
            // goto LABEL_116;
        }
        if (Long.class == 0) {
            // goto LABEL_118;
        }
        if (self.longValue == 0) {
            // goto LABEL_118;
        }
        if (arg0[1] == 0) {
            // goto LABEL_115;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        v14 = arg0[1].longValue();
        if (arg0 == 0) {
            // goto LABEL_115;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if (O5.class == 0) {
            // goto LABEL_118;
        }
        if ((arg0[0] instanceof O5) == 0) {
            // goto LABEL_65;
        }
        if (Rh.class == 0) {
            // goto LABEL_118;
        }
        if (Rh.a == 0) {
            // goto LABEL_118;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        v21 = Rh.a ^ v14;
        if (((int)(NativeSupport.raw(64911, v153))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_118;
            }
            if (lookup == 0) {
                // goto LABEL_118;
            }
            v61 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            // goto LABEL_118;
            if (Class.class == 0) {
                // goto LABEL_118;
            }
            v63 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_118;
            }
            v66 = env;
            NativeSupport.raw(a1, v63, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_118;
            }
            v63[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_118;
            }
            v63[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_118;
            }
            v71 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_118;
            }
            if (self.findStatic == 0) {
                // goto LABEL_118;
            }
            v61.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            if (Integer.class == 0) {
                // goto LABEL_118;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_118;
            }
            if (Class.class == 0) {
                // goto LABEL_118;
            }
            v78 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_118;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_118;
            }
            v84 = GetStaticObjectField(Long.class);
            v78[0] = v84;
            v78[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_118;
            }
            v87 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            if (Object.class == 0) {
                // goto LABEL_118;
            }
            v89 = new Object[3];
            v89[0] = v61;
            v89[1] = "\u00b5";
            v89[2] = v87;
            if (InternalUtil.class == 0) {
                // goto LABEL_118;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_118;
            }
            v153 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_118;
            }
            v153 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            v95 = NewGlobalRef(v153);
            v153 = sub_46EF4360ED20(a1, 64911, v95);
        }
        if (Object.class == 0) {
            // goto LABEL_118;
        }
        v23 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_118;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_118;
        }
        v28 = Long.valueOf();
        v23[0] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        v29 = Long.valueOf();
        v23[1] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_118;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_118;
        }
        v33 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        if (Integer.class == 0) {
            // goto LABEL_118;
        }
        if (self.intValue == 0) {
            // goto LABEL_118;
        }
        v151 = v33.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        if (O5.class == 0) {
            // goto LABEL_118;
        }
        if (self.K == 0) {
            // goto LABEL_118;
        }
        if (arg0[0] == 0) {
            // goto LABEL_115;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        v37 = arg0[0].K();
        if (ArrayList.class == 0) {
            // goto LABEL_118;
        }
        v40 = new ArrayList();
        if (v40 == 0) {
            // goto LABEL_118;
        }
        if (self. >= init>) {
            // goto LABEL_118;
        }
        if (v40 == 0) {
            // goto LABEL_115;
        }
        super.<init>(v37);
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        if (v37 <= 0) {
            // label LABEL_95:
            if (0 == 0) {
                return null;
            }
            // label LABEL_96:
            PopLocalFrame();
            return null;
        }
        v161 = v21 ^ 0x48BD3B639847;
        v160 = (int)(-v37);
        while (1) {
            v154 = 0;
            if (v151 != 0) {
                if (0 == 0) {
                    return null;
                }
                // goto LABEL_96;
            }
            if (Object.class == 0) {
                // goto LABEL_100;
            }
            // goto LABEL_100;
            if (Long.class == 0) {
                // goto LABEL_100;
            }
            if (Long.class == 0) {
                // goto LABEL_100;
            }
            v51 = env;
            if (Long.valueOf == 0) {
                // goto LABEL_97;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            v52 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
            v161[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            if (arg0[0] == 0) {
                break;
            }
            arg0[0][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            if (Rh.class == 0) {
                // goto LABEL_100;
            }
            if (Rh.class == 0) {
                // goto LABEL_100;
            }
            v51 = env;
            if (Rh.L == 0) {
                // label LABEL_97:
                v96 = NativeSupport.raw(a1);
                // goto LABEL_101;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            if (List.class == 0) {
                // goto LABEL_100;
            }
            if (self.add == 0) {
                // goto LABEL_100;
            }
            if (v40 == 0) {
                break;
            }
            v151 = v40.add(NativeSupport.raw(a1, Rh.class, Rh.L, stack));
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            v151 = 0;
            if (((int)v154) >= 0xFF) {
            } else {
                v45 = v154 + 1;
            }
            v151 = 1;
            v43 = 1 + 1;
            if ((((int)v160) + 1) == 0) {
                // goto LABEL_95;
            }
        }
        v98 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_100:
            v96 = NativeSupport.exceptionOccurred();
        } else {
            v96 = NativeSupport.raw(a1);
        }
        // label LABEL_101:
        v101 = env;
        if (IllegalStateException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_122;
        }
        if ((NativeSupport.raw(a1, v96, IllegalStateException.class)) == 0) {
            // label LABEL_122:
            Throw(v96);
            // goto LABEL_118;
        }
        if (((int)(NativeSupport.raw(64912, v153))) != 0) {
            // goto LABEL_104;
        }
        v116 = Object.lookup();
        v118 = new Class[3];
        v118[0] = MethodHandles.Lookup.class;
        v118[1] = String.class;
        v118[2] = MethodType.class;
        v125 = MethodType.methodType();
        v116.findStatic();
        v130 = new Class[3];
        v130[0] = Object.class;
        v130[1] = Long.TYPE;
        v130[2] = Long.TYPE;
        v139 = MethodType.methodType();
        v141 = new Object[3];
        v141[0] = v116;
        v141[1] = "\u00b5";
        v141[2] = v139;
        v153 = InternalUtil.invokeMethodHandle();
        v153 = InternalUtil.spreadOf();
        v147 = NewGlobalRef(v153);
        v153 = sub_46EF4360ED20(a1, 64912, v147);
        // label LABEL_104:
        v103 = new Object[3];
        v103[0] = v96;
        v108 = Long.valueOf();
        v103[1] = v108;
        v109 = Long.valueOf();
        v103[2] = v109;
        v113 = InternalUtil.invokeSpread();
        if (v113 == 0) {
            // goto LABEL_115;
        }
        Throw();
        // label LABEL_118:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3fdd9fe0  (([Ljava/lang/Object;)La/Fx;)
    // lift confidence: low
    private static Fx L(Object[] arg0) {
        Object[] stack = new Object[256];
            byte v10;
            long v14;
            long v21;
            long v27;
            long v32;
            long v33;
            long v37;
            long v43;
            long v45;
            long v52;
            long v53;
            int v56;
            long v58;
            long v60;
            long v62;
            long v68;
            long v76;
            long v82;
            long v85;
            long v87;
            long v93;
            int v94;
            long v95;
            long i;
            long v118;
            int v121;
            long v122;
            long v131;
            long v136;
            long v137;
            long v138;
            long v140;
            long v147;
            long v153;

        if (arg0 == 0) {
            // goto LABEL_136;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_137;
        }
        if (Long.class == 0) {
            // goto LABEL_139;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // label LABEL_65:
            // goto LABEL_137;
        }
        if (Long.class == 0) {
            // goto LABEL_139;
        }
        if (self.longValue == 0) {
            // goto LABEL_139;
        }
        if (arg0[1] == 0) {
            // goto LABEL_136;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_139;
        }
        v14 = arg0[1].longValue();
        if (arg0 == 0) {
            // goto LABEL_136;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if (O5.class == 0) {
            // goto LABEL_139;
        }
        if ((arg0[0] instanceof O5) == 0) {
            // goto LABEL_65;
        }
        if (Rh.class == 0) {
            // goto LABEL_139;
        }
        if (Rh.a == 0) {
            // goto LABEL_139;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_139;
        }
        v21 = Rh.a ^ v14;
        if (O5.class == 0) {
            // goto LABEL_139;
        }
        if (self.i == 0) {
            // goto LABEL_139;
        }
        if (arg0[0] == 0) {
            // goto LABEL_136;
        }
        v138 = arg0[0].i();
        if (NativeSupport.hasException()) {
            // goto LABEL_139;
        }
        if (Fd.class == 0) {
            // goto LABEL_139;
        }
        if (Fd.T == 0) {
            // goto LABEL_139;
        }
        v138 = Fd.T(v138);
        if (NativeSupport.hasException()) {
            // goto LABEL_139;
        }
        if (((int)(NativeSupport.raw(64914, v147))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_139;
            }
            if (lookup == 0) {
                // goto LABEL_139;
            }
            v60 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_139;
            }
            // goto LABEL_139;
            if (Class.class == 0) {
                // goto LABEL_139;
            }
            v62 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_139;
            }
            v62[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_139;
            }
            v62[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_139;
            }
            v62[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_139;
            }
            v68 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_139;
            }
            // goto LABEL_139;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_139;
            }
            if (self.findStatic == 0) {
                // goto LABEL_139;
            }
            v60.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_139;
            }
            if (Integer.class == 0) {
                // goto LABEL_139;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_139;
            }
            if (Class.class == 0) {
                // goto LABEL_139;
            }
            v76 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_139;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_139;
            }
            v82 = GetStaticObjectField(Long.class);
            v76[0] = v82;
            v76[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_139;
            }
            v85 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_139;
            }
            if (Object.class == 0) {
                // goto LABEL_139;
            }
            v87 = new Object[3];
            v87[0] = v60;
            v87[1] = "\u00b5";
            v87[2] = v85;
            if (InternalUtil.class == 0) {
                // goto LABEL_139;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_139;
            }
            v147 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_139;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_139;
            }
            v147 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_139;
            }
            v93 = NewGlobalRef(v147);
            v147 = sub_46EF4360ED20(a1, 64914, v93);
        }
        v27 = new Object[2];
        v32 = Long.valueOf();
        v27[0] = v32;
        v33 = Long.valueOf();
        v27[1] = v33;
        v37 = InternalUtil.invokeSpread();
        v138 = v37.intValue();
        if (arg0[0] != 0) {
            if (NativeSupport.hasException()) {
                // goto LABEL_139;
            }
            if (_v.class == 0) {
                // goto LABEL_139;
            }
            if (_v.S == 0) {
                // goto LABEL_139;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_139;
            }
            v43 = _v.S(arg0[0].i());
            if (O5.class == 0) {
                // goto LABEL_139;
            }
            if (self.j == 0) {
                // goto LABEL_139;
            }
            if (arg0[0] != 0) {
                if (NativeSupport.hasException()) {
                    // goto LABEL_139;
                }
                v45 = arg0[0].j();
                if (self.Q == 0) {
                    // goto LABEL_139;
                }
                if (arg0[0] != 0) {
                    if (NativeSupport.hasException()) {
                        // goto LABEL_139;
                    }
                    v136 = arg0[0].Q();
                    v153 = v138;
                    if (arg0[0] != 0) {
                        v138 = arg0[0].Q();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_139;
                        }
                        if (self.K == 0) {
                            // goto LABEL_139;
                        }
                        if (arg0[0] != 0) {
                            v138 = arg0[0].K();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_139;
                            }
                            if (ArrayList.class == 0) {
                                // goto LABEL_139;
                            }
                            v52 = env;
                            v53 = NativeSupport.raw(a1);
                            if (v53 == 0) {
                                // goto LABEL_139;
                            }
                            if (self. >= init>) {
                                // goto LABEL_139;
                            }
                            if (v53 != 0) {
                                super.<init>(v138);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_139;
                                }
                                if (v21 < 2) {
                                    v56 = -(v21 != 1);
                                }
                                // label LABEL_95:
                                // label LABEL_96:
                                v136 = 0;
                                if (v138 <= 0) {
                                    // [for] for ( i = v137; ; i = v136 )                                           {                                             v118 = v58;                                             v137 = v95;                
                                    v138 = __PAIR64__((int)(v21 >>> 32), v56);
                                    if (v21 > 1) {
                                        break;
                                    }
                                    v121 = v136 + 1;
                                    if (v121 >= 0x100) {
        }
                                    // label LABEL_114:
                                    v122 = (0 + 1) | (0 & 0xFFFFFFFF00000000);
                                    v138 = v153;
                                    if (((int)v153) != 0) {
                                        v58 = (0 + 1) | (0 & 0xFFFFFFFF00000000);
                                        v94 = v121 + 1;
                                        if (v94 < 0x100) {
                                            // goto LABEL_96;
                                        }
                                        // goto LABEL_95;
                                    }
                                    v58 = ((int)(v122 + 1)) | (v122 & 0xFFFFFFFF00000000);
                                    if (arg0[0] == 0) {
                                        // goto LABEL_136;
                                    }
                                    v138 = arg0[0].i();
                                    v138 = e0.i(v138);
                                    if (v138 == 0) {
                                        // goto LABEL_136;
                                    }
                                    v138 = v138.e();
                                    v131 = new Fx();
                                    if (v131 != 0) {
                                        if (v131 == 0) {
                                            // goto LABEL_136;
                                        }
                                        super.<init>(v138, v43, stack[3], stack[4], stack[5], stack[6], stack[7]);
                                        if (0 != 0) {
                                            PopLocalFrame(v131);
                                        }
                                        return null;
                                    }
                                    // goto LABEL_139;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_139;
                                }
                                // goto LABEL_139;
                                v140 = 0;
                                if (arg0[0] != 0) {
                                    arg0[0][0] = /*value unresolved*/ null;
                                    if (v53 != 0) {
                                        v138 = v53.add(Rh.r(arg0[0]));
                                        // goto LABEL_114;
                                        // goto LABEL_139;
                                    }
                                    // goto LABEL_136;
                                    // goto LABEL_139;
                                }
                            }
                        }
                    }
                }
            }
        }
        // label LABEL_136:
        // label LABEL_137:
        // label LABEL_139:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3fddb970  (([Ljava/lang/Object;)La/CNN;)
    // lift confidence: low
    private static CNN r(Object[] arg0) {
            byte v7;
            long v11;
            long v32;
            long v33;

        if (arg0 == 0) {
            // goto LABEL_59;
        }
        if (arg0.length <= 0) {
            // goto LABEL_62;
        }
        v7 = arg0[0] instanceof O5;
        if (v7 == 0) {
            // label LABEL_62:
            return null;
        }
        v11 = new CNN();
        if (v11 == 0) {
            return null;
        }
        if (v11 == 0) {
            // goto LABEL_59;
        }
        super.<init>();
        if (arg0[0] == 0) {
            // goto LABEL_59;
        }
        v33 = arg0[0].i();
        if (v11 == 0) {
            // goto LABEL_59;
        }
        v32 = v11.V(v33);
        if (arg0[0] == 0) {
            // goto LABEL_59;
        }
        v33 = arg0[0].i();
        if (v32 == 0) {
            // goto LABEL_59;
        }
        v32 = v32.L(v33);
        if (arg0[0] == 0) {
            // goto LABEL_59;
        }
        v33 = arg0[0].i();
        if (v32 == 0) {
            // goto LABEL_59;
        }
        v32 = v32.c(v33);
        if (arg0[0] == 0) {
            // goto LABEL_59;
        }
        v33 = arg0[0].W();
        if (v32 == 0) {
            // goto LABEL_59;
        }
        v32 = v32.o(v33);
        if (arg0[0] == 0) {
            // goto LABEL_59;
        }
        v33 = arg0[0].W();
        if (v32 == 0) {
            // goto LABEL_59;
        }
        v32 = v32.m(v33);
        if (arg0[0] == 0) {
            // goto LABEL_59;
        }
        v33 = (int)(arg0[0].a());
        if (v32 == 0) {
            // goto LABEL_59;
        }
        v32 = v32.p(v33);
        if (arg0[0] == 0) {
            // label LABEL_59:
            // goto LABEL_62;
        }
        v33 = arg0[0].W();
        if (v32 != 0) {
            v32 = v32.K(v33);
            return null;
        }
        // goto LABEL_59;
    }

    // native EA: 0x46ef3fddc2a0  (([Ljava/lang/Object;)La/c;)
    // lift confidence: low
    private static c r(Object[] arg0) {
            byte v12;
            long v19;
            long v22;
            long v27;
            long v28;
            long v32;
            long v38;
            int v42;
            int v46;
            long v49;
            int v67;
            int v68;
            long v73;
            long v75;
            long v78;
            long v83;
            long v90;
            long v96;
            long v99;
            long v101;
            long v107;
            long v110;
            long v117;
            long v118;
            long v119;
            long v123;
            long v124;

        v119 = 1;
        if (arg0 == 0) {
            // goto LABEL_151;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_152;
        }
        if (O5.class == 0) {
            // goto LABEL_154;
        }
        if ((arg0[1] instanceof O5) == 0) {
            // label LABEL_109:
            // goto LABEL_152;
        }
        v119 = 0;
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if (Long.class == 0) {
            // goto LABEL_154;
        }
        v12 = arg0[0] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_109;
        }
        if (Long.class == 0) {
            // goto LABEL_154;
        }
        if (self.longValue == 0) {
            // goto LABEL_154;
        }
        if (arg0[0] == 0) {
            // goto LABEL_151;
        }
        v118 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_154;
        }
        if (Rh.class == 0) {
            // goto LABEL_154;
        }
        if (Rh.a == 0) {
            // goto LABEL_154;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_154;
        }
        v19 = Rh.a ^ v118;
        if (O5.class == 0) {
            // goto LABEL_154;
        }
        if (self.b == 0) {
            // goto LABEL_154;
        }
        if (arg0[1] == 0) {
            // goto LABEL_151;
        }
        v117 = arg0[1].b();
        if (((int)(NativeSupport.raw(64918, v124))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_154;
            }
            if (lookup == 0) {
                // goto LABEL_154;
            }
            v73 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_154;
            }
            // goto LABEL_154;
            if (Class.class == 0) {
                // goto LABEL_154;
            }
            v75 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_154;
            }
            v78 = env;
            NativeSupport.raw(a1, v75, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_154;
            }
            v75[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_154;
            }
            v75[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_154;
            }
            v83 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_154;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_154;
            }
            if (self.findStatic == 0) {
                // goto LABEL_154;
            }
            v73.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_154;
            }
            if (Integer.class == 0) {
                // goto LABEL_154;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_154;
            }
            if (Class.class == 0) {
                // goto LABEL_154;
            }
            v90 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_154;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_154;
            }
            v96 = GetStaticObjectField(Long.class);
            v90[0] = v96;
            v90[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_154;
            }
            v99 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_154;
            }
            if (Object.class == 0) {
                // goto LABEL_154;
            }
            v101 = new Object[3];
            v101[0] = v73;
            v101[1] = "\u00b5";
            v101[2] = v99;
            if (InternalUtil.class == 0) {
                // goto LABEL_154;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_154;
            }
            v124 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_154;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_154;
            }
            v124 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_154;
            }
            v107 = NewGlobalRef(v124);
            v124 = sub_46EF4360ED20(a1, 64918, v107);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v32 = InternalUtil.invokeSpread();
        v117 = v32.intValue();
        if (arg0[1] != 0) {
            v118 = arg0[1].K();
            if (NativeSupport.hasException()) {
                // goto LABEL_154;
            }
            if (ArrayList.class == 0) {
                // goto LABEL_154;
            }
            v38 = new ArrayList();
            if (v38 == 0) {
                // goto LABEL_154;
            }
            if (self. >= init>) {
                // goto LABEL_154;
            }
            if (v38 != 0) {
                super.<init>(v118);
                if (NativeSupport.hasException()) {
                    // goto LABEL_154;
                }
                if (v19 < 2) {
                    v42 = -(v19 != 1);
                }
                // label LABEL_44:
                // label LABEL_45:
                v123 = 0;
                v118 = v118;
                if (0 >= v118) {
                    while (1) {
                        v117 = __PAIR64__((int)(v19 >>> 32), v42);
                        if (v19 > 0) {
                            break;
                        }
                        v68 = v123 + 1;
                        if (((int)(v123 + 1)) >= 0x100) {
        }
                        // label LABEL_104:
                        ++v67;
                        v117 = v117;
                        if (v117 != 0) {
                            v46 = 0 + 1;
                            if (v46 < 0x100) {
                                // goto LABEL_45;
                            }
                            // goto LABEL_44;
                        }
                    }
                    v110 = new c();
                    if (v110 != 0) {
                        if (v110 == 0) {
                            // goto LABEL_151;
                        }
                        super.<init>();
                        if (v110 == 0) {
                            // goto LABEL_151;
                        }
                        v117 = v110.s(v117);
                        if (v117 == 0) {
                            // goto LABEL_151;
                        }
                        v117 = v117.B(v38);
                        if (0 != 0) {
                            PopLocalFrame(v117);
                        }
                        return null;
                    }
                    // goto LABEL_154;
                }
                if (CP_.class == 0) {
                    // goto LABEL_154;
                }
                v49 = new CP_();
                if (v49 == 0) {
                    // goto LABEL_154;
                }
                if (self. >= init>) {
                    // goto LABEL_154;
                }
                if (v49 != 0) {
                    super.<init>();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_154;
                    }
                    if (O5.class == 0) {
                        // goto LABEL_154;
                    }
                    if (self.i == 0) {
                        // goto LABEL_154;
                    }
                    if (arg0[1] != 0) {
                        v119 = arg0[1].i();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_154;
                        }
                        if (_v.class == 0) {
                            // goto LABEL_154;
                        }
                        if (_v.S == 0) {
                            // goto LABEL_154;
                        }
                        v119 = _v.S(v119);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_154;
                        }
                        if (CP_.class == 0) {
                            // goto LABEL_154;
                        }
                        if (self.F == 0) {
                            // goto LABEL_154;
                        }
                        if (v49 != 0) {
                            v118 = v49.F(v119);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_154;
                            }
                            if (O5.class == 0) {
                                // goto LABEL_154;
                            }
                            if (self.j == 0) {
                                // goto LABEL_154;
                            }
                            if (arg0[1] != 0) {
                                v119 = arg0[1].j();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_154;
                                }
                                if (CP_.class == 0) {
                                    // goto LABEL_154;
                                }
                                if (self.c == 0) {
                                    // goto LABEL_154;
                                }
                                if (v118 != 0) {
                                    v118 = v118.c(v119);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_154;
                                    }
                                    if (O5.class == 0) {
                                        // goto LABEL_154;
                                    }
                                    if (self.Q == 0) {
                                        // goto LABEL_154;
                                    }
                                    if (arg0[1] != 0) {
                                        v119 = arg0[1].Q();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_154;
                                        }
                                        if (CP_.class == 0) {
                                            // goto LABEL_154;
                                        }
                                        if (self.i == 0) {
                                            // goto LABEL_154;
                                        }
                                        if (v118 != 0) {
                                            v118 = v118.i(v119);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_154;
                                            }
                                            if (O5.class == 0) {
                                                // goto LABEL_154;
                                            }
                                            if (self.Q == 0) {
                                                // goto LABEL_154;
                                            }
                                            if (arg0[1] != 0) {
                                                v119 = arg0[1].Q();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_154;
                                                }
                                                if (CP_.class == 0) {
                                                    // goto LABEL_154;
                                                }
                                                if (self.X == 0) {
                                                    // goto LABEL_154;
                                                }
                                                if (v118 != 0) {
                                                    v118 = v118.X(v119);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_154;
                                                    }
                                                    if (O5.class == 0) {
                                                        // goto LABEL_154;
                                                    }
                                                    if (self.b == 0) {
                                                        // goto LABEL_154;
                                                    }
                                                    if (arg0[1] != 0) {
                                                        v119 = arg0[1].b();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_154;
                                                        }
                                                        if (CP_.class == 0) {
                                                            // goto LABEL_154;
                                                        }
                                                        if (self.D == 0) {
                                                            // goto LABEL_154;
                                                        }
                                                        if (v118 != 0) {
                                                            v118 = v118.D(v119);
                                                            if (v38 != 0) {
                                                                v117 = v38.add(v118);
                                                                // goto LABEL_104;
                                                                // goto LABEL_154;
                                                            }
                                                            // goto LABEL_151;
                                                            // goto LABEL_154;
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
                }
            }
        }
        // label LABEL_151:
        // label LABEL_152:
        // label LABEL_154:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3fdddbf0  (([Ljava/lang/Object;)La/Mt;)
    // lift confidence: low
    private static Mt B(Object[] arg0) {
            byte v12;
            long v19;
            long v24;
            long v27;
            long v32;
            long v33;
            int v40;
            int v44;
            long v48;
            int v58;
            int v59;
            int v64;
            long v66;
            long v68;
            long v71;
            long v76;
            long v92;
            long v94;
            long v100;
            long v103;
            long v111;
            long v112;
            long v114;
            long v116;
            long v117;
            long v119;

        if (arg0 == 0) {
            // goto LABEL_122;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_123;
        }
        if (O5.class == 0) {
            // goto LABEL_125;
        }
        if ((arg0[1] instanceof O5) == 0) {
            // label LABEL_75:
            // goto LABEL_123;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if (Long.class == 0) {
            // goto LABEL_125;
        }
        v12 = arg0[0] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_75;
        }
        if (Long.class == 0) {
            // goto LABEL_125;
        }
        if (self.longValue == 0) {
            // goto LABEL_125;
        }
        if (arg0[0] == 0) {
            // goto LABEL_122;
        }
        v112 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_125;
        }
        if (Rh.class == 0) {
            // goto LABEL_125;
        }
        if (Rh.a == 0) {
            // goto LABEL_125;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_125;
        }
        v19 = Rh.a ^ v112;
        if (O5.class == 0) {
            // goto LABEL_125;
        }
        if (self.K == 0) {
            // goto LABEL_125;
        }
        if (arg0[1] == 0) {
            // goto LABEL_122;
        }
        v111 = arg0[1].K();
        if (NativeSupport.hasException()) {
            // goto LABEL_125;
        }
        if (ArrayList.class == 0) {
            // goto LABEL_125;
        }
        v24 = new ArrayList();
        if (v24 == 0) {
            // goto LABEL_125;
        }
        if (self. >= init>) {
            // goto LABEL_125;
        }
        if (v24 == 0) {
            // goto LABEL_122;
        }
        super.<init>(v111);
        if (NativeSupport.hasException()) {
            // goto LABEL_125;
        }
        if (((int)(NativeSupport.raw(64919, v117))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_125;
            }
            if (lookup == 0) {
                // goto LABEL_125;
            }
            v66 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            // goto LABEL_125;
            if (Class.class == 0) {
                // goto LABEL_125;
            }
            v68 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_125;
            }
            v71 = env;
            NativeSupport.raw(a1, v68, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_125;
            }
            v68[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_125;
            }
            v68[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_125;
            }
            v76 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            if (Rh.class == 0) {
                // goto LABEL_125;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_125;
            }
            if (self.findStatic == 0) {
                // goto LABEL_125;
            }
            v66.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            if (Integer.class == 0) {
                // goto LABEL_125;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_125;
            }
            if (Class.class == 0) {
                // goto LABEL_125;
            }
            v119 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_125;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_125;
            }
            v119[0] = Long.TYPE;
            v119[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_125;
            }
            v92 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            if (Object.class == 0) {
                // goto LABEL_125;
            }
            v94 = new Object[3];
            v94[0] = v66;
            v94[1] = "\u00b5";
            v94[2] = v92;
            if (InternalUtil.class == 0) {
                // goto LABEL_125;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_125;
            }
            v117 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_125;
            }
            v117 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            v100 = NewGlobalRef(v117);
            v117 = sub_46EF4360ED20(a1, 64919, v100);
        }
        if (Object.class == 0) {
            // goto LABEL_125;
        }
        v27 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_125;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_125;
        }
        v32 = Long.valueOf();
        v27[0] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_125;
        }
        v33 = Long.valueOf();
        v27[1] = v33;
        if (NativeSupport.hasException()) {
            // goto LABEL_125;
        }
        // label LABEL_125:
        if (0 != 0) {
            PopLocalFrame(0);
        }
        return null;
        if (v19 < 2) {
            v40 = -(v19 != 1);
        }
        v116 = v40;
        // label LABEL_40:
        v114 = 0;
        v112 = v111;
        if (0 < v111) {
            if (nk.class == 0) {
                // goto LABEL_125;
            }
            v48 = new nk();
            if (v48 == 0) {
                // goto LABEL_125;
            }
            if (self. >= init>) {
                // goto LABEL_125;
            }
            if (v48 != 0) {
                super.<init>();
                if (NativeSupport.hasException()) {
                    // goto LABEL_125;
                }
                if (O5.class == 0) {
                    // goto LABEL_125;
                }
                if (self.G == 0) {
                    // goto LABEL_125;
                }
                if (arg0[1] != 0) {
                    if (NativeSupport.hasException()) {
                        // goto LABEL_125;
                    }
                    if (self.F == 0) {
                        // goto LABEL_125;
                    }
                    if (v48 != 0) {
                        v112 = v48.F(arg0[1].G());
                        if (NativeSupport.hasException()) {
                            // goto LABEL_125;
                        }
                        if (O5.class == 0) {
                            // goto LABEL_125;
                        }
                        if (self.j == 0) {
                            // goto LABEL_125;
                        }
                        if (arg0[1] != 0) {
                            if (NativeSupport.hasException()) {
                                // goto LABEL_125;
                            }
                            if (self.m == 0) {
                                // goto LABEL_125;
                            }
                            if (v112 != 0) {
                                v112 = v112.m(arg0[1].j());
                                if (v24 != 0) {
                                    v111 = v24.add(v112);
                                    // goto LABEL_70;
                                    // goto LABEL_125;
                                }
                                // goto LABEL_122;
                                // goto LABEL_125;
                            }
                        }
                    }
                }
            }
            // label LABEL_122:
            // label LABEL_123:
            // goto LABEL_125;
        }
        while (1) {
            v111 = __PAIR64__((int)(v19 >>> 32), v116);
            if (v19 > 1) {
                break;
            }
            v59 = v114 + 1;
            if (((int)(v114 + 1)) >= 0x100) {
        }
            // label LABEL_70:
            v64 = 0 + 1;
            v111 = 0x3A2EA5CF2ADB11EC;
            if (0x3A2EA5CF2ADB11EC != 0) {
                v44 = 0 + 1;
                if (v44 >= 0x100) {
                }
                // goto LABEL_40;
            }
            ++v58;
        }
        if (Mt.class == 0) {
            // goto LABEL_125;
        }
        v103 = new Mt();
        if (v103 == 0) {
            // goto LABEL_125;
        }
        if (self. >= init>) {
            // goto LABEL_125;
        }
        if (v103 == 0) {
            // goto LABEL_122;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_125;
        }
        if (self.f == 0) {
            // goto LABEL_125;
        }
        if (v103 == 0) {
            // goto LABEL_122;
        }
        v111 = v103.f(v24);
        if (NativeSupport.hasException()) {
            // goto LABEL_125;
        }
        if (O5.class == 0) {
            // goto LABEL_125;
        }
        if (self.b == 0) {
            // goto LABEL_125;
        }
        if (arg0[1] == 0) {
            // goto LABEL_122;
        }
        v112 = arg0[1].b();
        if (NativeSupport.hasException()) {
            // goto LABEL_125;
        }
        if (self.z == 0) {
            // goto LABEL_125;
        }
        if (v111 == 0) {
            // goto LABEL_122;
        }
        v111 = v111.z(v112);
        if (NativeSupport.hasException()) {
            // goto LABEL_125;
        }
        if (0 != 0) {
            PopLocalFrame(v111);
        }
    }

    // native EA: 0x46ef3fddf100  (([Ljava/lang/Object;)La/sf;)
    // lift confidence: low
    private static sf Y(Object[] arg0) {
        Object[] stack = new Object[256];
            byte v12;
            long v19;
            long v23;
            long v28;
            long v29;
            long v33;
            long v48;
            long v50;
            long v53;
            long v58;
            long v65;
            long v71;
            long v74;
            long v76;
            long v82;
            long v83;
            long v85;
            long v88;
            long v89;
            long v95;
            long v96;
            long v100;
            long v103;
            byte v105;
            long v107;
            long v108;
            long v110;
            long v113;
            long v117;
            long v119;
            long v124;
            long v125;
            long v130;
            long v132;
            long v136;
            long v138;
            long v144;
            long v146;
            long v148;
            long v153;
            long v154;
            long v158;
            long v159;
            long v163;
            long v165;
            long v172;
            long v177;
            long v186;
            long v188;
            long v194;
            long v196;
            long v199;
            long v200;
            long v205;
            long v207;
            long v208;

        if (arg0 == 0) {
            // goto LABEL_155;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_156;
        }
        if ((arg0[0] instanceof O5) == 0) {
            // label LABEL_8:
            // goto LABEL_156;
        }
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v12 = arg0[1] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_8;
        }
        if (arg0[1] == 0) {
            // goto LABEL_155;
        }
        v208 = arg0[1].longValue();
        v19 = Rh.a ^ v208;
        if (arg0[0] == 0) {
            // goto LABEL_155;
        }
        v207 = arg0[0].j();
        if (((int)(NativeSupport.raw(64920, v205))) == 0) {
            v48 = Object.lookup();
            return null;
            v50 = new Class[3];
            v53 = env;
            NativeSupport.raw(a1, v50, 0, MethodHandles.Lookup.class);
            v50[1] = String.class;
            v50[2] = MethodType.class;
            v58 = MethodType.methodType();
            v48.findStatic();
            v65 = new Class[2];
            v71 = GetStaticObjectField(Long.class);
            v65[0] = v71;
            v65[1] = Long.TYPE;
            v74 = MethodType.methodType();
            v76 = new Object[3];
            v76[0] = v48;
            v76[1] = "\u00b5";
            v76[2] = v74;
            v205 = InternalUtil.invokeMethodHandle();
            v205 = InternalUtil.spreadOf();
            v82 = NewGlobalRef(v205);
            v205 = sub_46EF4360ED20(a1, 64920, v82);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        v207 = v33.intValue();
        if (arg0[0] == 0) {
            // goto LABEL_155;
        }
        v208 = arg0[0].j();
        if (arg0[0] == 0) {
            // goto LABEL_155;
        }
        v207 = arg0[0].i();
        if (arg0[0] == 0) {
            // goto LABEL_155;
        }
        v207 = (int)(arg0[0].a());
        v208 = v207;
        if (v207 != 0) {
            // goto LABEL_45;
        }
        v207 = (int)(sub_46EF4360F560(a1, v207));
        if (NativeSupport.hasException()) {
            v83 = NativeSupport.exceptionOccurred();
            v85 = env;
            if (IllegalStateException.class != 0) {
                if ((NativeSupport.raw(a1, v83, IllegalStateException.class)) == 0) {
                    v105 = v83 instanceof IllegalStateException;
                    // label LABEL_141:
                    if (v105 != 0) {
                        // goto LABEL_143;
                    }
                    // label LABEL_188:
                    v159 = env;
                    // goto LABEL_189;
                }
                if (((int)(NativeSupport.raw(64921, v205))) != 0) {
                    // label LABEL_85:
                    v88 = env;
                    v89 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v89[0] = v83;
                    v95 = Long.valueOf();
                    v89[1] = v95;
                    v96 = Long.valueOf();
                    v89[2] = v96;
                    v100 = InternalUtil.invokeSpread();
                    if (v100 != 0) {
                        Throw();
                    } else {
                        v196 = env;
                        if (NullPointerException.class == 0) {
                            v108 = NativeSupport.raw(a1);
                            // goto LABEL_139;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_112;
                    // goto LABEL_138;
                }
                // label LABEL_112:
                v108 = NativeSupport.exceptionOccurred();
                // label LABEL_139:
                v146 = env;
                if (IllegalStateException.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_188;
                }
                v105 = NativeSupport.raw(a1, v108, IllegalStateException.class);
                // goto LABEL_141;
                v88 = env;
                if (Class.class == 0) {
                    // goto LABEL_138;
                }
                v110 = NativeSupport.raw(a1, 3, Class.class, 0);
                v88 = env;
                // label LABEL_138:
                v108 = NativeSupport.raw(a1);
                // goto LABEL_139;
                NativeSupport.raw(a1, v110, 2, v113);
                if (methodType == 0) {
                    // goto LABEL_112;
                }
                v117 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_112;
                }
                // goto LABEL_112;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_112;
                }
                v119 = env;
                if (self.findStatic == 0) {
                    v108 = NativeSupport.raw(a1);
                    // goto LABEL_139;
                }
                v200 = NativeSupport.raw(a1, "a");
                v107.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_112;
                }
                v124 = env;
                v125 = NativeSupport.raw(a1, 3, Class.class, 0, v200, v117);
                v124 = env;
                NativeSupport.raw(a1, v125, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_137;
                }
                v130 = env;
                if (Long.TYPE == 0) {
                    v144 = NativeSupport.raw(a1);
                    // goto LABEL_197;
                }
                v132 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v125[1] = v132;
                v125[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_137;
                }
                v136 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_137;
                }
                v124 = env;
                v138 = NativeSupport.raw(a1, 3, Object.class, 0, v125);
                v138[0] = v107;
                v138[1] = "\u00b5";
                v138[2] = v136;
                v205 = InternalUtil.invokeMethodHandle();
                v205 = InternalUtil.spreadOf();
                v199 = NewGlobalRef(v205);
                v205 = sub_46EF4360ED20(a1, 64921, v199);
                // goto LABEL_85;
                // label LABEL_137:
                v144 = NativeSupport.exceptionOccurred();
                // label LABEL_197:
                if ((v144 instanceof IllegalStateException) == 0) {
                    v159 = env;
                    // goto LABEL_189;
                }
                // label LABEL_143:
                if (((int)(NativeSupport.raw(64922, v205))) == 0) {
                    v163 = Object.lookup();
                    return null;
                    v165 = new Class[3];
                    v165[0] = MethodHandles.Lookup.class;
                    v165[1] = String.class;
                    v165[2] = MethodType.class;
                    v172 = MethodType.methodType();
                    return null;
                    v163.findStatic();
                    return null;
                    v177 = new Class[3];
                    v177[0] = Object.class;
                    v177[1] = Long.TYPE;
                    v177[2] = Long.TYPE;
                    v186 = MethodType.methodType();
                    v188 = new Object[3];
                    v188[0] = v163;
                    v188[1] = "\u00b5";
                    v188[2] = v186;
                    v205 = InternalUtil.invokeMethodHandle();
                    v205 = InternalUtil.spreadOf();
                    v194 = NewGlobalRef(v205);
                    v205 = sub_46EF4360ED20(a1, 64922, v194);
                }
                v148 = new Object[3];
                v148[0] = v144;
                v153 = Long.valueOf();
                v148[1] = v153;
                v154 = Long.valueOf();
                v148[2] = v154;
                v158 = InternalUtil.invokeSpread();
                if (v158 != 0) {
                    v159 = env;
                    // label LABEL_189:
                    NativeSupport.raw(a1);
                    return null;
                }
                // label LABEL_155:
                // label LABEL_156:
                return null;
                v144 = NativeSupport.raw(a1);
                // goto LABEL_197;
                NativeSupport.exceptionOccurred();
            } else {
                NativeSupport.raw(a1);
            }
            // goto LABEL_188;
        }
        if (((int)v158) != 0) {
            // goto LABEL_100;
        }
        // label LABEL_45:
        v207 = e0.i(v207);
        if (v207 == 0) {
            // goto LABEL_155;
        }
        v207 = v207.e();
        // label LABEL_100:
        v103 = new sf();
        if (v103 != 0) {
            if (v103 != 0) {
                super.<init>(v207, v208, v207, stack[3]);
                return null;
            }
            // goto LABEL_155;
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3fde14a0  ((Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;)
    // lift confidence: high
    private static IllegalStateException a(IllegalStateException arg0) {
        return arg0;
    }

    // native EA: 0x46ef3fde3fa0  ((JJ)I)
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
        if (Rh.class == 0) {
            // goto LABEL_138;
        }
        if (Rh.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Rh.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Rh.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Rh.c[0] != 0) {
            // goto LABEL_7;
        }
        if (Rh.class == 0) {
            // goto LABEL_138;
        }
        if (Rh.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Rh.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Rh.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Rh.b[0] != 0) && ((Rh.b[0] instanceof String) != 0)) {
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
                    v62 = ((-42) + ((v5 >> 35) & 0x7F)) + ((((-42) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Rh.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Rh.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Rh.b[0].toCharArray();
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
                        if (Rh.class == 0) {
                            break;
                        }
                        if (Rh.c == 0) {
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
                        if (Rh.c == 0) {
                            // goto LABEL_135;
                        }
                        Rh.c[(int)v6] = v50;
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

    // native EA: 0x46ef3fde1c90  (()V)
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
            long v85;
            long v86;
            long v87;
            long v88;
            long v89;
            long v90;
            long v91;
            long v92;
            long v93;
            long v94;
            long v95;
            long v96;
            long v97;
            Object[] v115 = new Object[3];
            Object[] v117 = new Object[4];
            Object[] v119 = new Object[4];
            Object[] v121 = new Object[7];
            Object[] v124 = new Object[8];
            Object[] v127 = new Object[8];
            Object[] v130 = new Object[4];
            Object[] v131 = new Object[8];
            Object[] v133 = new Object[6];
            Object[] v134 = new Object[6];
            Object[] v135 = new Object[11];

        if (((int)(NativeSupport.raw(64924, v97))) != 0) {
            if (Rh.b == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x4F005C00380040);
            v97 = v38.intern();
            v40 = NewGlobalRef(v97);
            v97 = sub_46EF4360ED20(env, 64924, v40);
            if (Rh.b == 0) {
                // goto LABEL_65;
            }
        }
        Rh.b[0] = v97;
        if (((int)(NativeSupport.raw(64925, v96))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            v96 = v42.intern();
            v44 = NewGlobalRef(v96);
            v96 = sub_46EF4360ED20(env, 64925, v44);
        }
        Rh.b[1] = v96;
        if (((int)(NativeSupport.raw(64926, v95))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&0x7800460052006F);
            v95 = v45.intern();
            v47 = NewGlobalRef(v95);
            v95 = sub_46EF4360ED20(env, 64926, v47);
        }
        Rh.b[2] = v95;
        Rh.b[3] = Integer.TYPE;
        if (((int)(NativeSupport.raw(64927, v94))) != 0) {
            if (Rh.c == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v48 = NativeSupport.newString(stack);
            v94 = v48.intern();
            v50 = NewGlobalRef(v94);
            v94 = sub_46EF4360ED20(env, 64927, v50);
            if (Rh.c == 0) {
                // goto LABEL_65;
            }
        }
        Rh.c[3] = v94;
        if (((int)(NativeSupport.raw(64928, v93))) != 0) {
        } else {
            __rdtsc();
            v51 = NativeSupport.newString(&0x69006D007A0009);
            v93 = v51.intern();
            v53 = NewGlobalRef(v93);
            v93 = sub_46EF4360ED20(env, 64928, v53);
        }
        Rh.b[4] = v93;
        Rh.b[5] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(64929, v92))) != 0) {
            if (Rh.c == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v54 = NativeSupport.newString(stack);
            v92 = v54.intern();
            v56 = NewGlobalRef(v92);
            v92 = sub_46EF4360ED20(env, 64929, v56);
            if (Rh.c == 0) {
                // goto LABEL_65;
            }
        }
        Rh.c[5] = v92;
        Rh.b[6] = Void.TYPE;
        if (((int)(NativeSupport.raw(64931, v91))) != 0) {
            if (Rh.c != 0) {
                // goto LABEL_46;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v57 = NativeSupport.newString(stack);
            v91 = v57.intern();
            v59 = NewGlobalRef(v91);
            v91 = sub_46EF4360ED20(env, 64931, v59);
            if (Rh.c != 0) {
                // label LABEL_46:
                Rh.c[6] = v91;
                if (((int)(NativeSupport.raw(64933, v90))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v60 = NativeSupport.newString(stack);
                    v90 = v60.intern();
                    v62 = NewGlobalRef(v90);
                    v90 = sub_46EF4360ED20(env, 64933, v62);
                }
                Rh.b[7] = v90;
                if (((int)(NativeSupport.raw(64934, v89))) != 0) {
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
                    v63 = NativeSupport.newString(stack);
                    v89 = v63.intern();
                    v65 = NewGlobalRef(v89);
                    v89 = sub_46EF4360ED20(env, 64934, v65);
                }
                Rh.b[8] = v89;
                if (((int)(NativeSupport.raw(64935, v88))) != 0) {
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
                    v66 = NativeSupport.newString(stack);
                    v88 = v66.intern();
                    v68 = NewGlobalRef(v88);
                    v88 = sub_46EF4360ED20(env, 64935, v68);
                }
                Rh.b[9] = v88;
                if (((int)(NativeSupport.raw(64936, v87))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v69 = NativeSupport.newString(stack);
                    v87 = v69.intern();
                    v71 = NewGlobalRef(v87);
                    v87 = sub_46EF4360ED20(env, 64936, v71);
                }
                Rh.b[10] = v87;
                if (((int)(NativeSupport.raw(64938, v86))) != 0) {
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
                    v72 = NativeSupport.newString(stack);
                    v86 = v72.intern();
                    v74 = NewGlobalRef(v86);
                    v86 = sub_46EF4360ED20(env, 64938, v74);
                }
                Rh.b[11] = v86;
                if (((int)(NativeSupport.raw(64940, v85))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v76 = NativeSupport.newString(stack);
                    v85 = v76.intern();
                    v78 = NewGlobalRef(v85);
                    v85 = sub_46EF4360ED20(env, 64940, v78);
                }
                Rh.b[12] = v85;
                if (((int)(NativeSupport.raw(64942, v84))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v80 = NativeSupport.newString(stack);
                    v84 = v80.intern();
                    v82 = NewGlobalRef(v84);
                    v84 = sub_46EF4360ED20(env, 64942, v82);
                }
                Rh.b[13] = v84;
                return;
            }
        }
        // label LABEL_65:
    }

    // native EA: 0x46ef3fde14b0  ((JJ)Ljava/lang/Class;)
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

        v53 = Rh.a(arg0);
        v54 = v53;
        if (Rh.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Rh.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Rh.b[0] == 0) || (v15 = Rh.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Rh.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Rh.class == 0) {
            // goto LABEL_41;
        }
        if (Rh.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Rh.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Rh.class, Rh.c);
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
        if (Rh.class == 0) {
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
        if (Rh.class == 0) {
            // goto LABEL_41;
        }
        if (Rh.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Rh.class, Rh.b);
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

    // native EA: 0x46ef3fde3740  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3fde3bc0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Rh.class == 0) {
            // goto LABEL_4;
        }
        if (Rh.a == 0) {
            // goto LABEL_4;
        }
        v30 = Rh.a(arg0);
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
                if (Rh.class == 0) {
                    // goto LABEL_4;
                }
                if (Rh.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Rh.b(v30);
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

    // native EA: 0x46ef3fde4e60  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Rh.class == 0) {
            // goto LABEL_4;
        }
        if (Rh.a == 0) {
            // goto LABEL_4;
        }
        v150 = Rh.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Rh.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Rh.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Rh.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Rh.b[0] != 0) {
            v16 = Rh.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Rh.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Rh.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Rh.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Rh.c[0] != 0) {
                        v150 = Rh.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Rh.c[0] != 0) {
                            v150 = Rh.c[0].substring(v151);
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
                            if (Rh.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Rh.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Rh.b(v150);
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
                            if (Rh.c[0] != 0) {
                                v150 = Rh.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Rh.c[0] != 0) {
                                    v150 = Rh.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Rh.c[0] != 0) {
                                        v150 = Rh.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Rh.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Rh.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Rh.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Rh.b == 0) {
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
                                                if (Rh.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Rh.b[(int)v151] = v124;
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
                                                        if (Rh.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Rh.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Rh.b(v150);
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
                                            if (Rh.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Rh.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(64930, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 64930, v94);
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
                                                if (((int)(NativeSupport.raw(64932, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 64932, v148);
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
                                            if (Rh.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Rh.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Rh.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Rh.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Rh.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Rh.b(&0x1D83B479B9C10);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Rh.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Rh.class == 0) {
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
        v108 = Rh.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Rh.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Rh.b[0].getKey();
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

    // native EA: 0x46ef3fde6e40  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3fde75c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Rh.class == 0) {
            // goto LABEL_4;
        }
        if (Rh.a == 0) {
            // goto LABEL_4;
        }
        v37 = Rh.a(arg0);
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
                if (Rh.class == 0) {
                    // goto LABEL_4;
                }
                if (Rh.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Rh.b(v37);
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

    // native EA: 0x46ef3fde7a20  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Rh.class == 0) {
            // goto LABEL_4;
        }
        if (Rh.a == 0) {
            // goto LABEL_4;
        }
        v315 = Rh.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Rh.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Rh.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Rh.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Rh.b[0] == 0) || (v16 = Rh.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Rh.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Rh.b[0] != 0) {
                v315 = Rh.b[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.c == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.c.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].substring(v316);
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
        if (Rh.class == 0) {
            // goto LABEL_4;
        }
        if (Rh.b == 0) {
            // goto LABEL_4;
        }
        v315 = Rh.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.c[0].substring(v316);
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
                if (Rh.class == 0) {
                    // goto LABEL_4;
                }
                if (Rh.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Rh.b(v315);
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
        if (Rh.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Rh.a == 0) {
                // goto LABEL_4;
            }
            v315 = Rh.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.c[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(64937, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 64937, v105);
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
            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.c[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = Rh.b(&0x1D83B479B9C10);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.c[0].getInterfaces();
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
                            if (Rh.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Rh.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Rh.b(v315);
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
                        if (Rh.b == 0) {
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
                        if (Rh.b == 0) {
                            // goto LABEL_289;
                        }
                        Rh.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(64939, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 64939, v172);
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
                        if (((int)(NativeSupport.raw(64941, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 64941, v197);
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
                        if (Rh.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Rh.b[0].getName();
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
                        if (Rh.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Rh.b[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.c[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.c[0][0];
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
                                if (((int)(NativeSupport.raw(64943, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 64943, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.c[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.c[0].toString();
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
                        if (Rh.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Rh.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Rh.b(&0x1D83B479B9C10);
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
            if (Rh.class == 0) {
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

    // native EA: 0x46ef3fdeaf40  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 169) {
            if ((((int)v138) != 78) && (((int)v138) != 83)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 239) || (((int)v138) == 170)) {
            // label LABEL_11:
            if (Rh.class == 0) {
                // goto LABEL_22;
            }
            if (Rh.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (Rh.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, Rh.class, Rh.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (Rh.b == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, Rh.class, Rh.b);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (Rh.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, Rh.class, Rh.a, arg4);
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
                        case 78:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 170:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 83:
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
        if (Rh.class == 0) {
            // goto LABEL_22;
        }
        if (Rh.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, Rh.class, Rh.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (Rh.b == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, Rh.class, Rh.b);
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
        if (Rh.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, Rh.class, Rh.a, arg4);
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
                                if (v138 == 181) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 113) {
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
        if (((int)(NativeSupport.raw(64944, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 64944, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(64947, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 64947, v110);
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
        if (((int)(NativeSupport.raw(64949, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 64949, v113);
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

    // native EA: 0x46ef3fdecd60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Rh.a(arg0);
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

    // native EA: 0x46ef3fded3e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Rh.class == 0) {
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
        if (Rh.class == 0) {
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
        if (((int)(NativeSupport.raw(64945, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 64945, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(64946, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 64946, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(64950, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 64950, v79);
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
            super.<init>(v86, Rh.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3fdee590  (()V)
    // lift confidence: high
    private static void _0f812cf6ad689838b1cd2a7b196371a1() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            Rh.a = odd.dw(v5.lookupClass());
            Rh.b = new Object[(int)14];
            Rh.c = new String[(int)14];
            Rh.a();
        }
    }

}
