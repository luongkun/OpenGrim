package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CPj
public class CPj {

    public static ExecutorService j; // Ljava/util/concurrent/ExecutorService;
    public static HttpClient Q; // Ljava/net/http/HttpClient;
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long e; // J
    private static long[] f; // [J
    private static ConcurrentMap g; // Ljava/util/concurrent/ConcurrentMap;
    private static Map h; // Ljava/util/Map;
    private static Object[] i; // [Ljava/lang/Object;
    private static String[] k; // [Ljava/lang/String;

    public CPj() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef37af7500  ((Ljava/lang/String;Ljava/time/Duration;)Ljava/net/http/HttpRequest;)
    // lift confidence: medium
    public static HttpRequest F(String arg0, Duration arg1) {
            long v19;

        v19 = HttpRequest.newBuilder();
        if (v19 == 0) {
            // goto LABEL_21;
        }
        v19 = v19.uri(URI.create(arg0));
        if (v19 == 0) {
            // goto LABEL_21;
        }
        v19 = v19.timeout(arg1);
        if (v19 == 0) {
            // label LABEL_21:
            return null;
        }
        v19 = v19.GET();
        if (v19 != 0) {
            v19 = v19.build();
            return null;
        }
        // goto LABEL_21;
    }

    // native EA: 0x46ef37af78b0  ((Ljava/net/http/HttpRequest;Ljava/net/http/HttpResponse$BodyHandler;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public static CompletableFuture S(HttpRequest arg0, HttpResponse.BodyHandler arg1) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v27;
            long v35;
            long v39;
            long v43;
            boolean v45;
            long v47;
            long v48;
            long v54;
            long v55;
            long v59;
            long v62;
            long v66;
            long v71;
            long v72;
            long v77;
            long v80;
            long v88;
            long v96;
            long v102;
            long v105;
            long v107;
            long v113;
            long v120;
            long v122;
            long v132;
            long v141;
            long v142;
            long v147;
            long v152;
            long v160;
            long v167;
            long v174;
            long v177;
            long v183;
            long v185;
            long v186;
            long v188;
            long v195;
            long v197;
            long v203;
            long v205;
            long v210;
            long v213;
            long v215;
            long v221;
            long v224;
            long v227;
            long v228;
            long v234;
            long v235;
            long v239;
            long v241;
            long v242;
            long v244;
            long v251;
            long v253;
            long v257;
            long v262;
            long v264;
            long v268;
            long v270;
            long v276;
            long v278;
            long v280;
            long v285;
            long v286;
            long v288;
            long v290;
            long v297;
            long v302;
            long v311;
            long v313;
            long v319;
            long v320;
            long v326;
            long v328;
            long v330;
            long v337;
            long v345;
            long v357;
            long v359;
            long v365;
            long v369;
            long v379;
            long v380;
            long v381;
            long v382;
            long v384;
            long v385;
            long v386;
            long v388;

        v11 = CPj.a ^ 0x7D16255181A5;
        if (((int)(NativeSupport.raw(86503, v379))) == 0) {
            v77 = Object.lookup();
            v80 = new Class[3];
            v80[0] = MethodHandles.Lookup.class;
            v80[1] = String.class;
            v80[2] = MethodType.class;
            v88 = MethodType.methodType();
            v77.findStatic();
            v96 = new Class[2];
            v102 = GetStaticObjectField(Long.class);
            v96[0] = v102;
            v96[1] = Long.TYPE;
            v105 = MethodType.methodType();
            v107 = new Object[3];
            v107[0] = v77;
            v107[1] = "\u00e5";
            v107[2] = v105;
            v379 = InternalUtil.invokeMethodHandle();
            v379 = InternalUtil.spreadOf();
            v113 = NewGlobalRef(v379);
            v379 = sub_46EF4360ED20(a1, 86503, v113);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v380 = (int)(v23.booleanValue());
        v27 = new CompletableFuture();
        if (v27 == 0) {
            return null;
        }
        if (v27 == 0) {
            // goto LABEL_97;
        }
        super.<init>();
        if (CPj.Q == 0) {
            // goto LABEL_97;
        }
        v381 = CPj.Q.sendAsync(arg0);
        v382 = CPj.a ^ 0x3C8A45A2F425;
        if (((int)(NativeSupport.raw(86504, v379))) == 0) {
            v384 = Object.lookup();
            v120 = env;
            v385 = NativeSupport.raw(a1, Void.class);
            v122 = new Class[2];
            v122[0] = Object.class;
            v122[1] = Object.class;
            v388 = MethodType.methodType();
            v132 = new Class[4];
            v132[0] = Long.TYPE;
            v132[1] = CompletableFuture.class;
            v132[2] = HttpResponse.class;
            v132[3] = Throwable.class;
            v141 = MethodType.methodType();
            v142 = MethodHandleNatives.linkMethodHandleConstant();
            v147 = new Class[2];
            v147[0] = HttpResponse.class;
            v147[1] = Throwable.class;
            v386 = MethodType.methodType();
            return null;
            v152 = new Class[6];
            v152[0] = MethodHandles.Lookup.class;
            v152[1] = String.class;
            v152[2] = MethodType.class;
            v152[3] = MethodType.class;
            v152[4] = MethodHandle.class;
            v152[5] = MethodType.class;
            v160 = MethodType.methodType();
            v384 = v384.findStatic();
            return null;
            v167 = new Class[2];
            v167[0] = Long.TYPE;
            v167[1] = CompletableFuture.class;
            v174 = MethodType.methodType();
            v177 = new Object[6];
            v177[0] = v384;
            v177[1] = "accept";
            v177[2] = v174;
            v177[3] = v388;
            v177[4] = v142;
            v177[5] = v386;
            v379 = InternalUtil.invokeMethodHandle();
            v379 = InternalUtil.spreadOf();
            v183 = NewGlobalRef(v379);
            v379 = sub_46EF4360ED20(a1, 86504, v183);
        }
        v35 = new Object[2];
        v39 = Long.valueOf();
        v35[0] = v39;
        v35[1] = v27;
        v43 = InternalUtil.invokeSpread();
        if (v381 == 0) {
            // label LABEL_97:
            // goto LABEL_98;
        }
        v381 = v381.whenComplete(v43);
        v45 = ((int)v380) == 0;
        if (v45) {
            return null;
        }
        if (((int)(NativeSupport.raw(86505, v379))) != 0) {
            // goto LABEL_44;
        }
        if (Object.class == 0) {
            // goto LABEL_156;
        }
        if (lookup == 0) {
            // goto LABEL_156;
        }
        v185 = Object.lookup();
        // goto LABEL_156;
        v47 = env;
        if (Class.class == 0) {
            // goto LABEL_182;
        }
        v188 = NativeSupport.raw(a1, 3, Class.class, 0);
        v47 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_182;
        }
        NativeSupport.raw(a1, v188, 0, MethodHandles.Lookup.class);
        v47 = env;
        if (String.class == 0) {
            // goto LABEL_182;
        }
        NativeSupport.raw(a1, v188, 1, String.class);
        v47 = env;
        if (MethodType.class == 0) {
            // goto LABEL_182;
        }
        NativeSupport.raw(a1, v188, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_156;
        }
        v195 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_156;
        }
        // goto LABEL_156;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_156;
        }
        v197 = env;
        if (self.findStatic == 0) {
            v186 = NativeSupport.raw(a1);
            // goto LABEL_183;
        }
        NativeSupport.raw(a1, "c");
        v185.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_156;
        }
        if (Boolean.class == 0) {
            // goto LABEL_156;
        }
        v203 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_314;
        }
        v384 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v47 = env;
        if (Class.class == 0) {
            // goto LABEL_182;
        }
        v205 = NativeSupport.raw(a1, 2, Class.class, 0);
        if (Long.class == 0) {
            // label LABEL_156:
            v186 = NativeSupport.exceptionOccurred();
            // goto LABEL_183;
        }
        v203 = env;
        if (Long.TYPE == 0) {
            // label LABEL_314:
            v186 = NativeSupport.raw(a1);
            // label LABEL_183:
            v224 = env;
            if (RuntimeException.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_270;
            }
            if ((NativeSupport.raw(a1, v186, RuntimeException.class)) == 0) {
                if ((v186 instanceof RuntimeException) != 0) {
                    // label LABEL_234:
                    if (((int)(NativeSupport.raw(86507, v379))) == 0) {
                        v288 = Object.lookup();
                        return null;
                        v290 = new Class[3];
                        v290[0] = MethodHandles.Lookup.class;
                        v290[1] = String.class;
                        v290[2] = MethodType.class;
                        v297 = MethodType.methodType();
                        return null;
                        v288.findStatic();
                        return null;
                        v302 = new Class[3];
                        v302[0] = Object.class;
                        v302[1] = Long.TYPE;
                        v302[2] = Long.TYPE;
                        v311 = MethodType.methodType();
                        v313 = new Object[3];
                        v313[0] = v288;
                        v313[1] = "\u00e5";
                        v313[2] = v311;
                        v379 = InternalUtil.invokeMethodHandle();
                        v379 = InternalUtil.spreadOf();
                        v319 = NewGlobalRef(v379);
                        v379 = sub_46EF4360ED20(a1, 86507, v319);
                    }
                    v280 = new Object[3];
                    v280[0] = v186;
                    v285 = Long.valueOf();
                    v280[1] = v285;
                    v286 = Long.valueOf();
                    v280[2] = v286;
                    v326 = InternalUtil.invokeSpread();
                    if (v326 != 0) {
                        v320 = env;
                        // goto LABEL_271;
                    }
                    // label LABEL_98:
                    return null;
                }
                // label LABEL_270:
                v320 = env;
                // label LABEL_271:
                NativeSupport.raw(a1, v186);
                return null;
            }
            if (((int)(NativeSupport.raw(86506, v379))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_205;
                }
                if (lookup == 0) {
                    // goto LABEL_205;
                }
                v241 = Object.lookup();
                // goto LABEL_205;
                v227 = env;
                if (Class.class == 0) {
                    // goto LABEL_231;
                }
                v244 = NativeSupport.raw(a1, 3, Class.class, 0);
                v227 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_231;
                }
                NativeSupport.raw(a1, v244, 0, MethodHandles.Lookup.class);
                v227 = env;
                if (String.class == 0) {
                    // goto LABEL_231;
                }
                NativeSupport.raw(a1, v244, 1, String.class);
                v227 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_231;
                }
                NativeSupport.raw(a1, v244, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_205;
                }
                v251 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_205;
                }
                // goto LABEL_205;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_205;
                }
                v253 = env;
                if (self.findStatic == 0) {
                    v242 = NativeSupport.raw(a1);
                    // goto LABEL_232;
                }
                v369 = NativeSupport.raw(a1, "c");
                v241.findStatic();
                // goto LABEL_205;
                v227 = env;
                if (Class.class == 0) {
                    // goto LABEL_231;
                }
                v257 = NativeSupport.raw(a1, 3, Class.class, 0, v369, v251);
                v227 = env;
                if (Object.class == 0) {
                    // goto LABEL_231;
                }
                NativeSupport.raw(a1, v257, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_205;
                }
                v262 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_315:
                    v242 = NativeSupport.raw(a1);
                    // label LABEL_232:
                    v278 = env;
                    if (RuntimeException.class != 0) {
                        if ((NativeSupport.raw(a1, v242, RuntimeException.class)) != 0) {
                            // goto LABEL_234;
                        }
                    } else {
                        NativeSupport.raw(a1);
                    }
                    // goto LABEL_270;
                }
                v264 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v257[1] = v264;
                v257[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_205;
                }
                v268 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_205;
                }
                v227 = env;
                if (Object.class == 0) {
                    // label LABEL_231:
                    v242 = NativeSupport.raw(a1);
                    // goto LABEL_232;
                }
                v270 = NativeSupport.raw(a1, 3, Object.class, 0, v257);
                v270[0] = v241;
                v270[1] = "\u00e5";
                v270[2] = v268;
                if (InternalUtil.class == 0) {
                    // goto LABEL_205;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_205;
                }
                v379 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_205;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_205;
                }
                v379 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_205;
                }
                v276 = NewGlobalRef(v379);
                v379 = sub_46EF4360ED20(a1, 86506, v276);
            }
            v227 = env;
            v228 = NativeSupport.raw(a1, 3, Object.class, 0);
            v228[0] = v186;
            if (Long.class == 0) {
                // goto LABEL_205;
            }
            if (Long.class == 0) {
                // goto LABEL_205;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_205;
            }
            v234 = Long.valueOf();
            v228[1] = v234;
            if (NativeSupport.hasException()) {
                // goto LABEL_205;
            }
            v235 = Long.valueOf();
            v228[2] = v235;
            if (NativeSupport.hasException()) {
                // goto LABEL_205;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_205;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_205;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_205;
            }
            v239 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_205;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_205;
            }
            if (v239 != 0) {
                Throw();
                // label LABEL_205:
                v242 = NativeSupport.exceptionOccurred();
                // goto LABEL_232;
            }
            v262 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_205;
            // goto LABEL_315;
            // goto LABEL_231;
        }
        v210 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v205[0] = v210;
        v205[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_156;
        }
        v213 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_156;
        }
        v47 = env;
        if (Object.class == 0) {
            // goto LABEL_182;
        }
        v215 = NativeSupport.raw(a1, 3, Object.class, 0, v205, v195);
        v215[0] = v185;
        v215[1] = "\u00e5";
        v215[2] = v213;
        if (InternalUtil.class == 0) {
            // goto LABEL_156;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_156;
        }
        v379 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_156;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_156;
        }
        v379 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_156;
        }
        v221 = NewGlobalRef(v379);
        v379 = sub_46EF4360ED20(a1, 86505, v221);
        // label LABEL_44:
        v47 = env;
        if (Object.class == 0) {
            // label LABEL_182:
            v186 = NativeSupport.raw(a1);
            // goto LABEL_183;
        }
        v48 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_156;
        }
        if (Long.class == 0) {
            // goto LABEL_156;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_156;
        }
        v54 = Long.valueOf();
        v48[0] = v54;
        if (NativeSupport.hasException()) {
            // goto LABEL_156;
        }
        v55 = Long.valueOf();
        v48[1] = v55;
        if (NativeSupport.hasException()) {
            // goto LABEL_156;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_156;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_156;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_156;
        }
        v59 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_156;
        }
        if (Boolean.class == 0) {
            // goto LABEL_156;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_156;
        }
        v381 = (int)(v59.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_156;
        }
        v381 = v381 == 0;
        if (((int)(NativeSupport.raw(86508, v379))) == 0) {
            v328 = Object.lookup();
            return null;
            v330 = new Class[3];
            v330[0] = MethodHandles.Lookup.class;
            v330[1] = String.class;
            v330[2] = MethodType.class;
            v337 = MethodType.methodType();
            return null;
            v328.findStatic();
            v345 = new Class[3];
            v345[0] = Boolean.TYPE;
            v345[1] = Long.TYPE;
            v345[2] = Long.TYPE;
            v357 = MethodType.methodType();
            v359 = new Object[3];
            v359[0] = v328;
            v359[1] = "\u00e5";
            v359[2] = v357;
            v379 = InternalUtil.invokeMethodHandle();
            v379 = InternalUtil.spreadOf();
            v365 = NewGlobalRef(v379);
            v379 = sub_46EF4360ED20(a1, 86508, v365);
        }
        v62 = new Object[3];
        v66 = Boolean.valueOf();
        v62[0] = v66;
        v71 = Long.valueOf();
        v62[1] = v71;
        v72 = Long.valueOf();
        v62[2] = v72;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef37afbaf0  ((Ljava/lang/String;Ljava/time/Duration;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public static CompletableFuture G(String arg0, Duration arg1) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v31;
            long v34;
            long v36;
            long v37;
            long v43;
            long v44;
            long v48;
            long v50;
            long v53;
            long v61;
            long v69;
            long v75;
            long v78;
            long v80;
            long v86;
            long v88;
            long v89;
            long v93;
            long v95;
            long v99;
            long v103;
            long v107;
            long v110;
            long v116;
            long v117;
            long v121;
            long v124;
            long v126;
            long v133;
            long v141;
            long v153;
            long v155;
            long v161;
            long v163;
            long v167;
            long v172;
            long v173;
            long v178;
            long v185;
            long v187;
            long v191;
            long v196;
            long v197;
            long v201;
            long v203;
            long v209;
            long v213;
            long v218;
            long v219;
            long v223;
            long v224;
            long v227;
            long v229;
            long v236;
            long v241;
            long v250;
            long v252;
            long v258;
            long v260;
            long v264;
            long v269;
            long v278;
            long v282;
            long v285;
            long v287;
            long v290;
            long v297;
            long v300;
            long v303;
            long v306;
            long v312;
            long v315;
            long v317;
            long v324;
            long v332;
            long v337;
            long v340;
            long v342;
            long v348;
            long v349;
            long v352;
            long v353;
            long v359;
            long v362;
            long v363;
            long v364;
            long v365;
            long v367;
            long v368;
            long v369;
            long v370;

        v11 = CPj.a ^ 0x5C5421ECE6AE;
        if (((int)(NativeSupport.raw(86509, v362))) == 0) {
            v50 = Object.lookup();
            v53 = new Class[3];
            v53[0] = MethodHandles.Lookup.class;
            v53[1] = String.class;
            v53[2] = MethodType.class;
            v61 = MethodType.methodType();
            v50.findStatic();
            v69 = new Class[2];
            v75 = GetStaticObjectField(Long.class);
            v69[0] = v75;
            v69[1] = Long.TYPE;
            v78 = MethodType.methodType();
            v80 = new Object[3];
            v80[0] = v50;
            v80[1] = "\u00e5";
            v80[2] = v78;
            v362 = InternalUtil.invokeMethodHandle();
            v362 = InternalUtil.spreadOf();
            v86 = NewGlobalRef(v362);
            v362 = sub_46EF4360ED20(a1, 86509, v86);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v363 = (int)(v23.booleanValue());
        v364 = CPj.F(arg0);
        v370 = v363;
        if (HttpResponse.BodyHandlers.class == 0) {
            // goto LABEL_24;
        }
        if (HttpResponse.BodyHandlers.class == 0) {
            // goto LABEL_24;
        }
        if (HttpResponse.BodyHandlers.ofByteArray == 0) {
            // goto LABEL_24;
        }
        v364 = HttpResponse.BodyHandlers.ofByteArray();
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        if (CPj.class == 0) {
            // goto LABEL_24;
        }
        if (CPj.class == 0) {
            // goto LABEL_24;
        }
        v93 = env;
        if (CPj.S == 0) {
            // goto LABEL_307;
        }
        v363 = NativeSupport.raw(a1, CPj.class, CPj.S, v364);
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        v364 = CPj.a ^ 0xBB958797680;
        if (((int)(NativeSupport.raw(86510, v362))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_24;
            }
            if (lookup == 0) {
                // goto LABEL_24;
            }
            v260 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_24;
            }
            if (Object.class == 0) {
                // goto LABEL_24;
            }
            v93 = env;
            if (Class.class == 0) {
                // goto LABEL_307;
            }
            v264 = NativeSupport.raw(a1, 1, Class.class, 0);
            v264[0] = Object.class;
            if (MethodType.class == 0) {
                // goto LABEL_24;
            }
            if (MethodType.methodType == 0) {
                // goto LABEL_24;
            }
            v269 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_24;
            }
            if (CPj.class == 0) {
                // goto LABEL_24;
            }
            if (MethodHandleNatives.class == 0) {
                // goto LABEL_24;
            }
            if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                // goto LABEL_24;
            }
            if (byte[].class == 0) {
                // goto LABEL_24;
            }
            v93 = env;
            if (Class.class == 0) {
                // goto LABEL_307;
            }
            v367 = NativeSupport.raw(a1, 2, Class.class, 0);
            if (Long.class == 0) {
                // goto LABEL_24;
            }
            v107 = env;
            if (Long.TYPE == 0) {
                // label LABEL_308:
                v31 = NativeSupport.raw(a1);
                // label LABEL_25:
                v34 = env;
                if (RuntimeException.class == 0) {
                    // goto LABEL_194;
                }
                if ((NativeSupport.raw(a1, v31, RuntimeException.class)) == 0) {
                    // goto LABEL_195;
                }
                if (((int)(NativeSupport.raw(86512, v362))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_71;
                    }
                    if (lookup == 0) {
                        // goto LABEL_71;
                    }
                    v88 = Object.lookup();
                    // goto LABEL_71;
                    v36 = env;
                    if (Class.class == 0) {
                        // goto LABEL_179;
                    }
                    v178 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v36 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_179;
                    }
                    NativeSupport.raw(a1, v178, 0, MethodHandles.Lookup.class);
                    v36 = env;
                    if (String.class == 0) {
                        // goto LABEL_179;
                    }
                    NativeSupport.raw(a1, v178, 1, String.class);
                    v36 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_179;
                    }
                    NativeSupport.raw(a1, v178, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_71;
                    }
                    v185 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_71;
                    }
                    // goto LABEL_71;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_71;
                    }
                    v187 = env;
                    if (self.findStatic == 0) {
                        v89 = NativeSupport.raw(a1);
                        // goto LABEL_180;
                    }
                    v349 = NativeSupport.raw(a1, "c");
                    v88.findStatic();
                    // goto LABEL_71;
                    v36 = env;
                    if (Class.class == 0) {
                        // goto LABEL_179;
                    }
                    v191 = NativeSupport.raw(a1, 3, Class.class, 0, v349, v185);
                    v36 = env;
                    if (Object.class == 0) {
                        // goto LABEL_179;
                    }
                    NativeSupport.raw(a1, v191, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_71;
                    }
                    v196 = env;
                    if (Long.TYPE == 0) {
                        // label LABEL_249:
                        v89 = NativeSupport.raw(a1);
                        // label LABEL_180:
                        v34 = env;
                        if ((NativeSupport.raw(a1, v89, RuntimeException.class)) != 0) {
                            if (((int)(NativeSupport.raw(86513, v362))) == 0) {
                                v227 = Object.lookup();
                                return null;
                                v229 = new Class[3];
                                v229[0] = MethodHandles.Lookup.class;
                                v229[1] = String.class;
                                v229[2] = MethodType.class;
                                v236 = MethodType.methodType();
                                return null;
                                v227.findStatic();
                                return null;
                                v241 = new Class[3];
                                v241[0] = Object.class;
                                v241[1] = Long.TYPE;
                                v241[2] = Long.TYPE;
                                v250 = MethodType.methodType();
                                v252 = new Object[3];
                                v252[0] = v227;
                                v252[1] = "\u00e5";
                                v252[2] = v250;
                                v362 = InternalUtil.invokeMethodHandle();
                                v362 = InternalUtil.spreadOf();
                                v258 = NewGlobalRef(v362);
                                v362 = sub_46EF4360ED20(a1, 86513, v258);
                            }
                            v213 = new Object[3];
                            v213[0] = v89;
                            v218 = Long.valueOf();
                            v213[1] = v218;
                            v219 = Long.valueOf();
                            v213[2] = v219;
                            v223 = InternalUtil.invokeSpread();
                            if (v223 == 0) {
                                return null;
                            }
                            v224 = env;
                            // label LABEL_196:
                            NativeSupport.raw(a1);
                            return null;
                        }
                        // label LABEL_195:
                        v224 = env;
                        // goto LABEL_196;
                        // label LABEL_194:
                        NativeSupport.raw(a1);
                        // goto LABEL_195;
                    }
                    v197 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v191[1] = v197;
                    v191[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_71;
                    }
                    v201 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_71;
                    }
                    v36 = env;
                    if (Object.class == 0) {
                        // label LABEL_179:
                        v89 = NativeSupport.raw(a1);
                        // goto LABEL_180;
                    }
                    v203 = NativeSupport.raw(a1, 3, Object.class, 0, v191);
                    v203[0] = v88;
                    v203[1] = "\u00e5";
                    v203[2] = v201;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_71;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_71;
                    }
                    v362 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_71;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_71;
                    }
                    v362 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_71;
                    }
                    v209 = NewGlobalRef(v362);
                    v362 = sub_46EF4360ED20(a1, 86512, v209);
                }
                v36 = env;
                v37 = NativeSupport.raw(a1, 3, Object.class, 0);
                v37[0] = v223;
                if (Long.class == 0) {
                    // goto LABEL_71;
                }
                if (Long.class == 0) {
                    // goto LABEL_71;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_71;
                }
                v43 = Long.valueOf();
                v37[1] = v43;
                if (NativeSupport.hasException()) {
                    // goto LABEL_71;
                }
                v44 = Long.valueOf();
                v37[2] = v44;
                if (NativeSupport.hasException()) {
                    // goto LABEL_71;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_71;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_71;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_71;
                }
                v48 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_71;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_71;
                }
                if (v48 != 0) {
                    Throw();
                    // label LABEL_71:
                    v89 = NativeSupport.exceptionOccurred();
                    // goto LABEL_180;
                }
                v196 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_71;
                // goto LABEL_249;
                // goto LABEL_179;
            }
            v278 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v367[0] = v278;
            v93 = env;
            if (HttpResponse.class == 0) {
                // goto LABEL_307;
            }
            NativeSupport.raw(a1, v367, 1, HttpResponse.class);
            if (MethodType.class == 0) {
                // goto LABEL_24;
            }
            v352 = (int)(((int)(v367 >>> 32)) >>> 32);
            v368 = MethodType.methodType();
            v282 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_243;
            }
            v359 = NativeSupport.raw(a1, "lambda$fetchBytes$0");
            v352 = 6;
            v285 = MethodHandleNatives.linkMethodHandleConstant();
            if (NativeSupport.hasException()) {
                // goto LABEL_24;
            }
            v93 = env;
            if (Class.class == 0) {
                // goto LABEL_307;
            }
            v287 = NativeSupport.raw(a1, 1, Class.class, 0, v352, CPj.class, v359, v368);
            v287[0] = HttpResponse.class;
            if (MethodType.class == 0) {
                // goto LABEL_24;
            }
            v369 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_24;
            }
            if (CallSite.class == 0) {
                // goto LABEL_24;
            }
            v93 = env;
            if (Class.class == 0) {
                // goto LABEL_307;
            }
            v290 = NativeSupport.raw(a1, 6, Class.class, 0, v287);
            v93 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_307;
            }
            NativeSupport.raw(a1, v290, 0, MethodHandles.Lookup.class);
            v93 = env;
            if (String.class == 0) {
                // goto LABEL_307;
            }
            NativeSupport.raw(a1, v290, 1, String.class);
            v93 = env;
            if (MethodType.class == 0) {
                // goto LABEL_307;
            }
            NativeSupport.raw(a1, v290, 2, MethodType.class);
            v290[3] = MethodType.class;
            v93 = env;
            if (MethodHandle.class == 0) {
                // goto LABEL_307;
            }
            NativeSupport.raw(a1, v290, 4, MethodHandle.class);
            v93 = env;
            if (MethodType.class == 0) {
                // goto LABEL_307;
            }
            NativeSupport.raw(a1, v290, 5, MethodType.class);
            v297 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_24;
            }
            if (LambdaMetafactory.class == 0) {
                // goto LABEL_24;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_24;
            }
            v282 = env;
            if (self.findStatic == 0) {
                // label LABEL_243:
                v31 = NativeSupport.raw(a1);
                // goto LABEL_25;
            }
            v353 = NativeSupport.raw(a1, "metafactory");
            v260.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_24;
            }
            if (Function.class == 0) {
                // goto LABEL_24;
            }
            v93 = env;
            if (Class.class == 0) {
                // goto LABEL_307;
            }
            v300 = NativeSupport.raw(a1, 1, Class.class, 0, v353, v297);
            v300[0] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_24;
            }
            v303 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_24;
            }
            v93 = env;
            if (Object.class == 0) {
                // goto LABEL_307;
            }
            v306 = NativeSupport.raw(a1, 6, Object.class, 0, v300);
            v306[0] = v260;
            v306[1] = "apply";
            v306[2] = v303;
            v306[3] = v269;
            v306[4] = v285;
            v306[5] = v369;
            if (InternalUtil.class == 0) {
                // goto LABEL_24;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_24;
            }
            v362 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_24;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_24;
            }
            v362 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_24;
            }
            v312 = NewGlobalRef(v362);
            v362 = sub_46EF4360ED20(a1, 86510, v312);
        }
        v93 = env;
        if (Object.class == 0) {
            // label LABEL_307:
            v31 = NativeSupport.raw(a1);
            // goto LABEL_25;
        }
        v95 = NativeSupport.raw(a1, 1, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_24;
        }
        if (Long.class == 0) {
            // goto LABEL_24;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_24;
        }
        v99 = Long.valueOf();
        v95[0] = v99;
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_24;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_24;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_24;
        }
        v103 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        if (CPj.class == 0) {
            // goto LABEL_24;
        }
        if (CPj.class == 0) {
            // goto LABEL_24;
        }
        v107 = env;
        if (CPj.j == 0) {
            // goto LABEL_308;
        }
        v365 = NativeSupport.raw(a1, CPj.class, CPj.j);
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        if (CompletableFuture.class == 0) {
            // goto LABEL_24;
        }
        if (self.thenApplyAsync == 0) {
            // goto LABEL_24;
        }
        if (v48 == 0) {
            v107 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_24;
            // goto LABEL_308;
        }
        v363 = v48.thenApplyAsync(v103);
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        if (((int)(NativeSupport.raw(86511, v362))) != 0) {
            // goto LABEL_96;
        }
        if (Object.class == 0) {
            // goto LABEL_24;
        }
        if (lookup == 0) {
            // goto LABEL_24;
        }
        v315 = Object.lookup();
        // goto LABEL_24;
        v93 = env;
        if (Class.class == 0) {
            // goto LABEL_307;
        }
        v317 = NativeSupport.raw(a1, 3, Class.class, 0);
        v93 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_307;
        }
        NativeSupport.raw(a1, v317, 0, MethodHandles.Lookup.class);
        v93 = env;
        if (String.class == 0) {
            // goto LABEL_307;
        }
        NativeSupport.raw(a1, v317, 1, String.class);
        v93 = env;
        if (MethodType.class == 0) {
            // goto LABEL_307;
        }
        NativeSupport.raw(a1, v317, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_24;
        }
        v324 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        // goto LABEL_24;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_24;
        }
        v282 = env;
        if (self.findStatic == 0) {
            // goto LABEL_243;
        }
        NativeSupport.raw(a1, "c");
        v369 = v315.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        if (Boolean.class == 0) {
            // goto LABEL_24;
        }
        v107 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_308;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v93 = env;
        if (Class.class == 0) {
            // goto LABEL_307;
        }
        v332 = NativeSupport.raw(a1, 2, Class.class, 0);
        if (Long.class == 0) {
            // label LABEL_24:
            v31 = NativeSupport.exceptionOccurred();
            // goto LABEL_25;
        }
        v107 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_308;
        }
        v337 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v332[0] = v337;
        v332[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_24;
        }
        v340 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        v93 = env;
        if (Object.class == 0) {
            // goto LABEL_307;
        }
        v342 = NativeSupport.raw(a1, 3, Object.class, 0, v332, v324);
        v342[0] = v315;
        v342[1] = "\u00e5";
        v342[2] = v340;
        if (InternalUtil.class == 0) {
            // goto LABEL_24;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_24;
        }
        v362 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_24;
        }
        v362 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        v348 = NewGlobalRef(v362);
        v362 = sub_46EF4360ED20(a1, 86511, v348);
        // label LABEL_96:
        v93 = env;
        if (Object.class == 0) {
            // goto LABEL_307;
        }
        v110 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_24;
        }
        if (Long.class == 0) {
            // goto LABEL_24;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_24;
        }
        v116 = Long.valueOf();
        v110[0] = v116;
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        v117 = Long.valueOf();
        v110[1] = v117;
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_24;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_24;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_24;
        }
        v121 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        if (Boolean.class == 0) {
            // goto LABEL_24;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_24;
        }
        v364 = (int)(v121.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        if (((int)v364) != 0) {
            return null;
        }
        v364 = v191 == 0;
        if (((int)(NativeSupport.raw(86514, v362))) == 0) {
            v124 = Object.lookup();
            return null;
            v126 = new Class[3];
            v126[0] = MethodHandles.Lookup.class;
            v126[1] = String.class;
            v126[2] = MethodType.class;
            v133 = MethodType.methodType();
            return null;
            v124.findStatic();
            v141 = new Class[3];
            v141[0] = Boolean.TYPE;
            v141[1] = Long.TYPE;
            v141[2] = Long.TYPE;
            v153 = MethodType.methodType();
            v155 = new Object[3];
            v155[0] = v124;
            v155[1] = "\u00e5";
            v155[2] = v153;
            v362 = InternalUtil.invokeMethodHandle();
            v362 = InternalUtil.spreadOf();
            v161 = NewGlobalRef(v362);
            v362 = sub_46EF4360ED20(a1, 86514, v161);
        }
        v163 = new Object[3];
        v167 = Boolean.valueOf();
        v163[0] = v167;
        v172 = Long.valueOf();
        v163[1] = v172;
        v173 = Long.valueOf();
        v163[2] = v173;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef37affbb0  ((Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    public static CompletableFuture Z(String arg0) {
            long v9;
            long v10;
            long v12;
            long v16;
            long v20;
            long v24;
            long v33;
            long v37;
            long v41;
            long v45;
            long v49;
            long v55;
            long v57;
            long v59;
            long v66;
            long v74;
            long v84;
            long v86;
            long v92;
            long v94;
            long v98;
            long v107;
            long v112;
            long v120;
            long v121;
            long v124;
            long v126;
            long v127;
            long v129;
            long v132;
            long v140;
            long v146;
            long v157;
            long v161;
            long v167;
            long v170;
            long v174;
            long v189;
            long v191;
            long v193;
            long v196;
            long v204;
            long v208;
            long v213;
            long v217;
            long v219;
            long v222;
            long v224;
            long v230;
            long v231;
            long v232;
            long v233;
            long v234;
            long v237;
            long v238;
            long v239;
            long v240;

        v9 = CPj.a ^ 0x3F369B1C851A;
        v10 = CPj.a ^ 0x5D7EB9F6783D;
        v238 = (int)(((CPj.a ^ 0x5D7EB9F6783D) >> 32) >>> 32);
        v238 = 21902;
        v239 = CPj.a ^ 0x6237C6665510022C;
        if (((int)(NativeSupport.raw(86515, v230))) == 0) {
            v57 = Object.lookup();
            return null;
            v59 = new Class[3];
            v59[0] = MethodHandles.Lookup.class;
            v59[1] = String.class;
            v59[2] = MethodType.class;
            v66 = MethodType.methodType();
            v57.findStatic();
            v74 = new Class[2];
            v74[0] = Integer.TYPE;
            v74[1] = Long.TYPE;
            v84 = MethodType.methodType();
            v86 = new Object[3];
            v86[0] = v57;
            v86[1] = "r";
            v86[2] = v84;
            v230 = InternalUtil.invokeMethodHandle();
            v230 = InternalUtil.spreadOf();
            v92 = NewGlobalRef(v230);
            v230 = sub_46EF4360ED20(a1, 86515, v92);
        }
        v12 = new Object[2];
        v16 = Integer.valueOf();
        v12[0] = v16;
        v20 = Long.valueOf();
        v12[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v238 = v24.longValue();
        v238 = Duration.ofSeconds(v238);
        v237 = CPj.G(arg0);
        v238 = HIWORD(CPj.a);
        v239 = v10 >> 16;
        v240 = (int)v10;
        if (((int)(NativeSupport.raw(86516, v230))) == 0) {
            v94 = Object.lookup();
            v98 = new Class[1];
            v98[0] = Object.class;
            v234 = MethodType.methodType();
            v107 = new Class[4];
            v112 = env;
            NativeSupport.raw(a1, v107, 0, Character.TYPE);
            v107[1] = Integer.TYPE;
            v120 = env;
            v121 = NativeSupport.raw(a1, Character.class);
            v107[2] = v121;
            v124 = env;
            NativeSupport.raw(a1, v107, 3);
            v219 = (int)(((int)(v107 >>> 32)) >>> 32);
            v126 = MethodType.methodType();
            v219 = 6;
            v127 = MethodHandleNatives.linkMethodHandleConstant();
            v129 = new Class[1];
            v129[0] = byte[].class;
            v233 = MethodType.methodType();
            return null;
            v132 = new Class[6];
            v132[0] = MethodHandles.Lookup.class;
            v132[1] = String.class;
            v132[2] = MethodType.class;
            v132[3] = MethodType.class;
            v132[4] = MethodHandle.class;
            v132[5] = MethodType.class;
            v140 = MethodType.methodType();
            return null;
            v231 = v94.findStatic();
            return null;
            v146 = new Class[3];
            v146[0] = Character.TYPE;
            v146[1] = Integer.TYPE;
            v146[2] = Character.TYPE;
            v157 = MethodType.methodType();
            v161 = new Object[6];
            v161[0] = v94;
            v161[1] = "apply";
            v161[2] = v157;
            v161[3] = v234;
            v161[4] = v127;
            v161[5] = v233;
            v230 = InternalUtil.invokeMethodHandle();
            v230 = InternalUtil.spreadOf();
            v167 = NewGlobalRef(v230);
            v230 = sub_46EF4360ED20(a1, 86516, v167);
        }
        v33 = new Object[3];
        v37 = Character.valueOf();
        v33[0] = v37;
        v41 = Integer.valueOf();
        v33[1] = v41;
        v45 = Character.valueOf();
        v33[2] = v45;
        v49 = InternalUtil.invokeSpread();
        if (v237 == 0) {
            // goto LABEL_133;
        }
        v237 = v237.thenCompose(v49);
        if (((int)(NativeSupport.raw(86517, v230))) == 0) {
            v170 = Object.lookup();
            v174 = new Class[1];
            v174[0] = Object.class;
            v234 = MethodType.methodType();
            v231 = new Class[1];
            v189 = env;
            NativeSupport.raw(a1, v231, 0);
            v222 = (int)(((int)(v231 >>> 32)) >>> 32);
            v191 = MethodType.methodType();
            v222 = 6;
            v233 = MethodHandleNatives.linkMethodHandleConstant();
            v193 = new Class[1];
            v193[0] = Throwable.class;
            v231 = MethodType.methodType();
            return null;
            v196 = new Class[6];
            v196[0] = MethodHandles.Lookup.class;
            v196[1] = String.class;
            v196[2] = MethodType.class;
            v196[3] = MethodType.class;
            v196[4] = MethodHandle.class;
            v196[5] = MethodType.class;
            v204 = MethodType.methodType();
            return null;
            v232 = v170.findStatic();
            return null;
            v224 = new Class[0];
            v208 = MethodType.methodType();
            v213 = new Object[6];
            v213[0] = v170;
            v213[1] = "apply";
            v213[2] = v208;
            v213[3] = v234;
            v213[4] = v233;
            v213[5] = v231;
            v230 = InternalUtil.invokeMethodHandle();
            v230 = InternalUtil.spreadOf();
            v217 = NewGlobalRef(v230);
            v230 = sub_46EF4360ED20(a1, 86517, v217);
        }
        new Object[0];
        v55 = InternalUtil.invokeSpread();
        if (v237 != 0) {
            v237 = v237.exceptionally(v55);
            return null;
        }
        // label LABEL_133:
    }

    // native EA: 0x46ef37b023c0  ((Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    public static CompletableFuture S(String arg0) {
            long v9;
            long v10;
            long v12;
            long v16;
            long v20;
            long v24;
            long v33;
            long v37;
            long v41;
            long v47;
            long v49;
            long v51;
            long v58;
            long v66;
            long v76;
            long v78;
            long v84;
            long v86;
            long v90;
            long v105;
            long v106;
            long v109;
            long v111;
            long v112;
            long v114;
            long v117;
            long v125;
            long v131;
            long v134;
            long v137;
            long v143;
            long v146;
            long v150;
            long v165;
            long v167;
            long v168;
            long v170;
            long v173;
            long v176;
            long v184;
            long v190;
            long v194;
            long v198;
            long v200;
            long v203;
            long v205;
            long v211;
            long v212;
            long v213;
            long v215;
            long v217;

        v9 = CPj.a ^ 0x5D86A695A83D;
        v10 = CPj.a ^ 0x204D7BC96B8;
        if (((int)(NativeSupport.raw(86518, v211))) == 0) {
            v49 = Object.lookup();
            return null;
            v51 = new Class[3];
            v51[0] = MethodHandles.Lookup.class;
            v51[1] = String.class;
            v51[2] = MethodType.class;
            v58 = MethodType.methodType();
            v49.findStatic();
            v66 = new Class[2];
            v66[0] = Integer.TYPE;
            v66[1] = Long.TYPE;
            v76 = MethodType.methodType();
            v78 = new Object[3];
            v78[0] = v49;
            v78[1] = "r";
            v78[2] = v76;
            v211 = InternalUtil.invokeMethodHandle();
            v211 = InternalUtil.spreadOf();
            v84 = NewGlobalRef(v211);
            v211 = sub_46EF4360ED20(a1, 86518, v84);
        }
        v12 = new Object[2];
        v16 = Integer.valueOf();
        v12[0] = v16;
        v20 = Long.valueOf();
        v12[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v217 = CPj.G(arg0);
        if (((int)(NativeSupport.raw(86519, v211))) == 0) {
            v86 = Object.lookup();
            v90 = new Class[1];
            v90[0] = Object.class;
            v215 = MethodType.methodType();
            v213 = new Class[2];
            v105 = env;
            v106 = NativeSupport.raw(a1, Long.class);
            v213[0] = v106;
            v109 = env;
            NativeSupport.raw(a1, v213, 1);
            v200 = (int)(((int)(v213 >>> 32)) >>> 32);
            v111 = MethodType.methodType();
            v200 = 6;
            v112 = MethodHandleNatives.linkMethodHandleConstant();
            v114 = new Class[1];
            v114[0] = byte[].class;
            v213 = MethodType.methodType();
            return null;
            v117 = new Class[6];
            v117[0] = MethodHandles.Lookup.class;
            v117[1] = String.class;
            v117[2] = MethodType.class;
            v117[3] = MethodType.class;
            v117[4] = MethodHandle.class;
            v117[5] = MethodType.class;
            v125 = MethodType.methodType();
            return null;
            v86.findStatic();
            return null;
            v131 = new Class[1];
            v131[0] = Long.TYPE;
            v134 = MethodType.methodType();
            v137 = new Object[6];
            v137[0] = v86;
            v137[1] = "apply";
            v137[2] = v134;
            v137[3] = v215;
            v137[4] = v112;
            v137[5] = v213;
            v211 = InternalUtil.invokeMethodHandle();
            v211 = InternalUtil.spreadOf();
            v143 = NewGlobalRef(v211);
            v211 = sub_46EF4360ED20(a1, 86519, v143);
        }
        v33 = new Object[1];
        v37 = Long.valueOf();
        v33[0] = v37;
        v41 = InternalUtil.invokeSpread();
        if (v217 == 0) {
            // goto LABEL_119;
        }
        v217 = v217.thenApply(v41);
        if (((int)(NativeSupport.raw(86520, v211))) == 0) {
            v146 = Object.lookup();
            v150 = new Class[1];
            v150[0] = Object.class;
            v215 = MethodType.methodType();
            v212 = new Class[1];
            v165 = env;
            NativeSupport.raw(a1, v212, 0);
            v203 = (int)(((int)(v212 >>> 32)) >>> 32);
            v167 = MethodType.methodType();
            v203 = 6;
            v168 = MethodHandleNatives.linkMethodHandleConstant();
            v170 = new Class[1];
            v170[0] = Throwable.class;
            v213 = MethodType.methodType();
            v173 = new Class[6];
            v176 = env;
            NativeSupport.raw(a1, v173, 0, MethodHandles.Lookup.class);
            v173[1] = String.class;
            v173[2] = MethodType.class;
            v173[3] = MethodType.class;
            v173[4] = MethodHandle.class;
            v173[5] = MethodType.class;
            v184 = MethodType.methodType();
            v212 = v146.findStatic();
            return null;
            v205 = new Class[0];
            v190 = MethodType.methodType();
            v194 = new Object[6];
            v194[0] = v146;
            v194[1] = "apply";
            v194[2] = v190;
            v194[3] = v215;
            v194[4] = v168;
            v194[5] = v213;
            v211 = InternalUtil.invokeMethodHandle();
            v211 = InternalUtil.spreadOf();
            v198 = NewGlobalRef(v211);
            v211 = sub_46EF4360ED20(a1, 86520, v198);
        }
        new Object[0];
        v47 = InternalUtil.invokeSpread();
        if (v217 != 0) {
            v217 = v217.exceptionally(v47);
            return null;
        }
        // label LABEL_119:
    }

    // native EA: 0x46ef37b04800  (([Ljava/lang/Object;)[B)
    // lift confidence: low
    private static byte[] g(Object[] arg0) {
            byte v12;
            long v19;
            long v21;
            long v26;
            long v27;
            long v31;
            long v38;
            long v42;
            long v43;
            long v45;
            long v47;
            long v54;
            long v62;
            long v68;
            long v71;
            long v73;
            long v79;
            long v81;
            long v84;
            long v87;
            long v88;
            long v94;
            long v95;
            long v99;
            long v101;
            long v102;
            long v104;
            long v106;
            long v108;
            long v109;
            long v113;
            long v117;
            long v121;
            long v126;
            long v133;
            long v135;
            long v139;
            long v144;
            long v146;
            long v150;
            long v152;
            long v158;
            long v160;
            long v161;
            long v167;
            long v173;
            long v174;
            long v178;
            long v179;
            byte v183;
            long v185;
            long v186;
            long v189;
            long v192;
            long v196;
            long v200;
            long v204;
            long v207;
            long v208;
            long v212;
            long v216;
            long v220;
            long v222;
            long v223;
            long v229;
            long v231;
            long v235;
            long v239;
            long v240;
            long v244;
            long v246;
            long v248;
            long v254;
            long v256;
            long v263;
            long v265;
            long v269;
            long v274;
            long v276;
            long v280;
            long v282;
            long v288;
            long v290;
            long v292;
            long v294;
            long v301;
            long v306;
            long v315;
            long v317;
            long v323;
            long v327;
            long v328;
            long v330;
            long v334;
            long v336;
            long v337;
            long v343;
            long v345;
            long v349;
            long v353;
            long v354;
            long v358;
            long v360;
            long v362;
            long v368;
            long v372;
            long v373;
            long v375;
            long v378;
            long v379;
            long v381;
            long v390;
            long v392;
            long v398;
            long v402;
            long v403;
            long v405;
            long v408;
            long v414;
            long v417;
            long v422;
            long v423;
            long v427;
            long v430;
            long v432;
            long v439;
            long v444;
            long v453;
            long v455;
            byte v461;
            long v463;
            long v465;
            long v468;
            long v469;
            long v472;
            long v474;
            long v480;
            long v481;
            long v482;
            long v483;
            long v484;
            long v485;
            long v487;
            long v488;

        v483 = 1;
        if (arg0 == 0) {
            // goto LABEL_417;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_418;
        }
        if ((arg0[1] instanceof HttpResponse) == 0) {
            // label LABEL_49:
            // label LABEL_50:
            // goto LABEL_418;
        }
        v483 = 0;
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v12 = arg0[0] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_50;
        }
        if (arg0[0] == 0) {
            // goto LABEL_417;
        }
        v482 = arg0[0].longValue();
        v19 = CPj.a ^ v482;
        if (((int)(NativeSupport.raw(86521, v480))) == 0) {
            v45 = Object.lookup();
            return null;
            v47 = new Class[3];
            v47[0] = MethodHandles.Lookup.class;
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v54 = MethodType.methodType();
            v45.findStatic();
            v62 = new Class[2];
            v68 = GetStaticObjectField(Long.class);
            v62[0] = v68;
            v62[1] = Long.TYPE;
            v71 = MethodType.methodType();
            v73 = new Object[3];
            v73[0] = v45;
            v73[1] = "\u00e5";
            v73[2] = v71;
            v480 = InternalUtil.invokeMethodHandle();
            v480 = InternalUtil.spreadOf();
            v79 = NewGlobalRef(v480);
            v480 = sub_46EF4360ED20(a1, 86521, v79);
        }
        v21 = new Object[2];
        v26 = Long.valueOf();
        v21[0] = v26;
        v27 = Long.valueOf();
        v21[1] = v27;
        v31 = InternalUtil.invokeSpread();
        v481 = (int)(v31.booleanValue());
        v482 = v481;
        if (v481 == 0) {
            // label LABEL_42:
            if ((arg0[1] instanceof byte[]) != 0) {
                v482 = __PAIR64__((int)(v19 >>> 32), v481);
                if (v19 <= 0x18592DF1A2B6593) {
                    if (v481 == 0) {
                        return null;
                    }
                    if (arg0[1] == 0) {
                        // goto LABEL_107;
                    }
                } else {
                    if (v481 == 0) {
                        return null;
                    }
                    if (arg0[1] == 0) {
                        v42 = env;
                        if (NullPointerException.class != 0) {
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            v43 = NativeSupport.exceptionOccurred();
                        } else {
                            v43 = NativeSupport.raw(a1);
                        }
                        v84 = env;
                        if ((NativeSupport.raw(a1, v43, IOException.class)) != 0) {
                            if (((int)(NativeSupport.raw(86527, v480))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_187;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_187;
                                }
                                v185 = Object.lookup();
                                // goto LABEL_187;
                                v108 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_279;
                                }
                                v256 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v108 = env;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_279;
                                }
                                NativeSupport.raw(a1, v256, 0, MethodHandles.Lookup.class);
                                v108 = env;
                                if (String.class == 0) {
                                    // goto LABEL_279;
                                }
                                NativeSupport.raw(a1, v256, 1, String.class);
                                v108 = env;
                                if (MethodType.class == 0) {
                                    // goto LABEL_279;
                                }
                                NativeSupport.raw(a1, v256, 2, MethodType.class);
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_187;
                                }
                                v263 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_187;
                                }
                                // goto LABEL_187;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_187;
                                }
                                v265 = env;
                                if (self.findStatic == 0) {
                                    v186 = NativeSupport.raw(a1);
                                    // goto LABEL_280;
                                }
                                v469 = NativeSupport.raw(a1, "c");
                                v185.findStatic();
                                // goto LABEL_187;
                                v108 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_279;
                                }
                                v269 = NativeSupport.raw(a1, 3, Class.class, 0, v469, v263, MethodHandles.Lookup.class, v480);
                                v108 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_279;
                                }
                                NativeSupport.raw(a1, v269, 0, Object.class);
                                if (Long.class == 0) {
                                    // goto LABEL_187;
                                }
                                v274 = env;
                                if (Long.TYPE == 0) {
                                    // label LABEL_358:
                                    v186 = NativeSupport.raw(a1);
                                    // label LABEL_280:
                                    v290 = env;
                                    v183 = NativeSupport.raw(a1, v186, IOException.class);
                                    // label LABEL_282:
                                    if (v183 != 0) {
                                        // label LABEL_284:
                                        if (((int)(NativeSupport.raw(86529, v480))) == 0) {
                                            v292 = Object.lookup();
                                            return null;
                                            v294 = new Class[3];
                                            v294[0] = MethodHandles.Lookup.class;
                                            v294[1] = String.class;
                                            v294[2] = MethodType.class;
                                            v301 = MethodType.methodType();
                                            return null;
                                            v292.findStatic();
                                            return null;
                                            v306 = new Class[3];
                                            v306[0] = Object.class;
                                            v306[1] = Long.TYPE;
                                            v306[2] = Long.TYPE;
                                            v315 = MethodType.methodType();
                                            v317 = new Object[3];
                                            v317[0] = v292;
                                            v317[1] = "\u00e5";
                                            v317[2] = v315;
                                            v480 = InternalUtil.invokeMethodHandle();
                                            v480 = InternalUtil.spreadOf();
                                            v323 = NewGlobalRef(v480);
                                            // label LABEL_449:
                                            v480 = sub_46EF4360ED20(a1, 86529, v323);
                                            // goto LABEL_406;
                                        }
                                        // goto LABEL_406;
                                    }
                                    // label LABEL_461:
                                    v330 = env;
                                    // goto LABEL_462;
                                    // label LABEL_460:
                                    NativeSupport.raw(a1);
                                    // goto LABEL_461;
                                }
                                v276 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v269[1] = v276;
                                v269[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_187;
                                }
                                v280 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_187;
                                }
                                v108 = env;
                                if (Object.class == 0) {
                                    // label LABEL_279:
                                    v186 = NativeSupport.raw(a1);
                                    // goto LABEL_280;
                                }
                                v282 = NativeSupport.raw(a1, 3, Object.class, 0, v269);
                                v282[0] = v185;
                                v282[1] = "\u00e5";
                                v282[2] = v280;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_187;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_187;
                                }
                                v480 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_187;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_187;
                                }
                                v480 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_187;
                                }
                                v288 = NewGlobalRef(v480);
                                v480 = sub_46EF4360ED20(a1, 86527, v288);
                            }
                            v108 = env;
                            v167 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v167[0] = v186;
                            if (Long.class == 0) {
                                // goto LABEL_187;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_187;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_187;
                            }
                            v173 = Long.valueOf();
                            v167[1] = v173;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_187;
                            }
                            v174 = Long.valueOf();
                            v167[2] = v174;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_187;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_187;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_187;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_187;
                            }
                            v178 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_187;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_187;
                            }
                            if (v178 != 0) {
                                Throw();
                                // label LABEL_187:
                                v186 = NativeSupport.exceptionOccurred();
                                // goto LABEL_280;
                            }
                            v274 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_187;
                            // goto LABEL_358;
                            // goto LABEL_279;
                        }
                        v179 = env;
                        // label LABEL_183:
                        v183 = NativeSupport.raw(a1, v186, IOException.class);
                        // goto LABEL_282;
                        // goto LABEL_179;
                    }
                }
                v481 = v178.length;
                if (((int)v481) != 0) {
                    return null;
                }
                // label LABEL_107:
                v104 = env;
                v106 = NativeSupport.raw(a1, IOException.class);
                if (v106 == 0) {
                    // goto LABEL_159;
                }
                v483 = 7109;
                v484 = v19 ^ 0x3271C87570148E80;
                if (((int)(NativeSupport.raw(86528, v480))) != 0) {
                    // goto LABEL_110;
                }
                if (Object.class == 0) {
                    // goto LABEL_159;
                }
                if (lookup == 0) {
                    // goto LABEL_159;
                }
                v160 = Object.lookup();
                // goto LABEL_159;
                v222 = env;
                v223 = NativeSupport.raw(a1, 3, Class.class, 0);
                v222 = env;
                NativeSupport.raw(a1, v223, 0, MethodHandles.Lookup.class);
                v222 = env;
                NativeSupport.raw(a1, v223, 1, String.class);
                v222 = env;
                NativeSupport.raw(a1, v223, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_159;
                }
                v229 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_159;
                }
                // goto LABEL_159;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_159;
                }
                v231 = env;
                if (self.findStatic == 0) {
                    v161 = NativeSupport.raw(a1);
                    // goto LABEL_160;
                }
                v468 = NativeSupport.raw(a1, "a");
                v488 = v160.findStatic();
                // goto LABEL_159;
                v222 = env;
                v235 = NativeSupport.raw(a1, 2, Class.class, 0, v468, v229, MethodHandles.Lookup.class, v480);
                if (Integer.class == 0) {
                    // goto LABEL_159;
                }
                v239 = env;
                v240 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v235[0] = v240;
                if (Long.class == 0) {
                    // goto LABEL_159;
                }
                v239 = env;
                v244 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v235[1] = v244;
                v246 = MethodType.methodType();
                v222 = env;
                v248 = NativeSupport.raw(a1, 3, Object.class, 0, v235);
                v248[0] = v160;
                v248[1] = "u";
                v248[2] = v246;
                v480 = InternalUtil.invokeMethodHandle();
                v480 = InternalUtil.spreadOf();
                v254 = NewGlobalRef(v480);
                v480 = sub_46EF4360ED20(a1, 86528, v254);
                // label LABEL_110:
                v108 = env;
                if (Object.class == 0) {
                    // goto LABEL_279;
                }
                v109 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Integer.class == 0) {
                    // goto LABEL_187;
                }
                if (Integer.class == 0) {
                    // goto LABEL_187;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_187;
                }
                v113 = Integer.valueOf();
                v109[0] = v113;
                if (NativeSupport.hasException()) {
                    // goto LABEL_187;
                }
                if (Long.class == 0) {
                    // goto LABEL_187;
                }
                if (Long.class == 0) {
                    // goto LABEL_187;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_187;
                }
                v117 = Long.valueOf();
                v109[1] = v117;
                if (NativeSupport.hasException()) {
                    // goto LABEL_187;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_187;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_187;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_187;
                }
                v121 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_187;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_187;
                }
                if (v106 != 0) {
                    super.<init>(v121);
                    Throw(v106);
                } else {
                    v372 = env;
                    if (NullPointerException.class == 0) {
                        v373 = NativeSupport.raw(a1);
                        // label LABEL_363:
                        v179 = env;
                        // goto LABEL_183;
                        // label LABEL_181:
                        NativeSupport.raw(a1);
                        // goto LABEL_461;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                v373 = NativeSupport.exceptionOccurred();
                // goto LABEL_363;
                // goto LABEL_357;
                // goto LABEL_159;
                // goto LABEL_253;
                // label LABEL_159:
                v161 = NativeSupport.exceptionOccurred();
                // goto LABEL_160;
                v161 = NativeSupport.raw(a1);
                // label LABEL_160:
                if ((v161 instanceof IOException) != 0) {
                    // goto LABEL_284;
                }
                // label LABEL_318:
                v330 = env;
                // label LABEL_462:
                NativeSupport.raw(a1, v161);
                return null;
                // label LABEL_253:
                v161 = NativeSupport.raw(a1);
                // goto LABEL_160;
                // label LABEL_225:
                v220 = NativeSupport.raw(a1);
                // label LABEL_226:
                // goto LABEL_180;
            }
            // goto LABEL_49;
        }
        if (HttpResponse.class == 0) {
            // goto LABEL_81;
        }
        if (self.statusCode == 0) {
            // goto LABEL_81;
        }
        if (v161 == 0) {
            v38 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_81;
            // label LABEL_130:
            v81 = NativeSupport.raw(a1);
            // label LABEL_82:
            v84 = env;
            if (IOException.class == 0) {
                // label LABEL_179:
                NativeSupport.raw(a1);
                // label LABEL_180:
                v179 = env;
                // goto LABEL_181;
            }
            if ((NativeSupport.raw(a1, v81, IOException.class)) == 0) {
                if ((v81 instanceof IOException) == 0) {
                    // goto LABEL_461;
                }
                // goto LABEL_404;
            }
            if (((int)(NativeSupport.raw(86522, v480))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_103;
                }
                if (lookup == 0) {
                    // goto LABEL_103;
                }
                v101 = Object.lookup();
                // goto LABEL_103;
                v87 = env;
                if (Class.class == 0) {
                    // goto LABEL_401;
                }
                v126 = NativeSupport.raw(a1, 3, Class.class, 0);
                v87 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_401;
                }
                NativeSupport.raw(a1, v126, 0, MethodHandles.Lookup.class);
                v87 = env;
                if (String.class == 0) {
                    // goto LABEL_401;
                }
                NativeSupport.raw(a1, v126, 1, String.class);
                v87 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_401;
                }
                NativeSupport.raw(a1, v126, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_103;
                }
                v133 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_103;
                }
                // goto LABEL_103;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_103;
                }
                v135 = env;
                if (self.findStatic == 0) {
                    // label LABEL_370:
                    v102 = NativeSupport.raw(a1);
                    // goto LABEL_402;
                }
                v465 = NativeSupport.raw(a1, "c");
                v101.findStatic();
                // goto LABEL_103;
                v87 = env;
                if (Class.class == 0) {
                    // goto LABEL_401;
                }
                v139 = NativeSupport.raw(a1, 3, Class.class, 0, v465, v133, MethodHandles.Lookup.class, v480);
                v87 = env;
                if (Object.class == 0) {
                    // goto LABEL_401;
                }
                NativeSupport.raw(a1, v139, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_103;
                }
                v144 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_351;
                }
                v146 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v139[1] = v146;
                v139[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_103;
                }
                v150 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_103;
                }
                v87 = env;
                if (Object.class == 0) {
                    // goto LABEL_401;
                }
                v152 = NativeSupport.raw(a1, 3, Object.class, 0, v139);
                v152[0] = v101;
                v152[1] = "\u00e5";
                v152[2] = v150;
                // label LABEL_103:
                v102 = NativeSupport.exceptionOccurred();
                // label LABEL_402:
                v290 = env;
                if (IOException.class == 0) {
                    // goto LABEL_460;
                }
                if ((NativeSupport.raw(a1, v102, IOException.class)) == 0) {
                    // goto LABEL_461;
                }
                // goto LABEL_404;
                v158 = NewGlobalRef(v480);
                v480 = sub_46EF4360ED20(a1, 86522, v158);
            }
            v87 = env;
            if (Object.class == 0) {
                // goto LABEL_401;
            }
            v88 = NativeSupport.raw(a1, 3, Object.class, 0);
            v88[0] = v81;
            v94 = Long.valueOf();
            v88[1] = v94;
            v95 = Long.valueOf();
            v88[2] = v95;
            v99 = InternalUtil.invokeSpread();
            if (v99 != 0) {
                Throw();
                // goto LABEL_103;
            }
            v144 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_103;
            // label LABEL_351:
            v102 = NativeSupport.raw(a1);
            // goto LABEL_402;
            // goto LABEL_103;
        }
        v481 = v99.statusCode();
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        if (CPj.class == 0) {
            // goto LABEL_81;
        }
        if (CPj.class == 0) {
            // goto LABEL_81;
        }
        v38 = env;
        if (CPj.e == 0) {
            // goto LABEL_130;
        }
        v482 = NativeSupport.raw(a1, CPj.class, CPj.e);
        if (NativeSupport.hasException()) {
            // label LABEL_81:
            v81 = NativeSupport.exceptionOccurred();
            // goto LABEL_82;
        }
        if (((int)v481) == ((int)v482)) {
            if (arg0[1] != 0) {
                v481 = arg0[1].body();
                // goto LABEL_42;
            }
            // label LABEL_417:
            // label LABEL_418:
            return null;
        }
        v104 = env;
        if (IOException.class == 0) {
            // goto LABEL_225;
        }
        v189 = NativeSupport.raw(a1, IOException.class);
        if (v189 == 0) {
            // goto LABEL_315;
        }
        if (HttpResponse.class == 0) {
            // goto LABEL_315;
        }
        if (self.statusCode == 0) {
            // goto LABEL_315;
        }
        if (arg0[1] == 0) {
            v327 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_315;
            // goto LABEL_348;
        }
        v483 = arg0[1].statusCode();
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        v484 = 16585;
        v485 = v19 ^ 0x7D68430BF6DBD58D;
        if (((int)(NativeSupport.raw(86523, v480))) != 0) {
            // label LABEL_195:
            v87 = env;
            v192 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_103;
            }
            if (Integer.class == 0) {
                // goto LABEL_103;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_103;
            }
            v196 = Integer.valueOf();
            v192[0] = v196;
            if (NativeSupport.hasException()) {
                // goto LABEL_103;
            }
            if (Long.class == 0) {
                // goto LABEL_103;
            }
            if (Long.class == 0) {
                // goto LABEL_103;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_103;
            }
            v200 = Long.valueOf();
            v192[1] = v200;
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
            v204 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_103;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_103;
            }
            if (((int)(NativeSupport.raw(86524, v480))) != 0) {
                // goto LABEL_210;
            }
            if (Object.class == 0) {
                // goto LABEL_103;
            }
            if (lookup == 0) {
                // goto LABEL_103;
            }
            v375 = Object.lookup();
            v135 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_370;
            }
            v487 = NativeSupport.raw(a1, "\u0001\u0001");
            // goto LABEL_103;
            v87 = env;
            v381 = NativeSupport.raw(a1, 5, Class.class, 0);
            v87 = env;
            NativeSupport.raw(a1, v381, 0, MethodHandles.Lookup.class);
            v87 = env;
            NativeSupport.raw(a1, v381, 1, String.class);
            v87 = env;
            NativeSupport.raw(a1, v381, 2, MethodType.class);
            v87 = env;
            NativeSupport.raw(a1, v381, 3, String.class);
            v87 = env;
            NativeSupport.raw(a1, v381, 4, Object[].class);
            v390 = MethodType.methodType();
            // goto LABEL_400;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_400;
            }
            v392 = env;
            if (self.findStatic == 0) {
                v414 = NativeSupport.raw(a1);
                // goto LABEL_456;
            }
            v474 = NativeSupport.raw(a1, "makeConcatWithConstants");
            v375.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_400;
            }
            if (String.class == 0) {
                // goto LABEL_400;
            }
            v207 = env;
            if (Class.class == 0) {
                // goto LABEL_450;
            }
            v398 = NativeSupport.raw(a1, 2, Class.class, 0, v474, v390, MethodHandles.Lookup.class);
            v398[0] = String.class;
            if (Integer.class == 0) {
                // goto LABEL_400;
            }
            v402 = env;
            if (Integer.TYPE == 0) {
                v414 = NativeSupport.raw(a1);
                // goto LABEL_456;
            }
            v403 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v398[1] = v403;
            if (MethodType.class == 0) {
                // goto LABEL_400;
            }
            v405 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_400;
            }
            v207 = env;
            if (Object.class == 0) {
                // goto LABEL_450;
            }
            v408 = NativeSupport.raw(a1, 4, Object.class, 0, v398);
            v408[0] = v375;
            v408[1] = "makeConcatWithConstants";
            v408[2] = v405;
            v408[3] = v487;
            // label LABEL_400:
            v414 = NativeSupport.exceptionOccurred();
            // label LABEL_456:
            v290 = env;
            if (IOException.class == 0) {
                // goto LABEL_460;
            }
            v461 = NativeSupport.raw(a1, v414, IOException.class);
            // label LABEL_458:
            if (v461 == 0) {
                // goto LABEL_461;
            }
            // label LABEL_404:
            // goto LABEL_405;
            v463 = NewGlobalRef(v480);
            v480 = sub_46EF4360ED20(a1, 86524, v463);
            // label LABEL_210:
            v207 = env;
            v208 = NativeSupport.raw(a1, 2, Object.class, 0, v192);
            v208[0] = v204;
            v212 = Integer.valueOf();
            v208[1] = v212;
            v216 = InternalUtil.invokeSpread();
            if (IOException.class == 0) {
                // label LABEL_357:
                v220 = NativeSupport.exceptionOccurred();
                // goto LABEL_226;
            }
            if (v189 != 0) {
                super.<init>(v216);
                Throw(v414);
            } else {
                v378 = env;
                if (NullPointerException.class == 0) {
                    v379 = NativeSupport.raw(a1);
                    // goto LABEL_452;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v379 = NativeSupport.exceptionOccurred();
            // label LABEL_452:
            v179 = env;
            if (IOException.class == 0) {
                // goto LABEL_181;
            }
            v461 = NativeSupport.raw(a1, v379);
            // goto LABEL_458;
            // goto LABEL_400;
            // label LABEL_450:
            v414 = NativeSupport.raw(a1);
            // goto LABEL_456;
            // goto LABEL_103;
            // label LABEL_401:
            v102 = NativeSupport.raw(a1);
            // goto LABEL_402;
        }
        if (Object.class == 0) {
            // goto LABEL_315;
        }
        if (lookup == 0) {
            // goto LABEL_315;
        }
        v334 = Object.lookup();
        // goto LABEL_315;
        v336 = env;
        if (Class.class == 0) {
            // goto LABEL_352;
        }
        v337 = NativeSupport.raw(a1, 3, Class.class, 0);
        v336 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_352;
        }
        NativeSupport.raw(a1, v337, 0, MethodHandles.Lookup.class);
        v336 = env;
        if (String.class == 0) {
            // goto LABEL_352;
        }
        NativeSupport.raw(a1, v337, 1, String.class);
        v336 = env;
        if (MethodType.class == 0) {
            // goto LABEL_352;
        }
        NativeSupport.raw(a1, v337, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_315;
        }
        v343 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        // goto LABEL_315;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_315;
        }
        v345 = env;
        if (self.findStatic == 0) {
            v328 = NativeSupport.raw(a1);
            // goto LABEL_316;
        }
        v472 = NativeSupport.raw(a1, "a");
        v488 = v334.findStatic();
        // goto LABEL_315;
        v336 = env;
        if (Class.class == 0) {
            // goto LABEL_352;
        }
        v349 = NativeSupport.raw(a1, 2, Class.class, 0, v472, v343, MethodHandles.Lookup.class, v480);
        v327 = env;
        v353 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v354 = env;
        NativeSupport.raw(a1, v349, 0, v353);
        if (Long.class == 0) {
            // goto LABEL_315;
        }
        v327 = env;
        v358 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v349[1] = v358;
        v360 = MethodType.methodType();
        v336 = env;
        v362 = NativeSupport.raw(a1, 3, Object.class, 0, v349);
        v362[0] = v334;
        v362[1] = "u";
        v362[2] = v360;
        v480 = InternalUtil.invokeMethodHandle();
        v480 = InternalUtil.spreadOf();
        v368 = NewGlobalRef(v480);
        v480 = sub_46EF4360ED20(a1, 86523, v368);
        // goto LABEL_195;
        // goto LABEL_315;
        // label LABEL_352:
        v328 = NativeSupport.raw(a1);
        // goto LABEL_316;
        // goto LABEL_315;
        // label LABEL_348:
        v328 = NativeSupport.raw(a1);
        // goto LABEL_316;
        // label LABEL_315:
        v328 = NativeSupport.exceptionOccurred();
        // label LABEL_316:
        if ((v328 instanceof IOException) == 0) {
            // goto LABEL_318;
        }
        // label LABEL_405:
        if (((int)(NativeSupport.raw(86525, v480))) == 0) {
            v430 = Object.lookup();
            return null;
            v432 = new Class[3];
            v432[0] = MethodHandles.Lookup.class;
            v432[1] = String.class;
            v432[2] = MethodType.class;
            v439 = MethodType.methodType();
            return null;
            v430.findStatic();
            return null;
            v444 = new Class[3];
            v444[0] = Object.class;
            v444[1] = Long.TYPE;
            v444[2] = Long.TYPE;
            v453 = MethodType.methodType();
            v455 = new Object[3];
            v455[0] = v430;
            v455[1] = "\u00e5";
            v455[2] = v453;
            v480 = InternalUtil.invokeMethodHandle();
            v480 = InternalUtil.spreadOf();
            v323 = NewGlobalRef(v480);
            // goto LABEL_449;
        }
        // label LABEL_406:
        v417 = new Object[3];
        v417[0] = v328;
        v422 = Long.valueOf();
        v417[1] = v422;
        v423 = Long.valueOf();
        v417[2] = v423;
        v427 = InternalUtil.invokeSpread();
        if (v427 != 0) {
            v330 = env;
            // goto LABEL_462;
        }
        // goto LABEL_417;
    }

    // native EA: 0x46ef37b09bb0  ((Ljava/lang/Throwable;)La/yR;)
    // lift confidence: medium
    private static yR lambda$fetchImage$1(Throwable arg0) {
        return null;
    }

    // native EA: 0x46ef37b09bc0  ((J[B)La/yR;)
    // lift confidence: medium
    private static yR lambda$fetchImage$0(long arg0, byte[] arg1) {
            long v10;
            long v15;
            long v16;
            long v20;
            long v23;
            long v28;
            long v29;
            long v33;
            long v35;
            long v40;
            long v41;
            long v45;
            long v48;
            long v54;
            long v55;
            long v60;
            long v63;
            long v71;
            long v75;
            long v81;
            long v84;
            long v86;
            long v92;
            long v94;
            long v96;
            long v99;
            long v104;
            long v110;
            long v113;
            long v121;
            long v123;
            long v127;
            long v129;
            long v131;
            long v134;
            long v139;
            long v145;
            long v151;
            long v154;
            long v156;
            long v160;
            long v163;
            long v166;
            long v171;
            long v174;
            long v177;
            long v186;
            long v188;
            long v192;
            long v203;
            long v204;
            long v205;
            long v206;

        if (((int)(NativeSupport.raw(86530, v203))) == 0) {
            v60 = Object.lookup();
            v63 = new Class[3];
            v63[0] = MethodHandles.Lookup.class;
            v63[1] = String.class;
            v63[2] = MethodType.class;
            v71 = MethodType.methodType();
            v204 = v60.findStatic();
            return null;
            v75 = new Class[2];
            v81 = GetStaticObjectField(Long.class);
            v75[0] = v81;
            v75[1] = Long.TYPE;
            v84 = MethodType.methodType();
            v86 = new Object[3];
            v86[0] = v60;
            v86[1] = "\u00e5";
            v86[2] = v84;
            v203 = InternalUtil.invokeMethodHandle();
            v203 = InternalUtil.spreadOf();
            v92 = NewGlobalRef(v203);
            v203 = sub_46EF4360ED20(a1, 86530, v92);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(86531, v203))) == 0) {
            v94 = Object.lookup();
            return null;
            v96 = new Class[3];
            v99 = env;
            NativeSupport.raw(a1, v96, 0, MethodHandles.Lookup.class);
            v96[1] = String.class;
            v96[2] = MethodType.class;
            v104 = MethodType.methodType();
            v94.findStatic();
            return null;
            v110 = new Class[3];
            v113 = env;
            NativeSupport.raw(a1, v110, 0, Object.class);
            v110[1] = Long.TYPE;
            v110[2] = Long.TYPE;
            v121 = MethodType.methodType();
            v123 = new Object[3];
            v123[0] = v94;
            v123[1] = "\u00dd";
            v123[2] = v121;
            v203 = InternalUtil.invokeMethodHandle();
            v203 = InternalUtil.spreadOf();
            v127 = NewGlobalRef(v203);
            v203 = sub_46EF4360ED20(a1, 86531, v127);
        }
        v23 = new Object[3];
        v23[0] = v20;
        v28 = Long.valueOf();
        v23[1] = v28;
        v29 = Long.valueOf();
        v23[2] = v29;
        v33 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(86532, v203))) == 0) {
            v129 = Object.lookup();
            return null;
            v131 = new Class[3];
            v134 = env;
            NativeSupport.raw(a1, v131, 0, MethodHandles.Lookup.class);
            v131[1] = String.class;
            v131[2] = MethodType.class;
            v139 = MethodType.methodType();
            v204 = v129.findStatic();
            return null;
            v145 = new Class[2];
            v151 = GetStaticObjectField(Long.class);
            v145[0] = v151;
            v145[1] = Long.TYPE;
            v154 = MethodType.methodType();
            v156 = new Object[3];
            v156[0] = v129;
            v156[1] = "\u00ed";
            v156[2] = v154;
            v203 = InternalUtil.invokeMethodHandle();
            v203 = InternalUtil.spreadOf();
            v160 = NewGlobalRef(v203);
            v203 = sub_46EF4360ED20(a1, 86532, v160);
        }
        v35 = new Object[2];
        v40 = Long.valueOf();
        v35[0] = v40;
        v41 = Long.valueOf();
        v35[1] = v41;
        v45 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(86533, v203))) == 0) {
            v205 = Object.lookup();
            return null;
            v163 = new Class[3];
            v166 = env;
            NativeSupport.raw(a1, v163, 0, MethodHandles.Lookup.class);
            v163[1] = String.class;
            v163[2] = MethodType.class;
            v171 = MethodType.methodType();
            return null;
            v206 = v205.findStatic();
            v174 = new Class[5];
            v174[0] = Object.class;
            v174[1] = Object.class;
            v177 = env;
            NativeSupport.raw(a1, v174, 2, Object.class);
            v174[3] = Long.TYPE;
            v174[4] = Long.TYPE;
            v186 = MethodType.methodType();
            v188 = new Object[3];
            v188[0] = v205;
            v188[1] = "\u00dd";
            v188[2] = v186;
            v203 = InternalUtil.invokeMethodHandle();
            v203 = InternalUtil.spreadOf();
            v192 = NewGlobalRef(v203);
            v203 = sub_46EF4360ED20(a1, 86533, v192);
        }
        v48 = new Object[5];
        v48[0] = v33;
        v48[1] = arg1;
        v48[2] = v45;
        v54 = Long.valueOf();
        v48[3] = v54;
        v55 = Long.valueOf();
        v48[4] = v55;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef37b0bdc0  ((Ljava/lang/Throwable;)La/D7;)
    // lift confidence: medium
    private static D7 lambda$fetchGameTexture$1(Throwable arg0) {
        return null;
    }

    // native EA: 0x46ef37b0bdd0  ((CIC[B)Ljava/util/concurrent/CompletionStage;)
    // lift confidence: medium
    private static CompletionStage lambda$fetchGameTexture$0(char arg0, int arg1, char arg2, byte[] arg3) {
            long v11;
            long v16;
            long v17;
            long v21;
            long v24;
            long v29;
            long v30;
            long v34;
            long v37;
            long v42;
            long v43;
            long v48;
            long v51;
            long v59;
            long v63;
            long v69;
            long v72;
            long v74;
            long v80;
            long v82;
            long v84;
            long v90;
            long v95;
            long v98;
            long v106;
            long v108;
            long v112;
            long v114;
            long v116;
            long v122;
            long v127;
            long v130;
            long v136;
            long v140;
            long v142;
            long v146;
            long v155;
            long v157;

        if (((int)(NativeSupport.raw(86534, v155))) == 0) {
            v48 = Object.lookup();
            v51 = new Class[3];
            v51[0] = MethodHandles.Lookup.class;
            v51[1] = String.class;
            v51[2] = MethodType.class;
            v59 = MethodType.methodType();
            v157 = v48.findStatic();
            return null;
            v63 = new Class[2];
            v69 = GetStaticObjectField(Long.class);
            v63[0] = v69;
            v63[1] = Long.TYPE;
            v72 = MethodType.methodType();
            v74 = new Object[3];
            v74[0] = v48;
            v74[1] = "\u00e5";
            v74[2] = v72;
            v155 = InternalUtil.invokeMethodHandle();
            v155 = InternalUtil.spreadOf();
            v80 = NewGlobalRef(v155);
            v155 = sub_46EF4360ED20(a1, 86534, v80);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(86535, v155))) == 0) {
            v82 = Object.lookup();
            return null;
            v84 = new Class[3];
            v84[0] = MethodHandles.Lookup.class;
            v84[1] = String.class;
            v84[2] = MethodType.class;
            v90 = MethodType.methodType();
            return null;
            v82.findStatic();
            return null;
            v95 = new Class[3];
            v98 = env;
            NativeSupport.raw(a1, v95, 0, Object.class);
            v95[1] = Long.TYPE;
            v95[2] = Long.TYPE;
            v106 = MethodType.methodType();
            v108 = new Object[3];
            v108[0] = v82;
            v108[1] = "\u00dd";
            v108[2] = v106;
            v155 = InternalUtil.invokeMethodHandle();
            v155 = InternalUtil.spreadOf();
            v112 = NewGlobalRef(v155);
            v155 = sub_46EF4360ED20(a1, 86535, v112);
        }
        v24 = new Object[3];
        v24[0] = v21;
        v29 = Long.valueOf();
        v24[1] = v29;
        v30 = Long.valueOf();
        v24[2] = v30;
        v34 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(86536, v155))) == 0) {
            v114 = Object.lookup();
            return null;
            v116 = new Class[3];
            v116[0] = MethodHandles.Lookup.class;
            v116[1] = String.class;
            v116[2] = MethodType.class;
            v122 = MethodType.methodType();
            return null;
            v157 = v114.findStatic();
            return null;
            v127 = new Class[4];
            v127[0] = Object.class;
            v130 = env;
            NativeSupport.raw(a1, v127, 1, Object.class);
            v136 = GetStaticObjectField(Long.class);
            v127[2] = v136;
            v127[3] = Long.TYPE;
            v140 = MethodType.methodType();
            v142 = new Object[3];
            v142[0] = v114;
            v142[1] = "\u00dd";
            v142[2] = v140;
            v155 = InternalUtil.invokeMethodHandle();
            v155 = InternalUtil.spreadOf();
            v146 = NewGlobalRef(v155);
            v155 = sub_46EF4360ED20(a1, 86536, v146);
        }
        v37 = new Object[4];
        v37[0] = v34;
        v37[1] = arg3;
        v42 = Long.valueOf();
        v37[2] = v42;
        v43 = Long.valueOf();
        v37[3] = v43;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef37b0d770  ((JLjava/net/http/HttpResponse;)[B)
    // lift confidence: low
    private static byte[] lambda$fetchBytes$0(long arg0, HttpResponse arg1) {
            int v11;
            long v15;
            long v18;
            long v20;
            long v23;
            long v27;
            long v30;
            long v33;
            long v34;

        v33.m256i_i64[0] = CPj.a;
        v33.m256i_i64[2] = 0x7C4A00000002;
        v33.m256i_i64[0] = arg0 ^ 0x7C4A37F04280;
        v33.m256i_i64[1] = arg1;
        if (Object.class == 0) {
            // goto LABEL_16;
        }
        v33.m256i_i64[2] = new Object[v33.m256i_u32[4]];
        if (v33.m256i_i64[2] == 0) {
            // goto LABEL_16;
        }
        v11 = *(v33.m256i_u64[1]);
        v33.m256i_i64[1] = v33.m256i_i64[2];
        v34 = 1;
        v33.m256i_i64[3] = v34;
        *((v11) + 1)[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_16;
        }
        *(v33.m256i_u64[1]) = *v33.m256i_i8;
        v33.m256i_i64[0] = v33.m256i_i64[2];
        *(v33.m256i_u64[2]) = *(v33.m256i_u64[1]);
        v33.m256i_i64[1] = v33.m256i_i64[3];
        if (Long.class == 0) {
            // goto LABEL_16;
        }
        if (Long.class == 0) {
            // goto LABEL_16;
        }
        v15 = env;
        v33.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v33.m256i_u64[2]);
        if (NativeSupport.hasException()) {
            // goto LABEL_16;
        }
        v33.m256i_i32[6] = 0;
        v33.m256i_i64[2] = v33.m256i_i64[3];
        v33.m256i_i64[3] = v33.m256i_i64[2];
        v33.m256i_i64[1][0] = /*value unresolved*/ null;
        // label LABEL_16:
        v20 = NativeSupport.exceptionOccurred();
        // goto LABEL_17;
        v15 = env;
        v33.m256i_i64[0] = NativeSupport.raw(a1, v18, Long.g, v33);
        return null;
        // goto LABEL_16;
        v20 = NativeSupport.raw(a1);
        // label LABEL_17:
        v23 = env;
        if (IOException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_26;
        }
        if ((NativeSupport.raw(a1, v20, IOException.class)) == 0) {
            // label LABEL_26:
            v30 = env;
            // label LABEL_27:
            NativeSupport.raw(a1, v20);
            return null;
        }
        v33.m256i_i64[0] = v20;
        v27 = new RuntimeException();
        v33.m256i_i64[0] = v27;
        if (v27 != 0) {
            v33.m256i_i64[1] = v27;
            v33.m256i_i64[2] = v20;
            if (v33.m256i_i64[1] != 0) {
                super.<init>(v33.m256i_u64[2]);
                v30 = env;
                // goto LABEL_27;
            }
        }
    }

    // native EA: 0x46ef37b0de10  ((JLjava/util/concurrent/CompletableFuture;Ljava/net/http/HttpResponse;Ljava/lang/Throwable;)V)
    // lift confidence: low
    private static void lambda$sendAsyncWithLimit$0(long arg0, CompletableFuture arg1, HttpResponse arg2, Throwable arg3) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            long v30;
            long v32;
            long v39;
            long v47;
            long v53;
            long v56;
            long v58;
            long v64;
            long v66;
            long v67;
            long v70;
            long v73;
            long v74;
            long v80;
            long v81;
            long v85;
            byte v86;
            long v88;
            long v90;
            long v97;
            long v99;
            long v103;
            long v108;
            long v110;
            long v114;
            long v116;
            long v122;
            long v124;
            long v126;
            long v128;
            long v133;
            long v134;
            long v138;
            long v139;
            long v142;
            long v144;
            long v151;
            long v156;
            long v165;
            long v167;
            long v173;
            long v176;
            long v181;
            long v182;

        v12 = CPj.a ^ arg0;
        if (((int)(NativeSupport.raw(86537, v181))) == 0) {
            v30 = Object.lookup();
            return;
            v32 = new Class[3];
            v32[0] = MethodHandles.Lookup.class;
            v32[1] = String.class;
            v32[2] = MethodType.class;
            v39 = MethodType.methodType();
            v30.findStatic();
            v47 = new Class[2];
            v53 = GetStaticObjectField(Long.class);
            v47[0] = v53;
            v47[1] = Long.TYPE;
            v56 = MethodType.methodType();
            v58 = new Object[3];
            v58[0] = v30;
            v58[1] = "\u00e5";
            v58[2] = v56;
            v181 = InternalUtil.invokeMethodHandle();
            v181 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v181);
            v181 = sub_46EF4360ED20(a1, 86537, v64);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v182 = (int)(v24.booleanValue());
        if (arg3 == 0) {
            // goto LABEL_23;
        }
        if (arg1 != 0) {
            v182 = arg1.completeExceptionally(arg3);
            if (v182 != 0) {
                return;
            }
            // label LABEL_23:
            if (CompletableFuture.class == 0) {
                // goto LABEL_106;
            }
            if (self.complete == 0) {
                // goto LABEL_106;
            }
            v182 = arg1.complete(arg2);
            return;
            // goto LABEL_106;
            // label LABEL_104:
            v108 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_106;
            // label LABEL_155:
            v124 = NativeSupport.raw(a1);
            // goto LABEL_107;
        } else {
            v66 = env;
            if (NullPointerException.class == 0) {
                v67 = NativeSupport.raw(a1);
                // label LABEL_58:
                v70 = env;
                if (RuntimeException.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_123;
                }
                if ((NativeSupport.raw(a1, v67, RuntimeException.class)) == 0) {
                    v86 = v67 instanceof RuntimeException;
                    // label LABEL_109:
                    if (v86 != 0) {
                        if (((int)(NativeSupport.raw(86539, v181))) == 0) {
                            v142 = Object.lookup();
                            return;
                            v144 = new Class[3];
                            v144[0] = MethodHandles.Lookup.class;
                            v144[1] = String.class;
                            v144[2] = MethodType.class;
                            v151 = MethodType.methodType();
                            return;
                            v142.findStatic();
                            return;
                            v156 = new Class[3];
                            v156[0] = Object.class;
                            v156[1] = Long.TYPE;
                            v156[2] = Long.TYPE;
                            v165 = MethodType.methodType();
                            v167 = new Object[3];
                            v167[0] = v142;
                            v167[1] = "\u00e5";
                            v167[2] = v165;
                            v181 = InternalUtil.invokeMethodHandle();
                            v181 = InternalUtil.spreadOf();
                            v173 = NewGlobalRef(v181);
                            v181 = sub_46EF4360ED20(a1, 86539, v173);
                        }
                        v128 = new Object[3];
                        v128[0] = v67;
                        v133 = Long.valueOf();
                        v128[1] = v133;
                        v134 = Long.valueOf();
                        v128[2] = v134;
                        v138 = InternalUtil.invokeSpread();
                        if (v138 == 0) {
                            return;
                        }
                        v139 = env;
                        // label LABEL_124:
                        NativeSupport.raw(a1);
                        return;
                    }
                    // label LABEL_123:
                    v139 = env;
                    // goto LABEL_124;
                }
                if (((int)(NativeSupport.raw(86538, v181))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_106;
                    }
                    if (lookup == 0) {
                        // goto LABEL_106;
                    }
                    v88 = Object.lookup();
                    // goto LABEL_106;
                    v73 = env;
                    if (Class.class == 0) {
                        // goto LABEL_153;
                    }
                    v90 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v73 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_153;
                    }
                    NativeSupport.raw(a1, v90, 0, MethodHandles.Lookup.class);
                    v73 = env;
                    if (String.class == 0) {
                        // goto LABEL_153;
                    }
                    NativeSupport.raw(a1, v90, 1, String.class);
                    v73 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_153;
                    }
                    NativeSupport.raw(a1, v90, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_106;
                    }
                    v97 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_106;
                    }
                    // goto LABEL_106;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_106;
                    }
                    v99 = env;
                    if (self.findStatic == 0) {
                        v124 = NativeSupport.raw(a1);
                        // goto LABEL_107;
                    }
                    v176 = NativeSupport.raw(a1, "c");
                    v88.findStatic();
                    // goto LABEL_106;
                    v73 = env;
                    if (Class.class == 0) {
                        // goto LABEL_153;
                    }
                    v103 = NativeSupport.raw(a1, 3, Class.class, 0, v176, v97, MethodHandles.Lookup.class, v181);
                    v73 = env;
                    if (Object.class == 0) {
                        // goto LABEL_153;
                    }
                    NativeSupport.raw(a1, v103, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_106;
                    }
                    v108 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_155;
                    }
                    v110 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v103[1] = v110;
                    v103[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_106;
                    }
                    v114 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_106;
                    }
                    v73 = env;
                    if (Object.class == 0) {
                        // label LABEL_153:
                        v124 = NativeSupport.raw(a1);
                        // goto LABEL_107;
                    }
                    v116 = NativeSupport.raw(a1, 3, Object.class, 0, v103);
                    v116[0] = v88;
                    v116[1] = "\u00e5";
                    v116[2] = v114;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_106;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_106;
                    }
                    v181 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_106;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_106;
                    }
                    v181 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_106;
                    }
                    v122 = NewGlobalRef(v181);
                    v181 = sub_46EF4360ED20(a1, 86538, v122);
                }
                v73 = env;
                v74 = NativeSupport.raw(a1, 3, Object.class, 0);
                v74[0] = v67;
                if (Long.class == 0) {
                    // goto LABEL_106;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_106;
                }
                v80 = Long.valueOf();
                v74[1] = v80;
                if (NativeSupport.hasException()) {
                    // goto LABEL_106;
                }
                v81 = Long.valueOf();
                v74[2] = v81;
                if (NativeSupport.hasException()) {
                    // goto LABEL_106;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_106;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_106;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_106;
                }
                v85 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_106;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_106;
                }
                if (v85 == 0) {
                    // goto LABEL_104;
                }
                Throw();
                // label LABEL_106:
                v124 = NativeSupport.exceptionOccurred();
                // label LABEL_107:
                v126 = env;
                if (RuntimeException.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_123;
                }
                v86 = NativeSupport.raw(a1, v124, RuntimeException.class);
                // goto LABEL_109;
                // goto LABEL_153;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v67 = NativeSupport.exceptionOccurred();
        // goto LABEL_58;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef37b0fc30  ((Ljava/lang/Exception;)Ljava/lang/Exception;)
    // lift confidence: high
    private static Exception a(Exception arg0) {
        return arg0;
    }

    // native EA: 0x46ef37b0fc40  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef37b103d0  ((IJ)Ljava/lang/String;)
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
            Object[] v133 = new Object[3];
            long v136;
            long v139;
            long v140;
            long v141;
            long v142;
            Object[] v157 = new Object[2];
            Object[] v159 = new Object[13];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0xE48;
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
        if (CPj.class == 0) {
            // goto LABEL_186;
        }
        if (CPj.c == 0) {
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
        if (CPj.c == 0) {
            // goto LABEL_183;
        }
        v129 = CPj.c.get(v9);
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
        if (CPj.class == 0) {
            // goto LABEL_23;
        }
        if (CPj.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (CPj.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, CPj.class, CPj.d);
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
        if (((int)(NativeSupport.raw(86540, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 86540, v84);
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
        if (((int)(NativeSupport.raw(86541, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 86541, v108);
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
            // goto LABEL_23;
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
                super.<init>(stack, IvParameterSpec.class);
                if (NativeSupport.hasException()) {
                    // goto LABEL_23;
                }
                if (v129 != 0) {
                    v129[(int)v130] = v77;
                    v41 = env;
                    v129 = NativeSupport.raw(a1, CPj.class, CPj.d);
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
                                    if ((((int)2) >= v129.length) || (((int)2) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (IvParameterSpec.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    v98 = v129[2] instanceof IvParameterSpec;
                                    if (v98 == 0) {
                                        // goto LABEL_190;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129.init(v130);
                                    v130 = v6;
                                    if (CPj.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= CPj.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(86543, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 86543, v112);
                                    }
                                    if (CPj.b[0] == 0) {
                                        break;
                                    }
                                    v129 = CPj.b[0].getBytes(v106);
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
                                    v129 = CPj.a(v129);
                                    if (CPj.c == 0) {
                                        break;
                                    }
                                    v129 = CPj.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(86542, v140))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                v56 = NativeSupport.newString(&0x500043002F0061);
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
                v30 = sub_46EF4360ED20(a1, 86542, v58);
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

    // native EA: 0x46ef37b120e0  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef37b121b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = CPj.a(v67);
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

    // native EA: 0x46ef37b12cf0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (CPj.class == 0) {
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
        if (CPj.class == 0) {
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
        if (((int)(NativeSupport.raw(86544, v96))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v60 = NativeSupport.newString(&0x500043002F0061);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 86544, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(86545, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 86545, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(86546, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 86546, v82);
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
            super.<init>(v89, CPj.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef37b13eb0  ((IJ)J)
    // lift confidence: low
    private static long b(int arg0, long arg1) {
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
            long v101;
            long v103;
            long v105;
            long v107;
            long v120;
            long v122;
            long v127;
            long v129;
            long v130;
            long v131;
            long v133;
            long v138;
            long v145;
            long v149;
            long v152;
            long v156;
            long v157;
            long v158;
            long v161;
            long v163;
            long v166;
            long v167;
            long v168;
            long v169;
            long v188;
            long v189;
            long v190;
            long v191;
            Object[] v199 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x78AE;
        v166 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0L;
        }
        super.<init>(v6);
        if (CPj.g == 0) {
            // goto LABEL_214;
        }
        v166 = CPj.g.get(v9);
        if (v166 != 0) {
            // goto LABEL_13;
        }
        v166 = 8;
        v20 = new byte[8];
        if (v20 == 0) {
            return 0L;
        }
        v168 = 0;
        v169 = (int)(SHIBYTE(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 1;
        v169 = (int)(SBYTE6(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 2;
        v169 = (int)(SBYTE5(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 3;
        v25 = (int)(arg1 >>> 32);
        v25 = SBYTE4(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v25);
        v168 = 4;
        v27 = arg1 >> 24;
        v27 = SBYTE3(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v27);
        v168 = 5;
        v29 = arg1 >> 16;
        v29 = SBYTE2(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v29);
        v168 = 6;
        v31 = arg1 >> 8;
        v31 = SBYTE1(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v31);
        v168 = 7;
        v169 = (int)(((int)(arg1 >>> 32)) >>> 32);
        v169 = (byte)arg1;
        if ((((int)v168) >= v20.length) || (((int)v168) < 0)) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v167 = v6;
        if (CPj.f == 0) {
            // goto LABEL_214;
        }
        if ((((int)v167) >= CPj.f.length) || (((int)v167) < 0)) {
            // goto LABEL_137;
        }
        v40 = GetPrimitiveArrayCritical(CPj.f, 0);
        v166 = *(v40 + (8 * ((int)v167)));
        ReleasePrimitiveArrayCritical(CPj.f, v40, 2);
        v166 = 8;
        v42 = new byte[8];
        if (v42 == 0) {
            return 0L;
        }
        v168 = 0;
        v169 = (int)(SHIBYTE(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 1;
        v169 = (int)(SBYTE6(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 2;
        v169 = (int)(SBYTE5(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 3;
        v47 = (int)(v166 >>> 32);
        v47 = SBYTE4(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v47);
        v168 = 4;
        v49 = v166 >> 24;
        v49 = SBYTE3(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v49);
        v168 = 5;
        v51 = v166 >> 16;
        v51 = SBYTE2(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v51);
        v168 = 6;
        v53 = v166 >> 8;
        v53 = SBYTE1(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v53);
        v168 = 7;
        v169 = (int)(((int)(v166 >>> 32)) >>> 32);
        v169 = (byte)v166;
        if ((((int)v168) >= v42.length) || (((int)v168) < 0)) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v166 = Thread.currentThread();
        if (v166 == 0) {
            // goto LABEL_214;
        }
        v166 = v166.threadId();
        v166 = Long.valueOf(v166);
        if (CPj.h == 0) {
            // label LABEL_214:
            // label LABEL_215:
            return 0L;
        }
        v166 = CPj.h.get(v166);
        if ((v166 instanceof Object[]) == 0) {
            // goto LABEL_139;
        }
        if (v166 == 0) {
            v166 = 3;
            if (Object.class == 0) {
                // goto LABEL_193;
            }
            v120 = new Object[(int)v166];
            if (v120 == 0) {
                // goto LABEL_193;
            }
            v167 = 0;
            if (((int)(NativeSupport.raw(86547, v191))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v188 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_193;
                }
                if (self.intern == 0) {
                    // goto LABEL_193;
                }
                v191 = v188.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                v127 = NewGlobalRef(v191);
                v122 = sub_46EF4360ED20(a1, 86547, v127);
            }
            if (Cipher.class == 0) {
                // goto LABEL_193;
            }
            if (Cipher.class == 0) {
                // goto LABEL_193;
            }
            v129 = env;
            if (Cipher.getInstance == 0) {
                // goto LABEL_196;
            }
            v168 = NativeSupport.raw(a1, Cipher.class, Cipher.getInstance, v122);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v120 == 0) {
                // goto LABEL_190;
            }
            v120[(int)v167] = v168;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            v167 = 1;
            if (((int)(NativeSupport.raw(86548, v190))) != 0) {
            } else {
                __rdtsc();
                v131 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_193;
                }
                if (self.intern == 0) {
                    // goto LABEL_193;
                }
                v190 = v131.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                v133 = NewGlobalRef(v190);
                v130 = sub_46EF4360ED20(a1, 86548, v133);
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_193;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_193;
            }
            v129 = env;
            if (SecretKeyFactory.getInstance == 0) {
                // label LABEL_196:
                v149 = NativeSupport.raw(a1);
                // label LABEL_197:
                v152 = env;
                if (Exception.class != 0) {
                    if ((NativeSupport.raw(a1, v149, Exception.class)) != 0) {
                        v156 = new RuntimeException();
                        if (v156 == 0) {
                            return 0L;
                        }
                        if (((int)(NativeSupport.raw(86549, v189))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v161 = NativeSupport.newString(&0x500043002F0061);
                            v189 = v161.intern();
                            v163 = NewGlobalRef(v189);
                            v157 = sub_46EF4360ED20(a1, 86549, v163);
                        }
                        if (v156 == 0) {
                            // goto LABEL_214;
                        }
                        super.<init>(v157);
                        v158 = env;
                        // label LABEL_205:
                        NativeSupport.raw(a1, v156);
                        return 0L;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v158 = env;
                // goto LABEL_205;
            }
            v168 = NativeSupport.raw(a1, SecretKeyFactory.class, SecretKeyFactory.getInstance, v157);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v156 == 0) {
                // goto LABEL_190;
            }
            v156[(int)v156] = v168;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            v167 = 2;
            v72 = env;
            if (IvParameterSpec.class == 0) {
                // label LABEL_195:
                v149 = NativeSupport.raw(a1);
                // goto LABEL_197;
            }
            v138 = NativeSupport.raw(a1, IvParameterSpec.class);
            if (v138 == 0) {
                // goto LABEL_193;
            }
            // goto LABEL_193;
            if (IvParameterSpec.class == 0) {
                // goto LABEL_193;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_193;
            }
            if (self. >= init>) {
                // goto LABEL_193;
            }
            if (v138 == 0) {
                // goto LABEL_190;
            }
            super.<init>(new byte[8]);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v120 == 0) {
                // goto LABEL_190;
            }
            v120[(int)v167] = v138;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (CPj.class == 0) {
                // goto LABEL_193;
            }
            if (CPj.class == 0) {
                // goto LABEL_193;
            }
            v145 = env;
            if (CPj.h == 0) {
                // label LABEL_194:
                v149 = NativeSupport.raw(a1);
                // goto LABEL_197;
            }
            v166 = NativeSupport.raw(a1, CPj.class, CPj.h);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (Map.class == 0) {
                // goto LABEL_193;
            }
            if (self.put == 0) {
                // goto LABEL_193;
            }
            if (v166 == 0) {
                // goto LABEL_190;
            }
            v166 = v166.put(v166);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
        }
        v72 = env;
        if (DESKeySpec.class == 0) {
            // goto LABEL_195;
        }
        v73 = NativeSupport.raw(a1, DESKeySpec.class);
        if (v73 == 0) {
            // goto LABEL_193;
        }
        if (DESKeySpec.class == 0) {
            // goto LABEL_193;
        }
        if (DESKeySpec.class == 0) {
            // goto LABEL_193;
        }
        if (self. >= init>) {
            // goto LABEL_193;
        }
        if (v73 == 0) {
            // goto LABEL_190;
        }
        super.<init>(v20);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 1;
        if ((((int)v167) >= v120.length) || (((int)v167) < 0)) {
            // goto LABEL_145;
        }
        v166 = v120[v167];
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_193;
        }
        if ((v166 instanceof SecretKeyFactory) == 0) {
            // label LABEL_146:
            // label LABEL_148:
            // goto LABEL_191;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_193;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // label LABEL_190:
            // label LABEL_191:
            v145 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_193;
            // goto LABEL_194;
        }
        v166 = v166.generateSecret(v73);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 0;
        if ((((int)v167) >= v120.length) || (((int)v167) < 0)) {
            // goto LABEL_145;
        }
        v166 = v120[v167];
        if (Cipher.class == 0) {
            // label LABEL_193:
            v149 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        if ((v166 instanceof Cipher) == 0) {
            // goto LABEL_146;
        }
        v167 = 2;
        if ((((int)2) >= v120.length) || (((int)2) < 0)) {
            // label LABEL_145:
            // goto LABEL_191;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_193;
        }
        v87 = v120[2] instanceof IvParameterSpec;
        if (v87 == 0) {
            // goto LABEL_148;
        }
        if (Cipher.class == 0) {
            // goto LABEL_193;
        }
        if (self.init == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // goto LABEL_190;
        }
        v166.init(v167);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        if (self.doFinal == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // goto LABEL_190;
        }
        v166 = v166.doFinal(v42);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 0;
        if (v166 == 0) {
            // goto LABEL_214;
        }
        if (((int)v167) >= v166.length) {
            // goto LABEL_137;
        }
        if (((int)v167) < 0) {
            // goto LABEL_137;
        }
        v93 = GetPrimitiveArrayCritical(v166, 0);
        v166 = *(v93 + ((int)v167));
        ReleasePrimitiveArrayCritical(v166, v93, 2);
        v166 = ((long)((int)v166)) << 56;
        v168 = 1;
        if (((int)v168) >= v166.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        v95 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v95 + ((int)v168));
        ReleasePrimitiveArrayCritical(v166, v95, 2);
        v166 = ((long)((int)v167)) << 48;
        if (2 >= v166.length) {
            // goto LABEL_137;
        }
        if (2 < 0) {
            // goto LABEL_137;
        }
        v97 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v97 + 2);
        ReleasePrimitiveArrayCritical(v166, v97, 2);
        v166 = ((long)((int)v167)) << 40;
        if (3 >= v166.length) {
            // goto LABEL_137;
        }
        if (3 < 0) {
            // goto LABEL_137;
        }
        v99 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v99 + 3);
        ReleasePrimitiveArrayCritical(v166, v99, 2);
        v166 = ((long)((int)v167)) << 32;
        if (4 >= v166.length) {
            // goto LABEL_137;
        }
        if (4 < 0) {
            // goto LABEL_137;
        }
        v101 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v101 + 4);
        ReleasePrimitiveArrayCritical(v166, v101, 2);
        v166 = (int)(((int)v167) << 24);
        if (5 >= v166.length) {
            // goto LABEL_137;
        }
        if (5 < 0) {
            // goto LABEL_137;
        }
        v103 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v103 + 5);
        ReleasePrimitiveArrayCritical(v166, v103, 2);
        v166 = ((int)v167) << 16;
        if ((((6 >= v166.length) || (6 < 0)) || (v105 = GetPrimitiveArrayCritical(v166, 0), v167 = *(v105 + 6), ReleasePrimitiveArrayCritical(v166, v105, 2), , v166 = (int)(((int)v167) << 8), , , 7 >= v166.length)) || (7 < 0)) {
            // label LABEL_137:
            // goto LABEL_215;
        }
        v107 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v107 + 7);
        ReleasePrimitiveArrayCritical(v166, v107, 2);
        v167 = (int)v167;
        v166 = (int)v167;
        v166 = Long.valueOf(v166);
        if (CPj.g == 0) {
            // goto LABEL_214;
        }
        v166 = CPj.g.putIfAbsent(v9);
        if (v166 == 0) {
        }
        // label LABEL_13:
        v17 = v166 instanceof Long;
        if (v17 == 0) {
            // label LABEL_139:
            // goto LABEL_215;
        }
        if (v166 != 0) {
            v166 = v166.longValue();
            return 0L;
        }
        // goto LABEL_214;
    }

    // native EA: 0x46ef37b163a0  ((IJJIJ)J)
    // lift confidence: low
    private static long a(int arg0, long arg1, long arg2, int arg3, long arg4) {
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

    // native EA: 0x46ef37b16470  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J)
    // lift confidence: low
    private static long b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
            byte v10;
            byte v16;
            long v31;
            long v36;
            long v54;
            long v56;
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
            return 0L;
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
        v73 = CPj.b(v73);
        v31 = new Class[5];
        v36 = env;
        NativeSupport.raw(a1, v31, 0, Integer.TYPE);
        v31[1] = Long.TYPE;
        v31[2] = Long.TYPE;
        v31[3] = Integer.TYPE;
        v31[4] = Long.TYPE;
        v70 = (int)(((int)(v31 >>> 32)) >>> 32);
        v54 = MethodType.methodType();
        v70 = 6;
        v74 = MethodHandleNatives.linkMethodHandleConstant();
        v76 = 3;
        v56 = new Object[(int)v76];
        if (v56 != 0) {
            v56[0] = Integer.valueOf(v73);
            v56[1] = Long.valueOf(v73);
            v56[2] = Long.valueOf(v73);
            v74 = Object.insertArguments(v74);
            arg1.setTarget(v74);
            return 0L;
            // goto LABEL_55;
        }
    }

    // native EA: 0x46ef37b17070  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (CPj.class == 0) {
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
        if (((int)(NativeSupport.raw(86550, v100))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(&0x500043002F0061);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 86550, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(86551, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 86551, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(86552, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 86552, v86);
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

    // native EA: 0x46ef37b182e0  ((JJ)I)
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
        if (CPj.class == 0) {
            // goto LABEL_138;
        }
        if (CPj.k == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CPj.k == 0) {
            // goto LABEL_135;
        }
        if (v6 >= CPj.k.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (CPj.k[0] != 0) {
            // goto LABEL_7;
        }
        if (CPj.class == 0) {
            // goto LABEL_138;
        }
        if (CPj.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CPj.i == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= CPj.i.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((CPj.i[0] != 0) && ((CPj.i[0] instanceof String) != 0)) {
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
                    v62 = ((-54) + ((v5 >> 35) & 0x7F)) + ((((-54) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = CPj.i[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (CPj.i[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = CPj.i[0].toCharArray();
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
                        if (CPj.class == 0) {
                            break;
                        }
                        if (CPj.k == 0) {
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
                        if (CPj.k == 0) {
                            // goto LABEL_135;
                        }
                        CPj.k[(int)v6] = v50;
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

    // native EA: 0x46ef37b191a0  (()V)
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
            long v143;
            long v144;
            long v145;
            long v146;
            long v147;
            long v148;
            long v149;
            long v150;
            Object[] v188 = new Object[4];
            Object[] v191 = new Object[3];
            Object[] v193 = new Object[4];
            Object[] v195 = new Object[5];
            Object[] v198 = new Object[8];
            Object[] v201 = new Object[8];
            Object[] v204 = new Object[8];
            Object[] v207 = new Object[4];
            Object[] v208 = new Object[6];
            Object[] v209 = new Object[6];
            Object[] v210 = new Object[6];
            Object[] v211 = new Object[6];
            Object[] v212 = new Object[6];
            Object[] v213 = new Object[6];
            Object[] v214 = new Object[9];
            Object[] v216 = new Object[11];
            Object[] v218 = new Object[13];

        if (((int)(NativeSupport.raw(86553, v150))) != 0) {
            if (CPj.i == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            __rdtsc();
            v35 = NativeSupport.newString(&0x41004700220014);
            v150 = v35.intern();
            v37 = NewGlobalRef(v150);
            v150 = sub_46EF4360ED20(env, 86553, v37);
            if (CPj.i == 0) {
                // goto LABEL_70;
            }
        }
        CPj.i[0] = v150;
        if (((int)(NativeSupport.raw(86554, v149))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v39 = NativeSupport.newString(stack);
            v149 = v39.intern();
            v41 = NewGlobalRef(v149);
            v149 = sub_46EF4360ED20(env, 86554, v41);
        }
        CPj.i[1] = v149;
        if (((int)(NativeSupport.raw(86555, v148))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v42 = NativeSupport.newString(&0x35004B004E0077);
            v148 = v42.intern();
            v44 = NewGlobalRef(v148);
            v148 = sub_46EF4360ED20(env, 86555, v44);
        }
        CPj.i[2] = v148;
        CPj.i[3] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(86556, v147))) != 0) {
            if (CPj.k == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v45 = NativeSupport.newString(stack);
            v147 = v45.intern();
            v47 = NewGlobalRef(v147);
            v147 = sub_46EF4360ED20(env, 86556, v47);
            if (CPj.k == 0) {
                // goto LABEL_70;
            }
        }
        CPj.k[3] = v147;
        CPj.i[4] = Void.TYPE;
        if (((int)(NativeSupport.raw(86557, v146))) != 0) {
            if (CPj.k != 0) {
                // goto LABEL_33;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v48 = NativeSupport.newString(stack);
            v146 = v48.intern();
            v50 = NewGlobalRef(v146);
            v146 = sub_46EF4360ED20(env, 86557, v50);
            if (CPj.k != 0) {
                // label LABEL_33:
                CPj.k[4] = v146;
                if (((int)(NativeSupport.raw(86558, v145))) != 0) {
                } else {
                    __rdtsc();
                    v51 = NativeSupport.newString(&0x2500460070004C);
                    v145 = v51.intern();
                    v53 = NewGlobalRef(v145);
                    v145 = sub_46EF4360ED20(env, 86558, v53);
                }
                CPj.i[5] = v145;
                if (((int)(NativeSupport.raw(86559, v144))) != 0) {
                } else {
                    __rdtsc();
                    v54 = NativeSupport.newString(&0x4D005200520067);
                    v144 = v54.intern();
                    v56 = NewGlobalRef(v144);
                    v144 = sub_46EF4360ED20(env, 86559, v56);
                }
                CPj.i[6] = v144;
                if (((int)(NativeSupport.raw(86560, v143))) != 0) {
                } else {
                    __rdtsc();
                    v57 = NativeSupport.newString(&0x80071007B0074);
                    v143 = v57.intern();
                    v59 = NewGlobalRef(v143);
                    v143 = sub_46EF4360ED20(env, 86560, v59);
                }
                CPj.i[7] = v143;
                if (((int)(NativeSupport.raw(86561, v142))) != 0) {
                } else {
                    __rdtsc();
                    v60 = NativeSupport.newString(&1310743);
                    v142 = v60.intern();
                    v62 = NewGlobalRef(v142);
                    v142 = sub_46EF4360ED20(env, 86561, v62);
                }
                CPj.i[8] = v142;
                if (((int)(NativeSupport.raw(86562, v141))) != 0) {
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
                    v63 = NativeSupport.newString(stack);
                    v141 = v63.intern();
                    v65 = NewGlobalRef(v141);
                    v141 = sub_46EF4360ED20(env, 86562, v65);
                }
                CPj.i[9] = v141;
                if (((int)(NativeSupport.raw(86563, v140))) != 0) {
                } else {
                    __rdtsc();
                    v66 = NativeSupport.newString(&524324);
                    v140 = v66.intern();
                    v68 = NewGlobalRef(v140);
                    v140 = sub_46EF4360ED20(env, 86563, v68);
                }
                CPj.i[10] = v140;
                if (((int)(NativeSupport.raw(86564, v139))) != 0) {
                } else {
                    __rdtsc();
                    v69 = NativeSupport.newString(&0x30079006C0016);
                    v139 = v69.intern();
                    v71 = NewGlobalRef(v139);
                    v139 = sub_46EF4360ED20(env, 86564, v71);
                }
                CPj.i[11] = v139;
                if (((int)(NativeSupport.raw(86565, v138))) != 0) {
                } else {
                    __rdtsc();
                    v72 = NativeSupport.newString(&0x73000200770029);
                    v138 = v72.intern();
                    v74 = NewGlobalRef(v138);
                    v138 = sub_46EF4360ED20(env, 86565, v74);
                }
                CPj.i[12] = v138;
                if (((int)(NativeSupport.raw(86566, v137))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v75 = NativeSupport.newString(stack);
                    v137 = v75.intern();
                    v77 = NewGlobalRef(v137);
                    v137 = sub_46EF4360ED20(env, 86566, v77);
                }
                CPj.i[13] = v137;
                if (((int)(NativeSupport.raw(86567, v136))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v78 = NativeSupport.newString(stack);
                    v136 = v78.intern();
                    v80 = NewGlobalRef(v136);
                    v136 = sub_46EF4360ED20(env, 86567, v80);
                }
                CPj.i[14] = v136;
                if (((int)(NativeSupport.raw(86568, v135))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v81 = NativeSupport.newString(stack);
                    v135 = v81.intern();
                    v83 = NewGlobalRef(v135);
                    v135 = sub_46EF4360ED20(env, 86568, v83);
                }
                CPj.i[15] = v135;
                if (((int)(NativeSupport.raw(86569, v134))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v85 = NativeSupport.newString(stack);
                    v134 = v85.intern();
                    v87 = NewGlobalRef(v134);
                    v134 = sub_46EF4360ED20(env, 86569, v87);
                }
                CPj.i[16] = v134;
                if (((int)(NativeSupport.raw(86570, v133))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v89 = NativeSupport.newString(stack);
                    v133 = v89.intern();
                    v91 = NewGlobalRef(v133);
                    v133 = sub_46EF4360ED20(env, 86570, v91);
                }
                CPj.i[17] = v133;
                if (((int)(NativeSupport.raw(86571, v132))) != 0) {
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
                    v132 = v93.intern();
                    v95 = NewGlobalRef(v132);
                    v132 = sub_46EF4360ED20(env, 86571, v95);
                }
                CPj.i[18] = v132;
                if (((int)(NativeSupport.raw(86572, v131))) != 0) {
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
                    v97 = NativeSupport.newString(stack);
                    v131 = v97.intern();
                    v99 = NewGlobalRef(v131);
                    v131 = sub_46EF4360ED20(env, 86572, v99);
                }
                CPj.i[19] = v131;
                if (((int)(NativeSupport.raw(86573, v130))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v101 = NativeSupport.newString(stack);
                    v130 = v101.intern();
                    v103 = NewGlobalRef(v130);
                    v130 = sub_46EF4360ED20(env, 86573, v103);
                }
                CPj.i[20] = v130;
                if (((int)(NativeSupport.raw(86574, v129))) != 0) {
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
                    v129 = v105.intern();
                    v107 = NewGlobalRef(v129);
                    v129 = sub_46EF4360ED20(env, 86574, v107);
                }
                CPj.i[21] = v129;
                if (((int)(NativeSupport.raw(86575, v128))) != 0) {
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
                    v128 = v109.intern();
                    v111 = NewGlobalRef(v128);
                    v128 = sub_46EF4360ED20(env, 86575, v111);
                }
                CPj.i[22] = v128;
                if (((int)(NativeSupport.raw(86576, v127))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v113 = NativeSupport.newString(stack);
                    v127 = v113.intern();
                    v115 = NewGlobalRef(v127);
                    v127 = sub_46EF4360ED20(env, 86576, v115);
                }
                CPj.i[23] = v127;
                if (((int)(NativeSupport.raw(86577, v126))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v117 = NativeSupport.newString(stack);
                    v126 = v117.intern();
                    v119 = NewGlobalRef(v126);
                    v126 = sub_46EF4360ED20(env, 86577, v119);
                }
                CPj.i[24] = v126;
                if (((int)(NativeSupport.raw(86578, v125))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v121 = NativeSupport.newString(stack);
                    v125 = v121.intern();
                    v123 = NewGlobalRef(v125);
                    v125 = sub_46EF4360ED20(env, 86578, v123);
                }
                CPj.i[25] = v125;
                return;
            }
        }
        // label LABEL_70:
    }

    // native EA: 0x46ef37b1bd50  ((JJ)Ljava/lang/Class;)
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

        v53 = CPj.a(arg0);
        v54 = v53;
        if (CPj.i == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= CPj.i.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((CPj.i[0] == 0) || (v15 = CPj.i[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((CPj.i[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (CPj.class == 0) {
            // goto LABEL_41;
        }
        if (CPj.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (CPj.k == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, CPj.class, CPj.k);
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
        if (CPj.class == 0) {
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
        if (CPj.class == 0) {
            // goto LABEL_41;
        }
        if (CPj.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, CPj.class, CPj.i);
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

    // native EA: 0x46ef37b1c530  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef37b1c9b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (CPj.class == 0) {
            // goto LABEL_4;
        }
        if (CPj.a == 0) {
            // goto LABEL_4;
        }
        v30 = CPj.a(arg0);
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
                if (CPj.class == 0) {
                    // goto LABEL_4;
                }
                if (CPj.b == 0) {
                    // goto LABEL_4;
                }
                v30 = CPj.b(v30);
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

    // native EA: 0x46ef37b1cd90  ((JJ)Ljava/lang/reflect/Field;)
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

        if (CPj.class == 0) {
            // goto LABEL_4;
        }
        if (CPj.a == 0) {
            // goto LABEL_4;
        }
        v150 = CPj.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CPj.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (CPj.i == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= CPj.i.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (CPj.i[0] != 0) {
            v16 = CPj.i[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (CPj.k == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (CPj.k == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < CPj.k.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (CPj.k[0] != 0) {
                        v150 = CPj.k[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (CPj.k[0] != 0) {
                            v150 = CPj.k[0].substring(v151);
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
                            if (CPj.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CPj.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = CPj.b(v150);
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
                            if (CPj.k[0] != 0) {
                                v150 = CPj.k[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (CPj.k[0] != 0) {
                                    v150 = CPj.k[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (CPj.k[0] != 0) {
                                        v150 = CPj.k[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = CPj.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (CPj.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = CPj.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (CPj.i == 0) {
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
                                                if (CPj.i == 0) {
                                                    // goto LABEL_182;
                                                }
                                                CPj.i[(int)v151] = v124;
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
                                                        if (CPj.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (CPj.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = CPj.b(v150);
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
                                            if (CPj.k[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CPj.k[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(86579, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 86579, v94);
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
                                                if (((int)(NativeSupport.raw(86580, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 86580, v148);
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
                                            if (CPj.k[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CPj.k[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = CPj.k[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (CPj.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (CPj.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = CPj.b(&0x34B5A0006913C);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = CPj.k[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (CPj.class == 0) {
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
        v108 = CPj.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (CPj.i[0] == 0) {
            // goto LABEL_182;
        }
        v150 = CPj.i[0].getKey();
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

    // native EA: 0x46ef37b1ed70  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef37b1f4f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (CPj.class == 0) {
            // goto LABEL_4;
        }
        if (CPj.a == 0) {
            // goto LABEL_4;
        }
        v37 = CPj.a(arg0);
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
                if (CPj.class == 0) {
                    // goto LABEL_4;
                }
                if (CPj.b == 0) {
                    // goto LABEL_4;
                }
                v37 = CPj.b(v37);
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

    // native EA: 0x46ef37b1f950  ((JJ)Ljava/lang/reflect/Method;)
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

        if (CPj.class == 0) {
            // goto LABEL_4;
        }
        if (CPj.a == 0) {
            // goto LABEL_4;
        }
        v315 = CPj.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CPj.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (CPj.i == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= CPj.i.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((CPj.i[0] == 0) || (v16 = CPj.i[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = CPj.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (CPj.i[0] != 0) {
                v315 = CPj.i[0].getKey();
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
        if (CPj.class == 0) {
            // goto LABEL_4;
        }
        if (CPj.b == 0) {
            // goto LABEL_4;
        }
        v315 = CPj.b(v315);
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
                if (CPj.class == 0) {
                    // goto LABEL_4;
                }
                if (CPj.b == 0) {
                    // goto LABEL_4;
                }
                v315 = CPj.b(v315);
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
        if (CPj.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (CPj.a == 0) {
                // goto LABEL_4;
            }
            v315 = CPj.a(&AbstractMap.SimpleImmutableEntry.k[0]);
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
            if (((int)(NativeSupport.raw(86581, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 86581, v105);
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
                v315 = CPj.b(&0x34B5A0006913C);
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
                            if (CPj.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CPj.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = CPj.b(v315);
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
                        if (CPj.i == 0) {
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
                        if (CPj.i == 0) {
                            // goto LABEL_289;
                        }
                        CPj.i[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(86582, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 86582, v172);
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
                        if (((int)(NativeSupport.raw(86583, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 86583, v197);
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
                        if (CPj.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CPj.i[0].getName();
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
                        if (CPj.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CPj.i[0].getName();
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
                                if (((int)(NativeSupport.raw(86584, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 86584, v223);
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
                        if (CPj.class == 0) {
                            // goto LABEL_4;
                        }
                        if (CPj.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = CPj.b(&0x34B5A0006913C);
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
            if (CPj.class == 0) {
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

    // native EA: 0x46ef37b22e70  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 207)) > 0x1E) || (, !(_bittest(&1073807361, (int)(v139 + 49))))) {
            if (((int)v139) != 109) {
                if (CPj.class == 0) {
                    // goto LABEL_19;
                }
                if (CPj.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (CPj.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, CPj.class, CPj.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (CPj.i == 0) {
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
                v139 = NativeSupport.raw(a1, CPj.class, CPj.i);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (CPj.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, CPj.class, CPj.a, arg4);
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
                                    if (v139 == 229) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 221) {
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
        if (CPj.class == 0) {
            // goto LABEL_19;
        }
        if (CPj.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, CPj.class, CPj.c, arg4);
        v20 = env;
        if (CPj.i == 0) {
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
        v139 = NativeSupport.raw(a1, CPj.class, CPj.i);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (CPj.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, CPj.class, CPj.a, arg4);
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
                            case 237:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 223:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 207:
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
        if (((int)(NativeSupport.raw(86585, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 86585, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(86586, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 86586, v111);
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
        if (((int)(NativeSupport.raw(86587, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 86587, v114);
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

    // native EA: 0x46ef37b24c80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = CPj.a(arg0);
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

    // native EA: 0x46ef37b25300  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (CPj.class == 0) {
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
        if (CPj.class == 0) {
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
        if (((int)(NativeSupport.raw(86588, v93))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x500043002F0061);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 86588, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(86589, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 86589, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(86590, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 86590, v79);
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
            super.<init>(v86, CPj.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef37b264c0  (()V)
    // lift confidence: low
    private static void _aa679b5e938d07c96520eeaa0c69b8b6() {
            long v14;
            long v25;
            long v30;
            long v34;
            long v35;
            long v39;
            long v47;
            long v49;
            long v50;
            long v52;
            int v53;
            long v63;
            long v70;
            long v72;
            long v73;
            long v75;
            int v78;
            int v79;
            int v81;
            long v82;
            long v84;
            long v85;
            long v86;
            long v88;
            long v90;
            long v92;
            long v97;
            long v98;
            int v103;
            int v108;
            long v115;
            long v120;
            long v121;
            long v123;
            long v127;
            long v128;
            long v129;
            long v131;
            long v135;
            long v139;
            int v140;
            int v141;
            long v148;
            long v161;
            long v167;
            long v175;
            long v178;
            long v181;
            long v184;
            long v190;
            int v191;
            long v192;
            long v194;
            long v196;
            long v198;
            long v200;
            long v202;
            long v204;
            long v206;
            int v211;
            long v219;
            long v224;
            long v225;
            long v227;
            long v231;
            long v232;
            long v233;
            long v235;
            long v239;
            long v242;
            int v243;
            int v244;
            long v267;
            long v272;
            long v274;
            long v275;
            long v277;
            int v286;
            int v287;
            long v291;
            long v292;
            long v294;
            long v296;
            long v298;
            long v300;
            long v302;
            long v304;
            long v306;
            long v308;
            long v310;
            long v312;
            long v313;
            long v314;
            long v322;
            long v325;
            long v328;
            long v331;
            long v337;
            int v338;
            long v339;
            long v341;
            long v343;
            long v345;
            long v347;
            long v349;
            long v351;
            long v353;
            int v363;
            int v372;
            long v381;
            long v387;
            long v389;
            long v391;
            long v398;
            long v403;
            long v413;
            long v415;
            long v421;
            long v423;
            long v427;
            long v431;
            long v435;
            long v453;
            long v455;
            long v462;
            long v470;
            long v480;
            long v482;
            long v488;
            long v490;
            long v494;
            long v498;
            long v502;
            long v520;
            long v523;
            long v524;
            long v525;
            long v526;
            long v528;
            byte v544;
            byte v545;
            byte v546;
            long v551;
            long v552;
            long v553;
            long v555;
            long v556;
            long v557;
            long v558;
            long v559;
            long v560;
            long v561;
            long v562;
            long v563;
            long v564;
            long v565;
            long v566;
            int v567;
            long v602;
            long v631;
            int v632;
            long v638;
            int v639;
            long v641;
            int v642;
            Object[] v643 = new Object[2];
            Object[] v645 = new Object[2];
            Object[] v647 = new Object[4];
            Object[] v649 = new Object[4];
            Object[] v651 = new Object[4];
            Object[] v652 = new Object[6];
            Object[] v653 = new Object[18];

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
            // goto LABEL_520;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.ym == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CPj.class == 0) {
            // goto LABEL_4;
        }
        if (CPj.a == 0) {
            // goto LABEL_4;
        }
        CPj.a = odd.ym(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = CPj.a ^ 0x381960A9F2B5;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (CPj.i == 0) {
            // goto LABEL_4;
        }
        CPj.i = new Object[(int)26];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (CPj.k == 0) {
            // goto LABEL_4;
        }
        CPj.k = new String[(int)26];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CPj.a == 0) {
            // goto LABEL_4;
        }
        CPj.a();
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
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v25 == 0) {
            // goto LABEL_520;
        }
        super.<init>(13);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CPj.class == 0) {
            // goto LABEL_4;
        }
        if (CPj.d == 0) {
            // goto LABEL_4;
        }
        CPj.d = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(86594, v566))) != 0) {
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
            v566 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v566);
            v30 = sub_46EF4360ED20(env, 86594, v49);
        }
        v34 = Cipher.getInstance(v30);
        if (((int)(NativeSupport.raw(86595, v565))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v565 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v565);
            v35 = sub_46EF4360ED20(env, 86595, v52);
        }
        v39 = new byte[8];
        if (v39 != 0) {
            v528 = HIBYTE(CPj.a);
            v553 = SHIBYTE(CPj.a);
            v520 = (int)(SHIBYTE(CPj.a));
            if ((((int)0) >= v39.length) || (((int)0) < 0)) {
                // label LABEL_382:
                // goto LABEL_521;
            }
            NativeSupport.setByteArrayRegion(v39, (int)0, 1, v520);
            while (1) {
                v520 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v39 == 0) {
                    break;
                }
                if ((((int)1) >= v39.length) || (((int)1) < 0)) {
                    // goto LABEL_382;
                }
                NativeSupport.setByteArrayRegion(v39, (int)1, 1, v520);
                if (0 < 0xFF) {
                    v53 = 0 + 1;
                } else {
                    v641 = Cipher.getInstance(v30);
                    v642 = SecretKeyFactory.getInstance(v35);
                    SecretKeyFactory.getInstance(v35) = v642;
                }
                if (8 == 64) {
                    if (v39 == 0) {
                        break;
                    }
                    super.<init>(v39);
                    if ((SecretKeyFactory.getInstance(v35)) == 0) {
                        break;
                    }
                    v63 = new IvParameterSpec();
                    if (v63 != 0) {
                        if (v63 == 0) {
                            break;
                        }
                        super.<init>(new byte[8]);
                        if (v641 == 0) {
                            break;
                        }
                        v641.init(2, SecretKeyFactory.getInstance(v35).generateSecret(v39), v63);
                        v70 = new String[(int)3];
                        if (v70 != 0) {
                            if (((int)(NativeSupport.raw(86598, v564))) != 0) {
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
                                v73 = NativeSupport.newString(stack);
                                if (self.intern == 0) {
                                    // goto LABEL_4;
                                }
                                v564 = v73.intern();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v75 = NewGlobalRef(v564);
                                v72 = sub_46EF4360ED20(env, 86598, v75);
                            }
                            v552 = sub_46EF4360F510(env, v72);
                            while (1) {
                                v524 = 0;
                                v526 = 0;
                                v81 = (-1) + 1;
                                v82 = (int)(((int)(((-1) + 1) >>> 32)) >>> 32);
                                v82 = (16 + (-1)) + 1;
                                if (String.class == 0) {
                                    break;
                                }
                                if (self.substring == 0) {
                                    break;
                                }
                                if (v72 == 0) {
                                    // goto LABEL_520;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v84 = v72.substring((-1) + 1, v82);
                                if (((int)(NativeSupport.raw(86600, v563))) != 0) {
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
                                    v563 = v86.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v88 = NewGlobalRef(v563);
                                    v85 = sub_46EF4360ED20(env, 86600, v88);
                                }
                                if (String.class == 0) {
                                    break;
                                }
                                if (self.getBytes == 0) {
                                    break;
                                }
                                if (v84 == 0) {
                                    // goto LABEL_520;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v90 = v84.getBytes(v85);
                                if (Cipher.class == 0) {
                                    break;
                                }
                                if (self.doFinal == 0) {
                                    break;
                                }
                                if (v34 == 0) {
                                    // goto LABEL_520;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v92 = v34.doFinal(v90);
                                if (CPj.class == 0) {
                                    break;
                                }
                                if (CPj.a == 0) {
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
                                if ((CPj.a(v34.doFinal(v90))) == 0) {
                                    // goto LABEL_520;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v97 = CPj.a(v34.doFinal(v90)).intern();
                                v98 = (-1) >> 64;
                                if (((int)v524) < 0xFF) {
                                    v103 = v524 + 1;
        }
                                v523 = 0;
                                if (v70 == 0) {
                                    // goto LABEL_520;
                                }
                                v70[(int)v526] = v98;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if ((16 + v81) >= ((int)v552)) {
                                    if (CPj.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (CPj.b == 0) {
                                        // goto LABEL_4;
                                    }
                                    CPj.b = v70;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (ConcurrentHashMap.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v115 = new ConcurrentHashMap();
                                    if (v115 == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self. >= init>) {
                                        // goto LABEL_4;
                                    }
                                    if (v115 == 0) {
                                        // goto LABEL_520;
                                    }
                                    super.<init>();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (CPj.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (CPj.c == 0) {
                                        // goto LABEL_4;
                                    }
                                    CPj.c = v115;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (((int)(NativeSupport.raw(86601, v562))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v121 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v562 = v121.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v123 = NewGlobalRef(v562);
                                        v120 = sub_46EF4360ED20(env, 86601, v123);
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
                                    v127 = Cipher.getInstance(v120);
                                    if (((int)(NativeSupport.raw(86603, v561))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v129 = NativeSupport.newString(&4522052);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v561 = v129.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v131 = NewGlobalRef(v561);
                                        v128 = sub_46EF4360ED20(env, 86603, v131);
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
                                    v135 = new byte[8];
                                    if (v135 == 0) {
                                        // goto LABEL_4;
                                    }
                                    v520 = __PAIR64__((int)(v528 >>> 32), v553);
                                    if ((((int)0) >= v135.length) || (((int)0) < 0)) {
                                        // goto LABEL_382;
                                    }
                                    NativeSupport.setByteArrayRegion(v135, (int)0, 1, v520);
                                    while (1) {
                                        v526 = 1;
                                        v148 = ((long)(v14 << 8)) >> 56;
                                        v520 = (int)(((int)(v148 >>> 32)) >>> 32);
                                        v520 = (byte)v148;
                                        if (v135 == 0) {
                                            // goto LABEL_520;
                                        }
                                        if ((((int)1) >= v135.length) || (((int)1) < 0)) {
                                            // goto LABEL_382;
                                        }
                                        NativeSupport.setByteArrayRegion(v135, (int)1, 1, v520);
                                        if (v523 >= 0xFF) {
                                            v638 = Cipher.getInstance(v120);
                                            v639 = SecretKeyFactory.getInstance(v128);
                                            SecretKeyFactory.getInstance(v128) = v639;
                                        } else {
                                            ++v141;
                                        }
                                        v140 = v526 + 1;
                                        v139 = 8 + 8;
                                        if (v139 == 64) {
                                            if (v135 == 0) {
                                                // goto LABEL_520;
                                            }
                                            super.<init>(v135);
                                            if ((SecretKeyFactory.getInstance(v128)) == 0) {
                                                // goto LABEL_520;
                                            }
                                            v161 = new IvParameterSpec();
                                            if (v161 != 0) {
                                                if (v161 == 0) {
                                                    // goto LABEL_520;
                                                }
                                                super.<init>(new byte[8]);
                                                if (v638 == 0) {
                                                    // goto LABEL_520;
                                                }
                                                v638.init(2, SecretKeyFactory.getInstance(v128).generateSecret(v135), v161);
                                                v167 = new byte[8];
                                                if (v167 != 0) {
                                                    if (((int)0) >= v167.length) {
                                                        // goto LABEL_382;
                                                    }
                                                    if (((int)0) < 0) {
                                                        // goto LABEL_382;
                                                    }
                                                    v546 = (int)(SHIBYTE(0x76C2AC8540C6638F));
                                                    NativeSupport.setByteArrayRegion(v167, (int)0, 1, v546);
                                                    if (((int)1) >= v167.length) {
                                                        // goto LABEL_382;
                                                    }
                                                    if (((int)1) < 0) {
                                                        // goto LABEL_382;
                                                    }
                                                    v545 = (int)(SBYTE6(0x76C2AC8540C6638F));
                                                    NativeSupport.setByteArrayRegion(v167, (int)1, 1, v545);
                                                    if (((int)2) >= v167.length) {
                                                        // goto LABEL_382;
                                                    }
                                                    if (((int)2) < 0) {
                                                        // goto LABEL_382;
                                                    }
                                                    v544 = (int)(SBYTE5(0x76C2AC8540C6638F));
                                                    NativeSupport.setByteArrayRegion(v167, (int)2, 1, v544);
                                                    v175 = (int)(0x76C2AC8540C6638F >>> 32);
                                                    v175 = SBYTE4(0x76C2AC8540C6638F);
                                                    if (((int)3) >= v167.length) {
                                                        // goto LABEL_382;
                                                    }
                                                    if (((int)3) < 0) {
                                                        // goto LABEL_382;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v167, (int)3, 1, v175);
                                                    v178 = 0x76C2AC8540C6638F >> 24;
                                                    v178 = SBYTE3(0x76C2AC8540C6638F);
                                                    if (((int)4) >= v167.length) {
                                                        // goto LABEL_382;
                                                    }
                                                    if (((int)4) < 0) {
                                                        // goto LABEL_382;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v167, (int)4, 1, v178);
                                                    v181 = 0x76C2AC8540C6638F >> 16;
                                                    v181 = SBYTE2(0x76C2AC8540C6638F);
                                                    if (((int)5) >= v167.length) {
                                                        // goto LABEL_382;
                                                    }
                                                    if (((int)5) < 0) {
                                                        // goto LABEL_382;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v167, (int)5, 1, v181);
                                                    v184 = 0x76C2AC8540C6638F >> 8;
                                                    v184 = SBYTE1(0x76C2AC8540C6638F);
                                                    if (((int)6) >= v167.length) {
                                                        // goto LABEL_382;
                                                    }
                                                    if (((int)6) < 0) {
                                                        // goto LABEL_382;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v167, (int)6, 1, v184);
                                                    if ((((int)7) >= v167.length) || (((int)7) < 0)) {
                                                        // goto LABEL_382;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v167, (int)7, 1, &0x76C2AC8540C6638F);
                                                    if (v127 == 0) {
                                                        // goto LABEL_520;
                                                    }
                                                    v190 = v127.doFinal(v167);
                                                    if ((v127.doFinal(v167)) == 0) {
                                                        // goto LABEL_520;
                                                    }
                                                    v191 = v127.doFinal(v167).length;
                                                    if (((int)0) >= v191) {
                                                        // goto LABEL_382;
                                                    }
                                                    if (((int)0) < 0) {
                                                        // goto LABEL_382;
                                                    }
                                                    v192 = GetPrimitiveArrayCritical(v190, 0);
                                                    ReleasePrimitiveArrayCritical(v190, v192, 2);
                                                    if (((int)1) >= v190.length) {
                                                        // goto LABEL_382;
                                                    }
                                                    if (((int)1) < 0) {
                                                        // goto LABEL_382;
                                                    }
                                                    v194 = GetPrimitiveArrayCritical(v190, 0);
                                                    ReleasePrimitiveArrayCritical(v190, v194, 2);
                                                    if (((int)2) >= v190.length) {
                                                        // goto LABEL_382;
                                                    }
                                                    if (((int)2) < 0) {
                                                        // goto LABEL_382;
                                                    }
                                                    v196 = GetPrimitiveArrayCritical(v190, 0);
                                                    ReleasePrimitiveArrayCritical(v190, v196, 2);
                                                    if (((int)3) >= v190.length) {
                                                        // goto LABEL_382;
                                                    }
                                                    if (((int)3) < 0) {
                                                        // goto LABEL_382;
                                                    }
                                                    v198 = GetPrimitiveArrayCritical(v190, 0);
                                                    ReleasePrimitiveArrayCritical(v190, v198, 2);
                                                    if (((int)4) >= v190.length) {
                                                        // goto LABEL_382;
                                                    }
                                                    if (((int)4) < 0) {
                                                        // goto LABEL_382;
                                                    }
                                                    v200 = GetPrimitiveArrayCritical(v190, 0);
                                                    ReleasePrimitiveArrayCritical(v190, v200, 2);
                                                    if (((int)5) >= v190.length) {
                                                        // goto LABEL_382;
                                                    }
                                                    if (((int)5) < 0) {
                                                        // goto LABEL_382;
                                                    }
                                                    v202 = GetPrimitiveArrayCritical(v190, 0);
                                                    ReleasePrimitiveArrayCritical(v190, v202, 2);
                                                    if (((int)6) >= v190.length) {
                                                        // goto LABEL_382;
                                                    }
                                                    if (((int)6) < 0) {
                                                        // goto LABEL_382;
                                                    }
                                                    v204 = GetPrimitiveArrayCritical(v190, 0);
                                                    ReleasePrimitiveArrayCritical(v190, v204, 2);
                                                    if ((((int)7) >= v190.length) || (((int)7) < 0)) {
                                                        // goto LABEL_382;
                                                    }
                                                    v206 = GetPrimitiveArrayCritical(v190, 0);
                                                    ReleasePrimitiveArrayCritical(v190, v206, 2);
                                                    if (0 == 255) {
                                                    } else {
                                                        v211 = 0 + 1;
                                                    }
                                                    v552 = v211;
                                                    CPj.e = 0x76C2AC8540C6638F;
                                                    v219 = new HashMap();
                                                    if (v219 != 0) {
                                                        if (v219 == 0) {
                                                            // goto LABEL_520;
                                                        }
                                                        super.<init>(13);
                                                        CPj.h = v219;
                                                        if (((int)(NativeSupport.raw(86604, v560))) != 0) {
                                                        } else {
                                                            __rdtsc();
                                                            __rdtsc();
                                                            __rdtsc();
                                                            __rdtsc();
                                                            __rdtsc();
                                                            v225 = NativeSupport.newString(stack);
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.intern == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v560 = v225.intern();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v227 = NewGlobalRef(v560);
                                                            v224 = sub_46EF4360ED20(env, 86604, v227);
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
                                                        v231 = Cipher.getInstance(v224);
                                                        if (((int)(NativeSupport.raw(86605, v559))) != 0) {
                                                        } else {
                                                            __rdtsc();
                                                            v233 = NativeSupport.newString(&4522052);
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.intern == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v559 = v233.intern();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v235 = NewGlobalRef(v559);
                                                            v232 = sub_46EF4360ED20(env, 86605, v235);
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
                                                        v239 = new byte[8];
                                                        if (v239 == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v520 = __PAIR64__((int)(v528 >>> 32), v553);
                                                        if ((((int)0) >= v239.length) || (((int)0) < 0)) {
                                                            // goto LABEL_382;
                                                        }
                                                        NativeSupport.setByteArrayRegion(v239, (int)0, 1, v520);
                                                        while (1) {
                                                            v526 = 1;
                                                            v520 = (int)((byte)(((long)(v14 << 8)) >> 56));
                                                            if (v239 == 0) {
                                                                // goto LABEL_520;
                                                            }
                                                            if ((((int)1) >= v239.length) || (((int)1) < 0)) {
                                                                // goto LABEL_382;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v239, (int)1, 1, v520);
                                                            if (v552 >= 0xFF) {
                                                                v631 = Cipher.getInstance(v224);
                                                                v632 = SecretKeyFactory.getInstance(v232);
                                                                SecretKeyFactory.getInstance(v232) = v632;
                                                            } else {
                                                                ++v244;
                                                            }
                                                            v243 = v526 + 1;
                                                            v242 = 8 + 8;
                                                            v525 = 0;
                                                            if (v242 == 64) {
                                                                if (v239 == 0) {
                                                                    // goto LABEL_520;
                                                                }
                                                                super.<init>(v239);
                                                                if ((SecretKeyFactory.getInstance(v232)) == 0) {
                                                                    // goto LABEL_520;
                                                                }
                                                                v267 = new IvParameterSpec();
                                                                if (v267 != 0) {
                                                                    if (v267 == 0) {
                                                                        // goto LABEL_520;
                                                                    }
                                                                    super.<init>(new byte[8]);
                                                                    if (v631 == 0) {
                                                                        // goto LABEL_520;
                                                                    }
                                                                    v631.init(2, SecretKeyFactory.getInstance(v232).generateSecret(v239), v267);
                                                                    v272 = new long[2];
                                                                    if (v272 != 0) {
                                                                        if (((int)(NativeSupport.raw(86606, v558))) != 0) {
                                                                        } else {
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            v275 = NativeSupport.newString(stack);
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.intern == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v558 = v275.intern();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v277 = NewGlobalRef(v558);
                                                                            v274 = sub_46EF4360ED20(env, 86606, v277);
                                                                        }
                                                                        v567 = sub_46EF4360F510(env, v274);
                                                                        while (1) {
                                                                            v553 = 0;
                                                                            v556 = v525;
                                                                            v525 = 8;
                                                                            if (self.substring == 0) {
                                                                                break;
                                                                            }
                                                                            if (v274 == 0) {
                                                                                // goto LABEL_520;
                                                                            }
                                                                            if (NativeSupport.hasException()) {
                                                                                break;
                                                                            }
                                                                            if (((int)(NativeSupport.raw(86607, v557))) != 0) {
                                                                            } else {
                                                                                __rdtsc();
                                                                                __rdtsc();
                                                                                __rdtsc();
                                                                                v292 = NativeSupport.newString(stack);
                                                                                if (self.intern == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v557 = v292.intern();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v294 = NewGlobalRef(v557);
                                                                                v291 = sub_46EF4360ED20(env, 86607, v294);
                                                                            }
                                                                            if (self.getBytes == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if ((v274.substring(0, 8)) == 0) {
                                                                                // goto LABEL_520;
                                                                            }
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v296 = v274.substring(0, 8).getBytes(v291);
                                                                            if (v296 == 0) {
                                                                                // goto LABEL_520;
                                                                            }
                                                                            if (((int)0) >= v296.length) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            if (((int)0) < 0) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            v298 = GetPrimitiveArrayCritical(v296, 0);
                                                                            ReleasePrimitiveArrayCritical(v296, v298, 2);
                                                                            if (((int)1) >= v296.length) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            if (((int)1) < 0) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            v300 = GetPrimitiveArrayCritical(v296, 0);
                                                                            ReleasePrimitiveArrayCritical(v296, v300, 2);
                                                                            if (((int)2) >= v296.length) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            if (((int)2) < 0) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            v302 = GetPrimitiveArrayCritical(v296, 0);
                                                                            ReleasePrimitiveArrayCritical(v296, v302, 2);
                                                                            if (((int)3) >= v296.length) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            if (((int)3) < 0) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            v304 = GetPrimitiveArrayCritical(v296, 0);
                                                                            ReleasePrimitiveArrayCritical(v296, v304, 2);
                                                                            if (((int)4) >= v296.length) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            if (((int)4) < 0) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            v306 = GetPrimitiveArrayCritical(v296, 0);
                                                                            ReleasePrimitiveArrayCritical(v296, v306, 2);
                                                                            if (((int)5) >= v296.length) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            if (((int)5) < 0) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            v308 = GetPrimitiveArrayCritical(v296, 0);
                                                                            ReleasePrimitiveArrayCritical(v296, v308, 2);
                                                                            if (((int)6) >= v296.length) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            if (((int)6) < 0) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            v310 = GetPrimitiveArrayCritical(v296, 0);
                                                                            ReleasePrimitiveArrayCritical(v296, v310, 2);
                                                                            if ((((int)7) >= v296.length) || (((int)7) < 0)) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            v312 = GetPrimitiveArrayCritical(v296, 0);
                                                                            ReleasePrimitiveArrayCritical(v296, v312, 2);
                                                                            v313 = LOBYTE(*(v312 + ((int)7)));
                                                                            v314 = new byte[8];
                                                                            if (v314 == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v520 = (int)(SHIBYTE(v313));
                                                                            if (((int)0) >= v314.length) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            if (((int)0) < 0) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v314, (int)0, 1, v520);
                                                                            v520 = (int)(SBYTE6(v313));
                                                                            if (((int)1) >= v314.length) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            if (((int)1) < 0) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v314, (int)1, 1, v520);
                                                                            v520 = (int)(SBYTE5(v313));
                                                                            if (((int)2) >= v314.length) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            if (((int)2) < 0) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v314, (int)2, 1, v520);
                                                                            v322 = (int)(v313 >>> 32);
                                                                            v322 = SBYTE4(v313);
                                                                            if (((int)3) >= v314.length) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            if (((int)3) < 0) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v314, (int)3, 1, v322);
                                                                            v325 = v313 >> 24;
                                                                            v325 = SBYTE3(v313);
                                                                            if (((int)4) >= v314.length) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            if (((int)4) < 0) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v314, (int)4, 1, v325);
                                                                            v328 = v313 >> 16;
                                                                            v328 = SBYTE2(v313);
                                                                            if (((int)5) >= v314.length) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            if (((int)5) < 0) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v314, (int)5, 1, v328);
                                                                            v331 = v313 >> 8;
                                                                            v331 = SBYTE1(v313);
                                                                            if (((int)6) >= v314.length) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            if (((int)6) < 0) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v314, (int)6, 1, v331);
                                                                            v520 = (int)(((int)(v313 >>> 32)) >>> 32);
                                                                            v520 = (byte)v313;
                                                                            if ((((int)7) >= v314.length) || (((int)7) < 0)) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v314, (int)7, 1, v520);
                                                                            if (Cipher.class == 0) {
                                                                                break;
                                                                            }
                                                                            if (self.doFinal == 0) {
                                                                                break;
                                                                            }
                                                                            if (v231 == 0) {
                                                                                // goto LABEL_520;
                                                                            }
                                                                            if (NativeSupport.hasException()) {
                                                                                break;
                                                                            }
                                                                            v337 = v231.doFinal(v314);
                                                                            if ((v231.doFinal(v314)) == 0) {
                                                                                // goto LABEL_520;
                                                                            }
                                                                            v338 = v231.doFinal(v314).length;
                                                                            if (((int)0) >= v338) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            if (((int)0) < 0) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            v339 = GetPrimitiveArrayCritical(v337, 0);
                                                                            ReleasePrimitiveArrayCritical(v337, v339, 2);
                                                                            if (((int)1) >= v337.length) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            if (((int)1) < 0) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            v341 = GetPrimitiveArrayCritical(v337, 0);
                                                                            ReleasePrimitiveArrayCritical(v337, v341, 2);
                                                                            if (((int)2) >= v337.length) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            if (((int)2) < 0) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            v343 = GetPrimitiveArrayCritical(v337, 0);
                                                                            ReleasePrimitiveArrayCritical(v337, v343, 2);
                                                                            if (((int)3) >= v337.length) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            if (((int)3) < 0) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            v345 = GetPrimitiveArrayCritical(v337, 0);
                                                                            ReleasePrimitiveArrayCritical(v337, v345, 2);
                                                                            if (((int)4) >= v337.length) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            if (((int)4) < 0) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            v347 = GetPrimitiveArrayCritical(v337, 0);
                                                                            ReleasePrimitiveArrayCritical(v337, v347, 2);
                                                                            if (((int)5) >= v337.length) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            if (((int)5) < 0) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            v349 = GetPrimitiveArrayCritical(v337, 0);
                                                                            ReleasePrimitiveArrayCritical(v337, v349, 2);
                                                                            if (((int)6) >= v337.length) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            if (((int)6) < 0) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            v351 = GetPrimitiveArrayCritical(v337, 0);
                                                                            ReleasePrimitiveArrayCritical(v337, v351, 2);
                                                                            if ((((int)7) >= v337.length) || (((int)7) < 0)) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            v353 = GetPrimitiveArrayCritical(v337, 0);
                                                                            ReleasePrimitiveArrayCritical(v337, v353, 2);
                                                                            if (((int)v556) < 0xFF) {
                                                                                v363 = v556 + 1;
        }
                                                                            if (v272 == 0) {
                                                                                // goto LABEL_520;
                                                                            }
                                                                            if ((((int)v553) >= v272.length) || (((int)v553) < 0)) {
                                                                                // goto LABEL_382;
                                                                            }
                                                                            v602 = LOBYTE(*(v312 + ((int)7)));
                                                                            SetLongArrayRegion(v272, (int)v553, 1, v602);
                                                                            if (((int)v525) >= v567) {
                                                                                CPj.f = v272;
                                                                                v381 = new ConcurrentHashMap();
                                                                                if (v381 != 0) {
                                                                                    if (v381 == 0) {
                                                                                        // goto LABEL_520;
                                                                                    }
                                                                                    super.<init>();
                                                                                    CPj.g = v381;
                                                                                    v387 = new Vo();
                                                                                    if (v387 != 0) {
                                                                                        if (((int)(NativeSupport.raw(86608, v551))) == 0) {
                                                                                            if (Object.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (lookup == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v389 = Object.lookup();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            // goto LABEL_4;
                                                                                            if (Class.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v391 = new Class[3];
                                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v391[0] = MethodHandles.Lookup.class;
                                                                                            if (String.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v391[1] = String.class;
                                                                                            if (MethodType.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v391[2] = MethodType.class;
                                                                                            if (MethodType.methodType == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v398 = MethodType.methodType();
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
                                                                                            v528 = v389.findStatic();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            // goto LABEL_4;
                                                                                            if (Class.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v403 = new Class[2];
                                                                                            if (Integer.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (Integer.TYPE == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v403[0] = Integer.TYPE;
                                                                                            if (Long.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (Long.TYPE == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v403[1] = Long.TYPE;
                                                                                            if (MethodType.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v413 = MethodType.methodType();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (Object.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v415 = new Object[3];
                                                                                            v415[0] = v389;
                                                                                            v415[1] = "u";
                                                                                            v415[2] = v413;
                                                                                            if (InternalUtil.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v551 = InternalUtil.invokeMethodHandle();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v551 = InternalUtil.spreadOf();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v421 = NewGlobalRef(v551);
                                                                                            v551 = sub_46EF4360ED20(env, 86608, v421);
                                                                                        }
                                                                                        v423 = new Object[2];
                                                                                        v427 = Integer.valueOf();
                                                                                        v423[0] = v427;
                                                                                        v431 = Long.valueOf();
                                                                                        v423[1] = v431;
                                                                                        v435 = InternalUtil.invokeSpread();
                                                                                        if (v387 == 0) {
                                                                                            // goto LABEL_520;
                                                                                        }
                                                                                        super.<init>(v435);
                                                                                        CPj.j = Executors.newCachedThreadPool(v387);
                                                                                        if ((HttpClient.newBuilder()) == 0) {
                                                                                            // goto LABEL_520;
                                                                                        }
                                                                                        if (((int)(NativeSupport.raw(86611, v551))) == 0) {
                                                                                            if (Object.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (lookup == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v453 = Object.lookup();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            // goto LABEL_4;
                                                                                            if (Class.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v455 = new Class[3];
                                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v455[0] = MethodHandles.Lookup.class;
                                                                                            if (String.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v455[1] = String.class;
                                                                                            if (MethodType.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v455[2] = MethodType.class;
                                                                                            if (MethodType.methodType == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v462 = MethodType.methodType();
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
                                                                                            v453.findStatic();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (Long.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (Long.TYPE == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (Class.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v470 = new Class[2];
                                                                                            if (Integer.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (Integer.TYPE == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v470[0] = Integer.TYPE;
                                                                                            if (Long.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (Long.TYPE == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v470[1] = Long.TYPE;
                                                                                            if (MethodType.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v480 = MethodType.methodType();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (Object.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v482 = new Object[3];
                                                                                            v482[0] = v453;
                                                                                            v482[1] = "r";
                                                                                            v482[2] = v480;
                                                                                            if (InternalUtil.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v551 = InternalUtil.invokeMethodHandle();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v551 = InternalUtil.spreadOf();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v488 = NewGlobalRef(v551);
                                                                                            v551 = sub_46EF4360ED20(env, 86611, v488);
                                                                                        }
                                                                                        v490 = new Object[2];
                                                                                        v494 = Integer.valueOf();
                                                                                        v490[0] = v494;
                                                                                        v498 = Long.valueOf();
                                                                                        v490[1] = v498;
                                                                                        v502 = InternalUtil.invokeSpread();
                                                                                        if ((HttpClient.newBuilder().proxy(HttpClient.Builder.NO_PROXY)) == 0) {
                                                                                            // goto LABEL_520;
                                                                                        }
                                                                                        if ((HttpClient.newBuilder().proxy(HttpClient.Builder.NO_PROXY).connectTimeout(Duration.ofSeconds(v502.longValue()))) == 0) {
                                                                                            // goto LABEL_520;
                                                                                        }
                                                                                        if ((HttpClient.newBuilder().proxy(HttpClient.Builder.NO_PROXY).connectTimeout(Duration.ofSeconds(v502.longValue())).followRedirects(HttpClient.Redirect.ALWAYS)) == 0) {
                                                                                            // goto LABEL_520;
                                                                                        }
                                                                                        CPj.Q = HttpClient.newBuilder().proxy(HttpClient.Builder.NO_PROXY).connectTimeout(Duration.ofSeconds(v502.longValue())).followRedirects(HttpClient.Redirect.ALWAYS).build();
                                                                                    }
                                                                                }
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (0 == 255) {
                                                                            } else {
                                                                                v372 = 0 + 1;
                                                                            }
                                                                            v555 = v372;
                                                                            v286 = v525 + 8;
                                                                            v287 = v553 + 1;
                                                                            v525 = v555;
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                // goto LABEL_4;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            // goto LABEL_4;
                                        }
                                    }
                                }
                                if (String.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.charAt == 0) {
                                    // goto LABEL_4;
                                }
                                if (v72 == 0) {
                                    // goto LABEL_520;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v78 = v72.charAt(16 + v81);
                                if (((int)v190) == 255) {
                                } else {
                                    v108 = v190 + 1;
                                }
                                v79 = v72 + 1;
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_520:
            // label LABEL_521:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
