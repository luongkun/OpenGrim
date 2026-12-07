package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/uB  (readable: SlotLock)
// module: Slot Lock
public class uB extends xC {

    private b0 s; // La/b0;
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public uB() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef40e4d600  ((La/Yb;)V)
    // lift confidence: low
    public void C(Yb arg0) {
            long v10;
            long v15;
            long v16;
            long v20;
            byte v22;
            long v24;
            long v25;
            long v31;
            long v32;
            long v36;
            byte v38;
            long v40;
            long v45;
            long v46;
            long v50;
            long v52;
            long v53;
            long v55;
            long v57;
            long v63;
            long v64;
            long v68;
            byte v70;
            long v73;
            long v75;
            long v76;
            long v79;
            long v82;
            long v84;
            long v91;
            long v93;
            long v100;
            long v103;
            long v105;
            long v111;
            long v113;
            long v115;
            long v117;
            long v120;
            long v125;
            long v132;
            long v138;
            long v141;
            long v143;
            long v149;
            long v151;
            long v152;
            long v154;
            long v156;
            long v158;
            long v162;
            long v164;
            long v165;
            long v169;
            long v170;
            long v174;
            long v176;
            long v183;
            long v188;
            long v191;
            long v199;
            long v201;
            long v207;
            long v211;
            long v212;
            long v218;
            long v222;
            long v227;
            long v229;
            long v234;
            long v238;
            long v240;
            long v246;
            long v249;
            long v251;
            long v254;
            long v259;
            long v265;
            long v271;
            long v274;
            long v276;
            long v282;
            long v284;
            long v286;
            long v289;
            long v291;
            long v298;
            long v303;
            long v306;
            long v315;
            long v317;
            long v325;
            long v326;
            long v332;
            long v334;
            long v338;
            long v340;
            long v346;
            long v350;
            long v352;
            long v358;
            long v359;
            long v360;
            long v362;
            long v368;
            long v369;
            long v373;
            byte v375;
            long v378;
            long v380;
            long v387;
            long v391;
            long v400;
            long v402;
            long v408;
            long v412;
            long v414;
            long v420;
            long v428;
            long v441;
            long v443;
            long v449;
            long v451;
            long v456;
            long v461;
            long v462;
            long v479;
            long v480;
            long v481;
            long v482;
            long v484;

        if (((int)(NativeSupport.raw(16054, v479))) == 0) {
            v115 = Object.lookup();
            return;
            v117 = new Class[3];
            v120 = env;
            NativeSupport.raw(a1, v117, 0, MethodHandles.Lookup.class);
            v117[1] = String.class;
            v117[2] = MethodType.class;
            v125 = MethodType.methodType();
            v115.findStatic();
            v132 = new Class[2];
            v138 = GetStaticObjectField(Long.class);
            v132[0] = v138;
            v132[1] = Long.TYPE;
            v141 = MethodType.methodType();
            v143 = new Object[3];
            v143[0] = v115;
            v143[1] = "\u00c7";
            v143[2] = v141;
            v479 = InternalUtil.invokeMethodHandle();
            v479 = InternalUtil.spreadOf();
            v149 = NewGlobalRef(v479);
            v479 = sub_46EF4360ED20(a1, 16054, v149);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v22 = v20.booleanValue();
        if (((int)(NativeSupport.raw(16055, v479))) != 0) {
            // goto LABEL_18;
        }
        if (Object.class == 0) {
            // goto LABEL_124;
        }
        if (lookup == 0) {
            // goto LABEL_124;
        }
        v151 = Object.lookup();
        // goto LABEL_124;
        v211 = env;
        if (Class.class == 0) {
            // goto LABEL_200;
        }
        v212 = NativeSupport.raw(a1, 3, Class.class, 0);
        v211 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_200;
        }
        NativeSupport.raw(a1, v212, 0, MethodHandles.Lookup.class);
        v211 = env;
        if (String.class == 0) {
            // goto LABEL_200;
        }
        NativeSupport.raw(a1, v212, 1, String.class);
        v211 = env;
        if (MethodType.class == 0) {
            // goto LABEL_200;
        }
        NativeSupport.raw(a1, v212, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_124;
        }
        v218 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_124;
        }
        if (uB.class == 0) {
            // goto LABEL_124;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_124;
        }
        v222 = env;
        if (self.findStatic == 0) {
            v152 = NativeSupport.raw(a1);
            // goto LABEL_125;
        }
        NativeSupport.raw(a1, aBxes);
        v151.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_124;
        }
        if (Boolean.class == 0) {
            // goto LABEL_124;
        }
        v227 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_231;
        }
        v481 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v211 = env;
        if (Class.class == 0) {
            // goto LABEL_200;
        }
        v229 = NativeSupport.raw(a1, 3, Class.class, 0);
        v211 = env;
        if (Object.class == 0) {
            // goto LABEL_200;
        }
        NativeSupport.raw(a1, v229, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_124;
        }
        v227 = env;
        if (Long.TYPE == 0) {
            // label LABEL_231:
            v152 = NativeSupport.raw(a1);
            // goto LABEL_125;
        }
        v234 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v229[1] = v234;
        v229[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_124;
        }
        v238 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_124;
        }
        v211 = env;
        if (Object.class == 0) {
            // label LABEL_200:
            v152 = NativeSupport.raw(a1);
            // goto LABEL_125;
        }
        v240 = NativeSupport.raw(a1, 3, Object.class, 0, v229, v218);
        v240[0] = v151;
        v240[1] = "\u00fc";
        v240[2] = v238;
        if (InternalUtil.class == 0) {
            // goto LABEL_124;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_124;
        }
        v479 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_124;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_124;
        }
        v479 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_124;
        }
        v246 = NewGlobalRef(v479);
        v479 = sub_46EF4360ED20(a1, 16055, v246);
        // label LABEL_18:
        v24 = env;
        if (Object.class == 0) {
            v154 = NativeSupport.raw(a1);
            // goto LABEL_130;
        }
        v25 = NativeSupport.raw(a1, 3, Object.class, 0);
        v25[0] = self;
        if (Long.class == 0) {
            // goto LABEL_128;
        }
        if (Long.class == 0) {
            // goto LABEL_128;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_128;
        }
        v31 = Long.valueOf();
        v25[1] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_124;
        }
        v32 = Long.valueOf();
        v25[2] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_124;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_128;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_128;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_128;
        }
        v36 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_124:
            v152 = NativeSupport.exceptionOccurred();
            // label LABEL_125:
            v113 = env;
            if (Pl.class == 0) {
                // goto LABEL_238;
            }
            if ((NativeSupport.raw(a1, v152, Pl.class)) == 0) {
                // goto LABEL_239;
            }
            // label LABEL_132:
            if (((int)(NativeSupport.raw(16056, v479))) != 0) {
                // goto LABEL_133;
            }
            v174 = Object.lookup();
            return;
            v176 = new Class[3];
            v176[0] = MethodHandles.Lookup.class;
            v176[1] = String.class;
            v176[2] = MethodType.class;
            v183 = MethodType.methodType();
            return;
            v174.findStatic();
            return;
            v188 = new Class[3];
            v191 = env;
            NativeSupport.raw(a1, v188, 0, Object.class);
            v188[1] = Long.TYPE;
            v188[2] = Long.TYPE;
            v199 = MethodType.methodType();
            v201 = new Object[3];
            v201[0] = v174;
            v201[1] = "\u00c7";
            v201[2] = v199;
            v479 = InternalUtil.invokeMethodHandle();
            v479 = InternalUtil.spreadOf();
            v207 = NewGlobalRef(v479);
            // goto LABEL_173;
        }
        // label LABEL_128:
        v154 = NativeSupport.exceptionOccurred();
        // label LABEL_130:
        v156 = env;
        if (Pl.class == 0) {
            // goto LABEL_359;
        }
        if ((NativeSupport.raw(a1, v154, Pl.class)) == 0) {
            // goto LABEL_360;
        }
        // goto LABEL_132;
        v38 = v36.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_124;
        }
        if (v38 == 0) {
            return;
        }
        if (((int)(NativeSupport.raw(16058, v479))) == 0) {
            v249 = Object.lookup();
            return;
            v251 = new Class[3];
            v254 = env;
            NativeSupport.raw(a1, v251, 0, MethodHandles.Lookup.class);
            v251[1] = String.class;
            v251[2] = MethodType.class;
            v259 = MethodType.methodType();
            v481 = v249.findStatic();
            return;
            v265 = new Class[2];
            v271 = GetStaticObjectField(Long.class);
            v265[0] = v271;
            v265[1] = Long.TYPE;
            v274 = MethodType.methodType();
            v276 = new Object[3];
            v276[0] = v249;
            v276[1] = "q";
            v276[2] = v274;
            v479 = InternalUtil.invokeMethodHandle();
            v479 = InternalUtil.spreadOf();
            v282 = NewGlobalRef(v479);
            v479 = sub_46EF4360ED20(a1, 16058, v282);
        }
        v40 = new Object[2];
        v45 = Long.valueOf();
        v40[0] = v45;
        v46 = Long.valueOf();
        v40[1] = v46;
        v50 = InternalUtil.invokeSpread();
        if (self == 0) {
            v52 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_240;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_234;
            }
        }
        if (uB.class == 0) {
            // label LABEL_241:
            v286 = NativeSupport.exceptionOccurred();
            // goto LABEL_242;
        }
        v52 = env;
        if (self.s == 0) {
            // label LABEL_240:
            v286 = NativeSupport.raw(a1);
            // label LABEL_242:
            v156 = env;
            if (Pl.class == 0) {
                // goto LABEL_359;
            }
            if ((NativeSupport.raw(a1, v286, Pl.class)) == 0) {
                // goto LABEL_360;
            }
            // goto LABEL_244;
        }
        v53 = NativeSupport.raw(a1, self, self.s);
        if (NativeSupport.hasException()) {
            // goto LABEL_234;
        }
        if (((int)(NativeSupport.raw(16060, v479))) != 0) {
            // goto LABEL_47;
        }
        if (Object.class == 0) {
            // goto LABEL_234;
        }
        if (lookup == 0) {
            // goto LABEL_234;
        }
        v480 = Object.lookup();
        // goto LABEL_234;
        v325 = env;
        if (Class.class == 0) {
            // goto LABEL_303;
        }
        v326 = NativeSupport.raw(a1, 3, Class.class, 0);
        v325 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_303;
        }
        NativeSupport.raw(a1, v326, 0, MethodHandles.Lookup.class);
        v325 = env;
        if (String.class == 0) {
            // goto LABEL_303;
        }
        NativeSupport.raw(a1, v326, 1, String.class);
        v325 = env;
        if (MethodType.class == 0) {
            // goto LABEL_303;
        }
        NativeSupport.raw(a1, v326, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_234;
        }
        v332 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_234;
        }
        // goto LABEL_234;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_234;
        }
        v334 = env;
        if (self.findStatic == 0) {
            v284 = NativeSupport.raw(a1);
            // goto LABEL_235;
        }
        NativeSupport.raw(a1, aBxes);
        v482 = v480.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_234;
        }
        if (Boolean.class == 0) {
            // goto LABEL_234;
        }
        v338 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_322;
        }
        v484 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v325 = env;
        if (Class.class == 0) {
            // goto LABEL_303;
        }
        v340 = NativeSupport.raw(a1, 3, Class.class, 0);
        v325 = env;
        if (Object.class == 0) {
            // goto LABEL_303;
        }
        NativeSupport.raw(a1, v340, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_234;
        }
        v338 = env;
        if (Long.TYPE == 0) {
            // label LABEL_322:
            v284 = NativeSupport.raw(a1);
            // goto LABEL_235;
        }
        v346 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v340[1] = v346;
        v340[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_234;
        }
        v350 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_234;
        }
        v325 = env;
        if (Object.class == 0) {
            // label LABEL_303:
            v284 = NativeSupport.raw(a1);
            // goto LABEL_235;
        }
        v352 = NativeSupport.raw(a1, 3, Object.class, 0, v340, v332);
        v352[0] = v480;
        v352[1] = "\u00fc";
        v352[2] = v350;
        if (InternalUtil.class == 0) {
            // goto LABEL_234;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_234;
        }
        v479 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_234;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_234;
        }
        v479 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_234;
        }
        v358 = NewGlobalRef(v479);
        v479 = sub_46EF4360ED20(a1, 16060, v358);
        // label LABEL_47:
        v55 = env;
        if (Object.class == 0) {
            v286 = NativeSupport.raw(a1);
            // goto LABEL_242;
        }
        v57 = NativeSupport.raw(a1, 3, Object.class, 0);
        v57[0] = v53;
        if (Long.class == 0) {
            // goto LABEL_241;
        }
        if (Long.class == 0) {
            // goto LABEL_241;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_241;
        }
        v63 = Long.valueOf();
        v57[1] = v63;
        if (NativeSupport.hasException()) {
            // goto LABEL_234;
        }
        v64 = Long.valueOf();
        v57[2] = v64;
        if (NativeSupport.hasException()) {
            // goto LABEL_234;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_241;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_241;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_241;
        }
        v68 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_234:
            v284 = NativeSupport.exceptionOccurred();
            // label LABEL_235:
            v113 = env;
            if (Pl.class == 0) {
                // goto LABEL_238;
            }
            if ((NativeSupport.raw(a1, v284, Pl.class)) == 0) {
                // goto LABEL_239;
            }
            // label LABEL_244:
            if (((int)(NativeSupport.raw(16062, v479))) != 0) {
                // label LABEL_133:
                v158 = new Object[3];
                v158[0] = v284;
                // goto LABEL_137;
            }
            v289 = Object.lookup();
            return;
            v291 = new Class[3];
            v291[0] = MethodHandles.Lookup.class;
            v291[1] = String.class;
            v291[2] = MethodType.class;
            v298 = MethodType.methodType();
            return;
            v480 = v289.findStatic();
            return;
            v303 = new Class[3];
            v306 = env;
            NativeSupport.raw(a1, v303, 0, Object.class);
            v303[1] = Long.TYPE;
            v303[2] = Long.TYPE;
            v315 = MethodType.methodType();
            v317 = new Object[3];
            v317[0] = v289;
            v317[1] = "\u00c7";
            v317[2] = v315;
            v479 = InternalUtil.invokeMethodHandle();
            v479 = InternalUtil.spreadOf();
            v207 = NewGlobalRef(v479);
            // label LABEL_173:
            v479 = sub_46EF4360ED20(a1, 16062, v207);
            // goto LABEL_133;
        }
        if (Boolean.class == 0) {
            // goto LABEL_241;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_241;
        }
        v70 = v68.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_234;
        }
        if (v22 != 0) {
            // goto LABEL_363;
        }
        if (v70 == 0) {
            return;
        }
        if (((int)(NativeSupport.raw(16063, v479))) != 0) {
            // goto LABEL_308;
        }
        if (Object.class == 0) {
            // goto LABEL_321;
        }
        if (lookup == 0) {
            // goto LABEL_321;
        }
        v73 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_91;
        }
        // goto LABEL_321;
        v75 = env;
        if (Class.class == 0) {
            // goto LABEL_323;
        }
        v76 = NativeSupport.raw(a1, 3, Class.class, 0);
        v75 = env;
        // label LABEL_323:
        v359 = NativeSupport.raw(a1);
        // label LABEL_324:
        v156 = env;
        if ((NativeSupport.raw(a1, v359, Pl.class)) != 0) {
            // label LABEL_326:
            if (((int)(NativeSupport.raw(16065, v479))) == 0) {
                v378 = Object.lookup();
                return;
                v380 = new Class[3];
                v380[0] = MethodHandles.Lookup.class;
                v380[1] = String.class;
                v380[2] = MethodType.class;
                v387 = MethodType.methodType();
                return;
                v481 = v378.findStatic();
                return;
                v391 = new Class[3];
                v391[0] = Object.class;
                v391[1] = Long.TYPE;
                v391[2] = Long.TYPE;
                v400 = MethodType.methodType();
                v402 = new Object[3];
                v402[0] = v378;
                v402[1] = "\u00c7";
                v402[2] = v400;
                v479 = InternalUtil.invokeMethodHandle();
                v479 = InternalUtil.spreadOf();
                v408 = NewGlobalRef(v479);
                v479 = sub_46EF4360ED20(a1, 16065, v408);
            }
            v162 = new Object[3];
            v162[0] = v359;
            // label LABEL_137:
            v164 = Long.valueOf();
            v162[1] = v164;
            v165 = Long.valueOf();
            v162[2] = v165;
            v169 = InternalUtil.invokeSpread();
            if (v169 == 0) {
                return;
            }
            v170 = env;
            // label LABEL_361:
            NativeSupport.raw(a1, v169);
            return;
        }
        // label LABEL_360:
        v170 = env;
        // goto LABEL_361;
        // label LABEL_359:
        NativeSupport.raw(a1);
        // goto LABEL_360;
        NativeSupport.raw(a1, v76, 2, v79);
        if (methodType == 0) {
            // goto LABEL_321;
        }
        v82 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_91;
        }
        // goto LABEL_321;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_321;
        }
        v84 = env;
        if (self.findStatic == 0) {
            v359 = NativeSupport.raw(a1);
            // goto LABEL_324;
        }
        NativeSupport.raw(a1, aBxes);
        v480 = v73.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_91;
        }
        if (Boolean.class == 0) {
            // goto LABEL_321;
        }
        v91 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_306;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v75 = env;
        if (Class.class == 0) {
            // goto LABEL_323;
        }
        v93 = NativeSupport.raw(a1, 4, Class.class, 0);
        v75 = env;
        if (Object.class == 0) {
            // goto LABEL_323;
        }
        NativeSupport.raw(a1, v93, 0, Object.class);
        v93[1] = Object.class;
        if (Long.class == 0) {
            // label LABEL_321:
            v359 = NativeSupport.exceptionOccurred();
            // goto LABEL_324;
        }
        v91 = env;
        if (Long.TYPE == 0) {
            // label LABEL_306:
            v359 = NativeSupport.raw(a1);
            // goto LABEL_324;
        }
        v100 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v93[2] = v100;
        v93[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_321;
        }
        v103 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_91;
        }
        v75 = env;
        if (Object.class == 0) {
            // goto LABEL_323;
        }
        v105 = NativeSupport.raw(a1, 3, Object.class, 0, v93, v82);
        v105[0] = v73;
        v105[1] = "\u00fc";
        v105[2] = v103;
        if (InternalUtil.class == 0) {
            // goto LABEL_321;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_321;
        }
        v479 = InternalUtil.invokeMethodHandle();
        // label LABEL_91:
        v111 = NativeSupport.exceptionOccurred();
        v113 = env;
        if ((NativeSupport.raw(a1, v111, Pl.class)) == 0) {
            // goto LABEL_239;
        }
        // goto LABEL_326;
        // label LABEL_238:
        NativeSupport.raw(a1);
        // label LABEL_239:
        Throw(v111);
        return;
        v360 = NewGlobalRef(v479);
        v479 = sub_46EF4360ED20(a1, 16063, v360);
        // label LABEL_308:
        v75 = env;
        if (Object.class == 0) {
            // goto LABEL_323;
        }
        v362 = NativeSupport.raw(a1, 4, Object.class, 0);
        v362[0] = arg0;
        v362[1] = v50;
        if (Long.class == 0) {
            // goto LABEL_321;
        }
        if (Long.class == 0) {
            // goto LABEL_321;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_321;
        }
        v368 = Long.valueOf();
        v362[2] = v368;
        if (NativeSupport.hasException()) {
            // goto LABEL_321;
        }
        v369 = Long.valueOf();
        v362[3] = v369;
        if (NativeSupport.hasException()) {
            // goto LABEL_321;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_321;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_321;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_321;
        }
        v373 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_321;
        }
        if (Boolean.class == 0) {
            // goto LABEL_321;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_321;
        }
        v375 = v373.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_321;
        }
        // label LABEL_363:
        if (v375 == 0) {
            return;
        }
        if (((int)(NativeSupport.raw(16067, v479))) == 0) {
            v412 = Object.lookup();
            return;
            v414 = new Class[3];
            v414[0] = MethodHandles.Lookup.class;
            v414[1] = String.class;
            v414[2] = MethodType.class;
            v420 = MethodType.methodType();
            return;
            v480 = v412.findStatic();
            v428 = new Class[4];
            v428[0] = Object.class;
            v428[1] = Boolean.TYPE;
            v428[2] = Long.TYPE;
            v428[3] = Long.TYPE;
            v441 = MethodType.methodType();
            v443 = new Object[3];
            v443[0] = v412;
            v443[1] = "\u00fc";
            v443[2] = v441;
            v479 = InternalUtil.invokeMethodHandle();
            v479 = InternalUtil.spreadOf();
            v449 = NewGlobalRef(v479);
            v479 = sub_46EF4360ED20(a1, 16067, v449);
        }
        v451 = new Object[4];
        v451[0] = arg0;
        v456 = Boolean.valueOf();
        v451[1] = v456;
        v461 = Long.valueOf();
        v451[2] = v461;
        v462 = Long.valueOf();
        v451[3] = v462;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef40e528e0  ((La/Ym;)V)
    // lift confidence: low
    public void f(Ym arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v24;
            long v29;
            long v30;
            long v34;
            long v36;
            long v41;
            long v42;
            long v46;
            long v48;
            long v53;
            long v54;
            long v58;
            long v60;
            long v65;
            long v66;
            long v70;
            long v81;
            long v83;
            long v90;
            long v98;
            long v107;
            long v109;
            long v115;
            long v117;
            long v122;
            long v123;
            long v127;
            long v130;
            long v132;
            long v133;
            long v140;
            long v142;
            long v148;
            long v150;
            long v151;
            long v156;
            long v159;
            long v161;
            long v167;
            long v169;
            long v174;
            long v175;
            long v179;
            long v182;
            long v184;
            long v185;
            long v192;
            long v194;
            long v200;
            long v203;
            long v208;
            long v210;
            long v212;
            long v218;
            long v220;
            long v221;
            long v225;
            long v229;
            long v233;
            int v237;
            long v239;
            long v241;
            long v242;
            long v249;
            long v251;
            long v254;
            long v257;
            long v259;
            long v265;
            long v268;
            long v270;
            long v276;
            long v278;
            long v279;
            long v284;
            long v285;
            long v289;
            long v292;
            long v294;
            long v301;
            long v309;
            long v315;
            long v318;
            long v320;
            long v326;
            long v328;
            long v333;
            long v334;
            long v338;
            long v341;
            long v343;
            long v350;
            long v358;
            long v364;
            long v367;
            long v369;
            long v375;
            long v377;
            long v382;
            long v383;
            long v387;
            long v390;
            long v392;
            long v399;
            long v407;
            long v413;
            long v416;
            long v418;
            long v424;
            long v426;
            long v431;
            long v432;
            long v436;
            long v439;
            long v441;
            long v444;
            long v448;
            long v453;
            long v458;
            long v461;
            long v463;
            long v469;
            long v471;
            long v476;
            long v477;
            long v481;
            long v483;
            long v485;
            long v492;
            long v494;
            long v499;
            long v501;
            long v502;
            long v506;
            long v511;
            long v518;
            long v521;
            long v523;
            long v529;
            long v531;
            long v535;
            long v541;
            long v542;
            long v548;
            long v549;
            long v554;
            int v555;
            long v564;
            long v566;
            long v573;
            long v581;
            long v587;
            long v590;
            long v592;
            long v598;
            long v600;
            long v602;
            long v608;
            long v613;
            long v616;
            long v624;
            long v626;
            long v630;
            long v632;
            long v634;
            long v641;
            long v647;
            long v653;
            long v656;
            long v658;
            long v662;
            long v664;
            long v666;
            long v672;
            long v677;
            long v680;
            long v688;
            long v690;
            long v694;
            long v696;
            long v698;
            long v704;
            long v709;
            long v718;
            long v720;
            long v724;
            long v725;
            long v726;
            long v728;
            long v730;
            long v732;
            long v739;
            long v744;
            long v753;
            long v755;
            long v761;
            long v764;
            long v765;
            long v770;
            long v775;
            long v777;
            long v778;
            long v785;
            long v787;
            long v793;
            long v794;
            long v799;
            long v801;
            long v804;
            long v806;
            long v812;
            long v813;
            long v814;
            byte v819;
            long v821;
            long v822;
            byte v824;
            long v825;
            long v829;
            long v831;
            long v832;
            long v839;
            long v841;
            long v847;
            long v848;
            long v853;
            long v855;
            long v858;
            long v860;
            long v866;
            long v867;
            long v869;
            long v875;
            long v876;
            long v880;
            long v882;
            long v885;
            long v887;
            long v888;
            long v895;
            long v897;
            long v903;
            long v904;
            long v909;
            long v911;
            long v914;
            long v916;
            long v922;
            long v923;
            long v925;
            long v931;
            long v932;
            long v936;
            long v938;
            long v939;
            long v942;
            long v944;
            long v951;
            long v956;
            long v965;
            long v967;
            long v974;
            long v979;
            long v980;
            long v984;
            long v986;
            long v988;
            long v994;
            long v995;
            long v999;
            long v1001;
            long v1004;
            long v1010;
            long v1019;
            long v1021;
            long v1023;
            long v1034;
            long v1035;
            long v1036;
            long v1037;
            long v1038;
            long v1039;
            long v1043;
            long v1044;
            long v1046;
            long v1050;
            long v1060;

        if (uB.class == 0) {
            // goto LABEL_4;
        }
        if (uB.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v9 = uB.a ^ 0xC232E8F4D8C;
        if (((int)(NativeSupport.raw(16069, v1034))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v564 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v566 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v566[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v566[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v566[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v573 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v564.findStatic();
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
            v581 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v587 = GetStaticObjectField(Long.class);
            v581[0] = v587;
            v581[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v590 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v592 = new Object[3];
            v592[0] = v564;
            v592[1] = "\u00c7";
            v592[2] = v590;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v1034 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v1034 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v598 = NewGlobalRef(v1034);
            v1034 = sub_46EF4360ED20(a1, 16069, v598);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v1035 = (int)(v21.booleanValue());
        if (((int)(NativeSupport.raw(16070, v1034))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v600 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v602 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v602[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v602[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v602[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v608 = MethodType.methodType();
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
            v600.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v613 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v616 = env;
            NativeSupport.raw(a1, v613, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v613[1] = Long.TYPE;
            v613[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v624 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v626 = new Object[3];
            v626[0] = v600;
            v626[1] = "\u00fc";
            v626[2] = v624;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v1034 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v1034 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v630 = NewGlobalRef(v1034);
            v1034 = sub_46EF4360ED20(a1, 16070, v630);
        }
        v24 = new Object[3];
        v24[0] = arg0;
        v29 = Long.valueOf();
        v24[1] = v29;
        v30 = Long.valueOf();
        v24[2] = v30;
        v34 = InternalUtil.invokeSpread();
        v1050 = v1035;
        if (((int)(NativeSupport.raw(16071, v1034))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v632 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v634 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v634[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v634[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v634[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v641 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (uB.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v1043 = v632.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v647 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v653 = GetStaticObjectField(Long.class);
            v647[0] = v653;
            v647[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v656 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v658 = new Object[3];
            v658[0] = v632;
            v658[1] = "\u00c7";
            v658[2] = v656;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v1034 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v1034 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v662 = NewGlobalRef(v1034);
            v1034 = sub_46EF4360ED20(a1, 16071, v662);
        }
        v36 = new Object[2];
        v41 = Long.valueOf();
        v36[0] = v41;
        v42 = Long.valueOf();
        v36[1] = v42;
        v46 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(16073, v1034))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v664 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v666 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v666[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v666[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v666[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v672 = MethodType.methodType();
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
            v664.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v677 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v680 = env;
            NativeSupport.raw(a1, v677, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v677[1] = Long.TYPE;
            v677[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v688 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v690 = new Object[3];
            v690[0] = v664;
            v690[1] = "\u00fc";
            v690[2] = v688;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v1034 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v1034 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v694 = NewGlobalRef(v1034);
            v1034 = sub_46EF4360ED20(a1, 16073, v694);
        }
        v48 = new Object[3];
        v48[0] = v34;
        v53 = Long.valueOf();
        v48[1] = v53;
        v54 = Long.valueOf();
        v48[2] = v54;
        v58 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(16074, v1034))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v696 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v698 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v698[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v698[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v698[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v704 = MethodType.methodType();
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
            v1046 = v696.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v709 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v709[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v709[1] = Long.TYPE;
            v709[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v718 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v720 = new Object[3];
            v720[0] = v696;
            v720[1] = "\u00fc";
            v720[2] = v718;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v1034 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v1034 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v724 = NewGlobalRef(v1034);
            v1034 = sub_46EF4360ED20(a1, 16074, v724);
        }
        v60 = new Object[3];
        v60[0] = v58;
        v65 = Long.valueOf();
        v60[1] = v65;
        v66 = Long.valueOf();
        v60[2] = v66;
        v70 = InternalUtil.invokeSpread();
        v1035 = 0;
        v1060 = uB.a ^ 0x2154D35CD3473CEF;
        while (1) {
            v1044 = 0;
            if (self.size == 0) {
                break;
            }
            if (v70 == 0) {
                // goto LABEL_874;
            }
            v1036 = v70.size();
            if (NativeSupport.hasException()) {
                break;
            }
            if (((int)v1035) >= ((int)v1036)) {
                break;
            }
            v1036 = v1044;
            if (self.get == 0) {
                break;
            }
            if (v70 == 0) {
                // goto LABEL_874;
            }
            v1035 = v70.get(v1036);
            if (NativeSupport.hasException()) {
                break;
            }
            if (CuF.class == 0) {
                break;
            }
            if ((v1035 instanceof CuF) == 0) {
                // goto LABEL_875;
            }
            v1035 = v1050;
            if (((int)(NativeSupport.raw(16075, v1034))) == 0) {
                if (Object.class == 0) {
                    break;
                }
                if (lookup == 0) {
                    break;
                }
                v81 = Object.lookup();
                if (NativeSupport.hasException()) {
                    break;
                }
                break;
                if (Class.class == 0) {
                    break;
                }
                v83 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    break;
                }
                v83[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    break;
                }
                v83[1] = String.class;
                if (MethodType.class == 0) {
                    break;
                }
                v83[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    break;
                }
                v90 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    break;
                }
                break;
                if (MethodHandles.Lookup.class == 0) {
                    break;
                }
                if (self.findStatic == 0) {
                    break;
                }
                v81.findStatic();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (Integer.class == 0) {
                    break;
                }
                if (Integer.TYPE == 0) {
                    break;
                }
                if (Class.class == 0) {
                    break;
                }
                v98 = new Class[3];
                if (Object.class == 0) {
                    break;
                }
                v98[0] = Object.class;
                if (Long.class == 0) {
                    break;
                }
                if (Long.TYPE == 0) {
                    break;
                }
                v98[1] = Long.TYPE;
                v98[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    break;
                }
                v107 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (Object.class == 0) {
                    break;
                }
                v109 = new Object[3];
                v109[0] = v81;
                v109[1] = "\u00fc";
                v109[2] = v107;
                if (InternalUtil.class == 0) {
                    break;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    break;
                }
                v1034 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (InternalUtil.spreadOf == 0) {
                    break;
                }
                v1034 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    break;
                }
                v115 = NewGlobalRef(v1034);
                v1034 = sub_46EF4360ED20(a1, 16075, v115);
            }
            if (Object.class == 0) {
                break;
            }
            v117 = new Object[3];
            v117[0] = v1035;
            if (Long.class == 0) {
                break;
            }
            if (Long.valueOf == 0) {
                break;
            }
            v122 = Long.valueOf();
            v117[1] = v122;
            if (NativeSupport.hasException()) {
                break;
            }
            v123 = Long.valueOf();
            v117[2] = v123;
            if (NativeSupport.hasException()) {
                break;
            }
            if (InternalUtil.class == 0) {
                break;
            }
            if (InternalUtil.invokeSpread == 0) {
                break;
            }
            v127 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                break;
            }
            if (Integer.class == 0) {
                break;
            }
            if (self.intValue == 0) {
                break;
            }
            v1036 = v127.intValue();
            if (NativeSupport.hasException()) {
                break;
            }
            if (((int)v1035) == 0) {
                // goto LABEL_478;
            }
            if (((int)(NativeSupport.raw(16076, v1034))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_655;
                }
                if (lookup == 0) {
                    // goto LABEL_655;
                }
                v130 = Object.lookup();
                // goto LABEL_655;
                v132 = env;
                if (Class.class == 0) {
                    // goto LABEL_654;
                }
                v133 = NativeSupport.raw(a1, 3, Class.class, 0);
                v132 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_654;
                }
                NativeSupport.raw(a1, v133, 0, MethodHandles.Lookup.class);
                v132 = env;
                if (String.class == 0) {
                    // goto LABEL_654;
                }
                NativeSupport.raw(a1, v133, 1, String.class);
                v132 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_654;
                }
                NativeSupport.raw(a1, v133, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_655;
                }
                v140 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_655;
                }
                // goto LABEL_655;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_655;
                }
                v142 = env;
                if (self.findStatic == 0) {
                    v764 = NativeSupport.raw(a1);
                    // goto LABEL_662;
                }
                NativeSupport.raw(a1, aBxes);
                v130.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_655;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_655;
                }
                v148 = env;
                if (Boolean.TYPE == 0) {
                    // goto LABEL_661;
                }
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v132 = env;
                // label LABEL_654:
                v764 = NativeSupport.raw(a1);
                // goto LABEL_662;
                NativeSupport.raw(a1, v150, 0, v151);
                if (Long.class == 0) {
                    // goto LABEL_655;
                }
                v148 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_661:
                    v764 = NativeSupport.raw(a1);
                    // label LABEL_662:
                    v770 = env;
                    if ((NativeSupport.raw(a1, v764, Pl.class)) == 0) {
                        if ((v764 instanceof Pl) == 0) {
                            // goto LABEL_913;
                        }
                        // label LABEL_899:
                        // label LABEL_726:
                        if (((int)(NativeSupport.raw(16080, v1034))) != 0) {
                            // goto LABEL_810;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_894;
                        }
                        if (lookup == 0) {
                            // goto LABEL_894;
                        }
                        v829 = Object.lookup();
                        // goto LABEL_894;
                        v831 = env;
                        if (Class.class == 0) {
                            // goto LABEL_823;
                        }
                        v832 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v831 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_823;
                        }
                        NativeSupport.raw(a1, v832, 0, MethodHandles.Lookup.class);
                        v831 = env;
                        if (String.class == 0) {
                            // goto LABEL_823;
                        }
                        NativeSupport.raw(a1, v832, 1, String.class);
                        v831 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_823;
                        }
                        NativeSupport.raw(a1, v832, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_894;
                        }
                        v839 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_894;
                        }
                        // goto LABEL_894;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_894;
                        }
                        v841 = env;
                        if (self.findStatic == 0) {
                            v882 = NativeSupport.raw(a1);
                            // goto LABEL_905;
                        }
                        v1021 = NativeSupport.raw(a1, aBxes);
                        v829.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_894;
                        }
                        if (Pl.class == 0) {
                            // goto LABEL_829;
                        }
                        v847 = env;
                        if (Class.class == 0) {
                            // goto LABEL_755;
                        }
                        v848 = NativeSupport.raw(a1, 3, Class.class, 0, v1021, v839, MethodHandles.Lookup.class);
                        v847 = env;
                        if (Object.class == 0) {
                            // goto LABEL_755;
                        }
                        NativeSupport.raw(a1, v848, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_754;
                        }
                        v853 = env;
                        if (Long.TYPE != 0) {
                            v855 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v848[1] = v855;
                            v848[2] = Long.TYPE;
                            if ((MethodType.class == 0) || (, v858 = MethodType.methodType(), NativeSupport.hasException())) {
                                // label LABEL_754:
                            } else {
                                v847 = env;
                                v860 = NativeSupport.raw(a1, 3, Object.class, 0, v848);
                                v860[0] = v829;
                                v860[1] = "\u00c7";
                                v860[2] = v858;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_754;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_754;
                                }
                                v1034 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_754;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_754;
                                }
                                v1034 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_754;
                                }
                                v923 = NewGlobalRef(v1034);
                                v1034 = sub_46EF4360ED20(a1, 16080, v923);
                                // label LABEL_810:
                                v831 = env;
                                v925 = NativeSupport.raw(a1, 3, Object.class, 0);
                                v925[0] = v764;
                                v931 = Long.valueOf();
                                v925[1] = v931;
                                v932 = Long.valueOf();
                                v925[2] = v932;
                                v936 = InternalUtil.invokeSpread();
                                if (v936 != 0) {
                                    Throw();
                                    // goto LABEL_894;
                                }
                                v1001 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // goto LABEL_894;
                                v882 = NativeSupport.raw(a1);
                                // label LABEL_905:
                                v728 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_912;
                                }
                                if ((NativeSupport.raw(a1, v882, Pl.class)) == 0) {
                                    // goto LABEL_913;
                                }
                                // label LABEL_907:
                                // label LABEL_779:
                                if (((int)(NativeSupport.raw(16083, v1034))) != 0) {
                                    // goto LABEL_878;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_903;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_903;
                                }
                                v885 = Object.lookup();
                                // goto LABEL_903;
                                v887 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_891;
                                }
                                v888 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v887 = env;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_891;
                                }
                                NativeSupport.raw(a1, v888, 0, MethodHandles.Lookup.class);
                                v887 = env;
                                if (String.class == 0) {
                                    // goto LABEL_891;
                                }
                                NativeSupport.raw(a1, v888, 1, String.class);
                                v887 = env;
                                if (MethodType.class == 0) {
                                    // goto LABEL_891;
                                }
                                NativeSupport.raw(a1, v888, 2, MethodType.class);
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_903;
                                }
                                v895 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_903;
                                }
                                // goto LABEL_903;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_903;
                                }
                                v897 = env;
                                if (self.findStatic == 0) {
                                    v939 = NativeSupport.raw(a1);
                                    // goto LABEL_909;
                                }
                                v1023 = NativeSupport.raw(a1, aBxes);
                                v885.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_903;
                                }
                                v903 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_808;
                                }
                                v904 = NativeSupport.raw(a1, 3, Class.class, 0, v1023, v895, MethodHandles.Lookup.class);
                                v903 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_808;
                                }
                                NativeSupport.raw(a1, v904, 0, Object.class);
                                if (Long.class == 0) {
                                    // goto LABEL_807;
                                }
                                v909 = env;
                                if (Long.TYPE != 0) {
                                    v911 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                    v904[1] = v911;
                                    v904[2] = Long.TYPE;
                                    if ((MethodType.class == 0) || (, v914 = MethodType.methodType(), NativeSupport.hasException())) {
                                        // label LABEL_807:
                                    } else {
                                        v903 = env;
                                        v916 = NativeSupport.raw(a1, 3, Object.class, 0, v904);
                                        v916[0] = v885;
                                        v916[1] = "\u00c7";
                                        v916[2] = v914;
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_807;
                                        }
                                        if (InternalUtil.invokeMethodHandle == 0) {
                                            // goto LABEL_807;
                                        }
                                        v1034 = InternalUtil.invokeMethodHandle();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_807;
                                        }
                                        if (InternalUtil.spreadOf == 0) {
                                            // goto LABEL_807;
                                        }
                                        v1034 = InternalUtil.spreadOf();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_807;
                                        }
                                        v986 = NewGlobalRef(v1034);
                                        v1034 = sub_46EF4360ED20(a1, 16083, v986);
                                        // label LABEL_878:
                                        v887 = env;
                                        v988 = NativeSupport.raw(a1, 3, Object.class, 0);
                                        v988[0] = v882;
                                        v994 = Long.valueOf();
                                        v988[1] = v994;
                                        v995 = Long.valueOf();
                                        v988[2] = v995;
                                        v999 = InternalUtil.invokeSpread();
                                        if (v999 != 0) {
                                            Throw();
                                            // goto LABEL_903;
                                        }
                                        v1004 = env;
                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                        // goto LABEL_903;
                                        v939 = NativeSupport.raw(a1);
                                        // label LABEL_909:
                                        v728 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_912;
                                        }
                                        if ((NativeSupport.raw(a1, v939, Pl.class)) == 0) {
                                            // goto LABEL_913;
                                        }
                                        // label LABEL_911:
                                        // label LABEL_833:
                                        if (((int)(NativeSupport.raw(16084, v1034))) == 0) {
                                            if (Object.class == 0) {
                                                break;
                                            }
                                            if (lookup == 0) {
                                                break;
                                            }
                                            v942 = Object.lookup();
                                            if (NativeSupport.hasException()) {
                                                break;
                                            }
                                            break;
                                            if (Class.class == 0) {
                                                break;
                                            }
                                            v944 = new Class[3];
                                            if (MethodHandles.Lookup.class == 0) {
                                                break;
                                            }
                                            v944[0] = MethodHandles.Lookup.class;
                                            if (String.class == 0) {
                                                break;
                                            }
                                            v944[1] = String.class;
                                            if (MethodType.class == 0) {
                                                break;
                                            }
                                            v944[2] = MethodType.class;
                                            if (MethodType.methodType == 0) {
                                                break;
                                            }
                                            v951 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                break;
                                            }
                                            break;
                                            if (MethodHandles.Lookup.class == 0) {
                                                break;
                                            }
                                            if (self.findStatic == 0) {
                                                break;
                                            }
                                            v942.findStatic();
                                            if (NativeSupport.hasException()) {
                                                break;
                                            }
                                            break;
                                            if (Class.class == 0) {
                                                break;
                                            }
                                            v956 = new Class[3];
                                            if (Object.class == 0) {
                                                break;
                                            }
                                            v956[0] = Object.class;
                                            if (Long.class == 0) {
                                                break;
                                            }
                                            if (Long.TYPE == 0) {
                                                break;
                                            }
                                            v956[1] = Long.TYPE;
                                            v956[2] = Long.TYPE;
                                            if (MethodType.class == 0) {
                                                break;
                                            }
                                            v965 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                break;
                                            }
                                            if (Object.class == 0) {
                                                break;
                                            }
                                            v967 = new Object[3];
                                            v967[0] = v942;
                                            v967[1] = "\u00c7";
                                            v967[2] = v965;
                                            if (InternalUtil.class == 0) {
                                                break;
                                            }
                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                break;
                                            }
                                            v1034 = InternalUtil.invokeMethodHandle();
                                            if (NativeSupport.hasException()) {
                                                break;
                                            }
                                            if (InternalUtil.spreadOf == 0) {
                                                break;
                                            }
                                            v1034 = InternalUtil.spreadOf();
                                            if (NativeSupport.hasException()) {
                                                break;
                                            }
                                            v761 = NewGlobalRef(v1034);
                                            // goto LABEL_862;
                                        }
                                        // label LABEL_863:
                                        if (Object.class == 0) {
                                            break;
                                        }
                                        v974 = new Object[3];
                                        v974[0] = v939;
                                        if (Long.class == 0) {
                                            break;
                                        }
                                        if (Long.valueOf == 0) {
                                            break;
                                        }
                                        v979 = Long.valueOf();
                                        v974[1] = v979;
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v980 = Long.valueOf();
                                        v974[2] = v980;
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (InternalUtil.class == 0) {
                                            break;
                                        }
                                        if (InternalUtil.invokeSpread == 0) {
                                            break;
                                        }
                                        v984 = InternalUtil.invokeSpread();
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (v984 != 0) {
                                            Throw();
                                            break;
                                        }
                                        // label LABEL_874:
                                        // label LABEL_875:
                                        break;
                                        // label LABEL_903:
                                        v939 = NativeSupport.exceptionOccurred();
                                        // goto LABEL_909;
                                        // label LABEL_891:
                                        v939 = NativeSupport.raw(a1);
                                        // goto LABEL_909;
                                        // label LABEL_808:
                                        v922 = NativeSupport.raw(a1);
                                    }
                                } else {
                                    v922 = NativeSupport.raw(a1);
                                }
                                if ((v922 instanceof Pl) != 0) {
                                    // goto LABEL_833;
                                }
                                // label LABEL_900:
                                Throw(v922);
                                break;
                                // label LABEL_829:
                                v726 = NativeSupport.exceptionOccurred();
                                // label LABEL_712:
                                // goto LABEL_913;
                                // label LABEL_894:
                                v882 = NativeSupport.exceptionOccurred();
                                // goto LABEL_905;
                                // label LABEL_823:
                                v882 = NativeSupport.raw(a1);
                                // goto LABEL_905;
                                // label LABEL_755:
                                v866 = NativeSupport.raw(a1);
                            }
                        } else {
                            v866 = NativeSupport.raw(a1);
                        }
                        if ((v866 instanceof Pl) != 0) {
                            // goto LABEL_779;
                        }
                        // goto LABEL_900;
                    }
                    // label LABEL_668:
                    if (((int)(NativeSupport.raw(16077, v1034))) != 0) {
                        // goto LABEL_757;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_827;
                    }
                    if (lookup == 0) {
                        // goto LABEL_827;
                    }
                    v775 = Object.lookup();
                    // goto LABEL_827;
                    v777 = env;
                    if (Class.class == 0) {
                        // goto LABEL_824;
                    }
                    v778 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v777 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_824;
                    }
                    NativeSupport.raw(a1, v778, 0, MethodHandles.Lookup.class);
                    v777 = env;
                    if (String.class == 0) {
                        // goto LABEL_824;
                    }
                    NativeSupport.raw(a1, v778, 1, String.class);
                    v777 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_824;
                    }
                    NativeSupport.raw(a1, v778, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_827;
                    }
                    v785 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_827;
                    }
                    // goto LABEL_827;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_827;
                    }
                    v787 = env;
                    if (self.findStatic == 0) {
                        v825 = NativeSupport.raw(a1);
                        // goto LABEL_896;
                    }
                    v1019 = NativeSupport.raw(a1, aBxes);
                    v775.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_827;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_829;
                    }
                    v793 = env;
                    if (Class.class == 0) {
                        // goto LABEL_697;
                    }
                    v794 = NativeSupport.raw(a1, 3, Class.class, 0, v1019, v785, MethodHandles.Lookup.class);
                    v793 = env;
                    if (Object.class == 0) {
                        // goto LABEL_697;
                    }
                    NativeSupport.raw(a1, v794, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_696;
                    }
                    v799 = env;
                    if (Long.TYPE != 0) {
                        v801 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v794[1] = v801;
                        v794[2] = Long.TYPE;
                        if ((MethodType.class == 0) || (, v804 = MethodType.methodType(), NativeSupport.hasException())) {
                            // label LABEL_696:
                        } else {
                            v793 = env;
                            v806 = NativeSupport.raw(a1, 3, Object.class, 0, v794);
                            v806[0] = v775;
                            v806[1] = "\u00c7";
                            v806[2] = v804;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_696;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_696;
                            }
                            v1034 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_696;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_696;
                            }
                            v1034 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_696;
                            }
                            v867 = NewGlobalRef(v1034);
                            v1034 = sub_46EF4360ED20(a1, 16077, v867);
                            // label LABEL_757:
                            v777 = env;
                            v869 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v869[0] = v726;
                            v875 = Long.valueOf();
                            v869[1] = v875;
                            v876 = Long.valueOf();
                            v869[2] = v876;
                            v880 = InternalUtil.invokeSpread();
                            if (v880 != 0) {
                                Throw();
                                // goto LABEL_827;
                            }
                            v938 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_827;
                            v825 = NativeSupport.raw(a1);
                            // label LABEL_896:
                            v728 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_912;
                            }
                            v824 = NativeSupport.raw(a1, v825, Pl.class);
                            // label LABEL_898:
                            if (v824 == 0) {
                                // goto LABEL_913;
                            }
                            // goto LABEL_899;
                            // label LABEL_827:
                            v825 = NativeSupport.exceptionOccurred();
                            // goto LABEL_896;
                            // label LABEL_824:
                            v825 = NativeSupport.raw(a1);
                            // goto LABEL_896;
                            // label LABEL_697:
                            v812 = NativeSupport.raw(a1);
                        }
                    } else {
                        v812 = NativeSupport.raw(a1);
                    }
                    if ((v812 instanceof Pl) != 0) {
                        // goto LABEL_726;
                    }
                    // goto LABEL_900;
                    // label LABEL_711:
                    NativeSupport.raw(a1);
                    // goto LABEL_712;
                }
                v156 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v150[1] = v156;
                v150[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_655;
                }
                v159 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_655;
                }
                v132 = env;
                if (Object.class == 0) {
                    // goto LABEL_654;
                }
                v161 = NativeSupport.raw(a1, 3, Object.class, 0, v150, v140);
                v161[0] = v130;
                v161[1] = "\u00fc";
                v161[2] = v159;
                // label LABEL_655:
                v764 = NativeSupport.exceptionOccurred();
                // goto LABEL_662;
                v167 = NewGlobalRef(v1034);
                v1034 = sub_46EF4360ED20(a1, 16076, v167);
            }
            v132 = env;
            if (Object.class == 0) {
                // goto LABEL_654;
            }
            v169 = NativeSupport.raw(a1, 3, Object.class, 0);
            v169[0] = v812;
            v174 = Long.valueOf();
            v169[1] = v174;
            if (NativeSupport.hasException()) {
                // goto LABEL_655;
            }
            v175 = Long.valueOf();
            v169[2] = v175;
            if (NativeSupport.hasException()) {
                // goto LABEL_655;
            }
            v179 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_655;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_655;
            }
            v1035 = (int)(v179.booleanValue());
            if (NativeSupport.hasException()) {
                // goto LABEL_655;
            }
            if (((int)v1035) != 0) {
                v1035 = v1036;
                v1036 = v1050;
                if (((int)v1050) != 0) {
                    v1036 = 6650;
                    if (((int)(NativeSupport.raw(16081, v1034))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_707;
                        }
                        if (lookup == 0) {
                            // goto LABEL_707;
                        }
                        v182 = Object.lookup();
                        // goto LABEL_707;
                        v184 = env;
                        if (Class.class == 0) {
                            // goto LABEL_700;
                        }
                        v185 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v184 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_700;
                        }
                        NativeSupport.raw(a1, v185, 0, MethodHandles.Lookup.class);
                        v184 = env;
                        if (String.class == 0) {
                            // goto LABEL_700;
                        }
                        NativeSupport.raw(a1, v185, 1, String.class);
                        v184 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_700;
                        }
                        NativeSupport.raw(a1, v185, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_707;
                        }
                        v192 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_707;
                        }
                        // goto LABEL_707;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_707;
                        }
                        v194 = env;
                        if (self.findStatic == 0) {
                            v813 = NativeSupport.raw(a1);
                            // goto LABEL_708;
                        }
                        NativeSupport.raw(a1, "a");
                        v182.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_707;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_707;
                        }
                        v200 = env;
                        if (Integer.TYPE == 0) {
                            // goto LABEL_699;
                        }
                        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                        v184 = env;
                        if (Class.class == 0) {
                            // label LABEL_700:
                            v813 = NativeSupport.raw(a1);
                            // goto LABEL_708;
                        }
                        v203 = NativeSupport.raw(a1, 2, Class.class, 0);
                        v203[0] = Integer.TYPE;
                        if (Long.class == 0) {
                            // goto LABEL_707;
                        }
                        v200 = env;
                        if (Long.TYPE == 0) {
                            // label LABEL_699:
                            v813 = NativeSupport.raw(a1);
                            // goto LABEL_708;
                        }
                        v208 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v203[1] = v208;
                        if (MethodType.class == 0) {
                            // goto LABEL_707;
                        }
                        v210 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_707;
                        }
                        v184 = env;
                        if (Object.class == 0) {
                            // goto LABEL_700;
                        }
                        v212 = NativeSupport.raw(a1, 3, Object.class, 0, v203, v192);
                        v212[0] = v182;
                        v212[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
                        v212[2] = v210;
                        // label LABEL_707:
                        v813 = NativeSupport.exceptionOccurred();
                        // label LABEL_708:
                        v770 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_711;
                        }
                        if ((NativeSupport.raw(a1, v813, Pl.class)) != 0) {
                            // goto LABEL_907;
                        }
                        v819 = v813 instanceof Pl;
                        // label LABEL_773:
                        if (v819 == 0) {
                            // goto LABEL_913;
                        }
                        // goto LABEL_911;
                        v218 = NewGlobalRef(v1034);
                        v1034 = sub_46EF4360ED20(a1, 16081, v218);
                    }
                    v220 = env;
                    if (Object.class == 0) {
                        v814 = NativeSupport.raw(a1);
                        // goto LABEL_703;
                    }
                    v221 = NativeSupport.raw(a1, 2, Object.class, 0);
                    if (Integer.class == 0) {
                        // goto LABEL_702;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_702;
                    }
                    if (Integer.valueOf == 0) {
                        // goto LABEL_702;
                    }
                    v225 = Integer.valueOf();
                    v221[0] = v225;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_707;
                    }
                    // label LABEL_702:
                    v814 = NativeSupport.exceptionOccurred();
                    // label LABEL_703:
                    v770 = env;
                    if ((NativeSupport.raw(a1, v814, Pl.class)) != 0) {
                        // goto LABEL_907;
                    }
                    if ((v814 instanceof Pl) == 0) {
                        // goto LABEL_913;
                    }
                    // goto LABEL_911;
                    // goto LABEL_711;
                    if (Integer.valueOf == 0) {
                        // goto LABEL_707;
                    }
                    v229 = Integer.valueOf();
                    v221[1] = v229;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_707;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_707;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_707;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_707;
                    }
                    v233 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_707;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_707;
                    }
                    if (self.intValue == 0) {
                        // goto LABEL_707;
                    }
                    v1036 = v233.intValue();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_707;
                    }
                    if (((int)v1035) >= ((int)v1036)) {
                        // goto LABEL_477;
                    }
                    v1036 = v1036;
                    if (uB.class == 0) {
                        // goto LABEL_715;
                    }
                    if (self.E == 0) {
                        // goto LABEL_715;
                    }
                    if (self == 0) {
                        v821 = env;
                        if (NullPointerException.class != 0) {
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // label LABEL_715:
                            v822 = NativeSupport.exceptionOccurred();
                        } else {
                            v822 = NativeSupport.raw(a1);
                        }
                        v728 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_912;
                        }
                        v819 = NativeSupport.raw(a1, v822, Pl.class);
                        // goto LABEL_773;
                    }
                    v1035 = self.E(v1036);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_715;
                    }
        }
                if (v1036 != 0) {
                    v1036 = v1044;
                    if (((int)(NativeSupport.raw(16085, v1034))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_618;
                        }
                        if (lookup == 0) {
                            // goto LABEL_618;
                        }
                        v239 = Object.lookup();
                        // goto LABEL_618;
                        v241 = env;
                        if (Class.class == 0) {
                            // goto LABEL_619;
                        }
                        v242 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v241 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_619;
                        }
                        NativeSupport.raw(a1, v242, 0, MethodHandles.Lookup.class);
                        v241 = env;
                        if (String.class == 0) {
                            // goto LABEL_619;
                        }
                        NativeSupport.raw(a1, v242, 1, String.class);
                        v241 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_619;
                        }
                        NativeSupport.raw(a1, v242, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_618;
                        }
                        v249 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_618;
                        }
                        // goto LABEL_618;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_618;
                        }
                        v251 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_621;
                        }
                        NativeSupport.raw(a1, aBxes);
                        v239.findStatic();
                        // label LABEL_618:
                        v725 = NativeSupport.exceptionOccurred();
                        // goto LABEL_622;
                        v257 = env;
                        if (TYPE == 0) {
                            // goto LABEL_620;
                        }
                        NativeSupport.raw(a1, v254, TYPE);
                        v241 = env;
                        if (Class.class == 0) {
                            // goto LABEL_619;
                        }
                        v259 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v241 = env;
                        if (Object.class == 0) {
                            // goto LABEL_619;
                        }
                        NativeSupport.raw(a1, v259, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_618;
                        }
                        v257 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_620;
                        }
                        v265 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v259[1] = v265;
                        v259[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_618;
                        }
                        v268 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_618;
                        }
                        v241 = env;
                        if (Object.class == 0) {
                            // goto LABEL_619;
                        }
                        v270 = NativeSupport.raw(a1, 3, Object.class, 0, v259, v249);
                        v270[0] = v239;
                        v270[1] = "\u00fc";
                        v270[2] = v268;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_618;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_618;
                        }
                        v1034 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_618;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_618;
                        }
                        v1034 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_618;
                        }
                        v276 = NewGlobalRef(v1034);
                        v1034 = sub_46EF4360ED20(a1, 16085, v276);
                    }
                    v278 = env;
                    if (Object.class == 0) {
                        // goto LABEL_657;
                    }
                    v279 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v279[0] = v34;
                    if (Long.class == 0) {
                        // goto LABEL_658;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_658;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_658;
                    }
                    v284 = Long.valueOf();
                    v279[1] = v284;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_618;
                    }
                    v285 = Long.valueOf();
                    v279[2] = v285;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_618;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_658;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_658;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_658;
                    }
                    v289 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_618;
                    }
                    // label LABEL_658:
                    v765 = NativeSupport.exceptionOccurred();
                    // goto LABEL_718;
                    v1037 = v289.method();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_618;
                    }
                    if (((int)(NativeSupport.raw(16086, v1034))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_618;
                        }
                        if (lookup == 0) {
                            // goto LABEL_618;
                        }
                        v292 = Object.lookup();
                        // goto LABEL_618;
                        v241 = env;
                        if (Class.class == 0) {
                            // goto LABEL_619;
                        }
                        v294 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v241 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_619;
                        }
                        NativeSupport.raw(a1, v294, 0, MethodHandles.Lookup.class);
                        v241 = env;
                        if (String.class == 0) {
                            // goto LABEL_619;
                        }
                        NativeSupport.raw(a1, v294, 1, String.class);
                        v241 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_619;
                        }
                        NativeSupport.raw(a1, v294, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_618;
                        }
                        v301 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_618;
                        }
                        // goto LABEL_618;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_618;
                        }
                        v251 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_621;
                        }
                        NativeSupport.raw(a1, aBxes);
                        v292.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_618;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_618;
                        }
                        v257 = env;
                        if (Integer.TYPE == 0) {
                            // goto LABEL_620;
                        }
                        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                        v241 = env;
                        if (Class.class == 0) {
                            // goto LABEL_619;
                        }
                        v309 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v241 = env;
                        if (Object.class == 0) {
                            // goto LABEL_619;
                        }
                        NativeSupport.raw(a1, v309, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_618;
                        }
                        v257 = env;
                        if (Long.TYPE == 0) {
                            // label LABEL_620:
                            v725 = NativeSupport.raw(a1);
                            // goto LABEL_622;
                        }
                        v315 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v309[1] = v315;
                        v309[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_618;
                        }
                        v318 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_618;
                        }
                        v241 = env;
                        if (Object.class == 0) {
                            // goto LABEL_619;
                        }
                        v320 = NativeSupport.raw(a1, 3, Object.class, 0, v309, v301);
                        v320[0] = v292;
                        v320[1] = "\u00fc";
                        v320[2] = v318;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_618;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_618;
                        }
                        v1034 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_618;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_618;
                        }
                        v1034 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_618;
                        }
                        v326 = NewGlobalRef(v1034);
                        v1034 = sub_46EF4360ED20(a1, 16086, v326);
                    }
                    v278 = env;
                    if (Object.class == 0) {
                        // goto LABEL_657;
                    }
                    v328 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v328[0] = v1035;
                    if (Long.class == 0) {
                        // goto LABEL_658;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_658;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_658;
                    }
                    v333 = Long.valueOf();
                    v328[1] = v333;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_618;
                    }
                    v334 = Long.valueOf();
                    v328[2] = v334;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_618;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_658;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_658;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_658;
                    }
                    v338 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_618;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_658;
                    }
                    if (self.intValue == 0) {
                        // goto LABEL_658;
                    }
                    v1038 = v338.intValue();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_618;
                    }
                    v1037 = (float)(v1037 + v1038);
                    if (((int)(NativeSupport.raw(16087, v1034))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_618;
                        }
                        if (lookup == 0) {
                            // goto LABEL_618;
                        }
                        v341 = Object.lookup();
                        // goto LABEL_618;
                        v241 = env;
                        if (Class.class == 0) {
                            // goto LABEL_619;
                        }
                        v343 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v241 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_619;
                        }
                        NativeSupport.raw(a1, v343, 0, MethodHandles.Lookup.class);
                        v241 = env;
                        if (String.class == 0) {
                            // goto LABEL_619;
                        }
                        NativeSupport.raw(a1, v343, 1, String.class);
                        v241 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_619;
                        }
                        NativeSupport.raw(a1, v343, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_618;
                        }
                        v350 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_618;
                        }
                        // goto LABEL_618;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_618;
                        }
                        v251 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_621;
                        }
                        NativeSupport.raw(a1, aBxes);
                        v341.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_618;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_618;
                        }
                        v257 = env;
                        if (Integer.TYPE == 0) {
                            // goto LABEL_620;
                        }
                        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                        v241 = env;
                        if (Class.class == 0) {
                            // goto LABEL_619;
                        }
                        v358 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v241 = env;
                        if (Object.class == 0) {
                            // goto LABEL_619;
                        }
                        NativeSupport.raw(a1, v358, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_618;
                        }
                        v257 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_620;
                        }
                        v364 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v358[1] = v364;
                        v358[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_618;
                        }
                        v367 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_618;
                        }
                        v241 = env;
                        if (Object.class == 0) {
                            // goto LABEL_619;
                        }
                        v369 = NativeSupport.raw(a1, 3, Object.class, 0, v358, v350);
                        v369[0] = v341;
                        v369[1] = "\u00fc";
                        v369[2] = v367;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_618;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_618;
                        }
                        v1034 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_618;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_618;
                        }
                        v1034 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_618;
                        }
                        v375 = NewGlobalRef(v1034);
                        v1034 = sub_46EF4360ED20(a1, 16087, v375);
                    }
                    v278 = env;
                    if (Object.class == 0) {
                        // goto LABEL_657;
                    }
                    v377 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v377[0] = v34;
                    if (Long.class == 0) {
                        // goto LABEL_658;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_658;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_658;
                    }
                    v382 = Long.valueOf();
                    v377[1] = v382;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_618;
                    }
                    v383 = Long.valueOf();
                    v377[2] = v383;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_618;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_658;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_658;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_658;
                    }
                    v387 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_618;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_658;
                    }
                    if (self.intValue == 0) {
                        // goto LABEL_658;
                    }
                    v1038 = v387.intValue();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_618;
                    }
                    if (((int)(NativeSupport.raw(16088, v1034))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_618;
                        }
                        if (lookup == 0) {
                            // goto LABEL_618;
                        }
                        v390 = Object.lookup();
                        // goto LABEL_618;
                        v241 = env;
                        if (Class.class == 0) {
                            // goto LABEL_619;
                        }
                        v392 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v241 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_619;
                        }
                        NativeSupport.raw(a1, v392, 0, MethodHandles.Lookup.class);
                        v241 = env;
                        if (String.class == 0) {
                            // goto LABEL_619;
                        }
                        NativeSupport.raw(a1, v392, 1, String.class);
                        v241 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_619;
                        }
                        NativeSupport.raw(a1, v392, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_618;
                        }
                        v399 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_618;
                        }
                        // goto LABEL_618;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_618;
                        }
                        v251 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_621;
                        }
                        NativeSupport.raw(a1, aBxes);
                        v390.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_618;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_618;
                        }
                        v257 = env;
                        if (Integer.TYPE == 0) {
                            // goto LABEL_620;
                        }
                        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                        v241 = env;
                        if (Class.class == 0) {
                            // goto LABEL_619;
                        }
                        v407 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v241 = env;
                        if (Object.class == 0) {
                            // goto LABEL_619;
                        }
                        NativeSupport.raw(a1, v407, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_618;
                        }
                        v257 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_620;
                        }
                        v413 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v407[1] = v413;
                        v407[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_618;
                        }
                        v416 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_618;
                        }
                        v241 = env;
                        if (Object.class == 0) {
                            // goto LABEL_619;
                        }
                        v418 = NativeSupport.raw(a1, 3, Object.class, 0, v407, v399);
                        v418[0] = v390;
                        v418[1] = "\u00fc";
                        v418[2] = v416;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_618;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_618;
                        }
                        v1034 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_618;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_618;
                        }
                        v1034 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_618;
                        }
                        v424 = NewGlobalRef(v1034);
                        v1034 = sub_46EF4360ED20(a1, 16088, v424);
                    }
                    v278 = env;
                    if (Object.class == 0) {
                        // goto LABEL_657;
                    }
                    v426 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v426[0] = v1035;
                    if (Long.class == 0) {
                        // goto LABEL_658;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_658;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_658;
                    }
                    v431 = Long.valueOf();
                    v426[1] = v431;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_618;
                    }
                    v432 = Long.valueOf();
                    v426[2] = v432;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_618;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_658;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_658;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_658;
                    }
                    v436 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_618;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_658;
                    }
                    if (self.intValue == 0) {
                        // goto LABEL_658;
                    }
                    v1039 = v436.intValue();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_618;
                    }
                    v1038 = (float)(v1038 + v1039);
                    if (((int)(NativeSupport.raw(16092, v1034))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_658;
                        }
                        if (lookup == 0) {
                            // goto LABEL_658;
                        }
                        v439 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_618;
                        }
                        // goto LABEL_658;
                        v278 = env;
                        if (Class.class == 0) {
                            // goto LABEL_657;
                        }
                        v441 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v241 = env;
                        // label LABEL_619:
                        v725 = NativeSupport.raw(a1);
                        // goto LABEL_622;
                        NativeSupport.raw(a1, v441, 2, v444);
                        if (methodType == 0) {
                            // goto LABEL_618;
                        }
                        v448 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_618;
                        }
                        // goto LABEL_618;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_618;
                        }
                        v251 = env;
                        if (self.findStatic == 0) {
                            // label LABEL_621:
                            v725 = NativeSupport.raw(a1);
                            // label LABEL_622:
                            v728 = env;
                            if ((NativeSupport.raw(a1, v725, Pl.class)) != 0) {
                                // goto LABEL_625;
                            }
                            // label LABEL_913:
                            Throw(v725);
                            break;
                            // label LABEL_912:
                            NativeSupport.raw(a1);
                            // goto LABEL_913;
                        }
                        v1010 = NativeSupport.raw(a1, aBxes);
                        v439.findStatic();
                        // goto LABEL_618;
                        v241 = env;
                        if (Class.class == 0) {
                            // goto LABEL_619;
                        }
                        v453 = NativeSupport.raw(a1, 2, Class.class, 0, v1010, v448, MethodHandles.Lookup.class);
                        if (Long.class == 0) {
                            // goto LABEL_618;
                        }
                        v257 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_620;
                        }
                        v458 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v453[0] = v458;
                        v453[1] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_618;
                        }
                        v461 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_618;
                        }
                        v241 = env;
                        if (Object.class == 0) {
                            // goto LABEL_619;
                        }
                        v463 = NativeSupport.raw(a1, 3, Object.class, 0, v453);
                        v463[0] = v439;
                        v463[1] = "q";
                        v463[2] = v461;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_618;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_618;
                        }
                        v1034 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_618;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_618;
                        }
                        v1034 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_618;
                        }
                        v469 = NewGlobalRef(v1034);
                        v1034 = sub_46EF4360ED20(a1, 16092, v469);
                    }
                    v278 = env;
                    if (Object.class == 0) {
                        // goto LABEL_657;
                    }
                    v471 = NativeSupport.raw(a1, 2, Object.class, 0);
                    if (Long.class == 0) {
                        // goto LABEL_658;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_658;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_658;
                    }
                    v476 = Long.valueOf();
                    v471[0] = v476;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_658;
                    }
                    v477 = Long.valueOf();
                    v471[1] = v477;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_658;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_658;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_658;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_658;
                    }
                    v481 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_658;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_658;
                    }
                    if (((int)(NativeSupport.raw(16093, v1034))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_658;
                        }
                        if (lookup == 0) {
                            // goto LABEL_658;
                        }
                        v483 = Object.lookup();
                        // goto LABEL_658;
                        v278 = env;
                        if (Class.class == 0) {
                            // goto LABEL_657;
                        }
                        v485 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v278 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_657;
                        }
                        NativeSupport.raw(a1, v485, 0, MethodHandles.Lookup.class);
                        v278 = env;
                        if (String.class == 0) {
                            // goto LABEL_657;
                        }
                        NativeSupport.raw(a1, v485, 1, String.class);
                        v278 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_657;
                        }
                        NativeSupport.raw(a1, v485, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_658;
                        }
                        v492 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_658;
                        }
                        // goto LABEL_658;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_658;
                        }
                        v494 = env;
                        if (self.findStatic == 0) {
                            v765 = NativeSupport.raw(a1);
                            // goto LABEL_718;
                        }
                        NativeSupport.raw(a1, aBxes);
                        v483.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_658;
                        }
                        if (Void.class == 0) {
                            // goto LABEL_658;
                        }
                        v499 = env;
                        if (Void.TYPE == 0) {
                            // goto LABEL_656;
                        }
                        NativeSupport.raw(a1, Void.class, Void.TYPE);
                        v278 = env;
                        // label LABEL_657:
                        v765 = NativeSupport.raw(a1);
                        // goto LABEL_718;
                        NativeSupport.raw(a1, v501, 0, v502);
                        if (Integer.class == 0) {
                            // goto LABEL_658;
                        }
                        v499 = env;
                        if (Integer.TYPE == 0) {
                            // goto LABEL_656;
                        }
                        v506 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                        v501[1] = v506;
                        if (Float.class == 0) {
                            // goto LABEL_658;
                        }
                        v499 = env;
                        if (Float.TYPE == 0) {
                            // label LABEL_656:
                            v765 = NativeSupport.raw(a1);
                            // goto LABEL_718;
                        }
                        v511 = NativeSupport.raw(a1, Float.class, Float.TYPE);
                        v501[2] = v511;
                        v501[3] = Float.TYPE;
                        v278 = env;
                        if (Object.class == 0) {
                            // goto LABEL_657;
                        }
                        NativeSupport.raw(a1, v501, 4, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_658;
                        }
                        v499 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_656;
                        }
                        v518 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v501[5] = v518;
                        v501[6] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_658;
                        }
                        v521 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_658;
                        }
                        v278 = env;
                        if (Object.class == 0) {
                            // goto LABEL_657;
                        }
                        v523 = NativeSupport.raw(a1, 3, Object.class, 0, v501, v492);
                        v523[0] = v483;
                        v523[1] = "\u00fc";
                        v523[2] = v521;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_658;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_658;
                        }
                        v1034 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_658;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_658;
                        }
                        v1034 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_658;
                        }
                        v529 = NewGlobalRef(v1034);
                        v1034 = sub_46EF4360ED20(a1, 16093, v529);
                    }
                    v278 = env;
                    if (Object.class == 0) {
                        // goto LABEL_657;
                    }
                    v531 = NativeSupport.raw(a1, 7, Object.class, 0, v471);
                    v531[0] = v725;
                    if (Integer.class == 0) {
                        // goto LABEL_658;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_658;
                    }
                    if (Integer.valueOf == 0) {
                        // goto LABEL_658;
                    }
                    v535 = Integer.valueOf();
                    v531[1] = v535;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_658;
                    }
                    if (Float.class == 0) {
                        // goto LABEL_658;
                    }
                    if (Float.class == 0) {
                        // goto LABEL_658;
                    }
                    if (Float.valueOf == 0) {
                        // goto LABEL_658;
                    }
                    v541 = Float.valueOf();
                    v531[2] = v541;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_658;
                    }
                    v542 = Float.valueOf();
                    v531[3] = v542;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_658;
                    }
                    v531[4] = v481;
                    if (Long.class == 0) {
                        // goto LABEL_658;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_658;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_658;
                    }
                    v548 = Long.valueOf();
                    v531[5] = v548;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_658;
                    }
                    v549 = Long.valueOf();
                    v531[6] = v549;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_658;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_658;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_658;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_658;
                    }
                    InternalUtil.invokeSpread();
                    v554 = env;
                    if (NativeSupport.hasException()) {
                        v765 = NativeSupport.raw(a1);
                        // label LABEL_718:
                        v728 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_912;
                        }
                        if ((NativeSupport.raw(a1, v765, Pl.class)) == 0) {
                            // goto LABEL_913;
                        }
                        // label LABEL_625:
                        if (((int)(NativeSupport.raw(16094, v1034))) == 0) {
                            if (Object.class == 0) {
                                break;
                            }
                            if (lookup == 0) {
                                break;
                            }
                            v730 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                break;
                            }
                            break;
                            if (Class.class == 0) {
                                break;
                            }
                            v732 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                break;
                            }
                            v732[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                break;
                            }
                            v732[1] = String.class;
                            if (MethodType.class == 0) {
                                break;
                            }
                            v732[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                break;
                            }
                            v739 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                break;
                            }
                            break;
                            if (MethodHandles.Lookup.class == 0) {
                                break;
                            }
                            if (self.findStatic == 0) {
                                break;
                            }
                            v730.findStatic();
                            if (NativeSupport.hasException()) {
                                break;
                            }
                            break;
                            if (Class.class == 0) {
                                break;
                            }
                            v744 = new Class[3];
                            if (Object.class == 0) {
                                break;
                            }
                            v744[0] = Object.class;
                            if (Long.class == 0) {
                                break;
                            }
                            if (Long.TYPE == 0) {
                                break;
                            }
                            v744[1] = Long.TYPE;
                            v744[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                break;
                            }
                            v753 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                break;
                            }
                            if (Object.class == 0) {
                                break;
                            }
                            v755 = new Object[3];
                            v755[0] = v730;
                            v755[1] = "\u00c7";
                            v755[2] = v753;
                            if (InternalUtil.class == 0) {
                                break;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                break;
                            }
                            v1034 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                break;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                break;
                            }
                            v1034 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                break;
                            }
                            v761 = NewGlobalRef(v1034);
                            // label LABEL_862:
                            v1034 = sub_46EF4360ED20(a1, 16094, v761);
                        }
                        // goto LABEL_863;
                    }
                    if ((NativeSupport.raw(a1)) != 0) {
                        // goto LABEL_658;
                    }
                }
            }
            // label LABEL_477:
            v237 = v1044 + 1;
            // label LABEL_478:
            v1035 = v1050;
            if (((int)v1050) != 0) {
                if (0 >= 0xFF) {
                } else {
                    v555 = 0 + 1;
                }
                v1035 = v237;
                continue;
            }
            break;
            v726 = NativeSupport.exceptionOccurred();
            v770 = env;
            if ((NativeSupport.raw(a1, v726, Pl.class)) != 0) {
                // goto LABEL_668;
            }
            v824 = v726 instanceof Pl;
            // goto LABEL_898;
            // goto LABEL_711;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef40e5e3d0  ((I)Z)
    // lift confidence: medium
    public boolean E(int arg0) {
            long v14;
            long v19;
            long v20;
            long v24;
            long v31;
            long v34;
            long v40;
            long v46;
            long v49;
            long v57;
            long v59;
            long v65;
            long v70;
            long v73;

        if (((int)(NativeSupport.raw(16072, v70))) == 0) {
            v31 = Object.lookup();
            v34 = new Class[3];
            v34[0] = MethodHandles.Lookup.class;
            v34[1] = String.class;
            v34[2] = MethodType.class;
            v40 = MethodType.methodType();
            v31.findStatic();
            return false;
            v46 = new Class[3];
            v49 = env;
            NativeSupport.raw(a1, v46, 0, Object.class);
            v46[1] = Long.TYPE;
            v46[2] = Long.TYPE;
            v57 = MethodType.methodType();
            v59 = new Object[3];
            v59[0] = v31;
            v59[1] = "\u00fc";
            v59[2] = v57;
            v70 = InternalUtil.invokeMethodHandle();
            v70 = InternalUtil.spreadOf();
            v65 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(a1, 16072, v65);
        }
        v14 = new Object[3];
        v14[0] = self.s;
        v19 = Long.valueOf();
        v14[1] = v19;
        v20 = Long.valueOf();
        v14[2] = v20;
        v24 = InternalUtil.invokeSpread();
        if (v24 != 0) {
            v73 = v24.contains(Integer.valueOf(arg0));
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef40e5ef60  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef40e5ef70  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x3C28;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (uB.c == 0) {
            // goto LABEL_206;
        }
        v158 = uB.c.get(v9);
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
        if (uB.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= uB.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(uB.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(uB.b, v40, 2);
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
        if (uB.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = uB.d.get(v158);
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
            if (((int)(NativeSupport.raw(16078, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 16078, v119);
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
            if (((int)(NativeSupport.raw(16079, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 16079, v125);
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
                        if (((int)(NativeSupport.raw(16082, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x420075002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 16082, v155);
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
            if (uB.class == 0) {
                // goto LABEL_185;
            }
            if (uB.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (uB.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, uB.class, uB.d);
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
        if (uB.c == 0) {
            // goto LABEL_206;
        }
        v158 = uB.c.putIfAbsent(v9);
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

    // native EA: 0x46ef40e613e0  ((IJIIJ)I)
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

    // native EA: 0x46ef40e614e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = uB.a(v73);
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

    // native EA: 0x46ef40e620e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (uB.class == 0) {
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
        if (((int)(NativeSupport.raw(16089, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 16089, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(16090, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 16090, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(16091, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 16091, v86);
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

    // native EA: 0x46ef40e63350  ((JJ)I)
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
        if (uB.class == 0) {
            // goto LABEL_138;
        }
        if (uB.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (uB.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= uB.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (uB.g[0] != 0) {
            // goto LABEL_7;
        }
        if (uB.class == 0) {
            // goto LABEL_138;
        }
        if (uB.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (uB.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= uB.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((uB.f[0] != 0) && ((uB.f[0] instanceof String) != 0)) {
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
                    v62 = ((-28) + ((v5 >> 35) & 0x7F)) + ((((-28) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = uB.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (uB.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = uB.f[0].toCharArray();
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
                        if (uB.class == 0) {
                            break;
                        }
                        if (uB.g == 0) {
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
                        if (uB.g == 0) {
                            // goto LABEL_135;
                        }
                        uB.g[(int)v6] = v50;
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

    // native EA: 0x46ef40e64210  (()V)
    // lift confidence: low
    private static void a() {
            long v46;
            long v48;
            long v50;
            long v52;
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
            long v84;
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
            long v212;
            long v213;
            long v214;
            long v215;
            long v216;
            long v217;
            long v218;
            long v219;
            long v220;
            long v221;
            long v222;
            long v223;
            long v224;
            long v225;
            long v226;
            long v227;
            long v228;
            long v229;
            long v230;
            long v231;
            long v232;
            long v233;
            long v234;
            long v235;
            long v236;
            long v237;
            long v238;
            long v239;
            long v240;
            long v241;
            long v242;
            long v243;
            long v244;
            long v245;
            long v246;
            long v247;
            long v248;
            long v249;
            long v250;
            long v251;
            long v252;
            long v253;
            long v254;
            Object[] v315 = new Object[3];
            Object[] v318 = new Object[3];
            Object[] v320 = new Object[3];
            Object[] v322 = new Object[3];
            Object[] v324 = new Object[4];
            Object[] v326 = new Object[4];
            Object[] v328 = new Object[5];
            Object[] v331 = new Object[5];
            Object[] v334 = new Object[5];
            Object[] v337 = new Object[5];
            Object[] v340 = new Object[5];
            Object[] v342 = new Object[5];
            Object[] v344 = new Object[5];
            Object[] v346 = new Object[8];
            Object[] v359 = new Object[8];
            Object[] v362 = new Object[8];
            Object[] v365 = new Object[4];
            Object[] v366 = new Object[6];
            Object[] v368 = new Object[6];
            Object[] v369 = new Object[6];
            Object[] v370 = new Object[6];
            Object[] v371 = new Object[6];
            Object[] v372 = new Object[6];
            Object[] v373 = new Object[6];
            Object[] v374 = new Object[6];
            Object[] v375 = new Object[6];
            Object[] v376 = new Object[6];
            Object[] v377 = new Object[16];

        if (((int)(NativeSupport.raw(16095, v254))) != 0) {
            if (uB.f != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            __rdtsc();
            v50 = NativeSupport.newString(&0xA00710063003D);
            v254 = v50.intern();
            v52 = NewGlobalRef(v254);
            v254 = sub_46EF4360ED20(env, 16095, v52);
            if (uB.f != 0) {
                // label LABEL_7:
                uB.f[0] = v254;
                uB.f[1] = Integer.TYPE;
                if (((int)(NativeSupport.raw(16096, v253))) != 0) {
                    if (uB.g != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v54 = NativeSupport.newString(stack);
                    v253 = v54.intern();
                    v56 = NewGlobalRef(v253);
                    v253 = sub_46EF4360ED20(env, 16096, v56);
                    if (uB.g != 0) {
                        // label LABEL_17:
                        uB.g[1] = v253;
                        if (((int)(NativeSupport.raw(16097, v252))) != 0) {
                        } else {
                            __rdtsc();
                            v57 = NativeSupport.newString(&0x43006C0015000B);
                            v252 = v57.intern();
                            v59 = NewGlobalRef(v252);
                            v252 = sub_46EF4360ED20(env, 16097, v59);
                        }
                        uB.f[2] = v252;
                        if (((int)(NativeSupport.raw(16098, v251))) != 0) {
                        } else {
                            __rdtsc();
                            v60 = NativeSupport.newString(&0x660006001D0037);
                            v251 = v60.intern();
                            v62 = NewGlobalRef(v251);
                            v251 = sub_46EF4360ED20(env, 16098, v62);
                        }
                        uB.f[3] = v251;
                        if (((int)(NativeSupport.raw(16099, v250))) != 0) {
                        } else {
                            __rdtsc();
                            v63 = NativeSupport.newString(&0x43004200220063);
                            v250 = v63.intern();
                            v65 = NewGlobalRef(v250);
                            v250 = sub_46EF4360ED20(env, 16099, v65);
                        }
                        uB.f[4] = v250;
                        if (((int)(NativeSupport.raw(16100, v249))) != 0) {
                        } else {
                            __rdtsc();
                            v66 = NativeSupport.newString(&0x53005A007F0057);
                            v249 = v66.intern();
                            v68 = NewGlobalRef(v249);
                            v249 = sub_46EF4360ED20(env, 16100, v68);
                        }
                        uB.f[5] = v249;
                        uB.f[6] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(16101, v248))) != 0) {
                            if (uB.g != 0) {
                                // goto LABEL_39;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v69 = NativeSupport.newString(stack);
                            v248 = v69.intern();
                            v71 = NewGlobalRef(v248);
                            v248 = sub_46EF4360ED20(env, 16101, v71);
                            if (uB.g != 0) {
                                // label LABEL_39:
                                uB.g[6] = v248;
                                if (((int)(NativeSupport.raw(16102, v247))) != 0) {
                                } else {
                                    __rdtsc();
                                    v72 = NativeSupport.newString(&0x59001C0053004C);
                                    v247 = v72.intern();
                                    v74 = NewGlobalRef(v247);
                                    v247 = sub_46EF4360ED20(env, 16102, v74);
                                }
                                uB.f[7] = v247;
                                if (((int)(NativeSupport.raw(16103, v246))) != 0) {
                                } else {
                                    __rdtsc();
                                    v75 = NativeSupport.newString(&0x430035004D0050);
                                    v246 = v75.intern();
                                    v77 = NewGlobalRef(v246);
                                    v246 = sub_46EF4360ED20(env, 16103, v77);
                                }
                                uB.f[8] = v246;
                                if (((int)(NativeSupport.raw(16104, v245))) != 0) {
                                } else {
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&0x37006D001F0005);
                                    v245 = v78.intern();
                                    v80 = NewGlobalRef(v245);
                                    v245 = sub_46EF4360ED20(env, 16104, v80);
                                }
                                uB.f[9] = v245;
                                if (((int)(NativeSupport.raw(16105, v244))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x2D002F0015007A);
                                    v244 = v81.intern();
                                    v83 = NewGlobalRef(v244);
                                    v244 = sub_46EF4360ED20(env, 16105, v83);
                                }
                                uB.f[10] = v244;
                                uB.f[11] = Float.TYPE;
                                if (((int)(NativeSupport.raw(16106, v243))) != 0) {
                                    if (uB.g != 0) {
                                        // label LABEL_61:
                                        uB.g[11] = v243;
                                        uB.f[12] = Void.TYPE;
                                        if (((int)(NativeSupport.raw(16107, v242))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v46 = NativeSupport.newString(stack);
                                            v242 = v46.intern();
                                            v48 = NewGlobalRef(v242);
                                            v242 = sub_46EF4360ED20(env, 16107, v48);
                                        }
                                        if (uB.g != 0) {
                                            uB.g[12] = v242;
                                            if (((int)(NativeSupport.raw(16108, v241))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v87 = NativeSupport.newString(&0x90073007D0072);
                                                v241 = v87.intern();
                                                v89 = NewGlobalRef(v241);
                                                v241 = sub_46EF4360ED20(env, 16108, v89);
                                            }
                                            uB.f[13] = v241;
                                            if (((int)(NativeSupport.raw(16109, v240))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v91 = NativeSupport.newString(stack);
                                                v240 = v91.intern();
                                                v93 = NewGlobalRef(v240);
                                                v240 = sub_46EF4360ED20(env, 16109, v93);
                                            }
                                            uB.f[14] = v240;
                                            if (((int)(NativeSupport.raw(16110, v239))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v95 = NativeSupport.newString(&0x2B007D00490047);
                                                v239 = v95.intern();
                                                v97 = NewGlobalRef(v239);
                                                v239 = sub_46EF4360ED20(env, 16110, v97);
                                            }
                                            uB.f[15] = v239;
                                            if (((int)(NativeSupport.raw(16111, v238))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v99 = NativeSupport.newString(&2097160);
                                                v238 = v99.intern();
                                                v101 = NewGlobalRef(v238);
                                                v238 = sub_46EF4360ED20(env, 16111, v101);
                                            }
                                            uB.f[16] = v238;
                                            if (((int)(NativeSupport.raw(16112, v237))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v103 = NativeSupport.newString(&0x3C00220035004D);
                                                v237 = v103.intern();
                                                v105 = NewGlobalRef(v237);
                                                v237 = sub_46EF4360ED20(env, 16112, v105);
                                            }
                                            uB.f[17] = v237;
                                            if (((int)(NativeSupport.raw(16113, v236))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v107 = NativeSupport.newString(stack);
                                                v236 = v107.intern();
                                                v109 = NewGlobalRef(v236);
                                                v236 = sub_46EF4360ED20(env, 16113, v109);
                                            }
                                            uB.f[18] = v236;
                                            if (((int)(NativeSupport.raw(16114, v235))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v111 = NativeSupport.newString(&0x6F001B00790052);
                                                v235 = v111.intern();
                                                v113 = NewGlobalRef(v235);
                                                v235 = sub_46EF4360ED20(env, 16114, v113);
                                            }
                                            uB.f[19] = v235;
                                            if (((int)(NativeSupport.raw(16115, v234))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v115 = NativeSupport.newString(&0xE001600120051);
                                                v234 = v115.intern();
                                                v117 = NewGlobalRef(v234);
                                                v234 = sub_46EF4360ED20(env, 16115, v117);
                                            }
                                            uB.f[20] = v234;
                                            if (((int)(NativeSupport.raw(16116, v233))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v119 = NativeSupport.newString(stack);
                                                v233 = v119.intern();
                                                v121 = NewGlobalRef(v233);
                                                v233 = sub_46EF4360ED20(env, 16116, v121);
                                            }
                                            uB.f[21] = v233;
                                            if (((int)(NativeSupport.raw(16121, v232))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v123 = NativeSupport.newString(stack);
                                                v232 = v123.intern();
                                                v125 = NewGlobalRef(v232);
                                                v232 = sub_46EF4360ED20(env, 16121, v125);
                                            }
                                            uB.f[22] = v232;
                                            if (((int)(NativeSupport.raw(16123, v231))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v127 = NativeSupport.newString(stack);
                                                v231 = v127.intern();
                                                v129 = NewGlobalRef(v231);
                                                v231 = sub_46EF4360ED20(env, 16123, v129);
                                            }
                                            uB.f[23] = v231;
                                            if (((int)(NativeSupport.raw(16125, v230))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v131 = NativeSupport.newString(stack);
                                                v230 = v131.intern();
                                                v133 = NewGlobalRef(v230);
                                                v230 = sub_46EF4360ED20(env, 16125, v133);
                                            }
                                            uB.f[24] = v230;
                                            if (((int)(NativeSupport.raw(16126, v229))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v135 = NativeSupport.newString(stack);
                                                v229 = v135.intern();
                                                v137 = NewGlobalRef(v229);
                                                v229 = sub_46EF4360ED20(env, 16126, v137);
                                            }
                                            uB.f[25] = v229;
                                            if (((int)(NativeSupport.raw(16127, v228))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v139 = NativeSupport.newString(stack);
                                                v228 = v139.intern();
                                                v141 = NewGlobalRef(v228);
                                                v228 = sub_46EF4360ED20(env, 16127, v141);
                                            }
                                            uB.f[26] = v228;
                                            if (((int)(NativeSupport.raw(16128, v227))) != 0) {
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
                                                v143 = NativeSupport.newString(stack);
                                                v227 = v143.intern();
                                                v145 = NewGlobalRef(v227);
                                                v227 = sub_46EF4360ED20(env, 16128, v145);
                                            }
                                            uB.f[27] = v227;
                                            if (((int)(NativeSupport.raw(16129, v226))) != 0) {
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
                                                v147 = NativeSupport.newString(stack);
                                                v226 = v147.intern();
                                                v149 = NewGlobalRef(v226);
                                                v226 = sub_46EF4360ED20(env, 16129, v149);
                                            }
                                            uB.f[28] = v226;
                                            if (((int)(NativeSupport.raw(16131, v225))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v151 = NativeSupport.newString(stack);
                                                v225 = v151.intern();
                                                v153 = NewGlobalRef(v225);
                                                v225 = sub_46EF4360ED20(env, 16131, v153);
                                            }
                                            uB.f[29] = v225;
                                            if (((int)(NativeSupport.raw(16132, v224))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v155 = NativeSupport.newString(stack);
                                                v224 = v155.intern();
                                                v157 = NewGlobalRef(v224);
                                                v224 = sub_46EF4360ED20(env, 16132, v157);
                                            }
                                            uB.f[30] = v224;
                                            if (((int)(NativeSupport.raw(16133, v223))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v159 = NativeSupport.newString(stack);
                                                v223 = v159.intern();
                                                v161 = NewGlobalRef(v223);
                                                v223 = sub_46EF4360ED20(env, 16133, v161);
                                            }
                                            uB.f[31] = v223;
                                            if (((int)(NativeSupport.raw(16134, v222))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v163 = NativeSupport.newString(stack);
                                                v222 = v163.intern();
                                                v165 = NewGlobalRef(v222);
                                                v222 = sub_46EF4360ED20(env, 16134, v165);
                                            }
                                            uB.f[32] = v222;
                                            if (((int)(NativeSupport.raw(16135, v221))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v167 = NativeSupport.newString(stack);
                                                v221 = v167.intern();
                                                v169 = NewGlobalRef(v221);
                                                v221 = sub_46EF4360ED20(env, 16135, v169);
                                            }
                                            uB.f[33] = v221;
                                            if (((int)(NativeSupport.raw(16137, v220))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v171 = NativeSupport.newString(stack);
                                                v220 = v171.intern();
                                                v173 = NewGlobalRef(v220);
                                                v220 = sub_46EF4360ED20(env, 16137, v173);
                                            }
                                            uB.f[34] = v220;
                                            if (((int)(NativeSupport.raw(16140, v219))) != 0) {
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
                                                v175 = NativeSupport.newString(stack);
                                                v219 = v175.intern();
                                                v177 = NewGlobalRef(v219);
                                                v219 = sub_46EF4360ED20(env, 16140, v177);
                                            }
                                            uB.f[35] = v219;
                                            if (((int)(NativeSupport.raw(16141, v218))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v179 = NativeSupport.newString(stack);
                                                v218 = v179.intern();
                                                v181 = NewGlobalRef(v218);
                                                v218 = sub_46EF4360ED20(env, 16141, v181);
                                            }
                                            uB.f[36] = v218;
                                            if (((int)(NativeSupport.raw(16142, v217))) != 0) {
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
                                                v183 = NativeSupport.newString(&0x260074007B001A);
                                                v217 = v183.intern();
                                                v185 = NewGlobalRef(v217);
                                                v217 = sub_46EF4360ED20(env, 16142, v185);
                                            }
                                            uB.f[37] = v217;
                                            if (((int)(NativeSupport.raw(16143, v216))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v187 = NativeSupport.newString(stack);
                                                v216 = v187.intern();
                                                v189 = NewGlobalRef(v216);
                                                v216 = sub_46EF4360ED20(env, 16143, v189);
                                            }
                                            uB.f[38] = v216;
                                            if (((int)(NativeSupport.raw(16145, v215))) != 0) {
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
                                                v191 = NativeSupport.newString(stack);
                                                v215 = v191.intern();
                                                v193 = NewGlobalRef(v215);
                                                v215 = sub_46EF4360ED20(env, 16145, v193);
                                            }
                                            uB.f[39] = v215;
                                            if (((int)(NativeSupport.raw(16149, v214))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v195 = NativeSupport.newString(stack);
                                                v214 = v195.intern();
                                                v197 = NewGlobalRef(v214);
                                                v214 = sub_46EF4360ED20(env, 16149, v197);
                                            }
                                            uB.f[40] = v214;
                                            if (((int)(NativeSupport.raw(16151, v213))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v199 = NativeSupport.newString(stack);
                                                v213 = v199.intern();
                                                v201 = NewGlobalRef(v213);
                                                v213 = sub_46EF4360ED20(env, 16151, v201);
                                            }
                                            uB.f[41] = v213;
                                            if (((int)(NativeSupport.raw(16153, v212))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v203 = NativeSupport.newString(stack);
                                                v212 = v203.intern();
                                                v205 = NewGlobalRef(v212);
                                                v212 = sub_46EF4360ED20(env, 16153, v205);
                                            }
                                            uB.f[42] = v212;
                                            if (((int)(NativeSupport.raw(16154, v211))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v207 = NativeSupport.newString(stack);
                                                v211 = v207.intern();
                                                v209 = NewGlobalRef(v211);
                                                v211 = sub_46EF4360ED20(env, 16154, v209);
                                            }
                                            uB.f[43] = v211;
                                            return;
                                        }
                                        // label LABEL_135:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v84 = NativeSupport.newString(stack);
                                    v243 = v84.intern();
                                    v86 = NewGlobalRef(v243);
                                    v243 = sub_46EF4360ED20(env, 16106, v86);
                                    if (uB.g != 0) {
                                        // goto LABEL_61;
                                    }
                                }
                                // goto LABEL_135;
                            }
                        }
                        // goto LABEL_135;
                    }
                }
                // goto LABEL_135;
            }
        }
        // goto LABEL_135;
    }

    // native EA: 0x46ef40e68c40  ((JJ)Ljava/lang/Class;)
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

        v53 = uB.a(arg0);
        v54 = v53;
        if (uB.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= uB.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((uB.f[0] == 0) || (v15 = uB.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((uB.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (uB.class == 0) {
            // goto LABEL_41;
        }
        if (uB.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (uB.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, uB.class, uB.g);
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
        if (uB.class == 0) {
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
        if (uB.class == 0) {
            // goto LABEL_41;
        }
        if (uB.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, uB.class, uB.f);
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

    // native EA: 0x46ef40e69420  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef40e698a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (uB.class == 0) {
            // goto LABEL_4;
        }
        if (uB.a == 0) {
            // goto LABEL_4;
        }
        v30 = uB.a(arg0);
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
                if (uB.class == 0) {
                    // goto LABEL_4;
                }
                if (uB.b == 0) {
                    // goto LABEL_4;
                }
                v30 = uB.b(v30);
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

    // native EA: 0x46ef40e69c80  ((JJ)Ljava/lang/reflect/Field;)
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

        if (uB.class == 0) {
            // goto LABEL_4;
        }
        if (uB.a == 0) {
            // goto LABEL_4;
        }
        v150 = uB.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uB.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (uB.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= uB.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (uB.f[0] != 0) {
            v16 = uB.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (uB.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (uB.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < uB.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (uB.g[0] != 0) {
                        v150 = uB.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (uB.g[0] != 0) {
                            v150 = uB.g[0].substring(v151);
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
                            if (uB.class == 0) {
                                // goto LABEL_4;
                            }
                            if (uB.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = uB.b(v150);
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
                            if (uB.g[0] != 0) {
                                v150 = uB.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (uB.g[0] != 0) {
                                    v150 = uB.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (uB.g[0] != 0) {
                                        v150 = uB.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = uB.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (uB.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = uB.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (uB.f == 0) {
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
                                                if (uB.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                uB.f[(int)v151] = v124;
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
                                                        if (uB.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (uB.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = uB.b(v150);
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
                                            if (uB.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = uB.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(16117, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 16117, v94);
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
                                                if (((int)(NativeSupport.raw(16118, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 16118, v148);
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
                                            if (uB.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = uB.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = uB.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (uB.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (uB.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = uB.b(&0x5425A87E3F3D9);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = uB.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (uB.class == 0) {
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
        v108 = uB.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (uB.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = uB.f[0].getKey();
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

    // native EA: 0x46ef40e6bc60  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef40e6c3e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (uB.class == 0) {
            // goto LABEL_4;
        }
        if (uB.a == 0) {
            // goto LABEL_4;
        }
        v37 = uB.a(arg0);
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
                if (uB.class == 0) {
                    // goto LABEL_4;
                }
                if (uB.b == 0) {
                    // goto LABEL_4;
                }
                v37 = uB.b(v37);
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

    // native EA: 0x46ef40e6c840  ((JJ)Ljava/lang/reflect/Method;)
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

        if (uB.class == 0) {
            // goto LABEL_4;
        }
        if (uB.a == 0) {
            // goto LABEL_4;
        }
        v315 = uB.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uB.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (uB.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= uB.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((uB.f[0] == 0) || (v16 = uB.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = uB.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (uB.f[0] != 0) {
                v315 = uB.f[0].getKey();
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
        if (uB.class == 0) {
            // goto LABEL_4;
        }
        if (uB.b == 0) {
            // goto LABEL_4;
        }
        v315 = uB.b(v315);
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
                if (uB.class == 0) {
                    // goto LABEL_4;
                }
                if (uB.b == 0) {
                    // goto LABEL_4;
                }
                v315 = uB.b(v315);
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
        if (uB.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (uB.a == 0) {
                // goto LABEL_4;
            }
            v315 = uB.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (((int)(NativeSupport.raw(16119, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 16119, v105);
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
                v315 = uB.b(&0x5425A87E3F3D9);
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
                            if (uB.class == 0) {
                                // goto LABEL_4;
                            }
                            if (uB.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = uB.b(v315);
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
                        if (uB.f == 0) {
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
                        if (uB.f == 0) {
                            // goto LABEL_289;
                        }
                        uB.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(16120, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 16120, v172);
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
                        if (((int)(NativeSupport.raw(16122, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 16122, v197);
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
                        if (uB.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = uB.f[0].getName();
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
                        if (uB.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = uB.f[0].getName();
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
                                if (((int)(NativeSupport.raw(16124, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 16124, v223);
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
                        if (uB.class == 0) {
                            // goto LABEL_4;
                        }
                        if (uB.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = uB.b(&0x5425A87E3F3D9);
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
            if (uB.class == 0) {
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

    // native EA: 0x46ef40e6fd60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 197) {
            if ((((int)v138) != 105) && (((int)v138) != 113)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 204) || (((int)v138) == 198)) {
            // label LABEL_11:
            if (uB.class == 0) {
                // goto LABEL_22;
            }
            if (uB.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (uB.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, uB.class, uB.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (uB.f == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, uB.class, uB.f);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (uB.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, uB.class, uB.a, arg4);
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
                        case 113:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 198:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 204:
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
        if (uB.class == 0) {
            // goto LABEL_22;
        }
        if (uB.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, uB.class, uB.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (uB.f == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, uB.class, uB.f);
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
        if (uB.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, uB.class, uB.a, arg4);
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
                                if (v138 == 199) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 252) {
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
        if (((int)(NativeSupport.raw(16144, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 16144, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(16146, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 16146, v110);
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
        if (((int)(NativeSupport.raw(16147, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 16147, v113);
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

    // native EA: 0x46ef40e71b80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = uB.a(arg0);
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

    // native EA: 0x46ef40e72200  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (uB.class == 0) {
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
        if (uB.class == 0) {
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
        if (((int)(NativeSupport.raw(16136, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 16136, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(16138, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 16138, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(16139, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 16139, v79);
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
            super.<init>(v86, uB.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef40e733b0  (()V)
    // lift confidence: low
    private static void _87e15d4eec3813c2663d4724dd3f6522() {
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
            Object[] v281 = new Object[43];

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
        if (odd.tB == 0) {
            // goto LABEL_4;
        }
        v218 = odd.tB(v218);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uB.class == 0) {
            // goto LABEL_4;
        }
        if (uB.a == 0) {
            // goto LABEL_4;
        }
        uB.a = v218;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v218 = 44;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v218 = new Object[(int)v218];
        if (v218 == 0) {
            // goto LABEL_4;
        }
        if (uB.f == 0) {
            // goto LABEL_4;
        }
        uB.f = v218;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v218 = 44;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v218 = new String[(int)v218];
        if (v218 == 0) {
            // goto LABEL_4;
        }
        if (uB.g == 0) {
            // goto LABEL_4;
        }
        uB.g = v218;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uB.a == 0) {
            // goto LABEL_4;
        }
        uB.a();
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
        if (uB.class == 0) {
            // goto LABEL_4;
        }
        if (uB.d == 0) {
            // goto LABEL_4;
        }
        uB.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uB.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = uB.a ^ 0x5E1BD4655760;
        if (((int)(NativeSupport.raw(16148, v244))) != 0) {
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
            v31 = sub_46EF4360ED20(env, 16148, v51);
        }
        v218 = Cipher.getInstance(v31);
        v219 = (int)(((int)(v218 >>> 32)) >>> 32);
        v219 = 2;
        if (((int)(NativeSupport.raw(16150, v243))) != 0) {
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
            v36 = sub_46EF4360ED20(env, 16150, v54);
        }
        v220.m256i_i64[0] = v36;
        v220.m256i_i64[0] = SecretKeyFactory.getInstance(v220);
        v220.m256i_i32[2] = 8;
        v40 = new byte[8];
        v220.m256i_i64[1] = v40;
        if (v40 != 0) {
            v220.m256i_i64[2] = v40;
            v220.m256i_i32[6] = 0;
            v42 = HIBYTE(uB.a);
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
            v218 = 19;
            v71 = new long[19];
            if (v71 == 0) {
                // goto LABEL_4;
            }
            v218 = 0;
            if (((int)(NativeSupport.raw(16152, v242))) != 0) {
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
                v73 = sub_46EF4360ED20(env, 16152, v76);
            }
            v218 = sub_46EF4360F510(env, v73);
            v219 = 0;
            v220.m256i_i32[0] = 8;
            // label LABEL_96:
            if (v73 == 0) {
                // goto LABEL_235;
            }
            v218 = v73.substring(v219);
            if (((int)(NativeSupport.raw(16155, v241))) != 0) {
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
                v85 = sub_46EF4360ED20(env, 16155, v88);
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
                                                                if (((int)(NativeSupport.raw(16158, v240))) != 0) {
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
                                                                    v167 = sub_46EF4360ED20(env, 16158, v174);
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
                                                                    uB.b = v71;
                                                                    v211 = new ConcurrentHashMap();
                                                                    if (v211 != 0) {
                                                                        if (v211 == 0) {
                                                                            // goto LABEL_235;
                                                                        }
                                                                        super.<init>();
                                                                        uB.c = v211;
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
                                                            if (((int)(NativeSupport.raw(16159, v239))) != 0) {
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
                                                                v177 = sub_46EF4360ED20(env, 16159, v180);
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
