package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Me
public class Me implements FE {

    private static int t; // I
    private static String q; // Ljava/lang/String;
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] e; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static long h; // J
    private static Object[] i; // [Ljava/lang/Object;
    private static String[] j; // [Ljava/lang/String;

    public Me() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3bf4a380  ((La/sG;)Z)
    // lift confidence: low
    public boolean y(sG arg0) {
            long v9;
            long v14;
            long v15;
            long v19;
            long v21;
            long v22;
            long v26;
            long v30;
            long v34;
            long v36;
            long v37;
            long v39;
            long v41;
            long v48;
            long v53;
            long v59;
            long v62;
            long v64;
            long v65;
            long v70;
            long v72;
            long v74;
            long v80;
            long v84;
            long v87;
            long v91;
            long v92;
            long v93;
            long v97;
            long v99;
            long v101;
            long v107;
            long v110;
            long v116;
            long v117;
            long v121;
            byte v123;
            long v125;
            long v126;
            long v130;
            long v134;
            long v138;
            long v140;
            long v141;
            long v143;
            long v145;
            long v151;
            long v155;
            long v158;
            long v162;
            long v163;
            long v164;
            long v168;
            long v170;
            long v172;
            long v178;
            long v181;
            long v187;
            long v188;
            long v192;
            long v196;
            long v199;
            long v202;
            long v208;
            long v211;
            long v216;
            long v220;
            long v222;
            long v228;
            long v231;
            long v234;
            long v235;
            long v241;
            long v242;
            long v246;
            long v248;
            long v249;
            long v250;
            long v255;
            long v257;
            long v264;
            long v266;
            long v271;
            long v272;
            long v277;
            long v279;
            long v283;
            long v284;
            long v286;
            long v288;
            long v290;
            long v297;
            long v302;
            long v305;
            long v313;
            long v315;
            long v316;
            long v321;
            long v325;
            long v327;
            long v329;
            long v332;
            long v335;
            long v345;
            long v348;
            long v353;
            long v357;
            long v359;
            long v365;
            long v379;
            long v380;
            long v419;
            long v420;
            long v425;
            long v430;
            long v433;
            long v436;
            long v446;
            long v447;
            long v448;
            long v449;
            long v450;

        if (((int)(NativeSupport.raw(74546, v446))) == 0) {
            v39 = Object.lookup();
            return false;
            v41 = new Class[3];
            v41[0] = MethodHandles.Lookup.class;
            v41[1] = String.class;
            v41[2] = MethodType.class;
            v48 = MethodType.methodType();
            v447 = v39.findStatic();
            return false;
            v53 = new Class[2];
            v59 = GetStaticObjectField(Long.class);
            v53[0] = v59;
            v53[1] = Long.TYPE;
            v62 = MethodType.methodType();
            v64 = new Object[3];
            v64[0] = v39;
            v65 = &aBxes[3];
            v64[1] = v65;
            v64[2] = v62;
            v446 = InternalUtil.invokeMethodHandle();
            v446 = InternalUtil.spreadOf();
            v70 = NewGlobalRef(v446);
            v446 = sub_46EF4360ED20(a1, 74546, v70);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (v19 == 0) {
            // label LABEL_103:
            if (((int)(NativeSupport.raw(74552, v446))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_121;
                }
                if (lookup == 0) {
                    // goto LABEL_121;
                }
                v143 = Object.lookup();
                // goto LABEL_121;
                v125 = env;
                if (Class.class == 0) {
                    // goto LABEL_303;
                }
                v145 = NativeSupport.raw(a1, 3, Class.class, 0);
                v125 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_303;
                }
                NativeSupport.raw(a1, v145, 0, MethodHandles.Lookup.class);
                v125 = env;
                if (String.class == 0) {
                    // goto LABEL_303;
                }
                NativeSupport.raw(a1, v145, 1, String.class);
                v125 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_303;
                }
                NativeSupport.raw(a1, v145, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_121;
                }
                v151 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_121;
                }
                if (Me.class == 0) {
                    // goto LABEL_121;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_121;
                }
                v155 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_352;
                }
                v433 = NativeSupport.raw(a1, "a");
                v448 = v143.findStatic();
                // goto LABEL_121;
                v125 = env;
                if (Class.class == 0) {
                    // goto LABEL_303;
                }
                v158 = NativeSupport.raw(a1, 2, Class.class, 0, v433, v151, MethodHandles.Lookup.class);
                if (Integer.class == 0) {
                    // goto LABEL_121;
                }
                v162 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_356;
                }
                v163 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v164 = env;
                NativeSupport.raw(a1, v158, 0, v163);
                if (Long.class == 0) {
                    // goto LABEL_121;
                }
                v162 = env;
                v168 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v158[1] = v168;
                if (MethodType.class == 0) {
                    // goto LABEL_121;
                }
                v170 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_121;
                }
                v125 = env;
                if (Object.class == 0) {
                    // goto LABEL_303;
                }
                v172 = NativeSupport.raw(a1, 3, Object.class, 0, v158);
                v172[0] = v143;
                v172[1] = "j";
                v172[2] = v170;
                if (InternalUtil.class == 0) {
                    // goto LABEL_121;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_121;
                }
                v446 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_121;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_121;
                }
                v446 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_121;
                }
                v178 = NewGlobalRef(v446);
                v446 = sub_46EF4360ED20(a1, 74552, v178);
            }
            v125 = env;
            if (Object.class == 0) {
                // goto LABEL_303;
            }
            v126 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_121;
            }
            if (Integer.class == 0) {
                // goto LABEL_121;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_121;
            }
            v130 = Integer.valueOf();
            v126[0] = v130;
            if (NativeSupport.hasException()) {
                // goto LABEL_121;
            }
            if (Long.class == 0) {
                // goto LABEL_121;
            }
            if (Long.class == 0) {
                // goto LABEL_121;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_121;
            }
            v134 = Long.valueOf();
            v126[1] = v134;
            if (NativeSupport.hasException()) {
                // goto LABEL_121;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_121;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_121;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_121;
            }
            v138 = InternalUtil.invokeSpread();
            v140 = env;
            if (NativeSupport.hasException()) {
                v141 = NativeSupport.raw(a1);
                // goto LABEL_304;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_121;
            }
            if (((int)(NativeSupport.raw(74553, v446))) != 0) {
                // label LABEL_150:
                v125 = env;
                v181 = NativeSupport.raw(a1, 4, Object.class, 0, v126);
                v181[0] = arg0;
                v181[1] = v138;
                v187 = Long.valueOf();
                v181[2] = v187;
                v188 = Long.valueOf();
                v181[3] = v188;
                v192 = InternalUtil.invokeSpread();
                v192.booleanValue();
                return false;
                // goto LABEL_121;
                // goto LABEL_303;
            }
            // label LABEL_121:
            v141 = NativeSupport.exceptionOccurred();
            // goto LABEL_304;
            v125 = env;
            if (Class.class == 0) {
                // goto LABEL_303;
            }
            v329 = NativeSupport.raw(a1, 3, Class.class, 0);
            v125 = env;
            // label LABEL_303:
            v141 = NativeSupport.raw(a1);
            // goto LABEL_304;
            NativeSupport.raw(a1, MethodType.methodType, 2, v332);
            if (methodType == 0) {
                // goto LABEL_121;
            }
            v335 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_121;
            }
            if (Me.class == 0) {
                // goto LABEL_121;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_121;
            }
            v155 = env;
            NativeSupport.raw(a1, "c");
            v448 = v327.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_121;
            }
            if (Boolean.class == 0) {
                // goto LABEL_121;
            }
            v162 = env;
            v449 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v125 = env;
            if (Class.class == 0) {
                // goto LABEL_303;
            }
            v345 = NativeSupport.raw(a1, 4, Class.class, 0);
            v125 = env;
            if (Object.class == 0) {
                // goto LABEL_303;
            }
            NativeSupport.raw(a1, v345, 0, Object.class);
            v348 = env;
            NativeSupport.raw(a1, v345, 1, Object.class);
            if (Long.class == 0) {
                // goto LABEL_121;
            }
            v162 = env;
            v353 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v345[2] = v353;
            v345[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_121;
            }
            v357 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_121;
            }
            v125 = env;
            v359 = NativeSupport.raw(a1, 3, Object.class, 0, v345, v335);
            v359[0] = v327;
            v359[1] = "\u00ea";
            v359[2] = v357;
            v446 = InternalUtil.invokeMethodHandle();
            v446 = InternalUtil.spreadOf();
            v365 = NewGlobalRef(v446);
            v446 = sub_46EF4360ED20(a1, 74553, v365);
            // goto LABEL_150;
            // goto LABEL_121;
            // goto LABEL_303;
            // goto LABEL_356;
            // label LABEL_352:
            v141 = NativeSupport.raw(a1);
            // goto LABEL_304;
        }
        if (((int)(NativeSupport.raw(74547, v446))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_60;
            }
            if (lookup == 0) {
                // goto LABEL_60;
            }
            v72 = Object.lookup();
            // goto LABEL_60;
            v21 = env;
            if (Class.class == 0) {
                // goto LABEL_193;
            }
            v74 = NativeSupport.raw(a1, 3, Class.class, 0);
            v21 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_193;
            }
            NativeSupport.raw(a1, v74, 0, MethodHandles.Lookup.class);
            v21 = env;
            if (String.class == 0) {
                // goto LABEL_193;
            }
            NativeSupport.raw(a1, v74, 1, String.class);
            v21 = env;
            if (MethodType.class == 0) {
                // goto LABEL_193;
            }
            NativeSupport.raw(a1, v74, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_60;
            }
            v80 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_60;
            }
            if (Me.class == 0) {
                // goto LABEL_60;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_60;
            }
            v84 = env;
            if (self.findStatic == 0) {
                // goto LABEL_270;
            }
            v430 = NativeSupport.raw(a1, "a");
            v448 = v72.findStatic();
            // goto LABEL_60;
            v21 = env;
            if (Class.class == 0) {
                // goto LABEL_193;
            }
            v87 = NativeSupport.raw(a1, 2, Class.class, 0, v430, v80, MethodHandles.Lookup.class, v446);
            if (Integer.class == 0) {
                // goto LABEL_60;
            }
            v91 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_355;
            }
            v92 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v93 = env;
            NativeSupport.raw(a1, v87, 0, v92);
            if (Long.class == 0) {
                // goto LABEL_60;
            }
            v91 = env;
            if (Long.TYPE == 0) {
                // label LABEL_355:
                v37 = NativeSupport.raw(a1);
                // label LABEL_194:
                v231 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_319;
                }
                if ((NativeSupport.raw(a1, v37, Pl.class)) == 0) {
                    v250 = env;
                    // goto LABEL_210;
                }
                if (((int)(NativeSupport.raw(74550, v446))) != 0) {
                    // goto LABEL_197;
                }
                if (Object.class == 0) {
                    // goto LABEL_215;
                }
                if (lookup == 0) {
                    // goto LABEL_215;
                }
                v255 = Object.lookup();
                // goto LABEL_215;
                v234 = env;
                if (Class.class == 0) {
                    // goto LABEL_235;
                }
                v257 = NativeSupport.raw(a1, 3, Class.class, 0);
                v234 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_235;
                }
                NativeSupport.raw(a1, v257, 0, MethodHandles.Lookup.class);
                v234 = env;
                if (String.class == 0) {
                    // goto LABEL_235;
                }
                NativeSupport.raw(a1, v257, 1, String.class);
                v234 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_235;
                }
                NativeSupport.raw(a1, v257, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_215;
                }
                v264 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_215;
                }
                // goto LABEL_215;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_215;
                }
                v266 = env;
                if (self.findStatic == 0) {
                    v249 = NativeSupport.raw(a1);
                    // goto LABEL_236;
                }
                v436 = NativeSupport.raw(a1, "c");
                v255.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_215:
                    v249 = NativeSupport.exceptionOccurred();
                    // goto LABEL_236;
                }
                if (Pl.class == 0) {
                    v379 = NativeSupport.exceptionOccurred();
                    // label LABEL_317:
                    v380 = env;
                    // label LABEL_320:
                    NativeSupport.raw(a1, v379);
                    return false;
                }
                v271 = env;
                v272 = NativeSupport.raw(a1, 3, Class.class, 0, v436, v264, MethodHandles.Lookup.class);
                v271 = env;
                NativeSupport.raw(a1, v272, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_234;
                }
                v277 = env;
                if (Long.TYPE == 0) {
                    v284 = NativeSupport.raw(a1);
                    // goto LABEL_366;
                }
                v279 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v272[1] = v279;
                v272[2] = Long.TYPE;
                // label LABEL_234:
                // label LABEL_366:
                v250 = env;
                // label LABEL_210:
                if ((NativeSupport.raw(a1, v284, Pl.class)) != 0) {
                    // label LABEL_238:
                    if (((int)(NativeSupport.raw(74551, v446))) != 0) {
                        // goto LABEL_307;
                    }
                    v288 = Object.lookup();
                    return false;
                    v290 = new Class[3];
                    v290[0] = MethodHandles.Lookup.class;
                    v290[1] = String.class;
                    v290[2] = MethodType.class;
                    v297 = MethodType.methodType();
                    return false;
                    v288.findStatic();
                    return false;
                    v302 = new Class[3];
                    v305 = env;
                    NativeSupport.raw(a1, v302, 0, Object.class);
                    v302[1] = Long.TYPE;
                    v302[2] = Long.TYPE;
                    v313 = MethodType.methodType();
                    v315 = new Object[3];
                    v315[0] = v288;
                    v316 = &aBxes[3];
                    v315[1] = v316;
                    v315[2] = v313;
                    v446 = InternalUtil.invokeMethodHandle();
                    v446 = InternalUtil.spreadOf();
                    v321 = NewGlobalRef(v446);
                    // goto LABEL_349;
                }
                // label LABEL_319:
                v380 = env;
                // goto LABEL_320;
                v271 = env;
                v419 = NativeSupport.raw(a1, 3, Object.class, 0, v272);
                v419[0] = v255;
                v420 = &aBxes[3];
                v419[1] = v420;
                v419[2] = v283;
                v446 = InternalUtil.invokeMethodHandle();
                v446 = InternalUtil.spreadOf();
                v425 = NewGlobalRef(v446);
                v446 = sub_46EF4360ED20(a1, 74550, v425);
                // label LABEL_197:
                v234 = env;
                v235 = NativeSupport.raw(a1, 3, Object.class, 0);
                v235[0] = v284;
                if (Long.class == 0) {
                    // goto LABEL_215;
                }
                if (Long.class == 0) {
                    // goto LABEL_215;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_215;
                }
                v241 = Long.valueOf();
                v235[1] = v241;
                if (NativeSupport.hasException()) {
                    // goto LABEL_215;
                }
                v242 = Long.valueOf();
                v235[2] = v242;
                if (NativeSupport.hasException()) {
                    // goto LABEL_215;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_215;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_215;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_215;
                }
                v246 = InternalUtil.invokeSpread();
                v248 = env;
                if (NativeSupport.hasException()) {
                    v249 = NativeSupport.raw(a1);
                    // goto LABEL_236;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_215;
                }
                if (v246 != 0) {
                    Throw(v246);
                    // goto LABEL_215;
                }
                v325 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_215;
                v249 = NativeSupport.raw(a1);
                // label LABEL_236:
                v286 = env;
                if ((NativeSupport.raw(a1, v249, Pl.class)) != 0) {
                    // goto LABEL_238;
                }
                // goto LABEL_319;
                // label LABEL_318:
                NativeSupport.raw(a1);
                // goto LABEL_319;
                // label LABEL_235:
                v249 = NativeSupport.raw(a1);
                // goto LABEL_236;
                // goto LABEL_234;
                v284 = NativeSupport.raw(a1);
                // goto LABEL_366;
            }
            v97 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v87[1] = v97;
            if (MethodType.class == 0) {
                // goto LABEL_60;
            }
            v99 = MethodType.class.method();
            if (NativeSupport.hasException()) {
                // goto LABEL_60;
            }
            v21 = env;
            if (Object.class == 0) {
                // goto LABEL_193;
            }
            v101 = NativeSupport.raw(a1, 3, Object.class, 0, v87);
            v101[0] = v72;
            v101[1] = "j";
            v101[2] = v99;
            if (InternalUtil.class == 0) {
                // goto LABEL_60;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_60;
            }
            v446 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_60;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_60;
            }
            v446 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_60;
            }
            v107 = NewGlobalRef(v446);
            v446 = sub_46EF4360ED20(a1, 74547, v107);
        }
        v21 = env;
        if (Object.class == 0) {
            // goto LABEL_193;
        }
        v22 = NativeSupport.raw(a1, 2, Object.class, 0, v9);
        if (Integer.class == 0) {
            // goto LABEL_60;
        }
        if (Integer.class == 0) {
            // goto LABEL_60;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_60;
        }
        v26 = Integer.valueOf();
        v22[0] = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        if (Long.class == 0) {
            // goto LABEL_60;
        }
        if (Long.class == 0) {
            // goto LABEL_60;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_60;
        }
        v30 = Long.valueOf();
        v22[1] = v30;
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_60;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_60;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_60;
        }
        v34 = InternalUtil.invokeSpread();
        v36 = env;
        if (NativeSupport.hasException()) {
            v37 = NativeSupport.raw(a1);
            // goto LABEL_194;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_60;
        }
        if (((int)(NativeSupport.raw(74548, v446))) != 0) {
            // goto LABEL_89;
        }
        // label LABEL_60:
        v37 = NativeSupport.exceptionOccurred();
        // goto LABEL_194;
        v21 = env;
        if (Class.class == 0) {
            // goto LABEL_193;
        }
        v196 = NativeSupport.raw(a1, 3, Class.class, 0);
        v21 = env;
        // label LABEL_193:
        v37 = NativeSupport.raw(a1);
        // goto LABEL_194;
        NativeSupport.raw(a1, Long.TYPE, 2, v199);
        if (methodType == 0) {
            // goto LABEL_60;
        }
        v202 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        // goto LABEL_60;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_60;
        }
        v84 = env;
        NativeSupport.raw(a1, "c");
        v449 = v302.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        if (Boolean.class == 0) {
            // goto LABEL_60;
        }
        v91 = env;
        v450 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v21 = env;
        if (Class.class == 0) {
            // goto LABEL_193;
        }
        v208 = NativeSupport.raw(a1, 4, Class.class, 0);
        v21 = env;
        if (Object.class == 0) {
            // goto LABEL_193;
        }
        NativeSupport.raw(a1, v208, 0, Object.class);
        v211 = env;
        NativeSupport.raw(a1, v208, 1, Object.class);
        if (Long.class == 0) {
            // goto LABEL_60;
        }
        v91 = env;
        v216 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v208[2] = v216;
        v208[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_60;
        }
        v220 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        v21 = env;
        v222 = NativeSupport.raw(a1, 3, Object.class, 0, v208, v202);
        v222[0] = v302;
        v222[1] = "\u00ea";
        v222[2] = v220;
        v446 = InternalUtil.invokeMethodHandle();
        v446 = InternalUtil.spreadOf();
        v228 = NewGlobalRef(v446);
        v446 = sub_46EF4360ED20(a1, 74548, v228);
        // label LABEL_89:
        v21 = env;
        v110 = NativeSupport.raw(a1, 4, Object.class, 0, v22);
        v110[0] = arg0;
        v110[1] = v34;
        v116 = Long.valueOf();
        v110[2] = v116;
        v117 = Long.valueOf();
        v110[3] = v117;
        v121 = InternalUtil.invokeSpread();
        v123 = v121.booleanValue();
        if (v123 == 0) {
            return false;
        }
        // goto LABEL_103;
        // goto LABEL_60;
        // goto LABEL_193;
        // goto LABEL_60;
        // goto LABEL_193;
        // goto LABEL_355;
        // label LABEL_270:
        v37 = NativeSupport.raw(a1);
        // goto LABEL_194;
    }

    // native EA: 0x46ef3bf3b0b0  ((Ljava/lang/String;La/sG;)La/Nh;)
    // lift confidence: low
    public Nh x(String arg0, sG arg1) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallNonvirtualVoidMethodA x1, CallStaticObjectMethodA x7, CallStaticVoidMethodA x1, ExceptionCheck x247, ExceptionClear x22, ExceptionOccurred x36, GetStaticLongField x2, GetStaticObjectField x55, IsInstanceOf x14, NewGlobalRef x23, NewObjectArray x93, NewString x1, NewStringUTF x44, PopLocalFrame x3, SetObjectArrayElement x260, Throw x12, ThrowNew x9
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    private static void u(Object[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef3bf4ed30  (([Ljava/lang/Object;)Ljava/util/List;)
    // lift confidence: low
    private static List V(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x2, CallBooleanMethodA x1, CallNonvirtualVoidMethodA x1, CallObjectMethodA x1, CallStaticObjectMethodA x10, ExceptionCheck x226, ExceptionClear x8, ExceptionOccurred x20, GetArrayLength x2, GetObjectArrayElement x2, GetStaticLongField x1, GetStaticObjectField x43, IsInstanceOf x9, NewGlobalRef x20, NewObjectArray x84, NewStringUTF x40, PopLocalFrame x2, SetObjectArrayElement x248, Thro
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3bf5bf30  (([Ljava/lang/Object;)Ljava/util/List;)
    // lift confidence: low
    private static List G(Object[] arg0) {
            byte v10;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            long v35;
            long v37;
            long v42;
            long v43;
            long v47;
            int v54;
            int v55;
            long v57;
            long v59;
            long v66;
            long v74;
            long v83;
            long v85;
            long v91;
            long v93;
            long v98;
            long v99;
            long v103;
            long v106;
            long v108;
            long v109;
            long v112;
            long v116;
            long v118;
            long v122;
            long v126;
            long v128;
            long v131;
            long v133;
            long v134;
            long v139;
            long v141;
            long v142;
            long v148;
            long v149;
            long v153;
            long v155;
            long v157;
            long v164;
            long v169;
            long v175;
            long v178;
            long v180;
            long v186;
            long v188;
            long v189;
            long v195;
            long v196;
            long v200;
            long v202;
            long v204;
            long v211;
            long v216;
            long v221;
            long v226;
            long v229;
            long v231;
            long v237;
            long v239;
            long v243;
            long v249;
            long v250;
            long v254;
            long v256;
            long v258;
            long v265;
            long v270;
            long v277;
            long v280;
            long v282;
            long v288;
            long v290;
            long v296;
            long v297;
            long v301;
            long v306;
            long v308;
            long v315;
            long v320;
            long v326;
            long v329;
            long v331;
            long v332;
            long v337;
            long v339;
            long v341;
            long v348;
            long v356;
            long v359;
            long v368;
            long v370;
            long v376;
            long v377;
            long v379;
            long v380;
            long v384;
            long v389;
            long v390;
            long v394;
            long v397;
            long v399;
            long v406;
            long v411;
            long v420;
            long v422;
            long v423;
            long v428;
            long v430;
            long v432;
            long v434;
            long v436;
            long v443;
            long v444;
            long v445;
            long v446;
            long v447;
            long v450;

        v446 = 1;
        if (arg0 == 0) {
            // goto LABEL_373;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_374;
        }
        if (Long.class == 0) {
            // goto LABEL_376;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // label LABEL_264:
            // goto LABEL_374;
        }
        if (Long.class == 0) {
            // goto LABEL_376;
        }
        if (self.longValue == 0) {
            // goto LABEL_376;
        }
        if (arg0[1] == 0) {
            // goto LABEL_373;
        }
        v445 = arg0[1].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_376;
        }
        v446 = 0;
        if (arg0 == 0) {
            // label LABEL_373:
            // label LABEL_374:
            // goto LABEL_376;
        }
        if ((((int)v446) >= arg0.length) || ((v446 & 0x80000000) != 0)) {
            // goto LABEL_3;
        }
        v445 = arg0[v446];
        if (CuJ.class == 0) {
            // goto LABEL_376;
        }
        if ((v445 instanceof CuJ) == 0) {
            // goto LABEL_264;
        }
        if (Me.class == 0) {
            // goto LABEL_376;
        }
        if (Me.a == 0) {
            // goto LABEL_376;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_376;
        }
        v21 = Me.a ^ v445;
        if (((int)(NativeSupport.raw(74595, v443))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_376;
            }
            if (lookup == 0) {
                // goto LABEL_376;
            }
            v306 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_376;
            }
            // goto LABEL_376;
            if (Class.class == 0) {
                // goto LABEL_376;
            }
            v308 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_376;
            }
            v308[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_376;
            }
            v308[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_376;
            }
            v308[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_376;
            }
            v315 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_376;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_376;
            }
            if (self.findStatic == 0) {
                // goto LABEL_376;
            }
            v450 = v306.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_376;
            }
            // goto LABEL_376;
            if (Class.class == 0) {
                // goto LABEL_376;
            }
            v320 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_376;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_376;
            }
            v326 = GetStaticObjectField(Long.class);
            v320[0] = v326;
            v320[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_376;
            }
            v329 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_376;
            }
            if (Object.class == 0) {
                // goto LABEL_376;
            }
            v331 = new Object[3];
            v331[0] = v306;
            v332 = &aBxes[3];
            v331[1] = v332;
            v331[2] = v329;
            if (InternalUtil.class == 0) {
                // goto LABEL_376;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_376;
            }
            v443 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_376;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_376;
            }
            v443 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_376;
            }
            v337 = NewGlobalRef(v443);
            v443 = sub_46EF4360ED20(a1, 74595, v337);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        v35 = new ArrayList();
        if (v35 != 0) {
            if (((int)(NativeSupport.raw(74597, v443))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_376;
                }
                if (lookup == 0) {
                    // goto LABEL_376;
                }
                v339 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_376;
                }
                // goto LABEL_376;
                if (Class.class == 0) {
                    // goto LABEL_376;
                }
                v341 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_376;
                }
                v341[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_376;
                }
                v341[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_376;
                }
                v341[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_376;
                }
                v348 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_376;
                }
                // goto LABEL_376;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_376;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_376;
                }
                v339.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_376;
                }
                if (Integer.class == 0) {
                    // goto LABEL_376;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_376;
                }
                if (Class.class == 0) {
                    // goto LABEL_376;
                }
                v356 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_376;
                }
                v359 = env;
                NativeSupport.raw(a1, v356, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_376;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_376;
                }
                v356[1] = Long.TYPE;
                v356[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_376;
                }
                v368 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_376;
                }
                if (Object.class == 0) {
                    // goto LABEL_376;
                }
                v370 = new Object[3];
                v370[0] = v339;
                v370[1] = "\u00ea";
                v370[2] = v368;
                if (InternalUtil.class == 0) {
                    // goto LABEL_376;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_376;
                }
                v443 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_376;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_376;
                }
                v443 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_376;
                }
                v376 = NewGlobalRef(v443);
                v443 = sub_46EF4360ED20(a1, 74597, v376);
            }
            v37 = new Object[3];
            v37[0] = v445;
            v42 = Long.valueOf();
            v37[1] = v42;
            v43 = Long.valueOf();
            v37[2] = v43;
            v47 = InternalUtil.invokeSpread();
            v447 = v47.intValue();
            if (v35 != 0) {
                super.<init>(v447);
                while (1) {
                    v444 = 0;
                    if (((int)(NativeSupport.raw(74598, v443))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_376;
                        }
                        if (lookup == 0) {
                            // goto LABEL_376;
                        }
                        v57 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_376;
                        }
                        // goto LABEL_376;
                        if (Class.class == 0) {
                            // goto LABEL_376;
                        }
                        v59 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_376;
                        }
                        v59[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_376;
                        }
                        v59[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_376;
                        }
                        v59[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_376;
                        }
                        v66 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_376;
                        }
                        // goto LABEL_376;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_376;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_376;
                        }
                        v57.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_376;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_376;
                        }
                        if (Integer.TYPE == 0) {
                            // goto LABEL_376;
                        }
                        if (Class.class == 0) {
                            // goto LABEL_376;
                        }
                        v74 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_376;
                        }
                        v74[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_376;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_376;
                        }
                        v74[1] = Long.TYPE;
                        v74[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_376;
                        }
                        v83 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_376;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_376;
                        }
                        v85 = new Object[3];
                        v85[0] = v57;
                        v85[1] = "\u00ea";
                        v85[2] = v83;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_376;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_376;
                        }
                        v443 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_376;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_376;
                        }
                        v443 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_376;
                        }
                        v91 = NewGlobalRef(v443);
                        v443 = sub_46EF4360ED20(a1, 74598, v91);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_376;
                    }
                    v93 = new Object[3];
                    v93[0] = v445;
                    if (Long.class == 0) {
                        // goto LABEL_376;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_376;
                    }
                    v98 = Long.valueOf();
                    v93[1] = v98;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_376;
                    }
                    v99 = Long.valueOf();
                    v93[2] = v99;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_376;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_376;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_376;
                    }
                    v103 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_376;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_376;
                    }
                    if (self.intValue == 0) {
                        // goto LABEL_376;
                    }
                    v445 = v103.intValue();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_376;
                    }
                    if (((int)v444) >= ((int)v445)) {
                        // label LABEL_324:
                        if (0 != 0) {
                            PopLocalFrame(v35);
                        }
                        return null;
                    }
                    if (v33 == 0) {
                        // goto LABEL_324;
                    }
                    if (((int)(NativeSupport.raw(74600, v443))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_357;
                        }
                        if (lookup == 0) {
                            // goto LABEL_357;
                        }
                        v106 = Object.lookup();
                        // goto LABEL_357;
                        v108 = env;
                        if (Class.class == 0) {
                            // goto LABEL_340;
                        }
                        v109 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v108 = env;
                        // label LABEL_340:
                        v380 = NativeSupport.raw(a1);
                        // goto LABEL_358;
                        NativeSupport.raw(a1, v109, 2, v112);
                        if (methodType == 0) {
                            // goto LABEL_357;
                        }
                        v116 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_357;
                        }
                        // goto LABEL_357;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_357;
                        }
                        v118 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_335;
                        }
                        v430 = NativeSupport.raw(a1, "c");
                        v106.findStatic();
                        // goto LABEL_357;
                        v108 = env;
                        if (Class.class == 0) {
                            // goto LABEL_340;
                        }
                        v122 = NativeSupport.raw(a1, 2, Class.class, 0, v430, v116, MethodHandles.Lookup.class, v443);
                        if (Long.class == 0) {
                            // goto LABEL_357;
                        }
                        v126 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_354;
                        }
                        v128 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v122[0] = v128;
                        v122[1] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_357;
                        }
                        v131 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_357;
                        }
                        v108 = env;
                        if (Object.class == 0) {
                            // goto LABEL_340;
                        }
                        v133 = NativeSupport.raw(a1, 3, Object.class, 0, v122);
                        v133[0] = v106;
                        v134 = &aBxes[3];
                        v133[1] = v134;
                        v133[2] = v131;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_357;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_357;
                        }
                        v443 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_357;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_357;
                        }
                        v443 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_357;
                        }
                        v139 = NewGlobalRef(v443);
                        v443 = sub_46EF4360ED20(a1, 74600, v139);
                    }
                    v141 = env;
                    if (Object.class == 0) {
                        v377 = NativeSupport.raw(a1);
                        v379 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_379;
                        }
                        // goto LABEL_352;
                    }
                    v142 = NativeSupport.raw(a1, 2, Object.class, 0);
                    if (Long.class == 0) {
                        v377 = NativeSupport.exceptionOccurred();
                        v379 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_379;
                        }
                        // goto LABEL_352;
                    }
                    if (Long.class == 0) {
                        v377 = NativeSupport.exceptionOccurred();
                        v379 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_379;
                        }
                        // goto LABEL_352;
                    }
                    if (Long.valueOf == 0) {
                        v377 = NativeSupport.exceptionOccurred();
                        v379 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_379;
                        }
                        // goto LABEL_352;
                    }
                    v148 = Long.valueOf();
                    v142[0] = v148;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_357;
                    }
                    v149 = Long.valueOf();
                    v142[1] = v149;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_357;
                    }
                    if (InternalUtil.class == 0) {
                        v377 = NativeSupport.exceptionOccurred();
                        v379 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_379;
                        }
                        // goto LABEL_352;
                    }
                    if (InternalUtil.class == 0) {
                        v377 = NativeSupport.exceptionOccurred();
                        v379 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_379;
                        }
                        // goto LABEL_352;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        v377 = NativeSupport.exceptionOccurred();
                        v379 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_379;
                        }
                        // goto LABEL_352;
                    }
                    v153 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_357;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_357;
                    }
                    if (((int)(NativeSupport.raw(74602, v443))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_357;
                        }
                        if (lookup == 0) {
                            // goto LABEL_357;
                        }
                        v155 = Object.lookup();
                        // goto LABEL_357;
                        v108 = env;
                        if (Class.class == 0) {
                            // goto LABEL_340;
                        }
                        v157 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v108 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_340;
                        }
                        NativeSupport.raw(a1, v157, 0, MethodHandles.Lookup.class);
                        v108 = env;
                        if (String.class == 0) {
                            // goto LABEL_340;
                        }
                        NativeSupport.raw(a1, v157, 1, String.class);
                        v108 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_340;
                        }
                        NativeSupport.raw(a1, v157, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_357;
                        }
                        v164 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_357;
                        }
                        // goto LABEL_357;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_357;
                        }
                        v118 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_335;
                        }
                        v432 = NativeSupport.raw(a1, "c");
                        v155.findStatic();
                        // goto LABEL_357;
                        v108 = env;
                        if (Class.class == 0) {
                            // goto LABEL_340;
                        }
                        v169 = NativeSupport.raw(a1, 3, Class.class, 0, v432, v164, MethodHandles.Lookup.class);
                        v108 = env;
                        if (Object.class == 0) {
                            // goto LABEL_340;
                        }
                        NativeSupport.raw(a1, v169, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_357;
                        }
                        v126 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_354;
                        }
                        v175 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v169[1] = v175;
                        v169[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_357;
                        }
                        v178 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_357;
                        }
                        v108 = env;
                        if (Object.class == 0) {
                            // goto LABEL_340;
                        }
                        v180 = NativeSupport.raw(a1, 3, Object.class, 0, v169);
                        v180[0] = v155;
                        v180[1] = "\u00ea";
                        v180[2] = v178;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_357;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_357;
                        }
                        v443 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_357;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_357;
                        }
                        v443 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_357;
                        }
                        v186 = NewGlobalRef(v443);
                        v443 = sub_46EF4360ED20(a1, 74602, v186);
                    }
                    v188 = env;
                    if (Object.class == 0) {
                        v377 = NativeSupport.raw(a1);
                        v379 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_379;
                        }
                        // label LABEL_352:
                        if ((NativeSupport.raw(a1, v377, Pl.class)) != 0) {
                            // goto LABEL_361;
                        }
                        // label LABEL_380:
                        Throw(v377);
                        // goto LABEL_376;
                    }
                    v189 = NativeSupport.raw(a1, 3, Object.class, 0, v142);
                    v189[0] = v153;
                    if (Long.class == 0) {
                        v377 = NativeSupport.exceptionOccurred();
                        v379 = env;
                        // goto LABEL_352;
                        // label LABEL_379:
                        NativeSupport.raw(a1);
                        // goto LABEL_380;
                    }
                    if (Long.class == 0) {
                        v377 = NativeSupport.exceptionOccurred();
                        v379 = env;
                        // goto LABEL_352;
                        // goto LABEL_379;
                    }
                    if (Long.valueOf == 0) {
                        v377 = NativeSupport.exceptionOccurred();
                        v379 = env;
                        // goto LABEL_352;
                        // goto LABEL_379;
                    }
                    v195 = Long.valueOf();
                    v189[1] = v195;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_357;
                    }
                    v196 = Long.valueOf();
                    v189[2] = v196;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_357;
                    }
                    if (InternalUtil.class == 0) {
                        v377 = NativeSupport.exceptionOccurred();
                        v379 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_379;
                        }
                        // goto LABEL_352;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_357;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_357;
                    }
                    v200 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_357;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_357;
                    }
                    v447 = 0;
                    if (((int)(NativeSupport.raw(74603, v443))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_357;
                        }
                        if (lookup == 0) {
                            // goto LABEL_357;
                        }
                        v202 = Object.lookup();
                        // goto LABEL_357;
                        v108 = env;
                        if (Class.class == 0) {
                            // goto LABEL_340;
                        }
                        v204 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v108 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_340;
                        }
                        NativeSupport.raw(a1, v204, 0, MethodHandles.Lookup.class);
                        v108 = env;
                        if (String.class == 0) {
                            // goto LABEL_340;
                        }
                        NativeSupport.raw(a1, v204, 1, String.class);
                        v108 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_340;
                        }
                        NativeSupport.raw(a1, v204, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_357;
                        }
                        v211 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_357;
                        }
                        // goto LABEL_357;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_357;
                        }
                        v118 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_335;
                        }
                        v434 = NativeSupport.raw(a1, "c");
                        v202.findStatic();
                        // goto LABEL_357;
                        v108 = env;
                        if (Class.class == 0) {
                            // goto LABEL_340;
                        }
                        v216 = NativeSupport.raw(a1, 4, Class.class, 0, v434, v211, MethodHandles.Lookup.class);
                        v108 = env;
                        if (Object.class == 0) {
                            // goto LABEL_340;
                        }
                        NativeSupport.raw(a1, v216, 0, Object.class);
                        if (Integer.class == 0) {
                            // goto LABEL_357;
                        }
                        v126 = env;
                        if (Integer.TYPE == 0) {
                            // goto LABEL_354;
                        }
                        v221 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                        v216[1] = v221;
                        if (Long.class == 0) {
                            // goto LABEL_357;
                        }
                        v126 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_354;
                        }
                        v226 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v216[2] = v226;
                        v216[3] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_357;
                        }
                        v229 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_357;
                        }
                        v108 = env;
                        if (Object.class == 0) {
                            // goto LABEL_340;
                        }
                        v231 = NativeSupport.raw(a1, 3, Object.class, 0, v216);
                        v231[0] = v202;
                        v231[1] = "\u00ea";
                        v231[2] = v229;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_357;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_357;
                        }
                        v443 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_357;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_357;
                        }
                        v443 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_357;
                        }
                        v237 = NewGlobalRef(v443);
                        v443 = sub_46EF4360ED20(a1, 74603, v237);
                    }
                    v108 = env;
                    if (Object.class == 0) {
                        // goto LABEL_340;
                    }
                    v239 = NativeSupport.raw(a1, 4, Object.class, 0, v189);
                    v239[0] = v445;
                    if (Integer.class == 0) {
                        // goto LABEL_357;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_357;
                    }
                    if (Integer.valueOf == 0) {
                        // goto LABEL_357;
                    }
                    v243 = Integer.valueOf();
                    v239[1] = v243;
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
                    v249 = Long.valueOf();
                    v239[2] = v249;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_357;
                    }
                    v250 = Long.valueOf();
                    v239[3] = v250;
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
                    v254 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_357;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_357;
                    }
                    if (((int)(NativeSupport.raw(74604, v443))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_357;
                        }
                        if (lookup == 0) {
                            // goto LABEL_357;
                        }
                        v256 = Object.lookup();
                        // goto LABEL_357;
                        v108 = env;
                        if (Class.class == 0) {
                            // goto LABEL_340;
                        }
                        v258 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v108 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_340;
                        }
                        NativeSupport.raw(a1, v258, 0, MethodHandles.Lookup.class);
                        v108 = env;
                        if (String.class == 0) {
                            // goto LABEL_340;
                        }
                        NativeSupport.raw(a1, v258, 1, String.class);
                        v108 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_340;
                        }
                        NativeSupport.raw(a1, v258, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_357;
                        }
                        v265 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_357;
                        }
                        // goto LABEL_357;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_357;
                        }
                        v118 = env;
                        if (self.findStatic == 0) {
                            // label LABEL_335:
                            v380 = NativeSupport.raw(a1);
                            // goto LABEL_358;
                        }
                        v436 = NativeSupport.raw(a1, "c");
                        v256.findStatic();
                        // goto LABEL_357;
                        v108 = env;
                        if (Class.class == 0) {
                            // goto LABEL_340;
                        }
                        v270 = NativeSupport.raw(a1, 4, Class.class, 0, v436, v265, MethodHandles.Lookup.class);
                        v108 = env;
                        if (Object.class == 0) {
                            // goto LABEL_340;
                        }
                        NativeSupport.raw(a1, v270, 0, Object.class);
                        v270[1] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_357;
                        }
                        v126 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_354;
                        }
                        v277 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v270[2] = v277;
                        v270[3] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_357;
                        }
                        v280 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_357;
                        }
                        v108 = env;
                        if (Object.class == 0) {
                            // goto LABEL_340;
                        }
                        v282 = NativeSupport.raw(a1, 3, Object.class, 0, v270);
                        v282[0] = v256;
                        v282[1] = "\u00ea";
                        v282[2] = v280;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_357;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_357;
                        }
                        v443 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_357;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_357;
                        }
                        v443 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_357;
                        }
                        v288 = NewGlobalRef(v443);
                        v443 = sub_46EF4360ED20(a1, 74604, v288);
                    }
                    v108 = env;
                    if (Object.class == 0) {
                        // goto LABEL_340;
                    }
                    v290 = NativeSupport.raw(a1, 4, Object.class, 0, v239);
                    v290[0] = v200;
                    v290[1] = v254;
                    if (Long.class == 0) {
                        // goto LABEL_357;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_357;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_357;
                    }
                    v296 = Long.valueOf();
                    v290[2] = v296;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_357;
                    }
                    v297 = Long.valueOf();
                    v290[3] = v297;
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
                    v301 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_357;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_357;
                    }
                    if (List.class == 0) {
                        // goto LABEL_357;
                    }
                    if (self.add == 0) {
                        // goto LABEL_357;
                    }
                    if (v377 == 0) {
                        break;
                    }
                    v444 = v377.add(v301);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_357;
                    }
                    if (0 >= 0xFF) {
                    } else {
                        v55 = 0 + 1;
                    }
                    v54 = 0 + 1;
                }
                v126 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_357:
                    v380 = NativeSupport.exceptionOccurred();
                } else {
                    // label LABEL_354:
                    v380 = NativeSupport.raw(a1);
                }
                // label LABEL_358:
                v379 = env;
                if (Pl.class == 0) {
                    // goto LABEL_379;
                }
                if ((NativeSupport.raw(a1, v380, Pl.class)) == 0) {
                    // goto LABEL_380;
                }
                // label LABEL_361:
                if (((int)(NativeSupport.raw(74605, v443))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_376;
                    }
                    if (lookup == 0) {
                        // goto LABEL_376;
                    }
                    v397 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_376;
                    }
                    // goto LABEL_376;
                    if (Class.class == 0) {
                        // goto LABEL_376;
                    }
                    v399 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_376;
                    }
                    v399[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_376;
                    }
                    v399[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_376;
                    }
                    v399[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_376;
                    }
                    v406 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_376;
                    }
                    // goto LABEL_376;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_376;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_376;
                    }
                    v397.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_376;
                    }
                    // goto LABEL_376;
                    if (Class.class == 0) {
                        // goto LABEL_376;
                    }
                    v411 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_376;
                    }
                    v411[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_376;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_376;
                    }
                    v411[1] = Long.TYPE;
                    v411[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_376;
                    }
                    v420 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_376;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_376;
                    }
                    v422 = new Object[3];
                    v422[0] = v397;
                    v423 = &aBxes[3];
                    v422[1] = v423;
                    v422[2] = v420;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_376;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_376;
                    }
                    v443 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_376;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_376;
                    }
                    v443 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_376;
                    }
                    v428 = NewGlobalRef(v443);
                    v443 = sub_46EF4360ED20(a1, 74605, v428);
                }
                v384 = new Object[3];
                v384[0] = v380;
                v389 = Long.valueOf();
                v384[1] = v389;
                v390 = Long.valueOf();
                v384[2] = v390;
                v394 = InternalUtil.invokeSpread();
                if (v394 == 0) {
                    // goto LABEL_373;
                }
                Throw();
                // goto LABEL_376;
            }
            // goto LABEL_373;
        }
        // label LABEL_376:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3bf61220  (([Ljava/lang/Object;)La/wq;)
    // lift confidence: low
    private static wq Q(Object[] arg0) {
            byte v7;
            long v14;
            long v15;
            long v17;
            long v21;
            long v25;
            long v29;
            long v32;
            long v36;
            long v40;
            long v44;
            long v47;
            long v51;
            long v55;
            long v59;
            long v63;
            long v68;
            long v69;
            long v73;
            byte v76;
            int v80;
            int v89;
            long v106;
            long v112;
            long v114;
            long v121;
            long v125;
            long v134;
            long v136;
            long v142;
            long v144;
            long v149;
            long v150;
            long v153;
            long v155;
            long v157;
            long v164;
            long v171;
            long v180;
            long v182;
            long v186;
            long v188;
            long v193;
            long v194;
            long v197;
            long v200;
            long v202;
            long v209;
            long v213;
            long v222;
            long v224;
            long v228;
            long v230;
            long v235;
            long v236;
            long v239;
            long v241;
            long v243;
            long v250;
            long v257;
            long v266;
            long v268;
            long v272;
            long v274;
            long v279;
            long v280;
            long v283;
            long v286;
            long v288;
            long v295;
            long v299;
            long v308;
            long v310;
            long v314;
            long v316;
            long v321;
            long v322;
            long v325;
            long v327;
            long v329;
            long v336;
            long v343;
            long v352;
            long v354;
            long v358;
            long v360;
            long v365;
            long v366;
            long v370;
            int v372;
            long v384;
            long v386;
            long v393;
            long v402;
            long v409;
            long v411;
            long v417;
            long v419;
            long v421;
            long v427;
            long v436;
            long v438;
            long v445;
            long v447;
            long v451;
            long v453;
            long v455;
            long v463;
            long v472;
            long v479;
            long v481;
            long v485;
            long v487;
            long v489;
            long v495;
            long v500;
            long v508;
            long v510;
            long v511;
            long v514;
            long v528;
            long v529;
            long v530;
            long v531;
            long v532;
            long v533;
            long v534;
            long v536;
            long v537;

        v532 = 0;
        if (arg0 == 0) {
            // goto LABEL_338;
        }
        if (arg0.length <= 0) {
            // goto LABEL_339;
        }
        if (Long.class == 0) {
            // goto LABEL_344;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_340;
        }
        if (Long.class == 0) {
            // goto LABEL_344;
        }
        if (self.longValue == 0) {
            // goto LABEL_344;
        }
        if (arg0[0] == 0) {
            // goto LABEL_338;
        }
        v531 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_344;
        }
        if (Me.class == 0) {
            // goto LABEL_344;
        }
        if (Me.a == 0) {
            // goto LABEL_344;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_344;
        }
        v14 = Me.a ^ v531;
        v530 = (int)(((int)(v14 >>> 32)) >>> 32);
        v530 = 8344;
        v15 = v14 ^ 0x404D7727E63A32D8;
        v531 = v14 ^ 0x404D7727E63A32D8;
        if (((int)(NativeSupport.raw(74606, v528))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_344;
            }
            if (lookup == 0) {
                // goto LABEL_344;
            }
            v384 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_344;
            }
            // goto LABEL_344;
            if (Class.class == 0) {
                // goto LABEL_344;
            }
            v386 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_344;
            }
            v386[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_344;
            }
            v386[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_344;
            }
            v386[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_344;
            }
            v393 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_344;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_344;
            }
            if (self.findStatic == 0) {
                // goto LABEL_344;
            }
            v384.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_344;
            }
            if (Integer.class == 0) {
                // goto LABEL_344;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_344;
            }
            if (Class.class == 0) {
                // goto LABEL_344;
            }
            v402 = new Class[2];
            v402[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_344;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_344;
            }
            v402[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_344;
            }
            v409 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_344;
            }
            if (Object.class == 0) {
                // goto LABEL_344;
            }
            v411 = new Object[3];
            v411[0] = v384;
            v411[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v411[2] = v409;
            if (InternalUtil.class == 0) {
                // goto LABEL_344;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_344;
            }
            v528 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_344;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_344;
            }
            v528 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_344;
            }
            v417 = NewGlobalRef(v528);
            v528 = sub_46EF4360ED20(a1, 74606, v417);
        }
        v17 = new Object[2];
        v21 = Integer.valueOf();
        v17[0] = v21;
        v25 = Long.valueOf();
        v17[1] = v25;
        v29 = InternalUtil.invokeSpread();
        v530 = v29.intValue();
        v536 = v530;
        v530 = 8344;
        if (((int)(NativeSupport.raw(74608, v528))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_344;
            }
            if (lookup == 0) {
                // goto LABEL_344;
            }
            v419 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_344;
            }
            // goto LABEL_344;
            if (Class.class == 0) {
                // goto LABEL_344;
            }
            v421 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_344;
            }
            v421[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_344;
            }
            v421[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_344;
            }
            v421[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_344;
            }
            v427 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_344;
            }
            // goto LABEL_344;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_344;
            }
            if (self.findStatic == 0) {
                // goto LABEL_344;
            }
            v419.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_344;
            }
            if (Integer.class == 0) {
                // goto LABEL_344;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_344;
            }
            if (Class.class == 0) {
                // goto LABEL_344;
            }
            v436 = new Class[2];
            v438 = env;
            NativeSupport.raw(a1, v436, 0, Integer.TYPE);
            if (Long.class == 0) {
                // goto LABEL_344;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_344;
            }
            v436[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_344;
            }
            v445 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_344;
            }
            if (Object.class == 0) {
                // goto LABEL_344;
            }
            v447 = new Object[3];
            v447[0] = v419;
            v447[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v447[2] = v445;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_344;
            }
            v528 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_344;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_344;
            }
            v528 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_344;
            }
            v451 = NewGlobalRef(v528);
            v528 = sub_46EF4360ED20(a1, 74608, v451);
        }
        v32 = new Object[2];
        v36 = Integer.valueOf();
        v32[0] = v36;
        v40 = Long.valueOf();
        v32[1] = v40;
        v44 = InternalUtil.invokeSpread();
        v530 = v44.intValue();
        v529 = v530;
        v530 = 8344;
        if (((int)(NativeSupport.raw(74609, v528))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_344;
            }
            if (lookup == 0) {
                // goto LABEL_344;
            }
            v453 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_344;
            }
            // goto LABEL_344;
            if (Class.class == 0) {
                // goto LABEL_344;
            }
            v455 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_344;
            }
            v455[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_344;
            }
            v455[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_344;
            }
            v455[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_344;
            }
            v463 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_344;
            }
            // goto LABEL_344;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_344;
            }
            if (self.findStatic == 0) {
                // goto LABEL_344;
            }
            v453.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_344;
            }
            if (Integer.class == 0) {
                // goto LABEL_344;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_344;
            }
            if (Class.class == 0) {
                // goto LABEL_344;
            }
            v472 = new Class[2];
            v472[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_344;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_344;
            }
            v472[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_344;
            }
            v479 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_344;
            }
            if (Object.class == 0) {
                // goto LABEL_344;
            }
            v481 = new Object[3];
            v481[0] = v453;
            v481[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v481[2] = v479;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_344;
            }
            v528 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_344;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_344;
            }
            v528 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_344;
            }
            v485 = NewGlobalRef(v528);
            v528 = sub_46EF4360ED20(a1, 74609, v485);
        }
        v47 = new Object[2];
        v51 = Integer.valueOf();
        v47[0] = v51;
        v55 = Long.valueOf();
        v47[1] = v55;
        v59 = InternalUtil.invokeSpread();
        v530 = v59.intValue();
        if (((int)(NativeSupport.raw(74611, v528))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_344;
            }
            if (lookup == 0) {
                // goto LABEL_344;
            }
            v487 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_344;
            }
            // goto LABEL_344;
            if (Class.class == 0) {
                // goto LABEL_344;
            }
            v489 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_344;
            }
            v489[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_344;
            }
            v489[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_344;
            }
            v489[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_344;
            }
            v495 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_344;
            }
            // goto LABEL_344;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_344;
            }
            if (self.findStatic == 0) {
                // goto LABEL_344;
            }
            v537 = v487.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_344;
            }
            // goto LABEL_344;
            if (Class.class == 0) {
                // goto LABEL_344;
            }
            v500 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_344;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_344;
            }
            v500[0] = Long.TYPE;
            v500[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_344;
            }
            v508 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_344;
            }
            if (Object.class == 0) {
                // goto LABEL_344;
            }
            v510 = new Object[3];
            v510[0] = v487;
            v511 = &aBxes[3];
            v510[1] = v511;
            v510[2] = v508;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_344;
            }
            v528 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_344;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_344;
            }
            v528 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_344;
            }
            v514 = NewGlobalRef(v528);
            v528 = sub_46EF4360ED20(a1, 74611, v514);
        }
        v63 = new Object[2];
        v68 = Long.valueOf();
        v63[0] = v68;
        v69 = Long.valueOf();
        v63[1] = v69;
        v73 = InternalUtil.invokeSpread();
        v532 = 1;
        if ((((int)v532) < arg0.length) && (((int)v532) >= 0)) {
            v531 = arg0[v532];
            if (List.class == 0) {
                // goto LABEL_344;
            }
            v76 = v531 instanceof List;
            if (v76 != 0) {
                if (List.class == 0) {
                    // goto LABEL_344;
                }
                if (self.iterator == 0) {
                    // goto LABEL_344;
                }
                if (v531 != 0) {
                    v531 = v531.iterator();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_344;
                    }
                    if (Iterator.class == 0) {
                        // goto LABEL_344;
                    }
                    v80 = -(v14 != 0);
                    if (v14 > 0) {
                    }
                    // label LABEL_76:
                    if (self.hasNext == 0) {
                        // goto LABEL_344;
                    }
                    if (v531 != 0) {
                        v530 = (int)(v531.hasNext());
                        if (((int)v530) != 0) {
                            if (v531 != 0) {
                                v530 = v531.next();
                                // goto LABEL_94;
                                // goto LABEL_344;
                            }
                            // goto LABEL_338;
                        } else {
                            while (1) {
                                v536 = 0;
                                if (wq.class == 0) {
                                    break;
                                }
                                v106 = new wq();
                                if (v106 == 0) {
                                    break;
                                }
                                v532 = v536;
                                v533 = v529;
                                v534 = v530;
                                if (self. >= init>) {
                                    break;
                                }
                                if (v106 == 0) {
                                    // goto LABEL_338;
                                }
                                super.<init>(v532);
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v531 = __PAIR64__((int)(v14 >>> 32), 1);
                                if (v14 > 0) {
                                    if (0 != 0) {
                                        PopLocalFrame(v106);
                                    }
                                    return null;
                                }
                                v89 = v536 + 1;
                                if (((int)(v536 + 1)) >= 0x100) {
        }
                                // label LABEL_94:
                                if (C0r.class == 0) {
                                    // goto LABEL_344;
                                }
                                if ((v106 instanceof C0r) == 0) {
                                    // goto LABEL_341;
                                }
                                v531 = v536;
                                if (((int)(NativeSupport.raw(74614, v528))) == 0) {
                                    if (Object.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_344;
                                    }
                                    v112 = Object.lookup();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_344;
                                    }
                                    // goto LABEL_344;
                                    if (Class.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v114 = new Class[3];
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v114[0] = MethodHandles.Lookup.class;
                                    if (String.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v114[1] = String.class;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v114[2] = MethodType.class;
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_344;
                                    }
                                    v121 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_344;
                                    }
                                    // goto LABEL_344;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    if (self.findStatic == 0) {
                                        // goto LABEL_344;
                                    }
                                    v112.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_344;
                                    }
                                    // goto LABEL_344;
                                    if (Class.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v125 = new Class[3];
                                    if (Object.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v125[0] = Object.class;
                                    if (Long.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    if (Long.TYPE == 0) {
                                        // goto LABEL_344;
                                    }
                                    v125[1] = Long.TYPE;
                                    v125[2] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v134 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_344;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v136 = new Object[3];
                                    v136[0] = v112;
                                    v136[1] = "\u00ea";
                                    v136[2] = v134;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_344;
                                    }
                                    v528 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_344;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_344;
                                    }
                                    v528 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_344;
                                    }
                                    v142 = NewGlobalRef(v528);
                                    v528 = sub_46EF4360ED20(a1, 74614, v142);
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_344;
                                }
                                v144 = new Object[3];
                                v144[0] = v106;
                                if (Long.class == 0) {
                                    // goto LABEL_344;
                                }
                                if (Long.valueOf == 0) {
                                    // goto LABEL_344;
                                }
                                v149 = Long.valueOf();
                                v144[1] = v149;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_344;
                                }
                                v150 = Long.valueOf();
                                v144[2] = v150;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_344;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_344;
                                }
                                if (InternalUtil.invokeSpread == 0) {
                                    // goto LABEL_344;
                                }
                                v153 = InternalUtil.invokeSpread();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_344;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_344;
                                }
                                if (((int)(NativeSupport.raw(74616, v528))) == 0) {
                                    if (Object.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_344;
                                    }
                                    v155 = Object.lookup();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_344;
                                    }
                                    // goto LABEL_344;
                                    if (Class.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v157 = new Class[3];
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v157[0] = MethodHandles.Lookup.class;
                                    if (String.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v157[1] = String.class;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v157[2] = MethodType.class;
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_344;
                                    }
                                    v164 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_344;
                                    }
                                    // goto LABEL_344;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    if (self.findStatic == 0) {
                                        // goto LABEL_344;
                                    }
                                    v155.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_344;
                                    }
                                    if (Integer.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    if (Integer.TYPE == 0) {
                                        // goto LABEL_344;
                                    }
                                    if (Class.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v171 = new Class[3];
                                    if (Object.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v171[0] = Object.class;
                                    if (Long.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    if (Long.TYPE == 0) {
                                        // goto LABEL_344;
                                    }
                                    v171[1] = Long.TYPE;
                                    v171[2] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v180 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_344;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v182 = new Object[3];
                                    v182[0] = v155;
                                    v182[1] = "\u00ea";
                                    v182[2] = v180;
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_344;
                                    }
                                    v528 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_344;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_344;
                                    }
                                    v528 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_344;
                                    }
                                    v186 = NewGlobalRef(v528);
                                    v528 = sub_46EF4360ED20(a1, 74616, v186);
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_344;
                                }
                                v188 = new Object[3];
                                v188[0] = v153;
                                if (Long.class == 0) {
                                    // goto LABEL_344;
                                }
                                if (Long.valueOf == 0) {
                                    // goto LABEL_344;
                                }
                                v193 = Long.valueOf();
                                v188[1] = v193;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_344;
                                }
                                v194 = Long.valueOf();
                                v188[2] = v194;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_344;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_344;
                                }
                                if (InternalUtil.invokeSpread == 0) {
                                    // goto LABEL_344;
                                }
                                v197 = InternalUtil.invokeSpread();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_344;
                                }
                                if (Integer.class == 0) {
                                    // goto LABEL_344;
                                }
                                if (self.intValue == 0) {
                                    // goto LABEL_344;
                                }
                                v532 = v197.intValue();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_344;
                                }
                                v531 = NativeSupport.raw(a1, (int)v531, (int)v532);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_344;
                                }
                                v531 = v529;
                                if (((int)(NativeSupport.raw(74618, v528))) == 0) {
                                    if (Object.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_344;
                                    }
                                    v200 = Object.lookup();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_344;
                                    }
                                    // goto LABEL_344;
                                    if (Class.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v202 = new Class[3];
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v202[0] = MethodHandles.Lookup.class;
                                    if (String.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v202[1] = String.class;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v202[2] = MethodType.class;
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_344;
                                    }
                                    v209 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_344;
                                    }
                                    // goto LABEL_344;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    if (self.findStatic == 0) {
                                        // goto LABEL_344;
                                    }
                                    v200.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_344;
                                    }
                                    // goto LABEL_344;
                                    if (Class.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v213 = new Class[3];
                                    if (Object.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v213[0] = Object.class;
                                    if (Long.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    if (Long.TYPE == 0) {
                                        // goto LABEL_344;
                                    }
                                    v213[1] = Long.TYPE;
                                    v213[2] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v222 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_344;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v224 = new Object[3];
                                    v224[0] = v200;
                                    v224[1] = "\u00ea";
                                    v224[2] = v222;
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_344;
                                    }
                                    v528 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_344;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_344;
                                    }
                                    v528 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_344;
                                    }
                                    v228 = NewGlobalRef(v528);
                                    v528 = sub_46EF4360ED20(a1, 74618, v228);
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_344;
                                }
                                v230 = new Object[3];
                                v230[0] = v106;
                                if (Long.class == 0) {
                                    // goto LABEL_344;
                                }
                                if (Long.valueOf == 0) {
                                    // goto LABEL_344;
                                }
                                v235 = Long.valueOf();
                                v230[1] = v235;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_344;
                                }
                                v236 = Long.valueOf();
                                v230[2] = v236;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_344;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_344;
                                }
                                if (InternalUtil.invokeSpread == 0) {
                                    // goto LABEL_344;
                                }
                                v239 = InternalUtil.invokeSpread();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_344;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_344;
                                }
                                if (((int)(NativeSupport.raw(74620, v528))) == 0) {
                                    if (Object.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_344;
                                    }
                                    v241 = Object.lookup();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_344;
                                    }
                                    // goto LABEL_344;
                                    if (Class.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v243 = new Class[3];
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v243[0] = MethodHandles.Lookup.class;
                                    if (String.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v243[1] = String.class;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v243[2] = MethodType.class;
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_344;
                                    }
                                    v250 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_344;
                                    }
                                    // goto LABEL_344;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    if (self.findStatic == 0) {
                                        // goto LABEL_344;
                                    }
                                    v241.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_344;
                                    }
                                    if (Integer.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    if (Integer.TYPE == 0) {
                                        // goto LABEL_344;
                                    }
                                    if (Class.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v257 = new Class[3];
                                    if (Object.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v257[0] = Object.class;
                                    if (Long.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    if (Long.TYPE == 0) {
                                        // goto LABEL_344;
                                    }
                                    v257[1] = Long.TYPE;
                                    v257[2] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v266 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_344;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v268 = new Object[3];
                                    v268[0] = v241;
                                    v268[1] = "\u00ea";
                                    v268[2] = v266;
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_344;
                                    }
                                    v528 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_344;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_344;
                                    }
                                    v528 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_344;
                                    }
                                    v272 = NewGlobalRef(v528);
                                    v528 = sub_46EF4360ED20(a1, 74620, v272);
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_344;
                                }
                                v274 = new Object[3];
                                v274[0] = v239;
                                if (Long.class == 0) {
                                    // goto LABEL_344;
                                }
                                if (Long.valueOf == 0) {
                                    // goto LABEL_344;
                                }
                                v279 = Long.valueOf();
                                v274[1] = v279;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_344;
                                }
                                v280 = Long.valueOf();
                                v274[2] = v280;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_344;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_344;
                                }
                                if (InternalUtil.invokeSpread == 0) {
                                    // goto LABEL_344;
                                }
                                v283 = InternalUtil.invokeSpread();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_344;
                                }
                                if (Integer.class == 0) {
                                    // goto LABEL_344;
                                }
                                if (self.intValue == 0) {
                                    // goto LABEL_344;
                                }
                                v532 = v283.intValue();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_344;
                                }
                                v531 = NativeSupport.raw(a1, (int)v531, (int)v532);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_344;
                                }
                                v531 = v530;
                                if (((int)(NativeSupport.raw(74623, v528))) == 0) {
                                    if (Object.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_344;
                                    }
                                    v286 = Object.lookup();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_344;
                                    }
                                    // goto LABEL_344;
                                    if (Class.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v288 = new Class[3];
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v288[0] = MethodHandles.Lookup.class;
                                    if (String.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v288[1] = String.class;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v288[2] = MethodType.class;
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_344;
                                    }
                                    v295 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_344;
                                    }
                                    // goto LABEL_344;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    if (self.findStatic == 0) {
                                        // goto LABEL_344;
                                    }
                                    v286.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_344;
                                    }
                                    // goto LABEL_344;
                                    if (Class.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v299 = new Class[3];
                                    if (Object.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v299[0] = Object.class;
                                    if (Long.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    if (Long.TYPE == 0) {
                                        // goto LABEL_344;
                                    }
                                    v299[1] = Long.TYPE;
                                    v299[2] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v308 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_344;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v310 = new Object[3];
                                    v310[0] = v286;
                                    v310[1] = "\u00ea";
                                    v310[2] = v308;
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_344;
                                    }
                                    v528 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_344;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_344;
                                    }
                                    v528 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_344;
                                    }
                                    v314 = NewGlobalRef(v528);
                                    v528 = sub_46EF4360ED20(a1, 74623, v314);
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_344;
                                }
                                v316 = new Object[3];
                                v316[0] = v106;
                                if (Long.class == 0) {
                                    // goto LABEL_344;
                                }
                                if (Long.valueOf == 0) {
                                    // goto LABEL_344;
                                }
                                v321 = Long.valueOf();
                                v316[1] = v321;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_344;
                                }
                                v322 = Long.valueOf();
                                v316[2] = v322;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_344;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_344;
                                }
                                if (InternalUtil.invokeSpread == 0) {
                                    // goto LABEL_344;
                                }
                                v325 = InternalUtil.invokeSpread();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_344;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_344;
                                }
                                if (((int)(NativeSupport.raw(74625, v528))) == 0) {
                                    if (Object.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_344;
                                    }
                                    v327 = Object.lookup();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_344;
                                    }
                                    // goto LABEL_344;
                                    if (Class.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v329 = new Class[3];
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v329[0] = MethodHandles.Lookup.class;
                                    if (String.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v329[1] = String.class;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v329[2] = MethodType.class;
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_344;
                                    }
                                    v336 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_344;
                                    }
                                    // goto LABEL_344;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    if (self.findStatic == 0) {
                                        // goto LABEL_344;
                                    }
                                    v327.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_344;
                                    }
                                    if (Integer.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    if (Integer.TYPE == 0) {
                                        // goto LABEL_344;
                                    }
                                    if (Class.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v343 = new Class[3];
                                    if (Object.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v343[0] = Object.class;
                                    if (Long.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    if (Long.TYPE == 0) {
                                        // goto LABEL_344;
                                    }
                                    v343[1] = Long.TYPE;
                                    v343[2] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v352 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_344;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_344;
                                    }
                                    v354 = new Object[3];
                                    v354[0] = v327;
                                    v354[1] = "\u00ea";
                                    v354[2] = v352;
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_344;
                                    }
                                    v528 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_344;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_344;
                                    }
                                    v528 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_344;
                                    }
                                    v358 = NewGlobalRef(v528);
                                    v528 = sub_46EF4360ED20(a1, 74625, v358);
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_344;
                                }
                                v360 = new Object[3];
                                v360[0] = v325;
                                if (Long.class == 0) {
                                    // goto LABEL_344;
                                }
                                if (Long.valueOf == 0) {
                                    // goto LABEL_344;
                                }
                                v365 = Long.valueOf();
                                v360[1] = v365;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_344;
                                }
                                v366 = Long.valueOf();
                                v360[2] = v366;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_344;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_344;
                                }
                                if (InternalUtil.invokeSpread == 0) {
                                    // goto LABEL_344;
                                }
                                v370 = InternalUtil.invokeSpread();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_344;
                                }
                                if (Integer.class == 0) {
                                    // goto LABEL_344;
                                }
                                if (self.intValue == 0) {
                                    // goto LABEL_344;
                                }
                                v532 = v370.intValue();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_344;
                                }
                                v531 = NativeSupport.raw(a1, (int)v531, (int)v532);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_344;
                                }
                                if (v73 != 0) {
                                    v372 = 0 + 1;
                                    if ((0 + 1) >= 0x100) {
        }
                                    // goto LABEL_76;
                                    // goto LABEL_344;
                                }
                            }
                        }
                        // goto LABEL_344;
                    }
                }
                // label LABEL_338:
                // goto LABEL_342;
            }
            // label LABEL_340:
            // label LABEL_341:
            // goto LABEL_342;
        }
        // label LABEL_339:
        // label LABEL_342:
        // label LABEL_344:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3bf67450  (([Ljava/lang/Object;)La/wq;)
    // lift confidence: low
    private static wq N(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallNonvirtualVoidMethodA x1, ExceptionCheck x169, GetArrayLength x3, GetObjectArrayElement x3, GetStaticLongField x1, GetStaticObjectField x41, IsInstanceOf x4, NewGlobalRef x16, NewObjectArray x64, NewStringUTF x32, PopLocalFrame x2, SetObjectArrayElement x190, ThrowNew x1
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3bf70d30  (([Ljava/lang/Object;)La/wq;)
    // lift confidence: low
    private static wq j(Object[] arg0) {
            byte v14;
            long v22;
            long v23;
            long v25;
            long v26;
            long v32;
            long v33;
            long v37;
            boolean v39;
            long v41;
            long v46;
            long v47;
            long v51;
            long v54;
            long v59;
            long v60;
            long v61;
            long v64;
            long v65;
            long v69;
            long v70;
            long v72;
            long v74;
            long v79;
            long v80;
            long v84;
            long v87;
            long v89;
            long v96;
            long v101;
            long v110;
            long v112;
            long v113;
            long v118;
            long v120;
            long v121;
            long v127;
            long v129;
            long v135;
            long v137;
            long v143;
            long v147;
            long v149;
            long v155;
            long v157;
            long v163;
            long v164;
            long v168;
            long v171;
            long v177;
            long v178;
            long v182;
            long v185;
            long v187;
            long v194;
            long v202;
            long v205;
            long v214;
            long v216;
            long v222;
            long v224;
            long v226;
            long v232;
            long v240;
            long v246;
            long v250;
            long v252;
            long v258;
            long v260;
            long v262;
            long v268;
            long v276;
            long v286;
            long v288;
            long v294;
            long v296;
            long v298;
            long v305;
            long v314;
            long v320;
            long v323;
            long v325;
            long v331;
            long v335;
            long v338;
            long v340;
            long v346;
            long v354;
            long v363;
            long v365;
            long v371;
            long v373;
            long v378;
            long v379;
            long v383;
            long v387;
            long v393;
            long v403;
            long v412;
            long v414;
            long v418;
            long v420;
            long v425;
            long v426;
            long v429;
            long v432;
            long v434;
            long v440;
            long v447;
            long v456;
            long v458;
            long v462;
            long v464;
            long v469;
            long v470;
            long v474;
            long v477;
            long v479;
            long v485;
            long v493;
            long v502;
            long v504;
            long v510;
            long v512;
            long v517;
            long v518;
            long v521;
            long v524;
            long v526;
            long v533;
            long v541;
            long v550;
            long v552;
            long v558;
            long v560;
            long v565;
            long v566;
            long v570;
            long v573;
            long v575;
            long v582;
            long v590;
            long v599;
            long v601;
            long v605;
            long v607;
            long v612;
            long v613;
            long v617;
            long v620;
            long v622;
            long v629;
            long v637;
            long v646;
            long v648;
            long v652;
            long v654;
            long v659;
            long v660;
            long v664;
            long v687;
            long v688;
            long v690;
            long v691;
            long v692;
            long v693;
            long v694;
            long v697;
            long v698;

        v691 = 2;
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_85;
        }
        if ((arg0[2] instanceof wq) == 0) {
            // goto LABEL_55;
        }
        v691 = 0;
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof wq) == 0) {
            // label LABEL_55:
            // label LABEL_56:
            // goto LABEL_85;
        }
        v691 = 1;
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        v14 = arg0[1] instanceof Long;
        if (v14 == 0) {
            // goto LABEL_56;
        }
        if (arg0[1] == 0) {
            // goto LABEL_84;
        }
        v690 = arg0[1].longValue();
        v698 = Me.a ^ v690;
        v22 = env;
        if (wq.class == 0) {
            v61 = NativeSupport.raw(a1);
            // goto LABEL_60;
        }
        v23 = NativeSupport.raw(a1, wq.class);
        if (v23 == 0) {
            // goto LABEL_59;
        }
        if (((int)(NativeSupport.raw(74630, v687))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_69;
            }
            if (lookup == 0) {
                // goto LABEL_69;
            }
            v69 = Object.lookup();
            // goto LABEL_69;
            v120 = env;
            if (Class.class == 0) {
                // goto LABEL_290;
            }
            v121 = NativeSupport.raw(a1, 3, Class.class, 0);
            v120 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_290;
            }
            NativeSupport.raw(a1, v121, 0, MethodHandles.Lookup.class);
            v120 = env;
            if (String.class == 0) {
                // goto LABEL_290;
            }
            NativeSupport.raw(a1, v121, 1, String.class);
            v120 = env;
            if (MethodType.class == 0) {
                // goto LABEL_290;
            }
            NativeSupport.raw(a1, v121, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_69;
            }
            v127 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_69;
            }
            // goto LABEL_69;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_69;
            }
            v129 = env;
            if (self.findStatic == 0) {
                // goto LABEL_291;
            }
            NativeSupport.raw(a1, "c");
            v69.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_69;
            }
            if (Integer.class == 0) {
                // goto LABEL_69;
            }
            v135 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_292;
            }
            v697 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v120 = env;
            if (Class.class == 0) {
                // goto LABEL_290;
            }
            v137 = NativeSupport.raw(a1, 3, Class.class, 0);
            v120 = env;
            if (Object.class == 0) {
                // goto LABEL_290;
            }
            NativeSupport.raw(a1, v137, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_69;
            }
            v135 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_292;
            }
            v143 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v137[1] = v143;
            v137[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_69;
            }
            v147 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_69;
            }
            v120 = env;
            if (Object.class == 0) {
                // goto LABEL_290;
            }
            v149 = NativeSupport.raw(a1, 3, Object.class, 0, v137, v127);
            v149[0] = v69;
            v149[1] = "\u00ea";
            v149[2] = v147;
            if (InternalUtil.class == 0) {
                // goto LABEL_69;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_69;
            }
            v687 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_69;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_69;
            }
            v687 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_69;
            }
            v155 = NewGlobalRef(v687);
            v687 = sub_46EF4360ED20(a1, 74630, v155);
        }
        v25 = env;
        if (Object.class == 0) {
            v61 = NativeSupport.raw(a1);
            // label LABEL_60:
            v64 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v61, Pl.class)) != 0) {
                    // goto LABEL_72;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v65 = env;
            // label LABEL_65:
            NativeSupport.raw(a1, v61);
            return null;
        }
        v26 = NativeSupport.raw(a1, 3, Object.class, 0);
        v26[0] = arg0[2];
        if (Long.class == 0) {
            // goto LABEL_59;
        }
        if (Long.class == 0) {
            // goto LABEL_59;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_59;
        }
        v32 = Long.valueOf();
        v26[1] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_69;
        }
        v33 = Long.valueOf();
        v26[2] = v33;
        if (NativeSupport.hasException()) {
            // goto LABEL_69;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_59;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_59;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_59;
        }
        v37 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_69;
        }
        // label LABEL_59:
        v61 = NativeSupport.exceptionOccurred();
        // goto LABEL_60;
        v691 = v37.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_69;
        }
        v39 = ((int)v691) < 0;
        if (!v39) {
            if (((int)(NativeSupport.raw(74640, v687))) == 0) {
                v185 = Object.lookup();
                return null;
                v187 = new Class[3];
                v187[0] = MethodHandles.Lookup.class;
                v187[1] = String.class;
                v187[2] = MethodType.class;
                v194 = MethodType.methodType();
                return null;
                v185.findStatic();
                v202 = new Class[3];
                v205 = env;
                NativeSupport.raw(a1, v202, 0, Object.class);
                v202[1] = Long.TYPE;
                v202[2] = Long.TYPE;
                v214 = MethodType.methodType();
                v216 = new Object[3];
                v216[0] = v185;
                v216[1] = "\u00ea";
                v216[2] = v214;
                v687 = InternalUtil.invokeMethodHandle();
                v687 = InternalUtil.spreadOf();
                v222 = NewGlobalRef(v687);
                v687 = sub_46EF4360ED20(a1, 74640, v222);
            }
            v41 = new Object[3];
            v41[0] = arg0[0];
            v46 = Long.valueOf();
            v41[1] = v46;
            v47 = Long.valueOf();
            v41[2] = v47;
            v51 = InternalUtil.invokeSpread();
            v691 = v51.intValue();
            // goto LABEL_48;
        }
        if (((int)(NativeSupport.raw(74633, v687))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_69;
            }
            if (lookup == 0) {
                // goto LABEL_69;
            }
            v224 = Object.lookup();
            // goto LABEL_69;
            v120 = env;
            if (Class.class == 0) {
                // goto LABEL_290;
            }
            v226 = NativeSupport.raw(a1, 3, Class.class, 0);
            v120 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_290;
            }
            NativeSupport.raw(a1, v226, 0, MethodHandles.Lookup.class);
            v120 = env;
            if (String.class == 0) {
                // goto LABEL_290;
            }
            NativeSupport.raw(a1, v226, 1, String.class);
            v120 = env;
            if (MethodType.class == 0) {
                // goto LABEL_290;
            }
            NativeSupport.raw(a1, v226, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_69;
            }
            v232 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_69;
            }
            // goto LABEL_69;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_69;
            }
            v129 = env;
            if (self.findStatic == 0) {
                // goto LABEL_291;
            }
            NativeSupport.raw(a1, "c");
            v224.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_69;
            }
            if (Integer.class == 0) {
                // goto LABEL_69;
            }
            v135 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_292;
            }
            v697 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v120 = env;
            if (Class.class == 0) {
                // goto LABEL_290;
            }
            v240 = NativeSupport.raw(a1, 3, Class.class, 0);
            v120 = env;
            if (Object.class == 0) {
                // goto LABEL_290;
            }
            NativeSupport.raw(a1, v240, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_69;
            }
            v135 = env;
            if (Long.TYPE == 0) {
                // label LABEL_292:
                v70 = NativeSupport.raw(a1);
                // label LABEL_70:
                v72 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v70, Pl.class)) != 0) {
                        // label LABEL_72:
                        if (((int)(NativeSupport.raw(74638, v687))) == 0) {
                            v87 = Object.lookup();
                            return null;
                            v89 = new Class[3];
                            v89[0] = MethodHandles.Lookup.class;
                            v89[1] = String.class;
                            v89[2] = MethodType.class;
                            v96 = MethodType.methodType();
                            return null;
                            v87.findStatic();
                            return null;
                            v101 = new Class[3];
                            v101[0] = Object.class;
                            v101[1] = Long.TYPE;
                            v101[2] = Long.TYPE;
                            v110 = MethodType.methodType();
                            v112 = new Object[3];
                            v112[0] = v87;
                            v113 = &aBxes[3];
                            v112[1] = v113;
                            v112[2] = v110;
                            v687 = InternalUtil.invokeMethodHandle();
                            v687 = InternalUtil.spreadOf();
                            v118 = NewGlobalRef(v687);
                            v687 = sub_46EF4360ED20(a1, 74638, v118);
                        }
                        v74 = new Object[3];
                        v74[0] = v70;
                        v79 = Long.valueOf();
                        v74[1] = v79;
                        v80 = Long.valueOf();
                        v74[2] = v80;
                        v84 = InternalUtil.invokeSpread();
                        if (v84 != 0) {
                            v65 = env;
                            // goto LABEL_65;
                        }
                        // goto LABEL_84;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                Throw(v70);
                return null;
            }
            v246 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v240[1] = v246;
            v240[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_69;
            }
            v250 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_69;
            }
            v120 = env;
            if (Object.class == 0) {
                // goto LABEL_290;
            }
            v252 = NativeSupport.raw(a1, 3, Object.class, 0, v240, v232);
            v252[0] = v224;
            v252[1] = "\u00ea";
            v252[2] = v250;
            if (InternalUtil.class == 0) {
                // goto LABEL_69;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_69;
            }
            v687 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_69;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_69;
            }
            v687 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_69;
            }
            v258 = NewGlobalRef(v687);
            v687 = sub_46EF4360ED20(a1, 74633, v258);
        }
        v120 = env;
        if (Object.class == 0) {
            // label LABEL_290:
            v70 = NativeSupport.raw(a1);
            // goto LABEL_70;
        }
        v157 = NativeSupport.raw(a1, 3, Object.class, 0);
        v157[0] = v698;
        if (Long.class == 0) {
            // goto LABEL_69;
        }
        if (Long.class == 0) {
            // goto LABEL_69;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_69;
        }
        v163 = Long.valueOf();
        v157[1] = v163;
        if (NativeSupport.hasException()) {
            // goto LABEL_69;
        }
        v164 = Long.valueOf();
        v157[2] = v164;
        if (NativeSupport.hasException()) {
            // goto LABEL_69;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_69;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_69;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_69;
        }
        v168 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_69;
        }
        if (Integer.class == 0) {
            // goto LABEL_69;
        }
        if (self.intValue == 0) {
            // goto LABEL_69;
        }
        v691 = v168.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_69;
        }
        if (((int)(NativeSupport.raw(74635, v687))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_69;
            }
            if (lookup == 0) {
                // goto LABEL_69;
            }
            v296 = Object.lookup();
            // goto LABEL_69;
            v120 = env;
            if (Class.class == 0) {
                // goto LABEL_290;
            }
            v298 = NativeSupport.raw(a1, 3, Class.class, 0);
            v120 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_290;
            }
            NativeSupport.raw(a1, v298, 0, MethodHandles.Lookup.class);
            v120 = env;
            if (String.class == 0) {
                // goto LABEL_290;
            }
            NativeSupport.raw(a1, v298, 1, String.class);
            v120 = env;
            if (MethodType.class == 0) {
                // goto LABEL_290;
            }
            NativeSupport.raw(a1, v298, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_69;
            }
            v305 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_69;
            }
            // goto LABEL_69;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_69;
            }
            v129 = env;
            NativeSupport.raw(a1, "c");
            v688 = v296.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_69;
            }
            if (Integer.class == 0) {
                // goto LABEL_69;
            }
            v135 = env;
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v120 = env;
            if (Class.class == 0) {
                // goto LABEL_290;
            }
            v314 = NativeSupport.raw(a1, 3, Class.class, 0);
            v120 = env;
            if (Object.class == 0) {
                // goto LABEL_290;
            }
            NativeSupport.raw(a1, v314, 0, Object.class);
            v135 = env;
            v320 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v314[1] = v320;
            v314[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_69;
            }
            v323 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_69;
            }
            v120 = env;
            if (Object.class == 0) {
                // goto LABEL_290;
            }
            v325 = NativeSupport.raw(a1, 3, Object.class, 0, v314, v305);
            v325[0] = v296;
            v325[1] = "\u00ea";
            v325[2] = v323;
            if (InternalUtil.class == 0) {
                // goto LABEL_69;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_69;
            }
            v687 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_69;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_69;
            }
            v687 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_69;
            }
            v331 = NewGlobalRef(v687);
            v687 = sub_46EF4360ED20(a1, 74635, v331);
            // goto LABEL_160;
            // goto LABEL_292;
            // label LABEL_69:
            v70 = NativeSupport.exceptionOccurred();
            // goto LABEL_70;
            // goto LABEL_292;
            // label LABEL_291:
            v70 = NativeSupport.raw(a1);
            // goto LABEL_70;
        }
        // label LABEL_160:
        v120 = env;
        if (Object.class == 0) {
            // goto LABEL_290;
        }
        v171 = NativeSupport.raw(a1, 3, Object.class, 0);
        v171[0] = arg0[2];
        if (Long.class == 0) {
            // goto LABEL_69;
        }
        if (Long.class == 0) {
            // goto LABEL_69;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_69;
        }
        v177 = Long.valueOf();
        v171[1] = v177;
        if (NativeSupport.hasException()) {
            // goto LABEL_69;
        }
        v178 = Long.valueOf();
        v171[2] = v178;
        if (NativeSupport.hasException()) {
            // goto LABEL_69;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_69;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_69;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_69;
        }
        v182 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_69;
        }
        if (Integer.class == 0) {
            // goto LABEL_69;
        }
        if (self.intValue == 0) {
            // goto LABEL_69;
        }
        v692 = v182.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_69;
        }
        v691 = (v692 + v691) + 1;
        // label LABEL_48:
        if (((int)(NativeSupport.raw(74642, v687))) == 0) {
            v260 = Object.lookup();
            return null;
            v262 = new Class[3];
            v262[0] = MethodHandles.Lookup.class;
            v262[1] = String.class;
            v262[2] = MethodType.class;
            v268 = MethodType.methodType();
            return null;
            v697 = v260.findStatic();
            v276 = new Class[3];
            v276[0] = Object.class;
            v276[1] = Long.TYPE;
            v276[2] = Long.TYPE;
            v286 = MethodType.methodType();
            v288 = new Object[3];
            v288[0] = v260;
            v288[1] = "\u00ea";
            v288[2] = v286;
            v687 = InternalUtil.invokeMethodHandle();
            v687 = InternalUtil.spreadOf();
            v294 = NewGlobalRef(v687);
            v687 = sub_46EF4360ED20(a1, 74642, v294);
        }
        v54 = new Object[3];
        v54[0] = arg0[2];
        v59 = Long.valueOf();
        v54[1] = v59;
        v60 = Long.valueOf();
        v54[2] = v60;
        v335 = InternalUtil.invokeSpread();
        v692 = v335.intValue();
        v39 = ((int)v692) < 0;
        if (v39) {
            if (((int)(NativeSupport.raw(74645, v687))) == 0) {
                v688 = Object.lookup();
                return null;
                v387 = new Class[3];
                v387[0] = MethodHandles.Lookup.class;
                v387[1] = String.class;
                v387[2] = MethodType.class;
                v393 = MethodType.methodType();
                v688 = v688.findStatic();
                v403 = new Class[3];
                v403[0] = Object.class;
                v403[1] = Long.TYPE;
                v403[2] = Long.TYPE;
                v412 = MethodType.methodType();
                v414 = new Object[3];
                v414[0] = v688;
                v414[1] = "\u00ea";
                v414[2] = v412;
                v687 = InternalUtil.invokeMethodHandle();
                v687 = InternalUtil.spreadOf();
                v418 = NewGlobalRef(v687);
                v687 = sub_46EF4360ED20(a1, 74645, v418);
            }
            v420 = new Object[3];
            v420[0] = arg0[0];
            v425 = Long.valueOf();
            v420[1] = v425;
            v426 = Long.valueOf();
            v420[2] = v426;
            v429 = InternalUtil.invokeSpread();
            v692 = v429.intValue();
            if (((int)(NativeSupport.raw(74648, v687))) == 0) {
                v432 = Object.lookup();
                return null;
                v434 = new Class[3];
                v434[0] = MethodHandles.Lookup.class;
                v434[1] = String.class;
                v434[2] = MethodType.class;
                v440 = MethodType.methodType();
                return null;
                v697 = v432.findStatic();
                v447 = new Class[3];
                v447[0] = Object.class;
                v447[1] = Long.TYPE;
                v447[2] = Long.TYPE;
                v456 = MethodType.methodType();
                v458 = new Object[3];
                v458[0] = v432;
                v458[1] = "\u00ea";
                v458[2] = v456;
                v687 = InternalUtil.invokeMethodHandle();
                v687 = InternalUtil.spreadOf();
                v462 = NewGlobalRef(v687);
                v687 = sub_46EF4360ED20(a1, 74648, v462);
            }
            v464 = new Object[3];
            v464[0] = arg0[2];
            v469 = Long.valueOf();
            v464[1] = v469;
            v470 = Long.valueOf();
            v464[2] = v470;
            v474 = InternalUtil.invokeSpread();
            v693 = v474.intValue();
            v692 = (v693 + v692) + 1;
        } else {
            if (((int)(NativeSupport.raw(74649, v687))) == 0) {
                v338 = Object.lookup();
                return null;
                v340 = new Class[3];
                v340[0] = MethodHandles.Lookup.class;
                v340[1] = String.class;
                v340[2] = MethodType.class;
                v346 = MethodType.methodType();
                return null;
                v688 = v338.findStatic();
                v354 = new Class[3];
                v354[0] = Object.class;
                v354[1] = Long.TYPE;
                v354[2] = Long.TYPE;
                v363 = MethodType.methodType();
                v365 = new Object[3];
                v365[0] = v338;
                v365[1] = "\u00ea";
                v365[2] = v363;
                v687 = InternalUtil.invokeMethodHandle();
                v687 = InternalUtil.spreadOf();
                v371 = NewGlobalRef(v687);
                v687 = sub_46EF4360ED20(a1, 74649, v371);
            }
            v373 = new Object[3];
            v373[0] = v692;
            v378 = Long.valueOf();
            v373[1] = v378;
            v379 = Long.valueOf();
            v373[2] = v379;
            v383 = InternalUtil.invokeSpread();
            v692 = v383.intValue();
        }
        if (((int)(NativeSupport.raw(74650, v687))) == 0) {
            v477 = Object.lookup();
            return null;
            v479 = new Class[3];
            v479[0] = MethodHandles.Lookup.class;
            v479[1] = String.class;
            v479[2] = MethodType.class;
            v485 = MethodType.methodType();
            return null;
            v688 = v477.findStatic();
            v493 = new Class[3];
            v493[0] = Object.class;
            v493[1] = Long.TYPE;
            v493[2] = Long.TYPE;
            v502 = MethodType.methodType();
            v504 = new Object[3];
            v504[0] = v477;
            v504[1] = "\u00ea";
            v504[2] = v502;
            v687 = InternalUtil.invokeMethodHandle();
            v687 = InternalUtil.spreadOf();
            v510 = NewGlobalRef(v687);
            v687 = sub_46EF4360ED20(a1, 74650, v510);
        }
        v512 = new Object[3];
        v512[0] = arg0[2];
        v517 = Long.valueOf();
        v512[1] = v517;
        v518 = Long.valueOf();
        v512[2] = v518;
        v521 = InternalUtil.invokeSpread();
        v693 = v521.intValue();
        v39 = ((int)v693) < 0;
        if (v39) {
            if (((int)(NativeSupport.raw(74651, v687))) == 0) {
                v573 = Object.lookup();
                return null;
                v575 = new Class[3];
                v575[0] = MethodHandles.Lookup.class;
                v575[1] = String.class;
                v575[2] = MethodType.class;
                v582 = MethodType.methodType();
                return null;
                v697 = v573.findStatic();
                v590 = new Class[3];
                v590[0] = Object.class;
                v590[1] = Long.TYPE;
                v590[2] = Long.TYPE;
                v599 = MethodType.methodType();
                v601 = new Object[3];
                v601[0] = v573;
                v601[1] = "\u00ea";
                v601[2] = v599;
                v687 = InternalUtil.invokeMethodHandle();
                v687 = InternalUtil.spreadOf();
                v605 = NewGlobalRef(v687);
                v687 = sub_46EF4360ED20(a1, 74651, v605);
            }
            v607 = new Object[3];
            v607[0] = arg0[0];
            v612 = Long.valueOf();
            v607[1] = v612;
            v613 = Long.valueOf();
            v607[2] = v613;
            v617 = InternalUtil.invokeSpread();
            v693 = v617.intValue();
            if (((int)(NativeSupport.raw(74652, v687))) == 0) {
                v620 = Object.lookup();
                return null;
                v622 = new Class[3];
                v622[0] = MethodHandles.Lookup.class;
                v622[1] = String.class;
                v622[2] = MethodType.class;
                v629 = MethodType.methodType();
                return null;
                v698 = v620.findStatic();
                v637 = new Class[3];
                v637[0] = Object.class;
                v637[1] = Long.TYPE;
                v637[2] = Long.TYPE;
                v646 = MethodType.methodType();
                v648 = new Object[3];
                v648[0] = v620;
                v648[1] = "\u00ea";
                v648[2] = v646;
                v687 = InternalUtil.invokeMethodHandle();
                v687 = InternalUtil.spreadOf();
                v652 = NewGlobalRef(v687);
                v687 = sub_46EF4360ED20(a1, 74652, v652);
            }
            v654 = new Object[3];
            v654[0] = arg0[2];
            v659 = Long.valueOf();
            v654[1] = v659;
            v660 = Long.valueOf();
            v654[2] = v660;
            v664 = InternalUtil.invokeSpread();
            v694 = v664.intValue();
            v694 = 1;
            v693 = (v694 + v693) + 1;
        } else {
            if (((int)(NativeSupport.raw(74653, v687))) == 0) {
                v524 = Object.lookup();
                return null;
                v526 = new Class[3];
                v526[0] = MethodHandles.Lookup.class;
                v526[1] = String.class;
                v526[2] = MethodType.class;
                v533 = MethodType.methodType();
                return null;
                v524.findStatic();
                v541 = new Class[3];
                v541[0] = Object.class;
                v541[1] = Long.TYPE;
                v541[2] = Long.TYPE;
                v550 = MethodType.methodType();
                v552 = new Object[3];
                v552[0] = v524;
                v552[1] = "\u00ea";
                v552[2] = v550;
                v687 = InternalUtil.invokeMethodHandle();
                v687 = InternalUtil.spreadOf();
                v558 = NewGlobalRef(v687);
                v687 = sub_46EF4360ED20(a1, 74653, v558);
            }
            v560 = new Object[3];
            v560[0] = v693;
            v565 = Long.valueOf();
            v560[1] = v565;
            v566 = Long.valueOf();
            v560[2] = v566;
            v570 = InternalUtil.invokeSpread();
            v693 = v570.intValue();
        }
        if (0x41DD5CB4DC69DC7C != 0) {
            super.<init>(v691);
            return null;
        }
        // label LABEL_86:
    }

    // native EA: 0x46ef3bf78bc0  (([Ljava/lang/Object;)La/wq;)
    // lift confidence: low
    private static wq X(Object[] arg0) {
            byte v10;
            long v13;
            byte v16;
            long v22;
            long v23;
            long v26;
            long v31;
            long v32;
            long v36;
            int v38;
            long v40;
            long v45;
            long v46;
            long v50;
            int v52;
            long v54;
            long v60;
            long v61;
            long v65;
            int v67;
            long v73;
            long v75;
            long v78;
            long v83;
            long v92;
            long v95;
            long v103;
            long v105;
            long v111;
            long v114;
            long v117;
            long v122;
            long v128;
            long v131;
            long v140;
            long v142;
            long v146;
            long v149;
            long v152;
            long v157;
            long v163;
            long v166;
            long v175;
            long v177;
            long v181;
            long v188;
            long v190;
            long v191;
            long v196;
            long v197;
            long v198;

        v196 = 1;
        if (arg0 == 0) {
            // goto LABEL_60;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_61;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // goto LABEL_64;
        }
        if (arg0[1] == 0) {
            // label LABEL_60:
            // goto LABEL_61;
        }
        v13 = arg0[1].longValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v16 = arg0[0] instanceof wq;
        if (v16 == 0) {
            // label LABEL_64:
            // label LABEL_61:
            return null;
        }
        v22 = new wq();
        if (v22 != 0) {
            v23 = v13 ^ Me.a;
            if (((int)(NativeSupport.raw(74634, v188))) == 0) {
                v73 = Object.lookup();
                return null;
                v75 = new Class[3];
                v78 = env;
                NativeSupport.raw(a1, v75, 0, MethodHandles.Lookup.class);
                v75[1] = String.class;
                v75[2] = MethodType.class;
                v83 = MethodType.methodType();
                v73.findStatic();
                v92 = new Class[3];
                v95 = env;
                NativeSupport.raw(a1, v92, 0, Object.class);
                v92[1] = Long.TYPE;
                v92[2] = Long.TYPE;
                v103 = MethodType.methodType();
                v105 = new Object[3];
                v105[0] = v73;
                v105[1] = "\u00ea";
                v105[2] = v103;
                v188 = InternalUtil.invokeMethodHandle();
                v188 = InternalUtil.spreadOf();
                v111 = NewGlobalRef(v188);
                v188 = sub_46EF4360ED20(a1, 74634, v111);
            }
            v26 = new Object[3];
            v26[0] = arg0[0];
            v31 = Long.valueOf();
            v26[1] = v31;
            v32 = Long.valueOf();
            v26[2] = v32;
            v36 = InternalUtil.invokeSpread();
            v38 = v36.intValue();
            v196 = NativeSupport.raw(a1, v38);
            if (((int)(NativeSupport.raw(74636, v188))) == 0) {
                v191 = Object.lookup();
                return null;
                v114 = new Class[3];
                v117 = env;
                NativeSupport.raw(a1, v114, 0, MethodHandles.Lookup.class);
                v114[1] = String.class;
                v114[2] = MethodType.class;
                v122 = MethodType.methodType();
                return null;
                v190 = v191.findStatic();
                v128 = new Class[3];
                v131 = env;
                NativeSupport.raw(a1, v128, 0, Object.class);
                v128[1] = Long.TYPE;
                v128[2] = Long.TYPE;
                v140 = MethodType.methodType();
                v142 = new Object[3];
                v142[0] = v191;
                v142[1] = "\u00ea";
                v142[2] = v140;
                v188 = InternalUtil.invokeMethodHandle();
                v188 = InternalUtil.spreadOf();
                v146 = NewGlobalRef(v188);
                v188 = sub_46EF4360ED20(a1, 74636, v146);
            }
            v40 = new Object[3];
            v40[0] = arg0[0];
            v45 = Long.valueOf();
            v40[1] = v45;
            v46 = Long.valueOf();
            v40[2] = v46;
            v50 = InternalUtil.invokeSpread();
            v52 = v50.intValue();
            v197 = NativeSupport.raw(a1, v52);
            if (((int)(NativeSupport.raw(74637, v188))) == 0) {
                v191 = Object.lookup();
                return null;
                v149 = new Class[3];
                v152 = env;
                NativeSupport.raw(a1, v149, 0, MethodHandles.Lookup.class);
                v149[1] = String.class;
                v149[2] = MethodType.class;
                v157 = MethodType.methodType();
                return null;
                v190 = v191.findStatic();
                v163 = new Class[3];
                v166 = env;
                NativeSupport.raw(a1, v163, 0, Object.class);
                v163[1] = Long.TYPE;
                v163[2] = Long.TYPE;
                v175 = MethodType.methodType();
                v177 = new Object[3];
                v177[0] = v191;
                v177[1] = "\u00ea";
                v177[2] = v175;
                v188 = InternalUtil.invokeMethodHandle();
                v188 = InternalUtil.spreadOf();
                v181 = NewGlobalRef(v188);
                v188 = sub_46EF4360ED20(a1, 74637, v181);
            }
            v54 = new Object[3];
            v54[0] = arg0[0];
            v60 = Long.valueOf();
            v54[1] = v60;
            v61 = Long.valueOf();
            v54[2] = v61;
            v65 = InternalUtil.invokeSpread();
            v67 = v65.intValue();
            v198 = NativeSupport.raw(a1, v67);
            super.<init>(v196);
        }
    }

    // native EA: 0x46ef3bf7abf0  (([Ljava/lang/Object;)La/wq;)
    // lift confidence: low
    private static wq T(Object[] arg0) {
            byte v12;
            long v15;
            long v21;
            long v22;
            long v23;
            long v25;
            long v29;
            long v34;
            long v35;
            long v39;
            long v41;
            long v43;
            long v48;
            long v53;
            long v54;
            long v58;
            long v60;
            long v62;
            long v67;
            long v72;
            long v73;
            long v77;
            long v83;
            long v85;
            long v87;
            long v89;
            long v95;
            long v103;
            long v115;
            long v117;
            long v123;
            long v124;
            long v126;
            long v128;
            long v130;
            long v133;
            long v138;
            long v148;
            long v150;
            long v154;
            long v163;
            long v165;
            long v169;
            long v170;
            long v172;
            long v174;
            long v176;
            long v182;
            long v190;
            long v201;
            long v203;
            long v207;
            long v214;
            long v217;
            long v221;
            long v222;
            long v223;
            long v224;
            long v227;
            long v228;
            long v229;
            long v230;
            long v231;

        if (arg0 == 0) {
            // label LABEL_73:
            // goto LABEL_74;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_74;
        }
        if ((arg0[1] instanceof sG) == 0) {
            // label LABEL_78:
            // label LABEL_74:
            // goto LABEL_75;
        }
        v227 = 0;
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v12 = arg0[0] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_78;
        }
        if (arg0[0] == 0) {
            // goto LABEL_73;
        }
        v15 = arg0[0].longValue();
        v21 = new wq();
        if (v21 != 0) {
            if (((int)(NativeSupport.raw(74639, v223))) != 0) {
            } else {
                __rdtsc();
                v83 = NativeSupport.newString(&120);
                v223 = v83.intern();
                v85 = NewGlobalRef(v223);
                v22 = sub_46EF4360ED20(a1, 74639, v85);
            }
            v23 = v15 ^ Me.a;
            v229 = 0;
            if (((int)(NativeSupport.raw(74641, v214))) == 0) {
                v87 = Object.lookup();
                return null;
                v89 = new Class[3];
                v89[0] = MethodHandles.Lookup.class;
                v89[1] = String.class;
                v89[2] = MethodType.class;
                v95 = MethodType.methodType();
                return null;
                v217 = v87.findStatic();
                v103 = new Class[5];
                v103[0] = Object.class;
                v103[1] = Object.class;
                v103[2] = Integer.TYPE;
                v103[3] = Long.TYPE;
                v103[4] = Long.TYPE;
                v115 = MethodType.methodType();
                v117 = new Object[3];
                v117[0] = v87;
                v117[1] = "\u00ea";
                v117[2] = v115;
                v214 = InternalUtil.invokeMethodHandle();
                v214 = InternalUtil.spreadOf();
                v123 = NewGlobalRef(v214);
                v214 = sub_46EF4360ED20(a1, 74641, v123);
            }
            v25 = new Object[5];
            v25[0] = arg0[1];
            v25[1] = v22;
            v29 = Integer.valueOf();
            v25[2] = v29;
            v34 = Long.valueOf();
            v25[3] = v34;
            v35 = Long.valueOf();
            v25[4] = v35;
            v39 = InternalUtil.invokeSpread();
            v227 = v39.intValue();
            if (((int)(NativeSupport.raw(74643, v222))) != 0) {
            } else {
                __rdtsc();
                v124 = NativeSupport.newString(&121);
                v222 = v124.intern();
                v126 = NewGlobalRef(v222);
                v41 = sub_46EF4360ED20(a1, 74643, v126);
            }
            v230 = 0;
            if (((int)(NativeSupport.raw(74644, v214))) == 0) {
                v128 = Object.lookup();
                return null;
                v130 = new Class[3];
                v133 = env;
                NativeSupport.raw(a1, v130, 0, MethodHandles.Lookup.class);
                v130[1] = String.class;
                v130[2] = MethodType.class;
                v138 = MethodType.methodType();
                v217 = v128.findStatic();
                v148 = env;
                v224 = NativeSupport.raw(a1, Integer.class);
                v150 = new Class[5];
                v150[0] = Object.class;
                v150[1] = Object.class;
                v154 = env;
                NativeSupport.raw(a1, v150, 2, Integer.TYPE);
                v150[3] = Long.TYPE;
                v150[4] = Long.TYPE;
                v163 = MethodType.methodType();
                v165 = new Object[3];
                v165[0] = v128;
                v165[1] = "\u00ea";
                v165[2] = v163;
                v214 = InternalUtil.invokeMethodHandle();
                v214 = InternalUtil.spreadOf();
                v169 = NewGlobalRef(v214);
                v214 = sub_46EF4360ED20(a1, 74644, v169);
            }
            v43 = new Object[5];
            v43[0] = arg0[1];
            v43[1] = v41;
            v48 = Integer.valueOf();
            v43[2] = v48;
            v53 = Long.valueOf();
            v43[3] = v53;
            v54 = Long.valueOf();
            v43[4] = v54;
            v58 = InternalUtil.invokeSpread();
            v228 = v58.intValue();
            if (((int)(NativeSupport.raw(74646, v221))) != 0) {
            } else {
                __rdtsc();
                v170 = NativeSupport.newString(&122);
                v221 = v170.intern();
                v172 = NewGlobalRef(v221);
                v60 = sub_46EF4360ED20(a1, 74646, v172);
            }
            v231 = 0;
            if (((int)(NativeSupport.raw(74647, v214))) == 0) {
                v174 = Object.lookup();
                return null;
                v176 = new Class[3];
                v176[0] = MethodHandles.Lookup.class;
                v176[1] = String.class;
                v176[2] = MethodType.class;
                v182 = MethodType.methodType();
                return null;
                v217 = v174.findStatic();
                v190 = new Class[5];
                v190[0] = Object.class;
                v190[1] = Object.class;
                v190[2] = Integer.TYPE;
                v190[3] = Long.TYPE;
                v190[4] = Long.TYPE;
                v201 = MethodType.methodType();
                v203 = new Object[3];
                v203[0] = v174;
                v203[1] = "\u00ea";
                v203[2] = v201;
                v214 = InternalUtil.invokeMethodHandle();
                v214 = InternalUtil.spreadOf();
                v207 = NewGlobalRef(v214);
                v214 = sub_46EF4360ED20(a1, 74647, v207);
            }
            v62 = new Object[5];
            v62[0] = arg0[1];
            v62[1] = v60;
            v67 = Integer.valueOf();
            v62[2] = v67;
            v72 = Long.valueOf();
            v62[3] = v72;
            v73 = Long.valueOf();
            v62[4] = v73;
            v77 = InternalUtil.invokeSpread();
            v229 = v77.intValue();
            if (v21 != 0) {
                super.<init>(v227);
                return null;
            }
            // label LABEL_75:
        }
    }

    public static void J(String arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static String i() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3bf7d230  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3bf7d240  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3bf7d9d0  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x2F7B;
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
        if (Me.class == 0) {
            // goto LABEL_186;
        }
        if (Me.c == 0) {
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
        if (Me.c == 0) {
            // goto LABEL_183;
        }
        v129 = Me.c.get(v9);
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
        if (Me.class == 0) {
            // goto LABEL_23;
        }
        if (Me.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (Me.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, Me.class, Me.d);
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
        if (((int)(NativeSupport.raw(74654, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 74654, v84);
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
        if (((int)(NativeSupport.raw(74655, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 74655, v108);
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
                    v129 = NativeSupport.raw(a1, Me.class, Me.d);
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
                                    if (Me.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= Me.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(74659, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 74659, v112);
                                    }
                                    if (Me.b[0] == 0) {
                                        break;
                                    }
                                    v129 = Me.b[0].getBytes(v106);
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
                                    v129 = Me.a(v129);
                                    if (Me.c == 0) {
                                        break;
                                    }
                                    v129 = Me.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(74656, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x65004D002F0061);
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
                v30 = sub_46EF4360ED20(a1, 74656, v58);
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

    // native EA: 0x46ef3bf7f6d0  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef3bf7f7a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = Me.a(v67);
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

    // native EA: 0x46ef3bf802e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Me.class == 0) {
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
        if (Me.class == 0) {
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
        if (((int)(NativeSupport.raw(74657, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 74657, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(74658, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 74658, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(74660, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 74660, v82);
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
            super.<init>(v89, Me.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3bf81490  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x405;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (Me.f == 0) {
            // goto LABEL_206;
        }
        v158 = Me.f.get(v9);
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
        if (Me.e == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= Me.e.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(Me.e, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(Me.e, v40, 2);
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
        if (Me.g == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = Me.g.get(v158);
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
            if (((int)(NativeSupport.raw(74661, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 74661, v119);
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
            if (((int)(NativeSupport.raw(74662, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 74662, v125);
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
                        if (((int)(NativeSupport.raw(74666, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x65004D002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 74666, v155);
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
            if (Me.class == 0) {
                // goto LABEL_185;
            }
            if (Me.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (Me.g == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, Me.class, Me.g);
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
        if (Me.f == 0) {
            // goto LABEL_206;
        }
        v158 = Me.f.putIfAbsent(v9);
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

    // native EA: 0x46ef3bf83770  ((IJIIJ)I)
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

    // native EA: 0x46ef3bf83840  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = Me.b(v73);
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

    // native EA: 0x46ef3bf84440  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Me.class == 0) {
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
        if (((int)(NativeSupport.raw(74663, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 74663, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(74664, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 74664, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(74665, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 74665, v86);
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

    // native EA: 0x46ef3bf856b0  ((JJ)I)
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
        if (Me.class == 0) {
            // goto LABEL_138;
        }
        if (Me.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Me.j == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Me.j.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Me.j[0] != 0) {
            // goto LABEL_7;
        }
        if (Me.class == 0) {
            // goto LABEL_138;
        }
        if (Me.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Me.i == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Me.i.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Me.i[0] != 0) && ((Me.i[0] instanceof String) != 0)) {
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
                    v62 = ((-17) + ((v5 >> 35) & 0x7F)) + ((((-17) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Me.i[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Me.i[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Me.i[0].toCharArray();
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
                        if (Me.class == 0) {
                            break;
                        }
                        if (Me.j == 0) {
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
                        if (Me.j == 0) {
                            // goto LABEL_135;
                        }
                        Me.j[(int)v6] = v50;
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

    // native EA: 0x46ef3bf86570  (()V)
    // lift confidence: low
    private static void a() {
            long v42;
            long v44;
            long v53;
            long v55;
            long v57;
            long v59;
            long v61;
            long v63;
            long v64;
            long v66;
            long v67;
            long v69;
            long v70;
            long v72;
            long v73;
            long v75;
            long v76;
            long v78;
            long v79;
            long v81;
            long v82;
            long v84;
            long v85;
            long v87;
            long v88;
            long v90;
            long v91;
            long v93;
            long v94;
            long v96;
            long v97;
            long v99;
            long v100;
            long v102;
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
            long v255;
            long v256;
            long v257;
            long v258;
            long v259;
            long v260;
            long v261;
            long v262;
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
            Object[] v359 = new Object[3];
            Object[] v361 = new Object[4];
            Object[] v364 = new Object[3];
            Object[] v366 = new Object[3];
            Object[] v368 = new Object[3];
            Object[] v370 = new Object[4];
            Object[] v372 = new Object[4];
            Object[] v374 = new Object[5];
            Object[] v377 = new Object[5];
            Object[] v380 = new Object[5];
            Object[] v383 = new Object[4];
            Object[] v385 = new Object[6];
            Object[] v387 = new Object[6];
            Object[] v389 = new Object[8];
            Object[] v402 = new Object[8];
            Object[] v405 = new Object[8];
            Object[] v408 = new Object[8];
            Object[] v411 = new Object[8];
            Object[] v414 = new Object[8];
            Object[] v417 = new Object[8];
            Object[] v420 = new Object[8];
            Object[] v423 = new Object[8];
            Object[] v426 = new Object[8];
            Object[] v429 = new Object[4];
            Object[] v430 = new Object[4];
            Object[] v431 = new Object[6];
            Object[] v432 = new Object[6];
            Object[] v433 = new Object[6];
            Object[] v434 = new Object[6];
            Object[] v435 = new Object[6];
            Object[] v436 = new Object[6];
            Object[] v437 = new Object[6];
            Object[] v438 = new Object[6];
            Object[] v439 = new Object[6];
            Object[] v440 = new Object[6];
            Object[] v441 = new Object[11];

        if (((int)(NativeSupport.raw(74667, v289))) != 0) {
            if (Me.i != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v57 = NativeSupport.newString(&0x210021004D0054);
            v289 = v57.intern();
            v59 = NewGlobalRef(v289);
            v289 = sub_46EF4360ED20(env, 74667, v59);
            if (Me.i != 0) {
                // label LABEL_7:
                Me.i[0] = v289;
                Me.i[1] = Integer.TYPE;
                if (((int)(NativeSupport.raw(74668, v288))) != 0) {
                    if (Me.j != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v61 = NativeSupport.newString(stack);
                    v288 = v61.intern();
                    v63 = NewGlobalRef(v288);
                    v288 = sub_46EF4360ED20(env, 74668, v63);
                    if (Me.j != 0) {
                        // label LABEL_17:
                        Me.j[1] = v288;
                        if (((int)(NativeSupport.raw(74669, v287))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v64 = NativeSupport.newString(&0x1C001D00570048);
                            v287 = v64.intern();
                            v66 = NewGlobalRef(v287);
                            v287 = sub_46EF4360ED20(env, 74669, v66);
                        }
                        Me.i[2] = v287;
                        if (((int)(NativeSupport.raw(74670, v286))) != 0) {
                        } else {
                            __rdtsc();
                            v67 = NativeSupport.newString(&0x32004A003A001A);
                            v286 = v67.intern();
                            v69 = NewGlobalRef(v286);
                            v286 = sub_46EF4360ED20(env, 74670, v69);
                        }
                        Me.i[3] = v286;
                        if (((int)(NativeSupport.raw(74671, v285))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v70 = NativeSupport.newString(stack);
                            v285 = v70.intern();
                            v72 = NewGlobalRef(v285);
                            v285 = sub_46EF4360ED20(env, 74671, v72);
                        }
                        Me.i[4] = v285;
                        if (((int)(NativeSupport.raw(74672, v284))) != 0) {
                        } else {
                            __rdtsc();
                            v73 = NativeSupport.newString(&0x6C001E004B007C);
                            v284 = v73.intern();
                            v75 = NewGlobalRef(v284);
                            v284 = sub_46EF4360ED20(env, 74672, v75);
                        }
                        Me.i[5] = v284;
                        if (((int)(NativeSupport.raw(74673, v283))) != 0) {
                        } else {
                            __rdtsc();
                            v76 = NativeSupport.newString(&0x36006B00790076);
                            v283 = v76.intern();
                            v78 = NewGlobalRef(v283);
                            v283 = sub_46EF4360ED20(env, 74673, v78);
                        }
                        Me.i[6] = v283;
                        if (((int)(NativeSupport.raw(74674, v282))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v79 = NativeSupport.newString(&0x290041001C0043);
                            v282 = v79.intern();
                            v81 = NewGlobalRef(v282);
                            v282 = sub_46EF4360ED20(env, 74674, v81);
                        }
                        Me.i[7] = v282;
                        if (((int)(NativeSupport.raw(74675, v281))) != 0) {
                        } else {
                            __rdtsc();
                            v82 = NativeSupport.newString(&0x36007B00230057);
                            v281 = v82.intern();
                            v84 = NewGlobalRef(v281);
                            v281 = sub_46EF4360ED20(env, 74675, v84);
                        }
                        Me.i[8] = v281;
                        if (((int)(NativeSupport.raw(74676, v280))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v85 = NativeSupport.newString(&0x9002A007F005E);
                            v280 = v85.intern();
                            v87 = NewGlobalRef(v280);
                            v280 = sub_46EF4360ED20(env, 74676, v87);
                        }
                        Me.i[9] = v280;
                        if (((int)(NativeSupport.raw(74677, v279))) != 0) {
                        } else {
                            __rdtsc();
                            v88 = NativeSupport.newString(&0x690012000E007A);
                            v279 = v88.intern();
                            v90 = NewGlobalRef(v279);
                            v279 = sub_46EF4360ED20(env, 74677, v90);
                        }
                        Me.i[10] = v279;
                        Me.i[11] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(74678, v278))) != 0) {
                            if (Me.j != 0) {
                                // label LABEL_54:
                                Me.j[11] = v278;
                                if (((int)(NativeSupport.raw(74679, v277))) != 0) {
                                } else {
                                    __rdtsc();
                                    v94 = NativeSupport.newString(&3670036);
                                    v277 = v94.intern();
                                    v96 = NewGlobalRef(v277);
                                    v277 = sub_46EF4360ED20(env, 74679, v96);
                                }
                                Me.i[12] = v277;
                                if (((int)(NativeSupport.raw(74680, v276))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v97 = NativeSupport.newString(stack);
                                    v276 = v97.intern();
                                    v99 = NewGlobalRef(v276);
                                    v276 = sub_46EF4360ED20(env, 74680, v99);
                                }
                                Me.i[13] = v276;
                                if (((int)(NativeSupport.raw(74681, v275))) != 0) {
                                } else {
                                    __rdtsc();
                                    v100 = NativeSupport.newString(&0x140036007F0008);
                                    v275 = v100.intern();
                                    v102 = NewGlobalRef(v275);
                                    v275 = sub_46EF4360ED20(env, 74681, v102);
                                }
                                Me.i[14] = v275;
                                Me.i[15] = Long.TYPE;
                                if (((int)(NativeSupport.raw(74682, v274))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v42 = NativeSupport.newString(stack);
                                    v274 = v42.intern();
                                    v44 = NewGlobalRef(v274);
                                    v274 = sub_46EF4360ED20(env, 74682, v44);
                                }
                                if (Me.j != 0) {
                                    Me.j[15] = v274;
                                    Me.i[16] = Void.TYPE;
                                    if (((int)(NativeSupport.raw(74683, v273))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v53 = NativeSupport.newString(stack);
                                        v273 = v53.intern();
                                        v55 = NewGlobalRef(v273);
                                        v273 = sub_46EF4360ED20(env, 74683, v55);
                                    }
                                    if (Me.j != 0) {
                                        Me.j[16] = v273;
                                        if (((int)(NativeSupport.raw(74684, v272))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v103 = NativeSupport.newString(stack);
                                            v272 = v103.intern();
                                            v105 = NewGlobalRef(v272);
                                            v272 = sub_46EF4360ED20(env, 74684, v105);
                                        }
                                        Me.i[17] = v272;
                                        if (((int)(NativeSupport.raw(74685, v271))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v107 = NativeSupport.newString(&0x5F004700420054);
                                            v271 = v107.intern();
                                            v109 = NewGlobalRef(v271);
                                            v271 = sub_46EF4360ED20(env, 74685, v109);
                                        }
                                        Me.i[18] = v271;
                                        if (((int)(NativeSupport.raw(74686, v270))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v111 = NativeSupport.newString(&0x33007E00120057);
                                            v270 = v111.intern();
                                            v113 = NewGlobalRef(v270);
                                            v270 = sub_46EF4360ED20(env, 74686, v113);
                                        }
                                        Me.i[19] = v270;
                                        if (((int)(NativeSupport.raw(74688, v269))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v115 = NativeSupport.newString(&0x4D007500100018);
                                            v269 = v115.intern();
                                            v117 = NewGlobalRef(v269);
                                            v269 = sub_46EF4360ED20(env, 74688, v117);
                                        }
                                        Me.i[20] = v269;
                                        if (((int)(NativeSupport.raw(74689, v268))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v119 = NativeSupport.newString(stack);
                                            v268 = v119.intern();
                                            v121 = NewGlobalRef(v268);
                                            v268 = sub_46EF4360ED20(env, 74689, v121);
                                        }
                                        Me.i[21] = v268;
                                        if (((int)(NativeSupport.raw(74690, v267))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v123 = NativeSupport.newString(stack);
                                            v267 = v123.intern();
                                            v125 = NewGlobalRef(v267);
                                            v267 = sub_46EF4360ED20(env, 74690, v125);
                                        }
                                        Me.i[22] = v267;
                                        if (((int)(NativeSupport.raw(74692, v266))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v127 = NativeSupport.newString(stack);
                                            v266 = v127.intern();
                                            v129 = NewGlobalRef(v266);
                                            v266 = sub_46EF4360ED20(env, 74692, v129);
                                        }
                                        Me.i[23] = v266;
                                        if (((int)(NativeSupport.raw(74693, v265))) != 0) {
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
                                            v131 = NativeSupport.newString(stack);
                                            v265 = v131.intern();
                                            v133 = NewGlobalRef(v265);
                                            v265 = sub_46EF4360ED20(env, 74693, v133);
                                        }
                                        Me.i[24] = v265;
                                        if (((int)(NativeSupport.raw(74694, v264))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v135 = NativeSupport.newString(stack);
                                            v264 = v135.intern();
                                            v137 = NewGlobalRef(v264);
                                            v264 = sub_46EF4360ED20(env, 74694, v137);
                                        }
                                        Me.i[25] = v264;
                                        if (((int)(NativeSupport.raw(74695, v263))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v139 = NativeSupport.newString(stack);
                                            v263 = v139.intern();
                                            v141 = NewGlobalRef(v263);
                                            v263 = sub_46EF4360ED20(env, 74695, v141);
                                        }
                                        Me.i[26] = v263;
                                        if (((int)(NativeSupport.raw(74696, v262))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v143 = NativeSupport.newString(stack);
                                            v262 = v143.intern();
                                            v145 = NewGlobalRef(v262);
                                            v262 = sub_46EF4360ED20(env, 74696, v145);
                                        }
                                        Me.i[27] = v262;
                                        if (((int)(NativeSupport.raw(74697, v261))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v147 = NativeSupport.newString(stack);
                                            v261 = v147.intern();
                                            v149 = NewGlobalRef(v261);
                                            v261 = sub_46EF4360ED20(env, 74697, v149);
                                        }
                                        Me.i[28] = v261;
                                        if (((int)(NativeSupport.raw(74698, v260))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v151 = NativeSupport.newString(stack);
                                            v260 = v151.intern();
                                            v153 = NewGlobalRef(v260);
                                            v260 = sub_46EF4360ED20(env, 74698, v153);
                                        }
                                        Me.i[29] = v260;
                                        if (((int)(NativeSupport.raw(74699, v259))) != 0) {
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
                                            v259 = v155.intern();
                                            v157 = NewGlobalRef(v259);
                                            v259 = sub_46EF4360ED20(env, 74699, v157);
                                        }
                                        Me.i[30] = v259;
                                        if (((int)(NativeSupport.raw(74700, v258))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v159 = NativeSupport.newString(stack);
                                            v258 = v159.intern();
                                            v161 = NewGlobalRef(v258);
                                            v258 = sub_46EF4360ED20(env, 74700, v161);
                                        }
                                        Me.i[31] = v258;
                                        if (((int)(NativeSupport.raw(74701, v257))) != 0) {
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
                                            v163 = NativeSupport.newString(stack);
                                            v257 = v163.intern();
                                            v165 = NewGlobalRef(v257);
                                            v257 = sub_46EF4360ED20(env, 74701, v165);
                                        }
                                        Me.i[32] = v257;
                                        if (((int)(NativeSupport.raw(74702, v256))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v167 = NativeSupport.newString(stack);
                                            v256 = v167.intern();
                                            v169 = NewGlobalRef(v256);
                                            v256 = sub_46EF4360ED20(env, 74702, v169);
                                        }
                                        Me.i[33] = v256;
                                        if (((int)(NativeSupport.raw(74704, v255))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v171 = NativeSupport.newString(stack);
                                            v255 = v171.intern();
                                            v173 = NewGlobalRef(v255);
                                            v255 = sub_46EF4360ED20(env, 74704, v173);
                                        }
                                        Me.i[34] = v255;
                                        if (((int)(NativeSupport.raw(74705, v254))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v175 = NativeSupport.newString(stack);
                                            v254 = v175.intern();
                                            v177 = NewGlobalRef(v254);
                                            v254 = sub_46EF4360ED20(env, 74705, v177);
                                        }
                                        Me.i[35] = v254;
                                        if (((int)(NativeSupport.raw(74707, v253))) != 0) {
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
                                            v179 = NativeSupport.newString(stack);
                                            v253 = v179.intern();
                                            v181 = NewGlobalRef(v253);
                                            v253 = sub_46EF4360ED20(env, 74707, v181);
                                        }
                                        Me.i[36] = v253;
                                        if (((int)(NativeSupport.raw(74709, v252))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v183 = NativeSupport.newString(stack);
                                            v252 = v183.intern();
                                            v185 = NewGlobalRef(v252);
                                            v252 = sub_46EF4360ED20(env, 74709, v185);
                                        }
                                        Me.i[37] = v252;
                                        if (((int)(NativeSupport.raw(74710, v251))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v187 = NativeSupport.newString(stack);
                                            v251 = v187.intern();
                                            v189 = NewGlobalRef(v251);
                                            v251 = sub_46EF4360ED20(env, 74710, v189);
                                        }
                                        Me.i[38] = v251;
                                        if (((int)(NativeSupport.raw(74712, v250))) != 0) {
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
                                            v250 = v191.intern();
                                            v193 = NewGlobalRef(v250);
                                            v250 = sub_46EF4360ED20(env, 74712, v193);
                                        }
                                        Me.i[39] = v250;
                                        if (((int)(NativeSupport.raw(74713, v249))) != 0) {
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
                                            v249 = v195.intern();
                                            v197 = NewGlobalRef(v249);
                                            v249 = sub_46EF4360ED20(env, 74713, v197);
                                        }
                                        Me.i[40] = v249;
                                        if (((int)(NativeSupport.raw(74714, v248))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v199 = NativeSupport.newString(stack);
                                            v248 = v199.intern();
                                            v201 = NewGlobalRef(v248);
                                            v248 = sub_46EF4360ED20(env, 74714, v201);
                                        }
                                        Me.i[41] = v248;
                                        if (((int)(NativeSupport.raw(74715, v247))) != 0) {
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
                                            v203 = NativeSupport.newString(stack);
                                            v247 = v203.intern();
                                            v205 = NewGlobalRef(v247);
                                            v247 = sub_46EF4360ED20(env, 74715, v205);
                                        }
                                        Me.i[42] = v247;
                                        if (((int)(NativeSupport.raw(74716, v246))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v207 = NativeSupport.newString(stack);
                                            v246 = v207.intern();
                                            v209 = NewGlobalRef(v246);
                                            v246 = sub_46EF4360ED20(env, 74716, v209);
                                        }
                                        Me.i[43] = v246;
                                        if (((int)(NativeSupport.raw(74717, v245))) != 0) {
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
                                            v245 = v211.intern();
                                            v213 = NewGlobalRef(v245);
                                            v245 = sub_46EF4360ED20(env, 74717, v213);
                                        }
                                        Me.i[44] = v245;
                                        if (((int)(NativeSupport.raw(74718, v244))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v215 = NativeSupport.newString(stack);
                                            v244 = v215.intern();
                                            v217 = NewGlobalRef(v244);
                                            v244 = sub_46EF4360ED20(env, 74718, v217);
                                        }
                                        Me.i[45] = v244;
                                        if (((int)(NativeSupport.raw(74719, v243))) != 0) {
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
                                            v219 = NativeSupport.newString(stack);
                                            v243 = v219.intern();
                                            v221 = NewGlobalRef(v243);
                                            v243 = sub_46EF4360ED20(env, 74719, v221);
                                        }
                                        Me.i[46] = v243;
                                        if (((int)(NativeSupport.raw(74720, v242))) != 0) {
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
                                            v223 = NativeSupport.newString(&0x6E0041005F0060);
                                            v242 = v223.intern();
                                            v225 = NewGlobalRef(v242);
                                            v242 = sub_46EF4360ED20(env, 74720, v225);
                                        }
                                        Me.i[47] = v242;
                                        if (((int)(NativeSupport.raw(74721, v241))) != 0) {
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
                                            v241 = v227.intern();
                                            v229 = NewGlobalRef(v241);
                                            v241 = sub_46EF4360ED20(env, 74721, v229);
                                        }
                                        Me.i[48] = v241;
                                        if (((int)(NativeSupport.raw(74722, v240))) != 0) {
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
                                            v231 = NativeSupport.newString(stack);
                                            v240 = v231.intern();
                                            v233 = NewGlobalRef(v240);
                                            v240 = sub_46EF4360ED20(env, 74722, v233);
                                        }
                                        Me.i[49] = v240;
                                        if (((int)(NativeSupport.raw(74723, v239))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v235 = NativeSupport.newString(stack);
                                            v239 = v235.intern();
                                            v237 = NewGlobalRef(v239);
                                            v239 = sub_46EF4360ED20(env, 74723, v237);
                                        }
                                        Me.i[50] = v239;
                                        return;
                                    }
        }
                                // label LABEL_163:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v91 = NativeSupport.newString(stack);
                            v278 = v91.intern();
                            v93 = NewGlobalRef(v278);
                            v278 = sub_46EF4360ED20(env, 74678, v93);
                            if (Me.j != 0) {
                                // goto LABEL_54;
                            }
                        }
                        // goto LABEL_163;
                    }
                }
                // goto LABEL_163;
            }
        }
        // goto LABEL_163;
    }

    // native EA: 0x46ef3bf8bcc0  ((JJ)Ljava/lang/Class;)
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

        v53 = Me.a(arg0);
        v54 = v53;
        if (Me.i == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Me.i.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Me.i[0] == 0) || (v15 = Me.i[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Me.i[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Me.class == 0) {
            // goto LABEL_41;
        }
        if (Me.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Me.j == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Me.class, Me.j);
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
        if (Me.class == 0) {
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
        if (Me.class == 0) {
            // goto LABEL_41;
        }
        if (Me.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Me.class, Me.i);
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

    // native EA: 0x46ef3bf8c4a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3bf8c920  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Me.class == 0) {
            // goto LABEL_4;
        }
        if (Me.a == 0) {
            // goto LABEL_4;
        }
        v30 = Me.a(arg0);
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
                if (Me.class == 0) {
                    // goto LABEL_4;
                }
                if (Me.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Me.b(v30);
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

    // native EA: 0x46ef3bf8cd00  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Me.class == 0) {
            // goto LABEL_4;
        }
        if (Me.a == 0) {
            // goto LABEL_4;
        }
        v150 = Me.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Me.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Me.i == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Me.i.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Me.i[0] != 0) {
            v16 = Me.i[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Me.j == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Me.j == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Me.j.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Me.j[0] != 0) {
                        v150 = Me.j[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Me.j[0] != 0) {
                            v150 = Me.j[0].substring(v151);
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
                            if (Me.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Me.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Me.b(v150);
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
                            if (Me.j[0] != 0) {
                                v150 = Me.j[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Me.j[0] != 0) {
                                    v150 = Me.j[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Me.j[0] != 0) {
                                        v150 = Me.j[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Me.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Me.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Me.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Me.i == 0) {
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
                                                if (Me.i == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Me.i[(int)v151] = v124;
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
                                                        if (Me.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Me.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Me.b(v150);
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
                                            if (Me.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Me.j[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(74687, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 74687, v94);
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
                                                if (((int)(NativeSupport.raw(74691, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 74691, v148);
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
                                            if (Me.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Me.j[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Me.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Me.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Me.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Me.b(&0x5D2D2A3283292);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Me.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Me.class == 0) {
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
        v108 = Me.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Me.i[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Me.i[0].getKey();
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

    // native EA: 0x46ef3bf8ece0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3bf8f460  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Me.class == 0) {
            // goto LABEL_4;
        }
        if (Me.a == 0) {
            // goto LABEL_4;
        }
        v37 = Me.a(arg0);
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
                if (Me.class == 0) {
                    // goto LABEL_4;
                }
                if (Me.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Me.b(v37);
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

    // native EA: 0x46ef3bf8f8c0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Me.class == 0) {
            // goto LABEL_4;
        }
        if (Me.a == 0) {
            // goto LABEL_4;
        }
        v315 = Me.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Me.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Me.i == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Me.i.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Me.i[0] == 0) || (v16 = Me.i[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Me.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Me.i[0] != 0) {
                v315 = Me.i[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.j == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.j.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
        if (Me.class == 0) {
            // goto LABEL_4;
        }
        if (Me.b == 0) {
            // goto LABEL_4;
        }
        v315 = Me.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
                if (Me.class == 0) {
                    // goto LABEL_4;
                }
                if (Me.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Me.b(v315);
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
        if (Me.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Me.a == 0) {
                // goto LABEL_4;
            }
            v315 = Me.a(&AbstractMap.SimpleImmutableEntry.j[0]);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(74703, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 74703, v105);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = Me.b(&0x5D2D2A3283292);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.j[0].getInterfaces();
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
                            if (Me.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Me.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Me.b(v315);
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
                        if (Me.i == 0) {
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
                        if (Me.i == 0) {
                            // goto LABEL_289;
                        }
                        Me.i[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(74706, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 74706, v172);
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
                        if (((int)(NativeSupport.raw(74708, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 74708, v197);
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
                        if (Me.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Me.i[0].getName();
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
                        if (Me.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Me.i[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.j[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.j[0][0];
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
                                if (((int)(NativeSupport.raw(74711, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 74711, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.j[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.j[0].toString();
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
                        if (Me.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Me.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Me.b(&0x5D2D2A3283292);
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
            if (Me.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.i == 0) {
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
        if (Class.i == 0) {
            // goto LABEL_289;
        }
        Class.i[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3bf92de0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 229) {
            if ((((int)v138) != 77) && (((int)v138) != 79)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 239) || (((int)v138) == 230)) {
            // label LABEL_11:
            if (Me.class == 0) {
                // goto LABEL_22;
            }
            if (Me.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (Me.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, Me.class, Me.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (Me.i == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, Me.class, Me.i);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (Me.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, Me.class, Me.a, arg4);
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
                        case 77:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 239:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 230:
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
        if (Me.class == 0) {
            // goto LABEL_22;
        }
        if (Me.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, Me.class, Me.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (Me.i == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, Me.class, Me.i);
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
        if (Me.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, Me.class, Me.a, arg4);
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
                                if (v138 == 115) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 234) {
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
        if (((int)(NativeSupport.raw(74724, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 74724, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(74725, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 74725, v110);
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
        if (((int)(NativeSupport.raw(74726, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 74726, v113);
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

    // native EA: 0x46ef3bf94c00  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Me.a(arg0);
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

    // native EA: 0x46ef3bf95280  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Me.class == 0) {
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
        if (Me.class == 0) {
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
        if (((int)(NativeSupport.raw(74727, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 74727, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(74728, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 74728, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(74730, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 74730, v79);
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
            super.<init>(v86, Me.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3bf96430  (()V)
    // lift confidence: low
    private static void _a0eed60f311e6dfd6dc7e98c9a735060() {
            long v14;
            long v23;
            long v26;
            long v32;
            long v37;
            long v38;
            long v42;
            long v46;
            long v47;
            long v51;
            long v54;
            long v58;
            long v60;
            long v62;
            long v64;
            long v67;
            long v72;
            long v79;
            long v86;
            long v89;
            long v91;
            long v92;
            long v97;
            long v98;
            long v100;
            long v101;
            long v103;
            int v105;
            long v108;
            long v116;
            long v123;
            long v124;
            long v126;
            int v128;
            int v131;
            int v133;
            int v134;
            int v138;
            long v139;
            int v143;
            long v148;
            long v149;
            long v150;
            long v152;
            long v154;
            long v156;
            long v161;
            long v162;
            int v163;
            int v166;
            long v167;
            int v170;
            int v174;
            int v175;
            long v176;
            long v178;
            int v181;
            long v182;
            int v186;
            int v187;
            long v193;
            long v200;
            long v205;
            long v206;
            long v208;
            long v212;
            long v213;
            long v214;
            long v216;
            long v220;
            long v223;
            int v224;
            int v225;
            long v232;
            long v246;
            long v251;
            long v253;
            long v254;
            long v256;
            int v257;
            long v266;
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
            long v288;
            long v289;
            long v307;
            long v310;
            long v313;
            long v316;
            long v322;
            int v323;
            long v324;
            long v326;
            long v328;
            long v330;
            long v332;
            long v334;
            long v336;
            long v338;
            int v339;
            long v349;
            int v350;
            int v356;
            int v357;
            long v358;
            long v360;
            long v362;
            long v363;
            long v365;
            long v368;
            long v370;
            long v372;
            long v374;
            long v376;
            long v378;
            long v380;
            long v382;
            long v383;
            int v391;
            int v395;
            long v401;
            long v407;
            long v409;
            long v415;
            long v425;
            long v432;
            long v434;
            long v440;
            long v442;
            long v446;
            long v450;
            long v454;
            long v459;
            long v460;
            long v462;
            long v466;
            long v467;
            long v468;
            long v470;
            long v474;
            long v478;
            int v487;
            int v497;
            long v507;
            long v513;
            long v521;
            long v524;
            long v527;
            long v530;
            long v536;
            int v537;
            long v538;
            long v540;
            long v542;
            long v544;
            long v546;
            long v548;
            long v550;
            long v552;
            long v564;
            long v567;
            long v568;
            long v569;
            long v570;
            long v571;
            long v573;
            long v575;
            long v576;
            byte v582;
            byte v583;
            byte v584;
            long v599;
            long v600;
            long v601;
            long v602;
            long v603;
            long v604;
            long v606;
            long v607;
            long v608;
            long v609;
            long v610;
            long v611;
            long v612;
            long v613;
            long v614;
            long v615;
            long v616;
            long v617;
            long v618;
            long v619;
            long v649;
            long v650;
            long v677;
            int v678;
            long v702;
            int v703;
            long v705;
            int v706;
            Object[] v707 = new Object[2];
            Object[] v709 = new Object[2];
            Object[] v711 = new Object[2];
            Object[] v713 = new Object[4];
            Object[] v715 = new Object[4];
            Object[] v717 = new Object[4];
            Object[] v718 = new Object[6];
            Object[] v719 = new Object[12];
            Object[] v722 = new Object[24];
            Object[] v725 = new Object[25];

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
            // goto LABEL_551;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Pk == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Me.class == 0) {
            // goto LABEL_4;
        }
        if (Me.a == 0) {
            // goto LABEL_4;
        }
        Me.a = odd.Pk(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = Me.a ^ 0x6EFF2EC8D604;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (Me.i == 0) {
            // goto LABEL_4;
        }
        Me.i = new Object[(int)51];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (Me.j == 0) {
            // goto LABEL_4;
        }
        Me.j = new String[(int)51];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Me.a == 0) {
            // goto LABEL_4;
        }
        Me.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(74729, v619))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x43007800460072);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v619 = v58.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v60 = NewGlobalRef(v619);
            v23 = sub_46EF4360ED20(a1, 74729, v60);
        }
        v26 = new HashMap();
        if (v26 != 0) {
            if (v26 == 0) {
                // goto LABEL_551;
            }
            super.<init>(13);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Me.class == 0) {
                // goto LABEL_4;
            }
            if (Me.d == 0) {
                // goto LABEL_4;
            }
            Me.d = v26;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(74731, v599))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v62 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v64 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v67 = env;
                NativeSupport.raw(a1, v64, 0, MethodHandles.Lookup.class);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v64[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v64[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v72 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_4;
                }
                v62.findStatic();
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
                v79 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v79[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v86 = GetStaticObjectField(Long.class);
                v79[1] = v86;
                v79[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v89 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v91 = new Object[3];
                v91[0] = v62;
                v92 = &aBxes[3];
                v91[1] = v92;
                v91[2] = v89;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v599 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v599 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v97 = NewGlobalRef(v599);
                v599 = sub_46EF4360ED20(a1, 74731, v97);
            }
            v32 = new Object[3];
            v32[0] = v23;
            v37 = Long.valueOf();
            v32[1] = v37;
            v38 = Long.valueOf();
            v32[2] = v38;
            InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(74732, v618))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v98 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v618 = v98.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v100 = NewGlobalRef(v618);
                v42 = sub_46EF4360ED20(a1, 74732, v100);
            }
            v46 = Cipher.getInstance(v42);
            if (((int)(NativeSupport.raw(74733, v617))) != 0) {
            } else {
                __rdtsc();
                v101 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v617 = v101.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v103 = NewGlobalRef(v617);
                v47 = sub_46EF4360ED20(a1, 74733, v103);
            }
            v51 = new byte[8];
            if (v51 != 0) {
                v600 = HIBYTE(Me.a);
                v603 = SHIBYTE(Me.a);
                v564 = (int)(SHIBYTE(Me.a));
                if ((((int)0) >= v51.length) || (((int)0) < 0)) {
                    // label LABEL_554:
                    // label LABEL_552:
                    // goto LABEL_4;
                }
                NativeSupport.setByteArrayRegion(v51, (int)0, 1, v564);
                while (1) {
                    v108 = ((long)(v14 << 8)) >> 56;
                    v564 = (int)(((int)(v108 >>> 32)) >>> 32);
                    v564 = (byte)v108;
                    if (v51 == 0) {
                        break;
                    }
                    if ((((int)1) >= v51.length) || (((int)1) < 0)) {
                        // goto LABEL_554;
                    }
                    NativeSupport.setByteArrayRegion(v51, (int)1, 1, v564);
                    if (0 >= 0xFF) {
                        v705 = Cipher.getInstance(v42);
                        v706 = SecretKeyFactory.getInstance(v47);
                        SecretKeyFactory.getInstance(v47) = v706;
                    } else {
                        v105 = 0 + 1;
                    }
                    v54 = 8 + 8;
                    if (8 == 56) {
                        if (v51 == 0) {
                            break;
                        }
                        super.<init>(v51);
                        if ((SecretKeyFactory.getInstance(v47)) == 0) {
                            break;
                        }
                        v116 = new IvParameterSpec();
                        if (v116 != 0) {
                            if (v116 == 0) {
                                break;
                            }
                            super.<init>(new byte[8]);
                            if (v705 == 0) {
                                break;
                            }
                            v705.init(2, SecretKeyFactory.getInstance(v47).generateSecret(v51), v116);
                            v567 = new String[(int)6];
                            if (((int)(NativeSupport.raw(74734, v616))) != 0) {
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
                                v124 = NativeSupport.newString(stack);
                                if (self.intern == 0) {
                                    // goto LABEL_4;
                                }
                                v616 = v124.intern();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v126 = NewGlobalRef(v616);
                                v123 = sub_46EF4360ED20(a1, 74734, v126);
                            }
                            v128 = sub_46EF4360F510(a1, v123);
                            // label LABEL_138:
                            v567 = v105;
                            v570 = 0;
                            v138 = (-1) + 1;
                            v139 = (int)(((int)(((-1) + 1) >>> 32)) >>> 32);
                            v139 = (16 + (-1)) + 1;
                            if (v123 == 0) {
                                break;
                            }
                            while (1) {
                                v569 = v567;
                                v573 = v570;
                                v570 = v128;
                                v575 = 16;
                                v148 = v123.substring((-1) + 1, v139);
                                if (((int)(NativeSupport.raw(74740, v614))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v150 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v614 = v150.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v152 = NewGlobalRef(v614);
                                    v149 = sub_46EF4360ED20(a1, 74740, v152);
                                }
                                if (String.class == 0) {
                                    break;
                                }
                                if (self.getBytes == 0) {
                                    break;
                                }
                                if (v148 == 0) {
                                    // goto LABEL_551;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v154 = v148.getBytes(v149);
                                if (Cipher.class == 0) {
                                    break;
                                }
                                if (self.doFinal == 0) {
                                    break;
                                }
                                if (v46 == 0) {
                                    // goto LABEL_551;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v156 = v46.doFinal(v154);
                                if (Me.class == 0) {
                                    break;
                                }
                                if (Me.a == 0) {
                                    break;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                if (String.class == 0) {
                                    break;
                                }
                                if (self.intern == 0) {
                                    break;
                                }
                                if ((Me.a(v46.doFinal(v154))) == 0) {
                                    // goto LABEL_551;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v162 = Me.a(v46.doFinal(v154)).intern();
                                if (((int)v569) >= 0xFF) {
                                    v161 = -1;
                                } else {
                                    v163 = v569 + 1;
                                }
                                v571 = v163;
                                if (((int)v161) != 0) {
                                    if (v567 == 0) {
                                        // goto LABEL_551;
                                    }
                                    v567[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v166 = v138 + v575;
                                    if ((v138 + ((int)v575)) < ((int)v570)) {
                                        v575 = v138 + v575;
                                        if (v123 == 0) {
                                            // goto LABEL_551;
                                        }
                                        v186 = v573 + 1;
                                        v187 = v123.charAt(v166);
                                        v131 = v571 + 1;
                                        v133 = v123.charAt(v166);
                                        v134 = v573 + 1;
                                        if (((int)v571) == 255) {
                                        }
                                        // goto LABEL_138;
                                        // goto LABEL_4;
                                    }
                                    if (((int)(NativeSupport.raw(74737, v615))) != 0) {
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
                                        v176 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v615 = v176.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v178 = NewGlobalRef(v615);
                                        v167 = sub_46EF4360ED20(a1, 74737, v178);
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v174 = sub_46EF4360F510(a1, v167);
                                } else {
                                    if (v567 == 0) {
                                        // goto LABEL_551;
                                    }
                                    v567[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if ((v138 + ((int)v575)) >= ((int)v570)) {
                                        if (Me.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Me.b == 0) {
                                            // goto LABEL_4;
                                        }
                                        Me.b = v567;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (ConcurrentHashMap.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v193 = new ConcurrentHashMap();
                                        if (v193 == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self. >= init>) {
                                            // goto LABEL_4;
                                        }
                                        if (v193 == 0) {
                                            // goto LABEL_551;
                                        }
                                        super.<init>();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (Me.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Me.c == 0) {
                                            // goto LABEL_4;
                                        }
                                        Me.c = v193;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (HashMap.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v200 = new HashMap();
                                        if (v200 == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self. >= init>) {
                                            // goto LABEL_4;
                                        }
                                        if (v200 == 0) {
                                            // goto LABEL_551;
                                        }
                                        super.<init>(13);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (Me.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Me.g == 0) {
                                            // goto LABEL_4;
                                        }
                                        Me.g = v200;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)(NativeSupport.raw(74742, v613))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v206 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v613 = v206.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v208 = NewGlobalRef(v613);
                                            v205 = sub_46EF4360ED20(a1, 74742, v208);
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
                                        v212 = Cipher.getInstance(v205);
                                        if (((int)(NativeSupport.raw(74743, v612))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v214 = NativeSupport.newString(&4522052);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v612 = v214.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v216 = NewGlobalRef(v612);
                                            v213 = sub_46EF4360ED20(a1, 74743, v216);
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
                                        v220 = new byte[8];
                                        if (v220 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v564 = __PAIR64__((int)(v600 >>> 32), v603);
                                        if ((((int)0) >= v220.length) || (((int)0) < 0)) {
                                            // goto LABEL_554;
                                        }
                                        NativeSupport.setByteArrayRegion(v220, (int)0, 1, v564);
                                        while (1) {
                                            v571 = 1;
                                            v232 = ((long)(v14 << 8)) >> 56;
                                            v564 = (int)(((int)(v232 >>> 32)) >>> 32);
                                            v564 = (byte)v232;
                                            if (v220 == 0) {
                                                // goto LABEL_551;
                                            }
                                            if ((((int)1) >= v220.length) || (((int)1) < 0)) {
                                                // goto LABEL_554;
                                            }
                                            NativeSupport.setByteArrayRegion(v220, (int)1, 1, v564);
                                            if (v571 >= 0xFF) {
                                                v702 = Cipher.getInstance(v205);
                                                v703 = SecretKeyFactory.getInstance(v213);
                                                SecretKeyFactory.getInstance(v213) = v703;
                                            } else {
                                                ++v225;
                                            }
                                            v224 = v571 + 1;
                                            v223 = 8 + 8;
                                            v567 = 0;
                                            if (v223 == 64) {
                                                if (DESKeySpec.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v220 == 0) {
                                                    // goto LABEL_551;
                                                }
                                                super.<init>(v220);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (SecretKeyFactory.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.generateSecret == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if ((SecretKeyFactory.getInstance(v213)) == 0) {
                                                    // goto LABEL_551;
                                                }
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (IvParameterSpec.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v246 = new IvParameterSpec();
                                                if (v246 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (IvParameterSpec.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v246 == 0) {
                                                    // goto LABEL_551;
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
                                                if (v702 == 0) {
                                                    // goto LABEL_551;
                                                }
                                                v702.init(2, SecretKeyFactory.getInstance(v213).generateSecret(v220), v246);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v251 = new long[10];
                                                if (v251 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (((int)(NativeSupport.raw(74744, v611))) != 0) {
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
                                                    v254 = NativeSupport.newString(stack);
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.intern == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v611 = v254.intern();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v256 = NewGlobalRef(v611);
                                                    v253 = sub_46EF4360ED20(a1, 74744, v256);
                                                }
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v257 = sub_46EF4360F510(a1, v253);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                // label LABEL_278:
                                                v568 = v257;
                                                v601 = v567;
                                                v567 = 8;
                                                if (self.substring == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (v253 == 0) {
                                                    // goto LABEL_551;
                                                }
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (((int)(NativeSupport.raw(74745, v610))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v267 = NativeSupport.newString(stack);
                                                    if (self.intern == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v610 = v267.intern();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v269 = NewGlobalRef(v610);
                                                    v266 = sub_46EF4360ED20(a1, 74745, v269);
                                                }
                                                if (self.getBytes == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if ((v253.substring(0, 8)) != 0) {
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v271 = v253.substring(0, 8).getBytes(v266);
                                                    if (v271 != 0) {
                                                        if ((((int)0) < v271.length) && (((int)0) >= 0)) {
                                                            v273 = GetPrimitiveArrayCritical(v271, 0);
                                                            ReleasePrimitiveArrayCritical(v271, v273, 2);
                                                            if ((((int)1) < v271.length) && (((int)1) >= 0)) {
                                                                v275 = GetPrimitiveArrayCritical(v271, 0);
                                                                ReleasePrimitiveArrayCritical(v271, v275, 2);
                                                                if ((((int)2) < v271.length) && (((int)2) >= 0)) {
                                                                    v277 = GetPrimitiveArrayCritical(v271, 0);
                                                                    ReleasePrimitiveArrayCritical(v271, v277, 2);
                                                                    if ((((int)3) < v271.length) && (((int)3) >= 0)) {
                                                                        v279 = GetPrimitiveArrayCritical(v271, 0);
                                                                        ReleasePrimitiveArrayCritical(v271, v279, 2);
                                                                        if ((((int)4) < v271.length) && (((int)4) >= 0)) {
                                                                            v281 = GetPrimitiveArrayCritical(v271, 0);
                                                                            ReleasePrimitiveArrayCritical(v271, v281, 2);
                                                                            if ((((int)5) < v271.length) && (((int)5) >= 0)) {
                                                                                v283 = GetPrimitiveArrayCritical(v271, 0);
                                                                                ReleasePrimitiveArrayCritical(v271, v283, 2);
                                                                                if ((((int)6) < v271.length) && (((int)6) >= 0)) {
                                                                                    v285 = GetPrimitiveArrayCritical(v271, 0);
                                                                                    ReleasePrimitiveArrayCritical(v271, v285, 2);
                                                                                    if ((((int)7) < v271.length) && (((int)7) >= 0)) {
                                                                                        v287 = GetPrimitiveArrayCritical(v271, 0);
                                                                                        ReleasePrimitiveArrayCritical(v271, v287, 2);
                                                                                        v288 = LOBYTE(*(v287 + ((int)7)));
                                                                                        v289 = new byte[8];
                                                                                        if (v289 == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v575 = 0 + 1;
                                                                                        v604 = v601;
                                                                                        while (1) {
                                                                                            v601 = v567;
                                                                                            v576 = v568;
                                                                                            v602 = v575;
                                                                                            v564 = (int)(SHIBYTE(v288));
                                                                                            if (((int)0) >= v289.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)0) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v289, (int)0, 1, v564);
                                                                                            v564 = (int)(SBYTE6(v288));
                                                                                            if (((int)1) >= v289.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)1) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v289, (int)1, 1, v564);
                                                                                            v564 = (int)(SBYTE5(v288));
                                                                                            if (((int)2) >= v289.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)2) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v289, (int)2, 1, v564);
                                                                                            v307 = (int)(v288 >>> 32);
                                                                                            v307 = SBYTE4(v288);
                                                                                            if (((int)3) >= v289.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)3) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v289, (int)3, 1, v307);
                                                                                            v310 = v288 >> 24;
                                                                                            v310 = SBYTE3(v288);
                                                                                            if (((int)4) >= v289.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)4) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v289, (int)4, 1, v310);
                                                                                            v313 = v288 >> 16;
                                                                                            v313 = SBYTE2(v288);
                                                                                            if (((int)5) >= v289.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)5) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v289, (int)5, 1, v313);
                                                                                            v316 = v288 >> 8;
                                                                                            v316 = SBYTE1(v288);
                                                                                            if (((int)6) >= v289.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)6) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v289, (int)6, 1, v316);
                                                                                            v564 = (int)(((int)(v288 >>> 32)) >>> 32);
                                                                                            v564 = (byte)v288;
                                                                                            if ((((int)7) >= v289.length) || (((int)7) < 0)) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v289, (int)7, 1, v564);
                                                                                            if (Cipher.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (self.doFinal == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (v212 == 0) {
                                                                                                // goto LABEL_551;
                                                                                            }
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v322 = v212.doFinal(v289);
                                                                                            if ((v212.doFinal(v289)) == 0) {
                                                                                                // goto LABEL_551;
                                                                                            }
                                                                                            v323 = v212.doFinal(v289).length;
                                                                                            if (((int)0) >= v323) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)0) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            v324 = GetPrimitiveArrayCritical(v322, 0);
                                                                                            ReleasePrimitiveArrayCritical(v322, v324, 2);
                                                                                            if (((int)1) >= v322.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)1) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            v326 = GetPrimitiveArrayCritical(v322, 0);
                                                                                            ReleasePrimitiveArrayCritical(v322, v326, 2);
                                                                                            if (((int)2) >= v322.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)2) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            v328 = GetPrimitiveArrayCritical(v322, 0);
                                                                                            ReleasePrimitiveArrayCritical(v322, v328, 2);
                                                                                            if (((int)3) >= v322.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)3) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            v330 = GetPrimitiveArrayCritical(v322, 0);
                                                                                            ReleasePrimitiveArrayCritical(v322, v330, 2);
                                                                                            if (((int)4) >= v322.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)4) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            v332 = GetPrimitiveArrayCritical(v322, 0);
                                                                                            ReleasePrimitiveArrayCritical(v322, v332, 2);
                                                                                            if (((int)5) >= v322.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)5) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            v334 = GetPrimitiveArrayCritical(v322, 0);
                                                                                            ReleasePrimitiveArrayCritical(v322, v334, 2);
                                                                                            if (((int)6) >= v322.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)6) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            v336 = GetPrimitiveArrayCritical(v322, 0);
                                                                                            ReleasePrimitiveArrayCritical(v322, v336, 2);
                                                                                            if ((((int)7) >= v322.length) || (((int)7) < 0)) {
                                                                                                break;
                                                                                            }
                                                                                            v338 = GetPrimitiveArrayCritical(v322, 0);
                                                                                            ReleasePrimitiveArrayCritical(v322, v338, 2);
                                                                                            if (v604 >= 0xFF) {
                                                                                            } else {
                                                                                                v339 = v604 + 1;
                                                                                            }
                                                                                            v573 = v339;
                                                                                            if (((int)(LOBYTE(*(v287 + ((int)7))))) != 0) {
                                                                                                if (v251 == 0) {
                                                                                                    // goto LABEL_551;
                                                                                                }
                                                                                                if ((((int)0) >= v251.length) || (((int)0) < 0)) {
                                                                                                    // goto LABEL_554;
                                                                                                }
                                                                                                v650 = LOBYTE(*(v287 + ((int)7)));
                                                                                                SetLongArrayRegion(v251, (int)0, 1, v650);
                                                                                                if (((int)v601) < ((int)v576)) {
                                                                                                    if (((int)v573) == 255) {
                                                                                                    } else {
                                                                                                        v391 = v573 + 1;
                                                                                                    }
                                                                                                    v567 = v391;
                                                                                                    v395 = v601 + 8;
                                                                                                    // goto LABEL_278;
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (((int)(NativeSupport.raw(74747, v609))) != 0) {
                                                                                                } else {
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    v358 = NativeSupport.newString(stack);
                                                                                                    if (String.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (self.intern == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v609 = v358.intern();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v360 = NewGlobalRef(v609);
                                                                                                    v349 = sub_46EF4360ED20(a1, 74747, v360);
                                                                                                }
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v356 = sub_46EF4360F510(a1, v349);
                                                                                            } else {
                                                                                                if ((sub_46EF4360F510(a1, v349)) == 0) {
                                                                                                    // goto LABEL_551;
                                                                                                }
                                                                                                v350 = sub_46EF4360F510(a1, v349).length;
                                                                                                if ((((int)v349) >= v350) || (((int)v349) < 0)) {
                                                                                                    // goto LABEL_554;
                                                                                                }
                                                                                                v649 = v601 + 8;
                                                                                                SetLongArrayRegion(v251, (int)v349, 1, v649);
                                                                                                if (((int)v601) >= ((int)v576)) {
                                                                                                    if (Me.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (Me.e == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    Me.e = v567;
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (ConcurrentHashMap.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v401 = new ConcurrentHashMap();
                                                                                                    if (v401 == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (self. >= init>) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (v401 == 0) {
                                                                                                        // goto LABEL_551;
                                                                                                    }
                                                                                                    super.<init>();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (Me.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (Me.f == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    Me.f = v401;
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (((int)(NativeSupport.raw(74750, v599))) == 0) {
                                                                                                        if (Object.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (lookup == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v407 = Object.lookup();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        // goto LABEL_4;
                                                                                                        if (Class.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v409 = new Class[3];
                                                                                                        if (MethodHandles.Lookup.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v409[0] = MethodHandles.Lookup.class;
                                                                                                        if (String.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v409[1] = String.class;
                                                                                                        if (MethodType.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v409[2] = MethodType.class;
                                                                                                        if (MethodType.methodType == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v415 = MethodType.methodType();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (MethodHandles.Lookup.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (self.findStatic == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v407.findStatic();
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
                                                                                                        v425 = new Class[2];
                                                                                                        v425[0] = Integer.TYPE;
                                                                                                        if (Long.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (Long.TYPE == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v425[1] = Long.TYPE;
                                                                                                        if (MethodType.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v432 = MethodType.methodType();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (Object.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v434 = new Object[3];
                                                                                                        v434[0] = v407;
                                                                                                        v434[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                                                                                                        v434[2] = v432;
                                                                                                        if (InternalUtil.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v599 = InternalUtil.invokeMethodHandle();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (InternalUtil.spreadOf == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v599 = InternalUtil.spreadOf();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v440 = NewGlobalRef(v599);
                                                                                                        v599 = sub_46EF4360ED20(a1, 74750, v440);
                                                                                                    }
                                                                                                    if (Object.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v442 = new Object[2];
                                                                                                    if (Integer.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (Integer.valueOf == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v446 = Integer.valueOf();
                                                                                                    v442[0] = v446;
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (Long.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (Long.valueOf == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v450 = Long.valueOf();
                                                                                                    v442[1] = v450;
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (InternalUtil.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (InternalUtil.invokeSpread == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v454 = InternalUtil.invokeSpread();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (Integer.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (self.intValue == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (Me.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (Me.t == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    Me.t = (int)(v454.intValue());
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (((int)(NativeSupport.raw(74751, v607))) != 0) {
                                                                                                    } else {
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        v460 = NativeSupport.newString(stack);
                                                                                                        if (String.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (self.intern == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v607 = v460.intern();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v462 = NewGlobalRef(v607);
                                                                                                        v459 = sub_46EF4360ED20(a1, 74751, v462);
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
                                                                                                    v466 = Cipher.getInstance(v459);
                                                                                                    if (((int)(NativeSupport.raw(74753, v606))) != 0) {
                                                                                                    } else {
                                                                                                        __rdtsc();
                                                                                                        v468 = NativeSupport.newString(&4522052);
                                                                                                        if (String.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (self.intern == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v606 = v468.intern();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v470 = NewGlobalRef(v606);
                                                                                                        v467 = sub_46EF4360ED20(a1, 74753, v470);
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
                                                                                                    v474 = new byte[8];
                                                                                                    if (v474 == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v564 = __PAIR64__((int)(v600 >>> 32), v603);
                                                                                                    if ((((int)0) >= v474.length) || (((int)0) < 0)) {
                                                                                                        // goto LABEL_554;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v474, (int)0, 1, v564);
                                                                                                    v600 = v573;
                                                                                                    while (1) {
                                                                                                        v601 = 1;
                                                                                                        v564 = (int)((byte)(((long)(v14 << 8)) >> 56));
                                                                                                        if (v474 == 0) {
                                                                                                            // goto LABEL_551;
                                                                                                        }
                                                                                                        if ((((int)1) >= v474.length) || (((int)1) < 0)) {
                                                                                                            // goto LABEL_554;
                                                                                                        }
                                                                                                        NativeSupport.setByteArrayRegion(v474, (int)1, 1, v564);
                                                                                                        if (v600 >= 0xFF) {
                                                                                                            v677 = Cipher.getInstance(v459);
                                                                                                            v678 = SecretKeyFactory.getInstance(v467);
                                                                                                            SecretKeyFactory.getInstance(v467) = v678;
                                                                                                        } else {
                                                                                                            v497 = v600 + 1;
                                                                                                        }
                                                                                                        v487 = v601 + 1;
                                                                                                        v478 = 8 + 8;
                                                                                                        v602 = v497;
                                                                                                        v600 = v497;
                                                                                                        if (v478 == 64) {
                                                                                                            if (DESKeySpec.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            // goto LABEL_4;
                                                                                                            if (self. >= init>) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (v474 == 0) {
                                                                                                                // goto LABEL_551;
                                                                                                            }
                                                                                                            super.<init>(v474);
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (SecretKeyFactory.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (self.generateSecret == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if ((SecretKeyFactory.getInstance(v467)) == 0) {
                                                                                                                // goto LABEL_551;
                                                                                                            }
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (IvParameterSpec.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v507 = new IvParameterSpec();
                                                                                                            if (v507 == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            // goto LABEL_4;
                                                                                                            if (IvParameterSpec.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (self. >= init>) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (v507 == 0) {
                                                                                                                // goto LABEL_551;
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
                                                                                                            if (v677 == 0) {
                                                                                                                // goto LABEL_551;
                                                                                                            }
                                                                                                            v677.init(2, SecretKeyFactory.getInstance(v467).generateSecret(v474), v507);
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v513 = new byte[8];
                                                                                                            if (v513 == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (((int)0) >= v513.length) {
                                                                                                                // goto LABEL_554;
                                                                                                            }
                                                                                                            if (((int)0) < 0) {
                                                                                                                // goto LABEL_554;
                                                                                                            }
                                                                                                            v584 = (int)(SHIBYTE(0xF3FB92FD80845EAF));
                                                                                                            NativeSupport.setByteArrayRegion(v513, (int)0, 1, v584);
                                                                                                            if (((int)1) >= v513.length) {
                                                                                                                // goto LABEL_554;
                                                                                                            }
                                                                                                            if (((int)1) < 0) {
                                                                                                                // goto LABEL_554;
                                                                                                            }
                                                                                                            v583 = (int)(SBYTE6(0xF3FB92FD80845EAF));
                                                                                                            NativeSupport.setByteArrayRegion(v513, (int)1, 1, v583);
                                                                                                            if (((int)2) >= v513.length) {
                                                                                                                // goto LABEL_554;
                                                                                                            }
                                                                                                            if (((int)2) < 0) {
                                                                                                                // goto LABEL_554;
                                                                                                            }
                                                                                                            v582 = (int)(SBYTE5(0xF3FB92FD80845EAF));
                                                                                                            NativeSupport.setByteArrayRegion(v513, (int)2, 1, v582);
                                                                                                            v521 = (int)(0xF3FB92FD80845EAF >>> 32);
                                                                                                            v521 = SBYTE4(0xF3FB92FD80845EAF);
                                                                                                            if (((int)3) >= v513.length) {
                                                                                                                // goto LABEL_554;
                                                                                                            }
                                                                                                            if (((int)3) < 0) {
                                                                                                                // goto LABEL_554;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v513, (int)3, 1, v521);
                                                                                                            v524 = 0xF3FB92FD80845EAF >> 24;
                                                                                                            v524 = SBYTE3(0xF3FB92FD80845EAF);
                                                                                                            if (((int)4) >= v513.length) {
                                                                                                                // goto LABEL_554;
                                                                                                            }
                                                                                                            if (((int)4) < 0) {
                                                                                                                // goto LABEL_554;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v513, (int)4, 1, v524);
                                                                                                            v527 = 0xF3FB92FD80845EAF >> 16;
                                                                                                            v527 = SBYTE2(0xF3FB92FD80845EAF);
                                                                                                            if (((int)5) >= v513.length) {
                                                                                                                // goto LABEL_554;
                                                                                                            }
                                                                                                            if (((int)5) < 0) {
                                                                                                                // goto LABEL_554;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v513, (int)5, 1, v527);
                                                                                                            v530 = 0xF3FB92FD80845EAF >> 8;
                                                                                                            v530 = SBYTE1(0xF3FB92FD80845EAF);
                                                                                                            if (((int)6) >= v513.length) {
                                                                                                                // goto LABEL_554;
                                                                                                            }
                                                                                                            if (((int)6) < 0) {
                                                                                                                // goto LABEL_554;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v513, (int)6, 1, v530);
                                                                                                            if ((((int)7) >= v513.length) || (((int)7) < 0)) {
                                                                                                                // goto LABEL_554;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v513, (int)7, 1, &0xF3FB92FD80845EAF);
                                                                                                            if (Cipher.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (self.doFinal == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (v466 == 0) {
                                                                                                                // goto LABEL_551;
                                                                                                            }
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v536 = v466.doFinal(v513);
                                                                                                            if ((v466.doFinal(v513)) == 0) {
                                                                                                                // goto LABEL_551;
                                                                                                            }
                                                                                                            v537 = v466.doFinal(v513).length;
                                                                                                            if ((((int)0) < v537) && (((int)0) >= 0)) {
                                                                                                                v538 = GetPrimitiveArrayCritical(v536, 0);
                                                                                                                ReleasePrimitiveArrayCritical(v536, v538, 2);
                                                                                                                if ((((int)1) < v536.length) && (((int)1) >= 0)) {
                                                                                                                    v540 = GetPrimitiveArrayCritical(v536, 0);
                                                                                                                    ReleasePrimitiveArrayCritical(v536, v540, 2);
                                                                                                                    if ((((int)2) < v536.length) && (((int)2) >= 0)) {
                                                                                                                        v542 = GetPrimitiveArrayCritical(v536, 0);
                                                                                                                        ReleasePrimitiveArrayCritical(v536, v542, 2);
                                                                                                                        if ((((int)3) < v536.length) && (((int)3) >= 0)) {
                                                                                                                            v544 = GetPrimitiveArrayCritical(v536, 0);
                                                                                                                            ReleasePrimitiveArrayCritical(v536, v544, 2);
                                                                                                                            if ((((int)4) < v536.length) && (((int)4) >= 0)) {
                                                                                                                                v546 = GetPrimitiveArrayCritical(v536, 0);
                                                                                                                                ReleasePrimitiveArrayCritical(v536, v546, 2);
                                                                                                                                if ((((int)5) < v536.length) && (((int)5) >= 0)) {
                                                                                                                                    v548 = GetPrimitiveArrayCritical(v536, 0);
                                                                                                                                    ReleasePrimitiveArrayCritical(v536, v548, 2);
                                                                                                                                    if ((((int)6) < v536.length) && (((int)6) >= 0)) {
                                                                                                                                        v550 = GetPrimitiveArrayCritical(v536, 0);
                                                                                                                                        ReleasePrimitiveArrayCritical(v536, v550, 2);
                                                                                                                                        if ((((int)7) < v536.length) && (((int)7) >= 0)) {
                                                                                                                                            v552 = GetPrimitiveArrayCritical(v536, 0);
                                                                                                                                            ReleasePrimitiveArrayCritical(v536, v552, 2);
                                                                                                                                            if (((int)(v602 - 255)) <= 0xFFFFFEFF) {
                                                                                                                                            }
                                                                                                                                            Me.h = 0xF3FB92FD80845EAF;
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                            // goto LABEL_554;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                if (((int)v212) == 255) {
                                                                                                } else {
                                                                                                    v357 = v212 + 1;
                                                                                                }
                                                                                            }
                                                                                            v573 = v357;
                                                                                            v567 = v212;
                                                                                            v576 = v251 + 8;
                                                                                            if (String.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (self.substring == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (v567 == 0) {
                                                                                                // goto LABEL_551;
                                                                                            }
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (((int)(NativeSupport.raw(74748, v608))) != 0) {
                                                                                            } else {
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                v363 = NativeSupport.newString(stack);
                                                                                                if (self.intern == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v608 = v363.intern();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v365 = NewGlobalRef(v608);
                                                                                                v362 = sub_46EF4360ED20(a1, 74748, v365);
                                                                                            }
                                                                                            if (self.getBytes == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if ((v567.substring(v251, v251 + 8)) == 0) {
                                                                                                // goto LABEL_551;
                                                                                            }
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v271 = v567.substring(v251, v251 + 8).getBytes(v362);
                                                                                            if (v271 == 0) {
                                                                                                // goto LABEL_551;
                                                                                            }
                                                                                            if (((int)0) >= v271.length) {
                                                                                                // goto LABEL_554;
                                                                                            }
                                                                                            if (((int)0) < 0) {
                                                                                                // goto LABEL_554;
                                                                                            }
                                                                                            v368 = GetPrimitiveArrayCritical(v271, 0);
                                                                                            ReleasePrimitiveArrayCritical(v271, v368, 2);
                                                                                            if (((int)1) >= v271.length) {
                                                                                                // goto LABEL_554;
                                                                                            }
                                                                                            if (((int)1) < 0) {
                                                                                                // goto LABEL_554;
                                                                                            }
                                                                                            v370 = GetPrimitiveArrayCritical(v271, 0);
                                                                                            ReleasePrimitiveArrayCritical(v271, v370, 2);
                                                                                            if (((int)2) >= v271.length) {
                                                                                                // goto LABEL_554;
                                                                                            }
                                                                                            if (((int)2) < 0) {
                                                                                                // goto LABEL_554;
                                                                                            }
                                                                                            v372 = GetPrimitiveArrayCritical(v271, 0);
                                                                                            ReleasePrimitiveArrayCritical(v271, v372, 2);
                                                                                            if (((int)3) >= v271.length) {
                                                                                                // goto LABEL_554;
                                                                                            }
                                                                                            if (((int)3) < 0) {
                                                                                                // goto LABEL_554;
                                                                                            }
                                                                                            v374 = GetPrimitiveArrayCritical(v271, 0);
                                                                                            ReleasePrimitiveArrayCritical(v271, v374, 2);
                                                                                            if (((int)4) >= v271.length) {
                                                                                                // goto LABEL_554;
                                                                                            }
                                                                                            if (((int)4) < 0) {
                                                                                                // goto LABEL_554;
                                                                                            }
                                                                                            v376 = GetPrimitiveArrayCritical(v271, 0);
                                                                                            ReleasePrimitiveArrayCritical(v271, v376, 2);
                                                                                            if (((int)5) >= v271.length) {
                                                                                                // goto LABEL_554;
                                                                                            }
                                                                                            if (((int)5) < 0) {
                                                                                                // goto LABEL_554;
                                                                                            }
                                                                                            v378 = GetPrimitiveArrayCritical(v271, 0);
                                                                                            ReleasePrimitiveArrayCritical(v271, v378, 2);
                                                                                            if (((int)6) >= v271.length) {
                                                                                                // goto LABEL_554;
                                                                                            }
                                                                                            if (((int)6) < 0) {
                                                                                                // goto LABEL_554;
                                                                                            }
                                                                                            v380 = GetPrimitiveArrayCritical(v271, 0);
                                                                                            ReleasePrimitiveArrayCritical(v271, v380, 2);
                                                                                            if ((((int)7) >= v271.length) || (((int)7) < 0)) {
                                                                                                // goto LABEL_554;
                                                                                            }
                                                                                            v382 = GetPrimitiveArrayCritical(v271, 0);
                                                                                            ReleasePrimitiveArrayCritical(v271, v382, 2);
        // [invalid target] (int)((LOWORD(*(v380 + ((int)6)))) << 8) = (LOBYTE(*(v382 + ((int)7)))) | ((int)((int)((LOWORD(*(v380 + ((int)6)))) << 8)));
                                                                                            v383 = (int)((LOWORD(*(v380 + ((int)6)))) << 8);
                                                                                            v575 = v602 + 1;
                                                                                            v602 = new byte[8];
                                                                                            v604 = v573;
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
                                                        // goto LABEL_554;
                                                    }
                                                }
                                                // goto LABEL_551;
                                            }
                                        }
                                    }
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.charAt == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (v567 == 0) {
                                        // goto LABEL_551;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v170 = v567.charAt(v138 + v575);
                                    if (((int)v322) == 255) {
                                    } else {
                                        v175 = v322 + 1;
                                    }
                                }
                                v567 = v175;
                                v181 = v156 + 1;
                                v182 = (int)(((int)((v156 + 1) >>> 32)) >>> 32);
                                v182 = (v170 + v156) + 1;
                                if (v567 == 0) {
                                    // goto LABEL_551;
                                }
                                v143 = v573 + 1;
                                continue;
                                // goto LABEL_4;
                            }
                        }
                        // goto LABEL_4;
                    }
                }
                // label LABEL_551:
                // goto LABEL_552;
            }
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
