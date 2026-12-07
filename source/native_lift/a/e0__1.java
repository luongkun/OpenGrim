package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/e0
public class e0 {

    private static int U; // I
    private static int P; // I
    private static String O; // Ljava/lang/String;
    private String o; // Ljava/lang/String;
    private int d; // I
    private int c; // I
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap e; // Ljava/util/concurrent/ConcurrentMap;
    private static Map f; // Ljava/util/Map;
    private static long[] g; // [J
    private static ConcurrentMap h; // Ljava/util/concurrent/ConcurrentMap;
    private static Map i; // Ljava/util/Map;
    private static Object[] j; // [Ljava/lang/Object;
    private static String[] k; // [Ljava/lang/String;

    public e0(String arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef382a9620  ((Ljava/lang/String;)La/CJQ;)
    // lift confidence: low
    public static CJQ i(String arg0) {
            long v10;
            long v17;
            long v21;

        v10 = new e0();
        if (v10 != 0) {
            super.<init>(arg0);
            v17 = Long.valueOf(e0.a ^ 0x1F18629B8E66);
        // [invalid target] e0.a ^ 0x1F18629B8E66[0] = /*value unresolved*/ null;
            if (v10 != 0) {
                v21 = v10.c(e0.a ^ 0x1F18629B8E66);
        }
        }
            return v21 = v10.c(e0.a ^ 0x1F18629B8E66);
    }

    // native EA: 0x46ef382a9b10  (([Ljava/lang/Object;)La/CJQ;)
    // lift confidence: low
    private CJQ c(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallCharMethodA x1, CallIntMethodA x1, CallObjectMethodA x2, CallStaticObjectMethodA x5, CallVoidMethodA x1, ExceptionCheck x233, ExceptionClear x39, ExceptionOccurred x78, GetArrayLength x1, GetIntField x2, GetObjectArrayElement x1, GetObjectField x3, GetStaticLongField x1, GetStaticObjectField x45, IsInstanceOf x37, NewGlobalRef x22, NewObjectArray x83, NewString x2, NewSt
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef382b7b00  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void n(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v30;
            long v32;
            long v33;
            long v37;
            long v41;
            long v45;
            long v51;
            long v55;
            long v59;
            long v63;
            long v65;
            long v71;
            long v73;
            long v80;
            long v84;
            long v92;
            long v94;
            long v100;
            long v105;
            long v106;
            long v107;
            long v109;
            long v112;
            long v113;
            long v115;
            long v117;
            long v120;
            long v122;
            long v123;
            long v129;
            long v131;
            long v134;
            long v138;
            long v139;
            long v143;
            long v145;
            long v147;
            long v153;
            long v154;
            long v155;
            int v157;
            long v161;
            long v163;
            long v167;
            long v168;
            long v174;
            long v175;
            long v179;
            long v181;
            long v182;
            byte v183;
            long v185;
            long v188;
            long v192;
            long v194;
            long v199;
            long v200;
            long v205;
            long v207;
            long v210;
            long v211;
            long v213;
            long v215;
            long v217;
            long v224;
            long v229;
            long v238;
            long v240;
            long v246;
            long v250;
            long v251;
            long v254;
            long v259;
            long v260;
            long v264;
            long v266;
            long v268;
            long v275;
            long v280;
            long v289;
            long v291;
            long v297;
            long v299;
            long v303;
            long v309;
            long v315;
            long v320;
            long v321;
            long v325;
            long v328;
            long v330;
            long v337;
            long v342;
            long v351;
            long v353;
            long v362;
            long v364;
            long v371;
            long v376;
            long v386;
            long v388;
            long v394;
            long v398;
            long v399;
            long v406;
            long v407;
            Object[] v408 = new Object[4];
            long v411;
            long v412;

        if (arg0 == 0) {
            // goto LABEL_76;
        }
        if (arg0.length <= 0) {
            // goto LABEL_76;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_76:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_343;
        }
        v11 = arg0[0].longValue();
        v15 = e0.a ^ v11;
        if (((int)(NativeSupport.raw(54283, v406))) == 0) {
            v71 = Object.lookup();
            return;
            v73 = new Class[3];
            v73[0] = MethodHandles.Lookup.class;
            v73[1] = String.class;
            v73[2] = MethodType.class;
            v80 = MethodType.methodType();
            v411 = v71.findStatic();
            return;
            v84 = new Class[2];
            v84[0] = Long.TYPE;
            v84[1] = Long.TYPE;
            v92 = MethodType.methodType();
            v94 = new Object[3];
            v94[0] = v71;
            v94[1] = "\u00c1";
            v94[2] = v92;
            v406 = InternalUtil.invokeMethodHandle();
            v406 = InternalUtil.spreadOf();
            v100 = NewGlobalRef(v406);
            v406 = sub_46EF4360ED20(a1, 54283, v100);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        if (v27 == 0) {
            if (Object.class == 0) {
                v107 = NativeSupport.exceptionOccurred();
                v117 = env;
                if ((NativeSupport.raw(a1, v107, V2.class)) == 0) {
                    if ((v107 instanceof V2) == 0) {
                        // goto LABEL_271;
                    }
                    // goto LABEL_222;
                }
                // goto LABEL_178;
                // label LABEL_192:
                NativeSupport.raw(a1);
                // label LABEL_193:
                // goto LABEL_271;
            }
            v105 = env;
            if (Long.valueOf == 0) {
                v154 = NativeSupport.raw(a1);
                // goto LABEL_176;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_111;
            }
            v106 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] v15 ^ 0x16EEA973D8B6[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_111;
            }
            v407 = self.K(v15 ^ 0x16EEA973D8B6);
            if (NativeSupport.hasException()) {
                // label LABEL_111:
                v107 = NativeSupport.exceptionOccurred();
                v109 = env;
                if ((NativeSupport.raw(a1, v107, V2.class)) == 0) {
                    if ((v107 instanceof V2) == 0) {
                        // goto LABEL_271;
                    }
                    // goto LABEL_222;
                }
                // label LABEL_178:
                if (((int)(NativeSupport.raw(54284, v406))) != 0) {
                    // goto LABEL_179;
                }
                // label LABEL_197:
                v182 = NativeSupport.exceptionOccurred();
                // label LABEL_219:
                v213 = env;
                if (V2.class == 0) {
                    // goto LABEL_346;
                }
                v183 = NativeSupport.raw(a1, v182, V2.class);
                // goto LABEL_221;
                v167 = env;
                if (Class.class == 0) {
                    // goto LABEL_218;
                }
                v185 = NativeSupport.raw(a1, 3, Class.class, 0);
                v167 = env;
                // label LABEL_218:
                v182 = NativeSupport.raw(a1);
                // goto LABEL_219;
                NativeSupport.raw(a1, v185, 2, v188);
                if (methodType == 0) {
                    // goto LABEL_197;
                }
                v192 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_197;
                }
                // goto LABEL_197;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_197;
                }
                v194 = env;
                if (self.findStatic == 0) {
                    v182 = NativeSupport.raw(a1);
                    // goto LABEL_219;
                }
                v399 = NativeSupport.raw(a1, "c");
                v181.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_197;
                }
                v199 = env;
                v200 = NativeSupport.raw(a1, 3, Class.class, 0, v399, v192, MethodHandles.Lookup.class, v406);
                v199 = env;
                NativeSupport.raw(a1, v200, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_217;
                }
                v205 = env;
                if (Long.TYPE == 0) {
                    v211 = NativeSupport.raw(a1);
                    // goto LABEL_323;
                }
                v207 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v200[1] = v207;
                v200[2] = Long.TYPE;
                // label LABEL_217:
                // label LABEL_323:
                if ((v211 instanceof V2) == 0) {
                    Throw(v211);
                    return;
                }
                // goto LABEL_223;
                v199 = env;
                v303 = NativeSupport.raw(a1, 3, Object.class, 0, v200);
                v303[0] = v181;
                v303[1] = "\u00c1";
                v303[2] = v210;
                v406 = InternalUtil.invokeMethodHandle();
                v406 = InternalUtil.spreadOf();
                v309 = NewGlobalRef(v406);
                v406 = sub_46EF4360ED20(a1, 54284, v309);
                // label LABEL_179:
                v167 = env;
                v168 = NativeSupport.raw(a1, 3, Object.class, 0);
                v168[0] = v211;
                v174 = Long.valueOf();
                v168[1] = v174;
                v175 = Long.valueOf();
                v168[2] = v175;
                v179 = InternalUtil.invokeSpread();
                if (v179 != 0) {
                    Throw();
                } else {
                    v299 = env;
                    if (NullPointerException.class == 0) {
                        v182 = NativeSupport.raw(a1);
                        // goto LABEL_219;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_197;
                // goto LABEL_218;
                // goto LABEL_217;
                v211 = NativeSupport.raw(a1);
                // goto LABEL_323;
                v107 = NativeSupport.exceptionOccurred();
                // goto LABEL_193;
                NativeSupport.raw(a1);
                // label LABEL_271:
                Throw(v107);
                return;
            }
            if (((int)v179) == (-1)) {
                return;
            }
            if (v15 >= 0) {
                v157 = -(v15 != 0);
            }
            if (v157 >= 0) {
                // goto LABEL_23;
            }
            if (self == 0) {
                v250 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_309;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_255;
                }
            }
            if (e0.class == 0) {
                // goto LABEL_255;
            }
            if (self.d == 0) {
                // goto LABEL_255;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_255;
            }
            --LODWORD(v408[0]);
            v161 = (int)self.d;
            // goto LABEL_170;
            v250 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            v161 = (int)self.d;
            // label LABEL_170:
            self.d = v161;
            // goto LABEL_23;
            // label LABEL_255:
            v251 = NativeSupport.exceptionOccurred();
            // label LABEL_256:
            v115 = env;
            if (V2.class == 0) {
                // label LABEL_270:
                NativeSupport.raw(a1);
                // goto LABEL_271;
            }
            if ((NativeSupport.raw(a1, v251, V2.class)) != 0) {
                if (((int)(NativeSupport.raw(54286, v406))) == 0) {
                    v266 = Object.lookup();
                    return;
                    v268 = new Class[3];
                    v268[0] = MethodHandles.Lookup.class;
                    v268[1] = String.class;
                    v268[2] = MethodType.class;
                    v275 = MethodType.methodType();
                    return;
                    v266.findStatic();
                    return;
                    v280 = new Class[3];
                    v280[0] = Object.class;
                    v280[1] = Long.TYPE;
                    v280[2] = Long.TYPE;
                    v289 = MethodType.methodType();
                    v291 = new Object[3];
                    v291[0] = v266;
                    v291[1] = "\u00c1";
                    v291[2] = v289;
                    v406 = InternalUtil.invokeMethodHandle();
                    v406 = InternalUtil.spreadOf();
                    v297 = NewGlobalRef(v406);
                    v406 = sub_46EF4360ED20(a1, 54286, v297);
                }
                v254 = new Object[3];
                v254[0] = v251;
                v259 = Long.valueOf();
                v254[1] = v259;
                v260 = Long.valueOf();
                v254[2] = v260;
                v264 = InternalUtil.invokeSpread();
                if (v264 == 0) {
                    return;
                }
                // goto LABEL_269;
            }
            // goto LABEL_271;
            // label LABEL_309:
            v251 = NativeSupport.raw(a1);
            // goto LABEL_256;
            v163 = env;
            if (NullPointerException.class == 0) {
                v154 = NativeSupport.raw(a1);
                // label LABEL_176:
                v117 = env;
                if ((NativeSupport.raw(a1, v154, V2.class)) == 0) {
                    v183 = v154 instanceof V2;
                    // label LABEL_221:
                    if (v183 == 0) {
                        // goto LABEL_271;
                    }
                    // label LABEL_222:
                    // label LABEL_223:
                    if (((int)(NativeSupport.raw(54285, v406))) != 0) {
                        // label LABEL_333:
                        v315 = new Object[3];
                        v315[0] = v154;
                        v320 = Long.valueOf();
                        v315[1] = v320;
                        v321 = Long.valueOf();
                        v315[2] = v321;
                        v325 = InternalUtil.invokeSpread();
                        if (v325 == 0) {
                            // label LABEL_343:
                            return;
                        }
                        // label LABEL_269:
                        Throw();
                        return;
                    }
                    v215 = Object.lookup();
                    return;
                    v217 = new Class[3];
                    v217[0] = MethodHandles.Lookup.class;
                    v217[1] = String.class;
                    v217[2] = MethodType.class;
                    v224 = MethodType.methodType();
                    return;
                    v215.findStatic();
                    return;
                    v229 = new Class[3];
                    v229[0] = Object.class;
                    v229[1] = Long.TYPE;
                    v229[2] = Long.TYPE;
                    v238 = MethodType.methodType();
                    v240 = new Object[3];
                    v240[0] = v215;
                    v240[1] = "\u00c1";
                    v240[2] = v238;
                    v406 = InternalUtil.invokeMethodHandle();
                    v406 = InternalUtil.spreadOf();
                    v246 = NewGlobalRef(v406);
                    // label LABEL_376:
                    v406 = sub_46EF4360ED20(a1, 54285, v246);
                    // goto LABEL_333;
                }
                // goto LABEL_178;
                // goto LABEL_192;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            v154 = NativeSupport.exceptionOccurred();
            // goto LABEL_176;
        }
        // label LABEL_23:
        if (self == 0) {
            v112 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_329;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_117;
            }
        }
        if (e0.class == 0) {
            // goto LABEL_328;
        }
        if (self.o == 0) {
            // goto LABEL_328;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_117:
            v113 = NativeSupport.exceptionOccurred();
            // goto LABEL_118;
        }
        v30 = v15 ^ 0x5035C00D01528424;
        if (((int)(NativeSupport.raw(54287, v406))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_117;
            }
            if (lookup == 0) {
                // goto LABEL_117;
            }
            v120 = Object.lookup();
            // goto LABEL_117;
            v122 = env;
            v123 = NativeSupport.raw(a1, 3, Class.class, 0);
            v122 = env;
            NativeSupport.raw(a1, v123, 0, MethodHandles.Lookup.class);
            v122 = env;
            NativeSupport.raw(a1, v123, 1, String.class);
            v122 = env;
            NativeSupport.raw(a1, v123, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_117;
            }
            v129 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_117;
            }
            // goto LABEL_117;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_117;
            }
            v131 = env;
            if (self.findStatic == 0) {
                v113 = NativeSupport.raw(a1);
                // goto LABEL_118;
            }
            v398 = NativeSupport.raw(a1, "a");
            v412 = v120.findStatic();
            // goto LABEL_117;
            v122 = env;
            v134 = NativeSupport.raw(a1, 2, Class.class, 0, v398, v129, MethodHandles.Lookup.class, v406);
            if (Integer.class == 0) {
                // goto LABEL_117;
            }
            v138 = env;
            v139 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v134[0] = v139;
            if (Long.class == 0) {
                // goto LABEL_117;
            }
            v138 = env;
            v143 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v134[1] = v143;
            if (MethodType.class == 0) {
                // goto LABEL_117;
            }
            v145 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_117;
            }
            v122 = env;
            v147 = NativeSupport.raw(a1, 3, Object.class, 0, v134);
            v147[0] = v120;
            v147[1] = "m";
            v147[2] = v145;
            if (InternalUtil.class == 0) {
                // goto LABEL_117;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_117;
            }
            v406 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_117;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_117;
            }
            v406 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_117;
            }
            v153 = NewGlobalRef(v406);
            v406 = sub_46EF4360ED20(a1, 54287, v153);
            // goto LABEL_28;
            // goto LABEL_172;
            v113 = NativeSupport.raw(a1);
            // label LABEL_118:
            v115 = env;
            if ((NativeSupport.raw(a1, v113, V2.class)) == 0) {
                // goto LABEL_271;
            }
            // goto LABEL_332;
            // goto LABEL_270;
            // label LABEL_172:
            v113 = NativeSupport.raw(a1);
            // goto LABEL_118;
        }
        // label LABEL_28:
        v32 = env;
        if (Object.class == 0) {
            v155 = NativeSupport.raw(a1);
            // goto LABEL_330;
        }
        v33 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_328;
        }
        if (Integer.class == 0) {
            // goto LABEL_328;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_328;
        }
        v37 = Integer.valueOf();
        v33[0] = v37;
        if (NativeSupport.hasException()) {
            // goto LABEL_117;
        }
        if (Long.class == 0) {
            // goto LABEL_328;
        }
        if (Long.class == 0) {
            // goto LABEL_328;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_328;
        }
        v41 = Long.valueOf();
        v33[1] = v41;
        if (NativeSupport.hasException()) {
            // goto LABEL_117;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_328;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_328;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_328;
        }
        v45 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_117;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_117;
        }
        if (self == 0) {
            v112 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_329;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_117;
            }
        }
        if (e0.class == 0) {
            // goto LABEL_328;
        }
        if (self.d == 0) {
            // goto LABEL_328;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_117;
        }
        if (String.class == 0) {
            // goto LABEL_328;
        }
        if (self.startsWith == 0) {
            // goto LABEL_328;
        }
        if (v325.o == 0) {
            v112 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_328:
            v155 = NativeSupport.exceptionOccurred();
            // goto LABEL_330;
            // label LABEL_329:
            v155 = NativeSupport.raw(a1);
            // label LABEL_330:
            v213 = env;
            if ((NativeSupport.raw(a1, v155, V2.class)) == 0) {
                // goto LABEL_271;
            }
            // label LABEL_332:
            if (((int)(NativeSupport.raw(54288, v406))) != 0) {
                // goto LABEL_333;
            }
            v328 = Object.lookup();
            return;
            v330 = new Class[3];
            v330[0] = MethodHandles.Lookup.class;
            v330[1] = String.class;
            v330[2] = MethodType.class;
            v337 = MethodType.methodType();
            return;
            v328.findStatic();
            return;
            v342 = new Class[3];
            v342[0] = Object.class;
            v342[1] = Long.TYPE;
            v342[2] = Long.TYPE;
            v351 = MethodType.methodType();
            v353 = new Object[3];
            v353[0] = v328;
            v353[1] = "\u00c1";
            v353[2] = v351;
            v406 = InternalUtil.invokeMethodHandle();
            v406 = InternalUtil.spreadOf();
            v246 = NewGlobalRef(v406);
            // goto LABEL_376;
            // label LABEL_346:
            NativeSupport.raw(a1);
            // goto LABEL_271;
        }
        v407 = v155.startsWith(0x8F4FEDAEC64BE6C, v15);
        if (NativeSupport.hasException()) {
            // goto LABEL_117;
        }
        if (((int)v407) != 0) {
            if (((int)(NativeSupport.raw(54289, v406))) == 0) {
                v362 = Object.lookup();
                return;
                v364 = new Class[3];
                v364[0] = MethodHandles.Lookup.class;
                v364[1] = String.class;
                v364[2] = MethodType.class;
                v371 = MethodType.methodType();
                return;
                v362.findStatic();
                return;
                v376 = new Class[2];
                v376[0] = Integer.TYPE;
                v376[1] = Long.TYPE;
                v386 = MethodType.methodType();
                v388 = new Object[3];
                v388[0] = v362;
                v388[1] = "m";
                v388[2] = v386;
                v406 = InternalUtil.invokeMethodHandle();
                v406 = InternalUtil.spreadOf();
                v394 = NewGlobalRef(v406);
                v406 = sub_46EF4360ED20(a1, 54289, v394);
            }
            v51 = new Object[2];
            v55 = Integer.valueOf();
            v51[0] = v55;
            v59 = Long.valueOf();
            v51[1] = v59;
            v63 = InternalUtil.invokeSpread();
            v65 = (int)((int)(sub_46EF4360F510(a1, v63)));
            // label LABEL_72:
            self.d = v65;
            return;
            v65 = (int)((int)(sub_46EF4360F510(a1, v63)));
            // goto LABEL_72;
        }
    }

    // native EA: 0x46ef382bc5d0  (([Ljava/lang/Object;)La/CJQ;)
    // lift confidence: low
    private CJQ I(Object[] arg0) {
            byte v8;
            long v12;
            byte v15;
            int v17;
            long v21;
            long v26;
            long v32;
            long v37;
            long v42;
            long v51;
            long v53;
            long v54;
            long v58;
            long v62;
            long v66;
            int v71;
            long v78;
            long v83;
            long v85;
            long v86;
            long v89;
            long v95;
            long v97;
            long v101;
            long v105;
            long v106;
            long v110;
            long v112;
            long v114;
            long v120;
            long v123;
            long v125;
            long v130;
            long v131;
            long v135;
            long v136;
            long v140;
            long v142;
            long v149;
            long v154;
            long v163;
            long v165;
            long v171;
            long v175;
            long v178;
            Object[] v179 = new Object[7];
            Object[] v180 = new Object[2];

        if (arg0 == 0) {
            // goto LABEL_162;
        }
        if (arg0.length <= 0) {
            // goto LABEL_33;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_34:
            // goto LABEL_163;
        }
        if (arg0[0] == 0) {
            // goto LABEL_162;
        }
        v12 = arg0[0].longValue();
        if (arg0 == 0) {
            // goto LABEL_162;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // label LABEL_33:
            // goto LABEL_163;
        }
        v15 = arg0[1] instanceof Integer;
        if (v15 == 0) {
            // goto LABEL_34;
        }
        if (arg0[1] == 0) {
            // goto LABEL_162;
        }
        v17 = arg0[1].intValue();
        v21 = e0.a ^ v12;
        v178 = __PAIR64__((int)(v21 >>> 32), v17);
        if (v17 <= 38) {
            if (v17 != (-1)) {
                if (v17 != 34) {
                    // goto LABEL_100;
                }
                // goto LABEL_37;
            }
            if (((int)(NativeSupport.raw(54290, stack))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_117;
                }
                if (lookup == 0) {
                    // goto LABEL_117;
                }
                v85 = Object.lookup();
                // goto LABEL_117;
                v53 = env;
                if (Class.class == 0) {
                    // goto LABEL_147;
                }
                v89 = NativeSupport.raw(a1, 3, Class.class, 0);
                v53 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_147;
                }
                NativeSupport.raw(a1, v89, 0, MethodHandles.Lookup.class);
                v53 = env;
                if (String.class == 0) {
                    // goto LABEL_147;
                }
                NativeSupport.raw(a1, v89, 1, String.class);
                v53 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_147;
                }
                NativeSupport.raw(a1, v89, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_117;
                }
                v95 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_117;
                }
                // goto LABEL_117;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_117;
                }
                v97 = env;
                if (self.findStatic == 0) {
                    v86 = NativeSupport.raw(a1);
                    // goto LABEL_148;
                }
                v175 = NativeSupport.raw(a1, "a");
                // goto LABEL_117;
                v53 = env;
                if (Class.class == 0) {
                    // goto LABEL_147;
                }
                v101 = NativeSupport.raw(a1, 2, Class.class, 0, v175, v95);
                if (Integer.class == 0) {
                    // goto LABEL_117;
                }
                v105 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_203;
                }
                v106 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v101[0] = v106;
                if (Long.class == 0) {
                    // goto LABEL_117;
                }
                v105 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_203:
                    v86 = NativeSupport.raw(a1);
                    // label LABEL_148:
                    v123 = env;
                    if (V2.class != 0) {
                        if ((NativeSupport.raw(a1, v86, V2.class)) != 0) {
                            if (((int)(NativeSupport.raw(54291, stack))) == 0) {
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
                                v165[1] = "\u00c1";
                                v165[2] = v163;
                                v171 = NewGlobalRef(InternalUtil.spreadOf());
                            }
                            v125 = new Object[3];
                            v125[0] = v86;
                            v130 = Long.valueOf();
                            v125[1] = v130;
                            v131 = Long.valueOf();
                            v125[2] = v131;
                            v135 = InternalUtil.invokeSpread();
                            if (v135 != 0) {
                                v136 = env;
                                // label LABEL_168:
                                NativeSupport.raw(a1);
                                return null;
                            }
                            // label LABEL_162:
                            // label LABEL_163:
                            return null;
                        }
                    } else {
                        NativeSupport.raw(a1);
                    }
                    v136 = env;
                    // goto LABEL_168;
                }
                v110 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v101[1] = v110;
                if (MethodType.class == 0) {
                    // goto LABEL_117;
                }
                v112 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_117;
                }
                v53 = env;
                if (Object.class == 0) {
                    // label LABEL_147:
                    v86 = NativeSupport.raw(a1);
                    // goto LABEL_148;
                }
                v114 = NativeSupport.raw(a1, 3, Object.class, 0, v101);
                v114[0] = v85;
                v114[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                v114[2] = v112;
                if (InternalUtil.class == 0) {
                    // goto LABEL_117;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_117;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_117;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_117;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_117;
                }
                v120 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v53 = env;
            v54 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_117;
            }
            if (Integer.class == 0) {
                // goto LABEL_117;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_117;
            }
            v58 = Integer.valueOf();
            v54[0] = v58;
            if (NativeSupport.hasException()) {
                // goto LABEL_117;
            }
            if (Long.class == 0) {
                // goto LABEL_117;
            }
            if (Long.class == 0) {
                // goto LABEL_117;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_117;
            }
            v62 = Long.valueOf();
            v54[1] = v62;
            if (NativeSupport.hasException()) {
                // goto LABEL_117;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_117;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_117;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_117;
            }
            v66 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_117;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_117;
            }
            if (Object.class == 0) {
                // goto LABEL_117;
            }
            // goto LABEL_117;
            if (Long.class == 0) {
                // goto LABEL_117;
            }
            if (Long.class == 0) {
                // goto LABEL_117;
            }
            v53 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_117;
            }
            v71 = v21 ^ 0x4A308CC59BAE;
            v71[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_117;
            }
            if (v66 != 0) {
                v66[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_117;
                }
                if (e0.class == 0) {
                    // goto LABEL_117;
                }
                if (self.h == 0) {
                    // goto LABEL_117;
                }
                if (v135 != 0) {
                    v178 = v135.h(v66);
                    if (NativeSupport.hasException()) {
                        // label LABEL_117:
                        v86 = NativeSupport.exceptionOccurred();
                        // goto LABEL_148;
                    }
                    if (v178 != 0) {
                        Throw();
                        // goto LABEL_117;
                    }
                }
            }
            v105 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_117;
            // goto LABEL_203;
            // goto LABEL_147;
        }
        switch (v17) {
            case '\'':
                // [stmt char_literal] '\''
                // label LABEL_37:
                v32 = new C0N();
                if (v32 == 0) {
                    return null;
                }
                return null;
                v37 = Long.valueOf(v21 ^ 0x2E96073E58C7);
        // [invalid target] v21 ^ 0x2E96073E58C7[0] = /*value unresolved*/ null;
                v42 = Integer.valueOf(v17);
                if (v17 != 0) {
                    v17[0] = /*value unresolved*/ null;
                    if (v32 != 0) {
                        super.<init>(self.d(v17));
                        // label LABEL_69:
                        return null;
                    }
                }
                // goto LABEL_162;
            case '[':
                // [stmt char_literal] '['
                v51 = Long.valueOf(v21 ^ 0x505A25F49B90);
        // [invalid target] v21 ^ 0x505A25F49B90[0] = /*value unresolved*/ null;
                // goto LABEL_66;
                return null;
            case '{':
                // [stmt char_literal] '{'
                v26 = Long.valueOf(v21 ^ 0x589902BF790A);
        // [invalid target] v21 ^ 0x589902BF790A[0] = /*value unresolved*/ null;
                // label LABEL_66:
                v178 = self.z(v21 ^ 0x589902BF790A);
                // goto LABEL_69;
                // goto LABEL_162;
                return null;
            default:
                break;
        }
        // label LABEL_100:
        --LODWORD(v179[0]);
        v78 = (int)self.d;
        if (self == 0) {
            v78 = (int)self.d;
        }
        self.d = v78;
        v83 = Long.valueOf(v21 ^ 0x6F8F2CC78861);
        // [invalid target] v21 ^ 0x6F8F2CC78861[0] = /*value unresolved*/ null;
        // goto LABEL_66;
    }

    // native EA: 0x46ef382bea50  (([Ljava/lang/Object;)La/C0E;)
    // lift confidence: low
    private C0E z(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallCharMethodA x1, CallIntMethodA x5, CallObjectMethodA x4, CallStaticObjectMethodA x12, CallVoidMethodA x2, ExceptionCheck x336, ExceptionClear x55, ExceptionOccurred x148, GetArrayLength x1, GetIntField x5, GetObjectArrayElement x1, GetObjectField x2, GetStaticLongField x1, GetStaticObjectField x61, IsInstanceOf x62, NewGlobalRef x28, NewObjectArray x121, NewStringUTF x57, PopLo
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef382d2ba0  (([Ljava/lang/Object;)La/CJG;)
    // lift confidence: low
    private CJG d(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallIntMethodA x3, CallObjectMethodA x2, CallStaticObjectMethodA x7, CallVoidMethodA x3, ExceptionCheck x258, ExceptionClear x41, ExceptionOccurred x103, GetArrayLength x1, GetIntField x3, GetObjectArrayElement x1, GetStaticLongField x1, GetStaticObjectField x54, IsInstanceOf x45, NewGlobalRef x23, NewObjectArray x96, NewStringUTF x46, PopLocalFrame x2, SetIntField x3, SetObjectArr
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef382e27d0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void m(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v32;
            long v37;
            long v39;
            long v46;
            long v51;
            long v57;
            long v60;
            long v62;
            long v68;
            long v71;
            long v72;
            long v76;
            long v80;
            long v84;
            boolean v86;
            long v88;
            long v89;
            long v93;
            long v97;
            long v101;
            long v106;
            long v111;
            long v113;
            long v114;
            long v115;
            long v117;
            long v122;
            long v123;
            long v129;
            long v130;
            long v134;
            long v136;
            long v137;
            byte v138;
            long v141;
            long v143;
            long v144;
            long v151;
            long v153;
            long v159;
            long v162;
            long v167;
            long v169;
            long v171;
            long v177;
            long v179;
            long v182;
            long v186;
            long v188;
            long v193;
            long v194;
            long v199;
            long v201;
            long v204;
            long v205;
            long v207;
            long v209;
            long v214;
            long v215;
            long v219;
            long v222;
            long v224;
            long v231;
            long v236;
            long v245;
            long v247;
            long v253;
            long v255;
            long v257;
            long v263;
            long v267;
            long v268;
            long v270;
            long v277;
            long v279;
            long v283;
            long v287;
            long v288;
            long v292;
            long v294;
            long v296;
            long v302;
            long v308;
            long v311;
            long v314;
            Object[] v315 = new Object[5];
            long v316;
            long v317;

        if (arg0 == 0) {
            // goto LABEL_32;
        }
        if (arg0.length <= 0) {
            // goto LABEL_32;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_32:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_214;
        }
        v11 = arg0[0].longValue();
        v15 = e0.a ^ v11;
        if (((int)(NativeSupport.raw(54348, v316))) == 0) {
            v37 = Object.lookup();
            return;
            v39 = new Class[3];
            v39[0] = MethodHandles.Lookup.class;
            v39[1] = String.class;
            v39[2] = MethodType.class;
            v46 = MethodType.methodType();
            v317 = v37.findStatic();
            return;
            v51 = new Class[2];
            v57 = GetStaticObjectField(Long.class);
            v51[0] = v57;
            v51[1] = Long.TYPE;
            v60 = MethodType.methodType();
            v62 = new Object[3];
            v62[0] = v37;
            v62[1] = "\u00c1";
            v62[2] = v60;
            v316 = InternalUtil.invokeMethodHandle();
            v316 = InternalUtil.spreadOf();
            v68 = NewGlobalRef(v316);
            v316 = sub_46EF4360ED20(a1, 54348, v68);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        if (v27 != 0) {
            // goto LABEL_23;
        }
        if (self == 0) {
            v113 = env;
            if (NullPointerException.class == 0) {
                v111 = NativeSupport.raw(a1);
                // goto LABEL_124;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
        }
        if (e0.class == 0) {
            // goto LABEL_115;
        }
        if (self.c == 0) {
            // goto LABEL_115;
        }
        v314 = self.c;
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        if (((int)(NativeSupport.raw(54349, v316))) != 0) {
            // goto LABEL_65;
        }
        if (Object.class == 0) {
            // goto LABEL_118;
        }
        if (lookup == 0) {
            // goto LABEL_118;
        }
        v141 = Object.lookup();
        // goto LABEL_118;
        v143 = env;
        if (Class.class == 0) {
            // goto LABEL_246;
        }
        v144 = NativeSupport.raw(a1, 3, Class.class, 0);
        v143 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_246;
        }
        NativeSupport.raw(a1, v144, 0, MethodHandles.Lookup.class);
        v143 = env;
        if (String.class == 0) {
            // goto LABEL_246;
        }
        NativeSupport.raw(a1, v144, 1, String.class);
        v143 = env;
        if (MethodType.class == 0) {
            // goto LABEL_246;
        }
        NativeSupport.raw(a1, v144, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_118;
        }
        v151 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        // goto LABEL_118;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_118;
        }
        v153 = env;
        if (self.findStatic == 0) {
            v114 = NativeSupport.raw(a1);
            // goto LABEL_119;
        }
        NativeSupport.raw(a1, aBxes);
        v141.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        if (Integer.class == 0) {
            // goto LABEL_118;
        }
        v159 = env;
        if (Integer.TYPE == 0) {
            // label LABEL_253:
            v114 = NativeSupport.raw(a1);
            // label LABEL_119:
            v117 = env;
            if ((NativeSupport.raw(a1, v114, V2.class)) == 0) {
                if ((v114 instanceof V2) == 0) {
                    // goto LABEL_301;
                }
                // label LABEL_201:
                // label LABEL_202:
                if (((int)(NativeSupport.raw(54355, v316))) == 0) {
                    v222 = Object.lookup();
                    return;
                    v224 = new Class[3];
                    v224[0] = MethodHandles.Lookup.class;
                    v224[1] = String.class;
                    v224[2] = MethodType.class;
                    v231 = MethodType.methodType();
                    return;
                    v222.findStatic();
                    return;
                    v236 = new Class[3];
                    v236[0] = Object.class;
                    v236[1] = Long.TYPE;
                    v236[2] = Long.TYPE;
                    v245 = MethodType.methodType();
                    v247 = new Object[3];
                    v247[0] = v222;
                    v247[1] = "\u00c1";
                    v247[2] = v245;
                    v316 = InternalUtil.invokeMethodHandle();
                    v316 = InternalUtil.spreadOf();
                    v253 = NewGlobalRef(v316);
                    v316 = sub_46EF4360ED20(a1, 54355, v253);
                }
                v209 = new Object[3];
                v209[0] = v114;
                v214 = Long.valueOf();
                v209[1] = v214;
                v215 = Long.valueOf();
                v209[2] = v215;
                v219 = InternalUtil.invokeSpread();
                if (v219 != 0) {
                    Throw();
                    return;
                }
                // label LABEL_214:
                return;
            }
            // label LABEL_126:
            if (((int)(NativeSupport.raw(54351, v316))) != 0) {
                // goto LABEL_127;
            }
            // label LABEL_145:
            v137 = NativeSupport.exceptionOccurred();
            // label LABEL_198:
            v207 = env;
            if (V2.class == 0) {
                // label LABEL_300:
                NativeSupport.raw(a1);
                // goto LABEL_301;
            }
            v138 = NativeSupport.raw(a1, v137, V2.class);
            // label LABEL_200:
            if (v138 != 0) {
                // goto LABEL_201;
            }
            // label LABEL_301:
            Throw(v137);
            return;
            v122 = env;
            if (Class.class == 0) {
                // goto LABEL_197;
            }
            v179 = NativeSupport.raw(a1, 3, Class.class, 0);
            v122 = env;
            // label LABEL_197:
            v137 = NativeSupport.raw(a1);
            // goto LABEL_198;
            NativeSupport.raw(a1, v179, 2, v182);
            if (methodType == 0) {
                // goto LABEL_145;
            }
            v186 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_145;
            }
            // goto LABEL_145;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_145;
            }
            v188 = env;
            if (self.findStatic == 0) {
                v137 = NativeSupport.raw(a1);
                // goto LABEL_198;
            }
            v308 = NativeSupport.raw(a1, "c");
            v136.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_145;
            }
            v193 = env;
            v194 = NativeSupport.raw(a1, 3, Class.class, 0, v308, v186);
            v193 = env;
            NativeSupport.raw(a1, v194, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_196;
            }
            v199 = env;
            if (Long.TYPE == 0) {
                v205 = NativeSupport.raw(a1);
                // goto LABEL_263;
            }
            v201 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v194[1] = v201;
            v194[2] = Long.TYPE;
            // label LABEL_196:
            // label LABEL_263:
            if ((v205 instanceof V2) == 0) {
                Throw(v205);
                return;
            }
            // goto LABEL_202;
            v193 = env;
            v257 = NativeSupport.raw(a1, 3, Object.class, 0, v194);
            v257[0] = v136;
            v257[1] = "\u00c1";
            v257[2] = v204;
            v316 = InternalUtil.invokeMethodHandle();
            v316 = InternalUtil.spreadOf();
            v263 = NewGlobalRef(v316);
            v316 = sub_46EF4360ED20(a1, 54351, v263);
            // label LABEL_127:
            v122 = env;
            v123 = NativeSupport.raw(a1, 3, Object.class, 0);
            v123[0] = v205;
            v129 = Long.valueOf();
            v123[1] = v129;
            v130 = Long.valueOf();
            v123[2] = v130;
            v134 = InternalUtil.invokeSpread();
            if (v134 != 0) {
                Throw();
            } else {
                v255 = env;
                if (NullPointerException.class == 0) {
                    v137 = NativeSupport.raw(a1);
                    // goto LABEL_198;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_145;
            // goto LABEL_197;
            // goto LABEL_196;
            v205 = NativeSupport.raw(a1);
            // goto LABEL_263;
            v115 = NativeSupport.exceptionOccurred();
            // label LABEL_141:
            // goto LABEL_301;
            // goto LABEL_140;
        }
        v317 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v143 = env;
        if (Class.class == 0) {
            // label LABEL_246:
            v114 = NativeSupport.raw(a1);
            // goto LABEL_119;
        }
        v162 = NativeSupport.raw(a1, 2, Class.class, 0);
        v162[0] = Integer.TYPE;
        if (Long.class == 0) {
            // label LABEL_118:
            v114 = NativeSupport.exceptionOccurred();
            // goto LABEL_119;
        }
        v159 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_253;
        }
        v167 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v162[1] = v167;
        if (MethodType.class == 0) {
            // goto LABEL_118;
        }
        v169 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        v143 = env;
        if (Object.class == 0) {
            // goto LABEL_246;
        }
        v171 = NativeSupport.raw(a1, 3, Object.class, 0, v162, v151);
        v171[0] = v141;
        v171[1] = "r";
        v171[2] = v169;
        if (InternalUtil.class == 0) {
            // goto LABEL_118;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_118;
        }
        v316 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_118;
        }
        v316 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        v177 = NewGlobalRef(v316);
        v316 = sub_46EF4360ED20(a1, 54349, v177);
        // label LABEL_65:
        v71 = env;
        if (Object.class == 0) {
            v111 = NativeSupport.raw(a1);
            // label LABEL_124:
            v117 = env;
            if ((NativeSupport.raw(a1, v111, V2.class)) == 0) {
                v138 = v111 instanceof V2;
                // goto LABEL_200;
            }
            // goto LABEL_126;
            // label LABEL_140:
            NativeSupport.raw(a1);
            // goto LABEL_141;
        }
        v72 = NativeSupport.raw(a1, 2, Object.class, 0);
        // label LABEL_115:
        v111 = NativeSupport.exceptionOccurred();
        // goto LABEL_124;
        if (InternalUtil.valueOf == 0) {
            // goto LABEL_118;
        }
        v76 = InternalUtil.valueOf();
        v72[0] = v76;
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        if (Long.class == 0) {
            // goto LABEL_118;
        }
        if (Long.class == 0) {
            // goto LABEL_118;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_118;
        }
        v80 = Long.valueOf();
        v72[1] = v80;
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_118;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_118;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_118;
        }
        v84 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        if (Integer.class == 0) {
            // goto LABEL_118;
        }
        if (self.intValue == 0) {
            // goto LABEL_118;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        v86 = ((int)v134) < ((int)(v84.intValue()));
        if (!v86) {
            if (((int)(NativeSupport.raw(54353, v316))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_269;
                }
                if (lookup == 0) {
                    // goto LABEL_269;
                }
                v267 = Object.lookup();
                // goto LABEL_269;
                v88 = env;
                if (Class.class == 0) {
                    // goto LABEL_296;
                }
                v270 = NativeSupport.raw(a1, 3, Class.class, 0);
                v88 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_296;
                }
                NativeSupport.raw(a1, v270, 0, MethodHandles.Lookup.class);
                v88 = env;
                if (String.class == 0) {
                    // goto LABEL_296;
                }
                NativeSupport.raw(a1, v270, 1, String.class);
                v88 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_296;
                }
                NativeSupport.raw(a1, v270, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_269;
                }
                v277 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_269;
                }
                // goto LABEL_269;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_269;
                }
                v279 = env;
                if (self.findStatic == 0) {
                    v268 = NativeSupport.raw(a1);
                    // goto LABEL_297;
                }
                v311 = NativeSupport.raw(a1, "a");
                v267.findStatic();
                // goto LABEL_269;
                v88 = env;
                if (Class.class == 0) {
                    // goto LABEL_296;
                }
                v283 = NativeSupport.raw(a1, 2, Class.class, 0, v311, v277);
                if (Integer.class == 0) {
                    // goto LABEL_269;
                }
                v287 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_305;
                }
                v288 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v283[0] = v288;
                if (Long.class == 0) {
                    // goto LABEL_269;
                }
                v287 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_305:
                    v268 = NativeSupport.raw(a1);
                    // label LABEL_297:
                    v207 = env;
                    if ((NativeSupport.raw(a1, v268, V2.class)) == 0) {
                        // goto LABEL_301;
                    }
                    // goto LABEL_201;
                    // goto LABEL_300;
                }
                v292 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v283[1] = v292;
                if (MethodType.class == 0) {
                    // goto LABEL_269;
                }
                v294 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_269;
                }
                v88 = env;
                if (Object.class == 0) {
                    // label LABEL_296:
                    v268 = NativeSupport.raw(a1);
                    // goto LABEL_297;
                }
                v296 = NativeSupport.raw(a1, 3, Object.class, 0, v283);
                v296[0] = v267;
                v296[1] = "m";
                v296[2] = v294;
                if (InternalUtil.class == 0) {
                    // goto LABEL_269;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_269;
                }
                v316 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_269;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_269;
                }
                v316 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_269;
                }
                v302 = NewGlobalRef(v316);
                v316 = sub_46EF4360ED20(a1, 54353, v302);
            }
            v88 = env;
            v89 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_269;
            }
            if (Integer.class == 0) {
                // goto LABEL_269;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_269;
            }
            v93 = Integer.valueOf();
            v89[0] = v93;
            if (NativeSupport.hasException()) {
                // goto LABEL_269;
            }
            if (Long.class == 0) {
                // goto LABEL_269;
            }
            if (Long.class == 0) {
                // goto LABEL_269;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_269;
            }
            v97 = Long.valueOf();
            v89[1] = v97;
            if (NativeSupport.hasException()) {
                // goto LABEL_269;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_269;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_269;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_269;
            }
            v101 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_269;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_269;
            }
            if (Object.class == 0) {
                // goto LABEL_269;
            }
            // goto LABEL_269;
            if (Long.class == 0) {
                // goto LABEL_269;
            }
            if (Long.class == 0) {
                // goto LABEL_269;
            }
            v88 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_269;
            }
            v106 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] v15 ^ 0x7727641E00D7[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_269;
            }
            if (v101 != 0) {
                v101[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_269;
                }
                if (e0.class == 0) {
                    // goto LABEL_269;
                }
                if (self.h == 0) {
                    // goto LABEL_269;
                }
                v314 = self.h(v101);
                if (NativeSupport.hasException()) {
                    // label LABEL_269:
                    v268 = NativeSupport.exceptionOccurred();
                    // goto LABEL_297;
                }
                if (v314 != 0) {
                    Throw();
                    // goto LABEL_269;
                }
            }
            v287 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_269;
            // goto LABEL_305;
            // goto LABEL_296;
        }
        // label LABEL_23:
        ++LODWORD(v315[0]);
        v32 = (int)self.c;
        if (v314 != 0) {
            // label LABEL_28:
            v314.c = v32;
            return;
        }
        v32 = (int)self.c;
        // goto LABEL_28;
    }

    // native EA: 0x46ef382e5f60  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private String P(Object[] arg0) {
            byte v8;
            byte v14;
            int v16;
            long v20;
            long v22;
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
            long v68;
            int v70;
            long v74;
            long v79;
            long v80;
            long v83;
            long v84;
            long v88;
            long v92;
            long v96;
            long v99;
            long v100;
            long v103;
            long v109;
            long v110;
            long v111;
            long v114;
            long v116;
            long v119;
            long v120;
            long v124;
            long v128;
            long v132;
            long v138;
            long v139;
            long v140;
            long v144;
            long v146;
            long v148;
            long v149;
            long v153;
            long v154;
            long v160;
            long v161;
            long v165;
            long v167;
            long v168;
            long v170;
            long v171;
            long v175;
            long v180;
            long v181;
            long v185;
            byte v187;
            long v189;
            long v191;
            long v198;
            long v203;
            long v212;
            long v214;
            long v220;
            long v222;
            long v223;
            long v229;
            long v231;
            long v236;
            long v239;
            long v244;
            long v246;
            long v248;
            long v254;
            long v256;
            long v258;
            long v265;
            long v270;
            long v279;
            long v281;
            long v287;
            long v289;
            long v295;
            long v297;
            long v302;
            long v305;
            long v310;
            long v312;
            long v314;
            long v320;
            long v325;
            long v331;
            long v332;
            long v336;
            long v338;
            long v339;
            long v341;
            long v344;
            long v348;
            long v350;
            long v356;
            long v357;
            long v362;
            long v364;
            long v367;
            long v368;
            long v372;
            long v374;
            long v381;
            long v386;
            long v395;
            long v397;
            long v403;
            long v406;
            long v413;
            long v415;
            long v421;
            long v422;
            long v427;
            long v429;
            long v432;
            long v433;
            long v439;
            long v440;
            long v444;
            long v445;
            long v448;
            long v450;
            long v457;
            long v462;
            long v471;
            long v473;
            long v479;
            long v480;
            long v484;
            long v486;
            long v489;
            long v493;
            long v497;
            long v501;
            long v506;
            long v512;
            long v514;
            long v521;
            long v526;
            long v537;
            long v539;
            long v545;
            long v547;
            long v549;
            long v552;
            long v554;
            long v560;
            long v564;
            long v570;
            long v577;
            long v580;
            Object[] v586 = new Object[6];
            long v587;
            long v589;

        if (arg0.length <= 0) {
            // goto LABEL_28;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_29:
            // goto LABEL_503;
        }
        if (arg0[0] == 0) {
            // goto LABEL_502;
        }
        if (arg0 == 0) {
            // goto LABEL_502;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // label LABEL_28:
            // goto LABEL_503;
        }
        v14 = arg0[1] instanceof Integer;
        if (v14 == 0) {
            // goto LABEL_29;
        }
        if (arg0[1] == 0) {
            // goto LABEL_502;
        }
        v16 = arg0[1].intValue();
        v20 = e0.a ^ (*(arg0 + 1));
        if (((int)(NativeSupport.raw(54373, v587))) == 0) {
            v33 = Object.lookup();
            return null;
            v35 = new Class[3];
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = MethodType.class;
            v42 = MethodType.methodType();
            v589 = v33.findStatic();
            return null;
            v47 = new Class[2];
            v53 = GetStaticObjectField(Long.class);
            v47[0] = v53;
            v47[1] = Long.TYPE;
            v56 = MethodType.methodType();
            v58 = new Object[3];
            v58[0] = v33;
            v58[1] = "\u00c1";
            v58[2] = v56;
            v587 = InternalUtil.invokeMethodHandle();
            v587 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v587);
            v587 = sub_46EF4360ED20(a1, 54373, v64);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v68 = InternalUtil.invokeSpread();
        if (v68 != 0) {
            // goto LABEL_61;
        }
        if (((int)(NativeSupport.raw(54374, v587))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_108;
            }
            if (lookup == 0) {
                // goto LABEL_108;
            }
            v99 = Object.lookup();
            // goto LABEL_108;
            v222 = env;
            v223 = NativeSupport.raw(a1, 3, Class.class, 0);
            v222 = env;
            NativeSupport.raw(a1, v223, 0, MethodHandles.Lookup.class);
            v222 = env;
            NativeSupport.raw(a1, v223, 1, String.class);
            v222 = env;
            NativeSupport.raw(a1, v223, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_108;
            }
            v229 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_108;
            }
            // goto LABEL_108;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_108;
            }
            v231 = env;
            if (self.findStatic == 0) {
                v100 = NativeSupport.raw(a1);
                // goto LABEL_109;
            }
            NativeSupport.raw(a1, aBxes);
            v99.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_108;
            }
            if (Integer.class == 0) {
                // goto LABEL_108;
            }
            v236 = env;
            if (Integer.TYPE == 0) {
                // label LABEL_547:
                v100 = NativeSupport.raw(a1);
                // label LABEL_109:
                v103 = env;
                if (V2.class == 0) {
                    // goto LABEL_333;
                }
                if ((NativeSupport.raw(a1, v100, V2.class)) == 0) {
                    if ((v100 instanceof V2) == 0) {
                        // goto LABEL_436;
                    }
                    // label LABEL_364:
                    // goto LABEL_365;
                }
                // goto LABEL_172;
            }
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v222 = env;
            v239 = NativeSupport.raw(a1, 2, Class.class, 0);
            v239[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_108;
            }
            v236 = env;
            v244 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v239[1] = v244;
            if (MethodType.class == 0) {
                // goto LABEL_108;
            }
            v246 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_108;
            }
            v222 = env;
            v248 = NativeSupport.raw(a1, 3, Object.class, 0, v239, v229);
            v248[0] = v99;
            v248[1] = "r";
            v248[2] = v246;
            if (InternalUtil.class == 0) {
                // goto LABEL_108;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_108;
            }
            v587 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_108;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_108;
            }
            v587 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_108;
            }
            v254 = NewGlobalRef(v587);
            v587 = sub_46EF4360ED20(a1, 54374, v254);
            // goto LABEL_87;
            // goto LABEL_290;
            // goto LABEL_547;
            // label LABEL_290:
            v100 = NativeSupport.raw(a1);
            // goto LABEL_109;
        }
        // label LABEL_87:
        v83 = env;
        if (Object.class == 0) {
            v146 = NativeSupport.raw(a1);
            // label LABEL_170:
            v103 = env;
            if (V2.class == 0) {
                // goto LABEL_333;
            }
            if ((NativeSupport.raw(a1, v146, V2.class)) == 0) {
                v187 = v146 instanceof V2;
                // label LABEL_363:
                if (v187 == 0) {
                    // goto LABEL_436;
                }
                // goto LABEL_364;
            }
            // label LABEL_172:
            if (((int)(NativeSupport.raw(54450, v587))) != 0) {
                // goto LABEL_173;
            }
            // label LABEL_189:
            v168 = NativeSupport.exceptionOccurred();
            // label LABEL_361:
            v114 = env;
            if (V2.class == 0) {
                // goto LABEL_435;
            }
            v187 = NativeSupport.raw(a1, v168, V2.class);
            // goto LABEL_363;
            v153 = env;
            if (Class.class == 0) {
                // goto LABEL_360;
            }
            v341 = NativeSupport.raw(a1, 3, Class.class, 0);
            v153 = env;
            // label LABEL_360:
            v168 = NativeSupport.raw(a1);
            // goto LABEL_361;
            NativeSupport.raw(a1, v341, 2, v344);
            if (methodType == 0) {
                // goto LABEL_189;
            }
            v348 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_189;
            }
            // goto LABEL_189;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_189;
            }
            v350 = env;
            if (self.findStatic == 0) {
                v168 = NativeSupport.raw(a1);
                // goto LABEL_361;
            }
            v577 = NativeSupport.raw(a1, "c");
            v167.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_189;
            }
            if (V2.class == 0) {
                // label LABEL_549:
                NativeSupport.exceptionOccurred();
                // goto LABEL_334;
            }
            v356 = env;
            v357 = NativeSupport.raw(a1, 3, Class.class, 0, v577, v348);
            v356 = env;
            NativeSupport.raw(a1, v357, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_359;
            }
            v362 = env;
            if (Long.TYPE == 0) {
                v368 = NativeSupport.raw(a1);
                // goto LABEL_567;
            }
            v364 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v357[1] = v364;
            v357[2] = Long.TYPE;
            // label LABEL_359:
            // label LABEL_567:
            if ((v368 instanceof V2) == 0) {
                // goto LABEL_580;
            }
            // label LABEL_365:
            if (((int)(NativeSupport.raw(54454, v587))) == 0) {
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
                v386 = new Class[3];
                v386[0] = Object.class;
                v386[1] = Long.TYPE;
                v386[2] = Long.TYPE;
                v395 = MethodType.methodType();
                v397 = new Object[3];
                v397[0] = v372;
                v397[1] = "\u00c1";
                v397[2] = v395;
                v587 = InternalUtil.invokeMethodHandle();
                v587 = InternalUtil.spreadOf();
                v403 = NewGlobalRef(v587);
                v587 = sub_46EF4360ED20(a1, 54454, v403);
            }
            v116 = new Object[3];
            v116[0] = v368;
            // goto LABEL_426;
            v356 = env;
            v554 = NativeSupport.raw(a1, 3, Object.class, 0, v357);
            v554[0] = v167;
            v554[1] = "\u00c1";
            v554[2] = v367;
            v587 = InternalUtil.invokeMethodHandle();
            v587 = InternalUtil.spreadOf();
            v560 = NewGlobalRef(v587);
            v587 = sub_46EF4360ED20(a1, 54450, v560);
            // label LABEL_173:
            v153 = env;
            v154 = NativeSupport.raw(a1, 3, Object.class, 0);
            v154[0] = v368;
            v160 = Long.valueOf();
            v154[1] = v160;
            v161 = Long.valueOf();
            v154[2] = v161;
            v165 = InternalUtil.invokeSpread();
            if (v165 != 0) {
                Throw();
            } else {
                v549 = env;
                if (NullPointerException.class == 0) {
                    v168 = NativeSupport.raw(a1);
                    // goto LABEL_361;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_189;
            // goto LABEL_360;
            // goto LABEL_359;
            v368 = NativeSupport.raw(a1);
            // goto LABEL_567;
        }
        v84 = NativeSupport.raw(a1, 2, Object.class, 0, v22);
        if (Integer.class == 0) {
            // goto LABEL_164;
        }
        if (Integer.class == 0) {
            // goto LABEL_164;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_164;
        }
        v88 = Integer.valueOf();
        v84[0] = v88;
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        if (Long.class == 0) {
            // goto LABEL_164;
        }
        if (Long.class == 0) {
            // goto LABEL_164;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_164;
        }
        v92 = Long.valueOf();
        v84[1] = v92;
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_164;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_164;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_164;
        }
        v96 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_108:
            v100 = NativeSupport.exceptionOccurred();
            // goto LABEL_109;
        }
        // label LABEL_164:
        v146 = NativeSupport.exceptionOccurred();
        // goto LABEL_170;
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        if (((int)v165) == ((int)(v96.method()))) {
            // label LABEL_146:
            if (Object.class == 0) {
                // goto LABEL_340;
            }
            // goto LABEL_340;
            if (Long.class == 0) {
                // goto LABEL_340;
            }
            if (Long.class == 0) {
                // goto LABEL_340;
            }
            v138 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_340;
            }
            v139 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+4);
        // [invalid target] v20 ^ 0x588C54BEF0D2[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_340;
            }
            v140 = (int)v16;
            if (Integer.class == 0) {
                // goto LABEL_340;
            }
            if (Integer.class == 0) {
                // goto LABEL_340;
            }
            v138 = env;
            v144 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+3);
            if (((int)v16) == 0) {
                // goto LABEL_553;
            }
        // [invalid target] (int)v16[0] = /*value unresolved*/ null;
            return null;
            // goto LABEL_340;
            // label LABEL_553:
            v552 = env;
            if (NullPointerException.class == 0) {
                v339 = NativeSupport.raw(a1);
                // goto LABEL_420;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_340:
            v339 = NativeSupport.exceptionOccurred();
            // label LABEL_420:
            v114 = env;
            if (V2.class == 0) {
                // goto LABEL_435;
            }
            if ((NativeSupport.raw(a1, v339, V2.class)) == 0) {
                // goto LABEL_436;
            }
            // goto LABEL_422;
            // goto LABEL_419;
        }
        // label LABEL_61:
        if (v20 <= 0) {
            v70 = -(v20 != 0);
        }
        if (v20 > 0) {
            if (v68 != 0) {
                // label LABEL_65:
                // goto LABEL_66;
            }
            if (((int)(NativeSupport.raw(54456, v587))) != 0) {
                // label LABEL_129:
                v119 = env;
                v120 = NativeSupport.raw(a1, 2, Object.class, 0);
                v124 = Integer.valueOf();
                v120[0] = v124;
                v128 = Long.valueOf();
                v120[1] = v128;
                v132 = InternalUtil.invokeSpread();
                if (((int)v16) != ((int)(v132.intValue()))) {
                    // goto LABEL_65;
                }
                // goto LABEL_146;
                // goto LABEL_168;
                // goto LABEL_316;
            }
            // label LABEL_168:
            v149 = NativeSupport.exceptionOccurred();
            // goto LABEL_317;
            v119 = env;
            v289 = NativeSupport.raw(a1, 3, Class.class, 0);
            v119 = env;
            NativeSupport.raw(a1, v289, 0, MethodHandles.Lookup.class);
            v119 = env;
            NativeSupport.raw(a1, v289, 1, String.class);
            v119 = env;
            NativeSupport.raw(a1, v289, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_168;
            }
            v295 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_168;
            }
            // goto LABEL_168;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_168;
            }
            v297 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, aBxes);
                v148.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_168;
                }
                if (Integer.class == 0) {
                    // goto LABEL_168;
                }
                v302 = env;
                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v119 = env;
                if (Class.class == 0) {
                    // goto LABEL_316;
                }
                v305 = NativeSupport.raw(a1, 2, Class.class, 0);
                v305[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_168;
                }
                v302 = env;
                v310 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v305[1] = v310;
                if (MethodType.class == 0) {
                    // goto LABEL_168;
                }
                v312 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_168;
                }
                v119 = env;
                v314 = NativeSupport.raw(a1, 3, Object.class, 0, v305, v295);
                v314[0] = v148;
                v314[1] = "r";
                v314[2] = v312;
                v587 = InternalUtil.invokeMethodHandle();
                v587 = InternalUtil.spreadOf();
                v320 = NewGlobalRef(v587);
                v587 = sub_46EF4360ED20(a1, 54456, v320);
                // goto LABEL_129;
                // goto LABEL_168;
                // goto LABEL_316;
                v149 = NativeSupport.raw(a1);
            } else {
                v149 = NativeSupport.raw(a1);
            }
            // label LABEL_317:
            v103 = env;
            if ((NativeSupport.raw(a1, v149, V2.class)) == 0) {
                if ((v149 instanceof V2) == 0) {
                    // goto LABEL_436;
                }
                // label LABEL_422:
                // label LABEL_423:
                if (((int)(NativeSupport.raw(54466, v587))) == 0) {
                    v448 = Object.lookup();
                    return null;
                    v450 = new Class[3];
                    v450[0] = MethodHandles.Lookup.class;
                    v450[1] = String.class;
                    v450[2] = MethodType.class;
                    v457 = MethodType.methodType();
                    return null;
                    v448.findStatic();
                    return null;
                    v462 = new Class[3];
                    v462[0] = Object.class;
                    v462[1] = Long.TYPE;
                    v462[2] = Long.TYPE;
                    v471 = MethodType.methodType();
                    v473 = new Object[3];
                    v473[0] = v448;
                    v473[1] = "\u00c1";
                    v473[2] = v471;
                    v587 = InternalUtil.invokeMethodHandle();
                    v587 = InternalUtil.spreadOf();
                    v479 = NewGlobalRef(v587);
                    v587 = sub_46EF4360ED20(a1, 54466, v479);
                }
                v116 = new Object[3];
                v116[0] = v149;
                // goto LABEL_426;
            }
            if (((int)(NativeSupport.raw(54460, v587))) != 0) {
                // label LABEL_320:
                v138 = env;
                v325 = NativeSupport.raw(a1, 3, Object.class, 0);
                v325[0] = v149;
                v331 = Long.valueOf();
                v325[1] = v331;
                v332 = Long.valueOf();
                v325[2] = v332;
                v336 = InternalUtil.invokeSpread();
                if (v336 == 0) {
                    // goto LABEL_553;
                }
                Throw();
                // goto LABEL_340;
                // label LABEL_419:
                v339 = NativeSupport.raw(a1);
                // goto LABEL_420;
            }
            if (Object.class == 0) {
                // goto LABEL_340;
            }
            if (lookup == 0) {
                // goto LABEL_340;
            }
            v338 = Object.lookup();
            // goto LABEL_340;
            v138 = env;
            if (Class.class == 0) {
                // goto LABEL_419;
            }
            v406 = NativeSupport.raw(a1, 3, Class.class, 0);
            v138 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_419;
            }
            NativeSupport.raw(a1, v406, 0, MethodHandles.Lookup.class);
            v138 = env;
            if (String.class == 0) {
                // goto LABEL_419;
            }
            NativeSupport.raw(a1, v406, 1, String.class);
            v138 = env;
            if (MethodType.class == 0) {
                // goto LABEL_419;
            }
            NativeSupport.raw(a1, v406, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_340;
            }
            v413 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_340;
            }
            // goto LABEL_340;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_340;
            }
            v415 = env;
            if (self.findStatic == 0) {
                v339 = NativeSupport.raw(a1);
                // goto LABEL_420;
            }
            v580 = NativeSupport.raw(a1, "c");
            v338.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_340;
            }
            v421 = env;
            v422 = NativeSupport.raw(a1, 3, Class.class, 0, v580, v413);
            v421 = env;
            NativeSupport.raw(a1, v422, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_418:
                v433 = NativeSupport.exceptionOccurred();
                // goto LABEL_578;
            }
            v427 = env;
            if (Long.TYPE == 0) {
                v433 = NativeSupport.raw(a1);
                // goto LABEL_578;
            }
            v429 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v422[1] = v429;
            v422[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_418;
            }
            v432 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_418;
            }
            v421 = env;
            v564 = NativeSupport.raw(a1, 3, Object.class, 0, v422);
            v564[0] = v338;
            v564[1] = "\u00c1";
            v564[2] = v432;
            v587 = InternalUtil.invokeMethodHandle();
            v587 = InternalUtil.spreadOf();
            v570 = NewGlobalRef(v587);
            v587 = sub_46EF4360ED20(a1, 54460, v570);
            // goto LABEL_320;
            // goto LABEL_418;
            v433 = NativeSupport.raw(a1);
            // label LABEL_578:
            if ((v433 instanceof V2) != 0) {
                // goto LABEL_423;
            }
            // label LABEL_580:
            v445 = env;
            // goto LABEL_437;
            // goto LABEL_549;
            // label LABEL_333:
            NativeSupport.raw(a1);
            // label LABEL_334:
            // goto LABEL_436;
            // label LABEL_316:
            v149 = NativeSupport.raw(a1);
            // goto LABEL_317;
        }
        // label LABEL_66:
        if (v68 == 0) {
            if (v16 == (-1)) {
                // goto LABEL_477;
            }
            if (Object.class == 0) {
                // goto LABEL_121;
            }
            // goto LABEL_121;
            if (Long.class == 0) {
                // goto LABEL_121;
            }
            if (Long.class == 0) {
                // goto LABEL_121;
            }
            v109 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_121;
            }
            v110 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] v20 ^ 0x2AB4AFBE3222[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_121;
            }
            v480 = (int)v16;
            if (Integer.class == 0) {
                // goto LABEL_121;
            }
            if (Integer.class == 0) {
                // goto LABEL_121;
            }
            v109 = env;
            if (Integer.valueOf == 0) {
                // goto LABEL_535;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_121;
            }
            v484 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+2);
            if (((int)v16) == 0) {
                v547 = env;
                if (NullPointerException.class == 0) {
                    v111 = NativeSupport.raw(a1);
                    // goto LABEL_122;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_121;
            }
        // [invalid target] (int)v16[0] = /*value unresolved*/ null;
            // label LABEL_121:
            v111 = NativeSupport.exceptionOccurred();
            // label LABEL_122:
            v114 = env;
            if (V2.class == 0) {
                // label LABEL_435:
                NativeSupport.raw(a1);
                // goto LABEL_436;
            }
            if ((NativeSupport.raw(a1, v111, V2.class)) == 0) {
                // label LABEL_436:
                v445 = env;
                // goto LABEL_437;
            }
            if (((int)(NativeSupport.raw(54476, v587))) == 0) {
                v256 = Object.lookup();
                return null;
                v258 = new Class[3];
                v258[0] = MethodHandles.Lookup.class;
                v258[1] = String.class;
                v258[2] = MethodType.class;
                v265 = MethodType.methodType();
                return null;
                v256.findStatic();
                return null;
                v270 = new Class[3];
                v270[0] = Object.class;
                v270[1] = Long.TYPE;
                v270[2] = Long.TYPE;
                v279 = MethodType.methodType();
                v281 = new Object[3];
                v281[0] = v256;
                v281[1] = "\u00c1";
                v281[2] = v279;
                v587 = InternalUtil.invokeMethodHandle();
                v587 = InternalUtil.spreadOf();
                v287 = NewGlobalRef(v587);
                v587 = sub_46EF4360ED20(a1, 54476, v287);
            }
            v116 = new Object[3];
            v116[0] = v111;
            // label LABEL_426:
            v439 = Long.valueOf();
            v116[1] = v439;
            v440 = Long.valueOf();
            v116[2] = v440;
            v444 = InternalUtil.invokeSpread();
            if (v444 == 0) {
                // label LABEL_504:
                return null;
            }
            // goto LABEL_434;
            v109 = env;
            if (((int)(NativeSupport.raw(a1, v486, InternalUtil.M, stack))) != 0) {
                // goto LABEL_68;
            }
            // label LABEL_477:
            if (((int)(NativeSupport.raw(54479, v587))) == 0) {
                v512 = Object.lookup();
                return null;
                v514 = new Class[3];
                v514[0] = MethodHandles.Lookup.class;
                v514[1] = String.class;
                v514[2] = MethodType.class;
                v521 = MethodType.methodType();
                return null;
                v512.findStatic();
                return null;
                v526 = new Class[2];
                v526[0] = Integer.TYPE;
                v526[1] = Long.TYPE;
                v537 = MethodType.methodType();
                v539 = new Object[3];
                v539[0] = v512;
                v539[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                v539[2] = v537;
                v587 = InternalUtil.invokeMethodHandle();
                v587 = InternalUtil.spreadOf();
                v545 = NewGlobalRef(v587);
                v587 = sub_46EF4360ED20(a1, 54479, v545);
            }
            v489 = new Object[2];
            v493 = Integer.valueOf();
            v489[0] = v493;
            v497 = Long.valueOf();
            v489[1] = v497;
            v501 = InternalUtil.invokeSpread();
            return null;
            v506 = Long.valueOf(v20 ^ 0x3C2ADF4533BB);
        // [invalid target] v20 ^ 0x3C2ADF4533BB[0] = /*value unresolved*/ null;
            if (v501 == 0) {
                // goto LABEL_502;
            }
            v501[0] = /*value unresolved*/ null;
            if (self == 0) {
                // goto LABEL_502;
            }
            if ((self.h(v501)) == 0) {
                // goto LABEL_502;
            }
            // label LABEL_434:
            v445 = env;
            // label LABEL_437:
            NativeSupport.raw(a1);
            return null;
            // goto LABEL_121;
            // label LABEL_535:
            v111 = NativeSupport.raw(a1);
            // goto LABEL_122;
        }
        if (v16 == 0) {
            // goto LABEL_477;
        }
        // label LABEL_68:
        if (self == 0) {
            v170 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_552;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_192:
                v171 = NativeSupport.exceptionOccurred();
                // goto LABEL_193;
            }
        }
        if (e0.class == 0) {
            // goto LABEL_192;
        }
        if (self.d == 0) {
            // goto LABEL_192;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_192;
        }
        --LODWORD(v586[1]);
        v74 = (int)self.d;
        if (self == 0) {
            v170 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_552;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_192;
            }
            v74 = (int)self.d;
        }
        self.d = v74;
        if (NativeSupport.hasException()) {
            // goto LABEL_192;
        }
        if (Object.class == 0) {
            // goto LABEL_192;
        }
        // goto LABEL_192;
        if (Long.class == 0) {
            // goto LABEL_192;
        }
        if (Long.class == 0) {
            // goto LABEL_192;
        }
        v79 = env;
        if (Long.valueOf == 0) {
            v171 = NativeSupport.raw(a1);
            // goto LABEL_193;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_192;
        }
        v80 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] v20 ^ 0x5A40DF62332[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_192;
        }
        if (e0.class == 0) {
            // goto LABEL_192;
        }
        if (self.q == 0) {
            // goto LABEL_192;
        }
        return null;
        // goto LABEL_192;
        v170 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_192;
        // label LABEL_552:
        v171 = NativeSupport.raw(a1);
        // label LABEL_193:
        v114 = env;
        if (V2.class == 0) {
            // goto LABEL_435;
        }
        if ((NativeSupport.raw(a1, v171, V2.class)) == 0) {
            // goto LABEL_436;
        }
        if (((int)(NativeSupport.raw(54478, v587))) == 0) {
            v189 = Object.lookup();
            return null;
            v191 = new Class[3];
            v191[0] = MethodHandles.Lookup.class;
            v191[1] = String.class;
            v191[2] = MethodType.class;
            v198 = MethodType.methodType();
            return null;
            v189.findStatic();
            return null;
            v203 = new Class[3];
            v203[0] = Object.class;
            v203[1] = Long.TYPE;
            v203[2] = Long.TYPE;
            v212 = MethodType.methodType();
            v214 = new Object[3];
            v214[0] = v189;
            v214[1] = "\u00c1";
            v214[2] = v212;
            v587 = InternalUtil.invokeMethodHandle();
            v587 = InternalUtil.spreadOf();
            v220 = NewGlobalRef(v587);
            v587 = sub_46EF4360ED20(a1, 54478, v220);
        }
        v175 = new Object[3];
        v175[0] = v171;
        v180 = Long.valueOf();
        v175[1] = v180;
        v181 = Long.valueOf();
        v175[2] = v181;
        v185 = InternalUtil.invokeSpread();
        if (v185 == 0) {
            return null;
        }
        // goto LABEL_434;
    }

    // native EA: 0x46ef382eccb0  (([Ljava/lang/Object;)La/CJQ;)
    // lift confidence: low
    private CJQ B(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v32;
            long v38;
            int v40;
            long v46;
            long v49;
            long v52;
            long v55;
            long v64;
            long v66;
            long v73;
            long v78;
            long v84;
            long v87;
            long v89;
            long v95;
            int v96;
            long v104;
            long v105;
            long v106;
            long v110;
            long v115;
            int v120;
            long v125;
            long v126;
            long v129;
            long v131;
            long v136;
            long v137;
            long v141;
            long v142;
            long v146;
            long v148;
            long v155;
            long v160;
            long v169;
            long v171;
            long v177;
            long v185;
            long v191;
            long v195;
            long v205;
            long v207;
            long v213;
            long v215;
            long v219;
            long v223;
            long v227;
            long v232;
            Object[] v244 = new Object[7];
            long v245;
            long v246;

        if (arg0 == 0) {
            // goto LABEL_271;
        }
        if (arg0.length <= 0) {
            // goto LABEL_272;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_272;
        }
        if (arg0[0] == 0) {
            // goto LABEL_271;
        }
        v11 = arg0[0].longValue();
        v15 = e0.a ^ v11;
        if (((int)(NativeSupport.raw(54368, v245))) == 0) {
            v64 = Object.lookup();
            return null;
            v66 = new Class[3];
            v66[0] = MethodHandles.Lookup.class;
            v66[1] = String.class;
            v66[2] = MethodType.class;
            v73 = MethodType.methodType();
            v246 = v64.findStatic();
            return null;
            v78 = new Class[2];
            v84 = GetStaticObjectField(Long.class);
            v78[0] = v84;
            v78[1] = Long.TYPE;
            v87 = MethodType.methodType();
            v89 = new Object[3];
            v89[0] = v64;
            v89[1] = "\u00c1";
            v89[2] = v87;
            v245 = InternalUtil.invokeMethodHandle();
            v245 = InternalUtil.spreadOf();
            v95 = NewGlobalRef(v245);
            v245 = sub_46EF4360ED20(a1, 54368, v95);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v32 = Long.valueOf();
        // [invalid target] v15 ^ 0x4FC8315F3295[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_271;
        }
        v38 = Long.valueOf(v15 ^ 0x26BE0D86E12B);
        // [invalid target] v15 ^ 0x26BE0D86E12B[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_271;
        }
        v40 = self.P(v15 ^ 0x26BE0D86E12B);
        // [invalid target] self.P(v15 ^ 0x26BE0D86E12B) = self;
        if (v40 > 0) {
            if (self == 0) {
            }
        // [invalid target] if ((self.P(v15 ^ 0x26BE0D86E12B).o) == 0) {
                // goto LABEL_271;
            }
            v46 = self.P(v15 ^ 0x26BE0D86E12B).o.substring(self.d, v40);
            if (self == 0) {
            }
            v49 = (int)v40;
            if (self == 0) {
                v49 = (int)v40;
            }
            self.d = v49;
            v52 = new C0N();
            if (v52 != 0) {
                v55 = new fn();
                if (v55 != 0) {
                    if (v55 != 0) {
                        super.<init>(v46);
                        // goto LABEL_148;
                    }
                    // label LABEL_271:
                    // label LABEL_272:
                    return null;
                }
            }
            return null;
        }
        if (v15 > 0) {
            v96 = -(v15 != 1);
        }
        if (v15 <= 0) {
            // goto LABEL_257;
        }
        if (self == 0) {
            v125 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_211;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_155;
            }
        }
        if (e0.class == 0) {
            // goto LABEL_155;
        }
        if (self.o == 0) {
            // goto LABEL_155;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_155;
        }
        if (self == 0) {
            v125 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_211;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_155;
            }
        }
        if (self.d == 0) {
            // goto LABEL_155;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_155;
        }
        if (String.class == 0) {
            // goto LABEL_155;
        }
        if (self.charAt == 0) {
            // goto LABEL_155;
        }
        if (v52.o != 0) {
            if (NativeSupport.hasException()) {
                // goto LABEL_155;
            }
            if (Object.class == 0) {
                // goto LABEL_155;
            }
            // goto LABEL_155;
            if (Long.class == 0) {
                // goto LABEL_155;
            }
            if (Long.class == 0) {
                // goto LABEL_155;
            }
            v104 = env;
            if (Long.valueOf == 0) {
                // goto LABEL_215;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_155;
            }
            v105 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] v15 ^ 0x30522D83BBC9[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_155;
            }
            v106 = v52.o.charAt(self.d);
            if (Integer.class == 0) {
                // goto LABEL_155;
            }
            if (Integer.class == 0) {
                // goto LABEL_155;
            }
            v104 = env;
            if (Integer.valueOf == 0) {
                // label LABEL_215:
                v126 = NativeSupport.raw(a1);
                // label LABEL_156:
                v129 = env;
                if (V2.class != 0) {
                    if ((NativeSupport.raw(a1, v126, V2.class)) != 0) {
                        if (((int)(NativeSupport.raw(54371, v245))) == 0) {
                            v146 = Object.lookup();
                            return null;
                            v148 = new Class[3];
                            v148[0] = MethodHandles.Lookup.class;
                            v148[1] = String.class;
                            v148[2] = MethodType.class;
                            v155 = MethodType.methodType();
                            return null;
                            v146.findStatic();
                            return null;
                            v160 = new Class[3];
                            v160[0] = Object.class;
                            v160[1] = Long.TYPE;
                            v160[2] = Long.TYPE;
                            v169 = MethodType.methodType();
                            v171 = new Object[3];
                            v171[0] = v146;
                            v171[1] = "\u00c1";
                            v171[2] = v169;
                            v245 = InternalUtil.invokeMethodHandle();
                            v245 = InternalUtil.spreadOf();
                            v177 = NewGlobalRef(v245);
                            v245 = sub_46EF4360ED20(a1, 54371, v177);
                        }
                        v131 = new Object[3];
                        v131[0] = v126;
                        v136 = Long.valueOf();
                        v131[1] = v136;
                        v137 = Long.valueOf();
                        v131[2] = v137;
                        v141 = InternalUtil.invokeSpread();
                        // label LABEL_269:
                        if (v141 == 0) {
                            // goto LABEL_271;
                        }
                        v142 = env;
                        // label LABEL_171:
                        NativeSupport.raw(a1, v141);
                        return null;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v142 = env;
                // goto LABEL_171;
            }
            if (NativeSupport.hasException()) {
                // label LABEL_155:
                v126 = NativeSupport.exceptionOccurred();
                // goto LABEL_156;
            }
            v110 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+2);
            if (0xD9A188050B756F39 != 0) {
                0xD9A188050B756F39[0] = /*value unresolved*/ null;
                v104 = env;
                if (((int)(NativeSupport.raw(a1, e0.class, e0.M, stack))) != 0) {
                    v115 = new C0N();
                    if (v115 != 0) {
                        v120 = v15 ^ 0x1F428FCBAAD9;
                        v120[0] = /*value unresolved*/ null;
                        if (self == 0) {
                            // goto LABEL_271;
                        }
                        // label LABEL_148:
                        if (v115 != 0) {
                            super.<init>(self.q(v15 ^ 0x1F428FCBAAD9));
                            return null;
                        }
                        // goto LABEL_271;
                    }
                    return null;
                }
                if (((int)(NativeSupport.raw(54372, v245))) == 0) {
                    v246 = Object.lookup();
                    v185 = new Class[3];
                    v185[0] = MethodHandles.Lookup.class;
                    v185[1] = String.class;
                    v185[2] = MethodType.class;
                    v191 = MethodType.methodType();
                    v246 = v246.findStatic();
                    v195 = new Class[2];
                    v195[0] = Integer.TYPE;
                    v195[1] = Long.TYPE;
                    v205 = MethodType.methodType();
                    v207 = new Object[3];
                    v207[0] = v246;
                    v207[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                    v207[2] = v205;
                    v245 = InternalUtil.invokeMethodHandle();
                    v245 = InternalUtil.spreadOf();
                    v213 = NewGlobalRef(v245);
                    v245 = sub_46EF4360ED20(a1, 54372, v213);
                }
                v215 = new Object[2];
                v219 = Integer.valueOf();
                v215[0] = v219;
                v223 = Long.valueOf();
                v215[1] = v223;
                v227 = InternalUtil.invokeSpread();
                // label LABEL_257:
                return null;
                v232 = Long.valueOf(v15 ^ 0x26CC5D78BA50);
        // [invalid target] v15 ^ 0x26CC5D78BA50[0] = /*value unresolved*/ null;
                if (v227 == 0) {
                    // goto LABEL_271;
                }
                v227[0] = /*value unresolved*/ null;
                if (self == 0) {
                    // goto LABEL_271;
                }
                // goto LABEL_269;
                // goto LABEL_155;
                // goto LABEL_215;
                // goto LABEL_155;
            }
        }
        v125 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_155;
        // label LABEL_211:
        v126 = NativeSupport.raw(a1);
        // goto LABEL_156;
    }

    // native EA: 0x46ef382eff30  (([Ljava/lang/Object;)La/CJQ;)
    // lift confidence: low
    private CJQ i(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallBooleanMethodA x2, CallCharMethodA x5, CallNonvirtualVoidMethodA x1, CallStaticBooleanMethodA x1, CallStaticCharMethodA x1, CallStaticObjectMethodA x3, ExceptionCheck x272, ExceptionClear x42, ExceptionOccurred x73, GetArrayLength x1, GetIntField x3, GetObjectArrayElement x1, GetObjectField x5, GetStaticLongField x1, GetStaticObjectField x56, IsInstanceOf x35, NewGlobalRef x24,
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef383002b0  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private int P(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallCharMethodA x1, CallStaticBooleanMethodA x1, CallStaticObjectMethodA x2, ExceptionCheck x632, ExceptionClear x150, ExceptionOccurred x357, GetArrayLength x1, GetIntField x2, GetObjectArrayElement x1, GetObjectField x2, GetStaticLongField x1, GetStaticObjectField x154, IsInstanceOf x177, IsSameObject x16, NewGlobalRef x60, NewObjectArray x239, NewStringUTF x120, PopLocalFrame x2, SetObjectArray
        // no recoverable value in 0-byte assembly body; defaulted
        return 0;
    }

    // native EA: 0x46ef38328270  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private String q(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v29;
            int v33;
            long v42;
            long v45;
            long v52;
            long v53;
            long v54;
            long v58;
            long v63;
            long v65;
            long v67;
            long v73;
            long v75;
            long v78;
            long v84;
            long v87;
            long v93;
            long v96;
            long v98;
            long v104;
            long v106;
            long v108;
            long v111;
            long v112;
            long v118;
            long v119;
            long v123;
            long v124;
            long v126;
            byte v127;
            long v128;
            long v136;
            long v137;
            long v143;
            long v144;
            long v148;
            long v150;
            long v151;
            byte v153;
            long v155;
            long v156;
            long v158;
            long v165;
            long v167;
            long v173;
            long v174;
            long v179;
            long v181;
            long v184;
            long v185;
            long v188;
            long v193;
            long v194;
            long v198;
            long v201;
            long v203;
            long v210;
            long v215;
            long v224;
            long v226;
            long v232;
            long v236;
            long v239;
            long v243;
            long v245;
            long v251;
            long v252;
            long v257;
            long v259;
            long v262;
            long v263;
            long v267;
            long v269;
            long v271;
            long v277;
            long v281;
            long v287;
            long v290;
            long v293;
            Object[] v296 = new Object[5];
            long v297;
            long v298;

        if (arg0 == 0) {
            // goto LABEL_225;
        }
        if (arg0.length <= 0) {
            // goto LABEL_226;
        }
        if (Long.class == 0) {
            // goto LABEL_228;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_226;
        }
        if (Long.class == 0) {
            // goto LABEL_228;
        }
        if (self.longValue == 0) {
            // goto LABEL_228;
        }
        if (arg0[0] == 0) {
            // label LABEL_225:
            // label LABEL_226:
            // goto LABEL_228;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_228;
        }
        v11 = arg0[0].longValue();
        if (e0.class == 0) {
            // goto LABEL_228;
        }
        if (e0.a == 0) {
            // goto LABEL_228;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_228;
        }
        v15 = e0.a ^ v11;
        if (((int)(NativeSupport.raw(54480, v297))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_228;
            }
            if (lookup == 0) {
                // goto LABEL_228;
            }
            v73 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_228;
            }
            // goto LABEL_228;
            if (Class.class == 0) {
                // goto LABEL_228;
            }
            v75 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_228;
            }
            v78 = env;
            NativeSupport.raw(a1, v75, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_228;
            }
            v75[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_228;
            }
            v75[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_228;
            }
            v84 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_228;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_228;
            }
            if (self.findStatic == 0) {
                // goto LABEL_228;
            }
            v298 = v73.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_228;
            }
            // goto LABEL_228;
            if (Class.class == 0) {
                // goto LABEL_228;
            }
            v87 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_228;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_228;
            }
            v93 = GetStaticObjectField(Long.class);
            v87[0] = v93;
            v87[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_228;
            }
            v96 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_228;
            }
            if (Object.class == 0) {
                // goto LABEL_228;
            }
            v98 = new Object[3];
            v98[0] = v73;
            v98[1] = "\u00c1";
            v98[2] = v96;
            if (InternalUtil.class == 0) {
                // goto LABEL_228;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_228;
            }
            v297 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_228;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_228;
            }
            v297 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_228;
            }
            v104 = NewGlobalRef(v297);
            v297 = sub_46EF4360ED20(a1, 54480, v104);
        }
        if (Object.class == 0) {
            // goto LABEL_228;
        }
        v17 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_228;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_228;
        }
        v22 = Long.valueOf();
        v17[0] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_228;
        }
        v23 = Long.valueOf();
        v17[1] = v23;
        if (NativeSupport.hasException()) {
            // goto LABEL_228;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_228;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_228;
        }
        v27 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_228;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_228;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_228;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_228;
            }
        }
        if (e0.class == 0) {
            // goto LABEL_228;
        }
        if (self.d == 0) {
            // goto LABEL_228;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_228;
        }
        v29 = v15 ^ 0x2C635F32B88F;
        // label LABEL_27:
        while (1) {
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_228;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_228;
                }
            }
            if (e0.class == 0) {
                // goto LABEL_228;
            }
            if (self.d == 0) {
                // goto LABEL_228;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_228;
            }
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_228;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_228;
                }
            }
            if (self.o == 0) {
                // goto LABEL_228;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_228;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_228;
            }
            if (((int)self.d) >= ((int)(sub_46EF4360F510(a1, self.o)))) {
                break;
            }
            if (v27 != 0) {
                // goto LABEL_141;
            }
            if (self == 0) {
                v42 = env;
                if (NullPointerException.class == 0) {
                    v106 = NativeSupport.raw(a1);
                    v108 = env;
                    if (V2.class == 0) {
                        // goto LABEL_263;
                    }
                    if ((NativeSupport.raw(a1, v106, V2.class)) == 0) {
                        if ((v106 instanceof V2) == 0) {
                            // goto LABEL_291;
                        }
                        // goto LABEL_159;
                    }
                    // goto LABEL_122;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_120;
                }
            }
            // label LABEL_120:
            v106 = NativeSupport.exceptionOccurred();
            v108 = env;
            if (V2.class == 0) {
                // goto LABEL_263;
            }
            if ((NativeSupport.raw(a1, v106, V2.class)) == 0) {
                v153 = v106 instanceof V2;
                // goto LABEL_288;
            }
            // label LABEL_122:
            if (((int)(NativeSupport.raw(54481, v297))) != 0) {
                // goto LABEL_123;
            }
            // label LABEL_189:
            v156 = NativeSupport.exceptionOccurred();
            // label LABEL_286:
            v126 = env;
            if (V2.class == 0) {
                // goto LABEL_290;
            }
            v153 = NativeSupport.raw(a1, v156, V2.class);
            // label LABEL_288:
            if (v153 == 0) {
                // goto LABEL_291;
            }
            // label LABEL_159:
            // goto LABEL_160;
            v111 = env;
            if (Class.class == 0) {
                // goto LABEL_285;
            }
            v236 = NativeSupport.raw(a1, 3, Class.class, 0);
            v111 = env;
            // label LABEL_285:
            v156 = NativeSupport.raw(a1);
            // goto LABEL_286;
            NativeSupport.raw(a1, v236, 2, v239);
            if (methodType == 0) {
                // goto LABEL_189;
            }
            v243 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_189;
            }
            // goto LABEL_189;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_189;
            }
            v245 = env;
            if (self.findStatic == 0) {
                v156 = NativeSupport.raw(a1);
                // goto LABEL_286;
            }
            v293 = NativeSupport.raw(a1, "c");
            v155.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_189;
            }
            if (V2.class == 0) {
                // label LABEL_299:
                v106 = NativeSupport.exceptionOccurred();
                // goto LABEL_264;
            }
            v251 = env;
            v252 = NativeSupport.raw(a1, 3, Class.class, 0, v293, v243);
            v251 = env;
            NativeSupport.raw(a1, v252, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_284;
            }
            v257 = env;
            if (Long.TYPE == 0) {
                v263 = NativeSupport.raw(a1);
                // goto LABEL_325;
            }
            v259 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v252[1] = v259;
            v252[2] = Long.TYPE;
            // label LABEL_284:
            // label LABEL_325:
            if ((v263 instanceof V2) == 0) {
                // goto LABEL_327;
            }
            // label LABEL_160:
            if (((int)(NativeSupport.raw(54482, v297))) != 0) {
                // goto LABEL_161;
            }
            if (Object.class == 0) {
                // goto LABEL_180;
            }
            if (lookup == 0) {
                // goto LABEL_180;
            }
            v150 = Object.lookup();
            // goto LABEL_180;
            v136 = env;
            if (Class.class == 0) {
                // goto LABEL_209;
            }
            v158 = NativeSupport.raw(a1, 3, Class.class, 0);
            v136 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_209;
            }
            NativeSupport.raw(a1, v158, 0, MethodHandles.Lookup.class);
            v136 = env;
            if (String.class == 0) {
                // goto LABEL_209;
            }
            NativeSupport.raw(a1, v158, 1, String.class);
            v136 = env;
            if (MethodType.class == 0) {
                // goto LABEL_209;
            }
            NativeSupport.raw(a1, v158, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_180;
            }
            v165 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_180;
            }
            // goto LABEL_180;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_180;
            }
            v167 = env;
            if (self.findStatic == 0) {
                v151 = NativeSupport.raw(a1);
                // goto LABEL_210;
            }
            v290 = NativeSupport.raw(a1, "c");
            v150.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_180;
            }
            v173 = env;
            v174 = NativeSupport.raw(a1, 3, Class.class, 0, v290, v165);
            v173 = env;
            NativeSupport.raw(a1, v174, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_208:
                v185 = NativeSupport.exceptionOccurred();
                // goto LABEL_314;
            }
            v179 = env;
            if (Long.TYPE == 0) {
                v185 = NativeSupport.raw(a1);
                // goto LABEL_314;
            }
            v181 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v174[1] = v181;
            v174[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_208;
            }
            v184 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_208;
            }
            v173 = env;
            v271 = NativeSupport.raw(a1, 3, Object.class, 0, v174);
            v271[0] = v150;
            v271[1] = "\u00c1";
            v271[2] = v184;
            v297 = InternalUtil.invokeMethodHandle();
            v297 = InternalUtil.spreadOf();
            v277 = NewGlobalRef(v297);
            v297 = sub_46EF4360ED20(a1, 54482, v277);
            // label LABEL_161:
            v136 = env;
            v137 = NativeSupport.raw(a1, 3, Object.class, 0);
            v137[0] = v263;
            if (Long.class == 0) {
                // goto LABEL_180;
            }
            if (Long.class == 0) {
                // goto LABEL_180;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_180;
            }
            v143 = Long.valueOf();
            v137[1] = v143;
            if (NativeSupport.hasException()) {
                // goto LABEL_180;
            }
            v144 = Long.valueOf();
            v137[2] = v144;
            if (NativeSupport.hasException()) {
                // goto LABEL_180;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_180;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_180;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_180;
            }
            v148 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_180;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_180;
            }
            if (v148 != 0) {
                Throw();
                // label LABEL_180:
                v151 = NativeSupport.exceptionOccurred();
                // goto LABEL_210;
            }
            v267 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_180;
            v151 = NativeSupport.raw(a1);
            // label LABEL_210:
            v126 = env;
            if (V2.class == 0) {
                // goto LABEL_290;
            }
            if ((NativeSupport.raw(a1, v151, V2.class)) == 0) {
                // goto LABEL_291;
            }
            // goto LABEL_212;
            // label LABEL_209:
            v151 = NativeSupport.raw(a1);
            // goto LABEL_210;
            // goto LABEL_208;
            v185 = NativeSupport.raw(a1);
            // label LABEL_314:
            if ((v185 instanceof V2) != 0) {
                // goto LABEL_213;
            }
            // label LABEL_327:
            Throw(v185);
            // goto LABEL_228;
            // goto LABEL_299;
            v251 = env;
            v281 = NativeSupport.raw(a1, 3, Object.class, 0, v252);
            v281[0] = v155;
            v281[1] = "\u00c1";
            v281[2] = v262;
            v297 = InternalUtil.invokeMethodHandle();
            v297 = InternalUtil.spreadOf();
            v287 = NewGlobalRef(v297);
            v297 = sub_46EF4360ED20(a1, 54481, v287);
            // label LABEL_123:
            v111 = env;
            v112 = NativeSupport.raw(a1, 3, Object.class, 0);
            v112[0] = v185;
            v118 = Long.valueOf();
            v112[1] = v118;
            v119 = Long.valueOf();
            v112[2] = v119;
            v123 = InternalUtil.invokeSpread();
            if (v123 != 0) {
                Throw();
            } else {
                v269 = env;
                if (NullPointerException.class == 0) {
                    v156 = NativeSupport.raw(a1);
                    // goto LABEL_286;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_189;
            // goto LABEL_285;
            // goto LABEL_284;
            v263 = NativeSupport.raw(a1);
            // goto LABEL_325;
            if (self == 0) {
                v45 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_184;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_156;
                }
            }
            if (e0.class == 0) {
                // goto LABEL_156;
            }
            if (self.d == 0) {
                // goto LABEL_156;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_156;
            }
            if (String.class == 0) {
                // goto LABEL_156;
            }
            if (self.charAt == 0) {
                // goto LABEL_156;
            }
            if (v123 == 0) {
                // goto LABEL_154;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_156;
            }
            if (Object.class == 0) {
                // goto LABEL_156;
            }
            // goto LABEL_156;
            if (Long.class == 0) {
                // goto LABEL_156;
            }
            if (Long.class == 0) {
                // goto LABEL_156;
            }
            v52 = env;
            if (Long.valueOf == 0) {
                // goto LABEL_139;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_156;
            }
            v53 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
            v29[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_156;
            }
            v54 = v123.charAt(self.d);
            if (Integer.class == 0) {
                // goto LABEL_156;
            }
            if (Integer.class == 0) {
                // goto LABEL_156;
            }
            v52 = env;
            if (Integer.valueOf == 0) {
                // goto LABEL_139;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_156;
            }
            v58 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+2);
            if ((v123.charAt(self.d)) == 0) {
                // label LABEL_154:
                v45 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_156:
                    v128 = NativeSupport.exceptionOccurred();
                } else {
                    // label LABEL_184:
                    v128 = NativeSupport.raw(a1);
                }
                // label LABEL_157:
                v108 = env;
                if ((NativeSupport.raw(a1, v128, V2.class)) == 0) {
                    v127 = v128 instanceof V2;
                    // label LABEL_175:
                    if (v127 == 0) {
                        // goto LABEL_291;
                    }
                    // label LABEL_212:
                    // label LABEL_213:
                    if (((int)(NativeSupport.raw(54484, v297))) != 0) {
                        // label LABEL_214:
                        v188 = new Object[3];
                        v188[0] = v128;
                        v193 = Long.valueOf();
                        v188[1] = v193;
                        v194 = Long.valueOf();
                        v188[2] = v194;
                        v198 = InternalUtil.invokeSpread();
                        if (v198 == 0) {
                            // goto LABEL_225;
                        }
                        Throw();
                        // goto LABEL_228;
                    }
                    v201 = Object.lookup();
                    v203 = new Class[3];
                    v203[0] = MethodHandles.Lookup.class;
                    v203[1] = String.class;
                    v203[2] = MethodType.class;
                    v210 = MethodType.methodType();
                    v201.findStatic();
                    v215 = new Class[3];
                    v215[0] = Object.class;
                    v215[1] = Long.TYPE;
                    v215[2] = Long.TYPE;
                    v224 = MethodType.methodType();
                    v226 = new Object[3];
                    v226[0] = v201;
                    v226[1] = "\u00c1";
                    v226[2] = v224;
                    v297 = InternalUtil.invokeMethodHandle();
                    v297 = InternalUtil.spreadOf();
                    v232 = NewGlobalRef(v297);
                    v297 = sub_46EF4360ED20(a1, 54484, v232);
                    // goto LABEL_214;
                    // label LABEL_228:
                    if (0 != 0) {
                        PopLocalFrame(0);
                    }
                    return null;
                }
                // goto LABEL_159;
                // label LABEL_263:
                NativeSupport.raw(a1);
                // label LABEL_264:
                // goto LABEL_291;
            }
            0xDAE7943479C46C7F[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_156;
            }
            if (e0.class == 0) {
                // goto LABEL_156;
            }
            if (e0.class == 0) {
                // goto LABEL_156;
            }
            v52 = env;
            if (e0.M == 0) {
                // label LABEL_139:
                v128 = NativeSupport.raw(a1);
                // goto LABEL_157;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_156;
            }
            if (((int)(NativeSupport.raw(a1, e0.class, e0.M, stack))) == 0) {
                break;
            }
            if (self == 0) {
                v63 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_265;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_136;
                }
            }
            // label LABEL_136:
            v124 = NativeSupport.exceptionOccurred();
            // goto LABEL_137;
            ++LODWORD(v296[1]);
            v67 = (int)self;
            // goto LABEL_86;
            v63 = env;
            if (NullPointerException.class == 0) {
                // label LABEL_265:
                v124 = NativeSupport.raw(a1);
                // label LABEL_137:
                v126 = env;
                v127 = NativeSupport.raw(a1, v124, V2.class);
                // goto LABEL_175;
                // label LABEL_290:
                NativeSupport.raw(a1);
                // label LABEL_291:
                Throw(v124);
                // goto LABEL_228;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            v67 = (int)self;
            // label LABEL_86:
            field(v65) = v67;
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            v33 = 0 + 1;
            if (0 >= 0xFF) {
                // goto LABEL_27;
            }
        }
        // label LABEL_141:
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_228;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_228;
            }
        }
        if (e0.class == 0) {
            // goto LABEL_228;
        }
        if (self.o == 0) {
            // goto LABEL_228;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_228;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_228;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_228;
            }
        }
        if (self.d == 0) {
            // goto LABEL_228;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_228;
        }
        if (String.class == 0) {
            // goto LABEL_228;
        }
        if (self.substring == 0) {
            // goto LABEL_228;
        }
        if (self.o == 0) {
            // goto LABEL_225;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_228;
        }
        if (0 != 0) {
            PopLocalFrame(self.o.substring(self.d, self.d));
        }
    }

    // native EA: 0x46ef3832b990  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private String d(Object[] arg0) {
            byte v11;
            long v15;
            byte v18;
            int v20;
            long v24;
            int v25;
            long v28;
            long v31;
            long v37;
            long v38;
            long v39;
            long v43;
            int v46;
            int v50;
            long v62;
            long v66;
            long v68;
            long v69;
            long v76;
            long v78;
            long v84;
            long v87;
            long v92;
            long v94;
            long v96;
            long v102;
            long v104;
            long v105;
            long v109;
            long v113;
            long v117;
            long v120;
            long v131;
            long v133;
            long v135;
            long v137;
            long v145;
            long v148;
            long v153;
            long v166;
            long v168;
            long v174;
            long v176;
            long v177;
            long v178;
            long v180;
            long v183;
            long v187;
            long v191;
            long v195;
            long v200;
            long v205;
            long v207;
            long v214;
            long v219;
            long v229;
            long v231;
            long v237;
            long v243;
            long v244;
            long v246;
            long v248;
            long v253;
            long v254;
            long v258;
            long v263;
            long v269;
            long v270;
            long v274;
            long v276;
            long v278;
            long v285;
            long v287;
            long v293;
            long v294;
            long v299;
            long v301;
            long v304;
            long v306;
            long v312;
            long v313;
            long v317;
            long v322;
            long v323;
            long v327;
            long v329;
            long v331;
            long v338;
            long v343;
            long v352;
            long v354;
            long v360;
            long v363;
            long v365;
            long v372;
            long v377;
            long v386;
            long v388;
            long v394;
            long v396;
            long v398;
            long v402;
            long v408;
            long v414;
            Object[] v415 = new Object[6];
            long v416;
            long v417;
            long v419;
            long v421;
            long v422;
            long v423;
            int v426;
            int v427;
            long v433;
            long v434;

        if (arg0 == 0) {
            // goto LABEL_300;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_301;
        }
        if (Long.class == 0) {
            // goto LABEL_303;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // goto LABEL_172;
        }
        if (Long.class == 0) {
            // goto LABEL_303;
        }
        if (self.longValue == 0) {
            // goto LABEL_303;
        }
        if (arg0[1] == 0) {
            // goto LABEL_300;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_303;
        }
        v15 = arg0[1].longValue();
        if (arg0 == 0) {
            // goto LABEL_300;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if (Integer.class == 0) {
            // goto LABEL_303;
        }
        v18 = arg0[0] instanceof Integer;
        if (v18 == 0) {
            // label LABEL_172:
            // goto LABEL_301;
        }
        if (Integer.class == 0) {
            // goto LABEL_303;
        }
        if (self.intValue == 0) {
            // goto LABEL_303;
        }
        if (arg0[0] == 0) {
            // goto LABEL_300;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_303;
        }
        v20 = arg0[0].intValue();
        if (e0.class == 0) {
            // goto LABEL_303;
        }
        if (e0.a == 0) {
            // goto LABEL_303;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_303;
        }
        v24 = v15 ^ 0x36D956D337E8;
        v25 = ((int)v15) ^ 0x37E8;
        if (StringBuilder.class == 0) {
            // goto LABEL_303;
        }
        v28 = new StringBuilder();
        if (v28 == 0) {
            // goto LABEL_303;
        }
        if (self. >= init>) {
            // goto LABEL_303;
        }
        if (v28 == 0) {
            // label LABEL_300:
            // label LABEL_301:
            if (NullPointerException.class == 0) {
                // goto LABEL_303;
            }
            // goto LABEL_302;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_303;
        }
        if (((int)(NativeSupport.raw(54483, v417))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_303;
            }
            if (lookup == 0) {
                // goto LABEL_303;
            }
            v423 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_303;
            }
            // goto LABEL_303;
            if (Class.class == 0) {
                // goto LABEL_303;
            }
            v145 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_303;
            }
            v148 = env;
            NativeSupport.raw(a1, v145, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_303;
            }
            v145[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_303;
            }
            v145[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_303;
            }
            v153 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_303;
            }
            if (e0.class == 0) {
                // goto LABEL_303;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_303;
            }
            if (self.findStatic == 0) {
                // goto LABEL_303;
            }
            v419 = v423.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_303;
            }
            // goto LABEL_303;
            if (Class.class == 0) {
                // goto LABEL_303;
            }
            v421 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_303;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_303;
            }
            v421[0] = Long.TYPE;
            v421[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_303;
            }
            v166 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_303;
            }
            if (Object.class == 0) {
                // goto LABEL_303;
            }
            v168 = new Object[3];
            v168[0] = v423;
            v168[1] = "\u00c1";
            v168[2] = v166;
            if (InternalUtil.class == 0) {
                // goto LABEL_303;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_303;
            }
            v417 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_303;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_303;
            }
            v417 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_303;
            }
            v174 = NewGlobalRef(v417);
            v417 = sub_46EF4360ED20(a1, 54483, v174);
        }
        if (Object.class == 0) {
            // goto LABEL_303;
        }
        v31 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_303;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_303;
        }
        v37 = Long.valueOf();
        v38 = env;
        NativeSupport.raw(a1, v31, 0, v37);
        if (NativeSupport.hasException()) {
            // goto LABEL_303;
        }
        v39 = Long.valueOf();
        v31[1] = v39;
        if (NativeSupport.hasException()) {
            // goto LABEL_303;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_303;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_303;
        }
        v43 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_303;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_303;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_303;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_303;
            }
        }
        if (e0.class == 0) {
            // goto LABEL_303;
        }
        if (self.d == 0) {
            // goto LABEL_303;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_303;
        }
        v434 = v15 ^ 0x67D576816AF6;
        v427 = (int)(v24 >>> 32);
        v46 = -(v15 != 1);
        if (v15 <= 0) {
        }
        v423 = 1;
        v422 = v15 ^ 0x54C7DC36623CE0E5;
        v426 = ((int)v24) >> 16;
        // label LABEL_44:
        while (1) {
            v421 = self.d;
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_303;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_303;
                }
            }
            if (e0.class == 0) {
                // goto LABEL_303;
            }
            if (self.d == 0) {
                // goto LABEL_303;
            }
            v414 = self.d;
            if (NativeSupport.hasException()) {
                // goto LABEL_303;
            }
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_303;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_303;
                }
            }
            if (self.o == 0) {
                // goto LABEL_303;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_303;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_303;
            }
            if (((int)v414) >= ((int)(sub_46EF4360F510(a1, self.o)))) {
                // label LABEL_211:
                if (((int)(NativeSupport.raw(54495, v417))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_303;
                    }
                    if (lookup == 0) {
                        // goto LABEL_303;
                    }
                    v205 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_303;
                    }
                    // goto LABEL_303;
                    if (Class.class == 0) {
                        // goto LABEL_303;
                    }
                    v207 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_303;
                    }
                    v207[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_303;
                    }
                    v207[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_303;
                    }
                    v207[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_303;
                    }
                    v214 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_303;
                    }
                    // goto LABEL_303;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_303;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_303;
                    }
                    v205.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_303;
                    }
                    // goto LABEL_303;
                    if (Class.class == 0) {
                        // goto LABEL_303;
                    }
                    v219 = new Class[2];
                    if (Integer.class == 0) {
                        // goto LABEL_303;
                    }
                    if (Integer.TYPE == 0) {
                        // goto LABEL_303;
                    }
                    v219[0] = Integer.TYPE;
                    if (Long.class == 0) {
                        // goto LABEL_303;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_303;
                    }
                    v219[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_303;
                    }
                    v229 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_303;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_303;
                    }
                    v231 = new Object[3];
                    v231[0] = v205;
                    v231[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                    v231[2] = v229;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_303;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_303;
                    }
                    v417 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_303;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_303;
                    }
                    v417 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_303;
                    }
                    v237 = NewGlobalRef(v417);
                    v417 = sub_46EF4360ED20(a1, 54495, v237);
                }
                if (Object.class == 0) {
                    // goto LABEL_303;
                }
                v183 = new Object[2];
                if (Integer.class == 0) {
                    // goto LABEL_303;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_303;
                }
                v187 = Integer.valueOf();
                v183[0] = v187;
                if (NativeSupport.hasException()) {
                    // goto LABEL_303;
                }
                if (Long.class == 0) {
                    // goto LABEL_303;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_303;
                }
                v191 = Long.valueOf();
                v183[1] = v191;
                if (NativeSupport.hasException()) {
                    // goto LABEL_303;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_303;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_303;
                }
                v195 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_303;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_303;
                }
                // label LABEL_223:
                if (Object.class == 0) {
                    // goto LABEL_303;
                }
                // goto LABEL_303;
                if (Long.class == 0) {
                    // goto LABEL_303;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_303;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_303;
                }
                v200 = Long.valueOf(v434);
                v434[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_303;
                }
                if (v195 == 0) {
                    // goto LABEL_300;
                }
                v195[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_303;
                }
                if (e0.class == 0) {
                    // goto LABEL_303;
                }
                if (self.h == 0) {
                    // goto LABEL_303;
                }
                if (self == 0) {
                    // goto LABEL_300;
                }
                v414 = self.h(v195);
                // label LABEL_297:
                if (NativeSupport.hasException()) {
                    // goto LABEL_303;
                }
                if (v414 != 0) {
                    // goto LABEL_299;
                }
                // goto LABEL_300;
            }
            if (v15 <= 0) {
                // goto LABEL_223;
            }
            if (v43 != 0) {
                // goto LABEL_211;
            }
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_303;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_303;
                }
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_303;
            }
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_303;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_303;
                }
            }
            if (self.d == 0) {
                // goto LABEL_303;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_303;
            }
            ++LODWORD(v415[2]);
            v62 = (int)self;
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_303;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_303;
                }
                v62 = (int)self;
            }
            self.d = v62;
            if (NativeSupport.hasException()) {
                // goto LABEL_303;
            }
            if (String.class == 0) {
                // goto LABEL_303;
            }
            if (self.charAt == 0) {
                // goto LABEL_303;
            }
            if (self.o == 0) {
                // goto LABEL_300;
            }
            v414 = self.o.charAt(self);
            if (NativeSupport.hasException()) {
                // goto LABEL_303;
            }
            if (((int)v414) == v20) {
                break;
            }
            if (((int)(NativeSupport.raw(54488, v417))) != 0) {
                // goto LABEL_109;
            }
            if (Object.class == 0) {
                // goto LABEL_203;
            }
            if (lookup == 0) {
                // goto LABEL_203;
            }
            v66 = Object.lookup();
            // goto LABEL_203;
            v68 = env;
            if (Class.class == 0) {
                // goto LABEL_209;
            }
            v69 = NativeSupport.raw(a1, 3, Class.class, 0);
            v68 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_209;
            }
            NativeSupport.raw(a1, v69, 0, MethodHandles.Lookup.class);
            v68 = env;
            if (String.class == 0) {
                // goto LABEL_209;
            }
            NativeSupport.raw(a1, v69, 1, String.class);
            v68 = env;
            if (MethodType.class == 0) {
                // goto LABEL_209;
            }
            NativeSupport.raw(a1, v69, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_203;
            }
            v76 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_203;
            }
            // goto LABEL_203;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_203;
            }
            v78 = env;
            if (self.findStatic == 0) {
                v176 = NativeSupport.raw(a1);
                // label LABEL_307:
                v180 = env;
                if ((NativeSupport.raw(a1, v176, V2.class)) == 0) {
                    if ((v176 instanceof V2) == 0) {
                        // goto LABEL_440;
                    }
                    // goto LABEL_361;
                }
                // goto LABEL_309;
                // label LABEL_323:
                NativeSupport.raw(a1);
                // goto LABEL_324;
            }
            NativeSupport.raw(a1, aBxes);
            v433 = v66.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_203;
            }
            if (Integer.class == 0) {
                // goto LABEL_203;
            }
            v84 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_281;
            }
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v68 = env;
            if (Class.class == 0) {
                // label LABEL_209:
                v176 = NativeSupport.raw(a1);
                // goto LABEL_307;
            }
            v87 = NativeSupport.raw(a1, 2, Class.class, 0);
            v87[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_203;
            }
            v84 = env;
            if (Long.TYPE == 0) {
                // label LABEL_281:
                v176 = NativeSupport.raw(a1);
                // goto LABEL_307;
            }
            v92 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v87[1] = v92;
            if (MethodType.class == 0) {
                // goto LABEL_203;
            }
            v94 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_203;
            }
            v68 = env;
            if (Object.class == 0) {
                // goto LABEL_209;
            }
            v96 = NativeSupport.raw(a1, 3, Object.class, 0, v87, v76);
            v96[0] = v66;
            v96[1] = "r";
            v96[2] = v94;
            // label LABEL_203:
            v176 = NativeSupport.exceptionOccurred();
            // goto LABEL_307;
            v102 = NewGlobalRef(v417);
            v417 = sub_46EF4360ED20(a1, 54488, v102);
            // label LABEL_109:
            v104 = env;
            if (Object.class == 0) {
                v177 = NativeSupport.raw(a1);
                // label LABEL_205:
                v180 = env;
                if ((NativeSupport.raw(a1, v177, V2.class)) == 0) {
                    if ((v177 instanceof V2) == 0) {
                        // goto LABEL_440;
                    }
                    // goto LABEL_361;
                }
                // label LABEL_309:
                if (((int)(NativeSupport.raw(54490, v417))) != 0) {
                    // goto LABEL_310;
                }
                if (Object.class == 0) {
                    // goto LABEL_358;
                }
                if (lookup == 0) {
                    // goto LABEL_358;
                }
                v276 = Object.lookup();
                // goto LABEL_358;
                v131 = env;
                if (Class.class == 0) {
                    // goto LABEL_355;
                }
                v278 = NativeSupport.raw(a1, 3, Class.class, 0);
                v131 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_355;
                }
                NativeSupport.raw(a1, v278, 0, MethodHandles.Lookup.class);
                v131 = env;
                if (String.class == 0) {
                    // goto LABEL_355;
                }
                NativeSupport.raw(a1, v278, 1, String.class);
                v131 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_355;
                }
                NativeSupport.raw(a1, v278, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_358;
                }
                v285 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_358;
                }
                // goto LABEL_358;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_358;
                }
                v287 = env;
                if (self.findStatic == 0) {
                    v313 = NativeSupport.raw(a1);
                    // goto LABEL_359;
                }
                v408 = NativeSupport.raw(a1, "c");
                v276.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_358:
                    v313 = NativeSupport.exceptionOccurred();
                    // goto LABEL_359;
                }
                v293 = env;
                v294 = NativeSupport.raw(a1, 3, Class.class, 0, v408, v285);
                v293 = env;
                NativeSupport.raw(a1, v294, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_352;
                }
                v299 = env;
                if (Long.TYPE == 0) {
                    v312 = NativeSupport.raw(a1);
                    // goto LABEL_451;
                }
                v301 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v294[1] = v301;
                v294[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_352;
                }
                v304 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_352;
                }
                v293 = env;
                v306 = NativeSupport.raw(a1, 3, Object.class, 0, v294);
                v306[0] = v276;
                v306[1] = "\u00c1";
                v306[2] = v304;
                v417 = InternalUtil.invokeMethodHandle();
                v417 = InternalUtil.spreadOf();
                v402 = NewGlobalRef(v417);
                v417 = sub_46EF4360ED20(a1, 54490, v402);
                // label LABEL_310:
                v131 = env;
                v263 = NativeSupport.raw(a1, 3, Object.class, 0);
                v263[0] = v177;
                v269 = Long.valueOf();
                v263[1] = v269;
                v270 = Long.valueOf();
                v263[2] = v270;
                v274 = InternalUtil.invokeSpread();
                if (v274 != 0) {
                    Throw();
                } else {
                    // label LABEL_356:
                    v120 = env;
                    if (NullPointerException.class == 0) {
                        // label LABEL_402:
                        v313 = NativeSupport.raw(a1);
                        // goto LABEL_359;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_358;
                // label LABEL_355:
                v313 = NativeSupport.raw(a1);
                // label LABEL_359:
                v246 = env;
                if (V2.class == 0) {
                    // goto LABEL_406;
                }
                if ((NativeSupport.raw(a1, v313, V2.class)) != 0) {
                    // goto LABEL_361;
                }
                // label LABEL_440:
                Throw(v313);
                // goto LABEL_303;
                // label LABEL_352:
                v312 = NativeSupport.exceptionOccurred();
                // label LABEL_451:
                if ((v312 instanceof V2) != 0) {
                    // goto LABEL_362;
                }
                Throw(v312);
                // goto LABEL_303;
                v312 = NativeSupport.raw(a1);
                // goto LABEL_451;
                v178 = NativeSupport.exceptionOccurred();
                // label LABEL_324:
                // goto LABEL_440;
                // goto LABEL_323;
            }
            v105 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_204;
            }
            if (Integer.class == 0) {
                // goto LABEL_204;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_204;
            }
            v109 = Integer.valueOf();
            v105[0] = v109;
            if (NativeSupport.hasException()) {
                // goto LABEL_203;
            }
            if (Long.class == 0) {
                // goto LABEL_204;
            }
            if (Long.class == 0) {
                // goto LABEL_204;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_204;
            }
            v113 = Long.valueOf();
            v105[1] = v113;
            if (NativeSupport.hasException()) {
                // goto LABEL_203;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_204;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_204;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_204;
            }
            v117 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_203;
            }
            // label LABEL_204:
            v177 = NativeSupport.exceptionOccurred();
            // goto LABEL_205;
            if (NativeSupport.hasException()) {
                // goto LABEL_203;
            }
            if (((int)v312) != ((int)(v117.method()))) {
                // goto LABEL_170;
            }
            if (self == 0) {
                v120 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_402;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_403:
                    v178 = NativeSupport.exceptionOccurred();
                    v246 = env;
                    if ((NativeSupport.raw(a1, v178, V2.class)) == 0) {
                        // goto LABEL_440;
                    }
                    // label LABEL_361:
                    // label LABEL_362:
                    if (((int)(NativeSupport.raw(54494, v417))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_303;
                        }
                        if (lookup == 0) {
                            // goto LABEL_303;
                        }
                        v329 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_303;
                        }
                        // goto LABEL_303;
                        if (Class.class == 0) {
                            // goto LABEL_303;
                        }
                        v331 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_303;
                        }
                        v331[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_303;
                        }
                        v331[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_303;
                        }
                        v331[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_303;
                        }
                        v338 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_303;
                        }
                        // goto LABEL_303;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_303;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_303;
                        }
                        v329.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_303;
                        }
                        // goto LABEL_303;
                        if (Class.class == 0) {
                            // goto LABEL_303;
                        }
                        v343 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_303;
                        }
                        v343[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_303;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_303;
                        }
                        v343[1] = Long.TYPE;
                        v343[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_303;
                        }
                        v352 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_303;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_303;
                        }
                        v354 = new Object[3];
                        v354[0] = v329;
                        v354[1] = "\u00c1";
                        v354[2] = v352;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_303;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_303;
                        }
                        v417 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_303;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_303;
                        }
                        v417 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_303;
                        }
                        v360 = NewGlobalRef(v417);
                        v417 = sub_46EF4360ED20(a1, 54494, v360);
                    }
                    v317 = new Object[3];
                    v317[0] = v178;
                    v322 = Long.valueOf();
                    v317[1] = v322;
                    v323 = Long.valueOf();
                    v317[2] = v323;
                    v327 = InternalUtil.invokeSpread();
                    if (v327 != 0) {
                        // label LABEL_299:
                        Throw();
                        // goto LABEL_303;
                    }
                    // label LABEL_302:
                    // label LABEL_303:
                    if (0 != 0) {
                        PopLocalFrame(0);
                    }
                    return null;
                    // label LABEL_406:
                    NativeSupport.raw(a1);
                    // goto LABEL_440;
                }
            }
            if (e0.class == 0) {
                // goto LABEL_358;
            }
            if (self.o == 0) {
                // goto LABEL_358;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_403;
            }
            if (self == 0) {
                v120 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_402;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_358;
                }
            }
            if (self.d == 0) {
                // goto LABEL_358;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_358;
            }
            --LODWORD(v415[2]);
            if (StringBuilder.class == 0) {
                // goto LABEL_358;
            }
            if (self.append == 0) {
                // goto LABEL_358;
            }
            if (v327 == 0) {
                // goto LABEL_356;
            }
            v414 = v327.append(0x907C91C208CBF9F.o, v421, self.d);
            if (NativeSupport.hasException()) {
                // goto LABEL_358;
            }
            if (Object.class == 0) {
                // goto LABEL_358;
            }
            // goto LABEL_358;
            if (Integer.class == 0) {
                // goto LABEL_358;
            }
            if (Integer.class == 0) {
                // goto LABEL_358;
            }
            v131 = env;
            if (Integer.valueOf == 0) {
                // goto LABEL_355;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_358;
            }
            v416 = 2;
            v133 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+5);
            if (v25 == 0) {
                // goto LABEL_356;
            }
            v25[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_358;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_358;
            }
            v135 = Integer.valueOf(v426);
            if (v426 == 0) {
                // goto LABEL_356;
            }
            v426[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_358;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_358;
            }
            v137 = Integer.valueOf(v427);
            if (v427 == 0) {
                // goto LABEL_356;
            }
            v427[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_358;
            }
            if (e0.class == 0) {
                // goto LABEL_358;
            }
            if (self.C == 0) {
                // goto LABEL_358;
            }
            if (self == 0) {
                // goto LABEL_356;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_358;
            }
            if (StringBuilder.class == 0) {
                // goto LABEL_358;
            }
            if (self.append == 0) {
                // goto LABEL_358;
            }
            if (v414 == 0) {
                // goto LABEL_356;
            }
            v414 = v414.append(self.C(v427));
            if (NativeSupport.hasException()) {
                // goto LABEL_358;
            }
            if (self == 0) {
                v120 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_402;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_358;
                }
            }
            v414 = self.d;
            if (NativeSupport.hasException()) {
                // goto LABEL_358;
            }
            // label LABEL_170:
            v50 = 0 + 1;
            if (0 >= 0xFF) {
                v414 = *((&0) + 1);
                // goto LABEL_44;
            }
        }
        if (self == 0) {
            v243 = env;
            if (NullPointerException.class == 0) {
                v178 = NativeSupport.raw(a1);
                v396 = env;
                if (V2.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_440;
                }
                if ((NativeSupport.raw(a1, v178, V2.class)) == 0) {
                    // goto LABEL_440;
                }
                // label LABEL_287:
                if (((int)(NativeSupport.raw(54486, v417))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_303;
                    }
                    if (lookup == 0) {
                        // goto LABEL_303;
                    }
                    v363 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_303;
                    }
                    // goto LABEL_303;
                    if (Class.class == 0) {
                        // goto LABEL_303;
                    }
                    v365 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_303;
                    }
                    v365[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_303;
                    }
                    v365[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_303;
                    }
                    v365[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_303;
                    }
                    v372 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_303;
                    }
                    // goto LABEL_303;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_303;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_303;
                    }
                    v363.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_303;
                    }
                    // goto LABEL_303;
                    if (Class.class == 0) {
                        // goto LABEL_303;
                    }
                    v377 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_303;
                    }
                    v377[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_303;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_303;
                    }
                    v377[1] = Long.TYPE;
                    v377[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_303;
                    }
                    v386 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_303;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_303;
                    }
                    v388 = new Object[3];
                    v388[0] = v363;
                    v388[1] = "\u00c1";
                    v388[2] = v386;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_303;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_303;
                    }
                    v417 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_303;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_303;
                    }
                    v417 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_303;
                    }
                    v394 = NewGlobalRef(v417);
                    v417 = sub_46EF4360ED20(a1, 54486, v394);
                }
                if (Object.class == 0) {
                    // goto LABEL_303;
                }
                v248 = new Object[3];
                v248[0] = v178;
                if (Long.class == 0) {
                    // goto LABEL_303;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_303;
                }
                v253 = Long.valueOf();
                v248[1] = v253;
                if (NativeSupport.hasException()) {
                    // goto LABEL_303;
                }
                v254 = Long.valueOf();
                v248[2] = v254;
                if (NativeSupport.hasException()) {
                    // goto LABEL_303;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_303;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_303;
                }
                v258 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_303;
                }
                // goto LABEL_297;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_265;
            // goto LABEL_284;
        }
        // label LABEL_265:
        // label LABEL_284:
        v244 = NativeSupport.exceptionOccurred();
        // goto LABEL_285;
        if (self == 0) {
            v398 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_269;
            // goto LABEL_284;
            // goto LABEL_446;
        }
        // label LABEL_269:
        if (self.d == 0) {
            // goto LABEL_284;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_284;
        }
        --LODWORD(v415[2]);
        if (StringBuilder.class == 0) {
            // goto LABEL_284;
        }
        if (self.append == 0) {
            // goto LABEL_284;
        }
        if (v258 == 0) {
            // goto LABEL_444;
        }
        v414 = v258.append(0x907C91C208CBF9F, v421, self.d);
        if (NativeSupport.hasException()) {
            // goto LABEL_284;
        }
        if (self.toString == 0) {
            // goto LABEL_284;
        }
        if (v414 == 0) {
            // label LABEL_444:
            v398 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_284;
            // label LABEL_446:
            v244 = NativeSupport.raw(a1);
            // label LABEL_285:
            v246 = env;
            if (V2.class == 0) {
                // goto LABEL_406;
            }
            if ((NativeSupport.raw(a1, v244, V2.class)) == 0) {
                // goto LABEL_440;
            }
            // goto LABEL_287;
        }
        v414 = v414.toString();
        if (NativeSupport.hasException()) {
            // goto LABEL_284;
        }
        if (0 != 0) {
            PopLocalFrame(v414);
        }
    }

    // native EA: 0x46ef38330cb0  (([Ljava/lang/Object;)C)
    // lift confidence: low
    private char C(Object[] arg0) {
            byte v11;
            int v15;
            int v18;
            long v21;
            long v25;
            long v27;
            long v32;
            long v33;
            long v37;
            long v38;
            long v44;
            long v48;
            long v50;
            long v57;
            long v61;
            long v69;
            long v71;
            long v77;
            boolean v80;
            long v82;
            long v83;
            long v87;
            long v91;
            long v95;
            long v100;
            long v106;
            long v107;
            long v110;
            long v113;
            long v119;
            long v120;
            long v124;
            long v126;
            long v127;
            long v131;
            long v138;
            long v140;
            long v145;
            long v146;
            long v151;
            long v153;
            long v156;
            long v157;
            long v160;
            long v162;
            long v169;
            long v177;
            long v179;
            long v180;
            long v184;
            long v186;
            long v188;
            long v194;
            long v196;
            long v198;
            long v203;
            long v204;
            long v208;
            long v209;
            long v213;
            long v215;
            long v222;
            long v227;
            long v236;
            long v238;
            long v244;
            long v247;
            long v251;
            long v255;
            long v258;
            long v261;
            long v263;
            long v273;
            long v280;
            long v286;
            long v289;
            long v293;
            long v295;
            long v299;
            long v303;
            long v308;
            long v313;
            long v317;
            long v321;
            long v325;
            long v328;
            long v332;
            long v334;
            long v338;
            long v342;
            long v350;
            long v354;
            long v359;
            long v363;
            long v367;
            long v375;
            long v376;
            long v377;
            long v381;
            long v386;
            long v387;
            long v391;
            long v393;
            long v395;
            long v402;
            long v407;
            long v417;
            long v419;
            long v425;
            long v427;
            long v429;
            long v436;
            long v445;
            long v452;
            long v454;
            long v460;
            long v462;
            long v464;
            long v466;
            long v473;
            long v482;
            long v489;
            long v491;
            long v497;
            long v499;
            long v501;
            long v508;
            long v517;
            long v524;
            long v526;
            long v532;
            long v534;
            long v536;
            long v538;
            long v545;
            long v550;
            long v559;
            long v561;
            long v567;
            long v569;
            long v576;
            long v585;
            long v592;
            long v594;
            long v600;
            long v602;
            long v609;
            long v618;
            long v625;
            long v627;
            long v633;
            long v635;
            long v641;
            long v646;
            long v650;
            long v652;
            long v668;
            long v669;
            Object[] v670 = new Object[5];
            long v671;
            long v672;
            long v673;

        if (arg0 == 0) {
            // goto LABEL_223;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_224;
        }
        v11 = arg0[2] instanceof Integer;
        if (v11 == 0) {
            // label LABEL_53:
            // goto LABEL_224;
        }
        if (arg0[2] == 0) {
            // goto LABEL_223;
        }
        v15 = LOWORD(arg0[2].intValue());
        if (arg0 == 0) {
            // goto LABEL_223;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[1] instanceof Integer) != 0) {
            if (arg0[1] == 0) {
                // goto LABEL_223;
            }
            v18 = arg0[1].intValue();
            if (arg0 == 0) {
                // goto LABEL_223;
            }
            if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
                // goto LABEL_3;
            }
            if ((arg0[0] instanceof Integer) != 0) {
                if (arg0[0] == 0) {
                    // goto LABEL_223;
                }
                v21 = (((long)((int)(arg0[0].intValue()))) << 32) | ((int)(v18 << 16));
                v669 = v15 | v21;
                v25 = v669 ^ e0.a;
                if (((int)(NativeSupport.raw(54487, v668))) == 0) {
                    v48 = Object.lookup();
                    return 0;
                    v50 = new Class[3];
                    v50[0] = MethodHandles.Lookup.class;
                    v50[1] = String.class;
                    v50[2] = MethodType.class;
                    v57 = MethodType.methodType();
                    v673 = v48.findStatic();
                    return 0;
                    v61 = new Class[2];
                    v61[0] = Long.TYPE;
                    v61[1] = Long.TYPE;
                    v69 = MethodType.methodType();
                    v71 = new Object[3];
                    v71[0] = v48;
                    v71[1] = "\u00c1";
                    v71[2] = v69;
                    v668 = InternalUtil.invokeMethodHandle();
                    v668 = InternalUtil.spreadOf();
                    v77 = NewGlobalRef(v668);
                    v668 = sub_46EF4360ED20(a1, 54487, v77);
                }
                v27 = new Object[2];
                v32 = Long.valueOf();
                v27[0] = v32;
                v33 = Long.valueOf();
                v27[1] = v33;
                v37 = InternalUtil.invokeSpread();
                v38 = v25 ^ 0x527FDD28F481;
                if (v37 == 0) {
                    if (self == 0) {
                        v106 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_155;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_123;
                        }
                    }
                    if (e0.class == 0) {
                        // goto LABEL_123;
                    }
                    if (self.d == 0) {
                        // goto LABEL_123;
                    }
                    v669 = self.d;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_123;
                    }
                    // label LABEL_86:
                    v80 = ((int)v669) == ((int)(sub_46EF4360F510(a1, self.o)));
                    if (!v80) {
                        // goto LABEL_36;
                    }
                    if (((int)(NativeSupport.raw(54491, v668))) != 0) {
                        // label LABEL_91:
                        v82 = env;
                        v83 = NativeSupport.raw(a1, 2, Object.class, 0);
                        if (Integer.class == 0) {
                            // goto LABEL_148;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_148;
                        }
                        if (Integer.valueOf == 0) {
                            // goto LABEL_148;
                        }
                        v87 = Integer.valueOf();
                        v83[0] = v87;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_148;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_148;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_148;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_148;
                        }
                        v91 = Long.valueOf();
                        v83[1] = v91;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_148;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_148;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_148;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_148;
                        }
                        v95 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_148;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_148;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_148;
                        }
                        // goto LABEL_148;
                        if (Long.class == 0) {
                            // goto LABEL_148;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_148;
                        }
                        v82 = env;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_148;
                        }
                        v100 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
                        v38[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_148;
                        }
                        if (v95 == 0) {
                            // goto LABEL_256;
                        }
                        v95[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_148;
                        }
                        if (e0.class == 0) {
                            // goto LABEL_148;
                        }
                        if (self.h == 0) {
                            // goto LABEL_148;
                        }
                        if (self == 0) {
                            // label LABEL_256:
                            v177 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_148;
                            // label LABEL_412:
                            v127 = NativeSupport.raw(a1);
                            // label LABEL_208:
                            v196 = env;
                            if (V2.class != 0) {
                                if ((NativeSupport.raw(a1, v127, V2.class)) != 0) {
                                    // goto LABEL_210;
                                }
                            } else {
                                // label LABEL_408:
                                NativeSupport.raw(a1);
                            }
                            // goto LABEL_409;
                        }
                        v669 = self.h(v95);
                        // label LABEL_138:
                        if (NativeSupport.hasException()) {
                            // label LABEL_148:
                            v127 = NativeSupport.exceptionOccurred();
                            // goto LABEL_208;
                        }
                        if (v669 != 0) {
                            Throw();
                            // goto LABEL_148;
                        }
                        // goto LABEL_256;
                        // goto LABEL_207;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_148;
                    }
                    if (lookup == 0) {
                        // goto LABEL_148;
                    }
                    v160 = Object.lookup();
                    // goto LABEL_148;
                    v82 = env;
                    if (Class.class == 0) {
                        // goto LABEL_207;
                    }
                    v162 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v82 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_207;
                    }
                    NativeSupport.raw(a1, v162, 0, MethodHandles.Lookup.class);
                    v82 = env;
                    if (String.class == 0) {
                        // goto LABEL_207;
                    }
                    NativeSupport.raw(a1, v162, 1, String.class);
                    v82 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_207;
                    }
                    NativeSupport.raw(a1, v162, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_148;
                    }
                    v169 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_148;
                    }
                    // goto LABEL_148;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_148;
                    }
                    v140 = env;
                    v652 = NativeSupport.raw(a1, "a");
                    v160.findStatic();
                    // goto LABEL_148;
                    v82 = env;
                    if (Class.class == 0) {
                        // goto LABEL_207;
                    }
                    v671 = NativeSupport.raw(a1, 2, Class.class, 0, v652, v169, MethodHandles.Lookup.class, v668);
                    if (Integer.class == 0) {
                        // goto LABEL_148;
                    }
                    v177 = env;
                    if (Integer.TYPE == 0) {
                        // goto LABEL_412;
                    }
                    v179 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v180 = env;
                    NativeSupport.raw(a1, v671, 0, v179);
                    if (Long.class == 0) {
                        // goto LABEL_148;
                    }
                    v177 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_412;
                    }
                    v184 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v671[1] = v184;
                    if (MethodType.class == 0) {
                        // goto LABEL_148;
                    }
                    v186 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_148;
                    }
                    v82 = env;
                    if (Object.class == 0) {
                        // goto LABEL_207;
                    }
                    v188 = NativeSupport.raw(a1, 3, Object.class, 0, v671);
                    v188[0] = v160;
                    v188[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                    v188[2] = v186;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_148;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_148;
                    }
                    v668 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_148;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_148;
                    }
                    v668 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_148;
                    }
                    v194 = NewGlobalRef(v668);
                    v668 = sub_46EF4360ED20(a1, 54491, v194);
                    // goto LABEL_91;
                    // label LABEL_255:
                    v127 = NativeSupport.raw(a1);
                    // goto LABEL_208;
                    // goto LABEL_123;
                    v106 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_86;
                    // label LABEL_123:
                    v107 = NativeSupport.exceptionOccurred();
                    // goto LABEL_124;
                    // label LABEL_155:
                    v107 = NativeSupport.raw(a1);
                    // label LABEL_124:
                    v110 = env;
                    if (V2.class != 0) {
                        if ((NativeSupport.raw(a1, v107, V2.class)) == 0) {
                            if ((v107 instanceof V2) != 0) {
                                // label LABEL_210:
                                // goto LABEL_211;
                            }
                            // label LABEL_409:
                            v209 = env;
                            // goto LABEL_410;
                        }
                        if (((int)(NativeSupport.raw(54489, v668))) != 0) {
                            // label LABEL_127:
                            v82 = env;
                            v113 = NativeSupport.raw(a1, 3, Object.class, 0, v27);
                            v113[0] = v107;
                            if (Long.class == 0) {
                                // goto LABEL_148;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_148;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_148;
                            }
                            v119 = Long.valueOf();
                            v113[1] = v119;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_148;
                            }
                            v120 = Long.valueOf();
                            v113[2] = v120;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_148;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_148;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_148;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_148;
                            }
                            v124 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_148;
                            }
                            // goto LABEL_138;
                            // label LABEL_207:
                            v127 = NativeSupport.raw(a1);
                            // goto LABEL_208;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_148;
                        }
                        if (lookup == 0) {
                            // goto LABEL_148;
                        }
                        v126 = Object.lookup();
                        // goto LABEL_148;
                        v82 = env;
                        if (Class.class == 0) {
                            // goto LABEL_207;
                        }
                        v131 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v82 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_207;
                        }
                        NativeSupport.raw(a1, v131, 0, MethodHandles.Lookup.class);
                        v82 = env;
                        if (String.class == 0) {
                            // goto LABEL_207;
                        }
                        NativeSupport.raw(a1, v131, 1, String.class);
                        v82 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_207;
                        }
                        NativeSupport.raw(a1, v131, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_148;
                        }
                        v138 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_148;
                        }
                        // goto LABEL_148;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_148;
                        }
                        v140 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_255;
                        }
                        v650 = NativeSupport.raw(a1, "c");
                        v126.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_148;
                        }
                        v145 = env;
                        v146 = NativeSupport.raw(a1, 3, Class.class, 0, v650, v138, MethodHandles.Lookup.class, v668);
                        v145 = env;
                        NativeSupport.raw(a1, v146, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_174;
                        }
                        v151 = env;
                        if (Long.TYPE == 0) {
                            v157 = NativeSupport.raw(a1);
                            // goto LABEL_621;
                        }
                        v153 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v146[1] = v153;
                        v146[2] = Long.TYPE;
                        // label LABEL_174:
                        // label LABEL_621:
                        if ((v157 instanceof V2) == 0) {
                            v209 = env;
                            // goto LABEL_410;
                        }
                        // label LABEL_211:
                        if (((int)(NativeSupport.raw(54492, v668))) == 0) {
                            v213 = Object.lookup();
                            return 0;
                            v215 = new Class[3];
                            v215[0] = MethodHandles.Lookup.class;
                            v215[1] = String.class;
                            v215[2] = MethodType.class;
                            v222 = MethodType.methodType();
                            return 0;
                            v213.findStatic();
                            return 0;
                            v227 = new Class[3];
                            v227[0] = Object.class;
                            v227[1] = Long.TYPE;
                            v227[2] = Long.TYPE;
                            v236 = MethodType.methodType();
                            v238 = new Object[3];
                            v238[0] = v213;
                            v238[1] = "\u00c1";
                            v238[2] = v236;
                            v668 = InternalUtil.invokeMethodHandle();
                            v668 = InternalUtil.spreadOf();
                            v244 = NewGlobalRef(v668);
                            v668 = sub_46EF4360ED20(a1, 54492, v244);
                        }
                        v198 = new Object[3];
                        v198[0] = v157;
                        v203 = Long.valueOf();
                        v198[1] = v203;
                        v204 = Long.valueOf();
                        v198[2] = v204;
                        v208 = InternalUtil.invokeSpread();
                        if (v208 != 0) {
                            // label LABEL_222:
                            v209 = env;
                            // label LABEL_410:
                            NativeSupport.raw(a1);
                            return 0;
                        }
                        // label LABEL_223:
                        // label LABEL_224:
                        // label LABEL_225:
                        return 0;
                        v145 = env;
                        v635 = NativeSupport.raw(a1, 3, Object.class, 0, v146);
                        v635[0] = v126;
                        v635[1] = "\u00c1";
                        v635[2] = v156;
                        v668 = InternalUtil.invokeMethodHandle();
                        v668 = InternalUtil.spreadOf();
                        v641 = NewGlobalRef(v668);
                        v668 = sub_46EF4360ED20(a1, 54489, v641);
                        // goto LABEL_127;
                        // goto LABEL_174;
                        v157 = NativeSupport.raw(a1);
                        // goto LABEL_621;
                        NativeSupport.exceptionOccurred();
                    } else {
                        NativeSupport.raw(a1);
                    }
                    // goto LABEL_409;
                }
                // label LABEL_36:
                if (self == 0) {
                }
                if (self == 0) {
                }
                ++LODWORD(v670[2]);
                v44 = (int)self;
                if (self == 0) {
                    v44 = (int)self;
                }
                self.d = v44;
                if (v208.o == 0) {
                    // goto LABEL_223;
                }
                v669 = v208.o.charAt(self);
                if (v37 != 0) {
                    return 0;
                }
                switch ((int)v669) {
                    case 10:
                    case 34:
                    case 39:
                    case 47:
                    case 92:
                        return 0;
                    case 98:
                        v669 = 23733;
                        if (((int)(NativeSupport.raw(54498, v668))) != 0) {
                            // goto LABEL_324;
                        }
                        v427 = Object.lookup();
                        v429 = new Class[3];
                        v429[0] = MethodHandles.Lookup.class;
                        v429[1] = String.class;
                        v429[2] = MethodType.class;
                        v436 = MethodType.methodType();
                        v427.findStatic();
                        v445 = new Class[2];
                        v445[0] = Integer.TYPE;
                        v445[1] = Long.TYPE;
                        v452 = MethodType.methodType();
                        v454 = new Object[3];
                        v454[0] = v427;
                        v454[1] = "r";
                        v454[2] = v452;
                        v668 = InternalUtil.invokeMethodHandle();
                        v668 = InternalUtil.spreadOf();
                        v460 = NewGlobalRef(v668);
                        v668 = sub_46EF4360ED20(a1, 54498, v460);
                        // label LABEL_324:
                        v313 = new Object[2];
                        v317 = Integer.valueOf();
                        v313[0] = v317;
                        v321 = Long.valueOf();
                        v313[1] = v321;
                        v325 = InternalUtil.invokeSpread();
                        // goto LABEL_370;
                        return 0;
                    case 102:
                        v669 = 7132;
                        if (((int)(NativeSupport.raw(54501, v668))) != 0) {
                            // goto LABEL_338;
                        }
                        v462 = Object.lookup();
                        v569 = new Class[3];
                        v569[0] = MethodHandles.Lookup.class;
                        v569[1] = String.class;
                        v569[2] = MethodType.class;
                        v576 = MethodType.methodType();
                        v462.findStatic();
                        v585 = new Class[2];
                        v585[0] = Integer.TYPE;
                        v585[1] = Long.TYPE;
                        v592 = MethodType.methodType();
                        v594 = new Object[3];
                        v594[0] = v462;
                        v594[1] = "r";
                        v594[2] = v592;
                        v668 = InternalUtil.invokeMethodHandle();
                        v668 = InternalUtil.spreadOf();
                        v600 = NewGlobalRef(v668);
                        v668 = sub_46EF4360ED20(a1, 54501, v600);
                        // label LABEL_338:
                        v328 = new Object[2];
                        v332 = Integer.valueOf();
                        v328[0] = v332;
                        // goto LABEL_362;
                        return 0;
                    case 110:
                        v669 = 23265;
                        if (((int)(NativeSupport.raw(54499, v668))) != 0) {
                            // goto LABEL_344;
                        }
                        v464 = Object.lookup();
                        v466 = new Class[3];
                        v466[0] = MethodHandles.Lookup.class;
                        v466[1] = String.class;
                        v466[2] = MethodType.class;
                        v473 = MethodType.methodType();
                        v464.findStatic();
                        v482 = new Class[2];
                        v482[0] = Integer.TYPE;
                        v482[1] = Long.TYPE;
                        v489 = MethodType.methodType();
                        v491 = new Object[3];
                        v491[0] = v464;
                        v491[1] = "r";
                        v491[2] = v489;
                        v668 = InternalUtil.invokeMethodHandle();
                        v668 = InternalUtil.spreadOf();
                        v497 = NewGlobalRef(v668);
                        v668 = sub_46EF4360ED20(a1, 54499, v497);
                        // label LABEL_344:
                        v334 = new Object[2];
                        v338 = Integer.valueOf();
                        v334[0] = v338;
                        v342 = Long.valueOf();
                        v334[1] = v342;
                        v325 = InternalUtil.invokeSpread();
                        // goto LABEL_370;
                        return 0;
                    case 114:
                        v669 = 26682;
                        if (((int)(NativeSupport.raw(54500, v668))) != 0) {
                            // goto LABEL_358;
                        }
                        v499 = Object.lookup();
                        v501 = new Class[3];
                        v501[0] = MethodHandles.Lookup.class;
                        v501[1] = String.class;
                        v501[2] = MethodType.class;
                        v508 = MethodType.methodType();
                        v499.findStatic();
                        v517 = new Class[2];
                        v517[0] = Integer.TYPE;
                        v517[1] = Long.TYPE;
                        v524 = MethodType.methodType();
                        v526 = new Object[3];
                        v526[0] = v499;
                        v526[1] = "r";
                        v526[2] = v524;
                        v668 = InternalUtil.invokeMethodHandle();
                        v668 = InternalUtil.spreadOf();
                        v532 = NewGlobalRef(v668);
                        v668 = sub_46EF4360ED20(a1, 54500, v532);
                        // label LABEL_358:
                        v328 = new Object[2];
                        v350 = Integer.valueOf();
                        v328[0] = v350;
                        // label LABEL_362:
                        v354 = Long.valueOf();
                        v328[1] = v354;
                        v325 = InternalUtil.invokeSpread();
                        // goto LABEL_370;
                        return 0;
                    case 116:
                        v669 = 29762;
                        if (((int)(NativeSupport.raw(54497, v668))) != 0) {
                            // goto LABEL_372;
                        }
                        v534 = Object.lookup();
                        v602 = new Class[3];
                        v602[0] = MethodHandles.Lookup.class;
                        v602[1] = String.class;
                        v602[2] = MethodType.class;
                        v609 = MethodType.methodType();
                        v534.findStatic();
                        v618 = new Class[2];
                        v618[0] = Integer.TYPE;
                        v618[1] = Long.TYPE;
                        v625 = MethodType.methodType();
                        v627 = new Object[3];
                        v627[0] = v534;
                        v627[1] = "r";
                        v627[2] = v625;
                        v668 = InternalUtil.invokeMethodHandle();
                        v668 = InternalUtil.spreadOf();
                        v633 = NewGlobalRef(v668);
                        v668 = sub_46EF4360ED20(a1, 54497, v633);
                        // label LABEL_372:
                        v359 = new Object[2];
                        v363 = Integer.valueOf();
                        v359[0] = v363;
                        v367 = Long.valueOf();
                        v359[1] = v367;
                        v325 = InternalUtil.invokeSpread();
                        // label LABEL_370:
                        v669 = v325.intValue();
                        return 0;
                    case 117:
                        if (Object.class == 0) {
                            // goto LABEL_392;
                        }
                        // goto LABEL_392;
                        if (Long.class == 0) {
                            // goto LABEL_392;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_392;
                        }
                        v375 = env;
                        if (Long.valueOf != 0) {
                            if (NativeSupport.hasException()) {
                                // goto LABEL_392;
                            }
                            v376 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] v25 ^ 0x3185B3A995BE[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_392;
                            }
                            if (e0.class == 0) {
                                // goto LABEL_392;
                            }
                            if (self.W == 0) {
                                // goto LABEL_392;
                            }
                            v669 = self.W(v25 ^ 0x3185B3A995BE);
                            return 0;
                            // goto LABEL_392;
                            v646 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // label LABEL_392:
                            v377 = NativeSupport.exceptionOccurred();
                            // goto LABEL_393;
                            v377 = NativeSupport.raw(a1);
                        } else {
                            v377 = NativeSupport.raw(a1);
                        }
                        // label LABEL_393:
                        v196 = env;
                        if (V2.class == 0) {
                            // goto LABEL_408;
                        }
                        if ((NativeSupport.raw(a1, v377, V2.class)) == 0) {
                            // goto LABEL_409;
                        }
                        if (((int)(NativeSupport.raw(54496, v668))) == 0) {
                            v536 = Object.lookup();
                            return 0;
                            v538 = new Class[3];
                            v538[0] = MethodHandles.Lookup.class;
                            v538[1] = String.class;
                            v538[2] = MethodType.class;
                            v545 = MethodType.methodType();
                            return 0;
                            v536.findStatic();
                            return 0;
                            v550 = new Class[3];
                            v550[0] = Object.class;
                            v550[1] = Long.TYPE;
                            v550[2] = Long.TYPE;
                            v559 = MethodType.methodType();
                            v561 = new Object[3];
                            v561[0] = v536;
                            v561[1] = "\u00c1";
                            v561[2] = v559;
                            v668 = InternalUtil.invokeMethodHandle();
                            v668 = InternalUtil.spreadOf();
                            v567 = NewGlobalRef(v668);
                            v668 = sub_46EF4360ED20(a1, 54496, v567);
                        }
                        v381 = new Object[3];
                        v381[0] = v377;
                        v386 = Long.valueOf();
                        v381[1] = v386;
                        v387 = Long.valueOf();
                        v381[2] = v387;
                        v391 = InternalUtil.invokeSpread();
                        if (v391 != 0) {
                            // goto LABEL_222;
                        }
                        // goto LABEL_225;
                        return 0;
                    default:
                        if (((int)(NativeSupport.raw(54502, v668))) == 0) {
                            v393 = Object.lookup();
                            return 0;
                            v395 = new Class[3];
                            v395[0] = MethodHandles.Lookup.class;
                            v395[1] = String.class;
                            v395[2] = MethodType.class;
                            v402 = MethodType.methodType();
                            return 0;
                            v672 = v393.findStatic();
                            return 0;
                            v407 = new Class[2];
                            v407[0] = Integer.TYPE;
                            v407[1] = Long.TYPE;
                            v417 = MethodType.methodType();
                            v419 = new Object[3];
                            v419[0] = v393;
                            v419[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                            v419[2] = v417;
                            v668 = InternalUtil.invokeMethodHandle();
                            v668 = InternalUtil.spreadOf();
                            v425 = NewGlobalRef(v668);
                            v668 = sub_46EF4360ED20(a1, 54502, v425);
                        }
                        v247 = new Object[2];
                        v251 = Integer.valueOf();
                        v247[0] = v251;
                        v255 = Long.valueOf();
                        v247[1] = v255;
                        v258 = InternalUtil.invokeSpread();
                        if (((int)(NativeSupport.raw(54503, v668))) == 0) {
                            v261 = Object.lookup();
                            return 0;
                            v263 = new Class[5];
                            v263[0] = MethodHandles.Lookup.class;
                            v263[1] = String.class;
                            v263[2] = MethodType.class;
                            v263[3] = String.class;
                            v263[4] = Object[].class;
                            v273 = MethodType.methodType();
                            return 0;
                            v673 = v261.findStatic();
                            v280 = new Class[2];
                            v280[0] = String.class;
                            v280[1] = Character.TYPE;
                            v286 = MethodType.methodType();
                            v289 = new Object[4];
                            v289[0] = v261;
                            v289[1] = "makeConcatWithConstants";
                            v289[2] = v286;
                            v289[3] = "\u0001\u0001";
                            v668 = InternalUtil.invokeMethodHandle();
                            v668 = InternalUtil.spreadOf();
                            v293 = NewGlobalRef(v668);
                            v668 = sub_46EF4360ED20(a1, 54503, v293);
                        }
                        v295 = new Object[2];
                        v295[0] = v258;
                        v299 = Character.valueOf();
                        v295[1] = v299;
                        v303 = InternalUtil.invokeSpread();
                        return 0;
                        v308 = Long.valueOf(v38);
                        v38[0] = /*value unresolved*/ null;
                        if (v303 == 0) {
                            // goto LABEL_321;
                        }
                        v303[0] = /*value unresolved*/ null;
                        v669 = self.h(v303);
                        if (v669 != 0) {
                            // goto LABEL_222;
                        }
                        // label LABEL_321:
                        // goto LABEL_225;
                        return 0;
                }
            }
        }
        // goto LABEL_53;
    }

    // native EA: 0x46ef38338b00  (([Ljava/lang/Object;)C)
    // lift confidence: low
    private char W(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallCharMethodA x1, CallObjectMethodA x3, CallStaticObjectMethodA x2, ExceptionCheck x296, ExceptionClear x66, ExceptionOccurred x120, GetArrayLength x1, GetIntField x5, GetObjectArrayElement x1, GetObjectField x3, GetStaticLongField x1, GetStaticObjectField x65, IsInstanceOf x67, NewGlobalRef x28, NewObjectArray x111, NewStringUTF x57, PopLocalFrame x2, SetIntField x1, SetObjectArrayElement x304,
        // no recoverable value in 0-byte assembly body; defaulted
        return 0;
    }

    // native EA: 0x46ef3834b2c0  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private int K(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallCharMethodA x3, CallIntMethodA x1, CallObjectMethodA x1, CallStaticObjectMethodA x2, CallVoidMethodA x1, ExceptionCheck x360, ExceptionClear x64, ExceptionOccurred x152, GetArrayLength x1, GetIntField x7, GetObjectArrayElement x1, GetObjectField x7, GetStaticLongField x1, GetStaticObjectField x73, IsInstanceOf x76, NewGlobalRef x32, NewObjectArray x128, NewStringUTF x64, PopLocalFrame x2, SetI
        // no recoverable value in 0-byte assembly body; defaulted
        return 0;
    }

    // native EA: 0x46ef38360f70  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void d(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            int v29;
            long v42;
            long v46;
            long v48;
            long v49;
            long v56;
            long v58;
            long v63;
            long v66;
            long v71;
            long v73;
            long v75;
            long v81;
            long v83;
            long v87;
            long v91;
            long v98;
            long v100;
            long v101;
            long v108;
            long v110;
            long v116;
            long v119;
            long v124;
            long v126;
            long v128;
            long v134;
            long v136;
            long v137;
            long v141;
            long v145;
            long v149;
            long v155;
            long v157;
            long v164;
            long v169;
            long v175;
            long v178;
            long v180;
            long v186;
            long v187;
            long v188;
            long v190;
            long v192;
            long v197;
            long v198;
            long v202;
            long v204;
            long v206;
            long v209;
            long v210;
            long v216;
            long v217;
            long v221;
            long v223;
            long v225;
            long v232;
            long v237;
            long v246;
            long v248;
            long v254;
            byte v257;
            long v259;
            long v260;
            long v264;
            long v271;
            long v273;
            long v279;
            long v280;
            long v285;
            long v287;
            long v290;
            long v291;
            long v294;
            long v296;
            long v303;
            long v308;
            long v317;
            long v319;
            long v326;
            long v328;
            long v334;
            long v339;
            long v343;
            Object[] v344 = new Object[3];
            long v346;
            long v349;
            long v350;
            long v356;
            long v357;
            long v358;

        if (arg0 == 0) {
            // goto LABEL_197;
        }
        if (arg0.length <= 0) {
            // goto LABEL_198;
        }
        if (Long.class == 0) {
            // goto LABEL_200;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_198;
        }
        if (Long.class == 0) {
            // goto LABEL_200;
        }
        if (self.longValue == 0) {
            // goto LABEL_200;
        }
        if (arg0[0] == 0) {
            // label LABEL_197:
            // label LABEL_198:
            // goto LABEL_200;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_200;
        }
        v11 = arg0[0].longValue();
        if (e0.class == 0) {
            // goto LABEL_200;
        }
        if (e0.a == 0) {
            // goto LABEL_200;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_200;
        }
        v15 = e0.a ^ v11;
        if (((int)(NativeSupport.raw(54566, v346))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_200;
            }
            if (lookup == 0) {
                // goto LABEL_200;
            }
            v155 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_200;
            }
            // goto LABEL_200;
            if (Class.class == 0) {
                // goto LABEL_200;
            }
            v157 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_200;
            }
            v157[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_200;
            }
            v157[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_200;
            }
            v157[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_200;
            }
            v164 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_200;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_200;
            }
            if (self.findStatic == 0) {
                // goto LABEL_200;
            }
            v349 = v155.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_200;
            }
            // goto LABEL_200;
            if (Class.class == 0) {
                // goto LABEL_200;
            }
            v169 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_200;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_200;
            }
            v175 = GetStaticObjectField(Long.class);
            v169[0] = v175;
            v169[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_200;
            }
            v178 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_200;
            }
            if (Object.class == 0) {
                // goto LABEL_200;
            }
            v180 = new Object[3];
            v180[0] = v155;
            v180[1] = "\u00c1";
            v180[2] = v178;
            if (InternalUtil.class == 0) {
                // goto LABEL_200;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_200;
            }
            v346 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_200;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_200;
            }
            v346 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_200;
            }
            v186 = NewGlobalRef(v346);
            v346 = sub_46EF4360ED20(a1, 54566, v186);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v357 = v15 ^ 0x15876EF430824BE7;
        v358 = v15 ^ 0x314674E157E77933;
        // label LABEL_23:
        while (1) {
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    break;
                }
                if (NativeSupport.hasException()) {
                    break;
                }
            }
            if (e0.class == 0) {
                break;
            }
            if (self.d == 0) {
                break;
            }
            v343 = self.d;
            if (NativeSupport.hasException()) {
                break;
            }
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    break;
                }
                if (NativeSupport.hasException()) {
                    break;
                }
            }
            if (self.o == 0) {
                break;
            }
            if (NativeSupport.hasException()) {
                break;
            }
            if ((NativeSupport.hasException()) || (((int)v343) >= ((int)(sub_46EF4360F510(a1, self.o))))) {
                break;
            }
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    break;
                }
                if (NativeSupport.hasException()) {
                    break;
                }
            }
            if (NativeSupport.hasException()) {
                break;
            }
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    break;
                }
                if (NativeSupport.hasException()) {
                    break;
                }
            }
            if (self.d == 0) {
                break;
            }
            if (NativeSupport.hasException()) {
                break;
            }
            ++LODWORD(v344[2]);
            v42 = (int)self;
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    break;
                }
                if (NativeSupport.hasException()) {
                    break;
                }
                v42 = (int)self;
            }
            self.d = v42;
            if (NativeSupport.hasException()) {
                break;
            }
            if (String.class == 0) {
                break;
            }
            if (self.charAt == 0) {
                break;
            }
            if (self.o == 0) {
                // goto LABEL_197;
            }
            v343 = self.o.charAt(self);
            if (NativeSupport.hasException()) {
                break;
            }
            v350 = v343;
            if (v15 >= 0) {
                if (v27 == 0) {
                    if (((int)(NativeSupport.raw(54567, v346))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_203;
                        }
                        if (lookup == 0) {
                            // goto LABEL_203;
                        }
                        v98 = Object.lookup();
                        // goto LABEL_203;
                        v100 = env;
                        if (Class.class == 0) {
                            // goto LABEL_255;
                        }
                        v101 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v100 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_255;
                        }
                        NativeSupport.raw(a1, v101, 0, MethodHandles.Lookup.class);
                        v100 = env;
                        if (String.class == 0) {
                            // goto LABEL_255;
                        }
                        NativeSupport.raw(a1, v101, 1, String.class);
                        v100 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_255;
                        }
                        NativeSupport.raw(a1, v101, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_203;
                        }
                        v108 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_203;
                        }
                        // goto LABEL_203;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_203;
                        }
                        v110 = env;
                        if (self.findStatic == 0) {
                            v204 = NativeSupport.raw(a1);
                            // label LABEL_204:
                            v206 = env;
                            if ((NativeSupport.raw(a1, v204, V2.class)) != 0) {
                                // goto LABEL_206;
                            }
                            v257 = v204 instanceof V2;
                            // label LABEL_287:
                            if (v257 != 0) {
                                // label LABEL_288:
                                // goto LABEL_289;
                            }
                            // label LABEL_319:
                            Throw(v204);
                            break;
                            // label LABEL_262:
                            NativeSupport.raw(a1);
                            // label LABEL_263:
                            // goto LABEL_319;
                        }
                        NativeSupport.raw(a1, aBxes);
                        v356 = v98.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_203;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_203;
                        }
                        v116 = env;
                        if (Integer.TYPE == 0) {
                            // goto LABEL_264;
                        }
                        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                        v100 = env;
                        if (Class.class == 0) {
                            // label LABEL_255:
                            v204 = NativeSupport.raw(a1);
                            // goto LABEL_204;
                        }
                        v119 = NativeSupport.raw(a1, 2, Class.class, 0);
                        v119[0] = Integer.TYPE;
                        if (Long.class == 0) {
                            // goto LABEL_203;
                        }
                        v116 = env;
                        if (Long.TYPE == 0) {
                            // label LABEL_264:
                            v204 = NativeSupport.raw(a1);
                            // goto LABEL_204;
                        }
                        v124 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v119[1] = v124;
                        if (MethodType.class == 0) {
                            // goto LABEL_203;
                        }
                        v126 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_203;
                        }
                        v100 = env;
                        if (Object.class == 0) {
                            // goto LABEL_255;
                        }
                        v128 = NativeSupport.raw(a1, 3, Object.class, 0, v119, v108);
                        v128[0] = v98;
                        v128[1] = "r";
                        v128[2] = v126;
                        // label LABEL_203:
                        v204 = NativeSupport.exceptionOccurred();
                        // goto LABEL_204;
                        v134 = NewGlobalRef(v346);
                        v346 = sub_46EF4360ED20(a1, 54567, v134);
                    }
                    v136 = env;
                    if (Object.class == 0) {
                        v188 = NativeSupport.raw(a1);
                        v206 = env;
                        if (V2.class == 0) {
                            // goto LABEL_262;
                        }
                        if ((NativeSupport.raw(a1, v188, V2.class)) == 0) {
                            if ((v188 instanceof V2) != 0) {
                                // goto LABEL_288;
                            }
                            // goto LABEL_319;
                        }
                        // label LABEL_206:
                        if (((int)(NativeSupport.raw(54570, v346))) != 0) {
                            // label LABEL_207:
                            v209 = env;
                            v210 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v210[0] = v188;
                            v216 = Long.valueOf();
                            v210[1] = v216;
                            v217 = Long.valueOf();
                            v210[2] = v217;
                            v221 = InternalUtil.invokeSpread();
                            if (v221 != 0) {
                                Throw();
                                // goto LABEL_254;
                            }
                            v326 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_254;
                            v260 = NativeSupport.raw(a1);
                            // label LABEL_285:
                            v190 = env;
                            v257 = NativeSupport.raw(a1, v260, V2.class);
                            // goto LABEL_287;
                            // label LABEL_318:
                            NativeSupport.raw(a1);
                            // goto LABEL_319;
                            // label LABEL_254:
                            v260 = NativeSupport.exceptionOccurred();
                            // goto LABEL_285;
                            // label LABEL_284:
                            v260 = NativeSupport.raw(a1);
                            // goto LABEL_285;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_254;
                        }
                        if (lookup == 0) {
                            // goto LABEL_254;
                        }
                        v259 = Object.lookup();
                        // goto LABEL_254;
                        v209 = env;
                        if (Class.class == 0) {
                            // goto LABEL_284;
                        }
                        v264 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v209 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_284;
                        }
                        NativeSupport.raw(a1, v264, 0, MethodHandles.Lookup.class);
                        v209 = env;
                        if (String.class == 0) {
                            // goto LABEL_284;
                        }
                        NativeSupport.raw(a1, v264, 1, String.class);
                        v209 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_284;
                        }
                        NativeSupport.raw(a1, v264, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_254;
                        }
                        v271 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_254;
                        }
                        // goto LABEL_254;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_254;
                        }
                        v273 = env;
                        if (self.findStatic == 0) {
                            v260 = NativeSupport.raw(a1);
                            // goto LABEL_285;
                        }
                        v339 = NativeSupport.raw(a1, "c");
                        v259.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_254;
                        }
                        if (V2.class == 0) {
                            v188 = NativeSupport.exceptionOccurred();
                            // goto LABEL_263;
                        }
                        v279 = env;
                        if (Class.class == 0) {
                            // goto LABEL_334;
                        }
                        v280 = NativeSupport.raw(a1, 3, Class.class, 0, v339, v271);
                        v279 = env;
                        if (Object.class == 0) {
                            // goto LABEL_334;
                        }
                        NativeSupport.raw(a1, v280, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_283;
                        }
                        v285 = env;
                        if (Long.TYPE == 0) {
                            v291 = NativeSupport.raw(a1);
                            // goto LABEL_335;
                        }
                        v287 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v280[1] = v287;
                        v280[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_283;
                        }
                        v290 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_283;
                        }
                        v279 = env;
                        if (Object.class != 0) {
                            v328 = NativeSupport.raw(a1, 3, Object.class, 0, v280);
                            v328[0] = v259;
                            v328[1] = "\u00c1";
                            v328[2] = v290;
                            v346 = InternalUtil.invokeMethodHandle();
                            v346 = InternalUtil.spreadOf();
                            v334 = NewGlobalRef(v346);
                            v346 = sub_46EF4360ED20(a1, 54570, v334);
                            // goto LABEL_207;
                            // label LABEL_283:
                            v291 = NativeSupport.exceptionOccurred();
                        } else {
                            // label LABEL_334:
                            v291 = NativeSupport.raw(a1);
                        }
                        // label LABEL_335:
                        if ((v291 instanceof V2) == 0) {
                            Throw(v291);
                            break;
                        }
                        // label LABEL_289:
                        if (((int)(NativeSupport.raw(54573, v346))) == 0) {
                            if (Object.class == 0) {
                                break;
                            }
                            if (lookup == 0) {
                                break;
                            }
                            v294 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                break;
                            }
                            break;
                            if (Class.class == 0) {
                                break;
                            }
                            v296 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                break;
                            }
                            v296[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                break;
                            }
                            v296[1] = String.class;
                            if (MethodType.class == 0) {
                                break;
                            }
                            v296[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                break;
                            }
                            v303 = MethodType.methodType();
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
                            v294.findStatic();
                            if (NativeSupport.hasException()) {
                                break;
                            }
                            break;
                            if (Class.class == 0) {
                                break;
                            }
                            v308 = new Class[3];
                            if (Object.class == 0) {
                                break;
                            }
                            v308[0] = Object.class;
                            if (Long.class == 0) {
                                break;
                            }
                            if (Long.TYPE == 0) {
                                break;
                            }
                            v308[1] = Long.TYPE;
                            v308[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                break;
                            }
                            v317 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                break;
                            }
                            if (Object.class == 0) {
                                break;
                            }
                            v319 = new Object[3];
                            v319[0] = v294;
                            v319[1] = "\u00c1";
                            v319[2] = v317;
                            if (InternalUtil.class == 0) {
                                break;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                break;
                            }
                            v346 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                break;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                break;
                            }
                            v346 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                break;
                            }
                            v254 = NewGlobalRef(v346);
                            // goto LABEL_248;
                        }
                        // label LABEL_186:
                        v192 = new Object[3];
                        v192[0] = v291;
                        v197 = Long.valueOf();
                        v192[1] = v197;
                        v198 = Long.valueOf();
                        v192[2] = v198;
                        v202 = InternalUtil.invokeSpread();
                        if (v202 == 0) {
                            // goto LABEL_197;
                        }
                        Throw();
                        break;
                    }
                    v137 = NativeSupport.raw(a1, 2, Object.class, 0);
                    if (Integer.class == 0) {
                        // goto LABEL_203;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_203;
                    }
                    if (Integer.valueOf == 0) {
                        // goto LABEL_203;
                    }
                    v141 = Integer.valueOf();
                    v137[0] = v141;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_203;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_203;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_203;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_203;
                    }
                    v145 = Long.valueOf();
                    v137[1] = v145;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_203;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_203;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_203;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_203;
                    }
                    v149 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_203;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_203;
                    }
                    if (self.intValue == 0) {
                        // goto LABEL_203;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_203;
                    }
                    if (((int)v202) == ((int)(v149.intValue()))) {
                        break;
                    }
                    v343 = v350;
                }
            }
            if (((int)(NativeSupport.raw(54574, v346))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_182;
                }
                if (lookup == 0) {
                    // goto LABEL_182;
                }
                v46 = Object.lookup();
                // goto LABEL_182;
                v48 = env;
                if (Class.class == 0) {
                    // goto LABEL_249;
                }
                v49 = NativeSupport.raw(a1, 3, Class.class, 0);
                v48 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_249;
                }
                NativeSupport.raw(a1, v49, 0, MethodHandles.Lookup.class);
                v48 = env;
                if (String.class == 0) {
                    // goto LABEL_249;
                }
                NativeSupport.raw(a1, v49, 1, String.class);
                v48 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_249;
                }
                NativeSupport.raw(a1, v49, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_182;
                }
                v56 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_182;
                }
                // goto LABEL_182;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_182;
                }
                v58 = env;
                if (self.findStatic == 0) {
                    v187 = NativeSupport.raw(a1);
                    // label LABEL_183:
                    v190 = env;
                    if (V2.class == 0) {
                        // goto LABEL_318;
                    }
                    if ((NativeSupport.raw(a1, v187, V2.class)) == 0) {
                        // goto LABEL_319;
                    }
                    if (((int)(NativeSupport.raw(54576, v346))) == 0) {
                        if (Object.class == 0) {
                            break;
                        }
                        if (lookup == 0) {
                            break;
                        }
                        v223 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        break;
                        if (Class.class == 0) {
                            break;
                        }
                        v225 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            break;
                        }
                        v225[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            break;
                        }
                        v225[1] = String.class;
                        if (MethodType.class == 0) {
                            break;
                        }
                        v225[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            break;
                        }
                        v232 = MethodType.methodType();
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
                        v223.findStatic();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        break;
                        if (Class.class == 0) {
                            break;
                        }
                        v237 = new Class[3];
                        if (Object.class == 0) {
                            break;
                        }
                        v237[0] = Object.class;
                        if (Long.class == 0) {
                            break;
                        }
                        if (Long.TYPE == 0) {
                            break;
                        }
                        v237[1] = Long.TYPE;
                        v237[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            break;
                        }
                        v246 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (Object.class == 0) {
                            break;
                        }
                        v248 = new Object[3];
                        v248[0] = v223;
                        v248[1] = "\u00c1";
                        v248[2] = v246;
                        if (InternalUtil.class == 0) {
                            break;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            break;
                        }
                        v346 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            break;
                        }
                        v346 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        v254 = NewGlobalRef(v346);
                        // label LABEL_248:
                        v346 = sub_46EF4360ED20(a1, 54576, v254);
                        // goto LABEL_186;
                    }
                    // goto LABEL_186;
                }
                NativeSupport.raw(a1, aBxes);
                v350 = v46.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_182;
                }
                if (Integer.class == 0) {
                    // goto LABEL_182;
                }
                v63 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_256;
                }
                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v48 = env;
                if (Class.class == 0) {
                    // label LABEL_249:
                    v187 = NativeSupport.raw(a1);
                    // goto LABEL_183;
                }
                v66 = NativeSupport.raw(a1, 2, Class.class, 0);
                v66[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_182;
                }
                v63 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_256:
                    v187 = NativeSupport.raw(a1);
                    // goto LABEL_183;
                }
                v71 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v66[1] = v71;
                if (MethodType.class == 0) {
                    // goto LABEL_182;
                }
                v73 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_182;
                }
                v48 = env;
                if (Object.class == 0) {
                    // goto LABEL_249;
                }
                v75 = NativeSupport.raw(a1, 3, Object.class, 0, v66, v56);
                v75[0] = v46;
                v75[1] = "r";
                v75[2] = v73;
                if (InternalUtil.class == 0) {
                    // goto LABEL_182;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_182;
                }
                v346 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_182;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_182;
                }
                v346 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_182;
                }
                v81 = NewGlobalRef(v346);
                v346 = sub_46EF4360ED20(a1, 54574, v81);
            }
            v48 = env;
            if (Object.class == 0) {
                // goto LABEL_249;
            }
            v83 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_182;
            }
            if (Integer.class == 0) {
                // goto LABEL_182;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_182;
            }
            v87 = Integer.valueOf();
            v83[0] = v87;
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
            if (Long.class == 0) {
                // goto LABEL_182;
            }
            if (Long.class == 0) {
                // goto LABEL_182;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_182;
            }
            v91 = Long.valueOf();
            v83[1] = v91;
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
            // label LABEL_182:
            v187 = NativeSupport.exceptionOccurred();
            // goto LABEL_183;
            if (((int)v187) == ((int)0xFA73FC4C82A04CEB)) {
                break;
            }
            if (v27 != 0) {
                break;
            }
            v29 = 0 + 1;
            if (0 >= 0xFF) {
                v343 = *((&0) + 1);
                // goto LABEL_23;
            }
        }
        // label LABEL_200:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef38364e90  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean M(Object[] arg0) {
            byte v7;
            byte v15;
            long v21;
            long v26;
            long v27;
            long v33;
            long v35;
            long v38;
            long v44;
            long v47;
            long v53;
            long v56;
            long v58;
            long v64;
            long v67;
            long v68;

        if (arg0 == 0) {
            // goto LABEL_30;
        }
        if (arg0.length <= 0) {
            // label LABEL_10:
            // goto LABEL_31;
        }
        v7 = arg0[0] instanceof Integer;
        if (v7 == 0) {
            // goto LABEL_34;
        }
        if (arg0[0] == 0) {
            // goto LABEL_30;
        }
        arg0[0].intValue();
        if (arg0.length <= 1) {
            // goto LABEL_10;
        }
        v15 = arg0[1] instanceof Long;
        if (v15 == 0) {
            // label LABEL_34:
            // label LABEL_31:
            return false;
        }
        if (arg0[1] == 0) {
            // label LABEL_30:
            // goto LABEL_31;
        }
        arg0[1].longValue();
        if (((int)(NativeSupport.raw(54572, v68))) == 0) {
            v33 = Object.lookup();
            return false;
            v35 = new Class[3];
            v38 = env;
            NativeSupport.raw(a1, v35, 0, MethodHandles.Lookup.class);
            v35[1] = String.class;
            v35[2] = MethodType.class;
            v44 = MethodType.methodType();
            v67 = v33.findStatic();
            return false;
            v47 = new Class[2];
            v53 = GetStaticObjectField(Long.class);
            v47[0] = v53;
            v47[1] = Long.TYPE;
            v56 = MethodType.methodType();
            v58 = new Object[3];
            v58[0] = v33;
            v58[1] = "\u00c1";
            v58[2] = v56;
            v68 = InternalUtil.invokeMethodHandle();
            v68 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v68);
            v68 = sub_46EF4360ED20(a1, 54572, v64);
        }
        v21 = new Object[2];
        v26 = Long.valueOf();
        v21[0] = v26;
        v27 = Long.valueOf();
        v21[1] = v27;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef38365bb0  (([Ljava/lang/Object;)La/V2;)
    // lift confidence: low
    private V2 h(Object[] arg0) {
            byte v11;
            long v22;
            long v24;
            long v29;
            long v30;
            long v34;
            int v35;
            int v41;
            int v45;
            int v56;
            long v63;
            long v68;
            long v70;
            long v71;
            long v78;
            long v80;
            long v85;
            long v88;
            long v93;
            long v95;
            long v97;
            long v103;
            long v105;
            long v109;
            long v113;
            int v119;
            int v120;
            int v121;
            long v123;
            long v125;
            long v128;
            long v134;
            long v137;
            long v143;
            long v146;
            long v148;
            long v154;
            long v155;
            long v156;
            long v158;
            byte v160;
            long v162;
            long v164;
            long v167;
            long v171;
            long v175;
            long v179;
            long v181;
            long v185;
            long v189;
            long v193;
            long v196;
            long v198;
            long v208;
            long v215;
            long v223;
            long v226;
            long v230;
            long v232;
            long v237;
            long v238;
            long v242;
            long v247;
            long v249;
            long v251;
            long v252;
            long v258;
            long v259;
            long v263;
            long v265;
            long v266;
            long v269;
            long v274;
            long v275;
            long v279;
            long v282;
            long v284;
            long v291;
            long v296;
            long v305;
            long v307;
            long v313;
            long v316;
            long v317;
            long v320;
            long v324;
            long v326;
            long v332;
            long v333;
            long v338;
            long v340;
            long v343;
            long v344;
            long v347;
            long v349;
            long v356;
            long v361;
            long v371;
            long v373;
            long v379;
            long v381;
            long v383;
            long v389;
            long v393;
            long v395;
            long v402;
            long v407;
            long v417;
            long v419;
            long v423;
            long v429;
            long v435;
            long v436;
            long v437;
            long v438;
            long v439;
            long v440;
            long v442;
            long v443;
            long v458;
            long v459;

        v438 = 1;
        if (arg0 == 0) {
            // goto LABEL_265;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_266;
        }
        if (Long.class == 0) {
            // goto LABEL_268;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_113:
            // goto LABEL_266;
        }
        if (Long.class == 0) {
            // goto LABEL_268;
        }
        if (self.longValue == 0) {
            // goto LABEL_268;
        }
        if (arg0[1] == 0) {
            // goto LABEL_265;
        }
        v437 = arg0[1].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_268;
        }
        v438 = 0;
        if (arg0 == 0) {
            // goto LABEL_265;
        }
        if ((((int)v438) >= arg0.length) || (((int)v438) < 0)) {
            // goto LABEL_3;
        }
        v437 = arg0[v438];
        if (String.class == 0) {
            // goto LABEL_268;
        }
        if ((v437 instanceof String) == 0) {
            // goto LABEL_113;
        }
        if (e0.class == 0) {
            // goto LABEL_268;
        }
        if (e0.a == 0) {
            // goto LABEL_268;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_268;
        }
        v22 = e0.a ^ v437;
        if (((int)(NativeSupport.raw(54577, v435))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_268;
            }
            if (lookup == 0) {
                // goto LABEL_268;
            }
            v123 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            // goto LABEL_268;
            if (Class.class == 0) {
                // goto LABEL_268;
            }
            v125 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_268;
            }
            v128 = env;
            NativeSupport.raw(a1, v125, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_268;
            }
            v125[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_268;
            }
            v125[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_268;
            }
            v134 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_268;
            }
            if (self.findStatic == 0) {
                // goto LABEL_268;
            }
            v442 = v123.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            // goto LABEL_268;
            if (Class.class == 0) {
                // goto LABEL_268;
            }
            v137 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_268;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_268;
            }
            v143 = GetStaticObjectField(Long.class);
            v137[0] = v143;
            v137[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_268;
            }
            v146 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            if (Object.class == 0) {
                // goto LABEL_268;
            }
            v148 = new Object[3];
            v148[0] = v123;
            v148[1] = "\u00c1";
            v148[2] = v146;
            if (InternalUtil.class == 0) {
                // goto LABEL_268;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_268;
            }
            v435 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_268;
            }
            v435 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            v154 = NewGlobalRef(v435);
            v435 = sub_46EF4360ED20(a1, 54577, v154);
        }
        if (Object.class == 0) {
            // goto LABEL_268;
        }
        v24 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_268;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_268;
        }
        v29 = Long.valueOf();
        v24[0] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_268;
        }
        v30 = Long.valueOf();
        v24[1] = v30;
        if (NativeSupport.hasException()) {
            // goto LABEL_268;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_268;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_268;
        }
        v34 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_268;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_268;
        }
        v35 = -(v22 != 0x72E8918574D3CF36);
        if (v22 > 0x72E8918574D3CF36) {
        }
        v459 = v22 ^ 0x15873F0219557BFA;
        // label LABEL_31:
        while (1) {
            v436 = 0;
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_268;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_268;
                }
            }
            if (e0.class == 0) {
                // goto LABEL_268;
            }
            if (self.d == 0) {
                // goto LABEL_268;
            }
            v437 = self.d;
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_268;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_268;
                }
            }
            if (self.o == 0) {
                // goto LABEL_268;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            v438 = sub_46EF4360F510(a1, self.o);
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            v437 = NativeSupport.raw(a1, (int)v437, (int)v438);
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            v443 = v436;
            if (((int)v436) >= ((int)v437)) {
                // label LABEL_58:
                v436 = __PAIR64__((int)(v22 >>> 32), 1);
                if (v22 <= 0x72E8918574D3CF36) {
                    if (V2.class == 0) {
                        // goto LABEL_268;
                    }
                    v164 = new V2();
                    if (v164 == 0) {
                        // goto LABEL_268;
                    }
                    v439.m256i_i32[0] = 1;
                    v439.m256i_i64[1] = self;
                    if (self == 0) {
                        if (NullPointerException.class == 0) {
                            // goto LABEL_268;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_268;
                        }
                    }
                    if (e0.class == 0) {
                        // goto LABEL_268;
                    }
                    if (self.d == 0) {
                        // goto LABEL_268;
                    }
                    v439.m256i_i32[2] = v439.m256i_i64[1].d;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_268;
                    }
                    v439.m256i_i32[2] = (v439.m256i_i32[2] - 0) + 1;
                    v439.m256i_i32[4] = 3308;
                    v439.m256i_i64[3] = v22 ^ 0x4B7E1BFED0675F2E;
                    if (((int)(NativeSupport.raw(54581, v435))) == 0) {
                        v347 = Object.lookup();
                        v349 = new Class[3];
                        v349[0] = MethodHandles.Lookup.class;
                        v349[1] = String.class;
                        v349[2] = MethodType.class;
                        v356 = MethodType.methodType();
                        v347.findStatic();
                        v361 = new Class[2];
                        v361[0] = Integer.TYPE;
                        v361[1] = Long.TYPE;
                        v371 = MethodType.methodType();
                        v373 = new Object[3];
                        v373[0] = v347;
                        v373[1] = "m";
                        v373[2] = v371;
                        v435 = InternalUtil.invokeMethodHandle();
                        v435 = InternalUtil.spreadOf();
                        v379 = NewGlobalRef(v435);
                        v435 = sub_46EF4360ED20(a1, 54581, v379);
                        // goto LABEL_157;
                        // goto LABEL_268;
                    }
                    // label LABEL_157:
                    if (Object.class == 0) {
                        // goto LABEL_268;
                    }
                    v167 = new Object[2];
                    if (Integer.class == 0) {
                        // goto LABEL_268;
                    }
                    if (Integer.valueOf == 0) {
                        // goto LABEL_268;
                    }
                    v171 = Integer.valueOf();
                    v167[0] = v171;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_268;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_268;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_268;
                    }
                    v175 = Long.valueOf();
                    v167[1] = v175;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_268;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_268;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_268;
                    }
                    v179 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_268;
                    }
                    v439.m256i_i64[2] = v179;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_268;
                    }
                    qmemcpy(v439.m256i_u64[1], v439, 24);
                    v439.m256i_i64[0] = v439.m256i_i64[3];
                    v439.m256i_i32[6] = 29395;
                    v440 = v22 ^ 0x354C8341FE61A11A;
                    if (((int)(NativeSupport.raw(54582, v435))) == 0) {
                        v393 = Object.lookup();
                        v395 = new Class[3];
                        v395[0] = MethodHandles.Lookup.class;
                        v395[1] = String.class;
                        v395[2] = MethodType.class;
                        v402 = MethodType.methodType();
                        v393.findStatic();
                        v407 = new Class[2];
                        v407[0] = Integer.TYPE;
                        v407[1] = Long.TYPE;
                        v417 = MethodType.methodType();
                        v419 = new Object[3];
                        v419[0] = v393;
                        v419[1] = "m";
                        v419[2] = v417;
                        v435 = InternalUtil.invokeMethodHandle();
                        v435 = InternalUtil.spreadOf();
                        v423 = NewGlobalRef(v435);
                        v435 = sub_46EF4360ED20(a1, 54582, v423);
                        // goto LABEL_169;
                        // goto LABEL_268;
                    }
                    // label LABEL_169:
                    if (Object.class == 0) {
                        // goto LABEL_268;
                    }
                    v181 = new Object[2];
                    if (Integer.class == 0) {
                        // goto LABEL_268;
                    }
                    if (Integer.valueOf == 0) {
                        // goto LABEL_268;
                    }
                    v185 = Integer.valueOf();
                    v181[0] = v185;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_268;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_268;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_268;
                    }
                    v189 = Long.valueOf();
                    v181[1] = v189;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_268;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_268;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_268;
                    }
                    v193 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_268;
                    }
                    v439.m256i_i64[3] = v193;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_268;
                    }
                    v439.m256i_i64[2] = v439.m256i_i64[3];
                    v439.m256i_i64[3] = v439.m256i_i64[2];
                    if (((int)(NativeSupport.raw(54583, v435))) == 0) {
                        v196 = Object.lookup();
                        v198 = new Class[5];
                        v198[0] = MethodHandles.Lookup.class;
                        v198[1] = String.class;
                        v198[2] = MethodType.class;
                        v198[3] = String.class;
                        v198[4] = Object[].class;
                        v208 = MethodType.methodType();
                        v442 = v196.findStatic();
                        v215 = new Class[5];
                        v215[0] = String.class;
                        v215[1] = String.class;
                        v215[2] = Integer.TYPE;
                        v215[3] = String.class;
                        v215[4] = Integer.TYPE;
                        v223 = MethodType.methodType();
                        v226 = new Object[4];
                        v226[0] = v196;
                        v226[1] = "makeConcatWithConstants";
                        v226[2] = v223;
                        v226[3] = "\u0001\u0001\u0001\u0001\u0001";
                        v435 = InternalUtil.invokeMethodHandle();
                        v435 = InternalUtil.spreadOf();
                        v230 = NewGlobalRef(v435);
                        v435 = sub_46EF4360ED20(a1, 54583, v230);
                        // goto LABEL_210;
                        // goto LABEL_268;
                    }
                    // label LABEL_210:
                    if (Object.class == 0) {
                        // goto LABEL_268;
                    }
                    v232 = new Object[5];
                    v232[0] = v437;
                    v232[1] = v439.m256i_i64[0];
                    if (Integer.class == 0) {
                        // goto LABEL_268;
                    }
                    if (Integer.valueOf == 0) {
                        // goto LABEL_268;
                    }
                    v237 = Integer.valueOf();
                    v232[2] = v237;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_268;
                    }
                    v232[3] = v439.m256i_i64[2];
                    v238 = Integer.valueOf();
                    v232[4] = v238;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_268;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_268;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_268;
                    }
                    v242 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_268;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_268;
                    }
                    if (V2.class == 0) {
                        // goto LABEL_268;
                    }
                    if (self. >= init>) {
                        // goto LABEL_268;
                    }
                    if (v164 != 0) {
                        super.<init>(v242);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_268;
                        }
                        if (0 != 0) {
                            PopLocalFrame(v164);
                        }
                        return null;
                    }
                    // label LABEL_265:
                    // label LABEL_266:
                    // goto LABEL_268;
                }
                v56 = 0 + 1;
                if ((0 + 1) >= 0x100) {
        }
            }
            v442 = 0;
            if (self == 0) {
                v63 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_306;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_145:
                    v156 = NativeSupport.exceptionOccurred();
                    v162 = env;
                    if (V2.class != 0) {
                        if ((NativeSupport.raw(a1, v156, V2.class)) != 0) {
                            // goto LABEL_231;
                        }
                    } else {
                        NativeSupport.raw(a1);
                    }
                    // goto LABEL_305;
                }
            }
            if (e0.class == 0) {
                // goto LABEL_228;
            }
            if (self.o == 0) {
                // goto LABEL_228;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_145;
            }
            v437 = v442;
            if (String.class == 0) {
                // goto LABEL_228;
            }
            if (self.charAt == 0) {
                // goto LABEL_228;
            }
            if (self.o == 0) {
                break;
            }
            v436 = self.o.charAt(v437);
            if (NativeSupport.hasException()) {
                // goto LABEL_145;
            }
            if (v34 != 0) {
                v45 = v442 + 1;
                // goto LABEL_58;
            }
            v437 = 23265;
            v439.m256i_i64[0] = "\u0001\u0001\u0001\u0001\u0001";
            if (((int)(NativeSupport.raw(54578, v435))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_141;
                }
                if (lookup == 0) {
                    // goto LABEL_141;
                }
                v68 = Object.lookup();
                // goto LABEL_141;
                v70 = env;
                if (Class.class == 0) {
                    // goto LABEL_225;
                }
                v71 = NativeSupport.raw(a1, 3, Class.class, 0);
                v70 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_225;
                }
                NativeSupport.raw(a1, v71, 0, MethodHandles.Lookup.class);
                v70 = env;
                if (String.class == 0) {
                    // goto LABEL_225;
                }
                NativeSupport.raw(a1, v71, 1, String.class);
                v70 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_225;
                }
                NativeSupport.raw(a1, v71, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_141;
                }
                v78 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_141;
                }
                // goto LABEL_141;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_141;
                }
                v80 = env;
                if (self.findStatic == 0) {
                    v155 = NativeSupport.raw(a1);
                    // label LABEL_142:
                    v158 = env;
                    if ((NativeSupport.raw(a1, v155, V2.class)) != 0) {
                        // goto LABEL_231;
                    }
                    v160 = v155 instanceof V2;
                    // label LABEL_251:
                    if (v160 != 0) {
                        // goto LABEL_252;
                    }
                    // label LABEL_305:
                    Throw(v155);
                    // goto LABEL_268;
                    NativeSupport.raw(a1);
                    // label LABEL_149:
                    // goto LABEL_305;
                }
                NativeSupport.raw(a1, aBxes);
                v458 = v68.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_141;
                }
                if (Integer.class == 0) {
                    // goto LABEL_141;
                }
                v85 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_327;
                }
                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v70 = env;
                if (Class.class == 0) {
                    // label LABEL_225:
                    v155 = NativeSupport.raw(a1);
                    // goto LABEL_142;
                }
                v88 = NativeSupport.raw(a1, 2, Class.class, 0);
                v88[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_141;
                }
                v85 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_327:
                    v155 = NativeSupport.raw(a1);
                    // goto LABEL_142;
                }
                v93 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v88[1] = v93;
                if (MethodType.class == 0) {
                    // goto LABEL_141;
                }
                v95 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_141;
                }
                v70 = env;
                if (Object.class == 0) {
                    // goto LABEL_225;
                }
                v97 = NativeSupport.raw(a1, 3, Object.class, 0, v88, v78);
                v97[0] = v68;
                v97[1] = "r";
                v97[2] = v95;
                if (InternalUtil.class == 0) {
                    // goto LABEL_141;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_141;
                }
                v435 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_141;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_141;
                }
                v435 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_141;
                }
                v103 = NewGlobalRef(v435);
                v435 = sub_46EF4360ED20(a1, 54578, v103);
            }
            v70 = env;
            if (Object.class == 0) {
                // goto LABEL_225;
            }
            v105 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_141;
            }
            if (Integer.class == 0) {
                // goto LABEL_141;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_141;
            }
            v109 = Integer.valueOf();
            v105[0] = v109;
            if (NativeSupport.hasException()) {
                // goto LABEL_141;
            }
            if (Long.class == 0) {
                // goto LABEL_141;
            }
            if (Long.class == 0) {
                // goto LABEL_141;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_141;
            }
            v113 = Long.valueOf();
            v105[1] = v113;
            if (NativeSupport.hasException()) {
                // goto LABEL_141;
            }
            // label LABEL_141:
            v155 = NativeSupport.exceptionOccurred();
            // goto LABEL_142;
            if (((int)v436) == ((int)v437)) {
                v119 = 1 + 1;
                v437 = 1;
                v120 = v442 + 1;
                v121 = v442 + 1;
            } else {
                v120 = v442 + 1;
            }
            v41 = 0 + 1;
            if ((0 + 1) >= 0x100) {
                v436 = *((&0) + 1);
                // goto LABEL_31;
            }
        }
        v63 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_228:
            v247 = NativeSupport.exceptionOccurred();
        } else {
            // label LABEL_306:
            v247 = NativeSupport.raw(a1);
        }
        v249 = env;
        if (V2.class == 0) {
            // goto LABEL_302;
        }
        if ((NativeSupport.raw(a1, v247, V2.class)) == 0) {
            // goto LABEL_305;
        }
        // label LABEL_231:
        if (((int)(NativeSupport.raw(54579, v435))) != 0) {
            // goto LABEL_232;
        }
        if (Object.class == 0) {
            // goto LABEL_248;
        }
        if (lookup == 0) {
            // goto LABEL_248;
        }
        v265 = Object.lookup();
        // goto LABEL_248;
        v316 = env;
        if (Class.class == 0) {
            // goto LABEL_326;
        }
        v317 = NativeSupport.raw(a1, 3, Class.class, 0);
        v316 = env;
        // label LABEL_326:
        v266 = NativeSupport.raw(a1);
        // goto LABEL_249;
        NativeSupport.raw(a1, v317, 2, v320);
        // label LABEL_248:
        v266 = NativeSupport.exceptionOccurred();
        // goto LABEL_249;
        v326 = env;
        if (self.findStatic == 0) {
            v266 = NativeSupport.raw(a1);
            // goto LABEL_249;
        }
        v429 = NativeSupport.raw(a1, "c");
        v265.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_248;
        }
        if (V2.class == 0) {
            v156 = NativeSupport.exceptionOccurred();
            // goto LABEL_149;
        }
        v332 = env;
        if (Class.class == 0) {
            // goto LABEL_374;
        }
        v333 = NativeSupport.raw(a1, 3, Class.class, 0, v429, v324, v320);
        v332 = env;
        if (Object.class == 0) {
            // goto LABEL_374;
        }
        NativeSupport.raw(a1, v333, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_325;
        }
        v338 = env;
        if (Long.TYPE == 0) {
            v344 = NativeSupport.raw(a1);
            // label LABEL_375:
            if ((v344 instanceof V2) == 0) {
                Throw(v344);
                // goto LABEL_268;
            }
            // goto LABEL_253;
        }
        v340 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v333[1] = v340;
        v333[2] = Long.TYPE;
        // label LABEL_325:
        // goto LABEL_375;
        v332 = env;
        if (Object.class == 0) {
            // label LABEL_374:
            v344 = NativeSupport.raw(a1);
            // goto LABEL_375;
        }
        v383 = NativeSupport.raw(a1, 3, Object.class, 0, v333);
        v383[0] = v265;
        v383[1] = "\u00c1";
        v383[2] = v343;
        if (InternalUtil.class == 0) {
            // goto LABEL_325;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_325;
        }
        v435 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_325;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_325;
        }
        v435 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_325;
        }
        v389 = NewGlobalRef(v435);
        v435 = sub_46EF4360ED20(a1, 54579, v389);
        // label LABEL_232:
        v251 = env;
        v252 = NativeSupport.raw(a1, 3, Object.class, 0);
        v252[0] = v344;
        v258 = Long.valueOf();
        v252[1] = v258;
        v259 = Long.valueOf();
        v252[2] = v259;
        v263 = InternalUtil.invokeSpread();
        if (v263 != 0) {
            Throw();
            // goto LABEL_248;
        }
        v381 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_248;
        v266 = NativeSupport.raw(a1);
        // label LABEL_249:
        v249 = env;
        v160 = NativeSupport.raw(a1, v266, V2.class);
        // goto LABEL_251;
        // label LABEL_302:
        NativeSupport.raw(a1);
        // goto LABEL_305;
        // goto LABEL_248;
        v156 = NativeSupport.raw(a1);
        v249 = env;
        if (V2.class == 0) {
            // goto LABEL_302;
        }
        if ((NativeSupport.raw(a1, v156, V2.class)) == 0) {
            // goto LABEL_305;
        }
        // label LABEL_252:
        // label LABEL_253:
        if (((int)(NativeSupport.raw(54580, v435))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_268;
            }
            if (lookup == 0) {
                // goto LABEL_268;
            }
            v282 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            // goto LABEL_268;
            if (Class.class == 0) {
                // goto LABEL_268;
            }
            v284 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_268;
            }
            v284[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_268;
            }
            v284[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_268;
            }
            v284[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_268;
            }
            v291 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            // goto LABEL_268;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_268;
            }
            if (self.findStatic == 0) {
                // goto LABEL_268;
            }
            v282.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            // goto LABEL_268;
            if (Class.class == 0) {
                // goto LABEL_268;
            }
            v296 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_268;
            }
            v296[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_268;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_268;
            }
            v296[1] = Long.TYPE;
            v296[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_268;
            }
            v305 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            if (Object.class == 0) {
                // goto LABEL_268;
            }
            v307 = new Object[3];
            v307[0] = v282;
            v307[1] = "\u00c1";
            v307[2] = v305;
            if (InternalUtil.class == 0) {
                // goto LABEL_268;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_268;
            }
            v435 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_268;
            }
            v435 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            v313 = NewGlobalRef(v435);
            v435 = sub_46EF4360ED20(a1, 54580, v313);
        }
        v269 = new Object[3];
        v269[0] = v156;
        v274 = Long.valueOf();
        v269[1] = v274;
        v275 = Long.valueOf();
        v269[2] = v275;
        v279 = InternalUtil.invokeSpread();
        if (v279 == 0) {
            // goto LABEL_265;
        }
        Throw();
        // label LABEL_268:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3836a990  ((La/V2;)La/V2;)
    // lift confidence: high
    private static V2 a(V2 arg0) {
        return arg0;
    }

    // native EA: 0x46ef3836a9a0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3836b130  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x19A5;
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
        if (e0.class == 0) {
            // goto LABEL_186;
        }
        if (e0.e == 0) {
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
        if (e0.e == 0) {
            // goto LABEL_183;
        }
        v129 = e0.e.get(v9);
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
        if (e0.class == 0) {
            // goto LABEL_23;
        }
        if (e0.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (e0.f == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, e0.class, e0.f);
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
        if (((int)(NativeSupport.raw(54584, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 54584, v84);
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
        if (((int)(NativeSupport.raw(54585, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 54585, v108);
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
                    v129 = NativeSupport.raw(a1, e0.class, e0.f);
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
                                    if (e0.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= e0.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(54587, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 54587, v112);
                                    }
                                    if (e0.b[0] == 0) {
                                        break;
                                    }
                                    v129 = e0.b[0].getBytes(v106);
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
                                    v129 = e0.a(v129);
                                    if (e0.e == 0) {
                                        break;
                                    }
                                    v129 = e0.e.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(54586, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x300065002F0061);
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
                v30 = sub_46EF4360ED20(a1, 54586, v58);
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

    // native EA: 0x46ef3836ce30  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef3836cf00  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = e0.a(v67);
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

    // native EA: 0x46ef3836da40  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (e0.class == 0) {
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
        if (e0.class == 0) {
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
        if (((int)(NativeSupport.raw(54588, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 54588, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(54589, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 54589, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(54590, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 54590, v82);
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
            super.<init>(v89, e0.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3836ebf0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x6B7E;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (e0.h == 0) {
            // goto LABEL_206;
        }
        v158 = e0.h.get(v9);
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
        if (e0.g == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= e0.g.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(e0.g, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(e0.g, v40, 2);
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
        if (e0.i == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = e0.i.get(v158);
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
            if (((int)(NativeSupport.raw(54591, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 54591, v119);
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
            if (((int)(NativeSupport.raw(54592, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 54592, v125);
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
                        if (((int)(NativeSupport.raw(54596, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x300065002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 54596, v155);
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
            if (e0.class == 0) {
                // goto LABEL_185;
            }
            if (e0.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (e0.i == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, e0.class, e0.i);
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
        if (e0.h == 0) {
            // goto LABEL_206;
        }
        v158 = e0.h.putIfAbsent(v9);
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

    // native EA: 0x46ef38370ed0  ((IJIIJ)I)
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

    // native EA: 0x46ef38370fa0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = e0.b(v73);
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

    // native EA: 0x46ef38371ba0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (e0.class == 0) {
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
        if (((int)(NativeSupport.raw(54593, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 54593, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(54594, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 54594, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(54595, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 54595, v86);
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

    // native EA: 0x46ef38385ef0  ((JJ)I)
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
        if (e0.class == 0) {
            // goto LABEL_138;
        }
        if (e0.k == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (e0.k == 0) {
            // goto LABEL_135;
        }
        if (v6 >= e0.k.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (e0.k[0] != 0) {
            // goto LABEL_7;
        }
        if (e0.class == 0) {
            // goto LABEL_138;
        }
        if (e0.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (e0.j == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= e0.j.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((e0.j[0] != 0) && ((e0.j[0] instanceof String) != 0)) {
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
                        v26 = e0.j[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (e0.j[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = e0.j[0].toCharArray();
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
                        if (e0.class == 0) {
                            break;
                        }
                        if (e0.k == 0) {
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
                        if (e0.k == 0) {
                            // goto LABEL_135;
                        }
                        e0.k[(int)v6] = v50;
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

    // native EA: 0x46ef38372e10  (()V)
    // lift confidence: low
    private static void a() {
            long v12;
            long v14;
            long v16;
            long v18;
            long v19;
            long v21;
            long v22;
            long v24;
            long v25;
            long v27;
            long v28;
            long v30;
            long v31;
            long v33;
            long v35;
            long v36;
            long v37;
            long v38;
            long v39;
            long v40;
            long v41;
            Object[] v53 = new Object[5];
            Object[] v55 = new Object[8];
            Object[] v58 = new Object[4];
            Object[] v59 = new Object[7];

        if (((int)(NativeSupport.raw(54597, v41))) != 0) {
            if (e0.j != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            __rdtsc();
            v12 = NativeSupport.newString(&0x130062005E0044);
            v41 = v12.intern();
            v14 = NewGlobalRef(v41);
            v41 = sub_46EF4360ED20(env, 54597, v14);
            if (e0.j != 0) {
                // label LABEL_7:
                e0.j[0] = v41;
                if (((int)(NativeSupport.raw(54598, v40))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v16 = NativeSupport.newString(stack);
                    v40 = v16.intern();
                    v18 = NewGlobalRef(v40);
                    v40 = sub_46EF4360ED20(env, 54598, v18);
                }
                e0.j[1] = v40;
                if (((int)(NativeSupport.raw(54599, v39))) != 0) {
                } else {
                    __rdtsc();
                    v19 = NativeSupport.newString(&0x7B006100420079);
                    v39 = v19.intern();
                    v21 = NewGlobalRef(v39);
                    v39 = sub_46EF4360ED20(env, 54599, v21);
                }
                e0.j[2] = v39;
                if (((int)(NativeSupport.raw(54600, v38))) != 0) {
                } else {
                    __rdtsc();
                    v22 = NativeSupport.newString(&0xD00270016);
                    v38 = v22.intern();
                    v24 = NewGlobalRef(v38);
                    v38 = sub_46EF4360ED20(env, 54600, v24);
                }
                e0.j[3] = v38;
                if (((int)(NativeSupport.raw(54601, v37))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v25 = NativeSupport.newString(stack);
                    v37 = v25.intern();
                    v27 = NewGlobalRef(v37);
                    v37 = sub_46EF4360ED20(env, 54601, v27);
                }
                e0.j[4] = v37;
                if (((int)(NativeSupport.raw(54602, v36))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v28 = NativeSupport.newString(stack);
                    v36 = v28.intern();
                    v30 = NewGlobalRef(v36);
                    v36 = sub_46EF4360ED20(env, 54602, v30);
                }
                e0.j[5] = v36;
                if (((int)(NativeSupport.raw(54603, v35))) != 0) {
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
                    v31 = NativeSupport.newString(stack);
                    v35 = v31.intern();
                    v33 = NewGlobalRef(v35);
                    v35 = sub_46EF4360ED20(env, 54603, v33);
                }
                e0.j[6] = v35;
                return;
            }
        }
    }

    // native EA: 0x46ef383738e0  ((JJ)Ljava/lang/Class;)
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

        v53 = e0.a(arg0);
        v54 = v53;
        if (e0.j == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= e0.j.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((e0.j[0] == 0) || (v15 = e0.j[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((e0.j[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (e0.class == 0) {
            // goto LABEL_41;
        }
        if (e0.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (e0.k == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, e0.class, e0.k);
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
        if (e0.class == 0) {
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
        if (e0.class == 0) {
            // goto LABEL_41;
        }
        if (e0.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, e0.class, e0.j);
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

    // native EA: 0x46ef383740c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef38374540  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (e0.class == 0) {
            // goto LABEL_4;
        }
        if (e0.a == 0) {
            // goto LABEL_4;
        }
        v30 = e0.a(arg0);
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
                if (e0.class == 0) {
                    // goto LABEL_4;
                }
                if (e0.b == 0) {
                    // goto LABEL_4;
                }
                v30 = e0.b(v30);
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

    // native EA: 0x46ef38374920  ((JJ)Ljava/lang/reflect/Field;)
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

        if (e0.class == 0) {
            // goto LABEL_4;
        }
        if (e0.a == 0) {
            // goto LABEL_4;
        }
        v150 = e0.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (e0.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (e0.j == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= e0.j.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (e0.j[0] != 0) {
            v16 = e0.j[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (e0.k == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (e0.k == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < e0.k.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (e0.k[0] != 0) {
                        v150 = e0.k[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (e0.k[0] != 0) {
                            v150 = e0.k[0].substring(v151);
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
                            if (e0.class == 0) {
                                // goto LABEL_4;
                            }
                            if (e0.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = e0.b(v150);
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
                            if (e0.k[0] != 0) {
                                v150 = e0.k[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (e0.k[0] != 0) {
                                    v150 = e0.k[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (e0.k[0] != 0) {
                                        v150 = e0.k[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = e0.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (e0.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = e0.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (e0.j == 0) {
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
                                                if (e0.j == 0) {
                                                    // goto LABEL_182;
                                                }
                                                e0.j[(int)v151] = v124;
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
                                                        if (e0.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (e0.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = e0.b(v150);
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
                                            if (e0.k[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = e0.k[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(54604, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 54604, v94);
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
                                                if (((int)(NativeSupport.raw(54605, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 54605, v148);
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
                                            if (e0.k[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = e0.k[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = e0.k[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (e0.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (e0.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = e0.b(&0x134F9CBEB2B23);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = e0.k[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (e0.class == 0) {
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
        v108 = e0.j[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (e0.j[0] == 0) {
            // goto LABEL_182;
        }
        v150 = e0.j[0].getKey();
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

    // native EA: 0x46ef38376900  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef38377080  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (e0.class == 0) {
            // goto LABEL_4;
        }
        if (e0.a == 0) {
            // goto LABEL_4;
        }
        v37 = e0.a(arg0);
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
                if (e0.class == 0) {
                    // goto LABEL_4;
                }
                if (e0.b == 0) {
                    // goto LABEL_4;
                }
                v37 = e0.b(v37);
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

    // native EA: 0x46ef383774e0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (e0.class == 0) {
            // goto LABEL_4;
        }
        if (e0.a == 0) {
            // goto LABEL_4;
        }
        v315 = e0.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (e0.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (e0.j == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= e0.j.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((e0.j[0] == 0) || (v16 = e0.j[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = e0.j[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (e0.j[0] != 0) {
                v315 = e0.j[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.k == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.k == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.k.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].substring(v316);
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
        if (e0.class == 0) {
            // goto LABEL_4;
        }
        if (e0.b == 0) {
            // goto LABEL_4;
        }
        v315 = e0.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.k[0].substring(v316);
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
                if (e0.class == 0) {
                    // goto LABEL_4;
                }
                if (e0.b == 0) {
                    // goto LABEL_4;
                }
                v315 = e0.b(v315);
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
        if (e0.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (e0.a == 0) {
                // goto LABEL_4;
            }
            v315 = e0.a(&AbstractMap.SimpleImmutableEntry.k[0]);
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
            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.k[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(54606, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 54606, v105);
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
            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.k[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = e0.b(&0x134F9CBEB2B23);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.k[0].getInterfaces();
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
                            if (e0.class == 0) {
                                // goto LABEL_4;
                            }
                            if (e0.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = e0.b(v315);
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
                        if (e0.j == 0) {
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
                        if (e0.j == 0) {
                            // goto LABEL_289;
                        }
                        e0.j[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(54607, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 54607, v172);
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
                        if (((int)(NativeSupport.raw(54608, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 54608, v197);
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
                        if (e0.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = e0.j[0].getName();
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
                        if (e0.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = e0.j[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.k[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.k[0][0];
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
                                if (((int)(NativeSupport.raw(54609, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 54609, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.k[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.k[0].toString();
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
                        if (e0.class == 0) {
                            // goto LABEL_4;
                        }
                        if (e0.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = e0.b(&0x134F9CBEB2B23);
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
            if (e0.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.j == 0) {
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
        if (Class.j == 0) {
            // goto LABEL_289;
        }
        Class.j[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3837aa00  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 221) {
            if ((((int)v138) != 36) && (((int)v138) != 88)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 250) || (((int)v138) == 222)) {
            // label LABEL_11:
            if (e0.class == 0) {
                // goto LABEL_22;
            }
            if (e0.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (e0.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, e0.class, e0.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (e0.j == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, e0.class, e0.j);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (e0.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, e0.class, e0.a, arg4);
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
                        case 250:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 88:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 36:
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
        if (e0.class == 0) {
            // goto LABEL_22;
        }
        if (e0.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, e0.class, e0.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (e0.j == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, e0.class, e0.j);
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
        if (e0.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, e0.class, e0.a, arg4);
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
                                if (v138 == 193) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 211) {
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
        if (((int)(NativeSupport.raw(54610, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 54610, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(54611, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 54611, v110);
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
        if (((int)(NativeSupport.raw(54612, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 54612, v113);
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

    // native EA: 0x46ef3837c820  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = e0.a(arg0);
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

    // native EA: 0x46ef3837cea0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (e0.class == 0) {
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
        if (e0.class == 0) {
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
        if (((int)(NativeSupport.raw(54613, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 54613, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(54614, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 54614, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(54615, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 54615, v79);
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
            super.<init>(v86, e0.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3837e050  (()V)
    // lift confidence: low
    private static void _72b3e067b4e097fce6b9e97c60fe3409() {
            long v22;
            long v29;
            long v30;
            long v35;
            long v39;
            int v44;
            int v45;
            long v47;
            long v49;
            long v50;
            long v52;
            int v55;
            long v62;
            long v69;
            long v71;
            long v72;
            long v74;
            int v79;
            int v86;
            long v87;
            long v91;
            int v92;
            long v99;
            long v100;
            long v102;
            long v111;
            int v113;
            int v116;
            int v123;
            long v124;
            long v126;
            int v127;
            long v128;
            int v133;
            long v140;
            long v147;
            long v154;
            long v159;
            long v169;
            long v171;
            long v177;
            long v179;
            long v183;
            long v187;
            long v191;
            long v197;
            long v202;
            long v203;
            long v205;
            long v210;
            long v211;
            long v213;
            long v217;
            long v220;
            int v221;
            long v229;
            int v231;
            int v234;
            long v242;
            long v247;
            long v249;
            long v250;
            long v252;
            long v264;
            long v265;
            long v267;
            long v271;
            long v273;
            long v275;
            long v277;
            long v279;
            long v281;
            long v283;
            long v285;
            long v287;
            int v303;
            int v305;
            long v307;
            int v308;
            long v310;
            int v311;
            long v313;
            int v314;
            long v316;
            int v317;
            int v319;
            int v323;
            long v324;
            int v325;
            long v326;
            int v327;
            long v328;
            int v329;
            long v330;
            int v331;
            long v332;
            int v333;
            long v334;
            int v335;
            long v336;
            int v337;
            long v338;
            int v339;
            long v350;
            int v358;
            long v359;
            long v361;
            long v363;
            long v364;
            long v366;
            long v369;
            long v371;
            long v373;
            long v375;
            long v377;
            long v379;
            long v381;
            long v383;
            int v390;
            int v394;
            long v403;
            long v409;
            long v411;
            long v418;
            long v427;
            long v434;
            long v436;
            long v442;
            long v444;
            long v448;
            long v452;
            long v456;
            long v462;
            long v464;
            long v471;
            long v480;
            long v487;
            long v489;
            long v495;
            long v497;
            long v501;
            long v505;
            long v509;
            long v520;
            long v521;
            long v522;
            long v523;
            long v526;
            long v527;
            long v528;
            long v529;
            long v531;
            long v532;
            long v533;
            long v534;
            long v547;
            long v548;
            long v550;
            long v551;
            long v552;
            long v553;
            long v554;
            long v555;
            long v556;
            long v557;
            long v558;
            long v559;
            long v560;
            int v625;
            int v628;
            Object[] v629 = new Object[2];
            Object[] v631 = new Object[2];
            Object[] v633 = new Object[2];
            Object[] v635 = new Object[4];
            Object[] v637 = new Object[4];
            Object[] v638 = new Object[6];
            Object[] v639 = new Object[16];
            Object[] v641 = new Object[78];
            Object[] v642 = new Object[190];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v520 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v520 == 0) {
            // goto LABEL_504;
        }
        v520 = v520.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Dm == 0) {
            // goto LABEL_4;
        }
        v520 = odd.Dm(v520);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (e0.class == 0) {
            // goto LABEL_4;
        }
        if (e0.a == 0) {
            // goto LABEL_4;
        }
        e0.a = v520;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v520 = 7;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v520 = new Object[(int)v520];
        if (v520 == 0) {
            // goto LABEL_4;
        }
        if (e0.j == 0) {
            // goto LABEL_4;
        }
        e0.j = v520;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v520 = 7;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v520 = new String[(int)v520];
        if (v520 == 0) {
            // goto LABEL_4;
        }
        if (e0.k == 0) {
            // goto LABEL_4;
        }
        e0.k = v520;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (e0.a == 0) {
            // goto LABEL_4;
        }
        e0.a();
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
        v522.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_504;
        }
        super.<init>(v522);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (e0.class == 0) {
            // goto LABEL_4;
        }
        if (e0.f == 0) {
            // goto LABEL_4;
        }
        e0.f = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (e0.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = e0.a ^ 0x53B0929CE470;
        if (((int)(NativeSupport.raw(54616, v560))) != 0) {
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
            v560 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v560);
            v30 = sub_46EF4360ED20(env, 54616, v49);
        }
        v520 = Cipher.getInstance(v30);
        v521 = (int)(((int)(v520 >>> 32)) >>> 32);
        v521 = 2;
        if (((int)(NativeSupport.raw(54617, v559))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v559 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v559);
            v35 = sub_46EF4360ED20(env, 54617, v52);
        }
        v522.m256i_i64[0] = v35;
        v522.m256i_i64[0] = SecretKeyFactory.getInstance(v522);
        v522.m256i_i32[2] = 8;
        v39 = new byte[8];
        v522.m256i_i64[1] = v39;
        if (v39 != 0) {
            v522.m256i_i64[2] = v39;
            v522.m256i_i32[6] = 0;
            v534 = HIBYTE(e0.a);
            v531 = SHIBYTE(e0.a);
            v523 = (int)(SHIBYTE(e0.a));
            if ((v522.m256i_i32[6] >= v39.length) || (v522.m256i_i32[6] < 0)) {
                // label LABEL_404:
                // goto LABEL_505;
            }
            NativeSupport.setByteArrayRegion(v39, v522.m256i_u32[6], 1, v523);
            while (1) {
                v522.m256i_i64[2] = v522.m256i_i64[1];
                v522.m256i_i32[6] = 1;
                v523 = (int)((byte)(((long)(v29 << 8)) >> 56));
                if (v522.m256i_i64[1] == 0) {
                    break;
                }
                v55 = v522.m256i_i64[1].length;
                if ((v522.m256i_i32[6] >= v55) || (v522.m256i_i32[6] < 0)) {
                    // goto LABEL_404;
                }
                NativeSupport.setByteArrayRegion(v522.m256i_i64[1], v522.m256i_u32[6], 1, v523);
                if (0 >= 0xFF) {
                    v628 = *v522.m256i_i8;
                    *v522.m256i_i8 = v628;
                } else {
                    ++v45;
                }
                v522.m256i_i32[4] = ++v44;
                v522.m256i_i32[6] = 8;
                v526 = 0;
                if (8 == 64) {
                    v522.m256i_i64[2] = new DESKeySpec();
                    if (v522.m256i_i64[2] != 0) {
                        *(v522.m256i_u64[2]) = *(v522.m256i_u64[1]);
                        v522.m256i_i64[1] = v522.m256i_i64[3];
                        v522.m256i_i64[2] = v522.m256i_i64[3];
                        v522.m256i_i64[3] = v522.m256i_i64[2];
                        if (v522.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v522.m256i_u64[3]);
                        if (v522.m256i_i64[0] == 0) {
                            break;
                        }
                        v522.m256i_i64[0] = v522.m256i_i64[0].generateSecret(v522.m256i_u64[1]);
                        v62 = new IvParameterSpec();
                        v522.m256i_i64[1] = v62;
                        if (v62 != 0) {
                            v522.m256i_i64[2] = v62;
                            v522.m256i_i32[6] = 8;
                            v522.m256i_i64[3] = new byte[8];
                            if (v522.m256i_i64[3] != 0) {
                                if (v522.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v522.m256i_u64[3]);
                                if (v520 == 0) {
                                    break;
                                }
                                v520.init(v521);
                                v520 = 21;
                                v69 = new String[(int)v520];
                                if (v69 != 0) {
                                    v520 = 0;
                                    if (((int)(NativeSupport.raw(54618, v558))) != 0) {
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
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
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
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v558 = v72.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v74 = NewGlobalRef(v558);
                                        v71 = sub_46EF4360ED20(env, 54618, v74);
                                    }
                                    v520 = sub_46EF4360F510(env, v71);
                                    // label LABEL_95:
                                    v528 = 0;
                                    v86 = (-1) + 1;
                                    v521 = (-1) + 1;
                                    v87 = (int)(((int)(v521 >>> 32)) >>> 32);
                                    v522.m256i_i32[2] = 16;
                                    v87 = (16 + (-1)) + 1;
                                    v522.m256i_i64[0] = v87;
                                    if (v71 == 0) {
                                        break;
                                    }
                                    v520 = v71.substring(v521);
                                    while (1) {
                                        v528 = v526;
                                        v529 = v520;
                                        v548 = 16;
                                        v521 = -1;
                                        if (((int)(NativeSupport.raw(54672, v556))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v100 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v556 = v100.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v102 = NewGlobalRef(v556);
                                            v99 = sub_46EF4360ED20(env, 54672, v102);
                                        }
                                        v522.m256i_i64[0] = v99;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.getBytes == 0) {
                                            break;
                                        }
                                        if (v520 == 0) {
                                            // goto LABEL_504;
                                        }
                                        v521 = v520.getBytes(v522);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v522.m256i_i64[0] = v521;
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v520 == 0) {
                                            // goto LABEL_504;
                                        }
                                        v521 = v520.doFinal(v522);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (e0.class == 0) {
                                            break;
                                        }
                                        if (e0.a == 0) {
                                            break;
                                        }
                                        v521 = e0.a(v521);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.intern == 0) {
                                            break;
                                        }
                                        if (v521 == 0) {
                                            // goto LABEL_504;
                                        }
                                        v521 = v521.intern();
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)v528) >= 0xFF) {
                                            v111 = v521;
                                        } else {
                                            v113 = v528 + 1;
                                        }
                                        v533 = v113;
                                        v522.m256i_i32[0] = v528;
                                        v522.m256i_i64[0] = v521;
                                        if (((int)v111) != 0) {
                                            if (v69 == 0) {
                                                // goto LABEL_504;
                                            }
                                            v69[0] = /*value unresolved*/ null;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v520 = v86 + v548;
                                            v521 = __PAIR64__((int)(v520 >>> 32), v529);
                                            if ((v86 + ((int)v548)) < ((int)v529)) {
                                                v521 = v86 + v548;
                                                if (v71 == 0) {
                                                    // goto LABEL_504;
                                                }
                                                v520 = v71.charAt(v521);
                                                v133 = v528 + 1;
                                                v79 = v533 + 1;
                                                if (((int)v533) == 255) {
                                                }
                                                // goto LABEL_95;
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(54668, v557))) != 0) {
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
                                                v124 = NativeSupport.newString(stack);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v557 = v124.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v126 = NewGlobalRef(v557);
                                                v91 = sub_46EF4360ED20(env, 54668, v126);
                                            }
                                            v520 = sub_46EF4360F510(env, v91);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                        } else {
                                            if (v69 == 0) {
                                                // goto LABEL_504;
                                            }
                                            v69[0] = /*value unresolved*/ null;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v520 = v86 + v548;
                                            v116 = v86 + v548;
                                            v521 = __PAIR64__((int)(v520 >>> 32), v529);
                                            if ((v86 + ((int)v548)) >= ((int)v529)) {
                                                e0.b = v69;
                                                v140 = new ConcurrentHashMap();
                                                if (v140 != 0) {
                                                    if (v140 == 0) {
                                                        // goto LABEL_504;
                                                    }
                                                    super.<init>();
                                                    e0.e = v140;
                                                    v520 = 350;
                                                    v522.m256i_i64[0] = v29;
                                                    v521 = e0.a ^ 0x6211AE04D8BB170;
                                                    if (((int)(NativeSupport.raw(54670, v532))) == 0) {
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (lookup == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v529 = Object.lookup();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        // goto LABEL_4;
                                                        if (Class.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v147 = new Class[3];
                                                        if (MethodHandles.Lookup.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v147[0] = MethodHandles.Lookup.class;
                                                        if (String.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v147[1] = String.class;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v147[2] = MethodType.class;
                                                        if (MethodType.methodType == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v154 = MethodType.methodType();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (MethodHandles.Lookup.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.findStatic == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v529.findStatic();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        // goto LABEL_4;
                                                        if (Class.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v159 = new Class[2];
                                                        if (Integer.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Integer.TYPE == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v159[0] = Integer.TYPE;
                                                        if (Long.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Long.TYPE == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v159[1] = Long.TYPE;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v169 = MethodType.methodType();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v171 = new Object[3];
                                                        v171[0] = v529;
                                                        v171[1] = "m";
                                                        v171[2] = v169;
                                                        if (InternalUtil.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v532 = InternalUtil.invokeMethodHandle();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.spreadOf == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v532 = InternalUtil.spreadOf();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v177 = NewGlobalRef(v532);
                                                        v532 = sub_46EF4360ED20(env, 54670, v177);
                                                    }
                                                    v179 = new Object[2];
                                                    v183 = Integer.valueOf();
                                                    v179[0] = v183;
                                                    v187 = Long.valueOf();
                                                    v179[1] = v187;
                                                    v191 = InternalUtil.invokeSpread();
                                                    e0.O = v191;
                                                    v197 = new HashMap();
                                                    if (v197 != 0) {
                                                        v522.m256i_i32[0] = 13;
                                                        if (v197 == 0) {
                                                            // goto LABEL_504;
                                                        }
                                                        super.<init>(v522);
                                                        e0.i = v197;
                                                        if (((int)(NativeSupport.raw(54674, v555))) != 0) {
                                                        } else {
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
                                                            v555 = v203.intern();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v205 = NewGlobalRef(v555);
                                                            v202 = sub_46EF4360ED20(env, 54674, v205);
                                                        }
                                                        if (Cipher.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Cipher.getInstance == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v520 = Cipher.getInstance(v202);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v521 = (int)(((int)(v520 >>> 32)) >>> 32);
                                                        v521 = 2;
                                                        if (((int)(NativeSupport.raw(54675, v554))) != 0) {
                                                        } else {
                                                            __rdtsc();
                                                            v211 = NativeSupport.newString(&4522052);
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.intern == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v554 = v211.intern();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v213 = NewGlobalRef(v554);
                                                            v210 = sub_46EF4360ED20(env, 54675, v213);
                                                        }
                                                        v522.m256i_i64[0] = v210;
                                                        if (SecretKeyFactory.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (SecretKeyFactory.getInstance == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v522.m256i_i64[0] = SecretKeyFactory.getInstance(v522);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v522.m256i_i32[2] = 8;
                                                        v217 = new byte[8];
                                                        v522.m256i_i64[1] = v217;
                                                        if (v217 == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v522.m256i_i64[2] = v217;
                                                        v522.m256i_i32[6] = 0;
                                                        v523 = __PAIR64__((int)(v534 >>> 32), v531);
                                                        if ((v522.m256i_i32[6] >= v217.length) || (v522.m256i_i32[6] < 0)) {
                                                            // goto LABEL_404;
                                                        }
                                                        NativeSupport.setByteArrayRegion(v217, v522.m256i_u32[6], 1, v523);
                                                        while (1) {
                                                            v522.m256i_i64[2] = v522.m256i_i64[1];
                                                            v527 = 1;
                                                            v522.m256i_i32[6] = 1;
                                                            v229 = ((long)(v29 << 8)) >> 56;
                                                            v523 = (int)(((int)(v229 >>> 32)) >>> 32);
                                                            v523 = (byte)v229;
                                                            if (v522.m256i_i64[1] == 0) {
                                                                // goto LABEL_504;
                                                            }
                                                            v231 = v522.m256i_i64[1].length;
                                                            if ((v522.m256i_i32[6] >= v231) || (v522.m256i_i32[6] < 0)) {
                                                                // goto LABEL_404;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v522.m256i_i64[1], v522.m256i_u32[6], 1, v523);
                                                            if (v533 >= 0xFF) {
                                                                v625 = *v522.m256i_i8;
                                                                *v522.m256i_i8 = v625;
                                                            } else {
                                                                v234 = v533 + 1;
                                                            }
                                                            v221 = v527 + 1;
                                                            v522.m256i_i32[4] = v527 + 1;
                                                            v522.m256i_i32[6] = 8;
                                                            v220 = 8 + 8;
                                                            v527 = v234;
                                                            if (v220 == 64) {
                                                                if (DESKeySpec.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v522.m256i_i64[2] = new DESKeySpec();
                                                                if (v522.m256i_i64[2] == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                *(v522.m256i_u64[2]) = *(v522.m256i_u64[1]);
                                                                v522.m256i_i64[1] = v522.m256i_i64[3];
                                                                v522.m256i_i64[2] = v522.m256i_i64[3];
                                                                v522.m256i_i64[3] = v522.m256i_i64[2];
                                                                if (self. >= init>) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v522.m256i_i64[2] == 0) {
                                                                    // goto LABEL_504;
                                                                }
                                                                super.<init>(v522.m256i_u64[3]);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (SecretKeyFactory.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.generateSecret == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v522.m256i_i64[0] == 0) {
                                                                    // goto LABEL_504;
                                                                }
                                                                v522.m256i_i64[0] = v522.m256i_i64[0].generateSecret(v522.m256i_u64[1]);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (IvParameterSpec.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v242 = new IvParameterSpec();
                                                                v522.m256i_i64[1] = v242;
                                                                if (v242 == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v522.m256i_i64[2] = v242;
                                                                v522.m256i_i32[6] = 8;
                                                                v522.m256i_i64[3] = new byte[8];
                                                                if (v522.m256i_i64[3] == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (IvParameterSpec.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self. >= init>) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v522.m256i_i64[2] == 0) {
                                                                    // goto LABEL_504;
                                                                }
                                                                super.<init>(v522.m256i_u64[3]);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (Cipher.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.init == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v520 == 0) {
                                                                    // goto LABEL_504;
                                                                }
                                                                v520.init(v521);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v520 = 41;
                                                                v247 = new long[41];
                                                                if (v247 == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v520 = 0;
                                                                if (((int)(NativeSupport.raw(54677, v553))) != 0) {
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
                                                                    v250 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v553 = v250.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v252 = NewGlobalRef(v553);
                                                                    v249 = sub_46EF4360ED20(env, 54677, v252);
                                                                }
                                                                v520 = sub_46EF4360F510(env, v249);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v521 = 0;
                                                                v522.m256i_i32[0] = 8;
                                                                if (String.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                // label LABEL_278:
                                                                v526 = v520;
                                                                v527 = 8;
                                                                if (self.substring == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v249 == 0) {
                                                                    // goto LABEL_504;
                                                                }
                                                                v520 = v249.substring(v521);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(54678, v552))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v265 = NativeSupport.newString(stack);
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v552 = v265.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v267 = NewGlobalRef(v552);
                                                                    v264 = sub_46EF4360ED20(env, 54678, v267);
                                                                }
                                                                if (self.getBytes == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v520 != 0) {
                                                                    v520 = v520.getBytes(v264);
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v521 = 0;
                                                                    v522.m256i_i64[0] = v520;
                                                                    v522.m256i_i32[2] = 0;
                                                                    if (v520 != 0) {
                                                                        if ((v522.m256i_i32[2] < v520.length) && (v522.m256i_i32[2] >= 0)) {
                                                                            v271 = GetPrimitiveArrayCritical(v520, 0);
                                                                            v522.m256i_i32[0] = *(v271 + v522.m256i_i32[2]);
                                                                            ReleasePrimitiveArrayCritical(v520, v271, 2);
                                                                            v522.m256i_i64[0] = ((long)v522.m256i_u32[0]) << 56;
                                                                            v522.m256i_i64[1] = v520;
                                                                            v522.m256i_i32[4] = 1;
                                                                            if ((v522.m256i_i32[4] < v520.length) && (v522.m256i_i32[4] >= 0)) {
                                                                                v273 = GetPrimitiveArrayCritical(v520, 0);
                                                                                v522.m256i_i32[2] = *(v273 + v522.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v520, v273, 2);
                                                                                v522.m256i_i64[2] = 2;
                                                                                v522.m256i_i64[0] = ((long)v522.m256i_u8[8]) << 48;
                                                                                v522.m256i_i64[1] = v520;
                                                                                if ((v522.m256i_i32[4] < v520.length) && (v522.m256i_i32[4] >= 0)) {
                                                                                    v275 = GetPrimitiveArrayCritical(v520, 0);
                                                                                    v522.m256i_i32[2] = *(v275 + v522.m256i_i32[4]);
                                                                                    ReleasePrimitiveArrayCritical(v520, v275, 2);
                                                                                    v522.m256i_i64[2] = 3;
                                                                                    v522.m256i_i64[0] = ((long)v522.m256i_u8[8]) << 40;
                                                                                    v522.m256i_i64[1] = v520;
                                                                                    if ((v522.m256i_i32[4] < v520.length) && (v522.m256i_i32[4] >= 0)) {
                                                                                        v277 = GetPrimitiveArrayCritical(v520, 0);
                                                                                        v522.m256i_i32[2] = *(v277 + v522.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v520, v277, 2);
                                                                                        v522.m256i_i64[2] = 4;
                                                                                        v522.m256i_i64[0] = ((long)v522.m256i_u8[8]) << 32;
                                                                                        v522.m256i_i64[1] = v520;
                                                                                        if ((v522.m256i_i32[4] < v520.length) && (v522.m256i_i32[4] >= 0)) {
                                                                                            v279 = GetPrimitiveArrayCritical(v520, 0);
                                                                                            v522.m256i_i32[2] = *(v279 + v522.m256i_i32[4]);
                                                                                            ReleasePrimitiveArrayCritical(v520, v279, 2);
                                                                                            v522.m256i_i64[2] = 5;
                                                                                            v522.m256i_i64[0] = (int)(v522.m256i_i32[2] << 24);
                                                                                            v522.m256i_i64[1] = v520;
                                                                                            if ((v522.m256i_i32[4] < v520.length) && (v522.m256i_i32[4] >= 0)) {
                                                                                                v281 = GetPrimitiveArrayCritical(v520, 0);
                                                                                                v522.m256i_i32[2] = *(v281 + v522.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v520, v281, 2);
                                                                                                v522.m256i_i64[2] = 6;
                                                                                                v522.m256i_i64[0] = v522.m256i_u8[8] << 16;
                                                                                                v522.m256i_i64[1] = v520;
                                                                                                if ((v522.m256i_i32[4] < v520.length) && (v522.m256i_i32[4] >= 0)) {
                                                                                                    v283 = GetPrimitiveArrayCritical(v520, 0);
                                                                                                    v522.m256i_i32[2] = *(v283 + v522.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v520, v283, 2);
                                                                                                    v522.m256i_i64[2] = 7;
                                                                                                    v522.m256i_i64[0] = (int)(v522.m256i_i16[4] << 8);
                                                                                                    v522.m256i_i64[1] = v520;
                                                                                                    if ((v522.m256i_i32[4] < v520.length) && (v522.m256i_i32[4] >= 0)) {
                                                                                                        v285 = GetPrimitiveArrayCritical(v520, 0);
                                                                                                        v522.m256i_i32[2] = *(v285 + v522.m256i_i32[4]);
                                                                                                        ReleasePrimitiveArrayCritical(v520, v285, 2);
                                                                                                        v522.m256i_i64[0] = v522.m256i_u8[8];
                                                                                                        v522.m256i_i64[1] = 0xFFFFFFFF;
                                                                                                        *(v522.m256i_u64[1]) = *v522.m256i_i8;
                                                                                                        v522.m256i_i64[0] = v522.m256i_i64[2];
                                                                                                        v522.m256i_i32[2] = 8;
                                                                                                        v287 = new byte[8];
                                                                                                        v522.m256i_i64[1] = v287;
                                                                                                        if (v287 == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v547 = 0 + 1;
                                                                                                        while (1) {
                                                                                                            v534 = v527;
                                                                                                            v526 = v526;
                                                                                                            v522.m256i_i64[2] = v287;
                                                                                                            v522.m256i_i32[6] = 0;
                                                                                                            v523 = (int)(SHIBYTE(v522.m256i_i64[1]));
                                                                                                            if (v522.m256i_i32[6] >= v287.length) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v522.m256i_i32[6] < 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v287, v522.m256i_u32[6], 1, v523);
                                                                                                            v522.m256i_i64[2] = v522.m256i_i64[1];
                                                                                                            v522.m256i_i32[6] = 1;
                                                                                                            v523 = (int)(SBYTE6(v522.m256i_i64[1]));
                                                                                                            v303 = v522.m256i_i64[1].length;
                                                                                                            if (v522.m256i_i32[6] >= v303) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v522.m256i_i32[6] < 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v522.m256i_i64[1], v522.m256i_u32[6], 1, v523);
                                                                                                            v522.m256i_i64[2] = v522.m256i_i64[1];
                                                                                                            v522.m256i_i32[6] = 2;
                                                                                                            v523 = (int)(SBYTE5(v522.m256i_i64[1]));
                                                                                                            v305 = v522.m256i_i64[1].length;
                                                                                                            if (v522.m256i_i32[6] >= v305) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v522.m256i_i32[6] < 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v522.m256i_i64[1], v522.m256i_u32[6], 1, v523);
                                                                                                            v522.m256i_i64[2] = v522.m256i_i64[1];
                                                                                                            v522.m256i_i32[6] = 3;
                                                                                                            v307 = (int)(v522.m256i_i64[1] >>> 32);
                                                                                                            v307 = SBYTE4(v522.m256i_i64[1]);
                                                                                                            v308 = v522.m256i_i64[1].length;
                                                                                                            if (v522.m256i_i32[6] >= v308) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v522.m256i_i32[6] < 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v522.m256i_i64[1], v522.m256i_u32[6], 1, v307);
                                                                                                            v522.m256i_i64[2] = v522.m256i_i64[1];
                                                                                                            v522.m256i_i32[6] = 4;
                                                                                                            v310 = v522.m256i_i64[1] >> 24;
                                                                                                            v310 = SBYTE3(v522.m256i_i64[1]);
                                                                                                            v311 = v522.m256i_i64[1].length;
                                                                                                            if (v522.m256i_i32[6] >= v311) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v522.m256i_i32[6] < 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v522.m256i_i64[1], v522.m256i_u32[6], 1, v310);
                                                                                                            v522.m256i_i64[2] = v522.m256i_i64[1];
                                                                                                            v522.m256i_i32[6] = 5;
                                                                                                            v313 = v522.m256i_i64[1] >> 16;
                                                                                                            v313 = SBYTE2(v522.m256i_i64[1]);
                                                                                                            v314 = v522.m256i_i64[1].length;
                                                                                                            if (v522.m256i_i32[6] >= v314) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v522.m256i_i32[6] < 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v522.m256i_i64[1], v522.m256i_u32[6], 1, v313);
                                                                                                            v522.m256i_i64[2] = v522.m256i_i64[1];
                                                                                                            v522.m256i_i32[6] = 6;
                                                                                                            v316 = v522.m256i_i64[1] >> 8;
                                                                                                            v316 = SBYTE1(v522.m256i_i64[1]);
                                                                                                            v317 = v522.m256i_i64[1].length;
                                                                                                            if (v522.m256i_i32[6] >= v317) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v522.m256i_i32[6] < 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v522.m256i_i64[1], v522.m256i_u32[6], 1, v316);
                                                                                                            v522.m256i_i64[2] = v522.m256i_i64[1];
                                                                                                            v522.m256i_i32[6] = 7;
                                                                                                            v523 = (int)(((int)(v522.m256i_i64[1] >>> 32)) >>> 32);
                                                                                                            v523 = (byte)v522.m256i_i64[1];
                                                                                                            v319 = v522.m256i_i64[1].length;
                                                                                                            if ((v522.m256i_i32[6] >= v319) || (v522.m256i_i32[6] < 0)) {
                                                                                                                break;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v522.m256i_i64[1], v522.m256i_u32[6], 1, v523);
                                                                                                            v522.m256i_i64[1] = v520;
                                                                                                            v522.m256i_i64[2] = v522.m256i_i64[1];
                                                                                                            if (Cipher.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (self.doFinal == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (v522.m256i_i64[1] == 0) {
                                                                                                                // goto LABEL_504;
                                                                                                            }
                                                                                                            v522.m256i_i64[1] = v522.m256i_i64[1].doFinal(v522.m256i_u64[2]);
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v522.m256i_i32[4] = 0;
                                                                                                            if (v522.m256i_i64[1] == 0) {
                                                                                                                // goto LABEL_504;
                                                                                                            }
                                                                                                            v323 = v522.m256i_i64[1].length;
                                                                                                            if (v522.m256i_i32[4] >= v323) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v522.m256i_i32[4] < 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            v324 = GetPrimitiveArrayCritical(v522.m256i_i64[1], 0);
                                                                                                            v522.m256i_i32[2] = *(v324 + v522.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v522.m256i_i64[1], v324, 2);
                                                                                                            v522.m256i_i64[1] = ((long)v522.m256i_u32[2]) << 56;
                                                                                                            v522.m256i_i64[2] = v522.m256i_i64[1];
                                                                                                            v522.m256i_i32[6] = 1;
                                                                                                            v325 = v522.m256i_i64[1].length;
                                                                                                            if (v522.m256i_i32[6] >= v325) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v522.m256i_i32[6] < 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            v326 = GetPrimitiveArrayCritical(v522.m256i_i64[1], 0);
                                                                                                            v522.m256i_i32[4] = *(v326 + v522.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v522.m256i_i64[1], v326, 2);
                                                                                                            v522.m256i_i64[3] = 2;
                                                                                                            v522.m256i_i64[1] = ((long)v522.m256i_u8[16]) << 48;
                                                                                                            v522.m256i_i64[2] = v522.m256i_i64[1];
                                                                                                            v327 = v522.m256i_i64[1].length;
                                                                                                            if (v522.m256i_i32[6] >= v327) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v522.m256i_i32[6] < 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            v328 = GetPrimitiveArrayCritical(v522.m256i_i64[1], 0);
                                                                                                            v522.m256i_i32[4] = *(v328 + v522.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v522.m256i_i64[1], v328, 2);
                                                                                                            v522.m256i_i64[3] = 3;
                                                                                                            v522.m256i_i64[1] = ((long)v522.m256i_u8[16]) << 40;
                                                                                                            v522.m256i_i64[2] = v522.m256i_i64[1];
                                                                                                            v329 = v522.m256i_i64[1].length;
                                                                                                            if (v522.m256i_i32[6] >= v329) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v522.m256i_i32[6] < 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            v330 = GetPrimitiveArrayCritical(v522.m256i_i64[1], 0);
                                                                                                            v522.m256i_i32[4] = *(v330 + v522.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v522.m256i_i64[1], v330, 2);
                                                                                                            v522.m256i_i64[3] = 4;
                                                                                                            v522.m256i_i64[1] = ((long)v522.m256i_u8[16]) << 32;
                                                                                                            v522.m256i_i64[2] = v522.m256i_i64[1];
                                                                                                            v331 = v522.m256i_i64[1].length;
                                                                                                            if (v522.m256i_i32[6] >= v331) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v522.m256i_i32[6] < 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            v332 = GetPrimitiveArrayCritical(v522.m256i_i64[1], 0);
                                                                                                            v522.m256i_i32[4] = *(v332 + v522.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v522.m256i_i64[1], v332, 2);
                                                                                                            v522.m256i_i64[3] = 5;
                                                                                                            v522.m256i_i64[1] = (int)(v522.m256i_i32[4] << 24);
                                                                                                            v522.m256i_i64[2] = v522.m256i_i64[1];
                                                                                                            v333 = v522.m256i_i64[1].length;
                                                                                                            if (v522.m256i_i32[6] >= v333) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v522.m256i_i32[6] < 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            v334 = GetPrimitiveArrayCritical(v522.m256i_i64[1], 0);
                                                                                                            v522.m256i_i32[4] = *(v334 + v522.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v522.m256i_i64[1], v334, 2);
                                                                                                            v522.m256i_i64[3] = 6;
                                                                                                            v522.m256i_i64[1] = v522.m256i_u8[16] << 16;
                                                                                                            v522.m256i_i64[2] = v522.m256i_i64[1];
                                                                                                            v335 = v522.m256i_i64[1].length;
                                                                                                            if (v522.m256i_i32[6] >= v335) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v522.m256i_i32[6] < 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            v336 = GetPrimitiveArrayCritical(v522.m256i_i64[1], 0);
                                                                                                            v522.m256i_i32[4] = *(v336 + v522.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v522.m256i_i64[1], v336, 2);
                                                                                                            v522.m256i_i64[3] = 7;
                                                                                                            v522.m256i_i64[1] = (int)(v522.m256i_i16[8] << 8);
                                                                                                            v522.m256i_i64[2] = v522.m256i_i64[1];
                                                                                                            v337 = v522.m256i_i64[1].length;
                                                                                                            if ((v522.m256i_i32[6] >= v337) || (v522.m256i_i32[6] < 0)) {
                                                                                                                break;
                                                                                                            }
                                                                                                            v338 = GetPrimitiveArrayCritical(v522.m256i_i64[1], 0);
                                                                                                            v522.m256i_i32[4] = *(v338 + v522.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v522.m256i_i64[1], v338, 2);
                                                                                                            v522.m256i_i64[3] = 255;
                                                                                                            v522.m256i_i64[1] = v522.m256i_u8[16];
                                                                                                            *(v522.m256i_u64[1]) = *v522.m256i_i8;
                                                                                                            v522.m256i_i64[0] = v522.m256i_i64[2];
                                                                                                            if (v527 >= 0xFF) {
                                                                                                            } else {
                                                                                                                v339 = v527 + 1;
                                                                                                            }
                                                                                                            v533 = v339;
                                                                                                            if (v522.m256i_i32[2] != 0) {
                                                                                                                if (v247 == 0) {
                                                                                                                    // goto LABEL_504;
                                                                                                                }
                                                                                                                if ((((int)v521) >= v247.length) || (((int)v521) < 0)) {
                                                                                                                    // goto LABEL_404;
                                                                                                                }
                                                                                                                SetLongArrayRegion(v247, (int)v521, 1, v522.m256i_i64[0]);
                                                                                                                v520 = v534;
                                                                                                                v521 = v526;
                                                                                                                if (((int)v534) < ((int)v526)) {
                                                                                                                    if (((int)v533) == 255) {
                                                                                                                    } else {
                                                                                                                        v390 = v533 + 1;
                                                                                                                    }
                                                                                                                    v521 = v534;
                                                                                                                    v394 = v534 + 8;
                                                                                                                    v522.m256i_i32[0] = v534 + 8;
                                                                                                                    // goto LABEL_278;
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (((int)(NativeSupport.raw(54679, v551))) != 0) {
                                                                                                                } else {
                                                                                                                    __rdtsc();
                                                                                                                    __rdtsc();
                                                                                                                    __rdtsc();
                                                                                                                    __rdtsc();
                                                                                                                    v359 = NativeSupport.newString(stack);
                                                                                                                    if (String.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (self.intern == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v551 = v359.intern();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v361 = NewGlobalRef(v551);
                                                                                                                    v350 = sub_46EF4360ED20(env, 54679, v361);
                                                                                                                }
                                                                                                                v520 = sub_46EF4360F510(env, v350);
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                            } else {
                                                                                                                if (v520 == 0) {
                                                                                                                    // goto LABEL_504;
                                                                                                                }
                                                                                                                if ((((int)v350) >= v520.length) || (((int)v350) < 0)) {
                                                                                                                    // goto LABEL_404;
                                                                                                                }
                                                                                                                SetLongArrayRegion(v247, (int)v350, 1, v522.m256i_i64[0]);
                                                                                                                v520 = v534;
                                                                                                                v521 = v526;
                                                                                                                if (((int)v534) >= ((int)v526)) {
                                                                                                                    e0.g = v247;
                                                                                                                    v403 = new ConcurrentHashMap();
                                                                                                                    if (v403 != 0) {
                                                                                                                        if (v403 == 0) {
                                                                                                                            // goto LABEL_504;
                                                                                                                        }
                                                                                                                        super.<init>();
                                                                                                                        e0.h = v403;
                                                                                                                        v520 = 3964;
                                                                                                                        v522.m256i_i64[0] = 0x2BF71AD993F429F4;
                                                                                                                        v521 = e0.a ^ 0x2BF749690168CD84;
                                                                                                                        if (((int)(NativeSupport.raw(54682, v532))) == 0) {
                                                                                                                            if (Object.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (lookup == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v409 = Object.lookup();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            // goto LABEL_4;
                                                                                                                            if (Class.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v411 = new Class[3];
                                                                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v411[0] = MethodHandles.Lookup.class;
                                                                                                                            if (String.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v411[1] = String.class;
                                                                                                                            if (MethodType.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v411[2] = MethodType.class;
                                                                                                                            if (MethodType.methodType == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v418 = MethodType.methodType();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (self.findStatic == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v409.findStatic();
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
                                                                                                                            v427 = new Class[2];
                                                                                                                            v427[0] = Integer.TYPE;
                                                                                                                            if (Long.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (Long.TYPE == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v427[1] = Long.TYPE;
                                                                                                                            if (MethodType.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v434 = MethodType.methodType();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (Object.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v436 = new Object[3];
                                                                                                                            v436[0] = v409;
                                                                                                                            v436[1] = "r";
                                                                                                                            v436[2] = v434;
                                                                                                                            if (InternalUtil.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v532 = InternalUtil.invokeMethodHandle();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v532 = InternalUtil.spreadOf();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v442 = NewGlobalRef(v532);
                                                                                                                            v532 = sub_46EF4360ED20(env, 54682, v442);
                                                                                                                        }
                                                                                                                        v444 = new Object[2];
                                                                                                                        v448 = Integer.valueOf();
                                                                                                                        v444[0] = v448;
                                                                                                                        v452 = Long.valueOf();
                                                                                                                        v444[1] = v452;
                                                                                                                        v456 = InternalUtil.invokeSpread();
                                                                                                                        v520 = v456.intValue();
                                                                                                                        e0.P = (int)v520;
                                                                                                                        v520 = 6854;
                                                                                                                        v522.m256i_i64[0] = 0x4DF867D8816ABC4A;
                                                                                                                        v521 = e0.a ^ 0x4DF8346813F6583A;
                                                                                                                        if (((int)(NativeSupport.raw(54685, v532))) == 0) {
                                                                                                                            if (Object.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (lookup == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v462 = Object.lookup();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            // goto LABEL_4;
                                                                                                                            if (Class.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v464 = new Class[3];
                                                                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v464[0] = MethodHandles.Lookup.class;
                                                                                                                            if (String.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v464[1] = String.class;
                                                                                                                            if (MethodType.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v464[2] = MethodType.class;
                                                                                                                            if (MethodType.methodType == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v471 = MethodType.methodType();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (self.findStatic == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v462.findStatic();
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
                                                                                                                            v480 = new Class[2];
                                                                                                                            v480[0] = Integer.TYPE;
                                                                                                                            if (Long.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (Long.TYPE == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v480[1] = Long.TYPE;
                                                                                                                            if (MethodType.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v487 = MethodType.methodType();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (Object.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v489 = new Object[3];
                                                                                                                            v489[0] = v462;
                                                                                                                            v489[1] = "r";
                                                                                                                            v489[2] = v487;
                                                                                                                            if (InternalUtil.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v532 = InternalUtil.invokeMethodHandle();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v532 = InternalUtil.spreadOf();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v495 = NewGlobalRef(v532);
                                                                                                                            v532 = sub_46EF4360ED20(env, 54685, v495);
                                                                                                                        }
                                                                                                                        v497 = new Object[2];
                                                                                                                        v501 = Integer.valueOf();
                                                                                                                        v497[0] = v501;
                                                                                                                        v505 = Long.valueOf();
                                                                                                                        v497[1] = v505;
                                                                                                                        v509 = InternalUtil.invokeSpread();
                                                                                                                        v520 = v509.intValue();
                                                                                                                        e0.U = (int)v520;
                                                                                                                    }
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (((int)v533) == 255) {
                                                                                                                } else {
                                                                                                                    v358 = v533 + 1;
                                                                                                                }
                                                                                                            }
                                                                                                            v528 = v358;
                                                                                                            v526 = v526;
                                                                                                            v521 = v534;
                                                                                                            v529 = v534 + 8;
                                                                                                            v522.m256i_i32[0] = v534 + 8;
                                                                                                            if (String.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (self.substring == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (v249 == 0) {
                                                                                                                // goto LABEL_504;
                                                                                                            }
                                                                                                            v520 = v249.substring(v521);
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (((int)(NativeSupport.raw(54680, v550))) != 0) {
                                                                                                            } else {
                                                                                                                __rdtsc();
                                                                                                                __rdtsc();
                                                                                                                __rdtsc();
                                                                                                                v364 = NativeSupport.newString(stack);
                                                                                                                if (self.intern == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v550 = v364.intern();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v366 = NewGlobalRef(v550);
                                                                                                                v363 = sub_46EF4360ED20(env, 54680, v366);
                                                                                                            }
                                                                                                            if (self.getBytes == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (v520 == 0) {
                                                                                                                // goto LABEL_504;
                                                                                                            }
                                                                                                            v520 = v520.getBytes(v363);
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v521 = v547;
                                                                                                            v522.m256i_i64[0] = v520;
                                                                                                            v522.m256i_i32[2] = 0;
                                                                                                            if (v520 == 0) {
                                                                                                                // goto LABEL_504;
                                                                                                            }
                                                                                                            if (v522.m256i_i32[2] >= v520.length) {
                                                                                                                // goto LABEL_404;
                                                                                                            }
                                                                                                            if (v522.m256i_i32[2] < 0) {
                                                                                                                // goto LABEL_404;
                                                                                                            }
                                                                                                            v369 = GetPrimitiveArrayCritical(v520, 0);
                                                                                                            v522.m256i_i32[0] = *(v369 + v522.m256i_i32[2]);
                                                                                                            ReleasePrimitiveArrayCritical(v520, v369, 2);
                                                                                                            v522.m256i_i64[0] = ((long)v522.m256i_u32[0]) << 56;
                                                                                                            v522.m256i_i64[1] = v520;
                                                                                                            v522.m256i_i32[4] = 1;
                                                                                                            if (v522.m256i_i32[4] >= v520.length) {
                                                                                                                // goto LABEL_404;
                                                                                                            }
                                                                                                            if (v522.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_404;
                                                                                                            }
                                                                                                            v371 = GetPrimitiveArrayCritical(v520, 0);
                                                                                                            v522.m256i_i32[2] = *(v371 + v522.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v520, v371, 2);
                                                                                                            v522.m256i_i64[2] = 2;
                                                                                                            v522.m256i_i64[0] = ((long)v522.m256i_u8[8]) << 48;
                                                                                                            v522.m256i_i64[1] = v520;
                                                                                                            if (v522.m256i_i32[4] >= v520.length) {
                                                                                                                // goto LABEL_404;
                                                                                                            }
                                                                                                            if (v522.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_404;
                                                                                                            }
                                                                                                            v373 = GetPrimitiveArrayCritical(v520, 0);
                                                                                                            v522.m256i_i32[2] = *(v373 + v522.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v520, v373, 2);
                                                                                                            v522.m256i_i64[2] = 3;
                                                                                                            v522.m256i_i64[0] = ((long)v522.m256i_u8[8]) << 40;
                                                                                                            v522.m256i_i64[1] = v520;
                                                                                                            if (v522.m256i_i32[4] >= v520.length) {
                                                                                                                // goto LABEL_404;
                                                                                                            }
                                                                                                            if (v522.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_404;
                                                                                                            }
                                                                                                            v375 = GetPrimitiveArrayCritical(v520, 0);
                                                                                                            v522.m256i_i32[2] = *(v375 + v522.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v520, v375, 2);
                                                                                                            v522.m256i_i64[2] = 4;
                                                                                                            v522.m256i_i64[0] = ((long)v522.m256i_u8[8]) << 32;
                                                                                                            v522.m256i_i64[1] = v520;
                                                                                                            if (v522.m256i_i32[4] >= v520.length) {
                                                                                                                // goto LABEL_404;
                                                                                                            }
                                                                                                            if (v522.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_404;
                                                                                                            }
                                                                                                            v377 = GetPrimitiveArrayCritical(v520, 0);
                                                                                                            v522.m256i_i32[2] = *(v377 + v522.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v520, v377, 2);
                                                                                                            v522.m256i_i64[2] = 5;
                                                                                                            v522.m256i_i64[0] = (int)(v522.m256i_i32[2] << 24);
                                                                                                            v522.m256i_i64[1] = v520;
                                                                                                            if (v522.m256i_i32[4] >= v520.length) {
                                                                                                                // goto LABEL_404;
                                                                                                            }
                                                                                                            if (v522.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_404;
                                                                                                            }
                                                                                                            v379 = GetPrimitiveArrayCritical(v520, 0);
                                                                                                            v522.m256i_i32[2] = *(v379 + v522.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v520, v379, 2);
                                                                                                            v522.m256i_i64[2] = 6;
                                                                                                            v522.m256i_i64[0] = v522.m256i_u8[8] << 16;
                                                                                                            v522.m256i_i64[1] = v520;
                                                                                                            if (v522.m256i_i32[4] >= v520.length) {
                                                                                                                // goto LABEL_404;
                                                                                                            }
                                                                                                            if (v522.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_404;
                                                                                                            }
                                                                                                            v381 = GetPrimitiveArrayCritical(v520, 0);
                                                                                                            v522.m256i_i32[2] = *(v381 + v522.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v520, v381, 2);
                                                                                                            v522.m256i_i64[2] = 7;
                                                                                                            v522.m256i_i64[0] = (int)(v522.m256i_i16[4] << 8);
                                                                                                            v522.m256i_i64[1] = v520;
                                                                                                            if ((v522.m256i_i32[4] >= v520.length) || (v522.m256i_i32[4] < 0)) {
                                                                                                                // goto LABEL_404;
                                                                                                            }
                                                                                                            v383 = GetPrimitiveArrayCritical(v520, 0);
                                                                                                            v522.m256i_i32[2] = *(v383 + v522.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v520, v383, 2);
                                                                                                            *v522.m256i_i8 = v522.m256i_u8[8] | ((int)v522.m256i_u64[0]);
                                                                                                            *(v522.m256i_u64[1]) = *v522.m256i_i8;
                                                                                                            v522.m256i_i64[0] = v522.m256i_i64[2];
                                                                                                            v522.m256i_i32[2] = 8;
                                                                                                            v522.m256i_i64[1] = new byte[8];
                                                                                                            v547 = v547 + 1;
                                                                                                            if (v522.m256i_i64[1] == 0) {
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
                                                                        // goto LABEL_404;
                                                                    }
                                                                }
                                                                // goto LABEL_504;
                                                            }
                                                        }
                                                    }
                                                }
                                                // goto LABEL_4;
                                            }
                                            v521 = v116;
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.charAt == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (v520 == 0) {
                                                // goto LABEL_504;
                                            }
                                            v520 = v520.charAt(v521);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)v533) == 255) {
                                            } else {
                                                v123 = v533 + 1;
                                            }
                                        }
                                        v526 = v123;
                                        v127 = v247 + 1;
                                        v521 = v127;
                                        v128 = (int)(((int)(v521 >>> 32)) >>> 32);
                                        v522.m256i_i32[2] = v520;
                                        v128 = v520 + v127;
                                        v522.m256i_i64[0] = v128;
                                        if (v520 == 0) {
                                            // goto LABEL_504;
                                        }
                                        v520 = v520.substring(v521);
                                        v92 = v528 + 1;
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
            // label LABEL_504:
            // label LABEL_505:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
